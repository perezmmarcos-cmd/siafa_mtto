package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;

public class SqlReporte0419I implements Serializable {


	/**
	 * 
	 * @author MCHAVEZ
	 * 
	 */

	private static final long serialVersionUID = 8121437012005879726L;
	
	private Long idTipoCartera;
	private String reserva;
	
	
	public SqlReporte0419I() {
		super();
	}


	public SqlReporte0419I(Long idTipoCartera, String reserva) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.reserva = reserva;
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

	public String getReserva() {
		return reserva;
	}

	public void setReserva(String reserva) {
		this.reserva = reserva;
	}

}
