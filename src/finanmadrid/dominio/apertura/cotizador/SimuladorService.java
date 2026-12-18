package finanmadrid.dominio.apertura.cotizador;

import java.util.List;

import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.cotizador.SimuladorForm;
import finanmadrid.persistencia.pojo.FmatfTCatCostoAintegral;
import finanmadrid.persistencia.pojo.FmatfTCatCostoCeroDeducible;

/**
 * 
 * @author amarroqu
 *
 */
public interface SimuladorService {

	/**
	 * 
	 * @param object
	 * @throws FinanMadridException
	 */
	public void prexBank(ValueObject object) throws FinanMadridException;
	
	/**
	 * 
	 * @param object
	 * @throws FinanMadridException
	 */
	public void calEngPer(ValueObject object) throws FinanMadridException;
	
	/**
	 * 
	 * @param object
	 * @throws FinanMadridException
	 */
	public void calEngMon(ValueObject object) throws FinanMadridException;
	
	/**
	 * 
	 * @param object
	 * @throws FinanMadridException
	 */
	public void chgSetVaria(ValueObject object) throws FinanMadridException;
	
	/**
	 * 
	 * @param object
	 * @throws FinanMadridException
	 */
	public void rsExtPay(ValueObject object) throws FinanMadridException;
	
	/**
	 * 
	 * @param object
	 * @throws FinanMadridException
	 */
	public void setSimula(ValueObject object) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<AccesorioFinanciableBean> mkAccFinan() throws FinanMadridException;
	
	/**
	 * 
	 * @param simuladorForm
	 * @throws FinanMadridException
	 */
	public void llenaEstadoCiudad(SimuladorForm simuladorForm) throws FinanMadridException;
	
	public FmatfTCatCostoAintegral buscaAsistIntegral (Long plazo)throws FinanMadridException ;
	
	public String[] mkRange(Long modelo, Long tarifas, String usado )throws FinanMadridException;
//	private String buscarMontoPlusKey()throws FinanMadridException ;
	public String  consultarMontoSeguroVida() throws Exception ;
	public String buscarHabilita()throws FinanMadridException;
	public String buscarCostoAccesorioXId(int idAccesorio)throws FinanMadridException,Exception;
	public FmatfTCatCostoCeroDeducible consultaMontosCeroDeducible(Long plazo, Long tipoAuto)throws Exception ;
	public String  consultarMontoSeguroVidaExcepcion() throws Exception;
	public int buscarTipoSegVidaXEdad(Long idProsOper)throws FinanMadridException ;
	public int buscarTipoSegVidaXEdad(Integer edad)throws FinanMadridException ;
}
