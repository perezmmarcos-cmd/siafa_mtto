package finanmadrid.dominio.solicitud.solicitante.fisico;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.solicitante.pf.ParentescoPFSqlFilter;
import finanmadrid.persistencia.filters.solicitante.pf.ParentescoPFSqlFilter.Proyeccion;
import finanmadrid.persistencia.filters.solicitante.pf.ReferenciasPFSqlFilter;
import finanmadrid.persistencia.pojo.CatParentescos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.RefPersonales;
import finanmadrid.persistencia.pojo.SqlRefPersonales;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author flagunas
 *
 */
@SuppressWarnings("unchecked")
public class RefPersonalesManejador extends SiafaManejador implements RefPersonalesService {
	private static Log log = LogFactory.getLog(RefPersonalesManejador.class);
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.RefPersonalesService#consultaRefPersonales(java.lang.Long)
	 */
	@Override
	public List<SqlRefPersonales> consultaRefPersonales(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultanto referencias personales");
		try {
			ReferenciasPFSqlFilter sqlFilter = new ReferenciasPFSqlFilter(idProsOper);
			return (List<SqlRefPersonales>) filterService.findBySqlFilter(sqlFilter);	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al cargar información de las referencias personales en la solicitud "+idProsOper);
		}
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.solicitante.fisico.RefPersonalesService#consultarParentesco(java.lang.Long, java.lang.Long)
	 */
	@Override
	public Long consultarParentesco(final Long idProsOper, final Long idPersona) throws FinanMadridException {
		log.debug("Consultanto parentesco con titular");
		try {
			ParentescoPFSqlFilter sqlFilter = new ParentescoPFSqlFilter(idProsOper, Rol.AVAL, idPersona,Proyeccion.PARENTESCO);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			BigDecimal cveParentescoBig = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlFilter);
			Long cveParentesco = null;
			if (cveParentescoBig != null){
				cveParentesco = cveParentescoBig.longValue(); 
			}
			return cveParentesco;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," al consultar parentesco con el titular.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.solicitante.fisico.RefPersonalesService#consultarParentesco(java.lang.Long, java.lang.Long)
	 */
	@Override
	public RefPersonales consultarRefPersonal(final Long idProsOper, final Long idPersona) throws FinanMadridException {
		log.debug("Consultanto parentesco con titular");
		try {
//			Directo a la base de datos
//			ParentescoPFSqlFilter sqlFilter = new ParentescoPFSqlFilter(idProsOper, Rol.AVAL, idPersona,Proyeccion.REF_PERSONAL);
//			sqlFilter.setUniqueOperation(UniqueOperation.single());
//			RefPersonales refPersonales = (RefPersonales) filterService.getUniqueResultBySqlFilter(sqlFilter);
			RefPersonales refPersonales = null;
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.idPersona = ? and id.catAccesorios.tipoAccesorio = ? and id.catRoles.idRol = ? and statusActivo = ?", idProsOper, idPersona,TipoAccesorio.REFERENCIA_PERSONAL.getIdLong(),Rol.AVAL.getIdLong(), SiafaConstantes.ACTIVO);
			if (prospecto != null) {
				refPersonales = (RefPersonales) findById(prospecto.getId().getIdAccesorio(), RefPersonales.class);
			}

			return refPersonales;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," al consultar referncia personal con el titular.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.solicitante.fisico.RefPersonalesService#guardarParentesco(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public RefPersonales guardarParentesco(final Long idProsOper, final Long idPersona, final Long cveParentesco) throws FinanMadridException {
		log.debug("Guardando parentesco con el titular");
		try {
			RefPersonales refPersonales = consultarRefPersonal(idProsOper, idPersona);

			if (refPersonales == null) {
				refPersonales = new RefPersonales();
				refPersonales.setIdRefPersonales(getMaxID(RefPersonales.class, "idRefPersonales"));
			}
			Fisicas fisicas = (Fisicas)findById(idPersona, Fisicas.class);
			refPersonales.setCatParentescos(new CatParentescos(cveParentesco));
			refPersonales.setNombre(fisicas.getNombre());
			refPersonales.setPaterno(fisicas.getPaterno());
			refPersonales.setMaterno(fisicas.getMaterno());
			guardar(refPersonales);
			return refPersonales;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," guardar parentesco con el titular.");
		}	
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	
}