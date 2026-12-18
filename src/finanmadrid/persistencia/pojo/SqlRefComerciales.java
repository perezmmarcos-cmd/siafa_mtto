package finanmadrid.persistencia.pojo;



public class SqlRefComerciales implements java.io.Serializable{
	private static final long serialVersionUID = 5115581950582311089L;

	private RefPersonalesId refPersonalesId;
	private Domicilios domicilio;
	private Telefonos telefono;
	private RefComerciales refComercial;
	private Cp cp;
	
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
	
	public RefComerciales getRefComercial() {
		return refComercial;
	}
	public void setRefComercial(RefComerciales refComercial) {
		this.refComercial = refComercial;
	}
	public Cp getCp() {
		return cp;
	}
	public void setCp(Cp cp) {
		this.cp = cp;
	}
	public RefPersonalesId getRefPersonalesId() {
		return refPersonalesId;
	}
	public void setRefPersonalesId(RefPersonalesId refPersonalesId) {
		this.refPersonalesId = refPersonalesId;
	}
		
}
