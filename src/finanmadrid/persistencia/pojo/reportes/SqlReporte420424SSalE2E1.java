package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 19/03/2025
 *
 */
public class SqlReporte420424SSalE2E1 implements Serializable {

	private static final long serialVersionUID = 8046460061620736534L;
	private Long idTipoCartera;
	private Integer saldoSalidas;

	
	public SqlReporte420424SSalE2E1() {
		super();
	}

	public SqlReporte420424SSalE2E1(Long idTipoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
	}

	public SqlReporte420424SSalE2E1(Long idTipoCartera, Integer saldoSalidas) {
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
