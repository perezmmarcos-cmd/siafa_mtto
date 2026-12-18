package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class PropietarioPeriodoFactura implements Serializable {

	private Long 	idPropietario;
	private String 	descripcion;
	private Long 	idPeriodo;
	private Long 	idEstatusFactura;
	private Long 	conta;
	
	public PropietarioPeriodoFactura(){
		super();
	}
	
	public PropietarioPeriodoFactura(Long idPropietario, Long idPeriodo, Long idEstatusFactura){
		this.idPropietario = idPropietario;
		this.idPeriodo = idPeriodo;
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

	public Long getConta() {
		return conta;
	}

	public void setConta(Long conta) {
		this.conta = conta;
	}

	public Long getIdEstatusFactura() {
		return idEstatusFactura;
	}

	public void setIdEstatusFactura(Long idEstatusFactura) {
		this.idEstatusFactura = idEstatusFactura;
	}



	
	
}
