/**
 * 
 */
package finanmadrid.actions.catalogos.tarifas;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService;
import finanmadrid.dominio.catalogos.tarifas.TarifasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.tarifas.TarifaPlazosEdicionForm;
import finanmadrid.persistencia.pojo.PlazosMaximos;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20170921 - version inicial
 * 
 */
public class TarifaPlazosEdicionAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(TarifaPlazosEdicionAction.class);
	
	private TarifasService tarifasManejador;
	private ConsultasTarifasService consultasTarifasManejador;

	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		TarifaPlazosEdicionForm forma = (TarifaPlazosEdicionForm) form;		
		log.info(forma.getUser().getUsuario()+": Guardando plazos maximos...");
		
		tarifasManejador.guardarPlazosMaxMin(forma.getIdEntidad(), forma.getModelo(), forma.getPlazoMaximo(), forma.getPlazoMinimo());
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","La regla en el plazo "));
		
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		TarifaPlazosEdicionForm forma = (TarifaPlazosEdicionForm) form;
		
		
		if (forma.getIdEntidad() != null && forma.getModelo() != null) {
			cargarDatosTarifa(forma.getIdEntidad(), forma.getModelo(), forma);
		} else {
			forma.setModelosList(consultasTarifasManejador.consultarRangoAntiguedad(forma.getAntiguedad()));
		}
	}
	
	private void cargarDatosTarifa(Long cveTarifa, Long modelo, TarifaPlazosEdicionForm forma) throws FinanMadridException {
		try {
			List<ClaveDescripcion> modelosList = new ArrayList<ClaveDescripcion>();
			modelosList.add(new ClaveDescripcion(modelo, modelo+""));
			forma.setModelosList(modelosList);
			PlazosMaximos tarifa = (PlazosMaximos) siafaManejador.findUniqueByProperties(PlazosMaximos.class, "cveTarifa = ? and modelo = ? ", cveTarifa, modelo);
			
			if (tarifa != null) {
				forma.setPlazoMinimo(tarifa.getPlazoMin());
				forma.setPlazoMaximo(tarifa.getPlazoMax());
			}
			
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
