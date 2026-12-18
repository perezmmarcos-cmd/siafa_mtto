package finanmadrid.actions.cobranza;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.cobranza.CobranzaConsultasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.MasivoAsignaCondonaMoratoriosForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.servicios.FilterService;

public class MasivoAsignaCondonaMoratoriosAction extends MenuSiafaAction {
	
	@SuppressWarnings("unused")
	private FilterService filterService;
	private CobranzaConsultasService cobranzaConsultasManejador;

	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		MasivoAsignaCondonaMoratoriosForm forma = (MasivoAsignaCondonaMoratoriosForm) form;
		
		if("masivoCalculado".equals(forma.getSubOp())){
			
				Date fechaHoy = Parser.mkDateIni(new Date());
				Date fechaParametro = Parser.mkDate(forma.getFechaEntrada());
				
				if(fechaHoy.before(fechaParametro)){
					forma.setMensajeExitoProceso("ERROR: La fecha ingresada es mayor al dia de hoy");
					return;
				}
				
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.INDICADOR_TERMINO_COBROS_APLICADOS );
				if(catParametros != null){
					if("INACTIVO".equals(catParametros.getValor())){
						forma.setMensajeExitoProceso("ERROR: La aplicacion de cobros no ha finalizado, consultar con FINANZAS...");
						return;
						
					}
				}
				
				RegistroTiempos tiempo = new RegistroTiempos("GUARDAR","MASIVO_CALCULADO_COBRANZA");
				//cobranzaConsultasManejador.guardarMasivoEliminarInconsistencias(forma.getUser().getIdUsuario(), forma.getComboCartera(),forma.getFechaEntrada());
				cobranzaConsultasManejador.guardarMasivoCalculadoAsignado(forma.getUser().getIdUsuario(), forma.getComboCartera(),forma.getFechaEntrada());
				forma.setMensajeExitoProceso("Se ejecuto correctamente la asignacion masiva de moratorio calculado ");
				tiempo.imprimir();
				
		}else if("masivoCondonado".equals(forma.getSubOp())){

				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.INDICADOR_TERMINO_COBROS_APLICADOS );
				if(catParametros != null){
					if("INACTIVO".equals(catParametros.getValor())){
						forma.setMensajeExitoProceso("ERROR: La aplicacion de cobros no ha finalizado, consultar con FINANZAS...");
						return;
						
					}
				}

				RegistroTiempos tiempo = new RegistroTiempos("GUARDAR","MASIVO_CONDONADO_COBRANZA");
				cobranzaConsultasManejador.guardarMasivoCondonado(forma.getUser().getIdUsuario(), forma.getComboCondonado());
				forma.setMensajeExitoProceso("Se ejecuto correctamente la asignacion masiva de moratorio condonado ");
				tiempo.imprimir();
			
		}
	}
	

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		MasivoAsignaCondonaMoratoriosForm forma = (MasivoAsignaCondonaMoratoriosForm) form;
		forma.setListaCarteras(getCatalogosService().getCatalogoComoClaveDescripcion(Cartera.class, "idCartera", "descripcion", Order.asc("descripcion"),true, "idCartera", (short)7,(short)8,(short)9,(short)6));
		forma.setListaCarterasCondona(getCatalogosService().getCatalogoComoClaveDescripcion(Cartera.class, "idCartera", "descripcion", Order.asc("descripcion"),true, "idCartera", (short)7,(short)8,(short)9,(short)6));

	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	public void setCobranzaConsultasManejador(
			CobranzaConsultasService cobranzaConsultasManejador) {
		this.cobranzaConsultasManejador = cobranzaConsultasManejador;
	}
	
	
		
}
