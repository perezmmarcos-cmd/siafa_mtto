package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author mpm
 * 
 */
@SuppressWarnings("serial")
public class SqlRptPerfiles implements Serializable {
	
	private Long identificador;
	private String sistema;
	private Long cvePerfil;
	private String perfil;
	private Long cveModulo;
	private String modulo;
	private Long cvePantalla;
	private String pantalla;
	private Long cveObjeto;
	private String objeto;
	private Long idTipoObjeto;
	private String tipoObjeto;
		
		public SqlRptPerfiles() {
			super();
			
			this.sistema = "";
			this.cvePerfil = 0L;
			this.perfil = "";
			this.cveModulo =0L;
			this.modulo = "";
			this.cvePantalla = 0L;
			this.pantalla = "";
			this.cveObjeto = 0L;
			this.objeto = "";
			this.idTipoObjeto = 0L;
			this.tipoObjeto = "";
		}

		public String getSistema() {
			return sistema;
		}

		public void setSistema(String sistema) {
			this.sistema = sistema;
		}

		public String getPerfil() {
			return perfil;
		}

		public void setPerfil(String nombrePerfil) {
			this.perfil = nombrePerfil;
		}

		public String getModulo() {
			return modulo;
		}

		public void setModulo(String nombreModulo) {
			this.modulo = nombreModulo;
		}

		public String getPantalla() {
			return pantalla;
		}

		public void setPantalla(String nombrePantalla) {
			this.pantalla = nombrePantalla;
		}

		public String getObjeto() {
			return objeto;
		}

		public void setObjeto(String objeto) {
			this.objeto = objeto;
		}

		public String getTipoObjeto() {
			return tipoObjeto;
		}

		public void setTipoObjeto(String tipoObjeto) {
			this.tipoObjeto = tipoObjeto;
		}

		public Long getCvePerfil() {
			return cvePerfil;
		}

		public void setCvePerfil(Long cvePerfil) {
			this.cvePerfil = cvePerfil;
		}

		public Long getCveModulo() {
			return cveModulo;
		}

		public void setCveModulo(Long cveModulo) {
			this.cveModulo = cveModulo;
		}

		public Long getCvePantalla() {
			return cvePantalla;
		}

		public void setCvePantalla(Long cvePantalla) {
			this.cvePantalla = cvePantalla;
		}

		public Long getCveObjeto() {
			return cveObjeto;
		}

		public void setCveObjeto(Long cveObjeto) {
			this.cveObjeto = cveObjeto;
		}

		public Long getIdTipoObjeto() {
			return idTipoObjeto;
		}

		public void setIdTipoObjeto(Long idTipoObjeto) {
			this.idTipoObjeto = idTipoObjeto;
		}

		public Long getIdentificador() {
			return identificador;
		}

		public void setIdentificador(Long identificador) {
			this.identificador = identificador;
		}

		@Override
		public String toString() {
			return "SqlRptPerfiles [identificador=" + identificador
					+ ", sistema=" + sistema + ", cvePerfil=" + cvePerfil
					+ ", perfil=" + perfil + ", cveModulo=" + cveModulo
					+ ", modulo=" + modulo + ", cvePantalla=" + cvePantalla
					+ ", pantalla=" + pantalla + ", cveObjeto=" + cveObjeto
					+ ", objeto=" + objeto + ", idTipoObjeto=" + idTipoObjeto
					+ ", tipoObjeto=" + tipoObjeto + "]";
		}
		
	
	}
