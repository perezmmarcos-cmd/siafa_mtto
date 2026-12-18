package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlDeudaComision implements Serializable {
	
	private static final long serialVersionUID = -1413231419071279224L;
	
	private Long idOper;	
	private Double comisionIvaDeuda;
	private Double comisionDeuda;
	
	public SqlDeudaComision() {
	}

	public SqlDeudaComision(Long idOper, Double comisionIvaDeuda,
			Double comisionDeuda) {
		super();
		this.idOper = idOper;
		this.comisionIvaDeuda = comisionIvaDeuda;
		this.comisionDeuda = comisionDeuda;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Double getComisionIvaDeuda() {
		return comisionIvaDeuda;
	}


	public void setComisionIvaDeuda(Double comisionIvaDeuda) {
		this.comisionIvaDeuda = comisionIvaDeuda;
	}


	public Double getComisionDeuda() {
		return comisionDeuda;
	}


	public void setComisionDeuda(Double comisionDeuda) {
		this.comisionDeuda = comisionDeuda;
	}
	
	
}
