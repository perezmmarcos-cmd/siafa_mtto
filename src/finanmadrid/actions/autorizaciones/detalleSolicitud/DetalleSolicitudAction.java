package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.excel.GeneradorExcel;

import finanmadrid.actions.autorizaciones.AutorizacionBaseAction;
import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.beans.autorizaciones.temp.SolicitudesMora;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.seguridad.MenusManejador.OrdenamientoMenu;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AutorizacionesConstantes.PantallasAutorizaciones;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCausasCancelacion;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCausasRechazos;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService;
import finanmadrid.dominio.solicitud.estadisticas.SolicitudesEstadisticasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.DetalleSolicitudForm;
import finanmadrid.persistencia.ext.pojo.SaldosImpagadosExt.CamposSaldosImpagados;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.solicitud.SolicitudesPorCriterioSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesSqlFilter;
import finanmadrid.persistencia.filters.usuarios.CatNivelCriteriaFilter;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatFtCancelacion;
import finanmadrid.persistencia.pojo.FmatFtListasNegras;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTCalidadBitacora;
import finanmadrid.persistencia.pojo.FmatfTCatStatusCalidad;
import finanmadrid.persistencia.pojo.FmatfTrechazos;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

/**
 * 
 * @author apelaez
 * @author amarroqu
 * @author jesusechm
 */
@SuppressWarnings("unchecked")
public abstract class DetalleSolicitudAction extends AutorizacionBaseAction {
	private static Log log = LogFactory.getLog(DetalleSolicitudAction.class);
	
	private OperacionesEstadisticasService operacionesEstadisticasManejador;
	private SolicitudesEstadisticasService solicitudesEstadisticasManejador;	
	protected GeneradorExcel generadorExcel;


	
	
	protected void loadDetalle(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{		
		DetalleSolicitudForm detalleSolicitudForm = (DetalleSolicitudForm) autorizacionBaseForm;
		log.debug("Usuario:"+autorizacionBaseForm.getUser().getUsuario()+" - Cargando detalle de solicitud "+detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper()+"...");
		try {
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Modificar diasObservaciones...");
				
				RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", autorizacionBaseForm.getUser().getIdUsuario());
				if(SiafaConstantes.DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						SiafaConstantes.GERENTE_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    SiafaConstantes.PERFIL_SOPORTEPRO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    	SiafaConstantes.SUPERVISOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())
						    		
				){
					detalleSolicitudForm.setMostrarReporteOperacion("ACTIVO");
					
				}
				
				
				
				if(SiafaConstantes.DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						SiafaConstantes.GERENTE_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    SiafaConstantes.PERFIL_SOPORTEPRO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    		SiafaConstantes.PERFIL_ANALISTA_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    			SiafaConstantes.SUPERVISOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())
						    		
				){
					detalleSolicitudForm.setVisibleEstudioSocioeconomico("ACTIVO");
					
				}
			
			//Datos del cliente de la solicitud
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findById(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper(), VwClientesProspecto.class);
			
			consultarRechazoCancelacion(vwClientesProspecto.getProspectoOperaciones().getIdProsOper(),detalleSolicitudForm);
			
			CatParametros catParametrosListasNegras = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.PERFILES_ACCESO_BOTON_LISTAS_NEGRAS);
			final String[] perfilesVisualizar = catParametrosListasNegras.getValor().split(",");
			detalleSolicitudForm.setBotonListasNegrasVisible(true);
			
