package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;

public class PerfilTransaccion implements java.io.Serializable {
	
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4292545280025125262L;
	Captacion Captacion;
	Inversion Inversion;
	List<Servicios> Servicios;
	
	Integer	origenRecursos;
	Integer	destinoRescursos;
	
	
	public Captacion getCaptacion() {
		return Captacion;
	}
	public void setCaptacion(Captacion captacion) {
		Captacion = captacion;
	}
	public Inversion getInversion() {
		return Inversion;
	}
	public void setInversion(Inversion inversion) {
		Inversion = inversion;
	}
	
	
	public List<Servicios> getServicios() {
		return Servicios;
	}
	public void setServicios(List<Servicios> servicios) {
		Servicios = servicios;
	}
	public Integer getOrigenRecursos() {
		return origenRecursos;
	}
	public void setOrigenRecursos(Integer origenRecursos) {
		this.origenRecursos = origenRecursos;
	}
	public Integer getDestinoRescursos() {
		return destinoRescursos;
	}
	public void setDestinoRescursos(Integer destinoRescursos) {
		this.destinoRescursos = destinoRescursos;
	}
	
}