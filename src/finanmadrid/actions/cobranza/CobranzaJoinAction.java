package finanmadrid.actions.cobranza;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.apertura.Personable;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.cobranza.CarteraJoinService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.cobranza.CobranzaJoinForm;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.SqlOperacionesCliente;

/**
 * Objeto web de integracion de cuentas de cobranza
 * @author jbaldera
 *
 */
public class CobranzaJoinAction extends SiafaAction
{
	//private CobranzaService cobranzaManejador;
	//private CarteraService carteraManejador;
	private CarteraJoinService carteraJoinManejador;
	private void preContext(CobranzaJoinForm form)
	{
		//form.setPgOperasClient(new PagedForm(""));
		if(form.getLstOperasClient() == null)
		{
			form.setLstOperasClient(new ArrayList<SqlOperacionesCliente>());
		}
	}
	
	public ActionForward init(ActionMapping mapping, ActionForm sform,HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException 
	{
		CobranzaJoinForm form = (CobranzaJoinForm) sform;
		form.setForward(SiafaConstantes.EXITO);	
		preContext(form);
		return listar( mapping,  sform, request,  response);
	}

	public ActionForward listar(ActionMapping mapping, ActionForm sform,HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException 
	{
		CobranzaJoinForm form = (CobranzaJoinForm) sform;
		form.setForward(SiafaConstantes.EXITO);
		preContext(form);
		try{
			form.setLstOperasClient(carteraJoinManejador.findSpread(null));
		}catch(Exception e){
			registrarErrores(request, SiafaHandlerException.handler(e));
		}
		return mapping.findForward(form.getForward());
	}
	
	private void uniContext(CobranzaJoinForm form) throws Exception
	{
		Object vo = carteraJoinManejador.findPerson(form.getRfc());
		if(vo instanceof Fisicas)
		{
			form.setClient(Decora.getFullName((Personable)vo));
		}else if(vo instanceof Morales){
			form.setClient(((Morales)vo).getRazonSocial());
		}
		form.setLstOperasClient(carteraJoinManejador.findSpread(form.getRfc()));
		
	}
	public ActionForward asignar(ActionMapping mapping, ActionForm sform,HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException 
	{
		CobranzaJoinForm form = (CobranzaJoinForm) sform;
		form.setForward("RFCASG");
		preContext(form);
		
		try
		{
			uniContext(form);
		}catch(Exception e){
			registrarErrores(request, SiafaHandlerException.handler(e));
		}
		return mapping.findForward(form.getForward());
	}

	public ActionForward update(ActionMapping mapping, ActionForm sform,HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException 
	{
		CobranzaJoinForm form = (CobranzaJoinForm) sform;
		form.setForward("RFCASG");
		preContext(form);
		try{
			carteraJoinManejador.guardarIntegracion(form.getLstOperasClient());
			uniContext(form);
		}catch(Exception e){
			registrarErrores(request, SiafaHandlerException.handler(e));
		}
		return listar( mapping,  sform, request,  response);
	}
	/**
	 * @return
	 */
	public CarteraJoinService getCarteraJoinManejador() {
		return carteraJoinManejador;
	}
	/**
	 * 
	 */
	public void setCarteraJoinManejador(CarteraJoinService carteraJoinManejador) {
		this.carteraJoinManejador = carteraJoinManejador;
	}
	
	/**
	 * 
	 * @param mapping
	 * @param sform
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward getback(ActionMapping mapping, ActionForm sform,HttpServletRequest request, HttpServletResponse response) 
	{
		return  mapping.findForward("RETURN");
		
	}
}
