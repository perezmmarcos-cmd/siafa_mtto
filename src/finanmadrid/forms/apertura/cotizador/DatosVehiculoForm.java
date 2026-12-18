package finanmadrid.forms.apertura.cotizador;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.beans.apertura.cotizador.DatosVehiculoBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.apertura.AperturaBaseForm;

//@SuppressWarnings("unchecked")
public class DatosVehiculoForm extends AperturaBaseForm 
{
	private static final long serialVersionUID = 1L;
	private DatosVehiculoBean vehiculo;
	private String hdidvehiculo = null;
	private String hdsession = null;
	private String noCotiza;
	private String hdfeccmb = null;
	private String hdusado = null;
	private String radUsado = null;
	private Long cboRamo = null;
	private Long cboAnio = null;
	private Long cboTipoVehiculo = null;
	private Long cboUsoVehiculo = null;
	private Long cboMarca = null;
	private Long cboModelo = null;
	private Long cboEstado = null;
	private Long cboCiudad = null;
	private String txtFechaFact = null;
	private String usoVehiculo;
	private String habilitaUsadosPM=null;
	
	private List<ClaveDescripcion> listaAnio = null;
	private List<ClaveDescripcion> listaTipoVehiculo = null;
	private List<ClaveDescripcion> listaUsoVehiculo = null;
	private List<ClaveDescripcion> listaMarca = null;
	private List<ClaveDescripcion> listaModelo = null;
	private List<ClaveDescripcion> listaRamo = null;
	private List<ClaveDescripcion> listaEstado = null;
	private List<ClaveDescripcion> listaCiudad = null;
	private String radBroker;
	private Long cveMarcaGuardada = null;
	
		
	public String getRadBroker() {
		return radBroker;
	}

	public void setRadBroker(String radBroker) {
		this.radBroker = radBroker;
	}

