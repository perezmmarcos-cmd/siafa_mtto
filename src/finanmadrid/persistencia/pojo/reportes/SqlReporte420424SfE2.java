package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 17/03/2025
 *
 */
public class SqlReporte420424SfE2 implements Serializable {

	private static final long serialVersionUID = 1164739418702720516L;
	
	private Long idTipoCartera;
	private Long etapa;
	private Integer saldoFinal;

	
	public SqlReporte420424SfE2() {
		super();
	}

	public SqlReporte420424SfE2(Long idTipoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
	}

	public SqlReporte420424SfE2(Long idTipoCartera, Long etapa, Integer saldoFinal) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.etapa = etapa;
		this.saldoFinal = saldoFinal;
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

	public Integer getSaldoFinal() {
		return saldoFinal;
	}

	public void setSaldoFinal(Integer saldoFinal) {
		this.saldoFinal = saldoFinal;
	}

}
