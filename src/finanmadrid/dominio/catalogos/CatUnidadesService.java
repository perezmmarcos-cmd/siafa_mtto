package finanmadrid.dominio.catalogos;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.catalogos.CatUnidadesForm;
import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.MarcaDetalle;

/**
 * 
 * @author amarroqu
 * 
 */
public interface CatUnidadesService {

	/**
	 * Elimina fisicamente una unidad del catologo de unidades
	 * 
	 * @param anio
	 * @param cveMarca
	 * @param cveRamo
	 * @param cveModelo
	 * @throws FinanMadridException
	 */
	String eliminarUnidad(Long anio, Long cveMarca, Long cveRamo, Long cveModelo,
			Long tipoBroker) throws FinanMadridException;
	/**
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	public List consultar(CatUnidadesForm forma) throws FinanMadridException;

	/**
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	public void guardarDatos(CatUnidadesForm forma) throws FinanMadridException;

	/**
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	public void cargar(CatUnidadesForm forma) throws FinanMadridException;

	public List<ClaveDescripcion> consultarCatalogoRamosBroker(int broker) throws FinanMadridException ;
	public List<ClaveDescripcion> consultarCatalogoMarcaXRamo(Integer broker) throws FinanMadridException ;
	public boolean ValidaIdDescripcion(String idDescripcion, Integer broker) throws FinanMadridException ;
	
	public boolean ValidaDescripcionBroker(String  idDescripcion,String descripcion, Integer broker,Long anio) throws FinanMadridException;
	public void AltaModelo(Long broker,String descripcion,Long cveMarca,Long anio,Long cveRamo,String idDescripcion,Long idTipo) throws FinanMadridException ;
	public void GuardaModelo(Long broker,String descripcion,Long cveMarca,Long anio,Long cveRamo,String idDescripcion,Long idTipo, String cadena) throws FinanMadridException; 
	public String AltaMarca(Long idMarcaBroker, String descripcion, Long cveMarca, boolean bloqueado,long idTipoBroker) throws FinanMadridException ;
	public void actualizarUDI(CatParametros udi) throws FinanMadridException; 
	public CatMarcas buscarMarca(CatMarcas marca) throws FinanMadridException ;
	public String eliminarMarca( final Long cveMarca,  final Long tipoBroker,final Long idMarcaBroker) throws FinanMadridException ;
	public List<MarcaDetalle> consultarMarcas(Integer broker, Integer idMarca, String descripcion)  throws FinanMadridException ;		
		
}
