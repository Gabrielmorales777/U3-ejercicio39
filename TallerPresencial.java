
public class TallerPresencial extends Curso {

    private int numeroAula;
    private String direccionFisica;
    private int cupoMaximo;
    private int alumnosInscritos;

    public TallerPresencial(String nombreCurso, int horasTotales,
                            double precioBase, int numeroAula,
                            String direccionFisica, int cupoMaximo) {

        super(nombreCurso, horasTotales, precioBase);
        this.numeroAula = numeroAula;
        this.direccionFisica = direccionFisica;
        this.cupoMaximo = cupoMaximo;
        this.alumnosInscritos = 0;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase * 1.15;
    }

    @Override
    public boolean inscribirAlumno(String nombreAlumno) {

        if (direccionFisica == null || direccionFisica.isBlank()) {
            System.out.println("Inscripcion rechazada: direccion no disponible.");
            return false;
        }

        if (alumnosInscritos >= cupoMaximo) {
            System.out.println("Inscripcion rechazada: el taller esta completo.");
            return false;
        }

        alumnosInscritos++;

        System.out.println(nombreAlumno + " se inscribio correctamente en el taller.");
        System.out.println("Cupos ocupados: " + alumnosInscritos +
                "/" + cupoMaximo);

        return true;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- TALLER PRESENCIAL ---");
        super.mostrarInformacion();
        System.out.println("Numero de aula: " + numeroAula);
        System.out.println("Direccion: " + direccionFisica);
        System.out.println("Cupo maximo: " + cupoMaximo);
        System.out.println("Alumnos inscritos: " + alumnosInscritos);
    }
}
