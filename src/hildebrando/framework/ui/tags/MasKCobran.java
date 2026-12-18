package hildebrando.framework.ui.tags;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.tagext.TagSupport;

public class MasKCobran extends TagSupport{
	private static final long serialVersionUID = 1L;

	public int doStartTag() throws JspException, SecurityException {
		try{
			String sOut="<div id=\"divMascara\" style=\"width:100%; height:170%; z-index: 20001;position: absolute; top:0; left:0;right:0;text-align:center;opacity:0.5;filter:alpha(opacity=50); background-color: #000000;\">"+
			"<table width=\"100%\" height=\"100%\" border=\"0\" cellpadding=\"0\" cellspacing=\"0\">"+
                 " <tr>"+                 		
                        "<td valign=\"middle\" align=\"center\">"+
                             "<table border=\"0\" cellpadding=\"0\" cellspacing=\"0\">"+
                                   "<tr><td align=\"left:10em\"><img src=\"" + pageContext.getServletContext().getContextPath() + "/images/Ventana_procesando.gif\"></td></tr>"+
                                   "<tr><td align=\"left:10em\"><font class=\"textSub\">Cargando página...</font></td></tr>"+
                             "</table>"+
                        "</td>"+
                  "</tr>"+
            "</table>"+
      "</div>";		
		pageContext.getOut().print(sOut);		
		}catch (Exception e) {
			e.printStackTrace();
		}
		return SKIP_BODY;
	}
}