package finanmadrid.comun.dominio.decora;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

import finanmadrid.persistencia.pojo.CatComisionistas;

public class BancaDeco implements DisplaytagColumnDecorator
{
	public Object decorate(Object vo, PageContext ctx, MediaTypeEnum mte) throws DecoratorException {
		if(vo instanceof CatComisionistas)
		{
			CatComisionistas comi = (CatComisionistas) vo;
			if(comi == null || comi.getCatBancos() == null || comi.getCatBancos().getCveBanco() == null || 
				!comi.getCatBancos().getCveBanco().equals("012"))
				return "Interbancario";
			return "Bancomer";
		}
		return "";
	}

}
