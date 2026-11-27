package tp4.ejercicio01;

class MaterialDigital {
    private String titulo;

    public MaterialDigital(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void mostrarDescripcion() {
        System.out.println("material disponible en la biblioteca digital");
    }
}
