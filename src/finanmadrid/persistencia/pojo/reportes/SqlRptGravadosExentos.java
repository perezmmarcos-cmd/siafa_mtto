package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

/**
 * @author amarroqu
 * 
 */
@SuppressWarnings("serial")
public class SqlRptGravadosExentos implements Serializable {

	private String propietario;
	private Long numeroContrato;
	private String tipoCartera;
	private Date fechaActivacion;
	private String estatus;

	private Date t11Exigible;
	private Double t11Gravable;
	private Double t11Exento;
	
	private Date t10Exigible;
	private Double t10Gravable;
	private Double t10Exento;
	
	private Date t9Exigible;
	private Double t9Gravable;
	private Double t9Exento;
	
	private Date t8Exigible;
	private Double t8Gravable;
	private Double t8Exento;
	
	private Date t7Exigible;
	private Double t7Gravable;
	private Double t7Exento;
	
	private Date t6Exigible;
	private Double t6Gravable;
	private Double t6Exento;
	
	private Date t5Exigible;
	private Double t5Gravable;
	private Double t5Exento;
	
	private Date t4Exigible;
	private Double t4Gravable;
	private Double t4Exento;
	
	private Date t3Exigible;
	private Double t3Gravable;
	private Double t3Exento;
	
	private Date t2Exigible;
	private Double t2Gravable;
	private Double t2Exento;
	
	private Date t1Exigible;
	private Double t1Gravable;
	private Double t1Exento;
	
	private Date t0Exigible;
	private Double t0Gravable;
	private Double t0Exento;
	
	
    private Double  totalGravable;
	private Double  totalExento;
	
	public SqlRptGravadosExentos() {
		super();
	}

	
	public SqlRptGravadosExentos(String propietario, Long numeroContrato, Date fechaActivacion, String estatus, Date t2Exigible, Double t2Gravable, Double t2Exento, Date t1Exigible,
			Double t1Gravable, Double t1Exento, Date t0Exigible, Double t0Gravable, Double t0Exento) {
		super();
		this.propietario = propietario;
		this.numeroContrato = numeroContrato;
		this.fechaActivacion = fechaActivacion;
		this.estatus = estatus;
		this.t2Exigible = t2Exigible;
		this.t2Gravable = t2Gravable;
		this.t2Exento = t2Exento;
		this.t1Exigible = t1Exigible;
		this.t1Gravable = t1Gravable;
		this.t1Exento = t1Exento;
		this.t0Exigible = t0Exigible;
		this.t0Gravable = t0Gravable;
		this.t0Exento = t0Exento;
	}

