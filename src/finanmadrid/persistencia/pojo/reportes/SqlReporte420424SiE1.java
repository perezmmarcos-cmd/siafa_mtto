package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 19/03/2025
 *
 */
public class SqlReporte420424SiE1 implements Serializable {

	private static final long serialVersionUID = -1695189431062907586L;

	private Long idTipoCartera;
	private Long etapa;
	private Integer saldoInicial;

	
	public SqlReporte420424SiE1() {
		super();
	}

	public SqlReporte420424SiE1(Long idTipoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
	}

	public SqlReporte420424SiE1(Long idTipoCartera, Long etapa, Integer saldoInicial) {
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