	public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) 
	{
		ActionErrors errores = super.validate(mapping, request);
		return errores;
	}

	public DatosVehiculoBean getVehiculo() {
		return vehiculo;
	}

	public void setVehiculo(DatosVehiculoBean vehiculo) {
		this.vehiculo = vehiculo;
	}

	public String getNoCotiza() {
		return noCotiza;
	}

	public void setNoCotiza(String noCotiza) {
		this.noCotiza = noCotiza;
	}

	
	public Long getCboRamo() {
		return cboRamo;
	}

	public void setCboRamo(Long cboRamo) {
		this.cboRamo = cboRamo;
	}

	public Long getCboAnio() {
		return cboAnio;
	}

	public void setCboAnio(Long cboAnio) {
		this.cboAnio = cboAnio;
	}

	public Long getCboTipoVehiculo() {
		return cboTipoVehiculo;
	}

	public void setCboTipoVehiculo(Long cboTipoVehiculo) {
		this.cboTipoVehiculo = cboTipoVehiculo;
	}

	public Long getCboUsoVehiculo() {
		return cboUsoVehiculo;
	}

	public void setCboUsoVehiculo(Long cboUsoVehiculo) {
		this.cboUsoVehiculo = cboUsoVehiculo;
	}

	public Long getCboMarca() {
		return cboMarca;
	}

	public void setCboMarca(Long cboMarca) {
		this.cboMarca = cboMarca;
	}

	public Long getCboModelo() {
		return cboModelo;
	}

	public void setCboModelo(Long cboModelo) {
		this.cboModelo = cboModelo;
	}

	public Long getCboEstado() {
		return cboEstado;
	}

	public void setCboEstado(Long cboEstado) {
		this.cboEstado = cboEstado;
	}

	public Long getCboCiudad() {
		return cboCiudad;
	}

	public void setCboCiudad(Long cboCiudad) {
		this.cboCiudad = cboCiudad;
	}

	public String getRadUsado() {
		return radUsado;
	}

	public void setRadUsado(String radUsado) {
		this.radUsado = radUsado;
	}

	public String getTxtFechaFact() {
		return txtFechaFact;
	}

	public void setTxtFechaFact(String txtFechaFact) {
		this.txtFechaFact = txtFechaFact;
	}

	public String getHdfeccmb() {
		return hdfeccmb;
	}

	public void setHdfeccmb(String hdfeccmb) {
		this.hdfeccmb = hdfeccmb;
	}

	public String getHdidvehiculo() {
		return hdidvehiculo;
	}

	public void setHdidvehiculo(String hdidvehiculo) {
		this.hdidvehiculo = hdidvehiculo;
	}

	public List<ClaveDescripcion> getListaAnio() {
		if(listaAnio == null)
			listaAnio = new ArrayList<ClaveDescripcion>();
		return listaAnio;
	}

	public void setListaAnio(List<ClaveDescripcion> listaAnio) {
		this.listaAnio = listaAnio;
	}

	public List<ClaveDescripcion> getListaCiudad() {
		if(listaCiudad == null)
			listaCiudad = new ArrayList<ClaveDescripcion>();
		return listaCiudad;
	}

	public void setListaCiudad(List<ClaveDescripcion> listaCiudad) {
		this.listaCiudad = listaCiudad;
	}

	public List<ClaveDescripcion> getListaEstado() {
		if(listaEstado == null)
			listaEstado = new ArrayList<ClaveDescripcion>();
		return listaEstado;
	}

	public void setListaEstado(List<ClaveDescripcion> listaEstado) {
		this.listaEstado = listaEstado;
	}

	public List<ClaveDescripcion> getListaMarca() {
		if(listaMarca == null)
			listaMarca = new ArrayList<ClaveDescripcion>();
		return listaMarca;
	}

	public void setListaMarca(List<ClaveDescripcion> listaMarca) {
		this.listaMarca = listaMarca;
	}

	public List<ClaveDescripcion> getListaModelo() {
		if(listaModelo == null)
			listaModelo = new ArrayList<ClaveDescripcion>();
		return listaModelo;
	}

	public void setListaModelo(List<ClaveDescripcion> listaModelo) {
		this.listaModelo = listaModelo;
	}

	public List<ClaveDescripcion> getListaTipoVehiculo() {
		if(listaTipoVehiculo == null)
			listaTipoVehiculo = new ArrayList<ClaveDescripcion>();
		return listaTipoVehiculo;
	}

	public void setListaTipoVehiculo(List<ClaveDescripcion> listaTipoVehiculo) {
		this.listaTipoVehiculo = listaTipoVehiculo;
	}

	public List<ClaveDescripcion> getListaUsoVehiculo() {
		if(listaUsoVehiculo == null)
			listaUsoVehiculo = new ArrayList<ClaveDescripcion>();
		return listaUsoVehiculo;
	}

	public void setListaUsoVehiculo(List<ClaveDescripcion> listaUsoVehiculo) {
		this.listaUsoVehiculo = listaUsoVehiculo;
	}

	public List<ClaveDescripcion> getListaRamo() {
		return listaRamo;
	}

	public void setListaRamo(List<ClaveDescripcion> listaRamo) {
		this.listaRamo = listaRamo;
	}

	public String getHdsession() {
		return hdsession;
	}

	public void setHdsession(String hdsession) {
		this.hdsession = hdsession;
	}

	public String getHdusado() {
		return hdusado;
	}

	public void setHdusado(String hdusado) {
		this.hdusado = hdusado;
	}

	public String getUsoVehiculo() {
		return usoVehiculo;
	}

	public void setUsoVehiculo(String usoVehiculo) {
		this.usoVehiculo = usoVehiculo;
	}

	public String getHabilitaUsadosPM() {
		return habilitaUsadosPM;
	}

	public void setHabilitaUsadosPM(String habilitaUsadosPM) {
		this.habilitaUsadosPM = habilitaUsadosPM;
	}

	public Long getCveMarcaGuardada() {
		return cveMarcaGuardada;
	}

	public void setCveMarcaGuardada(Long cveMarcaGuardada) {
		this.cveMarcaGuardada = cveMarcaGuardada;
	}
	
}

