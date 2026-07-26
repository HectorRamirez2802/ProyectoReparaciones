package reparaciones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class TecnicoDAO {

    private Connection cx;

    public TecnicoDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String jdbcUrl = "jdbc:mysql://localhost:3306/reparaciones";
            String user = "root";
            String password = "";
            cx = DriverManager.getConnection(jdbcUrl, user, password);
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(ClienteDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void creaTecnico(Tecnico tecnico) throws SQLException {
        if (correoExistente(tecnico.getCorreo())) {
            JOptionPane.showMessageDialog(null, "Correo ya registrado");
            return;
        }
        if (telefonoExistente(tecnico.getTel())) {
            JOptionPane.showMessageDialog(null, "Telefono ya registrado");
            return;
        }

        System.out.println("Registrando al tecnico");

        String sql = "INSERT INTO tecnico (Nombre,Correo,Password,Telefono)" + "VALUES (?,?,?,?)";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, tecnico.getNombre());
            preparedStatement.setString(2, tecnico.getCorreo());
            preparedStatement.setString(3, tecnico.getContraseña());
            preparedStatement.setString(4, tecnico.getTel());

            preparedStatement.executeUpdate();
            // Obtener el ID
            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                int tecnicoID = generatedKeys.getInt(1);
                tecnico.setTecnicoID(tecnicoID);
                preparedStatement.close();
                generatedKeys.close();
                System.out.println("Obtener el ID generado para el tecnico " + tecnicoID);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    private boolean correoExistente(String correo) throws SQLException {
        String sql = "SELECT COUNT(*) AS count FROM tecnico WHERE Correo = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setString(1, correo);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    int count = resultSet.getInt("count");
                    return count > 0;
                }
            }
        }
        return false;
    }

    private boolean telefonoExistente(String telefono) throws SQLException {
        String sql = "SELECT COUNT(*) AS count FROM tecnico WHERE Telefono = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setString(1, telefono);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    int count = resultSet.getInt("count");
                    return count > 0;
                }
            }
        }
        return false;
    }

    public int iniciarSesion(String correo, String contraseña) {
        String sql = "SELECT TecnicoID FROM tecnico WHERE Correo = ? AND Password = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setString(1, correo);
            preparedStatement.setString(2, contraseña);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    int tecnicoID = resultSet.getInt("TecnicoID");
                    JOptionPane.showMessageDialog(null, "Inicio de sesion exitoso. ID del Tecnico: " + tecnicoID);
                    return tecnicoID;
                } else {
                    JOptionPane.showMessageDialog(null, "Credenciales invalidas. El Tecnico no fue encontrado.");
                    return -1; // Indicador de que las credenciales son inválidas
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return -1; // En caso de error, devuelve -1
        }
    }

    public String getNombre(int TecnicoDAO) {
        String sql = "SELECT Nombre FROM tecnico WHERE TecnicoID = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setInt(1, TecnicoDAO);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String nombreTecnico = resultSet.getString("Nombre");
                    return nombreTecnico;
                } else {
                    JOptionPane.showMessageDialog(null, "Error. Contacte con el encargado de desarrollo de Software");
                    return null;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getCorreo(int tecnicoID) {
        String sql = "SELECT Correo FROM tecnico WHERE TecnicoID = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setInt(1, tecnicoID);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String correoTecnico = resultSet.getString("Correo");
                    return correoTecnico;
                } else {
                    JOptionPane.showMessageDialog(null, "Error. Contacte con el encargado de desarrollo de Software");
                    return null;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getTelefono(int tecnicoID) {
        String sql = "SELECT Telefono FROM tecnico WHERE TecnicoID = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setInt(1, tecnicoID);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String telefonoTecnico = resultSet.getString("Telefono");
                    return telefonoTecnico;
                } else {
                    JOptionPane.showMessageDialog(null, "Error. Contacte con el encargado de desarrollo de Software");
                    return null;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void renuncia(int tecnicoID) { //ni aguanta nada mendigo tecnico 
        String sql = "DELETE FROM tecnico WHERE TecnicoID = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setInt(1, tecnicoID);
            preparedStatement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Renuncia Solicitada. Fue un gusto tenerte en esta empresa.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
