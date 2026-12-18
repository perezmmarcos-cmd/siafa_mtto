package finanmadrid.dominio.cobros;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.beans.procesos.cobros.CobrosBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.dominio.seguros.ConstantesSeguros;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.procesos.cobros.ConsultaCobrosForm;
import finanmadrid.model.nopersistente.SqlConciliacionCobros;
import finanmadrid.persistencia.ext.dao.DetCobrosExtDAO;
import finanmadrid.persistencia.ext.dao.VwCobrosExtDAO;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobros.CobroAplicadoSqlFilter;
import finanmadrid.persistencia.filters.cobros.CobrosNoAplicadosHqlFilter;
import finanmadrid.persistencia.filters.cobros.ConciliacionCobrosSqlFilter;
import finanmadrid.persistencia.filters.cobros.DatosOperacionCobroHqlFilter;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTipoAplicacionCobro;
import finanmadrid.persistencia.pojo.CatTiposCobro;
import finanmadrid.persistencia.pojo.Cobros;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwCobros;
import finanmadrid.persistencia.pojo.VwRecibosPendientes;
import finanmadrid.persistencia.pojo.cobros.SqlCobroAplicado;
import finanmadrid.persistencia.pojo.cobros.SqlDatosOperacionCobro;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @version 2.0 20140423 - Reingenieria parcial
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ConsultaCobrosManejador extends SiafaManejador implements ConsultaCobrosService {
	
	private static Log log = LogFactory.getLog(ConsultaCobrosManejador.class);
	
	private CargaCobrosService cargaCobrosManejador;
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.ConsultaCobrosService#consultarDatosOperacion(java.lang.Long)
	 */
	@Override
	public SqlDatosOperacionCobro consultarDatosOperacion(final Long idOper) throws FinanMadridException {
		log.debug("Consultando datos operacion para aplicar cobro...");
		try {
			HqlFilter hqlfilter  = new DatosOperacionCobroHqlFilter(idOper);
			hqlfilter.setUniqueOperation(UniqueOperation.single());
			SqlDatosOperacionCobro datosOperacion = (SqlDatosOperacionCobro) filterService.getUniqueResultByHqlFilter(hqlfilter);
			return datosOperacion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar datos operacion para aplicar cobro");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.ConsultaCobrosService#consultarCobrosNoAplicados(finanmadrid.forms.procesos.cobros.ConsultaCobrosForm)
	 */
	@Override
	public List<CobrosBean> consultarCobrosNoAplicados(ConsultaCobrosForm cobros) throws FinanMadridException {
		log.debug("Consultando cobros NO aplicados...");
		try {
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_CONSULTA_COBROS", "CONSULTAR");
			
			HqlFilter hqlfilter = new CobrosNoAplicadosHqlFilter(llenaVwCobrosId(cobros));
			hqlfilter.setSort("dc.referencia, c.fechaCobro",SortDirection.ASCENDENTE);
			List<CobrosBean> lstDatos = (List<CobrosBean>) filterService.findByHqlFilter(hqlfilter);
			tiempo.imprimir();
			return lstDatos;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar cobros no aplicados");
		}
		
	}
	
	private VwCobros llenaVwCobrosId(ConsultaCobrosForm forma) {
		VwCobros vwCobros = new VwCobros();
		
		if (Parser.isCad(forma.getIdDetCobro())) {
			vwCobros.setIdDetCobro(Parser.mkLong(forma.getIdDetCobro()));
		}
		vwCobros.setOperaciones(new Operaciones());
		vwCobros.getOperaciones().setNumeroContrato(forma.getTxtReferencia());
		
		if (forma.getCboBancos() != null) {
			vwCobros.setCatBancos(new CatBancos());
			vwCobros.getCatBancos().setIdBanco(forma.getCboBancos());
		}
			
		vwCobros.setDetCobros(new DetCobros());
		if (forma.getCboTipoAplicacion() != null) {
			vwCobros.getDetCobros().setCatTipoAplicacionCobro(new CatTipoAplicacionCobro());
			vwCobros.getDetCobros().getCatTipoAplicacionCobro().setIdTipoAplicacionCobro(forma.getCboTipoAplicacion());
		}
		vwCobros.getDetCobros().setAplicar(forma.getCboAplicar());
		vwCobros.setCobros(new Cobros());
		
		vwCobros.getCobros().setCatTiposCobro(new CatTiposCobro());
		
		if (forma.getCboTipoArchivo() != null) {			
			vwCobros.getCobros().getCatTiposCobro().setIdTipoCobro(forma.getCboTipoArchivo());
		}				
		vwCobros.getCobros().setArchivo(forma.getTxtArchivo());			
		vwCobros.getCobros().setFechaCobro(Parser.mkDate(forma.getTxtFechaPago()));
		vwCobros.getCobros().setFechaCarga(Parser.mkDate(forma.getTxtFechaPagoFinal()));
				
		return vwCobros;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.AplicacionCobrosService#guardar(finanmadrid.forms.procesos.cobros.ConsultaCobrosForm)
	 */
	@Override	
	public void guardarCobros(ConsultaCobrosForm cobros) throws FinanMadridException {
		log.debug("Actualizando informacion de  cobros... ");
		RegistroTiempos tiempo = new RegistroTiempos("ACTUALIZAR_INFORMACION_COBROS", "ACTUALIZAR");
		try {
			List<CobrosBean> lstDatosNuevo = new ArrayList<CobrosBean>();
			List<CobrosBean> lstDatos = cobros.getOrderList();
			for (CobrosBean cobroBean : lstDatos) {
				DetCobros detCobros = (DetCobros) findById(Parser.mkLong(cobroBean.getIdDetCobro()), DetCobros.class);

				if (cobroBean.getValidar() != null) {
					DetCobros detCobroTipo = cargaCobrosManejador.verificaTipoAplicacion(cobroBean.getReferencia(), detCobros.getImpCobro());
					llenaDetCobros(detCobroTipo.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro(), cobroBean.getReferencia(), detCobroTipo.getAplicar(), detCobros, cobros.getIdUsr());
				} else {
					String aplicar = "N";
					if (Parser.isCad(cobroBean.getAplicar())) {
						aplicar = cobroBean.getAplicar();
					}
					DetCobros detCobros2 = (DetCobros) findById(Parser.mkLong(cobroBean.getIdDetCobro()), DetCobros.class);
					llenaDetCobros(Parser.mkLong(cobroBean.getTipoA()), cobroBean.getReferencia(), aplicar, detCobros2, cobros.getIdUsr());
				}

				guardar(detCobros);
				vaciaDatos(cobroBean, detCobros, cobros, false);
				cobroBean.setModifico(Parametros.MODIFICA_EXITO);
				lstDatosNuevo.add(cobroBean);
			}
			cobros.setOrderList(lstDatosNuevo);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al guardar cobros pendientes por aplicar.");
		}
		tiempo.imprimir();
	}

	private void vaciaDatos(CobrosBean cobroBean, DetCobros detCobro, ConsultaCobrosForm forma, boolean upd) {
		VwCobrosExtDAO vwCobrosExtDAO = new VwCobrosExtDAO();	
		forma.setIdDetCobro(detCobro.getIdDetCobro().toString());
		List<VwCobros> lstDatos = vwCobrosExtDAO.consulta(llenaVwCobrosId(forma));
		if (lstDatos != null && lstDatos.size() > 0 ) {
			VwCobros vwCobros = (VwCobros) lstDatos.get(0);
			cobroBean = vaciaDatosConsulta(cobroBean, vwCobros);
		}
	}
	
	private DetCobros llenaDetCobros(Long tipoAplicacion, String referencia, String aplicar, DetCobros detCobros, Long idUsr) {
		try {
			
			detCobros.setAudFecha(new Date());
			detCobros.setAudUsuario(idUsr);
//			CatTipoAplicacionCobroExtDAO ctacDAO = new CatTipoAplicacionCobroExtDAO();
			detCobros.setCatTipoAplicacionCobro((CatTipoAplicacionCobro)findById(tipoAplicacion, CatTipoAplicacionCobro.class));
			
			if(Parser.isCad(referencia)) {			
				detCobros.setReferencia(referencia);
			} else {
				detCobros.setReferencia("0");
			}
			
			detCobros.setAplicar(aplicar);	
			return detCobros;
		} catch (Exception e) {
			return null;
		}		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.AplicacionCobrosService#verificaBancoTipoArchivo(finanmadrid.forms.procesos.cobros.ConsultaCobrosForm)
	 */
	@Override
	public boolean verificaBancoTipoArchivo(Long cboBancos) throws FinanMadridException {
		try{
			return (Parametros.BANAMEX.equals(cboBancos) || Parametros.SCOTIA.equals(cboBancos));	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al verificar el tipo de banco");
		}
	}
	
	/**
	 * llenar los datos del bean de presentacion segun el objeto persistente 
	 * @param cobrosBean
	 * @param vwCobros
	 * @return
	 */
	private CobrosBean vaciaDatosConsulta(CobrosBean cobrosBean, VwCobros vwCobros) {
		cobrosBean.setImpagados(0);
		cobrosBean.setLiquidaAplica("display:none;");
		cobrosBean.setStatus("");
		try {
			cobrosBean.setIdDetCobro(vwCobros.getDetCobros().getIdDetCobro().toString());
			cobrosBean.setReferencia(vwCobros.getDetCobros().getReferencia());
			cobrosBean.setTipoA(vwCobros.getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().toString());
			cobrosBean.setAplicar(vwCobros.getDetCobros().getAplicar());
			cobrosBean.setImpPagoF(Str.toMoneda(vwCobros.getDetCobros().getImpCobro()));
			cobrosBean.setImpPago(vwCobros.getDetCobros().getImpCobro());
			
			cobrosBean.setIdTipoAplicacion(vwCobros.getCobros().getCatTiposCobro().getIdTipoCobro());
			cobrosBean.setFechaPago(Parser.shDate(vwCobros.getCobros().getFechaCobro()));
			
			if (vwCobros !=null && vwCobros.getOperaciones()!= null && vwCobros.getOperaciones().getProspectoOperaciones()!=null &&
					vwCobros.getOperaciones().getProspectoOperaciones().getCatStatusOperacion()!=null){
				cobrosBean.setStatus(vwCobros.getOperaciones().getProspectoOperaciones().getCatStatusOperacion().getDescripcion());
			}
			
			
			if(vwCobros.getOperaciones() != null) {
				cobrosBean.setContrato(vwCobros.getOperaciones().getNumeroContrato());
				cobrosBean.setIdOper(vwCobros.getOperaciones().getIdOper().toString());
				cobrosBean.setIdProsOper(vwCobros.getOperaciones().getProspectoOperaciones().getIdProsOper().toString());
				cobrosBean.setDetalleCobros("Detalle");
				cobrosBean.setImpMesualidadF(Str.toMoneda(vwCobros.getOperaciones().getMensualidad()));
				getImpagados(cobrosBean,vwCobros.getOperaciones().getIdOper());
			}
			if(cobrosBean.getTipoA().equals("4") || cobrosBean.getTipoA().equals("5") || cobrosBean.getTipoA().equals("6")) {
				cobrosBean.setLiquidaAplica("display:block;");
			} 
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}		
		return cobrosBean;
	}
	
	
	private CobrosBean vaciaDatosConsulta(CobrosBean cobrosBean) {
//		cobrosBean.setImpagados(0);
		
//		cobrosBean.setStatus("");
		try {
//			cobrosBean.setIdDetCobro(vwCobros.getDetCobros().getIdDetCobro().toString());
//			cobrosBean.setReferencia(vwCobros.getDetCobros().getReferencia());
//			cobrosBean.setTipoA(vwCobros.getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().toString());
//			cobrosBean.setAplicar(vwCobros.getDetCobros().getAplicar());
//			cobrosBean.setImpPagoF(Str.toMoneda(vwCobros.getDetCobros().getImpCobro()));
//			cobrosBean.setImpPago(vwCobros.getDetCobros().getImpCobro());
//			
//			cobrosBean.setIdTipoAplicacion(vwCobros.getCobros().getCatTiposCobro().getIdTipoCobro());
//			cobrosBean.setFechaPago(Parser.shDate(vwCobros.getCobros().getFechaCobro()));
//			
//			if (vwCobros !=null && vwCobros.getOperaciones()!= null && vwCobros.getOperaciones().getProspectoOperaciones()!=null &&
//					vwCobros.getOperaciones().getProspectoOperaciones().getCatStatusOperacion()!=null){
//				cobrosBean.setStatus(vwCobros.getOperaciones().getProspectoOperaciones().getCatStatusOperacion().getDescripcion());
//			}
			
			
//			if(vwCobros.getOperaciones() != null) {
//				cobrosBean.setContrato(vwCobros.getOperaciones().getNumeroContrato());
//				cobrosBean.setIdOper(vwCobros.getOperaciones().getIdOper().toString());
//				cobrosBean.setIdProsOper(vwCobros.getOperaciones().getProspectoOperaciones().getIdProsOper().toString());
//				cobrosBean.setDetalleCobros("Detalle");
//				cobrosBean.setImpMesualidadF(Str.toMoneda(vwCobros.getOperaciones().getMensualidad()));
//				getImpagados(cobrosBean,vwCobros.getOperaciones().getIdOper());
//			}
//			if (StringUtils.isNotBlank(cobrosBean.getIdOper())) {
//				getImpagados(cobrosBean,Long.valueOf(cobrosBean.getIdOper()));
//			}
			
			cobrosBean.setLiquidaAplica("display:none;");
			if(cobrosBean.getTipoA().equals("4") || cobrosBean.getTipoA().equals("5") || cobrosBean.getTipoA().equals("6")) {
				cobrosBean.setLiquidaAplica("display:block;");
			} 
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}		
		return cobrosBean;
	}
	
	private void getImpagados(CobrosBean bean,Long idOper) {
		List<VwRecibosPendientes> list=(List<VwRecibosPendientes>) findByProperties(VwRecibosPendientes.class, "id.operaciones.idOper=?", idOper);
		int i=0;
		for(VwRecibosPendientes vwRecibosPendientes:list) {
			i++;
			bean.setImpagados(i);
			bean.setMontoImpagado(bean.getImpagados()+vwRecibosPendientes.getSaldoInteres()+vwRecibosPendientes.getSaldoInteres()+vwRecibosPendientes.getSaldoAmortiza());
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.AplicacionCobrosService#consultarConteoCobrosPorAplicar(java.util.Date)
	 */
	@Override
	public Long consultarConteoCobrosPorAplicar(Date dt) throws FinanMadridException {
		try {
			DetCobrosExtDAO detCobrosDAO = new DetCobrosExtDAO();
			return detCobrosDAO.consultarConteoCobrosPorAplicar(dt);	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e.getMessage());
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.AplicacionCobrosService#consultarConteoCobrosAplicados(java.util.Date)
	 */
	@Override
	public List<SqlConciliacionCobros> consultarConteoCobrosAplicados(final Date fecha) throws FinanMadridException{
		try {
			
			SqlFilter sqlfilter = new ConciliacionCobrosSqlFilter(fecha);
			return (List<SqlConciliacionCobros>) filterService.findBySqlFilter(sqlfilter);

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e.getMessage());
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.ConsultaCobrosService#consultarCobrosAplicados(java.lang.Long)
	 */
	@Override
	public List<SqlCobroAplicado> consultarCobrosAplicados(final Long idDetCobro) throws FinanMadridException {
		log.debug("Consultado cobros aplicados...");
		try {
			SqlFilter filter = new CobroAplicadoSqlFilter(idDetCobro);	
			List<SqlCobroAplicado> cobrosAplicadoList = (List<SqlCobroAplicado>) filterService.findBySqlFilter(filter);
			return cobrosAplicadoList;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar cobros aplicados");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.ConsultaCobrosService#guardarCandadoTerminoAplicacionCobros()
	 */
	public void guardarCandadoTerminoAplicacionCobros() throws ValidationException, FinanMadridException {
		try {
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.INDICADOR_TERMINO_COBROS_APLICADOS );
			if(catParametros != null){
				catParametros.setValor("INACTIVO");
				guardar(catParametros);
			}

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al validar guardarCandadoTerminoAplicacionCobros");
		}
	}
	
	
	public void guardarIndicadorCierreActivoParaRenovaciones() throws FinanMadridException {
		try{
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.INDICADOR_CIERRE_ACTIVO_PARA_RENOVACIONES );
			if(catParametros != null){
				
				if("INACTIVO".equals(catParametros.getValor())){
					catParametros.setValor("ACTIVO");
					guardar(catParametros);
					
				}else if("ACTIVO".equals(catParametros.getValor())){
					catParametros.setValor("INACTIVO");
					guardar(catParametros);
					
				}
				
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e.getMessage());
		}
	}
	
	public void setCargaCobrosManejador(CargaCobrosService cargaCobrosManejador) {
		this.cargaCobrosManejador = cargaCobrosManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
