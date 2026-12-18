package finanmadrid.beans.apertura;

import java.util.ArrayList;

import finanmadrid.bo.VO.ValueObject;

@SuppressWarnings("unchecked")
public class DocumentosBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private String idProsOper = null;
	private String idPersona = null;
	private ArrayList fisDoc = null;
	private ArrayList morDoc = null;
	
	public String getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(String idPersona) {
		this.idPersona = idPersona;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public ArrayList getFisDoc() {
		return fisDoc;
	}
	public void setFisDoc(ArrayList fisDoc) {
		this.fisDoc = fisDoc;
	}
	public ArrayList getMorDoc() {
		return morDoc;
	}
	public void setMorDoc(ArrayList morDoc) {
		this.morDoc = morDoc;
	}
}
