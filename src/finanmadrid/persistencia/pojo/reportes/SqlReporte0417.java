package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SqlReporte0417 implements Serializable {

	private static final long serialVersionUID = -9026604111137733239L;

	private Long idTipoCartera;
	private Long etapa;
	private String capitalValor;
	private String interesesDevengados;
	private String carteraBaseCalificacion;
	private String calificacion;
	private String estimacionPreventivaRiesgosCrediticios;
	
	
	public SqlReporte0417() {
		super();
	}

	public SqlReporte0417(Long idTipoCartera, Long etapa, String capitalValor,
			String interesesDevengados, String carteraBaseCalificacion,
			String calificacion, String estimacionPreventivaRiesgosCrediticios) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.etapa = etapa;
		this.capitalValor = capitalValor;
		this.interesesDevengados = interesesDevengados;
		this.carteraBaseCalificacion = carteraBaseCalificacion;
		this.calificacion = calificacion;
		this.estimacionPreventivaRiesgosCrediticios = estimacionPreventivaRiesgosCrediticios;
	}

	public String getTipoCartera() {
		String etiqueta = "";
		
		TipoCartera tipoCartera = TipoCartera.getById(this.idTipoCartera);
		if (tipoCartera != null) {
			etiqueta = tipoCartera.name();
		}
		
		return etiqueta;
	}
	
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}


	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}


	public Long getEtapa() {
		return etapa;
	}

	public void setEtapa(Long etapa) {
		this.etapa = etapa;
	}

	public String getCarteraBaseCalificacion() {
		return carteraBaseCalificacion;
	}


	public void setCarteraBaseCalificacion(String carteraBaseCalificacion) {
		this.carteraBaseCalificacion = carteraBaseCalificacion;
	}


	public String getEstimacionPreventivaRiesgosCrediticios() {
		return estimacionPreventivaRiesgosCrediticios;
	}


	public void setEstimacionPreventivaRiesgosCrediticios(
			String estimacionPreventivaRiesgosCrediticios) {
		this.estimacionPreventivaRiesgosCrediticios = estimacionPreventivaRiesgosCrediticios;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getCapitalValor() {
		return capitalValor;
	}

	public void setCapitalValor(String capitalValor) {
		this.capitalValor = capitalValor;
	}

	public String getInteresesDevengados() {
		return interesesDevengados;
	}

	public void setInteresesDevengados(String interesesDevengados) {
		this.interesesDevengados = interesesDevengados;
	}

	public String getCalificacion() {
		return calificacion;
	}

	public void setCalificacion(String calificacion) {
		this.calificacion = calificacion;
	}
		
}
