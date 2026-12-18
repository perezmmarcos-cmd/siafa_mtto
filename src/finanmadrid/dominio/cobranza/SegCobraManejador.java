package finanmadrid.dominio.cobranza;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.cobranza.AccionCobraBean;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.TipoRegimenMoral;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.NumeracionControlExpedientes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.catalogos.ControlSesionesService;
import finanmadrid.dominio.cobranza.catalogos.NombreCobradorSqlFilter;
import finanmadrid.dominio.consultas.DetalleService;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.serverClients.ws.schema.sixbell.RegistraAccionCobranza;
import finanmadrid.dominio.serverClients.ws.schema.sixbell.RegistraAccionCobranzaRespuesta;
import finanmadrid.dominio.solicitud.AccesorioService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.cobranza.AccionCobraForm;
import finanmadrid.forms.cobranza.SegCobranzaForm;
import finanmadrid.persistencia.ext.dao.AccionesCobranzaExtDAO;
import finanmadrid.persistencia.ext.dao.BaseSegCobraExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.RelDetalleCarteraExtDAO;
import finanmadrid.persistencia.ext.dao.VwClientesProspectoExtDAO;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobranza.AccionesCobranzaFilter;
import finanmadrid.persistencia.filters.cobranza.AccionesCobranzaFilter.AccsCobranza;
import finanmadrid.persistencia.filters.cobranza.GestionPagoFilter;
import finanmadrid.persistencia.filters.cobranza.GestionesSqlFilter;
import finanmadrid.persistencia.filters.cobranza.PagosCobranzaSqlFilter;
import finanmadrid.persistencia.filters.cobranza.SegCobraFilter;
import finanmadrid.persistencia.filters.cobranza.SeguimientoCobranzaSqlFilter;
import finanmadrid.persistencia.filters.cobros.ConsultaCobroReestructuraSqlFilter;
import finanmadrid.persistencia.pojo.AccionesCobranza;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.CobradorNombre;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLlamadasSix;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatCobranza;
import finanmadrid.persistencia.pojo.FmatfTCatRptConfidencial;
import finanmadrid.persistencia.pojo.FmatfTFormatoUnicoMoral;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;
import finanmadrid.persistencia.pojo.FmatfTPeps;
import finanmadrid.persistencia.pojo.FmatfTPldApertura;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.FmatfTProveedorRecursos;
import finanmadrid.persistencia.pojo.FmatfTRelCostosAccesorios;
import finanmadrid.persistencia.pojo.FmatfTSCI;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelDetalleCartera;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SeguimientosVehiculo;
import finanmadrid.persistencia.pojo.SqlAccionesCobranza;
import finanmadrid.persistencia.pojo.SqlGestionesAutomaticas;
import finanmadrid.persistencia.pojo.SqlSeguimientoCobranza;
import finanmadrid.persistencia.pojo.ValorDatoBuro;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.cobros.SqlReestructuraCobro;
import finanmadrid.persistencia.pojo.seguros.FmatFtCatSegVidaEdad;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.hql.PagerBean;
import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;

@SuppressWarnings("unchecked")
public class SegCobraManejador extends CarteraManejador implements SegCobraService {
	private static final Log log = LogFactory.getLog(SegCobraManejador.class);
	
	private CarteraService carteraManejador;
	private DetalleService detalleManejador;
	private ControlSesionesService controlSesionesManejador;
	private PldService pldManejador;
	private LlamadasSixbellService llamadaSixbellManejador;
	private AccesorioService accesorioManejador;
	
	public boolean getPerfilValidoRevisado(Long idProsOper, Long idUsuario)throws FinanMadridException{
		try {
			CatParametros perfilesCadena = (CatParametros) findUniqueByProperties(CatParametros.class,"descripcion = ? ",AutorizacionesConstantes.PERFILES_REVISAR_DOCUMENTOS);
			final String[] perfilesEliminan = perfilesCadena.getValor().split(",");
		
			List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",idUsuario);
			for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
				for (int i = 0; i < perfilesEliminan.length; i++) {
					if(perfilesEliminan[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
						return true;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar getPerfilValidoRevisado ");
		}
		return false;
	}
	
	@Override
	public boolean getValidaCartaSeguroVida(Long idProsOper) throws FinanMadridException {
			boolean dterminaPdf = true;
			
			Long edadMeses = SiafaConstantes.CERO_LONG;
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
			
			FmatFtCatSegVidaEdad fmatFtCatSegVidaEdad12 = (FmatFtCatSegVidaEdad) findUniqueByProperties(FmatFtCatSegVidaEdad.class, "plazoMax = ? ", 12L);
			Long limiteInferiorMeses = fmatFtCatSegVidaEdad12.getEdadMin()*12L; //840L meses;
			Long limiteSuperiorMeses = ((fmatFtCatSegVidaEdad12.getEdadMaxCot()*12L)); //960L meses;
			
			if(vwClientesProspecto != null) {
				if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
					Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ? ", vwClientesProspecto.getIdPersona());
					edadMeses = Parser.getMeses(fisicas.getFechaNacimiento());
			
					Operaciones operaciones = (Operaciones)findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);

					if(edadMeses < limiteInferiorMeses) {
						
						FmatfTRelCostosAccesorios fmatfTRelCostosAccesorios = (FmatfTRelCostosAccesorios)findUniqueByProperties(FmatfTRelCostosAccesorios.class, "fechaFinVig = null and catOpcionesAccesorios.idOpcionAccesorio = ? and plazo = 12 ",2L);
						if(operaciones != null) {
								if(fmatfTRelCostosAccesorios != null) {
									    if(operaciones.getFechaFirma().after(fmatfTRelCostosAccesorios.getFechaIniVig())) {
									    	dterminaPdf = true;
										}else if(fmatfTRelCostosAccesorios.getFechaIniVig().equals(operaciones.getFechaFirma())) {
											dterminaPdf = true;
										}else {
											dterminaPdf = false;
										}
							}	
						}
						
					}else if(edadMeses >= limiteInferiorMeses && edadMeses < limiteSuperiorMeses) {
						
						FmatfTRelCostosAccesorios fmatfTRelCostosAccesorios = (FmatfTRelCostosAccesorios)findUniqueByProperties(FmatfTRelCostosAccesorios.class, "fechaFinVig = null and catOpcionesAccesorios.idOpcionAccesorio = ? and plazo = null ",2L);
						if(operaciones != null) {
								if(fmatfTRelCostosAccesorios != null) {
									    if(operaciones.getFechaFirma().after(fmatfTRelCostosAccesorios.getFechaIniVig())) {
									    	dterminaPdf = true;
										}else if(fmatfTRelCostosAccesorios.getFechaIniVig().equals(operaciones.getFechaFirma())) {
											dterminaPdf = true;
										}else {
											dterminaPdf = false;
										}
							}	
						}
						
					}else if(edadMeses >= limiteSuperiorMeses) {
						
						FmatfTRelCostosAccesorios fmatfTRelCostosAccesorios = (FmatfTRelCostosAccesorios)findUniqueByProperties(FmatfTRelCostosAccesorios.class, "fechaFinVig = null and catOpcionesAccesorios.idOpcionAccesorio = ? and plazo = null ",2L);
						if(operaciones != null) {
								if(fmatfTRelCostosAccesorios != null) {
									    if(operaciones.getFechaFirma().after(fmatfTRelCostosAccesorios.getFechaIniVig())) {
									    	dterminaPdf = true;
										}else if(fmatfTRelCostosAccesorios.getFechaIniVig().equals(operaciones.getFechaFirma())) {
											dterminaPdf = true;
										}else {
											dterminaPdf = false;
										}
							}	
						}
					}
				
			}}

			return dterminaPdf;
	}

	@Override
	public boolean getValidaDomicilioReestructura(Long idProsOper) throws FinanMadridException {
		FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "operaciones.prospectoOperaciones.idProsOper = ? ",idProsOper);
		if(reestructuradosActualizar!= null){
			return false;
		}
		return true;
	}
	
