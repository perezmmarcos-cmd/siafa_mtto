package finanmadrid.persistencia.pojo.seguros;

public class FmatFtCatTipoPolizaTarifa implements java.io.Serializable {
	private static final long serialVersionUID = -2582874322308236149L;
	
	private Long   tipoPolizaTarifa;
	private String descripcion;
	private String planAnual;
	private String planMultianual;
	private String planNivelado;
	
	public FmatFtCatTipoPolizaTarifa() {

	}
	
	public FmatFtCatTipoPolizaTarifa(Long tipoPolizaTarifa, String descripcion, String planAnual, String planMultianual,
			String planNivelado) {
		super();
		this.tipoPolizaTarifa = tipoPolizaTarifa;
		this.descripcion = descripcion;
		this.planAnual = planAnual;
		this.planMultianual = planMultianual;
		this.planNivelado = planNivelado;
	}

	public Long getTipoPolizaTarifa() {
		return tipoPolizaTarifa;
	}
	public void setTipoPolizaTarifa(Long tipoPolizaTarifa) {
		this.tipoPolizaTarifa = tipoPolizaTarifa;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getPlanAnual() {
		return planAnual;
	}

	public void setPlanAnual(String planAnual) {
		this.planAnual = planAnual;
	}

	public String getPlanMultianual() {
		return planMultianual;
	}

	public void setPlanMultianual(String planMultianual) {
		this.planMultianual = planMultianual;
	}

	public String getPlanNivelado() {
		return planNivelado;
	}

	public void setPlanNivelado(String planNivelado) {
		this.planNivelado = planNivelado;
	}
	
}