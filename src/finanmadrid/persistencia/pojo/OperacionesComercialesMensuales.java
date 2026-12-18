package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class OperacionesComercialesMensuales implements Serializable{

	private Long   idUsuario;
	private String oficina;
	private String nombreAsesor;
	private Double montoFinanciado;
	private Long   conteoOperaciones;
	private Long   conteoLocalizador;
	private Long   conteoGarantiaEstetica;
	
	private Double calculoComplementoSueldo;
	private Double calculoLocalizadores;
	private Double comisionMontoFinanciado;
	private Double calculoEsteticaAsesor;
	private Double calculoEsteticaCoordinador;
	private Double gasolina;
	private Double calculoBonoXOperaciones;
	private Double totalIncentivo;
	
	public OperacionesComercialesMensuales(Long idUsuario, String oficina,
			String nombreAsesor, Double montoFinanciado,
			Long conteoOperaciones, Long conteoLocalizador,
			Long conteoGarantiaEstetica, Double calculoComplementoSueldo,
			Double calculoLocalizadores, Double comisionMontoFinanciado,
			Double calculoEsteticaAsesor, Double calculoEsteticaCoordinador,
			Double gasolina, Double calculoBonoXOperaciones,
			Double totalIncentivo) {
		super();
		this.idUsuario = idUsuario;
		this.oficina = oficina;
		this.nombreAsesor = nombreAsesor;
		this.montoFinanciado = montoFinanciado;
		this.conteoOperaciones = conteoOperaciones;
		this.conteoLocalizador = conteoLocalizador;
		this.conteoGarantiaEstetica = conteoGarantiaEstetica;
		this.calculoComplementoSueldo = calculoComplementoSueldo;
		this.calculoLocalizadores = calculoLocalizadores;
		this.comisionMontoFinanciado = comisionMontoFinanciado;
		this.calculoEsteticaAsesor = calculoEsteticaAsesor;
		this.calculoEsteticaCoordinador = calculoEsteticaCoordinador;
		this.gasolina = gasolina;
		this.calculoBonoXOperaciones = calculoBonoXOperaciones;
		this.totalIncentivo = totalIncentivo;
	}

	public OperacionesComercialesMensuales(){
		
	}
	
	public Long getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	public String getNombreAsesor() {
		return nombreAsesor;
	}
	public void setNombreAsesor(String nombreAsesor) {
		this.nombreAsesor = nombreAsesor;
	}
	public Double getMontoFinanciado() {
		return montoFinanciado;
	}
	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}
	public Long getConteoOperaciones() {
		return conteoOperaciones;
	}
	public void setConteoOperaciones(Long conteoOperaciones) {
		this.conteoOperaciones = conteoOperaciones;
	}
	public Long getConteoLocalizador() {
		return conteoLocalizador;
	}
	public void setConteoLocalizador(Long conteoLocalizador) {
		this.conteoLocalizador = conteoLocalizador;
	}
	public Long getConteoGarantiaEstetica() {
		return conteoGarantiaEstetica;
	}
	public void setConteoGarantiaEstetica(Long conteoGarantiaEstetica) {
		this.conteoGarantiaEstetica = conteoGarantiaEstetica;
	}
	public Double getCalculoComplementoSueldo() {
		return calculoComplementoSueldo;
	}
	public void setCalculoComplementoSueldo(Double calculoComplementoSueldo) {
		this.calculoComplementoSueldo = calculoComplementoSueldo;
	}
	public Double getCalculoLocalizadores() {
		return calculoLocalizadores;
	}
	public void setCalculoLocalizadores(Double calculoLocalizadores) {
		this.calculoLocalizadores = calculoLocalizadores;
	}
	public Double getComisionMontoFinanciado() {
		return comisionMontoFinanciado;
	}
	public void setComisionMontoFinanciado(Double comisionMontoFinanciado) {
		this.comisionMontoFinanciado = comisionMontoFinanciado;
	}
	public Double getCalculoEsteticaAsesor() {
		return calculoEsteticaAsesor;
	}
	public void setCalculoEsteticaAsesor(Double calculoEsteticaAsesor) {
		this.calculoEsteticaAsesor = calculoEsteticaAsesor;
	}
	public Double getCalculoEsteticaCoordinador() {
		return calculoEsteticaCoordinador;
	}
	public void setCalculoEsteticaCoordinador(Double calculoEsteticaCoordinador) {
		this.calculoEsteticaCoordinador = calculoEsteticaCoordinador;
	}
	public Double getGasolina() {
		return gasolina;
	}
	public void setGasolina(Double gasolina) {
		this.gasolina = gasolina;
	}
	public Double getCalculoBonoXOperaciones() {
		return calculoBonoXOperaciones;
	}
	public void setCalculoBonoXOperaciones(Double calculoBonoXOperaciones) {
		this.calculoBonoXOperaciones = calculoBonoXOperaciones;
	}

	public Double getTotalIncentivo() {
		return totalIncentivo;
	}

	public void setTotalIncentivo(Double totalIncentivo) {
		this.totalIncentivo = totalIncentivo;
	}
	
}

