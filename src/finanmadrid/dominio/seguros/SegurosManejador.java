/**
 * 
 */
package finanmadrid.dominio.seguros;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.apertura.cotizador.MovtoBean;
import finanmadrid.beans.apertura.cotizador.VariantesExtraBean;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoAseguradoraVida;
import finanmadrid.constantes.AperturaConstantes.TipoFinanciamiento;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.FormaLiquidacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.seguros.ConstantesSeguros.EstatusSeguro;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.dominio.solicitud.SolicitudesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.apertura.cotizador.CotizadorForm;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.consultas.ConsultaDetalleSegurosFilter;
import finanmadrid.persistencia.filters.seguros.ConsultaSegurosPorCotizacionSqlFilter;
import finanmadrid.persistencia.filters.seguros.ConsultaSegurosPorOperacionSqlFilter;
import finanmadrid.persistencia.filters.seguros.CotizacionSegurosSqlFilter;
import finanmadrid.persistencia.filters.seguros.PolizaSeguroAutoOriginacionSqlFilter;
import finanmadrid.persistencia.filters.seguros.PolizaSeguroUltimaSqlFilter;
import finanmadrid.persistencia.filters.seguros.PolizaXSolicitudSqlFilter;
import finanmadrid.persistencia.filters.seguros.SegurosXCotizacionSqlFilter;
import finanmadrid.persistencia.filters.seguros.SegurosXOperacionSqlFilter;
import finanmadrid.persistencia.filters.seguros.SegurosXSolicitudSqlFilter;
import finanmadrid.persistencia.pojo.CatFormaLiquidacion;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTCatSeguroVidaPlazo;
import finanmadrid.persistencia.pojo.FmatfTRefPolizas;
import finanmadrid.persistencia.pojo.FmatfTSeguroAccFusionados;
import finanmadrid.persistencia.pojo.FmatfTSeguroAccFusionadosId;
import finanmadrid.persistencia.pojo.FmatfTTipoFinanciamiento;
import finanmadrid.persistencia.pojo.FmatftAnualesAdelantados;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlCotizacionSeguro;
import finanmadrid.persistencia.pojo.SqlCotizacionSeguro2;
import finanmadrid.persistencia.pojo.SqlPoliza;
import finanmadrid.persistencia.pojo.SqlPolizaSeguro;
import finanmadrid.persistencia.pojo.SqlSeguros;
import finanmadrid.persistencia.pojo.SqlSegurosDetalle;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatFtCatSegVidaEdad;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoraBroker;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoraBrokerId;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoras;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatEstatusPoliza;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatOrigenSeguro;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoSeguro;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaLorant;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class SegurosManejador extends SiafaManejador implements SegurosService {
	private static final Log log = LogFactory.getLog(SegurosManejador.class);
	
	private FilterService filterService;
	private ImpuestosService impuestosManejador;
	private SolicitudesService solicitudesManejador;
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.seguros.SegurosService#consultarSeguros(java.lang.Long)
	 */
	@Override
	public List<SqlCotizacionSeguro> consultarSegurosXCotizacion(Long idCotizacion) throws FinanMadridException {
		log.debug("Consultado seguros por idCotizacion "+idCotizacion);
		try {
			SqlFilter sqlFilter = new SegurosXCotizacionSqlFilter(idCotizacion);
			
			List<SqlCotizacionSeguro> segurosList = (List<SqlCotizacionSeguro>) filterService.findBySqlFilter(sqlFilter);
			return segurosList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar seguros por idCotizacion");
		}
		
	}
	
	public List<SqlCotizacionSeguro> consultarSegurosXOperacion(Long idOper) throws FinanMadridException {
		log.debug("Consultado seguros por idOper "+idOper);
		try {
			SqlFilter sqlFilter = new SegurosXOperacionSqlFilter(idOper);
			
			List<SqlCotizacionSeguro> segurosList = (List<SqlCotizacionSeguro>) filterService.findBySqlFilter(sqlFilter);
			return segurosList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar seguros por idOper");
		}
		
	}
	
	public List<SqlCotizacionSeguro2> consultarSegurosXSolicitud(Long idProsOper) throws FinanMadridException {
		log.debug("Consultado seguros por idProsOper "+idProsOper);
		try {
			SqlFilter sqlFilter = new SegurosXSolicitudSqlFilter(idProsOper);
			List<SqlCotizacionSeguro2> segurosList = (List<SqlCotizacionSeguro2>) filterService.findBySqlFilter(sqlFilter);
			return segurosList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar seguros por idProsOper");
		}
	}
	
	public List<SqlCotizacionSeguro2> consultarSegurosXSolicitud(Long idProsOper, Long idTipoSeguro) throws FinanMadridException {
		log.debug("Consultado seguros por idProsOper "+idProsOper);
		try {
			SqlFilter sqlFilter = new SegurosXSolicitudSqlFilter(idProsOper, idTipoSeguro);
			List<SqlCotizacionSeguro2> segurosList = (List<SqlCotizacionSeguro2>) filterService.findBySqlFilter(sqlFilter);
			return segurosList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar seguros por idProsOper");
		}
		
	}
	
	
	/**
	 * 
	 * @param fechaInicio
	 * @param tipoFinanciaminto
	 * @param plazo
	 * @return
	 * @throws FinanMadridException
	 */
	public Date determinarVigencia(Date fechaInicio, long tipoFinanciaminto, int plazo) throws FinanMadridException {
		try {
			Date vigenciaSeguro = DateUtils.addMonths(fechaInicio, SiafaConstantes.MESES_POR_ANIO.intValue());
			if (TipoFinanciamiento.MULTIANUAL.getId().equals(tipoFinanciaminto)) {
				vigenciaSeguro = DateUtils.addMonths(fechaInicio, plazo);
			}	
			return vigenciaSeguro;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al determinar vigencia del seguro");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerSeguros(java.lang.Long)
	 */
	@Override
	public SqlSeguros obtenerSegurosPorOperacion(Long idOper)throws FinanMadridException {
		try {
			SqlFilter filter = new ConsultaSegurosPorOperacionSqlFilter(idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlSeguros seguros = (SqlSeguros) filterService.getUniqueResultBySqlFilter(filter);
			return seguros;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al consultar seguro de via y auto");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerSegurosPorOperacion(java.lang.Long[])
	 */
	@Override
	public List<SqlSeguros> obtenerSegurosPorOperacion(Long[] idOperArray)throws FinanMadridException {
		try {
			SqlFilter filter = new ConsultaSegurosPorOperacionSqlFilter(idOperArray);
			List<SqlSeguros> segurosList = ( List<SqlSeguros>) filterService.findBySqlFilter(filter);
			return segurosList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al consultar seguro de via y auto");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerdetalleSeguros(java.lang.Long)
	 */
	@Override
	public SqlSegurosDetalle obtenerdetalleSeguros(Long idOper)throws FinanMadridException {
		try {
			SqlFilter filter = new ConsultaDetalleSegurosFilter(idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlSegurosDetalle seguros = (SqlSegurosDetalle) filterService.getUniqueResultBySqlFilter(filter);
			return seguros;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al consultar seguro de via y auto");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerSegurosPorCotizacion(java.lang.Long)
	 */
	@Override
	public SqlSeguros obtenerSegurosPorCotizacion(Long idCotizacion)throws FinanMadridException {
		try {
			SqlFilter filter = new ConsultaSegurosPorCotizacionSqlFilter(idCotizacion);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlSeguros seguros = (SqlSeguros) filterService.getUniqueResultBySqlFilter(filter);
			return seguros;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al consultar seguro de via y auto");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaDetalleOperacionService#obtenerSeguroContado(java.lang.Long)
	 */
	public List<ResidenciaMovtosCotizacion> obtenerSeguroContado(Long idProsOper) throws FinanMadridException {
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion)findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>)findByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and catFormaLiquidacion.idFormaLiquidacion = 2 ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			return residenciaMovtosCotizacionList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerSeguroContado.");
		}
	}

	
	public FmatfTCotizacionSeguro obtenerUltimaCotizacionSeguro(Long idProsOper, Long idTipoPoliza) throws FinanMadridException {
		log.debug("Obteniendo ultima cotizacion de seguro...");
		try {
			
			SqlFilter filter = new CotizacionSegurosSqlFilter(idProsOper, idTipoPoliza);
			filter.setUniqueOperation(UniqueOperation.single());
			FmatfTCotizacionSeguro cotizacoinSeguros = (FmatfTCotizacionSeguro) filterService.getUniqueResultBySqlFilter(filter);
			return cotizacoinSeguros;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerSeguroContado.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.seguros.SegurosService#guardarEnCotizacionSeguro(java.lang.Long)
	 */
	@Override
	public void guardarEnCotizacionSeguro(Long idProsOper,CotizadorForm bean) throws FinanMadridException {
		log.debug("Guardando cotizacion Seguro...");;
		log.debug(bean.getTipoSeguro());
		
		//Metodo para validar calculo de importes antes de almacenar en BD.
		validaImportes(bean);
		
		try {//debe inhabilitar el prospecto anterior
			guardaCotProspMovtos(bean);

			List<SqlCotizacionSeguro2> segurosList = new ArrayList<SqlCotizacionSeguro2>();
			
			if(new Long(1).equals(new Long(bean.getTipoPersona()))){
				//fisicas, genera datos para vida
				if(Integer.parseInt(bean.getPlazoSegMaxVida())!=99) {
					segurosList.add(preparaDatosSeguro(idProsOper,bean,2));	
				}else {
					//si existe registro en FMATF_T_COTIZACION_SEGURO inhabilita el reg anterior
					FmatfTCotizacionSeguro cotizacionSeguroVida = obtenerUltimaCotizacionSeguro(idProsOper, 2L);
					if(cotizacionSeguroVida != null)
						inhabilitarCotizaSeg(cotizacionSeguroVida.getIdCotizacionSeguro(),  idProsOper);
				}
			}else{
				//si existe registro en FMATF_T_COTIZACION_SEGURO inhabilita el reg anterior
				FmatfTCotizacionSeguro cotizacionSeguroVida = obtenerUltimaCotizacionSeguro(idProsOper, 2L);
				if(cotizacionSeguroVida != null)
					inhabilitarCotizaSeg(cotizacionSeguroVida.getIdCotizacionSeguro(),  idProsOper);
			}
			
			if(!bean.isSeguroGratis()){
				segurosList.add(preparaDatosSeguro(idProsOper,bean,1));//genera datos para auto	
			}else{
				//si existe registro en FMATF_T_COTIZACION_SEGURO inhabilita el reg anterior
				FmatfTCotizacionSeguro cotizacionSeguroAuto = obtenerUltimaCotizacionSeguro(idProsOper, 1L);;
				if(cotizacionSeguroAuto!=null)
					inhabilitarCotizaSeg(cotizacionSeguroAuto.getIdCotizacionSeguro(),  idProsOper);
			}
			Long aseguradoraID = null; 
			for (SqlCotizacionSeguro2 cotizacionSeguro : segurosList) {
				
				FmatfTCotizacionSeguro cotizacionSeguroUltima = obtenerUltimaCotizacionSeguro(idProsOper, cotizacionSeguro.getIdTipoSeguro());
				
				if(!"".equals(bean.getAseguradoraID())){
					aseguradoraID = new Long (bean.getAseguradoraID());
					if(new Long(4).equals(cotizacionSeguro.getIdTipoBroker()) && new Long(2).equals(cotizacionSeguro.getIdTipoSeguro()) ){
						aseguradoraID = null;
					}
				}else{
					aseguradoraID = null;
				}
				FmatfTCotizacionSeguro cotizacionSeguroNuevo = guardarCotizacionSeguro(cotizacionSeguroUltima, cotizacionSeguro,aseguradoraID);
				if(cotizacionSeguroUltima == null || !cotizacionSeguro.getIdCotizacionBroker().equals(cotizacionSeguroNuevo.getIdCotizacionBroker())) {
					solicitudesManejador.guardarVinculoCotizacionSeguroSolicitud(cotizacionSeguroNuevo.getIdCotizacionSeguro(), idProsOper);
				}
			}
		} catch (Exception e) {			
			throw new FinanMadridException(e,"error.general","Al guardar cotizacion desde modelo anterior.");
		}
	}
	
	/**
	 * 
	 * @param bean
	 * @throws FinanMadridException
	 */
	private void validaImportes(CotizadorForm bean)throws FinanMadridException{
		
		Double valorAuto = 0D;
		
		if((bean.getImporte()!= null &&!"".equals(bean.getImporte()))&&
				(bean.getImpEnganche() != null && !"".equals(bean.getImpEnganche()))
				){
			valorAuto = Double.valueOf(bean.getImporte()) - Double.valueOf(bean.getImpEnganche());
		}
		
		int i=1;
		for (MovtoBean rsMovtoCot : bean.getCotiza().getCatMovtoBD()){
			if (i==1&& rsMovtoCot.getMovto().getMonto() >0)//valor auto
				if(valorAuto.doubleValue() !=rsMovtoCot.getMovto().getMonto().doubleValue()){
					log.debug("Datos:" + rsMovtoCot.getMovto().getMonto() +":"+ valorAuto+":");
					throw new FinanMadridException("EL MONTO DEL AUTO("+rsMovtoCot.getMovto().getMonto()+
							") NO COINCIDE CON EL IMPORTE DE LA UNIDAD("+bean.getImporte() +") MENOS EL ENGANCHE("+bean.getImpEnganche()+")");
				}
					
			if(i==1 && rsMovtoCot.getMovto().getMonto().doubleValue()<=0){
				throw new FinanMadridException("Error: EL MONTO DEL AUTO NO PUEDE SER CERO.");
			}
			i++;
		}			
	}
	
	/**
	 * 
	 * @param idCotizacionSeguro
	 * @param idProsOper
	 */
	private void inhabilitarCotizaSeg(final Long idCotizacionSeguro, final Long idProsOper){
		log.debug("Vinculando cotizacion seguro con solicitud...");
		try {
			FmatfTCotizacionSeguro cotizacionSeguro = (FmatfTCotizacionSeguro) findById(idCotizacionSeguro, FmatfTCotizacionSeguro.class);
			
			Long tipoSeguro = cotizacionSeguro.getFmatfTCatTipoSeguro().getIdTipoSeguro();
			
			Long tipoAccesorio = TipoAccesorio.COTIZACION_SEGURO_AUTO.getIdLong();			
			if (TipoSeguro.VIDA.getId().equals(tipoSeguro)) {
				tipoAccesorio = TipoAccesorio.COTIZACION_SEGURO_VIDA.getIdLong();
			}
			
			Prospecto prospectoActual = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? ", idProsOper, tipoAccesorio, SiafaConstantes.ACTIVO);
			if (prospectoActual != null) {
				prospectoActual.setStatusActivo(SiafaConstantes.NO_ACTIVO);
				guardar(prospectoActual);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
//			throw new FinanMadridException("Error al vincular cotizacion seguro con solicitud");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @param bean
	 * @param tipoSeguro
	 * @return
	 */
	private SqlCotizacionSeguro2 preparaDatosSeguro(Long idProsOper,CotizadorForm bean, int tipoSeguro){
		Calendar calendar = Calendar.getInstance();
		SqlCotizacionSeguro2  datos = new SqlCotizacionSeguro2 ();
		ProspectoOperaciones prospectoOperaciones = bean.getProspectoOperacion(); 
		
		datos.setIdProsOper(idProsOper);
		datos.setIdCotizacion(bean.getCotiza().getCotizaDB().getIdCotizacion());//10053550
		datos.setIdCotizacionBroker(bean.getIdCotizacionMultiple());
		datos.setIdTipoBroker(bean.getIdTipoBroker());
		Operaciones operaciones  = new Operaciones ();  
		try{
			operaciones = (Operaciones)this.findUniqueByProperties(Operaciones.class,"prospectoOperaciones.idProsOper =?", idProsOper);			
		} catch (Exception e) {
			e.printStackTrace();
		}
					
		for (MovtoBean rsMovtoCot : bean.getCotiza().getCatMovtoBD()){
			if(tipoSeguro==2){//si genera datos para seguro de vida rompe el ciclo cuando lo encuentre
				//es vida 
				if(new Long(2L).equals(rsMovtoCot.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
					if (rsMovtoCot.getMovto().getMonto() > 0){
						datos.setIdTipoSeguro(2L);//vida
						datos.setIdOrigenSeguro(1L);//interno 
						if(prospectoOperaciones.getSeguroGratis()==null||"".equals(prospectoOperaciones.getSeguroGratis())){
							datos.setIdFormaLiquidacion(rsMovtoCot.getMovto().getCatFormaLiquidacion().getIdFormaLiquidacion());
						}else//forma de liquidacion gratis
							datos.setIdFormaLiquidacion(3L);
							
						datos.setMontoTotal(rsMovtoCot.getMovto().getMonto());
						datos.setIdTipoFinanciamiento((prospectoOperaciones.getFmatfTTipoFinanciamiento().getIdTipoFinanciamiento()==null)?2:
														prospectoOperaciones.getFmatfTTipoFinanciamiento().getIdTipoFinanciamiento());
						
						if(datos.getIdTipoFinanciamiento()==null){
							datos.setAseguradora("MAPFRE");
						}else{
							try{
							FmatfTCatAseguradoras fmatfTCatAseguradoras = (FmatfTCatAseguradoras) findUniqueByProperties(FmatfTCatAseguradoras.class, "idAseguradora = ? ", TipoAseguradoraVida.ASERTA.getId());
							datos.setAseguradora(fmatfTCatAseguradoras.getDescripcion());
							}catch(Exception e){
								e.printStackTrace();
							}
						}
					}
					break;
				}
			}
			//es auto
			if(new Long(3L).equals(rsMovtoCot.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
				if (rsMovtoCot.getMovto().getMonto() > 0){
					datos.setIdTipoSeguro(1L);//auto
//					if(new Long (3).equals(rsMovtoCot.getMovto().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio()))
					datos.setIdOrigenSeguro(1L);//interno//
					if(prospectoOperaciones.getSeguroGratis()==null||"".equals(prospectoOperaciones.getSeguroGratis())){
						datos.setIdFormaLiquidacion(rsMovtoCot.getMovto().getCatFormaLiquidacion().getIdFormaLiquidacion());
					}else
						datos.setIdFormaLiquidacion(3L);

					datos.setIdTipoFinanciamiento((prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza()==null)?2L:
														prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza());

					datos.setMontoTotal(rsMovtoCot.getMovto().getMonto());
					if(datos.getIdTipoBroker().equals(1L)){
						datos.setAseguradora("MAPFRE");
					}else{
						datos.setAseguradora(prospectoOperaciones.getNombreAseguradora());
					}
					break;
				}
				
			}
			//es externo
			if(new Long(8L).equals(rsMovtoCot.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
				if (rsMovtoCot.getMovto().getMonto() > 0){
					datos.setIdTipoSeguro(1L);
					datos.setIdOrigenSeguro(2L);//externo
					if(prospectoOperaciones.getSeguroGratis()==null||"".equals(prospectoOperaciones.getSeguroGratis())){
						datos.setIdFormaLiquidacion(rsMovtoCot.getMovto().getCatFormaLiquidacion().getIdFormaLiquidacion());
					}else
						datos.setIdFormaLiquidacion(3L);
					
					datos.setIdTipoFinanciamiento((prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza()==null)?2L:
													prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza());
					
					datos.setMontoTotal(rsMovtoCot.getMovto().getMonto());
					
					if(operaciones!= null){
						if(operaciones.getFmatfTCatAseguradoras()!= null){
							datos.setAseguradora(operaciones.getFmatfTCatAseguradoras().getDescripcion()); 
						}
					} 
				}
			}
			
		}
						
		if(datos.getIdTipoSeguro().equals(1L)&&datos.getIdOrigenSeguro().equals(1L)&& !datos.getIdTipoBroker().equals(1L)){
			datos.setPaquete(prospectoOperaciones.getNombrePaquete());
		}else
			datos.setPaquete("");
		
		if(operaciones!= null &&operaciones.getFechaFirma()!=null)
			datos.setFechaInicioVig(operaciones.getFechaFirma());
		else
			datos.setFechaInicioVig(prospectoOperaciones.getFechaEntrada());
			
		calendar.setTime(datos.getFechaInicioVig());
		
		//si es anual o anualizado
		if(datos.getIdTipoFinanciamiento().equals(1L)|| datos.getIdTipoFinanciamiento().equals(3L)){
			calendar.add(Calendar.MONTH, 12);
			datos.setFechaFinVig(calendar.getTime());
			
			datos.setMontoAnual(datos.getMontoTotal());
		}else{//si es multianual(2) u otro
			calendar.add(Calendar.MONTH, bean.getCotiza().getPlazo().intValue());
			datos.setFechaFinVig(calendar.getTime());
			
			if(!datos.getIdTipoBroker().equals(2L)){//MURGUIA
				Double montoAnual =  datos.getMontoTotal()/(bean.getCotiza().getPlazo().intValue()/12);
				montoAnual = Math.round(montoAnual.doubleValue()*100.0)/100.0;
				datos.setMontoAnual(montoAnual);	
			}else
				datos.setMontoAnual(datos.getMontoTotal());
		}
		
//		if(datos.getIdTipoSeguro().equals(1L) &&datos.getIdOrigenSeguro().equals(1L))
//			datos.setDerechoPoliza(0.0);
//		else
//			datos.setDerechoPoliza(prospectoOperaciones.getDerechoPoliza());
//		datos.setDerechoPoliza(bean.getDerechoPoliza());
		//solo para seguro de auto, seguro interno y broker lorant
		if(datos.getIdTipoSeguro().equals(1L) &&datos.getIdOrigenSeguro().equals(1L)&&datos.getIdTipoBroker().equals(2L)){
			datos.setDerechoPoliza(prospectoOperaciones.getDerechoPoliza());
			datos.setPrimaNeta(bean.getPrimaNeta());
			datos.setIva(bean.getIvaPrimaNeta());
		}else{//Murguia
			if(datos.getIdTipoSeguro().equals(2L)||//seguro de vida o
				datos.getIdOrigenSeguro().equals(2L)//seguro externo
					){
				datos.setDerechoPoliza(null);//esto se quedaria asi para vida y murguia Auto externo
				datos.setPrimaNeta(-1.0);
				datos.setIva(-1.0);//vida ext, derecho null, iva y prima neta -1
			}else{
				datos.setDerechoPoliza(bean.getDerechoPoliza());//seguro de auto o interno 
				datos.setPrimaNeta(bean.getPrimaNeta());
				datos.setIva(bean.getIvaPrimaNeta());	
			}
			
		}
			
		if(!datos.getIdFormaLiquidacion().equals(1L))
			datos.setIdTipoFinanciamiento(null);
		
				
		return datos;
	}
	
	public void guardaCotProspMovtos(CotizadorForm bean)throws FinanMadridException{

		//Guarda Prospecto
		if(bean.getProspectoSave() !=null){
			if(bean.getProspectoInactive()!=null)
				guardar(bean.getProspectoInactive());
			guardar(bean.getProspectoSave());//
			guardar(fusionar(bean.getProspectoOperacion()));
		}			

		guardar(fusionar( bean.getCotiza().getCotizaDB()));

		Long idProveedor= 0L;

		if(bean.getNomProv()!= null){
			if(!"".equals(bean.getNomProv())){
				idProveedor= new Long(bean.getNomProv());
			}
		}
		log.debug("---ENTRA A GUARDAR TODOS LOS ACESORIOS,COTIZACION---:"+bean.getCotiza().getCotizaDB().getIdCotizacion() );
		for (MovtoBean rsMovtoCot : bean.getCotiza().getCatMovtoBD()){
			if(rsMovtoCot.getMovto().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio()!=null&&
					new Long(11).equals(rsMovtoCot.getMovto().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio()))
				if(rsMovtoCot.getMovto().getCatFormaLiquidacion().getIdFormaLiquidacion()==null)
					rsMovtoCot.getMovto().getCatFormaLiquidacion().setIdFormaLiquidacion(new Long(1));
			if(new Long(1L).equals(rsMovtoCot.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){//
				rsMovtoCot.getPgProve().getId().setCatProveedores(new CatProveedores(idProveedor));
				log.debug("IdProveedor auto:" + idProveedor );
			}
			if (rsMovtoCot.getMovto().getMonto() <= 0)
				continue;
			log.debug("Cotizacion: " + rsMovtoCot.getPgProve().getId().getResidenciaMovtosCotizacion().getId().getCotizaciones().getIdCotizacion());
			log.debug("Guarda Accesorio: " + rsMovtoCot.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion());
			log.debug("Guardar Monto:"+rsMovtoCot.getMovto().getMonto());
			guardar(rsMovtoCot.getMovto());//resid movtos cotiza
			//rsMovtoCotDAO.attachDirty(rsMovtoCotDAO.merge());//GUARDA
			if (rsMovtoCot.getPgProve() == null || rsMovtoCot.getPgProve().getId() == null || rsMovtoCot.getPgProve().getId().getCatProveedores() == null || rsMovtoCot.getPgProve().getId().getResidenciaMovtosCotizacion() == null)
				continue;
			
			log.debug("Guarda Pago Proveedor: " + rsMovtoCot.getPgProve().getId().getCatProveedores().getIdProveedor());
			guardar(rsMovtoCot.getPgProve());//rel_pago_proveedor
			//rppDAO.attachDirty(rppDAO.merge());//GUARDA
		}

		borrarRelacionPagoProveedores(bean.getCotiza().getCotizaDB(), idProveedor);
		
		for (VariantesExtraBean veBean : bean.getCotiza().getListExtrPay()) {
			if (veBean.isSave()) {
				guardar(veBean.getVar());
//							extraDAO.attachDirty(extraDAO.merge());//GUARDA
				continue;
			}
			eliminar(veBean.getVar());
//						extraDAO.delete();//GUARDA
		}
		
		if (bean.getCotiza().getConfia() != null && bean.getCotiza().getConfia().getVar() != null) {
			if (bean.getCotiza().getConfia().isSave()) {
				if (bean.getCotiza().getConfia().getVar().getIdCotizacion() == null) {
					bean.getCotiza().getConfia().getVar().setIdCotizacion(bean.getCotiza().getCotizaDB().getIdCotizacion());
				}
				guardar(fusionar( bean.getCotiza().getConfia().getVar()));
//							confiaDAO.attachDirty(confiaDAO.merge(bean.getCotiza().getConfia().getVar()));//GUARDA
			} else {
				eliminar(fusionar(bean.getCotiza().getConfia().getVar()));
//							confiaDAO.delete(confiaDAO.merge(bean.getCotiza().getConfia().getVar()));//GUARDA
			}
		}	
	}

	private void borrarRelacionPagoProveedores(Cotizaciones cotizacion, Long idProovedor)throws FinanMadridException{
		//si hay cotizacion borra la relacion pago proveedor
		RelPagoProveedor rpp = new RelPagoProveedor();
		 
		List<RelPagoProveedor> rpps = (List<RelPagoProveedor>) findByWhere(
				"id.residenciaMovtosCotizacion.id.cotizaciones.idCotizacion="+
						cotizacion.getIdCotizacion() 
				+ " and (id.residenciaMovtosCotizacion.id.catOpcionesAccesorios.idOpcionAccesorio = 1 or "
				+ " id.residenciaMovtosCotizacion.id.catOpcionesAccesorios.idOpcionAccesorio = 6 or "
				+ "id.residenciaMovtosCotizacion.id.catOpcionesAccesorios.idOpcionAccesorio = 7)"
				,RelPagoProveedor.class);
		for (RelPagoProveedor irpp : rpps) {
			if(irpp.getId().getCatProveedores().getIdProveedor().intValue()!=idProovedor.intValue()
//					&& irpp.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().intValue()==1
					)	{
				log.info("Borra relacion proveedor:" + irpp.getId().getCatProveedores().getIdProveedor()+ 
						" y accesorio: " + irpp.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio());
				this.eliminar(irpp);													//Elimina registro de la tabla	
			}
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.seguros.SegurosService#guardarCotizacionSeguro(finanmadrid.persistencia.pojo.SqlCotizacionSeguro2)
	 */
	@Override
	public FmatfTCotizacionSeguro guardarCotizacionSeguro(SqlCotizacionSeguro2 cotizacionSeguro) throws FinanMadridException, ValidationException {
		return guardarCotizacionSeguro(null, cotizacionSeguro);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.seguros.SegurosService#guardarCotizacionSeguro(finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro, finanmadrid.persistencia.pojo.SqlCotizacionSeguro2)
	 */
	@Override
	/*	METODO USADO EN RENOVACIONES*/
	public FmatfTCotizacionSeguro guardarCotizacionSeguro(FmatfTCotizacionSeguro fmatfTCotizacionSeguro, SqlCotizacionSeguro2 cotizacionSeguro) throws FinanMadridException, ValidationException {
		log.debug("Guardando cotizacion del Seguro.");
		try {
			FmatfTCotizacionSeguro cotizacionSeguroNuevo = fmatfTCotizacionSeguro;
			if (fmatfTCotizacionSeguro == null) {
				cotizacionSeguroNuevo = new FmatfTCotizacionSeguro();
			}
			
			cotizacionSeguroNuevo.setFmatfTCatTipoSeguro(new FmatfTCatTipoSeguro(cotizacionSeguro.getIdTipoSeguro()));

			cotizacionSeguroNuevo.setFmatfTCatOrigenSeguro(new FmatfTCatOrigenSeguro(cotizacionSeguro.getIdOrigenSeguro()));
			cotizacionSeguroNuevo.setCatFormaLiquidacion(new CatFormaLiquidacion(cotizacionSeguro.getIdFormaLiquidacion()));

			if (FormaLiquidacion.FINANCIADO.getId().equals(cotizacionSeguro.getIdFormaLiquidacion())) {
				cotizacionSeguroNuevo.setFmatfTTipoFinanciamiento(new FmatfTTipoFinanciamiento(cotizacionSeguro.getIdTipoFinanciamiento()));
			}

			cotizacionSeguroNuevo.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(cotizacionSeguro.getIdTipoBroker()));
			cotizacionSeguroNuevo.setIdCotizacionBroker(cotizacionSeguro.getIdCotizacionBroker());
			
			FmatfTCatAseguradoraBroker aseguradora = null;
			if(cotizacionSeguro.getAseguradora()!= null && !"".equals(cotizacionSeguro.getAseguradora())){
				aseguradora = identificarCatAseguradora(cotizacionSeguro.getIdTipoBroker(), cotizacionSeguro.getAseguradora());
			} else {
				aseguradora = new FmatfTCatAseguradoraBroker ();
				//tipo broker 3- sin broker, 1 aseguradora otros
				aseguradora.setId(new FmatfTCatAseguradoraBrokerId(3L,1L ));
			}
			
			cotizacionSeguroNuevo.setFmatfTCatAseguradoraBroker(aseguradora);
			cotizacionSeguroNuevo.setNombrePaquete(cotizacionSeguro.getPaquete());

			cotizacionSeguroNuevo.setFechaInicioVigencia(cotizacionSeguro.getFechaInicioVig());
			cotizacionSeguroNuevo.setFechaFinVigencia(cotizacionSeguro.getFechaFinVig());

//			Double iva = impuestosManejador.obtenerIvaAcreditable(idOper, new Date());
			//TODO: Validar factor IVA
			Double iva = 0.16;
		

			cotizacionSeguroNuevo.setDerechoPoliza(cotizacionSeguro.getDerechoPoliza());
			cotizacionSeguroNuevo.setMontoAnual(cotizacionSeguro.getMontoAnual());
			cotizacionSeguroNuevo.setPrimaTotal(cotizacionSeguro.getMontoTotal());
			cotizacionSeguroNuevo.setPrimaNeta(cotizacionSeguro.getMontoTotal() / (1 + iva));
			
			
			cotizacionSeguroNuevo.setIva(cotizacionSeguroNuevo.getPrimaNeta()*iva);

			cotizacionSeguroNuevo.setFechaCreacion(new Date());
			cotizacionSeguroNuevo.setDescripcion(null);
			guardar(cotizacionSeguroNuevo);
			
			return cotizacionSeguroNuevo;
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al guardar cotizacion del seguro.");
		}
		
	}
	/*METODO USADO EN COTIZADOR*/
	@Override
	public FmatfTCotizacionSeguro guardarCotizacionSeguro(FmatfTCotizacionSeguro fmatfTCotizacionSeguro, SqlCotizacionSeguro2 cotizacionSeguro, Long aseguradoraID) throws FinanMadridException, ValidationException {
		log.debug("Guardando cotizacion del Seguro.");
		try {
			FmatfTCotizacionSeguro cotizacionSeguroNuevo = fmatfTCotizacionSeguro;
			if (fmatfTCotizacionSeguro == null) {
				cotizacionSeguroNuevo = new FmatfTCotizacionSeguro();
			}
			
			cotizacionSeguroNuevo.setFmatfTCatTipoSeguro(new FmatfTCatTipoSeguro(cotizacionSeguro.getIdTipoSeguro()));

			cotizacionSeguroNuevo.setFmatfTCatOrigenSeguro(new FmatfTCatOrigenSeguro(cotizacionSeguro.getIdOrigenSeguro()));
			cotizacionSeguroNuevo.setCatFormaLiquidacion(new CatFormaLiquidacion(cotizacionSeguro.getIdFormaLiquidacion()));

			if (FormaLiquidacion.FINANCIADO.getId().equals(cotizacionSeguro.getIdFormaLiquidacion())) {
				cotizacionSeguroNuevo.setFmatfTTipoFinanciamiento(new FmatfTTipoFinanciamiento(cotizacionSeguro.getIdTipoFinanciamiento()));
			}

			cotizacionSeguroNuevo.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(cotizacionSeguro.getIdTipoBroker()));
			cotizacionSeguroNuevo.setIdCotizacionBroker(cotizacionSeguro.getIdCotizacionBroker());
			
			FmatfTCatAseguradoraBroker aseguradora = null;;
			if(cotizacionSeguro.getAseguradora()!= null && !"".equals(cotizacionSeguro.getAseguradora())){
				if(aseguradoraID!=null)
					aseguradora = identificarCatAseguradora(cotizacionSeguro.getIdTipoBroker(), cotizacionSeguro.getAseguradora(),aseguradoraID);
				else
					aseguradora = identificarCatAseguradora(cotizacionSeguro.getIdTipoBroker(), cotizacionSeguro.getAseguradora());
			}else{
				aseguradora = new FmatfTCatAseguradoraBroker ();
				//tipo broker 3- sin broker, 1 aseguradora otros
				aseguradora.setId(new FmatfTCatAseguradoraBrokerId(3L,1L ));
			}
			
			cotizacionSeguroNuevo.setFmatfTCatAseguradoraBroker(aseguradora);
			cotizacionSeguroNuevo.setNombrePaquete(cotizacionSeguro.getPaquete());

			cotizacionSeguroNuevo.setFechaInicioVigencia(cotizacionSeguro.getFechaInicioVig());
			cotizacionSeguroNuevo.setFechaFinVigencia(cotizacionSeguro.getFechaFinVig());

//			Double iva = impuestosManejador.obtenerIvaAcreditable(idOper, new Date());
			//TODO: Validar factor IVA
			Double iva = 0.16;;

			cotizacionSeguroNuevo.setDerechoPoliza(cotizacionSeguro.getDerechoPoliza());
			
			if(cotizacionSeguro.getIdOrigenSeguro().equals(1L) &&cotizacionSeguro.getIdTipoBroker().equals(4L) ||//Es Murguia y seguro interno 
					!cotizacionSeguro.getIdOrigenSeguro().equals(1L)||												//para cualquier seguro no interno 
					cotizacionSeguro.getIdTipoSeguro().equals(2L)													//Seguro de vida
						){
				if(cotizacionSeguro.getIdTipoSeguro().equals(2L)){
					//Seguro de vida, interno o externo lo calcula igual
					cotizacionSeguroNuevo.setMontoAnual(cotizacionSeguro.getMontoAnual());
					cotizacionSeguroNuevo.setPrimaTotal(cotizacionSeguro.getMontoTotal());
					cotizacionSeguroNuevo.setPrimaNeta(cotizacionSeguro.getMontoTotal() / (1 + iva));
					cotizacionSeguroNuevo.setIva(cotizacionSeguroNuevo.getPrimaNeta()*iva);	
				}else{//seguro auto
					if(cotizacionSeguro.getIdOrigenSeguro().equals(1L)){//para cualquier seguro interno lo toma de la cotizacion del WS
						cotizacionSeguroNuevo.setMontoAnual(cotizacionSeguro.getMontoAnual());
						cotizacionSeguroNuevo.setPrimaTotal(cotizacionSeguro.getMontoTotal());
						cotizacionSeguroNuevo.setPrimaNeta(cotizacionSeguro.getPrimaNeta());
						cotizacionSeguroNuevo.setIva(cotizacionSeguro.getIva());
					}else{
						cotizacionSeguroNuevo.setMontoAnual(cotizacionSeguro.getMontoAnual());//seguro auto externo
						
						cotizacionSeguroNuevo.setPrimaTotal(cotizacionSeguro.getMontoTotal());
						cotizacionSeguroNuevo.setPrimaNeta(null);
						cotizacionSeguroNuevo.setIva(null);
					}
						
				}
					
			}else{//Lorant,  
				cotizacionSeguroNuevo.setMontoAnual(cotizacionSeguro.getMontoAnual());
				cotizacionSeguroNuevo.setPrimaTotal(cotizacionSeguro.getMontoTotal());
				cotizacionSeguroNuevo.setPrimaNeta(cotizacionSeguro.getPrimaNeta());
				
				cotizacionSeguroNuevo.setIva(cotizacionSeguro.getIva());
			}

			cotizacionSeguroNuevo.setFechaCreacion(new Date());
			cotizacionSeguroNuevo.setDescripcion(null);
			guardar(cotizacionSeguroNuevo);
			
			return cotizacionSeguroNuevo;
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al guardar cotizacion del seguro.");
		}
		
	}
	
	/*
	 * 
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.seguros.SegurosService#identificarCatAseguradora(java.lang.Long, java.lang.String)
	 */
	@Override
	public FmatfTCatAseguradoraBroker identificarCatAseguradora(Long idBroker, String descripcionBroker) throws FinanMadridException, ValidationException {
		log.debug("Identificando aseguradora...");
		try {
			FmatfTCatAseguradoraBroker aseguradora = null;
			
			switch(TipoBroker.getById(idBroker)){
				case MAPFRE:
					Long idAseguradora = 2l;				
					aseguradora = (FmatfTCatAseguradoraBroker) findUniqueByProperties(FmatfTCatAseguradoraBroker.class, "id.fmatfTCatTipoBroker.idTipoBroker = ? and  id.fmatfTCatAseguradoras.idAseguradora = ?", idBroker, idAseguradora);
					break;
				case LORANT:
				case MURGUIA:
						aseguradora = (FmatfTCatAseguradoraBroker) findUniqueByProperties(FmatfTCatAseguradoraBroker.class, "id.fmatfTCatTipoBroker.idTipoBroker = ? and  descripcionBroker like ?", idBroker, descripcionBroker);
						break;
				case SIN_BROKER:
					aseguradora = (FmatfTCatAseguradoraBroker) findUniqueByProperties(FmatfTCatAseguradoraBroker.class, "id.fmatfTCatTipoBroker.idTipoBroker = ? and  descripcionBroker like ?", idBroker, descripcionBroker);
					break;
			}
			
			if (aseguradora ==  null) {
				Long idAseguradora = 1l;				
				aseguradora = (FmatfTCatAseguradoraBroker) findUniqueByProperties(FmatfTCatAseguradoraBroker.class, "id.fmatfTCatTipoBroker.idTipoBroker = ? and  id.fmatfTCatAseguradoras.idAseguradora = ?", idBroker, idAseguradora);
			}
			return aseguradora;
			
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al identificar aseguradora");
		}
		
	}
	@Override
	public FmatfTCatAseguradoraBroker identificarCatAseguradora(Long idBroker, String descripcionBroker, Long aseguradoraId) throws FinanMadridException, ValidationException {
		log.debug("Identificando aseguradora...");
		try {
			FmatfTCatAseguradoraBroker aseguradora = null;
			
			switch(TipoBroker.getById(idBroker)){
				case MAPFRE:
					Long idAseguradora = 2l;				
					aseguradora = (FmatfTCatAseguradoraBroker) findUniqueByProperties(FmatfTCatAseguradoraBroker.class, "id.fmatfTCatTipoBroker.idTipoBroker = ? and  id.fmatfTCatAseguradoras.idAseguradora = ?", idBroker, idAseguradora);
					break;
				case LORANT:
				case MURGUIA:
					if(aseguradoraId!=null)
						aseguradora = (FmatfTCatAseguradoraBroker) findUniqueByProperties(FmatfTCatAseguradoraBroker.class, "id.fmatfTCatTipoBroker.idTipoBroker = ? and  idAseguradoraBroker = ?", idBroker, aseguradoraId);
					else
						aseguradora = (FmatfTCatAseguradoraBroker) findUniqueByProperties(FmatfTCatAseguradoraBroker.class, "id.fmatfTCatTipoBroker.idTipoBroker = ? and  descripcionBroker like ?", idBroker, descripcionBroker);
						break;
				case SIN_BROKER:
					aseguradora = (FmatfTCatAseguradoraBroker) findUniqueByProperties(FmatfTCatAseguradoraBroker.class, "id.fmatfTCatTipoBroker.idTipoBroker = ? and  descripcionBroker like ?", idBroker, descripcionBroker);
					break;
			}
			
			if (aseguradora ==  null) {
				Long idAseguradora = 1l;				
				aseguradora = (FmatfTCatAseguradoraBroker) findUniqueByProperties(FmatfTCatAseguradoraBroker.class, "id.fmatfTCatTipoBroker.idTipoBroker = ? and  id.fmatfTCatAseguradoras.idAseguradora = ?", idBroker, idAseguradora);
			}
			return aseguradora;
			
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al identificar aseguradora");
		}
		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.seguros.SegurosService#guardarPolizaSeguro(java.lang.Long)
	 */
	@Override
	public void guardarPolizasSeguros(final Long idProsOper) throws  FinanMadridException, ValidationException {
		log.debug("Guardando poliza Seguro...");
		try {
			SqlFilter filter = new PolizaXSolicitudSqlFilter(idProsOper);
			List<SqlPoliza> polizasList = (List<SqlPoliza>) filterService.findBySqlFilter(filter);
			
			for (SqlPoliza sqlPoliza : polizasList) {
				guardarPolizaSeguro(sqlPoliza);
			}
		} 
		catch (ValidationException e) {
			throw e;
		} 
		catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al guardar polizas seguros");
		}
		
	}
	
	
	public FmatfTPolizaSeguros guardarPolizaSeguro(SqlPoliza sqlPoliza) throws FinanMadridException,ValidationException {
		log.debug("Guardando poliza seguro...");
		try {
			
			if (StringUtils.isBlank(sqlPoliza.getPoliza()) || SiafaConstantes.NO_POLIZA.equals(sqlPoliza.getPoliza()) || SiafaConstantes.CERO_STRING.equals(sqlPoliza.getPoliza())) {
				log.error("Error poliza seguro "+sqlPoliza.getIdOper()+": No se encontro un numero de poliza ");				
				throw new ValidationException("error.validacion", "No se encontro un numero de poliza ");
			}
			
			//FmatfTPolizaSeguros polizaActiva = (FmatfTPolizaSeguros) findUniqueByProperties(FmatfTPolizaSeguros.class, "operaciones.idOper = ? and fmatfTCatTipoSeguro.idTipoSeguro = ? and poliza = ? and fmatfTCatEstatusPoliza.idEstatusPoliza = ? ", sqlPoliza.getIdOper(), sqlPoliza.getIdTipoSeguro() ,sqlPoliza.getPoliza(), EstatusSeguro.ACTIVO.getId());
			
			FmatfTPolizaSeguros polizaActiva = null;
			List<FmatfTPolizaSeguros> fmatfTPolizaSegurosList = (List<FmatfTPolizaSeguros>) findByProperties(FmatfTPolizaSeguros.class, "operaciones.idOper = ? and fmatfTCatTipoSeguro.idTipoSeguro = ? and poliza = ? and fmatfTCatEstatusPoliza.idEstatusPoliza = ? ", sqlPoliza.getIdOper(), sqlPoliza.getIdTipoSeguro() ,sqlPoliza.getPoliza(), EstatusSeguro.ACTIVO.getId());
			if(!fmatfTPolizaSegurosList.isEmpty()) {
				for (FmatfTPolizaSeguros element : fmatfTPolizaSegurosList) {
					polizaActiva = element;
					break;
				}
			}
			
			Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", sqlPoliza.getIdOper());
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				
				System.out.println("no se valida poliza activa");

			}else {
				
				if(polizaActiva != null) {
					if(polizaActiva.getPoliza() != null) {
						if(polizaActiva.getFmatfTCotizacionSeguro() != null) {
							if(polizaActiva.getFmatfTCotizacionSeguro().getFechaFinVigencia() != null) {
								
								if (polizaActiva != null && polizaActiva.getPoliza().equals(sqlPoliza.getPoliza())) {				
									log.error("El numero de poliza "+sqlPoliza.getPoliza()+" YA se encuentra registrado y activo");
									throw new ValidationException("error.validacion", "El numero de poliza "+sqlPoliza.getPoliza()+" YA se encuentra registrado y activo");
								}
								
								if (polizaActiva != null && polizaActiva.getFmatfTCotizacionSeguro().getFechaFinVigencia().after(sqlPoliza.getFechaInicioVig()) ) {
									log.error("La poliza "+polizaActiva.getPoliza()+" actualmente activa vence "+polizaActiva.getFmatfTCotizacionSeguro().getFechaFinVigencia());
									throw new ValidationException("error.validacion", "La poliza "+polizaActiva.getPoliza()+" actualmente activa vence "+polizaActiva.getFmatfTCotizacionSeguro().getFechaFinVigencia());
								}
							}
						}
					}
				}
				

				
			}
			

			
			FmatfTPolizaSeguros polizaSeguros = new FmatfTPolizaSeguros();
			if (TipoBroker.LORANT.getId().equals(sqlPoliza.getIdTipoBroker())) {
				polizaSeguros = new FmatfTPolizaLorant();
			}
			
			polizaSeguros.setFechaCreacion(new Date());
			polizaSeguros.setFechaAplicacion(new Date());				
			polizaSeguros.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(sqlPoliza.getIdTipoBroker()));
			polizaSeguros.setFmatfTCatTipoSeguro(new FmatfTCatTipoSeguro(sqlPoliza.getIdTipoSeguro()));
			polizaSeguros.setFmatfTCatEstatusPoliza(new FmatfTCatEstatusPoliza(EstatusSeguro.ACTIVO.getId()));
			polizaSeguros.setFmatfTCotizacionSeguro(new FmatfTCotizacionSeguro(sqlPoliza.getIdCotizacionSeguro()));
			polizaSeguros.setOperaciones(new Operaciones(sqlPoliza.getIdOper()));
			polizaSeguros.setPoliza(sqlPoliza.getPoliza());
			
			if (TipoBroker.LORANT.getId().equals(sqlPoliza.getIdTipoBroker())) {
				FmatfTPolizaLorant polizaLorant = (FmatfTPolizaLorant) polizaSeguros;
				polizaLorant.setUrlEmision(sqlPoliza.getUrlEmision());
				guardar(polizaLorant);
				return polizaLorant;
				
			} else {
				
				guardar(polizaSeguros);
				return polizaSeguros;
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al guardar polizas seguros");
		}
	}
	
	public FmatfTPolizaSeguros guardarPolizaSeguroRetroactivo(SqlPoliza sqlPoliza) throws FinanMadridException,ValidationException {
		log.debug("Guardando poliza seguro...");
		try {
			
			if (StringUtils.isBlank(sqlPoliza.getPoliza()) || SiafaConstantes.NO_POLIZA.equals(sqlPoliza.getPoliza()) || SiafaConstantes.CERO_STRING.equals(sqlPoliza.getPoliza())) {
				log.error("Error poliza seguro "+sqlPoliza.getIdOper()+": No se encontro un numero de poliza ");				
				throw new ValidationException("error.validacion", "No se encontro un numero de poliza ");
			}
			
			FmatfTPolizaSeguros polizaActiva = null;
			List<FmatfTPolizaSeguros> fmatfTPolizaSegurosList = (List<FmatfTPolizaSeguros>) findByProperties(FmatfTPolizaSeguros.class, "operaciones.idOper = ? and fmatfTCatTipoSeguro.idTipoSeguro = ? and poliza = ? and fmatfTCatEstatusPoliza.idEstatusPoliza = ? ", sqlPoliza.getIdOper(), sqlPoliza.getIdTipoSeguro() ,sqlPoliza.getPoliza(), EstatusSeguro.ACTIVO.getId());
			if(!fmatfTPolizaSegurosList.isEmpty()) {
				for (FmatfTPolizaSeguros element : fmatfTPolizaSegurosList) {
					polizaActiva = element;
					break;
				}
			}
			//FmatfTPolizaSeguros polizaActiva = (FmatfTPolizaSeguros) findUniqueByProperties(FmatfTPolizaSeguros.class, "operaciones.idOper = ? and fmatfTCatTipoSeguro.idTipoSeguro = ? and poliza = ? and fmatfTCatEstatusPoliza.idEstatusPoliza = ? ", sqlPoliza.getIdOper(), sqlPoliza.getIdTipoSeguro() ,sqlPoliza.getPoliza(), EstatusSeguro.ACTIVO.getId());
			
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", sqlPoliza.getIdOper());
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

			if(!TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				
				if(polizaActiva != null) {
					if(polizaActiva.getPoliza() != null) {
						if(polizaActiva.getFmatfTCotizacionSeguro() != null) {
							if(polizaActiva.getFmatfTCotizacionSeguro().getFechaFinVigencia() != null) {
								
									if (polizaActiva != null && polizaActiva.getPoliza().equals(sqlPoliza.getPoliza())) {				
										log.error("El numero de poliza "+sqlPoliza.getPoliza()+" YA se encuentra registrado y activo");
										throw new ValidationException("error.validacion", "El numero de poliza "+sqlPoliza.getPoliza()+" YA se encuentra registrado y activo");
									}
								
								
									if (polizaActiva != null && polizaActiva.getFmatfTCotizacionSeguro().getFechaFinVigencia().after(sqlPoliza.getFechaInicioVig()) ) {
										log.error("La poliza "+polizaActiva.getPoliza()+" actualmente activa vence "+polizaActiva.getFmatfTCotizacionSeguro().getFechaFinVigencia());
										throw new ValidationException("error.validacion", "La poliza "+polizaActiva.getPoliza()+" actualmente activa vence "+polizaActiva.getFmatfTCotizacionSeguro().getFechaFinVigencia());
									
									}
							}
						}
					}
				}

			}
			
			FmatfTPolizaSeguros polizaSeguros = new FmatfTPolizaSeguros();
			if (TipoBroker.LORANT.getId().equals(sqlPoliza.getIdTipoBroker())) {
				polizaSeguros = new FmatfTPolizaLorant();
			}
			
			polizaSeguros.setFechaCreacion(sqlPoliza.getFechaAplicacion());
			polizaSeguros.setFechaAplicacion(sqlPoliza.getFechaAplicacion());				
			polizaSeguros.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(sqlPoliza.getIdTipoBroker()));
			polizaSeguros.setFmatfTCatTipoSeguro(new FmatfTCatTipoSeguro(sqlPoliza.getIdTipoSeguro()));
			polizaSeguros.setFmatfTCatEstatusPoliza(new FmatfTCatEstatusPoliza(EstatusSeguro.ACTIVO.getId()));
			polizaSeguros.setFmatfTCotizacionSeguro(new FmatfTCotizacionSeguro(sqlPoliza.getIdCotizacionSeguro()));
			polizaSeguros.setOperaciones(new Operaciones(sqlPoliza.getIdOper()));
			polizaSeguros.setPoliza(sqlPoliza.getPoliza());
			
			if (TipoBroker.LORANT.getId().equals(sqlPoliza.getIdTipoBroker())) {
				FmatfTPolizaLorant polizaLorant = (FmatfTPolizaLorant) polizaSeguros;
				polizaLorant.setUrlEmision(sqlPoliza.getUrlEmision());
				guardar(polizaLorant);
				return polizaLorant;
				
			} else {
				
				guardar(polizaSeguros);
				return polizaSeguros;
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al guardar polizas seguros");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.seguros.SegurosService#guardarEmisionLorant(java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public void guardarEmisionLorant(Long idProsOper, String polizaAuto, String polizaVida, String urlAuto, String urlVida )throws FinanMadridException{
		try {
			
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones .class, "prospectoOperaciones.idProsOper = ? ",idProsOper );
			operaciones.setPoliza(polizaAuto);
			guardar(operaciones);
		    
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",idProsOper );
		    prospectoOperaciones.setUrlEmisionPolizaAuto(urlAuto);
		    prospectoOperaciones.setUrlEmisionPolizaVida(urlVida);
		    guardar(prospectoOperaciones);
		    
		    VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ",idProsOper);
		    vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion();
		    
		    FmatfTRefPolizas fmatfTRefPolizas = (FmatfTRefPolizas) findUniqueByProperties(FmatfTRefPolizas.class, "id.cotizaciones.idCotizacion = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		    fmatfTRefPolizas.setRefPoliza(polizaVida);
		    guardar(fmatfTRefPolizas);
		   
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardar emisión lorant");		
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.seguros.SegurosService#consultarUltimaPoliza(java.lang.Long, java.lang.Long)
	 */
	@Override
	public SqlPolizaSeguro consultarUltimaPolizaAuto(final Long idOper) throws FinanMadridException {
		try {
			
			SqlFilter sqlFilter = new PolizaSeguroUltimaSqlFilter(idOper);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlPolizaSeguro polizaSeguro = (SqlPolizaSeguro) filterService.getUniqueResultBySqlFilter(sqlFilter);
			
			return polizaSeguro;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar ultima poliza ");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.seguros.SegurosService#consultarPolizaAutoOriginacion(java.lang.Long)
	 */
	@Override
	public SqlPolizaSeguro consultarPolizaAutoOriginacion(final Long idOper) throws FinanMadridException {
		try {
			
			SqlFilter sqlFilter = new PolizaSeguroAutoOriginacionSqlFilter(idOper);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlPolizaSeguro polizaSeguro = (SqlPolizaSeguro) filterService.getUniqueResultBySqlFilter(sqlFilter);
			
			return polizaSeguro;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar poliza orginación");
		}
	}
	
	/*
	 * 
	 */
	@Override
	public String consultarApagarAnualNivelado() throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.SWITCH_ANUAL_NIVELADO);
			return catParametros.getValor();
		} catch (FinanMadridException e) {
			throw new FinanMadridException(e,"error.general", "consultarApagarAnualNivelado");
		}
	}
	
	
	@Override
	public void guardarMensualidadNivelada(Long idProsOper, Double montoSecuenciales, String tipoPoliza, Double montoUnitarioVida,Double montoUnitarioAuto
			, Double montoTotalVida, Double montoTotalAuto, Double montoTotalMenosReciboUnoVida, Double montoTotalMenosReciboUnoAuto,Double derechoPolizaSubsecuentes, Double ivaPolizaSubsecuentes, Double primaNetaPolizaSubsecuentes) throws FinanMadridException{
		try {
			
			if(idProsOper != null) {
				FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);

				if(AperturaConstantes.TipoPolizaCotizador.ANUAL_NIVELADO.getDescripcion().equals(tipoPoliza)) {
					
					if(fmatftMensualidadNivelada != null) {
						fmatftMensualidadNivelada.setMontoSubsecuentes((montoSecuenciales==null?0.0:montoSecuenciales));
						fmatftMensualidadNivelada.setFecha(new Date());
						fmatftMensualidadNivelada.setMontoUnitarioVida((montoUnitarioVida==null?0.0:montoUnitarioVida));
						fmatftMensualidadNivelada.setMontoUnitarioAuto((montoUnitarioAuto==null?0.0:montoUnitarioAuto));
						
						fmatftMensualidadNivelada.setTotalFinanciadoVida(montoTotalVida);
						fmatftMensualidadNivelada.setTotalFinanciadoAuto(montoTotalAuto);
						fmatftMensualidadNivelada.setMontoSinReciboInicialVida(montoTotalMenosReciboUnoVida);
						fmatftMensualidadNivelada.setMontoSinReciboInicialAuto(montoTotalMenosReciboUnoAuto);
						
						fmatftMensualidadNivelada.setDerechoPolizaSubsecuentes(derechoPolizaSubsecuentes);
						fmatftMensualidadNivelada.setIvaPolizaSubsecuentes(ivaPolizaSubsecuentes);
						fmatftMensualidadNivelada.setPrimaNetaPolizaSubsecuentes(primaNetaPolizaSubsecuentes);
						
						
						guardar(fmatftMensualidadNivelada);
					}else {
						FmatftMensualidadNivelada fmatftMensualidadNiveladaNuevo = new FmatftMensualidadNivelada();
						fmatftMensualidadNiveladaNuevo.setMontoSubsecuentes((montoSecuenciales==null?0.0:montoSecuenciales));
						fmatftMensualidadNiveladaNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						fmatftMensualidadNiveladaNuevo.setFecha(new Date());
						fmatftMensualidadNiveladaNuevo.setMontoUnitarioVida((montoUnitarioVida==null?0.0:montoUnitarioVida));
						fmatftMensualidadNiveladaNuevo.setMontoUnitarioAuto((montoUnitarioAuto==null?0.0:montoUnitarioAuto));

						fmatftMensualidadNiveladaNuevo.setTotalFinanciadoVida(montoTotalVida);
						fmatftMensualidadNiveladaNuevo.setTotalFinanciadoAuto(montoTotalAuto);
						fmatftMensualidadNiveladaNuevo.setMontoSinReciboInicialVida(montoTotalMenosReciboUnoVida);
						fmatftMensualidadNiveladaNuevo.setMontoSinReciboInicialAuto(montoTotalMenosReciboUnoAuto);
						
						fmatftMensualidadNiveladaNuevo.setDerechoPolizaSubsecuentes(derechoPolizaSubsecuentes);
						fmatftMensualidadNiveladaNuevo.setIvaPolizaSubsecuentes(ivaPolizaSubsecuentes);
						fmatftMensualidadNiveladaNuevo.setPrimaNetaPolizaSubsecuentes(primaNetaPolizaSubsecuentes);
						
						guardar(fmatftMensualidadNiveladaNuevo);
					}				
				}else {
					if(fmatftMensualidadNivelada != null) {
						eliminar(fmatftMensualidadNivelada);
					}
				}				
				
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "guardarMensualidadNivelada");
		}
	}
	
	
	@Override
	public Boolean validarEdadParaSeguroVida(final Long idProsOper) throws FinanMadridException{
		try {
	Boolean valida = false;
	Double montoCero = 0.0;
	Long edadMeses = SiafaConstantes.CERO_LONG;
	
	VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
	VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
	Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
	VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ", idProsOper);
	ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);

	FmatfTCatSeguroVidaPlazo fmatfTCatSeguroVidaPlazoAnual = (FmatfTCatSeguroVidaPlazo) findUniqueByProperties(FmatfTCatSeguroVidaPlazo.class, "idPlazo = ? ", 12L);
	Double montoVidaAnual = fmatfTCatSeguroVidaPlazoAnual.getPrimaTotal().doubleValue();
	Double montoVidaAnual70Mas = fmatfTCatSeguroVidaPlazoAnual.getPrimaTotal70mas().doubleValue();
	
	FmatfTCatSeguroVidaPlazo fmatfTCatSeguroVidaPlazoMulti24 = (FmatfTCatSeguroVidaPlazo) findUniqueByProperties(FmatfTCatSeguroVidaPlazo.class, "idPlazo = ? ", 24L);
	Double montoVidaMulti24 = fmatfTCatSeguroVidaPlazoMulti24.getPrimaTotal().doubleValue();
	Double montoVidaMulti24mas = fmatfTCatSeguroVidaPlazoMulti24.getPrimaTotal70mas().doubleValue();

	FmatfTCatSeguroVidaPlazo fmatfTCatSeguroVidaPlazoMulti36 = (FmatfTCatSeguroVidaPlazo) findUniqueByProperties(FmatfTCatSeguroVidaPlazo.class, "idPlazo = ? ", 36L);
	Double montoVidaMulti36 = fmatfTCatSeguroVidaPlazoMulti36.getPrimaTotal().doubleValue();
	Double montoVidaMulti36mas = fmatfTCatSeguroVidaPlazoMulti36.getPrimaTotal70mas().doubleValue();
	
	FmatfTCatSeguroVidaPlazo fmatfTCatSeguroVidaPlazoMulti48 = (FmatfTCatSeguroVidaPlazo) findUniqueByProperties(FmatfTCatSeguroVidaPlazo.class, "idPlazo = ? ", 48L);
	Double montoVidaMulti48 = fmatfTCatSeguroVidaPlazoMulti48.getPrimaTotal().doubleValue();
	Double montoVidaMulti48mas = fmatfTCatSeguroVidaPlazoMulti48.getPrimaTotal70mas().doubleValue();
	
	FmatfTCatSeguroVidaPlazo fmatfTCatSeguroVidaPlazoMulti60 = (FmatfTCatSeguroVidaPlazo) findUniqueByProperties(FmatfTCatSeguroVidaPlazo.class, "idPlazo = ? ", 60L);
	Double montoVidaMulti60 = fmatfTCatSeguroVidaPlazoMulti60.getPrimaTotal().doubleValue();
	Double montoVidaMulti60mas = fmatfTCatSeguroVidaPlazoMulti60.getPrimaTotal70mas().doubleValue();
	
	FmatfTCatSeguroVidaPlazo fmatfTCatSeguroVidaPlazoMulti72 = (FmatfTCatSeguroVidaPlazo) findUniqueByProperties(FmatfTCatSeguroVidaPlazo.class, "idPlazo = ? ", 72L);
	Double montoVidaMulti72 = fmatfTCatSeguroVidaPlazoMulti72.getPrimaTotal().doubleValue();
	Double montoVidaMulti72mas = fmatfTCatSeguroVidaPlazoMulti72.getPrimaTotal70mas().doubleValue();
	
	FmatFtCatSegVidaEdad fmatFtCatSegVidaEdad12 = (FmatFtCatSegVidaEdad) findUniqueByProperties(FmatFtCatSegVidaEdad.class, "plazoMax = ? ", 12L);
	Long limiteInferiorMeses = fmatFtCatSegVidaEdad12.getEdadMin()*12L; //840L meses;
	Long limiteSuperiorMeses = ((fmatFtCatSegVidaEdad12.getEdadMaxCot()*12L)); //960L meses;
	
	
	
	Long plazoAnualidadesAdelantados = 0L;
	FmatftAnualesAdelantados fmatftAnualesAdelantados = (FmatftAnualesAdelantados) findUniqueByProperties(FmatftAnualesAdelantados.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
	if(fmatftAnualesAdelantados != null) {
		if(fmatftAnualesAdelantados.getAnualidades() != null) {
			plazoAnualidadesAdelantados = (fmatftAnualesAdelantados.getAnualidades()+1L)*(12L);
		}
	}
	
	if(vwClientesProspecto != null) {
		if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
			Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ? ", vwClientesProspecto.getIdPersona());
			edadMeses = Parser.getMeses(fisicas.getFechaNacimiento());
			
			if(plazoAnualidadesAdelantados > SiafaConstantes.CERO_LONG) {
				  
				  if(plazoAnualidadesAdelantados >= 1L && plazoAnualidadesAdelantados <= 12L ) {
						
						if(edadMeses < limiteInferiorMeses) {
							if(montoVidaAnual.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
							if(montoVidaAnual70Mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}else if(edadMeses >= limiteSuperiorMeses) {
							if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}
					
						}else if(plazoAnualidadesAdelantados >= 13L && plazoAnualidadesAdelantados <= 24L ) {
							if(edadMeses < limiteInferiorMeses) {
								if(montoVidaMulti24.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
									valida = false;
								}else {
									valida = true;
								}
							}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
								if(montoVidaMulti24mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
									valida = false;
								}else {
									valida = true;
								}
							}else if(edadMeses >= limiteSuperiorMeses) {
								if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
									valida = false;
								}else {
									valida = true;
								}
							}
							
						}else if(plazoAnualidadesAdelantados >= 25L && plazoAnualidadesAdelantados <= 36L ) {
							if(edadMeses < limiteInferiorMeses) {
								if(montoVidaMulti36.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
							valida = false;
						}else {
							valida = true;
						}
					}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
						if(montoVidaMulti36mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
							valida = false;
						}else {
							valida = true;
						}
					}else if(edadMeses >= limiteSuperiorMeses) {
						if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
							valida = false;
						}else {
							valida = true;
						}
					}
					
					}else if(plazoAnualidadesAdelantados >= 37L && plazoAnualidadesAdelantados <= 48L ) {
						if(edadMeses < limiteInferiorMeses) {
							if(montoVidaMulti48.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
							if(montoVidaMulti48mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}else if(edadMeses >= limiteSuperiorMeses) {
							if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}
						
					}else if(plazoAnualidadesAdelantados >= 49L && plazoAnualidadesAdelantados <= 60L ) {
						if(edadMeses < limiteInferiorMeses) {
							if(montoVidaMulti60.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
							if(montoVidaMulti60mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}else if(edadMeses >= limiteSuperiorMeses) {
							if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}
					}else if(plazoAnualidadesAdelantados >= 61L && plazoAnualidadesAdelantados <= 72L ) {
						if(edadMeses < limiteInferiorMeses) {
							if(montoVidaMulti72.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
							if(montoVidaMulti72mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}else if(edadMeses >= limiteSuperiorMeses) {
							if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
								valida = false;
							}else {
								valida = true;
							}
						}
			      }
				
			}else if(SiafaConstantes.CERO_LONG.equals(plazoAnualidadesAdelantados)  &&  (TipoPolizaCotizador.ANUAL.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza()) || 
					TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza()))  ) {
				
				if(edadMeses < limiteInferiorMeses) {
					if(montoVidaAnual.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
					if(montoVidaAnual70Mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteSuperiorMeses) {
					if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}
				
				
			}else if(SiafaConstantes.CERO_LONG.equals(plazoAnualidadesAdelantados)  || 
					TipoPolizaCotizador.MULTIANUAL.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())) {
				
				if(cotizaciones.getPlazo() >= 1L && cotizaciones.getPlazo() <= 12L ) {
				
					if(edadMeses < limiteInferiorMeses) {
						if(montoVidaAnual.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
							valida = false;
						}else {
							valida = true;
						}
					}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
						if(montoVidaAnual70Mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
							valida = false;
						}else {
							valida = true;
						}
					}else if(edadMeses >= limiteSuperiorMeses) {
						if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
							valida = false;
						}else {
							valida = true;
						}
					}
				
			}else if(cotizaciones.getPlazo() >= 13L && cotizaciones.getPlazo() <= 24L ) {
				if(edadMeses < limiteInferiorMeses) {
					if(montoVidaMulti24.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
					if(montoVidaMulti24mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteSuperiorMeses) {
					if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}
				
			}else if(cotizaciones.getPlazo() >= 25L && cotizaciones.getPlazo() <= 36L ) {
				if(edadMeses < limiteInferiorMeses) {
					if(montoVidaMulti36.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
					if(montoVidaMulti36mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteSuperiorMeses) {
					if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}
				
			}else if(cotizaciones.getPlazo() >= 37L && cotizaciones.getPlazo() <= 48L ) {
				if(edadMeses < limiteInferiorMeses) {
					if(montoVidaMulti48.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
					if(montoVidaMulti48mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteSuperiorMeses) {
					if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}
				
			}else if(cotizaciones.getPlazo() >= 49L && cotizaciones.getPlazo() <= 60L ) {
				if(edadMeses < limiteInferiorMeses) {
					if(montoVidaMulti60.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
					if(montoVidaMulti60mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteSuperiorMeses) {
					if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}
			}else if(cotizaciones.getPlazo() >= 61L && cotizaciones.getPlazo() <= 72L ) {
				if(edadMeses < limiteInferiorMeses) {
					if(montoVidaMulti72.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
					if(montoVidaMulti72mas.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}else if(edadMeses >= limiteSuperiorMeses) {
					if(montoCero.equals(vwProsAccesoriosFinanciados.getSeguroVida())) {
						valida = false;
					}else {
						valida = true;
					}
				}
			}
		  
		}
		
			
			
	 }
	}
	return valida;
	} catch (FinanMadridException e) {
		throw new FinanMadridException(e,"error.general", "validarEdadParaSeguroVida");
	}
}
	
	
	public void guardarFusionadoFunerarioVidaReestructura(Long idProsOper, Long idProsOperNuevo) throws FinanMadridException{
		try {
			List<FmatfTSeguroAccFusionados> asisList = new ArrayList<FmatfTSeguroAccFusionados>();
			asisList = (List<FmatfTSeguroAccFusionados>) findByProperties(FmatfTSeguroAccFusionados.class, "id.idProsOper = ?", idProsOper);
			if(!asisList.isEmpty()) {
				
				for (FmatfTSeguroAccFusionados element : asisList) {
					FmatfTSeguroAccFusionados fmatfTSeguroAccFusionadosBusqueda =(FmatfTSeguroAccFusionados) findUniqueByProperties(FmatfTSeguroAccFusionados.class, "id.idProsOper = ?", idProsOperNuevo);
					if(fmatfTSeguroAccFusionadosBusqueda == null) {
						FmatfTSeguroAccFusionados fmatfTSeguroAccFusionados = new FmatfTSeguroAccFusionados();
						fmatfTSeguroAccFusionados.setId(new FmatfTSeguroAccFusionadosId());
						fmatfTSeguroAccFusionados.getId().setIdAccesorioFinanciado(AccesoriosFinanciados.FUNERARIOS.getIdAcc());
						fmatfTSeguroAccFusionados.getId().setIdProsOper(idProsOperNuevo);
						fmatfTSeguroAccFusionados.setMontoTotal(element.getMontoTotal());
						guardar(fmatfTSeguroAccFusionados);
						break;						
					}
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "guardarFusionadoFunerarioVidaReestructura");
		}
	}
	
	public void guardarAnualidadesAdelantadas(final Long idProsOper, final Double seguroAuto, final Double seguroVida, final Long anualidad) throws FinanMadridException {
		try {
			FmatftAnualesAdelantados fmatftAnualesAdelantados = (FmatftAnualesAdelantados)findUniqueByProperties(FmatftAnualesAdelantados.class, "prospectoOperaciones.idProsOper = ?", idProsOper);

			if(fmatftAnualesAdelantados != null) {
				fmatftAnualesAdelantados.setAnualidades(anualidad);
				fmatftAnualesAdelantados.setFecha(new Date());
				fmatftAnualesAdelantados.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatftAnualesAdelantados.setSeguroAuto(seguroAuto);
				fmatftAnualesAdelantados.setSeguroVida(seguroVida);
				guardar(fmatftAnualesAdelantados);
			}else {
				FmatftAnualesAdelantados fmatftAnualesAdelantadosNuevo = new FmatftAnualesAdelantados();
				fmatftAnualesAdelantadosNuevo.setAnualidades(anualidad);
				fmatftAnualesAdelantadosNuevo.setFecha(new Date());
				fmatftAnualesAdelantadosNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatftAnualesAdelantadosNuevo.setSeguroAuto(seguroAuto);
				fmatftAnualesAdelantadosNuevo.setSeguroVida(seguroVida);
				guardar(fmatftAnualesAdelantadosNuevo);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","guardarAnualidadesAdelantadas");
		}
	}
	
	public void eliminarAnualidadesAdelantadas(final Long idProsOper) throws FinanMadridException {
		try {
			FmatftAnualesAdelantados fmatftAnualesAdelantados = (FmatftAnualesAdelantados)findUniqueByProperties(FmatftAnualesAdelantados.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
			if(fmatftAnualesAdelantados != null) {
				eliminar(fmatftAnualesAdelantados);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","eliminarAnualidadesAdelantadas");
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setSolicitudesManejador(SolicitudesService solicitudesManejador) {
		this.solicitudesManejador = solicitudesManejador;
	}
	
}
