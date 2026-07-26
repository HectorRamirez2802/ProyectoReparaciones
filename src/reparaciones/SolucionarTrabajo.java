package reparaciones;

import javax.swing.JOptionPane;

/**
 *
 * @author hecto
 */
public class SolucionarTrabajo extends javax.swing.JFrame {

    int tecnicoID, trabajoID;
    TecnicoDAO tb = new TecnicoDAO();
    TrabajoDAO ttb = new TrabajoDAO();

    public SolucionarTrabajo(int tecnicoID, int trabajoID) {
        initComponents();
        this.tecnicoID = tecnicoID;
        this.trabajoID = trabajoID;
        nombreC.setText(tb.getNombre(tecnicoID));
        correoC.setText(tb.getCorreo(tecnicoID));
        idC.setText(String.valueOf(tecnicoID));
        telC.setText(tb.getTelefono(tecnicoID));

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
        jSeparator2 = new javax.swing.JSeparator();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        salirLabel = new javax.swing.JLabel();
        enviarSoli = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        telC = new javax.swing.JTextField();
        costF = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        sol = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        bg.setBackground(new java.awt.Color(204, 204, 255));
        bg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Rellena con la información correspondiente");
        bg.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Datos del Tecnico:");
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
        jLabel6.setText("Solucion al Problema");
        bg.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, -1, -1));

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        bg.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 430, 380, 10));

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        bg.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 380, 10));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 2, 10)); // NOI18N
        jLabel10.setText("Asegurate de dar solución optima al cliente");
        bg.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, -1, -1));

        jLabel11.setText("Costo por Compostura:");
        bg.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, 130, 30));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 2, 10)); // NOI18N
        jLabel12.setText("(Asegurese de cobrar lo que es, no sea tranza por favor y gracias :) )");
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
        bg.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 440, 10, 30));

        jLabel14.setText("Teléfono");
        bg.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, -1, -1));

        telC.setEditable(false);
        telC.setEnabled(false);
        bg.add(telC, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 150, -1));
        bg.add(costF, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 440, 40, 30));

        sol.setColumns(20);
        sol.setRows(5);
        jScrollPane1.setViewportView(sol);

        bg.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, 380, 230));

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
        new InterfazTecnico(tecnicoID).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_salirLabelMouseClicked

    private void enviarSoliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enviarSoliActionPerformed
        ttb.solucionarTrabajo(trabajoID, sol.getText(), Integer.parseInt(costF.getText()));
        new InterfazTecnico(tecnicoID).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_enviarSoliActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    private javax.swing.JTextField correoC;
    private javax.swing.JTextField costF;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JTextField nombreC;
    private javax.swing.JLabel salirLabel;
    private javax.swing.JTextArea sol;
    private javax.swing.JTextField telC;
    // End of variables declaration//GEN-END:variables
}
