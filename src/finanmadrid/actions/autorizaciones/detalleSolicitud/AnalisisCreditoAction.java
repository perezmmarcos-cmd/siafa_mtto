package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.calidad.AnalisisCreditoForm;
import finanmadrid.persistencia.pojo.FmatfTBitEvaluacionAnalisis;
import finanmadrid.persistencia.pojo.FmatfTCatAtribuibleComercial;
import finanmadrid.persistencia.pojo.FmatfTCatCausaAval;
import finanmadrid.persistencia.pojo.FmatfTCatCausaIncompleto;
import finanmadrid.persistencia.pojo.FmatfTCatCausaRechazo;
import finanmadrid.persistencia.pojo.FmatfTCatEstudio;
import finanmadrid.persistencia.pojo.FmatfTCatQuienRecomienda;
import finanmadrid.persistencia.pojo.FmatfTCatVisitaOcular;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.servicios.FilterService;

public class AnalisisCreditoAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(AnalisisCreditoAction.class);
	protected FilterService filterService;
	private CreditoService creditoManejador;


	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		AnalisisCreditoForm forma =  (AnalisisCreditoForm) baseForm;
		
		if("Guardar".equals(forma.getOp())){
			  FmatfTBitEvaluacionAnalisis fmatfTBitEvaluacionAnalisis =(FmatfTBitEvaluacionAnalisis)siafaManejador.findUniqueByProperties(FmatfTBitEvaluacionAnalisis.class, "prospectoOperaciones.idProsOper = ?", forma.getIdProsOper());
			  if(fmatfTBitEvaluacionAnalisis != null){
				  fmatfTBitEvaluacionAnalisis.setFecha(new Date());
				  fmatfTBitEvaluacionAnalisis.setFmatfTCatCausaAval(new FmatfTCatCausaAval(forma.getComboCausaAval()));
				  fmatfTBitEvaluacionAnalisis.setFmatfTCatCausaRechazo(new FmatfTCatCausaRechazo(forma.getComboCausaRechazo()));
				  fmatfTBitEvaluacionAnalisis.setFmatfTCatEstudio(new FmatfTCatEstudio(forma.getComboEstudio()));
				  fmatfTBitEvaluacionAnalisis.setFmatfTCatQuienRecomienda(new FmatfTCatQuienRecomienda(forma.getComboQuienRecomienda()));
				  fmatfTBitEvaluacionAnalisis.setFmatfTCatVisitaOcular(new FmatfTCatVisitaOcular(forma.getComboVisitaOcular()));
				  fmatfTBitEvaluacionAnalisis.setFmatfTCatCausaIncompleto(new FmatfTCatCausaIncompleto(forma.getComboCausaIncompleto()));
				  fmatfTBitEvaluacionAnalisis.setFmatfTCatAtribuibleComercial(new FmatfTCatAtribuibleComercial(forma.getComboAtribuibleComercial()));
				  fmatfTBitEvaluacionAnalisis.setProspectoOperaciones(new ProspectoOperaciones(forma.getIdProsOper()));
				  
				  siafaManejador.guardar(fmatfTBitEvaluacionAnalisis);				  
				  //creditoManejador.guardarCreditoBitacora(forma.getIdProsOper(), ModuloCredito.AUTORIZACIONES.getClave(), AccionesCredito.ANALISIS_MIS.getClave());
			  }else{
				  FmatfTBitEvaluacionAnalisis evaluacionAnalisis = new FmatfTBitEvaluacionAnalisis();
				  evaluacionAnalisis.setFecha(new Date());
				  evaluacionAnalisis.setFmatfTCatCausaAval(new FmatfTCatCausaAval(forma.getComboCausaAval()));
				  evaluacionAnalisis.setFmatfTCatCausaRechazo(new FmatfTCatCausaRechazo(forma.getComboCausaRechazo()));
				  evaluacionAnalisis.setFmatfTCatEstudio(new FmatfTCatEstudio(forma.getComboEstudio()));
				  evaluacionAnalisis.setFmatfTCatQuienRecomienda(new FmatfTCatQuienRecomienda(forma.getComboQuienRecomienda()));
				  evaluacionAnalisis.setFmatfTCatVisitaOcular(new FmatfTCatVisitaOcular(forma.getComboVisitaOcular()));
				  evaluacionAnalisis.setFmatfTCatCausaIncompleto(new FmatfTCatCausaIncompleto(forma.getComboCausaIncompleto()));
				  evaluacionAnalisis.setFmatfTCatAtribuibleComercial(new FmatfTCatAtribuibleComercial(forma.getComboAtribuibleComercial()));
				  evaluacionAnalisis.setProspectoOperaciones(new ProspectoOperaciones(forma.getIdProsOper()));
				  siafaManejador.guardar(evaluacionAnalisis);
				  //creditoManejador.guardarCreditoBitacora(forma.getIdProsOper(), ModuloCredito.AUTORIZACIONES.getClave(), AccionesCredito.ANALISIS_MIS.getClave());

			  }
		}
	}
	


	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		AnalisisCreditoForm forma =  (AnalisisCreditoForm) baseForm;

		FmatfTBitEvaluacionAnalisis fmatfTBitEvaluacionAnalisis =(FmatfTBitEvaluacionAnalisis)siafaManejador.findUniqueByProperties(FmatfTBitEvaluacionAnalisis.class, "prospectoOperaciones.idProsOper = ?", forma.getIdProsOper());
		if(fmatfTBitEvaluacionAnalisis != null){
			forma.setComboCausaAval(fmatfTBitEvaluacionAnalisis.getFmatfTCatCausaAval().getIdCausaAval());
			forma.setComboCausaRechazo(fmatfTBitEvaluacionAnalisis.getFmatfTCatCausaRechazo().getIdCausaRechazo());
			forma.setComboEstudio(fmatfTBitEvaluacionAnalisis.getFmatfTCatEstudio().getIdEstudio());
			forma.setComboQuienRecomienda(fmatfTBitEvaluacionAnalisis.getFmatfTCatQuienRecomienda().getIdQuienRecomienda());
			forma.setComboVisitaOcular(fmatfTBitEvaluacionAnalisis.getFmatfTCatVisitaOcular().getIdVisitaOcular());	
			forma.setComboCausaIncompleto(fmatfTBitEvaluacionAnalisis.getFmatfTCatCausaIncompleto().getIdCausaIncompleto());	
			forma.setComboAtribuibleComercial(fmatfTBitEvaluacionAnalisis.getFmatfTCatAtribuibleComercial().getIdAtribuible());	
					
			
		}  
	
	}


	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
		AnalisisCreditoForm forma =  (AnalisisCreditoForm) baseForm;
		
		forma.setListaCausaAval(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatCausaAval.class, "idCausaAval", "descripcion"));
		forma.setListaCausaRechazo(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatCausaRechazo.class, "idCausaRechazo", "descripcion"));
		forma.setListaEstudio(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatEstudio.class, "idEstudio", "descripcion"));
		forma.setListaQuienRecomienda(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatQuienRecomienda.class, "idQuienRecomienda", "descripcion"));
		forma.setListaVisitaOcular(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatVisitaOcular.class, "idVisitaOcular", "descripcion"));
		forma.setListaCausaIncompleto(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatCausaIncompleto.class, "idCausaIncompleto", "descripcion"));
		forma.setListaAtribuibleComercial(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatAtribuibleComercial.class, "idAtribuible", "descripcion"));


	}
	
	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}
}
