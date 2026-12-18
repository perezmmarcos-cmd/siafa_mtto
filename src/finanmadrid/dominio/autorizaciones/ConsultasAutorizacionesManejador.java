package finanmadrid.dominio.autorizaciones;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCargaListasNegras;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.credito.ConsultarRepetitivoEnTripartitoSqlFilter;
import finanmadrid.persistencia.filters.solicitud.SolicitudesPorCriterioSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmafCatCargaListasNegras;
import finanmadrid.persistencia.pojo.FmatFtListasNegras;
import finanmadrid.persistencia.pojo.FmatFtRepetitivos;
import finanmadrid.persistencia.pojo.FmatFtScoringTripartito;
import finanmadrid.persistencia.pojo.FmatfCatPresuntamenteAlterado;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaRepetitivos;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ConsultasAutorizacionesManejador extends SiafaManejador implements ConsultasAutorizacionesService {
	private static final Log log = LogFactory.getLog(ConsultasAutorizacionesManejador.class);

	private FilterService filterService;
	private ObservacionesService observacionesManejador;
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.Consultas.ConsultasAutorizacionesService#consultarSolicitudes(finanmadrid.beans.autorizaciones.SolicitudAsignadaBean)
	 */
	@Override
	public List<SqlSolicitudAsignada> consultarSolicitudes(final SolicitudAsignadaBean solicitudAsignadaBean, final int index, final int tamanioPagina) throws FinanMadridException {
		log.debug("Consultando solicitudes...");
		try {
			CatParametros catParametrosRepetitivos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
			SolicitudesPorCriterioSqlFilter sqlFilter = new SolicitudesPorCriterioSqlFilter(solicitudAsignadaBean,catParametrosRepetitivos.getValor());
			sqlFilter.setSort("asp.fecha_asignacion", SortDirection.DESCENDENTE);
			List<SqlSolicitudAsignada> lista = (List<SqlSolicitudAsignada>) filterService.findBySqlFilter(sqlFilter, index, tamanioPagina);

			List<SqlSolicitudAsignada> listaSinIncompletos = new ArrayList<SqlSolicitudAsignada>(lista.size());

	        for (SqlSolicitudAsignada it : lista) {
	            String inc = it.getIncompleto();
	            if (inc != null && inc.trim().equalsIgnoreCase("INCOMPLETO")) {
	                continue;
	            }
	            listaSinIncompletos.add(it);
	        }
			return listaSinIncompletos;
		} catch (Exception e){
			throw new FinanMadridException(e,"error.general", "Al consultar solicitudes");
		}		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.ConsultasAutorizacionesService#contarSolicitudes(finanmadrid.beans.autorizaciones.SolicitudAsignadaBean)
	 */
	@Override
	public int contarSolicitudes(final SolicitudAsignadaBean solicitudAsignadaBean) throws FinanMadridException {
		log.debug("Contando solicitudes...");
		try {
			CatParametros catParametrosRepetitivos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
			SolicitudesPorCriterioSqlFilter sqlFilter = new SolicitudesPorCriterioSqlFilter(solicitudAsignadaBean,catParametrosRepetitivos.getValor());
			sqlFilter.setUniqueOperation(UniqueOperation.count("distinct (po.id_pros_oper)"));
			return ((BigDecimal) filterService.getUniqueResultBySqlFilter(sqlFilter)).intValue();
		} catch (Exception e){
			throw new FinanMadridException(e,"error.general", "Al contar solicitudes");
		}		
	}

	
	@Override
	public void guardarListasNegrasAutorizaciones(Long idRol, Long idProsOper,TipoCargaListasNegras tipoCargaListasNegras, Long idUsuario, Long presuntamente,
			String institucionBancaria, String identificacion, String comprobanteIngresos, String comprobanteDomicilio, String estudioVisita, String comentariosRelevantes) throws FinanMadridException {
		log.debug("guardarListasNegrasAutorizaciones...");
		try {
			
			String nombreAval = "";
			String paternoAval = "";
			String maternoAval = "";
			String rfcAval = "";
			
			VwClientesProspecto vwClientesProspecto =(VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",  idProsOper);
			ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",  idProsOper);

			List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) findByProperties(VwConsultaAvales.class 
						, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
			  if(!vwAvalesProspectoList.isEmpty()) {
				  for (VwConsultaAvales element : vwAvalesProspectoList) {
					  if(element != null) {
						  if(element.getId() != null) {
							  if(element.getId().getIdPersona() != null) {
								  if(TipoPersona.FISICA.getId().equals(Parser.mkLong(element.getId().getTipoPersona()))) {
									  Fisicas fisicas =(Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ? ",  element.getId().getIdPersona());
									  nombreAval = (fisicas.getNombre()==null?"":fisicas.getNombre());
									  paternoAval = (fisicas.getPaterno()==null?"":fisicas.getPaterno());
									  maternoAval = (fisicas.getMaterno()==null?"":fisicas.getMaterno());
									  rfcAval = (fisicas.getRfc()==null?"":fisicas.getRfc());
								  }else if(TipoPersona.MORAL.getId().equals(Parser.mkLong(element.getId().getTipoPersona()))) {
									  Morales morales =(Morales) findUniqueByProperties(Morales.class, "idPersona = ? ",  element.getId().getIdPersona());
									  nombreAval = (morales.getRazonSocial()==null?"":morales.getRazonSocial());
									  paternoAval = "";
									  maternoAval = "";
									  rfcAval = (morales.getRfc()==null?"":morales.getRfc());
								  }
							  } 
						  } 
					  }
				}
			  }
			  
			  
			  if(vwAvalesProspectoList.isEmpty()) {
				  if(AperturaConstantes.Rol.AVAL.getIdLong().equals(idRol)) {
					  return;
				  }
				  
			  }
			  
			  FmatFtListasNegras fmatFtListasNegras =(FmatFtListasNegras) findUniqueByProperties(FmatFtListasNegras.class, "prospectoOperaciones.idProsOper = ? and catRoles.idRol = ? ",  idProsOper,idRol);

			  ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) findById(idProsOper, ProspectoOperaciones.class);
		      Prospecto prospecto = new Prospecto(prospectoOperacion, vwClientesProspecto.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),SiafaConstantes.ACTIVO);
		      ObservacionOperaciones observacionOperaciones = observacion("COINCIDENCIA EN LISTAS CON LA SOLICITUD: "+idProsOper, idUsuario);
		      
			  if(fmatFtListasNegras != null) {
				  
				  if(AperturaConstantes.Rol.TITULAR.getIdLong().equals(idRol)) {
					  fmatFtListasNegras.setNombre((vwClientesProspecto.getNombre()==null?"":vwClientesProspecto.getNombre()));
					  fmatFtListasNegras.setPaterno((vwClientesProspecto.getPaterno()==null?"":vwClientesProspecto.getPaterno()));
					  fmatFtListasNegras.setMaterno((vwClientesProspecto.getMaterno()==null?"":vwClientesProspecto.getMaterno()));
					  fmatFtListasNegras.setRfc((vwClientesProspecto.getRfc()==null?"":vwClientesProspecto.getRfc()));
				  }else if(AperturaConstantes.Rol.AVAL.getIdLong().equals(idRol)) {
					  fmatFtListasNegras.setNombre(nombreAval);
					  fmatFtListasNegras.setPaterno(paternoAval);
					  fmatFtListasNegras.setMaterno(maternoAval);
					  fmatFtListasNegras.setRfc(rfcAval);
				  }
								  
				  fmatFtListasNegras.getProspectoOperaciones().setIdProsOper(idProsOper);
				  fmatFtListasNegras.getCatRoles().setIdRol(idRol);
				  
				  if(fmatFtListasNegras.getCatUsuarios() == null) {
					  fmatFtListasNegras.setCatUsuarios(new CatUsuarios());
					  fmatFtListasNegras.getCatUsuarios().setIdUsuario(idUsuario);
				  }else {
					  fmatFtListasNegras.getCatUsuarios().setIdUsuario(idUsuario);
				  }
				  
				  if(presuntamente != null) {
					  fmatFtListasNegras.setFmatfCatPresuntamenteAlterado(new FmatfCatPresuntamenteAlterado(presuntamente));
				  }
				  if(institucionBancaria !=null) {
					  fmatFtListasNegras.setInstitucionBancaria(institucionBancaria);
				  }
				  if(identificacion !=null) {
					  fmatFtListasNegras.setIdentificacion(identificacion);
				  }
				  if(comprobanteIngresos !=null) {
					  fmatFtListasNegras.setComprobanteIngresos(comprobanteIngresos);
				  }
				  if(comprobanteDomicilio !=null) {
					  fmatFtListasNegras.setComprobanteDomicilio(comprobanteDomicilio);
				  }
				  if(estudioVisita !=null) {
					  fmatFtListasNegras.setEstudioVisita(estudioVisita);
				  }
				  if(comentariosRelevantes !=null) {
					  fmatFtListasNegras.setComentariosRelevantes(comentariosRelevantes);
				  }
				  
				  if(prospectoOperaciones.getFechaEntrada()!= null) {
					  fmatFtListasNegras.setFecha((prospectoOperaciones.getFechaEntrada()));
				  }
				  
				  fmatFtListasNegras.setFmafCatCargaListasNegras(new FmafCatCargaListasNegras(tipoCargaListasNegras.getClave()));
				  guardar(fmatFtListasNegras);
				  observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);	
				  
			  }else {
				  
				  FmatFtListasNegras fmatFtListasNegrasNuevo = new FmatFtListasNegras();
				  
				  
				  if(AperturaConstantes.Rol.TITULAR.getIdLong().equals(idRol)) {
					  fmatFtListasNegrasNuevo.setNombre((vwClientesProspecto.getNombre()==null?"":vwClientesProspecto.getNombre()));
					  fmatFtListasNegrasNuevo.setPaterno((vwClientesProspecto.getPaterno()==null?"":vwClientesProspecto.getPaterno()));
					  fmatFtListasNegrasNuevo.setMaterno((vwClientesProspecto.getMaterno()==null?"":vwClientesProspecto.getMaterno()));
					  fmatFtListasNegrasNuevo.setRfc((vwClientesProspecto.getRfc()==null?"":vwClientesProspecto.getRfc()));
				  }else if(AperturaConstantes.Rol.AVAL.getIdLong().equals(idRol)) {
					  fmatFtListasNegrasNuevo.setNombre(nombreAval);
					  fmatFtListasNegrasNuevo.setPaterno(paternoAval);
					  fmatFtListasNegrasNuevo.setMaterno(maternoAval);
					  fmatFtListasNegrasNuevo.setRfc(rfcAval);
				  }
				  
				  fmatFtListasNegrasNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				  fmatFtListasNegrasNuevo.setCatRoles(new CatRoles());
				  fmatFtListasNegrasNuevo.getCatRoles().setIdRol(idRol);
				  fmatFtListasNegrasNuevo.setCatUsuarios(new CatUsuarios());
				  fmatFtListasNegrasNuevo.getCatUsuarios().setIdUsuario(idUsuario);
			   
				  if(presuntamente != null) {
					  fmatFtListasNegrasNuevo.setFmatfCatPresuntamenteAlterado(new FmatfCatPresuntamenteAlterado(presuntamente));
				  }
				  if(institucionBancaria !=null) {
					  fmatFtListasNegrasNuevo.setInstitucionBancaria(institucionBancaria);
				  }
				  if(identificacion !=null) {
					  fmatFtListasNegrasNuevo.setIdentificacion(identificacion);
				  }
				  if(comprobanteIngresos !=null) {
					  fmatFtListasNegrasNuevo.setComprobanteIngresos(comprobanteIngresos);
				  }
				  if(comprobanteDomicilio !=null) {
					  fmatFtListasNegrasNuevo.setComprobanteDomicilio(comprobanteDomicilio);
				  }
				  if(estudioVisita !=null) {
					  fmatFtListasNegrasNuevo.setEstudioVisita(estudioVisita);
				  }
				  if(comentariosRelevantes !=null) {
					  fmatFtListasNegrasNuevo.setComentariosRelevantes(comentariosRelevantes);
				  }
				  
				  if(prospectoOperaciones.getFechaEntrada() != null) {
					  fmatFtListasNegrasNuevo.setFecha(prospectoOperaciones.getFechaEntrada());
				  }
				  
				  fmatFtListasNegrasNuevo.setFmafCatCargaListasNegras(new FmafCatCargaListasNegras(tipoCargaListasNegras.getClave()));
				  guardar(fmatFtListasNegrasNuevo);
				  observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);	
				  
			}
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarListasNegrasAutorizaciones");
		}
	}
	
	@Override
	public void eliminarListasNegrasIndividual(Long idListasNegras) throws FinanMadridException {
		log.debug("eliminarListasNegrasIndividual...");
		try {
			  FmatFtListasNegras fmatFtListasNegras =(FmatFtListasNegras) findUniqueByProperties(FmatFtListasNegras.class, "idListasNegras = ? ",  idListasNegras);
			  if(fmatFtListasNegras != null) {
				  eliminar(fmatFtListasNegras);
			  }
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error eliminarListasNegrasIndividual");
		}
	}
	
	@Override
	public void guardarClienteRepetitivoFisicas(Long idProsOper, Long idPersona, Long idUsuario) throws FinanMadridException {
		log.debug("guardarClienteRepetitivoFisicas...");
		try {
			Long conteoLiquidado =SiafaConstantes.CERO_LONG;
			Long conteoTresMeses = SiafaConstantes.CERO_LONG;
			Long conteaSolicitudes = SiafaConstantes.CERO_LONG;
			Long conteoAmortizaDoceMeses = SiafaConstantes.CERO_LONG;
			
			String liquidado ="";
			String liquidarAntesTresMeses = "";
			String amortizaAlMenosDoceMeses = "";
			
			CatParametros catParametrosEstatus = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CI_SCORE_ESTATUS_REPETITIVOS);
			
			ConsultarRepetitivoEnTripartitoSqlFilter  filter =new ConsultarRepetitivoEnTripartitoSqlFilter(idPersona,catParametrosEstatus.getValor());
			List <SqlConsultaRepetitivos> lista = (List <SqlConsultaRepetitivos>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()) {
				for (SqlConsultaRepetitivos element : lista) {
					
					conteoLiquidado = (element.getConteoLiquida()==null?0L:element.getConteoLiquida());
					conteoTresMeses = (element.getConteoTresMeses()==null?0L:element.getConteoTresMeses());
					conteaSolicitudes = (element.getContarSolicitudes()==null?0L:element.getContarSolicitudes());
					conteoAmortizaDoceMeses = (element.getConteoAmortizaMasDeDoce()==null?0L:element.getConteoAmortizaMasDeDoce());
					
					liquidado = (element.getConteoLiquidaResult()==null?"NO":element.getConteoLiquidaResult());
					liquidarAntesTresMeses = (element.getConteoTresMesesResult()==null?"NO":element.getConteoTresMesesResult());
					amortizaAlMenosDoceMeses = (element.getDoceMesesResult()==null?"NO":element.getDoceMesesResult());
					
				}
			}
			
				
			if("SI".equals(liquidado) || "SI".equals(liquidarAntesTresMeses) || "SI".equals(amortizaAlMenosDoceMeses)) {
				
				FmatFtRepetitivos fmatFtRepetitivoSolicitud =(FmatFtRepetitivos) findUniqueByProperties(FmatFtRepetitivos.class
						, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? ",  idProsOper,idPersona);
				
				if(fmatFtRepetitivoSolicitud != null) {
					
					fmatFtRepetitivoSolicitud.setFisicas(new Fisicas(idPersona));
					fmatFtRepetitivoSolicitud.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					fmatFtRepetitivoSolicitud.setCatUsuarios(new CatUsuarios(idUsuario));
					
					fmatFtRepetitivoSolicitud.setAmortizaAlMenosDoceMesesResult(amortizaAlMenosDoceMeses);
					fmatFtRepetitivoSolicitud.setLiquidadoResult(liquidado);
					fmatFtRepetitivoSolicitud.setLiquidarAntesTresMesesResult(liquidarAntesTresMeses);
					
					fmatFtRepetitivoSolicitud.setConteoAmortizaDoceMeses(conteoAmortizaDoceMeses);
					fmatFtRepetitivoSolicitud.setConteoLiquidado(conteoLiquidado);
					fmatFtRepetitivoSolicitud.setConteoSolicitudes(conteaSolicitudes);
					fmatFtRepetitivoSolicitud.setConteoTresMeses(conteoTresMeses);
					
					fmatFtRepetitivoSolicitud.setFecha(new Date());
					guardar(fmatFtRepetitivoSolicitud);
					
				}else {
					
					FmatFtRepetitivos fmatFtRepetitivosNuevo = new FmatFtRepetitivos();
					
					fmatFtRepetitivosNuevo.setFisicas(new Fisicas(idPersona));
					fmatFtRepetitivosNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					fmatFtRepetitivosNuevo.setCatUsuarios(new CatUsuarios(idUsuario));
					
					fmatFtRepetitivosNuevo.setAmortizaAlMenosDoceMesesResult(amortizaAlMenosDoceMeses);
					fmatFtRepetitivosNuevo.setLiquidadoResult(liquidado);
					fmatFtRepetitivosNuevo.setLiquidarAntesTresMesesResult(liquidarAntesTresMeses);
					
					fmatFtRepetitivosNuevo.setConteoAmortizaDoceMeses(conteoAmortizaDoceMeses);
					fmatFtRepetitivosNuevo.setConteoLiquidado(conteoLiquidado);
					fmatFtRepetitivosNuevo.setConteoSolicitudes(conteaSolicitudes);
					fmatFtRepetitivosNuevo.setConteoTresMeses(conteoTresMeses);
					
					fmatFtRepetitivosNuevo.setFecha(new Date());
					guardar(fmatFtRepetitivosNuevo);
					
				}
				
				
				List<FmatFtRepetitivos> listaRepetitivos = (List<FmatFtRepetitivos>)findByProperties(FmatFtRepetitivos.class, 
						"fisicas.idPersona = ? and prospectoOperaciones.idProsOper != ?  ",idPersona,idProsOper);
				if(!listaRepetitivos.isEmpty()) {
				
					for (FmatFtRepetitivos element : listaRepetitivos) {
						
						if(element != null) {
							if(element.getProspectoOperaciones() != null) {
								if(element.getProspectoOperaciones().getIdProsOper() != null) {
									if(element.getFisicas() != null) {
										if(element.getFisicas().getIdPersona() != null) {
											
											FmatFtRepetitivos fmatFtRepetitivos =(FmatFtRepetitivos) findUniqueByProperties(FmatFtRepetitivos.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? "
													,  element.getProspectoOperaciones().getIdProsOper(),element.getFisicas().getIdPersona());
											if(fmatFtRepetitivos != null) {
												
												fmatFtRepetitivos.setFisicas(new Fisicas(element.getFisicas().getIdPersona()));
												fmatFtRepetitivos.setProspectoOperaciones(new ProspectoOperaciones(element.getProspectoOperaciones().getIdProsOper()));
												fmatFtRepetitivos.setCatUsuarios(new CatUsuarios(idUsuario));
												
												fmatFtRepetitivos.setAmortizaAlMenosDoceMesesResult(amortizaAlMenosDoceMeses);
												fmatFtRepetitivos.setLiquidadoResult(liquidado);
												fmatFtRepetitivos.setLiquidarAntesTresMesesResult(liquidarAntesTresMeses);
												
												fmatFtRepetitivos.setConteoAmortizaDoceMeses(conteoAmortizaDoceMeses);
												fmatFtRepetitivos.setConteoLiquidado(conteoLiquidado);
												fmatFtRepetitivos.setConteoSolicitudes(conteaSolicitudes);
												fmatFtRepetitivos.setConteoTresMeses(conteoTresMeses);
												
												fmatFtRepetitivos.setFecha(new Date());
												guardar(fmatFtRepetitivos);
												
											}
										}
									}
								}
							}
						}
					}
				}
			}	
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarClienteRepetitivoFisicas");
		}
	}
	
	
	private ObservacionOperaciones observacion(String observacion, Long idUsuario) throws FinanMadridException{
		log.debug("Construyendo una observación...");
		try {
			ObservacionOperaciones observacionOperaciones = new ObservacionOperaciones();
			CatUsuarios catUsuarios = (CatUsuarios) findUniqueByProperties(CatUsuarios.class, "idUsuario = ? ", idUsuario);
			observacionOperaciones.setUsuario(catUsuarios.getUsuario());
			StringBuffer stringBuffer = new StringBuffer();
		
			if (StringUtils.isNotEmpty(observacion)){
				stringBuffer.append(" / COMENTARIOS: " + observacion);
			}
			observacionOperaciones.setObservacion(stringBuffer.toString());
			observacionOperaciones.setReferenciasPersonales("");
			observacionOperaciones.setReferenciasLaborales("");
			observacionOperaciones.setReferenciasAval("");
			observacionOperaciones.setResultadoEstudioSocio("");
			observacionOperaciones.setResultadoBuroMoral("");
			observacionOperaciones.setResultadoTelefonicoMoral("");
			
			return observacionOperaciones;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al construir la observacion");
		}
	}
	
	public void guardarEstatusPorCambioDeDatos(Long idProsOper) throws FinanMadridException {
		log.debug("guardarEstatusPorCambioDeDatos...");
		try {
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
			  if(prospectoOperaciones != null) {
				  prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.RECONCIDERAR.getClave()));
				  guardar(prospectoOperaciones);
			  }
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarEstatusPorCambioDeDatos");
		}
	}
	
	public Boolean validarCondicionadaTipoReconsideracion(final Long idProsOper, final String usuario) throws FinanMadridException {
		log.debug("validarCondicionadaTipoReconsideracion...");
		try {
			Boolean enviar = false;

			CatParametros catParametrosCondicionada = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CONDICIONADA_CON_COMENTARIO);
			if("ACTIVO".equals(catParametrosCondicionada.getValor())) {
				if(idProsOper != null) {
						VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
						if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
							ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
							if(EstatusOperacion.CONDICIONADA.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
									EstatusOperacion.RECONCIDERAR.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())) {
								FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
								if(fmatFtScoringTripartito != null) {
									List<Prospecto> prospectoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.catPersonas.tipoPersona = 1 and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 16 and id.prospectoOperaciones.idProsOper = ? and id.idPersona = ? order by id.idAccesorio desc ",idProsOper,vwClientesProspecto.getIdPersona());
									if(!prospectoLista.isEmpty()) {
										for (Prospecto element : prospectoLista) {
											if(element != null) {
												if(element.getId() != null) {
													if(element.getId().getIdAccesorio() != null) {
														ObservacionOperaciones observacionOperaciones = (ObservacionOperaciones) findUniqueByProperties(ObservacionOperaciones.class, "idObservacionOperacion = ? ", element.getId().getIdAccesorio());
														if(observacionOperaciones == null) {
															continue;
														}
														if(observacionOperaciones != null) {
															if(observacionOperaciones.getUsuario() != null) {
																if(!usuario.equals(observacionOperaciones.getUsuario())) {
																	enviar = true;
																}else {
																	break;
																}
															}
														}
													}
												}
											}
										}
									}											
								}
							}
						}	
				}
			}
			return enviar;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error validarCondicionadaTipoReconsideracion");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setObservacionesManejador(ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}
	
	
}
