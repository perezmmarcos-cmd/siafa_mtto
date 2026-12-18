package finanmadrid.beans.apertura.pfisicas.infLaboral;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.ProspectosFisicos;

public class InfLaboralBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	private ProspectosFisicos pFis = new ProspectosFisicos();
	private List<EmpleoBean> empleos = new ArrayList<EmpleoBean>();

	public List<EmpleoBean> getEmpleos() {
		return empleos;
	}

	public void setEmpleos(List<EmpleoBean> empleos) {
		this.empleos = empleos;
	}

	public ProspectosFisicos getPFis() {
		return pFis;
	}

	public void setPFis(ProspectosFisicos fis) {
		pFis = fis;
	}
}
