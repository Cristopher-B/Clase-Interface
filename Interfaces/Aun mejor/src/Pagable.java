public interface Pagable {
    void procesarPago(double monto);
    boolean validarFondos(double monto);
}
