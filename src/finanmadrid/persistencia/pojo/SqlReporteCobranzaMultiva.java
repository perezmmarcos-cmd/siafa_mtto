package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlReporteCobranzaMultiva implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long   NO_CREDITO;
	private String ESTATUS;
	private Double TASA_DE_INTERES;
	private Double CAPITAL_VIGENTE;
	private Double INTERES_VIGENTE;
	private Double IVA_VIGENTE;
	private Double CAPITAL_VENCIDO;
	private Double INTERES_VENCIDO;
	private Double IVA_VENCIDO;
	private Double MORATORIOS_1;
	private Double IVA_MORATORIO;
	private Double capital_1_30;
	private Double interes_1_30;
	private Double iva_1_30;
	private Double capital_31_60;
	private Double interes_31_60;
	private Double iva_31_60;
	private Double capital_61_90;
	private Double interes_61_90;
	private Double iva_61_90;
	private Double capital_91_120;
	private Double interes_91_120;
	private Double iva_91_120;
	private Double capital_121_150;
	private Double interes_121_150;
	private Double iva_121_150;
	private Double capital_151_180;
	private Double interes_151_180;
	private Double iva_151_180;
	private Double capital_181_210;
	private Double interes_181_210;
	private Double iva_181_210;
	private Double capital_221;
	private Double interes_221;
	private Double iva_221;
	private Double TOTAL;
	private String propietario;
	public SqlReporteCobranzaMultiva() {

	}

	public SqlReporteCobranzaMultiva(Long nOCREDITO, String eSTATUS,
			Double tASADEINTERES, Double cAPITALVIGENTE, Double iNTERESVIGENTE,
			Double iVAVIGENTE, Double cAPITALVENCIDO, Double iNTERESVENCIDO,
			Double iVAVENCIDO, Double mORATORIOS_1, Double iVAMORATORIO,
			Double capital_1_30, Double interes_1_30, Double iva_1_30,
			Double capital_31_60, Double interes_31_60, Double iva_31_60,
			Double capital_61_90, Double interes_61_90, Double iva_61_90,
			Double capital_91_120, Double interes_91_120, Double iva_91_120,
			Double capital_121_150, Double interes_121_150, Double iva_121_150,
			Double capital_151_180, Double interes_151_180, Double iva_151_180,
			Double capital_181_210, Double interes_181_210, Double iva_181_210,
			Double capital_221, Double interes_221, Double iva_221,
			Double tOTAL, String propietario) {
		super();
		NO_CREDITO = nOCREDITO;
		ESTATUS = eSTATUS;
		TASA_DE_INTERES = tASADEINTERES;
		CAPITAL_VIGENTE = cAPITALVIGENTE;
		INTERES_VIGENTE = iNTERESVIGENTE;
		IVA_VIGENTE = iVAVIGENTE;
		CAPITAL_VENCIDO = cAPITALVENCIDO;
		INTERES_VENCIDO = iNTERESVENCIDO;
		IVA_VENCIDO = iVAVENCIDO;
		MORATORIOS_1 = mORATORIOS_1;
		IVA_MORATORIO = iVAMORATORIO;
		this.capital_1_30 = capital_1_30;
		this.interes_1_30 = interes_1_30;
		this.iva_1_30 = iva_1_30;
		this.capital_31_60 = capital_31_60;
		this.interes_31_60 = interes_31_60;
		this.iva_31_60 = iva_31_60;
		this.capital_61_90 = capital_61_90;
		this.interes_61_90 = interes_61_90;
		this.iva_61_90 = iva_61_90;
		this.capital_91_120 = capital_91_120;
		this.interes_91_120 = interes_91_120;
		this.iva_91_120 = iva_91_120;
		this.capital_121_150 = capital_121_150;
		this.interes_121_150 = interes_121_150;
		this.iva_121_150 = iva_121_150;
		this.capital_151_180 = capital_151_180;
		this.interes_151_180 = interes_151_180;
		this.iva_151_180 = iva_151_180;
		this.capital_181_210 = capital_181_210;
		this.interes_181_210 = interes_181_210;
		this.iva_181_210 = iva_181_210;
		this.capital_221 = capital_221;
		this.interes_221 = interes_221;
		this.iva_221 = iva_221;
		TOTAL = tOTAL;
		this.propietario = propietario;
	}




	public Long getNO_CREDITO() {
		return NO_CREDITO;
	}



	public void setNO_CREDITO(Long nOCREDITO) {
		NO_CREDITO = nOCREDITO;
	}



	public String getESTATUS() {
		return ESTATUS;
	}



	public void setESTATUS(String eSTATUS) {
		ESTATUS = eSTATUS;
	}



	public Double getTASA_DE_INTERES() {
		return TASA_DE_INTERES;
	}



	public void setTASA_DE_INTERES(Double tASADEINTERES) {
		TASA_DE_INTERES = tASADEINTERES;
	}



	public Double getCAPITAL_VIGENTE() {
		return CAPITAL_VIGENTE;
	}



	public void setCAPITAL_VIGENTE(Double cAPITALVIGENTE) {
		CAPITAL_VIGENTE = cAPITALVIGENTE;
	}



	public Double getINTERES_VIGENTE() {
		return INTERES_VIGENTE;
	}



	public void setINTERES_VIGENTE(Double iNTERESVIGENTE) {
		INTERES_VIGENTE = iNTERESVIGENTE;
	}



	public Double getIVA_VIGENTE() {
		return IVA_VIGENTE;
	}



	public void setIVA_VIGENTE(Double iVAVIGENTE) {
		IVA_VIGENTE = iVAVIGENTE;
	}



	public Double getCAPITAL_VENCIDO() {
		return CAPITAL_VENCIDO;
	}



	public void setCAPITAL_VENCIDO(Double cAPITALVENCIDO) {
		CAPITAL_VENCIDO = cAPITALVENCIDO;
	}



	public Double getINTERES_VENCIDO() {
		return INTERES_VENCIDO;
	}



	public void setINTERES_VENCIDO(Double iNTERESVENCIDO) {
		INTERES_VENCIDO = iNTERESVENCIDO;
	}



	public Double getIVA_VENCIDO() {
		return IVA_VENCIDO;
	}



	public void setIVA_VENCIDO(Double iVAVENCIDO) {
		IVA_VENCIDO = iVAVENCIDO;
	}



	public Double getMORATORIOS_1() {
		return MORATORIOS_1;
	}



	public void setMORATORIOS_1(Double mORATORIOS_1) {
		MORATORIOS_1 = mORATORIOS_1;
	}



	public Double getIVA_MORATORIO() {
		return IVA_MORATORIO;
	}



	public void setIVA_MORATORIO(Double iVAMORATORIO) {
		IVA_MORATORIO = iVAMORATORIO;
	}



	public Double getCapital_1_30() {
		return capital_1_30;
	}



	public void setCapital_1_30(Double capital_1_30) {
		this.capital_1_30 = capital_1_30;
	}



	public Double getInteres_1_30() {
		return interes_1_30;
	}



	public void setInteres_1_30(Double interes_1_30) {
		this.interes_1_30 = interes_1_30;
	}



	public Double getIva_1_30() {
		return iva_1_30;
	}



	public void setIva_1_30(Double iva_1_30) {
		this.iva_1_30 = iva_1_30;
	}



	public Double getCapital_31_60() {
		return capital_31_60;
	}



	public void setCapital_31_60(Double capital_31_60) {
		this.capital_31_60 = capital_31_60;
	}



	public Double getInteres_31_60() {
		return interes_31_60;
	}



	public void setInteres_31_60(Double interes_31_60) {
		this.interes_31_60 = interes_31_60;
	}



	public Double getIva_31_60() {
		return iva_31_60;
	}



	public void setIva_31_60(Double iva_31_60) {
		this.iva_31_60 = iva_31_60;
	}



	public Double getCapital_61_90() {
		return capital_61_90;
	}



	public void setCapital_61_90(Double capital_61_90) {
		this.capital_61_90 = capital_61_90;
	}



	public Double getInteres_61_90() {
		return interes_61_90;
	}



	public void setInteres_61_90(Double interes_61_90) {
		this.interes_61_90 = interes_61_90;
	}



	public Double getIva_61_90() {
		return iva_61_90;
	}



	public void setIva_61_90(Double iva_61_90) {
		this.iva_61_90 = iva_61_90;
	}



	public Double getCapital_91_120() {
		return capital_91_120;
	}



	public void setCapital_91_120(Double capital_91_120) {
		this.capital_91_120 = capital_91_120;
	}



	public Double getInteres_91_120() {
		return interes_91_120;
	}



	public void setInteres_91_120(Double interes_91_120) {
		this.interes_91_120 = interes_91_120;
	}



	public Double getIva_91_120() {
		return iva_91_120;
	}



	public void setIva_91_120(Double iva_91_120) {
		this.iva_91_120 = iva_91_120;
	}



	public Double getCapital_121_150() {
		return capital_121_150;
	}



	public void setCapital_121_150(Double capital_121_150) {
		this.capital_121_150 = capital_121_150;
	}



	public Double getInteres_121_150() {
		return interes_121_150;
	}



	public void setInteres_121_150(Double interes_121_150) {
		this.interes_121_150 = interes_121_150;
	}



	public Double getIva_121_150() {
		return iva_121_150;
	}



	public void setIva_121_150(Double iva_121_150) {
		this.iva_121_150 = iva_121_150;
	}



	public Double getCapital_151_180() {
		return capital_151_180;
	}



	public void setCapital_151_180(Double capital_151_180) {
		this.capital_151_180 = capital_151_180;
	}



	public Double getInteres_151_180() {
		return interes_151_180;
	}



	public void setInteres_151_180(Double interes_151_180) {
		this.interes_151_180 = interes_151_180;
	}



	public Double getIva_151_180() {
		return iva_151_180;
	}



	public void setIva_151_180(Double iva_151_180) {
		this.iva_151_180 = iva_151_180;
	}



	public Double getCapital_181_210() {
		return capital_181_210;
	}



	public void setCapital_181_210(Double capital_181_210) {
		this.capital_181_210 = capital_181_210;
	}



	public Double getInteres_181_210() {
		return interes_181_210;
	}



	public void setInteres_181_210(Double interes_181_210) {
		this.interes_181_210 = interes_181_210;
	}



	public Double getIva_181_210() {
		return iva_181_210;
	}



	public void setIva_181_210(Double iva_181_210) {
		this.iva_181_210 = iva_181_210;
	}



	public Double getCapital_221() {
		return capital_221;
	}



	public void setCapital_221(Double capital_221) {
		this.capital_221 = capital_221;
	}



	public Double getInteres_221() {
		return interes_221;
	}



	public void setInteres_221(Double interes_221) {
		this.interes_221 = interes_221;
	}



	public Double getIva_221() {
		return iva_221;
	}



	public void setIva_221(Double iva_221) {
		this.iva_221 = iva_221;
	}



	public Double getTOTAL() {
		return TOTAL;
	}



	public void setTOTAL(Double tOTAL) {
		TOTAL = tOTAL;
	}


	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	
}
