package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 
 * @author RDIAZ Ene/2014
 * @version 1.0  Clase pojo para mapear los parametros que se regresan
 * 				 en la consulta del Reporte de Cartera de Datos. 
 *
 */

@SuppressWarnings("serial")
public class SqlCarteraDatos implements Serializable {
	
	private Long idOper;
	private String tipoCartera;
	private String tipoPersona;
	private String propietario; 	// PROPIETARIO
	private String numContrato; 	// CONTRATO
	private Date fechaFirma;		// PERIODO CONTABLE
	private Date fechaActivacion;	// FECHA ACTIVIACION
	private Date fechaVencimiento;  // FECHA_VENCIMIENTO 
	private Date fechaVencimientoAct;  // FECHA_VENCIMIENTO_ACT

	private String rfc;				// RFC
	private String titular;			// NOMBRE CLIENTE
	private String estatusContrato;
	private String estatusCartera;
	
	private Integer plazo;			// PLAZO
	private Double tasaIVA;			// TASA IVA
	private Double tasaAnual;		// TASA DE INTERES ANUAL
	
	private BigDecimal comisionApertura;
	private BigDecimal ivaComAper;
	
	private BigDecimal capitalVigExig; 
	private BigDecimal capitalVigNoExig;
	private BigDecimal capitalVencExig;
	private BigDecimal capitalVencNoExig;
	
	private BigDecimal interesVigExig;
	private BigDecimal interesVigNoExig; 
	private BigDecimal interesVencExig;
	private BigDecimal interesVencNoExig;
	
	private BigDecimal ivaVigExig;
	private BigDecimal ivaVigNoExig;
	private BigDecimal ivaVencExig;
	private BigDecimal ivaVencNoExig;
	
	private BigDecimal cuentaOrden;
	private BigDecimal cuentaOrden2;
	private BigDecimal provisionEsp;
	private BigDecimal fondoProv;
	
	private Date fechaUltImp;
	private BigDecimal recibosImp;
	private BigDecimal saldoImp;
	
	
	public Long getIdOper() {
		return idOper;
	}
	
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	public String getTipoCartera() {
		return tipoCartera;
	}
	
	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	
	public String getTipoPersona() {
		return tipoPersona;
	}
	
	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	
	public String getPropietario() {
		return propietario;
	}
	
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	
	public String getNumContrato() {
		return numContrato;
	}
	
	public void setNumContrato(String numContrato) {
		this.numContrato = numContrato;
	}
	
	public Date getFechaFirma() {
		return fechaFirma;
	}
	
