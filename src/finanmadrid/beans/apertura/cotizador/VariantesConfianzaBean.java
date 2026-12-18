package finanmadrid.beans.apertura.cotizador;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.VariantesConfianza;

public class VariantesConfianzaBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private VariantesConfianza var = null;
	private boolean save = false;
	
	public VariantesConfianza getVar() {
		return var;
	}
	public void setVar(VariantesConfianza var) {
		this.var = var;
	}
	public boolean isSave() {
		return save;
	}
	public void setSave(boolean save) {
		this.save = save;
	}
}
