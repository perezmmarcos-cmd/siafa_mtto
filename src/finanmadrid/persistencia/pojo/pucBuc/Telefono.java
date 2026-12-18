package finanmadrid.persistencia.pojo.pucBuc;

import finanmadrid.persistencia.pojo.Telefonos;

public class Telefono implements java.io.Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8215963450246707662L;
	Integer	numcontacto	;
	String	telefono	;
	Integer	tipotelefono	;
	String	extension	;
	String	lada	;
	
	
	public Telefono() {
		super();
		// TODO Auto-generated constructor stub
	}

//	public Telefono(Telefonos tel) {
//		this.setExtension(tel.getExtension());
//		this.setLada(tel.getLada());
//		this.setNumcontacto(null);
//		this.setTelefono(tel.getTelefono());
//		this.setTipotelefono(tel.getCatTipoTelefonos().getCveTipoTelefono().intValue());
//
//		this.setExtension(tel.getExtension()==null?"000":tel.getExtension());
//		
//		String telConLada =tel.getLada().trim()+tel.getTelefono().trim();
//		if(telConLada.length() >2){
//			this.setLada(telConLada.substring(0,2));
//			this.setTelefono(telConLada.substring(2));	
//		}else{
//			this.setLada(" ");
//			this.setTelefono(" ");	
//		}
//	}
	
	public Integer getNumcontacto() {
		return numcontacto;
	}
	public void setNumcontacto(Integer numcontacto) {
		this.numcontacto = numcontacto;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public Integer getTipotelefono() {
		return tipotelefono;
	}
	public void setTipotelefono(Integer tipotelefono) {
		this.tipotelefono = tipotelefono;
	}
	public String getExtension() {
		return extension;
	}
	public void setExtension(String extension) {
		this.extension = extension;
	}
	public String getLada() {
		return lada;
	}
	public void setLada(String lada) {
		this.lada = lada;
	}

	@Override
	public String toString() {
		return "Telefono ["
				+ (numcontacto != null ? "numcontacto=" + numcontacto + ", "
						: "")
				+ (telefono != null ? "telefono=" + telefono + ", " : "")
				+ (tipotelefono != null ? "tipotelefono=" + tipotelefono + ", "
						: "")
				+ (extension != null ? "extension=" + extension + ", " : "")
				+ (lada != null ? "lada=" + lada : "") + "]";
	}

	
}