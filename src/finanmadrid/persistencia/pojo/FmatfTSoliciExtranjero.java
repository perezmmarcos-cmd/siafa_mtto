package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTSoliciExtranjero implements java.io.Serializable {

	private Long idSoliciExtranjero;
	private ProspectoOperaciones prospectoOperaciones; 
	private String numIdentFiscal;
	private CatNacionalidades paisQueAsigna;
	private String numPasaporte;
	private Date fechaVencimiPasap;
	private String residenciaEnPais;
	private FmatfTTipoResidenciaExtran fmatfTTipoResidenciaExtran;
	private Long aniosResidencia;
	private FmatfTDocumentoMigratorio fmatfTDocumentoMigratorio;
	private String numeroDocumMigratorio; 
	private Date fechaVencimiFormaMig;
	private Fisicas fisicas;
	private String tipo_pep;
	private String estadoExtranjero;
	
	public FmatfTSoliciExtranjero(Long idSoliciExtranjero,
			ProspectoOperaciones prospectoOperaciones, String numIdentFiscal,
			CatNacionalidades paisQueAsigna, String numPasaporte,
			Date fechaVencimiPasap, String residenciaEnPais,
			FmatfTTipoResidenciaExtran fmatfTTipoResidenciaExtran,
			Long aniosResidencia,
			FmatfTDocumentoMigratorio fmatfTDocumentoMigratorio,
			String numeroDocumMigratorio, Date fechaVencimiFormaMig,
			Fisicas fisicas, String tipoPep) {
		super();
		this.idSoliciExtranjero = idSoliciExtranjero;
		this.prospectoOperaciones = prospectoOperaciones;
		this.numIdentFiscal = numIdentFiscal;
		this.paisQueAsigna = paisQueAsigna;
		this.numPasaporte = numPasaporte;
		this.fechaVencimiPasap = fechaVencimiPasap;
		this.residenciaEnPais = residenciaEnPais;
		this.fmatfTTipoResidenciaExtran = fmatfTTipoResidenciaExtran;
		this.aniosResidencia = aniosResidencia;
		this.fmatfTDocumentoMigratorio = fmatfTDocumentoMigratorio;
		this.numeroDocumMigratorio = numeroDocumMigratorio;
		this.fechaVencimiFormaMig = fechaVencimiFormaMig;
		this.fisicas = fisicas;
		tipo_pep = tipoPep;
	}

	public FmatfTSoliciExtranjero() {
	
	}

	public String getTipo_pep() {
		return tipo_pep;
	}

	public void setTipo_pep(String tipoPep) {
		tipo_pep = tipoPep;
	}

	public CatNacionalidades getPaisQueAsigna() {
		return paisQueAsigna;
	}

	public void setPaisQueAsigna(CatNacionalidades paisQueAsigna) {
		this.paisQueAsigna = paisQueAsigna;
	}

	public Fisicas getFisicas() {
		return fisicas;
	}

	public void setFisicas(Fisicas fisicas) {
		this.fisicas = fisicas;
	}



	public FmatfTSoliciExtranjero(Long idSoliciExtranjero) {
		this.idSoliciExtranjero = idSoliciExtranjero;
		
	}
	
	public Long getIdSoliciExtranjero() {
		return idSoliciExtranjero;
	}

	public void setIdSoliciExtranjero(Long idSoliciExtranjero) {
		this.idSoliciExtranjero = idSoliciExtranjero;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public String getNumIdentFiscal() {
		return numIdentFiscal;
	}

	public void setNumIdentFiscal(String numIdentFiscal) {
		this.numIdentFiscal = numIdentFiscal;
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

	public FmatfTTipoResidenciaExtran getFmatfTTipoResidenciaExtran() {
		return fmatfTTipoResidenciaExtran;
	}

	public void setFmatfTTipoResidenciaExtran(
			FmatfTTipoResidenciaExtran fmatfTTipoResidenciaExtran) {
		this.fmatfTTipoResidenciaExtran = fmatfTTipoResidenciaExtran;
	}

	public Long getAniosResidencia() {
		return aniosResidencia;
	}

	public void setAniosResidencia(Long aniosResidencia) {
		this.aniosResidencia = aniosResidencia;
	}

	public FmatfTDocumentoMigratorio getFmatfTDocumentoMigratorio() {
		return fmatfTDocumentoMigratorio;
	}

	public void setFmatfTDocumentoMigratorio(
			FmatfTDocumentoMigratorio fmatfTDocumentoMigratorio) {
		this.fmatfTDocumentoMigratorio = fmatfTDocumentoMigratorio;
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