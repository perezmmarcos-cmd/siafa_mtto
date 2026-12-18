package finanmadrid.comun.dominio.decora;

import java.util.HashMap;

import finanmadrid.persistencia.pojo.VwStatCobranzaCom;

public class StatCobraDeco 
{
	public static short getColCarte(HashMap<Short, Short> karteVColumn, VwStatCobranzaCom stc)
	{
		return karteVColumn.get(stc.getId().getCartera().getIdCartera());
	}	
}
