package finanmadrid.persistencia.pojo;

/**
 * FmatfTCalificacionPuc entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCalificacionPuc implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = -2241774471480874788L;
	private Long idPersona;
	private ProspectoOperaciones prospectoOperaciones;
	private FmatfTcatClasificacionRies fmatfTcatClasificacionRies;

	// Constructors

	/** default constructor */
	public FmatfTCalificacionPuc() {
	}

	

	public Long getIdPersona() {
		return idPersona;
	}



	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}



	public ProspectoOperaciones getProspectoOperaciones() {
		return this.prospectoOperaciones;
	}

	public void setProspectoOperaciones(
			ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	

	public FmatfTcatClasificacionRies getFmatfTcatClasificacionRies() {
		return fmatfTcatClasificacionRies;
	}

	public void setFmatfTcatClasificacionRies(
			FmatfTcatClasificacionRies fmatfTcatClasificacionRies) {
		this.fmatfTcatClasificacionRies = fmatfTcatClasificacionRies;
	}


}