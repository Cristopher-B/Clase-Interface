public interface NombreInterface {
    //Constante (implicitamente public static final)
    int CONSTANTE = 100;
    //Metodo abstracto (implicitamente public abstract)
    void metodoAbstracto();
    //Metodo default (desde Java 8)
    static void metodoStatico(){
        //implementacion estatica
    }
    //Metodo private (desde Java9)
    private void metodoPrivado(){
        //Implementacion
    }
}
