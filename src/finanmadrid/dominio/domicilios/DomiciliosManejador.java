package finanmadrid.dominio.domicilios;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoDomicilio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.solicitud.ProspectoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.comun.domicilios.ColoniaCiudadEstadoCF;
import finanmadrid.persistencia.filters.comun.domicilios.ColoniaCiudadEstadoCF.ObjetoARegresar;
import finanmadrid.persistencia.filters.comun.domicilios.ConsultaDomiciliosSqlFilter;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class DomiciliosManejador extends SiafaManejador implements DomiciliosService {
	private static Log log = LogFactory.getLog(DomiciliosManejador.class);
	
	private ProspectoService prospectoManejador;
	private FilterService filterService;
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.DomiciliosService#consultarDomicilios(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, java.lang.Long)
	 */
	@Override
	public List<Domicilios> consultarDomicilios(final ProspectoOperaciones prospectoOperaciones, final Long idPersona, final TipoPersona tipoPersona,Long rol) throws FinanMadridException {
		log.debug("Consultando domicilios...");
		try {
			
			Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperaciones, idPersona, tipoPersona.getId(), null, TipoAccesorio.DOMICILIO.getIdLong(),rol, null);
			List<Prospecto> prospectosList = (List<Prospecto>) prospectoManejador.findByEntity(prospecto);
			
			List<Domicilios> domiciliosList = new ArrayList<Domicilios>();
			for (Prospecto prospectoItem: prospectosList) {			
				Domicilios domicilio = (Domicilios)findById(prospectoItem.getId().getIdAccesorio(),Domicilios.class);
				Cp cp = new Cp();
				cp.setCp(domicilio.getCp());
				cp.setIdCp(Long.valueOf(domicilio.getColonia()));
				List<Cp> colonia = (List<Cp>) prospectoManejador.findByExample(cp);
				domicilio.setColonia(colonia.get(0).getAsenta());
				domiciliosList.add(domicilio);
			}
			return domiciliosList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar domicilio");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.DomiciliosService#consultarDomicilioActualTitular(java.lang.Long)
	 */
	@Override
	public Domicilios consultarDomicilioActualTitular(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando domicilio de titular...");
		try {
			Prospecto prospectoDom = (Prospecto)findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo like ?", idProsOper, Rol.TITULAR.getIdLong(), TipoAccesorio.DOMICILIO.getIdLong(),SiafaConstantes.ACTIVO);
			Domicilios domicilio = (Domicilios) findById(prospectoDom.getId().getIdAccesorio(), Domicilios.class);
			return domicilio;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar domicilio de titular");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.domicilios.DomiciliosService#consultarDomicilioFiscal(java.lang.Long)
	 */
	@Override
	public Domicilios consultarDomicilioFiscal(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando domicilio de titular...");
		try {
			@SuppressWarnings("unused")
			Domicilios domicilio = null;
			Prospecto prospectoDom = (Prospecto)findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo like ?", idProsOper, Rol.TITULAR.getIdLong(), TipoAccesorio.DOMICILIO_FACTUARACION.getIdLong(),SiafaConstantes.ACTIVO);
			if(prospectoDom != null){
				return domicilio = (Domicilios) findById(prospectoDom.getId().getIdAccesorio(), Domicilios.class);
			}else{
				return null;
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar domicilio de titular");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.DomiciliosService#consultarDomiciliosColonia(java.lang.Long, java.lang.Long, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona)
	 */
	@Override
	public List<SqlConsultaDomicilios> consultarDomiciliosColonia(final Long idProsOper, final Long idRol, final Long idPersona, final TipoPersona tipoPersona) throws FinanMadridException {
		log.debug("Consultando domicilio...");
		try{
			ConsultaDomiciliosSqlFilter sqlFilter = new ConsultaDomiciliosSqlFilter(idProsOper, idRol, idPersona, tipoPersona.getId());
			List <SqlConsultaDomicilios>  domiciliosList = (List <SqlConsultaDomicilios>) filterService.findBySqlFilter(sqlFilter);
			return domiciliosList;
		}
		catch(Exception e){
			throw new FinanMadridException(e,"error.general","Error al consultar domicilios");
		}		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.DomiciliosService#consultarDomiciliosColonia(java.lang.Long, java.lang.Long, java.lang.String, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona)
	 */
	@Override
	public SqlConsultaDomicilios consultarDomiciliosColonia(Long idProsOper, Long idRol, String tipoDomicilio, final Long idPersona, TipoPersona tipoPersona) throws FinanMadridException {
		log.debug("Consultando domicilio...");
		try{
			ConsultaDomiciliosSqlFilter sqlFilter = new ConsultaDomiciliosSqlFilter(idProsOper, idRol, tipoDomicilio, idPersona, tipoPersona.getId());
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlConsultaDomicilios domicilio = (SqlConsultaDomicilios) filterService.getUniqueResultBySqlFilter(sqlFilter);
			return domicilio;
		} catch(Exception e){
			throw new FinanMadridException(e,"error.general","Error al consultar domicilios");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.solicitud.DomiciliosSolicitudService#consultarDomicilioVO(java.lang.Long, finanmadrid.constantes.AperturaConstantes.Rol, java.lang.String)
	 */
	@Override
	public SqlDomicilios consultarDomicilioVO(final Long idProsOper, final Long idPersona, final Rol rol,final TipoDomicilio tipoDomicilio) throws FinanMadridException {
		log.debug("Consultando domicilio...");
		try {
			SqlDomicilios domicilioBean = new SqlDomicilios();
			if (idProsOper != null) {
				Prospecto prospectoDom = (Prospecto)findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.idPersona = ? and id.catRoles.idRol = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ?", idProsOper, idPersona, rol.getIdLong(), TipoAccesorio.DOMICILIO.getIdLong(),tipoDomicilio.getId());
				if (prospectoDom != null){
					Domicilios domicilio = (Domicilios) findById(prospectoDom.getId().getIdAccesorio(), Domicilios.class);
					
					domicilioBean.setIdDomicilio(domicilio.getIdDomicilio());
					domicilioBean.setCveTipoCalle(domicilio.getCatTiposCalle().getCveTipoCalle());
					
					if(domicilio.getCatCiudades() != null) {
						domicilioBean.setCveCiudad(domicilio.getCatCiudades().getCveCiudad());
					}
					if(domicilio.getCatEstados() != null) {
						domicilioBean.setCveEstado(domicilio.getCatEstados().getCveEstado());
					}
					
					domicilioBean.setTipoDomicilio(domicilio.getFmatfTCatTiposDomicilios().getIdTiposDomicilios());
					if (domicilio.getAniosResidencia() != null) {
						domicilioBean.setAniosResidencia(domicilio.getAniosResidencia());
					}

					if (domicilio.getMesesResidencia() != null) {
						domicilioBean.setMesesResidencia(domicilio.getMesesResidencia());
					}

					
					domicilioBean.setCalle(domicilio.getCalle());
					domicilioBean.setNumeroExt(domicilio.getNumeroExt());
					domicilioBean.setNumeroInt(domicilio.getNumeroInt());
					if (Str.tieneValor(domicilio.getColonia()) && Parser.mkLong(domicilio.getColonia()) != null) {
						Cp cp = (Cp) findById(Parser.mkLong(domicilio.getColonia()), Cp.class);
						domicilioBean.setCveColonia(cp.getIdCp());
						domicilioBean.setCp(cp.getCp());
					} else {	
						domicilioBean.setCp(domicilio.getCp());
					}
				}
			}
			return domicilioBean;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al consultar domicilio");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.DomiciliosService#guardarDomicilio(finanmadrid.VO.datosGenerales.DomicilioVO)
	 */
	@Override
	public Domicilios guardarDomicilio(final SqlDomicilios domicilioVO) throws FinanMadridException {
		log.debug("Guardando domicilio...");
		try {
			Domicilios domicilio = null;
			
			//Validación de Datos Requeridos
			if (Str.tieneValor(domicilioVO.getCalle()) && Str.tieneValor(domicilioVO.getCp()) && domicilioVO.getCveColonia() != null) {
				domicilio = new Domicilios();
				
				if (domicilioVO.getIdDomicilio() != null) {
					domicilio = (Domicilios) findById(domicilioVO.getIdDomicilio(), Domicilios.class);
				}  else  {
					Long id = getMaxID(Domicilios.class, "idDomicilio");
					domicilio.setIdDomicilio(id);					
				}
				
				domicilio.setAniosResidencia(domicilioVO.getAniosResidencia());
				domicilio.setMesesResidencia(domicilioVO.getMesesResidencia());
				domicilio.setCalle(domicilioVO.getCalle());
				domicilio.setNumeroExt(domicilioVO.getNumeroExt());
				domicilio.setNumeroInt(domicilioVO.getNumeroInt());
				domicilio.setCp(domicilioVO.getCp());

				domicilio.setCatCiudades(new CatCiudades(domicilioVO.getCveCiudad()));
				domicilio.setCatEstados(new CatEstados(domicilioVO.getCveEstado()));
				domicilio.setCatTiposCalle(new CatTiposCalle(domicilioVO.getCveTipoCalle()));
				domicilio.setColonia(domicilioVO.getCveColonia().toString());
				
				if (domicilioVO.getTipoDomicilio() != null) {
					domicilio.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(domicilioVO.getTipoDomicilio()));
				}
				domicilio.setNumeraDomicilioCnbv(domicilioVO.getNumerarDomicilioXomni());
				domicilio.setUltimaModificacionDomicilio(domicilioVO.getUltimaModificacionDomicilio());
				guardar(domicilio);
			}
			return domicilio;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al guardar domicilio");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.domicilios.DomiciliosService#eliminarDomicilio(java.lang.Long)
	 */
	@Override
	public void eliminarDomicilio(final Long idDomicilio) throws FinanMadridException {
		log.debug("Eliminando domicilio...");
		try {
			Domicilios domicilios = (Domicilios)findById(idDomicilio, Domicilios.class);
			eliminar(domicilios);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al eliminar domicilio");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.domicilios.DomiciliosService#consultarCatalogoCiudades(java.lang.String)
	 */
	@Override
	public List<ClaveDescripcion> consultarCatalogoCiudades(final String cp)  throws FinanMadridException {
		log.debug("consultando catalogo de ciudades...");
		try {
			CriteriaFilter criteriaFilter = new ColoniaCiudadEstadoCF(cp, ObjetoARegresar.CIUDAD);
			criteriaFilter.setSort("descripcion", SortDirection.ASCENDENTE);
			return (List<ClaveDescripcion>) filterService.findByCriteriaFilter(criteriaFilter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar catalogo de ciudades");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.domicilios.DomiciliosService#consultarCatalogoEstados(java.lang.String)
	 */
	@Override
	public List<ClaveDescripcion> consultarCatalogoEstados(final String cp)  throws FinanMadridException {
		log.debug("consultando catalogo de estados...");
		try {
			CriteriaFilter criteriaFilter = new ColoniaCiudadEstadoCF(cp, ObjetoARegresar.ESTADO);
			criteriaFilter.setSort("descripcion", SortDirection.ASCENDENTE);
			return (List<ClaveDescripcion>) filterService.findByCriteriaFilter(criteriaFilter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar catalogo de estados");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.domicilios.DomiciliosService#consultarCatalogoColonias(java.lang.String)
	 */
	@Override
	public List<ClaveDescripcion> consultarCatalogoColonias(final String cp) throws FinanMadridException {
		log.debug("consultando catalogo de colonias...");
		try {
			CriteriaFilter criteriaFilter = new ColoniaCiudadEstadoCF(cp, ObjetoARegresar.COLONIA);
			criteriaFilter.setSort("descripcion", SortDirection.ASCENDENTE);
			return (List<ClaveDescripcion>) filterService.findByCriteriaFilter(criteriaFilter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar catalogo de colonias");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.domicilios.DomiciliosService#isCodigoPostal(java.lang.String)
	 */
	@Override
	public boolean isCodigoPostal(String cp) throws FinanMadridException {
		log.debug("Verificando si codigo postal existe...");
		try {
			List<Cp> listCp = (List<Cp>) findByProperty("cp", cp, Cp.class);
			return !listCp.isEmpty();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al verificar si codigo postal existe");
		}

	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setProspectoManejador(ProspectoService prospectoManejador) {
		this.prospectoManejador = prospectoManejador;
	}
	
}