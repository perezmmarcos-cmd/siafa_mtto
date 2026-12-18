package finanmadrid.xls.cobranza;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.cobranza.StatCobranzaForm;
import finanmadrid.persistencia.filters.cobranza.ReporteEmpresasCartera2SqlFilter;
import finanmadrid.persistencia.filters.cobranza.ReporteEmpresasCartera3SqlFilter;
import finanmadrid.persistencia.filters.cobranza.ReporteEmpresasCarteraSqlFilter;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;
import finanmadrid.persistencia.pojo.SqlRptEmpreCarte;
import finanmadrid.persistencia.pojo.SqlRptEmpreCarte2;
import finanmadrid.persistencia.pojo.SqlRptEmpreCarte3;

@SuppressWarnings("unchecked")
public class StatCobranzaComXLS extends SiafaAction
{
	
	public ActionForward init(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response)throws FinanMadridException {
		StatCobranzaForm statCobranzaForm=(StatCobranzaForm)form;
		try {
			getComboPropietario(statCobranzaForm);
			statCobranzaForm.setForward("EXITO");
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al Cargar informacion de combo para empresas.");
			
		}
		return mapping.findForward(statCobranzaForm.getForward());
	}
	
	public ActionForward reportePropietario(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response)throws IOException {
		ActionErrors errors = new ActionErrors();
		StatCobranzaForm statCobranzaForm=(StatCobranzaForm)form;

		try {
			ReporteEmpresasCarteraSqlFilter filter = new ReporteEmpresasCarteraSqlFilter(getIdCobranza(),statCobranzaForm.getCboPropietario());
			List <SqlRptEmpreCarte> lista1 = (List <SqlRptEmpreCarte>) getFilterService().findBySqlFilter(filter);
			ReporteEmpresasCartera2SqlFilter filter2 = new ReporteEmpresasCartera2SqlFilter(getIdCobranza(),statCobranzaForm.getCboPropietario());
			List <SqlRptEmpreCarte2> lista2 = (List <SqlRptEmpreCarte2>) getFilterService().findBySqlFilter(filter2);
			ReporteEmpresasCartera3SqlFilter filter3 = new ReporteEmpresasCartera3SqlFilter(getIdCobranza(),statCobranzaForm.getCboPropietario());
			List <SqlRptEmpreCarte3> lista3 = (List <SqlRptEmpreCarte3>) getFilterService().findBySqlFilter(filter3);
			EmpresasCobranzaXLS xls=new EmpresasCobranzaXLS(lista1,lista2,lista3);
			try {
				xls.generarExcel(request, response, "", "","Empresas Reporte");
			} catch (Exception e) {
				e.printStackTrace();
			}		
		} catch (Exception e) {
			e.printStackTrace();
			errors=SiafaHandlerException.handler(e);
			saveErrors(request, errors);
		}
		return mapping.findForward("exito");
	}
	
	private void getComboPropietario(StatCobranzaForm statCobranzaForm)throws FinanMadridException{
		try {
			statCobranzaForm.setLstPropietario(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion"));
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al Obtener el combo de propietario");
		}
	}
	
	
	private String getIdCobranza()throws FinanMadridException{
		Long maxID = 0L,maxID2 = 0L;
		try{
		maxID = getSiafaManejador().getMaxID(FmatfTHistoricoCartera.class, "idCobranza");
		maxID2=maxID-1;
		}catch(Exception e){
			throw new FinanMadridException(e, "error.general", "Error al Generar ID para el periodo de cobranza");
		}
		return maxID2.toString();
	}
	
}