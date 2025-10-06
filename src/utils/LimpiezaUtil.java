
package utils;

import javax.swing.*;

public class LimpiezaUtil {
    //clase creada para limpiar campos de texto, JCombobox y  JTextArea y así no repetir tanto código :)
    
    public static void limpiarCampos(JTextField... campos){//los 3puntitos son varargs o num variable de argumentos, significa que el metodo puede recibir una cant. indefinida de parametros del mismo tipo
        for(JTextField campo : campos){
            campo.setText("");
            campo.requestFocus();
        }
    }
    
    public static void limpiarJCombo(JComboBox<?> combo){
        combo.setSelectedIndex(0);
    }
    
    public static void limpiarArea(JTextArea area){
        area.setText("");
    } 
    
    public static void limpiarCampoYCB(JComboBox<?> combo, JTextField... campos){
        for(JTextField campo : campos){
            campo.setText("");
        }
        combo.setSelectedIndex(0);
    } 
    public static void limpiarCampoyArea(JTextField campo, JTextArea area){
        campo.setText("");
        area.setText("");
        campo.requestFocus();
    } 
    
}
