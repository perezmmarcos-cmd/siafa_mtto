package finanmadrid.beans.apertura.pfisicas.datosGenerales;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.RefPersonales;

public class RefPersonalAccesorioBean implements ValueObject {
	private static final long serialVersionUID = 1L;
	private boolean saved = false;
	private Prospecto prospecto = null;
	private RefPersonales referenciaPersonal = null;

	public Prospecto getProspecto() {
		if (prospecto == null) {
			prospecto = new Prospecto(null, "S");
		}
		return prospecto;
	}

	public void setProspecto(Prospecto prospecto) {
		this.prospecto = prospecto;
	}

	public RefPersonales getReferenciaPersonal() {
		if (referenciaPersonal == null) {
			referenciaPersonal = new RefPersonales();
		}
		return referenciaPersonal;
	}

	public void setReferenciaPersonal(RefPersonales referenciaPersonal) {
		this.referenciaPersonal = referenciaPersonal;
	}

	public boolean isSaved() {
		return saved;
	}

	public void setSaved(boolean saved) {
		this.saved = saved;
	}
}
