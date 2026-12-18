package finanmadrid.beans.apertura.solicitud.fisica;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.ext.pojo.DomiciliosExt;
import finanmadrid.persistencia.ext.pojo.RefPersonalesExt;
import finanmadrid.persistencia.ext.pojo.TelefonosExt;

public class RefPersonalBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private PersonaBean persona = null;
	private DomiciliosExt dom = new DomiciliosExt();
	private TelefonosExt tel = new TelefonosExt();
	private RefPersonalesExt refer = new RefPersonalesExt();
	public PersonaBean getPersona() {
		return persona;
	}
	public void setPersona(PersonaBean persona) {
		this.persona = persona;
	}
	public DomiciliosExt getDom() {
		return dom;
	}
	public void setDom(DomiciliosExt dom) {
		this.dom = dom;
	}
	public TelefonosExt getTel() {
		return tel;
	}
	public void setTel(TelefonosExt tel) {
		this.tel = tel;
	}
	public RefPersonalesExt getRefer() {
		return refer;
	}
	public void setRefer(RefPersonalesExt refer) {
		this.refer = refer;
	}
}
