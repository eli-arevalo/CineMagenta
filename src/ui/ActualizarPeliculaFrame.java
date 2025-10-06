
package ui;

import javax.swing.*;
import java.awt.*;
import dao.PeliculaDAO;
import model.Pelicula;
import utils.*;

public class ActualizarPeliculaFrame extends JFrame{
    
    //declaramos componentes
     private JTextField txtId, txtTitulo, txtDirector, txtAnio, txtDuracion;
     private JComboBox<String> cbGenero;
     private JButton btnBuscar, btnActualizar;
     
     private PeliculaDAO peliculaDAO = new PeliculaDAO();
     private Pelicula peliEncontrada = null;
     
     public ActualizarPeliculaFrame(){
        setTitle("Actualizar Película");
        
        setSize(850, 450);
        
        setLocationRelativeTo(null);
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        //hacemos panel principal
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        //hacemos panel superior
        JPanel panelBuscar = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JLabel lblInstruccion = new JLabel("Ingrese ID de la película que quiere actualizar:");
        lblInstruccion.setFont(new Font("Arial", Font.BOLD, 14));
        panelBuscar.add(lblInstruccion);
        txtId = new JTextField(8);
        panelBuscar.add(txtId);
        
        btnBuscar = new JButton("Buscar");
        panelBuscar.add(btnBuscar);
        panel.add(panelBuscar, BorderLayout.NORTH);
        
        //hacemos panel central que mostrará los datos de la peli
        JPanel panelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Datos de la Película"));
        
        panelCampos.add(new JLabel("Título"));
        txtTitulo = new JTextField();
        panelCampos.add(txtTitulo);
        
        panelCampos.add(new JLabel("Director:"));
        txtDirector = new JTextField();
        panelCampos.add(txtDirector);
        
        panelCampos.add(new JLabel("Anio:"));
        txtAnio = new JTextField();
        panelCampos.add(txtAnio);
        
        panelCampos.add(new JLabel("Duración (min):"));
        txtDuracion = new JTextField();
        panelCampos.add(txtDuracion);
        
        panelCampos.add(new JLabel("Género:"));
         String[]generos ={"-- Elija un Género --", "Comedia", "Drama", "Acción", "Romance", "Terror", "Thriller", "Documental"};
        cbGenero = new JComboBox<>(generos);
        panelCampos.add(cbGenero);
        
        panel.add(panelCampos, BorderLayout.CENTER);
        
        //hacemos panel inferior con el boton actualizar
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnActualizar = new JButton("Actualizar");
        btnActualizar.setEnabled(false);
        
        panelInferior.add(btnActualizar);
        
        add(panelInferior, BorderLayout.SOUTH);
        
        //agregamos el panel principal al frame
        add(panel);
        
        //listeners de los botones
        btnBuscar.addActionListener(e -> buscarPeli());
        btnActualizar.addActionListener(e -> actualizarPeli());
        
        //hacemos que al principio los campos no sean editables, mientras no se busque una peli 
        setCamposEditable(false);
        
        setVisible(true);
     }
    
     private void buscarPeli(){
         try{
             int id = Integer.parseInt(txtId.getText().trim());
             peliEncontrada = peliculaDAO.buscarPorId(id);
             
             if(peliEncontrada != null){
                 txtTitulo.setText(peliEncontrada.getTitulo());
                 txtDirector.setText(peliEncontrada.getDirector());
                 txtAnio.setText(String.valueOf(peliEncontrada.getAnio()));
                 txtDuracion.setText(String.valueOf(peliEncontrada.getDuracion()));
                 cbGenero.setSelectedItem(peliEncontrada.getGenero());
                 
                 setCamposEditable(true);
                 btnActualizar.setEnabled(true);
                 JOptionPane.showMessageDialog(this, "¡Película encontrada! Ahora puede actualizarla", "Éxito", JOptionPane.INFORMATION_MESSAGE);
             }else{
                 JOptionPane.showMessageDialog(this, "No se encontró ninguna película con ese ID", "Error", JOptionPane.ERROR_MESSAGE);
             }
         }catch(NumberFormatException e){
             JOptionPane.showMessageDialog(this, "El ID debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
         }
     
     }
     
     private void actualizarPeli(){
         
        if(peliEncontrada == null){
            JOptionPane.showMessageDialog(this, "Debe buscar una película antes de actualizar", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try{
            //actualizamos los datos que actualizó el user
            peliEncontrada.setTitulo(txtTitulo.getText());
            peliEncontrada.setDirector(txtDirector.getText());
            peliEncontrada.setAnio(Integer.parseInt(txtAnio.getText()));
            peliEncontrada.setDuracion(Integer.parseInt(txtDuracion.getText()));
            peliEncontrada.setGenero((String) cbGenero.getSelectedItem());
            
            //llamamos al dao para guardar los cambios en la bd
            peliculaDAO.actualizarPeli(peliEncontrada);
            
            JOptionPane.showMessageDialog(this, "¡Película actualizada con éxito!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();//es un metodo de las ventanas en swing,sirve para cerrar la ventana sin cerrar todo el programa
            
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Asegúrese de que el año y duración de la película sean números enteros", "Error", JOptionPane.ERROR_MESSAGE);
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, "Ha ocurrido un error al intentar actualizar la película: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
         
     
     }
     
     private void setCamposEditable(boolean editable){
         txtTitulo.setEditable(editable);
         txtDirector.setEditable(editable);
         txtAnio.setEditable(editable);
         txtDuracion.setEditable(editable);
         cbGenero.setEnabled(editable);
    }
     
     
}
