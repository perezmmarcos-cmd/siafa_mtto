package finanmadrid.dominio.operacionesFinanmadrid;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.beans.amortizador.Aplazable;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.beans.amortizador.PaysExtraBean;
import finanmadrid.beans.apertura.cotizador.CotizadorBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.seguros.ConstantesSeguros;
import finanmadrid.exceptions.CotizadorException;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.pojo.CatParametros;

public class AmortizaManejador extends SiafaManejador implements AmortizaService {

	public void iniCotiza(CotizadorBean bean)
	{
		if(bean.getAmortiza() == null)
			bean.setAmortiza(new AmortizadorBean());
		bean.getAmortiza().setTasa(bean.getAmortiza().getTasa()/100);
		bean.getAmortiza().setMonFinan(bean.getMontoFinanciado());
		//bean.getAmortiza().setPlazo(bean.getPlazo().intValue());
	}
	
	/**
	 * generar mensualidad
	 * @param object
	 * @param bExtra
	 */
	public void genMensual(ValueObject object, boolean bExtra){
		AmortizadorBean bean = (AmortizadorBean) object;
		double monFinan = bean.getMonFinan();
		double iva = bean.getIva();
		int plazo = bean.getPlazo();
		double varia = bean.getVaria();
		if(!bExtra)
			varia = 0;
		double mens = 0;
		
		Double mensSeguroVidaDoceMeses = null;
		Double mensSeguroAutoDoceMeses = null;
		Double mensSeguroVidaVariaMes = null;
		Double mensSeguroAutoVariaMes = null;
		
		Double mensSeguroAutoDoceMesesSubsecuente = null;
		Double mensSeguroAutoVariaMesSubsecuente = null;

		
		double mensSeguroVidaFinalDoceMeses = 0.0;
		double mensSeguroAutoFinalDoceMeses = 0.0;
		double mensSeguroVidaFinalVariaMes = 0.0;
		double mensSeguroAutoFinalVariaMes = 0.0;
		
		double mensSeguroAutoFinalDoceMesesSubsecuente = 0.0;
		double mensSeguroAutoFinalVariaMesSubsecuente = 0.0;

		
		double constante12 = 0;
		double divisionResultado = 0.0; 
		long   determinaDecimal = 0;
		long   valorEntero = 0;
		long   tamanioUltimaTabla = 0;
		long   totalTablasParaConstruir = 0;

		
		if(bean.getTasa() > 0) {
			
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getDescripcion().equals(bean.getTipoPoliza())){

				//Determina configuracion de tablas a 12 meses y tabla residual
				//plazo = 59;//bean.getPlazo();//59
				constante12 = ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue();
				divisionResultado = plazo /constante12;
				determinaDecimal = (long)divisionResultado;
				valorEntero = determinaDecimal * (long)constante12;
				tamanioUltimaTabla = plazo - valorEntero;
				totalTablasParaConstruir = determinaDecimal; 
				
				monFinan = monFinan - (bean.getImporteSeguroVidaDoceMeses()==null?0.0:bean.getImporteSeguroVidaDoceMeses());
				
				if(bean.isSeguroContadoActivo() == true) {
					if(bean.getImporteSeguroExternoDoceMeses() > 0.0 && bean.isSeguroExternoActivo() == false ) {
						monFinan = monFinan - (bean.getImporteSeguroExternoDoceMeses()==null?0.0:bean.getImporteSeguroExternoDoceMeses());
					}else {
						monFinan = monFinan - (bean.getImporteSeguroAutoDoceMeses()==null?0.0:bean.getImporteSeguroAutoDoceMeses());
					}
				}
				
				mens = Parser.round((monFinan - varia) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -plazo)) / (bean.getTasa() * (1+(iva))/12)));
				
				//mensualidad vida y auto 12 meses
				mensSeguroVidaDoceMeses = Parser.round(((bean.getImporteSeguroVidaDoceMeses()==null?0.0:bean.getImporteSeguroVidaDoceMeses()) - 0.0) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue())) / (bean.getTasa() * (1+(iva))/12)));
				
				if(bean.getImporteSeguroExternoDoceMeses() > 0.0 && bean.isSeguroExternoActivo() == false ) {
					mensSeguroAutoDoceMeses = Parser.round(((bean.getImporteSeguroExternoDoceMeses()==null?0.0:bean.getImporteSeguroExternoDoceMeses()) - 0.0) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue())) / (bean.getTasa() * (1+(iva))/12)));
				}else {
					mensSeguroAutoDoceMeses = Parser.round(((bean.getImporteSeguroAutoDoceMeses()==null?0.0:bean.getImporteSeguroAutoDoceMeses()) - 0.0) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue())) / (bean.getTasa() * (1+(iva))/12)));

				}
				
				//mensualidad de residuos vida y auto
				if(tamanioUltimaTabla >= 6 ) {
					//en mensualidad residual de VIDA se coloca el importe de seguro de vida a 12 meses
					mensSeguroVidaVariaMes = Parser.round(((bean.getImporteSeguroVidaDoceMeses()==null?0.0:bean.getImporteSeguroVidaDoceMeses()) - 0.0) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -tamanioUltimaTabla)) / (bean.getTasa() * (1+(iva))/12)));
					//en mensualidad residual de AUTO se coloca el importe de seguro de vida a 12 subsecuentes
					if(bean.getImporteSeguroExternoDoceMeses() > 0.0 && bean.isSeguroExternoActivo() == false ) {
						mensSeguroAutoVariaMes = Parser.round(((bean.getImporteSeguroAutoDoceMesesSubsecuente()==null?0.0:bean.getImporteSeguroAutoDoceMesesSubsecuente()) - 0.0) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -tamanioUltimaTabla)) / (bean.getTasa() * (1+(iva))/12)));
					}else {
						mensSeguroAutoVariaMes = Parser.round(((bean.getImporteSeguroAutoDoceMesesSubsecuente()==null?0.0:bean.getImporteSeguroAutoDoceMesesSubsecuente()) - 0.0) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -tamanioUltimaTabla)) / (bean.getTasa() * (1+(iva))/12)));
					}
				
					bean.setImporteSeguroAutoResiduoMeses(bean.getImporteSeguroAutoDoceMesesSubsecuente()==null?0.0:bean.getImporteSeguroAutoDoceMesesSubsecuente());
					bean.setImporteSeguroVidaResiduoMeses((bean.getImporteSeguroVidaDoceMeses()==null?0.0:bean.getImporteSeguroVidaDoceMeses()));

					
				}else {
					//en mensualidad residual de VIDA se coloca CERO PARA QUE SEGUROS RENUEVE LA POLIZA
					mensSeguroVidaVariaMes = Parser.round((0.0 - 0.0) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -tamanioUltimaTabla)) / (bean.getTasa() * (1+(iva))/12)));
					//en mensualidad residual de AUTO se coloca CERO PARA QUE SEGUROS RENUEVE LA POLIZA
					if(bean.getImporteSeguroExternoDoceMeses() > 0.0 && bean.isSeguroExternoActivo() == false ) {
						mensSeguroAutoVariaMes = Parser.round((0.0 - 0.0) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -tamanioUltimaTabla)) / (bean.getTasa() * (1+(iva))/12)));
					}else {
						mensSeguroAutoVariaMes = Parser.round((0.0 - 0.0) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -tamanioUltimaTabla)) / (bean.getTasa() * (1+(iva))/12)));
					}

					bean.setImporteSeguroAutoResiduoMeses(0.0);
					bean.setImporteSeguroVidaResiduoMeses(0.0);
				}
				
				//mensualidad auto 12 subsecuentes solo para seguro de auto
				mensSeguroAutoDoceMesesSubsecuente = Parser.round(((bean.getImporteSeguroAutoDoceMesesSubsecuente()==null?0.0:bean.getImporteSeguroAutoDoceMesesSubsecuente()) - 0.0) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue())) / (bean.getTasa() * (1+(iva))/12)));
				//mensSeguroAutoVariaMesSubsecuente = Parser.round((0.0 - 0.0) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -tamanioUltimaTabla)) / (bean.getTasa() * (1+(iva))/12)));
			
				bean.setPlazoTablaResiduo(tamanioUltimaTabla);
				
			}else{
				mens = Parser.round((monFinan - varia) / ((1 -Math.pow((1+(bean.getTasa() * (1+ (iva))/12)), -plazo)) / (bean.getTasa() * (1+(iva))/12)));
			}
			
		}else {
			mens = monFinan / plazo;
		}
		
		
		if(TipoPolizaCotizador.ANUAL_NIVELADO.getDescripcion().equals(bean.getTipoPoliza())){
			mens++;
			mens = (int)mens;
			
			//MENSUALIDAD 12 meses VIDA Y AUTO SERAN CERO
			
			mensSeguroVidaFinalDoceMeses = mensSeguroVidaDoceMeses.doubleValue();
			mensSeguroVidaFinalDoceMeses++;
			mensSeguroVidaFinalDoceMeses = (int)mensSeguroVidaFinalDoceMeses;
			bean.setMensualidadSeguroVidaDoceMeses((mensSeguroVidaFinalDoceMeses==1?0.0:new Double(mensSeguroVidaFinalDoceMeses)));
			
			mensSeguroAutoFinalDoceMeses = mensSeguroAutoDoceMeses.doubleValue();
			mensSeguroAutoFinalDoceMeses++;
			mensSeguroAutoFinalDoceMeses = (int)mensSeguroAutoFinalDoceMeses;
			bean.setMensualidadSeguroAutoDoceMeses((mensSeguroAutoFinalDoceMeses==1?0.0:new Double(mensSeguroAutoFinalDoceMeses)));
			
			//MENSUALIDAD RESIDUAL VIDA Y AUTO SERAN CERO
			mensSeguroVidaFinalVariaMes = mensSeguroVidaVariaMes.doubleValue();
			mensSeguroVidaFinalVariaMes++;
			mensSeguroVidaFinalVariaMes = (int)mensSeguroVidaFinalVariaMes;
			bean.setMensualidadSeguroVidaResiduoMeses((mensSeguroVidaFinalVariaMes==1?0.0:new Double(mensSeguroVidaFinalVariaMes)));
			
			mensSeguroAutoFinalVariaMes = mensSeguroAutoVariaMes.doubleValue();
			mensSeguroAutoFinalVariaMes++;
			mensSeguroAutoFinalVariaMes = (int)mensSeguroAutoFinalVariaMes;
			bean.setMensualidadSeguroAutoResiduoMeses((mensSeguroAutoFinalVariaMes==1?0.0:new Double(mensSeguroAutoFinalVariaMes)));
			
			//MENSUALIDAD 12 y RESIDUAL AUTO PARA SUBSECUENTES
			
			mensSeguroAutoFinalDoceMesesSubsecuente = mensSeguroAutoDoceMesesSubsecuente.doubleValue();
			mensSeguroAutoFinalDoceMesesSubsecuente++;
			mensSeguroAutoFinalDoceMesesSubsecuente = (int)mensSeguroAutoFinalDoceMesesSubsecuente;
			bean.setMensualidadSeguroAutoDoceMesesSubsecuente((mensSeguroAutoFinalDoceMesesSubsecuente==1?0.0:new Double(mensSeguroAutoFinalDoceMesesSubsecuente)));
			
//			mensSeguroAutoFinalVariaMesSubsecuente = mensSeguroAutoVariaMesSubsecuente.doubleValue();
//			mensSeguroAutoFinalVariaMesSubsecuente++;
//			mensSeguroAutoFinalVariaMesSubsecuente = (int)mensSeguroAutoFinalVariaMesSubsecuente;
			//bean.setMensualidadSeguroAutoResiduoMesesSubsecuente((mensSeguroAutoFinalVariaMesSubsecuente==1?0.0:new Double(mensSeguroAutoFinalVariaMesSubsecuente)));
			
			
			mens = mens + ((mensSeguroVidaFinalDoceMeses==1?0.0:new Double(mensSeguroVidaFinalDoceMeses))) + ((mensSeguroAutoFinalDoceMeses==1?0.0:new Double(mensSeguroAutoFinalDoceMeses)));
		}else{
			mens++;
			mens = (int)mens;
			
		}
		
		CatParametrosExtDAO catParametros = new CatParametrosExtDAO();
		CatParametros dato =catParametros.findParam(SiafaConstantes.CANDADO_CUOTA_MINIMA);
		if("ACTIVO".equals(dato.getValor())){
			if(mens < DataHard.CUOTA_MINIMA)
				return;				
		}
		
		if(bExtra){
			bean.setMensExt(mens);
			return;
		}
		bean.setMens(mens);		
	}
	
	public void genMensualExtra(AmortizadorBean bean) throws CotizadorException
	{
		genMensualExtra(bean,true);
	}
	
	/**
	 * genera la mensualidad considerando los pagos extraordinarios
	 * @param object
	 * @param init define si la mensualidad es por una apertura de credito
	 */
	public void genMensualExtra(AmortizadorBean bean, boolean init) throws CotizadorException
	{
		//AmortizadorBean bean = (AmortizadorBean) object;
		//if(!bean.getMsg().equals(""))return;
		
		if(bean.getPagos()==null)
		{
			bean.setPagos(new ArrayList<PagoBean>());
			iniPagos(new Long(bean.getPlazo()), bean.getPagos());
		}
		mkVaria(bean);
		if(init)
			rules(bean);
		genMensual(bean,true);		
		if(bean.getMensExt() < DataHard.CUOTA_MINIMA) //cuota minima
		{
			lastPay(bean);
			if(bean.getVaria() > 0)
				genMensualExtra(bean);
			else
				bean.setMensExt(DataHard.CUOTA_MINIMA);
			throw new CotizadorException("Cuota invalida");
		}
	}
	
	public void iniPagos(Long plazo, List<PagoBean> pagos)
	{
		if(pagos == null)
			pagos = new ArrayList<PagoBean>();
		if(plazo == null)
			return;
		while(plazo < pagos.size())
		{
			pagos.remove(pagos.size() - 1);
		}			
		while(plazo > pagos.size())
		{
			pagos.add(new PagoBean());
		}
	}
	
	public void mkVaria(AmortizadorBean bean)
	{
		bean.setVaria(0);
		for(int i = 0; i < bean.getPlazo() && i < bean.getPagos().size(); i++)
		{
			PagoBean pago = (PagoBean)bean.getPagos().get(i);
//			if( pago.getExtra()>0)
//				System.out.println("extra");
			bean.setVaria(bean.getVaria() + pago.getExtra()/Math.pow((1 +(bean.getTasa()) * (1 +(bean.getIva()))/12), i+1));
        }
	}
	
	/**
	 * verifica si hay pagos extraordinarios y sus condiciones
	 * @param object
	 */
	private void rules(ValueObject object) throws CotizadorException
	{
		AmortizadorBean bean = (AmortizadorBean)object;
		if(bean.getVaria() == 0)
			return;
		maxPEAnual(object);
		firstPay(object);
		perFinan(object);
		givenPay(object);
	}
	
	/**
	 * maximo numero de pagos extraordinarios anuales
	 * @param object
	 */
	private void maxPEAnual(ValueObject object) throws CotizadorException
	{
		AmortizadorBean bean = (AmortizadorBean) object;
		int lim = PaysExtraBean.NUMERO_PAGOS; // limit payments per year
		//pAnual counter pays for year    //month counter months of year
		for(int i = 0, inx = 1, pAnual = 0, month = 0; i < bean.getPagos().size(); i++, month++, inx++)
		{
			if(month == 12)
			{
				month = 0;
				pAnual = 0;
			}				
			if(bean.getPagos().get(i).getExtra() > 0)
				pAnual ++;
			if(pAnual > lim && bean.getPagos().get(i).getExtra() > 0)
			{
				throw new CotizadorException(" Pago: " + inx + " Limite anual excedido");
			}
		}	
	}
	
	/**
	 * 	valida primer pago
	 * @param object
	 */
		private void firstPay(ValueObject object) throws CotizadorException 
		{
			AmortizadorBean bean = (AmortizadorBean) object;
			int lim = PaysExtraBean.PRIMER_PAGO; //limit first payment
			for(int i = 0, inx =1; i < bean.getPagos().size(); i++, inx++)
			{
				if(bean.getPagos().get(i).getExtra() > 0 && i < lim)
					return;
				if(i >= lim && bean.getPagos().get(i).getExtra() > 0)
				{
					throw new CotizadorException(" Pago: " + inx + " Excede limite primer pago");
				}
			}
		}

	/**
	 * maximo porcentage del monto financiado en pagos extraordinario
	 * @param object
	 */
	private void perFinan(ValueObject object) throws CotizadorException 
	{
		AmortizadorBean bean = (AmortizadorBean) object;
		int lim = PaysExtraBean.PORCENTAJE_PAGO; //limit percentage payment
		double payExt = 0.0; 
		double monFinan = bean.getMonFinan();
		for(int i = 0, inx=1; i < bean.getPagos().size(); i++,inx++)
		{
			payExt += bean.getPagos().get(i).getExtra();
			if( monFinan * lim / 100 < payExt)
			{
				throw new CotizadorException(" Pago: " + inx + " Monto pagos extraordinario excedido");
			}
		}
	}
		
	/**
	 * limite dado por el primer año
	 * @param object
	 */
	private void givenPay(ValueObject object) throws CotizadorException
	{
		AmortizadorBean bean = (AmortizadorBean) object;
		double payed = 0.0;
		double acum = 0.0; // payment per year after first year
		for(int i = 0, month = 0, inx=1; i < bean.getPagos().size(); i++, month++, inx++)
		{
			if( month== 12)
			{
				month = 0;
				acum = 0;
			}
			if(i < 12)
			{
				payed += bean.getPagos().get(i).getExtra();
				month--;
				continue;
			}
			acum += bean.getPagos().get(i).getExtra();
			if(acum > payed) {
				throw new CotizadorException("Pago: " + inx + " Pagos anuales excedidos");
			}	
		}
	}
	
	private void lastPay(ValueObject object) //ajuste para cuota minima
	{
		AmortizadorBean bean = (AmortizadorBean) object;
		for(int i = bean.getPagos().size() -1; i>=0; i-- )
		{
			PagoBean pago = (PagoBean) bean.getPagos().get(i);
			if(pago.getExtra() > 0)
			{
				pago.setExtra(0.0);
				bean.getPagos().set(i, pago);
				return;
			}
		}
	}
		
	/**
	 * 
	 * @param bean
	 * @param cal
	 */
	public void setDates(Aplazable bean, Calendar cal) 
	{
		List<PagoBean> pagos = bean.getPagos(); 
		for(PagoBean pago : pagos)
		{
			pago.setInit(cal.getTime());
			cal.add(Calendar.MONTH, 1);
			cal.add(Calendar.DAY_OF_MONTH, -1);
			pago.setFin(cal.getTime());
			cal.add(Calendar.DAY_OF_MONTH, 1);
		}
	}
	
	/**
	 * 
	 * @param object
	 */
	public void mkAmortiza(ValueObject object)
	{
		mkAmortiza(object, true);
	}
	
	/**
	 * crea la amortizacion en una coleccion de objetos PagoBean
	 * @param object - instancia del objeto AmortizadorBean
	 * @param hasPlazo - define si el plazo forzoso en caso contrario termina cuando se acaba el insoluto de las iteraciones
	 */
	public void mkAmortiza(ValueObject object, boolean hasPlazo) {

		AmortizadorBean bean = (AmortizadorBean) object;
		
		double insoluto = bean.getMonFinan();
		double iva = bean.getIva();
		double mensual = bean.getMensExt();
		
		double insolutoVidaDoceMeses = 0.0;
		double insolutoAutoDoceMeses = 0.0;
		
		double mensualVidaDoceMeses = 0.0;
		double mensualAutoDoceMeses = 0.0;
		
		double insolutoVidaResiduoMeses = 0.0;
		double insolutoAutoResiduoMeses = 0.0;
		
		double mensualVidaResiduoMeses = 0.0;
		double mensualAutoResiduoMeses = 0.0;
		
		double insolutoAutoDoceMesesSubsecuente = 0.0;
		//double insolutoAutoResidualSubsecuente = 0.0;

		double mensualAutoDoceMesesSubsecuente = 0.0;
		//double mensualAutoResiduoMesesSubsecuente = 0.0;
		
		if(TipoPolizaCotizador.ANUAL_NIVELADO.getDescripcion().equals(bean.getTipoPoliza())){
			
			//INSOLTO Y MENSUALIDAD PRINCIPAL
			insoluto = insoluto - (bean.getImporteSeguroVidaDoceMeses()==null?0.0:bean.getImporteSeguroVidaDoceMeses());
			if(bean.isSeguroContadoActivo() == true) {
				if(bean.getImporteSeguroExternoDoceMeses() > 0.0 && bean.isSeguroExternoActivo() == false) {
					insoluto = insoluto - (bean.getImporteSeguroExternoDoceMeses()==null?0.0:bean.getImporteSeguroExternoDoceMeses());
				}else {	
					insoluto = insoluto - (bean.getImporteSeguroAutoDoceMeses()==null?0.0:bean.getImporteSeguroAutoDoceMeses());
				}
			}
			bean.setImportePrincipal(insoluto);
			
			mensual = mensual - bean.getMensualidadSeguroVidaDoceMeses();
			mensual = mensual - bean.getMensualidadSeguroAutoDoceMeses();//es la mensualida de auto interno o externo
			
			
			//INSOLTOS Y MENSUALIDADES 12 MESES
			insolutoVidaDoceMeses = (bean.getImporteSeguroVidaDoceMeses()==null?0.0:bean.getImporteSeguroVidaDoceMeses());
			
			if(bean.getImporteSeguroExternoDoceMeses() > 0.0 && bean.isSeguroExternoActivo() == false) {
				insolutoAutoDoceMeses =(bean.getImporteSeguroExternoDoceMeses()==null?0.0:bean.getImporteSeguroExternoDoceMeses());
			}else {	
				insolutoAutoDoceMeses =(bean.getImporteSeguroAutoDoceMeses()==null?0.0:bean.getImporteSeguroAutoDoceMeses());
			}
			
			mensualVidaDoceMeses = bean.getMensualidadSeguroVidaDoceMeses();
			mensualAutoDoceMeses = bean.getMensualidadSeguroAutoDoceMeses();
			
			//INSOLTOS Y MENSUALIDADES DE RESIDUALES VIDA Y AUTO ESTAN EN CEROS
			insolutoVidaResiduoMeses = (bean.getImporteSeguroVidaResiduoMeses()==null?0.0:bean.getImporteSeguroVidaResiduoMeses());
			insolutoAutoResiduoMeses =(bean.getImporteSeguroAutoResiduoMeses()==null?0.0:bean.getImporteSeguroAutoResiduoMeses());
			
			mensualVidaResiduoMeses = bean.getMensualidadSeguroVidaResiduoMeses();
			mensualAutoResiduoMeses = bean.getMensualidadSeguroAutoResiduoMeses();
			
			//INSOLTOS Y MENSUALIDADES 12 MESES SUBSECUENTES
			
			insolutoAutoDoceMesesSubsecuente = (bean.getImporteSeguroAutoDoceMesesSubsecuente()==null?0.0:bean.getImporteSeguroAutoDoceMesesSubsecuente());
			//insolutoAutoResidualSubsecuente = (bean.getImporteSeguroAutoResiduoMesesSubsecuente()==null?0.0:bean.getImporteSeguroAutoResiduoMesesSubsecuente());
			
			mensualAutoDoceMesesSubsecuente = (bean.getMensualidadSeguroAutoDoceMesesSubsecuente()==null?0.0:bean.getMensualidadSeguroAutoDoceMesesSubsecuente());
			//mensualAutoResiduoMesesSubsecuente = (bean.getMensualidadSeguroAutoResiduoMesesSubsecuente()==null?0.0:bean.getMensualidadSeguroAutoResiduoMesesSubsecuente());

			
			long   plazo = 0;
			double constante12 = 0;
			double divisionResultado = 0.0; 
			long   determinaDecimal = 0;
			long   valorEntero = 0;
			long   tamanioUltimaTabla = 0;
			long   totalTablasParaConstruir = 0;
			//double determinaTablaExtra = 0.0;
			
			//Determina configuracion de tablas a 12 meses y tabla residual
			plazo = bean.getPlazo();//59
			constante12 = ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue();
			divisionResultado = plazo /constante12;
			determinaDecimal = (long)divisionResultado;
			valorEntero = determinaDecimal * (long)constante12;
			tamanioUltimaTabla = plazo - valorEntero;
			totalTablasParaConstruir = determinaDecimal; 
			
			//TABLAS RESIDUALES DE VIDA Y AUTO (TENTATIVO A DESAPARECER)
			if(tamanioUltimaTabla > 0){
				//TABLA RESIDUAL VIDA
				
				for(int i=bean.getPagosVidaResiduoMeses().size(); i < (int)tamanioUltimaTabla; i++){
					PagoBean pago = new PagoBean();
					bean.getPagosVidaResiduoMeses().add(pago);
				}
				
				
				for (int i = 0; Parser.round(insolutoVidaResiduoMeses) > 0; i++) {
					
					if (hasPlazo && i == tamanioUltimaTabla) {
						break;
					} else if (!hasPlazo && i >= tamanioUltimaTabla) {
						bean.getPagosVidaResiduoMeses().add(new PagoBean());
					}
					
					PagoBean pago = (PagoBean) bean.getPagosVidaResiduoMeses().get(i);
					pago.setInx(i + 1);
					pago.setInsol(Parser.round(insolutoVidaResiduoMeses));
					pago.setInter(Parser.round(insolutoVidaResiduoMeses * bean.getTasa() / 12));
					pago.setIva(Parser.round(pago.getInter() * iva));
					pago.setMensual(Parser.round(mensualVidaResiduoMeses));
					pago.setAmor(Parser.round(pago.getMensual() - (pago.getInter() + pago.getIva())));
					if (pago.getAmor() > insolutoVidaResiduoMeses) {
						pago.setAmor(Parser.round(insolutoVidaResiduoMeses));
						pago.setMensual(Parser.round(pago.getAmor() + pago.getInter() + pago.getIva()));
					}
					pago.setMensual(Parser.round(pago.getMensual() + pago.getExtra()));
					insolutoVidaResiduoMeses -= pago.getAmor() + pago.getExtra();
					bean.getPagosVidaResiduoMeses().set(i, pago);
					if (Parser.round(insolutoVidaResiduoMeses) <= 0){
						//bean.setPlazo(i + 1);
									
					}
				}
				if (!bean.getPagosVidaResiduoMeses().isEmpty()){
					for (int i = 0; i < bean.getPagosVidaResiduoMeses().size(); i++) {
						PagoBean pago = bean.getPagosVidaResiduoMeses().get(i);
						if (i >= tamanioUltimaTabla || pago.getAmor() + pago.getInter() + pago.getIva() + pago.getExtra() < 1) {
							bean.getPagosVidaResiduoMeses().remove(i);
							continue;
						}
					}
					lastFixTablaResiduoMesesVida(bean);	
				}
				//TABLA RESIDUAL AUTO
				
				for(int i=bean.getPagosAutoResiduoMeses().size(); i < (int)tamanioUltimaTabla; i++){
					PagoBean pago = new PagoBean();
					bean.getPagosAutoResiduoMeses().add(pago);
				}
				
				for (int i = 0; Parser.round(insolutoAutoResiduoMeses ) > 0; i++) {
					
					if (hasPlazo && i == tamanioUltimaTabla) {
						break;
					} else if (!hasPlazo && i >= tamanioUltimaTabla) {
						bean.getPagosAutoResiduoMeses().add(new PagoBean());
					}
					
					PagoBean pago = (PagoBean) bean.getPagosAutoResiduoMeses().get(i);
					pago.setInx(i + 1);
					pago.setInsol(Parser.round(insolutoAutoResiduoMeses));
					pago.setInter(Parser.round(insolutoAutoResiduoMeses * bean.getTasa() / 12));
					pago.setIva(Parser.round(pago.getInter() * iva));
					pago.setMensual(Parser.round(mensualAutoResiduoMeses));
					pago.setAmor(Parser.round(pago.getMensual() - (pago.getInter() + pago.getIva())));
					if (pago.getAmor() > insolutoAutoResiduoMeses) {
						pago.setAmor(Parser.round(insolutoAutoResiduoMeses));
						pago.setMensual(Parser.round(pago.getAmor() + pago.getInter() + pago.getIva()));
					}
					pago.setMensual(Parser.round(pago.getMensual() + pago.getExtra()));
					insolutoAutoResiduoMeses -= pago.getAmor() + pago.getExtra();
					bean.getPagosAutoResiduoMeses().set(i, pago);
					if (Parser.round(insolutoAutoResiduoMeses) <= 0){
						//bean.setPlazo(i + 1);
									
					}
				}
				if (!bean.getPagosAutoResiduoMeses().isEmpty()){
					for (int i = 0; i < bean.getPagosAutoResiduoMeses().size(); i++) {
						PagoBean pago = bean.getPagosAutoResiduoMeses().get(i);
						if (i >= tamanioUltimaTabla || pago.getAmor() + pago.getInter() + pago.getIva() + pago.getExtra() < 1) {
							bean.getPagosAutoResiduoMeses().remove(i);
							continue;
						}
					}
					lastFixTablaResiduoMesesAuto(bean);	
				
				}
			}
			//////////////////////////////////////////////////////////////////////////////////////
			
			//tabla base principal a total de plazo
			if(insoluto > 0.0 ) {
				for (int i = 0; Parser.round(insoluto) > 0; i++) {
					
					if (hasPlazo && i == bean.getPlazo()) {
						break;
					} else if (!hasPlazo && i >= bean.getPlazo()) {
						bean.getPagos().add(new PagoBean());
					}
					
					PagoBean pago = (PagoBean) bean.getPagos().get(i);
					pago.setInx(i + 1);
					pago.setInsol(Parser.round(insoluto));
					pago.setInter(Parser.round(insoluto * bean.getTasa() / 12));
					pago.setIva(Parser.round(pago.getInter() * iva));
					pago.setMensual(Parser.round(mensual));
					pago.setAmor(Parser.round(pago.getMensual() - (pago.getInter() + pago.getIva())));
					if (pago.getAmor() > insoluto) {
						pago.setAmor(Parser.round(insoluto));
						pago.setMensual(Parser.round(pago.getAmor() + pago.getInter() + pago.getIva()));
					}
					pago.setMensual(Parser.round(pago.getMensual() + pago.getExtra()));
					insoluto -= pago.getAmor() + pago.getExtra();
					bean.getPagos().set(i, pago);
					if (Parser.round(insoluto) <= 0)
						bean.setPlazo(i + 1);
				}
				if (bean.getPagos() == null){
					return;
				}
				for (int i = 0; i < bean.getPagos().size(); i++) {
					PagoBean pago = bean.getPagos().get(i);
					if (i >= bean.getPlazo() || pago.getAmor() + pago.getInter() + pago.getIva() + pago.getExtra() < 1) {
						bean.getPagos().remove(i);
						continue;
					}
				}
				lastFixPrincipal(bean);		
			}
			
			//TABLA 12 MESES VIDA corta
			if(insolutoVidaDoceMeses > 0.0){
				for (int i = 0; Parser.round(insolutoVidaDoceMeses) > 0; i++) {
					if (hasPlazo && i == ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue()) {
						break;
					} else if (!hasPlazo && i >= ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue()) {
						bean.getPagosVidaDoceMeses().add(new PagoBean());
					}
					
					PagoBean pago = (PagoBean) bean.getPagosVidaDoceMeses().get(i);
					pago.setInx(i + 1);
					pago.setInsol(Parser.round(insolutoVidaDoceMeses));
					pago.setInter(Parser.round(insolutoVidaDoceMeses * bean.getTasa() / 12));
					pago.setIva(Parser.round(pago.getInter() * iva));
					pago.setMensual(Parser.round(mensualVidaDoceMeses));
					pago.setAmor(Parser.round(pago.getMensual() - (pago.getInter() + pago.getIva())));
					if (pago.getAmor() > insolutoVidaDoceMeses) {
						pago.setAmor(Parser.round(insolutoVidaDoceMeses));
						pago.setMensual(Parser.round(pago.getAmor() + pago.getInter() + pago.getIva()));
					}
					pago.setMensual(Parser.round(pago.getMensual() + pago.getExtra()));
					insolutoVidaDoceMeses -= pago.getAmor() + pago.getExtra();
					bean.getPagosVidaDoceMeses().set(i, pago);
					if (Parser.round(insolutoVidaDoceMeses) <= 0){
						//bean.setPlazo(i + 1);
									
					}
				}
				if (!bean.getPagosVidaDoceMeses().isEmpty()){
					for (int i = 0; i < bean.getPagosVidaDoceMeses().size(); i++) {
						PagoBean pago = bean.getPagosVidaDoceMeses().get(i);
						if (i >= ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue() || pago.getAmor() + pago.getInter() + pago.getIva() + pago.getExtra() < 1) {
							bean.getPagosVidaDoceMeses().remove(i);
							continue;
						}
					}
				}
				lastFixTablaDoceMesesVida(bean);				
			}
			
			//TABLA 12 MESES AUTO corta
			if(insolutoAutoDoceMeses > 0.0){

				for (int i = 0; Parser.round(insolutoAutoDoceMeses) > 0; i++) {
					if (hasPlazo && i == ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue()) {
						break;
					} else if (!hasPlazo && i >= ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue()) {
						bean.getPagosAutoDoceMeses().add(new PagoBean());
					}
					
					PagoBean pago = (PagoBean) bean.getPagosAutoDoceMeses().get(i);
					pago.setInx(i + 1);
					pago.setInsol(Parser.round(insolutoAutoDoceMeses));
					pago.setInter(Parser.round(insolutoAutoDoceMeses * bean.getTasa() / 12));
					pago.setIva(Parser.round(pago.getInter() * iva));
					pago.setMensual(Parser.round(mensualAutoDoceMeses));
					pago.setAmor(Parser.round(pago.getMensual() - (pago.getInter() + pago.getIva())));
					if (pago.getAmor() > insolutoAutoDoceMeses) {
						pago.setAmor(Parser.round(insolutoAutoDoceMeses));
						pago.setMensual(Parser.round(pago.getAmor() + pago.getInter() + pago.getIva()));
					}
					pago.setMensual(Parser.round(pago.getMensual() + pago.getExtra()));
					insolutoAutoDoceMeses -= pago.getAmor() + pago.getExtra();
					bean.getPagosAutoDoceMeses().set(i, pago);
					if (Parser.round(insolutoAutoDoceMeses) <= 0){
						//bean.setPlazo(i + 1);
									
					}
				}
				if (!bean.getPagosAutoDoceMeses().isEmpty()){
					for (int i = 0; i < bean.getPagosAutoDoceMeses().size(); i++) {
						PagoBean pago = bean.getPagosAutoDoceMeses().get(i);
						if (i >= ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue() || pago.getAmor() + pago.getInter() + pago.getIva() + pago.getExtra() < 1) {
							bean.getPagosAutoDoceMeses().remove(i);
							continue;
						}
					}
					lastFixTablaDoceMesesAuto(bean);
				}
				
			}
			
			//TABLA 12 MESES AUTO corta para SUBSECUENTES
			if(insolutoAutoDoceMesesSubsecuente > 0.0){

				for (int i = 0; Parser.round(insolutoAutoDoceMesesSubsecuente) > 0; i++) {
					if (hasPlazo && i == ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue()) {
						break;
					} else if (!hasPlazo && i >= ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue()) {
						bean.getPagosAutoDoceMesesSubsecuente().add(new PagoBean());
					}
					
					PagoBean pago = (PagoBean) bean.getPagosAutoDoceMesesSubsecuente().get(i);
					pago.setInx(i + 1);
					pago.setInsol(Parser.round(insolutoAutoDoceMesesSubsecuente));
					pago.setInter(Parser.round(insolutoAutoDoceMesesSubsecuente * bean.getTasa() / 12));
					pago.setIva(Parser.round(pago.getInter() * iva));
					pago.setMensual(Parser.round(mensualAutoDoceMesesSubsecuente));
					pago.setAmor(Parser.round(pago.getMensual() - (pago.getInter() + pago.getIva())));
					if (pago.getAmor() > insolutoAutoDoceMesesSubsecuente) {
						pago.setAmor(Parser.round(insolutoAutoDoceMesesSubsecuente));
						pago.setMensual(Parser.round(pago.getAmor() + pago.getInter() + pago.getIva()));
					}
					pago.setMensual(Parser.round(pago.getMensual() + pago.getExtra()));
					insolutoAutoDoceMesesSubsecuente -= pago.getAmor() + pago.getExtra();
					bean.getPagosAutoDoceMesesSubsecuente().set(i, pago);
					if (Parser.round(insolutoAutoDoceMesesSubsecuente) <= 0){
						//bean.setPlazo(i + 1);
									
					}
				}
				if (!bean.getPagosAutoDoceMesesSubsecuente().isEmpty()){
					for (int i = 0; i < bean.getPagosAutoDoceMesesSubsecuente().size(); i++) {
						PagoBean pago = bean.getPagosAutoDoceMesesSubsecuente().get(i);
						if (i >= ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue() || pago.getAmor() + pago.getInter() + pago.getIva() + pago.getExtra() < 1) {
							bean.getPagosAutoDoceMesesSubsecuente().remove(i);
							continue;
						}
					}
					lastFixTablaDoceMesesAutoSubsecuentes(bean);
				}
				
			}
			
			

			//tabla completa vida mediante segmentos de tabla corta de 12 meses
			List<PagoBean> tablaFinalVida = new ArrayList<PagoBean>();
			List<PagoBean> tablaIntermediaVidaDoce = new ArrayList<PagoBean>();
			tablaIntermediaVidaDoce.addAll(bean.getPagosVidaDoceMeses());
			
			int controlRecibosVida = 0;
			int controlRecibosVidaMemoria = 0;
			
			for (int i = 0; i < totalTablasParaConstruir; i++) {
				for (PagoBean element : tablaIntermediaVidaDoce) {
					
					PagoBean pagoBean = new PagoBean();
					controlRecibosVida++;
					
					pagoBean.setAmor(element.getAmor());
					pagoBean.setExtra(element.getExtra());
					pagoBean.setFin(element.getFin());
					pagoBean.setInit(element.getInit());
					pagoBean.setInsol(element.getInsol());
					pagoBean.setInter(element.getInter());
					pagoBean.setInx(controlRecibosVida);
					pagoBean.setIva(element.getIva());
					pagoBean.setMensual(element.getMensual());
					tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
					controlRecibosVidaMemoria++;
				}
				
			}	
			
			//tabla completa vida mediante segmentos de tabla corta de residuo
			List<PagoBean> tablaIntermediaVidaResiduo = new ArrayList<PagoBean>();
			tablaIntermediaVidaResiduo.addAll(bean.getPagosVidaResiduoMeses());
			
			if(!tablaIntermediaVidaResiduo.isEmpty()){
				for (PagoBean element : tablaIntermediaVidaResiduo) {
					PagoBean pagoBean = new PagoBean();
					controlRecibosVida++;
					pagoBean.setAmor(element.getAmor());
					pagoBean.setExtra(element.getExtra());
					pagoBean.setFin(element.getFin());
					pagoBean.setInit(element.getInit());
					pagoBean.setInsol(element.getInsol());
					pagoBean.setInter(element.getInter());
					pagoBean.setInx(controlRecibosVida);
					pagoBean.setIva(element.getIva());
					pagoBean.setMensual(element.getMensual());
					tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
					controlRecibosVidaMemoria++;
				}
			}
			
			//tabla completa auto mediante segmentos de tabla corta de 12 meses
			List<PagoBean> tablaFinalAuto = new ArrayList<PagoBean>();
			List<PagoBean> tablaIntermediaAutoDoce = new ArrayList<PagoBean>();
			tablaIntermediaAutoDoce.addAll(bean.getPagosAutoDoceMeses());
			
			int controlRecibosAuto = 0;
			int controlRecibosAutoMemoria = 0;
			
			for (int i = 0; i < SiafaConstantes.UNO_LONG; i++) {
				for (PagoBean element : tablaIntermediaAutoDoce) {
					PagoBean pagoBean = new PagoBean();
					controlRecibosAuto++;
					pagoBean.setAmor(element.getAmor());
					pagoBean.setExtra(element.getExtra());
					pagoBean.setFin(element.getFin());
					pagoBean.setInit(element.getInit());
					pagoBean.setInsol(element.getInsol());
					pagoBean.setInter(element.getInter());
					pagoBean.setInx(controlRecibosAuto);
					pagoBean.setIva(element.getIva());
					pagoBean.setMensual(element.getMensual());
					tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
					controlRecibosAutoMemoria++;
				}
			}	
			
			List<PagoBean> tablaIntermediaAutoDoceSubsecuente = new ArrayList<PagoBean>();
			tablaIntermediaAutoDoceSubsecuente.addAll(bean.getPagosAutoDoceMesesSubsecuente());
			
			for (int i = 0; i < totalTablasParaConstruir-SiafaConstantes.UNO_LONG; i++) {
				for (PagoBean element : tablaIntermediaAutoDoceSubsecuente) {
					PagoBean pagoBean = new PagoBean();
					controlRecibosAuto++;
					pagoBean.setAmor(element.getAmor());
					pagoBean.setExtra(element.getExtra());
					pagoBean.setFin(element.getFin());
					pagoBean.setInit(element.getInit());
					pagoBean.setInsol(element.getInsol());
					pagoBean.setInter(element.getInter());
					pagoBean.setInx(controlRecibosAuto);
					pagoBean.setIva(element.getIva());
					pagoBean.setMensual(element.getMensual());
					tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
					controlRecibosAutoMemoria++;
				}
			}	
			
			
			//tabla completa auto mediante segmentos de tabla corta residuo
			List<PagoBean> tablaIntermediaAutoResiduo = new ArrayList<PagoBean>();
			tablaIntermediaAutoResiduo.addAll(bean.getPagosAutoResiduoMeses());
			
			if(!tablaIntermediaAutoResiduo.isEmpty()){
				for (PagoBean element : tablaIntermediaAutoResiduo) {
					PagoBean pagoBean = new PagoBean();
					controlRecibosAuto++;
					pagoBean.setAmor(element.getAmor());
					pagoBean.setExtra(element.getExtra());
					pagoBean.setFin(element.getFin());
					pagoBean.setInit(element.getInit());
					pagoBean.setInsol(element.getInsol());
					pagoBean.setInter(element.getInter());
					pagoBean.setInx(controlRecibosAuto);
					pagoBean.setIva(element.getIva());
					pagoBean.setMensual(element.getMensual());
					tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
					controlRecibosAutoMemoria++;
				}
			}
			
			//exentar los primeros 12 meses de tabla de auto
			if(bean.isSeguroContadoActivo() == false || bean.isSeguroExternoActivo() == true  || bean.isSeguroGratisActivo() == true ){
				if(!tablaFinalAuto.isEmpty()){
					for (PagoBean pagoBean : tablaFinalAuto) {
						if(pagoBean.getInx() == 1 || pagoBean.getInx() == 2 ||pagoBean.getInx() == 3 ||pagoBean.getInx() == 4 ||pagoBean.getInx() == 5 ||pagoBean.getInx() == 6 ||
								pagoBean.getInx() == 7 ||pagoBean.getInx() == 8 ||pagoBean.getInx() == 9 ||pagoBean.getInx() == 10 ||pagoBean.getInx() == 11 ||pagoBean.getInx() == 12){
							pagoBean.setAmor(0.0);
							pagoBean.setExtra(0.0);
							//pagoBean.setFin(element.getFin());
							//pagoBean.setInit(element.getInit());
							pagoBean.setInsol(0.0);
							pagoBean.setInter(0.0);
							//pagoBean.setInx(controlRecibosAuto);
							pagoBean.setIva(0.0);
							pagoBean.setMensual(0.0);
						}
					}
				}
			}
			
			
			
			System.out.println("tabla base......................................");
			
			for (PagoBean element : bean.getPagos()) {
				System.out.println(""+element.getInx()+" : "+Parser.round2(element.getInsol())+" : "+Parser.round2(element.getAmor())+" : "+Parser.round2(element.getInter())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getMensual()));
//				System.out.println("insolu_ "+element.getInsol());
//				System.out.println("amorti_ "+element.getAmor());
//				System.out.println("intere_ "+element.getInter());
//				System.out.println("ivaaaa_ "+element.getIva());
//				System.out.println("mensua_ "+element.getMensual());
			}

			System.out.println("tabla vida 12......................................");
			
			for (PagoBean element : tablaFinalVida) {
				System.out.println(""+element.getInx()+" : "+Parser.round2(element.getInsol())+" : "+Parser.round2(element.getAmor())+" : "+Parser.round2(element.getInter())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getMensual()));
//				System.out.println("insolu_ "+element.getInsol());
//				System.out.println("amorti_ "+element.getAmor());
//				System.out.println("intere_ "+element.getInter());
//				System.out.println("ivaaaa_ "+element.getIva());
//				System.out.println("mensua_ "+element.getMensual());
			}
			
			System.out.println("tabla auto 12......................................");
			
			for (PagoBean element : tablaFinalAuto) {
				System.out.println(""+element.getInx()+" : "+Parser.round2(element.getInsol())+" : "+Parser.round2(element.getAmor())+" : "+Parser.round2(element.getInter())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getMensual()));
