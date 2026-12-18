package finanmadrid.persistencia.pojo;



public class SqlRefPersonales implements java.io.Serializable{
	private static final long serialVersionUID = 5115581950582311089L;

	private RefPersonalesId refPersonalesId;
	private Domicilios domicilio; 
	private Telefonos telefono;
	private RefPersonales refPersonal;
	private Cp cp;
	
	public RefPersonalesId getRefPersonalesId() {
		return refPersonalesId;
	}
	public void setRefPersonalesId(RefPersonalesId refPersonalesId) {
		this.refPersonalesId = refPersonalesId;
	}
	public Domicilios getDomicilio() {
		return domicilio;
	}
	public void setDomicilio(Domicilios domicilio) {
		this.domicilio = domicilio;
	}
	public Telefonos getTelefono() {
		return telefono;
	}
	public void setTelefono(Telefonos telefono) {
		this.telefono = telefono;
	}
	public RefPersonales getRefPersonal() {
		return refPersonal;
	}
	public void setRefPersonal(RefPersonales refPersonal) {
		this.refPersonal = refPersonal;
	}
	public Cp getCp() {
		return cp;
	}
	public void setCp(Cp cp) {
		this.cp = cp;
	}
		
}
