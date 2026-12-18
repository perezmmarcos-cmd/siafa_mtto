package finanmadrid.dominio.consultas;

import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.consulta.ConsultaDetalleBean;
import finanmadrid.beans.consulta.expediente.EstadoCuentaBean;
import finanmadrid.beans.consulta.expediente.ProfileConstants;
import finanmadrid.beans.consulta.expediente.ReporteBean;
import finanmadrid.beans.consulta.expediente.SaldoAbonautoBean;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.dao.AmortizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.EstadoCuentaExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VwEstadoCuentaExtDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.SqlFilterProperties;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.operaciones.AmortizacionesFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatTipoAplicacionCobro;
import finanmadrid.persistencia.pojo.CatTiposPenalizacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.CobrosPenalizacion;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatfTEstadoCuenta;
import finanmadrid.persistencia.pojo.FmatfTEstadoCuentaId;
import finanmadrid.persistencia.pojo.FmatfTMovtosEstadoCuenta;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlVencidos;
import finanmadrid.persistencia.pojo.cobros.SqlCobroAplicado;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * objeto para la generacion y extraccion de estados de cuenta
 * @author jbaldera
 *
 */
public class EstadoCuentaManejador extends SiafaManejador implements EstadoCuentaService {
	private static final Log log = LogFactory.getLog(EstadoCuentaManejador.class);
	
	private FilterService filterManejador;
	
	private transient final OperacionesExtDAO odao = new OperacionesExtDAO();
	private transient final EstadoCuentaExtDAO ecdao = new EstadoCuentaExtDAO(); 
	private transient final VwEstadoCuentaExtDAO vecdao = new VwEstadoCuentaExtDAO();
	private transient final AmortizacionesExtDAO adao = new AmortizacionesExtDAO();
	
	private DetalleService detalleManejador; 
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.EstadoCuentaService#titlesMovtos()
	 */
	public List<String> titlesMovtos()
	{
		List<String> titles = new ArrayList<String>();
		titles.add("Fecha Operacion");
		titles.add("Fecha Valor");
		titles.add("Puesto Tecleo");
		titles.add("Tipo Movimiento");
		titles.add("Recibo");
		titles.add("Cuenta Actuacion");
		titles.add("Descripcion");
		titles.add("Importe Capital");
		titles.add("Importe Interes");
		titles.add("IVA Interes");
		titles.add("Pago Moratorio");
		titles.add("Importe Total");
		titles.add("Saldo Capital No Vencido");
		titles.add("Saldo Capital Vencido");
		titles.add("Contrato");
		return titles;
	}
	 
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.EstadoCuentaService#cargar(java.lang.Long)
	 */
	public ReporteBean cargar(Long idProsOper) 
	{	
		if(idProsOper == null)
			return null;
		Operaciones oper = odao.findByIdProsOper(idProsOper);
		if(oper == null)
			return null;
		ReporteBean bean = new ReporteBean();
		bean.setEdoCuenta(vecdao.findById(oper.getIdOper()));
		bean.setMovtos(ecdao.findByOper(oper.getIdOper()));
		bean.setSaldos(new ArrayList<SaldoAbonautoBean>());
		bean.setDetail(new ConsultaDetalleBean());
		bean.setOpera(new OperacionBean());
		detalleManejador.mkBean(idProsOper, bean.getOpera(), bean.getDetail());
		bean.setVencidoOpera(vecdao.findSumVencido(oper.getIdOper()));
		return bean;
	}
	
