package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * @author amarroqu
 * 
 */
public class SqlSeguros implements Serializable {

	private static final long serialVersionUID = -2459678392291909550L;
	
	private Long id;
	private Double montoFinanciado;
	private Long idTipoPoliza;
	private Double seguroAutoFinanciado;
	private Double seguroAutoNoFinanciado;
	private Double seguroVidaFinanciado;
	private Double seguroVidaNoFinanciado;
	private String mensualidades;
	
	public SqlSeguros() {
		super();
	}

	public SqlSeguros(Long id, Double montoFinanciado, Long idTipoPoliza, Double seguroAutoFinanciado, Double seguroAutoNoFinanciado, Double seguroVidaFinanciado,
			Double seguroVidaNoFinanciado) {
		super();
		this.id = id;
		this.montoFinanciado = montoFinanciado;
		this.idTipoPoliza = idTipoPoliza;
		this.seguroAutoFinanciado = seguroAutoFinanciado;
		this.seguroAutoNoFinanciado = seguroAutoNoFinanciado;
		this.seguroVidaFinanciado = seguroVidaFinanciado;
		this.seguroVidaNoFinanciado = seguroVidaNoFinanciado;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Double getMontoFinanciado() {
		return montoFinanciado;
	}

	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}

	public Long getIdTipoPoliza() {
		return idTipoPoliza;
	}

	public void setIdTipoPoliza(Long idTipoPoliza) {
		this.idTipoPoliza = idTipoPoliza;
	}

	public Double getSeguroAutoFinanciado() {
		return seguroAutoFinanciado;
	}

	public void setSeguroAutoFinanciado(Double seguroAutoFinanciado) {
		this.seguroAutoFinanciado = seguroAutoFinanciado;
	}

	public Double getSeguroAutoNoFinanciado() {
		return seguroAutoNoFinanciado;
	}

	public void setSeguroAutoNoFinanciado(Double seguroAutoNoFinanciado) {
		this.seguroAutoNoFinanciado = seguroAutoNoFinanciado;
	}

	public Double getSeguroVidaFinanciado() {
		return seguroVidaFinanciado;
	}

	public void setSeguroVidaFinanciado(Double seguroVidaFinanciado) {
		this.seguroVidaFinanciado = seguroVidaFinanciado;
	}

	public Double getSeguroVidaNoFinanciado() {
		return seguroVidaNoFinanciado;
	}

	public void setSeguroVidaNoFinanciado(Double seguroVidaNoFinanciado) {
		this.seguroVidaNoFinanciado = seguroVidaNoFinanciado;
	}

	public String getMensualidades() {
		return mensualidades;
	}

	public void setMensualidades(String mensualidades) {
		this.mensualidades = mensualidades;
	}
	
}
