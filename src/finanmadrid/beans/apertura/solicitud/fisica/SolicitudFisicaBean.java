package finanmadrid.beans.apertura.solicitud.fisica;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;

//@SuppressWarnings("unchecked")
public class SolicitudFisicaBean implements ValueObject 
{	
	private static final long serialVersionUID = 1L;
	private PersonaBean titularBean = new PersonaBean();
	private PersonaBean conyuBean = null;
	
	private List<RefPersonalBean> refPers = new ArrayList<RefPersonalBean>();
	private List<BeneficiarioBean> benes = new ArrayList<BeneficiarioBean>();

	public List<BeneficiarioBean> getBenes() {
		return benes;
	}
	public void setBenes(List<BeneficiarioBean> benes) {
		this.benes = benes;
	}

	public PersonaBean getTitularBean() {
		return titularBean;
	}
	public void setTitularBean(PersonaBean titularBean) {
		this.titularBean = titularBean;
	}
	public PersonaBean getConyuBean() {
		return conyuBean;
	}
	public void setConyuBean(PersonaBean conyuBean) {
		this.conyuBean = conyuBean;
	}
	public List<RefPersonalBean> getRefPers() {
		return refPers;
	}
	public void setRefPers(List<RefPersonalBean> refPers) {
		this.refPers = refPers;
	}
}
