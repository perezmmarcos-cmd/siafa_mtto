package finanmadrid.dominio.autorizaciones.detalleSolicitud.buroCredito;

import java.util.List;

import finanmadrid.beans.autorizaciones.temp.BuroSolicitudesAnteriores;
import finanmadrid.comun.dominio.buroCredito.ConsultaBuro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SqlSolicitantes;

/**
 * 
 * @author flagunas
 *
 */
public interface BuroCreditoService  {
	
	/**
	 * Regresa autenticacion a buro de credito
	 * 
	 * @param idProsOper
	 * @param solicitante
	 * @return
	 * @throws FinanMadridException
	 */
	public BurosAutenticados buscarAutenticacion(Long idProsOper, SqlSolicitantes solicitante)throws FinanMadridException;
	
	/**
	 * 	Regresa autenticación a  buro de credito
	 * 
	 * @param idAutorizacionSelected
	 * @return
	 */
	public BurosAutenticados getAutenticacion(Long idAutorizacionSelected) throws FinanMadridException;

	/**
	 * 	Regresa un Lista con solicitudes anteriores
	 * 
	 * @param idPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<BuroSolicitudesAnteriores> getBuroSolicitudesAnteriores(Long idPersona) throws FinanMadridException;
	
	/**
	 * Guarda consulta a buro de credito
	 * 
	 * @param idUsuario
	 * @param prospecto
	 * @param consultaBuro
	 * @throws FinanMadridException
	 */
	public void guardarConsultaBuro(final String idUsuario,final  Prospecto prospecto,final  ConsultaBuro consultaBuro) throws FinanMadridException;
	
	
	/**
	 * Guarda o actualiza el password de buro de crédito 
	 * 
	 * @param password
	 * @throws FinanMadridException
	 */
	public void guardarPasswordBuro(final CatParametros passwordParam, final String nuevaContrasenia) throws FinanMadridException;

}
