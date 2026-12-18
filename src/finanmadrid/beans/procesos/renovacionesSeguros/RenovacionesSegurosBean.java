package finanmadrid.beans.procesos.renovacionesSeguros;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.fmm.validaciones.DecimalSize;


public class RenovacionesSegurosBean  {
	
	@NotNull(message="Es requerido")
	
	private String contrato;
	
	@NotNull(message="Es requerido")
	@Size(max=20, message="Máximo 20 caracteres")
	private String poliza ;	
	
	@NotNull(message="Es requerido")
	private String tipoPoliza;
	
	@NotNull(message="Es requerido")
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double primaNeta;
	
	@NotNull(message="Es requerido")
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double derechoPoliza;
	
	@NotNull(message="Es requerido")
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double iva;
	
	@NotNull(message="Es requerido")
	@DecimalSize(max=2,message="Número de decimales excede 2 dígitos")
	private Double montoTotalPrima;
	
	@NotNull(message="Es requerido")
	private String aseguradora;
	
	@NotNull(message="Es requerido")
	private String vigenciaInicial;
	
	@NotNull(message="Es requerido")
	private String vigenciaFinal;
	
	
	private String urlPoliza;

	//Solo opera para la mensualidad nivelada
	private Long idNiveladaRangos;
	
	public RenovacionesSegurosBean(){
		
	}

	public RenovacionesSegurosBean(String contrato, String poliza,
			String tipoPoliza, Double primaNeta, Double derechoPoliza,
			Double iva, Double montoTotalPrima, String aseguradora,
			String vigenciaInicial, String vigenciaFinal, String urlPoliza) {
		super();
		this.contrato = contrato;
		this.poliza = poliza;
		this.tipoPoliza = tipoPoliza;
		this.primaNeta = primaNeta;
		this.derechoPoliza = derechoPoliza;
		this.iva = iva;
		this.montoTotalPrima = montoTotalPrima;
		this.aseguradora = aseguradora;
		this.vigenciaInicial = vigenciaInicial;
		this.vigenciaFinal = vigenciaFinal;
		this.urlPoliza = urlPoliza;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getPoliza() {
		return poliza;
	}

	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}

	public String getTipoPoliza() {
		return tipoPoliza;
	}

	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}

	public Double getPrimaNeta() {
		return primaNeta;
	}

	public void setPrimaNeta(Double primaNeta) {
		this.primaNeta = primaNeta;
	}

	public Double getDerechoPoliza() {
		return derechoPoliza;
	}

	public void setDerechoPoliza(Double derechoPoliza) {
		this.derechoPoliza = derechoPoliza;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public Double getMontoTotalPrima() {
		return montoTotalPrima;
	}

	public void setMontoTotalPrima(Double montoTotalPrima) {
		this.montoTotalPrima = montoTotalPrima;
	}

	public String getAseguradora() {
		return aseguradora;
	}

	public void setAseguradora(String aseguradora) {
		this.aseguradora = aseguradora;
	}

	public String getVigenciaInicial() {
		return vigenciaInicial;
	}

	public void setVigenciaInicial(String vigenciaInicial) {
		this.vigenciaInicial = vigenciaInicial;
	}

	public String getVigenciaFinal() {
		return vigenciaFinal;
	}

	public void setVigenciaFinal(String vigenciaFinal) {
		this.vigenciaFinal = vigenciaFinal;
	}

	public String getUrlPoliza() {
		return urlPoliza;
	}

	public void setUrlPoliza(String urlPoliza) {
		this.urlPoliza = urlPoliza;
	}

	public Long getIdNiveladaRangos() {
		return idNiveladaRangos;
	}

	public void setIdNiveladaRangos(Long idNiveladaRangos) {
		this.idNiveladaRangos = idNiveladaRangos;
	}
	
}
