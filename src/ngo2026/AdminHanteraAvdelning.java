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


/**
 *
 * @author leiayuan
 */
public class AdminHanteraAvdelning extends javax.swing.JFrame {
      private InfDB idb;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminHanteraAvdelning.class.getName());

    
    public AdminHanteraAvdelning(InfDB idb) {
        this.idb = idb;
        initComponents();
        hamtaAvdelningar();
        cbAvdelning.addItemListener(e -> {
    if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
        hamtaValdAvdelning();
    }
});
        btnSpara.addActionListener(e -> sparaAvdelning());
        
    }
    
    private void hamtaAvdelningar() {
        try {
            cbAvdelning.removeAllItems();
            cbAvdelning.addItem("Ny avdelning");

            String sql = "SELECT avdid, namn FROM avdelning";
            ArrayList<HashMap<String, String>> rader = idb.fetchRows(sql);

            for (HashMap<String, String> rad : rader) {
                cbAvdelning.addItem(
                        rad.get("avdid") + " - " + rad.get("namn")
                );
            }

        } catch (InfException e) {
            JOptionPane.showMessageDialog(this, "Kunde inte hämta avdelningar");
        }
    }
    
    
    private void hamtaValdAvdelning() {

    if (cbAvdelning.getSelectedItem() == null) {
        return;
    }

    if (cbAvdelning.getSelectedItem().equals("Ny avdelning")) {
        rensaFalt();
        return;
    }

    try {
        String avdid = cbAvdelning.getSelectedItem()
                .toString().split(" - ")[0];

        String sql =
                "SELECT namn, beskrivning, adress, epost, telefon " +
                "FROM avdelning WHERE avdid = " + avdid;

        HashMap<String, String> rad = idb.fetchRow(sql);

        if (rad == null) {
            JOptionPane.showMessageDialog(this, "Ingen data hittades");
            return;
        }

        tfNamn.setText(rad.get("namn"));
        tfBeskrivning.setText(rad.get("beskrivning"));
        tfAdress.setText(rad.get("adress"));
        tfEpost.setText(rad.get("epost"));
        tfTelefon.setText(rad.get("telefon"));

    } catch (InfException e) {
        JOptionPane.showMessageDialog(this,
                "Fel vid hämtning av avdelning");
    }
}
    
 private void sparaAvdelning() {

   
    if (!Validering.arInteTom(tfNamn.getText(), "Namn")) return;
    if (!Validering.arText(tfNamn.getText(), "Namn")) return;

    if (!Validering.arInteTom(tfBeskrivning.getText(), "Beskrivning")) return;
    if (!Validering.arText(tfBeskrivning.getText(), "Beskrivning")) return;

    if (!Validering.arInteTom(tfAdress.getText(), "Adress")) return;

    if (!Validering.arInteTom(tfEpost.getText(), "E-post")) return;
    if (!Validering.arText(tfEpost.getText(), "E-post")) return;

    if (!Validering.arInteTom(tfTelefon.getText(), "Telefon")) return;
    if (!Validering.arHeltal(tfTelefon.getText(), "Telefon")) return;

   

    try {

        String namn = tfNamn.getText().replace("'", "''");
        String beskrivning = tfBeskrivning.getText().replace("'", "''");
        String adress = tfAdress.getText().replace("'", "''");
        String epost = tfEpost.getText().replace("'", "''");
        String telefon = tfTelefon.getText().replace("'", "''");

        String sql;

        if (cbAvdelning.getSelectedItem().equals("Ny avdelning")) {
          
            String maxIdSql = "SELECT MAX(avdid) AS maxid FROM avdelning";
            HashMap<String, String> rad = idb.fetchRow(maxIdSql);
            int nyttAvdid = 1;
            if (rad != null && rad.get("maxid") != null) {
                nyttAvdid = Integer.parseInt(rad.get("maxid")) + 1;
            }

           
            sql = "INSERT INTO avdelning (avdid, namn, beskrivning, adress, epost, telefon) VALUES (" +
                    nyttAvdid + ", " +
                    "'" + namn + "', " +
                    "'" + beskrivning + "', " +
                    "'" + adress + "', " +
                    "'" + epost + "', " +
                    "'" + telefon + "')"; 
            idb.insert(sql);
            JOptionPane.showMessageDialog(this, "Avdelning skapad med avdid: " + nyttAvdid);

        } else {
            
            int avdid = Integer.parseInt(cbAvdelning.getSelectedItem().toString().split(" - ")[0]);

            sql = "UPDATE avdelning SET " +
                    "namn = '" + namn + "', " +
                    "beskrivning = '" + beskrivning + "', " +
                    "adress = '" + adress + "', " +
                    "epost = '" + epost + "', " +
                    "telefon = '" + telefon + "' " +
                    " WHERE avdid = " + avdid;

            idb.update(sql);
            JOptionPane.showMessageDialog(this, "Avdelning uppdaterad");
        }

        hamtaAvdelningar();
        rensaFalt();

    } catch (InfException e) {
        JOptionPane.showMessageDialog(this, "Kunde inte spara avdelning: " + e.getMessage());
        e.printStackTrace();
    }
}

