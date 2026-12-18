package finanmadrid.forms.reportes.contabilidad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranzaResumen;

@SuppressWarnings("serial")
public class ReporteCobranzaSemForm extends ReportesSiafaForm {
	
	private String msj = "";
	private String fechaInicio;
	private String fechaFin;
	private List<ReporteCobranzaResumen> elementList = new ArrayList<ReporteCobranzaResumen>();
	
	{
		setNombreSubPantalla("Cobranza Semanal");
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

	public String getMsj() {
		return msj;
	}

	public void setMsj(String msj) {
		this.msj = msj;
	}

	public List<ReporteCobranzaResumen> getElementList() {
		return elementList;
	}

	public void setElementList(List<ReporteCobranzaResumen> elementList) {
		this.elementList = elementList;
	}
}
