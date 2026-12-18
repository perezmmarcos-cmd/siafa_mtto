package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;

/**
 * 
 * @author MCHAVEZ
 * @since 12/03/2025
 * @version 2.0
 *
 */
public class SqlReporte0411BaseEtapa1 implements Serializable {

	private static final long serialVersionUID = 3037292221840315646L;
	
	private Long idTipoCartera;
	private Long totalEtapa1;
	private Long capitalEtapa1;
	private Long interesEtapa1;
	private Long interesMesEtapa1;
	private Long comisionEtapa1;
	private Long saldoPromedioEtapa1;
	
	
	public SqlReporte0411BaseEtapa1() {
		super();
	}

	public SqlReporte0411BaseEtapa1(Long idTipoCartera, Long totalEtapa1, Long capitalEtapa1, Long interesEtapa1,
			Long interesMesEtapa1, Long comisionEtapa1, Long saldoPromedioEtapa1) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.totalEtapa1 = totalEtapa1;
		this.capitalEtapa1 = capitalEtapa1;
		this.interesEtapa1 = interesEtapa1;
		this.interesMesEtapa1 = interesMesEtapa1;
		this.comisionEtapa1 = comisionEtapa1;
		this.saldoPromedioEtapa1 = saldoPromedioEtapa1;
	}


	public String getTipoCartera() {
		String etiqueta = "TOTAL";
		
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

	public Long getTotalEtapa1() {
		return totalEtapa1;
	}

	public void setTotalEtapa1(Long totalEtapa1) {
		this.totalEtapa1 = totalEtapa1;
	}

	public Long getCapitalEtapa1() {
		return capitalEtapa1;
	}

	public void setCapitalEtapa1(Long capitalEtapa1) {
		this.capitalEtapa1 = capitalEtapa1;
	}

	public Long getInteresEtapa1() {
		return interesEtapa1;
	}

	public void setInteresEtapa1(Long interesEtapa1) {
		this.interesEtapa1 = interesEtapa1;
	}

	public Long getInteresMesEtapa1() {
		return interesMesEtapa1;
	}

	public void setInteresMesEtapa1(Long interesMesEtapa1) {
		this.interesMesEtapa1 = interesMesEtapa1;
	}

	public Long getComisionEtapa1() {
		return comisionEtapa1;
	}

	public void setComisionEtapa1(Long comisionEtapa1) {
		this.comisionEtapa1 = comisionEtapa1;
	}

	public Long getSaldoPromedioEtapa1() {
		return saldoPromedioEtapa1;
	}

	public void setSaldoPromedioEtapa1(Long saldoPromedioEtapa1) {
		this.saldoPromedioEtapa1 = saldoPromedioEtapa1;
	}


}
