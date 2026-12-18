package finanmadrid.comun.dominio.decora;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

import finanmadrid.beans.comision.PagoComisionBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.PagoComisiones;

public class PagoComDeco implements DisplaytagColumnDecorator
{
	public Object decorate(Object vo, PageContext ctx, MediaTypeEnum mte) throws DecoratorException 
	{
		if(vo instanceof PagoComisiones)
		{
			PagoComisionBean pago = new PagoComisionBean();
			pago.setPagoComisiones((PagoComisiones)vo);
			return Parser.toFmtMoneda(pago.getImporte());
		}
		return Parser.toFmtMoneda(0);
	}

}
