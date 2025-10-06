
package ui;

import javax.swing.*;
import java.awt.*;
import dao.PeliculaDAO;
import model.Pelicula;
import javax.swing.text.AbstractDocument;
import java.time.Year;
import utils.LimpiezaUtil;
import utils.NumberOnlyFilter;


public class AgregarPeliculaFrame extends JFrame{
    
    //Declaramos componentes
    
    //JTextField son campos de texto donde el user escribe
    private JTextField txtTitulo, txtDirector, txtAnio, txtDuracion;
    
    //JComboBox es una lista desplegable para seleccionar
    private JComboBox<String> cbGenero;
    
    //Jbutton son botones para las acciones
    private JButton btnGuardar, btnLimpiar;
    
    //el objeto que manejará la BD
    private PeliculaDAO peliculaDAO;
    
    public AgregarPeliculaFrame(){
        
        //Establecemos titulo, tamaño y posicion de la ventana
        setTitle("📽 Agregar Película 📽");
        setSize(400, 350);
        
        //determinamos donde aparece la ventana en la pantalla, en este caso con null aparece en el centro
        setLocationRelativeTo(null);
        
        //con esto determinamos que pasa cuando el user cierra la ventana, en este caso con DISPOSE_ON_CLOSE se cierra solo la ventana, no toda la app
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        //creamos 7 filas y dos colum, en la colm 1 estarán las etiquetas JLabel y en la 2 los campos de texto, además tendrán un espacio horixzontal y vertical de 10 entre sí
        setLayout(new GridLayout(7, 2, 10, 10));
        
        //hacemos bordecitos en la ventana
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
         
        //Inicializamos el dao
        peliculaDAO = new PeliculaDAO();
        
        //Creamos los componentes
        txtTitulo = new JTextField();
        txtDirector = new JTextField();
        txtAnio = new JTextField();
        txtDuracion = new JTextField();
        
        //aplicamos filtros para permitir solo num en año y duracion
        ((AbstractDocument) txtAnio.getDocument()).setDocumentFilter(new NumberOnlyFilter()); 
        ((AbstractDocument) txtDuracion.getDocument()).setDocumentFilter(new NumberOnlyFilter());
        
        String[]generos ={"-- Elija un Género --", "Comedia", "Drama", "Acción", "Romance", "Terror", "Thriller", "Documental"};
        cbGenero = new JComboBox<>(generos);
        
        btnGuardar = new JButton("Guardar");
        btnLimpiar = new JButton("Limpiar");
        
        //agregamos las etiquetas y campos al jframe
        
        add(new JLabel("Título:"));
        add(txtTitulo);
        add(new JLabel("Director:"));
        add(txtDirector);
        add(new JLabel("Año:"));
        add(txtAnio);
        add(new JLabel("Duración (minutos):"));
        add(txtDuracion);
        add(new JLabel("Género:"));
        add(cbGenero);
        add(btnGuardar);
        add(btnLimpiar);
        
        //Creamos acciones de los botones con listeners (objeto que 'escucha' un evento y ejecuta un código)
        btnGuardar.addActionListener(e -> guardarPelicula());//lo hacemos con lambda, que es como una forma de hacer el código menos repetitivo y con menos código
        btnLimpiar.addActionListener(e -> LimpiezaUtil.limpiarCampoYCB(cbGenero, txtTitulo,txtDirector,txtAnio,txtDuracion));
    }
    
    private void guardarPelicula(){
        
        //obtenemos los valores de los campos y limpiamos
        String titulo = txtTitulo.getText().trim();
        String director = txtDirector.getText().trim();
        String anioText = txtAnio.getText().trim();
        String duracionText = txtDuracion.getText().trim();
        String genero = (String) cbGenero.getSelectedItem();
              
        //Verificamos que ningún campo esté vacío 
        if(txtTitulo.getText().isEmpty() || txtDirector.getText().isEmpty() || txtAnio.getText().isEmpty() || txtDuracion.getText().isEmpty()){
        JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios al agregar un película");
        return;
        }
       
        if(cbGenero.getSelectedIndex() == 0){
            //JOptionPane es una clase de swing que sirve para mostrar ventanas emergentes
            //el this referencia la ventana actual (en este caso el jframe) sirve para que salga centrado en la ventana si le pusiera null saldria centrado pero en la pantalla
            //Error es el nombre de la ventana emergente y ERROR_MESSAGE es un icono de error
            JOptionPane.showMessageDialog(this, "Debe seleccionar un género.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        //validamos que año y duracion sea +
        
        int anio, duracion;
        
        try{
            anio = Integer.parseInt(anioText);
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "El año debe ser un número entero válido.", "Error", JOptionPane.ERROR_MESSAGE);
            txtAnio.requestFocus();//hace que el cursor se ponga en el campo de texto (en este caso txtAnio) y pueda escribir ahí altiro
            return;
        }
        
        try{
            duracion = Integer.parseInt(duracionText);
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "La duración debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
            txtDuracion.requestFocus();
            return;
        }
        
        //validamos que sean rangos razonables
        
        int anioActual = Year.now().getValue();
        
        if(anio < 1888 || anio > anioActual + 1){
            JOptionPane.showMessageDialog(this, "Ingrese un año válido " + "(1888-" + (anioActual + 1) + ").", "Error", JOptionPane.ERROR_MESSAGE);
            txtAnio.requestFocus();
            return;
        }
        
        if(duracion <= 0 || duracion > 51420){
            JOptionPane.showMessageDialog(this, "La duración debe ser un número positivo.", "Error", JOptionPane.ERROR_MESSAGE);
            txtDuracion.requestFocus();
            return;
        }
        
        //Creamos el objeto pelicula
        Pelicula p = new Pelicula();
        p.setTitulo(titulo);
        p.setDirector(director);
        p.setAnio(anio);
        p.setDuracion(duracion);
        p.setGenero(genero);
        
        //Creamos la instancia del dao y llamamos el método para insertar la pelii
        PeliculaDAO dao = new PeliculaDAO(); 
        
        boolean ok = peliculaDAO.insertarPelicula(p);
        if(ok){
            JOptionPane.showMessageDialog(this, "Película agregada con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            LimpiezaUtil.limpiarCampoYCB(cbGenero, txtTitulo, txtDirector, txtAnio, txtDuracion);
            
        }else{
            JOptionPane.showMessageDialog(this, "No se pudo agregar la película :(, revise la consola para más detalles.", "Error", JOptionPane.ERROR_MESSAGE);
        } 
    }
}
    
   
