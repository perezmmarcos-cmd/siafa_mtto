package finanmadrid.persistencia.pojo.cliente;

import java.util.Date;

import finanmadrid.bo.VO.ValueObject;

public class SqlProspectosFisicos implements ValueObject {
	private static final long serialVersionUID = 1L;
	
	private Long idProsFisico;
	private Long cveVivienda;
	private Long cveEdoCivil;
	private Long cveLugNacimiento;
	private Long cveNacionalidad;
	private Long cveGradoEstudios;
	private Long cveProfesion;
	private String sexo;
	private Long dependientes = 0L;
	private String curp;
	private Date inicioLaboral;
	private Date contratoActual;
	private String correo;
	private String cveCargoPublico;
	private String cargoPublico;
	private Long idTipoCartera;
	
	public Long getIdProsFisico() {
		return idProsFisico;
	}
	public void setIdProsFisico(Long idProsFisico) {
		this.idProsFisico = idProsFisico;
	}
	public Long getCveVivienda() {
		return cveVivienda;
	}
	public void setCveVivienda(Long cveVivienda) {
		this.cveVivienda = cveVivienda;
	}
	public Long getCveEdoCivil() {
		return cveEdoCivil;
	}
	public void setCveEdoCivil(Long cveEdoCivil) {
		this.cveEdoCivil = cveEdoCivil;
	}

	public Long getCveLugNacimiento() {
		return cveLugNacimiento;
	}
	public void setCveLugNacimiento(Long cveLugNacimiento) {
		this.cveLugNacimiento = cveLugNacimiento;
	}
	public Long getCveNacionalidad() {
		return cveNacionalidad;
	}
	public void setCveNacionalidad(Long cveNacionalidad) {
		this.cveNacionalidad = cveNacionalidad;
	}
	public Long getCveGradoEstudios() {
		return cveGradoEstudios;
	}
	public void setCveGradoEstudios(Long cveGradoEstudios) {
		this.cveGradoEstudios = cveGradoEstudios;
	}
	public Long getCveProfesion() {
		return cveProfesion;
	}
	public void setCveProfesion(Long cveProfesion) {
		this.cveProfesion = cveProfesion;
	}
	public String getSexo() {
		return sexo;
	}
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}
	public Long getDependientes() {
		return dependientes;
	}
	public void setDependientes(Long dependientes) {
		this.dependientes = dependientes;
	}
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
	}
	public Date getInicioLaboral() {
		return inicioLaboral;
	}
	public void setInicioLaboral(Date inicioLaboral) {
		this.inicioLaboral = inicioLaboral;
	}
	public Date getContratoActual() {
		return contratoActual;
	}
	public void setContratoActual(Date contratoActual) {
		this.contratoActual = contratoActual;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public String getCargoPublico() {
		return cargoPublico;
	}
	public void setCargoPublico(String cargoPublico) {
		this.cargoPublico = cargoPublico;
	}
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}
	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}
	public String getCveCargoPublico() {
		return cveCargoPublico;
	}
	public void setCveCargoPublico(String cveCargoPublico) {
		this.cveCargoPublico = cveCargoPublico;
	}
	
}
