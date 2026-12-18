package finanmadrid.beans.apertura.solicitud.moral;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;

public class SolicitudMoralBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;

	private MoralBean titular = null;
	
	private List<RefComercialBean> refComer = new ArrayList<RefComercialBean>();
	public MoralBean getTitular() {
		return titular;
	}
	public void setTitular(MoralBean titular) {
		this.titular = titular;
	}
	public List<RefComercialBean> getRefComer() {
		return refComer;
	}
	public void setRefComer(List<RefComercialBean> refComer) {
		this.refComer = refComer;
	}
}
