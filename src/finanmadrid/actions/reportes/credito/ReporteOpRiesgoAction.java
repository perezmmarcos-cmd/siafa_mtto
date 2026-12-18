package finanmadrid.actions.reportes.credito;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.ReporteOpRiesgoActionForm;
import finanmadrid.persistencia.filters.autorizaciones.ReporteRiesgosOperacionBuroSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.ReporteRiesgosOperacionExcepSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.ReporteRiesgosOperacionMopetSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.ReporteRiesgosOperacionOperaSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.ReporteRiesgosOperacionSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.ReporteRiesgosOperacionaAvalSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.ReporteRiesgosOperacionaScoringSqlFilter;
import finanmadrid.persistencia.pojo.FmatfTCatMops;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlReporteBuroOperacionesMopet;
import finanmadrid.persistencia.pojo.SqlReporteRiesgosOperacion;
import finanmadrid.persistencia.pojo.ValorDatoBuro;
import finanmadrid.persistencia.pojo.reportes.SqlRptBuro;
import finanmadrid.persistencia.pojo.reportes.SqlRptBuroMopet;
import finanmadrid.persistencia.pojo.reportes.SqlRptScoring;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.xls.ReporteMopetAXLS;
import finanmadrid.xls.ReporteMopetBXLS;

@SuppressWarnings("unchecked")
public class ReporteOpRiesgoAction extends MenuSiafaAction {

	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteOpRiesgoActionForm forma = (ReporteOpRiesgoActionForm) form;
		
