package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;

public class SqlReporte0419_3 implements Serializable {

	/**
	 * 
	 * @author MCHAVEZ
	 * 
	 */
	private static final long serialVersionUID = 529271109251136685L;

	private Long idTipoCartera;
	private String reserva;
	
	
	public SqlReporte0419_3() {
		super();
	}


	public SqlReporte0419_3(Long idTipoCartera, String reserva) {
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
