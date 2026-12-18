	package finanmadrid.actions.seguimiento;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoEstatusSeguimientoOperaciones;
import finanmadrid.dominio.catalogos.SeguimientoOperaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.seguimiento.SeguimientoOperacionesForm;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTAsignaOperUsuario;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTBitacoraSeguimOper;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTCatObs;
import finanmadrid.persistencia.pojo.wfSeguimiento.SQLBitacoraSeguimiento;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.mail.SMTPTempAN;
import hildebrando.framework.util.mail.SMTPTempFP;

public class SeguimientoOperacionesAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(SeguimientoOperacionesAction.class);
	
	private SeguimientoOperaService seguimientoOperaManejador;
	
	/**
	 * 
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	private boolean validacionPerfil(SeguimientoOperacionesForm forma)throws FinanMadridException{

		if(seguimientoOperaManejador.validaVistaCompleta(forma.getUser().getIdUsuario())){
			return true;
		}else{
			return false;
		}
	}
	
	/** 
	 * carga el combo de oficinas
	 * @param forma
	 * @throws FinanMadridException
	 */

	
	/** 
	 * carga el combo de rechazos
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private void cargarComboCatObs(SeguimientoOperacionesForm forma)throws FinanMadridException{
		try {
			List<FmatfTCatObs> lista = (List<FmatfTCatObs>) siafaManejador.findAll(FmatfTCatObs.class);
			
			forma.getLstCategoObserva().add(new FmatfTCatObs(new Short("0"),"  --- Seleccionar ---  "));
			forma.getLstCategoObserva().addAll((List<FmatfTCatObs>)lista);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		SeguimientoOperacionesForm forma = (SeguimientoOperacionesForm) baseForm;
		
		
		if(validacionPerfil(forma)){
			forma.setMostrarCompleto(true);
		} else {
			forma.setMostrarCompleto(false);
		}
		
		if (forma.getOp() != null) {
			Logger.log(Logger.INFO, getClass().getName() + " user: " + forma.getUsr() + " op: " + forma.getOp());
			if (forma.getOp().equals("Seguimiento")){
				log.info("-Usuario: "+forma.getUsr()+"- Consultar datos en  Formato Pago...");
				
				
				
			/////contadores
                int conteoPendienteRevisar = 0;
                int conteoRevision = 0;
                int conteoRevisaConObservaciones = 0;
                int conteoRevisaSinObservaciones = 0;
          	
				
				List<SQLBitacoraSeguimiento> listaSeg = null;
				//puede ver operaciones con estatus 1-'PENDIENTE DE REVISAR', 2-'EN REVISION', 3-'REVISA CON OBSERVACIONES'
				if(forma.isMostrarCompleto())
					listaSeg = seguimientoOperaManejador.lstSolicitudes(SiafaConstantes.SEGUIM_PENDIENTE_DE_REVISAR+"," + SiafaConstantes.SEGUIM_EN_REVISION+"," +
							SiafaConstantes.SEGUIM_REVISA_CON_OBSERVACIONES);
				
				else		//solo puede ver operaciones con observaciones.
					listaSeg = seguimientoOperaManejador.lstSolicitudes(SiafaConstantes.SEGUIM_REVISA_CON_OBSERVACIONES.toString());
				
				forma.setLstSeguimiento(listaSeg);
				
				
                conteoPendienteRevisar = obtenerConteosOperaciones(TipoEstatusSeguimientoOperaciones.PENDIENTE_DE_REVISAR.getId());
                conteoRevision = obtenerConteosOperaciones(TipoEstatusSeguimientoOperaciones.EN_REVISION.getId());
                conteoRevisaConObservaciones = obtenerConteosOperaciones(TipoEstatusSeguimientoOperaciones.REVISA_CON_OBSERVACIONES.getId());
                conteoRevisaSinObservaciones = obtenerConteosOperaciones(TipoEstatusSeguimientoOperaciones.REVISA_SIN_OBSERVACIONES.getId());
              
                forma.setConteoOperaciones("Pendiente de revisar: "+conteoPendienteRevisar+" En Revisión: "+conteoRevision+"     Revisa con observaciones: "+conteoRevisaConObservaciones+"     Revisa sin observaciones: "+conteoRevisaSinObservaciones);
				
			} 
			else if (forma.getOp().equals("consultaExp")){
				forma.setObservacion("SE ASIGNA A USUARIO DE MESA DE CONTROL PARA REVISION");
				forma.setCboCatObservacion(null);
				
				registraBitacora(SiafaConstantes.SEGUIMIENTO_AREA_MESA,forma, SiafaConstantes.SEGUIM_EN_REVISION);
				//asignacion de operacion con usuario de mesa
				actualizaUsuarioAtiende(forma.getIdProsOper(), forma.getIdUsr(), forma.getIdBitSeg());
				
				forma.setForward("DOCUM");
				request.setAttribute("idProsOper", forma.getIdProsOper());
				request.setAttribute("idBitSeg", null);
				request.setAttribute("op", "consultaExp");
			}
			
			 else if(forma.getOp().equals("Finalizar")){
					RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ACTUALIZAR");
					forma.setObservacion("FINALIZA REVISION");
					registraBitacora(SiafaConstantes.SEGUIMIENTO_AREA_MESA,forma, SiafaConstantes.SEGUIM_REVISA_SIN_OBSERVACIONES);
					
					//actualiza con usuario de mesa que esta
					actualizaUsuarioAtiende(forma.getIdProsOper(), forma.getIdUsr(), forma.getIdBitSeg());
					registrarMensajes(request, SiafaMessageFactory.createActionMessages("seguimiento.observacion.guardar"));
					forma.setMensaje(SiafaConstantes.FORMATOPAGO_AREA1);
					forma.setForward("EXITO");
					
					List<SQLBitacoraSeguimiento> listaSeg = null;
					if(forma.isMostrarCompleto())
						listaSeg = seguimientoOperaManejador.lstSolicitudes(SiafaConstantes.SEGUIM_PENDIENTE_DE_REVISAR+"," + SiafaConstantes.SEGUIM_EN_REVISION+"," +
								SiafaConstantes.SEGUIM_REVISA_CON_OBSERVACIONES);
					
					else		//solo puede ver operaciones con observaciones.
						listaSeg = seguimientoOperaManejador.lstSolicitudes(SiafaConstantes.SEGUIM_REVISA_CON_OBSERVACIONES.toString());
					
					forma.setLstSeguimiento(listaSeg);
					tiempo.imprimirConTiempos();
			} 
			 else if(forma.getOp().equals("EnviarAMesa")){
				 	forma.setObservacion("SE DEVUELVE A USUARIO DE MESA PARA REVISION");
					forma.setCboCatObservacion(null);
					
					//antes de generar un nuevo id busca el usuario que guardo el registro actual
					FmatfTAsignaOperUsuario  asignacion = new FmatfTAsignaOperUsuario ();
					asignacion=seguimientoOperaManejador.buscaUsuarioObservacion(forma.getIdBitSeg()); 
					
					RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ENVIAR_MESA");
					registraBitacora(SiafaConstantes.SEGUIMIENTO_AREA_MESA,forma, SiafaConstantes.SEGUIM_EN_REVISION);
					
					//guarda con usuario de mesa que envio comentario
					actualizaUsuarioAtiende(forma.getIdProsOper(), asignacion.getIdUsuario(), forma.getIdBitSeg());
					registrarMensajes(request, SiafaMessageFactory.createActionMessages("seguimiento.observacion.guardar"));
					forma.setMensaje(SiafaConstantes.FORMATOPAGO_AREA1);
					forma.setForward("EXITO");
					
					List<SQLBitacoraSeguimiento> listaSeg = null;
					if(forma.isMostrarCompleto())
						listaSeg = seguimientoOperaManejador.lstSolicitudes(SiafaConstantes.SEGUIM_PENDIENTE_DE_REVISAR+"," + SiafaConstantes.SEGUIM_EN_REVISION+"," +
								SiafaConstantes.SEGUIM_REVISA_CON_OBSERVACIONES);
					
					else		//solo puede ver operaciones con observaciones.
//						listaSeg = seguimientoOperaManejador.lstSolicitudes("SEGUIM_REVISA_CON_OBSERVACIONES");
						listaSeg = seguimientoOperaManejador.lstSolicitudes(SiafaConstantes.SEGUIM_REVISA_CON_OBSERVACIONES.toString());
					
					
					forma.setLstSeguimiento(listaSeg);
					forma.setRadDevuelveOp("0");
					
					ProspectoOperaciones po =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", forma.getIdProsOper());
					Operaciones op = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", forma.getIdProsOper());
					VwClientesProspecto vcp = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", forma.getIdProsOper());
					DatosPerNiveles dpn = (DatosPerNiveles) siafaManejador.findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", po.getDatosPerNiveles().getIdDatosPerNivel());
					CatNivel1 cn = new CatNivel1();
					if(dpn != null){
						cn = (CatNivel1) siafaManejador.findUniqueByProperties(CatNivel1.class, "id.idNivel1 = ?", dpn.getCatNivel1().getId().getIdNivel1());
					}
					
					RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) siafaManejador.findUniqueByProperties(RelUsuarioNivel.class, "catUsuarios.idUsuario = ?", forma.getUser().getIdUsuario());
					DatosPerNiveles dpn2 = (DatosPerNiveles) siafaManejador.findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", relUsuarioNivel.getDatosPerNiveles().getIdDatosPerNivel());
					
					try{
						enviarCorreoFix(op.getNumeroContrato(), cn.getDescripcion(), vcp.getNombreCompletoN(), dpn2.getNombreCompletoN());
						registrarMensajes(request, SiafaMessageFactory.createActionMessages("seguimiento.observacion.guardar"));	
					}catch(Exception ex){
						registrarMensajes(request, SiafaMessageFactory.createActionMessages("seguimiento.observacion.error.mail"));
					}
					tiempo.imprimirConTiempos();
			} 
			
			else if(forma.getOp().equals("Observaciones")){
					RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ACTUALIZAR");
					
					forma.setForward("CARGA_OBS");
					cargarComboCatObs(forma);
					
					tiempo.imprimirConTiempos();
			} 
				else if(forma.getOp().equals("MostrarHistoria")){
					RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ACTUALIZAR");
					forma.setLstHistObservaciones(seguimientoOperaManejador.obtenerHistorialObservaciones(forma.getIdProsOper())) ;
					forma.setForward("MOSTRAR_HISTORIA");
				
					tiempo.imprimirConTiempos();
			}
			else if(forma.getOp().equals("guardaObs")){
					RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ACTUALIZAR");
					
					ProspectoOperaciones po =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper().toString()));
					Operaciones op = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", Parser.mkLong(forma.getIdProsOper().toString()));
					VwClientesProspecto vcp = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", Parser.mkLong(forma.getIdProsOper().toString()));
					DatosPerNiveles dpn = (DatosPerNiveles) siafaManejador.findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", po.getDatosPerNiveles().getIdDatosPerNivel());
					CatNivel1 cn = new CatNivel1();
					if(dpn != null){
						cn = (CatNivel1) siafaManejador.findUniqueByProperties(CatNivel1.class, "id.idNivel1 = ?", dpn.getCatNivel1().getId().getIdNivel1());
					}
					//aqui debe asignar a usuario que envia obs en lugar de cuando consulta
					RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) siafaManejador.findUniqueByProperties(RelUsuarioNivel.class, "catUsuarios.idUsuario = ?", forma.getUser().getIdUsuario());
					DatosPerNiveles dpn2 = (DatosPerNiveles) siafaManejador.findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", relUsuarioNivel.getDatosPerNiveles().getIdDatosPerNivel());
					
					FmatfTAsignaOperUsuario  asignacion = new FmatfTAsignaOperUsuario ();
					
					registraBitacora(SiafaConstantes.SEGUIMIENTO_AREA_FORMA,forma, SiafaConstantes.SEGUIM_REVISA_CON_OBSERVACIONES);
					//guarda con usuario de mesa 
					actualizaUsuarioAtiende(forma.getIdProsOper(), forma.getIdUsr(), forma.getIdBitSeg());
					try{
						enviarCorreoObs(op.getNumeroContrato(), cn.getDescripcion(), vcp.getNombreCompletoN(), dpn2.getNombreCompletoN(), forma.getCboCatObservacion(), forma.getObservacion());
						registrarMensajes(request, SiafaMessageFactory.createActionMessages("seguimiento.observacion.guardar"));	
					}catch(Exception ex){
						registrarMensajes(request, SiafaMessageFactory.createActionMessages("seguimiento.observacion.error.mail"));
					}
					
					forma.setMensaje(SiafaConstantes.FORMATOPAGO_AREA1);
					forma.setForward("CARGA_OBS");
					cargarComboCatObs(forma);
					tiempo.imprimirConTiempos();
			} 
			else if(forma.getOp().equals("CargaXls")) {
				RegistroTiempos tiempo = new RegistroTiempos("CARGAXLS","CARGASEGUIM");
				String msgError ="HUBO UN PROBLEMA EN LA CARGA DEL ARCHIVO";
				try {
					seguimientoOperaManejador.cargaContratosRevision(forma.getArchivoSeguimiento().getFileName(), forma.getArchivoSeguimiento().getInputStream(), forma.getUser().getIdUsuario());	
				} catch (Exception e) {
					// TODO: handle exception
				}finally{
					List<SQLBitacoraSeguimiento> listaSeg = null;
					//puede ver operaciones con estatus 1-'PENDIENTE DE REVISAR', 2-'EN REVISION', 3-'REVISA CON OBSERVACIONES'
					if(forma.isMostrarCompleto())
						listaSeg = seguimientoOperaManejador.lstSolicitudes(SiafaConstantes.SEGUIM_PENDIENTE_DE_REVISAR+"," + SiafaConstantes.SEGUIM_EN_REVISION+"," +
								SiafaConstantes.SEGUIM_REVISA_CON_OBSERVACIONES);
					else		//solo puede ver operaciones con observaciones.
						listaSeg = seguimientoOperaManejador.lstSolicitudes(SiafaConstantes.SEGUIM_REVISA_CON_OBSERVACIONES.toString());
					
					forma.setLstSeguimiento(listaSeg);

					tiempo.imprimirConTiempos();
				}
			}

		}			
		
		
		forma.setMostrarRepetitivos("");
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
		if("ACTIVO".equals(catParametros.getValor())) {
			forma.setMostrarRepetitivos(catParametros.getValor());
		}
		
	}
	
	
private void registraBitacora (String area,SeguimientoOperacionesForm forma, Short estatusObservacion) throws FinanMadridException{
	ProspectoOperaciones po =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper().toString()));
	Operaciones op = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", Parser.mkLong(forma.getIdProsOper().toString()));
	VwClientesProspecto vcp = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", Parser.mkLong(forma.getIdProsOper().toString()));
	DatosPerNiveles dpn = (DatosPerNiveles) siafaManejador.findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", po.getDatosPerNiveles().getIdDatosPerNivel());
	CatNivel1 cn = new CatNivel1();
	if(dpn != null){
		cn = (CatNivel1) siafaManejador.findUniqueByProperties(CatNivel1.class, "id.idNivel1 = ?", dpn.getCatNivel1().getId().getIdNivel1());
	}
	
	Short idCategoObs;
	if(forma.getCboCatObservacion()!= null)
		idCategoObs= new Short(forma.getCboCatObservacion().shortValue());
	else
		idCategoObs= null;
	
	FmatfTBitacoraSeguimOper bitacora= new  FmatfTBitacoraSeguimOper ();
	
	bitacora= seguimientoOperaManejador.guardarRegistroBitacora(forma.getIdBitSeg(), area,forma.getObservacion(),
			op.getNumeroContrato(),
			vcp.getNombreCompletoN(),
			cn.getDescripcion(),
			estatusObservacion,
			idCategoObs,
			forma.getIdProsOper());

	forma.setIdBitSeg(bitacora.getIdBitacoraSeguimiento());
}
	/**
	 * Envía un correo electrónico A FORMALIZACION indicando que tiene 
	 * una operacion con observaciones 
	 * PASO: De Mesa de Control a Analista de Crédito
	 * @author MCHAVEZ
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	private void enviarCorreoObs(String contrato, String oficina, String cliente, String nombreUsuario, Long idCatObservacion, String observacion) throws FinanMadridException,Exception {
		SMTPTempAN smtpan = new SMTPTempAN();

		String[] cc ={""}; 
		String direccion= "";
		String observa = "";
		
		direccion=recuperaCorreo(SiafaConstantes.EMAIL_NPENDI_MESA_CONTROL);
		cc = recuperaCorreosCC(SiafaConstantes.EMAIL_CC_NPENDI_MESA_CONTROL);
		
		FmatfTCatObs catalogoObs = new FmatfTCatObs();
		catalogoObs = (FmatfTCatObs) siafaManejador.findById(new Short(idCatObservacion.toString()), FmatfTCatObs.class);
		
		if(catalogoObs != null){
			observa = catalogoObs.getDescripcion();
		}
		smtpan.send("El contrato "+ contrato.toString() +" tiene comentarios por atender", direccion , null, cc, null, false, null, null, contrato, oficina, cliente, nombreUsuario, observa, observacion);
	}
	
	/**
	 * Envía un correo electrónico a la Mesa de Control indicando que tiene 
	 * una solicitud pendiente por revisar. 
	 * PASO: De Analista de Crédito a Mesa de Control
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private void enviarCorreoFix(String mkLong, String oficina, String cliente, String usuario) throws FinanMadridException,Exception {
		SMTPTempFP smtp = new SMTPTempFP();
		String direccion= "";//"lfernandez@finanmadrid.com.mx";
		String [] ccp ={""};// {"halonso@cibanco.com","omartinez@finanmadrid.com.mx","irosas@finanmadrid.com.mx", "adpaz@finanmadrid.com.mx"};
		List <CatParametros> lista = new ArrayList<CatParametros>();
		String msgError ="NO SE ENCUENTRA EMAIL PARA ENVIO DE NOTIFICACION";

		
		direccion=recuperaCorreo(SiafaConstantes.EMAIL_NOTIF_MESA_SEG);
		
		ccp = recuperaCorreosCC(SiafaConstantes.EMAIL_CC_NOTIF_MESA_SEG);
			smtp.send("El contrato "+ mkLong.toString() +" con observaciones ha sido enviado para su revisión", direccion , null, ccp, null, false, null, null, mkLong, oficina, cliente, usuario);
		
	}
	
	private String recuperaCorreo(String identificador) throws FinanMadridException,Exception {
		String direccion = "";
		
		List <CatParametros> lista = new ArrayList<CatParametros>();
		String msgError ="NO SE ENCUENTRA EMAIL PARA ENVIO DE NOTIFICACION";
		
		//RECUPERA EMAIL PARA
		lista =(List <CatParametros> )super.siafaManejador.findByProperty("descripcion", identificador, CatParametros.class);
		if(lista.size() >0){
			direccion =lista.get(0).getValor(); 
		}else{
			throw new FinanMadridException("error.general",msgError);
		}
		return direccion;
	}
	private String[] recuperaCorreosCC(String identificador) throws FinanMadridException,Exception {
		String [] ccp ={""};
		
		List <CatParametros> lista = new ArrayList<CatParametros>();
		String msgError ="NO SE ENCUENTRA EMAIL PARA ENVIO DE NOTIFICACION";
		
		//RECUPERA EMAIL PARA
		lista =(List <CatParametros> )super.siafaManejador.findByProperty("descripcion",identificador, CatParametros.class);
		if(lista.size() >0){
			ccp =lista.get(0).getValor().split(","); 
		}else{
			throw new FinanMadridException("error.general",msgError);
		}
		return ccp;
	}
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}
	
	private void actualizaUsuarioAtiende(Long idProsOper, Long idUser, Long idBitSeg)throws ValidationException, FinanMadridException, Exception {
		if(seguimientoOperaManejador.validarObservacionMesaDcontrol(idUser)){
			//guarda en bitacora
			seguimientoOperaManejador.guardarBitacoraAsignado(idProsOper,
					idUser,idBitSeg);
		}
	}

	
	
	@SuppressWarnings("unchecked")
	private int obtenerConteosOperaciones(Long estatusSeguimientoOperaciones){
		int conteoPendienteRevisar = 0;
		try {
//            String where = "";
//            String proyeccion = "";
            List<SQLBitacoraSeguimiento> listaReferenciaYtotales = null;
            
//            where = "fmatfTCatStatusSeguimiento.idStatusSeguimiento = "+estatusSeguimientoOperaciones+" group by model.numeroContrato ";
//            proyeccion = "model.numeroContrato, count(model.idBitacoraSeguimiento) as idBitacoraSeguimiento ";
//            listaReferenciaYtotales = (List<FmatfTBitacoraSeguimOper>) siafaManejador.consultarConProyeccionYwhere(proyeccion, where, FmatfTBitacoraSeguimOper.class);
//            if(!listaReferenciaYtotales.isEmpty()){
//                  conteoPendienteRevisar = listaReferenciaYtotales.size();
//            }
              listaReferenciaYtotales = seguimientoOperaManejador.lstSolicitudes(estatusSeguimientoOperaciones.toString());
	          if(!listaReferenciaYtotales.isEmpty()){
	          conteoPendienteRevisar = listaReferenciaYtotales.size();
          	   }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return conteoPendienteRevisar;
	}
	
	
	public void setSeguimientoOperaManejador(
			SeguimientoOperaService seguimientoOperaManejador) {
		this.seguimientoOperaManejador = seguimientoOperaManejador;
	}

	
}
