package finanmadrid.persistencia.pojo.amortizacion;

import java.util.Date;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlReciboProvision extends SqlRecibo {

	private static final long serialVersionUID = 4264823174772294732L;
	
	private Double provision;
	private Double provisionIva;
	private Double pendiente;
	private Double pendienteIva;
	private Double incrementoSeguroAuto;
	private Double incrementoSeguroVida;
	
	public SqlReciboProvision() {
		
	}

	public SqlReciboProvision(Long idOper, Long numeroRecibo) {
		super(idOper, numeroRecibo);
	}

	public SqlReciboProvision(Long idOper, Long numeroRecibo, Date fechaInicio, Date fechaFin, Double insoluto, Double capital, Double interes, Double iva, Double mensualidad, Double porivison) {
		super(idOper, numeroRecibo, fechaInicio, fechaFin, insoluto, capital, interes, iva, mensualidad);
		this.provision = porivison;
	}
	
	public SqlReciboProvision(Long idOper, Long numeroRecibo, Date fechaInicio, Date fechaFin, Double insoluto, Double capital, Double interes, Double iva, Double mensualidad, Double provision,
			Double pendiente) {
		super(idOper, numeroRecibo, fechaInicio, fechaFin, insoluto, capital, interes, iva, mensualidad);
		this.provision = provision;
		this.pendiente = pendiente;
	}
	
	public SqlReciboProvision(Long idOper, Long numeroRecibo, Date fechaInicio, Date fechaFin, Double insoluto, Double capital, Double interes, Double iva, Double mensualidad, Double provision,
			Double provisionIva, Double pendiente, Double pendienteIva) {
		super(idOper, numeroRecibo, fechaInicio, fechaFin, insoluto, capital, interes, iva, mensualidad);
		this.provision = provision;
		this.provisionIva = provisionIva;
		this.pendiente = pendiente;
		this.pendienteIva = pendienteIva;
	}
	
	public SqlReciboProvision(Long idOper, Long numeroRecibo, Date fechaInicio, Date fechaFin, Double insoluto, Double capital, Double extraordinario, Double interes, Double iva, Double mensualidad,
			Double provision, Double provisionIva, Double pendiente, Double pendienteIva) {
		super(idOper, numeroRecibo, fechaInicio, fechaFin, insoluto, capital, extraordinario, interes, iva, mensualidad);
		this.provision = provision;
		this.provisionIva = provisionIva;
		this.pendiente = pendiente;
		this.pendienteIva = pendienteIva;
	}

	public SqlReciboProvision(Double provision, Double provisionIva, Double pendiente, Double pendienteIva, Double incrementoSeguroAuto, Double incrementoSeguroVida) {
		super();
		this.provision = provision;
		this.provisionIva = provisionIva;
		this.pendiente = pendiente;
		this.pendienteIva = pendienteIva;
		this.incrementoSeguroAuto = incrementoSeguroAuto;
		this.incrementoSeguroVida = incrementoSeguroVida;
	}

	public Double getProvision() {
		return provision;
	}

	public void setProvision(Double provision) {
		this.provision = provision;
	}

	public Double getProvisionIva() {
		return provisionIva;
	}

	public void setProvisionIva(Double provisionIva) {
		this.provisionIva = provisionIva;
	}

	public Double getPendiente() {
		return pendiente;
	}

	public void setPendiente(Double pendiente) {
		this.pendiente = pendiente;
	}

	public Double getPendienteIva() {
		return pendienteIva;
	}

	public void setPendienteIva(Double pendienteIva) {
		this.pendienteIva = pendienteIva;
	}

	public Double getIncrementoSeguroAuto() {
		return incrementoSeguroAuto;
	}

	public void setIncrementoSeguroAuto(Double incrementoSeguroAuto) {
		this.incrementoSeguroAuto = incrementoSeguroAuto;
	}

	public Double getIncrementoSeguroVida() {
		return incrementoSeguroVida;
	}

	public void setIncrementoSeguroVida(Double incrementoSeguroVida) {
		this.incrementoSeguroVida = incrementoSeguroVida;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
}
