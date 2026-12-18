package finanmadrid.dominio.servicios.wsRest.pojo;

import java.io.Serializable;

public class SubprimeRespuesta implements Serializable {
	private static final long serialVersionUID = 7739423286533719073L;
	
	private Long   idProsOper;
	private String faltantesDatosGenerales;
	private String faltantesDatosLaborales;
	private String faltantesDatosEconomicos;
	private String faltantesDatosPersonalesUno;
	private String faltantesDatosPersonalesDos;
	private String faltantesDatosDocumentos;
	private String faltantesDatosVehiculo;
	private String faltantesDatosExtranjero;
	private String faltantesDatosGeneralesAval;
	private String faltantesDatosLaboralesAval;
	private String faltantesDatosEconomicosAval;
	private String faltantesDatosDocumentosAval;

	private String mensajeResultado;
	private Respuesta respuesta;
	
	public SubprimeRespuesta() {
		super();
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getFaltantesDatosGenerales() {
		return faltantesDatosGenerales;
	}

	public void setFaltantesDatosGenerales(String faltantesDatosGenerales) {
		this.faltantesDatosGenerales = faltantesDatosGenerales;
	}

	public String getFaltantesDatosLaborales() {
		return faltantesDatosLaborales;
	}

	public void setFaltantesDatosLaborales(String faltantesDatosLaborales) {
		this.faltantesDatosLaborales = faltantesDatosLaborales;
	}

	public String getFaltantesDatosEconomicos() {
		return faltantesDatosEconomicos;
	}

	public void setFaltantesDatosEconomicos(String faltantesDatosEconomicos) {
		this.faltantesDatosEconomicos = faltantesDatosEconomicos;
	}

	public String getFaltantesDatosPersonalesUno() {
		return faltantesDatosPersonalesUno;
	}

	public void setFaltantesDatosPersonalesUno(String faltantesDatosPersonalesUno) {
		this.faltantesDatosPersonalesUno = faltantesDatosPersonalesUno;
	}

	public String getFaltantesDatosPersonalesDos() {
		return faltantesDatosPersonalesDos;
	}

	public void setFaltantesDatosPersonalesDos(String faltantesDatosPersonalesDos) {
		this.faltantesDatosPersonalesDos = faltantesDatosPersonalesDos;
	}

	public String getFaltantesDatosDocumentos() {
		return faltantesDatosDocumentos;
	}

	public void setFaltantesDatosDocumentos(String faltantesDatosDocumentos) {
		this.faltantesDatosDocumentos = faltantesDatosDocumentos;
	}

	public String getFaltantesDatosVehiculo() {
		return faltantesDatosVehiculo;
	}

	public void setFaltantesDatosVehiculo(String faltantesDatosVehiculo) {
		this.faltantesDatosVehiculo = faltantesDatosVehiculo;
	}

	public String getMensajeResultado() {
		return mensajeResultado;
	}

	public void setMensajeResultado(String mensajeResultado) {
		this.mensajeResultado = mensajeResultado;
	}

	public Respuesta getRespuesta() {
		return respuesta;
	}

	public void setRespuesta(Respuesta respuesta) {
		this.respuesta = respuesta;
	}

	public String getFaltantesDatosGeneralesAval() {
		return faltantesDatosGeneralesAval;
	}

	public void setFaltantesDatosGeneralesAval(String faltantesDatosGeneralesAval) {
		this.faltantesDatosGeneralesAval = faltantesDatosGeneralesAval;
	}

	public String getFaltantesDatosLaboralesAval() {
		return faltantesDatosLaboralesAval;
	}

	public void setFaltantesDatosLaboralesAval(String faltantesDatosLaboralesAval) {
		this.faltantesDatosLaboralesAval = faltantesDatosLaboralesAval;
	}

	public String getFaltantesDatosEconomicosAval() {
		return faltantesDatosEconomicosAval;
	}

	public void setFaltantesDatosEconomicosAval(String faltantesDatosEconomicosAval) {
		this.faltantesDatosEconomicosAval = faltantesDatosEconomicosAval;
	}

	public String getFaltantesDatosDocumentosAval() {
		return faltantesDatosDocumentosAval;
	}

	public void setFaltantesDatosDocumentosAval(String faltantesDatosDocumentosAval) {
		this.faltantesDatosDocumentosAval = faltantesDatosDocumentosAval;
	}

	public String getFaltantesDatosExtranjero() {
		return faltantesDatosExtranjero;
	}

	public void setFaltantesDatosExtranjero(String faltantesDatosExtranjero) {
		this.faltantesDatosExtranjero = faltantesDatosExtranjero;
	}
	
	
}
