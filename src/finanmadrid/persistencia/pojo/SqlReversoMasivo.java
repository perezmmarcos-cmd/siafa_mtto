package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlReversoMasivo  implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private Long   idOper;
	private Long   idDetCobro;
	private Double comisionInteres;
	private Double comisionIva;
	
	public SqlReversoMasivo() {

	}

	public SqlReversoMasivo(Long idOper, Long idDetCobro,
			Double comisionInteres, Double comisionIva) {
		super();
		this.idOper = idOper;
		this.idDetCobro = idDetCobro;
		this.comisionInteres = comisionInteres;
		this.comisionIva = comisionIva;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdDetCobro() {
		return idDetCobro;
	}

	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}

	public Double getComisionInteres() {
		return comisionInteres;
	}

	public void setComisionInteres(Double comisionInteres) {
		this.comisionInteres = comisionInteres;
	}

	public Double getComisionIva() {
		return comisionIva;
	}

	public void setComisionIva(Double comisionIva) {
		this.comisionIva = comisionIva;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	

	
}
