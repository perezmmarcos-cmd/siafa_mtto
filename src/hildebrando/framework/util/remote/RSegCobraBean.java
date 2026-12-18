package hildebrando.framework.util.remote;

import finanmadrid.dominio.cobranza.RefCobranzaManejador;

public class RSegCobraBean 
{
	public String[] datosRefCobra(int idProsOper, int idrc)
	{
		RefCobranzaManejador handler = new RefCobranzaManejador();
		return handler.getRefCobra(new Long(idProsOper), new Long(idrc));
	}

	public String[] datosDomRefCobra(int idProsOper, int idrc)
	{
		RefCobranzaManejador handler = new RefCobranzaManejador();
		return handler.getDomRefCobra(new Long(idProsOper), new Long(idrc));
	}
	
	public String[] datosTelRefCobra(int idProsOper, int idrc)
	{
		RefCobranzaManejador handler = new RefCobranzaManejador();
		return handler.getTelRefCobra(new Long(idProsOper), new Long(idrc));
	}
}
