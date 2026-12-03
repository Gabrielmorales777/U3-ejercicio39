
public class CursoGrabado extends Curso {

    private String plataformaAlojamiento;
    private String fechaLimiteAcceso;

    public CursoGrabado(String nombreCurso, int horasTotales,
                        double precioBase, String plataformaAlojamiento,
                        String fechaLimiteAcceso) {

        super(nombreCurso, horasTotales, precioBase);
        this.plataformaAlojamiento = plataformaAlojamiento;
        this.fechaLimiteAcceso = fechaLimiteAcceso;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase * 0.90;
    }

    @Override
    public boolean inscribirAlumno(String nombreAlumno) {
        System.out.println("Verificando acceso a la plataforma...");

        if (plataformaAlojamiento == null ||
                plataformaAlojamiento.isBlank()) {
            System.out.println("Inscripcion rechazada: plataforma no disponible.");
            return false;
        }

        System.out.println("Acceso habilitado en " + plataformaAlojamiento);
        System.out.println(nombreAlumno + " se inscribio correctamente.");
        return true;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- CURSO GRABADO ---");
        super.mostrarInformacion();
        System.out.println("Plataforma: " + plataformaAlojamiento);
        System.out.println("Fecha limite de acceso: " + fechaLimiteAcceso);
    }
}
