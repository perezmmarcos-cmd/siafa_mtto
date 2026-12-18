package finanmadrid.dominio.amortizador;

import java.util.Date;
import java.util.List;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.operacionesFinanmadrid.TarifaService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.filters.autorizaciones.solicitudesAnteriores.ConsultaAmortizacionesTodoSqlFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlConsultaAmortizaciones;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 * 
 */
@Aspect
public class AmortizacionModificacionesAOP {
	
	private AmortizacionService amortizacionManejador;
	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	private BitacoraAmortizacionesService bitacoraAmortizacionesManejador; 
	private TarifaService tarifaManejador;
	protected FilterService filterService;

	/**
	 * 
	 * El idOper es un parametro escencial para el registro de la bitacorsia y necesariamente tendra que ser ubicacion como 1er parametro para que este aspecto funcione correctamente. 
	 * 
	 * @param jp
	 * @return
	 * @throws Throwable
	 */
	@SuppressWarnings("unchecked")
	@Around("execution(* finanmadrid.dominio.cobros.ReduccionCapitalService.guardarCobroReduccionCapital(..)) "
			+ " || execution(* finanmadrid.dominio.amortizador.IncrementosService.guardarIncremento(..)) "
			+ " || execution(* finanmadrid.dominio.cobros.Liquidacion2Service.guardarCobroLiquidacionAnticipada(..)) ")
	public Object registrarCambio(ProceedingJoinPoint jp) throws Throwable {
		
		Object[] args = jp.getArgs();
		
		Long idUsuario = obtenerIdUsuario(args);
		Long idOper =  obtenerOperacion(args);
		Date fechaCobro = obtenerFechaCobro(args);
		Long primerReciboApagar = obtenerReciboHistorico(args);
		Long tipoSeguro = obtenerTipoSeguro(args);
		Long idNivelada = obtenerIdNivelada(args);
		
		Double mensualidadAnterior = amortizacionManejador.obtenerMensualidadActual(idOper);
		
		if(tipoSeguro != null) {
			if(TipoSeguro.AUTO.getId().equals(tipoSeguro)) {
				if(consultasAmortizacionesManejador.consultarFechaNiveladoParametro(idOper,TipoSeguro.AUTO,idNivelada) != null) {
					fechaCobro = consultasAmortizacionesManejador.consultarFechaNiveladoParametro(idOper,TipoSeguro.AUTO,idNivelada);
				}
				
			}else if(TipoSeguro.VIDA.getId().equals(tipoSeguro)) {
				if(consultasAmortizacionesManejador.consultarFechaNiveladoParametro(idOper,TipoSeguro.VIDA,idNivelada) != null) {
					fechaCobro = consultasAmortizacionesManejador.consultarFechaNiveladoParametro(idOper,TipoSeguro.VIDA,idNivelada);	
				}
			}
		}
		
		List<SqlRecibo> reciosNoExigibleList = consultasAmortizacionesManejador.consultarNoExigiblesSinCobro(idOper, fechaCobro);
			
		ConsultaAmortizacionesTodoSqlFilter sqlfilter = new ConsultaAmortizacionesTodoSqlFilter(idOper);
		List<SqlConsultaAmortizaciones> listaAmortizacionAnterior = (List<SqlConsultaAmortizaciones>) filterService.findBySqlFilter(sqlfilter);
		Double comisionAnterior =0.0;	
		Double interesAnterior = 0.0;
		if (!reciosNoExigibleList.isEmpty()) {
			if(!listaAmortizacionAnterior.isEmpty()){
				for (SqlConsultaAmortizaciones element : listaAmortizacionAnterior) {
					if(reciosNoExigibleList.get(0).getNumeroRecibo().equals(element.getNumeroRecibo())){

								interesAnterior = element.getCobroInteres();
								comisionAnterior =tarifaManejador.consultarComisionXRecibo(idOper,reciosNoExigibleList.get(0).getNumeroRecibo());
								break;

					}
				}
			}
		}
		
		///////////////////////////////////////////////////exclusivo contingencia con nivelado
		Long numeroReciboModificaNiveladoContinge = null;
		
		if(tipoSeguro != null) {
			if(TipoSeguro.AUTO.getId().equals(tipoSeguro)) {
				numeroReciboModificaNiveladoContinge = consultasAmortizacionesManejador.consultarPrimerReciboSegurosSinRenovarEnCeros(idOper,TipoSeguro.AUTO,idNivelada);
			}else if(TipoSeguro.VIDA.getId().equals(tipoSeguro)) {
				numeroReciboModificaNiveladoContinge = consultasAmortizacionesManejador.consultarPrimerReciboSegurosSinRenovarEnCeros(idOper,TipoSeguro.VIDA,idNivelada);
			}
		}
		///////////////////////////////////////////////////
		
		
		Object value = jp.proceed(args);
		
		if (!reciosNoExigibleList.isEmpty()) {
			SqlRecibo reciboPivote = reciosNoExigibleList.get(0);

			Double comisionTotal = 0.0;
			
			if(tarifaManejador.consultaReestrucuras(idOper)){
				comisionTotal = tarifaManejador.guardarReestructuraPrevia(idOper, reciboPivote.getNumeroRecibo(),fechaCobro,interesAnterior,primerReciboApagar);

			}else{
				if(tarifaManejador.consultaCovidOcarencia(idOper)){
					comisionTotal = tarifaManejador.guardarCovidReCalculoPrevia(idOper, reciboPivote.getNumeroRecibo(),fechaCobro,interesAnterior,primerReciboApagar);
				}else{
					comisionTotal = tarifaManejador.guardarComisionInteresReCalculoPrevia(idOper, reciboPivote.getNumeroRecibo(),fechaCobro,interesAnterior,primerReciboApagar);
				}				
			}

			///////////////////////////////////////////////////exclusivo contingencia con nivelado
			if(numeroReciboModificaNiveladoContinge != null) {
				reciboPivote.setNumeroRecibo(numeroReciboModificaNiveladoContinge);
			}
			///////////////////////////////////////////////////
			
			bitacoraAmortizacionesManejador.
			guardarBitacora(		  
					  idOper
					, fechaCobro
					//recibo pivote
					, reciboPivote.getNumeroRecibo()
					//recibos no exigibles
					, (long) reciosNoExigibleList.size()
					, mensualidadAnterior
					, idUsuario
					, comisionTotal
					, comisionAnterior,primerReciboApagar);
			FmatfTBitAmortizaModifica bita = tarifaManejador.consultaBitacoraAmortiza(idOper, reciboPivote.getNumeroRecibo());
			
			tarifaManejador.guardarComisionInteresReCalculo(idOper, reciboPivote.getNumeroRecibo(), bita.getIdBitacora(),fechaCobro,interesAnterior,primerReciboApagar);
			tarifaManejador.guardarCovidReCalculo(idOper, reciboPivote.getNumeroRecibo(), bita.getIdBitacora(),fechaCobro,interesAnterior,primerReciboApagar);
			tarifaManejador.guardarReestructuraCalculo(idOper, reciboPivote.getNumeroRecibo(), bita.getIdBitacora(),fechaCobro,interesAnterior,primerReciboApagar);

		}

		return value;
	}
	
	
	private Long obtenerReciboHistorico(Object[] args) {
		Long idRecibo = (Long) args[2];
		return idRecibo;
	}
	
