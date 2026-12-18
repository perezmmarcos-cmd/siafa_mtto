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
public class SqlReporte4114 implements Serializable {

	private static final long serialVersionUID = -280813679247165989L;
	
	private Long idTipoCartera;
	private Double totalEtapa1;
	private Double capitalEtapa1;
	private Double interesEtapa1;
	private Long interesMesEtapa1;
	private Long comisionEtapa1;
	private Long saldoPromedioEtapa1;
	private Double totalEtapa2;
	private Double capitalEtapa2;
	private Double interesEtapa2;
	private Long interesMesEtapa2;
	private Long comisionEtapa2;
	private Long saldoPromedioEtapa2;
	private Double totalEtapa3;
	private Double capitalEtapa3;
	private Double interesEtapa3;
	private Long interesMesEtapa3;
	private Long comisionEtapa3;
	private Long saldoPromedioEtapa3;	
	
	
	public SqlReporte4114() {
		super();
	}

	public SqlReporte4114(Long idTipoCartera, Double totalEtapa1, Double capitalEtapa1, Double interesEtapa1,
			Long interesMesEtapa1, Long comisionEtapa1, Long saldoPromedioEtapa1, Double totalEtapa2, Double capitalEtapa2,
			Double interesEtapa2, Long interesMesEtapa2, Long comisionEtapa2, Long saldoPromedioEtapa2, Double totalEtapa3,
			Double capitalEtapa3, Double interesEtapa3, Long interesMesEtapa3, Long comisionEtapa3,
			Long saldoPromedioEtapa3) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.totalEtapa1 = totalEtapa1;
		this.capitalEtapa1 = capitalEtapa1;
		this.interesEtapa1 = interesEtapa1;
		this.interesMesEtapa1 = interesMesEtapa1;
		this.comisionEtapa1 = comisionEtapa1;
		this.saldoPromedioEtapa1 = saldoPromedioEtapa1;
		this.totalEtapa2 = totalEtapa2;
		this.capitalEtapa2 = capitalEtapa2;
		this.interesEtapa2 = interesEtapa2;
		this.interesMesEtapa2 = interesMesEtapa2;
		this.comisionEtapa2 = comisionEtapa2;
		this.saldoPromedioEtapa2 = saldoPromedioEtapa2;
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
	
	public Double getTotalEtapa1() {
		return totalEtapa1;
	}

	public void setTotalEtapa1(Double totalEtapa1) {
		this.totalEtapa1 = totalEtapa1;
	}

	public Double getCapitalEtapa1() {
		return capitalEtapa1;
	}

	public void setCapitalEtapa1(Double capitalEtapa1) {
		this.capitalEtapa1 = capitalEtapa1;
	}

	public Double getInteresEtapa1() {
		return interesEtapa1;
	}

	public void setInteresEtapa1(Double interesEtapa1) {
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

	public Double getTotalEtapa2() {
		return totalEtapa2;
	}

	public void setTotalEtapa2(Double totalEtapa2) {
		this.totalEtapa2 = totalEtapa2;
	}

	public Double getCapitalEtapa2() {
		return capitalEtapa2;
	}

	public void setCapitalEtapa2(Double capitalEtapa2) {
		this.capitalEtapa2 = capitalEtapa2;
	}

	public Double getInteresEtapa2() {
		return interesEtapa2;
	}

	public void setInteresEtapa2(Double interesEtapa2) {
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

	public Double getTotalEtapa3() {
		return totalEtapa3;
	}

	public void setTotalEtapa3(Double totalEtapa3) {
		this.totalEtapa3 = totalEtapa3;
	}

	public Double getCapitalEtapa3() {
		return capitalEtapa3;
	}

	public void setCapitalEtapa3(Double capitalEtapa3) {
		this.capitalEtapa3 = capitalEtapa3;
	}

	public Double getInteresEtapa3() {
		return interesEtapa3;
	}

	public void setInteresEtapa3(Double interesEtapa3) {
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
