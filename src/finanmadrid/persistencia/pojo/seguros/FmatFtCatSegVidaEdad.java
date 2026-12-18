package finanmadrid.persistencia.pojo.seguros;

public class FmatFtCatSegVidaEdad implements java.io.Serializable {
	private static final long serialVersionUID = -4149654958396841271L;
	
	private Long plazoMax;
	private Long edadMin;
	private Long edadMaxCot;
	private Long edadMaxRenov;
	
	public FmatFtCatSegVidaEdad(Long plazoMax, Long edadMin, Long edadMaxCot, Long edadMaxRenov) {
		super();
		this.plazoMax = plazoMax;
		this.edadMin = edadMin;
		this.edadMaxCot = edadMaxCot;
		this.edadMaxRenov = edadMaxRenov;
	}

	public FmatFtCatSegVidaEdad() {
		
	}

	public Long getPlazoMax() {
		return plazoMax;
	}

	public void setPlazoMax(Long plazoMax) {
		this.plazoMax = plazoMax;
	}

	public Long getEdadMin() {
		return edadMin;
	}

	public void setEdadMin(Long edadMin) {
		this.edadMin = edadMin;
	}

	public Long getEdadMaxCot() {
		return edadMaxCot;
	}

	public void setEdadMaxCot(Long edadMaxCot) {
		this.edadMaxCot = edadMaxCot;
	}

	public Long getEdadMaxRenov() {
		return edadMaxRenov;
	}

	public void setEdadMaxRenov(Long edadMaxRenov) {
		this.edadMaxRenov = edadMaxRenov;
	}
	
}