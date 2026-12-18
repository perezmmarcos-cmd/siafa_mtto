package finanmadrid.persistencia.servicios;

import java.io.Serializable;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.SiafaDAO;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Property;
import org.hibernate.transform.ResultTransformer;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;

@SuppressWarnings("unchecked")
public class CatalogosServiceImpl implements CatalogosService {
	private static final Log log = LogFactory.getLog(CatalogosServiceImpl.class);
	
	private SiafaDAO siafaDAO;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#findCatalog(java.lang.Class)
	 */
	@Override
	public List<?> findCatalog(final Class<?> catalogo) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			return siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo completo");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#findCatalog(java.lang.Class, org.hibernate.criterion.Order)
	 */
	@Override
	public List<?> findCatalog(Class<?> catalogo, Order order) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			dc.addOrder(order);
			return siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo ordenado");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#findCatalog(java.lang.Class, java.lang.Boolean, java.lang.String, java.lang.Number[])
	 */
	@Override
	public List<?> findCatalog(final Class<?> catalogo, final Boolean incluye, final String nombreCampo, final Number... param) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			if (incluye) {
				dc.add(Expression.in(nombreCampo, param));
			} else {
				dc.add(Expression.not(Expression.in(nombreCampo, param)));
			}
			return siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo con filtros");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#findCatalog(java.lang.Class, org.hibernate.criterion.Order, java.lang.Boolean, java.lang.String, java.lang.Number[])
	 */
	@Override
	public List<?> findCatalog(Class<?> catalogo, Order order, Boolean incluye, String nombreCampo, Number... param) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			if (param != null && param.length > 0) {
				if (incluye) {
					dc.add(Expression.in(nombreCampo, param));
				} else {
					dc.add(Expression.not(Expression.in(nombreCampo, param)));
				}
			}
			dc.addOrder(order);
			return siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo con filtros");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.servicios.CatalogosService#findUniqueFromCatalog(java.lang.Class, java.lang.Number)
	 */
	@Override
	public Object findUniqueFromCatalog(final Class<?> catalogo, final Number id) throws FinanMadridException {
		log.debug("Consultando catalogo "+catalogo.getCanonicalName() + " por id "+ id);
		return siafaDAO.get(catalogo, id);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#getCatalogoComoNombreValor(java.lang.Class, java.lang.String, java.lang.String)
	 */
	@Override
	public List<NombreValor> getCatalogoComoNombreValor(final Class<?> catalogo, final String campoClave, final String campoDescripcion) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			dc.setProjection(Projections.projectionList().add(Property.forName(campoClave).as("valor")).add(Property.forName(campoDescripcion).as("nombre")));
			dc.setResultTransformer(new ResultTransformer() {
				
				@Override
				public Object transformTuple(Object[] arg0, String[] arg1) {
					String valor = "";
					String nombre = "";
					if (arg0 != null && arg0.length > 0 && arg0[0] != null) {
						valor = arg0[0].toString();
					}
					
					if (arg0 != null && arg0.length > 0 && arg0[1] != null) {
						nombre = arg0[1].toString();
					}
					return new NombreValor(nombre, valor);
				}
				
				@Override
				public List transformList(List arg0) {
					return arg0;
				}
			});
			return (List<NombreValor>) siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo con filtros como nombre valor");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#getCatalogoComoNombreValor(java.lang.Class, java.lang.String, java.lang.String, org.hibernate.criterion.Order)
	 */
	@Override
	public List<NombreValor> getCatalogoComoNombreValor(Class<?> catalogo, String campoClave, String campoDescripcion, Order order) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			dc.setProjection(Projections.projectionList().add(Property.forName(campoClave).as("valor")).add(Property.forName(campoDescripcion).as("nombre")));
			dc.setResultTransformer(new ResultTransformer() {
				
				@Override
				public Object transformTuple(Object[] arg0, String[] arg1) {
					String valor = "";
					String nombre = "";
					if (arg0 != null && arg0.length > 0 && arg0[0] != null) {
						valor = arg0[0].toString();
					}
					
					if (arg0 != null && arg0.length > 0 && arg0[1] != null) {
						nombre = arg0[1].toString();
					}
					return new NombreValor(nombre, valor);
				}
				
				@Override
				public List transformList(List arg0) {
					return arg0;
				}
			});
			dc.addOrder(order);
			return (List<NombreValor>) siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo con filtros como nombre valor");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#getCatalogoComoNombreValor(java.lang.Class, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.io.Serializable[])
	 */
	@Override
	public List<NombreValor> getCatalogoComoNombreValor(Class<?> catalogo, String campoClave, String campoDescripcion, Boolean incluye, String nombreCampo, Serializable... param) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			if (param != null && param.length > 0) {
				if (incluye) {
					dc.add(Expression.in(nombreCampo, param));
				} else {
					dc.add(Expression.not(Expression.in(nombreCampo, param)));
				}
			}
			dc.setProjection(Projections.projectionList().add(Property.forName(campoClave).as("valor")).add(Property.forName(campoDescripcion).as("nombre")));
			dc.setResultTransformer(new ResultTransformer() {
				
				@Override
				public Object transformTuple(Object[] arg0, String[] arg1) {
					String valor = "";
					String nombre = "";
					if (arg0 != null && arg0.length > 0 && arg0[0] != null) {
						valor = arg0[0].toString();
					}
					
					if (arg0 != null && arg0.length > 0 && arg0[1] != null) {
						nombre = arg0[1].toString();
					}
					return new NombreValor(nombre, valor);
				}
				
				@Override
				public List transformList(List arg0) {
					return arg0;
				}
			});
			return (List<NombreValor>) siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo con filtros como nombre valor");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#getCatalogoComoNombreValor(java.lang.Class, java.lang.String, java.lang.String, org.hibernate.criterion.Order, java.lang.Boolean, java.lang.String, java.io.Serializable[])
	 */
	@Override
	public List<NombreValor> getCatalogoComoNombreValor(Class<?> catalogo, String campoClave, String campoDescripcion, Order order, Boolean incluye, String nombreCampo, Serializable... param) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			if (param != null && param.length > 0) {
				if (incluye) {
					dc.add(Expression.in(nombreCampo, param));
				} else {
					dc.add(Expression.not(Expression.in(nombreCampo, param)));
				}
			}
			dc.setProjection(Projections.projectionList().add(Property.forName(campoClave).as("valor")).add(Property.forName(campoDescripcion).as("nombre")));
			dc.setResultTransformer( new ResultTransformer() {
				
				@Override
				public Object transformTuple(Object[] arg0, String[] arg1) {
					String valor = "";
					String nombre = "";
					if (arg0 != null && arg0.length > 0 && arg0[0] != null) {
						valor = arg0[0].toString();
					}
					
					if (arg0 != null && arg0.length > 0 && arg0[1] != null) {
						nombre = arg0[1].toString();
					}
					return new NombreValor(nombre, valor);
				}
				
				@Override
				public List transformList(List arg0) {
					return arg0;
				}
			});
			dc.addOrder(order);
			return (List<NombreValor>) siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo con filtros como nombre valor");
		}
	}
	
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#getCatalogoComoClaveDescripcion(java.lang.Class, java.lang.String, java.lang.String)
	 */
	@Override
	public List<ClaveDescripcion> getCatalogoComoClaveDescripcion(Class<?> catalogo, String campoClave, String campoDescripcion) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			dc.setProjection(Projections.projectionList().add(Property.forName(campoClave).as("clave")).add(Property.forName(campoDescripcion).as("descripcion")));
