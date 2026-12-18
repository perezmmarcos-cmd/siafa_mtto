package finanmadrid.exceptions;

/**
 * objeto de excepciones de cotizacion
 * @author jbaldera
 *
 */
public class CotizadorException extends FinanMadridException
{

	private static final long serialVersionUID = 1L;
	public CotizadorException()
	{
		super();
	}

	public CotizadorException(Exception e)
	{
		super(e);
	}

    public CotizadorException(String key, String... args) {    	
		setKey(key);
		setArgs(args);
	}
    public CotizadorException(Throwable t, String key, String... args) {
    	super(t);
		setKey(key);
		setArgs(args);
	}
	
	public CotizadorException(String error)
	{
		super(error);
	}
}
