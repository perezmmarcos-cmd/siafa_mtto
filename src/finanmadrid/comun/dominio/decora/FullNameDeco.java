package finanmadrid.comun.dominio.decora;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

import finanmadrid.beans.apertura.Personable;
import finanmadrid.comun.dominio.Decora;

public class FullNameDeco implements DisplaytagColumnDecorator
{

	public Object decorate(Object vo, PageContext ctx, MediaTypeEnum mte) throws DecoratorException 
	{
		if(vo instanceof Personable)
		{
			return Decora.getFullName((Personable)vo);
		}
		return "";
	}

}
