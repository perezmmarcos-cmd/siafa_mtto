package finanmadrid.actions.comision;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.carga.CargaArchivoErrores;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.comision.ComisionistaCargaFormatoErroresBean;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.comisiones.ConsultaComisionesService;
import finanmadrid.dominio.comisionistas.ComisionistasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.comision.CargaMasivaComisionistasForm;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.xls.catalogos.CatalogoComisionPagosXLS;
import finanmadrid.xls.catalogos.ComisionPagosXLS;

public class CargaMasivaComisionistasAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(CargaMasivaComisionistasAction.class);
	private ConsultaComisionesService consultaComisionesManejador;
	@SuppressWarnings("unused")
	private FilterService filterService;
	private ArchivosService archivosManejador;
	private ArchivosService archivosManejadorCatalogo;

	private ComisionistasService comisionistasManejador;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		CargaMasivaComisionistasForm forma =  (CargaMasivaComisionistasForm)baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de Carga Masiva de Comisionistas  ...");		
		
		request.setAttribute("cargaArchivoListTest", archivosManejador.consultarCargaArchivos(Archivos.CARGA_TEST_COMISIONISTAS, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
		request.setAttribute("cargaArchivoList", archivosManejador.consultarCargaArchivos(Archivos.CARGA_PAGO_COMISIONISTAS, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));

		request.setAttribute("cargaArchivoList2Test", archivosManejadorCatalogo.consultarCargaArchivos(Archivos.CARGA_CAT_COMISIONISTAS_TEST, null, null, null));
		request.setAttribute("cargaArchivoList2", archivosManejadorCatalogo.consultarCargaArchivos(Archivos.CARGA_CAT_COMISIONISTAS, null, null, null));
		
		if (forma.getOp() != null){
			
			if("CargaTestComisionistas".equals(forma.getOp())){
				log.info("Usuario:"+forma.getUser().getUsuario()+" - Test Carga Masiva Comisionistas ...");		
				if(forma.getArchivoPagoComisionistas()!=null){
					consultaComisionesManejador.relacionComisionesConfiguracionGeneral(forma.getArchivoPagoComisionistas().getFileName(), 
							forma.getArchivoPagoComisionistas().getInputStream(), forma.getUser().getIdUsuario(),false);
					forma.setMensajeExitoCarga("El archivo termino el testing de la Carga Comisionista");
					request.setAttribute("cargaArchivoListTest", archivosManejador.consultarCargaArchivos(Archivos.CARGA_TEST_COMISIONISTAS, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
				}else{
					request.setAttribute("cargaArchivoListTest", archivosManejador.consultarCargaArchivos(Archivos.CARGA_TEST_COMISIONISTAS, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
				}
			
			}
			else if("CargaPagoComisionistas".equals(forma.getOp())){
				log.info("Usuario:"+forma.getUser().getUsuario()+" - Guardar Carga Masiva Comisionistas ...");		
				if(forma.getArchivoPagoComisionistas()!=null){
					consultaComisionesManejador.relacionComisionesConfiguracionGeneral(forma.getArchivoPagoComisionistas().getFileName(), 
							forma.getArchivoPagoComisionistas().getInputStream(), forma.getUser().getIdUsuario(),true);
					forma.setMensajeExitoCarga("El archivo termino el Guardado de la Carga Comisionista");
					request.setAttribute("cargaArchivoList", archivosManejador.consultarCargaArchivos(Archivos.CARGA_PAGO_COMISIONISTAS, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
				}else{
					request.setAttribute("cargaArchivoList", archivosManejador.consultarCargaArchivos(Archivos.CARGA_PAGO_COMISIONISTAS, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
				}
			
			}
			
			
			else if("CargaTestCatalogo".equals(forma.getOp())){
				log.info("Usuario:"+forma.getUser().getUsuario()+" - Test Carga Catalogo Comisionistas ...");		
				if(forma.getArchivoCatalogoComisionistas()!=null){
					comisionistasManejador.guardarCatalogoComisionistaConfiguracionGeneral(forma.getArchivoCatalogoComisionistas().getFileName(), 
							forma.getArchivoCatalogoComisionistas().getInputStream(), forma.getUser().getIdUsuario(), false,request);
					forma.setMensajeExitoCargaCatalogo("El archivo termino el testing de la Carga Catalogo Comisionista");
					request.setAttribute("cargaArchivoList2Test", archivosManejadorCatalogo.consultarCargaArchivos(Archivos.CARGA_CAT_COMISIONISTAS_TEST, null, null, null));
				}else{
					request.setAttribute("cargaArchivoList2Test", archivosManejadorCatalogo.consultarCargaArchivos(Archivos.CARGA_CAT_COMISIONISTAS_TEST, null, null, null));
				}
			
			}
			else if("CargaPagoCatalogo".equals(forma.getOp())){
				log.info("Usuario:"+forma.getUser().getUsuario()+" - Guardar Carga Catalogo Comisionistas ...");		
				if(forma.getArchivoCatalogoComisionistas()!=null){
					comisionistasManejador.guardarCatalogoComisionistaConfiguracionGeneral(forma.getArchivoCatalogoComisionistas().getFileName(), 
							forma.getArchivoCatalogoComisionistas().getInputStream(), forma.getUser().getIdUsuario(), true,request);
					forma.setMensajeExitoCargaCatalogo("El archivo termino el Guardado de la Carga Catalogo Comisionista");
					request.setAttribute("cargaArchivoList2", archivosManejadorCatalogo.consultarCargaArchivos(Archivos.CARGA_CAT_COMISIONISTAS, null, null, null));
				}else{
					request.setAttribute("cargaArchivoList2", archivosManejadorCatalogo.consultarCargaArchivos(Archivos.CARGA_CAT_COMISIONISTAS, null, null, null));
				}
			}
			
			
			
			
			else if("exportar".equals(forma.getOp())){
				log.info("Usuario:"+forma.getUser().getUsuario()+" - Exportar XLS Errores Pago Comisionistas ...");		
				
				try {

					List<CargaArchivoErrores> cargaArchivoErrores = (List<CargaArchivoErrores>) siafaManejador.findByProperties(CargaArchivoErrores.class, "archivoCargado.idCargaArchivo = ? ", forma.getIdCargaArchivo());
					List<ComisionistaCargaFormatoErroresBean> salidaList = (List<ComisionistaCargaFormatoErroresBean>)new ArrayList(); 
					for (CargaArchivoErrores cargaArchivoErrores2 : cargaArchivoErrores) {
						final String[] fragmento = cargaArchivoErrores2.getCampo().toString().split("@");
						ComisionistaCargaFormatoErroresBean bean= new ComisionistaCargaFormatoErroresBean();
						for (int i = 1; i < fragmento.length; i++) {
							
							final String[] fragmento2 = fragmento[i].split("---");
							
							if(fragmento2[0].equals("SECUENCIA")){
								bean.setNumero(fragmento2[1]);
							}else if(fragmento2[0].equals("CONTRATO")){
								bean.setCONTRATO(fragmento2[1]);
							}else if(fragmento2[0].equals("OFICINA_SUCURSAL")){
								bean.setOFICINA_SUCURSAL(fragmento2[1]);
							}else if(fragmento2[0].equals("ASESOR")){
								bean.setASESOR(fragmento2[1]);
							}else if(fragmento2[0].equals("Tipo de Comisionista")){
								bean.setTipo_de_Comisionista_2(fragmento2[1]);
							}else if(fragmento2[0].equals("Tipo de Comisionista 2")){
								bean.setTipo_de_Comisionista(fragmento2[1]);
							}else if(fragmento2[0].equals("Numero de Contrato")){
								bean.setNumero_de_Contrato(fragmento2[1]);
							}else if(fragmento2[0].equals("Nombre Cliente")){
								bean.setNombre_Cliente(fragmento2[1]);
							}else if(fragmento2[0].equals("Monto Financiado")){
								bean.setMonto_Financiado(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Asignada")){
								bean.setComision_Asignada(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Asignada 2")){
								bean.setComision_Asignada_2(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Asignada 3")){
								bean.setComision_Asignada_3(fragmento2[1]);
							}else if(fragmento2[0].equals("Contrato y RFC")){
								bean.setContrato_y_RFC(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Asignada 4")){
								bean.setComision_Asignada_4(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Pagada")){
								bean.setComision_Pagada(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Mnto Financiar")){
								bean.setComision_Mnto_Financiar(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Mnto Financiar 2")){
								bean.setComision_Mnto_Financiar_2(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Asignada 5")){
								bean.setComision_Asignada_5(fragmento2[1]);
							}else if(fragmento2[0].equals("Importe Total del Recibo")){
								bean.setImporte_Total_del_Recibo(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Pagada 2")){
								bean.setComision_Pagada_2(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Pagada 3")){
								bean.setComision_Pagada_3(fragmento2[1]);
							}else if(fragmento2[0].equals("Registro Duplicado")){
								bean.setRegistro_Duplicado(fragmento2[1]);
							}
							
							
							else if(fragmento2[0].equals("Estatus Contrato")){
								bean.setEstatus_Contrato(fragmento2[1]);
							}else if(fragmento2[0].equals("RFC 0")){
								bean.setRfc0(fragmento2[1]);
							}else if(fragmento2[0].equals("RFC 1")){
								bean.setRfc1(fragmento2[1]);
							}else if(fragmento2[0].equals("RFC 2")){
								bean.setRfc2(fragmento2[1]);
							}else if(fragmento2[0].equals("RFC 3")){
								bean.setRfc3(fragmento2[1]);
							}else if(fragmento2[0].equals("RFC 4")){
								bean.setRfc4(fragmento2[1]);
							}else if(fragmento2[0].equals("RFC 5")){
								bean.setRfc5(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Mnto Financiar 1")){
								bean.setComision_Mnto_Financiar(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Mnto Financiar 2")){
								bean.setComision_Mnto_Financiar_2(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Mnto Financiar 3")){
								bean.setComision_Mnto_Financiar_3(fragmento2[1]);
							}else if(fragmento2[0].equals("Comision Pagada 4")){
								bean.setComision_Pagada_4(fragmento2[1]);
							}else if(fragmento2[0].equals("Informacion Faltante")){
								bean.setRegistro_faltante(fragmento2[1]);
							}else if(fragmento2[0].equals("RFC en lista No Autorizados")){
								bean.setRfcEnListaNoAutorizados(fragmento2[1]);
							}
							
//							else if(fragmento2[0].equals("RFC ERRONEO")){
//								bean.setRFC_ERRONEO(fragmento2[1]);
//							}
//							else if(fragmento2[0].equals("RFC CUENTA")){
//								bean.setRFC_CUENTA(fragmento2[1]);
//							}
//							else if(fragmento2[0].equals("RFC DUPLICADO")){
//								bean.setRFC_DUPLICADO(fragmento2[1]);
//							}
							
							
							System.out.println(fragmento[i]);
						}
						salidaList.add(bean);
					}
					
					ComisionPagosXLS xls = new ComisionPagosXLS(salidaList);
					xls.generarExcel(request, response, "", "","ComisionPagoErrores");
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				
				
				
				
			}
			else if("exportarCatalogo".equals(forma.getOp())){
				log.info("Usuario:"+forma.getUser().getUsuario()+" - Exportar XLS Errores Catalogo Comisionistas ...");		
				
				List<CargaArchivoErrores> cargaArchivoErrores = (List<CargaArchivoErrores>) siafaManejador.findByProperties(CargaArchivoErrores.class, "archivoCargado.idCargaArchivo = ? ", forma.getIdCargaArchivo());
				List<String> salidaList = (List<String>)new ArrayList(); 
				for (CargaArchivoErrores cargaArchivoErrores2 : cargaArchivoErrores) {
					final String[] fragmento = cargaArchivoErrores2.getCampo().toString().split("@");
					for (int i = 1; i < fragmento.length; i++) {
						System.out.println(fragmento[i]);
						salidaList.add(fragmento[i]);
					}
				}
				
				CatalogoComisionPagosXLS xls = new CatalogoComisionPagosXLS(salidaList);
				xls.generarExcel(request, response, "", "","ComisionPagoErrores");

			}
			
			
			
		}
	}
	
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
	}
	
	
	public void setConsultaComisionesManejador(ConsultaComisionesService consultaComisionesManejador) {
		this.consultaComisionesManejador = consultaComisionesManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}


	public void setComisionistasManejador(
			ComisionistasService comisionistasManejador) {
		this.comisionistasManejador = comisionistasManejador;
	}

	public void setArchivosManejadorCatalogo(
			ArchivosService archivosManejadorCatalogo) {
		this.archivosManejadorCatalogo = archivosManejadorCatalogo;
	}
	
	
}
