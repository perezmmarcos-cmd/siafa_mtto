package finanmadrid.dominio.consultas;
import hildebrando.framework.util.Fechas;
import hildebrando.framework.util.FormatNumber;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.HibernateSessionFactory;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.consulta.ConsultaDetalleBean;
import finanmadrid.beans.consulta.Detallable;
import finanmadrid.comun.dominio.decora.AmortizaDeco;
import finanmadrid.comun.dominio.decora.DetalleDeco;
import finanmadrid.comun.dominio.decora.DomDeco;
import finanmadrid.comun.dominio.decora.DomiciliadoDeco;
import finanmadrid.comun.dominio.decora.TelDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.dominio.cat.Cat2015Service;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.consulta.ConsultaDetalleForm;
import finanmadrid.persistencia.DAO.VwMontoFinanciadoDAO;
import finanmadrid.persistencia.ext.dao.AmortizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.DetCobrosExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.RelComisionistaOperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.SaldosImpagadosExtDAO;
import finanmadrid.persistencia.ext.dao.SqlCobrosExtDAO;
import finanmadrid.persistencia.ext.dao.TelefonosExtDAO;
import finanmadrid.persistencia.ext.dao.VwIncidenciasExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.ext.dao.VwProspectosDomicilioExtDAO;
import finanmadrid.persistencia.ext.pojo.ResidenciaMovtosCotizacionExt;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.SqlFilterProperties;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;
import finanmadrid.persistencia.servicios.FilterService;

public class ConsultaDetalleManejador extends OperacionesManejador implements DetalleService {
	private static final Log log = LogFactory.getLog(ConsultaDetalleManejador.class);

