package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;

public class SqlReporte0419_7 implements Serializable {

	/**
	 * 
	 * @author MCHAVEZ
	 * 
	 */
	private static final long serialVersionUID = -3588339864442197515L;


	private Long idTipoCartera;
	private String reservaAnterior;
	private String reserva;
	
	
	public SqlReporte0419_7() {
		super();
	}


	public SqlReporte0419_7(Long idTipoCartera, String reserva, String reservaAnterior) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.reservaAnterior = reservaAnterior;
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

	public String getReservaAnterior() {
		return reservaAnterior;
	}

	public void setReservaAnterior(String reservaAnterior) {
		this.reservaAnterior = reservaAnterior;
	}
	
}