	public ReporteBean cargarReverso(Long idProsOper, String conjuntoFecha,String conjuntoIdOper) 
	{	
		if(idProsOper == null)
			return null;
		Operaciones oper = odao.findByIdProsOper(idProsOper);
		if(oper == null)
			return null;
		ReporteBean bean = new ReporteBean();
		bean.setEdoCuenta(vecdao.findById(oper.getIdOper()));
		bean.setMovtos(ecdao.findByOperReverso(oper.getIdOper(),conjuntoFecha,conjuntoIdOper));
		bean.setSaldos(new ArrayList<SaldoAbonautoBean>());
		bean.setDetail(new ConsultaDetalleBean());
		bean.setOpera(new OperacionBean());
		detalleManejador.mkBean(idProsOper, bean.getOpera(), bean.getDetail());
		bean.setVencidoOpera(vecdao.findSumVencido(oper.getIdOper()));
		return bean;
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.EstadoCuentaService#registerEdoCuenta(finanmadrid.persistencia.pojo.Operaciones, java.lang.Byte, finanmadrid.persistencia.pojo.DetCobros, finanmadrid.constantes.SiafaConstantes.ContaAsiento, finanmadrid.persistencia.pojo.CatUsuarios)
	 */
	public EstadoCuentaBean registerEdoCuenta(Long idOper, Byte idMvto, DetCobros detCobro, DireccionContable rever, CatUsuarios usr) throws FinanMadridException
	{
		if(rever == null || usr == null || idOper == null)
  			return null;
		EstadoCuentaBean bean = new EstadoCuentaBean();
		bean.setOperaciones(new Operaciones(idOper));
		bean.setMvtosEdoCta((FmatfTMovtosEstadoCuenta)findById(idMvto, FmatfTMovtosEstadoCuenta.class));
		bean.setFecha(new Date());
		bean.setDetCobro(detCobro);
		bean.setUsr(usr);
		bean.setRever(rever.getId());
		bean.setMovtos(new ArrayList<FmatfTEstadoCuenta>());
		switch(ProfileConstants.Movtos.getMovtoId(idMvto))
		{
			case ALTA:
				addAlta(bean);
				break;
			//case FACTURA: addFactura(bean); break;
			case COBRO:
				addCobro(bean);
				break;
		}
		return bean;
	}
	
	public void closeMovto(List<FmatfTEstadoCuenta> movtos, Operaciones opera)throws FinanMadridException
	{
		SqlFilterProperties filter = new SqlFilterProperties(SqlVencidos.class, SourceSqlParameters.basePagosRDAO, "vencidos");
		for(FmatfTEstadoCuenta movto : movtos)
		{
			Object params[] = paramsMovto(movto, null);
			filter.addRequiredParameter("oper", opera.getIdOper());
			filter.addRequiredParameter("rec", (Long)params[0]);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlVencidos vencido = (SqlVencidos)filterManejador.getUniqueResultBySqlFilter(filter);
			if(vencido == null)
				continue;
			params = paramsMovto(movto, vencido);
			movto.setSaldoCapNoVencido(vencido.getAmortizaciones().getInsoluto() - (Double)params[1]);
			movto.setSaldoCapVencido((Double)params[2]);			
		}
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.EstadoCuentaService#closeMovto(finanmadrid.beans.consulta.expediente.EstadoCuentaBean)
	 */
//	public void closeMovto(List<FmatfTEstadoCuenta> movtos, SqlProvisionIntereses provision)throws FinanMadridException
//	{
//		if(provision == null)
//			return;
//		for(FmatfTEstadoCuenta movto : movtos)
//		{
//			movto.setSaldoCapNoVencido(provision.getCapitalNoExigible());
//			movto.setSaldoCapVencido(provision.getCapitalExigible());			
//		}
//	}
	
	/**
	 * parametros del calculo de vencidos
	 * @param movto movimiento estado de cuenta
	 * @param vencido vencido de los parametros
	 * @return Object[] (recibo, vencido exigible, cobros)
	 */
	private Object[] paramsMovto(FmatfTEstadoCuenta movto, SqlVencidos vencido)
	{
		Object params[] = new Object[3];
		params[1]= 0D;
		params[2]= 0D;
		switch(ProfileConstants.Movtos.getMovtoId(movto.getFmatfTMovtosEstadoCuenta().getIdMvtoEstadoCuenta()))
		{
			case ALTA:
				AmortizacionesFilter afilter = new AmortizacionesFilter();
				SqlBean param = new SqlBean();
				param.setName("id.operaciones");
				param.setCond(SqlConds.EQ);
				param.setVo(movto.getId().getOperaciones());
				afilter.addOptional(param);
				afilter.setUniqueOperation(UniqueOperation.min("id.numeroRecibo"));
				params[0] = afilter.construirUniqueResultSqlQuery(getSiafaDAO().getSesion());
				break;
			case FACTURA:
			case COBRO:
				params[0] = movto.getNumeroRecibo();
				if(vencido != null)
				{
					if(vencido.getAmortizaciones()!= null && vencido.getAmortizaciones().getAmortizacion() != null && vencido.getAmortizaciones().getExtra() != null)
					{
						params[1]= vencido.getAmortizaciones().getAmortizacion() + vencido.getAmortizaciones().getExtra();
					}
					if(vencido.getAmortizacionExigible() != null && vencido.getCobroAmortizacion() != null )
					{
						params[2]= vencido.getAmortizacionExigible() - vencido.getCobroAmortizacion();
					}
				}
				break;
		}
		return params;
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.EstadoCuentaService#guardarMovimiento(finanmadrid.persistencia.pojo.cobros.SqlCobroAplicado)
	 */
	@Override
	public void guardarMovimiento(SqlCobroAplicado sqlCobroAplicado, Long reverso) throws FinanMadridException {
		log.debug("Guardando movimiento en estado de cuenta...");
		try {
			if (sqlCobroAplicado != null) {
				Long idOper = sqlCobroAplicado.getIdOper();
				Long idEstadoCuenta = (Long) findUniqueByProperties(FmatfTEstadoCuenta.class, UniqueOperation.max("id.idEstadoCuenta"), "id.operaciones.idOper = ?", idOper);
				
				if (idEstadoCuenta == null) {
					idEstadoCuenta = 0L;
				}
				
				FmatfTEstadoCuenta estadoCuenta = new FmatfTEstadoCuenta(sqlCobroAplicado.getIdOper(), idEstadoCuenta+1);
				
				estadoCuenta.setReverso(reverso);
				estadoCuenta.setDetCobros(new DetCobros(sqlCobroAplicado.getId().getIdDetCobro()));
				estadoCuenta.setNumeroRecibo(sqlCobroAplicado.getId().getNumeroRecibo());
				estadoCuenta.setFmatfTMovtosEstadoCuenta(new FmatfTMovtosEstadoCuenta((byte)3));
				
				if (sqlCobroAplicado.getIdTipoAplicacionCobro() != null) {
					estadoCuenta.setCatTipoAplicacionCobro(new CatTipoAplicacionCobro(sqlCobroAplicado.getIdTipoAplicacionCobro()));
				}
				
				if(sqlCobroAplicado.getIdTipoPenalizacion() != null) {
					estadoCuenta.setCatTiposPenalizacion((CatTiposPenalizacion)findById(sqlCobroAplicado.getIdTipoPenalizacion(), CatTiposPenalizacion.class));
				}		
				
				estadoCuenta.setCatUsuarios(new CatUsuarios(sqlCobroAplicado.getIdUsuario()));
				estadoCuenta.setFechaValor(new Date());
				estadoCuenta.setImporteTotal(sqlCobroAplicado.getImporteTotal());
				estadoCuenta.setAmortizacion(sqlCobroAplicado.getAmortizacion());
				estadoCuenta.setInteres(sqlCobroAplicado.getInteres());
				estadoCuenta.setIva(sqlCobroAplicado.getIva());
				estadoCuenta.setMoratorio(sqlCobroAplicado.getMoratorio());
				estadoCuenta.setIvaMora(sqlCobroAplicado.getIvaMora());
				estadoCuenta.setSaldoCapNoVencido(sqlCobroAplicado.getSaldoCapNoVencido());
				estadoCuenta.setSaldoCapVencido(sqlCobroAplicado.getSaldoCapVencido());
				
				guardar(estadoCuenta);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar movimiento en estado de cuenta");
		}
	}
	
	
	public void guardarMovto(EstadoCuentaBean bean)throws FinanMadridException
	{
		Long seq = ecdao.findSeqOper(bean.getOperaciones());
		for(FmatfTEstadoCuenta movto : bean.getMovtos())
		{
			if(movto.getId().getIdEstadoCuenta() == null)
			{
				movto.getId().setIdEstadoCuenta(seq++);
			}
			guardar(movto);
		}
	}
	
	private void addAlta(EstadoCuentaBean bean)
	{
		FmatfTEstadoCuenta movto = factoryMovto(bean);
		movto.setAmortizacion(adao.sumParam((Object)bean.getOperaciones(), AmortizacionesExtDAO.AMORTIZACION));
		movto.setInteres(0D);
		movto.setIva(0D);
		movto.setMoratorio(0D);
		movto.setIvaMora(0D);
		movto.setImporteTotal(movto.getAmortizacion());
		bean.getMovtos().add(movto);
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.EstadoCuentaService#addFactura(finanmadrid.beans.consulta.expediente.EstadoCuentaBean, finanmadrid.persistencia.pojo.Amortizaciones)
	 */
	public void addFactura(EstadoCuentaBean bean, Amortizaciones amortiza)
	{
		FmatfTEstadoCuenta movto = factoryMovto(bean);
		movto.setNumeroRecibo(amortiza.getId().getNumeroRecibo());
		movto.setAmortizacion(amortiza.getAmortizacion() + amortiza.getExtra());
		movto.setInteres(amortiza.getInteres());
		movto.setIva(amortiza.getIva());
		movto.setMoratorio(0D);
		movto.setIvaMora(0D);
		movto.setImporteTotal(0D);
		bean.getMovtos().add(movto);
	}
	
	@SuppressWarnings("unchecked")
	private void addCobro(EstadoCuentaBean bean) {
		
		if (bean.getDetCobro() != null) {
			List<CobrosAmortizacion> caList = (List<CobrosAmortizacion>) findByProperty("id.detCobros.idDetCobro", bean.getDetCobro().getIdDetCobro(), CobrosAmortizacion.class);
			for (CobrosAmortizacion cobroAmort : caList) {
				FmatfTEstadoCuenta movto = factoryMovto(bean);
				movto.setCatTipoAplicacionCobro(bean.getDetCobro().getCatTipoAplicacionCobro());
				movto.setImporteTotal(bean.getDetCobro().getImpCobro());

				movto.setNumeroRecibo(cobroAmort.getId().getAmortizaciones().getNumeroRecibo());
				movto.setAmortizacion(cobroAmort.getId().getAmortizaciones().getAmortizacion());
				movto.setInteres(cobroAmort.getId().getAmortizaciones().getInteres());
				movto.setIva(cobroAmort.getId().getAmortizaciones().getIva());

				List<CobrosPenalizacion> cpList = (List<CobrosPenalizacion>) findByProperty("id.detCobros.idDetCobro", bean.getDetCobro().getIdDetCobro(), CobrosPenalizacion.class);
				for (CobrosPenalizacion cobroPen : cpList) {
					if (cobroPen.getId().getPenalizaciones().getAux1().equals(cobroAmort.getId().getAmortizaciones().getNumeroRecibo())) {
						movto.setCatTiposPenalizacion(cobroPen.getId().getPenalizaciones().getCatTiposPenalizacion());
						movto.setMoratorio(cobroPen.getImporte());
						movto.setIvaMora(cobroPen.getIva());
					}
				}
				bean.getMovtos().add(movto);
			}
		}
		
//		List<SqlResumeDetalle> cobros = rddao.findByDetCobro(bean.getDetCobro());
		
//		for (SqlResumeDetalle resume : cobros) {
//			FmatfTEstadoCuenta movto = factoryMovto(bean);
//			movto.setCatTipoAplicacionCobro(bean.getDetCobro().getCatTipoAplicacionCobro());
//			movto.setImporteTotal(bean.getDetCobro().getImpCobro());
//			movto.setNumeroRecibo(resume.getId().getNumeroRecibo());
//			
//			
//			movto.setAmortizacion(resume.getCobrosAmortizacion().getAmortizacion());
//			movto.setInteres(resume.getCobrosAmortizacion().getInteres());
//			movto.setIva(resume.getCobrosAmortizacion().getIva());
//
//			if (resume.getCobrosPenalizacion() != null) {
//				movto.setCatTiposPenalizacion(resume.getCobrosPenalizacion().getId().getPenalizaciones().getCatTiposPenalizacion());
//				movto.setMoratorio(resume.getCobrosPenalizacion().getImporte());
//				movto.setIvaMora(resume.getCobrosPenalizacion().getIva());
//			}
//
//			bean.getMovtos().add(movto);
//		}
	}
	
	/**
	 * 
	 * @param bean
	 */
	private FmatfTEstadoCuenta factoryMovto(EstadoCuentaBean bean)
	{
		FmatfTEstadoCuenta movto = new FmatfTEstadoCuenta();
		movto.setId(new FmatfTEstadoCuentaId());
		movto.getId().setOperaciones(bean.getOperaciones());
		movto.setFmatfTMovtosEstadoCuenta(bean.getMvtosEdoCta());
		movto.setFechaValor(bean.getFecha());
		movto.setDetCobros(bean.getDetCobro());
		movto.setReverso(bean.getRever());
		movto.setCatUsuarios(bean.getUsr());
		return movto;		
	}

	public FilterService getFilterManejador() {
		return filterManejador;
	}

	public void setFilterManejador(FilterService filterManejador) {
		this.filterManejador = filterManejador;
	}

	public DetalleService getDetalleManejador() {
		return detalleManejador;
	}

	public void setDetalleManejador(DetalleService detalleManejador) {
		this.detalleManejador = detalleManejador;
	}
}
