package finanmadrid.dominio.catalogos;

import java.io.InputStream;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTAsignaOperUsuario;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTBitacoraSeguimOper;
import finanmadrid.persistencia.pojo.wfSeguimiento.SQLBitacoraSeguimiento;

/**
 * @author mperez
 *
 */
public interface SeguimientoOperaService {

	/**
	 * Consulta que obtiene una lista de solicitudes con datos especificos del Formato de Pago
	 * @return lstSolicitudes
	 * @throws FinanMadridException
	 */
	public List<SQLBitacoraSeguimiento> lstSolicitudes(String cadStatus) throws FinanMadridException;

	/**
	 * Consulta que obtiene una lista de solicitudes con datos especificos del Formato de Pago
	 * @return lstSolicitudes
	 * @throws FinanMadridException
	 */
	
	boolean validaVistaCompleta(Long idUsuario) throws FinanMadridException;

	/**
	 * Inserta un nuevo registro en la bitacora de Formato de Pago
	 * @throws FinanMadridException
	 */
	public FmatfTBitacoraSeguimOper guardarRegistroBitacora(Long idBitacora, String area,String observaciones, String contrato, String cliente, String oficina, Short idStatusSegu, Short idCategoObs, Long idProsOper) throws FinanMadridException ;
	public FmatfTBitacoraSeguimOper buscaRegistroBitacora(Long id) throws FinanMadridException ;

	/**
	 * Determinar si el tipo de usuario es perfil de mesa de control
	 * @param idUsuario
	 * @return
	 */
	public boolean validarObservacionMesaDcontrol(Long idUsuario);

	void guardarBitacoraAsignado( Long idProsOper,Long idUser, Long idBitSeg) throws FinanMadridException;
	public boolean validarDocumentoLeido(Long idUsuario, String idDoc,Long idProsOper);
	public void guardarDocumentoLeido(Long idUsuario, String idDoc,Long idProsOper, String nombreDoc);
	//	/**
//	 * @author MCHAVEZ
//	 * @return historialRechazos
//	 */
	public List<FmatfTBitacoraSeguimOper> obtenerHistorialObservaciones(Long idProsOper) throws FinanMadridException;
	/**
	 * @param idBitacoraSeg
	 * @return
	 */
	public FmatfTAsignaOperUsuario buscaUsuarioObservacion (Long idBitacoraSeg);
	
	
	public void cargaContratosRevision(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException ;
	
	
	public List<FmatfTBitacoraSeguimOper> listaCargaRegistros(String contratos) throws FinanMadridException;
}
