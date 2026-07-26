package reparaciones;
public class InterfazCliente extends javax.swing.JFrame {

    int idCliente;
    ClienteDAO cb = new ClienteDAO();
    
    public InterfazCliente(int idCliente) {
        initComponents();
        this.idCliente = idCliente;
        String nombreCliente = cb.getNombre(idCliente);
        jLabel1.setText(jLabel1.getText() + " " + nombreCliente);
        
    }
    

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        regisTrabajo = new javax.swing.JButton();
        trabajosSoli = new javax.swing.JButton();
        eliminarC = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        logout = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        regisTrabajo.setText("Registrar Trabajo");
        regisTrabajo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                regisTrabajoActionPerformed(evt);
            }
        });
        jPanel1.add(regisTrabajo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 210, -1));

        trabajosSoli.setText("Trabajos Solicitados");
        trabajosSoli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                trabajosSoliActionPerformed(evt);
            }
        });
        jPanel1.add(trabajosSoli, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 220, -1));

        eliminarC.setText("Eliminar Cuenta");
        eliminarC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarCActionPerformed(evt);
            }
        });
        jPanel1.add(eliminarC, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 120, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("Bienvenido: ");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        logout.setText("Cerrar Sesion");
        logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutActionPerformed(evt);
            }
        });
        jPanel1.add(logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 230, 110, -1));

        jPanel2.setBackground(new java.awt.Color(255, 204, 204));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 560, 70));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/fondo3.jpg"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 560, 400));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void regisTrabajoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regisTrabajoActionPerformed
        new EncargarTrabajo(idCliente).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_regisTrabajoActionPerformed

    private void logoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutActionPerformed
        idCliente = 0;
        new Inicio().setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_logoutActionPerformed

    private void eliminarCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarCActionPerformed
        cb.eliminarUsuario(idCliente);
        new Inicio().setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_eliminarCActionPerformed

    private void trabajosSoliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_trabajosSoliActionPerformed
        new TrabajosSolicitados(idCliente).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_trabajosSoliActionPerformed

  
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton eliminarC;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton logout;
    private javax.swing.JButton regisTrabajo;
    private javax.swing.JButton trabajosSoli;
    // End of variables declaration//GEN-END:variables
}
