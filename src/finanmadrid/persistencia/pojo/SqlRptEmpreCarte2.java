package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlRptEmpreCarte2 extends SqlRptEmpreCarte implements Serializable {
	private static final long serialVersionUID = 1L;
	private Carte2Id id;
	private String empresa;
	
	public Carte2Id getId() {
		return id;
	}
	public void setId(Carte2Id id) {
		this.id = id;
	}
	public String getEmpresa() {
		return empresa;
	}
	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}
	
}
