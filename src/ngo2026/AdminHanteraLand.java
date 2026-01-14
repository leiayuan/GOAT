/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ngo2026;

import oru.inf.InfDB;
import oru.inf.InfException;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.awt.event.ActionListener;

/**
 *
 * @author leiayuan
 */
public class AdminHanteraLand extends javax.swing.JFrame {
    
    private InfDB idb;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminHanteraLand.class.getName());

    /**
     * Creates new form AdminHanteraLand
     */
    public AdminHanteraLand(InfDB idb) {
        this.idb = idb;
        initComponents();
        hamtaLander();
        cbLand.addActionListener(e -> hamtaValtLand());
        btnSpara.addActionListener(e -> sparaLand());
    }
    
 private void hamtaLander() {
    ActionListener[] listeners = cbLand.getActionListeners();
    for (ActionListener al : listeners) {
        cbLand.removeActionListener(al);
    }

    try {
        cbLand.removeAllItems();
        cbLand.addItem("Nytt land");

        String sql = "SELECT lid, namn FROM land";
        ArrayList<HashMap<String, String>> rader = idb.fetchRows(sql);

        for (HashMap<String, String> rad : rader) {
            cbLand.addItem(rad.get("lid") + " - " + rad.get("namn"));
        }

        cbLand.setSelectedIndex(0); 

    } catch (InfException e) {
        JOptionPane.showMessageDialog(this, "Kunde inte hämta länder");
    }

    for (ActionListener al : listeners) {
        cbLand.addActionListener(al);
    }
    
}

 private void hamtaValtLand() {
    if (cbLand.getSelectedItem().equals("Nytt land")) {
        rensaFalt();
        return;
    }

    try {
        String lid = cbLand.getSelectedItem().toString().split(" - ")[0];

        String sql = "SELECT * FROM land WHERE lid = " + lid;
        HashMap<String, String> rad = idb.fetchRow(sql);

        tfNamn.setText(rad.get("namn"));
        tfSprak.setText(rad.get("sprak"));
        tfValuta.setText(rad.get("valuta"));
        tfTidszon.setText(rad.get("tidszon"));
        tfPolitiskStruktur.setText(rad.get("politisk_struktur"));
        tfEkonomi.setText(rad.get("ekonomi"));

    } catch (InfException e) {
        JOptionPane.showMessageDialog(this, "Kunde inte hämta land");
    }
}

private int hamtaNyttLandId() throws InfException {
    String sql = "SELECT MAX(lid) AS maxLid FROM land";
    HashMap<String, String> rad = idb.fetchRow(sql);
    return Integer.parseInt(rad.get("maxLid")) + 1;
}

private void sparaLand() {

    if (!Validering.arInteTom(tfNamn.getText(), "Namn")) return;
    if (!Validering.arText(tfNamn.getText(), "Namn")) return;

    if (!Validering.arInteTom(tfSprak.getText(), "Språk")) return;
    if (!Validering.arText(tfSprak.getText(), "Språk")) return;

    if (!Validering.arInteTom(tfValuta.getText(), "Valuta")) return;
    if (!Validering.arDecimal(tfValuta.getText(), "Valuta")) return;

    if (!Validering.arInteTom(tfTidszon.getText(), "Tidszon")) return;

    if (!Validering.arInteTom(tfPolitiskStruktur.getText(), "Politisk struktur")) return;
    if (!Validering.arText(tfPolitiskStruktur.getText(), "Politisk struktur")) return;

    if (!Validering.arInteTom(tfEkonomi.getText(), "Ekonomi")) return;
    if (!Validering.arText(tfEkonomi.getText(), "Ekonomi")) return;
    
       
    try {
        if (cbLand.getSelectedItem().equals("Nytt land")) {

            int nyttLid = hamtaNyttLandId();

            String sql =
                "INSERT INTO land (lid, namn, sprak, valuta, tidszon, politisk_struktur, ekonomi) VALUES (" +
                nyttLid + ", " +
                "'" + tfNamn.getText() + "', " +
                "'" + tfSprak.getText() + "', " +
                "'" + tfValuta.getText() + "', " +
                "'" + tfTidszon.getText() + "', " +
                "'" + tfPolitiskStruktur.getText() + "', " +
                "'" + tfEkonomi.getText() + "')";

            idb.insert(sql);
            JOptionPane.showMessageDialog(this, "Land tillagt");

        } else {

            String lid = cbLand.getSelectedItem().toString().split(" - ")[0];

            String sql =
                "UPDATE land SET " +
                "namn='" + tfNamn.getText() + "', " +
                "sprak='" + tfSprak.getText() + "', " +
                "valuta='" + tfValuta.getText() + "', " +
                "tidszon='" + tfTidszon.getText() + "', " +
                "politisk_struktur='" + tfPolitiskStruktur.getText() + "', " +
                "ekonomi='" + tfEkonomi.getText() + "' " +
                "WHERE lid=" + lid;

            idb.update(sql);
            JOptionPane.showMessageDialog(this, "Land uppdaterat");
        }

        hamtaLander();
        rensaFalt();

    } catch (InfException e) {
        JOptionPane.showMessageDialog(this,
            "Kunde inte spara land.\n" + e.getMessage());
    }
}

