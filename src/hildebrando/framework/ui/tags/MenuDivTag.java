package hildebrando.framework.ui.tags;

import java.util.List;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.tagext.TagSupport;

import finanmadrid.comun.dominio.Resources;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.AdminUsrManejador;
import finanmadrid.dominio.menu.OptionsManejador;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.RelPerfilObjetos;

public class MenuDivTag extends TagSupport {	
	private static final long serialVersionUID = 1L;	
	private String call ="#";	
	private String id ="";
	private String page;
	
			
	public int doStartTag() throws JspException, SecurityException {
		OptionsManejador shand = new OptionsManejador();
		AdminUsrManejador uhand = new AdminUsrManejador();		
		try {											
				CatUsuarios usuario = (CatUsuarios)pageContext.getSession().getAttribute("ctUsr");
				List<RelPerfilObjetos> buttonsAllowed = shand.mkObsUsr(UtilTag.getPageId(page), uhand.mkPersUser(usuario));
				String sOut="<table width=\"100%\"  border=\"0\" align=\"left\" cellpadding=\"0\" cellspacing=\"0\"><tr><td width=\"100%\" align=\"left\"> <div id=\"menuAutorizaciones\">";				
				 sOut+= " <ul id=\"secondary\"> "; 	
				for( RelPerfilObjetos btn : buttonsAllowed){					
											
					sOut+="    <li> ";
					if(call.equals("#")){
						sOut+="    	<a  href=\"JavaScript: jsLimpiarOp('"+btn.getId().getCatObjetos().getNombre()+".do');\"  id=\""+id+"\" >";
					}
					else{
						sOut+="    	<a  href=\"JavaScript: "+call+"('"+btn.getId().getCatObjetos().getNombre()+".do');\"  id=\""+id+"\" >";
					}
					sOut+="        <span>   ";
					sOut+=btn.getId().getCatObjetos().getNombre();
					sOut+="     	</span> ";
					sOut+=" 	</a> ";
					sOut+="   </li> ";								
					
				}	
				sOut+="   </ul> ";
				sOut+="   </div> ";
				sOut+="  </td></tr><tr><td height=\"1px\" bgcolor=\"#8D0B0B\" width=\"100%\" align=\"left\"></td></tr></table> ";
				pageContext.getOut().print(sOut);
		}catch (Exception e) {
			throw new JspException("Error: IOException" + e.getMessage());
		}
		return SKIP_BODY;
	}

	public int doEndTag() throws JspException {
		return EVAL_PAGE;
	}


	   public String getCall()
	    {
	        return call;
	    }

	 
	    public void setCall(String string)
	    {
	        call = string;
	    }

	    public Long getPageId()
	    {
	        if(page != null)
	            return Parser.mkLong(Resources.resource.getString(page));
	        else
	            return null;
	    }


	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}

	

	public String getPage() {
		return page;
	}

	public void setPage(String page) {
		this.page = page;
	}


}
