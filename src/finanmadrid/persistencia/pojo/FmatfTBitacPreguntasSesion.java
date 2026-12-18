package finanmadrid.persistencia.pojo;

public class FmatfTBitacPreguntasSesion implements java.io.Serializable {

	private static final long serialVersionUID = -6801470347738741924L;

	private Long idBitacPreguntas;
	private CatUsuarios catUsuarios;
	private FmatfTBitacoraLogeo fmatfTBitacoraLogeo;
	private FmatfTCatPreguntasSesion fmatfTCatPreguntasSesion;
	private Long contadorIntentosFallidos;
	private String respuesta;

	private String pregunta = "";
	
	
	public FmatfTBitacPreguntasSesion(Long idBitacPreguntas,
			CatUsuarios catUsuarios, FmatfTBitacoraLogeo fmatfTBitacoraLogeo,
			FmatfTCatPreguntasSesion fmatfTCatPreguntasSesion,
			Long contadorIntentosFallidos, String respuesta, String pregunta) {
		super();
		this.idBitacPreguntas = idBitacPreguntas;
		this.catUsuarios = catUsuarios;
		this.fmatfTBitacoraLogeo = fmatfTBitacoraLogeo;
		this.fmatfTCatPreguntasSesion = fmatfTCatPreguntasSesion;
		this.contadorIntentosFallidos = contadorIntentosFallidos;
		this.respuesta = respuesta;
		this.pregunta = pregunta;
	}

	public Long getContadorIntentosFallidos() {
		return contadorIntentosFallidos;
	}

	public void setContadorIntentosFallidos(Long contadorIntentosFallidos) {
		this.contadorIntentosFallidos = contadorIntentosFallidos;
	}

	public String getPregunta() {
		return pregunta;
	}

	public void setPregunta(String pregunta) {
		this.pregunta = pregunta;
	}

	public FmatfTBitacPreguntasSesion() {

	}

	
	public FmatfTBitacPreguntasSesion(Long idBitacPreguntas) {
		this.idBitacPreguntas =idBitacPreguntas;
	}
	
	
	
	
	
	public String getRespuesta() {
		return respuesta;
	}

	public void setRespuesta(String respuesta) {
		this.respuesta = respuesta;
	}

	public Long getIdBitacPreguntas() {
		return idBitacPreguntas;
	}

	public void setIdBitacPreguntas(Long idBitacPreguntas) {
		this.idBitacPreguntas = idBitacPreguntas;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public FmatfTBitacoraLogeo getFmatfTBitacoraLogeo() {
		return fmatfTBitacoraLogeo;
	}

	public void setFmatfTBitacoraLogeo(FmatfTBitacoraLogeo fmatfTBitacoraLogeo) {
		this.fmatfTBitacoraLogeo = fmatfTBitacoraLogeo;
	}

	public FmatfTCatPreguntasSesion getFmatfTCatPreguntasSesion() {
		return fmatfTCatPreguntasSesion;
	}

	public void setFmatfTCatPreguntasSesion(
			FmatfTCatPreguntasSesion fmatfTCatPreguntasSesion) {
		this.fmatfTCatPreguntasSesion = fmatfTCatPreguntasSesion;
	}

}