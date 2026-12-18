package finanmadrid.forms.reportes.comerciales;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.SqlRptSolicitudesComercial;

@SuppressWarnings("serial")
public class RptSolicitudesComercialForm extends ReportesSiafaForm{

	private String fechaEntradaInicial;
	private String fechaEntradaFinal;
	private String fechaActivacionInicial;
	private String fechaActivacionFinal;
	private String fechaFirmaInicial;
	private String fechaFirmaFinal;
	private Long   comboEstatus;
	
	private List<ClaveDescripcion> listaEstatus = new ArrayList<ClaveDescripcion>();
	private List<SqlRptSolicitudesComercial> listaSolicitudesComercial = new ArrayList<SqlRptSolicitudesComercial>();
	
	{
		setNombreSubPantalla("Solicitudes Comerciales");
	}
	
	public Long getComboEstatus() {
		return comboEstatus;
	}

	public void setComboEstatus(Long comboEstatus) {
		this.comboEstatus = comboEstatus;
	}

	public List<ClaveDescripcion> getListaEstatus() {
		if(listaEstatus==null){
			listaEstatus = new ArrayList<ClaveDescripcion>();
		}
		return listaEstatus;
	}

	public void setListaEstatus(List<ClaveDescripcion> listaEstatus) {
		this.listaEstatus = listaEstatus;
	}

	public String getFechaEntradaInicial() {
		return fechaEntradaInicial;
	}

	public void setFechaEntradaInicial(String fechaEntradaInicial) {
		this.fechaEntradaInicial = fechaEntradaInicial;
	}

	public String getFechaEntradaFinal() {
		return fechaEntradaFinal;
	}

	public void setFechaEntradaFinal(String fechaEntradaFinal) {
		this.fechaEntradaFinal = fechaEntradaFinal;
	}

	public String getFechaActivacionInicial() {
		return fechaActivacionInicial;
	}

	public void setFechaActivacionInicial(String fechaActivacionInicial) {
		this.fechaActivacionInicial = fechaActivacionInicial;
	}

	public String getFechaActivacionFinal() {
		return fechaActivacionFinal;
	}

	public void setFechaActivacionFinal(String fechaActivacionFinal) {
		this.fechaActivacionFinal = fechaActivacionFinal;
	}

	public String getFechaFirmaInicial() {
		return fechaFirmaInicial;
	}

	public void setFechaFirmaInicial(String fechaFirmaInicial) {
		this.fechaFirmaInicial = fechaFirmaInicial;
	}

	public String getFechaFirmaFinal() {
		return fechaFirmaFinal;
	}

	public void setFechaFirmaFinal(String fechaFirmaFinal) {
		this.fechaFirmaFinal = fechaFirmaFinal;
	}

	public List<SqlRptSolicitudesComercial> getListaSolicitudesComercial() {
		if(listaSolicitudesComercial==null){
			listaSolicitudesComercial = new ArrayList<SqlRptSolicitudesComercial>();
		}
		return listaSolicitudesComercial;
	}

	public void setListaSolicitudesComercial(
			List<SqlRptSolicitudesComercial> listaSolicitudesComercial) {
		this.listaSolicitudesComercial = listaSolicitudesComercial;
	}

	
}
