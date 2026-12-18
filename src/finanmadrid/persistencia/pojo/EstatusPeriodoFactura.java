package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class EstatusPeriodoFactura implements Serializable {

	private Long idEstatusFactura;
	private Long idPropietario;
	private Long idPeriodo;
	private String descripcion;
	
	public EstatusPeriodoFactura(){
		super();
	}
	
	public EstatusPeriodoFactura(Long idEstatusFactura, Long idPropietario, Long idPeriodo){
		this.idEstatusFactura = idEstatusFactura;
		this.idPropietario = idPropietario;
		this.idPeriodo = idPeriodo;
	}

	public Long getIdEstatusFactura() {
		return idEstatusFactura;
	}

	public void setIdEstatusFactura(Long idEstatusFactura) {
		this.idEstatusFactura = idEstatusFactura;
	}

	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
