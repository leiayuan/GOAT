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
public class AdminHanteraPartner extends javax.swing.JFrame {
    private InfDB idb;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminHanteraPartner.class.getName());

    /**
     * Creates new form AdminHanteraPartner
     */
    public AdminHanteraPartner(InfDB idb) {
        this.idb = idb;
        initComponents();
        hamtaPartners();
        
        cbPartner.addActionListener(e -> hamtaValdPartner());
        btnSpara.addActionListener(e -> sparaPartner());
        btnTaBort.addActionListener(e -> taBortPartner());
    }
    
    private void hamtaPartners() {
    ActionListener[] listeners = cbPartner.getActionListeners();
    for (ActionListener al : listeners) {
        cbPartner.removeActionListener(al);
    }

    try {
        cbPartner.removeAllItems();
        cbPartner.addItem("Ny partner");

        String sql = "SELECT pid, namn FROM partner";
        ArrayList<HashMap<String, String>> rader = idb.fetchRows(sql);

        for (HashMap<String, String> rad : rader) {
            cbPartner.addItem(
                rad.get("pid") + " - " + rad.get("namn")
            );
        }

    } catch (InfException e) {
        JOptionPane.showMessageDialog(this, "Kunde inte hämta partners");
    }

  
    for (ActionListener al : listeners) {
        cbPartner.addActionListener(al);
    }
}
    
    private void hamtaValdPartner() {
        if (cbPartner.getSelectedItem().equals("Ny partner")) {
            rensaFalt();
            return;
        }

        try {
            String pid = cbPartner.getSelectedItem().toString().split(" - ")[0];
            String sql = "SELECT * FROM partner WHERE pid = " + pid;
            HashMap<String, String> rad = idb.fetchRow(sql);

            tfNamn.setText(rad.get("namn"));
            tfKontaktperson.setText(rad.get("kontaktperson"));
            tfKontaktEpost.setText(rad.get("kontaktepost"));
            tfTelefon.setText(rad.get("telefon"));
            tfAdress.setText(rad.get("adress"));
            tfBranch.setText(rad.get("branch"));
            tfStad.setText(rad.get("stad"));

        } catch (InfException e) {
            JOptionPane.showMessageDialog(this, "Kunde inte hämta partner");
        }
    }
    
    private void sparaPartner() {
        
        if (!Validering.arInteTom(tfNamn.getText(), "Namn")) return;
        if (!Validering.arText(tfNamn.getText(), "Namn")) return;

        if (!Validering.arInteTom(tfKontaktperson.getText(), "Kontaktperson")) return;
        if (!Validering.arText(tfKontaktperson.getText(), "Kontaktperson")) return;

        if (!Validering.arInteTom(tfKontaktEpost.getText(), "Kontaktepost")) return;
        if (!Validering.arEpost(tfKontaktEpost.getText())) return;

        if (!Validering.arInteTom(tfTelefon.getText(), "Telefon")) return;
        if (!Validering.arTelefon(tfTelefon.getText())) return;

        if (!Validering.arInteTom(tfAdress.getText(), "Adress")) return;

        if (!Validering.arInteTom(tfBranch.getText(), "Branch")) return;
        if (!Validering.arText(tfBranch.getText(), "Branch")) return;

        if (!Validering.arInteTom(tfStad.getText(), "Stad")) return;
        if (!Validering.arHeltal(tfStad.getText(), "Stad")) return;
        
        
        try {
                if (cbPartner.getSelectedItem().equals("Ny partner")) {
                    int nyttPid = hamtaNyttPartnerId();

                String sql =
        "INSERT INTO partner " +
        "(pid, kontaktperson, namn, kontaktepost, telefon, adress, branch, stad) VALUES (" +
        nyttPid + ", " +
        "'" + tfKontaktperson.getText() + "', " +
        "'" + tfNamn.getText() + "', " +
        "'" + tfKontaktEpost.getText() + "', " +
        "'" + tfTelefon.getText() + "', " +
        "'" + tfAdress.getText() + "', " +
        "'" + tfBranch.getText() + "', " +
        tfStad.getText() +
        ")";

    idb.insert(sql);
    JOptionPane.showMessageDialog(this, "Partner skapad");
            } else {
                String pid = cbPartner.getSelectedItem().toString().split(" - ")[0];
                String sql = "UPDATE partner SET " +
                        "kontaktperson='" + tfKontaktperson.getText() + "', " +
                        "namn='" + tfNamn.getText() + "', " +
                        "kontaktepost='" + tfKontaktEpost.getText() + "', " +
                        "telefon='" + tfTelefon.getText() + "', " +
                        "adress='" + tfAdress.getText() + "', " +
                        "branch='" + tfBranch.getText() + "', " +
                        "stad='" + tfStad.getText() + "' " +
                        "WHERE pid=" + pid;
                idb.update(sql);
                JOptionPane.showMessageDialog(this, "Partner uppdaterad");
            }

            hamtaPartners();
            rensaFalt();
            
            } catch (InfException e) {
             JOptionPane.showMessageDialog(this,
            "Kunde inte spara partner.\n\nFel:\n" + e.getMessage());
        }
    }
    
    private void taBortPartner() {
        if (cbPartner.getSelectedItem().equals("Ny partner")) return;

        int val = JOptionPane.showConfirmDialog(this,
                "Är du säker på att du vill ta bort partnern?", "Bekräfta", JOptionPane.YES_NO_OPTION);
        if (val != JOptionPane.YES_OPTION) return;

        try {
            String pid = cbPartner.getSelectedItem().toString().split(" - ")[0];
            String sql = "DELETE FROM partner WHERE pid=" + pid;
            idb.delete(sql);

            JOptionPane.showMessageDialog(this, "Partner borttagen");
            hamtaPartners();
            rensaFalt();

        } catch (InfException e) {
            JOptionPane.showMessageDialog(this, "Kunde inte ta bort partner");
        }
    }
    
    private void rensaFalt() {
        tfNamn.setText("");
        tfKontaktperson.setText("");
        tfKontaktEpost.setText("");
        tfTelefon.setText("");
        tfAdress.setText("");
        tfBranch.setText("");
        tfStad.setText("");
    }
    
    private boolean arHeltal(String text) {
    if (text == null || text.isEmpty()) {
        return false;
    }
    
    try {
        Integer.parseInt(text);
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
    }
    
    private int hamtaNyttPartnerId() throws InfException {
    String sql = "SELECT MAX(pid) AS maxPid FROM partner";
    HashMap<String, String> rad = idb.fetchRow(sql);
    return Integer.parseInt(rad.get("maxPid")) + 1;
    }

 
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cbPartner = new javax.swing.JComboBox<>();
        tfStad = new javax.swing.JTextField();
        tfBranch = new javax.swing.JTextField();
        tfAdress = new javax.swing.JTextField();
        tfNamn = new javax.swing.JTextField();
        tfKontaktperson = new javax.swing.JTextField();
        tfKontaktEpost = new javax.swing.JTextField();
        tfTelefon = new javax.swing.JTextField();
        btnSpara = new javax.swing.JButton();
        btnTaBort = new javax.swing.JButton();
        lblNamn = new javax.swing.JLabel();
        lblKontaktperson = new javax.swing.JLabel();
        lblepost = new javax.swing.JLabel();
        lblTelefon = new javax.swing.JLabel();
        lblBranch = new javax.swing.JLabel();
        lblAdress = new javax.swing.JLabel();
        lblStad = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cbPartner.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnSpara.setText("Spara");

        btnTaBort.setText("Ta bort");

        lblNamn.setText("Namn:");

        lblKontaktperson.setText("Kontaktperson:");

        lblepost.setText("Kontaktepost:");

        lblTelefon.setText("Telefon:");

        lblBranch.setText("Branch:");

        lblAdress.setText("Adress:");

        lblStad.setText("Stad:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addComponent(cbPartner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblepost)
                    .addComponent(lblNamn)
                    .addComponent(lblKontaktperson)
                    .addComponent(lblTelefon))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(tfNamn, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addComponent(tfKontaktperson)
                    .addComponent(tfKontaktEpost)
                    .addComponent(tfTelefon))
                .addGap(59, 59, 59)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSpara)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnTaBort)
                        .addGap(64, 64, 64))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblAdress)
                            .addComponent(lblBranch)
                            .addComponent(lblStad))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tfBranch, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfAdress, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfStad, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(82, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cbPartner, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(tfNamn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblNamn))
                                .addGap(23, 23, 23)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(tfBranch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tfKontaktperson, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblBranch)
                                    .addComponent(lblKontaktperson)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(lblAdress)
                                    .addComponent(tfAdress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tfKontaktEpost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfStad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblStad)
                            .addComponent(lblepost))
                        .addGap(18, 18, 18)
                        .addComponent(tfTelefon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblTelefon))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSpara)
                    .addComponent(btnTaBort))
                .addContainerGap(69, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSpara;
    private javax.swing.JButton btnTaBort;
    private javax.swing.JComboBox<String> cbPartner;
    private javax.swing.JLabel lblAdress;
    private javax.swing.JLabel lblBranch;
    private javax.swing.JLabel lblKontaktperson;
    private javax.swing.JLabel lblNamn;
    private javax.swing.JLabel lblStad;
    private javax.swing.JLabel lblTelefon;
    private javax.swing.JLabel lblepost;
    private javax.swing.JTextField tfAdress;
    private javax.swing.JTextField tfBranch;
    private javax.swing.JTextField tfKontaktEpost;
    private javax.swing.JTextField tfKontaktperson;
    private javax.swing.JTextField tfNamn;
    private javax.swing.JTextField tfStad;
    private javax.swing.JTextField tfTelefon;
    // End of variables declaration//GEN-END:variables
}
