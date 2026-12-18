package finanmadrid.persistencia.pojo;

/**
 * CatGuias entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CatGuias implements java.io.Serializable {

	// Fields

	private Long idGuia;
	private CatTransacciones catTransacciones;
	private CatCuentasContables catCuentasContables;
	private String tabla;
	private String campo;
	private String naturaleza;
	private String condicion;
	private FmatfTCatSubidentificador fmatfTCatSubidentificador;
	
	// Constructors

	/** default constructor */
	public CatGuias() {
	}

	/** minimal constructor */
	public CatGuias(Long idGuia, CatTransacciones catTransacciones,
			CatCuentasContables catCuentasContables, String naturaleza) {
		this.idGuia = idGuia;
		this.catTransacciones = catTransacciones;
		this.catCuentasContables = catCuentasContables;
		this.naturaleza = naturaleza;
	}

	/** full constructor */
	public CatGuias(Long idGuia, CatTransacciones catTransacciones, CatCuentasContables catCuentasContables, String tabla, String campo, String naturaleza, String condicion,
			FmatfTCatSubidentificador fmatfTCatSubidentificador) {
		super();
		this.idGuia = idGuia;
		this.catTransacciones = catTransacciones;
		this.catCuentasContables = catCuentasContables;
		this.tabla = tabla;
		this.campo = campo;
		this.naturaleza = naturaleza;
		this.condicion = condicion;
		this.fmatfTCatSubidentificador = fmatfTCatSubidentificador;
	}	

	// Property accessors

	public Long getIdGuia() {
		return this.idGuia;
	}

	public void setIdGuia(Long idGuia) {
		this.idGuia = idGuia;
	}

	public CatTransacciones getCatTransacciones() {
		return this.catTransacciones;
	}

	public void setCatTransacciones(CatTransacciones catTransacciones) {
		this.catTransacciones = catTransacciones;
	}

	public CatCuentasContables getCatCuentasContables() {
		return this.catCuentasContables;
	}

	public void setCatCuentasContables(CatCuentasContables catCuentasContables) {
		this.catCuentasContables = catCuentasContables;
	}

	public String getTabla() {
		return this.tabla;
	}

	public void setTabla(String tabla) {
		this.tabla = tabla;
	}

	public String getCampo() {
		return this.campo;
	}

	public void setCampo(String campo) {
		this.campo = campo;
	}

	public String getNaturaleza() {
		return this.naturaleza;
	}

	public void setNaturaleza(String naturaleza) {
		this.naturaleza = naturaleza;
	}

	public String getCondicion() {
		return this.condicion;
	}

	public void setCondicion(String condicion) {
		this.condicion = condicion;
	}

	public FmatfTCatSubidentificador getFmatfTCatSubidentificador() {
		return fmatfTCatSubidentificador;
	}

	public void setFmatfTCatSubidentificador(FmatfTCatSubidentificador fmatfTCatSubidentificador) {
		this.fmatfTCatSubidentificador = fmatfTCatSubidentificador;
	}

}