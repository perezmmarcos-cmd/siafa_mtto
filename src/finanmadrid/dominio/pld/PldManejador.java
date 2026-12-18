package finanmadrid.dominio.pld;

import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoUtil;
import org.fmm.sc.ftp.FTPUtil;
import org.fmm.sc.ftp.FtpSClient;

import finanmadrid.beans.pld.ConsultaAltoRiesgoPldBean;
import finanmadrid.beans.pld.ConsultaPldBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.GeneracionArchivosOmni;
import finanmadrid.constantes.SiafaConstantes.NumeracionClasificacionPld;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.pld.AccountsPldSqlFilter;
import finanmadrid.persistencia.filters.pld.AddressesPldSqlFilter;
import finanmadrid.persistencia.filters.pld.ConsultaAltoRiesgoPldSqlFilter;
import finanmadrid.persistencia.filters.pld.ConsultaPldSqlFilter;
import finanmadrid.persistencia.filters.pld.CustomersPldSqlFilter;
import finanmadrid.persistencia.filters.pld.ScoringPldSqlFilter;
import finanmadrid.persistencia.filters.pld.ScoringPldSqlFilter.TipoProceso;
import finanmadrid.persistencia.filters.pld.TransactionsPldSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteScreeningTotalSqlFilter;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTCatActividadEcoCnbv;
import finanmadrid.persistencia.pojo.FmatfTCatInusualidadPrinci;
import finanmadrid.persistencia.pojo.FmatfTCatRptConfidencial;
import finanmadrid.persistencia.pojo.FmatfTPldApertura;
import finanmadrid.persistencia.pojo.FmatfTPldOrigenRecurso;
import finanmadrid.persistencia.pojo.FmatfTProveedorRecursos;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.FmatfTcatClasificacionRies;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlAccounts;
import finanmadrid.persistencia.pojo.SqlAddresses;
import finanmadrid.persistencia.pojo.SqlConsultaAltoRiesgoPld;
import finanmadrid.persistencia.pojo.SqlConsultaPld;
import finanmadrid.persistencia.pojo.SqlCustomers;
import finanmadrid.persistencia.pojo.SqlScoringPld;
import finanmadrid.persistencia.pojo.SqlTransactions;
import finanmadrid.persistencia.pojo.reportes.SqlReporteScreening;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.security.CadenaB64;
import hildebrando.framework.util.file.FileOmni;
import hildebrando.framework.util.mail.SMTPOmni;
import hildebrando.framework.util.mail.SMTPTempPLD;

public class PldManejador extends SiafaManejador implements PldService{
	private static Log log = LogFactory.getLog(PldManejador.class);

	private FilterService filterService;
	private ServerClientLocator serverClientLocator;