	public void setFechaFirma(Date fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	
	public Date getFechaActivacion() {
		return fechaActivacion;
	}
	
	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	
	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	
	public Date getFechaVencimientoAct() {
		return fechaVencimientoAct;
	}

	public void setFechaVencimientoAct(Date fechaVencimientoAct) {
		this.fechaVencimientoAct = fechaVencimientoAct;
	}
	
	public String getRfc() {
		return rfc;
	}
	
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	
	public String getTitular() {
		return titular;
	}
	
	public void setTitular(String titular) {
		this.titular = titular;
	}
	
	public String getEstatusContrato() {
		return estatusContrato;
	}
	
	public void setEstatusContrato(String estatusContrato) {
		this.estatusContrato = estatusContrato;
	}
	
	public String getEstatusCartera() {
		return estatusCartera;
	}
	
	public void setEstatusCartera(String estatusCartera) {
		this.estatusCartera = estatusCartera;
	}
	
	public Double getTasaIVA() {
		return tasaIVA;
	}
	
	public void setTasaIVA(Double tasaIVA) {
		this.tasaIVA = tasaIVA;
	}
	
	public Integer getPlazo() {
		return plazo;
	}
	
	public void setPlazo(Integer plazo) {
		this.plazo = plazo;
	}
	
	public Double getTasaAnual() {
		return tasaAnual;
	}
	
	public void setTasaAnual(Double tasaAnual) {
		this.tasaAnual = tasaAnual;
	}
	
	public BigDecimal getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(BigDecimal comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public BigDecimal getIvaComAper() {
		return ivaComAper;
	}

	public void setIvaComAper(BigDecimal ivaComAper) {
		this.ivaComAper = ivaComAper;
	}

	public BigDecimal getCapitalVigExig() {
		return capitalVigExig;
	}

	public void setCapitalVigExig(BigDecimal capitalVigExig) {
		this.capitalVigExig = capitalVigExig;
	}

	public BigDecimal getCapitalVigNoExig() {
		return capitalVigNoExig;
	}

	public void setCapitalVigNoExig(BigDecimal capitalVigNoExig) {
		this.capitalVigNoExig = capitalVigNoExig;
	}

	public BigDecimal getCapitalVencExig() {
		return capitalVencExig;
	}

	public void setCapitalVencExig(BigDecimal capitalVencExig) {
		this.capitalVencExig = capitalVencExig;
	}

	public BigDecimal getCapitalVencNoExig() {
		return capitalVencNoExig;
	}

	public void setCapitalVencNoExig(BigDecimal capitalVencNoExig) {
		this.capitalVencNoExig = capitalVencNoExig;
	}

	public BigDecimal getInteresVigExig() {
		return interesVigExig;
	}

	public void setInteresVigExig(BigDecimal interesVigExig) {
		this.interesVigExig = interesVigExig;
	}

	public BigDecimal getInteresVigNoExig() {
		return interesVigNoExig;
	}

	public void setInteresVigNoExig(BigDecimal interesVigNoExig) {
		this.interesVigNoExig = interesVigNoExig;
	}

	public BigDecimal getInteresVencExig() {
		return interesVencExig;
	}

	public void setInteresVencExig(BigDecimal interesVencExig) {
		this.interesVencExig = interesVencExig;
	}

	public BigDecimal getInteresVencNoExig() {
		return interesVencNoExig;
	}

	public void setInteresVencNoExig(BigDecimal interesVencNoExig) {
		this.interesVencNoExig = interesVencNoExig;
	}

	public BigDecimal getIvaVigExig() {
		return ivaVigExig;
	}

	public void setIvaVigExig(BigDecimal ivaVigExig) {
		this.ivaVigExig = ivaVigExig;
	}

	public BigDecimal getIvaVigNoExig() {
		return ivaVigNoExig;
	}

	public void setIvaVigNoExig(BigDecimal ivaVigNoExig) {
		this.ivaVigNoExig = ivaVigNoExig;
	}

	public BigDecimal getIvaVencExig() {
		return ivaVencExig;
	}

	public void setIvaVencExig(BigDecimal ivaVencExig) {
		this.ivaVencExig = ivaVencExig;
	}

	public BigDecimal getIvaVencNoExig() {
		return ivaVencNoExig;
	}

	public void setIvaVencNoExig(BigDecimal ivaVencNoExig) {
		this.ivaVencNoExig = ivaVencNoExig;
	}

	public BigDecimal getCuentaOrden() {
		return cuentaOrden;
	}

	public void setCuentaOrden(BigDecimal cuentaOrden) {
		this.cuentaOrden = cuentaOrden;
	}

	public BigDecimal getCuentaOrden2() {
		return cuentaOrden2;
	}

	public void setCuentaOrden2(BigDecimal cuentaOrden2) {
		this.cuentaOrden2 = cuentaOrden2;
	}

	public BigDecimal getProvisionEsp() {
		return provisionEsp;
	}

	public void setProvisionEsp(BigDecimal provisionEsp) {
		this.provisionEsp = provisionEsp;
	}

	public BigDecimal getFondoProv() {
		return fondoProv;
	}

	public void setFondoProv(BigDecimal fondoProv) {
		this.fondoProv = fondoProv;
	}

	public Date getFechaUltImp() {
		return fechaUltImp;
	}

	public void setFechaUltImp(Date fechaUltImp) {
		this.fechaUltImp = fechaUltImp;
	}

	public BigDecimal getRecibosImp() {
		return recibosImp;
	}

	public void setRecibosImp(BigDecimal recibosImp) {
		this.recibosImp = recibosImp;
	}

	public BigDecimal getSaldoImp() {
		return saldoImp;
	}

	public void setSaldoImp(BigDecimal saldoImp) {
		this.saldoImp = saldoImp;
	}
			
}
