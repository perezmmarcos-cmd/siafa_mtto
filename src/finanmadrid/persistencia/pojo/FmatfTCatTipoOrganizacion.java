package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatTipoOrganizacion  implements Serializable{
	private Long   idTipoOrganizacion;
	private String descripcion; 
	private String claveCnbv;
	
	public FmatfTCatTipoOrganizacion() {
	}

	public FmatfTCatTipoOrganizacion(Long idTipoOrganizacion) {
		this.idTipoOrganizacion = idTipoOrganizacion;
	}

	public FmatfTCatTipoOrganizacion(Long idTipoOrganizacion,
			String descripcion, String claveCnbv) {
		super();
		this.idTipoOrganizacion = idTipoOrganizacion;
		this.descripcion = descripcion;
		this.claveCnbv = claveCnbv;
	}

	public Long getIdTipoOrganizacion() {
		return idTipoOrganizacion;
	}

	public void setIdTipoOrganizacion(Long idTipoOrganizacion) {
		this.idTipoOrganizacion = idTipoOrganizacion;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getClaveCnbv() {
		return claveCnbv;
	}

	public void setClaveCnbv(String claveCnbv) {
		this.claveCnbv = claveCnbv;
	}
	
}
