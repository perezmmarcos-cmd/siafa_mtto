package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlPromedioTasaPonderada  implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private Long idTp;
	private String mes;
	private Long anio;
	private Double tasa;
	
	public SqlPromedioTasaPonderada(){
		
	}
	
	public String getMes() {
		return mes;
	}
	public void setMes(String mes) {
		this.mes = mes;
	}
	public Double getTasa() {
		return tasa;
	}
	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}

	public Long getIdTp() {
		return idTp;
	}

	public void setIdTp(Long idTp) {
		this.idTp = idTp;
	}

	public Long getAnio() {
		return anio;
	}

	public void setAnio(Long anio) {
		this.anio = anio;
	}
	
	
}
