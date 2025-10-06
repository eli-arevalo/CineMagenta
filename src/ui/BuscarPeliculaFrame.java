
package ui;

import javax.swing.*;
import java.awt.*;
import dao.PeliculaDAO;
import model.Pelicula;
import java.util.List;
import utils.*;

public class BuscarPeliculaFrame extends JFrame {
    private JRadioButton rbId, rbTitulo;
    private ButtonGroup grupo;
    private JTextField txtValor;
    private JButton btnBuscar, btnLimpiar;
    private JTextArea areaResultado;// es un componente de j swing que nos permite mostar texto de varias lineas (esa es la principal diferencia que tiene con jTextField) incluso deja escribir
    private PeliculaDAO peliculaDAO;
    
    public BuscarPeliculaFrame(){
        setTitle("Buscar Película 📽🔍");
        
        setSize(850, 450);
        
        setLocationRelativeTo(null);
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        setLayout(new BorderLayout(10, 10));
        
        //hacemos bordecitos en la ventana
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        //Inicializamos el dao
        peliculaDAO = new PeliculaDAO();
        
        //panel superior con filtros
        JPanel panelFiltros = new JPanel();
        panelFiltros.setLayout(new GridLayout(3, 1, 5, 5)); //hacemos 3 filas y 1 columna
        
        //hacemos texto de instruccion
        JLabel lblInstruccion = new JLabel("Elija el método de búsqueda de la película:");
        lblInstruccion.setFont(new Font("Arial", Font.BOLD, 15));
        panelFiltros.add(lblInstruccion);
        
        //hacemos los rb
        rbId = new JRadioButton("Buscar Película por ID", true);
        rbTitulo = new JRadioButton("Buscar Película por Título");
        grupo = new ButtonGroup();
        grupo.add(rbId);
        grupo.add(rbTitulo);
        
        JPanel panelRB = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelRB.add(rbId);
        panelRB.add(rbTitulo);
        
        panelFiltros.add(panelRB);
        
        //agregamos el campo de texto
        JPanel panelValor = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelValor.add(new JLabel("Ingrese el valor:"));
        txtValor = new JTextField(15);
        panelValor.add(txtValor);
        
        panelFiltros.add(panelValor);
        
        //hacemos el boton para buscar y su listener
        btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscarPelicula());
        
        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(e -> LimpiezaUtil.limpiarCampoyArea(txtValor, areaResultado));
        
        //creamos panel para los botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBotones.add(btnBuscar);
        panelBotones.add(btnLimpiar);
        
        panelFiltros.add(panelBotones);
        
        add(panelFiltros, BorderLayout.NORTH);
        
        //area de resultados
        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        JScrollPane scrollpane = new JScrollPane(areaResultado);
        scrollpane.setPreferredSize(new Dimension (450, 250));
        add(scrollpane, BorderLayout.CENTER);
        
        setVisible(true);
    }
    
    private void buscarPelicula(){
        //obtenemos lo que el user escribió
        String valor = txtValor.getText().trim();
        
        //verificamos que no esté vacío
        if(valor.isEmpty()){
            JOptionPane.showMessageDialog(this, "Debe ingresar un valor", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        //limpiamos resultados anteriores
        areaResultado.setText("");
        
        try{
            
            if(rbId.isSelected()){
                int id = Integer.parseInt(valor);
                Pelicula pelicula = peliculaDAO.buscarPorId(id);
                
                if(pelicula != null){
                    areaResultado.setText(formatearPeli(pelicula));
                }else{
                    areaResultado.setText("No se encontró ninguna película con ese ID.");
                }
            }else{
                List<Pelicula> lista = peliculaDAO.buscarPeliPorTitulo(valor);
                if(lista.isEmpty()){
                    areaResultado.setText("No se encontró ninguna película con ese nombre.");
                }else{
                    StringBuilder sb = new StringBuilder();//usamos un string builder(se usa para juntar texto o concatenar) para armar un texto largo con todas las pelis encontradas
                    for (Pelicula p : lista){
                        sb.append(formatearPeli(p)).append("\n--------------------------\n");
                        
                    }
                    areaResultado.setText(sb.toString());
                }
            }
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "El ID debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
            txtValor.requestFocus();
        }
  
    }
    
    private String formatearPeli(model.Pelicula p){
        return "ID: " + p.getIdCartelera() + "\nTítulo: " + p.getTitulo() + "\nDirector: " + p.getDirector() + "\nAño: " + p.getAnio() + "\nDuración: " + p.getDuracion() + " min " + "\nGénero: " + p.getGenero();
    }
    
}
