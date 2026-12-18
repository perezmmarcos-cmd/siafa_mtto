package finanmadrid.actions.cobranza.masivo;

import hildebrando.framework.security.CadenaB64;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.masivo.CobranzaAutorizacionForm;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;

public class CobranzaAutorizacionAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(CobranzaAutorizacionAction.class);
	@SuppressWarnings("unused")
	private FilterService filterService;
	private ObservacionesService observacionesManejador;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		CobranzaAutorizacionForm forma =  (CobranzaAutorizacionForm)baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de Cambio Estatus Cobranza Reestructuras...");		

		if (forma.getOp() != null){
				if("guardarEstatus".equals(forma.getOp())){ 
					
					validarAutenticacion(forma.getUsuario(), forma.getPassword());
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
					if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
							EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
								EstatusOperacion.VENCIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){ 
						forma.setMensajeAutorizacion("no se puede cambiar estatus cuando ya se genero contrato");
						return;
					}
					
					FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",new Long(forma.getIdProsOper()));

					if(fmatFtRelReestructurados!= null){
						if(fmatFtRelReestructurados.getAprobacionCredito()== null){
								forma.setMensajeAutorizacion("No se puede aprobar la reestructura. Pendiente de la revision del area de analisis");
								return;
						}
					}
					
					prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(forma.getComboEstatus()));				
					siafaManejador.guardar(prospectoOperaciones);
					
					
					VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties
					(VwClientesProspecto.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
					
					ObservacionOperaciones observacionOperaciones = observacion(
							"SE APROBO REESTRUCTURA", forma.getUser().getUsuario(), "", "", "", "", "", "");
					Prospecto prospecto = new Prospecto(prospectoOperaciones, vwClientesProspecto.getIdPersona(), vwClientesProspecto.getTp(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
							SiafaConstantes.ACTIVO);
					observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
					
					forma.setMensajeAutorizacion("Se cambio el estatus");
					
					
					
				}else if("eliminarVinculo".equals(forma.getOp())){
					
					
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
					if(EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
								EstatusOperacion.VENCIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){ 
						forma.setMensajeAutorizacion("no se puede cancelar al tener estatus vigente o vencido");
						return;
					}
					prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.CANCELADO.getClave()));				
					siafaManejador.guardar(prospectoOperaciones);
					
					FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",new Long(forma.getIdProsOper()));
					siafaManejador.eliminar(fmatFtRelReestructurados);
					forma.setMensajeAutorizacion("Se cancelo la solicitud operada");
					
				}
		}
	}
	
	private ObservacionOperaciones observacion(String observacion, String usuario,
			String referenciasPersonales, String referenciasLaborales, String referenciasAval, 
			String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral) 
	throws FinanMadridException{
		try {
			ObservacionOperaciones observacionOperaciones = new ObservacionOperaciones();
			observacionOperaciones.setUsuario(usuario);
			StringBuffer stringBuffer = new StringBuffer();
	
			if (StringUtils.isNotEmpty(observacion)){
				stringBuffer.append(" / COMENTARIOS: " + observacion);
			}
			observacionOperaciones.setObservacion(stringBuffer.toString());
			observacionOperaciones.setReferenciasPersonales(referenciasPersonales);
			observacionOperaciones.setReferenciasLaborales(referenciasLaborales);
			observacionOperaciones.setReferenciasAval(referenciasAval);
			observacionOperaciones.setResultadoEstudioSocio(referenciasEstudio);
			observacionOperaciones.setResultadoBuroMoral(resultadoBuroMoral);
			observacionOperaciones.setResultadoTelefonicoMoral(resultadoTelefonicoMoral);
			
			return observacionOperaciones;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al construir la observación");
		}
	}
	/**
	 * 
	 * @param usuario
	 * @param password
	 * @throws ValidationException
	 */
	@SuppressWarnings("unchecked")
	void validarAutenticacion(String usuario, String password)throws ValidationException{
		String USUARIO_VALIDADOR = "FM0113";
		String PASSWORD_VALIDADOR = "";
		
		List<CatUsuarios> catUsuariosLista = (List<CatUsuarios>) siafaManejador.findByProperties(CatUsuarios.class, "usuario = ? ",USUARIO_VALIDADOR);
		for (CatUsuarios catUsuarios : catUsuariosLista) {
			PASSWORD_VALIDADOR =	 catUsuarios.getPassword();
		} 
		
		CadenaB64 cadena = new CadenaB64();
		String cadenaPassword = cadena.descifra(PASSWORD_VALIDADOR); 
		
		if(!USUARIO_VALIDADOR.equals(usuario) || !cadenaPassword.equals(password)){
			throw new ValidationException("error.validacion","Las credenciales son invalidas.");
		}
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		 CobranzaAutorizacionForm forma =  (CobranzaAutorizacionForm)baseForm;
		 forma.getListaEstatus().add(new ClaveDescripcion(4L,"APROBADA"));
		 forma.getListaEstatus().add(new ClaveDescripcion(16L,"RECHAZADA"));
		 if("".equals(forma.getIdProsOper())){
			 forma.setEstatus("No se puede cambiar estatus si no existe solicitud reestructurada");
				return;
		 }
		 
		 ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
		 CatStatusOperacion catStatusOperacion = (CatStatusOperacion) siafaManejador.findUniqueByProperties(CatStatusOperacion.class, "cveStatus = ? ", prospectoOperaciones.getCatStatusOperacion().getCveStatus());
		 forma.setEstatus(catStatusOperacion.getDescripcion());
	}
	
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		CobranzaAutorizacionForm forma =  (CobranzaAutorizacionForm)baseForm;
		 if("".equals(forma.getIdProsOper())){
			 forma.setEstatus("No se puede cambiar estatus si no existe solicitud reestructurada");
				return;
		 }
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
		CatStatusOperacion catStatusOperacion = (CatStatusOperacion) siafaManejador.findUniqueByProperties(CatStatusOperacion.class, "cveStatus = ? ", prospectoOperaciones.getCatStatusOperacion().getCveStatus());
		forma.setEstatus(catStatusOperacion.getDescripcion());
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	public void setObservacionesManejador(
			ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}
}
