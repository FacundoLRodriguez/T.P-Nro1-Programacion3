package unlar.edu.ar.exception;

public class LimitePrestamosExcedidoException extends Exception {
    private static final long serialVersionUID = 1L;
    public LimitePrestamosExcedidoException(String mensaje) {
        super(mensaje);
    }
}