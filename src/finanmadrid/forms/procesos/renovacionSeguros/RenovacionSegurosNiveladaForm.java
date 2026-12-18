package finanmadrid.forms.procesos.renovacionSeguros;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlCargaArchivos;
import finanmadrid.persistencia.pojo.SqlConsultaRangosNivelada;

public class RenovacionSegurosNiveladaForm extends BaseForm{
	private static final long serialVersionUID = 1L;

	private String   numeroContrato;
	private List<SqlConsultaRangosNivelada> listaContrato;
	private List<SqlConsultaRangosNivelada> listaCandidatosVida;
	private List<SqlConsultaRangosNivelada> listaRetroactivosVida;
	private List<SqlConsultaRangosNivelada> listaCandidatosAuto;
	private List<SqlConsultaRangosNivelada> listaRetroactivosAuto;
	
	private Long   idOper;
	private Long   idProsOper;
	private Long   idNiveladaRangos;
	
	private String   nombreArchivoEntrada;
	private String   fechaCreacionInicio;
	private String   fechaCreacionFinal;
	private List<SqlCargaArchivos> cargaArchivoList;
	private String mensajeExito;
	private String leyendaModoAutomaticoVida;
	private String leyendaModoAutomaticoAuto;
	private String estatus; 
	private String contado;
	private String tipoPesona;
	private String visibleRenovacionIndividualNivelada;
	private String determinaContingencia;
	private String fechaFirma;
	private String rangosParametrosDias;
	
	public RenovacionSegurosNiveladaForm() {
	
	}
	
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public List<SqlConsultaRangosNivelada> getListaContrato() {
		return listaContrato;
	}
	public void setListaContrato(List<SqlConsultaRangosNivelada> listaContrato) {
		this.listaContrato = listaContrato;
	}

	public List<SqlConsultaRangosNivelada> getListaCandidatosVida() {
		return listaCandidatosVida;
	}

	public void setListaCandidatosVida(List<SqlConsultaRangosNivelada> listaCandidatosVida) {
		this.listaCandidatosVida = listaCandidatosVida;
	}

	public List<SqlConsultaRangosNivelada> getListaRetroactivosVida() {
		return listaRetroactivosVida;
	}

	public void setListaRetroactivosVida(List<SqlConsultaRangosNivelada> listaRetroactivosVida) {
		this.listaRetroactivosVida = listaRetroactivosVida;
	}

	public List<SqlConsultaRangosNivelada> getListaCandidatosAuto() {
		return listaCandidatosAuto;
	}

	public void setListaCandidatosAuto(List<SqlConsultaRangosNivelada> listaCandidatosAuto) {
		this.listaCandidatosAuto = listaCandidatosAuto;
	}

	public List<SqlConsultaRangosNivelada> getListaRetroactivosAuto() {
		return listaRetroactivosAuto;
	}

	public void setListaRetroactivosAuto(List<SqlConsultaRangosNivelada> listaRetroactivosAuto) {
		this.listaRetroactivosAuto = listaRetroactivosAuto;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdNiveladaRangos() {
		return idNiveladaRangos;
	}

	public void setIdNiveladaRangos(Long idNiveladaRangos) {
		this.idNiveladaRangos = idNiveladaRangos;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getNombreArchivoEntrada() {
		return nombreArchivoEntrada;
	}

	public void setNombreArchivoEntrada(String nombreArchivoEntrada) {
		this.nombreArchivoEntrada = nombreArchivoEntrada;
	}

	public String getFechaCreacionInicio() {
		return fechaCreacionInicio;
	}

	public void setFechaCreacionInicio(String fechaCreacionInicio) {
		this.fechaCreacionInicio = fechaCreacionInicio;
	}

	public String getFechaCreacionFinal() {
		return fechaCreacionFinal;
	}

	public void setFechaCreacionFinal(String fechaCreacionFinal) {
		this.fechaCreacionFinal = fechaCreacionFinal;
	}

	public List<SqlCargaArchivos> getCargaArchivoList() {
		if(cargaArchivoList == null) {
			cargaArchivoList = new ArrayList<SqlCargaArchivos>();
		}
		return cargaArchivoList;
	}

	public void setCargaArchivoList(List<SqlCargaArchivos> cargaArchivoList) {
		this.cargaArchivoList = cargaArchivoList;
	}

	public String getMensajeExito() {
		return mensajeExito;
	}

	public void setMensajeExito(String mensajeExito) {
		this.mensajeExito = mensajeExito;
	}

	public String getLeyendaModoAutomaticoVida() {
		return leyendaModoAutomaticoVida;
	}

	public void setLeyendaModoAutomaticoVida(String leyendaModoAutomaticoVida) {
		this.leyendaModoAutomaticoVida = leyendaModoAutomaticoVida;
	}

	public String getLeyendaModoAutomaticoAuto() {
		return leyendaModoAutomaticoAuto;
	}

	public void setLeyendaModoAutomaticoAuto(String leyendaModoAutomaticoAuto) {
		this.leyendaModoAutomaticoAuto = leyendaModoAutomaticoAuto;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getContado() {
		return contado;
	}

	public void setContado(String contado) {
		this.contado = contado;
	}

	public String getTipoPesona() {
		return tipoPesona;
	}

	public void setTipoPesona(String tipoPesona) {
		this.tipoPesona = tipoPesona;
	}

	public String getVisibleRenovacionIndividualNivelada() {
		return visibleRenovacionIndividualNivelada;
	}

	public void setVisibleRenovacionIndividualNivelada(String visibleRenovacionIndividualNivelada) {
		this.visibleRenovacionIndividualNivelada = visibleRenovacionIndividualNivelada;
	}

	public String getDeterminaContingencia() {
		return determinaContingencia;
	}

	public void setDeterminaContingencia(String determinaContingencia) {
		this.determinaContingencia = determinaContingencia;
	}

	public String getFechaFirma() {
		return fechaFirma;
	}

	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	public String getRangosParametrosDias() {
		return rangosParametrosDias;
	}

	public void setRangosParametrosDias(String rangosParametrosDias) {
		this.rangosParametrosDias = rangosParametrosDias;
	}
	
	
}
