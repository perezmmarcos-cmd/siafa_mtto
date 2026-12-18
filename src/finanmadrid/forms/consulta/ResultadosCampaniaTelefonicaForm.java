package finanmadrid.forms.consulta;

import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlResultadoCampaniaTelefonica;

public class ResultadosCampaniaTelefonicaForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	
	private String nombre;
	private String paterno;
	private String materno;
	
	private String contrato;
	private String fechaInicio;
	private String fechaFin;
	
	private List<SqlResultadoCampaniaTelefonica> sqlResultado;

	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	public List<SqlResultadoCampaniaTelefonica> getSqlResultado() {
		return sqlResultado;
	}
	public void setSqlResultado(List<SqlResultadoCampaniaTelefonica> sqlResultado) {
		this.sqlResultado = sqlResultado;
	}
	
}
