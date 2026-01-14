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
public class ProjektchefKostnadLand extends javax.swing.JFrame {
    
    private InfDB idb;

    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ProjektchefKostnadLand.class.getName());

    /**
     * Creates new form ProjektchefKostnadLand
     */
    public ProjektchefKostnadLand(InfDB idb, Integer aid) {
        this.idb = idb;
        initComponents();
        hamtaProjekt();
        tomTabell();
        cbProjekt.addActionListener(e -> hamtaStatistik());
    }
    
    private void tomTabell() {
    DefaultTableModel modell =
            (DefaultTableModel) tblStatistikLand.getModel();
    modell.setRowCount(0);
}
    
    private void hamtaProjekt() {
        try {
            String sql =
                "SELECT pid, projektnamn FROM projekt";

            ArrayList<HashMap<String, String>> rader = idb.fetchRows(sql);

            cbProjekt.removeAllItems();
            cbProjekt.addItem("Alla projekt");

            for (HashMap<String, String> rad : rader) {
                cbProjekt.addItem(
                        rad.get("pid") + " - " + rad.get("projektnamn")
                );
            }

        } catch (InfException e) {
            JOptionPane.showMessageDialog(this,
                    "Kunde inte hämta projekt");
        }
    }
    
   private void hamtaStatistik() {

        try {
            String villkor = "";

            if (!cbProjekt.getSelectedItem().equals("Alla projekt")) {
                String pid =
                        cbProjekt.getSelectedItem().toString().split(" - ")[0];
                villkor = "WHERE p.pid = " + pid;
            }

            String sql =
                "SELECT p.projektnamn, l.namn AS namn, p.kostnad " +
                "FROM projekt p " +
                "JOIN land l ON p.land = l.lid " +
                villkor;

            ArrayList<HashMap<String, String>> rader =
                    idb.fetchRows(sql);

            DefaultTableModel modell =
                    (DefaultTableModel) tblStatistikLand.getModel();
            modell.setRowCount(0);

            for (HashMap<String, String> rad : rader) {

                String kostnad = rad.get("kostnad");
                if (kostnad == null) kostnad = "0";

                modell.addRow(new Object[]{
                        rad.get("namn"),
                        rad.get("projektnamn"),
                        kostnad
                });
            }

        } catch (InfException e) {
            JOptionPane.showMessageDialog(this,
                    "Kunde inte hämta statistik");
        }
    } 


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblStatistikLand = new javax.swing.JTable();
        cbProjekt = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblStatistikLand.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Land", "Projekt", "Total kostnad (kr)"
            }
        ));
        jScrollPane1.setViewportView(tblStatistikLand);

        cbProjekt.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(cbProjekt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(cbProjekt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(53, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cbProjekt;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblStatistikLand;
    // End of variables declaration//GEN-END:variables
}
