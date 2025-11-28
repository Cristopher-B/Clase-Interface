public class Main{
    public static void main(String[] args){
        Perro miPerro=new Perro("Tarzan");
        System.out.println("Tipo de ser: " + Animal.TIPO);
        miPerro.hacerSonido();
        miPerro.jugar();
        miPerro.mostrarAfecto();
        miPerro.moverse();
    }
}