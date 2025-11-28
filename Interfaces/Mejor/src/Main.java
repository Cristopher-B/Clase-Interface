public class Main {
    public static void main(String[] args) {
        Smartphone technoSpark = new Smartphone();
        //Metodos de GPS
        technoSpark.obtenerCoordenadasLugarEspecifico();
        technoSpark.obtenerCoordenadasAproximadas();
        //Metodos de Radio
        technoSpark.iniciarRadio();
        technoSpark.cambiarEmisora();
        technoSpark.detenerRadio();
    }
}