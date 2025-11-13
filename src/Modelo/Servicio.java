package Modelo;

public class Servicio
{
    String nombre;
    int precio;
    int Duracion;
    String Recomendacion;
    String EspecieSugerida;

    public String getRecomendacion() {
        return Recomendacion;
    }

    public void setRecomendacion(String recomendacion) {
        Recomendacion = recomendacion;
    }

    public int getDuracion() {
        return Duracion;
    }

    public void setDuracion(int duracion) {
        Duracion = duracion;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecieSugerida() {
        return EspecieSugerida;
    }

    public void setEspecieSugerida(String especieSugerida) {
        EspecieSugerida = especieSugerida;
    }

    public Servicio(String nombre, int precio, int duracion, String recomendacion, String especieSugerida) {
        this.nombre = nombre;
        this.precio = precio;
        Duracion = duracion;
        Recomendacion = recomendacion;
        EspecieSugerida = especieSugerida;
    }

}
