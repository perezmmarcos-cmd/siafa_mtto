package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;


/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class SqlCuentasContabilidad implements Serializable, GuiableOperacion {

	private Long idOper;
	private String numeroContrato;
	private String estatus; // Estatus de la operación
	private Date fechaRia; //Feche del recibo impagado mas antiguo
	private Integer mesesDif; // Meses de diferencia entre el recibo impagado mas antiguo y el actual

	private BigDecimal capVigEx; //Capital Vigente Exigible
	private BigDecimal capVigNoEx; //Capital Vigente NO Exigible
	private BigDecimal capVenEx; //Capital Vencido Exigible
	private BigDecimal capVenNoEx; //Capital Vencido NO Exigible

	private BigDecimal intVigEx; //Interes Vigente Exigible
	private BigDecimal intVigNoEx; //Interes Vigente NO Exigible
	private BigDecimal intVenEx; //Interes Vencido Exigible
	private BigDecimal intVenNoEx; //Interes Vencido NO Exigible

	private BigDecimal ivaVigEx; //IVA Vigente Exigible
	private BigDecimal ivaVigNoEx; //IVA Vigente NO Exigible
	private BigDecimal ivaVenEx; //IVA Vencido Exigible
	
	private BigDecimal balancePerdida; //Capital Perdida
	private BigDecimal balanceGanancia; //Interes Perdida
	
	private BigDecimal capitalPerdida; //Capital Perdida
	private BigDecimal interesPerdida; //Interes Perdida
	private BigDecimal ivaPerdida; //Iva Perdida
	
	private BigDecimal provEsp; //Provision Especifica
	private BigDecimal fondProvEsp; //Fondo Provision Especifica
	
	private BigDecimal cerditoIncobrable1; //IVA Vigente NO Exigible
	private BigDecimal creditoIncobrable2; //IVA Vencido Exigible
	
	

	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public Date getFechaRia() {
		return fechaRia;
	}
	public void setFechaRia(Date fechaRia) {
		this.fechaRia = fechaRia;
	}
	public Integer getMesesDif() {
		return mesesDif;
	}
	public void setMesesDif(Integer mesesDif) {
		this.mesesDif = mesesDif;
	}
	public BigDecimal getCapVigEx() {
		return capVigEx;
	}
	public void setCapVigEx(BigDecimal capVigEx) {
		this.capVigEx = capVigEx;
	}
	public BigDecimal getCapVigNoEx() {
		return capVigNoEx;
	}
	public void setCapVigNoEx(BigDecimal capVigNoEx) {
		this.capVigNoEx = capVigNoEx;
	}
	public BigDecimal getCapVenEx() {
		return capVenEx;
	}
	public void setCapVenEx(BigDecimal capVenEx) {
		this.capVenEx = capVenEx;
	}
	public BigDecimal getCapVenNoEx() {
		return capVenNoEx;
	}
	public void setCapVenNoEx(BigDecimal capVenNoEx) {
		this.capVenNoEx = capVenNoEx;
	}
	public BigDecimal getIntVigEx() {
		return intVigEx;
	}
	public void setIntVigEx(BigDecimal intVigEx) {
		this.intVigEx = intVigEx;
	}
	public BigDecimal getIntVigNoEx() {
		return intVigNoEx;
	}
	public void setIntVigNoEx(BigDecimal intVigNoEx) {
		this.intVigNoEx = intVigNoEx;
	}
	public BigDecimal getIntVenEx() {
		return intVenEx;
	}
	public void setIntVenEx(BigDecimal intVenEx) {
		this.intVenEx = intVenEx;
	}
	public BigDecimal getIntVenNoEx() {
		return intVenNoEx;
	}
	public void setIntVenNoEx(BigDecimal intVenNoEx) {
		this.intVenNoEx = intVenNoEx;
	}
	public BigDecimal getIvaVigEx() {
		return ivaVigEx;
	}
	public void setIvaVigEx(BigDecimal ivaVigEx) {
		this.ivaVigEx = ivaVigEx;
	}
	public BigDecimal getIvaVigNoEx() {
		return ivaVigNoEx;
	}
	public void setIvaVigNoEx(BigDecimal ivaVigNoEx) {
		this.ivaVigNoEx = ivaVigNoEx;
	}
	public BigDecimal getIvaVenEx() {
		return ivaVenEx;
	}
	public void setIvaVenEx(BigDecimal ivaVenEx) {
		this.ivaVenEx = ivaVenEx;
	}
	public BigDecimal getCapitalPerdida() {
		return capitalPerdida;
	}
	public void setCapitalPerdida(BigDecimal capitalPerdida) {
		this.capitalPerdida = capitalPerdida;
	}
	public BigDecimal getInteresPerdida() {
		return interesPerdida;
	}
	public void setInteresPerdida(BigDecimal interesPerdida) {
		this.interesPerdida = interesPerdida;
	}
	public BigDecimal getIvaPerdida() {
		return ivaPerdida;
	}
	public void setIvaPerdida(BigDecimal ivaPerdida) {
		this.ivaPerdida = ivaPerdida;
	}
	public BigDecimal getProvEsp() {
		return provEsp;
	}
	public void setProvEsp(BigDecimal provEsp) {
		this.provEsp = provEsp;
	}
	public BigDecimal getFondProvEsp() {
		return fondProvEsp;
	}
	public void setFondProvEsp(BigDecimal fondProvEsp) {
		this.fondProvEsp = fondProvEsp;
	}
	public BigDecimal getCerditoIncobrable1() {
		return cerditoIncobrable1;
	}
	public void setCerditoIncobrable1(BigDecimal cerditoIncobrable1) {
		this.cerditoIncobrable1 = cerditoIncobrable1;
	}
	public BigDecimal getCreditoIncobrable2() {
		return creditoIncobrable2;
	}
	public void setCreditoIncobrable2(BigDecimal creditoIncobrable2) {
		this.creditoIncobrable2 = creditoIncobrable2;
	}
	public BigDecimal getBalancePerdida() {
		return balancePerdida;
	}
	public void setBalancePerdida(BigDecimal balancePerdida) {
		this.balancePerdida = balancePerdida;
	}
	public BigDecimal getBalanceGanancia() {
		return balanceGanancia;
	}
	public void setBalanceGanancia(BigDecimal balanceGanancia) {
		this.balanceGanancia = balanceGanancia;
	}
	public Long getReferencia() {
		return null;
	}
	public Long getNumeroRecibo() {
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
