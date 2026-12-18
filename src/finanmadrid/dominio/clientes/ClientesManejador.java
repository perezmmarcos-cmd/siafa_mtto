package finanmadrid.dominio.clientes;

import java.util.List;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.enums.TipoPersonaFisica;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cliente.ClienteFisicoHF;
import finanmadrid.persistencia.filters.cliente.ProspectoFisicoSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtControlSubprime;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.cliente.SqlFisicas;
import finanmadrid.persistencia.pojo.cliente.SqlProspectosFisicos;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FechaUtil;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ClientesManejador extends SiafaManejador implements ClienteFisicoService {
	private static final Log log = LogFactory.getLog(ClientesManejador.class);

	private FilterService filterService;
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.clientes.ClienteFisicoService#constarProspectoFisico(java.lang.Long, java.lang.Long, finanmadrid.constantes.AperturaConstantes.Rol)
	 */
	@Override
	public SqlProspectosFisicos consultarProspectoFisico(Long idProsOper,final Long idPersona, Rol rol) throws FinanMadridException {
		log.debug("Consultando prospecto fisico...");
		try {
			SqlFilter sqlfilter = new ProspectoFisicoSqlFilter(idProsOper, idPersona, rol);
			sqlfilter.setUniqueOperation(UniqueOperation.single());
			SqlProspectosFisicos prospectoFisico = (SqlProspectosFisicos) filterService.getUniqueResultBySqlFilter(sqlfilter);
			return prospectoFisico;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar prospecto fisico");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.clientes.ClienteFisicoService#consultarCliente(java.lang.Long)
	 */
	@Override
	public ClienteBean consultarCliente(final Long idPersona, final TipoPersona tipoPersona) throws FinanMadridException {
		log.debug("Consultando cliente fisico... ");
		try {
			ClienteBean cliente = new ClienteBean();
			
			if (TipoPersona.FISICA.equals(tipoPersona)){ 
				HqlFilter sqlfilter = new ClienteFisicoHF(idPersona);
				sqlfilter.setUniqueOperation(UniqueOperation.single());
				SqlFisicas sqlFisicas = (SqlFisicas) filterService.getUniqueResultByHqlFilter(sqlfilter);
				PropertyUtils.copyProperties(cliente, sqlFisicas);
				cliente.setFechaNacimientoStr(FechaUtil.formateaFechas(cliente.getFechaNacimiento(), "dd/MM/yyyy"));
				
			} else if (TipoPersona.MORAL.equals(tipoPersona)) {
				Morales moral = (Morales) findById(idPersona, Morales.class);
				PropertyUtils.copyProperties(cliente, moral);
				cliente.setNombre(moral.getRazonSocial());
			}
			
			cliente.setTipoPersona(tipoPersona.getId());
			
			return cliente;	
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar cliente fisico");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.clientes.ClienteFisicoService#consultarCliente(java.lang.String, finanmadrid.constantes.SiafaConstantes.TipoPersona)
	 */
	@Override
	public ClienteBean consultarCliente(final String rfc, final TipoPersona tipoPersona) throws FinanMadridException {
		log.debug("Consultando cliente fisico...");
		try {
			ClienteBean cliente = null;
			
			if (TipoPersona.FISICA.equals(tipoPersona)){ 
				HqlFilter filter = new ClienteFisicoHF(rfc);
				filter.setUniqueOperation(UniqueOperation.single());
				SqlFisicas sqlFisicas = (SqlFisicas) filterService.getUniqueResultByHqlFilter(filter);
				if (sqlFisicas != null) {
					cliente = new ClienteBean();
					PropertyUtils.copyProperties(cliente, sqlFisicas);
					cliente.setFechaNacimientoStr(FechaUtil.formateaFechas(cliente.getFechaNacimiento(), "dd/MM/yyyy"));
					cliente.setTipoPersona(tipoPersona.getId());
				}
				
			} else if (TipoPersona.MORAL.equals(tipoPersona)) {
				Morales moral = (Morales) findUniqueByProperty("rfc", rfc, Morales.class);
				if (moral != null){
					cliente = new ClienteBean();
					PropertyUtils.copyProperties(cliente, moral);
					cliente.setNombre(moral.getRazonSocial());
					cliente.setTipoPersona(tipoPersona.getId());
				}
			}
			
			return cliente;	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar cliente fisico");
		}
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.solicitud.SolicitudesService#guardarClienteFisico(finanmadrid.VO.pFisicas.PersonaFisicaVO)
	 */
	@Override
	public ClienteBean guardarClienteFisico(String rfc, String  fechaNacimiento, String nombre, String paterno, String materno,String isActividadEmpresarial,Long claveBanxico) throws FinanMadridException {
		log.debug("Guardando cliente fisico...");
		try {
			ClienteBean clienteBean = null;
			if (Str.tieneValor(rfc)) {
				
				Fisicas cliente = (Fisicas) findUniqueByProperty("rfc", rfc, Fisicas.class);
				if (cliente == null) {
					cliente = new Fisicas();
					Long idPersona = getMaxID(Fisicas.class, "idPersona");
					cliente.setIdPersona(idPersona);
					if (Str.tieneValor(fechaNacimiento)){
						cliente.setFechaNacimiento(Parser.mkDate(fechaNacimiento, "dd/MM/yyyy"));
					}
					cliente.setMaterno(materno);
					cliente.setNombre(nombre);
					cliente.setPaterno(paterno);
					
					cliente.setPaterno(paterno);
					cliente.setActividad(TipoPersonaFisica.PF.getId());
					cliente.setCatClavesBanxico(null);
					cliente.setRfc(rfc);
					guardar(cliente);
				} 
				clienteBean = new ClienteBean();
				PropertyUtils.copyProperties(clienteBean, cliente);
			}
			return clienteBean;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al guardar el cliente fisico");
		}

	}

	/*
	 * 
	 */
	@Override
	public void actualizarClienteFisicoProspecto(ClienteBean clienteBean) throws FinanMadridException {
		log.debug("actualizarClienteFisicoProspecto...");
		try {
			
			boolean aceptaActualizacion = true;
			
			if (Str.tieneValor(clienteBean.getRfc())) {
				Fisicas cliente = (Fisicas) findUniqueByProperty("rfc", clienteBean.getRfc(), Fisicas.class);
				if (cliente != null) {
					
					@SuppressWarnings("unchecked")
					List<Prospecto> prospectoLista = (List<Prospecto>) findByProperties(Prospecto.class, "statusActivo = 'S' and id.idPersona = ? and id.catRoles.idRol in (1,2) and id.catAccesorios.tipoAccesorio = 4 ",cliente.getIdPersona());
					if(!prospectoLista.isEmpty()) {
						for (Prospecto element : prospectoLista) {
							if(element != null) {
								if(element.getId() != null) {
									if(element.getId().getProspectoOperaciones() != null) {
										if(element.getId().getProspectoOperaciones().getIdProsOper() != null) {
											ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", element.getId().getProspectoOperaciones().getIdProsOper());
											if(prospectoOperaciones != null) {
												if(prospectoOperaciones.getCatStatusOperacion() != null) {
													if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null) {
														
														if(EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||  
																			EstatusOperacion.VENCIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||  
																			EstatusOperacion.LIQUIDADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||  
																			EstatusOperacion.LIQUIDADO_POR_REFINANCIAMIENTO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||  
																			EstatusOperacion.LIQUIDADO_POR_SINIESTRO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||  
																			EstatusOperacion.ANULADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
																			EstatusOperacion.FALLIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
																			EstatusOperacion.FRAUDE_DEL_CLIENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
																			EstatusOperacion.FRAUDE_NO_ATRIBUIBLE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
																			EstatusOperacion.JURIDICO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
																			EstatusOperacion.PAGO_PARCIAL_SINIESTRO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
																			EstatusOperacion.SINIESTRO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
																			EstatusOperacion.TERMINADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
																			EstatusOperacion.VEHICULO_RETIRADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
																			EstatusOperacion.VERIFICADA.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
																			EstatusOperacion.REESTRUCTURADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())  || 
																			EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())
																) {
															aceptaActualizacion = false;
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
					
					
					if(aceptaActualizacion) {
						if(clienteBean.getNombre() != null) {
							cliente.setNombre(clienteBean.getNombre());
						}
						if(clienteBean.getPaterno() != null) {
							cliente.setPaterno(clienteBean.getPaterno());
						}
						if(clienteBean.getMaterno() != null) {
							cliente.setMaterno(clienteBean.getMaterno());
						}
						if(clienteBean.getFechaNacimientoStr() != null) {
							cliente.setFechaNacimiento(Parser.mkDate(clienteBean.getFechaNacimientoStr()));
						}
						guardar(cliente);						
					}
					
				} 
			}
			
			
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error actualizarClienteFisicoProspecto");
		}

	}
	
	@Override
	public void guardarRecepcionSolicitudSubprime(final Long idProsOper) throws FinanMadridException {
		log.debug("guardarRecepcionSolicitudSubprime...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_TRASPASAR_SOLICITUDES_SUBPRIME);
			if("ACTIVO".equals(catParametros.getValor())) {
				FmatFtControlSubprime fmatFtControlSubprime = (FmatFtControlSubprime) findUniqueByProperties(FmatFtControlSubprime.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
				if(fmatFtControlSubprime != null) {
					if(fmatFtControlSubprime.getActivo() == null || "S".equals(fmatFtControlSubprime.getActivo())) {
						fmatFtControlSubprime.setActivo("N");
						guardar(fmatFtControlSubprime);
					}
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al guardar guardarRecepcionSolicitudSubprime");
		}

	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
