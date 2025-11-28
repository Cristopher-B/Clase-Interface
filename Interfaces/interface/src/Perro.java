public class Perro implements Animal, Domestico{   //Una interface no puede implementar de otra interface pero si puede extendends
    //Atributo
    public String nombre;

    //Constructor


    public Perro(String nombre) {
        this.nombre = nombre;
    }

    //Implementar metodos
    @Override
    public void hacerSonido() {
        System.out.println(nombre + " ladra haciendo guau");
    }

    @Override
    public void moverse() {
        System.out.println(nombre + " corre y salta contento");
    }

    @Override
    public void jugar() {
        System.out.println(nombre + " mueve la cola feliz");
    }

    @Override
    public void mostrarAfecto() {
        System.out.println(nombre + " da la patita");
    }
}