	private Long obtenerTipoSeguro(Object[] args) {
		Long idRecibo = (Long) args[1];
		return idRecibo;
	}
	
	private Long obtenerIdNivelada(Object[] args) {
		Long idRecibo = SiafaConstantes.CERO_LONG;
		if (args[5] instanceof Long) {
			idRecibo = (Long) args[5];
		}
		return idRecibo;
	}
	
	/**
	 * Obtiene fecha de cobro de los parametros incluidos en la firma del metodo
	 * 
	 * @param args
	 * @return
	 */
	private Date obtenerFechaCobro(Object[] args) {
		Date fechaCobro = new Date();
		for (Object object : args) {
			 if (object instanceof DetCobros) {
				fechaCobro = ((DetCobros) object).getCobros().getFechaCobro();
				break;
			} 
		}
		return fechaCobro;
	}
	
	/**
	 * Obtiene idOper de los parametros incluidos en la firma del metodo
	 * 
	 * @param args
	 * @return
	 */
	private Long obtenerOperacion(Object[] args) {
		Long idOper = (Long) args[0];
		
		for (Object object : args) {
			 if (object instanceof Operaciones) {
				 idOper = ((Operaciones) object).getIdOper(); 
				break;
			} 
		}
		return idOper;
	}
	
	/**
	 * Regresa el identificador del usuario que registro la operacion
	 * 
	 * @param args
	 * @return
	 */
	private Long obtenerIdUsuario(Object[] args) {
		Long idUsuario = null;
		for (Object object : args) {
			if (object instanceof BaseForm) {
				BaseForm forma = (BaseForm) object;
				if (forma.getIdUsr() != null) {
					idUsuario = forma.getIdUsr();
					break;
				}
			} else if (object instanceof CatUsuarios) {
				idUsuario = ((CatUsuarios) object).getIdUsuario(); 
				break;
			} 
		}
		return idUsuario;
	}
	

	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}

	public void setConsultasAmortizacionesManejador(ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setBitacoraAmortizacionesManejador(BitacoraAmortizacionesService bitacoraAmortizacionesManejador) {
		this.bitacoraAmortizacionesManejador = bitacoraAmortizacionesManejador;
	}

	public void setTarifaManejador(TarifaService tarifaManejador) {
		this.tarifaManejador = tarifaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}