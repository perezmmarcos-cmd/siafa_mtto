package finanmadrid.persistencia.pojo.reportesCIBanco;

import java.io.Serializable;

import finanmadrid.persistencia.pojo.FmatfTGarantiaRugIdRpt;

public class SqlDatosRepRUG implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private FmatfTGarantiaRugIdRpt id;
	private 
		String fechaActivacion,
				nombre,
				apellidoPaterno,
				apellidoMaterno,
			    estatusCredito,
			    descVehiculo,
			    propietario,
			    folioRug,
			    fechaInscrRug,
			    estatusRug,
			    denominacionRazonSocial;
	private Float 		valorGarantia;
	private Float 		importeFinanciado;
//	private Integer		statusGarantia;


	public String getFechaActivacion() {
		return fechaActivacion;
	}


	public FmatfTGarantiaRugIdRpt getId() {
		return id;
	}


	public void setId(FmatfTGarantiaRugIdRpt id) {
		this.id = id;
	}


	public void setFechaActivacion(String fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getApellidoPaterno() {
		return apellidoPaterno;
	}


	public void setApellidoPaterno(String apellidoPaterno) {
		this.apellidoPaterno = apellidoPaterno;
	}


	public String getApellidoMaterno() {
		return apellidoMaterno;
	}


	public void setApellidoMaterno(String apellidoMaterno) {
		this.apellidoMaterno = apellidoMaterno;
	}


	public String getEstatusCredito() {
		return estatusCredito;
	}


	public void setEstatusCredito(String estatusCredito) {
		this.estatusCredito = estatusCredito;
	}


	public String getDescVehiculo() {
		return descVehiculo;
	}


	public void setDescVehiculo(String descVehiculo) {
		this.descVehiculo = descVehiculo;
	}


	public String getPropietario() {
		return propietario;
	}


	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}


	public String getFolioRug() {
		return folioRug;
	}


	public void setFolioRug(String folioRug) {
		this.folioRug = folioRug;
	}


	public String getFechaInscrRug() {
		return fechaInscrRug;
	}


	public void setFechaInscrRug(String fechaInscrRug) {
		this.fechaInscrRug = fechaInscrRug;
	}


	public String getEstatusRug() {
		return estatusRug;
	}


	public void setEstatusRug(String estatusRug) {
		this.estatusRug = estatusRug;
	}


	public String getDenominacionRazonSocial() {
		return denominacionRazonSocial;
	}


	public void setDenominacionRazonSocial(String denominacionRazonSocial) {
		this.denominacionRazonSocial = denominacionRazonSocial;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	public void setValorGarantia(Float valorGarantia) {
		this.valorGarantia = valorGarantia;
	}


	public Float getValorGarantia() {
		return valorGarantia;
	}


	public Float getImporteFinanciado() {
		return importeFinanciado;
	}


	public void setImporteFinanciado(Float valorVehiculo) {
		this.importeFinanciado = valorVehiculo;
	}

//	public Integer getStatusGarantia() {
//		return statusGarantia;
//	}
//
//
//	public void setStatusGarantia(Integer statusGarantia) {
//		this.statusGarantia = statusGarantia;
//	}


//	@Override
//	public int compareTo(SqlDatosRepRUG o) {
//		// TODO Auto-generated method stub
//		return this.contrato.compareTo(o.getContrato());
//	}
	
	
		
}
