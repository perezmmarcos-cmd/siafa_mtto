package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * FmatfTMercadoCambiVal entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTMercadoCambiVal implements java.io.Serializable {

	// Fields

	private Long idMcv;
	private CatUsuarios catUsuarios;
	private FmatfTIndicadoresFinanci fmatfTIndicadoresFinanci;
	private Double valor;
	private Date fechaCotizacion;

	// Constructors

	/** default constructor */
	public FmatfTMercadoCambiVal() {
	}

	
	public FmatfTMercadoCambiVal(CatUsuarios catUsuarios, FmatfTIndicadoresFinanci fmatfTIndicadoresFinanci, Double valor, Date fechaCotizacion) {
		super();
		this.catUsuarios = catUsuarios;
		this.fmatfTIndicadoresFinanci = fmatfTIndicadoresFinanci;
		this.valor = valor;
		this.fechaCotizacion = fechaCotizacion;
	}


	/** minimal constructor */
	public FmatfTMercadoCambiVal(Long idMcv, FmatfTIndicadoresFinanci fmatfTIndicadoresFinanci, Double valor, Date fechaCotizacion) {
		this.idMcv = idMcv;
		this.fmatfTIndicadoresFinanci = fmatfTIndicadoresFinanci;
		this.valor = valor;
		this.fechaCotizacion = fechaCotizacion;
	}

	/** full constructor */
	public FmatfTMercadoCambiVal(Long idMcv, CatUsuarios catUsuarios, FmatfTIndicadoresFinanci fmatfTIndicadoresFinanci, Double valor, Date fechaCotizacion) {
		this.idMcv = idMcv;
		this.catUsuarios = catUsuarios;
		this.fmatfTIndicadoresFinanci = fmatfTIndicadoresFinanci;
		this.valor = valor;
		this.fechaCotizacion = fechaCotizacion;
	}

	// Property accessors

	public Long getIdMcv() {
		return this.idMcv;
	}

	public void setIdMcv(Long idMcv) {
		this.idMcv = idMcv;
	}

	public CatUsuarios getCatUsuarios() {
		return this.catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public FmatfTIndicadoresFinanci getFmatfTIndicadoresFinanci() {
		return this.fmatfTIndicadoresFinanci;
	}

	public void setFmatfTIndicadoresFinanci(FmatfTIndicadoresFinanci fmatfTIndicadoresFinanci) {
		this.fmatfTIndicadoresFinanci = fmatfTIndicadoresFinanci;
	}

	public Double getValor() {
		return this.valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public Date getFechaCotizacion() {
		return this.fechaCotizacion;
	}

	public void setFechaCotizacion(Date fechaCotizacion) {
		this.fechaCotizacion = fechaCotizacion;
	}

}