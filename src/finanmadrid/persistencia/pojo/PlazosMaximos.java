package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class PlazosMaximos implements java.io.Serializable {

	private Long cveTarifa;
	private Long modelo;
	private Long plazoMax;
	private Long plazoMin;

	public PlazosMaximos() {
		super();
	}
	

	public PlazosMaximos(Long cveTarifa, Long modelo) {
		super();
		this.cveTarifa = cveTarifa;
		this.modelo = modelo;
	}


	public PlazosMaximos(Long cveTarifa, Long modelo, Long plazoMax, Long plazoMin) {
		super();
		this.cveTarifa = cveTarifa;
		this.modelo = modelo;
		this.plazoMax = plazoMax;
		this.plazoMin = plazoMin;
	}


	public Long getCveTarifa() {
		return cveTarifa;
	}

	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	public Long getModelo() {
		return modelo;
	}


	public void setModelo(Long modelo) {
		this.modelo = modelo;
	}

	public Long getPlazoMax() {
		return plazoMax;
	}

	public void setPlazoMax(Long plazoMax) {
		this.plazoMax = plazoMax;
	}

	public Long getPlazoMin() {
		return plazoMin;
	}

	public void setPlazoMin(Long plazoMin) {
		this.plazoMin = plazoMin;
	}
}