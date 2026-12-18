package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlConsultaRangosActivosNivelada implements Serializable {

	private Long   idNiveladaRangos;
	private Long   idOper;
	private String polizaExtraVida;
	private String polizaExtraAuto;
	
	public SqlConsultaRangosActivosNivelada() {
		super();
	}

	public SqlConsultaRangosActivosNivelada(Long idNiveladaRangos, Long idOper, String polizaExtraVida,
			String polizaExtraAuto) {
		super();
		this.idNiveladaRangos = idNiveladaRangos;
		this.idOper = idOper;
		this.polizaExtraVida = polizaExtraVida;
		this.polizaExtraAuto = polizaExtraAuto;
	}


	public Long getIdNiveladaRangos() {
		return idNiveladaRangos;
	}

	public void setIdNiveladaRangos(Long idNiveladaRangos) {
		this.idNiveladaRangos = idNiveladaRangos;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getPolizaExtraVida() {
		return polizaExtraVida;
	}

	public void setPolizaExtraVida(String polizaExtraVida) {
		this.polizaExtraVida = polizaExtraVida;
	}

	public String getPolizaExtraAuto() {
		return polizaExtraAuto;
	}

	public void setPolizaExtraAuto(String polizaExtraAuto) {
		this.polizaExtraAuto = polizaExtraAuto;
	}
		
}