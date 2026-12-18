package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.Prospecto;

public class DocumentosBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private Prospecto access;
	private CatDocumentos documento;
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
	public CatDocumentos getDocumento() {
		return documento;
	}
	public void setDocumento(CatDocumentos documento) {
		this.documento = documento;
	}
}
