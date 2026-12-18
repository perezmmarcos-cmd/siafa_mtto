package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;

public class ResultDatosDocumento implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2025380007190147506L;
	/**
	 * 
	 */
	
	String idPUC;
	String cveDocumento ;
	String nombreArchivo ;
	String idDoc ;
	String tipoasociado ;
	String idpa ;
	String idUsuario ;
	String bandrCibiometria ;
	public String getIdPUC() {
		return idPUC;
	}
	public void setIdPUC(String idPUC) {
		this.idPUC = idPUC;
	}
	public String getCveDocumento() {
		return cveDocumento;
	}
	public void setCveDocumento(String cveDocumento) {
		this.cveDocumento = cveDocumento;
	}
	public String getNombreArchivo() {
		return nombreArchivo;
	}
	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}
	public String getIdDoc() {
		return idDoc;
	}
	public void setIdDoc(String idDoc) {
		this.idDoc = idDoc;
	}
	public String getTipoasociado() {
		return tipoasociado;
	}
	public void setTipoasociado(String tipoasociado) {
		this.tipoasociado = tipoasociado;
	}
	public String getIdpa() {
		return idpa;
	}
	public void setIdpa(String idpa) {
		this.idpa = idpa;
	}
	public String getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getBandrCibiometria() {
		return bandrCibiometria;
	}
	public void setBandrCibiometria(String bandrCibiometria) {
		this.bandrCibiometria = bandrCibiometria;
	}
	@Override
	public String toString() {
		return "ResultDatosDocumento ["
				+ (idPUC != null ? "idPUC=" + idPUC + ", " : "")
				+ (cveDocumento != null ? "cveDocumento=" + cveDocumento + ", "
						: "")
				+ (nombreArchivo != null ? "nombreArchivo=" + nombreArchivo
						+ ", " : "")
				+ (idDoc != null ? "idDoc=" + idDoc + ", " : "")
				+ (tipoasociado != null ? "tipoasociado=" + tipoasociado + ", "
						: "")
				+ (idpa != null ? "idpa=" + idpa + ", " : "")
				+ (idUsuario != null ? "idUsuario=" + idUsuario + ", " : "")
				+ (bandrCibiometria != null ? "bandrCibiometr�a="
						+ bandrCibiometria : "") + "]";
	}
	
	
	
}

