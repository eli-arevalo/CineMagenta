
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import dao.PeliculaDAO;
import javax.swing.text.AbstractDocument;
import model.Pelicula;
import utils.*;

public class ListarPeliculaFrame extends JFrame{
    
    //declaramos variables
    private JTable tabla;// tabla donde se mostrarán las pelis
    private JComboBox<String> cbGenero;//Jcombo box para elegir el genero
    private JTextField txtAnioInicio, txtAnioFin;// dos campos de texto  para que el user ingrese el rango de años
    private PeliculaDAO dao = new PeliculaDAO();//instanciamos objeto PeliculaDAO
    
    public ListarPeliculaFrame(){
    
        //configuramos el titulo, tamaño y o¿posición de la ventana
        setTitle("Listado de Películas 📝📽");
        setSize(800, 600);
    
        setLocationRelativeTo(null);
    
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    
        //creamos panel superior (el que tendrá los filtros) le añadimos una etiqueta para poner el titulo y un cb para elegir el genero
        JPanel panelFiltros = new JPanel();
        panelFiltros.add(new JLabel("Género:"));
        cbGenero = new JComboBox<>(new String[]{"Todos", "Comedia", "Drama", "Acción", "Romance", "Terror", "Thriller", "Documental"});
        panelFiltros.add(cbGenero);
        
        panelFiltros.add(new JLabel("Año inicio:"));
        txtAnioInicio = new JTextField(5);//creamos un campo pequeño en donde caben 5 caracteres visibles, no se limita la cant solo es tamaño visual
        panelFiltros.add(txtAnioInicio);
        panelFiltros.add(new JLabel("Año Fin:"));
        txtAnioFin = new JTextField(5);
        panelFiltros.add(txtAnioFin);
        
        //aplicamos filtros para permitir solo num en años
        ((AbstractDocument) txtAnioInicio.getDocument()).setDocumentFilter(new NumberOnlyFilter()); 
        ((AbstractDocument) txtAnioFin.getDocument()).setDocumentFilter(new NumberOnlyFilter());
        
        //creamos boton para filtrar
        JButton btnFiltrar = new JButton("Filtrar");
        JButton btnLimpiar = new JButton("Limpiar");
        panelFiltros.add(btnFiltrar);
        panelFiltros.add(btnLimpiar);
        
        //hacemos la tablita para mostrar las pelis encontradas
        tabla = new JTable();
        JScrollPane scrollPane = new JScrollPane(tabla);//hacemos un scrollpane (barrita) que contenga nuestra tabla
        
        //organizamos nuestros componentes con un layout
        //en este caso usamos borderlayout que nos separa el espacio en 5 zonas, norte (arriba), sur(abajo), este (derecha), oeste (izq) y centro
        add(panelFiltros, BorderLayout.NORTH);//el panel lo ponemos arriba
        add(scrollPane, BorderLayout.CENTER);//y el scrollpane que contiene nuestra tablita va al centro
        
        //hacemos la accion de los botones
        btnFiltrar.addActionListener(e -> cargarPeliculas());
        btnLimpiar.addActionListener(e -> limpiarFiltros());
        
        cargarPeliculas();
    }
    
    public void cargarPeliculas(){
        //obtenemos los filtros que eligió el user
        String genero = (String) cbGenero.getSelectedItem();
        String anioInicioStr = txtAnioInicio.getText().trim();
        String anioFinStr = txtAnioFin.getText().trim();
        
        int anioInicio = Integer.MIN_VALUE;
        int anioFin = Integer.MAX_VALUE;
        
        //convertimos año si es que no está vacío
        try{
            if(!anioInicioStr.isEmpty()) anioInicio = Integer.parseInt(anioInicioStr);
            if(!anioFinStr.isEmpty()) anioFin = Integer.parseInt(anioFinStr);
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Los años deben ser numeros enteros", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        //obtenemos los datos de la peli desde el dao
        List<Pelicula> listaPelis = dao.listarPelisConFiltro(genero, anioInicio, anioFin);
        
        //definimos las columnas de nuestra tabla
        String[] columnas = {"ID", "Título", "Director", "Año", "Duración", "Género"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        
        //y agregamos las filas
        modelo.setRowCount(0);
        for(Pelicula p : listaPelis){
            modelo.addRow(new Object[]{
                p.getIdCartelera(),
                p.getTitulo(),
                p.getDirector(),
                p.getAnio(),
                p.getDuracion(),
                p.getGenero()
            });
        
        }
        tabla.setModel(modelo);
    }
    
    private void limpiarFiltros(){
        cbGenero.setSelectedIndex(0);
        txtAnioInicio.setText("");
        txtAnioFin.setText("");
        cargarPeliculas();
    }
    
}
