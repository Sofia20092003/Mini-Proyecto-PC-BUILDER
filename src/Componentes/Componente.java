package Componentes;

public class Componente {
    private String nombre;
    private String fabricante;
    private double precio;
    private int consumoDeEnergia;

    public Componente(String nombre, String fabricante, double precio, int consumoDeEnergia) {
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.precio = precio;
        this.consumoDeEnergia = consumoDeEnergia;
    }

    public int getConsumoDeEnergia() {
        return consumoDeEnergia;
    }

    public void setConsumoDeEnergia(int consumoDeEnergia) {
        this.consumoDeEnergia = consumoDeEnergia;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Componente{" +
                "nombre='" + nombre + '\'' +
                ", fabricante='" + fabricante + '\'' +
                ", precio=" + precio +
                ", consumoDeEnergia=" + consumoDeEnergia +
                '}';
    }
}
