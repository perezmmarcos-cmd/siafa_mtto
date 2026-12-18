package finanmadrid.forms.pld;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;

public class RptResultConfidForm extends ReporteConfidencialForm{
	private static final long serialVersionUID = 1L;
	
	private String tipoReporteTxt;
	private String inusualidadPrincipalTxt;
	private String dictamenResultTxt;
	
	private String dictamen;
	private Long   comboEstatus;
	private List<ClaveDescripcion> estatusList;
	
	public String getDictamenResultTxt() {
		return dictamenResultTxt;
	}
	public void setDictamenResultTxt(String dictamenResultTxt) {
		this.dictamenResultTxt = dictamenResultTxt;
	}
	public String getTipoReporteTxt() {
		return tipoReporteTxt;
	}
	public void setTipoReporteTxt(String tipoReporteTxt) {
		this.tipoReporteTxt = tipoReporteTxt;
	}
	public String getInusualidadPrincipalTxt() {
		return inusualidadPrincipalTxt;
	}
	public void setInusualidadPrincipalTxt(String inusualidadPrincipalTxt) {
		this.inusualidadPrincipalTxt = inusualidadPrincipalTxt;
	}
	public String getDictamen() {
		return dictamen;
	}
	public void setDictamen(String dictamen) {
		this.dictamen = dictamen;
	}
	public Long getComboEstatus() {
		return comboEstatus;
	}
	public void setComboEstatus(Long comboEstatus) {
		this.comboEstatus = comboEstatus;
	}
	public List<ClaveDescripcion> getEstatusList() {
		 if(estatusList == null){
			 estatusList = new ArrayList<ClaveDescripcion>();
		 }
	
		return estatusList;
	}
	public void setEstatusList(List<ClaveDescripcion> estatusList) {
		this.estatusList = estatusList;
	}

}
