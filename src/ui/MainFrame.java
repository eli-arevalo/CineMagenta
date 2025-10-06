
package ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    
    public MainFrame(){
        //configuramos nuestra ventana
        setTitle("Sistema de Gestión de Películas - Cine Magenta");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        //texto de bienvenida encabezado
        JLabel lblTitulo = new JLabel("🎬 Cine Magenta 🎬", SwingConstants.CENTER);//el swing constants hace que se centre el texto
        lblTitulo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        lblTitulo.setForeground(new Color(60, 60, 60));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(30, 10, 20, 10));
        add(lblTitulo, BorderLayout.NORTH);
        
        //creamos un panel para nuestros botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(5, 1, 15, 15));//definimos como se organizan nuestros componentes (5 filas, 1 column, 15px horizontales y verticales de espaciado)
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 60));//añadimos margen interno para que no queden las cosas pegadas al borde
        panelBotones.setBackground(new Color(245, 245, 245));//color fondo, es gris clarito
        
        //creamos los botones
        JButton btnAgregar = crearBoton(" 🎥 Agregar Película 🎥", new Color(46, 139, 87));
        btnAgregar.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
        JButton btnBuscar = crearBoton("🔍 Buscar Película 🔍", new Color(70, 130, 180));
        btnBuscar.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
        JButton btnEliminar = crearBoton("❌ Eliminar Película ❌", new Color(220, 20, 60));
        btnEliminar.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
        JButton btnListar = crearBoton("📝 Listar Películas 📝", new Color(255, 165, 0));
        btnListar.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
        JButton btnActualizar = crearBoton("🔁 Actualizar Películas 🔁", new Color(123, 104, 238));
        btnActualizar.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
        
        //Agregamos botones al panel
        panelBotones.add(btnAgregar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnListar);
        panelBotones.add(btnActualizar);
        
        add(panelBotones, BorderLayout.CENTER);
        
        //hacemos bajadita o pie de pag
        JLabel lblBajada = new JLabel("Cine Magenta - 2025", SwingConstants.CENTER);
        lblBajada.setForeground(Color.gray);
        lblBajada.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        add(lblBajada, BorderLayout.SOUTH);
        
        //Listeners de los botones
        btnAgregar.addActionListener(e -> new AgregarPeliculaFrame().setVisible(true));
        btnActualizar.addActionListener(e -> new ActualizarPeliculaFrame().setVisible(true));
        btnEliminar.addActionListener(e -> new EliminarPeliculaFrame().setVisible(true));
        btnBuscar.addActionListener(e -> new BuscarPeliculaFrame().setVisible(true));
        btnListar.addActionListener(e -> new ListarPeliculaFrame().setVisible(true));
        
    }
    
    private JButton crearBoton(String texto, Color colorFondo){
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Tahoma", Font.BOLD, 14));
        boton.setForeground(Color.WHITE);
        boton.setForeground(colorFondo);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createLineBorder(Color.darkGray, 2, true));
        return boton;
    }
    
    public static void main(String[] args) {
    
        try{
            //UIManager es la clase de swing que maneja la apariencia o look and feel de todos los componentes de nuestra interfaz grafica
            //y el getSystemLookandFeelClassName nos devuelve el estilo visual nativo del sistema (en mi caso windows)
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }catch(Exception e){
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
        
    }
}
