package finanmadrid.persistencia.pojo;


/**
 * ScoringPerfil entity. @author MyEclipse Persistence Tools
 * @author mpm
 */
public class FmatfTCatMop implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private String mop;
	private String descripcion;
	
	public FmatfTCatMop(String mop, String descripcion) {
		super();
		this.mop = mop;
		this.descripcion = descripcion;
	}
	public FmatfTCatMop() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getMop() {
		return mop;
	}
	public void setMop(String mop) {
		this.mop = mop;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