		if("titular".equals(forma.getSubOp())){
			List<SqlReporteRiesgosOperacion> reporteRiesgosOperacionList = null;
			log.info("-Usuario: "+forma.getUser().getUsuario()+"- titular ReporteOpRiesgoAction...");
					ReporteRiesgosOperacionSqlFilter filterRiesgo= new ReporteRiesgosOperacionSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
					reporteRiesgosOperacionList = (List<SqlReporteRiesgosOperacion>) filterService.findBySqlFilter(filterRiesgo);
					generadorExcel.generarArchivo(Archivos.OPERACIONES_RIESGO, response, reporteRiesgosOperacionList);
			
			if ( reporteRiesgosOperacionList == null || reporteRiesgosOperacionList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		}else if("aval".equals(forma.getSubOp())){
			List<SqlReporteRiesgosOperacion> reporteRiesgosOperacionList = null;
			log.info("-Usuario: "+forma.getUser().getUsuario()+"- aval ReporteOpRiesgoAction...");
					ReporteRiesgosOperacionaAvalSqlFilter filterRiesgo= new ReporteRiesgosOperacionaAvalSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
					reporteRiesgosOperacionList = (List<SqlReporteRiesgosOperacion>) filterService.findBySqlFilter(filterRiesgo);
					generadorExcel.generarArchivo(Archivos.OPERACIONES_RIESGO_AVAL, response, reporteRiesgosOperacionList);
			
			if ( reporteRiesgosOperacionList == null || reporteRiesgosOperacionList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		}else if("operacion".equals(forma.getSubOp())){
			List<SqlReporteRiesgosOperacion> reporteRiesgosOperacionList = null;
			log.info("-Usuario: "+forma.getUser().getUsuario()+"- operacion ReporteOpRiesgoAction...");
			ReporteRiesgosOperacionOperaSqlFilter filterRiesgo= new ReporteRiesgosOperacionOperaSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
					reporteRiesgosOperacionList = (List<SqlReporteRiesgosOperacion>) filterService.findBySqlFilter(filterRiesgo);
					generadorExcel.generarArchivo(Archivos.OPERACIONES_RIESGO_OPERA, response, reporteRiesgosOperacionList);
			
			if ( reporteRiesgosOperacionList == null || reporteRiesgosOperacionList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		}else if("excepcion".equals(forma.getSubOp())){
			List<SqlReporteRiesgosOperacion> reporteRiesgosOperacionList = null;
			log.info("-Usuario: "+forma.getUser().getUsuario()+"- excepcion ReporteOpRiesgoAction...");
			ReporteRiesgosOperacionExcepSqlFilter filterRiesgo= new ReporteRiesgosOperacionExcepSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
					reporteRiesgosOperacionList = (List<SqlReporteRiesgosOperacion>) filterService.findBySqlFilter(filterRiesgo);
					generadorExcel.generarArchivo(Archivos.OPERACIONES_RIESGO_EXCEP, response, reporteRiesgosOperacionList);
			
			if ( reporteRiesgosOperacionList == null || reporteRiesgosOperacionList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		}else if("buro".equals(forma.getSubOp())){
			
			List<SqlRptBuro> reporteRiesgosOperacionList = null;
			log.info("-Usuario: "+forma.getUser().getUsuario()+"- excepcion ReporteOpRiesgoAction...");
			ReporteRiesgosOperacionBuroSqlFilter filterRiesgo= new ReporteRiesgosOperacionBuroSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
					reporteRiesgosOperacionList = (List<SqlRptBuro>) filterService.findBySqlFilter(filterRiesgo);
					generadorExcel.generarArchivo(Archivos.OPERACIONES_RIESGO_BURO, response, reporteRiesgosOperacionList);
					
			if ( reporteRiesgosOperacionList == null || reporteRiesgosOperacionList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		
		}else if("scoring".equals(forma.getSubOp())){
			List<SqlRptScoring> reporteRiesgosOperacionList = null;
			log.info("-Usuario: "+forma.getUser().getUsuario()+"- excepcion ReporteOpRiesgoAction...");
			ReporteRiesgosOperacionaScoringSqlFilter filterRiesgo= new ReporteRiesgosOperacionaScoringSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
					reporteRiesgosOperacionList = (List<SqlRptScoring>) filterService.findBySqlFilter(filterRiesgo);
					generadorExcel.generarArchivo(Archivos.OPERACIONES_RIESGO_SCORING, response, reporteRiesgosOperacionList);
			
			if ( reporteRiesgosOperacionList == null || reporteRiesgosOperacionList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		}else if("mopA".equals(forma.getSubOp())){
			//PEOR CALIFICACION ACTUAL
			Long variablePeso1 = 0L; 
			String mop = "";
			//Long idProsOper = 0L;
			
			List<SqlReporteBuroOperacionesMopet> lista=new ArrayList<SqlReporteBuroOperacionesMopet>();
			List<ProspectoOperaciones> prospectoOperacionesLista = (List<ProspectoOperaciones>) siafaManejador.findByProperties(ProspectoOperaciones.class, "catStatusOperacion.cveStatus in (7,8,9,18,19,21,25,58) and  fechaEntrada between ? and ? ",Parser.mkDate(forma.getFechaInicioreporteRiesgo()),Parser.mkDate(forma.getFechaFinreporteRiesgo()));
			for (ProspectoOperaciones element : prospectoOperacionesLista) {
				//idProsOper = element.getIdProsOper();
				List<ValorDatoBuro> valorDatoBuroLista = (List<ValorDatoBuro>) siafaManejador.findByProperties(ValorDatoBuro.class, "prospectoOperaciones.idProsOper = ? and cveDatoBuro = 'T' and valor is not null ",element.getIdProsOper());
					
				int contadorValores =0;
				mop = "";
				variablePeso1 = 0L;
				
				for (ValorDatoBuro elemento : valorDatoBuroLista) {
				contadorValores++;
						List<FmatfTCatMops> fmatfTCatMopsLista = (List<FmatfTCatMops>) siafaManejador.findByProperties(FmatfTCatMops.class, "idMop <> ? order by peso desc ",SiafaConstantes.CERO_LONG);
						    
						for (FmatfTCatMops catalogo : fmatfTCatMopsLista) {
								if(catalogo.getClave().equals(elemento.getValor())){
									if(variablePeso1 < catalogo.getPeso()){
											variablePeso1 = catalogo.getPeso();
											FmatfTCatMops fmatfTCatMops = (FmatfTCatMops) siafaManejador.findUniqueByProperties(FmatfTCatMops.class, "peso = ? ", variablePeso1);
											mop = fmatfTCatMops.getClave();
									}
									if(valorDatoBuroLista.size() == contadorValores ){
										SqlReporteBuroOperacionesMopet sqlReporteBuroOperacionesMopet = new SqlReporteBuroOperacionesMopet(); 
										sqlReporteBuroOperacionesMopet.setMop(mop);
										sqlReporteBuroOperacionesMopet.setIdProsOper(element.getIdProsOper());
										lista.add(sqlReporteBuroOperacionesMopet);	
									}
									
								}
						}
						
						
					}
			}

			
			ReporteMopetAXLS xls = new ReporteMopetAXLS(lista);
			try {
				xls.generarExcel(request,response , "", "","Buro Reporte");
			} catch (Exception e) {
				//e.printStackTrace();
			}	
			
			
			
			
			
		}else if("mopB".equals(forma.getSubOp())){
			//ATRASOS EN ABIERTAS ULT 12 MESES
			List<SqlReporteBuroOperacionesMopet> listaFinal = new ArrayList<SqlReporteBuroOperacionesMopet>();
			List<SqlRptBuroMopet> reporteRiesgosOperacionMopetList = null;
			String mopet = "";
			Long contadorLLave = 1L;
			Long variablePeso2 = 0L; 
			String mop2 = "";
		    Long contadorLineasMop = 0L;
			Long contadorMopsEnFecha = 0L;
			
			Long contadorTotalMopet = 0L;
			Long contadorTotalMopetReal = 0L;
			
			Long contadorTotalMopetInterno = 0L;
			Long idProsOperPuente = 0L;
			Long idProsOperPuente2 = 0L; 
			List<SqlReporteBuroOperacionesMopet> lista2=new ArrayList<SqlReporteBuroOperacionesMopet>();

			//consulta por fecha de entrada en prospecto_operaciones
			ReporteRiesgosOperacionMopetSqlFilter filterRiesgo= new ReporteRiesgosOperacionMopetSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
			reporteRiesgosOperacionMopetList = (List<SqlRptBuroMopet>) filterService.findBySqlFilter(filterRiesgo);
			for (SqlRptBuroMopet element : reporteRiesgosOperacionMopetList) {
				contadorTotalMopet++;
				contadorTotalMopetInterno =0L;
				
				idProsOperPuente = element.getProspectoOperaciones().getIdProsOper();
				
					for (int i = 0; i < element.getMopet().length(); i++) {
						contadorTotalMopetInterno++;
						contadorLineasMop++;
						if(i==0){
							if(Parser.shYear(element.getFecha()).equals(Parser.shYear(new Date()))){
								
								
								mopet += element.getMopet().substring(0, 1);
								contadorMopsEnFecha++;   
								SqlReporteBuroOperacionesMopet sqlReporteBuroOperacionesMopet = new SqlReporteBuroOperacionesMopet(); 
								sqlReporteBuroOperacionesMopet.setMop(contadorLLave+mopet);
								sqlReporteBuroOperacionesMopet.setIdProsOper(element.getProspectoOperaciones().getIdProsOper());

								if(!idProsOperPuente2.equals(idProsOperPuente)){
									contadorTotalMopetReal = 0L;
								}
								idProsOperPuente2 = sqlReporteBuroOperacionesMopet.getIdProsOper();
								
								
								sqlReporteBuroOperacionesMopet.setFechaDiaMes(Parser.mkAnioMes(element.getFecha()));
								sqlReporteBuroOperacionesMopet.setContador(element.getContador());
								contadorTotalMopetReal++;
								sqlReporteBuroOperacionesMopet.setContadorMopValido(contadorTotalMopetReal);
								listaFinal.add(sqlReporteBuroOperacionesMopet);
								contadorLLave++;
								mopet = "";
								//System.out.println("mop: "+sqlReporteBuroOperacionesMopet.getContadorMopValido()+" solicitud: "+sqlReporteBuroOperacionesMopet.getIdProsOper());
								
								
								
							}
						}else{
							if(Parser.shYear(Parser.obtenerFechaRestandoOsumandoMeses(element.getFecha(),-i)).equals(Parser.shYear(new Date()))){
								mopet += element.getMopet().substring(i, i+1);
								contadorMopsEnFecha++; 
								SqlReporteBuroOperacionesMopet sqlReporteBuroOperacionesMopet = new SqlReporteBuroOperacionesMopet(); 
								sqlReporteBuroOperacionesMopet.setMop(contadorLLave+mopet);
								sqlReporteBuroOperacionesMopet.setIdProsOper(element.getProspectoOperaciones().getIdProsOper());
								
								if(!idProsOperPuente2.equals(idProsOperPuente)){
									contadorTotalMopetReal = 0L;
								}
								idProsOperPuente2 = sqlReporteBuroOperacionesMopet.getIdProsOper();


								sqlReporteBuroOperacionesMopet.setFechaDiaMes(Parser.mkAnioMes(Parser.obtenerFechaRestandoOsumandoMeses(element.getFecha(),-i)));
								sqlReporteBuroOperacionesMopet.setContador(element.getContador());
								contadorTotalMopetReal++;
								sqlReporteBuroOperacionesMopet.setContadorMopValido(contadorTotalMopetReal);
								listaFinal.add(sqlReporteBuroOperacionesMopet);
								contadorLLave++;
								mopet = "";
								//System.out.println("mop: "+sqlReporteBuroOperacionesMopet.getContadorMopValido()+" solicitud: "+sqlReporteBuroOperacionesMopet.getIdProsOper());
								
							}
						}
						
						
					}
			}
			
			
			//seteo para remover indices
			for (SqlReporteBuroOperacionesMopet elemento : listaFinal) {
				  //System.out.println("Clave: " + elemento.getMop().substring(elemento.getMop().length()-1));
				  elemento.setMop(elemento.getMop().substring(elemento.getMop().length()-1));
			}
			
			Long conta1=0L;
			Long idProsOper3 = 0L;
			Long idProsOper4 = 0L;
			Long tamanioLista =  new Long(listaFinal.size());
			
			String mopFinal = "";
			Long idProsOperFinal = 0L;
			
			
			//determinar peor mopet mediante catalogo
			for (SqlReporteBuroOperacionesMopet elemento : listaFinal) {
					conta1++;
					idProsOper3 = elemento.getIdProsOper();
					List<FmatfTCatMops> fmatfTCatMopsLista = (List<FmatfTCatMops>) 
						siafaManejador.findByProperties(FmatfTCatMops.class, "idMop <> ? order by peso desc ",SiafaConstantes.CERO_LONG);

						
						if(elemento.getContadorMopValido().equals(39L)){
							System.out.println("prueba");
							System.out.println("prueba");
						}
						if(elemento.getContadorMopValido().equals(19L)){
							System.out.println("prueba");
						}
						
						if(conta1>1){
							if(!idProsOper4.equals(idProsOper3)){
								SqlReporteBuroOperacionesMopet sqlReporteBuroOperacionesMopet = new SqlReporteBuroOperacionesMopet(); 
								sqlReporteBuroOperacionesMopet.setMop(mopFinal);
								sqlReporteBuroOperacionesMopet.setIdProsOper(idProsOperFinal);
								lista2.add(sqlReporteBuroOperacionesMopet);
								variablePeso2 =0L;
								mop2 = "";
							}
						}
						idProsOper4 = elemento.getIdProsOper();
						
						for (FmatfTCatMops catalogo : fmatfTCatMopsLista) {
							if(catalogo.getClave().equals(elemento.getMop())){
								if(tamanioLista.equals(new Long(conta1))){
									idProsOper4 = null;
								}
								
								if(variablePeso2 <= catalogo.getPeso()){
									variablePeso2 = catalogo.getPeso();
									FmatfTCatMops fmatfTCatMops2 = (FmatfTCatMops) siafaManejador.findUniqueByProperties(FmatfTCatMops.class, "peso = ? ", variablePeso2);
									mop2 = fmatfTCatMops2.getClave();
									
									if(conta1>1){
										if(!tamanioLista.equals(conta1)){
											mopFinal = mop2;
											idProsOperFinal = elemento.getIdProsOper();
										}
									}

									
								}

							}
					    }	
			}
			
			if(idProsOper4 == null){
				SqlReporteBuroOperacionesMopet sqlReporteBuroOperacionesMopet = new SqlReporteBuroOperacionesMopet(); 
				sqlReporteBuroOperacionesMopet.setMop(mopFinal);
				sqlReporteBuroOperacionesMopet.setIdProsOper(idProsOperFinal);
				lista2.add(sqlReporteBuroOperacionesMopet);
			}
			
			
			System.out.println("Rio:");
			
			ReporteMopetBXLS xls = new ReporteMopetBXLS(lista2);
			try {
				xls.generarExcel(request,response , "", "","Buro Reporte");
			} catch (Exception e) {
				//e.printStackTrace();
			}	
			
			
		}
		
	}


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	

}
