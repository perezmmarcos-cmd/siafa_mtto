/**
 * 
 */
package finanmadrid.dominio.cobranza;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.cobranza.CargaMasivaCobranzaBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.CatActividadCobranza;
import finanmadrid.persistencia.pojo.CatRespuestaCliente;
import finanmadrid.persistencia.pojo.CatSeguimientoCobranza;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;
import finanmadrid.persistencia.pojo.FmatfTPromesasCobranza;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelDetalleCartera;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.servicios.FilterService;

public class CobranzaMasivoValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	@SuppressWarnings("unused")
	private FilterService filterService;
	private String diferenciadorProceso;
	
	List<CargaMasivaCobranzaBean> listaXls = new ArrayList<CargaMasivaCobranzaBean>();
	
	public CobranzaMasivoValidador(SiafaDAO siafaDAO, FilterService filterService, String diferenciadorProceso) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
		this.diferenciadorProceso = diferenciadorProceso;
	}
	
	@SuppressWarnings({ "unchecked"})
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			Long   contadorErrores = 0L;
			String descripcionErrores = "";
			CargaMasivaCobranzaBean bean = (CargaMasivaCobranzaBean) objetoAValidar;
			listaXls.add(bean);
			Operaciones operaciones = null;
			
			if("MASIVO_TEST_COBRANZA".equals(diferenciadorProceso) || "MASIVO_COBRANZA".equals(diferenciadorProceso)) {
				
						if(bean.getUsuario() == null  ||
								bean.getContrato() == null  ||
								bean.getFechaGestion() == null  ||
								bean.getAccion() == null  ||
								bean.getRespuesta() == null  ||
								bean.getSeguimiento() == null  ||
								bean.getObservacion() == null 
						){
							contadorErrores++;
							bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "@SECUENCIA---"+bean.getContrato()+"@Informacion Faltante---hay campos vacios en el registro@";

						}else{
								operaciones = (Operaciones) siafaDAO.findUniqueByProperties(Operaciones.class, " to_number(numeroContrato) = ? ", new Long(bean.getContrato()));
								if(operaciones != null) {
									
									
						   @SuppressWarnings("unused")
						   Long idSeguimiento = null;			
						   List<CatSeguimientoCobranza> catSeguimientoCobranzalist = (List<CatSeguimientoCobranza>) siafaDAO.findByProperties(CatSeguimientoCobranza.class, "descripcion = ? ",bean.getSeguimiento().trim());
						   for (CatSeguimientoCobranza element : catSeguimientoCobranzalist) {
							   idSeguimiento = new Long(element.getIdSeguimiento());
						   }			

						   Long idRespuesta = null;			
						   List<CatRespuestaCliente> catRespuestaClientelist = (List<CatRespuestaCliente>) siafaDAO.findByProperties(CatRespuestaCliente.class, "descripcion = ? ",bean.getRespuesta().trim());
						   for (CatRespuestaCliente element : catRespuestaClientelist) {
							   idRespuesta = new Long(element.getIdRespCliente());
						   }

						   @SuppressWarnings("unused")
						   Long idActividad = null;			
						   List<CatActividadCobranza> catActividadCobranzalist = (List<CatActividadCobranza>) siafaDAO.findByProperties(CatActividadCobranza.class, "descripcion = ? ",bean.getAccion().trim());
						   for (CatActividadCobranza element : catActividadCobranzalist) {
							   idActividad = element.getIdActividad();
						   }
									
									
									
									   //validacion 1
									   List<CatUsuarios> catUsuarioslist = (List<CatUsuarios>) siafaDAO.findByProperties(CatUsuarios.class, "usuario = ? ",bean.getUsuario().trim());
									   Long idUsuario = null;
											
									   if(!catUsuarioslist.isEmpty()){
										   for (CatUsuarios element : catUsuarioslist) {
											   idUsuario = element.getIdUsuario();
										   }   
									   }
									  
									   if(catUsuarioslist.isEmpty()){
											contadorErrores++;
											bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
											descripcionErrores += "PROVISIONAL"+"@USUARIO_NO_VALIDO---Revisar el dato ingresado en excel@";
									   }
							   
								
									   //validacion 2
									   String fechaEvalua = bean.getFechaGestion();
									   if(fechaEvalua.length() != 10){
											contadorErrores++;
											bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
											descripcionErrores += "PROVISIONAL"+"@FECHA_NO_VALIDO_1---Revisar que la fecha gestion tenga 10 caracteres en el excel@";
									   }
									   
									   
									   if(fechaEvalua.length() == 10) {
										   //validacion 3
										   String fechaEvalua2 = bean.getFechaGestion();
										   String uno = "";
										   String dos = "";
										   String tres = "";
										   String cuatro = "";
										   String cinco = "";
										   Long contadorFecha = 0L;
										   uno = fechaEvalua2.substring(0, 2);
										   dos = fechaEvalua2.substring(2, 3);
										   tres = fechaEvalua2.substring(3, 5);
										   cuatro = fechaEvalua2.substring(5, 6);
										   cinco = fechaEvalua2.substring(6, 10);
										   if(uno.length()==2 && dos.length()==1 && tres.length()==2 && cuatro.length()==1 && cinco.length()==4){
											   contadorFecha++;
										   }
										   if(contadorFecha == 0){
												contadorErrores++;
												bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
												descripcionErrores += "PROVISIONAL"+"@FECHA_NO_VALIDO_2---Revisar que la fecha gestion tenga formato dd/mm/yyyy excel@";
										   }										   
									   }
									   
									   
									    //validacion 4
							   		    FmatfTHistoricoCartera periodo = (FmatfTHistoricoCartera) siafaDAO.findUniqueByProperties(FmatfTHistoricoCartera.class, "activa = ? ", "S");
										Long idRelDetalleCartera =(Long) siafaDAO.getMax(RelDetalleCartera.class,"idRelDetalleCartera","detalleCartera.id.fmatfTHistoricoCartera.idCobranza = "+periodo.getIdCobranza()+" and detalleCartera.id.operaciones.idOper = "+operaciones.getIdOper()+" ");
										if(idRelDetalleCartera == null){
											contadorErrores++;
											bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
											descripcionErrores += "PROVISIONAL"+"@CONTRATO_FUERA_PERIODO---El contrato no esta en la cobranza@";
										}
										
										
										//SOLO PARA PROMESAS
										if(new Long(7L).equals(idRespuesta)){
											//validacion 8	
											if(bean.getFechaPromesa() == null || bean.getMontoPromesa() == null || "".equals(bean.getFechaPromesa()) || "".equals(bean.getMontoPromesa())){
													contadorErrores++;
													bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
													descripcionErrores += "PROVISIONAL"+"@CAMPOS_PROMESA_VACIOS---verificar campos de fechaPromesa y montoPromesa@";
											}else{
												//validacion 5
												   String fechaEvaluaPromesa = bean.getFechaPromesa();
												   if(fechaEvaluaPromesa.length() != 10){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@FECHA_PROMESA_NO_VALIDO_1---Revisar que la fecha promesa tenga 10 caracteres en el excel@";
												   }
												   if(fechaEvaluaPromesa.length() == 10) {
												//validacion 6
													   String fechaEvaluaPromesa2 = bean.getFechaPromesa();
													   String uno = "";
													   String dos = "";
													   String tres = "";
													   String cuatro = "";
													   String cinco = "";
													   Long contadorFechaPromesa = 0L;
													   uno = fechaEvaluaPromesa2.substring(0, 2);
													   dos = fechaEvaluaPromesa2.substring(2, 3);
													   tres = fechaEvaluaPromesa2.substring(3, 5);
													   cuatro = fechaEvaluaPromesa2.substring(5, 6);
													   cinco = fechaEvaluaPromesa2.substring(6, 10);
													   if(uno.length()==2 && dos.length()==1 && tres.length()==2 && cuatro.length()==1 && cinco.length()==4){
														   contadorFechaPromesa++;
													   }
													   if(contadorFechaPromesa == 0){
															contadorErrores++;
															bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
															descripcionErrores += "PROVISIONAL"+"@FECHA_PROMESA_NO_VALIDO_2---Revisar que la fecha promesa tenga formato dd/mm/yyyy en el excel@";
													   }										   
												   }
												    RelUsuarioPerfiles relUsuarioPerfiles=(RelUsuarioPerfiles) siafaDAO.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ?", idUsuario);
													if("NO_EXISTE_PROMESA".equals(obtenerPromesa(operaciones.getIdOper()))){
														//la fecha de promesa es igual a la fecha de hoy (con respecto al mes) y aplica para usuarios difrentes a gerente
															if(!Parser.obtenerMesParametro(Parser.mkDate(bean.getFechaPromesa())).equals(Parser.obtenerMesParametro(new Date())) &&
																	!new Long(108L).equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())){
														    	//iform.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.validacion", "La Promesa continua activa."));
																contadorErrores++;
																bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
																descripcionErrores += "PROVISIONAL"+"@PROMESA_ACTIVA---La promesa continua activa@";
															}
	//														else{
	//															guardarPromesaXcobrador(operaciones.getIdOper(), bean.getFechaPromesa(), Double.valueOf(bean.getMontoPromesa()), idUsuario, bean.getObservacion(),Long.valueOf(bean.getSeguimiento()));
	//															//iform.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("msg.save", "Promesa asignada correctamente."));							
	//														}
														
														
													}else{
															//en caso de existir promesas en la lista
															if("PROMESA_DISPONIBLE".equals(consultarDisponibilidadPromesa(operaciones.getIdOper(),Parser.mkDate(bean.getFechaPromesa()),idUsuario))){
																//guardarPromesaXcobrador(operaciones.getIdOper(), bean.getFechaPromesa(), Double.valueOf(bean.getMontoPromesa()), idUsuario, bean.getObservacion(),Long.valueOf(bean.getSeguimiento()));
																//iform.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("msg.save", "Promesa asignada correctamente."));
															}else {
																//iform.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.validacion", "La Promesa continua activa."));
																contadorErrores++;
																bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
																descripcionErrores += "PROVISIONAL"+"@PROMESA_ACTIVA_2---La promesa continua activa@";
															}
													}
												
												
											}
											
										}
									   
									   
								}else{
										//validacion 7
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += "PROVISIONAL"+"@OPERACION_NO_VALIDA---Revisar el dato ingresado en excel@";
								 }
								
							
						}
						
						//si hay errores en el contador, se manda a bitacora
						if(contadorErrores > 0){
							String erroresSinDobleArroba =  descripcionErrores.replace("@@", "@");
							throw new ValidationException(erroresSinDobleArroba);
						}
			
		}
			
			
			System.out.println("finalización de ciclo ...");
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR + "Error de sistema "+e.getLocalizedMessage());
		}
	}

	
	
	
	
	
	private String obtenerPromesa(Long idOper)throws FinanMadridException{
		try {
			
			Long  idPromesa = (Long) siafaDAO.findUniqueByProperties(FmatfTPromesasCobranza.class,UniqueOperation.max("idPromesasCobranza"), "operaciones.idOper = ? ", idOper);
			if(idPromesa != null){
				return "EXISTE_PROMESA";
			}

			return "NO_EXISTE_PROMESA";
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerPromesa.");
		}
	}
	
	
	private String consultarDisponibilidadPromesa(Long idOper, Date fechaPromesaDeseada, Long idUsuario)throws FinanMadridException{
		try {
			Date fechaServidorHoy= new Date();
			String mesPromesaDeseada = "";
			String mesPromesaServidor = "";
		    
		    mesPromesaDeseada  = Parser.obtenerMesParametro(fechaPromesaDeseada);
		    mesPromesaServidor = Parser.obtenerMesParametro(fechaServidorHoy);
		    
		    RelUsuarioPerfiles relUsuarioPerfiles=(RelUsuarioPerfiles)siafaDAO.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ?", idUsuario);
		    //cobrador con diferente diferente (mes) de ingreso de promesa con promesa futura se omite el guardar
		    if(!new Long(108L).equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())){
			    if(!mesPromesaDeseada.equals(mesPromesaServidor)){
			    	return "PROMESA_NO_DISPONIBLE";
			    }
		    }		    
		    
		    if(new Long(108L).equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())){
								return "PROMESA_DISPONIBLE";
							   
		    }else{
		    	Date fechaPromesaActual = null;
				Long  idPromesa = (Long) siafaDAO.findUniqueByProperties(FmatfTPromesasCobranza.class,UniqueOperation.max("idPromesasCobranza"), "operaciones.idOper = ? ", idOper);
		    	FmatfTPromesasCobranza promesa = (FmatfTPromesasCobranza) siafaDAO.findUniqueByProperties(FmatfTPromesasCobranza.class, "idPromesasCobranza = ? ",idPromesa);
				if(promesa != null){
						fechaPromesaActual = promesa.getFechaPromesa();	
				}

				if(Parser.trunc(fechaServidorHoy).after(Parser.trunc(fechaPromesaActual))){
					return "PROMESA_DISPONIBLE";
				}else{
					return "PROMESA_NO_DISPONIBLE";
				}
				
		    }
		    
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarActivacionPromesa.");
		}
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

