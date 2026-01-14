/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ngo2026;

import oru.inf.InfDB;
import oru.inf.InfException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author leiayuan
 */
public class ProjektchefStatistik extends javax.swing.JFrame {
     private InfDB idb;
    private Integer aid;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ProjektchefStatistik.class.getName());

    /**
     * Creates new form ProjektchefStatistik
     */
    public ProjektchefStatistik(InfDB idb, Integer aid) {
        this.idb = idb;
        this.aid = aid;
        initComponents();
        hamtaStatistik(); 
    }
    
    private void hamtaStatistik() {
    try {
        String sql =
                "SELECT pid, projektnamn, kostnad " +
                "FROM projekt " +
                "WHERE projektchef = " + aid;

        ArrayList<HashMap<String, String>> rader = idb.fetchRows(sql);

        DefaultTableModel modell = (DefaultTableModel) tblStatistik.getModel();
        modell.setRowCount(0);

        for (HashMap<String, String> rad : rader) {

            String kostnad = rad.get("kostnad");
            if (kostnad == null) {
                kostnad = "0";
            }

            modell.addRow(new Object[]{
                    rad.get("pid"),
                    rad.get("projektnamn"),
                    kostnad
            });
        }

    } catch (InfException e) {
        JOptionPane.showMessageDialog(this, "Kunde inte hämta statistik");
    }
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblStatistik = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblStatistik.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Pid", "Projektnamn", "Total kostnad (kr)"
            }
        ));
        jScrollPane1.setViewportView(tblStatistik);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(178, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblStatistik;
    // End of variables declaration//GEN-END:variables
}
