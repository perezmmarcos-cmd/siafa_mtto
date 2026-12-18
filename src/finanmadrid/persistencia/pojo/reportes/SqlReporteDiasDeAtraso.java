package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ	
 * @since 19/07/2017
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteDiasDeAtraso implements Serializable {

	private String 	contrato;   
	private String 	fechaVencimientoPago;
	private Long 	mesesAtraso;
	private Long 	diasDeAtraso;
	private String 	tipoCartera; 
	
	public SqlReporteDiasDeAtraso(){
		super();
	}
	
	public SqlReporteDiasDeAtraso(String contrato){
		super();
		this.contrato = contrato;
	}

	public SqlReporteDiasDeAtraso(String contrato, String fechaVencimientoPago,
			Long mesesAtraso, Long diasDeAtraso, String tipoCartera) {
		super();
		this.contrato = contrato;
		this.fechaVencimientoPago = fechaVencimientoPago;
		this.mesesAtraso = mesesAtraso;
		this.diasDeAtraso = diasDeAtraso;
		this.tipoCartera = tipoCartera;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public Long getDiasDeAtraso() {
		return diasDeAtraso;
	}

	public void setDiasDeAtraso(Long diasDeAtraso) {
		this.diasDeAtraso = diasDeAtraso;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public String getFechaVencimientoPago() {
		return fechaVencimientoPago;
	}

	public void setFechaVencimientoPago(String fechaVencimientoPago) {
		this.fechaVencimientoPago = fechaVencimientoPago;
	}

	public Long getMesesAtraso() {
		return mesesAtraso;
	}

	public void setMesesAtraso(Long mesesAtraso) {
		this.mesesAtraso = mesesAtraso;
	}

}

