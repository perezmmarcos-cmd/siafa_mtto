package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;

public class SqlAccesorios implements Serializable, GuiableOperacion {
	
	private static final long serialVersionUID = -1413231419071279224L;
	
	private Long idProsOper;	
	private Double auto;
	private Double seguroVida;
	private Double seguroAuto;
	private Double comisionApertura;
	private Double ivaComisionApertura;
	private Double localizador;
	private Double garantiaExtendida;
	private Double accesorios;
	private Double seguroEspecial;
	private Long   idOper;
	private Double comisionCedida;
	private Long   idEstatusCartera;
	private Long   idTipoCartera;
	private Long   referencia;
	private Long   numeroRecibo;
	private Long   tipoReferencia;
	private Double asistenciaIntegral;
	private Double garantiaEstetica;
	private Double plusKey;
	private Double ceroDeducible;
	private Double llantaRin;
	private Double asistenciaFuneraria;
	private Double carCover;
	
	public SqlAccesorios() {
	}
	
	
	
	public SqlAccesorios(Long idOper, Double auto, Double seguroVida, Double seguroAuto, Double comisionApertura, Double ivaComisionApertura) {
		super();
		this.auto = auto;
		this.seguroVida = seguroVida;
		this.seguroAuto = seguroAuto;
		this.comisionApertura = comisionApertura;
		this.ivaComisionApertura = ivaComisionApertura;
		this.idOper = idOper;
	}



	public SqlAccesorios(Long idProsOper, Double auto, Double seguroVida,
			Double seguroAuto, Double comisionApertura,
			Double ivaComisionApertura, Double localizador,
			Double garantiaExtendida, Double accesorios, Double seguroEspecial,
			Long idOper, Double comisionCedida, Long idEstatusCartera,
			Long idTipoCartera, Long referencia, Long numeroRecibo,
			Long tipoReferencia) {
		super();
		this.idProsOper = idProsOper;
		this.auto = auto;
		this.seguroVida = seguroVida;
		this.seguroAuto = seguroAuto;
		this.comisionApertura = comisionApertura;
		this.ivaComisionApertura = ivaComisionApertura;
		this.localizador = localizador;
		this.garantiaExtendida = garantiaExtendida;
		this.accesorios = accesorios;
		this.seguroEspecial = seguroEspecial;
		this.idOper = idOper;
		this.comisionCedida = comisionCedida;
		this.idEstatusCartera = idEstatusCartera;
		this.idTipoCartera = idTipoCartera;
		this.referencia = referencia;
		this.numeroRecibo = numeroRecibo;
		this.tipoReferencia = tipoReferencia;
	}
	public void setIdEstatusCartera(Long idEstatusCartera) {
		this.idEstatusCartera = idEstatusCartera;
	}
	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Double getComisionCedida() {
		if (comisionCedida == null){
			comisionCedida = 0.0;
		}
		return this.comisionCedida;
	}
	public void setComisionCedida(Double comisionCedida) {
		this.comisionCedida = comisionCedida;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Double getAuto() {
		return auto;
	}
	public void setAuto(Double auto) {
		this.auto = auto;
	}
	public Double getSeguroVida() {
		return seguroVida;
	}
	public void setSeguroVida(Double seguroVida) {
		this.seguroVida = seguroVida;
	}
	public Double getSeguroAuto() {
		return seguroAuto;
	}
	public void setSeguroAuto(Double seguroAuto) {
		this.seguroAuto = seguroAuto;
	}
	public Double getComisionApertura() {
		return comisionApertura;
	}
	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}
	public Double getIvaComisionApertura() {
		return ivaComisionApertura;
	}
	public void setIvaComisionApertura(Double ivaComisionApertura) {
		this.ivaComisionApertura = ivaComisionApertura;
	}
	public Double getLocalizador() {
		return localizador;
	}
	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}
	public Double getGarantiaExtendida() {
		return garantiaExtendida;
	}
	public void setGarantiaExtendida(Double garantiaExtendida) {
		this.garantiaExtendida = garantiaExtendida;
	}
	public Double getAccesorios() {
		return accesorios;
	}
	public void setAccesorios(Double accesorios) {
		this.accesorios = accesorios;
	}
	public Double getSeguroEspecial() {
		return seguroEspecial;
	}
	public void setSeguroEspecial(Double seguroEspecial) {
		this.seguroEspecial = seguroEspecial;
	}
	@Override
	public Long getIdEstatusCartera() {
		return idEstatusCartera;
	}
	@Override
	public Long getIdOper() {
		return idOper;
	}
	@Override
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}
	@Override
	public Long getIdBanco() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Long getNumeroRecibo() {
		return numeroRecibo;
	}
	@Override
	public Long getReferencia() {
		return referencia;
	}
	@Override
	public Long getTipoReferencia() {
		return tipoReferencia;
	}
	
	public void setTipoReferencia(Long tipoReferencia) {
		this.tipoReferencia = tipoReferencia;
	}
	public void setReferencia(Long referencia) {
		this.referencia = referencia;
	}



	public Double getAsistenciaIntegral() {
		return asistenciaIntegral;
	}



	public void setAsistenciaIntegral(Double asistenciaIntegral) {
		this.asistenciaIntegral = asistenciaIntegral;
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
	
}
