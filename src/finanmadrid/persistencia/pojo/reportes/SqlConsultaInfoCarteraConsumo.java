package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SqlConsultaInfoCarteraConsumo implements Serializable {

	private static final long serialVersionUID = -4674713543973459580L;
	
	private Long idPeriodo;
	private Long identificador;
	private String tipo;
	private String cartera;
	private Long operaciones;
	
	public SqlConsultaInfoCarteraConsumo() {
		super();
	}

	public SqlConsultaInfoCarteraConsumo(Long idPeriodo, Long identificador, String tipo,
			String cartera, Long operaciones) {
		super();
		this.idPeriodo = idPeriodo;
		this.identificador = identificador;
		this.tipo = tipo;
		this.cartera = cartera;
		this.operaciones = operaciones;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Long getIdentificador() {
		return identificador;
	}

	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}

	public Long getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Long operaciones) {
		this.operaciones = operaciones;
	}

}
