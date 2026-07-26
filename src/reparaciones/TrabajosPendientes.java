package reparaciones;

public class TrabajosPendientes extends javax.swing.JFrame {

    TrabajoDAO ttb = new TrabajoDAO();
    int idTecnico;

    public TrabajosPendientes(int idTecnico) {
        initComponents();
        this.idTecnico = idTecnico;
        visorBD.setModel(ttb.mostrarparaTecnico(idTecnico));
        selectorT.setModel(ttb.mostrarEnComboBoxTecnico(idTecnico));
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
        renunciarT = new javax.swing.JButton();
        selectorT = new javax.swing.JComboBox<>();
        solucionarT1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        bg.setBackground(new java.awt.Color(204, 153, 255));
        bg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("Trabajos Pendientes");
        bg.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 0, 350, 60));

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
        jLabel2.setText("Seleccionar Trabajo:");
        bg.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, -1, -1));

        renunciarT.setText("Renunciar al Trabajo");
        renunciarT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                renunciarTActionPerformed(evt);
            }
        });
        bg.add(renunciarT, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 130, 190, 30));

        selectorT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        bg.add(selectorT, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 80, -1, 40));

        solucionarT1.setText("Solucionar Trabajo");
        solucionarT1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                solucionarT1ActionPerformed(evt);
            }
        });
        bg.add(solucionarT1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 190, 30));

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
        new InterfazTecnico(idTecnico).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_salirLabelMouseClicked

    private void renunciarTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_renunciarTActionPerformed
        ttb.renunciarTrabajo((int) selectorT.getSelectedItem());
        new InterfazTecnico(idTecnico).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_renunciarTActionPerformed

    private void solucionarT1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_solucionarT1ActionPerformed
        new SolucionarTrabajo(idTecnico, (int) selectorT.getSelectedItem()).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_solucionarT1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton renunciarT;
    private javax.swing.JLabel salirLabel;
    private javax.swing.JComboBox<String> selectorT;
    private javax.swing.JButton solucionarT1;
    private javax.swing.JTable visorBD;
    // End of variables declaration//GEN-END:variables
}
