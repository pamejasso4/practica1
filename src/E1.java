public class E1 {
    public static void main(String[] args) {
        try {
            throw new Exception("Error: algo salio mal");
        } catch (Exception e) {
            System.out.println("Excepción capturada: " + e.getMessage());
        }
        finally {
            System.out.println("Finally alcanzado, ejecucion terminada");
        }
    }
}
