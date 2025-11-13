package Controlador;

import Modelo.Servicio;
import Vista.Vista_principal;

import java.util.ArrayList;

public class Controlador_servicio
{
    private Vista_principal vista;
    private ArrayList<Servicio> listaServicios;

    public controlador_servicio(Vista_principal vista, ArrayList<Servicio> listaServicios) {
        this.vista = vista;
        this.listaServicios = listaServicios;

        Cargarservicios();

    }

}
