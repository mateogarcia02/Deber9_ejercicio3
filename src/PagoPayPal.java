public class PagoPayPal implements MetodoPago, Reembolsable {

    private String email;
    private String token;

    public PagoPayPal(String email, String token) {
        this.email = email;
        this.token = token;
    }

    @Override
    public boolean validar() {
        return email.contains("@");
    }

    @Override
    public boolean procesarPago(double monto, String ref) {
        System.out.println("Pago procesado: $" + monto + " -Ref: " + ref);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "PAYPAL-" + email;
    }

    @Override
    public boolean procesarDevolucion(double monto, String motivo) {
        System.out.println("Devolución procesada PayPal: $" + monto);
        return true;
    }

    @Override
    public int diasParaDevolucion() {
        return 180;
    }
}
