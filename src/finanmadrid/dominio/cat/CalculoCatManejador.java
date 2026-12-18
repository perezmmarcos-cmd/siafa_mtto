package finanmadrid.dominio.cat;

import hildebrando.framework.util.FechaUtil;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.httpclient.util.DateUtil;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.formula.functions.Irr;

import finanmadrid.actions.consulta.MuestraCalculoCatAction;
import finanmadrid.beans.amortizador.CatBean;
import finanmadrid.beans.consulta.ConsultaTasaActualBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cat.ConsultaUltimoCATSqlFilter;
import finanmadrid.persistencia.filters.cat.ConsultaUniversoCATPublicadoSqlFilter;
import finanmadrid.persistencia.filters.consultas.ConsultaPromedioTasaPonderadaSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCalculoCat;
import finanmadrid.persistencia.pojo.FmatfTControlCatPonderado;
import finanmadrid.persistencia.pojo.FmatfTTasaPromedio;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author mchavez
 *
 */
@SuppressWarnings("unchecked")
public class CalculoCatManejador extends SiafaManejador implements CalculoCatService {
	private static final Log log = LogFactory.getLog(MuestraCalculoCatAction.class);

	private FilterService filterService;
	
	 /*
	  * (non-Javadoc)
	  * @see finanmadrid.dominio.consultas.CalculoCatService#calcularCat(double, double, double, int)
	  */
	@Override
	public CatBean calcularCat(final double iva, final double monto, final double t, final int plazo) throws FinanMadridException {
		try {
			CatBean cat = new CatBean();
			double mensualidad = 0;
			double tasa = t/100;
			//mensualidad = Parser.round((monto) / ((1 - Math.pow((1+(tasa * (1+ (iva))/12)), - plazo)) / (tasa * (1+(iva))/12)));
			mensualidad = Parser.round((monto) / ((1 - Math.pow((1+(tasa * 1/12)), - plazo)) / (tasa * 1/12)));
			//System.out.println("Valor Mensualidad: "+mensualidad);
			mensualidad = Math.round(mensualidad * Math.pow(10, 2))/Math.pow(10, 2);
			
			cat = llenarBean(monto, tasa, plazo, mensualidad);
			
			List<Double> lstMensualidades = new ArrayList<Double>();
			double montoN = -1 * monto;
			lstMensualidades.add(0, montoN);
			for(int i = 1; i <= plazo; i++){
				lstMensualidades.add(i, mensualidad);
			}
			
			Double[] arrayIrr = lstMensualidades.toArray((new Double[lstMensualidades.size()]));
			double[] d = ArrayUtils.toPrimitive(arrayIrr);
			double tir = 0.0;
			double catn = 0.0;
			tir = Irr.irr(d, -0.1d);
			catn = Math.pow(1+tir,12)-1;
			//catn = Math.pow((1+(catn/plazo)),plazo)-1;
			catn = Parser.round((double)((int)(catn * 10000))/ 100);
			catn = Math.round(catn*Math.pow(10,1))/Math.pow(10,1);
			cat.setCat(catn);
			
			return cat;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al calcular CAT"); 
		}
	}

