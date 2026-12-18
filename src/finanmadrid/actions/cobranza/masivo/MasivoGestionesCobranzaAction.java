package finanmadrid.actions.cobranza.masivo;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.carga.CargaArchivoErrores;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.cobranza.CobranzaCargaFormatoErroresBean;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.cobranza.ConsultaCobranzaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.masivo.MasivoGestionesCobranzaForm;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.xls.cobranza.CobranzaMasivoXLS;

public class MasivoGestionesCobranzaAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(MasivoGestionesCobranzaAction.class);
	@SuppressWarnings("unused")
	private FilterService filterService;
	private ConsultaCobranzaService consultaCobranzaManejador;
	private ArchivosService archivosManejador;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		MasivoGestionesCobranzaForm forma =  (MasivoGestionesCobranzaForm)baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de Carga Masiva de Cobranza  ...");		
		
		request.setAttribute("cobranzaArchivoListTest", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_TEST_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
		request.setAttribute("cobranzaArchivoList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));

		if (forma.getOp() != null){
			
			if("CargaTestCobranza".equals(forma.getOp())){
				log.info("Usuario:"+forma.getUser().getUsuario()+" - Test Carga Masiva Cobranza ...");		
				if(forma.getArchivoCobranza()!=null){
					
					consultaCobranzaManejador.cobranzaConfiguracionGeneral(forma.getArchivoCobranza().getFileName(), 
							forma.getArchivoCobranza().getInputStream(), forma.getUser().getIdUsuario(),false);
					
					forma.setMensajeExitoCarga("El archivo termino el testing de la Carga Cobranza");
					request.setAttribute("cobranzaArchivoListTest", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_TEST_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
				}else{
					request.setAttribute("cobranzaArchivoListTest", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_TEST_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
				}
			
			}
			else if("CargaCobranza".equals(forma.getOp())){
				log.info("Usuario:"+forma.getUser().getUsuario()+" - Guardar Carga Masiva Cobranza ...");		
				if(forma.getArchivoCobranza()!=null){
					consultaCobranzaManejador.cobranzaConfiguracionGeneral(forma.getArchivoCobranza().getFileName(), 
							forma.getArchivoCobranza().getInputStream(), forma.getUser().getIdUsuario(),true);
					forma.setMensajeExitoCarga("El archivo termino el Guardado de la Carga Cobranza");
					request.setAttribute("cobranzaArchivoList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
				}else{
					request.setAttribute("cobranzaArchivoList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
				}
			
			}
			
			
			
			else if("exportar".equals(forma.getOp())){
				log.info("Usuario:"+forma.getUser().getUsuario()+" - Exportar XLS Errores Cobranza ...");		
			
				
				
				try {

					List<CargaArchivoErrores> cargaArchivoErrores = (List<CargaArchivoErrores>) siafaManejador.findByProperties(CargaArchivoErrores.class, "archivoCargado.idCargaArchivo = ? ", forma.getIdCargaArchivo());
					List<CobranzaCargaFormatoErroresBean> salidaList = (List<CobranzaCargaFormatoErroresBean>)new ArrayList(); 
					for (CargaArchivoErrores cargaArchivoErrores2 : cargaArchivoErrores) {
						final String[] fragmento = cargaArchivoErrores2.getCampo().toString().split("@");
						CobranzaCargaFormatoErroresBean bean= new CobranzaCargaFormatoErroresBean();
						for (int i = 1; i < fragmento.length; i++) {
							
							final String[] fragmento2 = fragmento[i].split("---");
	
							if(fragmento2[0].equals("USUARIO_NO_VALIDO")){
								bean.setUSUARIO_NO_VALIDO(fragmento2[1]);
							}else if(fragmento2[0].equals("FECHA_NO_VALIDO_1")){
								bean.setFECHA_NO_VALIDO_1(fragmento2[1]);
							}else if(fragmento2[0].equals("FECHA_NO_VALIDO_2")){
								bean.setFECHA_NO_VALIDO_2(fragmento2[1]);
							}else if(fragmento2[0].equals("OPERACION_NO_VALIDA")){
								bean.setOPERACION_NO_VALIDA(fragmento2[1]);
							}else if(fragmento2[0].equals("CONTRATO_FUERA_PERIODO")){
								bean.setCONTRATO_FUERA_PERIODO(fragmento2[1]);
							}else if(fragmento2[0].equals("FECHA_PROMESA_NO_VALIDO_1")){
								bean.setFECHA_PROMESA_NO_VALIDO_1(fragmento2[1]);
							}else if(fragmento2[0].equals("FECHA_PROMESA_NO_VALIDO_2")){
								bean.setFECHA_PROMESA_NO_VALIDO_2(fragmento2[1]);
							}else if(fragmento2[0].equals("PROMESA_ACTIVA")){
								bean.setPROMESA_ACTIVA(fragmento2[1]);
							}else if(fragmento2[0].equals("PROMESA_ACTIVA_2")){
								bean.setPROMESA_ACTIVA_2(fragmento2[1]);
							}else if(fragmento2[0].equals("CAMPOS_PROMESA_VACIOS")){
								bean.setPROMESA_ACTIVA_2(fragmento2[1]);
							}
							
							
							System.out.println(fragmento[i]);
						}
						salidaList.add(bean);
					}
					
					CobranzaMasivoXLS xls = new CobranzaMasivoXLS(salidaList);
					xls.generarExcel(request, response, "", "","ComisionPagoErrores");
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				
				
				
				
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

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}


	public void setConsultaCobranzaManejador(
			ConsultaCobranzaService consultaCobranzaManejador) {
		this.consultaCobranzaManejador = consultaCobranzaManejador;
	}
		
	
}
