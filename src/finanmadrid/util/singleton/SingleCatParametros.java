package finanmadrid.util.singleton;

import java.io.Serializable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.SiafaDAO;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import finanmadrid.comun.dominio.ClaveDescIndex;
import finanmadrid.comun.dominio.parser.Parser;
//import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.CalificarManejador;
import finanmadrid.persistencia.pojo.CatParametros;

public class SingleCatParametros implements Serializable {
	private static final long serialVersionUID = 1L;
	
	static private SingleCatParametros  singleCatParametros = null;
	private static final Log log = LogFactory.getLog(CalificarManejador.class);
	
	private SiafaDAO siafaDao;
	CatParametros var ;
						
	static public String perfilesCobranza 		=null;
	static public Long perfilCoordComercial		=null;
	static public Long perfilAsesorFMM 			=null;
	static public Long perfilAnalista 			=null;
	static public Long perfilMesaControl 		=null;

	static public Long perfilCobrador			=null;
	static public Long perfilSupervisorCobra 	=null; 
	static public Long perfilGerenteCobranza  	=null;
	static public Long perfilDirectorCredito  	=null;
	static public Long perfilGerenteCredito  	=null;
	static public Long perfilDirectorGeneral	=null;
	static public Long perfilVisitador 			=null;
	static public Long perfilAgente				=null;
	static public Long perfilDirectorComercial	=null;
	static public Long perfilPrescriptor		=null;
	static public Long perfilSubagente			=null;
	static public Long perfilCotizador			=null;
	static public Long perfilTecnicoc			=null;
	
	static public String grupoCobranza			=null;
	static public String grupoAdministrador		=null;
	
	static public String datosDirectorGeneral 	=null;
	static public String datosDirectorCredito	=null;
	static public String datosGerenteCredito 	=null;
	
	static public String datosDirectorComercial;
	static public String datosCoordComercial 	=null;
	static public String datosAsesorFMM 		=null;
	static public String datosMesaControl 		=null;
	static public String datosAnalista 			=null;
	
	static public Long perfilAsesorExt 			=null;
	static public String datosAsesorExt 		=null;
	
	static private Integer activacionVigenciaFechaFirma = null;
	static private Integer fechaFirmaLimiteSuperior = null;
	static private Integer fechaFirmaLimiteInferior = null;
	
	static private String pathDirectorioPagoProveedores = null;
	
	

