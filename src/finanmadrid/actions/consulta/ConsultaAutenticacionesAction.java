package finanmadrid.actions.consulta;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.consultas.AutenticacionesService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.consulta.ConsultaAutenticacionesForm;
import finanmadrid.persistencia.pojo.VwAutenticaciones;
import finanmadrid.xls.AutenticacionesXLS;
/**
 * 
 * @author amarroqu
 *
 */
public class ConsultaAutenticacionesAction extends SiafaAction {
	private static final Log log = LogFactory.getLog(ConsultaAutenticacionesAction.class);

	private AutenticacionesService autenticacionesManejador;
	
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Consulta autenticación");
		ConsultaAutenticacionesForm forma = (ConsultaAutenticacionesForm) form;
		try {
			forma.reset();
			forma.setForward(SiafaConstantes.EXITO);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}
	
	
	public ActionForward consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Consultando autenticaciones...");
		ConsultaAutenticacionesForm forma = (ConsultaAutenticacionesForm) form;
		forma.setForward(SiafaConstantes.EXITO);
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CONSULTA_AUTENTICA_BURO","CONSULTAR");
			tiempo.start();
			forma.setLstAutenticaciones(autenticacionesManejador.consultaAutenticaciones(forma.getTxtNombreC(), forma.getTxtPaternoC(), forma.getTxtMaternoC(), forma.getTxtNombreP(), forma.getTxtPaternoP(), forma.getTxtMaternoP(), Parser.mkDate(forma.getTxtFecIni(), "dd/MM/yyyy"), Parser.mkDate(forma.getTxtFecFin(), "dd/MM/yyyy")));
			tiempo.detener();
			tiempo.imprimir();
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}
	
	
	public ActionForward generarReporteXLS(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Generando reporte de consulta autenticaciones");
		ConsultaAutenticacionesForm forma = (ConsultaAutenticacionesForm) form;
		forma.setForward(null);
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CONSULTA_AUTENTICA_BURO","CONSULTAR");
			tiempo.start();
			List<VwAutenticaciones> autenticacionesList = autenticacionesManejador.consultaAutenticaciones(forma.getTxtNombreC(), forma.getTxtPaternoC(), forma.getTxtMaternoC(), forma.getTxtNombreP(), forma.getTxtPaternoP(), forma.getTxtMaternoP(), Parser.mkDate(forma.getTxtFecIni(), "dd/MM/yyyy"), Parser.mkDate(forma.getTxtFecFin(), "dd/MM/yyyy"));
			AutenticacionesXLS informe = new AutenticacionesXLS();
			informe.setSubirRespons(true);
			informe.setContCol(19);
			informe.setAutenticacionesList(autenticacionesList);
			informe.generarExcel(request, response, "", "", "ReporteBuro");
			tiempo.detener();
			tiempo.imprimir();
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}


	public void setAutenticacionesManejador(AutenticacionesService autenticacionesManejador) {
		this.autenticacionesManejador = autenticacionesManejador;
	}
}