private void rensaFalt() {
    tfNamn.setText("");
    tfSprak.setText("");
    tfValuta.setText("");
    tfTidszon.setText("");
    tfPolitiskStruktur.setText("");
    tfEkonomi.setText("");
}

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cbLand = new javax.swing.JComboBox<>();
        lblNamn = new javax.swing.JLabel();
        lblSprak = new javax.swing.JLabel();
        lblValuta = new javax.swing.JLabel();
        lblEkonomi = new javax.swing.JLabel();
        lblTidszon = new javax.swing.JLabel();
        lblPolitiskStruktur = new javax.swing.JLabel();
        tfNamn = new javax.swing.JTextField();
        tfSprak = new javax.swing.JTextField();
        tfValuta = new javax.swing.JTextField();
        tfTidszon = new javax.swing.JTextField();
        tfPolitiskStruktur = new javax.swing.JTextField();
        tfEkonomi = new javax.swing.JTextField();
        btnSpara = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cbLand.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        lblNamn.setText("Namn");

        lblSprak.setText("Språk");

        lblValuta.setText("Valuta");

        lblEkonomi.setText("Ekonomi");

        lblTidszon.setText("Tidszon");

        lblPolitiskStruktur.setText("Politisk struktur");

        btnSpara.setText("Spara");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(cbLand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblValuta)
                                .addGap(51, 51, 51)
                                .addComponent(tfValuta))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblNamn)
                                .addGap(53, 53, 53)
                                .addComponent(tfNamn, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblSprak)
                                .addGap(53, 53, 53)
                                .addComponent(tfSprak, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(161, 161, 161)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(lblTidszon)
                            .addGap(79, 79, 79))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblPolitiskStruktur)
                            .addGap(34, 34, 34)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblEkonomi)
                        .addGap(74, 74, 74)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSpara)
                    .addComponent(tfEkonomi, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(tfPolitiskStruktur, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                        .addComponent(tfTidszon)))
                .addContainerGap(64, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(cbLand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNamn)
                    .addComponent(lblTidszon)
                    .addComponent(tfNamn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfTidszon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSprak)
                    .addComponent(lblPolitiskStruktur)
                    .addComponent(tfPolitiskStruktur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tfSprak, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblEkonomi)
                            .addComponent(tfEkonomi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfValuta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblValuta))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addComponent(btnSpara)
                .addGap(36, 36, 36))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSpara;
    private javax.swing.JComboBox<String> cbLand;
    private javax.swing.JLabel lblEkonomi;
    private javax.swing.JLabel lblNamn;
    private javax.swing.JLabel lblPolitiskStruktur;
    private javax.swing.JLabel lblSprak;
    private javax.swing.JLabel lblTidszon;
    private javax.swing.JLabel lblValuta;
    private javax.swing.JTextField tfEkonomi;
    private javax.swing.JTextField tfNamn;
    private javax.swing.JTextField tfPolitiskStruktur;
    private javax.swing.JTextField tfSprak;
    private javax.swing.JTextField tfTidszon;
    private javax.swing.JTextField tfValuta;
    // End of variables declaration//GEN-END:variables
}
