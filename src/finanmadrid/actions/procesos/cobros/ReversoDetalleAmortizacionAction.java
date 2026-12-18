package finanmadrid.actions.procesos.cobros;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.consultas.ReversoDetalleService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.ReversoDetalleAmortizacionForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
public class ReversoDetalleAmortizacionAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ReversoDetalleAmortizacionAction.class);

	private ReversoDetalleService reversoDetalleManejador;
	private ArchivosService archivosManejador;
	  
	@SuppressWarnings("unchecked")
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		ReversoDetalleAmortizacionForm forma = (ReversoDetalleAmortizacionForm) form;
		log.info(forma.getUser().getUsuario()+": Consultando...");
		if("consultarSubOp".equals(forma.getSubOp())){
			if(forma.getTxtContrato() != null){
				obtenerDatosGenerales(forma);
				forma.setMensajeExitoProceso("SE GENERO LA CONSULTA..");	
			}
		}else if("simularSubOp".equals(forma.getSubOp())){
			
			obtenerDatosGenerales(forma);
	
			Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "numeroContrato like ?", "%"+forma.getTxtContrato()+"%");
			List<Amortizaciones> consultalist = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ",operaciones.getIdOper());
			double mensualidad = 0.0; 
			
			Long numRecibo = (Long) getSiafaManejador().findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.numeroRecibo"), "id.idOper = ? order by id.idPolizaSeguros desc", operaciones.getIdOper());
			
			if(numRecibo == null){
				forma.setMensajeNORecibosAreversar("NO hay Pagos a Reversar");
				throw new ValidationException("error.validacion"," NO hay Pagos a Reversar ", "");
			}else{
				forma.setMensajeNORecibosAreversar(" ");
			}
			
			//TODO Cambiar forma de obtener el objeto FmatfTRelAmortizaSeguro 
			//FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = (FmatfTRelAmortizaSeguro) getSiafaManejador().findUniqueByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? order by id.idPolizaSeguros desc", operaciones.getIdOper(),numRecibo);
			Long idPolizaSeguro = (Long) getSiafaManejador().findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.idPolizaSeguros"), "id.idOper = ? and id.numeroRecibo = ?", operaciones.getIdOper(),numRecibo);
			List<FmatfTRelAmortizaSeguro> lstfmatfTRelAmortizaSeguro = (List<FmatfTRelAmortizaSeguro>) getSiafaManejador().findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? and id.idPolizaSeguros = ?", operaciones.getIdOper(),numRecibo, idPolizaSeguro);
			FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = lstfmatfTRelAmortizaSeguro.get(0);
			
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
						forma.setMensajeReciboIncremento("El numero de recibo de Incremento es: "+numeroRecibo);			
					}else{
						forma.setMensajeReciboIncremento(" ");
					}
				}
			}
			
			if(reversoDetalleManejador.consultarRecibosPagados(operaciones.getIdOper(),numRecibo)){
				forma.setMensajeExistenPagosAReversar("Existen Recibos Con Pagos a Reversar");
			}else{
				forma.setMensajeExistenPagosAReversar(" ");
			}
			
			
			if (numeroRecibo == null || new Long(0).equals(numeroRecibo)) {
				throw new FinanMadridException("error.validacion", "Este Contrato, no tiene incrementos..");
			}
			
			List<Amortizaciones> listaSimulacion = null;
			listaSimulacion = (List<Amortizaciones>)reversoDetalleManejador.consultarSimuladorReversoIncrementos(operaciones.getIdOper(), numeroRecibo,fmatfTRelAmortizaSeguro.getId().getIdPolizaSeguros());
			request.setAttribute("simuladaList", listaSimulacion);
			
			forma.setMensajeExitoProceso("SE GENERO LA SIMULACIÓN..");	
			
			
			
		}else if("reversarSubOp".equals(forma.getSubOp())){
			Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "numeroContrato like ?", "%"+forma.getTxtContrato()+"%");

			Long numRecibo = (Long) getSiafaManejador().findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.numeroRecibo"), "id.idOper = ? order by id.idPolizaSeguros desc", operaciones.getIdOper());
			
			Long idPolizaSeguro = (Long) getSiafaManejador().findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.idPolizaSeguros"), "id.idOper = ? and id.numeroRecibo = ?", operaciones.getIdOper(),numRecibo);
			List<FmatfTRelAmortizaSeguro> lstfmatfTRelAmortizaSeguro = (List<FmatfTRelAmortizaSeguro>) getSiafaManejador().findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? and id.idPolizaSeguros = ?", operaciones.getIdOper(),numRecibo, idPolizaSeguro);
			FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = lstfmatfTRelAmortizaSeguro.get(0);			
			//FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = (FmatfTRelAmortizaSeguro) getSiafaManejador().findUniqueByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? order by id.idPolizaSeguros desc", operaciones.getIdOper(),numRecibo);

