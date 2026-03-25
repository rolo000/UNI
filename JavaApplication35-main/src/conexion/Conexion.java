package conexion;

import java.sql.*;

public class Conexion {
    public static final String url = "jdbc:mysql://localhost:3306/uni";
    public static final String user = "root";
    public static final String pass = "pegamax06";

    // Método para conectarse a la base de datos
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }

    // -------------------- ESTUDIANTE --------------------

    // Insertar estudiante
    public void insertarEstudiante(String nombre) {
        String sql = "INSERT INTO Estudiante(nombre) VALUES(?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.executeUpdate();
            System.out.println("Estudiante guardado");
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    // Mostrar estudiantes
    public void mostrarEstudiantes() {
        String sql = "SELECT * FROM Estudiante";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("ID_estudiante");
                String nombre = rs.getString("nombre");
                System.out.println("ID: " + id + " - Nombre: " + nombre);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    // Actualizar estudiante
    public void actualizarEstudiante(int id, String nuevoNombre) {
        String sql = "UPDATE Estudiante SET nombre=? WHERE ID_estudiante=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoNombre);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Estudiante actualizado");
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    // Eliminar estudiante
    public void eliminarEstudiante(int id) {
        String sql = "DELETE FROM Estudiante WHERE ID_estudiante=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Estudiante eliminado");
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    // -------------------- NRC / Materias --------------------

    // Insertar materia y NRC simple
    public void insertarMateria(String nombreMateria, String codigoNRC) {
        try (Connection conn = getConnection()) {
            // Insertar materia
            String sqlMateria = "INSERT INTO Materia(nombre_materia, horario, cupo_maximo) VALUES(?, 'Lunes 8-10am', 30)";
            PreparedStatement psMat = conn.prepareStatement(sqlMateria, Statement.RETURN_GENERATED_KEYS);
            psMat.setString(1, nombreMateria);
            psMat.executeUpdate();
            ResultSet rs = psMat.getGeneratedKeys();
            int idMateria = 0;
            if (rs.next()) {
                idMateria = rs.getInt(1);
            }

            // Insertar NRC asociado
            String sqlNRC = "INSERT INTO NRC(codigo_nrc, ID_materia) VALUES(?, ?)";
            PreparedStatement psNRC = conn.prepareStatement(sqlNRC);
            psNRC.setString(1, codigoNRC);
            psNRC.setInt(2, idMateria);
            psNRC.executeUpdate();

            System.out.println("Materia y NRC guardados");
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    // Mostrar NRCs y materias
    public void mostrarNRCs() {
        String sql = "SELECT n.ID_nrc, n.codigo_nrc, m.nombre_materia FROM NRC n JOIN Materia m ON n.ID_materia = m.ID_materia";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                int idNRC = rs.getInt("ID_nrc");
                String codigo = rs.getString("codigo_nrc");
                String materia = rs.getString("nombre_materia");
                System.out.println("ID NRC: " + idNRC + " - Codigo: " + codigo + " - Materia: " + materia);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    // -------------------- INSCRIPCION --------------------

    public void inscribirEstudiante(int idEstudiante, int idNRC) {
        String sql = "INSERT INTO Inscripcion(ID_estudiante, ID_nrc) VALUES(?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEstudiante);
            ps.setInt(2, idNRC);
            ps.executeUpdate();
            System.out.println("Estudiante inscrito en NRC");
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    public void mostrarInscripciones() {
        String sql = "SELECT i.ID_inscripcion, e.nombre, n.codigo_nrc, m.nombre_materia " +
                     "FROM Inscripcion i " +
                     "JOIN Estudiante e ON i.ID_estudiante = e.ID_estudiante " +
                     "JOIN NRC n ON i.ID_nrc = n.ID_nrc " +
                     "JOIN Materia m ON n.ID_materia = m.ID_materia";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("ID Inscripcion: " + rs.getInt("ID_inscripcion") +
                                   " - Estudiante: " + rs.getString("nombre") +
                                   " - NRC: " + rs.getString("codigo_nrc") +
                                   " - Materia: " + rs.getString("nombre_materia"));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }
}