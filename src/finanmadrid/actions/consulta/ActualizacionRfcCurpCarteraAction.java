package finanmadrid.actions.consulta;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.consulta.ActualizacionRfcCurpCarteraBean;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.dominio.consultas.ActualizarRfcCurpService;
import finanmadrid.dominio.contabilidad.ActualizarTipoCarteraService;
import finanmadrid.dominio.pucbuc.PucBucWsManejador;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ActualizacionRfcCurpCarteraForm;
import finanmadrid.persistencia.pojo.Beneficiarios;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.pucBuc.DatosClienteAltaPucResp;
import finanmadrid.persistencia.pojo.pucBuc.TokenPucRes;
import finanmadrid.persistencia.servicios.FilterService;

public class ActualizacionRfcCurpCarteraAction extends SiafaBaseAction{
	private static Log log = LogFactory.getLog(ActualizacionRfcCurpCarteraAction.class);
	private ActualizarRfcCurpService 	 actualizarRfcCurpManejador;
	private ActualizarTipoCarteraService actualizarTipoCarteraManejador;
	private PucBucWsManejador  pucBucWsManejador;
	private ServerClientLocator serverClientLocator;
	private FilterService filterService;	

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		
		ActualizacionRfcCurpCarteraForm form = (ActualizacionRfcCurpCarteraForm) baseForm;	
		log.info("Usuario:"+form.getUser().getUsuario()+" - Ingreso a Pantalla de Actualización de Curp, RFC y Tipo Cartera  ...");		
		
		if (form.getOp() != null){ 
			if ("ModificaRfc".equals(form.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("DETALLE_MODIFICAR_RFC","ACTUALIZAR");
				tiempo.start();
						if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(actualizarRfcCurpManejador.determinarFisicoMoral(form.getIdProsOper()))){
								Long idPersonaFisica= actualizarRfcCurpManejador.determinarRfcExistenteFisicas(form.getRfc());
								if(!new Long(0L).equals(idPersonaFisica)){
									actualizarRfcCurpManejador.guardarRfcProspecto(form.getIdProsOper(),form.getRfc());
									List<Prospecto> listaProspecto = null;
									Long idPersonaAactualizarF = actualizarRfcCurpManejador.consultarIdPersonaActualizarFisicas(form.getIdProsOper());
									listaProspecto =(List<Prospecto>)actualizarRfcCurpManejador.obtenerListaProspectoAeliminar(idPersonaAactualizarF,1L);	
									
									actualizarRfcCurpManejador.eliminarRfc(idPersonaFisica, form.getRfc(), idPersonaAactualizarF,1L);
									actualizarRfcCurpManejador.guardarRfcFisicas(form.getIdProsOper(),idPersonaFisica, form.getRfc(), idPersonaAactualizarF,listaProspecto,1L);
								}else if(new Long(0L).equals(idPersonaFisica)){
										actualizarRfcCurpManejador.guardarRfcNaturalFisicoMoral(0L,form.getIdProsOper(),form.getRfc(),1L);
										actualizarRfcCurpManejador.guardarRfcProspecto(form.getIdProsOper(),form.getRfc());
								}
						}else if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(actualizarRfcCurpManejador.determinarFisicoMoral(form.getIdProsOper()))){
								Long idPersonaMoral= actualizarRfcCurpManejador.determinarRfcExistenteMorales(form.getRfc());
								if(!new Long(0L).equals(idPersonaMoral)){
									actualizarRfcCurpManejador.guardarRfcProspecto(form.getIdProsOper(),form.getRfc());
									List<Prospecto> listaProspecto = null;
									Long idPersonaAactualizarM = actualizarRfcCurpManejador.consultarIdPersonaActualizarMorales(form.getIdProsOper(),1L);
									listaProspecto =(List<Prospecto>)actualizarRfcCurpManejador.obtenerListaProspectoAeliminar(idPersonaAactualizarM,1L);
									
									actualizarRfcCurpManejador.eliminarRfc(idPersonaMoral, form.getRfc(), idPersonaAactualizarM,1L);
									actualizarRfcCurpManejador.guardarRfcMorales(form.getIdProsOper(),form.getRfc(), idPersonaMoral,listaProspecto,1L);
								}else if(new Long(0L).equals(idPersonaMoral)){
										actualizarRfcCurpManejador.guardarRfcNaturalFisicoMoral(0L,form.getIdProsOper(),form.getRfc(),1L);
										actualizarRfcCurpManejador.guardarRfcProspecto(form.getIdProsOper(),form.getRfc());
								}
						}
						form.setMensajeCurp("rfc modificado");
						
						invocarPucBucActualiza(form.getIdProsOper(), form);
						
						tiempo.detener();
						tiempo.imprimir();
			}
	
