package finanmadrid.actions.cobranza.masivo;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.carga.CargaArchivoErrores;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.cobranza.FallidosCargaFormatoErroresBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.cobranza.ConsultaCobranzaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.masivo.PaseFallidoForm;
import finanmadrid.persistencia.filters.cobranza.ConsultaFallidosCobranzaSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfCatSubEstatus;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlConsultaFallidosCobranza;
import finanmadrid.persistencia.servicios.FilterService;

public class PaseFallidoAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(PaseFallidoAction.class);
	private FilterService filterService;
	private ConsultaCobranzaService consultaCobranzaManejador;
	private ArchivosService archivosManejador;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		PaseFallidoForm forma =  (PaseFallidoForm)baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de PaseFallidoAction Cobranza  ...");		
		
		request.setAttribute("cobranzaArchivoListTest", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_TEST_FALIDOS_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
		request.setAttribute("cobranzaArchivoList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_FALLIDOS_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));

		if (forma.getOp() != null){
			
			if("CargaTestCobranza".equals(forma.getOp())){
					log.info("Usuario:"+forma.getUser().getUsuario()+" - Test Carga Masiva Cobranza ...");		
					if(forma.getArchivoCobranza()!=null){
						consultaCobranzaManejador.guardarPaseFallidoConfiguracionGeneral(forma.getArchivoCobranza().getFileName(), 
								forma.getArchivoCobranza().getInputStream(), forma.getUser().getIdUsuario(),false);
						forma.setMensajeExitoCarga("El archivo termino el testing de la Carga Cobranza");
						request.setAttribute("cobranzaArchivoListTest", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_TEST_FALIDOS_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
					}else{
						request.setAttribute("cobranzaArchivoListTest", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_TEST_FALIDOS_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
					}
			}else if("CargaCobranza".equals(forma.getOp())){
					log.info("Usuario:"+forma.getUser().getUsuario()+" - Guardar Carga Masiva Cobranza ...");		
					if(forma.getArchivoCobranza()!=null){
						consultaCobranzaManejador.guardarPaseFallidoConfiguracionGeneral(forma.getArchivoCobranza().getFileName(), 
								forma.getArchivoCobranza().getInputStream(), forma.getUser().getIdUsuario(),true);
						forma.setMensajeExitoCarga("El archivo termino el Guardado de la Carga Cobranza");
						request.setAttribute("cobranzaArchivoList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_FALLIDOS_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
					}else{
						request.setAttribute("cobranzaArchivoList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_FALLIDOS_COBRANZA, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
					}
			}else if("exportar".equals(forma.getOp())){
					log.info("Usuario:"+forma.getUser().getUsuario()+" - Exportar CSV Errores Cobranza ...");		
					try {
					List<CargaArchivoErrores> cargaArchivoErrores = (List<CargaArchivoErrores>) siafaManejador.findByProperties(CargaArchivoErrores.class, "archivoCargado.idCargaArchivo = ? ", forma.getIdCargaArchivo());
						List<FallidosCargaFormatoErroresBean> salidaList = (List<FallidosCargaFormatoErroresBean>)new ArrayList<FallidosCargaFormatoErroresBean>(); 
						for (CargaArchivoErrores cargaArchivoErrores2 : cargaArchivoErrores) {
							final String[] fragmento = cargaArchivoErrores2.getCampo().toString().split("@");
							
							for (int i = 1; i < fragmento.length; i++) {
								FallidosCargaFormatoErroresBean bean= new FallidosCargaFormatoErroresBean();	
								
								final String[] fragmento2 = fragmento[i].split("---");
								if(cargaArchivoErrores2.getFila()!=null){
									bean.setNumero(cargaArchivoErrores2.getFila().toString());
								}
								
								if(fragmento2[0].equals("NO_EXISTEN_DATOS")){
									bean.setNO_EXISTEN_DATOS(fragmento2[1]);
								}else if(fragmento2[0].equals("CONTRATO_NO_EXISTE")){
									bean.setCONTRATO_NO_EXISTE(fragmento2[1]);
								}else if(fragmento2[0].equals("ESTATUS_ES_INVALIDO")){
									bean.setESTATUS_ES_INVALIDO(fragmento2[1]);
								}else if(fragmento2[0].equals("TIPO_FALLIDO")){
									bean.setTIPO_FALLIDO(fragmento2[1]);
								}else if(fragmento2[0].equals("NO_SE_TRASPASA")){
									bean.setNO_SE_TRASPASA(fragmento2[1]);
								}
								
								if(!fragmento2[0].equals("PROVISIONAL")){
									salidaList.add(bean);
								}
								
							}
							
						}
						
						
						response.setHeader("Content-Disposition", "attachment; filename=" + "errores_fallidos.csv");
						response.setContentType("text/plain");//application/CSV
						PrintWriter out = response.getWriter();
						out.println("RENGLON,ERROR,Descripcion del Error");				
						for (FallidosCargaFormatoErroresBean conta : salidaList) {
								out.println(mkRegister(conta));
						}
						out.close();
						
					} catch (Exception e) {
						e.printStackTrace();
					}
			}else if("consultarDatos".equals(forma.getOp())){
				
				RegistroTiempos tiempo = new RegistroTiempos("CONSULTA","COBRANZA_FALLIDOS");
				ConsultaFallidosCobranzaSqlFilter filter = new ConsultaFallidosCobranzaSqlFilter
				(forma.getNumeroContrato().trim(),forma.getTxtNombre().trim(),forma.getTxtPaterno().trim(),
						forma.getTxtMaterno().trim(),(forma.getCboSubEstatus()==null?SiafaConstantes.CERO_LONG:forma.getCboSubEstatus())
										,(forma.getCboPeriodo()==null?SiafaConstantes.CERO_LONG:forma.getCboPeriodo()));
				List<SqlConsultaFallidosCobranza> list = (List<SqlConsultaFallidosCobranza>) filterService.findBySqlFilter(filter);
				forma.setMensajeExitoCarga("Se consulto datos con exito");
				forma.setListaConsultaFallidos(list);
			    tiempo.imprimir();
				
			}else if("exportarCsv".equals(forma.getOp())){
				
				RegistroTiempos tiempo = new RegistroTiempos("EXPORTAR_CSV","COBRANZA_FALLIDOS");
				ConsultaFallidosCobranzaSqlFilter filter = new ConsultaFallidosCobranzaSqlFilter
				(forma.getNumeroContrato().trim(),forma.getTxtNombre().trim(),forma.getTxtPaterno().trim(),
						forma.getTxtMaterno().trim(),(forma.getCboSubEstatus()==null?SiafaConstantes.CERO_LONG:forma.getCboSubEstatus())
										,(forma.getCboPeriodo()==null?SiafaConstantes.CERO_LONG:forma.getCboPeriodo()));
				List<SqlConsultaFallidosCobranza> list = (List<SqlConsultaFallidosCobranza>) filterService.findBySqlFilter(filter);
				forma.setListaConsultaFallidos(list);
				response.setHeader("Content-Disposition", "attachment; filename=" + "consulta_fallidos_cobranza.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("PERIODO,CONTRATO,CLIENTE,SUB_ESTATUS,ETAPA_ACTUAL,TOTAL_COMISION_APERTURA,TOTAL_IVA_COMISION_APERTURA,CAPITAL_QUEBRANTADO,INTERES_QUEBRANTADO,IMPORTE_RESERVA,IVA_INTERESES,OFICINA,TIPO_CARTERA,PROPIETARIO,FECHA");				
				for (SqlConsultaFallidosCobranza conta : list) {
						out.println(mkRegisterConsultaFallidos(conta));
				}
				out.close();
				forma.setMensajeExitoCarga("Se consulto por csv con exito");
			    tiempo.imprimir();

			}else if("reversarPaseFallido".equals(forma.getOp())) {
				
				log.info("Usuario:"+forma.getUser().getUsuario()+" - reversar fallidos...");
				RegistroTiempos tiempo = new RegistroTiempos("REVERSAR","ELIMINAR");
				if(forma.getIdFallidosSubEstatus() != null) {
					
					boolean aplicaProceso = false;
					
					CatParametros perfil = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_REVERSAN_PASE_A_FALLIDO);
					
					final String[] perfilesF = perfil.getValor().split(",");
					List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
					for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
						for (int i = 0; i < perfilesF.length; i++) {
							if(perfilesF[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
								aplicaProceso =true;
							}
						}
					}
					
					if(aplicaProceso) {
						consultaCobranzaManejador.guardarEstatusAnteriorFallido(forma.getIdFallidosSubEstatus());
						consultaCobranzaManejador.eliminarFallido(forma.getIdFallidosSubEstatus());
						forma.setMensajeExitoCarga("Se reverso datos con exito");
					}else {
						forma.setMensajeExitoCarga("No se reverso porque no es un perfil valido de finanzas");	
					}
						
				}
				
			    tiempo.imprimir();

			}
			
		}
	}
	
	
	/**
	 * reporte en csv para fallidos
	 * @param registro
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterConsultaFallidos(SqlConsultaFallidosCobranza registro) throws FinanMadridException {
			System.out.println("Generar Reporte de Consulta Fallidos Cobranza...");
			try {
						
				StringBuilder contableTxt = new StringBuilder();
				
				if(registro.getPeriodo()!=null){
					contableTxt.append(registro.getPeriodo());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getNumeroContrato()!=null){
					contableTxt.append(registro.getNumeroContrato());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getNombre()!=null){
					contableTxt.append(registro.getNombre().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getSubEstatusAnterior()!=null){
					contableTxt.append(registro.getSubEstatusAnterior());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getSubEstatus()!=null){
					contableTxt.append(registro.getSubEstatus().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getTotalComisionApertura()!=null){
					contableTxt.append(registro.getTotalComisionApertura());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getTotalIvaComisionApertura()!=null){
					contableTxt.append(registro.getTotalIvaComisionApertura());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getSumaTotalCapital()!=null){
					contableTxt.append(registro.getSumaTotalCapital());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getSumaTotalInteres()!=null){
					contableTxt.append(registro.getSumaTotalInteres());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getMontoReserva()!=null){
					contableTxt.append(registro.getMontoReserva());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getIvaIntereses()!=null){
					contableTxt.append(registro.getIvaIntereses());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getOficina()!=null){
					contableTxt.append(registro.getOficina());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getTipoCartera()!=null){
					contableTxt.append(registro.getTipoCartera());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getPropietario()!=null){
					contableTxt.append(registro.getPropietario());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				if(registro.getFecha()!=null){
					contableTxt.append(Parser.shDate(registro.getFecha()));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				return contableTxt.toString();
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("Error al generar Reporte Csv de Fallidos en cobranza ");
			}
	}
	
	/**
	 * 
	 * @param registro
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegister(FallidosCargaFormatoErroresBean registro) throws FinanMadridException {
		System.out.println("Generar Reporte de Errores de Fallidos...");
		try {
			StringBuilder contableTxt = new StringBuilder();
			
			if(registro.getNumero() != null){
				if(registro.getNumero()!=null){
					contableTxt.append(registro.getNumero().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
			}
			
			if(registro.getNO_EXISTEN_DATOS() != null){
				contableTxt.append("NO_EXISTEN_DATOS");
				contableTxt.append(",");
				
				if(registro.getNO_EXISTEN_DATOS()!=null){
					contableTxt.append(registro.getNO_EXISTEN_DATOS().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getCONTRATO_NO_EXISTE() != null){
				contableTxt.append("CONTRATO_NO_EXISTE");
				contableTxt.append(",");
				
				if(registro.getCONTRATO_NO_EXISTE()!=null){
					contableTxt.append(registro.getCONTRATO_NO_EXISTE().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getESTATUS_ES_INVALIDO() != null){
				contableTxt.append("ESTATUS_ES_INVALIDO");
				contableTxt.append(",");
				
				if(registro.getESTATUS_ES_INVALIDO()!=null){
					contableTxt.append(registro.getESTATUS_ES_INVALIDO().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getTIPO_FALLIDO() != null){
				contableTxt.append("TIPO_FALLIDO");
				contableTxt.append(",");
				
				if(registro.getTIPO_FALLIDO()!=null){
					contableTxt.append(registro.getTIPO_FALLIDO().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getNO_SE_TRASPASA() != null){
				contableTxt.append("NO_SE_TRASPASA");
				contableTxt.append(",");
				
				if(registro.getNO_SE_TRASPASA()!=null){
					contableTxt.append(registro.getNO_SE_TRASPASA().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }

			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar csv de fallidos");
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
		PaseFallidoForm forma =  (PaseFallidoForm)baseForm;

		forma.setLstPeriodos((List<ClaveDescripcion>)catalogosService.getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		forma.setLstSubEstatus((List<ClaveDescripcion>)catalogosService.getCatalogoComoClaveDescripcion(FmatfCatSubEstatus.class, "idSubEstatus", "descripcion", Order.desc("idSubEstatus")));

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
