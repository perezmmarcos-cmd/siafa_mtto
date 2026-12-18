package finanmadrid.comun.dominio.decora;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

import finanmadrid.comun.dominio.Str;

public class ImpColumnDecorator implements DisplaytagColumnDecorator 
{
	public Object decorate(Object vo, PageContext pctx, MediaTypeEnum mte) throws DecoratorException 
	{
		return Str.toMoneda(vo + "");
	}

}
