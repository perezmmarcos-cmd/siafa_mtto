package finanmadrid.forms.pld;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

@SuppressWarnings("serial")
public class PldCargaSolicitudForm extends BaseForm {
	private String idProsOper;

	private Long comboOrigenRecursosTitular;
	private Long comboOrigenRecursosAval;
	
	private List<ClaveDescripcion> listaOrigenRecursos;
	
	private String tipoManejoEfectivo;
	private String recursoDestinatario;
	private String relacionClienteTercero;
	private String razonTercero;
	private String aportacionUnicaTercero;
	private String clientePoliExpuesto;
	private String nombreAsociaExpuesto;
	
	private String avalPoliExpuesto;
	private String nombreAsociaExpuestoAval;
	
	private String combopolitiExpTitular_SI_NO;
	private String combopolitiExpSocio_SI_NO;
	private String combopolitiExpAval_SI_NO;
	private String combopolitiExpSocio_aval_SI_NO;
	
	private String comboEfectivoOtros;
	private String comboPropiedadClientesTerceros;
	private String mensajeValidacionCamposPld;

	private String cargoAsociaExpuesto;
	private String cargoAsociaExpuestoAval;
	private String entidad;
	
	private String paternoRels;
	private String maternoRels;
	private String nombreRels;
	
	private Long cboParientesPep;
	private List<ClaveDescripcion> listaParientesPep;
	private Long cboPuestoPep;
	private List<ClaveDescripcion> listaPuestoPep;
	
	private Long cboPuestoPepExtranjero;
	private List<ClaveDescripcion> listaPuestoPepExtranjero;
	private String relacionExtranjeroRels;
	
	private String ocultaGuardar = "";
	
	

	public String getOcultaGuardar() {
		return ocultaGuardar;
	}

	public void setOcultaGuardar(String ocultaGuardar) {
		this.ocultaGuardar = ocultaGuardar;
	}

	public Long getCboPuestoPep() {
		return cboPuestoPep;
	}

	public void setCboPuestoPep(Long cboPuestoPep) {
		this.cboPuestoPep = cboPuestoPep;
	}

	public List<ClaveDescripcion> getListaPuestoPep() {
		return listaPuestoPep;
	}

	public void setListaPuestoPep(List<ClaveDescripcion> listaPuestoPep) {
		this.listaPuestoPep = listaPuestoPep;
	}

	public String getRelacionExtranjeroRels() {
		return relacionExtranjeroRels;
	}

	public void setRelacionExtranjeroRels(String relacionExtranjeroRels) {
		this.relacionExtranjeroRels = relacionExtranjeroRels;
	}

	public Long getCboParientesPep() {
		return cboParientesPep;
	}

	public void setCboParientesPep(Long cboParientesPep) {
		this.cboParientesPep = cboParientesPep;
	}

	public List<ClaveDescripcion> getListaParientesPep() {
		return listaParientesPep;
	}

	public void setListaParientesPep(List<ClaveDescripcion> listaParientesPep) {
		this.listaParientesPep = listaParientesPep;
	}

	public Long getCboPuestoPepExtranjero() {
		return cboPuestoPepExtranjero;
	}

	public void setCboPuestoPepExtranjero(Long cboPuestoPepExtranjero) {
		this.cboPuestoPepExtranjero = cboPuestoPepExtranjero;
	}

	public List<ClaveDescripcion> getListaPuestoPepExtranjero() {
		return listaPuestoPepExtranjero;
	}

	public void setListaPuestoPepExtranjero(
			List<ClaveDescripcion> listaPuestoPepExtranjero) {
		this.listaPuestoPepExtranjero = listaPuestoPepExtranjero;
	}

	public String getPaternoRels() {
		return paternoRels;
	}

	public void setPaternoRels(String paternoRels) {
		this.paternoRels = paternoRels;
	}

	public String getMaternoRels() {
		return maternoRels;
	}

	public void setMaternoRels(String maternoRels) {
		this.maternoRels = maternoRels;
	}

	public String getNombreRels() {
		return nombreRels;
	}

	public void setNombreRels(String nombreRels) {
		this.nombreRels = nombreRels;
	}

	

	public String getEntidad() {
		return entidad;
	}

	public void setEntidad(String entidad) {
		this.entidad = entidad;
	}

	public String getCargoAsociaExpuesto() {
		return cargoAsociaExpuesto;
	}

	public void setCargoAsociaExpuesto(String cargoAsociaExpuesto) {
		this.cargoAsociaExpuesto = cargoAsociaExpuesto;
	}

	public String getCargoAsociaExpuestoAval() {
		return cargoAsociaExpuestoAval;
	}

	public void setCargoAsociaExpuestoAval(String cargoAsociaExpuestoAval) {
		this.cargoAsociaExpuestoAval = cargoAsociaExpuestoAval;
	}

	public String getMensajeValidacionCamposPld() {
		return mensajeValidacionCamposPld;
	}

