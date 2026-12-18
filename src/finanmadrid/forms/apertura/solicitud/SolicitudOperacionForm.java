package finanmadrid.forms.apertura.solicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.apertura.solicitud.DomiciliaBean;
import finanmadrid.beans.apertura.solicitud.OperaBean;
import finanmadrid.beans.apertura.solicitud.fisica.PersonaBean;
import finanmadrid.beans.apertura.solicitud.fisica.SolicitudFisicaBean;
import finanmadrid.beans.apertura.solicitud.moral.SolicitudMoralBean;
import finanmadrid.beans.solicitud.NivelesBean;
import finanmadrid.forms.apertura.AperturaBaseForm;

@SuppressWarnings("unchecked")
public class SolicitudOperacionForm extends AperturaBaseForm 
{	
	private static final long serialVersionUID = 1L;
	
	private SolicitudFisicaBean solFisBean = null;
	private SolicitudMoralBean solMorBean = null;
	private PersonaBean deposBean = new PersonaBean();
	private OperaBean operBean = new OperaBean();
	private DomiciliaBean domiciliaBean = new DomiciliaBean();
	private NivelesBean niveles = new NivelesBean(); 
	private List avales = new ArrayList();
	
	public SolicitudFisicaBean getSolFisBean() {
		return solFisBean;
	}
	public void setSolFisBean(SolicitudFisicaBean solFisBean) {
		this.solFisBean = solFisBean;
	}
	public SolicitudMoralBean getSolMorBean() {
		return solMorBean;
	}
	public void setSolMorBean(SolicitudMoralBean solMorBean) {
		this.solMorBean = solMorBean;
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
	public NivelesBean getNiveles() {
		return niveles;
	}
	public void setNiveles(NivelesBean niveles) {
		this.niveles = niveles;
	}
	public List getAvales() {
		return avales;
	}
	public void setAvales(List avales) {
		this.avales = avales;
	}
	
}
