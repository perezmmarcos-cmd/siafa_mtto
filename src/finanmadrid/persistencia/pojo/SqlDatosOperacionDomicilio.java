package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlDatosOperacionDomicilio implements Serializable{

	private Long idProsOper;
	private Long idOper;
	private String rfc;
	private String estatusOperacion;
	private String calle;
	private String numeroExt;
	private String numeroInt;
	private String colonia;
	private String estado;
	private String ciudad;
	private String cp;
	private Long   idTiposDomicilios;
	private String idAsentaCpcons;
	
	public SqlDatosOperacionDomicilio(Long idProsOper, Long idOper, String rfc,
			String estatusOperacion, String calle, String numeroExt,
			String numeroInt, String colonia, String estado, String ciudad,
			String cp, Long idTiposDomicilios) {
		super();
		this.idProsOper = idProsOper;
		this.idOper = idOper;
		this.rfc = rfc;
		this.estatusOperacion = estatusOperacion;
		this.calle = calle;
		this.numeroExt = numeroExt;
		this.numeroInt = numeroInt;
		this.colonia = colonia;
		this.estado = estado;
		this.ciudad = ciudad;
		this.cp = cp;
		this.idTiposDomicilios = idTiposDomicilios;
	}

	public Long getIdTiposDomicilios() {
		return idTiposDomicilios;
	}

	public void setIdTiposDomicilios(Long idTiposDomicilios) {
		this.idTiposDomicilios = idTiposDomicilios;
	}

	public SqlDatosOperacionDomicilio(Long idProsOper) {
		super();
		this.idProsOper = idProsOper;
	}
	
	public SqlDatosOperacionDomicilio() {
		
	}
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getEstatusOperacion() {
		return estatusOperacion;
	}
	public void setEstatusOperacion(String estatusOperacion) {
		this.estatusOperacion = estatusOperacion;
	}
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public String getNumeroExt() {
		return numeroExt;
	}
	public void setNumeroExt(String numeroExt) {
		this.numeroExt = numeroExt;
	}
	public String getNumeroInt() {
		return numeroInt;
	}
	public void setNumeroInt(String numeroInt) {
		this.numeroInt = numeroInt;
	}
	public String getColonia() {
		return colonia;
	}
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	public String getCp() {
		return cp;
	}
	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getIdAsentaCpcons() {
		return idAsentaCpcons;
	}

	public void setIdAsentaCpcons(String idAsentaCpcons) {
		this.idAsentaCpcons = idAsentaCpcons;
	}
	
	
}
