package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 17/03/2025
 *
 */
public class SqlReporte420424SiE3 implements Serializable {

	private static final long serialVersionUID = -3558204502753959219L;
	
	private Long idTipoCartera;
	private Long etapa;
	private Integer saldoInicial;

	
	public SqlReporte420424SiE3() {
		super();
	}

	public SqlReporte420424SiE3(Long idTipoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
	}

	public SqlReporte420424SiE3(Long idTipoCartera, Long etapa, Integer saldoInicial) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.etapa = etapa;
		this.saldoInicial = saldoInicial;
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

	public Integer getSaldoInicial() {
		return saldoInicial;
	}

	public void setSaldoInicial(Integer saldoInicial) {
		this.saldoInicial = saldoInicial;
	}


}
