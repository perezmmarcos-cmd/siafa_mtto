package finanmadrid.actions.cobranza;

import hildebrando.framework.logging.Logger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.AdminUsrService;
import finanmadrid.dominio.cobranza.CobranzaPromesasService;
import finanmadrid.dominio.cobranza.SegCobraService;
import finanmadrid.dominio.reportes.cobranza.CobrosMoratoriosService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.AccionCobraForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobranza.DeudaAcumuladaComisionSqlFilter;
import finanmadrid.persistencia.filters.cobranza.GestionesCobranzaFilter;
import finanmadrid.persistencia.filters.comun.telefonos.TelefonosMultiConsultaSqlFilter;
import finanmadrid.persistencia.pojo.CatActividadCobranza;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatRespuestaCliente;
import finanmadrid.persistencia.pojo.CatSeguimientoCobranza;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlDeudaComision;
import finanmadrid.persistencia.pojo.SqlGestionesCobranza;
import finanmadrid.persistencia.pojo.SqlTelefonos;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * Acciones de seguimiento de cobranza, listar y agregar las acciones de las operaciones en la cobranza viva
 * 
 * @author jbaldera 
 */
public class AccionCobraAction extends SiafaBaseAction {
	private SegCobraService    segCobraManejador;
	private CatalogosManejador catalogosManejador = new CatalogosManejador();
	private AdminUsrService    adminUsrManejador;
	private CobranzaPromesasService cobranzaPromesasManejador;
	private CobrosMoratoriosService cobrosMoratoriosManejador;
	protected FilterService filterService;
	@SuppressWarnings("unused")
	private TelefonosService telefonosManejador;

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		AccionCobraForm iform = (AccionCobraForm) baseForm;
		