	private SingleCatParametros(){
		ApplicationContext ctx = new ClassPathXmlApplicationContext(new String []{"/applicationContext-db.xml"});
		siafaDao = (SiafaDAO)ctx.getBean("siafaDAO");
	 
		pathDirectorioPagoProveedores = obtieneValor("PATH_ARCHIVOS_PAGOS_PROVEEDORES");
		
		activacionVigenciaFechaFirma = Parser.mkInteger(obtieneValor("ACTIVACION_VIGENCIA_FECHA_FIRMA"));
		fechaFirmaLimiteInferior = Parser.mkInteger(obtieneValor("FECHA_FIRMA_LIMITE_INFERIOR"));
		fechaFirmaLimiteSuperior = Parser.mkInteger(obtieneValor("FECHA_FIRMA_LIMITE_SUPERIOR"));
		
		datosDirectorGeneral	= obtieneValor("PERF_OP_DIRECTOR_GENERAL");
		datosDirectorCredito	= obtieneValor("PERF_OP_DIRECTOR_CREDITO");
		datosGerenteCredito		= obtieneValor("PERF_OP_GERENTE_CREDITO");
		datosDirectorComercial  = obtieneValor("PERF_OP_DIRECTOR_COMERCIAL");
		datosCoordComercial 	= obtieneValor ("PERF_OP_COORD_COMERCIAL");
		datosAsesorFMM			= obtieneValor ("PERF_OP_ASESOR_FMM");
		datosAsesorExt			= obtieneValor ("PERF_OP_ASESOR_EXT");
		datosMesaControl		= obtieneValor ("PERF_OP_MESA_CONTROL");
		datosAnalista			= obtieneValor ("PERF_OP_ANALISTA");
		
		perfilesCobranza 		= obtieneValor ("PERFILES_COBRANZA");
		String perfil 			= "";
		perfil 					= obtieneValor ("PERFIL_COORD_COMERCIAL");
		perfilCoordComercial	= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_ASESOR_FMM");
		perfilAsesorFMM			= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_ASESOR_EXT");
		perfilAsesorExt			= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_MESA_CONTROL");
		perfilMesaControl		= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_ANALISTA_CREDITO");
		perfilAnalista			= new Long( (perfil.equals("")) ?"-1":perfil);
		
		perfil 					= obtieneValor ("PERFIL_VISITADOR");
		perfilVisitador 		= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_COBRADOR");
		perfilCobrador			= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_SUPERV_COBRA");
		perfilSupervisorCobra	= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_GERENTE_COBRA");
		perfilGerenteCobranza	= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_DIRECTOR_CREDITO");
		perfilDirectorCredito	= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_GERENTE_CREDITO");
		perfilGerenteCredito	= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_DIRECTOR_GENERAL");
		perfilDirectorGeneral	= new Long( (perfil.equals("")) ?"-1":perfil);
		
		perfil 					= obtieneValor ("PERFIL_AGENTE");
		perfilAgente			= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_DIRECTOR_COMERCIAL");
		perfilDirectorComercial = new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_PRESCRIPTOR");
		perfilPrescriptor		= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_SUBAGENTE");
		perfilSubagente			= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_COTIZADOR");
		perfilCotizador			= new Long( (perfil.equals("")) ?"-1":perfil);
		perfil 					= obtieneValor ("PERFIL_TECNICOC");
		perfilTecnicoc			= new Long( (perfil.equals("")) ?"-1":perfil);
		
		grupoCobranza		= obtieneValor ("GRUPO_COBRANZA");
		if(grupoCobranza.equals(""))
			grupoCobranza = "-1";
		grupoAdministrador  = obtieneValor ("GRUPO_ADMIN");
		if(grupoAdministrador.equals(""))
			grupoAdministrador = "-1";

	}
	public int obtieneIndice(Long cvePerfil){
		
		if(getDatos("DIRECTOR_COMERCIAL").getClave().equals(cvePerfil)){
			return getDatos("DIRECTOR_COMERCIAL").getIndex();
		}
		if(getDatos("COORD_COMERCIAL").getClave().equals(cvePerfil)){
			return getDatos("COORD_COMERCIAL").getIndex();
		}
		if(getDatos("ASESOR_FMM").getClave().equals(cvePerfil)){
			return getDatos("ASESOR_FMM").getIndex();
		}
		if(getDatos("ASESOR_EXT").getClave().equals(cvePerfil)){
			return getDatos("ASESOR_EXT").getIndex();
		}
		if(getDatos("ANALISTA").getClave().equals(cvePerfil)){
			return getDatos("ANALISTA").getIndex();
		}
		if(getDatos("MESA_CONTROL").getClave().equals(cvePerfil)){
			return getDatos("MESA_CONTROL").getIndex();
		}
		if(getDatos("DIRECTOR_GENERAL").getClave().equals(cvePerfil)){
			return getDatos("DIRECTOR_GENERAL").getIndex();
		}
		if(getDatos("DIRECTOR_CREDITO").getClave().equals(cvePerfil)){
			return getDatos("DIRECTOR_CREDITO").getIndex();
		}
		if(getDatos("GERENTE_CREDITO").getClave().equals(cvePerfil)){
			return getDatos("GERENTE_CREDITO").getIndex();
		}
		log.debug("MPM, SingleCatParametros.obtieneIndice, No se encontro indice para perfil: " +cvePerfil.toString());
		return -1;
	}
	public  ClaveDescIndex getDatos(String descripcion ){
		ClaveDescIndex datos = new ClaveDescIndex(); 
		String []sDatos = {"-1","","-1"}; 
			
		if(descripcion.equals("COORD_COMERCIAL")){
			sDatos =	datosCoordComercial.split(",");
		}
		if(descripcion.equals("DIRECTOR_COMERCIAL")){
			sDatos =	datosDirectorComercial.split(",");
		}
		if(descripcion.equals("ASESOR_FMM")){
			sDatos = datosAsesorFMM.split(",");
		}
		if(descripcion.equals("ASESOR_EXT")){
			sDatos = datosAsesorExt.split(",");
		}
		if(descripcion.equals("ANALISTA")){
			sDatos = datosAnalista.split(",");
		}		
		if(descripcion.equals("MESA_CONTROL")){
			sDatos = datosMesaControl.split(",");
		}		
		if(descripcion.equals("DIRECTOR_GENERAL")){
			sDatos = datosDirectorGeneral.split(",");
		}
		if(descripcion.equals("DIRECTOR_CREDITO")){
			sDatos = datosDirectorCredito.split(",");
		}
		if(descripcion.equals("GERENTE_CREDITO")){
			sDatos = datosGerenteCredito.split(",");
		}
		if(sDatos[0].equals("-1")){
			log.debug("MPM, SingleCatParametros.getDatos, No se encontraron datos para desc: " +descripcion);
		}
		datos = separaInfo(sDatos);
		return datos;
	}
	private static ClaveDescIndex separaInfo(String []valor){
		ClaveDescIndex datos = new ClaveDescIndex();
		if (valor.length>1){
			datos.setClave(Long.parseLong(valor[0]));
			datos.setDescripcion(valor[1]);
			datos.setIndex(Integer.parseInt( valor[2]));	
		}
		return datos;
	}
	private String obtieneValor (String descripcion){
		var = (CatParametros)siafaDao.findUniqueByProperty("descripcion", descripcion, CatParametros.class);
		String valor="";
		if(var != null){
			valor =var.getValor();	
		}
		return valor; 
	}

