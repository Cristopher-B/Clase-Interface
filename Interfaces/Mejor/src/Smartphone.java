public class Smartphone implements GPS, Radio{
    @Override
    public void obtenerCoordenadasLugarEspecifico() {
        System.out.println("Voy a obtener las coordenadas, usando librerias nativas");
    }

    @Override
    public void iniciarRadio() {
        System.out.println("Voy a abrir un canal dedicado");
    }

    @Override
    public void detenerRadio() {
        System.out.println("El usuario debe presionar el botor detener");
    }

    @Override
    public void cambiarEmisora() {
        System.out.println("El usuario le da clic en el boton cambiar emisora");
    }
}