//				System.out.println("insolu_ "+element.getInsol());
//				System.out.println("amorti_ "+element.getAmor());
//				System.out.println("intere_ "+element.getInter());
//				System.out.println("ivaaaa_ "+element.getIva());
//				System.out.println("mensua_ "+element.getMensual());
			}
			
			
			System.out.println("sumar tabla base con tabla vida......................................");
			
			//suma por recibo de tabla base contra tabla de vida
			for (PagoBean element : bean.getPagos()) {
				for (PagoBean elementVida : tablaFinalVida) {
					if(element.getInx() == elementVida.getInx() ){
						element.setAmor(Parser.round2(element.getAmor())+elementVida.getAmor());
						element.setExtra(Parser.round2(element.getExtra()+elementVida.getExtra()));
						//pagoBean.setFin(null);
						//pagoBean.setInit(null);
						element.setInsol(Parser.round2(element.getInsol()+elementVida.getInsol()));
						element.setInter(Parser.round2(element.getInter()+elementVida.getInter()));
						//pagoBean.setInx(inx);
						element.setIva(Parser.round2(element.getIva()+elementVida.getIva()));
						element.setMensual(Parser.round2(element.getMensual()+elementVida.getMensual()));							
					}
				}
			}
			
			System.out.println("sumar tabla base con tabla auto......................................");
			
			//suma por recibo de tabla base contra tabla de auto
			for (PagoBean element : bean.getPagos()) {
				for (PagoBean elementAuto : tablaFinalAuto) {
					if(element.getInx() == elementAuto.getInx() ){
						element.setAmor(Parser.round2(element.getAmor()+elementAuto.getAmor()));
						element.setExtra(Parser.round2(element.getExtra()+elementAuto.getExtra()));
						//pagoBean.setFin(null);
						//pagoBean.setInit(null);
						element.setInsol(Parser.round2(element.getInsol()+elementAuto.getInsol()));
						element.setInter(Parser.round2(element.getInter()+elementAuto.getInter()));
						//pagoBean.setInx(inx);
						element.setIva(Parser.round2(element.getIva()+elementAuto.getIva()));
						element.setMensual(Parser.round2(element.getMensual()+elementAuto.getMensual()));							
					}
				}
			}
			
			
			System.out.println("tabla FINAL sumada");
			
			for (PagoBean element : bean.getPagos()) {
				System.out.println(""+element.getInx()+" : "+Parser.round2(element.getInsol())+" : "+Parser.round2(element.getAmor())+" : "+Parser.round2(element.getInter())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getMensual()));
