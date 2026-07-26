package reparaciones;

import javax.swing.JOptionPane;

/**
 *
 * @author hecto
 */
public class EncargarTrabajo extends javax.swing.JFrame {

    int idCliente;
    ClienteDAO cb = new ClienteDAO();
    TrabajoDAO ttb = new TrabajoDAO();

    public EncargarTrabajo(int idCliente) {
        initComponents();
        this.idCliente = idCliente;
        nombreC.setText(cb.getNombre(idCliente));
        correoC.setText(cb.getCorreo(idCliente));
        idC.setText(String.valueOf(idCliente));
        telC.setText(cb.getTelefono(idCliente));

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        correoC = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        nombreC = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        idC = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        model = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        salirLabel = new javax.swing.JLabel();
        enviarSoli = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        telC = new javax.swing.JTextField();
        costoTemp = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        desc = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        carac = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        bg.setBackground(new java.awt.Color(255, 204, 204));
        bg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Rellena con la información correspondiente");
        bg.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Datos del Usuario:");
        bg.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, -1, -1));

        correoC.setEditable(false);
        correoC.setEnabled(false);
        bg.add(correoC, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 80, 210, -1));

        jLabel3.setText("Nombre:");
        bg.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, -1, -1));

        jLabel4.setText("Correo:");
        bg.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, -1, -1));

        nombreC.setEditable(false);
        nombreC.setEnabled(false);
        bg.add(nombreC, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 150, -1));

        jLabel5.setText("ClienteID:");
        bg.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 110, -1, -1));

        idC.setEditable(false);
        idC.setEnabled(false);
        bg.add(idC, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 130, 60, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setText("Información del Dispositivo:");
        bg.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, -1, -1));

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        bg.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 430, 380, 10));

        jLabel7.setText("Descripción del Problema:");
        bg.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 330, -1, -1));

        jLabel8.setText("Modelo:");
        bg.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, -1, -1));
        bg.add(model, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 380, 30));

        jLabel9.setText("Caracteristicas:");
        bg.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, -1, -1));

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        bg.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 380, 10));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 2, 10)); // NOI18N
        jLabel10.setText("Tu información esta protegida y cifrada por la compañia");
        bg.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 20, -1, -1));

        jLabel11.setText("Costo por Revisión:");
        bg.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, -1, 30));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 2, 10)); // NOI18N
        jLabel12.setText("(El costo final podra visualizarlo en cuanto un técnico tome su caso)");
        bg.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 470, -1, 20));

        salirLabel.setBackground(new java.awt.Color(0, 0, 0));
        salirLabel.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        salirLabel.setText(" x");
        salirLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                salirLabelMouseClicked(evt);
            }
        });
        bg.add(salirLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 30, -1));

        enviarSoli.setText("Enviar");
        enviarSoli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enviarSoliActionPerformed(evt);
            }
        });
        bg.add(enviarSoli, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 470, -1, -1));

        jLabel13.setText("$");
        bg.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 440, 10, 30));

        jLabel14.setText("Teléfono");
        bg.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, -1, -1));

        telC.setEditable(false);
        telC.setEnabled(false);
        bg.add(telC, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 150, -1));

        costoTemp.setEditable(false);
        costoTemp.setText("100");
        costoTemp.setEnabled(false);
        bg.add(costoTemp, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 440, 40, 30));

        desc.setColumns(20);
        desc.setRows(5);
        jScrollPane1.setViewportView(desc);

        bg.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 380, 70));

        carac.setColumns(20);
        carac.setRows(5);
        jScrollPane2.setViewportView(carac);

        bg.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, 380, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void salirLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salirLabelMouseClicked
        new InterfazCliente(idCliente).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_salirLabelMouseClicked

    private void enviarSoliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enviarSoliActionPerformed

        if (model.getText().isEmpty() || carac.getText().isEmpty() || desc.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Llena los campos solicitados");
        } else {
            Trabajo t = new Trabajo();
            t.setClienteID(idCliente);
            t.setDescripcion(desc.getText());
            t.setCaracteristicas(carac.getText());
            t.setModelo(model.getText());
            t.setPresupuesto(Integer.parseInt(costoTemp.getText()));

            ttb.creaTrabajo(t);
            JOptionPane.showMessageDialog(null, "Trabajo creado exitosamente");

            new InterfazCliente(idCliente).setVisible(true);
            setVisible(false);
        }

    }//GEN-LAST:event_enviarSoliActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    private javax.swing.JTextArea carac;
    private javax.swing.JTextField correoC;
    private javax.swing.JTextField costoTemp;
    private javax.swing.JTextArea desc;
    private javax.swing.JButton enviarSoli;
    private javax.swing.JTextField idC;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTextField model;
    private javax.swing.JTextField nombreC;
    private javax.swing.JLabel salirLabel;
    private javax.swing.JTextField telC;
    // End of variables declaration//GEN-END:variables
}
