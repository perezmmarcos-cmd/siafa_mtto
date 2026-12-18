package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusBiometria;

@SuppressWarnings("serial")
public class SqlFormatoPago implements Serializable {
	private String 	contrato;
	private Long 	idProsOper;
	private Long 	idOper;
	private Date 	fechaFirma;
	private String 	nombreCliente;
	private String 	proveedor;
	private Long	plazo;
	private Double 	valorVehiculo;
	private Double 	enganche;
	private Double	accesorios;
	private Double	garantiaExt;
	private Double  totalPagar;
	private Double	seguroAuto;
	private Double	seguroVida;
	private Double	comisionApertura;
	private Double	subTotal;
	private Double	localizador;
	private Double  asistenciaIntegral;
	private Double  garantiaEstetica;
	private Double	plusKey;
	private Double	ceroDeducible;
	private Double  llantaRin;
	private Double  asistenciaFuneraria;
	private Double	carCover;
	private Double	totalFinanciar;
	private String 	polizaAuto;
	private String 	polizaVida;
	private String	agenteAuto;
	private String 	agenteVida;
	private String 	oficina;
	private Date 	fechaFormatopago;
	private String  estatusFormatoPago;
	private Date 	fechaTesoreria;
	private String 	usuario;
	private String  rechazo;
	
	private boolean seleccionada;
	
	private Long idReestructura;
	private Long idPuc;
	private Long idBiometria;
	private String biometriaDato;
	private String repetitivo;
	private String buenPerfil;
	
	
	
