import Componentes.caja.Caja;
import Componentes.caja.FuenteAlimentacion;
import Componentes.caja.Tipo;
import Componentes.caja.placabase.PlacaBase;

import java.util.Scanner;

public class Principal {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuánto dinero tienes? ");
        double dinero = sc.nextDouble();

        Caja caja = new Caja("Caja1", "Corsair", 100, 10, Tipo.ATX);
        FuenteAlimentacion fuente = new FuenteAlimentacion("Fuente1", "EVGA", 120, 5, 600);
        PlacaBase placa = new PlacaBase("Placa1", "Asus", 200, 20, Tipo.ATX, true);

        double total = caja.getPrecio() + fuente.getPrecio() + placa.getPrecio();

        if (dinero >= total) {
            System.out.println("Compra hecha!. Cambio: " + (dinero - total));
        } else {
            System.out.println("Te faltan: " + (total - dinero));
        }
    }
}
