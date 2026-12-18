package finanmadrid.actions.regulatorios.repuve;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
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
import finanmadrid.forms.regulatorios.repuve.RepuveForm;
import finanmadrid.persistencia.filters.reportes.ReporteRepuveSqlFilter;
import finanmadrid.persistencia.pojo.FmatfTRegistroRepuve;
import finanmadrid.persistencia.pojo.FmatfTRegistroRepuveId;
import finanmadrid.persistencia.pojo.reportes.ReporteRepuve;
/**
 * Genera excel para carga de vehiculos en REPUVE
 * @version 1.0 22/02/2016
 * @author MPEREZ
 *
 */
public class RepuveAction extends MenuSiafaAction {
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
//		RepuveForm forma = (RepuveForm) form;

	}
	
	@SuppressWarnings("unchecked")
	public void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		RepuveForm forma = (RepuveForm) form;
		String fechaInicio =forma.getFechaInicio(); 
		String fechaFin =forma.getFechaFin();
		
		ReporteRepuveSqlFilter filter2 = new ReporteRepuveSqlFilter (fechaInicio,fechaFin,true);
		List <ReporteRepuve> listaVehiculos = (List <ReporteRepuve>) getFilterService().findBySqlFilter(filter2);
		
		
		System.out.println("Entra a ciclo para insertar.Registros a insertar "+ listaVehiculos.size() );
		System.out.println("Inicia proceso: "+ new Date() );
//		
		FmatfTRegistroRepuve inserta = null; 
		FmatfTRegistroRepuveId id = null;
		for (ReporteRepuve reporteRepuve : listaVehiculos) {
			id = new FmatfTRegistroRepuveId(reporteRepuve.getNiv(), reporteRepuve.getNci(), reporteRepuve.getIdProsOper());
			inserta = new FmatfTRegistroRepuve();
			inserta.setId(id);
			inserta.setContrato(reporteRepuve.getCredito());
			inserta.setFechaMovimiento(new Date());
			inserta.setTipoMovimiento(1);
			inserta.setFolioInscripcion(null);
//			FechaUtil.
			SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");
			try {
				sdf.parse(reporteRepuve.getFechaOperacion());
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			inserta.setFechaOperacion(null);
			siafaManejador.guardar(inserta);
			
		}
		System.out.println("Termina proceso: "+ new Date() );
		forma.setForward(null);
	}
	@SuppressWarnings("unchecked")
	@Override
	public void cargarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RepuveForm forma = (RepuveForm) form;
		String fechaInicio =forma.getFechaInicio(); 
		String fechaFin =forma.getFechaFin();
				
		
		System.out.println("Inicia generacion reporte: "+ new Date() );
		
		ReporteRepuveSqlFilter filter2 = new ReporteRepuveSqlFilter (fechaInicio,fechaFin,false);
		List <ReporteRepuve> listaVehiculos = (List <ReporteRepuve>) getFilterService().findBySqlFilter(filter2);
//		reporteLocalizadores.generarArchivo(response, listaContratosConLoc);
		generadorExcel.generarArchivo(Archivos.REPUVE, response, listaVehiculos);

		
		System.out.println("Termina generacion reporte: "+ new Date() );
		guardarRegs ( fechaInicio, fechaFin );
		
		guardarRegs(fechaInicio,fechaFin);
		forma.setForward(null);
	}
	
	@SuppressWarnings("unchecked")
	private void guardarRegs (String fechaInicio,String fechaFin ) throws FinanMadridException{
		
		ReporteRepuveSqlFilter filter2 = new ReporteRepuveSqlFilter (fechaInicio,fechaFin,true);
		List <ReporteRepuve> listaVehiculos = (List <ReporteRepuve>) getFilterService().findBySqlFilter(filter2);
		
		
		System.out.println("Entra a ciclo para insertar.Registros a insertar "+ listaVehiculos.size() );
		System.out.println("Inicia proceso: "+ new Date() );
//		
		FmatfTRegistroRepuve inserta = null; 
		FmatfTRegistroRepuveId id = null;
		for (ReporteRepuve reporteRepuve : listaVehiculos) {
			id = new FmatfTRegistroRepuveId(reporteRepuve.getNiv(), reporteRepuve.getNci(), reporteRepuve.getIdProsOper());
			inserta = new FmatfTRegistroRepuve();
			inserta.setId(id);
			inserta.setContrato(reporteRepuve.getCredito());
			inserta.setFechaMovimiento(new Date());
			inserta.setTipoMovimiento(1);
			inserta.setFolioInscripcion(null);

//			SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");
			inserta.setFechaOperacion(Parser.mkDate(reporteRepuve.getFechaOperacion()));
//			try {
//				inserta.setFechaOperacion(Parser.mkDate(reporteRepuve.getFechaOperacion()));
//			} catch (ParseException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
			siafaManejador.guardar(inserta);
			
		}
		System.out.println("Termina proceso: "+ new Date() );
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
//		ReporteLocalizadoresForm forma = (ReporteLocalizadoresForm) form;
//		
//		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
//		forma.setCmbPropietario(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.desc("idPropietario")));
	}
}

