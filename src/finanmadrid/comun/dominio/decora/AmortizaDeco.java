package finanmadrid.comun.dominio.decora;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.ext.dao.CotizacionesExtDAO;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;
import finanmadrid.persistencia.pojo.SqlConsultaAmortizaciones;
import finanmadrid.persistencia.pojo.SqlPendientes;
import finanmadrid.persistencia.pojo.VariantesExtra;

public class AmortizaDeco 
{
	public static enum StatusRecibo
	{
		PAGADO("Pagado"), 
		PARCIAL("Parcial"),
		IMPAGADO("Impagado"),
		NOEXIGIBLE("-"),
		REESTRUCTURADO("Reestructurado");
		
		private String status;
		StatusRecibo(String status)
		{
			this.status = status;
		}
		public String getStatus()
		{
			return status;
		}
	}
	/*
	public static enum MesCorte
	{
		ACTUAL(1), SIGUIENTE(2);
		private int id;
		MesCorte(int id)
		{
			this.id = id; 
		}
		public int getId()
		{
			return id;
		}
		
		public static MesCorte getCorte(int dayZero)
		{
			if(dayZero> Parametros.CORTE_FACTURACION)
			{
				return SIGUIENTE;
			}
			return ACTUAL;
		}
	};
	*/
	public enum TpMora
	{
		COBRANZA(1), MORATORIO(2), LIQUIDACION(3);
		private int id;
		TpMora(int id)
		{
			this.id = id; 
		}
		public int getId()
		{
			return id;
		}
	};
		
	private static boolean isPena(SqlPendientes pend, TpMora tp)
	{
		if(pend == null || pend.getPenalizacion() == null || pend.getPenalizacion().getCatTiposPenalizacion() == null || 
			pend.getPenalizacion().getCatTiposPenalizacion().getIdTipoPenalizacion() == null || 
			pend.getPenalizacion().getCatTiposPenalizacion().getIdTipoPenalizacion().intValue() != tp.getId())
			return false;
		return true;
	}
	public static double getCobroMoraTp(SqlPendientes pend, TpMora tp)
	{
		if(isPena(pend, tp))
			return pend.getCobroPenaliza();
		return 0;
	}
	
	public static double getCobroMoraIvaTp(SqlPendientes pend, TpMora tp)
	{
		if(isPena(pend, tp))
			return pend.getCobroPenalizaIva();
		return 0;
	}
	
	public static Date getExige(Object vo)
	{
		if(vo == null)
			return null;
		if (vo instanceof VariantesExtra) 
		{			
			vo = ((VariantesExtra) vo).getFechaPago();
		}
		Calendar cal = Calendar.getInstance();
		if (vo instanceof Date) {
			cal.setTime((Date) vo);
			cal.set(Calendar.DAY_OF_MONTH, 1);
			cal.add(Calendar.MONTH, 1);
			cal.add(Calendar.DAY_OF_MONTH, -1);
		} else if (vo instanceof Amortizaciones) {
			cal.setTime(((Amortizaciones) vo).getFechaFin());
		} else if (vo instanceof SqlConsultaAmortizaciones) {			
			cal.setTime(((SqlConsultaAmortizaciones) vo).getFechaFin());
		} /*else if (vo instanceof VariantesExtra) {
			cal.setTime(((VariantesExtra) vo).getFechaPago());
			cal.set(Calendar.DAY_OF_MONTH, 1);
			cal.add(Calendar.MONTH, MesCorte.getCorte(Calendar.getInstance().get(Calendar.DAY_OF_MONTH)).getId());
			cal.add(Calendar.DAY_OF_MONTH, -1);
		}*/
		cal.add(Calendar.DAY_OF_MONTH, 1);
		return cal.getTime();
	}

	public static double getPagoNominal(Amortizaciones amortiza) {
		return getPagoNominal(amortiza, true,0.0);
	}