//			FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = (FmatfTRelAmortizaSeguro) getSiafaManejador().findUniqueByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? order by id.idPolizaSeguros desc", operaciones.getIdOper());
			Long numeroRecibo = 0L; 
			if(fmatfTRelAmortizaSeguro != null){
				if(fmatfTRelAmortizaSeguro.getId() != null){
					if(fmatfTRelAmortizaSeguro.getId().getNumeroRecibo() != null){
						numeroRecibo = fmatfTRelAmortizaSeguro.getId().getNumeroRecibo();
						forma.setMensajeReciboIncremento("El numero de recibo de Incremento es: "+numeroRecibo);			
					}else{
						forma.setMensajeReciboIncremento(" ");
					}
				}
			}
			
			if(reversoDetalleManejador.consultarRecibosPagados(operaciones.getIdOper(),numRecibo)){
				forma.setMensajeExistenPagosAReversar("Existen Recibos Con Pagos a Reversar");
				throw new ValidationException("error.validacion"," Existen Recibos Con Pagos a Reversar ", "");
			}else{
				forma.setMensajeExistenPagosAReversar(" ");
			}
			
			reversoDetalleManejador.guardarEliminacionReverso(operaciones.getIdOper(), numeroRecibo,fmatfTRelAmortizaSeguro.getId().getIdPolizaSeguros(),forma.getUser().getIdUsuario());
			forma.setMensajeExitoProceso("SE GENERO EL REVERSO..");	
		
		}else if("batchReversos".equals(forma.getSubOp())){
			//TODO Carga Archivo Seguros a Reversar
			try {
				reversoDetalleManejador.cargaReversosRenovacionesSeguros(forma.getArchivoReversos().getFileName(), forma.getArchivoReversos().getInputStream(), forma.getUser().getIdUsuario());
			} catch (FileNotFoundException e) {
				log.error("No se encontró el archivo");
				forma.setMensajeExitoCarga("No se encontró el archivo.");
				e.printStackTrace();
			} catch (IOException e) {
				log.error("Error al leer el archivo");
				forma.setMensajeExitoCarga("Error al leer el archivo.");
				e.printStackTrace();
			}
			forma.setMensajeExitoCarga("Archivo procesado.");
		}else if("consultarBitacora".equals(forma.getSubOp())){
			request.setAttribute("cargaArchivoList", archivosManejador.consultarCargaArchivos(Archivos.REVERSOS_RENOVACION_SEGUROS));
		}
		
	}

	
	@Override
	protected void init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		ReversoDetalleAmortizacionForm forma = (ReversoDetalleAmortizacionForm) form;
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
	private void obtenerDatosGenerales(ReversoDetalleAmortizacionForm forma){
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
	
	public void setReversoDetalleManejador(
			ReversoDetalleService reversoDetalleManejador) {
		this.reversoDetalleManejador = reversoDetalleManejador;
	}


	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	
}
