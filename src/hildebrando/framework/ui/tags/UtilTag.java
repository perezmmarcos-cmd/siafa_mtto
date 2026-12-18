package hildebrando.framework.ui.tags;

import java.util.List;

import finanmadrid.comun.dominio.Resources;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.AdminUsrService;
import finanmadrid.dominio.menu.OptionsManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.RelPerfilObjetos;

public class UtilTag 
{
	private AdminUsrService adminUsrManejador;// = new AdminUsrManejador();	
	/**
	 * This method crosses the list of buttons allowed,
	 * if one element matches with the id of this button,
	 * or has a default allowed then it
	 * will be displayed.
	 */
	public boolean isAllowed(CatUsuarios usuario, Long pageID,String key)throws FinanMadridException
	{
		
		OptionsManejador shand = new OptionsManejador();
		List<RelPerfilObjetos> buttonsAllowed = shand.mkObsUsr(pageID, adminUsrManejador.mkPersUser(usuario));
		if( buttonsAllowed != null && ! buttonsAllowed.isEmpty() ) {			
			//We must review the id of the button to determine if it will be displayed
			for( RelPerfilObjetos btn : buttonsAllowed){                                                                                                               
				//RelPerfilObjetos temp = (RelPerfilObjetos)iter.next();
				if( key.trim().equals(btn.getId().getCatObjetos().getId().getCveObjeto().toString()) ){	
				   return true;					
				}
			}
		}
		return false;
	}
	
	/**
	 * 
	 * @param key
	 * @return
	 */
	 public static String getKeyId(String key)
	    {
	        if(key != null)
	            return Resources.resource.getString(key);
	        else
	            return null;
	    }
	 /**
	  * 
	  * @param pageId
	  * @return
	  */
	 public static Long getPageId(String pageId)
	    {
	        if(pageId != null)
	            return Parser.mkLong(Resources.resource.getString(pageId));
	        else
	            return null;
	    }

	public AdminUsrService getAdminUsrManejador() {
		return adminUsrManejador;
	}

	public void setAdminUsrManejador(AdminUsrService adminUsrManejador) {
		this.adminUsrManejador = adminUsrManejador;
	}

}
