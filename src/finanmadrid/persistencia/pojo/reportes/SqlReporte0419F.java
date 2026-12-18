package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;

public class SqlReporte0419F implements Serializable {


	/**
	 * 
	 * @author MCHAVEZ
	 * 
	 */

	private static final long serialVersionUID = 8121437012005879726L;
	
	private Long idTipoCartera;
	private String reservaAnterior;
	
	
	public SqlReporte0419F() {
		super();
	}


	public SqlReporte0419F(Long idTipoCartera, String reservaAnterior) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.reservaAnterior = reservaAnterior;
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


	public String getReservaAnterior() {
		return reservaAnterior;
	}


	public void setReservaAnterior(String reservaAnterior) {
		this.reservaAnterior = reservaAnterior;
	}



}
