package finanmadrid.beans.solicitud;

import java.util.List;

import finanmadrid.bo.VO.ValueObject;

@SuppressWarnings("unchecked")
public class SolicitudBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private PersonaBean persona;
	private DepositarioBean depositario;
	private List documentos;
	private List vehiculos;
	private List cotizaciones;
	private List observaciones;
	public PersonaBean getPersona() {
		return persona;
	}
	public void setPersona(PersonaBean persona) {
		this.persona = persona;
	}
	public List getDocumentos() {
		return documentos;
	}
	public void setDocumentos(List documentos) {
		this.documentos = documentos;
	}

	public List getVehiculos() {
		return vehiculos;
	}
	public void setVehiculos(List vehiculos) {
		this.vehiculos = vehiculos;
	}
	public List getCotizaciones() {
		return cotizaciones;
	}
	public void setCotizaciones(List cotizaciones) {
		this.cotizaciones = cotizaciones;
	}
	public DepositarioBean getDepositario() {
		return depositario;
	}
	public void setDepositario(DepositarioBean depositario) {
		this.depositario = depositario;
	}
	public List getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(List observaciones) {
		this.observaciones = observaciones;
	}
}
