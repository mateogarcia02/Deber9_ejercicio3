public class Main {
    public static void main(String[] args) {

        PagoTarjeta tarjeta = new PagoTarjeta("1234565678", "123", "12/28", "Mateo");
        PagoPayPal paypal = new PagoPayPal("usuario@email.com", "TOKEN123");
        PagoTransferencia trans = new PagoTransferencia("1234567890", "Pichincha", "Mateo");

        System.out.println("=== PROCESAMIENTO DE PAGOS ===");

        tarjeta.validar();
        tarjeta.verificarIdentidad("1234567890");
        tarjeta.esSeguro();
        tarjeta.procesarPago(250, "TXN-001");
        System.out.println("Comprobante: " + tarjeta.generarComprobante());

        paypal.validar();
        paypal.procesarPago(180, "TXN-002");
        System.out.println("Comprobante: " + paypal.generarComprobante());

        trans.validar();
        trans.verificarIdentidad("0980192302");
        trans.esSeguro();
        trans.procesarPago(500, "TXN-003");
        System.out.println("Comprobante: " + trans.generarComprobante());

        System.out.println("\n=== DEVOLUCIONES ===");

        tarjeta.procesarDevolucion(50, "Produccto defectuoso");
        System.out.println("Días permitdos: " + tarjeta.diasParaDevolucion());

        System.out.println("✗ La transferencia non permite devoluciones");
    }
}
