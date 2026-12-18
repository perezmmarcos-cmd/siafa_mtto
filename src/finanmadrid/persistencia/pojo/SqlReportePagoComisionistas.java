package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;

public class SqlReportePagoComisionistas implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private SqlReportePagoComisionistasId id;
	private String numeroContrato;
	private String nombreComisionista;
	private String rfcComisionista;
	private Date   fechaActivacion;
	private Double importePago;
	private String nombreCliente;
	private String cveBanco;
	private String fechaPago;
	private Long   tipoPersona;
	private Long   start;
	private boolean paginado;
	
	public SqlReportePagoComisionistas() {
	}

	public SqlReportePagoComisionistasId getId() {
		return id;
	}

	public void setId(SqlReportePagoComisionistasId id) {
		this.id = id;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getNombreComisionista() {
		return nombreComisionista;
	}

	public void setNombreComisionista(String nombreComisionista) {
		this.nombreComisionista = nombreComisionista;
	}

	public String getRfcComisionista() {
		return rfcComisionista;
	}

	public void setRfcComisionista(String rfcComisionista) {
		this.rfcComisionista = rfcComisionista;
	}

	public String getFechaActi(){
		return Parser.shDate(fechaActivacion);
	} 

	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public Double getImportePago() {
		return importePago;
	}

	public void setImportePago(Double importePago) {
		this.importePago = importePago;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getCveBanco() {
		return cveBanco;
	}

	public void setCveBanco(String cveBanco) {
		this.cveBanco = cveBanco;
	}

	public String getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(String fechaPago) {
		this.fechaPago = fechaPago;
	}

	public Long getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public Long getStart() {
		return start;
	}

	public void setStart(Long start) {
		this.start = start;
	}

	public boolean isPaginado() {
		return paginado;
	}

	public void setPaginado(boolean paginado) {
		this.paginado = paginado;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
//	public String getFechaActi(){
//		return Parser.shDate(fechaActivacion);
//	} 
//	
//	
//	
//	public SqlReportePagoComisionistasId getId() {
//		return id;
//	}
//	public void setId(SqlReportePagoComisionistasId id) {
//		this.id = id;
//	}
//	public String getImporte() {
//		if (Parser.toMoneda(importePago + getIvaAcreditable() - getIsrRetenido() - getIvaRetenido()) == null )
//			return "";
//		return Parser.toMoneda(importePago + getIvaAcreditable() - getIsrRetenido() - getIvaRetenido());
//	}
//	
//	public Double getIvaRetenido() {
//		if (tipoPersona == 1) {
//			return Parser.round(getIvaAcreditable() * 2 / 3);
//		}
//		return 0D;
//	}
//
//	public Double getIsrRetenido() {
//		if (importePago == null )
//			return 0D;
//		if (tipoPersona == 1) {
//			return Parser.round(importePago * .10);
//		}
//		return 0D;
//	}
//	
//	public Double getIvaAcreditable() // iva translado
//	{
//		if (importePago == null )
//			return 0D;
//		return Parser.round(importePago * OperacionesManejador.getIva(id.getIdOper(), null, null, new Date(fechaPago)));
//	}
//	
//	
	public String getDestino(){
		if( cveBanco == null || !cveBanco.equals("143"))
			return "Interbancario";
		else{
			return "Bancomer";	
		}		
	}
//	
//	public String getMonto(){
//		if( cveBanco == null || !cveBanco.equals("012"))
//			return "Interbancario";
//		else{
//			return "Bancomer";	
//		}		
//	}
//	
//	public Date getFechaActivacion() {
//		return fechaActivacion;
//	}
//	public void setFechaActivacion(Date fechaActivacion) {
//		this.fechaActivacion = fechaActivacion;
//	}
//	public Double getImportePago() {
//		return importePago;
//	}
//	public void setImportePago(Double importePago) {
//		this.importePago = importePago;
//	}
//	public String getNombreCliente() {
//		return nombreCliente;
//	}
//	public void setNombreCliente(String nombreCliente) {
//		this.nombreCliente = nombreCliente;
//	}
//	public String getCveBanco() {
//		return cveBanco;
//	}
//	public void setCveBanco(String cveBanco) {
//		this.cveBanco = cveBanco;
//	}
//	public String getNumeroContrato() {
//		return numeroContrato;
//	}
//	public void setNumeroContrato(String numeroContrato) {
//		this.numeroContrato = numeroContrato;
//	}
//	public String getNombreComisionista() {
//		return nombreComisionista;
//	}
//	public void setNombreComisionista(String nombreComisionista) {
//		this.nombreComisionista = nombreComisionista;
//	}
//	public String getFechaPago() {
//		return fechaPago;
//	}
//	public void setFechaPago(String fechaPago) {
//		this.fechaPago = fechaPago;
//	}
//	public Long getTipoPersona() {
//		return tipoPersona;
//	}
//	public void setTipoPersona(Long tipoPersona) {
//		this.tipoPersona = tipoPersona;
//	}
//	public Long getStart() {
//		return start;
//	}
//	public void setStart(Long start) {
//		this.start = start;
//	}
//	public boolean isPaginado() {
//		return paginado;
//	}
//	public void setPaginado(boolean paginado) {
//		this.paginado = paginado;
//	}
//	public String getRfcComisionista() {
//		return rfcComisionista;
//	}
//	public void setRfcComisionista(String rfcComisionista) {
//		this.rfcComisionista = rfcComisionista;
//	}

}
