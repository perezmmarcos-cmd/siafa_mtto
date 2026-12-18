package finanmadrid.forms.procesos.factura;



public class DetFactura {
	private String   idProsOper;		
	private String   contrato;
	private String   mail;
	private Long     idFactura;
	private Long     idOper;
	private String   fechaFactura;
	private String   fechaEntrega;
	private String   fechaEmision;
	private String   fechaCobro;
	private String	 correo;
	private String 	 nombre;
	private Long     tipoPersona;
	private Long     tipoFactura;
	private boolean  envioSmtp;
	
	
	
	public boolean isEnvioSmtp() {
		return envioSmtp;
	}




	public void setEnvioSmtp(boolean envioSmtp) {
		this.envioSmtp = envioSmtp;
	}




	public Long getTipoFactura() {
		return tipoFactura;
	}




	public void setTipoFactura(Long tipoFactura) {
		this.tipoFactura = tipoFactura;
	}




	private String pagada;
	public String getFechaEmision() {
		return fechaEmision;
	}




	public void setFechaEmision(String fechaEmision) {
		this.fechaEmision = fechaEmision;
	}




	
	
	
	public String getPagada() {
		return pagada;
	}




	public void setPagada(String pagada) {
		this.pagada = pagada;
	}




	public DetFactura(){
	
	}


	

	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}

	public Long getIdFactura() {
		return idFactura;
	}




	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}




	public Long getIdOper() {
		return idOper;
	}




	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}




	public String getFechaFactura() {
		return fechaFactura;
	}




	public void setFechaFactura(String fechaFactura) {
		this.fechaFactura = fechaFactura;
	}




	public String getFechaEntrega() {
		return fechaEntrega;
	}




	public void setFechaEntrega(String fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}




	public String getCorreo() {
		return correo;
	}




	public void setCorreo(String correo) {
		this.correo = correo;
	}




	public String getNombre() {
		return nombre;
	}




	public void setNombre(String nombre) {
		this.nombre = nombre;
	}




	public Long getTipoPersona() {
		return tipoPersona;
	}




	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	
	public String getFechaCobro() {
		return fechaCobro;
	}



	/**
	 * 
	 * @param fechaCobro
	 */
	public void setFechaCobro(String fechaCobro) {
		this.fechaCobro = fechaCobro;
	}
	
}
