package hildebrando.framework.ui.tags;



import javax.servlet.jsp.JspException;
import javax.servlet.jsp.tagext.TagSupport;

/**
 * 
 * @author jesusechn
 */
public class MaskTag extends TagSupport{
	private static final long serialVersionUID = 1L;

	public int doStartTag() throws JspException, SecurityException {
		try{
			String sOut="";
			sOut+="<script type=\"text/javascript\">\n";	    	    	
	    	sOut+="function showMask()\n";
	    	sOut+="	{\n";
	    	sOut+="  startMask(\"Procesando, espere un momento...\",\""+pageContext.getServletContext().getContextPath()+"/images/logo.gif\");\n";
//	    	sOut+="  return;\n";
			sOut+="}\n";			
			sOut+="</script>\n";
			pageContext.getOut().print(sOut);		
		}catch (Exception e) {
			e.printStackTrace();
		}
		return SKIP_BODY;
	}

}
