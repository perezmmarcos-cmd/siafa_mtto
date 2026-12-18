package finanmadrid.persistencia.pojo;

import java.io.Serializable;


/**
 * FmatfTGarantiaRugm entity. @author MyEclipse Persistence Tools
 */
public class FmatfTGarantiaRugmId implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer idGarantia;
    private Integer statusGarantia;
	// Constructors

	/** default constructor */
	public FmatfTGarantiaRugmId() {
	}
	
	/** full constructor */
	public FmatfTGarantiaRugmId(Integer idGarantia, Integer status) {
		this.idGarantia = idGarantia;
		this.statusGarantia = status;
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
