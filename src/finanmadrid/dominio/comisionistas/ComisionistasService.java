package finanmadrid.dominio.comisionistas;

import java.io.InputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import finanmadrid.beans.comision.ComisionistaBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.FmatfTCtasComisionista;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.RelComisionistaOperaciones;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.SqlTelefonos;

/**
 * 
 * 
 * @author amarroqu
 * @author jvega
 *
 */
public interface ComisionistasService {
	
	
	/**
	 * 
	 * @param idOper
	 * @param idComisionista
	 * @param comision
	 * @throws FinanMadridException
	 */
	public void guardarComisionAsignada(final long  idOper, final long idComisionista, final double comision) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param idComisionista
	 * @param pago
	 * @throws FinanMadridException
	 */
	public void guardarPagoComision(final long  idOper, final long idComisionista, final double pago) throws FinanMadridException;
	
	/**
	 * 
	 * @param nombre
	 * @param paterno
	 * @param materno
	 * @param rfc
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatComisionistas> consultarComisionistas(final String nombre, final String paterno, final String materno, final String rfc) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param idPagoComision
	 * @throws FinanMadridException
	 */
	public void eliminarPago(final Long idPagoComision) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param idComisionista
	 * @return
	 * @throws FinanMadridException
	 */
	public  List<PagoComisiones> consultarPagosComisionista(final Long idOper, final Long idComisionista) throws FinanMadridException;
	
	/**
	 * 
	 * @param relComisionistaOperaciones
	 * @return
	 * @throws FinanMadridException
	 */
	public  List<PagoComisiones> consultarPagosComisionista(final RelComisionistaOperaciones relComisionistaOperaciones) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public  List<PagoComisiones> consultarPagosComisionista(final Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param idComisionista
	 * @return 
	 * @throws FinanMadridException
	 */
	public boolean guardarRelacionComisionistaOperacion(final Long idOper, final Long idComisionista) throws ValidationException,FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param idComisionista
	 * @throws FinanMadridException
	 */
	public void eliminarRelacionComisionistaOperacion(final Long idOper, final Long idComisionista) throws FinanMadridException;
	
	/**
	 * 
	 * 
	 * @param relComisionistaOperaciones
	 * @throws FinanMadridException
	 */
	public void eliminarRelacionComisionistaOperacion(final RelComisionistaOperaciones relComisionistaOperaciones) throws FinanMadridException;
	
	/**
	 * 
	 * 
	 * @param relComisionistaOperaciones
	 * @throws FinanMadridException
	 */
	public void eliminarRelacionComisionistaOperacionCostoOrig(final RelComisionistaOperaciones relComisionistaOperaciones) throws FinanMadridException;
	
	
	/**
	 * Regresa la cantidad pagada al comisionista para la operaci�n
	 * 
	 * @param idOper - id de la operaci�n
	 * @param idComisionista - id del comisionista
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarComisionPagada(final Long idOper, final Long idComisionista) throws FinanMadridException;

	/**
	 * Regresa la comisi�n asignada al comisionista de la operaci�n
	 * 
	 * @param idOper - id de la operaci�n
	 * @param idComisionista - id del comisionista
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarComisionAsignada(final Long idOper, final Long idComisionista) throws FinanMadridException;
	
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
	public List<CatComisionistas> consultarComisionista(ComisionistaBean catComisionistas) throws FinanMadridException;
	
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
	public void guardarDatos(ComisionistaBean catComisionistas,SqlDomicilios domiciliosBean,SqlTelefonos telefonoBean) throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param catComisionistas
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarDatosComisionista(ComisionistaBean catComisionistas) throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param catComisionistas
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
//	public void guardarBitacora(ComisionistaBean catComisionistas, Long idusuario) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param comisionista
	 * @throws FinanMadridException
	 */
	public void eliminarComisionista(ComisionistaBean catComisionistas) throws FinanMadridException;

	/**
	 * 
	 * @param idComisionista
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDomicilios consultarDomicilio(final Long idComisionista) throws FinanMadridException;
	
	/**
	 * 
	 * @param idComisionista
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlTelefonos consultarTelefono(final Long idComisionista) throws FinanMadridException;
	
	
	public void guardarCatalogoComisionistaConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar,HttpServletRequest request) throws FinanMadridException;
	
	public void guardarCatalogoComisionistaMasivo(ComisionistaBean comisionista,SqlDomicilios domiciliosBean,SqlTelefonos telefonoBean) throws FinanMadridException, ValidationException;
	
	public void guardarModificarComisionistaMasivo(ComisionistaBean comisionista) throws FinanMadridException, ValidationException;


	public void guardarDatosComisionista(ComisionistaBean comisionista, SqlDomicilios domiciliosBean, String ctaSeleccionada
			) throws FinanMadridException, ValidationException;
	public void guardarCtas(HashMap <String,FmatfTCtasComisionista> map) ;
	public void actualizaCuentas(String comisionista,String ctaSeleccionada, 
			String agregarCtaPrinc) ;

//	void guardarBitacora(ComisionistaBean catComisionistas, Long idUsuario, String cp)			throws FinanMadridException, ValidationException;
	public void guardarBitacora(ComisionistaBean catComisionistas, Long idUsuario,String cp, String descripcion) throws FinanMadridException, ValidationException;
	public  String  consultarTipoComisionista(Date fechAsigna,
			 final Long idComisionista) throws FinanMadridException ;
		
}
