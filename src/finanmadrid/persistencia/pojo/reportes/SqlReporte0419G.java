package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;

public class SqlReporte0419G implements Serializable {


	/**
	 * 
	 * @author MCHAVEZ
	 * 
	 */

	private static final long serialVersionUID = 8121437012005879726L;
	
	private Long idTipoCartera;
	private String reservaCargos;
	
	
	public SqlReporte0419G() {
		super();
	}


	public SqlReporte0419G(Long idTipoCartera, String reservaCargos) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.reservaCargos = reservaCargos;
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


	public String getReservaCargos() {
		return reservaCargos;
	}


	public void setReservaCargos(String reservaCargos) {
		this.reservaCargos = reservaCargos;
	}



}
