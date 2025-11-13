package Modelo;

import java.util.ArrayList;

public class Servicio_atendido
{
    int cantidadMascotas;
    Servicio servicio;
    double subtotal;
    private ArrayList<String> Extras;

    public Servicio_atendido(int cantidadMascotas, Servicio servicio, double subtotal, ArrayList<String> extras) {
        this.cantidadMascotas = cantidadMascotas;
        this.servicio = servicio;
        this.subtotal = subtotal;
        this.Extras = new ArrayList<>();
    }
    public void agregarExtra(String extra, double precioExtra) {
        this.subtotal += precioExtra;
        Extras.add(extra);
    }

    public void calcularSubtotal() {
       subtotal = servicio.getPrecio() * cantidadMascotas;
    }
}
