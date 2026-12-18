package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatFtRelEspejo implements java.io.Serializable {
	private static final long serialVersionUID = -4039327895129946637L;
	
	private Long idRelEspejo;
	private ProspectoOperaciones prospectoOperaciones;
	private String numeroContrato;
	private ProspectoOperaciones prospectoOperacionesNuevo;
	private Date fecha;
	
	public FmatFtRelEspejo(Long idRelEspejo, ProspectoOperaciones prospectoOperaciones, String numeroContrato,
			ProspectoOperaciones prospectoOperacionesNuevo, Date fecha) {
		super();
		this.idRelEspejo = idRelEspejo;
		this.prospectoOperaciones = prospectoOperaciones;
		this.numeroContrato = numeroContrato;
		this.prospectoOperacionesNuevo = prospectoOperacionesNuevo;
		this.fecha = fecha;
	}

	public FmatFtRelEspejo() {
		
	}

	public Long getIdRelEspejo() {
		return idRelEspejo;
	}

	public void setIdRelEspejo(Long idRelEspejo) {
		this.idRelEspejo = idRelEspejo;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public ProspectoOperaciones getProspectoOperacionesNuevo() {
		return prospectoOperacionesNuevo;
	}

	public void setProspectoOperacionesNuevo(ProspectoOperaciones prospectoOperacionesNuevo) {
		this.prospectoOperacionesNuevo = prospectoOperacionesNuevo;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

}