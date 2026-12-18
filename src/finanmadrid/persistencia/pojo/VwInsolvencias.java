package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;


/**
 * VwInsolvencias entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwInsolvencias implements Serializable, GuiableOperacion {
	
	private Long idOper;
	private Operaciones operaciones;
	
	private Date ultimoPago;
	private Long codigoInsolvencia;
	private Long mesesVencimiento;
	private Double porcentaje;
	private Double insoluto;
	private Double saldoInsolvencia;
	private Double capitalExigible;
	private Double capitalNoExigible;
	private Double interes;
	private Double iva;
	private String descripcionInsolv;
	private String tipoPersona;
	private String status;
	private Long impagados;
	private String propietario;
	private String nombrePersona;
	private Date fechaActivacion;

	public VwInsolvencias(Long idOper, Operaciones operaciones,
			Date ultimoPago, Long codigoInsolvencia, Long mesesVencimiento,
			Double porcentaje, Double insoluto, 
			Double saldoInsolvencia, Double capitalExigible,
			Double capitalNoExigible, Double interes, Double iva,
			String descripcionInsolv, String tipoPersona, String status,
			Long impagados, String propietario, String nombrePersona) {
		super();
		this.idOper = idOper;
		this.operaciones = operaciones;
		this.ultimoPago = ultimoPago;
		this.codigoInsolvencia = codigoInsolvencia;
		this.mesesVencimiento = mesesVencimiento;
		this.porcentaje = porcentaje;
		this.insoluto = insoluto;
		this.saldoInsolvencia = saldoInsolvencia;
		this.capitalExigible = capitalExigible;
		this.capitalNoExigible = capitalNoExigible;
		this.interes = interes;
		this.iva = iva;
		this.descripcionInsolv = descripcionInsolv;
		//this.tipoPersona = tipoPersona;
		this.status = status;
		this.impagados = impagados;
		this.propietario = propietario;
		this.nombrePersona = nombrePersona;
	}

	// Constructors

	/** default constructor */
	public VwInsolvencias() {
	}

	/** minimal constructor */
	public VwInsolvencias(Long idOper) {
		this.idOper = idOper;
	}

	// Property accessors

	public Long getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Date getUltimoPago() {
		return this.ultimoPago;
	}

	public void setUltimoPago(Date ultimoPago) {
		this.ultimoPago = ultimoPago;
	}
	
	public Double getInsolvencia()
	{
		return porcentaje * insoluto; 
	}
	public VwInsolvencias(Long idOper, Operaciones operaciones,
			Date ultimoPago, Long codigoInsolvencia, Long mesesVencimiento,
			Double porcentaje, Double insoluto, Double monto,
			Double saldoInsolvencia, Double capitalExigible,
			Double capitalNoExigible, Double interes, Double iva,
			String descripcionInsolv, String tipoPersona, String status, String propietario, String nombrePersona) {
		super();
		this.idOper = idOper;
		this.operaciones = operaciones;
		this.ultimoPago = ultimoPago;
		this.codigoInsolvencia = codigoInsolvencia;
		this.mesesVencimiento = mesesVencimiento;
		this.porcentaje = porcentaje;
		this.insoluto = insoluto;
		this.saldoInsolvencia = saldoInsolvencia;
		this.capitalExigible = capitalExigible;
		this.capitalNoExigible = capitalNoExigible;
		this.interes = interes;
		this.iva = iva;
		this.descripcionInsolv = descripcionInsolv;
		this.tipoPersona = tipoPersona;
		this.status = status;
		this.propietario = propietario;
		this.nombrePersona = nombrePersona;
	}

	public Double getInsoluto() {
		return this.insoluto;
	}

	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}

	public Long getCodigoInsolvencia() {
		return this.codigoInsolvencia;
	}

	public void setCodigoInsolvencia(Long codigoInsolvencia) {
		this.codigoInsolvencia = codigoInsolvencia;
	}

	public String getDescripcionInsolv() {
		return this.descripcionInsolv;
	}

	public void setDescripcionInsolv(String descripcionInsolv) {
		this.descripcionInsolv = descripcionInsolv;
	}

	public Double getSaldoInsolvencia() {
		return this.saldoInsolvencia;
	}

	public void setSaldoInsolvencia(Double saldoInsolvencia) {
		this.saldoInsolvencia = saldoInsolvencia;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public Long getMesesVencimiento() {
		return mesesVencimiento;
	}

	public void setMesesVencimiento(Long mesesVencimiento) {
		this.mesesVencimiento = mesesVencimiento;
	}

	public Double getCapitalExigible() {
		return capitalExigible;
	}

	public void setCapitalExigible(Double capitalExigible) {
		this.capitalExigible = capitalExigible;
	}

	public Double getCapitalNoExigible() {
		return capitalNoExigible;
	}

	public void setCapitalNoExigible(Double capitalNoExigible) {
		this.capitalNoExigible = capitalNoExigible;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((capitalExigible == null) ? 0 : capitalExigible.hashCode());
		result = prime
				* result
				+ ((capitalNoExigible == null) ? 0 : capitalNoExigible
						.hashCode());
		result = prime
				* result
				+ ((codigoInsolvencia == null) ? 0 : codigoInsolvencia
						.hashCode());
		result = prime
				* result
				+ ((descripcionInsolv == null) ? 0 : descripcionInsolv
						.hashCode());
		result = prime * result + ((idOper == null) ? 0 : idOper.hashCode());
		result = prime * result
				+ ((insoluto == null) ? 0 : insoluto.hashCode());
		result = prime * result + ((interes == null) ? 0 : interes.hashCode());
		result = prime * result + ((iva == null) ? 0 : iva.hashCode());
		result = prime
				* result
				+ ((mesesVencimiento == null) ? 0 : mesesVencimiento.hashCode());
		result = prime * result
				+ ((operaciones == null) ? 0 : operaciones.hashCode());
		result = prime * result
				+ ((porcentaje == null) ? 0 : porcentaje.hashCode());
		result = prime
				* result
				+ ((saldoInsolvencia == null) ? 0 : saldoInsolvencia.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime * result
				+ ((ultimoPago == null) ? 0 : ultimoPago.hashCode());
		return result;
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		VwInsolvencias other = (VwInsolvencias) obj;
		if (capitalExigible == null) {
			if (other.capitalExigible != null)
				return false;
		} else if (!capitalExigible.equals(other.capitalExigible))
			return false;
		if (capitalNoExigible == null) {
			if (other.capitalNoExigible != null)
				return false;
		} else if (!capitalNoExigible.equals(other.capitalNoExigible))
			return false;
		if (codigoInsolvencia == null) {
			if (other.codigoInsolvencia != null)
				return false;
		} else if (!codigoInsolvencia.equals(other.codigoInsolvencia))
			return false;
		if (descripcionInsolv == null) {
			if (other.descripcionInsolv != null)
				return false;
		} else if (!descripcionInsolv.equals(other.descripcionInsolv))
			return false;
		if (idOper == null) {
			if (other.idOper != null)
				return false;
		} else if (!idOper.equals(other.idOper))
			return false;
		if (insoluto == null) {
			if (other.insoluto != null)
				return false;
		} else if (!insoluto.equals(other.insoluto))
			return false;
		if (interes == null) {
			if (other.interes != null)
				return false;
		} else if (!interes.equals(other.interes))
			return false;
		if (iva == null) {
			if (other.iva != null)
				return false;
		} else if (!iva.equals(other.iva))
			return false;
		if (mesesVencimiento == null) {
			if (other.mesesVencimiento != null)
				return false;
		} else if (!mesesVencimiento.equals(other.mesesVencimiento))
			return false;
		if (operaciones == null) {
			if (other.operaciones != null)
				return false;
		} else if (!operaciones.equals(other.operaciones))
			return false;
		if (porcentaje == null) {
			if (other.porcentaje != null)
				return false;
		} else if (!porcentaje.equals(other.porcentaje))
			return false;
		if (saldoInsolvencia == null) {
			if (other.saldoInsolvencia != null)
				return false;
		} else if (!saldoInsolvencia.equals(other.saldoInsolvencia))
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		if (ultimoPago == null) {
			if (other.ultimoPago != null)
				return false;
		} else if (!ultimoPago.equals(other.ultimoPago))
			return false;
		return true;
	}

	public Double getPorcentaje() {
		return porcentaje;
	}

	public void setPorcentaje(Double porcentaje) {
		this.porcentaje = porcentaje;
	}

	public Long getImpagados() {
		return impagados;
	}

	public void setImpagados(Long impagados) {
		this.impagados = impagados;
	}

	@Override
	public Long getReferencia() {
		return null;
	}

	@Override
	public Long getNumeroRecibo() {
		return null;
	}

	@Override
	public Long getTipoReferencia() {
		return null;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public String getNombrePersona() {
		return nombrePersona;
	}

	public void setNombrePersona(String nombrePersona) {
		this.nombrePersona = nombrePersona;
	}

	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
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