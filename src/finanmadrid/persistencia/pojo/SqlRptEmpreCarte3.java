package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlRptEmpreCarte3 extends SqlRptEmpreCarte implements Serializable{
	private static final long serialVersionUID = 1L;
	private Carte3Id id;
	private String cartera;
	
	public Carte3Id getId() {
		return id;
	}

	public void setId(Carte3Id id) {
		this.id = id;
	}

	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}
	
}