	private FilterService filterService; 
	private Cat2015Service catManejador;
	private transient static AmortizacionesExtDAO adao = new AmortizacionesExtDAO();
	private transient static DetCobrosExtDAO detCobrosExtDAO = new DetCobrosExtDAO();
	private transient static VwProspectosDomicilioExtDAO vwProspectosDomicilioExtDAO = new VwProspectosDomicilioExtDAO();
	private transient static VwIncidenciasExtDAO vwIncidenciasExtDAO = new VwIncidenciasExtDAO();
	private transient static VwMontoFinanciadoDAO vwMontoFinanciadoExtDAO = new VwMontoFinanciadoDAO();
	private transient static RelComisionistaOperacionesExtDAO relComisionistaOperacionesExtDAO = new RelComisionistaOperacionesExtDAO();
	private transient static SaldosImpagadosExtDAO sidao = new SaldosImpagadosExtDAO();
	private transient static VwProsVehiculoCotizacionExtDAO vwProsVehiculoCotizacionDAO = new VwProsVehiculoCotizacionExtDAO();
	private transient static TelefonosExtDAO tdao = new TelefonosExtDAO();
	private transient static SqlCobrosExtDAO cdao = new SqlCobrosExtDAO();
	private transient static OperacionesExtDAO opdao = new OperacionesExtDAO();
	
	
	private Long worstCollect(Operaciones oper) throws FinanMadridException
	{
		SqlFilterProperties filter = new SqlFilterProperties(
				null,
				SourceSqlParameters.cobranzaRDAO, 
				"worstCobra");
		filter.addRequiredParameter("oper", oper.getIdOper());
		filter.setUniqueOperation(UniqueOperation.single());
		BigDecimal mxImpa = (BigDecimal) filterService.getUniqueResultBySqlFilter(filter);
		if(mxImpa != null)
		{
			return mxImpa.longValue();
		}
		return null;
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.DetalleService#mkBean(java.lang.Long, finanmadrid.beans.activacion.OperacionBean, finanmadrid.beans.consulta.ConsultaDetalleBean)
	 */
	public void mkBean(Long idProsOper, OperacionBean oper, ConsultaDetalleBean bean)
	{
		if(idProsOper == null)
			return;
		try {
			HibernateSessionFactory.getSession().flush();
			HibernateSessionFactory.getSession().clear();
			
			bean.setVwMontoFinanciado(vwMontoFinanciadoExtDAO.findById(idProsOper));
			bean.setTels(tdao.findAllTels(idProsOper));
			mkOpera(oper, idProsOper);
			bean.setPeorCartera(worstCollect(oper.getOperDB()));
			bean.setDetalleCobros(cdao.findDetById(oper.getOperDB().getIdOper()));
			bean.setSaldos(adao.findSaldosById(oper.getOperDB().getIdOper()));
			
			if (oper.getSol() != null) {
				bean.setMail(oper.getSol().getEMail());
			}
			
			bean.setDoms(new ArrayList<Domicilios>());
			for (VwProspectosDomicilio dom : vwProspectosDomicilioExtDAO.findBy(idProsOper)) {
				bean.getDoms().add(dom.getId().getDomicilios());
			}
			
			bean.setLstResidenciaMovtosCotizacion(new ArrayList<ResidenciaMovtosCotizacion>());
			for (ResidenciaMovtosCotizacionExt mvtx : oper.getSol().getOperBean().getAccs()) {
				bean.getLstResidenciaMovtosCotizacion().add(mvtx.getRsMovtoCot());
			}

			bean.setSaldosImpagados(sidao.findByIdAllSts(oper.getOperDB().getIdOper()));
			if (bean.getSaldosImpagados() != null) {
				AmortizacionesId id = new AmortizacionesId();
				id.setOperaciones(bean.getSaldosImpagados().getOperaciones());
				id.setNumeroRecibo(bean.getSaldosImpagados().getNumReciboRia().longValue());
				bean.setUltImpagado(AmortizaDeco.getExige(adao.findById(id)));
			}
			
			if (oper.getOperDB() != null && Parser.isCad(oper.getOperDB().getReferenciaUnica())) {
				bean.setNumeroCobros(detCobrosExtDAO.cobrosRegistrados(oper.getOperDB().getReferenciaUnica()));
			}

			if (oper.getSol().getOperBean().getCot() != null && oper.getSol().getOperBean().getCot().getCot() != null && oper.getSol().getOperBean().getCot().getCot().getValorVehiculo() != null) {
				bean.setPorcentaje(oper.getMontoAcc(AccesoriosFinanciados.AUTO) / oper.getSol().getOperBean().getCot().getCot().getValorVehiculo() * 100);
			}
			
			bean.setIncidencias(vwIncidenciasExtDAO.incidenciasCount(oper.getOperDB().getIdOper()).longValue());
			bean.setPlazoActual(adao.findNumPlazAct(oper.getOperDB().getIdOper()));
			bean.setMensualActual(adao.findMensAct(oper.getOperDB().getIdOper()));
			bean.setFinContraActual(adao.findFinContAct(oper.getOperDB().getIdOper()));
			//bean.setFinContraInicio(adao.findFinContIni(oper.getOperDB().getProspectoOperaciones().getIdProsOper()));
			bean.setCampana(vwProsVehiculoCotizacionDAO.extracCamp(oper.getOperDB().getProspectoOperaciones().getIdProsOper()));
			bean.setComCedida(mkComision(relComisionistaOperacionesExtDAO.asignadoOper(oper.getOperDB().getIdOper(), 0L), oper.getOperDB()));
			AmortizacionManejador handler = new AmortizacionManejador();
//			handler.setCatalogaError(catError);
//			handler.setCatMensaje(catMensaje);
			List<SqlAmortizaciones> amortiza = handler.findAmortizaOper(oper.getOperDB().getIdOper());
//			bean.setCat(catManejador.mkCatOp(bean.getMontoFinanciado(), amortiza, oper.getOperDB().getIdOper()));
//			double cat = catManejador.mkCatOp(oper.getOperDB().getIdOper());
			double cat = catManejador.mkCatOpGenerico(oper.getOperDB().getIdOper());
			cat = FormatNumber.porcentaje(cat, 1);
			bean.setCat(cat);
			bean.setRecPagados(handler.pagosAmortiza(amortiza));
 
		} catch (Exception e) {
			catalogaSiafaErrorParam(e);
			e.printStackTrace();
		}
	}
	
	
	/**
	 * Comision Cedida
	 * @param comCedida
	 * @param oper
	 * @return
	 */
	private Double mkComision(Double comCedida, Operaciones oper)
	{
		if(comCedida != null)
		{
			return comCedida;
		}
		if(oper != null && oper.getComisionCedida() != null)
		{
			return oper.getComisionCedida();
		}
		return 0d;				
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.DetalleService#cargar(java.lang.Object)
	 */
	public void cargar(Object obj) 
	{
		ConsultaDetalleForm forma = (ConsultaDetalleForm) obj;
		/*
		 * @author gerflore
		 * @since 06/12/2012
		 * PRESENTAR SI ES EXENTO DE IVA
		 */
		try{
		VwProsVehiculoCotizacion cot = vwProsVehiculoCotizacionDAO.findByPOper(Parser.mkLong(forma.getIdProsOper()));
		if(Long.valueOf(5).equals(cot.getCotizaciones().getCatIva().getCveIva())){
			forma.setExento("SI"); //EXENTO
		}else{
			forma.setExento("NO"); //NO EXENTO
		}
		}catch (Exception e) {
			log.debug( "Falta Cotizacion para esta Operacion...");
		}
		/* ****** */
		String tipoCartera = "";
		tipoCartera = opdao.obtenerTipoPersonaXoperacion(Parser.mkLong(forma.getIdProsOper()));
		if(tipoCartera!= null){
			forma.setTipoCartera(tipoCartera);
		}

		//obtener fecha de vencimiento poliza de auto
		Operaciones operaciones = new Operaciones();
		String fechaVencimientoPoliza = "";
		operaciones = opdao.obtenerInformacionXsolicitud(Parser.mkLong(forma.getIdProsOper()));
		if(operaciones != null){
			if(operaciones.getFechaVencimientoPoliza() != null){
				if(!"".equals(operaciones.getFechaVencimientoPoliza())){
					fechaVencimientoPoliza = Parser.shDate(operaciones.getFechaVencimientoPoliza());
				}
				
			}
		}
		forma.setFechaVencimientoPoliza(fechaVencimientoPoliza);
		
		mkBean(Parser.mkLong(forma.getIdProsOper()),forma);
		llenaDatos(forma);
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.DetalleService#mkBean(java.lang.Long, finanmadrid.beans.consulta.Detallable)
	 */
	public void mkBean(Long idProsOper, Detallable bean)
	{
		if(bean.getDetail() == null)
			bean.setDetail(new ConsultaDetalleBean());
		if(bean.getOpera() == null)
			bean.setOpera(new OperacionBean());
		if(idProsOper == null)
			return;
		mkBean(idProsOper, bean.getOpera(), bean.getDetail());
	}
	/**
	 * informacion de la solicitud y la operacion
	 * @param forma
	 * @param oper
	 */
	private void llenaDatosOpera(ConsultaDetalleForm forma, OperacionBean opera) 
	{
		if(opera == null)
			return;
		forma.setTp(opera.getTPerson() == "S" ? 1L : 2L);
		forma.setTxtProveedor(opera.getAgencia());
		forma.setTxtNombre(opera.getTitular());
		forma.setTxtPrescriptor(opera.getNamePres());
		forma.setFactura(opera == null || opera.getSol() == null || opera.getSol().getOperBean() == null ? 
			"" : 
			opera.getSol().getOperBean().getFacturado());
	    if(opera.getOperDB() != null )
		{
			forma.setTxtContrato(opera.getOperDB().getNumeroContrato());
			forma.setTxtFechaAct(Fechas.strFormateaFechaC(opera.getOperDB().getFechaActivacion()));
			forma.setTxtRFC(opera.getOperDB().getProspectoOperaciones().getRfc());
			forma.setTxtStatus(opera.getOperDB().getProspectoOperaciones().getCatStatusOperacion().getDescripcion());
			if(opera.getOperDB().getReferenciaUnica() != null)
				forma.setTxtReferencia(opera.getOperDB().getReferenciaUnica());
		}
		forma.setTxtMensIni(Parser.toFmtMoneda(DetalleDeco.getMensualContrato(opera)));
		forma.setTxtTasa(DetalleDeco.getTasa(opera) + "");
		forma.setTxtTarifa(DetalleDeco.getTarifa(opera));
		forma.setTxtPlazo(DetalleDeco.getPlazo(opera) + "");
		Cotizaciones cotiza = DetalleDeco.getCotizacion(opera);
		if (opera.getSol().getOperBean().getCot().getCot()!= null)
		{
			forma.setTxtFormapago(DomiciliadoDeco.formaPago(cotiza));
	    	forma.setTxtCuenta(DomiciliadoDeco.getNumCuenta(cotiza));
			forma.setTxtBanco(DomiciliadoDeco.getBank(cotiza));
			forma.setTxtTerminoc(Fechas.strFormateaFechaC((cotiza.getFechaFin())));
			forma.setTxtFechaF(Fechas.strFormateaFechaC(cotiza.getFechaInicio()));			    
		}
		
	    if(opera.getSol().getOperBean() != null )
	    {
			if (opera.getSol().getOperBean().getVehi().getVehi()!= null && opera.getSol().getOperBean().getVehi().getVehi().getCatModelos() != null)
			{
				forma.setTxtModelo(opera.getSol().getOperBean().getVehi().getVehi().getCatModelos().getDescripcion());
				forma.setTxtMarca(opera.getSol().getOperBean().getVehi().getVehi().getCatModelos().getId().getCatMarcas().getDescripcion());
			    forma.setTxtYear(opera.getSol().getOperBean().getVehi().getVehi().getCatModelos().getId().getAnio() + "");				
				forma.setTxtPvehiculo(Parser.toFmtMoneda(opera.getSol().getOperBean().getCot().getCot().getValorVehiculo()));
			}
	    }
	}
	
	/**
	 * informacion del comportamiento de la operacion
	 * @param forma
	 * @param bean
	 */
	private void llenaDatosDetalle(ConsultaDetalleForm forma, ConsultaDetalleBean bean) 
	{
		if(bean == null)
			return;
		forma.setTxtNumPagos(bean.getNumeroCobros() + "");
	    forma.setTxtPfinanciado(Parser.round(bean.getPorcentaje())+ "");

		forma.setTxtMactual(Parser.toMoneda(DetalleDeco.getMensualVigente(bean)));
		forma.setTelefonos(bean.getTels());
		forma.setTxtIncidencias(bean.getIncidencias() + "");
		forma.setTxtPlazoAct(bean.getPlazoActual() + "");
		forma.setTxtFechaini(bean.getSdtUltImpagado());   
		forma.setTxtFinContAct(bean.getSdtFinContraActual());
		forma.setTxtFinContIni(Fechas.strFormateaFechaC(bean.getFinContraInicio()));
		forma.setTxtCampana(bean.getCampana());
		forma.setTxtImpImpag(Parser.toFmtMoneda(Double.parseDouble("0")));
		if(bean.getSaldosImpagados() != null)
		{
			if(bean.getSaldosImpagados().getSaldosImpagados() != null)
				forma.setTxtImpImpag(Parser.toFmtMoneda(bean.getSaldosImpagados().getSaldosImpagados().doubleValue()));
			if(bean.getSaldosImpagados().getRecibosImpagados() != null)
				forma.setTxtNumImpag(bean.getSaldosImpagados().getRecibosImpagados() + "");
		}
		
		forma.setTxtPagosReali(bean.getRecPagados() + "");
		forma.setTxtComiCedida(Parser.toFmtMoneda(bean.getComCedida()));
		forma.setMail(bean.getMail());

	    if (bean.getSaldosImpagados()!= null)
	    {
	    	forma.setTxtCimpagadas(bean.getSaldosImpagados().getRecibosImpagados().toString());
		    forma.setTxtIimpagado(Parser.toFmtMoneda(bean.getSaldosImpagados().getSaldosImpagados().doubleValue()));
	    }
	        	
    	if (bean.getDetalleCobros()!=null)
	    {
	    	forma.setTxtPagosrealizados(Parser.toFmtMoneda(bean.getDetalleCobros().getAmortizado()!=null ? bean.getDetalleCobros().getAmortizado() : 0 ));
	    }
    	if (bean.getSaldos() != null)
	    {
    		forma.setTxtInsoluto(Parser.toFmtMoneda((bean.getSaldos().getSaldoInsoluto())));
	    	forma.setTxtVencido(Parser.toFmtMoneda(bean.getSaldos().getVencido()));
	    	forma.setTxtPendiente(Parser.toFmtMoneda(bean.getSaldos().getPendiente()));
	    	forma.setTxtNoDevengado(Parser.toFmtMoneda(bean.getSaldos().getNoDevengado()));
	    }
	    forma.setTxtTotalfinancear(bean.getMndMontoFinanciado());
	    
	    int cuentaTels=0;
	    for(Telefonos tel : bean.getTels())
		{
			++cuentaTels;
			forma.setTxtTel1(forma.getTxtTel1() + TelDeco.getTelAllData(tel) );
			if(cuentaTels < bean.getTels().size())
				forma.setTxtTel1(forma.getTxtTel1() + ",   " );
			
		}

	    for(Domicilios dom : bean.getDoms())
		{
	    	forma.setTxtDireccion(DomDeco.getDomAll(dom));
			forma.setIdDomicilio(dom.getIdDomicilio() + "");
			forma.setCalle(dom.getCalle());
			forma.setExterior(dom.getNumeroExt());
			forma.setInterio(dom.getNumeroInt());
			forma.setCp(dom.getCp());
			break;
		}
		if(bean.getPeorCartera() != null)
		{
			forma.setPeorCartera(bean.getPeorCartera() +" impagados");
		}

		forma.setTxtCAT(bean.getCat() + " % sin IVA");		
	}
	
	private void llenaDatos(ConsultaDetalleForm forma) 
	{
		forma.setTxtPagosReali("");
	    forma.setTxtTel1("");
    	forma.setTxtVencido("0");
		forma.setTxtNumImpag("0");
	    forma.setTxtInsoluto("0");
    	forma.setTxtPagosrealizados("0");
	    llenaDatosOpera(forma, forma.getOpera());
	    llenaDatosDetalle(forma, forma.getDetail());
	}

	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setCatManejador(Cat2015Service catManejador) {
		this.catManejador = catManejador;
	}	

}


