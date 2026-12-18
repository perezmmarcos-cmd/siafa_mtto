package finanmadrid.dominio.catalogos;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.RelAccFinanProv;
import finanmadrid.persistencia.pojo.RelProveedorDomicilios;
import finanmadrid.persistencia.pojo.RelProveedorTelefonos;
import finanmadrid.persistencia.pojo.SqlCatalogoProveedores;
import finanmadrid.persistencia.pojo.SqlCatalogoProveedoresDatos;
import finanmadrid.persistencia.pojo.Telefonos;

public interface CatalogoProveedoresService {
	/**
	 * 
	 * @param estatus
	 * @param nombre
	 * @param rfc
	 * @param mail
	 * @param contacto
	 * @param numCuenta
	 * @param index
	 * @param numPag
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCatalogoProveedores>consultaCatalogoProveedores(String estatus, String nombre, String rfc, String mail, String contacto, String numCuenta, Long index, boolean numPag)throws FinanMadridException;
	/**
	 * 
	 * @param Estatus
	 * @param nombre
	 * @param rfc
	 * @param contacto
	 * @param mail
	 * @param numCuenta
	 * @return
	 * @throws FinanMadridException
	 */
	public Integer contarCatalogoProveedores(String Estatus, String nombre, String rfc, String contacto, String mail, String numCuenta)throws FinanMadridException;
	/**
	 * 
	 * @param idProveedor
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCatalogoProveedoresDatos>consultaCatalogoProveedoresDatos(String idProveedor)throws FinanMadridException;

	/**
	 *
	 * @param catProveedores
	 * @param domicilios
	 * @param telefonos
	 * @param relAccFinanProv
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean actualizarCatalogoProveedores(CatProveedores catProveedores, Domicilios domicilios, Telefonos telefonos, RelAccFinanProv relAccFinanProv) throws FinanMadridException,ValidationException;
	/**
	 * 
	 * @param catProveedores
	 * @param domicilios
	 * @param relProveedorDomicilios
	 * @param catAccesoriosFinanciados
	 * @param telefonos
	 * @param relProveedorTelefonos
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean guardarCatalogoProveedores(CatProveedores catProveedores, Domicilios domicilios,RelProveedorDomicilios relProveedorDomicilios, RelAccFinanProv relAccFinanProv, Telefonos telefonos,RelProveedorTelefonos relProveedorTelefonos) throws FinanMadridException;

	//public boolean guardarCuentasBancariasProveedores(FmatfTCuentasBancarias fmatfTCuentasBancarias) throws FinanMadridException;
	/**
	 * 	
	 * @param catProveedores
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean eliminarProveedor(CatProveedores catProveedores)throws FinanMadridException;
	/**
	 * 
	 * @param relAccFinanProv
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean eliminarRelacionProveedorAccesorio(RelAccFinanProv relAccFinanProv)throws FinanMadridException;
	

	/**
	 * 
	 * @param codigoPostal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> obtenerCiudad(String codigoPostal)throws FinanMadridException;
	
	/**
	 * 
	 * @param codigoPostal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> obtenerColonia(String codigoPostal)throws FinanMadridException;
	
	/**
	 * 
	 * @param codigoPostal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> obtenerEstado(String codigoPostal)throws FinanMadridException;
	
}
