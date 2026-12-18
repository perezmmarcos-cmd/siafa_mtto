package hildebrando.framework.ui.tags;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.BodyContent;
import javax.servlet.jsp.tagext.BodyTagSupport;

import finanmadrid.comun.dominio.Str;

public class ParserCurrencyTag extends BodyTagSupport
{
	private static final long serialVersionUID = 1L;

	public int doAfterBody() throws JspException
	{
		try{
			BodyContent body = getBodyContent();
			String sbody = body.getString();
			JspWriter writer = body.getEnclosingWriter();
			writer.print(Str.toMoneda(sbody));
		}catch(Exception e){
			throw new JspException("Error:" + e.getMessage());
		}
		return SKIP_BODY;
	}
}
