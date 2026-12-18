package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

public class NivelesBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	private DatosPerNiveles nivel1 = new DatosPerNiveles();
	private DatosPerNiveles nivel2 = new DatosPerNiveles();
	private DatosPerNiveles nivel3 = new DatosPerNiveles();
	private DatosPerNiveles nivel4 = new DatosPerNiveles();
	private DatosPerNiveles nivel5 = new DatosPerNiveles();
	public DatosPerNiveles getNivel1() {
		return nivel1;
	}
	public void setNivel1(DatosPerNiveles nivel1) {
		this.nivel1 = nivel1;
	}
	public DatosPerNiveles getNivel2() {
		return nivel2;
	}
	public void setNivel2(DatosPerNiveles nivel2) {
		this.nivel2 = nivel2;
	}
	public DatosPerNiveles getNivel3() {
		return nivel3;
	}
	public void setNivel3(DatosPerNiveles nivel3) {
		this.nivel3 = nivel3;
	}
	public DatosPerNiveles getNivel4() {
		return nivel4;
	}
	public void setNivel4(DatosPerNiveles nivel4) {
		this.nivel4 = nivel4;
	}
	public DatosPerNiveles getNivel5() {
		return nivel5;
	}
	public void setNivel5(DatosPerNiveles nivel5) {
		this.nivel5 = nivel5;
	}
	
	
}
