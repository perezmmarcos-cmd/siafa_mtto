package finanmadrid.actions.apertura;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCadenasRegimenMoral;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.MensajesPaseImpresoForm;
import finanmadrid.persistencia.filters.pld.ConsultaAccionistasPldSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatFtControlSubprime;
import finanmadrid.persistencia.pojo.FmatfTFormatoUnicoMoral;
import finanmadrid.persistencia.pojo.FmatfTPldApertura;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlAccionistasPld;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.servicios.FilterService;

public class MensajesPaseImpresoAction extends SiafaBaseAction {
	private FilterService filterService;
	
	private static Log log = LogFactory.getLog(MensajesPaseImpresoAction.class);

	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
	throws ValidationException, FinanMadridException, Exception {
		MensajesPaseImpresoForm forma = (MensajesPaseImpresoForm) form;
		log.info("Usuario:"+form.getUser().getUsuario()+" - Ingreso a Pantalla de Mensajes Pase a Impreso  ...");	
		
		
		if (forma.getOp() != null) {
			if("consultarMensajes".equals(forma.getOp())){
				
					log.info(forma.getUser().getUsuario() +": RestructurarImpresoAction en solicitud "+ Parser.mkLong((String) session.getAttribute("idProsOper")));					
					
					RegistroTiempos tiempo = new RegistroTiempos("MENSAJES_PASO_IMPRESO","CONSULTAR");
					tiempo.start();	
											
					
					 if(!validarTipoComprobanteDomicilio(new Long(forma.getIdProsOper()))){
						forma.setTipoComprobanteDomicilio("COMPLETO...");

					 }else{
						forma.setTipoComprobanteDomicilio("Regresa a la apertura de credito en Datos de la Operacion, para ingresar Tipo de Comprobante de Domicilio ...");
					 }
					 
					 if(!getValidarIdentificacion(new Long(forma.getIdProsOper()))){
						 forma.setTipoIdentificacion("COMPLETO...");
						 
					 }else{
						 forma.setTipoIdentificacion("Regresa a la apertura de credito en Datos de la Operacion, para ingresar datos de Documentos en el tipo de Identificacion ...");
					 }
											
					 if(!validarFisicasBeneficiarioVida(new Long(forma.getIdProsOper()))){
						 forma.setBeneficiarioVida("COMPLETO...");
						 
					 }else{
						 forma.setBeneficiarioVida("Regresa a la Apertura de Credito para agregar Beneficiario de vida...");
						 
					 }
					 
					 if(!getValidaAseguradora(new Long(forma.getIdProsOper()))){
						 forma.setAseguradora("COMPLETO...");
						 
					 }else{
						forma.setAseguradora("Regresa a la cotizacion ya que no se guardo la ASEGURADORA ...");
						
					 }	
					 
					 if(!validarPldApertura(new Long(forma.getIdProsOper()))){
						 forma.setPldApertura("COMPLETO...");
						 
					 }else{
						forma.setPldApertura("Regresa a datos generales para guardar el PLD Apertura ...");
					 }
					 
					 if(!validarMoralesFormularioPropietarioReal(new Long(forma.getIdProsOper()))){
						 forma.setFormulariosAccionistas("COMPLETO...");
						 
					 }else{
						forma.setFormulariosAccionistas("Ingresar datos en formularios de accionistas ");
						
					 }
					 
					 if(!validarMoralesPropietarioReal(new Long(forma.getIdProsOper()))){
						 forma.setPropietarioReal("COMPLETO...");
						 
					 }else{
						forma.setPropietarioReal("Actualizar En Apertura el Propietario Real en todos los accionistas ");
						
					 }
					 
					CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_TRASPASAR_SOLICITUDES_SUBPRIME);
					if("ACTIVO".equals(catParametros.getValor())) {
						 forma.setFaltantesSubprime(consultarValidacionesSubprime(forma.getIdProsOper()));
						 forma.setCondicionesTraspaso(consultarTipoPlanTarifario(forma.getIdProsOper()));
						 forma.setDatosVehiculoTraspaso(consultarVehiculoTraspado((forma.getIdProsOper())));
						 forma.setActivarMensajeSubprime(true);
					}else {
						forma.setActivarMensajeSubprime(false);
					}
					 
					 tiempo.imprimir();
				}
		}
	}

	
	
	@SuppressWarnings({"unchecked" })
	private boolean validarMoralesPropietarioReal(Long idProsOper){
		try {
			boolean banderaValida = false;
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, 
					"prospectoOperaciones.idProsOper = ? ",idProsOper);
			if(SiafaConstantes.DOS_LONG.equals(vwClientesProspecto.getTp())){
				ConsultaAccionistasPldSqlFilter consultaAccionistasPldSqlFilter =new ConsultaAccionistasPldSqlFilter(idProsOper,TipoCadenasRegimenMoral.FULL_LOTE.getDescripcion());
				List <SqlAccionistasPld> listaAccionistas = (List <SqlAccionistasPld>) filterService.findBySqlFilter(consultaAccionistasPldSqlFilter);
				if(!listaAccionistas.isEmpty()){
						for (SqlAccionistasPld element : listaAccionistas) {
							if(element.getTipoPropietarioReal() == null){
								banderaValida = true;
								break;
							}
						}
				}
			}

			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
	@SuppressWarnings("unchecked")
	private boolean validarMoralesFormularioPropietarioReal(Long idProsOper){
		try {
			boolean banderaValida = false;
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, 
					"prospectoOperaciones.idProsOper = ? ",idProsOper);
			if(SiafaConstantes.DOS_LONG.equals(vwClientesProspecto.getTp())){
				ConsultaAccionistasPldSqlFilter consultaAccionistasLoteUnoPldSqlFilter =new ConsultaAccionistasPldSqlFilter(idProsOper,TipoCadenasRegimenMoral.PRIMER_LOTE.getDescripcion());
				List <SqlAccionistasPld> listaAccionistasLoteUno = (List <SqlAccionistasPld>) filterService.findBySqlFilter(consultaAccionistasLoteUnoPldSqlFilter);
				if(!listaAccionistasLoteUno.isEmpty()){
						for (SqlAccionistasPld element : listaAccionistasLoteUno) {
							if(element!=null){
									FmatfTFormatoUnicoMoral fmatfTFormatoUnicoMoral = (FmatfTFormatoUnicoMoral)siafaManejador.findUniqueByProperties(FmatfTFormatoUnicoMoral.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? ",idProsOper,element.getIdPersona());
									if(fmatfTFormatoUnicoMoral == null){
										banderaValida = true;
										break;
									}
							}
						}
				}else{
					
					ConsultaAccionistasPldSqlFilter consultaAccionistasLoteDosPldSqlFilter = new ConsultaAccionistasPldSqlFilter(idProsOper,TipoCadenasRegimenMoral.SEGUNDO_LOTE.getDescripcion());
					List <SqlAccionistasPld> listaAccionistasLoteDos = (List <SqlAccionistasPld>) filterService.findBySqlFilter(consultaAccionistasLoteDosPldSqlFilter);
					if(!listaAccionistasLoteDos.isEmpty()){
						for (SqlAccionistasPld element : listaAccionistasLoteDos) {
							if(element!=null){
								if(element.getParticipacionPorcentaje() >= 25){
									FmatfTFormatoUnicoMoral fmatfTFormatoUnicoMoral = (FmatfTFormatoUnicoMoral)siafaManejador.findUniqueByProperties(FmatfTFormatoUnicoMoral.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? ",idProsOper,element.getIdPersona());
									if(fmatfTFormatoUnicoMoral == null){
										banderaValida = true;
										break;
									}
								}
							}							
						}
					}
					
					
					
				}
				
				
				
			}

			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
	/**
	 * valida la existencia de la captura de pld apertura, con respecto al minimo de lo requerido
	 * @param idProsOper
	 * @return
	 */
	private boolean validarPldApertura(Long idProsOper){
		try {
			boolean banderaValida = false;
			
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",idProsOper);

			if(SiafaConstantes.UNO_LONG.equals(vwClientesProspecto.getTp())){
				FmatfTPldApertura fmatfTPldApertura = (FmatfTPldApertura) siafaManejador.findUniqueByProperties(FmatfTPldApertura.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
				if(fmatfTPldApertura == null){
					banderaValida = true;
				}
				
			}
			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
	/**
	 * valida que se elija un seguro interno de auto con el nombre de la aseguradora en la cotizacion
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean getValidaAseguradora(Long idProsOper) throws FinanMadridException {
		boolean bandera = false;
		
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones)siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",idProsOper);

		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion)siafaManejador.findUniqueByProperties
		(VwProsVehiculoCotizacion.class, "idProsOper = ? ",idProsOper);
		
		if(vwProsVehiculoCotizacion != null) {
			if(vwProsVehiculoCotizacion.getCotizaciones() != null) {
				ResidenciaMovtosCotizacion residenciaMovtosCotizacion = (ResidenciaMovtosCotizacion)siafaManejador.findUniqueByProperties
						(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(), SiafaConstantes.TRES_LONG);
						
						if(residenciaMovtosCotizacion !=null){
							if(residenciaMovtosCotizacion.getId() !=null){
								if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios() !=null){
									if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio() !=null){
										if(prospectoOperaciones!= null){
											if(prospectoOperaciones.getNombreAseguradora()==null){
												return true;
											}
										}
									}
								}
							}
						}
			}
		}
		return bandera;
	}
	
	
	/**
	 * valida al menos 1 beneficiario en la apertura para personas fisicas
	 * @param idProsOper
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private boolean validarFisicasBeneficiarioVida(Long idProsOper){
		try {
			boolean banderaValida = false;
			
			VwClientesProspecto vwclientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",idProsOper);
			if(SiafaConstantes.UNO_LONG.equals(vwclientesProspecto.getTp())){
				List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.
				findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (19) and statusActivo = 'S' ", idProsOper);
				if(prospectoNuevoLista.isEmpty()){
					banderaValida = true;
				}
			}
			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
	
	
	/**
	 * Valida que las solicitudes fisicas tengan capturada el tipo identificacion en titulares y avales
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public boolean getValidarIdentificacion(Long idProsOper) throws FinanMadridException {
		try {
			boolean banderaValida = false;
			
		  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, 
				  "idProsOper = ? ",idProsOper);
			
		  if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
			  Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
					  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 10 " +
					  "and statusActivo = 'S' and id.idAccesorio in (1,2,3,4,343,344,345,347,348,12) and id.idPersona = ? ", idProsOper,vwClientesProspecto.getIdPersona());
			  
			  	     if(prospecto != null){
						  banderaValida = false;
					  }else{
						  return banderaValida = true;
					  }
				  
					List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
							, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
					if(!vwAvalesProspectoList.isEmpty()){
						for (VwConsultaAvales element : vwAvalesProspectoList) {
							if(element.getId().getIdPersona() != null){
								
							  Prospecto prospectoAval = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
									  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 10 " +
									  "and statusActivo = 'S' and id.idAccesorio in (1,2,3,4,343,344,345,347,348,12) and id.idPersona = ? ", 
									  idProsOper,element.getId().getIdPersona());
							  
							  	     if(prospectoAval != null){
										  banderaValida = false;
									  }else{
										  return banderaValida = true;
									  }
							}
						}
					}		  
		  }else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
			  
			  Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
					  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 10 " +
					  "and statusActivo = 'S' and id.idAccesorio in (1,2,3,4,343,344,345,347,348,12) and id.idPersona = ? ", idProsOper,vwClientesProspecto.getIdPersona());
			  
			  	     if(prospecto != null){
						  banderaValida = false;
					  }else{
						  return banderaValida = true;
					  }
				  
					List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
							, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
					if(!vwAvalesProspectoList.isEmpty()){
						for (VwConsultaAvales element : vwAvalesProspectoList) {
							if(element.getId().getIdPersona() != null){
								
							  Prospecto prospectoAval = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
									  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 10 " +
									  "and statusActivo = 'S' and id.idAccesorio in (1,2,3,4,343,344,345,347,348,12) and id.idPersona = ? ", 
									  idProsOper,element.getId().getIdPersona());
							  
							  	     if(prospectoAval != null){
										  banderaValida = false;
									  }else{
										  return banderaValida = true;
									  }
							}
						}
					}		
			  
		  }
			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * valida la captura del tipo de comprobante de domicilio para personas fisicas
	 * 
	 * @param idProsOper
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private boolean validarTipoComprobanteDomicilio(Long idProsOper){
		try {
			boolean banderaValida = false;
			
		  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, 
				  "idProsOper = ? ",idProsOper);
			
		  if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
			  Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
					  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 10 " +
					  "and statusActivo = 'S' and id.idAccesorio in (700,701,702,703,704,705,13,14) and id.idPersona = ? ", idProsOper,vwClientesProspecto.getIdPersona());
			  
			  	     if(prospecto != null){
						  banderaValida = false;
					  }else{
						  return banderaValida = true;
					  }
				  
					List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
							, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
					if(!vwAvalesProspectoList.isEmpty()){
						for (VwConsultaAvales element : vwAvalesProspectoList) {
							if(element.getId().getIdPersona() != null){
								
							  Prospecto prospectoAval = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
									  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 10 " +
									  "and statusActivo = 'S' and id.idAccesorio in (700,701,702,703,704,705) and id.idPersona = ? ", 
									  idProsOper,element.getId().getIdPersona());
							  
							  	     if(prospectoAval != null){
										  banderaValida = false;
									  }else{
										  return banderaValida = true;
									  }
							}
						}
					}		  
		  }else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
			  Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
					  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 10 " +
					  "and statusActivo = 'S' and id.idAccesorio in (700,701,702,703,704,705,13,14) and id.idPersona = ? ", idProsOper,vwClientesProspecto.getIdPersona());
			  
			  	     if(prospecto != null){
						  banderaValida = false;
					  }else{
						  return banderaValida = true;
					  }
				  
					List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
							, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
					if(!vwAvalesProspectoList.isEmpty()){
						for (VwConsultaAvales element : vwAvalesProspectoList) {
							if(element.getId().getIdPersona() != null){
								
							  Prospecto prospectoAval = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
									  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 10 " +
									  "and statusActivo = 'S' and id.idAccesorio in (700,701,702,703,704,705,13,14) and id.idPersona = ? ", 
									  idProsOper,element.getId().getIdPersona());
							  
							  	     if(prospectoAval != null){
										  banderaValida = false;
									  }else{
										  return banderaValida = true;
									  }
							}
						}
					}
		  }
			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	private String consultarVehiculoTraspado(Long idProsOper) throws FinanMadridException {
	    try {
	        FmatFtControlSubprime fmatFtControlSubprime = (FmatFtControlSubprime)
	            siafaManejador.findUniqueByProperties(
	                FmatFtControlSubprime.class,
	                "prospectoOperaciones.idProsOper = ? ",
	                idProsOper
	            );

	        if (fmatFtControlSubprime != null) {
	            String desc = fmatFtControlSubprime.getDescripcionAuto();
	            if (desc != null && desc.length() > 0) {
	                // Compatible con Java 6 y superiores
	                final String nlProp = System.getProperty("line.separator");
	                final String EOL = (nlProp != null && nlProp.length() > 0) ? nlProp : "\n";
	                return desc.replace("+", EOL);
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return "";
	}

	
	private String consultarValidacionesSubprime(Long idProsOper) throws FinanMadridException {
	    try {
	        FmatFtControlSubprime fmatFtControlSubprime = (FmatFtControlSubprime)
	            siafaManejador.findUniqueByProperties(
	                FmatFtControlSubprime.class,
	                "prospectoOperaciones.idProsOper = ? ",
	                idProsOper
	            );

	        if (fmatFtControlSubprime != null) {
	            String desc = fmatFtControlSubprime.getDescripcionFaltantes();
	            if (desc != null && desc.length() > 0) {
	                // Compatible con JRE 5/6/7/8
	                final String nlProp = System.getProperty("line.separator");
	                final String EOL = (nlProp != null && nlProp.length() > 0) ? nlProp : "\n";
	                return desc.replace("+", EOL);
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return "";
	}
	
	private String consultarTipoPlanTarifario(Long idProsOper)throws FinanMadridException{
		try {
			
			String condiciones = "";
				FmatFtControlSubprime fmatFtControlSubprime = (FmatFtControlSubprime) siafaManejador.findUniqueByProperties(FmatFtControlSubprime.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
				if(fmatFtControlSubprime != null) {
					if(fmatFtControlSubprime.getCatTarifas() != null) {
						if(fmatFtControlSubprime.getCatTarifas().getCveTarifa() != null) {
							
							CatTarifas catTarifas = (CatTarifas) siafaManejador.findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", fmatFtControlSubprime.getCatTarifas().getCveTarifa());
							if(catTarifas != null) {
								if(catTarifas.getNombre()!= null) {
									
									@SuppressWarnings("unchecked")
									List<CondicionesTarifa> condicionesTarifa = (List<CondicionesTarifa>) siafaManejador.findByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa  = ? order by idCondicion desc ",fmatFtControlSubprime.getCatTarifas().getCveTarifa());
									if(!condicionesTarifa.isEmpty()) {
										for (CondicionesTarifa element : condicionesTarifa) {
											if(condicionesTarifa != null) {
												condiciones = "Plan: "+catTarifas.getNombre()+" plazos ("+element.getPlazoInicial()+","+element.getPlazoFinal()+")"+" tasa base "+element.getTasaBase()+" comision apertura "+element.getComisionApertura()+" ; ";
											
												if(fmatFtControlSubprime.getDescripcionCotizacion() != null) {
													condiciones = condiciones + fmatFtControlSubprime.getDescripcionCotizacion();
												}
												break;
											}
										}
									}
									

								}
							}
							return condiciones;
						}
					}
				}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}
}