package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

import java.io.Serializable;

public class ScoreVO implements Serializable {

	private static final long serialVersionUID = -7952144598728316296L;

	public ScoreVO() {
		super();
	}

	private String nombredelScore;
	private String codigodelScore;
	private String valordeScore;
	private String codigodeRazon1;
	private String codigodeRazon2;
	private String codigodeRazon3;
	private String codigodeError;
	
	private String descCodigoExclusion;
	private String descCodigoError;
	
	public String getCodigodeError() {
		return codigodeError;
	}
	public void setCodigodeError(String codigodeError) {
		this.codigodeError = codigodeError;
	}
	public String getCodigodelScore() {
		return codigodelScore;
	}
	public void setCodigodelScore(String codigodelScore) {
		this.codigodelScore = codigodelScore;
	}
	public String getCodigodeRazon1() {
		return codigodeRazon1;
	}
	public void setCodigodeRazon1(String codigodeRazon1) {
		this.codigodeRazon1 = codigodeRazon1;
	}
	public String getCodigodeRazon2() {
		return codigodeRazon2;
	}
	public void setCodigodeRazon2(String codigodeRazon2) {
		this.codigodeRazon2 = codigodeRazon2;
	}
	public String getCodigodeRazon3() {
		return codigodeRazon3;
	}
	public void setCodigodeRazon3(String codigodeRazon3) {
		this.codigodeRazon3 = codigodeRazon3;
	}
	public String getNombredelScore() {
		return nombredelScore;
	}
	public void setNombredelScore(String nombredelScore) {
		this.nombredelScore = nombredelScore;
	}
	public String getValordeScore() {
		return valordeScore;
	}
	public void setValordeScore(String valordeScore) {
		this.valordeScore = valordeScore;
	}
	public String getDescCodigoExclusion() {
		return descCodigoExclusion;
	}
	public void setDescCodigoExclusion(String descCodigoExclusion) {
		this.descCodigoExclusion = descCodigoExclusion;
	}
	public String getDescCodigoError() {
		return descCodigoError;
	}
	public void setDescCodigoError(String descCodigoError) {
		this.descCodigoError = descCodigoError;
	}
	
}
