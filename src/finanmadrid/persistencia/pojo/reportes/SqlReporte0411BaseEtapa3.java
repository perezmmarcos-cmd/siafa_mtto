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
public class SqlReporte0411BaseEtapa3 implements Serializable {

	private static final long serialVersionUID = 3037292221840315646L;
	
	private Long idTipoCartera;
	private Long totalEtapa3;
	private Long capitalEtapa3;
	private Long interesEtapa3;
	private Long interesMesEtapa3;
	private Long comisionEtapa3;
	private Long saldoPromedioEtapa3;
	
	
	public SqlReporte0411BaseEtapa3() {
		super();
	}

	public SqlReporte0411BaseEtapa3(Long idTipoCartera, Long totalEtapa3, Long capitalEtapa3, Long interesEtapa3,
			Long interesMesEtapa3, Long comisionEtapa3, Long saldoPromedioEtapa3) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.totalEtapa3 = totalEtapa3;
		this.capitalEtapa3 = capitalEtapa3;
		this.interesEtapa3 = interesEtapa3;
		this.interesMesEtapa3 = interesMesEtapa3;
		this.comisionEtapa3 = comisionEtapa3;
		this.saldoPromedioEtapa3 = saldoPromedioEtapa3;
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


	public Long getTotalEtapa3() {
		return totalEtapa3;
	}


	public void setTotalEtapa3(Long totalEtapa3) {
		this.totalEtapa3 = totalEtapa3;
	}


	public Long getCapitalEtapa3() {
		return capitalEtapa3;
	}


	public void setCapitalEtapa3(Long capitalEtapa3) {
		this.capitalEtapa3 = capitalEtapa3;
	}


	public Long getInteresEtapa3() {
		return interesEtapa3;
	}


	public void setInteresEtapa3(Long interesEtapa3) {
		this.interesEtapa3 = interesEtapa3;
	}


	public Long getInteresMesEtapa3() {
		return interesMesEtapa3;
	}


	public void setInteresMesEtapa3(Long interesMesEtapa3) {
		this.interesMesEtapa3 = interesMesEtapa3;
	}


	public Long getComisionEtapa3() {
		return comisionEtapa3;
	}


	public void setComisionEtapa3(Long comisionEtapa3) {
		this.comisionEtapa3 = comisionEtapa3;
	}


	public Long getSaldoPromedioEtapa3() {
		return saldoPromedioEtapa3;
	}


	public void setSaldoPromedioEtapa3(Long saldoPromedioEtapa3) {
		this.saldoPromedioEtapa3 = saldoPromedioEtapa3;
	}

}
