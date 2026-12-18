package finanmadrid.dominio.regulatorios.eprc.consumo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.batch.LoteableService;
import org.fmm.archivos.batch.ProcesadorLote;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTCalificaBuroConsumo;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumoClientesContratos;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCHistoricos;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class BatchEPRCConsumoManejador extends SiafaManejador implements BatchEPRCConsumoService, LoteableService  {
	private static Log log = LogFactory.getLog(BatchEPRCConsumoManejador.class);
	
	private EPRCConsumoService eprcConsumoManejador;
	private ConsultasEPRCConsumoService consultasEPRCConsumoManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.BatchEPRCService#generarCalculoEPRCConsumo()
	 */
	@Override
	public void generarCalculoEPRC(final Long idPropietario, final Long idPeriodo, Long idUsuario) throws FinanMadridException {
		log.debug("Procesando generacion de detalle...");
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CALCULO EPRC CONSUMO ","GUARDAR");
			
			if(idPropietario.equals(1L)){
				eprcConsumoManejador.eliminarEPRCm2017(idPeriodo);
				
				VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperty("idPeriodo", idPeriodo, VwFechaPeriodoConta.class);
				List<SqlEPRCm2017BaseConsumo> operacionesList = consultasEPRCConsumoManejador.consultarBaseCalculom2017(idPeriodo);
				
				Operaciones operaciones = new Operaciones();
				
//				SqlEPRCm2017BaseConsumo cambio = new SqlEPRCm2017BaseConsumo();
				
//				for (int i = 0; i < operacionesList.size(); i++) {
//					/*cambio.setAntiguedadSICS(operacionesList.get(i).getAntiguedadSICS());
//					cambio.setInformacionSic(operacionesList.get(i).getInformacionSic());
//					cambio.setMesesSICS(operacionesList.get(i).getMesesSICS());
//					cambio.setMontoPagarSICS(operacionesList.get(i).getMontoPagarSICS());
//					cambio.setFechaCreacion(operacionesList.get(i).getFechaCreacion());*/
//					if(i > 0) {
//						if(operacionesList.get(i).getIdPersona().equals(operacionesList.get(i-1).getIdPersona())){
//							if(operacionesList.get(i-1).getInformacionSic() != null) {
//								operacionesList.get(i).setAntiguedadSICS(operacionesList.get(i-1).getAntiguedadSICS());
//								operacionesList.get(i).setInformacionSic(operacionesList.get(i-1).getInformacionSic());
//								operacionesList.get(i).setMesesSICS(operacionesList.get(i-1).getMesesSICS());
//								operacionesList.get(i).setMontoPagarSICS(operacionesList.get(i-1).getMontoPagarSICS());
//								operacionesList.get(i).setFechaCreacion(operacionesList.get(i).getFechaCreacion());								
//							}else {
//								operacionesList.get(i-1).setAntiguedadSICS(operacionesList.get(i).getAntiguedadSICS());
//								operacionesList.get(i-1).setInformacionSic(operacionesList.get(i).getInformacionSic());
//								operacionesList.get(i-1).setMesesSICS(operacionesList.get(i).getMesesSICS());
//								operacionesList.get(i-1).setMontoPagarSICS(operacionesList.get(i).getMontoPagarSICS());
//								operacionesList.get(i-1).setFechaCreacion(operacionesList.get(i).getFechaCreacion());								
//							}
//
//						}
//						if(operacionesList.get(i).getNumeroContrato().equals(42505049055L)) {
//							System.out.println("PRUEBA REESTRUCTURA"); 
//						}
//						if(operacionesList.get(i).getNumeroContrato().toString().substring(0, 1).equals("4")) {
//							System.out.println("Consultar histórico");
//							operaciones = (finanmadrid.persistencia.pojo.Operaciones) findById(operacionesList.get(i).getIdOper(), Operaciones.class);
//							FmatFtRelReestructurados reestr = new FmatFtRelReestructurados();
//							reestr = (FmatFtRelReestructurados) findUniqueByProperty("prospectoOperaciones.idProsOper", operaciones.getProspectoOperaciones().getIdProsOper(), FmatFtRelReestructurados.class);
//							SqlEPRCHistoricos historico = consultasEPRCConsumoManejador.consultarHistoricosReestructuras(idPeriodo, reestr.getOperaciones().getIdOper());
//							if(operacionesList.get(i).getT3Exigible().equals(0.0) && operacionesList.get(i).getT2Exigible().equals(0.0) && operacionesList.get(i).getT1Exigible().equals(0.0) && operacionesList.get(i).getT0Exigible().equals(0.0)) {
//								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
//								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
//								operacionesList.get(i).setT3Pago(historico.getT3Pago());
//								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
//								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
//								operacionesList.get(i).setT2Exigible(historico.getT2Exigible());
//								operacionesList.get(i).setT2ExigibleMasPendiente(historico.getT2ExigibleMasPendiente());
//								operacionesList.get(i).setT2Pago(historico.getT2Pago());
//								operacionesList.get(i).setT2Pendiente(historico.getT2Pendiente());
//								operacionesList.get(i).setT2VolPago(historico.getT2VolPago());
//								operacionesList.get(i).setT1Exigible(historico.getT1Exigible());
//								operacionesList.get(i).setT1ExigibleMasPendiente(historico.getT1ExigibleMasPendiente());
//								operacionesList.get(i).setT1Pago(historico.getT1Pago());
//								operacionesList.get(i).setT1Pendiente(historico.getT1Pendiente());
//								operacionesList.get(i).setT1VolPago(historico.getT1VolPago());
//								operacionesList.get(i).setT0Exigible(historico.getT0Exigible());
//								operacionesList.get(i).setT0ExigibleMasPendiente(historico.getT0ExigibleMasPendiente());
//								operacionesList.get(i).setT0Pago(historico.getT0Pago());
//								operacionesList.get(i).setT0Pendiente(historico.getT0Pendiente());
//								operacionesList.get(i).setT0VolPago(historico.getT0VolPago());
//							}							
//							else if(operacionesList.get(i).getT3Exigible().equals(0.0) && operacionesList.get(i).getT2Exigible().equals(0.0) && operacionesList.get(i).getT1Exigible().equals(0.0) && !operacionesList.get(i).getT0Exigible().equals(0.0)) {
//								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
//								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
//								operacionesList.get(i).setT3Pago(historico.getT3Pago());
//								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
//								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
//								operacionesList.get(i).setT2Exigible(historico.getT2Exigible());
//								operacionesList.get(i).setT2ExigibleMasPendiente(historico.getT2ExigibleMasPendiente());
//								operacionesList.get(i).setT2Pago(historico.getT2Pago());
//								operacionesList.get(i).setT2Pendiente(historico.getT2Pendiente());
//								operacionesList.get(i).setT2VolPago(historico.getT2VolPago());
//								operacionesList.get(i).setT1Exigible(historico.getT1Exigible());
//								operacionesList.get(i).setT1ExigibleMasPendiente(historico.getT1ExigibleMasPendiente());
//								operacionesList.get(i).setT1Pago(historico.getT1Pago());
//								operacionesList.get(i).setT1Pendiente(historico.getT1Pendiente());
//								operacionesList.get(i).setT1VolPago(historico.getT1VolPago());
//							}
//							else if(operacionesList.get(i).getT3Exigible().equals(0.0) && operacionesList.get(i).getT2Exigible().equals(0.0) && !operacionesList.get(i).getT1Exigible().equals(0.0) && !operacionesList.get(i).getT0Exigible().equals(0.0)) {
//								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
//								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
//								operacionesList.get(i).setT3Pago(historico.getT3Pago());
//								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
//								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
//								operacionesList.get(i).setT2Exigible(historico.getT2Exigible());
//								operacionesList.get(i).setT2ExigibleMasPendiente(historico.getT2ExigibleMasPendiente());
//								operacionesList.get(i).setT2Pago(historico.getT2Pago());
//								operacionesList.get(i).setT2Pendiente(historico.getT2Pendiente());
//								operacionesList.get(i).setT2VolPago(historico.getT2VolPago());
//							}
//							else if(operacionesList.get(i).getT3Exigible().equals(0.0) && !operacionesList.get(i).getT2Exigible().equals(0.0) && !operacionesList.get(i).getT1Exigible().equals(0.0) && !operacionesList.get(i).getT0Exigible().equals(0.0)) {
//								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
//								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
//								operacionesList.get(i).setT3Pago(historico.getT3Pago());
//								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
//								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
//							}
//							
//						}
//					}
//				}
				
//				for (SqlEPRCm2017BaseConsumo sqlEPRCm2017BaseConsumo : operacionesList) {
//					if(sqlEPRCm2017BaseConsumo.getIdPersona().equals(242311L) || sqlEPRCm2017BaseConsumo.getIdPersona().equals(247211L)) {
//						System.out.println("ENTRE Y TENGO QUE GUARDAR CAMBIOS");
//						
//					}
//				}
				
				ProcesadorLote.procesar(this, operacionesList, fechaPeriodoConta, idUsuario, idPropietario);
				
//				List<SqlEPRCConsumoClientesContratos> clientesList = consultasEPRCConsumoManejador.consultaEPRCClientes(idPeriodo);
//				System.out.println("LISTA: "+ clientesList.size());
//				
//				List<SqlEPRCConsumoClientesContratos> clientesListAseg = new ArrayList<SqlEPRCConsumoClientesContratos>();
//				
//				for (SqlEPRCConsumoClientesContratos clientesContratos : clientesList) {
//					
//				}
				
			}
			
			else if(idPropietario.equals(3L)) {

				eprcConsumoManejador.eliminarEPRCmBc2017(idPeriodo);
				
				VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperty("idPeriodo", idPeriodo, VwFechaPeriodoConta.class);
				List<SqlEPRCm2017BaseConsumo> operacionesList = consultasEPRCConsumoManejador.consultarBaseCalculomBc2017(idPeriodo);
				
				Operaciones operaciones = new Operaciones();
				
//				SqlEPRCm2017BaseConsumo cambio = new SqlEPRCm2017BaseConsumo();
				
//				for (int i = 0; i < operacionesList.size(); i++) {
//					/*cambio.setAntiguedadSICS(operacionesList.get(i).getAntiguedadSICS());
//					cambio.setInformacionSic(operacionesList.get(i).getInformacionSic());
//					cambio.setMesesSICS(operacionesList.get(i).getMesesSICS());
//					cambio.setMontoPagarSICS(operacionesList.get(i).getMontoPagarSICS());
//					cambio.setFechaCreacion(operacionesList.get(i).getFechaCreacion());*/
//					if(i > 0) {
//						if(operacionesList.get(i).getIdPersona().equals(operacionesList.get(i-1).getIdPersona())){
//							if(operacionesList.get(i-1).getInformacionSic() != null) {
//								operacionesList.get(i).setAntiguedadSICS(operacionesList.get(i-1).getAntiguedadSICS());
//								operacionesList.get(i).setInformacionSic(operacionesList.get(i-1).getInformacionSic());
//								operacionesList.get(i).setMesesSICS(operacionesList.get(i-1).getMesesSICS());
//								operacionesList.get(i).setMontoPagarSICS(operacionesList.get(i-1).getMontoPagarSICS());
//								operacionesList.get(i).setFechaCreacion(operacionesList.get(i).getFechaCreacion());								
//							}else {
//								operacionesList.get(i-1).setAntiguedadSICS(operacionesList.get(i).getAntiguedadSICS());
//								operacionesList.get(i-1).setInformacionSic(operacionesList.get(i).getInformacionSic());
//								operacionesList.get(i-1).setMesesSICS(operacionesList.get(i).getMesesSICS());
//								operacionesList.get(i-1).setMontoPagarSICS(operacionesList.get(i).getMontoPagarSICS());
//								operacionesList.get(i-1).setFechaCreacion(operacionesList.get(i).getFechaCreacion());								
//							}
//
//						}
//						if(operacionesList.get(i).getNumeroContrato().equals(42505049055L)) {
//							System.out.println("PRUEBA REESTRUCTURA"); 
//						}
//						if(operacionesList.get(i).getNumeroContrato().toString().substring(0, 1).equals("4")) {
//							System.out.println("Consultar histórico");
//							operaciones = (finanmadrid.persistencia.pojo.Operaciones) findById(operacionesList.get(i).getIdOper(), Operaciones.class);
//							FmatFtRelReestructurados reestr = new FmatFtRelReestructurados();
//							reestr = (FmatFtRelReestructurados) findUniqueByProperty("prospectoOperaciones.idProsOper", operaciones.getProspectoOperaciones().getIdProsOper(), FmatFtRelReestructurados.class);
//							SqlEPRCHistoricos historico = consultasEPRCConsumoManejador.consultarHistoricosReestructuras(idPeriodo, reestr.getOperaciones().getIdOper());
//							if(operacionesList.get(i).getT3Exigible().equals(0.0) && operacionesList.get(i).getT2Exigible().equals(0.0) && operacionesList.get(i).getT1Exigible().equals(0.0) && operacionesList.get(i).getT0Exigible().equals(0.0)) {
//								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
//								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
//								operacionesList.get(i).setT3Pago(historico.getT3Pago());
//								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
//								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
//								operacionesList.get(i).setT2Exigible(historico.getT2Exigible());
//								operacionesList.get(i).setT2ExigibleMasPendiente(historico.getT2ExigibleMasPendiente());
//								operacionesList.get(i).setT2Pago(historico.getT2Pago());
//								operacionesList.get(i).setT2Pendiente(historico.getT2Pendiente());
//								operacionesList.get(i).setT2VolPago(historico.getT2VolPago());
//								operacionesList.get(i).setT1Exigible(historico.getT1Exigible());
//								operacionesList.get(i).setT1ExigibleMasPendiente(historico.getT1ExigibleMasPendiente());
//								operacionesList.get(i).setT1Pago(historico.getT1Pago());
//								operacionesList.get(i).setT1Pendiente(historico.getT1Pendiente());
//								operacionesList.get(i).setT1VolPago(historico.getT1VolPago());
//								operacionesList.get(i).setT0Exigible(historico.getT0Exigible());
//								operacionesList.get(i).setT0ExigibleMasPendiente(historico.getT0ExigibleMasPendiente());
//								operacionesList.get(i).setT0Pago(historico.getT0Pago());
//								operacionesList.get(i).setT0Pendiente(historico.getT0Pendiente());
//								operacionesList.get(i).setT0VolPago(historico.getT0VolPago());
//							}							
//							else if(operacionesList.get(i).getT3Exigible().equals(0.0) && operacionesList.get(i).getT2Exigible().equals(0.0) && operacionesList.get(i).getT1Exigible().equals(0.0) && !operacionesList.get(i).getT0Exigible().equals(0.0)) {
//								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
//								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
//								operacionesList.get(i).setT3Pago(historico.getT3Pago());
//								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
//								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
//								operacionesList.get(i).setT2Exigible(historico.getT2Exigible());
//								operacionesList.get(i).setT2ExigibleMasPendiente(historico.getT2ExigibleMasPendiente());
//								operacionesList.get(i).setT2Pago(historico.getT2Pago());
//								operacionesList.get(i).setT2Pendiente(historico.getT2Pendiente());
//								operacionesList.get(i).setT2VolPago(historico.getT2VolPago());
//								operacionesList.get(i).setT1Exigible(historico.getT1Exigible());
//								operacionesList.get(i).setT1ExigibleMasPendiente(historico.getT1ExigibleMasPendiente());
//								operacionesList.get(i).setT1Pago(historico.getT1Pago());
//								operacionesList.get(i).setT1Pendiente(historico.getT1Pendiente());
//								operacionesList.get(i).setT1VolPago(historico.getT1VolPago());
//							}
//							else if(operacionesList.get(i).getT3Exigible().equals(0.0) && operacionesList.get(i).getT2Exigible().equals(0.0) && !operacionesList.get(i).getT1Exigible().equals(0.0) && !operacionesList.get(i).getT0Exigible().equals(0.0)) {
//								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
//								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
//								operacionesList.get(i).setT3Pago(historico.getT3Pago());
//								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
//								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
//								operacionesList.get(i).setT2Exigible(historico.getT2Exigible());
//								operacionesList.get(i).setT2ExigibleMasPendiente(historico.getT2ExigibleMasPendiente());
//								operacionesList.get(i).setT2Pago(historico.getT2Pago());
//								operacionesList.get(i).setT2Pendiente(historico.getT2Pendiente());
//								operacionesList.get(i).setT2VolPago(historico.getT2VolPago());
//							}
//							else if(operacionesList.get(i).getT3Exigible().equals(0.0) && !operacionesList.get(i).getT2Exigible().equals(0.0) && !operacionesList.get(i).getT1Exigible().equals(0.0) && !operacionesList.get(i).getT0Exigible().equals(0.0)) {
//								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
//								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
//								operacionesList.get(i).setT3Pago(historico.getT3Pago());
//								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
//								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
//							}
//							
//						}
//					}
//				}
				
//				for (SqlEPRCm2017BaseConsumo sqlEPRCm2017BaseConsumo : operacionesList) {
//					if(sqlEPRCm2017BaseConsumo.getIdPersona().equals(242311L) || sqlEPRCm2017BaseConsumo.getIdPersona().equals(247211L)) {
//						System.out.println("ENTRE Y TENGO QUE GUARDAR CAMBIOS");
//						
//					}
//				}
				
				ProcesadorLote.procesar(this, operacionesList, fechaPeriodoConta, idUsuario, idPropietario);
				
			}
			
			else if(idPropietario.equals(4L)) {

				eprcConsumoManejador.eliminarEPRCmBcci2017(idPeriodo);
				
				VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperty("idPeriodo", idPeriodo, VwFechaPeriodoConta.class);
				List<SqlEPRCm2017BaseConsumo> operacionesList = consultasEPRCConsumoManejador.consultarBaseCalculomBcci2017(idPeriodo);
				
//				Operaciones operaciones = new Operaciones();
				
//				SqlEPRCm2017BaseConsumo cambio = new SqlEPRCm2017BaseConsumo();
				
/*				for (int i = 0; i < operacionesList.size(); i++) {
					if(i > 0) {
						if(operacionesList.get(i).getIdPersona().equals(operacionesList.get(i-1).getIdPersona())){
							if(operacionesList.get(i-1).getInformacionSic() != null) {
								operacionesList.get(i).setAntiguedadSICS(operacionesList.get(i-1).getAntiguedadSICS());
								operacionesList.get(i).setInformacionSic(operacionesList.get(i-1).getInformacionSic());
								operacionesList.get(i).setMesesSICS(operacionesList.get(i-1).getMesesSICS());
								operacionesList.get(i).setMontoPagarSICS(operacionesList.get(i-1).getMontoPagarSICS());
								operacionesList.get(i).setFechaCreacion(operacionesList.get(i).getFechaCreacion());								
							}else {
								operacionesList.get(i-1).setAntiguedadSICS(operacionesList.get(i).getAntiguedadSICS());
								operacionesList.get(i-1).setInformacionSic(operacionesList.get(i).getInformacionSic());
								operacionesList.get(i-1).setMesesSICS(operacionesList.get(i).getMesesSICS());
								operacionesList.get(i-1).setMontoPagarSICS(operacionesList.get(i).getMontoPagarSICS());
								operacionesList.get(i-1).setFechaCreacion(operacionesList.get(i).getFechaCreacion());								
							}

						}
						if(operacionesList.get(i).getNumeroContrato().equals(42505049055L)) {
							System.out.println("PRUEBA REESTRUCTURA"); 
						}
						if(operacionesList.get(i).getNumeroContrato().toString().substring(0, 1).equals("4")) {
							System.out.println("Consultar histórico");
							operaciones = (finanmadrid.persistencia.pojo.Operaciones) findById(operacionesList.get(i).getIdOper(), Operaciones.class);
							FmatFtRelReestructurados reestr = new FmatFtRelReestructurados();
							reestr = (FmatFtRelReestructurados) findUniqueByProperty("prospectoOperaciones.idProsOper", operaciones.getProspectoOperaciones().getIdProsOper(), FmatFtRelReestructurados.class);
							SqlEPRCHistoricos historico = consultasEPRCConsumoManejador.consultarHistoricosReestructuras(idPeriodo, reestr.getOperaciones().getIdOper());
							if(operacionesList.get(i).getT3Exigible().equals(0.0) && operacionesList.get(i).getT2Exigible().equals(0.0) && operacionesList.get(i).getT1Exigible().equals(0.0) && operacionesList.get(i).getT0Exigible().equals(0.0)) {
								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
								operacionesList.get(i).setT3Pago(historico.getT3Pago());
								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
								operacionesList.get(i).setT2Exigible(historico.getT2Exigible());
								operacionesList.get(i).setT2ExigibleMasPendiente(historico.getT2ExigibleMasPendiente());
								operacionesList.get(i).setT2Pago(historico.getT2Pago());
								operacionesList.get(i).setT2Pendiente(historico.getT2Pendiente());
								operacionesList.get(i).setT2VolPago(historico.getT2VolPago());
								operacionesList.get(i).setT1Exigible(historico.getT1Exigible());
								operacionesList.get(i).setT1ExigibleMasPendiente(historico.getT1ExigibleMasPendiente());
								operacionesList.get(i).setT1Pago(historico.getT1Pago());
								operacionesList.get(i).setT1Pendiente(historico.getT1Pendiente());
								operacionesList.get(i).setT1VolPago(historico.getT1VolPago());
								operacionesList.get(i).setT0Exigible(historico.getT0Exigible());
								operacionesList.get(i).setT0ExigibleMasPendiente(historico.getT0ExigibleMasPendiente());
								operacionesList.get(i).setT0Pago(historico.getT0Pago());
								operacionesList.get(i).setT0Pendiente(historico.getT0Pendiente());
								operacionesList.get(i).setT0VolPago(historico.getT0VolPago());
							}							
							else if(operacionesList.get(i).getT3Exigible().equals(0.0) && operacionesList.get(i).getT2Exigible().equals(0.0) && operacionesList.get(i).getT1Exigible().equals(0.0) && !operacionesList.get(i).getT0Exigible().equals(0.0)) {
								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
								operacionesList.get(i).setT3Pago(historico.getT3Pago());
								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
								operacionesList.get(i).setT2Exigible(historico.getT2Exigible());
								operacionesList.get(i).setT2ExigibleMasPendiente(historico.getT2ExigibleMasPendiente());
								operacionesList.get(i).setT2Pago(historico.getT2Pago());
								operacionesList.get(i).setT2Pendiente(historico.getT2Pendiente());
								operacionesList.get(i).setT2VolPago(historico.getT2VolPago());
								operacionesList.get(i).setT1Exigible(historico.getT1Exigible());
								operacionesList.get(i).setT1ExigibleMasPendiente(historico.getT1ExigibleMasPendiente());
								operacionesList.get(i).setT1Pago(historico.getT1Pago());
								operacionesList.get(i).setT1Pendiente(historico.getT1Pendiente());
								operacionesList.get(i).setT1VolPago(historico.getT1VolPago());
							}
							else if(operacionesList.get(i).getT3Exigible().equals(0.0) && operacionesList.get(i).getT2Exigible().equals(0.0) && !operacionesList.get(i).getT1Exigible().equals(0.0) && !operacionesList.get(i).getT0Exigible().equals(0.0)) {
								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
								operacionesList.get(i).setT3Pago(historico.getT3Pago());
								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
								operacionesList.get(i).setT2Exigible(historico.getT2Exigible());
								operacionesList.get(i).setT2ExigibleMasPendiente(historico.getT2ExigibleMasPendiente());
								operacionesList.get(i).setT2Pago(historico.getT2Pago());
								operacionesList.get(i).setT2Pendiente(historico.getT2Pendiente());
								operacionesList.get(i).setT2VolPago(historico.getT2VolPago());
							}
							else if(operacionesList.get(i).getT3Exigible().equals(0.0) && !operacionesList.get(i).getT2Exigible().equals(0.0) && !operacionesList.get(i).getT1Exigible().equals(0.0) && !operacionesList.get(i).getT0Exigible().equals(0.0)) {
								operacionesList.get(i).setT3Exigible(historico.getT3Exigible());
								operacionesList.get(i).setT3ExigibleMasPendiente(historico.getT3ExigibleMasPendiente());
								operacionesList.get(i).setT3Pago(historico.getT3Pago());
								operacionesList.get(i).setT3Pendiente(historico.getT3Pendiente());
								operacionesList.get(i).setT3VolPago(historico.getT3VolPago());
							}
							
						}
					}
				}
				
//				for (SqlEPRCm2017BaseConsumo sqlEPRCm2017BaseConsumo : operacionesList) {
//					if(sqlEPRCm2017BaseConsumo.getIdPersona().equals(242311L) || sqlEPRCm2017BaseConsumo.getIdPersona().equals(247211L)) {
//						System.out.println("ENTRE Y TENGO QUE GUARDAR CAMBIOS");
//						
//					}
//				}*/
				
				ProcesadorLote.procesar(this, operacionesList, fechaPeriodoConta, idUsuario, idPropietario);
				
			}
			
			else if(idPropietario.equals(5L)) {

				eprcConsumoManejador.eliminarEPRCmPp2017(idPeriodo);
				
				VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperty("idPeriodo", idPeriodo, VwFechaPeriodoConta.class);
				List<SqlEPRCm2017BaseConsumo> operacionesList = consultasEPRCConsumoManejador.consultarBaseCalculomPp2017(idPeriodo);
				
				ProcesadorLote.procesar(this, operacionesList, fechaPeriodoConta, idUsuario, idPropietario);
				
			}			
			
			else{
				eprcConsumoManejador.eliminarEPRCmCi2017(idPeriodo);
				
				VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperty("idPeriodo", idPeriodo, VwFechaPeriodoConta.class);
				List<SqlEPRCm2017BaseConsumo> operacionesList = consultasEPRCConsumoManejador.consultarBaseCalculomCi2017(idPeriodo);
				
				ProcesadorLote.procesar(this, operacionesList, fechaPeriodoConta, idUsuario, idPropietario);
			}
			
			/*eprcConsumoManejador.eliminarEPRCm2017(idPeriodo);
			
			VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperty("idPeriodo", idPeriodo, VwFechaPeriodoConta.class);
			List<SqlEPRCm2017BaseConsumo> operacionesList = consultasEPRCConsumoManejador.consultarBaseCalculom2017(idPeriodo); 
			
			ProcesadorLote.procesar(this, operacionesList, fechaPeriodoConta,idUsuario);*/
			
			tiempo.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al eliminar o consultar datos de la EPRC Consumo");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see org.fmm.archivos.batch.LoteableService#procesarObjecto(java.lang.Long, java.lang.Object[])
	 */
	@Override
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException {
		try {
			SqlEPRCm2017BaseConsumo infoBaseEprc = (SqlEPRCm2017BaseConsumo) param[0];
			VwFechaPeriodoConta periodo = (VwFechaPeriodoConta) param[1];
			Long idUsuario = (Long) param[2];
			Long idPropietario = (Long) param[3];
			
			if(idPropietario.equals(1L)){
				eprcConsumoManejador.guardarEPRCm2017(periodo, infoBaseEprc, idUsuario);
			}else if(idPropietario.equals(4L)) {
				eprcConsumoManejador.guardarEPRCmBc2017(periodo, infoBaseEprc, idUsuario);
			}else if(idPropietario.equals(3L)) {
				eprcConsumoManejador.guardarEPRCmBcci2017(periodo, infoBaseEprc, idUsuario);
			}else if(idPropietario.equals(5L)) {
				//TODO Guardado EPRC Prestamo Personal
				eprcConsumoManejador.guardarEPRCmPp2017(periodo, infoBaseEprc, idUsuario);
			}else{
				eprcConsumoManejador.guardarEPRCmCi2017(periodo, infoBaseEprc, idUsuario);
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
		
	}

	public void setEprcConsumoManejador(EPRCConsumoService eprcConsumoManejador) {
		this.eprcConsumoManejador = eprcConsumoManejador;
	}

	public void setConsultasEPRCConsumoManejador(ConsultasEPRCConsumoService consultasEPRCConsumoManejador) {
		this.consultasEPRCConsumoManejador = consultasEPRCConsumoManejador;
	}

}