//				System.out.println("insolu_ "+element.getInsol());
//				System.out.println("amorti_ "+element.getAmor());
//				System.out.println("intere_ "+element.getInter());
//				System.out.println("ivaaaa_ "+element.getIva());
//				System.out.println("mensua_ "+element.getMensual());
			}
			
			System.out.println("hola");
			
		}else {
		
			for(int i=0; Parser.round(insoluto) > 0; i++)
			{
				if(hasPlazo && i == bean.getPlazo()) 
				{
					break;
				} else if(!hasPlazo && i >= bean.getPlazo()){
					bean.getPagos().add(new PagoBean());
				}
				PagoBean pago = (PagoBean) bean.getPagos().get(i);
				pago.setInx(i + 1);
				pago.setInsol(Parser.round(insoluto));
				pago.setInter(Parser.round(insoluto * bean.getTasa() / 12));
				pago.setIva(Parser.round(pago.getInter() * iva));
				pago.setMensual(Parser.round(mensual));
				pago.setAmor(Parser.round(pago.getMensual() - (pago.getInter() + pago.getIva())));
				if(pago.getAmor() > insoluto)
				{
					pago.setAmor(Parser.round(insoluto));
					pago.setMensual(Parser.round(pago.getAmor() + pago.getInter() + pago.getIva()));
				}
				pago.setMensual(Parser.round(pago.getMensual() + pago.getExtra()));
				insoluto -= pago.getAmor() + pago.getExtra();
				bean.getPagos().set(i, pago);
				if(Parser.round(insoluto) <= 0)
					bean.setPlazo(i+1);
				System.out.println("FEchas recibo: " +pago.getInit()+" -- "+pago.getFin()); 
			}
			
			if(bean.getPagos() == null)
				return;
			
			for(int i=0; i < bean.getPagos().size(); i++)
			{
				PagoBean pago = bean.getPagos().get(i);
				if(i >= bean.getPlazo() || pago.getAmor() + pago.getInter() + pago.getIva() + pago.getExtra() < 1)
				{
					bean.getPagos().remove(i);	
					continue;
				}
			}
			lastFix(object);
			
			
		}
		
	}
	
	
	
	/**
	 * last fix exlusivo para tabla de auto a 12 meses para subsecuentes
	 * @param bean
	 */
	private void lastFixTablaDoceMesesAutoSubsecuentes(AmortizadorBean bean){
		if(bean.getPagosAutoDoceMesesSubsecuente() == null || bean.getPagosAutoDoceMesesSubsecuente().size() == 0)
			return;
		double chkMFinan = 0.0;
		double monFinan = bean.getImporteSeguroAutoDoceMesesSubsecuente();
		for(PagoBean pago : bean.getPagosAutoDoceMesesSubsecuente())
		{
			chkMFinan += pago.getAmor() + pago.getExtra();
		}
		
		if(chkMFinan != monFinan)
		{
			chkMFinan = monFinan - chkMFinan;
			if(bean.getPagosAutoDoceMesesSubsecuente().get(bean.getPagosAutoDoceMesesSubsecuente().size() - 1).getExtra() > 0)
			{
				bean.getPagosAutoDoceMesesSubsecuente().get(bean.getPagosAutoDoceMesesSubsecuente().size() - 1).setExtra(
					Parser.round(bean.getPagosAutoDoceMesesSubsecuente().get(bean.getPagosAutoDoceMesesSubsecuente().size() - 1).getExtra() + chkMFinan));
				if(bean.getPagosAutoDoceMesesSubsecuente().get(bean.getPagosAutoDoceMesesSubsecuente().size() - 1).getExtra() < 0)
				{
					bean.getPagosAutoDoceMesesSubsecuente().get(bean.getPagosAutoDoceMesesSubsecuente().size() - 1).setExtra(0);
					lastFixTablaDoceMesesAutoSubsecuentes(bean);
				}
				return;
			}
			bean.getPagosAutoDoceMesesSubsecuente().get(bean.getPagosAutoDoceMesesSubsecuente().size() - 1).setAmor(
				Parser.round(bean.getPagosAutoDoceMesesSubsecuente().get(bean.getPagosAutoDoceMesesSubsecuente().size() - 1).getAmor() + chkMFinan));
		}
	}
	
	/**
	 * last fix exlusivo para tabla de vida residual
	 * @param bean
	 */
	private void lastFixTablaResiduoMesesVida(AmortizadorBean bean)
	{
		if(bean.getPagosVidaResiduoMeses() == null || bean.getPagosVidaResiduoMeses().size() == 0)
			return;
		double chkMFinan = 0.0;
		double monFinan = bean.getImporteSeguroVidaResiduoMeses();
		for(PagoBean pago : bean.getPagosVidaResiduoMeses())
		{
			chkMFinan += pago.getAmor() + pago.getExtra();
		}
		
		if(chkMFinan != monFinan)
		{
			chkMFinan = monFinan - chkMFinan;
			if(bean.getPagosVidaResiduoMeses().get(bean.getPagosVidaResiduoMeses().size() - 1).getExtra() > 0)
			{
				bean.getPagosVidaResiduoMeses().get(bean.getPagosVidaResiduoMeses().size() - 1).setExtra(
					Parser.round(bean.getPagosVidaResiduoMeses().get(bean.getPagosVidaResiduoMeses().size() - 1).getExtra() + chkMFinan));
				if(bean.getPagosVidaResiduoMeses().get(bean.getPagosVidaResiduoMeses().size() - 1).getExtra() < 0)
				{
					bean.getPagosVidaResiduoMeses().get(bean.getPagosVidaResiduoMeses().size() - 1).setExtra(0);
					lastFixTablaResiduoMesesVida(bean);
				}
				return;
			}
			bean.getPagosVidaResiduoMeses().get(bean.getPagosVidaResiduoMeses().size() - 1).setAmor(
				Parser.round(bean.getPagosVidaResiduoMeses().get(bean.getPagosVidaResiduoMeses().size() - 1).getAmor() + chkMFinan));
		}
	}
	
	/**
	 * last fix exlusivo para tabla de vida a 12 meses
	 * @param bean
	 */
	private void lastFixTablaDoceMesesVida(AmortizadorBean bean){
		if(bean.getPagosVidaDoceMeses() == null || bean.getPagosVidaDoceMeses().size() == 0)
			return;
		double chkMFinan = 0.0;
		double monFinan = bean.getImporteSeguroVidaDoceMeses();
		for(PagoBean pago : bean.getPagosVidaDoceMeses())
		{
			chkMFinan += pago.getAmor() + pago.getExtra();
		}
		
		if(chkMFinan != monFinan)
		{
			chkMFinan = monFinan - chkMFinan;
			if(bean.getPagosVidaDoceMeses().get(bean.getPagosVidaDoceMeses().size() - 1).getExtra() > 0)
			{
				bean.getPagosVidaDoceMeses().get(bean.getPagosVidaDoceMeses().size() - 1).setExtra(
					Parser.round(bean.getPagosVidaDoceMeses().get(bean.getPagosVidaDoceMeses().size() - 1).getExtra() + chkMFinan));
				if(bean.getPagosVidaDoceMeses().get(bean.getPagosVidaDoceMeses().size() - 1).getExtra() < 0)
				{
					bean.getPagosVidaDoceMeses().get(bean.getPagosVidaDoceMeses().size() - 1).setExtra(0);
					lastFixTablaDoceMesesVida(bean);
				}
				return;
			}
			bean.getPagosVidaDoceMeses().get(bean.getPagosVidaDoceMeses().size() - 1).setAmor(
				Parser.round(bean.getPagosVidaDoceMeses().get(bean.getPagosVidaDoceMeses().size() - 1).getAmor() + chkMFinan));
		}
	}
	
	
	
	/**
	 * last fix exlusivo para tabla de auto a 12 meses
	 * @param bean
	 */
	private void lastFixTablaDoceMesesAuto(AmortizadorBean bean){
		if(bean.getPagosAutoDoceMeses() == null || bean.getPagosAutoDoceMeses().size() == 0)
			return;
		double chkMFinan = 0.0;
		double monFinan  = 0.0;
		
		if(new Double(0.0).equals(bean.getImporteSeguroAutoDoceMeses())) {
			monFinan = bean.getImporteSeguroExternoDoceMeses();
		}else { 
			monFinan = bean.getImporteSeguroAutoDoceMeses();
		}
		
		for(PagoBean pago : bean.getPagosAutoDoceMeses())
		{
			chkMFinan += pago.getAmor() + pago.getExtra();
		}
		
		if(chkMFinan != monFinan)
		{
			chkMFinan = monFinan - chkMFinan;
			if(bean.getPagosAutoDoceMeses().get(bean.getPagosAutoDoceMeses().size() - 1).getExtra() > 0)
			{
				bean.getPagosAutoDoceMeses().get(bean.getPagosAutoDoceMeses().size() - 1).setExtra(
					Parser.round(bean.getPagosAutoDoceMeses().get(bean.getPagosAutoDoceMeses().size() - 1).getExtra() + chkMFinan));
				if(bean.getPagosAutoDoceMeses().get(bean.getPagosAutoDoceMeses().size() - 1).getExtra() < 0)
				{
					bean.getPagosAutoDoceMeses().get(bean.getPagosAutoDoceMeses().size() - 1).setExtra(0);
					lastFixTablaDoceMesesAuto(bean);
				}
				return;
			}
			bean.getPagosAutoDoceMeses().get(bean.getPagosAutoDoceMeses().size() - 1).setAmor(
				Parser.round(bean.getPagosAutoDoceMeses().get(bean.getPagosAutoDoceMeses().size() - 1).getAmor() + chkMFinan));
		}
	}
	
	
	/**
	 * last fix exlusivo para tabla de auto residual
	 * @param bean
	 */
	private void lastFixTablaResiduoMesesAuto(AmortizadorBean bean)
	{
		if(bean.getPagosAutoResiduoMeses() == null || bean.getPagosAutoResiduoMeses().size() == 0)
			return;
		double chkMFinan = 0.0;
		double monFinan = bean.getImporteSeguroAutoResiduoMeses();
		for(PagoBean pago : bean.getPagosAutoResiduoMeses())
		{
			chkMFinan += pago.getAmor() + pago.getExtra();
		}
		
		if(chkMFinan != monFinan)
		{
			chkMFinan = monFinan - chkMFinan;
			if(bean.getPagosAutoResiduoMeses().get(bean.getPagosAutoResiduoMeses().size() - 1).getExtra() > 0)
			{
				bean.getPagosAutoResiduoMeses().get(bean.getPagosAutoResiduoMeses().size() - 1).setExtra(
					Parser.round(bean.getPagosAutoResiduoMeses().get(bean.getPagosAutoResiduoMeses().size() - 1).getExtra() + chkMFinan));
				if(bean.getPagosAutoResiduoMeses().get(bean.getPagosAutoResiduoMeses().size() - 1).getExtra() < 0)
				{
					bean.getPagosAutoResiduoMeses().get(bean.getPagosAutoResiduoMeses().size() - 1).setExtra(0);
					lastFixTablaResiduoMesesAuto(bean);
				}
				return;
			}
			bean.getPagosAutoResiduoMeses().get(bean.getPagosAutoResiduoMeses().size() - 1).setAmor(
				Parser.round(bean.getPagosAutoResiduoMeses().get(bean.getPagosAutoResiduoMeses().size() - 1).getAmor() + chkMFinan));
		}
	}
	
	/**
	 * lastFix verifiva y ajusta la amortizacion, segun el monto financiado de la operacion.
	 * @param object - instancia del objeto AmortizadorBean
	 */
	private void lastFix(ValueObject object)
	{
		AmortizadorBean bean = (AmortizadorBean) object;
		if(bean.getPagos() == null || bean.getPagos().size() == 0)
			return;
		double chkMFinan = 0.0;
		double monFinan = bean.getMonFinan();
		for(PagoBean pago : bean.getPagos())
		{
			chkMFinan += pago.getAmor() + pago.getExtra();
		}
		
		if(chkMFinan != monFinan)
		{
			chkMFinan = monFinan - chkMFinan;
			if(bean.getPagos().get(bean.getPagos().size() - 1).getExtra() > 0)
			{
				bean.getPagos().get(bean.getPagos().size() - 1).setExtra(
					Parser.round(bean.getPagos().get(bean.getPagos().size() - 1).getExtra() + chkMFinan));
				if(bean.getPagos().get(bean.getPagos().size() - 1).getExtra() < 0)
				{
					bean.getPagos().get(bean.getPagos().size() - 1).setExtra(0);
					lastFix(object);
				}
				return;
			}
			bean.getPagos().get(bean.getPagos().size() - 1).setAmor(
				Parser.round(bean.getPagos().get(bean.getPagos().size() - 1).getAmor() + chkMFinan));
		}
	}
	
	private void lastFixPrincipal(ValueObject object)
	{
		AmortizadorBean bean = (AmortizadorBean) object;
		if(bean.getPagos() == null || bean.getPagos().size() == 0)
			return;
		double chkMFinan = 0.0;
		double monFinan = bean.getImportePrincipal();
		for(PagoBean pago : bean.getPagos())
		{
			chkMFinan += pago.getAmor() + pago.getExtra();
		}
		
		if(chkMFinan != monFinan)
		{
			chkMFinan = monFinan - chkMFinan;
			if(bean.getPagos().get(bean.getPagos().size() - 1).getExtra() > 0)
			{
				bean.getPagos().get(bean.getPagos().size() - 1).setExtra(
					Parser.round(bean.getPagos().get(bean.getPagos().size() - 1).getExtra() + chkMFinan));
				if(bean.getPagos().get(bean.getPagos().size() - 1).getExtra() < 0)
				{
					bean.getPagos().get(bean.getPagos().size() - 1).setExtra(0);
					lastFix(object);
				}
				return;
			}
			bean.getPagos().get(bean.getPagos().size() - 1).setAmor(
				Parser.round(bean.getPagos().get(bean.getPagos().size() - 1).getAmor() + chkMFinan));
		}
	}
	
}
