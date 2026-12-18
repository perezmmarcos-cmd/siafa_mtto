package hildebrando.framework.ui.tags;

import java.io.IOException;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.BodyContent;
import javax.servlet.jsp.tagext.BodyTagSupport;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class ModuloTag extends BodyTagSupport 
{
	private static final long serialVersionUID = 1L;
	/** property declaration for tag attribute: numeroveces.
*
*/
	private UtilTag ut;
	private String key;
	private String page;
    public ModuloTag() {
    	super();
    }
    
    public void writeTagBodyContent(JspWriter out, BodyContent bodyContent) throws IOException, FinanMadridException 
    {
    	if ( key == null){													
    		bodyContent.writeOut(out);
		}else{
			CatUsuarios usuario = (CatUsuarios)pageContext.getSession().getAttribute("ctUsr");
			page=UtilTag.getKeyId(key);					
			boolean allowed=ut.isAllowed( usuario,UtilTag.getPageId(page),key);
			if(allowed){
				bodyContent.writeOut(out);
			}
			
		}    
    	bodyContent.clearBody();
    }
    
    public boolean theBodyShouldBeEvaluatedAgain() {        
          return false;
  }
    /** .
*
* Handles exception from processing the body content.
*
*
*/
   public void handleBodyContentException(Exception ex) throws JspException {
   // Since the doAfterBody method is guarded, place exception handing code here.
	   throw new JspException("error in RepetirTag: " + ex);
    }
   
   

    /** .
    *
    *
    * This method is called after the JSP engine processes the body content of the tag.
    * @return EVAL_BODY_AGAIN if the JSP engine should evaluate the tag body again, otherwise return SKIP_BODY.
    * This method is automatically generated. Do not modify this method.
    * Instead, modify the methods that this method calls.
    *
    *
    */
       public int doAfterBody() throws JspException {
	       try {
	      //
	      // This code is generated for tags whose bodyContent is "JSP"
	      //
	    	   BodyContent bodyContent = getBodyContent();
	    	   JspWriter out = bodyContent.getEnclosingWriter();
	    	   writeTagBodyContent(out, bodyContent);
	       } catch (Exception ex) {
	    	   handleBodyContentException(ex);
	       }
       		/*if (theBodyShouldBeEvaluatedAgain()) {
    	   		return EVAL_BODY_AGAIN;
       		} 
       		else {
    	   		return SKIP_BODY;
       		}*/
	   	return SKIP_BODY;
        }
       
       
   	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getPage() {
		return page;
	}

	public void setPage(String page) {
		this.page = page;
	}

	public UtilTag getUt() {
		return ut;
	}

	public void setUt(UtilTag ut) {
		this.ut = ut;
	}


}