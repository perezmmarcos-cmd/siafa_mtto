package finanmadrid.persistencia.pojo.reportes;

import java.text.DecimalFormat;
import java.text.NumberFormat;

public class ReporteCobranzaResumen {
	
	private Long 	propietario;			//	(1) - propietario
	private Double 	exigible;				//	(2) - exgible
	private Double	cobros;					//	(3) - cobros
	private Integer contratos;				// 	(4) - numero de contratos
	private String 	descripcion;			//	(5) - descripcion de propietario
	
	public Long getPropietario() {
		return propietario;
	}

	public void setPropietario(Long propietario) {
		this.propietario = propietario;
	}

	public Double getExigible() {
		NumberFormat formatter = new DecimalFormat("#0.00");
		return Double.parseDouble(formatter.format(exigible));
	}

	public void setExigible(Double exigible) {
		this.exigible = exigible;
	}

	public Double getCobros() {
		NumberFormat formatter = new DecimalFormat("#0.00");
		return Double.parseDouble(formatter.format(cobros));
	}

	public void setCobros(Double cobros) {
		this.cobros = cobros;
	}

	public Integer getContratos() {
		return contratos;
	}

	public void setContratos(Integer contratos) {
		this.contratos = contratos;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
}
