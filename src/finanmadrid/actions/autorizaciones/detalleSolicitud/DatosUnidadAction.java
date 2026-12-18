package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.autorizaciones.consultas.ConsultaSolicitudesPorCriterioAction;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesManejador;
import finanmadrid.dominio.solicitud.DatosUnidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.DatosDeLaUnidadForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatFtEstatusAnalisis;
import finanmadrid.persistencia.pojo.FmatFtScoringTripartito;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class DatosUnidadAction extends DetalleSolicitudAction {
	private static final Log log = LogFactory.getLog(DatosUnidadAction.class);
	private DatosUnidadService datosUnidadManejador;
	private ObservacionesManejador observacionesManejador;


	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		loadDetalle(autorizacionBaseForm, session, request, response);
		DatosDeLaUnidadForm datosDeLaUnidadForm = (DatosDeLaUnidadForm) autorizacionBaseForm;
		datosDeLaUnidadForm.setAction("datosUnidad");
		datosDeLaUnidadForm.setForward("datosUnidad");
		switch (AutorizacionOperaciones.getIdByDescription(datosDeLaUnidadForm.getOp())) {
		case REDIRECCIONAR:
			datosDeLaUnidadForm.setOp("");
			datosDeLaUnidadForm.setForward(ConsultaSolicitudesPorCriterioAction.FORWARD_CONSULTA_POR_CRITERIO);
			break;
		default:
//			List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperty("id.catUsuarios.idUsuario", autorizacionBaseForm.getUser().getIdUsuario(), RelUsuarioPerfiles.class);
//			if(relUsuarioPerfiles.size() != 0){
//				for(RelUsuarioPerfiles rup: relUsuarioPerfiles){
//					datosDeLaUnidadForm.setCvePerfil(rup.getId().getCatPerfiles().getCvePerfil());
//				}
//			}
			
			if(datosDeLaUnidadForm.getOp().equals("guardar")){
				guardarNci(autorizacionBaseForm);
			}
			
			if("vistoBuenoSubprime".equals(datosDeLaUnidadForm.getOp())){
				
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Modificar vistoBuenoSubprime...");
				
				RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", datosDeLaUnidadForm.getUser().getIdUsuario());

				if(SiafaConstantes.DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						SiafaConstantes.GERENTE_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    SiafaConstantes.PERFIL_SOPORTEPRO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||
						    		SiafaConstantes.SUPERVISOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    				SiafaConstantes.ANALISTA_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())   
						    		
				){
				if(datosDeLaUnidadForm != null){
					if(datosDeLaUnidadForm.getSolicitud() != null){
						if(datosDeLaUnidadForm.getSolicitud().getCliente()!= null){
							if(datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper()!= null){
									
								FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ? ",datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper());
								
								if(fmatFtScoringTripartito != null){
									
									if(fmatFtScoringTripartito.getVoBoNivelFacultado() == null) {
										
										CatParametros catParametrosAprobacion = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);

										if("ACTIVO".equals(catParametrosAprobacion.getValor())) {
											if(datosDeLaUnidadForm.getSolicitud().getCliente() != null) {
												if(datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper() != null) {
													VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findById(datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper(), VwClientesProspecto.class);
													if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
														  
														 fmatFtScoringTripartito.setVoBoNivelFacultado("VOBO_NIVEL_FACULTADO");
													     siafaManejador.guardar(fmatFtScoringTripartito);
														
														  ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper(), ProspectoOperaciones.class);
													      Prospecto prospectoObservacion = new Prospecto(prospectoOperacion, vwClientesProspecto.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),SiafaConstantes.ACTIVO);
													      if(observacionesManejador != null) {
														      ObservacionOperaciones observacionOperacionesSubprime = observacionesManejador.observacionGeneral("VOBO_NIVEL_FACULTADO: ", autorizacionBaseForm.getUser().getIdUsuario());
														      observacionesManejador.guardarObservaciones(observacionOperacionesSubprime, prospectoObservacion);
													      }
														}	
													}
												}
											}
										
									}else {
										fmatFtScoringTripartito.setVoBoNivelFacultado(null);
									    siafaManejador.guardar(fmatFtScoringTripartito);
									}
								}
								} 
							} 
						} 	
					} 
				}
			}
			
			if("firmaFacultada".equals(datosDeLaUnidadForm.getOp())){
				
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Modificar firmaFacultada...");
				
				RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", datosDeLaUnidadForm.getUser().getIdUsuario());

				if(SiafaConstantes.DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						SiafaConstantes.GERENTE_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    SiafaConstantes.PERFIL_SOPORTEPRO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||
						    		SiafaConstantes.SUPERVISOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    				SiafaConstantes.ANALISTA_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())   
						    		
				){
				if(datosDeLaUnidadForm != null){
					if(datosDeLaUnidadForm.getSolicitud() != null){
						if(datosDeLaUnidadForm.getSolicitud().getCliente()!= null){
							if(datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper()!= null){
									
								//FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ? ",datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper());
								FmatFtEstatusAnalisis fmatFtEstatusAnalisis =(FmatFtEstatusAnalisis)siafaManejador.findUniqueByProperties(FmatFtEstatusAnalisis.class, "prospectoOperaciones.idProsOper = ?", datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper());

								if(fmatFtEstatusAnalisis != null){
									
									if(fmatFtEstatusAnalisis.getFirmasFacultadas()== null) {
										
										CatParametros catParametrosAprobacion = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);

										if("ACTIVO".equals(catParametrosAprobacion.getValor())) {
											if(datosDeLaUnidadForm.getSolicitud().getCliente() != null) {
												if(datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper() != null) {
													//VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findById(datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper(), VwClientesProspecto.class);
													//if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
														  
														fmatFtEstatusAnalisis.setFirmasFacultadas("FIRMA_FACULTADA");
													     siafaManejador.guardar(fmatFtEstatusAnalisis);
														
//														  ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper(), ProspectoOperaciones.class);
//													      Prospecto prospectoObservacion = new Prospecto(prospectoOperacion, vwClientesProspecto.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),SiafaConstantes.ACTIVO);
//													      if(observacionesManejador != null) {
//														      ObservacionOperaciones observacionOperacionesSubprime = observacionesManejador.observacionGeneral("VOBO_NIVEL_FACULTADO: ", autorizacionBaseForm.getUser().getIdUsuario());
//														      observacionesManejador.guardarObservaciones(observacionOperacionesSubprime, prospectoObservacion);
//													      }
														//}	
													}
												}
											}
										
									}else {
										fmatFtEstatusAnalisis.setFirmasFacultadas(null);
									    siafaManejador.guardar(fmatFtEstatusAnalisis);
									}
								}
								} 
							} 
						} 	
					} 
				}
			}
			
			log.info("Usuario: " + autorizacionBaseForm.getUser().getUsuario() + " - Datos de la unidad...");
			RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_DATOS_UNIDAD","CONSULTAR");
			tiempo.start();
			consultarDatosDeUnidad(datosDeLaUnidadForm);
			tiempo.detener();
			tiempo.imprimir();
			break;
		}
	}
	
	@SuppressWarnings("unchecked")
	private void consultarDatosDeUnidad(DatosDeLaUnidadForm datosDeLaUnidadForm) throws FinanMadridException{
		try {
			Long idProsOper = datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper();

			ProspectoOperaciones prospecto = (ProspectoOperaciones)siafaManejador.findById(idProsOper, ProspectoOperaciones.class);
			if(prospecto != null){
				datosDeLaUnidadForm.setCveEstatus(prospecto.getCatStatusOperacion().getCveStatus());
			}
			
			datosDeLaUnidadForm.setFinanciamientos(datosUnidadManejador.consultaFinanciamientos(idProsOper));
			
			for(ResidenciaMovtosCotizacion financiamiento: datosDeLaUnidadForm.getFinanciamientos()){
				if(financiamiento.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().equals(AccesoriosFinanciados.LOCALIZADOR.getIdAcc())){
					datosDeLaUnidadForm.setProveedorLocalizador(datosUnidadManejador.consultaProveedor(idProsOper, AccesoriosFinanciados.LOCALIZADOR));
				}
				if(financiamiento.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().equals(AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc())){
					datosDeLaUnidadForm.setProveedorSeguroEspecial(datosUnidadManejador.consultaProveedor(idProsOper, AccesoriosFinanciados.SEGURO_ESPECIAL));
				}
				
				
			}
			
			datosDeLaUnidadForm.setCotizacion(datosDeLaUnidadForm.getFinanciamientos().get(0).getId().getCotizaciones());		
			datosDeLaUnidadForm.setProveedor(datosUnidadManejador.consultaProveedor(idProsOper, AccesoriosFinanciados.AUTO));
			datosDeLaUnidadForm.setVehiculo(datosUnidadManejador.consultaInfVehiculo(idProsOper));
			datosDeLaUnidadForm.setBitacora(datosUnidadManejador.bitacoraCotizaciones(idProsOper));
			datosDeLaUnidadForm.setTotalFinanciado(datosUnidadManejador.totalFinanciado(idProsOper));

			if(datosDeLaUnidadForm.getVehiculo() != null){
				datosDeLaUnidadForm.setTxtNciRepuve(datosDeLaUnidadForm.getVehiculo().getNciRepuve());
			}
			
			List<VariantesExtra> pagosIrregulares = datosUnidadManejador.consultaPagosIrregulates(idProsOper);

			Double totalIrregular = 0.0;
			VariantesExtra extra = new VariantesExtra();
			if (!pagosIrregulares.isEmpty()) {
				for (Object pagos : pagosIrregulares) {
					extra = (VariantesExtra) pagos;
					totalIrregular = totalIrregular + extra.getImportePago();
				}
			}
			datosDeLaUnidadForm.setPagosIrregulares(pagosIrregulares);
			datosDeLaUnidadForm.setNumPagosIrregulares(pagosIrregulares.size());
			datosDeLaUnidadForm.setTotalPagosIrregulares(totalIrregular);
			
			FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ? ",datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper());

			datosDeLaUnidadForm.setVisibleVoBoSubprime("INACTIVO");
			
			CatParametros catParametrosAprobacion = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);
			if("ACTIVO".equals(catParametrosAprobacion.getValor())) {
				if(datosDeLaUnidadForm != null){
					if(datosDeLaUnidadForm.getSolicitud() != null){
						if(datosDeLaUnidadForm.getSolicitud().getCliente()!= null){
							if(datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper()!= null){
//								FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ? ",datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper());
								if(fmatFtScoringTripartito!=null){
									datosDeLaUnidadForm.setVisibleVoBoSubprime("ACTIVO");
								} 
							} 
						} 
					} 	
				} 			
			}
			
			datosDeLaUnidadForm.setVisibleParametrosCalculadoraSubprime("INACTIVO");
			
			CatParametros catParametrosCalculadoraSubprime = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.PERFILES_PARAMETROS_CALCULADORA_SUBPRIME);
			final String[] perfilesF = catParametrosCalculadoraSubprime.getValor().split(",");
			List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",datosDeLaUnidadForm.getUser().getIdUsuario());
			for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
				for (int i = 0; i < perfilesF.length; i++) {
					if(perfilesF[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())) {
						datosDeLaUnidadForm.setVisibleParametrosCalculadoraSubprime("ACTIVO");
					}
				}
			}
			
			datosDeLaUnidadForm.setVisibleParametrosIncompletoEstatus("INACTIVO");
			
			CatParametros catParametrosIncompleto = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.PERFILES_PARAMETROS_INCOMPLETO);
			final String[] perfilesIncompleto = catParametrosIncompleto.getValor().split(",");
			List<RelUsuarioPerfiles> relUsuarioIncompleto = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",datosDeLaUnidadForm.getUser().getIdUsuario());
			for (RelUsuarioPerfiles element : relUsuarioIncompleto) {
				for (int i = 0; i < perfilesIncompleto.length; i++) {
					if(perfilesIncompleto[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())) {
						datosDeLaUnidadForm.setVisibleParametrosIncompletoEstatus("ACTIVO");
					}
				}
			}
			
			datosDeLaUnidadForm.setVisibleParametrosFirmasFacultadas("INACTIVO");
			
			CatParametros catParametrosFirmasFacultadas = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.PERFILES_PARAMETROS_FIRMAS_FACULTADAS);
			final String[] perfilesFacultadas = catParametrosFirmasFacultadas.getValor().split(",");
			List<RelUsuarioPerfiles> relUsuarioFacultadas = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",datosDeLaUnidadForm.getUser().getIdUsuario());
			for (RelUsuarioPerfiles element : relUsuarioFacultadas) {
				for (int i = 0; i < perfilesFacultadas.length; i++) {
					if(perfilesFacultadas[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())) {
						datosDeLaUnidadForm.setVisibleParametrosFirmasFacultadas("ACTIVO");
					}
				}
			}
			
			if("ACTIVO".equals(catParametrosAprobacion.getValor())) {
//				FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) 
//				siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ? ",datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper());
				if(fmatFtScoringTripartito != null){
					if(fmatFtScoringTripartito.getVoBoNivelFacultado() != null){
						datosDeLaUnidadForm.setMensajeVoBoSubPrime("ENVIADO");
					}
				}
			}
			FmatFtEstatusAnalisis fmatFtEstatusAnalisis =(FmatFtEstatusAnalisis)siafaManejador.findUniqueByProperties(FmatFtEstatusAnalisis.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
			if(fmatFtEstatusAnalisis != null) {
				if(fmatFtEstatusAnalisis.getFirmasFacultadas() != null) {
					datosDeLaUnidadForm.setFirmasFacultadasDescripcion((fmatFtEstatusAnalisis.getFirmasFacultadas()==null?"":fmatFtEstatusAnalisis.getFirmasFacultadas()));
				}
			}
	
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar los datos de la unidad");
		}
	}
	
	//MACA 23/08/2016 Agregar función guardar NCI
	public void guardarNci(AutorizacionBaseForm autorizacionBaseForm) throws FinanMadridException{
		DatosDeLaUnidadForm datosDeLaUnidadForm = (DatosDeLaUnidadForm) autorizacionBaseForm;
		Long idProsOper = datosDeLaUnidadForm.getSolicitud().getCliente().getIdProsOper();
		datosDeLaUnidadForm.setVehiculo(datosUnidadManejador.consultaInfVehiculo(idProsOper));
				
		Vehiculos vehiculo = (Vehiculos)siafaManejador.findById(datosDeLaUnidadForm.getVehiculo().getIdVehiculo(), Vehiculos.class);
		vehiculo.setNciRepuve(datosDeLaUnidadForm.getTxtNciRepuve());
		siafaManejador.guardar(vehiculo);
		
	}
	
	public void cosuultarMarcas() throws FinanMadridException{
		try {
			
			
		} catch (Exception e) {
			throw new FinanMadridException("Error al consultar marcas.");
		}
		
	}

	public void setDatosUnidadManejador(DatosUnidadService datosUnidadManejador) {
		this.datosUnidadManejador = datosUnidadManejador;
	}
	
	public void setObservacionesManejador(ObservacionesManejador observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}
}
