package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@SuppressWarnings("serial")
public class SqlDatosCotizacion implements Serializable {

	private Long idProsOper;
	private Long idCotizacion;
	
	private Long plazoInicial;
	private Double valorVehiculo;
	private Double enganche;
	
	private Double mensualidadInicial;
	private Double importeFinanciado;
	private Double iva;
	private Double tasa;

	private String numCuenta;
	private String banco;
	private String nombreTarifa;
	private String domiciliado;

	private Double comisionApertura;
	private Double ivaComisionApertura;
	private Double comisionCedida;
	private Double cat;
	
	private String plan;
	
	private Double auto;
	private Double seguroVida;
	private Double seguroAuto;
	private Double comisionAperturaConIVA;
	private Double localizador;
	private Double garantiaExtendida;
	private Double accesorios;
	private Double seguroEspecial;	
	private Double asistenciaIntegral;
	private Double garantiaEstetica;
	private Double plusKey;
	private Double ceroDeducible;
	private Double llantaRin;
	private Double asistenciaFuneraria;
	private Double carCover;
	
	private Long plazoCarencia;

	public SqlDatosCotizacion() {
		super();
	}

	public SqlDatosCotizacion(Long idProsOper) {
		super();
		this.idProsOper = idProsOper;
	}

	@Id
	@Column(name="id_pros_oper")
	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	@Column(name="plazo_inicial")
	public Long getPlazoInicial() {
		return plazoInicial;
	}

	public void setPlazoInicial(Long plazoInicial) {
		this.plazoInicial = plazoInicial;
	}

	@Column(name="iva")
	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	@Column(name="id_cotizacion")
	public Long getIdCotizacion() {
		return idCotizacion;
	}

	public void setIdCotizacion(Long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}

	@Column(name="num_cuenta")
	public String getNumCuenta() {
		return numCuenta;
	}

	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}

	@Column(name="banco")
	public String getBanco() {
		return banco;
	}

	public void setBanco(String banco) {
		this.banco = banco;
	}

	@Column(name="nombre_tarifa")
	public String getNombreTarifa() {
		return nombreTarifa;
	}

	public void setNombreTarifa(String nombreTarifa) {
		this.nombreTarifa = nombreTarifa;
	}

	@Column(name="valor_vehiculo")
	public Double getValorVehiculo() {
		return valorVehiculo;
	}

	public void setValorVehiculo(Double valorVehiculo) {
		this.valorVehiculo = valorVehiculo;
	}
	
	@Column(name="enganche")
	public Double getEnganche() {
		return enganche;
	}

	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}

	@Column(name="mensualidad_inicial")
	public Double getMensualidadInicial() {
		return mensualidadInicial;
	}

	public void setMensualidadInicial(Double mensualidadInicial) {
		this.mensualidadInicial = mensualidadInicial;
	}

	@Column(name="tasa")
	public Double getTasa() {
		return tasa;
	}

	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}

	@Column(name="domiciliado")
	public String getDomiciliado() {
		return domiciliado;
	}

	public void setDomiciliado(String domiciliado) {
		this.domiciliado = domiciliado;
	}

	@Column(name="importe_financiado")
	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	@Column(name="comision_apertura")
	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	@Column(name="iva_comision_apertura")
	public Double getIvaComisionApertura() {
		return ivaComisionApertura;
	}

	public void setIvaComisionApertura(Double ivaComisionApertura) {
		this.ivaComisionApertura = ivaComisionApertura;
	}

	@Column(name="comision_cedida")
	public Double getComisionCedida() {
		return comisionCedida;
	}

	public void setComisionCedida(Double comisionCedida) {
		this.comisionCedida = comisionCedida;
	}

	@Column(name="cat")
	public Double getCat() {
		return cat;
	}

	public void setCat(Double cat) {
		this.cat = cat;
	}

	@Column(name="plan")
	public String getPlan() {
		return plan;
	}

	public void setPlan(String plan) {
		this.plan = plan;
	}

	@Column(name="auto")
	public Double getAuto() {
		return auto;
	}

	public void setAuto(Double auto) {
		this.auto = auto;
	}

	@Column(name="seguro_vida")
	public Double getSeguroVida() {
		return seguroVida;
	}

	public void setSeguroVida(Double seguroVida) {
		this.seguroVida = seguroVida;
	}

	@Column(name="seguro_auto")
	public Double getSeguroAuto() {
		return seguroAuto;
	}

	public void setSeguroAuto(Double seguroAuto) {
		this.seguroAuto = seguroAuto;
	}
	
	@Column(name="plus_key")
	public Double getPlusKey() {
		return plusKey;
	}

	public void setPlusKey(Double plusKey) {
		this.plusKey = plusKey;
	}

	@Column(name="comision_apertura_con_iva")
	public Double getComisionAperturaConIVA() {
		return comisionAperturaConIVA;
	}

	public void setComisionAperturaConIVA(Double comisionAperturaConIVA) {
		this.comisionAperturaConIVA = comisionAperturaConIVA;
	}

	@Column(name="localizador")
	public Double getLocalizador() {
		return localizador;
	}

	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}

	@Column(name="garantia_extendida")
	public Double getGarantiaExtendida() {
		return garantiaExtendida;
	}

	public void setGarantiaExtendida(Double garantiaExtendida) {
		this.garantiaExtendida = garantiaExtendida;
	}

	@Column(name="accesorios")
	public Double getAccesorios() {
		return accesorios;
	}

	public void setAccesorios(Double accesorios) {
		this.accesorios = accesorios;
	}

	@Column(name="seguro_especial")
	public Double getSeguroEspecial() {
		return seguroEspecial;
	}

	public void setSeguroEspecial(Double seguroEspecial) {
		this.seguroEspecial = seguroEspecial;
	}

	@Column(name="asistencia_integral")
	public Double getAsistenciaIntegral() {
		return asistenciaIntegral;
	}

	public void setAsistenciaIntegral(Double asistenciaIntegral) {
		this.asistenciaIntegral = asistenciaIntegral;
	}

	@Column(name="garantia_estetica")
	public Double getGarantiaEstetica() {
		return garantiaEstetica;
	}

	public void setGarantiaEstetica(Double garantiaEstetica) {
		this.garantiaEstetica = garantiaEstetica;
	}
	@Column(name="plazo_carencia")
	public Long getPlazoCarencia() {
		return plazoCarencia;
	}

	public void setPlazoCarencia(Long plazoCarencia) {
		this.plazoCarencia = plazoCarencia;
	}

	@Column(name="cero_deducible")
	public Double getCeroDeducible() {
		return ceroDeducible;
	}

	public void setCeroDeducible(Double ceroDeducible) {
		this.ceroDeducible = ceroDeducible;
	}
	@Column(name="llanta_rin")
	public Double getLlantaRin() {
		return llantaRin;
	}

	public void setLlantaRin(Double llantaRin) {
		this.llantaRin = llantaRin;
	}

	@Column(name="asistencia_funeraria")
	public Double getAsistenciaFuneraria() {
		return asistenciaFuneraria;
	}

	public void setAsistenciaFuneraria(Double asistenciaFuneraria) {
		this.asistenciaFuneraria = asistenciaFuneraria;
	}
	@Column(name="car_cover")
	public Double getCarCover() {
		return carCover;
	}

	public void setCarCover(Double carCover) {
		this.carCover = carCover;
	}
	
	
	
	
	
}
