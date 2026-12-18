package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatPreguntasSesion;

@SuppressWarnings("serial")
public class CuestionarioSesionesAdminForm extends BaseForm{
	
		private List<FmatfTCatPreguntasSesion> listaCuestionarioActivo;
		private Long idPregunta;
		private String preguntaTexto;
		
		private String nuevoNombrePregunta;
		private String mensajeEditarPreguntas;
		private Long idBitacoraLogeo;
		private String preguntaViaje;
		
		public String getPreguntaViaje() {
			return preguntaViaje;
		}

		public void setPreguntaViaje(String preguntaViaje) {
			this.preguntaViaje = preguntaViaje;
		}

		public Long getIdBitacoraLogeo() {
			return idBitacoraLogeo;
		}

		public void setIdBitacoraLogeo(Long idBitacoraLogeo) {
			this.idBitacoraLogeo = idBitacoraLogeo;
		}

		List<FmatfTBitacoraLogeo> listaFmatfTBitacoraLogeo;
		
		public List<FmatfTBitacoraLogeo> getListaFmatfTBitacoraLogeo() {
			if(listaFmatfTBitacoraLogeo==null){
				listaFmatfTBitacoraLogeo = new ArrayList<FmatfTBitacoraLogeo>();
			}
			return listaFmatfTBitacoraLogeo;
		}

		public void setListaFmatfTBitacoraLogeo(
				List<FmatfTBitacoraLogeo> listaFmatfTBitacoraLogeo) {
			this.listaFmatfTBitacoraLogeo = listaFmatfTBitacoraLogeo;
		}

		public String getMensajeEditarPreguntas() {
			return mensajeEditarPreguntas;
		}

		public void setMensajeEditarPreguntas(String mensajeEditarPreguntas) {
			this.mensajeEditarPreguntas = mensajeEditarPreguntas;
		}

		public String getNuevoNombrePregunta() {
			return nuevoNombrePregunta;
		}

		public void setNuevoNombrePregunta(String nuevoNombrePregunta) {
			this.nuevoNombrePregunta = nuevoNombrePregunta;
		}

		public String getPreguntaTexto() {
			return preguntaTexto;
		}

		public void setPreguntaTexto(String preguntaTexto) {
			this.preguntaTexto = preguntaTexto;
		}

		public Long getIdPregunta() {
			return idPregunta;
		}

		public void setIdPregunta(Long idPregunta) {
			this.idPregunta = idPregunta;
		}

		public List<FmatfTCatPreguntasSesion> getListaCuestionarioActivo() {
			 if(listaCuestionarioActivo == null){
				 listaCuestionarioActivo = new ArrayList<FmatfTCatPreguntasSesion>();
			 }
			return listaCuestionarioActivo;
		}

		public void setListaCuestionarioActivo(
				List<FmatfTCatPreguntasSesion> listaCuestionarioActivo) {
			this.listaCuestionarioActivo = listaCuestionarioActivo;
		}
	
	
}
