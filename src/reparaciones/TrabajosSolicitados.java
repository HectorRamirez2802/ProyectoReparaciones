package reparaciones;
public class TrabajosSolicitados extends javax.swing.JFrame {

    TrabajoDAO ttb = new TrabajoDAO();
    int idCliente;

    public TrabajosSolicitados(int idCliente) {
        initComponents();
        this.idCliente = idCliente;
        visorBD.setModel(ttb.mostrarparaUsuario(idCliente));
        selectorT.setModel(ttb.mostrarEnComboBoxCliente(idCliente));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        visorBD = new javax.swing.JTable();
        salirLabel = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cancelarB = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        selectorT = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        bg.setBackground(new java.awt.Color(255, 204, 204));
        bg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("Trabajos Solicitados");
        bg.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 0, 350, 60));

        visorBD.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(visorBD);

        bg.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 900, 270));

        salirLabel.setBackground(new java.awt.Color(0, 0, 0));
        salirLabel.setFont(new java.awt.Font("SansSerif", 0, 28)); // NOI18N
        salirLabel.setText(" x");
        salirLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                salirLabelMouseClicked(evt);
            }
        });
        bg.add(salirLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setText("Cancelar Trabajo:");
        bg.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, -1, -1));

        cancelarB.setText("Cancelar");
        cancelarB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelarBActionPerformed(evt);
            }
        });
        bg.add(cancelarB, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 2, 10)); // NOI18N
        jLabel3.setText("(En caso de que un técnico haya tomado su caso, no se podra devolver el dinero de la revisión. Favor de extremar sus precauciones)");
        bg.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 150, 580, 20));

        selectorT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        bg.add(selectorT, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 80, -1, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, 915, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, 462, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void salirLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salirLabelMouseClicked
        new InterfazCliente(idCliente).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_salirLabelMouseClicked

    private void cancelarBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelarBActionPerformed
        int trabajoID = (int) selectorT.getSelectedItem();
        System.out.println(trabajoID);
        ttb.eliminarTrabajo(trabajoID);
        new InterfazCliente(idCliente).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_cancelarBActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    private javax.swing.JButton cancelarB;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel salirLabel;
    private javax.swing.JComboBox<String> selectorT;
    private javax.swing.JTable visorBD;
    // End of variables declaration//GEN-END:variables
}
