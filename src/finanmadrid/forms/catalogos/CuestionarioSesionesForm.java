package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.index.IndexForm;
import finanmadrid.persistencia.pojo.FmatfTBitacPreguntasSesion;
import finanmadrid.persistencia.pojo.FmatfTCatPreguntasSesion;

@SuppressWarnings("serial")
public class CuestionarioSesionesForm extends IndexForm{
	
	private Long idPregunta;//pregunta seleccionada para cuestionario
	private List<FmatfTCatPreguntasSesion> listaCuestionarioActivo;
	private List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesionActivo;

	//respuestas que que captura el usuario
	private String respuesta1;
	private String respuesta2;
	
	//preguntas y id que se muestran para verse en jsp
	private String mostrarPegunta1;
	private String mostrarPegunta2;
	private Long idBitacoraPregunta1;
	private Long idBitacoraPregunta2;
	private Long idBitacPreguntas;
	private String mensajeValidado;
	private String preguntaViaje;
	
	private String respuesta;

		
	
	public String getPreguntaViaje() {
		return preguntaViaje;
	}
	public void setPreguntaViaje(String preguntaViaje) {
		this.preguntaViaje = preguntaViaje;
	}
	public String getRespuesta() {
		return respuesta;
	}
	public void setRespuesta(String respuesta) {
		this.respuesta = respuesta;
	}
	//	private String origenDePantalla;
//
//	
//	public String getOrigenDePantalla() {
//		return origenDePantalla;
//	}
//	public void setOrigenDePantalla(String origenDePantalla) {
//		this.origenDePantalla = origenDePantalla;
//	}
	public String getMensajeValidado() {
		return mensajeValidado;
	}
	public void setMensajeValidado(String mensajeValidado) {
		this.mensajeValidado = mensajeValidado;
	}
	public Long getIdBitacPreguntas() {
		return idBitacPreguntas;
	}
	public void setIdBitacPreguntas(Long idBitacPreguntas) {
		this.idBitacPreguntas = idBitacPreguntas;
	}
	public Long getIdBitacoraPregunta1() {
		return idBitacoraPregunta1;
	}
	public void setIdBitacoraPregunta1(Long idBitacoraPregunta1) {
		this.idBitacoraPregunta1 = idBitacoraPregunta1;
	}
	public Long getIdBitacoraPregunta2() {
		return idBitacoraPregunta2;
	}
	public void setIdBitacoraPregunta2(Long idBitacoraPregunta2) {
		this.idBitacoraPregunta2 = idBitacoraPregunta2;
	}
	public String getMostrarPegunta1() {
		return mostrarPegunta1;
	}
	public void setMostrarPegunta1(String mostrarPegunta1) {
		this.mostrarPegunta1 = mostrarPegunta1;
	}
	public String getMostrarPegunta2() {
		return mostrarPegunta2;
	}
	public void setMostrarPegunta2(String mostrarPegunta2) {
		this.mostrarPegunta2 = mostrarPegunta2;
	}
	public String getRespuesta1() {
		return respuesta1;
	}
	public void setRespuesta1(String respuesta1) {
		this.respuesta1 = respuesta1;
	}
	public String getRespuesta2() {
		return respuesta2;
	}
	public void setRespuesta2(String respuesta2) {
		this.respuesta2 = respuesta2;
	}
	public List<FmatfTBitacPreguntasSesion> getListaFmatfTBitacPreguntasSesionActivo() {
		if(listaFmatfTBitacPreguntasSesionActivo==null){
			listaFmatfTBitacPreguntasSesionActivo =new ArrayList<FmatfTBitacPreguntasSesion>();
		}
		return listaFmatfTBitacPreguntasSesionActivo;
	}
	public void setListaFmatfTBitacPreguntasSesionActivo(
			List<FmatfTBitacPreguntasSesion> listaFmatfTBitacPreguntasSesionActivo) {
		this.listaFmatfTBitacPreguntasSesionActivo = listaFmatfTBitacPreguntasSesionActivo;
	}
	public List<FmatfTCatPreguntasSesion> getListaCuestionarioActivo() {
		if(listaCuestionarioActivo ==null){
			listaCuestionarioActivo = new ArrayList<FmatfTCatPreguntasSesion>();
		}
		return listaCuestionarioActivo;
	}
	public void setListaCuestionarioActivo(
			List<FmatfTCatPreguntasSesion> listaCuestionarioActivo) {
		this.listaCuestionarioActivo = listaCuestionarioActivo;
	}
	public Long getIdPregunta() {
		return idPregunta;
	}
	public void setIdPregunta(Long idPregunta) {
		this.idPregunta = idPregunta;
	}
	
}
