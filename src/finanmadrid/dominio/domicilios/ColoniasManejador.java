package finanmadrid.dominio.domicilios;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.catalogos.Colonias2SqlFilter;
import finanmadrid.persistencia.filters.catalogos.ColoniasSqlFilter;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.catalogos.SqlColonias;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 * @since 20170829
 *
 */
@SuppressWarnings("unchecked")
public class ColoniasManejador extends SiafaManejador implements ColoniasService {
	private static Log log = LogFactory.getLog(ColoniasManejador.class);
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.DomiciliosService#consultarDomicilios(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, java.lang.Long)
	 */
	@Override
	public List<SqlColonias> consultarColonias(final Long idEstado, final Long idCiudad, final String codigoPostal, final String asentamiento, final String tipoAsentamiento, final String municipio, final int index, final int tamanioPagina) throws FinanMadridException {
		log.debug("Consultando colonias...");
		try {
			
			SqlFilter filter = new ColoniasSqlFilter(idEstado, idCiudad, codigoPostal, asentamiento, tipoAsentamiento, municipio);
			filter.setSort("c.cp, ce.descripcion , cc.descripcion , c.municipio, c.asenta ", SortDirection.ASCENDENTE);
			List<SqlColonias> coloniasList = (List<SqlColonias>) filterService.findBySqlFilter(filter, index, tamanioPagina);

			return coloniasList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar colonias");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.domicilios.ColoniasService#consultarColonias(java.lang.Long, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public List<SqlColonias> consultarColonias(final Long idEstado, final Long idCiudad, final String codigoPostal, final String asentamiento, final String tipoAsentamiento, final String municipio) throws FinanMadridException {
		log.debug("Consultando colonias...");
		try {
			
			SqlFilter filter = new ColoniasSqlFilter(idEstado, idCiudad, codigoPostal, asentamiento, tipoAsentamiento, municipio);
			filter.setSort("c.cp, ce.descripcion , cc.descripcion , c.municipio, c.asenta , c.tipo_asenta ", SortDirection.ASCENDENTE);
			List<SqlColonias> coloniasList = (List<SqlColonias>) filterService.findBySqlFilter(filter);

			return coloniasList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar colonias");
		}
	}
	
	
	public int contarColonias(final Long idEstado, final Long idCiudad, final String codigoPostal, final String asentamiento, final String tipoAsentamiento, final String municipio) throws FinanMadridException {
		log.debug("Consultando colonias...");
		try {
			
			int conteo = 0;
			SqlFilter filter = new Colonias2SqlFilter(idEstado, idCiudad, codigoPostal, asentamiento, tipoAsentamiento, municipio);
			filter.setUniqueOperation(UniqueOperation.count());
			BigDecimal c = (BigDecimal) filterService.getUniqueResultBySqlFilter(filter);

			if (c != null) {
				conteo = c.intValue();
			}
			return conteo;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar colonias");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.domicilios.ColoniasService#guardarColonias(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override	
	public void guardarColonia(final Long idCp, final Long idEstado, final Long idCiudad, final String codigoPostal
			, final String asentamiento, final String tipoAsentamiento, final String municipio, final String idAsentaCpcons) throws FinanMadridException,ValidationException {
		log.debug("Guardando colonia...");
		try {
			Cp cp = new Cp();
			if (idCp != null) {
				cp = (Cp) findById(idCp, Cp.class);
			}
			
			cp.setCp(codigoPostal);
			cp.setCatEstados(new CatEstados(idEstado));
			cp.setCatCiudades(new CatCiudades(idCiudad));
			cp.setMunicipio(municipio);
			cp.setTipoAsenta(tipoAsentamiento);
			cp.setAsenta(asentamiento);
			cp.setIdAsentaCpcons(idAsentaCpcons);
			guardar(cp);

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar colonia");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.domicilios.ColoniasService#guardarCiudad(java.lang.Long, java.lang.String)
	 */
	public void guardarCiudad(final Long idCiudad, final String municipioCnbv) throws FinanMadridException,ValidationException {
		log.debug("Guardando clave de municipio cnbv...");
		try {
			CatCiudades catCiudades = (CatCiudades) findUniqueByProperties(CatCiudades.class, "cveCiudad = ? ", idCiudad);
			catCiudades.setMunicipioCnbv(municipioCnbv);
			guardar(catCiudades);

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar colonia");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.domicilios.ColoniasService#eliminarcolonia(java.lang.Long)
	 */
	@Override
	public void eliminarColonia(final Long idCp) throws FinanMadridException,ValidationException {
		log.debug("Eliminando colonia...");
		try {
			
			List<Domicilios> domiciliosList = (List<Domicilios>) findByProperty("colonia", idCp.toString(), Domicilios.class);
			
			if (!domiciliosList.isEmpty()) {
				throw new ValidationException("error.validacion", "No es posible proceder debido a que existen domicilios registrados en esta colonia");
			}
			Cp cp = (Cp) findById(idCp, Cp.class);
			
			eliminar(cp);
		} catch (ValidationException e) {	
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al eliminar colonia");
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
	
}