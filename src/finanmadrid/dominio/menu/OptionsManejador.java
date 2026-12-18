package finanmadrid.dominio.menu;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.SessionManejador;
import finanmadrid.persistencia.ext.dao.RelPerfilObjetosExtDAO;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.RelPerfilObjetos;

public class OptionsManejador  extends SessionManejador {
	private transient final RelPerfilObjetosExtDAO rpoDAO = new RelPerfilObjetosExtDAO();
	
	
	public List<RelPerfilObjetos> mkObsUsr(Long id, List<CatPerfiles> perfiles)
	{
		if(id == null || perfiles == null || perfiles.isEmpty())
			return new ArrayList<RelPerfilObjetos>();
		return rpoDAO.findByPerfiles(id, perfiles);
	}
}
