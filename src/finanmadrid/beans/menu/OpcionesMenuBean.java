package finanmadrid.beans.menu;

import finanmadrid.bo.VO.ValueObject;

public class OpcionesMenuBean implements ValueObject //PantallaBean
{	
	private static final long serialVersionUID = 1L;
	private String desc = null;	
	private String target = null;
	private String id;
	
	public OpcionesMenuBean(Long id, String target, String desc) {
		super();
		this.desc = desc;
		this.target = target;
		this.id = id.toString();
	}
	
	public OpcionesMenuBean(String id, String target, String desc) {
		super();
		this.desc = desc;
		this.target = target;
		this.id = id;
	}
	
	
	public OpcionesMenuBean() {
		super();
	}


	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
	public String getTarget() {
		return target;
	}
	public void setTarget(String target) {
		this.target = target;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
		
	@Override
	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof OpcionesMenuBean))
			return false;
		OpcionesMenuBean castOther = (OpcionesMenuBean) other;

		return ((this.getDesc() == castOther.getDesc()) || (this.getDesc() != null
				&& castOther.getDesc() != null && this.getDesc().equals(castOther.getDesc())))
				&& ((this.getId() == castOther.getId()) || (this.getId() != null && castOther.getId() != null && this.getId().equals(castOther.getId())))
				&& ((this.getTarget() == castOther.getTarget()) || (this.getTarget() != null && castOther.getTarget() != null && this.getTarget().equals(castOther.getTarget())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getDesc() == null ? 0 : this.getDesc().hashCode());
		result = 37 * result
				+ (getId() == null ? 0 : this.getId().hashCode());
		result = 37 * result
				+ (getTarget() == null ? 0 : this.getTarget().hashCode());
		return result;
	}
}
