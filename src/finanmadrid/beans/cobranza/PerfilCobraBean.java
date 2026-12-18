package finanmadrid.beans.cobranza;

import java.util.List;

public class PerfilCobraBean 
{
	private List<PerfilCobradorBean> cobras;
	//private EmpresasCartera cartera;
	//private CatPerfiles perfil;	

	public List<PerfilCobradorBean> getCobras() {
		return cobras;
	}

	public void setCobras(List<PerfilCobradorBean> cobras) {
		this.cobras = cobras;
	}
}
