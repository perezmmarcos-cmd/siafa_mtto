package finanmadrid.comun.dominio.decora;

import java.util.Date;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

import finanmadrid.comun.dominio.parser.Parser;

public class FechaColDeco implements DisplaytagColumnDecorator 
{
	public Object decorate(Object vo, PageContext pctx, MediaTypeEnum mte) throws DecoratorException 
	{
		 
		if(vo != null)
		{
			return Parser.shDate((Date)vo);
		}
		return "";
	}
}
