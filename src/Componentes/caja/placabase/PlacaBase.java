package Componentes.caja.placabase;

import Componentes.Componente;
import Componentes.caja.Tipo;
import Componentes.caja.placabase.memoriaram.DDR;
import Componentes.caja.placabase.memoriaram.GDDR;
import Componentes.caja.placabase.memoriaram.MemoriaRam;
import Componentes.caja.placabase.memoriaram.TipoMemoria;

import java.util.ArrayList;

public class PlacaBase extends Componente {

    private Tipo tipoCaja;
    private boolean gaming;
    private ArrayList<MemoriaRam> rams;
    private ArrayList<Gpu> gpus;

    public PlacaBase(String nombre, String fabricante, double precio, int consumoDeEnergia, Tipo tipoCaja, boolean gaming) {
        super(nombre, fabricante, precio, consumoDeEnergia);
        this.gaming = gaming;
        this.rams = new ArrayList<MemoriaRam>();
        this.gpus = new ArrayList<Gpu>();
        this.tipoCaja = tipoCaja;
    }

    public Tipo getTipoCaja() {
        return tipoCaja;
    }

    public void setTipoCaja(Tipo tipoCaja) {
        this.tipoCaja = tipoCaja;
    }

    public ArrayList<MemoriaRam> getRams() {
        return rams;
    }

    public void setRams(ArrayList<MemoriaRam> rams) {
        this.rams = rams;
    }

    public ArrayList<Gpu> getGpus() {
        return gpus;
    }

    public void setGpus(ArrayList<Gpu> gpus) {
        this.gpus = gpus;
    }

    public boolean isGaming() {
        return gaming;
    }

    public void setGaming(boolean gaming) {
        this.gaming = gaming;
    }

    @Override
    public String toString() {
        return "PlacaBase{" +
                "nombre='" + this.getNombre() + '\'' +
                ", fabricante='" + this.getFabricante() + '\'' +
                ", precio=" + this.getPrecio() +
                ", consumoDeEnergia=" + this.getConsumoDeEnergia() +
                "gaming=" + gaming +
                '}';
    }

    public boolean agregarRAM(MemoriaRam ram) {
        if (rams.size() >=4){
            return false;
        }
        if (ram instanceof GDDR){
            return false;
        }

        if (ram instanceof DDR){
            DDR nueva = (DDR) ram;

            for (MemoriaRam r : rams) {
                if (r instanceof DDR) {
                    DDR existente = (DDR) r;

                    if (existente.getTipo() != nueva.getTipo()) {
                        return false;
                    }
                }
            }
        }

        rams.add(ram);
        return true;
    }

    public boolean agregarGpu(Gpu gpu) {
        if (gaming){
            if (gpus.size() >=2){
                return false;
            }
        }else {
            if (gpus.size() >=1){
                return false;
            }
        }
        gpus.add(gpu);
        return true;
    }

    public void inspeccionarRAM(){
        int ddr4=0, ddr5=0, gddr=0;

        for (MemoriaRam r : rams) {
            if (r instanceof DDR d) {
                if (d.getTipo() == TipoMemoria.DDR4) {
                    ddr4++;
                }else {
                    ddr5++;
                }
            }else if (r instanceof GDDR) {
                gddr++;
            }
        }

        System.out.println("DDR4: "+ddr4);
        System.out.println("DDR5: "+ddr5);
        System.out.println("GDDR: "+gddr);
    }
}
