package finanmadrid.actions.autorizaciones.detalleSolicitud;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.SeleccionPlanSubprimeForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;

public class SeleccionPlanesSubprimeAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(SeleccionPlanesSubprimeAction.class);
	protected FilterService filterService;
	private CreditoService creditoManejador;
	private ObservacionesService observacionesManejador;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		SeleccionPlanSubprimeForm forma =  (SeleccionPlanSubprimeForm) baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de Editor parametros de calculadora subPrime  ...");		
		
		if("Guardar".equals(forma.getOp())){
			
				creditoManejador.guardarMontoMaximoPagosFijosCalculadora(forma.getMontoMaximo());
				creditoManejador.guardarHistoricoMopsCalculadora(forma.getHistoricoMop());
				creditoManejador.guardarHistoricoMopsCalculadoraPagosFijos(forma.getHistoricoMopPagosFijos());
				creditoManejador.guardarHistoricoMopsCalculadoraPlazoMinimo(forma.getPlazoMinimo());
				creditoManejador.guardarHistoricoMopsCalculadoraPlazoMaximo(forma.getPlazoMaximo());
				creditoManejador.guardarHistoricoMopsCalculadoraMesesLaboral(forma.getMesesLaboral());
				creditoManejador.guardarHistoricoMopsCalculadoraBcScore(forma.getBcScore());
				creditoManejador.guardarHistoricoMopsCalculadoraCapacidadPago(forma.getCapacidadPago());
				creditoManejador.guardarHistoricoMopsCalculadoraAniosMinimo(forma.getAniosMinimo());
				creditoManejador.guardarHistoricoMopsCalculadoraAniosMaximo(forma.getAniosMaximo());
				creditoManejador.guardarHistoricoMopsCalculadoraMesesDomi(forma.getMesesDomi());
				
				creditoManejador.guardarHistoricoMontoMaximoRule1(forma.getMontoMaximoRule1());
				/*
				creditoManejador.guardarHistoricoEngancheMinimoRule2(forma.getMontoEngancheMinimoRule2());
				creditoManejador.guardarHistoricoMontoFinanciarRule2(forma.getMontoMontoFinanciarRule2());
				creditoManejador.guardarHistoricoEngancheMinimoRule3(forma.getMontoEngancheMinimoRule3());
				creditoManejador.guardarHistoricoMontoFinanciarRule3(forma.getMontoMontoFinanciarRule3());
				creditoManejador.guardarHistoricoEngancheMinimoRule4(forma.getMontoEngancheMinimoRule4());
				creditoManejador.guardarHistoricoMontoFinanciarRule4(forma.getMontoMontoFinanciarRule4());
				*/
				creditoManejador.guardarHistoricoEngancheMinimoAval(forma.getMontoEngancheMinimoAval());
				creditoManejador.guardarHistoricoEngancheMinimoRule5(forma.getMontoEngancheMinimoRule5());
				creditoManejador.guardarHistoricoMopsCalculadoraMesesLaboralSinBc(forma.getMesesLaboralSinBc());
				
				/*
				creditoManejador.guardarEngancheMinimoRule6(forma.getMontoEngancheMinimoRule6());
				creditoManejador.guardarMontoMaximoRule6(forma.getMontoMontoMaximoRule6());
				creditoManejador.guardarEngancheMinimoRule7(forma.getMontoEngancheMinimoRule7());
				creditoManejador.guardarMontoMaximoRule7(forma.getMontoMontoMaximoRule7());
				creditoManejador.guardarEngancheMinimoRule8(forma.getMontoEngancheMinimoRule8());
				creditoManejador.guardarMontoMaximoRule8(forma.getMontoMontoMaximoRule8());
				creditoManejador.guardarEngancheMinimoRule9(forma.getMontoEngancheMinimoRule9());
				creditoManejador.guardarMontoMaximoRule9(forma.getMontoMontoMaximoRule9());
				creditoManejador.guardarEngancheMinimoRule10(forma.getMontoEngancheMinimoRule10());
				creditoManejador.guardarMontoMaximoRule10(forma.getMontoMontoMaximoRule10());
				*/
				
				creditoManejador.calc1AutomotrizHipotecaMopmayora3MontomaximoMayora(forma.getCalc1AutomotrizHipotecaMopmayora3MontomaximoMayora());
				creditoManejador.calc1RevolvPagosfijosMop97MontomaximoMayora(forma.getCalc1RevolvPagosfijosMop97MontomaximoMayora());
				creditoManejador.calc1RevolvPagosfijosMop97MontomaximoMenora(forma.getCalc1RevolvPagosfijosMop97MontomaximoMenora());
				creditoManejador.calc1RevolvPagosfijosMop96MontomaximoMayora(forma.getCalc1RevolvPagosfijosMop96MontomaximoMayora());
				creditoManejador.calc1RevolvPagosfijosMop96MontomaximoMenora(forma.getCalc1RevolvPagosfijosMop96MontomaximoMenora());
				creditoManejador.calc1RevolvPagosfijosMopmayor3MontomaximoMayora(forma.getCalc1RevolvPagosfijosMopmayor3MontomaximoMayora());
				creditoManejador.calcSoportePagosFijosPorcentajeEnganche(forma.getCalcSoportePagosFijosPorcentajeEnganche());
				creditoManejador.calcValidafinalMesesLaboradosConBcscorecero(forma.getCalcValidafinalMesesLaboradosConBcscorecero());
				creditoManejador.calcValidafinalMontofinanciadoMenor(forma.getCalcValidafinalMontofinanciadoMenor());
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {

		SeleccionPlanSubprimeForm forma =  (SeleccionPlanSubprimeForm) baseForm;
		
		CatParametros catParametrosMontoMaximo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_PAGOS_FIJOS);
		CatParametros catParametrosMops = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_HISTORICO_MOP);
		CatParametros catParametrosMopsPagosFijos = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_HISTORICO_MOP_PAGOS_FIJOS);
		CatParametros catParametrosPlazoMinimo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_PLAZO_MINIMO);
		CatParametros catParametrosPlazoMaximo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_PLAZO_MAXIMO);
		CatParametros catParametrosMesesLaboral = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MESES_LABORAL);
		CatParametros catParametrosBcScore = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_BC_SCORE);
		CatParametros catParametrosCapacidadPago = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_CAPACIDAD_DE_PAGO);
		CatParametros catParametrosAniosMinimo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ANIOS_MINIMO);
		CatParametros catParametrosAniosMaximo = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ANIOS_MAXIMO);
		CatParametros catParametrosMesesDomi = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MESES_DOMICIILIO);
		CatParametros catParametrosMontoMaximoRule1 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_1);
		/*
		CatParametros catParametrosEngancheMinimoRule2 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_2);
		CatParametros catParametrosMontoFinanciarRule2 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_FINANCIAR_RULE_2);
		CatParametros catParametrosEngancheMinimoRule3 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_3);
		CatParametros catParametrosMontoFinanciarRule3 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_FINANCIAR_RULE_3);
		CatParametros catParametrosEngancheMinimoRule4 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_4);
		CatParametros catParametrosMontoFinanciarRule4 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_FINANCIAR_RULE_4);
		*/
		
		CatParametros catParametrosEngancheMinimoAval = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_AVAL);
		CatParametros catParametrosEngancheMinimoRule5 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_5);
		CatParametros catParametrosMesesLaboralSinBc = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MESES_LABORAL_SIN_BC);
		CatParametros catParametrosClientesSubprime = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_CLIENTE_SUBPRIME_VIGENTE);
		/*
		CatParametros catParametrosEngancheMinimoRule6 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_6);
		CatParametros catParametrosMontoMaximoRule6 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_6);
		CatParametros catParametrosEngancheMinimoRule7 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_7);
		CatParametros catParametrosMontoMaximoRule7 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_7);
		CatParametros catParametrosEngancheMinimoRule8 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_8);
		CatParametros catParametrosMontoMaximoRule8 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_8);
		CatParametros catParametrosEngancheMinimoRule9 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_9);
		CatParametros catParametrosMontoMaximoRule9 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_9);
		CatParametros catParametrosEngancheMinimoRule10 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_10);
		CatParametros catParametrosMontoMaximoRule10 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_10);
		*/
		
		CatParametros calc1AutomotrizHipotecaMopmayora3MontomaximoMayora = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_AUTOMOTRIZ_HIPOTECA_MOPMAYORA3_MONTOMAXIMO_MAYORA);
		CatParametros calc1RevolvPagosfijosMop97MontomaximoMayora = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP97_MONTOMAXIMO_MAYORA);
		CatParametros calc1RevolvPagosfijosMop97MontomaximoMenora = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP97_MONTOMAXIMO_MENORA);
		CatParametros calc1RevolvPagosfijosMop96MontomaximoMayora = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP96_MONTOMAXIMO_MAYORA);
		CatParametros calc1RevolvPagosfijosMop96MontomaximoMenora = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP96_MONTOMAXIMO_MENORA);
		CatParametros calc1RevolvPagosfijosMopmayor3MontomaximoMayora = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOPMAYOR3_MONTOMAXIMO_MAYORA);
		CatParametros calcSoportePagosFijosPorcentajeEnganche = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_SOPORTE_PAGOS_FIJOS_PORCENTAJE_ENGANCHE);
		CatParametros calcValidafinalMesesLaboradosConBcscorecero = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_VALIDAFINAL_MESES_LABORADOS_CON_BCSCORECERO);
		CatParametros calcValidafinalMontofinanciadoMenor = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_VALIDAFINAL_MONTOFINANCIADO_MENOR);
		
		forma.setMontoMaximo(Parser.mkDouble(catParametrosMontoMaximo.getValor()));
		forma.setHistoricoMop(Parser.mkLong(catParametrosMops.getValor()));
		forma.setHistoricoMopPagosFijos(Parser.mkLong(catParametrosMopsPagosFijos.getValor()));
		forma.setPlazoMinimo(Parser.mkLong(catParametrosPlazoMinimo.getValor()));
		forma.setPlazoMaximo(Parser.mkLong(catParametrosPlazoMaximo.getValor()));
		forma.setMesesLaboral(Parser.mkLong(catParametrosMesesLaboral.getValor()));
		forma.setBcScore(Parser.mkLong(catParametrosBcScore.getValor()));
		forma.setCapacidadPago(Parser.mkDouble(catParametrosCapacidadPago.getValor()));
		forma.setAniosMinimo(Parser.mkLong(catParametrosAniosMinimo.getValor()));
		forma.setAniosMaximo(Parser.mkLong(catParametrosAniosMaximo.getValor()));
		forma.setMesesDomi(Parser.mkLong(catParametrosMesesDomi.getValor()));
		forma.setMontoMaximoRule1(Parser.mkDouble(catParametrosMontoMaximoRule1.getValor()));
		/*
		forma.setMontoEngancheMinimoRule2(Parser.mkDouble(catParametrosEngancheMinimoRule2.getValor()));
		forma.setMontoMontoFinanciarRule2(Parser.mkDouble(catParametrosMontoFinanciarRule2.getValor()));
		forma.setMontoEngancheMinimoRule3(Parser.mkDouble(catParametrosEngancheMinimoRule3.getValor()));
		forma.setMontoMontoFinanciarRule3(Parser.mkDouble(catParametrosMontoFinanciarRule3.getValor()));
		forma.setMontoEngancheMinimoRule4(Parser.mkDouble(catParametrosEngancheMinimoRule4.getValor()));
		forma.setMontoMontoFinanciarRule4(Parser.mkDouble(catParametrosMontoFinanciarRule4.getValor()));
		*/
		forma.setMontoEngancheMinimoAval(Parser.mkDouble(catParametrosEngancheMinimoAval.getValor()));
		forma.setMontoEngancheMinimoRule5(Parser.mkDouble(catParametrosEngancheMinimoRule5.getValor()));
		forma.setMesesLaboralSinBc(Parser.mkLong(catParametrosMesesLaboralSinBc.getValor()));
		forma.setCuantosClientesSubprime(Parser.mkLong(catParametrosClientesSubprime.getValor()));
		/*
		forma.setMontoEngancheMinimoRule6(Parser.mkDouble(catParametrosEngancheMinimoRule6.getValor()));
		forma.setMontoMontoMaximoRule6(Parser.mkDouble(catParametrosMontoMaximoRule6.getValor()));
		forma.setMontoEngancheMinimoRule7(Parser.mkDouble(catParametrosEngancheMinimoRule7.getValor()));
		forma.setMontoMontoMaximoRule7(Parser.mkDouble(catParametrosMontoMaximoRule7.getValor()));
		forma.setMontoEngancheMinimoRule8(Parser.mkDouble(catParametrosEngancheMinimoRule8.getValor()));
		forma.setMontoMontoMaximoRule8(Parser.mkDouble(catParametrosMontoMaximoRule8.getValor()));
		forma.setMontoEngancheMinimoRule9(Parser.mkDouble(catParametrosEngancheMinimoRule9.getValor()));
		forma.setMontoMontoMaximoRule9(Parser.mkDouble(catParametrosMontoMaximoRule9.getValor()));
		forma.setMontoEngancheMinimoRule10(Parser.mkDouble(catParametrosEngancheMinimoRule10.getValor()));
		forma.setMontoMontoMaximoRule10(Parser.mkDouble(catParametrosMontoMaximoRule10.getValor()));
		*/
		forma.setCalc1AutomotrizHipotecaMopmayora3MontomaximoMayora(Parser.mkDouble(calc1AutomotrizHipotecaMopmayora3MontomaximoMayora.getValor()));
		forma.setCalc1RevolvPagosfijosMop97MontomaximoMayora(Parser.mkDouble(calc1RevolvPagosfijosMop97MontomaximoMayora.getValor()));
		forma.setCalc1RevolvPagosfijosMop97MontomaximoMenora(Parser.mkDouble(calc1RevolvPagosfijosMop97MontomaximoMenora.getValor()));
		forma.setCalc1RevolvPagosfijosMop96MontomaximoMayora(Parser.mkDouble(calc1RevolvPagosfijosMop96MontomaximoMayora.getValor()));
		forma.setCalc1RevolvPagosfijosMop96MontomaximoMenora(Parser.mkDouble(calc1RevolvPagosfijosMop96MontomaximoMenora.getValor()));
		forma.setCalc1RevolvPagosfijosMopmayor3MontomaximoMayora(Parser.mkDouble(calc1RevolvPagosfijosMopmayor3MontomaximoMayora.getValor()));
		forma.setCalcSoportePagosFijosPorcentajeEnganche(Parser.mkLong(calcSoportePagosFijosPorcentajeEnganche.getValor()));
		forma.setCalcValidafinalMesesLaboradosConBcscorecero(Parser.mkLong(calcValidafinalMesesLaboradosConBcscorecero.getValor()));
		forma.setCalcValidafinalMontofinanciadoMenor(Parser.mkDouble(calcValidafinalMontofinanciadoMenor.getValor()));
		
	}


	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
		SeleccionPlanSubprimeForm forma =  (SeleccionPlanSubprimeForm) baseForm;
		
		VwClientesProspecto vwClientesProspecto =(VwClientesProspecto)siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
		forma.setNombreCliente((vwClientesProspecto.getNombreCompletoN()==null?"":vwClientesProspecto.getNombreCompletoN()));
		
		forma.setIdProsOper((vwClientesProspecto.getProspectoOperaciones()==null?0:vwClientesProspecto.getProspectoOperaciones().getIdProsOper()));
	}
	
	
	public void setObservacionesManejador(ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
