
public class Curso {

    protected String nombreCurso;
    protected int horasTotales;
    protected double precioBase;

    public Curso(String nombreCurso, int horasTotales, double precioBase) {
        this.nombreCurso = nombreCurso;
        this.horasTotales = horasTotales;
        this.precioBase = precioBase;
    }

    public double calcularPrecioFinal() {
        return precioBase;
    }

    public boolean inscribirAlumno(String nombreAlumno) {
        System.out.println(nombreAlumno + " se inscribio en " + nombreCurso);
        return true;
    }

    public void mostrarInformacion() {
        System.out.println("Curso: " + nombreCurso);
        System.out.println("Horas totales: " + horasTotales);
        System.out.println("Precio base: $" + precioBase);
        System.out.println("Precio final: $" + calcularPrecioFinal());
    }
}