//			dc.setResultTransformer(Transformers.aliasToBean(ClaveDescripcion.class));
			dc.setResultTransformer( new ResultTransformer() {
				
				@Override
				public Object transformTuple(Object[] arg0, String[] arg1) {
					Long clave = 0L;
					String descripcion = "";
					if (arg0 != null && arg0.length > 0 && arg0[0] != null) {
						if (arg0[0] instanceof Long){ 
							clave = (Long) arg0[0];
						} else if (arg0[0] instanceof Integer){
							clave = ((Integer) arg0[0]).longValue();
						} else if (arg0[0] instanceof Short){
							clave = ((Short) arg0[0]).longValue();
						} else if (arg0[0] instanceof Double){
							clave = ((Double) arg0[0]).longValue();
						} else if (arg0[0] instanceof String){
							clave = Parser.mkLong(((String) arg0[0]));
						}
					}
					
					if (arg0 != null && arg0.length > 0 && arg0[1] != null) {
						descripcion = arg0[1].toString();
					}
					return new ClaveDescripcion(clave, descripcion);
				}
				
				@Override
				public List transformList(List arg0) {
					return arg0;
				}
			});
			return (List<ClaveDescripcion>) siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo como clave descripcion");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#getCatalogoComoClaveDescripcion(java.lang.Class, java.lang.String, java.lang.String, org.hibernate.criterion.Order)
	 */
	@Override
	public List<ClaveDescripcion> getCatalogoComoClaveDescripcion(Class<?> catalogo, String campoClave, String campoDescripcion, Order order) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			dc.setProjection(Projections.projectionList().add(Property.forName(campoClave).as("clave")).add(Property.forName(campoDescripcion).as("descripcion")));
