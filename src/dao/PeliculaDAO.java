
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import database.ConexionDB;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Pelicula;



//Clase encargada de comunicarse con la bd para crear, leer, actualizar y eliminar pelis

public class PeliculaDAO {
   
    public boolean insertarPelicula(Pelicula p){
        String sql = "INSERT INTO cartelera (titulo, director, anio, duracion, genero) VALUES (?, ?, ?, ?, ?)";
    
        //obtenemos la conexión con la DB y preparamos la consulta con parametros
        try(Connection con = ConexionDB.getConnection(); PreparedStatement ps= con.prepareStatement(sql)){
        
            //asignamos valores a los parametros ?
            ps.setString(1, p.getTitulo());
            ps.setString(2, p.getDirector());
            ps.setInt(3, p.getAnio());
            ps.setInt(4, p.getDuracion());
            ps.setString(5, p.getGenero());
            
            //ejecutamos la inserción
            ps.executeUpdate();
            System.out.println("Película insertada con éxito ✔");
            return true;
            
        }catch(SQLException e){
            System.out.println("Lo sentimos, ha ocurrido un error al insertar la película, " + e.getMessage());
            return false;
        }
    }
    
    public List<Pelicula> listarPelis(){
        //creamos e inicializamos una arraylist que guardará las representaciones de cada peli extraida de la BD
        List<Pelicula> pelis= new ArrayList<>();
        
        //definimos la consulta sql que se ejecutará, recordar que el SELECT * pide todas las columnas de la tabla cartelera
        String sql = "SELECT * FROM cartelera";
        
        //abrimos un try with resources                 
        try(Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery();){
            
            while(rs.next()){
                Pelicula p = new Pelicula (rs.getInt("idCartelera"), rs.getString("titulo"), rs.getString("director"), rs.getInt("anio"), rs.getInt("duracion"), rs.getString("genero"));
                pelis.add(p);
            }
            
        }catch(SQLException e){
            System.out.println("Lo sentimos, ha ocurrido un error al listar las películas, " + e.getMessage());
        }
        return pelis;
    }
    
    public List<Pelicula> listarPelisConFiltro(String genero, int anioInicio, int anioFin){
        List<Pelicula> pelis = new ArrayList();
        
        String sql = "SELECT * FROM cartelera WHERE anio BETWEEN ? AND ?";
        
        //si el genero es uno especifico agregamos la condición de genero al string sql
        if(!genero.equalsIgnoreCase("Todos")){
            sql += " AND genero = ?";
        }
        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            
        //agregamos los parametros de los rangos de años
        ps.setInt(1, anioInicio);
        ps.setInt(2, anioFin);
        
        //si el user eligió un genero especifico, pasamos el parametro
        if(!genero.equalsIgnoreCase("Todos")){
            ps.setString(3, genero);
        }
        ResultSet rs = ps.executeQuery();
        
         while(rs.next()){
                Pelicula p = new Pelicula(rs.getInt("idCartelera"), rs.getString("titulo"), rs.getString("director"), rs.getInt("anio"), rs.getInt("duracion"), rs.getString("genero"));
                pelis.add(p);
            }
        }catch(SQLException e){
            System.out.println("Lo sentimos, ha ocurrido un error al listar las películas con filtros, " + e.getMessage());
        }
        return pelis;
    }
    
    public Pelicula buscarPorId(int idCartelera){
        String sql = "SELECT * FROM cartelera WHERE idCartelera = ?";
        
        //recordar que Connection con.. obtiene la conexion a la BD usando la clase ConexionDB y el PreparedStatement... prepara la consulta sql de forma segura´para ejecutar
        try(Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setInt(1, idCartelera);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                return new Pelicula(rs.getInt("idCartelera"), rs.getString("titulo"), rs.getString("director"), rs.getInt("anio"), rs.getInt("duracion"), rs.getString("genero"));
            }
   
        }catch(SQLException e){
            System.out.println("Ha ocurrido un error al buscar por ID, " + e.getMessage());
        }
        return null;
    }
    
    public List<Pelicula> buscarPeliPorTitulo(String titulo){
        List<Pelicula> resultados = new ArrayList<>();
        
        //definimos consulta sql, recordar que LIKE nos permite buscar coincidencias parciales
        String sql = "SELECT * FROM cartelera WHERE titulo LIKE ?";
        
        try(Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
            
            //reemplazamos el primer parametro ? en la consulta sql con el valor buscado
            //descubrí que el % es como un comodín en sql, en este caso %titulo% significa que puede haber cualquier cosa antes o después del titulo, permitiendo encontrar coincidencias parciales, no solo exactas :D
            ps.setString(1, "%" + titulo + "%");
            
            //ejecutamos la sentencia y obtenemos un rs que contiene las filas que cumplen con nuestra condición
            //recordar que como en los otros 2 métodos se puede poner el rs en el try with resources para que se cierre solito
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Pelicula p = new Pelicula(rs.getInt("idCartelera"), rs.getString("titulo"), rs.getString("director"), rs.getInt("anio"), rs.getInt("duracion"), rs.getString("genero"));
                resultados.add(p);
            }
            
            rs.close();
            
        }catch(SQLException e){
            System.out.println("Ha ocurrido un error al buscar por nombre, " + e.getMessage());
        }
        return resultados;
    }
    
    public void actualizarPeli(Pelicula p){
        
        //definimos la consulta sql, recordar que los ? son parametro que se reemplazaran, el WHERE asegura que solo se reemplacen los valores de la peli correcta
        String sql = "UPDATE cartelera SET titulo=?, director=?, anio=?, duracion=?, genero=? WHERE idCartelera=?";
        
        try(Connection con = ConexionDB.getConnection();PreparedStatement ps = con.prepareStatement(sql)){
            
            ps.setString(1, p.getTitulo());
            ps.setString(2, p.getDirector());
            ps.setInt(3, p.getAnio());
            ps.setInt(4, p.getDuracion());
            ps.setString(5, p.getGenero());
            ps.setInt(6, p.getIdCartelera());
            
            //ejecuta la consulta y excecuteUpdate nos devuelve el num de filas afectadas
            ps.executeUpdate();
            
            System.out.println("Película actualizada con éxito ✔");
            
        }catch(SQLException e){
            System.out.println("Ha ocurrido un error al actualizar, " + e.getMessage()); 
        }
    }
    
    public boolean eliminarPeliPorID(int id){
        String sql = "DELETE FROM cartelera WHERE idCartelera=?";
        
        try(Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
        
            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();//nos devuelve el num de filas eliminadas
            return filasAfectadas > 0;//y nos da true si si
            
        }catch(SQLException e){
            System.out.println("Ha ocurrido un error al eliminar la película, " + e.getMessage());
        }
        return false;
    }
    
    public boolean eliminarPeliPorTitulo(String titulo){
        String sql = "DELETE * FROM cartelera WHERE titulo = ?";
        
        try(Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)){
        
            ps.setString(1, titulo);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        }catch(SQLException e){
            System.out.println("Ha ocurrido un error al eliminar la película, " + e.getMessage());
        }
       return false;
    }
    
    
}
