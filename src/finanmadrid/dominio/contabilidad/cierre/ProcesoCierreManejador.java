package finanmadrid.dominio.contabilidad.cierre;

import hildebrando.framework.util.Fechas;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.cat.BatchCalculoCatService;
import finanmadrid.dominio.comisiones.ComisionAperturaService;
import finanmadrid.dominio.comisiones.ComisionCedidaService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.operaciones.estadisticas.SaldosCierreService;
import finanmadrid.dominio.procesos.cierre.ProcesoCierreDiaSeisService;
import finanmadrid.dominio.procesos.cierre.ProvisionInteresesService;
import finanmadrid.dominio.procesos.cierre.TraspasosACarteraVencidaService;
import finanmadrid.dominio.procesos.cierre.TraspasosACarteraVigenteService;
import finanmadrid.dominio.regulatorios.eprc.EPRCService;
import finanmadrid.dominio.reportes.cobranza.CobrosMoratoriosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.procesos.cierre.ProcesosDeCierreSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatProcesos;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.VwBitacora;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author jbaldera
 * @author amarroqu
 */
@SuppressWarnings("unchecked")
public class ProcesoCierreManejador extends SiafaManejador implements ProcesoCierreService {
	private static Log log = LogFactory.getLog(ProcesoCierreManejador.class);

	private ContabilidadService contabilidadManejador;
	private ComisionCedidaService comisionCedidaManejador;
	private ComisionAperturaService comisionAperturaManejador;
	private ProvisionInteresesService provisionInteresesManejador;
	private TraspasosACarteraVencidaService traspasoAVencidaManejador;
	private ProcesoCierreDiaSeisService procesoCierreDiaSeisManejador;
	private TraspasosACarteraVigenteService traspasosAVigenteManejador;
	private BatchCalculoCatService batchCalculoCatManejador;
	private FilterService filterService;
	private SaneamientoService saneamientoManejador;
	private EPRCService eprcManejador;
	private SaldosCierreService saldosCierreManejador;
	private CobrosMoratoriosService cobrosMoratoriosManejador;	 


