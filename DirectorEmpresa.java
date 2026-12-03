
public class DirectorEmpresa extends Trabajador {

    private double honorarios;

    public DirectorEmpresa(String nombre, String cuil, double honorarios) {
        super(nombre, cuil);
        this.honorarios = honorarios;
    }

    @Override
    public double calcularImpuesto() {
        return honorarios * 0.20;
    }
}
