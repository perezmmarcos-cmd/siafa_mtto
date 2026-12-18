package finanmadrid.actions.catalogos.tarifas;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService;
import finanmadrid.dominio.catalogos.tarifas.TarifasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.tarifas.TarifaForm;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20170913 - version inicial
 * 
 */
public class TarifaAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(TarifaAction.class);
	
	protected TarifasService tarifasManejador;
	protected ConsultasTarifasService consultasTarifasManejador;
	
	
	@Override
	protected void cancelar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		TarifaForm forma = (TarifaForm) form;
		forma.setForward("REGRESAR");
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		TarifaForm forma = (TarifaForm) form;
		
		if (forma.getIdEntidad() != null) {
			cargarDatosTarifa(forma.getIdEntidad(), forma);
		}
	}
	
	protected void cargarDatosTarifa(Long cveTarifa, TarifaForm forma) throws FinanMadridException {
		log.debug("Cargando datos de tarifa "+cveTarifa+"...");
		try {
			
			VwTarifas tarifa = (VwTarifas) siafaManejador.findById(cveTarifa, VwTarifas.class);
			cargarDatosTarifa(tarifa, forma);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al cargar datos de tarifa");
		}
	}
	
	
	protected void cargarDatosTarifa(VwTarifas tarifa, TarifaForm forma) throws FinanMadridException {
		log.debug("Cargando datos de tarifa...");
		try {
			if (tarifa != null) {
				forma.setNombre(tarifa.getNombre());
				forma.setAntiguedad(tarifa.getAntiguedad());
				forma.setClienteEmpleado(tarifa.getDescClienteEmpleado());
				forma.setTipoAutoTarifa(tarifa.getDescTipoAutoTarifa());
				forma.setTipoPersonaTarifa(tarifa.getDescTipoPersonaTarifa());
				forma.setTipoPlan(tarifa.getDescVariante());
				forma.setFechaInicioVigencia(tarifa.getFechaInicioVigencia());
				forma.setFechaFinVigencia(tarifa.getFechaFinVigencia());
				forma.setIdEstatusTarifa(tarifa.getIdEstatusTarifa());
				forma.setEstatusTarifa(tarifa.getDescEstatusTarifa());
			}
//			
//			SqlCondicionesTarifa condicionesTarifa = consultasTarifasManejador.consultarCondiciones(tarifa.getCveTarifa());
//			
//			if (condicionesTarifa != null) {
//				forma.setPlazoInicial(condicionesTarifa.getPlazoInicial());
//				forma.setPlazoFinal(condicionesTarifa.getPlazoFinal());
//				forma.setTasaBase(condicionesTarifa.getTasaBase());
//				forma.setSobreTasa(condicionesTarifa.getSobreTasa());
//				forma.setEnganche(condicionesTarifa.getEnganche());
//				forma.setComisionPrescriptor(condicionesTarifa.getComisionPrescriptor());
//				forma.setComisionApertura(condicionesTarifa.getComisionApertura());
//				forma.setComisionUDI(condicionesTarifa.getComisionUDI());
//			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al cargar datos de tarifa");
		}
	}

	public void setTarifasManejador(TarifasService tarifasManejador) {
		this.tarifasManejador = tarifasManejador;
	}

	public void setConsultasTarifasManejador(ConsultasTarifasService consultasTarifasManejador) {
		this.consultasTarifasManejador = consultasTarifasManejador;
	}
	
}
