package finanmadrid.beans.cobranza;

import finanmadrid.persistencia.pojo.SqlDetalle;

public class VehiculosRetiradosBean {
	
	private String nombre;
	private String paterno;
	private String materno;
	private String contrato;
	
	//puentes
	private SqlDetalle detalleCobros;
	
	public SqlDetalle getDetalleCobros() {
		return detalleCobros;
	}

	public void setDetalleCobros(SqlDetalle detalleCobros) {
		this.detalleCobros = detalleCobros;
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
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	
	
	

}
