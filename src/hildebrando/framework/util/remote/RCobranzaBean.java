package hildebrando.framework.util.remote;

import hildebrando.framework.util.FechaUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes.DigitoVerificadorNumeracion;
import finanmadrid.dominio.cobranza.CarteraManejador.CollectTrack;
import finanmadrid.dominio.cobranza.CarteraService;
import finanmadrid.dominio.cobranza.CatalogosCobranzaService;
import finanmadrid.dominio.cobranza.PerfilCobraManejador;
import finanmadrid.dominio.cobranza.SegCobraService;
import finanmadrid.dominio.operaciones.CalculoDigitoVerificadorManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.servicios.CatalogosService;

public class RCobranzaBean extends SessionDWR {

	private CarteraService carteraManejador;
	private CatalogosService catalogosService;
	private SegCobraService segCobraManejador;
	private CatalogosCobranzaService catalogosCobranza;
	
	public boolean getPerfilValidoRevisado(Long idProsOper)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return segCobraManejador.getPerfilValidoRevisado(idProsOper,catUsuarios.getIdUsuario());
	}
	
	public boolean getValidaCartaSeguroVida(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getValidaCartaSeguroVida(idProsOper);
	}

	public boolean getValidaDomicilioReestructura(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getValidaDomicilioReestructura(idProsOper);
	}
	public boolean getValidaFormaPago(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getValidaFormaPago(idProsOper);
	}
	public boolean getLaboralReestructura(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getLaboralReestructura(idProsOper);
	}

	
	public String getTipoReestructura(Long idProsOper)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return segCobraManejador.getTipoReestructura(idProsOper,catUsuarios.getIdUsuario());
	}
	
	public Long getPerfilXusuario(Long idProsOper)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return segCobraManejador.getPerfilXusuario(catUsuarios.getIdUsuario());
	}
	
	public String getBotonRecursos(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getBotonRecursos(idProsOper);
	}
	public String getBotonPeps(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getBotonPeps(idProsOper);
	}
	
	
	public Long getAccion1(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getAccion1(idProsOper);
	}

	public Long getAccion2(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getAccion2(idProsOper);
	}

	public Long getAccion3(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getAccion3(idProsOper);
	}

	public Long getAccion4(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getAccion4(idProsOper);
	}

	public boolean getFormatoMoral(Long idProsOper, Long idPersona)throws FinanMadridException{
		return segCobraManejador.getFormatoMoral(idProsOper,idPersona);
	}
	
	public Long getConsultarTipoSolicitud(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getConsultarTipoSolicitud(idProsOper);
	}

	public Long getConsultarUsuario(String dato)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return catUsuarios.getIdUsuario();
	}

	public String getGuardarControlExpediente(Long idProsOper)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return segCobraManejador.getGuardarControlExpediente(idProsOper,catUsuarios.getIdUsuario());
	}
	
	public String getPolizaPagada(String contrato)throws FinanMadridException{
		return segCobraManejador.getPolizaPagada(contrato);
	}

	
	public boolean getobtenerCodigoPostal(Long idProsOper, String cp)throws FinanMadridException{
		return segCobraManejador.getobtenerCodigoPostal(idProsOper, cp);
	}

	
	
	public Long getobtenerCodigoVerificador(String tipoTarjeta,Long dato1,Long dato2,Long dato3,Long dato4,Long dato5,Long dato6,Long dato7,Long dato8,Long dato9,Long dato10,
			Long dato11,Long dato12,Long dato13,Long dato14,Long dato15,Long dato16,Long dato17)throws FinanMadridException{
		
		if(DigitoVerificadorNumeracion.TARJETA_DEBITO.getDescripcion().equals(tipoTarjeta)){
			return CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador
			(DigitoVerificadorNumeracion.TARJETA_DEBITO,
					dato1, dato2, dato3, dato4, dato5, dato6, dato7, dato8, dato9, dato10, dato11, dato12, dato13, dato14, dato15, dato16, dato17);
		}else if(DigitoVerificadorNumeracion.CLABE_INTERBANCARIA.getDescripcion().equals(tipoTarjeta)){
			return CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador
			(DigitoVerificadorNumeracion.CLABE_INTERBANCARIA,
					dato1, dato2, dato3, dato4, dato5, dato6, dato7, dato8, dato9, dato10, dato11, dato12, dato13, dato14, dato15, dato16, dato17);
		}
		return null;
	}
	
	public boolean getobtenerIdPerfil(String dato)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return segCobraManejador.getobtenerIdPerfil(catUsuarios.getIdUsuario());
	}
	
	public String getParticularFiscalActualDomici(Long idProsOper,String tipoDomicilio)throws FinanMadridException{
		return segCobraManejador.getParticularFiscalActualDomici(idProsOper,tipoDomicilio);
	}
	
	public Long getIdBroker(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getIdBroker(idProsOper);
	}
	
	public boolean getSeguroGratisValida(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getSeguroGratisValida(idProsOper);
	}
	
	public String getCaratulaPolizaAuto(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getCaratulaPolizaAuto(idProsOper);
	}

	public String getCaratulaPolizaVida(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getCaratulaPolizaVida(idProsOper);
	}
	
	public boolean getIdTipoBroker(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getIdTipoBroker(idProsOper);
	}
	
	public boolean getEstatusValidoImpresion(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getEstatusValidoImpresion(idProsOper);
	}
	
	public Long getNumeroSesiones(String tipo)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return segCobraManejador.getNumeroSesiones(catUsuarios.getIdUsuario());
	}
	
	public String getNombreClienteXcontrato(String numeroContrato)throws FinanMadridException{
		return segCobraManejador.getNombreClienteXcontrato(numeroContrato);
	}

	public String getNombreClienteXsolicitud(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getNombreClienteXsolicitud(idProsOper);
	}
	
	public String getInusualPreocupante(Long idRptConfidencial)throws FinanMadridException{
		return segCobraManejador.getInusualPreocupante(idRptConfidencial);
	}

	public boolean getControlPantallaContrasenia(String dato)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return segCobraManejador.getControlPantallaContrasenia(catUsuarios);
	}

	public Long getEdad(String fecha)throws FinanMadridException{
		return segCobraManejador.getEdad(fecha);
	}
	
	public String getFechaVencimientoPoliza(String fechaFirma, String fechaVencimientoPoliza)throws FinanMadridException{
		String error = "";
		
		Date fIni = Parser.mkDate(fechaFirma);
		Date fFin = Parser.mkDate(fechaVencimientoPoliza);
		if (fIni != null || fFin != null){
			if(fIni == null || fFin == null){
				error = "Debe ingresar Fecha Inicio y Fecha Final";
			} else if (fIni.compareTo(fFin) > 0) {
				error = "La fecha Final es menor a la Inicial";
			} else if (!FechaUtil.validaDiasCalendarioMayoresAnio(Parser.mkDate(fechaFirma),Parser.mkDate(fechaVencimientoPoliza))){
				error = "El Rango de fecha debe ser mayor a 1 año";
			} else if (fIni.compareTo(new Date()) > 0) {
				error = "Fecha inicio NO puede ser mayor al dia de Hoy";
			}
		}
		return error;
	}
	
	
	public String getVigenciaPoliza(String fecha, Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getVigenciaPoliza(fecha, idProsOper);
	}
	

	public Long getDeterminarTipoPantalla(String dato)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return segCobraManejador.getDeterminarTipoPantalla(catUsuarios);
	}

	
	
	public boolean getSeguroAutoExterno(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getSeguroAutoExterno(idProsOper);
	}
	
	public boolean getPerfilUpExpediente(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getPerfilUpExpediente(idProsOper);
	}
	
	public boolean getPerfilControlExpediente(String valida)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return segCobraManejador.getActualizarPerfilControlaExpedientes(catUsuarios.getIdUsuario());
	}

	public boolean getPerfilAnalista(String valida)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return segCobraManejador.getActualizarPerfilAnalista(catUsuarios.getIdUsuario());
	}
	
	public boolean getPerfilValidoElimina(Long idDoc, int idProsOper)throws FinanMadridException{
		CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
		return segCobraManejador.getPerfilValidoEliminaDocumentum(catUsuarios.getIdUsuario(),new Long(idProsOper));
	}

	
	
	
	
    public String getValidaFechaGenerica(String fechaInicial, String fechaFinal)throws FinanMadridException{
        String error = "";
        
        Date fIni = Parser.mkDate(fechaInicial);
        Date fFin = Parser.mkDate(fechaFinal);
        if (fIni != null || fFin != null){
               if(fIni == null || fFin == null){
                     error = "Debe ingresar Fecha Inicio y Fecha Final o ninguna";
               } else if (fIni.compareTo(fFin) > 0) {
                     error = "La fecha Final es menor a la Inicial";
               } else if (!FechaUtil.validaDiasAnio(Parser.mkDate(fechaInicial),Parser.mkDate(fechaFinal))){
                     error = "El Rango de fecha debe ser menor ó igual a 1 año";
               } else if (fIni.compareTo(new Date()) > 0) {
                     error = "Fecha inicio NO puede ser mayor al dia de Hoy";
               } else if (fFin.compareTo(new Date()) > 0) {
                     error = "Fecha final NO puede ser mayor al dia de Hoy";
               }
        }
        return error;
 }

	
	
	/**
	 * Valida rango de fechas, soporta formato dd/MM/yyyy, yyyyMM y idPeriodo de cat_periodos_contables
	 * ambas fechas son requeridas 
	 * 
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public String getValidaFecha(String fechaInicial, String fechaFinal)throws FinanMadridException{
		String error = "";
		Date fIni = null;
		Date fFin = null;
		
		if (Str.tieneValor(fechaInicial) && Str.tieneValor(fechaFinal)) {
			fIni = Parser.mkDate(fechaInicial,"dd/MM/yyyy");
			fFin = Parser.mkDate(fechaFinal,"dd/MM/yyyy");
			
			VwFechaPeriodoConta periodoIni = null;
			VwFechaPeriodoConta periodoFin = null;
			
			if (fIni == null && fFin == null){
				fIni = Parser.mkDate(fechaInicial,"yyyyMM");
				fFin = Parser.mkDate(fechaFinal,"yyyyMM");
			}
			
			if (fIni == null && fFin == null){
				periodoIni = (VwFechaPeriodoConta) catalogosService.findUniqueFromCatalog(VwFechaPeriodoConta.class, Parser.mkLong(fechaInicial));
				if (periodoIni != null){
					fIni = periodoIni.getFechaInicio();
				}
				periodoFin = (VwFechaPeriodoConta) catalogosService.findUniqueFromCatalog(VwFechaPeriodoConta.class, Parser.mkLong(fechaFinal));
				if (periodoIni != null){
					fFin = periodoFin.getFechaFin();
				}
			}
			
			if (fIni.compareTo(fFin) > 0) {
				error = "La fecha Final es menor a la Inicial";			
			} else if (periodoIni == null && fIni.compareTo(new Date()) > 0) {
				error = "Fecha inicio NO puede ser mayor al dia de Hoy";
			} else if (periodoFin == null && fFin.compareTo(new Date()) > 0) {
				error = "Fecha final NO puede ser mayor al dia de Hoy";
			} else if (!FechaUtil.validaDiasAnio(fIni,fFin)){ 
				error = "El Rango de fecha debe ser menor ó igual a 1 año";	
			}		

		} else if (Str.tieneValor(fechaInicial) || Str.tieneValor(fechaFinal)) {
			error = "Se debe elegir rango fecha inicio y fecha fin o ninguna.";
		}
		
		return error;
	}
	
	
	
	public String getValidaFechaDosMeses(String fechaInicial, String fechaFinal,int totalDias)throws FinanMadridException{
		String error = "";
		Date fIni = null;
		Date fFin = null;
		
		if (Str.tieneValor(fechaInicial) && Str.tieneValor(fechaFinal)) {
			fIni = Parser.mkDate(fechaInicial,"dd/MM/yyyy");
			fFin = Parser.mkDate(fechaFinal,"dd/MM/yyyy");
			
			VwFechaPeriodoConta periodoIni = null;
			VwFechaPeriodoConta periodoFin = null;
			
			if (fIni == null && fFin == null){
				fIni = Parser.mkDate(fechaInicial,"yyyyMM");
				fFin = Parser.mkDate(fechaFinal,"yyyyMM");
			}
			
			if (fIni == null && fFin == null){
				periodoIni = (VwFechaPeriodoConta) catalogosService.findUniqueFromCatalog(VwFechaPeriodoConta.class, Parser.mkLong(fechaInicial));
				if (periodoIni != null){
					fIni = periodoIni.getFechaInicio();
				}
				periodoFin = (VwFechaPeriodoConta) catalogosService.findUniqueFromCatalog(VwFechaPeriodoConta.class, Parser.mkLong(fechaFinal));
				if (periodoIni != null){
					fFin = periodoFin.getFechaFin();
				}
			}
			
			if (fIni.compareTo(fFin) > 0) {
				error = "La fecha Final es menor a la Inicial";			
			} else if (periodoIni == null && fIni.compareTo(new Date()) > 0) {
				error = "Fecha inicio NO puede ser mayor al dia de Hoy";
			} else if (periodoFin == null && fFin.compareTo(new Date()) > 0) {
				error = "Fecha final NO puede ser mayor al dia de Hoy";
			} else if (!FechaUtil.validaDiasParametrizados(fIni,fFin,totalDias)){ 
				error = "El Rango de fecha debe ser menor ó igual a "+totalDias+" dias";	
			}		

		} else if (Str.tieneValor(fechaInicial) || Str.tieneValor(fechaFinal)) {
			error = "Se debe elegir rango fecha inicio y fecha fin o ninguna.";
		}
		
		return error;
	}
	
	public boolean getValidaDias(String fechaInicial, String fechaFinal)throws FinanMadridException{
		return FechaUtil.validaDiasAnio(Parser.mkDate(fechaInicial),Parser.mkDate(fechaFinal));
	}
	
	public boolean getValidaCalendarioHoy(String fecha)throws FinanMadridException{
		return FechaUtil.validaCalendarioDia(Parser.mkDate(fecha));
	}

	public Long getValidaPeriodo(Long proceso)throws FinanMadridException{
		return segCobraManejador.getValidaPeriodos(proceso);
	}

	public Long getIdPeriodoSci(Long proceso)throws FinanMadridException{
		return segCobraManejador.getIdPeriodo(proceso);
	}
	
	public String getRfc(Long idPersona)throws FinanMadridException{
		return segCobraManejador.getRfcPersona(idPersona);
	}
	
	public boolean getExisteBuro(Long idUsuario)throws FinanMadridException{
		return segCobraManejador.getExisteBuroCredito(idUsuario);
	}
	
	public boolean getUsuarioRfc(Long idUsuario)throws FinanMadridException{
		return segCobraManejador.getUsuarioRfcValido(idUsuario);
	}
	
	public String getFisico(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getFisicoExistente(idProsOper);
	}
	
    public Long getTipoPersona(Long idProsOper)throws FinanMadridException{
        return segCobraManejador.getConsultarTipoPersona(idProsOper);
    }
	
	public Long getidProsOper(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getConsultarSolicitudValida(idProsOper);
	}
	
	public Long getidOper(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getConsultarContratoValido(idProsOper);
	}
	
	public Long getContratoValido(String contrato)throws FinanMadridException{
		return segCobraManejador.getConsultarContratoValido(contrato);
	}
	
	public Long getOperacion(String contrato)throws FinanMadridException{
		return segCobraManejador.getConsultarOperacion(contrato);
	}
	
	public Long getGarantia(String idOper) throws FinanMadridException
	{
		return segCobraManejador.getConsultarGarantia(idOper);
	}

	public Long getDefinitivo(String idOper) throws FinanMadridException {
		return segCobraManejador.getConsultarDefinitivo(idOper);
	}

	public String getDefinitivaGarantia(String idOper) throws FinanMadridException {
		return segCobraManejador.getConsultarRetiroVehiculo(idOper);
	}

	public String getUpFechaFin() throws FinanMadridException {
		return carteraManejador.getFechaFin();
	}

	public String getUpFechaInicio() throws FinanMadridException {
		return carteraManejador.getUpFechaIni();
	}

	public String getFechaServidor() throws FinanMadridException {
		return carteraManejador.getDateServidor();
	}

	public String getFechaCierre() throws FinanMadridException {
		Date date = carteraManejador.getLastCollect(CollectTrack.END);
		String fecha = Parser.shDate(date);
		return fecha;
	}

	public String[] operaCobranza(int idOper) {
		return carteraManejador.mkReasignaOper(new Long(idOper));
	}

	public List<NombreValor> getCobraEmp(int id) {
		try {

			return catalogosCobranza.mkCatCobraEmp(String.valueOf(id));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ArrayList<NombreValor>();

	}

	public List<NombreValor> getCobraEmpPerfil(int id) {
		try {
			CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
			//no se utiliza ejecutarPerfilesSupervisor
			//catalogosCobranza.ejecutarPerfilesSupervisor(catUsuarios);
			return catalogosCobranza.mkCatCobraEmpPerfil(String.valueOf(id), catUsuarios);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ArrayList<NombreValor>();

	}

	public List<NombreValor> getEmpsCarte(int id) {
		List<NombreValor> list = null;
		try {
			list = catalogosCobranza.mkCatEmpsCarte(String.valueOf(id));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public List<NombreValor> getEmpsCartePerfil(int id) {
		List<NombreValor> list = null;
		try {
			CatUsuarios catUsuarios = (CatUsuarios) getSession("ctUsr");
			list = catalogosCobranza.mkCatEmpsCartePerfil(String.valueOf(id), catUsuarios.getIdUsuario());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public List<ClaveDescripcion> getZonasDisponibles(Long[] cveEstados) {
		List<ClaveDescripcion> zonasList = new ArrayList<ClaveDescripcion>();
		try {
			zonasList = catalogosService.getCatalogoComoClaveDescripcion(CatEstados.class, "cveEstado", "descripcion", false, "cveEstado", cveEstados);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return zonasList;
	}

	public List<ClaveDescripcion> getZonasAsignadas(int idEmpresa, short idCartera) {
		List<ClaveDescripcion> zonasList = new ArrayList<ClaveDescripcion>();
		try {
			if (idCartera > 0) {
				zonasList = carteraManejador.findZonasAsignadas(idEmpresa, idCartera);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return zonasList;
	}

	public String getTipoCartera(short idCartera) {
		String tipoCartera = "";
		try {
			if (idCartera > 0) {
				tipoCartera = carteraManejador.getTipoCartera(idCartera);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tipoCartera;
	}

	public List<ClaveDescripcion> getSubzonasDisponibles(Long idZona, Long[] cveCiudades) {
		List<ClaveDescripcion> zonasList = new ArrayList<ClaveDescripcion>();
		try {
			zonasList = carteraManejador.findSubzonas(false, idZona, cveCiudades);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return zonasList;
	}

	public List<ClaveDescripcion> getSubzonasAsignadas(Integer idEmpresa, Short idCartera, Long idZona) {
		List<ClaveDescripcion> zonasList = new ArrayList<ClaveDescripcion>();
		try {
			zonasList = carteraManejador.findSubzonasAsignadas(true, idEmpresa, idCartera, idZona);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return zonasList;
	}

	
	public String getValidaCuentas(Long idProsOper)throws FinanMadridException{
		return segCobraManejador.getValidaCuentas(idProsOper);
	}
	
	
	public List<NombreValor> getRespAcc(int id) {
		CatalogosManejador handler = new CatalogosManejador();
		return handler.segsActCobra(new Short((short) id));
	}

	public String validDate(String date) {
		return segCobraManejador.validSeg(Parser.mkDate(date));
	}

	public String[] getPerfUser(int idUser) {
		PerfilCobraManejador handler = new PerfilCobraManejador();
		return handler.getPerfsUser(new Long(idUser));
	}

	public void setCarteraManejador(CarteraService carteraManejador) {
		this.carteraManejador = carteraManejador;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public SegCobraService getSegCobraManejador() {
		return segCobraManejador;
	}

	public void setSegCobraManejador(SegCobraService segCobraManejador) {
		this.segCobraManejador = segCobraManejador;
	}

	public CatalogosCobranzaService getCatalogosCobranza() {
		return catalogosCobranza;
	}

	public void setCatalogosCobranza(CatalogosCobranzaService catalogosCobranza) {
		this.catalogosCobranza = catalogosCobranza;
	}

}
