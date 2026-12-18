package finanmadrid.model.nopersistente.solicitud;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlPrecondicionesTarifa implements java.io.Serializable {

	private Long idProsOper;
	private Long idTipoAuto;
	private Long antiguedad;
	private Long idTipoPersona;
	private Long idClienteEmpleado;
	private Long idUsuarioPrescriptor;
	private Long cveRamo;
	private Long cveUsoVehiculo;
	
	public SqlPrecondicionesTarifa() {
	}

	public SqlPrecondicionesTarifa(Long idProsOper, Long idTipoAuto, Long antiguedad, Long idTipoPersona, Long idClienteEmpleado) {
		super();
		this.idProsOper = idProsOper;
		this.idTipoAuto = idTipoAuto;
		this.antiguedad = antiguedad;
		this.idTipoPersona = idTipoPersona;
		this.idClienteEmpleado = idClienteEmpleado;
	}

	@Id
	@Column(name="id_pros_oper")
	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	@Column(name="id_tipo_auto")
	public Long getIdTipoAuto() {
		return idTipoAuto;
	}

	public void setIdTipoAuto(Long idTipoAuto) {
		this.idTipoAuto = idTipoAuto;
	}

	@Column(name="antiguedad")
	public Long getAntiguedad() {
		return antiguedad;
	}

	public void setAntiguedad(Long antiguedad) {
		this.antiguedad = antiguedad;
	}

	@Column(name="id_tipo_persona")
	public Long getIdTipoPersona() {
		return idTipoPersona;
	}

	public void setIdTipoPersona(Long idTipoPersona) {
		this.idTipoPersona = idTipoPersona;
	}

	@Column(name="id_cliente_empleado")
	public Long getIdClienteEmpleado() {
		return idClienteEmpleado;
	}

	public void setIdClienteEmpleado(Long idClienteEmpleado) {
		this.idClienteEmpleado = idClienteEmpleado;
	}

	@Column(name="id_usuario_prescriptor")
	public Long getIdUsuarioPrescriptor() {
		return idUsuarioPrescriptor;
	}

	public void setIdUsuarioPrescriptor(Long idUsuarioPrescriptor) {
		this.idUsuarioPrescriptor = idUsuarioPrescriptor;
	}

	@Column(name="cve_ramo")
	public Long getCveRamo() {
		return cveRamo;
	}

	public void setCveRamo(Long cveRamo) {
		this.cveRamo = cveRamo;
	}

	@Column(name="cve_uso_vehiculo")
	public Long getCveUsoVehiculo() {
		return cveUsoVehiculo;
	}

	public void setCveUsoVehiculo(Long cveUsoVehiculo) {
		this.cveUsoVehiculo = cveUsoVehiculo;
	}
	
}