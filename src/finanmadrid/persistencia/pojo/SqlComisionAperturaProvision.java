package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;

/**
 * 
 * @author amarroqu
 *
 */
public class SqlComisionAperturaProvision implements Serializable, GuiableOperacion {
	
	private static final long serialVersionUID = 883026606373357749L;
	
	private Long idOper;
	private Long idEstatusCartera;
	private Long idTipoCartera;
	private Long numeroRecibo;
	private Double provisionPeriodo;
	private Double iva;

	
	public SqlComisionAperturaProvision() {
		super();
	}

	public SqlComisionAperturaProvision(Long idOper, Long idEstatusCartera, Long idTipoCartera, Long numeroRecibo, Double provisionPeriodo, Double iva) {
		super();
		this.idOper = idOper;
		this.idEstatusCartera = idEstatusCartera;
		this.idTipoCartera = idTipoCartera;
		this.numeroRecibo = numeroRecibo;
		this.provisionPeriodo = provisionPeriodo;
		this.iva = iva;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	public Long getIdEstatusCartera() {
		return idEstatusCartera;
	}

	public void setIdEstatusCartera(Long idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}

	public Long getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Double getProvisionPeriodo() {
		return provisionPeriodo;
	}

	public void setProvisionPeriodo(Double provisionPeriodo) {
		this.provisionPeriodo = provisionPeriodo;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	@Override
	public Long getReferencia() {
		return null;
	}

	@Override
	public Long getTipoReferencia() {
		return null;
	}

	@Override
	public Long getIdBanco() {
		// TODO Auto-generated method stub
		return null;
	}

	
}
