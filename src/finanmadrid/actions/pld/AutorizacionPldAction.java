package finanmadrid.actions.pld;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.beans.pld.ActividadClientePldBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoPersonaSolicitud;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCadenasRegimenMoral;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.pld.AutorizacionPldForm;
import finanmadrid.persistencia.filters.pld.ConsultaAccionistasPldSqlFilter;
import finanmadrid.persistencia.filters.pld.ConsultaPldRiesgoAltoSqlFilter;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatProfesiones;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatTiposBanxico;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTBitPld;
import finanmadrid.persistencia.pojo.FmatfTCatActividadEcoCnbv;
import finanmadrid.persistencia.pojo.FmatfTCatOrigenRecursos;
import finanmadrid.persistencia.pojo.FmatfTCatPeps;
import finanmadrid.persistencia.pojo.FmatfTProveedorRecursos;
import finanmadrid.persistencia.pojo.FmatfTcatClasificacionRies;
import finanmadrid.persistencia.pojo.FmatfTcatCoincidenciasRegi;
import finanmadrid.persistencia.pojo.FmatfTcatValidacionIdentif;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.SqlAccionistasPld;
import finanmadrid.persistencia.pojo.SqlConsultaPldRiesgoAlto;
import finanmadrid.persistencia.pojo.SqlScoringPld;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class AutorizacionPldAction extends SiafaAction {
	private static Log log = LogFactory.getLog(AutorizacionPldAction.class);
	private PldService pldManejador;
	/**
	 * inicio de la pantalla 'autorizaciones PLD'	
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		AutorizacionPldForm forma=(AutorizacionPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Autorización PLD..");
			forma.setForward("exito");
			forma.setListaBitacora(null);
			forma.setComboClasificacion(null);
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla AutorizacionPldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
			forma.setDireccionCompleta("");
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward generarReporteRiesgoAlto(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		AutorizacionPldForm forma=(AutorizacionPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +" Solicitud: "+forma.getIdProsOper()+": Consultando generarReporteRiesgo..");
			ConsultaPldRiesgoAltoSqlFilter filter =new ConsultaPldRiesgoAltoSqlFilter(SiafaConstantes.UNO_LONG);
			List <SqlConsultaPldRiesgoAlto> listaPldRiesgoAlto = (List <SqlConsultaPldRiesgoAlto>) getFilterService().findBySqlFilter(filter);
			if(!listaPldRiesgoAlto.isEmpty()){

				response.setHeader("Content-Disposition", "attachment; filename=" + "pld_riesgo_alto.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("FECHA,USUARIO,DICTAMEN,SOLICITUD,NUMERO_CONTRATO,NOMBRE");				
				for (SqlConsultaPldRiesgoAlto conta : listaPldRiesgoAlto) {
						out.println(mkRegisterAlto(conta));
				}
				out.close();

			
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla generarReporteRiesgoAlto, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward generarReporteRiesgoBajoMedio(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		AutorizacionPldForm forma=(AutorizacionPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +" Solicitud: "+forma.getIdProsOper()+": Consultando generarReporteRiesgo..");
			ConsultaPldRiesgoAltoSqlFilter filter =new ConsultaPldRiesgoAltoSqlFilter(SiafaConstantes.DOS_LONG);
			List <SqlConsultaPldRiesgoAlto> listaPldRiesgoAlto = (List <SqlConsultaPldRiesgoAlto>) getFilterService().findBySqlFilter(filter);
			if(!listaPldRiesgoAlto.isEmpty()){

				response.setHeader("Content-Disposition", "attachment; filename=" + "pld_riesgo_medio_bajo.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("FECHA_ACTIVACION,NOMBRE,ESTATUS,NIVEL_RIESGO,NUMERO_CONTRATO,SOLICITUD");				
				for (SqlConsultaPldRiesgoAlto conta : listaPldRiesgoAlto) {
						out.println(mkRegisterMedioBajo(conta));
				}
				out.close();

			
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla generarReporteRiesgoBajoMedio, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
		} 
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * reporte de alto riesgo en csv
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterAlto(SqlConsultaPldRiesgoAlto conta) throws FinanMadridException {
		System.out.println("Generar Reporte de Riesgo Alto Pld...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getFecha()!=null){
				contableTxt.append(conta.getFecha());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getUsuario()!=null){
				contableTxt.append(conta.getUsuario().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getDictamen()!=null){
				String dictamen = conta.getDictamen();
				dictamen = dictamen.replace("("," ");
				dictamen = dictamen.replace(")"," ");
				
				dictamen = dictamen.replace("+"," ");
				dictamen = dictamen.replace("-"," ");
				dictamen = dictamen.replace("/"," ");
				dictamen = dictamen.replace("%"," ");
				dictamen = dictamen.replace("&"," ");
				

				dictamen = dictamen.replace("#"," ");
				dictamen = dictamen.replace("!"," ");
				dictamen = dictamen.replace("?"," ");
				dictamen = dictamen.replace("“"," ");
				dictamen = dictamen.replace("‘"," "); 

				dictamen = dictamen.replace("~"," ");
				dictamen = dictamen.replace("|"," ");
				dictamen = dictamen.replace("<"," ");
				
				dictamen = dictamen.replace(">"," ");
				dictamen = dictamen.replace("["," ");
				dictamen = dictamen.replace("]"," ");
				
				dictamen = dictamen.replace("{"," ");
				dictamen = dictamen.replace("}"," ");
				
				dictamen = dictamen.replace(":"," ");
				dictamen = dictamen.replace(";"," ");
				dictamen = dictamen.replace("."," ");
				
				dictamen = dictamen.replaceAll("\n","");
				dictamen = dictamen.replaceAll("\r","");
				dictamen = dictamen.replace (",", "");
				contableTxt.append(dictamen);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdProsOper()!=null){
				contableTxt.append(conta.getIdProsOper());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNumeroContrato()!=null){
				contableTxt.append(conta.getNumeroContrato());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNombre()!=null){
				contableTxt.append(conta.getNombre());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar mkRegisterAlto");
		}
	}
	
	/**
	 * generar csv de rp riesgo bajo medio
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterMedioBajo(SqlConsultaPldRiesgoAlto conta) throws FinanMadridException {
		System.out.println("Generar Reporte de Riesgo Medio Bajo Pld...");
		try {
					
			// FECHA,NOMBRE,ESTATUS,NIVEL_RIESGO,NUMERO_CONTRATO,SOLICITUD
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getFecha()!=null){
				contableTxt.append(conta.getFecha());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNombre()!=null){
				contableTxt.append(conta.getNombre());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getEstatus()!=null){
				contableTxt.append(conta.getEstatus());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNivelRiesgo()!=null){
				contableTxt.append(conta.getNivelRiesgo().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNumeroContrato()!=null){
				contableTxt.append(conta.getNumeroContrato());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdProsOper()!=null){
				contableTxt.append(conta.getIdProsOper());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar mkRegisterMedioBajo");
		}
	}
	
	/**
	 * obtener la consulta de la actividad economica
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public ActionForward consultarActividad(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		AutorizacionPldForm forma=(AutorizacionPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +" Solicitud: "+forma.getIdProsOper()+": Consultando Catalogo de Actividades en Autorización PLD..");
			List<FmatfTCatActividadEcoCnbv> consultalist = (List<FmatfTCatActividadEcoCnbv>) getSiafaManejador().findByProperties(FmatfTCatActividadEcoCnbv.class, "descripcionActividad like ? ","%"+forma.getDescripcionActividad()+"%");
			
			for (FmatfTCatActividadEcoCnbv elem : consultalist) {
				ActividadClientePldBean bean = new  ActividadClientePldBean();
				bean.setClaveActividadEconomica(elem.getClaveActividad());
				bean.setDescripcionActividadEconomica(elem.getDescripcionActividad());
				forma.getActividadEconomicaList().add(bean);
			}
			cargarInformacionTitular(forma);
			cargarInformacionDireccionTitular(forma);

			List<FmatfTBitPld> fmatfTBitPldLista = (List<FmatfTBitPld>) getSiafaManejador().findByProperties(FmatfTBitPld.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
			Collections.sort(fmatfTBitPldLista,Collections.reverseOrder());
			forma.setListaBitacora(fmatfTBitPldLista);
			
			request.setAttribute("actividadEconomicaList",forma.getActividadEconomicaList());
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla AutorizacionPldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
		} 
		return mapping.findForward(forma.getForward());
	}
	/**
	 * llama a los metodos encargados de guardar la informacion del dictamen PLD
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public ActionForward guardarDictamen(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		AutorizacionPldForm forma=(AutorizacionPldForm)form;
		
		try {
			//Long localidad =0L;
			//localidad = new Long ((forma.getLocalidadCnbv()==null)?"":forma.getLocalidadCnbv().trim());
			//pldManejador.validarLocalidad(localidad);
			
			log.info(obtenerUsuario(request.getSession()).getUsuario() +" Solicitud: "+forma.getIdProsOper()+": guardando dictamen de Autorización PLD..");
			guardarTitular(forma,request);
			guardarAval(forma,request);
			cargarInformacionTitular(forma);
			cargarInformacionDireccionTitular(forma);
			//guardarPesoPld(forma);
			
			FmatfTBitPld fmatfTBitPld = new FmatfTBitPld();
			fmatfTBitPld.setCatUsuarios(new CatUsuarios(obtenerUsuario(request.getSession()).getIdUsuario()));
			fmatfTBitPld.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies(forma.getComboClasificacion()));
			fmatfTBitPld.setProspectoOperaciones(new ProspectoOperaciones(new Long(forma.getIdProsOper())));
			fmatfTBitPld.setFecha(new Date());
			fmatfTBitPld.setDictamen(forma.getDictamen());
			getSiafaManejador().guardar(fmatfTBitPld);
			
			registrarMensajes(request, SiafaMessageFactory.createActionMessages("Pld.guardar.dictamen"));
			return mapping.findForward("exito");
		} catch (Exception e) {
			log.error("Al guardar dictamen en la pantalla AutorizacionPldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			List<FmatfTBitPld> fmatfTBitPldLista = (List<FmatfTBitPld>) getSiafaManejador().findByProperties(FmatfTBitPld.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
			Collections.reverse(fmatfTBitPldLista);
			forma.setListaBitacora(fmatfTBitPldLista);

			cargarCombos(forma);cargarInformacionDireccionTitular(forma);
			setearDatosActividadCnbv(forma,request);
		} 
		return mapping.findForward(forma.getForward());
	}
	/**
	 * Guardar peso de las tablas iniciales de actividad y catCiudades a la tabla de pld
	 * @param forma
	 * @throws FinanMadridException
	 */
	public void guardarPesoPld(AutorizacionPldForm forma)throws FinanMadridException{
		if(forma.getIdProsOper()!=null || !"".equals(forma.getIdProsOper())){
			pldManejador.guardarPesoActividad(new Long(forma.getIdProsOper()));
			pldManejador.guardarPesoLocalidad(new Long(forma.getIdProsOper()), new Long(forma.getLocalidadCnbv()), new Long(forma.getLocalidadCnbvTxt()));
		}
		
	}
	/**
	 * Guarda la informacion del Scoring para PLD
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward guardarScoringPld(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException{
		AutorizacionPldForm forma=(AutorizacionPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +" Solicitud: "+forma.getIdProsOper()+": guardando Scoring PLD..");
			Long idProsOper = new Long(forma.getIdProsOper());
			Double calificacionScoring = 0.0;
			Long   calificacionPld = 0L;

			if(!"".equals(forma.getIdProsOper())){
				
				if(forma.getComboPeps().equals(2L)){
					pldManejador.guardarRangoScoringPld(idProsOper, 2L,0.0);
					FmatfTpldValidacion fmatfTpldValidacion = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 1 ", idProsOper);
						if(fmatfTpldValidacion.getFmatfTcatClasificacionRies()!=null){
							if(fmatfTpldValidacion.getFmatfTcatClasificacionRies().getIdClasificacion()!=null){
								forma.setComboClasificacion(fmatfTpldValidacion.getFmatfTcatClasificacionRies().getIdClasificacion());
								forma.setAclaracionTxt(fmatfTpldValidacion.getAclaracionPeps());
								forma.setComboPeps(forma.getComboPeps());
								forma.setTotalWeightTxt(fmatfTpldValidacion.getPesoTotal().toString());
							}
						}
					
				}else if(forma.getComboPeps().equals(1L)){
					List<SqlScoringPld> list = (List<SqlScoringPld> )pldManejador.consultarScoringPld(idProsOper);
					calificacionScoring = pldManejador.consultarCalificacionScoringPld(idProsOper, list);
					calificacionPld = pldManejador.consultarRangoScoringPld(calificacionScoring);
					if (calificacionPld.equals(0L) || calificacionScoring.equals(0.0D)) {
						throw new ValidationException("Faltan datos en la calificación del Scoring..");
					}
					
					pldManejador.guardarRangoScoringPld(idProsOper, calificacionPld, calificacionScoring);
					FmatfTpldValidacion fmatfTpldValidacion = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 1 ", idProsOper);
					if(fmatfTpldValidacion.getFmatfTcatClasificacionRies()!=null){
						if(fmatfTpldValidacion.getFmatfTcatClasificacionRies().getIdClasificacion()!=null){
							forma.setComboClasificacion(fmatfTpldValidacion.getFmatfTcatClasificacionRies().getIdClasificacion());
							forma.setComboClasificacion(fmatfTpldValidacion.getFmatfTcatClasificacionRies().getIdClasificacion());
							forma.setAclaracionTxt(fmatfTpldValidacion.getAclaracionPeps());
							forma.setComboPeps(forma.getComboPeps());

							forma.setTotalWeightTxt(fmatfTpldValidacion.getPesoTotal().toString());
						}
					}
				}
				registrarMensajes(request, SiafaMessageFactory.createActionMessages("Pld.guardar.scoring"));
			}
			
			return mapping.findForward("exito");
		
		}catch (Exception e) {
			log.error("Al guardar dictamen en la pantalla AutorizacionPldAction GuardarScoringPld, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
			setearDatosActividadCnbv(forma,request);
		} 
		return mapping.findForward(forma.getForward());
	}
	/**
	 * actualiza y guarda el dictamen del titular
	 * @param forma
	 * @throws FinanMadridException
	 */
	public void guardarTitular(AutorizacionPldForm forma, HttpServletRequest request) throws FinanMadridException{
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardando titular de Autorización PLD..");
			
			VwClientesProspecto vwClientesProspecto =(VwClientesProspecto)getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));

			FmatfTpldValidacion fmatfTpldValidacion = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 1 ", new Long(forma.getIdProsOper()));
			//update
			if(fmatfTpldValidacion != null){
				
				fmatfTpldValidacion.setFecha(new Date());
				fmatfTpldValidacion.setDictamen(forma.getDictamen());
				if(forma.getComboClasificacion()!= null){
					fmatfTpldValidacion.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
					fmatfTpldValidacion.getFmatfTcatClasificacionRies().setIdClasificacion(forma.getComboClasificacion());
				}
//				if(forma.getComboEstatusRestringidasT()!= null){
//					fmatfTpldValidacion.setFmatfTcatCoincidenciasRegi(new FmatfTcatCoincidenciasRegi());
//					fmatfTpldValidacion.getFmatfTcatCoincidenciasRegi().setIdCoincidencias(forma.getComboEstatusRestringidasT());
//				}
//				if(forma.getComboEstatusValidacionT() != null){
//					fmatfTpldValidacion.setFmatfTcatValidacionIdentif(new FmatfTcatValidacionIdentif());
//					fmatfTpldValidacion.getFmatfTcatValidacionIdentif().setIdValidacion(forma.getComboEstatusValidacionT());
//				}
				fmatfTpldValidacion.setUsuario(obtenerUsuario(request.getSession()).getUsuario());
//				fmatfTpldValidacion.setLocalidad((forma.getLocalidadCnbv()==null)?"":forma.getLocalidadCnbv().trim());
//				fmatfTpldValidacion.setClaveActividad((forma.getClaveActividad()==null)?"":forma.getClaveActividad());
//				fmatfTpldValidacion.setFmatfTCatPeps(new FmatfTCatPeps());
//				fmatfTpldValidacion.getFmatfTCatPeps().setIdPeps(forma.getComboPeps());
//				fmatfTpldValidacion.setAclaracionPeps(forma.getAclaracion());
				fmatfTpldValidacion.setFisicas(new Fisicas(vwClientesProspecto.getIdPersona()));
				pldManejador.guardarDictamenPLD(fmatfTpldValidacion);
				cargarCombos(forma);
				
				
			}else{
				//save
				FmatfTpldValidacion fmatfTpldValidacionNuevo = new FmatfTpldValidacion();
				fmatfTpldValidacionNuevo.setFecha(new Date());
				fmatfTpldValidacionNuevo.setDictamen(forma.getDictamen());
				if(forma.getComboClasificacion()!= null){
					fmatfTpldValidacionNuevo.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
					fmatfTpldValidacionNuevo.getFmatfTcatClasificacionRies().setIdClasificacion(forma.getComboClasificacion());
				}
//				if(forma.getComboEstatusRestringidasT()!= null){
//					fmatfTpldValidacionNuevo.setFmatfTcatCoincidenciasRegi(new FmatfTcatCoincidenciasRegi());
//					fmatfTpldValidacionNuevo.getFmatfTcatCoincidenciasRegi().setIdCoincidencias(forma.getComboEstatusRestringidasT());
//				}
//				if(forma.getComboEstatusValidacionT() != null){
//					fmatfTpldValidacionNuevo.setFmatfTcatValidacionIdentif(new FmatfTcatValidacionIdentif());
//					fmatfTpldValidacionNuevo.getFmatfTcatValidacionIdentif().setIdValidacion(forma.getComboEstatusValidacionT());
//				}
				if(forma.getIdProsOper() != null){
					fmatfTpldValidacionNuevo.setProspectoOperaciones(new ProspectoOperaciones());
					fmatfTpldValidacionNuevo.getProspectoOperaciones().setIdProsOper(new Long(forma.getIdProsOper()));
				}
				fmatfTpldValidacionNuevo.setCatPersonas(new CatPersonas());
				fmatfTpldValidacionNuevo.getCatPersonas().setTipoPersona(TipoPersonaSolicitud.TITULAR.getId());
				fmatfTpldValidacionNuevo.setUsuario(obtenerUsuario(request.getSession()).getUsuario());
				fmatfTpldValidacionNuevo.setIdTipoPerPld(TipoPersonaSolicitud.TITULAR.getId());
//				fmatfTpldValidacionNuevo.setLocalidad((forma.getLocalidadCnbv()==null)?"":forma.getLocalidadCnbv().trim());
//				fmatfTpldValidacionNuevo.setClaveActividad((forma.getClaveActividad()==null)?"":forma.getClaveActividad());
				
//				fmatfTpldValidacionNuevo.setFmatfTCatPeps(new FmatfTCatPeps());
//				fmatfTpldValidacionNuevo.getFmatfTCatPeps().setIdPeps(forma.getComboPeps());
//				
//				fmatfTpldValidacionNuevo.setAclaracionPeps(forma.getAclaracion());
				fmatfTpldValidacionNuevo.setFisicas(new Fisicas(vwClientesProspecto.getIdPersona()));
				pldManejador.guardarDictamenPLD(fmatfTpldValidacionNuevo);
				
			}

		} catch (Exception e) {	
			throw new FinanMadridException(e, "error.general", "Error en guardarTitular.");
		}
	}
	/**
	 * Actualiza y guarda el dictamen del Aval o Avales
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public void guardarAval(AutorizacionPldForm forma, HttpServletRequest request) throws FinanMadridException{
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardando aval de Autorización PLD..");
			//primer y segundo aval (update)
			//List<VwAvalesProspecto> vwAvalesProspecto = (List<VwAvalesProspecto>) getSiafaManejador().findByProperties(VwAvalesProspecto.class, "idProsOper = ? order by idPersona desc  ", new Long(forma.getIdProsOper()));
			//if(!vwAvalesProspecto.isEmpty()){
			//for (VwAvalesProspecto elementoA : vwAvalesProspecto) {
				
			List<FmatfTpldValidacion> fmatfTpldLista = (List<FmatfTpldValidacion>) getSiafaManejador().findByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 2  ", new Long(forma.getIdProsOper()));
			if(!fmatfTpldLista.isEmpty()){
				
				for (FmatfTpldValidacion elemento : fmatfTpldLista) {
					
					if(TipoPersonaSolicitud.AVAL.getId().equals(elemento.getIdTipoPerPld())){
							elemento.setFecha(new Date());
							elemento.setDictamen(forma.getDictamen());
							if(forma.getComboClasificacion()!= null){
								elemento.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
								elemento.getFmatfTcatClasificacionRies().setIdClasificacion(forma.getComboClasificacion());
							}
//							if(forma.getComboEstatusRestringidasA()!= null){
//								elemento.setFmatfTcatCoincidenciasRegi(new FmatfTcatCoincidenciasRegi());
//								elemento.getFmatfTcatCoincidenciasRegi().setIdCoincidencias(forma.getComboEstatusRestringidasA());
//							}
//							if(forma.getComboEstatusValidacionA() != null){
//								elemento.setFmatfTcatValidacionIdentif(new FmatfTcatValidacionIdentif());
//								elemento.getFmatfTcatValidacionIdentif().setIdValidacion(forma.getComboEstatusValidacionA());
//							}
							//elemento.setFisicas(new Fisicas(elementoA.getIdPersona()));
							elemento.setUsuario(obtenerUsuario(request.getSession()).getUsuario());
							pldManejador.guardarDictamenPLD(elemento);
					
				}else if(TipoPersonaSolicitud.AVAL2.getId().equals(elemento.getIdTipoPerPld())){
							elemento.setFecha(new Date());
							elemento.setDictamen(forma.getDictamen());
							if(forma.getComboClasificacion()!= null){
								elemento.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
								elemento.getFmatfTcatClasificacionRies().setIdClasificacion(forma.getComboClasificacion());
							}
//							if(forma.getComboEstatusRestringidasA2()!= null){
//								elemento.setFmatfTcatCoincidenciasRegi(new FmatfTcatCoincidenciasRegi());
//								elemento.getFmatfTcatCoincidenciasRegi().setIdCoincidencias(forma.getComboEstatusRestringidasA2());
//							}
//							if(forma.getComboEstatusValidacionA2() != null){
//								elemento.setFmatfTcatValidacionIdentif(new FmatfTcatValidacionIdentif());
//								elemento.getFmatfTcatValidacionIdentif().setIdValidacion(forma.getComboEstatusValidacionA2());
//							}
							//elemento.setFisicas(new Fisicas(elementoA.getIdPersona()));
							elemento.setUsuario(obtenerUsuario(request.getSession()).getUsuario());
							pldManejador.guardarDictamenPLD(elemento);
				}
				}

				cargarCombos(forma);			
			//primer y segundo aval (save)		
			}else{
				
				List<Prospecto> prospectoNuevoLista = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S' order by id.idPersona desc ", new Long(forma.getIdProsOper()));
		
						if(!prospectoNuevoLista.isEmpty()){
							boolean numeroAvales = false;
							
							for (/*@SuppressWarnings("unused")*/ Prospecto elemento : prospectoNuevoLista) {
								if(numeroAvales == false){
								FmatfTpldValidacion fmatfTpldValidacion = new FmatfTpldValidacion();
								fmatfTpldValidacion.setFecha(new Date());
								fmatfTpldValidacion.setDictamen(forma.getDictamen());
								if(forma.getComboClasificacion()!= null){
									fmatfTpldValidacion.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
									fmatfTpldValidacion.getFmatfTcatClasificacionRies().setIdClasificacion(forma.getComboClasificacion());
								}
		//						if(forma.getComboEstatusRestringidasA()!= null){
		//							fmatfTpldValidacion.setFmatfTcatCoincidenciasRegi(new FmatfTcatCoincidenciasRegi());
		//							fmatfTpldValidacion.getFmatfTcatCoincidenciasRegi().setIdCoincidencias(forma.getComboEstatusRestringidasA());
		//						}
		//						if(forma.getComboEstatusValidacionA() != null){
		//							fmatfTpldValidacion.setFmatfTcatValidacionIdentif(new FmatfTcatValidacionIdentif());
		//							fmatfTpldValidacion.getFmatfTcatValidacionIdentif().setIdValidacion(forma.getComboEstatusValidacionA());
		//						}
									fmatfTpldValidacion.setUsuario(obtenerUsuario(request.getSession()).getUsuario());
									fmatfTpldValidacion.setProspectoOperaciones(new ProspectoOperaciones());
									fmatfTpldValidacion.getProspectoOperaciones().setIdProsOper(new Long(forma.getIdProsOper()));
									
									fmatfTpldValidacion.setCatPersonas(new CatPersonas());
									fmatfTpldValidacion.getCatPersonas().setTipoPersona(TipoPersonaSolicitud.AVAL.getId());
									fmatfTpldValidacion.setIdTipoPerPld(TipoPersonaSolicitud.AVAL.getId());
									fmatfTpldValidacion.setFisicas(new Fisicas(elemento.getId().getIdPersona()));
									pldManejador.guardarDictamenPLD(fmatfTpldValidacion);
									numeroAvales=true;
									continue;
							}
								if(numeroAvales == true){
									FmatfTpldValidacion fmatfTpldValidacion2 = new FmatfTpldValidacion();
									fmatfTpldValidacion2.setFecha(new Date());
									fmatfTpldValidacion2.setDictamen(forma.getDictamen());
									if(forma.getComboClasificacion()!= null){
										fmatfTpldValidacion2.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies());
										fmatfTpldValidacion2.getFmatfTcatClasificacionRies().setIdClasificacion(forma.getComboClasificacion());
									}
		//							if(forma.getComboEstatusRestringidasA2()!= null){
		//								fmatfTpldValidacion2.setFmatfTcatCoincidenciasRegi(new FmatfTcatCoincidenciasRegi());
		//								fmatfTpldValidacion2.getFmatfTcatCoincidenciasRegi().setIdCoincidencias(forma.getComboEstatusRestringidasA2());
		//							}
		//							if(forma.getComboEstatusValidacionA2() != null){
		//								fmatfTpldValidacion2.setFmatfTcatValidacionIdentif(new FmatfTcatValidacionIdentif());
		//								fmatfTpldValidacion2.getFmatfTcatValidacionIdentif().setIdValidacion(forma.getComboEstatusValidacionA2());
		//							}
										fmatfTpldValidacion2.setUsuario(obtenerUsuario(request.getSession()).getUsuario());
										fmatfTpldValidacion2.setProspectoOperaciones(new ProspectoOperaciones());
										fmatfTpldValidacion2.getProspectoOperaciones().setIdProsOper(new Long(forma.getIdProsOper()));
										
										fmatfTpldValidacion2.setCatPersonas(new CatPersonas());
										fmatfTpldValidacion2.getCatPersonas().setTipoPersona(TipoPersonaSolicitud.AVAL.getId());
										fmatfTpldValidacion2.setIdTipoPerPld(TipoPersonaSolicitud.AVAL2.getId());
										fmatfTpldValidacion2.setFisicas(new Fisicas(elemento.getId().getIdPersona()));
										pldManejador.guardarDictamenPLD(fmatfTpldValidacion2);
								}
							
							}
						}
					}
			
