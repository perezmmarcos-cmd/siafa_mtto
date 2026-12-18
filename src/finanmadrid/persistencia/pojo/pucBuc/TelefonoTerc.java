package finanmadrid.persistencia.pojo.pucBuc;

public class TelefonoTerc implements java.io.Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8215963450246707662L;
	Integer	numcontacto	;
	String	telefono	;
	Integer	tipotelefono	;
	String	extension	;
	String	lada	;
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
		return "TelefonoTerc ["
				+ (numcontacto != null ? "numcontacto=" + numcontacto + ", "
						: "")
				+ (telefono != null ? "telefono=" + telefono + ", " : "")
				+ (tipotelefono != null ? "tipotelefono=" + tipotelefono + ", "
						: "")
				+ (extension != null ? "extension=" + extension + ", " : "")
				+ (lada != null ? "lada=" + lada : "") + "]";
	}

	
}