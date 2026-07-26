package reparaciones;

public class BuscarTrabajos extends javax.swing.JFrame {

    TrabajoDAO ttb = new TrabajoDAO();
    int idTecnico;

    public BuscarTrabajos(int idTecnico) {
        initComponents();
        this.idTecnico = idTecnico;
        visorBD.setModel(ttb.mostrar());
        selectorT.setModel(ttb.mostrarEnComboBox());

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
        eliminarT = new javax.swing.JButton();
        selectorT = new javax.swing.JComboBox<>();
        tomarT = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        bg.setBackground(new java.awt.Color(255, 204, 153));
        bg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel1.setText("Buscar Trabajos");
        bg.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 0, 270, 60));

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

        eliminarT.setText("Eliminar Trabajo");
        eliminarT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarTActionPerformed(evt);
            }
        });
        bg.add(eliminarT, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 130, 190, 30));

        selectorT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        bg.add(selectorT, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 80, -1, 40));

        tomarT.setText("Tomar Trabajo");
        tomarT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tomarTActionPerformed(evt);
            }
        });
        bg.add(tomarT, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 190, 30));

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

    private void eliminarTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_eliminarTActionPerformed
        int trabajoID = (int) selectorT.getSelectedIndex();
        System.out.println(trabajoID);
        ttb.eliminarTrabajo(trabajoID);        
        new InterfazTecnico(idTecnico).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_eliminarTActionPerformed

    private void tomarTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tomarTActionPerformed
        ttb.asignarTecnico((int) selectorT.getSelectedItem(), idTecnico);
        new InterfazTecnico(idTecnico).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_tomarTActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    private javax.swing.JButton eliminarT;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel salirLabel;
    private javax.swing.JComboBox<String> selectorT;
    private javax.swing.JButton tomarT;
    private javax.swing.JTable visorBD;
    // End of variables declaration//GEN-END:variables
}
