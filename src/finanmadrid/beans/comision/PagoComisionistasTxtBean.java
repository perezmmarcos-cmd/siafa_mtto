package finanmadrid.beans.comision;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class PagoComisionistasTxtBean implements Serializable{

	private Long idPagoComision;
	private Long idOper;
	private Long idProsOper;
	private Long idComisionista;
	private String numeroContrato;
	private String cuenta;
	private Date fechaPago;
	private Double importePago;
	private String cveBanco;
	private String nombre;
	private String participanteStp;
	
	public PagoComisionistasTxtBean(Long idPagoComision, Long idOper, Long idProsOper, Long idComisionista, String numeroContrato, String cuenta, Date fechaPago, Double importePago, String cveBanco) {
		super();
		this.idPagoComision = idPagoComision;
		this.idOper = idOper;
		this.idProsOper = idProsOper;
		this.idComisionista = idComisionista;
		this.numeroContrato = numeroContrato;
		this.cuenta = cuenta;
		this.fechaPago = fechaPago;
		this.importePago = importePago;
		this.cveBanco = cveBanco;
	}
	
	//Nuevo constructor
	public PagoComisionistasTxtBean(Long idComisionista, String cuenta, Double importePago, String cveBanco) {
		super();
		this.idComisionista = idComisionista;
		this.cuenta = cuenta;
		this.importePago = importePago;
		this.cveBanco = cveBanco;
	}
	
	public PagoComisionistasTxtBean(Long idOper, Long idComisionista, String cuenta, Date fechaPago, Double importePago) {
		super();
		this.idOper = idOper;
		this.idComisionista = idComisionista;
		this.cuenta = cuenta;
		this.fechaPago = fechaPago;
		this.importePago = importePago;
	}
	
	public PagoComisionistasTxtBean() {
		// TODO Auto-generated constructor stub
		super();
	}

	public Long getIdPagoComision() {
		return idPagoComision;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public String getCuenta() {
		return cuenta;
	}
	public Date getFechaPago() {
		return fechaPago;
	}
	public String getCveBanco() {
		return cveBanco;
	}
	public Double getImportePago() {
		return importePago;
	}
	public Long getIdOper() {
		return idOper;
	}
	public Long getIdComisionista() {
		return idComisionista;
	}

	public void setIdPagoComision(Long idPagoComision) {
		this.idPagoComision = idPagoComision;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public void setIdComisionista(Long idComisionista) {
		this.idComisionista = idComisionista;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}

	public void setImportePago(Double importePago) {
		this.importePago = importePago;
	}

	public void setCveBanco(String cveBanco) {
		this.cveBanco = cveBanco;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getParticipanteStp() {
		return participanteStp;
	}

	public void setParticipanteStp(String participanteStp) {
		this.participanteStp = participanteStp;
	}



	
}
