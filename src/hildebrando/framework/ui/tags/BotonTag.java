package hildebrando.framework.ui.tags;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.tagext.TagSupport;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.Resources;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.comun.seguridad.BotonService;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class BotonTag extends TagSupport {
	private static final Log log = LogFactory.getLog(BotonTag.class);
	
	private static final long serialVersionUID = 1L;
	private static BotonService botonManejador;

	private String action = "";
	private String call = "#";
	private String key;
	private String id = "";
	private String page;
	private String name = "";
	private String property = "";
	private String title = "";
	private String proceso = "";

	public int doStartTag() throws JspException, SecurityException {
		log.debug("Pintando en pantalla botonTag...");
		try {
			String sOut = "";
			CatUsuarios usuario = (CatUsuarios) pageContext.getSession().getAttribute("ctUsr");
			if (getKeyId() == null) {
				
				sOut = construirBoton(usuario);
			} else {
				boolean allowed = botonManejador.usuarioTienePermiso(usuario.getIdUsuario(), Parser.mkLong(getKeyId()));				
				if (allowed || (!allowed && (id.equals("idAutoAsigna") || id.equals("idPendAsigna")))) {
					sOut = construirBoton(usuario);
				}
			}
			pageContext.getOut().print(sOut);
		} catch (Exception e) {
			e.printStackTrace();
			throw new JspException("Error: IOException" + e.getMessage());
		}
		return SKIP_BODY;
	}
	
	private String construirBoton(CatUsuarios usuario) {
		StringBuilder builder = new StringBuilder();
		
		if (StringUtils.isNotBlank(proceso)) {
			
			builder.append("<script type=\"text/javascript\">");
			builder.append("	function jsEjecutarProceso"+id+"() { ");
			builder.append("		procesosActivos.validarProcesoActivo("+proceso+", "+usuario.getIdUsuario()+", ");
			builder.append("	 		function(data) { ");
			builder.append("	 			if (data) { ");
			builder.append("	 				alert('Espere un momento, la solicitud anterior continua en proceso...'); ");
			builder.append("	 			} else {");
			builder.append("	 				"+call);
			builder.append("	 			}");
			builder.append("			} ");
			builder.append("		); ");
			builder.append("	} ");
			builder.append("</script>");
		}
		builder.append("<a ");
			
		if (StringUtils.isNotBlank(proceso)) {
			builder.append("href=\"javaScript:jsEjecutarProceso"+id+"();\" ");
		} else {
			builder.append("href=\"" + call + "\" ");
		}
		
			builder.append("type=\"button\" ");
			builder.append("class=\"boton\" ");
			builder.append("id=\"" + id + "\" ");
			builder.append("title=\"" + title + "\" ");
		builder.append("> ");
			
			builder.append(action);
		builder.append(" </a>");
		
		return builder.toString();
	}
	

	public int doEndTag() throws JspException {
		return EVAL_PAGE;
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

	public Long getPageId() {
		if (page != null)
			return Parser.mkLong(Resources.resource.getString(page));
		else
			return null;
	}

	public String getKeyId() {
		if (key != null)
			return Resources.resource.getString(key);
		else
			return null;
	}

	public String getKey() {
		return key;
	}

	public void setkey(String idKey) {
		key = idKey;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getProperty() {
		return property;
	}

	public void setProperty(String property) {
		this.property = property;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getProceso() {
		return proceso;
	}

	public void setProceso(String proceso) {
		this.proceso = proceso;
	}

	public void setBotonManejador(BotonService botonManejador) {
		BotonTag.botonManejador = botonManejador;
	}

}
