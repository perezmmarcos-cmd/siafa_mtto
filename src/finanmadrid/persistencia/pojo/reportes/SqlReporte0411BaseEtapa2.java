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
public class SqlReporte0411BaseEtapa2 implements Serializable {

	private static final long serialVersionUID = 3037292221840315646L;
	
	private Long idTipoCartera;
	private Long totalEtapa2;
	private Long capitalEtapa2;
	private Long interesEtapa2;
	private Long interesMesEtapa2;
	private Long comisionEtapa2;
	private Long saldoPromedioEtapa2;
	
	
	public SqlReporte0411BaseEtapa2() {
		super();
	}

	public SqlReporte0411BaseEtapa2(Long idTipoCartera, Long totalEtapa2, Long capitalEtapa2, Long interesEtapa2,
			Long interesMesEtapa2, Long comisionEtapa2, Long saldoPromedioEtapa2) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.totalEtapa2 = totalEtapa2;
		this.capitalEtapa2 = capitalEtapa2;
		this.interesEtapa2 = interesEtapa2;
		this.interesMesEtapa2 = interesMesEtapa2;
		this.comisionEtapa2 = comisionEtapa2;
		this.saldoPromedioEtapa2 = saldoPromedioEtapa2;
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

	public Long getTotalEtapa2() {
		return totalEtapa2;
	}

	public void setTotalEtapa2(Long totalEtapa2) {
		this.totalEtapa2 = totalEtapa2;
	}

	public Long getCapitalEtapa2() {
		return capitalEtapa2;
	}

	public void setCapitalEtapa2(Long capitalEtapa2) {
		this.capitalEtapa2 = capitalEtapa2;
	}

	public Long getInteresEtapa2() {
		return interesEtapa2;
	}

	public void setInteresEtapa2(Long interesEtapa2) {
		this.interesEtapa2 = interesEtapa2;
	}

	public Long getInteresMesEtapa2() {
		return interesMesEtapa2;
	}

	public void setInteresMesEtapa2(Long interesMesEtapa2) {
		this.interesMesEtapa2 = interesMesEtapa2;
	}

	public Long getComisionEtapa2() {
		return comisionEtapa2;
	}

	public void setComisionEtapa2(Long comisionEtapa2) {
		this.comisionEtapa2 = comisionEtapa2;
	}

	public Long getSaldoPromedioEtapa2() {
		return saldoPromedioEtapa2;
	}

	public void setSaldoPromedioEtapa2(Long saldoPromedioEtapa2) {
		this.saldoPromedioEtapa2 = saldoPromedioEtapa2;
	}

}
