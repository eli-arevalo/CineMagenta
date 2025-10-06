
package utils;

import javax.swing.text.*;

public class NumberOnlyFilter extends DocumentFilter{//clase base para interceptar cambios en el DOCUMENT el modelo de texto de un componente swing
    //Clase que crea un filtro con document filter que nos permite filtrar las entradas del user a campos como año y duración de las pelis para que solo se permita texto
    
    @Override
    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException{//excepción que puede lanzar si el offset está fuera de rango
        //filterbypass es un "acceso", permite al filtro ingresar al document, el int offset es la posicion dentro del document donde se intentará insertar
        //string es el texto que se quiere insertar (osea lo que el user escribe), y el attributeset son los atributos del texto, como el estilo aunque casi nunca se usa en un jtextfield
        
        if(string== null || string.matches("\\d*")){//expresión regular o regex (patrón que describe conjunto de cadenas, se usan para validar, buscar o reemplazar texto) \d = digitos 0-9 y el + significa que pueden ser 1 o + num
            super.insertString(fb, offset, string, attr);
        }//super llama a la implementación base de Document filter, o sea el metodo original insert string
         //insertString es el que se encarga de insertar texto en el doc
         //filterBypass es una clase java que viene con document filter y nos permite ingresar y modificar el document. Intermediario seguro
    }
    
    //replace metodo que se llama cuando el user intenta reemplazar texto en un JtextField
    @Override
    public void replace(FilterBypass fb, int offset, int lenght, String text, AttributeSet attrs) throws BadLocationException{// lanza error si el offset o la longitud son invalidos
        //offset es donde comienza la sustitucion, lenght cuantos caract. se va a reemplazar y text el nuevo texto
        
        if(text == null || text.matches("\\d*")){
            super.replace(fb, offset, lenght, text, attrs);
        }
    }
    
    
    
}
