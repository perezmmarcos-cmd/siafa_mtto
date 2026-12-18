package finanmadrid.dominio.servicios;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.fmm.logger.RegistroTiempos;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.logger.impl.ProcesosLog;
import org.fmm.sc.ws.WebServiceSClient;
import org.tempuri.murguia.AutosConsultaPoliza;
import org.tempuri.murguia.AutosConsultaPolizaResponse;
import org.tempuri.murguia.AutosCotizaSeguro;
import org.tempuri.murguia.AutosCotizaSeguroResponse;
import org.tempuri.murguia.AutosEmisionSeguro;
import org.tempuri.murguia.AutosEmisionSeguroResponse;
import org.tempuri.murguia.CotizacionRespuesta;
import org.tempuri.murguia.Nacionalidad;
import org.tempuri.murguia.ReciboDesglose;
import org.tempuri.murguia.TipoPersona;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import finanmadrid.beans.activacion.EmisionDatosBean;
import finanmadrid.beans.solicitud.MultiCotizacionMurguiaBean;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService;
import finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService;
import finanmadrid.dominio.apertura.cotizador.MultiCotizadorService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.operacionesFinanmadrid.VehiculosService;
import finanmadrid.dominio.seguros.ConstantesSeguros;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoTrazaSeguros;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.solicitud.DatosUnidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBroker;
import finanmadrid.persistencia.pojo.FmatFTCatUsosBroker;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.SqlComplementoMurguia;
import finanmadrid.persistencia.pojo.SqlDatosOperacionDomicilio;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.security.CadenaB64;
import hildebrando.framework.util.StringUtils;
public class MultiCotizadorWsMurguiaManejador extends SiafaManejador implements MultiCotizadorWsMurguiaService{
	private Log log = LogFactory.getInstance(MultiCotizadorWsMurguiaManejador.class);
	
