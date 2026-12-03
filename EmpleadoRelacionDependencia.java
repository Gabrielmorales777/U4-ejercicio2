
public class EmpleadoRelacionDependencia extends Trabajador {

    private double sueldoBruto;

    public EmpleadoRelacionDependencia(String nombre, String cuil, double sueldoBruto) {
        super(nombre, cuil);
        this.sueldoBruto = sueldoBruto;
    }

    @Override
    public double calcularImpuesto() {
        return sueldoBruto * 0.10;
    }
}
