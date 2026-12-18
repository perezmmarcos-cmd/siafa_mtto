package finanmadrid.actions.consulta;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.consultas.ConsultaActualizaPolizaAutoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ConsultaActualizaPolizaAutoForm;
import finanmadrid.persistencia.pojo.FmatfCatBrokerSeguroExterno;
import finanmadrid.persistencia.pojo.FmatfCatOrigenSeguroExterno;
import finanmadrid.persistencia.pojo.FmatfTSeguroExterno;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoras;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.servicios.CatalogosService;

public class ConsultaActualizaPolizaAutoAction extends SiafaBaseAction{
	ConsultaActualizaPolizaAutoService consultaActualizaPolizaAutoManejador;
	private CatalogosService catalogosManejador;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {

		ConsultaActualizaPolizaAutoForm forma = (ConsultaActualizaPolizaAutoForm) baseForm;
		
		if ("actualizar".equals(forma.getOp())) {
			
			RegistroTiempos tiempo = new RegistroTiempos("DETALLE_OPERACION_VIGENCIA","ACTUALIZAR");
			tiempo.start();
			consultaActualizaPolizaAutoManejador.guardarPolizaAuto(forma.getIdProsOper(), forma.getFechaPolizaAuto());
			forma.setMensajeActualizaPolizaAuto("Vigencia para poliza de Auto ACTUALIZADA...");
			tiempo.detener();
			tiempo.imprimirConTiempos();
		}
		
		
		if ("actualizarPoliza".equals(forma.getOp())) {
			
			RegistroTiempos tiempo = new RegistroTiempos("DETALLE_OPERACION_POLIZA","ACTUALIZAR");
			tiempo.start();
			consultaActualizaPolizaAutoManejador.guardarPoliza(forma.getIdProsOper(), forma.getPoliza());
			forma.setMensajeActualizaPolizaAuto("Poliza de Auto ACTUALIZADA...");
			tiempo.detener();
			tiempo.imprimirConTiempos();
		}
		
		if ("actualizarAseguradora".equals(forma.getOp())) {
			
			RegistroTiempos tiempo = new RegistroTiempos("DETALLE_OPERACION_ASEGURADORA","ACTUALIZAR");
			tiempo.start();
			
			if(SiafaConstantes.CERO_LONG.equals(forma.getComboAseguradoras())   ){
				forma.setMensajeActualizaAseguradora("Eleji un valor para ser actualizado...");
			}else{
				consultaActualizaPolizaAutoManejador.guardarSeguroExternoAseguradora(forma.getIdProsOper(), forma.getComboAseguradoras(),forma.getUser().getIdUsuario());
				forma.setMensajeActualizaAseguradora("Aseguradora ACTUALIZADA...");
			}
			
			tiempo.detener();
			tiempo.imprimirConTiempos();
		}
		if ("actualizarPrimasAuto".equals(forma.getOp())) {
			
			RegistroTiempos tiempo = new RegistroTiempos("DETALLE_OPERACION_ASEGURADORA","PRIMAS");
			tiempo.start();
			if(!"11".equals(forma.getComboOrigenExterno().toString()+forma.getComboBrokerExterno().toString()))
				forma.setMensajeActualizaAseguradora("Solo se pueden actualizar los montos de prima para seguro Externo y Broker Murguia");
			else{
				if(forma.getDerechoPolExterno()== 0.0||
						forma.getPrimaNetaExterno()==0.0||
						forma.getIvaPrimaExterno()==0.0){
					
					forma.setMensajeActualizaAseguradora("Los montos de las primas deben ser capturados");
				}else{
					consultaActualizaPolizaAutoManejador.guardarPrimas(forma.getIdProsOper(), forma.getDerechoPolExterno(),forma.getPrimaNetaExterno(), forma.getIvaPrimaExterno());
					forma.setMensajeActualizaAseguradora("Datos prima ACTUALIZADA...");
				}				
			}

			tiempo.detener();
			tiempo.imprimirConTiempos();
		}
		
		if ("actualizarBroker".equals(forma.getOp())) {
			
			RegistroTiempos tiempo = new RegistroTiempos("DETALLE_OPERACION_BROKER","ACTUALIZAR");
			tiempo.start();
			
			if(SiafaConstantes.CERO_LONG.equals(forma.getComboBrokerExterno())   ){
				forma.setMensajeActualizaAseguradora("Eleji un valor para ser actualizado...");
			}else{
				consultaActualizaPolizaAutoManejador.guardarSeguroExternoBroker(forma.getIdProsOper(), forma.getComboBrokerExterno(),forma.getUser().getIdUsuario());
				forma.setMensajeActualizaAseguradora("Broker ACTUALIZADA...");
			}
			
			tiempo.detener();
			tiempo.imprimirConTiempos();
		}
		
		if ("actualizarOrigen".equals(forma.getOp())) {
			
			RegistroTiempos tiempo = new RegistroTiempos("DETALLE_OPERACION_ORIGEN","ACTUALIZAR");
			tiempo.start();
			
			if(SiafaConstantes.CERO_LONG.equals(forma.getComboOrigenExterno())   ){
				forma.setMensajeActualizaAseguradora("Eleji un valor para ser actualizado...");
			}else{
				consultaActualizaPolizaAutoManejador.guardarSeguroExternoOrigen(forma.getIdProsOper(), forma.getComboOrigenExterno(),forma.getUser().getIdUsuario());
				forma.setMensajeActualizaAseguradora("Origen ACTUALIZADA...");
			}
			
			tiempo.detener();
			tiempo.imprimirConTiempos();
		}
		
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		ConsultaActualizaPolizaAutoForm forma = (ConsultaActualizaPolizaAutoForm) baseForm;

		forma.setListaAseguradoras(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfTCatAseguradoras.class, "idAseguradora", "descripcion"));
		forma.setListaOrigenExterno(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfCatOrigenSeguroExterno.class, "idOrigenSeguroExterno", "descripcion"));
		forma.setListaBrokerExterno(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfCatBrokerSeguroExterno.class, "idBrokerSeguroExterno", "descripcion"));
		
		Operaciones operaciones= (Operaciones)siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
		
		if(operaciones!=null){
			 forma.setFechaPolizaAuto(Parser.shDate(operaciones.getFechaVencimientoPoliza()));
			 forma.setPoliza(operaciones.getPoliza());
		}
		
		FmatfTSeguroExterno fmatfTSeguroExterno= (FmatfTSeguroExterno)siafaManejador.findUniqueByProperties(FmatfTSeguroExterno.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
		
		if(fmatfTSeguroExterno != null ){
			if(fmatfTSeguroExterno.getFmatfTCatAseguradoras()!=null){
				forma.setComboAseguradoras(fmatfTSeguroExterno.getFmatfTCatAseguradoras().getIdAseguradora());
			}
			if(fmatfTSeguroExterno.getFmatfCatBrokerSeguroExterno()!=null){
				forma.setComboBrokerExterno(fmatfTSeguroExterno.getFmatfCatBrokerSeguroExterno().getIdBrokerSeguroExterno());
			}
			if(fmatfTSeguroExterno.getFmatfCatOrigenSeguroExterno()!=null){
				forma.setComboOrigenExterno(fmatfTSeguroExterno.getFmatfCatOrigenSeguroExterno().getIdOrigenSeguroExterno());
			}
		}

		FmatfTCotizacionSeguro fmatfTCotizacionSeguro = consultaActualizaPolizaAutoManejador.obtenerUltimaCotizacionSeguro(new Long(forma.getIdProsOper()), 1L);
		if (fmatfTCotizacionSeguro != null){
			forma.setDerechoPolExterno(fmatfTCotizacionSeguro.getDerechoPoliza()==null?0.0:fmatfTCotizacionSeguro.getDerechoPoliza());
			forma.setPrimaNetaExterno(fmatfTCotizacionSeguro.getPrimaNeta()==null?0.0:fmatfTCotizacionSeguro.getPrimaNeta());
			forma.setIvaPrimaExterno(fmatfTCotizacionSeguro.getIva()==null?00.0:fmatfTCotizacionSeguro.getIva());
		}else{
			forma.setDerechoPolExterno(0.0);
			forma.setPrimaNetaExterno(0.0);
			forma.setIvaPrimaExterno(0.0);
		}
		
		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", forma.getIdProsOper());
		ResidenciaMovtosCotizacion residenciaMovtosCotizacion = (ResidenciaMovtosCotizacion) siafaManejador.findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio = 3 and id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

		if(residenciaMovtosCotizacion != null) {
			ProspectoOperaciones prospectoOperaciones= (ProspectoOperaciones)siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", forma.getIdProsOper());
			forma.setOrigenBrokerAseguradoraParaInternos("Es un contrato con seguro interno: \n\nEl origen es FINANMADRID "+(residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion()==1L?"FINANCIADO":"CONTADO")+" \nEl broker es  "+(prospectoOperaciones.getFmatfTCatTipoBroker()==null?"":prospectoOperaciones.getFmatfTCatTipoBroker().getDescripcion())+" \nLa aseguradora es  "+prospectoOperaciones.getNombreAseguradora());
			forma.setActivaMensajeInternos(true);
		}else {
			forma.setOrigenBrokerAseguradoraParaInternos("");
			forma.setActivaMensajeInternos(false);
		}
		
	}
	
	

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
	}

	public ConsultaActualizaPolizaAutoService getConsultaActualizaPolizaAutoManejador() {
		return consultaActualizaPolizaAutoManejador;
	}

	public void setConsultaActualizaPolizaAutoManejador(
			ConsultaActualizaPolizaAutoService consultaActualizaPolizaAutoManejador) {
		this.consultaActualizaPolizaAutoManejador = consultaActualizaPolizaAutoManejador;
	}

	public void setCatalogosManejador(CatalogosService catalogosManejador) {
		this.catalogosManejador = catalogosManejador;
	}

}
