package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class ProspectoOperacionesExt 
{
	private ProspectoOperaciones prosOper = null;

	public ProspectoOperacionesExt(ProspectoOperaciones prosOper)
	{
		this.prosOper = prosOper;
	}
	public ProspectoOperaciones getProsOper() {
		return prosOper;
	}

	public void setProsOper(ProspectoOperaciones prosOper) {
		this.prosOper = prosOper;
	}
	
	public String getFechaEntrada(){
		if(prosOper.getFechaEntrada() == null)
			return "";
		return Parser.shDate(prosOper.getFechaEntrada());
    }
}
