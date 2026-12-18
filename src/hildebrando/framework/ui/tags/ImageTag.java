package hildebrando.framework.ui.tags;

import java.util.ResourceBundle;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.tagext.TagSupport;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.Resources;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.comun.seguridad.BotonService;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class ImageTag extends TagSupport {
	private static final Log log = LogFactory.getLog(ImageTag.class);
	
	private static final long serialVersionUID = 1L;

	private static BotonService botonManejador;
	
	private static ResourceBundle rb = ResourceBundle.getBundle("finanmadrid.ButtonResources");
	private String action ="";
	private String call ="#";
	private String key;
	private String id ="";
	private String page;	
	
	private String img="";
	private Long  width=24l;
	private Long  height=24L;
	
	

	public int doStartTag() throws JspException, SecurityException {
		log.debug("Pintando en pantalla imageTag...");
		try {	
			String sOut = "";
			if ( this.getKeyId() == null ){
				sOut = construirLink();
				
			}else{
				CatUsuarios usuario = (CatUsuarios) pageContext.getSession().getAttribute("ctUsr");				
				boolean allowed = botonManejador.usuarioTienePermiso(usuario.getIdUsuario(), Parser.mkLong(getKeyId()));
				if(allowed) {	
					sOut = construirLink();
				}
			}
			pageContext.getOut().print(sOut);
		}catch (Exception e) {
			throw new JspException("Error: IOException" + e.getMessage());
		}
		return SKIP_BODY;
	}
	
	private String construirLink() {
		StringBuilder builder = new StringBuilder();
		
		builder.append("<a ");
			builder.append("href=\"" + call + "\" ");
			builder.append("id=\"" + id + "\"> ");
				builder.append("<img ");
					builder.append("src=\"images/"+img+"\" ");
					builder.append("width=\""+width+"\" ");
					builder.append("height=\""+height+"\" ");
					builder.append("border=\"0\" ");
				builder.append("> ");
			
			builder.append(action);
			builder.append("</a> ");
		return builder.toString();
	}

	public int doEndTag() throws JspException {
		return EVAL_PAGE;
	}
	
	public Long getWidth() {
		return width;
	}

	public void setWidth(Long width) {
		this.width = width;
	}

	public Long getHeight() {
		return height;
	}

	public void setHeight(Long height) {
		this.height = height;
	}

	public String getImg() {
		return img;
	}

	public void setImg(String img) {
		this.img = img;
	}

	public String getAction() {
		return action;
	}

	public String getCall() {
		return call;
	}

	public void setAction(String string) {
		action = string;
	}

	public void setCall(String string) {
		call = string;
	}


	public String getKeyId() {
		if  ( this.key != null )
			return rb.getString( this.key );
		else
			return null;
	}

	
	/**
	 * @return the idKey
	 */
	public String getKey() {
		
		return key;
	}

	/**
	 * @param idKey the idKey to set
	 */
	public void setkey(String idKey) {
		this.key = idKey;
	}

	public String getId(){
        return id;
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public void setKey(String key)
    {
        this.key = key;
    }

    public String getPage()
    {
        return page;
    }

    public void setPage(String page)
    {
        this.page = page;
    }

    public Long getPageId()
    {
        if(page != null)
            return Parser.mkLong(Resources.resource.getString(page));
        else
            return null;
    }

	public void setBotonManejador(BotonService botonManejador) {
		ImageTag.botonManejador = botonManejador;
	}


    

}
