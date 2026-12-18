package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * 
 * @author amarroqu
 * 
 */
public class SqlSegurosDetalle implements Serializable {

	private static final long serialVersionUID = -2459678392291909550L;
	
	private Long id;
	private Double montoFinanciado;
	private Date inicioPolizas;
	private Long tipoPolizaAuto;
	private Long formaPagoAuto;
	private Double montoAuto;
	private Long tipoPolizaVida;
	private Long formaPagoVida;
	private Double montoVida;
	
	public SqlSegurosDetalle() {
		super();
	}

	public SqlSegurosDetalle(Long id, Double montoFinanciado, Date inicioPolizas, Long tipoPolizaAuto, Long formaPagoAuto, Double montoAuto, Long tipoPolizaVida, Long formaPagoVida, Double montoVida) {
		super();
		this.id = id;
		this.montoFinanciado = montoFinanciado;
		this.inicioPolizas = inicioPolizas;
		this.tipoPolizaAuto = tipoPolizaAuto;
		this.formaPagoAuto = formaPagoAuto;
		this.montoAuto = montoAuto;
		this.tipoPolizaVida = tipoPolizaVida;
		this.formaPagoVida = formaPagoVida;
		this.montoVida = montoVida;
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

	public Date getInicioPolizas() {
		return inicioPolizas;
	}

	public void setInicioPolizas(Date inicioPolizas) {
		this.inicioPolizas = inicioPolizas;
	}

	public Long getTipoPolizaAuto() {
		return tipoPolizaAuto;
	}

	public void setTipoPolizaAuto(Long tipoPolizaAuto) {
		this.tipoPolizaAuto = tipoPolizaAuto;
	}

	public Long getFormaPagoAuto() {
		return formaPagoAuto;
	}

	public void setFormaPagoAuto(Long formaPagoAuto) {
		this.formaPagoAuto = formaPagoAuto;
	}

	public Double getMontoAuto() {
		return montoAuto;
	}

	public void setMontoAuto(Double montoAuto) {
		this.montoAuto = montoAuto;
	}

	public Long getTipoPolizaVida() {
		return tipoPolizaVida;
	}

	public void setTipoPolizaVida(Long tipoPolizaVida) {
		this.tipoPolizaVida = tipoPolizaVida;
	}

	public Long getFormaPagoVida() {
		return formaPagoVida;
	}

	public void setFormaPagoVida(Long formaPagoVida) {
		this.formaPagoVida = formaPagoVida;
	}

	public Double getMontoVida() {
		return montoVida;
	}

	public void setMontoVida(Double montoVida) {
		this.montoVida = montoVida;
	}
	
}