	public String getBiometriaDato() {
		if(idBiometria == null){
			biometriaDato = "";
		}else if(SiafaConstantes.UNO_LONG.equals(idBiometria)){
			biometriaDato = EstatusBiometria.SIN_ENROLAR.getDescripcion();
		}else if(SiafaConstantes.DOS_LONG.equals(idBiometria)){
			biometriaDato = EstatusBiometria.EN_PROCESO.getDescripcion();
		}else if(SiafaConstantes.TRES_LONG.equals(idBiometria)){
			biometriaDato = EstatusBiometria.ENROLADO.getDescripcion();
		}
		return biometriaDato;
		
	}
	public void setBiometriaDato(String biometriaDato) {
		this.biometriaDato = biometriaDato;
	}
	public Long getIdPuc() {
		return idPuc;
	}
	public void setIdPuc(Long idPuc) {
		this.idPuc = idPuc;
	}
	public Long getIdBiometria() {
		return idBiometria;
	}
	public void setIdBiometria(Long idBiometria) {
		this.idBiometria = idBiometria;
	}
	public Long getIdReestructura() {
		return idReestructura;
	}
	public void setIdReestructura(Long idReestructura) {
		this.idReestructura = idReestructura;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Date getFechaFirma() {
		return fechaFirma;
	}
	public void setFechaFirma(Date fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public String getProveedor() {
		return proveedor;
	}
	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
	public Double getValorVehiculo() {
		return valorVehiculo;
	}
	public void setValorVehiculo(Double valorVehiculo) {
		this.valorVehiculo = valorVehiculo;
	}
	public Double getEnganche() {
		return enganche;
	}
	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}
	public Double getTotalPagar() {
		return totalPagar;
	}
	public void setTotalPagar(Double totalPagar) {
		this.totalPagar = totalPagar;
	}
	public Double getAccesorios() {
		return accesorios;
	}
	public void setAccesorios(Double accesorios) {
		this.accesorios = accesorios;
	}
	public Double getGarantiaExt() {
		return garantiaExt;
	}
	public void setGarantiaExt(Double garantiaExt) {
		this.garantiaExt = garantiaExt;
	}
	public Double getSeguroAuto() {
		return seguroAuto;
	}
	public void setSeguroAuto(Double seguroAuto) {
		this.seguroAuto = seguroAuto;
	}
	public Double getSeguroVida() {
		return seguroVida;
	}
	public void setSeguroVida(Double seguroVida) {
		this.seguroVida = seguroVida;
	}
	public Double getComisionApertura() {
		return comisionApertura;
	}
	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}
	public Double getSubTotal() {
		return subTotal;
	}
	public void setSubTotal(Double subTotal) {
		this.subTotal = subTotal;
	}
	public Double getLocalizador() {
		return localizador;
	}
	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}
	public Double getAsistenciaIntegral() {
		return asistenciaIntegral;
	}
	public void setAsistenciaIntegral(Double asistenciaIntegral) {
		this.asistenciaIntegral = asistenciaIntegral;
	}
	public Double getTotalFinanciar() {
		return totalFinanciar;
	}
	public void setTotalFinanciar(Double totalFinanciar) {
		this.totalFinanciar = totalFinanciar;
	}
	public String getPolizaAuto() {
		return polizaAuto;
	}
	public void setPolizaAuto(String polizaAuto) {
		this.polizaAuto = polizaAuto;
	}
	public String getPolizaVida() {
		return polizaVida;
	}
	public void setPolizaVida(String polizaVida) {
		this.polizaVida = polizaVida;
	}
	public String getAgenteAuto() {
		return agenteAuto;
	}
	public void setAgenteAuto(String agenteAuto) {
		this.agenteAuto = agenteAuto;
	}
	public String getAgenteVida() {
		return agenteVida;
	}
	public void setAgenteVida(String agenteVida) {
		this.agenteVida = agenteVida;
	}
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	public Date getFechaFormatopago() {
		return fechaFormatopago;
	}
	public void setFechaFormatopago(Date fechaFormatopago) {
		this.fechaFormatopago = fechaFormatopago;
	}
	public String getEstatusFormatoPago() {
		return estatusFormatoPago;
	}
	public void setEstatusFormatoPago(String estatusFormatoPago) {
		this.estatusFormatoPago = estatusFormatoPago;
	}
	public Date getFechaTesoreria() {
		return fechaTesoreria;
	}
	public void setFechaTesoreria(Date fechaTesoreria) {
		this.fechaTesoreria = fechaTesoreria;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getRechazo() {
		return rechazo;
	}
	public void setRechazo(String rechazo) {
		this.rechazo = rechazo;
	}
	public Double getGarantiaEstetica() {
		return garantiaEstetica;
	}
	public void setGarantiaEstetica(Double garantiaEstetica) {
		this.garantiaEstetica = garantiaEstetica;
	}
	public Double getPlusKey() {
		return plusKey;
	}
	public void setPlusKey(Double plusKey) {
		this.plusKey = plusKey;
	}
	public boolean isSeleccionada() {
		return seleccionada;
	}
	public void setSeleccionada(boolean seleccionada) {
		this.seleccionada = seleccionada;
	}
	public Double getCeroDeducible() {
		return ceroDeducible;
	}
	public void setCeroDeducible(Double ceroDeducible) {
		this.ceroDeducible = ceroDeducible;
	}
	public Double getLlantaRin() {
		return llantaRin;
	}
	public void setLlantaRin(Double llantaRin) {
		this.llantaRin = llantaRin;
	}
	public Double getAsistenciaFuneraria() {
		return asistenciaFuneraria;
	}
	public void setAsistenciaFuneraria(Double asistenciaFuneraria) {
		this.asistenciaFuneraria = asistenciaFuneraria;
	}
	public Double getCarCover() {
		return carCover;
	}
	public void setCarCover(Double carCover) {
		this.carCover = carCover;
	}
	public String getRepetitivo() {
		return repetitivo;
	}
	public void setRepetitivo(String repetitivo) {
		this.repetitivo = repetitivo;
	}
	public String getBuenPerfil() {
		return buenPerfil;
	}
	public void setBuenPerfil(String buenPerfil) {
		this.buenPerfil = buenPerfil;
	}
	
}