	public SqlRptGravadosExentos(String propietario, Long numeroContrato, String tipoCartera, Date fechaActivacion, String estatus, Date t11Exigible, Double t11Gravable, Double t11Exento,
			Date t10Exigible, Double t10Gravable, Double t10Exento, Date t9Exigible, Double t9Gravable, Double t9Exento, Date t8Exigible, Double t8Gravable, Double t8Exento, Date t7Exigible,
			Double t7Gravable, Double t7Exento, Date t6Exigible, Double t6Gravable, Double t6Exento, Date t5Exigible, Double t5Gravable, Double t5Exento, Date t4Exigible, Double t4Gravable,
			Double t4Exento, Date t3Exigible, Double t3Gravable, Double t3Exento, Date t2Exigible, Double t2Gravable, Double t2Exento, Date t1Exigible, Double t1Gravable, Double t1Exento,
			Date t0Exigible, Double t0Gravable, Double t0Exento) {
		super();
		this.propietario = propietario;
		this.numeroContrato = numeroContrato;
		this.tipoCartera = tipoCartera;
		this.fechaActivacion = fechaActivacion;
		this.estatus = estatus;
		this.t11Exigible = t11Exigible;
		this.t11Gravable = t11Gravable;
		this.t11Exento = t11Exento;
		this.t10Exigible = t10Exigible;
		this.t10Gravable = t10Gravable;
		this.t10Exento = t10Exento;
		this.t9Exigible = t9Exigible;
		this.t9Gravable = t9Gravable;
		this.t9Exento = t9Exento;
		this.t8Exigible = t8Exigible;
		this.t8Gravable = t8Gravable;
		this.t8Exento = t8Exento;
		this.t7Exigible = t7Exigible;
		this.t7Gravable = t7Gravable;
		this.t7Exento = t7Exento;
		this.t6Exigible = t6Exigible;
		this.t6Gravable = t6Gravable;
		this.t6Exento = t6Exento;
		this.t5Exigible = t5Exigible;
		this.t5Gravable = t5Gravable;
		this.t5Exento = t5Exento;
		this.t4Exigible = t4Exigible;
		this.t4Gravable = t4Gravable;
		this.t4Exento = t4Exento;
		this.t3Exigible = t3Exigible;
		this.t3Gravable = t3Gravable;
		this.t3Exento = t3Exento;
		this.t2Exigible = t2Exigible;
		this.t2Gravable = t2Gravable;
		this.t2Exento = t2Exento;
		this.t1Exigible = t1Exigible;
		this.t1Gravable = t1Gravable;
		this.t1Exento = t1Exento;
		this.t0Exigible = t0Exigible;
		this.t0Gravable = t0Gravable;
		this.t0Exento = t0Exento;
	}


	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public Long getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(Long numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}


	public Date getT11Exigible() {
		return t11Exigible;
	}


	public void setT11Exigible(Date t11Exigible) {
		this.t11Exigible = t11Exigible;
	}


	public Double getT11Gravable() {
		return t11Gravable;
	}


	public void setT11Gravable(Double t11Gravable) {
		this.t11Gravable = t11Gravable;
	}


	public Double getT11Exento() {
		return t11Exento;
	}


	public void setT11Exento(Double t11Exento) {
		this.t11Exento = t11Exento;
	}


	public Date getT10Exigible() {
		return t10Exigible;
	}


	public void setT10Exigible(Date t10Exigible) {
		this.t10Exigible = t10Exigible;
	}


	public Double getT10Gravable() {
		return t10Gravable;
	}


	public void setT10Gravable(Double t10Gravable) {
		this.t10Gravable = t10Gravable;
	}


	public Double getT10Exento() {
		return t10Exento;
	}


	public void setT10Exento(Double t10Exento) {
		this.t10Exento = t10Exento;
	}


	public Date getT9Exigible() {
		return t9Exigible;
	}


	public void setT9Exigible(Date t9Exigible) {
		this.t9Exigible = t9Exigible;
	}


	public Double getT9Gravable() {
		return t9Gravable;
	}


	public void setT9Gravable(Double t9Gravable) {
		this.t9Gravable = t9Gravable;
	}


	public Double getT9Exento() {
		return t9Exento;
	}


	public void setT9Exento(Double t9Exento) {
		this.t9Exento = t9Exento;
	}


	public Date getT8Exigible() {
		return t8Exigible;
	}


	public void setT8Exigible(Date t8Exigible) {
		this.t8Exigible = t8Exigible;
	}


	public Double getT8Gravable() {
		return t8Gravable;
	}


	public void setT8Gravable(Double t8Gravable) {
		this.t8Gravable = t8Gravable;
	}


	public Double getT8Exento() {
		return t8Exento;
	}


	public void setT8Exento(Double t8Exento) {
		this.t8Exento = t8Exento;
	}


	public Date getT7Exigible() {
		return t7Exigible;
	}


	public void setT7Exigible(Date t7Exigible) {
		this.t7Exigible = t7Exigible;
	}


	public Double getT7Gravable() {
		return t7Gravable;
	}


	public void setT7Gravable(Double t7Gravable) {
		this.t7Gravable = t7Gravable;
	}


	public Double getT7Exento() {
		return t7Exento;
	}


	public void setT7Exento(Double t7Exento) {
		this.t7Exento = t7Exento;
	}