private void rensaFalt() {
        tfNamn.setText("");
        tfBeskrivning.setText("");
        tfAdress.setText("");
        tfEpost.setText("");
        tfTelefon.setText("");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cbAvdelning = new javax.swing.JComboBox<>();
        lblAvdelning = new javax.swing.JLabel();
        lblNamn = new javax.swing.JLabel();
        lblBeskrivning = new javax.swing.JLabel();
        tfNamn = new javax.swing.JTextField();
        tfBeskrivning = new javax.swing.JTextField();
        btnSpara = new javax.swing.JButton();
        lblAdress = new javax.swing.JLabel();
        lblEpost = new javax.swing.JLabel();
        lblTelefon = new javax.swing.JLabel();
        tfEpost = new javax.swing.JTextField();
        tfAdress = new javax.swing.JTextField();
        tfTelefon = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cbAvdelning.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        lblAvdelning.setText("Avdelning:");

        lblNamn.setText("Namn:");

        lblBeskrivning.setText("Beskrivning:");

        btnSpara.setText("Spara");

        lblAdress.setText("Adress:");

        lblEpost.setText("E-post:");

        lblTelefon.setText("Telefon:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblAvdelning)
                                .addGap(125, 125, 125)
                                .addComponent(cbAvdelning, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(lblNamn)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                            .addComponent(lblAdress)
                                            .addGap(30, 30, 30))
                                        .addComponent(lblBeskrivning))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblTelefon)
                                        .addGap(30, 30, 30)))
                                .addGap(103, 103, 103)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(tfBeskrivning, javax.swing.GroupLayout.DEFAULT_SIZE, 116, Short.MAX_VALUE)
                                            .addComponent(tfAdress)
                                            .addComponent(tfTelefon, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(60, 60, 60)
                                        .addComponent(lblEpost)
                                        .addGap(83, 83, 83)
                                        .addComponent(tfEpost, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(tfNamn, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(btnSpara)))
                .addGap(0, 155, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbAvdelning, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAvdelning))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNamn)
                    .addComponent(tfNamn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblBeskrivning)
                        .addComponent(tfBeskrivning, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblEpost)
                            .addComponent(tfEpost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAdress)
                    .addComponent(tfAdress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTelefon)
                    .addComponent(tfTelefon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31)
                .addComponent(btnSpara)
                .addGap(38, 38, 38))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSpara;
    private javax.swing.JComboBox<String> cbAvdelning;
    private javax.swing.JLabel lblAdress;
    private javax.swing.JLabel lblAvdelning;
    private javax.swing.JLabel lblBeskrivning;
    private javax.swing.JLabel lblEpost;
    private javax.swing.JLabel lblNamn;
    private javax.swing.JLabel lblTelefon;
    private javax.swing.JTextField tfAdress;
    private javax.swing.JTextField tfBeskrivning;
    private javax.swing.JTextField tfEpost;
    private javax.swing.JTextField tfNamn;
    private javax.swing.JTextField tfTelefon;
    // End of variables declaration//GEN-END:variables
}
