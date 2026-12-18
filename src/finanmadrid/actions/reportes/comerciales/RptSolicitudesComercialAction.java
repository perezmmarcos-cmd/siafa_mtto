package finanmadrid.actions.reportes.comerciales;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.comerciales.RptSolicitudesComercialForm;
import finanmadrid.persistencia.filters.reportes.RptSolicitudesComercialSqlFilter;
import finanmadrid.persistencia.pojo.SqlRptSolicitudesComercial;

public class RptSolicitudesComercialAction extends MenuSiafaAction {

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		RptSolicitudesComercialForm forma = (RptSolicitudesComercialForm) form;
	
			forma.setFechaEntradaInicial(Parser.mkDiaMesAnio(Parser.mkDate(forma.getFechaEntradaInicial(),"dd/MM/yyyy")));
			forma.setFechaEntradaFinal(Parser.mkDiaMesAnio(Parser.mkDate(forma.getFechaEntradaFinal(),"dd/MM/yyyy"))) ;
	
			forma.setFechaFirmaInicial(Parser.mkDiaMesAnio(Parser.mkDate(forma.getFechaFirmaInicial(),"dd/MM/yyyy")));
			forma.setFechaFirmaFinal(Parser.mkDiaMesAnio(Parser.mkDate(forma.getFechaFirmaFinal(),"dd/MM/yyyy"))) ;

			forma.setFechaActivacionInicial(Parser.mkDiaMesAnio(Parser.mkDate(forma.getFechaActivacionInicial(),"dd/MM/yyyy")));
			forma.setFechaActivacionFinal(Parser.mkDiaMesAnio(Parser.mkDate(forma.getFechaActivacionFinal(),"dd/MM/yyyy"))) ;
			
			RptSolicitudesComercialSqlFilter filter = new RptSolicitudesComercialSqlFilter(forma.getFechaEntradaInicial(),forma.getFechaEntradaFinal(),
																			forma.getFechaFirmaInicial(),forma.getFechaFirmaFinal(),
																				forma.getFechaActivacionInicial(),forma.getFechaActivacionFinal());
			List <SqlRptSolicitudesComercial> lista= (List <SqlRptSolicitudesComercial>) getFilterService().findBySqlFilter(filter);
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			generadorExcel.generarArchivo(Archivos.SOLICITUDES_COMERCIALES, response, lista);

			forma.setForward(null);
	}
	

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException {
	}


	
}
