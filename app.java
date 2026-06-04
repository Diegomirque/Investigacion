class Animal {
    public void sonido() {
        System.out.println("Hace un sonido");
    }
}

class Perro extends Animal {
    @Override
    public void sonido() {
        System.out.println("Guau Guau");
    }
}

public class App {

    public static void mostrar(String nombre, int edad) {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }

    public static void main(String[] args) {

        // Sobreescritura de métodos
        Perro perro = new Perro();
        perro.sonido();

        // Parametros (Java solo maneja parametros por posicion)
        mostrar("Juan", 18);
        mostrar("Pedro", 20);
    }
}