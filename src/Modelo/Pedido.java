package Modelo;

import java.util.ArrayList;

public class Pedido
{
    private ArrayList<Servicio_atendido> servicios;
    private double descuento;
    private double total;

    public pedido(){
        servicios = new ArrayList<>();
        descuento = 0;
        total = 0;
    }

    public void agregarServicio(Servicio_atendido servicio){
        servicios.add(servicio);
    }

    public void eliminarServicio(Servicio_atendido servicio){
        servicios.remove(servicio);
    }

    public void calcularTotal(){
        total = 0;
        for(Servicio_atendido servicio : servicios){
            total += servicio.subtotal;
        }
        total -= total * descuento;
    }
}
