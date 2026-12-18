package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlReestructuras implements Serializable{

	private static final long serialVersionUID = 1L;

	private Long   identificador;
	
	private String contratoViejo;
	private Long   plazoViejo;
	private Double financiadoViejo;
	private Date   fechaFirmaViejo;
	private Date   fechaActivacionViejo;
	private Date   fechaVigenciaViejo;
	private String reestructuraViejo;
	
	private String contratoNuevo;
	private Long   plazoNuevo;
	private Double financiadoNuevo;
	private Date   fechaFirmaNuevo;
	private Date   fechaActivacionNuevo;
	private Date   fechaVigenciaNuevo;
	private String reestructuraNuevo;
	
	private Double mensualidadVieja;
	private Double mensualidadNueva;
	private Long solicitudNueva;
	private String nombreCliente;
	private String propietario;
	private Double deudaCovidInteres;
	private Double deudaCovidIva;
	private String nivelada;
	
	public SqlReestructuras() {

	}
	
  

	public SqlReestructuras(Long identificador, String contratoViejo, Long plazoViejo, Double financiadoViejo,
			Date fechaFirmaViejo, Date fechaActivacionViejo, Date fechaVigenciaViejo, String reestructuraViejo,
			String contratoNuevo, Long plazoNuevo, Double financiadoNuevo, Date fechaFirmaNuevo,
			Date fechaActivacionNuevo, Date fechaVigenciaNuevo, String reestructuraNuevo, Double mensualidadVieja,
			Double mensualidadNueva, Long solicitudNueva, String nombreCliente, String propietario,
			Double deudaCovidInteres, Double deudaCovidIva, String nivelada) {
		super();
		this.identificador = identificador;
		this.contratoViejo = contratoViejo;
		this.plazoViejo = plazoViejo;
		this.financiadoViejo = financiadoViejo;
		this.fechaFirmaViejo = fechaFirmaViejo;
		this.fechaActivacionViejo = fechaActivacionViejo;
		this.fechaVigenciaViejo = fechaVigenciaViejo;
		this.reestructuraViejo = reestructuraViejo;
		this.contratoNuevo = contratoNuevo;
		this.plazoNuevo = plazoNuevo;
		this.financiadoNuevo = financiadoNuevo;
		this.fechaFirmaNuevo = fechaFirmaNuevo;
		this.fechaActivacionNuevo = fechaActivacionNuevo;
		this.fechaVigenciaNuevo = fechaVigenciaNuevo;
		this.reestructuraNuevo = reestructuraNuevo;
		this.mensualidadVieja = mensualidadVieja;
		this.mensualidadNueva = mensualidadNueva;
		this.solicitudNueva = solicitudNueva;
		this.nombreCliente = nombreCliente;
		this.propietario = propietario;
		this.deudaCovidInteres = deudaCovidInteres;
		this.deudaCovidIva = deudaCovidIva;
		this.nivelada = nivelada;
	}



	public Long getIdentificador() {
		return identificador;
	}



	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}



	public String getContratoViejo() {
		return contratoViejo;
	}



	public void setContratoViejo(String contratoViejo) {
		this.contratoViejo = contratoViejo;
	}



	public Long getPlazoViejo() {
		return plazoViejo;
	}



	public void setPlazoViejo(Long plazoViejo) {
		this.plazoViejo = plazoViejo;
	}



	public Double getFinanciadoViejo() {
		return financiadoViejo;
	}



	public void setFinanciadoViejo(Double financiadoViejo) {
		this.financiadoViejo = financiadoViejo;
	}



	public Date getFechaFirmaViejo() {
		return fechaFirmaViejo;
	}



	public void setFechaFirmaViejo(Date fechaFirmaViejo) {
		this.fechaFirmaViejo = fechaFirmaViejo;
	}



	public Date getFechaActivacionViejo() {
		return fechaActivacionViejo;
	}



	public void setFechaActivacionViejo(Date fechaActivacionViejo) {
		this.fechaActivacionViejo = fechaActivacionViejo;
	}



	public Date getFechaVigenciaViejo() {
		return fechaVigenciaViejo;
	}



	public void setFechaVigenciaViejo(Date fechaVigenciaViejo) {
		this.fechaVigenciaViejo = fechaVigenciaViejo;
	}



	public String getReestructuraViejo() {
		return reestructuraViejo;
	}



	public void setReestructuraViejo(String reestructuraViejo) {
		this.reestructuraViejo = reestructuraViejo;
	}



	public String getContratoNuevo() {
		return contratoNuevo;
	}



	public void setContratoNuevo(String contratoNuevo) {
		this.contratoNuevo = contratoNuevo;
	}



	public Long getPlazoNuevo() {
		return plazoNuevo;
	}



	public void setPlazoNuevo(Long plazoNuevo) {
		this.plazoNuevo = plazoNuevo;
	}



	public Double getFinanciadoNuevo() {
		return financiadoNuevo;
	}



	public void setFinanciadoNuevo(Double financiadoNuevo) {
		this.financiadoNuevo = financiadoNuevo;
	}



	public Date getFechaFirmaNuevo() {
		return fechaFirmaNuevo;
	}



	public void setFechaFirmaNuevo(Date fechaFirmaNuevo) {
		this.fechaFirmaNuevo = fechaFirmaNuevo;
	}



	public Date getFechaActivacionNuevo() {
		return fechaActivacionNuevo;
	}



	public void setFechaActivacionNuevo(Date fechaActivacionNuevo) {
		this.fechaActivacionNuevo = fechaActivacionNuevo;
	}



	public Date getFechaVigenciaNuevo() {
		return fechaVigenciaNuevo;
	}



	public void setFechaVigenciaNuevo(Date fechaVigenciaNuevo) {
		this.fechaVigenciaNuevo = fechaVigenciaNuevo;
	}



	public String getReestructuraNuevo() {
		return reestructuraNuevo;
	}



	public void setReestructuraNuevo(String reestructuraNuevo) {
		this.reestructuraNuevo = reestructuraNuevo;
	}



	public Double getMensualidadVieja() {
		return mensualidadVieja;
	}



	public void setMensualidadVieja(Double mensualidadVieja) {
		this.mensualidadVieja = mensualidadVieja;
	}



	public Double getMensualidadNueva() {
		return mensualidadNueva;
	}



	public void setMensualidadNueva(Double mensualidadNueva) {
		this.mensualidadNueva = mensualidadNueva;
	}



	public Long getSolicitudNueva() {
		return solicitudNueva;
	}



	public void setSolicitudNueva(Long solicitudNueva) {
		this.solicitudNueva = solicitudNueva;
	}



	public String getNombreCliente() {
		return nombreCliente;
	}



	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}



	public String getPropietario() {
		return propietario;
	}



	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}



	public Double getDeudaCovidInteres() {
		return deudaCovidInteres;
	}



	public void setDeudaCovidInteres(Double deudaCovidInteres) {
		this.deudaCovidInteres = deudaCovidInteres;
	}



	public Double getDeudaCovidIva() {
		return deudaCovidIva;
	}



	public void setDeudaCovidIva(Double deudaCovidIva) {
		this.deudaCovidIva = deudaCovidIva;
	}



	public String getNivelada() {
		return nivelada;
	}



	public void setNivelada(String nivelada) {
		this.nivelada = nivelada;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
}
