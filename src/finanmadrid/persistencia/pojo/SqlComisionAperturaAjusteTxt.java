package finanmadrid.persistencia.pojo;

import finanmadrid.constantes.ConstantesContable.TiposReferencia;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;

/**
 * 
 * @author amarroqu
 *
 */
public class SqlComisionAperturaAjusteTxt implements GuiableOperacion {
	
	private Long idOper;
	private Long idPeriodo;
	private Double provisionPeriodo;
	private Long idTxt;
	private String naturaleza;
	private Double iva;
	

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Double getProvisionPeriodo() {
		return provisionPeriodo;
	}

	public void setProvisionPeriodo(Double provisionPeriodo) {
		this.provisionPeriodo = provisionPeriodo;
	}

	public Long getIdTxt() {
		return idTxt;
	}

	public void setIdTxt(Long idTxt) {
		this.idTxt = idTxt;
	}

	public String getNaturaleza() {
		return naturaleza;
	}

	public void setNaturaleza(String naturaleza) {
		this.naturaleza = naturaleza;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	@Override
	public Long getReferencia() {
		return getIdTxt();
	}

	@Override
	public Long getNumeroRecibo() {
		return null;
	}

	@Override
	public Long getTipoReferencia() {
		return TiposReferencia.ASIENTO_TXT.getId();
	}

	@Override
	public Long getIdBanco() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getIdEstatusCartera() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getIdTipoCartera() {
		// TODO Auto-generated method stub
		return null;
	}
}
