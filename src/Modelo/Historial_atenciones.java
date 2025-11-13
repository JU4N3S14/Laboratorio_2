package Modelo;

import java.util.Stack;

public class Historial_atenciones
{
    private Stack<Atencion> historial;


    public Historial_atenciones() {
        this.historial = new Stack<>();
    }

    public void push (Atencion atencion){
        historial.push(atencion);
    }

    public Atencion pop (){
        return historial.pop();
    }
    public Atencion peek(){
    return historial.peek();
    }
}
