package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 19/03/2025
 *
 */
public class SqlReporte420424SEntIntE1 implements Serializable {

	private static final long serialVersionUID = -6828239792718588312L;
	
	private Long idTipoCartera;
	private Integer saldoEntradas;

	
	public SqlReporte420424SEntIntE1() {
		super();
	}

	public SqlReporte420424SEntIntE1(Long idTipoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
	}

	public SqlReporte420424SEntIntE1(Long idTipoCartera, Integer saldoEntradas) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.saldoEntradas = saldoEntradas;
	}

	public Long getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	public Integer getSaldoEntradas() {
		return saldoEntradas;
	}

	public void setSaldoEntradas(Integer saldoEntradas) {
		this.saldoEntradas = saldoEntradas;
	}


}
