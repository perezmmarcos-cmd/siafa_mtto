/**
 * 
 */
package finanmadrid.actions.catalogos.tarifas;

import hildebrando.framework.util.FechaUtil;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.catalogos.tarifas.TarifasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.tarifas.TarifaVigenciaForm;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20180629 - version inicial
 * 
 */
public class TarifaVigenciaAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(TarifaVigenciaAction.class);
		
	private TarifasService tarifasManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#guardar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		TarifaVigenciaForm forma = (TarifaVigenciaForm) form;		
		log.info(forma.getUser().getUsuario()+": Guardando vigencia de tarifa...");
			
		tarifasManejador.guardarVigencia(forma.getCveTarifa(), Parser.mkDate(forma.getFechaVigencia()));
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","La vigencia"));
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		log.debug("Cargando datos iniciales pantalla Vigencia Tarifa...");
		TarifaVigenciaForm forma = (TarifaVigenciaForm) form;
		CatTarifas tarifa = (CatTarifas) siafaManejador.findById(forma.getCveTarifa(), CatTarifas.class);
		forma.setFechaVigencia(FechaUtil.formateaFechas(tarifa.getFechaFinVigencia(), "dd/MM/yyyy"));
	}

	public void setTarifasManejador(TarifasService tarifasManejador) {
		this.tarifasManejador = tarifasManejador;
	}
	
}
