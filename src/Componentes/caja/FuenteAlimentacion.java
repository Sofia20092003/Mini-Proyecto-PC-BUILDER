package Componentes.caja;

import Componentes.Componente;

public class FuenteAlimentacion extends Componente {

    private int potencia;

    public FuenteAlimentacion(String nombre, String fabricante, double precio, int consumoDeEnergia, int potencia){
        super(nombre, fabricante, precio, consumoDeEnergia);
        this.potencia = potencia;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }
}
