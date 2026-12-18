package finanmadrid.crones;

//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.Date;
//import java.util.List;

//import org.fmm.logger.RegistroTiempos;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
//import org.fmm.logger.impl.ProcesosLog;
//import org.fmm.parametros.IndiceParametros;
//import org.fmm.parametros.ParametrosSistema;

//import finanmadrid.beans.consulta.DocumentumBean;
//import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.expedientes.ExpedientesService;
//import finanmadrid.persistencia.filters.consultas.ConsultaProspectoOperacionesSqlFilter;
//import finanmadrid.persistencia.pojo.CatUsuarios;
//import finanmadrid.persistencia.pojo.FmatfTBitacoraExpediente;
//import finanmadrid.persistencia.pojo.SqlProspectoOperaciones;
//import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;

public class EliminaExpedientesCron extends SiafaManejador {
	private Log log = LogFactory.getInstance(EliminaExpedientesCron.class);
	private ExpedientesService expedientesManejador;
	private FilterService filterService;

//	@SuppressWarnings("unchecked")
	public void procesando(){
		
//		boolean validaConsulta = false; 
//		boolean validaEliminacion = false; 
//
//		log.info("INICIO CRON DE CANCELACIONES: ",ProcesosLog.INICIALIZAR_PANTALLA);
//		List<SqlProspectoOperaciones> listaProspectoOperaciones = null;
//		try {
//			ConsultaProspectoOperacionesSqlFilter filter = new ConsultaProspectoOperacionesSqlFilter();
//			listaProspectoOperaciones = (List<SqlProspectoOperaciones>) filterService.findBySqlFilter(filter);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		
////		int cont = 0;
//		List<DocumentumBean> listaID = new ArrayList<DocumentumBean>();
//		String leyenda = "";
////		cont++;
//			for (SqlProspectoOperaciones element : listaProspectoOperaciones) {
//				 validaConsulta = false; 
//				 validaEliminacion = false; 
//
//				 
//				 try {
//					 RegistroTiempos tiempo = new RegistroTiempos("CONSULTA_DOCUMENTUM","WS");
//					 listaID = getListDocumentos(element.getIdProsOper(),element.getRfc());
//					 tiempo.imprimirConTiempos();
//					 validaConsulta =true;
//				 }catch (Exception e) {
//						log.info("NO CONSULTADO: "+leyenda,ProcesosLog.INICIALIZAR_PANTALLA);
//						validaConsulta =false;
//						continue;
//				}
//
//			 	for (DocumentumBean element2 : listaID) {
//					try {
//						RegistroTiempos tiempo2 = new RegistroTiempos("ELIMINAR_DOCUMENTUM","WS");
//						if(!element2.getCategoria().contains("REGI_BU")){
//							if(!element2.getCategoria().contains("REGI_I")){
////								log.info("DOC ELIMINADO : "+ element2.getCategoria());
//								expedientesManejador.eliminarExpediente(element2.getId(),element2.getNombre(),element2.getCategoria(),new Long(element2.getContrato()),new CatUsuarios(SiafaConstantes.ID_SOPORTEPRO, "SOPORTEPRO"));	
//							}else
//								log.info("DOC NO ELIMINADO : "+ element2.getId() + ", solicitud:"+ element.getIdProsOper());
//						}else{
//							log.info("DOC NO ELIMINADO : "+ element2.getId()+ ", solicitud:"+ element.getIdProsOper());
//						}
//
//						tiempo2.imprimirConTiempos();
//						validaEliminacion = true;
//					} catch (Exception e) {
//						log.info("NO ELIMINADO: "+leyenda,ProcesosLog.INICIALIZAR_PANTALLA);
//						validaEliminacion = false;
//						continue;
//					}
//				}
//			 	
//			 	 if(validaConsulta && validaEliminacion){
//				 	 guardarBitacotaExpediente(element.getIdProsOper());
//				 	 
//				 	log.info( "se elimino expediente de solicitud: "+element.getIdProsOper()+" Con "+listaID.size()+" documentos",ProcesosLog.INICIALIZAR_PANTALLA);
//				 	 
//			 	 }
//			 	 
//			}
//
//			log.info("FINAL CRON DE CANCELACIONES: ",ProcesosLog.INICIALIZAR_PANTALLA);
		
	}
	
	
	/**
	 * 
	 * @param idProsOper
	 * @param rfc
	 * @return
	 * @throws Exception
	 */
//	private List<DocumentumBean> getListDocumentos(Long idProsOper, String rfc) throws Exception {
////		CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ?  ", AperturaConstantes.DOCUMENTUM_SOLICITUD_ACTIVO);
//		String documentumActivoParam = ParametrosSistema.obtenerValor(IndiceParametros.DOCUMENTUM_SOLICITUD_ACTIVO);
//			
//		String contrato = idProsOper.toString().trim(); 
//		if (SiafaConstantes.ACTIVO.equals(documentumActivoParam)) {
//			contrato =  idProsOper.toString().trim();	
//		}
//		
//		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?  ", idProsOper);
//		List<DocumentumBean> lstDocum = expedientesManejador.consultarExpedientes(contrato,vwClientesProspecto.getRfc(),new CatUsuarios(SiafaConstantes.ID_SOPORTEPRO, "SOPORTEPRO"));
//		Collections.sort(lstDocum);
//		return lstDocum;
//	}
	
	/**
	 * 
	 * @param idProsOper
	 */
//	@SuppressWarnings("unchecked")
//	private void guardarBitacotaExpediente(Long idProsOper){
//		try {
//			List<FmatfTBitacoraExpediente> fmatfTBitacoraExpedienteList = (List<FmatfTBitacoraExpediente>) findByProperties(FmatfTBitacoraExpediente.class, "prospectoOperaciones.idProsOper = ? and estatus = 'N' ",idProsOper);
//			if(!fmatfTBitacoraExpedienteList.isEmpty()){
//				for (FmatfTBitacoraExpediente fmatfTBitacoraExpediente : fmatfTBitacoraExpedienteList) {
//					fmatfTBitacoraExpediente.setFechaActualizacionProceso(new Date());
//					fmatfTBitacoraExpediente.setEstatus("S");
//					guardar(fmatfTBitacoraExpediente);
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	

	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}
