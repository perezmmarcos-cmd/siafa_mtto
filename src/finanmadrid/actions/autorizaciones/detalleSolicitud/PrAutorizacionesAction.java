package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.PrAutorizacionesForm;
import finanmadrid.persistencia.pojo.FmatfCatPr;
import finanmadrid.persistencia.pojo.FmatfTPr;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class PrAutorizacionesAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(PrAutorizacionesAction.class);	

	private CreditoService creditoManejador;
	
	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		PrAutorizacionesForm prAutorizacionesForm = (PrAutorizacionesForm) baseForm;
		
		if ("prConsulta".equals(prAutorizacionesForm.getOp())){
			RegistroTiempos tiempo = new RegistroTiempos("PR_","CONSULTAR");
			tiempo.start();
			
			tiempo.imprimir();
		}else if ("prGuardar".equals(prAutorizacionesForm.getOp())){
			RegistroTiempos tiempo = new RegistroTiempos("PR_","GUARDAR");
			tiempo.start();
			FmatfTPr fmatfTPr =(FmatfTPr) siafaManejador.findUniqueByProperties(FmatfTPr.class , "prospectoOperaciones.idProsOper = ? ", prAutorizacionesForm.getIdProsOper());
			if(fmatfTPr!= null){
				fmatfTPr.setFmatfCatPr(new FmatfCatPr(prAutorizacionesForm.getComboPr()));
				siafaManejador.guardar(fmatfTPr);
			}else{
				FmatfTPr fmat = new FmatfTPr();
				fmat.setFechaAuditoria(new Date());
				fmat.setFmatfCatPr(new FmatfCatPr(prAutorizacionesForm.getComboPr()));
				fmat.setProspectoOperaciones(new ProspectoOperaciones(prAutorizacionesForm.getIdProsOper()));
				siafaManejador.guardar(fmat);
			}
			
			tiempo.imprimir();
		}
		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		PrAutorizacionesForm prAutorizacionesForm = (PrAutorizacionesForm) baseForm;
		prAutorizacionesForm.setListaPr(catalogosService.getCatalogoComoClaveDescripcion(FmatfCatPr.class, "idPrCat", "descripcion"));
	
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		PrAutorizacionesForm prAutorizacionesForm = (PrAutorizacionesForm) baseForm;
		FmatfTPr fmatfTPr =(FmatfTPr) siafaManejador.findUniqueByProperties(FmatfTPr.class , "prospectoOperaciones.idProsOper = ? ", prAutorizacionesForm.getIdProsOper());
		if(fmatfTPr != null){
			prAutorizacionesForm.setComboPr(fmatfTPr.getFmatfCatPr().getIdPrCat());
		}

	}
	
}
