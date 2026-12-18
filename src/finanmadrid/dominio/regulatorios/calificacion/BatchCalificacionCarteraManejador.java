package finanmadrid.dominio.regulatorios.calificacion;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.batch.LoteableService;
import org.fmm.archivos.batch.ProcesadorLote;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.regulatorios.eprc.comercial.ConsultasEPRCComercialService;
import finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo2017;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class BatchCalificacionCarteraManejador extends SiafaManejador implements BatchCalificacionCarteraService, LoteableService  {
	private static Log log = LogFactory.getLog(BatchCalificacionCarteraManejador.class);
	
	private CalificacionCarteraService calificacionCarteraManejador;
	private ConsultasEPRCConsumoService consultasEPRCConsumoManejador;
	private ConsultasEPRCComercialService consultasEPRCComercialManejador; 
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.BatchEPRCService#generarCalculoEPRCConsumo()
	 */
	@Override
	public void generarCalificacionCartera(final Long idPeriodo, final Long idTipoCartera, final Long idUsuario, final Long idPropietario) throws FinanMadridException {
		log.debug("Procesando generación de detalle...");
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CALIFICACION CARTERA ","GUARDAR"); 
			
			calificacionCarteraManejador.eliminarCalificacionCartera(idPeriodo, idTipoCartera, idPropietario);
			
			if (TipoCartera.CONSUMO.getId().equals(idTipoCartera)) {
				
				if(idPropietario.equals(43L) || idPropietario.equals(44L) || idPropietario.equals(41L) || idPropietario.equals(42L)) {
					List<SqlEPRCConsumo2017> eprcConsumoList = consultasEPRCConsumoManejador.consultaEPRCCm2017(idPeriodo, idPropietario);
					ProcesadorLote.procesar(this, eprcConsumoList, idPeriodo,idTipoCartera,idUsuario);
				}else {
					List<SqlEPRCConsumo2017> eprcConsumoList = consultasEPRCConsumoManejador.consultaEPRCCm2017Bc(idPeriodo);
					ProcesadorLote.procesar(this, eprcConsumoList, idPeriodo,idTipoCartera,idUsuario);
				}
				

				
			} else if (TipoCartera.COMERCIAL.getId().equals(idTipoCartera)) {
				List<SqlEPRCComercial> eprcComercialList = consultasEPRCComercialManejador.consultaEPRCCComercial(idPeriodo);
				ProcesadorLote.procesar(this, eprcComercialList, idPeriodo,idTipoCartera,idUsuario);
			}
			
			tiempo.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see org.fmm.archivos.batch.LoteableService#procesarObjecto(java.lang.Long, java.lang.Object[])
	 */
	@Override
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException {
		try {
			
			Long idPeriodo = (Long) param[1];
			Long idTipoCartera = (Long) param[2];
			Long idUsuario = (Long) param[3];
			
			Long idOper = null;
			Double capitalValor = null;
			Double interesesDevengados = null; 
			Double importeReserva = null;
			Double reserva = null;
			Long idPropietario = null;
			
			if (TipoCartera.CONSUMO.getId().equals(idTipoCartera)) {
				SqlEPRCConsumo2017 sqlEPRCConsumo = (SqlEPRCConsumo2017) param[0];
				idOper = sqlEPRCConsumo.getIdOper();
				
				if (idOper.equals(27852L) ){
					System.out.println("");
				}
				capitalValor = sqlEPRCConsumo.getSaldoCapital();
				interesesDevengados = sqlEPRCConsumo.getInteresesDev(); 
				importeReserva = sqlEPRCConsumo.getMontoReserva();
				
				if(sqlEPRCConsumo.getIdPropietario().equals("FINANMADRID")) {
					idPropietario = 1L;
				}else if(sqlEPRCConsumo.getIdPropietario().equals("CI-Bancoppel-082025")) {
					idPropietario = 39L;
				}else if(sqlEPRCConsumo.getIdPropietario().equals("FMM-Bancoppel-082025")) {
					idPropietario = 40L;
				}else if(sqlEPRCConsumo.getIdPropietario().equals("CI_IPANEMA _102025")) {
					idPropietario = 41L;
				}else if(sqlEPRCConsumo.getIdPropietario().equals("FMM_IPANEMA_102025")) {
					idPropietario = 42L;
				}else {
					idPropietario = 2L;
				}
				
				
				reserva = 0.0;
				if (sqlEPRCConsumo.getReserva() != null){
					reserva = sqlEPRCConsumo.getReserva().doubleValue();	
				}
				
				
			} else if (TipoCartera.COMERCIAL.getId().equals(idTipoCartera)) {
				SqlEPRCComercial sqlEPRCComercial = (SqlEPRCComercial) param[0];
				idOper = sqlEPRCComercial.getIdOper();
				capitalValor = sqlEPRCComercial.getSaldoCapital();				
				interesesDevengados = sqlEPRCComercial.getSaldoInteres(); 
				importeReserva = sqlEPRCComercial.getMontoReserva();
				idPropietario = 1L;
				if (sqlEPRCComercial.getReserva() != null && sqlEPRCComercial.getReserva() > 0.0) {
					reserva = sqlEPRCComercial.getReserva().doubleValue();
				}
			}
			
			calificacionCarteraManejador.guardarCalificacionCartera(idTipoCartera, idOper, idPeriodo, capitalValor, interesesDevengados, importeReserva, reserva, idUsuario, idPropietario);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
		
	}

	public void setCalificacionCarteraManejador(CalificacionCarteraService calificacionCarteraManejador) {
		this.calificacionCarteraManejador = calificacionCarteraManejador;
	}

	public void setConsultasEPRCConsumoManejador(ConsultasEPRCConsumoService consultasEPRCConsumoManejador) {
		this.consultasEPRCConsumoManejador = consultasEPRCConsumoManejador;
	}

	public void setConsultasEPRCComercialManejador(ConsultasEPRCComercialService consultasEPRCComercialManejador) {
		this.consultasEPRCComercialManejador = consultasEPRCComercialManejador;
	}

}
