package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 21/06/2016
 */
@SuppressWarnings("serial")
public class SeguimientoComercialDiarioContratosPagados implements Serializable {

	private Long solicitud;
	private String contrato;
	private String titular;
	private String oficina;
	private String asesorFmm;
	private String fechaPago;
	private String producto;
	private Float tasa;
	private Long plazo;
	private Double importeFinanciado;
	private Double comisionCobrada;
	private Double comisionPagada;
	private Double valorFactura;
	private Double enganche;
	private Float enganchePor;
	private String marca;
	private String subTipo;
	private Double autoFinan;
	private Double accesorios;
	private Double garantiaExtendida;
	private Double seguroAuto;
	private Double seguroVida;
	private Double localizador;
	private Double beneficia;
	private Double garantiaEstetica;
	private Double plusKey;
	private Double comisionApertura;
	private Double otrosGastos;
	private String cat;
	private String pr;
	private String vendedor;
	private String sucursalCi;
	private String regionalCi;
	private Double ceroDeducible;
	private Double llantaRin;
	private Double asistenciaFuneraria;
	private Double carCover;
	private String serie;
	private String anio;
	private String niveladoTradicional;
	private String modoRenovacionVida;
	private String modoRenovacionAuto;
	
	public SeguimientoComercialDiarioContratosPagados() {
		super();
	}

	
	
	
	public SeguimientoComercialDiarioContratosPagados(Long solicitud,
			String contrato, String titular, String oficina, String asesorFmm,
			String fechaPago, String producto, Float tasa, Long plazo,
			Double importeFinanciado, Double comisionCobrada,
			Double comisionPagada, Double valorFactura, Double enganche,
			Float enganchePor, String marca, String subTipo, Double autoFinan,
			Double accesorios, Double garantiaExtendida, Double seguroAuto,
			Double seguroVida, Double localizador, Double beneficia,
			Double garantiaEstetica, Double plusKey, Double comisionApertura,
			Double otrosGastos, String cat, String pr, String vendedor,
			String sucursalCi, String regionalCi, Double ceroDeducible, Double llantaRin,
			Double asistenciaFuneraria, Double carCover) {
		super();
		this.solicitud = solicitud;
		this.contrato = contrato;
		this.titular = titular;
		this.oficina = oficina;
		this.asesorFmm = asesorFmm;
		this.fechaPago = fechaPago;
		this.producto = producto;
		this.tasa = tasa;
		this.plazo = plazo;
		this.importeFinanciado = importeFinanciado;
		this.comisionCobrada = comisionCobrada;
		this.comisionPagada = comisionPagada;
		this.valorFactura = valorFactura;
		this.enganche = enganche;
		this.enganchePor = enganchePor;
		this.marca = marca;
		this.subTipo = subTipo;
		this.autoFinan = autoFinan;
		this.accesorios = accesorios;
		this.garantiaExtendida = garantiaExtendida;
		this.seguroAuto = seguroAuto;
		this.seguroVida = seguroVida;
		this.localizador = localizador;
		this.beneficia = beneficia;
		this.garantiaEstetica = garantiaEstetica;
		this.plusKey = plusKey;
		this.comisionApertura = comisionApertura;
		this.otrosGastos = otrosGastos;
		this.cat = cat;
		this.pr = pr;
		this.vendedor = vendedor;
		this.sucursalCi = sucursalCi;
		this.regionalCi = regionalCi;
		this.ceroDeducible = ceroDeducible;
		this.llantaRin = llantaRin;
		this.asistenciaFuneraria = asistenciaFuneraria;
		this.carCover = carCover;
	}


	public Double getCarCover() {
		return carCover;
	}

	public void setCarCover(Double carCover) {
		this.carCover = carCover;
	}

	public Double getAsistenciaFuneraria() {
		return asistenciaFuneraria;
	}

	public void setAsistenciaFuneraria(Double asistenciaFuneraria) {
		this.asistenciaFuneraria = asistenciaFuneraria;
	}

	public Double getLlantaRin() {
		return llantaRin;
	}

	public void setLlantaRin(Double llantaRin) {
		this.llantaRin = llantaRin;
	}

	public Double getCeroDeducible() {
		return ceroDeducible;
	}

