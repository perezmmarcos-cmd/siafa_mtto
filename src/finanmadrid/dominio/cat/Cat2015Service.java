package finanmadrid.dominio.cat;

import java.util.Date;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTCalculoCat;

/**
 * 
 * @author AMARROQUIN
 * 
 *
 */
public interface Cat2015Service {

	/**
	 * Guarda CAT actualizado de una operación
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public void guardarCat(FmatfTCalculoCat fmatfTCalculoCat, Long idOper) throws FinanMadridException;
	
	/**
	 * Cualcula CAT actualizado de una operación
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
//	public double mkCatOpGenerico(Long idOper) throws FinanMadridException;
	
	public double mkCatOpGenerico(Long idOper) throws FinanMadridException;

	
	/**
	 * Calcula CAT de origen basado en los datos de la cotización
	 * 
	 * 
	 * @param idTipoPoliza
	 * @param idCotizacion
	 * @param fechaCotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	public double mkCatOpGenerico(Long idCotizacion, Date fechaCotizacion,FmatFtRelReestructurados fmatFtRelReestructurados,String tipoPoliza,Double importeSeguroVida, Double importeSeguroAuto,boolean seguroExternoActivo, boolean seguroGratisActivo, boolean seguroContadoActivo) throws FinanMadridException;
	
	/**
	 * Calculo del CAT Metodologia 2015 actualizad de una operacion
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public double mkCatOp(Long idOper) throws FinanMadridException;
	

	
	/**
	 * 
	 * @param seguros
	 * @return
	 * @throws FinanMadridException
	 */
//	public double mkCatOp(SqlSeguros seguros) throws FinanMadridException;
	
	/**
	 * Calculo del CAT Metodologia 2015 de una cotizacion
	 * 
	 * @param cotizador
	 * @return
	 * @throws FinanMadridException
	 */
//	public double mkCatOp(Long idTipoPoliza, Long idCotizacion, Date fechaCotizacion) throws FinanMadridException;
	
	/**
	 * 
	 * @param idTipoPolizaAuto
	 * @param idCotizacion
	 * @param fechaCotizacion
	 * @return
	 * @throws FinanMadridException
	 */
//	public double mkCatOpGenerico(Long idTipoPolizaAuto, Long idCotizacion, Date fechaCotizacion) throws FinanMadridException;
	
	
	
	
}
