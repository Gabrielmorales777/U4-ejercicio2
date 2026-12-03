
public class Autonomo extends Trabajador {

    private double ingresosMensuales;

    public Autonomo(String nombre, String cuil, double ingresosMensuales) {
        super(nombre, cuil);
        this.ingresosMensuales = ingresosMensuales;
    }

    @Override
    public double calcularImpuesto() {
        return ingresosMensuales * 0.15;
    }
}
