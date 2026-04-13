package Componentes.caja;

import Componentes.Componente;

public class Caja extends Componente {

    private Tipo tipo;

    public Caja(String nombre, String fabricante, double precio, int consumoDeEnergia, Tipo tipo) {
        super(nombre, fabricante, precio, consumoDeEnergia);
        this.tipo = tipo;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Caja{" +
                "nombre='" + this.getNombre()+ '\'' +
                ", fabricante='" + this.getFabricante() + '\'' +
                ", precio=" + this.getPrecio() +
                ", consumoDeEnergia=" + this.getConsumoDeEnergia() +
                "tipo=" + tipo +
                '}';
    }
}
