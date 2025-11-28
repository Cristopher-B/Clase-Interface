public interface GPS {
    //Metodo abstracto
    void obtenerCoordenadasLugarEspecifico();
    //Metodo default
    default public void obtenerCoordenadasAproximadas(){
        System.out.println("Obteniendo coordenadas cercanas al usuario");
    }
}