	/**
	 * obtiene el pago nominal como la suma de amortizacion interes e iva
	 * @param amortiza
	 * @param extra considera pagos extraordinarios
	 * @return
	 */
	public static double getPagoNominal(Amortizaciones amortiza, boolean extra,Double comision)
	{
		double pn = 0;
		if (amortiza == null)
			return pn;
		pn += amortiza.getAmortizacion() != null ? amortiza.getAmortizacion()
				: 0;
		pn += amortiza.getInteres() != null ? amortiza.getInteres() : 0;
		pn += amortiza.getIva() != null ? amortiza.getIva() : 0;
		pn += comision != null ? comision : 0;
		
		if(extra)
			pn += amortiza.getExtra() != null ? amortiza.getExtra() : 0;
		return pn;
	}

	public static double getPenaNominal(Penalizaciones pena)
	{
		double pn = 0D;
		if (pena == null)
			return pn;
		pn += pena.getImporte() != null ? pena.getImporte() : 0;
		pn += pena.getIva() != null ? pena.getIva() : 0;
		return pn;
	}

	/**
	 * obtiene el valor del pago nominal y lo que fue pagado en vigente 
	 * @param amortiza
	 * @return
	 * @see getDebtRecNomina(SqlAmortizaciones)
	 */
	public static double getDebtRecContra(SqlAmortizaciones amortiza){
		
		CatParametrosExtDAO catParametrosExtDAO = new CatParametrosExtDAO();
		CatParametros catParametros = catParametrosExtDAO.findParam(SiafaConstantes.TABLA_CONSIDERA_NOMINAL_Y_COVID);
		double mrec = 0.0;
		if("ACTIVO".equals(catParametros.getValor())){
			mrec = getPagoNominal(amortiza.getAmortizaciones())+(amortiza.getComisionInteres()==null?0.0:amortiza.getComisionInteres())+(amortiza.getComisionIva()==null?0.0:amortiza.getComisionIva());
			mrec -= amortiza.getCobroAmortizacionIn() != null ? amortiza.getCobroAmortizacionIn() : 0;
			mrec -= amortiza.getCobroInteresIn() != null ? amortiza.getCobroInteresIn() : 0;
			mrec -= amortiza.getCobroIvaIn() != null ? amortiza.getCobroIvaIn() : 0;
			mrec -= amortiza.getPagoComisionInteres() != null ? amortiza.getPagoComisionInteres() : 0;
			mrec -= amortiza.getPagoComisionIva() != null ? amortiza.getPagoComisionIva() : 0;			
		}else{
			mrec = getPagoNominal(amortiza.getAmortizaciones());
			mrec -= amortiza.getCobroAmortizacionIn() != null ? amortiza.getCobroAmortizacionIn() : 0;
			mrec -= amortiza.getCobroInteresIn() != null ? amortiza.getCobroInteresIn() : 0;
			mrec -= amortiza.getCobroIvaIn() != null ? amortiza.getCobroIvaIn() : 0;
			
		}

		
		
		
		return mrec;
		
		
	}
	
	/**
	 * obtiene el valor de la penalizacion y lo que fue pagado en vigente 
	 * @param amortiza
	 * @return
	 * @see getDebtPenaContra(SqlAmortizaciones)
	 */
	public static double getDebtPenaContra(SqlAmortizaciones amortiza)
	{
		double mpc = getPenaNominal(amortiza.getPenalizaciones());
		mpc -= amortiza.getCobroIvaPenaIn() != null ? amortiza.getCobroIvaPenaIn() : 0;
		mpc -= amortiza.getCobroPenaIn() != null ? amortiza.getCobroPenaIn() : 0;
		return mpc;
	}
	
	/**
	 * obtiene el valor del pago nominal y lo que fue pagado incluye el vencido 
	 * @param amortiza
	 * @return
	 * @see getDebtRecContra(SqlAmortizaciones)
	 */
	public static double getDebtRecNomina(SqlAmortizaciones amortiza)
	{
		double drc = getDebtRecContra(amortiza);
		drc -= amortiza.getCobroAmortizacionOut() != null ? amortiza.getCobroAmortizacionOut() : 0;
		drc -= amortiza.getCobroInteresOut() != null ? amortiza.getCobroInteresOut() : 0;
		drc -= amortiza.getCobroIvaOut() != null ? amortiza.getCobroIvaOut() : 0;
		return drc;
	}

