package finanmadrid.dominio.operacionesFinanmadrid;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import finanmadrid.beans.amortizador.Aplazable;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.beans.apertura.cotizador.CotizadorBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatIva;
import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.CatModalidades;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBroker;
import finanmadrid.persistencia.pojo.FmatFTCatUsosBroker;
import finanmadrid.persistencia.pojo.FmatfTRelRamoNivel;


/**
 * 
 * @author amarroqu
 * @version 1.0.0, 11-05-2012
 */
public interface VehiculosService {
	
	/**
	 * 
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarCatalogoRamos(final CatUsuarios usuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param monto
	 * @param fechaInicio
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public void guardarSeguroGratisMontoFecha(Long idProsOper, Double monto, Date fechaInicio, Date fechaFinal, Long indicador)throws FinanMadridException;
	
	/**
	 * 
	 * @param cveRamo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatMarcas> consultarMarcas(final Long cveRamo) throws FinanMadridException;
	
	/**
	 * 
	 * @param cveRamo
	 * @param anio
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarMarcasParametros(final Long cveRamo, final Long anio) throws FinanMadridException;
	
	/**
	 * 
	 * @param cveRamo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Long> consultarAnios(final Long cveRamo) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param cveRamo
	 * @param cveRamo
	 * @param anio
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatModelos> consultarModelos(final Long cveRamo, final Long cveMarca, final Long anio) throws FinanMadridException;
	
	/**
	 * 
	 * @param cveModelo
	 * @param cveRamo
	 * @param cveMarca
	 * @param anio
	 * @return
	 * @throws FinanMadridException
	 */
	public CatModelos consultarModelo(final Long cveModelo, final Long cveRamo, final Long cveMarca, final Long anio) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param tpVehi
	 * @return
	 * @throws FinanMadridException
	 */
	public CatModalidades getModalidad(final Long tpVehi) throws FinanMadridException;
	
	/**
	 * 
	 * @param ramo
	 * @param usado
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultaAnios(int ramo, String usado) throws FinanMadridException;
	
	/**
	 * 
	 * @param anio
	 * @param use
	 * @return
	 * @throws FinanMadridException 
	 */
	public Long plazoAge(Long anio, String use) throws FinanMadridException;
	
	/**
	 * 
	 * @param tarifa
	 * @param plAge
	 * @return
	 * @throws FinanMadridException
	 */
//	public Long[] mkPlazo(Long tarifa, Long plAge) throws FinanMadridException;
	
	/**
	 * 
	 * @param plazo
	 * @param tarifa
	 * @param auto
	 * @param idCotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	public double mkComAper(Long plazo, Long tarifa, Double auto, Long idCotizacion) throws FinanMadridException;
	
	/**
	 * 
	 * @param plazo
	 * @param tarifa
	 * @param auto
	 * @param iva
	 * @return
	 * @throws FinanMadridException
	 */
	public double mkComAper(Long plazo, Long tarifa, Double auto, Double iva) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 */
	public Long getIdCotizacion(Long idProsOper);
	
	/**
	 */
	public CatIva findCatIva (Long iva);
	
	/**
	 * 
	 * @param age
	 * @param monto
	 * @param plazo
	 * @return
	 */
	public String montoInsLife(Long age, Double monto, Long plazo);
	
	/**
	 * 
	 * @param plazo
	 * @param tarifa
	 * @param iva
	 * @return
	 */
	public double[] iniTarifa(int plazo, int tarifa, int iva) throws FinanMadridException;
	
	/**
	 * 
	 * @param iva
	 * @param at
	 * @return
	 * @throws FinanMadridException 
	 */
	public double getIva(double iva, Date at) throws FinanMadridException;
	
	/**
	 * 
	 * @param tarifa
	 * @param plazo
	 * @param per
	 * @param veng
	 * @param vcar
	 * @param solve
	 * @throws FinanMadridException
	 */
	public void minEng(Long tarifa, Long plazo, Double per, Double veng, Double vcar, String solve[]) throws FinanMadridException;
	
	/**
	 * 
	 * @param prov
	 * @param plazo
	 * @return
	 */
	public double getMontoDB(Long prov, Long plazo);
	
	/**
	 * 
	 * @param usr
	 * @return
	 */
	public DatosPerNiveles getDatosFUsr(CatUsuarios usr);
	
	/**
	 * 
	 * @param desc
	 * @return
	 */
	public List<Long> getParamLIds(String desc);
	
	/**
	 * 
	 * @param uso
	 * @param dcar
	 * @param tar
	 * @param vcar
	 * @param eng
	 * @param paysTp
	 * @param access0
	 * @param access1
	 * @param iva
	 * @param comisionInteresIva
	 * @param cotizadorBean
	 * @return
	 * @throws FinanMadridException
	 */
	public CotizadorBean mkBeanPdf(String uso, String dcar, String tar, String vcar, String eng, String paysTp
			, String access0, String access1, String iva, String comisionInteresIva,CotizadorBean cotizadorBean) throws FinanMadridException;
	
	/**
	 * 
	 * @param model
	 * @return
	 */
	public CatModelos mkSModel(String model);
	
	/**
	 * 
	 * @param year
	 * @param cveMarca
	 * @param cveRamo
	 * @param cveModelo
	 * @return
	 */
	public CatModelos mkModelo(Long year, Long cveMarca, Long cveRamo, Long cveModelo);
	
	/**
	 * 
	 * @param plazo
	 * @param pagos
	 */
	public void iniPagos(Long plazo, List<PagoBean> pagos);
	
	/**
	 * 
	 * @param bean
	 * @param cal
	 */
	public void setDates(Aplazable bean, Calendar cal);
	
	/**
	 * 
	 * @param bean
	 */
	public void updPDF(CotizadorBean bean) throws FinanMadridException;
	public List<FmatfTRelRamoNivel> consultarCatalogoRamosObj(final CatUsuarios usuario) throws FinanMadridException;
	public List<CatTiposRamo> consultarCatalogoRamosDisponibles(final CatUsuarios usuario, String ids) throws FinanMadridException;

	public String consultaURLImpresion ()throws FinanMadridException;
	/**
	 * 
	 * @param cveRamo
	 * @param cveRamo
	 * @param anio
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatModelos> consultarModelosLorant(final Long cveRamo, final Long cveMarca, final Long anio) throws FinanMadridException;
	public FmatFTCatUsosBroker consultarUso(Long cveUso,Long cveRamo, Long cveTipoVehiculo, Long broker) throws FinanMadridException ;
	public FmatFTCatModeloBroker consultarModeloBroker(Long cveModelo, Long anio ) throws FinanMadridException ;
	public List<ClaveDescripcion> consultarUsos(Long broker, int tipoVehiculo ) throws FinanMadridException ;
	public List<CatModelos> consultaModelosBroker(final Long cveRamo, final Long cveMarca, final Long anio, Long broker)throws FinanMadridException ;
	public List<ClaveDescripcion> consultarUsosTarifas(int tipoVehiculo) throws FinanMadridException ;
	public boolean consultarParametros() throws FinanMadridException;
	public List<ClaveDescripcion> consultarMarcasParametrosAP(final Long cveRamo, final Long anio, Long cveMarca) throws FinanMadridException ;
		
}
