package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class ReporteRepuve implements Serializable {

//	NIV
	private String niv;
//	NCI
	private String nci;
//	CLAVE_INSTITUCION
	private Integer claveInstitucion;
//	ENTIDAD_FEDERATIVA
	private Integer entidadFederativa;
//	TIPO_MOVIMIENTO
	private Integer tipoMovimiento;
//	CLASIFICACION_VEHICULO
	private Integer clasificacionVehiculo;
//	FECHA_MOVIMIENTO
	private String fechaMovimiento; 
//	VIGENCIA_CREDITO
	private Integer vigenciaCredito;
//	FECHA_OPERACION
	private String fechaOperacion;
//	OBSERVACIONES
	private String observaciones;
//	CREDITO
	private String credito;
//	STATUS_CREDITO
	private String statusCredito;
//	DUEÑO_CARTERA
	private String duenioCartera;
//	TITULAR
	private String titular;
//	RFC
	private String rfc;
//	CALLE
	private String calle;
//	NO_EXT
	private String noExt; 
//	NO_INT
	private String noInt;
//	COLONIA
	private String colonia;
//	POBLACION
	private String poblacion; 
//	CP
	private String cp;
//	ESTADO
	private String estado;
//	ID_PROS_OPER
	private Long idProsOper;
	
	public String getNiv() {
		return niv;
	}
	public void setNiv(String niv) {
		this.niv = niv;
	}
	
	public String getNci() {
		return nci;
	}
	public void setNci(String nci) {
		this.nci = nci;
	}
	public Integer getClaveInstitucion() {
		return claveInstitucion;
	}
	public void setClaveInstitucion(Integer claveInstitucion) {
		this.claveInstitucion = claveInstitucion;
	}
	public Integer getEntidadFederativa() {
		return entidadFederativa;
	}
	public void setEntidadFederativa(Integer entidadFederativa) {
		this.entidadFederativa = entidadFederativa;
	}
	public Integer getTipoMovimiento() {
		return tipoMovimiento;
	}
	public void setTipoMovimiento(Integer tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}
	public Integer getClasificacionVehiculo() {
		return clasificacionVehiculo;
	}
	public void setClasificacionVehiculo(Integer clasificacionVehiculo) {
		this.clasificacionVehiculo = clasificacionVehiculo;
	}
	public String getFechaMovimiento() {
		return fechaMovimiento;
	}
	public void setFechaMovimiento(String fechaMovimiento) {
		this.fechaMovimiento = fechaMovimiento;
	}
	public Integer getVigenciaCredito() {
		return vigenciaCredito;
	}
	public void setVigenciaCredito(Integer vigenciaCredito) {
		this.vigenciaCredito = vigenciaCredito;
	}
	public String getFechaOperacion() {
		return fechaOperacion;
	}
	public void setFechaOperacion(String fechaOperacion) {
		this.fechaOperacion = fechaOperacion;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	public String getCredito() {
		return credito;
	}
	public void setCredito(String credito) {
		this.credito = credito;
	}
	public String getStatusCredito() {
		return statusCredito;
	}
	public void setStatusCredito(String statusCredito) {
		this.statusCredito = statusCredito;
	}
	public String getDuenioCartera() {
		return duenioCartera;
	}
	public void setDuenioCartera(String duenioCartera) {
		this.duenioCartera = duenioCartera;
	}
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public String getNoExt() {
		return noExt;
	}
	public void setNoExt(String noExt) {
		this.noExt = noExt;
	}
	public String getNoInt() {
		return noInt;
	}
	public void setNoInt(String noInt) {
		this.noInt = noInt;
	}
	public String getColonia() {
		return colonia;
	}
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}
	public String getPoblacion() {
		return poblacion;
	}
	public void setPoblacion(String poblacion) {
		this.poblacion = poblacion;
	}
	public String getCp() {
		return cp;
	}
	public void setCp(String cp) {
		this.cp = cp;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	
}