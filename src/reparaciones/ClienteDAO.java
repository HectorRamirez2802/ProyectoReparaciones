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

public class ClienteDAO {

    private Connection cx;

    public ClienteDAO() {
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

    public void creaCliente(Cliente cliente) throws SQLException {
        if (correoExistente(cliente.getCorreo())) {
            JOptionPane.showMessageDialog(null, "Correo ya registrado");
            return;
        }
        if (telefonoExistente(cliente.getTel())) {
            JOptionPane.showMessageDialog(null, "Telefono ya registrado");
            return;
        }

        System.out.println("Registrando al cliente");

        String sql = "INSERT INTO cliente (Nombre,Correo,Password,Telefono)" + "VALUES (?,?,?,?)";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, cliente.getNombre());
            preparedStatement.setString(2, cliente.getCorreo());
            preparedStatement.setString(3, cliente.getContraseña());
            preparedStatement.setString(4, cliente.getTel());
            preparedStatement.executeUpdate();
            // Obtener el ID
            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                int clienteId = generatedKeys.getInt(1);
                cliente.setUsuarioID(clienteId);
                preparedStatement.close();
                generatedKeys.close();
                System.out.println("Obtener el ID generado para el usuario" + clienteId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    private boolean correoExistente(String correo) throws SQLException {
        String sql = "SELECT COUNT(*) AS count FROM cliente WHERE Correo = ?"; //Count contabiliza las filas, anidado a Where contabiliza las filas que cumplen una condicion. Se devuelve una columna alias llamada count 
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setString(1, correo);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    int count = resultSet.getInt("count"); //Obtiene el valor de la columna count creada con COUNT (para contabilizar los resultados) y lo almacena en una variable
                    return count > 0; //Devuelve true si count es mayor a cero, lo que quiere decir que hay resultados que coinciden
                }
            }
        }
        return false; //De lo contrario manda false y puede continuar con el registro
    }

    private boolean telefonoExistente(String telefono) throws SQLException {
        String sql = "SELECT COUNT(*) AS count FROM cliente WHERE Telefono = ?"; //Seleccionar el conteo total como 'count' desde la tabla 'cliente' donde 'Telefono' es igual a un valor dado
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
        String sql = "SELECT ClienteID FROM cliente WHERE Correo = ? AND Password = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setString(1, correo);
            preparedStatement.setString(2, contraseña);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    int usuarioId = resultSet.getInt("ClienteID");
                    JOptionPane.showMessageDialog(null, "Inicio de sesion exitoso. ID del usuario: " + usuarioId);
                    return usuarioId;
                } else {
                    JOptionPane.showMessageDialog(null, "Credenciales invalidas. El usuario no fue encontrado.");
                    return -1; // Indicador de que las credenciales son inválidas
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return -1; // En caso de error, devuelve -1
        }
    }

    public String getNombre(int ClienteID) {
        String sql = "SELECT Nombre FROM cliente WHERE ClienteID = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setInt(1, ClienteID);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String nombreUsuario = resultSet.getString("Nombre");
                    return nombreUsuario;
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

    public String getCorreo(int ClienteID) {
        String sql = "SELECT Correo FROM cliente WHERE ClienteID = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setInt(1, ClienteID);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String correoUsuario = resultSet.getString("Correo");
                    return correoUsuario;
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

    public String getTelefono(int ClienteID) {
        String sql = "SELECT Telefono FROM cliente WHERE ClienteID = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setInt(1, ClienteID);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String telefonoUsuario = resultSet.getString("Telefono");
                    return telefonoUsuario;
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

    public void eliminarUsuario(int clienteID) {
        String sql = "DELETE FROM cliente WHERE ClienteID = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setInt(1, clienteID);
            preparedStatement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cuenta Eliminada Exitosamente");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