//				}
//			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarAval.");
		}
	}
	/**
	 * Consulta la informacion por idOper y por numeroContrato para la pantalla 'autorizaciones PLD'
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public ActionForward consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		AutorizacionPldForm forma=(AutorizacionPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +" Solicitud: "+forma.getIdProsOper()+": consultar información de Autorización PLD..");
			if(forma.getIdProsOper().equals("")){
				convierteContratoEnSolicitud(forma);
			}

//			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones ) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones .class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
//			if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
//					EstatusOperacion.APROBADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ){

			cargarInformacionTitular(forma);
			cargarInformacionDireccionTitular(forma);
			cargarInformacionAval(forma);
			cargarActividadEconomicaTitular(forma);
			cargarActividadEconomicaAval(forma);
			
			
			List<FmatfTBitPld> fmatfTBitPldLista = (List<FmatfTBitPld>) getSiafaManejador().findByProperties(FmatfTBitPld.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
			Collections.sort(fmatfTBitPldLista,Collections.reverseOrder());
			forma.setListaBitacora(fmatfTBitPldLista);

			
//			}else{
//		    	  throw new ValidationException("error.validacion","PLD: La solicitud NO es IMPRESO ó APROBADO. ", "");
//			}  
			
			String proveedorRecursos = "";
			  List<FmatfTProveedorRecursos> fmatfTProveedorRecursosLista = (List<FmatfTProveedorRecursos>) getSiafaManejador().findByProperties(FmatfTProveedorRecursos.class, 
					  "id.prospectoOperaciones.idProsOper = ? " +
					  " ", new Long(forma.getIdProsOper()));
			  if(!fmatfTProveedorRecursosLista.isEmpty()){
				  for (FmatfTProveedorRecursos element : fmatfTProveedorRecursosLista) {
					  proveedorRecursos = "PROPIETARIO REAL DE LOS RECURSOS >>>>>>>> Nombre: ( "+(element.getNombre()==null?"":element.getNombre())+"    " +
					  		""+(element.getPaterno()==null?"":element.getPaterno())+" "+(element.getMaterno()==null?"":element.getMaterno())+"  )     "+
					  		"RFC: ( "+(element.getRfc()==null?"":element.getRfc())+" )      "+""+
					  		"Relacion con Titular: ( "+(element.getFmatfTCatParientesConPep()==null?"":element.getFmatfTCatParientesConPep().getDescripcion())+" ) ";
				}
			  } 
			forma.setProveedorRecursos(proveedorRecursos);
			
			
			ConsultaAccionistasPldSqlFilter consultaAccionistasPldSqlFilter =new ConsultaAccionistasPldSqlFilter(new Long(forma.getIdProsOper()),TipoCadenasRegimenMoral.FULL_LOTE.getDescripcion());
			List <SqlAccionistasPld> listaAccionistas = (List <SqlAccionistasPld>) getFilterService().findBySqlFilter(consultaAccionistasPldSqlFilter);
			if(!listaAccionistas.isEmpty()){
				forma.setListaAccionistas(listaAccionistas);
			}

			
			
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al guardar dictamen en la pantalla AutorizacionPldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
			setearDatosActividadCnbv(forma,request);
		} 
		return mapping.findForward(forma.getForward());
	}
	/**
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void cargarInformacionDireccionTitular(AutorizacionPldForm forma)throws FinanMadridException{
		try {
			  
			  String direccionFinal = "";
			  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S' ", new Long (forma.getIdProsOper()));
			  Domicilios domi = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ?  ", prospecto.getId().getIdAccesorio());
			  
			  if(domi!=null){
				  direccionFinal = "Calle: "+((domi.getCalle()==null)?"":domi.getCalle())+"; No Ext: "+((domi.getNumeroExt()==null)?"":domi.getNumeroExt())+"; Ciudad: "+
				  ((domi.getCatCiudades()==null)?"":domi.getCatCiudades().getDescripcion())+"; Estado: "+((domi.getCatEstados()==null)?"":domi.getCatEstados().getDescripcion())+"; CP: "+((domi.getCp()==null)?"":domi.getCp());
			  
				  forma.setDireccionCompleta(direccionFinal);
			  
				  if(domi.getCatCiudades()!=null){
					  if(domi.getCatCiudades().getLocalidad()!=null){
						  forma.setLocalidadCnbvTxt(domi.getCatCiudades().getLocalidad().toString());
					  }
				  }
			  }
			  if(forma.getLocalidadCnbvTxt()==null)
				  forma.setLocalidadCnbvTxt("");
			  
//			  FmatfTpldValidacion fmatfTpld = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 1  and idTipoPerPld = 1 ", new Long(forma.getIdProsOper()));
//			  if(fmatfTpld != null){
					  //forma.setLocalidadCnbv((fmatfTpld.getLocalidad()==null)?forma.getLocalidadCnbvTxt():fmatfTpld.getLocalidad().toString());
					  //forma.setComboPeps((fmatfTpld.getFmatfTCatPeps()==null)?1L:fmatfTpld.getFmatfTCatPeps().getIdPeps());
					  //forma.setAclaracion((fmatfTpld.getAclaracionPeps()==null)?"":fmatfTpld.getAclaracionPeps());
					  //forma.setAclaracionTxt((fmatfTpld.getAclaracionPeps()==null)?"":fmatfTpld.getAclaracionPeps());
					  //forma.setClaveActividad((fmatfTpld.getClaveActividad()==null)?"":fmatfTpld.getClaveActividad());
//			  }else{
//				  forma.setLocalidadCnbv((forma.getLocalidadCnbvTxt()==null)?"":forma.getLocalidadCnbvTxt());
//			  }
					  
				} catch (Exception e) {
					throw new FinanMadridException(e, "error.general", "Error en cargarInformacionDireccionTitular.");
			}
	  }
	/**
	 * setea la informacion del titular en pantalla
	 * @param forma
	 * @throws FinanMadridException
	 */
	public void cargarInformacionTitular(AutorizacionPldForm forma)throws FinanMadridException{
		try {
			if(forma.getIdProsOper()!=null){
				VwClientesProspecto vwClientesProspecto =(VwClientesProspecto)getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
				forma.setNombreTitularCompleto(vwClientesProspecto.getNombreCompletoN());
				
				CatRoles catRoles =(CatRoles)getSiafaManejador().findUniqueByProperties(CatRoles.class, "idRol = ? ", TipoPersonaSolicitud.TITULAR.getId());
				forma.setRolTitular(catRoles.getDescripcion());
				
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", new Long(forma.getIdProsOper()));
				CatStatusOperacion catStatusOperacion = (CatStatusOperacion) getSiafaManejador().findUniqueByProperties(CatStatusOperacion.class, "cveStatus = ?", prospectoOperaciones.getCatStatusOperacion().getCveStatus());
				forma.setEstatusGeneral("Estatus: "+catStatusOperacion.getDescripcion());
				
				FmatfTpldValidacion fmatfTpld = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 1 and idTipoPerPld = 1 ", new Long(forma.getIdProsOper()));
				if(fmatfTpld != null){
					
					if(fmatfTpld.getFmatfTcatClasificacionRies() != null){
						forma.setComboClasificacion(fmatfTpld.getFmatfTcatClasificacionRies().getIdClasificacion());
					}
					//forma.setComboEstatusRestringidasT(fmatfTpld.getFmatfTcatCoincidenciasRegi().getIdCoincidencias());
					//forma.setComboEstatusValidacionT(fmatfTpld.getFmatfTcatValidacionIdentif().getIdValidacion());
//					forma.setComboClasificacion(fmatfTpld.getFmatfTcatClasificacionRies().getIdClasificacion());
//					if(fmatfTpld.getFmatfTCatPeps()!= null){
//						forma.setComboPeps(fmatfTpld.getFmatfTCatPeps().getIdPeps());
//						forma.setAclaracion((fmatfTpld.getAclaracionPeps()==null)?"":fmatfTpld.getAclaracionPeps());
//						forma.setAclaracionTxt(fmatfTpld.getAclaracionPeps());
//					}
					//forma.setLocalidadCnbvTxt((fmatfTpld.getLocalidad()==null)?"":fmatfTpld.getLocalidad());
					//forma.setClaveActividadTxt((fmatfTpld.getClaveActividad()==null)?"":fmatfTpld.getClaveActividad());
					forma.setDictamen(fmatfTpld.getDictamen());
					//forma.setTotalWeightTxt((fmatfTpld.getPesoTotal()==null)?"":fmatfTpld.getPesoTotal().toString());
				}
				
				
				
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargarInformacionTitular.");
		}
	}
	/**
	 * setea la informacion del aval en pantalla
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public void cargarInformacionAval(AutorizacionPldForm forma)throws FinanMadridException{
		try {
			if(forma.getIdProsOper()!=null){
				  List<Prospecto> prospecto = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S' ", new Long(forma.getIdProsOper()));
				  if(!prospecto.isEmpty()){
					  
				boolean numeroAval = false;	  
				for (Prospecto elemento : prospecto) {
					
					if(numeroAval == false){
						FmatfTpldValidacion pldTipoAval1 = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 2 and idTipoPerPld = 2 ", new Long(forma.getIdProsOper()));
						  if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(elemento.getId().getCatAccesorios().getTipoAccesorio())){
								Fisicas fisicas =(Fisicas)getSiafaManejador().findUniqueByProperties(Fisicas.class, "idPersona = ? ", elemento.getId().getIdPersona());
								forma.setNombreAvalCompleto(fisicas.getNombreCompletoN());
						  }else if (new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(elemento.getId().getCatAccesorios().getTipoAccesorio())) {
								Morales morales =(Morales)getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", elemento.getId().getIdPersona());
								forma.setNombreAvalCompleto(morales.getRazonSocial());
						  }
								CatRoles catRoles =(CatRoles)getSiafaManejador().findUniqueByProperties(CatRoles.class, "idRol = ? ", TipoPersonaSolicitud.AVAL.getId());
								forma.setRolAval(catRoles.getDescripcion());
								if(pldTipoAval1 != null){
								FmatfTpldValidacion fmatfTpld = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 2 and idTipoPerPld = 2 ", new Long(forma.getIdProsOper()));
								    if(fmatfTpld != null){
								    	if(fmatfTpld.getFmatfTcatCoincidenciasRegi()!=null){
										forma.setComboEstatusRestringidasA(fmatfTpld.getFmatfTcatCoincidenciasRegi().getIdCoincidencias());
								    	}
								    	if(fmatfTpld.getFmatfTcatValidacionIdentif()!=null){
										forma.setComboEstatusValidacionA(fmatfTpld.getFmatfTcatValidacionIdentif().getIdValidacion());
								    	}
								    }
								} 
							numeroAval = true;
							continue;
					}
					if(numeroAval == true){		
							
								  if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(elemento.getId().getCatAccesorios().getTipoAccesorio())){
										Fisicas fisicas =(Fisicas)getSiafaManejador().findUniqueByProperties(Fisicas.class, "idPersona = ? ", elemento.getId().getIdPersona());
										forma.setNombreAvalCompleto2(fisicas.getNombreCompletoN());
								  }else if (new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(elemento.getId().getCatAccesorios().getTipoAccesorio())) {
										Morales morales =(Morales)getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", elemento.getId().getIdPersona());
										forma.setNombreAvalCompleto2(morales.getRazonSocial());
								  }
										CatRoles catRoles2 =(CatRoles)getSiafaManejador().findUniqueByProperties(CatRoles.class, "idRol = ? ", TipoPersonaSolicitud.AVAL.getId());
										forma.setRolAval2(catRoles2.getDescripcion());
										
										FmatfTpldValidacion fmatfTpld = (FmatfTpldValidacion) getSiafaManejador().findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 2 and idTipoPerPld = 3 ", new Long(forma.getIdProsOper()));
										   if(fmatfTpld != null){
											   if(fmatfTpld.getFmatfTcatCoincidenciasRegi()!=null){
												  forma.setComboEstatusRestringidasA2(fmatfTpld.getFmatfTcatCoincidenciasRegi().getIdCoincidencias());
												}
											   if(fmatfTpld.getFmatfTcatValidacionIdentif()!=null){
												  forma.setComboEstatusValidacionA2(fmatfTpld.getFmatfTcatValidacionIdentif().getIdValidacion());
											   }
										   }
					
					}
				}//for
				
		        }
				}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargarInformacionAval.");
		}
	}
	/**
	 * setea la informacion economica del titular en pantalla
	 * @param forma
	 * @throws FinanMadridException
	 */
	public void cargarActividadEconomicaTitular(AutorizacionPldForm forma)throws FinanMadridException{
		try {
			if(forma.getIdProsOper()!=null){
				  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in(4,9) and statusActivo = 'S' ", new Long (forma.getIdProsOper()));
				  Prospecto prospectoEmpleo = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' ", new Long(forma.getIdProsOper()));
				 
				  if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(prospecto.getId().getCatAccesorios().getTipoAccesorio())){
					  Empleos empleos =(Empleos)getSiafaManejador().findUniqueByProperties(Empleos.class, "idEmpleo = ? ", prospectoEmpleo.getId().getIdAccesorio());
					  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
					  if(prospectosFisicos.getCatProfesiones()!=null){
						  CatProfesiones catProfesiones = (CatProfesiones) getSiafaManejador().findUniqueByProperties(CatProfesiones.class, "cveProfesion = ? ", prospectosFisicos.getCatProfesiones().getCveProfesion());
						  forma.setProfesionTitular(catProfesiones.getDescripcion());
					  }else{
						  forma.setProfesionTitular("");
				      }
					    forma.setPuestoTitular((empleos.getPuesto()==null)?"":empleos.getPuesto());
						forma.setTipoContratoTitular((empleos.getCatTiposContrato()==null)?"":empleos.getCatTiposContrato().getDescripcion());
						forma.setEmpresaTitular((empleos.getNombre()==null)?"":empleos.getNombre());
						forma.setGiroTitular((empleos.getCatActividades()==null)?"":empleos.getCatActividades().getDescripcion());
						forma.setActividadTitular((empleos.getGiro()==null)?"":empleos.getGiro());
						
						cargarActividadEconomicaOrigenFisica(forma);
						
				  }else if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(prospecto.getId().getCatAccesorios().getTipoAccesorio())){
					  Prospecto idAccesorio = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 15 and statusActivo = 'S' ", new Long (forma.getIdProsOper()));
					  Prospecto idPersonaMoral = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' ", new Long (forma.getIdProsOper()));
					  Morales razonSocial = (Morales) getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", idPersonaMoral.getId().getIdPersona());

					        forma.setProfesionTitular("");
							forma.setPuestoTitular("");
							forma.setTipoContratoTitular("");
							forma.setEmpresaTitular(razonSocial.getRazonSocial());
						  if(idAccesorio!= null){
							  InfEconomicaMoral infEconomicaMoral = (InfEconomicaMoral) getSiafaManejador().findUniqueByProperties(InfEconomicaMoral.class, "idIem = ? ", idAccesorio.getId().getIdAccesorio());
							  CatClavesBanxico claveBanxico = (CatClavesBanxico) getSiafaManejador().findUniqueByProperties(CatClavesBanxico.class, "cveClaveBanxico = ? ", infEconomicaMoral.getCatClavesBanxico().getCveClaveBanxico());
							  CatTiposBanxico tiposBanxico = (CatTiposBanxico) getSiafaManejador().findUniqueByProperties(CatTiposBanxico.class, "cveTipoBanxico = ? ", claveBanxico.getCatTiposBanxico().getCveTipoBanxico());
								forma.setGiroTitular(claveBanxico.getNombreBanxico());
								forma.setActividadTitular(tiposBanxico.getTipoBanxico());
		
						  }else{
								forma.setGiroTitular("");
								forma.setActividadTitular("");
						  }
						  cargarActividadEconomicaOrigenMoral(forma);
				  }
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar cargarActividadEconomicaTitular.");
		}
	}
	/**
	 * setea la informacion economica del titular en pantalla
	 * @param forma
	 * @throws FinanMadridException
	 */
	public void cargarActividadEconomicaOrigenFisica(AutorizacionPldForm forma)throws FinanMadridException{
		try {
			if(forma.getIdProsOper()!=null){
				InfEconomicaFisica infEconomicaFisica = new InfEconomicaFisica();
				  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio =? and statusActivo = 'S' ", 
						  						new Long (forma.getIdProsOper()),new Long(TipoAccesorio.INFORMACION_ECONOMICA_FISICA.getIdLong()));
				  
				  if (prospecto != null){
					  infEconomicaFisica = (InfEconomicaFisica) getSiafaManejador().findById(prospecto.getId().getIdAccesorio(), InfEconomicaFisica.class);
				  }
				  
				  
				  FmatfTCatOrigenRecursos catalogo = new FmatfTCatOrigenRecursos();						
				  if(infEconomicaFisica.getIdOrigenRecursos() != null){
					  
					 catalogo =  (FmatfTCatOrigenRecursos )getSiafaManejador().findById(infEconomicaFisica.getIdOrigenRecursos(), FmatfTCatOrigenRecursos.class);
					 System.out.println(catalogo.getDescripcion());
					 
					 if(infEconomicaFisica.getIdOrigenRecursos()==10)
					 	forma.setDescripcionOrigenRecursos(catalogo.getDescripcion() + ": " + infEconomicaFisica.getDetalleOrigenOtros());
					 else
						 forma.setDescripcionOrigenRecursos(catalogo.getDescripcion());
					 
				  }else
					  forma.setDescripcionOrigenRecursos("");
			}System.out.println("ORIGEN:" + forma.getDescripcionOrigenRecursos());
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar cargarActividadEconomicaTitular.");
		}
	}
	/**
	 * setea la informacion economica del titular en pantalla
	 * @param forma
	 * @throws FinanMadridException
	 */
	public void cargarActividadEconomicaOrigenMoral(AutorizacionPldForm forma)throws FinanMadridException{
		try {
			if(forma.getIdProsOper()!=null){
				InfEconomicaMoral infEconomica= new InfEconomicaMoral();
				  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio =? and statusActivo = 'S' ", 
						  						new Long (forma.getIdProsOper()),new Long(TipoAccesorio.INFORMACION_ECONOMICA_MORAL.getIdLong()));
				  
				  if (prospecto != null){
					  infEconomica = (InfEconomicaMoral) getSiafaManejador().findById(prospecto.getId().getIdAccesorio(), InfEconomicaMoral.class);
				  }
				  
				  
				  FmatfTCatOrigenRecursos catalogo = new FmatfTCatOrigenRecursos();						
				  if(infEconomica.getIdOrigenRecursos() != null){
					  
					 catalogo =  (FmatfTCatOrigenRecursos )getSiafaManejador().findById(infEconomica.getIdOrigenRecursos(), FmatfTCatOrigenRecursos.class);
					 System.out.println(catalogo.getDescripcion());
					 
					 if(infEconomica.getIdOrigenRecursos()==10)
					 	forma.setDescripcionOrigenRecursos(catalogo.getDescripcion() + ": " + infEconomica.getDetalleOrigenOtros());
					 else
						 forma.setDescripcionOrigenRecursos(catalogo.getDescripcion());
					 
				  }else
					  forma.setDescripcionOrigenRecursos("");
			}System.out.println("ORIGEN MORAL:" + forma.getDescripcionOrigenRecursos());
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar cargarActividadEconomicaTitular.");
		}
	}
	/**
	 * setea la informacion economica del Aval en pantalla
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public void cargarActividadEconomicaAval(AutorizacionPldForm forma)throws FinanMadridException{
		try {
			if(forma.getIdProsOper()!=null){
				List<Prospecto> prospectoEmpleo = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' ", new Long(forma.getIdProsOper()));

				  if(!prospectoEmpleo.isEmpty()){
					  boolean numeroAval = false;
					  Long tipoAccesorio = 0L;
					  Long idAccesorio = 0L;
					  for (Prospecto elemento : prospectoEmpleo) {
						  if(numeroAval == false){
						  Empleos empleos =(Empleos)getSiafaManejador().findUniqueByProperties(Empleos.class, "idEmpleo = ?", elemento.getId().getIdAccesorio());
						 
						Prospecto prosF = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento.getId().getIdPersona());
						Prospecto prosM = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento.getId().getIdPersona());

						if(prosF != null){
							tipoAccesorio = prosF.getId().getCatAccesorios().getTipoAccesorio();
							idAccesorio = prosF.getId().getIdAccesorio();
						}else if (prosM != null){
							tipoAccesorio = prosM.getId().getCatAccesorios().getTipoAccesorio();
							idAccesorio = prosM.getId().getIdAccesorio();
											
						}

						  
						  if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(tipoAccesorio)){
							  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", idAccesorio);
							  if(prospectosFisicos.getCatProfesiones() != null){
								  CatProfesiones catProfesiones = (CatProfesiones) getSiafaManejador().findUniqueByProperties(CatProfesiones.class, "cveProfesion = ? ", prospectosFisicos.getCatProfesiones().getCveProfesion());
									forma.setProfesionAval(catProfesiones.getDescripcion());
							  }
								forma.setPuestoAval((empleos.getPuesto()==null)?"":empleos.getPuesto());
								forma.setTipoContratoAval((empleos.getCatTiposContrato()==null)?"":empleos.getCatTiposContrato().getDescripcion());
								forma.setEmpresaAval((empleos.getNombre()==null)?"":empleos.getNombre());
								forma.setGiroAval((empleos.getCatActividades()==null)?"":empleos.getCatActividades().getDescripcion());
								forma.setActividadAval((empleos.getGiro()==null)?"":empleos.getGiro());
								
						  }else if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(tipoAccesorio)){
//								forma.setProfesionAval((empleos.getPuesto()==null)?"":empleos.getPuesto());
//								forma.setPuestoAval((empleos.getGiro()==null)?"":empleos.getGiro());
//								forma.setTipoContratoAval((empleos.getCatTiposContrato()==null)?"":empleos.getCatTiposContrato().getDescripcion());
//								forma.setEmpresaAval((empleos.getNombre()==null)?"":empleos.getNombre());
//								forma.setGiroAval((empleos.getCatActividades()==null)?"":empleos.getCatActividades().getDescripcion());
//								forma.setActividadTitular((empleos.getGiro()==null)?"":empleos.getGiro());
						  }
						  numeroAval = true;
						  continue;
					  }else if(numeroAval == true){
							  
					     		Empleos empleos2 =(Empleos)getSiafaManejador().findUniqueByProperties(Empleos.class, "idEmpleo = ?", elemento.getId().getIdAccesorio());

								Prospecto prosF = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento.getId().getIdPersona());
								Prospecto prosM = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento.getId().getIdPersona());

								if(prosF != null){
									tipoAccesorio = prosF.getId().getCatAccesorios().getTipoAccesorio();
									idAccesorio = prosF.getId().getIdAccesorio();
								}else if (prosM != null){
									tipoAccesorio = prosM.getId().getCatAccesorios().getTipoAccesorio();
									idAccesorio = prosM.getId().getIdAccesorio();
													
								}
							  
							  if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(tipoAccesorio)){
								  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", idAccesorio);
								  if(prospectosFisicos.getCatProfesiones() != null){
									  CatProfesiones catProfesiones = (CatProfesiones) getSiafaManejador().findUniqueByProperties(CatProfesiones.class, "cveProfesion = ? ", prospectosFisicos.getCatProfesiones().getCveProfesion());
										forma.setProfesionAval2((catProfesiones.getDescripcion()==null)?"":catProfesiones.getDescripcion());
								  }else{
										forma.setProfesionAval2("");
								  }
									forma.setPuestoAval2((empleos2.getPuesto()==null)?"":empleos2.getPuesto());
									forma.setTipoContratoAval2((empleos2.getCatTiposContrato()==null)?"":empleos2.getCatTiposContrato().getDescripcion());
									forma.setEmpresaAval2((empleos2.getNombre()==null)?"":empleos2.getNombre());
									forma.setGiroAval2((empleos2.getCatActividades()==null)?"":empleos2.getCatActividades().getDescripcion());
									forma.setActividadAval2((empleos2.getGiro()==null)?"":empleos2.getGiro());
									
							  }else if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(tipoAccesorio)){
//									forma.setProfesionAval2((empleos2.getPuesto()==null)?"":empleos2.getPuesto());
//									forma.setPuestoAval2((empleos2.getGiro()==null)?"":empleos2.getGiro());
//									forma.setTipoContratoAval2((empleos2.getCatTiposContrato()==null)?"":empleos2.getCatTiposContrato().getDescripcion());
//									forma.setEmpresaAval2((empleos2.getNombre()==null)?"":empleos2.getNombre());
//									forma.setGiroAval2((empleos2.getCatActividades()==null)?"":empleos2.getCatActividades().getDescripcion());
//									forma.setActividadTitular("");
							  }
							  
						  }
					}
			}
				  
				  
				  /////////////////////////////////////

	  List<Prospecto> prospectoEmpleo2 = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 15 and statusActivo = 'S' ", new Long(forma.getIdProsOper()));
				  
	  if(!prospectoEmpleo2.isEmpty()){
		  boolean numeroAval = false;
		  Long tipoAccesorio = 0L;
		  for (Prospecto elemento2 : prospectoEmpleo2) {
			  if(numeroAval == false){
			 
			Prospecto prosM = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento2.getId().getIdPersona());

			if (prosM != null){
				tipoAccesorio = prosM.getId().getCatAccesorios().getTipoAccesorio();
			}
			
			 if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(tipoAccesorio)){
				  InfEconomicaMoral infEconomicaMoral2 = (InfEconomicaMoral) getSiafaManejador().findUniqueByProperties(InfEconomicaMoral.class, "idIem = ? ", elemento2.getId().getIdAccesorio());
				  CatClavesBanxico claveBanxico2 = (CatClavesBanxico) getSiafaManejador().findUniqueByProperties(CatClavesBanxico.class, "cveClaveBanxico = ? ", infEconomicaMoral2.getCatClavesBanxico().getCveClaveBanxico());
				  CatTiposBanxico tiposBanxico2 = (CatTiposBanxico) getSiafaManejador().findUniqueByProperties(CatTiposBanxico.class, "cveTipoBanxico = ? ", claveBanxico2.getCatTiposBanxico().getCveTipoBanxico());
				  Morales morales2 =(Morales)getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", prosM.getId().getIdPersona());
				  forma.setEmpresaAval(morales2.getRazonSocial());
				  forma.setGiroAval(claveBanxico2.getNombreBanxico());
				  forma.setActividadAval(tiposBanxico2.getTipoBanxico());
				  
			  }
			  numeroAval = true;
			  continue;
		  }else if(numeroAval == true){
				  
					Prospecto prosM = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' and id.idPersona = ? ", new Long(forma.getIdProsOper()), elemento2.getId().getIdPersona());

					if (prosM != null){
						tipoAccesorio = prosM.getId().getCatAccesorios().getTipoAccesorio();
					}
				  
					if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(tipoAccesorio)){
						  InfEconomicaMoral infEconomicaMoral3 = (InfEconomicaMoral) getSiafaManejador().findUniqueByProperties(InfEconomicaMoral.class, "idIem = ? ", elemento2.getId().getIdAccesorio());
						  CatClavesBanxico claveBanxico3 = (CatClavesBanxico) getSiafaManejador().findUniqueByProperties(CatClavesBanxico.class, "cveClaveBanxico = ? ", infEconomicaMoral3.getCatClavesBanxico().getCveClaveBanxico());
						  CatTiposBanxico tiposBanxico3 = (CatTiposBanxico) getSiafaManejador().findUniqueByProperties(CatTiposBanxico.class, "cveTipoBanxico = ? ", claveBanxico3.getCatTiposBanxico().getCveTipoBanxico());
						  Morales morales3 =(Morales)getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", prosM.getId().getIdPersona());
						  forma.setEmpresaAval2(morales3.getRazonSocial());
						  forma.setGiroAval2(claveBanxico3.getNombreBanxico());
						  forma.setActividadAval2(tiposBanxico3.getTipoBanxico());
				   }
				  
			  }
		}
}
				  
				/////////////////////////////////////////////  
				  
				  
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar cargarActividadEconomicaAval.");
		}
	}
	
	/**
	 * carga las listas desplegables en el inicio de la pantalla
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void cargarCombos(AutorizacionPldForm forma)throws FinanMadridException{
		try {
			forma.setListaEstatusRestringidas(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTcatCoincidenciasRegi.class, "idCoincidencias", "descripcion"));
			cambiarOrdenComboClasificacion(forma);
			cambiarOrdenComboEstatusValidacion(forma);
			forma.setListaPeps(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPeps.class, "idPeps", "descripcionPeps"));
			
			if(forma.getComboClasificacion() != null){
				forma.setBloquea(0L);
				if(!forma.getComboClasificacion().equals(3L)){
					forma.setBloquea(1L);
				}
			}

			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar combos.");
		}
	}
	/**
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings({"unchecked" })
	private void cambiarOrdenComboClasificacion(AutorizacionPldForm forma)throws FinanMadridException{
		try {
			forma.setListaClasificacion(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTcatClasificacionRies.class, "idClasificacion", "descripcion",Order.asc("idClasificacion")));
			List<ClaveDescripcion> lista1 = (List<ClaveDescripcion>)getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTcatClasificacionRies.class, "idClasificacion", "descripcion");
			Object array1 [] = lista1.toArray();
			Object array2 [] = new Object[5];
			array2[0]=array1[1];
			array2[1]=array1[0];
			array2[2]=array1[2];
			array2[3]=array1[3];
			array2[4]=array1[4];
			
			List lista2 = new ArrayList<ClaveDescripcion>();
			lista2 = Arrays.asList(array2);
			forma.setListaOrganizaComboClasi(lista2);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "cambiarOrdenComboClasificacion.");
		}
	}
	/**
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings({"unchecked" })
	private void cambiarOrdenComboEstatusValidacion(AutorizacionPldForm forma)throws FinanMadridException{
		try {
			forma.setListaEstatusValidacion(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTcatValidacionIdentif.class, "idValidacion", "descripcion",Order.asc("idValidacion")));
			List<ClaveDescripcion> lista1 = (List<ClaveDescripcion>)getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTcatValidacionIdentif.class, "idValidacion", "descripcion");
			Object array1 [] = lista1.toArray();
			Object array2 [] = new Object[5];
			array2[0]=array1[2];
			array2[1]=array1[0];
			array2[2]=array1[1];
			array2[3]=array1[3];
			array2[4]=array1[4];

			List lista2 = new ArrayList<ClaveDescripcion>();
			lista2 = Arrays.asList(array2);
			forma.setListaOrganizaComboValida(lista2);

		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "cambiarOrdenComboEstatusValidacion.");
		}
	}
	/**
	 * 
	 * @param form
	 * @param request
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private void setearDatosActividadCnbv(AutorizacionPldForm form,HttpServletRequest request)throws FinanMadridException{
		try {
			
			List<FmatfTCatActividadEcoCnbv> fmatfTCatActividadEcoCnbvlist = (List<FmatfTCatActividadEcoCnbv>) getSiafaManejador().findByProperties(FmatfTCatActividadEcoCnbv.class, "idActividadEcoCnbv <> 0 ");
			for (FmatfTCatActividadEcoCnbv elem : fmatfTCatActividadEcoCnbvlist) {
				ActividadClientePldBean bean = new  ActividadClientePldBean();
				bean.setClaveActividadEconomica(elem.getClaveActividad());
				bean.setDescripcionActividadEconomica(elem.getDescripcionActividad());
				form.getActividadEconomicaList().add(bean);
			}
			request.setAttribute("actividadEconomicaList", form.getActividadEconomicaList());
	    }catch(Exception e){
	    	e.printStackTrace();
	    }
	}
	/**
	 * realiza la transformacion de un contrato en idOper
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void convierteContratoEnSolicitud(AutorizacionPldForm forma)throws FinanMadridException{
		try {
			  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", forma.getNumeroContrato());
			  if(operaciones != null){
				  forma.setIdProsOper(operaciones.getProspectoOperaciones().getIdProsOper().toString());
			  }
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en convierteContratoEnSolicitud.");
		}
	}
	
	
	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}


}