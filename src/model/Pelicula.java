
package model;


public class Pelicula {
    
    private int IdCartelera;
    private String titulo;
    private String director;
    private int anio;
    private int duracion;
    private String genero;
    
    //constructor vacio
    public Pelicula() {
    }

    //constructor completo
    public Pelicula(int IdCartelera, String titulo, String director, int anio, int duracion, String genero) {
        this.IdCartelera = IdCartelera;
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.duracion = duracion;
        this.genero = genero;
    }
    
    //getters y setters

    public int getIdCartelera() {
        return IdCartelera;
    }

    public int getAnio() {
        return anio;
    }

    public int getDuracion() {
        return duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDirector() {
        return director;
    }

    public String getGenero() {
        return genero;
    }

    
    
    public void setIdCartelera(int IdCartelera) {
        this.IdCartelera = IdCartelera;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    
    
}
