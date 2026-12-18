package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class SqlDetalleConsultaBuro implements Serializable {

	private Long idProsOper;
	private Long idDetalleBuro;
	private String otorgante;
	private Date fechaConsulta;
	private String responsabilidad;
	private String tipoContrato;
	private Double importe;
	
	public SqlDetalleConsultaBuro() {
		super();
	}

	public SqlDetalleConsultaBuro(Long idProsOper, Long idDetalleBuro,
			String otorgante, Date fechaConsulta, String responsabilidad,
			String tipoContrato, Double importe) {
		super();
		this.idProsOper = idProsOper;
		this.idDetalleBuro = idDetalleBuro;
		this.otorgante = otorgante;
		this.fechaConsulta = fechaConsulta;
		this.responsabilidad = responsabilidad;
		this.tipoContrato = tipoContrato;
		this.importe = importe;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getIdDetalleBuro() {
		return idDetalleBuro;
	}

	public void setIdDetalleBuro(Long idDetalleBuro) {
		this.idDetalleBuro = idDetalleBuro;
	}

	public String getOtorgante() {
		return otorgante;
	}

	public void setOtorgante(String otorgante) {
		this.otorgante = otorgante;
	}

	public Date getFechaConsulta() {
		return fechaConsulta;
	}

	public void setFechaConsulta(Date fechaConsulta) {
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

	public Double getImporte() {
		return importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}
	
	
}
