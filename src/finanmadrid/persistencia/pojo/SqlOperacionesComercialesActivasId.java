package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlOperacionesComercialesActivasId implements Serializable{

	private String letrero;
	private Double desde;
	private Double hasta;
	
	public SqlOperacionesComercialesActivasId(String letrero, Double desde,
			Double hasta) {
		super();
		this.letrero = letrero;
		this.desde = desde;
		this.hasta = hasta;
	}

	public SqlOperacionesComercialesActivasId() {
	
	}

	public String getLetrero() {
		return letrero;
	}

	public void setLetrero(String letrero) {
		this.letrero = letrero;
	}

	public Double getDesde() {
		return desde;
	}

	public void setDesde(Double desde) {
		this.desde = desde;
	}

	public Double getHasta() {
		return hasta;
	}

	public void setHasta(Double hasta) {
		this.hasta = hasta;
	}
}

