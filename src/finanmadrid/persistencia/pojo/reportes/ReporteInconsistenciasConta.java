package finanmadrid.persistencia.pojo.reportes;

public class ReporteInconsistenciasConta {
	
	private 	RptInconsistenciasContaId id;	//	(1) - id (llave compuesta)
	private 	Long	propietario;			//	(2) - propietario
	private 	String	contrato;				//	(3) - contrato
	private 	String 	estatus;				// 	(4) - estatus
	private 	String	fechaExigibilidad;		// 	(5) - fechaExigibilidad
	private		Double	interes;				// 	(6) - interes
	private		Double	iva;				// 	(6) - iva
	private 	Double	provIntereses;			// 	(7) - provIntereses
	private 	Double	provIva;				// 	(8) - provIva
	private		Double	cobroInteres;			// 	(9) - cobroIntereses
	private		Double 	cobroIva;				// 	(10)- cobroIva
	
	
	public RptInconsistenciasContaId getId() {
		return id;
	}
	public void setId(RptInconsistenciasContaId id) {
		this.id = id;
	}
	public Long getPropietario() {
		return propietario;
	}
	public void setPropietario(Long propietario) {
		this.propietario = propietario;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public String getFechaExigibilidad() {
		return fechaExigibilidad;
	}
	public void setFechaExigibilidad(String fechaExigibilidad) {
		this.fechaExigibilidad = fechaExigibilidad;
	}
	public Double getInteres() {
		return interes;
	}
	public void setInteres(Double interes) {
		this.interes = interes;
	}
	public Double getIva() {
		return iva;
	}
	public void setIva(Double iva) {
		this.iva = iva;
	}
	public Double getProvIntereses() {
		return provIntereses;
	}
	public void setProvIntereses(Double provIntereses) {
		this.provIntereses = provIntereses;
	}
	public Double getProvIva() {
		return provIva;
	}
	public void setProvIva(Double provIva) {
		this.provIva = provIva;
	}
	public Double getCobroInteres() {
		return cobroInteres;
	}
	public void setCobroInteres(Double cobroInteres) {
		this.cobroInteres = cobroInteres;
	}
	public Double getCobroIva() {
		return cobroIva;
	}
	public void setCobroIva(Double cobroIva) {
		this.cobroIva = cobroIva;
	}

}
