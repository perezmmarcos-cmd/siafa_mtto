package finanmadrid.actions.procesos.cobros;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.consultas.ReamortizacionDetalleService;
import finanmadrid.dominio.procesos.renovacionSeguros.BatchRenovacionesSegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.ReamortizacionDetalleForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
public class ReamortizacionDetalleAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ReamortizacionDetalleAction.class);

	private ReamortizacionDetalleService reamortizacionDetalleManejador;
	private BatchRenovacionesSegurosService batchRenovacionesSegurosManejador;
	  
	@SuppressWarnings("unchecked")
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		ReamortizacionDetalleForm forma = (ReamortizacionDetalleForm) form;
		log.info(forma.getUser().getUsuario()+": Consultando...");
		if("consultarSubOp".equals(forma.getSubOp())){
			if(forma.getTxtContrato() != null){
				obtenerDatosGenerales(forma);
				forma.setMensajeExitoProceso("Consulta de datos generada");	
			}
		}else if("simularSubOp".equals(forma.getSubOp())){
			
			obtenerDatosGenerales(forma);
	
			Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "numeroContrato like ?", "%"+forma.getTxtContrato()+"%");
			List<Amortizaciones> consultalist = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ",operaciones.getIdOper());
			double mensualidad = 0.0; 
			
			Long numRecibo = (Long) getSiafaManejador().findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.numeroRecibo"), "id.idOper = ? order by id.idPolizaSeguros desc", operaciones.getIdOper());
			
			if(numRecibo == null){
				forma.setMensajeNORecibosAreversar("No  hay Pagos a Reversar");
				throw new ValidationException("error.validacion"," No hay Pagos a Reversar ", "");
			}else{
				forma.setMensajeNORecibosAreversar(" ");
			}
			
			
			FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = (FmatfTRelAmortizaSeguro) getSiafaManejador().findUniqueByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? order by id.idPolizaSeguros desc", operaciones.getIdOper(),numRecibo);
			
			if(fmatfTRelAmortizaSeguro != null){
				for (Amortizaciones element : consultalist) {
					Amortizaciones amortizaciones = new Amortizaciones();
					amortizaciones.setId(new AmortizacionesId());
					amortizaciones.getId().setNumeroRecibo(element.getNumeroRecibo());
					amortizaciones.setInsoluto(element.getInsoluto());
					amortizaciones.setAmortizacion(element.getAmortizacion());
					amortizaciones.setInteres(element.getInteres());
					amortizaciones.setIva(element.getIva());
					amortizaciones.setFechaFin(Parser.getVence(element.getFechaFin()));
					mensualidad = element.getAmortizacion()+element.getExtra()+element.getInteres()+element.getIva();
					amortizaciones.setComisionApertura(Parser.round(mensualidad));
					if(element.getNumeroRecibo().equals(fmatfTRelAmortizaSeguro.getId().getNumeroRecibo())){
						amortizaciones.setProvision("S");
					}else{
						amortizaciones.setProvision("N");
					}
					forma.getTablaAmortizacionActualList().add(amortizaciones);
				}
			}

			request.setAttribute("tablaAmortizacionActualList", forma.getTablaAmortizacionActualList());

			Long numeroRecibo = 0L; 
			if(fmatfTRelAmortizaSeguro != null){
				if(fmatfTRelAmortizaSeguro.getId() != null){
					if(fmatfTRelAmortizaSeguro.getId().getNumeroRecibo() != null){
						numeroRecibo = fmatfTRelAmortizaSeguro.getId().getNumeroRecibo();
						forma.setMensajeReciboIncremento("El número de recibo con Incremento es: "+numeroRecibo);			
					}else{
						forma.setMensajeReciboIncremento(" ");
					}
				}
			}
			
			if(reamortizacionDetalleManejador.consultarRecibosPagados(operaciones.getIdOper(),numRecibo)){
				forma.setMensajeExistenPagosAReversar("Existen Recibos Con Pagos a Reversar");
			}else{
				forma.setMensajeExistenPagosAReversar(" ");
			}
			
			
			if (numeroRecibo == null || new Long(0).equals(numeroRecibo)) {
				throw new FinanMadridException("error.validacion", "Este Contrato, no tiene incrementos..");
			}
			
			List<Amortizaciones> listaSimulacion = null;
			listaSimulacion = (List<Amortizaciones>)reamortizacionDetalleManejador.consultarSimuladorReversoIncrementos(operaciones.getIdOper(), numeroRecibo,fmatfTRelAmortizaSeguro.getId().getIdPolizaSeguros());
			request.setAttribute("simuladaList", listaSimulacion);
			
			forma.setMensajeExitoProceso("SE GENERO LA SIMULACIÓN..");	
			
			
			
		}else if("incrementarSubOp".equals(forma.getSubOp())){

				RenovacionesSegurosBean renovacionesSegurosBean = new RenovacionesSegurosBean();
				renovacionesSegurosBean.setContrato(forma.getTxtContrato());
				renovacionesSegurosBean.setPoliza(forma.getTxtPoliza());
				renovacionesSegurosBean.setTipoPoliza(forma.getTipoPoliza());
				renovacionesSegurosBean.setPrimaNeta(Double.parseDouble(forma.getTxtPrimaNeta()));
				renovacionesSegurosBean.setDerechoPoliza(Double.parseDouble(forma.getTxtDerecho()));
				renovacionesSegurosBean.setIva(Double.parseDouble(forma.getTxtIva()));
				renovacionesSegurosBean.setMontoTotalPrima(Double.parseDouble(forma.getTxtMontoPrima()));
				renovacionesSegurosBean.setAseguradora(forma.getTxtAseguradora());
				renovacionesSegurosBean.setVigenciaInicial(forma.getTxtFechaInicial());
				renovacionesSegurosBean.setVigenciaFinal(forma.getTxtFechaFinal());
				
				batchRenovacionesSegurosManejador.cargaRenovacionSeguroRetroactivo(renovacionesSegurosBean, forma.getUser().getIdUsuario(), Long.parseLong(forma.getTxtRecibo()), forma.getTxtFechaAplicacion(), forma.getTxtArchivo()) ;
				forma.setMensajeExitoProceso("Registro Incremento Retroactivo Seguro procesado.");
			
			
		}
		else if ("bitacoraSubOp".equals(forma.getSubOp())){
			batchRenovacionesSegurosManejador.cargaBitacoraRetroactivo(forma.getUser().getIdUsuario(), Long.parseLong(forma.getTxtRecibo()), forma.getContrato(), forma.getTxtFechaAplicacion(), forma.getTxtMensAnt(), forma.getTxtMensAct(), forma.getTxtPlazoAnt(), forma.getTxtPlazoAct()) ;
			forma.setMensajeExitoProceso("Registro Bitacora Retroactivo procesado.");
		}
		else if ("actBitacoraSubOp".equals(forma.getSubOp())){
			batchRenovacionesSegurosManejador.actualizaBitacora(forma.getTxtIdBit(), forma.getTxtMensAnt(), forma.getTxtMensAct(), forma.getTxtPlazoAnt(), forma.getTxtPlazoAct(),forma.getTxtRecibo()) ;
			forma.setMensajeExitoProceso("Actualización Bitacora procesado.");
		}
		else if("bitacoraConsultaSubOp".equals(forma.getSubOp())){
			List<FmatfTBitAmortizaModifica> lstBitacora = batchRenovacionesSegurosManejador.consultaBitacoraRetroactivo(forma.getContrato());
			List<FmatfTPolizaSeguros> lstPolizas = batchRenovacionesSegurosManejador.consultaPolizaSeguros(forma.getContrato());
			List<FmatfTRelAmortizaSeguro> lstReciboPolizas = batchRenovacionesSegurosManejador.consultaReciboPolizas(forma.getContrato());
			request.setAttribute("tablaBitacoraList", lstBitacora);
			request.setAttribute("tablaPolizaSegurosList", lstPolizas);
			request.setAttribute("tablaRelReciboSeguroList", lstReciboPolizas);
			forma.setMensajeExitoProceso("Consulta Bitacora procesada.");
		}
		else if("polizaSegurosSubOp".equals(forma.getSubOp())){ 
			batchRenovacionesSegurosManejador.actualizaEstatusPoliza(Long.parseLong(forma.getTxtIdPolizaSeguros()), Long.parseLong(forma.getTxtIdCatEstatusPoliza())) ;
			forma.setMensajeExitoProceso("Registro Poliza Seguros Retroactivo procesado.");
		}
		else if("polizaReciboSubOp".equals(forma.getSubOp())){
			//TODO Método para insertar poliza recibo
			batchRenovacionesSegurosManejador.insertaReciboPoliza(forma.getContrato(), Long.parseLong(forma.getTxtNumeroReciboRel()), Long.parseLong(forma.getTxtIdPolizaSegurosRel())); ;
			forma.setMensajeExitoProceso("Registro Poliza Seguros Retroactivo procesado.");
		}
		else if("bitacoraEliminaSubOp".equals(forma.getSubOp())){
			batchRenovacionesSegurosManejador.eliminaRenglonBitacora(Long.parseLong(forma.getTxtIdBit())); ;
			forma.setMensajeExitoProceso("Registro Poliza Seguros Retroactivo procesado.");
		}
	}

	
	@Override
	protected void init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		ReamortizacionDetalleForm forma = (ReamortizacionDetalleForm) form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Reverso Detalle Amortización..");

		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla Reverso Detalle Amortización, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}

	
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
	}

	
	@SuppressWarnings("unchecked")
	private void obtenerDatosGenerales(ReamortizacionDetalleForm forma){
		try {
			Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "numeroContrato like ?", "%"+forma.getTxtContrato()+"%");
	 		forma.setContrato(operaciones.getNumeroContrato());
			FmatfTCatPropietario fmatfTCatPropietario= (FmatfTCatPropietario) getSiafaManejador().findUniqueByProperties(FmatfTCatPropietario.class, "idPropietario = ?", operaciones.getFmatfTCatPropietario().getIdPropietario());
			forma.setPropietario(fmatfTCatPropietario.getDescripcion());
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
			forma.setCliente(vwClientesProspecto.getNombreCompletoN());
			List<FmatfTPolizaSeguros> fmatfTPolizaSeguros = (List<FmatfTPolizaSeguros>) getSiafaManejador().findByProperties(FmatfTPolizaSeguros.class, "operaciones.idOper = ? and fmatfTCatTipoSeguro.idTipoSeguro = 1 order by idPolizaSeguros desc ", operaciones.getIdOper());
			for (FmatfTPolizaSeguros fmatfTPolizaSeguros2 : fmatfTPolizaSeguros) {
				forma.setPolizaAutoActual((fmatfTPolizaSeguros2.getPoliza()==null?"":fmatfTPolizaSeguros2.getPoliza()));
				return;
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public void setBatchRenovacionesSegurosManejador(
			BatchRenovacionesSegurosService batchRenovacionesSegurosManejador) {
		this.batchRenovacionesSegurosManejador = batchRenovacionesSegurosManejador;
	}


	public void setReamortizacionDetalleManejador(
			ReamortizacionDetalleService reamortizacionDetalleManejador) {
		this.reamortizacionDetalleManejador = reamortizacionDetalleManejador;
	}


}