	public static SingleCatParametros getInstance(){
		if (singleCatParametros ==null ){
			synchronized (SingleCatParametros.class){
				if(singleCatParametros ==null){
					singleCatParametros = new SingleCatParametros(); 
				}
			}
		}
		return singleCatParametros;
	}
	
	public Object readResolve(){
		return getInstance();
	}

	public void setSiafaDao(SiafaDAO siafaDao) {
		this.siafaDao = siafaDao;
	}
	public  String getDatosCoordComercial() {
		return datosCoordComercial;
	}
	public  String getDatosAsesorFMM() {
		return datosAsesorFMM;
	}
	public  String getDatosAsesorExt() {
		return datosAsesorExt;
	}
	public  String getDatosMesaControl() {
		return datosMesaControl;
	}
	public  String getDatosAnalista() {
		return datosAnalista;
	}
	public  String getPerfilesCobranza() {
		return perfilesCobranza;
	}
	public  Long getPerfilCoordComercial() {
		return perfilCoordComercial;
	}
	public  Long getPerfilAsesorFMM() {
		return perfilAsesorFMM;
	}
	public  Long getPerfilAsesorExt() {
		return perfilAsesorExt;
	}
	public  Long getPerfilAnalista() {
		return perfilAnalista;
	}
	public  Long getPerfilMesaControl() {
		return perfilMesaControl;
	}
	public  Long getPerfilCobrador() {
		return perfilCobrador;
	}
	public  Long getPerfilSupervisorCobra() {
		return perfilSupervisorCobra;
	}
	public  Long getPerfilGerenteCobranza() {
		return perfilGerenteCobranza;
	}
	public  Long getPerfilDirectorCredito() {
		return perfilDirectorCredito;
	}
	public  Long getPerfilGerenteCredito() {
		return perfilGerenteCredito;
	}
	public  Long getPerfilDirectorGeneral() {
		return perfilDirectorGeneral;
	}
	public  Long getPerfilVisitador() {
		return perfilVisitador;
	}
	public  String getGrupoCobranza() {
		return grupoCobranza;
	}
	public  String getGrupoAdministrador() {
		return grupoAdministrador;
	}
	public  Long getPerfilAgente() {
		return perfilAgente;
	}
	public  Long getPerfilPrescriptor() {
		return perfilPrescriptor;
	}
	public  Long getPerfilSubagente() {
		return perfilSubagente;
	}
	public  Long getPerfilDirectorComercial() {
		return perfilDirectorComercial;
	}
	public  Long getPerfilCotizador() {
		return perfilCotizador;
	}
	public Long getPerfilTecnicoc() {
		return perfilTecnicoc;
	}
	public static Integer getActivacionVigenciaFechaFirma() {
		return activacionVigenciaFechaFirma;
	}
	public static Integer getFechaFirmaLimiteSuperior() {
		return fechaFirmaLimiteSuperior;
	}
	public static Integer getFechaFirmaLimiteInferior() {
		return fechaFirmaLimiteInferior;
	}
	public static String getPathDirectorioPagoProveedores() {
		return pathDirectorioPagoProveedores;
	}
	
}
