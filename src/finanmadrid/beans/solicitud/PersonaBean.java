package finanmadrid.beans.solicitud;

import java.util.List;

import finanmadrid.beans.solicitud.fisica.FisicaBean;
import finanmadrid.beans.solicitud.moral.MoralBean;
import finanmadrid.bo.VO.ValueObject;

@SuppressWarnings("unchecked")
public class PersonaBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private FisicaBean fisiBean;
	private MoralBean moraBean;
	private List domicilios;
	private List telefonos;
	private List refBancarias;    
	public Long getIdPersona()
	{
		if(fisiBean != null)
			return fisiBean.getFisica().getIdPersona();
		if(moraBean != null)
			return moraBean.getMoral().getIdPersona();
		return null;
	}
	public List getDomicilios() {
		return domicilios;
	}
	public void setDomicilios(List domicilios) {
		this.domicilios = domicilios;
	}
	public List getTelefonos() {
		return telefonos;
	}
	public void setTelefonos(List telefonos) {
		this.telefonos = telefonos;
	}
	public FisicaBean getFisiBean() {
		return fisiBean;
	}
	public void setFisiBean(FisicaBean fisiBean) {
		this.fisiBean = fisiBean;
	}
	public MoralBean getMoraBean() {
		return moraBean;
	}
	public void setMoraBean(MoralBean moraBean) {
		this.moraBean = moraBean;
	}
	public List getRefBancarias() {
		return refBancarias;
	}
	public void setRefBancarias(List refBancarias) {
		this.refBancarias = refBancarias;
	}

}
