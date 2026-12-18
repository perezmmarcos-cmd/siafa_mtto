package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatEstatusFactura implements Serializable {

	private Long   idEstatusFactura;
	private String estatusFactura;
	private String descripcion;
	
	public FmatfTCatEstatusFactura(){
		
	}
	
	public FmatfTCatEstatusFactura(Long idEstatusFactura){
		super();
		this.idEstatusFactura = idEstatusFactura;
	}
	
	public FmatfTCatEstatusFactura(Long idEstatusFactura, String estatusFactura, String descripcion){
		super();
		this.idEstatusFactura = idEstatusFactura;
		this.estatusFactura = estatusFactura;
		this.descripcion = descripcion;
	}

	public Long getIdEstatusFactura() {
		return idEstatusFactura;
	}

	public void setIdEstatusFactura(Long idEstatusFactura) {
		this.idEstatusFactura = idEstatusFactura;
	}

	public String getEstatusFactura() {
		return estatusFactura;
	}

	public void setEstatusFactura(String estatusFactura) {
		this.estatusFactura = estatusFactura;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
