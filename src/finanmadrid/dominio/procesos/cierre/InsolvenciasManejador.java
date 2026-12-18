package finanmadrid.dominio.procesos.cierre;

import java.util.List;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadLoteService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.contabilidad.InsolvenciasFilter;
import finanmadrid.persistencia.filters.contabilidad.InsolvenciasFilter.ModeInsolvencia;
import finanmadrid.persistencia.filters.contabilidad.InsolvenciasReporteFilter;
import finanmadrid.persistencia.pojo.VwInsolvencias;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class InsolvenciasManejador extends SiafaManejador implements InsolvenciaService {
	
	private FilterService filterManejador;
	private ContabilidadLoteService contabilidadLoteManejador;


	
//	@Override
//	public void ejecutarProcesoInsolvencias() throws FinanMadridException {
//		try {
//			InsolvenciasFilter filter = new InsolvenciasFilter(VwInsolvencias.class);
//			filter.setMode(ModeInsolvencia.DELETE);
//			filterManejador.executeBySqlFilter(filter);
//			filter.setMode(ModeInsolvencia.INSERT);
//			filterManejador.executeBySqlFilter(filter);
//			filter.setMode(ModeInsolvencia.CONTA);
//			List<GuiableOperacion> lstInsolvencias = (List<GuiableOperacion>) filterManejador.findBySqlFilter(filter);
//			if (!lstInsolvencias.isEmpty()) {
//				contabilidadLoteManejador.generarContabilidad((List<GuiableOperacion>)lstInsolvencias, DireccionContable.ORDINARIO, Transaccion.PROV_PER_INSOLVENCIA.getId());
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("Error al ejecutar proceso de insovencias.");
//		}
//		
//	}
	
	//Constantes
//	private final BigDecimal CONST_DIAS_MES=new BigDecimal(30.4);
//	private final BigDecimal CONST_ATR=new BigDecimal(0.4056d);
//	private final BigDecimal CONST_VECES=new BigDecimal( 0.7923d);
//	private final BigDecimal CONST_PAGO=new BigDecimal(-4.1891d);
//	private final BigDecimal CONST_AUTO=new BigDecimal(0);
//	private final BigDecimal CONST_PERS=new BigDecimal(0);
//	private final BigDecimal CONST_OTRS=new BigDecimal(0.4056d);
//	private final BigDecimal CONST_BETA=new BigDecimal(-0.57530d);
	
	/** 
	 * Calcula la Reserva Preventiva para un contrato
	 * @author gerflore
	 * @since 25/10/2012
	 * @param id_oper identificador minimo de un contrato.
	 */
//	public ReservaPreventivaVO reporteReservaPreventiva(Integer id_oper)throws FinanMadridException{
//		ReservaPreventivaVO vo = new ReservaPreventivaVO();
//		try{
//			
//			/* **********  DAOS  *************  */
//			OperacionesDAO opeDAO = new OperacionesDAO();
//			AmortizacionesDAO amortizaDAO = new AmortizacionesDAO();
//			ProspectoDAO prosDAO = new ProspectoDAO();
//			CotizacionesDAO cotizaDAO = new CotizacionesDAO();
//			VwProsAccesoriosFinanciadosExtDAO accFinanciadoDAO = new VwProsAccesoriosFinanciadosExtDAO();
//			VwClientesProspectoExtDAO clientesDAO = new VwClientesProspectoExtDAO();
//			CobrosAmortizacionDAO cAmortizaDAO = new CobrosAmortizacionDAO();
////			DetCobrosDAO detCobrosDAO = new DetCobrosDAO();
////			CobrosDAO cobrosDAO = new CobrosDAO();
//			/* **********  Variables Objetos Pojos  *************  */
//			Operaciones ope = opeDAO.findById(id_oper.longValue());
//			// Datos de la Tabla Amortizaciones
//			List<Amortizaciones> listAmortiza ;
//			listAmortiza = amortizaDAO.findByProperty("id.operaciones", ope);
//			List<Prospecto> listaProspecto = prosDAO.findByProperty("id.prospectoOperaciones.idProsOper", ope.getProspectoOperaciones().getIdProsOper());
//			List<CobrosAmortizacion> listaCobroAmortiza = cAmortizaDAO.findByProperty("id.amortizaciones.id.operaciones.idOper",listAmortiza.get(0).getId().getOperaciones().getIdOper() );
//			VwProsAccesoriosFinanciados accFinanciados = accFinanciadoDAO.findIdSql(ope.getProspectoOperaciones().getIdProsOper());
//			
//			List<Cotizaciones> listaCotiza = new ArrayList<Cotizaciones>();
//			for (Prospecto prospecto : listaProspecto) {
//				if(prospecto.getId().getCatAccesorios().getTipoAccesorio() == 8 ){
//					listaCotiza= cotizaDAO.findByProperty("idCotizacion", prospecto.getId().getIdAccesorio());
////					System.out.println("Numero de Cotizaciones :"+ listaCotiza.size());
////					System.out.println("ID Persona :"+ prospecto.getId().getIdPersona());
////					System.out.println("Tipo Persona:"+ prospecto.getId().getCatPersonas().getTipoPersona());
//				}
//			}
//			VwClientesProspecto cliente = clientesDAO.findById(ope.getProspectoOperaciones().getIdProsOper());
//			Cotizaciones cot = listaCotiza.get(0);
//			
////			long ultimoReciboPago=0;
//			long actualRecibo=0;
//			double atrSinRedondeo = 0;
//			Calendar fechaIniPeriodoActual = Calendar.getInstance();
//			fechaIniPeriodoActual.set(Calendar.DAY_OF_MONTH, 1);
////			fechaIniPeriodoActual.add(Calendar.DAY_OF_MONTH, -1);
//			fechaIniPeriodoActual.set(Calendar.SECOND,	0);
//			fechaIniPeriodoActual.set(Calendar.HOUR_OF_DAY,	0);
//			fechaIniPeriodoActual.set(Calendar.MINUTE,	0);
//			fechaIniPeriodoActual.set(Calendar.MILLISECOND,	0);
//			
//			Calendar fechaFinPeriodoActual = Calendar.getInstance();
//			fechaFinPeriodoActual.add(Calendar.MONTH, 1);
//			fechaFinPeriodoActual.set(Calendar.DAY_OF_MONTH, 1);
//			fechaFinPeriodoActual.add(Calendar.DAY_OF_MONTH, -1);
//			fechaFinPeriodoActual.set(Calendar.SECOND,	0);
//			fechaFinPeriodoActual.set(Calendar.HOUR_OF_DAY,	0);
//			fechaFinPeriodoActual.set(Calendar.MINUTE,	0);
//			fechaFinPeriodoActual.set(Calendar.MILLISECOND,	0);
////			System.out.println(fechaFinPeriodoActual.getTime());
//			/* **********  Variables Columnas  *************  */
//			// Datos de la Tabla de Operaciones
//			// Columna B
//			Date fechaReg ;
//			fechaReg = ope.getFechaFirma();
////			System.out.println("FECHA REG:"+fechaReg);
//			// Columna C
//			Calendar fechaVto = Calendar.getInstance();
//			for (Amortizaciones amortizaciones : listAmortiza) {
//				//Recibo numero 1
//				if( amortizaciones.getNumeroRecibo()==1){
//					// obtengo la fecha fin del primer recibo
//					fechaVto.setTime(amortizaciones.getFechaFin());
//					//establezco la primer fecha de pago
//					fechaVto.add(Calendar.DAY_OF_MONTH, 1);
//					fechaVto.add(Calendar.MONTH, cot.getPlazo().intValue());
//				}
//			}
////			System.out.println("FECHA VTO : "+fechaVto.getTime());
//			// Columna D
//			String numeroContrato;
//			numeroContrato = ope.getNumeroContrato();
////			System.out.println("Numero de Contrato: "+numeroContrato);
//			// Columna E 
//			StringBuffer nombreCliente = new StringBuffer();
//			if(cliente.getTp()!=null && cliente.getTp()==1){
//				nombreCliente.append(cliente.getNombreCompletoN());
//			}else{
//				nombreCliente.append(cliente.getNombreCompletoN());
//			}
////			System.out.println("Nombre del Cliente: "+ nombreCliente);
//			// Columna F
//			StringBuilder numCliente = new StringBuilder();
//			if(cliente.getTp()!=null && cliente.getTp()==1){
//				numCliente.append(cliente.getIdPersona());
//				numCliente.append("F");
//			}else{
//				numCliente.append(cliente.getIdPersona());
//				numCliente.append("M");
//			}
////			System.out.println("Numero del Cliente: "+ numCliente);
//			// Columna G
//			String tipoCredito = "A";
////			System.out.println("Tipo de Credito: "+ tipoCredito);
//			// Columna H
//			BigDecimal saldoCapital = new BigDecimal(0);
//			// Columna I
//			BigDecimal interesesDevengados;
//			
//			
//			BigDecimal sumAmortiza = new BigDecimal(0);
//			BigDecimal sumCobrosAmortiza = new BigDecimal(0);
//			BigDecimal sumInteres = new BigDecimal(0);
//			BigDecimal sumIva = new BigDecimal(0);
//			BigDecimal sumExtra = new BigDecimal(0);
//			BigDecimal sumCobrosInteres = new BigDecimal(0);
//			
//			
//			for (Amortizaciones amortizaciones : listAmortiza) {
//				//Sumatoria de las amortizaciones
//				sumAmortiza = sumAmortiza.add(new BigDecimal(amortizaciones.getAmortizacion()));
//				sumInteres = sumInteres.add(new BigDecimal(amortizaciones.getInteres()));
//				sumIva = sumIva.add(new BigDecimal(amortizaciones.getIva()));
//				sumExtra = sumExtra.add(new BigDecimal(amortizaciones.getExtra()));
//				if(amortizaciones.getFechaFin().compareTo(fechaFinPeriodoActual.getTime())==0){
//					actualRecibo = amortizaciones.getNumeroRecibo();
//				}
//			}
//			for (CobrosAmortizacion cobroAmortiza : listaCobroAmortiza) {
//				//Sumatoria de los cobros de amortizaciones
//				
//				if(cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=9){
//					if (cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=13){
//						sumCobrosAmortiza = sumCobrosAmortiza.add(new BigDecimal(cobroAmortiza.getAmortizacion()));
//						sumCobrosInteres = sumCobrosInteres.add(new BigDecimal(cobroAmortiza.getInteres()));
//					}
//				}
//			}// Fin For
//			saldoCapital = sumAmortiza.subtract(sumCobrosAmortiza);
////			System.out.println("Saldo Capital del Cliente: "+ saldoCapital);
//			interesesDevengados = sumInteres.subtract(sumCobrosInteres);
////			System.out.println("Interes Devengados: "+ interesesDevengados);
//			// Columna J
//			BigDecimal carteraTotal;
//			carteraTotal = saldoCapital.add(interesesDevengados);
////			System.out.println("Cartera Total: "+ carteraTotal);
//			// Columna K
//			BigDecimal reserva = new BigDecimal(0);  /* ** ** * * * * ** */
//			// Columna L
//			//fechaVto
//			// Columna M
//			BigDecimal valorVehiculoFactura;
//			valorVehiculoFactura=new BigDecimal(cot.getValorVehiculo());
////			System.out.println("Valor Vehiculo: "+ valorVehiculoFactura);
//			// Columna N
//			BigDecimal importeFinanciado = null;
//			for (Amortizaciones amortizaciones : listAmortiza) {
//				//Recibo numero 1
//				if( amortizaciones.getId().getNumeroRecibo()==1l){
//					importeFinanciado = new BigDecimal(amortizaciones.getInsoluto());
//				}
//			}
//			BigDecimal comisionApertura = new BigDecimal(accFinanciados.getComisionApertura());
//			
//			importeFinanciado = importeFinanciado.subtract(comisionApertura);
////			System.out.println("Importe Financiado: "+ importeFinanciado);
//			// Columna O
//			BigDecimal vigencia;
//			vigencia = new BigDecimal(cot.getPlazo());
////			System.out.println("Vigencia: "+ vigencia);
//			// Columna P
//			// Columna Q
//			Calendar fechaPago = Calendar.getInstance();
//			if(actualRecibo<=0){
//				fechaPago.set(Calendar.DAY_OF_MONTH,	1);
//				fechaPago.add(Calendar.MONTH,	1);
//				fechaPago.add(Calendar.DAY_OF_MONTH,	-1);
//			}else{
//				for (CobrosAmortizacion cobroAmortiza : listaCobroAmortiza) {
//					//Recibo ultimo recibo pagado
//					if( cobroAmortiza.getId().getAmortizaciones().getNumeroRecibo()==actualRecibo){
//						if(cobroAmortiza.getId().getDetCobros().getCobros().getFechaCobro().before(fechaIniPeriodoActual.getTime())){
//							fechaPago.setTime(fechaFinPeriodoActual.getTime());
//						}
//						if(	cobroAmortiza.getId().getDetCobros().getCobros().getFechaCobro().before(fechaFinPeriodoActual.getTime()) &&
//							cobroAmortiza.getId().getDetCobros().getCobros().getFechaCobro().after(fechaIniPeriodoActual.getTime())
//							){
//						fechaPago.setTime(cobroAmortiza.getId().getDetCobros().getCobros().getFechaCobro());
//						}
//						if(	cobroAmortiza.getId().getDetCobros().getCobros().getFechaCobro().after(fechaFinPeriodoActual.getTime())){
//							fechaPago.setTime(fechaFinPeriodoActual.getTime());
//						}
//					}// Recibo Actual
//				}	// Fin For
//			}
//			Calendar fechaVtoPago = Calendar.getInstance();
//			fechaVtoPago.setTime(fechaIniPeriodoActual.getTime());
////			System.out.println("Fecha de Pago: "+ fechaPago.getTime());
//			
//			fechaVtoPago.set(Calendar.SECOND,	0);
//			fechaVtoPago.set(Calendar.HOUR_OF_DAY,	0);
//			fechaVtoPago.set(Calendar.MINUTE,	0);
//			fechaVtoPago.set(Calendar.MILLISECOND,	0);
////			System.out.println("Fecha de Vto Pago: "+ fechaVtoPago.getTime());
//			// Columna S
//			
////			Calendar diasAtraso = Calendar.getInstance();
//			int diasAtrasoInt=0;
//			//restamos las fechas como se puede ver son de tipo Calendar, 
//			 //debemos obtener el valor long con getTime.getTime.
//			 if(fechaVtoPago.before(fechaPago)){
////				 diasAtraso.setTimeInMillis( fechaVtoPago.getTime().getTime() - fechaPago.getTime().getTime());
//				 diasAtrasoInt=fechaPago.get(Calendar.DAY_OF_MONTH)-fechaVtoPago.get(Calendar.DAY_OF_MONTH);
//			 }else{
////				 diasAtraso.setTimeInMillis(0);
//				 diasAtrasoInt=0;
//			 }
//			
//			// Columna T
//			BigDecimal atr;
////			atr = new BigDecimal(diasAtraso.get(Calendar.DAY_OF_YEAR));
//			atr = new BigDecimal(diasAtrasoInt);
//			atrSinRedondeo = atr.divide(CONST_DIAS_MES,4, BigDecimal.ROUND_FLOOR).doubleValue();
////			System.out.println("ATR1:" + atr);
//			atr = atr.divide(CONST_DIAS_MES,0, BigDecimal.ROUND_UP);
////			System.out.println("ATR2:" + atr);
//			// Columna U
//			// Columna V
//			// Columna W
//			BigDecimal exigible[] = new BigDecimal[5];
//			exigible[0] = new BigDecimal(0);
//			exigible[1] = new BigDecimal(0);
//			exigible[2] = new BigDecimal(0);
//			exigible[3] = new BigDecimal(0);
//			exigible[4] = new BigDecimal(0);
//			         
//			Calendar taux = Calendar.getInstance();
//			taux.set(Calendar.DAY_OF_MONTH,	1);
//			taux.set(Calendar.SECOND,	0);
//			taux.set(Calendar.HOUR_OF_DAY,	0);
//			taux.set(Calendar.MINUTE,	0);
//			taux.set(Calendar.MILLISECOND,	0);
//			taux.add(Calendar.DAY_OF_MONTH, -1);
//			Calendar t0  = Calendar.getInstance();
//			Calendar t1  = Calendar.getInstance();
//			Calendar t2  = Calendar.getInstance();
//			Calendar t3  = Calendar.getInstance();
//			Calendar t4  = Calendar.getInstance();
//			
//			long r0 = 0;
//			long r1 = 0;
//			long r2 = 0;
//			long r3 = 0;
//			long r4 = 0;
//			
//			t0.setTime(taux.getTime());
//			taux.set(Calendar.DAY_OF_MONTH,	1);
//			taux.add(Calendar.DAY_OF_MONTH, -1);
//			t1.setTime(taux.getTime());
//			taux.set(Calendar.DAY_OF_MONTH,	1);
//			taux.add(Calendar.DAY_OF_MONTH, -1);
//			t2.setTime(taux.getTime());
//			taux.set(Calendar.DAY_OF_MONTH,	1);
//			taux.add(Calendar.DAY_OF_MONTH, -1);
//			t3.setTime(taux.getTime());
//			taux.set(Calendar.DAY_OF_MONTH,	1);
//			taux.add(Calendar.DAY_OF_MONTH, -1);
//			t4.setTime(taux.getTime());
//			
////			System.out.println(t0.getTime() + " long :" +t0.getTimeInMillis());
////			System.out.println(t1.getTime() + " long :" +t1.getTimeInMillis());
////			System.out.println(t2.getTime() + " long :" +t2.getTimeInMillis());
////			System.out.println(t3.getTime() + " long :" +t3.getTimeInMillis());
//			for (Amortizaciones amortizaciones : listAmortiza) {
//				//Buscando mensualidad
//				//Periodo 0
////				System.out.println(amortizaciones.getFechaFin() + " long :" + amortizaciones.getFechaFin().getTime() );
//				if(amortizaciones.getFechaFin().compareTo(t0.getTime())==0){
//					if(amortizaciones.getInteres()!=0){
//					exigible[0]=new BigDecimal(amortizaciones.getAmortizacion()).add(new BigDecimal(amortizaciones.getInteres()).add(new BigDecimal(amortizaciones.getExtra()).add(new BigDecimal(amortizaciones.getIva()))));
//					r0 = amortizaciones.getNumeroRecibo();
//					}
//					
//				}
//				if(amortizaciones.getFechaFin().compareTo(t1.getTime())==0){
//					if(amortizaciones.getInteres()!=0){
//					exigible[1]=new BigDecimal(amortizaciones.getAmortizacion()).add(new BigDecimal(amortizaciones.getInteres()).add(new BigDecimal(amortizaciones.getExtra()).add(new BigDecimal(amortizaciones.getIva()))));
//					r1 = amortizaciones.getNumeroRecibo();
//					}
//				}
//				if(amortizaciones.getFechaFin().compareTo(t2.getTime())==0){
//					if(amortizaciones.getInteres()!=0){
//					exigible[2]=new BigDecimal(amortizaciones.getAmortizacion()).add(new BigDecimal(amortizaciones.getInteres()).add(new BigDecimal(amortizaciones.getExtra()).add(new BigDecimal(amortizaciones.getIva()))));
//					r2 = amortizaciones.getNumeroRecibo();
//					}
//				}
//				if(amortizaciones.getFechaFin().compareTo(t3.getTime())==0){
//					if(amortizaciones.getInteres()!=0){
//					exigible[3]=new BigDecimal(amortizaciones.getAmortizacion()).add(new BigDecimal(amortizaciones.getInteres()).add(new BigDecimal(amortizaciones.getExtra()).add(new BigDecimal(amortizaciones.getIva()))));
//					r3 = amortizaciones.getNumeroRecibo();
//					}
//				}
//				if(amortizaciones.getFechaFin().compareTo(t4.getTime())==0){
//					if(amortizaciones.getInteres()!=0){
//					exigible[4]=new BigDecimal(amortizaciones.getAmortizacion()).add(new BigDecimal(amortizaciones.getInteres()).add(new BigDecimal(amortizaciones.getExtra()).add(new BigDecimal(amortizaciones.getIva()))));
//					r4 = amortizaciones.getNumeroRecibo();
//					}
//				}
//			}	
////			System.out.println("Exigible T0 :" +exigible[0]);
////			System.out.println("Exigible T1 :" +exigible[1]);
////			System.out.println("Exigible T2 :" +exigible[2]);
////			System.out.println("Exigible T3 :" +exigible[3]);
////			System.out.println("Exigible T4 :" +exigible[4]);
////			System.out.println("Recibo T0 :"+r0);
////			System.out.println("Recibo T1 :"+r1);
////			System.out.println("Recibo T2 :"+r2);
////			System.out.println("Recibo T3 :"+r3);
////			System.out.println("Recibo T4 :"+r4);
//			
//			// Columna X
//			BigDecimal saldoPendiente[] = new BigDecimal[5];
//			saldoPendiente[0] = new BigDecimal(0);
//			saldoPendiente[1] = new BigDecimal(0);
//			saldoPendiente[2] = new BigDecimal(0);
//			saldoPendiente[3] = new BigDecimal(0);
//			saldoPendiente[4] = new BigDecimal(0);
//			for (Amortizaciones amortizaciones : listAmortiza) {
//				if(amortizaciones.getId().getNumeroRecibo()<r0){
//					saldoPendiente[0] = saldoPendiente[0].add( new BigDecimal(amortizaciones.getAmortizacion()).add(new BigDecimal(amortizaciones.getInteres()).add(new BigDecimal(amortizaciones.getExtra()).add(new BigDecimal(amortizaciones.getIva())))));
//				}
//				if(amortizaciones.getId().getNumeroRecibo()<r1){
//					saldoPendiente[1]=saldoPendiente[1].add( new BigDecimal(amortizaciones.getAmortizacion()).add(new BigDecimal(amortizaciones.getInteres()).add(new BigDecimal(amortizaciones.getExtra()).add(new BigDecimal(amortizaciones.getIva())))));
//				}
//				if(amortizaciones.getId().getNumeroRecibo()<r2){
//					saldoPendiente[2]=saldoPendiente[2].add( new BigDecimal(amortizaciones.getAmortizacion()).add(new BigDecimal(amortizaciones.getInteres()).add(new BigDecimal(amortizaciones.getExtra()).add(new BigDecimal(amortizaciones.getIva())))));
//				}
//				if(amortizaciones.getId().getNumeroRecibo()<r3){
//					saldoPendiente[3]=saldoPendiente[3].add( new BigDecimal(amortizaciones.getAmortizacion()).add(new BigDecimal(amortizaciones.getInteres()).add(new BigDecimal(amortizaciones.getExtra()).add(new BigDecimal(amortizaciones.getIva())))));
//				}
//				if(amortizaciones.getId().getNumeroRecibo()<r4){
//					saldoPendiente[4]=saldoPendiente[4].add( new BigDecimal(amortizaciones.getAmortizacion()).add(new BigDecimal(amortizaciones.getInteres()).add(new BigDecimal(amortizaciones.getExtra()).add(new BigDecimal(amortizaciones.getIva())))));
//				}
//			}
//			
////			System.out.println("saldoPendiente T0 :" +saldoPendiente[0]);
////			System.out.println("saldoPendiente T1 :" +saldoPendiente[1]);
////			System.out.println("saldoPendiente T2 :" +saldoPendiente[2]);
////			System.out.println("saldoPendiente T3 :" +saldoPendiente[3]);
////			System.out.println("saldoPendiente T4 :" +saldoPendiente[4]);
//			// Columna Y
//			BigDecimal pagoDelMes[] = new BigDecimal[5];
//			pagoDelMes[0] = new BigDecimal(0);
//			pagoDelMes[1] = new BigDecimal(0);
//			pagoDelMes[2] = new BigDecimal(0);
//			pagoDelMes[3] = new BigDecimal(0);
//			pagoDelMes[4] = new BigDecimal(0);
//			for (CobrosAmortizacion cobroAmortiza : listaCobroAmortiza) {
//				if(cobroAmortiza.getId().getAmortizaciones().getNumeroRecibo()<=r0){
//					if(cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=9){
//						if (cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=13){
//							pagoDelMes[0] = pagoDelMes[0].add(new BigDecimal(cobroAmortiza.getAmortizacion()).add(new BigDecimal(cobroAmortiza.getInteres()).add(new BigDecimal(cobroAmortiza.getIva()))));
//						}
//					}
//				}
//				if(cobroAmortiza.getId().getAmortizaciones().getNumeroRecibo()<=r1){
//					if(cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=9){
//						if (cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=13){
//							pagoDelMes[1] = pagoDelMes[1].add(new BigDecimal(cobroAmortiza.getAmortizacion()).add(new BigDecimal(cobroAmortiza.getInteres()).add(new BigDecimal(cobroAmortiza.getIva()))));
//						}
//					}
//				}
//				if(cobroAmortiza.getId().getAmortizaciones().getNumeroRecibo()<=r2){
//					if(cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=9){
//						if (cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=13){
//							pagoDelMes[2] = pagoDelMes[2].add(new BigDecimal(cobroAmortiza.getAmortizacion()).add(new BigDecimal(cobroAmortiza.getInteres()).add(new BigDecimal(cobroAmortiza.getIva()))));
//						}
//					}
//				}
//				if(cobroAmortiza.getId().getAmortizaciones().getNumeroRecibo()<=r3){
//					if(cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=9){
//						if (cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=13){
//							pagoDelMes[3] = pagoDelMes[3].add(new BigDecimal(cobroAmortiza.getAmortizacion()).add(new BigDecimal(cobroAmortiza.getInteres()).add(new BigDecimal(cobroAmortiza.getIva()))));
//						}
//					}
//				}
//				if(cobroAmortiza.getId().getAmortizaciones().getNumeroRecibo()<=r4){
//					if(cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=9){
//						if (cobroAmortiza.getId().getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()!=13){
//							pagoDelMes[4] = pagoDelMes[4].add(new BigDecimal(cobroAmortiza.getAmortizacion()).add(new BigDecimal(cobroAmortiza.getInteres()).add(new BigDecimal(cobroAmortiza.getIva()))));
//						}
//					}
//				}
//			}
////			System.out.println("pagoDelMes T0 :" +pagoDelMes[0]);
////			System.out.println("pagoDelMes T1 :" +pagoDelMes[1]);
////			System.out.println("pagoDelMes T2 :" +pagoDelMes[2]);
////			System.out.println("pagoDelMes T3 :" +pagoDelMes[3]);
////			System.out.println("pagoDelMes T4 :" +pagoDelMes[4]);
//			
//			// Columna Z
//			BigDecimal porcentaje[]= new BigDecimal[5];
//			porcentaje[0]= new BigDecimal(1);
//			porcentaje[1]= new BigDecimal(1);
//			porcentaje[2]= new BigDecimal(1);
//			porcentaje[3]= new BigDecimal(1);
//			porcentaje[4]= new BigDecimal(1);
//			
//			if(exigible[0].add(saldoPendiente[0]).compareTo(BigDecimal.ZERO)!=0){
//				if(pagoDelMes[0].compareTo(BigDecimal.ZERO) ==0 )
//				{
//					porcentaje[0] = new BigDecimal(1);
//				}else{
////					System.out.println("T0 Exigible + saldoPendiente: "+ exigible[0].add(saldoPendiente[0]));
////					System.out.println("T0 Pago Acumulado : " +pagoDelMes[0]);
//					porcentaje[0] = pagoDelMes[0].divide(exigible[0].add(saldoPendiente[0]) ,2 ,BigDecimal.ROUND_FLOOR);
//				}
//			}
//			if(exigible[1].add(saldoPendiente[1]).compareTo(BigDecimal.ZERO)!=0){
//				if(pagoDelMes[1].compareTo(BigDecimal.ZERO) ==0 )
//				{
//					porcentaje[1] = new BigDecimal(1);
//				}else{
////					System.out.println("T1 Exigible + saldoPendiente: "+ exigible[1].add(saldoPendiente[1]));
////					System.out.println("T1 Pago Acumulado : " +pagoDelMes[1]);
//					porcentaje[1] = pagoDelMes[1].divide(exigible[1].add(saldoPendiente[1]) ,2 ,BigDecimal.ROUND_FLOOR);
//				}
//			}
//			if(exigible[2].add(saldoPendiente[2]).compareTo(BigDecimal.ZERO)!=0){
//				if(pagoDelMes[2].compareTo(BigDecimal.ZERO) ==0 )
//				{
//					porcentaje[2] = new BigDecimal(1);
//				}else{
////					System.out.println("T2 Exigible + saldoPendiente: "+ exigible[2].add(saldoPendiente[2]));
////					System.out.println("T2 Pago Acumulado : " +pagoDelMes[2]);
//					porcentaje[2] = pagoDelMes[2].divide(exigible[2].add(saldoPendiente[2]) ,2 ,BigDecimal.ROUND_FLOOR);
//				}
//			}
//			if(exigible[3].add(saldoPendiente[3]).compareTo(BigDecimal.ZERO)!=0){
//				if(pagoDelMes[3].compareTo(BigDecimal.ZERO) ==0 )
//				{
//					porcentaje[3] = new BigDecimal(1);
//				}else{
////					System.out.println("T3 Exigible + saldoPendiente: "+ exigible[3].add(saldoPendiente[3]));
////					System.out.println("T3 Pago Acumulado : " +pagoDelMes[3]);
//					porcentaje[3] = pagoDelMes[3].divide(exigible[3].add(saldoPendiente[3]) ,2 ,BigDecimal.ROUND_FLOOR);
//				}
//			}
//			if(exigible[4].add(saldoPendiente[4]).compareTo(BigDecimal.ZERO)!=0){
//				if(pagoDelMes[4].compareTo(BigDecimal.ZERO) ==0 )
//				{
//					porcentaje[4] = new BigDecimal(1);
//				}else{
////					System.out.println("T4 Exigible + saldoPendiente: "+ exigible[4].add(saldoPendiente[4]));
////					System.out.println("T4 Pago Acumulado : " +pagoDelMes[4]);
//					porcentaje[4] = pagoDelMes[4].divide(exigible[4].add(saldoPendiente[4]) ,2 ,BigDecimal.ROUND_FLOOR);
//				}
//			}
//			
////			System.out.println("porcentaje T0 :" +porcentaje[0]);
////			System.out.println("porcentaje T1 :" +porcentaje[1]);
////			System.out.println("porcentaje T2 :" +porcentaje[2]);
////			System.out.println("porcentaje T3 :" +porcentaje[3]);
////			System.out.println("porcentaje T4 :" +porcentaje[3]);
//			//Columna AX
//			BigDecimal porcentajePago = porcentaje[0].add(porcentaje[1].add(porcentaje[2].add(porcentaje[3]))).divide(new BigDecimal(4),2,BigDecimal.ROUND_FLOOR);
////			System.out.println("%PAGO :" +porcentajePago);
//			// Columna AV
////			BigDecimal saldoMayor90dias;
//			// Columna BA
//			/**
//			 * Pagos Programados Aplicar -o-
//			 * Total de los Pagos Programados 
//			 */
//			BigDecimal ppa = sumAmortiza.add(sumInteres).add(sumIva).add(sumExtra);
////			System.out.println("PPA= " + ppa);
//			// Columna BB
//			/**
//			 * Valor del Bien Financiado -o-
//			 * Total Importe Financiado
//			 */
//			BigDecimal vbf = new BigDecimal(0);
//			vbf = vbf.add(new BigDecimal(accFinanciados.getSeguroAuto()));
//			vbf = vbf.add(new BigDecimal(accFinanciados.getSeguroVida()));
//			vbf = vbf.add(new BigDecimal(accFinanciados.getGarantiaExtendida()));
//			vbf = vbf.add(new BigDecimal(accFinanciados.getOtrosGastos()));
//			vbf = vbf.add(new BigDecimal(accFinanciados.getLocalizador()));
//			vbf = vbf.add(new BigDecimal(cot.getValorVehiculo()));
////			System.out.println("VBF = "+ vbf);
//			
//			// Columna BC
//			BigDecimal veces= new BigDecimal(0);;
//			veces = ppa.divide(vbf,2,BigDecimal.ROUND_FLOOR);
////			System.out.println("Veces: "+ veces);
//			
//			
//			
//			BigDecimal facAtr;
//			facAtr = atr.multiply(CONST_ATR);
//			BigDecimal facVeces = veces.multiply(CONST_VECES);
//			BigDecimal facPago = porcentajePago.multiply(CONST_PAGO);
//			// En algun futuro se utilizaran más reglas de negocio
//			BigDecimal facAuto = new BigDecimal(0);
//			if(tipoCredito!=null && tipoCredito.equals("A")){
//				facAuto = facAuto.multiply(CONST_AUTO);
//			}
//			// En algun futuro se utilizaran más reglas de negocio
//			BigDecimal facPer = new BigDecimal(0);
//			if(tipoCredito!=null && tipoCredito.equals("A")){
//				facPer = facAuto.multiply(CONST_PERS);
//			}
//			BigDecimal sumBetas = new BigDecimal(0);
//			sumBetas = sumBetas.add(CONST_BETA).add(facAtr).add(facVeces).add(facPago).add(facAuto).add(facPer);
////			System.out.println("SUMBETAS:"+ sumBetas);
//			
//			sumBetas = sumBetas.negate();
////			System.out.println("SUMBETAS:"+ sumBetas);
//			
//			
//			BigDecimal e = new BigDecimal(Math.E);
//			
//			e = new BigDecimal(Math.pow(e.doubleValue(), sumBetas.doubleValue()));
//			BigDecimal unoMasE = e.add(BigDecimal.ONE);
//			BigDecimal unoEntreUnoMasE = new BigDecimal(0);
//			if(atr.intValue()<4){
//				unoEntreUnoMasE = BigDecimal.ONE.divide(unoMasE,4,BigDecimal.ROUND_FLOOR);
//			}else{
//				unoEntreUnoMasE = BigDecimal.ONE;
//			}
//			//Columna BS
//			BigDecimal pi = unoEntreUnoMasE;
////			System.out.println("PI:"+pi);
//			// Columna BT
//			BigDecimal sp = new BigDecimal(1);
//			
//			if(atr.intValue()<10){
//				sp = new BigDecimal(0.65d);
//			}
////			System.out.println("SP:"+sp);
//			reserva = reserva.add(carteraTotal.multiply(pi.multiply(sp)));
////			System.out.println("carteraTotal:"+carteraTotal);
////			System.out.println("reserva: "+ reserva);
//			
//			/* **********   *************  */
//			/* **********   *************  */
//			try{
//			vo.setFechaReg(fechaReg) ; 
//			vo.setFechaVto(fechaVto.getTime()) ; 
//			vo.setNumContrato(numeroContrato) ; 
//			vo.setNombreCliente(nombreCliente.toString()) ; 
//			vo.setNumCliente(numCliente.toString()) ; 
//			vo.setTipoCredito(tipoCredito) ; 
//			vo.setSaldoCapital(saldoCapital.doubleValue()) ; 
//			vo.setInteresDevengado(interesesDevengados.doubleValue()) ; 
//			vo.setCarteraTotal(carteraTotal.doubleValue()) ;
//			if(carteraTotal.compareTo(BigDecimal.ZERO)==0){
//				vo.setReserva(0) ;
//			}else{
//			vo.setReserva(reserva.divide(carteraTotal,2,BigDecimal.ROUND_FLOOR).doubleValue()) ;
//			}
//			vo.setFechaVtoContrato(fechaVto.getTime()) ; 
//			vo.setValorFactura(valorVehiculoFactura.doubleValue()) ; 
//			vo.setImporteFinanciado(importeFinanciado.doubleValue()) ; 
//			vo.setVigencia(vigencia.intValue()) ; 
//			vo.setFechaPago(fechaPago.getTime()) ; 
//			vo.setFechaVtoPago(fechaVtoPago.getTime()) ; 
//			vo.setDiasAtraso( diasAtrasoInt ) ; 
//			vo.setAtrSinRedondeo(atrSinRedondeo) ; 
//			vo.setAtr(atr.intValue()) ;
//			//4
//			vo.setExigibleT4(exigible[4].doubleValue()) ; 
//			vo.setExigibleMasSaldoPendienteT4(exigible[4].add(saldoPendiente[4]).doubleValue()) ; 
//			vo.setPagoT4(pagoDelMes[4].doubleValue()) ; 
//			vo.setVoluntadDePagoT4(porcentaje[4].doubleValue()) ; 
//			vo.setSaldoPendienteT4(exigible[4].add(saldoPendiente[4]).subtract(pagoDelMes[4]).doubleValue()) ; 
//			//3 
//			vo.setExigibleT3(exigible[3].doubleValue()) ; 
//			vo.setExigibleMasSaldoPendienteT3(exigible[3].add(saldoPendiente[3]).doubleValue()) ; 
//			vo.setPagoT3(pagoDelMes[3].doubleValue()) ; 
//			vo.setVoluntadDePagoT3(porcentaje[3].doubleValue()) ; 
//			vo.setSaldoPendienteT3(exigible[3].add(saldoPendiente[3]).subtract(pagoDelMes[3]).doubleValue()) ;
//			//2
//			vo.setExigibleT2(exigible[2].doubleValue()) ; 
//			vo.setExigibleMasSaldoPendienteT2(exigible[2].add(saldoPendiente[2]).doubleValue()) ; 
//			vo.setPagoT2(pagoDelMes[2].doubleValue()) ; 
//			vo.setVoluntadDePagoT2(porcentaje[2].doubleValue()) ; 
//			vo.setSaldoPendienteT2(exigible[2].add(saldoPendiente[2]).subtract(pagoDelMes[2]).doubleValue()) ;
//			//1
//			vo.setExigibleT1(exigible[1].doubleValue()) ; 
//			vo.setExigibleMasSaldoPendienteT1(exigible[1].add(saldoPendiente[1]).doubleValue()) ; 
//			vo.setPagoT1(pagoDelMes[1].doubleValue()) ; 
//			vo.setVoluntadDePagoT1(porcentaje[1].doubleValue()) ; 
//			vo.setSaldoPendienteT1(exigible[1].add(saldoPendiente[1]).subtract(pagoDelMes[1]).doubleValue()) ;
//			//0
//			vo.setExigibleT0(exigible[0].doubleValue()) ; 
//			vo.setExigibleMasSaldoPendienteT0(exigible[0].add(saldoPendiente[0]).doubleValue()) ; 
//			vo.setPagoT0(pagoDelMes[0].doubleValue()) ; 
//			vo.setVoluntadDePagoT0(porcentaje[0].doubleValue()) ; 
//			vo.setSaldoPendienteT0(exigible[0].add(saldoPendiente[0]).subtract(pagoDelMes[0]).doubleValue()) ;
//			
//			
//			vo.setVencidosNoPagados(0) ; 
//			vo.setSumaCuatroPeriodos( porcentaje[0].add(porcentaje[1].add(porcentaje[2].add(porcentaje[3]))).doubleValue()) ; 
//			vo.setPorcentajePeriodos(porcentajePago.doubleValue()) ; 
//			vo.setPpa(ppa.doubleValue()) ; 
//			vo.setVbf(vbf.doubleValue()) ; 
//			vo.setVeces( veces.doubleValue()) ; 
//			vo.setConstanteBeta( CONST_BETA.doubleValue()) ; 
//			vo.setFacAtr( facAtr.doubleValue()) ; 
//			vo.setFacVeces( facVeces.doubleValue()) ; 
//			vo.setFacPagos( facPago.doubleValue()) ; 
//			vo.setCredAuto(1) ; 
//			vo.setFacAuto( facAuto.doubleValue()) ; 
//			vo.setCredPers(0) ; 
//			vo.setFacPer( facPer.doubleValue()) ; 
//			vo.setSumaBetas( sumBetas.doubleValue()) ; 
//			vo.seteExp(  e.doubleValue()) ; 
//			vo.setUnoMasE( unoMasE.doubleValue()) ; 
//			vo.setUnoEntreUnoMasE( unoEntreUnoMasE.doubleValue()) ; 
//			vo.setProbIncumpl( pi.doubleValue()) ; 
//			vo.setSeveridadPerdida( sp.doubleValue()) ; 
//			vo.setExposicionIncumplimiento(  carteraTotal.doubleValue()) ; 
//			vo.setImporteReserva( reserva.doubleValue()) ; 
//			if(carteraTotal.compareTo(BigDecimal.ZERO)==0){
//			vo.setPorcentajeReserva( 0) ;
//			}else{
//				vo.setReserva(reserva.divide(carteraTotal,2,BigDecimal.ROUND_FLOOR).doubleValue()) ;
//				}
//			}catch (Exception e2) {
//				e2.printStackTrace();
//			}
//		}catch (Exception e) {
//			e.printStackTrace();
//		}
//		return vo;
//	}
	
//	public int getDiasDeAtr(Date fechaInicialDeAtr ,Date fechaActual ) {
//		// Variable que contendra el resultado
//		 Calendar res = Calendar.getInstance();
//		 // FechaInicio
//		 GregorianCalendar fechaInicio = new GregorianCalendar();
//		 if(fechaInicialDeAtr== null){
//			 fechaInicialDeAtr = Calendar.getInstance().getTime();
//		 }
//		 fechaInicio.setTime(fechaInicialDeAtr);
//		 //fecha fin 
//		 Calendar fechaFin	 = new GregorianCalendar();
//		 if(fechaActual==null){
//			 fechaActual = Calendar.getInstance().getTime();
//		 }else{
//		 fechaFin.setTime(fechaActual);
//		 }
//		 //restamos las fechas como se puede ver son de tipo Calendar, 
//		 //debemos obtener el valor long con getTime.getTime.
//		 if(fechaFin.after(fechaInicio)){
//		 res.setTimeInMillis( fechaFin.getTime().getTime() - fechaInicio.getTime().getTime());
//		 }else{
//			 try {
//				throw new Exception("La Fecha de atraso no puede ser mayor o igual al día de hoy");
//			} catch (Exception e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//				return 0;
//			}
//		 }
//		 //la resta provoca que	 guardamos este valor en res,
//		 //los milisegundos	 corresponde al tiempo en dias
//		 //asi sabemos cuantos dias
//		 System.out.println("No. dias :" + res.get(Calendar.DAY_OF_YEAR));
//		 return res.get(Calendar.DAY_OF_YEAR);
//		}



	@Override
	public List<VwInsolvencias>  obtenerReporteInsolvencias() throws FinanMadridException  {
		try {
			InsolvenciasFilter  filter = new InsolvenciasFilter(VwInsolvencias.class);
			filter.setMode(ModeInsolvencia.DELETE);
			filterManejador.executeBySqlFilter(filter);
			
			InsolvenciasReporteFilter reporteFilter = new InsolvenciasReporteFilter();
			List<VwInsolvencias> insolvenciasList = (List<VwInsolvencias>)filterManejador.findBySqlFilter(reporteFilter);
			
			for (VwInsolvencias vwInsolvencias : insolvenciasList) {
				guardar(vwInsolvencias);
			}
			return insolvenciasList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar reporte de insolvencias."); 
		}
	}
	
	public void setFilterManejador(FilterService filterManejador) {
		this.filterManejador = filterManejador;
	}

	public void setContabilidadLoteManejador(ContabilidadLoteService contabilidadLoteManejador) {
		this.contabilidadLoteManejador = contabilidadLoteManejador;
	}

}
