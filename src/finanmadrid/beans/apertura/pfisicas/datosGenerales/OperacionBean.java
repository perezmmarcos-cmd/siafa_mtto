package finanmadrid.beans.apertura.pfisicas.datosGenerales;

import java.util.Map;

import finanmadrid.beans.solicitud.DomicilioBean;
import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.constantes.AperturaConstantes.TipoDomicilio;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.forms.apertura.pfisicas.DatosGeneralesTitularForm;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class OperacionBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private ProspectoOperaciones prosOper = null;
	private Fisicas fisica = null;
	private ProspectoFisicoBean prosFisBean = null;
	private DatosGeneralesTitularForm bean = null;
	private Map <TipoDomicilio,DomicilioBean> domicilios;
	private Map<TipoTelefono,TelefonoBean> telefonos;
	
	
	public Map <TipoDomicilio,DomicilioBean> getDomicilios() {
		return domicilios;
	}
	public void setDomicilios(Map <TipoDomicilio,DomicilioBean> domicilios) {
		this.domicilios = domicilios;
	}
	
	public Map<TipoTelefono,TelefonoBean> getTelefonos() {
		return telefonos;
	}
	public void setTelefonos(Map<TipoTelefono,TelefonoBean> telefonos) {
		this.telefonos = telefonos;
	}
	
	public Fisicas getFisica() {
		return fisica;
	}
	public void setFisica(Fisicas fisica) {
		this.fisica = fisica;
	}
	public ProspectoFisicoBean getProsFisBean() {
		return prosFisBean;
	}
	public void setProsFisBean(ProspectoFisicoBean prosFisBean) {
		this.prosFisBean = prosFisBean;
	}
	public ProspectoOperaciones getProsOper() {
		return prosOper;
	}
	public void setProsOper(ProspectoOperaciones prosOper) {
		this.prosOper = prosOper;
	}
	public DatosGeneralesTitularForm getBean() {
		return bean;
	}
	public void setBean(DatosGeneralesTitularForm bean) {
		this.bean = bean;
	}
}
