package finanmadrid.actions.procesos.renovacionSeguros;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService;
import finanmadrid.dominio.seguros.ConstantesSeguros;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoRenovacion;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.renovacionSeguros.RenovacionSegurosNiveladaForm;
import finanmadrid.persistencia.filters.procesos.renovaciones.ContratosNiveladosResidualesSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlConsultaRangosNivelada;
import finanmadrid.persistencia.pojo.SqlContratosNiveladosResiduales;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;
import finanmadrid.persistencia.servicios.FilterService;

public class RenovacionSegurosNiveladaAction extends SiafaBaseAction{
	private static Log log = LogFactory.getLog(RenovacionSegurosNiveladaAction.class);
	
	private RenovacionesSegurosService renovacionesSegurosManejador;
	private ArchivosService archivosManejador;
	private FilterService filterService;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		RenovacionSegurosNiveladaForm forma = (RenovacionSegurosNiveladaForm) baseForm;
		log.info(forma.getUser().getUsuario()+": RenovacionSegurosNiveladaAction...");
		
		if (forma.getOp() != null) { 

			if("consultaContrato".equals(forma.getOp())) {

				Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "numeroContrato like ? ","%"+forma.getNumeroContrato().trim()+"%");
				
				if(operaciones != null) {
					
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
					if(prospectoOperaciones.getCatStatusOperacion() != null) {
						forma.setEstatus("ESTATUS: "+prospectoOperaciones.getCatStatusOperacion().getDescripcion());
					}
					
					forma.setIdOper(operaciones.getIdOper());
					forma.setIdProsOper(operaciones.getProspectoOperaciones().getIdProsOper());
					forma.setFechaFirma("FECHA FIRMA: "+Parser.shDate(operaciones.getFechaFirma()));

					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
					ResidenciaMovtosCotizacion residenciaMovtosCotizacionInterno = (ResidenciaMovtosCotizacion) siafaManejador.findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio = "+AccesoriosFinanciados.SEGURO_AUTO.getIdAcc()+"  and catFormaLiquidacion.idFormaLiquidacion = 2  and id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					if(residenciaMovtosCotizacionInterno != null) {
						forma.setContado("EL CONTRATO TIENE SEGURO DE AUTO CONTADO EN LA COTIZACION");
					}
					
					VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
					
					if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
						forma.setTipoPesona("TIPO PERSONA:  "+TipoPersona.FISICA.getDescripcion());
					}else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())) {
						forma.setTipoPesona("TIPO PERSONA:  "+TipoPersona.MORAL.getDescripcion());
					}
					
					Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+operaciones.getIdOper());
					FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", operaciones.getIdOper(),idContingencia.shortValue());
					if(fmatfTContingenciaDetalle != null) {
						forma.setDeterminaContingencia("CONTRATO_CON_CONTINGENCIA");
						
					}
					
					
					List<SqlConsultaRangosNivelada>  lista = renovacionesSegurosManejador.consultaRangosRenovacionNiveladaContrato(forma.getNumeroContrato().trim());
					forma.setListaContrato(lista);
					FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) siafaManejador.findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ?  ", operaciones.getProspectoOperaciones().getIdProsOper());
					
					if(fmatftMensualidadNivelada != null) {
						
						if(fmatftMensualidadNivelada.getModoAutomaticoVida()!= null) {
							if(SiafaConstantes.NO_ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoVida())) {
								forma.setLeyendaModoAutomaticoVida("MODO MANUAL");
							}else if(SiafaConstantes.ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoVida())) {
								forma.setLeyendaModoAutomaticoVida("MODO AUTOMATICO ACTIVADO");
							}
						}
						
						if(fmatftMensualidadNivelada.getModoAutomaticoAuto()!= null) {
							if(SiafaConstantes.NO_ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoAuto())) {
								forma.setLeyendaModoAutomaticoAuto("MODO MANUAL");
							}else if(SiafaConstantes.ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoAuto())) {
								forma.setLeyendaModoAutomaticoAuto("MODO AUTOMATICO ACTIVADO");
							}
						}
						
					}else {
						forma.setMensajeExito("No es un contrato nivelado");
					}
					
				}else {
					
					forma.setMensajeExito("No se encontro el contrato");
				}
				
				
			}	
			
			if("exportarResidualesVida".equals(forma.getOp())) {

				ContratosNiveladosResidualesSqlFilter  filterVida =new ContratosNiveladosResidualesSqlFilter(TipoSeguro.VIDA);
				@SuppressWarnings("unchecked")
				List <SqlContratosNiveladosResiduales> listaVida = (List <SqlContratosNiveladosResiduales>) filterService.findBySqlFilter(filterVida);
				
				if(!listaVida.isEmpty()) {
					response.setHeader("Content-Disposition", "attachment; filename=" + "nivelados_vida_remanentes.csv");
					response.setContentType("text/plain");//application/CSV
					PrintWriter out = response.getWriter();
					out.println("NUMERO_CONTRATO,FECHA_VENCIMIENTO_INICIO_RANGO,FECHA_VENCIMIENTO_FINAL_RANGO,RECIBO_INICIAL,RECIBO_FINAL,PLAZO_REMANANTE,FECHA_VENCIMIENTO_TABLA");				
					for (SqlContratosNiveladosResiduales element : listaVida) {
							out.println(mkRegisterResiduales(element));
					}
					out.close();
				}else {
					forma.setMensajeExito("No hay registros");
				}
						
			}	
			
			if("exportarResidualesAuto".equals(forma.getOp())) {

				ContratosNiveladosResidualesSqlFilter  filterAuto =new ContratosNiveladosResidualesSqlFilter(TipoSeguro.AUTO);
				@SuppressWarnings("unchecked")
				List <SqlContratosNiveladosResiduales> listaAuto = (List <SqlContratosNiveladosResiduales>) filterService.findBySqlFilter(filterAuto);
				
				if(!listaAuto.isEmpty()) {
					response.setHeader("Content-Disposition", "attachment; filename=" + "nivelados_auto_remanentes.csv");
					response.setContentType("text/plain");//application/CSV
					PrintWriter out = response.getWriter();
					out.println("NUMERO_CONTRATO,FECHA_VENCIMIENTO_INICIO_RANGO,FECHA_VENCIMIENTO_FINAL_RANGO,RECIBO_INICIAL,RECIBO_FINAL,PLAZO_REMANANTE,FECHA_VENCIMIENTO_TABLA");				
					for (SqlContratosNiveladosResiduales element : listaAuto) {
							out.println(mkRegisterResiduales(element));
					}
					out.close();					
				}else {
					forma.setMensajeExito("No hay registros");
				}
						
			}	
			
			if("renovacionIndividualVidaRetro".equals(forma.getOp())) {
				
				List<SqlConsultaRangosNivelada> listaRetroactivosVidaRegistroIndividual = new ArrayList<SqlConsultaRangosNivelada>();
				for (SqlConsultaRangosNivelada element : forma.getListaRetroactivosVida()) {
					if(forma.getIdNiveladaRangos().equals(element.getIdNiveladaRangos())) {
						SqlConsultaRangosNivelada sqlConsultaRangosNivelada = new SqlConsultaRangosNivelada();
						sqlConsultaRangosNivelada = element;
						listaRetroactivosVidaRegistroIndividual.add(sqlConsultaRangosNivelada);
					}
				}
				if(!listaRetroactivosVidaRegistroIndividual.isEmpty()) {
					renovacionesSegurosManejador.ejecutarRenovacionNiveladaVida(forma.getIdOper(),forma.getIdNiveladaRangos(),listaRetroactivosVidaRegistroIndividual,TipoRenovacion.RETRO);
				}
				forma.setMensajeExito("La renovacion nivelada individual para vida a terminado, FAVOR DE REVISAR SECCION D Bitacora...");
			}		
			
			if("renovacionIndividualAutoRetro".equals(forma.getOp())) {
				
				List<SqlConsultaRangosNivelada> listaRetroactivosAutoRegistroIndividual = new ArrayList<SqlConsultaRangosNivelada>();
				for (SqlConsultaRangosNivelada element : forma.getListaRetroactivosAuto()) {
					if(forma.getIdNiveladaRangos().equals(element.getIdNiveladaRangos())) {
						SqlConsultaRangosNivelada sqlConsultaRangosNivelada = new SqlConsultaRangosNivelada();
						sqlConsultaRangosNivelada = element;
						listaRetroactivosAutoRegistroIndividual.add(sqlConsultaRangosNivelada);
					}
				}
				if(!listaRetroactivosAutoRegistroIndividual.isEmpty()) {
					renovacionesSegurosManejador.ejecutarRenovacionNiveladaAuto(forma.getIdOper(),forma.getIdNiveladaRangos(),listaRetroactivosAutoRegistroIndividual,TipoRenovacion.RETRO);
				}
				forma.setMensajeExito("La renovacion nivelada individual para auto a terminado, FAVOR DE REVISAR SECCION D Bitacora...");
			}	
			
			
			if("renovacionIndividualVidaNormal".equals(forma.getOp())) {
				
				List<SqlConsultaRangosNivelada> listaCandidatosVidaRegistroIndividual = new ArrayList<SqlConsultaRangosNivelada>();
				for (SqlConsultaRangosNivelada element : forma.getListaCandidatosVida()) {
					if(forma.getIdNiveladaRangos().equals(element.getIdNiveladaRangos())) {
						SqlConsultaRangosNivelada sqlConsultaRangosNivelada = new SqlConsultaRangosNivelada();
						sqlConsultaRangosNivelada = element;
						listaCandidatosVidaRegistroIndividual.add(sqlConsultaRangosNivelada);
					}
				}
				if(!listaCandidatosVidaRegistroIndividual.isEmpty()) {
					renovacionesSegurosManejador.ejecutarRenovacionNiveladaVida(forma.getIdOper(),forma.getIdNiveladaRangos(),listaCandidatosVidaRegistroIndividual,TipoRenovacion.NORMAL);
				}
				forma.setMensajeExito("La renovacion nivelada individual para vida a terminado, FAVOR DE REVISAR SECCION D Bitacora...");
			}		
			
			if("renovacionIndividualAutoNormal".equals(forma.getOp())) {
				
				List<SqlConsultaRangosNivelada> listaCandidatosAutoRegistroIndividual = new ArrayList<SqlConsultaRangosNivelada>();
				for (SqlConsultaRangosNivelada element : forma.getListaCandidatosAuto()) {
					if(forma.getIdNiveladaRangos().equals(element.getIdNiveladaRangos())) {
						SqlConsultaRangosNivelada sqlConsultaRangosNivelada = new SqlConsultaRangosNivelada();
						sqlConsultaRangosNivelada = element;
						listaCandidatosAutoRegistroIndividual.add(sqlConsultaRangosNivelada);
					}
				}
				if(!listaCandidatosAutoRegistroIndividual.isEmpty()) {
					renovacionesSegurosManejador.ejecutarRenovacionNiveladaAuto(forma.getIdOper(),forma.getIdNiveladaRangos(),listaCandidatosAutoRegistroIndividual,TipoRenovacion.NORMAL);
				}
				forma.setMensajeExito("La renovacion nivelada individual para auto a terminado, FAVOR DE REVISAR SECCION D Bitacora...");
			}	
			
			
			if("ejecutarMasivoVida".equals(forma.getOp())) {
				if(!forma.getListaRetroactivosVida().isEmpty()) {
					renovacionesSegurosManejador.ejecutarRenovacionNiveladaVida(null,null,forma.getListaRetroactivosVida(),TipoRenovacion.RETRO);
					forma.setMensajeExito("La renovacion nivelada masivo para vida a terminado, FAVOR DE REVISAR SECCION D Bitacora...");

				}else {
					forma.setMensajeExito("no existen registros para procesar...");

				}
			}		
			
			if("ejecutarMasivoAuto".equals(forma.getOp())) {
				if(!forma.getListaRetroactivosAuto().isEmpty()) {
					 renovacionesSegurosManejador.ejecutarRenovacionNiveladaAuto(null,null,forma.getListaRetroactivosAuto(),TipoRenovacion.RETRO);
					 forma.setMensajeExito("La renovacion nivelada masivo para vida a terminado, FAVOR DE REVISAR SECCION D Bitacora...");
				}else {
					forma.setMensajeExito("no existen registros para procesar...");
				}
			}	
			
			
			if("ejecutarCandidatoMasivoVida".equals(forma.getOp())) {
				if(!forma.getListaCandidatosVida().isEmpty()) {
					renovacionesSegurosManejador.ejecutarRenovacionNiveladaVida(null,null,forma.getListaCandidatosVida(),TipoRenovacion.NORMAL);
					forma.setMensajeExito("La renovacion nivelada masivo para vida a terminado, FAVOR DE REVISAR SECCION D Bitacora...");

				}else {
					forma.setMensajeExito("no existen registros para procesar...");

				}
			}		
			
			if("ejecutarCandidatoMasivoAuto".equals(forma.getOp())) {
				if(!forma.getListaCandidatosAuto().isEmpty()) {
					 renovacionesSegurosManejador.ejecutarRenovacionNiveladaAuto(null,null,forma.getListaCandidatosAuto(),TipoRenovacion.NORMAL);
					 forma.setMensajeExito("La renovacion nivelada masivo para vida a terminado, FAVOR DE REVISAR SECCION D Bitacora...");
				}else {
					forma.setMensajeExito("no existen registros para procesar...");
				}
			}	
			
			if("consultarArchivoErrores".equals(forma.getOp())) {
				
				forma.setCargaArchivoList(archivosManejador.consultarCargaArchivos(Archivos.RENOVACIONES_NIVELADO, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
				forma.setMensajeExito("");
			}
			
			if("actualizarModoAutomaticoVida".equals(forma.getOp())) {
				
				Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "numeroContrato like ? ", forma.getNumeroContrato());
				forma.setMensajeExito(renovacionesSegurosManejador.actualizarModoAutomaticoVida(operaciones.getProspectoOperaciones().getIdProsOper()));
				FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) siafaManejador.findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ?  ", operaciones.getProspectoOperaciones().getIdProsOper());
				if(fmatftMensualidadNivelada.getModoAutomaticoVida() != null) {
					if(SiafaConstantes.NO_ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoVida())) {
						forma.setLeyendaModoAutomaticoVida("MODO MANUAL");
					}else if(SiafaConstantes.ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoVida())) {
						forma.setLeyendaModoAutomaticoVida("MODO AUTOMATICO ACTIVADO");
					}
				}
			}
			
			if("actualizarModoAutomaticoAuto".equals(forma.getOp())) { 
				
				Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "numeroContrato like ? ", forma.getNumeroContrato());
				forma.setMensajeExito(renovacionesSegurosManejador.actualizarModoAutomaticoAuto(operaciones.getProspectoOperaciones().getIdProsOper()));
				FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) siafaManejador.findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ?  ", operaciones.getProspectoOperaciones().getIdProsOper());
				if(fmatftMensualidadNivelada.getModoAutomaticoAuto() != null) {
					if(SiafaConstantes.NO_ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoAuto())) {
						forma.setLeyendaModoAutomaticoAuto("MODO MANUAL");
					}else if(SiafaConstantes.ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoAuto())) {
						forma.setLeyendaModoAutomaticoAuto("MODO AUTOMATICO ACTIVADO");
					}
				}
			}
			
			if("exportarInactivasVida".equals(forma.getOp())) {
				
				List<SqlConsultaRangosNivelada> listaCandidatosVidaInactivos = new ArrayList<SqlConsultaRangosNivelada>();
				if(!forma.getListaCandidatosVida().isEmpty()){
					for (SqlConsultaRangosNivelada element : forma.getListaCandidatosVida()) {
						//if("MANUAL".equals(element.getModoRenovacionAutomaticoVida())) {
							SqlConsultaRangosNivelada sqlConsultaRangosNivelada = new SqlConsultaRangosNivelada();
							sqlConsultaRangosNivelada = element;
							listaCandidatosVidaInactivos.add(sqlConsultaRangosNivelada);
						//}
					}
				}
				response.setHeader("Content-Disposition", "attachment; filename=" + "layout_nivelada_vida.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("CONTRATO,VIGENCIA_INICIAL,VIGENCIA_FINAL,NOMBRE,CONTROL_DIAS,MONTO_VIDA,ACTIVO_VIDA,MODO_VIDA,SECUENCIA,ASEGURADORA,POLIZA");				
				for (SqlConsultaRangosNivelada element : listaCandidatosVidaInactivos) {
						out.println(mkRegisterVida(element));
				}
				out.close();
				
			}
			
			if("exportarInactivasAuto".equals(forma.getOp())) { 
				
				List<SqlConsultaRangosNivelada> listaCandidatosAutoInactivos = new ArrayList<SqlConsultaRangosNivelada>();
				if(!forma.getListaCandidatosAuto().isEmpty()){
					for (SqlConsultaRangosNivelada element : forma.getListaCandidatosAuto()) {
						//if("MANUAL".equals(element.getModoRenovacionAutomaticoAuto())) {
							SqlConsultaRangosNivelada sqlConsultaRangosNivelada = new SqlConsultaRangosNivelada();
							sqlConsultaRangosNivelada = element;
							listaCandidatosAutoInactivos.add(sqlConsultaRangosNivelada);
						//}
					}
				}
				response.setHeader("Content-Disposition", "attachment; filename=" + "layout_nivelada_auto.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("CONTRATO,VIGENCIA_INICIAL,VIGENCIA_FINAL,NOMBRE,CONTROL_DIAS,MONTO_AUTO,ACTIVO_AUTO,MODO_AUTO,SECUENCIA,ASEGURADORA,POLIZA");				
				for (SqlConsultaRangosNivelada element : listaCandidatosAutoInactivos) {
						out.println(mkRegisterAuto(element));
				}
				out.close();
			}
			
			
			if("exportarInactivasVidaRetro".equals(forma.getOp())) { 
				
				List<SqlConsultaRangosNivelada> listaCandidatosVidaInactivos = new ArrayList<SqlConsultaRangosNivelada>();
				if(!forma.getListaRetroactivosVida().isEmpty()){
					for (SqlConsultaRangosNivelada element : forma.getListaRetroactivosVida()) {
						//if("MANUAL".equals(element.getModoRenovacionAutomaticoVida())) {
							SqlConsultaRangosNivelada sqlConsultaRangosNivelada = new SqlConsultaRangosNivelada();
							sqlConsultaRangosNivelada = element;
							listaCandidatosVidaInactivos.add(sqlConsultaRangosNivelada);
						//}
					}
				}
				response.setHeader("Content-Disposition", "attachment; filename=" + "layout_nivelada_vida_retro.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("CONTRATO,VIGENCIA_INICIAL,VIGENCIA_FINAL,NOMBRE,CONTROL_DIAS,MONTO_VIDA,ACTIVO_VIDA,MODO_VIDA,SECUENCIA,ASEGURADORA,POLIZA");				
				for (SqlConsultaRangosNivelada element : listaCandidatosVidaInactivos) {
						out.println(mkRegisterVida(element));
				}
				out.close();
				
			}
			
			if("exportarInactivasAutoRetro".equals(forma.getOp())) { 
				
				List<SqlConsultaRangosNivelada> listaCandidatosAutoInactivos = new ArrayList<SqlConsultaRangosNivelada>();
				if(!forma.getListaRetroactivosAuto().isEmpty()){
					for (SqlConsultaRangosNivelada element : forma.getListaRetroactivosAuto()) {
						//if("MANUAL".equals(element.getModoRenovacionAutomaticoAuto())) {
							SqlConsultaRangosNivelada sqlConsultaRangosNivelada = new SqlConsultaRangosNivelada();
							sqlConsultaRangosNivelada = element;
							listaCandidatosAutoInactivos.add(sqlConsultaRangosNivelada);
						//}
					}
				}
				response.setHeader("Content-Disposition", "attachment; filename=" + "layout_nivelada_auto_retro.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("CONTRATO,VIGENCIA_INICIAL,VIGENCIA_FINAL,NOMBRE,CONTROL_DIAS,MONTO_AUTO,ACTIVO_AUTO,MODO_AUTO,SECUENCIA,ASEGURADORA,POLIZA");				
				for (SqlConsultaRangosNivelada element : listaCandidatosAutoInactivos) {
						out.println(mkRegisterAuto(element));
				}
				out.close();
			}
			
			if("estatusContingenciaDesactivaAuto".equals(forma.getOp())) {
				
				Operaciones operaciones =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", forma.getIdOper());
				
				if(forma.getIdOper() != null) {
					Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+operaciones.getIdOper());
					FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", operaciones.getIdOper(),idContingencia.shortValue());

					if(fmatfTContingenciaDetalle != null) {
						renovacionesSegurosManejador.actualizarEstatusRangoFinalNivelado(forma.getIdOper(), TipoSeguro.AUTO.getId());
						forma.setMensajeExito("Se actualizo el estatus del ultimo rango de auto...");
					}else {
						forma.setMensajeExito("no es contrato con contingencia...");
					}
				}
			}
			
			if("estatusContingenciaDesactivaVida".equals(forma.getOp())) {
				
				Operaciones operaciones =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", forma.getIdOper());
				
				if(forma.getIdOper() != null) {
					Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+operaciones.getIdOper());
					FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", operaciones.getIdOper(),idContingencia.shortValue());

					if(fmatfTContingenciaDetalle != null) {
						renovacionesSegurosManejador.actualizarEstatusRangoFinalNivelado(forma.getIdOper(), TipoSeguro.VIDA.getId());
						forma.setMensajeExito("Se actualizo el estatus del ultimo rango de vida...");
					}else {
						forma.setMensajeExito("no es contrato con contingencia...");
					}
				}
			}
			
			
			if("estatusContingenciaExtraAuto".equals(forma.getOp())) {
				
				Operaciones operaciones =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", forma.getIdOper());
				
				if(forma.getIdOper() != null) {
					Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+operaciones.getIdOper());
					FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", operaciones.getIdOper(),idContingencia.shortValue());

					if(fmatfTContingenciaDetalle != null) {
						renovacionesSegurosManejador.actualizarPolizaExtraNivelado(forma.getIdOper(), TipoSeguro.AUTO.getId());
						forma.setMensajeExito("Se actualizo la posibilidad de ingresar poliza extra auto...");
					}else {
						forma.setMensajeExito("no es contrato con contingencia...");
					}
				}
			}
			
			if("estatusContingenciaExtraVida".equals(forma.getOp())) {
				
				Operaciones operaciones =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", forma.getIdOper());
				
				if(forma.getIdOper() != null) {
					Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+operaciones.getIdOper());
					FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", operaciones.getIdOper(),idContingencia.shortValue());

					if(fmatfTContingenciaDetalle != null) {
						renovacionesSegurosManejador.actualizarPolizaExtraNivelado(forma.getIdOper(), TipoSeguro.VIDA.getId());
						forma.setMensajeExito("Se actualizo la posibilidad de ingresar poliza extra vida...");
					}else {
						forma.setMensajeExito("no es contrato con contingencia...");
					}
				}
			}

			
			
			
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		RenovacionSegurosNiveladaForm forma = (RenovacionSegurosNiveladaForm) baseForm;
		consultarListas(forma);
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		RenovacionSegurosNiveladaForm forma = (RenovacionSegurosNiveladaForm) baseForm;
		consultarListas(forma);
		
		CatParametros normalInferior = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_INFERIOR_DIAS_RENOVACION_NIVELADA);
		CatParametros normalSuperior = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_SUPERIOR_DIAS_RENOVACION_NIVELADA);
		CatParametros retroInferior = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_INFERIOR_DIAS_RENOVACION_NIVELADA_RETRO);
		CatParametros retroSuperior = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_SUPERIOR_DIAS_RENOVACION_NIVELADA_RETRO);

		forma.setRangosParametrosDias("Los candidatos automaticos van desde: "+normalInferior.getValor()+" a "+normalSuperior.getValor()+" dias "+" y los retroactivos van desde: "+retroInferior.getValor()+" a "+retroSuperior.getValor()+" dias ");
		
	}
	
	
	/**
	 * consulta de listas
	 * @param forma
	 * @throws FinanMadridException
	 * @throws Exception
	 */
	private void consultarListas(RenovacionSegurosNiveladaForm forma)throws FinanMadridException, Exception {
		
		List<SqlConsultaRangosNivelada> listaCandidatosVida = renovacionesSegurosManejador.consultaRangosRenovacionNiveladaCandidatosVida();
		forma.setListaCandidatosVida(listaCandidatosVida);
		
		List<SqlConsultaRangosNivelada> listaCandidatosAuto = renovacionesSegurosManejador.consultaRangosRenovacionNiveladaCandidatosAuto();
		forma.setListaCandidatosAuto(listaCandidatosAuto);
		
		List<SqlConsultaRangosNivelada> listaRetroactivosVida = renovacionesSegurosManejador.consultaRangosRenovacionNiveladaRetroactivosVida();
		forma.setListaRetroactivosVida(listaRetroactivosVida);
		
		List<SqlConsultaRangosNivelada> listaRetroactivosAuto = renovacionesSegurosManejador.consultaRangosRenovacionNiveladaRetroactivosAuto();
		forma.setListaRetroactivosAuto(listaRetroactivosAuto);
		
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.RENOVACION_INDIVIDUAL_CANDIDATOS_NIVELADA);
		forma.setVisibleRenovacionIndividualNivelada(catParametros.getValor());
		
		
	}
	
	/**
	 * exportar modo automatico desactivado vida
	 * @param obtener
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterVida(SqlConsultaRangosNivelada obtener) throws FinanMadridException {
		System.out.println("Generar Reporte de mkRegisterVida...");
		try {
					
			StringBuilder elementoGenerico = new StringBuilder();
			
			if(obtener.getNumeroContrato()!=null){
				elementoGenerico.append(obtener.getNumeroContrato());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getFechaExigibleRangoArranque()!=null){
				String cadenaA = obtener.getFechaExigibleRangoArranque().toString().substring(8, 10);
				String cadenaB = obtener.getFechaExigibleRangoArranque().toString().substring(5, 7);
				String cadenaC = obtener.getFechaExigibleRangoArranque().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				elementoGenerico.append(cadenaFecha);
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getFechaExigibleRangoTermino()!=null){
				String cadenaA = obtener.getFechaExigibleRangoTermino().toString().substring(8, 10);
				String cadenaB = obtener.getFechaExigibleRangoTermino().toString().substring(5, 7);
				String cadenaC = obtener.getFechaExigibleRangoTermino().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				elementoGenerico.append(cadenaFecha);
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getNombreCliente()!=null){
				elementoGenerico.append(obtener.getNombreCliente().replace (",", ""));
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getControlRenovacion()!=null){
				elementoGenerico.append(obtener.getControlRenovacion());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getMontoVida()!=null){
				elementoGenerico.append(obtener.getMontoVida());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getSeguroVidaActivo()!=null){
				elementoGenerico.append(obtener.getSeguroVidaActivo());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getModoRenovacionAutomaticoVida()!=null){
				elementoGenerico.append(obtener.getModoRenovacionAutomaticoVida());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			
			if(obtener.getReciboInicial()!=null){
				
				Long numeroCiclo =0L;
				if(new Long(1L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 1L;
				}else if(new Long(13L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 2L;
				}else if(new Long(25L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 3L;
				}else if(new Long(37L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 4L;
				}else if(new Long(49L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 5L;
				}else if(new Long(61L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 6L;
				}
				elementoGenerico.append(numeroCiclo);
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getIdOper()!=null){
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.SEGURO_VIDA_ACTUAL);
				elementoGenerico.append(catParametros.getValor());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getIdOper()!=null){
				
				String poliza ="";
				@SuppressWarnings("unchecked")
				List<FmatfTPolizaSeguros> fmatfTPolizaSeguros = (List<FmatfTPolizaSeguros>) siafaManejador.findByProperties(FmatfTPolizaSeguros.class, "operaciones.idOper = ? and fmatfTCatTipoSeguro.idTipoSeguro = 2  order by idPolizaSeguros asc ",obtener.getIdOper());
				if(!fmatfTPolizaSeguros.isEmpty()) {
					for (FmatfTPolizaSeguros element : fmatfTPolizaSeguros) {
						poliza = element.getPoliza();
						break;
					}
				}
				elementoGenerico.append(poliza);
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			return elementoGenerico.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte mkRegisterVida");
		}
	}
	
	/**
	 * exportar modo automatico desactivado auto
	 * @param obtener
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterAuto(SqlConsultaRangosNivelada obtener) throws FinanMadridException {
		System.out.println("Generar Reporte de mkRegisterAuto...");
		try {
					
			StringBuilder elementoGenerico = new StringBuilder();
			
			if(obtener.getNumeroContrato()!=null){
				elementoGenerico.append(obtener.getNumeroContrato());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getFechaExigibleRangoArranque()!=null){
				String cadenaA = obtener.getFechaExigibleRangoArranque().toString().substring(8, 10);
				String cadenaB = obtener.getFechaExigibleRangoArranque().toString().substring(5, 7);
				String cadenaC = obtener.getFechaExigibleRangoArranque().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				elementoGenerico.append(cadenaFecha);
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getFechaExigibleRangoTermino()!=null){
				String cadenaA = obtener.getFechaExigibleRangoTermino().toString().substring(8, 10);
				String cadenaB = obtener.getFechaExigibleRangoTermino().toString().substring(5, 7);
				String cadenaC = obtener.getFechaExigibleRangoTermino().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				elementoGenerico.append(cadenaFecha);
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getNombreCliente()!=null){
				elementoGenerico.append(obtener.getNombreCliente().replace (",", ""));
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getControlRenovacion()!=null){
				elementoGenerico.append(obtener.getControlRenovacion());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getMontoAuto()!=null){
				elementoGenerico.append(obtener.getMontoAuto());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getSeguroAutoActivo()!=null){
				elementoGenerico.append(obtener.getSeguroAutoActivo());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getModoRenovacionAutomaticoAuto()!=null){
				elementoGenerico.append(obtener.getModoRenovacionAutomaticoAuto());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			
			if(obtener.getReciboInicial()!=null){
				
				Long numeroCiclo =0L;
				if(new Long(1L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 1L;
				}else if(new Long(13L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 2L;
				}else if(new Long(25L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 3L;
				}else if(new Long(37L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 4L;
				}else if(new Long(49L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 5L;
				}else if(new Long(61L).equals(obtener.getReciboInicial())) {
					numeroCiclo = 6L;
				}
				elementoGenerico.append(numeroCiclo);
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getIdProsOper()!=null){
				
				  String aseguradora = "";
				  ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", obtener.getIdProsOper());
				  if(prospectoOperaciones != null) {
					  if(prospectoOperaciones.getNombreAseguradora() != null) {
						  aseguradora = prospectoOperaciones.getNombreAseguradora();
					  }
				  }
				  elementoGenerico.append(aseguradora);
			}else{
					elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getIdOper()!=null){
				String poliza ="";
				@SuppressWarnings("unchecked")
				List<FmatfTPolizaSeguros> fmatfTPolizaSeguros = (List<FmatfTPolizaSeguros>) siafaManejador.findByProperties(FmatfTPolizaSeguros.class, "operaciones.idOper = ? and fmatfTCatTipoSeguro.idTipoSeguro = 1 order by idPolizaSeguros asc ",obtener.getIdOper());
				if(!fmatfTPolizaSeguros.isEmpty()) {
					for (FmatfTPolizaSeguros element : fmatfTPolizaSeguros) {
						poliza = element.getPoliza();
						break;
					}
				}
				elementoGenerico.append(poliza);
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			return elementoGenerico.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte mkRegisterAuto");
		}
	}

	
	public String mkRegisterResiduales(SqlContratosNiveladosResiduales obtener) throws FinanMadridException {
		System.out.println("Generar Reporte de mkRegisterResiduales...");
		try {
					
			StringBuilder elementoGenerico = new StringBuilder();
			
			if(obtener.getNumeroContrato()!=null){
				elementoGenerico.append(obtener.getNumeroContrato());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			
			if(obtener.getFechaVencimientoInicio()!=null){
				String cadenaA = obtener.getFechaVencimientoInicio().toString().substring(8, 10);
				String cadenaB = obtener.getFechaVencimientoInicio().toString().substring(5, 7);
				String cadenaC = obtener.getFechaVencimientoInicio().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				elementoGenerico.append(cadenaFecha);
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getFechaVencimientoFinal()!=null){
				String cadenaA = obtener.getFechaVencimientoFinal().toString().substring(8, 10);
				String cadenaB = obtener.getFechaVencimientoFinal().toString().substring(5, 7);
				String cadenaC = obtener.getFechaVencimientoFinal().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				elementoGenerico.append(cadenaFecha);
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getReciboInicial()!=null){
				elementoGenerico.append(obtener.getReciboInicial());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getReciboFinal()!=null){
				elementoGenerico.append(obtener.getReciboFinal());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getPlazoRemanente()!=null){
				elementoGenerico.append(obtener.getPlazoRemanente());
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			if(obtener.getFechaVencimientoTabla()!=null){
				String cadenaA = obtener.getFechaVencimientoTabla().toString().substring(8, 10);
				String cadenaB = obtener.getFechaVencimientoTabla().toString().substring(5, 7);
				String cadenaC = obtener.getFechaVencimientoTabla().toString().substring(0, 4);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				elementoGenerico.append(cadenaFecha);
			}else{
				elementoGenerico.append("");
			}
			elementoGenerico.append(",");
			
			return elementoGenerico.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte mkRegisterResiduales");
		}
	}

	public void setRenovacionesSegurosManejador(RenovacionesSegurosService renovacionesSegurosManejador) {
		this.renovacionesSegurosManejador = renovacionesSegurosManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	
	
}
