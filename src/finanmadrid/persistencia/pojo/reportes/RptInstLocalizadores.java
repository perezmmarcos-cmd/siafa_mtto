package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class RptInstLocalizadores implements Serializable {

	private String contrato; 			//CONTRATO.
	private String status; 				//STATUS.
	private Long   idProsOper;			//ID_PROS_OPER.
	private String titular;				//CLIENTE.
	private String fechaInstala;		//FEC_INSTALA	.
	private String horaInstala;			//HORA_INSTALA.
	private Long   idDatosPerNivel;		//Id_Datos_Per_Nivel.
	private String oficina;				//OFICINA.
	private Long   idNivel1;			//id_nivel_1.
	private String calleInstalacion;	//CALLE_INSTALACION..
	private String coloniaInstalacion;	//COLONIA_INSTALACION..
	private String cpInstalacion;		//CP_INSTALACION..
	private String ciudadInstalacion;	//CIUDAD_INSTALACION..
	private String estadoInstalacion;	//EDO_INSTALACION..
	private String agencia;				//NOMBRE_AGENCIA.
	private String contactoAgencia;		//CONTACTO_AGENCIA.
	private String contactoInstalacion;  //CONTACTO_INSTALA..
	private String email;				//MAIL
	private String telCelular;			//TEL_CELULAR.
	
	private String marca;				//MARCA.
	private String modelo;				//MODELO.
	private Integer anio;				//ANIO.
	private String serie;				//NUM_SERIE.
	private String motor;				//NUM_MOTOR .
	private String fechaFirma;			//FECHA_FIRMA.
	
	private Integer tipoDomicilio;		//TIPO_DOMICILIO.
	private String descTipoDomicilio;   //DESC_TIPO_DOMICILIO
	private Long idDomicilioAgencia;	//ID_DOMICILIO_AGENCIA.
	private Long idDomicilio;			//ID_DOMICILIO.
	private Long idDomicilioOtros;		//ID_DOMICILIO_OTROS
	private String contratoEspejo;

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public String getFechaInstala() {
		return fechaInstala;
	}

	public void setFechaInstala(String fechaInstala) {
		this.fechaInstala = fechaInstala;
	}

	public String getHoraInstala() {
		return horaInstala;
	}

	public void setHoraInstala(String horaInstala) {
		this.horaInstala = horaInstala;
	}

	public Long getIdDatosPerNivel() {
		return idDatosPerNivel;
	}

	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public Long getIdNivel1() {
		return idNivel1;
	}

	public void setIdNivel1(Long idNivel1) {
		this.idNivel1 = idNivel1;
	}

	public String getCalleInstalacion() {
		return calleInstalacion;
	}

	public void setCalleInstalacion(String calleInstalacion) {
		this.calleInstalacion = calleInstalacion;
	}

	public String getColoniaInstalacion() {
		return coloniaInstalacion;
	}

	public void setColoniaInstalacion(String coloniaInstalacion) {
		this.coloniaInstalacion = coloniaInstalacion;
	}

	public String getCpInstalacion() {
		return cpInstalacion;
	}

	public void setCpInstalacion(String cpInstalacion) {
		this.cpInstalacion = cpInstalacion;
	}

	public String getCiudadInstalacion() {
		return ciudadInstalacion;
	}

	public void setCiudadInstalacion(String ciudadInstalacion) {
		this.ciudadInstalacion = ciudadInstalacion;
	}

	public String getEstadoInstalacion() {
		return estadoInstalacion;
	}

	public void setEstadoInstalacion(String estadoInstalacion) {
		this.estadoInstalacion = estadoInstalacion;
	}

	public String getAgencia() {
		return agencia;
	}

	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}

	public String getContactoAgencia() {
		return contactoAgencia;
	}

	public void setContactoAgencia(String contactoAgencia) {
		this.contactoAgencia = contactoAgencia;
	}

	public String getContactoInstalacion() {
		return contactoInstalacion;
	}

	public void setContactoInstalacion(String contactoInstalacion) {
		this.contactoInstalacion = contactoInstalacion;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelCelular() {
		return telCelular;
	}

	public void setTelCelular(String telCelular) {
		this.telCelular = telCelular;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Integer getAnio() {
		return anio;
	}

	public void setAnio(Integer anio) {
		this.anio = anio;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public String getMotor() {
		return motor;
	}

	public void setMotor(String motor) {
		this.motor = motor;
	}

	public String getFechaFirma() {
		return fechaFirma;
	}

	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	public Integer getTipoDomicilio() {
		return tipoDomicilio;
	}

	public void setTipoDomicilio(Integer tipoDomicilio) {
		this.tipoDomicilio = tipoDomicilio;
	}

	public Long getIdDomicilioAgencia() {
		return idDomicilioAgencia;
	}

	public void setIdDomicilioAgencia(Long idDomicilioAgencia) {
		this.idDomicilioAgencia = idDomicilioAgencia;
	}

	public String getDescTipoDomicilio() {
		return descTipoDomicilio;
	}

	public void setDescTipoDomicilio(String descTipoDomicilio) {
		this.descTipoDomicilio = descTipoDomicilio;
	}

	public Long getIdDomicilio() {
		return idDomicilio;
	}

	public void setIdDomicilio(Long idDomicilio) {
		this.idDomicilio = idDomicilio;
	}

	public Long getIdDomicilioOtros() {
		return idDomicilioOtros;
	}

	public void setIdDomicilioOtros(Long idDomicilioOtros) {
		this.idDomicilioOtros = idDomicilioOtros;
	}

	public String getContratoEspejo() {
		return contratoEspejo;
	}

	public void setContratoEspejo(String contratoEspejo) {
		this.contratoEspejo = contratoEspejo;
	}
	
}