package finanmadrid.forms.solicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.solicitud.DatosCancelacionBean;
import finanmadrid.forms.reportes.ReportesSiafaForm;

public class CancelacionSolicitudesForm extends ReportesSiafaForm{  
	private static final long serialVersionUID = -1747614232261916803L;
	List <DatosCancelacionBean> listaSolicitudes = new ArrayList<DatosCancelacionBean>();
	String checkbox;
	private String numReg;
	private String messageGral;
	private String diasImpreso;
	private String mesesAprobado;
	private String mesesParcial;
	private String visible;
	
	public String getMessageGral() {
		return messageGral;
	}
	public void setMessageGral(String messageGral) {
		this.messageGral = messageGral;
	}
	public String getNumReg() {
		return numReg;
	}
	public void setNumReg(String numReg) {
		this.numReg = numReg;
	}
	public String getCheckbox() {
		return checkbox;
	}
	public void setCheckbox(String checkbox) {
		this.checkbox = checkbox;
	}
	public List<DatosCancelacionBean> getListaSolicitudes() {
		return listaSolicitudes;
	}
	public void setListaSolicitudes(List<DatosCancelacionBean> listaSolicitudes) {
		this.listaSolicitudes = listaSolicitudes;
	}
	public String getDiasImpreso() {
		return diasImpreso;
	}
	public void setDiasImpreso(String diasImpreso) {
		this.diasImpreso = diasImpreso;
	}
	public String getMesesAprobado() {
		return mesesAprobado;
	}
	public void setMesesAprobado(String mesesAprobado) {
		this.mesesAprobado = mesesAprobado;
	}
	public String getMesesParcial() {
		return mesesParcial;
	}
	public void setMesesParcial(String mesesParcial) {
		this.mesesParcial = mesesParcial;
	}
	public String getVisible() {
		return visible;
	}
	public void setVisible(String visible) {
		this.visible = visible;
	}
	
	
}