			List<RelUsuarioPerfiles> relUsuarioPerfilesListasNegras = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",autorizacionBaseForm.getUser().getIdUsuario());
			for (RelUsuarioPerfiles element : relUsuarioPerfilesListasNegras) {
				for (int i = 0; i < perfilesVisualizar.length; i++) {
					if(perfilesVisualizar[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
						detalleSolicitudForm.setBotonListasNegrasVisible(false);
					}
				}
			}
			
			CatParametros catParametrosRepetitivos = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
			SolicitudesPorCriterioSqlFilter solicitudesSqlFilter = new SolicitudesPorCriterioSqlFilter(new SolicitudAsignadaBean(vwClientesProspecto.getProspectoOperaciones().getIdProsOper()),catParametrosRepetitivos.getValor());
			solicitudesSqlFilter.setUniqueOperation(UniqueOperation.single());
			detalleSolicitudForm.setSolicitud((SqlSolicitudAsignada) filterService.getUniqueResultBySqlFilter(solicitudesSqlFilter));
			
			SolicitantesSqlFilter solicitantesSqlFilter = new SolicitantesSqlFilter(vwClientesProspecto.getProspectoOperaciones().getIdProsOper(), Rol.TITULAR);
			solicitantesSqlFilter.setUniqueOperation(UniqueOperation.single());
			detalleSolicitudForm.setCliente((SqlSolicitantes)filterService.getUniqueResultBySqlFilter(solicitantesSqlFilter));
			
			//Oficina, asesor y presriptor
			detalleSolicitudForm.setOficina(Decora.getFullName(detalleSolicitudForm.getSolicitud().getOficina()));
			CatNivelCriteriaFilter catNivelCriteriaFilter = new CatNivelCriteriaFilter(vwClientesProspecto.getProspectoOperaciones().getDatosPerNiveles().getCatNivel2());
			detalleSolicitudForm.setAsesor(Decora.getFullName((DatosPerNiveles) filterService.getUniqueResultByCriteriaFilter(catNivelCriteriaFilter)));
			detalleSolicitudForm.setPrescriptor(Decora.getFullName(vwClientesProspecto.getProspectoOperaciones().getDatosPerNiveles()));
			
			//Solicitantes
			solicitantesSqlFilter = new SolicitantesSqlFilter(vwClientesProspecto.getProspectoOperaciones().getIdProsOper());
			List<SqlSolicitantes> solicitantesList = (List<SqlSolicitantes>) filterService.findBySqlFilter(solicitantesSqlFilter);
			request.setAttribute("solicitantesList", solicitantesList);
			
			//Estatus de operaciones activas
			List<Long> estatusOperacionList = new ArrayList<Long>();
			estatusOperacionList.add(EstatusOperacion.FALLIDO.getClave());
			estatusOperacionList.add(EstatusOperacion.FRAUDE_DEL_CLIENTE.getClave());
			estatusOperacionList.add(EstatusOperacion.FRAUDE_NO_ATRIBUIBLE.getClave());
			estatusOperacionList.add(EstatusOperacion.JURIDICO.getClave());
			estatusOperacionList.add(EstatusOperacion.SINIESTRO.getClave());
			estatusOperacionList.add(EstatusOperacion.VEHICULO_RETIRADO.getClave());
			estatusOperacionList.add(EstatusOperacion.VENCIDO.getClave());
			estatusOperacionList.add(EstatusOperacion.VIGENTE.getClave());
			
			//Saldo Insoluto Activas
			detalleSolicitudForm.setImporteInsolutoOperacionesVigentes((Double)operacionesEstadisticasManejador.consultarSaldoInsoluto(solicitantesList, estatusOperacionList.toArray(new Long[0])));

			// Saldo  Aprobadas
			detalleSolicitudForm.setImporteSolicitudesAprobadas((Double)solicitudesEstadisticasManejador.consultarMontoFinanciado(UniqueOperation.sum(VwMontoFinanciado.MONTO),solicitantesList, EstatusOperacion.APROBADO.getClave(),EstatusOperacion.PRE_APROBADA.getClave(),EstatusOperacion.IMPRESO.getClave()));

			// Impagados Titular
			detalleSolicitudForm.setImporteImpagadosTitular((Double)operacionesEstadisticasManejador.consultarImpagados(UniqueOperation.sum(CamposSaldosImpagados.SALDOS_IMPAGADOS.getAtributo()),solicitantesList,Rol.TITULAR,estatusOperacionList.toArray(new Long[0])));

			// Impagados Avales
			detalleSolicitudForm.setImporteImpagadosAvales((Double)operacionesEstadisticasManejador.consultarImpagados(UniqueOperation.sum(CamposSaldosImpagados.SALDOS_IMPAGADOS.getAtributo()),solicitantesList,Rol.AVAL,estatusOperacionList.toArray(new Long[0])));
			
			detalleSolicitudForm.setVisibleReestructura("INACTIVO");
			if(detalleSolicitudForm != null){
				if(detalleSolicitudForm.getSolicitud() != null){
					if(detalleSolicitudForm.getSolicitud().getCliente()!= null){
						if(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper()!= null){
							
						FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) 
						siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
							if(fmatFtRelReestructurados!=null){
								detalleSolicitudForm.setVisibleReestructura("ACTIVO");
							} 
						} 
					} 
				} 	
			} 
			
			
			if("ActualizarBrutos".equals(detalleSolicitudForm.getOp())){

				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Modificar ingresos brutos...");
				//RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", autorizacionBaseForm.getUser().getIdUsuario());
				
				if(SiafaConstantes.DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						SiafaConstantes.GERENTE_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    SiafaConstantes.PERFIL_SOPORTEPRO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    		SiafaConstantes.ANALISTA_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    			SiafaConstantes.SUPERVISOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) 
				){
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());