			if ("ModificaRfcAval".equals(form.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("DETALLE_MODIFICAR_RFC_AVAL","ACTUALIZAR");
				tiempo.start();
				
						if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(actualizarRfcCurpManejador.determinarFisicoMoralAval(form.getIdProsOper(),form.getIdPersona()))){
								Long idPersonaFisica= actualizarRfcCurpManejador.determinarRfcExistenteFisicas(form.getRfcAval());
								if(!new Long(0L).equals(idPersonaFisica)){
									List<Prospecto> listaProspecto = null;
									Long idPersonaAactualizarF = form.getIdPersona();
									listaProspecto =(List<Prospecto>)actualizarRfcCurpManejador.obtenerListaProspectoAeliminar(idPersonaAactualizarF,2L);	
									
									actualizarRfcCurpManejador.eliminarRfc(idPersonaFisica, form.getRfcAval(), idPersonaAactualizarF,2L);
									actualizarRfcCurpManejador.guardarRfcFisicas(form.getIdProsOper(),idPersonaFisica, form.getRfcAval(), idPersonaAactualizarF,listaProspecto,2L);
								}else if(new Long(0L).equals(idPersonaFisica)){
										actualizarRfcCurpManejador.guardarRfcNaturalFisicoMoral(form.getIdPersona(),form.getIdProsOper(),form.getRfcAval(),2L);
								}
						}else if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(actualizarRfcCurpManejador.determinarFisicoMoralAval(form.getIdProsOper(),form.getIdPersona()))){
								
								Long idPersonaMoral= actualizarRfcCurpManejador.determinarRfcExistenteMorales(form.getRfcAval());
								if(!new Long(0L).equals(idPersonaMoral)){
									List<Prospecto> listaProspecto = null;
									listaProspecto =(List<Prospecto>)actualizarRfcCurpManejador.obtenerListaProspectoAeliminar(idPersonaMoral,2L);
									
									actualizarRfcCurpManejador.eliminarRfc(idPersonaMoral, form.getRfcAval(), idPersonaMoral,2L);
																				
									actualizarRfcCurpManejador.guardarRfcMorales(form.getIdProsOper(),form.getRfcAval(),idPersonaMoral, listaProspecto,2L);
								}else if(new Long(0L).equals(idPersonaMoral)){
										actualizarRfcCurpManejador.guardarRfcNaturalFisicoMoral(form.getIdPersona(),form.getIdProsOper(),form.getRfcAval(),2L);
								}
						}
						form.setMensajeCurp("RFC de Aval modificado");
						
						invocarPucBucActualiza(form.getIdProsOper(), form);
						
