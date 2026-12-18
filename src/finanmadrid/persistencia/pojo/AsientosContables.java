package finanmadrid.persistencia.pojo;


/**
 * AsientosContables entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class AsientosContables implements java.io.Serializable, Cloneable {

	public Object clone() {
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException e) {
            throw new InternalError(e.toString());
        }
    }
	
	// Fields

	private Long idContable;
	private CatTransacciones catTransacciones;
	private CatTiposReferencia catTiposReferencia;
	private Contabilidad contabilidad;
	private CatCuentasContables catCuentasContables;
	private Operaciones operaciones;
	private Double importe;
	private String naturaleza;
	private Long referencia;
	private Long numeroRecibo;
	private Long reverso;
	private FmatfTCatSubidentificador fmatfTCatSubidentificador;

	// Constructors

	/** default constructor */
	public AsientosContables(Long idContable) {
		this.idContable = idContable;
	}

	public AsientosContables() {
		
	}
	
	
	/** minimal constructor */
	public AsientosContables(Long idContable,
			CatTransacciones catTransacciones, Contabilidad contabilidad,
			CatCuentasContables catCuentasContables, Operaciones operaciones) {
		this.idContable = idContable;
		this.catTransacciones = catTransacciones;
		this.contabilidad = contabilidad;
		this.catCuentasContables = catCuentasContables;
		this.operaciones = operaciones;
	}

	
	public AsientosContables(Long idContable,
			CatTransacciones catTransacciones,
			CatTiposReferencia catTiposReferencia, Contabilidad contabilidad,
			CatCuentasContables catCuentasContables, Operaciones operaciones,
			Double importe, String naturaleza, Long referencia,
			Long numeroRecibo, Long reverso) {
		this.idContable = idContable;
		this.catTransacciones = catTransacciones;
		this.catTiposReferencia = catTiposReferencia;
		this.contabilidad = contabilidad;
		this.catCuentasContables = catCuentasContables;
		this.operaciones = operaciones;
		this.importe = importe;
		this.naturaleza = naturaleza;
		this.referencia = referencia;
		this.numeroRecibo = numeroRecibo;
		this.reverso = reverso;
	}
	
	/** full constructor */
	public AsientosContables(Long idContable, CatTransacciones catTransacciones, CatTiposReferencia catTiposReferencia, Contabilidad contabilidad, CatCuentasContables catCuentasContables,
			Operaciones operaciones, Double importe, String naturaleza, Long referencia, Long numeroRecibo, Long reverso, FmatfTCatSubidentificador fmatfTCatSubidentificador) {
		super();
		this.idContable = idContable;
		this.catTransacciones = catTransacciones;
		this.catTiposReferencia = catTiposReferencia;
		this.contabilidad = contabilidad;
		this.catCuentasContables = catCuentasContables;
		this.operaciones = operaciones;
		this.importe = importe;
		this.naturaleza = naturaleza;
		this.referencia = referencia;
		this.numeroRecibo = numeroRecibo;
		this.reverso = reverso;
		this.fmatfTCatSubidentificador = fmatfTCatSubidentificador;
	}

	public Long getIdContable() {
		return this.idContable;
	}

	public void setIdContable(Long idContable) {
		this.idContable = idContable;
	}

	public CatTransacciones getCatTransacciones() {
		return this.catTransacciones;
	}

	public void setCatTransacciones(CatTransacciones catTransacciones) {
		this.catTransacciones = catTransacciones;
	}

	public CatTiposReferencia getCatTiposReferencia() {
		return this.catTiposReferencia;
	}

	public void setCatTiposReferencia(CatTiposReferencia catTiposReferencia) {
		this.catTiposReferencia = catTiposReferencia;
	}

	public Contabilidad getContabilidad() {
		return this.contabilidad;
	}

	public void setContabilidad(Contabilidad contabilidad) {
		this.contabilidad = contabilidad;
	}

	public CatCuentasContables getCatCuentasContables() {
		return this.catCuentasContables;
	}

	public void setCatCuentasContables(CatCuentasContables catCuentasContables) {
		this.catCuentasContables = catCuentasContables;
	}

	public Operaciones getOperaciones() {
		return this.operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public Double getImporte() {
		return this.importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public String getNaturaleza() {
		return this.naturaleza;
	}

	public void setNaturaleza(String naturaleza) {
		this.naturaleza = naturaleza;
	}

	public Long getReferencia() {
		return this.referencia;
	}

	public void setReferencia(Long referencia) {
		this.referencia = referencia;
	}

	public Long getNumeroRecibo() {
		return this.numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Long getReverso() {
		return this.reverso;
	}

	public void setReverso(Long reverso) {
		this.reverso = reverso;
	}

	public FmatfTCatSubidentificador getFmatfTCatSubidentificador() {
		return this.fmatfTCatSubidentificador;
	}

	public void setFmatfTCatSubidentificador(FmatfTCatSubidentificador fmatfTCatSubidentificador) {
		this.fmatfTCatSubidentificador = fmatfTCatSubidentificador;
	}

}