		if(iform.getOp().equals("buscaLlamada")){
			if(iform.getIdOper()== null|| iform.getIdOper() ==0)
			 iform.setIdOper(new Long ((String)request.getAttribute("idOper"))); 
		}
		iform.setPerfilesUser(adminUsrManejador.getPerfilesFromUser(iform.getUser()));
		segCobraManejador.mkContext(iform);
	}
	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		AccionCobraForm iform = (AccionCobraForm) form;
		iform.setCondonacionUsuario(cobrosMoratoriosManejador.determinarCondonacionXusuario(iform.getIdUsr()));
		if (Parser.isCad(iform.getOp())) {
			Logger.log(Logger.INFO, getClass().getName() + " usr: " + iform.getUsr() + " op: " + iform.getOp());
			
			if ("addAction".equals(iform.getOp())) {
//				segCobraManejador.actualizaStatusLlamada(iform); 
				segCobraManejador.addAction(iform);
			}
			if("buscaLlamada".equals(iform.getOp())){
				if(iform.getIdLlamada()==null)
					iform.setIdLlamada((Long)request.getAttribute("idLlamada"));
				
			}
			if ("asignaVisitadorAction".equals(iform.getOp())) {
				segCobraManejador.asignaVisitadorAction(iform);
				iform.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("msg.save", "Visitador asignado correctamente."));
			}
			if("guardarPromesa".equals(iform.getOp())){
				
				if(iform.getIdOper() != null){
					if(!"".equals(iform.getIdOper())){
						Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", iform.getIdOper());
						iform.setIdProsOper(operaciones.getProspectoOperaciones().getIdProsOper());
					}			
				}
				
				if(!"".equals(iform.getFechaPromesa()) && !"".equals(iform.getTxtComent()) && iform.getMontoPromesa() != null && !"".equals(iform.getCboSegCobra() ) ){
					
				    RelUsuarioPerfiles relUsuarioPerfiles=(RelUsuarioPerfiles)siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ?", iform.getIdUsr());
				    Operaciones operaciones = (Operaciones)siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", iform.getIdProsOper());
				    iform.setIdOper(operaciones.getIdOper());
					//en caso de NO existir lista de promesas 
					if("NO_EXISTE_PROMESA".equals(cobranzaPromesasManejador.obtenerPromesa(iform.getIdOper()))){
						//la fecha de promesa es igual a la fecha de hoy (con respecto al mes) y aplica para usuarios difrentes a gerente
							if(!Parser.obtenerMesParametro(Parser.mkDate(iform.getFechaPromesa())).equals(Parser.obtenerMesParametro(new Date())) &&
									!new Long(108L).equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ){
						    	iform.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.validacion", "La Promesa continua activa."));
						    	
							}else{
								cobranzaPromesasManejador.guardarPromesaXcobrador(iform.getIdOper(), iform.getFechaPromesa(), Double.valueOf(iform.getMontoPromesa()), iform.getIdUsr(), iform.getTxtComent(),Long.valueOf(iform.getCboSegCobra()));
								iform.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("msg.save", "Promesa asignada correctamente."));							
							}
						
						
					}else{
							//en caso de existir promesas en la lista
							if("PROMESA_DISPONIBLE".equals(cobranzaPromesasManejador.consultarDisponibilidadPromesa(iform.getIdOper(),Parser.mkDate(iform.getFechaPromesa()),iform.getIdUsr()))){
								cobranzaPromesasManejador.guardarPromesaXcobrador(iform.getIdOper(), iform.getFechaPromesa(), Double.valueOf(iform.getMontoPromesa()), iform.getIdUsr(), iform.getTxtComent(),Long.valueOf(iform.getCboSegCobra()));
								iform.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("msg.save", "Promesa asignada correctamente."));
							}else {
								iform.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.validacion", "La Promesa continua activa."));
							}
					}
					
				}else{
					iform.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.validacion", "Ingrese Comentario, Fecha promesa y Monto promesa."));
				}
			}
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		AccionCobraForm forma = (AccionCobraForm) baseForm;
		Long cvePerfil = 0L;
		Long idProsOper= 0L;
		Long idCotizacion= 0L;
		Double saldosImpagados = 0.0;
		DeudaAcumuladaComisionSqlFilter filterAA = new DeudaAcumuladaComisionSqlFilter(forma.getIdOper());
		List <SqlDeudaComision> listaComisionDeuda = (List <SqlDeudaComision>) filterService.findBySqlFilter(filterAA);
		Double deudaComisionInteres = 0.0;
		Double deudaComisionIva = 0.0;
		
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_REESTRUCTURA_COBRANZA);
		if("ACTIVO".equals(catParametros.getValor())){
			forma.setBanderaActivo("ACTIVO");
		}else{ 
			forma.setBanderaActivo("INACTIVO");
		}
		
		
		if(!listaComisionDeuda.isEmpty()){
			for (SqlDeudaComision element : listaComisionDeuda) {
				deudaComisionInteres = element.getComisionDeuda();
				deudaComisionIva =  element.getComisionIvaDeuda();
			}
		}
		forma.setComisionInteresDeuda(Parser.toMoneda(deudaComisionInteres));
		forma.setComisionIvaDeuda(Parser.toMoneda(deudaComisionIva));
		
		
		GestionesCobranzaFilter filter = new GestionesCobranzaFilter(forma.getIdOper());
		List <SqlGestionesCobranza> listaCotizacion = (List <SqlGestionesCobranza>) filterService.findBySqlFilter(filter);
		
		for (SqlGestionesCobranza element : listaCotizacion) {
			forma.setCliente(element.getCliente());
			forma.setDomiciliado(element.getDomiciliado());
			forma.setFechaFirma(element.getFechaFirma());
			forma.setFechaImpagado(element.getFechaImpagado());
			forma.setFechaTerminoContrato(element.getFechaTerminoContrato());
			forma.setFechaUltimoPago(element.getFechaUltimoPago());
			forma.setInsoluto(element.getInsoluto());
			forma.setNumeroContrato(element.getNumeroContrato());
			forma.setNumeroImpagados(element.getNumeroImpagados());
			forma.setPago(element.getPago());
			forma.setPlazo(element.getPlazo());
			forma.setPrescriptor(element.getPrescriptor());
			forma.setPropietarioDato(element.getPropietarioDato());
			forma.setProveedor(element.getProveedor());
			forma.setReferenciaUnica(element.getReferenciaUnica());
			saldosImpagados = element.getSaldosImpagadosNumerico();
			forma.setSaldosImpagados(element.getSaldosImpagados());
			forma.setTelefonos(element.getTelefonos());
			forma.setTotalFinanciar(element.getTotalFinanciar());
			forma.setVehiculo(element.getVehiculo());
			forma.setReverso(element.getReverso()); 
			forma.setIdProsOper(element.getIdProsOper());
			idCotizacion = element.getIdCotizacion();
			idProsOper = element.getIdProsOper();
			//idPersona = element.getIdPersona();
			forma.setIdOper(element.getIdOper());
		}
		
		
		Double unificarDeudaCovidNormal = 0.0;
		unificarDeudaCovidNormal = (saldosImpagados==null?0.0:saldosImpagados) + (deudaComisionInteres==null?0.0:deudaComisionInteres) + (deudaComisionIva==null?0.0:deudaComisionIva);
		
		forma.setDeudaUnificadaCovidNormal(Parser.toMoneda(unificarDeudaCovidNormal));
		
		String telefonosTexto = "";
		TelefonosMultiConsultaSqlFilter telefonosMultiConsultaSqlFilter = new TelefonosMultiConsultaSqlFilter(idProsOper,"1,6");
		List <SqlTelefonos> listaTelefonos = (List <SqlTelefonos>) filterService.findBySqlFilter(telefonosMultiConsultaSqlFilter);
		for (SqlTelefonos element : listaTelefonos) {
			telefonosTexto += "("+element.getLada()+")"+element.getTelefono()+"\n";
		}
		forma.setTelefonos(telefonosTexto);

		forma.setCampania("Ordinario"); 
		Long  idCotizaciones = (Long) siafaManejador.findUniqueByProperties(VariantesExtra.class,UniqueOperation.max("id.cotizaciones.idCotizacion"), "id.cotizaciones.idCotizacion = ? ", idCotizacion);
		if(idCotizaciones != null){
			forma.setCampania("Extraordinario");
		}
		
		
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",forma.getIdUsr());
		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
			cvePerfil  = element.getId().getCatPerfiles().getCvePerfil();
		}

		forma.setListaPromesas(cobranzaPromesasManejador.consultarPromesasCobranza(cobranzaPromesasManejador.obtenerNumeroContrato(forma.getIdOper()), null, null, null, null, null, null, null, null,null,null));
		forma.setLstAccOper(segCobraManejador.mkLstAccOper(forma.getIdOper()));
		
		
		forma.getPaginadorAcciones().setMaxRows(segCobraManejador.contarGestionesAutomaticas(forma.getIdOper()));
		forma.getPaginadorAcciones().updateCurrentPage(request);
		forma.setLstGestAuto(segCobraManejador.consultarGestionesAutomaticas(forma.getIdOper(), forma.getPaginadorAcciones().getCurrentIndex(), forma.getPaginadorAcciones().getPageSize()));
		
		forma.getLstGestAuto().addAll(segCobraManejador.consultarPagosCobranza(forma.getIdOper()));
		Collections.sort(forma.getLstGestAuto());

		//welcome
		//forma.getPaginadorAcciones().setMaxRows(segCobraManejador.contarGestionesAutomaticasWelcome(forma.getIdOper()));
		//forma.getPaginadorAcciones().updateCurrentPage(request);
		forma.setLstGestAutoWelcome(segCobraManejador.consultarGestionesAutomaticasWelcome(forma.getIdOper()));
		//
		
		
		
		forma.setLstActCobra(catalogosService.getCatalogoComoNombreValor(CatActividadCobranza.class, "idActividad", "descripcion",Order.asc("descripcion"), false, "idActividad", 1L));
		
		forma.setLstSegCobra(segsCobra(cvePerfil));
		
		forma.setLstResCobra(respCobra());

		request.setAttribute("pgLstAccOper", forma.getLstAccOper());
		request.setAttribute("pgLstPagos", forma.getLstPagos());

		if (forma.getLstAccOper().size() > 0) {
			forma.setUltimaAccion(forma.getLstAccOper().get(0));
		}
		limpiarDatosPromesa(forma);
	}
	
	
	
	@SuppressWarnings("unchecked")
	public List<NombreValor> respCobra() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		//CatRespuestaClienteDAO crcdao = new CatRespuestaClienteDAO();
		Short cero = 0; 
		List<CatRespuestaCliente> consultalist = (List<CatRespuestaCliente>) siafaManejador.findByProperties(CatRespuestaCliente.class, "idRespCliente <> ? ",cero);
		List<CatRespuestaCliente> rcs = consultalist;
		for (CatRespuestaCliente rc : rcs) {
			if(SiafaConstantes.ACTIVO.equals(rc.getEstatusConcepto())){
				listaDatos.add(new NombreValor(rc.getDescripcion(), rc.getIdRespCliente() + ""));
			}
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	}
	
	@SuppressWarnings("unchecked")
	private List<NombreValor> segsCobra(Long cvePerfil) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		//CatSeguimientoCobranzaDAO cscdao = new CatSeguimientoCobranzaDAO();
		Short cero = 0; 
		List<CatSeguimientoCobranza> consultalist = (List<CatSeguimientoCobranza>) siafaManejador.findByProperties(CatSeguimientoCobranza.class, "idSeguimiento <> ? ",cero);
		List<CatSeguimientoCobranza> scs = consultalist;
		for (CatSeguimientoCobranza sc : scs) {
			listaDatos.add(new NombreValor(sc.getDescripcion(), sc.getIdSeguimiento() + ""));
		}
		if(new Long(SiafaConstantes.GERENTE_COBRANZA).equals(cvePerfil) || new Long(SiafaConstantes.SUPERVISOR_COBRANZA).equals(cvePerfil) || new Long(SiafaConstantes.PERFIL_SOPORTEPRO).equals(cvePerfil)){
			System.out.println("Facultado Para condonar..");
		}else{
			listaDatos.remove(19);
			listaDatos.remove(18);
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	}
	
	
	/**
	 * Limpiar datos despues del submit de la promesa
	 * @param iform
	 * @throws FinanMadridException
	 */
	private void limpiarDatosPromesa(AccionCobraForm iform)throws FinanMadridException{
		try {
			iform.setMontoPromesa(null);
			iform.setTxtComent("");
			iform.setFechaPromesa("");
			iform.setCboResCobra("");
			iform.setCboSegCobra("");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setCobranzaPromesasManejador(CobranzaPromesasService cobranzaPromesasManejador) {
		this.cobranzaPromesasManejador = cobranzaPromesasManejador;
	}

	public void setSegCobraManejador(SegCobraService segCobraManejador) {
		this.segCobraManejador = segCobraManejador;
	}

	public void setAdminUsrManejador(AdminUsrService adminUsrManejador) {
		this.adminUsrManejador = adminUsrManejador;
	}
	
	public void setCobrosMoratoriosManejador(CobrosMoratoriosService cobrosMoratoriosManejador) {
		this.cobrosMoratoriosManejador = cobrosMoratoriosManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setTelefonosManejador(TelefonosService telefonosManejador) {
		this.telefonosManejador = telefonosManejador;
	}
	
}