package finanmadrid.persistencia.pojo;

import java.util.Date;


/**
 * FmatfTBitacoraTxns entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class FmatfTBitacoraTxns implements java.io.Serializable {
	private static final long serialVersionUID = 1L;

	// Fields
	private Long idBitacoraTxn;
	private CatUsuarios catUsuarios;
	private FmatfTTipoTxn fmatfTTipoTxn;
	private CatObjetos catObjetos;
	private Date fechaTxn;
	private String descripcion;
	private String comportamientoInicial;
	private String comportamientoFinal;

	// Constructors
	/** default constructor */
	public FmatfTBitacoraTxns() {
	}

	/** minimal constructor */
	public FmatfTBitacoraTxns(Long idBitacoraTxn) {
		this.idBitacoraTxn = idBitacoraTxn;
	}
	public FmatfTBitacoraTxns(CatUsuarios catUsuarios,
			FmatfTTipoTxn fmatfTTipoTxn, CatObjetos catObjetos, Date fechaTxn,
			String descripcion, String comportamientoInicial,
			String comportamientoFinal) {
		this.catUsuarios = catUsuarios;
		this.comportamientoInicial = comportamientoInicial;
		this.comportamientoFinal = comportamientoFinal;
		this.descripcion = descripcion;
		this.fechaTxn = fechaTxn;
		this.fmatfTTipoTxn = fmatfTTipoTxn;
	}
	
	public FmatfTBitacoraTxns(CatUsuarios catUsuarios,
			Long idTipoTxn, Date fechaTxn,
			String descripcion, String comportamientoInicial,
			String comportamientoFinal) {
		this.catUsuarios = catUsuarios;
		this.comportamientoInicial = comportamientoInicial;
		this.comportamientoFinal = comportamientoFinal;
		this.descripcion = descripcion;
		this.fechaTxn = fechaTxn;
		this.fmatfTTipoTxn = new FmatfTTipoTxn(idTipoTxn);
	}
	/** full constructor */
	public FmatfTBitacoraTxns(Long idBitacoraTxn, CatUsuarios catUsuarios,
			FmatfTTipoTxn fmatfTTipoTxn, CatObjetos catObjetos, Date fechaTxn,
			String descripcion, String comportamientoInicial,
			String comportamientoFinal) {
		this.idBitacoraTxn = idBitacoraTxn;
		this.catUsuarios = catUsuarios;
		this.fmatfTTipoTxn = fmatfTTipoTxn;
		this.catObjetos = catObjetos;
		this.fechaTxn = fechaTxn;
		this.descripcion = descripcion;
		this.comportamientoInicial = comportamientoInicial;
		this.comportamientoFinal = comportamientoFinal;
	}

	// Property accessors

	public Long getIdBitacoraTxn() {
		return this.idBitacoraTxn;
	}

	public void setIdBitacoraTxn(Long idBitacoraTxn) {
		this.idBitacoraTxn = idBitacoraTxn;
	}

	public CatUsuarios getCatUsuarios() {
		return this.catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public FmatfTTipoTxn getFmatfTTipoTxn() {
		return this.fmatfTTipoTxn;
	}

	public void setFmatfTTipoTxn(FmatfTTipoTxn fmatfTTipoTxn) {
		this.fmatfTTipoTxn = fmatfTTipoTxn;
	}

	public CatObjetos getCatObjetos() {
		return this.catObjetos;
	}

	public void setCatObjetos(CatObjetos catObjetos) {
		this.catObjetos = catObjetos;
	}

	public Date getFechaTxn() {
		return this.fechaTxn;
	}

	public void setFechaTxn(Date fechaTxn) {
		this.fechaTxn = fechaTxn;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getComportamientoInicial() {
		return this.comportamientoInicial;
	}

	public void setComportamientoInicial(String comportamientoInicial) {
		this.comportamientoInicial = comportamientoInicial;
	}

	public String getComportamientoFinal() {
		return this.comportamientoFinal;
	}

	public void setComportamientoFinal(String comportamientoFinal) {
		this.comportamientoFinal = comportamientoFinal;
	}

}