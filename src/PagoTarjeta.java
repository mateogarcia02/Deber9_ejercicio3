public class PagoTarjeta implements MetodoPago, Reembolsable, Verificable {

    private String numeroTarjeta;
    private String cvv;
    private String fecha;
    private String titular;

    public PagoTarjeta(String numeroTarjeta, String cvv, String fecha, String titular) {
        this.numeroTarjeta = numeroTarjeta;
        this.cvv = cvv;
        this.fecha = fecha;
        this.titular = titular;
    }

    @Override
    public boolean validar() {
        return cvv.length() == 3;
    }

    @Override
    public boolean verificarIdentidad(String documento) {
        System.out.println(" Identidad verificada: c.i " + documento);
        return true;
    }

    @Override
    public boolean esSeguro() {
        System.out.println("Método de pago seguro");
        return true;
    }

    @Override
    public boolean procesarPago(double monto, String ref) {
        if (!validar()) return false;
        System.out.println("Pago procesado: $" + monto + " -Ref: " + ref);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "TARJETA-xxxx-" + numeroTarjeta.substring(numeroTarjeta.length() - 4);
    }

    @Override
    public boolean procesarDevolucion(double monto, String motivo) {
        System.out.println("devolución procesada: $" + monto);
        System.out.println("Motivo: " + motivo);
        return true;
    }

    @Override
    public int diasParaDevolucion() {
        return 30;
    }
}

