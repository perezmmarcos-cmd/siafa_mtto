package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 19/03/2025
 *
 */
public class SqlReporte420424SSalE1E2 implements Serializable {

	private static final long serialVersionUID = -4822309293579508784L;
	private Long idTipoCartera;
	private Integer saldoSalidas;

	
	public SqlReporte420424SSalE1E2() {
		super();
	}

	public SqlReporte420424SSalE1E2(Long idTipoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
	}

	public SqlReporte420424SSalE1E2(Long idTipoCartera, Integer saldoSalidas) {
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
