/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ngo2026;

import oru.inf.InfDB;
import oru.inf.InfException;
import javax.swing.JOptionPane;

/**
 *
 * @author leiayuan
 */
public class MinaUppgifter extends javax.swing.JFrame {
    private InfDB idb;
    private Integer aid;
    
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MinaUppgifter.class.getName());

    /**
     * Creates new form MinaUppgifter
     */
    public MinaUppgifter(InfDB idb, Integer aid) {
        
        this.idb = idb;
        this.aid = aid;
        initComponents();
        hamtaUppgifter();
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tfNamn = new javax.swing.JTextField();
        tfEpost = new javax.swing.JTextField();
        btnSpara = new javax.swing.JButton();
        tfTelefon = new javax.swing.JTextField();
        tfAdress = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnSpara.setText("Spara uppgifter");
        btnSpara.addActionListener(this::btnSparaActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(179, 179, 179)
                        .addComponent(btnSpara))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(tfNamn, javax.swing.GroupLayout.DEFAULT_SIZE, 178, Short.MAX_VALUE)
                            .addComponent(tfEpost))
                        .addGap(72, 72, 72)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(tfTelefon, javax.swing.GroupLayout.DEFAULT_SIZE, 209, Short.MAX_VALUE)
                            .addComponent(tfAdress))))
                .addContainerGap(97, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(95, 95, 95)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tfTelefon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfNamn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tfAdress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfEpost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 82, Short.MAX_VALUE)
                .addComponent(btnSpara, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(68, 68, 68))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSparaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSparaActionPerformed
    
        String telefon = tfTelefon.getText();
        String adress = tfAdress.getText();
        String namn = tfNamn.getText();
        String epost = tfEpost.getText();
        
        if (!Validering.arInteTom(namn, "Namn")) return;
        if (!Validering.arText(namn, "Namn")) return;

        if (!Validering.arInteTom(epost, "E-post")) return;
        if (!Validering.arEpost(epost)) return;

        if (!Validering.arInteTom(telefon, "Telefon")) return;
        if (!Validering.arTelefon(telefon)) return;

        if (!Validering.arInteTom(adress, "Adress")) return;
        try {
        

        String sql =
              "UPDATE anstalld SET " +
              "fornamn = '" + namn.split(" ")[0] + "', " +
              "efternamn = '" + namn.split(" ")[1] + "', " +
              "epost = '" + epost + "', " +
              "telefon = '" + telefon + "', " +
              "adress = '" + adress + "' " +
              "WHERE aid = " + aid;

        idb.update(sql);

        JOptionPane.showMessageDialog(this, "Uppgifter sparades!");

    } catch (InfException ex) {
        JOptionPane.showMessageDialog(this, "Kunde inte spara uppgifter");
    }
        
    }//GEN-LAST:event_btnSparaActionPerformed
    private void hamtaUppgifter() {
        
        
    try {
        String sql = 
    "SELECT fornamn, efternamn, epost, telefon, adress " +
    "FROM anstalld " +
    "WHERE aid = " + aid;

        var rad = idb.fetchRow(sql);

        tfNamn.setText(rad.get("fornamn") + " " + rad.get("efternamn"));
        tfEpost.setText(rad.get("epost"));
        tfTelefon.setText(rad.get("telefon"));
        tfAdress.setText(rad.get("adress"));
        

    } catch (InfException ex) {
        JOptionPane.showMessageDialog(this, "Kunde inte hämta uppgifter");
    }
}
    /**
     * @param args the command line arguments
     */
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSpara;
    private javax.swing.JTextField tfAdress;
    private javax.swing.JTextField tfEpost;
    private javax.swing.JTextField tfNamn;
    private javax.swing.JTextField tfTelefon;
    // End of variables declaration//GEN-END:variables
}
