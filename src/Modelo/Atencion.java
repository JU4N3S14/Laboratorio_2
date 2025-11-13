package Modelo;

public class Atencion {
    private int NumeroAtencion;

    private String FechaAtencion;
    private String DetallesAtencion;
    private String Nombre_cliente;
    private double totalpago;


    public Atencion(int numeroAtencion, String fechaAtencion, String detallesAtencion, String nombre_cliente, double totalpago) {
        NumeroAtencion = numeroAtencion;
        FechaAtencion = fechaAtencion;
        DetallesAtencion = detallesAtencion;
        Nombre_cliente = nombre_cliente;
        this.totalpago = totalpago;
    }



}
