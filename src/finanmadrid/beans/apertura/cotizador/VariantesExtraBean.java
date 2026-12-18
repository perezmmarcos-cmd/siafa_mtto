package finanmadrid.beans.apertura.cotizador;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.VariantesExtra;

public class VariantesExtraBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private VariantesExtra var = null;
	private boolean save = false;
	
	public VariantesExtra getVar() {
		return var;
	}
	public void setVar(VariantesExtra var) {
		this.var = var;
	}
	public boolean isSave() {
		return save;
	}
	public void setSave(boolean save) {
		this.save = save;
	}	
}
