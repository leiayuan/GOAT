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
public class Meny extends javax.swing.JFrame {

    private InfDB idb;
    private String inloggadAnvandare;
    private int aid;
    private boolean arProjektchef;

    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Meny.class.getName());

    /**
     * Creates new form Meny
     */
    public Meny(InfDB idb, String epost, int aid) {
        this.inloggadAnvandare = epost;
        this.idb = idb;
        this.aid = aid;
        initComponents();
        lblAnvandare.setText("Användare: " + epost);
        kontrolleraProjektchef();
        konfigureraMeny();
        
    }
 private void kontrolleraProjektchef() {
        try {
            String sql = "SELECT pid FROM projekt WHERE projektchef = " + aid;
            arProjektchef = idb.fetchSingle(sql) != null;
        } catch (InfException e) {
            arProjektchef = false;
        }
    }
 
 private void konfigureraMeny() {
        // Handläggarfunktioner – alltid synliga
        btnMinaUppgifter.setVisible(true);
        btnMinaProjekt.setVisible(true);
        btnProjektAvdelning.setVisible(true);
        btnPartners.setVisible(true);
        btnHallbarhetsmal.setVisible(true);
        btnPersonalAvdelning.setVisible(true);
        btnSokHandlaggare.setVisible(true);
        btnProjektDatum.setVisible(true);
        
        btnAndraProjekt.setVisible(arProjektchef);
        btnHanteraPartners.setVisible(arProjektchef);
        btnHanteraHandlaggare.setVisible(arProjektchef);
        btnStatistikProjekt.setVisible(arProjektchef);
        btnStatistikLand.setVisible(arProjektchef);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnMinaUppgifter = new javax.swing.JButton();
        btnMinaProjekt = new javax.swing.JButton();
        btnProjektAvdelning = new javax.swing.JButton();
        btnProjektDatum = new javax.swing.JButton();
        btnPartners = new javax.swing.JButton();
        btnHallbarhetsmal = new javax.swing.JButton();
        btnPersonalAvdelning = new javax.swing.JButton();
        btnSokHandlaggare = new javax.swing.JButton();
        btnAndraProjekt = new javax.swing.JButton();
        lblAnvandare = new javax.swing.JLabel();
        btnHanteraPartners = new javax.swing.JButton();
        btnHanteraHandlaggare = new javax.swing.JButton();
        btnStatistikProjekt = new javax.swing.JButton();
        btnStatistikLand = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnMinaUppgifter.setText("Mina uppgifter");
        btnMinaUppgifter.addActionListener(this::btnMinaUppgifterActionPerformed);

        btnMinaProjekt.setText("Mina projekt");
        btnMinaProjekt.addActionListener(this::btnMinaProjektActionPerformed);

        btnProjektAvdelning.setText("filtrerade projekt beroende på avdelning");
        btnProjektAvdelning.addActionListener(this::btnProjektAvdelningActionPerformed);

        btnProjektDatum.setText("Projekt inom datumspann");
        btnProjektDatum.addActionListener(this::btnProjektDatumActionPerformed);

        btnPartners.setText("Partners");
        btnPartners.addActionListener(this::btnPartnersActionPerformed);

        btnHallbarhetsmal.setText("Hallbarhetsmål");
        btnHallbarhetsmal.addActionListener(this::btnHallbarhetsmalActionPerformed);

        btnPersonalAvdelning.setText("Personal på min avdelning");
        btnPersonalAvdelning.addActionListener(this::btnPersonalAvdelningActionPerformed);

        btnSokHandlaggare.setText("Sök handläggare");
        btnSokHandlaggare.addActionListener(this::btnSokHandlaggareActionPerformed);

        btnAndraProjekt.setText("Ändra projekt");
        btnAndraProjekt.addActionListener(this::btnAndraProjektActionPerformed);

        lblAnvandare.setText("Anvandare");

        btnHanteraPartners.setText("Hantera partners");
        btnHanteraPartners.addActionListener(this::btnHanteraPartnersActionPerformed);

        btnHanteraHandlaggare.setText("Hantera handläggare");
        btnHanteraHandlaggare.addActionListener(this::btnHanteraHandlaggareActionPerformed);

        btnStatistikProjekt.setText("Projektkostnad (statistik)");
        btnStatistikProjekt.addActionListener(this::btnStatistikProjektActionPerformed);

        btnStatistikLand.setText("Kostnad per land");
        btnStatistikLand.addActionListener(this::btnStatistikLandActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnMinaUppgifter)
                            .addComponent(btnMinaProjekt)
                            .addComponent(btnProjektDatum))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAndraProjekt)
                        .addGap(171, 171, 171))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnPersonalAvdelning)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnProjektAvdelning)
                                    .addComponent(btnPartners)
                                    .addComponent(btnHallbarhetsmal)
                                    .addComponent(btnSokHandlaggare))
                                .addGap(51, 51, 51)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnStatistikProjekt)
                                    .addComponent(btnHanteraHandlaggare)
                                    .addComponent(btnStatistikLand)
                                    .addComponent(btnHanteraPartners))))
                        .addGap(0, 106, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(lblAnvandare)
                .addGap(139, 139, 139))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblAnvandare)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMinaUppgifter)
                    .addComponent(btnAndraProjekt))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMinaProjekt)
                    .addComponent(btnHanteraPartners))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnProjektAvdelning)
                    .addComponent(btnHanteraHandlaggare))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnProjektDatum)
                    .addComponent(btnStatistikProjekt))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnStatistikLand)
                    .addComponent(btnSokHandlaggare))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnPartners)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnHallbarhetsmal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnPersonalAvdelning)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMinaUppgifterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMinaUppgifterActionPerformed
        new MinaUppgifter(idb, aid).setVisible(true);
    }//GEN-LAST:event_btnMinaUppgifterActionPerformed

    private void btnMinaProjektActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMinaProjektActionPerformed
      new HandlaggareProjekt(idb, aid).setVisible(true);     
    }//GEN-LAST:event_btnMinaProjektActionPerformed

    private void btnProjektAvdelningActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProjektAvdelningActionPerformed
       new HandlaggareFiltreradProjektStatus(idb, aid).setVisible(true); 
    }//GEN-LAST:event_btnProjektAvdelningActionPerformed

    private void btnProjektDatumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProjektDatumActionPerformed
        new HandlaggareProjektDatum(idb, aid).setVisible(true);
    }//GEN-LAST:event_btnProjektDatumActionPerformed

    private void btnSokHandlaggareActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSokHandlaggareActionPerformed
        new SokHandlaggareAvdelning(idb, aid).setVisible(true);
    }//GEN-LAST:event_btnSokHandlaggareActionPerformed

    private void btnPartnersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPartnersActionPerformed
         new HandlaggarePartners(idb, aid).setVisible(true);
    }//GEN-LAST:event_btnPartnersActionPerformed

    private void btnHallbarhetsmalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHallbarhetsmalActionPerformed
       new AllaHallbarhetsmal(idb).setVisible(true); 
    }//GEN-LAST:event_btnHallbarhetsmalActionPerformed

    private void btnPersonalAvdelningActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPersonalAvdelningActionPerformed
       new HandlaggarePersonalAvdelning(idb, aid).setVisible(true);
    }//GEN-LAST:event_btnPersonalAvdelningActionPerformed

    private void btnAndraProjektActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAndraProjektActionPerformed
        new ProjektchefProjekt(idb, aid).setVisible(true); 
    }//GEN-LAST:event_btnAndraProjektActionPerformed

    private void btnHanteraPartnersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHanteraPartnersActionPerformed
       new ProjektchefTaBortPartner(idb, aid).setVisible(true);
    }//GEN-LAST:event_btnHanteraPartnersActionPerformed

    private void btnHanteraHandlaggareActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHanteraHandlaggareActionPerformed
       new ProjektchefTaBortHandlaggare(idb, aid).setVisible(true); 
    }//GEN-LAST:event_btnHanteraHandlaggareActionPerformed

    private void btnStatistikProjektActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStatistikProjektActionPerformed
        new ProjektchefStatistik(idb, aid).setVisible(true);
    }//GEN-LAST:event_btnStatistikProjektActionPerformed

    private void btnStatistikLandActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStatistikLandActionPerformed
        new ProjektchefKostnadLand(idb, aid).setVisible(true);
    }//GEN-LAST:event_btnStatistikLandActionPerformed

    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAndraProjekt;
    private javax.swing.JButton btnHallbarhetsmal;
    private javax.swing.JButton btnHanteraHandlaggare;
    private javax.swing.JButton btnHanteraPartners;
    private javax.swing.JButton btnMinaProjekt;
    private javax.swing.JButton btnMinaUppgifter;
    private javax.swing.JButton btnPartners;
    private javax.swing.JButton btnPersonalAvdelning;
    private javax.swing.JButton btnProjektAvdelning;
    private javax.swing.JButton btnProjektDatum;
    private javax.swing.JButton btnSokHandlaggare;
    private javax.swing.JButton btnStatistikLand;
    private javax.swing.JButton btnStatistikProjekt;
    private javax.swing.JLabel lblAnvandare;
    // End of variables declaration//GEN-END:variables
}