//			dc.setResultTransformer(Transformers.aliasToBean(ClaveDescripcion.class));
			dc.setResultTransformer( new ResultTransformer() {
				
				@Override
				public Object transformTuple(Object[] arg0, String[] arg1) {
					Long clave = 0L;
					String descripcion = "";
					if (arg0 != null && arg0.length > 0 && arg0[0] != null) {
						if (arg0[0] instanceof Long){ 
							clave = (Long) arg0[0];
						} else if (arg0[0] instanceof Integer){
							clave = ((Integer) arg0[0]).longValue();
						} else if (arg0[0] instanceof Short){
							clave = ((Short) arg0[0]).longValue();
						} else if (arg0[0] instanceof Double){
							clave = ((Double) arg0[0]).longValue();
						} else if (arg0[0] instanceof String){
							clave = Parser.mkLong(((String) arg0[0]));
						}
					}
					
					if (arg0 != null && arg0.length > 0 && arg0[1] != null) {
						descripcion = arg0[1].toString();
					}
					return new ClaveDescripcion(clave, descripcion);
				}
				
				@Override
				public List transformList(List arg0) {
					return arg0;
				}
			});
			dc.addOrder(order);
			return (List<ClaveDescripcion>) siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo como clave descripcion");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#getCatalogoComoClaveDescripcion(java.lang.Class, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.Number[])
	 */
	@Override
	public List<ClaveDescripcion> getCatalogoComoClaveDescripcion(Class<?> catalogo, String campoClave, String campoDescripcion, Boolean incluye, String nombreCampo, Number... param) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			if (param != null && param.length > 0) {
				if (incluye) {
					dc.add(Expression.in(nombreCampo, param));
				} else {
					dc.add(Expression.not(Expression.in(nombreCampo, param)));
				}
			}
			dc.setProjection(Projections.projectionList().add(Property.forName(campoClave).as("clave")).add(Property.forName(campoDescripcion).as("descripcion")));
//			dc.setResultTransformer(Transformers.aliasToBean(ClaveDescripcion.class));
			dc.setResultTransformer( new ResultTransformer() {
				
				@Override
				public Object transformTuple(Object[] arg0, String[] arg1) {
					Long clave = 0L;
					String descripcion = "";
					if (arg0 != null && arg0.length > 0 && arg0[0] != null) {
						if (arg0[0] instanceof Long){ 
							clave = (Long) arg0[0];
						} else if (arg0[0] instanceof Integer){
							clave = ((Integer) arg0[0]).longValue();
						} else if (arg0[0] instanceof Short){
							clave = ((Short) arg0[0]).longValue();
						} else if (arg0[0] instanceof Double){
							clave = ((Double) arg0[0]).longValue();
						} else if (arg0[0] instanceof String){
							clave = Parser.mkLong(((String) arg0[0]));
						}
					}
					
					if (arg0 != null && arg0.length > 0 && arg0[1] != null) {
						descripcion = arg0[1].toString();
					}
					return new ClaveDescripcion(clave, descripcion);
				}
				
				@Override
				public List transformList(List arg0) {
					return arg0;
				}
			});
			return (List<ClaveDescripcion>) siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo como clave descripcion");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.CatalogosService#getCatalogoComoClaveDescripcion(java.lang.Class, java.lang.String, java.lang.String, org.hibernate.criterion.Order, java.lang.Boolean, java.lang.String, java.lang.Number[])
	 */
	@Override
	public List<ClaveDescripcion> getCatalogoComoClaveDescripcion(Class<?> catalogo, String campoClave, String campoDescripcion, Order order, Boolean incluye, String nombreCampo, Number... param) throws FinanMadridException {
		try {
			log.debug("Consultando catalogo "+catalogo.getCanonicalName());
			DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
			if (param != null && param.length > 0) {
				if (incluye) {
					dc.add(Expression.in(nombreCampo, param));
				} else {
					dc.add(Expression.not(Expression.in(nombreCampo, param)));
				}
			}
			dc.setProjection(Projections.projectionList().add(Property.forName(campoClave).as("clave")).add(Property.forName(campoDescripcion).as("descripcion")));
//			dc.setResultTransformer(Transformers.aliasToBean(ClaveDescripcion.class));
			dc.setResultTransformer( new ResultTransformer() {
				
				@Override
				public Object transformTuple(Object[] arg0, String[] arg1) {
					Long clave = 0L;
					String descripcion = "";
					if (arg0 != null && arg0.length > 0 && arg0[0] != null) {
						if (arg0[0] instanceof Long){ 
							clave = (Long) arg0[0];
						} else if (arg0[0] instanceof Integer){
							clave = ((Integer) arg0[0]).longValue();
						} else if (arg0[0] instanceof Short){
							clave = ((Short) arg0[0]).longValue();
						} else if (arg0[0] instanceof Double){
							clave = ((Double) arg0[0]).longValue();
						} else if (arg0[0] instanceof String){
							clave = Parser.mkLong(((String) arg0[0]));
						}
					}
					
					if (arg0 != null && arg0.length > 0 && arg0[1] != null) {
						descripcion = arg0[1].toString();
					}
					return new ClaveDescripcion(clave, descripcion);
				}
				
				@Override
				public List transformList(List arg0) {
					return arg0;
				}
			});
			dc.addOrder(order);
			return (List<ClaveDescripcion>) siafaDAO.findByCriteria(dc);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al consultar catalogo como clave descripcion");
		}
	}

	public void setSiafaDAO(SiafaDAO siafaDAO) {
		this.siafaDAO = siafaDAO;
	}
}