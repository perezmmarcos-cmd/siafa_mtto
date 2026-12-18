package finanmadrid.actions.cobranza;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.beans.cobranza.VehiculosRetiradosBean;
import finanmadrid.dominio.cobranza.VehiculosRetiradosService;
import finanmadrid.dominio.consultas.DetalleService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.Paginador;
import finanmadrid.forms.cobranza.VehiculosRetiradosForm;
import finanmadrid.persistencia.pojo.SqlVehiculosRetirados;

public class VehiculosRetiradosAction extends SiafaAction {
	
    private VehiculosRetiradosService vehiculosRetiradosService;
    private DetalleService detalleManejador;// = new ConsultaDetalleManejador();
	//private ConsultaDetalleService consultaDetalleManejador;
    
	public ActionForward inicio(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
	{	
		VehiculosRetiradosForm vehiculosRetiradosForm=(VehiculosRetiradosForm)form;
		try{
			getUsuario(vehiculosRetiradosForm, request.getSession());
			cargaListas(vehiculosRetiradosForm.getVehiculosRetiradosBean(),vehiculosRetiradosForm,request,vehiculosRetiradosForm.getPaginadorVehiculos());
			vehiculosRetiradosForm.setForward("exito");
		}catch(Exception e){
			SiafaHandlerException.handler(e,vehiculosRetiradosForm.getErrores());
		}
		return mapping.findForward(vehiculosRetiradosForm.getForward());
	}
	
	public ActionForward ven(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
	{	
		VehiculosRetiradosForm vehiculosRetiradosForm = (VehiculosRetiradosForm)form;
		try{
			
			cargaListas(vehiculosRetiradosForm.getVehiculosRetiradosBean(),vehiculosRetiradosForm, request, vehiculosRetiradosForm.getPaginadorVehiculos());
			vehiculosRetiradosService.cargaDato(vehiculosRetiradosForm.getIdOper(),vehiculosRetiradosForm);
			//vehiculosRetiradosService.cargarBean(vehiculosRetiradosForm);
			detalleManejador.cargar(vehiculosRetiradosForm);//vehiculosRetiradosService.cargarDetalle(vehiculosRetiradosForm);//------>detalle de la operacion
		}catch(FinanMadridException ee)
		{
			ee.printStackTrace();
		}
			return mapping.findForward("salidaVen");
	}
	
	public ActionForward guarda(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
	{	
			VehiculosRetiradosForm vehiculosRetiradosForm = (VehiculosRetiradosForm)form;
			try{
				cargaListas(vehiculosRetiradosForm.getVehiculosRetiradosBean(),vehiculosRetiradosForm,request, vehiculosRetiradosForm.getPaginadorVehiculos());
				vehiculosRetiradosService.guardarEstatusRetirados(vehiculosRetiradosForm.getIdOper(),vehiculosRetiradosForm);
				detalleManejador.cargar(vehiculosRetiradosForm);//vehiculosRetiradosService.cargarDetalle(vehiculosRetiradosForm);//------>detalle de la operacion
				registrarMensajes(request, SiafaMessageFactory.createActionMessages("retirados.operacion.guardar"));
			}
			catch(FinanMadridException ee){
				ee.printStackTrace();
			}
				return mapping.findForward("guardar");
	}
	
	public ActionForward searchFilter(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
	{	
			VehiculosRetiradosForm vehiculosRetiradosForm = (VehiculosRetiradosForm)form;
			try{
				cargaListas(vehiculosRetiradosForm.getVehiculosRetiradosBean(),vehiculosRetiradosForm,request, vehiculosRetiradosForm.getPaginadorVehiculos());
			}catch(FinanMadridException ee)
			{
				ee.printStackTrace();
			}
				return mapping.findForward("search");
	}
	
	
	public ActionForward deleteGarantia(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)
	{	
			VehiculosRetiradosForm vehiculosRetiradosForm = (VehiculosRetiradosForm)form;
			try{
				vehiculosRetiradosService.deleteGara(vehiculosRetiradosForm.getIdOper());
				cargaListas(vehiculosRetiradosForm.getVehiculosRetiradosBean(),vehiculosRetiradosForm,request, vehiculosRetiradosForm.getPaginadorVehiculos());
				detalleManejador.cargar(vehiculosRetiradosForm);//vehiculosRetiradosService.cargarDetalle(vehiculosRetiradosForm);//------>detalle de la operacion
				registrarMensajes(request, SiafaMessageFactory.createActionMessages("retirados.operacion.eliminarr"));
			}catch(FinanMadridException ee)
			{
				ee.printStackTrace();
			}
				return mapping.findForward("salidaVen"); 
	}
	
	
	private void cargaListas(VehiculosRetiradosBean operadorBean, VehiculosRetiradosForm vehiculosRetiradosForm, HttpServletRequest request,Paginador pagedOperadoresForm) throws FinanMadridException
	{
		vehiculosRetiradosService.chLsts(vehiculosRetiradosForm);
		vehiculosRetiradosService.loadFields(vehiculosRetiradosForm);
		vehiculosRetiradosForm.getPaginadorVehiculos().updateCurrentPage(request); 
		pagedOperadoresForm.setPageSize(10);
		List<SqlVehiculosRetirados> list = (List<SqlVehiculosRetirados>) vehiculosRetiradosService.consultarVehiculosRetirados(operadorBean, vehiculosRetiradosForm);
		pagedOperadoresForm.setElementList(list);
		pagedOperadoresForm.getCurrentIndex();
	}
	
	
	public VehiculosRetiradosService getVehiculosRetiradosService() {
		return vehiculosRetiradosService;
	}

	public void setVehiculosRetiradosService(
			VehiculosRetiradosService vehiculosRetiradosService) {
		this.vehiculosRetiradosService = vehiculosRetiradosService;
	}

	public DetalleService getDetalleManejador() {
		return detalleManejador;
	}

	public void setDetalleManejador(DetalleService detalleManejador) {
		this.detalleManejador = detalleManejador;
	}	
}