	public void setCeroDeducible(Double ceroDeducible) {
		this.ceroDeducible = ceroDeducible;
	}

	public Double getPlusKey() {
		return plusKey;
	}

	public void setPlusKey(Double plusKey) {
		this.plusKey = plusKey;
	}

	public String getSucursalCi() {
		return sucursalCi;
	}

	public void setSucursalCi(String sucursalCi) {
		this.sucursalCi = sucursalCi;
	}

	public String getRegionalCi() {
		return regionalCi;
	}

	public void setRegionalCi(String regionalCi) {
		this.regionalCi = regionalCi;
	}

	public String getVendedor() {
		return vendedor;
	}

	public void setVendedor(String vendedor) {
		this.vendedor = vendedor;
	}

	public String getPr() {
		return pr;
	}

	public void setPr(String pr) {
		this.pr = pr;
	}

	public Long getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public String getAsesorFmm() {
		return asesorFmm;
	}

	public void setAsesorFmm(String asesorFmm) {
		this.asesorFmm = asesorFmm;
	}

	public String getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(String fechaPago) {
		this.fechaPago = fechaPago;
	}

	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	public Float getTasa() {
		return tasa;
	}

	public void setTasa(Float tasa) {
		this.tasa = tasa;
	}

	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	public Double getComisionCobrada() {
		return comisionCobrada;
	}

	public void setComisionCobrada(Double comisionCobrada) {
		this.comisionCobrada = comisionCobrada;
	}

	public Double getComisionPagada() {
		return comisionPagada;
	}

	public void setComisionPagada(Double comisionPagada) {
		this.comisionPagada = comisionPagada;
	}

	public Double getValorFactura() {
		return valorFactura;
	}

	public void setValorFactura(Double valorFactura) {
		this.valorFactura = valorFactura;
	}

	public Double getEnganche() {
		return enganche;
	}

	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}

	public Float getEnganchePor() {
		return enganchePor;
	}

	public void setEnganchePor(Float enganchePor) {
		this.enganchePor = enganchePor;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getSubTipo() {
		return subTipo;
	}

	public void setSubTipo(String subTipo) {
		this.subTipo = subTipo;
	}

	public Double getAutoFinan() {
		return autoFinan;
	}

	public void setAutoFinan(Double autoFinan) {
		this.autoFinan = autoFinan;
	}

	public Double getAccesorios() {
		return accesorios;
	}

	public void setAccesorios(Double accesorios) {
		this.accesorios = accesorios;
	}

	public Double getGarantiaExtendida() {
		return garantiaExtendida;
	}

	public void setGarantiaExtendida(Double garantiaExtendida) {
		this.garantiaExtendida = garantiaExtendida;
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

	public Double getLocalizador() {
		return localizador;
	}

	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}

	public Double getBeneficia() {
		return beneficia;
	}

	public void setBeneficia(Double beneficia) {
		this.beneficia = beneficia;
	}

	public Double getGarantiaEstetica() {
		return garantiaEstetica;
	}

	public void setGarantiaEstetica(Double garantiaEstetica) {
		this.garantiaEstetica = garantiaEstetica;
	}

	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Double getOtrosGastos() {
		return otrosGastos;
	}

	public void setOtrosGastos(Double otrosGastos) {
		this.otrosGastos = otrosGastos;
	}

	public String getCat() {
		return cat;
	}

	public void setCat(String cat) {
		this.cat = cat;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public String getAnio() {
		return anio;
	}

	public void setAnio(String anio) {
		this.anio = anio;
	}




	public String getNiveladoTradicional() {
		return niveladoTradicional;
	}




	public void setNiveladoTradicional(String niveladoTradicional) {
		this.niveladoTradicional = niveladoTradicional;
	}




	public String getModoRenovacionVida() {
		return modoRenovacionVida;
	}




	public void setModoRenovacionVida(String modoRenovacionVida) {
		this.modoRenovacionVida = modoRenovacionVida;
	}




	public String getModoRenovacionAuto() {
		return modoRenovacionAuto;
	}




	public void setModoRenovacionAuto(String modoRenovacionAuto) {
		this.modoRenovacionAuto = modoRenovacionAuto;
	}
	
	
	
	
	
}
