package hildebrando.framework.util.remote;

import finanmadrid.dominio.procesos.cobros.GeneraDomiciliadoManejador;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class RDomBean extends SessionDWR
{
	/**
	 * metodo remoto para generar la domicialiacion
	 * @param cade
	 * @param user
	 * @return
	 */
	public String[] genDom(String cade[][], String idBanco) {
		String[] dom =null;
		try {
			GeneraDomiciliadoManejador handler = new GeneraDomiciliadoManejador();
			System.out.print("metodo remoto **************  id Banco dom :: " + idBanco);
			dom = handler.genRDom(cade,idBanco, (CatUsuarios)getSession("ctUsr"));	
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dom;
	}
}
