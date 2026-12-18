package finanmadrid.dominio.cat;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.batch.LoteableService;
import org.fmm.archivos.batch.ProcesadorLote;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.operaciones.IdOperacionesCriteriaFilter;
import finanmadrid.persistencia.filters.operaciones.OperacionesMvosContaHqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTCalculoCat;
import finanmadrid.persistencia.pojo.FmatfTCalculoCatDetalle;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class BatchCalculoCatManejador extends SiafaManejador implements BatchCalculoCatService, LoteableService  {
	private static Log log = LogFactory.getLog(BatchCalculoCatManejador.class);
	
	private FilterService filterService;
	private ContabilidadService contabilidadManejador;
	private SegurosService segurosManejador;
	private Cat2015Service catManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.Cat2015Service#ejecutarActualizacionCATLote(java.lang.Long, java.lang.Long, java.lang.Long[])
	 */
//	public void ejecutarActualizacionCATLote(Long idPeriodo, Long idUsuario, Long... operacionesArray) throws FinanMadridException {
//		log.debug("");
//		try {
//			
//			List<FmatfTCalculoCat> calculosList = (List<FmatfTCalculoCat>) findByProperties(FmatfTCalculoCat.class, "trunc(fecha) = trunc(?)", new Date());
//			for (FmatfTCalculoCat calculo : calculosList) {
//				eliminar(FmatfTCalculoCatDetalle.class, "fmatfTCalculoCat = ?", calculo);
//				eliminar(calculo);
//			}
//			
//			FmatfTCalculoCat calculoCat = new FmatfTCalculoCat(new CatPeriodosContables(idPeriodo), new Date(), new CatUsuarios(idUsuario));
//			insertar(calculoCat);
//			
//			int lote = 400;
//			Long[] operArray = new Long[lote];
//			int i = 0;
//			int remanente = operacionesArray.length;
//			for (Long idOper : operacionesArray) {
//				operArray[i] = idOper;
//				remanente--;
//				i++;
//				if (i%lote == 0 || remanente <= 0) {
//					List<SqlSeguros> operacionesList = segurosManejador.obtenerSegurosPorOperacion(operacionesList.toArray(new Long[operacionesList.size()]));
//					for (SqlSeguros oper : operacionesList) {
//						try {
//							double cat = catManejador.mkCatOpGenerico(oper.getId());
//							FmatfTCalculoCatDetalle calculoCatDetalle = new FmatfTCalculoCatDetalle(calculoCat, new Operaciones(oper.getId()), cat);
//							insertar(calculoCatDetalle);
//							log.info("CAT actualizado "+oper.getId()+": "+cat);
//						} catch (Exception e) {
//							log.error("CAT "+oper.getId()+": ERROR");
//						}
//					}
//					operArray= new Long[lote];
//					i=0;					
//					super.flush();
//				}
//			}
//		} catch (FinanMadridException e) {
//			throw e;	
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("error.general","Al calcular CAT actualizado del contrato");
//		}
//	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.BatchEPRCService#generarCalculoEPRCConsumo()
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void generarCalculoCat(final Long idUsuario) throws FinanMadridException {
		log.debug("Procesando calculo CAT ...");
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CALCULO CAT ","GUARDAR");

			List<FmatfTCalculoCat> c = (List<FmatfTCalculoCat>) findByProperties(FmatfTCalculoCat.class, "trunc(fecha) = trunc(?)", new Date());
			
			if(c != null && c.size() > 0){
				eliminar(FmatfTCalculoCatDetalle.class, "fmatfTCalculoCat.idCat = ?", c.get(0).getIdCat());
				eliminar(FmatfTCalculoCat.class, "trunc(fecha) = trunc(?)",new Date());
			}
			
			CatPeriodosContables periodo = contabilidadManejador.findActivePeriod();
			
			FmatfTCalculoCat calculoCat = new FmatfTCalculoCat(new CatPeriodosContables(periodo.getIdPeriodo()), new Date(), new CatUsuarios(idUsuario));
			guardar(calculoCat);
			//Toda la cartera viva
			CriteriaFilter criteriaFilter= new IdOperacionesCriteriaFilter(true, ConstantesContable.CARTERA_VIVA);
			List<Long> operacionesList = (List<Long>) filterService.findByCriteriaFilter(criteriaFilter);
			
			//Constratos en estatus liquidado con algun movimiento contable durante el periodo
			HqlFilter hqlFilter= new OperacionesMvosContaHqlFilter(periodo.getIdPeriodo(), ConstantesContable.LIQUIDADOS);
			List<Long> liquidadosList = (List<Long>) filterService.findByHqlFilter(hqlFilter);
			operacionesList.addAll(liquidadosList);
			
			
//			List<SqlSeguros> segurosList = segurosManejador.obtenerSegurosPorOperacion(operacionesList.toArray(new Long[operacionesList.size()]));
			
			ProcesadorLote.procesar(this, operacionesList, calculoCat);
			
			tiempo.imprimir();
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al procesar Calculo CAT.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see org.fmm.archivos.batch.LoteableService#procesarObjecto(java.lang.Long, java.lang.Object[])
	 */
	@Override
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException {
		try {
			Long idOper = (Long) param[0];
			FmatfTCalculoCat calculoCat = (FmatfTCalculoCat) param[1];
			
			catManejador.guardarCat(calculoCat, idOper);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al procesar calculo CAT ");
		}
		
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}

	public void setCatManejador(Cat2015Service catManejador) {
		this.catManejador = catManejador;
	}


	
}
