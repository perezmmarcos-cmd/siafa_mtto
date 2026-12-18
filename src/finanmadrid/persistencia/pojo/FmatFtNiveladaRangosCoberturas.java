package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatFtNiveladaRangosCoberturas implements java.io.Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Long   idNiveladaRangos;
	private Long   reciboInicial;
	private Long   reciboFinal;
	private Date   fechaInicialRangoArranque;
	private Date   fechaInicialRangoTermino;
	private Double montoVida;
	private Double montoAuto;
	private Date   fechaFinRangoArranque;
	private Date   fechaFinRangoTermino;
	private String seguroVidaActivo;
	private String seguroAutoActivo;
	private Operaciones operaciones;
	private ProspectoOperaciones prospectoOperaciones;
	private Long mesesContingenciaAuto;
	private Long mesesContingenciaVida;
	private String polizaExtraVida;
	private String polizaExtraAuto;
	
	
	public FmatFtNiveladaRangosCoberturas() {
	
	}


	public FmatFtNiveladaRangosCoberturas(Long idNiveladaRangos, Long reciboInicial, Long reciboFinal,
			Date fechaInicialRangoArranque, Date fechaInicialRangoTermino, Double montoVida, Double montoAuto,
			Date fechaFinRangoArranque, Date fechaFinRangoTermino, String seguroVidaActivo, String seguroAutoActivo,
			Operaciones operaciones, ProspectoOperaciones prospectoOperaciones, Long mesesContingenciaAuto,
			Long mesesContingenciaVida, String polizaExtraVida, String polizaExtraAuto) {
		super();
		this.idNiveladaRangos = idNiveladaRangos;
		this.reciboInicial = reciboInicial;
		this.reciboFinal = reciboFinal;
		this.fechaInicialRangoArranque = fechaInicialRangoArranque;
		this.fechaInicialRangoTermino = fechaInicialRangoTermino;
		this.montoVida = montoVida;
		this.montoAuto = montoAuto;
		this.fechaFinRangoArranque = fechaFinRangoArranque;
		this.fechaFinRangoTermino = fechaFinRangoTermino;
		this.seguroVidaActivo = seguroVidaActivo;
		this.seguroAutoActivo = seguroAutoActivo;
		this.operaciones = operaciones;
		this.prospectoOperaciones = prospectoOperaciones;
		this.mesesContingenciaAuto = mesesContingenciaAuto;
		this.mesesContingenciaVida = mesesContingenciaVida;
		this.polizaExtraVida = polizaExtraVida;
		this.polizaExtraAuto = polizaExtraAuto;
	}


	public Long getIdNiveladaRangos() {
		return idNiveladaRangos;
	}



	public void setIdNiveladaRangos(Long idNiveladaRangos) {
		this.idNiveladaRangos = idNiveladaRangos;
	}



	public Long getReciboInicial() {
		return reciboInicial;
	}



	public void setReciboInicial(Long reciboInicial) {
		this.reciboInicial = reciboInicial;
	}



	public Long getReciboFinal() {
		return reciboFinal;
	}



	public void setReciboFinal(Long reciboFinal) {
		this.reciboFinal = reciboFinal;
	}



	public Date getFechaInicialRangoArranque() {
		return fechaInicialRangoArranque;
	}



	public void setFechaInicialRangoArranque(Date fechaInicialRangoArranque) {
		this.fechaInicialRangoArranque = fechaInicialRangoArranque;
	}



	public Date getFechaInicialRangoTermino() {
		return fechaInicialRangoTermino;
	}



	public void setFechaInicialRangoTermino(Date fechaInicialRangoTermino) {
		this.fechaInicialRangoTermino = fechaInicialRangoTermino;
	}



	public Double getMontoVida() {
		return montoVida;
	}



	public void setMontoVida(Double montoVida) {
		this.montoVida = montoVida;
	}



	public Double getMontoAuto() {
		return montoAuto;
	}



	public void setMontoAuto(Double montoAuto) {
		this.montoAuto = montoAuto;
	}



	public Date getFechaFinRangoArranque() {
		return fechaFinRangoArranque;
	}



	public void setFechaFinRangoArranque(Date fechaFinRangoArranque) {
		this.fechaFinRangoArranque = fechaFinRangoArranque;
	}



	public Date getFechaFinRangoTermino() {
		return fechaFinRangoTermino;
	}



	public void setFechaFinRangoTermino(Date fechaFinRangoTermino) {
		this.fechaFinRangoTermino = fechaFinRangoTermino;
	}



	public String getSeguroVidaActivo() {
		return seguroVidaActivo;
	}



	public void setSeguroVidaActivo(String seguroVidaActivo) {
		this.seguroVidaActivo = seguroVidaActivo;
	}



	public String getSeguroAutoActivo() {
		return seguroAutoActivo;
	}



	public void setSeguroAutoActivo(String seguroAutoActivo) {
		this.seguroAutoActivo = seguroAutoActivo;
	}



	public Operaciones getOperaciones() {
		return operaciones;
	}



	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}



	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}



	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}



	public Long getMesesContingenciaAuto() {
		return mesesContingenciaAuto;
	}



	public void setMesesContingenciaAuto(Long mesesContingenciaAuto) {
		this.mesesContingenciaAuto = mesesContingenciaAuto;
	}



	public Long getMesesContingenciaVida() {
		return mesesContingenciaVida;
	}



	public void setMesesContingenciaVida(Long mesesContingenciaVida) {
		this.mesesContingenciaVida = mesesContingenciaVida;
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