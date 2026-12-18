package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @since 17/03/2025
 *
 */
public class SqlReporte420424SfE1 implements Serializable {

	private static final long serialVersionUID = 6560557476710893893L;
	
	private Long idTipoCartera;
	private Long etapa;
	private Integer saldoFinal;

	
	public SqlReporte420424SfE1() {
		super();
	}

	public SqlReporte420424SfE1(Long idTipoCartera) {
		super();
		this.idTipoCartera = idTipoCartera;
	}

	public SqlReporte420424SfE1(Long idTipoCartera, Long etapa, Integer saldoFinal) {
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
