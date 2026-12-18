package finanmadrid.beans.apertura;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.apertura.documentos.DocumentosForm;

@SuppressWarnings("unchecked")
public class DepositarioBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private List optDep = new ArrayList();
	private Long idDepos = null;
	private DocumentosForm doc = null;
	
	public List getOptDep() {
		return optDep;
	}
	public void setOptDep(List optDep) {
		this.optDep = optDep;
	}
	public Long getIdDepos() {
		return idDepos;
	}
	public void setIdDepos(Long idDepos) {
		this.idDepos = idDepos;
	}
	public DocumentosForm getDoc() {
		return doc;
	}
	public void setDoc(DocumentosForm doc) {
		this.doc = doc;
	}
}
