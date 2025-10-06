
package ui;

import javax.swing.*;
import java.awt.*;
import dao.PeliculaDAO;
import utils.*;

public class EliminarPeliculaFrame extends JFrame {
    
    //Declaración de variables
    private JTextField txtValor; //para que ingresemos el id de la peli
    private JButton btnEliminar, btnLimpiar; //botoncito para eliminar
    private PeliculaDAO peliculaDAO;
    private JRadioButton rbId, rbNombre;// radio buttons para que el user pueda elegir entre eliminar una peli por id o titulo
    private ButtonGroup grupo;// es un contenerdor lógico que agrupa los rb, no se ve
    
    public EliminarPeliculaFrame(){
    
    setTitle("❌ Eliminar Película ❌");
    setSize(400, 230);
    
    setLocationRelativeTo(null);
    
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
     
    //hacemos bordecitos en la ventana
    ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
    
    //hacemos panel principal
    JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
    panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    
    //hacemos texto de instruccion
    JLabel lblInstruccion = new JLabel("Elija el método de eliminación de la película:");
    lblInstruccion.setFont(new Font("Arial", Font.BOLD, 15));
    panelPrincipal.add(lblInstruccion, BorderLayout.NORTH);
   
    //Inicializamos el dao
    peliculaDAO = new PeliculaDAO();
    
    //hacemos el panel central que va a tener rb y campo de texto
    JPanel panelCampos = new JPanel(new GridLayout(3, 2, 10, 10));
    
    rbId = new JRadioButton("Eliminar por ID", true);//el true hace que se seleccione ese  r button por defecto
    rbNombre = new JRadioButton("Eliminar por nombre");
    grupo = new ButtonGroup();
    grupo.add(rbId);
    grupo.add(rbNombre);
    
    panelCampos.add(rbId);
    panelCampos.add(rbNombre);
    panelCampos.add(new JLabel("Ingrese el valor:"));
    txtValor = new JTextField();
    panelCampos.add(txtValor);
    
    panelPrincipal.add(panelCampos, BorderLayout.CENTER);
    
    //agregamos el botones y su panel
    btnEliminar = new JButton("Eliminar");
    btnEliminar.addActionListener(e -> eliminarPelicula());
    
    btnLimpiar = new JButton("Limpiar");
    btnLimpiar.addActionListener(e-> LimpiezaUtil.limpiarCampos(txtValor));
    
    JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
    panelBotones.add(btnEliminar);
    panelBotones.add(btnLimpiar);
    
    panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
    add(panelPrincipal);
    
    setVisible(true);//es para que se muestre el jframe en pantalla, ya que por defecto no se ve
    }
    
   private void eliminarPelicula(){
       String valor = txtValor.getText().trim();
       
       if(valor.isEmpty()){
           JOptionPane.showMessageDialog(this, "Debe ingresar un valor", "Error", JOptionPane.ERROR_MESSAGE);
           return;
       }
              
       //según lo que haya elegido el user sucederá lo sig
       try{
           boolean eliminado = false;
           
          if(rbId.isSelected()){
              int id = Integer.parseInt(valor);
              eliminado = peliculaDAO.eliminarPeliPorID(id);
              
          }else{
              eliminado = peliculaDAO.eliminarPeliPorTitulo(valor);
          }
          
          if(eliminado == true){
              JOptionPane.showMessageDialog(this, "Película eliminada con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
          }else{
            JOptionPane.showMessageDialog(this, "No se encontró ninguna película con ese valor", "Error", JOptionPane.ERROR_MESSAGE);
          }
          
       }catch(NumberFormatException e){
           JOptionPane.showMessageDialog(this, "El ID debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
           
       }catch(Exception e){
           JOptionPane.showMessageDialog(this, "Ha ocurrido un error al intentar eliminar la película, " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
       }
   
   } 

}
