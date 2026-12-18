package finanmadrid.beans.apertura.solicitud.fisica;

import java.util.ArrayList;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

@SuppressWarnings("unchecked")
public class SolicitudOperacionFisicaBean implements ValueObject 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String idProsOper = "";
	private String idPerson = "";
	
	private PersonaBean titularBean = new PersonaBean();
	private PersonaBean conyuBean = null;
	private PersonaBean deposBean = new PersonaBean();
	private DatosPerNiveles prescriptor = new DatosPerNiveles(); 
	
	private OperaBean operBean = new OperaBean();
	private DomiciliaBean domiciliaBean = new DomiciliaBean();
	
	private ArrayList avales = new ArrayList();
	private ArrayList benes = new ArrayList();
	private ArrayList refers = new ArrayList();
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getIdPerson() {
		return idPerson;
	}
	public void setIdPerson(String idPerson) {
		this.idPerson = idPerson;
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
	public PersonaBean getDeposBean() {
		return deposBean;
	}
	public void setDeposBean(PersonaBean deposBean) {
		this.deposBean = deposBean;
	}
	public OperaBean getOperBean() {
		return operBean;
	}
	public void setOperBean(OperaBean operBean) {
		this.operBean = operBean;
	}
	public DomiciliaBean getDomiciliaBean() {
		return domiciliaBean;
	}
	public void setDomiciliaBean(DomiciliaBean domiciliaBean) {
		this.domiciliaBean = domiciliaBean;
	}
	public ArrayList getAvales() {
		return avales;
	}
	public void setAvales(ArrayList avales) {
		this.avales = avales;
	}

	public ArrayList getBenes() {
		return benes;
	}
	public void setBenes(ArrayList benes) {
		this.benes = benes;
	}
	public ArrayList getRefers() {
		return refers;
	}
	public void setRefers(ArrayList refers) {
		this.refers = refers;
	}
	public DatosPerNiveles getPrescriptor() {
		return prescriptor;
	}
	public void setPrescriptor(DatosPerNiveles prescriptor) {
		this.prescriptor = prescriptor;
	}
}
