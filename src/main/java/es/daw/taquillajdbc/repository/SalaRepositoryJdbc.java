package es.daw.taquillajdbc.repository;

import es.daw.taquillajdbc.exception.AccesoDatosException;
import es.daw.taquillajdbc.model.Sala;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class SalaRepositoryJdbc implements SalaRepository {

    private final DataSource dataSource;


    @Override
    public Optional<Sala> findById(Integer id) {
        String sql = "SELECT id, nombre FROM sala WHERE id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar la sala " + id, e);
        }
    }

    @Override
    public List<Sala> findAll() {
        String sql = "SELECT id, nombre FROM sala ORDER BY nombre";
        List<Sala> salas = new ArrayList<>();
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                salas.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar las salas", e);
        }
        return salas;
    }

    @Override
    public void save(Sala sala) {
        String sql = "INSERT INTO sala (nombre) VALUES (?)";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, sala.getNombre());
            ps.executeUpdate();

            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    sala.setId(claves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al guardar la sala", e);
        }
    }

    @Override
    public void update(Sala sala) {
        String sql = "UPDATE sala SET nombre = ? WHERE id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, sala.getNombre());
            ps.setInt(2, sala.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar la sala " + sala.getId(), e);
        }
    }

    /**
     * Solo borra de la tabla sala.
     * Sus conciertos los borra la BD por el ON DELETE CASCADE de schema.sql.
     */
    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM sala WHERE id = ?";
        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al borrar la sala " + id, e);
        }
    }

    private Sala mapRow(ResultSet rs) throws SQLException {
        return new Sala(rs.getInt("id"), rs.getString("nombre"));
    }
}