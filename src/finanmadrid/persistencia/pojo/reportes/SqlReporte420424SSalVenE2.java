package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 18/09/2025
 *
 */
public class SqlReporte420424SSalVenE2 implements Serializable {

	private static final long serialVersionUID = -7274784234873252577L;
	private Long idTipoCartera;
	private Integer saldoSalidas;

	
	public SqlReporte420424SSalVenE2() {
		super();
	}

	public SqlReporte420424SSalVenE2(Long idTipoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
	}

	public SqlReporte420424SSalVenE2(Long idTipoCartera, Integer saldoSalidas) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.saldoSalidas = saldoSalidas;
	}

	public Long getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	public Integer getSaldoSalidas() {
		return saldoSalidas;
	}

	public void setSaldoSalidas(Integer saldoSalidas) {
		this.saldoSalidas = saldoSalidas;
	}

}
