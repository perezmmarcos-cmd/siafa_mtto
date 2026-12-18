package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;

public class SqlAltaCredito implements Serializable, GuiableOperacion {
	
	private static final long serialVersionUID = 5011655437500257172L;
	
	private Long idProsOper;	
	private Double auto;
	private Double seguroVida;
	private Double seguroAuto;
	private Double comisionApertura;
	private Double localizador;
	private Double garantiaExtendida;
	private Double accesorios;
	private Double seguroEspecial;
	
	private Long idOper;
	private Double comisionCedida;
//	private Double comisionAperturaSinIva;
//	private Double ivaComisionApertura;
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Double getAuto() {
		return auto;
	}
	public void setAuto(Double auto) {
		this.auto = auto;
	}
	public Double getSeguroVida() {
		return seguroVida;
	}
	public void setSeguroVida(Double seguroVida) {
		this.seguroVida = seguroVida;
	}
	public Double getSeguroAuto() {
		return seguroAuto;
	}
	public void setSeguroAuto(Double seguroAuto) {
		this.seguroAuto = seguroAuto;
	}
	public Double getComisionApertura() {
		return comisionApertura;
	}
	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}
	public Double getLocalizador() {
		return localizador;
	}
	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}
	public Double getGarantiaExtendida() {
		return garantiaExtendida;
	}
	public void setGarantiaExtendida(Double garantiaExtendida) {
		this.garantiaExtendida = garantiaExtendida;
	}
	public Double getAccesorios() {
		return accesorios;
	}
	public void setAccesorios(Double accesorios) {
		this.accesorios = accesorios;
	}
	public Double getSeguroEspecial() {
		return seguroEspecial;
	}
	public void setSeguroEspecial(Double seguroEspecial) {
		this.seguroEspecial = seguroEspecial;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Double getComisionCedida() {
		return comisionCedida;
	}
	public void setComisionCedida(Double comisionCedida) {
		this.comisionCedida = comisionCedida;
	}
	//TODO: Validar factor IVA
	public Double getComisionAperturaSinIva() {
		return comisionApertura / 1.16;
	}
	//TODO: Validar factor IVA
	public Double getIvaComisionApertura() {
		return (comisionApertura / 1.16) * 0.16;
	}
	@Override
	public Long getNumeroRecibo() {
		return null;
	}
	@Override
	public Long getReferencia() {
		return idProsOper;
	}
	@Override
	public Long getTipoReferencia() {		
		return Parametros.RACTIVATE;
	}
	@Override
	public Long getIdBanco() {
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
