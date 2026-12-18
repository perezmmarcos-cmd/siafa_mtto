package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ
 * @since 24/05/2024
 *
 */
public class SqlReporte438 implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 907777354487008237L;

	private Long 	reporte;
	
	private String 	idacreditado;
	private String 	nombreacreditado;
	private String	rfcacreditado;
	private String	clasificacion;
	
	private String 	probabilidadincumplimiento;
	private Long 	puntajecrediticiototal;
	private Long 	puntajecrediticiocuantitativo;
	private Long 	puntajecrediticiocualitativo;
	private Long 	reportadosic;
	private Long 	alfa;
	private Long 	hitsic;
	private Long 	fechasic;
	private Long 	fechaedosfinancieros;
	private Long 	mesestranscurridos;
	private Long 	idcarterariesgo;
	private Long 	lugarradica;
	private Long 	acreditadodomextranjero;
	private Long 	scian;
	
	private Long	ppctpagobanc12meses;
	private Long	ppctpagonobanc12meses;
	private Long	pmaxnumatrasos7m;
	private Long	ppctsaldos4m;
	private Long	prendimientosobrecapital;
	private Long	pperiodocobrosadeudores;
	private Long	prazonefectivoactivototal;
	private Long	prazondecoberturainteres;
	private Long	prazondelefectivo;
	private Long	prazondeusoactivosfijos;
	private Long	prazondeventascapitaloperativoempleado;
	private Long	prazondecostofinanciamientoventas;
	private Long	protaciondeactivostotales;
	private Long	pperiododepagoacreedores;
	private Long	prazondecapitaltrabajoventas;
	private Long	pmargenbrutoutilidad;
	
	private Float	pctbk12pctpromt;
	private Float	pctnbk12pctpromt;
	private Long	maxnumatrasosult7m;
	private Float	pctsaldosindiasatraso4m;
	private String	utilidadnetaanual;
	private String	capitalcontable;
	private Float	rendimientosobrecapital;
	private String	cuentasdocumentoscobrar;
	private String	ingresosanuales;
	private Float	periodocobrodeudoresefectivo;
	private String	efectivo;
	private String	activototal;
	private Float	razonefectivoactivototal;
	private String	utilidadoperacionanual;
	private Float	gastosinteresesanuales;
	private Float	razoncoberturainteres;
	private String	inversionescortoplazo;
	private String	pasivocirculante;
	private Float	razondelefectivo;
	private String	propiedadplantaequipo;
	private Double	razonusoactivosfijos;
	private Double	razonventascapitaloperativoempleado;
	private Float	razoncostofinanciamientoventas;
	private Float	rotacionactivostotales;
	private String	proveedores;
	private Float	prestamoscortoplazo;
	private String	costoventasanual;
	private Float	periodopagoacreedores;
	private String	activocirculante;
	private Float	razoncapitaltrabajoventas;
	private String	utilidadbrutaanual;
	private Float	margenbrutoutilidad;
	private String	ventasnetastotalesanuales;
	private String	pasivototalanual;
	
	private Long	pestabilidadeconomica;
	private Long	pcaractcompetencia;
	private Long	pclientes;
	private Long	pestructuraorganizacional;
	private Long	pfinanauditados;
	private Long	pcomposicionaccionaria;
	
	
	public SqlReporte438() {
		super();
	}

	public SqlReporte438(Long reporte, String idacreditado, String nombreacreditado, String rfcacreditado,
			String clasificacion, String probabilidadincumplimiento, Long puntajecrediticiototal,
			Long puntajecrediticiocuantitativo, Long puntajecrediticiocualitativo, Long reportadosic, Long alfa,
			Long hitsic, Long fechasic, Long fechaedosfinancieros, Long mesestranscurridos, Long idcarterariesgo,
			Long lugarradica, Long acreditadodomextranjero, Long scian, Long ppctpagobanc12meses,
			Long ppctpagonobanc12meses, Long pmaxnumatrasos7m, Long ppctsaldos4m, Long prendimientosobrecapital,
			Long pperiodocobrosadeudores, Long prazonefectivoactivototal, Long prazondecoberturainteres,
			Long prazondelefectivo, Long prazondeusoactivosfijos, Long prazondeventascapitaloperativoempleado,
			Long prazondecostofinanciamientoventas, Long protaciondeactivostotales, Long pperiododepagoacreedores,
			Long prazondecapitaltrabajoventas, Long pmargenbrutoutilidad, Float pctbk12pctpromt, Float pctnbk12pctpromt,
			Long maxnumatrasosult7m, Float pctsaldosindiasatraso4m, String utilidadnetaanual, String capitalcontable,
			Float rendimientosobrecapital, String cuentasdocumentoscobrar, String ingresosanuales,
			Float periodocobrodeudoresefectivo, String efectivo, String activototal, Float razonefectivoactivototal,
			String utilidadoperacionanual, Float gastosinteresesanuales, Float razoncoberturainteres,
			String inversionescortoplazo, String pasivocirculante, Float razondelefectivo, String propiedadplantaequipo,
			Double razonusoactivosfijos, Double razonventascapitaloperativoempleado, Float razoncostofinanciamientoventas,
			Float rotacionactivostotales, String proveedores, Float prestamoscortoplazo, String costoventasanual,
			Float periodopagoacreedores, String activocirculante, Float razoncapitaltrabajoventas,
			String utilidadbrutaanual, Float margenbrutoutilidad, String ventasnetastotalesanuales,
			String pasivototalanual, Long pestabilidadeconomica, Long pcaractcompetencia, Long pclientes,
			Long pestructuraorganizacional, Long pfinanauditados, Long pcomposicionaccionaria) {
		super();
		this.reporte = reporte;
		this.idacreditado = idacreditado;
		this.nombreacreditado = nombreacreditado;
		this.rfcacreditado = rfcacreditado;
		this.clasificacion = clasificacion;
		this.probabilidadincumplimiento = probabilidadincumplimiento;
		this.puntajecrediticiototal = puntajecrediticiototal;
		this.puntajecrediticiocuantitativo = puntajecrediticiocuantitativo;
		this.puntajecrediticiocualitativo = puntajecrediticiocualitativo;
		this.reportadosic = reportadosic;
		this.alfa = alfa;
		this.hitsic = hitsic;
		this.fechasic = fechasic;
		this.fechaedosfinancieros = fechaedosfinancieros;
		this.mesestranscurridos = mesestranscurridos;
		this.idcarterariesgo = idcarterariesgo;
		this.lugarradica = lugarradica;
		this.acreditadodomextranjero = acreditadodomextranjero;
		this.scian = scian;
		this.ppctpagobanc12meses = ppctpagobanc12meses;
		this.ppctpagonobanc12meses = ppctpagonobanc12meses;
		this.pmaxnumatrasos7m = pmaxnumatrasos7m;
		this.ppctsaldos4m = ppctsaldos4m;
		this.prendimientosobrecapital = prendimientosobrecapital;
		this.pperiodocobrosadeudores = pperiodocobrosadeudores;
		this.prazonefectivoactivototal = prazonefectivoactivototal;
		this.prazondecoberturainteres = prazondecoberturainteres;
		this.prazondelefectivo = prazondelefectivo;
		this.prazondeusoactivosfijos = prazondeusoactivosfijos;
		this.prazondeventascapitaloperativoempleado = prazondeventascapitaloperativoempleado;
		this.prazondecostofinanciamientoventas = prazondecostofinanciamientoventas;
		this.protaciondeactivostotales = protaciondeactivostotales;
		this.pperiododepagoacreedores = pperiododepagoacreedores;
		this.prazondecapitaltrabajoventas = prazondecapitaltrabajoventas;
		this.pmargenbrutoutilidad = pmargenbrutoutilidad;
		this.pctbk12pctpromt = pctbk12pctpromt;
		this.pctnbk12pctpromt = pctnbk12pctpromt;
		this.maxnumatrasosult7m = maxnumatrasosult7m;
		this.pctsaldosindiasatraso4m = pctsaldosindiasatraso4m;
		this.utilidadnetaanual = utilidadnetaanual;
		this.capitalcontable = capitalcontable;
		this.rendimientosobrecapital = rendimientosobrecapital;
		this.cuentasdocumentoscobrar = cuentasdocumentoscobrar;
		this.ingresosanuales = ingresosanuales;
		this.periodocobrodeudoresefectivo = periodocobrodeudoresefectivo;
		this.efectivo = efectivo;
		this.activototal = activototal;
		this.razonefectivoactivototal = razonefectivoactivototal;
		this.utilidadoperacionanual = utilidadoperacionanual;
		this.gastosinteresesanuales = gastosinteresesanuales;
		this.razoncoberturainteres = razoncoberturainteres;
		this.inversionescortoplazo = inversionescortoplazo;
		this.pasivocirculante = pasivocirculante;
		this.razondelefectivo = razondelefectivo;
		this.propiedadplantaequipo = propiedadplantaequipo;
		this.razonusoactivosfijos = razonusoactivosfijos;
		this.razonventascapitaloperativoempleado = razonventascapitaloperativoempleado;
		this.razoncostofinanciamientoventas = razoncostofinanciamientoventas;
		this.rotacionactivostotales = rotacionactivostotales;
		this.proveedores = proveedores;
		this.prestamoscortoplazo = prestamoscortoplazo;
		this.costoventasanual = costoventasanual;
		this.periodopagoacreedores = periodopagoacreedores;
		this.activocirculante = activocirculante;
		this.razoncapitaltrabajoventas = razoncapitaltrabajoventas;
		this.utilidadbrutaanual = utilidadbrutaanual;
		this.margenbrutoutilidad = margenbrutoutilidad;
		this.ventasnetastotalesanuales = ventasnetastotalesanuales;
		this.pasivototalanual = pasivototalanual;
		this.pestabilidadeconomica = pestabilidadeconomica;
		this.pcaractcompetencia = pcaractcompetencia;
		this.pclientes = pclientes;
		this.pestructuraorganizacional = pestructuraorganizacional;
		this.pfinanauditados = pfinanauditados;
		this.pcomposicionaccionaria = pcomposicionaccionaria;
	}

	public Long getReporte() {
		return reporte;
	}

	public void setReporte(Long reporte) {
		this.reporte = reporte;
	}

	public String getIdacreditado() {
		return idacreditado;
	}

	public void setIdacreditado(String idacreditado) {
		this.idacreditado = idacreditado;
	}

	public String getNombreacreditado() {
		return nombreacreditado;
	}

	public void setNombreacreditado(String nombreacreditado) {
		this.nombreacreditado = nombreacreditado;
	}

	public String getRfcacreditado() {
		return rfcacreditado;
	}

	public void setRfcacreditado(String rfcacreditado) {
		this.rfcacreditado = rfcacreditado;
	}

	public String getClasificacion() {
		return clasificacion;
	}

	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}

	public String getProbabilidadincumplimiento() {
		return probabilidadincumplimiento;
	}

	public void setProbabilidadincumplimiento(String probabilidadincumplimiento) {
		this.probabilidadincumplimiento = probabilidadincumplimiento;
	}

	public Long getPuntajecrediticiototal() {
		return puntajecrediticiototal;
	}

	public void setPuntajecrediticiototal(Long puntajecrediticiototal) {
		this.puntajecrediticiototal = puntajecrediticiototal;
	}

	public Long getPuntajecrediticiocuantitativo() {
		return puntajecrediticiocuantitativo;
	}

	public void setPuntajecrediticiocuantitativo(Long puntajecrediticiocuantitativo) {
		this.puntajecrediticiocuantitativo = puntajecrediticiocuantitativo;
	}

	public Long getPuntajecrediticiocualitativo() {
		return puntajecrediticiocualitativo;
	}

	public void setPuntajecrediticiocualitativo(Long puntajecrediticiocualitativo) {
		this.puntajecrediticiocualitativo = puntajecrediticiocualitativo;
	}

	public Long getReportadosic() {
		return reportadosic;
	}

	public void setReportadosic(Long reportadosic) {
		this.reportadosic = reportadosic;
	}

	public Long getAlfa() {
		return alfa;
	}

	public void setAlfa(Long alfa) {
		this.alfa = alfa;
	}

	public Long getHitsic() {
		return hitsic;
	}

	public void setHitsic(Long hitsic) {
		this.hitsic = hitsic;
	}

	public Long getFechasic() {
		return fechasic;
	}

	public void setFechasic(Long fechasic) {
		this.fechasic = fechasic;
	}

	public Long getFechaedosfinancieros() {
		return fechaedosfinancieros;
	}

	public void setFechaedosfinancieros(Long fechaedosfinancieros) {
		this.fechaedosfinancieros = fechaedosfinancieros;
	}

	public Long getMesestranscurridos() {
		return mesestranscurridos;
	}

	public void setMesestranscurridos(Long mesestranscurridos) {
		this.mesestranscurridos = mesestranscurridos;
	}

	public Long getIdcarterariesgo() {
		return idcarterariesgo;
	}

	public void setIdcarterariesgo(Long idcarterariesgo) {
		this.idcarterariesgo = idcarterariesgo;
	}

	public Long getLugarradica() {
		return lugarradica;
	}

	public void setLugarradica(Long lugarradica) {
		this.lugarradica = lugarradica;
	}

	public Long getAcreditadodomextranjero() {
		return acreditadodomextranjero;
	}

	public void setAcreditadodomextranjero(Long acreditadodomextranjero) {
		this.acreditadodomextranjero = acreditadodomextranjero;
	}

	public Long getScian() {
		return scian;
	}

	public void setScian(Long scian) {
		this.scian = scian;
	}

	public Long getPpctpagobanc12meses() {
		return ppctpagobanc12meses;
	}

	public void setPpctpagobanc12meses(Long ppctpagobanc12meses) {
		this.ppctpagobanc12meses = ppctpagobanc12meses;
	}

	public Long getPpctpagonobanc12meses() {
		return ppctpagonobanc12meses;
	}

	public void setPpctpagonobanc12meses(Long ppctpagonobanc12meses) {
		this.ppctpagonobanc12meses = ppctpagonobanc12meses;
	}

	public Long getPmaxnumatrasos7m() {
		return pmaxnumatrasos7m;
	}

	public void setPmaxnumatrasos7m(Long pmaxnumatrasos7m) {
		this.pmaxnumatrasos7m = pmaxnumatrasos7m;
	}

	public Long getPpctsaldos4m() {
		return ppctsaldos4m;
	}

	public void setPpctsaldos4m(Long ppctsaldos4m) {
		this.ppctsaldos4m = ppctsaldos4m;
	}

	public Long getPrendimientosobrecapital() {
		return prendimientosobrecapital;
	}

	public void setPrendimientosobrecapital(Long prendimientosobrecapital) {
		this.prendimientosobrecapital = prendimientosobrecapital;
	}

	public Long getPperiodocobrosadeudores() {
		return pperiodocobrosadeudores;
	}

	public void setPperiodocobrosadeudores(Long pperiodocobrosadeudores) {
		this.pperiodocobrosadeudores = pperiodocobrosadeudores;
	}

	public Long getPrazonefectivoactivototal() {
		return prazonefectivoactivototal;
	}

	public void setPrazonefectivoactivototal(Long prazonefectivoactivototal) {
		this.prazonefectivoactivototal = prazonefectivoactivototal;
	}

	public Long getPrazondecoberturainteres() {
		return prazondecoberturainteres;
	}

	public void setPrazondecoberturainteres(Long prazondecoberturainteres) {
		this.prazondecoberturainteres = prazondecoberturainteres;
	}

	public Long getPrazondelefectivo() {
		return prazondelefectivo;
	}

	public void setPrazondelefectivo(Long prazondelefectivo) {
		this.prazondelefectivo = prazondelefectivo;
	}

	public Long getPrazondeusoactivosfijos() {
		return prazondeusoactivosfijos;
	}

	public void setPrazondeusoactivosfijos(Long prazondeusoactivosfijos) {
		this.prazondeusoactivosfijos = prazondeusoactivosfijos;
	}

	public Long getPrazondeventascapitaloperativoempleado() {
		return prazondeventascapitaloperativoempleado;
	}

	public void setPrazondeventascapitaloperativoempleado(Long prazondeventascapitaloperativoempleado) {
		this.prazondeventascapitaloperativoempleado = prazondeventascapitaloperativoempleado;
	}

	public Long getPrazondecostofinanciamientoventas() {
		return prazondecostofinanciamientoventas;
	}

	public void setPrazondecostofinanciamientoventas(Long prazondecostofinanciamientoventas) {
		this.prazondecostofinanciamientoventas = prazondecostofinanciamientoventas;
	}

	public Long getProtaciondeactivostotales() {
		return protaciondeactivostotales;
	}

	public void setProtaciondeactivostotales(Long protaciondeactivostotales) {
		this.protaciondeactivostotales = protaciondeactivostotales;
	}

	public Long getPperiododepagoacreedores() {
		return pperiododepagoacreedores;
	}

	public void setPperiododepagoacreedores(Long pperiododepagoacreedores) {
		this.pperiododepagoacreedores = pperiododepagoacreedores;
	}

	public Long getPrazondecapitaltrabajoventas() {
		return prazondecapitaltrabajoventas;
	}

	public void setPrazondecapitaltrabajoventas(Long prazondecapitaltrabajoventas) {
		this.prazondecapitaltrabajoventas = prazondecapitaltrabajoventas;
	}

	public Long getPmargenbrutoutilidad() {
		return pmargenbrutoutilidad;
	}

	public void setPmargenbrutoutilidad(Long pmargenbrutoutilidad) {
		this.pmargenbrutoutilidad = pmargenbrutoutilidad;
	}

	public Float getPctbk12pctpromt() {
		return pctbk12pctpromt;
	}

	public void setPctbk12pctpromt(Float pctbk12pctpromt) {
		this.pctbk12pctpromt = pctbk12pctpromt;
	}

	public Float getPctnbk12pctpromt() {
		return pctnbk12pctpromt;
	}

	public void setPctnbk12pctpromt(Float pctnbk12pctpromt) {
		this.pctnbk12pctpromt = pctnbk12pctpromt;
	}

	public Long getMaxnumatrasosult7m() {
		return maxnumatrasosult7m;
	}

	public void setMaxnumatrasosult7m(Long maxnumatrasosult7m) {
		this.maxnumatrasosult7m = maxnumatrasosult7m;
	}

	public Float getPctsaldosindiasatraso4m() {
		return pctsaldosindiasatraso4m;
	}

	public void setPctsaldosindiasatraso4m(Float pctsaldosindiasatraso4m) {
		this.pctsaldosindiasatraso4m = pctsaldosindiasatraso4m;
	}

	public String getUtilidadnetaanual() {
		return utilidadnetaanual;
	}

	public void setUtilidadnetaanual(String utilidadnetaanual) {
		this.utilidadnetaanual = utilidadnetaanual;
	}

	public String getCapitalcontable() {
		return capitalcontable;
	}

	public void setCapitalcontable(String capitalcontable) {
		this.capitalcontable = capitalcontable;
	}

	public Float getRendimientosobrecapital() {
		return rendimientosobrecapital;
	}

	public void setRendimientosobrecapital(Float rendimientosobrecapital) {
		this.rendimientosobrecapital = rendimientosobrecapital;
	}

	public String getCuentasdocumentoscobrar() {
		return cuentasdocumentoscobrar;
	}

	public void setCuentasdocumentoscobrar(String cuentasdocumentoscobrar) {
		this.cuentasdocumentoscobrar = cuentasdocumentoscobrar;
	}

	public String getIngresosanuales() {
		return ingresosanuales;
	}

	public void setIngresosanuales(String ingresosanuales) {
		this.ingresosanuales = ingresosanuales;
	}

	public Float getPeriodocobrodeudoresefectivo() {
		return periodocobrodeudoresefectivo;
	}

	public void setPeriodocobrodeudoresefectivo(Float periodocobrodeudoresefectivo) {
		this.periodocobrodeudoresefectivo = periodocobrodeudoresefectivo;
	}

	public String getEfectivo() {
		return efectivo;
	}

	public void setEfectivo(String efectivo) {
		this.efectivo = efectivo;
	}

	public String getActivototal() {
		return activototal;
	}

	public void setActivototal(String activototal) {
		this.activototal = activototal;
	}

	public Float getRazonefectivoactivototal() {
		return razonefectivoactivototal;
	}

	public void setRazonefectivoactivototal(Float razonefectivoactivototal) {
		this.razonefectivoactivototal = razonefectivoactivototal;
	}

	public String getUtilidadoperacionanual() {
		return utilidadoperacionanual;
	}

	public void setUtilidadoperacionanual(String utilidadoperacionanual) {
		this.utilidadoperacionanual = utilidadoperacionanual;
	}

	public Float getGastosinteresesanuales() {
		return gastosinteresesanuales;
	}

	public void setGastosinteresesanuales(Float gastosinteresesanuales) {
		this.gastosinteresesanuales = gastosinteresesanuales;
	}

	public Float getRazoncoberturainteres() {
		return razoncoberturainteres;
	}

	public void setRazoncoberturainteres(Float razoncoberturainteres) {
		this.razoncoberturainteres = razoncoberturainteres;
	}

	public String getInversionescortoplazo() {
		return inversionescortoplazo;
	}

	public void setInversionescortoplazo(String inversionescortoplazo) {
		this.inversionescortoplazo = inversionescortoplazo;
	}

	public String getPasivocirculante() {
		return pasivocirculante;
	}

	public void setPasivocirculante(String pasivocirculante) {
		this.pasivocirculante = pasivocirculante;
	}

	public Float getRazondelefectivo() {
		return razondelefectivo;
	}

	public void setRazondelefectivo(Float razondelefectivo) {
		this.razondelefectivo = razondelefectivo;
	}

	public String getPropiedadplantaequipo() {
		return propiedadplantaequipo;
	}

	public void setPropiedadplantaequipo(String propiedadplantaequipo) {
		this.propiedadplantaequipo = propiedadplantaequipo;
	}

	public Double getRazonusoactivosfijos() {
		return razonusoactivosfijos;
	}

	public void setRazonusoactivosfijos(Double razonusoactivosfijos) {
		this.razonusoactivosfijos = razonusoactivosfijos;
	}

	public Double getRazonventascapitaloperativoempleado() {
		return razonventascapitaloperativoempleado;
	}

	public void setRazonventascapitaloperativoempleado(Double razonventascapitaloperativoempleado) {
		this.razonventascapitaloperativoempleado = razonventascapitaloperativoempleado;
	}

	public Float getRazoncostofinanciamientoventas() {
		return razoncostofinanciamientoventas;
	}

	public void setRazoncostofinanciamientoventas(Float razoncostofinanciamientoventas) {
		this.razoncostofinanciamientoventas = razoncostofinanciamientoventas;
	}

	public Float getRotacionactivostotales() {
		return rotacionactivostotales;
	}

	public void setRotacionactivostotales(Float rotacionactivostotales) {
		this.rotacionactivostotales = rotacionactivostotales;
	}

	public String getProveedores() {
		return proveedores;
	}

	public void setProveedores(String proveedores) {
		this.proveedores = proveedores;
	}

	public Float getPrestamoscortoplazo() {
		return prestamoscortoplazo;
	}

	public void setPrestamoscortoplazo(Float prestamoscortoplazo) {
		this.prestamoscortoplazo = prestamoscortoplazo;
	}

	public String getCostoventasanual() {
		return costoventasanual;
	}

	public void setCostoventasanual(String costoventasanual) {
		this.costoventasanual = costoventasanual;
	}

	public Float getPeriodopagoacreedores() {
		return periodopagoacreedores;
	}

	public void setPeriodopagoacreedores(Float periodopagoacreedores) {
		this.periodopagoacreedores = periodopagoacreedores;
	}

	public String getActivocirculante() {
		return activocirculante;
	}

	public void setActivocirculante(String activocirculante) {
		this.activocirculante = activocirculante;
	}

	public Float getRazoncapitaltrabajoventas() {
		return razoncapitaltrabajoventas;
	}

	public void setRazoncapitaltrabajoventas(Float razoncapitaltrabajoventas) {
		this.razoncapitaltrabajoventas = razoncapitaltrabajoventas;
	}

	public String getUtilidadbrutaanual() {
		return utilidadbrutaanual;
	}

	public void setUtilidadbrutaanual(String utilidadbrutaanual) {
		this.utilidadbrutaanual = utilidadbrutaanual;
	}

	public Float getMargenbrutoutilidad() {
		return margenbrutoutilidad;
	}

	public void setMargenbrutoutilidad(Float margenbrutoutilidad) {
		this.margenbrutoutilidad = margenbrutoutilidad;
	}

	public String getVentasnetastotalesanuales() {
		return ventasnetastotalesanuales;
	}

	public void setVentasnetastotalesanuales(String ventasnetastotalesanuales) {
		this.ventasnetastotalesanuales = ventasnetastotalesanuales;
	}

	public String getPasivototalanual() {
		return pasivototalanual;
	}

	public void setPasivototalanual(String pasivototalanual) {
		this.pasivototalanual = pasivototalanual;
	}

	public Long getPestabilidadeconomica() {
		return pestabilidadeconomica;
	}

	public void setPestabilidadeconomica(Long pestabilidadeconomica) {
		this.pestabilidadeconomica = pestabilidadeconomica;
	}

	public Long getPcaractcompetencia() {
		return pcaractcompetencia;
	}

	public void setPcaractcompetencia(Long pcaractcompetencia) {
		this.pcaractcompetencia = pcaractcompetencia;
	}

	public Long getPclientes() {
		return pclientes;
	}

	public void setPclientes(Long pclientes) {
		this.pclientes = pclientes;
	}

	public Long getPestructuraorganizacional() {
		return pestructuraorganizacional;
	}

	public void setPestructuraorganizacional(Long pestructuraorganizacional) {
		this.pestructuraorganizacional = pestructuraorganizacional;
	}

	public Long getPfinanauditados() {
		return pfinanauditados;
	}

	public void setPfinanauditados(Long pfinanauditados) {
		this.pfinanauditados = pfinanauditados;
	}

	public Long getPcomposicionaccionaria() {
		return pcomposicionaccionaria;
	}

	public void setPcomposicionaccionaria(Long pcomposicionaccionaria) {
		this.pcomposicionaccionaria = pcomposicionaccionaria;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
