package reparaciones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.util.Date;
import java.util.Calendar;

public class TrabajoDAO {

    private Connection cx;

    public TrabajoDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String jdbcUrl = "jdbc:mysql://localhost:3306/reparaciones";
            String user = "root";
            String password = "";
            cx = DriverManager.getConnection(jdbcUrl, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    public void creaTrabajo(Trabajo trabajo) {
        System.out.println("Alta de Trabajo: Iniciado");

        //Obtener Fecha de entrega
        Calendar cF = Calendar.getInstance();
        cF.setTime(new Date());
        cF.add(Calendar.DAY_OF_YEAR, 5);

        int dia = cF.get(Calendar.DAY_OF_WEEK);
        if (dia == Calendar.SATURDAY) {
            cF.add(Calendar.DAY_OF_YEAR, 2); // Pasar de Sabado al lunes
        } else if (dia == Calendar.SUNDAY) {
            cF.add(Calendar.DAY_OF_YEAR, 1); // Pasar de Domingo al lunes
        }

         java.sql.Date fechaEntrega = new java.sql.Date(cF.getTime().getTime());

        String sql = "INSERT INTO trabajo (ClienteID, Descripcion, Modelo, Caracteristicas, Presupuesto, Solucion, Fecha_Recibido, Fecha_Entregado) " + "VALUES (?,?,?,?,?,'Pendiente',NOW(),?)";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setInt(1, trabajo.getClienteID());
            preparedStatement.setString(2, trabajo.getDescripcion());
            preparedStatement.setString(3, trabajo.getModelo());
            preparedStatement.setString(4, trabajo.getCaracteristicas());
            preparedStatement.setInt(5, trabajo.getPresupuesto());
            preparedStatement.setDate(6, fechaEntrega);
            preparedStatement.executeUpdate();
            // Obtener el ID generado para el trabajo
            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                int trabajoID = generatedKeys.getInt(1);
                trabajo.setTrabajoID(trabajoID);
                preparedStatement.close();
                generatedKeys.close();
                System.out.println("Obtener el ID generado para el trabajo: " + trabajoID);
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }
    }

    public DefaultTableModel mostrarparaUsuario(int clienteID) {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("TrabajoID");
        model.addColumn("ClienteID");
        model.addColumn("TecnicoID");
        model.addColumn("Descripcion");
        model.addColumn("Modelo");
        model.addColumn("Caracteristicas");
        model.addColumn("Presupuesto");
        model.addColumn("Solucion");
        model.addColumn("Fecha_Recibido");
        model.addColumn("Fecha_Entregado");

        String sql = "SELECT * FROM trabajo WHERE ClienteID = ? ";
        try {
            PreparedStatement ps = cx.prepareStatement(sql);
            ps.setInt(1, clienteID);
            ResultSet rs = ps.executeQuery();
            String datos[] = new String[10];
            while (rs.next()) {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                datos[3] = rs.getString(4);
                datos[4] = rs.getString(5);
                datos[5] = rs.getString(6);
                datos[6] = rs.getString(7);
                datos[7] = rs.getString(8);
                datos[8] = rs.getString(9);
                datos[9] = rs.getString(10);

                model.addRow(datos);

            }
            return model;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR");
            return null;

        }
    }

    public DefaultTableModel mostrar() {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("TrabajoID");
        model.addColumn("ClienteID");
        model.addColumn("TecnicoID");
        model.addColumn("Descripcion");
        model.addColumn("Modelo");
        model.addColumn("Caracteristicas");
        model.addColumn("Presupuesto");
        model.addColumn("Solucion");
        model.addColumn("Fecha_Recibido");
        model.addColumn("Fecha_Entregado");

        String sql = "SELECT * FROM trabajo";
        try {
            Statement st = cx.createStatement();
            ResultSet rs = st.executeQuery(sql);
            String datos[] = new String[10];
            while (rs.next()) {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                datos[3] = rs.getString(4);
                datos[4] = rs.getString(5);
                datos[5] = rs.getString(6);
                datos[6] = rs.getString(7);
                datos[7] = rs.getString(8);
                datos[8] = rs.getString(9);
                datos[9] = rs.getString(10);

                model.addRow(datos);
            }
            return model;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR");
            return null;
        }
    }

