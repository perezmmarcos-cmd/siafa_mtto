package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ	28/08/2017
 * @version 1.0	Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteIndicadoresCobros implements Serializable {

	private Long idOper;
	private String numContrato;
	private String titular;
	private Double importe;
	private Double cobrado;
	private Double diferencia;
	private String fechaUltimoCobro;
	
	public SqlReporteIndicadoresCobros(){
		super();
	}

	public SqlReporteIndicadoresCobros(Long idOper, String numContrato, 
			String titular, Double importe, Double cobrado, Double diferencia,
			String fechaUltimoCobro) {
		super();
		this.numContrato = numContrato;
		this.idOper = idOper;
		this.titular = titular;
		this.importe = importe;
		this.cobrado = cobrado;
		this.diferencia = diferencia;
		this.fechaUltimoCobro = fechaUltimoCobro;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	public String getNumContrato() {
		return numContrato;
	}

	public void setNumContrato(String numContrato) {
		this.numContrato = numContrato;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public Double getImporte() {
		return importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public Double getCobrado() {
		return cobrado;
	}

	public void setCobrado(Double cobrado) {
		this.cobrado = cobrado;
	}

	public Double getDiferencia() {
		return diferencia;
	}

	public void setDiferencia(Double diferencia) {
		this.diferencia = diferencia;
	}

	public String getFechaUltimoCobro() {
		return fechaUltimoCobro;
	}

	public void setFechaUltimoCobro(String fechaUltimoCobro) {
		this.fechaUltimoCobro = fechaUltimoCobro;
	}

}

