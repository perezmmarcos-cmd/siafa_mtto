package finanmadrid.beans.solicitud;

import finanmadrid.beans.PersonaBean;

public class PersonaVentasBean extends PersonaBean {
	private static final long serialVersionUID = 1L;
	
	private Long idNivel1;
	private Long idNivel2;
	private Long idNivel3;
	private Long idNivel4;
	private Long idNivel5;

	
	
	public PersonaVentasBean() {
		super();
	}

	public PersonaVentasBean(Long idPersona, String rfc, String nombre, String paterno, String materno, Long idNivel1, Long idNivel2, Long idNivel3, Long idNivel4, Long idNivel5) {		
		super(idPersona, rfc, nombre, paterno, materno);
		this.idNivel1 = idNivel1;
		this.idNivel2 = idNivel2;
		this.idNivel3 = idNivel3;
		this.idNivel4 = idNivel4;
		this.idNivel5 = idNivel5;
	}
	
	public Long getIdNivel1() {
		return idNivel1;
	}
	public void setIdNivel1(Long idNivel1) {
		this.idNivel1 = idNivel1;
	}
	public Long getIdNivel2() {
		return idNivel2;
	}
	public void setIdNivel2(Long idNivel2) {
		this.idNivel2 = idNivel2;
	}
	public Long getIdNivel3() {
		return idNivel3;
	}
	public void setIdNivel3(Long idNivel3) {
		this.idNivel3 = idNivel3;
	}
	public Long getIdNivel4() {
		return idNivel4;
	}
	public void setIdNivel4(Long idNivel4) {
		this.idNivel4 = idNivel4;
	}
	public Long getIdNivel5() {
		return idNivel5;
	}
	public void setIdNivel5(Long idNivel5) {
		this.idNivel5 = idNivel5;
	}
}
