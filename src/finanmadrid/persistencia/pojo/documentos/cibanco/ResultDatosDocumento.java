package finanmadrid.persistencia.pojo.documentos.cibanco;

import java.util.List;
import java.util.Objects;

public class ResultDatosDocumento implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7465756220414278910L;
	/**
	 * 
	 */
	
	Integer idDocPropio;
	String  idNegocio ;
	String cveDoc ;
	Integer tipoDoc ;
	String idSolicitud ;
	String nombreArchivo;
	
	public Integer getIdDocPropio() {
		return idDocPropio;
	}
	public void setIdDocPropio(Integer idDocPropio) {
		this.idDocPropio = idDocPropio;
	}
	public String getIdNegocio() {
		return idNegocio;
	}
	public void setIdNegocio(String idNegocio) {
		this.idNegocio = idNegocio;
	}
	public String getCveDoc() {
		return cveDoc;
	}
	public void setCveDoc(String cveDoc) {
		this.cveDoc = cveDoc;
	}
	public Integer getTipoDoc() {
		return tipoDoc;
	}
	public void setTipoDoc(Integer tipoDoc) {
		this.tipoDoc = tipoDoc;
	}
	public String getIdSolicitud() {
		return idSolicitud;
	}
	public void setIdSolicitud(String idSolicitud) {
		this.idSolicitud = idSolicitud;
	}
	public String getNombreArchivo() {
		return nombreArchivo;
	}
	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}
	@Override
	public int hashCode() {
		return Objects.hash(cveDoc, idDocPropio, idNegocio, idSolicitud, nombreArchivo, tipoDoc);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ResultDatosDocumento other = (ResultDatosDocumento) obj;
		return Objects.equals(cveDoc, other.cveDoc) && Objects.equals(idDocPropio, other.idDocPropio)
				&& Objects.equals(idNegocio, other.idNegocio) && Objects.equals(idSolicitud, other.idSolicitud)
				&& Objects.equals(nombreArchivo, other.nombreArchivo) && Objects.equals(tipoDoc, other.tipoDoc);
	}
	@Override
	public String toString() {
		return "ResultDatosDocumento [idDocPropio=" + idDocPropio + ", idNegocio=" + idNegocio + ", cveDoc=" + cveDoc
				+ ", tipoDoc=" + tipoDoc + ", idSolicitud=" + idSolicitud + ", nombreArchivo=" + nombreArchivo + "]";
	}
	
	
	
}

