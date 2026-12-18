package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class OperacionesComerciales implements Serializable{

	private String oficina;
	private String usuario;
	private String nombreAsesor;
	private Double montoFinanciado;
	private Long   conteoOperaciones;
	private Long   conteoLocalizador;
	private Long   conteoGarantiaEstetica;
	private Long   conteoBeneficia;
	private Long   idUsuario;
	private String periodo;
	
	public String getPeriodo() {
		return periodo;
	}


	public void setPeriodo(String periodo) {
		this.periodo = periodo;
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




	public String getUsuario() {
		return usuario;
	}




	public void setUsuario(String usuario) {
		this.usuario = usuario;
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




	public Long getConteoBeneficia() {
		return conteoBeneficia;
	}




	public void setConteoBeneficia(Long conteoBeneficia) {
		this.conteoBeneficia = conteoBeneficia;
	}




	public OperacionesComerciales() {
	}


}

