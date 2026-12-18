package finanmadrid.dominio.procesos.cobros;

import hildebrando.framework.util.Fechas;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.consulta.ConsultaDetalleBean;
import finanmadrid.beans.consulta.Detallable;
import finanmadrid.beans.procesos.cobros.CalculaMoratoriosBean;
import finanmadrid.beans.procesos.cobros.LstImpable;
import finanmadrid.beans.procesos.cobros.MoratorioBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.decora.AmortizaDeco;
import finanmadrid.comun.dominio.decora.AmortizaDeco.TpMora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.amortizador.MoratoriosManejador;
import finanmadrid.dominio.consultas.DetalleService;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.dominio.reportes.cobranza.CobrosMoratoriosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.procesos.cobros.CalculaMoratoriosForm;
import finanmadrid.persistencia.ext.dao.AmortizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.CatTarifasExtDAO;
import finanmadrid.persistencia.ext.dao.DetCobrosExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.SqlPendientesExtDAO;
import finanmadrid.persistencia.pojo.CatTiposPenalizacion;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.SqlPendientes;

@SuppressWarnings("unchecked")
public class MoraManejador extends Manejador implements MoratorioService{	
	private DetalleService detalleManejador;
	private SiafaDAO sdao;
	private CobrosMoratoriosService cobrosMoratoriosManejador;
	
	protected transient final AmortizacionesExtDAO adao = new AmortizacionesExtDAO();
	private transient final OperacionesExtDAO odao = new OperacionesExtDAO();
	
	public void guardar(ValueObject obj) throws FinanMadridException
	{
		guardarMoratorios(obj);
	}
	private void guardarMoratorios(Object obj) throws FinanMadridException
	{
		CalculaMoratoriosForm bean = (CalculaMoratoriosForm)obj;
		if(bean.getMora() == null)
			bean.setMora(new MoratorioBean());
		bean.getMora().setPenas(new ArrayList<Penalizaciones>());
		Long idOper = bean.getIdOper();
		List <CalculaMoratoriosBean> beans = bean.getOrderList();
		String recibos = "";
		for (CalculaMoratoriosBean calculaMoratoriosBean : beans){
			if(bean.getNumeroReciboParametro().toString().equals(calculaMoratoriosBean.getNumeroRecibo())){
			
				if (Parser.mkDouble(Fechas.strQuitaComas(calculaMoratoriosBean.getDescMoratorios())) - Parser.mkDouble(calculaMoratoriosBean.getMoraPagada()) < 0){
					recibos += " " + calculaMoratoriosBean.getNumeroRecibo();
					catalogaSiafaErrorParam(new FinanMadridException(), "msgErr.mora.importe", recibos);
				} else {
					Double desMoratorios = Double.valueOf(Fechas.strQuitaComas(calculaMoratoriosBean.getDescMoratorios()));
					if(desMoratorios < 0)
						continue;
					Double moratorios = Parser.round(desMoratorios / (1 + OperacionesManejador.getIva(idOper,null,null,null)));
					Double ivaMoratorios = moratorios * OperacionesManejador.getIva(idOper,null,null,null);
					Long recibo = Parser.mkLong(calculaMoratoriosBean.getNumeroRecibo());
					if(recibo == null)
						continue;
					Penalizaciones penalizacion = mkPenalizacion(idOper, recibo, Parametros.MORATORIOS, desMoratorios);
					if (penalizacion == null){
						continue;
					}
					penalizacion.setAudFecha(new Date());
					penalizacion.setAudUsuario(bean.getIdUsr());
					penalizacion.setImporte(moratorios);
					penalizacion.setIva(ivaMoratorios);
					penalizacion.setImporteAnterior(new Double("0"));
					penalizacion.setFechaVigencia(new Date());
					penalizacion.setAux1(recibo);
					
	//				PenalizacionesManejador.llenaPenalizacion(penalizacion , bean.getIdUsr(), moratorios, ivaMoratorios, recibo);
					bean.getMora().getPenas().add(penalizacion);
				}		
		}
		}
		storePenasDB(bean);
	}