	public Date getT6Exigible() {
		return t6Exigible;
	}


	public void setT6Exigible(Date t6Exigible) {
		this.t6Exigible = t6Exigible;
	}


	public Double getT6Gravable() {
		return t6Gravable;
	}


	public void setT6Gravable(Double t6Gravable) {
		this.t6Gravable = t6Gravable;
	}


	public Double getT6Exento() {
		return t6Exento;
	}


	public void setT6Exento(Double t6Exento) {
		this.t6Exento = t6Exento;
	}


	public Date getT5Exigible() {
		return t5Exigible;
	}


	public void setT5Exigible(Date t5Exigible) {
		this.t5Exigible = t5Exigible;
	}


	public Double getT5Gravable() {
		return t5Gravable;
	}


	public void setT5Gravable(Double t5Gravable) {
		this.t5Gravable = t5Gravable;
	}


	public Double getT5Exento() {
		return t5Exento;
	}


	public void setT5Exento(Double t5Exento) {
		this.t5Exento = t5Exento;
	}


	public Date getT4Exigible() {
		return t4Exigible;
	}


	public void setT4Exigible(Date t4Exigible) {
		this.t4Exigible = t4Exigible;
	}


	public Double getT4Gravable() {
		return t4Gravable;
	}


	public void setT4Gravable(Double t4Gravable) {
		this.t4Gravable = t4Gravable;
	}


	public Double getT4Exento() {
		return t4Exento;
	}


	public void setT4Exento(Double t4Exento) {
		this.t4Exento = t4Exento;
	}


	public Date getT3Exigible() {
		return t3Exigible;
	}


	public void setT3Exigible(Date t3Exigible) {
		this.t3Exigible = t3Exigible;
	}


	public Double getT3Gravable() {
		return t3Gravable;
	}


	public void setT3Gravable(Double t3Gravable) {
		this.t3Gravable = t3Gravable;
	}


	public Double getT3Exento() {
		return t3Exento;
	}


	public void setT3Exento(Double t3Exento) {
		this.t3Exento = t3Exento;
	}


	public Date getT2Exigible() {
		return t2Exigible;
	}


	public void setT2Exigible(Date t2Exigible) {
		this.t2Exigible = t2Exigible;
	}


	public Double getT2Gravable() {
		return t2Gravable;
	}


	public void setT2Gravable(Double t2Gravable) {
		this.t2Gravable = t2Gravable;
	}


	public Double getT2Exento() {
		return t2Exento;
	}


	public void setT2Exento(Double t2Exento) {
		this.t2Exento = t2Exento;
	}


	public Date getT1Exigible() {
		return t1Exigible;
	}


	public void setT1Exigible(Date t1Exigible) {
		this.t1Exigible = t1Exigible;
	}


	public Double getT1Gravable() {
		return t1Gravable;
	}


	public void setT1Gravable(Double t1Gravable) {
		this.t1Gravable = t1Gravable;
	}


	public Double getT1Exento() {
		return t1Exento;
	}


	public void setT1Exento(Double t1Exento) {
		this.t1Exento = t1Exento;
	}


	public Date getT0Exigible() {
		return t0Exigible;
	}


	public void setT0Exigible(Date t0Exigible) {
		this.t0Exigible = t0Exigible;
	}


	public Double getT0Gravable() {
		return t0Gravable;
	}


	public void setT0Gravable(Double t0Gravable) {
		this.t0Gravable = t0Gravable;
	}


	public Double getT0Exento() {
		return t0Exento;
	}


	public void setT0Exento(Double t0Exento) {
		this.t0Exento = t0Exento;
	}

	public Double getTotalGravable() {
		return totalGravable;
	}

	public void setTotalGravable(Double totalGravable) {
		this.totalGravable = totalGravable;
	}


	public Double getTotalExento() {
		return totalExento;
	}


	public void setTotalExento(Double totalExento) {
		this.totalExento = totalExento;
	}

	
}
