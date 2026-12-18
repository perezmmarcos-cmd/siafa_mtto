package finanmadrid.actions.regulatorios;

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
import finanmadrid.beans.eprc.MontoReservaErroresBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.regulatorios.eprc.EPRCManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.regulatorios.CargaMontoReservaCibancoForm;
import finanmadrid.persistencia.filters.regulatorios.eprc.ConsultaEprcCiBancoSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfCatSubEstatus;
import finanmadrid.persistencia.pojo.SqlConsultaEprcCiBanco;
import finanmadrid.persistencia.servicios.FilterService;

public class CargaMontoReservaCibancoAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(CargaMontoReservaCibancoAction.class);
	private FilterService filterService;
	private EPRCManejador eprcManejador;
	private ArchivosService archivosManejador;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		CargaMontoReservaCibancoForm forma =  (CargaMontoReservaCibancoForm)baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de Carga de Monto Reserva de Cibanco...");		
		
		request.setAttribute("montoReservaListTest", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_TEST_MONTO_RESERVA_EPRC, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
		request.setAttribute("montoReservaList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_MONTO_RESERVA_EPRC, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));

		if (forma.getOp() != null){
			
			if("CargaTestMontoReserva".equals(forma.getOp())){
					log.info("Usuario:"+forma.getUser().getUsuario()+" - Test Carga de Monto Reserva de Cibanco...");		
					if(forma.getArchivoCobranza()!=null){
						eprcManejador.guardarMontoReservaConfiguracionGeneral(forma.getArchivoCobranza().getFileName(), 
								forma.getArchivoCobranza().getInputStream(), forma.getUser().getIdUsuario(),false);
						forma.setMensajeExitoCarga("El archivo termino el testing de la Carga Cobranza");
						request.setAttribute("montoReservaListTest", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_TEST_MONTO_RESERVA_EPRC, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
					}else{
						request.setAttribute("montoReservaListTest", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_TEST_MONTO_RESERVA_EPRC, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
					}
			}else if("CargaMontoReserva".equals(forma.getOp())){
					log.info("Usuario:"+forma.getUser().getUsuario()+" - Guardar Carga de Monto Reserva de Cibanco ...");		
					if(forma.getArchivoCobranza()!=null){
						eprcManejador.guardarMontoReservaConfiguracionGeneral(forma.getArchivoCobranza().getFileName(), 
								forma.getArchivoCobranza().getInputStream(), forma.getUser().getIdUsuario(),true);
						forma.setMensajeExitoCarga("El archivo termino el Guardado de la Carga Cobranza");
						request.setAttribute("montoReservaList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_MONTO_RESERVA_EPRC, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
					}else{
						request.setAttribute("montoReservaList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_MONTO_RESERVA_EPRC, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
					}
			}else if("exportar".equals(forma.getOp())){
					log.info("Usuario:"+forma.getUser().getUsuario()+" - Exportar CSV Errores Carga de Monto Reserva de Cibanco ...");		
					try {
					List<CargaArchivoErrores> cargaArchivoErrores = (List<CargaArchivoErrores>) siafaManejador.findByProperties(CargaArchivoErrores.class, "archivoCargado.idCargaArchivo = ? ", forma.getIdCargaArchivo());
						List<MontoReservaErroresBean> salidaList = (List<MontoReservaErroresBean>)new ArrayList<MontoReservaErroresBean>(); 
						for (CargaArchivoErrores cargaArchivoErrores2 : cargaArchivoErrores) {
							final String[] fragmento = cargaArchivoErrores2.getCampo().toString().split("@");
							
							for (int i = 1; i < fragmento.length; i++) {
								MontoReservaErroresBean bean= new MontoReservaErroresBean();
								
								final String[] fragmento2 = fragmento[i].split("---");
								if(cargaArchivoErrores2.getFila()!=null){
									bean.setNumero(cargaArchivoErrores2.getFila().toString());
								}
								
								if(fragmento2[0].equals("NO_EXISTEN_DATOS")){
									bean.setNoExistenDatos(fragmento2[1]);
								}else if(fragmento2[0].equals("CONTRATO_NO_EXISTE")){
									bean.setContratoNoExiste(fragmento2[1]);
								}else if(fragmento2[0].equals("ESTATUS_ES_INVALIDO")){
									bean.setEstatusEsInvalido(fragmento2[1]);
								}else if(fragmento2[0].equals("MONTO_RESERVA_INVALIDO")){
									bean.setMontoReservaInvalido(fragmento2[1]);
								}else if(fragmento2[0].equals("NO_SE_TRASPASA")){
									bean.setNoSeTraspasa(fragmento2[1]);
								}else if(fragmento2[0].equals("PROPIETARIO_INVALIDO")){
									bean.setPropietarioInvalido(fragmento2[1]);
								}
								
								if(!fragmento2[0].equals("PROVISIONAL")){
									salidaList.add(bean);
								}
								
							}
							
						}
						
						
						response.setHeader("Content-Disposition", "attachment; filename=" + "errores_monto_reserva.csv");
						response.setContentType("text/plain");//application/CSV
						PrintWriter out = response.getWriter();
						out.println("RENGLON,ERROR,Descripcion del Error");				
						for (MontoReservaErroresBean conta : salidaList) {
								out.println(mkRegister(conta));
						}
						out.close();
						
					} catch (Exception e) {
						e.printStackTrace();
					}
			}else if("consultarDatos".equals(forma.getOp())){
				
				RegistroTiempos tiempo = new RegistroTiempos("CONSULTA","EPRC_CIBANCO");
				
				ConsultaEprcCiBancoSqlFilter filter = new ConsultaEprcCiBancoSqlFilter
				(forma.getNumeroContrato().trim(),forma.getTxtNombre().trim(),forma.getTxtPaterno().trim(),
						forma.getTxtMaterno().trim(),(forma.getCboSubEstatus()==null?SiafaConstantes.CERO_LONG:forma.getCboSubEstatus())
										,(forma.getCboPeriodo()==null?SiafaConstantes.CERO_LONG:forma.getCboPeriodo()));
				List<SqlConsultaEprcCiBanco> list = (List<SqlConsultaEprcCiBanco>) filterService.findBySqlFilter(filter);
				forma.setListaConsultaEprcCiBanco(list);
				
			    tiempo.imprimir();
				
			}else if("exportarCsv".equals(forma.getOp())){
				
				RegistroTiempos tiempo = new RegistroTiempos("EXPORTAR_CSV","EPRC_CIBANCO");

				ConsultaEprcCiBancoSqlFilter filter = new ConsultaEprcCiBancoSqlFilter
				(forma.getNumeroContrato().trim(),forma.getTxtNombre().trim(),forma.getTxtPaterno().trim(),
						forma.getTxtMaterno().trim(),(forma.getCboSubEstatus()==null?SiafaConstantes.CERO_LONG:forma.getCboSubEstatus())
										,(forma.getCboPeriodo()==null?SiafaConstantes.CERO_LONG:forma.getCboPeriodo()));
				List<SqlConsultaEprcCiBanco> list = (List<SqlConsultaEprcCiBanco>) filterService.findBySqlFilter(filter);
				forma.setListaConsultaEprcCiBanco(list);
				response.setHeader("Content-Disposition", "attachment; filename=" + "consulta_eprc_monto_cibanco.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("CONTRATO,NOMBRE,SUB_ESTATUS,SUB_ESTATUS_ANTERIOR,PERIODO,MONTO_RESERVA,TIPO_CARTERA");				
				for (SqlConsultaEprcCiBanco conta : list) {
						out.println(mkRegisterConsultaMontoCiBanco(conta));
				}
				out.close();
			    tiempo.imprimir();

			}
			
		}
	}
	
	/**
	 * Reporte para mostrar los datos guardados de la EPRC de CiBanco
	 * @param registro
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegisterConsultaMontoCiBanco(SqlConsultaEprcCiBanco registro) throws FinanMadridException {
			System.out.println("Generar Reporte mkRegisterConsultaMontoCiBanco...");
			try {
						
				StringBuilder contableTxt = new StringBuilder();
				
				if(registro.getNumeroContrato()!=null){
					contableTxt.append(registro.getNumeroContrato().replace (",", ""));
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
				
				if(registro.getSubEstatus()!=null){
					contableTxt.append(registro.getSubEstatus().replace (",", ""));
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

				if(registro.getPeriodo()!=null){
					contableTxt.append(registro.getPeriodo().replace (",", ""));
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
				
				if(registro.getTipoCartera()!=null){
					contableTxt.append(registro.getTipoCartera());
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
				
				return contableTxt.toString();
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("Error al generar Reporte mkRegisterConsultaMontoCiBanco ");
			}
	}
	
	/**
	 * Reporte de Errores en la carga de CiBanco
	 * @param registro
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegister(MontoReservaErroresBean registro) throws FinanMadridException {
		System.out.println("Generar Reporte de Errores de Monto Reserva CiBanco...");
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
			
			if(registro.getNoExistenDatos() != null){
				contableTxt.append("NO_EXISTEN_DATOS");
				contableTxt.append(",");
				
				if(registro.getNoExistenDatos()!=null){
					contableTxt.append(registro.getNoExistenDatos().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getContratoNoExiste() != null){
				contableTxt.append("CONTRATO_NO_EXISTE");
				contableTxt.append(",");
				
				if(registro.getContratoNoExiste()!=null){
					contableTxt.append(registro.getContratoNoExiste().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getEstatusEsInvalido() != null){
				contableTxt.append("ESTATUS_ES_INVALIDO");
				contableTxt.append(",");
				
				if(registro.getEstatusEsInvalido()!=null){
					contableTxt.append(registro.getEstatusEsInvalido().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getMontoReservaInvalido() != null){
				contableTxt.append("MONTO_RESERVA_INVALIDO");
				contableTxt.append(",");
				
				if(registro.getMontoReservaInvalido()!=null){
					contableTxt.append(registro.getMontoReservaInvalido().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getNoSeTraspasa() != null){
				contableTxt.append("NO_SE_TRASPASA");
				contableTxt.append(",");
				
				if(registro.getNoSeTraspasa()!=null){
					contableTxt.append(registro.getNoSeTraspasa().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getPropietarioInvalido() != null){
				contableTxt.append("PROPIETARIO_INVALIDO");
				contableTxt.append(",");
				
				if(registro.getPropietarioInvalido()!=null){
					contableTxt.append(registro.getPropietarioInvalido().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getErrorGeneral() != null){
				contableTxt.append("GENERAL");
				contableTxt.append(",");
				
				if(registro.getErrorGeneral()!=null){
					contableTxt.append(registro.getErrorGeneral().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }

			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar csv de Carga Monto Reserva");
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
		CargaMontoReservaCibancoForm forma =  (CargaMontoReservaCibancoForm)baseForm;

		forma.setLstPeriodos((List<ClaveDescripcion>)catalogosService.getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		forma.setLstSubEstatus((List<ClaveDescripcion>)catalogosService.getCatalogoComoClaveDescripcion(FmatfCatSubEstatus.class, "idSubEstatus", "descripcion", Order.desc("idSubEstatus")));

	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setEprcManejador(EPRCManejador eprcManejador) {
		this.eprcManejador = eprcManejador;
	}
		
	
}
