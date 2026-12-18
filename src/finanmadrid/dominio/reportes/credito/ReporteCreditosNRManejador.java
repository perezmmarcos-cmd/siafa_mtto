package finanmadrid.dominio.reportes.credito;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.cat.CATGenerico;
import finanmadrid.dominio.cat.Cat2015Service;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.regulatorios.banxico.ReporteBajasNRSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.banxico.ReporteBajasQuebNRSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.banxico.ReporteBajasVentaCarteraNRSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.banxico.ReporteClientesNRSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.banxico.ReporteReservasNRSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.banxico.ReporteSeguimientoCovidSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.banxico.ReporteCreditosNRActSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.banxico.ReporteCreditosNRSqlFilter;
import finanmadrid.persistencia.filters.regulatorios.banxico.ReporteSeguimientoSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteReestructurasNRSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.SqlSegurosDetalle;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEstReservPrev;
import finanmadrid.persistencia.pojo.reportesCIBanco.BajasBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ClientesBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReestructuraBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteCNR;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReservasBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.SeguimientoBIBM;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ReporteCreditosNRManejador extends SiafaManejador implements ReporteCreditosNRService  {
	private static Log log = LogFactory.getLog(ReporteCreditosNRManejador.class);
	
	private FilterService filterService;
	private SegurosService segurosManejador;
	private Cat2015Service catManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCreditosNRService#generaReporteSeguimiento(java.lang.String, int, java.lang.String)
	 */
	@Override
	public List<SeguimientoBIBM> generaReporteSeguimiento(String bimestre, int propietario, String fechaAct) throws FinanMadridException {
		log.debug("Consultando reporte seguimiento NR...");
		try {
			List <SeguimientoBIBM> lista = new ArrayList<SeguimientoBIBM>();
			List <SeguimientoBIBM> listaSinCovid = new ArrayList<SeguimientoBIBM>();
			List <SeguimientoBIBM> listaConCovid = new ArrayList<SeguimientoBIBM>();
			List <SeguimientoBIBM> listaFinal = new ArrayList<SeguimientoBIBM>();
			CatPeriodosContables cpc = (CatPeriodosContables) findUniqueByProperty("periodo", bimestre , CatPeriodosContables.class);
			if(cpc != null) {
				
				ReporteSeguimientoSqlFilter filter = new ReporteSeguimientoSqlFilter(cpc.getIdPeriodo(), propietario, fechaAct);
				listaSinCovid = (List<SeguimientoBIBM>) filterService.findBySqlFilter(filter);
				ReporteSeguimientoCovidSqlFilter filterCovid = new ReporteSeguimientoCovidSqlFilter(cpc.getIdPeriodo(), propietario, fechaAct);
				listaConCovid = (List<SeguimientoBIBM>) filterService.findBySqlFilter(filterCovid);
				
				for (SeguimientoBIBM seguimientoBIBM : listaSinCovid) {
					lista.add(seguimientoBIBM);
				}
				
				for (SeguimientoBIBM seguimientoBIBM : listaConCovid) {
					lista.add(seguimientoBIBM);
				}
				//Tratamiento especial contrato OTIS - BORRAR DUPLICADO
				for (SeguimientoBIBM seguimientoBIBM : lista) {
					if(seguimientoBIBM.getFolioCredito().equals("0002001039046")) {
						lista.remove(seguimientoBIBM);
						break;
					}
				}
				
				//EXIGIBLE A CERO
//				for (SeguimientoBIBM seguimientoBIBM : lista) {
//					if(seguimientoBIBM.getFolioCredito().equals("0002001039046")) {
//						seguimientoBIBM.setMontoExigibleCapital("0.00");
//						seguimientoBIBM.setMontoExigibleInteres("0.00");
//						seguimientoBIBM.setMontoExigibleIva("0.00");
//						listaFinal.add(seguimientoBIBM);
//					}else {
//						listaFinal.add(seguimientoBIBM);
//					}
//				}

			}
			return lista;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","al consultar reporte seguimiento NR ");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCreditosNRService#generaReporteSeguimiento(java.lang.String, int, java.lang.String)
	 */
	@Override
	public List<ReporteCNR> generaReporteSeguimientoCnr(String bimestre, int propietario, String fechaAct) throws FinanMadridException {
		//TODO Logica con nuevo Pojo y nueva consulta
		log.debug("Consultando reporte seguimiento NR...");
		try {
			List <ReporteCNR> lista = new ArrayList<ReporteCNR>();
			CatPeriodosContables cpc = (CatPeriodosContables) findUniqueByProperty("periodo", bimestre , CatPeriodosContables.class);
			if(cpc != null) {
				ReporteCreditosNRActSqlFilter filterNR = new ReporteCreditosNRActSqlFilter(cpc.getIdPeriodo(), propietario, fechaAct); 
				lista = (List<ReporteCNR>) filterService.findBySqlFilter(filterNR);
				for (ReporteCNR registro: lista) {
					String numeroContrato = registro.getFolioCredito();
					Long idOper = Long.parseLong(numeroContrato.substring(numeroContrato.length()-5, numeroContrato.length()));
					
					SqlSegurosDetalle segurosDetalle = segurosManejador.obtenerdetalleSeguros(idOper);
					Date vigenciaAuto = CATGenerico.obtenerVigenciaSeguro(registro.getPlazoTotal(), segurosDetalle.getInicioPolizas(), segurosDetalle.getTipoPolizaAuto());
					Date vigenciaVida = CATGenerico.obtenerVigenciaSeguro(registro.getPlazoTotal(), segurosDetalle.getInicioPolizas(), segurosDetalle.getTipoPolizaVida());
					
					BigDecimal seguroAuto =  CATGenerico.calcularMontoAnualSeguro(segurosDetalle.getMontoAuto(), segurosDetalle.getInicioPolizas(), vigenciaAuto);
					BigDecimal seguroVida =  CATGenerico.calcularMontoAnualSeguro(segurosDetalle.getMontoVida(), segurosDetalle.getInicioPolizas(), vigenciaVida);

					registro.setPrimaSeguroDanios(seguroAuto.doubleValue());
					registro.setPrimaSeguroObligatorio(seguroVida.doubleValue());
					
					if (registro.getCat() == null) {
//						double cat = catManejador.mkCatOp(idOper);
						double cat = catManejador.mkCatOpGenerico(idOper);
						cat = cat * 100;
						if (cat >= 55) {
							cat = 54.9;
						}
						registro.setCat(cat);
					}
				}
			}
			return lista;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","al consultar reporte seguimiento NR ");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCreditosNRService#generaReporteReestructuras(java.lang.String, int, java.lang.String, java.lang.String)
	 */
	@Override
	public List<ReestructuraBIBM> generaReporteReestructuras(String bimestre,int propietario, String fechaAnt, String fechaAct) throws FinanMadridException {
		log.debug("Consultando reporte reestructuras NR...");
		try {
			List<ReestructuraBIBM> lista = new ArrayList<ReestructuraBIBM>();
			CatPeriodosContables cpc = (CatPeriodosContables) findUniqueByProperty("periodo", bimestre , CatPeriodosContables.class);
			if (cpc != null) {
				ReporteReestructurasNRSqlFilter filterNR = new ReporteReestructurasNRSqlFilter(cpc.getIdPeriodo(), propietario, fechaAnt, fechaAct);
				lista = (List<ReestructuraBIBM>) filterService.findBySqlFilter(filterNR);

			}
			return lista; 
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","al consultar reporte reestructuras NR ");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCreditosNRService#generaReporteBajas(java.lang.String, int, java.lang.Long, java.lang.String)
	 */
	@Override
	public List<BajasBIBM> generaReporteBajas(String bimestre,int propietario, Long tipoCartera, String fechaAct) throws FinanMadridException {
		log.debug("Consultando reporte bajas NR...");
		try {
			List<BajasBIBM> listaFinal = new ArrayList<BajasBIBM>();
			List<BajasBIBM> listaLiq   = new ArrayList<BajasBIBM>();
			List<BajasBIBM> listaQueb1 = new ArrayList<BajasBIBM>();
			List<BajasBIBM> listaQueb2 = new ArrayList<BajasBIBM>();
			List<BajasBIBM> listaVenta = new ArrayList<BajasBIBM>();
			List<BajasBIBM> listaAnul  = new ArrayList<BajasBIBM>(); 
			
			CatPeriodosContables cpc = (CatPeriodosContables) findUniqueByProperty("periodo", bimestre, CatPeriodosContables.class);
			if (cpc != null) {
				Integer i = 0;
				Integer h = 0;
				i = Integer.valueOf(cpc.getPeriodo());
				h = Integer.valueOf(cpc.getPeriodo());
				i = i - 1;
				
				Long j = 0L;
				j = cpc.getIdPeriodo() - 1L;
				
				ReporteBajasNRSqlFilter filterNR = new ReporteBajasNRSqlFilter(h.toString(), i.toString(), propietario);
				listaLiq = (List<BajasBIBM>) filterService.findBySqlFilter(filterNR);
				
				ReporteBajasQuebNRSqlFilter filterQueb1NR = new ReporteBajasQuebNRSqlFilter(cpc.getIdPeriodo().toString(), propietario);
				listaQueb1 = (List<BajasBIBM>) filterService.findBySqlFilter(filterQueb1NR);
				
				ReporteBajasQuebNRSqlFilter filterQueb2NR = new ReporteBajasQuebNRSqlFilter(j.toString(), propietario);
				listaQueb2 = (List<BajasBIBM>) filterService.findBySqlFilter(filterQueb2NR);
				
				ReporteBajasVentaCarteraNRSqlFilter filterVentaNR = new ReporteBajasVentaCarteraNRSqlFilter(cpc.getIdPeriodo().toString());
				listaVenta = (List<BajasBIBM>) filterService.findBySqlFilter(filterVentaNR);
				
				ReporteBajasNRSqlFilter filterAnulNR = new ReporteBajasNRSqlFilter(cpc.getPeriodo(), i.toString(), propietario);
				listaAnul = (List<BajasBIBM>) filterService.findBySqlFilter(filterAnulNR);
				
			}
			
			for (BajasBIBM bajasBIBM : listaLiq) {
				listaFinal.add(bajasBIBM);
			}
			
			for (BajasBIBM bajasBIBM : listaQueb1) {
				listaFinal.add(bajasBIBM);
			}
			
			for (BajasBIBM bajasBIBM : listaQueb2) {
				listaFinal.add(bajasBIBM);
			}
			
			for (BajasBIBM bajasBIBM : listaVenta) {
				listaFinal.add(bajasBIBM);
			}
			
			return listaFinal;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","al consultar reporte bajas NR ");
		}
 
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCreditosNRService#generaReporteClientes(java.lang.String, int, java.lang.Long, java.lang.String)
	 */
	@Override
	public List<ClientesBIBM> generaReporteClientes(String bimestre,int propietario, String fechaAnt, String fechaAct) throws FinanMadridException {
		log.debug("Consultando reporte clientes CNR...");
		try {
			List<ClientesBIBM> lista = new ArrayList<ClientesBIBM>();
			CatPeriodosContables cpc = (CatPeriodosContables) findUniqueByProperty("periodo", bimestre, CatPeriodosContables.class);
			if (cpc != null) {
				ReporteClientesNRSqlFilter filterNR = new ReporteClientesNRSqlFilter(cpc.getIdPeriodo(), propietario, fechaAnt, fechaAct);
				lista = (List<ClientesBIBM>) filterService.findBySqlFilter(filterNR);
			}
			return lista;			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," al consultar reporte clintes CNR. ");
		}
 
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCreditosNRService#generaReporteClientes(java.lang.String, int, java.lang.Long, java.lang.String)
	 */
	@Override
	public List<ReservasBIBM> generaReporteReservas(String bimestre,int propietario) throws FinanMadridException {
		log.debug("Consultando reporte clientes CNR...");
		try {
			List<ReservasBIBM> lista = new ArrayList<ReservasBIBM>();
			CatPeriodosContables cpc = (CatPeriodosContables) findUniqueByProperty("periodo", bimestre, CatPeriodosContables.class);
			if (cpc != null) {
				ReporteReservasNRSqlFilter filterNR = new ReporteReservasNRSqlFilter(cpc.getIdPeriodo(), propietario);
				lista = (List<ReservasBIBM>) filterService.findBySqlFilter(filterNR);
			}
			return lista;			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," al consultar reporte reservas CNR. ");
		}
 
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteCreditosNRService#validarInfoPeridosAnteriores(java.lang.String, int, java.lang.Long)
	 */
	@Override
	public void validarInfoPeridosAnteriores(String bimestre, int propietario, Long tipoCartera) throws FinanMadridException, ValidationException {
		log.debug("Validando que la base de informacion exista en periodos anteriores...");
		try {
			CatPeriodosContables cpc = (CatPeriodosContables) findUniqueByProperty("periodo", bimestre, CatPeriodosContables.class);
			Long pro = Long.parseLong(propietario + "");
//			Long period = Long.parseLong(cpc.getIdPeriodo() + "");

			if (cpc != null) {
				List<FmatfTEstReservPrev> est1 = (List<FmatfTEstReservPrev>) findByProperties(FmatfTEstReservPrev.class, "idPropietario=? and idPeriodo=? and idTipoCartera=?", pro, (cpc.getIdPeriodo() - 1),tipoCartera);
				List<FmatfTEstReservPrev> est2 = (List<FmatfTEstReservPrev>) findByProperties(FmatfTEstReservPrev.class, "idPropietario=? and idPeriodo=? and idTipoCartera=?", pro, (cpc.getIdPeriodo() - 2),tipoCartera);

				if (est1.isEmpty() || est2.isEmpty()) {
					throw new ValidationException("error.validacion", false, "Es necesario cargar las EPRC de los meses que se quieren reportar");
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","al validar que la base de informacion exista en periodos anteriores.");
		}
		
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setCatManejador(Cat2015Service catManejador) {
		this.catManejador = catManejador;
	}

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}
}
