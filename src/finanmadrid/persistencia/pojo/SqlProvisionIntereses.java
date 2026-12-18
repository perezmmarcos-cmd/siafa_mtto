package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlProvisionIntereses implements Serializable, GuiableOperacion {
	
	private static final long serialVersionUID = 7655533411250121471L;
	
	private AmortizacionesId id;
	private Double interes;
	private Double iva;
	private Double capitalNoExigible;
	private Double capitalExigible;
	
	public SqlProvisionIntereses() {
		super();
	}
	
	public SqlProvisionIntereses(Long idOper, Long numeroRecibo, Double interes, Double iva) {
		super();
		this.id = new AmortizacionesId(numeroRecibo, idOper);
		this.interes = interes;
		this.iva = iva;
	}
	public SqlProvisionIntereses(AmortizacionesId id, Double interes, Double iva, Double capitalNoExigible, Double capitalExigible) {
		super();
		this.id = id;
		this.interes = interes;
		this.iva = iva;
		this.capitalNoExigible = capitalNoExigible;
		this.capitalExigible = capitalExigible;
	}
	
	
	
	
	public SqlProvisionIntereses(AmortizacionesId id, Double interes,
			Double iva, Double capitalNoExigible, Double capitalExigible,
			Double comisionInteres, Double comisionIva) {
		super();
		this.id = id;
		this.interes = interes;
		this.iva = iva;
		this.capitalNoExigible = capitalNoExigible;
		this.capitalExigible = capitalExigible;
	}

	public Double getInteres() {
		return interes;
	}
	public void setInteres(Double interes) {
		this.interes = interes;
	}
	public Double getIva() {
		return iva;
	}
	public void setIva(Double iva) {
		this.iva = iva;
	}
	public Double getCapitalNoExigible() {
		return capitalNoExigible;
	}
	public void setCapitalNoExigible(Double capitalNoExigible) {
		this.capitalNoExigible = capitalNoExigible;
	}
	public Double getCapitalExigible() {
		return capitalExigible;
	}
	public void setCapitalExigible(Double capitalExigible) {
		this.capitalExigible = capitalExigible;
	}
	public AmortizacionesId getId() {
		return id;
	}
	public void setId(AmortizacionesId id) {
		this.id = id;
	}
	
	@Override
	public Long getReferencia() {
		return null;
	}
	@Override
	public Long getNumeroRecibo() {
		return getId().getNumeroRecibo();
	}
	@Override
	public Long getIdOper() {
		return getId().getOperaciones().getIdOper();
	}
	@Override
	public Long getTipoReferencia() {
		return null;
	}
	@Override
	public Long getIdBanco() {
		return null;
	}
	@Override
	public Long getIdEstatusCartera() {
		return null;
	}
	@Override
	public Long getIdTipoCartera() {
		return null;
	}

}