	/**
	 * obtiene el valor de la penalizacion y lo que fue pagado incluye el vencido 
	 * @param amortiza
	 * @return
	 * @see getDebtPenaNomina(SqlAmortizaciones)
	 */
	public static double getDebtPenaNomina(SqlAmortizaciones amortiza)
	{
		double dpc = getDebtPenaContra(amortiza);
		dpc -= amortiza.getCobroIvaPenaOut() != null ? amortiza.getCobroIvaPenaOut() : 0;
		dpc -= amortiza.getCobroPenaOut() != null ? amortiza.getCobroPenaOut() : 0;
		return dpc;
	}

	public static double getDebtNomina(SqlAmortizaciones amortiza) {
		return getDebtRecNomina(amortiza) + getDebtPenaNomina(amortiza);
	}

	public static double getDebtContra(SqlAmortizaciones amortiza) {
		return getDebtRecContra(amortiza); // + getDebtPenaContra(amortiza);
	}
	
	public static Long diasRetraso(Amortizaciones amortiza, Date fechaPago)
	{
		if(fechaPago == null)
			fechaPago = new Date();
		Date datePenaliza = getExige(amortiza);
		Long dias = 0L;
		dias = ((fechaPago.getTime()- datePenaliza.getTime())/86400000L);
		if (dias < 0)
			return 0L;
		return dias;
	}

	public static StatusRecibo getStatus(SqlAmortizaciones amortiza)
	{
		if(Parser.round2(getDebtRecNomina(amortiza)) /*+ getDebtPenaNomina(amortiza)*/ <= 0){
			return StatusRecibo.PAGADO;
		}
		if(Parser.round2(getCobradoAmortiza(amortiza) + getCobradoPena(amortiza)) > 0){
			return StatusRecibo.PARCIAL;
		}
		if(getExige(amortiza.getAmortizaciones()).before(new Date())){
			CotizacionesExtDAO dato = new CotizacionesExtDAO();
			List<FmatFtRelReestructurados> datoList = (List<FmatFtRelReestructurados>)dato.findByIdReestructuraViejoIdProsOper(amortiza.getId().getOperaciones().getIdOper());
			if(!datoList.isEmpty()){
				return StatusRecibo.REESTRUCTURADO;
			}else{
				return StatusRecibo.IMPAGADO;
			}
			
		}
		return StatusRecibo.NOEXIGIBLE;
	}
	
	public static String getStatusAmortiza(SqlAmortizaciones amortiza)
	{
		return getStatus(amortiza).getStatus();
	}

	/**
	 * obtiene el cobro total sobre la amortizacion 
	 * @param amortiza
	 * @return
	 */
	public static double getCobradoAmortiza(SqlAmortizaciones amortiza)
	{
		double ca = 0;
		ca += amortiza.getCobroAmortizacionIn() != null ? amortiza.getCobroAmortizacionIn() : 0;
		ca += amortiza.getCobroInteresIn() != null ? amortiza.getCobroInteresIn() : 0;
		ca += amortiza.getCobroIvaIn() != null ? amortiza.getCobroIvaIn() : 0;
		ca += amortiza.getCobroAmortizacionOut() != null ? amortiza.getCobroAmortizacionOut() : 0;
		ca += amortiza.getCobroInteresOut() != null ? amortiza.getCobroInteresOut() : 0;
		ca += amortiza.getCobroIvaOut() != null ? amortiza.getCobroIvaOut() : 0;
		return ca;
	}

	/**
	 * obtiene el cobro total sobre la penalizacion 
	 * @param amortiza
	 * @return
	 */
	public static double getCobradoPena(SqlAmortizaciones amortiza)
	{
		double cp = 0;
		cp += amortiza.getCobroIvaPenaIn() != null ? amortiza.getCobroIvaPenaIn() : 0;
		cp += amortiza.getCobroPenaIn() != null ? amortiza.getCobroPenaIn() : 0;
		cp += amortiza.getCobroIvaPenaOut() != null ? amortiza.getCobroIvaPenaOut() : 0;
		cp += amortiza.getCobroPenaOut() != null ? amortiza.getCobroPenaOut() : 0;
		return cp;	
	}
}
