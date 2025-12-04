public class PagoTransferencia implements MetodoPago, Verificable {

    private String cuenta;
    private String banco;
    private String titular;

    public PagoTransferencia(String cuenta, String banco, String titular) {
        this.cuenta = cuenta;
        this.banco = banco;
        this.titular = titular;
    }

    @Override
    public boolean validar() {
        return cuenta.length() == 10;
    }

    @Override
    public boolean verificarIdentidad(String documento) {
        System.out.println("Identidad verificada: c.i " + documento);
        return true;
    }

    @Override
    public boolean esSeguro() {
        System.out.println("Método de pago seguro");
        return true;
    }

    @Override
    public boolean procesarPago(double monto, String ref) {
        System.out.println("Pago procesado: $" + monto + " -Ref: " + ref);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "TRANSFER-" + cuenta;
    }
}
