package es.daw.taquillajdbc.repository;

import es.daw.taquillajdbc.exception.AccesoDatosException;
import es.daw.taquillajdbc.model.Sala;
import es.daw.taquillajdbc.model.Concierto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ConciertoRepositoryJdbc implements ConciertoRepository {

    /*
     * SELECT común a todas las consultas.
     * Los alias s_id y s_nombre evitan la ambigüedad con el id del concierto.
     */
    private static final String SELECT_BASE = """
            SELECT c.id, c.codigo, c.artista, c.fecha, c.entradas,
                   s.id AS s_id, s.nombre AS s_nombre
            FROM concierto c
            JOIN sala s ON c.sala_id = s.id
            """;

    private final DataSource dataSource;


    @Override
    public Optional<Concierto> findById(Integer id) {
        String sql = SELECT_BASE + "WHERE c.id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar el concierto " + id, e);
        }
    }

    @Override
    public Optional<Concierto> findByCodigo(String codigo) {
        String sql = SELECT_BASE + "WHERE c.codigo = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar el concierto con código " + codigo, e);
        }
    }

    @Override
    public List<Concierto> findAll() {
        String sql = SELECT_BASE + "ORDER BY c.fecha DESC, c.artista";
        List<Concierto> conciertos = new ArrayList<>();
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                conciertos.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar los conciertos", e);
        }
        return conciertos;
    }


    @Override
    public void save(Concierto concierto) {
        String sql = """
                INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas)
                VALUES (?, ?, ?, ?, ?)
                """;
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, concierto.getCodigo());
            ps.setString(2, concierto.getArtista());
            ps.setInt(3, concierto.getSala().getId());
            ps.setObject(4, concierto.getFecha());   // LocalDate → DATE
            ps.setObject(5, concierto.getEntradas());
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    concierto.setId(claves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al guardar el concierto", e);
        }
    }

    /** El código no se modifica: no aparece en el SET. */
    @Override
    public void update(Concierto concierto) {
        String sql = """
                UPDATE concierto
                SET artista = ?, sala_id = ?, fecha = ?,  entradas = ?
                WHERE id = ?
                """;
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, concierto.getArtista());
            ps.setInt(2, concierto.getSala().getId());
            ps.setObject(3, concierto.getFecha());
            ps.setObject(4, concierto.getEntradas());
            ps.setInt(5, concierto.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar el concierto " + concierto.getCodigo(), e);
        }
    }

    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM concierto WHERE id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al borrar el concierto " + id, e);
        }
    }

    @Override
    public int countBySalaId(Integer salaId) {
        String sql = "SELECT COUNT(*) FROM concierto WHERE sala_id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, salaId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();   // COUNT siempre devuelve una fila
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al contar los conciertos dla sala " + salaId, e);
        }
    }

    private Concierto mapRow(ResultSet rs) throws SQLException {
        Sala sala = new Sala(rs.getInt("s_id"), rs.getString("s_nombre"));

        return new Concierto(
                rs.getInt("id"),
                rs.getString("codigo"),
                rs.getString("artista"),
                sala,
                // getObject con el tipo: convierte DATE directamente a LocalDate
                rs.getObject("fecha", LocalDate.class),
                rs.getInt("entradas"));
    }
}