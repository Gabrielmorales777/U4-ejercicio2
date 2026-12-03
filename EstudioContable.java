
import java.util.ArrayList;

public class EstudioContable {

    public void procesarTrabajadores(ArrayList<Trabajador> trabajadores) {

        double recaudacionTotal = 0;

        System.out.println("\n========== REPORTE FINANCIERO ==========");

        for (Trabajador trabajador : trabajadores) {

            double impuesto = trabajador.calcularImpuesto();

            System.out.println("Nombre: " + trabajador.getNombre());
            System.out.println("CUIL: " + trabajador.getCuil());
            System.out.println("Impuesto: $" + impuesto);
            System.out.println("----------------------------------------");

            recaudacionTotal += impuesto;
        }

        System.out.println("RECAUDACION TOTAL: $" + recaudacionTotal);
        System.out.println("========================================");
    }
}
