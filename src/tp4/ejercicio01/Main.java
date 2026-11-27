package tp4.ejercicio01;

public class Main {
    public static void main(String[] args) {
        LibroDigital libro = new LibroDigital("libro1");
        Audiolibro audio = new Audiolibro("audio1");

        libro.mostrarDescripcion();
        System.out.println();
        audio.mostrarDescripcion();
    }
}
