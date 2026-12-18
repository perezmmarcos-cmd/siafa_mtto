package finanmadrid.comun.dominio.decora;

import java.util.Date;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

import finanmadrid.comun.dominio.parser.Parser;

public class ExigeColumnDecora implements DisplaytagColumnDecorator 
{
	public Object decorate(Object vo, PageContext pctx, MediaTypeEnum mte) throws DecoratorException 
	{
		Date date = AmortizaDeco.getExige(vo); 
		if(date != null)
		{
			return Parser.shDate(date);
		}
		return "";
	}
}
