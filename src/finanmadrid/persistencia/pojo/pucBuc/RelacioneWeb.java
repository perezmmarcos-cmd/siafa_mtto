package finanmadrid.persistencia.pojo.pucBuc;

public class RelacioneWeb implements java.io.Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1621093929007912390L;
	Integer	secuencial;
	String	nombrerel;
	String	apaternorel;
	String	apmaternorel;
	Integer	idcargorelpep;
	String	relacion;
	Integer	espepextr;
	Integer	idcargopepextr;
	String	relacionextr;
	String	listanegra;
	String	fchconslnegra;
	String	origenlnegra;
	
	public Integer getSecuencial() {
		return secuencial;
	}
	public void setSecuencial(Integer secuencial) {
		this.secuencial = secuencial;
	}
	public String getNombrerel() {
		return nombrerel;
	}
	public void setNombrerel(String nombrerel) {
		this.nombrerel = nombrerel;
	}
	public String getApaternorel() {
		return apaternorel;
	}
	public void setApaternorel(String apaternorel) {
		this.apaternorel = apaternorel;
	}
	public String getApmaternorel() {
		return apmaternorel;
	}
	public void setApmaternorel(String apmaternorel) {
		this.apmaternorel = apmaternorel;
	}
	public Integer getIdcargorelpep() {
		return idcargorelpep;
	}
	public void setIdcargorelpep(Integer idcargorelpep) {
		this.idcargorelpep = idcargorelpep;
	}
	public String getRelacion() {
		return relacion;
	}
	public void setRelacion(String relacion) {
		this.relacion = relacion;
	}
	public Integer getEspepextr() {
		return espepextr;
	}
	public void setEspepextr(Integer espepextr) {
		this.espepextr = espepextr;
	}
	public Integer getIdcargopepextr() {
		return idcargopepextr;
	}
	public void setIdcargopepextr(Integer idcargopepextr) {
		this.idcargopepextr = idcargopepextr;
	}
	public String getRelacionextr() {
		return relacionextr;
	}
	public void setRelacionextr(String relacionextr) {
		this.relacionextr = relacionextr;
	}
	public String getListanegra() {
		return listanegra;
	}
	public void setListanegra(String listanegra) {
		this.listanegra = listanegra;
	}
	public String getFchconslnegra() {
		return fchconslnegra;
	}
	public void setFchconslnegra(String fchconslnegra) {
		this.fchconslnegra = fchconslnegra;
	}
	public String getOrigenlnegra() {
		return origenlnegra;
	}
	public void setOrigenlnegra(String origenlnegra) {
		this.origenlnegra = origenlnegra;
	}
	@Override
	public String toString() {
		return "RelacioneWeb ["
				+ (secuencial != null ? "secuencial=" + secuencial + ", " : "")
				+ (nombrerel != null ? "nombrerel=" + nombrerel + ", " : "")
				+ (apaternorel != null ? "apaternorel=" + apaternorel + ", "
						: "")
				+ (apmaternorel != null ? "apmaternorel=" + apmaternorel + ", "
						: "")
				+ (idcargorelpep != null ? "idcargorelpep=" + idcargorelpep
						+ ", " : "")
				+ (relacion != null ? "relacion=" + relacion + ", " : "")
				+ (espepextr != null ? "espepextr=" + espepextr + ", " : "")
				+ (idcargopepextr != null ? "idcargopepextr=" + idcargopepextr
						+ ", " : "")
				+ (relacionextr != null ? "relacionextr=" + relacionextr + ", "
						: "")
				+ (listanegra != null ? "listanegra=" + listanegra + ", " : "")
				+ (fchconslnegra != null ? "fchconslnegra=" + fchconslnegra
						+ ", " : "")
				+ (origenlnegra != null ? "origenlnegra=" + origenlnegra : "")
				+ "]";
	}
	
	
}