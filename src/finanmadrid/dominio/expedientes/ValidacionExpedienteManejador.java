/**
 * 
 */
package finanmadrid.dominio.expedientes;

import hildebrando.framework.util.mail.SMTPTempFP;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.consulta.DocumentumBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.NumeracionControlExpedientes;
import finanmadrid.constantes.SiafaConstantes.NumeracionTipoValidarExpedientes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.consultas.ConsultaFormatoPagoActualSqlFilter;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatfTBitacoraFormatopago;
import finanmadrid.persistencia.pojo.FmatfTCatControlExpediente;
import finanmadrid.persistencia.pojo.FmatfTCatStatusFormatopago;
import finanmadrid.persistencia.pojo.FmatfTCatValidaExpediente;
import finanmadrid.persistencia.pojo.FmatfTDetLocalizador;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.ValorDatoBuro;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author AMARROQUIN
 * - Separación de ConsultaDocumAction
 *
 */
@SuppressWarnings("unchecked")
public class ValidacionExpedienteManejador extends SiafaManejador implements ValidacionExpedienteService {

	private static Log log = LogFactory.getLog(ValidacionExpedienteManejador.class);
	private FilterService filterService;
	private ExpedientesService expedientesManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.expedientes.ValidacionExpedienteService#ejecutarEnvioFormatoPago(java.lang.Long, java.lang.Long)
	 */
	@Override
	public void ejecutarEnvioFormatoPago(final Long idProsOper, final Long idUsuario) throws FinanMadridException, ValidationException  {
		log.debug("Ejecutar cambio estatus solicitud " + idProsOper);
		try {
			Operaciones op = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
			ProspectoOperaciones po = op.getProspectoOperaciones();
			VwClientesProspecto vcp = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", idProsOper);
			DatosPerNiveles dpn = po.getDatosPerNiveles();
			CatNivel1 cn = dpn.getCatNivel1();
			
//			if(TipoPersona.FISICA.getId().equals(vcp.getTp())) {
//				 validacionExpedientesEstudioSocioeconomico(idProsOper, vcp.getRfc());
//			}	

			po.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_MC));
			po.setFechaFormatopago(new Date());
			guardar(po);
			guardarRegistroBitacora(idProsOper,idUsuario);

			RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) findUniqueByProperties(RelUsuarioNivel.class, "catUsuarios.idUsuario = ?", idUsuario);
			DatosPerNiveles dpn2 = (DatosPerNiveles) findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", relUsuarioNivel.getDatosPerNiveles().getIdDatosPerNivel());			
			enviarCorreo(op.getNumeroContrato(), cn.getDescripcion(), vcp.getNombreCompletoN(), dpn2.getNombreCompletoN(),vcp.getTp());
	
		}
