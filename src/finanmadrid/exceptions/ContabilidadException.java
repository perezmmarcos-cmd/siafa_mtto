package finanmadrid.exceptions;

public class ContabilidadException extends FinanMadridException 
{
	public enum ContaTipo{PAGO, REVERSO, VIG_T_VEN, PROV_INTERES,ALTA};
	private static final long serialVersionUID = 1L;
	public ContabilidadException(ContaTipo tp)
	{
		super(tp.toString());
	}
	
	public ContabilidadException(Throwable t, ContaTipo tp)
	{
		super(t, tp.toString());
	}
    /**
     * Crear un nuevo objeto de tipo CargaBatchException.
     */
    public ContabilidadException() {
    }
    
    public ContabilidadException(Throwable t) {
    	super(t);
	}

    /**
     * Constructor
     *
     * @param valor Llave definida en la clase constante y existente en el
     *        archivo de recursos
     */
    public ContabilidadException(String valor) {
        super(valor);
    }

    public ContabilidadException(String key, String... args) {
    	super(key, args);
	}
    public ContabilidadException(Throwable t, String key, String... args) {
    	super(t, key, args);
	}

}
