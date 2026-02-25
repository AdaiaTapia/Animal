public class Perro extends Animal {
    private String raza;

    public Perro(String nombre, int edad, String raza) {
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " (" + raza + ", " + edad + " años) dice: ¡Guau guau!");
    }
}