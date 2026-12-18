package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class SqlDatosOperacionCAT implements Serializable {

	private static final long serialVersionUID = -613131806021163363L;
	
	private Long idOper;
	private Double montoFinanciado;
	private Double comisionApertura;
	private Double tasaBaseInteres;
	private Date primerVencimiento;
	private String mensualidades;
	
	public SqlDatosOperacionCAT() {
		super();
	}

	public SqlDatosOperacionCAT(Long idOper, Double montoFinanciado, Double comisionApertura, Double tasaBaseInteres, Date primerVencimiento, String mensualidades) {
		super();
		this.idOper = idOper;
		this.montoFinanciado = montoFinanciado;
		this.comisionApertura = comisionApertura;
		this.tasaBaseInteres = tasaBaseInteres;
		this.primerVencimiento = primerVencimiento;
		this.mensualidades = mensualidades;
	}


	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Double getMontoFinanciado() {
		return montoFinanciado;
	}

	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}

	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Double getTasaBaseInteres() {
		return tasaBaseInteres;
	}

	public void setTasaBaseInteres(Double tasaBaseInteres) {
		this.tasaBaseInteres = tasaBaseInteres;
	}

	public String getMensualidades() {
		return mensualidades;
	}

	public Date getPrimerVencimiento() {
		return primerVencimiento;
	}

	public void setPrimerVencimiento(Date primerVencimiento) {
		this.primerVencimiento = primerVencimiento;
	}

	public void setMensualidades(String mensualidades) {
		this.mensualidades = mensualidades;
	}
	
}