	/*
	 * 	(non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cierre.CierreService#consultaProcesos()
	 */
	@Override
	public List<VwBitacora> consultaProcesos() throws FinanMadridException {
		log.debug("Consutado procesos de cierre...");
		try {
			SqlFilter sqlFilter = new ProcesosDeCierreSqlFilter();
			List<VwBitacora> procesosList = (List<VwBitacora>) filterService.findBySqlFilter(sqlFilter);
			for (VwBitacora bit : procesosList) {
				bit.setEjecutar("Ejecutar");
			}
			return procesosList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar procesos de cierre.");
		}

	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cierre.CierreService#extraePeriodo()
	 */
	@Override
	public String extraePeriodo() throws FinanMadridException {
		log.debug("Consultando periodo activo...");
		try {
			String periodo = null;
			CatPeriodosContables pc = contabilidadManejador.findActivePeriod();
			if (pc != null) {
				periodo = Fechas.strFechaMA(pc.getPeriodo());
			}
			return periodo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar periodo activo.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cierre.CierreService#ejecutarProceso(finanmadrid.persistencia.pojo.CatProcesos, finanmadrid.persistencia.pojo.CatUsuarios)
	 */
	@Override
	public void generarContabilidadPorProceso(CatProcesos process, CatUsuarios usr) throws ValidationException, FinanMadridException {

		try {
			if (process != null && usr != null) {
				log.info(usr.getUsuario() + ": Ejecutando proceso " + process.getDescripcion() + "...");
				switch (process.getIdProceso().intValue()) {
				case 3:
					traspasoAVencidaManejador.ejecutarProcesoCierreDiaUno();//traspaso a vencido
					provisionInteresesManejador.ejecutarProvisionVencidosCuentasOrden();
					break;
				case 4:
					procesoCierreDiaSeisManejador.ejecutarProcesoDiaSeis();//traspaso a vigen NOEX
					break;
				case 5:
					break;
				case 6:
					provisionInteresesManejador.ejecutarProvisionIntereses();
					break;
				case 7:
					comisionAperturaManejador.ejecutarContabilizarProvision();
					break;
				case 8:
					comisionCedidaManejador.ejecutarProcesoProvision();
					
					break;
				case 9:
//					insolvenciasManejador.ejecutarProcesoInsolvencias();
					break;
				case 11:
					saneamientoManejador.ejecutarSaneamientoGeneral();
					break;
				case 13:
					traspasosAVigenteManejador.ejecutarTraspaso();
					break;
				case 16:
					cobrosMoratoriosManejador.ejecutarAsignacionMoratoriosCtasOrden();
//					eprcManejador.ejecutarCalculoReservasYCalificacion(usr.getIdUsuario());
					break;
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al ejecutar proceso " + process.getDescripcion() + "del cierre");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cierre.CierreService#ejecutarCierre()
	 */
	@Override
	public void ejecutarCierre() throws FinanMadridException, ValidationException {
		try {
			if (!validaProcesos()) {
				throw new ValidationException("msg.conta.pendProcs", "");
			}

			CatPeriodosContables periodo = contabilidadManejador.findActivePeriod();

			if (periodo != null) {
				periodo.setAbierto(SiafaConstantes.NO_ACTIVO);

				CatPeriodosContables periodoNext = new CatPeriodosContables();
				periodoNext.setIdPeriodo(getMaxID(CatPeriodosContables.class, "idPeriodo"));
				periodoNext.setPeriodo(generaPeriodo(periodo.getPeriodo()));
				periodoNext.setAbierto(SiafaConstantes.ACTIVO);

				guardar(periodo);
				guardar(periodoNext);
				
			}
		} 
		catch (ValidationException e) {
			throw e;
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al cerrar el periodo");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cierre.CierreService#ejecutarActualizacionLoteCAT()
	 */
	@Override
	public void aplicarActualizacionLoteCAT(Long idUsuario) throws FinanMadridException {
		log.debug("Actualizando calculo de CAT Mensual...");
		try {
			
			batchCalculoCatManejador.generarCalculoCat(idUsuario);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al ejecutar proceso actualizacion CAT"); 
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.cierre.ProcesoCierreService#guardarSaldosCartera(finanmadrid.persistencia.pojo.CatUsuarios)
	 */
	@Override
	public void guardarSaldosCartera(CatUsuarios usr) throws FinanMadridException, ValidationException {
		log.debug("Guardando saldos de cartera...");
		try {

			CatPeriodosContables periodo = contabilidadManejador.findActivePeriod();
			saldosCierreManejador.guardarSaldosOperaciones(periodo.getIdPeriodo());
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al guardar saldos de cartera"); 
		}
		
		
//		Long per = contabilidadManejador.findActivePeriod().getIdPeriodo()-1;
//		CatPeriodosContables periodo = (CatPeriodosContables) contabilidadManejador.findById(per, CatPeriodosContables.class); 
//		
//		String strPeriodo =  periodo.getPeriodo();
//		Integer anio = Integer.parseInt(strPeriodo.substring(0, 4));
//		Integer mes = Integer.parseInt(strPeriodo.substring(4, 6)); 
//		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//		
//		Calendar calInicio = Calendar.getInstance();		
//		calInicio.set(anio, mes-1 , 1 );
//		String fechaInicio = sdf.format(calInicio.getTime());
//		
//		Date fechaFin = Parser.obtenerUltimoDiaXmes(calInicio.getTime());
//		String fechaCorte = sdf.format(fechaFin);
//		RteCobranzaSqlFilter filter = new  RteCobranzaSqlFilter(periodo.getIdPeriodo(), fechaCorte, fechaInicio); 
//		List <ReporteCobranza> lista = (List<ReporteCobranza>) filterService.findBySqlFilter(filter);
//		
//		try{
//			for (ReporteCobranza reporteCobranza : lista) {
//				FmatfTRptCobranza cobranza = new FmatfTRptCobranza();
//				cobranza.setAjusteInteres(reporteCobranza.getAjusteIntereses());
//				cobranza.setCatPeriodosContables(periodo);
//				cobranza.setCatUsuarios(usr);
//				cobranza.setCobroCapitalTot(reporteCobranza.getCobroTotalPrincipal());
//				cobranza.setCobroComision(reporteCobranza.getCobroComision());
//				cobranza.setCobroPrincipal(reporteCobranza.getCobroCapital());
//				cobranza.setFechaCreacion(new Date());
//				
//				String contrato =  reporteCobranza.getNumeroContrato().toString();
//				String idOper = reporteCobranza.getNumeroContrato().toString().substring(contrato.length()-5, contrato.length());
//				Operaciones oper = (Operaciones)findUniqueByProperty("idOper", Long.parseLong(idOper) , Operaciones.class);
//				cobranza.setFmatfTCatPropietario(oper.getFmatfTCatPropietario());
//				
//				cobranza.setSdoInteresInicial(reporteCobranza.getSdoInteresIniPeriodo());
//				cobranza.setInteresDevengado(reporteCobranza.getInteresesDevengados());
//				cobranza.setInteresCobrado(reporteCobranza.getInteresCobrados());
//				cobranza.setSdoInteresCierre(reporteCobranza.getTotalInteresesDevNocCob());
//
//				cobranza.setSdoCarteraTotCierre(reporteCobranza.getCierreCartera());
//				cobranza.setSdoPrincipalCierre(reporteCobranza.getSaldoCapitalCierrePer());
//				cobranza.setSdoPrincipalInicial(reporteCobranza.getSdoCapitalIniPeriodo());
//				cobranza.setVersion((short)1);
//				cobranza.setOperaciones(oper);
//				
//				guardar(cobranza);
//			}
//		}catch(Exception  e){
//			e.printStackTrace();
//		}
	}


	private String generaPeriodo(String periodo) {
		String mes = "", periodoNuevo = "";
		int intmes = Integer.parseInt(periodo.substring(4, 6));
		int intagnio = Integer.parseInt(periodo.substring(0, 4));
		intmes++;
		if (intmes == 13) {
			mes = "01";
			intagnio++;
		} else if (intmes < 10) {
			mes = "0" + String.valueOf(intmes);
		} else {
			mes = String.valueOf(intmes);
		}
		periodoNuevo = String.valueOf(intagnio) + mes;
		return periodoNuevo;
	}

	private boolean validaProcesos() throws FinanMadridException {
		List<VwBitacora> lstProcesos = consultaProcesos();
		if (lstProcesos != null) {
			for (VwBitacora bit : lstProcesos) {
				if (bit.getUltimaEjecucion() == null && bit.getIdProceso() != 11 && bit.getIdProceso() != 9)
					return false;
			}
		}
		return true;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setComisionCedidaManejador(ComisionCedidaService comisionCedidaManejador) {
		this.comisionCedidaManejador = comisionCedidaManejador;
	}

	public void setComisionAperturaManejador(ComisionAperturaService comisionAperturaManejador) {
		this.comisionAperturaManejador = comisionAperturaManejador;
	}

	public void setProvisionInteresesManejador(ProvisionInteresesService provisionInteresesManejador) {
		this.provisionInteresesManejador = provisionInteresesManejador;
	}


	public void setProcesoCierreDiaSeisManejador(ProcesoCierreDiaSeisService procesoCierreDiaSeisManejador) {
		this.procesoCierreDiaSeisManejador = procesoCierreDiaSeisManejador;
	}

	public void setTraspasoAVencidaManejador(TraspasosACarteraVencidaService traspasoAVencidaManejador) {
		this.traspasoAVencidaManejador = traspasoAVencidaManejador;
	}

	public void setTraspasosAVigenteManejador(TraspasosACarteraVigenteService traspasosAVigenteManejador) {
		this.traspasosAVigenteManejador = traspasosAVigenteManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setSaneamientoManejador(SaneamientoService saneamientoManejador) {
		this.saneamientoManejador = saneamientoManejador;
	}

	public void setEprcManejador(EPRCService eprcManejador) {
		this.eprcManejador = eprcManejador;
	}

	public void setBatchCalculoCatManejador(BatchCalculoCatService batchCalculoCatManejador) {
		this.batchCalculoCatManejador = batchCalculoCatManejador;
	}

	public void setSaldosCierreManejador(SaldosCierreService saldosCierreManejador) {
		this.saldosCierreManejador = saldosCierreManejador;
	}

	public void setCobrosMoratoriosManejador(
			CobrosMoratoriosService cobrosMoratoriosManejador) {
		this.cobrosMoratoriosManejador = cobrosMoratoriosManejador;
	}

	
	
}
