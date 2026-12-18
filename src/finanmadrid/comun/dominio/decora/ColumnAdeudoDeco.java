package finanmadrid.comun.dominio.decora;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.pojo.DetalleCartera;

public class ColumnAdeudoDeco implements DisplaytagColumnDecorator 
{
	public Object decorate(Object vo, PageContext pctx, MediaTypeEnum mte) throws DecoratorException 
	{
		double valor = 0;
		if(vo != null && vo instanceof DetalleCartera)
		{
			valor = ((DetalleCartera)vo).getMonto(); 
		}
		return Str.toMoneda(valor);
	}

}
