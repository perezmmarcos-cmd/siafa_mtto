package finanmadrid.persistencia.pojo.reportes;

public class ReporteCobranzaSem {
	
	private RptCobranzaSemId	id;			//	(1) - id (llave compuesta)
	private Double 	exigible;				//	(3) - exgible
	private Double	cobros;					//	(4) - cobros
	

	public RptCobranzaSemId getId() {
		return id;
	}

	public void setId(RptCobranzaSemId id) {
		this.id = id;
	}

	public Double getExigible() {
		return exigible;
	}

	public void setExigible(Double exigible) {
		this.exigible = exigible;
	}

	public Double getCobros() {
		return cobros;
	}

	public void setCobros(Double cobros) {
		this.cobros = cobros;
	}
}
