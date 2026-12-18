package finanmadrid.dominio.apertura.consultas;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.apertura.panelSolar.DatosAccionistasMoralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosDocumentosAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosDocumentosPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosCPersBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosMoralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosEconomicosPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosExtranjeroPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosGeneralesAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosGeneralesMoralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosGeneralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosLaboralesAvalPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosLaboralesPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosRefPersonalesDosPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosRefPersonalesUnoPanelBean;
import finanmadrid.beans.apertura.panelSolar.DatosVehiculoPanelBean;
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
import finanmadrid.beans.autorizaciones.PrescriptorBean;
import finanmadrid.beans.autorizaciones.SolicitudBean;
import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.solicitud.ConsultaSolicitudesAperturaSqlFilter;
import finanmadrid.persistencia.filters.usuarios.UsuarioNivelCriteriaFilter;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatActividades;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatEstadosCivil;
import finanmadrid.persistencia.pojo.CatEstudios;
import finanmadrid.persistencia.pojo.CatFormaLiquidacion;
import finanmadrid.persistencia.pojo.CatIva;
import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.CatModelosId;
import finanmadrid.persistencia.pojo.CatNacionalidades;
import finanmadrid.persistencia.pojo.CatOpcionesAccesorios;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatParentescos;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatProfesiones;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatSituacionVivienda;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTipoVehiculo;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.CatTiposContrato;
import finanmadrid.persistencia.pojo.CatTiposMoneda;
import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBroker;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBrokerId;
import finanmadrid.persistencia.pojo.FmatFTCatUsosBroker;
import finanmadrid.persistencia.pojo.FmatFtControlSubprime;
import finanmadrid.persistencia.pojo.FmatFtEmpleoInegi;
import finanmadrid.persistencia.pojo.FmatFtLdAutoControl;
import finanmadrid.persistencia.pojo.FmatFtPanelControl;
import finanmadrid.persistencia.pojo.FmatfTCatActividadEcoCnbv;
import finanmadrid.persistencia.pojo.FmatfTCatClienteEmpleado;
import finanmadrid.persistencia.pojo.FmatfTCatOrigenRecursos;
import finanmadrid.persistencia.pojo.FmatfTCatRegimenFiscal;
import finanmadrid.persistencia.pojo.FmatfTCatSectorEmpresa;
import finanmadrid.persistencia.pojo.FmatfTCatStatusFormatopago;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.FmatfTCatUsoCfdi;
import finanmadrid.persistencia.pojo.FmatfTDocumentoMigratorio;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.FmatfTTipoResidenciaExtran;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.RefPersonales;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.RelPagoProveedorId;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacionId;
import finanmadrid.persistencia.pojo.SqlAperturaConsulta;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;
import finanmadrid.persistencia.pojo.seguros.FmatFtCatTipoPolizaTarifa;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoPoliza;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.CatTasas;
import finanmadrid.persistencia.pojo.tarifas.CatTipoAutoTarifa;
import finanmadrid.persistencia.pojo.tarifas.CatTipoPersonaTarifa;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.FmatfTCatEstatusTarifa;
import finanmadrid.persistencia.servicios.FilterService;

/**
 *
 * @author rlezama
 * 
 * @author amarroquin
 * @version 20140124 - Se modifica el manejo de la transaccion para no dejar conexiones colgadas (zombis)
 * 
 */
@SuppressWarnings("unchecked")
public class AperturaConsultaManejador extends SiafaManejador implements AperturaConsultaService {
	private static final Log log = LogFactory.getLog(AperturaConsultaManejador.class);
	private FilterService filterService;
	
	
	
	public String[] guardarSolicitudLdAutoMorales(
			  final DatosGeneralesMoralesPanelBean generales
			, final DatosAccionistasMoralesPanelBean accionistas
			, final DatosEconomicosMoralesPanelBean economicos
			, final DatosDocumentosPanelBean documentos
			, final DatosVehiculoPanelBean vehiculo
			, final DatosGeneralesAvalPanelBean generalesAval
			, final DatosLaboralesAvalPanelBean laboralesAval
			, final DatosEconomicosAvalPanelBean economicosAval
			, final DatosDocumentosAvalPanelBean documentosAval
			, final Boolean activarAval) 
					throws FinanMadridException {
		log.debug("Cargando guardarSolicitudLdAutoMorales...");
		try {
		
			String faltantesDatosGenerales = "+FALTANTES_GENERALES: ";

			if(generales.getCelularNumero()==null) {
				faltantesDatosGenerales += "CelularNumero|";
			}	
			if(generales.getClaveCiudad()==null) {
				faltantesDatosGenerales += "ClaveCiudad|";
			}	
			if(generales.getClaveCodigoPostal()==null) {
				faltantesDatosGenerales += "ClaveCodigoPostal|";
			}	
			if(generales.getClaveColonia()==null) {
				faltantesDatosGenerales += "ClaveColonia|";
			}	
			if(generales.getClaveEstado()==null) {
				faltantesDatosGenerales += "ClaveEstado|";
			}	
			Boolean coloniaValidaGenerales = false;
			if(generales.getClaveEstado()!=null && generales.getClaveColonia()!=null && 
					generales.getClaveCodigoPostal()!=null && generales.getClaveCiudad() != null) {

				Long conteoValidador = 0L;
				List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
				if(!cpList.isEmpty()) {
					for (Cp element : cpList) {
						List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
						
						if(!catCiudadesList.isEmpty()) {
							conteoValidador++;
							coloniaValidaGenerales = true;
						}
					}
				}
				if(conteoValidador <= SiafaConstantes.CERO_LONG) {
					faltantesDatosGenerales += "No se encontro colonia|";
				}
			}



			if(generales.getCveTipoCalle()==null) {
				faltantesDatosGenerales += "CveTipoCalle|";
			}else {
				List<CatTiposCalle> catSituacionViviendaList = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generales.getCveTipoCalle());
				if(catSituacionViviendaList.isEmpty()) {
					faltantesDatosGenerales += "CveTipoCalle|";
				}
			}


			if(generales.getEmail()==null) {
				faltantesDatosGenerales += "Email|";
			}	

			if(generales.getIdDatosPerNivel()==null) {
				faltantesDatosGenerales += "IdDatosPerNivel|";
			}else {
				List<DatosPerNiveles> datosPerNivelesList = (List<DatosPerNiveles>)findByProperties(DatosPerNiveles.class, "idDatosPerNivel = ? ",generales.getIdDatosPerNivel());
				if(datosPerNivelesList.isEmpty()) {
					faltantesDatosGenerales += "IdDatosPerNivel|";
				}
			}
			if(generales.getIdTiposDomicilios()==null) {
				faltantesDatosGenerales += "IdTiposDomicilios|";
			}else {
				List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
				if(fmatfTCatTiposDomiciliosList.isEmpty()) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}
			}

			if(generales.getNombreCalle()==null) {
				faltantesDatosGenerales += "NombreCalle|";
			}	
			if(generales.getNumExterno()==null) {
				faltantesDatosGenerales += "NumExterno|";
			}	

			if(generales.getRfc()==null) {
				faltantesDatosGenerales += "Rfc|";
			}	

			
			if(generales.getIdTiposDomicilios()==null) {
				faltantesDatosGenerales += "IdTiposDomicilios|";
			}else {
				List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
				if(fmatfTCatTiposDomiciliosList.isEmpty()) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}
			}

			if(generales.getPlazoNuevo()==null) {
				faltantesDatosGenerales += "PlazoNuevo|";
			}	
			
			if(generales.getPlazoOriginal()==null) {
				faltantesDatosGenerales += "PlazoOriginal|";
			}
			
			if(generales.getSeguroAuto()==null) {
				faltantesDatosGenerales += "SeguroAuto|";
			}	
			
			if(generales.getImporteFinanciarOriginal()==null) {
				faltantesDatosGenerales += "ImporteFinanciarOriginal|";
			}	
			
			if(generales.getAseguradoraAuto()==null) {
				faltantesDatosGenerales += "AseguradoraAuto|";
			}	
			
			if(generales.getLd()==null) {
				faltantesDatosGenerales += "LdAuto|";
			}	
			
			if(generales.getCatOrigen()==null) {
				faltantesDatosGenerales += "CatOrigen|";
			}
			
			if(generales.getMensualidadOrigen()==null) {
				faltantesDatosGenerales += "MensualidadOrigen|";
			}
			
			if(generales.getValorVehiculo()==null) {
				faltantesDatosGenerales += "ValorVehiculo|";
			}
			if(generales.getImporteFinanciarNuevo()==null) {
				faltantesDatosGenerales += "ImporteFinanciarNuevo|";
			}
			
			
			String faltantesDatosLaborales = "+FALTANTES_LABORALES: ";
			
			
			String faltantesDatosEconomicos = "+FALTANTES_ECONOMICOS: ";
	
			
			
			String faltantesDatosPersonalesUno = "+FALTANTES_REF_PER_UNO: ";
			
			
			String faltantesDatosPersonalesDos = "+FALTANTES_REF_PER_DOS: ";
			
			
			String faltantesDatosDocumentos = "+FALTANTES_DOCUMENTOS: ";
			
			
			String faltantesDatosVehiculo = "+FALTANTES_VEHICULO:";

			if(vehiculo.getNuevoUsado()==null) {
				faltantesDatosVehiculo += "NuevoUsado|";
			}else {
				if(!"S".equals(vehiculo.getNuevoUsado())) {
					if(!"N".equals(vehiculo.getNuevoUsado())) {
						faltantesDatosVehiculo += "NuevoUsado|";
					}
				}
			}
		
			
		////////////AVAL
		String faltantesDatosGeneralesAval = "+FALTANTES_GENERALES_AVAL: ";
		String faltantesDatosLaboralesAval = "+FALTANTES_LABORALES_AVAL: ";
		String faltantesDatosEconomicosAval = "+FALTANTES_ECONOMICOS_AVAL: ";
		String faltantesDatosDocumentosAval = "+FALTANTES_DOCUMENTOS_AVAL: ";
		Boolean coloniaValidaGeneralesAval = false;
		Boolean coloniaValidaLaboralesAval = false;
			
		if(activarAval) {
							
				if(generalesAval.getCveParentescoAval()==null) {
					faltantesDatosGeneralesAval += "CveParentescoAval|";
				}
			
				if(generalesAval.getAntiguedadAniosAval()==null) {
					faltantesDatosGeneralesAval += " AntiguedadAniosAval|";
				}
				if(generalesAval.getAntiguedadMesesAval()==null) {
					faltantesDatosGeneralesAval += "AntiguedadMesesAval|";
				}	
//				if(generales.getCargo()==null) {
//					faltantesDatosGenerales += "getCargo|";
//				}	
				if(generalesAval.getCelularNumeroAval()==null) {
					faltantesDatosGeneralesAval += "CelularNumeroAval|";
				}	
				if(generalesAval.getClaveCiudadAval()==null) {
					faltantesDatosGeneralesAval += "ClaveCiudadAval|";
				}	
				if(generalesAval.getClaveCodigoPostalAval()==null) {
					faltantesDatosGeneralesAval += "ClaveCodigoPostalAval|";
				}	
				if(generalesAval.getClaveColoniaAval()==null) {
					faltantesDatosGeneralesAval += "ClaveColoniaAval|";
				}	
				if(generalesAval.getClaveEstadoAval()==null) {
					faltantesDatosGeneralesAval += "ClaveEstadoAval|";
				}	
				
				if(generalesAval.getClaveEstadoAval()!=null && generalesAval.getClaveColoniaAval()!=null && 
						generalesAval.getClaveCodigoPostalAval()!=null && generalesAval.getClaveCiudadAval() != null) {

					Long conteoValidadorAval = 0L;
					List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
					if(!cpListAval.isEmpty()) {
						for (Cp element : cpListAval) {
							List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
							
							if(!catCiudadesListAval.isEmpty()) {
								conteoValidadorAval++;
								coloniaValidaGeneralesAval = true;
							}
						}
					}
					if(conteoValidadorAval <= SiafaConstantes.CERO_LONG) {
						faltantesDatosGeneralesAval += "No se encontro coloniaAval|";
					}
				}
				if(generalesAval.getCurpAval()==null) {
					faltantesDatosGeneralesAval += "CurpAval|";
				}	
				if(generalesAval.getCveEdoCivilAval()==null) {
					faltantesDatosGeneralesAval += "CveEdoCivilAvalAval|";
				}else {
					List<CatEstadosCivil> catEstadosCivilListAval = (List<CatEstadosCivil>)findByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ",generalesAval.getCveEdoCivilAval());
					if(catEstadosCivilListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveEdoCivilAval|";
					}
				}	
				if(generalesAval.getCveEstadoAval()==null) {
					faltantesDatosGeneralesAval += "CveEstadoAval|";
				}else {
					List<CatEstados> catEstadosListAval = (List<CatEstados>)findByProperties(CatEstados.class, "cveEstado = ? ",generalesAval.getCveEstadoAval());
					if(catEstadosListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveEstadoAval|";
					}
				}
				if(generalesAval.getCveGradoEstudiosAval()==null) {
					faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
				}else {
					List<CatEstudios> catEstudiosListAval = (List<CatEstudios>)findByProperties(CatEstudios.class, "cveGradoEstudios = ? ",generalesAval.getCveGradoEstudiosAval());
					if(catEstudiosListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
					}
				}
				if(generalesAval.getCveNacionalidadAval()==null) {
					faltantesDatosGeneralesAval += "CveNacionalidadAval|";
				}else {
					List<CatNacionalidades> catNacionalidadesListAval = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",generalesAval.getCveNacionalidadAval());
					if(catNacionalidadesListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveNacionalidadAval|";
					}
				}	
				if(generalesAval.getCveTipoCalleAval()==null) {
					faltantesDatosGeneralesAval += "CveTipoCalleAval|";
				}else {
					List<CatTiposCalle> catSituacionViviendaListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generalesAval.getCveTipoCalleAval());
					if(catSituacionViviendaListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveTipoCalleAval|";
					}
				}
				if(generalesAval.getCveViviendaAval()==null) {
					faltantesDatosGeneralesAval += "CveViviendaAval|";
				}else {
					List<CatSituacionVivienda> catSituacionViviendaListAval = (List<CatSituacionVivienda>)findByProperties(CatSituacionVivienda.class, "cveVivienda = ? ",generalesAval.getCveViviendaAval());
					if(catSituacionViviendaListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveViviendaAval|";
					}
				}	
				if(generalesAval.getDependienteAval()==null) {
					faltantesDatosGeneralesAval += "DependienteAval|";
				}	
				if(generalesAval.getEmailAval()==null) {
					faltantesDatosGeneralesAval += "EmailAval|";
				}	
				if(generalesAval.getFechaNacimientoAval()==null) {
					faltantesDatosGeneralesAval += "FechaNacimientoAval|";
				}	

				if(generalesAval.getIdTiposDomiciliosAval()==null) {
					faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
				}else {
					List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosListAval = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generalesAval.getIdTiposDomiciliosAval());
					if(fmatfTCatTiposDomiciliosListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
					}
				}

//				if(generales.getMaterno()==null) {
//					faltantesDatosGenerales += "getMaterno|";
//				}	
				if(generalesAval.getNombreAval()==null) {
					faltantesDatosGeneralesAval += "NombreAval|";
				}	
				if(generalesAval.getNombreCalleAval()==null) {
					faltantesDatosGeneralesAval += "NombreCalleAval|";
				}	
				if(generalesAval.getNumExternoAval()==null) {
					faltantesDatosGeneralesAval += "NumExternoAval|";
				}	
//				if(generales.getNumInterno()==null) {
//					faltantesDatosGenerales += "getNumInterno|";
//				}	
				if(generalesAval.getOcupadoCargoSiNoAval()==null) {
					faltantesDatosGeneralesAval += "OcupadoCargoSiNoAval|";
				}	
				if(generalesAval.getPaternoAval()==null) {
					faltantesDatosGeneralesAval += "PaternoAval|";
				}	
				if(generalesAval.getRfcAval()==null) {
					faltantesDatosGeneralesAval += "RfcAval|";
				}	
				if(generalesAval.getSexoAval()==null) {
					faltantesDatosGeneralesAval += "SexoAval|";
				}else {
					if(!"M".equals(generalesAval.getSexoAval())) {
						if(!"F".equals(generalesAval.getSexoAval())) {
							faltantesDatosGeneralesAval += "SexoAval|";
						}
					}
				}	
				
				if(laboralesAval.getActividadPrincipalAval()==null) {
					faltantesDatosLaboralesAval += "ActividadPrincipalAval|";
				}	
				if(laboralesAval.getAntiguedadAniosLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "AntiguedadAniosAval|";
				}	
				if(laboralesAval.getAntiguedadMesesLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "AntiguedadMesesAval|";
				}	
				if(laboralesAval.getClaveCiudadLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveCiudadAval|";
				}	
				if(laboralesAval.getClaveCodigoPostalLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveCodigoPostalAval|";
				}	
				if(laboralesAval.getClaveColoniaLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveColoniaAval|";
				}	
				if(laboralesAval.getClaveEstadoLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveEstadoAval|";
				}	
				
				if(laboralesAval.getClaveEstadoLaboralesAval()!=null && laboralesAval.getClaveColoniaLaboralesAval()!=null && 
						laboralesAval.getClaveCodigoPostalLaboralesAval()!=null && laboralesAval.getClaveCiudadLaboralesAval() != null) {

					Long conteoValidadorLaboralesAval = 0L;
					List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
					if(!cpListEmpleoAval.isEmpty()) {
						for (Cp element : cpListEmpleoAval) {
							List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
							
							if(!catCiudadesListAval.isEmpty()) {
								conteoValidadorLaboralesAval++;
								coloniaValidaLaboralesAval = true;
							}
						}
					}
					if(conteoValidadorLaboralesAval <= SiafaConstantes.CERO_LONG) {
						faltantesDatosLaboralesAval += "	";
					}
				}
				if(laboralesAval.getCveActividadAval()==null) {
					faltantesDatosLaboralesAval += "CveActividadAval|";
				}else {
					List<CatActividades> catActividadesListAval = (List<CatActividades>)findByProperties(CatActividades.class, "cveActividad = ? ",laboralesAval.getCveActividadAval());
					if(catActividadesListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveActividadAval|";
					}
				}	
				if(laboralesAval.getCveContratoAval()==null) {
					faltantesDatosLaboralesAval += "CveContratoAval|";
				}else {
					List<CatTiposContrato> catTiposContratoListAval = (List<CatTiposContrato>)findByProperties(CatTiposContrato.class, "cveContrato = ? ",laboralesAval.getCveContratoAval());
					if(catTiposContratoListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveContratoAval|";
					}
				}	
				if(laboralesAval.getCveProfesionAval()==null) {
					faltantesDatosLaboralesAval += "CveProfesionAval|";
				}else {
					List<CatProfesiones> catProfesionesListAval = (List<CatProfesiones>)findByProperties(CatProfesiones.class, "cveProfesion = ? ",laboralesAval.getCveProfesionAval());
					if(catProfesionesListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveProfesionAval|";
					}
				}
				if(laboralesAval.getCveTipoCalleLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "CveTipoCalleAval|";
				}else {
					List<CatTiposCalle> catTiposCalleListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",laboralesAval.getCveTipoCalleLaboralesAval());
					if(catTiposCalleListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveTipoCalleAval|";
					}
				}	
				if(laboralesAval.getEmailAval()==null) {
					faltantesDatosLaboralesAval += "EmailAval|";
				}	
				if(laboralesAval.getEmpresaAval()==null) {
					faltantesDatosLaboralesAval += "EmpresaAval|";
				}	
				if(laboralesAval.getFechaContratoActualAval()==null) {
					faltantesDatosLaboralesAval += "FechaContratoActualAval|";
				}	
				
				if(laboralesAval.getIdActividadEcoCnbvAval()==null) {
					faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
				}else {
					List<FmatfTCatActividadEcoCnbv> fmatfTCatActividadEcoCnbvListAval = (List<FmatfTCatActividadEcoCnbv>)findByProperties(FmatfTCatActividadEcoCnbv.class, "idActividadEcoCnbv = ? ",laboralesAval.getIdActividadEcoCnbvAval());
					if(fmatfTCatActividadEcoCnbvListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
					}
				}
				if(laboralesAval.getIdCatSectorEmpresaAval()==null) {
					faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
				}else {
					List<FmatfTCatSectorEmpresa> fmatfTCatSectorEmpresaListAval = (List<FmatfTCatSectorEmpresa>)findByProperties(FmatfTCatSectorEmpresa.class, "idCatSectorEmpresa = ? ",laboralesAval.getIdCatSectorEmpresaAval());
					if(fmatfTCatSectorEmpresaListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
					}
				}	
				if(laboralesAval.getIdClienteEmpleadoAval()==null) {
					faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
				}else {
					List<FmatfTCatClienteEmpleado> fmatfTCatClienteEmpleadoListAval = (List<FmatfTCatClienteEmpleado>)findByProperties(FmatfTCatClienteEmpleado.class, "idClienteEmpleado = ? ",laboralesAval.getIdClienteEmpleadoAval());
					if(fmatfTCatClienteEmpleadoListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
					}
				}	
				if(laboralesAval.getIdEmpleoInegiAval()==null) {
					faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
				}else {
					List<FmatFtEmpleoInegi> fmatFtEmpleoInegiListAval = (List<FmatFtEmpleoInegi>)findByProperties(FmatFtEmpleoInegi.class, "idEmpleoInegi = ? ",laboralesAval.getIdEmpleoInegiAval());
					if(fmatFtEmpleoInegiListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
					}
				}
				if(laboralesAval.getIdRegimenFiscalAval()==null) {
					faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
				}else {
					List<FmatfTCatRegimenFiscal> fmatfTCatRegimenFiscalListAval = (List<FmatfTCatRegimenFiscal>)findByProperties(FmatfTCatRegimenFiscal.class, "idRegimenFiscal = ? ",laboralesAval.getIdRegimenFiscalAval());
					if(fmatfTCatRegimenFiscalListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
					}
				}
				if(laboralesAval.getInicioLaboralAval()==null) {
					faltantesDatosLaboralesAval += "InicioLaboralAval|";
				}	

				if(laboralesAval.getNombreCalleLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "NombreCalleAval|";
				}	
				if(laboralesAval.getNumExternoLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "NumExternoAval|";
				}	
//				if(laborales.getNumInterno()==null) {
//					faltantesDatosLaborales += "getNumInterno|";
//				}	
				if(laboralesAval.getOficinaExtAval()==null) {
					faltantesDatosLaboralesAval += "OficinaExtAval|";
				}	
				if(laboralesAval.getOficinaNumeroAval()==null) {
					faltantesDatosLaboralesAval += "OficinaNumeroAval|";
				}	
				if(laboralesAval.getPuestoAval()==null) {
					faltantesDatosLaboralesAval += "PuestoAval|";
				}	
				
				
//				if(economicos.getBruto()==null) {
//					faltantesDatosEconomicos += "getBruto|";
//				}	

//				if(economicos.getEfirma()==null) {
//					faltantesDatosEconomicos += "getEfirma|";
//				}	
//				if(economicos.getEgresoAlquilerHipoteca()==null) {
//					faltantesDatosEconomicos += "getEgresoAlquilerHipoteca|";
//				}	
				if(economicosAval.getEgresoMensualFijoAval()==null) {
					faltantesDatosEconomicosAval += "EgresoMensualFijoAval|";
				}	
				if(economicosAval.getIdOrigenRecursosAval()==null) {
					faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
				}else {
					List<FmatfTCatOrigenRecursos> fmatfTCatOrigenRecursosListAval = (List<FmatfTCatOrigenRecursos>)findByProperties(FmatfTCatOrigenRecursos.class, "idOrigenRecursos = ? ",economicosAval.getIdOrigenRecursosAval());
					if(fmatfTCatOrigenRecursosListAval.isEmpty()) {
						faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
					}
				}
				if(economicosAval.getNetoAval()==null && economicosAval.getVariableAval()==null && economicosAval.getOtrosIngresosAval()==null ) {
						faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
				}	
				if(new Double(0.0).equals(economicosAval.getNetoAval()) && new Double(0.0).equals(economicosAval.getVariableAval()) && new Double(0.0).equals(economicosAval.getOtrosIngresosAval()) ) {
					faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
				}
				if(economicosAval.getVariableAval()!=null) {
					if(economicosAval.getVariableAval() > 0.0) {
						if(economicosAval.getConceptoVariableAval()==null) {
							faltantesDatosEconomicosAval += "ConceptoVariableAval|";
						}	
						
						if("".equals(economicosAval.getConceptoVariableAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "ConceptoVariableAval|";
						}	
					}
				}	
				if(economicosAval.getOtrosIngresosAval()!=null) {
					if(economicosAval.getOtrosIngresosAval() > 0.0) {
						if(economicosAval.getConceptoOtrosIngresosAval()==null) {
							faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
						}	
						if("".equals(economicosAval.getConceptoOtrosIngresosAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
						}	
					}
				}	
				if(economicosAval.getVehiculoPropioAval()==null) {
					faltantesDatosEconomicosAval += "VehiculoPropioAval|";
				}	
				if("S".equals(economicosAval.getVehiculoPropioAval())) {
					if(economicosAval.getVehiculoPropioDescripcionAval()==null) {
						faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
					}
					if("".equals(economicosAval.getVehiculoPropioDescripcionAval().trim().replace("\"", ""))) {
						faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
					}	
				}
				if(economicosAval.getValorPatrimonioAval()!=null) {
					if(economicosAval.getValorPatrimonioAval() > 0.0) {
						if(economicosAval.getValorPatrimonioDescripcionAval()==null) {
							faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
						}
						if("".equals(economicosAval.getValorPatrimonioDescripcionAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
						}
					}
				}	
				
				
				
				if(documentosAval.getFechaExpiracionAval()==null) {
					faltantesDatosDocumentosAval += "FechaExpiracionAval|";
				}	
				if(documentosAval.getIdDocumentoAval()==null) {
					faltantesDatosDocumentosAval += "IdDocumentoAval|";
				}else {
					List<CatDocumentos> catDocumentosListAval = (List<CatDocumentos>)findByProperties(CatDocumentos.class, "id.idDocumento = ? ",documentosAval.getIdDocumentoAval());
					if(catDocumentosListAval.isEmpty()) {
						faltantesDatosDocumentosAval += "IdDocumentoAval|";
					}
				}	
				if(documentosAval.getNumeroIdentificacionAval()==null) {
					faltantesDatosDocumentosAval += "NumeroIdentificacionAval|";
				}	
			
		}
		
		String faltantesDatosExtranjero = "+FALTANTES_EXTRANJERO: ";

		
		String faltantesDatosGeneralesLimpio = faltantesDatosGenerales.replace("+FALTANTES_GENERALES:", "");
		String faltantesDatosLaboralesLimpio = faltantesDatosLaborales.replace("+FALTANTES_LABORALES:", "");
		String faltantesDatosEconomicosLimpio = faltantesDatosEconomicos.replace("+FALTANTES_ECONOMICOS:", "");
		String faltantesDatosPersonalesUnoLimpio = faltantesDatosPersonalesUno.replace("+FALTANTES_REF_PER_UNO:", "");
		String faltantesDatosPersonalesDosLimpio = faltantesDatosPersonalesDos.replace("+FALTANTES_REF_PER_DOS:", "");
		String faltantesDatosDocumentosLimpio = faltantesDatosDocumentos.replace("+FALTANTES_DOCUMENTOS:", "");
		String faltantesDatosVehiculoLimpio = faltantesDatosVehiculo.replace("+FALTANTES_VEHICULO:", "");
		String faltantesDatosExtranjeroLimpio = faltantesDatosExtranjero.replace("+FALTANTES_EXTRANJERO:", "");
		String faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAval.replace("+FALTANTES_GENERALES_AVAL:", "");
		String faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAval.replace("+FALTANTES_LABORALES_AVAL:", "");
		String faltantesDatosEconomicosAvalLimpio = faltantesDatosEconomicosAval.replace("+FALTANTES_ECONOMICOS_AVAL:", "");
		String faltantesDatosDocumentosAvalLimpio = faltantesDatosDocumentosAval.replace("+FALTANTES_DOCUMENTOS_AVAL:", "");
		
		
		faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.replace("No se encontro colonia|", "");
		faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.trim();
		faltantesDatosLaboralesLimpio = faltantesDatosLaboralesLimpio.replace("No se encontro colonia|", "");
		faltantesDatosLaboralesLimpio =  faltantesDatosLaboralesLimpio.trim();
		faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.replace("se encontro coloniaAval|", "");
		faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.trim();
		faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAvalLimpio.replace("se encontro coloniaAval|", "");
		faltantesDatosLaboralesAvalLimpio =  faltantesDatosLaboralesAvalLimpio.trim();
		
		faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.replace("IdDescripcion no se encuentra en el catalogo de autos de finanmadrid |", "");
		faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.trim();
		
		
		String respuestaArray[] = new String[14];

		if(activarAval == false) {
			
			if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
					!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
					!"".equals(faltantesDatosExtranjeroLimpio.trim()) || !"".equals(faltantesDatosVehiculoLimpio.trim())) {
				respuestaArray[0] = "";
				respuestaArray[1] = faltantesDatosGenerales;
				respuestaArray[2] = faltantesDatosLaborales;
				respuestaArray[3] = faltantesDatosEconomicos;
				respuestaArray[4] = faltantesDatosPersonalesUno;
				respuestaArray[5] = faltantesDatosPersonalesDos;
				respuestaArray[6] = faltantesDatosDocumentos;
				respuestaArray[7] = faltantesDatosVehiculo;
				respuestaArray[8] = faltantesDatosExtranjero;
				respuestaArray[9] = "";
				respuestaArray[10] = "";
				respuestaArray[11]= "";
				respuestaArray[12]= "";
				respuestaArray[13] = "no se guardo la solicitud por falta de datos";
				return respuestaArray;
			}				
			
		}else if(activarAval) {
			
			if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
					!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
					!"".equals(faltantesDatosVehiculoLimpio.trim()) || !"".equals(faltantesDatosExtranjeroLimpio.trim()) ||
					!"".equals(faltantesDatosGeneralesAvalLimpio.trim()) || !"".equals(faltantesDatosLaboralesAvalLimpio.trim()) ||!"".equals(faltantesDatosEconomicosAvalLimpio.trim()) ||	
					!"".equals(faltantesDatosDocumentosAvalLimpio.trim())) {
				respuestaArray[0] = "";
				respuestaArray[1] = faltantesDatosGenerales;
				respuestaArray[2] = faltantesDatosLaborales;
				respuestaArray[3] = faltantesDatosEconomicos;
				respuestaArray[4] = faltantesDatosPersonalesUno;
				respuestaArray[5] = faltantesDatosPersonalesDos;
				respuestaArray[6] = faltantesDatosDocumentos;
				respuestaArray[7] = faltantesDatosVehiculo;
				respuestaArray[8] = faltantesDatosExtranjero;
				respuestaArray[9] = faltantesDatosGeneralesAval;
				respuestaArray[10] = faltantesDatosLaboralesAval;
				respuestaArray[11]= faltantesDatosEconomicosAval;
				respuestaArray[12]= faltantesDatosDocumentosAval;
				respuestaArray[13] = "no se guardo la solicitud por falta de datos";
				return respuestaArray;
			}
			
		}
		
		System.out.println("arranque guardado");
		
		Long idProsOper = getMaxID(ProspectoOperaciones.class, "idProsOper");
		ProspectoOperaciones prospectoOperaciones =  new ProspectoOperaciones();
		prospectoOperaciones.setIdProsOper(idProsOper);
		
		String rfc = generales.getRfc().toUpperCase();
		String rfcAval = "";
		
		if(activarAval) {
			rfcAval = generalesAval.getRfcAval().toUpperCase();	
		}
		
		prospectoOperaciones.setRfc(rfc.trim());
		prospectoOperaciones.setFechaEntrada(new Date());
		prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.APROBADO.getClave()));
		prospectoOperaciones.setDatosPerNiveles(new DatosPerNiveles(generales.getIdDatosPerNivel()));
		prospectoOperaciones.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_SA));
		prospectoOperaciones.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
		prospectoOperaciones.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(1L));
		guardar(prospectoOperaciones);
			
		Long idPersona = getMaxID(Morales.class, "idPersona");
		Long idPersonaAval = getMaxID(Fisicas.class, "idPersona");
		Long idPersonaAccionista = idPersonaAval+1L;
		//Boolean indicadorContadorFisicas = false;
		
		Morales morales =(Morales) findUniqueByProperties(Morales.class, "rfc = ?", rfc);
		Fisicas fisicasAval =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", rfcAval);
		
		if(morales == null) {
			
			Morales moralesNuevo =  new Morales();
			moralesNuevo.setIdPersona(idPersona);
			
			
			String nombreMayusculas = "";
			if(generales.getRazonSocial() != null) {
				nombreMayusculas = generales.getRazonSocial().toUpperCase();
			}
			
			moralesNuevo.setRazonSocial(nombreMayusculas);
			moralesNuevo.setRfc(generales.getRfc().trim());
			guardar(moralesNuevo);
			
			
					if(fisicasAval == null) {
						if(activarAval) {
							//nuevo
							//indicadorContadorFisicas = true;
							Fisicas fisicasNuevoAval =  new Fisicas();
							fisicasNuevoAval.setIdPersona(idPersonaAval);
							
							String paternoMayusculasAval = "";
							if(generalesAval.getPaternoAval() != null) {
								paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
							}
							String maternoMayusculasAval = "";
							if(generalesAval.getMaternoAval() != null) {
								maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
							}
							String nombreMayusculasAval = "";
							if(generalesAval.getNombreAval() != null) {
								nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
							}
							
							fisicasNuevoAval.setPaterno(paternoMayusculasAval);
							fisicasNuevoAval.setMaterno(maternoMayusculasAval);
							fisicasNuevoAval.setNombre(nombreMayusculasAval);
							fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
							fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
							fisicasNuevoAval.setActividad(2);
							fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
							guardar(fisicasNuevoAval);
						}
					}else {
						//ya existe
						idPersonaAval = fisicasAval.getIdPersona();
					}
		}else {
			
					//idPersonaAval =  idPersona;
					idPersona = morales.getIdPersona();
			
					if(fisicasAval == null) {
						if(activarAval) {
							//nuevo
							//indicadorContadorFisicas = true;
							Fisicas fisicasNuevoAval =  new Fisicas();
							fisicasNuevoAval.setIdPersona(idPersonaAval);
							
							String paternoMayusculasAval = "";
							if(generalesAval.getPaternoAval() != null) {
								paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
							}
							String maternoMayusculasAval = "";
							if(generalesAval.getMaternoAval() != null) {
								maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
							}
							String nombreMayusculasAval = "";
							if(generalesAval.getNombreAval() != null) {
								nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
							}
							
							fisicasNuevoAval.setPaterno(paternoMayusculasAval);
							fisicasNuevoAval.setMaterno(maternoMayusculasAval);
							fisicasNuevoAval.setNombre(nombreMayusculasAval);
							fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
							fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
							fisicasNuevoAval.setActividad(2);
							fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
							guardar(fisicasNuevoAval);
						}
					}else {
						//ya existe
						idPersonaAval = fisicasAval.getIdPersona();
					}
		}
		
		Long idProsMoral = getMaxID(ProspectosMorales.class, "idProsMoral");
		ProspectosMorales prospectosMorales = new ProspectosMorales();
		
		prospectosMorales.setCorreo(generales.getEmail());
		prospectosMorales.setFechaIdentificacionExpirada(documentos.getFechaExpiracion());
		prospectosMorales.setIdProsMoral(idProsMoral);
		prospectosMorales.setNumeroIdentificacion(documentos.getNumeroIdentificacion());
		prospectosMorales.setPaginaWeb(generales.getPaginaWeb());
		guardar(prospectosMorales);
		
		Long idInfJuridica = getMaxID(InfJuridica.class, "idInfJuridica");
		InfJuridica infJuridica = new InfJuridica();
		
		infJuridica.setEscrituraPoderes(economicos.getEscrituraPoderes());
		infJuridica.setEscrituraPublica(economicos.getEscrituraPublica());
		infJuridica.setFechaEscrituraPoderes(economicos.getFechaEscrituraPoderes());
		infJuridica.setFechaEscrituraPublica(economicos.getFechaEscrituraPublica());
		infJuridica.setFmatfTCatRegimenFiscal(null);
		infJuridica.setFmatfTCatUsoCfdi(null);
		infJuridica.setFolioMercantil(economicos.getFolioMercantil());
		infJuridica.setFolioPoderes(economicos.getFolioPoderes());
		infJuridica.setNombreNotario(economicos.getNombreNotario());
		infJuridica.setNombreNotarioPoderes(economicos.getNombreNotarioPoderes());
		infJuridica.setRazonSocialCorta(economicos.getRazonSocialCorta());
		infJuridica.setRepresentanteLegal(economicos.getRepresentanteLegal());
		infJuridica.setRfcRepresentanteLegal(economicos.getRfcRepresentanteLegal());
		infJuridica.setIdInfJuridica(idInfJuridica);
		infJuridica.setNumNotario((economicos.getNumNotario()));
		infJuridica.setNumNotarioPoderes(economicos.getNumNotarioPoderes());
		guardar(infJuridica);
		
		Long idIem = getMaxID(InfEconomicaMoral.class, "idIem");
		InfEconomicaMoral infEconomicaMoral = new InfEconomicaMoral();
		
		infEconomicaMoral.setAcredores(economicos.getAcredores());
		infEconomicaMoral.setActivo(economicos.getActivo());
		infEconomicaMoral.setActivoCirculante(economicos.getActivoCirculante());
		infEconomicaMoral.setActivoFijo(economicos.getActivoFijo());
		infEconomicaMoral.setBancosCortoPlazo(economicos.getBancosCortoPlazo());
		infEconomicaMoral.setBancosLargoPlazo(economicos.getBancosLargoPlazo());
		infEconomicaMoral.setCapitalContable(economicos.getCapitalContable());
		infEconomicaMoral.setCapitalSocial(economicos.getCapitalSocial());
		//infEconomicaMoral.setCatClavesBanxico(economicos.getCatClavesBanxico());
		infEconomicaMoral.setDescripcionOrigenRecursos(economicos.getDescripcionOrigenRecursos());
		infEconomicaMoral.setDetalleOrigenOtros(economicos.getDetalleOrigenOtros());
		infEconomicaMoral.setDeudores(economicos.getDeudores());
		infEconomicaMoral.setEbitda(economicos.getEbitda());
		infEconomicaMoral.setFacturacionUltimoEjercicio(economicos.getFacturacionUltimoEjercicio());
		infEconomicaMoral.setFacturacionUltimoMes(economicos.getFacturacionUltimoMes());
		infEconomicaMoral.setFilialesCortoPlazo(economicos.getFilialesCortoPlazo());
		infEconomicaMoral.setFilialesLargoPlazo(economicos.getFilialesLargoPlazo());
		//infEconomicaMoral.setFmatfTCatRangoEmpleados(economicos.getFmatfTCatRangoEmpleados());
		//infEconomicaMoral.setFmatfTCatTipoOrganizacion(economicos.getFmatfTCatTipoOrganizacion());
		infEconomicaMoral.setIdIem(idIem);
		infEconomicaMoral.setIdOrigenRecursos(economicos.getIdOrigenRecursos());
		infEconomicaMoral.setNumEmpleados(economicos.getNumEmpleados());
		infEconomicaMoral.setOtrosPasivos(economicos.getOtrosPasivos());
		infEconomicaMoral.setPasivo(economicos.getPasivo());
		infEconomicaMoral.setPasivoCortoPlazo(economicos.getPasivoCortoPlazo());
		infEconomicaMoral.setPasivoLargoPlazo(economicos.getPasivoLargoPlazo());
		infEconomicaMoral.setProveedores(economicos.getProveedores());
		infEconomicaMoral.setUtilidadOperativaActual(economicos.getUtilidadOperativaActual());
		infEconomicaMoral.setUtilidadOperativaAnterior(economicos.getUtilidadOperativaAnterior());
		infEconomicaMoral.setUtilidadUltimoEjercicio(economicos.getUtilidadUltimoEjercicio());
		infEconomicaMoral.setValorCapacidadPago(economicos.getValorCapacidadPago());
		guardar(infEconomicaMoral);
		
		
//		Long idRefComercial = getMaxID(RefComerciales.class, "idRefComercial");
//		RefComerciales refComerciales = new RefComerciales();
//		refComerciales.setIdRefComercial(idRefComercial);
//		refComerciales.setCatRelacionesComerciales(new CatRelacionesComerciales(accionistas.getCveRelacionComercial()));
//		refComerciales.setRazonSocial(accionistas.getRazonSocialRefComercial());
//		guardar(refComerciales);
		

		Fisicas fisicasAccionista =  new Fisicas();
		Fisicas fisicasAccionistaConsulta =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", accionistas.getRfcAccionista().trim());
		
		if(fisicasAccionistaConsulta == null) {
			
			String paternoMayusculasAccionistas = "";
			if(accionistas.getPaternoAccionista() != null) {
				paternoMayusculasAccionistas = (accionistas.getPaternoAccionista()==null?"":accionistas.getPaternoAccionista().toUpperCase());
			}
			String maternoMayusculasAccionistas = "";
			if(accionistas.getMaternoAccionista() != null) {
				maternoMayusculasAccionistas = (accionistas.getMaternoAccionista()==null?"":accionistas.getMaternoAccionista().toUpperCase());
			}
			String nombreMayusculasAccionistas = "";
			if(accionistas.getNombreAccionista() != null) {
				nombreMayusculasAccionistas = (accionistas.getNombreAccionista()==null?"":accionistas.getNombreAccionista().toUpperCase());
			}
			fisicasAccionista.setPaterno(paternoMayusculasAccionistas);
			fisicasAccionista.setMaterno(maternoMayusculasAccionistas);
			fisicasAccionista.setNombre(nombreMayusculasAccionistas);
			fisicasAccionista.setFechaNacimiento(accionistas.getFechaNacimientoAccionista());
			fisicasAccionista.setRfc(accionistas.getRfcAccionista().trim());
			fisicasAccionista.setActividad(2);
			fisicasAccionista.setCatClavesBanxico(new CatClavesBanxico(0L));
			fisicasAccionista.setIdPersona(idPersonaAccionista);
			guardar(fisicasAccionista);
		}else {
			idPersonaAccionista = fisicasAccionistaConsulta.getIdPersona();
		}
			
		Long idProsAccionista = getMaxID(FmatfTProspectosAccionistas.class, "idProsAccionista");
		FmatfTProspectosAccionistas fmatfTProspectosAccionistas = new FmatfTProspectosAccionistas();
		
		fmatfTProspectosAccionistas.setCargoPublico(accionistas.getCargoPublico());
		fmatfTProspectosAccionistas.setFmatfTCatCargoPuestoReal(null);
		fmatfTProspectosAccionistas.setFmatfTRegimenAccionista(null);
		fmatfTProspectosAccionistas.setIdProsAccionista(idProsAccionista);
		fmatfTProspectosAccionistas.setParticipacionMonto(accionistas.getParticipacionMonto());
		fmatfTProspectosAccionistas.setParticipacionPorcentaje(accionistas.getParticipacionPorcentaje());
		guardar(fmatfTProspectosAccionistas);
		
		/////////////////////////////////////////////
		Long idProsFisicoAval = null;
		if(activarAval) {
			idProsFisicoAval = getMaxID(ProspectosFisicos.class, "idProsFisico");
			ProspectosFisicos prospectosFisicosAval = new ProspectosFisicos();
			prospectosFisicosAval.setSexo(generalesAval.getSexoAval());
			prospectosFisicosAval.setDependientes(generalesAval.getDependienteAval());
			String curpAval = generalesAval.getCurpAval().toUpperCase();
			prospectosFisicosAval.setCurp(curpAval.trim());
			prospectosFisicosAval.setCatEstudios(new CatEstudios(generalesAval.getCveGradoEstudiosAval()));
			prospectosFisicosAval.setCorreo(generalesAval.getEmailAval());
			prospectosFisicosAval.setCatEstados(new CatEstados(generalesAval.getCveEstadoAval()));
			prospectosFisicosAval.setCatEstadosCivil(new CatEstadosCivil(generalesAval.getCveEdoCivilAval()));
			
			CatNacionalidades catNacionalidadesAval = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", generalesAval.getCveNacionalidadAval());

			prospectosFisicosAval.setCatNacionalidades(new CatNacionalidades(catNacionalidadesAval.getCveNacionalidad()));
			prospectosFisicosAval.setCatSituacionVivienda(new CatSituacionVivienda(generalesAval.getCveViviendaAval()));
			if(generalesAval.getCargoAval() != null) {
				prospectosFisicosAval.setCargoPublico(("null".equals(generalesAval.getCargoAval())?"":generalesAval.getCargoAval()));
			}
			prospectosFisicosAval.setCatProfesiones(new CatProfesiones(laboralesAval.getCveProfesionAval()));
			prospectosFisicosAval.setInicioLaboral(laboralesAval.getInicioLaboralAval());
			prospectosFisicosAval.setContratoActual(laboralesAval.getFechaContratoActualAval());
			
			prospectosFisicosAval.setNumeroIdentificacion(documentosAval.getNumeroIdentificacionAval());
			prospectosFisicosAval.setFechaIdentificacionExpirada(documentosAval.getFechaExpiracionAval());
			guardar(prospectosFisicosAval);
		}
		/////////////////////////////////////////////
		
		Long idDomicilio = 0L;
	
		idDomicilio = getMaxID(Domicilios.class, "idDomicilio");
		Domicilios domicilios = new Domicilios();
		domicilios.setIdDomicilio(idDomicilio);
		domicilios.setCalle(generales.getNombreCalle());
		domicilios.setNumeroExt(generales.getNumExterno());
		domicilios.setNumeroInt(generales.getNumInterno());
		if(generales.getNumInterno() != null) {
			domicilios.setNumeroInt(("null".equals(generales.getNumInterno())?"":generales.getNumInterno()));
		}
		domicilios.setAniosResidencia(null);
		domicilios.setMesesResidencia(null);
		domicilios.setCatTiposCalle(new CatTiposCalle(generales.getCveTipoCalle()));
		
		if(coloniaValidaGenerales) {
			String asenta = "";
			String cp = "";
			Long cveCiudad = 0L;
			Long cveEstado = 0L;
			
			List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
					generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
			if(!cpList.isEmpty()) {
				for (Cp element : cpList) {
					List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
							element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
					
					if(!catCiudadesList.isEmpty()) {
						for (CatCiudades elementDos : catCiudadesList) {
							cveCiudad = elementDos.getCveCiudad();
							asenta = element.getIdCp().toString();
							cp = element.getCp();
							cveEstado = element.getCatEstados().getCveEstado();
							break;
						}
					}
				}
			}
		
			domicilios.setColonia(asenta);
			domicilios.setCp(cp);
			domicilios.setCatCiudades(new CatCiudades(cveCiudad));
			domicilios.setCatEstados(new CatEstados(cveEstado));
		}
		domicilios.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generales.getIdTiposDomicilios()));
		guardar(domicilios);
			
		/////////////////////////////////////////////	
		Long idDomicilioAval = null;
		if(activarAval) {
			idDomicilioAval = getMaxID(Domicilios.class, "idDomicilio");
			Domicilios domiciliosAval = new Domicilios();
			domiciliosAval.setIdDomicilio(idDomicilioAval);
			domiciliosAval.setCalle(generalesAval.getNombreCalleAval());
			domiciliosAval.setNumeroExt(generalesAval.getNumExternoAval());
			domiciliosAval.setNumeroInt(generalesAval.getNumInternoAval());
			if(generalesAval.getNumInternoAval() != null) {
				domiciliosAval.setNumeroInt(("null".equals(generalesAval.getNumInternoAval())?"":generalesAval.getNumInternoAval()));
			}
			domiciliosAval.setAniosResidencia(generalesAval.getAntiguedadAniosAval());
			domiciliosAval.setMesesResidencia(generalesAval.getAntiguedadMesesAval());
			domiciliosAval.setCatTiposCalle(new CatTiposCalle(generalesAval.getCveTipoCalleAval()));
			
			if(coloniaValidaGeneralesAval) {
				String asentaAval = "";
				String cpAval = "";
				Long cveCiudadAval = 0L;
				Long cveEstadoAval = 0L;
				
				List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
				if(!cpListAval.isEmpty()) {
					for (Cp element : cpListAval) {
						List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
						
						if(!catCiudadesListAval.isEmpty()) {
							for (CatCiudades elementDos : catCiudadesListAval) {
								cveCiudadAval = elementDos.getCveCiudad();
								asentaAval = element.getIdCp().toString();
								cpAval = element.getCp();
								cveEstadoAval = element.getCatEstados().getCveEstado();
								break;
							}
						}
					}
				}
			
				domiciliosAval.setColonia(asentaAval);
				domiciliosAval.setCp(cpAval);
				domiciliosAval.setCatCiudades(new CatCiudades(cveCiudadAval));
				domiciliosAval.setCatEstados(new CatEstados(cveEstadoAval));
			}
			domiciliosAval.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generalesAval.getIdTiposDomiciliosAval()));
			guardar(domiciliosAval);
		}
		/////////////////////////////////////////////	
			
			
		Long idTelefono = getMaxID(Telefonos.class, "idTelefono");
		Telefonos telefonos = new Telefonos();
		telefonos.setIdTelefono(idTelefono);
		telefonos.setLada(generales.getLadaCelular());
		telefonos.setTelefono(generales.getCelularNumero());
		telefonos.setCatTipoTelefonos(new CatTipoTelefonos(3L));
		guardar(telefonos);
		
		/////////////////////////////////////////////
		Long idTelefonoAval = null;
		if(activarAval) {
			idTelefonoAval = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosAval = new Telefonos();
			telefonosAval.setIdTelefono(idTelefonoAval);
			telefonosAval.setLada(generales.getLadaCelular());
			telefonosAval.setTelefono(generales.getCelularNumero());
			telefonosAval.setCatTipoTelefonos(new CatTipoTelefonos(2L));
			guardar(telefonosAval);
		}
		/////////////////////////////////////////////
					
		Long ultimoCveModeloNegativo = 0L;
		List<CatModelos> catModelosList = (List<CatModelos>) findByProperties(CatModelos.class, "id.cveModelo != ? and id.cveModelo = ( select min(cm2.id.cveModelo)  from CatModelos cm2 )", SiafaConstantes.CERO_LONG);
		if(!catModelosList.isEmpty()) {
			for (CatModelos element : catModelosList) {
				ultimoCveModeloNegativo = element.getId().getCveModelo();
				ultimoCveModeloNegativo = ultimoCveModeloNegativo - 1L;
				break;
			}
		}
		
		CatModelos catModelosNuevo = new CatModelos();
		catModelosNuevo.setId(new CatModelosId(ultimoCveModeloNegativo,new CatMarcas(-65L),2025L,new CatTiposRamo(401L) ));
		catModelosNuevo.setDescripcion("MODELO_LD_AUTO_MORAL_"+generales.getLd()+"_"+idProsOper);
		guardar(catModelosNuevo);
		
		FmatFTCatModeloBroker fmatFTCatModeloBrokerNuevo = new FmatFTCatModeloBroker();
		fmatFTCatModeloBrokerNuevo.setIdDescripcion("999999999999");
		fmatFTCatModeloBrokerNuevo.setIdTipo(1000L);
		fmatFTCatModeloBrokerNuevo.setId(new FmatFTCatModeloBrokerId());
		fmatFTCatModeloBrokerNuevo.getId().setCatModelos(catModelosNuevo);
		fmatFTCatModeloBrokerNuevo.getId().setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
		guardar(fmatFTCatModeloBrokerNuevo);
		
		Long idVehiculo = getMaxID(Vehiculos.class, "idVehiculo");
		Vehiculos vehiculos = new Vehiculos();
		vehiculos.setIdVehiculo(idVehiculo);
		vehiculos.setUsado(vehiculo.getNuevoUsado());
		vehiculos.setFechaFactura((vehiculo.getNuevoUsado()=="S"?new Date():null));
		
		RelUsuarioNivel relUsuarioNivel =(RelUsuarioNivel) findUniqueByProperties(RelUsuarioNivel.class, "idDatosPerNivel = ?", generales.getIdDatosPerNivel());
		vehiculos.setUsuario(relUsuarioNivel.getCatUsuarios().getUsuario());
		vehiculos.setFechaCambio(new Date());
		vehiculos.setCatModelos(catModelosNuevo);
	
		if(new Long(401).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
			vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(1L));
		}else if(new Long(405).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
			vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(12L));
		}else if(new Long(406).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
			vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(14L));
			vehiculos.getCatTipoVehiculo().setCatTiposRamo(new CatTiposRamo(406L));
		}
		
		vehiculos.setCatCiudades(new CatCiudades(9011L));
		vehiculos.setCatEstados(new CatEstados(9L));
		vehiculos.setCveUsoVehiculo(vehiculo.getCveUsoVehiculo());
		vehiculos.setSerie("00000000000000000");
		vehiculos.setNumMotor("00000000000000000");
		vehiculos.getCatModelos().setDescripcion("MODELO_LD_AUTO_MORAL_"+generales.getLd()+"_"+idProsOper);
		guardar(vehiculos);
		
		/////////////////////////////////////////////////
		Long idEmpleoAval = null;
		Long idDomicilioEmpleoAval = null;
		Long idTelefonoEmpleoAval = null;
		
		if(activarAval) {
			idEmpleoAval = getMaxID(Empleos.class, "idEmpleo");;
			Empleos empleosAval = new Empleos();
			empleosAval.setIdEmpleo(idEmpleoAval);
			empleosAval.setNombre(laboralesAval.getEmpresaAval());
			empleosAval.setEmail(laboralesAval.getEmailAval());
			empleosAval.setPaginaWeb(null);
			empleosAval.setAniosLaborados(laboralesAval.getAntiguedadAniosLaboralesAval());
			empleosAval.setPuesto(laboralesAval.getPuestoAval());
			empleosAval.setGiro(laboralesAval.getActividadPrincipalAval());
			empleosAval.setCatTiposContrato(new CatTiposContrato(laboralesAval.getCveContratoAval()));
			empleosAval.setCatActividades(new CatActividades(laboralesAval.getCveActividadAval()));
			empleosAval.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(laboralesAval.getIdClienteEmpleadoAval()));
			empleosAval.setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(laboralesAval.getIdCatSectorEmpresaAval()));
			empleosAval.setMesesLaborados(laboralesAval.getAntiguedadMesesLaboralesAval());
			empleosAval.setNombreJefeInmediato(null);
			empleosAval.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(laboralesAval.getIdEmpleoInegiAval()));
			empleosAval.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(laboralesAval.getIdActividadEcoCnbvAval()));
			empleosAval.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(laboralesAval.getIdRegimenFiscalAval()));
			
			if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Arrendamiento).equals(laboralesAval.getIdRegimenFiscalAval())
					|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(laboralesAval.getIdRegimenFiscalAval())
					|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Coordinados).equals(laboralesAval.getIdRegimenFiscalAval())
					|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(laboralesAval.getIdRegimenFiscalAval())){
				empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));

			}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Demas_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(laboralesAval.getIdRegimenFiscalAval()) || 
					new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(laboralesAval.getIdRegimenFiscalAval()) || 
					new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(laboralesAval.getIdRegimenFiscalAval())){
				empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));

			}
			guardar(empleosAval);
			
			idDomicilioEmpleoAval = getMaxID(Domicilios.class, "idDomicilio");
			Domicilios domiciliosEmpleoAval = new Domicilios();
			domiciliosEmpleoAval.setIdDomicilio(idDomicilioEmpleoAval);
			domiciliosEmpleoAval.setCalle(laboralesAval.getNombreCalleLaboralesAval());
			domiciliosEmpleoAval.setNumeroExt(laboralesAval.getNumExternoLaboralesAval());
			if(laboralesAval.getNumInternoLaboralesAval() != null) {
				domiciliosEmpleoAval.setNumeroInt((laboralesAval.getNumInternoLaboralesAval()=="null"?"":laboralesAval.getNumInternoLaboralesAval()));
			}
			domiciliosEmpleoAval.setAniosResidencia(laboralesAval.getAntiguedadAniosLaboralesAval());
			domiciliosEmpleoAval.setMesesResidencia(laboralesAval.getAntiguedadMesesLaboralesAval());
			domiciliosEmpleoAval.setCatTiposCalle(new CatTiposCalle(laboralesAval.getCveTipoCalleLaboralesAval()));
			
			if(coloniaValidaLaboralesAval) {
					String asentaEmpleoAval = "";
					String cpEmpleoAval = "";
					Long cveCiudadEmpleoAval = 0L;
					Long cveEstadoEmpleoAval = 0L;
					
					List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
					if(!cpListEmpleoAval.isEmpty()) {
						for (Cp element : cpListEmpleoAval) {
							List<CatCiudades> catCiudadesListEmpleoAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
							
							if(!catCiudadesListEmpleoAval.isEmpty()) {
								for (CatCiudades elementDos : catCiudadesListEmpleoAval) {
									cveCiudadEmpleoAval = elementDos.getCveCiudad();
									asentaEmpleoAval = element.getIdCp().toString();
									cpEmpleoAval = element.getCp();
									cveEstadoEmpleoAval = element.getCatEstados().getCveEstado();
									break;
								}
							}
						}
					}
					domiciliosEmpleoAval.setColonia(asentaEmpleoAval);
					domiciliosEmpleoAval.setCp(cpEmpleoAval);
					domiciliosEmpleoAval.setCatCiudades(new CatCiudades(cveCiudadEmpleoAval));
					domiciliosEmpleoAval.setCatEstados(new CatEstados(cveEstadoEmpleoAval));

			}
			guardar(domiciliosEmpleoAval);

			idTelefonoEmpleoAval = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosEmpleoAval = new Telefonos();
			telefonosEmpleoAval.setIdTelefono(idTelefonoEmpleoAval);
			telefonosEmpleoAval.setLada(laboralesAval.getLadaOficinaAval());
			telefonosEmpleoAval.setTelefono(laboralesAval.getOficinaNumeroAval());
			telefonosEmpleoAval.setExtension(laboralesAval.getOficinaExtAval());
			telefonosEmpleoAval.setCatTipoTelefonos(new CatTipoTelefonos(2L));
			guardar(telefonosEmpleoAval);
		}
		
		/////////////////////////////////////////////
		Long idIefAval = null;
		if(activarAval) {
			idIefAval = getMaxID(InfEconomicaFisica.class, "idIef");
			InfEconomicaFisica infEconomicaFisicaAval = new InfEconomicaFisica();
			infEconomicaFisicaAval.setIdIef(idIefAval);
			//infEconomicaFisica.setDescripcionOrigenRecursos(cpEmpleo);
			//infEconomicaFisica.setDetalleOrigenOtros(cpEmpleo);
			infEconomicaFisicaAval.setEfirma(economicosAval.getEfirmaAval());
			infEconomicaFisicaAval.setEgresoBienRaiz(economicosAval.getEgresoAlquilerHipotecaAval());
			infEconomicaFisicaAval.setEgresoFijo(economicosAval.getEgresoMensualFijoAval());
			infEconomicaFisicaAval.setIdOrigenRecursos(economicosAval.getIdOrigenRecursosAval());
			infEconomicaFisicaAval.setIngresoBienRaiz(economicosAval.getVariableAval());
			infEconomicaFisicaAval.setIngresoBienRaizConcepto(economicosAval.getConceptoVariableAval());
			infEconomicaFisicaAval.setIngresoBruto(economicosAval.getBrutoAval());
			infEconomicaFisicaAval.setIngresoFijo(economicosAval.getNetoAval());
			infEconomicaFisicaAval.setIngresoOtroConcepto(economicosAval.getConceptoOtrosIngresosAval());
			infEconomicaFisicaAval.setOtroIngreso(economicosAval.getOtrosIngresosAval());
			infEconomicaFisicaAval.setPatrimonio(economicosAval.getValorPatrimonioAval());
			infEconomicaFisicaAval.setPatrimonioConcepto(economicosAval.getValorPatrimonioDescripcionAval());
			infEconomicaFisicaAval.setVehiculoModelo(economicosAval.getVehiculoPropioDescripcionAval());
			infEconomicaFisicaAval.setVehiculoSn(economicosAval.getVehiculoPropioAval());
			guardar(infEconomicaFisicaAval);
		}
		/////////////////////////////////////////////
		
		Long idRefPersonalesParentesco = null;
		if(activarAval) {
			idRefPersonalesParentesco = getMaxID(RefPersonales.class, "idRefPersonales");
			RefPersonales refPersonalesParentesco = new RefPersonales();
			refPersonalesParentesco.setIdRefPersonales(idRefPersonalesParentesco);
			refPersonalesParentesco.setAniosConocer(null);
			refPersonalesParentesco.setCatParentescos(new CatParentescos(generalesAval.getCveParentescoAval()));
			refPersonalesParentesco.setMaterno(generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
			refPersonalesParentesco.setNombre(generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
			refPersonalesParentesco.setPaterno(generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
			guardar(refPersonalesParentesco);
		}
		
		
		
		CatTarifas catTarifas = new CatTarifas();
		catTarifas.setAntiguedad(2099L);
		catTarifas.setCatTipoAutoTarifa(new CatTipoAutoTarifa(1L));
		catTarifas.setCatTipoPersonaTarifa(new CatTipoPersonaTarifa(1L));
		//catTarifas.setCveTarifa(idCondicion);
		catTarifas.setFechaFinVigencia(Parser.mkDate("01/01/2000"));
		catTarifas.setFechaInicioVigencia(Parser.mkDate("01/01/2000"));
		catTarifas.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(1L));
		catTarifas.setFmatfTCatEstatusTarifa(new FmatfTCatEstatusTarifa(1L));
		catTarifas.setFmatFtCatTipoPolizaTarifa(new FmatFtCatTipoPolizaTarifa(1L,"Plan Anual","S","N","N"));
		catTarifas.setNombre("TARIFA_LD_AUTO_"+generales.getLd()+"_"+idProsOper);
		guardar(catTarifas);
		
		CondicionesTarifa condicionesTarifa = new CondicionesTarifa();
		condicionesTarifa.setCatTarifas(catTarifas);
		condicionesTarifa.setCatTasas(new CatTasas(1L));
		condicionesTarifa.setComisionApertura(0.0);
		condicionesTarifa.setComisionPrescriptor(0.0);
		condicionesTarifa.setComisionUDI(0.0);
		condicionesTarifa.setEnganche(0.0);
		//condicionesTarifa.setIdCondicion(idCotizacion);
		condicionesTarifa.setPlazoFinal(12L);
		condicionesTarifa.setPlazoInicial(72L);
		condicionesTarifa.setSobreTasa(0.0);
		condicionesTarifa.setTasaBase(generales.getTarifa());
		guardar(condicionesTarifa);
		
		
		Long idCotizacion = null;
		idCotizacion = getMaxID(Cotizaciones.class, "idCotizacion");
		Cotizaciones cotizaciones = new Cotizaciones();
		
		cotizaciones.setCat(generales.getCatOrigen());
		//cotizaciones.setCatBancos(null);
		cotizaciones.setCatIva(new CatIva(5L));
		//cotizaciones.setCatTiposContrato(null);
		//cotizaciones.setCatTiposCuenta(null);
		cotizaciones.setCatTiposMoneda(new CatTiposMoneda(1L));
		//cotizaciones.setComisionInteresTotal(null);
		//cotizaciones.setComisionIvaTotal(null);
		cotizaciones.setCondicionesTarifa(condicionesTarifa);
		//cotizaciones.setDomiciliado(curp);
		//cotizaciones.setEjecutivoC(curp);
		cotizaciones.setEnganche(0.0);
		cotizaciones.setFechaFin(new Date());
		cotizaciones.setFechaInicio(new Date());
		//cotizaciones.setFechaInicioCarencia(null);
		cotizaciones.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
		cotizaciones.setIdCotizacion(idCotizacion);
		cotizaciones.setMensualidad(generales.getMensualidadOrigen());
		cotizaciones.setNumCuenta("");
		//cotizaciones.setOriginalComisionInteres(null);
		//cotizaciones.setOriginalComisionIva(null);
		cotizaciones.setPlazo(generales.getPlazoNuevo());
		//cotizaciones.setPlazoCarencia(idCotizacion);
		//cotizaciones.setRegionalCi(curp);
		//cotizaciones.setResidenciaMovtosCotizacions(null);
		//cotizaciones.setSucursalCi(curp);
		//cotizaciones.setTipoCotizacion(curp);
		//cotizaciones.setTitularCuenta(curp);
		cotizaciones.setValorVehiculo(generales.getValorVehiculo());
		//cotizaciones.setVariantesConfianzas(null);
		//cotizaciones.setVariantesExtras(null);
		cotizaciones.setVendedor("X");
		guardar(cotizaciones);
		
		ResidenciaMovtosCotizacion residenciaMovtosCotizacion = new ResidenciaMovtosCotizacion();
		residenciaMovtosCotizacion.setMonto(generales.getImporteFinanciarNuevo());
		residenciaMovtosCotizacion.setCatFormaLiquidacion(new CatFormaLiquidacion(1L));
		residenciaMovtosCotizacion.setId(new ResidenciaMovtosCotizacionId(new CatOpcionesAccesorios(1L),new Cotizaciones(idCotizacion)));
		guardar(residenciaMovtosCotizacion);
		
		CatProveedores catProveedores =  (CatProveedores) findUniqueByProperties(CatProveedores.class, "idProveedor = ? ", 2796L);
		RelPagoProveedor relPagoProveedor = new RelPagoProveedor();
		relPagoProveedor.setId(new RelPagoProveedorId());
		relPagoProveedor.getId().setCatProveedores(catProveedores);
		relPagoProveedor.getId().setResidenciaMovtosCotizacion(residenciaMovtosCotizacion);
		guardar(relPagoProveedor);
		
		Prospecto prospectoProsMorales = new Prospecto();
		prospectoProsMorales.setId(new ProspectoId());
		prospectoProsMorales.getId().setCatPersonas(new CatPersonas(2L));
		prospectoProsMorales.getId().setCatAccesorios(new CatAccesorios(9L));
		prospectoProsMorales.getId().setIdPersona(idPersona);
		prospectoProsMorales.getId().setIdAccesorio(idProsMoral);
		prospectoProsMorales.getId().setCatRoles(new CatRoles(1L));
		prospectoProsMorales.setStatusActivo("S");
		prospectoProsMorales.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoProsMorales);
		
		Prospecto prospectoJuridico = new Prospecto();
		prospectoJuridico.setId(new ProspectoId());
		prospectoJuridico.getId().setCatPersonas(new CatPersonas(2L));
		prospectoJuridico.getId().setCatAccesorios(new CatAccesorios(12L));
		prospectoJuridico.getId().setIdPersona(idPersona);
		prospectoJuridico.getId().setIdAccesorio(idInfJuridica);
		prospectoJuridico.getId().setCatRoles(new CatRoles(1L));
		prospectoJuridico.setStatusActivo("S");
		prospectoJuridico.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoJuridico);
		
		Prospecto prospectoEconomicaMoral = new Prospecto();
		prospectoEconomicaMoral.setId(new ProspectoId());
		prospectoEconomicaMoral.getId().setCatPersonas(new CatPersonas(2L));
		prospectoEconomicaMoral.getId().setCatAccesorios(new CatAccesorios(15L));
		prospectoEconomicaMoral.getId().setIdPersona(idPersona);
		prospectoEconomicaMoral.getId().setIdAccesorio(idIem);
		prospectoEconomicaMoral.getId().setCatRoles(new CatRoles(1L));
		prospectoEconomicaMoral.setStatusActivo("S");
		prospectoEconomicaMoral.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoEconomicaMoral);
		
//		Prospecto prospectoRefComerciales = new Prospecto();
//		prospectoRefComerciales.setId(new ProspectoId());
//		prospectoRefComerciales.getId().setCatPersonas(new CatPersonas(1L));
//		prospectoRefComerciales.getId().setCatAccesorios(new CatAccesorios(20L));
//		prospectoRefComerciales.getId().setIdPersona(idPersona);
//		prospectoRefComerciales.getId().setIdAccesorio(idRefComercial);
//		prospectoRefComerciales.getId().setCatRoles(new CatRoles(1L));
//		prospectoRefComerciales.setStatusActivo("S");
//		prospectoRefComerciales.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
//		guardar(prospectoRefComerciales);
		
		Prospecto prospectoAccionista = new Prospecto();
		prospectoAccionista.setId(new ProspectoId());
		prospectoAccionista.getId().setCatPersonas(new CatPersonas(1L));
		prospectoAccionista.getId().setCatAccesorios(new CatAccesorios(23L));
		prospectoAccionista.getId().setIdPersona(idPersonaAccionista);
		prospectoAccionista.getId().setIdAccesorio(idProsAccionista);
		prospectoAccionista.getId().setCatRoles(new CatRoles(11L));
		prospectoAccionista.setStatusActivo("S");
		prospectoAccionista.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoAccionista);
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoProsFisicoAval = new Prospecto();
			prospectoProsFisicoAval.setId(new ProspectoId());
			prospectoProsFisicoAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoProsFisicoAval.getId().setCatAccesorios(new CatAccesorios(4L));
			prospectoProsFisicoAval.getId().setIdPersona(idPersonaAval);
			prospectoProsFisicoAval.getId().setIdAccesorio(idProsFisicoAval);
			prospectoProsFisicoAval.getId().setCatRoles(new CatRoles(2L));
			prospectoProsFisicoAval.setStatusActivo("S");
			prospectoProsFisicoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoProsFisicoAval);
		}
		////////////////////////////////
		
		Prospecto prospectoDomicilio = new Prospecto();
		prospectoDomicilio.setId(new ProspectoId());
		prospectoDomicilio.getId().setCatPersonas(new CatPersonas(2L));
		prospectoDomicilio.getId().setCatAccesorios(new CatAccesorios(1L));
		prospectoDomicilio.getId().setIdPersona(idPersona);
		prospectoDomicilio.getId().setIdAccesorio(idDomicilio);
		prospectoDomicilio.getId().setCatRoles(new CatRoles(1L));
		prospectoDomicilio.setStatusActivo("S");
		prospectoDomicilio.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoDomicilio);	
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoDomicilioAval = new Prospecto();
			prospectoDomicilioAval.setId(new ProspectoId());
			prospectoDomicilioAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoDomicilioAval.getId().setCatAccesorios(new CatAccesorios(1L));
			prospectoDomicilioAval.getId().setIdPersona(idPersonaAval);
			prospectoDomicilioAval.getId().setIdAccesorio(idDomicilioAval);
			prospectoDomicilioAval.getId().setCatRoles(new CatRoles(2L));
			prospectoDomicilioAval.setStatusActivo("S");
			prospectoDomicilioAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDomicilioAval);
		}
		////////////////////////////////
		
		Prospecto prospectoTelefono = new Prospecto();
		prospectoTelefono.setId(new ProspectoId());
		prospectoTelefono.getId().setCatPersonas(new CatPersonas(2L));
		prospectoTelefono.getId().setCatAccesorios(new CatAccesorios(2L));
		prospectoTelefono.getId().setIdPersona(idPersona);
		prospectoTelefono.getId().setIdAccesorio(idTelefono);
		prospectoTelefono.getId().setCatRoles(new CatRoles(1L));
		prospectoTelefono.setStatusActivo("S");
		prospectoTelefono.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoTelefono);
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoTelefonoAval = new Prospecto();
			prospectoTelefonoAval.setId(new ProspectoId());
			prospectoTelefonoAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoTelefonoAval.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoAval.getId().setIdPersona(idPersonaAval);
			prospectoTelefonoAval.getId().setIdAccesorio(idTelefonoAval);
			prospectoTelefonoAval.getId().setCatRoles(new CatRoles(2L));
			prospectoTelefonoAval.setStatusActivo("S");
			prospectoTelefonoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoAval);
		}
		//////////////////////////////// VEHICULO Y COTIZACION
		
		//if(fmatFTCatModeloBroker != null) {
			Prospecto prospectoVehiculo = new Prospecto();
			prospectoVehiculo.setId(new ProspectoId());
			prospectoVehiculo.getId().setCatPersonas(new CatPersonas(1L));
			prospectoVehiculo.getId().setCatAccesorios(new CatAccesorios(14L));
			prospectoVehiculo.getId().setIdPersona(idPersona);
			prospectoVehiculo.getId().setIdAccesorio(idVehiculo);
			prospectoVehiculo.getId().setCatRoles(new CatRoles(1L));
			prospectoVehiculo.setStatusActivo("S");
			prospectoVehiculo.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoVehiculo);
		//}	
		
		Prospecto prospectoCotizacion = new Prospecto();
		prospectoCotizacion.setId(new ProspectoId());
		prospectoCotizacion.getId().setCatPersonas(new CatPersonas(1L));
		prospectoCotizacion.getId().setCatAccesorios(new CatAccesorios(8L));
		prospectoCotizacion.getId().setIdPersona(idVehiculo);
		prospectoCotizacion.getId().setIdAccesorio(idCotizacion);
		prospectoCotizacion.getId().setCatRoles(new CatRoles(8L));
		prospectoCotizacion.setStatusActivo("S");
		prospectoCotizacion.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoCotizacion);
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoEmpleosAval = new Prospecto();
			prospectoEmpleosAval.setId(new ProspectoId());
			prospectoEmpleosAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(3L));
			prospectoEmpleosAval.getId().setIdPersona(idPersonaAval);
			prospectoEmpleosAval.getId().setIdAccesorio(idEmpleoAval);
			prospectoEmpleosAval.getId().setCatRoles(new CatRoles(2L));
			prospectoEmpleosAval.setStatusActivo("S");
			prospectoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoEmpleosAval);
			
			Prospecto prospectoDomicilioEmpleosAval = new Prospecto();
			prospectoDomicilioEmpleosAval.setId(new ProspectoId());
			prospectoDomicilioEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
			prospectoDomicilioEmpleosAval.getId().setCatAccesorios(new CatAccesorios(1L));
			prospectoDomicilioEmpleosAval.getId().setIdPersona(idEmpleoAval);
			prospectoDomicilioEmpleosAval.getId().setIdAccesorio(idDomicilioEmpleoAval);
			prospectoDomicilioEmpleosAval.getId().setCatRoles(new CatRoles(6L));
			prospectoDomicilioEmpleosAval.setStatusActivo("S");
			prospectoDomicilioEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDomicilioEmpleosAval);				
			
			Prospecto prospectoTelefonoEmpleosAval = new Prospecto();
			prospectoTelefonoEmpleosAval.setId(new ProspectoId());
			prospectoTelefonoEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
			prospectoTelefonoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoEmpleosAval.getId().setIdPersona(idEmpleoAval);
			prospectoTelefonoEmpleosAval.getId().setIdAccesorio(idTelefonoEmpleoAval);
			prospectoTelefonoEmpleosAval.getId().setCatRoles(new CatRoles(6L));
			prospectoTelefonoEmpleosAval.setStatusActivo("S");
			prospectoTelefonoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoEmpleosAval);
		}
		
		////////////////////////////////
		if(activarAval){
			Prospecto prospectoEconomicaAval = new Prospecto();
			prospectoEconomicaAval.setId(new ProspectoId());
			prospectoEconomicaAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoEconomicaAval.getId().setCatAccesorios(new CatAccesorios(6L));
			prospectoEconomicaAval.getId().setIdPersona(idPersonaAval);
			prospectoEconomicaAval.getId().setIdAccesorio(idIefAval);
			prospectoEconomicaAval.getId().setCatRoles(new CatRoles(2L));
			prospectoEconomicaAval.setStatusActivo("S");
			prospectoEconomicaAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoEconomicaAval);
		}
		////////////////////////////////
		
		
		Prospecto prospectoDocumentos = new Prospecto();
		prospectoDocumentos.setId(new ProspectoId());
		prospectoDocumentos.getId().setCatPersonas(new CatPersonas(2L));
		prospectoDocumentos.getId().setCatAccesorios(new CatAccesorios(10L));
		prospectoDocumentos.getId().setIdPersona(idPersona);
		prospectoDocumentos.getId().setIdAccesorio(documentos.getIdDocumento());
		prospectoDocumentos.getId().setCatRoles(new CatRoles(1L));
		prospectoDocumentos.setStatusActivo("S");
		prospectoDocumentos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoDocumentos);
		
		if(activarAval){
			Prospecto prospectoDocumentosAval = new Prospecto();
			prospectoDocumentosAval.setId(new ProspectoId());
			prospectoDocumentosAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoDocumentosAval.getId().setCatAccesorios(new CatAccesorios(10L));
			prospectoDocumentosAval.getId().setIdPersona(idPersonaAval);
			prospectoDocumentosAval.getId().setIdAccesorio(documentosAval.getIdDocumentoAval());
			prospectoDocumentosAval.getId().setCatRoles(new CatRoles(2L));
			prospectoDocumentosAval.setStatusActivo("S");
			prospectoDocumentosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDocumentosAval);
		}
		
		if(activarAval) {
			Prospecto prospectoParentesco = new Prospecto();
			prospectoParentesco.setId(new ProspectoId());
			prospectoParentesco.getId().setCatPersonas(new CatPersonas(1L));
			prospectoParentesco.getId().setCatAccesorios(new CatAccesorios(17L));
			prospectoParentesco.getId().setIdPersona(idPersonaAval);
			prospectoParentesco.getId().setIdAccesorio(idRefPersonalesParentesco);
			prospectoParentesco.getId().setCatRoles(new CatRoles(2L));
			prospectoParentesco.setStatusActivo("S");
			prospectoParentesco.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoParentesco);
		}
		
		
		FmatFtLdAutoControl fmatFtLdAutoControl = (FmatFtLdAutoControl) findUniqueByProperties(FmatFtLdAutoControl.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		if(fmatFtLdAutoControl != null) {

			fmatFtLdAutoControl.setFecha(new Date());
			fmatFtLdAutoControl.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatFtLdAutoControl.setLdVinculado(generales.getLd());
			
			fmatFtLdAutoControl.setAseguradoraAutoOrigen(generales.getAseguradoraAuto());
			fmatFtLdAutoControl.setAseguradoraVidaOrigen("");
			fmatFtLdAutoControl.setSeguroAutoOrigen(generales.getSeguroAuto());
			fmatFtLdAutoControl.setSeguroVidaOrigen(0.0);
			fmatFtLdAutoControl.setPlazoOriginal(generales.getPlazoOriginal());
			fmatFtLdAutoControl.setImporteFinanciarOrigen(generales.getImporteFinanciarOriginal());
			fmatFtLdAutoControl.setFechaFirma(Parser.mkDate(generales.getFechaFirma()));
			fmatFtLdAutoControl.setProducto(2L);
			guardar(fmatFtLdAutoControl);
		}else {
			
			FmatFtLdAutoControl fmatFtLdAutoControlNuevo = new FmatFtLdAutoControl();
			fmatFtLdAutoControlNuevo.setFecha(new Date());
			fmatFtLdAutoControlNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatFtLdAutoControlNuevo.setLdVinculado(generales.getLd());
			
			fmatFtLdAutoControlNuevo.setAseguradoraAutoOrigen(generales.getAseguradoraAuto());
			fmatFtLdAutoControlNuevo.setAseguradoraVidaOrigen("");
			fmatFtLdAutoControlNuevo.setSeguroAutoOrigen(Parser.round2(generales.getSeguroAuto()));
			fmatFtLdAutoControlNuevo.setSeguroVidaOrigen(0.0);
			fmatFtLdAutoControlNuevo.setPlazoOriginal(generales.getPlazoOriginal());
			fmatFtLdAutoControlNuevo.setImporteFinanciarOrigen(Parser.round2(generales.getImporteFinanciarOriginal()));
			fmatFtLdAutoControlNuevo.setFechaFirma(Parser.mkDate(generales.getFechaFirma()));
			fmatFtLdAutoControlNuevo.setProducto(new Long(2));
			guardar(fmatFtLdAutoControlNuevo);
		}		
		System.out.println("LD: "+generales.getLd());
		
		respuestaArray[0] = idProsOper.toString();
		respuestaArray[1] = faltantesDatosGenerales;
		respuestaArray[2] = faltantesDatosLaborales;
		respuestaArray[3] = faltantesDatosEconomicos;
		respuestaArray[4] = faltantesDatosPersonalesUno;
		respuestaArray[5] = faltantesDatosPersonalesDos;
		respuestaArray[6] = faltantesDatosDocumentos;
		respuestaArray[7] = faltantesDatosVehiculo;
		respuestaArray[8] = faltantesDatosExtranjero;
		respuestaArray[9] = faltantesDatosGeneralesAval;
		respuestaArray[10] = faltantesDatosLaboralesAval;
		respuestaArray[11]= faltantesDatosEconomicosAval;
		respuestaArray[12]= faltantesDatosDocumentosAval;
		respuestaArray[13] = "se guardo la solictud "+idProsOper;
		
		return respuestaArray;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al guardarSolicitudLdAutoMorales");
		}
}
	
	public String[] guardarSolicitudLdCpersFisicas(final DatosGeneralesPanelBean generales, final DatosLaboralesPanelBean laborales
			, final DatosEconomicosCPersBean economicos, final DatosRefPersonalesUnoPanelBean personalesUno
			, final DatosRefPersonalesDosPanelBean personalesDos
			, final DatosDocumentosPanelBean documentos, final DatosVehiculoPanelBean vehiculo, final DatosExtranjeroPanelBean extranjero
			, final DatosGeneralesAvalPanelBean generalesAval, final DatosLaboralesAvalPanelBean laboralesAval
			, final DatosEconomicosAvalPanelBean economicosAval, final DatosDocumentosAvalPanelBean documentosAval
			, final Boolean activarAval, final Boolean activarExtranjero) 
					throws FinanMadridException {
		log.debug("Cargando guardarSolicitudLdAutoFisicas...");
		try {
		System.out.println("Contrato:"+ generales.getLd());
			String faltantesDatosGenerales = "+FALTANTES_GENERALES: ";
			if(generales.getAntiguedadAnios()==null) {
				faltantesDatosGenerales += " AntiguedadAnios|";
			}
			if(generales.getAntiguedadMeses()==null) {
				faltantesDatosGenerales += "AntiguedadMeses|";
			}	
//			if(generales.getCargo()==null) {
//				faltantesDatosGenerales += "getCargo|";
//			}	
			if(generales.getCelularNumero()==null) {
				faltantesDatosGenerales += "CelularNumero|";
			}	
			if(generales.getClaveCiudad()==null) {
				faltantesDatosGenerales += "ClaveCiudad|";
			}	
			if(generales.getClaveCodigoPostal()==null) {
				faltantesDatosGenerales += "ClaveCodigoPostal|";
			}	
			if(generales.getClaveColonia()==null) {
				faltantesDatosGenerales += "ClaveColonia|";
			}	
			if(generales.getClaveEstado()==null) {
				faltantesDatosGenerales += "ClaveEstado|";
			}	
			Boolean coloniaValidaGenerales = false;
			if(generales.getClaveEstado()!=null && generales.getClaveColonia()!=null && 
					generales.getClaveCodigoPostal()!=null && generales.getClaveCiudad() != null) {

				Long conteoValidador = 0L;
				List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
				if(!cpList.isEmpty()) {
					for (Cp element : cpList) {
						List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
						
						if(!catCiudadesList.isEmpty()) {
							conteoValidador++;
							coloniaValidaGenerales = true;
						}
					}
				}
				if(conteoValidador <= SiafaConstantes.CERO_LONG) {
					faltantesDatosGenerales += "No se encontro colonia|";
				}
			}
			if(generales.getCurp()==null) {
				faltantesDatosGenerales += "Curp|";
			}	
			if(generales.getCveEdoCivil()==null) {
				faltantesDatosGenerales += "CveEdoCivil|";
			}else {
				List<CatEstadosCivil> catEstadosCivilList = (List<CatEstadosCivil>)findByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ",generales.getCveEdoCivil());
				if(catEstadosCivilList.isEmpty()) {
					faltantesDatosGenerales += "CveEdoCivil|";
				}
			}	
			if(generales.getCveEstado()==null) {
				faltantesDatosGenerales += "CveEstado|";
			}else {
				List<CatEstados> catEstadosList = (List<CatEstados>)findByProperties(CatEstados.class, "cveEstado = ? ",generales.getCveEstado());
				if(catEstadosList.isEmpty()) {
					faltantesDatosGenerales += "CveEstado|";
				}
			}
			if(generales.getCveGradoEstudios()==null) {
				faltantesDatosGenerales += "CveGradoEstudios|";
			}else {
				List<CatEstudios> catEstudiosList = (List<CatEstudios>)findByProperties(CatEstudios.class, "cveGradoEstudios = ? ",generales.getCveGradoEstudios());
				if(catEstudiosList.isEmpty()) {
					faltantesDatosGenerales += "CveGradoEstudios|";
				}
			}
			if(generales.getCveNacionalidad()==null) {
				faltantesDatosGenerales += "CveNacionalidad|";
			}else {
				List<CatNacionalidades> catNacionalidadesList = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",generales.getCveNacionalidad());
				if(catNacionalidadesList.isEmpty()) {
					faltantesDatosGenerales += "CveNacionalidad|";
				}
			}	
			if(generales.getCveTipoCalle()==null) {
				faltantesDatosGenerales += "CveTipoCalle|";
			}else {
				List<CatTiposCalle> catSituacionViviendaList = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generales.getCveTipoCalle());
				if(catSituacionViviendaList.isEmpty()) {
					faltantesDatosGenerales += "CveTipoCalle|";
				}
			}
			if(generales.getCveVivienda()==null) {
				faltantesDatosGenerales += "CveVivienda|";
			}else {
				List<CatSituacionVivienda> catSituacionViviendaList = (List<CatSituacionVivienda>)findByProperties(CatSituacionVivienda.class, "cveVivienda = ? ",generales.getCveVivienda());
				if(catSituacionViviendaList.isEmpty()) {
					faltantesDatosGenerales += "CveVivienda|";
				}
			}	
			if(generales.getDependiente()==null) {
				faltantesDatosGenerales += "Dependiente|";
			}	
			if(generales.getEmail()==null) {
				faltantesDatosGenerales += "Email|";
			}	
			if(generales.getFechaNacimiento()==null) {
				faltantesDatosGenerales += "FechaNacimiento|";
			}	
			if(generales.getIdDatosPerNivel()==null) {
				faltantesDatosGenerales += "IdDatosPerNivel|";
			}else {
				List<DatosPerNiveles> datosPerNivelesList = (List<DatosPerNiveles>)findByProperties(DatosPerNiveles.class, "idDatosPerNivel = ? ",generales.getIdDatosPerNivel());
				if(datosPerNivelesList.isEmpty()) {
					faltantesDatosGenerales += "IdDatosPerNivel|";
				}
			}
			if(generales.getIdTiposDomicilios()==null) {
				faltantesDatosGenerales += "IdTiposDomicilios|";
			}else {
				List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
				if(fmatfTCatTiposDomiciliosList.isEmpty()) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}
			}
//			if(generales.getLadaCelular()==null) {
//				faltantesDatosGenerales += "LadaCelular|";
//			}	
//			if(generales.getMaterno()==null) {
//				faltantesDatosGenerales += "getMaterno|";
//			}	
			if(generales.getNombre()==null) {
				faltantesDatosGenerales += "Nombre|";
			}	
			if(generales.getNombreCalle()==null) {
				faltantesDatosGenerales += "NombreCalle|";
			}	
			if(generales.getNumExterno()==null) {
				faltantesDatosGenerales += "NumExterno|";
			}	
//			if(generales.getNumInterno()==null) {
//				faltantesDatosGenerales += "getNumInterno|";
//			}	
			if(generales.getOcupadoCargoSiNo()==null) {
				faltantesDatosGenerales += "OcupadoCargoSiNo|";
			}	
			if(generales.getPaterno()==null) {
				faltantesDatosGenerales += "Paterno|";
			}	
			if(generales.getRfc()==null) {
				faltantesDatosGenerales += "Rfc|";
			}	
			if(generales.getSexo()==null) {
				faltantesDatosGenerales += "Sexo|";
			}else {
				if(!"M".equals(generales.getSexo())) {
					if(!"F".equals(generales.getSexo())) {
						faltantesDatosGenerales += "Sexo|";
					}
				}
			}	
			if(generales.getIdTiposDomicilios()==null) {
				generales.setIdTiposDomicilios(1L);
			}
			if(generales.getIdTiposDomicilios()==null) {
				faltantesDatosGenerales += "IdTiposDomicilios|";
			}else {
				List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
				if(fmatfTCatTiposDomiciliosList.isEmpty()) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}
			}
			
			
//			if(generales.getCveTarifa()==null) {
//				faltantesDatosGenerales += "CveTarifa|";
//			}else {
//				List<CatTarifas> catTarifasList = (List<CatTarifas>)findByProperties(CatTarifas.class, "cveTarifa = ? ",generales.getCveTarifa());
//				if(catTarifasList.isEmpty()) {
//					faltantesDatosGenerales += "cveTarifa|";
//				}
//			}	
			
			
			if(generales.getPlazoNuevo()==null) {
				faltantesDatosGenerales += "PlazoNuevo|";
			}	
			
			if(generales.getPlazoOriginal()==null) {
				faltantesDatosGenerales += "PlazoOriginal|";
			}
			
			if(generales.getSeguroAuto()==null) {
				faltantesDatosGenerales += "SeguroAuto|";
			}	
			
			if(generales.getSeguroVida()==null) {
				faltantesDatosGenerales += "SeguroVida|";
			}	
			
			if(generales.getAseguradoraAuto()==null) {
				faltantesDatosGenerales += "AseguradoraAuto|";
			}	
			
			if(generales.getLd()==null) {
				faltantesDatosGenerales += "LdAuto|";
			}	
			
			if(generales.getCatOrigen()==null) {
				faltantesDatosGenerales += "CatOrigen|";
			}
			
			if(generales.getMensualidadOrigen()==null) {
				faltantesDatosGenerales += "MensualidadOrigen|";
			}
			
			if(generales.getValorVehiculo()==null) {
				faltantesDatosGenerales += "ValorVehiculo|";
			}
			if(generales.getImporteFinanciarNuevo()==null) {
				faltantesDatosGenerales += "ImporteFinanciarNuevo|";
			}
			
			String faltantesDatosLaborales = "+FALTANTES_LABORALES: ";
			if(laborales.getActividadPrincipal()==null) {
				faltantesDatosLaborales += "ActividadPrincipal|";
			}else {
					if("N/A".equals(laborales.getActividadPrincipal())) {
						laborales.setActividadPrincipal("");
					}
			}
			if(laborales.getAntiguedadAniosLaborales()==null) {
				faltantesDatosLaborales += "AntiguedadAnios|";
			}	
			if(laborales.getAntiguedadMesesLaborales()==null) {
				faltantesDatosLaborales += "AntiguedadMeses|";
			}	
			if(laborales.getClaveCiudadLaborales()==null) {
				faltantesDatosLaborales += "ClaveCiudad|";
			}	
			if(laborales.getClaveCodigoPostalLaborales()==null) {
				faltantesDatosLaborales += "ClaveCodigoPostal|";
			}	
			if(laborales.getClaveColoniaLaborales()==null) {
				faltantesDatosLaborales += "ClaveColonia|";
			}	
			if(laborales.getClaveEstadoLaborales()==null) {
				faltantesDatosLaborales += "ClaveEstado|";
			}	
			Boolean coloniaValidaLaborales = false;
			if(laborales.getClaveEstadoLaborales()!=null && laborales.getClaveColoniaLaborales()!=null && 
					laborales.getClaveCodigoPostalLaborales()!=null && laborales.getClaveCiudadLaborales() != null) {

				Long conteoValidadorLaborales = 0L;
				List<Cp> cpListEmpleo = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						laborales.getClaveCodigoPostalLaborales(),Parser.mkLong(laborales.getClaveEstadoLaborales()),laborales.getClaveColoniaLaborales());
				if(!cpListEmpleo.isEmpty()) {
					for (Cp element : cpListEmpleo) {
						List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),laborales.getClaveCiudadLaborales());
						
						if(!catCiudadesList.isEmpty()) {
							conteoValidadorLaborales++;
							coloniaValidaLaborales = true;
						}
					}
				}
				if(conteoValidadorLaborales <= SiafaConstantes.CERO_LONG) {
					faltantesDatosLaborales += "No se encontro colonia|";
				}
			}
			if(laborales.getCveActividad()==null) {
				faltantesDatosLaborales += "CveActividad|";
			}else {
				List<CatActividades> catActividadesList = (List<CatActividades>)findByProperties(CatActividades.class, "cveActividad = ? ",laborales.getCveActividad());
				if(catActividadesList.isEmpty()) {
					faltantesDatosLaborales += "CveActividad|";
				}
			}	
			if(laborales.getCveContrato()==null) {
				faltantesDatosLaborales += "CveContrato|";
			}else {
				List<CatTiposContrato> catTiposContratoList = (List<CatTiposContrato>)findByProperties(CatTiposContrato.class, "cveContrato = ? ",laborales.getCveContrato());
				if(catTiposContratoList.isEmpty()) {
					faltantesDatosLaborales += "CveContrato|";
				}
			}	
			
			if(laborales.getCveProfesion()==null) {
				laborales.setCveProfesion(315L);
			}
			if(laborales.getCveProfesion()==null) {
				faltantesDatosLaborales += "CveProfesion|";
			}else {
				List<CatProfesiones> catProfesionesList = (List<CatProfesiones>)findByProperties(CatProfesiones.class, "cveProfesion = ? ",laborales.getCveProfesion());
				if(catProfesionesList.isEmpty()) {
					faltantesDatosLaborales += "CveProfesion|";
				}
			}
			if(laborales.getCveTipoCalleLaborales()==null) {
				faltantesDatosLaborales += "CveTipoCalle|";
			}else {
				List<CatTiposCalle> catTiposCalleList = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",laborales.getCveTipoCalleLaborales());
				if(catTiposCalleList.isEmpty()) {
					faltantesDatosLaborales += "CveTipoCalle|";
				}
			}	
			if(laborales.getEmailLaborales()==null) {
				faltantesDatosLaborales += "EmailLaborales|";
			}	
			if(laborales.getEmpresa()==null) {
				faltantesDatosLaborales += "Empresa|";
			}	
//			if(laborales.getFechaContratoActual()==null) {
//				faltantesDatosLaborales += "FechaContratoActual|";
//			}	
			
//			if(laborales.getIdActividadEcoCnbv()==null) {
//				faltantesDatosLaborales += "IdActividadEcoCnbv|";
//			}else {
			if(laborales.getIdActividadEcoCnbv()!=null) {
				List<FmatfTCatActividadEcoCnbv> fmatfTCatActividadEcoCnbvList = (List<FmatfTCatActividadEcoCnbv>)findByProperties(FmatfTCatActividadEcoCnbv.class, "claveActividad = ? ",laborales.getIdActividadEcoCnbv().toString());
				if(fmatfTCatActividadEcoCnbvList.isEmpty()) {
					laborales.setIdActividadEcoCnbv(null);
//					faltantesDatosLaborales += "IdActividadEcoCnbv|";
				}else {
					for(FmatfTCatActividadEcoCnbv element:fmatfTCatActividadEcoCnbvList) {
						laborales.setIdActividadEcoCnbv(element.getIdActividadEcoCnbv());	
					}
					
				}
			}
			if(laborales.getIdCatSectorEmpresa()==null) {
				faltantesDatosLaborales += "IdCatSectorEmpresa|";
			}else {
				List<FmatfTCatSectorEmpresa> fmatfTCatSectorEmpresaList = (List<FmatfTCatSectorEmpresa>)findByProperties(FmatfTCatSectorEmpresa.class, "idCatSectorEmpresa = ? ",laborales.getIdCatSectorEmpresa());
				if(fmatfTCatSectorEmpresaList.isEmpty()) {
					faltantesDatosLaborales += "IdCatSectorEmpresa|";
				}
			}	
			if(laborales.getIdClienteEmpleado()==null) {
				faltantesDatosLaborales += "IdClienteEmpleado|";
			}else {
				List<FmatfTCatClienteEmpleado> fmatfTCatClienteEmpleadoList = (List<FmatfTCatClienteEmpleado>)findByProperties(FmatfTCatClienteEmpleado.class, "idClienteEmpleado = ? ",laborales.getIdClienteEmpleado());
				if(fmatfTCatClienteEmpleadoList.isEmpty()) {
					faltantesDatosLaborales += "IdClienteEmpleado|";
				}
			}	
			if(laborales.getIdEmpleoInegi()==null) {
				faltantesDatosLaborales += "IdEmpleoInegi|";
			}else {
				List<FmatFtEmpleoInegi> fmatFtEmpleoInegiList = (List<FmatFtEmpleoInegi>)findByProperties(FmatFtEmpleoInegi.class, "idEmpleoInegi = ? ",laborales.getIdEmpleoInegi());
				if(fmatFtEmpleoInegiList.isEmpty()) {
					faltantesDatosLaborales += "IdEmpleoInegi|";
				}
			}
//			if(laborales.getIdRegimenFiscal()==null) {
//				faltantesDatosLaborales += "IdRegimenFiscal|";
//			}else {
			if(laborales.getIdRegimenFiscal()!=null) {
				List<FmatfTCatRegimenFiscal> fmatfTCatRegimenFiscalList = (List<FmatfTCatRegimenFiscal>)findByProperties(FmatfTCatRegimenFiscal.class, "idRegimenFiscal = ? ",laborales.getIdRegimenFiscal());
				if(fmatfTCatRegimenFiscalList.isEmpty()) {
					faltantesDatosLaborales += "IdRegimenFiscal|";
				}
			}
//			if(laborales.getInicioLaboral()==null) {
//				faltantesDatosLaborales += "InicioLaboral|";
//			}	

			if(laborales.getNombreCalleLaborales()==null) {
				faltantesDatosLaborales += "NombreCalle|";
			}	
			if(laborales.getNumExternoLaborales()==null) {
				faltantesDatosLaborales += "NumExterno|";
			}	
//			if(laborales.getNumInterno()==null) {
//				faltantesDatosLaborales += "getNumInterno|";
//			}	
			if(laborales.getOficinaExt()==null) {
				faltantesDatosLaborales += "OficinaExt|";
			}	
			if(laborales.getOficinaNumero()==null) {
				faltantesDatosLaborales += "OficinaNumero|";
			}	
			if(laborales.getPuesto()==null) {
				faltantesDatosLaborales += "Puesto|";
			}	
	
			
			
			String faltantesDatosEconomicos = "+FALTANTES_ECONOMICOS: ";
//			if(economicos.getBruto()==null) {
//				faltantesDatosEconomicos += "getBruto|";
//			}	

//			if(economicos.getEfirma()==null) {
//				faltantesDatosEconomicos += "getEfirma|";
//			}	
//			if(economicos.getEgresoAlquilerHipoteca()==null) {
//				faltantesDatosEconomicos += "getEgresoAlquilerHipoteca|";
//			}	
			if(economicos.getEgresoMensualFijo()==null) {
				faltantesDatosEconomicos += "EgresoMensualFijo|";
			}	
			if(economicos.getIdOrigenRecursos()==null) {
				faltantesDatosEconomicos += "IdOrigenRecursos|";
			}else {
				List<FmatfTCatOrigenRecursos> fmatfTCatOrigenRecursosList = (List<FmatfTCatOrigenRecursos>)findByProperties(FmatfTCatOrigenRecursos.class, "idOrigenRecursos = ? ",economicos.getIdOrigenRecursos());
				if(fmatfTCatOrigenRecursosList.isEmpty()) {
					faltantesDatosEconomicos += "IdOrigenRecursos|";
				}
			}
//			if(economicos.getNeto()==null && economicos.getVariable()==null && economicos.getOtrosIngresos()==null ) {
//					faltantesDatosEconomicos += "Neto o Variable o OtrosIngresos|";
//			}	
//			if(new Double(0.0).equals(economicos.getNeto()) && new Double(0.0).equals(economicos.getVariable()) && new Double(0.0).equals(economicos.getOtrosIngresos()) ) {
//				faltantesDatosEconomicos += "Neto o Variable o OtrosIngresos|";
//			}
			if(economicos.getVariable()!=null) {
				if(economicos.getVariable() > 0.0) {
					if(economicos.getConceptoVariable()==null) {
						faltantesDatosEconomicos += "ConceptoVariable|";
					}	
					
					if("".equals(economicos.getConceptoVariable().trim().replace("\"", ""))) {
						faltantesDatosEconomicos += "ConceptoVariable|";
					}	
				}
			}	
			if(economicos.getOtrosIngresos()!=null) {
				if(economicos.getOtrosIngresos() > 0.0) {
					if(economicos.getConceptoOtrosIngresos()==null) {
						faltantesDatosEconomicos += "ConceptoOtrosIngresos|";
					}	
					if("".equals(economicos.getConceptoOtrosIngresos().trim().replace("\"", ""))) {
						faltantesDatosEconomicos += "ConceptoOtrosIngresos|";
					}	
				}
			}	
			if(economicos.getVehiculoPropio()==null) {
				faltantesDatosEconomicos += "VehiculoPropio|";
			}	
			if("S".equals(economicos.getVehiculoPropio())) {
				if(economicos.getVehiculoPropioDescripcion()==null) {
					faltantesDatosEconomicos += "VehiculoPropioDescripcion|";
				}
				if("".equals(economicos.getVehiculoPropioDescripcion().trim().replace("\"", ""))) {
					faltantesDatosEconomicos += "VehiculoPropioDescripcion|";
				}	
			}
			if(economicos.getValorPatrimonio()!=null) {
				if(economicos.getValorPatrimonio() > 0.0) {
					if(economicos.getValorPatrimonioDescripcion()==null) {
						faltantesDatosEconomicos += "ValorPatrimonioDescripcion|";
					}
					if("".equals(economicos.getValorPatrimonioDescripcion().trim().replace("\"", ""))) {
						faltantesDatosEconomicos += "ValorPatrimonioDescripcion|";
					}
				}
			}	
			
			if(economicos.getCveTipoCalleFiscales()==null) {
				faltantesDatosEconomicos += "CveTipoCalle|";
			}else {
				List<CatTiposCalle> catSituacionViviendaList = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",economicos.getCveTipoCalleFiscales());
				if(catSituacionViviendaList.isEmpty()) {
					faltantesDatosEconomicos += "CveTipoCalle|";
				}
			}
			if(economicos.getNombreCalleFiscales()==null) {
				faltantesDatosEconomicos += "NombreCalle|";
			}	
			if(economicos.getNumExternoFiscales()==null) {
				faltantesDatosEconomicos += "NumExterno|";
			}	
			if(economicos.getClaveEstadoFiscales()==null) {
				faltantesDatosEconomicos += "ClaveEstado|";
			}	
			Boolean coloniaValidaeconomicos = false;;
			if(economicos.getClaveEstadoFiscales()!=null && economicos.getClaveColoniaFiscales()!=null && 
					(economicos.getClaveCodigoPostalFiscales()!=null && !"".equals(economicos.getClaveCodigoPostalFiscales())
					)&& economicos.getClaveCiudadFiscales() != null) {

				Long conteoValidador = 0L;
				List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						("".equals(economicos.getClaveCodigoPostalFiscales())==true?"0":economicos.getClaveCodigoPostalFiscales()),
						Parser.mkLong(("".equals(economicos.getClaveEstadoFiscales())==true?"0":economicos.getClaveEstadoFiscales())),
						economicos.getClaveColoniaFiscales());
				if(!cpList.isEmpty()) {
					for (Cp element : cpList) {
						List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),economicos.getClaveCiudadFiscales());
						
						if(!catCiudadesList.isEmpty()) {
							conteoValidador++;
							coloniaValidaeconomicos = true;
						}
					}
				}
				if(conteoValidador <= SiafaConstantes.CERO_LONG) {
					economicos.setClaveEstadoFiscales(null);
					economicos.setClaveCodigoPostalFiscales(null);
					economicos.setClaveColoniaFiscales(null);
					economicos.setClaveCiudadFiscales(null);
//					faltantesDatosEconomicos += "No se encontro colonia|";
				}
			}
			
			
			String faltantesDatosPersonalesUno = "+FALTANTES_REF_PER_UNO: ";
			if(personalesUno.getAniosConocerloReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "AniosConocerlo|";
			}	
			if(personalesUno.getCveParentescoReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "CveParentesco|";
			}else {
				List<CatParentescos> catParentescosList = (List<CatParentescos>)findByProperties(CatParentescos.class, "cveParentesco = ? ",personalesUno.getCveParentescoReferenciaUno());
				if(catParentescosList.isEmpty()) {
					faltantesDatosPersonalesUno += "CveParentesco|";
				}
			}
			if(personalesUno.getCveTipoTelefonoReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "CveTipoTelefono|";
			}else {
				List<CatTipoTelefonos> catTipoTelefonosList = (List<CatTipoTelefonos>)findByProperties(CatTipoTelefonos.class, "cveTipoTelefono = ? ",personalesUno.getCveTipoTelefonoReferenciaUno());
				if(catTipoTelefonosList.isEmpty()) {
					faltantesDatosPersonalesUno += "CveTipoTelefono|";
				}
			}	
//			if(personalesUno.getExtension()==null) {
//				faltantesDatosPersonalesUno += "getExtension|";
//			}	
			if(personalesUno.getLadaReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "Lada|";
			}	
//			if(personalesUno.getMaterno()==null) {
//				faltantesDatosPersonalesUno += "getMaterno|";
//			}	
			if(personalesUno.getNombreReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "Nombre|";
			}	
			if(personalesUno.getNumeroReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "Numero|";
			}	
			if(personalesUno.getPaternoReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "Paterno|";
			}	
			
			
			
			String faltantesDatosPersonalesDos = "+FALTANTES_REF_PER_DOS: ";
			if(personalesDos.getAniosConocerloReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "AniosConocerlo|";
			}	
			if(personalesDos.getCveParentescoReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "CveParentesco|";
			}else {
				List<CatParentescos> catParentescosList = (List<CatParentescos>)findByProperties(CatParentescos.class, "cveParentesco = ? ",personalesDos.getCveParentescoReferenciaDos());
				if(catParentescosList.isEmpty()) {
					faltantesDatosPersonalesDos += "CveParentesco|";
				}
			}	
			if(personalesDos.getCveTipoTelefonoReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "CveTipoTelefono|";
			}else {
				List<CatTipoTelefonos> catTipoTelefonosList = (List<CatTipoTelefonos>)findByProperties(CatTipoTelefonos.class, "cveTipoTelefono = ? ",personalesDos.getCveTipoTelefonoReferenciaDos());
				if(catTipoTelefonosList.isEmpty()) {
					faltantesDatosPersonalesDos += "CveTipoTelefono|";
				}
			}			
//			if(personalesDos.getExtension()==null) {
//				faltantesDatosPersonalesDos += "getExtension|";
//			}	
			if(personalesDos.getLadaReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "Lada|";
			}	
//			if(personalesDos.getMaterno()==null) {
//				faltantesDatosPersonalesDos += "getMaterno|";
//			}	
			if(personalesDos.getNombreReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "Nombre|";
			}	
			if(personalesDos.getNumeroReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "Numero|";
			}	
			if(personalesDos.getPaternoReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "Paterno|";
			}
	
			
			
			String faltantesDatosDocumentos = "+FALTANTES_DOCUMENTOS: ";
			if(documentos.getFechaExpiracion()==null) {
				faltantesDatosDocumentos += "FechaExpiracion|";
			}	
			if(documentos.getIdDocumento()==null) {
				faltantesDatosDocumentos += "IdDocumento|";
			}else {
				List<CatDocumentos> catDocumentosList = (List<CatDocumentos>)findByProperties(CatDocumentos.class, "id.idDocumento = ? ",documentos.getIdDocumento());
				if(catDocumentosList.isEmpty()) {
					faltantesDatosDocumentos += "IdDocumento|";
				}
			}	
			if(documentos.getNumeroIdentificacion()==null) {
				faltantesDatosDocumentos += "NumeroIdentificacion|";
			}	
				
			
			String faltantesDatosVehiculo = "+FALTANTES_VEHICULO:";

			if(vehiculo.getNuevoUsado()==null) {
				faltantesDatosVehiculo += "NuevoUsado|";
			}else {
				if(!"S".equals(vehiculo.getNuevoUsado())) {
					if(!"N".equals(vehiculo.getNuevoUsado())) {
						faltantesDatosVehiculo += "NuevoUsado|";
					}
				}
			}
		
			
		////////////AVAL
		String faltantesDatosGeneralesAval = "+FALTANTES_GENERALES_AVAL: ";
		String faltantesDatosLaboralesAval = "+FALTANTES_LABORALES_AVAL: ";
		String faltantesDatosEconomicosAval = "+FALTANTES_ECONOMICOS_AVAL: ";
		String faltantesDatosDocumentosAval = "+FALTANTES_DOCUMENTOS_AVAL: ";
		Boolean coloniaValidaGeneralesAval = false;
		Boolean coloniaValidaLaboralesAval = false;
		Boolean coloniaValidaLaboralesFiscal = false;
			
		if(activarAval) {
							
				if(generalesAval.getCveParentescoAval()==null) {
					faltantesDatosGeneralesAval += "CveParentescoAval|";
				}
			
				if(generalesAval.getAntiguedadAniosAval()==null) {
					faltantesDatosGeneralesAval += " AntiguedadAniosAval|";
				}
				if(generalesAval.getAntiguedadMesesAval()==null) {
					faltantesDatosGeneralesAval += "AntiguedadMesesAval|";
				}	
//				if(generales.getCargo()==null) {
//					faltantesDatosGenerales += "getCargo|";
//				}	
				if(generalesAval.getCelularNumeroAval()==null) {
					faltantesDatosGeneralesAval += "CelularNumeroAval|";
				}	
				if(generalesAval.getClaveCiudadAval()==null) {
					faltantesDatosGeneralesAval += "ClaveCiudadAval|";
				}	
				if(generalesAval.getClaveCodigoPostalAval()==null) {
					faltantesDatosGeneralesAval += "ClaveCodigoPostalAval|";
				}	
				if(generalesAval.getClaveColoniaAval()==null) {
					faltantesDatosGeneralesAval += "ClaveColoniaAval|";
				}	
				if(generalesAval.getClaveEstadoAval()==null) {
					faltantesDatosGeneralesAval += "ClaveEstadoAval|";
				}	
				
				if(generalesAval.getClaveEstadoAval()!=null && generalesAval.getClaveColoniaAval()!=null && 
						generalesAval.getClaveCodigoPostalAval()!=null && generalesAval.getClaveCiudadAval() != null) {

					Long conteoValidadorAval = 0L;
					List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
					if(!cpListAval.isEmpty()) {
						for (Cp element : cpListAval) {
							List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
							
							if(!catCiudadesListAval.isEmpty()) {
								conteoValidadorAval++;
								coloniaValidaGeneralesAval = true;
							}
						}
					}
					if(conteoValidadorAval <= SiafaConstantes.CERO_LONG) {
						faltantesDatosGeneralesAval += "No se encontro coloniaAval|";
					}
				}
				if(generalesAval.getCurpAval()==null) {
					faltantesDatosGeneralesAval += "CurpAval|";
				}	
				if(generalesAval.getCveEdoCivilAval()==null) {
					faltantesDatosGeneralesAval += "CveEdoCivilAvalAval|";
				}else {
					List<CatEstadosCivil> catEstadosCivilListAval = (List<CatEstadosCivil>)findByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ",generalesAval.getCveEdoCivilAval());
					if(catEstadosCivilListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveEdoCivilAval|";
					}
				}	
				if(generalesAval.getCveEstadoAval()==null) {
					faltantesDatosGeneralesAval += "CveEstadoAval|";
				}else {
					List<CatEstados> catEstadosListAval = (List<CatEstados>)findByProperties(CatEstados.class, "cveEstado = ? ",generalesAval.getCveEstadoAval());
					if(catEstadosListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveEstadoAval|";
					}
				}
				if(generalesAval.getCveGradoEstudiosAval()==null) {
					faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
				}else {
					List<CatEstudios> catEstudiosListAval = (List<CatEstudios>)findByProperties(CatEstudios.class, "cveGradoEstudios = ? ",generalesAval.getCveGradoEstudiosAval());
					if(catEstudiosListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
					}
				}
				if(generalesAval.getCveNacionalidadAval()==null) {
					faltantesDatosGeneralesAval += "CveNacionalidadAval|";
				}else {
					List<CatNacionalidades> catNacionalidadesListAval = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",generalesAval.getCveNacionalidadAval());
					if(catNacionalidadesListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveNacionalidadAval|";
					}
				}	
				if(generalesAval.getCveTipoCalleAval()==null) {
					faltantesDatosGeneralesAval += "CveTipoCalleAval|";
				}else {
					List<CatTiposCalle> catSituacionViviendaListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generalesAval.getCveTipoCalleAval());
					if(catSituacionViviendaListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveTipoCalleAval|";
					}
				}
				if(generalesAval.getCveViviendaAval()==null) {
					faltantesDatosGeneralesAval += "CveViviendaAval|";
				}else {
					List<CatSituacionVivienda> catSituacionViviendaListAval = (List<CatSituacionVivienda>)findByProperties(CatSituacionVivienda.class, "cveVivienda = ? ",generalesAval.getCveViviendaAval());
					if(catSituacionViviendaListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveViviendaAval|";
					}
				}	
				if(generalesAval.getDependienteAval()==null) {
					faltantesDatosGeneralesAval += "DependienteAval|";
				}	
				if(generalesAval.getEmailAval()==null) {
					faltantesDatosGeneralesAval += "EmailAval|";
				}	
				if(generalesAval.getFechaNacimientoAval()==null) {
					faltantesDatosGeneralesAval += "FechaNacimientoAval|";
				}	

				if(generalesAval.getIdTiposDomiciliosAval()==null) {
					generalesAval.setIdTiposDomiciliosAval(1L);
				}
				if(generalesAval.getIdTiposDomiciliosAval()==null) {
					faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
				}else {
					List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosListAval = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generalesAval.getIdTiposDomiciliosAval());
					if(fmatfTCatTiposDomiciliosListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
					}
				}
				if(generalesAval.getLadaCelularAval()==null) {
					faltantesDatosGeneralesAval += "LadaCelularAval|";
				}	
//				if(generales.getMaterno()==null) {
//					faltantesDatosGenerales += "getMaterno|";
//				}	
				if(generalesAval.getNombreAval()==null) {
					faltantesDatosGeneralesAval += "NombreAval|";
				}	
				if(generalesAval.getNombreCalleAval()==null) {
					faltantesDatosGeneralesAval += "NombreCalleAval|";
				}	
				if(generalesAval.getNumExternoAval()==null) {
					faltantesDatosGeneralesAval += "NumExternoAval|";
				}	
//				if(generales.getNumInterno()==null) {
//					faltantesDatosGenerales += "getNumInterno|";
//				}	
				if(generalesAval.getOcupadoCargoSiNoAval()==null) {
					faltantesDatosGeneralesAval += "OcupadoCargoSiNoAval|";
				}	
				if(generalesAval.getPaternoAval()==null) {
					faltantesDatosGeneralesAval += "PaternoAval|";
				}	
				if(generalesAval.getRfcAval()==null) {
					faltantesDatosGeneralesAval += "RfcAval|";
				}	
				if(generalesAval.getSexoAval()==null) {
					faltantesDatosGeneralesAval += "SexoAval|";
				}else {
					if(!"M".equals(generalesAval.getSexoAval())) {
						if(!"F".equals(generalesAval.getSexoAval())) {
							faltantesDatosGeneralesAval += "SexoAval|";
						}
					}
				}	
				
				if(laboralesAval.getActividadPrincipalAval()==null) {
					faltantesDatosLaboralesAval += "ActividadPrincipalAval|";
				}	
				if(laboralesAval.getAntiguedadAniosLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "AntiguedadAniosAval|";
				}	
				if(laboralesAval.getAntiguedadMesesLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "AntiguedadMesesAval|";
				}	
				if(laboralesAval.getClaveCiudadLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveCiudadAval|";
				}	
				if(laboralesAval.getClaveCodigoPostalLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveCodigoPostalAval|";
				}	
				if(laboralesAval.getClaveColoniaLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveColoniaAval|";
				}	
				if(laboralesAval.getClaveEstadoLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveEstadoAval|";
				}	
				
				if(laboralesAval.getClaveEstadoLaboralesAval()!=null && laboralesAval.getClaveColoniaLaboralesAval()!=null && 
						laboralesAval.getClaveCodigoPostalLaboralesAval()!=null && laboralesAval.getClaveCiudadLaboralesAval() != null) {

					Long conteoValidadorLaboralesAval = 0L;
					List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
					if(!cpListEmpleoAval.isEmpty()) {
						for (Cp element : cpListEmpleoAval) {
							List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
							
							if(!catCiudadesListAval.isEmpty()) {
								conteoValidadorLaboralesAval++;
								coloniaValidaLaboralesAval = true;
							}
						}
					}
					if(conteoValidadorLaboralesAval <= SiafaConstantes.CERO_LONG) {
						faltantesDatosLaboralesAval += "	";
					}
				}
				if(laboralesAval.getCveActividadAval()==null) {
					faltantesDatosLaboralesAval += "CveActividadAval|";
				}else {
					List<CatActividades> catActividadesListAval = (List<CatActividades>)findByProperties(CatActividades.class, "cveActividad = ? ",laboralesAval.getCveActividadAval());
					if(catActividadesListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveActividadAval|";
					}
				}	
				if(laboralesAval.getCveContratoAval()==null) {
					faltantesDatosLaboralesAval += "CveContratoAval|";
				}else {
					List<CatTiposContrato> catTiposContratoListAval = (List<CatTiposContrato>)findByProperties(CatTiposContrato.class, "cveContrato = ? ",laboralesAval.getCveContratoAval());
					if(catTiposContratoListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveContratoAval|";
					}
				}	
				if(laborales.getCveProfesion()==null) {
					laboralesAval.setCveProfesionAval(315L);
				}
				if(laboralesAval.getCveProfesionAval()==null) {
					faltantesDatosLaboralesAval += "CveProfesionAval|";
				}else {
					List<CatProfesiones> catProfesionesListAval = (List<CatProfesiones>)findByProperties(CatProfesiones.class, "cveProfesion = ? ",laboralesAval.getCveProfesionAval());
					if(catProfesionesListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveProfesionAval|";
					}
				}
				if(laboralesAval.getCveTipoCalleLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "CveTipoCalleAval|";
				}else {
					List<CatTiposCalle> catTiposCalleListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",laboralesAval.getCveTipoCalleLaboralesAval());
					if(catTiposCalleListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveTipoCalleAval|";
					}
				}	
				if(laboralesAval.getEmailAval()==null) {
					faltantesDatosLaboralesAval += "EmailAval|";
				}	
				if(laboralesAval.getEmpresaAval()==null) {
					faltantesDatosLaboralesAval += "EmpresaAval|";
				}	
				if(laboralesAval.getFechaContratoActualAval()==null) {
					faltantesDatosLaboralesAval += "FechaContratoActualAval|";
				}	
				
				if(laboralesAval.getIdActividadEcoCnbvAval()==null) {
					faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
				}else {
					List<FmatfTCatActividadEcoCnbv> fmatfTCatActividadEcoCnbvListAval = (List<FmatfTCatActividadEcoCnbv>)findByProperties(FmatfTCatActividadEcoCnbv.class, "claveActividad = ? ",laboralesAval.getIdActividadEcoCnbvAval().toString());
					if(fmatfTCatActividadEcoCnbvListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
					}else {
						for(FmatfTCatActividadEcoCnbv element:fmatfTCatActividadEcoCnbvListAval) {
							laboralesAval.setIdActividadEcoCnbvAval(element.getIdActividadEcoCnbv());	
						}
					}
				}
				if(laboralesAval.getIdCatSectorEmpresaAval()==null) {
					faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
				}else {
					List<FmatfTCatSectorEmpresa> fmatfTCatSectorEmpresaListAval = (List<FmatfTCatSectorEmpresa>)findByProperties(FmatfTCatSectorEmpresa.class, "idCatSectorEmpresa = ? ",laboralesAval.getIdCatSectorEmpresaAval());
					if(fmatfTCatSectorEmpresaListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
					}
				}	
				if(laboralesAval.getIdClienteEmpleadoAval()==null) {
					faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
				}else {
					List<FmatfTCatClienteEmpleado> fmatfTCatClienteEmpleadoListAval = (List<FmatfTCatClienteEmpleado>)findByProperties(FmatfTCatClienteEmpleado.class, "idClienteEmpleado = ? ",laboralesAval.getIdClienteEmpleadoAval());
					if(fmatfTCatClienteEmpleadoListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
					}
				}	
				if(laboralesAval.getIdEmpleoInegiAval()==null) {
					faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
				}else {
					List<FmatFtEmpleoInegi> fmatFtEmpleoInegiListAval = (List<FmatFtEmpleoInegi>)findByProperties(FmatFtEmpleoInegi.class, "idEmpleoInegi = ? ",laboralesAval.getIdEmpleoInegiAval());
					if(fmatFtEmpleoInegiListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
					}
				}
				if(laboralesAval.getIdRegimenFiscalAval()==null) {
					faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
				}else {
					List<FmatfTCatRegimenFiscal> fmatfTCatRegimenFiscalListAval = (List<FmatfTCatRegimenFiscal>)findByProperties(FmatfTCatRegimenFiscal.class, "idRegimenFiscal = ? ",laboralesAval.getIdRegimenFiscalAval());
					if(fmatfTCatRegimenFiscalListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
					}
				}
//				if(laboralesAval.getInicioLaboralAval()==null) {
//					faltantesDatosLaboralesAval += "InicioLaboralAval|";
//				}	

				if(laboralesAval.getNombreCalleLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "NombreCalleAval|";
				}	
				if(laboralesAval.getNumExternoLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "NumExternoAval|";
				}	
//				if(laborales.getNumInterno()==null) {
//					faltantesDatosLaborales += "getNumInterno|";
//				}	
				if(laboralesAval.getOficinaExtAval()==null) {
					faltantesDatosLaboralesAval += "OficinaExtAval|";
				}	
				if(laboralesAval.getOficinaNumeroAval()==null) {
					faltantesDatosLaboralesAval += "OficinaNumeroAval|";
				}	
				if(laboralesAval.getPuestoAval()==null) {
					faltantesDatosLaboralesAval += "PuestoAval|";
				}	
				
				
//				if(economicos.getBruto()==null) {
//					faltantesDatosEconomicos += "getBruto|";
//				}	

//				if(economicos.getEfirma()==null) {
//					faltantesDatosEconomicos += "getEfirma|";
//				}	
//				if(economicos.getEgresoAlquilerHipoteca()==null) {
//					faltantesDatosEconomicos += "getEgresoAlquilerHipoteca|";
//				}	
				if(economicosAval.getEgresoMensualFijoAval()==null) {
					faltantesDatosEconomicosAval += "EgresoMensualFijoAval|";
				}	
				if(economicosAval.getIdOrigenRecursosAval()==null) {
					faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
				}else {
					List<FmatfTCatOrigenRecursos> fmatfTCatOrigenRecursosListAval = (List<FmatfTCatOrigenRecursos>)findByProperties(FmatfTCatOrigenRecursos.class, "idOrigenRecursos = ? ",economicosAval.getIdOrigenRecursosAval());
					if(fmatfTCatOrigenRecursosListAval.isEmpty()) {
						faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
					}
				}
				if(economicosAval.getNetoAval()==null && economicosAval.getVariableAval()==null && economicosAval.getOtrosIngresosAval()==null ) {
						faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
				}	
				if(new Double(0.0).equals(economicosAval.getNetoAval()) && new Double(0.0).equals(economicosAval.getVariableAval()) && new Double(0.0).equals(economicosAval.getOtrosIngresosAval()) ) {
					faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
				}
				if(economicosAval.getVariableAval()!=null) {
					if(economicosAval.getVariableAval() > 0.0) {
						if(economicosAval.getConceptoVariableAval()==null) {
							faltantesDatosEconomicosAval += "ConceptoVariableAval|";
						}	
						
						if("".equals(economicosAval.getConceptoVariableAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "ConceptoVariableAval|";
						}	
					}
				}	
				if(economicosAval.getOtrosIngresosAval()!=null) {
					if(economicosAval.getOtrosIngresosAval() > 0.0) {
						if(economicosAval.getConceptoOtrosIngresosAval()==null) {
							faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
						}	
						if("".equals(economicosAval.getConceptoOtrosIngresosAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
						}	
					}
				}	
				if(economicosAval.getVehiculoPropioAval()==null) {
					faltantesDatosEconomicosAval += "VehiculoPropioAval|";
				}	
				if("S".equals(economicosAval.getVehiculoPropioAval())) {
					if(economicosAval.getVehiculoPropioDescripcionAval()==null) {
						faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
					}
					if("".equals(economicosAval.getVehiculoPropioDescripcionAval().trim().replace("\"", ""))) {
						faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
					}	
				}
				if(economicosAval.getValorPatrimonioAval()!=null) {
					if(economicosAval.getValorPatrimonioAval() > 0.0) {
						if(economicosAval.getValorPatrimonioDescripcionAval()==null) {
							faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
						}
						if("".equals(economicosAval.getValorPatrimonioDescripcionAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
						}
					}
				}	
				
				
				
				if(documentosAval.getFechaExpiracionAval()==null) {
					faltantesDatosDocumentosAval += "FechaExpiracionAval|";
				}	
				if(documentosAval.getIdDocumentoAval()==null) {
					faltantesDatosDocumentosAval += "IdDocumentoAval|";
				}else {
					List<CatDocumentos> catDocumentosListAval = (List<CatDocumentos>)findByProperties(CatDocumentos.class, "id.idDocumento = ? ",documentosAval.getIdDocumentoAval());
					if(catDocumentosListAval.isEmpty()) {
						faltantesDatosDocumentosAval += "IdDocumentoAval|";
					}
				}	
				if(documentosAval.getNumeroIdentificacionAval()==null) {
					faltantesDatosDocumentosAval += "NumeroIdentificacionAval|";
				}	
			
		}
		
		String faltantesDatosExtranjero = "+FALTANTES_EXTRANJERO: ";

		if(activarExtranjero) {
			
			if(extranjero.getNumIdentFiscal()==null) {
				faltantesDatosExtranjero += "numIdentFiscal|";
			}
			
			if(extranjero.getCveNacionalidadExtranjero()==null) {
				faltantesDatosExtranjero += "cveNacionalidadExtranjero|";
			}else {
				List<CatNacionalidades> cveNacionalidadExtranjeroList = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",extranjero.getCveNacionalidadExtranjero());
				if(cveNacionalidadExtranjeroList.isEmpty()) {
					faltantesDatosExtranjero += "cveNacionalidadExtranjero|";
				}
			}
			
			if(extranjero.getNumPasaporte()==null) {
				faltantesDatosExtranjero += "numPasaporte|";
			}
			
			if(extranjero.getFechaVencimiPasap()==null) {
				faltantesDatosExtranjero += "fechaVencimiPasap|";
			}
			
			if(extranjero.getResidenciaEnPais()==null) {
				faltantesDatosExtranjero += "residenciaEnPais|";
			}
			
			if(extranjero.getIdTipoResidencia()==null) {
				faltantesDatosExtranjero += "idTipoResidencia|";
			}else {
				List<FmatfTTipoResidenciaExtran> idTipoResidenciaList = (List<FmatfTTipoResidenciaExtran>)findByProperties(FmatfTTipoResidenciaExtran.class, "idTipoResidencia = ? ",extranjero.getIdTipoResidencia());
				if(idTipoResidenciaList.isEmpty()) {
					faltantesDatosExtranjero += "idTipoResidencia|";
				}
			}
			
			if(extranjero.getAniosResidenciaExtranjero()==null) {
				faltantesDatosExtranjero += "aniosResidenciaExtranjero|";
			}
			
			if(extranjero.getIdDocumentoMigratorio()==null) {
				faltantesDatosExtranjero += "idDocumentoMigratorio|";
			}else {
				List<FmatfTDocumentoMigratorio> idDocumentoMigratorioList = (List<FmatfTDocumentoMigratorio>)findByProperties(FmatfTDocumentoMigratorio.class, "idDocumentoMigratorio = ? ",extranjero.getIdDocumentoMigratorio());
				if(idDocumentoMigratorioList.isEmpty()) {
					faltantesDatosExtranjero += "idDocumentoMigratorio|";
				}
			}
			
			if(extranjero.getNumeroDocumMigratorio()==null) {
				faltantesDatosExtranjero += "numeroDocumMigratorio|";
			}
			
			if(extranjero.getFechaVencimiFormaMig()==null) {
				faltantesDatosExtranjero += "fechaVencimiFormaMig|";
			}
			
			if(extranjero.getEstadoExtranjero()==null) {
				faltantesDatosExtranjero += "estadoExtranjero|";
			}
			
		}
		
		String faltantesDatosGeneralesLimpio = faltantesDatosGenerales.replace("+FALTANTES_GENERALES:", "");
		String faltantesDatosLaboralesLimpio = faltantesDatosLaborales.replace("+FALTANTES_LABORALES:", "");
		String faltantesDatosEconomicosLimpio = faltantesDatosEconomicos.replace("+FALTANTES_ECONOMICOS:", "");
		String faltantesDatosPersonalesUnoLimpio = faltantesDatosPersonalesUno.replace("+FALTANTES_REF_PER_UNO:", "");
		String faltantesDatosPersonalesDosLimpio = faltantesDatosPersonalesDos.replace("+FALTANTES_REF_PER_DOS:", "");
		String faltantesDatosDocumentosLimpio = faltantesDatosDocumentos.replace("+FALTANTES_DOCUMENTOS:", "");
		String faltantesDatosVehiculoLimpio = faltantesDatosVehiculo.replace("+FALTANTES_VEHICULO:", "");
		String faltantesDatosExtranjeroLimpio = faltantesDatosExtranjero.replace("+FALTANTES_EXTRANJERO:", "");
		String faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAval.replace("+FALTANTES_GENERALES_AVAL:", "");
		String faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAval.replace("+FALTANTES_LABORALES_AVAL:", "");
		String faltantesDatosEconomicosAvalLimpio = faltantesDatosEconomicosAval.replace("+FALTANTES_ECONOMICOS_AVAL:", "");
		String faltantesDatosDocumentosAvalLimpio = faltantesDatosDocumentosAval.replace("+FALTANTES_DOCUMENTOS_AVAL:", "");
		
		
		faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.replace("No se encontro colonia|", "");
		faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.trim();
		faltantesDatosLaboralesLimpio = faltantesDatosLaboralesLimpio.replace("No se encontro colonia|", "");
		faltantesDatosLaboralesLimpio =  faltantesDatosLaboralesLimpio.trim();
		faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.replace("No se encontro coloniaAval|", "");
		faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.trim();
		faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAvalLimpio.replace("No se encontro coloniaAval|", "");
		faltantesDatosLaboralesAvalLimpio =  faltantesDatosLaboralesAvalLimpio.trim();
		
		faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.replace("IdDescripcion no se encuentra en el catalogo de autos de finanmadrid |", "");
		faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.trim();
		
		
		String respuestaArray[] = new String[14];

		if(activarAval == false) {
			
			if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
					!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
					!"".equals(faltantesDatosExtranjeroLimpio.trim()) || !"".equals(faltantesDatosVehiculoLimpio.trim())) {
				respuestaArray[0] = "";
				respuestaArray[1] = faltantesDatosGenerales;
				
				System.out.println(faltantesDatosGenerales);
				
				respuestaArray[2] = faltantesDatosLaborales;
				System.out.println(faltantesDatosLaborales);
				respuestaArray[3] = faltantesDatosEconomicos;
				
				System.out.println(faltantesDatosEconomicos);
				respuestaArray[4] = faltantesDatosPersonalesUno;
				
				System.out.println(faltantesDatosPersonalesUno);
				respuestaArray[5] = faltantesDatosPersonalesDos;
				System.out.println(faltantesDatosPersonalesDos);
				respuestaArray[6] = faltantesDatosDocumentos;
				System.out.println(faltantesDatosDocumentos);
				respuestaArray[7] = faltantesDatosVehiculo;
				System.out.println(faltantesDatosVehiculo);
				respuestaArray[8] = faltantesDatosExtranjero;
				System.out.println(faltantesDatosExtranjero);
				respuestaArray[9] = "";
				System.out.println();
				respuestaArray[10] = "";
				System.out.println();
				respuestaArray[11]= "";
				System.out.println();
				respuestaArray[12]= "";
				System.out.println();
				respuestaArray[13] = "no se guardo la solicitud por falta de datos";
				return respuestaArray;
			}				
			
		}else if(activarAval) {
			
			if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
					!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
					!"".equals(faltantesDatosVehiculoLimpio.trim()) || !"".equals(faltantesDatosExtranjeroLimpio.trim()) ||
					!"".equals(faltantesDatosGeneralesAvalLimpio.trim()) || !"".equals(faltantesDatosLaboralesAvalLimpio.trim()) ||!"".equals(faltantesDatosEconomicosAvalLimpio.trim()) ||	
					!"".equals(faltantesDatosDocumentosAvalLimpio.trim())) {
				respuestaArray[0] = "";
				respuestaArray[1] = faltantesDatosGenerales;
				respuestaArray[2] = faltantesDatosLaborales;
				respuestaArray[3] = faltantesDatosEconomicos;
				respuestaArray[4] = faltantesDatosPersonalesUno;
				respuestaArray[5] = faltantesDatosPersonalesDos;
				respuestaArray[6] = faltantesDatosDocumentos;
				respuestaArray[7] = faltantesDatosVehiculo;
				respuestaArray[8] = faltantesDatosExtranjero;
				respuestaArray[9] = faltantesDatosGeneralesAval;
				respuestaArray[10] = faltantesDatosLaboralesAval;
				respuestaArray[11]= faltantesDatosEconomicosAval;
				respuestaArray[12]= faltantesDatosDocumentosAval;
				respuestaArray[13] = "no se guardo la solicitud por falta de datos";
				return respuestaArray;
			}
			
		}
		
		System.out.println("arranque guardado");
		
		Long idProsOper = getMaxID(ProspectoOperaciones.class, "idProsOper");
		ProspectoOperaciones prospectoOperaciones =  new ProspectoOperaciones();
		prospectoOperaciones.setIdProsOper(idProsOper);
		
		String rfc = generales.getRfc().toUpperCase();
		String rfcAval = "";
		
		if(activarAval) {
			rfcAval = generalesAval.getRfcAval().toUpperCase();	
		}
		
		prospectoOperaciones.setRfc(rfc.trim());
		prospectoOperaciones.setFechaEntrada(new Date());
		prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.APROBADO.getClave()));
		prospectoOperaciones.setDatosPerNiveles(new DatosPerNiveles(generales.getIdDatosPerNivel()));
		prospectoOperaciones.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_SA));
		prospectoOperaciones.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
		prospectoOperaciones.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(1L));
		guardar(prospectoOperaciones);
			System.out.println("Solicitud :"+ prospectoOperaciones.getIdProsOper());
		Long idPersona = getMaxID(Fisicas.class, "idPersona");
		Long idPersonaAval = null;
		
		Fisicas fisicas =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", rfc);
		Fisicas fisicasAval =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", rfcAval);
		
		if(fisicas == null) {
			
			Fisicas fisicasNuevo =  new Fisicas();
			fisicasNuevo.setIdPersona(idPersona);
			
			String paternoMayusculas = "";
			if(generales.getPaterno() != null) {
				paternoMayusculas = generales.getPaterno().toUpperCase();
			}
			String maternoMayusculas = "";
			if(generales.getMaterno() != null) {
				maternoMayusculas = generales.getMaterno().toUpperCase();
			}
			String nombreMayusculas = "";
			if(generales.getNombre() != null) {
				nombreMayusculas = generales.getNombre().toUpperCase();
			}
			
			fisicasNuevo.setPaterno(paternoMayusculas);
			fisicasNuevo.setMaterno(maternoMayusculas);
			fisicasNuevo.setNombre(nombreMayusculas);
			fisicasNuevo.setFechaNacimiento(generales.getFechaNacimiento());
			fisicasNuevo.setRfc(generales.getRfc());
			fisicasNuevo.setActividad(2);
			fisicasNuevo.setCatClavesBanxico(new CatClavesBanxico(0L));
			guardar(fisicasNuevo);
			System.out.println("Fisicas:"+fisicasNuevo.getIdPersona());
			
					if(fisicasAval == null) {
						if(activarAval) {
							Fisicas fisicasNuevoAval =  new Fisicas();
							idPersonaAval = idPersona+SiafaConstantes.UNO_LONG;
							fisicasNuevoAval.setIdPersona(idPersonaAval);
							
							String paternoMayusculasAval = "";
							if(generalesAval.getPaternoAval() != null) {
								paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
							}
							String maternoMayusculasAval = "";
							if(generalesAval.getMaternoAval() != null) {
								maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
							}
							String nombreMayusculasAval = "";
							if(generalesAval.getNombreAval() != null) {
								nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
							}
							
							fisicasNuevoAval.setPaterno(paternoMayusculasAval);
							fisicasNuevoAval.setMaterno(maternoMayusculasAval);
							fisicasNuevoAval.setNombre(nombreMayusculasAval);
							fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
							fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
							fisicasNuevoAval.setActividad(2);
							fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
							guardar(fisicasNuevoAval);
							System.out.println("Fisicas aval:"+ fisicasNuevoAval.getIdPersona());
						}
					}else {
						idPersonaAval = fisicasAval.getIdPersona();
					}
		}else {
			
					idPersonaAval =  idPersona;
					idPersona = fisicas.getIdPersona();
			
					if(fisicasAval == null) {
						if(activarAval) {
							Fisicas fisicasNuevoAval =  new Fisicas();
							fisicasNuevoAval.setIdPersona(idPersonaAval);
							
							String paternoMayusculasAval = "";
							if(generalesAval.getPaternoAval() != null) {
								paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
							}
							String maternoMayusculasAval = "";
							if(generalesAval.getMaternoAval() != null) {
								maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
							}
							String nombreMayusculasAval = "";
							if(generalesAval.getNombreAval() != null) {
								nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
							}
							
							fisicasNuevoAval.setPaterno(paternoMayusculasAval);
							fisicasNuevoAval.setMaterno(maternoMayusculasAval);
							fisicasNuevoAval.setNombre(nombreMayusculasAval);
							fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
							fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
							fisicasNuevoAval.setActividad(2);
							fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
							guardar(fisicasNuevoAval);
							System.out.println("Fisicas aval:"+fisicasNuevoAval.getIdPersona());
						}
					}else {
						idPersonaAval = fisicasAval.getIdPersona();
					}
		}
		
		Long idProsFisico = getMaxID(ProspectosFisicos.class, "idProsFisico");
		ProspectosFisicos prospectosFisicos = new ProspectosFisicos();
		prospectosFisicos.setSexo(generales.getSexo());
		prospectosFisicos.setDependientes(generales.getDependiente());
		String curp = generales.getCurp().toUpperCase();
		prospectosFisicos.setCurp(curp.trim());
		prospectosFisicos.setCatEstudios(new CatEstudios(generales.getCveGradoEstudios()));
		prospectosFisicos.setCorreo(generales.getEmail());
		prospectosFisicos.setCatEstados(new CatEstados(generales.getCveEstado()));
		prospectosFisicos.setCatEstadosCivil(new CatEstadosCivil(generales.getCveEdoCivil()));
		
		CatNacionalidades catNacionalidades = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", generales.getCveNacionalidad());
		
		prospectosFisicos.setCatNacionalidades(new CatNacionalidades(catNacionalidades.getCveNacionalidad()));
		
		prospectosFisicos.setCatSituacionVivienda(new CatSituacionVivienda(generales.getCveVivienda()));
		if(generales.getCargo() != null) {
			prospectosFisicos.setCargoPublico(("null".equals(generales.getCargo())?"":generales.getCargo()));
		}
		prospectosFisicos.setCatProfesiones(new CatProfesiones(laborales.getCveProfesion()));
		prospectosFisicos.setInicioLaboral(laborales.getInicioLaboral());
		prospectosFisicos.setContratoActual(laborales.getFechaContratoActual());
		prospectosFisicos.setNumeroIdentificacion(documentos.getNumeroIdentificacion());
		prospectosFisicos.setFechaIdentificacionExpirada(documentos.getFechaExpiracion());
		guardar(prospectosFisicos);
		System.out.println("prospecto fisico:"+prospectosFisicos.getIdProsFisico());
		/////////////////////////////////////////////
		Long idProsFisicoAval = null;
		if(activarAval) {
			idProsFisicoAval = getMaxID(ProspectosFisicos.class, "idProsFisico");
			ProspectosFisicos prospectosFisicosAval = new ProspectosFisicos();
			prospectosFisicosAval.setSexo(generalesAval.getSexoAval());
			prospectosFisicosAval.setDependientes(generalesAval.getDependienteAval());
			String curpAval = generalesAval.getCurpAval().toUpperCase();
			prospectosFisicosAval.setCurp(curpAval.trim());
			prospectosFisicosAval.setCatEstudios(new CatEstudios(generalesAval.getCveGradoEstudiosAval()));
			prospectosFisicosAval.setCorreo(generalesAval.getEmailAval());
			prospectosFisicosAval.setCatEstados(new CatEstados(generalesAval.getCveEstadoAval()));
			prospectosFisicosAval.setCatEstadosCivil(new CatEstadosCivil(generalesAval.getCveEdoCivilAval()));
			
			CatNacionalidades catNacionalidadesAval = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", generalesAval.getCveNacionalidadAval());

			prospectosFisicosAval.setCatNacionalidades(new CatNacionalidades(catNacionalidadesAval.getCveNacionalidad()));
			prospectosFisicosAval.setCatSituacionVivienda(new CatSituacionVivienda(generalesAval.getCveViviendaAval()));
			if(generalesAval.getCargoAval() != null) {
				prospectosFisicosAval.setCargoPublico(("null".equals(generalesAval.getCargoAval())?"":generalesAval.getCargoAval()));
			}
			prospectosFisicosAval.setCatProfesiones(new CatProfesiones(laboralesAval.getCveProfesionAval()));
			prospectosFisicosAval.setInicioLaboral(laboralesAval.getInicioLaboralAval());
			prospectosFisicosAval.setContratoActual(laboralesAval.getFechaContratoActualAval());
			
			prospectosFisicosAval.setNumeroIdentificacion(documentosAval.getNumeroIdentificacionAval());
			prospectosFisicosAval.setFechaIdentificacionExpirada(documentosAval.getFechaExpiracionAval());
			guardar(prospectosFisicosAval);
			System.out.println("prospecto fisico aval:"+prospectosFisicosAval.getIdProsFisico());
		}
		/////////////////////////////////////////////
		
		Long idDomicilio = 0L;
	
		idDomicilio = getMaxID(Domicilios.class, "idDomicilio");
		Domicilios domicilios = new Domicilios();
		domicilios.setIdDomicilio(idDomicilio);
		domicilios.setCalle(generales.getNombreCalle());
		domicilios.setNumeroExt(generales.getNumExterno());
		domicilios.setNumeroInt(generales.getNumInterno());
		if(generales.getNumInterno() != null) {
			domicilios.setNumeroInt(("null".equals(generales.getNumInterno())?"":generales.getNumInterno()));
		}
		domicilios.setAniosResidencia(generales.getAntiguedadAnios());
		domicilios.setMesesResidencia(generales.getAntiguedadMeses());
		domicilios.setCatTiposCalle(new CatTiposCalle(generales.getCveTipoCalle()));
		
		if(coloniaValidaGenerales) {
			String asenta = "";
			String cp = "";
			Long cveCiudad = 0L;
			Long cveEstado = 0L;
			
			List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
					generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
			if(!cpList.isEmpty()) {
				for (Cp element : cpList) {
					List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
							element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
					
					if(!catCiudadesList.isEmpty()) {
						for (CatCiudades elementDos : catCiudadesList) {
							cveCiudad = elementDos.getCveCiudad();
							asenta = element.getIdCp().toString();
							cp = element.getCp();
							cveEstado = element.getCatEstados().getCveEstado();
							break;
						}
					}
				}
			}
		
			domicilios.setColonia(asenta);
			domicilios.setCp(cp);
			domicilios.setCatCiudades(new CatCiudades(cveCiudad));
			domicilios.setCatEstados(new CatEstados(cveEstado));
		}
		domicilios.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generales.getIdTiposDomicilios()));
		System.out.println("longitud num exterior:-->" + domicilios.getNumeroExt()+"<--"+generales.getLd());
		
		try {
			guardar(domicilios);
		} catch (Exception e) {
			System.out.println("NO PUDO REGISTRAR DOMICILIO GENERAL:");
			System.out.println("cod post."+ domicilios.getCp()+"asenta"+ domicilios.getColonia());
			System.out.println("clave ciudad:"+ domicilios.getCatCiudades().getCveCiudad()+ " estado:" + domicilios.getCatEstados().getCveEstado());
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			System.out.println("Domicilio:"+ domicilios.getIdDomicilio());
		/////////////////////////////////////////////	
		Long idDomicilioAval = null;
		if(activarAval) {
			idDomicilioAval = getMaxID(Domicilios.class, "idDomicilio");
			Domicilios domiciliosAval = new Domicilios();
			domiciliosAval.setIdDomicilio(idDomicilioAval);
			domiciliosAval.setCalle(generalesAval.getNombreCalleAval());
			domiciliosAval.setNumeroExt(generalesAval.getNumExternoAval());
			domiciliosAval.setNumeroInt(generalesAval.getNumInternoAval());
			if(generalesAval.getNumInternoAval() != null) {
				domiciliosAval.setNumeroInt(("null".equals(generalesAval.getNumInternoAval())?"":generalesAval.getNumInternoAval()));
			}
			domiciliosAval.setAniosResidencia(generalesAval.getAntiguedadAniosAval());
			domiciliosAval.setMesesResidencia(generalesAval.getAntiguedadMesesAval());
			domiciliosAval.setCatTiposCalle(new CatTiposCalle(generalesAval.getCveTipoCalleAval()));
			
			if(coloniaValidaGeneralesAval) {
				String asentaAval = "";
				String cpAval = "";
				Long cveCiudadAval = 0L;
				Long cveEstadoAval = 0L;
				
				List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
				if(!cpListAval.isEmpty()) {
					for (Cp element : cpListAval) {
						List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
						
						if(!catCiudadesListAval.isEmpty()) {
							for (CatCiudades elementDos : catCiudadesListAval) {
								cveCiudadAval = elementDos.getCveCiudad();
								asentaAval = element.getIdCp().toString();
								cpAval = element.getCp();
								cveEstadoAval = element.getCatEstados().getCveEstado();
								break;
							}
						}
					}
				}
			
				domiciliosAval.setColonia(asentaAval);
				domiciliosAval.setCp(cpAval);
				domiciliosAval.setCatCiudades(new CatCiudades(cveCiudadAval));
				domiciliosAval.setCatEstados(new CatEstados(cveEstadoAval));
			}
			domiciliosAval.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generalesAval.getIdTiposDomiciliosAval()));
			guardar(domiciliosAval);
			System.out.println("Domicilio aval:"+ domiciliosAval.getIdDomicilio());
		}
		/////////////////////////////////////////////	
			
			
		Long idTelefono = getMaxID(Telefonos.class, "idTelefono");
		Telefonos telefonos = new Telefonos();
		telefonos.setIdTelefono(idTelefono);
		telefonos.setLada(generales.getLadaCelular());
		telefonos.setTelefono(generales.getCelularNumero());
		telefonos.setCatTipoTelefonos(new CatTipoTelefonos(3L));
		guardar(telefonos);
		System.out.println("Telefonos:" + telefonos.getIdTelefono());
		/////////////////////////////////////////////
		Long idTelefonoAval = null;
		if(activarAval) {
			idTelefonoAval = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosAval = new Telefonos();
			telefonosAval.setIdTelefono(idTelefonoAval);
			telefonosAval.setLada(generales.getLadaCelular());
			telefonosAval.setTelefono(generales.getCelularNumero());
			telefonosAval.setCatTipoTelefonos(new CatTipoTelefonos(3L));
			guardar(telefonosAval);
			System.out.println("Telefonos aval:" + telefonosAval.getIdTelefono());
		}
		/////////////////////////////////////////////MARADONA
					
		Long ultimoCveModeloNegativo = 0L;
		List<CatModelos> catModelosList = (List<CatModelos>) findByProperties(CatModelos.class, "id.cveModelo != ? and id.cveModelo = ( select min(cm2.id.cveModelo)  from CatModelos cm2 )", SiafaConstantes.CERO_LONG);
		if(!catModelosList.isEmpty()) {
			for (CatModelos element : catModelosList) {
				ultimoCveModeloNegativo = element.getId().getCveModelo();
				ultimoCveModeloNegativo = ultimoCveModeloNegativo - 1L;
				break;
			}
		}
		
		catModelosList = (List<CatModelos>) findByProperties(CatModelos.class, "descripcion = 'MODELO_LD_PERSONAL_GENERICO' and id.catTiposRamo.cveRamo= ?", 407l);
		
		CatModelos catModelosNuevo = new CatModelos();
		FmatFTCatModeloBroker fmatFTCatModeloBrokerNuevo = new FmatFTCatModeloBroker();
		
		if(catModelosList.isEmpty()) {
			catModelosNuevo.setId(new CatModelosId(ultimoCveModeloNegativo,new CatMarcas(-65L),2025L,new CatTiposRamo(407L) ));
			catModelosNuevo.setDescripcion("MODELO_LD_PERSONAL_GENERICO");	
			guardar(catModelosNuevo);
			System.out.println("modelo nuevo:"+ catModelosNuevo.getId());
		
			
			fmatFTCatModeloBrokerNuevo.setIdDescripcion("999999999999");
			fmatFTCatModeloBrokerNuevo.setIdTipo(1000L);
			fmatFTCatModeloBrokerNuevo.setId(new FmatFTCatModeloBrokerId());
			fmatFTCatModeloBrokerNuevo.getId().setCatModelos(catModelosNuevo);
			fmatFTCatModeloBrokerNuevo.getId().setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
			guardar(fmatFTCatModeloBrokerNuevo);
			System.out.println("modelo broker nuevo:"+ fmatFTCatModeloBrokerNuevo.getId().getFmatfTCatTipoBroker().getIdTipoBroker());
		}else {
			for(CatModelos element: catModelosList) {
				catModelosNuevo.setId(new CatModelosId(element.getId().getCveModelo(),new CatMarcas(element.getId().getCatMarcas().getCveMarca()),element.getId().getAnio(),
						new CatTiposRamo(element.getId().getCatTiposRamo().getCveRamo()))) ;
				catModelosNuevo.setDescripcion(element.getDescripcion());	
			}
			System.out.println("modelo existente:"+ catModelosNuevo.getId());
		}
		
		Long idVehiculo = getMaxID(Vehiculos.class, "idVehiculo");
		Vehiculos vehiculos = new Vehiculos();
		vehiculos.setIdVehiculo(idVehiculo);
		vehiculos.setUsado(vehiculo.getNuevoUsado());
		vehiculos.setFechaFactura((vehiculo.getNuevoUsado()=="S"?new Date():null));
		
		RelUsuarioNivel relUsuarioNivel =(RelUsuarioNivel) findUniqueByProperties(RelUsuarioNivel.class, "idDatosPerNivel = ?", generales.getIdDatosPerNivel());
		vehiculos.setUsuario(relUsuarioNivel.getCatUsuarios().getUsuario());
		vehiculos.setFechaCambio(new Date());
		vehiculos.setCatModelos(catModelosNuevo);
	
		if(new Long(401).equals(catModelosNuevo.getId().getCatTiposRamo().getCveRamo())) {
			vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(1L));
		}else if(new Long(405).equals(catModelosNuevo.getId().getCatTiposRamo().getCveRamo())) {
			vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(12L));
		}else if(new Long(406).equals(catModelosNuevo.getId().getCatTiposRamo().getCveRamo())) {
			vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(14L));
			vehiculos.getCatTipoVehiculo().setCatTiposRamo(new CatTiposRamo(406L));
		}else if(new Long(407).equals(catModelosNuevo.getId().getCatTiposRamo().getCveRamo())) {
			vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(15L));
			vehiculos.getCatTipoVehiculo().setCatTiposRamo(new CatTiposRamo(407L));
		}
		
		
		vehiculos.setCatCiudades(new CatCiudades(9011L));
		vehiculos.setCatEstados(new CatEstados(9L));
		vehiculos.setCveUsoVehiculo(vehiculo.getCveUsoVehiculo());
		vehiculos.setSerie("00000000000000000");
		vehiculos.setNumMotor("00000000000000000");
		vehiculos.getCatModelos().setDescripcion("MODELO_LD_AUTO_FISICA_"+generales.getLd()+"_"+idProsOper);
		guardar(vehiculos);
		
		System.out.println("vehiculo:"+vehiculos.getIdVehiculo());
		
		Long idEmpleo = getMaxID(Empleos.class, "idEmpleo");
		Empleos empleos = new Empleos();
		empleos.setIdEmpleo(idEmpleo);
		empleos.setNombre(laborales.getEmpresa());
		empleos.setEmail(laborales.getEmailLaborales());
		empleos.setPaginaWeb(null);
		empleos.setAniosLaborados(laborales.getAntiguedadAniosLaborales());
		empleos.setPuesto(laborales.getPuesto());
		empleos.setGiro(laborales.getActividadPrincipal());
		empleos.setCatTiposContrato(new CatTiposContrato(laborales.getCveContrato()));
		empleos.setCatActividades(new CatActividades(laborales.getCveActividad()));
		empleos.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(laborales.getIdClienteEmpleado()));
		empleos.setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(laborales.getIdCatSectorEmpresa()));
		empleos.setMesesLaborados(laborales.getAntiguedadMesesLaborales());
		empleos.setNombreJefeInmediato(null);
		empleos.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(laborales.getIdEmpleoInegi()));
		if(laborales.getIdActividadEcoCnbv()!=null) {
			empleos.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(laborales.getIdActividadEcoCnbv()));			
		}
		if(laborales.getIdRegimenFiscal()!=null) {
			empleos.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(laborales.getIdRegimenFiscal()));
			
			if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Arrendamiento).equals(laborales.getIdRegimenFiscal())
					|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(laborales.getIdRegimenFiscal())
					|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Coordinados).equals(laborales.getIdRegimenFiscal())
					|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(laborales.getIdRegimenFiscal())){
				empleos.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));

			}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Demas_ingresos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(laborales.getIdRegimenFiscal()) || 
					new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(laborales.getIdRegimenFiscal()) || 
					new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(laborales.getIdRegimenFiscal())){
				empleos.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));
					}			
		}else {
			System.out.println("No trae regimen fiscal");
		}

		guardar(empleos);
		System.out.println("empleo:"+empleos.getIdEmpleo());
		
		Long idDomicilioEmpleo = 0L;
		
			idDomicilioEmpleo = getMaxID(Domicilios.class, "idDomicilio");
			Domicilios domiciliosEmpleo = new Domicilios();
			domiciliosEmpleo.setIdDomicilio(idDomicilioEmpleo);
			domiciliosEmpleo.setCalle(laborales.getNombreCalleLaborales());
			domiciliosEmpleo.setNumeroExt(laborales.getNumExternoLaborales());
			if(laborales.getNumInternoLaborales() != null) {
				domiciliosEmpleo.setNumeroInt((laborales.getNumInternoLaborales()=="null"?"":laborales.getNumInternoLaborales()));
			}
			domiciliosEmpleo.setAniosResidencia(laborales.getAntiguedadAniosLaborales());
			domiciliosEmpleo.setMesesResidencia(laborales.getAntiguedadMesesLaborales());
			domiciliosEmpleo.setCatTiposCalle(new CatTiposCalle(laborales.getCveTipoCalleLaborales()));
			
			if(coloniaValidaLaborales) {
					String asentaEmpleo = "";
					String cpEmpleo = "";
					Long cveCiudadEmpleo = 0L;
					Long cveEstadoEmpleo = 0L;
					
					List<Cp> cpListEmpleo = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							laborales.getClaveCodigoPostalLaborales(),Parser.mkLong(laborales.getClaveEstadoLaborales()),laborales.getClaveColoniaLaborales());
					if(!cpListEmpleo.isEmpty()) {
						for (Cp element : cpListEmpleo) {
							List<CatCiudades> catCiudadesListEmpleo = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),laborales.getClaveCiudadLaborales());
							
							if(!catCiudadesListEmpleo.isEmpty()) {
								for (CatCiudades elementDos : catCiudadesListEmpleo) {
									cveCiudadEmpleo = elementDos.getCveCiudad();
									asentaEmpleo = element.getIdCp().toString();
									cpEmpleo = element.getCp();
									cveEstadoEmpleo = element.getCatEstados().getCveEstado();
									break;
								}
							}
						}
					}
					domiciliosEmpleo.setColonia(asentaEmpleo);
					domiciliosEmpleo.setCp(cpEmpleo);
					domiciliosEmpleo.setCatCiudades(new CatCiudades(cveCiudadEmpleo));
					domiciliosEmpleo.setCatEstados(new CatEstados(cveEstadoEmpleo));

		}
		
		try { 
			System.out.println("longitud num exterior emp:-->" + domiciliosEmpleo.getNumeroExt()+"<--"+generales.getLd());
			guardar(domiciliosEmpleo);
		} catch (Exception e) {
			System.out.println("NO PUDO REGISTRAR DOMICILIO FISCAL:");
			System.out.println("cod post."+ domiciliosEmpleo.getCp()+"asenta"+ domiciliosEmpleo.getColonia());
			System.out.println("clave ciudad:"+ domiciliosEmpleo.getCatCiudades().getCveCiudad()+ " estado:" + 
			domiciliosEmpleo.getCatEstados().getCveEstado());
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("dom empleo:"+domiciliosEmpleo.getIdDomicilio());

		Long idTelefonoEmpleo = getMaxID(Telefonos.class, "idTelefono");
		Telefonos telefonosEmpleo = new Telefonos();
		telefonosEmpleo.setIdTelefono(idTelefonoEmpleo);
		telefonosEmpleo.setLada(laborales.getLadaOficina());
		telefonosEmpleo.setTelefono(laborales.getOficinaNumero());
		telefonosEmpleo.setExtension(laborales.getOficinaExt());
		telefonosEmpleo.setCatTipoTelefonos(new CatTipoTelefonos(2L));
		guardar(telefonosEmpleo);
		System.out.println("telefono empleo:"+ telefonosEmpleo.getIdTelefono());
		
		
		
		/////////////////////////////////////////////////
		Long idEmpleoAval = null;
		Long idDomicilioEmpleoAval = null;
		Long idTelefonoEmpleoAval = null;
		
		if(activarAval) {
			idEmpleoAval = getMaxID(Empleos.class, "idEmpleo");;
			Empleos empleosAval = new Empleos();
			empleosAval.setIdEmpleo(idEmpleoAval);
			empleosAval.setNombre(laboralesAval.getEmpresaAval());
			empleosAval.setEmail(laboralesAval.getEmailAval());
			empleosAval.setPaginaWeb(null);
			empleosAval.setAniosLaborados(laboralesAval.getAntiguedadAniosLaboralesAval());
			empleosAval.setPuesto(laboralesAval.getPuestoAval());
			empleosAval.setGiro(laboralesAval.getActividadPrincipalAval());
			empleosAval.setCatTiposContrato(new CatTiposContrato(laboralesAval.getCveContratoAval()));
			empleosAval.setCatActividades(new CatActividades(laboralesAval.getCveActividadAval()));
			empleosAval.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(laboralesAval.getIdClienteEmpleadoAval()));
			empleosAval.setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(laboralesAval.getIdCatSectorEmpresaAval()));
			empleosAval.setMesesLaborados(laboralesAval.getAntiguedadMesesLaboralesAval());
			empleosAval.setNombreJefeInmediato(null);
			empleosAval.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(laboralesAval.getIdEmpleoInegiAval()));
			empleosAval.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(laboralesAval.getIdActividadEcoCnbvAval()));
			empleosAval.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(laboralesAval.getIdRegimenFiscalAval()));
			
			if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Arrendamiento).equals(laboralesAval.getIdRegimenFiscalAval())
					|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(laboralesAval.getIdRegimenFiscalAval())
					|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Coordinados).equals(laboralesAval.getIdRegimenFiscalAval())
					|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(laboralesAval.getIdRegimenFiscalAval())){
				empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));

			}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Demas_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(laboralesAval.getIdRegimenFiscalAval()) || 
					new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(laboralesAval.getIdRegimenFiscalAval()) || 
					new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(laboralesAval.getIdRegimenFiscalAval())){
				empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));

			}
			guardar(empleosAval);
			System.out.println("empleo aval:"+empleosAval.getIdEmpleo());
			
			idDomicilioEmpleoAval = getMaxID(Domicilios.class, "idDomicilio");
			Domicilios domiciliosEmpleoAval = new Domicilios();
			domiciliosEmpleoAval.setIdDomicilio(idDomicilioEmpleoAval);
			domiciliosEmpleoAval.setCalle(laboralesAval.getNombreCalleLaboralesAval());
			domiciliosEmpleoAval.setNumeroExt(laboralesAval.getNumExternoLaboralesAval());
			if(laboralesAval.getNumInternoLaboralesAval() != null) {
				domiciliosEmpleoAval.setNumeroInt((laboralesAval.getNumInternoLaboralesAval()=="null"?"":laboralesAval.getNumInternoLaboralesAval()));
			}
			domiciliosEmpleoAval.setAniosResidencia(laboralesAval.getAntiguedadAniosLaboralesAval());
			domiciliosEmpleoAval.setMesesResidencia(laboralesAval.getAntiguedadMesesLaboralesAval());
			domiciliosEmpleoAval.setCatTiposCalle(new CatTiposCalle(laboralesAval.getCveTipoCalleLaboralesAval()));
			
			if(coloniaValidaLaboralesAval) {
					String asentaEmpleoAval = "";
					String cpEmpleoAval = "";
					Long cveCiudadEmpleoAval = 0L;
					Long cveEstadoEmpleoAval = 0L;
					
					List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
					if(!cpListEmpleoAval.isEmpty()) {
						for (Cp element : cpListEmpleoAval) {
							List<CatCiudades> catCiudadesListEmpleoAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
							
							if(!catCiudadesListEmpleoAval.isEmpty()) {
								for (CatCiudades elementDos : catCiudadesListEmpleoAval) {
									cveCiudadEmpleoAval = elementDos.getCveCiudad();
									asentaEmpleoAval = element.getIdCp().toString();
									cpEmpleoAval = element.getCp();
									cveEstadoEmpleoAval = element.getCatEstados().getCveEstado();
									break;
								}
							}
						}
					}
					domiciliosEmpleoAval.setColonia(asentaEmpleoAval);
					domiciliosEmpleoAval.setCp(cpEmpleoAval);
					domiciliosEmpleoAval.setCatCiudades(new CatCiudades(cveCiudadEmpleoAval));
					domiciliosEmpleoAval.setCatEstados(new CatEstados(cveEstadoEmpleoAval));

			}
			guardar(domiciliosEmpleoAval);
			System.out.println("domi emp aval:"+domiciliosEmpleoAval.getIdDomicilio());

			idTelefonoEmpleoAval = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosEmpleoAval = new Telefonos();
			telefonosEmpleoAval.setIdTelefono(idTelefonoEmpleoAval);
			telefonosEmpleoAval.setLada(laboralesAval.getLadaOficinaAval());
			telefonosEmpleoAval.setTelefono(laboralesAval.getOficinaNumeroAval());
			telefonosEmpleoAval.setExtension(laboralesAval.getOficinaExtAval());
			telefonosEmpleoAval.setCatTipoTelefonos(new CatTipoTelefonos(2L));
			guardar(telefonosEmpleoAval);
			System.out.println("telefono emp aval:"+telefonosEmpleoAval.getIdTelefono());
		}
		
		/////////////////////////////////////////////////
		
		
		Long idIef = getMaxID(InfEconomicaFisica.class, "idIef");
		InfEconomicaFisica infEconomicaFisica = new InfEconomicaFisica();
		infEconomicaFisica.setIdIef(idIef);
		//infEconomicaFisica.setDescripcionOrigenRecursos(cpEmpleo);
		//infEconomicaFisica.setDetalleOrigenOtros(cpEmpleo);
		infEconomicaFisica.setEfirma(economicos.getEfirma());
		infEconomicaFisica.setEgresoBienRaiz(economicos.getEgresoAlquilerHipoteca());
		infEconomicaFisica.setEgresoFijo(economicos.getEgresoMensualFijo());
		infEconomicaFisica.setIdOrigenRecursos(economicos.getIdOrigenRecursos());
		infEconomicaFisica.setIngresoBienRaiz(economicos.getVariable());
		infEconomicaFisica.setIngresoBienRaizConcepto(economicos.getConceptoVariable());
		infEconomicaFisica.setIngresoBruto(economicos.getBruto());
		infEconomicaFisica.setIngresoFijo(economicos.getNeto());
		infEconomicaFisica.setIngresoOtroConcepto(economicos.getConceptoOtrosIngresos());
		infEconomicaFisica.setOtroIngreso(economicos.getOtrosIngresos());
		infEconomicaFisica.setPatrimonio(economicos.getValorPatrimonio());
		infEconomicaFisica.setPatrimonioConcepto(economicos.getValorPatrimonioDescripcion());
		infEconomicaFisica.setVehiculoModelo(economicos.getVehiculoPropioDescripcion());
		if(!"N/A".equals(economicos.getVehiculoPropio())) {
			infEconomicaFisica.setVehiculoSn(economicos.getVehiculoPropio());
		}
		guardar(infEconomicaFisica);
		System.out.println("Informacion fisica:"+ infEconomicaFisica.getIdIef());
		
		Long idDomicilioFiscal = 0L;
		
		idDomicilioFiscal = getMaxID(Domicilios.class, "idDomicilio");
		Domicilios domiciliosFiscal = new Domicilios();
		domiciliosFiscal.setIdDomicilio(idDomicilioFiscal);
		domiciliosFiscal.setCalle(economicos.getNombreCalleFiscales());
		domiciliosFiscal.setNumeroExt(economicos.getNumExternoFiscales());
		domiciliosFiscal.setNumeroInt(economicos.getNumInternoFiscales());
		if(economicos.getNumInternoFiscales() != null) {
			domiciliosFiscal.setNumeroInt(("null".equals(economicos.getNumInternoFiscales())?"":economicos.getNumInternoFiscales()));
		}
//		domicilios.setAniosResidencia(economicos.getAntiguedadAnios());
//		domicilios.setMesesResidencia(economicos.getAntiguedadMeses());
		domiciliosFiscal.setCatTiposCalle(new CatTiposCalle(economicos.getCveTipoCalleFiscales()));
		
		if(coloniaValidaeconomicos) {
			String asenta = "";
			String cp = "";
			Long cveCiudad = 0L;
			Long cveEstado = 0L;
			
			List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
					economicos.getClaveCodigoPostalFiscales(),Parser.mkLong(economicos.getClaveEstadoFiscales()),economicos.getClaveColoniaFiscales());
			if(!cpList.isEmpty()) {
				for (Cp element : cpList) {
					List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
							element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
					
					if(!catCiudadesList.isEmpty()) {
						for (CatCiudades elementDos : catCiudadesList) {
							cveCiudad = elementDos.getCveCiudad();
							asenta = element.getIdCp().toString();
							cp = element.getCp();
							cveEstado = element.getCatEstados().getCveEstado();
							break;
						}
					}
				}
			}
		
			domiciliosFiscal.setColonia(asenta);
			domiciliosFiscal.setCp(cp);
			domiciliosFiscal.setCatCiudades(new CatCiudades(cveCiudad));
			domiciliosFiscal.setCatEstados(new CatEstados(cveEstado));
		}
		domiciliosFiscal.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generales.getIdTiposDomicilios()));
		try {
			System.out.println("longitud num exterior fiscal:-->" + domiciliosFiscal.getNumeroExt()+"<--"+generales.getLd());
			
			if(!"".equals(domiciliosFiscal.getCp())&&domiciliosFiscal.getCp()!=null) {
				System.out.println("INTENTA REGISTRAR DOMICILIO FISCAL:");
				System.out.println("cod post."+ domiciliosFiscal.getCp()+"asenta"+ domiciliosFiscal.getColonia());
				System.out.println("clave ciudad:"+ domiciliosFiscal.getCatCiudades().getCveCiudad()+ " estado:" + domiciliosFiscal.getCatEstados().getCveEstado());
				
				guardar(domiciliosFiscal);	
			}
			
		} catch (Exception e) {
			System.out.println("NO PUDO REGISTRAR DOMICILIO FISCAL:");
			System.out.println("cod post."+ domiciliosFiscal.getCp()+"asenta"+ domiciliosFiscal.getColonia());
			System.out.println("clave ciudad:"+ domiciliosFiscal.getCatCiudades().getCveCiudad()+ " estado:" + domiciliosFiscal.getCatEstados().getCveEstado());
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Dom fiscal:"+domiciliosFiscal.getIdDomicilio());
		
		/////////////////////////////////////////////
		Long idIefAval = null;
		if(activarAval) {
			idIefAval = getMaxID(InfEconomicaFisica.class, "idIef");
			InfEconomicaFisica infEconomicaFisicaAval = new InfEconomicaFisica();
			infEconomicaFisicaAval.setIdIef(idIefAval);
			//infEconomicaFisica.setDescripcionOrigenRecursos(cpEmpleo);
			//infEconomicaFisica.setDetalleOrigenOtros(cpEmpleo);
			infEconomicaFisicaAval.setEfirma(economicosAval.getEfirmaAval());
			infEconomicaFisicaAval.setEgresoBienRaiz(economicosAval.getEgresoAlquilerHipotecaAval());
			infEconomicaFisicaAval.setEgresoFijo(economicosAval.getEgresoMensualFijoAval());
			infEconomicaFisicaAval.setIdOrigenRecursos(economicosAval.getIdOrigenRecursosAval());
			infEconomicaFisicaAval.setIngresoBienRaiz(economicosAval.getVariableAval());
			infEconomicaFisicaAval.setIngresoBienRaizConcepto(economicosAval.getConceptoVariableAval());
			infEconomicaFisicaAval.setIngresoBruto(economicosAval.getBrutoAval());
			infEconomicaFisicaAval.setIngresoFijo(economicosAval.getNetoAval());
			infEconomicaFisicaAval.setIngresoOtroConcepto(economicosAval.getConceptoOtrosIngresosAval());
			infEconomicaFisicaAval.setOtroIngreso(economicosAval.getOtrosIngresosAval());
			infEconomicaFisicaAval.setPatrimonio(economicosAval.getValorPatrimonioAval());
			infEconomicaFisicaAval.setPatrimonioConcepto(economicosAval.getValorPatrimonioDescripcionAval());
			infEconomicaFisicaAval.setVehiculoModelo(economicosAval.getVehiculoPropioDescripcionAval());
			infEconomicaFisicaAval.setVehiculoSn(economicosAval.getVehiculoPropioAval());
			guardar(infEconomicaFisicaAval);
			System.out.println("inf econ fis aval:"+infEconomicaFisicaAval.getIdIef());
		}
		/////////////////////////////////////////////
		
		Long idRefPersonalesUno = getMaxID(RefPersonales.class, "idRefPersonales");
		RefPersonales refPersonalesUno = new RefPersonales();
		refPersonalesUno.setIdRefPersonales(idRefPersonalesUno);
		refPersonalesUno.setAniosConocer(personalesUno.getAniosConocerloReferenciaUno());
		refPersonalesUno.setCatParentescos(new CatParentescos(personalesUno.getCveParentescoReferenciaUno()));
		refPersonalesUno.setMaterno(personalesUno.getMaternoReferenciaUno());
		refPersonalesUno.setNombre(personalesUno.getNombreReferenciaUno());
		refPersonalesUno.setPaterno(personalesUno.getPaternoReferenciaUno());
		guardar(refPersonalesUno);
		System.out.println("refer personales:"+refPersonalesUno.getIdRefPersonales());
		
		Long idTelefonoPersonalesUno = getMaxID(Telefonos.class, "idTelefono");
		Telefonos telefonosPersonalesUno = new Telefonos();
		telefonosPersonalesUno.setIdTelefono(idTelefonoPersonalesUno);
		telefonosPersonalesUno.setLada(personalesUno.getLadaReferenciaUno());
		telefonosPersonalesUno.setTelefono(personalesUno.getNumeroReferenciaUno());
		telefonosPersonalesUno.setExtension(personalesUno.getExtensionReferenciaUno());
		telefonosPersonalesUno.setCatTipoTelefonos(new CatTipoTelefonos(personalesUno.getCveTipoTelefonoReferenciaUno()));
		guardar(telefonosPersonalesUno);
		System.out.println("telefonos pers uno:"+telefonosPersonalesUno.getIdTelefono());
		
		Long idRefPersonalesDos = getMaxID(RefPersonales.class, "idRefPersonales");
		RefPersonales refPersonalesDos = new RefPersonales();
		refPersonalesDos.setIdRefPersonales(idRefPersonalesDos);
		refPersonalesDos.setAniosConocer(personalesDos.getAniosConocerloReferenciaDos());
		refPersonalesDos.setCatParentescos(new CatParentescos(personalesDos.getCveParentescoReferenciaDos()));
		refPersonalesDos.setMaterno(personalesDos.getMaternoReferenciaDos());
		refPersonalesDos.setNombre(personalesDos.getNombreReferenciaDos());
		refPersonalesDos.setPaterno(personalesDos.getPaternoReferenciaDos());
		guardar(refPersonalesDos);
		System.out.println("refe pers dos:"+ refPersonalesDos.getIdRefPersonales());
		
		Long idTelefonoPersonalesDos = getMaxID(Telefonos.class, "idTelefono");
		Telefonos telefonosPersonalesDos = new Telefonos();
		telefonosPersonalesDos.setIdTelefono(idTelefonoPersonalesDos);
		telefonosPersonalesDos.setLada(personalesDos.getLadaReferenciaDos());
		telefonosPersonalesDos.setTelefono(personalesDos.getNumeroReferenciaDos());
		telefonosPersonalesDos.setExtension(personalesDos.getExtensionReferenciaDos());
		telefonosPersonalesDos.setCatTipoTelefonos(new CatTipoTelefonos(personalesDos.getCveTipoTelefonoReferenciaDos()));
		guardar(telefonosPersonalesDos);
		System.out.println("tel pers dos:"+telefonosPersonalesDos.getIdTelefono());
		
		Long idRefPersonalesParentesco = null;
		if(activarAval) {
			idRefPersonalesParentesco = getMaxID(RefPersonales.class, "idRefPersonales");
			RefPersonales refPersonalesParentesco = new RefPersonales();
			refPersonalesParentesco.setIdRefPersonales(idRefPersonalesParentesco);
			refPersonalesParentesco.setAniosConocer(null);
			refPersonalesParentesco.setCatParentescos(new CatParentescos(generalesAval.getCveParentescoAval()));
			refPersonalesParentesco.setMaterno(generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
			refPersonalesParentesco.setNombre(generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
			refPersonalesParentesco.setPaterno(generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
			guardar(refPersonalesParentesco);
			System.out.println("ref pers paren:"+refPersonalesParentesco.getIdRefPersonales());
		}
		
		
		
		CatTarifas catTarifas = new CatTarifas();
		catTarifas.setAntiguedad(2099L);
		catTarifas.setCatTipoAutoTarifa(new CatTipoAutoTarifa(1L));
		catTarifas.setCatTipoPersonaTarifa(new CatTipoPersonaTarifa(1L));
		//catTarifas.setCveTarifa(idCondicion);
		catTarifas.setFechaFinVigencia(Parser.mkDate("01/01/2000"));
		catTarifas.setFechaInicioVigencia(Parser.mkDate("01/01/2000"));
		catTarifas.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(1L));
		catTarifas.setFmatfTCatEstatusTarifa(new FmatfTCatEstatusTarifa(1L));
		catTarifas.setFmatFtCatTipoPolizaTarifa(new FmatFtCatTipoPolizaTarifa(1L,"Plan Anual","S","N","N"));
		catTarifas.setNombre("TARIFA_LD_CPERS_"+generales.getLd()+"_"+idProsOper);
		guardar(catTarifas);
		System.out.println("tarifa:"+ (catTarifas.getCveTarifa() ==null? 0l:catTarifas.getCveTarifa()));
		
		CondicionesTarifa condicionesTarifa = new CondicionesTarifa();
		condicionesTarifa.setCatTarifas(catTarifas);
		condicionesTarifa.setCatTasas(new CatTasas(1L));
		condicionesTarifa.setComisionApertura(0.0);
		condicionesTarifa.setComisionPrescriptor(0.0);
		condicionesTarifa.setComisionUDI(0.0);
		condicionesTarifa.setEnganche(0.0);
		//condicionesTarifa.setIdCondicion(idCotizacion);
		condicionesTarifa.setPlazoFinal(12L);
		condicionesTarifa.setPlazoInicial(84L);
		condicionesTarifa.setSobreTasa(0.0);
		condicionesTarifa.setTasaBase(generales.getTarifa());
		guardar(condicionesTarifa);
		System.out.println("condicione tarifa:"+condicionesTarifa.getIdCondicion());
		
		///////COTIZACION
		Long idCotizacion = null;
		idCotizacion = getMaxID(Cotizaciones.class, "idCotizacion");
		Cotizaciones cotizaciones = new Cotizaciones();
		
		cotizaciones.setCat(generales.getCatOrigen());
		//cotizaciones.setCatBancos(null);
		cotizaciones.setCatIva(new CatIva(3L));
		//cotizaciones.setCatTiposContrato(null);
		//cotizaciones.setCatTiposCuenta(null);
		cotizaciones.setCatTiposMoneda(new CatTiposMoneda(1L));
		//cotizaciones.setComisionInteresTotal(null);
		//cotizaciones.setComisionIvaTotal(null);
		
//		Long idCondicion = null;
//		List<CondicionesTarifa> condicionesTarifaList = (List<CondicionesTarifa>)findByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? ",generales.getCveTarifa());
//		if(!condicionesTarifaList.isEmpty()) {
//			for (CondicionesTarifa element : condicionesTarifaList) {
//				idCondicion = element.getIdCondicion();
//			}
//		}
		
		

		
		cotizaciones.setCondicionesTarifa(condicionesTarifa);
		//cotizaciones.setDomiciliado(curp);
		//cotizaciones.setEjecutivoC(curp);
		cotizaciones.setEnganche(0.0);
		cotizaciones.setFechaFin(new Date());
		cotizaciones.setFechaInicio(new Date());
		//cotizaciones.setFechaInicioCarencia(null);
		cotizaciones.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
		cotizaciones.setIdCotizacion(idCotizacion);
		cotizaciones.setMensualidad(generales.getMensualidadOrigen());
		cotizaciones.setNumCuenta("");
		//cotizaciones.setOriginalComisionInteres(null);
		//cotizaciones.setOriginalComisionIva(null);
		cotizaciones.setPlazo(generales.getPlazoNuevo());
		//cotizaciones.setPlazoCarencia(idCotizacion);
		//cotizaciones.setRegionalCi(curp);
		//cotizaciones.setResidenciaMovtosCotizacions(null);
		//cotizaciones.setSucursalCi(curp);
		//cotizaciones.setTipoCotizacion(curp);
		//cotizaciones.setTitularCuenta(curp);
		cotizaciones.setValorVehiculo(generales.getValorVehiculo());
		//cotizaciones.setVariantesConfianzas(null);
		//cotizaciones.setVariantesExtras(null);
		cotizaciones.setVendedor("X");
		guardar(cotizaciones);
		System.out.println("cotizaciones:"+cotizaciones.getIdCotizacion());
		
		ResidenciaMovtosCotizacion residenciaMovtosCotizacion = new ResidenciaMovtosCotizacion();
		residenciaMovtosCotizacion.setMonto(generales.getImporteFinanciarNuevo());
		residenciaMovtosCotizacion.setCatFormaLiquidacion(new CatFormaLiquidacion(1L));
		residenciaMovtosCotizacion.setId(new ResidenciaMovtosCotizacionId(new CatOpcionesAccesorios(1L),new Cotizaciones(idCotizacion)));
		guardar(residenciaMovtosCotizacion);
		System.out.println("res mov cot:"+residenciaMovtosCotizacion.getId().getCotizaciones().getIdCotizacion());
		
		CatProveedores catProveedores =  (CatProveedores) findUniqueByProperties(CatProveedores.class, "idProveedor = ? ", 2796L);
		RelPagoProveedor relPagoProveedor = new RelPagoProveedor();
		relPagoProveedor.setId(new RelPagoProveedorId());
		relPagoProveedor.getId().setCatProveedores(catProveedores);
		relPagoProveedor.getId().setResidenciaMovtosCotizacion(residenciaMovtosCotizacion);
		guardar(relPagoProveedor);
		System.out.println("rel pag prov:"+relPagoProveedor.getId().getCatProveedores().getIdProveedor());
		
		Prospecto prospectoProsFisico = new Prospecto();
		prospectoProsFisico.setId(new ProspectoId());
		prospectoProsFisico.getId().setCatPersonas(new CatPersonas(1L));
		prospectoProsFisico.getId().setCatAccesorios(new CatAccesorios(4L));
		prospectoProsFisico.getId().setIdPersona(idPersona);
		prospectoProsFisico.getId().setIdAccesorio(idProsFisico);
		prospectoProsFisico.getId().setCatRoles(new CatRoles(1L));
		prospectoProsFisico.setStatusActivo("S");
		prospectoProsFisico.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoProsFisico);
		System.out.println("prospecto fisico:"+prospectoProsFisico.getId().getIdPersona());
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoProsFisicoAval = new Prospecto();
			prospectoProsFisicoAval.setId(new ProspectoId());
			prospectoProsFisicoAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoProsFisicoAval.getId().setCatAccesorios(new CatAccesorios(4L));
			prospectoProsFisicoAval.getId().setIdPersona(idPersonaAval);
			prospectoProsFisicoAval.getId().setIdAccesorio(idProsFisicoAval);
			prospectoProsFisicoAval.getId().setCatRoles(new CatRoles(2L));
			prospectoProsFisicoAval.setStatusActivo("S");
			prospectoProsFisicoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoProsFisicoAval);
			System.out.println("prospecto fisico aval:"+prospectoProsFisicoAval.getId().getIdPersona());
		}
		////////////////////////////////
		
		Prospecto prospectoDomicilio = new Prospecto();
		prospectoDomicilio.setId(new ProspectoId());
		prospectoDomicilio.getId().setCatPersonas(new CatPersonas(1L));
		prospectoDomicilio.getId().setCatAccesorios(new CatAccesorios(1L));
		prospectoDomicilio.getId().setIdPersona(idPersona);
		prospectoDomicilio.getId().setIdAccesorio(idDomicilio);
		prospectoDomicilio.getId().setCatRoles(new CatRoles(1L));
		prospectoDomicilio.setStatusActivo("S");
		prospectoDomicilio.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoDomicilio);	
		System.out.println("prospecto dom:"+prospectoDomicilio.getId().getIdPersona());
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoDomicilioAval = new Prospecto();
			prospectoDomicilioAval.setId(new ProspectoId());
			prospectoDomicilioAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoDomicilioAval.getId().setCatAccesorios(new CatAccesorios(1L));
			prospectoDomicilioAval.getId().setIdPersona(idPersonaAval);
			prospectoDomicilioAval.getId().setIdAccesorio(idDomicilioAval);
			prospectoDomicilioAval.getId().setCatRoles(new CatRoles(2L));
			prospectoDomicilioAval.setStatusActivo("S");
			prospectoDomicilioAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDomicilioAval);
			System.out.println("prospecto dom aval:"+prospectoDomicilioAval.getId().getIdPersona());
		}
		////////////////////////////////
		
		Prospecto prospectoTelefono = new Prospecto();
		prospectoTelefono.setId(new ProspectoId());
		prospectoTelefono.getId().setCatPersonas(new CatPersonas(1L));
		prospectoTelefono.getId().setCatAccesorios(new CatAccesorios(2L));
		prospectoTelefono.getId().setIdPersona(idPersona);
		prospectoTelefono.getId().setIdAccesorio(idTelefono);
		prospectoTelefono.getId().setCatRoles(new CatRoles(1L));
		prospectoTelefono.setStatusActivo("S");
		prospectoTelefono.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoTelefono);
		System.out.println("prospecto telefon:"+prospectoTelefono.getId().getIdPersona());
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoTelefonoAval = new Prospecto();
			prospectoTelefonoAval.setId(new ProspectoId());
			prospectoTelefonoAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoTelefonoAval.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoAval.getId().setIdPersona(idPersonaAval);
			prospectoTelefonoAval.getId().setIdAccesorio(idTelefonoAval);
			prospectoTelefonoAval.getId().setCatRoles(new CatRoles(2L));
			prospectoTelefonoAval.setStatusActivo("S");
			prospectoTelefonoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoAval);
			System.out.println("prospecto telefon aval:"+prospectoTelefonoAval.getId().getIdPersona());
		}
		//////////////////////////////// VEHICULO Y COTIZACION
		
		//if(fmatFTCatModeloBroker != null) {
			Prospecto prospectoVehiculo = new Prospecto();
			prospectoVehiculo.setId(new ProspectoId());
			prospectoVehiculo.getId().setCatPersonas(new CatPersonas(1L));
			prospectoVehiculo.getId().setCatAccesorios(new CatAccesorios(14L));
			prospectoVehiculo.getId().setIdPersona(idPersona);
			prospectoVehiculo.getId().setIdAccesorio(idVehiculo);
			prospectoVehiculo.getId().setCatRoles(new CatRoles(1L));
			prospectoVehiculo.setStatusActivo("S");
			prospectoVehiculo.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoVehiculo);
			System.out.println("prospecto vehiculo:"+prospectoVehiculo.getId().getIdPersona());
		//}	
		
		Prospecto prospectoCotizacion = new Prospecto();
		prospectoCotizacion.setId(new ProspectoId());
		prospectoCotizacion.getId().setCatPersonas(new CatPersonas(1L));
		prospectoCotizacion.getId().setCatAccesorios(new CatAccesorios(8L));
		prospectoCotizacion.getId().setIdPersona(idVehiculo);
		prospectoCotizacion.getId().setIdAccesorio(idCotizacion);
		prospectoCotizacion.getId().setCatRoles(new CatRoles(8L));
		prospectoCotizacion.setStatusActivo("S");
		prospectoCotizacion.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoCotizacion);
		System.out.println("prospecto cotiza:"+prospectoCotizacion.getId().getIdPersona());
		
		Prospecto prospectoEmpleos = new Prospecto();
		prospectoEmpleos.setId(new ProspectoId());
		prospectoEmpleos.getId().setCatPersonas(new CatPersonas(1L));
		prospectoEmpleos.getId().setCatAccesorios(new CatAccesorios(3L));
		prospectoEmpleos.getId().setIdPersona(idPersona);
		prospectoEmpleos.getId().setIdAccesorio(idEmpleo);
		prospectoEmpleos.getId().setCatRoles(new CatRoles(1L));
		prospectoEmpleos.setStatusActivo("S");
		prospectoEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoEmpleos);
		System.out.println("prospecto empleo:"+prospectoEmpleos.getId().getIdPersona());
		
		Prospecto prospectoDomicilioEmpleos = new Prospecto();
		prospectoDomicilioEmpleos.setId(new ProspectoId());
		prospectoDomicilioEmpleos.getId().setCatPersonas(new CatPersonas(2L));
		prospectoDomicilioEmpleos.getId().setCatAccesorios(new CatAccesorios(1L));
		prospectoDomicilioEmpleos.getId().setIdPersona(idEmpleo);
		prospectoDomicilioEmpleos.getId().setIdAccesorio(idDomicilioEmpleo);
		prospectoDomicilioEmpleos.getId().setCatRoles(new CatRoles(6L));
		prospectoDomicilioEmpleos.setStatusActivo("S");
		prospectoDomicilioEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoDomicilioEmpleos);				
		System.out.println("prospecto domicilio empleo:"+prospectoDomicilioEmpleos.getId().getIdPersona());
		
		Prospecto prospectoTelefonoEmpleos = new Prospecto();
		prospectoTelefonoEmpleos.setId(new ProspectoId());
		prospectoTelefonoEmpleos.getId().setCatPersonas(new CatPersonas(2L));
		prospectoTelefonoEmpleos.getId().setCatAccesorios(new CatAccesorios(2L));
		prospectoTelefonoEmpleos.getId().setIdPersona(idEmpleo);
		prospectoTelefonoEmpleos.getId().setIdAccesorio(idTelefonoEmpleo);
		prospectoTelefonoEmpleos.getId().setCatRoles(new CatRoles(6L));
		prospectoTelefonoEmpleos.setStatusActivo("S");
		prospectoTelefonoEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoTelefonoEmpleos);
		System.out.println("prospecto telefono empleo:"+prospectoTelefonoEmpleos.getId().getIdPersona());
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoEmpleosAval = new Prospecto();
			prospectoEmpleosAval.setId(new ProspectoId());
			prospectoEmpleosAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(3L));
			prospectoEmpleosAval.getId().setIdPersona(idPersonaAval);
			prospectoEmpleosAval.getId().setIdAccesorio(idEmpleoAval);
			prospectoEmpleosAval.getId().setCatRoles(new CatRoles(2L));
			prospectoEmpleosAval.setStatusActivo("S");
			prospectoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoEmpleosAval);
			System.out.println("prospecto  empleo aval:"+prospectoEmpleosAval.getId().getIdPersona());
			
			Prospecto prospectoDomicilioEmpleosAval = new Prospecto();
			prospectoDomicilioEmpleosAval.setId(new ProspectoId());
			prospectoDomicilioEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
			prospectoDomicilioEmpleosAval.getId().setCatAccesorios(new CatAccesorios(1L));
			prospectoDomicilioEmpleosAval.getId().setIdPersona(idEmpleoAval);
			prospectoDomicilioEmpleosAval.getId().setIdAccesorio(idDomicilioEmpleoAval);
			prospectoDomicilioEmpleosAval.getId().setCatRoles(new CatRoles(6L));
			prospectoDomicilioEmpleosAval.setStatusActivo("S");
			prospectoDomicilioEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDomicilioEmpleosAval);				
			System.out.println("prospecto  dom empleo aval:"+prospectoDomicilioEmpleosAval.getId().getIdPersona());
			
			Prospecto prospectoTelefonoEmpleosAval = new Prospecto();
			prospectoTelefonoEmpleosAval.setId(new ProspectoId());
			prospectoTelefonoEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
			prospectoTelefonoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoEmpleosAval.getId().setIdPersona(idEmpleoAval);
			prospectoTelefonoEmpleosAval.getId().setIdAccesorio(idTelefonoEmpleoAval);
			prospectoTelefonoEmpleosAval.getId().setCatRoles(new CatRoles(6L));
			prospectoTelefonoEmpleosAval.setStatusActivo("S");
			prospectoTelefonoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoEmpleosAval);
			System.out.println("prospecto  tel  empleo aval:"+prospectoTelefonoEmpleosAval.getId().getIdPersona());
		}
		////////////////////////////////
		
		Prospecto prospectoEconomica = new Prospecto();
		prospectoEconomica.setId(new ProspectoId());
		prospectoEconomica.getId().setCatPersonas(new CatPersonas(1L));
		prospectoEconomica.getId().setCatAccesorios(new CatAccesorios(6L));
		prospectoEconomica.getId().setIdPersona(idPersona);
		prospectoEconomica.getId().setIdAccesorio(idIef);
		prospectoEconomica.getId().setCatRoles(new CatRoles(1L));
		prospectoEconomica.setStatusActivo("S");
		prospectoEconomica.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoEconomica);
		System.out.println("prospecto eonomica:"+prospectoEconomica.getId().getIdPersona());
		
		Prospecto prospectoDomicilioFis = new Prospecto();
		prospectoDomicilioFis.setId(new ProspectoId());
		prospectoDomicilioFis.getId().setCatPersonas(new CatPersonas(1L));
		prospectoDomicilioFis.getId().setCatAccesorios(new CatAccesorios(27L));
		prospectoDomicilioFis.getId().setIdPersona(idPersona);
		prospectoDomicilioFis.getId().setIdAccesorio(idDomicilioFiscal);
		prospectoDomicilioFis.getId().setCatRoles(new CatRoles(1L));
		prospectoDomicilioFis.setStatusActivo("S");
		prospectoDomicilioFis.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoDomicilioFis);	
		System.out.println("prospecto domicilio fiscal:"+prospectoDomicilioFis.getId().getIdPersona());
		
		////////////////////////////////
		if(activarAval){
			Prospecto prospectoEconomicaAval = new Prospecto();
			prospectoEconomicaAval.setId(new ProspectoId());
			prospectoEconomicaAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoEconomicaAval.getId().setCatAccesorios(new CatAccesorios(6L));
			prospectoEconomicaAval.getId().setIdPersona(idPersonaAval);
			prospectoEconomicaAval.getId().setIdAccesorio(idIefAval);
			prospectoEconomicaAval.getId().setCatRoles(new CatRoles(2L));
			prospectoEconomicaAval.setStatusActivo("S");
			prospectoEconomicaAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoEconomicaAval);
			System.out.println("prospecto econom aval:"+prospectoEconomicaAval.getId().getIdPersona());
		}
		////////////////////////////////
		
		Prospecto prospectoPersonalesUno = new Prospecto();
		prospectoPersonalesUno.setId(new ProspectoId());
		prospectoPersonalesUno.getId().setCatPersonas(new CatPersonas(1L));
		prospectoPersonalesUno.getId().setCatAccesorios(new CatAccesorios(17L));
		prospectoPersonalesUno.getId().setIdPersona(idPersona);
		prospectoPersonalesUno.getId().setIdAccesorio(idRefPersonalesUno);
		prospectoPersonalesUno.getId().setCatRoles(new CatRoles(1L));
		prospectoPersonalesUno.setStatusActivo("S");
		prospectoPersonalesUno.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoPersonalesUno);
		System.out.println("prospecto persona uno:"+prospectoPersonalesUno.getId().getIdPersona());
		
		Prospecto prospectoTelefonoPersonalesUno = new Prospecto();
		prospectoTelefonoPersonalesUno.setId(new ProspectoId());
		prospectoTelefonoPersonalesUno.getId().setCatPersonas(new CatPersonas(1L));
		prospectoTelefonoPersonalesUno.getId().setCatAccesorios(new CatAccesorios(2L));
		prospectoTelefonoPersonalesUno.getId().setIdPersona(idRefPersonalesUno);
		prospectoTelefonoPersonalesUno.getId().setIdAccesorio(idTelefonoPersonalesUno);
		prospectoTelefonoPersonalesUno.getId().setCatRoles(new CatRoles(9L));
		prospectoTelefonoPersonalesUno.setStatusActivo("S");
		prospectoTelefonoPersonalesUno.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoTelefonoPersonalesUno);
		System.out.println("prospecto telefono uno:"+prospectoTelefonoPersonalesUno.getId().getIdPersona());
		
		Prospecto prospectoPersonalesDos = new Prospecto();
		prospectoPersonalesDos.setId(new ProspectoId());
		prospectoPersonalesDos.getId().setCatPersonas(new CatPersonas(1L));
		prospectoPersonalesDos.getId().setCatAccesorios(new CatAccesorios(17L));
		prospectoPersonalesDos.getId().setIdPersona(idPersona);
		prospectoPersonalesDos.getId().setIdAccesorio(idRefPersonalesDos);
		prospectoPersonalesDos.getId().setCatRoles(new CatRoles(1L));
		prospectoPersonalesDos.setStatusActivo("S");
		prospectoPersonalesDos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoPersonalesDos);
		System.out.println("prospecto persona dos:"+prospectoPersonalesDos.getId().getIdPersona());
		
		Prospecto prospectoTelefonoPersonalesDos = new Prospecto();
		prospectoTelefonoPersonalesDos.setId(new ProspectoId());
		prospectoTelefonoPersonalesDos.getId().setCatPersonas(new CatPersonas(1L));
		prospectoTelefonoPersonalesDos.getId().setCatAccesorios(new CatAccesorios(2L));
		prospectoTelefonoPersonalesDos.getId().setIdPersona(idRefPersonalesDos);
		prospectoTelefonoPersonalesDos.getId().setIdAccesorio(idTelefonoPersonalesDos);
		prospectoTelefonoPersonalesDos.getId().setCatRoles(new CatRoles(9L));
		prospectoTelefonoPersonalesDos.setStatusActivo("S");
		prospectoTelefonoPersonalesDos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoTelefonoPersonalesDos);
		System.out.println("prospecto telefono persona dos:"+prospectoTelefonoPersonalesDos.getId().getIdPersona());
		
		Prospecto prospectoDocumentos = new Prospecto();
		prospectoDocumentos.setId(new ProspectoId());
		prospectoDocumentos.getId().setCatPersonas(new CatPersonas(1L));
		prospectoDocumentos.getId().setCatAccesorios(new CatAccesorios(10L));
		prospectoDocumentos.getId().setIdPersona(idPersona);
		prospectoDocumentos.getId().setIdAccesorio(documentos.getIdDocumento());
		prospectoDocumentos.getId().setCatRoles(new CatRoles(1L));
		prospectoDocumentos.setStatusActivo("S");
		prospectoDocumentos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoDocumentos);
		System.out.println("prospecto documentos:"+prospectoDocumentos.getId().getIdPersona());
		
		if(activarAval){
			Prospecto prospectoDocumentosAval = new Prospecto();
			prospectoDocumentosAval.setId(new ProspectoId());
			prospectoDocumentosAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoDocumentosAval.getId().setCatAccesorios(new CatAccesorios(10L));
			prospectoDocumentosAval.getId().setIdPersona(idPersonaAval);
			prospectoDocumentosAval.getId().setIdAccesorio(documentosAval.getIdDocumentoAval());
			prospectoDocumentosAval.getId().setCatRoles(new CatRoles(2L));
			prospectoDocumentosAval.setStatusActivo("S");
			prospectoDocumentosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDocumentosAval);
			System.out.println("prospecto documentos aval:"+prospectoDocumentosAval.getId().getIdPersona());
		}
		
		if(activarAval) {
			Prospecto prospectoParentesco = new Prospecto();
			prospectoParentesco.setId(new ProspectoId());
			prospectoParentesco.getId().setCatPersonas(new CatPersonas(1L));
			prospectoParentesco.getId().setCatAccesorios(new CatAccesorios(17L));
			prospectoParentesco.getId().setIdPersona(idPersonaAval);
			prospectoParentesco.getId().setIdAccesorio(idRefPersonalesParentesco);
			prospectoParentesco.getId().setCatRoles(new CatRoles(2L));
			prospectoParentesco.setStatusActivo("S");
			prospectoParentesco.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoParentesco);
			System.out.println("prospecto parentesco:"+prospectoParentesco.getId().getIdPersona());
		}
		
		if(activarExtranjero) {
			FmatfTSoliciExtranjero fmatfTSoliciExtranjero = new FmatfTSoliciExtranjero();
			
			fmatfTSoliciExtranjero.setAniosResidencia(extranjero.getAniosResidenciaExtranjero());
			fmatfTSoliciExtranjero.setFechaVencimiFormaMig(extranjero.getFechaVencimiFormaMig());
			fmatfTSoliciExtranjero.setFechaVencimiPasap(extranjero.getFechaVencimiPasap());
			fmatfTSoliciExtranjero.setFmatfTDocumentoMigratorio(new FmatfTDocumentoMigratorio(extranjero.getIdDocumentoMigratorio()));
			fmatfTSoliciExtranjero.setFmatfTTipoResidenciaExtran(new FmatfTTipoResidenciaExtran());
			fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().setIdTipoResidencia(extranjero.getIdTipoResidencia());
			fmatfTSoliciExtranjero.setNumeroDocumMigratorio(extranjero.getNumeroDocumMigratorio());
			fmatfTSoliciExtranjero.setNumIdentFiscal(extranjero.getNumIdentFiscal());
			fmatfTSoliciExtranjero.setNumPasaporte(extranjero.getNumPasaporte());
			fmatfTSoliciExtranjero.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			
			CatNacionalidades catNacionalidadesExtran = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", extranjero.getCveNacionalidadExtranjero());
			
			fmatfTSoliciExtranjero.setPaisQueAsigna(new CatNacionalidades(catNacionalidadesExtran.getCveNacionalidad()));
			fmatfTSoliciExtranjero.setResidenciaEnPais(extranjero.getResidenciaEnPais());	
			fmatfTSoliciExtranjero.setEstadoExtranjero(extranjero.getEstadoExtranjero());
			fmatfTSoliciExtranjero.setFisicas(new Fisicas(idPersona));
			fmatfTSoliciExtranjero.setTipo_pep("TITULAR");
			guardar(fmatfTSoliciExtranjero);
			System.out.println("solicitu extranjero:"+fmatfTSoliciExtranjero.getIdSoliciExtranjero());
		}
		
		FmatFtLdAutoControl fmatFtLdAutoControl = (FmatFtLdAutoControl) findUniqueByProperties(FmatFtLdAutoControl.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		if(fmatFtLdAutoControl != null) {

			fmatFtLdAutoControl.setFecha(new Date());
			fmatFtLdAutoControl.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatFtLdAutoControl.setLdVinculado(generales.getLd());
			
			fmatFtLdAutoControl.setAseguradoraAutoOrigen(generales.getAseguradoraAuto());
			fmatFtLdAutoControl.setAseguradoraVidaOrigen("");
			fmatFtLdAutoControl.setSeguroAutoOrigen(Parser.round2(generales.getSeguroAuto()));
			fmatFtLdAutoControl.setSeguroVidaOrigen(Parser.round2(generales.getSeguroVida()));
			fmatFtLdAutoControl.setPlazoOriginal(generales.getPlazoOriginal());
			fmatFtLdAutoControl.setImporteFinanciarOrigen(Parser.round2(generales.getImporteFinanciarOriginal()));
			
			if(generales.getFechaFirma().contains(":00:00")) {
				fmatFtLdAutoControl.setFechaFirma(Parser.mkDateCompleto(generales.getFechaFirma()));
			}else {
				fmatFtLdAutoControl.setFechaFirma(Parser.mkDate(generales.getFechaFirma()));	
			}
				
//			fmatFtLdAutoControl.setFechaFirma(Parser.mkDate(generales.getFechaFirma()));
			
			fmatFtLdAutoControl.setProducto(new Long(3));
			guardar(fmatFtLdAutoControl);
			System.out.println("solicitu ls autoco:"+fmatFtLdAutoControl.getLdVinculado());
		}else {
			
			FmatFtLdAutoControl fmatFtLdAutoControlNuevo = new FmatFtLdAutoControl();
			fmatFtLdAutoControlNuevo.setFecha(new Date());
			fmatFtLdAutoControlNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatFtLdAutoControlNuevo.setLdVinculado(generales.getLd());
			
			fmatFtLdAutoControlNuevo.setAseguradoraAutoOrigen(generales.getAseguradoraAuto());
			fmatFtLdAutoControlNuevo.setAseguradoraVidaOrigen("");
			fmatFtLdAutoControlNuevo.setSeguroAutoOrigen(Parser.round2(generales.getSeguroAuto()));
			fmatFtLdAutoControlNuevo.setSeguroVidaOrigen(Parser.round2(generales.getSeguroVida()));
			fmatFtLdAutoControlNuevo.setPlazoOriginal(generales.getPlazoOriginal());
			fmatFtLdAutoControlNuevo.setImporteFinanciarOrigen(Parser.round2(generales.getImporteFinanciarOriginal()));
			fmatFtLdAutoControlNuevo.setFechaFirma(Parser.mkDate(generales.getFechaFirma()));
			fmatFtLdAutoControlNuevo.setProducto(new Long(3));
			guardar(fmatFtLdAutoControlNuevo);
			System.out.println("solicitu ls autoco:"+fmatFtLdAutoControlNuevo.getLdVinculado());
		}		
		System.out.println("LD: "+generales.getLd());
		
		respuestaArray[0] = idProsOper.toString();
		respuestaArray[1] = faltantesDatosGenerales;
		respuestaArray[2] = faltantesDatosLaborales;
		respuestaArray[3] = faltantesDatosEconomicos;
		respuestaArray[4] = faltantesDatosPersonalesUno;
		respuestaArray[5] = faltantesDatosPersonalesDos;
		respuestaArray[6] = faltantesDatosDocumentos;
		respuestaArray[7] = faltantesDatosVehiculo;
		respuestaArray[8] = faltantesDatosExtranjero;
		respuestaArray[9] = faltantesDatosGeneralesAval;
		respuestaArray[10] = faltantesDatosLaboralesAval;
		respuestaArray[11]= faltantesDatosEconomicosAval;
		respuestaArray[12]= faltantesDatosDocumentosAval;
		respuestaArray[13] = "se guardo la solictud "+idProsOper;
		
		return respuestaArray;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al guardarSolicitudLdAutoFisicas");
		}
}
	
	public String[] guardarSolicitudLdAutoFisicas(final DatosGeneralesPanelBean generales, final DatosLaboralesPanelBean laborales
			, final DatosEconomicosPanelBean economicos, final DatosRefPersonalesUnoPanelBean personalesUno
			, final DatosRefPersonalesDosPanelBean personalesDos
			, final DatosDocumentosPanelBean documentos, final DatosVehiculoPanelBean vehiculo, final DatosExtranjeroPanelBean extranjero
			, final DatosGeneralesAvalPanelBean generalesAval, final DatosLaboralesAvalPanelBean laboralesAval
			, final DatosEconomicosAvalPanelBean economicosAval, final DatosDocumentosAvalPanelBean documentosAval
			, final Boolean activarAval, final Boolean activarExtranjero) 
					throws FinanMadridException {
		log.debug("Cargando guardarSolicitudLdAutoFisicas...");
		try {
		
			String faltantesDatosGenerales = "+FALTANTES_GENERALES: ";
			if(generales.getAntiguedadAnios()==null) {
				faltantesDatosGenerales += " AntiguedadAnios|";
			}
			if(generales.getAntiguedadMeses()==null) {
				faltantesDatosGenerales += "AntiguedadMeses|";
			}	
//			if(generales.getCargo()==null) {
//				faltantesDatosGenerales += "getCargo|";
//			}	
			if(generales.getCelularNumero()==null) {
				faltantesDatosGenerales += "CelularNumero|";
			}	
			if(generales.getClaveCiudad()==null) {
				faltantesDatosGenerales += "ClaveCiudad|";
			}	
			if(generales.getClaveCodigoPostal()==null) {
				faltantesDatosGenerales += "ClaveCodigoPostal|";
			}	
			if(generales.getClaveColonia()==null) {
				faltantesDatosGenerales += "ClaveColonia|";
			}	
			if(generales.getClaveEstado()==null) {
				faltantesDatosGenerales += "ClaveEstado|";
			}	
			Boolean coloniaValidaGenerales = false;
			if(generales.getClaveEstado()!=null && generales.getClaveColonia()!=null && 
					generales.getClaveCodigoPostal()!=null && generales.getClaveCiudad() != null) {

				Long conteoValidador = 0L;
				List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
				if(!cpList.isEmpty()) {
					for (Cp element : cpList) {
						List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
						
						if(!catCiudadesList.isEmpty()) {
							conteoValidador++;
							coloniaValidaGenerales = true;
						}
					}
				}
				if(conteoValidador <= SiafaConstantes.CERO_LONG) {
					faltantesDatosGenerales += "No se encontro colonia|";
				}
			}
			if(generales.getCurp()==null) {
				faltantesDatosGenerales += "Curp|";
			}	
			if(generales.getCveEdoCivil()==null) {
				faltantesDatosGenerales += "CveEdoCivil|";
			}else {
				List<CatEstadosCivil> catEstadosCivilList = (List<CatEstadosCivil>)findByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ",generales.getCveEdoCivil());
				if(catEstadosCivilList.isEmpty()) {
					faltantesDatosGenerales += "CveEdoCivil|";
				}
			}	
			if(generales.getCveEstado()==null) {
				faltantesDatosGenerales += "CveEstado|";
			}else {
				List<CatEstados> catEstadosList = (List<CatEstados>)findByProperties(CatEstados.class, "cveEstado = ? ",generales.getCveEstado());
				if(catEstadosList.isEmpty()) {
					faltantesDatosGenerales += "CveEstado|";
				}
			}
			if(generales.getCveGradoEstudios()==null) {
				faltantesDatosGenerales += "CveGradoEstudios|";
			}else {
				List<CatEstudios> catEstudiosList = (List<CatEstudios>)findByProperties(CatEstudios.class, "cveGradoEstudios = ? ",generales.getCveGradoEstudios());
				if(catEstudiosList.isEmpty()) {
					faltantesDatosGenerales += "CveGradoEstudios|";
				}
			}
			if(generales.getCveNacionalidad()==null) {
				faltantesDatosGenerales += "CveNacionalidad|";
			}else {
				List<CatNacionalidades> catNacionalidadesList = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",generales.getCveNacionalidad());
				if(catNacionalidadesList.isEmpty()) {
					faltantesDatosGenerales += "CveNacionalidad|";
				}
			}	
			if(generales.getCveTipoCalle()==null) {
				faltantesDatosGenerales += "CveTipoCalle|";
			}else {
				List<CatTiposCalle> catSituacionViviendaList = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generales.getCveTipoCalle());
				if(catSituacionViviendaList.isEmpty()) {
					faltantesDatosGenerales += "CveTipoCalle|";
				}
			}
			if(generales.getCveVivienda()==null) {
				faltantesDatosGenerales += "CveVivienda|";
			}else {
				List<CatSituacionVivienda> catSituacionViviendaList = (List<CatSituacionVivienda>)findByProperties(CatSituacionVivienda.class, "cveVivienda = ? ",generales.getCveVivienda());
				if(catSituacionViviendaList.isEmpty()) {
					faltantesDatosGenerales += "CveVivienda|";
				}
			}	
			if(generales.getDependiente()==null) {
				faltantesDatosGenerales += "Dependiente|";
			}	
			if(generales.getEmail()==null) {
				faltantesDatosGenerales += "Email|";
			}	
			if(generales.getFechaNacimiento()==null) {
				faltantesDatosGenerales += "FechaNacimiento|";
			}	
			if(generales.getIdDatosPerNivel()==null) {
				faltantesDatosGenerales += "IdDatosPerNivel|";
			}else {
				List<DatosPerNiveles> datosPerNivelesList = (List<DatosPerNiveles>)findByProperties(DatosPerNiveles.class, "idDatosPerNivel = ? ",generales.getIdDatosPerNivel());
				if(datosPerNivelesList.isEmpty()) {
					faltantesDatosGenerales += "IdDatosPerNivel|";
				}
			}
			if(generales.getIdTiposDomicilios()==null) {
				faltantesDatosGenerales += "IdTiposDomicilios|";
			}else {
				List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
				if(fmatfTCatTiposDomiciliosList.isEmpty()) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}
			}
//			if(generales.getLadaCelular()==null) {
//				faltantesDatosGenerales += "LadaCelular|";
//			}	
//			if(generales.getMaterno()==null) {
//				faltantesDatosGenerales += "getMaterno|";
//			}	
			if(generales.getNombre()==null) {
				faltantesDatosGenerales += "Nombre|";
			}	
			if(generales.getNombreCalle()==null) {
				faltantesDatosGenerales += "NombreCalle|";
			}	
			if(generales.getNumExterno()==null) {
				faltantesDatosGenerales += "NumExterno|";
			}	
//			if(generales.getNumInterno()==null) {
//				faltantesDatosGenerales += "getNumInterno|";
//			}	
			if(generales.getOcupadoCargoSiNo()==null) {
				faltantesDatosGenerales += "OcupadoCargoSiNo|";
			}	
			if(generales.getPaterno()==null) {
				faltantesDatosGenerales += "Paterno|";
			}	
			if(generales.getRfc()==null) {
				faltantesDatosGenerales += "Rfc|";
			}	
			if(generales.getSexo()==null) {
				faltantesDatosGenerales += "Sexo|";
			}else {
				if(!"M".equals(generales.getSexo())) {
					if(!"F".equals(generales.getSexo())) {
						faltantesDatosGenerales += "Sexo|";
					}
				}
			}	
			
			if(generales.getIdTiposDomicilios()==null) {
				faltantesDatosGenerales += "IdTiposDomicilios|";
			}else {
				List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
				if(fmatfTCatTiposDomiciliosList.isEmpty()) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}
			}
			
			
//			if(generales.getCveTarifa()==null) {
//				faltantesDatosGenerales += "CveTarifa|";
//			}else {
//				List<CatTarifas> catTarifasList = (List<CatTarifas>)findByProperties(CatTarifas.class, "cveTarifa = ? ",generales.getCveTarifa());
//				if(catTarifasList.isEmpty()) {
//					faltantesDatosGenerales += "cveTarifa|";
//				}
//			}	
			
			
			if(generales.getPlazoNuevo()==null) {
				faltantesDatosGenerales += "PlazoNuevo|";
			}	
			
			if(generales.getPlazoOriginal()==null) {
				faltantesDatosGenerales += "PlazoOriginal|";
			}
			
			if(generales.getSeguroAuto()==null) {
				faltantesDatosGenerales += "SeguroAuto|";
			}	
			
			if(generales.getSeguroVida()==null) {
				faltantesDatosGenerales += "SeguroVida|";
			}	
			
			if(generales.getAseguradoraAuto()==null) {
				faltantesDatosGenerales += "AseguradoraAuto|";
			}	
			
			if(generales.getLd()==null) {
				faltantesDatosGenerales += "LdAuto|";
			}	
			
			if(generales.getCatOrigen()==null) {
				faltantesDatosGenerales += "CatOrigen|";
			}
			
			if(generales.getMensualidadOrigen()==null) {
				faltantesDatosGenerales += "MensualidadOrigen|";
			}
			
			if(generales.getValorVehiculo()==null) {
				faltantesDatosGenerales += "ValorVehiculo|";
			}
			if(generales.getImporteFinanciarNuevo()==null) {
				faltantesDatosGenerales += "ImporteFinanciarNuevo|";
			}
			
			String faltantesDatosLaborales = "+FALTANTES_LABORALES: ";
			if(laborales.getActividadPrincipal()==null) {
				faltantesDatosLaborales += "ActividadPrincipal|";
			}	
			if(laborales.getAntiguedadAniosLaborales()==null) {
				faltantesDatosLaborales += "AntiguedadAnios|";
			}	
			if(laborales.getAntiguedadMesesLaborales()==null) {
				faltantesDatosLaborales += "AntiguedadMeses|";
			}	
			if(laborales.getClaveCiudadLaborales()==null) {
				faltantesDatosLaborales += "ClaveCiudad|";
			}	
			if(laborales.getClaveCodigoPostalLaborales()==null) {
				faltantesDatosLaborales += "ClaveCodigoPostal|";
			}	
			if(laborales.getClaveColoniaLaborales()==null) {
				faltantesDatosLaborales += "ClaveColonia|";
			}	
			if(laborales.getClaveEstadoLaborales()==null) {
				faltantesDatosLaborales += "ClaveEstado|";
			}	
			Boolean coloniaValidaLaborales = false;
			if(laborales.getClaveEstadoLaborales()!=null && laborales.getClaveColoniaLaborales()!=null && 
					laborales.getClaveCodigoPostalLaborales()!=null && laborales.getClaveCiudadLaborales() != null) {

				Long conteoValidadorLaborales = 0L;
				List<Cp> cpListEmpleo = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						laborales.getClaveCodigoPostalLaborales(),Parser.mkLong(laborales.getClaveEstadoLaborales()),laborales.getClaveColoniaLaborales());
				if(!cpListEmpleo.isEmpty()) {
					for (Cp element : cpListEmpleo) {
						List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),laborales.getClaveCiudadLaborales());
						
						if(!catCiudadesList.isEmpty()) {
							conteoValidadorLaborales++;
							coloniaValidaLaborales = true;
						}
					}
				}
				if(conteoValidadorLaborales <= SiafaConstantes.CERO_LONG) {
					faltantesDatosLaborales += "No se encontro colonia|";
				}
			}
			if(laborales.getCveActividad()==null) {
				faltantesDatosLaborales += "CveActividad|";
			}else {
				List<CatActividades> catActividadesList = (List<CatActividades>)findByProperties(CatActividades.class, "cveActividad = ? ",laborales.getCveActividad());
				if(catActividadesList.isEmpty()) {
					faltantesDatosLaborales += "CveActividad|";
				}
			}	
			if(laborales.getCveContrato()==null) {
				faltantesDatosLaborales += "CveContrato|";
			}else {
				List<CatTiposContrato> catTiposContratoList = (List<CatTiposContrato>)findByProperties(CatTiposContrato.class, "cveContrato = ? ",laborales.getCveContrato());
				if(catTiposContratoList.isEmpty()) {
					faltantesDatosLaborales += "CveContrato|";
				}
			}	
			if(laborales.getCveProfesion()==null) {
				faltantesDatosLaborales += "CveProfesion|";
			}else {
				List<CatProfesiones> catProfesionesList = (List<CatProfesiones>)findByProperties(CatProfesiones.class, "cveProfesion = ? ",laborales.getCveProfesion());
				if(catProfesionesList.isEmpty()) {
					faltantesDatosLaborales += "CveProfesion|";
				}
			}
			if(laborales.getCveTipoCalleLaborales()==null) {
				faltantesDatosLaborales += "CveTipoCalle|";
			}else {
				List<CatTiposCalle> catTiposCalleList = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",laborales.getCveTipoCalleLaborales());
				if(catTiposCalleList.isEmpty()) {
					faltantesDatosLaborales += "CveTipoCalle|";
				}
			}	
			if(laborales.getEmailLaborales()==null) {
				faltantesDatosLaborales += "EmailLaborales|";
			}	
			if(laborales.getEmpresa()==null) {
				faltantesDatosLaborales += "Empresa|";
			}	
			if(laborales.getFechaContratoActual()==null) {
				faltantesDatosLaborales += "FechaContratoActual|";
			}	
			
			if(laborales.getIdActividadEcoCnbv()==null) {
				faltantesDatosLaborales += "IdActividadEcoCnbv|";
			}else {
				List<FmatfTCatActividadEcoCnbv> fmatfTCatActividadEcoCnbvList = (List<FmatfTCatActividadEcoCnbv>)findByProperties(FmatfTCatActividadEcoCnbv.class, "idActividadEcoCnbv = ? ",laborales.getIdActividadEcoCnbv());
				if(fmatfTCatActividadEcoCnbvList.isEmpty()) {
					faltantesDatosLaborales += "IdActividadEcoCnbv|";
				}
			}
			if(laborales.getIdCatSectorEmpresa()==null) {
				faltantesDatosLaborales += "IdCatSectorEmpresa|";
			}else {
				List<FmatfTCatSectorEmpresa> fmatfTCatSectorEmpresaList = (List<FmatfTCatSectorEmpresa>)findByProperties(FmatfTCatSectorEmpresa.class, "idCatSectorEmpresa = ? ",laborales.getIdCatSectorEmpresa());
				if(fmatfTCatSectorEmpresaList.isEmpty()) {
					faltantesDatosLaborales += "IdCatSectorEmpresa|";
				}
			}	
			if(laborales.getIdClienteEmpleado()==null) {
				faltantesDatosLaborales += "IdClienteEmpleado|";
			}else {
				List<FmatfTCatClienteEmpleado> fmatfTCatClienteEmpleadoList = (List<FmatfTCatClienteEmpleado>)findByProperties(FmatfTCatClienteEmpleado.class, "idClienteEmpleado = ? ",laborales.getIdClienteEmpleado());
				if(fmatfTCatClienteEmpleadoList.isEmpty()) {
					faltantesDatosLaborales += "IdClienteEmpleado|";
				}
			}	
			if(laborales.getIdEmpleoInegi()==null) {
				faltantesDatosLaborales += "IdEmpleoInegi|";
			}else {
				List<FmatFtEmpleoInegi> fmatFtEmpleoInegiList = (List<FmatFtEmpleoInegi>)findByProperties(FmatFtEmpleoInegi.class, "idEmpleoInegi = ? ",laborales.getIdEmpleoInegi());
				if(fmatFtEmpleoInegiList.isEmpty()) {
					faltantesDatosLaborales += "IdEmpleoInegi|";
				}
			}
			if(laborales.getIdRegimenFiscal()==null) {
				faltantesDatosLaborales += "IdRegimenFiscal|";
			}else {
				List<FmatfTCatRegimenFiscal> fmatfTCatRegimenFiscalList = (List<FmatfTCatRegimenFiscal>)findByProperties(FmatfTCatRegimenFiscal.class, "idRegimenFiscal = ? ",laborales.getIdRegimenFiscal());
				if(fmatfTCatRegimenFiscalList.isEmpty()) {
					faltantesDatosLaborales += "IdRegimenFiscal|";
				}
			}
			if(laborales.getInicioLaboral()==null) {
				faltantesDatosLaborales += "InicioLaboral|";
			}	

			if(laborales.getNombreCalleLaborales()==null) {
				faltantesDatosLaborales += "NombreCalle|";
			}	
			if(laborales.getNumExternoLaborales()==null) {
				faltantesDatosLaborales += "NumExterno|";
			}	
//			if(laborales.getNumInterno()==null) {
//				faltantesDatosLaborales += "getNumInterno|";
//			}	
			if(laborales.getOficinaExt()==null) {
				faltantesDatosLaborales += "OficinaExt|";
			}	
			if(laborales.getOficinaNumero()==null) {
				faltantesDatosLaborales += "OficinaNumero|";
			}	
			if(laborales.getPuesto()==null) {
				faltantesDatosLaborales += "Puesto|";
			}	
	
			
			
			String faltantesDatosEconomicos = "+FALTANTES_ECONOMICOS: ";
//			if(economicos.getBruto()==null) {
//				faltantesDatosEconomicos += "getBruto|";
//			}	

//			if(economicos.getEfirma()==null) {
//				faltantesDatosEconomicos += "getEfirma|";
//			}	
//			if(economicos.getEgresoAlquilerHipoteca()==null) {
//				faltantesDatosEconomicos += "getEgresoAlquilerHipoteca|";
//			}	
			if(economicos.getEgresoMensualFijo()==null) {
				faltantesDatosEconomicos += "EgresoMensualFijo|";
			}	
			if(economicos.getIdOrigenRecursos()==null) {
				faltantesDatosEconomicos += "IdOrigenRecursos|";
			}else {
				List<FmatfTCatOrigenRecursos> fmatfTCatOrigenRecursosList = (List<FmatfTCatOrigenRecursos>)findByProperties(FmatfTCatOrigenRecursos.class, "idOrigenRecursos = ? ",economicos.getIdOrigenRecursos());
				if(fmatfTCatOrigenRecursosList.isEmpty()) {
					faltantesDatosEconomicos += "IdOrigenRecursos|";
				}
			}
//			if(economicos.getNeto()==null && economicos.getVariable()==null && economicos.getOtrosIngresos()==null ) {
//					faltantesDatosEconomicos += "Neto o Variable o OtrosIngresos|";
//			}	
//			if(new Double(0.0).equals(economicos.getNeto()) && new Double(0.0).equals(economicos.getVariable()) && new Double(0.0).equals(economicos.getOtrosIngresos()) ) {
//				faltantesDatosEconomicos += "Neto o Variable o OtrosIngresos|";
//			}
			if(economicos.getVariable()!=null) {
				if(economicos.getVariable() > 0.0) {
					if(economicos.getConceptoVariable()==null) {
						faltantesDatosEconomicos += "ConceptoVariable|";
					}	
					
					if("".equals(economicos.getConceptoVariable().trim().replace("\"", ""))) {
						faltantesDatosEconomicos += "ConceptoVariable|";
					}	
				}
			}	
			if(economicos.getOtrosIngresos()!=null) {
				if(economicos.getOtrosIngresos() > 0.0) {
					if(economicos.getConceptoOtrosIngresos()==null) {
						faltantesDatosEconomicos += "ConceptoOtrosIngresos|";
					}	
					if("".equals(economicos.getConceptoOtrosIngresos().trim().replace("\"", ""))) {
						faltantesDatosEconomicos += "ConceptoOtrosIngresos|";
					}	
				}
			}	
			if(economicos.getVehiculoPropio()==null) {
				faltantesDatosEconomicos += "VehiculoPropio|";
			}	
			if("S".equals(economicos.getVehiculoPropio())) {
				if(economicos.getVehiculoPropioDescripcion()==null) {
					faltantesDatosEconomicos += "VehiculoPropioDescripcion|";
				}
				if("".equals(economicos.getVehiculoPropioDescripcion().trim().replace("\"", ""))) {
					faltantesDatosEconomicos += "VehiculoPropioDescripcion|";
				}	
			}
			if(economicos.getValorPatrimonio()!=null) {
				if(economicos.getValorPatrimonio() > 0.0) {
					if(economicos.getValorPatrimonioDescripcion()==null) {
						faltantesDatosEconomicos += "ValorPatrimonioDescripcion|";
					}
					if("".equals(economicos.getValorPatrimonioDescripcion().trim().replace("\"", ""))) {
						faltantesDatosEconomicos += "ValorPatrimonioDescripcion|";
					}
				}
			}	
			
			
			
			String faltantesDatosPersonalesUno = "+FALTANTES_REF_PER_UNO: ";
			if(personalesUno.getAniosConocerloReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "AniosConocerlo|";
			}	
			if(personalesUno.getCveParentescoReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "CveParentesco|";
			}else {
				List<CatParentescos> catParentescosList = (List<CatParentescos>)findByProperties(CatParentescos.class, "cveParentesco = ? ",personalesUno.getCveParentescoReferenciaUno());
				if(catParentescosList.isEmpty()) {
					faltantesDatosPersonalesUno += "CveParentesco|";
				}
			}
			if(personalesUno.getCveTipoTelefonoReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "CveTipoTelefono|";
			}else {
				List<CatTipoTelefonos> catTipoTelefonosList = (List<CatTipoTelefonos>)findByProperties(CatTipoTelefonos.class, "cveTipoTelefono = ? ",personalesUno.getCveTipoTelefonoReferenciaUno());
				if(catTipoTelefonosList.isEmpty()) {
					faltantesDatosPersonalesUno += "CveTipoTelefono|";
				}
			}	
//			if(personalesUno.getExtension()==null) {
//				faltantesDatosPersonalesUno += "getExtension|";
//			}	
			if(personalesUno.getLadaReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "Lada|";
			}	
//			if(personalesUno.getMaterno()==null) {
//				faltantesDatosPersonalesUno += "getMaterno|";
//			}	
			if(personalesUno.getNombreReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "Nombre|";
			}	
			if(personalesUno.getNumeroReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "Numero|";
			}	
			if(personalesUno.getPaternoReferenciaUno()==null) {
				faltantesDatosPersonalesUno += "Paterno|";
			}	
			
			
			
			String faltantesDatosPersonalesDos = "+FALTANTES_REF_PER_DOS: ";
			if(personalesDos.getAniosConocerloReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "AniosConocerlo|";
			}	
			if(personalesDos.getCveParentescoReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "CveParentesco|";
			}else {
				List<CatParentescos> catParentescosList = (List<CatParentescos>)findByProperties(CatParentescos.class, "cveParentesco = ? ",personalesDos.getCveParentescoReferenciaDos());
				if(catParentescosList.isEmpty()) {
					faltantesDatosPersonalesDos += "CveParentesco|";
				}
			}	
			if(personalesDos.getCveTipoTelefonoReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "CveTipoTelefono|";
			}else {
				List<CatTipoTelefonos> catTipoTelefonosList = (List<CatTipoTelefonos>)findByProperties(CatTipoTelefonos.class, "cveTipoTelefono = ? ",personalesDos.getCveTipoTelefonoReferenciaDos());
				if(catTipoTelefonosList.isEmpty()) {
					faltantesDatosPersonalesDos += "CveTipoTelefono|";
				}
			}			
//			if(personalesDos.getExtension()==null) {
//				faltantesDatosPersonalesDos += "getExtension|";
//			}	
			if(personalesDos.getLadaReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "Lada|";
			}	
//			if(personalesDos.getMaterno()==null) {
//				faltantesDatosPersonalesDos += "getMaterno|";
//			}	
			if(personalesDos.getNombreReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "Nombre|";
			}	
			if(personalesDos.getNumeroReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "Numero|";
			}	
			if(personalesDos.getPaternoReferenciaDos()==null) {
				faltantesDatosPersonalesDos += "Paterno|";
			}
	
			
			
			String faltantesDatosDocumentos = "+FALTANTES_DOCUMENTOS: ";
			if(documentos.getFechaExpiracion()==null) {
				faltantesDatosDocumentos += "FechaExpiracion|";
			}	
			if(documentos.getIdDocumento()==null) {
				faltantesDatosDocumentos += "IdDocumento|";
			}else {
				List<CatDocumentos> catDocumentosList = (List<CatDocumentos>)findByProperties(CatDocumentos.class, "id.idDocumento = ? ",documentos.getIdDocumento());
				if(catDocumentosList.isEmpty()) {
					faltantesDatosDocumentos += "IdDocumento|";
				}
			}	
			if(documentos.getNumeroIdentificacion()==null) {
				faltantesDatosDocumentos += "NumeroIdentificacion|";
			}	
				
			
			String faltantesDatosVehiculo = "+FALTANTES_VEHICULO:";

			if(vehiculo.getNuevoUsado()==null) {
				faltantesDatosVehiculo += "NuevoUsado|";
			}else {
				if(!"S".equals(vehiculo.getNuevoUsado())) {
					if(!"N".equals(vehiculo.getNuevoUsado())) {
						faltantesDatosVehiculo += "NuevoUsado|";
					}
				}
			}
		
			
		////////////AVAL
		String faltantesDatosGeneralesAval = "+FALTANTES_GENERALES_AVAL: ";
		String faltantesDatosLaboralesAval = "+FALTANTES_LABORALES_AVAL: ";
		String faltantesDatosEconomicosAval = "+FALTANTES_ECONOMICOS_AVAL: ";
		String faltantesDatosDocumentosAval = "+FALTANTES_DOCUMENTOS_AVAL: ";
		Boolean coloniaValidaGeneralesAval = false;
		Boolean coloniaValidaLaboralesAval = false;
			
		if(activarAval) {
							
				if(generalesAval.getCveParentescoAval()==null) {
					faltantesDatosGeneralesAval += "CveParentescoAval|";
				}
			
				if(generalesAval.getAntiguedadAniosAval()==null) {
					faltantesDatosGeneralesAval += " AntiguedadAniosAval|";
				}
				if(generalesAval.getAntiguedadMesesAval()==null) {
					faltantesDatosGeneralesAval += "AntiguedadMesesAval|";
				}	
//				if(generales.getCargo()==null) {
//					faltantesDatosGenerales += "getCargo|";
//				}	
				if(generalesAval.getCelularNumeroAval()==null) {
					faltantesDatosGeneralesAval += "CelularNumeroAval|";
				}	
				if(generalesAval.getClaveCiudadAval()==null) {
					faltantesDatosGeneralesAval += "ClaveCiudadAval|";
				}	
				if(generalesAval.getClaveCodigoPostalAval()==null) {
					faltantesDatosGeneralesAval += "ClaveCodigoPostalAval|";
				}	
				if(generalesAval.getClaveColoniaAval()==null) {
					faltantesDatosGeneralesAval += "ClaveColoniaAval|";
				}	
				if(generalesAval.getClaveEstadoAval()==null) {
					faltantesDatosGeneralesAval += "ClaveEstadoAval|";
				}	
				
				if(generalesAval.getClaveEstadoAval()!=null && generalesAval.getClaveColoniaAval()!=null && 
						generalesAval.getClaveCodigoPostalAval()!=null && generalesAval.getClaveCiudadAval() != null) {

					Long conteoValidadorAval = 0L;
					List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
					if(!cpListAval.isEmpty()) {
						for (Cp element : cpListAval) {
							List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
							
							if(!catCiudadesListAval.isEmpty()) {
								conteoValidadorAval++;
								coloniaValidaGeneralesAval = true;
							}
						}
					}
					if(conteoValidadorAval <= SiafaConstantes.CERO_LONG) {
						faltantesDatosGeneralesAval += "No se encontro coloniaAval|";
					}
				}
				if(generalesAval.getCurpAval()==null) {
					faltantesDatosGeneralesAval += "CurpAval|";
				}	
				if(generalesAval.getCveEdoCivilAval()==null) {
					faltantesDatosGeneralesAval += "CveEdoCivilAvalAval|";
				}else {
					List<CatEstadosCivil> catEstadosCivilListAval = (List<CatEstadosCivil>)findByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ",generalesAval.getCveEdoCivilAval());
					if(catEstadosCivilListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveEdoCivilAval|";
					}
				}	
				if(generalesAval.getCveEstadoAval()==null) {
					faltantesDatosGeneralesAval += "CveEstadoAval|";
				}else {
					List<CatEstados> catEstadosListAval = (List<CatEstados>)findByProperties(CatEstados.class, "cveEstado = ? ",generalesAval.getCveEstadoAval());
					if(catEstadosListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveEstadoAval|";
					}
				}
				if(generalesAval.getCveGradoEstudiosAval()==null) {
					faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
				}else {
					List<CatEstudios> catEstudiosListAval = (List<CatEstudios>)findByProperties(CatEstudios.class, "cveGradoEstudios = ? ",generalesAval.getCveGradoEstudiosAval());
					if(catEstudiosListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
					}
				}
				if(generalesAval.getCveNacionalidadAval()==null) {
					faltantesDatosGeneralesAval += "CveNacionalidadAval|";
				}else {
					List<CatNacionalidades> catNacionalidadesListAval = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",generalesAval.getCveNacionalidadAval());
					if(catNacionalidadesListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveNacionalidadAval|";
					}
				}	
				if(generalesAval.getCveTipoCalleAval()==null) {
					faltantesDatosGeneralesAval += "CveTipoCalleAval|";
				}else {
					List<CatTiposCalle> catSituacionViviendaListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generalesAval.getCveTipoCalleAval());
					if(catSituacionViviendaListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveTipoCalleAval|";
					}
				}
				if(generalesAval.getCveViviendaAval()==null) {
					faltantesDatosGeneralesAval += "CveViviendaAval|";
				}else {
					List<CatSituacionVivienda> catSituacionViviendaListAval = (List<CatSituacionVivienda>)findByProperties(CatSituacionVivienda.class, "cveVivienda = ? ",generalesAval.getCveViviendaAval());
					if(catSituacionViviendaListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "CveViviendaAval|";
					}
				}	
				if(generalesAval.getDependienteAval()==null) {
					faltantesDatosGeneralesAval += "DependienteAval|";
				}	
				if(generalesAval.getEmailAval()==null) {
					faltantesDatosGeneralesAval += "EmailAval|";
				}	
				if(generalesAval.getFechaNacimientoAval()==null) {
					faltantesDatosGeneralesAval += "FechaNacimientoAval|";
				}	

				if(generalesAval.getIdTiposDomiciliosAval()==null) {
					faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
				}else {
					List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosListAval = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generalesAval.getIdTiposDomiciliosAval());
					if(fmatfTCatTiposDomiciliosListAval.isEmpty()) {
						faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
					}
				}
				if(generalesAval.getLadaCelularAval()==null) {
					faltantesDatosGeneralesAval += "LadaCelularAval|";
				}	
//				if(generales.getMaterno()==null) {
//					faltantesDatosGenerales += "getMaterno|";
//				}	
				if(generalesAval.getNombreAval()==null) {
					faltantesDatosGeneralesAval += "NombreAval|";
				}	
				if(generalesAval.getNombreCalleAval()==null) {
					faltantesDatosGeneralesAval += "NombreCalleAval|";
				}	
				if(generalesAval.getNumExternoAval()==null) {
					faltantesDatosGeneralesAval += "NumExternoAval|";
				}	
//				if(generales.getNumInterno()==null) {
//					faltantesDatosGenerales += "getNumInterno|";
//				}	
				if(generalesAval.getOcupadoCargoSiNoAval()==null) {
					faltantesDatosGeneralesAval += "OcupadoCargoSiNoAval|";
				}	
				if(generalesAval.getPaternoAval()==null) {
					faltantesDatosGeneralesAval += "PaternoAval|";
				}	
				if(generalesAval.getRfcAval()==null) {
					faltantesDatosGeneralesAval += "RfcAval|";
				}	
				if(generalesAval.getSexoAval()==null) {
					faltantesDatosGeneralesAval += "SexoAval|";
				}else {
					if(!"M".equals(generalesAval.getSexoAval())) {
						if(!"F".equals(generalesAval.getSexoAval())) {
							faltantesDatosGeneralesAval += "SexoAval|";
						}
					}
				}	
				
				if(laboralesAval.getActividadPrincipalAval()==null) {
					faltantesDatosLaboralesAval += "ActividadPrincipalAval|";
				}	
				if(laboralesAval.getAntiguedadAniosLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "AntiguedadAniosAval|";
				}	
				if(laboralesAval.getAntiguedadMesesLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "AntiguedadMesesAval|";
				}	
				if(laboralesAval.getClaveCiudadLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveCiudadAval|";
				}	
				if(laboralesAval.getClaveCodigoPostalLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveCodigoPostalAval|";
				}	
				if(laboralesAval.getClaveColoniaLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveColoniaAval|";
				}	
				if(laboralesAval.getClaveEstadoLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "ClaveEstadoAval|";
				}	
				
				if(laboralesAval.getClaveEstadoLaboralesAval()!=null && laboralesAval.getClaveColoniaLaboralesAval()!=null && 
						laboralesAval.getClaveCodigoPostalLaboralesAval()!=null && laboralesAval.getClaveCiudadLaboralesAval() != null) {

					Long conteoValidadorLaboralesAval = 0L;
					List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
					if(!cpListEmpleoAval.isEmpty()) {
						for (Cp element : cpListEmpleoAval) {
							List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
							
							if(!catCiudadesListAval.isEmpty()) {
								conteoValidadorLaboralesAval++;
								coloniaValidaLaboralesAval = true;
							}
						}
					}
					if(conteoValidadorLaboralesAval <= SiafaConstantes.CERO_LONG) {
						faltantesDatosLaboralesAval += "	";
					}
				}
				if(laboralesAval.getCveActividadAval()==null) {
					faltantesDatosLaboralesAval += "CveActividadAval|";
				}else {
					List<CatActividades> catActividadesListAval = (List<CatActividades>)findByProperties(CatActividades.class, "cveActividad = ? ",laboralesAval.getCveActividadAval());
					if(catActividadesListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveActividadAval|";
					}
				}	
				if(laboralesAval.getCveContratoAval()==null) {
					faltantesDatosLaboralesAval += "CveContratoAval|";
				}else {
					List<CatTiposContrato> catTiposContratoListAval = (List<CatTiposContrato>)findByProperties(CatTiposContrato.class, "cveContrato = ? ",laboralesAval.getCveContratoAval());
					if(catTiposContratoListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveContratoAval|";
					}
				}	
				if(laboralesAval.getCveProfesionAval()==null) {
					faltantesDatosLaboralesAval += "CveProfesionAval|";
				}else {
					List<CatProfesiones> catProfesionesListAval = (List<CatProfesiones>)findByProperties(CatProfesiones.class, "cveProfesion = ? ",laboralesAval.getCveProfesionAval());
					if(catProfesionesListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveProfesionAval|";
					}
				}
				if(laboralesAval.getCveTipoCalleLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "CveTipoCalleAval|";
				}else {
					List<CatTiposCalle> catTiposCalleListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",laboralesAval.getCveTipoCalleLaboralesAval());
					if(catTiposCalleListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "CveTipoCalleAval|";
					}
				}	
				if(laboralesAval.getEmailAval()==null) {
					faltantesDatosLaboralesAval += "EmailAval|";
				}	
				if(laboralesAval.getEmpresaAval()==null) {
					faltantesDatosLaboralesAval += "EmpresaAval|";
				}	
				if(laboralesAval.getFechaContratoActualAval()==null) {
					faltantesDatosLaboralesAval += "FechaContratoActualAval|";
				}	
				
				if(laboralesAval.getIdActividadEcoCnbvAval()==null) {
					faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
				}else {
					List<FmatfTCatActividadEcoCnbv> fmatfTCatActividadEcoCnbvListAval = (List<FmatfTCatActividadEcoCnbv>)findByProperties(FmatfTCatActividadEcoCnbv.class, "idActividadEcoCnbv = ? ",laboralesAval.getIdActividadEcoCnbvAval());
					if(fmatfTCatActividadEcoCnbvListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
					}
				}
				if(laboralesAval.getIdCatSectorEmpresaAval()==null) {
					faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
				}else {
					List<FmatfTCatSectorEmpresa> fmatfTCatSectorEmpresaListAval = (List<FmatfTCatSectorEmpresa>)findByProperties(FmatfTCatSectorEmpresa.class, "idCatSectorEmpresa = ? ",laboralesAval.getIdCatSectorEmpresaAval());
					if(fmatfTCatSectorEmpresaListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
					}
				}	
				if(laboralesAval.getIdClienteEmpleadoAval()==null) {
					faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
				}else {
					List<FmatfTCatClienteEmpleado> fmatfTCatClienteEmpleadoListAval = (List<FmatfTCatClienteEmpleado>)findByProperties(FmatfTCatClienteEmpleado.class, "idClienteEmpleado = ? ",laboralesAval.getIdClienteEmpleadoAval());
					if(fmatfTCatClienteEmpleadoListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
					}
				}	
				if(laboralesAval.getIdEmpleoInegiAval()==null) {
					faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
				}else {
					List<FmatFtEmpleoInegi> fmatFtEmpleoInegiListAval = (List<FmatFtEmpleoInegi>)findByProperties(FmatFtEmpleoInegi.class, "idEmpleoInegi = ? ",laboralesAval.getIdEmpleoInegiAval());
					if(fmatFtEmpleoInegiListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
					}
				}
				if(laboralesAval.getIdRegimenFiscalAval()==null) {
					faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
				}else {
					List<FmatfTCatRegimenFiscal> fmatfTCatRegimenFiscalListAval = (List<FmatfTCatRegimenFiscal>)findByProperties(FmatfTCatRegimenFiscal.class, "idRegimenFiscal = ? ",laboralesAval.getIdRegimenFiscalAval());
					if(fmatfTCatRegimenFiscalListAval.isEmpty()) {
						faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
					}
				}
				if(laboralesAval.getInicioLaboralAval()==null) {
					faltantesDatosLaboralesAval += "InicioLaboralAval|";
				}	

				if(laboralesAval.getNombreCalleLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "NombreCalleAval|";
				}	
				if(laboralesAval.getNumExternoLaboralesAval()==null) {
					faltantesDatosLaboralesAval += "NumExternoAval|";
				}	
//				if(laborales.getNumInterno()==null) {
//					faltantesDatosLaborales += "getNumInterno|";
//				}	
				if(laboralesAval.getOficinaExtAval()==null) {
					faltantesDatosLaboralesAval += "OficinaExtAval|";
				}	
				if(laboralesAval.getOficinaNumeroAval()==null) {
					faltantesDatosLaboralesAval += "OficinaNumeroAval|";
				}	
				if(laboralesAval.getPuestoAval()==null) {
					faltantesDatosLaboralesAval += "PuestoAval|";
				}	
				
				
//				if(economicos.getBruto()==null) {
//					faltantesDatosEconomicos += "getBruto|";
//				}	

//				if(economicos.getEfirma()==null) {
//					faltantesDatosEconomicos += "getEfirma|";
//				}	
//				if(economicos.getEgresoAlquilerHipoteca()==null) {
//					faltantesDatosEconomicos += "getEgresoAlquilerHipoteca|";
//				}	
				if(economicosAval.getEgresoMensualFijoAval()==null) {
					faltantesDatosEconomicosAval += "EgresoMensualFijoAval|";
				}	
				if(economicosAval.getIdOrigenRecursosAval()==null) {
					faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
				}else {
					List<FmatfTCatOrigenRecursos> fmatfTCatOrigenRecursosListAval = (List<FmatfTCatOrigenRecursos>)findByProperties(FmatfTCatOrigenRecursos.class, "idOrigenRecursos = ? ",economicosAval.getIdOrigenRecursosAval());
					if(fmatfTCatOrigenRecursosListAval.isEmpty()) {
						faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
					}
				}
				if(economicosAval.getNetoAval()==null && economicosAval.getVariableAval()==null && economicosAval.getOtrosIngresosAval()==null ) {
						faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
				}	
				if(new Double(0.0).equals(economicosAval.getNetoAval()) && new Double(0.0).equals(economicosAval.getVariableAval()) && new Double(0.0).equals(economicosAval.getOtrosIngresosAval()) ) {
					faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
				}
				if(economicosAval.getVariableAval()!=null) {
					if(economicosAval.getVariableAval() > 0.0) {
						if(economicosAval.getConceptoVariableAval()==null) {
							faltantesDatosEconomicosAval += "ConceptoVariableAval|";
						}	
						
						if("".equals(economicosAval.getConceptoVariableAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "ConceptoVariableAval|";
						}	
					}
				}	
				if(economicosAval.getOtrosIngresosAval()!=null) {
					if(economicosAval.getOtrosIngresosAval() > 0.0) {
						if(economicosAval.getConceptoOtrosIngresosAval()==null) {
							faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
						}	
						if("".equals(economicosAval.getConceptoOtrosIngresosAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
						}	
					}
				}	
				if(economicosAval.getVehiculoPropioAval()==null) {
					faltantesDatosEconomicosAval += "VehiculoPropioAval|";
				}	
				if("S".equals(economicosAval.getVehiculoPropioAval())) {
					if(economicosAval.getVehiculoPropioDescripcionAval()==null) {
						faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
					}
					if("".equals(economicosAval.getVehiculoPropioDescripcionAval().trim().replace("\"", ""))) {
						faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
					}	
				}
				if(economicosAval.getValorPatrimonioAval()!=null) {
					if(economicosAval.getValorPatrimonioAval() > 0.0) {
						if(economicosAval.getValorPatrimonioDescripcionAval()==null) {
							faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
						}
						if("".equals(economicosAval.getValorPatrimonioDescripcionAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
						}
					}
				}	
				
				
				
				if(documentosAval.getFechaExpiracionAval()==null) {
					faltantesDatosDocumentosAval += "FechaExpiracionAval|";
				}	
				if(documentosAval.getIdDocumentoAval()==null) {
					faltantesDatosDocumentosAval += "IdDocumentoAval|";
				}else {
					List<CatDocumentos> catDocumentosListAval = (List<CatDocumentos>)findByProperties(CatDocumentos.class, "id.idDocumento = ? ",documentosAval.getIdDocumentoAval());
					if(catDocumentosListAval.isEmpty()) {
						faltantesDatosDocumentosAval += "IdDocumentoAval|";
					}
				}	
				if(documentosAval.getNumeroIdentificacionAval()==null) {
					faltantesDatosDocumentosAval += "NumeroIdentificacionAval|";
				}	
			
		}
		
		String faltantesDatosExtranjero = "+FALTANTES_EXTRANJERO: ";

		if(activarExtranjero) {
			
			if(extranjero.getNumIdentFiscal()==null) {
				faltantesDatosExtranjero += "numIdentFiscal|";
			}
			
			if(extranjero.getCveNacionalidadExtranjero()==null) {
				faltantesDatosExtranjero += "cveNacionalidadExtranjero|";
			}else {
				List<CatNacionalidades> cveNacionalidadExtranjeroList = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",extranjero.getCveNacionalidadExtranjero());
				if(cveNacionalidadExtranjeroList.isEmpty()) {
					faltantesDatosExtranjero += "cveNacionalidadExtranjero|";
				}
			}
			
			if(extranjero.getNumPasaporte()==null) {
				faltantesDatosExtranjero += "numPasaporte|";
			}
			
			if(extranjero.getFechaVencimiPasap()==null) {
				faltantesDatosExtranjero += "fechaVencimiPasap|";
			}
			
			if(extranjero.getResidenciaEnPais()==null) {
				faltantesDatosExtranjero += "residenciaEnPais|";
			}
			
			if(extranjero.getIdTipoResidencia()==null) {
				faltantesDatosExtranjero += "idTipoResidencia|";
			}else {
				List<FmatfTTipoResidenciaExtran> idTipoResidenciaList = (List<FmatfTTipoResidenciaExtran>)findByProperties(FmatfTTipoResidenciaExtran.class, "idTipoResidencia = ? ",extranjero.getIdTipoResidencia());
				if(idTipoResidenciaList.isEmpty()) {
					faltantesDatosExtranjero += "idTipoResidencia|";
				}
			}
			
			if(extranjero.getAniosResidenciaExtranjero()==null) {
				faltantesDatosExtranjero += "aniosResidenciaExtranjero|";
			}
			
			if(extranjero.getIdDocumentoMigratorio()==null) {
				faltantesDatosExtranjero += "idDocumentoMigratorio|";
			}else {
				List<FmatfTDocumentoMigratorio> idDocumentoMigratorioList = (List<FmatfTDocumentoMigratorio>)findByProperties(FmatfTDocumentoMigratorio.class, "idDocumentoMigratorio = ? ",extranjero.getIdDocumentoMigratorio());
				if(idDocumentoMigratorioList.isEmpty()) {
					faltantesDatosExtranjero += "idDocumentoMigratorio|";
				}
			}
			
			if(extranjero.getNumeroDocumMigratorio()==null) {
				faltantesDatosExtranjero += "numeroDocumMigratorio|";
			}
			
			if(extranjero.getFechaVencimiFormaMig()==null) {
				faltantesDatosExtranjero += "fechaVencimiFormaMig|";
			}
			
			if(extranjero.getEstadoExtranjero()==null) {
				faltantesDatosExtranjero += "estadoExtranjero|";
			}
			
		}
		
		String faltantesDatosGeneralesLimpio = faltantesDatosGenerales.replace("+FALTANTES_GENERALES:", "");
		String faltantesDatosLaboralesLimpio = faltantesDatosLaborales.replace("+FALTANTES_LABORALES:", "");
		String faltantesDatosEconomicosLimpio = faltantesDatosEconomicos.replace("+FALTANTES_ECONOMICOS:", "");
		String faltantesDatosPersonalesUnoLimpio = faltantesDatosPersonalesUno.replace("+FALTANTES_REF_PER_UNO:", "");
		String faltantesDatosPersonalesDosLimpio = faltantesDatosPersonalesDos.replace("+FALTANTES_REF_PER_DOS:", "");
		String faltantesDatosDocumentosLimpio = faltantesDatosDocumentos.replace("+FALTANTES_DOCUMENTOS:", "");
		String faltantesDatosVehiculoLimpio = faltantesDatosVehiculo.replace("+FALTANTES_VEHICULO:", "");
		String faltantesDatosExtranjeroLimpio = faltantesDatosExtranjero.replace("+FALTANTES_EXTRANJERO:", "");
		String faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAval.replace("+FALTANTES_GENERALES_AVAL:", "");
		String faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAval.replace("+FALTANTES_LABORALES_AVAL:", "");
		String faltantesDatosEconomicosAvalLimpio = faltantesDatosEconomicosAval.replace("+FALTANTES_ECONOMICOS_AVAL:", "");
		String faltantesDatosDocumentosAvalLimpio = faltantesDatosDocumentosAval.replace("+FALTANTES_DOCUMENTOS_AVAL:", "");
		
		
		faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.replace("No se encontro colonia|", "");
		faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.trim();
		faltantesDatosLaboralesLimpio = faltantesDatosLaboralesLimpio.replace("No se encontro colonia|", "");
		faltantesDatosLaboralesLimpio =  faltantesDatosLaboralesLimpio.trim();
		faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.replace("No se encontro coloniaAval|", "");
		faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.trim();
		faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAvalLimpio.replace("No se encontro coloniaAval|", "");
		faltantesDatosLaboralesAvalLimpio =  faltantesDatosLaboralesAvalLimpio.trim();
		
		faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.replace("IdDescripcion no se encuentra en el catalogo de autos de finanmadrid |", "");
		faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.trim();
		
		
		String respuestaArray[] = new String[14];

		if(activarAval == false) {
			
			if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
					!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
					!"".equals(faltantesDatosExtranjeroLimpio.trim()) || !"".equals(faltantesDatosVehiculoLimpio.trim())) {
				respuestaArray[0] = "";
				respuestaArray[1] = faltantesDatosGenerales;
				respuestaArray[2] = faltantesDatosLaborales;
				respuestaArray[3] = faltantesDatosEconomicos;
				respuestaArray[4] = faltantesDatosPersonalesUno;
				respuestaArray[5] = faltantesDatosPersonalesDos;
				respuestaArray[6] = faltantesDatosDocumentos;
				respuestaArray[7] = faltantesDatosVehiculo;
				respuestaArray[8] = faltantesDatosExtranjero;
				respuestaArray[9] = "";
				respuestaArray[10] = "";
				respuestaArray[11]= "";
				respuestaArray[12]= "";
				respuestaArray[13] = "no se guardo la solicitud por falta de datos";
				return respuestaArray;
			}				
			
		}else if(activarAval) {
			
			if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
					!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
					!"".equals(faltantesDatosVehiculoLimpio.trim()) || !"".equals(faltantesDatosExtranjeroLimpio.trim()) ||
					!"".equals(faltantesDatosGeneralesAvalLimpio.trim()) || !"".equals(faltantesDatosLaboralesAvalLimpio.trim()) ||!"".equals(faltantesDatosEconomicosAvalLimpio.trim()) ||	
					!"".equals(faltantesDatosDocumentosAvalLimpio.trim())) {
				respuestaArray[0] = "";
				respuestaArray[1] = faltantesDatosGenerales;
				respuestaArray[2] = faltantesDatosLaborales;
				respuestaArray[3] = faltantesDatosEconomicos;
				respuestaArray[4] = faltantesDatosPersonalesUno;
				respuestaArray[5] = faltantesDatosPersonalesDos;
				respuestaArray[6] = faltantesDatosDocumentos;
				respuestaArray[7] = faltantesDatosVehiculo;
				respuestaArray[8] = faltantesDatosExtranjero;
				respuestaArray[9] = faltantesDatosGeneralesAval;
				respuestaArray[10] = faltantesDatosLaboralesAval;
				respuestaArray[11]= faltantesDatosEconomicosAval;
				respuestaArray[12]= faltantesDatosDocumentosAval;
				respuestaArray[13] = "no se guardo la solicitud por falta de datos";
				return respuestaArray;
			}
			
		}
		
		System.out.println("arranque guardado");
		
		Long idProsOper = getMaxID(ProspectoOperaciones.class, "idProsOper");
		ProspectoOperaciones prospectoOperaciones =  new ProspectoOperaciones();
		prospectoOperaciones.setIdProsOper(idProsOper);
		
		String rfc = generales.getRfc().toUpperCase();
		String rfcAval = "";
		
		if(activarAval) {
			rfcAval = generalesAval.getRfcAval().toUpperCase();	
		}
		
		prospectoOperaciones.setRfc(rfc.trim());
		prospectoOperaciones.setFechaEntrada(new Date());
		prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.APROBADO.getClave()));
		prospectoOperaciones.setDatosPerNiveles(new DatosPerNiveles(generales.getIdDatosPerNivel()));
		prospectoOperaciones.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_SA));
		prospectoOperaciones.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
		prospectoOperaciones.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(1L));
		guardar(prospectoOperaciones);
			
		Long idPersona = getMaxID(Fisicas.class, "idPersona");
		Long idPersonaAval = null;
		
		Fisicas fisicas =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", rfc);
		Fisicas fisicasAval =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", rfcAval);
		
		if(fisicas == null) {
			
			Fisicas fisicasNuevo =  new Fisicas();
			fisicasNuevo.setIdPersona(idPersona);
			
			String paternoMayusculas = "";
			if(generales.getPaterno() != null) {
				paternoMayusculas = generales.getPaterno().toUpperCase();
			}
			String maternoMayusculas = "";
			if(generales.getMaterno() != null) {
				maternoMayusculas = generales.getMaterno().toUpperCase();
			}
			String nombreMayusculas = "";
			if(generales.getNombre() != null) {
				nombreMayusculas = generales.getNombre().toUpperCase();
			}
			
			fisicasNuevo.setPaterno(paternoMayusculas);
			fisicasNuevo.setMaterno(maternoMayusculas);
			fisicasNuevo.setNombre(nombreMayusculas);
			fisicasNuevo.setFechaNacimiento(generales.getFechaNacimiento());
			fisicasNuevo.setRfc(generales.getRfc());
			fisicasNuevo.setActividad(2);
			fisicasNuevo.setCatClavesBanxico(new CatClavesBanxico(0L));
			guardar(fisicasNuevo);
			
			
					if(fisicasAval == null) {
						if(activarAval) {
							Fisicas fisicasNuevoAval =  new Fisicas();
							idPersonaAval = idPersona+SiafaConstantes.UNO_LONG;
							fisicasNuevoAval.setIdPersona(idPersonaAval);
							
							String paternoMayusculasAval = "";
							if(generalesAval.getPaternoAval() != null) {
								paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
							}
							String maternoMayusculasAval = "";
							if(generalesAval.getMaternoAval() != null) {
								maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
							}
							String nombreMayusculasAval = "";
							if(generalesAval.getNombreAval() != null) {
								nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
							}
							
							fisicasNuevoAval.setPaterno(paternoMayusculasAval);
							fisicasNuevoAval.setMaterno(maternoMayusculasAval);
							fisicasNuevoAval.setNombre(nombreMayusculasAval);
							fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
							fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
							fisicasNuevoAval.setActividad(2);
							fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
							guardar(fisicasNuevoAval);
						}
					}else {
						idPersonaAval = fisicasAval.getIdPersona();
					}
		}else {
			
					idPersonaAval =  idPersona;
					idPersona = fisicas.getIdPersona();
			
					if(fisicasAval == null) {
						if(activarAval) {
							Fisicas fisicasNuevoAval =  new Fisicas();
							fisicasNuevoAval.setIdPersona(idPersonaAval);
							
							String paternoMayusculasAval = "";
							if(generalesAval.getPaternoAval() != null) {
								paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
							}
							String maternoMayusculasAval = "";
							if(generalesAval.getMaternoAval() != null) {
								maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
							}
							String nombreMayusculasAval = "";
							if(generalesAval.getNombreAval() != null) {
								nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
							}
							
							fisicasNuevoAval.setPaterno(paternoMayusculasAval);
							fisicasNuevoAval.setMaterno(maternoMayusculasAval);
							fisicasNuevoAval.setNombre(nombreMayusculasAval);
							fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
							fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
							fisicasNuevoAval.setActividad(2);
							fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
							guardar(fisicasNuevoAval);
						}
					}else {
						idPersonaAval = fisicasAval.getIdPersona();
					}
		}
		
		Long idProsFisico = getMaxID(ProspectosFisicos.class, "idProsFisico");
		ProspectosFisicos prospectosFisicos = new ProspectosFisicos();
		prospectosFisicos.setSexo(generales.getSexo());
		prospectosFisicos.setDependientes(generales.getDependiente());
		String curp = generales.getCurp().toUpperCase();
		prospectosFisicos.setCurp(curp.trim());
		prospectosFisicos.setCatEstudios(new CatEstudios(generales.getCveGradoEstudios()));
		prospectosFisicos.setCorreo(generales.getEmail());
		prospectosFisicos.setCatEstados(new CatEstados(generales.getCveEstado()));
		prospectosFisicos.setCatEstadosCivil(new CatEstadosCivil(generales.getCveEdoCivil()));
		
		CatNacionalidades catNacionalidades = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", generales.getCveNacionalidad());
		
		prospectosFisicos.setCatNacionalidades(new CatNacionalidades(catNacionalidades.getCveNacionalidad()));
		
		prospectosFisicos.setCatSituacionVivienda(new CatSituacionVivienda(generales.getCveVivienda()));
		if(generales.getCargo() != null) {
			prospectosFisicos.setCargoPublico(("null".equals(generales.getCargo())?"":generales.getCargo()));
		}
		prospectosFisicos.setCatProfesiones(new CatProfesiones(laborales.getCveProfesion()));
		prospectosFisicos.setInicioLaboral(laborales.getInicioLaboral());
		prospectosFisicos.setContratoActual(laborales.getFechaContratoActual());
		prospectosFisicos.setNumeroIdentificacion(documentos.getNumeroIdentificacion());
		prospectosFisicos.setFechaIdentificacionExpirada(documentos.getFechaExpiracion());
		guardar(prospectosFisicos);
		
		/////////////////////////////////////////////
		Long idProsFisicoAval = null;
		if(activarAval) {
			idProsFisicoAval = getMaxID(ProspectosFisicos.class, "idProsFisico");
			ProspectosFisicos prospectosFisicosAval = new ProspectosFisicos();
			prospectosFisicosAval.setSexo(generalesAval.getSexoAval());
			prospectosFisicosAval.setDependientes(generalesAval.getDependienteAval());
			String curpAval = generalesAval.getCurpAval().toUpperCase();
			prospectosFisicosAval.setCurp(curpAval.trim());
			prospectosFisicosAval.setCatEstudios(new CatEstudios(generalesAval.getCveGradoEstudiosAval()));
			prospectosFisicosAval.setCorreo(generalesAval.getEmailAval());
			prospectosFisicosAval.setCatEstados(new CatEstados(generalesAval.getCveEstadoAval()));
			prospectosFisicosAval.setCatEstadosCivil(new CatEstadosCivil(generalesAval.getCveEdoCivilAval()));
			
			CatNacionalidades catNacionalidadesAval = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", generalesAval.getCveNacionalidadAval());

			prospectosFisicosAval.setCatNacionalidades(new CatNacionalidades(catNacionalidadesAval.getCveNacionalidad()));
			prospectosFisicosAval.setCatSituacionVivienda(new CatSituacionVivienda(generalesAval.getCveViviendaAval()));
			if(generalesAval.getCargoAval() != null) {
				prospectosFisicosAval.setCargoPublico(("null".equals(generalesAval.getCargoAval())?"":generalesAval.getCargoAval()));
			}
			prospectosFisicosAval.setCatProfesiones(new CatProfesiones(laboralesAval.getCveProfesionAval()));
			prospectosFisicosAval.setInicioLaboral(laboralesAval.getInicioLaboralAval());
			prospectosFisicosAval.setContratoActual(laboralesAval.getFechaContratoActualAval());
			
			prospectosFisicosAval.setNumeroIdentificacion(documentosAval.getNumeroIdentificacionAval());
			prospectosFisicosAval.setFechaIdentificacionExpirada(documentosAval.getFechaExpiracionAval());
			guardar(prospectosFisicosAval);
		}
		/////////////////////////////////////////////
		
		Long idDomicilio = 0L;
	
		idDomicilio = getMaxID(Domicilios.class, "idDomicilio");
		Domicilios domicilios = new Domicilios();
		domicilios.setIdDomicilio(idDomicilio);
		domicilios.setCalle(generales.getNombreCalle());
		domicilios.setNumeroExt(generales.getNumExterno());
		domicilios.setNumeroInt(generales.getNumInterno());
		if(generales.getNumInterno() != null) {
			domicilios.setNumeroInt(("null".equals(generales.getNumInterno())?"":generales.getNumInterno()));
		}
		domicilios.setAniosResidencia(generales.getAntiguedadAnios());
		domicilios.setMesesResidencia(generales.getAntiguedadMeses());
		domicilios.setCatTiposCalle(new CatTiposCalle(generales.getCveTipoCalle()));
		
		if(coloniaValidaGenerales) {
			String asenta = "";
			String cp = "";
			Long cveCiudad = 0L;
			Long cveEstado = 0L;
			
			List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
					generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
			if(!cpList.isEmpty()) {
				for (Cp element : cpList) {
					List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
							element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
					
					if(!catCiudadesList.isEmpty()) {
						for (CatCiudades elementDos : catCiudadesList) {
							cveCiudad = elementDos.getCveCiudad();
							asenta = element.getIdCp().toString();
							cp = element.getCp();
							cveEstado = element.getCatEstados().getCveEstado();
							break;
						}
					}
				}
			}
		
			domicilios.setColonia(asenta);
			domicilios.setCp(cp);
			domicilios.setCatCiudades(new CatCiudades(cveCiudad));
			domicilios.setCatEstados(new CatEstados(cveEstado));
		}
		domicilios.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generales.getIdTiposDomicilios()));
		guardar(domicilios);
			
		/////////////////////////////////////////////	
		Long idDomicilioAval = null;
		if(activarAval) {
			idDomicilioAval = getMaxID(Domicilios.class, "idDomicilio");
			Domicilios domiciliosAval = new Domicilios();
			domiciliosAval.setIdDomicilio(idDomicilioAval);
			domiciliosAval.setCalle(generalesAval.getNombreCalleAval());
			domiciliosAval.setNumeroExt(generalesAval.getNumExternoAval());
			domiciliosAval.setNumeroInt(generalesAval.getNumInternoAval());
			if(generalesAval.getNumInternoAval() != null) {
				domiciliosAval.setNumeroInt(("null".equals(generalesAval.getNumInternoAval())?"":generalesAval.getNumInternoAval()));
			}
			domiciliosAval.setAniosResidencia(generalesAval.getAntiguedadAniosAval());
			domiciliosAval.setMesesResidencia(generalesAval.getAntiguedadMesesAval());
			domiciliosAval.setCatTiposCalle(new CatTiposCalle(generalesAval.getCveTipoCalleAval()));
			
			if(coloniaValidaGeneralesAval) {
				String asentaAval = "";
				String cpAval = "";
				Long cveCiudadAval = 0L;
				Long cveEstadoAval = 0L;
				
				List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
				if(!cpListAval.isEmpty()) {
					for (Cp element : cpListAval) {
						List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
						
						if(!catCiudadesListAval.isEmpty()) {
							for (CatCiudades elementDos : catCiudadesListAval) {
								cveCiudadAval = elementDos.getCveCiudad();
								asentaAval = element.getIdCp().toString();
								cpAval = element.getCp();
								cveEstadoAval = element.getCatEstados().getCveEstado();
								break;
							}
						}
					}
				}
			
				domiciliosAval.setColonia(asentaAval);
				domiciliosAval.setCp(cpAval);
				domiciliosAval.setCatCiudades(new CatCiudades(cveCiudadAval));
				domiciliosAval.setCatEstados(new CatEstados(cveEstadoAval));
			}
			domiciliosAval.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generalesAval.getIdTiposDomiciliosAval()));
			guardar(domiciliosAval);
		}
		/////////////////////////////////////////////	
			
			
		Long idTelefono = getMaxID(Telefonos.class, "idTelefono");
		Telefonos telefonos = new Telefonos();
		telefonos.setIdTelefono(idTelefono);
		telefonos.setLada(generales.getLadaCelular());
		telefonos.setTelefono(generales.getCelularNumero());
		telefonos.setCatTipoTelefonos(new CatTipoTelefonos(3L));
		guardar(telefonos);
		
		/////////////////////////////////////////////
		Long idTelefonoAval = null;
		if(activarAval) {
			idTelefonoAval = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosAval = new Telefonos();
			telefonosAval.setIdTelefono(idTelefonoAval);
			telefonosAval.setLada(generales.getLadaCelular());
			telefonosAval.setTelefono(generales.getCelularNumero());
			telefonosAval.setCatTipoTelefonos(new CatTipoTelefonos(3L));
			guardar(telefonosAval);
		}
		/////////////////////////////////////////////MARADONA
					
		Long ultimoCveModeloNegativo = 0L;
		List<CatModelos> catModelosList = (List<CatModelos>) findByProperties(CatModelos.class, "id.cveModelo != ? and id.cveModelo = ( select min(cm2.id.cveModelo)  from CatModelos cm2 )", SiafaConstantes.CERO_LONG);
		if(!catModelosList.isEmpty()) {
			for (CatModelos element : catModelosList) {
				ultimoCveModeloNegativo = element.getId().getCveModelo();
				ultimoCveModeloNegativo = ultimoCveModeloNegativo - 1L;
				break;
			}
		}
		
		CatModelos catModelosNuevo = new CatModelos();
		catModelosNuevo.setId(new CatModelosId(ultimoCveModeloNegativo,new CatMarcas(-65L),2025L,new CatTiposRamo(401L) ));
		catModelosNuevo.setDescripcion("MODELO_LD_AUTO_FISICA_"+generales.getLd()+"_"+idProsOper);
		guardar(catModelosNuevo);
		
		FmatFTCatModeloBroker fmatFTCatModeloBrokerNuevo = new FmatFTCatModeloBroker();
		fmatFTCatModeloBrokerNuevo.setIdDescripcion("999999999999");
		fmatFTCatModeloBrokerNuevo.setIdTipo(1000L);
		fmatFTCatModeloBrokerNuevo.setId(new FmatFTCatModeloBrokerId());
		fmatFTCatModeloBrokerNuevo.getId().setCatModelos(catModelosNuevo);
		fmatFTCatModeloBrokerNuevo.getId().setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
		guardar(fmatFTCatModeloBrokerNuevo);
		
		Long idVehiculo = getMaxID(Vehiculos.class, "idVehiculo");
		Vehiculos vehiculos = new Vehiculos();
		vehiculos.setIdVehiculo(idVehiculo);
		vehiculos.setUsado(vehiculo.getNuevoUsado());
		vehiculos.setFechaFactura((vehiculo.getNuevoUsado()=="S"?new Date():null));
		
		RelUsuarioNivel relUsuarioNivel =(RelUsuarioNivel) findUniqueByProperties(RelUsuarioNivel.class, "idDatosPerNivel = ?", generales.getIdDatosPerNivel());
		vehiculos.setUsuario(relUsuarioNivel.getCatUsuarios().getUsuario());
		vehiculos.setFechaCambio(new Date());
		vehiculos.setCatModelos(catModelosNuevo);
	
		if(new Long(401).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
			vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(1L));
		}else if(new Long(405).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
			vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(12L));
		}else if(new Long(406).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
			vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(14L));
			vehiculos.getCatTipoVehiculo().setCatTiposRamo(new CatTiposRamo(406L));
		}
		
		vehiculos.setCatCiudades(new CatCiudades(9011L));
		vehiculos.setCatEstados(new CatEstados(9L));
		vehiculos.setCveUsoVehiculo(vehiculo.getCveUsoVehiculo());
		vehiculos.setSerie("00000000000000000");
		vehiculos.setNumMotor("00000000000000000");
		vehiculos.getCatModelos().setDescripcion("MODELO_LD_AUTO_FISICA_"+generales.getLd()+"_"+idProsOper);
		guardar(vehiculos);
		
		Long idEmpleo = getMaxID(Empleos.class, "idEmpleo");
		Empleos empleos = new Empleos();
		empleos.setIdEmpleo(idEmpleo);
		empleos.setNombre(laborales.getEmpresa());
		empleos.setEmail(laborales.getEmailLaborales());
		empleos.setPaginaWeb(null);
		empleos.setAniosLaborados(laborales.getAntiguedadAniosLaborales());
		empleos.setPuesto(laborales.getPuesto());
		empleos.setGiro(laborales.getActividadPrincipal());
		empleos.setCatTiposContrato(new CatTiposContrato(laborales.getCveContrato()));
		empleos.setCatActividades(new CatActividades(laborales.getCveActividad()));
		empleos.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(laborales.getIdClienteEmpleado()));
		empleos.setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(laborales.getIdCatSectorEmpresa()));
		empleos.setMesesLaborados(laborales.getAntiguedadMesesLaborales());
		empleos.setNombreJefeInmediato(null);
		empleos.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(laborales.getIdEmpleoInegi()));
		empleos.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(laborales.getIdActividadEcoCnbv()));
		empleos.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(laborales.getIdRegimenFiscal()));
		
		if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Arrendamiento).equals(laborales.getIdRegimenFiscal())
				|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(laborales.getIdRegimenFiscal())
				|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Coordinados).equals(laborales.getIdRegimenFiscal())
				|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(laborales.getIdRegimenFiscal())){
			empleos.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));

		}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Demas_ingresos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(laborales.getIdRegimenFiscal()) || 
				new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(laborales.getIdRegimenFiscal()) || 
				new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(laborales.getIdRegimenFiscal())){
			empleos.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));

		}
		guardar(empleos);
		
		Long idDomicilioEmpleo = 0L;
		
			idDomicilioEmpleo = getMaxID(Domicilios.class, "idDomicilio");
			Domicilios domiciliosEmpleo = new Domicilios();
			domiciliosEmpleo.setIdDomicilio(idDomicilioEmpleo);
			domiciliosEmpleo.setCalle(laborales.getNombreCalleLaborales());
			domiciliosEmpleo.setNumeroExt(laborales.getNumExternoLaborales());
			if(laborales.getNumInternoLaborales() != null) {
				domiciliosEmpleo.setNumeroInt((laborales.getNumInternoLaborales()=="null"?"":laborales.getNumInternoLaborales()));
			}
			domiciliosEmpleo.setAniosResidencia(laborales.getAntiguedadAniosLaborales());
			domiciliosEmpleo.setMesesResidencia(laborales.getAntiguedadMesesLaborales());
			domiciliosEmpleo.setCatTiposCalle(new CatTiposCalle(laborales.getCveTipoCalleLaborales()));
			
			if(coloniaValidaLaborales) {
					String asentaEmpleo = "";
					String cpEmpleo = "";
					Long cveCiudadEmpleo = 0L;
					Long cveEstadoEmpleo = 0L;
					
					List<Cp> cpListEmpleo = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							laborales.getClaveCodigoPostalLaborales(),Parser.mkLong(laborales.getClaveEstadoLaborales()),laborales.getClaveColoniaLaborales());
					if(!cpListEmpleo.isEmpty()) {
						for (Cp element : cpListEmpleo) {
							List<CatCiudades> catCiudadesListEmpleo = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),laborales.getClaveCiudadLaborales());
							
							if(!catCiudadesListEmpleo.isEmpty()) {
								for (CatCiudades elementDos : catCiudadesListEmpleo) {
									cveCiudadEmpleo = elementDos.getCveCiudad();
									asentaEmpleo = element.getIdCp().toString();
									cpEmpleo = element.getCp();
									cveEstadoEmpleo = element.getCatEstados().getCveEstado();
									break;
								}
							}
						}
					}
					domiciliosEmpleo.setColonia(asentaEmpleo);
					domiciliosEmpleo.setCp(cpEmpleo);
					domiciliosEmpleo.setCatCiudades(new CatCiudades(cveCiudadEmpleo));
					domiciliosEmpleo.setCatEstados(new CatEstados(cveEstadoEmpleo));

		}
		guardar(domiciliosEmpleo);

		Long idTelefonoEmpleo = getMaxID(Telefonos.class, "idTelefono");
		Telefonos telefonosEmpleo = new Telefonos();
		telefonosEmpleo.setIdTelefono(idTelefonoEmpleo);
		telefonosEmpleo.setLada(laborales.getLadaOficina());
		telefonosEmpleo.setTelefono(laborales.getOficinaNumero());
		telefonosEmpleo.setExtension(laborales.getOficinaExt());
		telefonosEmpleo.setCatTipoTelefonos(new CatTipoTelefonos(2L));
		guardar(telefonosEmpleo);
		
		
		
		/////////////////////////////////////////////////
		Long idEmpleoAval = null;
		Long idDomicilioEmpleoAval = null;
		Long idTelefonoEmpleoAval = null;
		
		if(activarAval) {
			idEmpleoAval = getMaxID(Empleos.class, "idEmpleo");;
			Empleos empleosAval = new Empleos();
			empleosAval.setIdEmpleo(idEmpleoAval);
			empleosAval.setNombre(laboralesAval.getEmpresaAval());
			empleosAval.setEmail(laboralesAval.getEmailAval());
			empleosAval.setPaginaWeb(null);
			empleosAval.setAniosLaborados(laboralesAval.getAntiguedadAniosLaboralesAval());
			empleosAval.setPuesto(laboralesAval.getPuestoAval());
			empleosAval.setGiro(laboralesAval.getActividadPrincipalAval());
			empleosAval.setCatTiposContrato(new CatTiposContrato(laboralesAval.getCveContratoAval()));
			empleosAval.setCatActividades(new CatActividades(laboralesAval.getCveActividadAval()));
			empleosAval.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(laboralesAval.getIdClienteEmpleadoAval()));
			empleosAval.setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(laboralesAval.getIdCatSectorEmpresaAval()));
			empleosAval.setMesesLaborados(laboralesAval.getAntiguedadMesesLaboralesAval());
			empleosAval.setNombreJefeInmediato(null);
			empleosAval.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(laboralesAval.getIdEmpleoInegiAval()));
			empleosAval.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(laboralesAval.getIdActividadEcoCnbvAval()));
			empleosAval.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(laboralesAval.getIdRegimenFiscalAval()));
			
			if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Arrendamiento).equals(laboralesAval.getIdRegimenFiscalAval())
					|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(laboralesAval.getIdRegimenFiscalAval())
					|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Coordinados).equals(laboralesAval.getIdRegimenFiscalAval())
					|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(laboralesAval.getIdRegimenFiscalAval())){
				empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));

			}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Demas_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(laboralesAval.getIdRegimenFiscalAval()) || 
					new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(laboralesAval.getIdRegimenFiscalAval()) || 
					new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(laboralesAval.getIdRegimenFiscalAval())){
				empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));

			}
			guardar(empleosAval);
			
			idDomicilioEmpleoAval = getMaxID(Domicilios.class, "idDomicilio");
			Domicilios domiciliosEmpleoAval = new Domicilios();
			domiciliosEmpleoAval.setIdDomicilio(idDomicilioEmpleoAval);
			domiciliosEmpleoAval.setCalle(laboralesAval.getNombreCalleLaboralesAval());
			domiciliosEmpleoAval.setNumeroExt(laboralesAval.getNumExternoLaboralesAval());
			if(laboralesAval.getNumInternoLaboralesAval() != null) {
				domiciliosEmpleoAval.setNumeroInt((laboralesAval.getNumInternoLaboralesAval()=="null"?"":laboralesAval.getNumInternoLaboralesAval()));
			}
			domiciliosEmpleoAval.setAniosResidencia(laboralesAval.getAntiguedadAniosLaboralesAval());
			domiciliosEmpleoAval.setMesesResidencia(laboralesAval.getAntiguedadMesesLaboralesAval());
			domiciliosEmpleoAval.setCatTiposCalle(new CatTiposCalle(laboralesAval.getCveTipoCalleLaboralesAval()));
			
			if(coloniaValidaLaboralesAval) {
					String asentaEmpleoAval = "";
					String cpEmpleoAval = "";
					Long cveCiudadEmpleoAval = 0L;
					Long cveEstadoEmpleoAval = 0L;
					
					List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
					if(!cpListEmpleoAval.isEmpty()) {
						for (Cp element : cpListEmpleoAval) {
							List<CatCiudades> catCiudadesListEmpleoAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
							
							if(!catCiudadesListEmpleoAval.isEmpty()) {
								for (CatCiudades elementDos : catCiudadesListEmpleoAval) {
									cveCiudadEmpleoAval = elementDos.getCveCiudad();
									asentaEmpleoAval = element.getIdCp().toString();
									cpEmpleoAval = element.getCp();
									cveEstadoEmpleoAval = element.getCatEstados().getCveEstado();
									break;
								}
							}
						}
					}
					domiciliosEmpleoAval.setColonia(asentaEmpleoAval);
					domiciliosEmpleoAval.setCp(cpEmpleoAval);
					domiciliosEmpleoAval.setCatCiudades(new CatCiudades(cveCiudadEmpleoAval));
					domiciliosEmpleoAval.setCatEstados(new CatEstados(cveEstadoEmpleoAval));

			}
			guardar(domiciliosEmpleoAval);

			idTelefonoEmpleoAval = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosEmpleoAval = new Telefonos();
			telefonosEmpleoAval.setIdTelefono(idTelefonoEmpleoAval);
			telefonosEmpleoAval.setLada(laboralesAval.getLadaOficinaAval());
			telefonosEmpleoAval.setTelefono(laboralesAval.getOficinaNumeroAval());
			telefonosEmpleoAval.setExtension(laboralesAval.getOficinaExtAval());
			telefonosEmpleoAval.setCatTipoTelefonos(new CatTipoTelefonos(2L));
			guardar(telefonosEmpleoAval);
		}
		
		/////////////////////////////////////////////////
		
		
		Long idIef = getMaxID(InfEconomicaFisica.class, "idIef");
		InfEconomicaFisica infEconomicaFisica = new InfEconomicaFisica();
		infEconomicaFisica.setIdIef(idIef);
		//infEconomicaFisica.setDescripcionOrigenRecursos(cpEmpleo);
		//infEconomicaFisica.setDetalleOrigenOtros(cpEmpleo);
		infEconomicaFisica.setEfirma(economicos.getEfirma());
		infEconomicaFisica.setEgresoBienRaiz(economicos.getEgresoAlquilerHipoteca());
		infEconomicaFisica.setEgresoFijo(economicos.getEgresoMensualFijo());
		infEconomicaFisica.setIdOrigenRecursos(economicos.getIdOrigenRecursos());
		infEconomicaFisica.setIngresoBienRaiz(economicos.getVariable());
		infEconomicaFisica.setIngresoBienRaizConcepto(economicos.getConceptoVariable());
		infEconomicaFisica.setIngresoBruto(economicos.getBruto());
		infEconomicaFisica.setIngresoFijo(economicos.getNeto());
		infEconomicaFisica.setIngresoOtroConcepto(economicos.getConceptoOtrosIngresos());
		infEconomicaFisica.setOtroIngreso(economicos.getOtrosIngresos());
		infEconomicaFisica.setPatrimonio(economicos.getValorPatrimonio());
		infEconomicaFisica.setPatrimonioConcepto(economicos.getValorPatrimonioDescripcion());
		infEconomicaFisica.setVehiculoModelo(economicos.getVehiculoPropioDescripcion());
		infEconomicaFisica.setVehiculoSn(economicos.getVehiculoPropio());
		guardar(infEconomicaFisica);
		
		/////////////////////////////////////////////
		Long idIefAval = null;
		if(activarAval) {
			idIefAval = getMaxID(InfEconomicaFisica.class, "idIef");
			InfEconomicaFisica infEconomicaFisicaAval = new InfEconomicaFisica();
			infEconomicaFisicaAval.setIdIef(idIefAval);
			//infEconomicaFisica.setDescripcionOrigenRecursos(cpEmpleo);
			//infEconomicaFisica.setDetalleOrigenOtros(cpEmpleo);
			infEconomicaFisicaAval.setEfirma(economicosAval.getEfirmaAval());
			infEconomicaFisicaAval.setEgresoBienRaiz(economicosAval.getEgresoAlquilerHipotecaAval());
			infEconomicaFisicaAval.setEgresoFijo(economicosAval.getEgresoMensualFijoAval());
			infEconomicaFisicaAval.setIdOrigenRecursos(economicosAval.getIdOrigenRecursosAval());
			infEconomicaFisicaAval.setIngresoBienRaiz(economicosAval.getVariableAval());
			infEconomicaFisicaAval.setIngresoBienRaizConcepto(economicosAval.getConceptoVariableAval());
			infEconomicaFisicaAval.setIngresoBruto(economicosAval.getBrutoAval());
			infEconomicaFisicaAval.setIngresoFijo(economicosAval.getNetoAval());
			infEconomicaFisicaAval.setIngresoOtroConcepto(economicosAval.getConceptoOtrosIngresosAval());
			infEconomicaFisicaAval.setOtroIngreso(economicosAval.getOtrosIngresosAval());
			infEconomicaFisicaAval.setPatrimonio(economicosAval.getValorPatrimonioAval());
			infEconomicaFisicaAval.setPatrimonioConcepto(economicosAval.getValorPatrimonioDescripcionAval());
			infEconomicaFisicaAval.setVehiculoModelo(economicosAval.getVehiculoPropioDescripcionAval());
			infEconomicaFisicaAval.setVehiculoSn(economicosAval.getVehiculoPropioAval());
			guardar(infEconomicaFisicaAval);
		}
		/////////////////////////////////////////////
		
		Long idRefPersonalesUno = getMaxID(RefPersonales.class, "idRefPersonales");
		RefPersonales refPersonalesUno = new RefPersonales();
		refPersonalesUno.setIdRefPersonales(idRefPersonalesUno);
		refPersonalesUno.setAniosConocer(personalesUno.getAniosConocerloReferenciaUno());
		refPersonalesUno.setCatParentescos(new CatParentescos(personalesUno.getCveParentescoReferenciaUno()));
		refPersonalesUno.setMaterno(personalesUno.getMaternoReferenciaUno());
		refPersonalesUno.setNombre(personalesUno.getNombreReferenciaUno());
		refPersonalesUno.setPaterno(personalesUno.getPaternoReferenciaUno());
		guardar(refPersonalesUno);
		
		Long idTelefonoPersonalesUno = getMaxID(Telefonos.class, "idTelefono");
		Telefonos telefonosPersonalesUno = new Telefonos();
		telefonosPersonalesUno.setIdTelefono(idTelefonoPersonalesUno);
		telefonosPersonalesUno.setLada(personalesUno.getLadaReferenciaUno());
		telefonosPersonalesUno.setTelefono(personalesUno.getNumeroReferenciaUno());
		telefonosPersonalesUno.setExtension(personalesUno.getExtensionReferenciaUno());
		telefonosPersonalesUno.setCatTipoTelefonos(new CatTipoTelefonos(personalesUno.getCveTipoTelefonoReferenciaUno()));
		guardar(telefonosPersonalesUno);
		
		Long idRefPersonalesDos = getMaxID(RefPersonales.class, "idRefPersonales");
		RefPersonales refPersonalesDos = new RefPersonales();
		refPersonalesDos.setIdRefPersonales(idRefPersonalesDos);
		refPersonalesDos.setAniosConocer(personalesDos.getAniosConocerloReferenciaDos());
		refPersonalesDos.setCatParentescos(new CatParentescos(personalesDos.getCveParentescoReferenciaDos()));
		refPersonalesDos.setMaterno(personalesDos.getMaternoReferenciaDos());
		refPersonalesDos.setNombre(personalesDos.getNombreReferenciaDos());
		refPersonalesDos.setPaterno(personalesDos.getPaternoReferenciaDos());
		guardar(refPersonalesDos);
		
		Long idTelefonoPersonalesDos = getMaxID(Telefonos.class, "idTelefono");
		Telefonos telefonosPersonalesDos = new Telefonos();
		telefonosPersonalesDos.setIdTelefono(idTelefonoPersonalesDos);
		telefonosPersonalesDos.setLada(personalesDos.getLadaReferenciaDos());
		telefonosPersonalesDos.setTelefono(personalesDos.getNumeroReferenciaDos());
		telefonosPersonalesDos.setExtension(personalesDos.getExtensionReferenciaDos());
		telefonosPersonalesDos.setCatTipoTelefonos(new CatTipoTelefonos(personalesDos.getCveTipoTelefonoReferenciaDos()));
		guardar(telefonosPersonalesDos);
		
		Long idRefPersonalesParentesco = null;
		if(activarAval) {
			idRefPersonalesParentesco = getMaxID(RefPersonales.class, "idRefPersonales");
			RefPersonales refPersonalesParentesco = new RefPersonales();
			refPersonalesParentesco.setIdRefPersonales(idRefPersonalesParentesco);
			refPersonalesParentesco.setAniosConocer(null);
			refPersonalesParentesco.setCatParentescos(new CatParentescos(generalesAval.getCveParentescoAval()));
			refPersonalesParentesco.setMaterno(generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
			refPersonalesParentesco.setNombre(generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
			refPersonalesParentesco.setPaterno(generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
			guardar(refPersonalesParentesco);
		}
		
		
		
		CatTarifas catTarifas = new CatTarifas();
		catTarifas.setAntiguedad(2099L);
		catTarifas.setCatTipoAutoTarifa(new CatTipoAutoTarifa(1L));
		catTarifas.setCatTipoPersonaTarifa(new CatTipoPersonaTarifa(1L));
		//catTarifas.setCveTarifa(idCondicion);
		catTarifas.setFechaFinVigencia(Parser.mkDate("01/01/2000"));
		catTarifas.setFechaInicioVigencia(Parser.mkDate("01/01/2000"));
		catTarifas.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(1L));
		catTarifas.setFmatfTCatEstatusTarifa(new FmatfTCatEstatusTarifa(1L));
		catTarifas.setFmatFtCatTipoPolizaTarifa(new FmatFtCatTipoPolizaTarifa(1L,"Plan Anual","S","N","N"));
		catTarifas.setNombre("TARIFA_LD_AUTO_"+generales.getLd()+"_"+idProsOper);
		guardar(catTarifas);
		
		CondicionesTarifa condicionesTarifa = new CondicionesTarifa();
		condicionesTarifa.setCatTarifas(catTarifas);
		condicionesTarifa.setCatTasas(new CatTasas(1L));
		condicionesTarifa.setComisionApertura(0.0);
		condicionesTarifa.setComisionPrescriptor(0.0);
		condicionesTarifa.setComisionUDI(0.0);
		condicionesTarifa.setEnganche(0.0);
		//condicionesTarifa.setIdCondicion(idCotizacion);
		condicionesTarifa.setPlazoFinal(12L);
		condicionesTarifa.setPlazoInicial(84L);
		condicionesTarifa.setSobreTasa(0.0);
		condicionesTarifa.setTasaBase(generales.getTarifa());
		guardar(condicionesTarifa);
		
		
		///////COTIZACION
		Long idCotizacion = null;
		idCotizacion = getMaxID(Cotizaciones.class, "idCotizacion");
		Cotizaciones cotizaciones = new Cotizaciones();
		
		cotizaciones.setCat(generales.getCatOrigen());
		//cotizaciones.setCatBancos(null);
		cotizaciones.setCatIva(new CatIva(3L));
		//cotizaciones.setCatTiposContrato(null);
		//cotizaciones.setCatTiposCuenta(null);
		cotizaciones.setCatTiposMoneda(new CatTiposMoneda(1L));
		//cotizaciones.setComisionInteresTotal(null);
		//cotizaciones.setComisionIvaTotal(null);
		
//		Long idCondicion = null;
//		List<CondicionesTarifa> condicionesTarifaList = (List<CondicionesTarifa>)findByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? ",generales.getCveTarifa());
//		if(!condicionesTarifaList.isEmpty()) {
//			for (CondicionesTarifa element : condicionesTarifaList) {
//				idCondicion = element.getIdCondicion();
//			}
//		}
		
		

		
		cotizaciones.setCondicionesTarifa(condicionesTarifa);
		//cotizaciones.setDomiciliado(curp);
		//cotizaciones.setEjecutivoC(curp);
		cotizaciones.setEnganche(0.0);
		cotizaciones.setFechaFin(new Date());
		cotizaciones.setFechaInicio(new Date());
		//cotizaciones.setFechaInicioCarencia(null);
		cotizaciones.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
		cotizaciones.setIdCotizacion(idCotizacion);
		cotizaciones.setMensualidad(generales.getMensualidadOrigen());
		cotizaciones.setNumCuenta("");
		//cotizaciones.setOriginalComisionInteres(null);
		//cotizaciones.setOriginalComisionIva(null);
		cotizaciones.setPlazo(generales.getPlazoNuevo());
		//cotizaciones.setPlazoCarencia(idCotizacion);
		//cotizaciones.setRegionalCi(curp);
		//cotizaciones.setResidenciaMovtosCotizacions(null);
		//cotizaciones.setSucursalCi(curp);
		//cotizaciones.setTipoCotizacion(curp);
		//cotizaciones.setTitularCuenta(curp);
		cotizaciones.setValorVehiculo(generales.getValorVehiculo());
		//cotizaciones.setVariantesConfianzas(null);
		//cotizaciones.setVariantesExtras(null);
		cotizaciones.setVendedor("X");
		guardar(cotizaciones);
		
		ResidenciaMovtosCotizacion residenciaMovtosCotizacion = new ResidenciaMovtosCotizacion();
		residenciaMovtosCotizacion.setMonto(generales.getImporteFinanciarNuevo());
		residenciaMovtosCotizacion.setCatFormaLiquidacion(new CatFormaLiquidacion(1L));
		residenciaMovtosCotizacion.setId(new ResidenciaMovtosCotizacionId(new CatOpcionesAccesorios(1L),new Cotizaciones(idCotizacion)));
		guardar(residenciaMovtosCotizacion);
		
		CatProveedores catProveedores =  (CatProveedores) findUniqueByProperties(CatProveedores.class, "idProveedor = ? ", 2796L);
		RelPagoProveedor relPagoProveedor = new RelPagoProveedor();
		relPagoProveedor.setId(new RelPagoProveedorId());
		relPagoProveedor.getId().setCatProveedores(catProveedores);
		relPagoProveedor.getId().setResidenciaMovtosCotizacion(residenciaMovtosCotizacion);
		guardar(relPagoProveedor);
		
		Prospecto prospectoProsFisico = new Prospecto();
		prospectoProsFisico.setId(new ProspectoId());
		prospectoProsFisico.getId().setCatPersonas(new CatPersonas(1L));
		prospectoProsFisico.getId().setCatAccesorios(new CatAccesorios(4L));
		prospectoProsFisico.getId().setIdPersona(idPersona);
		prospectoProsFisico.getId().setIdAccesorio(idProsFisico);
		prospectoProsFisico.getId().setCatRoles(new CatRoles(1L));
		prospectoProsFisico.setStatusActivo("S");
		prospectoProsFisico.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoProsFisico);
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoProsFisicoAval = new Prospecto();
			prospectoProsFisicoAval.setId(new ProspectoId());
			prospectoProsFisicoAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoProsFisicoAval.getId().setCatAccesorios(new CatAccesorios(4L));
			prospectoProsFisicoAval.getId().setIdPersona(idPersonaAval);
			prospectoProsFisicoAval.getId().setIdAccesorio(idProsFisicoAval);
			prospectoProsFisicoAval.getId().setCatRoles(new CatRoles(2L));
			prospectoProsFisicoAval.setStatusActivo("S");
			prospectoProsFisicoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoProsFisicoAval);
		}
		////////////////////////////////
		
		Prospecto prospectoDomicilio = new Prospecto();
		prospectoDomicilio.setId(new ProspectoId());
		prospectoDomicilio.getId().setCatPersonas(new CatPersonas(1L));
		prospectoDomicilio.getId().setCatAccesorios(new CatAccesorios(1L));
		prospectoDomicilio.getId().setIdPersona(idPersona);
		prospectoDomicilio.getId().setIdAccesorio(idDomicilio);
		prospectoDomicilio.getId().setCatRoles(new CatRoles(1L));
		prospectoDomicilio.setStatusActivo("S");
		prospectoDomicilio.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoDomicilio);	
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoDomicilioAval = new Prospecto();
			prospectoDomicilioAval.setId(new ProspectoId());
			prospectoDomicilioAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoDomicilioAval.getId().setCatAccesorios(new CatAccesorios(1L));
			prospectoDomicilioAval.getId().setIdPersona(idPersonaAval);
			prospectoDomicilioAval.getId().setIdAccesorio(idDomicilioAval);
			prospectoDomicilioAval.getId().setCatRoles(new CatRoles(2L));
			prospectoDomicilioAval.setStatusActivo("S");
			prospectoDomicilioAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDomicilioAval);
		}
		////////////////////////////////
		
		Prospecto prospectoTelefono = new Prospecto();
		prospectoTelefono.setId(new ProspectoId());
		prospectoTelefono.getId().setCatPersonas(new CatPersonas(1L));
		prospectoTelefono.getId().setCatAccesorios(new CatAccesorios(2L));
		prospectoTelefono.getId().setIdPersona(idPersona);
		prospectoTelefono.getId().setIdAccesorio(idTelefono);
		prospectoTelefono.getId().setCatRoles(new CatRoles(1L));
		prospectoTelefono.setStatusActivo("S");
		prospectoTelefono.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoTelefono);
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoTelefonoAval = new Prospecto();
			prospectoTelefonoAval.setId(new ProspectoId());
			prospectoTelefonoAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoTelefonoAval.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoAval.getId().setIdPersona(idPersonaAval);
			prospectoTelefonoAval.getId().setIdAccesorio(idTelefonoAval);
			prospectoTelefonoAval.getId().setCatRoles(new CatRoles(2L));
			prospectoTelefonoAval.setStatusActivo("S");
			prospectoTelefonoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoAval);
		}
		//////////////////////////////// VEHICULO Y COTIZACION
		
		//if(fmatFTCatModeloBroker != null) {
			Prospecto prospectoVehiculo = new Prospecto();
			prospectoVehiculo.setId(new ProspectoId());
			prospectoVehiculo.getId().setCatPersonas(new CatPersonas(1L));
			prospectoVehiculo.getId().setCatAccesorios(new CatAccesorios(14L));
			prospectoVehiculo.getId().setIdPersona(idPersona);
			prospectoVehiculo.getId().setIdAccesorio(idVehiculo);
			prospectoVehiculo.getId().setCatRoles(new CatRoles(1L));
			prospectoVehiculo.setStatusActivo("S");
			prospectoVehiculo.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoVehiculo);
		//}	
		
		Prospecto prospectoCotizacion = new Prospecto();
		prospectoCotizacion.setId(new ProspectoId());
		prospectoCotizacion.getId().setCatPersonas(new CatPersonas(1L));
		prospectoCotizacion.getId().setCatAccesorios(new CatAccesorios(8L));
		prospectoCotizacion.getId().setIdPersona(idVehiculo);
		prospectoCotizacion.getId().setIdAccesorio(idCotizacion);
		prospectoCotizacion.getId().setCatRoles(new CatRoles(8L));
		prospectoCotizacion.setStatusActivo("S");
		prospectoCotizacion.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoCotizacion);
		
		Prospecto prospectoEmpleos = new Prospecto();
		prospectoEmpleos.setId(new ProspectoId());
		prospectoEmpleos.getId().setCatPersonas(new CatPersonas(1L));
		prospectoEmpleos.getId().setCatAccesorios(new CatAccesorios(3L));
		prospectoEmpleos.getId().setIdPersona(idPersona);
		prospectoEmpleos.getId().setIdAccesorio(idEmpleo);
		prospectoEmpleos.getId().setCatRoles(new CatRoles(1L));
		prospectoEmpleos.setStatusActivo("S");
		prospectoEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoEmpleos);
		
		Prospecto prospectoDomicilioEmpleos = new Prospecto();
		prospectoDomicilioEmpleos.setId(new ProspectoId());
		prospectoDomicilioEmpleos.getId().setCatPersonas(new CatPersonas(2L));
		prospectoDomicilioEmpleos.getId().setCatAccesorios(new CatAccesorios(1L));
		prospectoDomicilioEmpleos.getId().setIdPersona(idEmpleo);
		prospectoDomicilioEmpleos.getId().setIdAccesorio(idDomicilioEmpleo);
		prospectoDomicilioEmpleos.getId().setCatRoles(new CatRoles(6L));
		prospectoDomicilioEmpleos.setStatusActivo("S");
		prospectoDomicilioEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoDomicilioEmpleos);				
		
		Prospecto prospectoTelefonoEmpleos = new Prospecto();
		prospectoTelefonoEmpleos.setId(new ProspectoId());
		prospectoTelefonoEmpleos.getId().setCatPersonas(new CatPersonas(2L));
		prospectoTelefonoEmpleos.getId().setCatAccesorios(new CatAccesorios(2L));
		prospectoTelefonoEmpleos.getId().setIdPersona(idEmpleo);
		prospectoTelefonoEmpleos.getId().setIdAccesorio(idTelefonoEmpleo);
		prospectoTelefonoEmpleos.getId().setCatRoles(new CatRoles(6L));
		prospectoTelefonoEmpleos.setStatusActivo("S");
		prospectoTelefonoEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoTelefonoEmpleos);
		
		////////////////////////////////
		if(activarAval) {
			Prospecto prospectoEmpleosAval = new Prospecto();
			prospectoEmpleosAval.setId(new ProspectoId());
			prospectoEmpleosAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(3L));
			prospectoEmpleosAval.getId().setIdPersona(idPersonaAval);
			prospectoEmpleosAval.getId().setIdAccesorio(idEmpleoAval);
			prospectoEmpleosAval.getId().setCatRoles(new CatRoles(2L));
			prospectoEmpleosAval.setStatusActivo("S");
			prospectoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoEmpleosAval);
			
			Prospecto prospectoDomicilioEmpleosAval = new Prospecto();
			prospectoDomicilioEmpleosAval.setId(new ProspectoId());
			prospectoDomicilioEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
			prospectoDomicilioEmpleosAval.getId().setCatAccesorios(new CatAccesorios(1L));
			prospectoDomicilioEmpleosAval.getId().setIdPersona(idEmpleoAval);
			prospectoDomicilioEmpleosAval.getId().setIdAccesorio(idDomicilioEmpleoAval);
			prospectoDomicilioEmpleosAval.getId().setCatRoles(new CatRoles(6L));
			prospectoDomicilioEmpleosAval.setStatusActivo("S");
			prospectoDomicilioEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDomicilioEmpleosAval);				
			
			Prospecto prospectoTelefonoEmpleosAval = new Prospecto();
			prospectoTelefonoEmpleosAval.setId(new ProspectoId());
			prospectoTelefonoEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
			prospectoTelefonoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoEmpleosAval.getId().setIdPersona(idEmpleoAval);
			prospectoTelefonoEmpleosAval.getId().setIdAccesorio(idTelefonoEmpleoAval);
			prospectoTelefonoEmpleosAval.getId().setCatRoles(new CatRoles(6L));
			prospectoTelefonoEmpleosAval.setStatusActivo("S");
			prospectoTelefonoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoEmpleosAval);
		}
		////////////////////////////////
		
		Prospecto prospectoEconomica = new Prospecto();
		prospectoEconomica.setId(new ProspectoId());
		prospectoEconomica.getId().setCatPersonas(new CatPersonas(1L));
		prospectoEconomica.getId().setCatAccesorios(new CatAccesorios(6L));
		prospectoEconomica.getId().setIdPersona(idPersona);
		prospectoEconomica.getId().setIdAccesorio(idIef);
		prospectoEconomica.getId().setCatRoles(new CatRoles(1L));
		prospectoEconomica.setStatusActivo("S");
		prospectoEconomica.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoEconomica);
		
		////////////////////////////////
		if(activarAval){
			Prospecto prospectoEconomicaAval = new Prospecto();
			prospectoEconomicaAval.setId(new ProspectoId());
			prospectoEconomicaAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoEconomicaAval.getId().setCatAccesorios(new CatAccesorios(6L));
			prospectoEconomicaAval.getId().setIdPersona(idPersonaAval);
			prospectoEconomicaAval.getId().setIdAccesorio(idIefAval);
			prospectoEconomicaAval.getId().setCatRoles(new CatRoles(2L));
			prospectoEconomicaAval.setStatusActivo("S");
			prospectoEconomicaAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoEconomicaAval);
		}
		////////////////////////////////
		
		Prospecto prospectoPersonalesUno = new Prospecto();
		prospectoPersonalesUno.setId(new ProspectoId());
		prospectoPersonalesUno.getId().setCatPersonas(new CatPersonas(1L));
		prospectoPersonalesUno.getId().setCatAccesorios(new CatAccesorios(17L));
		prospectoPersonalesUno.getId().setIdPersona(idPersona);
		prospectoPersonalesUno.getId().setIdAccesorio(idRefPersonalesUno);
		prospectoPersonalesUno.getId().setCatRoles(new CatRoles(1L));
		prospectoPersonalesUno.setStatusActivo("S");
		prospectoPersonalesUno.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoPersonalesUno);
		
		Prospecto prospectoTelefonoPersonalesUno = new Prospecto();
		prospectoTelefonoPersonalesUno.setId(new ProspectoId());
		prospectoTelefonoPersonalesUno.getId().setCatPersonas(new CatPersonas(1L));
		prospectoTelefonoPersonalesUno.getId().setCatAccesorios(new CatAccesorios(2L));
		prospectoTelefonoPersonalesUno.getId().setIdPersona(idRefPersonalesUno);
		prospectoTelefonoPersonalesUno.getId().setIdAccesorio(idTelefonoPersonalesUno);
		prospectoTelefonoPersonalesUno.getId().setCatRoles(new CatRoles(9L));
		prospectoTelefonoPersonalesUno.setStatusActivo("S");
		prospectoTelefonoPersonalesUno.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoTelefonoPersonalesUno);
		
		Prospecto prospectoPersonalesDos = new Prospecto();
		prospectoPersonalesDos.setId(new ProspectoId());
		prospectoPersonalesDos.getId().setCatPersonas(new CatPersonas(1L));
		prospectoPersonalesDos.getId().setCatAccesorios(new CatAccesorios(17L));
		prospectoPersonalesDos.getId().setIdPersona(idPersona);
		prospectoPersonalesDos.getId().setIdAccesorio(idRefPersonalesDos);
		prospectoPersonalesDos.getId().setCatRoles(new CatRoles(1L));
		prospectoPersonalesDos.setStatusActivo("S");
		prospectoPersonalesDos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoPersonalesDos);
		
		Prospecto prospectoTelefonoPersonalesDos = new Prospecto();
		prospectoTelefonoPersonalesDos.setId(new ProspectoId());
		prospectoTelefonoPersonalesDos.getId().setCatPersonas(new CatPersonas(1L));
		prospectoTelefonoPersonalesDos.getId().setCatAccesorios(new CatAccesorios(2L));
		prospectoTelefonoPersonalesDos.getId().setIdPersona(idRefPersonalesDos);
		prospectoTelefonoPersonalesDos.getId().setIdAccesorio(idTelefonoPersonalesDos);
		prospectoTelefonoPersonalesDos.getId().setCatRoles(new CatRoles(9L));
		prospectoTelefonoPersonalesDos.setStatusActivo("S");
		prospectoTelefonoPersonalesDos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoTelefonoPersonalesDos);
		
		Prospecto prospectoDocumentos = new Prospecto();
		prospectoDocumentos.setId(new ProspectoId());
		prospectoDocumentos.getId().setCatPersonas(new CatPersonas(1L));
		prospectoDocumentos.getId().setCatAccesorios(new CatAccesorios(10L));
		prospectoDocumentos.getId().setIdPersona(idPersona);
		prospectoDocumentos.getId().setIdAccesorio(documentos.getIdDocumento());
		prospectoDocumentos.getId().setCatRoles(new CatRoles(1L));
		prospectoDocumentos.setStatusActivo("S");
		prospectoDocumentos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(prospectoDocumentos);
		
		if(activarAval){
			Prospecto prospectoDocumentosAval = new Prospecto();
			prospectoDocumentosAval.setId(new ProspectoId());
			prospectoDocumentosAval.getId().setCatPersonas(new CatPersonas(1L));
			prospectoDocumentosAval.getId().setCatAccesorios(new CatAccesorios(10L));
			prospectoDocumentosAval.getId().setIdPersona(idPersonaAval);
			prospectoDocumentosAval.getId().setIdAccesorio(documentosAval.getIdDocumentoAval());
			prospectoDocumentosAval.getId().setCatRoles(new CatRoles(2L));
			prospectoDocumentosAval.setStatusActivo("S");
			prospectoDocumentosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDocumentosAval);
		}
		
		if(activarAval) {
			Prospecto prospectoParentesco = new Prospecto();
			prospectoParentesco.setId(new ProspectoId());
			prospectoParentesco.getId().setCatPersonas(new CatPersonas(1L));
			prospectoParentesco.getId().setCatAccesorios(new CatAccesorios(17L));
			prospectoParentesco.getId().setIdPersona(idPersonaAval);
			prospectoParentesco.getId().setIdAccesorio(idRefPersonalesParentesco);
			prospectoParentesco.getId().setCatRoles(new CatRoles(2L));
			prospectoParentesco.setStatusActivo("S");
			prospectoParentesco.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoParentesco);
		}
		
		if(activarExtranjero) {
			FmatfTSoliciExtranjero fmatfTSoliciExtranjero = new FmatfTSoliciExtranjero();
			
			fmatfTSoliciExtranjero.setAniosResidencia(extranjero.getAniosResidenciaExtranjero());
			fmatfTSoliciExtranjero.setFechaVencimiFormaMig(extranjero.getFechaVencimiFormaMig());
			fmatfTSoliciExtranjero.setFechaVencimiPasap(extranjero.getFechaVencimiPasap());
			fmatfTSoliciExtranjero.setFmatfTDocumentoMigratorio(new FmatfTDocumentoMigratorio(extranjero.getIdDocumentoMigratorio()));
			fmatfTSoliciExtranjero.setFmatfTTipoResidenciaExtran(new FmatfTTipoResidenciaExtran());
			fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().setIdTipoResidencia(extranjero.getIdTipoResidencia());
			fmatfTSoliciExtranjero.setNumeroDocumMigratorio(extranjero.getNumeroDocumMigratorio());
			fmatfTSoliciExtranjero.setNumIdentFiscal(extranjero.getNumIdentFiscal());
			fmatfTSoliciExtranjero.setNumPasaporte(extranjero.getNumPasaporte());
			fmatfTSoliciExtranjero.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			
			CatNacionalidades catNacionalidadesExtran = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", extranjero.getCveNacionalidadExtranjero());
			
			fmatfTSoliciExtranjero.setPaisQueAsigna(new CatNacionalidades(catNacionalidadesExtran.getCveNacionalidad()));
			fmatfTSoliciExtranjero.setResidenciaEnPais(extranjero.getResidenciaEnPais());	
			fmatfTSoliciExtranjero.setEstadoExtranjero(extranjero.getEstadoExtranjero());
			fmatfTSoliciExtranjero.setFisicas(new Fisicas(idPersona));
			fmatfTSoliciExtranjero.setTipo_pep("TITULAR");
			guardar(fmatfTSoliciExtranjero);
		}
		
		FmatFtLdAutoControl fmatFtLdAutoControl = (FmatFtLdAutoControl) findUniqueByProperties(FmatFtLdAutoControl.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		if(fmatFtLdAutoControl != null) {

			fmatFtLdAutoControl.setFecha(new Date());
			fmatFtLdAutoControl.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatFtLdAutoControl.setLdVinculado(generales.getLd());
			
			fmatFtLdAutoControl.setAseguradoraAutoOrigen(generales.getAseguradoraAuto());
			fmatFtLdAutoControl.setAseguradoraVidaOrigen("");
			fmatFtLdAutoControl.setSeguroAutoOrigen(Parser.round2(generales.getSeguroAuto()));
			fmatFtLdAutoControl.setSeguroVidaOrigen(Parser.round2(generales.getSeguroVida()));
			fmatFtLdAutoControl.setPlazoOriginal(generales.getPlazoOriginal());
			fmatFtLdAutoControl.setImporteFinanciarOrigen(Parser.round2(generales.getImporteFinanciarOriginal()));
			fmatFtLdAutoControl.setFechaFirma(Parser.mkDate(generales.getFechaFirma()));
			fmatFtLdAutoControl.setProducto(2L);
			guardar(fmatFtLdAutoControl);
		}else {
			
			FmatFtLdAutoControl fmatFtLdAutoControlNuevo = new FmatFtLdAutoControl();
			fmatFtLdAutoControlNuevo.setFecha(new Date());
			fmatFtLdAutoControlNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatFtLdAutoControlNuevo.setLdVinculado(generales.getLd());
			
			fmatFtLdAutoControlNuevo.setAseguradoraAutoOrigen(generales.getAseguradoraAuto());
			fmatFtLdAutoControlNuevo.setAseguradoraVidaOrigen("");
			fmatFtLdAutoControlNuevo.setSeguroAutoOrigen(Parser.round2(generales.getSeguroAuto()));
			fmatFtLdAutoControlNuevo.setSeguroVidaOrigen(Parser.round2(generales.getSeguroVida()));
			fmatFtLdAutoControlNuevo.setPlazoOriginal(generales.getPlazoOriginal());
			fmatFtLdAutoControlNuevo.setImporteFinanciarOrigen(Parser.round2(generales.getImporteFinanciarOriginal()));
			fmatFtLdAutoControlNuevo.setFechaFirma(Parser.mkDate(generales.getFechaFirma()));
			fmatFtLdAutoControlNuevo.setProducto(2L);
			guardar(fmatFtLdAutoControlNuevo);
		}		
		System.out.println("LD: "+generales.getLd());
		
		respuestaArray[0] = idProsOper.toString();
		respuestaArray[1] = faltantesDatosGenerales;
		respuestaArray[2] = faltantesDatosLaborales;
		respuestaArray[3] = faltantesDatosEconomicos;
		respuestaArray[4] = faltantesDatosPersonalesUno;
		respuestaArray[5] = faltantesDatosPersonalesDos;
		respuestaArray[6] = faltantesDatosDocumentos;
		respuestaArray[7] = faltantesDatosVehiculo;
		respuestaArray[8] = faltantesDatosExtranjero;
		respuestaArray[9] = faltantesDatosGeneralesAval;
		respuestaArray[10] = faltantesDatosLaboralesAval;
		respuestaArray[11]= faltantesDatosEconomicosAval;
		respuestaArray[12]= faltantesDatosDocumentosAval;
		respuestaArray[13] = "se guardo la solictud "+idProsOper;
		
		return respuestaArray;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al guardarSolicitudLdAutoFisicas");
		}
}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.consultas.AperturaConsultaService#consultarSolicitudes(finanmadrid.beans.autorizaciones.SolicitudBean, finanmadrid.beans.autorizaciones.PrescriptorBean, finanmadrid.beans.autorizaciones.ClienteBean, java.lang.Long)
	 */
	@Override
    public List<SqlAperturaConsulta> consultarSolicitudes ( final SolicitudBean solicitudBean, final PrescriptorBean prescriptorBean, final ClienteBean clienteBean, final Long idUsuario, final boolean restringeOficina, int currentIndex, Integer pageSize) throws FinanMadridException {
		log.debug("Consultando solicitudes...");
		try {
			UsuarioNivelCriteriaFilter filter = new UsuarioNivelCriteriaFilter(idUsuario);
			filter.setUniqueOperation(UniqueOperation.single());
			DatosPerNiveles nivelesUsuario = (DatosPerNiveles) filterService.getUniqueResultByCriteriaFilter(filter);
			 
			ConsultaSolicitudesAperturaSqlFilter sqlfilter = new ConsultaSolicitudesAperturaSqlFilter(solicitudBean, prescriptorBean, clienteBean, nivelesUsuario,restringeOficina);
			sqlfilter.setSort("po.fecha_entrada", SortDirection.DESCENDENTE);
			List<SqlAperturaConsulta> solicitudesList = (List<SqlAperturaConsulta>) filterService.findBySqlFilter(sqlfilter, currentIndex, pageSize);
            return solicitudesList;
        } catch (Exception e) { 
        	throw new FinanMadridException(e,"error.general","Al consultar solicitudes.");
        }
    }
	
	
	 public Integer contarConsultaSolicitudes ( final SolicitudBean solicitudBean, final PrescriptorBean prescriptorBean, final ClienteBean clienteBean, final Long idUsuario, final boolean restringeOficina) throws FinanMadridException {
			log.debug("Consultando solicitudes...");
			try {
				UsuarioNivelCriteriaFilter filter = new UsuarioNivelCriteriaFilter(idUsuario);
				filter.setUniqueOperation(UniqueOperation.single());
				DatosPerNiveles nivelesUsuario = (DatosPerNiveles) filterService.getUniqueResultByCriteriaFilter(filter);
				 
				ConsultaSolicitudesAperturaSqlFilter sqlfilter = new ConsultaSolicitudesAperturaSqlFilter(solicitudBean, prescriptorBean, clienteBean, nivelesUsuario,restringeOficina);
				sqlfilter.setUniqueOperation(UniqueOperation.count());
				Integer registros = ((BigDecimal) filterService.getUniqueResultBySqlFilter(sqlfilter)).intValue();
				
	            return registros;
	        } catch (Exception e) { 
	        	throw new FinanMadridException(e,"error.general","Al contar solicitudes.");
	        }
	    }
    
	/*
	 *  (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.consultas.AperturaConsultaService#guardarProveedorVehiculo(java.lang.Long, java.lang.Long)
	 */
	public void guardarProveedorVehiculo(Long idProsOper, Long idProveedor) throws FinanMadridException {		
			log.debug("Cargando guardarProveedorVehiculo...");
			try {
				
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
				CatProveedores catProveedores = (CatProveedores) findUniqueByProperties(CatProveedores.class, "idProveedor = ? ", idProveedor);
				
				ResidenciaMovtosCotizacion residenciaMovtosCotizacionAuto = (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class
						, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(),AccesoriosFinanciados.AUTO.getIdAcc());
				ResidenciaMovtosCotizacion residenciaMovtosCotizacionAccesorios = (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class
						, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(),AccesoriosFinanciados.ACCESORIOS.getIdAcc());
				ResidenciaMovtosCotizacion residenciaMovtosCotizacionGarantia = (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class,
						"id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(),AccesoriosFinanciados.GARANTIA_EXTENDIDA.getIdAcc());
				Long idAccesorioFinanciadoMemoria = null;
				List<RelPagoProveedor> relPagoProveedor = (List<RelPagoProveedor>) findByProperties(RelPagoProveedor.class, "id.residenciaMovtosCotizacion.id.cotizaciones.idCotizacion = ? "
						+ "and id.residenciaMovtosCotizacion.id.catOpcionesAccesorios.idOpcionAccesorio in ("+AccesoriosFinanciados.AUTO.getIdAcc()+","+AccesoriosFinanciados.ACCESORIOS.getIdAcc()+","+AccesoriosFinanciados.GARANTIA_EXTENDIDA.getIdAcc()+") ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				if(!relPagoProveedor.isEmpty()) {
					for (RelPagoProveedor element : relPagoProveedor) {
						if(element!= null){
							idAccesorioFinanciadoMemoria = element.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado();
							eliminar(element);
							RelPagoProveedor relPagoProveedorNuevo = new RelPagoProveedor();
							relPagoProveedorNuevo.setId(new RelPagoProveedorId());
							relPagoProveedorNuevo.getId().setCatProveedores(catProveedores);
							if(AccesoriosFinanciados.AUTO.getIdAcc().equals(idAccesorioFinanciadoMemoria) ) {
								relPagoProveedorNuevo.getId().setResidenciaMovtosCotizacion(residenciaMovtosCotizacionAuto);
							}else if(AccesoriosFinanciados.ACCESORIOS.getIdAcc().equals(idAccesorioFinanciadoMemoria)) {
								relPagoProveedorNuevo.getId().setResidenciaMovtosCotizacion(residenciaMovtosCotizacionAccesorios);
							}else if(AccesoriosFinanciados.GARANTIA_EXTENDIDA.getIdAcc().equals(idAccesorioFinanciadoMemoria)) {
								relPagoProveedorNuevo.getId().setResidenciaMovtosCotizacion(residenciaMovtosCotizacionGarantia);
							}
							guardar(relPagoProveedorNuevo);
						}
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarProveedorVehiculo");
			}
	    		
	    }

		public void guardarSituacionVivienda(Long idProsOper, Long comboSituacionVivienda, Long idRol) throws FinanMadridException {		
			log.debug("Cargando guardarSituacionVivienda...");
			try {
				  Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = "+idRol+" and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", idProsOper);
				  if(prospecto!=null){
					  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
					  prospectosFisicos.setCatSituacionVivienda(new CatSituacionVivienda(comboSituacionVivienda));
					  guardar(prospectosFisicos);
				  }
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarSituacionVivienda");
			}
    		
		}
	
		public void guardarAntiguedadViviendaTitular(Long idProsOper, Long AntiguedadViviendaAnios, Long antiguedadViviendaMeses) throws FinanMadridException {		
			log.debug("Cargando guardarAntiguedadVivienda...");
			try {
				VwProspectosDomicilio vwProspectosDomicilio = (VwProspectosDomicilio) findUniqueByProperties(VwProspectosDomicilio.class, "id.prospectoOperaciones.idProsOper = ? ", idProsOper);
				  if(vwProspectosDomicilio!=null){
					  Domicilios domicilios = (Domicilios) findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", vwProspectosDomicilio.getId().getDomicilios().getIdDomicilio());
					  domicilios.setAniosResidencia(AntiguedadViviendaAnios);
					  domicilios.setMesesResidencia(antiguedadViviendaMeses);
					  guardar(domicilios);
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarAntiguedadVivienda");
			}
    		
		}
		
		
		public void guardarAntiguedadViviendaAval(Long idProsOper, Long AntiguedadViviendaAniosAval, Long antiguedadViviendaMesesAval) throws FinanMadridException {		
			log.debug("Cargando guardarAntiguedadViviendaAval...");
			try {
				List<Prospecto> prospectoDomiciAvalList = (List<Prospecto>)findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S'  ",idProsOper);
				if(!prospectoDomiciAvalList.isEmpty()) {
					for (Prospecto element : prospectoDomiciAvalList) {
						  Domicilios domicilios = (Domicilios) findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", element.getId().getIdAccesorio());
						  domicilios.setAniosResidencia(AntiguedadViviendaAniosAval);
						  domicilios.setMesesResidencia(antiguedadViviendaMesesAval);
						  guardar(domicilios);
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarAntiguedadViviendaAval");
			}
    	}
		
		public void guardarRegimenFiscalFisicas(Long idProsOper, Long comboRegimenFiscal) throws FinanMadridException {		
			log.debug("Cargando guardarRegimenFiscalFisicas...");
			try {
				
				  Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' ", idProsOper);
				  if(prospecto!=null){
					  Empleos empleos = (Empleos) findUniqueByProperties(Empleos.class, "idEmpleo = ? ", prospecto.getId().getIdAccesorio());
					  empleos.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(comboRegimenFiscal));
					  
						if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Arrendamiento).equals(comboRegimenFiscal)
								|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(comboRegimenFiscal)
								|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Coordinados).equals(comboRegimenFiscal)
								|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(comboRegimenFiscal)){
							empleos.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));

						}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Demas_ingresos).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(comboRegimenFiscal) || 
								new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(comboRegimenFiscal) || 
								new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(comboRegimenFiscal)){
							empleos.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));

						}
					  guardar(empleos);
				  }
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarRegimenFiscalFisicas");
			}
    	}
	
	
		public void guardarRegimenFiscalMorales(Long idProsOper, Long comboRegimenFiscal) throws FinanMadridException {		
			log.debug("Cargando guardarRegimenFiscalFisicas...");
			try {
				  Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' ", idProsOper);
				  if(prospecto!=null){
					  InfJuridica infJuridica = (InfJuridica) findUniqueByProperties(InfJuridica.class, "idInfJuridica = ? ", prospecto.getId().getIdAccesorio());
					  infJuridica.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(comboRegimenFiscal));
					  
					  if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Arrendamiento).equals(comboRegimenFiscal)
								|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(comboRegimenFiscal)
								|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Coordinados).equals(comboRegimenFiscal)
								|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(comboRegimenFiscal)){
							infJuridica.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));

						}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Demas_ingresos).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(comboRegimenFiscal) || 
								new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(comboRegimenFiscal) || 
								new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(comboRegimenFiscal) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(comboRegimenFiscal)){
							infJuridica.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));

						}
					  guardar(infJuridica);
				  }
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarRegimenFiscalFisicas");
			}
    	}
		
		
		public void guardarRazonSocialCorta(Long idProsOper, String nombreCorto) throws FinanMadridException {		
			log.debug("Cargando guardarRazonSocialCorta...");
			try {
				  Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' ", idProsOper);
				  if(prospecto!=null){
					  InfJuridica infJuridica = (InfJuridica) findUniqueByProperties(InfJuridica.class, "idInfJuridica = ? ", prospecto.getId().getIdAccesorio());
					  infJuridica.setRazonSocialCorta(nombreCorto);
					  guardar(infJuridica);
				  }
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarRazonSocialCorta");
			}
    	}
		
		
		public void guardarDireccionFiscal(Long idProsOper, String txtCalleDomiFiscal, String cboCalleDomiFiscal, String cboColoniaDomiFiscal, String txtCPDomiFiscal,
				String cboCiudadDomiFiscal, String cboEstadoDomiFiscal,String txtNoExtDomiFiscal, String txtNoIntDomiFiscal) throws FinanMadridException {		
			log.debug("Cargando guardarDireccionFiscal...");
			try {
				if(cboCalleDomiFiscal!=null){
					if(!"".equals(cboCalleDomiFiscal)){
						List<Prospecto> listaPros = (List<Prospecto>) findByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 27 and statusActivo = 'S'  ",idProsOper);
									
					    if(!listaPros.isEmpty()){
					    	for (Prospecto element : listaPros) {
								
					    		List<Domicilios> listaDomi = (List<Domicilios>) findByProperties(Domicilios.class , "idDomicilio = ?  ",element.getId().getIdAccesorio());
								for (Domicilios domicilio : listaDomi) {
									
									if(txtCalleDomiFiscal != null ||
											cboCalleDomiFiscal != null ||
													cboColoniaDomiFiscal != null ||
															txtCPDomiFiscal != null ||
																	cboCiudadDomiFiscal != null ||
																			cboEstadoDomiFiscal != null ||
																					txtNoExtDomiFiscal != null ||
																							txtNoIntDomiFiscal != null){
										domicilio.setCalle(txtCalleDomiFiscal);
										domicilio.setCatTiposCalle(new CatTiposCalle());
										domicilio.getCatTiposCalle().setCveTipoCalle(Parser.mkLong(cboCalleDomiFiscal));
										domicilio.setColonia(cboColoniaDomiFiscal);
										domicilio.setCp(txtCPDomiFiscal);
										domicilio.setCatCiudades(new CatCiudades());
										domicilio.getCatCiudades().setCveCiudad(Parser.mkLong(cboCiudadDomiFiscal));
										domicilio.setCatEstados(new CatEstados());
										domicilio.getCatEstados().setCveEstado(Parser.mkLong(cboEstadoDomiFiscal));
										domicilio.setNumeroExt(txtNoExtDomiFiscal);
										domicilio.setNumeroInt(txtNoIntDomiFiscal);	
										guardar(domicilio);
									}
								}	
							}
					    }else{
							Long iDom =(Long) getMax(Domicilios.class,"idDomicilio","idDomicilio > 0 ");
							iDom = iDom+1;

					    	Domicilios domicilio = new Domicilios();
							domicilio.setIdDomicilio(iDom);
							domicilio.setCalle(txtCalleDomiFiscal);
							domicilio.setCatTiposCalle(new CatTiposCalle());
							domicilio.getCatTiposCalle().setCveTipoCalle(Parser.mkLong(cboCalleDomiFiscal));
							domicilio.setColonia(cboColoniaDomiFiscal);
							domicilio.setCp(txtCPDomiFiscal);
							domicilio.setCatCiudades(new CatCiudades());
							domicilio.getCatCiudades().setCveCiudad( Parser.mkLong(cboCiudadDomiFiscal));
							domicilio.setCatEstados(new CatEstados());
							domicilio.getCatEstados().setCveEstado(Parser.mkLong(cboEstadoDomiFiscal));
							domicilio.setNumeroExt(txtNoExtDomiFiscal);
							domicilio.setNumeroInt(txtNoIntDomiFiscal);
							guardar(domicilio);
							
							Prospecto prospecto = new Prospecto();
							prospecto.setId(new ProspectoId());
							prospecto.getId().setCatAccesorios(new CatAccesorios(27L));
							prospecto.getId().setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
							prospecto.getId().setCatRoles(new CatRoles(SiafaConstantes.UNO_LONG));
							prospecto.getId().setIdAccesorio(iDom);
							
							VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
							prospecto.getId().setIdPersona(vwClientesProspecto.getIdPersona());

							prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
							prospecto.setStatusActivo("S");
							guardar(prospecto);
					    }
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarDireccionFiscal");
			}
    	}
		
		public void guardarDireccionParticularAval(Long idProsOper, String txtCalleDomiAval, String cboCalleDomiAval, String cboColoniaDomiAval, String txtCPDomiAval,
				String cboCiudadDomiAval, String cboEstadoDomiAval,String txtNoExtDomiAval, String txtNoIntDomiAval) throws FinanMadridException {		
			log.debug("Cargando guardarDireccionFiscal...");
			try {
				if(cboCalleDomiAval!=null){
					if(!"".equals(cboCalleDomiAval)){
						List<Prospecto> listaPros = (List<Prospecto>) findByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S'  ",idProsOper);
					    if(!listaPros.isEmpty()){
					    	for (Prospecto element : listaPros) {
					    		List<Domicilios> listaDomi = (List<Domicilios>) findByProperties(Domicilios.class , "idDomicilio = ?  ",element.getId().getIdAccesorio());
								for (Domicilios domicilio : listaDomi) {
									if(txtCalleDomiAval != null ||
											cboCalleDomiAval != null ||
													cboColoniaDomiAval != null ||
															txtCPDomiAval != null ||
																	cboCiudadDomiAval != null ||
																			cboEstadoDomiAval != null ||
																					txtNoExtDomiAval != null ||
																							txtNoIntDomiAval != null){
										domicilio.setCalle(txtCalleDomiAval);
										domicilio.setCatTiposCalle(new CatTiposCalle());
										domicilio.getCatTiposCalle().setCveTipoCalle(Parser.mkLong(cboCalleDomiAval));
										domicilio.setColonia(cboColoniaDomiAval);
										domicilio.setCp(txtCPDomiAval);
										domicilio.setCatCiudades(new CatCiudades());
										domicilio.getCatCiudades().setCveCiudad(Parser.mkLong(cboCiudadDomiAval));
										domicilio.setCatEstados(new CatEstados());
										domicilio.getCatEstados().setCveEstado(Parser.mkLong(cboEstadoDomiAval));
										domicilio.setNumeroExt(txtNoExtDomiAval);
										domicilio.setNumeroInt(txtNoIntDomiAval);	
										guardar(domicilio);
									}
								}	
							}
									
					    }
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarDireccionFiscal");
			}
    	}
		
		
		public void eliminarAceptarFacturacion(Long idProsOper) throws FinanMadridException {		
			log.debug("Cargando guardarAceptarFacturacion...");
			try {
				  Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.idAccesorio in (0,1) and id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 24 and statusActivo = 'S' ", idProsOper);
				  if(prospecto != null){
					  	eliminar(prospecto);
				  }
			  
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarAceptarFacturacion");
			}
    	}
		
		
		public void guardarAceptarFacturacion(Long idProsOper, String facturado) throws FinanMadridException {		
			log.debug("Cargando guardarAceptarFacturacion...");
			try {
							Prospecto prospectoNuevo = new Prospecto();
							prospectoNuevo.setId(new ProspectoId());
							prospectoNuevo.getId().setCatAccesorios(new CatAccesorios(24L));
							prospectoNuevo.getId().setCatPersonas(new CatPersonas(SiafaConstantes.UNO_LONG));
							prospectoNuevo.getId().setCatRoles(new CatRoles(SiafaConstantes.UNO_LONG));
							
							if("S".equals(facturado)) {
								prospectoNuevo.getId().setIdAccesorio(SiafaConstantes.UNO_LONG);
							}else if("N".equals(facturado)) {
								prospectoNuevo.getId().setIdAccesorio(SiafaConstantes.CERO_LONG);
							}
							
							VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
							prospectoNuevo.getId().setIdPersona(vwClientesProspecto.getIdPersona());
	
							prospectoNuevo.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
							prospectoNuevo.setStatusActivo("S");
							guardar(prospectoNuevo);
		  
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarAceptarFacturacion");
			}
    	}
	
		
		public void guardarGeneroFisicasTitular(Long idProsOper, String genero) throws FinanMadridException {		
			log.debug("Cargando guardarGeneroFisicasTitular...");
			try {
				  Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", idProsOper);
				  if(prospecto != null){
					  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
					  prospectosFisicos.setSexo(genero);
					  guardar(prospectosFisicos);
				  }
			  
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarGeneroFisicasTitular");
			}
    	}
		
		public void guardarGeneroFisicasAval(Long idProsOper, String genero) throws FinanMadridException {		
			log.debug("Cargando guardarGeneroFisicasAval...");
			try {
			List<Prospecto> prospectoList = (List<Prospecto>)findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ",idProsOper);
				if(!prospectoList.isEmpty()) {
					for (Prospecto element : prospectoList) {
						if(element != null) {
							  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
							  if(prospectosFisicos != null){
								  prospectosFisicos.setSexo(genero);
								  guardar(prospectosFisicos);
							  }
						}
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarGeneroFisicasAval");
			}
    	}
		
		
		public void guardarLugarNacimiento(Long idProsOper, Long idNacimiento, Long idRol) throws FinanMadridException {		
			log.debug("Cargando guardarLugarNacimiento...");
			try {
			List<Prospecto> prospectoList = (List<Prospecto>)findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = "+idRol+" and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ",idProsOper);
				if(!prospectoList.isEmpty()) {
					for (Prospecto element : prospectoList) {
						if(element != null) {
							  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
							  if(prospectosFisicos != null){
								  prospectosFisicos.setCatEstados(new CatEstados(idNacimiento));
								  guardar(prospectosFisicos);
							  }
						}
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarLugarNacimiento");
			}
    	}
		
		public String[] guardarSolicitudPanelSolarMorales(
				  final DatosGeneralesMoralesPanelBean generales
				, final DatosAccionistasMoralesPanelBean accionistas
				, final DatosEconomicosMoralesPanelBean economicos
				, final DatosDocumentosPanelBean documentos
				, final DatosVehiculoPanelBean vehiculo
				, final DatosGeneralesAvalPanelBean generalesAval
				, final DatosLaboralesAvalPanelBean laboralesAval
				, final DatosEconomicosAvalPanelBean economicosAval
				, final DatosDocumentosAvalPanelBean documentosAval
				, final Boolean activarAval) 
						throws FinanMadridException {
			log.debug("Cargando guardarSolicitudPanelSolarMorales...");
			try {
			
				String faltantesDatosGenerales = "+FALTANTES_GENERALES: ";

				if(generales.getCelularNumero()==null) {
					faltantesDatosGenerales += "CelularNumero|";
				}	
				if(generales.getClaveCiudad()==null) {
					faltantesDatosGenerales += "ClaveCiudad|";
				}	
				if(generales.getClaveCodigoPostal()==null) {
					faltantesDatosGenerales += "ClaveCodigoPostal|";
				}	
				if(generales.getClaveColonia()==null) {
					faltantesDatosGenerales += "ClaveColonia|";
				}	
				if(generales.getClaveEstado()==null) {
					faltantesDatosGenerales += "ClaveEstado|";
				}	
				Boolean coloniaValidaGenerales = false;
				if(generales.getClaveEstado()!=null && generales.getClaveColonia()!=null && 
						generales.getClaveCodigoPostal()!=null && generales.getClaveCiudad() != null) {

					Long conteoValidador = 0L;
					List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
					if(!cpList.isEmpty()) {
						for (Cp element : cpList) {
							List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
							
							if(!catCiudadesList.isEmpty()) {
								conteoValidador++;
								coloniaValidaGenerales = true;
							}
						}
					}
					if(conteoValidador <= SiafaConstantes.CERO_LONG) {
						faltantesDatosGenerales += "No se encontro colonia|";
					}
				}



				if(generales.getCveTipoCalle()==null) {
					faltantesDatosGenerales += "CveTipoCalle|";
				}else {
					List<CatTiposCalle> catSituacionViviendaList = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generales.getCveTipoCalle());
					if(catSituacionViviendaList.isEmpty()) {
						faltantesDatosGenerales += "CveTipoCalle|";
					}
				}


				if(generales.getEmail()==null) {
					faltantesDatosGenerales += "Email|";
				}	

				if(generales.getIdDatosPerNivel()==null) {
					faltantesDatosGenerales += "IdDatosPerNivel|";
				}else {
					List<DatosPerNiveles> datosPerNivelesList = (List<DatosPerNiveles>)findByProperties(DatosPerNiveles.class, "idDatosPerNivel = ? ",generales.getIdDatosPerNivel());
					if(datosPerNivelesList.isEmpty()) {
						faltantesDatosGenerales += "IdDatosPerNivel|";
					}
				}
				if(generales.getIdTiposDomicilios()==null) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}else {
					List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
					if(fmatfTCatTiposDomiciliosList.isEmpty()) {
						faltantesDatosGenerales += "IdTiposDomicilios|";
					}
				}

				if(generales.getNombreCalle()==null) {
					faltantesDatosGenerales += "NombreCalle|";
				}	
				if(generales.getNumExterno()==null) {
					faltantesDatosGenerales += "NumExterno|";
				}	

				if(generales.getRfc()==null) {
					faltantesDatosGenerales += "Rfc|";
				}	

				
				if(generales.getIdTiposDomicilios()==null) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}else {
					List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
					if(fmatfTCatTiposDomiciliosList.isEmpty()) {
						faltantesDatosGenerales += "IdTiposDomicilios|";
					}
				}

				if(generales.getPlazoNuevo()==null) {
					faltantesDatosGenerales += "PlazoNuevo|";
				}	
				
				if(generales.getPlazoOriginal()==null) {
					faltantesDatosGenerales += "PlazoOriginal|";
				}
				
				if(generales.getSeguroAuto()==null) {
					faltantesDatosGenerales += "SeguroAuto|";
				}	
				
				if(generales.getImporteFinanciarOriginal()==null) {
					faltantesDatosGenerales += "ImporteFinanciarOriginal|";
				}	
				
				if(generales.getAseguradoraAuto()==null) {
					faltantesDatosGenerales += "AseguradoraAuto|";
				}	
				
				if(generales.getLd()==null) {
					faltantesDatosGenerales += "LdAuto|";
				}	
				
				if(generales.getCatOrigen()==null) {
					faltantesDatosGenerales += "CatOrigen|";
				}
				
				if(generales.getMensualidadOrigen()==null) {
					faltantesDatosGenerales += "MensualidadOrigen|";
				}
				
				if(generales.getValorVehiculo()==null) {
					faltantesDatosGenerales += "ValorVehiculo|";
				}
				if(generales.getImporteFinanciarNuevo()==null) {
					faltantesDatosGenerales += "ImporteFinanciarNuevo|";
				}
				
				
				String faltantesDatosLaborales = "+FALTANTES_LABORALES: ";
				
				
				String faltantesDatosEconomicos = "+FALTANTES_ECONOMICOS: ";
		
				
				
				String faltantesDatosPersonalesUno = "+FALTANTES_REF_PER_UNO: ";
				
				
				String faltantesDatosPersonalesDos = "+FALTANTES_REF_PER_DOS: ";
				
				
				String faltantesDatosDocumentos = "+FALTANTES_DOCUMENTOS: ";
				
				
				String faltantesDatosVehiculo = "+FALTANTES_VEHICULO:";
	
				if(vehiculo.getNuevoUsado()==null) {
					faltantesDatosVehiculo += "NuevoUsado|";
				}else {
					if(!"S".equals(vehiculo.getNuevoUsado())) {
						if(!"N".equals(vehiculo.getNuevoUsado())) {
							faltantesDatosVehiculo += "NuevoUsado|";
						}
					}
				}
			
				
			////////////AVAL
			String faltantesDatosGeneralesAval = "+FALTANTES_GENERALES_AVAL: ";
			String faltantesDatosLaboralesAval = "+FALTANTES_LABORALES_AVAL: ";
			String faltantesDatosEconomicosAval = "+FALTANTES_ECONOMICOS_AVAL: ";
			String faltantesDatosDocumentosAval = "+FALTANTES_DOCUMENTOS_AVAL: ";
			Boolean coloniaValidaGeneralesAval = false;
			Boolean coloniaValidaLaboralesAval = false;
				
			if(activarAval) {
								
					if(generalesAval.getCveParentescoAval()==null) {
						faltantesDatosGeneralesAval += "CveParentescoAval|";
					}
				
					if(generalesAval.getAntiguedadAniosAval()==null) {
						faltantesDatosGeneralesAval += " AntiguedadAniosAval|";
					}
					if(generalesAval.getAntiguedadMesesAval()==null) {
						faltantesDatosGeneralesAval += "AntiguedadMesesAval|";
					}	
//					if(generales.getCargo()==null) {
//						faltantesDatosGenerales += "getCargo|";
//					}	
					if(generalesAval.getCelularNumeroAval()==null) {
						faltantesDatosGeneralesAval += "CelularNumeroAval|";
					}	
					if(generalesAval.getClaveCiudadAval()==null) {
						faltantesDatosGeneralesAval += "ClaveCiudadAval|";
					}	
					if(generalesAval.getClaveCodigoPostalAval()==null) {
						faltantesDatosGeneralesAval += "ClaveCodigoPostalAval|";
					}	
					if(generalesAval.getClaveColoniaAval()==null) {
						faltantesDatosGeneralesAval += "ClaveColoniaAval|";
					}	
					if(generalesAval.getClaveEstadoAval()==null) {
						faltantesDatosGeneralesAval += "ClaveEstadoAval|";
					}	
					
					if(generalesAval.getClaveEstadoAval()!=null && generalesAval.getClaveColoniaAval()!=null && 
							generalesAval.getClaveCodigoPostalAval()!=null && generalesAval.getClaveCiudadAval() != null) {

						Long conteoValidadorAval = 0L;
						List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
								generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
						if(!cpListAval.isEmpty()) {
							for (Cp element : cpListAval) {
								List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
										element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
								
								if(!catCiudadesListAval.isEmpty()) {
									conteoValidadorAval++;
									coloniaValidaGeneralesAval = true;
								}
							}
						}
						if(conteoValidadorAval <= SiafaConstantes.CERO_LONG) {
							faltantesDatosGeneralesAval += "No se encontro coloniaAval|";
						}
					}
					if(generalesAval.getCurpAval()==null) {
						faltantesDatosGeneralesAval += "CurpAval|";
					}	
					if(generalesAval.getCveEdoCivilAval()==null) {
						faltantesDatosGeneralesAval += "CveEdoCivilAvalAval|";
					}else {
						List<CatEstadosCivil> catEstadosCivilListAval = (List<CatEstadosCivil>)findByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ",generalesAval.getCveEdoCivilAval());
						if(catEstadosCivilListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveEdoCivilAval|";
						}
					}	
					if(generalesAval.getCveEstadoAval()==null) {
						faltantesDatosGeneralesAval += "CveEstadoAval|";
					}else {
						List<CatEstados> catEstadosListAval = (List<CatEstados>)findByProperties(CatEstados.class, "cveEstado = ? ",generalesAval.getCveEstadoAval());
						if(catEstadosListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveEstadoAval|";
						}
					}
					if(generalesAval.getCveGradoEstudiosAval()==null) {
						faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
					}else {
						List<CatEstudios> catEstudiosListAval = (List<CatEstudios>)findByProperties(CatEstudios.class, "cveGradoEstudios = ? ",generalesAval.getCveGradoEstudiosAval());
						if(catEstudiosListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
						}
					}
					if(generalesAval.getCveNacionalidadAval()==null) {
						faltantesDatosGeneralesAval += "CveNacionalidadAval|";
					}else {
						List<CatNacionalidades> catNacionalidadesListAval = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",generalesAval.getCveNacionalidadAval());
						if(catNacionalidadesListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveNacionalidadAval|";
						}
					}	
					if(generalesAval.getCveTipoCalleAval()==null) {
						faltantesDatosGeneralesAval += "CveTipoCalleAval|";
					}else {
						List<CatTiposCalle> catSituacionViviendaListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generalesAval.getCveTipoCalleAval());
						if(catSituacionViviendaListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveTipoCalleAval|";
						}
					}
					if(generalesAval.getCveViviendaAval()==null) {
						faltantesDatosGeneralesAval += "CveViviendaAval|";
					}else {
						List<CatSituacionVivienda> catSituacionViviendaListAval = (List<CatSituacionVivienda>)findByProperties(CatSituacionVivienda.class, "cveVivienda = ? ",generalesAval.getCveViviendaAval());
						if(catSituacionViviendaListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveViviendaAval|";
						}
					}	
					if(generalesAval.getDependienteAval()==null) {
						faltantesDatosGeneralesAval += "DependienteAval|";
					}	
					if(generalesAval.getEmailAval()==null) {
						faltantesDatosGeneralesAval += "EmailAval|";
					}	
					if(generalesAval.getFechaNacimientoAval()==null) {
						faltantesDatosGeneralesAval += "FechaNacimientoAval|";
					}	

					if(generalesAval.getIdTiposDomiciliosAval()==null) {
						faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
					}else {
						List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosListAval = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generalesAval.getIdTiposDomiciliosAval());
						if(fmatfTCatTiposDomiciliosListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
						}
					}

//					if(generales.getMaterno()==null) {
//						faltantesDatosGenerales += "getMaterno|";
//					}	
					if(generalesAval.getNombreAval()==null) {
						faltantesDatosGeneralesAval += "NombreAval|";
					}	
					if(generalesAval.getNombreCalleAval()==null) {
						faltantesDatosGeneralesAval += "NombreCalleAval|";
					}	
					if(generalesAval.getNumExternoAval()==null) {
						faltantesDatosGeneralesAval += "NumExternoAval|";
					}	
//					if(generales.getNumInterno()==null) {
//						faltantesDatosGenerales += "getNumInterno|";
//					}	
					if(generalesAval.getOcupadoCargoSiNoAval()==null) {
						faltantesDatosGeneralesAval += "OcupadoCargoSiNoAval|";
					}	
					if(generalesAval.getPaternoAval()==null) {
						faltantesDatosGeneralesAval += "PaternoAval|";
					}	
					if(generalesAval.getRfcAval()==null) {
						faltantesDatosGeneralesAval += "RfcAval|";
					}	
					if(generalesAval.getSexoAval()==null) {
						faltantesDatosGeneralesAval += "SexoAval|";
					}else {
						if(!"M".equals(generalesAval.getSexoAval())) {
							if(!"F".equals(generalesAval.getSexoAval())) {
								faltantesDatosGeneralesAval += "SexoAval|";
							}
						}
					}	
					
					if(laboralesAval.getActividadPrincipalAval()==null) {
						faltantesDatosLaboralesAval += "ActividadPrincipalAval|";
					}	
					if(laboralesAval.getAntiguedadAniosLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "AntiguedadAniosAval|";
					}	
					if(laboralesAval.getAntiguedadMesesLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "AntiguedadMesesAval|";
					}	
					if(laboralesAval.getClaveCiudadLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveCiudadAval|";
					}	
					if(laboralesAval.getClaveCodigoPostalLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveCodigoPostalAval|";
					}	
					if(laboralesAval.getClaveColoniaLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveColoniaAval|";
					}	
					if(laboralesAval.getClaveEstadoLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveEstadoAval|";
					}	
					
					if(laboralesAval.getClaveEstadoLaboralesAval()!=null && laboralesAval.getClaveColoniaLaboralesAval()!=null && 
							laboralesAval.getClaveCodigoPostalLaboralesAval()!=null && laboralesAval.getClaveCiudadLaboralesAval() != null) {

						Long conteoValidadorLaboralesAval = 0L;
						List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
								laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
						if(!cpListEmpleoAval.isEmpty()) {
							for (Cp element : cpListEmpleoAval) {
								List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
										element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
								
								if(!catCiudadesListAval.isEmpty()) {
									conteoValidadorLaboralesAval++;
									coloniaValidaLaboralesAval = true;
								}
							}
						}
						if(conteoValidadorLaboralesAval <= SiafaConstantes.CERO_LONG) {
							faltantesDatosLaboralesAval += "	";
						}
					}
					if(laboralesAval.getCveActividadAval()==null) {
						faltantesDatosLaboralesAval += "CveActividadAval|";
					}else {
						List<CatActividades> catActividadesListAval = (List<CatActividades>)findByProperties(CatActividades.class, "cveActividad = ? ",laboralesAval.getCveActividadAval());
						if(catActividadesListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveActividadAval|";
						}
					}	
					if(laboralesAval.getCveContratoAval()==null) {
						faltantesDatosLaboralesAval += "CveContratoAval|";
					}else {
						List<CatTiposContrato> catTiposContratoListAval = (List<CatTiposContrato>)findByProperties(CatTiposContrato.class, "cveContrato = ? ",laboralesAval.getCveContratoAval());
						if(catTiposContratoListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveContratoAval|";
						}
					}	
					if(laboralesAval.getCveProfesionAval()==null) {
						faltantesDatosLaboralesAval += "CveProfesionAval|";
					}else {
						List<CatProfesiones> catProfesionesListAval = (List<CatProfesiones>)findByProperties(CatProfesiones.class, "cveProfesion = ? ",laboralesAval.getCveProfesionAval());
						if(catProfesionesListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveProfesionAval|";
						}
					}
					if(laboralesAval.getCveTipoCalleLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "CveTipoCalleAval|";
					}else {
						List<CatTiposCalle> catTiposCalleListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",laboralesAval.getCveTipoCalleLaboralesAval());
						if(catTiposCalleListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveTipoCalleAval|";
						}
					}	
					if(laboralesAval.getEmailAval()==null) {
						faltantesDatosLaboralesAval += "EmailAval|";
					}	
					if(laboralesAval.getEmpresaAval()==null) {
						faltantesDatosLaboralesAval += "EmpresaAval|";
					}	
					if(laboralesAval.getFechaContratoActualAval()==null) {
						faltantesDatosLaboralesAval += "FechaContratoActualAval|";
					}	
					
					if(laboralesAval.getIdActividadEcoCnbvAval()==null) {
						faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
					}else {
						List<FmatfTCatActividadEcoCnbv> fmatfTCatActividadEcoCnbvListAval = (List<FmatfTCatActividadEcoCnbv>)findByProperties(FmatfTCatActividadEcoCnbv.class, "idActividadEcoCnbv = ? ",laboralesAval.getIdActividadEcoCnbvAval());
						if(fmatfTCatActividadEcoCnbvListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
						}
					}
					if(laboralesAval.getIdCatSectorEmpresaAval()==null) {
						faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
					}else {
						List<FmatfTCatSectorEmpresa> fmatfTCatSectorEmpresaListAval = (List<FmatfTCatSectorEmpresa>)findByProperties(FmatfTCatSectorEmpresa.class, "idCatSectorEmpresa = ? ",laboralesAval.getIdCatSectorEmpresaAval());
						if(fmatfTCatSectorEmpresaListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
						}
					}	
					if(laboralesAval.getIdClienteEmpleadoAval()==null) {
						faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
					}else {
						List<FmatfTCatClienteEmpleado> fmatfTCatClienteEmpleadoListAval = (List<FmatfTCatClienteEmpleado>)findByProperties(FmatfTCatClienteEmpleado.class, "idClienteEmpleado = ? ",laboralesAval.getIdClienteEmpleadoAval());
						if(fmatfTCatClienteEmpleadoListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
						}
					}	
					if(laboralesAval.getIdEmpleoInegiAval()==null) {
						faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
					}else {
						List<FmatFtEmpleoInegi> fmatFtEmpleoInegiListAval = (List<FmatFtEmpleoInegi>)findByProperties(FmatFtEmpleoInegi.class, "idEmpleoInegi = ? ",laboralesAval.getIdEmpleoInegiAval());
						if(fmatFtEmpleoInegiListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
						}
					}
					if(laboralesAval.getIdRegimenFiscalAval()==null) {
						faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
					}else {
						List<FmatfTCatRegimenFiscal> fmatfTCatRegimenFiscalListAval = (List<FmatfTCatRegimenFiscal>)findByProperties(FmatfTCatRegimenFiscal.class, "idRegimenFiscal = ? ",laboralesAval.getIdRegimenFiscalAval());
						if(fmatfTCatRegimenFiscalListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
						}
					}
					if(laboralesAval.getInicioLaboralAval()==null) {
						faltantesDatosLaboralesAval += "InicioLaboralAval|";
					}	
	
					if(laboralesAval.getNombreCalleLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "NombreCalleAval|";
					}	
					if(laboralesAval.getNumExternoLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "NumExternoAval|";
					}	
//					if(laborales.getNumInterno()==null) {
//						faltantesDatosLaborales += "getNumInterno|";
//					}	
					if(laboralesAval.getOficinaExtAval()==null) {
						faltantesDatosLaboralesAval += "OficinaExtAval|";
					}	
					if(laboralesAval.getOficinaNumeroAval()==null) {
						faltantesDatosLaboralesAval += "OficinaNumeroAval|";
					}	
					if(laboralesAval.getPuestoAval()==null) {
						faltantesDatosLaboralesAval += "PuestoAval|";
					}	
					
					
//					if(economicos.getBruto()==null) {
//						faltantesDatosEconomicos += "getBruto|";
//					}	

//					if(economicos.getEfirma()==null) {
//						faltantesDatosEconomicos += "getEfirma|";
//					}	
//					if(economicos.getEgresoAlquilerHipoteca()==null) {
//						faltantesDatosEconomicos += "getEgresoAlquilerHipoteca|";
//					}	
					if(economicosAval.getEgresoMensualFijoAval()==null) {
						faltantesDatosEconomicosAval += "EgresoMensualFijoAval|";
					}	
					if(economicosAval.getIdOrigenRecursosAval()==null) {
						faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
					}else {
						List<FmatfTCatOrigenRecursos> fmatfTCatOrigenRecursosListAval = (List<FmatfTCatOrigenRecursos>)findByProperties(FmatfTCatOrigenRecursos.class, "idOrigenRecursos = ? ",economicosAval.getIdOrigenRecursosAval());
						if(fmatfTCatOrigenRecursosListAval.isEmpty()) {
							faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
						}
					}
					if(economicosAval.getNetoAval()==null && economicosAval.getVariableAval()==null && economicosAval.getOtrosIngresosAval()==null ) {
							faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
					}	
					if(new Double(0.0).equals(economicosAval.getNetoAval()) && new Double(0.0).equals(economicosAval.getVariableAval()) && new Double(0.0).equals(economicosAval.getOtrosIngresosAval()) ) {
						faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
					}
					if(economicosAval.getVariableAval()!=null) {
						if(economicosAval.getVariableAval() > 0.0) {
							if(economicosAval.getConceptoVariableAval()==null) {
								faltantesDatosEconomicosAval += "ConceptoVariableAval|";
							}	
							
							if("".equals(economicosAval.getConceptoVariableAval().trim().replace("\"", ""))) {
								faltantesDatosEconomicosAval += "ConceptoVariableAval|";
							}	
						}
					}	
					if(economicosAval.getOtrosIngresosAval()!=null) {
						if(economicosAval.getOtrosIngresosAval() > 0.0) {
							if(economicosAval.getConceptoOtrosIngresosAval()==null) {
								faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
							}	
							if("".equals(economicosAval.getConceptoOtrosIngresosAval().trim().replace("\"", ""))) {
								faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
							}	
						}
					}	
					if(economicosAval.getVehiculoPropioAval()==null) {
						faltantesDatosEconomicosAval += "VehiculoPropioAval|";
					}	
					if("S".equals(economicosAval.getVehiculoPropioAval())) {
						if(economicosAval.getVehiculoPropioDescripcionAval()==null) {
							faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
						}
						if("".equals(economicosAval.getVehiculoPropioDescripcionAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
						}	
					}
					if(economicosAval.getValorPatrimonioAval()!=null) {
						if(economicosAval.getValorPatrimonioAval() > 0.0) {
							if(economicosAval.getValorPatrimonioDescripcionAval()==null) {
								faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
							}
							if("".equals(economicosAval.getValorPatrimonioDescripcionAval().trim().replace("\"", ""))) {
								faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
							}
						}
					}	
					
					
					
					if(documentosAval.getFechaExpiracionAval()==null) {
						faltantesDatosDocumentosAval += "FechaExpiracionAval|";
					}	
					if(documentosAval.getIdDocumentoAval()==null) {
						faltantesDatosDocumentosAval += "IdDocumentoAval|";
					}else {
						List<CatDocumentos> catDocumentosListAval = (List<CatDocumentos>)findByProperties(CatDocumentos.class, "id.idDocumento = ? ",documentosAval.getIdDocumentoAval());
						if(catDocumentosListAval.isEmpty()) {
							faltantesDatosDocumentosAval += "IdDocumentoAval|";
						}
					}	
					if(documentosAval.getNumeroIdentificacionAval()==null) {
						faltantesDatosDocumentosAval += "NumeroIdentificacionAval|";
					}	
				
			}
			
			String faltantesDatosExtranjero = "+FALTANTES_EXTRANJERO: ";

			
			String faltantesDatosGeneralesLimpio = faltantesDatosGenerales.replace("+FALTANTES_GENERALES:", "");
			String faltantesDatosLaboralesLimpio = faltantesDatosLaborales.replace("+FALTANTES_LABORALES:", "");
			String faltantesDatosEconomicosLimpio = faltantesDatosEconomicos.replace("+FALTANTES_ECONOMICOS:", "");
			String faltantesDatosPersonalesUnoLimpio = faltantesDatosPersonalesUno.replace("+FALTANTES_REF_PER_UNO:", "");
			String faltantesDatosPersonalesDosLimpio = faltantesDatosPersonalesDos.replace("+FALTANTES_REF_PER_DOS:", "");
			String faltantesDatosDocumentosLimpio = faltantesDatosDocumentos.replace("+FALTANTES_DOCUMENTOS:", "");
			String faltantesDatosVehiculoLimpio = faltantesDatosVehiculo.replace("+FALTANTES_VEHICULO:", "");
			String faltantesDatosExtranjeroLimpio = faltantesDatosExtranjero.replace("+FALTANTES_EXTRANJERO:", "");
			String faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAval.replace("+FALTANTES_GENERALES_AVAL:", "");
			String faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAval.replace("+FALTANTES_LABORALES_AVAL:", "");
			String faltantesDatosEconomicosAvalLimpio = faltantesDatosEconomicosAval.replace("+FALTANTES_ECONOMICOS_AVAL:", "");
			String faltantesDatosDocumentosAvalLimpio = faltantesDatosDocumentosAval.replace("+FALTANTES_DOCUMENTOS_AVAL:", "");
			
			
			faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.replace("No se encontro colonia|", "");
			faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.trim();
			faltantesDatosLaboralesLimpio = faltantesDatosLaboralesLimpio.replace("No se encontro colonia|", "");
			faltantesDatosLaboralesLimpio =  faltantesDatosLaboralesLimpio.trim();
			faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.replace("se encontro coloniaAval|", "");
			faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.trim();
			faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAvalLimpio.replace("se encontro coloniaAval|", "");
			faltantesDatosLaboralesAvalLimpio =  faltantesDatosLaboralesAvalLimpio.trim();
			
			faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.replace("IdDescripcion no se encuentra en el catalogo de autos de finanmadrid |", "");
			faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.trim();
			
			
			String respuestaArray[] = new String[14];

			if(activarAval == false) {
				
				if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
						!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
						!"".equals(faltantesDatosExtranjeroLimpio.trim()) || !"".equals(faltantesDatosVehiculoLimpio.trim())) {
					respuestaArray[0] = "";
					respuestaArray[1] = faltantesDatosGenerales;
					respuestaArray[2] = faltantesDatosLaborales;
					respuestaArray[3] = faltantesDatosEconomicos;
					respuestaArray[4] = faltantesDatosPersonalesUno;
					respuestaArray[5] = faltantesDatosPersonalesDos;
					respuestaArray[6] = faltantesDatosDocumentos;
					respuestaArray[7] = faltantesDatosVehiculo;
					respuestaArray[8] = faltantesDatosExtranjero;
					respuestaArray[9] = "";
					respuestaArray[10] = "";
					respuestaArray[11]= "";
					respuestaArray[12]= "";
					respuestaArray[13] = "no se guardo la solicitud por falta de datos";
					return respuestaArray;
				}				
				
			}else if(activarAval) {
				
				if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
						!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
						!"".equals(faltantesDatosVehiculoLimpio.trim()) || !"".equals(faltantesDatosExtranjeroLimpio.trim()) ||
						!"".equals(faltantesDatosGeneralesAvalLimpio.trim()) || !"".equals(faltantesDatosLaboralesAvalLimpio.trim()) ||!"".equals(faltantesDatosEconomicosAvalLimpio.trim()) ||	
						!"".equals(faltantesDatosDocumentosAvalLimpio.trim())) {
					respuestaArray[0] = "";
					respuestaArray[1] = faltantesDatosGenerales;
					respuestaArray[2] = faltantesDatosLaborales;
					respuestaArray[3] = faltantesDatosEconomicos;
					respuestaArray[4] = faltantesDatosPersonalesUno;
					respuestaArray[5] = faltantesDatosPersonalesDos;
					respuestaArray[6] = faltantesDatosDocumentos;
					respuestaArray[7] = faltantesDatosVehiculo;
					respuestaArray[8] = faltantesDatosExtranjero;
					respuestaArray[9] = faltantesDatosGeneralesAval;
					respuestaArray[10] = faltantesDatosLaboralesAval;
					respuestaArray[11]= faltantesDatosEconomicosAval;
					respuestaArray[12]= faltantesDatosDocumentosAval;
					respuestaArray[13] = "no se guardo la solicitud por falta de datos";
					return respuestaArray;
				}
				
			}
			
			System.out.println("arranque guardado");
			
			Long idProsOper = getMaxID(ProspectoOperaciones.class, "idProsOper");
			ProspectoOperaciones prospectoOperaciones =  new ProspectoOperaciones();
			prospectoOperaciones.setIdProsOper(idProsOper);
			
			String rfc = generales.getRfc().toUpperCase();
			String rfcAval = "";
			
			if(activarAval) {
				rfcAval = generalesAval.getRfcAval().toUpperCase();	
			}
			
			prospectoOperaciones.setRfc(rfc.trim());
			prospectoOperaciones.setFechaEntrada(new Date());
			prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.APROBADO.getClave()));
			prospectoOperaciones.setDatosPerNiveles(new DatosPerNiveles(generales.getIdDatosPerNivel()));
			prospectoOperaciones.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_SA));
			prospectoOperaciones.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
			prospectoOperaciones.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(1L));
			guardar(prospectoOperaciones);
				
			Long idPersona = getMaxID(Morales.class, "idPersona");
			Long idPersonaAval = getMaxID(Fisicas.class, "idPersona");
			Long idPersonaAccionista = idPersonaAval+1L;
			//Boolean indicadorContadorFisicas = false;
			
			Morales morales =(Morales) findUniqueByProperties(Morales.class, "rfc = ?", rfc);
			Fisicas fisicasAval =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", rfcAval);
			
			if(morales == null) {
				
				Morales moralesNuevo =  new Morales();
				moralesNuevo.setIdPersona(idPersona);
				
				
				String nombreMayusculas = "";
				if(generales.getRazonSocial() != null) {
					nombreMayusculas = generales.getRazonSocial().toUpperCase();
				}
				
				moralesNuevo.setRazonSocial(nombreMayusculas);
				moralesNuevo.setRfc(generales.getRfc().trim());
				guardar(moralesNuevo);
				
				
						if(fisicasAval == null) {
							if(activarAval) {
								//nuevo
								//indicadorContadorFisicas = true;
								Fisicas fisicasNuevoAval =  new Fisicas();
								fisicasNuevoAval.setIdPersona(idPersonaAval);
								
								String paternoMayusculasAval = "";
								if(generalesAval.getPaternoAval() != null) {
									paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
								}
								String maternoMayusculasAval = "";
								if(generalesAval.getMaternoAval() != null) {
									maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
								}
								String nombreMayusculasAval = "";
								if(generalesAval.getNombreAval() != null) {
									nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
								}
								
								fisicasNuevoAval.setPaterno(paternoMayusculasAval);
								fisicasNuevoAval.setMaterno(maternoMayusculasAval);
								fisicasNuevoAval.setNombre(nombreMayusculasAval);
								fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
								fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
								fisicasNuevoAval.setActividad(2);
								fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
								guardar(fisicasNuevoAval);
							}
						}else {
							//ya existe
							idPersonaAval = fisicasAval.getIdPersona();
						}
			}else {
				
						//idPersonaAval =  idPersona;
						idPersona = morales.getIdPersona();
				
						if(fisicasAval == null) {
							if(activarAval) {
								//nuevo
								//indicadorContadorFisicas = true;
								Fisicas fisicasNuevoAval =  new Fisicas();
								fisicasNuevoAval.setIdPersona(idPersonaAval);
								
								String paternoMayusculasAval = "";
								if(generalesAval.getPaternoAval() != null) {
									paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
								}
								String maternoMayusculasAval = "";
								if(generalesAval.getMaternoAval() != null) {
									maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
								}
								String nombreMayusculasAval = "";
								if(generalesAval.getNombreAval() != null) {
									nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
								}
								
								fisicasNuevoAval.setPaterno(paternoMayusculasAval);
								fisicasNuevoAval.setMaterno(maternoMayusculasAval);
								fisicasNuevoAval.setNombre(nombreMayusculasAval);
								fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
								fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
								fisicasNuevoAval.setActividad(2);
								fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
								guardar(fisicasNuevoAval);
							}
						}else {
							//ya existe
							idPersonaAval = fisicasAval.getIdPersona();
						}
			}
			
			Long idProsMoral = getMaxID(ProspectosMorales.class, "idProsMoral");
			ProspectosMorales prospectosMorales = new ProspectosMorales();
			
			prospectosMorales.setCorreo(generales.getEmail());
			prospectosMorales.setFechaIdentificacionExpirada(documentos.getFechaExpiracion());
			prospectosMorales.setIdProsMoral(idProsMoral);
			prospectosMorales.setNumeroIdentificacion(documentos.getNumeroIdentificacion());
			prospectosMorales.setPaginaWeb(generales.getPaginaWeb());
			guardar(prospectosMorales);
			
			Long idInfJuridica = getMaxID(InfJuridica.class, "idInfJuridica");
			InfJuridica infJuridica = new InfJuridica();
			
			infJuridica.setEscrituraPoderes(economicos.getEscrituraPoderes());
			infJuridica.setEscrituraPublica(economicos.getEscrituraPublica());
			infJuridica.setFechaEscrituraPoderes(economicos.getFechaEscrituraPoderes());
			infJuridica.setFechaEscrituraPublica(economicos.getFechaEscrituraPublica());
			infJuridica.setFmatfTCatRegimenFiscal(null);
			infJuridica.setFmatfTCatUsoCfdi(null);
			infJuridica.setFolioMercantil(economicos.getFolioMercantil());
			infJuridica.setFolioPoderes(economicos.getFolioPoderes());
			infJuridica.setNombreNotario(economicos.getNombreNotario());
			infJuridica.setNombreNotarioPoderes(economicos.getNombreNotarioPoderes());
			infJuridica.setRazonSocialCorta(economicos.getRazonSocialCorta());
			infJuridica.setRepresentanteLegal(economicos.getRepresentanteLegal());
			infJuridica.setRfcRepresentanteLegal(economicos.getRfcRepresentanteLegal());
			infJuridica.setIdInfJuridica(idInfJuridica);
			infJuridica.setNumNotario((economicos.getNumNotario()));
			infJuridica.setNumNotarioPoderes(economicos.getNumNotarioPoderes());
			guardar(infJuridica);
			
			Long idIem = getMaxID(InfEconomicaMoral.class, "idIem");
			InfEconomicaMoral infEconomicaMoral = new InfEconomicaMoral();
			
			infEconomicaMoral.setAcredores(economicos.getAcredores());
			infEconomicaMoral.setActivo(economicos.getActivo());
			infEconomicaMoral.setActivoCirculante(economicos.getActivoCirculante());
			infEconomicaMoral.setActivoFijo(economicos.getActivoFijo());
			infEconomicaMoral.setBancosCortoPlazo(economicos.getBancosCortoPlazo());
			infEconomicaMoral.setBancosLargoPlazo(economicos.getBancosLargoPlazo());
			infEconomicaMoral.setCapitalContable(economicos.getCapitalContable());
			infEconomicaMoral.setCapitalSocial(economicos.getCapitalSocial());
			//infEconomicaMoral.setCatClavesBanxico(economicos.getCatClavesBanxico());
			infEconomicaMoral.setDescripcionOrigenRecursos(economicos.getDescripcionOrigenRecursos());
			infEconomicaMoral.setDetalleOrigenOtros(economicos.getDetalleOrigenOtros());
			infEconomicaMoral.setDeudores(economicos.getDeudores());
			infEconomicaMoral.setEbitda(economicos.getEbitda());
			infEconomicaMoral.setFacturacionUltimoEjercicio(economicos.getFacturacionUltimoEjercicio());
			infEconomicaMoral.setFacturacionUltimoMes(economicos.getFacturacionUltimoMes());
			infEconomicaMoral.setFilialesCortoPlazo(economicos.getFilialesCortoPlazo());
			infEconomicaMoral.setFilialesLargoPlazo(economicos.getFilialesLargoPlazo());
			//infEconomicaMoral.setFmatfTCatRangoEmpleados(economicos.getFmatfTCatRangoEmpleados());
			//infEconomicaMoral.setFmatfTCatTipoOrganizacion(economicos.getFmatfTCatTipoOrganizacion());
			infEconomicaMoral.setIdIem(idIem);
			infEconomicaMoral.setIdOrigenRecursos(economicos.getIdOrigenRecursos());
			infEconomicaMoral.setNumEmpleados(economicos.getNumEmpleados());
			infEconomicaMoral.setOtrosPasivos(economicos.getOtrosPasivos());
			infEconomicaMoral.setPasivo(economicos.getPasivo());
			infEconomicaMoral.setPasivoCortoPlazo(economicos.getPasivoCortoPlazo());
			infEconomicaMoral.setPasivoLargoPlazo(economicos.getPasivoLargoPlazo());
			infEconomicaMoral.setProveedores(economicos.getProveedores());
			infEconomicaMoral.setUtilidadOperativaActual(economicos.getUtilidadOperativaActual());
			infEconomicaMoral.setUtilidadOperativaAnterior(economicos.getUtilidadOperativaAnterior());
			infEconomicaMoral.setUtilidadUltimoEjercicio(economicos.getUtilidadUltimoEjercicio());
			infEconomicaMoral.setValorCapacidadPago(economicos.getValorCapacidadPago());
			guardar(infEconomicaMoral);
			
			
//			Long idRefComercial = getMaxID(RefComerciales.class, "idRefComercial");
//			RefComerciales refComerciales = new RefComerciales();
//			refComerciales.setIdRefComercial(idRefComercial);
//			refComerciales.setCatRelacionesComerciales(new CatRelacionesComerciales(accionistas.getCveRelacionComercial()));
//			refComerciales.setRazonSocial(accionistas.getRazonSocialRefComercial());
//			guardar(refComerciales);
			

			Fisicas fisicasAccionista =  new Fisicas();
			Fisicas fisicasAccionistaConsulta =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", accionistas.getRfcAccionista().trim());
			
			if(fisicasAccionistaConsulta == null) {
				
				String paternoMayusculasAccionistas = "";
				if(accionistas.getPaternoAccionista() != null) {
					paternoMayusculasAccionistas = (accionistas.getPaternoAccionista()==null?"":accionistas.getPaternoAccionista().toUpperCase());
				}
				String maternoMayusculasAccionistas = "";
				if(accionistas.getMaternoAccionista() != null) {
					maternoMayusculasAccionistas = (accionistas.getMaternoAccionista()==null?"":accionistas.getMaternoAccionista().toUpperCase());
				}
				String nombreMayusculasAccionistas = "";
				if(accionistas.getNombreAccionista() != null) {
					nombreMayusculasAccionistas = (accionistas.getNombreAccionista()==null?"":accionistas.getNombreAccionista().toUpperCase());
				}
				fisicasAccionista.setPaterno(paternoMayusculasAccionistas);
				fisicasAccionista.setMaterno(maternoMayusculasAccionistas);
				fisicasAccionista.setNombre(nombreMayusculasAccionistas);
				fisicasAccionista.setFechaNacimiento(accionistas.getFechaNacimientoAccionista());
				fisicasAccionista.setRfc(accionistas.getRfcAccionista().trim());
				fisicasAccionista.setActividad(2);
				fisicasAccionista.setCatClavesBanxico(new CatClavesBanxico(0L));
				fisicasAccionista.setIdPersona(idPersonaAccionista);
				guardar(fisicasAccionista);
			}else {
				idPersonaAccionista = fisicasAccionistaConsulta.getIdPersona();
			}
				
			Long idProsAccionista = getMaxID(FmatfTProspectosAccionistas.class, "idProsAccionista");
			FmatfTProspectosAccionistas fmatfTProspectosAccionistas = new FmatfTProspectosAccionistas();
			
			fmatfTProspectosAccionistas.setCargoPublico(accionistas.getCargoPublico());
			fmatfTProspectosAccionistas.setFmatfTCatCargoPuestoReal(null);
			fmatfTProspectosAccionistas.setFmatfTRegimenAccionista(null);
			fmatfTProspectosAccionistas.setIdProsAccionista(idProsAccionista);
			fmatfTProspectosAccionistas.setParticipacionMonto(accionistas.getParticipacionMonto());
			fmatfTProspectosAccionistas.setParticipacionPorcentaje(accionistas.getParticipacionPorcentaje());
			guardar(fmatfTProspectosAccionistas);
			
			/////////////////////////////////////////////
			Long idProsFisicoAval = null;
			if(activarAval) {
				idProsFisicoAval = getMaxID(ProspectosFisicos.class, "idProsFisico");
				ProspectosFisicos prospectosFisicosAval = new ProspectosFisicos();
				prospectosFisicosAval.setSexo(generalesAval.getSexoAval());
				prospectosFisicosAval.setDependientes(generalesAval.getDependienteAval());
				String curpAval = generalesAval.getCurpAval().toUpperCase();
				prospectosFisicosAval.setCurp(curpAval.trim());
				prospectosFisicosAval.setCatEstudios(new CatEstudios(generalesAval.getCveGradoEstudiosAval()));
				prospectosFisicosAval.setCorreo(generalesAval.getEmailAval());
				prospectosFisicosAval.setCatEstados(new CatEstados(generalesAval.getCveEstadoAval()));
				prospectosFisicosAval.setCatEstadosCivil(new CatEstadosCivil(generalesAval.getCveEdoCivilAval()));
				
				CatNacionalidades catNacionalidadesAval = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", generalesAval.getCveNacionalidadAval());

				prospectosFisicosAval.setCatNacionalidades(new CatNacionalidades(catNacionalidadesAval.getCveNacionalidad()));
				prospectosFisicosAval.setCatSituacionVivienda(new CatSituacionVivienda(generalesAval.getCveViviendaAval()));
				if(generalesAval.getCargoAval() != null) {
					prospectosFisicosAval.setCargoPublico(("null".equals(generalesAval.getCargoAval())?"":generalesAval.getCargoAval()));
				}
				prospectosFisicosAval.setCatProfesiones(new CatProfesiones(laboralesAval.getCveProfesionAval()));
				prospectosFisicosAval.setInicioLaboral(laboralesAval.getInicioLaboralAval());
				prospectosFisicosAval.setContratoActual(laboralesAval.getFechaContratoActualAval());
				
				prospectosFisicosAval.setNumeroIdentificacion(documentosAval.getNumeroIdentificacionAval());
				prospectosFisicosAval.setFechaIdentificacionExpirada(documentosAval.getFechaExpiracionAval());
				guardar(prospectosFisicosAval);
			}
			/////////////////////////////////////////////
			
			Long idDomicilio = 0L;
		
			idDomicilio = getMaxID(Domicilios.class, "idDomicilio");
			Domicilios domicilios = new Domicilios();
			domicilios.setIdDomicilio(idDomicilio);
			domicilios.setCalle(generales.getNombreCalle());
			domicilios.setNumeroExt(generales.getNumExterno());
			domicilios.setNumeroInt(generales.getNumInterno());
			if(generales.getNumInterno() != null) {
				domicilios.setNumeroInt(("null".equals(generales.getNumInterno())?"":generales.getNumInterno()));
			}
			domicilios.setAniosResidencia(null);
			domicilios.setMesesResidencia(null);
			domicilios.setCatTiposCalle(new CatTiposCalle(generales.getCveTipoCalle()));
			
			if(coloniaValidaGenerales) {
				String asenta = "";
				String cp = "";
				Long cveCiudad = 0L;
				Long cveEstado = 0L;
				
				List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
				if(!cpList.isEmpty()) {
					for (Cp element : cpList) {
						List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
						
						if(!catCiudadesList.isEmpty()) {
							for (CatCiudades elementDos : catCiudadesList) {
								cveCiudad = elementDos.getCveCiudad();
								asenta = element.getIdCp().toString();
								cp = element.getCp();
								cveEstado = element.getCatEstados().getCveEstado();
								break;
							}
						}
					}
				}
			
				domicilios.setColonia(asenta);
				domicilios.setCp(cp);
				domicilios.setCatCiudades(new CatCiudades(cveCiudad));
				domicilios.setCatEstados(new CatEstados(cveEstado));
			}
			domicilios.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generales.getIdTiposDomicilios()));
			guardar(domicilios);
				
			/////////////////////////////////////////////	
			Long idDomicilioAval = null;
			if(activarAval) {
				idDomicilioAval = getMaxID(Domicilios.class, "idDomicilio");
				Domicilios domiciliosAval = new Domicilios();
				domiciliosAval.setIdDomicilio(idDomicilioAval);
				domiciliosAval.setCalle(generalesAval.getNombreCalleAval());
				domiciliosAval.setNumeroExt(generalesAval.getNumExternoAval());
				domiciliosAval.setNumeroInt(generalesAval.getNumInternoAval());
				if(generalesAval.getNumInternoAval() != null) {
					domiciliosAval.setNumeroInt(("null".equals(generalesAval.getNumInternoAval())?"":generalesAval.getNumInternoAval()));
				}
				domiciliosAval.setAniosResidencia(generalesAval.getAntiguedadAniosAval());
				domiciliosAval.setMesesResidencia(generalesAval.getAntiguedadMesesAval());
				domiciliosAval.setCatTiposCalle(new CatTiposCalle(generalesAval.getCveTipoCalleAval()));
				
				if(coloniaValidaGeneralesAval) {
					String asentaAval = "";
					String cpAval = "";
					Long cveCiudadAval = 0L;
					Long cveEstadoAval = 0L;
					
					List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
					if(!cpListAval.isEmpty()) {
						for (Cp element : cpListAval) {
							List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
							
							if(!catCiudadesListAval.isEmpty()) {
								for (CatCiudades elementDos : catCiudadesListAval) {
									cveCiudadAval = elementDos.getCveCiudad();
									asentaAval = element.getIdCp().toString();
									cpAval = element.getCp();
									cveEstadoAval = element.getCatEstados().getCveEstado();
									break;
								}
							}
						}
					}
				
					domiciliosAval.setColonia(asentaAval);
					domiciliosAval.setCp(cpAval);
					domiciliosAval.setCatCiudades(new CatCiudades(cveCiudadAval));
					domiciliosAval.setCatEstados(new CatEstados(cveEstadoAval));
				}
				domiciliosAval.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generalesAval.getIdTiposDomiciliosAval()));
				guardar(domiciliosAval);
			}
			/////////////////////////////////////////////	
				
				
			Long idTelefono = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonos = new Telefonos();
			telefonos.setIdTelefono(idTelefono);
			telefonos.setLada(generales.getLadaCelular());
			telefonos.setTelefono(generales.getCelularNumero());
			telefonos.setCatTipoTelefonos(new CatTipoTelefonos(3L));
			guardar(telefonos);
			
			/////////////////////////////////////////////
			Long idTelefonoAval = null;
			if(activarAval) {
				idTelefonoAval = getMaxID(Telefonos.class, "idTelefono");
				Telefonos telefonosAval = new Telefonos();
				telefonosAval.setIdTelefono(idTelefonoAval);
				telefonosAval.setLada(generales.getLadaCelular());
				telefonosAval.setTelefono(generales.getCelularNumero());
				telefonosAval.setCatTipoTelefonos(new CatTipoTelefonos(2L));
				guardar(telefonosAval);
			}
			/////////////////////////////////////////////
						
			Long ultimoCveModeloNegativo = 0L;
			List<CatModelos> catModelosList = (List<CatModelos>) findByProperties(CatModelos.class, "id.cveModelo != ? and id.cveModelo = ( select min(cm2.id.cveModelo)  from CatModelos cm2 )", SiafaConstantes.CERO_LONG);
			if(!catModelosList.isEmpty()) {
				for (CatModelos element : catModelosList) {
					ultimoCveModeloNegativo = element.getId().getCveModelo();
					ultimoCveModeloNegativo = ultimoCveModeloNegativo - 1L;
					break;
				}
			}
			
			CatModelos catModelosNuevo = new CatModelos();
			catModelosNuevo.setId(new CatModelosId(ultimoCveModeloNegativo,new CatMarcas(-64L),2025L,new CatTiposRamo(406L) ));
			catModelosNuevo.setDescripcion("MODELO_PANEL_MORAL_"+generales.getLd()+"_"+idProsOper);
			guardar(catModelosNuevo);
			
			FmatFTCatModeloBroker fmatFTCatModeloBrokerNuevo = new FmatFTCatModeloBroker();
			fmatFTCatModeloBrokerNuevo.setIdDescripcion("999999999999");
			fmatFTCatModeloBrokerNuevo.setIdTipo(999L);
			fmatFTCatModeloBrokerNuevo.setId(new FmatFTCatModeloBrokerId());
			fmatFTCatModeloBrokerNuevo.getId().setCatModelos(catModelosNuevo);
			fmatFTCatModeloBrokerNuevo.getId().setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
			guardar(fmatFTCatModeloBrokerNuevo);
			
			Long idVehiculo = getMaxID(Vehiculos.class, "idVehiculo");
			Vehiculos vehiculos = new Vehiculos();
			vehiculos.setIdVehiculo(idVehiculo);
			vehiculos.setUsado(vehiculo.getNuevoUsado());
			vehiculos.setFechaFactura((vehiculo.getNuevoUsado()=="S"?new Date():null));
			
			RelUsuarioNivel relUsuarioNivel =(RelUsuarioNivel) findUniqueByProperties(RelUsuarioNivel.class, "idDatosPerNivel = ?", generales.getIdDatosPerNivel());
			vehiculos.setUsuario(relUsuarioNivel.getCatUsuarios().getUsuario());
			vehiculos.setFechaCambio(new Date());
			vehiculos.setCatModelos(catModelosNuevo);
		
			if(new Long(401).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
				vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(1L));
			}else if(new Long(405).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
				vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(12L));
			}else if(new Long(406).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
				vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(14L));
				vehiculos.getCatTipoVehiculo().setCatTiposRamo(new CatTiposRamo(406L));
			}
			
			vehiculos.setCatCiudades(new CatCiudades(9011L));
			vehiculos.setCatEstados(new CatEstados(9L));
			vehiculos.setCveUsoVehiculo(vehiculo.getCveUsoVehiculo());
			vehiculos.setSerie("00000000000000000");
			vehiculos.setNumMotor("00000000000000000");
			vehiculos.getCatModelos().setDescripcion("MODELO_PANEL_MORAL_"+generales.getLd()+"_"+idProsOper);
			guardar(vehiculos);
			
			/////////////////////////////////////////////////
			Long idEmpleoAval = null;
			Long idDomicilioEmpleoAval = null;
			Long idTelefonoEmpleoAval = null;
			
			if(activarAval) {
				idEmpleoAval = getMaxID(Empleos.class, "idEmpleo");;
				Empleos empleosAval = new Empleos();
				empleosAval.setIdEmpleo(idEmpleoAval);
				empleosAval.setNombre(laboralesAval.getEmpresaAval());
				empleosAval.setEmail(laboralesAval.getEmailAval());
				empleosAval.setPaginaWeb(null);
				empleosAval.setAniosLaborados(laboralesAval.getAntiguedadAniosLaboralesAval());
				empleosAval.setPuesto(laboralesAval.getPuestoAval());
				empleosAval.setGiro(laboralesAval.getActividadPrincipalAval());
				empleosAval.setCatTiposContrato(new CatTiposContrato(laboralesAval.getCveContratoAval()));
				empleosAval.setCatActividades(new CatActividades(laboralesAval.getCveActividadAval()));
				empleosAval.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(laboralesAval.getIdClienteEmpleadoAval()));
				empleosAval.setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(laboralesAval.getIdCatSectorEmpresaAval()));
				empleosAval.setMesesLaborados(laboralesAval.getAntiguedadMesesLaboralesAval());
				empleosAval.setNombreJefeInmediato(null);
				empleosAval.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(laboralesAval.getIdEmpleoInegiAval()));
				empleosAval.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(laboralesAval.getIdActividadEcoCnbvAval()));
				empleosAval.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(laboralesAval.getIdRegimenFiscalAval()));
				
				if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Arrendamiento).equals(laboralesAval.getIdRegimenFiscalAval())
						|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(laboralesAval.getIdRegimenFiscalAval())
						|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Coordinados).equals(laboralesAval.getIdRegimenFiscalAval())
						|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(laboralesAval.getIdRegimenFiscalAval())){
					empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));
	
				}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Demas_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(laboralesAval.getIdRegimenFiscalAval()) || 
						new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(laboralesAval.getIdRegimenFiscalAval()) || 
						new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(laboralesAval.getIdRegimenFiscalAval())){
					empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));
	
				}
				guardar(empleosAval);
				
				idDomicilioEmpleoAval = getMaxID(Domicilios.class, "idDomicilio");
				Domicilios domiciliosEmpleoAval = new Domicilios();
				domiciliosEmpleoAval.setIdDomicilio(idDomicilioEmpleoAval);
				domiciliosEmpleoAval.setCalle(laboralesAval.getNombreCalleLaboralesAval());
				domiciliosEmpleoAval.setNumeroExt(laboralesAval.getNumExternoLaboralesAval());
				if(laboralesAval.getNumInternoLaboralesAval() != null) {
					domiciliosEmpleoAval.setNumeroInt((laboralesAval.getNumInternoLaboralesAval()=="null"?"":laboralesAval.getNumInternoLaboralesAval()));
				}
				domiciliosEmpleoAval.setAniosResidencia(laboralesAval.getAntiguedadAniosLaboralesAval());
				domiciliosEmpleoAval.setMesesResidencia(laboralesAval.getAntiguedadMesesLaboralesAval());
				domiciliosEmpleoAval.setCatTiposCalle(new CatTiposCalle(laboralesAval.getCveTipoCalleLaboralesAval()));
				
				if(coloniaValidaLaboralesAval) {
						String asentaEmpleoAval = "";
						String cpEmpleoAval = "";
						Long cveCiudadEmpleoAval = 0L;
						Long cveEstadoEmpleoAval = 0L;
						
						List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
								laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
						if(!cpListEmpleoAval.isEmpty()) {
							for (Cp element : cpListEmpleoAval) {
								List<CatCiudades> catCiudadesListEmpleoAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
										element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
								
								if(!catCiudadesListEmpleoAval.isEmpty()) {
									for (CatCiudades elementDos : catCiudadesListEmpleoAval) {
										cveCiudadEmpleoAval = elementDos.getCveCiudad();
										asentaEmpleoAval = element.getIdCp().toString();
										cpEmpleoAval = element.getCp();
										cveEstadoEmpleoAval = element.getCatEstados().getCveEstado();
										break;
									}
								}
							}
						}
						domiciliosEmpleoAval.setColonia(asentaEmpleoAval);
						domiciliosEmpleoAval.setCp(cpEmpleoAval);
						domiciliosEmpleoAval.setCatCiudades(new CatCiudades(cveCiudadEmpleoAval));
						domiciliosEmpleoAval.setCatEstados(new CatEstados(cveEstadoEmpleoAval));
	
				}
				guardar(domiciliosEmpleoAval);
	
				idTelefonoEmpleoAval = getMaxID(Telefonos.class, "idTelefono");
				Telefonos telefonosEmpleoAval = new Telefonos();
				telefonosEmpleoAval.setIdTelefono(idTelefonoEmpleoAval);
				telefonosEmpleoAval.setLada(laboralesAval.getLadaOficinaAval());
				telefonosEmpleoAval.setTelefono(laboralesAval.getOficinaNumeroAval());
				telefonosEmpleoAval.setExtension(laboralesAval.getOficinaExtAval());
				telefonosEmpleoAval.setCatTipoTelefonos(new CatTipoTelefonos(2L));
				guardar(telefonosEmpleoAval);
			}
			
			/////////////////////////////////////////////
			Long idIefAval = null;
			if(activarAval) {
				idIefAval = getMaxID(InfEconomicaFisica.class, "idIef");
				InfEconomicaFisica infEconomicaFisicaAval = new InfEconomicaFisica();
				infEconomicaFisicaAval.setIdIef(idIefAval);
				//infEconomicaFisica.setDescripcionOrigenRecursos(cpEmpleo);
				//infEconomicaFisica.setDetalleOrigenOtros(cpEmpleo);
				infEconomicaFisicaAval.setEfirma(economicosAval.getEfirmaAval());
				infEconomicaFisicaAval.setEgresoBienRaiz(economicosAval.getEgresoAlquilerHipotecaAval());
				infEconomicaFisicaAval.setEgresoFijo(economicosAval.getEgresoMensualFijoAval());
				infEconomicaFisicaAval.setIdOrigenRecursos(economicosAval.getIdOrigenRecursosAval());
				infEconomicaFisicaAval.setIngresoBienRaiz(economicosAval.getVariableAval());
				infEconomicaFisicaAval.setIngresoBienRaizConcepto(economicosAval.getConceptoVariableAval());
				infEconomicaFisicaAval.setIngresoBruto(economicosAval.getBrutoAval());
				infEconomicaFisicaAval.setIngresoFijo(economicosAval.getNetoAval());
				infEconomicaFisicaAval.setIngresoOtroConcepto(economicosAval.getConceptoOtrosIngresosAval());
				infEconomicaFisicaAval.setOtroIngreso(economicosAval.getOtrosIngresosAval());
				infEconomicaFisicaAval.setPatrimonio(economicosAval.getValorPatrimonioAval());
				infEconomicaFisicaAval.setPatrimonioConcepto(economicosAval.getValorPatrimonioDescripcionAval());
				infEconomicaFisicaAval.setVehiculoModelo(economicosAval.getVehiculoPropioDescripcionAval());
				infEconomicaFisicaAval.setVehiculoSn(economicosAval.getVehiculoPropioAval());
				guardar(infEconomicaFisicaAval);
			}
			/////////////////////////////////////////////
			
			Long idRefPersonalesParentesco = null;
			if(activarAval) {
				idRefPersonalesParentesco = getMaxID(RefPersonales.class, "idRefPersonales");
				RefPersonales refPersonalesParentesco = new RefPersonales();
				refPersonalesParentesco.setIdRefPersonales(idRefPersonalesParentesco);
				refPersonalesParentesco.setAniosConocer(null);
				refPersonalesParentesco.setCatParentescos(new CatParentescos(generalesAval.getCveParentescoAval()));
				refPersonalesParentesco.setMaterno(generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
				refPersonalesParentesco.setNombre(generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
				refPersonalesParentesco.setPaterno(generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
				guardar(refPersonalesParentesco);
			}
			
			
			
			CatTarifas catTarifas = new CatTarifas();
			catTarifas.setAntiguedad(2099L);
			catTarifas.setCatTipoAutoTarifa(new CatTipoAutoTarifa(1L));
			catTarifas.setCatTipoPersonaTarifa(new CatTipoPersonaTarifa(1L));
			//catTarifas.setCveTarifa(idCondicion);
			catTarifas.setFechaFinVigencia(Parser.mkDate("01/01/2000"));
			catTarifas.setFechaInicioVigencia(Parser.mkDate("01/01/2000"));
			catTarifas.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(1L));
			catTarifas.setFmatfTCatEstatusTarifa(new FmatfTCatEstatusTarifa(1L));
			catTarifas.setFmatFtCatTipoPolizaTarifa(new FmatFtCatTipoPolizaTarifa(1L,"Plan Anual","S","N","N"));
			catTarifas.setNombre("TARIFA_PANEL_SOLAR_"+generales.getLd()+"_"+idProsOper);
			guardar(catTarifas);
			
			CondicionesTarifa condicionesTarifa = new CondicionesTarifa();
			condicionesTarifa.setCatTarifas(catTarifas);
			condicionesTarifa.setCatTasas(new CatTasas(1L));
			condicionesTarifa.setComisionApertura(0.0);
			condicionesTarifa.setComisionPrescriptor(0.0);
			condicionesTarifa.setComisionUDI(0.0);
			condicionesTarifa.setEnganche(0.0);
			//condicionesTarifa.setIdCondicion(idCotizacion);
			condicionesTarifa.setPlazoFinal(12L);
			condicionesTarifa.setPlazoInicial(84L);
			condicionesTarifa.setSobreTasa(0.0);
			condicionesTarifa.setTasaBase(generales.getTarifa());
			guardar(condicionesTarifa);
			
			
			Long idCotizacion = null;
			idCotizacion = getMaxID(Cotizaciones.class, "idCotizacion");
			Cotizaciones cotizaciones = new Cotizaciones();
			
			cotizaciones.setCat(generales.getCatOrigen());
			//cotizaciones.setCatBancos(null);
			cotizaciones.setCatIva(new CatIva(5L));
			//cotizaciones.setCatTiposContrato(null);
			//cotizaciones.setCatTiposCuenta(null);
			cotizaciones.setCatTiposMoneda(new CatTiposMoneda(1L));
			//cotizaciones.setComisionInteresTotal(null);
			//cotizaciones.setComisionIvaTotal(null);
			cotizaciones.setCondicionesTarifa(condicionesTarifa);
			//cotizaciones.setDomiciliado(curp);
			//cotizaciones.setEjecutivoC(curp);
			cotizaciones.setEnganche(0.0);
			cotizaciones.setFechaFin(new Date());
			cotizaciones.setFechaInicio(new Date());
			//cotizaciones.setFechaInicioCarencia(null);
			cotizaciones.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
			cotizaciones.setIdCotizacion(idCotizacion);
			cotizaciones.setMensualidad(generales.getMensualidadOrigen());
			cotizaciones.setNumCuenta("");
			//cotizaciones.setOriginalComisionInteres(null);
			//cotizaciones.setOriginalComisionIva(null);
			cotizaciones.setPlazo(generales.getPlazoNuevo());
			//cotizaciones.setPlazoCarencia(idCotizacion);
			//cotizaciones.setRegionalCi(curp);
			//cotizaciones.setResidenciaMovtosCotizacions(null);
			//cotizaciones.setSucursalCi(curp);
			//cotizaciones.setTipoCotizacion(curp);
			//cotizaciones.setTitularCuenta(curp);
			cotizaciones.setValorVehiculo(generales.getValorVehiculo());
			//cotizaciones.setVariantesConfianzas(null);
			//cotizaciones.setVariantesExtras(null);
			cotizaciones.setVendedor("X");
			guardar(cotizaciones);
			
			ResidenciaMovtosCotizacion residenciaMovtosCotizacion = new ResidenciaMovtosCotizacion();
			residenciaMovtosCotizacion.setMonto(generales.getImporteFinanciarNuevo());
			residenciaMovtosCotizacion.setCatFormaLiquidacion(new CatFormaLiquidacion(1L));
			residenciaMovtosCotizacion.setId(new ResidenciaMovtosCotizacionId(new CatOpcionesAccesorios(1L),new Cotizaciones(idCotizacion)));
			guardar(residenciaMovtosCotizacion);
			
			CatProveedores catProveedores =  (CatProveedores) findUniqueByProperties(CatProveedores.class, "idProveedor = ? ", 2796L);
			RelPagoProveedor relPagoProveedor = new RelPagoProveedor();
			relPagoProveedor.setId(new RelPagoProveedorId());
			relPagoProveedor.getId().setCatProveedores(catProveedores);
			relPagoProveedor.getId().setResidenciaMovtosCotizacion(residenciaMovtosCotizacion);
			guardar(relPagoProveedor);
			
			Prospecto prospectoProsMorales = new Prospecto();
			prospectoProsMorales.setId(new ProspectoId());
			prospectoProsMorales.getId().setCatPersonas(new CatPersonas(2L));
			prospectoProsMorales.getId().setCatAccesorios(new CatAccesorios(9L));
			prospectoProsMorales.getId().setIdPersona(idPersona);
			prospectoProsMorales.getId().setIdAccesorio(idProsMoral);
			prospectoProsMorales.getId().setCatRoles(new CatRoles(1L));
			prospectoProsMorales.setStatusActivo("S");
			prospectoProsMorales.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoProsMorales);
			
			Prospecto prospectoJuridico = new Prospecto();
			prospectoJuridico.setId(new ProspectoId());
			prospectoJuridico.getId().setCatPersonas(new CatPersonas(2L));
			prospectoJuridico.getId().setCatAccesorios(new CatAccesorios(12L));
			prospectoJuridico.getId().setIdPersona(idPersona);
			prospectoJuridico.getId().setIdAccesorio(idInfJuridica);
			prospectoJuridico.getId().setCatRoles(new CatRoles(1L));
			prospectoJuridico.setStatusActivo("S");
			prospectoJuridico.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoJuridico);
			
			Prospecto prospectoEconomicaMoral = new Prospecto();
			prospectoEconomicaMoral.setId(new ProspectoId());
			prospectoEconomicaMoral.getId().setCatPersonas(new CatPersonas(2L));
			prospectoEconomicaMoral.getId().setCatAccesorios(new CatAccesorios(15L));
			prospectoEconomicaMoral.getId().setIdPersona(idPersona);
			prospectoEconomicaMoral.getId().setIdAccesorio(idIem);
			prospectoEconomicaMoral.getId().setCatRoles(new CatRoles(1L));
			prospectoEconomicaMoral.setStatusActivo("S");
			prospectoEconomicaMoral.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoEconomicaMoral);
			
//			Prospecto prospectoRefComerciales = new Prospecto();
//			prospectoRefComerciales.setId(new ProspectoId());
//			prospectoRefComerciales.getId().setCatPersonas(new CatPersonas(1L));
//			prospectoRefComerciales.getId().setCatAccesorios(new CatAccesorios(20L));
//			prospectoRefComerciales.getId().setIdPersona(idPersona);
//			prospectoRefComerciales.getId().setIdAccesorio(idRefComercial);
//			prospectoRefComerciales.getId().setCatRoles(new CatRoles(1L));
//			prospectoRefComerciales.setStatusActivo("S");
//			prospectoRefComerciales.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
//			guardar(prospectoRefComerciales);
			
			Prospecto prospectoAccionista = new Prospecto();
			prospectoAccionista.setId(new ProspectoId());
			prospectoAccionista.getId().setCatPersonas(new CatPersonas(1L));
			prospectoAccionista.getId().setCatAccesorios(new CatAccesorios(23L));
			prospectoAccionista.getId().setIdPersona(idPersonaAccionista);
			prospectoAccionista.getId().setIdAccesorio(idProsAccionista);
			prospectoAccionista.getId().setCatRoles(new CatRoles(11L));
			prospectoAccionista.setStatusActivo("S");
			prospectoAccionista.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoAccionista);
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoProsFisicoAval = new Prospecto();
				prospectoProsFisicoAval.setId(new ProspectoId());
				prospectoProsFisicoAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoProsFisicoAval.getId().setCatAccesorios(new CatAccesorios(4L));
				prospectoProsFisicoAval.getId().setIdPersona(idPersonaAval);
				prospectoProsFisicoAval.getId().setIdAccesorio(idProsFisicoAval);
				prospectoProsFisicoAval.getId().setCatRoles(new CatRoles(2L));
				prospectoProsFisicoAval.setStatusActivo("S");
				prospectoProsFisicoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoProsFisicoAval);
			}
			////////////////////////////////
			
			Prospecto prospectoDomicilio = new Prospecto();
			prospectoDomicilio.setId(new ProspectoId());
			prospectoDomicilio.getId().setCatPersonas(new CatPersonas(2L));
			prospectoDomicilio.getId().setCatAccesorios(new CatAccesorios(1L));
			prospectoDomicilio.getId().setIdPersona(idPersona);
			prospectoDomicilio.getId().setIdAccesorio(idDomicilio);
			prospectoDomicilio.getId().setCatRoles(new CatRoles(1L));
			prospectoDomicilio.setStatusActivo("S");
			prospectoDomicilio.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDomicilio);	
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoDomicilioAval = new Prospecto();
				prospectoDomicilioAval.setId(new ProspectoId());
				prospectoDomicilioAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoDomicilioAval.getId().setCatAccesorios(new CatAccesorios(1L));
				prospectoDomicilioAval.getId().setIdPersona(idPersonaAval);
				prospectoDomicilioAval.getId().setIdAccesorio(idDomicilioAval);
				prospectoDomicilioAval.getId().setCatRoles(new CatRoles(2L));
				prospectoDomicilioAval.setStatusActivo("S");
				prospectoDomicilioAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoDomicilioAval);
			}
			////////////////////////////////
			
			Prospecto prospectoTelefono = new Prospecto();
			prospectoTelefono.setId(new ProspectoId());
			prospectoTelefono.getId().setCatPersonas(new CatPersonas(2L));
			prospectoTelefono.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefono.getId().setIdPersona(idPersona);
			prospectoTelefono.getId().setIdAccesorio(idTelefono);
			prospectoTelefono.getId().setCatRoles(new CatRoles(1L));
			prospectoTelefono.setStatusActivo("S");
			prospectoTelefono.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefono);
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoTelefonoAval = new Prospecto();
				prospectoTelefonoAval.setId(new ProspectoId());
				prospectoTelefonoAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoTelefonoAval.getId().setCatAccesorios(new CatAccesorios(2L));
				prospectoTelefonoAval.getId().setIdPersona(idPersonaAval);
				prospectoTelefonoAval.getId().setIdAccesorio(idTelefonoAval);
				prospectoTelefonoAval.getId().setCatRoles(new CatRoles(2L));
				prospectoTelefonoAval.setStatusActivo("S");
				prospectoTelefonoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoTelefonoAval);
			}
			//////////////////////////////// VEHICULO Y COTIZACION
			
			//if(fmatFTCatModeloBroker != null) {
				Prospecto prospectoVehiculo = new Prospecto();
				prospectoVehiculo.setId(new ProspectoId());
				prospectoVehiculo.getId().setCatPersonas(new CatPersonas(1L));
				prospectoVehiculo.getId().setCatAccesorios(new CatAccesorios(14L));
				prospectoVehiculo.getId().setIdPersona(idPersona);
				prospectoVehiculo.getId().setIdAccesorio(idVehiculo);
				prospectoVehiculo.getId().setCatRoles(new CatRoles(1L));
				prospectoVehiculo.setStatusActivo("S");
				prospectoVehiculo.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoVehiculo);
			//}	
			
			Prospecto prospectoCotizacion = new Prospecto();
			prospectoCotizacion.setId(new ProspectoId());
			prospectoCotizacion.getId().setCatPersonas(new CatPersonas(1L));
			prospectoCotizacion.getId().setCatAccesorios(new CatAccesorios(8L));
			prospectoCotizacion.getId().setIdPersona(idVehiculo);
			prospectoCotizacion.getId().setIdAccesorio(idCotizacion);
			prospectoCotizacion.getId().setCatRoles(new CatRoles(8L));
			prospectoCotizacion.setStatusActivo("S");
			prospectoCotizacion.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoCotizacion);
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoEmpleosAval = new Prospecto();
				prospectoEmpleosAval.setId(new ProspectoId());
				prospectoEmpleosAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(3L));
				prospectoEmpleosAval.getId().setIdPersona(idPersonaAval);
				prospectoEmpleosAval.getId().setIdAccesorio(idEmpleoAval);
				prospectoEmpleosAval.getId().setCatRoles(new CatRoles(2L));
				prospectoEmpleosAval.setStatusActivo("S");
				prospectoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoEmpleosAval);
				
				Prospecto prospectoDomicilioEmpleosAval = new Prospecto();
				prospectoDomicilioEmpleosAval.setId(new ProspectoId());
				prospectoDomicilioEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
				prospectoDomicilioEmpleosAval.getId().setCatAccesorios(new CatAccesorios(1L));
				prospectoDomicilioEmpleosAval.getId().setIdPersona(idEmpleoAval);
				prospectoDomicilioEmpleosAval.getId().setIdAccesorio(idDomicilioEmpleoAval);
				prospectoDomicilioEmpleosAval.getId().setCatRoles(new CatRoles(6L));
				prospectoDomicilioEmpleosAval.setStatusActivo("S");
				prospectoDomicilioEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoDomicilioEmpleosAval);				
				
				Prospecto prospectoTelefonoEmpleosAval = new Prospecto();
				prospectoTelefonoEmpleosAval.setId(new ProspectoId());
				prospectoTelefonoEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
				prospectoTelefonoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(2L));
				prospectoTelefonoEmpleosAval.getId().setIdPersona(idEmpleoAval);
				prospectoTelefonoEmpleosAval.getId().setIdAccesorio(idTelefonoEmpleoAval);
				prospectoTelefonoEmpleosAval.getId().setCatRoles(new CatRoles(6L));
				prospectoTelefonoEmpleosAval.setStatusActivo("S");
				prospectoTelefonoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoTelefonoEmpleosAval);
			}
			
			////////////////////////////////
			if(activarAval){
				Prospecto prospectoEconomicaAval = new Prospecto();
				prospectoEconomicaAval.setId(new ProspectoId());
				prospectoEconomicaAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoEconomicaAval.getId().setCatAccesorios(new CatAccesorios(6L));
				prospectoEconomicaAval.getId().setIdPersona(idPersonaAval);
				prospectoEconomicaAval.getId().setIdAccesorio(idIefAval);
				prospectoEconomicaAval.getId().setCatRoles(new CatRoles(2L));
				prospectoEconomicaAval.setStatusActivo("S");
				prospectoEconomicaAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoEconomicaAval);
			}
			////////////////////////////////
			
			
			Prospecto prospectoDocumentos = new Prospecto();
			prospectoDocumentos.setId(new ProspectoId());
			prospectoDocumentos.getId().setCatPersonas(new CatPersonas(2L));
			prospectoDocumentos.getId().setCatAccesorios(new CatAccesorios(10L));
			prospectoDocumentos.getId().setIdPersona(idPersona);
			prospectoDocumentos.getId().setIdAccesorio(documentos.getIdDocumento());
			prospectoDocumentos.getId().setCatRoles(new CatRoles(1L));
			prospectoDocumentos.setStatusActivo("S");
			prospectoDocumentos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDocumentos);
			
			if(activarAval){
				Prospecto prospectoDocumentosAval = new Prospecto();
				prospectoDocumentosAval.setId(new ProspectoId());
				prospectoDocumentosAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoDocumentosAval.getId().setCatAccesorios(new CatAccesorios(10L));
				prospectoDocumentosAval.getId().setIdPersona(idPersonaAval);
				prospectoDocumentosAval.getId().setIdAccesorio(documentosAval.getIdDocumentoAval());
				prospectoDocumentosAval.getId().setCatRoles(new CatRoles(2L));
				prospectoDocumentosAval.setStatusActivo("S");
				prospectoDocumentosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoDocumentosAval);
			}
			
			if(activarAval) {
				Prospecto prospectoParentesco = new Prospecto();
				prospectoParentesco.setId(new ProspectoId());
				prospectoParentesco.getId().setCatPersonas(new CatPersonas(1L));
				prospectoParentesco.getId().setCatAccesorios(new CatAccesorios(17L));
				prospectoParentesco.getId().setIdPersona(idPersonaAval);
				prospectoParentesco.getId().setIdAccesorio(idRefPersonalesParentesco);
				prospectoParentesco.getId().setCatRoles(new CatRoles(2L));
				prospectoParentesco.setStatusActivo("S");
				prospectoParentesco.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoParentesco);
			}
			
			
			FmatFtPanelControl fmatFtPanelControl = (FmatFtPanelControl) findUniqueByProperties(FmatFtPanelControl.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			if(fmatFtPanelControl != null) {

				fmatFtPanelControl.setFecha(new Date());
				fmatFtPanelControl.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatFtPanelControl.setLdVinculado(generales.getLd());
				
				fmatFtPanelControl.setAseguradoraAutoOrigen(generales.getAseguradoraAuto());
				fmatFtPanelControl.setAseguradoraVidaOrigen("");
				fmatFtPanelControl.setSeguroAutoOrigen(generales.getSeguroAuto());
				fmatFtPanelControl.setSeguroVidaOrigen(0.0);
				fmatFtPanelControl.setPlazoOriginal(generales.getPlazoOriginal());
				fmatFtPanelControl.setImporteFinanciarOrigen(generales.getImporteFinanciarOriginal());
				fmatFtPanelControl.setFechaFirma(Parser.mkDate(generales.getFechaFirma()));
				guardar(fmatFtPanelControl);
			}else {
				
				FmatFtPanelControl fmatFtPanelControlNuevo = new FmatFtPanelControl();
				fmatFtPanelControlNuevo.setFecha(new Date());
				fmatFtPanelControlNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatFtPanelControlNuevo.setLdVinculado(generales.getLd());
				
				fmatFtPanelControlNuevo.setAseguradoraAutoOrigen(generales.getAseguradoraAuto());
				fmatFtPanelControlNuevo.setAseguradoraVidaOrigen("");
				fmatFtPanelControlNuevo.setSeguroAutoOrigen(Parser.round2(generales.getSeguroAuto()));
				fmatFtPanelControlNuevo.setSeguroVidaOrigen(0.0);
				fmatFtPanelControlNuevo.setPlazoOriginal(generales.getPlazoOriginal());
				fmatFtPanelControlNuevo.setImporteFinanciarOrigen(Parser.round2(generales.getImporteFinanciarOriginal()));
				fmatFtPanelControlNuevo.setFechaFirma(Parser.mkDate(generales.getFechaFirma()));
				guardar(fmatFtPanelControlNuevo);
			}		
			System.out.println("LD: "+generales.getLd());
			
			respuestaArray[0] = idProsOper.toString();
			respuestaArray[1] = faltantesDatosGenerales;
			respuestaArray[2] = faltantesDatosLaborales;
			respuestaArray[3] = faltantesDatosEconomicos;
			respuestaArray[4] = faltantesDatosPersonalesUno;
			respuestaArray[5] = faltantesDatosPersonalesDos;
			respuestaArray[6] = faltantesDatosDocumentos;
			respuestaArray[7] = faltantesDatosVehiculo;
			respuestaArray[8] = faltantesDatosExtranjero;
			respuestaArray[9] = faltantesDatosGeneralesAval;
			respuestaArray[10] = faltantesDatosLaboralesAval;
			respuestaArray[11]= faltantesDatosEconomicosAval;
			respuestaArray[12]= faltantesDatosDocumentosAval;
			respuestaArray[13] = "se guardo la solictud "+idProsOper;
			
			return respuestaArray;
			
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarSolicitudPanelSolar");
			}
	}
		
		
		public String[] guardarSolicitudPanelSolar(final DatosGeneralesPanelBean generales, final DatosLaboralesPanelBean laborales
				, final DatosEconomicosPanelBean economicos, final DatosRefPersonalesUnoPanelBean personalesUno
				, final DatosRefPersonalesDosPanelBean personalesDos
				, final DatosDocumentosPanelBean documentos, final DatosVehiculoPanelBean vehiculo, final DatosExtranjeroPanelBean extranjero
				, final DatosGeneralesAvalPanelBean generalesAval, final DatosLaboralesAvalPanelBean laboralesAval
				, final DatosEconomicosAvalPanelBean economicosAval, final DatosDocumentosAvalPanelBean documentosAval
				, final Boolean activarAval, final Boolean activarExtranjero) 
						throws FinanMadridException {
			log.debug("Cargando guardarSolicitudPanelSolar...");
			try {
			
				String faltantesDatosGenerales = "+FALTANTES_GENERALES: ";
				if(generales.getAntiguedadAnios()==null) {
					faltantesDatosGenerales += " AntiguedadAnios|";
				}
				if(generales.getAntiguedadMeses()==null) {
					faltantesDatosGenerales += "AntiguedadMeses|";
				}	
//				if(generales.getCargo()==null) {
//					faltantesDatosGenerales += "getCargo|";
//				}	
				if(generales.getCelularNumero()==null) {
					faltantesDatosGenerales += "CelularNumero|";
				}	
				if(generales.getClaveCiudad()==null) {
					faltantesDatosGenerales += "ClaveCiudad|";
				}	
				if(generales.getClaveCodigoPostal()==null) {
					faltantesDatosGenerales += "ClaveCodigoPostal|";
				}	
				if(generales.getClaveColonia()==null) {
					faltantesDatosGenerales += "ClaveColonia|";
				}	
				if(generales.getClaveEstado()==null) {
					faltantesDatosGenerales += "ClaveEstado|";
				}	
				Boolean coloniaValidaGenerales = false;
				if(generales.getClaveEstado()!=null && generales.getClaveColonia()!=null && 
						generales.getClaveCodigoPostal()!=null && generales.getClaveCiudad() != null) {

					Long conteoValidador = 0L;
					List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
					if(!cpList.isEmpty()) {
						for (Cp element : cpList) {
							List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
							
							if(!catCiudadesList.isEmpty()) {
								conteoValidador++;
								coloniaValidaGenerales = true;
							}
						}
					}
					if(conteoValidador <= SiafaConstantes.CERO_LONG) {
						faltantesDatosGenerales += "No se encontro colonia|";
					}
				}
				if(generales.getCurp()==null) {
					faltantesDatosGenerales += "Curp|";
				}	
				if(generales.getCveEdoCivil()==null) {
					faltantesDatosGenerales += "CveEdoCivil|";
				}else {
					List<CatEstadosCivil> catEstadosCivilList = (List<CatEstadosCivil>)findByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ",generales.getCveEdoCivil());
					if(catEstadosCivilList.isEmpty()) {
						faltantesDatosGenerales += "CveEdoCivil|";
					}
				}	
				if(generales.getCveEstado()==null) {
					faltantesDatosGenerales += "CveEstado|";
				}else {
					List<CatEstados> catEstadosList = (List<CatEstados>)findByProperties(CatEstados.class, "cveEstado = ? ",generales.getCveEstado());
					if(catEstadosList.isEmpty()) {
						faltantesDatosGenerales += "CveEstado|";
					}
				}
				if(generales.getCveGradoEstudios()==null) {
					faltantesDatosGenerales += "CveGradoEstudios|";
				}else {
					List<CatEstudios> catEstudiosList = (List<CatEstudios>)findByProperties(CatEstudios.class, "cveGradoEstudios = ? ",generales.getCveGradoEstudios());
					if(catEstudiosList.isEmpty()) {
						faltantesDatosGenerales += "CveGradoEstudios|";
					}
				}
				if(generales.getCveNacionalidad()==null) {
					faltantesDatosGenerales += "CveNacionalidad|";
				}else {
					List<CatNacionalidades> catNacionalidadesList = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",generales.getCveNacionalidad());
					if(catNacionalidadesList.isEmpty()) {
						faltantesDatosGenerales += "CveNacionalidad|";
					}
				}	
				if(generales.getCveTipoCalle()==null) {
					faltantesDatosGenerales += "CveTipoCalle|";
				}else {
					List<CatTiposCalle> catSituacionViviendaList = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generales.getCveTipoCalle());
					if(catSituacionViviendaList.isEmpty()) {
						faltantesDatosGenerales += "CveTipoCalle|";
					}
				}
				if(generales.getCveVivienda()==null) {
					faltantesDatosGenerales += "CveVivienda|";
				}else {
					List<CatSituacionVivienda> catSituacionViviendaList = (List<CatSituacionVivienda>)findByProperties(CatSituacionVivienda.class, "cveVivienda = ? ",generales.getCveVivienda());
					if(catSituacionViviendaList.isEmpty()) {
						faltantesDatosGenerales += "CveVivienda|";
					}
				}	
				if(generales.getDependiente()==null) {
					faltantesDatosGenerales += "Dependiente|";
				}	
				if(generales.getEmail()==null) {
					faltantesDatosGenerales += "Email|";
				}	
				if(generales.getFechaNacimiento()==null) {
					faltantesDatosGenerales += "FechaNacimiento|";
				}	
				if(generales.getIdDatosPerNivel()==null) {
					faltantesDatosGenerales += "IdDatosPerNivel|";
				}else {
					List<DatosPerNiveles> datosPerNivelesList = (List<DatosPerNiveles>)findByProperties(DatosPerNiveles.class, "idDatosPerNivel = ? ",generales.getIdDatosPerNivel());
					if(datosPerNivelesList.isEmpty()) {
						faltantesDatosGenerales += "IdDatosPerNivel|";
					}
				}
				if(generales.getIdTiposDomicilios()==null) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}else {
					List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
					if(fmatfTCatTiposDomiciliosList.isEmpty()) {
						faltantesDatosGenerales += "IdTiposDomicilios|";
					}
				}
//				if(generales.getLadaCelular()==null) {
//					faltantesDatosGenerales += "LadaCelular|";
//				}	
//				if(generales.getMaterno()==null) {
//					faltantesDatosGenerales += "getMaterno|";
//				}	
				if(generales.getNombre()==null) {
					faltantesDatosGenerales += "Nombre|";
				}	
				if(generales.getNombreCalle()==null) {
					faltantesDatosGenerales += "NombreCalle|";
				}	
				if(generales.getNumExterno()==null) {
					faltantesDatosGenerales += "NumExterno|";
				}	
//				if(generales.getNumInterno()==null) {
//					faltantesDatosGenerales += "getNumInterno|";
//				}	
				if(generales.getOcupadoCargoSiNo()==null) {
					faltantesDatosGenerales += "OcupadoCargoSiNo|";
				}	
				if(generales.getPaterno()==null) {
					faltantesDatosGenerales += "Paterno|";
				}	
				if(generales.getRfc()==null) {
					faltantesDatosGenerales += "Rfc|";
				}	
				if(generales.getSexo()==null) {
					faltantesDatosGenerales += "Sexo|";
				}else {
					if(!"M".equals(generales.getSexo())) {
						if(!"F".equals(generales.getSexo())) {
							faltantesDatosGenerales += "Sexo|";
						}
					}
				}	
				
				if(generales.getIdTiposDomicilios()==null) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}else {
					List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
					if(fmatfTCatTiposDomiciliosList.isEmpty()) {
						faltantesDatosGenerales += "IdTiposDomicilios|";
					}
				}
				
				
//				if(generales.getCveTarifa()==null) {
//					faltantesDatosGenerales += "CveTarifa|";
//				}else {
//					List<CatTarifas> catTarifasList = (List<CatTarifas>)findByProperties(CatTarifas.class, "cveTarifa = ? ",generales.getCveTarifa());
//					if(catTarifasList.isEmpty()) {
//						faltantesDatosGenerales += "cveTarifa|";
//					}
//				}	
				
				
				if(generales.getPlazoNuevo()==null) {
					faltantesDatosGenerales += "PlazoNuevo|";
				}	
				
				if(generales.getPlazoOriginal()==null) {
					faltantesDatosGenerales += "PlazoOriginal|";
				}
				
				if(generales.getSeguroAuto()==null) {
					faltantesDatosGenerales += "SeguroAuto|";
				}	
				
				if(generales.getSeguroVida()==null) {
					faltantesDatosGenerales += "SeguroVida|";
				}	
				
				if(generales.getAseguradoraAuto()==null) {
					faltantesDatosGenerales += "AseguradoraAuto|";
				}	
				
				if(generales.getLd()==null) {
					faltantesDatosGenerales += "LdAuto|";
				}	
				
				if(generales.getCatOrigen()==null) {
					faltantesDatosGenerales += "CatOrigen|";
				}
				
				if(generales.getMensualidadOrigen()==null) {
					faltantesDatosGenerales += "MensualidadOrigen|";
				}
				
				if(generales.getValorVehiculo()==null) {
					faltantesDatosGenerales += "ValorVehiculo|";
				}
				if(generales.getImporteFinanciarNuevo()==null) {
					faltantesDatosGenerales += "ImporteFinanciarNuevo|";
				}
				
				String faltantesDatosLaborales = "+FALTANTES_LABORALES: ";
				if(laborales.getActividadPrincipal()==null) {
					faltantesDatosLaborales += "ActividadPrincipal|";
				}	
				if(laborales.getAntiguedadAniosLaborales()==null) {
					faltantesDatosLaborales += "AntiguedadAnios|";
				}	
				if(laborales.getAntiguedadMesesLaborales()==null) {
					faltantesDatosLaborales += "AntiguedadMeses|";
				}	
				if(laborales.getClaveCiudadLaborales()==null) {
					faltantesDatosLaborales += "ClaveCiudad|";
				}	
				if(laborales.getClaveCodigoPostalLaborales()==null) {
					faltantesDatosLaborales += "ClaveCodigoPostal|";
				}	
				if(laborales.getClaveColoniaLaborales()==null) {
					faltantesDatosLaborales += "ClaveColonia|";
				}	
				if(laborales.getClaveEstadoLaborales()==null) {
					faltantesDatosLaborales += "ClaveEstado|";
				}	
				Boolean coloniaValidaLaborales = false;
				if(laborales.getClaveEstadoLaborales()!=null && laborales.getClaveColoniaLaborales()!=null && 
						laborales.getClaveCodigoPostalLaborales()!=null && laborales.getClaveCiudadLaborales() != null) {

					Long conteoValidadorLaborales = 0L;
					List<Cp> cpListEmpleo = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							laborales.getClaveCodigoPostalLaborales(),Parser.mkLong(laborales.getClaveEstadoLaborales()),laborales.getClaveColoniaLaborales());
					if(!cpListEmpleo.isEmpty()) {
						for (Cp element : cpListEmpleo) {
							List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),laborales.getClaveCiudadLaborales());
							
							if(!catCiudadesList.isEmpty()) {
								conteoValidadorLaborales++;
								coloniaValidaLaborales = true;
							}
						}
					}
					if(conteoValidadorLaborales <= SiafaConstantes.CERO_LONG) {
						faltantesDatosLaborales += "No se encontro colonia|";
					}
				}
				if(laborales.getCveActividad()==null) {
					faltantesDatosLaborales += "CveActividad|";
				}else {
					List<CatActividades> catActividadesList = (List<CatActividades>)findByProperties(CatActividades.class, "cveActividad = ? ",laborales.getCveActividad());
					if(catActividadesList.isEmpty()) {
						faltantesDatosLaborales += "CveActividad|";
					}
				}	
				if(laborales.getCveContrato()==null) {
					faltantesDatosLaborales += "CveContrato|";
				}else {
					List<CatTiposContrato> catTiposContratoList = (List<CatTiposContrato>)findByProperties(CatTiposContrato.class, "cveContrato = ? ",laborales.getCveContrato());
					if(catTiposContratoList.isEmpty()) {
						faltantesDatosLaborales += "CveContrato|";
					}
				}	
				if(laborales.getCveProfesion()==null) {
					faltantesDatosLaborales += "CveProfesion|";
				}else {
					List<CatProfesiones> catProfesionesList = (List<CatProfesiones>)findByProperties(CatProfesiones.class, "cveProfesion = ? ",laborales.getCveProfesion());
					if(catProfesionesList.isEmpty()) {
						faltantesDatosLaborales += "CveProfesion|";
					}
				}
				if(laborales.getCveTipoCalleLaborales()==null) {
					faltantesDatosLaborales += "CveTipoCalle|";
				}else {
					List<CatTiposCalle> catTiposCalleList = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",laborales.getCveTipoCalleLaborales());
					if(catTiposCalleList.isEmpty()) {
						faltantesDatosLaborales += "CveTipoCalle|";
					}
				}	
				if(laborales.getEmailLaborales()==null) {
					faltantesDatosLaborales += "EmailLaborales|";
				}	
				if(laborales.getEmpresa()==null) {
					faltantesDatosLaborales += "Empresa|";
				}	
				if(laborales.getFechaContratoActual()==null) {
					faltantesDatosLaborales += "FechaContratoActual|";
				}	
				
				if(laborales.getIdActividadEcoCnbv()==null) {
					faltantesDatosLaborales += "IdActividadEcoCnbv|";
				}else {
					List<FmatfTCatActividadEcoCnbv> fmatfTCatActividadEcoCnbvList = (List<FmatfTCatActividadEcoCnbv>)findByProperties(FmatfTCatActividadEcoCnbv.class, "idActividadEcoCnbv = ? ",laborales.getIdActividadEcoCnbv());
					if(fmatfTCatActividadEcoCnbvList.isEmpty()) {
						faltantesDatosLaborales += "IdActividadEcoCnbv|";
					}
				}
				if(laborales.getIdCatSectorEmpresa()==null) {
					faltantesDatosLaborales += "IdCatSectorEmpresa|";
				}else {
					List<FmatfTCatSectorEmpresa> fmatfTCatSectorEmpresaList = (List<FmatfTCatSectorEmpresa>)findByProperties(FmatfTCatSectorEmpresa.class, "idCatSectorEmpresa = ? ",laborales.getIdCatSectorEmpresa());
					if(fmatfTCatSectorEmpresaList.isEmpty()) {
						faltantesDatosLaborales += "IdCatSectorEmpresa|";
					}
				}	
				if(laborales.getIdClienteEmpleado()==null) {
					faltantesDatosLaborales += "IdClienteEmpleado|";
				}else {
					List<FmatfTCatClienteEmpleado> fmatfTCatClienteEmpleadoList = (List<FmatfTCatClienteEmpleado>)findByProperties(FmatfTCatClienteEmpleado.class, "idClienteEmpleado = ? ",laborales.getIdClienteEmpleado());
					if(fmatfTCatClienteEmpleadoList.isEmpty()) {
						faltantesDatosLaborales += "IdClienteEmpleado|";
					}
				}	
				if(laborales.getIdEmpleoInegi()==null) {
					faltantesDatosLaborales += "IdEmpleoInegi|";
				}else {
					List<FmatFtEmpleoInegi> fmatFtEmpleoInegiList = (List<FmatFtEmpleoInegi>)findByProperties(FmatFtEmpleoInegi.class, "idEmpleoInegi = ? ",laborales.getIdEmpleoInegi());
					if(fmatFtEmpleoInegiList.isEmpty()) {
						faltantesDatosLaborales += "IdEmpleoInegi|";
					}
				}
				if(laborales.getIdRegimenFiscal()==null) {
					faltantesDatosLaborales += "IdRegimenFiscal|";
				}else {
					List<FmatfTCatRegimenFiscal> fmatfTCatRegimenFiscalList = (List<FmatfTCatRegimenFiscal>)findByProperties(FmatfTCatRegimenFiscal.class, "idRegimenFiscal = ? ",laborales.getIdRegimenFiscal());
					if(fmatfTCatRegimenFiscalList.isEmpty()) {
						faltantesDatosLaborales += "IdRegimenFiscal|";
					}
				}
				if(laborales.getInicioLaboral()==null) {
					faltantesDatosLaborales += "InicioLaboral|";
				}	
	
				if(laborales.getNombreCalleLaborales()==null) {
					faltantesDatosLaborales += "NombreCalle|";
				}	
				if(laborales.getNumExternoLaborales()==null) {
					faltantesDatosLaborales += "NumExterno|";
				}	
//				if(laborales.getNumInterno()==null) {
//					faltantesDatosLaborales += "getNumInterno|";
//				}	
				if(laborales.getOficinaExt()==null) {
					faltantesDatosLaborales += "OficinaExt|";
				}	
				if(laborales.getOficinaNumero()==null) {
					faltantesDatosLaborales += "OficinaNumero|";
				}	
				if(laborales.getPuesto()==null) {
					faltantesDatosLaborales += "Puesto|";
				}	
		
				
				
				String faltantesDatosEconomicos = "+FALTANTES_ECONOMICOS: ";
//				if(economicos.getBruto()==null) {
//					faltantesDatosEconomicos += "getBruto|";
//				}	

//				if(economicos.getEfirma()==null) {
//					faltantesDatosEconomicos += "getEfirma|";
//				}	
//				if(economicos.getEgresoAlquilerHipoteca()==null) {
//					faltantesDatosEconomicos += "getEgresoAlquilerHipoteca|";
//				}	
				if(economicos.getEgresoMensualFijo()==null) {
					faltantesDatosEconomicos += "EgresoMensualFijo|";
				}	
				if(economicos.getIdOrigenRecursos()==null) {
					faltantesDatosEconomicos += "IdOrigenRecursos|";
				}else {
					List<FmatfTCatOrigenRecursos> fmatfTCatOrigenRecursosList = (List<FmatfTCatOrigenRecursos>)findByProperties(FmatfTCatOrigenRecursos.class, "idOrigenRecursos = ? ",economicos.getIdOrigenRecursos());
					if(fmatfTCatOrigenRecursosList.isEmpty()) {
						faltantesDatosEconomicos += "IdOrigenRecursos|";
					}
				}
//				if(economicos.getNeto()==null && economicos.getVariable()==null && economicos.getOtrosIngresos()==null ) {
//						faltantesDatosEconomicos += "Neto o Variable o OtrosIngresos|";
//				}	
//				if(new Double(0.0).equals(economicos.getNeto()) && new Double(0.0).equals(economicos.getVariable()) && new Double(0.0).equals(economicos.getOtrosIngresos()) ) {
//					faltantesDatosEconomicos += "Neto o Variable o OtrosIngresos|";
//				}
				if(economicos.getVariable()!=null) {
					if(economicos.getVariable() > 0.0) {
						if(economicos.getConceptoVariable()==null) {
							faltantesDatosEconomicos += "ConceptoVariable|";
						}	
						
						if("".equals(economicos.getConceptoVariable().trim().replace("\"", ""))) {
							faltantesDatosEconomicos += "ConceptoVariable|";
						}	
					}
				}	
				if(economicos.getOtrosIngresos()!=null) {
					if(economicos.getOtrosIngresos() > 0.0) {
						if(economicos.getConceptoOtrosIngresos()==null) {
							faltantesDatosEconomicos += "ConceptoOtrosIngresos|";
						}	
						if("".equals(economicos.getConceptoOtrosIngresos().trim().replace("\"", ""))) {
							faltantesDatosEconomicos += "ConceptoOtrosIngresos|";
						}	
					}
				}	
				if(economicos.getVehiculoPropio()==null) {
					faltantesDatosEconomicos += "VehiculoPropio|";
				}	
				if("S".equals(economicos.getVehiculoPropio())) {
					if(economicos.getVehiculoPropioDescripcion()==null) {
						faltantesDatosEconomicos += "VehiculoPropioDescripcion|";
					}
					if("".equals(economicos.getVehiculoPropioDescripcion().trim().replace("\"", ""))) {
						faltantesDatosEconomicos += "VehiculoPropioDescripcion|";
					}	
				}
				if(economicos.getValorPatrimonio()!=null) {
					if(economicos.getValorPatrimonio() > 0.0) {
						if(economicos.getValorPatrimonioDescripcion()==null) {
							faltantesDatosEconomicos += "ValorPatrimonioDescripcion|";
						}
						if("".equals(economicos.getValorPatrimonioDescripcion().trim().replace("\"", ""))) {
							faltantesDatosEconomicos += "ValorPatrimonioDescripcion|";
						}
					}
				}	
				
				
				
				String faltantesDatosPersonalesUno = "+FALTANTES_REF_PER_UNO: ";
				if(personalesUno.getAniosConocerloReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "AniosConocerlo|";
				}	
				if(personalesUno.getCveParentescoReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "CveParentesco|";
				}else {
					List<CatParentescos> catParentescosList = (List<CatParentescos>)findByProperties(CatParentescos.class, "cveParentesco = ? ",personalesUno.getCveParentescoReferenciaUno());
					if(catParentescosList.isEmpty()) {
						faltantesDatosPersonalesUno += "CveParentesco|";
					}
				}
				if(personalesUno.getCveTipoTelefonoReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "CveTipoTelefono|";
				}else {
					List<CatTipoTelefonos> catTipoTelefonosList = (List<CatTipoTelefonos>)findByProperties(CatTipoTelefonos.class, "cveTipoTelefono = ? ",personalesUno.getCveTipoTelefonoReferenciaUno());
					if(catTipoTelefonosList.isEmpty()) {
						faltantesDatosPersonalesUno += "CveTipoTelefono|";
					}
				}	
//				if(personalesUno.getExtension()==null) {
//					faltantesDatosPersonalesUno += "getExtension|";
//				}	
				if(personalesUno.getLadaReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "Lada|";
				}	
//				if(personalesUno.getMaterno()==null) {
//					faltantesDatosPersonalesUno += "getMaterno|";
//				}	
				if(personalesUno.getNombreReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "Nombre|";
				}	
				if(personalesUno.getNumeroReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "Numero|";
				}	
				if(personalesUno.getPaternoReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "Paterno|";
				}	
				
				
				
				String faltantesDatosPersonalesDos = "+FALTANTES_REF_PER_DOS: ";
				if(personalesDos.getAniosConocerloReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "AniosConocerlo|";
				}	
				if(personalesDos.getCveParentescoReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "CveParentesco|";
				}else {
					List<CatParentescos> catParentescosList = (List<CatParentescos>)findByProperties(CatParentescos.class, "cveParentesco = ? ",personalesDos.getCveParentescoReferenciaDos());
					if(catParentescosList.isEmpty()) {
						faltantesDatosPersonalesDos += "CveParentesco|";
					}
				}	
				if(personalesDos.getCveTipoTelefonoReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "CveTipoTelefono|";
				}else {
					List<CatTipoTelefonos> catTipoTelefonosList = (List<CatTipoTelefonos>)findByProperties(CatTipoTelefonos.class, "cveTipoTelefono = ? ",personalesDos.getCveTipoTelefonoReferenciaDos());
					if(catTipoTelefonosList.isEmpty()) {
						faltantesDatosPersonalesDos += "CveTipoTelefono|";
					}
				}			
//				if(personalesDos.getExtension()==null) {
//					faltantesDatosPersonalesDos += "getExtension|";
//				}	
				if(personalesDos.getLadaReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "Lada|";
				}	
//				if(personalesDos.getMaterno()==null) {
//					faltantesDatosPersonalesDos += "getMaterno|";
//				}	
				if(personalesDos.getNombreReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "Nombre|";
				}	
				if(personalesDos.getNumeroReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "Numero|";
				}	
				if(personalesDos.getPaternoReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "Paterno|";
				}
		
				
				
				String faltantesDatosDocumentos = "+FALTANTES_DOCUMENTOS: ";
				if(documentos.getFechaExpiracion()==null) {
					faltantesDatosDocumentos += "FechaExpiracion|";
				}	
				if(documentos.getIdDocumento()==null) {
					faltantesDatosDocumentos += "IdDocumento|";
				}else {
					List<CatDocumentos> catDocumentosList = (List<CatDocumentos>)findByProperties(CatDocumentos.class, "id.idDocumento = ? ",documentos.getIdDocumento());
					if(catDocumentosList.isEmpty()) {
						faltantesDatosDocumentos += "IdDocumento|";
					}
				}	
				if(documentos.getNumeroIdentificacion()==null) {
					faltantesDatosDocumentos += "NumeroIdentificacion|";
				}	
					
				
				String faltantesDatosVehiculo = "+FALTANTES_VEHICULO:";
	
				if(vehiculo.getNuevoUsado()==null) {
					faltantesDatosVehiculo += "NuevoUsado|";
				}else {
					if(!"S".equals(vehiculo.getNuevoUsado())) {
						if(!"N".equals(vehiculo.getNuevoUsado())) {
							faltantesDatosVehiculo += "NuevoUsado|";
						}
					}
				}
			
				
			////////////AVAL
			String faltantesDatosGeneralesAval = "+FALTANTES_GENERALES_AVAL: ";
			String faltantesDatosLaboralesAval = "+FALTANTES_LABORALES_AVAL: ";
			String faltantesDatosEconomicosAval = "+FALTANTES_ECONOMICOS_AVAL: ";
			String faltantesDatosDocumentosAval = "+FALTANTES_DOCUMENTOS_AVAL: ";
			Boolean coloniaValidaGeneralesAval = false;
			Boolean coloniaValidaLaboralesAval = false;
				
			if(activarAval) {
								
					if(generalesAval.getCveParentescoAval()==null) {
						faltantesDatosGeneralesAval += "CveParentescoAval|";
					}
				
					if(generalesAval.getAntiguedadAniosAval()==null) {
						faltantesDatosGeneralesAval += " AntiguedadAniosAval|";
					}
					if(generalesAval.getAntiguedadMesesAval()==null) {
						faltantesDatosGeneralesAval += "AntiguedadMesesAval|";
					}	
//					if(generales.getCargo()==null) {
//						faltantesDatosGenerales += "getCargo|";
//					}	
					if(generalesAval.getCelularNumeroAval()==null) {
						faltantesDatosGeneralesAval += "CelularNumeroAval|";
					}	
					if(generalesAval.getClaveCiudadAval()==null) {
						faltantesDatosGeneralesAval += "ClaveCiudadAval|";
					}	
					if(generalesAval.getClaveCodigoPostalAval()==null) {
						faltantesDatosGeneralesAval += "ClaveCodigoPostalAval|";
					}	
					if(generalesAval.getClaveColoniaAval()==null) {
						faltantesDatosGeneralesAval += "ClaveColoniaAval|";
					}	
					if(generalesAval.getClaveEstadoAval()==null) {
						faltantesDatosGeneralesAval += "ClaveEstadoAval|";
					}	
					
					if(generalesAval.getClaveEstadoAval()!=null && generalesAval.getClaveColoniaAval()!=null && 
							generalesAval.getClaveCodigoPostalAval()!=null && generalesAval.getClaveCiudadAval() != null) {

						Long conteoValidadorAval = 0L;
						List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
								generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
						if(!cpListAval.isEmpty()) {
							for (Cp element : cpListAval) {
								List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
										element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
								
								if(!catCiudadesListAval.isEmpty()) {
									conteoValidadorAval++;
									coloniaValidaGeneralesAval = true;
								}
							}
						}
						if(conteoValidadorAval <= SiafaConstantes.CERO_LONG) {
							faltantesDatosGeneralesAval += "No se encontro coloniaAval|";
						}
					}
					if(generalesAval.getCurpAval()==null) {
						faltantesDatosGeneralesAval += "CurpAval|";
					}	
					if(generalesAval.getCveEdoCivilAval()==null) {
						faltantesDatosGeneralesAval += "CveEdoCivilAvalAval|";
					}else {
						List<CatEstadosCivil> catEstadosCivilListAval = (List<CatEstadosCivil>)findByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ",generalesAval.getCveEdoCivilAval());
						if(catEstadosCivilListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveEdoCivilAval|";
						}
					}	
					if(generalesAval.getCveEstadoAval()==null) {
						faltantesDatosGeneralesAval += "CveEstadoAval|";
					}else {
						List<CatEstados> catEstadosListAval = (List<CatEstados>)findByProperties(CatEstados.class, "cveEstado = ? ",generalesAval.getCveEstadoAval());
						if(catEstadosListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveEstadoAval|";
						}
					}
					if(generalesAval.getCveGradoEstudiosAval()==null) {
						faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
					}else {
						List<CatEstudios> catEstudiosListAval = (List<CatEstudios>)findByProperties(CatEstudios.class, "cveGradoEstudios = ? ",generalesAval.getCveGradoEstudiosAval());
						if(catEstudiosListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
						}
					}
					if(generalesAval.getCveNacionalidadAval()==null) {
						faltantesDatosGeneralesAval += "CveNacionalidadAval|";
					}else {
						List<CatNacionalidades> catNacionalidadesListAval = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",generalesAval.getCveNacionalidadAval());
						if(catNacionalidadesListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveNacionalidadAval|";
						}
					}	
					if(generalesAval.getCveTipoCalleAval()==null) {
						faltantesDatosGeneralesAval += "CveTipoCalleAval|";
					}else {
						List<CatTiposCalle> catSituacionViviendaListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generalesAval.getCveTipoCalleAval());
						if(catSituacionViviendaListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveTipoCalleAval|";
						}
					}
					if(generalesAval.getCveViviendaAval()==null) {
						faltantesDatosGeneralesAval += "CveViviendaAval|";
					}else {
						List<CatSituacionVivienda> catSituacionViviendaListAval = (List<CatSituacionVivienda>)findByProperties(CatSituacionVivienda.class, "cveVivienda = ? ",generalesAval.getCveViviendaAval());
						if(catSituacionViviendaListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveViviendaAval|";
						}
					}	
					if(generalesAval.getDependienteAval()==null) {
						faltantesDatosGeneralesAval += "DependienteAval|";
					}	
					if(generalesAval.getEmailAval()==null) {
						faltantesDatosGeneralesAval += "EmailAval|";
					}	
					if(generalesAval.getFechaNacimientoAval()==null) {
						faltantesDatosGeneralesAval += "FechaNacimientoAval|";
					}	

					if(generalesAval.getIdTiposDomiciliosAval()==null) {
						faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
					}else {
						List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosListAval = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generalesAval.getIdTiposDomiciliosAval());
						if(fmatfTCatTiposDomiciliosListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
						}
					}
					if(generalesAval.getLadaCelularAval()==null) {
						faltantesDatosGeneralesAval += "LadaCelularAval|";
					}	
//					if(generales.getMaterno()==null) {
//						faltantesDatosGenerales += "getMaterno|";
//					}	
					if(generalesAval.getNombreAval()==null) {
						faltantesDatosGeneralesAval += "NombreAval|";
					}	
					if(generalesAval.getNombreCalleAval()==null) {
						faltantesDatosGeneralesAval += "NombreCalleAval|";
					}	
					if(generalesAval.getNumExternoAval()==null) {
						faltantesDatosGeneralesAval += "NumExternoAval|";
					}	
//					if(generales.getNumInterno()==null) {
//						faltantesDatosGenerales += "getNumInterno|";
//					}	
					if(generalesAval.getOcupadoCargoSiNoAval()==null) {
						faltantesDatosGeneralesAval += "OcupadoCargoSiNoAval|";
					}	
					if(generalesAval.getPaternoAval()==null) {
						faltantesDatosGeneralesAval += "PaternoAval|";
					}	
					if(generalesAval.getRfcAval()==null) {
						faltantesDatosGeneralesAval += "RfcAval|";
					}	
					if(generalesAval.getSexoAval()==null) {
						faltantesDatosGeneralesAval += "SexoAval|";
					}else {
						if(!"M".equals(generalesAval.getSexoAval())) {
							if(!"F".equals(generalesAval.getSexoAval())) {
								faltantesDatosGeneralesAval += "SexoAval|";
							}
						}
					}	
					
					if(laboralesAval.getActividadPrincipalAval()==null) {
						faltantesDatosLaboralesAval += "ActividadPrincipalAval|";
					}	
					if(laboralesAval.getAntiguedadAniosLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "AntiguedadAniosAval|";
					}	
					if(laboralesAval.getAntiguedadMesesLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "AntiguedadMesesAval|";
					}	
					if(laboralesAval.getClaveCiudadLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveCiudadAval|";
					}	
					if(laboralesAval.getClaveCodigoPostalLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveCodigoPostalAval|";
					}	
					if(laboralesAval.getClaveColoniaLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveColoniaAval|";
					}	
					if(laboralesAval.getClaveEstadoLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveEstadoAval|";
					}	
					
					if(laboralesAval.getClaveEstadoLaboralesAval()!=null && laboralesAval.getClaveColoniaLaboralesAval()!=null && 
							laboralesAval.getClaveCodigoPostalLaboralesAval()!=null && laboralesAval.getClaveCiudadLaboralesAval() != null) {

						Long conteoValidadorLaboralesAval = 0L;
						List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
								laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
						if(!cpListEmpleoAval.isEmpty()) {
							for (Cp element : cpListEmpleoAval) {
								List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
										element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
								
								if(!catCiudadesListAval.isEmpty()) {
									conteoValidadorLaboralesAval++;
									coloniaValidaLaboralesAval = true;
								}
							}
						}
						if(conteoValidadorLaboralesAval <= SiafaConstantes.CERO_LONG) {
							faltantesDatosLaboralesAval += "	";
						}
					}
					if(laboralesAval.getCveActividadAval()==null) {
						faltantesDatosLaboralesAval += "CveActividadAval|";
					}else {
						List<CatActividades> catActividadesListAval = (List<CatActividades>)findByProperties(CatActividades.class, "cveActividad = ? ",laboralesAval.getCveActividadAval());
						if(catActividadesListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveActividadAval|";
						}
					}	
					if(laboralesAval.getCveContratoAval()==null) {
						faltantesDatosLaboralesAval += "CveContratoAval|";
					}else {
						List<CatTiposContrato> catTiposContratoListAval = (List<CatTiposContrato>)findByProperties(CatTiposContrato.class, "cveContrato = ? ",laboralesAval.getCveContratoAval());
						if(catTiposContratoListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveContratoAval|";
						}
					}	
					if(laboralesAval.getCveProfesionAval()==null) {
						faltantesDatosLaboralesAval += "CveProfesionAval|";
					}else {
						List<CatProfesiones> catProfesionesListAval = (List<CatProfesiones>)findByProperties(CatProfesiones.class, "cveProfesion = ? ",laboralesAval.getCveProfesionAval());
						if(catProfesionesListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveProfesionAval|";
						}
					}
					if(laboralesAval.getCveTipoCalleLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "CveTipoCalleAval|";
					}else {
						List<CatTiposCalle> catTiposCalleListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",laboralesAval.getCveTipoCalleLaboralesAval());
						if(catTiposCalleListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveTipoCalleAval|";
						}
					}	
					if(laboralesAval.getEmailAval()==null) {
						faltantesDatosLaboralesAval += "EmailAval|";
					}	
					if(laboralesAval.getEmpresaAval()==null) {
						faltantesDatosLaboralesAval += "EmpresaAval|";
					}	
					if(laboralesAval.getFechaContratoActualAval()==null) {
						faltantesDatosLaboralesAval += "FechaContratoActualAval|";
					}	
					
					if(laboralesAval.getIdActividadEcoCnbvAval()==null) {
						faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
					}else {
						List<FmatfTCatActividadEcoCnbv> fmatfTCatActividadEcoCnbvListAval = (List<FmatfTCatActividadEcoCnbv>)findByProperties(FmatfTCatActividadEcoCnbv.class, "idActividadEcoCnbv = ? ",laboralesAval.getIdActividadEcoCnbvAval());
						if(fmatfTCatActividadEcoCnbvListAval.isEmpty()) {
							laboralesAval.setIdActividadEcoCnbvAval(null);
//							faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
						}
					}
					if(laboralesAval.getIdCatSectorEmpresaAval()==null) {
						faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
					}else {
						List<FmatfTCatSectorEmpresa> fmatfTCatSectorEmpresaListAval = (List<FmatfTCatSectorEmpresa>)findByProperties(FmatfTCatSectorEmpresa.class, "idCatSectorEmpresa = ? ",laboralesAval.getIdCatSectorEmpresaAval());
						if(fmatfTCatSectorEmpresaListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
						}
					}	
					if(laboralesAval.getIdClienteEmpleadoAval()==null) {
						faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
					}else {
						List<FmatfTCatClienteEmpleado> fmatfTCatClienteEmpleadoListAval = (List<FmatfTCatClienteEmpleado>)findByProperties(FmatfTCatClienteEmpleado.class, "idClienteEmpleado = ? ",laboralesAval.getIdClienteEmpleadoAval());
						if(fmatfTCatClienteEmpleadoListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
						}
					}	
					if(laboralesAval.getIdEmpleoInegiAval()==null) {
						faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
					}else {
						List<FmatFtEmpleoInegi> fmatFtEmpleoInegiListAval = (List<FmatFtEmpleoInegi>)findByProperties(FmatFtEmpleoInegi.class, "idEmpleoInegi = ? ",laboralesAval.getIdEmpleoInegiAval());
						if(fmatFtEmpleoInegiListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
						}
					}
					if(laboralesAval.getIdRegimenFiscalAval()==null) {
						faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
					}else {
						List<FmatfTCatRegimenFiscal> fmatfTCatRegimenFiscalListAval = (List<FmatfTCatRegimenFiscal>)findByProperties(FmatfTCatRegimenFiscal.class, "idRegimenFiscal = ? ",laboralesAval.getIdRegimenFiscalAval());
						if(fmatfTCatRegimenFiscalListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
						}
					}
					if(laboralesAval.getInicioLaboralAval()==null) {
						faltantesDatosLaboralesAval += "InicioLaboralAval|";
					}	
	
					if(laboralesAval.getNombreCalleLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "NombreCalleAval|";
					}	
					if(laboralesAval.getNumExternoLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "NumExternoAval|";
					}	
//					if(laborales.getNumInterno()==null) {
//						faltantesDatosLaborales += "getNumInterno|";
//					}	
					if(laboralesAval.getOficinaExtAval()==null) {
						faltantesDatosLaboralesAval += "OficinaExtAval|";
					}	
					if(laboralesAval.getOficinaNumeroAval()==null) {
						faltantesDatosLaboralesAval += "OficinaNumeroAval|";
					}	
					if(laboralesAval.getPuestoAval()==null) {
						faltantesDatosLaboralesAval += "PuestoAval|";
					}	
					
					
//					if(economicos.getBruto()==null) {
//						faltantesDatosEconomicos += "getBruto|";
//					}	

//					if(economicos.getEfirma()==null) {
//						faltantesDatosEconomicos += "getEfirma|";
//					}	
//					if(economicos.getEgresoAlquilerHipoteca()==null) {
//						faltantesDatosEconomicos += "getEgresoAlquilerHipoteca|";
//					}	
					if(economicosAval.getEgresoMensualFijoAval()==null) {
						faltantesDatosEconomicosAval += "EgresoMensualFijoAval|";
					}	
					if(economicosAval.getIdOrigenRecursosAval()==null) {
						faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
					}else {
						List<FmatfTCatOrigenRecursos> fmatfTCatOrigenRecursosListAval = (List<FmatfTCatOrigenRecursos>)findByProperties(FmatfTCatOrigenRecursos.class, "idOrigenRecursos = ? ",economicosAval.getIdOrigenRecursosAval());
						if(fmatfTCatOrigenRecursosListAval.isEmpty()) {
							faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
						}
					}
					if(economicosAval.getNetoAval()==null && economicosAval.getVariableAval()==null && economicosAval.getOtrosIngresosAval()==null ) {
							faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
					}	
					if(new Double(0.0).equals(economicosAval.getNetoAval()) && new Double(0.0).equals(economicosAval.getVariableAval()) && new Double(0.0).equals(economicosAval.getOtrosIngresosAval()) ) {
						faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
					}
					if(economicosAval.getVariableAval()!=null) {
						if(economicosAval.getVariableAval() > 0.0) {
							if(economicosAval.getConceptoVariableAval()==null) {
								faltantesDatosEconomicosAval += "ConceptoVariableAval|";
							}	
							
							if("".equals(economicosAval.getConceptoVariableAval().trim().replace("\"", ""))) {
								faltantesDatosEconomicosAval += "ConceptoVariableAval|";
							}	
						}
					}	
					if(economicosAval.getOtrosIngresosAval()!=null) {
						if(economicosAval.getOtrosIngresosAval() > 0.0) {
							if(economicosAval.getConceptoOtrosIngresosAval()==null) {
								faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
							}	
							if("".equals(economicosAval.getConceptoOtrosIngresosAval().trim().replace("\"", ""))) {
								faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
							}	
						}
					}	
					if(economicosAval.getVehiculoPropioAval()==null) {
						faltantesDatosEconomicosAval += "VehiculoPropioAval|";
					}	
					if("S".equals(economicosAval.getVehiculoPropioAval())) {
						if(economicosAval.getVehiculoPropioDescripcionAval()==null) {
							faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
						}
						if("".equals(economicosAval.getVehiculoPropioDescripcionAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
						}	
					}
					if(economicosAval.getValorPatrimonioAval()!=null) {
						if(economicosAval.getValorPatrimonioAval() > 0.0) {
							if(economicosAval.getValorPatrimonioDescripcionAval()==null) {
								faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
							}
							if("".equals(economicosAval.getValorPatrimonioDescripcionAval().trim().replace("\"", ""))) {
								faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
							}
						}
					}	
					
					
					
					if(documentosAval.getFechaExpiracionAval()==null) {
						faltantesDatosDocumentosAval += "FechaExpiracionAval|";
					}	
					if(documentosAval.getIdDocumentoAval()==null) {
						faltantesDatosDocumentosAval += "IdDocumentoAval|";
					}else {
						List<CatDocumentos> catDocumentosListAval = (List<CatDocumentos>)findByProperties(CatDocumentos.class, "id.idDocumento = ? ",documentosAval.getIdDocumentoAval());
						if(catDocumentosListAval.isEmpty()) {
							faltantesDatosDocumentosAval += "IdDocumentoAval|";
						}
					}	
					if(documentosAval.getNumeroIdentificacionAval()==null) {
						faltantesDatosDocumentosAval += "NumeroIdentificacionAval|";
					}	
				
			}
			
			String faltantesDatosExtranjero = "+FALTANTES_EXTRANJERO: ";

			if(activarExtranjero) {
				
				if(extranjero.getNumIdentFiscal()==null) {
					faltantesDatosExtranjero += "numIdentFiscal|";
				}
				
				if(extranjero.getCveNacionalidadExtranjero()==null) {
					faltantesDatosExtranjero += "cveNacionalidadExtranjero|";
				}else {
					List<CatNacionalidades> cveNacionalidadExtranjeroList = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",extranjero.getCveNacionalidadExtranjero());
					if(cveNacionalidadExtranjeroList.isEmpty()) {
						faltantesDatosExtranjero += "cveNacionalidadExtranjero|";
					}
				}
				
				if(extranjero.getNumPasaporte()==null) {
					faltantesDatosExtranjero += "numPasaporte|";
				}
				
				if(extranjero.getFechaVencimiPasap()==null) {
					faltantesDatosExtranjero += "fechaVencimiPasap|";
				}
				
				if(extranjero.getResidenciaEnPais()==null) {
					faltantesDatosExtranjero += "residenciaEnPais|";
				}
				
				if(extranjero.getIdTipoResidencia()==null) {
					faltantesDatosExtranjero += "idTipoResidencia|";
				}else {
					List<FmatfTTipoResidenciaExtran> idTipoResidenciaList = (List<FmatfTTipoResidenciaExtran>)findByProperties(FmatfTTipoResidenciaExtran.class, "idTipoResidencia = ? ",extranjero.getIdTipoResidencia());
					if(idTipoResidenciaList.isEmpty()) {
						faltantesDatosExtranjero += "idTipoResidencia|";
					}
				}
				
				if(extranjero.getAniosResidenciaExtranjero()==null) {
					faltantesDatosExtranjero += "aniosResidenciaExtranjero|";
				}
				
				if(extranjero.getIdDocumentoMigratorio()==null) {
					faltantesDatosExtranjero += "idDocumentoMigratorio|";
				}else {
					List<FmatfTDocumentoMigratorio> idDocumentoMigratorioList = (List<FmatfTDocumentoMigratorio>)findByProperties(FmatfTDocumentoMigratorio.class, "idDocumentoMigratorio = ? ",extranjero.getIdDocumentoMigratorio());
					if(idDocumentoMigratorioList.isEmpty()) {
						faltantesDatosExtranjero += "idDocumentoMigratorio|";
					}
				}
				
				if(extranjero.getNumeroDocumMigratorio()==null) {
					faltantesDatosExtranjero += "numeroDocumMigratorio|";
				}
				
				if(extranjero.getFechaVencimiFormaMig()==null) {
					faltantesDatosExtranjero += "fechaVencimiFormaMig|";
				}
				
				if(extranjero.getEstadoExtranjero()==null) {
					faltantesDatosExtranjero += "estadoExtranjero|";
				}
				
			}
			
			String faltantesDatosGeneralesLimpio = faltantesDatosGenerales.replace("+FALTANTES_GENERALES:", "");
			String faltantesDatosLaboralesLimpio = faltantesDatosLaborales.replace("+FALTANTES_LABORALES:", "");
			String faltantesDatosEconomicosLimpio = faltantesDatosEconomicos.replace("+FALTANTES_ECONOMICOS:", "");
			String faltantesDatosPersonalesUnoLimpio = faltantesDatosPersonalesUno.replace("+FALTANTES_REF_PER_UNO:", "");
			String faltantesDatosPersonalesDosLimpio = faltantesDatosPersonalesDos.replace("+FALTANTES_REF_PER_DOS:", "");
			String faltantesDatosDocumentosLimpio = faltantesDatosDocumentos.replace("+FALTANTES_DOCUMENTOS:", "");
			String faltantesDatosVehiculoLimpio = faltantesDatosVehiculo.replace("+FALTANTES_VEHICULO:", "");
			String faltantesDatosExtranjeroLimpio = faltantesDatosExtranjero.replace("+FALTANTES_EXTRANJERO:", "");
			String faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAval.replace("+FALTANTES_GENERALES_AVAL:", "");
			String faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAval.replace("+FALTANTES_LABORALES_AVAL:", "");
			String faltantesDatosEconomicosAvalLimpio = faltantesDatosEconomicosAval.replace("+FALTANTES_ECONOMICOS_AVAL:", "");
			String faltantesDatosDocumentosAvalLimpio = faltantesDatosDocumentosAval.replace("+FALTANTES_DOCUMENTOS_AVAL:", "");
			
			
			faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.replace("No se encontro colonia|", "");
			faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.trim();
			faltantesDatosLaboralesLimpio = faltantesDatosLaboralesLimpio.replace("No se encontro colonia|", "");
			faltantesDatosLaboralesLimpio =  faltantesDatosLaboralesLimpio.trim();
			faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.replace("No se encontro coloniaAval|", "");
			faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.trim();
			faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAvalLimpio.replace("No se encontro coloniaAval|", "");
			faltantesDatosLaboralesAvalLimpio =  faltantesDatosLaboralesAvalLimpio.trim();
			
			faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.replace("IdDescripcion no se encuentra en el catalogo de autos de finanmadrid |", "");
			faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.trim();
			
			
			String respuestaArray[] = new String[14];

			if(activarAval == false) {
				
				if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
						!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
						!"".equals(faltantesDatosExtranjeroLimpio.trim()) || !"".equals(faltantesDatosVehiculoLimpio.trim())) {
					respuestaArray[0] = "";
					respuestaArray[1] = faltantesDatosGenerales;
					respuestaArray[2] = faltantesDatosLaborales;
					respuestaArray[3] = faltantesDatosEconomicos;
					respuestaArray[4] = faltantesDatosPersonalesUno;
					respuestaArray[5] = faltantesDatosPersonalesDos;
					respuestaArray[6] = faltantesDatosDocumentos;
					respuestaArray[7] = faltantesDatosVehiculo;
					respuestaArray[8] = faltantesDatosExtranjero;
					respuestaArray[9] = "";
					respuestaArray[10] = "";
					respuestaArray[11]= "";
					respuestaArray[12]= "";
					respuestaArray[13] = "no se guardo la solicitud por falta de datos";
					return respuestaArray;
				}				
				
			}else if(activarAval) {
				
				if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
						!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
						!"".equals(faltantesDatosVehiculoLimpio.trim()) || !"".equals(faltantesDatosExtranjeroLimpio.trim()) ||
						!"".equals(faltantesDatosGeneralesAvalLimpio.trim()) || !"".equals(faltantesDatosLaboralesAvalLimpio.trim()) ||!"".equals(faltantesDatosEconomicosAvalLimpio.trim()) ||	
						!"".equals(faltantesDatosDocumentosAvalLimpio.trim())) {
					respuestaArray[0] = "";
					respuestaArray[1] = faltantesDatosGenerales;
					respuestaArray[2] = faltantesDatosLaborales;
					respuestaArray[3] = faltantesDatosEconomicos;
					respuestaArray[4] = faltantesDatosPersonalesUno;
					respuestaArray[5] = faltantesDatosPersonalesDos;
					respuestaArray[6] = faltantesDatosDocumentos;
					respuestaArray[7] = faltantesDatosVehiculo;
					respuestaArray[8] = faltantesDatosExtranjero;
					respuestaArray[9] = faltantesDatosGeneralesAval;
					respuestaArray[10] = faltantesDatosLaboralesAval;
					respuestaArray[11]= faltantesDatosEconomicosAval;
					respuestaArray[12]= faltantesDatosDocumentosAval;
					respuestaArray[13] = "no se guardo la solicitud por falta de datos";
					return respuestaArray;
				}
				
			}
			
			System.out.println("arranque guardado");
			
			Long idProsOper = getMaxID(ProspectoOperaciones.class, "idProsOper");
			ProspectoOperaciones prospectoOperaciones =  new ProspectoOperaciones();
			prospectoOperaciones.setIdProsOper(idProsOper);
			
			String rfc = generales.getRfc().toUpperCase();
			String rfcAval = "";
			
			if(activarAval) {
				rfcAval = generalesAval.getRfcAval().toUpperCase();	
			}
			
			prospectoOperaciones.setRfc(rfc.trim());
			prospectoOperaciones.setFechaEntrada(new Date());
			prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.APROBADO.getClave()));
			prospectoOperaciones.setDatosPerNiveles(new DatosPerNiveles(generales.getIdDatosPerNivel()));
			prospectoOperaciones.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_SA));
			prospectoOperaciones.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
			prospectoOperaciones.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(1L));
			guardar(prospectoOperaciones);
				
			Long idPersona = getMaxID(Fisicas.class, "idPersona");
			Long idPersonaAval = null;
			
			Fisicas fisicas =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", rfc);
			Fisicas fisicasAval =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", rfcAval);
			
			if(fisicas == null) {
				
				Fisicas fisicasNuevo =  new Fisicas();
				fisicasNuevo.setIdPersona(idPersona);
				
				String paternoMayusculas = "";
				if(generales.getPaterno() != null) {
					paternoMayusculas = generales.getPaterno().toUpperCase();
				}
				String maternoMayusculas = "";
				if(generales.getMaterno() != null) {
					maternoMayusculas = generales.getMaterno().toUpperCase();
				}
				String nombreMayusculas = "";
				if(generales.getNombre() != null) {
					nombreMayusculas = generales.getNombre().toUpperCase();
				}
				
				fisicasNuevo.setPaterno(paternoMayusculas);
				fisicasNuevo.setMaterno(maternoMayusculas);
				fisicasNuevo.setNombre(nombreMayusculas);
				fisicasNuevo.setFechaNacimiento(generales.getFechaNacimiento());
				fisicasNuevo.setRfc(generales.getRfc());
				fisicasNuevo.setActividad(2);
				fisicasNuevo.setCatClavesBanxico(new CatClavesBanxico(0L));
				guardar(fisicasNuevo);
				
				
						if(fisicasAval == null) {
							if(activarAval) {
								Fisicas fisicasNuevoAval =  new Fisicas();
								idPersonaAval = idPersona+SiafaConstantes.UNO_LONG;
								fisicasNuevoAval.setIdPersona(idPersonaAval);
								
								String paternoMayusculasAval = "";
								if(generalesAval.getPaternoAval() != null) {
									paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
								}
								String maternoMayusculasAval = "";
								if(generalesAval.getMaternoAval() != null) {
									maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
								}
								String nombreMayusculasAval = "";
								if(generalesAval.getNombreAval() != null) {
									nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
								}
								
								fisicasNuevoAval.setPaterno(paternoMayusculasAval);
								fisicasNuevoAval.setMaterno(maternoMayusculasAval);
								fisicasNuevoAval.setNombre(nombreMayusculasAval);
								fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
								fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
								fisicasNuevoAval.setActividad(2);
								fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
								guardar(fisicasNuevoAval);
							}
						}else {
							idPersonaAval = fisicasAval.getIdPersona();
						}
			}else {
				
						idPersonaAval =  idPersona;
						idPersona = fisicas.getIdPersona();
				
						if(fisicasAval == null) {
							if(activarAval) {
								Fisicas fisicasNuevoAval =  new Fisicas();
								fisicasNuevoAval.setIdPersona(idPersonaAval);
								
								String paternoMayusculasAval = "";
								if(generalesAval.getPaternoAval() != null) {
									paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
								}
								String maternoMayusculasAval = "";
								if(generalesAval.getMaternoAval() != null) {
									maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
								}
								String nombreMayusculasAval = "";
								if(generalesAval.getNombreAval() != null) {
									nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
								}
								
								fisicasNuevoAval.setPaterno(paternoMayusculasAval);
								fisicasNuevoAval.setMaterno(maternoMayusculasAval);
								fisicasNuevoAval.setNombre(nombreMayusculasAval);
								fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
								fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
								fisicasNuevoAval.setActividad(2);
								fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
								guardar(fisicasNuevoAval);
							}
						}else {
							idPersonaAval = fisicasAval.getIdPersona();
						}
			}
			
			Long idProsFisico = getMaxID(ProspectosFisicos.class, "idProsFisico");
			ProspectosFisicos prospectosFisicos = new ProspectosFisicos();
			prospectosFisicos.setSexo(generales.getSexo());
			prospectosFisicos.setDependientes(generales.getDependiente());
			String curp = generales.getCurp().toUpperCase();
			prospectosFisicos.setCurp(curp.trim());
			prospectosFisicos.setCatEstudios(new CatEstudios(generales.getCveGradoEstudios()));
			prospectosFisicos.setCorreo(generales.getEmail());
			prospectosFisicos.setCatEstados(new CatEstados(generales.getCveEstado()));
			prospectosFisicos.setCatEstadosCivil(new CatEstadosCivil(generales.getCveEdoCivil()));
			
			CatNacionalidades catNacionalidades = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", generales.getCveNacionalidad());
			
			prospectosFisicos.setCatNacionalidades(new CatNacionalidades(catNacionalidades.getCveNacionalidad()));
			
			prospectosFisicos.setCatSituacionVivienda(new CatSituacionVivienda(generales.getCveVivienda()));
			if(generales.getCargo() != null) {
				prospectosFisicos.setCargoPublico(("null".equals(generales.getCargo())?"":generales.getCargo()));
			}
			prospectosFisicos.setCatProfesiones(new CatProfesiones(laborales.getCveProfesion()));
			prospectosFisicos.setInicioLaboral(laborales.getInicioLaboral());
			prospectosFisicos.setContratoActual(laborales.getFechaContratoActual());
			prospectosFisicos.setNumeroIdentificacion(documentos.getNumeroIdentificacion());
			prospectosFisicos.setFechaIdentificacionExpirada(documentos.getFechaExpiracion());
			guardar(prospectosFisicos);
			
			/////////////////////////////////////////////
			Long idProsFisicoAval = null;
			if(activarAval) {
				idProsFisicoAval = getMaxID(ProspectosFisicos.class, "idProsFisico");
				ProspectosFisicos prospectosFisicosAval = new ProspectosFisicos();
				prospectosFisicosAval.setSexo(generalesAval.getSexoAval());
				prospectosFisicosAval.setDependientes(generalesAval.getDependienteAval());
				String curpAval = generalesAval.getCurpAval().toUpperCase();
				prospectosFisicosAval.setCurp(curpAval.trim());
				prospectosFisicosAval.setCatEstudios(new CatEstudios(generalesAval.getCveGradoEstudiosAval()));
				prospectosFisicosAval.setCorreo(generalesAval.getEmailAval());
				prospectosFisicosAval.setCatEstados(new CatEstados(generalesAval.getCveEstadoAval()));
				prospectosFisicosAval.setCatEstadosCivil(new CatEstadosCivil(generalesAval.getCveEdoCivilAval()));
				
				CatNacionalidades catNacionalidadesAval = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", generalesAval.getCveNacionalidadAval());

				prospectosFisicosAval.setCatNacionalidades(new CatNacionalidades(catNacionalidadesAval.getCveNacionalidad()));
				prospectosFisicosAval.setCatSituacionVivienda(new CatSituacionVivienda(generalesAval.getCveViviendaAval()));
				if(generalesAval.getCargoAval() != null) {
					prospectosFisicosAval.setCargoPublico(("null".equals(generalesAval.getCargoAval())?"":generalesAval.getCargoAval()));
				}
				prospectosFisicosAval.setCatProfesiones(new CatProfesiones(laboralesAval.getCveProfesionAval()));
				prospectosFisicosAval.setInicioLaboral(laboralesAval.getInicioLaboralAval());
				prospectosFisicosAval.setContratoActual(laboralesAval.getFechaContratoActualAval());
				
				prospectosFisicosAval.setNumeroIdentificacion(documentosAval.getNumeroIdentificacionAval());
				prospectosFisicosAval.setFechaIdentificacionExpirada(documentosAval.getFechaExpiracionAval());
				guardar(prospectosFisicosAval);
			}
			/////////////////////////////////////////////
			
			Long idDomicilio = 0L;
		
			idDomicilio = getMaxID(Domicilios.class, "idDomicilio");
			Domicilios domicilios = new Domicilios();
			domicilios.setIdDomicilio(idDomicilio);
			domicilios.setCalle(generales.getNombreCalle());
			domicilios.setNumeroExt(generales.getNumExterno());
			domicilios.setNumeroInt(generales.getNumInterno());
			if(generales.getNumInterno() != null) {
				domicilios.setNumeroInt(("null".equals(generales.getNumInterno())?"":generales.getNumInterno()));
			}
			domicilios.setAniosResidencia(generales.getAntiguedadAnios());
			domicilios.setMesesResidencia(generales.getAntiguedadMeses());
			domicilios.setCatTiposCalle(new CatTiposCalle(generales.getCveTipoCalle()));
			
			if(coloniaValidaGenerales) {
				String asenta = "";
				String cp = "";
				Long cveCiudad = 0L;
				Long cveEstado = 0L;
				
				List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
				if(!cpList.isEmpty()) {
					for (Cp element : cpList) {
						List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
						
						if(!catCiudadesList.isEmpty()) {
							for (CatCiudades elementDos : catCiudadesList) {
								cveCiudad = elementDos.getCveCiudad();
								asenta = element.getIdCp().toString();
								cp = element.getCp();
								cveEstado = element.getCatEstados().getCveEstado();
								break;
							}
						}
					}
				}
			
				domicilios.setColonia(asenta);
				domicilios.setCp(cp);
				domicilios.setCatCiudades(new CatCiudades(cveCiudad));
				domicilios.setCatEstados(new CatEstados(cveEstado));
			}
			domicilios.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generales.getIdTiposDomicilios()));
			guardar(domicilios);
				
			/////////////////////////////////////////////	
			Long idDomicilioAval = null;
			if(activarAval) {
				idDomicilioAval = getMaxID(Domicilios.class, "idDomicilio");
				Domicilios domiciliosAval = new Domicilios();
				domiciliosAval.setIdDomicilio(idDomicilioAval);
				domiciliosAval.setCalle(generalesAval.getNombreCalleAval());
				domiciliosAval.setNumeroExt(generalesAval.getNumExternoAval());
				domiciliosAval.setNumeroInt(generalesAval.getNumInternoAval());
				if(generalesAval.getNumInternoAval() != null) {
					domiciliosAval.setNumeroInt(("null".equals(generalesAval.getNumInternoAval())?"":generalesAval.getNumInternoAval()));
				}
				domiciliosAval.setAniosResidencia(generalesAval.getAntiguedadAniosAval());
				domiciliosAval.setMesesResidencia(generalesAval.getAntiguedadMesesAval());
				domiciliosAval.setCatTiposCalle(new CatTiposCalle(generalesAval.getCveTipoCalleAval()));
				
				if(coloniaValidaGeneralesAval) {
					String asentaAval = "";
					String cpAval = "";
					Long cveCiudadAval = 0L;
					Long cveEstadoAval = 0L;
					
					List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
					if(!cpListAval.isEmpty()) {
						for (Cp element : cpListAval) {
							List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
							
							if(!catCiudadesListAval.isEmpty()) {
								for (CatCiudades elementDos : catCiudadesListAval) {
									cveCiudadAval = elementDos.getCveCiudad();
									asentaAval = element.getIdCp().toString();
									cpAval = element.getCp();
									cveEstadoAval = element.getCatEstados().getCveEstado();
									break;
								}
							}
						}
					}
				
					domiciliosAval.setColonia(asentaAval);
					domiciliosAval.setCp(cpAval);
					domiciliosAval.setCatCiudades(new CatCiudades(cveCiudadAval));
					domiciliosAval.setCatEstados(new CatEstados(cveEstadoAval));
				}
				domiciliosAval.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generalesAval.getIdTiposDomiciliosAval()));
				guardar(domiciliosAval);
			}
			/////////////////////////////////////////////	
				
				
			Long idTelefono = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonos = new Telefonos();
			telefonos.setIdTelefono(idTelefono);
			telefonos.setLada(generales.getLadaCelular());
			telefonos.setTelefono(generales.getCelularNumero());
			telefonos.setCatTipoTelefonos(new CatTipoTelefonos(3L));
			guardar(telefonos);
			
			/////////////////////////////////////////////
			Long idTelefonoAval = null;
			if(activarAval) {
				idTelefonoAval = getMaxID(Telefonos.class, "idTelefono");
				Telefonos telefonosAval = new Telefonos();
				telefonosAval.setIdTelefono(idTelefonoAval);
				telefonosAval.setLada(generales.getLadaCelular());
				telefonosAval.setTelefono(generales.getCelularNumero());
				telefonosAval.setCatTipoTelefonos(new CatTipoTelefonos(3L));
				guardar(telefonosAval);
			}
			/////////////////////////////////////////////MARADONA
						
			Long ultimoCveModeloNegativo = 0L;
			List<CatModelos> catModelosList = (List<CatModelos>) findByProperties(CatModelos.class, "id.cveModelo != ? and id.cveModelo = ( select min(cm2.id.cveModelo)  from CatModelos cm2 )", SiafaConstantes.CERO_LONG);
			if(!catModelosList.isEmpty()) {
				for (CatModelos element : catModelosList) {
					ultimoCveModeloNegativo = element.getId().getCveModelo();
					ultimoCveModeloNegativo = ultimoCveModeloNegativo - 1L;
					break;
				}
			}
			
			CatModelos catModelosNuevo = new CatModelos();
			catModelosNuevo.setId(new CatModelosId(ultimoCveModeloNegativo,new CatMarcas(-64L),2025L,new CatTiposRamo(406L) ));
			catModelosNuevo.setDescripcion("MODELO_PANEL_FISICA_"+generales.getLd()+"_"+idProsOper);
			guardar(catModelosNuevo);
			
			FmatFTCatModeloBroker fmatFTCatModeloBrokerNuevo = new FmatFTCatModeloBroker();
			fmatFTCatModeloBrokerNuevo.setIdDescripcion("999999999999");
			fmatFTCatModeloBrokerNuevo.setIdTipo(999L);
			fmatFTCatModeloBrokerNuevo.setId(new FmatFTCatModeloBrokerId());
			fmatFTCatModeloBrokerNuevo.getId().setCatModelos(catModelosNuevo);
			fmatFTCatModeloBrokerNuevo.getId().setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
			guardar(fmatFTCatModeloBrokerNuevo);
			
			Long idVehiculo = getMaxID(Vehiculos.class, "idVehiculo");
			Vehiculos vehiculos = new Vehiculos();
			vehiculos.setIdVehiculo(idVehiculo);
			vehiculos.setUsado(vehiculo.getNuevoUsado());
			vehiculos.setFechaFactura((vehiculo.getNuevoUsado()=="S"?new Date():null));
			
			RelUsuarioNivel relUsuarioNivel =(RelUsuarioNivel) findUniqueByProperties(RelUsuarioNivel.class, "idDatosPerNivel = ?", generales.getIdDatosPerNivel());
			vehiculos.setUsuario(relUsuarioNivel.getCatUsuarios().getUsuario());
			vehiculos.setFechaCambio(new Date());
			vehiculos.setCatModelos(catModelosNuevo);
		
			if(new Long(401).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
				vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(1L));
			}else if(new Long(405).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
				vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(12L));
			}else if(new Long(406).equals(fmatFTCatModeloBrokerNuevo.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
				vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(14L));
				vehiculos.getCatTipoVehiculo().setCatTiposRamo(new CatTiposRamo(406L));
			}
			
			vehiculos.setCatCiudades(new CatCiudades(9011L));
			vehiculos.setCatEstados(new CatEstados(9L));
			vehiculos.setCveUsoVehiculo(vehiculo.getCveUsoVehiculo());
			vehiculos.setSerie("00000000000000000");
			vehiculos.setNumMotor("00000000000000000");
			vehiculos.getCatModelos().setDescripcion("MODELO_PANEL_FISICA_"+generales.getLd()+"_"+idProsOper);
			guardar(vehiculos);
			
			Long idEmpleo = getMaxID(Empleos.class, "idEmpleo");
			Empleos empleos = new Empleos();
			empleos.setIdEmpleo(idEmpleo);
			empleos.setNombre(laborales.getEmpresa());
			empleos.setEmail(laborales.getEmailLaborales());
			empleos.setPaginaWeb(null);
			empleos.setAniosLaborados(laborales.getAntiguedadAniosLaborales());
			empleos.setPuesto(laborales.getPuesto());
			empleos.setGiro(laborales.getActividadPrincipal());
			empleos.setCatTiposContrato(new CatTiposContrato(laborales.getCveContrato()));
			empleos.setCatActividades(new CatActividades(laborales.getCveActividad()));
			empleos.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(laborales.getIdClienteEmpleado()));
			empleos.setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(laborales.getIdCatSectorEmpresa()));
			empleos.setMesesLaborados(laborales.getAntiguedadMesesLaborales());
			empleos.setNombreJefeInmediato(null);
			empleos.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(laborales.getIdEmpleoInegi()));
			empleos.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(laborales.getIdActividadEcoCnbv()));
			empleos.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(laborales.getIdRegimenFiscal()));
			
			if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Arrendamiento).equals(laborales.getIdRegimenFiscal())
					|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(laborales.getIdRegimenFiscal())
					|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Coordinados).equals(laborales.getIdRegimenFiscal())
					|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(laborales.getIdRegimenFiscal())){
				empleos.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));

			}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Demas_ingresos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(laborales.getIdRegimenFiscal()) || 
					new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(laborales.getIdRegimenFiscal()) || 
					new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(laborales.getIdRegimenFiscal())){
				empleos.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));

			}
			guardar(empleos);
			
			Long idDomicilioEmpleo = 0L;
			
				idDomicilioEmpleo = getMaxID(Domicilios.class, "idDomicilio");
				Domicilios domiciliosEmpleo = new Domicilios();
				domiciliosEmpleo.setIdDomicilio(idDomicilioEmpleo);
				domiciliosEmpleo.setCalle(laborales.getNombreCalleLaborales());
				domiciliosEmpleo.setNumeroExt(laborales.getNumExternoLaborales());
				if(laborales.getNumInternoLaborales() != null) {
					domiciliosEmpleo.setNumeroInt((laborales.getNumInternoLaborales()=="null"?"":laborales.getNumInternoLaborales()));
				}
				domiciliosEmpleo.setAniosResidencia(laborales.getAntiguedadAniosLaborales());
				domiciliosEmpleo.setMesesResidencia(laborales.getAntiguedadMesesLaborales());
				domiciliosEmpleo.setCatTiposCalle(new CatTiposCalle(laborales.getCveTipoCalleLaborales()));
				
				if(coloniaValidaLaborales) {
						String asentaEmpleo = "";
						String cpEmpleo = "";
						Long cveCiudadEmpleo = 0L;
						Long cveEstadoEmpleo = 0L;
						
						List<Cp> cpListEmpleo = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
								laborales.getClaveCodigoPostalLaborales(),Parser.mkLong(laborales.getClaveEstadoLaborales()),laborales.getClaveColoniaLaborales());
						if(!cpListEmpleo.isEmpty()) {
							for (Cp element : cpListEmpleo) {
								List<CatCiudades> catCiudadesListEmpleo = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
										element.getCatCiudades().getCveCiudad(),laborales.getClaveCiudadLaborales());
								
								if(!catCiudadesListEmpleo.isEmpty()) {
									for (CatCiudades elementDos : catCiudadesListEmpleo) {
										cveCiudadEmpleo = elementDos.getCveCiudad();
										asentaEmpleo = element.getIdCp().toString();
										cpEmpleo = element.getCp();
										cveEstadoEmpleo = element.getCatEstados().getCveEstado();
										break;
									}
								}
							}
						}
						domiciliosEmpleo.setColonia(asentaEmpleo);
						domiciliosEmpleo.setCp(cpEmpleo);
						domiciliosEmpleo.setCatCiudades(new CatCiudades(cveCiudadEmpleo));
						domiciliosEmpleo.setCatEstados(new CatEstados(cveEstadoEmpleo));

			}
			guardar(domiciliosEmpleo);

			Long idTelefonoEmpleo = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosEmpleo = new Telefonos();
			telefonosEmpleo.setIdTelefono(idTelefonoEmpleo);
			telefonosEmpleo.setLada(laborales.getLadaOficina());
			telefonosEmpleo.setTelefono(laborales.getOficinaNumero());
			telefonosEmpleo.setExtension(laborales.getOficinaExt());
			telefonosEmpleo.setCatTipoTelefonos(new CatTipoTelefonos(2L));
			guardar(telefonosEmpleo);
			
			
			
			/////////////////////////////////////////////////
			Long idEmpleoAval = null;
			Long idDomicilioEmpleoAval = null;
			Long idTelefonoEmpleoAval = null;
			
			if(activarAval) {
				idEmpleoAval = getMaxID(Empleos.class, "idEmpleo");;
				Empleos empleosAval = new Empleos();
				empleosAval.setIdEmpleo(idEmpleoAval);
				empleosAval.setNombre(laboralesAval.getEmpresaAval());
				empleosAval.setEmail(laboralesAval.getEmailAval());
				empleosAval.setPaginaWeb(null);
				empleosAval.setAniosLaborados(laboralesAval.getAntiguedadAniosLaboralesAval());
				empleosAval.setPuesto(laboralesAval.getPuestoAval());
				empleosAval.setGiro(laboralesAval.getActividadPrincipalAval());
				empleosAval.setCatTiposContrato(new CatTiposContrato(laboralesAval.getCveContratoAval()));
				empleosAval.setCatActividades(new CatActividades(laboralesAval.getCveActividadAval()));
				empleosAval.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(laboralesAval.getIdClienteEmpleadoAval()));
				empleosAval.setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(laboralesAval.getIdCatSectorEmpresaAval()));
				empleosAval.setMesesLaborados(laboralesAval.getAntiguedadMesesLaboralesAval());
				empleosAval.setNombreJefeInmediato(null);
				empleosAval.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(laboralesAval.getIdEmpleoInegiAval()));
				empleosAval.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(laboralesAval.getIdActividadEcoCnbvAval()));
				empleosAval.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(laboralesAval.getIdRegimenFiscalAval()));
				
				if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Arrendamiento).equals(laboralesAval.getIdRegimenFiscalAval())
						|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(laboralesAval.getIdRegimenFiscalAval())
						|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Coordinados).equals(laboralesAval.getIdRegimenFiscalAval())
						|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(laboralesAval.getIdRegimenFiscalAval())){
					empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));
	
				}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Demas_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(laboralesAval.getIdRegimenFiscalAval()) || 
						new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(laboralesAval.getIdRegimenFiscalAval()) || 
						new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(laboralesAval.getIdRegimenFiscalAval())){
					empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));
	
				}
				guardar(empleosAval);
				
				idDomicilioEmpleoAval = getMaxID(Domicilios.class, "idDomicilio");
				Domicilios domiciliosEmpleoAval = new Domicilios();
				domiciliosEmpleoAval.setIdDomicilio(idDomicilioEmpleoAval);
				domiciliosEmpleoAval.setCalle(laboralesAval.getNombreCalleLaboralesAval());
				domiciliosEmpleoAval.setNumeroExt(laboralesAval.getNumExternoLaboralesAval());
				if(laboralesAval.getNumInternoLaboralesAval() != null) {
					domiciliosEmpleoAval.setNumeroInt((laboralesAval.getNumInternoLaboralesAval()=="null"?"":laboralesAval.getNumInternoLaboralesAval()));
				}
				domiciliosEmpleoAval.setAniosResidencia(laboralesAval.getAntiguedadAniosLaboralesAval());
				domiciliosEmpleoAval.setMesesResidencia(laboralesAval.getAntiguedadMesesLaboralesAval());
				domiciliosEmpleoAval.setCatTiposCalle(new CatTiposCalle(laboralesAval.getCveTipoCalleLaboralesAval()));
				
				if(coloniaValidaLaboralesAval) {
						String asentaEmpleoAval = "";
						String cpEmpleoAval = "";
						Long cveCiudadEmpleoAval = 0L;
						Long cveEstadoEmpleoAval = 0L;
						
						List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
								laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
						if(!cpListEmpleoAval.isEmpty()) {
							for (Cp element : cpListEmpleoAval) {
								List<CatCiudades> catCiudadesListEmpleoAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
										element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
								
								if(!catCiudadesListEmpleoAval.isEmpty()) {
									for (CatCiudades elementDos : catCiudadesListEmpleoAval) {
										cveCiudadEmpleoAval = elementDos.getCveCiudad();
										asentaEmpleoAval = element.getIdCp().toString();
										cpEmpleoAval = element.getCp();
										cveEstadoEmpleoAval = element.getCatEstados().getCveEstado();
										break;
									}
								}
							}
						}
						domiciliosEmpleoAval.setColonia(asentaEmpleoAval);
						domiciliosEmpleoAval.setCp(cpEmpleoAval);
						domiciliosEmpleoAval.setCatCiudades(new CatCiudades(cveCiudadEmpleoAval));
						domiciliosEmpleoAval.setCatEstados(new CatEstados(cveEstadoEmpleoAval));
	
				}
				guardar(domiciliosEmpleoAval);
	
				idTelefonoEmpleoAval = getMaxID(Telefonos.class, "idTelefono");
				Telefonos telefonosEmpleoAval = new Telefonos();
				telefonosEmpleoAval.setIdTelefono(idTelefonoEmpleoAval);
				telefonosEmpleoAval.setLada(laboralesAval.getLadaOficinaAval());
				telefonosEmpleoAval.setTelefono(laboralesAval.getOficinaNumeroAval());
				telefonosEmpleoAval.setExtension(laboralesAval.getOficinaExtAval());
				telefonosEmpleoAval.setCatTipoTelefonos(new CatTipoTelefonos(2L));
				guardar(telefonosEmpleoAval);
			}
			
			/////////////////////////////////////////////////
			
			
			Long idIef = getMaxID(InfEconomicaFisica.class, "idIef");
			InfEconomicaFisica infEconomicaFisica = new InfEconomicaFisica();
			infEconomicaFisica.setIdIef(idIef);
			//infEconomicaFisica.setDescripcionOrigenRecursos(cpEmpleo);
			//infEconomicaFisica.setDetalleOrigenOtros(cpEmpleo);
			infEconomicaFisica.setEfirma(economicos.getEfirma());
			infEconomicaFisica.setEgresoBienRaiz(economicos.getEgresoAlquilerHipoteca());
			infEconomicaFisica.setEgresoFijo(economicos.getEgresoMensualFijo());
			infEconomicaFisica.setIdOrigenRecursos(economicos.getIdOrigenRecursos());
			infEconomicaFisica.setIngresoBienRaiz(economicos.getVariable());
			infEconomicaFisica.setIngresoBienRaizConcepto(economicos.getConceptoVariable());
			infEconomicaFisica.setIngresoBruto(economicos.getBruto());
			infEconomicaFisica.setIngresoFijo(economicos.getNeto());
			infEconomicaFisica.setIngresoOtroConcepto(economicos.getConceptoOtrosIngresos());
			infEconomicaFisica.setOtroIngreso(economicos.getOtrosIngresos());
			infEconomicaFisica.setPatrimonio(economicos.getValorPatrimonio());
			infEconomicaFisica.setPatrimonioConcepto(economicos.getValorPatrimonioDescripcion());
			infEconomicaFisica.setVehiculoModelo(economicos.getVehiculoPropioDescripcion());
			infEconomicaFisica.setVehiculoSn(economicos.getVehiculoPropio());
			guardar(infEconomicaFisica);
			
			/////////////////////////////////////////////
			Long idIefAval = null;
			if(activarAval) {
				idIefAval = getMaxID(InfEconomicaFisica.class, "idIef");
				InfEconomicaFisica infEconomicaFisicaAval = new InfEconomicaFisica();
				infEconomicaFisicaAval.setIdIef(idIefAval);
				//infEconomicaFisica.setDescripcionOrigenRecursos(cpEmpleo);
				//infEconomicaFisica.setDetalleOrigenOtros(cpEmpleo);
				infEconomicaFisicaAval.setEfirma(economicosAval.getEfirmaAval());
				infEconomicaFisicaAval.setEgresoBienRaiz(economicosAval.getEgresoAlquilerHipotecaAval());
				infEconomicaFisicaAval.setEgresoFijo(economicosAval.getEgresoMensualFijoAval());
				infEconomicaFisicaAval.setIdOrigenRecursos(economicosAval.getIdOrigenRecursosAval());
				infEconomicaFisicaAval.setIngresoBienRaiz(economicosAval.getVariableAval());
				infEconomicaFisicaAval.setIngresoBienRaizConcepto(economicosAval.getConceptoVariableAval());
				infEconomicaFisicaAval.setIngresoBruto(economicosAval.getBrutoAval());
				infEconomicaFisicaAval.setIngresoFijo(economicosAval.getNetoAval());
				infEconomicaFisicaAval.setIngresoOtroConcepto(economicosAval.getConceptoOtrosIngresosAval());
				infEconomicaFisicaAval.setOtroIngreso(economicosAval.getOtrosIngresosAval());
				infEconomicaFisicaAval.setPatrimonio(economicosAval.getValorPatrimonioAval());
				infEconomicaFisicaAval.setPatrimonioConcepto(economicosAval.getValorPatrimonioDescripcionAval());
				infEconomicaFisicaAval.setVehiculoModelo(economicosAval.getVehiculoPropioDescripcionAval());
				infEconomicaFisicaAval.setVehiculoSn(economicosAval.getVehiculoPropioAval());
				guardar(infEconomicaFisicaAval);
			}
			/////////////////////////////////////////////
			
			Long idRefPersonalesUno = getMaxID(RefPersonales.class, "idRefPersonales");
			RefPersonales refPersonalesUno = new RefPersonales();
			refPersonalesUno.setIdRefPersonales(idRefPersonalesUno);
			refPersonalesUno.setAniosConocer(personalesUno.getAniosConocerloReferenciaUno());
			refPersonalesUno.setCatParentescos(new CatParentescos(personalesUno.getCveParentescoReferenciaUno()));
			refPersonalesUno.setMaterno(personalesUno.getMaternoReferenciaUno());
			refPersonalesUno.setNombre(personalesUno.getNombreReferenciaUno());
			refPersonalesUno.setPaterno(personalesUno.getPaternoReferenciaUno());
			guardar(refPersonalesUno);
			
			Long idTelefonoPersonalesUno = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosPersonalesUno = new Telefonos();
			telefonosPersonalesUno.setIdTelefono(idTelefonoPersonalesUno);
			telefonosPersonalesUno.setLada(personalesUno.getLadaReferenciaUno());
			telefonosPersonalesUno.setTelefono(personalesUno.getNumeroReferenciaUno());
			telefonosPersonalesUno.setExtension(personalesUno.getExtensionReferenciaUno());
			telefonosPersonalesUno.setCatTipoTelefonos(new CatTipoTelefonos(personalesUno.getCveTipoTelefonoReferenciaUno()));
			guardar(telefonosPersonalesUno);
			
			Long idRefPersonalesDos = getMaxID(RefPersonales.class, "idRefPersonales");
			RefPersonales refPersonalesDos = new RefPersonales();
			refPersonalesDos.setIdRefPersonales(idRefPersonalesDos);
			refPersonalesDos.setAniosConocer(personalesDos.getAniosConocerloReferenciaDos());
			refPersonalesDos.setCatParentescos(new CatParentescos(personalesDos.getCveParentescoReferenciaDos()));
			refPersonalesDos.setMaterno(personalesDos.getMaternoReferenciaDos());
			refPersonalesDos.setNombre(personalesDos.getNombreReferenciaDos());
			refPersonalesDos.setPaterno(personalesDos.getPaternoReferenciaDos());
			guardar(refPersonalesDos);
			
			Long idTelefonoPersonalesDos = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosPersonalesDos = new Telefonos();
			telefonosPersonalesDos.setIdTelefono(idTelefonoPersonalesDos);
			telefonosPersonalesDos.setLada(personalesDos.getLadaReferenciaDos());
			telefonosPersonalesDos.setTelefono(personalesDos.getNumeroReferenciaDos());
			telefonosPersonalesDos.setExtension(personalesDos.getExtensionReferenciaDos());
			telefonosPersonalesDos.setCatTipoTelefonos(new CatTipoTelefonos(personalesDos.getCveTipoTelefonoReferenciaDos()));
			guardar(telefonosPersonalesDos);
			
			Long idRefPersonalesParentesco = null;
			if(activarAval) {
				idRefPersonalesParentesco = getMaxID(RefPersonales.class, "idRefPersonales");
				RefPersonales refPersonalesParentesco = new RefPersonales();
				refPersonalesParentesco.setIdRefPersonales(idRefPersonalesParentesco);
				refPersonalesParentesco.setAniosConocer(null);
				refPersonalesParentesco.setCatParentescos(new CatParentescos(generalesAval.getCveParentescoAval()));
				refPersonalesParentesco.setMaterno(generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
				refPersonalesParentesco.setNombre(generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
				refPersonalesParentesco.setPaterno(generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
				guardar(refPersonalesParentesco);
			}
			
			
			
			CatTarifas catTarifas = new CatTarifas();
			catTarifas.setAntiguedad(2099L);
			catTarifas.setCatTipoAutoTarifa(new CatTipoAutoTarifa(1L));
			catTarifas.setCatTipoPersonaTarifa(new CatTipoPersonaTarifa(1L));
			//catTarifas.setCveTarifa(idCondicion);
			catTarifas.setFechaFinVigencia(Parser.mkDate("01/01/2000"));
			catTarifas.setFechaInicioVigencia(Parser.mkDate("01/01/2000"));
			catTarifas.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(1L));
			catTarifas.setFmatfTCatEstatusTarifa(new FmatfTCatEstatusTarifa(1L));
			catTarifas.setFmatFtCatTipoPolizaTarifa(new FmatFtCatTipoPolizaTarifa(1L,"Plan Anual","S","N","N"));
			catTarifas.setNombre("TARIFA_PANEL_SOLAR_"+generales.getLd()+"_"+idProsOper);
			guardar(catTarifas);
			
			CondicionesTarifa condicionesTarifa = new CondicionesTarifa();
			condicionesTarifa.setCatTarifas(catTarifas);
			condicionesTarifa.setCatTasas(new CatTasas(1L));
			condicionesTarifa.setComisionApertura(0.0);
			condicionesTarifa.setComisionPrescriptor(0.0);
			condicionesTarifa.setComisionUDI(0.0);
			condicionesTarifa.setEnganche(0.0);
			//condicionesTarifa.setIdCondicion(idCotizacion);
			condicionesTarifa.setPlazoFinal(12L);
			condicionesTarifa.setPlazoInicial(84L);
			condicionesTarifa.setSobreTasa(0.0);
			condicionesTarifa.setTasaBase(generales.getTarifa());
			guardar(condicionesTarifa);
			
			
			///////COTIZACION
			Long idCotizacion = null;
			idCotizacion = getMaxID(Cotizaciones.class, "idCotizacion");
			Cotizaciones cotizaciones = new Cotizaciones();
			
			cotizaciones.setCat(generales.getCatOrigen());
			//cotizaciones.setCatBancos(null);
			cotizaciones.setCatIva(new CatIva(3L));
			//cotizaciones.setCatTiposContrato(null);
			//cotizaciones.setCatTiposCuenta(null);
			cotizaciones.setCatTiposMoneda(new CatTiposMoneda(1L));
			//cotizaciones.setComisionInteresTotal(null);
			//cotizaciones.setComisionIvaTotal(null);
			
//			Long idCondicion = null;
//			List<CondicionesTarifa> condicionesTarifaList = (List<CondicionesTarifa>)findByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? ",generales.getCveTarifa());
//			if(!condicionesTarifaList.isEmpty()) {
//				for (CondicionesTarifa element : condicionesTarifaList) {
//					idCondicion = element.getIdCondicion();
//				}
//			}
			
			

			
			cotizaciones.setCondicionesTarifa(condicionesTarifa);
			//cotizaciones.setDomiciliado(curp);
			//cotizaciones.setEjecutivoC(curp);
			cotizaciones.setEnganche(0.0);
			cotizaciones.setFechaFin(new Date());
			cotizaciones.setFechaInicio(new Date());
			//cotizaciones.setFechaInicioCarencia(null);
			cotizaciones.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(4L));
			cotizaciones.setIdCotizacion(idCotizacion);
			cotizaciones.setMensualidad(generales.getMensualidadOrigen());
			cotizaciones.setNumCuenta("");
			//cotizaciones.setOriginalComisionInteres(null);
			//cotizaciones.setOriginalComisionIva(null);
			cotizaciones.setPlazo(generales.getPlazoNuevo());
			//cotizaciones.setPlazoCarencia(idCotizacion);
			//cotizaciones.setRegionalCi(curp);
			//cotizaciones.setResidenciaMovtosCotizacions(null);
			//cotizaciones.setSucursalCi(curp);
			//cotizaciones.setTipoCotizacion(curp);
			//cotizaciones.setTitularCuenta(curp);
			cotizaciones.setValorVehiculo(generales.getValorVehiculo());
			//cotizaciones.setVariantesConfianzas(null);
			//cotizaciones.setVariantesExtras(null);
			cotizaciones.setVendedor("X");
			guardar(cotizaciones);
			
			ResidenciaMovtosCotizacion residenciaMovtosCotizacion = new ResidenciaMovtosCotizacion();
			residenciaMovtosCotizacion.setMonto(generales.getImporteFinanciarNuevo());
			residenciaMovtosCotizacion.setCatFormaLiquidacion(new CatFormaLiquidacion(1L));
			residenciaMovtosCotizacion.setId(new ResidenciaMovtosCotizacionId(new CatOpcionesAccesorios(1L),new Cotizaciones(idCotizacion)));
			guardar(residenciaMovtosCotizacion);
			
			CatProveedores catProveedores =  (CatProveedores) findUniqueByProperties(CatProveedores.class, "idProveedor = ? ", 2796L);
			RelPagoProveedor relPagoProveedor = new RelPagoProveedor();
			relPagoProveedor.setId(new RelPagoProveedorId());
			relPagoProveedor.getId().setCatProveedores(catProveedores);
			relPagoProveedor.getId().setResidenciaMovtosCotizacion(residenciaMovtosCotizacion);
			guardar(relPagoProveedor);
			
			Prospecto prospectoProsFisico = new Prospecto();
			prospectoProsFisico.setId(new ProspectoId());
			prospectoProsFisico.getId().setCatPersonas(new CatPersonas(1L));
			prospectoProsFisico.getId().setCatAccesorios(new CatAccesorios(4L));
			prospectoProsFisico.getId().setIdPersona(idPersona);
			prospectoProsFisico.getId().setIdAccesorio(idProsFisico);
			prospectoProsFisico.getId().setCatRoles(new CatRoles(1L));
			prospectoProsFisico.setStatusActivo("S");
			prospectoProsFisico.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoProsFisico);
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoProsFisicoAval = new Prospecto();
				prospectoProsFisicoAval.setId(new ProspectoId());
				prospectoProsFisicoAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoProsFisicoAval.getId().setCatAccesorios(new CatAccesorios(4L));
				prospectoProsFisicoAval.getId().setIdPersona(idPersonaAval);
				prospectoProsFisicoAval.getId().setIdAccesorio(idProsFisicoAval);
				prospectoProsFisicoAval.getId().setCatRoles(new CatRoles(2L));
				prospectoProsFisicoAval.setStatusActivo("S");
				prospectoProsFisicoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoProsFisicoAval);
			}
			////////////////////////////////
			
			Prospecto prospectoDomicilio = new Prospecto();
			prospectoDomicilio.setId(new ProspectoId());
			prospectoDomicilio.getId().setCatPersonas(new CatPersonas(1L));
			prospectoDomicilio.getId().setCatAccesorios(new CatAccesorios(1L));
			prospectoDomicilio.getId().setIdPersona(idPersona);
			prospectoDomicilio.getId().setIdAccesorio(idDomicilio);
			prospectoDomicilio.getId().setCatRoles(new CatRoles(1L));
			prospectoDomicilio.setStatusActivo("S");
			prospectoDomicilio.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDomicilio);	
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoDomicilioAval = new Prospecto();
				prospectoDomicilioAval.setId(new ProspectoId());
				prospectoDomicilioAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoDomicilioAval.getId().setCatAccesorios(new CatAccesorios(1L));
				prospectoDomicilioAval.getId().setIdPersona(idPersonaAval);
				prospectoDomicilioAval.getId().setIdAccesorio(idDomicilioAval);
				prospectoDomicilioAval.getId().setCatRoles(new CatRoles(2L));
				prospectoDomicilioAval.setStatusActivo("S");
				prospectoDomicilioAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoDomicilioAval);
			}
			////////////////////////////////
			
			Prospecto prospectoTelefono = new Prospecto();
			prospectoTelefono.setId(new ProspectoId());
			prospectoTelefono.getId().setCatPersonas(new CatPersonas(1L));
			prospectoTelefono.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefono.getId().setIdPersona(idPersona);
			prospectoTelefono.getId().setIdAccesorio(idTelefono);
			prospectoTelefono.getId().setCatRoles(new CatRoles(1L));
			prospectoTelefono.setStatusActivo("S");
			prospectoTelefono.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefono);
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoTelefonoAval = new Prospecto();
				prospectoTelefonoAval.setId(new ProspectoId());
				prospectoTelefonoAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoTelefonoAval.getId().setCatAccesorios(new CatAccesorios(2L));
				prospectoTelefonoAval.getId().setIdPersona(idPersonaAval);
				prospectoTelefonoAval.getId().setIdAccesorio(idTelefonoAval);
				prospectoTelefonoAval.getId().setCatRoles(new CatRoles(2L));
				prospectoTelefonoAval.setStatusActivo("S");
				prospectoTelefonoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoTelefonoAval);
			}
			//////////////////////////////// VEHICULO Y COTIZACION
			
			//if(fmatFTCatModeloBroker != null) {
				Prospecto prospectoVehiculo = new Prospecto();
				prospectoVehiculo.setId(new ProspectoId());
				prospectoVehiculo.getId().setCatPersonas(new CatPersonas(1L));
				prospectoVehiculo.getId().setCatAccesorios(new CatAccesorios(14L));
				prospectoVehiculo.getId().setIdPersona(idPersona);
				prospectoVehiculo.getId().setIdAccesorio(idVehiculo);
				prospectoVehiculo.getId().setCatRoles(new CatRoles(1L));
				prospectoVehiculo.setStatusActivo("S");
				prospectoVehiculo.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoVehiculo);
			//}	
			
			Prospecto prospectoCotizacion = new Prospecto();
			prospectoCotizacion.setId(new ProspectoId());
			prospectoCotizacion.getId().setCatPersonas(new CatPersonas(1L));
			prospectoCotizacion.getId().setCatAccesorios(new CatAccesorios(8L));
			prospectoCotizacion.getId().setIdPersona(idVehiculo);
			prospectoCotizacion.getId().setIdAccesorio(idCotizacion);
			prospectoCotizacion.getId().setCatRoles(new CatRoles(8L));
			prospectoCotizacion.setStatusActivo("S");
			prospectoCotizacion.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoCotizacion);
			
			Prospecto prospectoEmpleos = new Prospecto();
			prospectoEmpleos.setId(new ProspectoId());
			prospectoEmpleos.getId().setCatPersonas(new CatPersonas(1L));
			prospectoEmpleos.getId().setCatAccesorios(new CatAccesorios(3L));
			prospectoEmpleos.getId().setIdPersona(idPersona);
			prospectoEmpleos.getId().setIdAccesorio(idEmpleo);
			prospectoEmpleos.getId().setCatRoles(new CatRoles(1L));
			prospectoEmpleos.setStatusActivo("S");
			prospectoEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoEmpleos);
			
			Prospecto prospectoDomicilioEmpleos = new Prospecto();
			prospectoDomicilioEmpleos.setId(new ProspectoId());
			prospectoDomicilioEmpleos.getId().setCatPersonas(new CatPersonas(2L));
			prospectoDomicilioEmpleos.getId().setCatAccesorios(new CatAccesorios(1L));
			prospectoDomicilioEmpleos.getId().setIdPersona(idEmpleo);
			prospectoDomicilioEmpleos.getId().setIdAccesorio(idDomicilioEmpleo);
			prospectoDomicilioEmpleos.getId().setCatRoles(new CatRoles(6L));
			prospectoDomicilioEmpleos.setStatusActivo("S");
			prospectoDomicilioEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDomicilioEmpleos);				
			
			Prospecto prospectoTelefonoEmpleos = new Prospecto();
			prospectoTelefonoEmpleos.setId(new ProspectoId());
			prospectoTelefonoEmpleos.getId().setCatPersonas(new CatPersonas(2L));
			prospectoTelefonoEmpleos.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoEmpleos.getId().setIdPersona(idEmpleo);
			prospectoTelefonoEmpleos.getId().setIdAccesorio(idTelefonoEmpleo);
			prospectoTelefonoEmpleos.getId().setCatRoles(new CatRoles(6L));
			prospectoTelefonoEmpleos.setStatusActivo("S");
			prospectoTelefonoEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoEmpleos);
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoEmpleosAval = new Prospecto();
				prospectoEmpleosAval.setId(new ProspectoId());
				prospectoEmpleosAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(3L));
				prospectoEmpleosAval.getId().setIdPersona(idPersonaAval);
				prospectoEmpleosAval.getId().setIdAccesorio(idEmpleoAval);
				prospectoEmpleosAval.getId().setCatRoles(new CatRoles(2L));
				prospectoEmpleosAval.setStatusActivo("S");
				prospectoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoEmpleosAval);
				
				Prospecto prospectoDomicilioEmpleosAval = new Prospecto();
				prospectoDomicilioEmpleosAval.setId(new ProspectoId());
				prospectoDomicilioEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
				prospectoDomicilioEmpleosAval.getId().setCatAccesorios(new CatAccesorios(1L));
				prospectoDomicilioEmpleosAval.getId().setIdPersona(idEmpleoAval);
				prospectoDomicilioEmpleosAval.getId().setIdAccesorio(idDomicilioEmpleoAval);
				prospectoDomicilioEmpleosAval.getId().setCatRoles(new CatRoles(6L));
				prospectoDomicilioEmpleosAval.setStatusActivo("S");
				prospectoDomicilioEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoDomicilioEmpleosAval);				
				
				Prospecto prospectoTelefonoEmpleosAval = new Prospecto();
				prospectoTelefonoEmpleosAval.setId(new ProspectoId());
				prospectoTelefonoEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
				prospectoTelefonoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(2L));
				prospectoTelefonoEmpleosAval.getId().setIdPersona(idEmpleoAval);
				prospectoTelefonoEmpleosAval.getId().setIdAccesorio(idTelefonoEmpleoAval);
				prospectoTelefonoEmpleosAval.getId().setCatRoles(new CatRoles(6L));
				prospectoTelefonoEmpleosAval.setStatusActivo("S");
				prospectoTelefonoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoTelefonoEmpleosAval);
			}
			////////////////////////////////
			
			Prospecto prospectoEconomica = new Prospecto();
			prospectoEconomica.setId(new ProspectoId());
			prospectoEconomica.getId().setCatPersonas(new CatPersonas(1L));
			prospectoEconomica.getId().setCatAccesorios(new CatAccesorios(6L));
			prospectoEconomica.getId().setIdPersona(idPersona);
			prospectoEconomica.getId().setIdAccesorio(idIef);
			prospectoEconomica.getId().setCatRoles(new CatRoles(1L));
			prospectoEconomica.setStatusActivo("S");
			prospectoEconomica.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoEconomica);
			
			////////////////////////////////
			if(activarAval){
				Prospecto prospectoEconomicaAval = new Prospecto();
				prospectoEconomicaAval.setId(new ProspectoId());
				prospectoEconomicaAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoEconomicaAval.getId().setCatAccesorios(new CatAccesorios(6L));
				prospectoEconomicaAval.getId().setIdPersona(idPersonaAval);
				prospectoEconomicaAval.getId().setIdAccesorio(idIefAval);
				prospectoEconomicaAval.getId().setCatRoles(new CatRoles(2L));
				prospectoEconomicaAval.setStatusActivo("S");
				prospectoEconomicaAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoEconomicaAval);
			}
			////////////////////////////////
			
			Prospecto prospectoPersonalesUno = new Prospecto();
			prospectoPersonalesUno.setId(new ProspectoId());
			prospectoPersonalesUno.getId().setCatPersonas(new CatPersonas(1L));
			prospectoPersonalesUno.getId().setCatAccesorios(new CatAccesorios(17L));
			prospectoPersonalesUno.getId().setIdPersona(idPersona);
			prospectoPersonalesUno.getId().setIdAccesorio(idRefPersonalesUno);
			prospectoPersonalesUno.getId().setCatRoles(new CatRoles(1L));
			prospectoPersonalesUno.setStatusActivo("S");
			prospectoPersonalesUno.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoPersonalesUno);
			
			Prospecto prospectoTelefonoPersonalesUno = new Prospecto();
			prospectoTelefonoPersonalesUno.setId(new ProspectoId());
			prospectoTelefonoPersonalesUno.getId().setCatPersonas(new CatPersonas(1L));
			prospectoTelefonoPersonalesUno.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoPersonalesUno.getId().setIdPersona(idRefPersonalesUno);
			prospectoTelefonoPersonalesUno.getId().setIdAccesorio(idTelefonoPersonalesUno);
			prospectoTelefonoPersonalesUno.getId().setCatRoles(new CatRoles(9L));
			prospectoTelefonoPersonalesUno.setStatusActivo("S");
			prospectoTelefonoPersonalesUno.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoPersonalesUno);
			
			Prospecto prospectoPersonalesDos = new Prospecto();
			prospectoPersonalesDos.setId(new ProspectoId());
			prospectoPersonalesDos.getId().setCatPersonas(new CatPersonas(1L));
			prospectoPersonalesDos.getId().setCatAccesorios(new CatAccesorios(17L));
			prospectoPersonalesDos.getId().setIdPersona(idPersona);
			prospectoPersonalesDos.getId().setIdAccesorio(idRefPersonalesDos);
			prospectoPersonalesDos.getId().setCatRoles(new CatRoles(1L));
			prospectoPersonalesDos.setStatusActivo("S");
			prospectoPersonalesDos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoPersonalesDos);
			
			Prospecto prospectoTelefonoPersonalesDos = new Prospecto();
			prospectoTelefonoPersonalesDos.setId(new ProspectoId());
			prospectoTelefonoPersonalesDos.getId().setCatPersonas(new CatPersonas(1L));
			prospectoTelefonoPersonalesDos.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoPersonalesDos.getId().setIdPersona(idRefPersonalesDos);
			prospectoTelefonoPersonalesDos.getId().setIdAccesorio(idTelefonoPersonalesDos);
			prospectoTelefonoPersonalesDos.getId().setCatRoles(new CatRoles(9L));
			prospectoTelefonoPersonalesDos.setStatusActivo("S");
			prospectoTelefonoPersonalesDos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoPersonalesDos);
			
			Prospecto prospectoDocumentos = new Prospecto();
			prospectoDocumentos.setId(new ProspectoId());
			prospectoDocumentos.getId().setCatPersonas(new CatPersonas(1L));
			prospectoDocumentos.getId().setCatAccesorios(new CatAccesorios(10L));
			prospectoDocumentos.getId().setIdPersona(idPersona);
			prospectoDocumentos.getId().setIdAccesorio(documentos.getIdDocumento());
			prospectoDocumentos.getId().setCatRoles(new CatRoles(1L));
			prospectoDocumentos.setStatusActivo("S");
			prospectoDocumentos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDocumentos);
			
			if(activarAval){
				Prospecto prospectoDocumentosAval = new Prospecto();
				prospectoDocumentosAval.setId(new ProspectoId());
				prospectoDocumentosAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoDocumentosAval.getId().setCatAccesorios(new CatAccesorios(10L));
				prospectoDocumentosAval.getId().setIdPersona(idPersonaAval);
				prospectoDocumentosAval.getId().setIdAccesorio(documentosAval.getIdDocumentoAval());
				prospectoDocumentosAval.getId().setCatRoles(new CatRoles(2L));
				prospectoDocumentosAval.setStatusActivo("S");
				prospectoDocumentosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoDocumentosAval);
			}
			
			if(activarAval) {
				Prospecto prospectoParentesco = new Prospecto();
				prospectoParentesco.setId(new ProspectoId());
				prospectoParentesco.getId().setCatPersonas(new CatPersonas(1L));
				prospectoParentesco.getId().setCatAccesorios(new CatAccesorios(17L));
				prospectoParentesco.getId().setIdPersona(idPersonaAval);
				prospectoParentesco.getId().setIdAccesorio(idRefPersonalesParentesco);
				prospectoParentesco.getId().setCatRoles(new CatRoles(2L));
				prospectoParentesco.setStatusActivo("S");
				prospectoParentesco.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoParentesco);
			}
			
			if(activarExtranjero) {
				FmatfTSoliciExtranjero fmatfTSoliciExtranjero = new FmatfTSoliciExtranjero();
				
				fmatfTSoliciExtranjero.setAniosResidencia(extranjero.getAniosResidenciaExtranjero());
				fmatfTSoliciExtranjero.setFechaVencimiFormaMig(extranjero.getFechaVencimiFormaMig());
				fmatfTSoliciExtranjero.setFechaVencimiPasap(extranjero.getFechaVencimiPasap());
				fmatfTSoliciExtranjero.setFmatfTDocumentoMigratorio(new FmatfTDocumentoMigratorio(extranjero.getIdDocumentoMigratorio()));
				fmatfTSoliciExtranjero.setFmatfTTipoResidenciaExtran(new FmatfTTipoResidenciaExtran());
				fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().setIdTipoResidencia(extranjero.getIdTipoResidencia());
				fmatfTSoliciExtranjero.setNumeroDocumMigratorio(extranjero.getNumeroDocumMigratorio());
				fmatfTSoliciExtranjero.setNumIdentFiscal(extranjero.getNumIdentFiscal());
				fmatfTSoliciExtranjero.setNumPasaporte(extranjero.getNumPasaporte());
				fmatfTSoliciExtranjero.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				
				CatNacionalidades catNacionalidadesExtran = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", extranjero.getCveNacionalidadExtranjero());
				
				fmatfTSoliciExtranjero.setPaisQueAsigna(new CatNacionalidades(catNacionalidadesExtran.getCveNacionalidad()));
				fmatfTSoliciExtranjero.setResidenciaEnPais(extranjero.getResidenciaEnPais());	
				fmatfTSoliciExtranjero.setEstadoExtranjero(extranjero.getEstadoExtranjero());
				fmatfTSoliciExtranjero.setFisicas(new Fisicas(idPersona));
				fmatfTSoliciExtranjero.setTipo_pep("TITULAR");
				guardar(fmatfTSoliciExtranjero);
			}
			
			FmatFtPanelControl fmatFtPanelControl = (FmatFtPanelControl) findUniqueByProperties(FmatFtPanelControl.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			if(fmatFtPanelControl != null) {

				fmatFtPanelControl.setFecha(new Date());
				fmatFtPanelControl.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatFtPanelControl.setLdVinculado(generales.getLd());
				
				fmatFtPanelControl.setAseguradoraAutoOrigen(generales.getAseguradoraAuto());
				fmatFtPanelControl.setAseguradoraVidaOrigen("");
				fmatFtPanelControl.setSeguroAutoOrigen(Parser.round2(generales.getSeguroAuto()));
				fmatFtPanelControl.setSeguroVidaOrigen(Parser.round2(generales.getSeguroVida()));
				fmatFtPanelControl.setPlazoOriginal(generales.getPlazoOriginal());
				fmatFtPanelControl.setImporteFinanciarOrigen(Parser.round2(generales.getImporteFinanciarOriginal()));
				fmatFtPanelControl.setFechaFirma(Parser.mkDate(generales.getFechaFirma()));
				guardar(fmatFtPanelControl);
			}else {
				
				FmatFtPanelControl fmatFtPanelControlNuevo = new FmatFtPanelControl();
				fmatFtPanelControlNuevo.setFecha(new Date());
				fmatFtPanelControlNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatFtPanelControlNuevo.setLdVinculado(generales.getLd());
				
				fmatFtPanelControlNuevo.setAseguradoraAutoOrigen(generales.getAseguradoraAuto());
				fmatFtPanelControlNuevo.setAseguradoraVidaOrigen("");
				fmatFtPanelControlNuevo.setSeguroAutoOrigen(Parser.round2(generales.getSeguroAuto()));
				fmatFtPanelControlNuevo.setSeguroVidaOrigen(Parser.round2(generales.getSeguroVida()));
				fmatFtPanelControlNuevo.setPlazoOriginal(generales.getPlazoOriginal());
				fmatFtPanelControlNuevo.setImporteFinanciarOrigen(Parser.round2(generales.getImporteFinanciarOriginal()));
				fmatFtPanelControlNuevo.setFechaFirma(Parser.mkDate(generales.getFechaFirma()));
				guardar(fmatFtPanelControlNuevo);
			}		
			System.out.println("LD: "+generales.getLd());
			
			respuestaArray[0] = idProsOper.toString();
			respuestaArray[1] = faltantesDatosGenerales;
			respuestaArray[2] = faltantesDatosLaborales;
			respuestaArray[3] = faltantesDatosEconomicos;
			respuestaArray[4] = faltantesDatosPersonalesUno;
			respuestaArray[5] = faltantesDatosPersonalesDos;
			respuestaArray[6] = faltantesDatosDocumentos;
			respuestaArray[7] = faltantesDatosVehiculo;
			respuestaArray[8] = faltantesDatosExtranjero;
			respuestaArray[9] = faltantesDatosGeneralesAval;
			respuestaArray[10] = faltantesDatosLaboralesAval;
			respuestaArray[11]= faltantesDatosEconomicosAval;
			respuestaArray[12]= faltantesDatosDocumentosAval;
			respuestaArray[13] = "se guardo la solictud "+idProsOper;
			
			return respuestaArray;
			
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarSolicitudPanelSolar");
			}
	}
		
		
		

		public String[] guardarSolicitudParcialSubprime(final DatosGeneralesSubprimeBean generales, final DatosLaboralesSubprimeBean laborales
				, final DatosEconomicosSubprimeBean economicos, final DatosRefPersonalesUnoSubprimeBean personalesUno
				, final DatosRefPersonalesDosSubprimeBean personalesDos
				, final DatosDocumentosSubprimeBean documentos, final DatosVehiculoSubprimeBean vehiculo, final DatosExtranjeroSubprimeBean extranjero
				, final DatosGeneralesAvalSubprimeBean generalesAval, final DatosLaboralesAvalSubprimeBean laboralesAval
				, final DatosEconomicosAvalSubprimeBean economicosAval, final DatosDocumentosAvalSubprimeBean documentosAval
				, final Boolean activarAval, final Boolean activarExtranjero) 
						throws FinanMadridException {
			log.debug("Cargando guardarSolicitudParcialSubprime...");
			try {
			
				String faltantesDatosGenerales = "+FALTANTES_GENERALES: ";
				if(generales.getAntiguedadAnios()==null) {
					faltantesDatosGenerales += " AntiguedadAnios|";
				}
				if(generales.getAntiguedadMeses()==null) {
					faltantesDatosGenerales += "AntiguedadMeses|";
				}	
//				if(generales.getCargo()==null) {
//					faltantesDatosGenerales += "getCargo|";
//				}	
				if(generales.getCelularNumero()==null) {
					faltantesDatosGenerales += "CelularNumero|";
				}	
				if(generales.getClaveCiudad()==null) {
					faltantesDatosGenerales += "ClaveCiudad|";
				}	
				if(generales.getClaveCodigoPostal()==null) {
					faltantesDatosGenerales += "ClaveCodigoPostal|";
				}	
				if(generales.getClaveColonia()==null) {
					faltantesDatosGenerales += "ClaveColonia|";
				}	
				if(generales.getClaveEstado()==null) {
					faltantesDatosGenerales += "ClaveEstado|";
				}	
				Boolean coloniaValidaGenerales = false;
				if(generales.getClaveEstado()!=null && generales.getClaveColonia()!=null && 
						generales.getClaveCodigoPostal()!=null && generales.getClaveCiudad() != null) {

					Long conteoValidador = 0L;
					List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
					if(!cpList.isEmpty()) {
						for (Cp element : cpList) {
							List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
							
							if(!catCiudadesList.isEmpty()) {
								conteoValidador++;
								coloniaValidaGenerales = true;
							}
						}
					}
					if(conteoValidador <= SiafaConstantes.CERO_LONG) {
						faltantesDatosGenerales += "No se encontro colonia|";
					}
				}
				if(generales.getCurp()==null) {
					faltantesDatosGenerales += "Curp|";
				}	
				if(generales.getCveEdoCivil()==null) {
					faltantesDatosGenerales += "CveEdoCivil|";
				}else {
					List<CatEstadosCivil> catEstadosCivilList = (List<CatEstadosCivil>)findByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ",generales.getCveEdoCivil());
					if(catEstadosCivilList.isEmpty()) {
						faltantesDatosGenerales += "CveEdoCivil|";
					}
				}	
				if(generales.getCveEstado()==null) {
					faltantesDatosGenerales += "CveEstado|";
				}else {
					List<CatEstados> catEstadosList = (List<CatEstados>)findByProperties(CatEstados.class, "cveEstado = ? ",generales.getCveEstado());
					if(catEstadosList.isEmpty()) {
						faltantesDatosGenerales += "CveEstado|";
					}
				}
				if(generales.getCveGradoEstudios()==null) {
					faltantesDatosGenerales += "CveGradoEstudios|";
				}else {
					List<CatEstudios> catEstudiosList = (List<CatEstudios>)findByProperties(CatEstudios.class, "cveGradoEstudios = ? ",generales.getCveGradoEstudios());
					if(catEstudiosList.isEmpty()) {
						faltantesDatosGenerales += "CveGradoEstudios|";
					}
				}
				if(generales.getCveNacionalidad()==null) {
					faltantesDatosGenerales += "CveNacionalidad|";
				}else {
					List<CatNacionalidades> catNacionalidadesList = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",generales.getCveNacionalidad());
					if(catNacionalidadesList.isEmpty()) {
						faltantesDatosGenerales += "CveNacionalidad|";
					}
				}	
				if(generales.getCveTipoCalle()==null) {
					faltantesDatosGenerales += "CveTipoCalle|";
				}else {
					List<CatTiposCalle> catSituacionViviendaList = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generales.getCveTipoCalle());
					if(catSituacionViviendaList.isEmpty()) {
						faltantesDatosGenerales += "CveTipoCalle|";
					}
				}
				if(generales.getCveVivienda()==null) {
					faltantesDatosGenerales += "CveVivienda|";
				}else {
					List<CatSituacionVivienda> catSituacionViviendaList = (List<CatSituacionVivienda>)findByProperties(CatSituacionVivienda.class, "cveVivienda = ? ",generales.getCveVivienda());
					if(catSituacionViviendaList.isEmpty()) {
						faltantesDatosGenerales += "CveVivienda|";
					}
				}	
				if(generales.getDependiente()==null) {
					faltantesDatosGenerales += "Dependiente|";
				}	
				if(generales.getEmail()==null) {
					faltantesDatosGenerales += "Email|";
				}	
				if(generales.getFechaNacimiento()==null) {
					faltantesDatosGenerales += "FechaNacimiento|";
				}	
				if(generales.getIdDatosPerNivel()==null) {
					faltantesDatosGenerales += "IdDatosPerNivel|";
				}else {
					List<DatosPerNiveles> datosPerNivelesList = (List<DatosPerNiveles>)findByProperties(DatosPerNiveles.class, "idDatosPerNivel = ? ",generales.getIdDatosPerNivel());
					if(datosPerNivelesList.isEmpty()) {
						faltantesDatosGenerales += "IdDatosPerNivel|";
					}
				}
				if(generales.getIdTiposDomicilios()==null) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}else {
					List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
					if(fmatfTCatTiposDomiciliosList.isEmpty()) {
						faltantesDatosGenerales += "IdTiposDomicilios|";
					}
				}
				if(generales.getLadaCelular()==null) {
					faltantesDatosGenerales += "LadaCelular|";
				}	
//				if(generales.getMaterno()==null) {
//					faltantesDatosGenerales += "getMaterno|";
//				}	
				if(generales.getNombre()==null) {
					faltantesDatosGenerales += "Nombre|";
				}	
				if(generales.getNombreCalle()==null) {
					faltantesDatosGenerales += "NombreCalle|";
				}	
				if(generales.getNumExterno()==null) {
					faltantesDatosGenerales += "NumExterno|";
				}	
//				if(generales.getNumInterno()==null) {
//					faltantesDatosGenerales += "getNumInterno|";
//				}	
				if(generales.getOcupadoCargoSiNo()==null) {
					faltantesDatosGenerales += "OcupadoCargoSiNo|";
				}	
				if(generales.getPaterno()==null) {
					faltantesDatosGenerales += "Paterno|";
				}	
				if(generales.getRfc()==null) {
					faltantesDatosGenerales += "Rfc|";
				}	
				if(generales.getSexo()==null) {
					faltantesDatosGenerales += "Sexo|";
				}else {
					if(!"M".equals(generales.getSexo())) {
						if(!"F".equals(generales.getSexo())) {
							faltantesDatosGenerales += "Sexo|";
						}
					}
				}	
				
				if(generales.getIdTiposDomicilios()==null) {
					faltantesDatosGenerales += "IdTiposDomicilios|";
				}else {
					List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosList = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generales.getIdTiposDomicilios());
					if(fmatfTCatTiposDomiciliosList.isEmpty()) {
						faltantesDatosGenerales += "IdTiposDomicilios|";
					}
				}
				
				
				if(generales.getCveTarifa()==null) {
					faltantesDatosGenerales += "CveTarifa|";
				}else {
					List<CatTarifas> catTarifasList = (List<CatTarifas>)findByProperties(CatTarifas.class, "cveTarifa = ? ",generales.getCveTarifa());
					if(catTarifasList.isEmpty()) {
						faltantesDatosGenerales += "cveTarifa|";
					}
				}	
				
				
				if(generales.getPlazo()==null) {
					faltantesDatosGenerales += "Plazo|";
				}	
				
				if(generales.getLocalizador()==null) {
					faltantesDatosGenerales += "Localizador|";
				}	
				
				if(generales.getAsistenciaIntegral()==null) {
					faltantesDatosGenerales += "AsistenciaIntegral|";
				}	
				
				if(generales.getGarantiaEstetica()==null) {
					faltantesDatosGenerales += "GarantiaEstetica|";
				}	
				
				if(generales.getCeroDeducible()==null) {
					faltantesDatosGenerales += "CeroDeducible|";
				}	
				
				if(generales.getLlantaRinLlaves()==null) {
					faltantesDatosGenerales += "LlantaRinLlaves|";
				}	
				
				if(generales.getAsistenciaFuneraria()==null) {
					faltantesDatosGenerales += "AsistenciaFuneraria|";
				}	
				
				if(generales.getCarCover()==null) {
					faltantesDatosGenerales += "CarCover|";
				}	
				
				if(generales.getSeguroAuto()==null) {
					faltantesDatosGenerales += "SeguroAuto|";
				}	
				
				if(generales.getSeguroVida()==null) {
					faltantesDatosGenerales += "SeguroVida|";
				}	
				
				if(generales.getAseguradoraAuto()==null) {
					faltantesDatosGenerales += "AseguradoraAuto|";
				}	
				
				
				
				String faltantesDatosLaborales = "+FALTANTES_LABORALES: ";
				if(laborales.getActividadPrincipal()==null) {
					faltantesDatosLaborales += "ActividadPrincipal|";
				}	
				if(laborales.getAntiguedadAniosLaborales()==null) {
					faltantesDatosLaborales += "AntiguedadAnios|";
				}	
				if(laborales.getAntiguedadMesesLaborales()==null) {
					faltantesDatosLaborales += "AntiguedadMeses|";
				}	
				if(laborales.getClaveCiudadLaborales()==null) {
					faltantesDatosLaborales += "ClaveCiudad|";
				}	
				if(laborales.getClaveCodigoPostalLaborales()==null) {
					faltantesDatosLaborales += "ClaveCodigoPostal|";
				}	
				if(laborales.getClaveColoniaLaborales()==null) {
					faltantesDatosLaborales += "ClaveColonia|";
				}	
				if(laborales.getClaveEstadoLaborales()==null) {
					faltantesDatosLaborales += "ClaveEstado|";
				}	
				Boolean coloniaValidaLaborales = false;
				if(laborales.getClaveEstadoLaborales()!=null && laborales.getClaveColoniaLaborales()!=null && 
						laborales.getClaveCodigoPostalLaborales()!=null && laborales.getClaveCiudadLaborales() != null) {

					Long conteoValidadorLaborales = 0L;
					List<Cp> cpListEmpleo = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							laborales.getClaveCodigoPostalLaborales(),Parser.mkLong(laborales.getClaveEstadoLaborales()),laborales.getClaveColoniaLaborales());
					if(!cpListEmpleo.isEmpty()) {
						for (Cp element : cpListEmpleo) {
							List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),laborales.getClaveCiudadLaborales());
							
							if(!catCiudadesList.isEmpty()) {
								conteoValidadorLaborales++;
								coloniaValidaLaborales = true;
							}
						}
					}
					if(conteoValidadorLaborales <= SiafaConstantes.CERO_LONG) {
						faltantesDatosLaborales += "No se encontro colonia|";
					}
				}
				if(laborales.getCveActividad()==null) {
					faltantesDatosLaborales += "CveActividad|";
				}else {
					List<CatActividades> catActividadesList = (List<CatActividades>)findByProperties(CatActividades.class, "cveActividad = ? ",laborales.getCveActividad());
					if(catActividadesList.isEmpty()) {
						faltantesDatosLaborales += "CveActividad|";
					}
				}	
				if(laborales.getCveContrato()==null) {
					faltantesDatosLaborales += "CveContrato|";
				}else {
					List<CatTiposContrato> catTiposContratoList = (List<CatTiposContrato>)findByProperties(CatTiposContrato.class, "cveContrato = ? ",laborales.getCveContrato());
					if(catTiposContratoList.isEmpty()) {
						faltantesDatosLaborales += "CveContrato|";
					}
				}	
				if(laborales.getCveProfesion()==null) {
					faltantesDatosLaborales += "CveProfesion|";
				}else {
					List<CatProfesiones> catProfesionesList = (List<CatProfesiones>)findByProperties(CatProfesiones.class, "cveProfesion = ? ",laborales.getCveProfesion());
					if(catProfesionesList.isEmpty()) {
						faltantesDatosLaborales += "CveProfesion|";
					}
				}
				if(laborales.getCveTipoCalleLaborales()==null) {
					faltantesDatosLaborales += "CveTipoCalle|";
				}else {
					List<CatTiposCalle> catTiposCalleList = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",laborales.getCveTipoCalleLaborales());
					if(catTiposCalleList.isEmpty()) {
						faltantesDatosLaborales += "CveTipoCalle|";
					}
				}	
				if(laborales.getEmailLaborales()==null) {
					faltantesDatosLaborales += "EmailLaborales|";
				}	
				if(laborales.getEmpresa()==null) {
					faltantesDatosLaborales += "Empresa|";
				}	
				if(laborales.getFechaContratoActual()==null) {
					faltantesDatosLaborales += "FechaContratoActual|";
				}	
				
				if(laborales.getIdActividadEcoCnbv()==null) {
					faltantesDatosLaborales += "IdActividadEcoCnbv|";
				}else {
					List<FmatfTCatActividadEcoCnbv> fmatfTCatActividadEcoCnbvList = (List<FmatfTCatActividadEcoCnbv>)findByProperties(FmatfTCatActividadEcoCnbv.class, "idActividadEcoCnbv = ? ",laborales.getIdActividadEcoCnbv());
					if(fmatfTCatActividadEcoCnbvList.isEmpty()) {
						faltantesDatosLaborales += "IdActividadEcoCnbv|";
					}
				}
				if(laborales.getIdCatSectorEmpresa()==null) {
					faltantesDatosLaborales += "IdCatSectorEmpresa|";
				}else {
					List<FmatfTCatSectorEmpresa> fmatfTCatSectorEmpresaList = (List<FmatfTCatSectorEmpresa>)findByProperties(FmatfTCatSectorEmpresa.class, "idCatSectorEmpresa = ? ",laborales.getIdCatSectorEmpresa());
					if(fmatfTCatSectorEmpresaList.isEmpty()) {
						faltantesDatosLaborales += "IdCatSectorEmpresa|";
					}
				}	
				if(laborales.getIdClienteEmpleado()==null) {
					faltantesDatosLaborales += "IdClienteEmpleado|";
				}else {
					List<FmatfTCatClienteEmpleado> fmatfTCatClienteEmpleadoList = (List<FmatfTCatClienteEmpleado>)findByProperties(FmatfTCatClienteEmpleado.class, "idClienteEmpleado = ? ",laborales.getIdClienteEmpleado());
					if(fmatfTCatClienteEmpleadoList.isEmpty()) {
						faltantesDatosLaborales += "IdClienteEmpleado|";
					}
				}	
				if(laborales.getIdEmpleoInegi()==null) {
					faltantesDatosLaborales += "IdEmpleoInegi|";
				}else {
					List<FmatFtEmpleoInegi> fmatFtEmpleoInegiList = (List<FmatFtEmpleoInegi>)findByProperties(FmatFtEmpleoInegi.class, "idEmpleoInegi = ? ",laborales.getIdEmpleoInegi());
					if(fmatFtEmpleoInegiList.isEmpty()) {
						faltantesDatosLaborales += "IdEmpleoInegi|";
					}
				}
				if(laborales.getIdRegimenFiscal()==null) {
					faltantesDatosLaborales += "IdRegimenFiscal|";
				}else {
					List<FmatfTCatRegimenFiscal> fmatfTCatRegimenFiscalList = (List<FmatfTCatRegimenFiscal>)findByProperties(FmatfTCatRegimenFiscal.class, "idRegimenFiscal = ? ",laborales.getIdRegimenFiscal());
					if(fmatfTCatRegimenFiscalList.isEmpty()) {
						faltantesDatosLaborales += "IdRegimenFiscal|";
					}
				}
				if(laborales.getInicioLaboral()==null) {
					faltantesDatosLaborales += "InicioLaboral|";
				}	
	
				if(laborales.getNombreCalleLaborales()==null) {
					faltantesDatosLaborales += "NombreCalle|";
				}	
				if(laborales.getNumExternoLaborales()==null) {
					faltantesDatosLaborales += "NumExterno|";
				}	
//				if(laborales.getNumInterno()==null) {
//					faltantesDatosLaborales += "getNumInterno|";
//				}	
				if(laborales.getOficinaExt()==null) {
					faltantesDatosLaborales += "OficinaExt|";
				}	
				if(laborales.getOficinaNumero()==null) {
					faltantesDatosLaborales += "OficinaNumero|";
				}	
				if(laborales.getPuesto()==null) {
					faltantesDatosLaborales += "Puesto|";
				}	
		
				
				
				String faltantesDatosEconomicos = "+FALTANTES_ECONOMICOS: ";
//				if(economicos.getBruto()==null) {
//					faltantesDatosEconomicos += "getBruto|";
//				}	

//				if(economicos.getEfirma()==null) {
//					faltantesDatosEconomicos += "getEfirma|";
//				}	
//				if(economicos.getEgresoAlquilerHipoteca()==null) {
//					faltantesDatosEconomicos += "getEgresoAlquilerHipoteca|";
//				}	
				if(economicos.getEgresoMensualFijo()==null) {
					faltantesDatosEconomicos += "EgresoMensualFijo|";
				}	
				if(economicos.getIdOrigenRecursos()==null) {
					faltantesDatosEconomicos += "IdOrigenRecursos|";
				}else {
					List<FmatfTCatOrigenRecursos> fmatfTCatOrigenRecursosList = (List<FmatfTCatOrigenRecursos>)findByProperties(FmatfTCatOrigenRecursos.class, "idOrigenRecursos = ? ",economicos.getIdOrigenRecursos());
					if(fmatfTCatOrigenRecursosList.isEmpty()) {
						faltantesDatosEconomicos += "IdOrigenRecursos|";
					}
				}
				if(economicos.getNeto()==null && economicos.getVariable()==null && economicos.getOtrosIngresos()==null ) {
						faltantesDatosEconomicos += "Neto o Variable o OtrosIngresos|";
				}	
				if(new Double(0.0).equals(economicos.getNeto()) && new Double(0.0).equals(economicos.getVariable()) && new Double(0.0).equals(economicos.getOtrosIngresos()) ) {
					faltantesDatosEconomicos += "Neto o Variable o OtrosIngresos|";
				}
				if(economicos.getVariable()!=null) {
					if(economicos.getVariable() > 0.0) {
						if(economicos.getConceptoVariable()==null) {
							faltantesDatosEconomicos += "ConceptoVariable|";
						}	
						
						if("".equals(economicos.getConceptoVariable().trim().replace("\"", ""))) {
							faltantesDatosEconomicos += "ConceptoVariable|";
						}	
					}
				}	
				if(economicos.getOtrosIngresos()!=null) {
					if(economicos.getOtrosIngresos() > 0.0) {
						if(economicos.getConceptoOtrosIngresos()==null) {
							faltantesDatosEconomicos += "ConceptoOtrosIngresos|";
						}	
						if("".equals(economicos.getConceptoOtrosIngresos().trim().replace("\"", ""))) {
							faltantesDatosEconomicos += "ConceptoOtrosIngresos|";
						}	
					}
				}	
				if(economicos.getVehiculoPropio()==null) {
					faltantesDatosEconomicos += "VehiculoPropio|";
				}	
				if("S".equals(economicos.getVehiculoPropio())) {
					if(economicos.getVehiculoPropioDescripcion()==null) {
						faltantesDatosEconomicos += "VehiculoPropioDescripcion|";
					}
					if("".equals(economicos.getVehiculoPropioDescripcion().trim().replace("\"", ""))) {
						faltantesDatosEconomicos += "VehiculoPropioDescripcion|";
					}	
				}
				if(economicos.getValorPatrimonio()!=null) {
					if(economicos.getValorPatrimonio() > 0.0) {
						if(economicos.getValorPatrimonioDescripcion()==null) {
							faltantesDatosEconomicos += "ValorPatrimonioDescripcion|";
						}
						if("".equals(economicos.getValorPatrimonioDescripcion().trim().replace("\"", ""))) {
							faltantesDatosEconomicos += "ValorPatrimonioDescripcion|";
						}
					}
				}	
				
				
				
				String faltantesDatosPersonalesUno = "+FALTANTES_REF_PER_UNO: ";
				if(personalesUno.getAniosConocerloReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "AniosConocerlo|";
				}	
				if(personalesUno.getCveParentescoReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "CveParentesco|";
				}else {
					List<CatParentescos> catParentescosList = (List<CatParentescos>)findByProperties(CatParentescos.class, "cveParentesco = ? ",personalesUno.getCveParentescoReferenciaUno());
					if(catParentescosList.isEmpty()) {
						faltantesDatosPersonalesUno += "CveParentesco|";
					}
				}
				if(personalesUno.getCveTipoTelefonoReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "CveTipoTelefono|";
				}else {
					List<CatTipoTelefonos> catTipoTelefonosList = (List<CatTipoTelefonos>)findByProperties(CatTipoTelefonos.class, "cveTipoTelefono = ? ",personalesUno.getCveTipoTelefonoReferenciaUno());
					if(catTipoTelefonosList.isEmpty()) {
						faltantesDatosPersonalesUno += "CveTipoTelefono|";
					}
				}	
//				if(personalesUno.getExtension()==null) {
//					faltantesDatosPersonalesUno += "getExtension|";
//				}	
				if(personalesUno.getLadaReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "Lada|";
				}	
//				if(personalesUno.getMaterno()==null) {
//					faltantesDatosPersonalesUno += "getMaterno|";
//				}	
				if(personalesUno.getNombreReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "Nombre|";
				}	
				if(personalesUno.getNumeroReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "Numero|";
				}	
				if(personalesUno.getPaternoReferenciaUno()==null) {
					faltantesDatosPersonalesUno += "Paterno|";
				}	
				
				
				
				String faltantesDatosPersonalesDos = "+FALTANTES_REF_PER_DOS: ";
				if(personalesDos.getAniosConocerloReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "AniosConocerlo|";
				}	
				if(personalesDos.getCveParentescoReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "CveParentesco|";
				}else {
					List<CatParentescos> catParentescosList = (List<CatParentescos>)findByProperties(CatParentescos.class, "cveParentesco = ? ",personalesDos.getCveParentescoReferenciaDos());
					if(catParentescosList.isEmpty()) {
						faltantesDatosPersonalesDos += "CveParentesco|";
					}
				}	
				if(personalesDos.getCveTipoTelefonoReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "CveTipoTelefono|";
				}else {
					List<CatTipoTelefonos> catTipoTelefonosList = (List<CatTipoTelefonos>)findByProperties(CatTipoTelefonos.class, "cveTipoTelefono = ? ",personalesDos.getCveTipoTelefonoReferenciaDos());
					if(catTipoTelefonosList.isEmpty()) {
						faltantesDatosPersonalesDos += "CveTipoTelefono|";
					}
				}			
//				if(personalesDos.getExtension()==null) {
//					faltantesDatosPersonalesDos += "getExtension|";
//				}	
				if(personalesDos.getLadaReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "Lada|";
				}	
//				if(personalesDos.getMaterno()==null) {
//					faltantesDatosPersonalesDos += "getMaterno|";
//				}	
				if(personalesDos.getNombreReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "Nombre|";
				}	
				if(personalesDos.getNumeroReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "Numero|";
				}	
				if(personalesDos.getPaternoReferenciaDos()==null) {
					faltantesDatosPersonalesDos += "Paterno|";
				}
		
				
				
				String faltantesDatosDocumentos = "+FALTANTES_DOCUMENTOS: ";
				if(documentos.getFechaExpiracion()==null) {
					faltantesDatosDocumentos += "FechaExpiracion|";
				}	
				if(documentos.getIdDocumento()==null) {
					faltantesDatosDocumentos += "IdDocumento|";
				}else {
					List<CatDocumentos> catDocumentosList = (List<CatDocumentos>)findByProperties(CatDocumentos.class, "id.idDocumento = ? ",documentos.getIdDocumento());
					if(catDocumentosList.isEmpty()) {
						faltantesDatosDocumentos += "IdDocumento|";
					}
				}	
				if(documentos.getNumeroIdentificacion()==null) {
					faltantesDatosDocumentos += "NumeroIdentificacion|";
				}	
					
				
				String faltantesDatosVehiculo = "+FALTANTES_VEHICULO:";
				if(vehiculo.getCveTipoVehiculo()==null) {
					faltantesDatosVehiculo += "CveTipoVehiculo|";
				}else {
					List<CatTipoVehiculo> catTipoVehiculoList = (List<CatTipoVehiculo>)findByProperties(CatTipoVehiculo.class, "cveTipoVehiculo = ? ",vehiculo.getCveTipoVehiculo());
					if(catTipoVehiculoList.isEmpty()) {
						faltantesDatosVehiculo += "CveTipoVehiculo|";
					}
				}	
				if(vehiculo.getCveUsoVehiculo()==null) {
					faltantesDatosVehiculo += "CveUsoVehiculo|";
				}else {
					List<FmatFTCatUsosBroker> fmatFTCatUsosBrokerList = (List<FmatFTCatUsosBroker>)findByProperties(FmatFTCatUsosBroker.class, "id.idUso = ? ",vehiculo.getCveUsoVehiculo());
					if(fmatFTCatUsosBrokerList.isEmpty()) {
						faltantesDatosVehiculo += "CveUsoVehiculo|";
					}
				}	
				if(vehiculo.getDescripcionCompletaVehiculo()==null) {
					faltantesDatosVehiculo += "DescripcionCompletaVehiculo|";
				}	
				if(vehiculo.getIdDescripcion()==null) {
					faltantesDatosVehiculo += "IdDescripcion|";
				}else {
					if(vehiculo.getIdDescripcion().length() != 12) {
						faltantesDatosVehiculo += "IdDescripcion no tiene 12 caracteres |";
					}else {
						FmatFTCatModeloBroker fmatFTCatModeloBroker =(FmatFTCatModeloBroker) findUniqueByProperties(FmatFTCatModeloBroker.class, "idDescripcion = ?", vehiculo.getIdDescripcion().trim());
						if(fmatFTCatModeloBroker == null) {
							faltantesDatosVehiculo += "IdDescripcion no se encuentra en el catalogo de autos de finanmadrid |";
						}
					}
				}	
				if(vehiculo.getIdTipoBroker()==null) {
					faltantesDatosVehiculo += "IdTipoBroker|";
				}else {
					List<FmatfTCatTipoBroker> fmatfTCatTipoBrokerList = (List<FmatfTCatTipoBroker>)findByProperties(FmatfTCatTipoBroker.class, "idTipoBroker = ? ",vehiculo.getIdTipoBroker());
					if(fmatfTCatTipoBrokerList.isEmpty()) {
						faltantesDatosVehiculo += "IdTipoBroker|";
					}
				}	
				if(vehiculo.getNuevoUsado()==null) {
					faltantesDatosVehiculo += "NuevoUsado|";
				}else {
					if(!"S".equals(vehiculo.getNuevoUsado())) {
						if(!"N".equals(vehiculo.getNuevoUsado())) {
							faltantesDatosVehiculo += "NuevoUsado|";
						}
					}
				}
			
				
			////////////AVAL
			String faltantesDatosGeneralesAval = "+FALTANTES_GENERALES_AVAL: ";
			String faltantesDatosLaboralesAval = "+FALTANTES_LABORALES_AVAL: ";
			String faltantesDatosEconomicosAval = "+FALTANTES_ECONOMICOS_AVAL: ";
			String faltantesDatosDocumentosAval = "+FALTANTES_DOCUMENTOS_AVAL: ";
			Boolean coloniaValidaGeneralesAval = false;
			Boolean coloniaValidaLaboralesAval = false;
				
			if(activarAval) {
								
					if(generalesAval.getCveParentescoAval()==null) {
						faltantesDatosGeneralesAval += "CveParentescoAval|";
					}
				
					if(generalesAval.getAntiguedadAniosAval()==null) {
						faltantesDatosGeneralesAval += " AntiguedadAniosAval|";
					}
					if(generalesAval.getAntiguedadMesesAval()==null) {
						faltantesDatosGeneralesAval += "AntiguedadMesesAval|";
					}	
//					if(generales.getCargo()==null) {
//						faltantesDatosGenerales += "getCargo|";
//					}	
					if(generalesAval.getCelularNumeroAval()==null) {
						faltantesDatosGeneralesAval += "CelularNumeroAval|";
					}	
					if(generalesAval.getClaveCiudadAval()==null) {
						faltantesDatosGeneralesAval += "ClaveCiudadAval|";
					}	
					if(generalesAval.getClaveCodigoPostalAval()==null) {
						faltantesDatosGeneralesAval += "ClaveCodigoPostalAval|";
					}	
					if(generalesAval.getClaveColoniaAval()==null) {
						faltantesDatosGeneralesAval += "ClaveColoniaAval|";
					}	
					if(generalesAval.getClaveEstadoAval()==null) {
						faltantesDatosGeneralesAval += "ClaveEstadoAval|";
					}	
					
					if(generalesAval.getClaveEstadoAval()!=null && generalesAval.getClaveColoniaAval()!=null && 
							generalesAval.getClaveCodigoPostalAval()!=null && generalesAval.getClaveCiudadAval() != null) {

						Long conteoValidadorAval = 0L;
						List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
								generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
						if(!cpListAval.isEmpty()) {
							for (Cp element : cpListAval) {
								List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
										element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
								
								if(!catCiudadesListAval.isEmpty()) {
									conteoValidadorAval++;
									coloniaValidaGeneralesAval = true;
								}
							}
						}
						if(conteoValidadorAval <= SiafaConstantes.CERO_LONG) {
							faltantesDatosGeneralesAval += "No se encontro coloniaAval|";
						}
					}
					if(generalesAval.getCurpAval()==null) {
						faltantesDatosGeneralesAval += "CurpAval|";
					}	
					if(generalesAval.getCveEdoCivilAval()==null) {
						faltantesDatosGeneralesAval += "CveEdoCivilAvalAval|";
					}else {
						List<CatEstadosCivil> catEstadosCivilListAval = (List<CatEstadosCivil>)findByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ",generalesAval.getCveEdoCivilAval());
						if(catEstadosCivilListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveEdoCivilAval|";
						}
					}	
					if(generalesAval.getCveEstadoAval()==null) {
						faltantesDatosGeneralesAval += "CveEstadoAval|";
					}else {
						List<CatEstados> catEstadosListAval = (List<CatEstados>)findByProperties(CatEstados.class, "cveEstado = ? ",generalesAval.getCveEstadoAval());
						if(catEstadosListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveEstadoAval|";
						}
					}
					if(generalesAval.getCveGradoEstudiosAval()==null) {
						faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
					}else {
						List<CatEstudios> catEstudiosListAval = (List<CatEstudios>)findByProperties(CatEstudios.class, "cveGradoEstudios = ? ",generalesAval.getCveGradoEstudiosAval());
						if(catEstudiosListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveGradoEstudiosAval|";
						}
					}
					if(generalesAval.getCveNacionalidadAval()==null) {
						faltantesDatosGeneralesAval += "CveNacionalidadAval|";
					}else {
						List<CatNacionalidades> catNacionalidadesListAval = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",generalesAval.getCveNacionalidadAval());
						if(catNacionalidadesListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveNacionalidadAval|";
						}
					}	
					if(generalesAval.getCveTipoCalleAval()==null) {
						faltantesDatosGeneralesAval += "CveTipoCalleAval|";
					}else {
						List<CatTiposCalle> catSituacionViviendaListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",generalesAval.getCveTipoCalleAval());
						if(catSituacionViviendaListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveTipoCalleAval|";
						}
					}
					if(generalesAval.getCveViviendaAval()==null) {
						faltantesDatosGeneralesAval += "CveViviendaAval|";
					}else {
						List<CatSituacionVivienda> catSituacionViviendaListAval = (List<CatSituacionVivienda>)findByProperties(CatSituacionVivienda.class, "cveVivienda = ? ",generalesAval.getCveViviendaAval());
						if(catSituacionViviendaListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "CveViviendaAval|";
						}
					}	
					if(generalesAval.getDependienteAval()==null) {
						faltantesDatosGeneralesAval += "DependienteAval|";
					}	
					if(generalesAval.getEmailAval()==null) {
						faltantesDatosGeneralesAval += "EmailAval|";
					}	
					if(generalesAval.getFechaNacimientoAval()==null) {
						faltantesDatosGeneralesAval += "FechaNacimientoAval|";
					}	

					if(generalesAval.getIdTiposDomiciliosAval()==null) {
						faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
					}else {
						List<FmatfTCatTiposDomicilios> fmatfTCatTiposDomiciliosListAval = (List<FmatfTCatTiposDomicilios>)findByProperties(FmatfTCatTiposDomicilios.class, "idTiposDomicilios = ? ",generalesAval.getIdTiposDomiciliosAval());
						if(fmatfTCatTiposDomiciliosListAval.isEmpty()) {
							faltantesDatosGeneralesAval += "IdTiposDomiciliosAval|";
						}
					}
					if(generalesAval.getLadaCelularAval()==null) {
						faltantesDatosGeneralesAval += "LadaCelularAval|";
					}	
//					if(generales.getMaterno()==null) {
//						faltantesDatosGenerales += "getMaterno|";
//					}	
					if(generalesAval.getNombreAval()==null) {
						faltantesDatosGeneralesAval += "NombreAval|";
					}	
					if(generalesAval.getNombreCalleAval()==null) {
						faltantesDatosGeneralesAval += "NombreCalleAval|";
					}	
					if(generalesAval.getNumExternoAval()==null) {
						faltantesDatosGeneralesAval += "NumExternoAval|";
					}	
//					if(generales.getNumInterno()==null) {
//						faltantesDatosGenerales += "getNumInterno|";
//					}	
					if(generalesAval.getOcupadoCargoSiNoAval()==null) {
						faltantesDatosGeneralesAval += "OcupadoCargoSiNoAval|";
					}	
					if(generalesAval.getPaternoAval()==null) {
						faltantesDatosGeneralesAval += "PaternoAval|";
					}	
					if(generalesAval.getRfcAval()==null) {
						faltantesDatosGeneralesAval += "RfcAval|";
					}	
					if(generalesAval.getSexoAval()==null) {
						faltantesDatosGeneralesAval += "SexoAval|";
					}else {
						if(!"M".equals(generalesAval.getSexoAval())) {
							if(!"F".equals(generalesAval.getSexoAval())) {
								faltantesDatosGeneralesAval += "SexoAval|";
							}
						}
					}	
					
					if(laboralesAval.getActividadPrincipalAval()==null) {
						faltantesDatosLaboralesAval += "ActividadPrincipalAval|";
					}	
					if(laboralesAval.getAntiguedadAniosLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "AntiguedadAniosAval|";
					}	
					if(laboralesAval.getAntiguedadMesesLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "AntiguedadMesesAval|";
					}	
					if(laboralesAval.getClaveCiudadLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveCiudadAval|";
					}	
					if(laboralesAval.getClaveCodigoPostalLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveCodigoPostalAval|";
					}	
					if(laboralesAval.getClaveColoniaLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveColoniaAval|";
					}	
					if(laboralesAval.getClaveEstadoLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "ClaveEstadoAval|";
					}	
					
					if(laboralesAval.getClaveEstadoLaboralesAval()!=null && laboralesAval.getClaveColoniaLaboralesAval()!=null && 
							laboralesAval.getClaveCodigoPostalLaboralesAval()!=null && laboralesAval.getClaveCiudadLaboralesAval() != null) {

						Long conteoValidadorLaboralesAval = 0L;
						List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
								laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
						if(!cpListEmpleoAval.isEmpty()) {
							for (Cp element : cpListEmpleoAval) {
								List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
										element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
								
								if(!catCiudadesListAval.isEmpty()) {
									conteoValidadorLaboralesAval++;
									coloniaValidaLaboralesAval = true;
								}
							}
						}
						if(conteoValidadorLaboralesAval <= SiafaConstantes.CERO_LONG) {
							faltantesDatosLaboralesAval += "	";
						}
					}
					if(laboralesAval.getCveActividadAval()==null) {
						faltantesDatosLaboralesAval += "CveActividadAval|";
					}else {
						List<CatActividades> catActividadesListAval = (List<CatActividades>)findByProperties(CatActividades.class, "cveActividad = ? ",laboralesAval.getCveActividadAval());
						if(catActividadesListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveActividadAval|";
						}
					}	
					if(laboralesAval.getCveContratoAval()==null) {
						faltantesDatosLaboralesAval += "CveContratoAval|";
					}else {
						List<CatTiposContrato> catTiposContratoListAval = (List<CatTiposContrato>)findByProperties(CatTiposContrato.class, "cveContrato = ? ",laboralesAval.getCveContratoAval());
						if(catTiposContratoListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveContratoAval|";
						}
					}	
					if(laboralesAval.getCveProfesionAval()==null) {
						faltantesDatosLaboralesAval += "CveProfesionAval|";
					}else {
						List<CatProfesiones> catProfesionesListAval = (List<CatProfesiones>)findByProperties(CatProfesiones.class, "cveProfesion = ? ",laboralesAval.getCveProfesionAval());
						if(catProfesionesListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveProfesionAval|";
						}
					}
					if(laboralesAval.getCveTipoCalleLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "CveTipoCalleAval|";
					}else {
						List<CatTiposCalle> catTiposCalleListAval = (List<CatTiposCalle>)findByProperties(CatTiposCalle.class, "cveTipoCalle = ? ",laboralesAval.getCveTipoCalleLaboralesAval());
						if(catTiposCalleListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "CveTipoCalleAval|";
						}
					}	
					if(laboralesAval.getEmailAval()==null) {
						faltantesDatosLaboralesAval += "EmailAval|";
					}	
					if(laboralesAval.getEmpresaAval()==null) {
						faltantesDatosLaboralesAval += "EmpresaAval|";
					}	
					if(laboralesAval.getFechaContratoActualAval()==null) {
						faltantesDatosLaboralesAval += "FechaContratoActualAval|";
					}	
					
					if(laboralesAval.getIdActividadEcoCnbvAval()==null) {
						faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
					}else {
						List<FmatfTCatActividadEcoCnbv> fmatfTCatActividadEcoCnbvListAval = (List<FmatfTCatActividadEcoCnbv>)findByProperties(FmatfTCatActividadEcoCnbv.class, "idActividadEcoCnbv = ? ",laboralesAval.getIdActividadEcoCnbvAval());
						if(fmatfTCatActividadEcoCnbvListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdActividadEcoCnbvAval|";
						}
					}
					if(laboralesAval.getIdCatSectorEmpresaAval()==null) {
						faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
					}else {
						List<FmatfTCatSectorEmpresa> fmatfTCatSectorEmpresaListAval = (List<FmatfTCatSectorEmpresa>)findByProperties(FmatfTCatSectorEmpresa.class, "idCatSectorEmpresa = ? ",laboralesAval.getIdCatSectorEmpresaAval());
						if(fmatfTCatSectorEmpresaListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdCatSectorEmpresaAval|";
						}
					}	
					if(laboralesAval.getIdClienteEmpleadoAval()==null) {
						faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
					}else {
						List<FmatfTCatClienteEmpleado> fmatfTCatClienteEmpleadoListAval = (List<FmatfTCatClienteEmpleado>)findByProperties(FmatfTCatClienteEmpleado.class, "idClienteEmpleado = ? ",laboralesAval.getIdClienteEmpleadoAval());
						if(fmatfTCatClienteEmpleadoListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdClienteEmpleadoAval|";
						}
					}	
					if(laboralesAval.getIdEmpleoInegiAval()==null) {
						faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
					}else {
						List<FmatFtEmpleoInegi> fmatFtEmpleoInegiListAval = (List<FmatFtEmpleoInegi>)findByProperties(FmatFtEmpleoInegi.class, "idEmpleoInegi = ? ",laboralesAval.getIdEmpleoInegiAval());
						if(fmatFtEmpleoInegiListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdEmpleoInegiAval|";
						}
					}
					if(laboralesAval.getIdRegimenFiscalAval()==null) {
						faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
					}else {
						List<FmatfTCatRegimenFiscal> fmatfTCatRegimenFiscalListAval = (List<FmatfTCatRegimenFiscal>)findByProperties(FmatfTCatRegimenFiscal.class, "idRegimenFiscal = ? ",laboralesAval.getIdRegimenFiscalAval());
						if(fmatfTCatRegimenFiscalListAval.isEmpty()) {
							faltantesDatosLaboralesAval += "IdRegimenFiscalAval|";
						}
					}
					if(laboralesAval.getInicioLaboralAval()==null) {
						faltantesDatosLaboralesAval += "InicioLaboralAval|";
					}	
	
					if(laboralesAval.getNombreCalleLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "NombreCalleAval|";
					}	
					if(laboralesAval.getNumExternoLaboralesAval()==null) {
						faltantesDatosLaboralesAval += "NumExternoAval|";
					}	
//					if(laborales.getNumInterno()==null) {
//						faltantesDatosLaborales += "getNumInterno|";
//					}	
					if(laboralesAval.getOficinaExtAval()==null) {
						faltantesDatosLaboralesAval += "OficinaExtAval|";
					}	
					if(laboralesAval.getOficinaNumeroAval()==null) {
						faltantesDatosLaboralesAval += "OficinaNumeroAval|";
					}	
					if(laboralesAval.getPuestoAval()==null) {
						faltantesDatosLaboralesAval += "PuestoAval|";
					}	
					
					
//					if(economicos.getBruto()==null) {
//						faltantesDatosEconomicos += "getBruto|";
//					}	

//					if(economicos.getEfirma()==null) {
//						faltantesDatosEconomicos += "getEfirma|";
//					}	
//					if(economicos.getEgresoAlquilerHipoteca()==null) {
//						faltantesDatosEconomicos += "getEgresoAlquilerHipoteca|";
//					}	
					if(economicosAval.getEgresoMensualFijoAval()==null) {
						faltantesDatosEconomicosAval += "EgresoMensualFijoAval|";
					}	
					if(economicosAval.getIdOrigenRecursosAval()==null) {
						faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
					}else {
						List<FmatfTCatOrigenRecursos> fmatfTCatOrigenRecursosListAval = (List<FmatfTCatOrigenRecursos>)findByProperties(FmatfTCatOrigenRecursos.class, "idOrigenRecursos = ? ",economicosAval.getIdOrigenRecursosAval());
						if(fmatfTCatOrigenRecursosListAval.isEmpty()) {
							faltantesDatosEconomicosAval += "IdOrigenRecursosAval|";
						}
					}
					if(economicosAval.getNetoAval()==null && economicosAval.getVariableAval()==null && economicosAval.getOtrosIngresosAval()==null ) {
							faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
					}	
					if(new Double(0.0).equals(economicosAval.getNetoAval()) && new Double(0.0).equals(economicosAval.getVariableAval()) && new Double(0.0).equals(economicosAval.getOtrosIngresosAval()) ) {
						faltantesDatosEconomicosAval += "NetoAval o VariableAval o OtrosIngresosAval|";
					}
					if(economicosAval.getVariableAval()!=null) {
						if(economicosAval.getVariableAval() > 0.0) {
							if(economicosAval.getConceptoVariableAval()==null) {
								faltantesDatosEconomicosAval += "ConceptoVariableAval|";
							}	
							
							if("".equals(economicosAval.getConceptoVariableAval().trim().replace("\"", ""))) {
								faltantesDatosEconomicosAval += "ConceptoVariableAval|";
							}	
						}
					}	
					if(economicosAval.getOtrosIngresosAval()!=null) {
						if(economicosAval.getOtrosIngresosAval() > 0.0) {
							if(economicosAval.getConceptoOtrosIngresosAval()==null) {
								faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
							}	
							if("".equals(economicosAval.getConceptoOtrosIngresosAval().trim().replace("\"", ""))) {
								faltantesDatosEconomicosAval += "ConceptoOtrosIngresosAval|";
							}	
						}
					}	
					if(economicosAval.getVehiculoPropioAval()==null) {
						faltantesDatosEconomicosAval += "VehiculoPropioAval|";
					}	
					if("S".equals(economicosAval.getVehiculoPropioAval())) {
						if(economicosAval.getVehiculoPropioDescripcionAval()==null) {
							faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
						}
						if("".equals(economicosAval.getVehiculoPropioDescripcionAval().trim().replace("\"", ""))) {
							faltantesDatosEconomicosAval += "VehiculoPropioDescripcionAval|";
						}	
					}
					if(economicosAval.getValorPatrimonioAval()!=null) {
						if(economicosAval.getValorPatrimonioAval() > 0.0) {
							if(economicosAval.getValorPatrimonioDescripcionAval()==null) {
								faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
							}
							if("".equals(economicosAval.getValorPatrimonioDescripcionAval().trim().replace("\"", ""))) {
								faltantesDatosEconomicosAval += "ValorPatrimonioDescripcionAval|";
							}
						}
					}	
					
					
					
					if(documentosAval.getFechaExpiracionAval()==null) {
						faltantesDatosDocumentosAval += "FechaExpiracionAval|";
					}	
					if(documentosAval.getIdDocumentoAval()==null) {
						faltantesDatosDocumentosAval += "IdDocumentoAval|";
					}else {
						List<CatDocumentos> catDocumentosListAval = (List<CatDocumentos>)findByProperties(CatDocumentos.class, "id.idDocumento = ? ",documentosAval.getIdDocumentoAval());
						if(catDocumentosListAval.isEmpty()) {
							faltantesDatosDocumentosAval += "IdDocumentoAval|";
						}
					}	
					if(documentosAval.getNumeroIdentificacionAval()==null) {
						faltantesDatosDocumentosAval += "NumeroIdentificacionAval|";
					}	
				
			}
			
			String faltantesDatosExtranjero = "+FALTANTES_EXTRANJERO: ";

			if(activarExtranjero) {
				
				if(extranjero.getNumIdentFiscal()==null) {
					faltantesDatosExtranjero += "numIdentFiscal|";
				}
				
				if(extranjero.getCveNacionalidadExtranjero()==null) {
					faltantesDatosExtranjero += "cveNacionalidadExtranjero|";
				}else {
					List<CatNacionalidades> cveNacionalidadExtranjeroList = (List<CatNacionalidades>)findByProperties(CatNacionalidades.class, "clavePais = ? ",extranjero.getCveNacionalidadExtranjero());
					if(cveNacionalidadExtranjeroList.isEmpty()) {
						faltantesDatosExtranjero += "cveNacionalidadExtranjero|";
					}
				}
				
				if(extranjero.getNumPasaporte()==null) {
					faltantesDatosExtranjero += "numPasaporte|";
				}
				
				if(extranjero.getFechaVencimiPasap()==null) {
					faltantesDatosExtranjero += "fechaVencimiPasap|";
				}
				
				if(extranjero.getResidenciaEnPais()==null) {
					faltantesDatosExtranjero += "residenciaEnPais|";
				}
				
				if(extranjero.getIdTipoResidencia()==null) {
					faltantesDatosExtranjero += "idTipoResidencia|";
				}else {
					List<FmatfTTipoResidenciaExtran> idTipoResidenciaList = (List<FmatfTTipoResidenciaExtran>)findByProperties(FmatfTTipoResidenciaExtran.class, "idTipoResidencia = ? ",extranjero.getIdTipoResidencia());
					if(idTipoResidenciaList.isEmpty()) {
						faltantesDatosExtranjero += "idTipoResidencia|";
					}
				}
				
				if(extranjero.getAniosResidenciaExtranjero()==null) {
					faltantesDatosExtranjero += "aniosResidenciaExtranjero|";
				}
				
				if(extranjero.getIdDocumentoMigratorio()==null) {
					faltantesDatosExtranjero += "idDocumentoMigratorio|";
				}else {
					List<FmatfTDocumentoMigratorio> idDocumentoMigratorioList = (List<FmatfTDocumentoMigratorio>)findByProperties(FmatfTDocumentoMigratorio.class, "idDocumentoMigratorio = ? ",extranjero.getIdDocumentoMigratorio());
					if(idDocumentoMigratorioList.isEmpty()) {
						faltantesDatosExtranjero += "idDocumentoMigratorio|";
					}
				}
				
				if(extranjero.getNumeroDocumMigratorio()==null) {
					faltantesDatosExtranjero += "numeroDocumMigratorio|";
				}
				
				if(extranjero.getFechaVencimiFormaMig()==null) {
					faltantesDatosExtranjero += "fechaVencimiFormaMig|";
				}
				
				if(extranjero.getEstadoExtranjero()==null) {
					faltantesDatosExtranjero += "estadoExtranjero|";
				}
				
			}
			
			String faltantesDatosGeneralesLimpio = faltantesDatosGenerales.replace("+FALTANTES_GENERALES:", "");
			String faltantesDatosLaboralesLimpio = faltantesDatosLaborales.replace("+FALTANTES_LABORALES:", "");
			String faltantesDatosEconomicosLimpio = faltantesDatosEconomicos.replace("+FALTANTES_ECONOMICOS:", "");
			String faltantesDatosPersonalesUnoLimpio = faltantesDatosPersonalesUno.replace("+FALTANTES_REF_PER_UNO:", "");
			String faltantesDatosPersonalesDosLimpio = faltantesDatosPersonalesDos.replace("+FALTANTES_REF_PER_DOS:", "");
			String faltantesDatosDocumentosLimpio = faltantesDatosDocumentos.replace("+FALTANTES_DOCUMENTOS:", "");
			String faltantesDatosVehiculoLimpio = faltantesDatosVehiculo.replace("+FALTANTES_VEHICULO:", "");
			String faltantesDatosExtranjeroLimpio = faltantesDatosExtranjero.replace("+FALTANTES_EXTRANJERO:", "");
			String faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAval.replace("+FALTANTES_GENERALES_AVAL:", "");
			String faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAval.replace("+FALTANTES_LABORALES_AVAL:", "");
			String faltantesDatosEconomicosAvalLimpio = faltantesDatosEconomicosAval.replace("+FALTANTES_ECONOMICOS_AVAL:", "");
			String faltantesDatosDocumentosAvalLimpio = faltantesDatosDocumentosAval.replace("+FALTANTES_DOCUMENTOS_AVAL:", "");
			
			
			faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.replace("No se encontro colonia|", "");
			faltantesDatosGeneralesLimpio = faltantesDatosGeneralesLimpio.trim();
			faltantesDatosLaboralesLimpio = faltantesDatosLaboralesLimpio.replace("No se encontro colonia|", "");
			faltantesDatosLaboralesLimpio =  faltantesDatosLaboralesLimpio.trim();
			faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.replace("se encontro coloniaAval|", "");
			faltantesDatosGeneralesAvalLimpio = faltantesDatosGeneralesAvalLimpio.trim();
			faltantesDatosLaboralesAvalLimpio = faltantesDatosLaboralesAvalLimpio.replace("se encontro coloniaAval|", "");
			faltantesDatosLaboralesAvalLimpio =  faltantesDatosLaboralesAvalLimpio.trim();
			
			faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.replace("IdDescripcion no se encuentra en el catalogo de autos de finanmadrid |", "");
			faltantesDatosVehiculoLimpio = faltantesDatosVehiculoLimpio.trim();
			
			
			String respuestaArray[] = new String[14];

			if(activarAval == false) {
				
				if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
						!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
						!"".equals(faltantesDatosExtranjeroLimpio.trim()) || !"".equals(faltantesDatosVehiculoLimpio.trim())) {
					respuestaArray[0] = "";
					respuestaArray[1] = faltantesDatosGenerales;
					respuestaArray[2] = faltantesDatosLaborales;
					respuestaArray[3] = faltantesDatosEconomicos;
					respuestaArray[4] = faltantesDatosPersonalesUno;
					respuestaArray[5] = faltantesDatosPersonalesDos;
					respuestaArray[6] = faltantesDatosDocumentos;
					respuestaArray[7] = faltantesDatosVehiculo;
					respuestaArray[8] = faltantesDatosExtranjero;
					respuestaArray[9] = "";
					respuestaArray[10] = "";
					respuestaArray[11]= "";
					respuestaArray[12]= "";
					respuestaArray[13] = "no se guardo la solicitud por falta de datos";
					return respuestaArray;
				}				
				
			}else if(activarAval) {
				
				if(!"".equals(faltantesDatosGeneralesLimpio.trim()) || !"".equals(faltantesDatosLaboralesLimpio.trim()) ||!"".equals(faltantesDatosEconomicosLimpio.trim()) ||
						!"".equals(faltantesDatosPersonalesUnoLimpio.trim()) ||!"".equals(faltantesDatosPersonalesDosLimpio.trim()) ||!"".equals(faltantesDatosDocumentosLimpio.trim()) ||
						!"".equals(faltantesDatosVehiculoLimpio.trim()) || !"".equals(faltantesDatosExtranjeroLimpio.trim()) ||
						!"".equals(faltantesDatosGeneralesAvalLimpio.trim()) || !"".equals(faltantesDatosLaboralesAvalLimpio.trim()) ||!"".equals(faltantesDatosEconomicosAvalLimpio.trim()) ||	
						!"".equals(faltantesDatosDocumentosAvalLimpio.trim())) {
					respuestaArray[0] = "";
					respuestaArray[1] = faltantesDatosGenerales;
					respuestaArray[2] = faltantesDatosLaborales;
					respuestaArray[3] = faltantesDatosEconomicos;
					respuestaArray[4] = faltantesDatosPersonalesUno;
					respuestaArray[5] = faltantesDatosPersonalesDos;
					respuestaArray[6] = faltantesDatosDocumentos;
					respuestaArray[7] = faltantesDatosVehiculo;
					respuestaArray[8] = faltantesDatosExtranjero;
					respuestaArray[9] = faltantesDatosGeneralesAval;
					respuestaArray[10] = faltantesDatosLaboralesAval;
					respuestaArray[11]= faltantesDatosEconomicosAval;
					respuestaArray[12]= faltantesDatosDocumentosAval;
					respuestaArray[13] = "no se guardo la solicitud por falta de datos";
					return respuestaArray;
				}
				
			}
			
			System.out.println("arranque guardado");
			
			Long idProsOper = getMaxID(ProspectoOperaciones.class, "idProsOper");
			ProspectoOperaciones prospectoOperaciones =  new ProspectoOperaciones();
			prospectoOperaciones.setIdProsOper(idProsOper);
			
			String rfc = generales.getRfc().toUpperCase();
			String rfcAval = "";
			
			if(activarAval) {
				rfcAval = generalesAval.getRfcAval().toUpperCase();	
			}
			
			prospectoOperaciones.setRfc(rfc.trim());
			prospectoOperaciones.setFechaEntrada(new Date());
			prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.PARCIAL.getClave()));
			prospectoOperaciones.setDatosPerNiveles(new DatosPerNiveles(generales.getIdDatosPerNivel()));
			prospectoOperaciones.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_SA));
			prospectoOperaciones.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(vehiculo.getIdTipoBroker()));
			guardar(prospectoOperaciones);
				
			Long idPersona = getMaxID(Fisicas.class, "idPersona");
			Long idPersonaAval = null;
			
			Fisicas fisicas =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", rfc);
			Fisicas fisicasAval =(Fisicas) findUniqueByProperties(Fisicas.class, "rfc = ?", rfcAval);
			
			if(fisicas == null) {
				
				Fisicas fisicasNuevo =  new Fisicas();
				fisicasNuevo.setIdPersona(idPersona);
				
				String paternoMayusculas = "";
				if(generales.getPaterno() != null) {
					paternoMayusculas = generales.getPaterno().toUpperCase();
				}
				String maternoMayusculas = "";
				if(generales.getMaterno() != null) {
					maternoMayusculas = generales.getMaterno().toUpperCase();
				}
				String nombreMayusculas = "";
				if(generales.getNombre() != null) {
					nombreMayusculas = generales.getNombre().toUpperCase();
				}
				
				fisicasNuevo.setPaterno(paternoMayusculas);
				fisicasNuevo.setMaterno(maternoMayusculas);
				fisicasNuevo.setNombre(nombreMayusculas);
				fisicasNuevo.setFechaNacimiento(generales.getFechaNacimiento());
				fisicasNuevo.setRfc(generales.getRfc());
				fisicasNuevo.setActividad(2);
				fisicasNuevo.setCatClavesBanxico(new CatClavesBanxico(0L));
				guardar(fisicasNuevo);
				
				
						if(fisicasAval == null) {
							if(activarAval) {
								Fisicas fisicasNuevoAval =  new Fisicas();
								idPersonaAval = idPersona+SiafaConstantes.UNO_LONG;
								fisicasNuevoAval.setIdPersona(idPersonaAval);
								
								String paternoMayusculasAval = "";
								if(generalesAval.getPaternoAval() != null) {
									paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
								}
								String maternoMayusculasAval = "";
								if(generalesAval.getMaternoAval() != null) {
									maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
								}
								String nombreMayusculasAval = "";
								if(generalesAval.getNombreAval() != null) {
									nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
								}
								
								fisicasNuevoAval.setPaterno(paternoMayusculasAval);
								fisicasNuevoAval.setMaterno(maternoMayusculasAval);
								fisicasNuevoAval.setNombre(nombreMayusculasAval);
								fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
								fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
								fisicasNuevoAval.setActividad(2);
								fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
								guardar(fisicasNuevoAval);
							}
						}else {
							idPersonaAval = fisicasAval.getIdPersona();
						}
			}else {
				
						idPersonaAval =  idPersona;
						idPersona = fisicas.getIdPersona();
				
						if(fisicasAval == null) {
							if(activarAval) {
								Fisicas fisicasNuevoAval =  new Fisicas();
								fisicasNuevoAval.setIdPersona(idPersonaAval);
								
								String paternoMayusculasAval = "";
								if(generalesAval.getPaternoAval() != null) {
									paternoMayusculasAval = (generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
								}
								String maternoMayusculasAval = "";
								if(generalesAval.getMaternoAval() != null) {
									maternoMayusculasAval = (generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
								}
								String nombreMayusculasAval = "";
								if(generalesAval.getNombreAval() != null) {
									nombreMayusculasAval = (generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
								}
								
								fisicasNuevoAval.setPaterno(paternoMayusculasAval);
								fisicasNuevoAval.setMaterno(maternoMayusculasAval);
								fisicasNuevoAval.setNombre(nombreMayusculasAval);
								fisicasNuevoAval.setFechaNacimiento(generalesAval.getFechaNacimientoAval());
								fisicasNuevoAval.setRfc(generalesAval.getRfcAval());
								fisicasNuevoAval.setActividad(2);
								fisicasNuevoAval.setCatClavesBanxico(new CatClavesBanxico(0L));
								guardar(fisicasNuevoAval);
							}
						}else {
							idPersonaAval = fisicasAval.getIdPersona();
						}
			}
			
			Long idProsFisico = getMaxID(ProspectosFisicos.class, "idProsFisico");
			ProspectosFisicos prospectosFisicos = new ProspectosFisicos();
			prospectosFisicos.setSexo(generales.getSexo());
			prospectosFisicos.setDependientes(generales.getDependiente());
			String curp = generales.getCurp().toUpperCase();
			prospectosFisicos.setCurp(curp.trim());
			prospectosFisicos.setCatEstudios(new CatEstudios(generales.getCveGradoEstudios()));
			prospectosFisicos.setCorreo(generales.getEmail());
			prospectosFisicos.setCatEstados(new CatEstados(generales.getCveEstado()));
			prospectosFisicos.setCatEstadosCivil(new CatEstadosCivil(generales.getCveEdoCivil()));
			
			CatNacionalidades catNacionalidades = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", generales.getCveNacionalidad());
			
			prospectosFisicos.setCatNacionalidades(new CatNacionalidades(catNacionalidades.getCveNacionalidad()));
			
			prospectosFisicos.setCatSituacionVivienda(new CatSituacionVivienda(generales.getCveVivienda()));
			if(generales.getCargo() != null) {
				prospectosFisicos.setCargoPublico(("null".equals(generales.getCargo())?"":generales.getCargo()));
			}
			prospectosFisicos.setCatProfesiones(new CatProfesiones(laborales.getCveProfesion()));
			prospectosFisicos.setInicioLaboral(laborales.getInicioLaboral());
			prospectosFisicos.setContratoActual(laborales.getFechaContratoActual());
			prospectosFisicos.setNumeroIdentificacion(documentos.getNumeroIdentificacion());
			prospectosFisicos.setFechaIdentificacionExpirada(documentos.getFechaExpiracion());
			guardar(prospectosFisicos);
			
			/////////////////////////////////////////////
			Long idProsFisicoAval = null;
			if(activarAval) {
				idProsFisicoAval = getMaxID(ProspectosFisicos.class, "idProsFisico");
				ProspectosFisicos prospectosFisicosAval = new ProspectosFisicos();
				prospectosFisicosAval.setSexo(generalesAval.getSexoAval());
				prospectosFisicosAval.setDependientes(generalesAval.getDependienteAval());
				String curpAval = generalesAval.getCurpAval().toUpperCase();
				prospectosFisicosAval.setCurp(curpAval.trim());
				prospectosFisicosAval.setCatEstudios(new CatEstudios(generalesAval.getCveGradoEstudiosAval()));
				prospectosFisicosAval.setCorreo(generalesAval.getEmailAval());
				prospectosFisicosAval.setCatEstados(new CatEstados(generalesAval.getCveEstadoAval()));
				prospectosFisicosAval.setCatEstadosCivil(new CatEstadosCivil(generalesAval.getCveEdoCivilAval()));
				
				CatNacionalidades catNacionalidadesAval = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", generalesAval.getCveNacionalidadAval());

				prospectosFisicosAval.setCatNacionalidades(new CatNacionalidades(catNacionalidadesAval.getCveNacionalidad()));
				prospectosFisicosAval.setCatSituacionVivienda(new CatSituacionVivienda(generalesAval.getCveViviendaAval()));
				if(generalesAval.getCargoAval() != null) {
					prospectosFisicosAval.setCargoPublico(("null".equals(generalesAval.getCargoAval())?"":generalesAval.getCargoAval()));
				}
				prospectosFisicosAval.setCatProfesiones(new CatProfesiones(laboralesAval.getCveProfesionAval()));
				prospectosFisicosAval.setInicioLaboral(laboralesAval.getInicioLaboralAval());
				prospectosFisicosAval.setContratoActual(laboralesAval.getFechaContratoActualAval());
				
				prospectosFisicosAval.setNumeroIdentificacion(documentosAval.getNumeroIdentificacionAval());
				prospectosFisicosAval.setFechaIdentificacionExpirada(documentosAval.getFechaExpiracionAval());
				guardar(prospectosFisicosAval);
			}
			/////////////////////////////////////////////
			
			Long idDomicilio = 0L;
		
			idDomicilio = getMaxID(Domicilios.class, "idDomicilio");
			Domicilios domicilios = new Domicilios();
			domicilios.setIdDomicilio(idDomicilio);
			domicilios.setCalle(generales.getNombreCalle());
			domicilios.setNumeroExt(generales.getNumExterno());
			domicilios.setNumeroInt(generales.getNumInterno());
			if(generales.getNumInterno() != null) {
				domicilios.setNumeroInt(("null".equals(generales.getNumInterno())?"":generales.getNumInterno()));
			}
			domicilios.setAniosResidencia(generales.getAntiguedadAnios());
			domicilios.setMesesResidencia(generales.getAntiguedadMeses());
			domicilios.setCatTiposCalle(new CatTiposCalle(generales.getCveTipoCalle()));
			
			if(coloniaValidaGenerales) {
				String asenta = "";
				String cp = "";
				Long cveCiudad = 0L;
				Long cveEstado = 0L;
				
				List<Cp> cpList = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
						generales.getClaveCodigoPostal(),Parser.mkLong(generales.getClaveEstado()),generales.getClaveColonia());
				if(!cpList.isEmpty()) {
					for (Cp element : cpList) {
						List<CatCiudades> catCiudadesList = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
								element.getCatCiudades().getCveCiudad(),generales.getClaveCiudad());
						
						if(!catCiudadesList.isEmpty()) {
							for (CatCiudades elementDos : catCiudadesList) {
								cveCiudad = elementDos.getCveCiudad();
								asenta = element.getIdCp().toString();
								cp = element.getCp();
								cveEstado = element.getCatEstados().getCveEstado();
								break;
							}
						}
					}
				}
			
				domicilios.setColonia(asenta);
				domicilios.setCp(cp);
				domicilios.setCatCiudades(new CatCiudades(cveCiudad));
				domicilios.setCatEstados(new CatEstados(cveEstado));
			}
			domicilios.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generales.getIdTiposDomicilios()));
			guardar(domicilios);
				
			/////////////////////////////////////////////	
			Long idDomicilioAval = null;
			if(activarAval) {
				idDomicilioAval = getMaxID(Domicilios.class, "idDomicilio");
				Domicilios domiciliosAval = new Domicilios();
				domiciliosAval.setIdDomicilio(idDomicilioAval);
				domiciliosAval.setCalle(generalesAval.getNombreCalleAval());
				domiciliosAval.setNumeroExt(generalesAval.getNumExternoAval());
				domiciliosAval.setNumeroInt(generalesAval.getNumInternoAval());
				if(generalesAval.getNumInternoAval() != null) {
					domiciliosAval.setNumeroInt(("null".equals(generalesAval.getNumInternoAval())?"":generalesAval.getNumInternoAval()));
				}
				domiciliosAval.setAniosResidencia(generalesAval.getAntiguedadAniosAval());
				domiciliosAval.setMesesResidencia(generalesAval.getAntiguedadMesesAval());
				domiciliosAval.setCatTiposCalle(new CatTiposCalle(generalesAval.getCveTipoCalleAval()));
				
				if(coloniaValidaGeneralesAval) {
					String asentaAval = "";
					String cpAval = "";
					Long cveCiudadAval = 0L;
					Long cveEstadoAval = 0L;
					
					List<Cp> cpListAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
							generalesAval.getClaveCodigoPostalAval(),Parser.mkLong(generalesAval.getClaveEstadoAval()),generalesAval.getClaveColoniaAval());
					if(!cpListAval.isEmpty()) {
						for (Cp element : cpListAval) {
							List<CatCiudades> catCiudadesListAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
									element.getCatCiudades().getCveCiudad(),generalesAval.getClaveCiudadAval());
							
							if(!catCiudadesListAval.isEmpty()) {
								for (CatCiudades elementDos : catCiudadesListAval) {
									cveCiudadAval = elementDos.getCveCiudad();
									asentaAval = element.getIdCp().toString();
									cpAval = element.getCp();
									cveEstadoAval = element.getCatEstados().getCveEstado();
									break;
								}
							}
						}
					}
				
					domiciliosAval.setColonia(asentaAval);
					domiciliosAval.setCp(cpAval);
					domiciliosAval.setCatCiudades(new CatCiudades(cveCiudadAval));
					domiciliosAval.setCatEstados(new CatEstados(cveEstadoAval));
				}
				domiciliosAval.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(generalesAval.getIdTiposDomiciliosAval()));
				guardar(domiciliosAval);
			}
			/////////////////////////////////////////////	
				
				
			Long idTelefono = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonos = new Telefonos();
			telefonos.setIdTelefono(idTelefono);
			telefonos.setLada(generales.getLadaCelular());
			telefonos.setTelefono(generales.getCelularNumero());
			telefonos.setCatTipoTelefonos(new CatTipoTelefonos(3L));
			guardar(telefonos);
			
			/////////////////////////////////////////////
			Long idTelefonoAval = null;
			if(activarAval) {
				idTelefonoAval = getMaxID(Telefonos.class, "idTelefono");
				Telefonos telefonosAval = new Telefonos();
				telefonosAval.setIdTelefono(idTelefonoAval);
				telefonosAval.setLada(generales.getLadaCelular());
				telefonosAval.setTelefono(generales.getCelularNumero());
				telefonosAval.setCatTipoTelefonos(new CatTipoTelefonos(3L));
				guardar(telefonosAval);
			}
			/////////////////////////////////////////////
			
			Long idVehiculo = getMaxID(Vehiculos.class, "idVehiculo");
			Vehiculos vehiculos = new Vehiculos();
			vehiculos.setIdVehiculo(idVehiculo);
			vehiculos.setUsado(vehiculo.getNuevoUsado());
			vehiculos.setFechaFactura((vehiculo.getNuevoUsado()=="S"?new Date():null));
			//vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(vehiculo.getCveTipoVehiculo()));
			
			RelUsuarioNivel relUsuarioNivel =(RelUsuarioNivel) findUniqueByProperties(RelUsuarioNivel.class, "idDatosPerNivel = ?", generales.getIdDatosPerNivel());
			vehiculos.setUsuario(relUsuarioNivel.getCatUsuarios().getUsuario());
			vehiculos.setFechaCambio(new Date());
			
			FmatFTCatModeloBroker fmatFTCatModeloBroker =(FmatFTCatModeloBroker) findUniqueByProperties(FmatFTCatModeloBroker.class, "idDescripcion = ?", vehiculo.getIdDescripcion().trim());
			if(fmatFTCatModeloBroker != null) {
				CatModelosId catModelosId = new CatModelosId();
				catModelosId.setAnio(fmatFTCatModeloBroker.getId().getCatModelos().getId().getAnio());
				catModelosId.setCatMarcas(new CatMarcas(fmatFTCatModeloBroker.getId().getCatModelos().getId().getCatMarcas().getCveMarca()));
				catModelosId.setCatTiposRamo(new CatTiposRamo(fmatFTCatModeloBroker.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo()));
				catModelosId.setCveModelo(fmatFTCatModeloBroker.getId().getCatModelos().getId().getCveModelo());
				
				vehiculos.setCatModelos(new CatModelos(catModelosId));				
			
				if(new Long(401).equals(fmatFTCatModeloBroker.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
					vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(1L));
				}else if(new Long(405).equals(fmatFTCatModeloBroker.getId().getCatModelos().getId().getCatTiposRamo().getCveRamo())) {
					vehiculos.setCatTipoVehiculo(new CatTipoVehiculo(12L));
				}
				
				vehiculos.setCatCiudades(new CatCiudades(9011L));
				vehiculos.setCatEstados(new CatEstados(9L));
				vehiculos.setCveUsoVehiculo(vehiculo.getCveUsoVehiculo());
				guardar(vehiculos);
			}
			
			Long idEmpleo = getMaxID(Empleos.class, "idEmpleo");
			Empleos empleos = new Empleos();
			empleos.setIdEmpleo(idEmpleo);
			empleos.setNombre(laborales.getEmpresa());
			empleos.setEmail(laborales.getEmailLaborales());
			empleos.setPaginaWeb(null);
			empleos.setAniosLaborados(laborales.getAntiguedadAniosLaborales());
			empleos.setPuesto(laborales.getPuesto());
			empleos.setGiro(laborales.getActividadPrincipal());
			empleos.setCatTiposContrato(new CatTiposContrato(laborales.getCveContrato()));
			empleos.setCatActividades(new CatActividades(laborales.getCveActividad()));
			empleos.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(laborales.getIdClienteEmpleado()));
			empleos.setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(laborales.getIdCatSectorEmpresa()));
			empleos.setMesesLaborados(laborales.getAntiguedadMesesLaborales());
			empleos.setNombreJefeInmediato(null);
			empleos.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(laborales.getIdEmpleoInegi()));
			empleos.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(laborales.getIdActividadEcoCnbv()));
			empleos.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(laborales.getIdRegimenFiscal()));
			
			if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Arrendamiento).equals(laborales.getIdRegimenFiscal())
					|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(laborales.getIdRegimenFiscal())
					|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Coordinados).equals(laborales.getIdRegimenFiscal())
					|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(laborales.getIdRegimenFiscal())){
				empleos.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));

			}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Demas_ingresos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(laborales.getIdRegimenFiscal()) || 
					new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(laborales.getIdRegimenFiscal()) || 
					new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(laborales.getIdRegimenFiscal()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(laborales.getIdRegimenFiscal())){
				empleos.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));

			}
			guardar(empleos);
			
			Long idDomicilioEmpleo = 0L;
			
				idDomicilioEmpleo = getMaxID(Domicilios.class, "idDomicilio");
				Domicilios domiciliosEmpleo = new Domicilios();
				domiciliosEmpleo.setIdDomicilio(idDomicilioEmpleo);
				domiciliosEmpleo.setCalle(laborales.getNombreCalleLaborales());
				domiciliosEmpleo.setNumeroExt(laborales.getNumExternoLaborales());
				if(laborales.getNumInternoLaborales() != null) {
					domiciliosEmpleo.setNumeroInt((laborales.getNumInternoLaborales()=="null"?"":laborales.getNumInternoLaborales()));
				}
				domiciliosEmpleo.setAniosResidencia(laborales.getAntiguedadAniosLaborales());
				domiciliosEmpleo.setMesesResidencia(laborales.getAntiguedadMesesLaborales());
				domiciliosEmpleo.setCatTiposCalle(new CatTiposCalle(laborales.getCveTipoCalleLaborales()));
				
				if(coloniaValidaLaborales) {
						String asentaEmpleo = "";
						String cpEmpleo = "";
						Long cveCiudadEmpleo = 0L;
						Long cveEstadoEmpleo = 0L;
						
						List<Cp> cpListEmpleo = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
								laborales.getClaveCodigoPostalLaborales(),Parser.mkLong(laborales.getClaveEstadoLaborales()),laborales.getClaveColoniaLaborales());
						if(!cpListEmpleo.isEmpty()) {
							for (Cp element : cpListEmpleo) {
								List<CatCiudades> catCiudadesListEmpleo = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
										element.getCatCiudades().getCveCiudad(),laborales.getClaveCiudadLaborales());
								
								if(!catCiudadesListEmpleo.isEmpty()) {
									for (CatCiudades elementDos : catCiudadesListEmpleo) {
										cveCiudadEmpleo = elementDos.getCveCiudad();
										asentaEmpleo = element.getIdCp().toString();
										cpEmpleo = element.getCp();
										cveEstadoEmpleo = element.getCatEstados().getCveEstado();
										break;
									}
								}
							}
						}
						domiciliosEmpleo.setColonia(asentaEmpleo);
						domiciliosEmpleo.setCp(cpEmpleo);
						domiciliosEmpleo.setCatCiudades(new CatCiudades(cveCiudadEmpleo));
						domiciliosEmpleo.setCatEstados(new CatEstados(cveEstadoEmpleo));

			}
			guardar(domiciliosEmpleo);

			Long idTelefonoEmpleo = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosEmpleo = new Telefonos();
			telefonosEmpleo.setIdTelefono(idTelefonoEmpleo);
			telefonosEmpleo.setLada(laborales.getLadaOficina());
			telefonosEmpleo.setTelefono(laborales.getOficinaNumero());
			telefonosEmpleo.setExtension(laborales.getOficinaExt());
			telefonosEmpleo.setCatTipoTelefonos(new CatTipoTelefonos(2L));
			guardar(telefonosEmpleo);
			
			
			
			/////////////////////////////////////////////////
			Long idEmpleoAval = null;
			Long idDomicilioEmpleoAval = null;
			Long idTelefonoEmpleoAval = null;
			
			if(activarAval) {
				idEmpleoAval = getMaxID(Empleos.class, "idEmpleo");;
				Empleos empleosAval = new Empleos();
				empleosAval.setIdEmpleo(idEmpleoAval);
				empleosAval.setNombre(laboralesAval.getEmpresaAval());
				empleosAval.setEmail(laboralesAval.getEmailAval());
				empleosAval.setPaginaWeb(null);
				empleosAval.setAniosLaborados(laboralesAval.getAntiguedadAniosLaboralesAval());
				empleosAval.setPuesto(laboralesAval.getPuestoAval());
				empleosAval.setGiro(laboralesAval.getActividadPrincipalAval());
				empleosAval.setCatTiposContrato(new CatTiposContrato(laboralesAval.getCveContratoAval()));
				empleosAval.setCatActividades(new CatActividades(laboralesAval.getCveActividadAval()));
				empleosAval.setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(laboralesAval.getIdClienteEmpleadoAval()));
				empleosAval.setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(laboralesAval.getIdCatSectorEmpresaAval()));
				empleosAval.setMesesLaborados(laboralesAval.getAntiguedadMesesLaboralesAval());
				empleosAval.setNombreJefeInmediato(null);
				empleosAval.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(laboralesAval.getIdEmpleoInegiAval()));
				empleosAval.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(laboralesAval.getIdActividadEcoCnbvAval()));
				empleosAval.setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(laboralesAval.getIdRegimenFiscalAval()));
				
				if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Arrendamiento).equals(laboralesAval.getIdRegimenFiscalAval())
						|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(laboralesAval.getIdRegimenFiscalAval())
						|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Coordinados).equals(laboralesAval.getIdRegimenFiscalAval())
						|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(laboralesAval.getIdRegimenFiscalAval())){
					empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));
	
				}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Demas_ingresos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(laboralesAval.getIdRegimenFiscalAval()) || 
						new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(laboralesAval.getIdRegimenFiscalAval()) || 
						new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(laboralesAval.getIdRegimenFiscalAval()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(laboralesAval.getIdRegimenFiscalAval())){
					empleosAval.setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));
	
				}
				guardar(empleosAval);
				
				idDomicilioEmpleoAval = getMaxID(Domicilios.class, "idDomicilio");
				Domicilios domiciliosEmpleoAval = new Domicilios();
				domiciliosEmpleoAval.setIdDomicilio(idDomicilioEmpleoAval);
				domiciliosEmpleoAval.setCalle(laboralesAval.getNombreCalleLaboralesAval());
				domiciliosEmpleoAval.setNumeroExt(laboralesAval.getNumExternoLaboralesAval());
				if(laboralesAval.getNumInternoLaboralesAval() != null) {
					domiciliosEmpleoAval.setNumeroInt((laboralesAval.getNumInternoLaboralesAval()=="null"?"":laboralesAval.getNumInternoLaboralesAval()));
				}
				domiciliosEmpleoAval.setAniosResidencia(laboralesAval.getAntiguedadAniosLaboralesAval());
				domiciliosEmpleoAval.setMesesResidencia(laboralesAval.getAntiguedadMesesLaboralesAval());
				domiciliosEmpleoAval.setCatTiposCalle(new CatTiposCalle(laboralesAval.getCveTipoCalleLaboralesAval()));
				
				if(coloniaValidaLaboralesAval) {
						String asentaEmpleoAval = "";
						String cpEmpleoAval = "";
						Long cveCiudadEmpleoAval = 0L;
						Long cveEstadoEmpleoAval = 0L;
						
						List<Cp> cpListEmpleoAval = (List<Cp>)findByProperties(Cp.class, "cp = ? and catEstados.cveEstado = ? and idAsentaCpcons = ? ",
								laboralesAval.getClaveCodigoPostalLaboralesAval(),Parser.mkLong(laboralesAval.getClaveEstadoLaboralesAval()),laboralesAval.getClaveColoniaLaboralesAval());
						if(!cpListEmpleoAval.isEmpty()) {
							for (Cp element : cpListEmpleoAval) {
								List<CatCiudades> catCiudadesListEmpleoAval = (List<CatCiudades>)findByProperties(CatCiudades.class, "cveCiudad = ? and municipioCnbv = ? ",
										element.getCatCiudades().getCveCiudad(),laboralesAval.getClaveCiudadLaboralesAval());
								
								if(!catCiudadesListEmpleoAval.isEmpty()) {
									for (CatCiudades elementDos : catCiudadesListEmpleoAval) {
										cveCiudadEmpleoAval = elementDos.getCveCiudad();
										asentaEmpleoAval = element.getIdCp().toString();
										cpEmpleoAval = element.getCp();
										cveEstadoEmpleoAval = element.getCatEstados().getCveEstado();
										break;
									}
								}
							}
						}
						domiciliosEmpleoAval.setColonia(asentaEmpleoAval);
						domiciliosEmpleoAval.setCp(cpEmpleoAval);
						domiciliosEmpleoAval.setCatCiudades(new CatCiudades(cveCiudadEmpleoAval));
						domiciliosEmpleoAval.setCatEstados(new CatEstados(cveEstadoEmpleoAval));
	
				}
				guardar(domiciliosEmpleoAval);
	
				idTelefonoEmpleoAval = getMaxID(Telefonos.class, "idTelefono");
				Telefonos telefonosEmpleoAval = new Telefonos();
				telefonosEmpleoAval.setIdTelefono(idTelefonoEmpleoAval);
				telefonosEmpleoAval.setLada(laboralesAval.getLadaOficinaAval());
				telefonosEmpleoAval.setTelefono(laboralesAval.getOficinaNumeroAval());
				telefonosEmpleoAval.setExtension(laboralesAval.getOficinaExtAval());
				telefonosEmpleoAval.setCatTipoTelefonos(new CatTipoTelefonos(2L));
				guardar(telefonosEmpleoAval);
			}
			
			/////////////////////////////////////////////////
			
			
			Long idIef = getMaxID(InfEconomicaFisica.class, "idIef");
			InfEconomicaFisica infEconomicaFisica = new InfEconomicaFisica();
			infEconomicaFisica.setIdIef(idIef);
			//infEconomicaFisica.setDescripcionOrigenRecursos(cpEmpleo);
			//infEconomicaFisica.setDetalleOrigenOtros(cpEmpleo);
			infEconomicaFisica.setEfirma(economicos.getEfirma());
			infEconomicaFisica.setEgresoBienRaiz(economicos.getEgresoAlquilerHipoteca());
			infEconomicaFisica.setEgresoFijo(economicos.getEgresoMensualFijo());
			infEconomicaFisica.setIdOrigenRecursos(economicos.getIdOrigenRecursos());
			infEconomicaFisica.setIngresoBienRaiz(economicos.getVariable());
			infEconomicaFisica.setIngresoBienRaizConcepto(economicos.getConceptoVariable());
			infEconomicaFisica.setIngresoBruto(economicos.getBruto());
			infEconomicaFisica.setIngresoFijo(economicos.getNeto());
			infEconomicaFisica.setIngresoOtroConcepto(economicos.getConceptoOtrosIngresos());
			infEconomicaFisica.setOtroIngreso(economicos.getOtrosIngresos());
			infEconomicaFisica.setPatrimonio(economicos.getValorPatrimonio());
			infEconomicaFisica.setPatrimonioConcepto(economicos.getValorPatrimonioDescripcion());
			infEconomicaFisica.setVehiculoModelo(economicos.getVehiculoPropioDescripcion());
			infEconomicaFisica.setVehiculoSn(economicos.getVehiculoPropio());
			guardar(infEconomicaFisica);
			
			/////////////////////////////////////////////
			Long idIefAval = null;
			if(activarAval) {
				idIefAval = getMaxID(InfEconomicaFisica.class, "idIef");
				InfEconomicaFisica infEconomicaFisicaAval = new InfEconomicaFisica();
				infEconomicaFisicaAval.setIdIef(idIefAval);
				//infEconomicaFisica.setDescripcionOrigenRecursos(cpEmpleo);
				//infEconomicaFisica.setDetalleOrigenOtros(cpEmpleo);
				infEconomicaFisicaAval.setEfirma(economicosAval.getEfirmaAval());
				infEconomicaFisicaAval.setEgresoBienRaiz(economicosAval.getEgresoAlquilerHipotecaAval());
				infEconomicaFisicaAval.setEgresoFijo(economicosAval.getEgresoMensualFijoAval());
				infEconomicaFisicaAval.setIdOrigenRecursos(economicosAval.getIdOrigenRecursosAval());
				infEconomicaFisicaAval.setIngresoBienRaiz(economicosAval.getVariableAval());
				infEconomicaFisicaAval.setIngresoBienRaizConcepto(economicosAval.getConceptoVariableAval());
				infEconomicaFisicaAval.setIngresoBruto(economicosAval.getBrutoAval());
				infEconomicaFisicaAval.setIngresoFijo(economicosAval.getNetoAval());
				infEconomicaFisicaAval.setIngresoOtroConcepto(economicosAval.getConceptoOtrosIngresosAval());
				infEconomicaFisicaAval.setOtroIngreso(economicosAval.getOtrosIngresosAval());
				infEconomicaFisicaAval.setPatrimonio(economicosAval.getValorPatrimonioAval());
				infEconomicaFisicaAval.setPatrimonioConcepto(economicosAval.getValorPatrimonioDescripcionAval());
				infEconomicaFisicaAval.setVehiculoModelo(economicosAval.getVehiculoPropioDescripcionAval());
				infEconomicaFisicaAval.setVehiculoSn(economicosAval.getVehiculoPropioAval());
				guardar(infEconomicaFisicaAval);
			}
			/////////////////////////////////////////////
			
			Long idRefPersonalesUno = getMaxID(RefPersonales.class, "idRefPersonales");
			RefPersonales refPersonalesUno = new RefPersonales();
			refPersonalesUno.setIdRefPersonales(idRefPersonalesUno);
			refPersonalesUno.setAniosConocer(personalesUno.getAniosConocerloReferenciaUno());
			refPersonalesUno.setCatParentescos(new CatParentescos(personalesUno.getCveParentescoReferenciaUno()));
			refPersonalesUno.setMaterno(personalesUno.getMaternoReferenciaUno());
			refPersonalesUno.setNombre(personalesUno.getNombreReferenciaUno());
			refPersonalesUno.setPaterno(personalesUno.getPaternoReferenciaUno());
			guardar(refPersonalesUno);
			
			Long idTelefonoPersonalesUno = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosPersonalesUno = new Telefonos();
			telefonosPersonalesUno.setIdTelefono(idTelefonoPersonalesUno);
			telefonosPersonalesUno.setLada(personalesUno.getLadaReferenciaUno());
			telefonosPersonalesUno.setTelefono(personalesUno.getNumeroReferenciaUno());
			telefonosPersonalesUno.setExtension(personalesUno.getExtensionReferenciaUno());
			telefonosPersonalesUno.setCatTipoTelefonos(new CatTipoTelefonos(personalesUno.getCveTipoTelefonoReferenciaUno()));
			guardar(telefonosPersonalesUno);
			
			Long idRefPersonalesDos = getMaxID(RefPersonales.class, "idRefPersonales");
			RefPersonales refPersonalesDos = new RefPersonales();
			refPersonalesDos.setIdRefPersonales(idRefPersonalesDos);
			refPersonalesDos.setAniosConocer(personalesDos.getAniosConocerloReferenciaDos());
			refPersonalesDos.setCatParentescos(new CatParentescos(personalesDos.getCveParentescoReferenciaDos()));
			refPersonalesDos.setMaterno(personalesDos.getMaternoReferenciaDos());
			refPersonalesDos.setNombre(personalesDos.getNombreReferenciaDos());
			refPersonalesDos.setPaterno(personalesDos.getPaternoReferenciaDos());
			guardar(refPersonalesDos);
			
			Long idTelefonoPersonalesDos = getMaxID(Telefonos.class, "idTelefono");
			Telefonos telefonosPersonalesDos = new Telefonos();
			telefonosPersonalesDos.setIdTelefono(idTelefonoPersonalesDos);
			telefonosPersonalesDos.setLada(personalesDos.getLadaReferenciaDos());
			telefonosPersonalesDos.setTelefono(personalesDos.getNumeroReferenciaDos());
			telefonosPersonalesDos.setExtension(personalesDos.getExtensionReferenciaDos());
			telefonosPersonalesDos.setCatTipoTelefonos(new CatTipoTelefonos(personalesDos.getCveTipoTelefonoReferenciaDos()));
			guardar(telefonosPersonalesDos);
			
			Long idRefPersonalesParentesco = null;
			if(activarAval) {
				idRefPersonalesParentesco = getMaxID(RefPersonales.class, "idRefPersonales");
				RefPersonales refPersonalesParentesco = new RefPersonales();
				refPersonalesParentesco.setIdRefPersonales(idRefPersonalesParentesco);
				refPersonalesParentesco.setAniosConocer(null);
				refPersonalesParentesco.setCatParentescos(new CatParentescos(generalesAval.getCveParentescoAval()));
				refPersonalesParentesco.setMaterno(generalesAval.getMaternoAval()==null?"":generalesAval.getMaternoAval().toUpperCase());
				refPersonalesParentesco.setNombre(generalesAval.getNombreAval()==null?"":generalesAval.getNombreAval().toUpperCase());
				refPersonalesParentesco.setPaterno(generalesAval.getPaternoAval()==null?"":generalesAval.getPaternoAval().toUpperCase());
				guardar(refPersonalesParentesco);
			}
			
			Prospecto prospectoProsFisico = new Prospecto();
			prospectoProsFisico.setId(new ProspectoId());
			prospectoProsFisico.getId().setCatPersonas(new CatPersonas(1L));
			prospectoProsFisico.getId().setCatAccesorios(new CatAccesorios(4L));
			prospectoProsFisico.getId().setIdPersona(idPersona);
			prospectoProsFisico.getId().setIdAccesorio(idProsFisico);
			prospectoProsFisico.getId().setCatRoles(new CatRoles(1L));
			prospectoProsFisico.setStatusActivo("S");
			prospectoProsFisico.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoProsFisico);
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoProsFisicoAval = new Prospecto();
				prospectoProsFisicoAval.setId(new ProspectoId());
				prospectoProsFisicoAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoProsFisicoAval.getId().setCatAccesorios(new CatAccesorios(4L));
				prospectoProsFisicoAval.getId().setIdPersona(idPersonaAval);
				prospectoProsFisicoAval.getId().setIdAccesorio(idProsFisicoAval);
				prospectoProsFisicoAval.getId().setCatRoles(new CatRoles(2L));
				prospectoProsFisicoAval.setStatusActivo("S");
				prospectoProsFisicoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoProsFisicoAval);
			}
			////////////////////////////////
			
			Prospecto prospectoDomicilio = new Prospecto();
			prospectoDomicilio.setId(new ProspectoId());
			prospectoDomicilio.getId().setCatPersonas(new CatPersonas(1L));
			prospectoDomicilio.getId().setCatAccesorios(new CatAccesorios(1L));
			prospectoDomicilio.getId().setIdPersona(idPersona);
			prospectoDomicilio.getId().setIdAccesorio(idDomicilio);
			prospectoDomicilio.getId().setCatRoles(new CatRoles(1L));
			prospectoDomicilio.setStatusActivo("S");
			prospectoDomicilio.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDomicilio);	
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoDomicilioAval = new Prospecto();
				prospectoDomicilioAval.setId(new ProspectoId());
				prospectoDomicilioAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoDomicilioAval.getId().setCatAccesorios(new CatAccesorios(1L));
				prospectoDomicilioAval.getId().setIdPersona(idPersonaAval);
				prospectoDomicilioAval.getId().setIdAccesorio(idDomicilioAval);
				prospectoDomicilioAval.getId().setCatRoles(new CatRoles(2L));
				prospectoDomicilioAval.setStatusActivo("S");
				prospectoDomicilioAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoDomicilioAval);
			}
			////////////////////////////////
			
			Prospecto prospectoTelefono = new Prospecto();
			prospectoTelefono.setId(new ProspectoId());
			prospectoTelefono.getId().setCatPersonas(new CatPersonas(1L));
			prospectoTelefono.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefono.getId().setIdPersona(idPersona);
			prospectoTelefono.getId().setIdAccesorio(idTelefono);
			prospectoTelefono.getId().setCatRoles(new CatRoles(1L));
			prospectoTelefono.setStatusActivo("S");
			prospectoTelefono.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefono);
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoTelefonoAval = new Prospecto();
				prospectoTelefonoAval.setId(new ProspectoId());
				prospectoTelefonoAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoTelefonoAval.getId().setCatAccesorios(new CatAccesorios(2L));
				prospectoTelefonoAval.getId().setIdPersona(idPersonaAval);
				prospectoTelefonoAval.getId().setIdAccesorio(idTelefonoAval);
				prospectoTelefonoAval.getId().setCatRoles(new CatRoles(2L));
				prospectoTelefonoAval.setStatusActivo("S");
				prospectoTelefonoAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoTelefonoAval);
			}
			////////////////////////////////
			
			if(fmatFTCatModeloBroker != null) {
				Prospecto prospectoVehiculo = new Prospecto();
				prospectoVehiculo.setId(new ProspectoId());
				prospectoVehiculo.getId().setCatPersonas(new CatPersonas(1L));
				prospectoVehiculo.getId().setCatAccesorios(new CatAccesorios(14L));
				prospectoVehiculo.getId().setIdPersona(idPersona);
				prospectoVehiculo.getId().setIdAccesorio(idVehiculo);
				prospectoVehiculo.getId().setCatRoles(new CatRoles(1L));
				prospectoVehiculo.setStatusActivo("S");
				prospectoVehiculo.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoVehiculo);
			}	
			
			Prospecto prospectoEmpleos = new Prospecto();
			prospectoEmpleos.setId(new ProspectoId());
			prospectoEmpleos.getId().setCatPersonas(new CatPersonas(1L));
			prospectoEmpleos.getId().setCatAccesorios(new CatAccesorios(3L));
			prospectoEmpleos.getId().setIdPersona(idPersona);
			prospectoEmpleos.getId().setIdAccesorio(idEmpleo);
			prospectoEmpleos.getId().setCatRoles(new CatRoles(1L));
			prospectoEmpleos.setStatusActivo("S");
			prospectoEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoEmpleos);
			
			Prospecto prospectoDomicilioEmpleos = new Prospecto();
			prospectoDomicilioEmpleos.setId(new ProspectoId());
			prospectoDomicilioEmpleos.getId().setCatPersonas(new CatPersonas(2L));
			prospectoDomicilioEmpleos.getId().setCatAccesorios(new CatAccesorios(1L));
			prospectoDomicilioEmpleos.getId().setIdPersona(idEmpleo);
			prospectoDomicilioEmpleos.getId().setIdAccesorio(idDomicilioEmpleo);
			prospectoDomicilioEmpleos.getId().setCatRoles(new CatRoles(6L));
			prospectoDomicilioEmpleos.setStatusActivo("S");
			prospectoDomicilioEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDomicilioEmpleos);				
			
			Prospecto prospectoTelefonoEmpleos = new Prospecto();
			prospectoTelefonoEmpleos.setId(new ProspectoId());
			prospectoTelefonoEmpleos.getId().setCatPersonas(new CatPersonas(2L));
			prospectoTelefonoEmpleos.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoEmpleos.getId().setIdPersona(idEmpleo);
			prospectoTelefonoEmpleos.getId().setIdAccesorio(idTelefonoEmpleo);
			prospectoTelefonoEmpleos.getId().setCatRoles(new CatRoles(6L));
			prospectoTelefonoEmpleos.setStatusActivo("S");
			prospectoTelefonoEmpleos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoEmpleos);
			
			////////////////////////////////
			if(activarAval) {
				Prospecto prospectoEmpleosAval = new Prospecto();
				prospectoEmpleosAval.setId(new ProspectoId());
				prospectoEmpleosAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(3L));
				prospectoEmpleosAval.getId().setIdPersona(idPersonaAval);
				prospectoEmpleosAval.getId().setIdAccesorio(idEmpleoAval);
				prospectoEmpleosAval.getId().setCatRoles(new CatRoles(2L));
				prospectoEmpleosAval.setStatusActivo("S");
				prospectoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoEmpleosAval);
				
				Prospecto prospectoDomicilioEmpleosAval = new Prospecto();
				prospectoDomicilioEmpleosAval.setId(new ProspectoId());
				prospectoDomicilioEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
				prospectoDomicilioEmpleosAval.getId().setCatAccesorios(new CatAccesorios(1L));
				prospectoDomicilioEmpleosAval.getId().setIdPersona(idEmpleoAval);
				prospectoDomicilioEmpleosAval.getId().setIdAccesorio(idDomicilioEmpleoAval);
				prospectoDomicilioEmpleosAval.getId().setCatRoles(new CatRoles(6L));
				prospectoDomicilioEmpleosAval.setStatusActivo("S");
				prospectoDomicilioEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoDomicilioEmpleosAval);				
				
				Prospecto prospectoTelefonoEmpleosAval = new Prospecto();
				prospectoTelefonoEmpleosAval.setId(new ProspectoId());
				prospectoTelefonoEmpleosAval.getId().setCatPersonas(new CatPersonas(2L));
				prospectoTelefonoEmpleosAval.getId().setCatAccesorios(new CatAccesorios(2L));
				prospectoTelefonoEmpleosAval.getId().setIdPersona(idEmpleoAval);
				prospectoTelefonoEmpleosAval.getId().setIdAccesorio(idTelefonoEmpleoAval);
				prospectoTelefonoEmpleosAval.getId().setCatRoles(new CatRoles(6L));
				prospectoTelefonoEmpleosAval.setStatusActivo("S");
				prospectoTelefonoEmpleosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoTelefonoEmpleosAval);
			}
			////////////////////////////////
			
			Prospecto prospectoEconomica = new Prospecto();
			prospectoEconomica.setId(new ProspectoId());
			prospectoEconomica.getId().setCatPersonas(new CatPersonas(1L));
			prospectoEconomica.getId().setCatAccesorios(new CatAccesorios(6L));
			prospectoEconomica.getId().setIdPersona(idPersona);
			prospectoEconomica.getId().setIdAccesorio(idIef);
			prospectoEconomica.getId().setCatRoles(new CatRoles(1L));
			prospectoEconomica.setStatusActivo("S");
			prospectoEconomica.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoEconomica);
			
			////////////////////////////////
			if(activarAval){
				Prospecto prospectoEconomicaAval = new Prospecto();
				prospectoEconomicaAval.setId(new ProspectoId());
				prospectoEconomicaAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoEconomicaAval.getId().setCatAccesorios(new CatAccesorios(6L));
				prospectoEconomicaAval.getId().setIdPersona(idPersonaAval);
				prospectoEconomicaAval.getId().setIdAccesorio(idIefAval);
				prospectoEconomicaAval.getId().setCatRoles(new CatRoles(2L));
				prospectoEconomicaAval.setStatusActivo("S");
				prospectoEconomicaAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoEconomicaAval);
			}
			////////////////////////////////
			
			Prospecto prospectoPersonalesUno = new Prospecto();
			prospectoPersonalesUno.setId(new ProspectoId());
			prospectoPersonalesUno.getId().setCatPersonas(new CatPersonas(1L));
			prospectoPersonalesUno.getId().setCatAccesorios(new CatAccesorios(17L));
			prospectoPersonalesUno.getId().setIdPersona(idPersona);
			prospectoPersonalesUno.getId().setIdAccesorio(idRefPersonalesUno);
			prospectoPersonalesUno.getId().setCatRoles(new CatRoles(1L));
			prospectoPersonalesUno.setStatusActivo("S");
			prospectoPersonalesUno.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoPersonalesUno);
			
			Prospecto prospectoTelefonoPersonalesUno = new Prospecto();
			prospectoTelefonoPersonalesUno.setId(new ProspectoId());
			prospectoTelefonoPersonalesUno.getId().setCatPersonas(new CatPersonas(1L));
			prospectoTelefonoPersonalesUno.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoPersonalesUno.getId().setIdPersona(idRefPersonalesUno);
			prospectoTelefonoPersonalesUno.getId().setIdAccesorio(idTelefonoPersonalesUno);
			prospectoTelefonoPersonalesUno.getId().setCatRoles(new CatRoles(9L));
			prospectoTelefonoPersonalesUno.setStatusActivo("S");
			prospectoTelefonoPersonalesUno.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoPersonalesUno);
			
			Prospecto prospectoPersonalesDos = new Prospecto();
			prospectoPersonalesDos.setId(new ProspectoId());
			prospectoPersonalesDos.getId().setCatPersonas(new CatPersonas(1L));
			prospectoPersonalesDos.getId().setCatAccesorios(new CatAccesorios(17L));
			prospectoPersonalesDos.getId().setIdPersona(idPersona);
			prospectoPersonalesDos.getId().setIdAccesorio(idRefPersonalesDos);
			prospectoPersonalesDos.getId().setCatRoles(new CatRoles(1L));
			prospectoPersonalesDos.setStatusActivo("S");
			prospectoPersonalesDos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoPersonalesDos);
			
			Prospecto prospectoTelefonoPersonalesDos = new Prospecto();
			prospectoTelefonoPersonalesDos.setId(new ProspectoId());
			prospectoTelefonoPersonalesDos.getId().setCatPersonas(new CatPersonas(1L));
			prospectoTelefonoPersonalesDos.getId().setCatAccesorios(new CatAccesorios(2L));
			prospectoTelefonoPersonalesDos.getId().setIdPersona(idRefPersonalesDos);
			prospectoTelefonoPersonalesDos.getId().setIdAccesorio(idTelefonoPersonalesDos);
			prospectoTelefonoPersonalesDos.getId().setCatRoles(new CatRoles(9L));
			prospectoTelefonoPersonalesDos.setStatusActivo("S");
			prospectoTelefonoPersonalesDos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoTelefonoPersonalesDos);
			
			Prospecto prospectoDocumentos = new Prospecto();
			prospectoDocumentos.setId(new ProspectoId());
			prospectoDocumentos.getId().setCatPersonas(new CatPersonas(1L));
			prospectoDocumentos.getId().setCatAccesorios(new CatAccesorios(10L));
			prospectoDocumentos.getId().setIdPersona(idPersona);
			prospectoDocumentos.getId().setIdAccesorio(documentos.getIdDocumento());
			prospectoDocumentos.getId().setCatRoles(new CatRoles(1L));
			prospectoDocumentos.setStatusActivo("S");
			prospectoDocumentos.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			guardar(prospectoDocumentos);
			
			if(activarAval){
				Prospecto prospectoDocumentosAval = new Prospecto();
				prospectoDocumentosAval.setId(new ProspectoId());
				prospectoDocumentosAval.getId().setCatPersonas(new CatPersonas(1L));
				prospectoDocumentosAval.getId().setCatAccesorios(new CatAccesorios(10L));
				prospectoDocumentosAval.getId().setIdPersona(idPersonaAval);
				prospectoDocumentosAval.getId().setIdAccesorio(documentosAval.getIdDocumentoAval());
				prospectoDocumentosAval.getId().setCatRoles(new CatRoles(2L));
				prospectoDocumentosAval.setStatusActivo("S");
				prospectoDocumentosAval.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoDocumentosAval);
			}
			
			if(activarAval) {
				Prospecto prospectoParentesco = new Prospecto();
				prospectoParentesco.setId(new ProspectoId());
				prospectoParentesco.getId().setCatPersonas(new CatPersonas(1L));
				prospectoParentesco.getId().setCatAccesorios(new CatAccesorios(17L));
				prospectoParentesco.getId().setIdPersona(idPersonaAval);
				prospectoParentesco.getId().setIdAccesorio(idRefPersonalesParentesco);
				prospectoParentesco.getId().setCatRoles(new CatRoles(2L));
				prospectoParentesco.setStatusActivo("S");
				prospectoParentesco.getId().setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				guardar(prospectoParentesco);
			}
			
			if(activarExtranjero) {
				FmatfTSoliciExtranjero fmatfTSoliciExtranjero = new FmatfTSoliciExtranjero();
				
				fmatfTSoliciExtranjero.setAniosResidencia(extranjero.getAniosResidenciaExtranjero());
				fmatfTSoliciExtranjero.setFechaVencimiFormaMig(extranjero.getFechaVencimiFormaMig());
				fmatfTSoliciExtranjero.setFechaVencimiPasap(extranjero.getFechaVencimiPasap());
				fmatfTSoliciExtranjero.setFmatfTDocumentoMigratorio(new FmatfTDocumentoMigratorio(extranjero.getIdDocumentoMigratorio()));
				fmatfTSoliciExtranjero.setFmatfTTipoResidenciaExtran(new FmatfTTipoResidenciaExtran());
				fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().setIdTipoResidencia(extranjero.getIdTipoResidencia());
				fmatfTSoliciExtranjero.setNumeroDocumMigratorio(extranjero.getNumeroDocumMigratorio());
				fmatfTSoliciExtranjero.setNumIdentFiscal(extranjero.getNumIdentFiscal());
				fmatfTSoliciExtranjero.setNumPasaporte(extranjero.getNumPasaporte());
				fmatfTSoliciExtranjero.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				
				CatNacionalidades catNacionalidadesExtran = (CatNacionalidades) findUniqueByProperties(CatNacionalidades.class, "clavePais = ? ", extranjero.getCveNacionalidadExtranjero());
				
				fmatfTSoliciExtranjero.setPaisQueAsigna(new CatNacionalidades(catNacionalidadesExtran.getCveNacionalidad()));
				fmatfTSoliciExtranjero.setResidenciaEnPais(extranjero.getResidenciaEnPais());	
				fmatfTSoliciExtranjero.setEstadoExtranjero(extranjero.getEstadoExtranjero());
				fmatfTSoliciExtranjero.setFisicas(new Fisicas(idPersona));
				fmatfTSoliciExtranjero.setTipo_pep("TITULAR");
				guardar(fmatfTSoliciExtranjero);
			}
			
			String mensajeTotalitarioFaltantes = faltantesDatosGenerales+" "+faltantesDatosLaborales+" "+faltantesDatosEconomicos+" "+
			faltantesDatosPersonalesUno+" "+faltantesDatosPersonalesDos+" "+faltantesDatosDocumentos+" "+faltantesDatosVehiculo+" "+
			faltantesDatosGeneralesAval+" "+faltantesDatosLaboralesAval+" "+faltantesDatosEconomicosAval+" "+faltantesDatosDocumentosAval;
			String mensajeTotal = "";
			
			FmatFtControlSubprime fmatFtControlSubprime = (FmatFtControlSubprime) findUniqueByProperties(FmatFtControlSubprime.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			if(fmatFtControlSubprime != null) {
				fmatFtControlSubprime.setDescripcionAuto((vehiculo.getDescripcionCompletaVehiculo()==null?"":vehiculo.getDescripcionCompletaVehiculo()));
				
				if(mensajeTotalitarioFaltantes != null) {
					if(mensajeTotalitarioFaltantes.length() > 500) {
						mensajeTotal = mensajeTotalitarioFaltantes.substring(0, 499);
					}
				}
				mensajeTotal = mensajeTotalitarioFaltantes;
				
				fmatFtControlSubprime.setDescripcionFaltantes(mensajeTotal);
				fmatFtControlSubprime.setFecha(new Date());
				fmatFtControlSubprime.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatFtControlSubprime.setActivo("S");
				
				if(generales.getCveTarifa() != null) {
					if(fmatFtControlSubprime.getCatTarifas() != null) {
						fmatFtControlSubprime.getCatTarifas().setCveTarifa(generales.getCveTarifa());
					}
				}
				
				String descripcionCotizacion = "plazo: "+generales.getPlazo()+" localizador: "+generales.getLocalizador()+" asistenciaIntegral: "+generales.getAsistenciaIntegral()+" garantiaEstetica: "+generales.getGarantiaEstetica()+
						" ceroDeducible: "+generales.getCeroDeducible()+" llantaRinLlaves: "+generales.getLlantaRinLlaves()+" asistenciaFuneraria: "+generales.getAsistenciaFuneraria()+
						" carCover: "+generales.getCarCover()+" seguroAuto: "+generales.getSeguroAuto()+" seguroVida: "+generales.getSeguroVida()+" aseguradoraAuto: "+generales.getAseguradoraAuto();
				
				fmatFtControlSubprime.setDescripcionCotizacion(descripcionCotizacion);

				
				guardar(fmatFtControlSubprime);
			}else {
				FmatFtControlSubprime fmatFtControlSubprimeNuevo = new FmatFtControlSubprime();
				fmatFtControlSubprimeNuevo.setDescripcionAuto((vehiculo.getDescripcionCompletaVehiculo()==null?"":vehiculo.getDescripcionCompletaVehiculo()));
				
				if(mensajeTotalitarioFaltantes != null) {
					if(mensajeTotalitarioFaltantes.length() > 500) {
						mensajeTotal = mensajeTotalitarioFaltantes.substring(0, 499);
					}
				}
				mensajeTotal = mensajeTotalitarioFaltantes;
				
				fmatFtControlSubprimeNuevo.setDescripcionFaltantes(mensajeTotal);
				fmatFtControlSubprimeNuevo.setFecha(new Date());
				fmatFtControlSubprimeNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatFtControlSubprimeNuevo.setActivo("S");
				
				if(generales.getCveTarifa() != null) {
					fmatFtControlSubprimeNuevo.setCatTarifas(new CatTarifas(generales.getCveTarifa()));
				}
				
				String descripcionCotizacion = "plazo: "+generales.getPlazo()+" localizador: "+generales.getLocalizador()+" asistenciaIntegral: "+generales.getAsistenciaIntegral()+" garantiaEstetica: "+generales.getGarantiaEstetica()+
						" ceroDeducible: "+generales.getCeroDeducible()+" llantaRinLlaves: "+generales.getLlantaRinLlaves()+" asistenciaFuneraria: "+generales.getAsistenciaFuneraria()+
						" carCover: "+generales.getCarCover()+" seguroAuto: "+generales.getSeguroAuto()+" seguroVida: "+generales.getSeguroVida()+" aseguradoraAuto: "+generales.getAseguradoraAuto();
				
				fmatFtControlSubprimeNuevo.setDescripcionCotizacion(descripcionCotizacion);
				
				guardar(fmatFtControlSubprimeNuevo);
			}		
			
			respuestaArray[0] = idProsOper.toString();
			respuestaArray[1] = faltantesDatosGenerales;
			respuestaArray[2] = faltantesDatosLaborales;
			respuestaArray[3] = faltantesDatosEconomicos;
			respuestaArray[4] = faltantesDatosPersonalesUno;
			respuestaArray[5] = faltantesDatosPersonalesDos;
			respuestaArray[6] = faltantesDatosDocumentos;
			respuestaArray[7] = faltantesDatosVehiculo;
			respuestaArray[8] = faltantesDatosExtranjero;
			respuestaArray[9] = faltantesDatosGeneralesAval;
			respuestaArray[10] = faltantesDatosLaboralesAval;
			respuestaArray[11]= faltantesDatosEconomicosAval;
			respuestaArray[12]= faltantesDatosDocumentosAval;
			respuestaArray[13] = "se guardo la solictud "+idProsOper;
			
			return respuestaArray;
			
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Al guardarSolicitudParcialSubprime");
			}
	}
		
		
		
	public Boolean consultarSolicitudSubprime(final Long idProsOper) throws FinanMadridException {		
		log.debug("consultar consultarSolicitudSubprime...");
		try {
			FmatFtControlSubprime fmatFtControlSubprime = (FmatFtControlSubprime) findUniqueByProperties(FmatFtControlSubprime.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			if(fmatFtControlSubprime != null) {
				return true;
			}else {
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al consultarSolicitudSubprime");
		}
	}
		
	public Long consultarExistenciaSolicitudSubprime(final Long idProsOper) throws FinanMadridException {		
		log.debug("consultar consultarExistenciaSolicitudSubprime...");
		try {
			FmatFtControlSubprime fmatFtControlSubprime = (FmatFtControlSubprime) findUniqueByProperties(FmatFtControlSubprime.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			if(fmatFtControlSubprime != null) {
				return fmatFtControlSubprime.getProspectoOperaciones().getIdProsOper();
			}else {
				return null;
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al consultarExistenciaSolicitudSubprime");
		}
	}
		
	public Boolean consultarSubprimeEncendido() throws FinanMadridException {
		log.debug("consultar consultarSubprimeEncendido...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_TRASPASAR_SOLICITUDES_SUBPRIME);
			return ("ACTIVO".equals(catParametros.getValor())?true:false);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al consultarSubprimeEncendido");
		}
	}
		
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
