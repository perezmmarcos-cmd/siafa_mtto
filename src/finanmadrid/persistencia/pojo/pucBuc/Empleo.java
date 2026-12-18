package finanmadrid.persistencia.pojo.pucBuc;

public class Empleo implements java.io.Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8282472815404132393L;
	String	empresa;
	Integer	encigrupo;
	String	puesto;
	Integer	antiguedad;
	Integer	antmeses;
	Integer	idactvcnbv;
	Integer	idsector;
	Integer	idindustria;
	public String getEmpresa() {
		return empresa;
	}
	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}
	public Integer getEncigrupo() {
		return encigrupo;
	}
	public void setEncigrupo(Integer encigrupo) {
		this.encigrupo = encigrupo;
	}
	public String getPuesto() {
		return puesto;
	}
	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}
	public Integer getAntiguedad() {
		return antiguedad;
	}
	public void setAntiguedad(Integer antiguedad) {
		this.antiguedad = antiguedad;
	}
	public Integer getAntmeses() {
		return antmeses;
	}
	public void setAntmeses(Integer antmeses) {
		this.antmeses = antmeses;
	}
	public Integer getIdactvcnbv() {
		return idactvcnbv;
	}
	public void setIdactvcnbv(Integer idactvcnbv) {
		this.idactvcnbv = idactvcnbv;
	}
	public Integer getIdsector() {
		return idsector;
	}
	public void setIdsector(Integer idsector) {
		this.idsector = idsector;
	}
	public Integer getIdindustria() {
		return idindustria;
	}
	public void setIdindustria(Integer idindustria) {
		this.idindustria = idindustria;
	}
	@Override
	public String toString() {
		return "Empleo ["
				+ (empresa != null ? "empresa=" + empresa + ", " : "")
				+ (encigrupo != null ? "encigrupo=" + encigrupo + ", " : "")
				+ (puesto != null ? "puesto=" + puesto + ", " : "")
				+ (antiguedad != null ? "antiguedad=" + antiguedad + ", " : "")
				+ (antmeses != null ? "antmeses=" + antmeses + ", " : "")
				+ (idactvcnbv != null ? "idactvcnbv=" + idactvcnbv + ", " : "")
				+ (idsector != null ? "idsector=" + idsector + ", " : "")
				+ (idindustria != null ? "idindustria=" + idindustria : "")
				+ "]";
	}
	
	

	
}