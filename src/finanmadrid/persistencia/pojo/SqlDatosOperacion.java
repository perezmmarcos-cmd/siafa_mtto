package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import org.fmm.archivos.batch.ObjetoLoteable;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlDatosOperacion implements Serializable, ObjetoLoteable {

	private static final long serialVersionUID = -6642245210326710757L;
	
	private Long   idOper;
	
	private Long   plazo;
	private Double mensualidad;
	private Double tasaIva;
	private Double tasaInteres;

	private Double principal;
	private Double seguroVida;
	private Double seguroAuto;
	private Double comisionApertura;
	private Double ivaComisionApertura;
	private Double comisionInteresIva;
	
	public SqlDatosOperacion() {
		super();
	}
	
	public SqlDatosOperacion(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	public SqlDatosOperacion(Long idOper, Double principal, Double seguroAuto, Double seguroVida, Double comisionApertura, Double ivaComisionApertura) {
		super();
		this.idOper = idOper;
		this.principal = principal;
		this.seguroVida = seguroVida;
		this.seguroAuto = seguroAuto;
		this.comisionApertura = comisionApertura;
		this.ivaComisionApertura = ivaComisionApertura;
	}

	public SqlDatosOperacion(Long idOper, Long plazo, Double mensualidad, Double tasaIva, Double tasaInteres, Double principal, Double seguroAuto, Double seguroVida, Double comisionApertura,
			Double ivaComisionApertura) {
		super();
		this.idOper = idOper;
		this.plazo = plazo;
		this.mensualidad = mensualidad;
		this.tasaIva = tasaIva;
		this.tasaInteres = tasaInteres;
		this.principal = principal;
		this.seguroVida = seguroVida;
		this.seguroAuto = seguroAuto;
		this.comisionApertura = comisionApertura;
		this.ivaComisionApertura = ivaComisionApertura;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public Double getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}

	public Double getTasaIva() {
		return tasaIva;
	}

	public void setTasaIva(Double tasaIva) {
		this.tasaIva = tasaIva;
	}

	public Double getTasaInteres() {
		return tasaInteres;
	}

	public void setTasaInteres(Double tasaInteres) {
		this.tasaInteres = tasaInteres;
	}

	public Double getPrincipal() {
		return principal;
	}

	public void setPrincipal(Double principal) {
		this.principal = principal;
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

	public Double getIvaComisionApertura() {
		return ivaComisionApertura;
	}

	public void setIvaComisionApertura(Double ivaComisionApertura) {
		this.ivaComisionApertura = ivaComisionApertura;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String identificador() {		
		return this.idOper.toString();
	}

	public Double getComisionInteresIva() {
		return comisionInteresIva;
	}

	public void setComisionInteresIva(Double comisionInteresIva) {
		this.comisionInteresIva = comisionInteresIva;
	}
	
}
