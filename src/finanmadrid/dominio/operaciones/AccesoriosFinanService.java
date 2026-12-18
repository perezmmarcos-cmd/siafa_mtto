package finanmadrid.dominio.operaciones;

import java.util.List;

import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.SqlAccesorios;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.SqlSaldosVidaAutoNivelados;
import finanmadrid.persistencia.pojo.amortizacion.SqlSaldosVidaAutoCapital;

/**
 * 
 * @author MCHAVEZ
 * Interfaz de Accesorios usando la nueva arquitectura
 */
public interface AccesoriosFinanService extends SiafaService{

	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<AccesorioFinanciableBean> consultaAccFinan() throws FinanMadridException;
	
	/**
	 * 
	 * @param acc
	 * @param accBean
	 */
//	public void mkTAcc(CatAccesoriosFinanciados acc, AccesorioFinanciableBean accBean);
	
	/**
	 * 
	 * @param acc
	 * @return
	 */
//	public List<ClaveDescripcion> mkProvAcc(CatAccesoriosFinanciados acc);
	
	/**
	 * generar los accesorios financiados
	 * 
	 * @return
	 */
	public List<AccesorioFinanciableBean> mkAccFinan() throws FinanMadridException;
	
	/**
	 * @see mkAccBean(String acc, String monto, List<AccesorioFinanciableBean>
	 *      accBeans, int tp)
	 * @param sacc
	 * @param tp
	 *            (tipos financiamiento: 0 financiado, 1 cash)
	 * @param accBeans
	 */
	public void mkSAcces(String sacc, int tp, List<AccesorioFinanciableBean> accBeans);
	
	/**
	 * 
	 * @param acc
	 * @param monto
	 * @param accBeans
	 * @param tp
	 */
//	public void mkAccBean(String acc, String monto, List<AccesorioFinanciableBean> accBeans, int tp);

	/**
	 * 
	 * @param accs
	 * @param tp
	 * @return
	 */
//	public List<AccesorioFinanciableBean> mkLstAccTp(List<AccesorioFinanciableBean> accs, int tp);
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlAccesorios consultarAccesoriosFinanciados(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDatosOperacion consultarSaldosAccesoriosFinanciados(final Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDatosOperacion consultarSaldosAccesoriosFinanciados(final Long idOper, final Long numeroRecibo) throws FinanMadridException;
	
	public List<ClaveDescripcion> consultarValoresLocalizador(CatAccesoriosFinanciados acc) ;
	
	/**
	 * consultar saldos de tablas niveladas vida y auto
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlSaldosVidaAutoNivelados consultarSaldosVidaAutoNivelado(final Long idOper, final Long numeroRecibo) throws FinanMadridException;
	
	/**
	 * consultar saldos de tablas niveladas vida y auto en version sql para traer datos actuales de la BD
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlSaldosVidaAutoCapital> consultarSaldosVidaAutoNiveladoSql(final Long idOper, final Long numeroRecibo) throws FinanMadridException;
}
