package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;

public class SqlReporte0419H implements Serializable {


	/**
	 * 
	 * @author MCHAVEZ
	 * 
	 */

	private static final long serialVersionUID = 8121437012005879726L;
	
	private Long idTipoCartera;
	private String reservaAbonos;
	
	
	public SqlReporte0419H() {
		super();
	}


	public SqlReporte0419H(Long idTipoCartera, String reservaAbonos) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.reservaAbonos = reservaAbonos;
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


	public String getReservaAbonos() {
		return reservaAbonos;
	}


	public void setReservaAbonos(String reservaAbonos) {
		this.reservaAbonos = reservaAbonos;
	}



}
