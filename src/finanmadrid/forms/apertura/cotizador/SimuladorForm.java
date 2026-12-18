package finanmadrid.forms.apertura.cotizador;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.amortizador.Aplazable;
import finanmadrid.comun.dominio.ClaveDescripcion;

//@SuppressWarnings("unchecked")
public class SimuladorForm extends CotizadorForm implements Aplazable{
	private static final long serialVersionUID = 1L;
	
	private String paysTp;
	private String viewDoc;
	private String hdidvehiculo;
	private String txtFechaNacimiento;
	private String txtFechFactura;
	private Long cboCiudad;
	private Long cboEstado;
	private String radUsado;
	private Long cboRamo;
	private Long cboAnio;
	private Long cboTipoVehiculo;
	private Long cboUsoVehiculo;
	private Long cboMarca;
	private Long cboModelo;
	
	private String radBroker;
	private Long cboUso;
	private String urlCotiza;
	private Long codPost;

	private List<ClaveDescripcion> listaEstado;	
	private List<ClaveDescripcion> listaCiudad;
	private List<ClaveDescripcion> listaRamo;  	
	private List<ClaveDescripcion> listaAnio;
	private List<ClaveDescripcion> listaTipoVehiculo;
	private List<ClaveDescripcion> listaUsoVehiculo;
	private List<ClaveDescripcion> listaMarca;
	private List<ClaveDescripcion> listaModelo;
	private String isTipoSeguro;
	private String comisioInterIva;
	
	private String habilita;
	
	private String apagarAnualNivelado;

	
	public String getApagarAnualNivelado() {
		return apagarAnualNivelado;
	}

	public void setApagarAnualNivelado(String apagarAnualNivelado) {
		this.apagarAnualNivelado = apagarAnualNivelado;
	}

	public String getIsTipoSeguro() {
		return isTipoSeguro;
	}

	public void setIsTipoSeguro(String isTipoSeguro) {
		this.isTipoSeguro = isTipoSeguro;
	}

	
	
	public String getPaysTp() {
		return paysTp;
	}
	public void setPaysTp(String paysTp) {
		this.paysTp = paysTp;
	}
	
	public String getViewDoc() {
		return viewDoc;
	}
	public void setViewDoc(String viewDoc) {
		this.viewDoc = viewDoc;
	}
	
	public String getRadUsado() {
		return radUsado;
	}
	public void setRadUsado(String radUsado) {
		this.radUsado = radUsado;
	}
	public List<ClaveDescripcion> getListaRamo() {
		if (listaRamo == null){
			listaRamo = new ArrayList<ClaveDescripcion>();
		}
		return listaRamo;
	}
	public void setListaRamo(List<ClaveDescripcion> listaRamo) {
		this.listaRamo = listaRamo;
	}
	public List<ClaveDescripcion> getListaAnio() {
		if (listaAnio == null){
			listaAnio = new ArrayList<ClaveDescripcion>();
		}
		return listaAnio;
	}
	public void setListaAnio(List<ClaveDescripcion> listaAnio) {
		this.listaAnio = listaAnio;
	}
	public List<ClaveDescripcion> getListaTipoVehiculo() {
		if (listaTipoVehiculo == null){
			listaTipoVehiculo = new ArrayList<ClaveDescripcion>();
		}
		return listaTipoVehiculo;
	}
	public void setListaTipoVehiculo(List<ClaveDescripcion> listaTipoVehiculo) {
		this.listaTipoVehiculo = listaTipoVehiculo;
	}
	public List<ClaveDescripcion> getListaUsoVehiculo() {
		if (listaUsoVehiculo == null){
			listaUsoVehiculo = new ArrayList<ClaveDescripcion>();
		}
		return listaUsoVehiculo;
	}
	public void setListaUsoVehiculo(List<ClaveDescripcion> listaUsoVehiculo) {
		this.listaUsoVehiculo = listaUsoVehiculo;
	}
	public List<ClaveDescripcion> getListaMarca() {
		if (listaMarca == null){
			listaMarca = new ArrayList<ClaveDescripcion>();
		}
		return listaMarca;
	}
	public void setListaMarca(List<ClaveDescripcion> listaMarca) {
		this.listaMarca = listaMarca;
	}
	public List<ClaveDescripcion> getListaModelo() {
		if (listaModelo == null){
			listaModelo = new ArrayList<ClaveDescripcion>();
		}
		return listaModelo;
	}
	public void setListaModelo(List<ClaveDescripcion> listaModelo) {
		this.listaModelo = listaModelo;
	}
	public String getTxtFechaNacimiento() {
		return txtFechaNacimiento;
	}
	public void setTxtFechaNacimiento(String txtFechaNacimiento) {
		this.txtFechaNacimiento = txtFechaNacimiento;
	}
	public List<ClaveDescripcion> getListaEstado() {
		if (listaEstado == null){
			listaEstado = new ArrayList<ClaveDescripcion>();
		}
		return listaEstado;
	}
	public void setListaEstado(List<ClaveDescripcion> listaEstado) {
		this.listaEstado = listaEstado;
	}
	public List<ClaveDescripcion> getListaCiudad() {
		if (listaCiudad == null){
			listaCiudad = new ArrayList<ClaveDescripcion>();
		}
		return listaCiudad;
	}
	public void setListaCiudad(List<ClaveDescripcion> listaCiudad) {
		this.listaCiudad = listaCiudad;
	}
	public String getHdtipousuario() {
		return getTipoPersona();
	}

	public void setHdtipousuario(String hdtipousuario) {
		setTipoPersona(hdtipousuario);
	}

	public String getHdidvehiculo() {
		return hdidvehiculo;
	}
	
	public void setHdidvehiculo(String hdidvehiculo) {
		this.hdidvehiculo = hdidvehiculo;
	}

	public String getHdusado() {
		return radUsado;
	}

	public void setHdusado(String hdusado) {
		radUsado = hdusado;
	}
	public String getTxtFechFactura() {
		return txtFechFactura;
	}
	public void setTxtFechFactura(String txtFechFactura) {
		this.txtFechFactura = txtFechFactura;
	}
	public Long getCboCiudad() {
		return cboCiudad;
	}
	public void setCboCiudad(Long cboCiudad) {
		this.cboCiudad = cboCiudad;
	}
	public Long getCboEstado() {
		return cboEstado;
	}
	public void setCboEstado(Long cboEstado) {
		this.cboEstado = cboEstado;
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

	public String getRadBroker() {
		return radBroker;
	}

	public void setRadBroker(String radBroker) {
		this.radBroker = radBroker;
	}

	public Long getCboUso() {
		return cboUso;
	}

	public void setCboUso(Long cboUso) {
		this.cboUso = cboUso;
	}

	public String getUrlCotiza() {
		return urlCotiza;
	}

	public void setUrlCotiza(String urlCotiza) {
		this.urlCotiza = urlCotiza;
	}

	public Long getCodPost() {
		return codPost;
	}

	public void setCodPost(Long codPost) {
		this.codPost = codPost;
	}

	public String getComisioInterIva() {
		return comisioInterIva;
	}

	public void setComisioInterIva(String comisioInterIva) {
		this.comisioInterIva = comisioInterIva;
	}

	public String getHabilita() {
		return habilita;
	}

	public void setHabilita(String habilita) {
		if(habilita==null||"".equals(habilita))
			this.habilita="NO";
		else
			this.habilita = habilita;
	}

}
