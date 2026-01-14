/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ngo2026;

import javax.swing.JOptionPane;

/**
 *
 * @author leiayuan
 */
public class Validering {
    
    public static boolean arInteTom(String text, String fältnamn) {
        if (text == null || text.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    fältnamn + " får inte vara tomt");
            return false;
        }
        return true;
    }
    
     public static boolean arText(String text, String fältnamn) {
        if (!text.matches("[a-zA-ZåäöÅÄÖ ]+")) {
            JOptionPane.showMessageDialog(null,
                    fältnamn + " får endast innehålla bokstäver");
            return false;
        }
        return true;
    }
     
     public static boolean arHeltal(String text, String fältnamn) {
        if (!text.matches("\\d+")) {
            JOptionPane.showMessageDialog(null,
                    fältnamn + " måste vara ett heltal");
            return false;
        }
        return true;
      }
     
     public static boolean arEpost(String text) {
        if (!text.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            JOptionPane.showMessageDialog(null,
                    "Ogiltig e-postadress");
            return false;
        }
        return true;
    }
     
     
       public static boolean arTelefon(String text) {
        if (text == null || text.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Telefonnummer får inte vara tomt");
            return false;
        }

        
        if (!text.matches("[0-9\\-\\s\\+]+")) {
            JOptionPane.showMessageDialog(null, "Telefonnummer är ogiltigt");
            return false;
        }

        
        String baraSiffror = text.replaceAll("\\D", ""); // ta bort allt som inte är siffra
        if (baraSiffror.length() < 7 || baraSiffror.length() > 15) {
            JOptionPane.showMessageDialog(null, "Telefonnummer måste vara mellan 7 och 15 siffror");
            return false;
        }

        return true;
    }
      
       public static boolean arDecimal(String text, String fältnamn) {
        if (!text.matches("\\d+(\\.\\d+)?")) {
            JOptionPane.showMessageDialog(null,
                    fältnamn + " måste vara ett giltigt tal");
            return false;
        }
        return true;
    }
       
    
}
