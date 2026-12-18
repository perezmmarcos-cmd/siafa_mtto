package finanmadrid.persistencia.ext.pojo;



public class SQLAvales implements java.io.Serializable{
	
	
	private Long idOper = null;
	private String numeroContrato = null;
	private Long idProsOper = null;
	private String rfcAval =null;
	private String companiaAval =null;
	private String nombre =null;
	private String paterno =null;
	private String materno =null;
	private String tipoCliente = null;
	
	
	public SQLAvales(){
		
	}
	
	///Full constructor
	
	public SQLAvales(Long idOper, String numeroContrato, Long idProsOper, String rfcAval, String companiaAval, String nombre, String paterno,
						String materno, String tipoCliente){
		this.idOper = idOper;
		this.numeroContrato = numeroContrato;
		this.idProsOper = idProsOper;
		this.rfcAval = rfcAval;
		this.companiaAval = companiaAval;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.tipoCliente = tipoCliente;
		
	}
	
	
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getRfcAval() {
		return rfcAval;
	}
	public void setRfcAval(String rfcAval) {
		this.rfcAval = rfcAval;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getCompaniaAval() {
		return companiaAval;
	}
	public void setCompaniaAval(String companiaAval) {
		this.companiaAval = companiaAval;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public String getTipoCliente() {
		return tipoCliente;
	}
	public void setTipoCliente(String tipoCliente) {
		this.tipoCliente = tipoCliente;
	}
	
	

}