package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatftTDetalleConsultasBuroAval implements java.io.Serializable {

	private Long idDetalleBuro;
	private ProspectoOperaciones prospectoOperaciones;
	private Fisicas fisicas;
	private String otorgante;
	private String fechaConsulta;
	private String responsabilidad;
	private String tipoContrato;
	private String importe;
	
	
	
	public FmatftTDetalleConsultasBuroAval() {
	}



	public Long getIdDetalleBuro() {
		return idDetalleBuro;
	}



	public void setIdDetalleBuro(Long idDetalleBuro) {
		this.idDetalleBuro = idDetalleBuro;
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



	public Fisicas getFisicas() {
		return fisicas;
	}



	public void setFisicas(Fisicas fisicas) {
		this.fisicas = fisicas;
	}

	
	
	
	
	
	
}