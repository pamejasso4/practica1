class ProcesamientoException extends Exception {
    public ProcesamientoException(String mensaje) { super(mensaje); }
}

class ValidacionException extends Exception {
    public ValidacionException(String mensaje) { super(mensaje); }
}

public class MetodosAB {

    public void procesar() throws ProcesamientoException {
        throw new ProcesamientoException("Error al procesar los datos");
    }

    public void validar() throws ValidacionException {
        try {
            procesar();
        } catch (ProcesamientoException e) {
            throw new ValidacionException("Error al validar los datos");
        }
    }

    public static void main(String[] args) {
        try {
            new MetodosAB().validar();
        } catch (ValidacionException e) {
            e.printStackTrace();
        }
    }
}