//		catch (ValidationException e) {
//			throw e;
//		} 
		catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar cambio de estatus ");
		}
	}
	
	
	/*
	 * 
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.FlujoExpedienteService#guardarDatoControl(java.lang.Long)
	 */
	@Override
	public void guardarDatoControl(final Long idProsOper)throws FinanMadridException {
		try {
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			if(NumeracionControlExpedientes.CONTROLADO.getId().equals(operaciones.getFmatfTCatControlExpediente().getIdControlExpedientes())){
				operaciones.setFmatfTCatControlExpediente(new FmatfTCatControlExpediente(NumeracionControlExpedientes.NO_CONTROLADO.getId()));
			} else if(NumeracionControlExpedientes.NO_CONTROLADO.getId().equals(operaciones.getFmatfTCatControlExpediente().getIdControlExpedientes())){
				operaciones.setFmatfTCatControlExpediente(new FmatfTCatControlExpediente(NumeracionControlExpedientes.CONTROLADO.getId()));
			}
			guardar(operaciones);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al guardar dato control");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.FlujoExpedienteService#obtenerLeyendaControlExpediente(java.lang.String, java.lang.String)
	 */
	@Override
	public String obtenerLeyendaControlExpediente(final String numeroContrato, final String idProsOper) throws FinanMadridException {
		try {
			String mensaje = "";
			Operaciones operaciones = null;
			if(idProsOper != null){
				operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(idProsOper));
			}
			if(numeroContrato != null){
				String contrato = "";
				contrato = Parser.lpad(numeroContrato, '0', 13);
				operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato like ? ", contrato);
			}
			
			if(operaciones != null && operaciones.getFmatfTCatControlExpediente() != null && NumeracionControlExpedientes.CONTROLADO.getId().equals(operaciones.getFmatfTCatControlExpediente().getIdControlExpedientes())){
//				forma.setMensajeBloqueoExpediente("El expediente esta sujeto por Formalizacion");
				mensaje = "El expediente esta sujeto por Formalizacion";
			}else if(operaciones == null || operaciones.getFmatfTCatControlExpediente() == null || NumeracionControlExpedientes.NO_CONTROLADO.getId().equals(operaciones.getFmatfTCatControlExpediente().getIdControlExpedientes())){
//				forma.setMensajeBloqueoExpediente("");
				mensaje = "";
			}
			return mensaje;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al obtener Leyenda Control Expediente");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.ValidacionExpedienteService#guardarValidarExpediente(java.lang.Long)
	 */
	@Override
	public void guardarValidarExpediente(Long idProsOper)throws FinanMadridException {
		try {
			
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			if(operaciones.getFmatfTCatValidaExpediente() == null){
				operaciones.setFmatfTCatValidaExpediente(new FmatfTCatValidaExpediente(SiafaConstantes.UNO_LONG));
				guardar(operaciones);
			}else if(NumeracionTipoValidarExpedientes.EXPEDIENTE_SI_VALIDADO.getId().equals(operaciones.getFmatfTCatValidaExpediente().getIdValidaExpediente())){
				operaciones.setFmatfTCatValidaExpediente(new FmatfTCatValidaExpediente(SiafaConstantes.UNO_LONG));
				guardar(operaciones);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar expediente");
		}
	}

	
	/**
	 * Envía un correo electrónico a la Mesa de Control indicando que tiene 
	 * una solicitud pendiente por revisar. 
	 * PASO: De Analista de Crédito a Mesa de Control
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void enviarCorreo(String mkLong, String oficina, String cliente, String usuario, Long tipoPersona) throws FinanMadridException {
		SMTPTempFP smtp = new SMTPTempFP();
		String direccion= "";//"lfernandez@finanmadrid.com.mx";
		String [] ccp ={""};// {"halonso@cibanco.com","omartinez@finanmadrid.com.mx","irosas@finanmadrid.com.mx", "adpaz@finanmadrid.com.mx"};
		List <CatParametros> lista = new ArrayList<CatParametros>();
		String msgError ="NO SE ENCUENTRA EMAIL PARA ENVIO DE NOTIFICACION";
		
		if(TipoPersona.FISICA.getId().equals(tipoPersona)){
			//RECUPERA EMAIL PARA
			lista =(List <CatParametros> ) findByProperty("descripcion", SiafaConstantes.EMAIL_NPENDI_MESA_CONTROL, CatParametros.class);
			if(lista.size() >0){
				direccion =lista.get(0).getValor();
				
			}else{
				throw new FinanMadridException("error.general",msgError);
			}
			System.out.println("\nCorreos fisicas a enviar para grupo EMAIL_NPENDI_MESA_CONTROL:" +direccion);
			//RECUPERA EMAIL CC
			lista =(List <CatParametros> ) findByProperty("descripcion", SiafaConstantes.EMAIL_CC_NPENDI_MESA_CONTROL, CatParametros.class);
			if(lista.size() >0){
				ccp =lista.get(0).getValor().split(","); 
			}else{
				throw new FinanMadridException("error.general",msgError);
			}
			System.out.println("\nCorreo fisicas a enviar para grupo EMAIL_CC_NPENDI_MESA_CONTROL: "+ccp.toString());
		}else if(TipoPersona.MORAL.getId().equals(tipoPersona)){
			//RECUPERA EMAIL PARA
			lista =(List <CatParametros> ) findByProperty("descripcion", SiafaConstantes.EMAIL_NPENDI_MESA_OPERADOR, CatParametros.class);
			if(lista.size() >0){
				direccion =lista.get(0).getValor(); 
			}else{
				throw new FinanMadridException("error.general",msgError);
			}
			System.out.println("\nCorreo moral a enviar para grupo EMAIL_NPENDI_MESA_OPERADOR:"+direccion);
			//RECUPERA EMAIL CC
			lista =(List <CatParametros> ) findByProperty("descripcion", SiafaConstantes.EMAIL_CC_NPENDI_MESA_OPERADOR, CatParametros.class);
			if(lista.size() >0){
				ccp =lista.get(0).getValor().split(","); 
			}else{
				throw new FinanMadridException("error.general",msgError);
			}
			System.out.println("\nCorreo moral a enviar para grupo EMAIL_CC_NPENDI_MESA_OPERADOR:" +ccp.toString());
		}
		
		
		try {
			smtp.send("El contrato "+ mkLong.toString() +" ha sido enviado para su revisión", direccion , null, ccp, null, false, null, null, mkLong, oficina, cliente, usuario);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	

	/**
	 * valido para titulares
	 * @param validaExpedienteBean
	 * @return
	 * @throws FinanMadridException
	 */
	public String validarExpedientes(List<DocumentumBean> validaExpedienteBean)throws FinanMadridException{
		try {
			boolean  CONTRATO_FACTURAS=false;
			boolean  SEGUROS=false;
			boolean  IDENTIFICACION_RFC=false;
			boolean  DOMICILIO=false;
			boolean  INGRESOS=false;
			boolean  SOLICITUD=false;
			boolean  BURO=false;
			//boolean  CARATULA_AUTORIZACION=false;
			
			String mensaje = "";
			
			for (DocumentumBean elemento : validaExpedienteBean) {
				if("REGI_C".equals(elemento.getCategoria())){
					CONTRATO_FACTURAS=true;
				}else if("REGI_I".equals(elemento.getCategoria())){
					IDENTIFICACION_RFC=true;
				}else if("REGI_SE".equals(elemento.getCategoria())){
					SEGUROS=true;
				}else if("REGI_D".equals(elemento.getCategoria())){
					DOMICILIO=true;
				}else if("REGI_N".equals(elemento.getCategoria())){
					INGRESOS=true;
				}else if("REGI_S".equals(elemento.getCategoria())){
					SOLICITUD=true;
				}else if("REGI_BU".equals(elemento.getCategoria())){
					BURO=true;
				}
//				else if("REGI_CA".equals(elemento.getCategoria())){
//					CARATULA_AUTORIZACION=true;
//				}
			}
			
			if(CONTRATO_FACTURAS == true && SEGUROS == true && IDENTIFICACION_RFC == true &&
					DOMICILIO == true && INGRESOS == true && SOLICITUD == true && BURO == true //&&
						//CARATULA_AUTORIZACION == true 
							){
//				forma.setControlValidaExpedientes("EXPEDIENTE_COMPLETO");
				mensaje = "EXPEDIENTE_COMPLETO";
			}else{
//				forma.setControlValidaExpedientes("EXPEDIENTE_INCOMPLETO");
				mensaje = "EXPEDIENTE_INCOMPLETO";
			}
			
			return mensaje;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar expediente");
		}
		
	}

	/**
	 * valido para aval
	 * @param validaExpedienteBean
	 * @return
	 * @throws FinanMadridException
	 */
	public String validarExpedientesAvales(List<DocumentumBean> validaExpedienteBean)throws FinanMadridException{
		try {
			boolean  CONTRATO_FACTURAS=false;
			boolean  SEGUROS=false;
			boolean  IDENTIFICACION_RFC=false;
			boolean  DOMICILIO=false;
			boolean  INGRESOS=false;
			boolean  SOLICITUD=false;
			boolean  BURO=false;
			boolean  IDENTIFICACION_AVAL=false;
			boolean  COMPROBANTE_DOMI_AVAL=false;
			
			//boolean  CARATULA_AUTORIZACION=false;
			
			String mensaje = "";
			
			for (DocumentumBean elemento : validaExpedienteBean) {
				if("REGI_C".equals(elemento.getCategoria())){
					CONTRATO_FACTURAS=true;
				}else if("REGI_I".equals(elemento.getCategoria())){
					IDENTIFICACION_RFC=true;
				}else if("REGI_SE".equals(elemento.getCategoria())){
					SEGUROS=true;
				}else if("REGI_D".equals(elemento.getCategoria())){
					DOMICILIO=true;
				}else if("REGI_N".equals(elemento.getCategoria())){
					INGRESOS=true;
				}else if("REGI_S".equals(elemento.getCategoria())){
					SOLICITUD=true;
				}else if("REGI_BU".equals(elemento.getCategoria())){
					BURO=true;
				}else if("REGI_I_AVAL".equals(elemento.getCategoria())){
					IDENTIFICACION_AVAL=true;
				}else if("REGI_D_AVAL".equals(elemento.getCategoria())){
					COMPROBANTE_DOMI_AVAL=true;
				}
//				else if("REGI_CA".equals(elemento.getCategoria())){
//					CARATULA_AUTORIZACION=true;
//				}
			}
			
			if(CONTRATO_FACTURAS == true && SEGUROS == true && IDENTIFICACION_RFC == true &&
					DOMICILIO == true && INGRESOS == true && SOLICITUD == true && BURO == true  && IDENTIFICACION_AVAL == true && COMPROBANTE_DOMI_AVAL == true//&&
						//CARATULA_AUTORIZACION == true 
							){
//				forma.setControlValidaExpedientes("EXPEDIENTE_COMPLETO");
				mensaje = "EXPEDIENTE_COMPLETO";
			}else{
//				forma.setControlValidaExpedientes("EXPEDIENTE_INCOMPLETO");
				mensaje = "EXPEDIENTE_INCOMPLETO";
			}
			
			return mensaje;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar validarExpedientesAvales");
		}
		
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.ValidacionExpedienteService#guardarRegistroBitacora(java.lang.Long)
	 */
	@Override
	public void guardarRegistroBitacora(Long idProsOper, Long idUsuario) throws FinanMadridException {
		try {
			
			long diffInMillies = 0;	
			FmatfTBitacoraFormatopago fbpAct = new FmatfTBitacoraFormatopago();
			
			ConsultaFormatoPagoActualSqlFilter sqlfilter = new ConsultaFormatoPagoActualSqlFilter(idProsOper, SiafaConstantes.ESTATUS_SOLICITUD_AN);
			List<FmatfTBitacoraFormatopago> fmatfTBitacoraFormato = (List<FmatfTBitacoraFormatopago>) filterService.findBySqlFilter(sqlfilter);
			
			if(fmatfTBitacoraFormato.size() != 0 ) {	
				for(FmatfTBitacoraFormatopago fbp : fmatfTBitacoraFormato) {
					fbpAct = fbp;
				}
                
				List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? and id.catPerfiles.cvePerfil = ?", idUsuario, new Long(132));
                if(!relUsuarioPerfiles.isEmpty()){
                	fbpAct.setCatUsuarios(new CatUsuarios(idUsuario));
                }
				
				fbpAct.setFechaFinal(new Date());
				
				diffInMillies = fbpAct.getFechaFinal().getTime() - fbpAct.getFechaInicial().getTime();
				diffInMillies = TimeUnit.MINUTES.convert(diffInMillies, TimeUnit.MILLISECONDS);
				fbpAct.setDuracion(Long.toString(diffInMillies));
				guardar(fbpAct);
			}
			
			
			
			FmatfTBitacoraFormatopago fmatfTBitacoraFormatopago = new FmatfTBitacoraFormatopago();
			@SuppressWarnings("unused")
			List<FmatfTBitacoraFormatopago> lstFormatopagos = new ArrayList<FmatfTBitacoraFormatopago>();			
			lstFormatopagos = (List<FmatfTBitacoraFormatopago>) findByProperties(FmatfTBitacoraFormatopago.class, "prospectoOperaciones.idProsOper = ?", idProsOper);

			
			ProspectoOperaciones po =(ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
			Operaciones op = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
			DatosPerNiveles dpn = (DatosPerNiveles) findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", po.getDatosPerNiveles().getIdDatosPerNivel());
			VwClientesProspecto vcp = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", idProsOper);
			
			FmatfTCatStatusFormatopago catStatusFormatopago = new FmatfTCatStatusFormatopago();
			catStatusFormatopago.setIdStatusFormatopago(SiafaConstantes.ESTATUS_MESACONTROL);
			
			CatNivel1 cn = new CatNivel1();
			
			if(dpn != null){
				cn = (CatNivel1) findUniqueByProperties(CatNivel1.class, "id.idNivel1 = ?", dpn.getCatNivel1().getId().getIdNivel1());
			}
			
			if(op != null && po != null && cn != null && vcp != null) {
				fmatfTBitacoraFormatopago.setContrato(op.getNumeroContrato());
				fmatfTBitacoraFormatopago.setProspectoOperaciones(po);
				fmatfTBitacoraFormatopago.setCliente(vcp.getNombreCompletoN());;
				fmatfTBitacoraFormatopago.setOficina(cn.getDescripcion());
				
				fmatfTBitacoraFormatopago.setFechaInicial(new Date());
				
				fmatfTBitacoraFormatopago.setFmatfTCatStatusFormatopago(catStatusFormatopago);
				fmatfTBitacoraFormatopago.setFmatfTCatRechazos(null);
				List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? and id.catPerfiles.cvePerfil = ?", idUsuario, new Long(132));
                if(!relUsuarioPerfiles.isEmpty()){
                	fbpAct.setCatUsuarios(new CatUsuarios(idUsuario));
                }
                fmatfTBitacoraFormatopago.setArea(SiafaConstantes.FORMATOPAGO_AREA2);
				guardar(fmatfTBitacoraFormatopago);
				
			}				
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.ValidacionExpedienteService#validacionExpedientesEstudioSocioeconomico(java.lang.Long, java.lang.String)
	 */
	@Override
	public void validacionExpedientesEstudioSocioeconomico(final Long idProsOper, final String rfc) throws FinanMadridException, ValidationException {
		try {
			List<ValorDatoBuro> valorDatoBuroList = (List<ValorDatoBuro>) findByProperties(ValorDatoBuro.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
			if (valorDatoBuroList.isEmpty() && !expedientesManejador.existeCategoria(idProsOper, rfc,"REGI_ES")) {
				throw new ValidationException("error.validacion", "NO SE PUEDE ENVIAR LA OPERACIÓN A PAGO. ES NECESARIO AGREGAR EL ESTUDIO_SOCIOECONOMICO");
			}				
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar expediente estudio socioeconomico");
		}
		
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.ValidacionExpedienteService#validacionEstatusSolicitud(java.lang.Long)
	 */
	@Override
	public String validacionEstatusSolicitud(final Long idProsOper) throws FinanMadridException {
		try {
			String mensaje = "";
			ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
			if(prospectoOperaciones.getFmatfTCatStatusFormatopago() != null && prospectoOperaciones.getFmatfTCatStatusFormatopago().getIdStatusFormatopago().equals(SiafaConstantes.ESTATUS_SOLICITUD_SA)) {
//					forma.setControlCambioEstatus("ESTATUS_SIN_ASIGNAR");
				mensaje = "ESTATUS_SIN_ASIGNAR";
			}else if(prospectoOperaciones.getFmatfTCatStatusFormatopago() != null && prospectoOperaciones.getFmatfTCatStatusFormatopago().getIdStatusFormatopago().equals(SiafaConstantes.ESTATUS_SOLICITUD_AN)) {
//					forma.setControlCambioEstatus("ESTATUS_SIN_ASIGNAR");
				mensaje = "ESTATUS_SIN_ASIGNAR";
			}else {
//					forma.setControlCambioEstatus("ESTATUS_ASIGNADO");
//					forma.setMensajeCambioEstatus("La solicitud ha sido enviada a Formalización.");
				mensaje = "La solicitud ha sido enviada a Formalización";
			}
			
			return mensaje;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar estatus solicitud");
		}
		
	}
	
	public boolean validarSolicitudConLocalizador(Long idProsOper, String tipoCandado)throws FinanMadridException, ValidationException{
		boolean banderaValida = false;
		try {
			if("ACTIVACIONES".equals(tipoCandado)) {
				
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.CANDADO_INSTALACION_LOCALI_ACTIVA);
				if("ACTIVO".equals(catParametros.getValor())) {
					VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? and localizador > 0.0 ", idProsOper);
					if(vwProsAccesoriosFinanciados != null){
						FmatfTDetLocalizador fmatfTDetLocalizador = (FmatfTDetLocalizador) findUniqueByProperties(FmatfTDetLocalizador.class, "idProsOper = ? ", idProsOper);
						if(fmatfTDetLocalizador == null) {
							banderaValida = true;
						}
					}
				}
				
			}else if("FORMALIZACION".equals(tipoCandado)) {
				
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.CANDADO_INSTALACION_LOCALI_FORMA);
				if("ACTIVO".equals(catParametros.getValor())) {
					VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? and localizador > 0.0 ", idProsOper);
					if(vwProsAccesoriosFinanciados != null){
						FmatfTDetLocalizador fmatfTDetLocalizador = (FmatfTDetLocalizador) findUniqueByProperties(FmatfTDetLocalizador.class, "idProsOper = ? ", idProsOper);
						if(fmatfTDetLocalizador == null) {
							banderaValida = true;
						}
					}
				}
				
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","validarSolicitudConLocalizador");
		}
		return banderaValida;
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}
	
}
