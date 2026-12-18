package finanmadrid.persistencia.pojo.reportesCIBanco;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlBajaware_1_Clientes {

	private String idCli;
	private String nombreCompleto;
	private String rfc;
	private String persJur;
	private String domicilio;
	private String cp;
	private String idCol;
	private String telefono;
	private String correo;
	private String sectorEcon;
	private String actividad;
	
	public SqlBajaware_1_Clientes() {
		super();
	}

	public SqlBajaware_1_Clientes(String idCli, String nombreCompleto, String rfc, String persJur, String domicilio, String cp, String idCol, String telefono, String correo, String sectorEcon,
			String actividad) {
		super();
		this.idCli = idCli;
		this.nombreCompleto = nombreCompleto;
		this.rfc = rfc;
		this.persJur = persJur;
		this.domicilio = domicilio;
		this.cp = cp;
		this.idCol = idCol;
		this.telefono = telefono;
		this.correo = correo;
		this.sectorEcon = sectorEcon;
		this.actividad = actividad;
	}

	public String getIdCli() {
		return idCli;
	}

	public void setIdCli(String idCli) {
		this.idCli = idCli;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getPersJur() {
		return persJur;
	}

	public void setPersJur(String persJur) {
		this.persJur = persJur;
	}

	public String getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getIdCol() {
		return idCol;
	}

	public void setIdCol(String idCol) {
		this.idCol = idCol;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getSectorEcon() {
		return sectorEcon;
	}

	public void setSectorEcon(String sectorEcon) {
		this.sectorEcon = sectorEcon;
	}

	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}
	
}
