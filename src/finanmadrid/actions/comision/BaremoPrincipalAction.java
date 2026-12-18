package finanmadrid.actions.comision;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.comisionistas.BaremoComisionistasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.comision.BaremoForm;
import finanmadrid.persistencia.filters.reportes.comerciales.ComercialesMensualesCoordinacionSqlFilter;
import finanmadrid.persistencia.filters.reportes.comerciales.OperacionesComercialesActivasSqlFilter;
import finanmadrid.persistencia.filters.reportes.comerciales.OperacionesComercialesMensualesSqlFilter;
import finanmadrid.persistencia.pojo.FmatftBaremoCoordinadores;
import finanmadrid.persistencia.pojo.FmatftBaremoDirectores;
import finanmadrid.persistencia.pojo.FmatftBaremoGarantiaEst;
import finanmadrid.persistencia.pojo.FmatftBaremoImporteFinan;
import finanmadrid.persistencia.pojo.FmatftBaremoLocalizadores;
import finanmadrid.persistencia.pojo.FmatftBaremoOperaciones;
import finanmadrid.persistencia.pojo.FmatftBaremoPorcentaje;
import finanmadrid.persistencia.pojo.OperacionesComercialesMensuales;
import finanmadrid.persistencia.pojo.SqlOperaComerMensualesCoordinacion;
import finanmadrid.persistencia.pojo.SqlOperacionesComercialesActivas;

