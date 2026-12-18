package finanmadrid.beans.apertura.subprime;

public class DatosRefPersonalesDosSubprimeBean implements java.io.Serializable{
	private static final long serialVersionUID = 8179315753459718669L;
	
	private String paternoReferenciaDos;
	private String maternoReferenciaDos;
	private String nombreReferenciaDos;
	private Long   aniosConocerloReferenciaDos;
	private Long   cveParentescoReferenciaDos;//CatParentescos catParentescos;
	
	private String ladaReferenciaDos;
	private String numeroReferenciaDos;
	private String extensionReferenciaDos;
	private Long   cveTipoTelefonoReferenciaDos;//CatTipoTelefonos catTipoTelefonos;
	
	public DatosRefPersonalesDosSubprimeBean() {
		super();
	}

	public DatosRefPersonalesDosSubprimeBean(String paternoReferenciaDos, String maternoReferenciaDos,
			String nombreReferenciaDos, Long aniosConocerloReferenciaDos, Long cveParentescoReferenciaDos,
			String ladaReferenciaDos, String numeroReferenciaDos, String extensionReferenciaDos,
			Long cveTipoTelefonoReferenciaDos) {
		super();
		this.paternoReferenciaDos = paternoReferenciaDos;
		this.maternoReferenciaDos = maternoReferenciaDos;
		this.nombreReferenciaDos = nombreReferenciaDos;
		this.aniosConocerloReferenciaDos = aniosConocerloReferenciaDos;
		this.cveParentescoReferenciaDos = cveParentescoReferenciaDos;
		this.ladaReferenciaDos = ladaReferenciaDos;
		this.numeroReferenciaDos = numeroReferenciaDos;
		this.extensionReferenciaDos = extensionReferenciaDos;
		this.cveTipoTelefonoReferenciaDos = cveTipoTelefonoReferenciaDos;
	}

	public String getPaternoReferenciaDos() {
		return paternoReferenciaDos;
	}

	public void setPaternoReferenciaDos(String paternoReferenciaDos) {
		this.paternoReferenciaDos = paternoReferenciaDos;
	}

	public String getMaternoReferenciaDos() {
		return maternoReferenciaDos;
	}

	public void setMaternoReferenciaDos(String maternoReferenciaDos) {
		this.maternoReferenciaDos = maternoReferenciaDos;
	}

	public String getNombreReferenciaDos() {
		return nombreReferenciaDos;
	}

	public void setNombreReferenciaDos(String nombreReferenciaDos) {
		this.nombreReferenciaDos = nombreReferenciaDos;
	}

	public Long getAniosConocerloReferenciaDos() {
		return aniosConocerloReferenciaDos;
	}

	public void setAniosConocerloReferenciaDos(Long aniosConocerloReferenciaDos) {
		this.aniosConocerloReferenciaDos = aniosConocerloReferenciaDos;
	}

	public Long getCveParentescoReferenciaDos() {
		return cveParentescoReferenciaDos;
	}

	public void setCveParentescoReferenciaDos(Long cveParentescoReferenciaDos) {
		this.cveParentescoReferenciaDos = cveParentescoReferenciaDos;
	}

	public String getLadaReferenciaDos() {
		return ladaReferenciaDos;
	}

	public void setLadaReferenciaDos(String ladaReferenciaDos) {
		this.ladaReferenciaDos = ladaReferenciaDos;
	}

	public String getNumeroReferenciaDos() {
		return numeroReferenciaDos;
	}

	public void setNumeroReferenciaDos(String numeroReferenciaDos) {
		this.numeroReferenciaDos = numeroReferenciaDos;
	}

	public String getExtensionReferenciaDos() {
		return extensionReferenciaDos;
	}

	public void setExtensionReferenciaDos(String extensionReferenciaDos) {
		this.extensionReferenciaDos = extensionReferenciaDos;
	}

	public Long getCveTipoTelefonoReferenciaDos() {
		return cveTipoTelefonoReferenciaDos;
	}

	public void setCveTipoTelefonoReferenciaDos(Long cveTipoTelefonoReferenciaDos) {
		this.cveTipoTelefonoReferenciaDos = cveTipoTelefonoReferenciaDos;
	}
	
}
