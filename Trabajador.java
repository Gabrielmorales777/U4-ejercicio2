
public abstract class Trabajador {

    protected String nombre;
    protected String cuil;

    public Trabajador(String nombre, String cuil) {
        this.nombre = nombre;
        this.cuil = cuil;
    }

    public abstract double calcularImpuesto();

    public String getNombre() {
        return nombre;
    }

    public String getCuil() {
        return cuil;
    }
}
