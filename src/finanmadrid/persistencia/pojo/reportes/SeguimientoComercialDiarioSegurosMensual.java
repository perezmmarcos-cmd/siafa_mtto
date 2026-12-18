package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 20/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioSegurosMensual implements Serializable {

	private String mes;
	private Long noCreditos;
	private Long hdiSeguros;
	private Long mapfre;
	private Long qualitas;
	private Long axa;
	private Long aba;
	private Long gratis;
	private Long seguroExternoFinanciado;
	private Long seguroExternoContado;
	private Float penetracionPor;

	public SeguimientoComercialDiarioSegurosMensual() {
		super();
	}

	public SeguimientoComercialDiarioSegurosMensual(String mes,
			Long noCreditos, Long hdiSeguros, Long mapfre, Long qualitas,
			Long axa, Long aba, Long gratis, Long seguroExternoFinanciado,
			Long seguroExternoContado, Float penetracionPor) {
		super();
		this.mes = mes;
		this.noCreditos = noCreditos;
		this.hdiSeguros = hdiSeguros;
		this.mapfre = mapfre;
		this.qualitas = qualitas;
		this.axa = axa;
		this.aba = aba;
		this.gratis = gratis;
		this.seguroExternoFinanciado = seguroExternoFinanciado;
		this.seguroExternoContado = seguroExternoContado;
		this.penetracionPor = penetracionPor;
	}

	public String getMes() {
		return mes;
	}

	public void setMes(String mes) {
		this.mes = mes;
	}

	public Long getNoCreditos() {
		return noCreditos;
	}

	public void setNoCreditos(Long noCreditos) {
		this.noCreditos = noCreditos;
	}

	public Long getHdiSeguros() {
		return hdiSeguros;
	}

	public void setHdiSeguros(Long hdiSeguros) {
		this.hdiSeguros = hdiSeguros;
	}

	public Long getMapfre() {
		return mapfre;
	}

	public void setMapfre(Long mapfre) {
		this.mapfre = mapfre;
	}

	public Long getQualitas() {
		return qualitas;
	}

	public void setQualitas(Long qualitas) {
		this.qualitas = qualitas;
	}

	public Long getAxa() {
		return axa;
	}

	public void setAxa(Long axa) {
		this.axa = axa;
	}

	public Long getAba() {
		return aba;
	}

	public void setAba(Long aba) {
		this.aba = aba;
	}

	public Long getGratis() {
		return gratis;
	}

	public void setGratis(Long gratis) {
		this.gratis = gratis;
	}

	public Long getSeguroExternoFinanciado() {
		return seguroExternoFinanciado;
	}

	public void setSeguroExternoFinanciado(Long seguroExternoFinanciado) {
		this.seguroExternoFinanciado = seguroExternoFinanciado;
	}

	public Long getSeguroExternoContado() {
		return seguroExternoContado;
	}

	public void setSeguroExternoContado(Long seguroExternoContado) {
		this.seguroExternoContado = seguroExternoContado;
	}

	public Float getPenetracionPor() {
		return penetracionPor;
	}

	public void setPenetracionPor(Float penetracionPor) {
		this.penetracionPor = penetracionPor;
	}

}
