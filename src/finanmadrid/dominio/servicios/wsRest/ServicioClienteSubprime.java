package finanmadrid.dominio.servicios.wsRest;


//import java.security.SecureRandom;
import java.text.ParseException;
import java.text.SimpleDateFormat;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.ServletContext;
import javax.ws.rs.DefaultValue;
//import javax.ws.rs.HeaderParam;
//import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
//import javax.xml.bind.DatatypeConverter;

import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import finanmadrid.beans.apertura.subprime.DatosDocumentosAvalSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosDocumentosSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosEconomicosAvalSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosEconomicosSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosExtranjeroSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosGeneralesAvalSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosGeneralesSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosLaboralesAvalSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosLaboralesSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosRefPersonalesDosSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosRefPersonalesUnoSubprimeBean;
import finanmadrid.beans.apertura.subprime.DatosVehiculoSubprimeBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.SubPrimeDatosApertura;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.apertura.consultas.AperturaConsultaService;
import finanmadrid.dominio.servicios.wsRest.pojo.SubprimeRespuesta;
import finanmadrid.exceptions.FinanMadridException;

@Path("/clientesSubprime")
public class ServicioClienteSubprime {
	private AperturaConsultaService aperturaConsultaManejador;
	
	
    @PUT
    @Path("/ingresar")
    @Produces(MediaType.APPLICATION_JSON)
    public  Response guardaSubprime(
    		@QueryParam("paterno") String paterno,
    		@QueryParam("materno") String materno,
    		@QueryParam("nombre") String nombre,
    		@QueryParam("fechaNacimiento") String fechaNacimiento,
    		@QueryParam("rfc") String rfc,
    		@QueryParam("sexo") String sexo,
    		@QueryParam("cveEdoCivil") Long cveEdoCivil,
    		@QueryParam("cveNacionalidad") String cveNacionalidad,
    		@QueryParam("cveGradoEstudios") Long cveGradoEstudios,
    		@QueryParam("cveEstado") Long cveEstado,
    		@QueryParam("dependiente") Long dependiente,
    		@QueryParam("curp") String curp,
    		@QueryParam("email") String email,
    		@QueryParam("cveVivienda") Long cveVivienda,
    		@QueryParam("ocupadoCargoSiNo") String ocupadoCargoSiNo,
    		@QueryParam("cargo") String cargo,
    		@QueryParam("cveTipoCalle") Long cveTipoCalle,
    		@QueryParam("nombreCalle") String nombreCalle,
    		@QueryParam("numExterno") String numExterno,
    		@QueryParam("numInterno") String numInterno,
    		@QueryParam("idTiposDomicilios") Long idTiposDomicilios,
    		@QueryParam("claveCodigoPostal") String claveCodigoPostal,
    		@QueryParam("claveEstado") String claveEstado,
    		@QueryParam("claveCiudad") String claveCiudad,
    		@QueryParam("claveColonia") String claveColonia,
    		@QueryParam("antiguedadAnios") Long antiguedadAnios,
    		@QueryParam("antiguedadMeses") Long antiguedadMeses,
    		@QueryParam("ladaCelular") String ladaCelular,
    		@QueryParam("celularNumero") String celularNumero,
    		@QueryParam("idDatosPerNivel") Long idDatosPerNivel,
    		
    		@QueryParam("idRegimenFiscal") Long idRegimenFiscal,
    		@QueryParam("cveProfesion") Long cveProfesion,
    		@QueryParam("inicioLaboral") String inicioLaboral,
    		@QueryParam("idClienteEmpleado") Long idClienteEmpleado,
    		@QueryParam("idEmpleoInegi") Long idEmpleoInegi,
    		@QueryParam("idActividadEcoCnbv") Long idActividadEcoCnbv,
    		@QueryParam("fechaContratoActual") String fechaContratoActual,
    		@QueryParam("cveContrato") Long cveContrato,
    		@QueryParam("puesto") String puesto,
    		@QueryParam("empresa") String empresa,
    		@QueryParam("cveActividad") Long cveActividad,
    		@QueryParam("idCatSectorEmpresa") Long idCatSectorEmpresa,
    		@QueryParam("actividadPrincipal") String actividadPrincipal,
    		@QueryParam("emailLaborales") String emailLaborales,
    		@QueryParam("antiguedadAniosLaborales") Long antiguedadAniosLaborales,
    		@QueryParam("antiguedadMesesLaborales") Long antiguedadMesesLaborales,
    		@QueryParam("cveTipoCalleLaborales") Long cveTipoCalleLaborales,
    		@QueryParam("nombreCalleLaborales") String nombreCalleLaborales,
    		@QueryParam("numExternoLaborales") String numExternoLaborales,
    		@QueryParam("numInternoLaborales") String numInternoLaborales,
    		@QueryParam("claveCodigoPostalLaborales") String claveCodigoPostalLaborales,
    		@QueryParam("claveEstadoLaborales") String claveEstadoLaborales,
    		@QueryParam("claveCiudadLaborales") String claveCiudadLaborales,
    		@QueryParam("claveColoniaLaborales") String claveColoniaLaborales,
    		@QueryParam("ladaOficina") String ladaOficina,
    		@QueryParam("oficinaNumero") String oficinaNumero,
    		@QueryParam("oficinaExt") String oficinaExt,
    		
    		@QueryParam("bruto") Double bruto,
    		@QueryParam("neto") Double neto,
    		@QueryParam("egresoMensualFijo") Double egresoMensualFijo,
    		@QueryParam("egresoAlquilerHipoteca") Double egresoAlquilerHipoteca,
    		@QueryParam("variable") Double variable,
    		@QueryParam("conceptoVariable") String conceptoVariable,
    		@QueryParam("otrosIngresos") Double otrosIngresos,
    		@QueryParam("conceptoOtrosIngresos") String conceptoOtrosIngresos,
    		@QueryParam("vehiculoPropio") String vehiculoPropio,
    		@QueryParam("vehiculoPropioDescripcion") String vehiculoPropioDescripcion,
    		@QueryParam("valorPatrimonio") Double valorPatrimonio,
    		@QueryParam("valorPatrimonioDescripcion") String valorPatrimonioDescripcion,
    		@QueryParam("idOrigenRecursos") Long idOrigenRecursos,
    		@QueryParam("efirma") String efirma,
    		
    		@QueryParam("paternoReferenciaUno") String paternoReferenciaUno,
    		@QueryParam("maternoReferenciaUno") String maternoReferenciaUno,
    		@QueryParam("nombreReferenciaUno") String nombreReferenciaUno,
    		@QueryParam("aniosConocerloReferenciaUno") Long aniosConocerloReferenciaUno,
    		@QueryParam("cveParentescoReferenciaUno") Long cveParentescoReferenciaUno,
    		@QueryParam("ladaReferenciaUno") String ladaReferenciaUno,
    		@QueryParam("numeroReferenciaUno") String numeroReferenciaUno,
    		@QueryParam("extensionReferenciaUno") String extensionReferenciaUno,
    		@QueryParam("cveTipoTelefonoReferenciaUno") Long cveTipoTelefonoReferenciaUno,
    		
    		@QueryParam("paternoReferenciaDos") String paternoReferenciaDos,
    		@QueryParam("maternoReferenciaDos") String maternoReferenciaDos,
    		@QueryParam("nombreReferenciaDos") String nombreReferenciaDos,
    		@QueryParam("aniosConocerloReferenciaDos") Long aniosConocerloReferenciaDos,
    		@QueryParam("cveParentescoReferenciaDos") Long cveParentescoReferenciaDos,
    		@QueryParam("ladaReferenciaDos") String ladaReferenciaDos,
    		@QueryParam("numeroReferenciaDos") String numeroReferenciaDos,
    		@QueryParam("extensionReferenciaDos") String extensionReferenciaDos,
    		@QueryParam("cveTipoTelefonoReferenciaDos") Long cveTipoTelefonoReferenciaDos,
    		
    		@QueryParam("idDocumento") Long idDocumento,
    		@QueryParam("numeroIdentificacion") String numeroIdentificacion,
    		@QueryParam("fechaExpiracion") String fechaExpiracion,
    		
    		@QueryParam("idDescripcion") String idDescripcion,
    		@QueryParam("descripcionCompletaVehiculo") String descripcionCompletaVehiculo,
    		@QueryParam("idTipoBroker") Long idTipoBroker,
    		@QueryParam("nuevoUsado") String nuevoUsado,
    		@QueryParam("cveTipoVehiculo") Long cveTipoVehiculo,
    		@QueryParam("cveUsoVehiculo") Long cveUsoVehiculo,
    		@QueryParam("cveTarifa") Long cveTarifa,
    		@QueryParam("plazo") Long plazo,
    		@QueryParam("localizador") Double localizador,
    		@QueryParam("asistenciaIntegral") Double asistenciaIntegral,
    		@QueryParam("garantiaEstetica") Double garantiaEstetica,
    		@QueryParam("ceroDeducible") Double ceroDeducible,
    		@QueryParam("llantaRinLlaves") Double llantaRinLlaves,
    		@QueryParam("asistenciaFuneraria") Double asistenciaFuneraria,
    		@QueryParam("carCover") Double carCover,
    		@QueryParam("seguroAuto") Double seguroAuto,
    		@QueryParam("seguroVida") Double seguroVida,
    		@QueryParam("aseguradoraAuto") String aseguradoraAuto,
    		
    		@QueryParam("activarExtranjero") @DefaultValue("false") Boolean activarExtranjero,
    		@QueryParam("numIdentFiscal") @DefaultValue("") String numIdentFiscal,
    		@QueryParam("cveNacionalidadExtranjero") @DefaultValue("0") String cveNacionalidadExtranjero,
    		@QueryParam("numPasaporte") @DefaultValue("") String numPasaporte,
    		@QueryParam("fechaVencimiPasap") @DefaultValue("") String fechaVencimiPasap,
    		@QueryParam("residenciaEnPais") @DefaultValue("") String residenciaEnPais,
    		@QueryParam("idTipoResidencia") @DefaultValue("0") Long idTipoResidencia,
    		@QueryParam("aniosResidenciaExtranjero") @DefaultValue("0") Long aniosResidenciaExtranjero,
    		@QueryParam("idDocumentoMigratorio") @DefaultValue("0") Long idDocumentoMigratorio,
    		@QueryParam("numeroDocumMigratorio") @DefaultValue("") String numeroDocumMigratorio,
    		@QueryParam("fechaVencimiFormaMig") @DefaultValue("") String fechaVencimiFormaMig,
    		@QueryParam("estadoExtranjero") @DefaultValue("") String estadoExtranjero,
    		
    		@QueryParam("activarAval") @DefaultValue("false") Boolean activarAval,
    		@QueryParam("cveParentescoAval") @DefaultValue("0") Long cveParentescoAval,
    		@QueryParam("paternoAval") @DefaultValue("") String paternoAval,
    		@QueryParam("maternoAval") @DefaultValue("") String maternoAval,
    		@QueryParam("nombreAval") @DefaultValue("") String nombreAval,
    		@QueryParam("fechaNacimientoAval") @DefaultValue("01/01/2099") String fechaNacimientoAval,
    		@QueryParam("rfcAval") @DefaultValue("") String rfcAval,
    		@QueryParam("sexoAval") @DefaultValue("") String sexoAval,
    		@QueryParam("cveEdoCivilAval") @DefaultValue("0") Long cveEdoCivilAval,
    		@QueryParam("cveNacionalidadAval") @DefaultValue("0") String cveNacionalidadAval,
    		@QueryParam("cveGradoEstudiosAval") @DefaultValue("0") Long cveGradoEstudiosAval,
    		@QueryParam("cveEstadoAval") @DefaultValue("0") Long cveEstadoAval,
    		@QueryParam("dependienteAval") @DefaultValue("0") Long dependienteAval,
    		@QueryParam("curpAval") @DefaultValue("") String curpAval,
    		@QueryParam("emailAval") @DefaultValue("") String emailAval,
    		@QueryParam("cveViviendaAval") @DefaultValue("0") Long cveViviendaAval,
    		@QueryParam("ocupadoCargoSiNoAval") @DefaultValue("") String ocupadoCargoSiNoAval,
    		@QueryParam("cargoAval") @DefaultValue("") String cargoAval,
    		@QueryParam("cveTipoCalleAval") @DefaultValue("0") Long cveTipoCalleAval,
    		@QueryParam("nombreCalleAval") @DefaultValue("") String nombreCalleAval,
    		@QueryParam("numExternoAval") @DefaultValue("") String numExternoAval,
    		@QueryParam("numInternoAval") @DefaultValue("") String numInternoAval,
    		@QueryParam("idTiposDomiciliosAval") @DefaultValue("0") Long idTiposDomiciliosAval,
    		@QueryParam("claveCodigoPostalAval") @DefaultValue("") String claveCodigoPostalAval,
    		@QueryParam("claveEstadoAval") @DefaultValue("") String claveEstadoAval,
    		@QueryParam("claveCiudadAval") @DefaultValue("") String claveCiudadAval,
    		@QueryParam("claveColoniaAval") @DefaultValue("") String claveColoniaAval,
    		@QueryParam("antiguedadAniosAval") @DefaultValue("0") Long antiguedadAniosAval,
    		@QueryParam("antiguedadMesesAval") @DefaultValue("0") Long antiguedadMesesAval,
    		@QueryParam("ladaCelularAval") @DefaultValue("") String ladaCelularAval,
    		@QueryParam("celularNumeroAval") @DefaultValue("") String celularNumeroAval,
    		
    		@QueryParam("idRegimenFiscalAval") @DefaultValue("0") Long idRegimenFiscalAval,
    		@QueryParam("cveProfesionAval") @DefaultValue("0") Long cveProfesionAval,
    		@QueryParam("inicioLaboralAval") @DefaultValue("") String inicioLaboralAval,
    		@QueryParam("idClienteEmpleadoAval") @DefaultValue("0") Long idClienteEmpleadoAval,
    		@QueryParam("idEmpleoInegiAval") @DefaultValue("0") Long idEmpleoInegiAval,
    		@QueryParam("idActividadEcoCnbvAval") @DefaultValue("0") Long idActividadEcoCnbvAval,
    		@QueryParam("fechaContratoActualAval") @DefaultValue("") String fechaContratoActualAval,
    		@QueryParam("cveContratoAval") @DefaultValue("0") Long cveContratoAval,
    		@QueryParam("puestoAval") @DefaultValue("") String puestoAval,
    		@QueryParam("empresaAval") @DefaultValue("") String empresaAval,
    		@QueryParam("cveActividadAval") @DefaultValue("0") Long cveActividadAval,
    		@QueryParam("idCatSectorEmpresaAval") @DefaultValue("0") Long idCatSectorEmpresaAval,
    		@QueryParam("actividadPrincipalAval") @DefaultValue("") String actividadPrincipalAval,
    		@QueryParam("emailLaboralesAval") @DefaultValue("") String emailLaboralesAval,
    		@QueryParam("antiguedadAniosLaboralesAval") @DefaultValue("0") Long antiguedadAniosLaboralesAval,
    		@QueryParam("antiguedadMesesLaboralesAval") @DefaultValue("0") Long antiguedadMesesLaboralesAval,
    		@QueryParam("cveTipoCalleLaboralesAval") @DefaultValue("0") Long cveTipoCalleLaboralesAval,
    		@QueryParam("nombreCalleLaboralesAval") @DefaultValue("") String nombreCalleLaboralesAval,
    		@QueryParam("numExternoLaboralesAval") @DefaultValue("") String numExternoLaboralesAval,
    		@QueryParam("numInternoLaboralesAval") @DefaultValue("") String numInternoLaboralesAval,
    		@QueryParam("claveCodigoPostalLaboralesAval") @DefaultValue("") String claveCodigoPostalLaboralesAval,
    		@QueryParam("claveEstadoLaboralesAval") @DefaultValue("") String claveEstadoLaboralesAval,
    		@QueryParam("claveCiudadLaboralesAval") @DefaultValue("") String claveCiudadLaboralesAval,
    		@QueryParam("claveColoniaLaboralesAval") @DefaultValue("") String claveColoniaLaboralesAval,
    		@QueryParam("ladaOficinaAval") @DefaultValue("") String ladaOficinaAval,
    		@QueryParam("oficinaNumeroAval") @DefaultValue("") String oficinaNumeroAval,
    		@QueryParam("oficinaExtAval") @DefaultValue("") String oficinaExtAval,
    		
    		@QueryParam("brutoAval") @DefaultValue("0.0") Double brutoAval,
    		@QueryParam("netoAval") @DefaultValue("0.0") Double netoAval,
    		@QueryParam("egresoMensualFijoAval") @DefaultValue("0.0") Double egresoMensualFijoAval,
    		@QueryParam("egresoAlquilerHipotecaAval") @DefaultValue("0.0") Double egresoAlquilerHipotecaAval,
    		@QueryParam("variableAval") @DefaultValue("0.0") Double variableAval,
    		@QueryParam("conceptoVariableAval") @DefaultValue("") String conceptoVariableAval,
    		@QueryParam("otrosIngresosAval") @DefaultValue("0.0") Double otrosIngresosAval,
    		@QueryParam("conceptoOtrosIngresosAval") @DefaultValue("") String conceptoOtrosIngresosAval,
    		@QueryParam("vehiculoPropioAval") @DefaultValue("") String vehiculoPropioAval,
    		@QueryParam("vehiculoPropioDescripcionAval") @DefaultValue("") String vehiculoPropioDescripcionAval,
    		@QueryParam("valorPatrimonioAval") @DefaultValue("0.0") Double valorPatrimonioAval,
    		@QueryParam("valorPatrimonioDescripcionAval") @DefaultValue("") String valorPatrimonioDescripcionAval,
    		@QueryParam("idOrigenRecursosAval") @DefaultValue("0") Long idOrigenRecursosAval,
    		@QueryParam("efirmaAval") @DefaultValue("") String efirmaAval,
    		
    		@QueryParam("idDocumentoAval") @DefaultValue("0") Long idDocumentoAval,
    		@QueryParam("numeroIdentificacionAval") @DefaultValue("") String numeroIdentificacionAval,
    		@QueryParam("fechaExpiracionAval") @DefaultValue("01/01/2030") String fechaExpiracionAval,
    		
    		
    		@Context ServletContext servletContext) throws FinanMadridException{
    	
		ApplicationContext ctx = 
                WebApplicationContextUtils.getWebApplicationContext(servletContext);
		aperturaConsultaManejador= (AperturaConsultaService) ctx.getBean("aperturaConsultaManejador",AperturaConsultaService.class);
        
    	SubprimeRespuesta cliente = new SubprimeRespuesta();
    	
    	Boolean encendido = aperturaConsultaManejador.consultarSubprimeEncendido();
    	if(!encendido) {
    		cliente.setMensajeResultado("el servicio de traspaso subprime esta desactivado");
    		return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
    	}
    	
    	DatosGeneralesSubprimeBean datosGeneralesSubprimeBean = new DatosGeneralesSubprimeBean();
    	DatosLaboralesSubprimeBean datosLaboralesSubprimeBean =  new DatosLaboralesSubprimeBean();
    	DatosEconomicosSubprimeBean datosEconomicosSubprimeBean = new DatosEconomicosSubprimeBean();
    	DatosRefPersonalesUnoSubprimeBean datosRefPersonalesUnoSubprimeBean = new DatosRefPersonalesUnoSubprimeBean();
    	DatosRefPersonalesDosSubprimeBean datosRefPersonalesDosSubprimeBean = new DatosRefPersonalesDosSubprimeBean();
    	DatosDocumentosSubprimeBean datosDocumentosSubprimeBean = new DatosDocumentosSubprimeBean();
    	DatosVehiculoSubprimeBean datosVehiculoSubprimeBean = new DatosVehiculoSubprimeBean();
    	DatosExtranjeroSubprimeBean datosExtranjeroSubprimeBean = new DatosExtranjeroSubprimeBean();
    	DatosGeneralesAvalSubprimeBean datosGeneralesAvalSubprimeBean = new DatosGeneralesAvalSubprimeBean();
    	DatosLaboralesAvalSubprimeBean datosLaboralesAvalSubprimeBean =  new DatosLaboralesAvalSubprimeBean();
    	DatosEconomicosAvalSubprimeBean datosEconomicosAvalSubprimeBean = new DatosEconomicosAvalSubprimeBean();
    	DatosDocumentosAvalSubprimeBean datosDocumentosAvalSubprimeBean = new DatosDocumentosAvalSubprimeBean();

    	String faltantesTipoDatoGenerales = "";
    	String faltantesTipoDatoLaborales = "";
    	String faltantesTipoDatoEconomicos = "";
    	String faltantesTipoDatoRefPersonalesUno = "";
    	String faltantesTipoDatoRefPersonalesDos = "";
    	String faltantesTipoDatoDocumentos = "";
    	String faltantesTipoDatoVehiculo = "";
    	String faltantesTipoDatoExtranjero = "";

    	String faltantesTipoDatoGeneralesAval = "";
    	String faltantesTipoDatoLaboralesAval = "";
    	String faltantesTipoDatoEconomicosAval = "";
    	String faltantesTipoDatoDocumentosAval = "";

    	
    	if(paterno != null) {
            if (!paterno.toString().matches("[\\p{L} ]+")) {
            	faltantesTipoDatoGenerales += "paterno_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setPaterno(paterno);
            }    		
    	}
    	
    	if(materno != null) {
            if (!materno.toString().matches("[\\p{L} ]+")) {
            	faltantesTipoDatoGenerales += "materno_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setMaterno(materno);
            }    		
    	}
    	
    	if(nombre != null) {
            if (!nombre.toString().matches("[\\p{L} ]+")) {
            	faltantesTipoDatoGenerales += "nombre_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setNombre(nombre);
            }    		
    	}
    	
    	SimpleDateFormat formatoFechaNacimiento = new SimpleDateFormat("dd/MM/yyyy");
    	formatoFechaNacimiento.setLenient(false);
        try {
        	formatoFechaNacimiento.parse(fechaNacimiento);
        	datosGeneralesSubprimeBean.setFechaNacimiento(Parser.mkDate(fechaNacimiento));
        } catch (ParseException e) {
        	faltantesTipoDatoGenerales += "fechaNacimiento_tipo_dato_invalido|";
        }
        
        if(rfc == null) {
        	faltantesTipoDatoGenerales += "rfc_tipo_dato_invalido|";
        }
        
        if("".equals(rfc)) {
        	faltantesTipoDatoGenerales += "rfc_tipo_dato_invalido|";
        }
        
        if(rfc != null) {
        	if(rfc.length() != 13) {
        		faltantesTipoDatoGenerales += "rfc_tipo_dato_invalido|";
        	}else {
        		datosGeneralesSubprimeBean.setRfc(rfc);
        	}
        }
    	
    	if(sexo != null) {
            if (!sexo.toString().matches("[a-zA-Z]+")) {
            	faltantesTipoDatoGenerales += "sexo_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setSexo(sexo);
            }    		
    	}
    	
    	if(cveEdoCivil != null) {
            if (!cveEdoCivil.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "cveEdoCivil_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCveEdoCivil(cveEdoCivil);
            }    		
    	}

        if(cveNacionalidad != null) {
            if (!cveNacionalidad.toString().matches("[a-zA-Z]+")) {
            	faltantesTipoDatoGenerales += "cveNacionalidad_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCveNacionalidad(cveNacionalidad);
            }        	
        }

        if(cveGradoEstudios != null) {
            if (!cveGradoEstudios.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "cveGradoEstudios_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCveGradoEstudios(cveGradoEstudios);
            }        	
        }
        
        if(cveEstado != null) {
            if (!cveEstado.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "cveEstado_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCveEstado(cveEstado);
            }
        }

        if(dependiente != null) {
            if (!dependiente.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "dependiente_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setDependiente(dependiente);
            }        	
        }
        
        
        if(curp == null) {
        	faltantesTipoDatoGenerales += "curp_tipo_dato_invalido|";
        }
        
        if("".equals(curp)) {
        	faltantesTipoDatoGenerales += "curp_tipo_dato_invalido|";
        }
        
        if(curp != null) {
        	if(curp.length() != 18) {
        		faltantesTipoDatoGenerales += "curp_tipo_dato_invalido|";
        	}else {
        		datosGeneralesSubprimeBean.setCurp(curp);
        	}
        }
        
        datosGeneralesSubprimeBean.setEmail(email);
        
        if(cveVivienda != null) {
            if (!cveVivienda.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "cveVivienda_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCveVivienda(cveVivienda);
            }        	
        }
    	
    	if(ocupadoCargoSiNo != null) {
            if (!ocupadoCargoSiNo.toString().matches("[a-zA-Z]+")) {
            	faltantesTipoDatoGenerales += "ocupadoCargoSiNo_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setOcupadoCargoSiNo(ocupadoCargoSiNo);
            }    		
    	}
    	
    	if(cargo != null) {
            if (!cargo.toString().matches("[a-zA-Z]+")) {
            	faltantesTipoDatoGenerales += "cargo_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCargo(cargo);
            }    		
    	}
    	
        if(cveTipoCalle != null) {
            if (!cveTipoCalle.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "cveTipoCalle_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCveTipoCalle(cveTipoCalle);
            }        	
        }
        
    	datosGeneralesSubprimeBean.setNombreCalle(nombreCalle);
        datosGeneralesSubprimeBean.setNumExterno(numExterno);
    	datosGeneralesSubprimeBean.setNumInterno(numInterno);
    	
        if(cveTipoCalle != null) {
            if (!cveTipoCalle.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "cveTipoCalle_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCveTipoCalle(cveTipoCalle);
            }        	
        }
        
        if(idTiposDomicilios != null) {
            if (!idTiposDomicilios.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "idTiposDomicilios_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setIdTiposDomicilios(idTiposDomicilios);
            }        	
        }
    	
        if(claveCodigoPostal != null) {
            if (!claveCodigoPostal.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "claveCodigoPostal_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setClaveCodigoPostal(claveCodigoPostal);
            }        	
        }
        
        if(claveEstado != null) {
            if (!claveEstado.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "claveEstado_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setClaveEstado(claveEstado);
            }        	
        }
        
        if(claveCiudad != null) {
            if (!claveCiudad.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "claveCiudad_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setClaveCiudad(claveCiudad);
            }        	
        }
    	
        if(claveColonia != null) {
            if (!claveColonia.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "claveColonia_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setClaveColonia(claveColonia);
            }        	
        }
        
        if(antiguedadAnios != null) {
            if (!antiguedadAnios.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "antiguedadAnios_tipo_dato_invalido|";
            }else {
                datosGeneralesSubprimeBean.setAntiguedadAnios(antiguedadAnios);
            }        	
        }
        
        if(antiguedadMeses != null) {
            if (!antiguedadMeses.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "antiguedadMeses_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setAntiguedadMeses(antiguedadMeses);
            }        	
        }
        
        if(ladaCelular != null) {
            if (!ladaCelular.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "ladaCelular_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setLadaCelular(ladaCelular);
            }        	
        }
    	
        if(celularNumero != null) {
            if (!celularNumero.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "celularNumero_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCelularNumero(celularNumero);
            }        	
        }
        
        if(idDatosPerNivel != null) {
            if (!idDatosPerNivel.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "idDatosPerNivel_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setIdDatosPerNivel(idDatosPerNivel);
            }        	
        }
        
        if(cveTarifa != null) {
            if (!cveTarifa.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "cveTarifa_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCveTarifa(cveTarifa);
            }        	
        }
        
        if(plazo != null) {
            if (!plazo.toString().matches("\\d+")) {
            	faltantesTipoDatoGenerales += "plazo_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setPlazo(plazo);
            }        	
        }
        
        if(localizador != null) {
            if (!localizador.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoGenerales += "localizador_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setLocalizador(localizador);
            }        	
        }
        
        if(asistenciaIntegral != null) {
            if (!asistenciaIntegral.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoGenerales += "asistenciaIntegral_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setAsistenciaIntegral(asistenciaIntegral);
            }        	
        }
        
        if(garantiaEstetica != null) {
            if (!garantiaEstetica.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoGenerales += "garantiaEstetica_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setGarantiaEstetica(garantiaEstetica);
            }        	
        }
        
        if(ceroDeducible != null) {
            if (!ceroDeducible.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoGenerales += "ceroDeducible_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCeroDeducible(ceroDeducible);
            }        	
        }
        
        if(llantaRinLlaves != null) {
            if (!llantaRinLlaves.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoGenerales += "llantaRinLlaves_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setLlantaRinLlaves(llantaRinLlaves);
            }        	
        }
        
        if(asistenciaFuneraria != null) {
            if (!asistenciaFuneraria.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoGenerales += "asistenciaFuneraria_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setAsistenciaFuneraria(asistenciaFuneraria);
            }        	
        }
        
        if(carCover != null) {
            if (!carCover.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoGenerales += "carCover_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setCarCover(carCover);
            }        	
        }
        
        if(seguroAuto != null) {
            if (!seguroAuto.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoGenerales += "seguroAuto_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setSeguroAuto(seguroAuto);
            }        	
        }
        
        if(seguroVida != null) {
            if (!seguroVida.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoGenerales += "seguroVida_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setSeguroVida(seguroVida);
            }        	
        }
        
        if(aseguradoraAuto != null) {
            if (!aseguradoraAuto.toString().matches("[\\p{L} ]+")) {
            	faltantesTipoDatoGenerales += "aseguradoraAuto_tipo_dato_invalido|";
            }else {
            	datosGeneralesSubprimeBean.setAseguradoraAuto(aseguradoraAuto);
            }        	
        }
        
        
        
        if(idRegimenFiscal != null) {
            if (!idRegimenFiscal.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "idRegimenFiscal_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setIdRegimenFiscal(idRegimenFiscal);
            }        	
        }
        
        if(cveProfesion != null) {
            if (!cveProfesion.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "cveProfesion_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setCveProfesion(cveProfesion);
            }        	
        }
    	
        
    	SimpleDateFormat formatoFechaInicioLaboral = new SimpleDateFormat("dd/MM/yyyy");
		formatoFechaInicioLaboral.setLenient(false);
		try {
		    formatoFechaInicioLaboral.parse(inicioLaboral);
		    datosLaboralesSubprimeBean.setInicioLaboral(Parser.mkDate(inicioLaboral));
		} catch (ParseException e) {
			faltantesTipoDatoLaborales += "fechaNacimiento_tipo_dato_invalido|";
		}
        
        if(idClienteEmpleado != null) {
            if (!idClienteEmpleado.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "idClienteEmpleado_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setIdClienteEmpleado(idClienteEmpleado);
            }        	
        }
        
        if(idEmpleoInegi != null) {
            if (!idEmpleoInegi.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "idEmpleoInegi_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setIdEmpleoInegi(idEmpleoInegi);
            }        	
        }
        
        if(idActividadEcoCnbv != null) {
            if (!idActividadEcoCnbv.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "idActividadEcoCnbv_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setIdActividadEcoCnbv(idActividadEcoCnbv);
            }        	
        }
    	
    	SimpleDateFormat formatoFechaContratoActual = new SimpleDateFormat("dd/MM/yyyy");
		formatoFechaContratoActual.setLenient(false);
		try {
		    formatoFechaContratoActual.parse(fechaContratoActual);
		    datosLaboralesSubprimeBean.setFechaContratoActual(Parser.mkDate(fechaContratoActual));
		} catch (ParseException e) {
			faltantesTipoDatoLaborales += "fechaContratoActual_tipo_dato_invalido|";
		}
    	
        if(cveContrato != null) {
            if (!cveContrato.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "cveContrato_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setCveContrato(cveContrato);
            }        	
        }
    	
    	datosLaboralesSubprimeBean.setPuesto(puesto);
    	datosLaboralesSubprimeBean.setEmpresa(empresa);
    	
        if(cveActividad != null) {
            if (!cveActividad.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "cveActividad_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setCveActividad(cveActividad);
            }        	
        }
        
        if(idCatSectorEmpresa != null) {
            if (!idCatSectorEmpresa.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "idCatSectorEmpresa_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setIdCatSectorEmpresa(idCatSectorEmpresa);
            }        	
        }
    	
    	datosLaboralesSubprimeBean.setActividadPrincipal(actividadPrincipal);
    	datosLaboralesSubprimeBean.setEmailLaborales(email);
    	
        if(antiguedadAniosLaborales != null) {
            if (!antiguedadAniosLaborales.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "antiguedadAniosLaborales_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setAntiguedadAniosLaborales(antiguedadAniosLaborales);
            }        	
        }
    	
        if(antiguedadMesesLaborales != null) {
            if (!antiguedadMesesLaborales.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "antiguedadMesesLaborales_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setAntiguedadMesesLaborales(antiguedadMesesLaborales);
            }        	
        }
        
        if(cveTipoCalleLaborales != null) {
            if (!cveTipoCalleLaborales.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "cveTipoCalleLaborales_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setCveTipoCalleLaborales(cveTipoCalleLaborales);
            }        	
        }
        
    	datosLaboralesSubprimeBean.setNombreCalleLaborales(nombreCalleLaborales);
    	datosLaboralesSubprimeBean.setNumExternoLaborales(numExternoLaborales);
    	datosLaboralesSubprimeBean.setNumInternoLaborales(numInternoLaborales);
    	
        if(claveCodigoPostalLaborales != null) {
            if (!claveCodigoPostalLaborales.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "claveCodigoPostalLaborales_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setClaveCodigoPostalLaborales(claveCodigoPostalLaborales);
            }        	
        }
        
        if(claveEstadoLaborales != null) {
            if (!claveEstadoLaborales.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "claveEstadoLaborales_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setClaveEstadoLaborales(claveEstadoLaborales);
            }        	
        }
        
        if(claveCiudadLaborales != null) {
            if (!claveCiudadLaborales.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "claveCiudadLaborales_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setClaveCiudadLaborales(claveCiudadLaborales);
            }        	
        }
        
        if(claveColoniaLaborales != null) {
            if (!claveColoniaLaborales.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "claveColoniaLaborales_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setClaveColoniaLaborales(claveColoniaLaborales);
            }        	
        }
        
        if(ladaOficina != null) {
            if (!ladaOficina.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "ladaOficina_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setLadaOficina(ladaOficina);
            }        	
        }
    	
        if(oficinaNumero != null) {
            if (!oficinaNumero.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "oficinaNumero_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setOficinaNumero(oficinaNumero);
            }        	
        }
        
        if(oficinaExt != null) {
            if (!oficinaExt.toString().matches("\\d+")) {
            	faltantesTipoDatoLaborales += "oficinaExt_tipo_dato_invalido|";
            }else {
            	datosLaboralesSubprimeBean.setOficinaExt(oficinaExt);
            }        	
        }
        
        if(bruto != null) {
            if (!bruto.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoEconomicos += "bruto_tipo_dato_invalido|";
            }else {
            	datosEconomicosSubprimeBean.setBruto(bruto);
            }        	
        }
        
        if(neto != null) {
            if (!neto.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoEconomicos += "Neto_tipo_dato_invalido|";
            }else {
            	datosEconomicosSubprimeBean.setNeto(neto);
            }        	
        }
    	
        if(egresoMensualFijo != null) {
            if (!egresoMensualFijo.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoEconomicos += "egresoMensualFijo_tipo_dato_invalido|";
            }else {
            	datosEconomicosSubprimeBean.setEgresoMensualFijo(egresoMensualFijo);
            }        	
        }
        
        if(egresoAlquilerHipoteca != null) {
            if (!egresoAlquilerHipoteca.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoEconomicos += "egresoAlquilerHipoteca_tipo_dato_invalido|";
            }else {
            	datosEconomicosSubprimeBean.setEgresoAlquilerHipoteca(egresoAlquilerHipoteca);
            }        	
        }
        
        if(variable != null) {
            if (!variable.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoEconomicos += "variable_tipo_dato_invalido|";
            }else {
            	datosEconomicosSubprimeBean.setVariable(variable);
            }        	
        }
        
    	datosEconomicosSubprimeBean.setConceptoVariable(conceptoVariable);
    	
        if(otrosIngresos != null) {
            if (!otrosIngresos.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoEconomicos += "otrosIngresos_tipo_dato_invalido|";
            }else {
            	datosEconomicosSubprimeBean.setOtrosIngresos(otrosIngresos);
            }        	
        }
    	
    	datosEconomicosSubprimeBean.setConceptoOtrosIngresos(conceptoOtrosIngresos);
    	
    	if(vehiculoPropio != null) {
            if (!vehiculoPropio.toString().matches("[a-zA-Z]+")) {
            	faltantesTipoDatoEconomicos += "vehiculoPropio_tipo_dato_invalido|";
            }else {
            	datosEconomicosSubprimeBean.setVehiculoPropio(vehiculoPropio);
            }    		
    	}
    	
    	datosEconomicosSubprimeBean.setVehiculoPropioDescripcion(vehiculoPropioDescripcion);
    	
        if(valorPatrimonio != null) {
            if (!valorPatrimonio.toString().matches("^-?\\d+(\\.\\d+)?$")) {
            	faltantesTipoDatoEconomicos += "valorPatrimonio_tipo_dato_invalido|";
            }else {
            	datosEconomicosSubprimeBean.setValorPatrimonio(valorPatrimonio);
            }        	
        }
    	
    	datosEconomicosSubprimeBean.setValorPatrimonioDescripcion(valorPatrimonioDescripcion);
    	
        if(idOrigenRecursos != null) {
            if (!idOrigenRecursos.toString().matches("\\d+")) {
            	faltantesTipoDatoEconomicos += "idOrigenRecursos_tipo_dato_invalido|";
            }else {
            	datosEconomicosSubprimeBean.setIdOrigenRecursos(idOrigenRecursos);
            }        	
        }
    	
    	datosEconomicosSubprimeBean.setEfirma(efirma);
    	
    	if(paternoReferenciaUno != null) {
            if (!paternoReferenciaUno.toString().matches("[\\p{L} ]+")) {
            	faltantesTipoDatoRefPersonalesUno += "paternoReferenciaUno_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesUnoSubprimeBean.setPaternoReferenciaUno(paternoReferenciaUno);
            }    		
    	}
    	
    	if(maternoReferenciaUno != null) {
            if (!maternoReferenciaUno.toString().matches("[\\p{L} ]+")) {
            	faltantesTipoDatoRefPersonalesUno += "maternoReferenciaUno_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesUnoSubprimeBean.setMaternoReferenciaUno(maternoReferenciaUno);
            }    		
    	}
    	
    	if(nombreReferenciaUno != null) {
            if (!nombreReferenciaUno.toString().matches("[\\p{L} ]+")) {
            	faltantesTipoDatoRefPersonalesUno += "nombreReferenciaUno_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesUnoSubprimeBean.setNombreReferenciaUno(nombreReferenciaUno);
            }    		
    	}
    	
        if(aniosConocerloReferenciaUno != null) {
            if (!aniosConocerloReferenciaUno.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesUno += "aniosConocerloReferenciaUno_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesUnoSubprimeBean.setAniosConocerloReferenciaUno(aniosConocerloReferenciaUno);
            }        	
        }
    	
        if(cveParentescoReferenciaUno != null) {
            if (!cveParentescoReferenciaUno.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesUno += "cveParentescoReferenciaUno_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesUnoSubprimeBean.setCveParentescoReferenciaUno(cveParentescoReferenciaUno);
            }        	
        }
        
        if(ladaReferenciaUno != null) {
            if (!ladaReferenciaUno.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesUno += "ladaReferenciaUno_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesUnoSubprimeBean.setLadaReferenciaUno(ladaReferenciaUno);
            }        	
        }
        
        if(numeroReferenciaUno != null) {
            if (!numeroReferenciaUno.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesUno += "numeroReferenciaUno_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesUnoSubprimeBean.setNumeroReferenciaUno(numeroReferenciaUno);
            }        	
        }
        
        if(extensionReferenciaUno != null) {
            if (!extensionReferenciaUno.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesUno += "extensionReferenciaUno_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesUnoSubprimeBean.setExtensionReferenciaUno(extensionReferenciaUno);
            }        	
        }
        
        if(cveTipoTelefonoReferenciaUno != null) {
            if (!cveTipoTelefonoReferenciaUno.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesUno += "cveTipoTelefonoReferenciaUno_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesUnoSubprimeBean.setCveTipoTelefonoReferenciaUno(cveTipoTelefonoReferenciaUno);
            }        	
        }
        
    	if(paternoReferenciaDos != null) {
            if (!paternoReferenciaDos.toString().matches("[\\p{L} ]+")) {
            	faltantesTipoDatoRefPersonalesDos += "paternoReferenciaDos_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesDosSubprimeBean.setPaternoReferenciaDos(paternoReferenciaDos);
            }    		
    	}
    	
    	if(maternoReferenciaDos != null) {
            if (!maternoReferenciaDos.toString().matches("[\\p{L} ]+")) {
            	faltantesTipoDatoRefPersonalesDos += "maternoReferenciaDos_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesDosSubprimeBean.setMaternoReferenciaDos(maternoReferenciaDos);
            }    		
    	}
    	
    	if(nombreReferenciaDos != null) {
            if (!nombreReferenciaDos.toString().matches("[\\p{L} ]+")) {
            	faltantesTipoDatoRefPersonalesDos += "nombreReferenciaDos_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesDosSubprimeBean.setNombreReferenciaDos(nombreReferenciaDos);
            }    		
    	}
    	
        if(aniosConocerloReferenciaDos != null) {
            if (!aniosConocerloReferenciaDos.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesDos += "aniosConocerloReferenciaDos_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesDosSubprimeBean.setAniosConocerloReferenciaDos(aniosConocerloReferenciaDos);
            }        	
        }
    	
        if(cveParentescoReferenciaDos != null) {
            if (!cveParentescoReferenciaDos.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesDos += "cveParentescoReferenciaDos_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesDosSubprimeBean.setCveParentescoReferenciaDos(cveParentescoReferenciaDos);
            }        	
        }
        
        if(ladaReferenciaDos != null) {
            if (!ladaReferenciaDos.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesDos += "ladaReferenciaDos_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesDosSubprimeBean.setLadaReferenciaDos(ladaReferenciaDos);
            }        	
        }
        
        if(numeroReferenciaDos != null) {
            if (!numeroReferenciaDos.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesDos += "numeroReferenciaDos_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesDosSubprimeBean.setNumeroReferenciaDos(numeroReferenciaDos);
            }        	
        }
        
        if(extensionReferenciaDos != null) {
            if (!extensionReferenciaDos.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesDos += "extensionReferenciaDos_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesDosSubprimeBean.setExtensionReferenciaDos(extensionReferenciaDos);
            }        	
        }
        
        if(cveTipoTelefonoReferenciaDos != null) {
            if (!cveTipoTelefonoReferenciaDos.toString().matches("\\d+")) {
            	faltantesTipoDatoRefPersonalesDos += "cveTipoTelefonoReferenciaDos_tipo_dato_invalido|";
            }else {
            	datosRefPersonalesDosSubprimeBean.setCveTipoTelefonoReferenciaDos(cveTipoTelefonoReferenciaDos);
            }        	
        }
        
        if(idDocumento != null) {
            if (!idDocumento.toString().matches("\\d+")) {
            	faltantesTipoDatoDocumentos += "idDocumento_tipo_dato_invalido|";
            }else {
            	datosDocumentosSubprimeBean.setIdDocumento(idDocumento);
            }        	
        }
    	
        datosDocumentosSubprimeBean.setNumeroIdentificacion(numeroIdentificacion);
        
    	SimpleDateFormat formatoFechaExpiracion = new SimpleDateFormat("dd/MM/yyyy");
    	formatoFechaExpiracion.setLenient(false);
        try {
        	formatoFechaExpiracion.parse(fechaExpiracion);
        	datosDocumentosSubprimeBean.setFechaExpiracion(Parser.mkDate(fechaExpiracion));
        } catch (ParseException e) {
        	faltantesTipoDatoDocumentos += "fechaExpiracion_tipo_dato_invalido|";
        }
        
        
        if(idDescripcion != null) {
            if (!idDescripcion.toString().matches("\\d+")) {
            	faltantesTipoDatoVehiculo += "idDescripcion_tipo_dato_invalido|";
            }else {
            	datosVehiculoSubprimeBean.setIdDescripcion(idDescripcion);
            }        	
        }
    	
    	datosVehiculoSubprimeBean.setDescripcionCompletaVehiculo(descripcionCompletaVehiculo);
    	
        if(idTipoBroker != null) {
            if (!idTipoBroker.toString().matches("\\d+")) {
            	faltantesTipoDatoVehiculo += "idTipoBroker_tipo_dato_invalido|";
            }else {
            	datosVehiculoSubprimeBean.setIdTipoBroker(idTipoBroker);
            }        	
        }
    	
    	if(nuevoUsado != null) {
            if (!nuevoUsado.toString().matches("[a-zA-Z]+")) {
            	faltantesTipoDatoVehiculo += "nuevoUsado_tipo_dato_invalido|";
            }else {
            	datosVehiculoSubprimeBean.setNuevoUsado(nuevoUsado);
            }    		
    	}
    	
        if(cveTipoVehiculo != null) {
            if (!cveTipoVehiculo.toString().matches("\\d+")) {
            	faltantesTipoDatoVehiculo += "cveTipoVehiculo_tipo_dato_invalido|";
            }else {
            	datosVehiculoSubprimeBean.setCveTipoVehiculo(cveTipoVehiculo);
            }        	
        }
        
        if(cveUsoVehiculo != null) {
            if (!cveUsoVehiculo.toString().matches("\\d+")) {
            	faltantesTipoDatoVehiculo += "cveUsoVehiculo_tipo_dato_invalido|";
            }else {
            	datosVehiculoSubprimeBean.setCveUsoVehiculo(cveUsoVehiculo);
            }        	
        }
        
        ////////////////////////////////////////////AVALES
        
        if(activarAval == true) {
        	
        	
            if(cveParentescoAval != null) {
                if (!cveParentescoAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "cveParentesco_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setCveParentescoAval(cveParentescoAval);
                }        	
            }
        	
           	if(paternoAval != null) {
                if (!paternoAval.toString().matches("[\\p{L} ]+")) {
                	faltantesTipoDatoGeneralesAval += "paterno_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setPaternoAval(paternoAval);
                }    		
        	}
        	
        	if(maternoAval != null) {
                if (!maternoAval.toString().matches("[\\p{L} ]+")) {
                	faltantesTipoDatoGeneralesAval += "materno_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setMaternoAval(maternoAval);
                }    		
        	}
        	
        	if(nombreAval != null) {
                if (!nombreAval.toString().matches("[\\p{L} ]+")) {
                	faltantesTipoDatoGeneralesAval += "nombre_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setNombreAval(nombreAval);
                }    		
        	}
        	
        	SimpleDateFormat formatoFechaCacimientoAval = new SimpleDateFormat("dd/MM/yyyy");
        	formatoFechaCacimientoAval.setLenient(false);
            try {
                formatoFechaCacimientoAval.parse(fechaNacimientoAval);
                datosGeneralesAvalSubprimeBean.setFechaNacimientoAval(Parser.mkDate(fechaNacimientoAval));
            } catch (ParseException e) {
            	faltantesTipoDatoGeneralesAval += "fechaNacimiento_Aval_tipo_dato_invalido|";
            }
            
            if(rfcAval == null) {
            	faltantesTipoDatoGeneralesAval += "rfc_Aval_tipo_dato_invalido|";
            }
            
            if("".equals(rfcAval)) {
            	faltantesTipoDatoGeneralesAval += "rfc_Aval_tipo_dato_invalido|";
            }
            
            if(rfcAval != null) {
            	if(rfcAval.length() != 13) {
            		faltantesTipoDatoGeneralesAval += "rfc_Aval_tipo_dato_invalido|";
            	}else {
            		datosGeneralesAvalSubprimeBean.setRfcAval(rfcAval);
            	}
            }
            
        	if(datosGeneralesSubprimeBean.getRfc().trim().equals(datosGeneralesAvalSubprimeBean.getRfcAval().trim())) {
        		faltantesTipoDatoGeneralesAval += "rfc_Aval_debe_ser_diferente_al_rfc_titular|";
        	}
        	
        	if(sexoAval != null) {
                if (!sexoAval.toString().matches("[a-zA-Z]+")) {
                	faltantesTipoDatoGeneralesAval += "sexo_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setSexoAval(sexoAval);
                }    		
        	}
        	
        	if(cveEdoCivilAval != null) {
                if (!cveEdoCivilAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "cveEdoCivil_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setCveEdoCivilAval(cveEdoCivilAval);
                }    		
        	}

            if(cveNacionalidadAval != null) {
                if (!cveNacionalidadAval.toString().matches("[a-zA-Z]+")) {
                	faltantesTipoDatoGeneralesAval += "cveNacionalidad_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setCveNacionalidadAval(cveNacionalidadAval);
                }        	
            }

            if(cveGradoEstudiosAval != null) {
                if (!cveGradoEstudiosAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "cveGradoEstudios_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setCveGradoEstudiosAval(cveGradoEstudiosAval);
                }        	
            }
            
            if(cveEstadoAval != null) {
                if (!cveEstadoAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "cveEstado_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setCveEstadoAval(cveEstadoAval);
                }
            }

            if(dependienteAval != null) {
                if (!dependienteAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "dependiente_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setDependienteAval(dependienteAval);
                }        	
            }
            
            
            if(curpAval == null) {
            	faltantesTipoDatoGeneralesAval += "curp_Aval_tipo_dato_invalido|";
            }
            
            if("".equals(curpAval)) {
            	faltantesTipoDatoGeneralesAval += "curp_Aval_tipo_dato_invalido|";
            }
            
            if(curpAval != null) {
            	if(curpAval.length() != 18) {
            		faltantesTipoDatoGeneralesAval += "curp_Aval_tipo_dato_invalido|";
            	}else {
            		datosGeneralesAvalSubprimeBean.setCurpAval(curpAval);
            	}
            }
            
            datosGeneralesAvalSubprimeBean.setEmailAval(emailAval);
            
            if(cveViviendaAval != null) {
                if (!cveViviendaAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "cveVivienda_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setCveViviendaAval(cveViviendaAval);
                }        	
            }
        	
        	if(ocupadoCargoSiNoAval != null) {
                if (!ocupadoCargoSiNoAval.toString().matches("[a-zA-Z]+")) {
                	faltantesTipoDatoGeneralesAval += "ocupadoCargoSiNo_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setOcupadoCargoSiNoAval(ocupadoCargoSiNoAval);
                }    		
        	}
        	
        	if(cargoAval != null) {
                if (!cargoAval.toString().matches("[a-zA-Z]+")) {
                	faltantesTipoDatoGeneralesAval += "cargo_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setCargoAval(cargoAval);
                }    		
        	}
        	
            if(cveTipoCalleAval != null) {
                if (!cveTipoCalleAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "cveTipoCalle_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setCveTipoCalleAval(cveTipoCalleAval);
                }        	
            }
            
            datosGeneralesAvalSubprimeBean.setNombreCalleAval(nombreCalleAval);
            datosGeneralesAvalSubprimeBean.setNumExternoAval(numExternoAval);
            datosGeneralesAvalSubprimeBean.setNumInternoAval(numInternoAval);
        	
            if(cveTipoCalleAval != null) {
                if (!cveTipoCalleAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "cveTipoCalle_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setCveTipoCalleAval(cveTipoCalleAval);
                }        	
            }
            
            if(idTiposDomiciliosAval != null) {
                if (!idTiposDomiciliosAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "idTiposDomicilios_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setIdTiposDomiciliosAval(idTiposDomiciliosAval);
                }        	
            }
        	
            if(claveCodigoPostalAval != null) {
                if (!claveCodigoPostalAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "claveCodigoPostal_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setClaveCodigoPostalAval(claveCodigoPostalAval);
                }        	
            }
            
            if(claveEstadoAval != null) {
                if (!claveEstadoAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "claveEstado_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setClaveEstadoAval(claveEstadoAval);
                }        	
            }
            
            if(claveCiudadAval != null) {
                if (!claveCiudadAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "claveCiudad_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setClaveCiudadAval(claveCiudadAval);
                }        	
            }
        	
            if(claveColoniaAval != null) {
                if (!claveColoniaAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "claveColonia_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setClaveColoniaAval(claveColoniaAval);
                }        	
            }
            
            if(antiguedadAniosAval != null) {
                if (!antiguedadAniosAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "antiguedadAnios_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setAntiguedadAniosAval(antiguedadAniosAval);
                }        	
            }
            
            if(antiguedadMesesAval != null) {
                if (!antiguedadMesesAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "antiguedadMeses_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setAntiguedadMesesAval(antiguedadMesesAval);
                }        	
            }
            
            if(ladaCelularAval != null) {
                if (!ladaCelularAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "ladaCelular_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setLadaCelularAval(ladaCelularAval);
                }        	
            }
        	
            if(celularNumeroAval != null) {
                if (!celularNumeroAval.toString().matches("\\d+")) {
                	faltantesTipoDatoGeneralesAval += "celularNumero_Aval_tipo_dato_invalido|";
                }else {
                	datosGeneralesAvalSubprimeBean.setCelularNumeroAval(celularNumeroAval);
                }        	
            }
            
            if(idRegimenFiscalAval != null) {
                if (!idRegimenFiscalAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "idRegimenFiscal_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setIdRegimenFiscalAval(idRegimenFiscalAval);
                }        	
            }
            
            if(cveProfesionAval != null) {
                if (!cveProfesionAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "cveProfesion_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setCveProfesionAval(cveProfesionAval);
                }        	
            }
        	
        	SimpleDateFormat formatoFechaInicioLaboralAval = new SimpleDateFormat("dd/MM/yyyy");
    		formatoFechaInicioLaboralAval.setLenient(false);
    		try {
    		    formatoFechaInicioLaboralAval.parse(inicioLaboralAval);
    		    datosLaboralesAvalSubprimeBean.setInicioLaboralAval(Parser.mkDate(inicioLaboralAval));
    		} catch (ParseException e) {
    			faltantesTipoDatoLaboralesAval += "fechaNacimiento_Aval_tipo_dato_invalido|";
    		}
            
            if(idClienteEmpleadoAval != null) {
                if (!idClienteEmpleadoAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "idClienteEmpleado_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setIdClienteEmpleadoAval(idClienteEmpleadoAval);
                }        	
            }
            
            if(idEmpleoInegiAval != null) {
                if (!idEmpleoInegiAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "idEmpleoInegi_tipo_Aval_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setIdEmpleoInegiAval(idEmpleoInegiAval);
                }        	
            }
            
            if(idActividadEcoCnbvAval != null) {
                if (!idActividadEcoCnbvAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "idActividadEcoCnbv_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setIdActividadEcoCnbvAval(idActividadEcoCnbvAval);
                }        	
            }
        	
        	SimpleDateFormat formatoFechaContratoActualAval = new SimpleDateFormat("dd/MM/yyyy");
    		formatoFechaContratoActualAval.setLenient(false);
    		try {
    		    formatoFechaContratoActualAval.parse(fechaContratoActualAval);
    		    datosLaboralesAvalSubprimeBean.setFechaContratoActualAval(Parser.mkDate(fechaContratoActualAval));
    		} catch (ParseException e) {
    			faltantesTipoDatoLaboralesAval += "fechaContratoActual_Aval_tipo_dato_invalido|";
    		}
        	
            if(cveContratoAval != null) {
                if (!cveContratoAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "cveContrato_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setCveContratoAval(cveContratoAval);
                }        	
            }
        	
            datosLaboralesAvalSubprimeBean.setPuestoAval(puestoAval);
            datosLaboralesAvalSubprimeBean.setEmpresaAval(empresaAval);
        	
            if(cveActividadAval != null) {
                if (!cveActividadAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "cveActividad_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setCveActividadAval(cveActividadAval);
                }        	
            }
            
            if(idCatSectorEmpresaAval != null) {
                if (!idCatSectorEmpresaAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "idCatSectorEmpresa_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setIdCatSectorEmpresaAval(idCatSectorEmpresaAval);
                }        	
            }
        	
            datosLaboralesAvalSubprimeBean.setActividadPrincipalAval(actividadPrincipalAval);
            datosLaboralesAvalSubprimeBean.setEmailAval(emailAval);
        	
            if(antiguedadAniosLaboralesAval != null) {
                if (!antiguedadAniosLaboralesAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "antiguedadAniosLaborales_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setAntiguedadAniosLaboralesAval(antiguedadAniosLaboralesAval);
                }        	
            }
        	
            if(antiguedadMesesLaboralesAval != null) {
                if (!antiguedadMesesLaboralesAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "antiguedadMesesLaborales_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setAntiguedadMesesLaboralesAval(antiguedadMesesLaboralesAval);
                }        	
            }
            
            if(cveTipoCalleLaboralesAval != null) {
                if (!cveTipoCalleLaboralesAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "cveTipoCalleLaborales_tipo_Aval_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setCveTipoCalleLaboralesAval(cveTipoCalleLaboralesAval);
                }        	
            }
            
            datosLaboralesAvalSubprimeBean.setNombreCalleLaboralesAval(nombreCalleLaboralesAval);
            datosLaboralesAvalSubprimeBean.setNumExternoLaboralesAval(numExternoLaboralesAval);
            datosLaboralesAvalSubprimeBean.setNumInternoLaboralesAval(numInternoLaboralesAval);
        	
            if(claveCodigoPostalLaboralesAval != null) {
                if (!claveCodigoPostalLaboralesAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "claveCodigoPostalLaborales_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setClaveCodigoPostalLaboralesAval(claveCodigoPostalLaboralesAval);
                }        	
            }
            
            if(claveEstadoLaboralesAval != null) {
                if (!claveEstadoLaboralesAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "claveEstadoLaborales_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setClaveEstadoLaboralesAval(claveEstadoLaboralesAval);
                }        	
            }
            
            if(claveCiudadLaboralesAval != null) {
                if (!claveCiudadLaboralesAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "claveCiudadLaborales_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setClaveCiudadLaboralesAval(claveCiudadLaboralesAval);
                }        	
            }
            
            if(claveColoniaLaboralesAval != null) {
                if (!claveColoniaLaboralesAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "claveColoniaLaborales_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setClaveColoniaLaboralesAval(claveColoniaLaboralesAval);
                }        	
            }
            
            if(ladaOficinaAval != null) {
                if (!ladaOficinaAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "ladaOficina_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setLadaOficinaAval(ladaOficinaAval);
                }        	
            }
        	
            if(oficinaNumeroAval != null) {
                if (!oficinaNumeroAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "oficinaNumero_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setOficinaNumeroAval(oficinaNumeroAval);
                }        	
            }
            
            if(oficinaExtAval != null) {
                if (!oficinaExtAval.toString().matches("\\d+")) {
                	faltantesTipoDatoLaboralesAval += "oficinaExt_Aval_tipo_dato_invalido|";
                }else {
                	datosLaboralesAvalSubprimeBean.setOficinaExtAval(oficinaExtAval);
                }        	
            }
            
            if(brutoAval != null) {
                if (!brutoAval.toString().matches("^-?\\d+(\\.\\d+)?$")) {
                	faltantesTipoDatoEconomicosAval += "bruto_Aval_tipo_dato_invalido|";
                }else {
                	datosEconomicosAvalSubprimeBean.setBrutoAval(brutoAval);
                }        	
            }
            
            if(netoAval != null) {
                if (!netoAval.toString().matches("^-?\\d+(\\.\\d+)?$")) {
                	faltantesTipoDatoEconomicosAval += "Neto_Aval_tipo_dato_invalido|";
                }else {
                	datosEconomicosAvalSubprimeBean.setNetoAval(netoAval);
                }        	
            }
        	
            if(egresoMensualFijoAval != null) {
                if (!egresoMensualFijoAval.toString().matches("^-?\\d+(\\.\\d+)?$")) {
                	faltantesTipoDatoEconomicosAval += "egresoMensualFijo_Aval_tipo_dato_invalido|";
                }else {
                	datosEconomicosAvalSubprimeBean.setEgresoMensualFijoAval(egresoMensualFijoAval);
                }        	
            }
            
            if(egresoAlquilerHipotecaAval != null) {
                if (!egresoAlquilerHipotecaAval.toString().matches("^-?\\d+(\\.\\d+)?$")) {
                	faltantesTipoDatoEconomicosAval += "egresoAlquilerHipoteca_Aval_tipo_dato_invalido|";
                }else {
                	datosEconomicosAvalSubprimeBean.setEgresoAlquilerHipotecaAval(egresoAlquilerHipotecaAval);
                }        	
            }
            
            if(variableAval != null) {
                if (!variableAval.toString().matches("^-?\\d+(\\.\\d+)?$")) {
                	faltantesTipoDatoEconomicosAval += "variable_Aval_tipo_dato_invalido|";
                }else {
                	datosEconomicosAvalSubprimeBean.setVariableAval(variableAval);
                }        	
            }
            
            datosEconomicosAvalSubprimeBean.setConceptoVariableAval(conceptoVariableAval);
        	
            if(otrosIngresosAval != null) {
                if (!otrosIngresosAval.toString().matches("^-?\\d+(\\.\\d+)?$")) {
                	faltantesTipoDatoEconomicosAval += "otrosIngresos_Aval_tipo_dato_invalido|";
                }else {
                	datosEconomicosAvalSubprimeBean.setOtrosIngresosAval(otrosIngresosAval);
                }        	
            }
        	
            datosEconomicosAvalSubprimeBean.setConceptoOtrosIngresosAval(conceptoOtrosIngresosAval);
        	
        	if(vehiculoPropioAval != null) {
                if (!vehiculoPropioAval.toString().matches("[a-zA-Z]+")) {
                	faltantesTipoDatoEconomicosAval += "vehiculoPropio_Aval_tipo_dato_invalido|";
                }else {
                	datosEconomicosAvalSubprimeBean.setVehiculoPropioAval(vehiculoPropioAval);
                }    		
        	}
        	
        	datosEconomicosAvalSubprimeBean.setVehiculoPropioDescripcionAval(vehiculoPropioDescripcionAval);
        	
            if(valorPatrimonioAval != null) {
                if (!valorPatrimonioAval.toString().matches("^-?\\d+(\\.\\d+)?$")) {
                	faltantesTipoDatoEconomicosAval += "valorPatrimonio_Aval_tipo_dato_invalido|";
                }else {
                	datosEconomicosAvalSubprimeBean.setValorPatrimonioAval(valorPatrimonioAval);
                }        	
            }
        	
            datosEconomicosAvalSubprimeBean.setValorPatrimonioDescripcionAval(valorPatrimonioDescripcionAval);
        	
            if(idOrigenRecursosAval != null) {
                if (!idOrigenRecursosAval.toString().matches("\\d+")) {
                	faltantesTipoDatoEconomicosAval += "idOrigenRecursos_Aval_tipo_dato_invalido|";
                }else {
                	datosEconomicosAvalSubprimeBean.setIdOrigenRecursosAval(idOrigenRecursosAval);
                }        	
            }
        	
            datosEconomicosAvalSubprimeBean.setEfirmaAval(efirmaAval);
            
            if(idDocumentoAval != null) {
                if (!idDocumentoAval.toString().matches("\\d+")) {
                	faltantesTipoDatoDocumentosAval += "idDocumento_Aval_tipo_dato_invalido|";
                }else {
                	datosDocumentosAvalSubprimeBean.setIdDocumentoAval(idDocumentoAval);
                }        	
            }
        	
            datosDocumentosAvalSubprimeBean.setNumeroIdentificacionAval(numeroIdentificacionAval);
            
        	SimpleDateFormat formatoFechaExpiracionAval = new SimpleDateFormat("dd/MM/yyyy");
        	formatoFechaExpiracionAval.setLenient(false);
            try {
            	formatoFechaExpiracionAval.parse(fechaExpiracionAval);
            	datosDocumentosAvalSubprimeBean.setFechaExpiracionAval(Parser.mkDate(fechaExpiracionAval));
            } catch (ParseException e) {
            	faltantesTipoDatoDocumentosAval += "fechaExpiracion_Aval_tipo_dato_invalido|";
            }
        	
        }
            
        

        if(activarExtranjero == true) {
            
            if(numIdentFiscal != null) {
                if (!numIdentFiscal.toString().matches("^[a-zA-Z0-9]+$")) {
                	faltantesTipoDatoExtranjero += "numIdentFiscal_tipo_dato_invalido|";
                }else {
                	datosExtranjeroSubprimeBean.setNumIdentFiscal(numIdentFiscal);
                }        	
            }
            
            if(cveNacionalidadExtranjero != null) {
                if (!cveNacionalidadExtranjero.toString().matches("[a-zA-Z]+")) {
                	faltantesTipoDatoExtranjero += "cveNacionalidadExtranjero_tipo_dato_invalido|";
                }else {
                	datosExtranjeroSubprimeBean.setCveNacionalidadExtranjero(cveNacionalidadExtranjero);
                }        	
            }
            
            if(numPasaporte != null) {
                if (!numPasaporte.toString().matches("^[a-zA-Z0-9]+$")) {
                	faltantesTipoDatoExtranjero += "numPasaporte_tipo_dato_invalido|";
                }else {
                	datosExtranjeroSubprimeBean.setNumPasaporte(numPasaporte);
                }        	
            }
            
            SimpleDateFormat formatoFechaVencimiPasap = new SimpleDateFormat("dd/MM/yyyy");
            formatoFechaVencimiPasap.setLenient(false);
            try {
            	formatoFechaVencimiPasap.parse(fechaVencimiPasap);
            	datosExtranjeroSubprimeBean.setFechaVencimiPasap(Parser.mkDate(fechaVencimiPasap));
            } catch (ParseException e) {
            	faltantesTipoDatoExtranjero += "fechaVencimiPasap_tipo_dato_invalido|";
            }
           
            
            if(residenciaEnPais != null) {
                if (!residenciaEnPais.toString().matches("^[a-zA-Z0-9]+$")) {
                	faltantesTipoDatoExtranjero += "residenciaEnPais_tipo_dato_invalido|";
                }else {
                	
                	if("SI".equals(residenciaEnPais) || "NO".equals(residenciaEnPais)) {
                    	datosExtranjeroSubprimeBean.setResidenciaEnPais(residenciaEnPais);
                	}else {
                		faltantesTipoDatoExtranjero += "residenciaEnPais_tipo_dato_invalido|";
                	}
                }        	
            }
            
            if(idTipoResidencia != null) {
                if (!idTipoResidencia.toString().matches("\\d+")) {
                	faltantesTipoDatoExtranjero += "idTipoResidencia_tipo_dato_invalido|";
                }else {
                	datosExtranjeroSubprimeBean.setIdTipoResidencia(idTipoResidencia);
                }        	
            }
            
            if(aniosResidenciaExtranjero != null) {
                if (!aniosResidenciaExtranjero.toString().matches("\\d+")) {
                	faltantesTipoDatoExtranjero += "aniosResidenciaExtranjero_tipo_dato_invalido|";
                }else {
                	datosExtranjeroSubprimeBean.setAniosResidenciaExtranjero(aniosResidenciaExtranjero);
                }        	
            }
            
            if(idDocumentoMigratorio != null) {
                if (!idDocumentoMigratorio.toString().matches("\\d+")) {
                	faltantesTipoDatoExtranjero += "idDocumentoMigratorio_tipo_dato_invalido|";
                }else {
                	datosExtranjeroSubprimeBean.setIdDocumentoMigratorio(idDocumentoMigratorio);
                }        	
            }
            
            if(numeroDocumMigratorio != null) {
                if (!numeroDocumMigratorio.toString().matches("^[a-zA-Z0-9]+$")) {
                	faltantesTipoDatoExtranjero += "numeroDocumMigratorio_tipo_dato_invalido|";
                }else {
                	datosExtranjeroSubprimeBean.setNumeroDocumMigratorio(numeroDocumMigratorio);
                }        	
            }
            
            SimpleDateFormat formatoFechaVencimiFormaMig = new SimpleDateFormat("dd/MM/yyyy");
            formatoFechaVencimiFormaMig.setLenient(false);
            try {
            	formatoFechaVencimiFormaMig.parse(fechaVencimiFormaMig);
            	datosExtranjeroSubprimeBean.setFechaVencimiFormaMig(Parser.mkDate(fechaVencimiFormaMig));
            } catch (ParseException e) {
            	faltantesTipoDatoExtranjero += "fechaVencimiFormaMig_tipo_dato_invalido|";
            }
            
            if(estadoExtranjero != null) {
                if (!estadoExtranjero.toString().matches("^[A-Za-z¡…Õ”⁄·ÈÌÛ˙‹¸—Ò ]+$")) {
                	faltantesTipoDatoExtranjero += "estadoExtranjero_tipo_dato_invalido|";
                }else {
                	datosExtranjeroSubprimeBean.setEstadoExtranjero(estadoExtranjero);
                }        	
            }
        }
        
        if(activarAval == false) {
        	
        	if(activarExtranjero == true) {
        		
            	if(!"".equals(faltantesTipoDatoGenerales) || !"".equals(faltantesTipoDatoLaborales) || !"".equals(faltantesTipoDatoEconomicos) || 
            			!"".equals(faltantesTipoDatoRefPersonalesUno) || !"".equals(faltantesTipoDatoRefPersonalesDos) ||
            			!"".equals(faltantesTipoDatoDocumentos) || !"".equals(faltantesTipoDatoVehiculo) ||
            			!"".equals(faltantesTipoDatoExtranjero)) {
            		
            		cliente.setFaltantesDatosGenerales(faltantesTipoDatoGenerales);
            		cliente.setFaltantesDatosLaborales(faltantesTipoDatoLaborales);
            		cliente.setFaltantesDatosEconomicos(faltantesTipoDatoEconomicos);
            		cliente.setFaltantesDatosPersonalesUno(faltantesTipoDatoRefPersonalesUno);
            		cliente.setFaltantesDatosPersonalesDos(faltantesTipoDatoRefPersonalesDos);
            		cliente.setFaltantesDatosDocumentos(faltantesTipoDatoDocumentos);
            		cliente.setFaltantesDatosVehiculo(faltantesTipoDatoVehiculo);
            		cliente.setFaltantesDatosExtranjero(faltantesTipoDatoExtranjero);
            		cliente.setMensajeResultado("no se guarda porque hay errores en tipo de datos");
            		
            		return Response.status(Status.CREATED).entity(cliente).build();//400
            	}  
        		
        	}else {
        		
            	if(!"".equals(faltantesTipoDatoGenerales) || !"".equals(faltantesTipoDatoLaborales) || !"".equals(faltantesTipoDatoEconomicos) || 
            			!"".equals(faltantesTipoDatoRefPersonalesUno) || !"".equals(faltantesTipoDatoRefPersonalesDos) ||
            			!"".equals(faltantesTipoDatoDocumentos) || !"".equals(faltantesTipoDatoVehiculo) || !"".equals(faltantesTipoDatoExtranjero)) {
            		
            		cliente.setFaltantesDatosGenerales(faltantesTipoDatoGenerales);
            		cliente.setFaltantesDatosLaborales(faltantesTipoDatoLaborales);
            		cliente.setFaltantesDatosEconomicos(faltantesTipoDatoEconomicos);
            		cliente.setFaltantesDatosPersonalesUno(faltantesTipoDatoRefPersonalesUno);
            		cliente.setFaltantesDatosPersonalesDos(faltantesTipoDatoRefPersonalesDos);
            		cliente.setFaltantesDatosDocumentos(faltantesTipoDatoDocumentos);
            		cliente.setFaltantesDatosVehiculo(faltantesTipoDatoVehiculo);
            		cliente.setFaltantesDatosExtranjero(faltantesTipoDatoExtranjero);
            		cliente.setMensajeResultado("no se guarda porque hay errores en tipo de datos");
            		
            		return Response.status(Status.CREATED).entity(cliente).build();//400
            	}  
        	}
           
        }else if(activarAval) {
        	
        	if(!"".equals(faltantesTipoDatoGenerales) || !"".equals(faltantesTipoDatoLaborales) || !"".equals(faltantesTipoDatoEconomicos) || 
        			!"".equals(faltantesTipoDatoRefPersonalesUno) || !"".equals(faltantesTipoDatoRefPersonalesDos) ||
        			!"".equals(faltantesTipoDatoDocumentos) || !"".equals(faltantesTipoDatoVehiculo) || !"".equals(faltantesTipoDatoExtranjero) ||
        			!"".equals(faltantesTipoDatoGeneralesAval) || !"".equals(faltantesTipoDatoLaboralesAval) || !"".equals(faltantesTipoDatoEconomicosAval) ||
        			!"".equals(faltantesTipoDatoDocumentosAval)) {
        		
        		cliente.setFaltantesDatosGenerales(faltantesTipoDatoGenerales);
        		cliente.setFaltantesDatosLaborales(faltantesTipoDatoLaborales);
        		cliente.setFaltantesDatosEconomicos(faltantesTipoDatoEconomicos);
        		cliente.setFaltantesDatosPersonalesUno(faltantesTipoDatoRefPersonalesUno);
        		cliente.setFaltantesDatosPersonalesDos(faltantesTipoDatoRefPersonalesDos);
        		cliente.setFaltantesDatosDocumentos(faltantesTipoDatoDocumentos);
        		cliente.setFaltantesDatosVehiculo(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosExtranjero(faltantesTipoDatoExtranjero);
        		cliente.setFaltantesDatosGeneralesAval(faltantesTipoDatoGeneralesAval);
        		cliente.setFaltantesDatosLaboralesAval(faltantesTipoDatoLaboralesAval);
        		cliente.setFaltantesDatosEconomicosAval(faltantesTipoDatoEconomicosAval);
        		cliente.setFaltantesDatosDocumentosAval(faltantesTipoDatoDocumentosAval);
        		cliente.setMensajeResultado("no se guarda porque hay errores en tipo de datos");
        		
        		return Response.status(Status.CREATED).entity(cliente).build();//400
        	}
        }


 
        try {
        	
        	String[] datosArray = aperturaConsultaManejador.guardarSolicitudParcialSubprime(datosGeneralesSubprimeBean,
        			datosLaboralesSubprimeBean,datosEconomicosSubprimeBean,datosRefPersonalesUnoSubprimeBean,
        			datosRefPersonalesDosSubprimeBean,datosDocumentosSubprimeBean,datosVehiculoSubprimeBean,datosExtranjeroSubprimeBean,
        			datosGeneralesAvalSubprimeBean,datosLaboralesAvalSubprimeBean,datosEconomicosAvalSubprimeBean,datosDocumentosAvalSubprimeBean,activarAval,activarExtranjero);
        	
        	Long contadorCiclo = SiafaConstantes.UNO_LONG;
        	String mensajeFormateado = "";
            for (String element : datosArray) {
             
                SubPrimeDatosApertura subPrimeDatosApertura= SubPrimeDatosApertura.getSubPrimeDatosAperturaById(contadorCiclo++);
    			switch (subPrimeDatosApertura) 
    			{
    				
			    	case SOLICITUD:
						cliente.setIdProsOper(Parser.mkLong(element));
						break;
    			    case DATOS_GENERALES:
    			    	mensajeFormateado = element.replace("+FALTANTES_GENERALES:", "");
    			    	mensajeFormateado = mensajeFormateado.replace("No se encontro colonia|", "");
    					cliente.setFaltantesDatosGenerales(mensajeFormateado.trim());
    					break;
    				case DATOS_LABORALES:
    			    	mensajeFormateado = element.replace("+FALTANTES_LABORALES:", "");
    			    	mensajeFormateado = mensajeFormateado.replace("No se encontro colonia|", "");
    					cliente.setFaltantesDatosLaborales(mensajeFormateado.trim());
    					break;
    				case DATOS_ECONOMICOS:
    			    	mensajeFormateado = element.replace("+FALTANTES_ECONOMICOS:", "");
    					cliente.setFaltantesDatosEconomicos(mensajeFormateado.trim());
    					break;
    				case DATOS_REF_PERSONALES_UNO:
    			    	mensajeFormateado = element.replace("+FALTANTES_REF_PER_UNO:", "");
    					cliente.setFaltantesDatosPersonalesUno(mensajeFormateado.trim());
    					break;		
    				case DATOS_REF_PERSONALES_DOS:
    			    	mensajeFormateado = element.replace("+FALTANTES_REF_PER_DOS:", "");
    					cliente.setFaltantesDatosPersonalesDos(mensajeFormateado.trim());
    					break;			
    				case DATOS_DOCUMENTOS:
    			    	mensajeFormateado = element.replace("+FALTANTES_DOCUMENTOS:", "");
    					cliente.setFaltantesDatosDocumentos(mensajeFormateado.trim());
    					break;			
    				case DATOS_VEHICULOS:
    			    	mensajeFormateado = element.replace("+FALTANTES_VEHICULO:", "");
    					cliente.setFaltantesDatosVehiculo(mensajeFormateado.trim());
    					break;
    				case DATOS_EXTRANJERO:
    			    	mensajeFormateado = element.replace("+FALTANTES_EXTRANJERO:", "");
    					cliente.setFaltantesDatosExtranjero(mensajeFormateado.trim());
    					break;		
    			    case DATOS_GENERALES_AVAL:
    			    	mensajeFormateado = element.replace("+FALTANTES_GENERALES_AVAL:", "");
    			    	mensajeFormateado = mensajeFormateado.replace("No se encontro coloniaAval|", "");
    					cliente.setFaltantesDatosGeneralesAval(mensajeFormateado.trim());
    					break;
    				case DATOS_LABORALES_AVAL:
    			    	mensajeFormateado = element.replace("+FALTANTES_LABORALES_AVAL:", "");
    			    	mensajeFormateado = mensajeFormateado.replace("No se encontro coloniaAval|", "");
    					cliente.setFaltantesDatosLaboralesAval(mensajeFormateado.trim());
    					break;
    				case DATOS_ECONOMICOS_AVAL:
    			    	mensajeFormateado = element.replace("+FALTANTES_ECONOMICOS_AVAL:", "");
    					cliente.setFaltantesDatosEconomicosAval(mensajeFormateado.trim());
    					break;
    				case DATOS_DOCUMENTOS_AVAL:
    			    	mensajeFormateado = element.replace("+FALTANTES_DOCUMENTOS_AVAL:", "");
    					cliente.setFaltantesDatosDocumentosAval(mensajeFormateado.trim());
    					break;		
					case MENSAJE_FINAL:
    					cliente.setMensajeResultado(element.trim());
    					break;
    			default:
    				break;
    			}
            }
        	
        	
		} catch (Exception e) {
			e.printStackTrace();
		}
        
        if(cliente.getIdProsOper()!=null) {
        	return Response.status(Status.CREATED).entity(cliente).build();
        }else {
        	return Response.status(Status.CREATED).entity(cliente).build();
        }
    }
    
    @PUT
    @Path("/consultar")
    @Produces(MediaType.APPLICATION_JSON)
    public  Response consultaSubprime(
    		@QueryParam("idProsOper") Long idProsOper,
    		//@HeaderParam("Authorization") String token,
    		@Context ServletContext servletContext) throws FinanMadridException{
    	
//        if (token == null || !tokens.containsKey(token) || tokens.get(token) < System.currentTimeMillis()) {
//            return Response.status(Response.Status.UNAUTHORIZED).entity("Invalid, expired, or missing token").build();
//        }
    	
		ApplicationContext ctx = 
                WebApplicationContextUtils.getWebApplicationContext(servletContext);
		aperturaConsultaManejador= (AperturaConsultaService) ctx.getBean("aperturaConsultaManejador",AperturaConsultaService.class);
        
    	SubprimeRespuesta cliente = new SubprimeRespuesta();
    	
    	Boolean encendido = aperturaConsultaManejador.consultarSubprimeEncendido();
    	if(!encendido) {
    		cliente.setMensajeResultado("el servicio de traspaso subprime esta desactivado");
    		return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
    	}
    	
    	String faltantesTipoDatoGenerales = "";
    	String faltantesTipoDatoLaborales = "";
    	String faltantesTipoDatoEconomicos = "";
    	String faltantesTipoDatoRefPersonalesUno = "";
    	String faltantesTipoDatoRefPersonalesDos = "";
    	String faltantesTipoDatoDocumentos = "";
    	String faltantesTipoDatoVehiculo = "";
    	
        if(idProsOper == null) {
        	cliente.setMensajeResultado("no existe numero de soicitud");
        	return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
        }
        
        if(idProsOper != null) {
            if (!idProsOper.toString().matches("\\d+")) {
        		cliente.setMensajeResultado("no existe numero de soicitud");
        		return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
            }        	
        }
        
        if(!aperturaConsultaManejador.consultarSolicitudSubprime(idProsOper)) {
    		cliente.setMensajeResultado("no existe numero de soicitud");
    		return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
        }
        
    	if(!"".equals(faltantesTipoDatoGenerales) || !"".equals(faltantesTipoDatoLaborales) || !"".equals(faltantesTipoDatoEconomicos) || 
    			!"".equals(faltantesTipoDatoRefPersonalesUno) || !"".equals(faltantesTipoDatoRefPersonalesDos) ||
    			!"".equals(faltantesTipoDatoDocumentos) || !"".equals(faltantesTipoDatoVehiculo)) {
    		
    		cliente.setFaltantesDatosGenerales(faltantesTipoDatoGenerales);
    		cliente.setFaltantesDatosLaborales(faltantesTipoDatoLaborales);
    		cliente.setFaltantesDatosEconomicos(faltantesTipoDatoEconomicos);
    		cliente.setFaltantesDatosPersonalesUno(faltantesTipoDatoRefPersonalesUno);
    		cliente.setFaltantesDatosPersonalesDos(faltantesTipoDatoRefPersonalesDos);
    		cliente.setFaltantesDatosDocumentos(faltantesTipoDatoDocumentos);
    		cliente.setFaltantesDatosVehiculo(faltantesTipoDatoVehiculo);
    		cliente.setMensajeResultado("no se guarda porque hay errores en tipo de datos");
    		
    		return Response.status(Status.BAD_REQUEST).entity(cliente).build();//400
    	}
    	
        try {
        	Long solicitud = aperturaConsultaManejador.consultarExistenciaSolicitudSubprime(idProsOper);
        	
        	if(solicitud != null) {
        		cliente.setIdProsOper(solicitud);
        		cliente.setFaltantesDatosDocumentos(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosEconomicos(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosGenerales(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosLaborales(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosPersonalesDos(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosPersonalesUno(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosVehiculo(faltantesTipoDatoVehiculo);
        		cliente.setMensajeResultado("la solicitud "+solicitud+" se encuentra en finanmadrid");
        	}else {
        		cliente.setIdProsOper(null);
        		cliente.setFaltantesDatosDocumentos(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosEconomicos(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosGenerales(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosLaborales(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosPersonalesDos(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosPersonalesUno(faltantesTipoDatoVehiculo);
        		cliente.setFaltantesDatosVehiculo(faltantesTipoDatoVehiculo);
        		cliente.setMensajeResultado("la solicitud no se encuentra en finanmadrid");
        	}
        	
		} catch (Exception e) {
			e.printStackTrace();
		}
        
        if(cliente.getIdProsOper() !=null) {
        	return Response.status(Status.CREATED).entity(cliente).build();
        }else {
        	return Response.status(Status.NOT_FOUND).entity(cliente).build();
        }
    }
    
//    private static final Map<String, Long> tokens = new ConcurrentHashMap<>();
//    private static final String PREDEFINED_USER = "admin";
//    private static final String PREDEFINED_PASSWORD = "password";
//    private static final long TOKEN_EXPIRATION_TIME = 30 * 1000;//10 * 60 * 1000; // 10 minutos en milisegundos
//    
//    @POST
//    @Path("/login")
//    @Produces(MediaType.TEXT_PLAIN)
//    public Response login(@HeaderParam("Authorization") String authHeader) {
//        if (authHeader == null || !authHeader.startsWith("Basic ")) {
//            return Response.status(Response.Status.UNAUTHORIZED).entity("Missing or invalid Authorization header").build();
//        }
//        
//        String credentials = new String(DatatypeConverter.parseBase64Binary(authHeader.substring(6)));
//        String[] userPass = credentials.split(":");
//        if (userPass.length != 2 || !PREDEFINED_USER.equals(userPass[0]) || !PREDEFINED_PASSWORD.equals(userPass[1])) {
//            return Response.status(Response.Status.UNAUTHORIZED).entity("Invalid username or password").build();
//        }
//        
//        String token = generateRandomToken();
//        tokens.put(token, System.currentTimeMillis() + TOKEN_EXPIRATION_TIME);
//        return Response.ok(token).build();
//    }
//  
//    private String generateRandomToken() {
//        SecureRandom random = new SecureRandom();
//        byte[] bytes = new byte[24];
//        random.nextBytes(bytes);
//        return DatatypeConverter.printBase64Binary(bytes);
//    }

    
	public void setAperturaConsultaManejador(AperturaConsultaService aperturaConsultaManejador) {
		this.aperturaConsultaManejador = aperturaConsultaManejador;
	}
    
}