	@Override
	public boolean getValidaFormaPago(Long idProsOper) throws FinanMadridException {
		FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "operaciones.prospectoOperaciones.idProsOper = ? ",idProsOper);
		if(reestructuradosActualizar!= null){
			return false;
		}
		return true;
	}
	
	@Override
	public boolean getLaboralReestructura(Long idProsOper) throws FinanMadridException {
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",idProsOper);
		if(!SiafaConstantes.DOS_LONG.equals(vwClientesProspecto.getTp())){
			return false;
		}
		
		FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados) findUniqueByProperties(FmatFtRelReestructurados.class, "operaciones.prospectoOperaciones.idProsOper = ? ",idProsOper);
		if(reestructuradosActualizar!= null){
			return false;
		}
		return true;
	}

	@Override
	public String  getTipoReestructura(Long idProsOper, Long idUsuario) throws FinanMadridException {
		String dato = "VALIDACION_CORRECTA";
		
		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
		ConsultaCobroReestructuraSqlFilter filter = new ConsultaCobroReestructuraSqlFilter("<",operaciones.getIdOper());
		List <SqlReestructuraCobro> listaPaso1 = (List <SqlReestructuraCobro>) getFilterService().findBySqlFilter(filter);
		if(!listaPaso1.isEmpty()){
			dato="EXISTEN_IMPAGOS";
		}
		
		if(EstatusOperacion.LIQUIDADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
				EstatusOperacion.LIQUIDADO_POR_REFINANCIAMIENTO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
					EstatusOperacion.LIQUIDADO_POR_SINIESTRO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
						EstatusOperacion.REESTRUCTURADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
			dato="ES_LIQUIDADO";
		}
		
		CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.USUARIO_REESTRUCTURAS);
		CatUsuarios catUsuarios = (CatUsuarios) findUniqueByProperties(CatUsuarios.class, "idUsuario = ? ", idUsuario);
		if(!catParametros.getValor().trim().equals(catUsuarios.getUsuario())){
			dato="ES_USUARIO_NO_AUTORIZADO";
		}
		
		
		ConsultaCobroReestructuraSqlFilter filterRees = new ConsultaCobroReestructuraSqlFilter(">",operaciones.getIdOper());
		List <SqlReestructuraCobro> listaPaso2 = (List <SqlReestructuraCobro>) getFilterService().findBySqlFilter(filterRees);
		if(!listaPaso2.isEmpty()) {
			for (SqlReestructuraCobro element : listaPaso2) {
				if(element.getTotalCobro() > 0.0){
					dato = "Existe pago adelantado, indicar a finanzas el reverso del cobro adelantado del contrato: "+operaciones.getIdOper();
				}
				if(SiafaConstantes.UNO_LONG.equals(element.getNumeroRecibo())){
					dato = "No se puede generar solicitud reestructurada en recibo 1 del contrato original";
				}
				break;
			}	
		}
		
		return dato;
	}
	@Override
	public Long getPerfilXusuario(Long idUsuario) throws FinanMadridException {
		Long cvePerfil= null;
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",idUsuario);
		if(!relUsuarioPerfiles.isEmpty()){
			for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
				cvePerfil = element.getId().getCatPerfiles().getCvePerfil();
			}
		}
		return cvePerfil;
	}

	
	
	@Override
	public String getBotonPeps(Long idProsOper) throws FinanMadridException {
		String dato = "";
		List<FmatfTPldApertura> fmatfTPldAperturaLista =(List<FmatfTPldApertura>)findByProperties(FmatfTPldApertura.class , "prospectoOperaciones.idProsOper = ?  ", idProsOper);
		if(!fmatfTPldAperturaLista.isEmpty()){
			for (FmatfTPldApertura element : fmatfTPldAperturaLista) {
				dato = element.getPolitiExpTitularSINO();
			}
		}
		return dato;
	}


	@Override
	public String getBotonRecursos(Long idProsOper) throws FinanMadridException {
		String dato = "";
		List<FmatfTPldApertura> fmatfTPldAperturaLista =(List<FmatfTPldApertura>)findByProperties(FmatfTPldApertura.class , "prospectoOperaciones.idProsOper = ?  ", idProsOper);
		if(!fmatfTPldAperturaLista.isEmpty()){
			for (FmatfTPldApertura element : fmatfTPldAperturaLista) {
				dato = element.getPropiedadClientesTerceros();
			}
		}
		return dato;
	}
	
	public Long getAccion1(Long idProsOper)throws FinanMadridException{
		Long idPersonaAcci = 0L;
		Long contador= 0L;
		List<Prospecto> prospectoActivo = (List<Prospecto>) findByProperties(Prospecto.class, 
				"id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 23 and id.catRoles.idRol = 11 and statusActivo = 'S'  order by id.idPersona asc", idProsOper);

		if(!prospectoActivo.isEmpty()){
			for (Prospecto element : prospectoActivo) {
				List<FmatfTFormatoUnicoMoral> formatoUnicoMoralLista = (List<FmatfTFormatoUnicoMoral>) findByProperties(FmatfTFormatoUnicoMoral.class, 
						"prospectoOperaciones.idProsOper = ? and  fisicas.idPersona = ? order by idFormatoUnicoMoral desc", element.getId().getProspectoOperaciones().getIdProsOper(),element.getId().getIdPersona());
					if(!formatoUnicoMoralLista.isEmpty()){
						
						for (FmatfTFormatoUnicoMoral elemento : formatoUnicoMoralLista) {
							if(elemento.getFisicas()!=null){
								idPersonaAcci = elemento.getFisicas().getIdPersona();
								contador++;
							}
						}
					}	
					if(SiafaConstantes.UNO_LONG.equals(contador)){
						break;
					}
			}
		}	

			return idPersonaAcci;
	}
	
	
	public Long getAccion2(Long idProsOper)throws FinanMadridException{
		Long idPersonaAcci = 0L;
		Long contador= 0L;
		List<Prospecto> prospectoActivo = (List<Prospecto>) findByProperties(Prospecto.class, 
				"id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 23 and id.catRoles.idRol = 11 and statusActivo = 'S'  order by id.idPersona asc", idProsOper);

		if(!prospectoActivo.isEmpty()){
			for (Prospecto element : prospectoActivo) {
				List<FmatfTFormatoUnicoMoral> formatoUnicoMoralLista = (List<FmatfTFormatoUnicoMoral>) findByProperties(FmatfTFormatoUnicoMoral.class, 
						"prospectoOperaciones.idProsOper = ? and  fisicas.idPersona = ? order by idFormatoUnicoMoral desc", element.getId().getProspectoOperaciones().getIdProsOper(),element.getId().getIdPersona());
					if(!formatoUnicoMoralLista.isEmpty()){
						
						for (FmatfTFormatoUnicoMoral elemento : formatoUnicoMoralLista) {
							if(elemento.getFisicas()!=null){
								idPersonaAcci = elemento.getFisicas().getIdPersona();
								contador++;
							}
						}
					}	
					if(SiafaConstantes.DOS_LONG.equals(contador)){
						break;
					}
			}
		}	

			return idPersonaAcci;
	}
	
	
	public Long getAccion3(Long idProsOper)throws FinanMadridException{
		Long idPersonaAcci = 0L;
		Long contador= 0L;
		List<Prospecto> prospectoActivo = (List<Prospecto>) findByProperties(Prospecto.class, 
				"id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 23 and id.catRoles.idRol = 11 and statusActivo = 'S'  order by id.idPersona asc", idProsOper);

		if(!prospectoActivo.isEmpty()){
			for (Prospecto element : prospectoActivo) {
				List<FmatfTFormatoUnicoMoral> formatoUnicoMoralLista = (List<FmatfTFormatoUnicoMoral>) findByProperties(FmatfTFormatoUnicoMoral.class, 
						"prospectoOperaciones.idProsOper = ? and  fisicas.idPersona = ? order by idFormatoUnicoMoral desc", element.getId().getProspectoOperaciones().getIdProsOper(),element.getId().getIdPersona());
					if(!formatoUnicoMoralLista.isEmpty()){
						
						for (FmatfTFormatoUnicoMoral elemento : formatoUnicoMoralLista) {
							if(elemento.getFisicas()!=null){
								idPersonaAcci = elemento.getFisicas().getIdPersona();
								contador++;
							}
						}
					}	
					if(SiafaConstantes.TRES_LONG.equals(contador)){
						break;
					}
			}
		}	

			return idPersonaAcci;
	}
	
	public Long getAccion4(Long idProsOper)throws FinanMadridException{
		Long idPersonaAcci = 0L;
		Long contador= 0L;
		List<Prospecto> prospectoActivo = (List<Prospecto>) findByProperties(Prospecto.class, 
				"id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 23 and id.catRoles.idRol = 11 and statusActivo = 'S'  order by id.idPersona asc", idProsOper);

		if(!prospectoActivo.isEmpty()){
			for (Prospecto element : prospectoActivo) {
				List<FmatfTFormatoUnicoMoral> formatoUnicoMoralLista = (List<FmatfTFormatoUnicoMoral>) findByProperties(FmatfTFormatoUnicoMoral.class, 
						"prospectoOperaciones.idProsOper = ? and  fisicas.idPersona = ? order by idFormatoUnicoMoral desc", element.getId().getProspectoOperaciones().getIdProsOper(),element.getId().getIdPersona());
					if(!formatoUnicoMoralLista.isEmpty()){
						
						for (FmatfTFormatoUnicoMoral elemento : formatoUnicoMoralLista) {
							if(elemento.getFisicas()!=null){
								idPersonaAcci = elemento.getFisicas().getIdPersona();
								contador++;
							}
						}
					}	
					if(SiafaConstantes.CUATRO_LONG.equals(contador)){
						break;
					}
			}
		}	

			return idPersonaAcci;
	}
	
	public boolean getFormatoMoral(Long idProsOper, Long idPersona)throws FinanMadridException{

		boolean decision = false;
		Long conteoLote1 = SiafaConstantes.CERO_LONG;
		
		List<Prospecto> prospectoCompletoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 11 and id.catAccesorios.tipoAccesorio in (23) and statusActivo = 'S' ", idProsOper);
		if(!prospectoCompletoLista.isEmpty()){
			for (Prospecto element : prospectoCompletoLista) {
					if(element != null){
						FmatfTProspectosAccionistas fmatfTProspectosAccionistas = (FmatfTProspectosAccionistas) findUniqueByProperties(FmatfTProspectosAccionistas.class, "idProsAccionista = ? ", element.getId().getIdAccesorio());
						if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista() != null){
							if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista() != null){
							if(TipoRegimenMoral.PROPIETARIO_REAL_INDIRECTO.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista()) ||
										TipoRegimenMoral.PROPIETARIO_REAL_POR_CARGO_O_PUESTO.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista()) ||
												TipoRegimenMoral.PROPIETARIO_REAL_SIN_CARGO_O_PUESTO.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista())){
									conteoLote1++;
								}
							}
						}
					}
			}
		}
		
		
		
		List<Prospecto> prospectoNuevoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.idPersona = ? and id.catRoles.idRol = 11 and id.catAccesorios.tipoAccesorio in (23) and statusActivo = 'S' ", idProsOper,idPersona);

		if(!prospectoNuevoLista.isEmpty()){
			
			
			for (Prospecto prospecto : prospectoNuevoLista) {
				FmatfTProspectosAccionistas fmatfTProspectosAccionistas = (FmatfTProspectosAccionistas) findUniqueByProperties(FmatfTProspectosAccionistas.class, "idProsAccionista = ? ", prospecto.getId().getIdAccesorio());
				if(fmatfTProspectosAccionistas != null){
					if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista() != null){
						if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista() != null){
						
							if(TipoRegimenMoral.PROPIETARIO_REAL_INDIRECTO.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista()) ||
									TipoRegimenMoral.PROPIETARIO_REAL_POR_CARGO_O_PUESTO.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista()) ||
									TipoRegimenMoral.PROPIETARIO_REAL_SIN_CARGO_O_PUESTO.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista())){
									decision = true;
									
								
							}else if(TipoRegimenMoral.PROPIETARIO_REAL_DIRECTO.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista()) ||
									TipoRegimenMoral.PROPIETARIO_REAL_POR_ACCIONES.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista()) ||
									TipoRegimenMoral.PROPIETARIO_REAL_Y_OBLIGADO.getClave().equals(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getIdRegimenAccionista())){
								
								if(conteoLote1.equals(SiafaConstantes.CERO_LONG)){
									if(fmatfTProspectosAccionistas.getParticipacionPorcentaje() >= 25){
										decision = true;
									}
								}
							}							
						}
					}
				}
			}
			
			
			
			
			
			
			
		}
		return decision;	
	}
	
	
	public Long getConsultarTipoSolicitud(Long idProsOper)throws FinanMadridException{
		String valor1 = "";
		String valor2 = "";
		Long cont = 0L;
		List<FmatfTProveedorRecursos> fmatfTProveedorRecursos = (List<FmatfTProveedorRecursos>) findByProperties(FmatfTProveedorRecursos.class,"prospectoOperaciones.idProsOper = ? ",idProsOper);
		if(!fmatfTProveedorRecursos.isEmpty()){
			valor1 = "RECURSOS";
		}
		List<FmatfTPeps> fmatfTPeps = (List<FmatfTPeps>) findByProperties(FmatfTPeps.class,"prospectoOperaciones.idProsOper = ? ",idProsOper);
		if(!fmatfTPeps.isEmpty()){
			valor2 = "PEPS";
		}
		
		if("RECURSOS".equals(valor1) && "PEPS".equals(valor2)){
			cont = 0L;
		}else if("RECURSOS".equals(valor1) && "".equals(valor2)){
			cont = 1L;
		}else if("".equals(valor1) && "PEPS".equals(valor2)){
			cont = 2L;
		}else if("".equals(valor1) && "".equals(valor2)){
			cont = 3L;
		}
		
		return cont;
	}
	
	public String getGuardarControlExpediente(Long idProsOper,Long idUsuario)throws FinanMadridException{
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",idUsuario);
		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
			if(SiafaConstantes.GERENTE_CREDITO.equals(element.getId().getCatPerfiles().getCvePerfil()) ||
					SiafaConstantes.DIRECTOR_CREDITO.equals(element.getId().getCatPerfiles().getCvePerfil()) ||
						SiafaConstantes.FORMALIZADOR.equals(element.getId().getCatPerfiles().getCvePerfil())){
							Operaciones operaciones =(Operaciones)findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
							if(NumeracionControlExpedientes.NO_CONTROLADO.getId().equals(operaciones.getFmatfTCatControlExpediente().getIdControlExpedientes())){
								return "EXPEDIENTE_NO_CONTROLADO";
							}
			}
		}
		return "";
	}
	
	
	public void setLlamadaSixbellManejador(
			LlamadasSixbellService llamadaSixbellManejador) {
		this.llamadaSixbellManejador = llamadaSixbellManejador;
	}

	public enum SearchSeg {
		SRCH_ORD, SRCH_PEN, SRCH_NO_OPERAS
	};

	private transient final BaseSegCobraExtDAO bscdao = new BaseSegCobraExtDAO();
	private transient final AccionesCobranzaExtDAO acdao = new AccionesCobranzaExtDAO();
	private transient final RelDetalleCarteraExtDAO rdcdao = new RelDetalleCarteraExtDAO();
