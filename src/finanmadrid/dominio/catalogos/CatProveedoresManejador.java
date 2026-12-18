package finanmadrid.dominio.catalogos;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.procesos.comisiones.CatalogoProveedoresDatosSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.CatalogoProveedoresSqlFilter;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.RelAccFinanProv;
import finanmadrid.persistencia.pojo.RelProveedorDomicilios;
import finanmadrid.persistencia.pojo.RelProveedorTelefonos;
import finanmadrid.persistencia.pojo.SqlCatalogoProveedores;
import finanmadrid.persistencia.pojo.SqlCatalogoProveedoresDatos;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.catalogos.RechazadosHacienda;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class CatProveedoresManejador extends SiafaManejador implements CatalogoProveedoresService {
	private static Log log = LogFactory.getLog(CatProveedoresManejador.class);
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatalogoProveedoresService#consultaCatalogoProveedores(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, boolean)
	 */
	@Override
	public List<SqlCatalogoProveedores> consultaCatalogoProveedores(String estatus,String nombre, String rfc, String contacto, String mail, String numCuenta, Long index, boolean numPag) throws FinanMadridException {
		log.debug("Consultando Catalogo Proveedores...");
		try {
			int pagina = 0;
			if (numPag) {
				pagina = 20;
			}
			List<SqlCatalogoProveedores> list = (List<SqlCatalogoProveedores>) filterService.findBySqlFilter(new CatalogoProveedoresSqlFilter(estatus, nombre, rfc, contacto, mail, numCuenta), index.intValue(), pagina);
			return list;
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}

	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatalogoProveedoresService#contarCatalogoProveedores(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public Integer contarCatalogoProveedores(String estatus,String nombre, String rfc, String contacto, String mail, String numCuenta) throws FinanMadridException {
		log.debug("Contando Catalogo Proveedores...");
		try {
			CatalogoProveedoresSqlFilter catalogoComisionistasSqlFilter = new CatalogoProveedoresSqlFilter(estatus, nombre, rfc, contacto, mail, numCuenta);
			catalogoComisionistasSqlFilter.setUniqueOperation(UniqueOperation.count());
			return ((BigDecimal) filterService.getUniqueResultBySqlFilter(catalogoComisionistasSqlFilter)).intValue();
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatalogoProveedoresService#consultaCatalogoProveedoresDatos(java.lang.String)
	 */
	@Override
	public List<SqlCatalogoProveedoresDatos> consultaCatalogoProveedoresDatos(String idProveedor) throws FinanMadridException {
		log.debug("Consultando Datos Catalogo Proveedores...");
		try {
			List<SqlCatalogoProveedoresDatos> list = (List<SqlCatalogoProveedoresDatos>) filterService.findBySqlFilter(new CatalogoProveedoresDatosSqlFilter(idProveedor));
			return list;
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}
	}
	
	@Override
	public boolean actualizarCatalogoProveedores(CatProveedores catProveedores, Domicilios domicilios, Telefonos telefonos, RelAccFinanProv relAccFinanProv) throws FinanMadridException,ValidationException {
		log.debug("Actualizando Proveedor...");
		try {
			
			
			RechazadosHacienda noAutorizado = (RechazadosHacienda) findUniqueByProperties(RechazadosHacienda.class, "rfc = ? and catStatusUsuario.cveStatusUsuario = ? ", catProveedores.getProvRfc().trim(),1l);
 			if (noAutorizado != null) {
 				throw new ValidationException("error.validacion","El proveedor con RFC "+catProveedores.getProvRfc()+" se encuentra en la lista de NO AUTORIZADOS por la Secretaría de Hacienda.");
 			}
			
			guardar(relAccFinanProv);
			guardar(catProveedores);
			guardar(domicilios);
			guardar(telefonos);
			return true;
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatalogoProveedoresService#guardarCuentasBancariasProveedores(finanmadrid.persistencia.pojo.FmatfTCuentasBancarias)
	 */
//	@Override
//	public boolean guardarCuentasBancariasProveedores(FmatfTCuentasBancarias fmatfTCuentasBancarias) throws FinanMadridException {
//		log.debug("Guardando Cuenta Bancaria...");
//		try {
//			guardar(fmatfTCuentasBancarias);
//			return true;
//		} catch (Exception e) {
//			log.error(e);
//			throw new FinanMadridException("");
//		}
//	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatalogoProveedoresService#guardarCatalogoProveedores(finanmadrid.persistencia.pojo.CatProveedores, finanmadrid.persistencia.pojo.Domicilios, finanmadrid.persistencia.pojo.RelProveedorDomicilios, finanmadrid.persistencia.pojo.CatAccesoriosFinanciados, finanmadrid.persistencia.pojo.Telefonos, finanmadrid.persistencia.pojo.RelProveedorTelefonos)
	 */
	@Override
	public boolean guardarCatalogoProveedores(CatProveedores catProveedores, Domicilios domicilios, RelProveedorDomicilios relProveedorDomicilios, RelAccFinanProv relAccFinanProv, Telefonos telefonos, RelProveedorTelefonos relProveedorTelefonos) throws FinanMadridException {
		log.debug("Guardando Proveedor...");
		try {
			guardar(catProveedores);
			guardar(domicilios);
			guardar(relProveedorDomicilios);
			guardar(telefonos);
			guardar(relProveedorTelefonos);
			guardar(relAccFinanProv);
			return true;
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatalogoProveedoresService#eliminarProveedor(finanmadrid.persistencia.pojo.CatProveedores)
	 */
	@Override
	public boolean eliminarProveedor(CatProveedores catProveedores) throws FinanMadridException {
		log.debug("Eliminando Proveedor...");
		try {
			guardar(catProveedores);
			return true;
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatalogoProveedoresService#eliminarRelacionProveedorAccesorio(finanmadrid.persistencia.pojo.RelAccFinanProv)
	 */
	@Override
	public boolean eliminarRelacionProveedorAccesorio(RelAccFinanProv relAccFinanProv) throws FinanMadridException {
		log.debug("Eliminando Relcion Proveedor y Accesorio financiado...");
		try {
			eliminar(relAccFinanProv);
			return true;
					
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatalogoProveedoresService#obtenerCiudad(java.lang.String)
	 */
	public List<ClaveDescripcion> obtenerCiudad(String codigoPostal)throws FinanMadridException {
		log.debug("obtenerCiudad...");
		try {
			List<ClaveDescripcion> lista = new ArrayList<ClaveDescripcion>();
			List<Cp> listCp = (List<Cp>)findByProperties(Cp.class, "cp = ? ", codigoPostal);
			if (listCp == null)
				return lista;
			for (Cp cpBean : listCp) {
				CatCiudades cd = ((CatCiudades)findById(cpBean.getCatCiudades().getCveCiudad(), CatCiudades.class));
				lista.add(new ClaveDescripcion(cd.getCveCiudad(), cd.getDescripcion() ));
				return lista;
			}
			return lista;
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("Error en obtenerCiudad ");
		}

	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatalogoProveedoresService#obtenerColonia(java.lang.String)
	 */
	public List<ClaveDescripcion> obtenerColonia(String codigoPostal)throws FinanMadridException {
		log.debug("obtenerColonia...");
		try {
			List<ClaveDescripcion> lista = new ArrayList<ClaveDescripcion>();
			List<Cp> listCp = (List<Cp>)findByProperties(Cp.class, "cp = ? ", codigoPostal);
			if (listCp == null || listCp.size() == 0)
				return lista;
			for (int i = 0; i < listCp.size(); i++) {
				Cp cpBean = listCp.get(i);
				lista.add(new ClaveDescripcion(cpBean.getIdCp(), cpBean.getAsenta()));
			}
			Parser.ordenarListaAsenta(lista, true);
			return lista;			
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("Error en obtenerColonia ");
		}

	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatalogoProveedoresService#obtenerEstado(java.lang.String)
	 */
	public List<ClaveDescripcion> obtenerEstado(String codigoPostal)throws FinanMadridException {
		log.debug("obtenerEstado...");
		try {
			List<ClaveDescripcion> lista = new ArrayList<ClaveDescripcion>();
			List<Cp> listCp = (List<Cp>)findByProperties(Cp.class, "cp = ? ", codigoPostal);
			if (listCp == null)
				return lista;
			for (Cp cpBean : listCp) {
				CatEstados edo = ((CatEstados)findById(cpBean.getCatEstados().getCveEstado(), CatEstados.class));
				lista.add(new ClaveDescripcion(edo.getCveEstado(), edo.getDescripcion()));
				return lista;
			}
			return lista;			
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("Error en obtenerEstado ");
		}

	}
	
	
	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


}