	private CatBean llenarBean(double monto, double tasa, int plazo, double mensualidad) {
		CatBean cat = new CatBean();
		cat.setMonto(monto);
		cat.setTasa(tasa);
		cat.setPlazo(plazo);
		cat.setMensualidad(mensualidad);
		return cat;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.CalculoCatService#consultaTasas()
	 */
	@Override
	public List<FmatfTTasaPromedio> consultaTasas() throws FinanMadridException {
		log.debug("Consultando tasas... ");
		try {
			ConsultaPromedioTasaPonderadaSqlFilter sqlfilter = new ConsultaPromedioTasaPonderadaSqlFilter();
			List<FmatfTTasaPromedio> list = (List<FmatfTTasaPromedio>) filterService.findBySqlFilter(sqlfilter);
			return list;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar tasas");
		}
		
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.CalculoCatService#consultaPromedioTasaActualConsumoComercial(finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja)
	 */
	@Override
	public Double consultaPromedioTasaActualConsumoComercial(ArchivosExcelHoja conceptoCat) throws FinanMadridException {
		log.debug("Calculando tasa promedio actual...");
		try {
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			
			Double tasaActual = 0.0;
			ConsultaUniversoCATPublicadoSqlFilter sqlFilter = new ConsultaUniversoCATPublicadoSqlFilter(vwFechaPeriodoConta.getIdPeriodo()-1,conceptoCat,false);
			List<ConsultaTasaActualBean> list = (List<ConsultaTasaActualBean>) filterService.findBySqlFilter(sqlFilter);
			for (ConsultaTasaActualBean consultaTasaActualBean : list) {
				tasaActual  = tasaActual + (Double)consultaTasaActualBean.getTasaActual();
			}
			BigDecimal tasa = new BigDecimal(tasaActual/list.size());
			tasa =  tasa.setScale(2, RoundingMode.HALF_UP);
		
			return tasa.doubleValue();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al calcular tasa promedio actual");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.CalculoCatService#consultaUniversoCATs()
	 */
	@Override
	public List<ConsultaTasaActualBean> consultaUniversoCATs(ArchivosExcelHoja conceptoCat) throws FinanMadridException {
		log.debug("Consultando universo CATs ");
		try {
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			ConsultaUniversoCATPublicadoSqlFilter sqlFilter = new ConsultaUniversoCATPublicadoSqlFilter(vwFechaPeriodoConta.getIdPeriodo()-1,conceptoCat,false);
			List<ConsultaTasaActualBean> list = (List<ConsultaTasaActualBean>) filterService.findBySqlFilter(sqlFilter);
			return list;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar universo CATs");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.CalculoCatService#consultaPromedioCat()
	 */
	@Override
	public Double consultaPromedioCat() throws FinanMadridException {
		log.debug("Calculando tasa promedio actual...");
		try {
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			ConsultaUniversoCATPublicadoSqlFilter sqlFilter = new ConsultaUniversoCATPublicadoSqlFilter(vwFechaPeriodoConta.getIdPeriodo());
			sqlFilter.setUniqueOperation(UniqueOperation.average("c.cat"));
			BigDecimal tasaActual = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlFilter); 
			tasaActual =  tasaActual.setScale(2, RoundingMode.HALF_UP);
			return tasaActual.doubleValue();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al calcular tasa promedio actual");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.CalculoCatService#consultaPromedioCatConsumoComercial(finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja)
	 */
	@Override
	public Double consultaPromedioCatConsumoComercial(ArchivosExcelHoja conceptoCat) throws FinanMadridException {
		log.debug("consultaPromedioCatConsumoComercial...");
		try {
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			Double CatActual = 0.0;

			ConsultaUniversoCATPublicadoSqlFilter sqlFilter = new ConsultaUniversoCATPublicadoSqlFilter(vwFechaPeriodoConta.getIdPeriodo()-1,conceptoCat,false);
			List<ConsultaTasaActualBean> list = (List<ConsultaTasaActualBean>) filterService.findBySqlFilter(sqlFilter);
			for (ConsultaTasaActualBean consultaTasaActualBean : list) {
				CatActual = CatActual + (Double)consultaTasaActualBean.getCat();
			}
			BigDecimal cat = new BigDecimal(CatActual/list.size());
			cat =  cat.setScale(2, RoundingMode.HALF_UP);

			return cat.doubleValue();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultaPromedioCatConsumoComercial");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.CalculoCatService#consultaPromedioCatOperadoForma(finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja)
	 */
	@Override
	public List<ConsultaTasaActualBean> consultaPromedioCatOperadoForma(ArchivosExcelHoja conceptoCat) throws FinanMadridException {
		log.debug("Calculando tasa promedio actual...");
		try {
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			ConsultaUniversoCATPublicadoSqlFilter sqlFilter = new ConsultaUniversoCATPublicadoSqlFilter(vwFechaPeriodoConta.getIdPeriodo()-1,conceptoCat,true);
			List<ConsultaTasaActualBean> list = (List<ConsultaTasaActualBean>) filterService.findBySqlFilter(sqlFilter);
			return list;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al calcular consultaPromedioCatOperadoForma ");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.CalculoCatService#consultaPromedioCatOperado(finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja)
	 */
	@Override
	public List<ConsultaTasaActualBean> consultaPromedioCatOperado(ArchivosExcelHoja conceptoCat) throws FinanMadridException {
		log.debug("Calculando tasa promedio actual...");
		try {
			
			List<ConsultaTasaActualBean> listaBean = new ArrayList<ConsultaTasaActualBean>(); 
			List<FmatfTControlCatPonderado> fmatfTControlCatPonderadoList = (List<FmatfTControlCatPonderado>) findByProperties(FmatfTControlCatPonderado.class, "idControlCatPonderado > ? order by idControlCatPonderado desc ", 0L);

			if(conceptoCat!=null){
				switch (conceptoCat) {
				case TASA_PONDERADA_CONSUMO_OPERADA:
					for (FmatfTControlCatPonderado element : fmatfTControlCatPonderadoList) {
						ConsultaTasaActualBean bean = new ConsultaTasaActualBean();
						bean.setNoContrato(null);
						bean.setIva(element.getCatPromedioConsumo());
						bean.setTasaActual(element.getTasaPromedioConsumo());
						bean.setImporteFinanciado(new Double(element.getNumeroContratosConsumo()));
						bean.setCat(element.getCatPonderadoConsumo());
						listaBean.add(bean);
						break;
					}
					return listaBean;
				case TASA_PONDERADA_COMERCIAL_OPERADA:
					for (FmatfTControlCatPonderado element : fmatfTControlCatPonderadoList) {
						ConsultaTasaActualBean bean = new ConsultaTasaActualBean();
						bean.setNoContrato(null);
						bean.setIva(element.getCatPromedioComercial());
						bean.setTasaActual(element.getTasaPromedioComercial());
						bean.setImporteFinanciado(new Double(element.getNumeroContratosComercial()));
						bean.setCat(element.getCatPonderadoComercial());
						listaBean.add(bean);
						break;
					}
					return listaBean;
				default:
					break;
				}
			}
			

			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al calcular consultaPromedioCatOperado ");
		}
		return null;
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.CalculoCatService#guardarPromedioCat(java.lang.Double, java.lang.Double)
	 */
	@Override
	public void guardarPromedioCat(Double catPromedio, Double tasaPromedio) throws FinanMadridException, ValidationException {
		log.debug("Guardando tasa promedio actual...");
		try {
			
			if (catPromedio == null || tasaPromedio == null) {
				throw new ValidationException("error.validacion","Se debe calcular el CAT y Tasa promedio");
			}
			
			Date fecha = FechaUtil.addParamDate(new Date(), -1, Calendar.MONTH);			
			CatPeriodosContables periodo = (CatPeriodosContables) findUniqueByProperty("periodo", DateUtil.formatDate(fecha, "yyyyMM"), CatPeriodosContables.class);
			
			FmatfTTasaPromedio calculoMensual = (FmatfTTasaPromedio) findUniqueByProperty("catPeriodosContables", periodo, FmatfTTasaPromedio.class);
			if (calculoMensual == null) {
				calculoMensual = new FmatfTTasaPromedio();	
			}
			calculoMensual.setTasa(tasaPromedio);
			calculoMensual.setCatPromedio(catPromedio);
			if(periodo!=null){
				calculoMensual.setCatPeriodosContables(periodo);
				calculoMensual.setMes(periodo.getPeriodo().substring(5));
				calculoMensual.setAnio(NumberUtils.createLong(periodo.getPeriodo().substring(0, 4)));
				guardar(calculoMensual);
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar tasa promedio actual");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.CalculoCatService#guardarPromedioCatConsumoComercial(java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Long, java.lang.Long, java.lang.Double, java.lang.Double)
	 */
	@Override
	public void guardarPromedioCatConsumoComercial(
			Double catPromedioConsumo, Double tasaPromedioConsumo, 
					Double catPromedioComercial, Double tasaPromedioComercial,
				
					Long numeroContratosConsumo,Long numeroContratosComercial,
				Double catPonderadoConsumo, Double catPonderadoComercial) throws FinanMadridException, ValidationException {
		log.debug("Guardando guardarPromedioCatConsumoComercial...");
		try {
			CatPeriodosContables catPeriodosContables= (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);

			if (catPromedioConsumo == null || tasaPromedioConsumo == null || catPromedioComercial == null || tasaPromedioComercial == null ||
					numeroContratosConsumo == null || numeroContratosComercial == null || catPonderadoConsumo == null || catPonderadoComercial == null ) {
				throw new ValidationException("error.validacion","Se debe calcular el CAT y Tasa promedio Consumo Comercial");
			}
			
			Long ultimoNivel = getMaxID(FmatfTControlCatPonderado.class, "idControlCatPonderado");
			
			FmatfTControlCatPonderado fmatfTControlCatPonderado = new FmatfTControlCatPonderado();
			
			fmatfTControlCatPonderado.setIdControlCatPonderado(ultimoNivel==null?1:ultimoNivel);
			fmatfTControlCatPonderado.setCatPonderadoComercial(catPonderadoComercial);
			fmatfTControlCatPonderado.setCatPonderadoConsumo(catPonderadoConsumo);
			fmatfTControlCatPonderado.setNumeroContratosComercial(numeroContratosComercial);
			fmatfTControlCatPonderado.setNumeroContratosConsumo(numeroContratosConsumo);
			fmatfTControlCatPonderado.setTasaPromedioComercial(tasaPromedioComercial);
			fmatfTControlCatPonderado.setTasaPromedioConsumo(tasaPromedioConsumo);
			fmatfTControlCatPonderado.setCatPromedioConsumo(catPromedioConsumo);
			fmatfTControlCatPonderado.setCatPromedioComercial(catPromedioComercial);
			fmatfTControlCatPonderado.setFecha(new Date());
			fmatfTControlCatPonderado.setPeriodo(catPeriodosContables.getPeriodo());
			guardar(fmatfTControlCatPonderado);
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar guardarPromedioCatConsumoComercial");
		}
	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.CalculoCatService#consultarCatActual(java.lang.Long, java.lang.Long)
	 */
	@Override
	public double consultarUltimoCAT(Long idOper, Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando CAT mas reciente del periodo...");
		try {
			Double cat = 0.0;
			SqlFilter filter = new ConsultaUltimoCATSqlFilter(idOper, idPeriodo);
			filter.setUniqueOperation(UniqueOperation.single());
			BigDecimal catBase = (BigDecimal)filterService.getUniqueResultBySqlFilter(filter);
			if (catBase != null) {
				cat = catBase.doubleValue();
			}
			return cat;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar CAT mas reciente del periodo.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.CalculoCatService#consultarUltimaActualizacion()
	 */
	@Override
	public Date consultarUltimaActualizacion() throws FinanMadridException {
		log.debug("Consultando CAT mas reciente del periodo...");
		try {
			Date ultimaActualizacionCAT = (Date) findUniqueByProperties(FmatfTCalculoCat.class, UniqueOperation.max("fecha"), "");
			return ultimaActualizacionCAT;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar CAT mas reciente del periodo.");
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


}