	private MultiCotizadorMurguiaService multiCotizadorMurguiaManejador;
	private EmisionCotizadorService emisionCotizadorManejador; 
	private MultiCotizadorService multiCotizadorManejador;
	private DatosUnidadService datosUnidadManejador; 
	private VehiculosService vehiculosManejador;
	private ServerClientLocator serverClientLocator;
	private DomiciliosService domiciliosManejador;
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.MultiCotizadorWsMurguiaService#consumirEmision(java.lang.Long, java.lang.String)
	 */
	public EmisionDatosBean consumirEmision(Long idProsOper, String fechaFirma)throws FinanMadridException, ValidationException{
		try {
			EmisionDatosBean emisionDatosBean = new EmisionDatosBean();
			String  domicilio = "";
			String  numeroExterior = " ";
			//String  numeroInterior = " ";
			String  colonia = "";
			String  cp = "";
			String  cveEstado = "";
			String  entidad = "";
			emisionDatosBean.setSolicitud(idProsOper);
			boolean personaFisica=false;
			
			
			for (SqlDatosOperacionDomicilio element : multiCotizadorManejador.obtenerDatosProspectoDomicilio(idProsOper)) {
				domicilio = element.getCalle();
				numeroExterior = element.getNumeroExt();
				if(element.getNumeroInt() != null){
				}
				colonia = element.getIdAsentaCpcons();
				cp = element.getCp();
				entidad = element.getCiudad();
				
				CatEstados catEstados = (CatEstados) findUniqueByProperties(CatEstados.class, "descripcion = ? ", element.getEstado());
				if(catEstados!=null){
					cveEstado = catEstados.getCveEstado().toString();
				}
			}
			
			String telefono = "5555555555";
			for(Telefonos reg : multiCotizadorManejador.obtenerTelefonoTitularCasaOficina(idProsOper)){
				
				reg.setLada(StringUtils.replaceString(reg.getLada()," ",""));;
				telefono = reg.getLada()==null?"":reg.getLada()
						+ (reg.getTelefono()==null?"":reg.getTelefono());
						//+ (reg.getExtension()==null?"":reg.getExtension());
				System.out.println("Tel:"+telefono);
			}
			String genero = " ";
			
			if(new Long(1L).equals(emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getTp())){
				Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", idProsOper);
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
				personaFisica= true;
				genero = prospectosFisicos.getSexo();
			}
			
			String paterno = (emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getPaterno()==null?" ":emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getPaterno());
			String materno = (emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getMaterno()==null?" ":emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getMaterno());
			String nombre = emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getNombre()==null?" ":emisionCotizadorManejador.obtenerDatosPersona(idProsOper).getNombre();
			

			 SqlComplementoMurguia datosComp = new SqlComplementoMurguia();
			
			datosComp= multiCotizadorMurguiaManejador.obtenerComplementoDatosGenerales(idProsOper);
			System.out.println("Datos Coplementarios:" + datosComp.toString());
			AutosEmisionSeguro emite = new AutosEmisionSeguro();
			
			
			emite.setCotizacionID(new Integer(emisionCotizadorManejador.obtenerIdCotizacion(idProsOper).toString()));
			emite.setPaterno(paterno);//opcional
			emite.setMaterno(materno);
			emite.setPrimerNombre(nombre);
			emite.setSegundoNombre(" ");
			
			String rfc = "";
			String homoclave="";
			String rfcComp=emisionCotizadorManejador.obtenerRfc(idProsOper);
			if(rfcComp!=null){
				if(personaFisica)
					rfc = rfcComp.substring(0, 10);
				else
					rfc = rfcComp.substring(0, 9);
				homoclave = rfcComp.substring(rfcComp.length()-3);
			}
				
			emite.setRFC(rfc);
			
			emite.setHomoclave(homoclave);
			emite.setTipoDireccion("Envio");
			emite.setEstado(cveEstado);
			emite.setCp(cp);
			emite.setPoblacion(entidad);
			emite.setColonia(colonia);
			emite.setCalle(domicilio);
			emite.setNoExt(numeroExterior);
			emite.setNoInt(" ");
			emite.setTelefono(telefono);
			emite.setGenero(genero);
			emite.setCelular(datosComp.getTelefonoCelular()==null?"":datosComp.getTelefonoCelular());//falta
			emite.setEMail(datosComp.getCorreo()==null?"":datosComp.getCorreo());//falta

			String motor = " ";
			String serie = " ";
			if(emisionCotizadorManejador.obtenerVehiculo(idProsOper).getNumMotor() != null ){
				motor = emisionCotizadorManejador.obtenerVehiculo(idProsOper).getNumMotor();
			}
			if(multiCotizadorManejador.obtenerDatosVehiculo(idProsOper).getSerie() !=null ){
				serie = multiCotizadorManejador.obtenerDatosVehiculo(idProsOper).getSerie();
			}
			
			if(multiCotizadorManejador.obtenerDatosVehiculo(idProsOper).getPlacas() !=null ){
				emite.setPlacas(multiCotizadorManejador.obtenerDatosVehiculo(idProsOper).getPlacas());;
			}
			else 
				emite.setPlacas(" ");
			
			emite.setNumeroMotor(motor);
			emite.setNumeroSerie(serie);
			
			emite.setNumeroSolicitud(idProsOper+"");
			
			
			String cadenaEntrada = "";
			String cadenaSalida = "";
			String cadenaSalidaComplemento = "";
			
			log.info("ENTRADA_MURGUIA_EMISION",ProcesosLog.IMPRIMIR_XML);
						
			log.info("usuario:"+emite.getUsuario()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("clave:"+emite.getClave()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("CotizacionID:"+emite.getCotizacionID()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("paterno:"+emite.getPaterno()+"",ProcesosLog.IMPRIMIR_XML);			
			log.info("materno:"+emite.getMaterno()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("nombre:"+emite.getPrimerNombre()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Primer nombre:"+emite.getPrimerNombre()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Segundo nombre:"+emite.getSegundoNombre()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("rfc:"+emite.getRFC()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("homoclave:"+emite.getHomoclave()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("tipoDireccion:"+emite.getTipoDireccion()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("estado:"+emite.getEstado()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("cp:"+emite.getCp()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("poblacion:"+emite.getPoblacion()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("colonia:"+emite.getColonia()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("calle:"+emite.getCalle()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("noExt:"+emite.getNoExt()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("noInt:"+emite.getNoInt()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("telefono:"+emite.getTelefono()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("genero:"+emite.getGenero()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("celular:"+emite.getCelular()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("email:"+emite.getEMail()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("motor:"+emite.getNumeroMotor()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("serie:"+emite.getNumeroSerie()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("placas:"+emite.getPlacas()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("solicitud:"+emite.getNumeroSolicitud()+"",ProcesosLog.IMPRIMIR_XML);
			

			//nuevos campos 
//			log.info(":"+ +"",ProcesosLog.IMPRIMIR_XML);
			if("FISICA".equals(datosComp.getTipoPersona()))
				emite.setTipoPersona( TipoPersona.FISICA);
			else
				emite.setTipoPersona(TipoPersona.MORAL);
			 
			SimpleDateFormat fecha = new SimpleDateFormat("dd/MM/yyyy"); ;
			emite.setFechaNacimiento(fecha.format(datosComp.getFechaNacimiento()));
						
			
			emite.setCurp(datosComp.getCurp()==null?"":datosComp.getCurp());
			
			if(!personaFisica){
				emite.setNacionalidad(Nacionalidad.MEXICANO);
			}else{
				if("MEXICANO".equals(datosComp.getNacionalidad()))
					emite.setNacionalidad(Nacionalidad.MEXICANO);
				else
					emite.setNacionalidad(Nacionalidad.EXTRANJERO);				
			}
			
			emite.setPaisNacimiento((datosComp.getPaisNacimiento()==null)?0:datosComp.getPaisNacimiento().intValue());
			
			emite.setProfesion(datosComp.getProfesionId()==null?0:datosComp.getProfesionId().intValue());
			
			
			emite.setGiro(datosComp.getGiroId()==null?0:datosComp.getGiroId().intValue());
						
			if(personaFisica)
				emite.setOcupacion(datosComp.getOcupacionId()==null?0:datosComp.getOcupacionId().intValue());//para moral es opcional
					
			emite.setSegundoeMail(datosComp.getSegundoeMail()==null?"":datosComp.getSegundoeMail());//opcional
				
			emite.setRegimenFiscal(datosComp.getRegimenFiscal()==null?0:datosComp.getRegimenFiscal().intValue());
			
			if("NO".equals(datosComp.getTrabajoGobiernoAsegurado())){
				emite.setDescripcionCargoGobiernoAsegurado("");
				emite.setTrabajoGobiernoAsegurado(false);//Asegurado trabajo en gobierno, persona fisica obligatoria
			}else{
				emite.setTrabajoGobiernoAsegurado(true);//Asegurado trabajo en gobierno, persona fisica obligatoria
				emite.setDescripcionCargoGobiernoAsegurado(datosComp.getDescripcionCargoGobiernoAsegurado()==null?"":datosComp.getDescripcionCargoGobiernoAsegurado());//obligatorio sSi TrabajoGobiernoAsegurado es True
			}
			
			if(!personaFisica){
				emite.setRegimenCapital(datosComp.getRegimenCapital()==null?0:datosComp.getRegimenCapital().intValue());//para fisica es opcional
				
				emite.setTipoDomicilioExtrangero(0);
				emite.setDomicilioExtranjero("");
				
				emite.setActoObjetoSocial(datosComp.getActoObjetoSocial()==null?"":datosComp.getActoObjetoSocial());//obligatorio persona moral}
				emite.setApoderadoLegal(datosComp.getApoderadoLegal()==null?"":datosComp.getApoderadoLegal());
				emite.setApoderadoLegalRFC(datosComp.getApoderadoLegalRfc()==null?"":datosComp.getApoderadoLegalRfc());
				
				if("MEXICANO".equals(datosComp.getNacionalidadAdministrador()))
					emite.setNacionalidadAdministrador(Nacionalidad.MEXICANO);
				else
					emite.setNacionalidadAdministrador(Nacionalidad.EXTRANJERO);//obligatorio moral
				
				emite.setPaisNacimientoAdministrador(datosComp.getPaisNacimientoAdministrador()==null?0:datosComp.getPaisNacimientoAdministrador().intValue());//obligatorio moral
				SimpleDateFormat fechaApoderado = new SimpleDateFormat("dd/MM/yyyy"); ;
				emite.setFechaNacimientoApoderado(fechaApoderado.format(datosComp.getFechaNacimientoApoderado()));//obligatorio moral
				
				emite.setFolioMercantil(datosComp.getFolioMercantil()==null?"":datosComp.getFolioMercantil());//obligatorio moral
				
				emite.setRazonSocialCorta(datosComp.getRazonSocialCorta());//obligatorio moral

				
				emite.setTipoIdentificacion(datosComp.getTipoIdentificacionId()==null?0:datosComp.getTipoIdentificacionId().intValue());
			}else{
				if(!"MEXICANO".equals(datosComp.getNacionalidad())){
					emite.setTipoDomicilioExtrangero(datosComp.getTipoDomicilioExtranjero()==null?1:datosComp.getTipoDomicilioExtranjero().intValue());//Si nacionalidad es EXTRANJERO Catalogo de tipo domicilio CIB
					emite.setDomicilioExtranjero(datosComp.getDomicilioExtranjero()==null?"RESIDENCIA":datosComp.getDomicilioExtranjero());//Si nacionalidad es EXTRANJERO Catalogo de tipo domicilio CIB	
				}else{
					emite.setTipoDomicilioExtrangero(0);
					emite.setDomicilioExtranjero("");
				}
				
				emite.setActoObjetoSocial("");
				emite.setApoderadoLegal("");
				emite.setApoderadoLegalRFC("");
				emite.setNacionalidadAdministrador(Nacionalidad.MEXICANO);
				
				emite.setPaisNacimientoAdministrador(0);
				emite.setFechaNacimientoApoderado("");
				emite.setFolioMercantil("");
				emite.setRazonSocialCorta("");
				
				if(!"MEXICANO".equals(datosComp.getNacionalidad()))
					emite.setTipoIdentificacion(1);
				else
					emite.setTipoIdentificacion(datosComp.getTipoIdentificacionId()==null?0:datosComp.getTipoIdentificacionId().intValue());
			}
			emite.setNumeroIdentificacion(datosComp.getNumeroIdentificacion()==null?"":datosComp.getNumeroIdentificacion());
			
			if(datosComp.getUsoCfdi()!=null){
				emite.setUsoCFDI(new Integer(datosComp.getUsoCfdi()==null?"0":datosComp.getUsoCfdi()).intValue());
			}
			log.info("Tipo persona:"+emite.getTipoPersona() +"",ProcesosLog.IMPRIMIR_XML);
			log.info("Fecha de nacimiento:"+emite.getFechaNacimiento() +"",ProcesosLog.IMPRIMIR_XML);
			log.info("CURP:"+emite.getCurp() +"",ProcesosLog.IMPRIMIR_XML);
			log.info("Nacionalidad:"+emite.getNacionalidad() +"",ProcesosLog.IMPRIMIR_XML);
			log.info("Pais nacimiento:" +	emite.getPaisNacimiento()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Profesion:" +	emite.getProfesion() +"",ProcesosLog.IMPRIMIR_XML);
			log.info("Giro:"+emite.getGiro() +"",ProcesosLog.IMPRIMIR_XML);			
			log.info("Ocupacion:"+emite.getOcupacion() +"",ProcesosLog.IMPRIMIR_XML);	
			log.info("Segundo email:" +emite.getSegundoeMail()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Regimen fiscal:"+emite.getRegimenFiscal() +"",ProcesosLog.IMPRIMIR_XML);
			log.info("Regimen capital:"+emite.getRegimenCapital() +"",ProcesosLog.IMPRIMIR_XML);
			log.info("Tipo identificacion:"+emite.getTipoIdentificacion()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Numero identificacion:"+emite.getNumeroIdentificacion()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Tipo domicilio extranj:"+emite.getTipoDomicilioExtrangero()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Domicilio extranj:"+emite.getDomicilioExtranjero()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Trabajo gobierno asegurado:" +emite.isTrabajoGobiernoAsegurado() +"",ProcesosLog.IMPRIMIR_XML);
			log.info("Descripcion trabajo gobierno:" +emite.getDescripcionCargoGobiernoAsegurado() +"",ProcesosLog.IMPRIMIR_XML);
			log.info("Acto Objeto Social:" +emite.getActoObjetoSocial() +"",ProcesosLog.IMPRIMIR_XML);
			
			log.info("Apoderado legal:"+emite.getApoderadoLegal()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Apoderado legal RFC:"+emite.getApoderadoLegalRFC()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Nacionalidad administrador:"+emite.getNacionalidadAdministrador()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Pais nac. administrador:"+emite.getPaisNacimientoAdministrador()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Fecha nac. apoderado:"+emite.getFechaNacimientoApoderado()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Folio mercantil:"+emite.getFolioMercantil()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Razon social corta:"+emite.getRazonSocialCorta()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("Uso CFDI:"+emite.getUsoCFDI()+"",ProcesosLog.IMPRIMIR_XML);
			
			CatParametros catParametrosA = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ",ConstantesSeguros.SWITCH_REGISTRO_TRAZAS_SEGUROS);
			if("ACTIVO".equals(catParametrosA.getValor())){
					
			cadenaEntrada = "CotizacionID:"+emite.getCotizacionID()+"paterno:"+emite.getPaterno()+"materno:"+emite.getMaterno()+"nombre:"+emite.getPrimerNombre()+"Segundo nombre:"+emite.getSegundoNombre()+
					"rfc:"+emite.getRFC()+"homoclave:"+emite.getHomoclave()+"tipoDireccion:"+emite.getTipoDireccion()+"estado:"+emite.getEstado()+"cp:"+emite.getCp()+"cp:"+emite.getCp()+"poblacion:"+emite.getPoblacion()+
					"colonia:"+emite.getColonia()+"calle:"+emite.getCalle()+"noExt:"+emite.getNoExt()+"noInt:"+emite.getNoInt()+"telefono:"+emite.getTelefono()+"genero:"+emite.getGenero()+"celular:"+emite.getCelular()+
					"email:"+emite.getEMail()+"motor:"+emite.getNumeroMotor()+"serie:"+emite.getNumeroSerie()+"placas:"+emite.getPlacas()+"solicitud:"+emite.getNumeroSolicitud()+
					"Tipo persona:"+emite.getTipoPersona() +"Fecha de nacimiento:"+emite.getFechaNacimiento() +"CURP:"+emite.getCurp() +"Nacionalidad:"+emite.getNacionalidad() +"Pais nacimiento:" +"Profesion:" +	emite.getProfesion() +
					"Giro:"+emite.getGiro() +"Ocupacion:"+emite.getOcupacion() +"Segundo email:" +emite.getSegundoeMail()+"Regimen fiscal:"+emite.getRegimenFiscal() +"Regimen capital:"+emite.getRegimenCapital() +
					"Tipo identificacion:"+emite.getTipoIdentificacion()+"Numero identificacion:"+emite.getNumeroIdentificacion()+"Tipo domicilio extranj:"+emite.getTipoDomicilioExtrangero()+"Domicilio extranj:"+emite.getDomicilioExtranjero()+
					"Trabajo gobierno asegurado:" +emite.isTrabajoGobiernoAsegurado() +"Descripcion trabajo gobierno:" +emite.getDescripcionCargoGobiernoAsegurado() +"Acto Objeto Social:" +emite.getActoObjetoSocial() +
					"Apoderado legal:"+emite.getApoderadoLegal()+"Apoderado legal RFC:"+emite.getApoderadoLegalRFC()+"Nacionalidad administrador:"+emite.getNacionalidadAdministrador()+"Pais nac. administrador:"+emite.getPaisNacimientoAdministrador()+
					//"Fecha nac. apoderado:"+emite.getFechaNacimientoApoderado()+"Folio mercantil:"+emite.getFolioMercantil()+"Razon social corta:"+emite.getRazonSocialCorta()
					"Uso CFDI:"+emite.getUsoCFDI();
				
					if(cadenaEntrada.length() >= 800) {
						cadenaEntrada = cadenaEntrada.substring(0,799);
					}
				
					multiCotizadorMurguiaManejador.guardarTrazaSeguros(idProsOper, cadenaEntrada, cadenaSalida,cadenaSalidaComplemento, TipoTrazaSeguros.EMISION.getId(), 2686L, TipoBroker.MURGUIA.getId());
			
			}
			
			RegistroTiempos tiempo = new RegistroTiempos("IMPRESION_MURGUIA","WS");
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.MURGUIA);
			
			AutosEmisionSeguroResponse emiteXMLResponse =new AutosEmisionSeguroResponse(); 
			
			//METODO_WS_MURGUIA
			String metodoActivo =multiCotizadorMurguiaManejador.obtenerMetodoWSMurguiaProd();
			if("ACTIVO".equals(metodoActivo) ) {
				CadenaB64 cadena = new CadenaB64();
			    emite.setUsuario(webServiceClient.getAccesoServidor().getUsername());
				emite.setClave(cadena.descifra(webServiceClient.getAccesoServidor().getPassword()));
			     emiteXMLResponse = (AutosEmisionSeguroResponse) 
			    		webServiceClient.invocarServicioMurguiaEmi(WSActions.MURGUIA_EMISION_SEGURO.getSoapAction(), emite);
				
			}else {
				emite.setUsuario(multiCotizadorMurguiaManejador.obtenerUsuarioAutenticacionMurguia());
				emite.setClave(multiCotizadorMurguiaManejador.obtenerClaveMurguia());
				 emiteXMLResponse = (AutosEmisionSeguroResponse) webServiceClient.invocarServicio(WSActions.MURGUIA_EMISION_SEGURO.getSoapAction(), emite, AutosEmisionSeguroResponse.class);	
				
			}
//			AutosEmisionSeguroResponse emiteXMLResponse = (AutosEmisionSeguroResponse) webServiceClient.invocarServicioMurguiaEmi(WSActions.MURGUIA_EMISION_SEGURO.getSoapAction(), emite);
			tiempo.imprimirConTiempos();
 
//			if("La cotización ya ha sido emitida".equals(emiteXMLResponse.getAutosEmisionSeguroResult().getExceptionMessage())){
//				consultarReImpresionMurguia(idProsOper, multiCotizadorManejador.obtenerDatosVehiculo(idProsOper).getSerie());
//			}
			
			if(!"".equals(emiteXMLResponse.getAutosEmisionSeguroResult().getExceptionMessage())){
		    	Logger.log(Logger.INFO, getClass().getName() + " ERROR: " +emiteXMLResponse.getAutosEmisionSeguroResult().getExceptionMessage() + " solicitud: "+idProsOper);
				throw new ValidationException("error.validacion","ERROR,"+emiteXMLResponse.getAutosEmisionSeguroResult().getExceptionMessage(), "");
			}
			
			String poliza = emiteXMLResponse.getAutosEmisionSeguroResult().getDocumento();
			
			ArrayList<String> listaUrl = (ArrayList<String>)emiteXMLResponse.getAutosEmisionSeguroResult().getListaDocumentos().getString();
				
			EmisionDatosBean bean = new EmisionDatosBean();
			bean.setPolizaAuto(poliza);
			for (String string : listaUrl) {
				bean.setUrlPolizaAuto(string);
				break;
			}
			log.info("SALIDA_MURGUIA_EMISION",ProcesosLog.IMPRIMIR_XML);
			log.info(bean.getPolizaAuto(),ProcesosLog.IMPRIMIR_XML);
			log.info(bean.getUrlPolizaAuto(),ProcesosLog.IMPRIMIR_XML);
			
			
		    return bean;
		} 
		catch (ValidationException e) {
			throw e;
		}
		catch (Exception e) {	
			throw new FinanMadridException(e, "error.general", "Error en consumirEmision.");
		}
	}
  
	  
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.MultiCotizadorWsMurguiaService#consultarMultiCotizacionMurguia(java.lang.Long, java.lang.Integer, java.lang.Double, java.lang.String, java.lang.Double, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	public List<MultiCotizacionMurguiaBean> guardarMultiCotizacionMurguia(Long idProsOper, Integer plazo, 
			Double valorVehiculo, String ivaCotiza, 
			String tipoSeguro, Long aniosRenovacionAnticipada)throws FinanMadridException, ValidationException{
		try {
			
			Vehiculos vehiculo = datosUnidadManejador.consultaInfVehiculo(idProsOper);
			FmatFTCatUsosBroker uso  =vehiculosManejador.consultarUso(vehiculo.getCveUsoVehiculo()
					,vehiculo.getCatModelos().getId().getCatTiposRamo().getCveRamo()		
					,vehiculo.getCatTipoVehiculo().getCveTipoVehiculo(),4L
			);
			
			Domicilios domicilio = domiciliosManejador.consultarDomicilioActualTitular(idProsOper);
			
			List <CatMarcas >marcaMazda = new ArrayList<CatMarcas>();
			
			marcaMazda = (List<CatMarcas>) findByWhere("descripcion='MAZDA'", CatMarcas.class);
			Long cveMarca = null;
			for(CatMarcas marca : marcaMazda){
				cveMarca  = marca.getCveMarca();
			}
			
			FmatFTCatModeloBroker modeloBroker = vehiculosManejador.consultarModeloBroker(
													vehiculo.getCatModelos().getId().getCveModelo(), 
													vehiculo.getCatModelos().getId().getAnio());
					
			
			Integer idTipoUnidad 	= uso.getId().getIdTipoUnidad().intValue();
			Integer idUso 			= uso.getId().getIdUso().intValue();
			
//			Long modelo 		= vehiculo.getCatModelos().getId().getAnio();
			Integer ramo           = vehiculo.getCatModelos().getId().getCatTiposRamo().getCveRamo().intValue();
			String  claveVehiculo 	= modeloBroker.getIdDescripcion();
			
			Integer usado = 0;
			AutosCotizaSeguro cotiza = new AutosCotizaSeguro();
			
			if("S".equals(vehiculo.getUsado())){//usado
                usado = Integer.parseInt(multiCotizadorManejador.obtenerIdClienteSemiNuevo());
                
                cotiza.setDanoMaterial(5);
                cotiza.setRoboTotal(10);
			}else if("N".equals(vehiculo.getUsado())){//nuevo
                usado = Integer.parseInt(multiCotizadorManejador.obtenerIdClienteNuevo());
                
                //Valida si es Mazda, aplica otra regla
                if(cveMarca.equals( modeloBroker.getId().getCatModelos().getId().getCatMarcas().getCveMarca()) && idUso.equals(1)){
                      cotiza.setDanoMaterial(7);//falta validar
                      cotiza.setRoboTotal(10);
                }else if(idUso.equals(13)){
                    cotiza.setDanoMaterial(10);
                    cotiza.setRoboTotal(20);
                }else {
                    cotiza.setDanoMaterial(5);
                    cotiza.setRoboTotal(10);                	
                }
          }
			

			cotiza.setClaveVehiculo(claveVehiculo.toString());
			cotiza.setCodigoPostal(domicilio.getCp());
			
			
			CatParametros catParametros2 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SEGURO_ANUAL_MULTIANUAL);
			if("ACTIVO".equals(catParametros2.getValor())){
			
				if("MULTIANUAL".equals(tipoSeguro)){
					cotiza.setFormaPago("Contado");
				}else if("ANUAL".equals(tipoSeguro)){
					cotiza.setFormaPago("Anual");
				}else if("ANUAL_NIVELADO".equals(tipoSeguro)){
					cotiza.setFormaPago("Anual");
				}
				
			}else{
				cotiza.setFormaPago("Anual");
			}
			
			
			if(plazo <=12){
				plazo = 12;
				cotiza.setFormaPago("Contado");
			}
			else
				if(plazo <=24) plazo =24;
				else
					if(plazo <=36) plazo =36;
					else
						if(plazo <=48) plazo =48;
						else
							if(plazo <=60) plazo = 60;
			
			cotiza.setPlazoPago(plazo);
			
			cotiza.setTipoSumaAsegurada("ValorFactura");
			cotiza.setValorFactura(valorVehiculo);
			cotiza.setRamo(ramo);		
			cotiza.setTipoVehiculo(idTipoUnidad);
			cotiza.setUso(idUso);			
			cotiza.setEstatusVehiculo(usado);
			cotiza.setNumeroSolicitud(idProsOper.toString());
			
			
			String cadenaEntrada = "";
			String cadenaSalida = "";
			String cadenaSalidaComplemento = "";

			
			log.info("TRAZA_COTIZA_MURGUIA_ENTRADA",ProcesosLog.IMPRIMIR_XML);
			log.info("clave:"+cotiza.getClave()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("claveVehiculo:"+cotiza.getClaveVehiculo()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("cp:"+cotiza.getCodigoPostal()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("danioMaterial:"+cotiza.getDanoMaterial()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("estatusVehiculo:"+cotiza.getEstatusVehiculo()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("formaPago:"+cotiza.getFormaPago()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("solicitud:"+cotiza.getNumeroSolicitud()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("plazo:"+cotiza.getPlazoPago()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("ramo:"+cotiza.getRamo()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("roboTotal:"+cotiza.getRoboTotal()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("tipoSumaAsegurada:"+cotiza.getTipoSumaAsegurada()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("tipoVehiculo:"+cotiza.getTipoVehiculo()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("uso:"+cotiza.getUso()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("usuario:"+cotiza.getUsuario()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("valorFactura:"+cotiza.getValorFactura()+"",ProcesosLog.IMPRIMIR_XML);
			
			CatParametros catParametrosA = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ",ConstantesSeguros.SWITCH_REGISTRO_TRAZAS_SEGUROS);
			if("ACTIVO".equals(catParametrosA.getValor())){
				cadenaEntrada = "clave: "+cotiza.getClave()+" claveVehiculo: "+cotiza.getClaveVehiculo()+" cp: "+cotiza.getCodigoPostal()
				+" danioMaterial: "+cotiza.getDanoMaterial()+" estatusVehiculo: "+cotiza.getEstatusVehiculo()+" formaPago: "+cotiza.getFormaPago()
				+" solicitud: "+cotiza.getNumeroSolicitud()+" plazo: "+cotiza.getPlazoPago()+" ramo: "+cotiza.getRamo()+" roboTotal: "+cotiza.getRoboTotal()
				+" tipoSumaAsegurada: "+cotiza.getTipoSumaAsegurada()+" tipoVehiculo: "+cotiza.getTipoVehiculo()+" uso: "+cotiza.getUso()
				+" usuario: "+cotiza.getUsuario()+" valorFactura: "+cotiza.getValorFactura();
			}
			
			
			RegistroTiempos tiempo = new RegistroTiempos("COTIZACION_MURGUIA","WS");
			
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.MURGUIA);
			AutosCotizaSeguroResponse cotizaXMLResponse =null;
			List <CotizacionRespuesta> resultadoList =new ArrayList<CotizacionRespuesta>() ;
			
			//METODO_WS_MURGUIA
			String metodoActivo =multiCotizadorMurguiaManejador.obtenerMetodoWSMurguiaProd();
			if("ACTIVO".equals(metodoActivo) ) {
				CadenaB64 cadena = new CadenaB64();
				String password =cadena.descifra((webServiceClient.getAccesoServidor().getPassword()==null?"":webServiceClient.getAccesoServidor().getPassword()));
				
				cotiza.setUsuario((webServiceClient.getAccesoServidor().getUsername()==null?"":webServiceClient.getAccesoServidor().getUsername()));
				cotiza.setClave(password);
			    
				System.out.println("NUEVO METODO WS");
				resultadoList = webServiceClient.invocarServicioMurguiaCot(WSActions.MURGUIA_COTIZA_SEGURO.getSoapAction(), cotiza);
				
			}else {
				cotiza.setUsuario(multiCotizadorMurguiaManejador.obtenerUsuarioAutenticacionMurguia());
				cotiza.setClave(multiCotizadorMurguiaManejador.obtenerClaveMurguia());
//				cotiza.setUsuario("CISE00001");
//				cotiza.setClave("ciseguros01");
				
				 cotizaXMLResponse = (AutosCotizaSeguroResponse) webServiceClient.invocarServicio(WSActions.MURGUIA_COTIZA_SEGURO.getSoapAction(), cotiza, AutosCotizaSeguroResponse.class);
				 
				 resultadoList=	cotizaXMLResponse.getAutosCotizaSeguroResult().getCotizacionRespuesta();
			}
			tiempo.imprimirConTiempos();
			
			List<MultiCotizacionMurguiaBean> list = new ArrayList<MultiCotizacionMurguiaBean>();
			System.out.println("TIPO COTIZACION:" +tipoSeguro);
			System.out.println("SALIDA_WS_COTIZA_MURGUIA_SALIDA");
			if(resultadoList.size()!=0) {
					for(CotizacionRespuesta element : resultadoList){
			    
					System.out.println((element.getNumeroSolicitud() != null ? "numeroSolicitud="+ element.getNumeroSolicitud() + ", " : ""));
					System.out.println((element.getCompaniaID() != null ? "companiaID=" + element.getCompaniaID() + ", " : ""));
					System.out.println((element.getCompaniaNombre() != null ? "companiaNombre=" + element.getCompaniaNombre()+ ", " : ""));
					System.out.println("CotizacionID: "+element.getCotizacionID());
					System.out.println("ExceptionMessage: "+(element.getExceptionMessage() != null ? "exceptionMessage="
							+ element.getExceptionMessage()  + ", " : ""));
					System.out.println("NumeroRecibos: "+element.getNumeroRecibos());
					System.out.println("NumeroRecibosSubsecuentes: "+element.getNumeroRecibosSubsecuentes());
					System.out.println((element.getPlan() != null ? "plan=" + element.getPlan() + ", " : ""));
					System.out.println("Prima Neta TOTAL: "+element.getPrimaNeta()  );
					System.out.println("IVA TOTAL: "+element.getIVA());
					System.out.println("derecho de poliza TOTAL: "+element.getDerechoPoliza());
					System.out.println("recargos TOTAL: "+element.getRecargos());
					
					System.out.println("PrimaTotal: "+element.getPrimaTotal());
					
					System.out.println((element.getPrimerRecibo() != null ? "primerRecibo.primatotal=" + element.getPrimerRecibo().getPrimaTotal() + ", ": ""));
					System.out.println((element.getRecibosSubsecuentes() != null ? "recibosSubsecuentes.primatotal="+ element.getRecibosSubsecuentes().getPrimaTotal() + ", " : ""));
					
					
					MultiCotizacionMurguiaBean bean = new MultiCotizacionMurguiaBean ();
					bean.setExceptionMessage(element.getExceptionMessage());
					bean.setPlan(element.getPlan());
					if("MULTIANUAL".equals(tipoSeguro)){
						System.out.println("DETALLE RECIBO 1:");
						System.out.println("Prima Neta: "+element.getPrimaNeta()  );
						System.out.println("IVA: "+element.getIVA());
						System.out.println("derecho de poliza: "+element.getDerechoPoliza());
						System.out.println("recargos: "+element.getRecargos());
						System.out.println("prima total : "+element.getPrimaTotal());
						
						bean.setPrimaNeta(element.getPrimaNeta() );
						bean.setIva(element.getIVA());
						bean.setDerechoPoliza(element.getDerechoPoliza());
						bean.setRecargos(element.getRecargos());
						bean.setPrimerPago(element.getPrimaTotal());
						bean.setPrimaTotal(element.getPrimaTotal());
					}else if("ANUAL".equals(tipoSeguro)){
	//					if("".equals(element.getExceptionMessage())){
							if(element.getPrimerRecibo()!=null){
								ReciboDesglose detalle = element.getPrimerRecibo();
								
								System.out.println("DETALLE RECIBO 1:");
								System.out.println("Prima Neta: "+detalle.getPrimaNeta()  );
								System.out.println("IVA: "+detalle.getIVA());
								System.out.println("derecho de poliza: "+detalle.getDerechoPoliza());
								System.out.println("recargos: "+detalle.getRecargos());
								System.out.println("prima total : "+detalle.getPrimaTotal());
								
								if(aniosRenovacionAnticipada != null) {
									
									ReciboDesglose subsecuentes = element.getRecibosSubsecuentes();
									
									double primaNetaSubsecuentes =subsecuentes.getPrimaNeta();
									double ivaSubsecuentes = subsecuentes.getIVA();
									double derechoPolizaSubsecuentes = subsecuentes.getDerechoPoliza();
									double primaTotalSubsecuentes = subsecuentes.getPrimaTotal();
									double recargosSubsecuentes = subsecuentes.getRecargos();
									
									primaNetaSubsecuentes = primaNetaSubsecuentes * aniosRenovacionAnticipada;
									ivaSubsecuentes = ivaSubsecuentes * aniosRenovacionAnticipada;
									derechoPolizaSubsecuentes = derechoPolizaSubsecuentes * aniosRenovacionAnticipada;
									primaTotalSubsecuentes = primaTotalSubsecuentes * aniosRenovacionAnticipada;
									
									bean.setPrimaNeta(detalle.getPrimaNeta()+primaNetaSubsecuentes);
									bean.setIva(detalle.getIVA()+ivaSubsecuentes);
									bean.setDerechoPoliza(detalle.getDerechoPoliza()+derechoPolizaSubsecuentes);
									bean.setRecargos(detalle.getRecargos()+recargosSubsecuentes);
									bean.setPrimerPago(detalle.getPrimaTotal()+primaTotalSubsecuentes);
									bean.setPrimaTotal(detalle.getPrimaTotal()+primaTotalSubsecuentes);
									
								}else {
									bean.setPrimaNeta(detalle.getPrimaNeta());
									bean.setIva(detalle.getIVA());
									bean.setDerechoPoliza(detalle.getDerechoPoliza());
									bean.setRecargos(detalle.getRecargos());
									bean.setPrimerPago(detalle.getPrimaTotal());
									bean.setPrimaTotal(detalle.getPrimaTotal());
								}
								
								double monto=0.0;
								monto = (detalle.getPrimaTotal()*(element.getNumeroRecibos()));
								System.out.println("Suma en prima TOTAL: "+monto);
							}
	//					}
					}else if("ANUAL_NIVELADO".equals(tipoSeguro)){
	//					if("".equals(element.getExceptionMessage())){
						if(element.getPrimerRecibo()!=null){
							ReciboDesglose detalle = element.getPrimerRecibo();
							ReciboDesglose subsecuentes = element.getRecibosSubsecuentes();
							
							System.out.println("DETALLE RECIBO 1:");
							System.out.println("Prima Neta: "+detalle.getPrimaNeta()  );
							System.out.println("IVA: "+detalle.getIVA());
							System.out.println("derecho de poliza: "+detalle.getDerechoPoliza());
							System.out.println("recargos: "+detalle.getRecargos());
							System.out.println("prima total : "+detalle.getPrimaTotal());
							
							System.out.println("DETALLE RECIBO 2:");
							System.out.println("Prima Neta: "+subsecuentes.getPrimaNeta()  );
							System.out.println("IVA: "+subsecuentes.getIVA());
							System.out.println("derecho de poliza: "+subsecuentes.getDerechoPoliza());
							System.out.println("recargos: "+subsecuentes.getRecargos());
							System.out.println("prima total : "+subsecuentes.getPrimaTotal());
							
							bean.setPrimaNeta(detalle.getPrimaNeta());
							bean.setIva(detalle.getIVA());
							bean.setDerechoPoliza(detalle.getDerechoPoliza());
							bean.setRecargos(detalle.getRecargos());
							bean.setPrimerPago(detalle.getPrimaTotal());
							bean.setPrimaTotal(detalle.getPrimaTotal());
							double monto=0.0;
							monto = (detalle.getPrimaTotal()*(element.getNumeroRecibos()));
							
							bean.setPrimaNetaSubsecuentes(subsecuentes.getPrimaNeta());
							bean.setIvaSubsecuentes(subsecuentes.getIVA());
							bean.setDerechoPolizaSubsecuentes(subsecuentes.getDerechoPoliza());
							bean.setPrimaTotalSubsecuentes(subsecuentes.getPrimaTotal());
							
							System.out.println("Suma en prima TOTAL: "+monto);
						}
	//				}
				}
					bean.setCompaniaId(element.getCompaniaID());
					bean.setCompaniaNombre(element.getCompaniaNombre());
					bean.setNumeroSolicitud(element.getNumeroSolicitud());
					bean.setCotizacionId(new Long(element.getCotizacionID()));				
					list.add(bean);
					System.out.println("<--------------------------------------------------->");
					}
			}
			log.info("TRAZA_COTIZA_MURGUIA_SALIDA",ProcesosLog.IMPRIMIR_XML);
			for (MultiCotizacionMurguiaBean multiCotizacionMurguiaBean : list) {
				
				String error = ("".equals(multiCotizacionMurguiaBean.getExceptionMessage())?multiCotizacionMurguiaBean.getExceptionMessage():multiCotizacionMurguiaBean.getExceptionMessage().replaceAll(",", ""));
				if("".equals(error)){
				
				log.info("companiaId: "+multiCotizacionMurguiaBean.getCompaniaId(),ProcesosLog.IMPRIMIR_XML);
				log.info("companiaNombre: "+multiCotizacionMurguiaBean.getCompaniaNombre(),ProcesosLog.IMPRIMIR_XML);
				log.info("cotizacionId: "+multiCotizacionMurguiaBean.getCotizacionId(),ProcesosLog.IMPRIMIR_XML);
				log.info("excepcion: "+multiCotizacionMurguiaBean.getExceptionMessage(),ProcesosLog.IMPRIMIR_XML);
				log.info("numeroRecibos: "+multiCotizacionMurguiaBean.getNumeroRecibos(),ProcesosLog.IMPRIMIR_XML);
				log.info("solicitud: "+multiCotizacionMurguiaBean.getNumeroSolicitud(),ProcesosLog.IMPRIMIR_XML);
				log.info("plan: "+multiCotizacionMurguiaBean.getPlan(),ProcesosLog.IMPRIMIR_XML);
				log.info("primaTotal: "+multiCotizacionMurguiaBean.getPrimaTotal(),ProcesosLog.IMPRIMIR_XML);
				
				log.info("primaNeta: "+multiCotizacionMurguiaBean.getPrimaNeta(),ProcesosLog.IMPRIMIR_XML);
				log.info("IVA: "+multiCotizacionMurguiaBean.getIva(),ProcesosLog.IMPRIMIR_XML);
				log.info("derechoPoliza: "+multiCotizacionMurguiaBean.getDerechoPoliza(),ProcesosLog.IMPRIMIR_XML);
				log.info("recargos: "+multiCotizacionMurguiaBean.getRecargos(),ProcesosLog.IMPRIMIR_XML);
				
				log.info("primerPago: "+multiCotizacionMurguiaBean.getPrimerPago(),ProcesosLog.IMPRIMIR_XML);
				log.info("subsecuentes: "+multiCotizacionMurguiaBean.getSubsecuentes(),ProcesosLog.IMPRIMIR_XML);
				
					if("ACTIVO".equals(catParametrosA.getValor())){
						cadenaSalida += "companiaId: "+multiCotizacionMurguiaBean.getCompaniaId()+" companiaNombre: "+multiCotizacionMurguiaBean.getCompaniaNombre()+" cotizacionId: "+multiCotizacionMurguiaBean.getCotizacionId()
						+" excepcion: "+multiCotizacionMurguiaBean.getExceptionMessage()+" numeroRecibos: "+multiCotizacionMurguiaBean.getNumeroRecibos()+" solicitud: "+multiCotizacionMurguiaBean.getNumeroSolicitud()
						+" plan: "+multiCotizacionMurguiaBean.getPlan()+" primaTotal: "+multiCotizacionMurguiaBean.getPrimaTotal()+" primaNeta: "+multiCotizacionMurguiaBean.getPrimaNeta()+" IVA: "+multiCotizacionMurguiaBean.getIva()
						+" derechoPoliza: "+multiCotizacionMurguiaBean.getDerechoPoliza()+" recargos: "+multiCotizacionMurguiaBean.getRecargos()+" primerPago: "+multiCotizacionMurguiaBean.getPrimerPago()
						+" subsecuentes: "+multiCotizacionMurguiaBean.getSubsecuentes()+"* ";
					}
				
				}
				
				
			}
			
			if("ACTIVO".equals(catParametrosA.getValor())){
			
				if(cadenaEntrada.length() >= 800) {
					cadenaEntrada = cadenaEntrada.substring(0,799);
				}
	
				if(cadenaSalida.length() >= 800) {
					cadenaSalidaComplemento = cadenaSalida.substring(799,cadenaSalida.length()-1);
					cadenaSalida = cadenaSalida.substring(0,799);
					
					if(cadenaSalidaComplemento.length() >= 800) {
						cadenaSalidaComplemento = cadenaSalidaComplemento.substring(0,799);
					}
					
				}
				
				
				multiCotizadorMurguiaManejador.guardarTrazaSeguros(idProsOper, cadenaEntrada, cadenaSalida,cadenaSalidaComplemento, TipoTrazaSeguros.COTIZACION_INTERNA.getId(), 2686L, TipoBroker.MURGUIA.getId());
			}
			return list;
			
		}
		catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en consultarMultiCotizacionMurguia.");
		}
	}
	public static String padLeft(String s, int n) {
	    return String.format("%1$" + n + "s", s);  
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.MultiCotizadorWsMurguiaService#consultarMultiCotizacionMurguia(java.lang.Long, java.lang.Integer, java.lang.Double, java.lang.String, java.lang.Double, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	public List<MultiCotizacionMurguiaBean> consultarCotizacionMurguiaExterno(
			Integer plazo, Double valorVehiculo,String ivaCotiza,
			Long idTipoUnidadSel, Long idUso,Long modelo,String idDescripcion,
			Long cveEstado,  String codPost,  String isTipoSeguro,
			String usadoSel, Long tpPerson, Long cveMarcaSel,
			Long lCveRamo, Long aniosRenovacionAnticipada)throws FinanMadridException, ValidationException{
		try {
			List <CatMarcas >marcaMazda = new ArrayList<CatMarcas>();
			
			marcaMazda = (List<CatMarcas>) findByWhere("descripcion='MAZDA'", CatMarcas.class);
			Long cveMarca = null;
			for(CatMarcas marca : marcaMazda){
				cveMarca  = marca.getCveMarca();
			}
			
			Integer idTipoUnidad 	= idTipoUnidadSel.intValue();
			Integer ramo           = lCveRamo.intValue();

			Integer usado = 0;

			AutosCotizaSeguro cotiza = new AutosCotizaSeguro();
            
            if("S".equals(usadoSel)){//usado
                  usado = Integer.parseInt(multiCotizadorManejador.obtenerIdClienteSemiNuevo());
                  cotiza.setDanoMaterial(5);
                  cotiza.setRoboTotal(10);
            }else if("N".equals(usadoSel)){//nuevo
                  usado = Integer.parseInt(multiCotizadorManejador.obtenerIdClienteNuevo());
                  //Valida si es Mazda, aplica otra regla
                  if(cveMarca.equals( cveMarcaSel) && idUso.equals(1L)){
                        cotiza.setDanoMaterial(7);
                        cotiza.setRoboTotal(10);
                  }else if(idUso.equals(13L)){
                      cotiza.setDanoMaterial(10);
                      cotiza.setRoboTotal(20);
                  }else{
                        cotiza.setDanoMaterial(5);
                        cotiza.setRoboTotal(10);
                  }
            }

			cotiza.setClaveVehiculo(idDescripcion);
			cotiza.setCodigoPostal(codPost);
			
			CatParametros catParametros2 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SEGURO_ANUAL_MULTIANUAL);
			if("ACTIVO".equals(catParametros2.getValor())){
			
				if("MULTIANUAL".equals(isTipoSeguro)){
					cotiza.setFormaPago("Contado");
				}else if("ANUAL".equals(isTipoSeguro)){
					cotiza.setFormaPago("Anual");
				}else if("ANUAL_NIVELADO".equals(isTipoSeguro)){
					cotiza.setFormaPago("Anual");
				}
				
			}else{
				cotiza.setFormaPago("Anual");
			}
			
			
			
			if(plazo <=12){
				plazo = 12;
				cotiza.setFormaPago("Contado");
			}
			else
				if(plazo <=24) plazo =24;
				else
					if(plazo <=36) plazo =36;
					else
						if(plazo <=48) plazo =48;
						else
							if(plazo <=60) plazo = 60;
			
			cotiza.setPlazoPago(plazo);
			
			cotiza.setTipoSumaAsegurada("ValorFactura");
			cotiza.setValorFactura(valorVehiculo);
			cotiza.setRamo(ramo);		
			cotiza.setTipoVehiculo(idTipoUnidad);
			cotiza.setUso(idUso.intValue());			
			cotiza.setEstatusVehiculo(usado);
			cotiza.setNumeroSolicitud("COT_EXTERNA");

			log.info("TRAZA_COTIZA_EXTERNO_MURGUIA_ENTRADA",ProcesosLog.IMPRIMIR_XML);
			log.info("clave:"+cotiza.getClave()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("claveVehiculo:"+cotiza.getClaveVehiculo()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("cp:"+cotiza.getCodigoPostal()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("danioMaterial:"+cotiza.getDanoMaterial()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("estatusVehiculo:"+cotiza.getEstatusVehiculo()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("formaPago:"+cotiza.getFormaPago()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("solicitud:"+cotiza.getNumeroSolicitud()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("plazo:"+cotiza.getPlazoPago()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("ramo:"+cotiza.getRamo()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("roboTotal:"+cotiza.getRoboTotal()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("tipoSumaAsegurada:"+cotiza.getTipoSumaAsegurada()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("tipoVehiculo:"+cotiza.getTipoVehiculo()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("uso:"+cotiza.getUso()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("usuario:"+cotiza.getUsuario()+"",ProcesosLog.IMPRIMIR_XML);
			log.info("valorFactura:"+cotiza.getValorFactura()+"",ProcesosLog.IMPRIMIR_XML);
			
		    System.out.println("SoapAction:"+WSActions.MURGUIA_COTIZA_SEGURO.getSoapAction());
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.MURGUIA);
			
			List<MultiCotizacionMurguiaBean> list = new ArrayList<MultiCotizacionMurguiaBean>();
			List <CotizacionRespuesta> resultadoList =new ArrayList<CotizacionRespuesta>() ;
			AutosCotizaSeguroResponse cotizaXMLResponse =null;
					
			String metodoActivo =multiCotizadorMurguiaManejador.obtenerMetodoWSMurguiaProd();
			if("ACTIVO".equals(metodoActivo) ) {

				CadenaB64 cadena = new CadenaB64();
				String password =cadena.descifra((webServiceClient.getAccesoServidor().getPassword()==null?"":webServiceClient.getAccesoServidor().getPassword()));
				
				cotiza.setUsuario((webServiceClient.getAccesoServidor().getUsername()==null?"":webServiceClient.getAccesoServidor().getUsername()));
				cotiza.setClave(password);
			    
			    
				resultadoList = webServiceClient.invocarServicioMurguiaCot(WSActions.MURGUIA_COTIZA_SEGURO.getSoapAction(), cotiza);
				
			}else {
				cotiza.setUsuario(multiCotizadorMurguiaManejador.obtenerUsuarioAutenticacionMurguia());
				cotiza.setClave(multiCotizadorMurguiaManejador.obtenerClaveMurguia());
				System.out.println("URL metodo anterior:"+webServiceClient.getAccesoServidor().getUri());
				 cotizaXMLResponse = (AutosCotizaSeguroResponse) webServiceClient.invocarServicio(WSActions.MURGUIA_COTIZA_SEGURO.getSoapAction(), cotiza, AutosCotizaSeguroResponse.class);
				 resultadoList=	cotizaXMLResponse.getAutosCotizaSeguroResult().getCotizacionRespuesta();
			}
			
			
			if(resultadoList.size()!=0) {
				for(CotizacionRespuesta element : resultadoList){
			
				System.out.println("TIPO COTIZACION:" +isTipoSeguro);
				System.out.println("SALIDA_WS_COTIZA_MURGUIA_SALIDA");
				
					System.out.println((element.getNumeroSolicitud() != null ? "numeroSolicitud="+ element.getNumeroSolicitud() + ", " : ""));
					System.out.println((element.getCompaniaID() != null ? "companiaID=" + element.getCompaniaID() + ", " : ""));
					System.out.println((element.getCompaniaNombre() != null ? "companiaNombre=" + element.getCompaniaNombre()+ ", " : ""));
					System.out.println("CotizacionID: "+element.getCotizacionID());
					System.out.println("ExceptionMessage: "+(element.getExceptionMessage() != null ? "exceptionMessage="
							+ element.getExceptionMessage()  + ", " : ""));
					System.out.println("NumeroRecibos: "+element.getNumeroRecibos());
					System.out.println("NumeroRecibosSubsecuentes: "+element.getNumeroRecibosSubsecuentes());
					System.out.println((element.getPlan() != null ? "plan=" + element.getPlan() + ", " : ""));
					System.out.println("Prima Neta TOTAL: "+element.getPrimaNeta()  );
					System.out.println("IVA TOTAL: "+element.getIVA());
					System.out.println("derecho de poliza TOTAL: "+element.getDerechoPoliza());
					System.out.println("recargos TOTAL: "+element.getRecargos());
					
					System.out.println("PrimaTotal: "+element.getPrimaTotal());
					System.out.println((element.getPrimerRecibo() != null ? "primerRecibo.primatotal=" + element.getPrimerRecibo().getPrimaTotal() + ", ": ""));
					System.out.println((element.getRecibosSubsecuentes() != null ? "recibosSubsecuentes.primatotal="+ element.getRecibosSubsecuentes().getPrimaTotal() + ", " : ""));
					
					MultiCotizacionMurguiaBean bean = new MultiCotizacionMurguiaBean ();
					bean.setExceptionMessage(element.getExceptionMessage());
					bean.setPlan(element.getPlan());
					
					if("MULTIANUAL".equals(isTipoSeguro)){
						System.out.println("DETALLE RECIBO 1:");
						System.out.println("Prima Neta: "+element.getPrimaNeta()  );
						System.out.println("IVA: "+element.getIVA());
						System.out.println("derecho de poliza: "+element.getDerechoPoliza());
						System.out.println("recargos: "+element.getRecargos());
						System.out.println("prima total : "+element.getPrimaTotal());
						
						bean.setPrimaNeta(element.getPrimaNeta() );
						bean.setIva(element.getIVA());
						bean.setDerechoPoliza(element.getDerechoPoliza());
						bean.setRecargos(element.getRecargos());
						bean.setPrimerPago(element.getPrimaTotal());
						bean.setPrimaTotal(element.getPrimaTotal());
					}else if("ANUAL".equals(isTipoSeguro)){
	//					if("".equals(element.getExceptionMessage())){
							if(element.getPrimerRecibo()!=null){
								ReciboDesglose detalle = element.getPrimerRecibo();
								
								System.out.println("DETALLE RECIBO 1:");
								System.out.println("Prima Neta: "+detalle.getPrimaNeta()  );
								System.out.println("IVA: "+detalle.getIVA());
								System.out.println("derecho de poliza: "+detalle.getDerechoPoliza());
								System.out.println("recargos: "+detalle.getRecargos());
								System.out.println("prima total : "+detalle.getPrimaTotal());
								
								
								if(aniosRenovacionAnticipada != null) {
									
									ReciboDesglose subsecuentes = element.getRecibosSubsecuentes();
									
									double primaNetaSubsecuentes =subsecuentes.getPrimaNeta();
									double ivaSubsecuentes = subsecuentes.getIVA();
									double derechoPolizaSubsecuentes = subsecuentes.getDerechoPoliza();
									double primaTotalSubsecuentes = subsecuentes.getPrimaTotal();
									double recargosSubsecuentes = subsecuentes.getRecargos();
									
									primaNetaSubsecuentes = primaNetaSubsecuentes * aniosRenovacionAnticipada;
									ivaSubsecuentes = ivaSubsecuentes * aniosRenovacionAnticipada;
									derechoPolizaSubsecuentes = derechoPolizaSubsecuentes * aniosRenovacionAnticipada;
									primaTotalSubsecuentes = primaTotalSubsecuentes * aniosRenovacionAnticipada;
									
									bean.setPrimaNeta(detalle.getPrimaNeta()+primaNetaSubsecuentes);
									bean.setIva(detalle.getIVA()+ivaSubsecuentes);
									bean.setDerechoPoliza(detalle.getDerechoPoliza()+derechoPolizaSubsecuentes);
									bean.setRecargos(detalle.getRecargos()+recargosSubsecuentes);
									bean.setPrimerPago(detalle.getPrimaTotal()+primaTotalSubsecuentes);
									bean.setPrimaTotal(detalle.getPrimaTotal()+primaTotalSubsecuentes);
									
								}else {
								
									bean.setPrimaNeta(detalle.getPrimaNeta());
									bean.setIva(detalle.getIVA());
									bean.setDerechoPoliza(detalle.getDerechoPoliza());
									bean.setRecargos(detalle.getRecargos());
									bean.setPrimerPago(detalle.getPrimaTotal());
									bean.setPrimaTotal(detalle.getPrimaTotal());								
								
								}
								double monto=0.0;
								monto = (detalle.getPrimaTotal()*(element.getNumeroRecibos()));
								System.out.println("Suma en prima TOTAL: "+monto);
							}
	//					}
					}else if("ANUAL_NIVELADO".equals(isTipoSeguro)){
	//					if("".equals(element.getExceptionMessage())){
						if(element.getPrimerRecibo()!=null){
							ReciboDesglose detalle = element.getPrimerRecibo();
							ReciboDesglose subsecuentes = element.getRecibosSubsecuentes();
							
							System.out.println("DETALLE RECIBO 1:");
							System.out.println("Prima Neta: "+detalle.getPrimaNeta()  );
							System.out.println("IVA: "+detalle.getIVA());
							System.out.println("derecho de poliza: "+detalle.getDerechoPoliza());
							System.out.println("recargos: "+detalle.getRecargos());
							System.out.println("prima total : "+detalle.getPrimaTotal());
							
							System.out.println("DETALLE RECIBO 2:");
							System.out.println("Prima Neta: "+subsecuentes.getPrimaNeta()  );
							System.out.println("IVA: "+subsecuentes.getIVA());
							System.out.println("derecho de poliza: "+subsecuentes.getDerechoPoliza());
							System.out.println("recargos: "+subsecuentes.getRecargos());
							System.out.println("prima total : "+subsecuentes.getPrimaTotal());
							
							bean.setPrimaNeta(detalle.getPrimaNeta());
							bean.setIva(detalle.getIVA());
							bean.setDerechoPoliza(detalle.getDerechoPoliza());
							bean.setRecargos(detalle.getRecargos());
							bean.setPrimerPago(detalle.getPrimaTotal());
							bean.setPrimaTotal(detalle.getPrimaTotal());
							double monto=0.0;
							monto = (detalle.getPrimaTotal()*(element.getNumeroRecibos()));
							
							bean.setPrimaNetaSubsecuentes(subsecuentes.getPrimaNeta());
							bean.setIvaSubsecuentes(subsecuentes.getIVA());
							bean.setDerechoPolizaSubsecuentes(subsecuentes.getDerechoPoliza());
							bean.setPrimaTotalSubsecuentes(subsecuentes.getPrimaTotal());
							System.out.println("Suma en prima TOTAL: "+monto);
						}
	//				}
				}
					
					bean.setCompaniaId(element.getCompaniaID());
					bean.setCompaniaNombre(element.getCompaniaNombre());
					bean.setNumeroSolicitud(element.getNumeroSolicitud());
					bean.setCotizacionId(new Long(element.getCotizacionID()));				
					list.add(bean);
					System.out.println("<--------------------------------------------------->");
				}
			}
			log.info("TRAZA_COTIZA_EXTERNO_MURGUIA_SALIDA");
			for (MultiCotizacionMurguiaBean multiCotizacionMurguiaBean : list) {
				log.info("companiaId: "+multiCotizacionMurguiaBean.getCompaniaId(),ProcesosLog.IMPRIMIR_XML);
				log.info("companiaNombre: "+multiCotizacionMurguiaBean.getCompaniaNombre(),ProcesosLog.IMPRIMIR_XML);
				log.info("cotizacionId: "+multiCotizacionMurguiaBean.getCotizacionId(),ProcesosLog.IMPRIMIR_XML);
				log.info("excepcion: "+multiCotizacionMurguiaBean.getExceptionMessage(),ProcesosLog.IMPRIMIR_XML);
				log.info("numeroRecibos: "+multiCotizacionMurguiaBean.getNumeroRecibos(),ProcesosLog.IMPRIMIR_XML);
				log.info("solicitud: "+multiCotizacionMurguiaBean.getNumeroSolicitud(),ProcesosLog.IMPRIMIR_XML);
				log.info("plan: "+multiCotizacionMurguiaBean.getPlan(),ProcesosLog.IMPRIMIR_XML);
				log.info("primaTotal: "+multiCotizacionMurguiaBean.getPrimaTotal(),ProcesosLog.IMPRIMIR_XML);
				
				log.info("primaNeta: "+multiCotizacionMurguiaBean.getPrimaNeta(),ProcesosLog.IMPRIMIR_XML);
				log.info("IVA: "+multiCotizacionMurguiaBean.getIva(),ProcesosLog.IMPRIMIR_XML);
				log.info("derechoPoliza: "+multiCotizacionMurguiaBean.getDerechoPoliza(),ProcesosLog.IMPRIMIR_XML);
				log.info("recargos: "+multiCotizacionMurguiaBean.getRecargos(),ProcesosLog.IMPRIMIR_XML);
				
				log.info("primerPago: "+multiCotizacionMurguiaBean.getPrimerPago(),ProcesosLog.IMPRIMIR_XML);
				log.info("subsecuentes: "+multiCotizacionMurguiaBean.getSubsecuentes(),ProcesosLog.IMPRIMIR_XML);
			}
			return list;
			
		}
		
		
//		catch (ValidationException e) {
//			throw e;
//		}
		catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en consultarMultiCotizacionMurguia.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.MultiCotizadorWsMurguiaService#consultarReImpresionMurguia(java.lang.Long, java.lang.String)
	 */
	public EmisionDatosBean consultarReImpresionMurguia(Long idProsOper, String serie)throws FinanMadridException, ValidationException{
		try {
			    EmisionDatosBean bean = new EmisionDatosBean();

				CatParametros catPath = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PATH_KEY_STORE);
				CatParametros catPropiedades = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PROPIEDADES_KEY_STORE);
				if("ACTIVO".equals(catPropiedades.getValor())){
					System.setProperty("javax.net.ssl.trustStore",catPath.getValor());
					System.setProperty("javax.net.ssl.trustStorePassword","finankeystore");
				}
				
				AutosConsultaPoliza reimpresion = new AutosConsultaPoliza();
				reimpresion.setPNumeroPoliza("2660502099");
				reimpresion.setPUsuario(multiCotizadorMurguiaManejador.obtenerUsuarioAutenticacionMurguia());
				reimpresion.setPClave(multiCotizadorMurguiaManejador.obtenerClaveMurguia());

				RegistroTiempos tiempo = new RegistroTiempos("RE-IMPRESION_MURGUIA","WS");
				
				WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService( Servicios.SEGUROS, TipoServicio.WEB_SERVICE, ProveedorServicio.MURGUIA);
				AutosConsultaPolizaResponse consultaResponse = (AutosConsultaPolizaResponse) webServiceClient.invocarServicio(WSActions.MURGUIA_CONSULTA_POLIZA.getSoapAction(), reimpresion, AutosConsultaPolizaResponse.class);

				tiempo.imprimirConTiempos();
				
				String poliza = consultaResponse.getAutosConsultaPolizaResult().getDocumento();
				
				ArrayList<String> listaUrl = (ArrayList<String>)consultaResponse.getAutosConsultaPolizaResult().getListaDocumentos().getString();
			
				bean.setPolizaAuto(poliza);
				for (String string : listaUrl) {
					bean.setUrlPolizaAuto(string);
					break;
				}
				
				log.info("polizaAuto: "+bean.getPolizaAuto());
				log.info("urlAuto"+bean.getUrlPolizaAuto());
				
			    return bean;

		}catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en consultarMultiCotizacionMurguia.");
		}
	}
	
	

	  /**
	   * getCharacterDataFromElement
	   * @param e
	   * @return
	   */
	  public static String getCharacterDataFromElement(Element e) {
		    Node child = e.getFirstChild();
		    if (child instanceof CharacterData) {
		      CharacterData cd = (CharacterData) child;
		      return cd.getData();
		    }
		    return "";
	  }
	  
	  
	public void setDatosUnidadManejador(DatosUnidadService datosUnidadManejador) {
		this.datosUnidadManejador = datosUnidadManejador;
	}

	public void setVehiculosManejador(VehiculosService vehiculosManejador) {
		this.vehiculosManejador = vehiculosManejador;
	}

	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}

	public void setMultiCotizadorMurguiaManejador(
			MultiCotizadorMurguiaService multiCotizadorMurguiaManejador) {
		this.multiCotizadorMurguiaManejador = multiCotizadorMurguiaManejador;
	}

	public void setEmisionCotizadorManejador(
			EmisionCotizadorService emisionCotizadorManejador) {
		this.emisionCotizadorManejador = emisionCotizadorManejador;
	}

	public void setMultiCotizadorManejador(
			MultiCotizadorService multiCotizadorManejador) {
		this.multiCotizadorManejador = multiCotizadorManejador;
	}

    public Prospecto buscaProspectoMoral(Long idProsOper) throws FinanMadridException{
        Prospecto ProspectoMoral = (Prospecto) findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 9 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);
        return ProspectoMoral ;
   }


	public void setDomiciliosManejador(DomiciliosService domiciliosManejador) {
		this.domiciliosManejador = domiciliosManejador;
	}
	
}