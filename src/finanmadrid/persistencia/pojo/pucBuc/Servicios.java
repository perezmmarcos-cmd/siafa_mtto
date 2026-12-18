package finanmadrid.persistencia.pojo.pucBuc;

import java.io.Serializable;

public class Servicios implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 790553998319624162L;

	
	Integer idServicio;
	Integer numCpas;
	Integer montoCpas;
	Integer numVtas;
	Integer montoVtas;
	public Integer getIdServicio() {
		return idServicio;
	}
	public void setIdServicio(Integer idServicio) {
		this.idServicio = idServicio;
	}
	public Integer getNumCpas() {
		return numCpas;
	}
	public void setNumCpas(Integer numCpas) {
		this.numCpas = numCpas;
	}
	public Integer getMontoCpas() {
		return montoCpas;
	}
	public void setMontoCpas(Integer montoCpas) {
		this.montoCpas = montoCpas;
	}
	public Integer getNumVtas() {
		return numVtas;
	}
	public void setNumVtas(Integer numVtas) {
		this.numVtas = numVtas;
	}
	public Integer getMontoVtas() {
		return montoVtas;
	}
	public void setMontoVtas(Integer montoVtas) {
		this.montoVtas = montoVtas;
	}
	
	
}