					if(EstatusOperacion.INGRESADA.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
							EstatusOperacion.CONDICIONADA.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
							EstatusOperacion.RECONCIDERAR.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
							EstatusOperacion.PRE_APROBADA.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
							EstatusOperacion.APROBADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
							EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
							EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())
					
					){
						detalleSolicitudForm.setOp("");
					    Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 6 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ", detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
					    InfEconomicaFisica infEconomicaFisica = (InfEconomicaFisica) siafaManejador.findUniqueByProperties(InfEconomicaFisica.class, "idIef = ? ", prospecto.getId().getIdAccesorio());
					    
					    infEconomicaFisica.setIngresoBruto(detalleSolicitudForm.getBrutosTxt());
					    infEconomicaFisica.setIngresoFijo(detalleSolicitudForm.getNetoTxt());
					    infEconomicaFisica.setIngresoBienRaiz(detalleSolicitudForm.getVariableTxt());
					    infEconomicaFisica.setOtroIngreso(detalleSolicitudForm.getOtrosIngresosTxt());
					    
					    infEconomicaFisica.setIngresoBienRaizConcepto(detalleSolicitudForm.getIngresoBienRaizOtroConceptoTxt());
					    infEconomicaFisica.setIngresoOtroConcepto(detalleSolicitudForm.getIngresoOtroConceptoTxt());
					    
					    
					    siafaManejador.guardar(infEconomicaFisica);
					}
				    
				}
					
			}
			
			if("guardarIne".equals(detalleSolicitudForm.getOp())){
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- GUARDAR_INE...");
				
				List<Prospecto> prospectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and statusActivo = 'S' and id.catAccesorios.tipoAccesorio in(4) and id.prospectoOperaciones.idProsOper = ? ",detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
				if(!prospectoLista.isEmpty()){
						for (Prospecto element : prospectoLista) {
							ProspectosFisicos prospectosFisicos = (ProspectosFisicos) 
							siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
							prospectosFisicos.setNumeroIdentificacion(detalleSolicitudForm.getNumeroIdentificacionF());
							siafaManejador.guardar(prospectosFisicos);
						}
				}
				
				List<Prospecto> prospectoDocumentosLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and statusActivo = 'S' and id.catAccesorios.tipoAccesorio in(10) and id.prospectoOperaciones.idProsOper = ? ",detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
				if(!prospectoDocumentosLista.isEmpty()){
					for (Prospecto element : prospectoDocumentosLista) {
						CatDocumentos catDocumentos = (CatDocumentos) 
						siafaManejador.findUniqueByProperties(CatDocumentos.class, "id.catTipoDocumentos.tipoDocumento = 3 and id.idDocumento = ? ", element.getId().getIdAccesorio());
						if(catDocumentos != null){
							siafaManejador.eliminar(element);
							Prospecto prospecto = new Prospecto();
							prospecto.setId(new ProspectoId());
							prospecto.getId().setIdAccesorio(detalleSolicitudForm.getComboDocumentos());
							prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
							prospecto.getId().getProspectoOperaciones().setIdProsOper(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
							prospecto.getId().setCatPersonas(new CatPersonas());
							prospecto.getId().getCatPersonas().setTipoPersona(detalleSolicitudForm.getCliente().getTipoPersona());
							prospecto.getId().setCatRoles(new CatRoles());
							prospecto.getId().getCatRoles().setIdRol(1L);
							prospecto.getId().setIdPersona(detalleSolicitudForm.getCliente().getIdPersona());
							prospecto.getId().setCatAccesorios(new CatAccesorios());
							prospecto.getId().getCatAccesorios().setTipoAccesorio(10L);
							prospecto.setStatusActivo("S");
							siafaManejador.guardar(prospecto);
						}
					}
				}
				
				
				
				
			}
			
			
			if("estatusCalidad".equals(detalleSolicitudForm.getOp())){
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Modificar Estatus Calidad...");
				//RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", autorizacionBaseForm.getUser().getIdUsuario());
				if(SiafaConstantes.DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						SiafaConstantes.GERENTE_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    SiafaConstantes.PERFIL_SOPORTEPRO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    		SiafaConstantes.ANALISTA_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    			SiafaConstantes.SUPERVISOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())
				){
					
					if(detalleSolicitudForm.getSolicitud() != null){
						if(detalleSolicitudForm.getSolicitud().getCliente() != null){
							if(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper() != null){
								FmatfTCalidadBitacora fmatfTCalidadBitacora = (FmatfTCalidadBitacora) siafaManejador.findUniqueByProperties(FmatfTCalidadBitacora.class, "prospectoOperaciones.idProsOper = ? ", detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
								if(fmatfTCalidadBitacora == null){
									FmatfTCalidadBitacora calidad =  new FmatfTCalidadBitacora();
									calidad.setFmatfTCatStatusCalidad(new FmatfTCatStatusCalidad(SiafaConstantes.CALIDAD_TODAS));
									calidad.setProspectoOperaciones(new ProspectoOperaciones(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper()));
									calidad.setCatUsuarios(new CatUsuarios(detalleSolicitudForm.getIdUsr()));
									calidad.setFechaAnalisis(new Date());
									siafaManejador.guardar(calidad);
								}else{
									if(fmatfTCalidadBitacora.getFmatfTCatStatusCalidad() != null){
										if(SiafaConstantes.CALIDAD_APROBADO.equals(fmatfTCalidadBitacora.getFmatfTCatStatusCalidad().getIdCatStatusCalidad()) || SiafaConstantes.CALIDAD_RECHAZADO.equals(fmatfTCalidadBitacora.getFmatfTCatStatusCalidad().getIdCatStatusCalidad())  ){
											fmatfTCalidadBitacora.setFmatfTCatStatusCalidad(new FmatfTCatStatusCalidad(SiafaConstantes.CALIDAD_TODAS));
											siafaManejador.guardar(fmatfTCalidadBitacora);
										}
									}
									
								}								
							}							
						}
					}
				
				 }
			}
			
			if("aprobacionReestructurasNormal".equals(detalleSolicitudForm.getOp()) || "aprobacionReestructurasExcepcion".equals(detalleSolicitudForm.getOp()) ){
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Modificar aprobacionReestructuras...");
				if(SiafaConstantes.DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						SiafaConstantes.GERENTE_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    SiafaConstantes.PERFIL_SOPORTEPRO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||
						    		SiafaConstantes.SUPERVISOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    				SiafaConstantes.ANALISTA_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())   
						    		
				){
								if(detalleSolicitudForm != null){
									if(detalleSolicitudForm.getSolicitud() != null){
										if(detalleSolicitudForm.getSolicitud().getCliente()!= null){
											if(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper()!= null){
												
													String leyendaAnalisis = "";
													FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) 
													siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
													
													if(fmatFtRelReestructurados != null){
																            if("aprobacionReestructurasNormal".equals(detalleSolicitudForm.getOp())){
																            	fmatFtRelReestructurados.setAprobacionCredito("REVISADO_NORMAL");
																			    leyendaAnalisis = "REVISADO POR EL AREA DE ANALISIS";
					
																            }else if("aprobacionReestructurasExcepcion".equals(detalleSolicitudForm.getOp())){
																            	fmatFtRelReestructurados.setAprobacionCredito("REVISADO_EXCEPCION");
																			    leyendaAnalisis = "REVISADO POR EL AREA DE ANALISIS CON EXCEPCION";
																            	
																            }
																			
																		    siafaManejador.guardar(fmatFtRelReestructurados);
																		
																			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) 
																			siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
																			
																			ObservacionOperaciones observacionOperaciones = observacion(
																					leyendaAnalisis, autorizacionBaseForm.getUser().getUsuario(), "", "", "", "", "", "");
																			Prospecto prospecto = new Prospecto(prospectoOperaciones, vwClientesProspecto.getIdPersona(), vwClientesProspecto.getTp(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
																					SiafaConstantes.ACTIVO);
																			
																			observacionOperaciones.setFechaObservacion(new Date());
																			siafaManejador.guardar(observacionOperaciones);
				
																			prospecto.getId().setIdAccesorio(observacionOperaciones.getIdObservacionOperacion());
																			prospecto.setStatusActivo(SiafaConstantes.ACTIVO);
																			siafaManejador.guardar(prospecto);
													}
							
													
											} 
										} 
									} 	
								} 
				 }
			}
		
			if(detalleSolicitudForm != null){
				if(detalleSolicitudForm.getSolicitud() != null){
					if(detalleSolicitudForm.getSolicitud().getCliente()!= null){
						if(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper()!= null){

							FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) 
							siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
							if(fmatFtRelReestructurados != null){
								detalleSolicitudForm.setAprobacionEstatusReestructura((fmatFtRelReestructurados.getAprobacionCredito()==null?"":fmatFtRelReestructurados.getAprobacionCredito()));
							}
							
						} 
					} 
				} 	
			} 
			
			
			
			if("diasObservaciones".equals(detalleSolicitudForm.getOp())){
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Modificar diasObservaciones...");
				//RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", autorizacionBaseForm.getUser().getIdUsuario());
				if(SiafaConstantes.DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						SiafaConstantes.GERENTE_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    SiafaConstantes.PERFIL_SOPORTEPRO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||
						    		SiafaConstantes.SUPERVISOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  
						    		
				){
					
					if(detalleSolicitudForm.getSolicitud() != null){
						if(detalleSolicitudForm.getSolicitud().getCliente() != null){
							if(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper() != null){
								CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.DISTANCIA_DIAS_VISITA_OCULAR);
									if(detalleSolicitudForm.getDiasParametro()!= null){
										catParametros.setValor(detalleSolicitudForm.getDiasParametro().toString());
										siafaManejador.guardar(catParametros);
								}								
							}							
						}
					}
				
				 }
			}
			
			if("referidos".equals(detalleSolicitudForm.getOp())){
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Modificar referidos...");
				//RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", autorizacionBaseForm.getUser().getIdUsuario());
				if(SiafaConstantes.DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						SiafaConstantes.GERENTE_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    SiafaConstantes.PERFIL_SOPORTEPRO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ||
						    		SiafaConstantes.PERFIL_ANALISTA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||
						    				SiafaConstantes.SUPERVISOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) 
				){
					if(detalleSolicitudForm.getSolicitud() != null){
						if(detalleSolicitudForm.getSolicitud().getCliente() != null){
							if(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper() != null){
								
								VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) 
								siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ", detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
								Cotizaciones cotizaciones = (Cotizaciones) 
								siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
								
								if(cotizaciones != null){
									cotizaciones.setEjecutivoC((detalleSolicitudForm.getEjecutivoCI()==null?"":detalleSolicitudForm.getEjecutivoCI()));
									cotizaciones.setRegionalCi((detalleSolicitudForm.getRegionalCI()==null?"":detalleSolicitudForm.getRegionalCI()));
									cotizaciones.setSucursalCi((detalleSolicitudForm.getSucursalCI()==null?"":detalleSolicitudForm.getSucursalCI()));
										siafaManejador.guardar(cotizaciones);
								}	
									
									
									
									
							}							
						}
					}
				
				 }
			}
			
			
			
			if(detalleSolicitudForm.getSolicitud() != null){
				if(detalleSolicitudForm.getSolicitud().getCliente() != null){
					if(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper() != null){
			
						List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (6) and statusActivo = 'S' ", detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
						if(prospectoNuevoLista!=null){
							for (Prospecto element : prospectoNuevoLista) {
								if(!prospectoNuevoLista.isEmpty()){
									InfEconomicaFisica infEconomicaFisica = (InfEconomicaFisica) siafaManejador.findUniqueByProperties(InfEconomicaFisica.class, "idIef = ? ", element.getId().getIdAccesorio());
								    
									detalleSolicitudForm.setBrutosTxt(infEconomicaFisica.getIngresoBruto());
									detalleSolicitudForm.setNetoTxt(infEconomicaFisica.getIngresoFijo());
									detalleSolicitudForm.setVariableTxt(infEconomicaFisica.getIngresoBienRaiz());
									detalleSolicitudForm.setOtrosIngresosTxt(infEconomicaFisica.getOtroIngreso());
									detalleSolicitudForm.setIngresoBienRaizOtroConceptoTxt(infEconomicaFisica.getIngresoBienRaizConcepto());
									detalleSolicitudForm.setIngresoOtroConceptoTxt(infEconomicaFisica.getIngresoOtroConcepto());
									
									
									VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) 
									siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ", detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
									Cotizaciones cotizaciones = (Cotizaciones) 
									siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", 
											vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
								if(cotizaciones!= null){
									detalleSolicitudForm.setEjecutivoCI((cotizaciones.getEjecutivoC()==null?"":cotizaciones.getEjecutivoC()));
									detalleSolicitudForm.setSucursalCI((cotizaciones.getSucursalCi()==null?"":cotizaciones.getSucursalCi()));
									detalleSolicitudForm.setRegionalCI((cotizaciones.getRegionalCi()==null?"":cotizaciones.getRegionalCi()));
								}
									
									
									
								}
							}			
						}
			
			
					}
				}
			}
			
			
			if(detalleSolicitudForm.getSolicitud() != null){
				if(detalleSolicitudForm.getSolicitud().getCliente() != null){
					if(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper() != null){
								FmatfTCalidadBitacora fmatfTCalidadBitacora = (FmatfTCalidadBitacora) siafaManejador.findUniqueByProperties(FmatfTCalidadBitacora.class, "prospectoOperaciones.idProsOper = ? ", detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
								if(fmatfTCalidadBitacora != null){
									detalleSolicitudForm.setMensajeEnvioCalidadDatos("Se envío");
								}else{
									detalleSolicitudForm.setMensajeEnvioCalidadDatos("");
								}					
					}
				}
			}
			
		} catch (FinanMadridException e) {	
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al consultar el detalle de la solicitud "+detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
		}
	}
	

	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		
		DetalleSolicitudForm detalleSolicitudForm = (DetalleSolicitudForm) autorizacionBaseForm;
		request.setAttribute("menuAutorizaciones", menusManejador.obtenerElementosMenu(PantallasAutorizaciones.MENU_AUTORIZACIONES.getClave(),autorizacionBaseForm.getUser().getIdUsuario()));
		
		if (TipoPersona.FISICA.getId().equals(detalleSolicitudForm.getCliente().getTipoPersona())){
			request.setAttribute("subMenuDetalleSolicitud", menusManejador.obtenerElementosMenu(PantallasAutorizaciones.MENU_DETALLE_SOLICITUD_FISICAS.getClave(),autorizacionBaseForm.getUser().getIdUsuario(),OrdenamientoMenu.CLAVE_ASC));
		} else if (TipoPersona.MORAL.getId().equals(detalleSolicitudForm.getCliente().getTipoPersona())){
			request.setAttribute("subMenuDetalleSolicitud", menusManejador.obtenerElementosMenu(PantallasAutorizaciones.MENU_DETALLE_SOLICITUD_MORALES.getClave(),autorizacionBaseForm.getUser().getIdUsuario(),OrdenamientoMenu.CLAVE_ASC));
		}
		getSolicitudesMora(request);
		
		if(detalleSolicitudForm.getSolicitud() != null){
			if(detalleSolicitudForm.getSolicitud().getCliente() != null){
				if(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper() != null){
							FmatfTCalidadBitacora fmatfTCalidadBitacora = (FmatfTCalidadBitacora) siafaManejador.findUniqueByProperties(FmatfTCalidadBitacora.class, "prospectoOperaciones.idProsOper = ? ", detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper());
							if(fmatfTCalidadBitacora != null){
								detalleSolicitudForm.setMensajeEnvioCalidadDatos("Se envío");
							}else{
								detalleSolicitudForm.setMensajeEnvioCalidadDatos("");
							}					
				}
			}
		}
		
		
		if(detalleSolicitudForm.getSolicitud() != null){
			if(detalleSolicitudForm.getSolicitud().getCliente() != null){
				if(detalleSolicitudForm.getSolicitud().getCliente().getIdProsOper() != null){
						CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.DISTANCIA_DIAS_VISITA_OCULAR);
					if(catParametros!= null){
						detalleSolicitudForm.setDiasParametro(new Long(catParametros.getValor()));
					}	
				}	
			}
		}
		
	}

	
	protected void getSolicitudesMora(HttpServletRequest request) {
		List<SolicitudesMora> list = new ArrayList<SolicitudesMora>();
		SolicitudesMora solicitud = new SolicitudesMora();
		solicitud.setDomicilio("domicilio");
		solicitud.setRazonSocial("razonSocial");
		solicitud.setRelacion("relacion");
		solicitud.setTelefonos("telefonos");
		list.add(solicitud);
		request.setAttribute("listSolicitudes", list);

	}
	
	public ObservacionOperaciones observacion(String observacion, String usuario,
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
	
	private void consultarRechazoCancelacion(Long idProsOper, DetalleSolicitudForm detalleSolicitudForm)  throws FinanMadridException{
		try {
			String rechazoCancelacion = "";
			
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_LISTAS_NEGRAS_LEYENDA_AUTORIZACIONES);
			
			if("ACTIVO".equals(catParametros.getValor())) {
				
				
				Boolean estatusActualValido = false;
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);

				if(prospectoOperaciones != null) {
					if(prospectoOperaciones.getCatStatusOperacion() != null) {
						if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null) {
							if(EstatusOperacion.CANCELADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())  || EstatusOperacion.RECHAZADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ) {
								estatusActualValido = true;
							}
						}
					}
				}
				
				CatParametros catParametrosValidaRule = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.VALIDAR_RULE_LISTAS_NEGRAS_ESTATUS_ACTUAL);
				if("ACTIVO".equals(catParametrosValidaRule.getValor())) {

					// opera solo si es cancelado o rechazado
					if(estatusActualValido) {
						
						List<FmatfTrechazos> fmatfTrechazosList = (List<FmatfTrechazos>) siafaManejador.findByProperties(FmatfTrechazos.class, "prospectoOperaciones.idProsOper = ?  ",idProsOper);
						  if(!fmatfTrechazosList.isEmpty()) {
							  for (FmatfTrechazos element : fmatfTrechazosList) {
								  if(element.getCatCausasRechazo5() != null) {
									  if(element.getCatCausasRechazo5().getIdCausaRechazo() != null) {
										  if(TipoCausasRechazos.DOCUMENTACION_INCONGRUENTE.getClave().equals(element.getCatCausasRechazo5().getIdCausaRechazo())) {
											  rechazoCancelacion = "Debes guardar esta solicitud en listas negras, proviene de: RECHAZO DOCUMENTACION INCONGRUENTE";
										  }
									  }
								  }
							}
						  }
						  
						List<FmatFtCancelacion> fmatFtCancelacionList = (List<FmatFtCancelacion>) siafaManejador.findByProperties(FmatFtCancelacion.class, "prospectoOperaciones.idProsOper = ?  ",idProsOper);
						  if(!fmatFtCancelacionList.isEmpty()) {
							  for (FmatFtCancelacion element : fmatFtCancelacionList) {
								  if(element.getIdDatosIncorrectos() != null) {
									  if(element.getIdDatosIncorrectos().getIdCausaCancelacion() != null) {
										  if(TipoCausasCancelacion.DATOS_INCORRECTOS.getClave().equals(element.getIdDatosIncorrectos().getIdCausaCancelacion())) {
											  rechazoCancelacion = "Debes guardar esta solicitud en listas negras, proviene de: CANCELACION DATOS INCORRECTOS";
										  }
									  }
								  }
							}
						  }
						  
						  
						List<FmatFtListasNegras> list = (List<FmatFtListasNegras>) siafaManejador.findByProperties(FmatFtListasNegras.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
						if(!list.isEmpty()) {
							rechazoCancelacion = "";
						}
						
						detalleSolicitudForm.setMensajeDetermina(rechazoCancelacion);
						
						if(!list.isEmpty()) {
							detalleSolicitudForm.setMensajeListasNegras("La solicitud se encuentra en Listas Negras");
						}else {
							detalleSolicitudForm.setMensajeListasNegras("");
						}
						
					}else {
						detalleSolicitudForm.setMensajeDetermina("");
						
						
						List<FmatFtListasNegras> list = (List<FmatFtListasNegras>) siafaManejador.findByProperties(FmatFtListasNegras.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
						if(!list.isEmpty()) {
							rechazoCancelacion = "";
						}
						
						detalleSolicitudForm.setMensajeDetermina(rechazoCancelacion);
						
						if(!list.isEmpty()) {
							detalleSolicitudForm.setMensajeListasNegras("La solicitud se encuentra en Listas Negras");
						}else {
							detalleSolicitudForm.setMensajeListasNegras("");
						}
						
						
						
					}
					
				}else {
					
							//opera con el historico
							List<FmatfTrechazos> fmatfTrechazosList = (List<FmatfTrechazos>) siafaManejador.findByProperties(FmatfTrechazos.class, "prospectoOperaciones.idProsOper = ?  ",idProsOper);
							  if(!fmatfTrechazosList.isEmpty()) {
								  for (FmatfTrechazos element : fmatfTrechazosList) {
									  if(element.getCatCausasRechazo5() != null) {
										  if(element.getCatCausasRechazo5().getIdCausaRechazo() != null) {
											  if(TipoCausasRechazos.DOCUMENTACION_INCONGRUENTE.getClave().equals(element.getCatCausasRechazo5().getIdCausaRechazo())) {
												  rechazoCancelacion = "Debes guardar esta solicitud en listas negras, proviene de: RECHAZO DOCUMENTACION INCONGRUENTE";
											  }
										  }
									  }
								}
							  }
							  
							List<FmatFtCancelacion> fmatFtCancelacionList = (List<FmatFtCancelacion>) siafaManejador.findByProperties(FmatFtCancelacion.class, "prospectoOperaciones.idProsOper = ?  ",idProsOper);
							  if(!fmatFtCancelacionList.isEmpty()) {
								  for (FmatFtCancelacion element : fmatFtCancelacionList) {
									  if(element.getIdDatosIncorrectos() != null) {
										  if(element.getIdDatosIncorrectos().getIdCausaCancelacion() != null) {
											  if(TipoCausasCancelacion.DATOS_INCORRECTOS.getClave().equals(element.getIdDatosIncorrectos().getIdCausaCancelacion())) {
												  rechazoCancelacion = "Debes guardar esta solicitud en listas negras, proviene de: CANCELACION DATOS INCORRECTOS";
											  }
										  }
									  }
								}
							  }
							  
							  
							List<FmatFtListasNegras> list = (List<FmatFtListasNegras>) siafaManejador.findByProperties(FmatFtListasNegras.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
							if(!list.isEmpty()) {
								rechazoCancelacion = "";
							}
							
							detalleSolicitudForm.setMensajeDetermina(rechazoCancelacion);
							
							if(!list.isEmpty()) {
								detalleSolicitudForm.setMensajeListasNegras("La solicitud se encuentra en Listas Negras");
							}else {
								detalleSolicitudForm.setMensajeListasNegras("");
							}
					
					
					
				}
				
				
				
			}
					  
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error consultarRechazoCancelacion");
		}
	}

	public void setGeneradorExcel(GeneradorExcel generadorExcel) {
		this.generadorExcel = generadorExcel;
	}


	public void setOperacionesEstadisticasManejador(OperacionesEstadisticasService operacionesEstadisticasManejador) {
		this.operacionesEstadisticasManejador = operacionesEstadisticasManejador;
	}

	public void setSolicitudesEstadisticasManejador(SolicitudesEstadisticasService solicitudesEstadisticasManejador) {
		this.solicitudesEstadisticasManejador = solicitudesEstadisticasManejador;
	}
	
	
}