    public DefaultTableModel mostrarparaTecnico(int tecnicoID) {
        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("TrabajoID");
        model.addColumn("ClienteID");
        model.addColumn("TecnicoID");
        model.addColumn("Descripcion");
        model.addColumn("Modelo");
        model.addColumn("Caracteristicas");
        model.addColumn("Presupuesto");
        model.addColumn("Solucion");
        model.addColumn("Fecha_Recibido");
        model.addColumn("Fecha_Entregado");

        String sql = "SELECT * FROM trabajo WHERE TecnicoID = ? ";
        try {
            PreparedStatement ps = cx.prepareStatement(sql);
            ps.setInt(1, tecnicoID);
            ResultSet rs = ps.executeQuery();
            String datos[] = new String[10];
            while (rs.next()) {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                datos[3] = rs.getString(4);
                datos[4] = rs.getString(5);
                datos[5] = rs.getString(6);
                datos[6] = rs.getString(7);
                datos[7] = rs.getString(8);
                datos[8] = rs.getString(9);
                datos[9] = rs.getString(10);

                model.addRow(datos);

            }
            return model;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR");
            return null;

        }
    }

    public DefaultComboBoxModel mostrarEnComboBoxCliente(int iD) {
        DefaultComboBoxModel<Integer> model = new DefaultComboBoxModel();
        String sql = "SELECT TrabajoID FROM trabajo WHERE ClienteID = ? ";
        try {
            PreparedStatement ps = cx.prepareStatement(sql);
            ps.setInt(1, iD);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addElement(rs.getInt("TrabajoID"));
            }
            return model;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR");
            return null;

        }

    }

    public DefaultComboBoxModel mostrarEnComboBoxTecnico(int iD) {
        DefaultComboBoxModel<Integer> model = new DefaultComboBoxModel();
        String sql = "SELECT TrabajoID FROM trabajo WHERE TecnicoID = ? ";
        try {
            PreparedStatement ps = cx.prepareStatement(sql);
            ps.setInt(1, iD);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addElement(rs.getInt("TrabajoID"));
            }
            return model;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR");
            return null;

        }

    }

    public DefaultComboBoxModel mostrarEnComboBox() {
        DefaultComboBoxModel<Integer> model = new DefaultComboBoxModel();
        String sql = "SELECT TrabajoID FROM trabajo";
        try {
            Statement st = cx.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                model.addElement(rs.getInt("TrabajoID"));
            }
            return model;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERROR");
            return null;

        }

    }

    public void eliminarTrabajo(int trabajoID) {
        String sql = "DELETE FROM trabajo WHERE TrabajoID = ?";
        try (PreparedStatement preparedStatement = cx.prepareStatement(sql)) {
            preparedStatement.setInt(1, trabajoID);
            preparedStatement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Trabajo Cancelado Exitosamente");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void asignarTecnico(int trabajoID, int tecnicoID) {
        String sql = "UPDATE trabajo SET TecnicoID = ? WHERE TrabajoID = ?";
        try {
            PreparedStatement ps = cx.prepareStatement(sql);
            ps.setInt(1, tecnicoID);
            ps.setInt(2, trabajoID);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Técnico asignado correctamente al trabajo.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al asignar técnico: " + e.getMessage());
        }
    }

    public void renunciarTrabajo(int trabajoID) {
        String sql = "UPDATE trabajo SET TecnicoID = NULL WHERE TrabajoID = ?";
        try {
            PreparedStatement ps = cx.prepareStatement(sql);
            ps.setInt(1, trabajoID);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "El técnico ha renunciado al trabajo correctamente.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al renunciar al trabajo: " + e.getMessage());
        }
    }

    public void solucionarTrabajo(int trabajoID, String solucion, int precioF) {
        String sql = "UPDATE trabajo SET Solucion = ?, Presupuesto = Presupuesto + ? WHERE TrabajoID = ?";
        try {
            PreparedStatement preparedStatement = cx.prepareStatement(sql);
            preparedStatement.setString(1, solucion);
            preparedStatement.setInt(2, precioF);
            preparedStatement.setInt(3, trabajoID);
            preparedStatement.executeUpdate();
            JOptionPane.showMessageDialog(null, "El técnico ha solucionado el trabajo correctamente.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al solventar el trabajo: " + e.getMessage());

        }
    }

}
