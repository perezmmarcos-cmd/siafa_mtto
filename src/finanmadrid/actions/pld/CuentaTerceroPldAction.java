package finanmadrid.actions.pld;

import hildebrando.framework.util.mail.SMTPTempRespuesta;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.UserException;
import finanmadrid.forms.pld.CuentaTerceroPldForm;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatfTCatEstatusCtatercero;
import finanmadrid.persistencia.pojo.FmatfTCuentaTercero;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class CuentaTerceroPldAction extends SiafaAction {
	private static Log log = LogFactory.getLog(CuentaTerceroPldAction.class);
	private PldService pldManejador;

	/**
	 * inicia la carga de la pantalla consulta de cuentas de terceros pld
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		CuentaTerceroPldForm forma=(CuentaTerceroPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Consulta de Cuentas de Terceros PLD..");
			
			CatUsuarios cu = obtenerUsuario(request.getSession());
			
			forma.setListaGrid((List<FmatfTCuentaTercero>) siafaManejador.findAll(FmatfTCuentaTercero.class));
			forma.setForward("exito");
			
			if(getPerfilContable(cu.getIdUsuario())){
				forma.setVerPerfil("NO_MOSTRAR_COLUMNAS");
			}else{
				forma.setVerPerfil("MOSTRAR_COLUMNAS");				
			}
			
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CuentaTerceroPldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			//cargarCombos(forma);
		} 
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * cambia el estatus de cuenta de tercero a aceptado
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 * @throws UserException 
	 */
	public ActionForward aceptar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, UserException{
		CuentaTerceroPldForm forma = (CuentaTerceroPldForm)form;
		CatUsuarios cu = obtenerUsuario(request.getSession());
		
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Consulta de Cuentas de Terceros PLD..");
			FmatfTCuentaTercero ct = new FmatfTCuentaTercero();
			Cotizaciones cot = new Cotizaciones();
			
			if(forma.getIdCuentaTercero() != null){
				List<Operaciones> op = (List<Operaciones>) new ArrayList<Operaciones>();
				List<VwProsVehiculoCotizacion> vpv = new ArrayList<VwProsVehiculoCotizacion>();
				vpv = (List<VwProsVehiculoCotizacion>) siafaManejador.findByProperty("cotizaciones.idCotizacion", forma.getIdCotizacion(), VwProsVehiculoCotizacion.class);
				
				for(VwProsVehiculoCotizacion elem : vpv){
					op = (List<Operaciones>) siafaManejador.findByProperty("prospectoOperaciones.idProsOper", elem.getIdProsOper(), Operaciones.class);
				}
				
				ct = (FmatfTCuentaTercero) siafaManejador.findById(forma.getIdCuentaTercero(), FmatfTCuentaTercero.class);
				ct.setFmatfTCatEstatusCtatercero(new FmatfTCatEstatusCtatercero(2L));
				siafaManejador.guardar(ct);
				cot = (Cotizaciones) siafaManejador.findById(ct.getCotizaciones().getIdCotizacion(), Cotizaciones.class);
				cot.setTitularCuenta(ct.getNombreTercero());
				cot.setCatBancos(new CatBancos(ct.getIdBanco()));
				cot.setCatTiposCuenta(new CatTiposCuenta(ct.getCveTipoCuenta()));
				cot.setDomiciliado(ct.getDomiciliado());
				cot.setNumCuenta(ct.getNumCuenta());
				siafaManejador.guardar(cot);
				enviarCorreo(op.get(0).getNumeroContrato(), ct.getNombreTercero(), ct.getRfcTercero(), ct.getFmatfTCatEstatusCtatercero().getIdEstatusCtatercero());
			}else{
				log.error("No fue posible actualizar el registro.");
			}

			if(getPerfilContable(cu.getIdUsuario())){
				forma.setVerPerfil("NO_MOSTRAR_COLUMNAS");
			}else{
				forma.setVerPerfil("MOSTRAR_COLUMNAS");				
			}
			
			forma.setListaGrid((List<FmatfTCuentaTercero>) siafaManejador.findAll(FmatfTCuentaTercero.class));
			forma.setForward("exito");
			}catch (Exception e){
				log.error("Al aceptar la cuenta de tercero pantalla CuentaTerceroPldAction, " + e.getMessage());			
				SiafaHandlerException.handler(e,forma);
				saveErrors(request,forma.getErrores());
			}finally {
				//cargarCombos(forma);
			} 
		return mapping.findForward(forma.getForward());
	}

	/**
	 * cambia el estatus de cuenta de tercero a rechazado
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 * @throws UserException 
	 */
	public ActionForward rechazar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, UserException{
		CuentaTerceroPldForm forma = (CuentaTerceroPldForm)form;
		CatUsuarios cu = obtenerUsuario(request.getSession());
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Consulta de Cuentas de Terceros PLD..");
			
			FmatfTCuentaTercero ct = new FmatfTCuentaTercero();
			
			if(forma.getIdCuentaTercero() != null){
				List<Operaciones> op = (List<Operaciones>) new ArrayList<Operaciones>();
				List<VwProsVehiculoCotizacion> vpv = new ArrayList<VwProsVehiculoCotizacion>();
				vpv = (List<VwProsVehiculoCotizacion>) siafaManejador.findByProperty("cotizaciones.idCotizacion", forma.getIdCotizacion(), VwProsVehiculoCotizacion.class);
				
				for(VwProsVehiculoCotizacion elem : vpv){
					op = (List<Operaciones>) siafaManejador.findByProperty("prospectoOperaciones.idProsOper", elem.getIdProsOper(), Operaciones.class);
				}
				
				ct = (FmatfTCuentaTercero) siafaManejador.findById(forma.getIdCuentaTercero(), FmatfTCuentaTercero.class);
				ct.setFmatfTCatEstatusCtatercero(new FmatfTCatEstatusCtatercero(3L));
				siafaManejador.guardar(ct);
				enviarCorreo(op.get(0).getNumeroContrato(), ct.getNombreTercero(), ct.getRfcTercero(), ct.getFmatfTCatEstatusCtatercero().getIdEstatusCtatercero());
			}else{
				log.error("No fue posible actualizar el registro.");
			}
			
			if(getPerfilContable(cu.getIdUsuario())){
				forma.setVerPerfil("NO_MOSTRAR_COLUMNAS");
			}else{
				forma.setVerPerfil("MOSTRAR_COLUMNAS");				
			}
			
			forma.setListaGrid((List<FmatfTCuentaTercero>) siafaManejador.findAll(FmatfTCuentaTercero.class));
			forma.setForward("exito");
			}catch (Exception e){
				log.error("Al rechazar la cuenta de tercero pantalla CuentaTerceroPldAction, " + e.getMessage());			
				SiafaHandlerException.handler(e,forma);
				saveErrors(request,forma.getErrores());
			}finally {
				//cargarCombos(forma);
			} 
		return mapping.findForward(forma.getForward());
	}
	
	private boolean getPerfilContable(Long idUsuario) throws FinanMadridException {
		CatParametros perfil = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_CONTABILIDAD);
		//final String perfilF = perfil.getValor();
		final String[] perfilesF = perfil.getValor().split(",");
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",idUsuario);
		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
			for (int i = 0; i < perfilesF.length; i++) {
				// si es verdadero puede ver boton de controlar
				if(perfilesF[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
					return true;
				}
			}
		}
		return false;
	}
	
	/**
	 * Envía un correo electrónico al área de Contabilidad indicando  
	 * si fue aceptada o rechazada la cuenta de terceros
	 * PASO: De PLD a Operativo Contabilidad
	 * @author MCHAVEZ
	 * @throws FinanMadridException
	 */
	private void enviarCorreo(String contrato, String nombre, String rfc, Long respuesta) throws FinanMadridException {
		SMTPTempRespuesta smtpan = new SMTPTempRespuesta();

		String direccion= "";
		
		String[] cc = {"cmellado@cibanco.com, salejandro@finanmadrid.com.mx"};
		direccion= "dmares@finanmadrid.com.mx";
		
		try {
			if(respuesta.equals(2L)){
				smtpan.send("Se aceptó la cuenta del tercero para el contrato "+ contrato, direccion , null, cc, null, false, null, null, contrato, nombre, rfc, respuesta);				
			}else{
				smtpan.send("Se rechazó la cuenta del tercero para el contrato "+ contrato, direccion , null, cc, null, false, null, null, contrato, nombre, rfc, respuesta);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}			
			
	}
	
	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}
	
}
