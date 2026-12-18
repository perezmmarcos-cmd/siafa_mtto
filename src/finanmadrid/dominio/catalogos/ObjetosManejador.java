package finanmadrid.dominio.catalogos;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.catalogos.CatPerfilesForm;
import finanmadrid.persistencia.pojo.CatModulos;
import finanmadrid.persistencia.pojo.CatModulosId;
import finanmadrid.persistencia.pojo.CatSistemas;

public class ObjetosManejador extends Manejador {
	
	private CatalogosManejador cat = new CatalogosManejador();
	
	public void cargaObjetos(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		forma.setLstSistema(cat.lstSistemas());
		if (!Parser.isCad(forma.getCboSistema()))
			return;
		else
			forma.setLstModulo(cat.lstModulo(new CatModulos(new CatModulosId(null,
					new CatSistemas(Parser.mkLong(forma.getCboSistema()),null)),null)));
		if (!Parser.isCad(forma.getCboModulo()))
			return;
		else
			forma.setLstPantalla(cat.lstPantbyPropertyIn(Parser.mkLong(forma.getCboModulo())));
		if (!Parser.isCad(forma.getCboPantalla()))
			return;
		else
			forma.setLstObjeto(cat.lstObjbyPropertyIn(Parser.mkLong(forma.getCboPantalla())));
	}

}
