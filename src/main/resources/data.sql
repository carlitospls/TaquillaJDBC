-- Salas (Café Berlín no tiene conciertos: es el caso 0..N)
INSERT INTO sala (nombre) VALUES ('La Riviera');            -- 1
INSERT INTO sala (nombre) VALUES ('Movistar Arena');        -- 2
INSERT INTO sala (nombre) VALUES ('Sala But');              -- 3
INSERT INTO sala (nombre) VALUES ('Teatro Barceló');        -- 4
INSERT INTO sala (nombre) VALUES ('Joy Eslava');            -- 5
INSERT INTO sala (nombre) VALUES ('Sala El Sol');           -- 6
INSERT INTO sala (nombre) VALUES ('Galileo Galilei');       -- 7
INSERT INTO sala (nombre) VALUES ('Café Berlín');           -- 8

-- Conciertos. Los artistas y las salas son reales; los códigos, las fechas
-- y las entradas son inventados.
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1001', 'Rosalía', 2, '2025-03-21', 0);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1002', 'Izal', 1, '2025-04-12', 3);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1003', 'Vetusta Morla', 2, '2025-06-14', 25);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1004', 'Carolina Durante', 6, '2025-09-26', 0);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1005', 'Rozalén', 4, '2025-10-17', 12);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1006', 'Zahara', 7, '2025-11-28', 0);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1007', 'Love of Lesbian', 1, '2026-02-20', 0);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1008', 'Sidonie', 3, '2026-04-03', 5);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1009', 'Amaral', 2, '2026-05-22', 0);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1010', 'Lori Meyers', 5, '2026-10-09', 0);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1011', 'Leiva', 4, '2027-02-12', 140);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1012', 'Aitana', 2, '2027-03-06', 480);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1013', 'Morat', 2, '2027-03-27', 9);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1014', 'Quevedo', 1, '2027-04-10', 0);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1015', 'Dani Martín', 4, '2027-04-24', 60);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1016', 'Estopa', 2, '2027-05-15', 320);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1017', 'Viva Suecia', 6, '2027-05-29', 7);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1018', 'Sen Senra', 3, '2027-06-11', 85);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1019', 'Shinova', 5, '2027-06-25', 0);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1020', 'Natalia Lacunza', 7, '2027-09-17', 40);
INSERT INTO concierto (codigo, artista, sala_id, fecha, entradas) VALUES ('CON-1021', 'Rodrigo Cuevas', 4, '2027-10-08', 150);