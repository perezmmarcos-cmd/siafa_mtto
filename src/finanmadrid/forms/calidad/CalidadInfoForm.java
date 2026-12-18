package finanmadrid.forms.calidad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.autorizaciones.temp.BuroCreditoSolicitante;
import finanmadrid.beans.autorizaciones.temp.BuroSolicitudesAnteriores;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.ConsultaTotalApertura;
import finanmadrid.persistencia.pojo.SqlRefPersonales;

public class CalidadInfoForm extends BaseForm {
	private static final long serialVersionUID = 1L;

	private Long idProsOper;
	private List<ConsultaTotalApertura> listaInfo;
	
	private String telefonoTitular;
	private String vehiculo;
	private String nombre;
	private String domicilio;
	private String direccionLaboral;
	private String laborales;

	private List<BuroSolicitudesAnteriores> buroSolicitudesAnteriores;
	private List<BuroCreditoSolicitante> solicitantesBuroCredito;
	private boolean selectedAutenticado;
	
	List<SqlRefPersonales> listaReferencias;
	
	public List<SqlRefPersonales> getListaReferencias() {
		if(listaReferencias == null){
			listaReferencias =new ArrayList<SqlRefPersonales>();
		} 
		return listaReferencias;
	}
	public void setListaReferencias(List<SqlRefPersonales> listaReferencias) {
		this.listaReferencias = listaReferencias;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getTelefonoTitular() {
		return telefonoTitular;
	}
	public void setTelefonoTitular(String telefonoTitular) {
		this.telefonoTitular = telefonoTitular;
	}
	public String getVehiculo() {
		return vehiculo;
	}
	public void setVehiculo(String vehiculo) {
		this.vehiculo = vehiculo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDomicilio() {
		return domicilio;
	}
	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}
	public String getDireccionLaboral() {
		return direccionLaboral;
	}
	public void setDireccionLaboral(String direccionLaboral) {
		this.direccionLaboral = direccionLaboral;
	}
	public String getLaborales() {
		return laborales;
	}
	public void setLaborales(String laborales) {
		this.laborales = laborales;
	}
	public List<BuroSolicitudesAnteriores> getBuroSolicitudesAnteriores() {
			if(buroSolicitudesAnteriores==null){
				buroSolicitudesAnteriores = new ArrayList<BuroSolicitudesAnteriores>();
			}
		return buroSolicitudesAnteriores;
	}
	public void setBuroSolicitudesAnteriores(
			List<BuroSolicitudesAnteriores> buroSolicitudesAnteriores) {
		this.buroSolicitudesAnteriores = buroSolicitudesAnteriores;
	}
	public List<BuroCreditoSolicitante> getSolicitantesBuroCredito() {
		if(solicitantesBuroCredito ==null){
			solicitantesBuroCredito = new ArrayList<BuroCreditoSolicitante>();
		}
		return solicitantesBuroCredito;
	}
	public void setSolicitantesBuroCredito(
			List<BuroCreditoSolicitante> solicitantesBuroCredito) {
		this.solicitantesBuroCredito = solicitantesBuroCredito;
	}
	public boolean isSelectedAutenticado() {
		return selectedAutenticado;
	}
	public void setSelectedAutenticado(boolean selectedAutenticado) {
		this.selectedAutenticado = selectedAutenticado;
	}
	public List<ConsultaTotalApertura> getListaInfo() {
		if(listaInfo == null){
			listaInfo = new ArrayList<ConsultaTotalApertura>();
		}
		return listaInfo;
	}
	public void setListaInfo(List<ConsultaTotalApertura> listaInfo) {
		this.listaInfo = listaInfo;
	}
	
	
}