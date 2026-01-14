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

public class ProjektchefTaBortPartner extends javax.swing.JFrame {
    
    private InfDB idb;
    private Integer aid;


    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ProjektchefTaBortPartner.class.getName());

    /**
     * Creates new form ProjektchefTaBortPartner
     */
    public ProjektchefTaBortPartner(InfDB idb, Integer aid) {
        this.idb = idb;
        this.aid = aid;
        initComponents();
        hamtaProjekt();
        hamtaAllaPartners();
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cbProjekt = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPartners = new javax.swing.JTable();
        cbAllaPartners = new javax.swing.JComboBox<>();
        btnLaggTillPartner = new javax.swing.JButton();
        btnTaBortPartner = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cbProjekt.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        tblPartners.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null},
                {null},
                {null},
                {null}
            },
            new String [] {
                "Partner"
            }
        ));
        jScrollPane1.setViewportView(tblPartners);

        cbAllaPartners.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnLaggTillPartner.setText("Lägg till");
        btnLaggTillPartner.addActionListener(this::btnLaggTillPartnerActionPerformed);

        btnTaBortPartner.setText("Ta bort");
        btnTaBortPartner.addActionListener(this::btnTaBortPartnerActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 25, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnLaggTillPartner)
                        .addGap(36, 36, 36)
                        .addComponent(btnTaBortPartner))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(cbProjekt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(28, 28, 28)
                            .addComponent(cbAllaPartners, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(192, 192, 192))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbProjekt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbAllaPartners, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(120, 120, 120)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLaggTillPartner)
                    .addComponent(btnTaBortPartner))
                .addContainerGap(124, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    private void btnLaggTillPartnerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaggTillPartnerActionPerformed
       if (cbProjekt.getSelectedItem() == null || cbAllaPartners.getSelectedItem() == null) return;

        String projektPid = cbProjekt.getSelectedItem().toString().split(" - ")[0];
        String partnerPid = cbAllaPartners.getSelectedItem().toString().split(" - ")[0];

        try {
            String sql =
                    "INSERT INTO projekt_partner (pid, partner_pid) " +
                    "VALUES (" + projektPid + ", " + partnerPid + ")";

            idb.insert(sql);
            hamtaPartnersForProjekt();

        } catch (InfException e) {
            JOptionPane.showMessageDialog(this, "Partner finns redan i projektet");
        }
 
 
    }//GEN-LAST:event_btnLaggTillPartnerActionPerformed

    private void btnTaBortPartnerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTaBortPartnerActionPerformed
    int rad = tblPartners.getSelectedRow();
        if (rad == -1) {
            JOptionPane.showMessageDialog(this, "Välj en partner att ta bort");
            return;
        }

        String partnerNamn = tblPartners.getValueAt(rad, 0).toString();
        String projektPid = cbProjekt.getSelectedItem().toString().split(" - ")[0];

        try {
            String sql =
                    "DELETE FROM projekt_partner " +
                    "WHERE pid = " + projektPid +
                    " AND partner_pid = (" +
                    "SELECT pid FROM partner WHERE namn = '" + partnerNamn + "')";

            idb.delete(sql);
            hamtaPartnersForProjekt();

        } catch (InfException e) {
            JOptionPane.showMessageDialog(this, "Kunde inte ta bort partner");
        }
    }//GEN-LAST:event_btnTaBortPartnerActionPerformed
 
private void hamtaProjekt() {
        try {
            String sql =
                    "SELECT pid, projektnamn FROM projekt " +
                    "WHERE projektchef = " + aid;

            ArrayList<HashMap<String, String>> rader = idb.fetchRows(sql);

            cbProjekt.removeAllItems();
            for (HashMap<String, String> rad : rader) {
                cbProjekt.addItem(rad.get("pid") + " - " + rad.get("projektnamn"));
            }

        } catch (InfException e) {
            JOptionPane.showMessageDialog(this, "Kunde inte hämta projekt");
        }
    }

    private void hamtaAllaPartners() {
        try {
            String sql = "SELECT pid, namn FROM partner";
            ArrayList<HashMap<String, String>> rader = idb.fetchRows(sql);

            cbAllaPartners.removeAllItems();
            for (HashMap<String, String> rad : rader) {
                cbAllaPartners.addItem(rad.get("pid") + " - " + rad.get("namn"));
            }

        } catch (InfException e) {
            JOptionPane.showMessageDialog(this, "Kunde inte hämta partners");
        }
    }

    private void hamtaPartnersForProjekt() {
        if (cbProjekt.getSelectedItem() == null) return;

        String projektVal = cbProjekt.getSelectedItem().toString();
        String projektPid = projektVal.split(" - ")[0];

        try {
            String sql =
                    "SELECT pa.namn FROM partner pa " +
                    "JOIN projekt_partner pp ON pa.pid = pp.partner_pid " +
                    "WHERE pp.pid = " + projektPid;

            ArrayList<HashMap<String, String>> rader = idb.fetchRows(sql);

            DefaultTableModel modell = (DefaultTableModel) tblPartners.getModel();
            modell.setRowCount(0);

            for (HashMap<String, String> rad : rader) {
                modell.addRow(new Object[]{rad.get("namn")});
            }

        } catch (InfException e) {
            JOptionPane.showMessageDialog(this, "Kunde inte hämta projektets partners");
        }
    }
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLaggTillPartner;
    private javax.swing.JButton btnTaBortPartner;
    private javax.swing.JComboBox<String> cbAllaPartners;
    private javax.swing.JComboBox<String> cbProjekt;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPartners;
    // End of variables declaration//GEN-END:variables
}