	public void setMensajeValidacionCamposPld(String mensajeValidacionCamposPld) {
		this.mensajeValidacionCamposPld = mensajeValidacionCamposPld;
	}

	public String getComboEfectivoOtros() {
		return comboEfectivoOtros;
	}

	public void setComboEfectivoOtros(String comboEfectivoOtros) {
		this.comboEfectivoOtros = comboEfectivoOtros;
	}

	public String getComboPropiedadClientesTerceros() {
		return comboPropiedadClientesTerceros;
	}

	public void setComboPropiedadClientesTerceros(
			String comboPropiedadClientesTerceros) {
		this.comboPropiedadClientesTerceros = comboPropiedadClientesTerceros;
	}

	public List<ClaveDescripcion> getListaOrigenRecursos() {
		if(listaOrigenRecursos==null){
			listaOrigenRecursos = new ArrayList<ClaveDescripcion>();
		}
		return listaOrigenRecursos;
	}

	public void setListaOrigenRecursos(List<ClaveDescripcion> listaOrigenRecursos) {
		this.listaOrigenRecursos = listaOrigenRecursos;
	}

	public Long getComboOrigenRecursosTitular() {
		return comboOrigenRecursosTitular;
	}

	public void setComboOrigenRecursosTitular(Long comboOrigenRecursosTitular) {
		this.comboOrigenRecursosTitular = comboOrigenRecursosTitular;
	}

	public String getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getTipoManejoEfectivo() {
		return tipoManejoEfectivo;
	}

	public void setTipoManejoEfectivo(String tipoManejoEfectivo) {
		this.tipoManejoEfectivo = tipoManejoEfectivo;
	}

	public String getRecursoDestinatario() {
		return recursoDestinatario;
	}

	public void setRecursoDestinatario(String recursoDestinatario) {
		this.recursoDestinatario = recursoDestinatario;
	}

	public String getRelacionClienteTercero() {
		return relacionClienteTercero;
	}

	public void setRelacionClienteTercero(String relacionClienteTercero) {
		this.relacionClienteTercero = relacionClienteTercero;
	}

	public String getRazonTercero() {
		return razonTercero;
	}

	public void setRazonTercero(String razonTercero) {
		this.razonTercero = razonTercero;
	}

	public String getAportacionUnicaTercero() {
		return aportacionUnicaTercero;
	}

	public void setAportacionUnicaTercero(String aportacionUnicaTercero) {
		this.aportacionUnicaTercero = aportacionUnicaTercero;
	}

	public String getClientePoliExpuesto() {
		return clientePoliExpuesto;
	}

	public void setClientePoliExpuesto(String clientePoliExpuesto) {
		this.clientePoliExpuesto = clientePoliExpuesto;
	}

	public String getNombreAsociaExpuesto() {
		return nombreAsociaExpuesto;
	}

	public void setNombreAsociaExpuesto(String nombreAsociaExpuesto) {
		this.nombreAsociaExpuesto = nombreAsociaExpuesto;
	}

	public String getAvalPoliExpuesto() {
		return avalPoliExpuesto;
	}

	public void setAvalPoliExpuesto(String avalPoliExpuesto) {
		this.avalPoliExpuesto = avalPoliExpuesto;
	}

	public String getNombreAsociaExpuestoAval() {
		return nombreAsociaExpuestoAval;
	}

	public void setNombreAsociaExpuestoAval(String nombreAsociaExpuestoAval) {
		this.nombreAsociaExpuestoAval = nombreAsociaExpuestoAval;
	}

	public Long getComboOrigenRecursosAval() {
		return comboOrigenRecursosAval;
	}

	public void setComboOrigenRecursosAval(Long comboOrigenRecursosAval) {
		this.comboOrigenRecursosAval = comboOrigenRecursosAval;
	}

	public String getCombopolitiExpTitular_SI_NO() {
		return combopolitiExpTitular_SI_NO;
	}

	public void setCombopolitiExpTitular_SI_NO(String combopolitiExpTitularSINO) {
		combopolitiExpTitular_SI_NO = combopolitiExpTitularSINO;
	}

	public String getCombopolitiExpSocio_SI_NO() {
		return combopolitiExpSocio_SI_NO;
	}

	public void setCombopolitiExpSocio_SI_NO(String combopolitiExpSocioSINO) {
		combopolitiExpSocio_SI_NO = combopolitiExpSocioSINO;
	}

	public String getCombopolitiExpAval_SI_NO() {
		return combopolitiExpAval_SI_NO;
	}

	public void setCombopolitiExpAval_SI_NO(String combopolitiExpAvalSINO) {
		combopolitiExpAval_SI_NO = combopolitiExpAvalSINO;
	}

	public String getCombopolitiExpSocio_aval_SI_NO() {
		return combopolitiExpSocio_aval_SI_NO;
	}

	public void setCombopolitiExpSocio_aval_SI_NO(String combopolitiExpSocioAvalSINO) {
		combopolitiExpSocio_aval_SI_NO = combopolitiExpSocioAvalSINO;
	}
	
	
}
