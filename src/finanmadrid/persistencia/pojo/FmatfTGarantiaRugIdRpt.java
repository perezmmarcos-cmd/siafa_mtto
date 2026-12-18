package finanmadrid.persistencia.pojo;

import java.io.Serializable;


/**
 * FmatfTGarantiaRugm entity. @author MyEclipse Persistence Tools
 */
public class FmatfTGarantiaRugIdRpt implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String contrato;
	private Integer idGarantia;
    private Integer statusGarantia;
	// Constructors

	/** default constructor */
	public FmatfTGarantiaRugIdRpt() {
	}
	
	/** full constructor */
	public FmatfTGarantiaRugIdRpt(String contrato, Integer idGarantia, Integer status) {
		this.contrato = contrato;
		this.idGarantia = idGarantia;
		this.statusGarantia = status;
	}

	
	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public Integer getIdGarantia() {
		return idGarantia;
	}

	public void setIdGarantia(Integer idGarantia) {
		this.idGarantia = idGarantia;
	}

	public Integer getStatusGarantia() {
		return statusGarantia;
	}

	public void setStatusGarantia(Integer statusGarantia) {
		this.statusGarantia = statusGarantia;
	}
//	@Override
//	public int hashCode() {
//		final int prime = 31;
//		int result = 1;
//		result = prime * result
//				+ ((idGarantia == null) ? 0 : idGarantia.hashCode());
//		result = prime * result
//				+ ((statusGarantia == null) ? 0 : statusGarantia.hashCode());
//		return result;
//	}
//
//	@Override
//	public boolean equals(Object obj) {
//		if (this == obj)
//			return true;
//		if (obj == null)
//			return false;
//		if (getClass() != obj.getClass())
//			return false;
//		FmatfTGarantiaRugmId other = (FmatfTGarantiaRugmId) obj;
//		if (idGarantia == null) {
//			if (other.idGarantia != null)
//				return false;
//		} else if (!idGarantia.equals(other.idGarantia))
//			return false;
//		if (statusGarantia == null) {
//			if (other.statusGarantia != null)
//				return false;
//		} else if (!statusGarantia.equals(other.statusGarantia))
//			return false;
//		return true;
//	}
}
