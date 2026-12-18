package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ	22/Dic/2015
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteAccionistas implements Serializable {

	private Long idProsOper;
	private String propietario;   
	private String numeroContrato;
	private String estatusCredito;
	private String fechaFirma;
	private String razonSocial;
	private String rfcCliente;
	private String nombre;
	private String rfcAccionista;
	private String participacion;
	private String actividadEmpresarial;
	private String paisOrigen;
	
	public SqlReporteAccionistas(){
		super();
	}
	
	public SqlReporteAccionistas(Long idProsOper){
		super();
		this.idProsOper = idProsOper;
	}

	public SqlReporteAccionistas(Long idProsOper, String propietario,
			String numeroContrato, String estatusCredito, String fechaFirma, String razonSocial, 
			String rfcCliente, String nombre, String rfcAccionista, String participacion,
			String actividadEmpresarial, String paisOrigen) {
		super();
		this.idProsOper = idProsOper;
		this.propietario = propietario;
		this.numeroContrato = numeroContrato;
		this.estatusCredito = estatusCredito;
		this.fechaFirma = fechaFirma;
		this.razonSocial = razonSocial;
		this.rfcCliente = rfcCliente;
		this.nombre = nombre;
		this.rfcAccionista = rfcAccionista;
		this.participacion = participacion;
		this.actividadEmpresarial = actividadEmpresarial;
		this.paisOrigen = paisOrigen;

	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getEstatusCredito() {
		return estatusCredito;
	}

	public void setEstatusCredito(String estatusCredito) {
		this.estatusCredito = estatusCredito;
	}

	public String getFechaFirma() {
		return fechaFirma;
	}

	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}

	public String getRfcCliente() {
		return rfcCliente;
	}

	public void setRfcCliente(String rfcCliente) {
		this.rfcCliente = rfcCliente;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRfcAccionista() {
		return rfcAccionista;
	}

	public void setRfcAccionista(String rfcAccionista) {
		this.rfcAccionista = rfcAccionista;
	}

	public String getParticipacion() {
		return participacion;
	}

	public void setParticipacion(String participacion) {
		this.participacion = participacion;
	}

	public String getActividadEmpresarial() {
		return actividadEmpresarial;
	}

	public void setActividadEmpresarial(String actividadEmpresarial) {
		this.actividadEmpresarial = actividadEmpresarial;
	}

	public String getPaisOrigen() {
		return paisOrigen;
	}

	public void setPaisOrigen(String paisOrigen) {
		this.paisOrigen = paisOrigen;
	}

}

