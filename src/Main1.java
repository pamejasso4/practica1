class Main1 {

    private double saldo;

    public Main1(double saldo){
        this.saldo = saldo;
    }

    public void retirar(double monto) throws SaldoInsuficiente {
        if (monto > saldo) {
            throw new SaldoInsuficiente("Error, no se puede retirar");
        }
        saldo -= monto;
        System.out.println("Retiro exitoso, saldo restante: " + saldo);
    }

    public static void main(String[] args) {
        Main1 cuenta = new Main1(500.0);

        try {
            cuenta.retirar(200.0);
            cuenta.retirar(400.0);
        } catch (SaldoInsuficiente e) {
            System.out.println("Excepcion capturada: " + e.getMessage());
        } finally {
            System.out.println("Bloque finally aqui, la ejecucion ha finalizado");
        }
    }
}

