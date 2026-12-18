package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatftMensualidadNivelada implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	private Long idMensualidadNivelada;
	private ProspectoOperaciones prospectoOperaciones;
	private Double montoSubsecuentes;
	private Date fecha;
	private Double montoUnitarioVida;
	private Double montoUnitarioAuto;
	
	private Double totalFinanciadoVida;
	private Double totalFinanciadoAuto;
	private Double montoSinReciboInicialVida;
	private Double montoSinReciboInicialAuto;

	private Double derechoPolizaSubsecuentes;
	private Double ivaPolizaSubsecuentes;
	private Double primaNetaPolizaSubsecuentes;
	private String modoAutomaticoVida;
	private String modoAutomaticoAuto;
	
	public FmatftMensualidadNivelada(Long idMensualidadNivelada, ProspectoOperaciones prospectoOperaciones,
			Double montoSubsecuentes, Date fecha, Double montoUnitarioVida, Double montoUnitarioAuto,
			Double totalFinanciadoVida, Double totalFinanciadoAuto, Double montoSinReciboInicialVida,
			Double montoSinReciboInicialAuto, Double derechoPolizaSubsecuentes, Double ivaPolizaSubsecuentes,
			Double primaNetaPolizaSubsecuentes, String modoAutomaticoVida, String modoAutomaticoAuto) {
		super();
		this.idMensualidadNivelada = idMensualidadNivelada;
		this.prospectoOperaciones = prospectoOperaciones;
		this.montoSubsecuentes = montoSubsecuentes;
		this.fecha = fecha;
		this.montoUnitarioVida = montoUnitarioVida;
		this.montoUnitarioAuto = montoUnitarioAuto;
		this.totalFinanciadoVida = totalFinanciadoVida;
		this.totalFinanciadoAuto = totalFinanciadoAuto;
		this.montoSinReciboInicialVida = montoSinReciboInicialVida;
		this.montoSinReciboInicialAuto = montoSinReciboInicialAuto;
		this.derechoPolizaSubsecuentes = derechoPolizaSubsecuentes;
		this.ivaPolizaSubsecuentes = ivaPolizaSubsecuentes;
		this.primaNetaPolizaSubsecuentes = primaNetaPolizaSubsecuentes;
		this.modoAutomaticoVida = modoAutomaticoVida;
		this.modoAutomaticoAuto = modoAutomaticoAuto;
	}
	
	public FmatftMensualidadNivelada() {
		
	}

	public Double getMontoUnitarioVida() {
		return montoUnitarioVida;
	}

	public void setMontoUnitarioVida(Double montoUnitarioVida) {
		this.montoUnitarioVida = montoUnitarioVida;
	}

	public Long getIdMensualidadNivelada() {
		return idMensualidadNivelada;
	}

	public void setIdMensualidadNivelada(Long idMensualidadNivelada) {
		this.idMensualidadNivelada = idMensualidadNivelada;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public Double getMontoSubsecuentes() {
		return montoSubsecuentes;
	}

	public void setMontoSubsecuentes(Double montoSubsecuentes) {
		this.montoSubsecuentes = montoSubsecuentes;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Double getTotalFinanciadoVida() {
		return totalFinanciadoVida;
	}

	public void setTotalFinanciadoVida(Double totalFinanciadoVida) {
		this.totalFinanciadoVida = totalFinanciadoVida;
	}

	public Double getTotalFinanciadoAuto() {
		return totalFinanciadoAuto;
	}

	public void setTotalFinanciadoAuto(Double totalFinanciadoAuto) {
		this.totalFinanciadoAuto = totalFinanciadoAuto;
	}

	public Double getMontoSinReciboInicialVida() {
		return montoSinReciboInicialVida;
	}

	public void setMontoSinReciboInicialVida(Double montoSinReciboInicialVida) {
		this.montoSinReciboInicialVida = montoSinReciboInicialVida;
	}

	public Double getMontoSinReciboInicialAuto() {
		return montoSinReciboInicialAuto;
	}

	public void setMontoSinReciboInicialAuto(Double montoSinReciboInicialAuto) {
		this.montoSinReciboInicialAuto = montoSinReciboInicialAuto;
	}

	public Double getMontoUnitarioAuto() {
		return montoUnitarioAuto;
	}

	public void setMontoUnitarioAuto(Double montoUnitarioAuto) {
		this.montoUnitarioAuto = montoUnitarioAuto;
	}

	public Double getDerechoPolizaSubsecuentes() {
		return derechoPolizaSubsecuentes;
	}

	public void setDerechoPolizaSubsecuentes(Double derechoPolizaSubsecuentes) {
		this.derechoPolizaSubsecuentes = derechoPolizaSubsecuentes;
	}

	public Double getIvaPolizaSubsecuentes() {
		return ivaPolizaSubsecuentes;
	}

	public void setIvaPolizaSubsecuentes(Double ivaPolizaSubsecuentes) {
		this.ivaPolizaSubsecuentes = ivaPolizaSubsecuentes;
	}

	public Double getPrimaNetaPolizaSubsecuentes() {
		return primaNetaPolizaSubsecuentes;
	}

	public void setPrimaNetaPolizaSubsecuentes(Double primaNetaPolizaSubsecuentes) {
		this.primaNetaPolizaSubsecuentes = primaNetaPolizaSubsecuentes;
	}

	public String getModoAutomaticoVida() {
		return modoAutomaticoVida;
	}

	public void setModoAutomaticoVida(String modoAutomaticoVida) {
		this.modoAutomaticoVida = modoAutomaticoVida;
	}

	public String getModoAutomaticoAuto() {
		return modoAutomaticoAuto;
	}

	public void setModoAutomaticoAuto(String modoAutomaticoAuto) {
		this.modoAutomaticoAuto = modoAutomaticoAuto;
	}
	
}
