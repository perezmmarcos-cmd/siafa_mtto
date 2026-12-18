package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatFtEstatusAnalisis implements java.io.Serializable {
	private static final long serialVersionUID = 6203195121142759417L;
	
	private Long   idEstatusAnalisis;
	private ProspectoOperaciones prospectoOperaciones;
	private String incompleto;
	private String firmasFacultadas;
	private Date   fecha;
	
	public FmatFtEstatusAnalisis() {
		super();
	}

	public FmatFtEstatusAnalisis(Long idEstatusAnalisis, ProspectoOperaciones prospectoOperaciones, String incompleto,
			String firmasFacultadas, Date fecha) {
		super();
		this.idEstatusAnalisis = idEstatusAnalisis;
		this.prospectoOperaciones = prospectoOperaciones;
		this.incompleto = incompleto;
		this.firmasFacultadas = firmasFacultadas;
		this.fecha = fecha;
	}

	public Long getIdEstatusAnalisis() {
		return idEstatusAnalisis;
	}

	public void setIdEstatusAnalisis(Long idEstatusAnalisis) {
		this.idEstatusAnalisis = idEstatusAnalisis;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public String getIncompleto() {
		return incompleto;
	}

	public void setIncompleto(String incompleto) {
		this.incompleto = incompleto;
	}

	public String getFirmasFacultadas() {
		return firmasFacultadas;
	}

	public void setFirmasFacultadas(String firmasFacultadas) {
		this.firmasFacultadas = firmasFacultadas;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
	
}