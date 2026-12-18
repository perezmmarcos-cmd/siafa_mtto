package hildebrando.framework.util.remote;

import finanmadrid.dominio.apertura.cotizador.CotizadorManejador;

public class RBancoBean {
	
	public String prexBank(int idBank) {
		
		CotizadorManejador handler = new CotizadorManejador();
		return handler.prexBank(new Long(idBank));
	}
}
