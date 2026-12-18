package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 17/03/2025
 *
 */
public class SqlReporte420424 implements Serializable {

	private static final long serialVersionUID = 7736150525606332360L;

	private Long idTipoCartera;
	private Long etapa;
	private Integer saldoCartera;

	
	public SqlReporte420424() {
		super();
	}

	public SqlReporte420424(Long idTipoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
	}

	public SqlReporte420424(Long idTipoCartera, Long etapa, Integer saldoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.etapa = etapa;
		this.saldoCartera = saldoCartera;
	}

	public Long getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	public Long getEtapa() {
		return etapa;
	}

	public void setEtapa(Long etapa) {
		this.etapa = etapa;
	}

	public Integer getSaldoCartera() {
		return saldoCartera;
	}

	public void setSaldoCartera(Integer saldoCartera) {
		this.saldoCartera = saldoCartera;
	}

}
