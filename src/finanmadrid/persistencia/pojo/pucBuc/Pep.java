package finanmadrid.persistencia.pojo.pucBuc;

public class Pep implements java.io.Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2785059908225936113L;
	Integer	espep;
	Integer	idcargopep;
	Integer	espepextr;
	Integer	idcargopepextr;
	Integer	tienenrelpep;
	public Integer getEspep() {
		return espep;
	}
	public void setEspep(Integer espep) {
		this.espep = espep;
	}
	public Integer getIdcargopep() {
		return idcargopep;
	}
	public void setIdcargopep(Integer idcargopep) {
		this.idcargopep = idcargopep;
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
	public Integer getTienenrelpep() {
		return tienenrelpep;
	}
	public void setTienenrelpep(Integer tienenrelpep) {
		this.tienenrelpep = tienenrelpep;
	}
	@Override
	public String toString() {
		return "Pep ["
				+ (espep != null ? "espep=" + espep + ", " : "")
				+ (idcargopep != null ? "idcargopep=" + idcargopep + ", " : "")
				+ (espepextr != null ? "espepextr=" + espepextr + ", " : "")
				+ (idcargopepextr != null ? "idcargopepextr=" + idcargopepextr
						+ ", " : "")
				+ (tienenrelpep != null ? "tienenrelpep=" + tienenrelpep : "")
				+ "]";
	}
	
	
	

	
}