public class Main {
    public static void main(String[] args) {
        //Crear tarjeta de credito
        TarjetaCredito tarjeta = new TarjetaCredito("4312-4543-7656-9876", 5000);
        System.out.println("Limite inicial tajeta: $" + tarjeta.getLimite());
        System.out.println();

        //Procesar pagos
        tarjeta.procesarPago(1500.00);
        System.out.println("Transaccion: " + tarjeta.obtenerNumeroTransaccion());
        System.out.println("Limite restante: $" + tarjeta.getLimite());

        //Pago que excede limite
        tarjeta.procesarPago(4000.0);
        System.out.println();
    }
}