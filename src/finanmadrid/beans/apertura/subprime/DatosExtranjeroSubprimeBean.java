package finanmadrid.beans.apertura.subprime;

import java.util.Date;

public class DatosExtranjeroSubprimeBean implements java.io.Serializable {
	private static final long serialVersionUID = 4355323169592565261L;
	
	private String numIdentFiscal;
	private String   cveNacionalidadExtranjero;//CatNacionalidades paisQueAsigna;
	private String numPasaporte;
	private Date   fechaVencimiPasap;
	private String residenciaEnPais;
	private Long   idTipoResidencia;//FmatfTTipoResidenciaExtran fmatfTTipoResidenciaExtran;
	private Long   aniosResidenciaExtranjero;
	private Long   idDocumentoMigratorio;//FmatfTDocumentoMigratorio fmatfTDocumentoMigratorio;
	private String numeroDocumMigratorio; 
	private Date   fechaVencimiFormaMig;
	private String estadoExtranjero;
	
	public DatosExtranjeroSubprimeBean() {
		super();
	}

	public DatosExtranjeroSubprimeBean(String numIdentFiscal, String cveNacionalidadExtranjero, String numPasaporte,
			Date fechaVencimiPasap, String residenciaEnPais, Long idTipoResidencia, Long aniosResidenciaExtranjero,
			Long idDocumentoMigratorio, String numeroDocumMigratorio, Date fechaVencimiFormaMig,
			String estadoExtranjero) {
		super();
		this.numIdentFiscal = numIdentFiscal;
		this.cveNacionalidadExtranjero = cveNacionalidadExtranjero;
		this.numPasaporte = numPasaporte;
		this.fechaVencimiPasap = fechaVencimiPasap;
		this.residenciaEnPais = residenciaEnPais;
		this.idTipoResidencia = idTipoResidencia;
		this.aniosResidenciaExtranjero = aniosResidenciaExtranjero;
		this.idDocumentoMigratorio = idDocumentoMigratorio;
		this.numeroDocumMigratorio = numeroDocumMigratorio;
		this.fechaVencimiFormaMig = fechaVencimiFormaMig;
		this.estadoExtranjero = estadoExtranjero;
	}

	public String getNumIdentFiscal() {
		return numIdentFiscal;
	}

	public void setNumIdentFiscal(String numIdentFiscal) {
		this.numIdentFiscal = numIdentFiscal;
	}

	public String getCveNacionalidadExtranjero() {
		return cveNacionalidadExtranjero;
	}

	public void setCveNacionalidadExtranjero(String cveNacionalidadExtranjero) {
		this.cveNacionalidadExtranjero = cveNacionalidadExtranjero;
	}

	public String getNumPasaporte() {
		return numPasaporte;
	}

	public void setNumPasaporte(String numPasaporte) {
		this.numPasaporte = numPasaporte;
	}

	public Date getFechaVencimiPasap() {
		return fechaVencimiPasap;
	}

	public void setFechaVencimiPasap(Date fechaVencimiPasap) {
		this.fechaVencimiPasap = fechaVencimiPasap;
	}

	public String getResidenciaEnPais() {
		return residenciaEnPais;
	}

	public void setResidenciaEnPais(String residenciaEnPais) {
		this.residenciaEnPais = residenciaEnPais;
	}

	public Long getIdTipoResidencia() {
		return idTipoResidencia;
	}

	public void setIdTipoResidencia(Long idTipoResidencia) {
		this.idTipoResidencia = idTipoResidencia;
	}

	public Long getAniosResidenciaExtranjero() {
		return aniosResidenciaExtranjero;
	}

	public void setAniosResidenciaExtranjero(Long aniosResidenciaExtranjero) {
		this.aniosResidenciaExtranjero = aniosResidenciaExtranjero;
	}

	public Long getIdDocumentoMigratorio() {
		return idDocumentoMigratorio;
	}

	public void setIdDocumentoMigratorio(Long idDocumentoMigratorio) {
		this.idDocumentoMigratorio = idDocumentoMigratorio;
	}

	public String getNumeroDocumMigratorio() {
		return numeroDocumMigratorio;
	}

	public void setNumeroDocumMigratorio(String numeroDocumMigratorio) {
		this.numeroDocumMigratorio = numeroDocumMigratorio;
	}

	public Date getFechaVencimiFormaMig() {
		return fechaVencimiFormaMig;
	}

	public void setFechaVencimiFormaMig(Date fechaVencimiFormaMig) {
		this.fechaVencimiFormaMig = fechaVencimiFormaMig;
	}

	public String getEstadoExtranjero() {
		return estadoExtranjero;
	}

	public void setEstadoExtranjero(String estadoExtranjero) {
		this.estadoExtranjero = estadoExtranjero;
	}

}
