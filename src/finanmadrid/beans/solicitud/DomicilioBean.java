package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Prospecto;


public class DomicilioBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private boolean saved = false;
	private Prospecto access = null;
	private Domicilios domicilio = null;
	
	public Domicilios getDom() {
		if (domicilio == null){
			domicilio = new Domicilios();
		}
		return domicilio;
	}
	public void setDom(Domicilios dom) {
		this.domicilio = dom;
	}
	public Prospecto getPDom() {
		return access;
	}
	public void setPDom(Prospecto dom) {
		access = dom;
	}
	public boolean isSaved() {
		return saved;
	}
	public void setSaved(boolean saved) {
		this.saved = saved;
	}

}
