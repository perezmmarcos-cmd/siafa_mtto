
package finanmadrid.dominio.procesos.factura;
import java.util.List;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.procesos.factura.DetFactura;
import finanmadrid.persistencia.DAO.DetalleFacturaDAO;
import finanmadrid.persistencia.pojo.EstatusPeriodoFactura;
import finanmadrid.persistencia.pojo.Factura;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.PropietarioPeriodoFactura;
import finanmadrid.persistencia.pojo.SqlConteoFacturas;
import finanmadrid.persistencia.pojo.SqlFactura;
import finanmadrid.persistencia.pojo.SqlReporteFacturas;
public interface FacturaService extends SiafaService  {

	
	/**
	 * Ejecuta el proceso de facturación de Finanmadrid
	 * 
	 * @param idFactura
	 * @param cat
	 * @throws FinanMadridException
	 */
	public void generarFacturacion(Long idFactura, Double cat)	throws FinanMadridException;
	
	/**
	 * Ejecuta el proceso de emisión de facturas de Finanmadrid
	 * 
	 * @param idFactura
	 * @throws FinanMadridException
	 */
	public void guardarEmision(Long idFactura, String entidad, String country, String requestor, String data2, String userName)	throws FinanMadridException;	
	
	public DetalleFacturaDAO getDetFacturaDao() ;

	/**
	 * 
	 * @param detFacturaDao
	 */
	public void setDetFacturaDao(DetalleFacturaDAO detFacturaDao) ;

	
	/**
	 * 
	 * @param fac
	 * @return
	 */
	public 	List<?>  findByContract( Factura fac);
	
	/**
	 * 
	 * @param fac
	 * @return
	 */
	public List<?> findCorreo(Factura fac);

	/**
	 * 
	 * @param fac
	 * @return
	 */
	public Long getCountCorreo(Factura fac);

	/**
	 * }
	 * @param dte
	 * @throws Exception 
	 */
	public String guardarFactura(DetFactura dte) throws Exception ;
	
	/**
	 * 
	 * @param e
	 * @return
	 */
	public  String getCharacterDataFromElement(Element e);
		
	/**
	 * 
	 * @param clas
	 * @return
	 */
	public List<?>findAll(Class<?> clas);
	/**
	 * 
	 * @param dte
	 * @return
	 * @throws Exception
	 */
	public byte [] mostrarFactura(DetFactura dte) throws Exception;
	
	/**
	 * 
	 * @param tipoFacturacion
	 * @param idPeriodo
	 * @param idUsuario
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void ejecutarSpInformeFacturacion( final Long idPeriodo, final Long tipoFacturacion, final Long idUsuario)  throws ValidationException, FinanMadridException;
	
	/**
	 * 
	 */
	public void  getCat()throws FinanMadridException;
	
	/**
	 * 
	 * @param doc
	 * @return
	 */
	public  String  getResult(Document doc);
	/**
	 * 
	 * @param doc
	 * @return
	 */
	public  String getPdf(Document doc);
	
	public  String getXML(Document doc);
	
	public  String getError(Document doc);
	
	public Long getCountFacturas(Long periodo, Long idPropietario);
	
	/**
	 * Métodos para Previo de Facturación
	 */
	public void borrarPrevioDetalle(Long periodo, Long idPropietario);
	
	public void borrarPrevioFactura(Long periodo, Long idPropietario);
	
	public List<EstatusPeriodoFactura> estatusProceso(Long periodo) throws FinanMadridException;
	
	public List<EstatusPeriodoFactura> estatusPropProceso(Long periodo) throws FinanMadridException;
	
	public List<PropietarioPeriodoFactura> propietariosProceso(Long periodo) throws FinanMadridException;
	
	public void actualizarProcesoFacturacion(Long periodo, Long idPropietario, Long estatus);
	
	public void regresarProcesoFacturacion(Long periodo, Long idPropietario, Long estatus);
	
	/**
	 * Métodos para proceso de facturación
	 * @author MCHAVEZ
	 * 
	 */
	public void getCat(Long periodo, Long propietario) throws FinanMadridException;
	
	public void borrarDetalleFactura(Long periodo, Long propietario);
	
	public void borrarFactura(Long periodo, Long propietario);

	void agregarEstatusProceso(Long periodo, List<FmatfTCatPropietario> propietarios) throws FinanMadridException;
	
	void agregarEstatusProcesoCovid(Long periodo, List<FmatfTCatPropietario> propietarios) throws FinanMadridException;
	
	/**
	 * @author MCHAVEZ
	 * @since 15/08/2017
	 */
	public List<SqlFactura> facturasEmitir (Long idPropietario, Long idPeriodo) throws FinanMadridException;
	
	public List<SqlConteoFacturas> facturasTotal(Long idPeriodo) throws FinanMadridException;
	
	public List<SqlConteoFacturas> facturasEmitidas(Long idPeriodo) throws FinanMadridException; 
	
	public List<SqlConteoFacturas> facturasNoEmitidas(Long idPeriodo) throws FinanMadridException;
	
	public List<SqlReporteFacturas> lstFacturas(Long idPeriodo) throws FinanMadridException;
	
	/**
	 * @author MCHAVEZ
	 * @since 29/04/2020
	 * @param id_periodo
	 * @throws FinanMadridException
	 */
	public void excluirFacturasCovid(Long id_periodo) throws FinanMadridException;
	
}