						tiempo.imprimir();
			}
			
			if ("ModificaRfcBeneficiario".equals(form.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("DETALLE_MODIFICAR_BENEFICIARIO","ACTUALIZAR");
				tiempo.start();
				
				//el idPersona que se parametriza es el  idBeneficiario para la consulta
				actualizarRfcCurpManejador.guardarBeneficiario(form.getIdPersona(),form.getRfcBeneficiario());
				form.setMensajeCurp("RFC de Beneficiario modificado");
				tiempo.imprimir();
			}
			
			
			if ("ModificaRfcReprLegal".equals(form.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("DETALLE_MODIFICAR_REPRE_LEGAL","ACTUALIZAR");
				tiempo.start();	
				actualizarRfcCurpManejador.guardarRepresentanteLegal(form.getIdProsOper(),form.getRfcRepresentanteLegal());
				form.setMensajeCurp("RFC de Representante Legal modificado");
				tiempo.imprimir();
			}
			
			if ("ModificaCurp".equals(form.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("DETALLE_MODIFICAR_CURP","ACTUALIZAR");
				tiempo.start();
					actualizarRfcCurpManejador.guardarCurp(form.getIdProsOper(),form.getCurp());
				form.setMensajeRfc("curp modificado");
				
				invocarPucBucActualiza(form.getIdProsOper(), form);
				
				tiempo.detener();
				tiempo.imprimir();
					
					
					
			}
			
			if ("ModificaCurpAvales".equals(form.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("DETALLE_MODIFICAR_CURP","ACTUALIZAR");
				tiempo.start();
					actualizarRfcCurpManejador.guardarCurpAvales(form.getIdProsOper(),form.getCurpAval(),form.getIdPersona());
				form.setMensajeRfc("curp modificado");
				
				invocarPucBucActualiza(form.getIdProsOper(), form);
				
				tiempo.detener();
				tiempo.imprimir();
					
					
					
			}
			
			if ("tipoCartera".equals(form.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("DETALLE_TIPO_CARTERA_CONSULTAS","ACTUALIZAR");
				tiempo.start();
					if(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()).equals(actualizarRfcCurpManejador.determinarFisicoMoral(form.getIdProsOper()))){
						actualizarTipoCarteraManejador.guardarTipoCarteraFisica(form.getIdProsOper(), Long.parseLong(form.getIsConsumoComercial()));
					}else if(new Long(TipoAccesorio.PROSPECTOS_MORALES.getId()).equals(actualizarRfcCurpManejador.determinarFisicoMoral(form.getIdProsOper()))){
						actualizarTipoCarteraManejador.guardarTipoCarteraMoral(form.getIdProsOper(), Long.parseLong(form.getIsConsumoComercial()));
					}
					form.setMensajeCartera("cartera modificada");
					tiempo.detener();
					tiempo.imprimir();	
					
			}
	
	
	}
		
		RegistroTiempos tiempo = new RegistroTiempos("DETALLE_MODIFICAR","CONSULTAR");
		tiempo.start();
		form.setCurp(actualizarRfcCurpManejador.obtenerCurp(form.getIdProsOper()));
		form.setRfc(actualizarRfcCurpManejador.obtenerRfc(form.getIdProsOper()));
		form.setIsConsumoComercial(actualizarTipoCarteraManejador.consultarTipoCartera(form.getIdProsOper()));
		setearDatosObligadoSolidario(form);
		setearDatosBeneficiario(form);
		setearDatosRepresentanteLegal(form);
		setearDatosAvalesCurp(form);
		request.setAttribute("beneficiarioList", form.getBeneficiarioList());
		request.setAttribute("obligadoSolidarioList", form.getObligadoSolidarioList());
		request.setAttribute("representanteLegalList", form.getRepresentanteLegalList());
		request.setAttribute("avalesCurpList", form.getAvalesCurpList());
		
	}
	
	
	/**
	 * 
	 * @param form
	 * @throws FinanMadridException
	 */
	private void setearDatosAvalesCurp(ActualizacionRfcCurpCarteraForm form)throws FinanMadridException{
		try {
			List<VwConsultaAvales> avalesList =  (List<VwConsultaAvales>) actualizarRfcCurpManejador.obtenerObligadoSolidario(form.getIdProsOper());
			Prospecto prospecto = null;
			ProspectosFisicos prospectosFisicos = null;
			for (VwConsultaAvales elemento : avalesList) {
				ActualizacionRfcCurpCarteraBean bean = new ActualizacionRfcCurpCarteraBean();
				
				
				prospecto =(Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' and id.idPersona = ? ", elemento.getId().getIdProsOper(),elemento.getId().getIdPersona() );
				if(prospecto!=null){
					prospectosFisicos =(ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class , "idProsFisico = ? ", prospecto.getId().getIdAccesorio() );
					bean.setRfc(prospectosFisicos.getCurp());
				}
				
				bean.setIdPersona(elemento.getId().getIdPersona());
				bean.setIdProsOper(elemento.getId().getIdProsOper());
				bean.setNombreCompleto(elemento.getId().getNombre());
				form.getAvalesCurpList().add(bean);
			}
			
	    }catch(Exception e){
	    	e.printStackTrace();
	    }
	}
	/**
	 * 
	 * @param form
	 * @throws FinanMadridException
	 */
	private void setearDatosObligadoSolidario(ActualizacionRfcCurpCarteraForm form)throws FinanMadridException{
		try {
			List<VwConsultaAvales> avalesList =  (List<VwConsultaAvales>) actualizarRfcCurpManejador.obtenerObligadoSolidario(form.getIdProsOper());
			
			for (VwConsultaAvales elemento : avalesList) {
				ActualizacionRfcCurpCarteraBean bean = new ActualizacionRfcCurpCarteraBean();
				bean.setIdPersona(elemento.getId().getIdPersona());
				bean.setIdProsOper(elemento.getId().getIdProsOper());
				bean.setNombreCompleto(elemento.getId().getNombre());
				
				Fisicas fisicas = (Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ? ", 
						elemento.getId().getIdPersona());

				bean.setRfc(fisicas.getRfc());
				form.getObligadoSolidarioList().add(bean);
			}
			
	    }catch(Exception e){
	    	e.printStackTrace();
	    }
	}
	
	private void setearDatosBeneficiario(ActualizacionRfcCurpCarteraForm form)throws FinanMadridException{
		try {
			List<Beneficiarios> beneficiarioList =  (List<Beneficiarios>) actualizarRfcCurpManejador.consultarBeneficiario(form.getIdProsOper());
			
			for (Beneficiarios elemento : beneficiarioList) {
				ActualizacionRfcCurpCarteraBean bean = new ActualizacionRfcCurpCarteraBean();
				bean.setIdPersona(elemento.getIdBeneficiario());
				bean.setIdProsOper(form.getIdProsOper());
				bean.setNombreCompleto(((elemento.getNombre()==null)?"":elemento.getNombre())+" "+((elemento.getPaterno()==null)?"":elemento.getPaterno())+" "+((elemento.getMaterno()==null)?"":elemento.getMaterno()));
				bean.setRfc(elemento.getRfc());
				form.getBeneficiarioList().add(bean);
			}
			
	    }catch(Exception e){
	    	e.printStackTrace();
	    }
	}
	
	
	private void setearDatosRepresentanteLegal(ActualizacionRfcCurpCarteraForm form)throws FinanMadridException{
		try {
			Prospecto prospecto =(Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' ", form.getIdProsOper());
				if(prospecto != null){
					InfJuridica representanteLegal =  (InfJuridica) actualizarRfcCurpManejador.consultarRepresentanteLegal(form.getIdProsOper());
					ActualizacionRfcCurpCarteraBean bean = new ActualizacionRfcCurpCarteraBean();
					// se setea el id_inf_juridica
					bean.setIdPersona(representanteLegal.getIdInfJuridica());
					bean.setIdProsOper(form.getIdProsOper());
					bean.setNombreCompleto(((representanteLegal.getRepresentanteLegal()==null)?"":representanteLegal.getRepresentanteLegal()));
					bean.setRfc(representanteLegal.getRfcRepresentanteLegal());
					form.getRepresentanteLegalList().add(bean);
				}
			
	    }catch(Exception e){
	    	e.printStackTrace();
	    }
	}
	


	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
	}
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
	}

	
	//////////////////////////////////////////PUC_BUC
	@SuppressWarnings("unchecked")
	private void invocarPucBucActualiza(Long idProsOper, ActualizacionRfcCurpCarteraForm form){
		try {
			CatParametros catParametrosA = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, 
					"descripcion = ? ", SiafaConstantes.CANDADO_SWITCH_PUC_BUC);
			if("ACTIVO".equals(catParametrosA.getValor())){

				boolean calificaionRiesgo =false;
				List<FmatfTpldValidacion> fmatfTpldValidacionList = (List<FmatfTpldValidacion>) siafaManejador.findByProperties
				(FmatfTpldValidacion.class,"prospectoOperaciones.idProsOper = ? ",idProsOper);

				if(!fmatfTpldValidacionList.isEmpty()){
					for (FmatfTpldValidacion element : fmatfTpldValidacionList) {
						if(element.getFmatfTcatClasificacionRies()!=null){
							if(element.getFmatfTcatClasificacionRies().getIdClasificacion()!=null){
								calificaionRiesgo =true;
							}
						}
						
					}
				}
				
				if(calificaionRiesgo==false){
					
					CatParametros catParametrosB = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.USUARIO_PUC_BUC_ASESOR);
					if(catParametrosB.getValor() != null){
					TokenPucRes token=null;
					token = pucBucWsManejador.generarToken();
					
					if(token!= null && token.getCodigo().intValue()==0){
						DatosClienteAltaPucResp resultadoAlta=pucBucWsManejador.guardarCliente(token.getToken(),idProsOper.toString(),"PROSPECTO_UPDATE");
						if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
							if(new Integer(101).equals(resultadoAlta.getError().getCode())){
								form.setMensajePuc(resultadoAlta.getError().getMessage());
							}else if(new Integer(500).equals(resultadoAlta.getError().getCode())){
								form.setMensajePuc(resultadoAlta.getError().getMessage());
							}else if(new Integer(153).equals(resultadoAlta.getError().getCode())){
								form.setMensajePuc(resultadoAlta.getError().getMessage());
							}else if(new Integer(501).equals(resultadoAlta.getError().getCode())){
								form.setMensajePuc(resultadoAlta.getError().getMessage());
							}else if(new Integer(0).equals(resultadoAlta.getError().getCode())){
								form.setMensajePuc(resultadoAlta.getError().getMessage());
							}else if(new Integer(301).equals(resultadoAlta.getError().getCode())){
								form.setMensajePuc(resultadoAlta.getError().getMessage());
							}else if(new Integer(100).equals(resultadoAlta.getError().getCode())){
								form.setMensajePuc(resultadoAlta.getError().getMessage());
							}else if(new Integer(203).equals(resultadoAlta.getError().getCode())){
								form.setMensajePuc(resultadoAlta.getError().getMessage());
							}else if(new Integer(407).equals(resultadoAlta.getError().getCode())){
								form.setMensajePuc(resultadoAlta.getError().getMessage());
							}
						}
					}
					}else{
						form.setMensajePuc("Favor de ingresar credenciales de la PUC_BUC en el Menu SIAFA/Personas/Credenciales Puc Buc");
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	//////////////////////////////////////////PUC_BUC


	

	public void setPucBucWsManejador(PucBucWsManejador pucBucWsManejador) {
		this.pucBucWsManejador = pucBucWsManejador;
	}

	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	
	public void setActualizarRfcCurpManejador(
			ActualizarRfcCurpService actualizarRfcCurpManejador) {
		this.actualizarRfcCurpManejador = actualizarRfcCurpManejador;
	}
	public void setActualizarTipoCarteraManejador(
			ActualizarTipoCarteraService actualizarTipoCarteraManejador) {
		this.actualizarTipoCarteraManejador = actualizarTipoCarteraManejador;
	}
	
}
