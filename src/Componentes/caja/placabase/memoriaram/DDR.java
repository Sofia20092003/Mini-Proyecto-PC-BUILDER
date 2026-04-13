package Componentes.caja.placabase.memoriaram;

public class DDR extends MemoriaRam{
    private TipoMemoria tipo;

    public DDR(String nombre, String fabricante, double precio, int consumoDeEnergia,TipoMemoria tipo){
        super(nombre, fabricante, precio, consumoDeEnergia);
        this.tipo = tipo;
    }

    public TipoMemoria getTipo() {
        return tipo;
    }

    public void setTipo(TipoMemoria tipo) {
        this.tipo = tipo;
    }
}
