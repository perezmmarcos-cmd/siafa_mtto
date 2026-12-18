package finanmadrid.dominio.regulatorios.eprc.comercial;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.batch.LoteableService;
import org.fmm.archivos.batch.ProcesadorLote;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class BatchEPRCComercialManejador extends SiafaManejador implements BatchEPRCComercialService, LoteableService  {
	private static Log log = LogFactory.getLog(BatchEPRCComercialManejador.class);
	
	private EPRCComercialService eprcComercialManejador;
	private ConsultasEPRCComercialService consultasEPRCComercialManejador; 
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.BatchEPRCService#generarCalculoEPRCConsumo()
	 */
	@Override
	public void generarCalculoEPRC(final Long idPropietario, final Long idPeriodo) throws FinanMadridException {
		log.debug("Procesando caclculo batch ERPC Comercial...");
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CALCULO EPRC COMERCIAL ","GUARDAR");

			if(idPropietario.equals(1L)){
				VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperty("idPeriodo", idPeriodo, VwFechaPeriodoConta.class);
				
				eprcComercialManejador.eliminarEPRCm2014(idPeriodo);
				List<SqlEPRCBaseComercial> operacionesList = consultasEPRCComercialManejador.consultarBaseCalculoComercial(idPeriodo);
				
				ProcesadorLote.procesar(this, operacionesList, fechaPeriodoConta, idPropietario);				
			}else if(idPropietario.equals(2L)){
				
				VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperty("idPeriodo", idPeriodo, VwFechaPeriodoConta.class);
				
				eprcComercialManejador.eliminarEPRCmCi2014(idPeriodo);
				List<SqlEPRCBaseComercial> operacionesList = consultasEPRCComercialManejador.consultarBaseCalculoComercialCi(idPeriodo);
				
				ProcesadorLote.procesar(this, operacionesList, fechaPeriodoConta, idPropietario);
				
			}else if(idPropietario.equals(3L)){
				
				VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperty("idPeriodo", idPeriodo, VwFechaPeriodoConta.class);
				
				eprcComercialManejador.eliminarEPRCmIpanFn2014(idPeriodo);
				List<SqlEPRCBaseComercial> operacionesList = consultasEPRCComercialManejador.consultarBaseCalculoComercialIpanFn(idPeriodo);
				
				ProcesadorLote.procesar(this, operacionesList, fechaPeriodoConta, idPropietario);
				
			}else if(idPropietario.equals(4L)){
				
				VwFechaPeriodoConta fechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperty("idPeriodo", idPeriodo, VwFechaPeriodoConta.class);
				
				eprcComercialManejador.eliminarEPRCmIpanCi2014(idPeriodo);
				List<SqlEPRCBaseComercial> operacionesList = consultasEPRCComercialManejador.consultarBaseCalculoComercialIpanCi(idPeriodo);
				
				ProcesadorLote.procesar(this, operacionesList, fechaPeriodoConta, idPropietario);
				
			}
			
			
			

			
			tiempo.imprimir();
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see org.fmm.archivos.batch.LoteableService#procesarObjecto(java.lang.Long, java.lang.Object[])
	 */
	@Override
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException {
		try {
			SqlEPRCBaseComercial baseComercial = (SqlEPRCBaseComercial) param[0];
			VwFechaPeriodoConta periodo = (VwFechaPeriodoConta) param[1];
			Long idPropietario = (Long) param[2];
			
			if(idPropietario.equals(1L)){
				eprcComercialManejador.guardarEPRCm2014(periodo.getIdPeriodo(), periodo.getFechaFin(), consecutivo, baseComercial);
			}else if (idPropietario.equals(2L)){
				eprcComercialManejador.guardarEPRCCim2014(periodo.getIdPeriodo(), periodo.getFechaFin(), consecutivo, baseComercial);
			}else if(idPropietario.equals(3L)){
				eprcComercialManejador.guardarEPRCIpafm2014(periodo.getIdPeriodo(), periodo.getFechaFin(), consecutivo, baseComercial);
			}else if(idPropietario.equals(4L)) {
				eprcComercialManejador.guardarEPRCIpacm2014(periodo.getIdPeriodo(), periodo.getFechaFin(), consecutivo, baseComercial);
			}
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al procesar generacion de detalle en tablas de amortizacion.");
		}
		
	}

	public void setEprcComercialManejador(EPRCComercialService eprcComercialManejador) {
		this.eprcComercialManejador = eprcComercialManejador;
	}

	public void setConsultasEPRCComercialManejador(ConsultasEPRCComercialService consultasEPRCComercialManejador) {
		this.consultasEPRCComercialManejador = consultasEPRCComercialManejador;
	}

}
