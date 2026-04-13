package Componentes.ordenador;

import Componentes.caja.Caja;
import Componentes.caja.FuenteAlimentacion;
import Componentes.caja.placabase.Gpu;
import Componentes.caja.placabase.PlacaBase;

public class Ordenador {
    private Caja caja;
    private PlacaBase placa;
    private FuenteAlimentacion fuente;

    public Ordenador(Caja caja, PlacaBase placa, FuenteAlimentacion fuente){
        this.caja = caja;
        this.placa = placa;
        this.fuente = fuente;
    }

    public FuenteAlimentacion getFuente() {
        return fuente;
    }

    public void setFuente(FuenteAlimentacion fuente) {
        this.fuente = fuente;
    }

    public PlacaBase getPlaca() {
        return placa;
    }

    public void setPlaca(PlacaBase placa) {
        this.placa = placa;
    }

    public Caja getCaja() {
        return caja;
    }

    public void setCaja(Caja caja) {
        this.caja = caja;
    }


    public boolean encender(){
        int consumoTotal= caja.getConsumoDeEnergia() + placa.getConsumoDeEnergia();

        for (Gpu g : placa.getGpus()){
            consumoTotal+= g.getConsumoDeEnergia();
        }

        return consumoTotal < fuente.getPotencia();
    }
}
