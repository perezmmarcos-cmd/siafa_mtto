/**
 * 
 */
package finanmadrid.dominio.credito;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.carga.BitacoraCargaArchivo;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.model.nopersistente.credito.SqlSeparacionCobranza;
import finanmadrid.persistencia.dml.Inserter;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.cobros.BaseCobranzaCIBANCOSExtraSqlFilter;
import finanmadrid.persistencia.filters.cobros.BaseCobranzaCIBANCOSqlFilter;
import finanmadrid.persistencia.filters.cobros.BaseCobranzaFMMExtraSqlFilter;
import finanmadrid.persistencia.filters.cobros.BaseCobranzaFMMSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteCobranzaSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteNvoBeanCobranzaSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteNvoCobranzaSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReportePolizasPrevACSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReportePolizasPrevSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTRptCobranza;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranza;
import finanmadrid.persistencia.pojo.reportes.FmatfTConfigPolOracle;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.persistencia.pojo.reportes.FmatfTReporteCobranza;
import finanmadrid.persistencia.pojo.reportes.FmatfTReporteCobranzaDes;
import finanmadrid.persistencia.dml.saldos.SaldosOperacionesTodoInserter;
import finanmadrid.persistencia.pojo.reportes.ReportePolizasPrev;
/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class SeparacionCobranzaManejador extends SiafaManejador implements SeparacionCobranzaService {
	private static Log log = LogFactory.getLog(SeparacionCobranzaManejador.class);

	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.SeparacionCobranzaService#guardarSeparacion(java.lang.Long, java.lang.Long, java.lang.Long, finanmadrid.dominio.credito.RptCobranzaBean)
	 */
	@Override
	public void guardarSeparacion(Long idPeriodo, Long idPropietario, Long idUsuario, RptCobranzaBean rptCobranzaBean) throws FinanMadridException {
		log.debug("Guardando separacion de conbrazan...");
		try {
			
			FmatfTRptCobranza rptCobranza = new FmatfTRptCobranza();
			rptCobranza.setFmatfTCatPropietario(new FmatfTCatPropietario(idPropietario));
			rptCobranza.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			rptCobranza.setCatUsuarios(new CatUsuarios(idUsuario));
			
			String contrato = rptCobranzaBean.getContrato().toString();
			Long idOper = Parser.mkLong(contrato.substring(contrato.length() - 5, contrato.length()));
			rptCobranza.setOperaciones(new Operaciones(idOper));
			rptCobranza.setFechaCreacion(new Date());
			BeanUtils.copyProperties(rptCobranza, rptCobranzaBean);
			guardar(rptCobranza);	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al guardar separación cobranza");
		}

	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.SeparacionCobranzaService#guardarSeparacion(java.lang.Long, java.lang.Long, java.lang.Long, finanmadrid.dominio.credito.RptCobranzaBean)
	 */
	@Override
	public void guardarSeparacionNvo(Long idPeriodo, Long idPropietario, Long idUsuario, RptCobranzaBeanNvo rptCobranzaBean) throws FinanMadridException {
		log.debug("Guardando separacion de conbrazan...");
		FmatfTRptCobranza rptCobranza = new FmatfTRptCobranza();
		try {
			
			
			rptCobranza.setFmatfTCatPropietario(new FmatfTCatPropietario(idPropietario));
			rptCobranza.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			rptCobranza.setCatUsuarios(new CatUsuarios(idUsuario));
			
			String contrato = rptCobranzaBean.getContrato().toString();
			Long idOper = Parser.mkLong(contrato.substring(contrato.length() - 5, contrato.length()));
			rptCobranza.setOperaciones(new Operaciones(idOper));
			rptCobranza.setFechaCreacion(new Date());
			BeanUtils.copyProperties(rptCobranza, rptCobranzaBean);
			guardar(rptCobranza);	
			System.out.println("Guardo reg llave primaria: idreporte "+ rptCobranza.getIdReporte() + " idPropietario-" + rptCobranza.getFmatfTCatPropietario().getIdPropietario() 
					+" idOper- " +rptCobranza.getOperaciones().getIdOper() +" idPeriodo-" + rptCobranza.getCatPeriodosContables().getIdPeriodo() + " Fecha- "
					+ rptCobranza.getFechaCreacion() + " usuario-" + rptCobranza.getCatUsuarios().getIdUsuario()) ;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al guardar separación cobranza");
		}

	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.SeparacionCobranzaService#consultarSeparacion(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List <ReporteCobranza> consultarSeparacion(Long idPropietario, Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando separacion de conbrazan...");
		try {
			Long[] idPropietariosArray = new Long[0];	
			idPropietariosArray = (Long[]) ArrayUtils.add(idPropietariosArray,idPropietario);
			SqlFilter filter = new ReporteCobranzaSqlFilter(idPeriodo, null, idPropietariosArray, null);
			List <ReporteCobranza> lista = (List<ReporteCobranza>) filterService.findBySqlFilter(filter);
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar separación cobranza");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.SeparacionCobranzaService#consultarSeparacion(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List <ReportePolizasPrev> generarPolizas(Long idPropietario, Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando separacion de conbrazan...");
		try {
			Long[] idPropietariosArray = new Long[0];	
			idPropietariosArray = (Long[]) ArrayUtils.add(idPropietariosArray,idPropietario);;
			
			List <FmatfTConfigPolOracle> lista=   (List<FmatfTConfigPolOracle>)  findByWhere("proceso is not null", FmatfTConfigPolOracle.class);
			List <ReportePolizasPrev> lista3 = new ArrayList<ReportePolizasPrev>();
			for(FmatfTConfigPolOracle elem: lista) {
//				System.out.println("Registros generados para el proceso: "+ elem.getProceso());
//				System.out.println("Datos: "+ elem.getCondicion() );
				SqlFilter filter = new ReportePolizasPrevSqlFilter(idPeriodo, elem);
				SqlFilter filterConta = new ReportePolizasPrevACSqlFilter(idPeriodo, elem);
				
				if( (elem.getColumnaTabla() != null && elem.getColumnaTabla().matches("[0-9]+"))) {
					List <ReportePolizasPrev> listaReporteNvo = (List<ReportePolizasPrev>) filterService.findBySqlFilter(filterConta);
					for(ReportePolizasPrev elem2: listaReporteNvo) {
						if("0".equals(elem2.getCargo()) &&"0".equals(elem2.getAbono())) {
//							System.out.println("No hay datos");
							elem2.setProceso(elem.getProceso());
//							elem2.setDescripcion(elem2.getDescripcion()+ elem.getId().getCartera()+elem.getId().getCuenta()+elem.getId().getEtapa()+elem.getId().getIdColumna());
							lista3.add(elem2);	
						}else {
							elem2.setProceso(elem.getProceso());
							
//							System.out.println("Cargo:" + elem2.getCargo());
//							System.out.println("Abono:" + elem2.getAbono());
//							elem2.setDescripcion(elem2.getDescripcion()+ elem.getId().getCartera()+elem.getId().getCuenta()+elem.getId().getEtapa()+elem.getId().getIdColumna());
							lista3.add(elem2);	
						}
//						System.out.println("lista" +  listaReporteNvo.size());
					}
				}else {
					List <ReportePolizasPrev> listaReporteConta = (List<ReportePolizasPrev>) filterService.findBySqlFilter(filter);
					for(ReportePolizasPrev elem2: listaReporteConta) {
						elem2.setCuenta("'"+elem2.getCuenta() );
						if("0".equals(elem2.getCargo()) &&"0".equals(elem2.getAbono())) {
//							System.out.println("No hay datos");
							elem2.setProceso(elem.getProceso());
//							elem2.setDescripcion(elem2.getDescripcion()+ elem.getId().getCartera()+elem.getId().getCuenta()+elem.getId().getEtapa()+elem.getId().getIdColumna());
							lista3.add(elem2);
						}else {
							elem2.setProceso(elem.getProceso());
							
//							System.out.println("Cargo:" + elem2.getCargo());
//							System.out.println("Abono:" + elem2.getAbono());
//							elem2.setDescripcion(elem2.getDescripcion()+ elem.getId().getCartera()+elem.getId().getCuenta()+elem.getId().getEtapa()+elem.getId().getIdColumna());
							lista3.add(elem2);	
						}
					}	
//					System.out.println("lista" +  listaReporteConta.size());
				}
			}
			return lista3;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar separación cobranza");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.SeparacionCobranzaService#consultarSeparacion(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List <FmatfTReporteCobranzaDes> consultarCobranzaNvo(Long idPropietario,Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando separacion de conbrazan...");
		try {
			Long[] idPropietariosArray = new Long[0];	
			idPropietariosArray = (Long[]) ArrayUtils.add(idPropietariosArray,idPropietario);
			SqlFilter filter = new ReporteNvoCobranzaSqlFilter(idPeriodo,  
					idPropietariosArray);
			List <FmatfTReporteCobranzaDes> lista = (List<FmatfTReporteCobranzaDes>) 
					filterService.findBySqlFilter(filter);
			lista.size();
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar separación cobranza");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.SeparacionCobranzaService#consultarSeparacion(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List <RptCobranzaBeanNvo> consultarCobranzaNvoRPT(Long idPropietario, Long idPeriodo) throws FinanMadridException {
		log.debug("Consultando separacion de conbrazan...");
		try {
			Long[] idPropietariosArray = new Long[0];	
			idPropietariosArray = (Long[]) ArrayUtils.add(idPropietariosArray,idPropietario);
			SqlFilter filter = new ReporteNvoBeanCobranzaSqlFilter(idPeriodo,  idPropietariosArray);
			List <RptCobranzaBeanNvo> lista = (List<RptCobranzaBeanNvo>) 
					filterService.findBySqlFilter(filter);
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar separación cobranza");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.SeparacionCobranzaService#consultarBaseSeparacion(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlSeparacionCobranza> consultarBaseSeparacion(Long idPropietario, Long idPeriodo, boolean completo) throws FinanMadridException {
		log.debug("Consultando base separacion de conbrazan...");
		try {
			List <SqlSeparacionCobranza> lista = new ArrayList<SqlSeparacionCobranza>();

			Propietario propietario = Propietario.getById(idPropietario);
			if (Propietario.CIBANCO.equals(propietario)){
				if(completo){
					SqlFilter filter = new BaseCobranzaCIBANCOSExtraSqlFilter(idPeriodo); 
					lista = (List<SqlSeparacionCobranza>) filterService.findBySqlFilter(filter);
				}else{
					SqlFilter filter = new BaseCobranzaCIBANCOSqlFilter(idPeriodo); 
					lista = (List<SqlSeparacionCobranza>) filterService.findBySqlFilter(filter);
				}
					
					
			} else if (Propietario.FINANMADRID.equals(propietario)) {
				if(completo){
					SqlFilter filter = new BaseCobranzaFMMExtraSqlFilter(idPeriodo); 
					lista = (List<SqlSeparacionCobranza>) filterService.findBySqlFilter(filter);	
				}else{
					SqlFilter filter = new BaseCobranzaFMMSqlFilter(idPeriodo); 
					lista = (List<SqlSeparacionCobranza>) filterService.findBySqlFilter(filter);	
				}
				
			}
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar separación cobranza");
		}
	}

	public void guardarSaldosOperaciones(Long idPeriodo, Long idPropietario) throws FinanMadridException {
			log.debug("Acatualizando saldos de operaciones de cierre...");
			try {
				if(idPropietario.intValue() ==1) {
					eliminar(FmatfTReporteCobranza.class, "id.idPeriodo = ? and id.idPropietario =?",idPeriodo ,idPropietario);
				}else {
					eliminar(FmatfTReporteCobranza.class, "id.idPeriodo = ? and id.idPropietario not in (1)",idPeriodo );
				}
				log.debug("Inicia carga de datos...");
				Inserter inserter = new SaldosOperacionesTodoInserter(idPeriodo, idPropietario);
				filterService.executeBySqlFilter(inserter);
				log.debug("Termina carga");
				
				
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Al actualizar saldos de operaciones");
			}
		}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.BatchCobranzaService#cargarArchivo(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.io.InputStream, java.lang.Long)
	 */
	@Override
	public void traspasarCobranza(Long idPropietario, Long idPeriodo,Long idUsuario) throws  FinanMadridException, ValidationException {
		log.debug("Cargando archivo ERPC Consumo...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			List<RptCobranzaBeanNvo> lista = consultarCobranzaNvoRPT(idPropietario,idPeriodo);
			
			if (!lista.isEmpty()) {
				
				eliminar(FmatfTRptCobranza.class, "fmatfTCatPropietario.idPropietario = ? and catPeriodosContables.idPeriodo = ? ",idPropietario, idPeriodo);
				int i = 1;
				int total = lista.size();
				
				for (RptCobranzaBeanNvo element : lista) {
					log.info(i +" de "+total+": "+element.getContrato());
					try {
						guardarSeparacionNvo(idPeriodo, idPropietario, idUsuario, element);
					} catch (Exception e) {
						bitacora.restarExito();
						String mensaje = SiafaHandlerException.obtenerMensaje(e);
						Exception ex = new Exception("GENERAL - " + element.getContrato()+ " | " + mensaje);
						bitacora.agregarMensajeError(ex, "Fila 0");
					}
					i++;
				}
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al guardar ejecutar carga de Cobranza Consumo.");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}
