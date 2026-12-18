package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class SqlConsultaRangosNivelada implements Serializable {

	private Long   indicador;
	private Long   controlRenovacion;
	private Long   reciboInicial;
	private Long   reciboFinal;
	private Date   fechaInicialRangoArranque;
	private Date   fechaInicialRangoTermino;
	private Date   fechaFinRangoArranque;
	private Date   fechaFinRangoTermino;
	private Date   fechaExigibleRangoArranque;
	private Date   fechaExigibleRangoTermino;
	private Double montoVida;
	private Double montoAuto;
	private String seguroVidaActivo;
	private String seguroAutoActivo;
	private String numeroContrato;
	private String nombreCliente;
	private Long   idOper;
	private Long   idNiveladaRangos;
	private Long   idProsOper;
	private Long   idTipoSeguro;
	private String modoRenovacionAutomaticoVida;
	private String modoRenovacionAutomaticoAuto;
	private String polizaExtraVida;
	private String polizaExtraAuto;

	
	public SqlConsultaRangosNivelada() {
		super();
	}
	

	public SqlConsultaRangosNivelada(Long indicador, Long controlRenovacion, Long reciboInicial, Long reciboFinal,
			Date fechaInicialRangoArranque, Date fechaInicialRangoTermino, Date fechaFinRangoArranque,
			Date fechaFinRangoTermino, Date fechaExigibleRangoArranque, Date fechaExigibleRangoTermino,
			Double montoVida, Double montoAuto, String seguroVidaActivo, String seguroAutoActivo, String numeroContrato,
			String nombreCliente, Long idOper, Long idNiveladaRangos, Long idProsOper, Long idTipoSeguro,
			String modoRenovacionAutomaticoVida, String modoRenovacionAutomaticoAuto) {
		super();
		this.indicador = indicador;
		this.controlRenovacion = controlRenovacion;
		this.reciboInicial = reciboInicial;
		this.reciboFinal = reciboFinal;
		this.fechaInicialRangoArranque = fechaInicialRangoArranque;
		this.fechaInicialRangoTermino = fechaInicialRangoTermino;
		this.fechaFinRangoArranque = fechaFinRangoArranque;
		this.fechaFinRangoTermino = fechaFinRangoTermino;
		this.fechaExigibleRangoArranque = fechaExigibleRangoArranque;
		this.fechaExigibleRangoTermino = fechaExigibleRangoTermino;
		this.montoVida = montoVida;
		this.montoAuto = montoAuto;
		this.seguroVidaActivo = seguroVidaActivo;
		this.seguroAutoActivo = seguroAutoActivo;
		this.numeroContrato = numeroContrato;
		this.nombreCliente = nombreCliente;
		this.idOper = idOper;
		this.idNiveladaRangos = idNiveladaRangos;
		this.idProsOper = idProsOper;
		this.idTipoSeguro = idTipoSeguro;
		this.modoRenovacionAutomaticoVida = modoRenovacionAutomaticoVida;
		this.modoRenovacionAutomaticoAuto = modoRenovacionAutomaticoAuto;
	}

	public Long getIndicador() {
		return indicador;
	}
	public void setIndicador(Long indicador) {
		this.indicador = indicador;
	}
	public Long getControlRenovacion() {
		return controlRenovacion;
	}
	public void setControlRenovacion(Long controlRenovacion) {
		this.controlRenovacion = controlRenovacion;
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
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public Date getFechaExigibleRangoArranque() {
		return fechaExigibleRangoArranque;
	}

	public void setFechaExigibleRangoArranque(Date fechaExigibleRangoArranque) {
		this.fechaExigibleRangoArranque = fechaExigibleRangoArranque;
	}

	public Date getFechaExigibleRangoTermino() {
		return fechaExigibleRangoTermino;
	}

	public void setFechaExigibleRangoTermino(Date fechaExigibleRangoTermino) {
		this.fechaExigibleRangoTermino = fechaExigibleRangoTermino;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdNiveladaRangos() {
		return idNiveladaRangos;
	}

	public void setIdNiveladaRangos(Long idNiveladaRangos) {
		this.idNiveladaRangos = idNiveladaRangos;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getIdTipoSeguro() {
		return idTipoSeguro;
	}

	public void setIdTipoSeguro(Long idTipoSeguro) {
		this.idTipoSeguro = idTipoSeguro;
	}


	public String getModoRenovacionAutomaticoVida() {
		return modoRenovacionAutomaticoVida;
	}


	public void setModoRenovacionAutomaticoVida(String modoRenovacionAutomaticoVida) {
		this.modoRenovacionAutomaticoVida = modoRenovacionAutomaticoVida;
	}


	public String getModoRenovacionAutomaticoAuto() {
		return modoRenovacionAutomaticoAuto;
	}


	public void setModoRenovacionAutomaticoAuto(String modoRenovacionAutomaticoAuto) {
		this.modoRenovacionAutomaticoAuto = modoRenovacionAutomaticoAuto;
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