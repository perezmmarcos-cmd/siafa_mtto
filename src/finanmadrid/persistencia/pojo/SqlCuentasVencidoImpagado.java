package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlCuentasVencidoImpagado  implements Serializable {
	private static final long serialVersionUID = 1L;
	private SqlCuentasVencidoImpagadoId id;
	private Double interesTabla;
	private Double ivaTabla;
	private String propietario;
	private Double interesCobrado;
	private Double ivaCobrado;
	private String estatus;
	private Double interesConta;
	private Double ivaConta;
	private String estatusCartera;

	private String tipoAplicacion2;
	private Long idOper2;
	private Long numeroRecibo2;
	
	private String numeroContrato;
	private String fechaVencimiento;

	public SqlCuentasVencidoImpagado(SqlCuentasVencidoImpagadoId id,
			Double interesTabla, Double ivaTabla, String propietario,
			Double interesCobrado, Double ivaCobrado, String estatus,
			Double interesConta, Double ivaConta, String estatusCartera,
			String tipoAplicacion2, Long idOper2, Long numeroRecibo2,
			String numeroContrato, String fechaVencimiento) {
		super();
		this.id = id;
		this.interesTabla = interesTabla;
		this.ivaTabla = ivaTabla;
		this.propietario = propietario;
		this.interesCobrado = interesCobrado;
		this.ivaCobrado = ivaCobrado;
		this.estatus = estatus;
		this.interesConta = interesConta;
		this.ivaConta = ivaConta;
		this.estatusCartera = estatusCartera;
		this.tipoAplicacion2 = tipoAplicacion2;
		this.idOper2 = idOper2;
		this.numeroRecibo2 = numeroRecibo2;
		this.numeroContrato = numeroContrato;
		this.fechaVencimiento = fechaVencimiento;
	}

	public void setNumeroRecibo2(Long numeroRecibo2) {
		this.numeroRecibo2 = numeroRecibo2;
	}

	public SqlCuentasVencidoImpagado(){
		
	}

	public SqlCuentasVencidoImpagadoId getId() {
		return id;
	}

	public void setId(SqlCuentasVencidoImpagadoId id) {
		this.id = id;
	}

	public Double getInteresTabla() {
		return interesTabla;
	}

	public void setInteresTabla(Double interesTabla) {
		this.interesTabla = interesTabla;
	}

	public Double getIvaTabla() {
		return ivaTabla;
	}

	public void setIvaTabla(Double ivaTabla) {
		this.ivaTabla = ivaTabla;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public Double getInteresCobrado() {
		return interesCobrado;
	}

	public void setInteresCobrado(Double interesCobrado) {
		this.interesCobrado = interesCobrado;
	}

	public Double getIvaCobrado() {
		return ivaCobrado;
	}

	public void setIvaCobrado(Double ivaCobrado) {
		this.ivaCobrado = ivaCobrado;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Double getInteresConta() {
		return interesConta;
	}

	public void setInteresConta(Double interesConta) {
		this.interesConta = interesConta;
	}

	public Double getIvaConta() {
		return ivaConta;
	}

	public void setIvaConta(Double ivaConta) {
		this.ivaConta = ivaConta;
	}

	public String getEstatusCartera() {
		return estatusCartera;
	}

	public void setEstatusCartera(String estatusCartera) {
		this.estatusCartera = estatusCartera;
	}

	public Long getIdOper2() {
		return idOper2;
	}

	public void setIdOper2(Long idOper2) {
		this.idOper2 = idOper2;
	}

	public Long getNumeroRecibo2() {
		return numeroRecibo2;
	}

	public String getTipoAplicacion2() {
		return tipoAplicacion2;
	}

	public void setTipoAplicacion2(String tipoAplicacion2) {
		this.tipoAplicacion2 = tipoAplicacion2;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	
}