//	private transient final CatRespuestaClienteDAO crcdao = new CatRespuestaClienteDAO();
	private transient final VwClientesProspectoExtDAO vcpdao = new VwClientesProspectoExtDAO();
//	private transient final CatActividadCobranzaDAO cacdao = new CatActividadCobranzaDAO();
//	private transient final CatSeguimientoCobranzaDAO cscdao = new CatSeguimientoCobranzaDAO();
	private transient final ProspectoExtDAO prospectoDAO = new ProspectoExtDAO();
	
	@Override
	public String getPolizaPagada(String contrato) throws FinanMadridException {
		String info = "";
		Operaciones operaciones =(Operaciones)findUniqueByProperties(Operaciones.class, "numeroContrato = ?", contrato);
		List<FmatfTRelAmortizaSeguro> fmatfTRelAmortizaSeguroList =(List<FmatfTRelAmortizaSeguro>)findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? order by id.numeroRecibo desc ", operaciones.getIdOper());
		if(!fmatfTRelAmortizaSeguroList.isEmpty()){
			for (FmatfTRelAmortizaSeguro element : fmatfTRelAmortizaSeguroList) {
				if(element.getId()!=null){
					if(element.getId().getIdPolizaSeguros()!=null){
						FmatfTPolizaSeguros fmatfTPolizaSeguros =(FmatfTPolizaSeguros)findUniqueByProperties(FmatfTPolizaSeguros.class, "idPolizaSeguros = ?", element.getId().getIdPolizaSeguros());
						if(fmatfTPolizaSeguros!=null){
							if(fmatfTPolizaSeguros.getFmatfTCotizacionSeguro() != null){
								if(fmatfTPolizaSeguros.getFmatfTCotizacionSeguro().getIdCotizacionSeguro()!=null){
									FmatfTCotizacionSeguro fmatfTCotizacionSeguro =(FmatfTCotizacionSeguro)findUniqueByProperties(FmatfTCotizacionSeguro.class, "idCotizacionSeguro = ?",fmatfTPolizaSeguros.getFmatfTCotizacionSeguro().getIdCotizacionSeguro());
									info = "El total a reversar es: "+fmatfTCotizacionSeguro.getPrimaTotal()+" del recibo: "+element.getId().getNumeroRecibo();
									break;
								}
							}
						}
					}	
				}
			}
		}
		
		return info;
	}

	
	@Override
	public boolean getobtenerCodigoPostal(Long idProsOper, String cp) throws FinanMadridException {
	   boolean validacion = false;
	   VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class,"idProsOper = ? ",idProsOper);
	   if(vwProsAccesoriosFinanciados != null && vwProsAccesoriosFinanciados.getSeguroAuto() > 0.0) {
			Prospecto prospectoCotizacion = (Prospecto) findUniqueByProperties(Prospecto.class,"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 8 and id.catAccesorios.tipoAccesorio = 8 and statusActivo = 'S' order by id.idPersona asc ",idProsOper);
		   	if(prospectoCotizacion != null) {
				Prospecto prospecto3 = (Prospecto) findUniqueByProperties(Prospecto.class,"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S' order by id.idPersona asc ",idProsOper);
				Domicilios domicilios = (Domicilios) findUniqueByProperties(Domicilios.class,"idDomicilio = ? ",prospecto3.getId().getIdAccesorio());
				
				if(!cp.trim().equals(domicilios.getCp().trim())) {
					validacion = true;
				}
				
		   	}
		}
	   return validacion;
	}
	
	@Override
	public boolean getobtenerIdPerfil(Long idUsuario) throws FinanMadridException {

		CatParametros perfil = (CatParametros) findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_SEGUROS_SUBIDA_DOCUMENTUM);
		//final String perfilF = perfil.getValor();
		final String[] perfilesF = perfil.getValor().split(",");
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",idUsuario);
		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
			for (int i = 0; i < perfilesF.length; i++) {
				// si es verdadero puede ver boton de controlar
				if(perfilesF[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
					return true;
				}
			}
		}
		return false;
	
	}
	
	@Override
	public String getParticularFiscalActualDomici(Long idProsOper,String tipoDomicilio) throws FinanMadridException {
		String infoDomicilio ="";
	     
	   	  Prospecto prospecto3 = (Prospecto) findUniqueByProperties(Prospecto.class,"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S' order by id.idPersona asc ",idProsOper);
	   	  
	      
		if("PARTICULAR".equals(tipoDomicilio)){
			infoDomicilio = seteoDomiclioParticular(idProsOper,prospecto3.getId().getIdAccesorio());	
		}else if("ACTUAL_FISCAL".equals(tipoDomicilio)){
		   	  Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class,"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' order by id.idPersona asc ",idProsOper);
		      Prospecto prospecto2 = (Prospecto) findUniqueByProperties(Prospecto.class,"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 6 and id.catAccesorios.tipoAccesorio = 1" +
		      		" and statusActivo = 'S' and id.idPersona = ? order by id.idPersona asc ",idProsOper,prospecto.getId().getIdAccesorio());
			infoDomicilio = seteoDomiclioActualFiscal(idProsOper,prospecto2.getId().getIdAccesorio());
		}else if("ACTUAL_PARTICULAR".equals(tipoDomicilio)){
			infoDomicilio =seteoDomiclioParticular(idProsOper,prospecto3.getId().getIdAccesorio());
		}
		return infoDomicilio;
	}
	
	
	public String seteoDomiclioParticular(Long idProsOper,Long idAccesorio){
		String cadena = "";
		List<Domicilios> listaparticular = (List<Domicilios>) findByProperties(Domicilios.class,"idDomicilio = ? ",idAccesorio);
		if(!listaparticular.isEmpty()){
			for (Domicilios dato : listaparticular) {
				cadena += ""+dato.getCp()==null?"":dato.getCp()+"|";
				cadena += ""+dato.getCalle()==null?"":dato.getCalle()+"|";
				cadena +=""+dato.getCatTiposCalle()==null?"":dato.getCatTiposCalle().getCveTipoCalle().toString()+"|";
				cadena +=""+dato.getColonia()==null?"":dato.getColonia()+"|";
				cadena +=""+dato.getCatCiudades()==null?"":dato.getCatCiudades().getCveCiudad().toString()+"|";
				cadena +=""+dato.getCatEstados()==null?"":dato.getCatEstados().getCveEstado().toString()+"|";
				cadena +=""+dato.getNumeroExt()==null?"":dato.getNumeroExt()+"|";
				cadena +=""+dato.getNumeroInt()==null?"":dato.getNumeroInt()+"";
			}			
		}
		System.out.println(cadena);
		return cadena;
		
	}
	
	
	
	public String seteoDomiclioActualFiscal(Long idProsOper,Long idAccesorio){
		String cadena = "";
		List<Domicilios> listaActualDomi = (List<Domicilios>) findByProperties(Domicilios.class,"idDomicilio = ? ",idAccesorio);

			if(!listaActualDomi.isEmpty()){
				for (Domicilios dato : listaActualDomi) {
					cadena += ""+dato.getCp()==null?"":dato.getCp()+"|";
					cadena += ""+dato.getCalle()==null?"":dato.getCalle()+"|";
					cadena +=""+dato.getCatTiposCalle()==null?"":dato.getCatTiposCalle().getCveTipoCalle().toString()+"|";
					cadena +=""+dato.getColonia()==null?"":dato.getColonia()+"|";
					cadena +=""+dato.getCatCiudades()==null?"":dato.getCatCiudades().getCveCiudad().toString()+"|";
					cadena +=""+dato.getCatEstados()==null?"":dato.getCatEstados().getCveEstado().toString()+"|";
					cadena +=""+dato.getNumeroExt()==null?"":dato.getNumeroExt()+"|";
					cadena +=""+dato.getNumeroInt()==null?"":dato.getNumeroInt()+"";			
				}			
			}
			System.out.println(cadena);
			return cadena;
		
	}
	
	public String seteoDomiclioParticularFiscal(Long idProsOper,Long idAccesorio){
		String cadena = "";
		List<Domicilios> listaLaboralDomi = (List<Domicilios>) findByProperties(Domicilios.class,"idDomicilio = ? ",idAccesorio);
			
			if(!listaLaboralDomi.isEmpty()){
				for (Domicilios dato : listaLaboralDomi) {
					cadena += ""+dato.getCp()==null?"":dato.getCp()+"|";
					cadena += ""+dato.getCalle()==null?"":dato.getCalle()+"|";
					cadena +=""+dato.getCatTiposCalle()==null?"":dato.getCatTiposCalle().getCveTipoCalle().toString()+"|";
					cadena +=""+dato.getColonia()==null?"":dato.getColonia()+"|";
					cadena +=""+dato.getCatCiudades()==null?"":dato.getCatCiudades().getCveCiudad().toString()+"|";
					cadena +=""+dato.getCatEstados()==null?"":dato.getCatEstados().getCveEstado().toString()+"|";
					cadena +=""+dato.getNumeroExt()==null?"":dato.getNumeroExt()+"|";
					cadena +=""+dato.getNumeroInt()==null?"":dato.getNumeroInt()+"";	
				}			
			}
			System.out.println(cadena);
			return cadena;
	}
	
	
	
	
	
	@Override
	public Long getIdBroker(Long idProsOper) throws FinanMadridException {
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
		return prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker();
	}
	
	
	@Override
	public boolean getSeguroGratisValida(Long idProsOper) throws FinanMadridException {
		boolean seguroGratis = false;
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
		
		
		if(prospectoOperaciones != null){
		  if(prospectoOperaciones.getSeguroGratis()!= null){
			  seguroGratis = true;
			  return seguroGratis;
		  }	
		}
		return seguroGratis;
	}
	
	@Override
	public String getCaratulaPolizaAuto(Long idProsOper) throws FinanMadridException {
		String urlEmisionPolizaAuto = "";
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
		if(prospectoOperaciones.getUrlEmisionPolizaAuto() != null){
			urlEmisionPolizaAuto = prospectoOperaciones.getUrlEmisionPolizaAuto();
		}	
		return urlEmisionPolizaAuto;
	}

	@Override
	public String getCaratulaPolizaVida(Long idProsOper) throws FinanMadridException {
		String urlEmisionPolizaVida = "";
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
		if(prospectoOperaciones.getUrlEmisionPolizaVida()!=null ){
			if(!"NO_POLIZA".equals(prospectoOperaciones.getUrlEmisionPolizaVida())){
				urlEmisionPolizaVida = prospectoOperaciones.getUrlEmisionPolizaVida();
			}
		}
		return urlEmisionPolizaVida;
	}		
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getIdTipoBroker(java.lang.Long)
	 */
	@Override
	public boolean getIdTipoBroker(Long idProsOper) throws FinanMadridException {
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
		if(!TipoBroker.MAPFRE.getId().equals(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker())){
			return true;
		}else{
			return false;
		}
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getEstatusValidoImpresion(java.lang.Long)
	 */
	@Override
	public boolean getEstatusValidoImpresion(Long idProsOper) throws FinanMadridException {
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
		prospectoOperaciones.getCatStatusOperacion().getCveStatus();
		if( EstatusOperacion.ANULADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
			|| EstatusOperacion.CANCELADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
				|| EstatusOperacion.FALLIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
					|| EstatusOperacion.FRAUDE_NO_ATRIBUIBLE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())
						|| EstatusOperacion.JURIDICO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
							|| EstatusOperacion.LIQUIDADO_POR_SINIESTRO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
								|| EstatusOperacion.LIQUIDADO_POR_REFINANCIAMIENTO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
									|| EstatusOperacion.LIQUIDADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
										|| EstatusOperacion.SINIESTRO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
											|| EstatusOperacion.TERMINADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
												|| EstatusOperacion.VEHICULO_RETIRADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
													|| EstatusOperacion.VENCIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
														|| EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) )   
				{
					return false;
				}else{
					return true;
				}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getNumeroSesiones(java.lang.Long)
	 */
	@Override
	public Long getNumeroSesiones(Long idUsuario) throws FinanMadridException {
		FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class,"catUsuarios.idUsuario = ? ",idUsuario);
		return fmatfTBitacoraLogeo.getControlSesiones();
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getNombreClienteXcontrato(java.lang.String)
	 */
	@Override
	public String getNombreClienteXcontrato(String numeroContratoOidOper) throws FinanMadridException {
		Operaciones operaciones1 = (Operaciones) findUniqueByProperties(Operaciones.class,"numeroContrato = ? ",numeroContratoOidOper);
		if(operaciones1 != null){
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class,"idProsOper = ? ",operaciones1.getProspectoOperaciones().getIdProsOper());
			return vwClientesProspecto.getNombreCompletoN();
		}
		Long idOper = 0L;
		idOper =  Long.parseLong(numeroContratoOidOper);

		if(!new Long(0).equals(idOper)){
			Operaciones operaciones2 = (Operaciones) findUniqueByProperties(Operaciones.class," idOper = ? ",idOper);		
			if(operaciones2 != null){
				VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class,"idProsOper = ? ",operaciones2.getProspectoOperaciones().getIdProsOper());
				return vwClientesProspecto.getNombreCompletoN();
			}
		}
		return "CONTRATO INEXISTENTE";
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getNombreClienteXsolicitud(java.lang.Long)
	 */
	@Override
	public String getNombreClienteXsolicitud(Long idProsOper) throws FinanMadridException {
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
		if(prospectoOperaciones != null){
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class,"idProsOper = ? ",prospectoOperaciones.getIdProsOper());
			return vwClientesProspecto.getNombreCompletoN();
		}
		return "SOLICITUD INEXISTENTE";
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getInusualPreocupante(java.lang.Long)
	 */
	@Override
	public String getInusualPreocupante(Long idRptConfidencial) throws FinanMadridException {
		FmatfTCatRptConfidencial fmatfTCatRptConfidencial = (FmatfTCatRptConfidencial) findUniqueByProperties(FmatfTCatRptConfidencial.class,"idRptConfidencial = ? ",idRptConfidencial);
		return fmatfTCatRptConfidencial.getTipoConducta();
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getVigenciaPoliza(java.lang.String, java.lang.Long)
	 */
	@Override
	public String getVigenciaPoliza(String fecha, Long idProsOper) throws FinanMadridException {
		String fechaVigencia = "";
		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class,"idProsOper = ? ",idProsOper);
		Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class,"idCotizacion = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
		if(TipoPolizaCotizador.ANUAL.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
			fechaVigencia = Parser.shDate(Parser.obtenerFechaSumandoMes(Parser.mkDate(fecha), 12L));
		}
		if(TipoPolizaCotizador.MULTIANUAL.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
			fechaVigencia = Parser.shDate(Parser.obtenerFechaSumandoMes(Parser.mkDate(fecha), cotizaciones.getPlazo()));
		}
		if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
			fechaVigencia = Parser.shDate(Parser.obtenerFechaSumandoMes(Parser.mkDate(fecha), 12L));
		}
		return fechaVigencia;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getControlPantallaContrasenia(finanmadrid.persistencia.pojo.CatUsuarios)
	 */
	@Override
	public boolean getControlPantallaContrasenia(CatUsuarios catUsuarios) throws FinanMadridException {
		controlSesionesManejador.guardarPantallaPasswordLimpiar(catUsuarios.getIdUsuario());
		return true;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getDeterminarTipoPantalla(finanmadrid.persistencia.pojo.CatUsuarios)
	 */
	@Override
	public Long getDeterminarTipoPantalla(CatUsuarios catUsuarios)throws FinanMadridException {
		FmatfTBitacoraLogeo fmatfTBitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class,"catUsuarios.idUsuario = ? ",catUsuarios.getIdUsuario());
		return fmatfTBitacoraLogeo.getControlPantallasPassword();
	}
	
	@Override
	public Long getEdad(String fecha) throws FinanMadridException {
		return	Parser.sumarRestarDiasFecha(Parser.mkDate(fecha));
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getSeguroAutoExterno(java.lang.Long)
	 */
	@Override
	public boolean getSeguroAutoExterno(Long idProsOper) throws FinanMadridException {
		if(idProsOper != null){
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class,"idProsOper = ? ",idProsOper);
			ResidenciaMovtosCotizacion residenciaMovtosCotizacion = (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class,"id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(),AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc());
			
			if(residenciaMovtosCotizacion != null){
				return true;
			}
			
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
			
			if(prospectoOperaciones != null){
				if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
					return true;
				}
			}
			
	    }
		return false;
	}
	
	@Override
	public boolean getPerfilUpExpediente(Long idProsOper) throws FinanMadridException {
		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class,"prospectoOperaciones.idProsOper = ? ",idProsOper);
		if(operaciones!=null){
			if(NumeracionControlExpedientes.NO_CONTROLADO.getId().equals(operaciones.getFmatfTCatControlExpediente().getIdControlExpedientes())){
				return true;
			}else{
				return false;
			}
			
		}else{
			return true;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getActualizarPerfilControlaExpedientes(java.lang.Long)
	 */
	@Override
	public boolean getActualizarPerfilControlaExpedientes(Long idUsuario) throws FinanMadridException {
		CatParametros perfiles = (CatParametros) findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_DOCUMENTUM_CONTROL);
		final String[] perfilesEliminan = perfiles.getValor().split(",");
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",idUsuario);
		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
			for (int i = 0; i < perfilesEliminan.length; i++) {
				// si es verdadero puede ver boton de controlar
				if(perfilesEliminan[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
					return true;
				}
			}
		}
		return false;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getActualizarPerfilAnalista(java.lang.Long)
	 */
	@Override
	public boolean getActualizarPerfilAnalista(Long idUsuario) throws FinanMadridException {
		CatParametros perfil = (CatParametros) findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_FORMATOPAGO_ANALISTA);
		//final String perfilF = perfil.getValor();
		final String[] perfilesF = perfil.getValor().split(",");
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",idUsuario);
		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
			for (int i = 0; i < perfilesF.length; i++) {
				// si es verdadero puede ver boton de controlar
				if(perfilesF[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
					return true;
				}
			}
		}
		return false;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getPerfilValidoEliminaDocumentum(java.lang.Long)
	 */
	@Override
	public boolean getPerfilValidoEliminaDocumentum(Long idUsuario,Long idProsOper)
			throws FinanMadridException {
		Long noSujetoMEsaControl = 2L;
		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class,"prospectoOperaciones.idProsOper = ? ",idProsOper);
		if(operaciones!= null){
			if(operaciones.getFmatfTCatControlExpediente()!= null){
				if(new Long(2L).equals(operaciones.getFmatfTCatControlExpediente().getIdControlExpedientes())){
					noSujetoMEsaControl = operaciones.getFmatfTCatControlExpediente().getIdControlExpedientes();
				}
			}
		}
		
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
		CatParametros perfilesCadena = (CatParametros) findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.PERFILES_DOCUMENTUM_ELIMINAN);
		final String[] perfilesEliminan = perfilesCadena.getValor().split(",");
	
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",idUsuario);
		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
			for (int i = 0; i < perfilesEliminan.length; i++) {
				// si es verdadero puede eliminar expedientes de documentum
				if(perfilesEliminan[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
					
					if(("112".equals(element.getId().getCatPerfiles().getCvePerfil().toString()) || 
							"113".equals(element.getId().getCatPerfiles().getCvePerfil().toString()) ||	
								"114".equals(element.getId().getCatPerfiles().getCvePerfil().toString()))){
						
						if((EstatusOperacion.INGRESADA.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||  
								EstatusOperacion.PARCIAL.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())) &&
								new Long(2L).equals(noSujetoMEsaControl)){
							return true;
						}else{
							return false;
						}
					
					}else{
						if(new Long(2L).equals(noSujetoMEsaControl)){
							return true;
						}else{
							return false;
						}
						
					}
				}
			}
		}
		
		
		CatParametros catParametrosUsuariosHabilitados = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_USUARIOS_REMUEVE_DOCUMENTOS);
		if("ACTIVO".equals(catParametrosUsuariosHabilitados.getValor())) {
			CatParametros catParametrosUsuariosElimina = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.USUARIOS_REMUEVE_DOCUMENTOS);
			final String[] usuariosVisualizar = catParametrosUsuariosElimina.getValor().split(",");
			
			List<CatUsuarios> usuarioElimina = (List<CatUsuarios>) findByProperties(CatUsuarios.class,"idUsuario = ? ",idUsuario);
			for (CatUsuarios element : usuarioElimina) {
				for (int i = 0; i < usuariosVisualizar.length; i++) {
					if(usuariosVisualizar[i].equals(element.getIdUsuario().toString())){
						return true;

					}
				}
			}	
			
					
		}
		
		
		return false;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getIdPeriodo(java.lang.Long)
	 */
	@Override
	public Long getIdPeriodo(Long comboPeriodo) throws FinanMadridException {
		try {
			Long validacion =3L;
			Long ultimaPoliza = getMaxID(FmatfTSCI.class, "idBitacotaSci");
			ultimaPoliza = ultimaPoliza - 1L;
			FmatfTSCI periodo = (FmatfTSCI) findUniqueByProperties(FmatfTSCI.class, "idBitacotaSci = ? ",ultimaPoliza);
			if(periodo == null){
				validacion = 4L; // generalo
			}else{
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "periodo = ? ",periodo.getPeriodoPoliza());
			
				Long periodoFinalEnBitacora = catPeriodosContables.getIdPeriodo();
				Long peridoRequeridoXusuario = comboPeriodo;
				
				Long distancia = peridoRequeridoXusuario - periodoFinalEnBitacora;
					
				if(distancia < 0){
					validacion = 3L; // no lo generes, no puedes generar periodos anteriores
				}
				if(distancia == 0 || distancia == 1){
					validacion = 4L; // generalo
				}
				if(distancia > 1){
					validacion = 5L; // no lo generes, genera el periodo secuencialmente
				}
		}	
			return validacion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error en getIdPeriodo");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getValidaPeriodos(java.lang.Long)
	 */
	@Override
	public Long getValidaPeriodos(Long proceso)throws FinanMadridException{
		try {
			Long estatusActivo = 0L;
			Long ultimaPoliza = getMaxID(FmatfTSCI.class, "idBitacotaSci");
			ultimaPoliza = ultimaPoliza - 1L;
			if(ultimaPoliza==0){
				return estatusActivo = 0L;
			}
			FmatfTSCI periodo = (FmatfTSCI) findUniqueByProperties(FmatfTSCI.class, "idBitacotaSci = ? ",ultimaPoliza);
			if(periodo.getEstatusGenerar().equals("N")){
				estatusActivo = 1L;
			}else if(periodo.getEstatusGenerar().equals("S")){
				estatusActivo = 2L;
			}
			return estatusActivo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error en getValidaPeriodos");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getRfcPersona(java.lang.Long)
	 */
	@Override
	public String getRfcPersona(Long idPersona) throws FinanMadridException {
		Fisicas catPerfiles =(Fisicas)findUniqueByProperties(Fisicas.class , "idPersona = ?  ", idPersona);
		return catPerfiles.getRfc();
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getExisteBuroCredito(java.lang.Long)
	 */
	@Override
	public boolean getExisteBuroCredito(Long idProsOper)throws FinanMadridException {
		boolean existeBuro = false;
		if(prospectoDAO.obtenerNumeroControlBuro(idProsOper)!= null){
			existeBuro = true;
		}else{
			existeBuro = false;
		}
		return existeBuro;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getUsuarioRfcValido(java.lang.Long)
	 */
	@Override
	public boolean getUsuarioRfcValido(Long idUsuario) throws FinanMadridException {
		boolean perfilOSI = false;
		List<RelUsuarioPerfiles> relUsuarioPerfiles =(List<RelUsuarioPerfiles>)findByProperties(RelUsuarioPerfiles.class , "id.catUsuarios.idUsuario = ? ", idUsuario);
		for (RelUsuarioPerfiles elemento : relUsuarioPerfiles) {
			CatParametros osi = (CatParametros) findUniqueByProperties(CatParametros.class,"descripcion = ? ",SiafaConstantes.OSI);
				if(Long.valueOf(osi.getValor()).equals(elemento.getId().getCatPerfiles().getCvePerfil())){
					perfilOSI = true;
					break;
				}else{
					perfilOSI = false;
				}
		}
		
		return perfilOSI;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getFisicoExistente(java.lang.Long)
	 */
	@Override
	public String getFisicoExistente(Long idProsOper)throws FinanMadridException {
		Prospecto prospecto =(Prospecto)findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", idProsOper);
		if(prospecto != null){
			return "4";	
		}else{
			return "0";
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getConsultarTipoPersona(java.lang.Long)
	 */
    @Override
    public Long getConsultarTipoPersona(Long idProsOper) throws FinanMadridException {
	   try {
	       Long prospecto=0L;
	       Prospecto prospectoFisico = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 4 ", idProsOper);
	       if(prospectoFisico!=null){
	            prospecto =prospectoFisico.getId().getCatAccesorios().getTipoAccesorio();
	       }
	       Prospecto prospectoMoral = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 9 ", idProsOper);
	       if(prospectoMoral!=null){
	             prospecto =prospectoMoral.getId().getCatAccesorios().getTipoAccesorio();
	       }
	       return prospecto;
	   } catch (Exception e) {
	       e.printStackTrace();
	       throw new FinanMadridException("Error en getConsultarTipoPersona");
	   }
    }

    /*
     * (non-Javadoc)
     * @see finanmadrid.dominio.cobranza.SegCobraService#getConsultarSolicitudValida(java.lang.Long)
     */
	@Override
	public Long getConsultarSolicitudValida(Long idProsOper)throws FinanMadridException{
			ProspectoOperaciones operaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
			if(operaciones != null){
				return operaciones.getIdProsOper();
			}else{
				return 0L;
			}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getConsultarContratoValido(java.lang.Long)
	 */
	@Override
	public Long getConsultarContratoValido(Long idProsOper) throws FinanMadridException {
		Long operacion = 0L;
		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		if(operaciones != null){
			return operacion = operaciones.getIdOper();
		}else{
			return operacion;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getConsultarContratoValido(java.lang.String)
	 */
	@Override
	public Long getConsultarContratoValido(String contrato) throws FinanMadridException{
		try {
			Long estatus = 0L;
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato like ? ", contrato);
			if(operaciones!=null){
				return operaciones.getProspectoOperaciones().getIdProsOper();
			}else{
				return estatus;
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error en getConsultarContratoValido");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getConsultarOperacion(java.lang.String)
	 */
	@Override
	public Long getConsultarOperacion(String numeroContrato) throws FinanMadridException {
		try {
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato like ? ", numeroContrato);
		    if(operaciones==null){
		    	return 0L;
		    }
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper like ? and catStatusOperacion.cveStatus = 19  ", operaciones.getProspectoOperaciones().getIdProsOper());
			if(prospectoOperaciones==null){
				return 0L;
			}
			return prospectoOperaciones.getCatStatusOperacion().getCveStatus();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error en getConsultarOperacion");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getConsultarGarantia(java.lang.String)
	 */
	@Override
	public Long getConsultarGarantia(String idOper) throws FinanMadridException {
		try {
			String cond = "idOper = " + idOper + " and model.idStatusRetirado = 2  ";
			List<SeguimientosVehiculo> seguimientosVehiculo = (List<SeguimientosVehiculo>) findByWhere(cond, SeguimientosVehiculo.class);
			if (!seguimientosVehiculo.isEmpty()) {
				return seguimientosVehiculo.get(0).getIdStatusRetirado();
			} else {
				return 0l;
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar garantia");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getConsultarDefinitivo(java.lang.String)
	 */
	@Override
	public Long getConsultarDefinitivo(String idOper) throws FinanMadridException {
		try {
			List<SeguimientosVehiculo> seguimientosVehiculo = (List<SeguimientosVehiculo>) findByWhere("idOper = " + idOper + " and model.idStatusRetirado = 1 ", SeguimientosVehiculo.class);
			if (!seguimientosVehiculo.isEmpty()) {
				return seguimientosVehiculo.get(0).getIdStatusRetirado();
			} else {
				return 0l;
			}	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar definitivo");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getConsultarRetiroVehiculo(java.lang.String)
	 */
	@Override
	public String getConsultarRetiroVehiculo(String idOper) throws FinanMadridException {
		try {
			String cond = "idOper = " + idOper + " and model.idStatusRetirado = 1 and model.idStatusDefinitivo in (3,4) ";
			List<SeguimientosVehiculo> seguimientosVehiculo = (List<SeguimientosVehiculo>) findByWhere(cond, SeguimientosVehiculo.class);
			if (seguimientosVehiculo.isEmpty() || seguimientosVehiculo.size() == 0) {
				return "nodates";
			} else {
				if (seguimientosVehiculo.get(0).getIdStatusRetirado() == 1) {
					if (seguimientosVehiculo.get(0).getIdStatusDefinitivo() == 3) {
						return "yesdatesDirecta";
					} else if (seguimientosVehiculo.get(0).getIdStatusDefinitivo() == 4) {
						return "yesdatesReferencia";
					}
				}
			}
			return "";
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar retiro vehiculo");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#getVisitadores(java.lang.Long)
	 */
	@Override
	public List<CobradorNombre> getVisitadores(Long cvePerfil) {
		List<CobradorNombre> visitadores = new ArrayList<CobradorNombre>();
		CobradorNombre vacio = new CobradorNombre();
		vacio.setIdCobrador(0);
		vacio.setNombreCompleto("Seleccione");
		visitadores.add(vacio);
		try {
			NombreCobradorSqlFilter nombreCobradorSqlFilter = new NombreCobradorSqlFilter(cvePerfil);
			visitadores.addAll((List<CobradorNombre>) getFilterService().findBySqlFilter(nombreCobradorSqlFilter));
		} catch (Exception e) {
			SiafaHandlerException.handler(e);
		}
		return visitadores;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#validSeg(java.util.Date)
	 */
	@Override
	public String validSeg(Date date) {
		if (date == null)
			return Mensajes.messages.getMessage("msg.fechaErr");
		Calendar time = Calendar.getInstance();
		Calendar pini = Calendar.getInstance();
		Calendar pfin = Calendar.getInstance();
		pfin.add(Calendar.DAY_OF_MONTH, 7);
		time.setTime(date);
		try {
			if (date.equals(Parser.mkDate(carteraManejador.getDateServidor())))
				return "";
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		if (pini.before(time) && pfin.after(time))
			return "";
		return Mensajes.messages.getMessage("msg.fechaErr");
	}
	
	
	public List<String> getTitlesPendAccCobra() {
		List<String> titles = new ArrayList<String>();
		titles.add("NUMERO CONTRATO");
		titles.add("TITULAR");
		titles.add("CARTERA");
		titles.add("EMPRESA");
		titles.add("USUARIO"); 
		titles.add("FECHA GESTION");
		return titles;
	}

	public PagerBean pendAccCobra() {
		return bscdao.rptPendAccsCobra();
	}

//	public List<AccionesCobranza> lstPendAct(Long idUser) {
//		return acdao.pendAccs(null);
//	}

	private void mkFilters(SegCobraFilter filter, SegCobranzaForm bean) throws FinanMadridException {
		if (Parser.isCad(bean.getTxtContrato())) {
			SqlBean param = new SqlBean();
			param.setName("o.numero_contrato");
			param.setCond(SqlConds.LIKE);
			param.setVo("'%" + bean.getTxtContrato() + "%'");
			filter.addOptional(param);
		}
		if (Parser.isCad(bean.getTxtCliente()) || Parser.isCad(bean.getTxtPaterno()) || Parser.isCad(bean.getTxtMaterno())) {
			List<SqlBean> vcpParams = new ArrayList<SqlBean>();
			if (Parser.isCad(bean.getTxtCliente())) {
				SqlBean dparam = new SqlBean();
				dparam.setName("nombre");
				dparam.setVo(bean.getTxtCliente());
				vcpParams.add(dparam);
			}
			if (Parser.isCad(bean.getTxtPaterno())) {
				SqlBean dparam = new SqlBean();
				dparam.setName("paterno");
				dparam.setVo(bean.getTxtPaterno());
				vcpParams.add(dparam);
			}
			if (Parser.isCad(bean.getTxtMaterno())) {
				SqlBean dparam = new SqlBean();
				dparam.setName("materno");
				dparam.setVo(bean.getTxtMaterno());
				vcpParams.add(dparam);
			}
			
			
			SqlBean param = new SqlBean();
			param.setName("o.id_pros_oper");
			param.setCond(SqlConds.IN);
			param.setVo(vcpdao.sqlIds(vcpParams));
			filter.addOptional(param);
		}
		if (bean.isTipoCartera()) {
			SqlBean param = new SqlBean();				
			param.setName("hc.activa");
			param.setCond(SqlConds.EQ);
			param.setVo("'S' ");
			filter.addOptional(param);
		}

		Long idEmp = Parser.mkLong(bean.getTxtCobra());
		if (idEmp != null) {
			SqlBean param = new SqlBean();
			param.setName("rdc.id_empresa_cartera");
			param.setCond(SqlConds.EQ);
			param.setVo(idEmp);
			filter.addOptional(param);
		}
		Long idCarte = Parser.mkLong(bean.getCboCartera());
		if (idCarte != null) {
			SqlBean param = new SqlBean();
			param.setName("dc.id_cartera");
			param.setCond(SqlConds.EQ);
			param.setVo(idCarte);
			filter.addOptional(param);
		}
		Long idCobra = Parser.mkLong(bean.getTxtCobraLt());
		if (idCobra != null) {
			SqlBean param = new SqlBean();
			param.setName("rdc.id_cobrador");
			param.setCond(SqlConds.EQ);
			param.setVo(idCobra);
			filter.addOptional(param);
		}

		boolean pendiente = bean.getPendientes();
		Date fecha = Parser.mkDate(bean.getTxtFecha());
		if (fecha != null)// pendientes
		{
			SqlBean param = new SqlBean();
			param.setName("trunc(lc.last_collect)");
			param.setCond(SqlConds.EQ);
			param.setVo("to_Date('" + Parser.shDate(fecha) + "','dd/mm/rrrr')");
			filter.addOptional(param);
		}
		if (pendiente == true) {
			SqlBean param = new SqlBean();
			param.setName("(trunc(nc.next_collect)");
			param.setCond(SqlConds.LEQ);
			param.setVo("trunc(SYSDATE) or nc.next_collect is null)");
			filter.addOptional(param);
		}
		//addPerfilSrch(bean.getUser(), filter);
	}

	
	public Integer contarSeguimientoCobranza(final String contrato, final String nombre, final String paterno, final String materno, final Long idCartera, final Long idEmpresaCobranza, final Long idCobrador, final Date fechaGestion, final boolean pendiente, final boolean carteraActiva) throws FinanMadridException {
		log.debug("Contando seguimiento cobranza...");
		try {
			Integer conteo = 0;
			SqlFilter filter = new SeguimientoCobranzaSqlFilter(contrato, nombre, paterno, materno, idCartera, idEmpresaCobranza, idCobrador, fechaGestion, pendiente, carteraActiva);
			filter.setUniqueOperation(UniqueOperation.count());
			BigDecimal conteoBig = (BigDecimal) getFilterService().getUniqueResultBySqlFilter(filter);
			if (conteoBig != null) {
				conteo = conteoBig.intValue();
			}
			return conteo ;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al contar seguimiento cobranza");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#consultarCarteraConAtrasos(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, java.lang.Long, java.util.Date, boolean, boolean, int, int)
	 */
	@Override
	public List<SqlSeguimientoCobranza> consultarSeguimientoCobranza(final String contrato, final String nombre, final String paterno, final String materno, final Long idCartera, final Long idEmpresaCobranza, final Long idCobrador, final Date fechaGestion, final boolean pendiente, final boolean carteraActiva, final int index, final int maxRows) throws FinanMadridException {
		log.debug("Consultando seguimiento cobranza...");
		try {
			SqlFilter filter = new SeguimientoCobranzaSqlFilter(contrato, nombre, paterno, materno, idCartera, idEmpresaCobranza, idCobrador, fechaGestion, pendiente, carteraActiva);
			return (List<SqlSeguimientoCobranza>) getFilterService().findBySqlFilter(filter, index, maxRows);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al consultar cartera con atrasos");
		}
	}
	
	public void mkLstOperas(SegCobranzaForm bean, SearchSeg ss) throws FinanMadridException {
		SegCobraFilter filter = new SegCobraFilter();
		filter.setAdmin(false);
		mkFilters(filter, bean);
		if (!bean.isTipoCartera()) {
			groupByIdOper(filter);
		}
		switch (ss) {
		case SRCH_PEN:
			mkPendOperas(filter);
			break;
		case SRCH_NO_OPERAS:
			mkNoOperadas(filter);
			break;
		}
		bean.setLstSegCobra(filter.construirSqlQuery(getSiafaDAO().getSesion()).list());
		bean.getLstSegCobra();
	}

	private void mkPendOperas(SegCobraFilter filter) {
		SqlBean param = new SqlBean();
		param = new SqlBean();
		param.setName("((hc.activa = 'S' AND rf.fecha_movto is null) or trunc(rf.fecha_movto)=trunc(sysdate) or trunc(ac.fecha)=trunc(sysdate))");
		param.setVo("");
		filter.addOptional(param);
	}

	private void mkNoOperadas(SegCobraFilter filter) {
		SqlBean param = new SqlBean();
		param = new SqlBean();
		param.setName("((ac.fecha is null AND rf.fecha_movto is null) or trunc(rf.fecha_movto)=trunc(sysdate -1) or trunc(ac.fecha)=trunc(sysdate -1))");
		param.setVo("");
		filter.addOptional(param);
	}
	
	private void groupByIdOper(SegCobraFilter filter) {
		SqlBean param = new SqlBean();
		param = new SqlBean();
		param.setName(" rdc.id_cobranza=(select max(id_cobranza) from REL_DETALLE_CARTERA where id_oper=o.id_oper) ");
		param.setCond(SqlConds.UNDEFINED);
		param.setVo("");
		filter.addOptional(param);
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#consultarGestionesAutomaticas(java.lang.Long)
	 */
	@Override
	public List<SqlGestionesAutomaticas> consultarGestionesAutomaticas(Long idOper) throws FinanMadridException {
		try {
			List<SqlGestionesAutomaticas> gestionesList = new ArrayList<SqlGestionesAutomaticas>();
			if (idOper != null){
				GestionesSqlFilter filter = new GestionesSqlFilter(idOper);
				gestionesList = (List<SqlGestionesAutomaticas>)getFilterService().findBySqlFilter(filter);
			}
			return gestionesList;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar gestiones automaticas de cobranza");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#consultarGestionesAutomaticas(java.lang.Long, java.lang.Integer, java.lang.Integer)
	 */
	@Override
	public List<SqlGestionesAutomaticas> consultarGestionesAutomaticas(Long idOper, Integer currentIndex, Integer pageSize) throws FinanMadridException {
		try {
			List<SqlGestionesAutomaticas> gestionesList = new ArrayList<SqlGestionesAutomaticas>();
			if (idOper != null){
				GestionesSqlFilter filter = new GestionesSqlFilter(idOper);
				filter.setSort("ac.fecha", SortDirection.DESCENDENTE);
				gestionesList = (List<SqlGestionesAutomaticas>) getFilterService().findBySqlFilter(filter,currentIndex,pageSize);
			}
			return gestionesList;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar gestiones automaticas de cobranza");
		}
	}
	
	
	public List<SqlGestionesAutomaticas> consultarGestionesAutomaticasWelcome(Long idOper) throws FinanMadridException {
		try {
			List<SqlGestionesAutomaticas> gestionesList = new ArrayList<SqlGestionesAutomaticas>();
			if (idOper != null){
				GestionesSqlFilter filter = new GestionesSqlFilter(idOper,"welcome");
				filter.setSort("ac.fecha", SortDirection.DESCENDENTE);
				gestionesList = (List<SqlGestionesAutomaticas>) getFilterService().findBySqlFilter(filter);
			}
			return gestionesList;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar gestiones automaticas de cobranza");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.SegCobraService#contarGestionesAutomaticas(java.lang.Long)
	 */
	@Override
	public Integer contarGestionesAutomaticas(Long idOper) throws FinanMadridException {
		try {
			Integer numGestiones = 0;
			if (idOper != null) {
				SqlFilter filter = new GestionesSqlFilter(idOper);
				filter.setUniqueOperation(UniqueOperation.count());
				BigDecimal numGestionesBig = (BigDecimal) getFilterService().getUniqueResultBySqlFilter(filter);
				if (numGestionesBig != null) {
					numGestiones = numGestionesBig.intValueExact();
				}
			}
			return numGestiones;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar gestiones automaticas de cobranza");
		}
	}
	
	@Override
	public Integer contarGestionesAutomaticasWelcome(Long idOper) throws FinanMadridException {
		try {
			Integer numGestiones = 0;
			if (idOper != null) {
				SqlFilter filter = new GestionesSqlFilter(idOper,"welcome");
				filter.setUniqueOperation(UniqueOperation.count());
				BigDecimal numGestionesBig = (BigDecimal) getFilterService().getUniqueResultBySqlFilter(filter);
				if (numGestionesBig != null) {
					numGestiones = numGestionesBig.intValueExact();
				}
			}
			return numGestiones;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar gestiones automaticas de cobranza");
		}
	}
	
	
	@Override
	public List<SqlGestionesAutomaticas> consultarPagosCobranza(Long idOper) throws FinanMadridException {
		try {
//			SqlFilterProperties filter = new SqlFilterProperties(SqlPagosCobranza.class, SourceSqlParameters.cobranzaRDAO, "bitCobra");
//			filter.addRequiredParameter("idOper", idOper);
//			return (List<SqlPagosCobranza>) getFilterService().findBySqlFilter(filter);	
			List<SqlGestionesAutomaticas> gestionesList = new ArrayList<SqlGestionesAutomaticas>();
			if (idOper != null){
				PagosCobranzaSqlFilter filter = new PagosCobranzaSqlFilter(idOper);
				gestionesList = (List<SqlGestionesAutomaticas>)getFilterService().findBySqlFilter(filter);
			}
			return gestionesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar pago cobranza");
		}
	}
	
	public void mkContext(AccionCobraForm bean) throws FinanMadridException {
		try {Logger.log(Logger.INFO, getClass().getName() + " mkContext(" + bean.getClass().getName() + "): " + bean.getIdOper());
		if (bean.getCobraBean() == null)
		bean.setCobraBean(new AccionCobraBean());
	mkRelAct(bean);
//	Long idProsOper=bean.getCobraBean().getRdc().getDetalleCartera().getId().getOperaciones().getProspectoOperaciones().getIdProsOper();
//	if (bean.getCobraBean().getRdc() == null){
//		return ;
//	}
		
	//bean.getCobraBean().setDetail(new ConsultaDetalleBean());
	//bean.getCobraBean().setOpera(new OperacionBean());
	
	//detalleManejador.mkBean(idProsOper, bean.getCobraBean().getOpera(), bean.getCobraBean().getDetail());
	
	//SqlFilterProperties filter = new SqlFilterProperties(null, SourceSqlParameters.cobrosRDAO, "lastPay");
	//filter.addRequiredParameter("idOper", bean.getIdOper());
	//bean.getCobraBean().getDetail().setUltPago((Date) filter.construirSqlQuery(getSiafaDAO().getSesion()).uniqueResult());
	//bean.getCobraBean().setMovtos(bscdao.findCobra(bean.getCobraBean().getRdc().getDetalleCartera().getId().getOperaciones().getReferenciaUnica(), bean.getCobraBean().getRdc().getDetalleCartera().getId().getFmatfTHistoricoCartera().getFechaEntrada()));
	
} catch (Exception e) {
	throw new FinanMadridException(e, "error.general", "Error al crear contexto");
}

}


	public void mkDataOper(SegCobranzaForm bean) {
		bean.setOp("");
	}

	/**
	 * buscar las acciones cobranza operacion
	 * 
	 * @param oper
	 * @return
	 */
	public List<SqlAccionesCobranza> mkLstAccOper(Long idOper) {
		if (idOper == null)
			return new ArrayList<SqlAccionesCobranza>();
		AccionesCobranzaFilter filter = new AccionesCobranzaFilter();
		//filter.setSparam(" and rdc.id_oper =:idOper ");
		filter.setAccCobranza(AccsCobranza.SEGUIMIENTO);
		//filter.setIdOper(idOper.toString());
		filter.setEntity(SqlAccionesCobranza.class);
		return filter.construirSqlQuery(getSiafaDAO().getSesion()).list();
	}

	private Long findActiveRDC(Long idOper,boolean tipoCartera) throws Exception{
		try {
			if(tipoCartera){
				return (Long) getSiafaDAO().findUniqueByProperties(RelDetalleCartera.class, UniqueOperation.max("idRelDetalleCartera")," detalleCartera.id.operaciones.idOper = ? and detalleCartera.id.fmatfTHistoricoCartera.activa = ? ", idOper, AperturaConstantes.ACTIVO);
			}
			else{
				Long idCobranza= (Long) getSiafaDAO().findUniqueByProperties(FmatfTHistoricoCartera.class, UniqueOperation.max("idCobranza")," activa = ? ",AperturaConstantes.ACTIVO);
				return (Long) getSiafaDAO().findUniqueByProperties(RelDetalleCartera.class, UniqueOperation.max("idRelDetalleCartera")," detalleCartera.id.operaciones.idOper = ? and detalleCartera.id.fmatfTHistoricoCartera.idCobranza = ? ", idOper, idCobranza-1);
			}
			
		} catch (Exception e) {
			throw e;
		}
	}

	

	private RelDetalleCartera findActiveRDCVisitas(Long idOper,boolean tipoCartera) throws Exception{
		try {
			if(tipoCartera){
				return (RelDetalleCartera) getSiafaDAO().findUniqueByProperties(RelDetalleCartera.class, " detalleCartera.id.operaciones.idOper = ? and detalleCartera.id.fmatfTHistoricoCartera.activa = ? ", idOper, AperturaConstantes.ACTIVO);
			}
			else{
				Long idCobranza=(Long)getSiafaDAO().getMax(RelDetalleCartera.class,"detalleCartera.id.fmatfTHistoricoCartera.idCobranza","entity.detalleCartera.id.operaciones.idOper = "+idOper);
				return (RelDetalleCartera) getSiafaDAO().findUniqueByProperties(RelDetalleCartera.class, " detalleCartera.id.operaciones.idOper = ?  AND detalleCartera.id.fmatfTHistoricoCartera.idCobranza=?  ", idOper,idCobranza-1);
			}
			
		} catch (Exception e) {
			throw e;
		}
	}

	
	
	// acciones cobranza
	public void mkRelAct(AccionCobraForm fb) throws Exception {
		try {
			if (fb.getIdOper() == null) {
				return;
			}
			fb.getCobraBean().setRdc(new RelDetalleCartera());
			fb.getCobraBean().getRdc().setIdRelDetalleCartera(findActiveRDC(fb.getIdOper(), fb.isTipoCartera()));
			
			if (fb.getCobraBean().getRdc() == null) {
				return;
			}
			fb.setIdRdc(fb.getCobraBean().getRdc().getIdRelDetalleCartera() + "");
		} catch (Exception e) {
			throw e;
		}

	}
	public void actualizaStatusLlamada(AccionCobraForm fb) throws FinanMadridException {
		FmatfTBitacoraLlamadasSix datosLLamada = llamadaSixbellManejador.buscaLlamadaBitacora(fb.getIdLlamada());
		datosLLamada.setIdEstatusSeguimiento(3);//registro exitoso en SixBell
		datosLLamada.setIdActividadCobranza(fb.getCobraBean().getAccion().getCatRespuestaCliente().getIdRespCliente().intValue());
		guardar(datosLLamada);
		System.out.println("actualizo estatus llamada:" + datosLLamada.toString() );
	}
	public void addAction(AccionCobraForm fb) throws FinanMadridException {
		mkData(fb);
		
		if(accesorioManejador.guardarAccionesCobranza(fb.getCobraBean(), fb.getIdOper(), fb.getIdUsr())){
		//if(storeDB(fb.getCobraBean())==true){
			
			//solo si tiene asociado una llamada registrada en sixbell
			//quitar comentarios para habilitar el registro 
			if(fb.getIdLlamada()!=null)
				registraLlamadaSixBell(fb);
		}
		
	}
	public void registraLlamadaSixBell(AccionCobraForm fb)
			throws FinanMadridException{
		//busca y guarda actualizacion de llamada en sixbell 
		actualizaStatusLlamada(fb); 
		
		RegistraAccionCobranza registra = new RegistraAccionCobranza();
		
		//busca llamada en bitacora
		FmatfTBitacoraLlamadasSix datosLLamada = llamadaSixbellManejador.buscaLlamadaBitacora(fb.getIdLlamada());
		
		registra.setCampania(datosLLamada.getCampania());
		registra.setContrato(datosLLamada.getNumeroContrato());
		registra.setIdLlamada(datosLLamada.getIdLlamada());
		
		registra.setCveAccion(fb.getCobraBean().getAccion().getCatRespuestaCliente().getIdRespCliente().intValue());
		registra.setUsuarioSiafa(fb.getUser().getUsuario());
		
		//Registra accion en Sixbell mediante Web Service
		RegistraAccionCobranzaRespuesta respuestaSixBell = llamadaSixbellManejador.registraAccionSixBellWS(registra);
		//
		//Registra respuesta de Sixbell en tablas de SIAFA
		llamadaSixbellManejador.
			actualizaLlamadaBitacora(fb.getIdLlamada(),
									 fb.getCobraBean().getAccion().getCatRespuestaCliente().getIdRespCliente().intValue(),
									 respuestaSixBell.getRespuesta(), 
									 respuestaSixBell.getDescripcion_respuesta());
		fb.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("msg.save", respuestaSixBell.getDescripcion_respuesta()));
	}

	
	
	
	
	public void asignaVisitadorAction(AccionCobraForm fb) throws FinanMadridException{
		try {
			RelDetalleCartera relDetalleCartera = new RelDetalleCartera();
			RelDetalleCartera relDetalleCartera2 = findActiveRDCVisitas(fb.getIdOper(),fb.isTipoCartera());

			relDetalleCartera.setAccionesCobranzas(relDetalleCartera2.getAccionesCobranzas());
			relDetalleCartera.setCobradores(relDetalleCartera2.getCobradores());
			relDetalleCartera.setDetalleCartera(relDetalleCartera2.getDetalleCartera());
			relDetalleCartera.setEmpresasCartera(relDetalleCartera2.getEmpresasCartera());
			relDetalleCartera.setFmatfTCatCobranza(relDetalleCartera2.getFmatfTCatCobranza());
			relDetalleCartera.setIdRelDetalleCartera(relDetalleCartera2.getIdRelDetalleCartera());
			relDetalleCartera.setSeguimientosVehiculos(relDetalleCartera2.getSeguimientosVehiculos());

			Cobradores cobradores = new Cobradores();
			cobradores.setIdCobrador(Integer.valueOf(String.valueOf(fb.getVisitadorSelected())));

			FmatfTCatCobranza fmatfTCatCobranza = new FmatfTCatCobranza();
			fmatfTCatCobranza.setTipoCobranza(Short.valueOf(String.valueOf(2)));

			relDetalleCartera.setIdRelDetalleCartera(getSiafaDAO().getMaxId(RelDetalleCartera.class, "idRelDetalleCartera"));
			relDetalleCartera.setFmatfTCatCobranza(fmatfTCatCobranza);
			relDetalleCartera.setCobradores(cobradores);
			relDetalleCartera.setAccionesCobranzas(null);
			relDetalleCartera.setSeguimientosVehiculos(null);

			storeDBrdc(relDetalleCartera);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al asignar visitador");
		}
		
	}

	private boolean storeDBrdc(RelDetalleCartera bean) {
		if (bean == null)
			return false;
		Session sx = rdcdao.getSession();
		Transaction tx = sx.beginTransaction();
		try {
			rdcdao.attachDirty(bean);
			tx.commit();
			return true;
		} catch (Exception e) {
			tx.rollback();
			return false;
		} finally {
			sx.close();
		}
	}

	@SuppressWarnings("unused")
	private boolean storeDB(AccionCobraBean bean) throws FinanMadridException {
		if (bean.getAccion() == null)
			return false;
		Session sx = acdao.getSession();
		Transaction tx = sx.beginTransaction();
		try {
			acdao.attachDirty(bean.getAccion());
			if (bean.getNext() != null) {
				acdao.attachDirty(bean.getNext());
			}
			tx.commit();
			return true;
		} catch (Exception e) {
			tx.rollback();
			throw new FinanMadridException(e, "msg.errSaveData");
		} finally {
			sx.close();
		}
	}

	private void mkData(AccionCobraForm bean) {
		Long idRdc = Parser.mkLong(bean.getIdRdc());
		if (idRdc == null)
			return;
		bean.getCobraBean().setAccion(mkAccion(idRdc, Parser.mkLong(bean.getCboActCobra()), Parser.mkShort(bean.getCboResCobra()), Parser.mkShort(bean.getCboSegCobra()), bean.getTxtComent(), null, bean.getUser()));
		if (bean.getCobraBean().getAccion() == null) {
			return;
		}
//		Date date = Parser.mkDate(bean.getTxtFecha());
		Date date = new Date();
		if (date != null) {
			mkNext(bean, idRdc, date, null);
		}
		
		if("usuarioGerencial".equals(bean.getCondonacionUsuario()) && "19".equals(bean.getCboSegCobra())){
			if(bean.getCobraBean() != null){
					if( bean.getMontoCondonacion()==null || bean.getReciboCondonacion()==null){
						return;
					}
					if(bean.getCobraBean().getAccion() != null){
						bean.getCobraBean().getAccion().setMontoCondonacion(bean.getMontoCondonacion());
						bean.getCobraBean().getAccion().setReciboCondonacion(bean.getReciboCondonacion());
					}
			}
		}
		
	}

	private void mkNext(AccionCobraForm bean, Long idRdc, Date date, String coment) {
		bean.getCobraBean().setNext(mkNext(idRdc, date, coment, bean.getUser()));
	}

	private AccionesCobranza mkNext(Long idRdc, Date date, String coment, CatUsuarios user) {
		//AccionesCobranza acc = acdao.findNext(idRdc);
		AccionesCobranza acc = accesorioManejador.findNext(idRdc);
		if (acc != null) {
			acc.setFecha(date);
			acc.setComentario(coment);
			acc.setCatUsuarios(user);
			return acc;
		}
		return mkAccion(idRdc,  1L, null, null, coment, date, user);
	}

	private AccionesCobranza mkAccion(Long idRdc, Long idAct, Short idRes, Short idSeg, String coment, Date date, CatUsuarios user) {
		if (idRdc == null || idAct == null)
			return null;
		if (date == null) {
			date = new Date();
		}
		//return new AccionesCobranza(rdcdao.findById(idRdc), cacdao.findById(idAct), idRes != null ? crcdao.findById(idRes) : null, idSeg != null ? cscdao.findById(idSeg) : null, coment, date, user);
		return new AccionesCobranza(accesorioManejador.findByIdRelDetalleCartera(idRdc), accesorioManejador.findByIdCatActividadCobranza(idAct), idRes != null ? accesorioManejador.findByIdCatRespuestaCliente(idRes) : null, idSeg != null ? accesorioManejador.findByIdCatSeguimientoCobranza(idSeg) : null, coment, date, user);
		
	}

	public void eliminarGestionPagos() {
		Date cfecha = new Date();
		try {
			GestionPagoFilter gPago = new GestionPagoFilter(cfecha);
			List<AccionesCobranza> acciones = (List<AccionesCobranza>) getFilterService().findBySqlFilter(gPago);
			for (AccionesCobranza accion : acciones) {
				eliminar(accion);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	@Override
	public String getValidaCuentas(Long idProsOper) throws FinanMadridException {
		String cadena = "CON_CUENTAS";
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);

		if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
			Prospecto prospectoBuro = (Prospecto) findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 11 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);
			if(prospectoBuro!=null){
				if(prospectoBuro.getId().getIdAccesorio()!=null){
					BurosAutenticados burosAutenticados = (BurosAutenticados) findUniqueByProperties(BurosAutenticados.class, "idAutenticacion = ? ", prospectoBuro.getId().getIdAccesorio());
					if(burosAutenticados.getNumControlBc()!=null){
						List<ValorDatoBuro> valorDatoBuroList = (List<ValorDatoBuro>) findByProperties(ValorDatoBuro.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
						if(valorDatoBuroList.isEmpty()){
							return "CLIENTE SIN HISTORIAL CREDITICIO,  SE DEBE PRESENTAR  REPORTE DE VISITA OCULAR";
						}
					}
				}
			}
		}
		
		return cadena;
		
	}
	
	public AccionesCobranza getLastAction(Long idOper) {
		AccionesCobranza accionCobranza = null;
		return accionCobranza;
	}

	public DetalleService getDetalleManejador() {
		return detalleManejador;
	}

	public void setDetalleManejador(DetalleService consultaDetalleManejador) {
		this.detalleManejador = consultaDetalleManejador;
	}

	public CarteraService getCarteraManejador() {
		return carteraManejador;
	}

	public void setCarteraManejador(CarteraService carteraManejador) {
		this.carteraManejador = carteraManejador;
	}

	public void setControlSesionesManejador(
			ControlSesionesService controlSesionesManejador) {
		this.controlSesionesManejador = controlSesionesManejador;
	}

	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}

	public void setAccesorioManejador(AccesorioService accesorioManejador) {
		this.accesorioManejador = accesorioManejador;
	}

}
