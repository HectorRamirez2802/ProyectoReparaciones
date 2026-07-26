package reparaciones;

public class InterfazTecnico extends javax.swing.JFrame {

    int idTecnico;
    TecnicoDAO tb = new TecnicoDAO();

    public InterfazTecnico(int idTecnico) {
        initComponents();
        this.idTecnico = idTecnico;
        String nombreTecnico = tb.getNombre(idTecnico);
        jLabel1.setText(jLabel1.getText() + " " + nombreTecnico);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        buscarT = new javax.swing.JButton();
        pendienT = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        cerrarSes = new javax.swing.JButton();
        renuncia = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        buscarT.setText("Buscar Trabajos");
        buscarT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarTActionPerformed(evt);
            }
        });
        jPanel1.add(buscarT, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 210, 20));

        pendienT.setText("Trabajos Pendientes");
        pendienT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pendienTActionPerformed(evt);
            }
        });
        jPanel1.add(pendienT, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 210, 20));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("Bienvenido: ");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        cerrarSes.setText("Cerrar Sesion");
        cerrarSes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cerrarSesActionPerformed(evt);
            }
        });
        jPanel1.add(cerrarSes, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 280, -1, -1));

        renuncia.setText("Solicitar Renuncia");
        renuncia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                renunciaActionPerformed(evt);
            }
        });
        jPanel1.add(renuncia, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 310, -1, -1));

        jPanel2.setBackground(new java.awt.Color(204, 204, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 558, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 68, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 560, 70));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/fondo.jpg"))); // NOI18N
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

    private void buscarTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarTActionPerformed
        new BuscarTrabajos(idTecnico).setVisible(true);
        setVisible(false);

    }//GEN-LAST:event_buscarTActionPerformed

    private void cerrarSesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cerrarSesActionPerformed
        idTecnico = 0;
        new Inicio().setVisible(true);
        setVisible(false);    }//GEN-LAST:event_cerrarSesActionPerformed

    private void renunciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_renunciaActionPerformed
        tb.renuncia(idTecnico);
        new Inicio().setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_renunciaActionPerformed

    private void pendienTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pendienTActionPerformed
        new TrabajosPendientes(idTecnico).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_pendienTActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buscarT;
    private javax.swing.JButton cerrarSes;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton pendienT;
    private javax.swing.JButton renuncia;
    // End of variables declaration//GEN-END:variables
}
