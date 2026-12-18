package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.constantes.AutorizacionesConstantes.IndicadorResponsabilidad;
import finanmadrid.constantes.AutorizacionesConstantes.TipoContratoCuenta;

public class ConsultasEfectuadasVO implements Serializable {

	private static final long serialVersionUID = -6473313743181216991L;

	public ConsultasEfectuadasVO() {
		super();
	}

	private Date fechadeenqueBuroregistrolaconsulta;
	private String identifiaciondeBuro;
	private String clavedelOtorgante;
	private String nombredelOtorgante;
	private String numeroTelefonicodelOtorgante;
	private String idTipodeContrato;
	private String tipodeContrato;
	private String claveMoneda;
	private String importeContrato;
	private String idIndicadorTipodeResponsabilidad;
	private String indicadorTipodeResponsabilidad;
	private String indicadordeConsumidorNuevo;
	private String resultadoFinalyAtributos;

	public Date getFechadeenqueBuroregistrolaconsulta() {
		return fechadeenqueBuroregistrolaconsulta;
	}

	public void setFechadeenqueBuroregistrolaconsulta(
			Date fechadeenqueBuroregistrolaconsulta) {
		this.fechadeenqueBuroregistrolaconsulta = fechadeenqueBuroregistrolaconsulta;
	}

	public String getIdentifiaciondeBuro() {
		return identifiaciondeBuro;
	}

	public void setIdentifiaciondeBuro(String identifiaciondeBuro) {
		this.identifiaciondeBuro = identifiaciondeBuro;
	}

	public String getClavedelOtorgante() {
		return clavedelOtorgante;
	}

	public void setClavedelOtorgante(String clavedelOtorgante) {
		this.clavedelOtorgante = clavedelOtorgante;
	}

	public String getNombredelOtorgante() {
		return nombredelOtorgante;
	}

	public void setNombredelOtorgante(String nombredelOtorgante) {
		this.nombredelOtorgante = nombredelOtorgante;
	}

	public String getNumeroTelefonicodelOtorgante() {
		return numeroTelefonicodelOtorgante;
	}

	public void setNumeroTelefonicodelOtorgante(
			String numeroTelefonicodelOtorgante) {
		this.numeroTelefonicodelOtorgante = numeroTelefonicodelOtorgante;
	}

	public String getTipodeContrato() {
		return tipodeContrato;
	}

	public void setTipodeContrato(String tipodeContrato) {
		this.setIdTipodeContrato(tipodeContrato);
		this.tipodeContrato = TipoContratoCuenta.valueOf(tipodeContrato).getDescripcion();
	}

	public String getClaveMoneda() {
		return claveMoneda;
	}

	public void setClaveMoneda(String claveMoneda) {
		this.claveMoneda = claveMoneda;
	}

	public String getImporteContrato() {
		return importeContrato;
	}

	public void setImporteContrato(String importeContrato) {
		this.importeContrato = importeContrato;
	}

	public String getIndicadorTipodeResponsabilidad() {
		return indicadorTipodeResponsabilidad;
	}

	public void setIndicadorTipodeResponsabilidad(
			String indicadorTipodeResponsabilidad) {
		this.setIdIndicadorTipodeResponsabilidad(indicadorTipodeResponsabilidad);
		this.indicadorTipodeResponsabilidad = IndicadorResponsabilidad.valueOf(indicadorTipodeResponsabilidad).getDescripcion();
	}

	public String getIndicadordeConsumidorNuevo() {
		return indicadordeConsumidorNuevo;
	}

	public void setIndicadordeConsumidorNuevo(String indicadordeConsumidorNuevo) {
		this.indicadordeConsumidorNuevo = indicadordeConsumidorNuevo;
	}

	public String getResultadoFinalyAtributos() {
		return resultadoFinalyAtributos;
	}

	public void setResultadoFinalyAtributos(String resultadoFinalyAtributos) {
		this.resultadoFinalyAtributos = resultadoFinalyAtributos;
	}

	public String getIdTipodeContrato() {
		return idTipodeContrato;
	}

	public void setIdTipodeContrato(String idTipodeContrato) {
		this.idTipodeContrato = idTipodeContrato;
	}

	public String getIdIndicadorTipodeResponsabilidad() {
		return idIndicadorTipodeResponsabilidad;
	}

	public void setIdIndicadorTipodeResponsabilidad(
			String idIndicadorTipodeResponsabilidad) {
		this.idIndicadorTipodeResponsabilidad = idIndicadorTipodeResponsabilidad;
	}

}