	@Override
	public List<SqlReporteScreening> consultaScreening() throws FinanMadridException {
		List<SqlReporteScreening> lstScreening = new ArrayList<SqlReporteScreening>();
		List<SqlReporteScreening> lstScreeningTotal = new ArrayList<SqlReporteScreening>();
		ReporteScreeningTotalSqlFilter sqlFilter = new ReporteScreeningTotalSqlFilter();
		
		lstScreening = (List<SqlReporteScreening>) filterService.findBySqlFilter(sqlFilter);
		
		for (SqlReporteScreening sqlReporteScreening : lstScreening) {
			sqlReporteScreening.setSolicitud(sqlReporteScreening.getScreeningId().getSolicitud());
			sqlReporteScreening.setTipoRelacion(sqlReporteScreening.getScreeningId().getTipoRelacion());
			lstScreeningTotal.add(sqlReporteScreening);
		}		
		
		return lstScreeningTotal;
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultaAvalesTitulares(finanmadrid.beans.pld.ConsultaPldBean)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlConsultaPld> consultaAvalesTitulares(ConsultaPldBean bean) throws FinanMadridException {
		log.debug("Consultando Avales y Titulares...");
		try {
			ConsultaPldSqlFilter filter = new ConsultaPldSqlFilter(bean);
			filter.setSort("po.fecha_entrada", SortDirection.DESCENDENTE);
			List <SqlConsultaPld> listaConsulta= (List <SqlConsultaPld>) filterService.findBySqlFilter(filter);
			return listaConsulta;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultaAvalesTitulares.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#guardarDictamenPLD(finanmadrid.persistencia.pojo.FmatfTpldValidacion)
	 */
	@Override
	public void guardarDictamenPLD(FmatfTpldValidacion fmatfTpldValidacion) throws FinanMadridException {
		log.debug("Guardando Dictamen de PLD...");
		try {
			guardar(fmatfTpldValidacion);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDictamenPLD.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultaAccounts(java.lang.String, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlAccounts> consultaAccounts(String fechaInicial, String fechaFinal) throws FinanMadridException {
		log.debug("Consultando consultaAccounts...");
		try {
			AccountsPldSqlFilter filter = new AccountsPldSqlFilter(fechaInicial,fechaFinal);
			List <SqlAccounts> listaAccounts = (List <SqlAccounts>) filterService.findBySqlFilter(filter);
			log.info("lista con "+listaAccounts.size()+": Elementos...");
			return listaAccounts;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultaAccounts.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#cargarArchivoAccounts(java.lang.String, java.lang.String, java.lang.String, java.util.List)
	 */
	@Override
	public void cargarArchivoAccounts(String path,List<SqlAccounts> listaAccounts, Date fechaNombreArchivo)throws FinanMadridException{
		try {
			FileOmni.generarArchivoTxtAccounts(consultarEncabezadosOmni(SiafaConstantes.Accounts),path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Accounts,fechaNombreArchivo), listaAccounts);

			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SWITCH_FTP_OMNI);

			if("ACTIVO".equals(catParametros.getValor())){
				InputStream input = null;
				input = ArchivoUtil.obtenerInputStream(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Accounts,fechaNombreArchivo)+".txt");
				FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
				
				if(ftpServiceClient != null) {
					if(ftpServiceClient.getAccesoServidor() != null) {
						if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
							CadenaB64 cadena = new CadenaB64();
							ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/",  Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Accounts,fechaNombreArchivo)+ ".txt", input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
						}
					}
				}
				
			}else{
				FTPUtil.enviarArchivoFtpPLd(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Accounts,fechaNombreArchivo));
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "almacenaArchivosSCI.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultaAddresses(java.lang.String, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlAddresses> consultaAddresses(String fechaInicial, String fechaFinal) throws FinanMadridException { 
		log.debug("Consultando consultaAddresses...");
		try {
			AddressesPldSqlFilter filter = new AddressesPldSqlFilter(fechaInicial,fechaFinal);
			List <SqlAddresses> listaAddresses= (List <SqlAddresses>) filterService.findBySqlFilter(filter);
			log.info("lista con "+listaAddresses.size()+": Elementos...");
			return listaAddresses;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultaAddresses.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#cargarArchivoAddresses(java.lang.String, java.util.List, java.util.Date)
	 */
	@Override
	public void cargarArchivoAddresses(String path, List<SqlAddresses> listaAddresses, Date fechaNombreArchivo)throws FinanMadridException{
		log.debug("Generando cargarArchivoAddresses...");
		try {
			FileOmni.generarArchivoTxtAddresses(consultarEncabezadosOmni(SiafaConstantes.Addresses),path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Addresses,fechaNombreArchivo), listaAddresses);
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SWITCH_FTP_OMNI);

			if("ACTIVO".equals(catParametros.getValor())){
				InputStream input = null;
				input = ArchivoUtil.obtenerInputStream(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Addresses,fechaNombreArchivo)+".txt");
				FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
				
				if(ftpServiceClient != null) {
					if(ftpServiceClient.getAccesoServidor() != null) {
						if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
							CadenaB64 cadena = new CadenaB64();
							ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/",  Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Addresses,fechaNombreArchivo)+ ".txt", input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
						}
					}
				}
				
			}else{
				FTPUtil.enviarArchivoFtpPLd(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Addresses,fechaNombreArchivo));
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "almacenaArchivosSCI.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultaCustomers(java.lang.String, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlCustomers> consultaCustomers(String fechaInicial, String fechaFinal) throws FinanMadridException {
		log.debug("Consultando consultaCustomers...");
		try {
			CustomersPldSqlFilter filter = new CustomersPldSqlFilter(fechaInicial,fechaFinal);
			List <SqlCustomers> listaCustomers = (List <SqlCustomers>) filterService.findBySqlFilter(filter);
			log.info("lista con "+listaCustomers.size()+": Elementos...");
			return listaCustomers;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultaCustomers.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#cargarArchivoCustomers(java.lang.String, java.util.List, java.util.Date)
	 */
	@Override
	public void cargarArchivoCustomers(String path, List<SqlCustomers> listaCustomers, Date fechaNombreArchivo)throws FinanMadridException{
		log.debug("Generando cargarArchivoAddresses...");
		try {
			FileOmni.generarArchivoTxtCustomers(consultarEncabezadosOmni(SiafaConstantes.Customers),path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Customers,fechaNombreArchivo), listaCustomers);

			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SWITCH_FTP_OMNI);

			if("ACTIVO".equals(catParametros.getValor())){
				InputStream input = null;
				input = ArchivoUtil.obtenerInputStream(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Customers,fechaNombreArchivo)+".txt");
				FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
				
				if(ftpServiceClient != null) {
					if(ftpServiceClient.getAccesoServidor() != null) {
						if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
							CadenaB64 cadena = new CadenaB64();
							ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/",  Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Customers,fechaNombreArchivo)+ ".txt", input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
						}
					}
				}
				
			}else{
				FTPUtil.enviarArchivoFtpPLd(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Customers,fechaNombreArchivo));
			}

			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "almacenaArchivosSCI.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultaTransactions(java.lang.String, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlTransactions> consultaTransactions(String fechaInicial, String fechaFinal) throws FinanMadridException {
		log.debug("Consultando consultaTransactions...");
		try {
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.SWITCH_PLD_TRANSACCIONES_OMNI_FECHA);
			TransactionsPldSqlFilter filter = new TransactionsPldSqlFilter(fechaInicial, fechaFinal,catParametros.getValor());
			List <SqlTransactions> listaTransactions = (List <SqlTransactions>) filterService.findBySqlFilter(filter);
			log.info("lista con "+listaTransactions.size()+": Elementos...");
			return listaTransactions;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultaTransactions.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#cargarArchivoTransactions(java.lang.String, java.util.List, java.util.Date)
	 */
	@Override
	public void cargarArchivoTransactions(String path, List<SqlTransactions> listaTransactions, Date fechaNombreArchivo)throws FinanMadridException{
		log.debug("Generando cargarArchivoAddresses...");
		try {
			FileOmni.generarArchivoTxtTransactions(consultarEncabezadosOmni(SiafaConstantes.Transactions),path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Transactions,fechaNombreArchivo), listaTransactions);
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SWITCH_FTP_OMNI);

			if("ACTIVO".equals(catParametros.getValor())){
				InputStream input = null;
				input = ArchivoUtil.obtenerInputStream(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Transactions,fechaNombreArchivo)+".txt");
				FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
				
				if(ftpServiceClient != null) {
					if(ftpServiceClient.getAccesoServidor() != null) {
						if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
							CadenaB64 cadena = new CadenaB64();
							ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/",  Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Transactions,fechaNombreArchivo)+ ".txt", input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
						}
					}
				}
				
			}else{
				FTPUtil.enviarArchivoFtpPLd(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Transactions,fechaNombreArchivo));
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "almacenaArchivosSCI.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultarPathArchivos()
	 */
	public String consultarPathArchivos() throws FinanMadridException {
		log.debug("consultarPathArchivos Reportes Pld...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "idParametro = ? ", SiafaConstantes.PATH_ARCHIVOS_OMNI);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDictamenPLD.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultarEncabezadosOmni(java.lang.Long)
	 */
	public String consultarEncabezadosOmni(Long idParametro) throws FinanMadridException {
		log.debug("consultarEncabezadosOmni Reportes Pld...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "idParametro = ? ", idParametro);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDictamenPLD.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#guardarIdentificadorCobroCnbv(java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	public void guardarIdentificadorCobroCnbv(String referencia) throws FinanMadridException {
		log.debug("guardarIdentificadorCobroCnbv...");
		try {
			Long contador= 1L;
			
			String where = "referencia "+referencia+" group by model.referencia ";
			String proyeccion = "model.referencia, count(model.idDetCobro) as idDetCobro ";
			List<DetCobros> listaReferenciaYtotales = (List<DetCobros>) consultarConProyeccionYwhere(proyeccion, where, DetCobros.class);
			
			for (DetCobros element : listaReferenciaYtotales) {
			List<DetCobros> detCobrosLista = (List<DetCobros>) findByProperties(DetCobros.class, "referencia = ? order by idDetCobro asc ",element.getReferencia());
			if(!detCobrosLista.isEmpty()){
				contador= 1L;
				for (DetCobros elem : detCobrosLista) {
					elem.setIdentificadorCobroCnbv(contador);
					contador++;
					guardar(elem);
				}
			}
			
			}
			System.out.println("Termino......");
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarIdentificadorCobroCnbv.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultarRegistrosSinConsecutivo()
	 */
	@SuppressWarnings("unchecked")
	public List<DetCobros> consultarRegistrosSinConsecutivo() throws FinanMadridException {
		log.debug("consultarRegistrosSinConsecutivo Reportes Pld...");
		try {
			List<DetCobros> detCobrosList = (List<DetCobros>) findByProperties(DetCobros.class, "identificadorCobroCnbv is null and idDetCobro <> ? ", 0L);
			return detCobrosList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRegistrosSinConsecutivo.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultarScoringPld(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List<SqlScoringPld> consultarScoringPld(Long idProsOper) throws FinanMadridException {
		log.debug("consultorScoringPld...");
		try {
			List <SqlScoringPld> lista = null;
			Prospecto ProspectoF = (Prospecto) findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 4 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);
			if(ProspectoF != null){
				ScoringPldSqlFilter filter = new ScoringPldSqlFilter(idProsOper);
				filter.setProcess(TipoProceso.FISICO);
				lista = (List <SqlScoringPld>) filterService.findBySqlFilter(filter);
			}
			Prospecto ProspectoM = (Prospecto) findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 9 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);
			if(ProspectoM != null){
				ScoringPldSqlFilter filter = new ScoringPldSqlFilter(idProsOper);
				filter.setProcess(TipoProceso.MORAL);
				lista = (List <SqlScoringPld>) filterService.findBySqlFilter(filter);
			}
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultorScoringPld.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultarCalificacionScoringPld(java.lang.Long, java.util.List)
	 */
	public Double consultarCalificacionScoringPld(Long idProsOper, List<SqlScoringPld> lista) throws FinanMadridException, ValidationException {
		log.debug("consultarCalificacionScoringPld...");
		try {
			Double score = 0.0;
			Prospecto ProspectoF = (Prospecto) findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 4 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);
			if(ProspectoF != null){
				for (SqlScoringPld element : lista) {
					if(element.getPesoEdad() == null){
						throw new ValidationException("falta peso de la edad");
					}else{
						score += element.getPesoEdad();
					}

					if(element.getPesoLocalidad() == null){
						throw new ValidationException("falta peso de la localidad");
					}else{
						score += element.getPesoLocalidad();
					}
					
					if(element.getPesoOcupacion() == null){
						throw new ValidationException("falta peso de la ocupación");
					}else{
						score += element.getPesoOcupacion();
					}
					
					if(element.getPesoActividad() == null){
						throw new ValidationException("falta peso de la actividad");
					}else{
						score += element.getPesoActividad();
					}
			
					if(element.getPesoNacionalidad() == null){
						throw new ValidationException("falta peso de la nacionalidad");
					}else{
						score += element.getPesoNacionalidad();
					}

					if(element.getPesoVehiculo() == null){
						throw new ValidationException("falta peso del vehículo");
					}else{
						score += element.getPesoVehiculo();
					}
				}
				
			}
			Prospecto ProspectoM = (Prospecto) findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 9 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);
			if(ProspectoM != null){
				for (SqlScoringPld element : lista) {
					if(element.getPesoEdad() == null){
						throw new ValidationException("falta peso de la edad");
					}else{
						score += element.getPesoEdad();
					}

					if(element.getPesoLocalidad() == null){
						throw new ValidationException("falta peso de la localidad");
					}else{
						score += element.getPesoLocalidad();
					}
					
					if(element.getPesoActividad() == null){
						throw new ValidationException("falta peso de la actividad");
					}else{
						score += element.getPesoActividad();
					}
			
					if(element.getPesoNacionalidad() == null){
						throw new ValidationException("falta peso de la nacionalidad");
					}else{
						score += element.getPesoNacionalidad();
					}

					if(element.getPesoVehiculo() == null){
						throw new ValidationException("falta peso del vehículo");
					}else{
						score += element.getPesoVehiculo();
					}

				}
			}
			return score;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarCalificacionScoringPld.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultarRangoScoringPld(java.lang.Double)
	 */
	public Long consultarRangoScoringPld(Double score) throws FinanMadridException {
		log.debug("consultarRangoScoringPld...");
		try {
			Long scoreFinal =0L;
			if (score>0 && score<=6){
				scoreFinal = 1L;
			}else if(score>=6.1 && score<=8){
				scoreFinal = 4L;
			}else if(score>=8.1 && score<=10){
				scoreFinal = 2L;
			}
			return scoreFinal;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRangoScoringPld.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#guardarRangoScoringPld(java.lang.Long, java.lang.Long, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public void guardarRangoScoringPld(Long idProsOper, Long scoreRango, Double calificacionScoring) throws FinanMadridException {
		log.debug("guardarRangoScoringPld...");
		try {
			List<FmatfTpldValidacion> fmatfTpldValidacionlist = (List<FmatfTpldValidacion>) findByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona in (1,2) and idTipoPerPld  in (1,2,3) ", idProsOper);

			for (FmatfTpldValidacion element : fmatfTpldValidacionlist) {
				element.setFmatfTcatClasificacionRies(new FmatfTcatClasificacionRies(scoreRango));
				element.setPesoTotal(calificacionScoring);
				guardar(element);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarRangoScoringPld.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#guardarPesoActividad(java.lang.Long)
	 */
	public void guardarPesoActividad(Long idProsOper) throws FinanMadridException {
		log.debug("guardarPesoActividad...");
		try {
				FmatfTpldValidacion fmatfTpldValidacion = (FmatfTpldValidacion) findUniqueByProperties(FmatfTpldValidacion.class, "catPersonas.tipoPersona = 1 and prospectoOperaciones.idProsOper = ? ", idProsOper);
				FmatfTCatActividadEcoCnbv fmatfTCatActividadEcoCnbv = (FmatfTCatActividadEcoCnbv) findUniqueByProperties(FmatfTCatActividadEcoCnbv.class, "claveActividad = ? ", fmatfTpldValidacion.getClaveActividad());
				if(fmatfTpldValidacion.getClaveActividad()!=null){
					fmatfTpldValidacion.setPesoScoringPldActividad(fmatfTCatActividadEcoCnbv.getPesoScoringPldActividad());
					fusionar(fmatfTpldValidacion);
				}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarPesoActividad.");
		}
	}	
	@SuppressWarnings("unchecked")
	public void guardarPesoLocalidad(Long idProsOper, Long localidad, Long locSugerida) throws FinanMadridException {
		log.debug("guardarPesoLocalidad...");
		try {
				FmatfTpldValidacion fmatfTpldValidacion = (FmatfTpldValidacion) findUniqueByProperties(FmatfTpldValidacion.class, "catPersonas.tipoPersona = 1 and prospectoOperaciones.idProsOper = ? ", idProsOper);
				CatCiudades catCiudades = new CatCiudades();
				List<CatCiudades> ciudadesList = new ArrayList<CatCiudades>();
				Double pesoLocalidad =0.0;
				
				if(localidad.longValue() ==locSugerida.longValue()){
					Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 1 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper = ? ", idProsOper);
					Domicilios domicilios = (Domicilios) findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", prospecto.getId().getIdAccesorio());
					catCiudades = (CatCiudades) findUniqueByProperties(CatCiudades.class, "cveCiudad = ? ", domicilios.getCatCiudades().getCveCiudad());
					pesoLocalidad = catCiudades.getPesoScoringPldLocalidad();
				}
				else{
					ciudadesList = (List<CatCiudades>) findByProperty("localidad", localidad, CatCiudades.class);
					if(ciudadesList.size()>0)
						pesoLocalidad =ciudadesList.get(0).getPesoScoringPldLocalidad();
				}
				fmatfTpldValidacion.setPesoScoringPldLocalidad(pesoLocalidad);
				guardar(fmatfTpldValidacion);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarPesoLocalidad.");
		}
	}
	@SuppressWarnings("unchecked")
	public void validarLocalidad(Long localidad) throws FinanMadridException {
		log.debug("Valida en PesoLocalidad...");
		
		List<CatCiudades> ciudadesList = (List<CatCiudades>) findByProperty("localidad", localidad, CatCiudades.class);
		
		if(ciudadesList==null || ciudadesList.size() ==0)
			throw new FinanMadridException("error.general", "La localidad no es valida, verificar");
		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#consultarImpresionDictamenPld(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public String consultarImpresionDictamenPld(Long idProsOper) throws FinanMadridException {
		log.debug("consultarImpresionDictamenPld...");
		try {
			List<Prospecto> prospecto = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol in (1,2) and statusActivo = 'S' and id.catAccesorios.tipoAccesorio in (4,9) ", idProsOper);
			List<FmatfTpldValidacion> fmatfTpldValidacionlist = (List<FmatfTpldValidacion>) findByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona in (1,2) and idTipoPerPld  in (1,2,3) ", idProsOper);
			
			if(!fmatfTpldValidacionlist.isEmpty()){
				
				if(fmatfTpldValidacionlist.size() == prospecto.size()){
				
						for (FmatfTpldValidacion element : fmatfTpldValidacionlist) {
							if(element.getFmatfTcatClasificacionRies() != null){
								if(NumeracionClasificacionPld.PENDIENTE.getId().equals(element.getFmatfTcatClasificacionRies().getIdClasificacion())){
									return AperturaConstantes.VERIFICAR_VALIDACIONES_FALTANTES_DE_PLD;
								}else if(NumeracionClasificacionPld.RECHAZADO.getId().equals(element.getFmatfTcatClasificacionRies().getIdClasificacion())){
									return AperturaConstantes.LA_SOLICITUD_FUE_RECHAZADA_POR_CUMPLIMIENTO;
							    }
							}
					    }
				        
//					    for (FmatfTpldValidacion element : fmatfTpldValidacionlist) {
//							if(element.getFmatfTcatCoincidenciasRegi()!= null){
//								if(NumeracionCoincidenciasPld.PENDIENTE.getId().equals(element.getFmatfTcatCoincidenciasRegi().getIdCoincidencias())){
//									return AperturaConstantes.VERIFICAR_VALIDACIONES_FALTANTES_DE_PLD;
//								}
//							}else{
//								return AperturaConstantes.VERIFICAR_VALIDACIONES_FALTANTES_DE_PLD;
//							}
//							
//					    }
				
			    }else{
			    	return AperturaConstantes.VERIFICAR_VALIDACIONES_FALTANTES_DE_PLD;
			    }
					    
				}else{
					return AperturaConstantes.VERIFICAR_VALIDACIONES_FALTANTES_DE_PLD;
				} 
			return AperturaConstantes.IMPRIMIR_SOLICITUD;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarImpresionDictamenPld.");
		}
	}	

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlConsultaAltoRiesgoPld> consultaAltoRiesgo(ConsultaAltoRiesgoPldBean bean) throws FinanMadridException {
		log.debug("Consultando Clientes Alto Riesgo...");
		try {
			String fechaAjustada = "";
			
			ConsultaAltoRiesgoPldSqlFilter filter = new ConsultaAltoRiesgoPldSqlFilter(bean);
			filter.setSort("op.fecha_activacion", SortDirection.DESCENDENTE);
			List <SqlConsultaAltoRiesgoPld> listaConsulta = (List <SqlConsultaAltoRiesgoPld>) filterService.findBySqlFilter(filter);
			
			for(int i = 0; i < listaConsulta.size(); i++){
				listaConsulta.get(i).setFechaActivacionFormat(Parser.shDate(listaConsulta.get(i).getFechaActivacion()));
				fechaAjustada = ajustar(Parser.shDate(listaConsulta.get(i).getFechaActivacion()), Parser.shDate(listaConsulta.get(i).getFechaVencimiento()));
				listaConsulta.get(i).setFechaVencimientoFormat(fechaAjustada);
			}
			
			return listaConsulta;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultaAvalesTitulares.");
		}
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlConsultaAltoRiesgoPld> consultaAltoRiesgo() throws FinanMadridException {
		log.debug("Consultando Clientes Alto Riesgo...");
		try {
			//List <SqlConsultaAltoRiesgoPld> listaConsultaFinal = new ArrayList<SqlConsultaAltoRiesgoPld>();
			String fechaAjustada = "";
			
			ConsultaAltoRiesgoPldSqlFilter filter = new ConsultaAltoRiesgoPldSqlFilter();
			filter.setSort("op.fecha_activacion", SortDirection.DESCENDENTE);
			List <SqlConsultaAltoRiesgoPld> listaConsulta = (List <SqlConsultaAltoRiesgoPld>) filterService.findBySqlFilter(filter);
			
			for(int i = 0; i < listaConsulta.size(); i++){
				listaConsulta.get(i).setFechaActivacionFormat(Parser.shDate(listaConsulta.get(i).getFechaActivacion()));
				fechaAjustada = ajustar(Parser.shDate(listaConsulta.get(i).getFechaActivacion()), Parser.shDate(listaConsulta.get(i).getFechaVencimiento()));
				listaConsulta.get(i).setFechaVencimientoFormat(fechaAjustada);
			}
			
			return listaConsulta;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultaAvalesTitulares.");
		}
	}
	
	private String ajustar(String shDateAct, String shDateVen) {
		
        Calendar fecha = Calendar.getInstance();
        String anioActual = String.valueOf(fecha.get(Calendar.YEAR));
		String anio = shDateAct.substring(6, 10);
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		int diferenciaAnio = 0;
		
		try {
			Date fechaAct = formatter.parse(shDateAct);
			if(anioActual.equals(anio)){
				if(fechaAct.compareTo(new Date()) < 0){
					Calendar cal = Calendar.getInstance();
					cal.setTime(fechaAct);
					cal.add(Calendar.YEAR, 1);
					
					Date dateFinal = cal.getTime();
					String fechaFinal = formatter.format(dateFinal);
					return fechaFinal;
				}else{
					return shDateVen;
				}

			}else{
				diferenciaAnio = Integer.parseInt(anioActual) - Integer.parseInt(anio);
				Calendar cal = Calendar.getInstance();
				cal.setTime(fechaAct);
				cal.add(Calendar.YEAR, diferenciaAnio);
				
				Date dateFinal = cal.getTime();
				String fechaFinal = formatter.format(dateFinal);
				return fechaFinal;
				
			}
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

		return "";
	}

	@Override
	public void envioCorreoOperaciones(Long tipo, String idProsOper, Long inusualidad, String descripcion) throws FinanMadridException {
		try{
			SMTPTempPLD smtp = new SMTPTempPLD();
			
			List <CatParametros> lista = new ArrayList<CatParametros>();
			lista =(List <CatParametros>)findByProperty("descripcion", "EMAIL_INUSUALES_PREOCUPANTES", CatParametros.class);
			String direccion = "";
			if(lista.size() >0){
				direccion =lista.get(0).getValor(); 
			}
			
			List <CatParametros> listacc = new ArrayList<CatParametros>();
			listacc = (List <CatParametros>)findByProperty("descripcion", "EMAIL_CC_INUSUALES_PREOCUPANTES", CatParametros.class);
			String ccp = "";
			if(listacc.size() > 0){
				ccp = listacc.get(0).getValor(); 
			}
			
			String separador = ",";
			String ccpf [] = ccp.split(separador);
			
			//String direccion= "mchavezg@finanmadrid.com.mx"; //anlopezg@cibanco.com
			//String [] ccp = {"ccarreon@cibanco.com","gelopez@cibanco.com","legonzalez@cibanco.com","jrangeldealba@cibanco.com"}; 
			//String [] ccp = {"jrivera@cibanco.com","dhernandezg@finanmadrid.com.mx","mperez@finanmadrid.com.mx"};
			
			FmatfTCatRptConfidencial catRptConfidencial = new FmatfTCatRptConfidencial(tipo);
			catRptConfidencial = (FmatfTCatRptConfidencial) findById(tipo, FmatfTCatRptConfidencial.class);
			
			FmatfTCatInusualidadPrinci catInusualidadPrinci = new FmatfTCatInusualidadPrinci(inusualidad);
			catInusualidadPrinci = (FmatfTCatInusualidadPrinci) findById(inusualidad, FmatfTCatInusualidadPrinci.class);
			
			if(descripcion != null){
				smtp.sendPld("Alta de registro Reporte Confidencial", direccion, ccpf, null, null, false, null, null, catRptConfidencial.getDescripcion(), idProsOper, catInusualidadPrinci.getDescripcion(), descripcion);
			}else {
				smtp.sendPld("Alta de registro Reporte Confidencial", direccion, ccpf, null, null, false, null, null, catRptConfidencial.getDescripcion(), idProsOper, catInusualidadPrinci.getDescripcion(), "");
			}
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public void guardarPldApertura(
			Long OrigenRecursosTitular,
			String TipoManejoEfectivo,
			String RecursoDestinatario,
			String RelacionClienteTercero,
			String RazonTercero,
			String AportacionUnicaTercero,
			String ClientePoliExpuesto,
			String NombreAsociaExpuesto,

			Long OrigenRecursosAval,
			String AvalPoliExpuesto,
			String NombreAsociaExpuestoAval,
			
			Long IdProsOper,
			/////////
			String politiExpTitular_SI_NO,
			String politiExpSocio_SI_NO,
			String politiExpAval_SI_NO,
			String politiExpSocio_aval_SI_NO,
			
			String EfectivoOtros,
			String PropiedadClientesTerceros,
			////////
			String CargoAsociaExpuesto,
			String CargoAsociaExpuestoAval,
			String entidad,
			
			String nombre,
			String paterno,
			String materno,
			Long cboParientesPep,
			Long cboPuestoPepExtranjero,
			String relacionExtranjero,
			Long idPuestoPep
			
			
			) throws FinanMadridException {
		try{
			
			List<FmatfTPldApertura> fmatfTPldAperturaLista =(List<FmatfTPldApertura>)findByProperties(FmatfTPldApertura.class , "prospectoOperaciones.idProsOper = ?  ", IdProsOper);
			if(!fmatfTPldAperturaLista.isEmpty()){
				for (FmatfTPldApertura element : fmatfTPldAperturaLista) {
		
					element.setFmatfTPldOrigenRecurso(new FmatfTPldOrigenRecurso());
					element.getFmatfTPldOrigenRecurso().setIdOrigenRecursos(OrigenRecursosTitular);
					element.setTipoManejoEfectivo(TipoManejoEfectivo);
					element.setRecursoDestinatario(RecursoDestinatario);
					
					element.setRelacionClenteTercero(RelacionClienteTercero);
					element.setRazonTercero(RazonTercero);
					element.setAportacionUnicaTercero(AportacionUnicaTercero);
					
					element.setClientePoliticamenteExpuesto(ClientePoliExpuesto); 
					//element.setNombreAsociadoPoliticExp(NombreAsociaExpuesto);
					
					element.setFmatfTPldOrigenRecursoAval(new FmatfTPldOrigenRecurso());
					element.getFmatfTPldOrigenRecursoAval().setIdOrigenRecursos(OrigenRecursosAval);
					element.setAsociadoPoliticamenteExpuestoAval(AvalPoliExpuesto);
					element.setNombreAsociadoPoliticExpAval(NombreAsociaExpuestoAval);
					
					element.getProspectoOperaciones().setIdProsOper(IdProsOper);
					
					
					element.setPolitiExpTitularSINO(politiExpTitular_SI_NO);
					element.setPolitiExpSocioSINO(politiExpSocio_SI_NO);
					element.setPolitiExpAvalSINO(politiExpAval_SI_NO);
					element.setPolitiExpSocioAvalSINO(politiExpSocio_aval_SI_NO);
					
					element.setEfectivoOtros(EfectivoOtros);
					element.setPropiedadClientesTerceros(PropiedadClientesTerceros);
					
					element.setCargoAsociaExpuesto(CargoAsociaExpuesto);
					element.setCargoAsociaExpuestoAval(CargoAsociaExpuestoAval);
					element.setEntidad(entidad);
					
					element.setNombreRels(nombre);
					element.setPaternoRels(paterno);
					element.setMaternoRels(materno);
					element.setIdParientesPepRel(cboParientesPep);
					element.setIdPuestopepExtranjeroRel(cboPuestoPepExtranjero);
					element.setRelacionExtranjero(relacionExtranjero);
					element.setIdPuestoPep(idPuestoPep);
					guardar(element);
					
					if(!"SI".equals(politiExpTitular_SI_NO)){
						FmatfTProveedorRecursos fmatfTProveedorRecursos = (FmatfTProveedorRecursos) findUniqueByProperty("prospectoOperaciones.idProsOper", IdProsOper, FmatfTProveedorRecursos.class);
							if(fmatfTProveedorRecursos != null){
								eliminar(fmatfTProveedorRecursos);
							}
						
					}
					
					if(!"PROPIEDAD_DE_TERCEROS".equals(PropiedadClientesTerceros)){
						FmatfTSoliciExtranjero fmatf=(FmatfTSoliciExtranjero) findUniqueByProperties
						(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and tipo_pep = ?", 
								IdProsOper,"PEP");
						if(fmatf != null){
							eliminar(fmatf);
						}
					}
					
					
					
				}
			}else{
				FmatfTPldApertura fmatfTPldApertura = new FmatfTPldApertura();
				
				fmatfTPldApertura.setFmatfTPldOrigenRecurso(new FmatfTPldOrigenRecurso());
				fmatfTPldApertura.getFmatfTPldOrigenRecurso().setIdOrigenRecursos(OrigenRecursosTitular);
				fmatfTPldApertura.setTipoManejoEfectivo(TipoManejoEfectivo);
				fmatfTPldApertura.setRecursoDestinatario(RecursoDestinatario);
				
				fmatfTPldApertura.setRelacionClenteTercero(RelacionClienteTercero);
				fmatfTPldApertura.setRazonTercero(RazonTercero);
				fmatfTPldApertura.setAportacionUnicaTercero(AportacionUnicaTercero);
				
				fmatfTPldApertura.setClientePoliticamenteExpuesto(ClientePoliExpuesto); 
				//fmatfTPldApertura.setNombreAsociadoPoliticExp(NombreAsociaExpuesto);
				
				fmatfTPldApertura.setFmatfTPldOrigenRecursoAval(new FmatfTPldOrigenRecurso());
				fmatfTPldApertura.getFmatfTPldOrigenRecursoAval().setIdOrigenRecursos(OrigenRecursosAval);
				fmatfTPldApertura.setAsociadoPoliticamenteExpuestoAval(AvalPoliExpuesto);
				fmatfTPldApertura.setNombreAsociadoPoliticExpAval(NombreAsociaExpuestoAval);
				
				fmatfTPldApertura.setProspectoOperaciones(new ProspectoOperaciones());
				fmatfTPldApertura.getProspectoOperaciones().setIdProsOper(IdProsOper);
				
				
				fmatfTPldApertura.setPolitiExpTitularSINO(politiExpTitular_SI_NO);
				fmatfTPldApertura.setPolitiExpSocioSINO(politiExpSocio_SI_NO);
				fmatfTPldApertura.setPolitiExpAvalSINO(politiExpAval_SI_NO);
				fmatfTPldApertura.setPolitiExpSocioAvalSINO(politiExpSocio_aval_SI_NO);
				
				fmatfTPldApertura.setEfectivoOtros(EfectivoOtros);
				fmatfTPldApertura.setPropiedadClientesTerceros(PropiedadClientesTerceros);
				
				fmatfTPldApertura.setCargoAsociaExpuesto(CargoAsociaExpuesto);
				fmatfTPldApertura.setCargoAsociaExpuestoAval(CargoAsociaExpuestoAval);
				fmatfTPldApertura.setEntidad(entidad);
				fmatfTPldApertura.setNombreRels(nombre);
				fmatfTPldApertura.setPaternoRels(paterno);
				fmatfTPldApertura.setMaternoRels(materno);
				fmatfTPldApertura.setIdParientesPepRel(cboParientesPep);
				fmatfTPldApertura.setIdPuestopepExtranjeroRel(cboPuestoPepExtranjero);
				fmatfTPldApertura.setRelacionExtranjero(relacionExtranjero);
				fmatfTPldApertura.setIdPuestoPep(idPuestoPep);
				guardar(fmatfTPldApertura);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	
	/////////////////////
	@SuppressWarnings("unchecked")
	public void guardarFisicas(String nombre, String  paterno, String materno, String rfc, Long idPersona, String fecha) throws FinanMadridException {
		try{
			List<Fisicas> FisicasLista =(List<Fisicas>)
			findByProperties(Fisicas.class , "idPersona = ? ", idPersona);
			if(!FisicasLista.isEmpty()){
				for (Fisicas element : FisicasLista) {
					//element.setActividad(actividad);
					//element.setCatClavesBanxico(catClavesBanxico);
					//element.setIdPersona(idPersona);
					element.setNombre(nombre);
					element.setMaterno(materno);
					element.setPaterno(paterno);
					element.setRfc(rfc);
					element.setFechaNacimiento(Parser.mkDate(fecha));
					guardar(element);
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public List<Fisicas> consultarFisicas(String nombre, String  paterno, String materno, String rfc) throws FinanMadridException {
		try{
			List<Fisicas> FisicasLista =(List<Fisicas>)
			findByProperties(Fisicas.class , " nombre like ? or paterno like ? or materno like ? or rfc like ? ", nombre,paterno,materno,rfc);
			if(!FisicasLista.isEmpty()){
				return FisicasLista;
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}

	
	@Override
	public void guardarProspectoOpera(Long idProsOper, String rfc)
			throws FinanMadridException {
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
		prospectoOperaciones.setRfc(rfc);
		guardar(prospectoOperaciones);
	}
	
	
	@SuppressWarnings("unchecked")
	public void eliminarAutorizacionPld(Long idProsOper) throws FinanMadridException {
		try{
			List<FmatfTpldValidacion> fmatfTpldValidacionlist = (List<FmatfTpldValidacion>)
			findByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ?", idProsOper);

			if(!fmatfTpldValidacionlist.isEmpty()){
				for (FmatfTpldValidacion element : fmatfTpldValidacionlist) {
					eliminar(element);
			    }
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	
	
	
	
	@SuppressWarnings("unchecked")
	public void guardarMorales(String razonSocial, String rfc, Long idPersonaM) throws FinanMadridException {
		try{
			List<Morales> moralesLista =(List<Morales>)
			findByProperties(Morales.class , "idPersona = ? ", idPersonaM);
			if(!moralesLista.isEmpty()){
				for (Morales element : moralesLista) {
					//element.setActividad(actividad);
					//element.setCatClavesBanxico(catClavesBanxico);
					//element.setIdPersona(idPersona);
					element.setRazonSocial(razonSocial);
					element.setRfc(rfc);
					guardar(element);
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public List<Morales> consultarMorales(String razonSocial, String rfc) throws FinanMadridException {
		try{
			List<Morales> MoralesLista =(List<Morales>)
			findByProperties(Morales.class , " razonSocial like ? or rfc like ? ", razonSocial,rfc);
			if(!MoralesLista.isEmpty()){
				return MoralesLista;
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public void envioCorreoOmni(String descripcion) throws FinanMadridException {
		try{
			SMTPOmni smtp = new SMTPOmni();
			String mensaje="";
			List <CatParametros> lista = new ArrayList<CatParametros>();
			lista =(List <CatParametros>)findByProperty("descripcion", "CORREO_ARCH_OMNI", CatParametros.class);
			String direccion = "";
			if(lista.size() >0){
				direccion =lista.get(0).getValor(); 
			}
			
			List <CatParametros> listacc = new ArrayList<CatParametros>();
			listacc = (List <CatParametros>)findByProperty("descripcion", "CORREO_CC_ARCH_OMNI", CatParametros.class);
			String ccp = "";
			if(listacc.size() > 0){
				ccp = listacc.get(0).getValor();
//				ccp=direccion;
			}
			
			String separador = ",";
			String ccpf [] = ccp.split(separador);
			
			
			smtp.send("Notificacion Omni", direccion, ccpf, null, descripcion);
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}	
	
	
	
	
	
	
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}
}
