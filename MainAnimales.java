public class MainAnimales {
    public static void main(String[] args) {
        // Instanciamos un Perro
        // Pasamos: Nombre, Edad y Raza
        Perro miMascota = new Perro("Luna", 3, "Golden Retriever");

        System.out.println("--- Registro Veterinario ---");
        // Ejecutamos el sonido personalizado
        miMascota.hacerSonido();
    }
}