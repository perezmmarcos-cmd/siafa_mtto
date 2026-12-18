package finanmadrid.actions.soporte;

/***
 * @author jeanvega
 **/
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.procesos.ProcesoNegocio;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.dominio.procesos.ProcesosActivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.soporte.ProcesosActivosForm;

/**
 * 
 * @author AMARROQUIN
 * @since 20181204
 *
 */
public class ProcesosActivosAction extends MenuSiafaAction {

	private ProcesosActivosService procesosActivosManejador; 

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#consultar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		ProcesosActivosForm forma = (ProcesosActivosForm) form;
		forma.getPagProcesos().updateCurrentPage(request);
		try {
			forma.getPagProcesos().setMaxRows(procesosActivosManejador.contarProcesosActivos(forma.getIdProceso(), forma.getDescripcion(), forma.getActivo()));
			forma.setProcesosList(procesosActivosManejador.consultarProcesosActivos(forma.getIdProceso(), forma.getDescripcion(), forma.getActivo(), forma.getPagProcesos().getCurrentIndex(), forma.getPagProcesos().getPageSize()));			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar informacion de procesos activos");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#eliminar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		ProcesosActivosForm forma = (ProcesosActivosForm) form;
		try {
			procesosActivosManejador.ejecutarDesactivacionProcesoActivo(forma.getId());
			
			consultar(mapping, forma, request, response);
			forma.setOp("consultar");
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al desactivar proceso activo "+forma.getId());
		}
	}
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ProcesosActivosForm forma = (ProcesosActivosForm) form; 
		forma.setCatProcesosList(catalogosService.getCatalogoComoClaveDescripcion(ProcesoNegocio.class, "idProceso", "descripcion", Order.asc("descripcion")));
		
		List<NombreValor> catActivoList = new ArrayList<NombreValor>();
		catActivoList.add(new NombreValor("SI", "S"));
		catActivoList.add(new NombreValor("NO", "N"));
		forma.setCatActivoList(catActivoList);
	}


	public void setProcesosActivosManejador(ProcesosActivosService procesosActivosManejador) {
		this.procesosActivosManejador = procesosActivosManejador;
	}


}