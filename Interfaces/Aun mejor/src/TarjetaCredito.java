public class TarjetaCredito implements Pagable, Reembolsable, Rastreable{
    //Atributos propios
    private String numero;
    private double limite;

    public TarjetaCredito(String numero, double limite) {
        this.numero = numero;
        this.limite = limite;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    @Override
    public void procesarPago(double monto) {
        if (validarFondos(monto)){
            limite -=monto;
            System.out.println("Pago procesado: $" + monto);
        }else{
            System.out.println("Pago rechazado, fondos insuficientes");
        }
    }

    @Override
    public boolean validarFondos(double monto) {
        return limite >= monto;
    }

    @Override
    public String obtenerNumeroTransaccion() {
        return "TRX: "+System.currentTimeMillis();           //tiempo transcurrido en milisegundos desde 1 de enero 1970
    }

    @Override
    public void procesarReembolso(double monto) {
        limite += monto;
        System.out.println("Reembolso procesado: $" + monto);

    }
}