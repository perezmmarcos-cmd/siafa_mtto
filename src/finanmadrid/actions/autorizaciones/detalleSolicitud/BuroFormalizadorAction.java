package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.buroCredito.BuroCreditoService;
import finanmadrid.comun.dominio.buroCredito.ConsultaBuro;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.beans.AutenticacionBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.BuroFormalizadorForm;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesSqlFilter;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtBurosAutentFormaliza;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;

public class BuroFormalizadorAction extends SiafaBaseAction{
	private static final Log log = LogFactory.getLog(BuroFormalizadorAction.class);
	private BuroCreditoService buroCreditoManejador;
	protected FilterService filterService;
	private DomiciliosService domicilioManejador;


	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {

		BuroFormalizadorForm forma = (BuroFormalizadorForm) baseForm;		

		if (forma.getOp() != null){
			if("consultarBuroFormalizador".equals(forma.getOp())){
				log.info(forma.getUsr()+": consultarBuroFormalizador...");
				
				RegistroTiempos tiempo = new RegistroTiempos("BURO_FORMALIZADOR","GUARDAR");
				tiempo.start();
				
				RelUsuarioPerfiles relUsuarioPerfiles =(RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ?", forma.getUser().getIdUsuario());
				
				if(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil().equals(SiafaConstantes.PERFIL_FORMALIZADOR) || relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil().equals(SiafaConstantes.SUPERVISOR_CREDITO) 
						|| relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil().equals(SiafaConstantes.PERFIL_GERENTE_CREDITO) || relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil().equals(SiafaConstantes.PERFIL_DIRECTOR_CREDITO)
						|| relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil().equals(SiafaConstantes.PERFIL_ADMINISTRADOR)) {
					
					SolicitantesSqlFilter  solicitantesSqlFilter = new SolicitantesSqlFilter(forma.getIdProsOper(),true);
					@SuppressWarnings("unchecked")
					List<SqlSolicitantes> solicitantesList = (List<SqlSolicitantes>) filterService.findBySqlFilter(solicitantesSqlFilter);
					
					VwClientesProspecto vwClientesProspecto =(VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ?", forma.getIdProsOper());
					consultarBuroFormalizador(forma, solicitantesList, vwClientesProspecto.getIdPersona(),forma.getIdProsOper());	
					
					forma.setMensajeExito("Se logro la consulta BC");
				}else {
					
					forma.setMensajeExito("No es el Perfil Adecuado");
				}
				
				
				tiempo.detener();
				tiempo.imprimir();
			}
		}
	}

	/**
	 * consulta de buro de formalizacion solo para titulares
	 * @param buroDeCreditoForm
	 * @param solicitantesList
	 * @param idPersona
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	private void consultarBuroFormalizador(BuroFormalizadorForm buroDeCreditoForm, List<SqlSolicitantes> solicitantesList, Long idPersona, Long idProsOper) throws FinanMadridException {
		try {

			AutenticacionBean autenticacionBean = new AutenticacionBean();

			CatParametros usuario = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_USUARIO.getId(), CatParametros.class);
			CatParametros password = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_PASSWORD.getId(), CatParametros.class);
			CatParametros host = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_HOST.getId(), CatParametros.class);
			CatParametros puerto = (CatParametros) siafaManejador.findById(ParametrosBD.BURO_PUERTO.getId(), CatParametros.class);
			
			autenticacionBean.setUsuarioServicioBuro(usuario.getValor());
			autenticacionBean.setPasswordServicioBuro(password.getValor());
			autenticacionBean.setHostServicioBuro(host.getValor());
			autenticacionBean.setPuertoServicioBuro(Integer.parseInt(puerto.getValor()));

			Fisicas personaFisica = (Fisicas) siafaManejador.findById(idPersona, Fisicas.class);
			autenticacionBean.setPrimerNombre(personaFisica.getNombre());
			autenticacionBean.setApellidoPaterno(personaFisica.getPaterno());
			autenticacionBean.setApellidoMaterno(personaFisica.getMaterno());
			autenticacionBean.setRfc(personaFisica.getRfc());

			SqlConsultaDomicilios domicilio = domicilioManejador.consultarDomiciliosColonia(idProsOper, Rol.valueOf("TITULAR").getIdLong(), "S", idPersona, TipoPersona.getTipoPersonaById(1L));

			autenticacionBean.setCodigoPostal(domicilio.getCp().getCp());
			autenticacionBean.setDireccion(Parser.strQuitaAcentos(domicilio.getDomicilio().getCalle()) + " " + domicilio.getDomicilio().getNumeroExt());
			autenticacionBean.setMunicipio(Parser.strQuitaAcentos(domicilio.getCp().getMunicipio()));
			autenticacionBean.setEstado(domicilio.getCp().getCatEstados().getAbreviatura());

			/** ***************************************** */
			// ENVIAR Y GUARDAR CONSULTA A BURO			

//			if (!isAutenticado(getSolicitanteAutenticacion(solicitantesList, buroDeCreditoForm.getSolicitud().getCliente().getIdProsOper()), buroDeCreditoForm.getSolicitante().getIdPersona())) {

				// Consulta por autenticacion				
				CatParametros condicionalTimeOut = (CatParametros) siafaManejador.findById(ParametrosBD.CONDICIONAL_TIME_OUT_BURO_CREDITO.getId(), CatParametros.class);
				String condicionalTime_out = condicionalTimeOut.getValor();
				
				CatParametros timeOut = (CatParametros) siafaManejador.findById(ParametrosBD.TIME_OUT_BURO_CREDITO.getId(), CatParametros.class);
				String time_out = timeOut.getValor();
				
				ConsultaBuro consultaBuro = new ConsultaBuro();
				consultaBuro.enviarConsultaOriginal(autenticacionBean, condicionalTime_out, time_out);

				Prospecto prospecto = new Prospecto(idProsOper, idPersona, 1L, null, TipoAccesorio.AUTENTICACION_BURO_FORMALIZACION.getIdLong(), Rol.valueOf("TITULAR").getIdLong(), null);

				FmatFtBurosAutentFormaliza fmatFtBurosAutentFormaliza = buroCreditoManejador.guardarConsultaBuroFormalizador(buroDeCreditoForm.getUser().getUsuario(), prospecto, consultaBuro);
				
				Prospecto prospectoAnt = new Prospecto();
				prospectoAnt.setId(new ProspectoId());
				prospectoAnt.getId().setCatAccesorios(new CatAccesorios());
				prospectoAnt.getId().getCatAccesorios().setTipoAccesorio(TipoAccesorio.AUTENTICACION_BURO_FORMALIZACION.getIdLong());
				prospectoAnt.getId().setCatPersonas(new CatPersonas());
				prospectoAnt.getId().getCatPersonas().setTipoPersona(1L);
				prospectoAnt.getId().setCatRoles(new CatRoles());
				prospectoAnt.getId().getCatRoles().setIdRol(Rol.valueOf("TITULAR").getIdLong());
				prospectoAnt.getId().setProspectoOperaciones(new ProspectoOperaciones());
				prospectoAnt.getId().getProspectoOperaciones().setIdProsOper(idProsOper);
				prospectoAnt.getId().setIdPersona(idPersona);
				
				Prospecto prospectoActivo =(Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 28 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ", idProsOper);
				prospectoAnt.getId().setIdAccesorio(prospectoActivo.getId().getIdAccesorio());
				
				if(fmatFtBurosAutentFormaliza.getIdAutentFormaliza()!=null) {
					buroCreditoManejador.deshabilitaBuroActual(prospectoAnt, fmatFtBurosAutentFormaliza.getIdAutentFormaliza());
				}
				
//				if (fmatFtBurosAutentFormaliza != null && fmatFtBurosAutentFormaliza.getCatEstatusAutenticacion() != null && !EstatusAutenticacion.AUTENTICADO.getId().equals(fmatFtBurosAutentFormaliza.getCatEstatusAutenticacion().getIdEstatusAutenticacion())) {
//					buroDeCreditoForm.setBurosAutenticados(burosAutenticados);
//					if(buroDeCreditoForm.getBurosAutenticados() !=null)
//						if(buroDeCreditoForm.getBurosAutenticados().getCadEnviada() !=null)
//							if(buroDeCreditoForm.getBurosAutenticados().getCadEnviada().length()> 58)
//								buroDeCreditoForm.getBurosAutenticados().setCadEnviada(buroDeCreditoForm.getBurosAutenticados().getCadEnviada().substring(58));
//					
//					throw new FinanMadridException("error.validacion","No se logró la autenticación, Buro de Crédito regresa la cadena: "+burosAutenticados.getCadRecibida());
//				}
				
//			}
		} catch (FinanMadridException fme) {
			throw fme;
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Enviando consulta (por Original) a socket de BC, " + e.getLocalizedMessage());
			throw new FinanMadridException(e, "error.general", "Consultando BC, " + e.getLocalizedMessage());
		}

	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		BuroFormalizadorForm forma = (BuroFormalizadorForm) baseForm;		
		
		Prospecto prospectoActivo =(Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 28 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ", forma.getIdProsOper());
		if(prospectoActivo != null) {
			List<FmatFtBurosAutentFormaliza> fmatFtBurosAutentFormalizaList = (List<FmatFtBurosAutentFormaliza>) siafaManejador.findByProperties(FmatFtBurosAutentFormaliza.class, "idAutentFormaliza = ? ",prospectoActivo.getId().getIdAccesorio());
			if(!fmatFtBurosAutentFormalizaList.isEmpty()) {
				forma.setListaBurosAutenticadosForma(fmatFtBurosAutentFormalizaList);
			}			
		}

		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
	}

	
	public void setBuroCreditoManejador(BuroCreditoService buroCreditoManejador) {
		this.buroCreditoManejador = buroCreditoManejador;
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	public void setDomicilioManejador(DomiciliosService domicilioManejador) {
		this.domicilioManejador = domicilioManejador;
	}
	
}
