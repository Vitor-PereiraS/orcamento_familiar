package exception;

public class BusinessException extends Exception{

	private static final long serialVersionUID = 1L;
	private final String chave;
    private final Object[] parametros;

    public BusinessException(String chave, Object... parametros) {
        super(chave);
        this.chave = chave;
        this.parametros = parametros;
    }

    public String getChave() {
        return chave;
    }

    public Object[] getParametros() {
        return parametros;
    }
}