public class BaremoPrincipalAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(BaremoPrincipalAction.class);
	BaremoComisionistasService baremoComisionistasManejador;

	/**
	 * 
	 * @param form
	 * @param request
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,
			HttpServletRequest request) throws FinanMadridException,
			ValidationException {
		BaremoForm forma = (BaremoForm) form;
		
		Long periodoBaremoImporteFinan = 0L;
		Long periodoBaremoOperaciones = 0L;
		Long periodoBaremoLocalizadores = 0L;
		Long periodoBaremoGarantiaEst = 0L;
		
		
		Long periodoBaremoPorcentaje = 0L;
		Long periodoBaremoDirect = 0L;
		Long periodoBaremoCoordina = 0L;
		
		
		List<FmatftBaremoImporteFinan> baremoImporteFinanLista = (List<FmatftBaremoImporteFinan>) siafaManejador.findByProperties(FmatftBaremoImporteFinan.class, "idImporteFinan <> ? and activo = 'S' order by idImporteFinan desc ",0L);
		for (FmatftBaremoImporteFinan fmatftBaremoImporteFinan : baremoImporteFinanLista) {
			periodoBaremoImporteFinan = fmatftBaremoImporteFinan.getPeriodo();
			break;
		}
		
		List<FmatftBaremoOperaciones> baremoFmatftBaremoOperaciones = (List<FmatftBaremoOperaciones>) siafaManejador.findByProperties(FmatftBaremoOperaciones.class, "idOperaciones <> ? and activo = 'S'  order by idOperaciones desc ",0L);
		for (FmatftBaremoOperaciones fmatftBaremoOperaciones : baremoFmatftBaremoOperaciones) {
			periodoBaremoOperaciones = fmatftBaremoOperaciones.getPeriodo();
			break;
		}
		
		List<FmatftBaremoLocalizadores> baremoFmatftBaremoLocalizadores = (List<FmatftBaremoLocalizadores>) siafaManejador.findByProperties(FmatftBaremoLocalizadores.class, "idLocalizadores <> ? and activo = 'S' order by idLocalizadores desc ",0L);
		for (FmatftBaremoLocalizadores fmatftBaremoLocalizadores : baremoFmatftBaremoLocalizadores) {
			periodoBaremoLocalizadores = fmatftBaremoLocalizadores.getPeriodo();
			break;
		}
		
		List<FmatftBaremoGarantiaEst> baremoFmatftBaremoGarantiaEst = (List<FmatftBaremoGarantiaEst>) siafaManejador.findByProperties(FmatftBaremoGarantiaEst.class, "idGarantiaEst <> ?  and activo = 'S' order by idGarantiaEst desc ",0L);
		for (FmatftBaremoGarantiaEst fmatftBaremoGarantiaEst : baremoFmatftBaremoGarantiaEst) {
			periodoBaremoGarantiaEst = fmatftBaremoGarantiaEst.getPeriodo();
			break;
		}
		
		forma.setPeriodoActivoImporteFinanciado("Periodo: "+periodoBaremoImporteFinan+"");
		forma.setPeriodoActivoOperaciones("Periodo: "+periodoBaremoOperaciones+"");
		forma.setPeriodoActivoLocalizadores("Periodo: "+periodoBaremoLocalizadores+"");
		forma.setPeriodoActivoGarantiaEstetica("Periodo: "+periodoBaremoGarantiaEst+"");
		forma.setPeriodoActivoBeneficia("SIN_PERIODO");
		
		List<FmatftBaremoCoordinadores> fmatftBaremoCoordinadoresEst = (List<FmatftBaremoCoordinadores>) siafaManejador.findByProperties(FmatftBaremoCoordinadores.class, "idBaremoCoordinadores <> ?  and activo = 'S' order by idBaremoCoordinadores desc ",0L);
		for (FmatftBaremoCoordinadores fmatftBaremoCoordinadores : fmatftBaremoCoordinadoresEst) {
			periodoBaremoCoordina = fmatftBaremoCoordinadores.getPeriodo();
			break;
		}

		List<FmatftBaremoDirectores> fmatftBaremoDirectoresEst = (List<FmatftBaremoDirectores>) siafaManejador.findByProperties(FmatftBaremoDirectores.class, "idBaremoDirectores <> ?  and activo = 'S' order by idBaremoDirectores desc ",0L);
		for (FmatftBaremoDirectores fmatftBaremoDirectores : fmatftBaremoDirectoresEst) {
			periodoBaremoDirect = fmatftBaremoDirectores.getPeriodo();
			break;
		}

		List<FmatftBaremoPorcentaje> fmatftBaremoPorcentajeEst = (List<FmatftBaremoPorcentaje>) siafaManejador.findByProperties(FmatftBaremoPorcentaje.class, "idOficinasPorcentaje <> ?  and activo = 'S' order by idOficinasPorcentaje desc ",0L);
		for (FmatftBaremoPorcentaje fmatftBaremoPorcentaje : fmatftBaremoPorcentajeEst) {
			periodoBaremoPorcentaje = fmatftBaremoPorcentaje.getPeriodo();
			break;
		}

		
		forma.setPorcentajePeriodo("Periodo: "+periodoBaremoPorcentaje);
		forma.setCoordinaPeriodo("Periodo: "+periodoBaremoCoordina);
		forma.setDirectPeriodo("Periodo: "+periodoBaremoDirect);
		
		
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @throws FinanMadridException
	 * @throws ValidationException
	 * @throws ArchivoException
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void generarArchivo(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, ValidationException, ArchivoException {
		super.generarArchivo(mapping, form, request, response);
		
		BaremoForm forma = (BaremoForm) form;
		
		
		if("calculo".equals(forma.getSubOp())){
			log.info(forma.getUser().getUsuario()+": Generar archivo calculo...");
			
			OperacionesComercialesMensualesSqlFilter sqlFilter = new OperacionesComercialesMensualesSqlFilter
			(forma.getFechaInicial(), forma.getFechaFinal());
			
			List<OperacionesComercialesMensuales> listaOperacionesComercialesMensuales = 
				(List<OperacionesComercialesMensuales>) filterService.findBySqlFilter(sqlFilter);
			
			for (OperacionesComercialesMensuales element : listaOperacionesComercialesMensuales) {
				element.setCalculoComplementoSueldo(baremoComisionistasManejador.consultarCalculoComplementoSueldo(element.getMontoFinanciado()));			
				element.setCalculoEsteticaAsesor(baremoComisionistasManejador.consultarCalculoEsteticaAsesor(element.getConteoGarantiaEstetica()));
				element.setCalculoEsteticaCoordinador(baremoComisionistasManejador.consultarCalculoEsteticaCoordinador(element.getConteoGarantiaEstetica()));
				element.setCalculoLocalizadores(baremoComisionistasManejador.consultarCalculoLocalizadores(element.getConteoLocalizador()));
				element.setCalculoBonoXOperaciones(baremoComisionistasManejador.consultarCalculoBonoXOperaciones(element.getConteoOperaciones()));
				element.setGasolina(baremoComisionistasManejador.consultarGasolina(element.getMontoFinanciado()));
				element.setComisionMontoFinanciado(baremoComisionistasManejador.consultarComisionMontoFinanciado(element.getMontoFinanciado()));
				element.setTotalIncentivo(baremoComisionistasManejador.consultarCalculoTotalIncentivo(element.getMontoFinanciado(), element.getConteoLocalizador(), element.getConteoGarantiaEstetica(), element.getConteoOperaciones()));
				
			}
			generadorExcel.generarArchivo(Archivos.OPERACIONES_COMERCIALES_MENSUALES, response, listaOperacionesComercialesMensuales);
		
		}
	
		if("activos".equals(forma.getSubOp())){
			log.info(forma.getUser().getUsuario()+": Generar archivo activos...");
			
			OperacionesComercialesActivasSqlFilter sqlFilter = new OperacionesComercialesActivasSqlFilter();
			
			List<SqlOperacionesComercialesActivas> listaOperacionesComercialesActivas = 
				(List<SqlOperacionesComercialesActivas>) filterService.findBySqlFilter(sqlFilter);
			
			generadorExcel.generarArchivo(Archivos.OPERACIONES_COMERCIALES_ACTIVO, response, listaOperacionesComercialesActivas);
		}	
		
		
		if("calculoCoordinador".equals(forma.getSubOp())){
			log.info(forma.getUser().getUsuario()+": Generar archivo coordinadores...");
			ComercialesMensualesCoordinacionSqlFilter sqlFilter = new ComercialesMensualesCoordinacionSqlFilter
			(forma.getFechaInicial(), forma.getFechaFinal(),"COORDINADOR");
			
			List<SqlOperaComerMensualesCoordinacion> listaOperacionesComercialesMensuales = 
				(List<SqlOperaComerMensualesCoordinacion>) filterService.findBySqlFilter(sqlFilter);
			
			for (SqlOperaComerMensualesCoordinacion element : listaOperacionesComercialesMensuales) {
				element.setPresupuesto(baremoComisionistasManejador.consultarPresupuesto(element.getOficina(), forma.getPresupuestoVariable()));
				element.setPenetracion(baremoComisionistasManejador.consultarPenetracion(element.getOficina(),element.getPresupuesto(), element.getMontoFinanciadoReal()));
				element.setEsteticaPorcentaje(baremoComisionistasManejador.consultarCalculoEsteticaCoordinador(element.getConteoGarantiaEstetica()));
				element.setGasolina(baremoComisionistasManejador.consultarCalculoGasolina(element.getPenetracion()));
			}
			generadorExcel.generarArchivo(Archivos.OPERACIONES_COMERCIALES_MENSUALES_CO, response, listaOperacionesComercialesMensuales);
		}
		
		
		if("calculoDirector".equals(forma.getSubOp())){
			log.info(forma.getUser().getUsuario()+": Generar archivo Director");
			ComercialesMensualesCoordinacionSqlFilter sqlFilter = new ComercialesMensualesCoordinacionSqlFilter
			(forma.getFechaInicial(), forma.getFechaFinal(),"DIRECTOR");
			
			List<SqlOperaComerMensualesCoordinacion> listaOperacionesComercialesMensuales = 
				(List<SqlOperaComerMensualesCoordinacion>) filterService.findBySqlFilter(sqlFilter);
	
			for (SqlOperaComerMensualesCoordinacion element : listaOperacionesComercialesMensuales) {
				element.setPresupuesto(forma.getPresupuestoVariable());
				element.setPenetracion(baremoComisionistasManejador.consultarPenetracion(element.getOficina(),element.getPresupuesto(), element.getMontoFinanciadoReal()));
				element.setGasolina(baremoComisionistasManejador.consultarCalculoGasolinaDirector(element.getPenetracion()));
			
			}
			generadorExcel.generarArchivo(Archivos.OPERACIONES_COMERCIALES_MENSUALES_DI, response, listaOperacionesComercialesMensuales);
		}
		
		
		
		if("trimestralCoordinador".equals(forma.getSubOp())){
			log.info(forma.getUser().getUsuario()+": Generar archivo Trimestral Coordinadores...");
			ComercialesMensualesCoordinacionSqlFilter sqlFilter = new ComercialesMensualesCoordinacionSqlFilter
			(forma.getFechaInicial(), forma.getFechaFinal(),"COORDINADOR");
			
			List<SqlOperaComerMensualesCoordinacion> listaOperacionesComercialesMensuales = 
				(List<SqlOperaComerMensualesCoordinacion>) filterService.findBySqlFilter(sqlFilter);
			
			for (SqlOperaComerMensualesCoordinacion element : listaOperacionesComercialesMensuales) {
				element.setPresupuesto(baremoComisionistasManejador.consultarPresupuesto(element.getOficina(), forma.getPresupuestoVariable()));
				element.setPenetracion(baremoComisionistasManejador.consultarPenetracion(element.getOficina(),element.getPresupuesto(), element.getMontoFinanciadoReal()));
				//element.setEsteticaPorcentaje(baremoComisionistasManejador.consultarCalculoEsteticaCoordinador(element.getConteoGarantiaEstetica()));
				//se coloca el trimestre en la propiedad de gasolina
				element.setGasolina(baremoComisionistasManejador.consultarCalculoTrimestreCoordinador(element.getPenetracion()));
			}
			generadorExcel.generarArchivo(Archivos.OPERACIONES_COMERCIALES_TRIME_CO, response, listaOperacionesComercialesMensuales);
		}
		
		
		if("trimestralDirector".equals(forma.getSubOp())){
			log.info(forma.getUser().getUsuario()+": Generar archivo Trimestral Director");
			ComercialesMensualesCoordinacionSqlFilter sqlFilter = new ComercialesMensualesCoordinacionSqlFilter
			(forma.getFechaInicial(), forma.getFechaFinal(),"DIRECTOR");
			
			List<SqlOperaComerMensualesCoordinacion> listaOperacionesComercialesMensuales = 
				(List<SqlOperaComerMensualesCoordinacion>) filterService.findBySqlFilter(sqlFilter);
	
			for (SqlOperaComerMensualesCoordinacion element : listaOperacionesComercialesMensuales) {
				element.setPresupuesto(forma.getPresupuestoVariable());
				element.setPenetracion(baremoComisionistasManejador.consultarPenetracion(element.getOficina(),element.getPresupuesto(), element.getMontoFinanciadoReal()));
				//se coloca el trimestre en la propiedad de gasolina
				element.setGasolina(baremoComisionistasManejador.consultarCalculoTrimestreDirector(element.getPenetracion()));
			
			}
			generadorExcel.generarArchivo(Archivos.OPERACIONES_COMERCIALES_TRIME_DI, response, listaOperacionesComercialesMensuales);
		}
		
		forma.setForward(null);
		
	}
		
		
		
	
	public void setBaremoComisionistasManejador(
			BaremoComisionistasService baremoComisionistasManejador) {
		this.baremoComisionistasManejador = baremoComisionistasManejador;
	}	
	
	
}
