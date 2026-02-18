import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Persona persona1 = new Persona("John", "Doe");
        Persona persona2 = new Persona("Jane", "Smith");
        Mascota mascota1 = new Mascota("Fido", "Labrador", 3);
        MaquinaSoldar maquina1 = new MaquinaSoldar("Lincoln", "ProMig", 200, new String[]{"Acero", "Aluminio"});

        persona1.sacarPasaporte(987654321, "USA", LocalDate.of(2022, 1, 15), LocalDate.of(2032, 1, 14));
        persona1.tomarVuelo("Paris");

        persona2.sacarPasaporte(123456789, "Canada", LocalDate.of(2015, 6, 10), LocalDate.of(2025, 6, 9));
        persona2.tomarVuelo("Tokyo");

        persona1.adoptarMascota(mascota1);
        persona2.adoptarMascota(mascota1);
        persona1.jugarConMascota();
        persona2.jugarConMascota();

        persona1.usarMaquinaSoldar(maquina1, "Acero");
        persona2.usarMaquinaSoldar(maquina1, "Cobre");
    }
}
