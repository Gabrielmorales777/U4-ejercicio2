
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Trabajador> trabajadores = new ArrayList<>();

        // Creamos los trabajadores
        EmpleadoRelacionDependencia empleado =
                new EmpleadoRelacionDependencia("Gabriel", "20-12345678-9", 1000000);

        Autonomo autonomo =
                new Autonomo("Carlos", "20-23456789-0", 800000);

        DirectorEmpresa director =
                new DirectorEmpresa("Lucia", "27-34567890-1", 2000000);

        // Agregamos los trabajadores a la lista
        trabajadores.add(empleado);
        trabajadores.add(autonomo);
        trabajadores.add(director);

        // Procesamos los impuestos
        EstudioContable estudio = new EstudioContable();

        estudio.procesarTrabajadores(trabajadores);
    }
}
