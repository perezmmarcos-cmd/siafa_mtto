package finanmadrid.beans.menu;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.CatObjetos;
import finanmadrid.persistencia.pojo.CatOpcionesDash;

public class DashBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private CatObjetos object;
	private CatOpcionesDash dash;
	
	public CatObjetos getObject() {
		return object;
	}
	public void setObject(CatObjetos object) {
		this.object = object;
	}
	public CatOpcionesDash getDash() {
		return dash;
	}
	public void setDash(CatOpcionesDash dash) {
		this.dash = dash;
	}
	@Override
	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof DashBean))
			return false;
		DashBean castOther = (DashBean) other;

		return ((this.getObject().getId() == castOther.getObject().getId()) || (this.getObject().getId() != null
				&& castOther.getObject().getId() != null && this.getObject().getId().equals(castOther.getObject().getId())))
				&& ((this.getDash().getIdDash() == castOther.getDash().getIdDash()) || (this.getDash().getIdDash() != null && castOther.getDash().getIdDash() != null && this.getDash().getIdDash().equals(castOther.getDash().getIdDash())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getObject().getId() == null ? 0 : this.getObject().getId().hashCode());
		result = 37 * result
				+ (getDash().getIdDash() == null ? 0 : this.getDash().getIdDash().hashCode());
		return result;
	}
}
