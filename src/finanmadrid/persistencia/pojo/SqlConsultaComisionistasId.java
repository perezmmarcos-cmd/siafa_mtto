package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlConsultaComisionistasId implements Serializable{
	private static final long serialVersionUID = 1L;

	private Long  idOper;
	private String comisionista;
	private Double importePago;
	private Double porcentaje;
	
	public Double getImportePago() {
		return importePago;
	}
	public void setImportePago(Double importePago) {
		this.importePago = importePago;
	}
	public Double getPorcentaje() {
		return porcentaje;
	}
	public void setPorcentaje(Double porcentaje) {
		this.porcentaje = porcentaje;
	}
	public String getComisionista() {
		return comisionista;
	}
	public void setComisionista(String comisionista) {
		this.comisionista = comisionista;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
}
