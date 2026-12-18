package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;

/**
 * 
 * @author amarroqu
 *
 */
public class SqlComisionCedidaProvision implements Serializable, GuiableOperacion {
	
	private static final long serialVersionUID = -9026952080743994524L;
	
	private Long idOper;
	private Long idEstatusCartera;
	private Long idTipoCartera;
	private Long numeroRecibo;
	private Double provisionPeriodo;

	
	public Long getIdOper() {
		return idOper;
	}
	
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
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
	
	@Override
	public Long getReferencia() {
		return null;
	}
	
	@Override
	public Long getTipoReferencia() {
		return null;
	}
	
	@Override
	public Long getIdEstatusCartera() {
		return idEstatusCartera;
	}
	
	public void setIdEstatusCartera(Long idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}
	
	@Override
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}
	
	@Override
	public Long getIdBanco() {
		return null;
	}
	
	
}
