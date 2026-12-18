package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatRangoEmpleados  implements Serializable{
	private Long   idCatRangoEmpleados;
	private String descripcionRango; 
	private String identificadorRango;
	
	public FmatfTCatRangoEmpleados() {
	}
	
	public FmatfTCatRangoEmpleados(Long idCatRangoEmpleados) {
		this.idCatRangoEmpleados = idCatRangoEmpleados;
	}
	
	public FmatfTCatRangoEmpleados(Long idCatRangoEmpleados,
			String descripcionRango, String identificadorRango) {
		this.idCatRangoEmpleados = idCatRangoEmpleados;
		this.descripcionRango = descripcionRango;
		this.identificadorRango = identificadorRango;
	}

	public Long getIdCatRangoEmpleados() {
		return idCatRangoEmpleados;
	}

	public void setIdCatRangoEmpleados(Long idCatRangoEmpleados) {
		this.idCatRangoEmpleados = idCatRangoEmpleados;
	}

	public String getDescripcionRango() {
		return descripcionRango;
	}

	public void setDescripcionRango(String descripcionRango) {
		this.descripcionRango = descripcionRango;
	}

	public String getIdentificadorRango() {
		return identificadorRango;
	}

	public void setIdentificadorRango(String identificadorRango) {
		this.identificadorRango = identificadorRango;
	}
	
	
}
