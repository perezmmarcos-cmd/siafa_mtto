package finanmadrid.persistencia.pojo;

import java.util.Date;



public class ConsultaFactura {
	private Long       idFactura ;
	private String     tipoFactura; 
	private Double     total;
	private Double     iva;	
	private Long       contratos;
	private String     contrato;
	private Double     interes;
	private Long       idOper;
	private Long       idDetalle;
	private Long       numRecibo;
	private Date      fechaEmision;
	private Long       idContabilidad;	
	private Long       serieWeb;
	private Long       folioWeb;
	private Long       nota;
	private String       xml;
	private String     cancelada;
	
	public  ConsultaFactura(
			String numeroContrato,
			Long idOper, 
			Long idDetalle,
			Long idFactura,
			Date fechaEmision,
			Long numRecibo,
			Double interes,
			Double  iva,
			Long idContabilidad,
			Long serieWeb,
			Long folioWeb,String cancelada,
			String xml,
			Long nota ){		
				this.contrato=numeroContrato;
				this.idOper=idOper;
				this.idDetalle=idDetalle;
				this.idFactura=idFactura;
				this.fechaEmision=fechaEmision;
				this.numRecibo=numRecibo;
				this.interes=interes;
				this.iva=iva;
				this.idContabilidad=idContabilidad;
				this.serieWeb=serieWeb;
				this.folioWeb=folioWeb;
				this.cancelada=cancelada;
				this.xml=xml;
				this.nota=nota; 				
	}
	/**
	 * 
	 * @param idFactura
	 * @param tipoFactura
	 * @param total
	 * @param iva
	 * @param contratos
	 */
	public  ConsultaFactura(Long idFactura,String tipoFactura,Double total, Double iva ,Long contratos){
		
		this.idFactura=idFactura;
		this.tipoFactura=tipoFactura;
		this.total=total;
		this.iva=iva;
		this.contratos=contratos;
	}
	
	public  ConsultaFactura(
			Long numRecibo,
			Long idOper, 
			Long idFactura,
			Long contratos
			){
				this.numRecibo=numRecibo;
				this.idOper=idOper;				
				this.idFactura=idFactura;
				this.contratos=contratos;
	}
	
	
	/**
	 * 
	 * @param numeroContrato
	 */
	public  ConsultaFactura(
			String numeroContrato
			){
				this.contrato=numeroContrato;
	}
	
	public  ConsultaFactura(
			String numeroContrato,
			Long idOper 
			){
				this.contrato=numeroContrato;
				this.idOper=idOper;	
	}
	
	public  ConsultaFactura(
			Long contratos,
			Long idOper, 
			Long idFactura
			){
				this.contratos=contratos;
				this.idOper=idOper;				
				this.idFactura=idFactura;
	}
	public  ConsultaFactura(
			String numeroContrato,
			Long idOper, 
			Long idDetalle,
			Long idFactura
			){
				this.contrato=numeroContrato;
				this.idOper=idOper;
				this.idDetalle=idDetalle;
				this.idFactura=idFactura;
	}
	
	public  ConsultaFactura(
			String numeroContrato,
			Long idOper, 
			Long idDetalle,
			Long idFactura,
			Date fechaEmision){
				this.contrato=numeroContrato;
				this.idOper=idOper;
				this.idDetalle=idDetalle;
				this.idFactura=idFactura;
				this.fechaEmision=fechaEmision;
			
		
		
	}
	public  ConsultaFactura(
			String numeroContrato,
			Long idOper, 
			Long idDetalle,
			Long idFactura,
			Date fechaEmision,
			Long numRecibo){
				this.contrato=numeroContrato;
				this.idOper=idOper;
				this.idDetalle=idDetalle;
				this.idFactura=idFactura;
				this.fechaEmision=fechaEmision;
				this.numRecibo=numRecibo;
				
		
		
	}
	public  ConsultaFactura(
			String numeroContrato,
			Long idOper, 
			Long idDetalle,
			Long idFactura,
			Date fechaEmision,
			Long numRecibo,
			Double interes
		){
				this.contrato=numeroContrato;
				this.idOper=idOper;
				this.idDetalle=idDetalle;
				this.idFactura=idFactura;
				this.fechaEmision=fechaEmision;
				this.numRecibo=numRecibo;
				this.interes=interes;
				
		
		
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	
	public String getFechaEmision() {
		return fechaEmision.getDate()+"/"+fechaEmision.getMonth()+"/"+fechaEmision.getYear();
	}
	public void setFechaEmision(Date fechaEmision) {
		this.fechaEmision = fechaEmision;
	}
	public Double getInteres() {
		return interes;
	}
	public void setInteres(Double interes) {
		this.interes = interes;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getIdDetalle() {
		return idDetalle;
	}
	public void setIdDetalle(Long idDetalle) {
		this.idDetalle = idDetalle;
	}
	public Long getNumRecibo() {
		return numRecibo;
	}
	public void setNumRecibo(Long numRecibo) {
		this.numRecibo = numRecibo;
	}


	
	public Long getIdFactura() {
		return idFactura;
	}
	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}
	public String getTipoFactura() {
		return tipoFactura;
	}
	public void setTipoFactura(String tipoFactura) {
		this.tipoFactura = tipoFactura;
	}
	public Double getTotal() {
		return total;
	}
	public void setTotal(Double total) {
		this.total = total;
	}
	public Double getIva() {
		return iva;
	}
	public void setIva(Double iva) {
		this.iva = iva;
	}
	public Long getContratos() {
		return contratos;
	}
	public void setContratos(Long contratos) {
		this.contratos = contratos;
	}
	
	public Long getIdContabilidad() {
		return idContabilidad;
	}
	public void setIdContabilidad(Long idContabilidad) {
		this.idContabilidad = idContabilidad;
	}
	public Long getSerieWeb() {
		return serieWeb;
	}
	public void setSerieWeb(Long serieWeb) {
		this.serieWeb = serieWeb;
	}
	public Long getFolioWeb() {
		return folioWeb;
	}
	public void setFolioWeb(Long folioWeb) {
		this.folioWeb = folioWeb;
	}
	public Long getNota() {
		return nota;
	}
	public void setNota(Long nota) {
		this.nota = nota;
	}
	public String getXml() {
		return xml;
	}
	public void setXml(String xml) {
		this.xml = xml;
	}
	public String getCancelada() {
		return cancelada;
	}
	public void setCancelada(String cancelada) {
		this.cancelada = cancelada;
	}
}
