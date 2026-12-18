package finanmadrid.actions.procesos.cobros;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.cobros.LiquidacionService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.CalculaLiquidacionForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.servicios.FilterService;

public class CalculaLiquidacionAction extends SiafaBaseAction {	
	private static Log log = LogFactory.getLog(CalculaLiquidacionAction.class);
	
	
	private FilterService filterService;
	private LiquidacionService liquidacionManejador;

	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		CalculaLiquidacionForm forma = (CalculaLiquidacionForm) baseForm;
		
		DetCobros detCobros  = null;
		if(request.getParameter("idDetCobro") != null) {
			forma.setIdDetCobro(Parser.mkLong((String)request.getParameter("idDetCobro")));
			detCobros = (DetCobros) siafaManejador.findById(forma.getIdDetCobro(),DetCobros.class);
			forma.setDetCobro(detCobros);
			forma.setTxtImporteDeposito(Str.toMoneda(forma.getDetCobro().getImpCobro()));
		} else {
			forma.setTxtImporteDeposito(Str.toMoneda(0));	
		}
		
		Operaciones operacion = null;
		if (Str.esVacio(forma.getIdOper()) && detCobros != null) {
			operacion= (Operaciones) siafaManejador.findUniqueByProperty("referenciaUnica", detCobros.getReferencia(), Operaciones.class);
			forma.setIdOper(operacion.getIdOper().toString());
		}

		if (Str.tieneValor(forma.getIdOper()) ) {
			forma.setTxtImpagados(Str.toMoneda(liquidacionManejador.obtenImpagados(Parser.mkLong(forma.getIdOper()), new Date())));
			forma.setTxtSaldoInsoluto(Str.toMoneda(liquidacionManejador.obtenIsoluto(new Operaciones(Parser.mkLong(forma.getIdOper())), false)));
		}
		
		
		Double pendienteComisionInteres =0.0; 
		Double pendienteComisionIva =0.0;
		Double totalComisionCobrada = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", Parser.mkLong(forma.getIdOper()));
		Double totalComisionCobradaIva = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", Parser.mkLong(forma.getIdOper()));
		Operaciones operaciones = 
			(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", Parser.mkLong(forma.getIdOper()));
		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
			(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
		Cotizaciones cotizaciones = 
			(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		
		pendienteComisionInteres = (cotizaciones.getComisionInteresTotal()==null?0.0:cotizaciones.getComisionInteresTotal())- (totalComisionCobrada==null?0.0:totalComisionCobrada);
		pendienteComisionIva = (cotizaciones.getComisionIvaTotal()==null?0.0:cotizaciones.getComisionIvaTotal())- (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
		
		forma.setPendienteComisionInteres(pendienteComisionInteres);
		forma.setPendienteComisionIva(pendienteComisionIva);
		forma.setCobradoComisionInteres((totalComisionCobrada==null?0.0:totalComisionCobrada));
		forma.setCobradoComisionIva((totalComisionCobradaIva==null?0.0:totalComisionCobradaIva));
		forma.setOrigenComisionInteres((cotizaciones.getComisionInteresTotal()==null?0.0:cotizaciones.getComisionInteresTotal()));
		forma.setOrigenComisionIva((cotizaciones.getComisionIvaTotal()==null?0.0:cotizaciones.getComisionIvaTotal()));
		
		
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		CalculaLiquidacionForm forma = (CalculaLiquidacionForm) baseForm;
		


		if (forma.getOp() != null) {			

			if ("calcular".equals(forma.getOp())) {
			
				log.info(forma.getUsr() + ": Calculando saldo para liquidación anticipada. ");
				forma.setMuestraTotal("S");
				if (forma.getDetCobro() != null && forma.getDetCobro() != null) {
					Operaciones operaciones = (Operaciones) siafaManejador.findById(Parser.mkLong(forma.getIdOper()), Operaciones.class);				
					double impLiquida = liquidacionManejador.calculaLiquidacion(operaciones, Parser.mkDate(forma.getTxtFechaLiquidacion()));				
					forma.setTxtTotalLiquidar(Str.toMoneda(impLiquida));
					forma.setMsg(forma.getMsg() + "Importe insufiente restan: " + Str.toMoneda(impLiquida - forma.getDetCobro().getImpCobro()));
				} 
			} 
//			else if ("guardar".equals(forma.getOp())){
//				calculaLiquidacionManejador.guardar(forma);
//			}
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		
	}

	public void setLiquidacionManejador(LiquidacionService liquidacionManejador) {
		this.liquidacionManejador = liquidacionManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
