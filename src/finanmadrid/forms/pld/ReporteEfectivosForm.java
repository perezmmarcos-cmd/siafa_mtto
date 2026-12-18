package finanmadrid.forms.pld;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlReporteEfectivos;

public class ReporteEfectivosForm extends BaseForm{
	private static final long serialVersionUID = 1L;

	private String nombre;
	private String paterno;
	private String materno;
	private String contrato;
	
	private Long comboBancos;
	private List<ClaveDescripcion> listaBancos;
	
	private Double importe;
	
	private String fechaFin;
	private String fechaInicio;
	
	private List<SqlReporteEfectivos> listaReporteEfectivos;
	
	public List<SqlReporteEfectivos> getListaReporteEfectivos() {
		return listaReporteEfectivos;
	}
	public void setListaReporteEfectivos(
			List<SqlReporteEfectivos> listaReporteEfectivos) {
		this.listaReporteEfectivos = listaReporteEfectivos;
	}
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
	public Long getComboBancos() {
		return comboBancos;
	}
	public void setComboBancos(Long comboBancos) {
		this.comboBancos = comboBancos;
	}
	public List<ClaveDescripcion> getListaBancos() {
		return listaBancos;
	}
	public void setListaBancos(List<ClaveDescripcion> listaBancos) {
		this.listaBancos = listaBancos;
	}
	public Double getImporte() {
		return importe;
	}
	public void setImporte(Double importe) {
		this.importe = importe;
	}
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	public String getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	
	
}