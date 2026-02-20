public class MainErr {
    public static void main(String[] args) {
        Main1 cuenta = null;

        try {
            cuenta.retirar(200.0);
            // b. Se atrapa Exception en lugar de SaldoInsuficienteException
        } catch (Exception e) {
            System.out.println("Excepcion capturada: " + e.getMessage());
            e.printStackTrace();
        } finally {
            System.out.println("Bloque finally alcanzado");
        }
    }
}