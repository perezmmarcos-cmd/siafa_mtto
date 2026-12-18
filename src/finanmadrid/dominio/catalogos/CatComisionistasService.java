package finanmadrid.dominio.catalogos;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.SqlTelefonos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface CatComisionistasService {

	/**
	 * 
	 * @param nombre
	 * @param paterno
	 * @param materno
	 * @param rfc
	 * @param numCuenta
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatComisionistas> consultarComisionista(String nombre, String paterno, String materno, String rfc, String numCuenta, Long idEstado, Long tipoPersona, Long idTipoComisionista) throws FinanMadridException;
	
	/**
	 * 
	 * @param idBanco
	 * @return
	 * @throws FinanMadridException
	 */
	public String[] consultarBanco(Long idBanco) throws FinanMadridException;
	
	/**
	 * 
	 * @param catComisionistas
	 * @param domiciliosBean
	 * @param telefonoBean
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarDatos(CatComisionistas catComisionistas,SqlDomicilios domiciliosBean,SqlTelefonos telefonoBean) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param comisionista
	 * @throws FinanMadridException
	 */
	public void eliminarComisionista(CatComisionistas comisionista) throws FinanMadridException;
}