	private void storePenasDB(CalculaMoratoriosForm bean) 
	{
		//HibernateSessionFactory.getSession().flush();
		//Session session = HibernateSessionFactory.getSession();
		//Transaction tx = null;
	
		for(Penalizaciones pena : bean.getMora().getPenas())
		{
/*			try 
			{
				tx = session.beginTransaction();*/
				sdao.guardar(pena);
				catalogaSiafaMsgParam("msg.save", pena.getAux1() + "");
/*			} catch (Exception e) {
				if(tx != null)
					tx.rollback();
				catalogaSiafaErrorParam(e,"msg.errSaveData", pena.getAux1() + "");
			}*/ 
		}			
	}
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cobros.MoratorioService#findIdOper(java.lang.Long)
	 */
	public String findIdOper(Long idProsOper)
	{
		if(idProsOper == null)
			return null;
		Operaciones oper = odao.findByIdProsOper(idProsOper);
		if(oper == null)
			return null;
		return oper.getIdOper() + "";
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cobros.MoratorioService#mkBean(finanmadrid.bo.VO.ValueObject)
	 */
	public void mkBean(ValueObject vo) 
	{
		CalculaMoratoriosForm bean = (CalculaMoratoriosForm)vo;
		if(bean.getMora() == null)
			bean.setMora(new MoratorioBean());
		try 
		{
			bean.getMora().setOper(operDB(bean.getIdOper()));
			if(bean == null || bean.getMora() == null || bean.getMora().getOper() == null)
			{
				catalogaError(new FinanMadridException(), "msg.noOperaDatos");
				return;
			}
			bean.getMora().setPago(impDetCobro(Parser.mkLong(bean.getIdCobro())));
			loadOpera(bean.getMora().getOper().getProspectoOperaciones().getIdProsOper(), bean.getMora(), vo);
		} catch (Exception e) {
			catalogaError(e, "msg.errLoadData");
		}			
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cobros.MoratorioService#cargaDatos(java.lang.Object)
	 */
	public void cargaDatos(Object obj) 
	{
		CalculaMoratoriosForm bean = (CalculaMoratoriosForm)obj;
		try 
		{
			consultaImpagados(bean , bean.getMora());
			bean.setTxtTotalImpagados(bean.getMora().getTimpagado());
			Double pago = /*Parser.mkDouble(*/bean.getTxtMontoPago()/*)*/;
			if(pago == null)
				pago = 0d;
			pago-= bean.getMora().getTimpagado();
			bean.setTxtPagoVsImpagados(pago);
		} catch (Exception e) {
			catalogaError(e, "msg.errLoadData");
		}			
	}
	
	
	private Operaciones operDB(Long idOper)
	{
		if(idOper == null)
			return null;
		OperacionesExtDAO operacionesDAO = new OperacionesExtDAO();
		return operacionesDAO.findById(idOper);
	}
	
	private double impDetCobro(Long idDetCobro) 
	{
		if(idDetCobro == null)
			return 0;
		DetCobrosExtDAO dcdao = new DetCobrosExtDAO();
		DetCobros dc = dcdao.findById(idDetCobro);
		if(dc == null || dc.getImpCobro() == null)
			return 0;
		return dc.getImpCobro();
	}
	
	private void loadOpera(Long idProsOper, Detallable bean, ValueObject vo)
	{
		detalleManejador.mkBean(idProsOper, bean);
		cargaOperacion(vo, bean.getDetail(), bean.getOpera());
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cobros.MoratorioService#calcular(finanmadrid.bo.VO.ValueObject)
	 */
	public void calcular(ValueObject vo) 
	{
		CalculaMoratoriosForm bean = (CalculaMoratoriosForm)vo;
		try {
			Operaciones oper = operDB(bean.getIdOper());
			if(oper == null)
			{
				catalogaError(new FinanMadridException(), "msg.noOperaDatos");
				return;
			}
			loadOpera(oper.getProspectoOperaciones().getIdProsOper(), new MoratorioBean(), vo);
			calculaMoratorios(vo);
			Double pvi = bean.getTxtMontoPago();
			if(pvi == null)
				pvi = 0D;
			pvi-=bean.getMora().getTimpagado();
			bean.setTxtPagoVsImpagados(pvi);
			bean.setTxtTotalImpagados(bean.getMora().getTimpagado());
		} catch (Exception e) {
			catalogaError(e, "msgErr.mora.calculo");
		}			
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cobros.MoratorioService#consultaImpagados(finanmadrid.beans.procesos.cobros.LstImpable, finanmadrid.beans.procesos.cobros.MoratorioBean)
	 */
	@Override
	public void consultaImpagados(LstImpable vo, MoratorioBean bean)  throws FinanMadridException {
		vo.setImpagados(new ArrayList<CalculaMoratoriosBean>());
		int i = 1;
		Double totalDeuda = 0.0;
		Double totalMensualidad = 0.0;
		CalculaMoratoriosForm forma = (CalculaMoratoriosForm)vo;
		try {
			List<SqlPendientes> lstDatos = cobrosMoratoriosManejador.obtenerCandidadosImpagados(forma.getIdOper());
			for (SqlPendientes rp : lstDatos) {
				//if(rp.getId().getAmortizacion().getNumeroRecibo().equals(forma.getNumeroReciboParametro())){
					totalDeuda = totalDeuda + rp.getPendienteTotal();
					totalMensualidad = totalMensualidad + rp.getMensualidadNominalCovid();
					CalculaMoratoriosBean cmb = vaciaDatosConsulta(rp, bean);
					if (cmb == null) {
						continue;
					}
					cmb.setRegistroPar(i % 2 == 0 ? "2" : "1");
					vo.getImpagados().add(cmb);
					i++;
				//}
			}
			
			forma.setMontoTotalDeuda(totalDeuda);
			forma.setTotalMensualidades(totalMensualidad);
			
			Double diferenciaDeudaMensualidades = ((totalMensualidad==null?0.0:totalMensualidad)) - ((totalDeuda==null?0.0:totalDeuda));
			forma.setDiferenciaDeudaMensualidades(diferenciaDeudaMensualidades);
			
		} catch (Exception e) {
			catalogaError(e, "msg.errLoadData");
		}
	}
	
	@Override
	public void consultaImpagadosSimulador(LstImpable vo, MoratorioBean bean, Long idOper)  throws FinanMadridException {
		vo.setImpagados(new ArrayList<CalculaMoratoriosBean>());
		int i = 1;
		try {
			//SqlPendientesExtDAO pdao = new SqlPendientesExtDAO();
			List<SqlPendientes> lstDatos = cobrosMoratoriosManejador.obtenerCandidadosImpagados(idOper);
			//List<SqlPendientes> lstDatos = pdao.findPend(vo.getIdOpera());
			for (SqlPendientes rp : lstDatos) {
				CalculaMoratoriosBean cmb = vaciaDatosConsulta(/* obj, */rp, bean);
				if (cmb == null) {
					continue;
				}
				cmb.setRegistroPar(i % 2 == 0 ? "2" : "1");
				vo.getImpagados().add(cmb);
				i++;
			}

		} catch (Exception e) {
			catalogaError(e, "msg.errLoadData");
		}
	}
	
	private void calculaMoratorios(Object obj) 
	{
		CalculaMoratoriosForm bean = (CalculaMoratoriosForm)obj;
		try {
			for (CalculaMoratoriosBean calculaMoratoriosBean : bean.getOrderList()) 
			{			
				if (Parser.mkDouble(calculaMoratoriosBean.getDescMoratorios()) - Parser.mkDouble(calculaMoratoriosBean.getMoraPagada()) < 0)
				{
					catalogaError(new FinanMadridException(), "msgErr.mora.importe");
				}
					
				Double total = Parser.mkDouble(calculaMoratoriosBean.getSaldoAmortiza()) + Parser.mkDouble(calculaMoratoriosBean.getDescMoratorios());
				calculaMoratoriosBean.setTotal(total + "");
				bean.getMora().addTimpagado(total);
			}
		} catch (Exception e) {
			catalogaError(e, "msgErr.mora.calculo");
		}			
	}
	
	
	protected Penalizaciones mkPenalizacion(Long idOper, Long numRecibo, Long idPenalizacion, Double impCond ) throws FinanMadridException 
	{
		try 
		{
			List<Penalizaciones> penalizaciones = (List<Penalizaciones>) sdao.findByProperties(Penalizaciones.class, " operaciones.idOper = ? and aux1 = ? ", idOper, numRecibo);
			for(Penalizaciones pena : penalizaciones)
			{
				return pena;
			}
			Penalizaciones pena = new Penalizaciones();
			pena.setOperaciones((Operaciones)sdao.findById(idOper, Operaciones.class));
			pena.setAux1(numRecibo);
			pena.setCatTiposPenalizacion((CatTiposPenalizacion) sdao.findById(idPenalizacion, CatTiposPenalizacion.class));
			return pena;
		} catch (Exception e) {
			catalogaError(e,e.getMessage());
			return null;
		}
	}
	
	

	private void cargaOperacion(Object obj, ConsultaDetalleBean detail, OperacionBean opera) 
	{
		CalculaMoratoriosForm bean = (CalculaMoratoriosForm)obj;
		try 
		{
			bean.setTxtIdContrato(bean.getMora().getOper().getNumeroContrato());
			bean.setIdOper(bean.getMora().getOper().getIdOper());
			bean.setTxtPrescriptor(opera.getNamePres());
			
			if (opera.getOperDB().getProspectoOperaciones() != null)
			{
				if (opera.getOperDB().getProspectoOperaciones().getCatStatusOperacion()!=null)
					bean.setTxtStatus(opera.getOperDB().getProspectoOperaciones().getCatStatusOperacion().getDescripcion());	
			}
			if (opera.getSol().getOperBean().getCot().getCot()!= null)
			{	
				
				bean.setTxtTasa(opera.getSol().getOperBean().getCot().getCot().getCondicionesTarifa().getTasaBase());
				bean.getMora().setTasa(opera.getSol().getOperBean().getCot().getCot().getCondicionesTarifa().getTasaBase());
				bean.getMora().setNiva(OperacionesManejador.getIva(null,null,opera.getSol().getOperBean().getCot().getCot().getIdCotizacion(),null));
			}
			
			if (opera.getSol().getOperBean().getVehi().getVehi()!= null && opera.getSol().getOperBean().getVehi().getVehi().getCatModelos() != null)
			{
				bean.setTxtMarca(opera.getSol().getOperBean().getVehi().getVehi().getCatModelos().getId().getCatMarcas().getDescripcion());
				bean.setTxtAnio(""+opera.getSol().getOperBean().getVehi().getVehi().getCatModelos().getId().getAnio());
				bean.setTxtModelo(opera.getSol().getOperBean().getVehi().getVehi().getCatModelos().getDescripcion());
			}
			bean.setTxtPlazo(detail.getPlazoActual()+"");					
			bean.setTxtNombreCliente(opera.getTitular());				
			bean.setTxtProveedor(opera.getAgencia());
			bean.setTxtIncidencias(detail.getIncidencias()+"");//agregar incidencias
			bean.setTxtPeorCartera(detail.getPeorCartera()+"");

			if (detail.getSaldos() != null)
		    {
				if(detail.getSaldos().getNoDevengado() != null)
					bean.setTxtInsuluto(detail.getSaldos().getNoDevengado());
		    }
			bean.setTxtFechaVencimiento(Parser.shDate(adao.lastDate(bean.getMora().getOper())));
			bean.setTxtMontoPago(bean.getMora().getPago());
			
		} catch (Exception e) {
			catalogaError(e, "msg.errLoadData");
		}
	}

	
	
	private CalculaMoratoriosBean vaciaDatosConsulta(SqlPendientes vrp, MoratorioBean bean){
		try {
			int diasTrans = AmortizaDeco.diasRetraso(vrp.getId().getAmortizacion(), null).intValue();
			if(diasTrans < cobrosMoratoriosManejador.obtenerDiasMasFechaExigibilidad())
				return null;
			CalculaMoratoriosBean calculaMoratoriosBean = new CalculaMoratoriosBean();
			//ARREGLAR_PARAMETRO
			Double comisionTotaParcial= 0.0;
			CatTarifasExtDAO catTarifasExtDAO = new CatTarifasExtDAO();
			List<FmatfTBitComisionInteres> listaComision =catTarifasExtDAO.findByIdBitacoraComisionRecibo(vrp.getId().getAmortizacion().getId().getOperaciones().getIdOper(),vrp.getId().getAmortizacion().getId().getNumeroRecibo());
			if(!listaComision.isEmpty()){
				for (FmatfTBitComisionInteres element : listaComision) {
					comisionTotaParcial = (element.getComision()==null?0.0:element.getComision())+(element.getIva_comision()==null?0.0:element.getIva_comision());
				}
			}
			double saldoAmortiza = 
				AmortizaDeco.getPagoNominal(vrp.getId().getAmortizacion(),true,comisionTotaParcial) - (vrp.getCobroAmortiza() + vrp.getCobroAmortizaInteres() + vrp.getCobroAmortizaIva());
			double saldoTotal =  saldoAmortiza + AmortizaDeco.getPenaNominal(vrp.getPenalizacion()) - (vrp.getCobroPenaliza() + vrp.getCobroPenalizaIva());
			calculaMoratoriosBean.setSaldoAmortiza(saldoAmortiza + "");
			calculaMoratoriosBean.setDobleTasa(Parser.round(MoratoriosManejador.mkDoubleRate(saldoAmortiza,diasTrans,bean.getTasa()/100,bean.getNiva())) + "");
			calculaMoratoriosBean.setSaldoAmortizacion((vrp.getId().getAmortizacion().getAmortizacion() + vrp.getId().getAmortizacion().getExtra() - vrp.getCobroAmortiza()) + "");
			calculaMoratoriosBean.setSaldoInteres((vrp.getId().getAmortizacion().getInteres() - vrp.getCobroAmortizaInteres()) + "");
			calculaMoratoriosBean.setSaldoIva((vrp.getId().getAmortizacion().getIva() - vrp.getCobroAmortizaIva()) + "");
			calculaMoratoriosBean.setNumeroRecibo(vrp.getId().getAmortizacion().getId().getNumeroRecibo()+"");
			calculaMoratoriosBean.setFechaExigibilidad(Parser.shDate(AmortizaDeco.getExige(vrp.getId().getAmortizacion())));
			
			calculaMoratoriosBean.setMoratorios(AmortizaDeco.getCobroMoraTp(vrp, TpMora.MORATORIO) + "");
			calculaMoratoriosBean.setGastosCobranza(AmortizaDeco.getCobroMoraTp(vrp, TpMora.COBRANZA) + "");
			calculaMoratoriosBean.setIvaMoratorios(AmortizaDeco.getCobroMoraIvaTp(vrp, TpMora.MORATORIO) + "");
			calculaMoratoriosBean.setIvaGastosCobranza(AmortizaDeco.getCobroMoraIvaTp(vrp, TpMora.COBRANZA) + "");
			//ARREGLAR_PARAMETRO
			calculaMoratoriosBean.setNominal(AmortizaDeco.getPagoNominal(vrp.getId().getAmortizacion(),true,comisionTotaParcial) + "");
			calculaMoratoriosBean.setMoraAsignada(AmortizaDeco.getPenaNominal(vrp.getPenalizacion()) + "");
			calculaMoratoriosBean.setMoraPagada(vrp.getCobroPenaliza() + "");
			calculaMoratoriosBean.setDescMoratorios(Parser.round(AmortizaDeco.getPenaNominal(vrp.getPenalizacion())) + "");
			calculaMoratoriosBean.setTotal(Parser.round(saldoTotal) + "");
			//ARREGLAR_PARAMETRO
			calculaMoratoriosBean.setTasaDiez(Parser.round(MoratoriosManejador.mkTenRate(AmortizaDeco.getPagoNominal(vrp.getId().getAmortizacion(),false,comisionTotaParcial))) + "");
			//ARREGLAR_PARAMETRO
			calculaMoratoriosBean.setMensualidad(AmortizaDeco.getPagoNominal(vrp.getId().getAmortizacion(),true,comisionTotaParcial) + "");
			bean.addTimpagado(saldoTotal);
			
			calculaMoratoriosBean.setMontoMensualidadNominal(vrp.getMensualidadNominal());
			calculaMoratoriosBean.setMontoMensualidadCovid(vrp.getMensualidadNominalCovid());
			calculaMoratoriosBean.setComisionInteresDeber(vrp.getComisionDeber());
			calculaMoratoriosBean.setComisionIvaDeber(vrp.getIvaComisionDeber());
			calculaMoratoriosBean.setComisionInteresCobrado(vrp.getComisionCobro());
			calculaMoratoriosBean.setComisionIvaCobrado(vrp.getIvaComisionCobro());
			
			calculaMoratoriosBean.setPenalizacionDeber(vrp.getPenalizacionDeber());
			calculaMoratoriosBean.setPenalizacionCobrado(vrp.getPenalizacionCobrado());
			calculaMoratoriosBean.setPendienteNominal(vrp.getPendienteNominal());
			calculaMoratoriosBean.setPendienteCovid(vrp.getPendienteCovid());
			calculaMoratoriosBean.setPendientePenalizacion(vrp.getPendientePenalizacion());
			calculaMoratoriosBean.setPendienteTotal(vrp.getPendienteTotal());
			
			Double tasaAnual = (60.0/100.0);


			Double mensualidadTotal = (calculaMoratoriosBean.getPendienteNominal()==null?0.0:calculaMoratoriosBean.getPendienteNominal())+(calculaMoratoriosBean.getPendienteCovid()==null?0.0:calculaMoratoriosBean.getPendienteCovid());
			Long   diasImpago = new Long(diasTrans);
			Double calculo = mensualidadTotal * tasaAnual ;
			calculo = calculo/360;
			calculo = calculo * diasImpago;
			
			Double calculoIva = calculo * 0.16;
			Double calculoFinal = 0.0;
			calculoFinal = calculo + calculoIva;
			calculaMoratoriosBean.setMoratorioCalculado(Parser.round2(calculoFinal));
			
			return calculaMoratoriosBean;
		} catch (Exception e) {
			catalogaError(e, "msg.errLoadData");
			return null;
		}
		
	}

	
	
	
	
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cobros.MoratorioService#getDetalleManejador()
	 */
	public DetalleService getDetalleManejador() {
		return detalleManejador;
	}

	public void setDetalleManejador(DetalleService detalleManejador) {
		this.detalleManejador = detalleManejador;
	}
	public SiafaDAO getSdao() {
		return sdao;
	}
	public void setSdao(SiafaDAO sdao) {
		this.sdao = sdao;
	}
	public void setCobrosMoratoriosManejador(
			CobrosMoratoriosService cobrosMoratoriosManejador) {
		this.cobrosMoratoriosManejador = cobrosMoratoriosManejador;
	}
	
	
}
