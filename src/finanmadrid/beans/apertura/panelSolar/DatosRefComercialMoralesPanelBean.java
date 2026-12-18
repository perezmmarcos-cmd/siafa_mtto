package finanmadrid.beans.apertura.panelSolar;

public class DatosRefComercialMoralesPanelBean implements java.io.Serializable{
	private static final long serialVersionUID = -4374582163053699834L;
	
	private String paternoReferenciaUno;
	private String maternoReferenciaUno;
	private String nombreReferenciaUno;
	private Long   aniosConocerloReferenciaUno;
	private Long   cveParentescoReferenciaUno;//CatParentescos catParentescos;
	
	private String ladaReferenciaUno;
	private String numeroReferenciaUno;
	private String extensionReferenciaUno;
	private Long   cveTipoTelefonoReferenciaUno;//CatTipoTelefonos catTipoTelefonos;
	
	public DatosRefComercialMoralesPanelBean() {
		super();
	}

	public DatosRefComercialMoralesPanelBean(String paternoReferenciaUno, String maternoReferenciaUno,
			String nombreReferenciaUno, Long aniosConocerloReferenciaUno, Long cveParentescoReferenciaUno,
			String ladaReferenciaUno, String numeroReferenciaUno, String extensionReferenciaUno,
			Long cveTipoTelefonoReferenciaUno) {
		super();
		this.paternoReferenciaUno = paternoReferenciaUno;
		this.maternoReferenciaUno = maternoReferenciaUno;
		this.nombreReferenciaUno = nombreReferenciaUno;
		this.aniosConocerloReferenciaUno = aniosConocerloReferenciaUno;
		this.cveParentescoReferenciaUno = cveParentescoReferenciaUno;
		this.ladaReferenciaUno = ladaReferenciaUno;
		this.numeroReferenciaUno = numeroReferenciaUno;
		this.extensionReferenciaUno = extensionReferenciaUno;
		this.cveTipoTelefonoReferenciaUno = cveTipoTelefonoReferenciaUno;
	}

	public String getPaternoReferenciaUno() {
		return paternoReferenciaUno;
	}

	public void setPaternoReferenciaUno(String paternoReferenciaUno) {
		this.paternoReferenciaUno = paternoReferenciaUno;
	}

	public String getMaternoReferenciaUno() {
		return maternoReferenciaUno;
	}

	public void setMaternoReferenciaUno(String maternoReferenciaUno) {
		this.maternoReferenciaUno = maternoReferenciaUno;
	}

	public String getNombreReferenciaUno() {
		return nombreReferenciaUno;
	}

	public void setNombreReferenciaUno(String nombreReferenciaUno) {
		this.nombreReferenciaUno = nombreReferenciaUno;
	}

	public Long getAniosConocerloReferenciaUno() {
		return aniosConocerloReferenciaUno;
	}

	public void setAniosConocerloReferenciaUno(Long aniosConocerloReferenciaUno) {
		this.aniosConocerloReferenciaUno = aniosConocerloReferenciaUno;
	}

	public Long getCveParentescoReferenciaUno() {
		return cveParentescoReferenciaUno;
	}

	public void setCveParentescoReferenciaUno(Long cveParentescoReferenciaUno) {
		this.cveParentescoReferenciaUno = cveParentescoReferenciaUno;
	}

	public String getLadaReferenciaUno() {
		return ladaReferenciaUno;
	}

	public void setLadaReferenciaUno(String ladaReferenciaUno) {
		this.ladaReferenciaUno = ladaReferenciaUno;
	}

	public String getNumeroReferenciaUno() {
		return numeroReferenciaUno;
	}

	public void setNumeroReferenciaUno(String numeroReferenciaUno) {
		this.numeroReferenciaUno = numeroReferenciaUno;
	}

	public String getExtensionReferenciaUno() {
		return extensionReferenciaUno;
	}

	public void setExtensionReferenciaUno(String extensionReferenciaUno) {
		this.extensionReferenciaUno = extensionReferenciaUno;
	}

	public Long getCveTipoTelefonoReferenciaUno() {
		return cveTipoTelefonoReferenciaUno;
	}

	public void setCveTipoTelefonoReferenciaUno(Long cveTipoTelefonoReferenciaUno) {
		this.cveTipoTelefonoReferenciaUno = cveTipoTelefonoReferenciaUno;
	}
	
}
