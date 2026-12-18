package finanmadrid.actions.credito;

/***
 * @author jeanvega
 **/
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionMessages;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.credito.BatchCobranzaService;
import finanmadrid.dominio.credito.SeparacionCobranzaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.credito.SeparacionCobranzaForm;
import finanmadrid.model.nopersistente.credito.SqlSeparacionCobranza;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranza;
import finanmadrid.persistencia.pojo.reportes.ReportePolizasPrev;
import finanmadrid.persistencia.servicios.CatalogosService;
import org.fmm.logger.RegistroTiempos;
import finanmadrid.persistencia.pojo.reportes.FmatfTReporteCobranzaDes;
/**
 * 
 * @author AMARROQUIN - Reingenieria
 *
 */
public class SeparacionCobranzaAction extends MenuSiafaAction {

	private BatchCobranzaService batchCobranzaManejador;
	private CatalogosService catalogosService;
	private SeparacionCobranzaService separacionCobranzaManejador;
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#consultar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		SeparacionCobranzaForm forma = (SeparacionCobranzaForm) form; 
		RegistroTiempos tiempo = new RegistroTiempos("IMPRESION_MURGUIA","WS");
		
		if ("".equals(forma.getSubOp())) {
			forma.setResumenCobranzaList(batchCobranzaManejador.consultarResumenCobranza(forma.getTipoCartera(), forma.getPeriodo()));
				
		}else if ("cargaCobranza".equals(forma.getSubOp())) {
			separacionCobranzaManejador.guardarSaldosOperaciones(forma.getPeriodo(),forma.getIdPropietario());
			forma.setMensajes(new ActionMessages());
			forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, 
					new ActionMessage("exito.proceso"));
			
//			forma.setMensajes(SiafaMessageFactory.createActionMessages("procesos.cambioEstatus.msg.guardado"));
		}
		
		
		tiempo.imprimirConTiempos();
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		SeparacionCobranzaForm forma = (SeparacionCobranzaForm) form;
		boolean completo = false;
		if(forma.getChkCompleto()!=null)
			completo =true;
		
		if ("SeparacionCoranzaBase".equals(forma.getSubOp())) {
			
			List<SqlSeparacionCobranza> lista = separacionCobranzaManejador.consultarBaseSeparacion(forma.getIdPropietario(), forma.getPeriodo(),completo);
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			generadorExcel.generarArchivo(Archivos.COBRANZA_SEPARACION_BASE, response, lista);
		} else if ("SeparacionCoranza".equals(forma.getSubOp())) {
			List<ReporteCobranza> lista = separacionCobranzaManejador.consultarSeparacion(forma.getIdPropietario(), forma.getPeriodo());
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			generadorExcel.generarArchivo(Archivos.COBRANZA_SEPARACION, response, lista);
		}else if ("GeneracionPolizas".equals(forma.getSubOp())) {
			List<ReportePolizasPrev> listaTraspaso = separacionCobranzaManejador.generarPolizas(forma.getIdPropietario(), forma.getPeriodo());
			
			for(ReportePolizasPrev elem:listaTraspaso) {
				System.out.println( elem.getCuenta() +"|"+elem.getDescripcion() +"|"+ elem.getCargo()+"|"+elem.getAbono());	 
			}
			
			if (listaTraspaso == null || listaTraspaso.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			String encabezado="CUENTA,DESCRIPCION,CARGO,ABONO,PROCESO,CARTERA,ETAPA";
			generadorExcel.generarArchivoCsv(encabezado,Archivos.COBRANZA_SEPARACION, 
					response, listaTraspaso);
//			generadorExcel.generarArchivo(Archivos.COBRANZA_SEPARACION, response, listaTraspaso);
		}else if ( "repCobranza".equals(forma.getSubOp())) {
			List<FmatfTReporteCobranzaDes> lista = separacionCobranzaManejador.consultarCobranzaNvo(forma.getIdPropietario(),forma.getPeriodo());
			
			
			String encabezado="propietario,contrato,nombreCliente,tipoCartera,fechaFirma,fechaActivacion,fechaInicio,fechaFin,plazoActual,tasaAnual,etapaAnterior,etapaActual,subestatusFallido,estatus,comisionPorDevengarInicioSinIva,comisionPorCobrarInicioSinIva,comisionInicioPeriodoSinIva,comisionNvaDisposicion,cobroComisionMesSinIVA,saldoComisionXCobrarCierreFallido,saldoComisionXCobrarCierre,ivaComisionPorDevengar,ivaComisionPorCobrar,ivaComisionInicioPeriodo,ivaComisionInicioPeriodoNvaDisp,cobroIvaComisionMes,saldoIvaComisionXCobrarCierreFallido,saldoIvaComisionXCobrarCierre,cobroTotalComisionMesConIVA,ComisionRestructura,comisionFallidosConIVA,saldoComisionCierreConIVA,CapitalSegnEPRCInicialconcomis,SaldoCapitalInicioPeriodoRest,IncrementoRenovSegVida,IncrementoRenovFuneraria,IncrementoRenovSegAuto,IncrementoRenovacion,NuevasDisposicionesconcomisión,CobroTotalCapitalConCom,cobroCapitalDelMes,capitalRestructurado,capitalFallidosAnuladosSinCom,SaldoCapitalCierreCalcConCom,interesEprcIni,ivaInteresEprcIni,provInteres,ivaProvInteres,interesCobrado,ivaInteresCobrado,interesFallido,ivaInteresFallidoP,saldoInteresCalc,ivaSaldoCierreInteresCalcP,interesMoratorio,ivaMoratorioInteres,interesPenaLiqAntic,interesSaldoFavor,recuperacionFallido";
			generadorExcel.generarArchivoCsv(encabezado,Archivos.COBRANZA_SEPARACION, 
					response, lista);
		}else if ( "cargaCobranza".equals(forma.getSubOp())) {
			List<FmatfTReporteCobranzaDes> lista = separacionCobranzaManejador.consultarCobranzaNvo(forma.getIdPropietario(),forma.getPeriodo());
			
			
			String encabezado="contrato,nombreCliente,tipoCartera,fechaFirma,fechaActivacion,fechaInicio,fechaFin,plazoActual,tasaAnual,etapaAnterior,etapaActual,subestatusFallido,estatus,comisionPorDevengarInicioSinIva,comisionPorCobrarInicioSinIva,comisionInicioPeriodoSinIva,comisionNvaDisposicion,cobroComisionMesSinIVA,saldoComisionXCobrarCierreFallido,saldoComisionXCobrarCierre,ivaComisionPorDevengar,ivaComisionPorCobrar,ivaComisionInicioPeriodo,ivaComisionInicioPeriodoNvaDisp,cobroIvaComisionMes,saldoIvaComisionXCobrarCierreFallido,saldoIvaComisionXCobrarCierre,cobroTotalComisionMesConIVA,ComisionRestructura,comisionFallidosConIVA,saldoComisionCierreConIVA,CapitalSegnEPRCInicialconcomis,SaldoCapitalInicioPeriodoRest,IncrementoRenovSegVida,IncrementoRenovFuneraria,IncrementoRenovSegAuto,IncrementoRenovacion,NuevasDisposicionesconcomisión,CobroTotalCapitalConCom,cobroCapitalDelMes,capitalRestructurado,capitalFallidosAnuladosSinCom,SaldoCapitalCierreCalcConCom,interesEprcIni,ivaInteresEprcIni,provInteres,ivaProvInteres,interesCobrado,ivaInteresCobrado,interesFallido,ivaInteresFallidoP,saldoInteresCalc,ivaSaldoCierreInteresCalcP,interesMoratorio,ivaMoratorioInteres,interesPenaLiqAntic,interesSaldoFavor,recuperacionFallido";
			generadorExcel.generarArchivoCsv(encabezado,Archivos.COBRANZA_SEPARACION, 
					response, lista);
		}
		forma.setForward(null);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		SeparacionCobranzaForm forma = (SeparacionCobranzaForm) form;
		
		forma.setPeriodosList(catalogosService.getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		for (Propietario propietario : Propietario.values()) {
			if (!Propietario.MULTIVA.equals(propietario)) {
				forma.getPropietariosList().add(new ClaveDescripcion(propietario.getId(),propietario.name()));
			}
		}
		forma.setCarterasList(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTiposCartera.class, "idTipoCartera", "descripcion", Order.asc("idTipoCartera")));
		forma.setResumenCobranzaList(batchCobranzaManejador.consultarResumenCobranza());
//		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.proceso"));
	}
	
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		SeparacionCobranzaForm forma = (SeparacionCobranzaForm) form; 
		if ("CalcularCobranza".equals(forma.getSubOp())) {
			separacionCobranzaManejador.guardarSaldosOperaciones(forma.getPeriodo(),forma.getIdPropietario());	
		}else if("actualizaCobranza".equals(forma.getSubOp())) {
			separacionCobranzaManejador.traspasarCobranza( forma.getIdPropietario(),forma.getPeriodo(), forma.getUser().getIdUsuario()) ;
//			System.out.println("entro ");
			
		}
		
		forma.setMensajes(new ActionMessages());
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, 		new ActionMessage("exito.proceso"));
	}
	public void setBatchCobranzaManejador(BatchCobranzaService batchCobranzaManejador) {
		this.batchCobranzaManejador = batchCobranzaManejador;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setSeparacionCobranzaManejador(SeparacionCobranzaService separacionCobranzaManejador) {
		this.separacionCobranzaManejador = separacionCobranzaManejador;
	}

}