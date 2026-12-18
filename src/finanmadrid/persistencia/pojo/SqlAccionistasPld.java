package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlAccionistasPld implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long   idPersona;
	private String datosAccionistas;
	private String tipoPropietarioReal;
	private Long   participacionPorcentaje;
	
	public SqlAccionistasPld() {

	}
	

	
	
	public SqlAccionistasPld(Long idPersona, String datosAccionistas,
			String tipoPropietarioReal, Long participacionPorcentaje) {
		super();
		this.idPersona = idPersona;
		this.datosAccionistas = datosAccionistas;
		this.tipoPropietarioReal = tipoPropietarioReal;
		this.participacionPorcentaje = participacionPorcentaje;
	}

	


	public Long getParticipacionPorcentaje() {
		return participacionPorcentaje;
	}




	public void setParticipacionPorcentaje(Long participacionPorcentaje) {
		this.participacionPorcentaje = participacionPorcentaje;
	}




	public String getTipoPropietarioReal() {
		return tipoPropietarioReal;
	}

	public void setTipoPropietarioReal(String tipoPropietarioReal) {
		this.tipoPropietarioReal = tipoPropietarioReal;
	}

	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public String getDatosAccionistas() {
		return datosAccionistas;
	}
	public void setDatosAccionistas(String datosAccionistas) {
		this.datosAccionistas = datosAccionistas;
	}
	
	
	
	
}
