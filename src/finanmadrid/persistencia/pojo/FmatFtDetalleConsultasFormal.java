package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatFtDetalleConsultasFormal implements java.io.Serializable {

	private Long idDetalleBuroFormal;
	private ProspectoOperaciones prospectoOperaciones;
	private String otorgante;
	private String fechaConsulta;
	private String responsabilidad;
	private String tipoContrato;
	private String importe;
	
	public FmatFtDetalleConsultasFormal() {
		super();
	}
	
	public FmatFtDetalleConsultasFormal(Long idDetalleBuroFormal, ProspectoOperaciones prospectoOperaciones,
			String otorgante, String fechaConsulta, String responsabilidad, String tipoContrato, String importe) {
		super();
		this.idDetalleBuroFormal = idDetalleBuroFormal;
		this.prospectoOperaciones = prospectoOperaciones;
		this.otorgante = otorgante;
		this.fechaConsulta = fechaConsulta;
		this.responsabilidad = responsabilidad;
		this.tipoContrato = tipoContrato;
		this.importe = importe;
	}

	public Long getIdDetalleBuroFormal() {
		return idDetalleBuroFormal;
	}

	public void setIdDetalleBuroFormal(Long idDetalleBuroFormal) {
		this.idDetalleBuroFormal = idDetalleBuroFormal;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public String getOtorgante() {
		return otorgante;
	}

	public void setOtorgante(String otorgante) {
		this.otorgante = otorgante;
	}

	public String getFechaConsulta() {
		return fechaConsulta;
	}

	public void setFechaConsulta(String fechaConsulta) {
		this.fechaConsulta = fechaConsulta;
	}

	public String getResponsabilidad() {
		return responsabilidad;
	}

	public void setResponsabilidad(String responsabilidad) {
		this.responsabilidad = responsabilidad;
	}

	public String getTipoContrato() {
		return tipoContrato;
	}

	public void setTipoContrato(String tipoContrato) {
		this.tipoContrato = tipoContrato;
	}

	public String getImporte() {
		return importe;
	}

	public void setImporte(String importe) {
		this.importe = importe;
	}
	
	
	
}