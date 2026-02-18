import java.time.LocalDate;

public class Persona {
    private String nombre;
    private String apellido;
    private Pasaporte pasaporte;
    private Mascota mascota;

    public Persona(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Pasaporte getPasaporte() {
        return pasaporte;
    }

    private void setPasaporte(Pasaporte pasaporte) {
        this.pasaporte = pasaporte;
    }

    // Métodos relacionados a Pasaporte

    public void sacarPasaporte(int numero, String nacionalidad, LocalDate fechaEmision, LocalDate fechaVencimiento) {
        Pasaporte pasaporte = new Pasaporte(
            numero,
            nacionalidad,
            fechaEmision,
            fechaVencimiento
        );
        setPasaporte(pasaporte);
    }

    public void tomarVuelo(String destino) {
        if (pasaporte != null && pasaporte.estaVigente()) {
            System.out.println(nombre + " " + apellido + " ha tomado un vuelo a " + destino);
        } else {
            System.out.println(nombre + " " + apellido + " no puede tomar el vuelo a " + destino + " porque no tiene un pasaporte vigente.");
        }
    }

    // Métodos relacionados a Mascota

    public void adoptarMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void jugarConMascota() {
        if (mascota != null) {
            System.out.println(nombre + " está jugando con su mascota " + mascota.getNombre());
        } else {
            System.out.println(nombre + " no tiene una mascota para jugar.");
        }
    }

    // Métodos relacionados a MaquinaSoldar

    public void usarMaquinaSoldar(MaquinaSoldar maquina, String metal) {
        maquina.soldar(metal);
    }

}
