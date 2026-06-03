package conection;

import java.sql.*;
import clases.PreguntaSeguridad;

public class ConnectionDB {

	private static final String URL =
		    "jdbc:mysql://localhost:3306/liga_pokemon?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASS = "abcd*1234";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

   
    public static boolean validarUsuario(String usuario, String contrasena) {
        String sql = "SELECT * FROM Usuario WHERE nombre = ? AND contrasena = ?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, usuario);
            pst.setString(2, contrasena);

            ResultSet rs = pst.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public static int obtenerIdUsuario(String usuario) {
        String sql = "SELECT idUsuario FROM Usuario WHERE nombre = ?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, usuario);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

   
    public static PreguntaSeguridad obtenerPreguntaAleatoria(int idUsuario) {
        String sql = """
            SELECT p.idPregunta, p.pregunta
            FROM PreguntaSeguridad p
            JOIN RespuestaSeguridad r ON p.idPregunta = r.idPregunta
            WHERE r.idUsuario = ?
            ORDER BY RAND()
            LIMIT 1
        """;

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, idUsuario);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new PreguntaSeguridad(
                        rs.getInt("idPregunta"),
                        rs.getString("pregunta")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

   
    public static boolean validarRespuesta(int idUsuario, int idPregunta, String respuesta) {
        String sql = """
            SELECT * FROM RespuestaSeguridad
            WHERE idUsuario = ? AND idPregunta = ? AND respuesta = ?
        """;

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, idUsuario);
            pst.setInt(2, idPregunta);
            pst.setString(3, respuesta);

            ResultSet rs = pst.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
