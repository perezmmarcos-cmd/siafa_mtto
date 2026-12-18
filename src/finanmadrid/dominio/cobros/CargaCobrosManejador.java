package finanmadrid.dominio.cobros;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.HibernateSessionFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.procesos.cobros.CobrosBean;
import finanmadrid.beans.procesos.cobros.DomiciliadoBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.forms.procesos.cobros.CargaCobrosForm;
import finanmadrid.persistencia.DAO.CatCausasDevolucionDAO;
import finanmadrid.persistencia.DAO.CobrosDAO;
import finanmadrid.persistencia.DAO.DetCobrosDAO;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.ext.dao.CobrosExtDAO;
import finanmadrid.persistencia.ext.dao.DetCobrosExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.SaldosImpagadosExtDAO;
import finanmadrid.persistencia.ext.dao.SqlCobrosExtDAO;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatCausasDevolucion;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTipoAplicacionCobro;
import finanmadrid.persistencia.pojo.CatTiposCobro;
import finanmadrid.persistencia.pojo.Cobros;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatfTCatTipoPago;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.pojo.SqlDetalle;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosPanel;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosStp;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosStpBncppl;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.BitacoraError;
import hildebrando.framework.util.Fechas;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CargaCobrosManejador extends Manejador implements CargaCobrosService {

	private static Log log = LogFactory.getLog(CargaCobrosManejador.class);	
	
	private transient final SaldosImpagadosExtDAO sidao = new SaldosImpagadosExtDAO();
	private transient final DetCobrosExtDAO detCobrosDAO = new DetCobrosExtDAO();

//	private CatParametrosExtDAO catParametrosExtDAO = new CatParametrosExtDAO();
//	private CatParametros parametro = catParametrosExtDAO.findParam(SiafaConstantes.CANDADO_LAYOUT_BANCOMER_2022);

	private int totalCobrados = 0;
	private int totalNoCobrados = 0;
	
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * finanmadrid.dominio.procesos.cobros.CobrosService#cargar(java.lang.Object
	 * )
	 */
	public void cargar(Object obj) {
		cargaCombos(obj);
		limpia(obj, true);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * finanmadrid.dominio.procesos.cobros.CobrosService#validaGuarda(java.lang
	 * .Object)
	 */
	public void validaGuarda(Object obj) {
		log.debug("Validando cobro cargado...");
		CargaCobrosForm ccobrosForm = (CargaCobrosForm) obj;
		totalCobrados = 0;
		totalNoCobrados = 0;
		if (verificaDatosForma(ccobrosForm)) { 			// validacion sintactica de datos de la forma de entrada
			if (validIncomingFile(ccobrosForm)) {		// Valid size and previous processing of the incoming fileValid size and previous processing of the incoming file				
				ccobrosForm.setNombreArchivo(ccobrosForm.getTheFile().getFileName());
			    saveFileToServer(ccobrosForm);  
			    try {
			    	ccobrosForm.setRegistros( getCobroBeansFromFile( ccobrosForm.getNombreArchivo() , ccobrosForm.getCboBancos(), ccobrosForm.getCboTipoArchivo() ) ) ;
			    } catch (IOException e){
			    	ccobrosForm.setMsg(e.getMessage());
			    } 
							
			    if ( procesaBanco(ccobrosForm) ) { // TODO : debug para ver porque necesita el set de referenciado en este metodo antes del procesamiento de registros
				// if (verificaBanco(obj)) {
			    	//System.out.println( "**** Fechas.vString  --- " + Fechas.vString(ccobrosForm.getMsg()) );
					if (ccobrosForm.getBitacora() != null && ccobrosForm.getBitacora().size() > 0) {
						generaArchivoBitacora(obj);
						ccobrosForm.setMuestraBitacora("S");
						ccobrosForm.setMsg(Parametros.MSJ_BITACORA);
					} else if (!Fechas.vString(ccobrosForm.getMsg())) {
						ccobrosForm.setMuestraBitacora("");
						if (guardarDatos(obj)) {  // metodo que guarda el cobro y detalle cobro en la base de datos
							ccobrosForm.setMsg(Parametros.MSJ_EXITO ); 
									//+ "\n Total contratos procesados : " + String.valueOf(ccobrosForm.getRegistros().size()-2) 
									//+ "\n Total cobrados : " + String.valueOf( totalCobrados )
									//+ "\n Total No Cobrados : " + String.valueOf( totalNoCobrados ) );
							limpia(obj, false);
						} else {
							ccobrosForm.setMsg(Parametros.MSJ_CARGA_BD);
						}
					}
				}
			}
		} else {
			ccobrosForm.setMsg("Antes de Cargar, Verifique que los Datos esten Completos....");
		}
		cargaCombos(obj);
	}

	 
	/**
	 * validacion sintactica de datos de la forma de entrada
	 * 
	 * @param obj Forma de entrada 
	 * @return
	 */
	private boolean verificaDatosForma(CargaCobrosForm ccobrosForm) {		 
		boolean exito = true;

		if (!Parser.isCad(ccobrosForm.getTxtFechaPago()))
			exito = false;
		if (!Parser.isCad(ccobrosForm.getCboBancos()))
			exito = false;
		if ( ccobrosForm.getCboBancos().equals(Parametros.BANAMEX) || ccobrosForm.getCboBancos().equals(Parametros.SCOTIA) ) {
			if (!Parser.isCad(ccobrosForm.getCboTipoArchivo()))
				exito = false;
		}
		if (!Parser.isCad(ccobrosForm.getTheFile().getFileName()))
			exito = false;
		return exito;
	}

	public void limpiar(Object obj) {
		cargaCombos(obj);
		limpia(obj, true);
	}

	public void verificaBancoTipoArchivo(Object obj) {
		CargaCobrosForm cobrosForm = (CargaCobrosForm) obj; // Banames 69 ? y scotia 45
		if (cobrosForm.getCboBancos().equals(Parametros.BANAMEX)  || cobrosForm.getCboBancos().equals(Parametros.SCOTIA)) {
			cobrosForm.setMuestraTipo("S");
		} else {
			cobrosForm.setMuestraTipo("N"); // Aqui cae Todos los demas como bancomer
		}//cobrosForm.setMuestraTipo("S");
		cargaCombos(obj);
		cobrosForm.setMuestraGuardar("");
	}

	private void cargaCombos(Object obj) {
		CatalogosManejador catalogos = new CatalogosManejador();
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		cobros.setLstBancos(catalogos.lstBancosbyPropertyIn("idBanco", obtenIdsBancos()));
		cobros.setLstTipoArchivo(catalogos.lstTipoArchivoIN("idTipoCobro", obtenIdsTipoArchivo()));
		cobros.setLstTipoAplicacion(catalogos.lstTipoAplicacion());
	}

	private List<Long> obtenIdsBancos() {
		String[] idsBancos = Parametros.ID_BANCOS_COBROS.split(",");
		List<Long> bancos = new ArrayList<Long>();
		for (int i = 0; i < idsBancos.length; i++) {
			if(!"83".equals(idsBancos[i]) && !"84".equals(idsBancos[i])){
				bancos.add(new Long(idsBancos[i]));				
			}
		}
		return bancos;
	}

	private List<Long> obtenIdsTipoArchivo() {
		String[] idsBancos = Parametros.ID_TIPOS_ARCHIVOS.split(",");
		List<Long> bancos = new ArrayList<Long>();
		for (int i = 0; i < idsBancos.length; i++) {
			bancos.add(new Long(idsBancos[i]));
		}
		return bancos;
	}

	 
	
	
	private boolean procesaBanco(CargaCobrosForm cForm){
		boolean procesado = false;
		int banco = Integer.parseInt( cForm.getCboBancos() );
		 
		
		switch (banco) {
		case 45:  // ScotiaBank
			if (cForm.getCboTipoArchivo().equals(Parametros.REFERENCIADO)) {
				procesado = validaScotia(cForm);
			} else if (cForm.getCboTipoArchivo().equals(Parametros.DOMICILIADO)) {
				procesado = procesaScotiaDomiciliado(cForm);
			}
			break;
		case 69:
			if (cForm.getCboTipoArchivo().equals(Parametros.REFERENCIADO))
				procesado = validaBanamex(cForm);
			else if (cForm.getCboTipoArchivo().equals(Parametros.DOMICILIADO))
				procesado = validaBanamexDomiciliado(cForm);
			break;
		case 67:
			cForm.setCboTipoArchivo(Parametros.REFERENCIADO); // TODO: el set de este valor no debe estar aca.... 
			CatParametrosExtDAO catParametrosExtDAO = new CatParametrosExtDAO();
			CatParametros parametro = catParametrosExtDAO.findParam(SiafaConstantes.CANDADO_LAYOUT_BANCOMER_2022);
			if("ACTIVO".equals(parametro.getValor())){
				procesado = validaBancomerLayout2022(cForm);
			}else{
				procesado = validaBancomer(cForm);
			}
			break;
		case 65:
			cForm.setCboTipoArchivo(Parametros.REFERENCIADO);
			procesado = validaHSBC(cForm.getRegistros(), cForm.getBitacora(), cForm.getTxtFechaPago(), cForm);
			break;
		case 1:
			cForm.setCboTipoArchivo(Parametros.REFERENCIADO);
			procesado = validaSantander(cForm);
			break;
		case 75://bacopel
			cForm.setCboTipoArchivo(Parametros.REFERENCIADO);
			procesado =	validaSTPReferenciadosBncppl(cForm);
			break;
		case 76://cibanco
			cForm.setCboTipoArchivo(Parametros.DOMICILIADO);
			procesado =validaCecobanDomiciliado(cForm);
			break;
		case 78:// STP
			cForm.setCboTipoArchivo(Parametros.REFERENCIADO);
			procesado =	validaSTPReferenciados(cForm);
			break;
		case 85:// FINSUS
			cForm.setCboTipoArchivo(Parametros.REFERENCIADO);
			procesado =	validaFinsusReferenciados(cForm);
			break;
		case 87:// FINSUS PERSONAL
			cForm.setCboTipoArchivo(Parametros.REFERENCIADO);
			procesado =	validaFinsusReferenciados(cForm);
			break;
		default:
			cForm.setMsg(Parametros.ERROR_BANCO);
			break;
		}
		 
		 

		return procesado;	
	}
	
	public boolean verificaBanco(Object obj) {
		CargaCobrosForm cobrosForm = (CargaCobrosForm) obj;

		if (cobrosForm.getCboBancos().equals(Parametros.SCOTIA)) {
			
			if (cobrosForm.getCboTipoArchivo().equals(Parametros.REFERENCIADO)){							 				 	
				abrirArchivoScotia(obj);  // que hace abrir scotia?
				return validaScotia(obj);
			} else if (cobrosForm.getCboTipoArchivo().equals(Parametros.DOMICILIADO)){  
			//	procesaScotiaDomiciliado(cobrosForm);
				// return validaBanamexDomiciliado(obj); // TODO: Agregar funcionalidad para procesamiento de domiciliado Scotiabank
			}
			
			
		} else if (abrirArchivo(obj)) { // desacoplar funcionalidad de abrir archivo... para que se use en el caso de banco ScotiaBank
			if (cobrosForm.getCboBancos().equals(Parametros.BANAMEX)) {
				if (cobrosForm.getCboTipoArchivo().equals(Parametros.REFERENCIADO))
					return validaBanamex(obj);
				else if (cobrosForm.getCboTipoArchivo().equals(Parametros.DOMICILIADO))
					return validaBanamexDomiciliado(obj);
			} else if (cobrosForm.getCboBancos().equals(Parametros.BANCOMER_INGRESOS)) {
				cobrosForm.setCboTipoArchivo(Parametros.REFERENCIADO);
				CatParametrosExtDAO catParametrosExtDAO = new CatParametrosExtDAO();
				CatParametros parametro = catParametrosExtDAO.findParam(SiafaConstantes.CANDADO_LAYOUT_BANCOMER_2022);
				if("ACTIVO".equals(parametro.getValor())){
					return validaBancomerLayout2022(obj);
				}else{
					return validaBancomer(obj);
				}

			} else if (cobrosForm.getCboBancos().equals(Parametros.HSBC_INGRESOS)) {
				cobrosForm.setCboTipoArchivo(Parametros.REFERENCIADO);
				return validaHSBC(cobrosForm.getRegistros(), cobrosForm.getBitacora(), cobrosForm.getTxtFechaPago(), cobrosForm);
			} else if (cobrosForm.getCboBancos().equals(Parametros.SANTANDER)) {
				cobrosForm.setCboTipoArchivo(Parametros.REFERENCIADO);
				return validaSantander(obj);
			}
		}
		cobrosForm.setMsg(Parametros.ERROR_BANCO);
		return false;
	}

	/** 
	 * Valid size and previous processing of the incoming file
	 * @param ccobrosForm 
	 * @return
	 */
	private boolean validIncomingFile(CargaCobrosForm ccobrosForm) {
		boolean valid = false;
		
		if ( validFileSize(ccobrosForm) && !existeArchivo(ccobrosForm) ){
			valid = true;		
		}		  
		return valid;
	}

	/** 
	 * Valida que el tamaño del archivo no sea 0 k
	 * @param obj
	 * @return
	 */
	private boolean validFileSize(CargaCobrosForm ccobrosForm) {
		boolean archivoValido = true;		 
		Logger.log(Logger.INFO, CobrosManejador.class.getName() 
					+ " obtenArchivo contentType: " + ccobrosForm.getTheFile().getContentType() 
					+ " File Name: " + ccobrosForm.getTheFile().getFileName() 
					+ " File Size: " + ccobrosForm.getTheFile().getFileSize());
		if (ccobrosForm.getTheFile().getFileSize() == 0) {
			ccobrosForm.setMsg(Parametros.MSJ_NULO);
			archivoValido = false;
		}
		
		return archivoValido;
	}

	private void saveFileToServer(CargaCobrosForm ccobrosForm) {
		
		try {

			File ruta = new File(Parametros.PATH_COBROS);
			ruta.mkdir();
			OutputStream bos = new FileOutputStream(Parametros.PATH_COBROS + ccobrosForm.getTheFile().getFileName());
			InputStream stream = ccobrosForm.getTheFile().getInputStream();
			int bytesRead = 0;
			byte[] buffer = new byte[8192];
			try {
				while ((bytesRead = stream.read(buffer, 0, 8192)) != -1) {
					bos.write(buffer, 0, bytesRead);
				}
			} finally {
				bos.close();
				stream.close();
			}
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "guardaArchivo");
			ccobrosForm.setMsg(Parametros.MSJ_ARCHIVO);
		}
	}
	
	
	/**
	 * lee el archivo de respuesta de cobros y obtiene un bean de cobros por cada linea. 
	 * Asignando solo el atributo de cadena archivo. Sin hacer el parser de cada linea.
	 * 
	 * @param fileName
	 * @param banco
	 * @param tipoApp
	 * @return
	 * @throws IOException
	 */
	private List<CobrosBean> getCobroBeansFromFile(String fileName,String banco, String tipoApp) throws IOException {
		List<CobrosBean> beans = new ArrayList<CobrosBean>();
		try {
			FileReader freader = new FileReader(Parametros.PATH_COBROS + fileName);
			BufferedReader breader = new BufferedReader(freader);
			String dato = null;
			CobrosBean cobrosBean = null;
			while ((dato = breader.readLine()) != null) {
				cobrosBean = new CobrosBean();
				if (banco.equals(Parametros.BANCOMER_INGRESOS)) {
					CatParametrosExtDAO catParametrosExtDAO = new CatParametrosExtDAO();
					CatParametros parametro = catParametrosExtDAO.findParam(SiafaConstantes.CANDADO_LAYOUT_BANCOMER_2022);
					if("ACTIVO".equals(parametro.getValor())){
						cobrosBean.setCadenaArchivo(getCobrosBeansBancomerLayout2022(dato));
					}else{
						cobrosBean.setCadenaArchivo(getCobrosBeansBancomer(dato));
					}
				} else if (banco.equals(Parametros.SCOTIA) && tipoApp.equals(Parametros.REFERENCIADO)) {
					if (dato.indexOf("+") > 0) {						
						cobrosBean.setCadenaArchivo(dato);
					}
				}else if(banco.equals(Parametros.SANTANDER)){
					cobrosBean.setCadenaArchivo(getCobrosSantanderLayout2022(dato));
					if("".equals(cobrosBean.getCadenaArchivo())){
						System.out.println("ERROR: No se pudo leer del layout Santander el registro=>"+dato );
					}
				} else {					
					cobrosBean.setCadenaArchivo(dato);
				}
				if ( cobrosBean.getCadenaArchivo()!= null && !cobrosBean.getCadenaArchivo().equals("") ){
					beans.add(cobrosBean);
				}				
				cobrosBean = null;
			}
			freader.close();
			breader.close();
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "abrirArchivo");
			throw new IOException(Parametros.MSJ_ARCHIVO);
		}
		return beans;
	}
	
	private String getCobrosBeansBancomer(String fileLine){	 
		StringBuffer sb = new StringBuffer();
		if(fileLine.length()==141) {
			sb.append(fileLine.substring(122,124));	// Fecha DIA
			sb.append(fileLine.substring(119,121)); // Fecha MES
			sb.append(fileLine.substring(116,118)); // Fecha ANO
			sb.append(" ");	// Separador
			sb.append("3");	// Numero Desconocido
			sb.append(" ");	// Separador
			sb.append(fileLine.substring(108, 114));	// 6 Numeros Desconocidos GUIA CIE
			sb.append(" ");	// Separador
			sb.append(fileLine.substring(7,27));	// 20 Numeros de Cuenta
			sb.append(" ");	// Separador
			sb.append(" ");	// Separador
			sb.append(fileLine.substring(138,141));	// 3 Tipo de Pago
			sb.append(" ");	// Separador
			sb.append( fileLine.substring(89,105).replaceFirst ("^0*", ""));	// Quitando Ceros a la Izquierda			
			sb.append(" ");	// Separador
			
		}
		return sb.toString();
	}
	
	private String getCobrosBeansBancomerLayout2022(String fileLine){	 
		StringBuffer sb = new StringBuffer();
		if(fileLine.length() == 80){
			if("22".equals(fileLine.substring(0,2))){
				if(!Parser.contieneSoloLetras(fileLine.substring(60,74))){// VALIDA QUE EL SEGMENTO DE REFERENCIA NO TENGA LETRAS
					System.out.println(fileLine);
					sb.append(fileLine.substring(20,22)); // Fecha DIA fecha_valor
					sb.append(fileLine.substring(18,20)); // Fecha MES fecha_valor
					sb.append(fileLine.substring(16,18)); // Fecha ANO fecha_valor
					sb.append(" ");	// Separador
					sb.append("3");	// Numero Desconocido SE MANTIENE COMO EL ANTERIOR LAYOUT
					sb.append(" ");	// Separador
					sb.append("999999");	// 6 Numeros Desconocidos GUIA CIE, SE MANTIENE COMO EL ANTERIOR LAYOUT
					sb.append(" ");	// Separador
					sb.append("000000"+fileLine.substring(60,74));	// 20 Numeros de Cuenta
					sb.append(" ");	// Separador
					sb.append(" ");	// Separador
					sb.append(fileLine.substring(24,27));	// 3 Tipo de Pago
					sb.append(" ");	// Separador
					
					String monto = fileLine.substring(28,42);
					monto = Parser.lpad(monto, '0', 14);
					sb.append(monto);		
					sb.append(" ");	// Separador
					if("".equals(fileLine.substring(42,52).trim())){
						sb.append("0000000000");
					}else{
						String montoEfectivo = fileLine.substring(42,52).trim();
						montoEfectivo = Parser.lpad(montoEfectivo, '0', 10);
						sb.append(montoEfectivo);
					} 

//					sb.append(fileLine.substring(28,42).replaceFirst ("^0*", ""));	// Quitando Ceros a la Izquierda		
//					sb.append("   ");	// Separador
//					if("".equals(fileLine.substring(42,48).trim())){
//						sb.append("000000");
//					}else{
//						sb.append(fileLine.substring(42,48).replaceFirst ("^0*", ""));	// Quitando Ceros a la Izquierda	52	
//					} 
					
					sb.append(" ");	// Separador
					System.out.println(sb);
			}
			}
		}
		return sb.toString();
	}
	
	private String getCobrosSantanderLayout2022(String fileLine){	 
		StringBuffer sb = new StringBuffer();
		//if(fileLine.length() == 401){
			if("+".equals(fileLine.substring(72,73))){
				if(!Parser.contieneSoloLetras(fileLine.substring(109,149))){// VALIDA QUE EL SEGMENTO DE REFERENCIA NO TENGA LETRAS
					System.out.println(fileLine);
					sb.append(fileLine.substring(16,18)); // Fecha DIA fecha_valor
					sb.append("/");
					sb.append(fileLine.substring(18,20)); // Fecha MES fecha_valor
					sb.append("/");
					sb.append(fileLine.substring(22,24)); // Fecha ANO fecha_valor
					sb.append(" ");	// Separador
					sb.append("3");	// Numero Desconocido SE MANTIENE COMO EL ANTERIOR LAYOUT
					sb.append(" ");	// Separador
					sb.append("999999");	// 6 Numeros Desconocidos GUIA CIE, SE MANTIENE COMO EL ANTERIOR LAYOUT
					sb.append(" ");	// Separador
					
					String contrato = fileLine.substring(109,149);
					contrato = contrato.trim();
					if(contrato.length() < 14){
						contrato = Parser.lpad(contrato, '0', 14);
						contrato = contrato.substring (contrato.length()-14,contrato.length());
					}else{
						contrato = contrato.substring (contrato.length()-14,contrato.length());
					}
					
					sb.append(contrato);	// 14 Numeros de Cuenta
					sb.append(" ");	// Separador
					
					sb.append(fileLine.substring(32,72));	// 40 Tipo de Pago
					sb.append(" ");	// Separador
			
					String monto = fileLine.substring(73,87);
					//monto = Parser.lpad(monto, '0', 14);
					sb.append(monto);		
					sb.append(" ");	// Separador
					System.out.println(sb);
			}
		}
		return sb.toString();
	}
	
	/**
	 * Metodo para leer el Archivo 
	 * @param obj CargaCobrosForm
	 * @return boolean
	 * @author gerflore
	 * @since 02/08/2012
	 */
	private boolean abrirArchivo(Object obj) {
		boolean archivoValido = true;
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		List<CobrosBean> registrosArray = new ArrayList<CobrosBean>();
		try {
			FileReader freader = new FileReader(Parametros.PATH_COBROS + cobros.getNombreArchivo());
			BufferedReader breader = new BufferedReader(freader);
			String dato = null;
			while ((dato = breader.readLine()) != null) {
				/*
				 * Modificacion para cambiar el layout de Bancomer
				 * @since 02/08/2012
				 * @author gerflore
				 */
				if (cobros.getCboBancos().equals(Parametros.BANCOMER_INGRESOS))  // Para el caso de Bancomer
				{
					StringBuffer sb = new StringBuffer();
					if(dato.length()==141)
					{
						sb.append(dato.substring(122,124));	// Fecha DIA
						sb.append(dato.substring(119,121)); // Fecha MES
						sb.append(dato.substring(116,118)); // Fecha ANO
						sb.append(" ");	// Separador
						sb.append("3");	// Numero Desconocido
						sb.append(" ");	// Separador
						sb.append(dato.substring(108, 114));	// 6 Numeros Desconocidos GUIA CIE
						sb.append(" ");	// Separador
						sb.append(dato.substring(7,27));	// 20 Numeros de Cuenta
						sb.append(" ");	// Separador
						sb.append(" ");	// Separador
						
						sb.append( dato.substring(89,105).replaceFirst ("^0*", ""));	// Quitando Ceros a la Izquierda
						
						sb.append(" ");	// Separador
						CobrosBean cobrosBean = new CobrosBean();
//						cobrosBean.setCadenaArchivo(dato);   // 30/07/2012
						cobrosBean.setCadenaArchivo(sb.toString()); // 30/07/2012
						registrosArray.add(cobrosBean);
					}
				}// Fin Caso Bancomer
				else{
					CobrosBean cobrosBean = new CobrosBean();
					cobrosBean.setCadenaArchivo(dato);
					registrosArray.add(cobrosBean);
				} // Fin otros casos
			}
			freader.close();
			breader.close();
			cobros.setRegistros(registrosArray);
			return archivoValido;
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "abrirArchivo");
			cobros.setMsg(Parametros.MSJ_ARCHIVO);
			return false;
		}
	}

	private boolean abrirArchivoScotia(Object obj/* , int acomodar */) {
		boolean archivoValido = true;
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		List<CobrosBean> registrosArray = new ArrayList<CobrosBean>();
		try {
			FileReader freader = new FileReader(Parametros.PATH_COBROS + cobros.getNombreArchivo());
			BufferedReader breader = new BufferedReader(freader);
			String dato = null;
			while ((dato = breader.readLine()) != null) {
				CobrosBean cobrosBean = new CobrosBean();
				/*
				 * if(acomodar ==1 )
				 * cobrosBean.setCadenaArchivo(dato.concat("_")
				 * .replaceAll(" ","_"
				 * ).replaceAll("\n","_").replaceAll("_000000000000000_"
				 * ,"\n").replaceAll("_"," ")); else
				 * cobrosBean.setCadenaArchivo(dato.concat("_"));
				 */
				if (dato.indexOf("+") > 0) {
					cobrosBean.setCadenaArchivo(dato);
					registrosArray.add(cobrosBean);
				}

			}
			freader.close();
			breader.close();
			cobros.setRegistros(registrosArray);
			return archivoValido;
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "abrirArchivoScotia");
			cobros.setMsg(Parametros.MSJ_ARCHIVO);
			return false;
		}
	}


	private boolean validaBanamex(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		BitacoraError bit = new BitacoraError();
		List<BitacoraError> bitacora = new ArrayList<BitacoraError>();

		try {
			String fechaPantalla = cobros.getTxtFechaPago().substring(0, 6) + cobros.getTxtFechaPago().substring(8, 10);

			// Verifica Encabezado
			if (((CobrosBean) cobros.getRegistros().get(0)).getCadenaArchivo().charAt(0) == '0') {
				((CobrosBean) cobros.getRegistros().get(0)).setFechaPago(((CobrosBean) cobros.getRegistros().get(0)).getCadenaArchivo().substring(2, 4) + "/" + ((CobrosBean) cobros.getRegistros().get(0)).getCadenaArchivo().substring(4, 6) + "/"
						+ ((CobrosBean) cobros.getRegistros().get(0)).getCadenaArchivo().substring(6, 8));
				if (!((CobrosBean) cobros.getRegistros().get(0)).getFechaPago().equals(fechaPantalla)) {
					bit = new BitacoraError();
					bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.FECHA);
					bitacora.add(bit);
				}
			} else {
				bit = new BitacoraError();
				bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.SIN_ENCABEZADO);
				bitacora.add(bit);
			}

			// Verifica Detalle
			for (int i = 1; i < cobros.getRegistros().size() - 1; i++) {

				if (((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().charAt(0) == '1') {

					// Valida la fecha del registro
					((CobrosBean) cobros.getRegistros().get(i)).setFechaPago(((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(5, 7) + "/" + ((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(3, 5) + "/"
							+ ((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(1, 3));
					if (!((CobrosBean) cobros.getRegistros().get(i)).getFechaPago().equals(fechaPantalla)) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.FECHA);
						bitacora.add(bit);
					}

					// Valida el importe del pago
					try {
						((CobrosBean) cobros.getRegistros().get(i)).setImpPago(new Double(((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(8, 22)) / 100);
						((CobrosBean) cobros.getRegistros().get(i)).setCobrado(true);
					} catch (Exception e) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IMPORTE);
						bitacora.add(bit);
					}

					// Valida Referencia
					((CobrosBean) cobros.getRegistros().get(i)).setReferencia(((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(47, 61));
					
					//Verifica Tipo de Pago
					String tipoPago = cobros.getRegistros().get(i).getCadenaArchivo().substring(109, 111);
					if(tipoPago.equals(SiafaConstantes.BANAMEX_EFECTIVO_1) || tipoPago.equals(SiafaConstantes.BANAMEX_EFECTIVO_2)){
						cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.EFECTIVO.toString());
					}else if(tipoPago.equals(SiafaConstantes.BANAMEX_CHEQUE_1) || tipoPago.equals(SiafaConstantes.BANAMEX_CHEQUE_2) || tipoPago.equals(SiafaConstantes.BANAMEX_CHEQUE_3) || tipoPago.equals(SiafaConstantes.BANAMEX_CHEQUE_4) || tipoPago.equals(SiafaConstantes.BANAMEX_CHEQUE_5) || tipoPago.equals(SiafaConstantes.BANAMEX_CHEQUE_6)){ 
						cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.CHEQUE.toString());
					}else if(tipoPago.equals(SiafaConstantes.BANAMEX_TRANSFERENCIA_1) || tipoPago.equals(SiafaConstantes.BANAMEX_TRANSFERENCIA_2) || tipoPago.equals(SiafaConstantes.BANAMEX_TRANSFERENCIA_3) || tipoPago.equals(SiafaConstantes.BANAMEX_TRANSFERENCIA_4) || tipoPago.equals(SiafaConstantes.BANAMEX_TRANSFERENCIA_5) || tipoPago.equals(SiafaConstantes.BANAMEX_TRANSFERENCIA_6)){
						cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.TRANSFERENCIA.toString());
					}else{
						cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.SINESPECIFICAR.toString());
					}
					
				} else {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IDENTIFICADOR);
					bitacora.add(bit);
				}
				
			}

			// Verifica Sumario
			if (((CobrosBean) cobros.getRegistros().get(cobros.getRegistros().size() - 1)).getCadenaArchivo().charAt(0) == '9') {
				Long numRegistros = new Long("0");
				;
				try {
					numRegistros = new Long(((CobrosBean) cobros.getRegistros().get(cobros.getRegistros().size() - 1)).getCadenaArchivo().substring(2, 11));
				} catch (Exception e) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(cobros.getRegistros().size() + 1), Parametros.TIPO_SUMARIO, Parametros.FORMATO_TOTAL_REGISTROS);
					bitacora.add(bit);
				}

				if (numRegistros != cobros.getRegistros().size() - 2) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(cobros.getRegistros().size() + 1), Parametros.TIPO_SUMARIO, Parametros.TOTAL_REGISTROS);
					bitacora.add(bit);
				}
			} else {
				bit = new BitacoraError();
				bit.setAll(String.valueOf(cobros.getRegistros().size() + 1), Parametros.TIPO_ENCABEZADO, Parametros.SIN_SUMARIO);
				bitacora.add(bit);
			}
			
			cobros.setBitacora(bitacora);
			return true;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "validaBanamex");
			cobros.setMsg(Parametros.ERROR_FORMATO);
			return false;
		}

	}

	private boolean validaBancomer(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		BitacoraError bit = new BitacoraError();
		List<BitacoraError> bitacora = new ArrayList<BitacoraError>();

		try {
			String fechaPantalla = cobros.getTxtFechaPago().substring(0, 6) + cobros.getTxtFechaPago().substring(8, 10);

			// Verifica Detalle
			for (int i = 0; i < cobros.getRegistros().size(); i++) {

				// Valida la fecha del registro
				((CobrosBean) cobros.getRegistros().get(i)).setFechaPago(((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(0, 2) + "/" + ((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(2, 4) + "/"
						+ ((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(4, 6));
				if (!((CobrosBean) cobros.getRegistros().get(i)).getFechaPago().equals(fechaPantalla)) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.FECHA);
					bitacora.add(bit);
				}

				// Valida el importe del pago
				int ini = 0;
				for (int j = ((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().trim().length() - 1; j > 0; j--) {
					if (((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().charAt(j) == ' ') {
						ini = j + 1;
						break;
					}
				}

				try {
					((CobrosBean) cobros.getRegistros().get(i)).setImpPago(new Double(((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(ini, ((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().length() - 1).replace(",", "")));
					((CobrosBean) cobros.getRegistros().get(i)).setCobrado(true);
				} catch (Exception e) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IMPORTE);
					bitacora.add(bit);
				}

				// Valida Referencia
				((CobrosBean) cobros.getRegistros().get(i)).setReferencia(((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(22, 36));
				
				//Valida Formato de Pago
				String tipoPago = cobros.getRegistros().get(i).getCadenaArchivo().substring(38, 41);
				if(tipoPago.equals(SiafaConstantes.BBVA_EFECTIVO)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.EFECTIVO.toString());
				}else if(tipoPago.equals(SiafaConstantes.BBVA_CHEQUE_1) || tipoPago.equals(SiafaConstantes.BBVA_CHEQUE_2)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.CHEQUE.toString());
				}else if(tipoPago.equals(SiafaConstantes.BBVA_TRANSFERENCIA)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.TRANSFERENCIA.toString());
				}else{
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.SINESPECIFICAR.toString());
				}
				
			}
			cobros.setBitacora(bitacora);
			return true;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "validaBancomer");			
			cobros.setMsg(Parametros.ERROR_FORMATO);
			return false;
		}
	}
	
	
	private boolean validaBancomerLayout2022(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		BitacoraError bit = new BitacoraError();
		List<BitacoraError> bitacora = new ArrayList<BitacoraError>();

		try {
			String fechaPantalla = cobros.getTxtFechaPago().substring(0, 6) + cobros.getTxtFechaPago().substring(8, 10);

			// Verifica Detalle
			for (int i = 0; i < cobros.getRegistros().size(); i++) {

				System.out.println(cobros.getRegistros().get(i).getCadenaArchivo()+"");
				// Valida la fecha del registro
				((CobrosBean) cobros.getRegistros().get(i)).setFechaPago(((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(0, 2) + "/" + ((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(2, 4) + "/"
						+ ((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(4, 6));
				if (!((CobrosBean) cobros.getRegistros().get(i)).getFechaPago().equals(fechaPantalla)) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.FECHA);
					bitacora.add(bit);
				}
				
				String montoSiafa = ((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(42, 56).replaceFirst ("^0*", "");
				String montoSiafaDecimales = "";
				if(montoSiafa.length()== 1){
					montoSiafaDecimales = "0"+montoSiafa;
				}else{
					montoSiafaDecimales = montoSiafa.substring(montoSiafa.length()-2,montoSiafa.length());
				}
				
				String montoSiafaEntero = "";
				if(montoSiafa.length()== 1){
					montoSiafaEntero = "0";
				}else{
					montoSiafaEntero = montoSiafa.substring(0,montoSiafa.length()-2);
				}
				
				
				
				montoSiafa = montoSiafaEntero+"."+montoSiafaDecimales;
				//montoSiafa = montoSiafa.replace(",", "");
				try {
					((CobrosBean) cobros.getRegistros().get(i)).setImpPago(new Double(montoSiafa));
					((CobrosBean) cobros.getRegistros().get(i)).setCobrado(true);
				} catch (Exception e) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IMPORTE);
					bitacora.add(bit);
				}
				
				String montoEfectivo = ((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(57, 67).replaceFirst ("^0*", "");
				//montoEfectivo = montoEfectivo.replace(",", "");
				if("".equals(montoEfectivo)){
					montoEfectivo = "0";
				}else{
					String montoEfectivoDecimales = montoEfectivo.substring(montoEfectivo.length()-2, montoEfectivo.length());
					String montoEfectivoEntero = montoEfectivo.substring(0, montoEfectivo.length()-2);
					montoEfectivo =montoEfectivoEntero+"."+montoEfectivoDecimales;
				}
				try {
					((CobrosBean) cobros.getRegistros().get(i)).setImpPagoEfectivo(new Double(montoEfectivo));
				} catch (Exception e) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IMPORTE_EFECTIVO);
					bitacora.add(bit);
				}
				
				
				// Valida Referencia
				((CobrosBean) cobros.getRegistros().get(i)).setReferencia(((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(22, 36));
				
				//Valida Formato de Pago
				String tipoPago = cobros.getRegistros().get(i).getCadenaArchivo().substring(38, 41);
				if(tipoPago.equals(SiafaConstantes.BBVA_EFECTIVO_ELECTRONICO_Y01)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.EFECTIVO_ELECTRONICO.toString());
				}else if(tipoPago.equals(SiafaConstantes.BBVA_CHEQUE_DE_COBRO_Y02) || tipoPago.equals(SiafaConstantes.BBVA_CHEQUE_2)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.CHEQUE_DE_COBRO.toString());
				}else if(tipoPago.equals(SiafaConstantes.BBVA_CHEQUE_EN_FIRME_Y03)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.CHEQUE_EN_FIRME.toString());
				}else if(tipoPago.equals(SiafaConstantes.BBVA_CON_CHEQUE_REMESA_Y04)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.CON_CHEQUE_REMESA.toString());
				}else if(tipoPago.equals(SiafaConstantes.BBVA_CHEQUE_BBVA_Y05)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.CHEQUE_BBVA.toString());
				}else if(tipoPago.equals(SiafaConstantes.BBVA_CONVENIO_TN_Y06)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.CONVENIO_TN.toString());
				}else if(tipoPago.equals(SiafaConstantes.BBVA_CON_COMPRAVENTA_Y07)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.CON_COMPRAVENTA.toString());
				}else if(tipoPago.equals(SiafaConstantes.BBVA_EFECTIVO_SUCURSAL_Y15)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.EFECTIVO_SUCURSAL.toString());
				}else if(tipoPago.equals(SiafaConstantes.BBVA_INTERBANCARIO_Y16)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.INTERBANCARIO_CLABE.toString());
				}else if(tipoPago.equals(SiafaConstantes.BBVA_TARJETA_DE_CREDITO_Y17)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.TARJETA_DE_CREDITO.toString());
				}else{
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.SINESPECIFICAR.toString());
				}
				
			}
			cobros.setBitacora(bitacora);
			return true;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "validaBancomerLayout2022");			
			cobros.setMsg(Parametros.ERROR_FORMATO);
			return false;
		}
	}

	public boolean validaHSBC(List<CobrosBean> registros, List<BitacoraError> bitacora, String fechaPago, CargaCobrosForm cargaCobrosForm) {
		try {
			// Verifica Encabezado
			if (registros.get(0) == null || Str.esVacio(registros.get(0).getCadenaArchivo()) || !registros.get(0).getCadenaArchivo().startsWith("FECHA")) {				
				bitacora.add(new BitacoraError("1", Parametros.TIPO_ENCABEZADO, Parametros.SIN_ENCABEZADO));
			} else {
				registros.remove(0);
			}

			// Verifica Detalle
			int i = 2;
			for (CobrosBean registro : registros) {
				try {
					if (registro.getCadenaArchivo().length() == 121 ) {
						
						//Valida fecha
						String strFecha = registro.getCadenaArchivo().substring(0, 10);
						if (Str.esVacio(strFecha) || !strFecha.equals(cargaCobrosForm.getTxtFechaPago())) {
							bitacora.add(new BitacoraError(String.valueOf(i), Parametros.TIPO_DETALLE, Parametros.FECHA));
						} else {
							registro.setFechaPago(strFecha);	
						}
	
						//Valida Referencia
						String referencia = registro.getCadenaArchivo().substring(10, 24);
						if (Str.esVacio(strFecha)){
							bitacora.add(new BitacoraError(String.valueOf(i), Parametros.TIPO_DETALLE, Parametros.REFERENCIA));
						} else {
							registro.setReferencia(referencia);	
						}
						
						
						//Valida Abono
						try {
							String abono1 = registro.getCadenaArchivo().substring(50, 61);
							String abono2 = registro.getCadenaArchivo().substring(61, 64);
							registro.setImpPago(Double.parseDouble(abono1+"."+abono2));
							registro.setCobrado(true);
						} catch (Exception e) {
							bitacora.add(new BitacoraError(String.valueOf(i), Parametros.TIPO_DETALLE, Parametros.IMPORTE));
						}
						
						//Valida Saldo
//						String saldo = registro.getCadenaArchivo().substring(64, 76);
						
						//Valida Descripcion
//						String descripcion = registro.getCadenaArchivo().substring(76, 116);
						
						//Valida Causa de Devolucion
						String cveCausa = registro.getCadenaArchivo().substring(116, 118);
						registro.setCveCausa(cveCausa);
						
						//Valida Banco Origen
						String bancoOrigen = registro.getCadenaArchivo().substring(118, 121);
						registro.setBanco(bancoOrigen);
					} else {
						bitacora.add(new BitacoraError(String.valueOf(i), Parametros.TIPO_SUMARIO, "Error en la longitud de la linea"));
					}
					
				
				} catch (Exception e) {
					bitacora.add(new BitacoraError(String.valueOf(i), Parametros.TIPO_SUMARIO, "Error General"));
				}
				i++;
			}
			return true;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "validaHSBC");
			cargaCobrosForm.setMsg(Parametros.ERROR_FORMATO);
			return false;
		}

	}
 

	private boolean validaSantander(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		BitacoraError bit = new BitacoraError();
		List<BitacoraError> bitacora = new ArrayList<BitacoraError>();
		try {
			String fechaPantalla = cobros.getTxtFechaPago().substring(0, 6) + cobros.getTxtFechaPago().substring(8, 10);

			// Verifica Detalle
			for (int i = 0; i < cobros.getRegistros().size(); i++) {

				// Valida la fecha del registro
				cobros.getRegistros().get(i).setFechaPago(cobros.getRegistros().get(i).getCadenaArchivo().substring(0, 8));
				if (!cobros.getRegistros().get(i).getFechaPago().equals(fechaPantalla)) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.FECHA);
					bitacora.add(bit);
				}

				// Valida el importe del pago
				try {
					String montoSiafa = ((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(74, 88).replaceFirst ("^0*", "");
					String montoSiafaDecimales = "";
					
					if(montoSiafa.length()== 1){
						montoSiafaDecimales = "0"+montoSiafa;
					}else{
						montoSiafaDecimales = montoSiafa.substring(montoSiafa.length()-2,montoSiafa.length());
					}
					
					String montoSiafaEntero = "";
					if(montoSiafa.length()== 1){
						montoSiafaEntero = "0";
					}else{
						montoSiafaEntero = montoSiafa.substring(0,montoSiafa.length()-2);
					}
					
					
					montoSiafa = montoSiafaEntero+"."+montoSiafaDecimales;
					//montoSiafa = montoSiafa.replace(",", "");
					cobros.getRegistros().get(i).setImpPago(new Double(montoSiafa));
					cobros.getRegistros().get(i).setCobrado(true);
				} catch (Exception e) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IMPORTE);
					bitacora.add(bit);
				}

				// Valida Referencia
				cobros.getRegistros().get(i).setReferencia(cobros.getRegistros().get(i).getCadenaArchivo().substring(18, 32));
				
				//Valida Tipo de Pago MACA 19/05/2016
				String tipoPago = cobros.getRegistros().get(i).getCadenaArchivo().substring(33, 74);
				tipoPago = tipoPago.trim();
				if(tipoPago.equals(SiafaConstantes.SANTANDER_EFECTIVO_1) || tipoPago.equals(SiafaConstantes.SANTANDER_EFECTIVO_2)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.EFECTIVO.toString());
				}else if(tipoPago.equals(SiafaConstantes.SANTANDER_CHEQUE_1) || tipoPago.equals(SiafaConstantes.SANTANDER_CHEQUE_2)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.CHEQUE.toString());
				}else if(tipoPago.equals(SiafaConstantes.SANTANDER_TRANSFERENCIA) || tipoPago.equals(SiafaConstantes.SANTANDER_TRANSFERENCIA_RAP)){
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.TRANSFERENCIA.toString());
				}else{
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.SINESPECIFICAR.toString());
				}
				//cobros.getRegistros().get(i).setTipoDePago(cobros.getRegistros().get(i).getCadenaArchivo().substring(20, 34));

			}
			cobros.setBitacora(bitacora);
			return true;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, CobrosManejador.class.getName() + " Error:validaSantander" + e.getMessage());
			cobros.setMsg(Parametros.ERROR_FORMATO);
			return false;
		}

	}

	private boolean validaScotia(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		BitacoraError bit = new BitacoraError();
		List<BitacoraError> bitacora = new ArrayList<BitacoraError>();
		try {
			// Verifica Detalle
			int i = 0;
			int cont = 0;
			for (CobrosBean cobro : cobros.getRegistros()/*
														 * int i = 0; i <
														 * cobros.
														 * getRegistros().
														 * size()-1; i++
														 */) {
				int ini = cobro.getCadenaArchivo().indexOf("+");

				// Valida la fecha del registro
				int iniFecha = ini - 31;
				cobro.setFechaPago(cobro.getCadenaArchivo().substring(iniFecha + 6, iniFecha + 8) + "/" + cobro.getCadenaArchivo().substring(iniFecha + 4, iniFecha + 6) + "/" + cobro.getCadenaArchivo().substring(iniFecha, iniFecha + 4));

				if (!cobro.getFechaPago().equals(cobros.getTxtFechaPago())) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.FECHA);
					bitacora.add(bit);
				}

				// Valida el importe del pago
				try {
					cobro.setImpPago(new Double(cobro.getCadenaArchivo().substring(ini - 14, ini)) / 100);
					cobro.setCobrado(true);
				} catch (Exception e) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i++), Parametros.TIPO_DETALLE, Parametros.IMPORTE);
					bitacora.add(bit);
				}

				// Valida Referencia
				cobro.setReferencia(cobro.getCadenaArchivo().substring(ini - 99, ini - 85));
				
				// Valida Tipo de Pago
				String tipoPago = cobro.getCadenaArchivo().substring(ini + 45, ini + 48);
				if("001".equals(tipoPago)){
					cobros.getRegistros().get(cont).setTipoDePago(SiafaConstantes.EFECTIVO.toString());
				}else if("002".equals(tipoPago)){
					cobros.getRegistros().get(cont).setTipoDePago(SiafaConstantes.CHEQUE.toString());
				}else if("003".equals(tipoPago)){
						cobros.getRegistros().get(cont).setTipoDePago(SiafaConstantes.TRANSFERENCIA.toString());
				}else{
					cobros.getRegistros().get(cont).setTipoDePago(SiafaConstantes.SINESPECIFICAR.toString());
				}
					/*else if(tipoPago.equals(SiafaConstantes.SCOTIABANK_TRANSFERENCIA)){
				}
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.TRANSFERENCIA.toString());
				}*/
				cont++;

			}
			cobros.setBitacora(bitacora);
			return true;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "validaScotia");
			cobros.setMsg(Parametros.ERROR_FORMATO);
			return false;
		}

	}
	
	
	
	private List<BitacoraError> validaEncabezado(CargaCobrosForm cform){		
		List<BitacoraError> errorLog = new ArrayList<BitacoraError>();		
		BitacoraError bit = new BitacoraError();
		CobrosBean cbean = cform.getRegistros().get(0);	
				 		
		if (cbean.getCadenaArchivo().substring(0, 2).equals("01")) {
			// verifica Fecha
		 			
		    cbean.setFechaPago( getFechaPosicion(cbean.getCadenaArchivo(), 24 ));  
			
			if (!cbean.getFechaPago().equals(cform.getTxtFechaPago())) { // TODO: verificar es la asignacion... es la fecha que se captura en la forma ?
				bit = new BitacoraError();
				bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.FECHA);
				errorLog.add(bit);
			}
			// verifica sentido de archivo -- para Scotiabank, de acuerdo a la especificacion el valor siempre será E
			if (!cbean.getCadenaArchivo().substring(14, 15).equals("E")) {
				bit = new BitacoraError();
				bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.SENTIDO);
				errorLog.add(bit);
			}
		} else {
			bit = new BitacoraError();
			bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.SIN_ENCABEZADO);
			errorLog.add(bit);
		}					
		return errorLog;
	}
	
	private List<BitacoraError> validaDetalle(CargaCobrosForm cform){		
		List<BitacoraError> errorLog = new ArrayList<BitacoraError>();		
		BitacoraError bit = new BitacoraError();
		CobrosBean cbean = null;
		//System.out.println("Total recs " + cform.getRegistros().size());
		for (int i = 1; i < cform.getRegistros().size() - 1; i++) {
			cbean = cform.getRegistros().get(i);
			if (cbean.getCadenaArchivo().substring(0, 2).equals("02")) {

				// Valida fecha de liquidacion sea igual a la fecha de presnetacion y esta se aigual a la fecha capturada en al forma.				
			    
				// la fecha se pago del bean ya se asigno en la validacion de encabezado... validar para quitar esta asignacion
				
				//System.out.println(cbean.getFechaPago() + " igual a -> " + getFechaPosicion(cbean.getCadenaArchivo(), 29 ) );
				
				cbean.setFechaPago(getFechaPosicion(cbean.getCadenaArchivo(), 29 )); // TODO : otra vez asigna fecha de pago? pero ahora es Fecha de Liquidación
				
				
				
				if (!cbean.getFechaPago().equals(cform.getTxtFechaPago())) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.FECHA);
					errorLog.add(bit);
				}

				// Valida el importe del pago
				try {
					cbean.setImpPago(new Double(cbean.getCadenaArchivo().substring(13, 28)) / 100);
				} catch (Exception e) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IMPORTE);
					errorLog.add(bit);
				}

				// Valida Referencia
				cbean.setReferencia(cbean.getCadenaArchivo().substring(135, 175).trim()); // referencia de 40 posiciones

				// Valida si fue Cobrado
				if (!cbean.getCadenaArchivo().substring(277, 279).equals("00")) { // motivo de devolucion
					cbean.setCveBanco(cbean.getCadenaArchivo().substring(70, 73));  // Banco receptor del cliente
					cbean.setCveCausa(cbean.getCadenaArchivo().substring(277, 279)); // Motivo devolucion
					cbean.setCobrado(false);  // TODO: revisar que este bean se actualice por referencia en cform
					//cform.getRegistros().set(i, cbean);
					totalNoCobrados++;
					Logger.log(Logger.INFO, CobrosManejador.class.getName() + "NC : " + i + " "+ totalNoCobrados);
				} else {
					cbean.setCobrado(true);
					totalCobrados++;
					Logger.log(Logger.INFO, CobrosManejador.class.getName() +"C : " + i + " "+ totalCobrados);
				}
				
				//Valida Forma de Pago
				cbean.setTipoDePago(SiafaConstantes.DOMICILIADO.toString());
				
			} else {
				bit = new BitacoraError();
				bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IDENTIFICADOR);
				errorLog.add(bit);
			}
		}  // end for
		
		
		return errorLog;
	}
	
	/**
	 * Valida que exista la ultima linea de sumario y que incluya el numero correcto de total de registros.
	 * @param cform
	 * @return
	 */
	private List<BitacoraError> validaSumario(CargaCobrosForm cform){		
		List<BitacoraError> errorLog = new ArrayList<BitacoraError>();		
		BitacoraError bit = new BitacoraError();
		CobrosBean cbean = cform.getRegistros().get(cform.getRegistros().size() - 1);
		
		if (cbean.getCadenaArchivo().substring(0, 2).equals("09")) {
			Long numRegistros = new Long("0");			
			try {
				numRegistros = new Long(cbean.getCadenaArchivo().substring(18, 25));
			} catch (Exception e) {
				bit = new BitacoraError();
				bit.setAll(String.valueOf(cform.getRegistros().size() + 1), Parametros.TIPO_SUMARIO, Parametros.FORMATO_TOTAL_REGISTROS);
				errorLog.add(bit);
			}
			if (numRegistros != cform.getRegistros().size() - 2) {
				bit = new BitacoraError();
				bit.setAll(String.valueOf(cform.getRegistros().size() + 1), Parametros.TIPO_SUMARIO, Parametros.TOTAL_REGISTROS);
				errorLog.add(bit);
			}
		} else {
			bit = new BitacoraError();
			bit.setAll(String.valueOf(cform.getRegistros().size() + 1), Parametros.TIPO_ENCABEZADO, Parametros.SIN_SUMARIO);
			errorLog.add(bit);
		}	
		return errorLog;
	}

	private boolean procesaScotiaDomiciliado(CargaCobrosForm cform ){
		boolean procesado = false;		 	
		List<BitacoraError> bitacora = new ArrayList<BitacoraError>();				
		try {			 			
			bitacora = validaEncabezado(cform);  // Valida registro 01, fecha y sentido S
			bitacora.addAll(validaSumario(cform)); // valida el total de registros
			bitacora.addAll(validaDetalle(cform));			  
			cform.setBitacora(bitacora);
			if (getNCBankFile(cform)){ // solo si existen no cobrados. se asume que viene el el mismo archivo con diferente motivo de devolucion
				cform.setMuestraNC("S");
			}  
			procesado =  true;			
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "generaArchivoNoCobrados");
			cform.setMsg(Parametros.MSJ_ARCHIVO_NC);	
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "procesaScotiaDomiciliado");
			cform.setMsg(Parametros.ERROR_FORMATO);
			 
		}		
		return procesado;
	}
	
	private boolean validaBanamexDomiciliado(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		BitacoraError bit = new BitacoraError();
		List<BitacoraError> bitacora = new ArrayList<BitacoraError>();
		try {
			// Verifica Encabezado
			if (cobros.getRegistros().get(0).getCadenaArchivo().substring(0, 2).equals("01")) {
				// verifica Fecha
				cobros.getRegistros().get(0).setFechaPago(((CobrosBean) cobros.getRegistros().get(0)).getCadenaArchivo().substring(29, 31) + "/" + cobros.getRegistros().get(0).getCadenaArchivo().substring(27, 29) + "/" + cobros.getRegistros().get(0).getCadenaArchivo().substring(23, 27));
				if (!cobros.getRegistros().get(0).getFechaPago().equals(cobros.getTxtFechaPago())) {
					bit = new BitacoraError();
					bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.FECHA);
					bitacora.add(bit);
				}

				// verifica sentido de archivo
//				if (!cobros.getRegistros().get(0).getCadenaArchivo().substring(14, 15).equals("S")) {
//					bit = new BitacoraError();
//					bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.SENTIDO);
//					bitacora.add(bit);
//				}

			} else {
				bit = new BitacoraError();
				bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.SIN_ENCABEZADO);
				bitacora.add(bit);
			}

			// Verifica Detalle
			for (int i = 1; i < cobros.getRegistros().size() - 1; i++) {

				if (cobros.getRegistros().get(i).getCadenaArchivo().substring(0, 2).equals("02")) {

					// Valida la fecha del registro
					cobros.getRegistros().get(i).setFechaPago(((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(34, 36) + "/" + cobros.getRegistros().get(i).getCadenaArchivo().substring(32, 34) + "/" + cobros.getRegistros().get(i).getCadenaArchivo().substring(28, 32));
					if (!cobros.getRegistros().get(i).getFechaPago().equals(cobros.getTxtFechaPago())) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.FECHA);
						bitacora.add(bit);
					}

					// Valida el importe del pago
					try {
						cobros.getRegistros().get(i).setImpPago(new Double(cobros.getRegistros().get(i).getCadenaArchivo().substring(13, 28)) / 100);
					} catch (Exception e) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IMPORTE);
						bitacora.add(bit);
					}

					// Valida Referencia
					((CobrosBean) cobros.getRegistros().get(i)).setReferencia(((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(135, 149));

					// Valida si fue Cobrado
					if (!cobros.getRegistros().get(i).getCadenaArchivo().substring(277, 279).equals("00")) {
						cobros.getRegistros().get(i).setCveBanco(cobros.getRegistros().get(i).getCadenaArchivo().substring(70, 73));
						cobros.getRegistros().get(i).setCveCausa(cobros.getRegistros().get(i).getCadenaArchivo().substring(277, 279));
						cobros.getRegistros().get(i).setCobrado(false);
					} else
						cobros.getRegistros().get(i).setCobrado(true);
					
					//Valida Forma de Pago
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.DOMICILIADO.toString());
					
				} else {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IDENTIFICADOR);
					bitacora.add(bit);
				}
			}

			// Verifica Sumario
			if (cobros.getRegistros().get(cobros.getRegistros().size() - 1).getCadenaArchivo().substring(0, 2).equals("09")) {
				Long numRegistros = new Long("0");
				;
				try {
					numRegistros = new Long(cobros.getRegistros().get(cobros.getRegistros().size() - 1).getCadenaArchivo().substring(18, 25));
				} catch (Exception e) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(cobros.getRegistros().size() + 1), Parametros.TIPO_SUMARIO, Parametros.FORMATO_TOTAL_REGISTROS);
					bitacora.add(bit);
				}

				if (numRegistros != cobros.getRegistros().size() - 2) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(cobros.getRegistros().size() + 1), Parametros.TIPO_SUMARIO, Parametros.TOTAL_REGISTROS);
					bitacora.add(bit);
				}
			} else {
				bit = new BitacoraError();
				bit.setAll(String.valueOf(cobros.getRegistros().size() + 1), Parametros.TIPO_ENCABEZADO, Parametros.SIN_SUMARIO);
				bitacora.add(bit);
			}
			cobros.setBitacora(bitacora);
			separaRegistros(obj);
			if (generaArchivoNoCobrados(obj))
				cobros.setMuestraNC("S");
			else
				cobros.setMsg(Parametros.MSJ_ARCHIVO_NC);
			return true;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "validaBanamexDomiciliado");
			cobros.setMsg(Parametros.ERROR_FORMATO);
			return false;
		}
	}

	private boolean validaCecobanDomiciliado(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		BitacoraError bit = new BitacoraError();
		List<BitacoraError> bitacora = new ArrayList<BitacoraError>();
		try {
			// Verifica Encabezado
			if (cobros.getRegistros().get(0).getCadenaArchivo().substring(9, 11).equals("32")) {
				// verifica Fecha
//				cobros.getRegistros().get(0).setFechaPago(((CobrosBean) 
//						cobros.getRegistros().get(0)).getCadenaArchivo().substring(29, 31) + "/" +
//						cobros.getRegistros().get(0).getCadenaArchivo().substring(27, 29) + "/" + 
//						cobros.getRegistros().get(0).getCadenaArchivo().substring(23, 27));
//				if (!cobros.getRegistros().get(0).getFechaPago().equals(cobros.getTxtFechaPago())) {
//					bit = new BitacoraError();
//					bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.FECHA);
//					bitacora.add(bit);
//				}

				// verifica sentido de archivo
//				if (!cobros.getRegistros().get(0).getCadenaArchivo().substring(14, 15).equals("S")) {
//					bit = new BitacoraError();
//					bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.SENTIDO);
//					bitacora.add(bit);
//				}

			} else {
				bit = new BitacoraError();
				bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.SIN_ENCABEZADO);
				bitacora.add(bit);
			}

			// Verifica Detalle
			for (int i = 1; i < cobros.getRegistros().size() - 1; i++) {

				if (cobros.getRegistros().get(i).getCadenaArchivo().substring(0, 2).equals("02")) {

					// Valida la fecha del registro
//					cobros.getRegistros().get(i).setFechaPago(((CobrosBean) 
//							cobros.getRegistros().get(i)).getCadenaArchivo().substring(66, 68) + "/" +	cobros.getRegistros().get(i).getCadenaArchivo().substring(64, 66) + "/" + 
//							cobros.getRegistros().get(i).getCadenaArchivo().substring(60, 64));
					cobros.getRegistros().get(i).setFechaPago(((CobrosBean) 
							cobros.getRegistros().get(i)).getCadenaArchivo().substring(66,68) + "/" +	
							cobros.getRegistros().get(i).getCadenaArchivo().substring(64,66) + "/" + 
							cobros.getRegistros().get(i).getCadenaArchivo().substring(60,64));
					if (!cobros.getRegistros().get(i).getFechaPago().equals(cobros.getTxtFechaPago())) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.FECHA);
						bitacora.add(bit);
					}

					// Valida el importe del pago
					try {
						cobros.getRegistros().get(i).setImpPago(new Double(cobros.getRegistros().get(i).getCadenaArchivo().substring(27, 43)) / 100);
					} catch (Exception e) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IMPORTE);
						bitacora.add(bit);
					}

					// Valida Referencia
					((CobrosBean) cobros.getRegistros().get(i)).setReferencia(((CobrosBean) cobros.getRegistros().get(i)).getCadenaArchivo().substring(228, 268).trim());

					// Valida si fue Cobrado
//					if (!cobros.getRegistros().get(i).getCadenaArchivo().substring(277, 279).equals("00")) {
//						cobros.getRegistros().get(i).setCveBanco(cobros.getRegistros().get(i).getCadenaArchivo().substring(70, 73));
//						cobros.getRegistros().get(i).setCveCausa(cobros.getRegistros().get(i).getCadenaArchivo().substring(277, 279));
//						cobros.getRegistros().get(i).setCobrado(false);
//					} else
						cobros.getRegistros().get(i).setCobrado(true);
					
					//Valida Forma de Pago
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.DOMICILIADO.toString());
					
				} else {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IDENTIFICADOR);
					bitacora.add(bit);
				}
			}

			// Verifica Sumario
			if (cobros.getRegistros().get(cobros.getRegistros().size() - 1).getCadenaArchivo().substring(0, 2).equals("09")) {
				Long numRegistros = new Long("0");
				;
				try {
					numRegistros = new Long(cobros.getRegistros().get(cobros.getRegistros().size() - 1).getCadenaArchivo().substring(18, 25));
				} catch (Exception e) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(cobros.getRegistros().size() + 1), Parametros.TIPO_SUMARIO, Parametros.FORMATO_TOTAL_REGISTROS);
					bitacora.add(bit);
				}

				if (numRegistros != cobros.getRegistros().size() - 2) {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(cobros.getRegistros().size() + 1), Parametros.TIPO_SUMARIO, Parametros.TOTAL_REGISTROS);
					bitacora.add(bit);
				}
			} else {
				bit = new BitacoraError();
				bit.setAll(String.valueOf(cobros.getRegistros().size() + 1), Parametros.TIPO_ENCABEZADO, Parametros.SIN_SUMARIO);
				bitacora.add(bit);
			}
			cobros.setBitacora(bitacora);
			separaRegistros(obj);
			if (generaArchivoNoCobrados(obj))
				cobros.setMuestraNC("S");
			else
				cobros.setMsg(Parametros.MSJ_ARCHIVO_NC);
			return true;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "validaBanamexDomiciliado");
			cobros.setMsg(Parametros.ERROR_FORMATO);
			return false;
		}
	}
	private boolean validaFinsusReferenciados(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		BitacoraError bit = new BitacoraError();
		List<BitacoraError> bitacora = new ArrayList<BitacoraError>();
		try {
			// Verifica Encabezado
 			if (cobros.getRegistros().get(0).getCadenaArchivo().substring(0, 14).equals("Fecha Liquidac")) {
 				
				// verifica Fecha
 				System.out.println("Fecha ok");
			} else {
				bit = new BitacoraError();
				bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.SIN_ENCABEZADO);
				bitacora.add(bit);
			}

			// Verifica Detalle
			for (int i = 1; i < cobros.getRegistros().size() ; i++) {
				
				final List<String> datosDetalle  = StringUtils.splitString(cobros.getRegistros().get(i).getCadenaArchivo(),"|" );
				
				if (datosDetalle.size()==3) {
					cobros.getRegistros().get(i).setFechaPago(datosDetalle.get(0).substring(6,8)+ "/" + 
							datosDetalle.get(0).substring(4,6)+ "/" +
							datosDetalle.get(0).substring(0,4));
					
					if (!cobros.getRegistros().get(i).getFechaPago().equals(cobros.getTxtFechaPago())) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.FECHA);
						bitacora.add(bit);
					}

					// Valida el importe del pago
					try {
						cobros.getRegistros().get(i).setImpPago(new Double(datosDetalle.get(2)));
					} catch (Exception e) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IMPORTE);
						bitacora.add(bit);
					}

					try {
						if(!"".equals(datosDetalle.get(1))) {
							OperacionesExtDAO operacionesExtDAO = new OperacionesExtDAO();;
							
							List <FmatfTReferenciasPagosPanel> fmatfTReferenciasPagosFinsus = (List<FmatfTReferenciasPagosPanel>) operacionesExtDAO.findByPropertyFinsus("ctaClabe", datosDetalle.get(1));
							if(fmatfTReferenciasPagosFinsus.size()!=1) {//aqui se busca en la otra tabla  findByPropertySTPBncpl
								bit = new BitacoraError();
								bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA_STP);
								bitacora.add(bit);	
								
							}else {
								for(FmatfTReferenciasPagosPanel elem :fmatfTReferenciasPagosFinsus) {
									
									List<Operaciones> lstOpera = operacionesExtDAO.findByProperty("idOper", elem.getIdOper());
									
//									List<Operaciones> lstOpera = (List<Operaciones>) findByProperty("idOper", elem.getIdOper(),Operaciones.class);
									if(lstOpera.size()!=1) {
										bit = new BitacoraError();
										bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA_CONT);
										bitacora.add(bit);
									}else {
										for(Operaciones operaciones :lstOpera) {
											((CobrosBean) cobros.getRegistros().get(i)).setReferencia(operaciones.getReferenciaUnica());	
										}
									}
								}
							}
						}
						else {
							bit = new BitacoraError();
							bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA);
							bitacora.add(bit);
						}
					} catch (Exception e) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA);
						bitacora.add(bit);
					}
					// Valida Referencia
					
					// Valida si fue Cobrado
					cobros.getRegistros().get(i).setCobrado(true);
					
					//Valida Forma de Pago
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.TRANSFERENCIA.toString());
					
				} else {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IDENTIFICADOR);
					bitacora.add(bit);
				}
			}

			cobros.setBitacora(bitacora);
			separaRegistros(obj);
			if (generaArchivoNoCobrados(obj))
				cobros.setMuestraNC("S");
			else
				cobros.setMsg(Parametros.MSJ_ARCHIVO_NC);
			return true;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "validaSTPReferenciado");
			cobros.setMsg(Parametros.ERROR_FORMATO);
			return false;
		}
	}
	
	private boolean validaSTPReferenciados(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		BitacoraError bit = new BitacoraError();
		List<BitacoraError> bitacora = new ArrayList<BitacoraError>();
		try {
			// Verifica Encabezado
 			if (cobros.getRegistros().get(0).getCadenaArchivo().substring(0, 14).equals("Fecha Liquidac")) {
 				System.out.println("Fecha ok");
				// verifica Fecha
 				System.out.println("ok");
			} else {
				bit = new BitacoraError();
				bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.SIN_ENCABEZADO);
				bitacora.add(bit);
			}

			// Verifica Detalle
			for (int i = 1; i < cobros.getRegistros().size() ; i++) {
				
				final List<String> datosDetalle  = StringUtils.splitString(cobros.getRegistros().get(i).getCadenaArchivo(),"|" );
				
				if (datosDetalle.size()==3) {
					cobros.getRegistros().get(i).setFechaPago(datosDetalle.get(0).substring(6,8)+ "/" + 
							datosDetalle.get(0).substring(4,6)+ "/" +
							datosDetalle.get(0).substring(0,4));
					
					if (!cobros.getRegistros().get(i).getFechaPago().equals(cobros.getTxtFechaPago())) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.FECHA);
						bitacora.add(bit);
					}

					// Valida el importe del pago
					try {
						cobros.getRegistros().get(i).setImpPago(new Double(datosDetalle.get(2)));
					} catch (Exception e) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IMPORTE);
						bitacora.add(bit);
					}

					try {
						if(!"".equals(datosDetalle.get(1))) {
							OperacionesExtDAO operacionesExtDAO = new OperacionesExtDAO();
							
							List <FmatfTReferenciasPagosStp> fmatfTReferenciasPagosStp = (List<FmatfTReferenciasPagosStp>) operacionesExtDAO.findByPropertySTP("referencia", datosDetalle.get(1));
							if(fmatfTReferenciasPagosStp.size()!=1) {//aqui se busca en la otra tabla  findByPropertySTPBncpl
								bit = new BitacoraError();
								bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA_STP);
								bitacora.add(bit);	
								
							}else {
								for(FmatfTReferenciasPagosStp elem :fmatfTReferenciasPagosStp) {
									
									List<Operaciones> lstOpera = operacionesExtDAO.findByProperty("idOper", elem.getIdOper());
									
//									List<Operaciones> lstOpera = (List<Operaciones>) findByProperty("idOper", elem.getIdOper(),Operaciones.class);
									if(lstOpera.size()!=1) {
										bit = new BitacoraError();
										bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA_CONT);
										bitacora.add(bit);
									}else {
										for(Operaciones operaciones :lstOpera) {
											((CobrosBean) cobros.getRegistros().get(i)).setReferencia(operaciones.getReferenciaUnica());	
										}
									}
								}
							}
						}
						else {
							bit = new BitacoraError();
							bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA);
							bitacora.add(bit);
						}
					} catch (Exception e) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA);
						bitacora.add(bit);
					}
					// Valida Referencia
					
					// Valida si fue Cobrado
					cobros.getRegistros().get(i).setCobrado(true);
					
					//Valida Forma de Pago
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.TRANSFERENCIA.toString());
					
				} else {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IDENTIFICADOR);
					bitacora.add(bit);
				}
			}

			cobros.setBitacora(bitacora);
			separaRegistros(obj);
			if (generaArchivoNoCobrados(obj))
				cobros.setMuestraNC("S");
			else
				cobros.setMsg(Parametros.MSJ_ARCHIVO_NC);
			return true;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "validaSTPReferenciado");
			cobros.setMsg(Parametros.ERROR_FORMATO);
			return false;
		}
	}
	private boolean validaSTPReferenciadosBncppl(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		BitacoraError bit = new BitacoraError();
		List<BitacoraError> bitacora = new ArrayList<BitacoraError>();
		try {
			// Verifica Encabezado
 			if (cobros.getRegistros().get(0).getCadenaArchivo().substring(0, 14).equals("Fecha Liquidac")) {
 				System.out.println("Fecha ok");
				// verifica Fecha
 				System.out.println("ok");
			} else {
				bit = new BitacoraError();
				bit.setAll("1", Parametros.TIPO_ENCABEZADO, Parametros.SIN_ENCABEZADO);
				bitacora.add(bit);
			}

			// Verifica Detalle
			for (int i = 1; i < cobros.getRegistros().size() ; i++) {
				
				final List<String> datosDetalle  = StringUtils.splitString(cobros.getRegistros().get(i).getCadenaArchivo(),"|" );
				
				if (datosDetalle.size()==3) {
					cobros.getRegistros().get(i).setFechaPago(datosDetalle.get(0).substring(6,8)+ "/" + 
							datosDetalle.get(0).substring(4,6)+ "/" +
							datosDetalle.get(0).substring(0,4));
					
					if (!cobros.getRegistros().get(i).getFechaPago().equals(cobros.getTxtFechaPago())) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.FECHA);
						bitacora.add(bit);
					}

					// Valida el importe del pago
					try {
						cobros.getRegistros().get(i).setImpPago(new Double(datosDetalle.get(2)));
					} catch (Exception e) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IMPORTE);
						bitacora.add(bit);
					}
;
					try {
						if(!"".equals(datosDetalle.get(1))) {
							OperacionesExtDAO operacionesExtDAO = new OperacionesExtDAO();
							
							List <FmatfTReferenciasPagosStpBncppl> fmatfTReferenciasPagosStpBncppl = (List<FmatfTReferenciasPagosStpBncppl>) operacionesExtDAO.findByPropertySTPBncpl("referencia", datosDetalle.get(1));
							if(fmatfTReferenciasPagosStpBncppl .size()!=1) {//aqui se busca en la otra tabla  findByPropertySTPBncpl
								bit = new BitacoraError();
								bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA_BCOPL);
								bitacora.add(bit);	
								
							}else {
								for(FmatfTReferenciasPagosStpBncppl elem :fmatfTReferenciasPagosStpBncppl ) {
									
									List<Operaciones> lstOpera = operacionesExtDAO.findByProperty("idOper", elem.getIdOper());
									
//									List<Operaciones> lstOpera = (List<Operaciones>) findByProperty("idOper", elem.getIdOper(),Operaciones.class);
									if(lstOpera.size()!=1) {
										bit = new BitacoraError();
										bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA_CONT);
										bitacora.add(bit);
									}else {
										for(Operaciones operaciones :lstOpera) {
											((CobrosBean) cobros.getRegistros().get(i)).setReferencia(operaciones.getReferenciaUnica());	
										}
									}
								}
							}
						}
						else {
							bit = new BitacoraError();
							bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA);
							bitacora.add(bit);
						}
					} catch (Exception e) {
						bit = new BitacoraError();
						bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.REFERENCIA);
						bitacora.add(bit);
					}
					// Valida Referencia
					
					// Valida si fue Cobrado
					cobros.getRegistros().get(i).setCobrado(true);
					
					//Valida Forma de Pago
					cobros.getRegistros().get(i).setTipoDePago(SiafaConstantes.TRANSFERENCIA.toString());
					
				} else {
					bit = new BitacoraError();
					bit.setAll(String.valueOf(i + 1), Parametros.TIPO_DETALLE, Parametros.IDENTIFICADOR);
					bitacora.add(bit);
				}
			}

			cobros.setBitacora(bitacora);
			separaRegistros(obj);
			if (generaArchivoNoCobrados(obj))
				cobros.setMuestraNC("S");
			else
				cobros.setMsg(Parametros.MSJ_ARCHIVO_NC);
			return true;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "validaSTPReferenciado");
			cobros.setMsg(Parametros.ERROR_FORMATO);
			return false;
		}
	}
	private void generaArchivoBitacora(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		File fichero = new File(Parametros.PATH_COBROS_BIT);
		fichero.mkdir();
		try {
			FileWriter Escribir = new FileWriter(Parametros.PATH_COBROS_BIT + "BIT_" + cobros.getNombreArchivo().substring(0, cobros.getNombreArchivo().length() - 3) + "txt");
			for (int i = 0; i < cobros.getBitacora().size(); i++) {
				Escribir.write("Linea - " + cobros.getBitacora().get(i).getLinea() + " - " + cobros.getBitacora().get(i).getTipo() + " - Desc: " + cobros.getBitacora().get(i).getDescripcion());
				Escribir.write('\r' + '\n');
			}
			Escribir.close();
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "generaArchivoBitacora");
		}
		cobros.setArchivo("BIT_" + cobros.getNombreArchivo().substring(0, cobros.getNombreArchivo().length() - 3) + "txt");
		cobros.setPath(Parametros.PATH_COBROS_BIT_SD);
	}

	private boolean generaArchivoNoCobrados(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		File fichero = new File(Parametros.PATH_COBROS_BIT);
		fichero.mkdir();
		try {
			FileWriter writer = new FileWriter(Parametros.PATH_COBROS_BIT + "NC_" + cobros.getNombreArchivo().substring(0, cobros.getNombreArchivo().length() - 3) + "txt");
			for (int i = 0; i < cobros.getRegistrosNoCobrados().size(); i++) {
				writer.write("" + i + " - Referencia - " 
						+ cobros.getRegistrosNoCobrados().get(i).getReferencia() 
						+ " - Importe - " + cobros.getRegistrosNoCobrados().get(i).getImpPago()
						+ " - Banco: " + "HSBC" + " - Causa: " + "No Hay Fondos");
				writer.write('\r' + '\n');
			}
			writer.close();
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "generaArchivoNoCobrados");
			return false;
		}
		cobros.setArchivoNC("NC_" + cobros.getNombreArchivo().substring(0, cobros.getNombreArchivo().length() - 3) + "txt");
		cobros.setPath(Parametros.PATH_COBROS_BIT_SD);
		return true;
	}
	
	/**
	 * Catalogo de causas de devolucion
	 *  01	Cuenta inexistente
		02	Cuenta bloqueada 
		03	Cuenta cancelada
		04	Cuenta con insuficiencia de fondos
		05	Cuenta en otra divisa
		06	Cuenta no pertenece al Banco Cliente Usuario
		07	Transacción duplicada*
		08	Por orden del cliente: Orden de no pagar a ese Emisor
		09	Por orden del cliente: Importe mayor al autorizado
		10	Por orden del cliente: Cancelación del Servicio
		11	Cliente no tiene autorizado el servicio
		13	Solicitud de reverso
		99	Cuenta Correcta  en la validación de cuentas
	Genera un archivo de no cobrados en caso de que existan registros no cobrados 
	 * @param cForm
	 * @return
	 */
	private boolean getNCBankFile(CargaCobrosForm cForm ) throws IOException{
		boolean created = false;
		StringBuilder sb = new StringBuilder();		
		 			
			for (int i = 1; i < cForm.getRegistros().size()-1; i++) {
				if (!cForm.getRegistros().get(i).isCobrado()){	
					sb.append(i);
					sb.append(" - Referencia - " + cForm.getRegistros().get(i).getReferencia());
					sb.append(" - Importe - " + cForm.getRegistros().get(i).getImpPago());
					sb.append(" - Banco: " + cForm.getCboBancos() );
					sb.append(" - Causa: " + cForm.getRegistros().get(i).getCveCausa());
					sb.append(" " +  getCausaDevDesc( cForm.getRegistros().get(i).getCveCausa() ) );
					sb.append("\r\n"); 
				}
			}
			if ( sb.length() > 0 ){
				File fichero = new File(Parametros.PATH_COBROS_BIT);
				fichero.mkdir();
				FileWriter writer = new FileWriter(Parametros.PATH_COBROS_BIT + "NC_" + cForm.getNombreArchivo().substring(0, cForm.getNombreArchivo().length() - 3) + "txt");
				writer.write(sb.toString());
				writer.close();				
				cForm.setArchivoNC("NC_" + cForm.getNombreArchivo().substring(0, cForm.getNombreArchivo().length() - 3) + "txt");
				cForm.setPath(Parametros.PATH_COBROS_BIT_SD);  // este valor se deberia asignar antes no tienen que ver con el proceso
				created = true;
			}										 	
		return created;
	}
	
	@SuppressWarnings("unchecked")
	private String getCausaDevDesc(String cveCausa){
		String descCausaDev = null;
		CatCausasDevolucionDAO dao = new CatCausasDevolucionDAO();			 
		List<CatCausasDevolucion> causas = dao.findByCveCausaDev(cveCausa);
		if (causas.size()  == 1){
			CatCausasDevolucion causa = (CatCausasDevolucion) causas.get(0);
			descCausaDev = causa.getDescripcion();
		}
		return descCausaDev;
	}

	private void limpia(Object obj, boolean todo) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		cobros.setTxtFechaPago("");
		cobros.setCboBancos("");
		cobros.setCboTipoArchivo("");
		cobros.setOp("");
		cobros.setMuestraTipo("");
		cobros.setTxtReferencia("");
		cobros.setTxtArchivo("");
		cobros.setMuestraGuardar("");
		if (todo) {
			cobros.setMuestraBitacora("");
			cobros.setMsg("");
			cobros.setMuestraFiltro("");
		}
	}
	 
	
	 
	private boolean guardarDatos(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		boolean exito = true;
		try {
			String[] indice = verificaIndices(obj);
			int ini = Integer.valueOf(indice[0]);
			int j = Integer.valueOf(indice[1]);
			Cobros cobro = llenaCobro(obj);
			/*
			 * Logger.log(Logger.INFO, "inicia actualiza vista"); StoreManejador
			 * storeManejador = new StoreManejador();
			 * storeManejador.actualizaMaterealiza(Parametros.VW_IMPAGADOS);
			 * Logger.log(Logger.INFO, "termina actualiza vista");
			 */
//			sidao.updAllSaldos(DataHard.getParamStr("SALDOS_COBROS"));
			sidao.updAllSaldos(ParametrosSistema.obtenerValor(IndiceParametros.SALDOS_COBROS));
			List<DetCobros> lstDetCobros = new ArrayList<DetCobros>();
			for (int i = ini; i < cobros.getRegistros().size() - j; i++) {
				if (cobros.getRegistros().get(i).isCobrado()){								
					lstDetCobros.add(
						llenaDetCobros(
								verificaTipoAplicacion(cobros.getRegistros().get(i).getReferencia(), cobros.getRegistros().get(i).getImpPago()), 
								cobros.getRegistros().get(i), cobro, cobros.getIdUsr()) );
				}
			}
			if (lstDetCobros.size() > 0 ){
				exito = guardar(cobro, lstDetCobros);
				//return exito;	
			}			
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "guardarDatos");
			return false;
		}
		return exito;
	}

	private String[] verificaIndices(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		String[] indice = new String[2];
		int ini = 0;
		int j = 0;

		if (cobros.getCboBancos().equals(Parametros.BANAMEX)
				&& cobros.getCboTipoArchivo().equals(Parametros.REFERENCIADO)) {
			ini = 1;
			j = 1;
		} else if (cobros.getCboBancos().equals(Parametros.SCOTIA)
				&& cobros.getCboTipoArchivo().equals(Parametros.DOMICILIADO)) {
			ini = 1;
			j = 1;
		}
		
			/*
		
		if (cobros.getCboBancos().equals(Parametros.BANAMEX)) {
			if (cobros.getCboTipoArchivo().equals(Parametros.REFERENCIADO)) {
				ini = 1;
				j = 1;
			} else if (cobros.getCboTipoArchivo().equals(Parametros.DOMICILIADO)) {
				ini = 0;
				j = 0;
			}
		} else if (cobros.getCboBancos().equals(Parametros.BANCOMER_INGRESOS)) {
			ini = 0;
			j = 0;
		} else if (cobros.getCboBancos().equals(Parametros.HSBC_INGRESOS)) {
			ini = 0;
			j = 0;
		} else if (cobros.getCboBancos().equals(Parametros.SANTANDER)) {
			ini = 0;
			j = 0;
		} else if (cobros.getCboBancos().equals(Parametros.SCOTIA)) {
			ini = 0;
			j = 0;
		}*/
		indice[0] = String.valueOf(ini);
		indice[1] = String.valueOf(j);
		return indice;
	}

	
	public DetCobros verificaTipoAplicacion(String referencia, Double impPago) {
		try {
			DetCobros detCobros = new DetCobros();
			CatTipoAplicacionCobro catTipoAplicacionCobro = new CatTipoAplicacionCobro();
			
			OperacionesExtDAO operacionesExtDAO = new OperacionesExtDAO();
			List<Operaciones> lstOpera = operacionesExtDAO.findByProperty("referenciaUnica", referencia);
			
			catTipoAplicacionCobro.setIdTipoAplicacionCobro(Parametros.SIN_REFERENCIA);
			
			detCobros.setCatTipoAplicacionCobro(catTipoAplicacionCobro);
			detCobros.setAplicar("N");
			for (Operaciones oper : lstOpera) {
				SaldosImpagados si = sidao.findByIdAllSts(oper.getIdOper());
				if (si == null) {
					si = new SaldosImpagados();
				}
				if (si.getSaldosImpagados() == null) {
					si.setSaldosImpagados(new BigDecimal(0));
				}
				if (impPago <= si.getSaldosImpagados().doubleValue()) {
					catTipoAplicacionCobro.setIdTipoAplicacionCobro(Parametros.DIRECTO);
				} else {
					Logger.log(Logger.INFO, "saldos: " + referencia);
					SqlCobrosExtDAO sqlCobrosExtDAO = new SqlCobrosExtDAO();//
					SqlDetalle vwSaldosDetalle = sqlCobrosExtDAO.findDetById(((Operaciones) lstOpera.get(0)).getIdOper());
					Double insoluto = 0D;
					if (vwSaldosDetalle == null || vwSaldosDetalle.getInsoluto() == null)
						catTipoAplicacionCobro.setIdTipoAplicacionCobro(Parametros.DIRECTO);
					else {
						insoluto = vwSaldosDetalle.getInsoluto();
						if (impPago >= (si.getSaldosImpagados().doubleValue() + insoluto))
							catTipoAplicacionCobro.setIdTipoAplicacionCobro(Parametros.LIQ_TOTAL);
						else
							catTipoAplicacionCobro.setIdTipoAplicacionCobro(Parametros.RED_PLAZO_ORD);
					}
				}
				detCobros.setCatTipoAplicacionCobro(catTipoAplicacionCobro);
				detCobros.setAplicar("S");
			}
			return detCobros;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "verificaTipoAplicacion");
			return null;
		}
	}
	
	private boolean guardar(Cobros cobro, List<DetCobros> lstDetCobros) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			CobrosDAO cobrosDAO = new CobrosDAO();
			DetCobrosDAO detCobrosDAO = new DetCobrosDAO();
			cobrosDAO.attachDirty(cobro);
			for (int i = 0; i < lstDetCobros.size(); i++) {
				Logger.log(Logger.INFO, "guarda :" + lstDetCobros.get(i).getReferencia());
				detCobrosDAO.attachDirty(lstDetCobros.get(i));
			}
			tx.commit();
			return true;
		} catch (Exception e) {
			tx.rollback();
			catalogaSiafaErrorParam(e, getClass().getName(), "guardar");
			return false;
		} finally {
			session.close();
		}
	}

	private Cobros llenaCobro(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		try {
			Cobros cobro = new Cobros();
			CobrosExtDAO cobrosExtDAO = new CobrosExtDAO();
			cobro.setIdCobro(new Long(cobrosExtDAO.findMax()));
			cobro.setArchivo(cobros.getNombreArchivo());
			cobro.setAudFecha(new Date());
			cobro.setAudUsuario(new Long(cobros.getIdUsr()));
			CatBancos catBancos = new CatBancos();
			catBancos.setIdBanco(new Long(cobros.getCboBancos()));
			cobro.setCatBancos(catBancos);
			CatTiposCobro catTiposCobro = new CatTiposCobro();
			catTiposCobro.setIdTipoCobro(new Long(cobros.getCboTipoArchivo()));
			cobro.setCatTiposCobro(catTiposCobro);
			cobro.setFechaCarga(new Date());
			cobro.setFechaCobro(Fechas.datConvierteFecha(cobros.getTxtFechaPago(), "dd/MM/yyyy"));
			cobro.setRuta(Parametros.PATH_COBROS);
			return cobro;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "llenaCobro");
			return null;
		}
	}
	//domiciliado y referenciado
	private DetCobros llenaDetCobros(DetCobros detCobros, CobrosBean cobroBean, Cobros cobro, Long idUsr) {
		try {
			int   maximoIdentificadorCnbv = 0;
			FmatfTCatTipoPago tipoPago = new FmatfTCatTipoPago();
			tipoPago.setIdTipoPago(Long.parseLong(cobroBean.getTipoDePago()));

			detCobros.setAudFecha(new Date());
			detCobros.setAudUsuario(idUsr);
			detCobros.setCobros(cobro);
			detCobros.setImpCobro(cobroBean.getImpPago());
			detCobros.setReferencia(cobroBean.getReferencia());
			detCobros.setCatTipoPago(tipoPago);
			CatParametrosExtDAO catParametrosExtDAO = new CatParametrosExtDAO();
			CatParametros parametro = catParametrosExtDAO.findParam(SiafaConstantes.CANDADO_LAYOUT_BANCOMER_2022);
			if("ACTIVO".equals(parametro.getValor())){
				detCobros.setImpCobroEfectivo(cobroBean.getImpPagoEfectivo());
			}
			if(cobroBean.getReferencia() != null){
				if(!"".equals(cobroBean.getReferencia())){
					maximoIdentificadorCnbv = detCobrosDAO.getUltimoIdentificadorXReverso(cobroBean.getReferencia());

					if(!new Long(maximoIdentificadorCnbv).equals(0L)){
						detCobros.setIdentificadorCobroCnbv(generarIdentificadorCnbv(new Long(maximoIdentificadorCnbv)));

					}else{
						detCobros.setIdentificadorCobroCnbv(1L);
					}
				}
			}	
			
			return detCobros;
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "llenaDetCobros");
			return null;
		}
	}

	private Long generarIdentificadorCnbv(Long ultimoIdentificadorCnbv){
		Long contador =0L;
		contador = ultimoIdentificadorCnbv+1;
		return contador;
	}
	
	private boolean existeArchivo(CargaCobrosForm ccobrosForm) {
		boolean existe = false;		
		if (isFileInServer( ccobrosForm)  || isFileInBD(ccobrosForm) )
			existe = true;
		return existe;
	}

	private boolean isFileInServer(CargaCobrosForm ccobrosForm ) {				
		boolean exist = false;		
		File dir = new File(Parametros.PATH_COBROS);
		String[] children = dir.list();
		if (children != null) {
			for (int i = 0; i < children.length; i++) {
				if (ccobrosForm.getTheFile().getFileName().equals(children[i])) {
					exist = true;
					ccobrosForm.setMsg(Parametros.MSJ_ARCHIVO_EXISTE_SERVIDOR);
					break;
				}
			}
		}
		return exist;
	}

	private boolean isFileInBD(CargaCobrosForm ccobrosForm) {
		boolean existe = false;
		
		CobrosDAO cobrosDAO = new CobrosDAO();
		List<Cobros> lstDatos = cobrosDAO.findByArchivo(ccobrosForm.getTheFile().getFileName());
		if (lstDatos != null && lstDatos.size() > 0) {
			existe = true;
			ccobrosForm.setMsg(Parametros.MSJ_ARCHIVO_EXISTE_BD);
		}
		return existe;
	}

	private void separaRegistros(Object obj) {
		CargaCobrosForm cobros = (CargaCobrosForm) obj;
		List<CobrosBean> cobrado = new ArrayList<CobrosBean>();
		List<CobrosBean> noCobrado = new ArrayList<CobrosBean>();
		try {
			String[] indice = verificaIndices(obj);
			int ini = Integer.valueOf(indice[0]);
			int j = Integer.valueOf(indice[1]);
			for (int i = ini; i < cobros.getRegistros().size() - j; i++) {
				if (cobros.getRegistros().get(i).isCobrado())
					cobrado.add(cobros.getRegistros().get(i));
				else
					noCobrado.add(cobros.getRegistros().get(i));
			}
			cobros.setRegistros(cobrado);
			cobros.setRegistrosNoCobrados(noCobrado);
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "separaRegistros");
		}
	}
	
	/************************************************************/
	
	/**
	 * Obtiene fecha de presentacion del encabezado. 
	 * Variable AAAAMMDD Numerico de 8 en la Posicion : 24 - 31
	 * @param encabezado
	 * @return
	 */
	public String getFechaEncabezado(String encabezado){
		StringBuilder sb = new StringBuilder();		 
			sb.append( encabezado.substring(29, 31) );
			sb.append("/");
			sb.append( encabezado.substring(27, 29) );
			sb.append("/");
			sb.append( encabezado.substring(23, 27) ) ;		    		    
		return sb.toString();
	}
	
	
	/**
	 * Obtiene una fecha en formato DD/MM/YYYY a apartir de la cadena que contiene la fecha en AAAAMMDD a 
	 * partir de la posicion inicial y posicion final. Contando estas posiciones en una cadena cuyo primer
	 * indice es el 1
	 * @param encabezado
	 * @param posIni
	 * @param posFin
	 * @return
	 */
	private String getFechaPosicion(String encabezado, int posIni){  // 24 - 31
		StringBuilder sb = new StringBuilder();		 
			sb.append( encabezado.substring(posIni + 5, posIni + 7) ); // 29 31
			sb.append("/");
			sb.append( encabezado.substring(posIni + 3, posIni + 5) ); // 27 a 29
			sb.append("/");
			sb.append( encabezado.substring(posIni - 1, posIni + 3) ) ; // 23 a 27		    		    
		return sb.toString();
	}
	
	
	public  List<DomiciliadoBean> getCobrosDomScotia(String fileName){		 	 
		List<DomiciliadoBean> cobrosSc = new ArrayList<DomiciliadoBean>();
		
		try {
			FileReader freader = new FileReader(Parametros.PATH_COBROS + fileName );
			BufferedReader breader = new BufferedReader(freader);
			String line = null;				 
			DomiciliadoBean cbean = null;
			while ((line = breader.readLine()) != null) {
				cbean = new DomiciliadoBean();			
				if ( line.substring(0, 2).equals("02") ) { // Bloque Detalle
					cbean.setImporte( line.substring(13,28));
					cbean.setFechaLiquidacion(line.substring(28, 36) );
					cbean.setReferenciaUnica(  line.substring(135, 175) );
					cbean.setIdBanco( line.substring(70, 73));
					cbean.setCveTipoCta( line.substring(73, 75) );
					cbean.setNumCuenta(line.substring(75, 95) );
					cbean.setNombre( line.substring(95,135) );
					cbean.setCveDevolucion( line.substring(277, 279) );					
					if ( !cbean.getCveDevolucion().equals("00")){
						cbean.setDescDevolucion( getCausaDevDesc( cbean.getCveDevolucion() ) );   
					}
					cobrosSc.add(cbean);
				}																 									 
			}
			freader.close();
			breader.close();			
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "getCobrosDomScotia");	
		} catch (Exception ex ) {
			catalogaSiafaErrorParam(ex, getClass().getName(), "getCobrosDomScotia");
		}
		return cobrosSc;	
	}
	public  List<DomiciliadoBean> getCobrosDomCecoban(String fileName){		 	 
		List<DomiciliadoBean> cobrosSc = new ArrayList<DomiciliadoBean>();
		
		try {
			FileReader freader = new FileReader(Parametros.PATH_COBROS + fileName );
			BufferedReader breader = new BufferedReader(freader);
			String line = null;				 
			DomiciliadoBean cbean = null;
			while ((line = breader.readLine()) != null) {
				cbean = new DomiciliadoBean();			
				if ( line.substring(0, 2).equals("02") ) { // Bloque Detalle
//					cobros.getRegistros().get(i).getCadenaArchivo().substring(27, 43)) / 100);
					
					cbean.setImporte( line.substring(27,43));//ok
					cbean.setFechaLiquidacion(line.substring(60,68) );
					
//					cobros.getRegistros().get(i)).getCadenaArchivo().SUBSTRING(19,21) + "/" +	COBROS.GETREGISTROS().GET(I).GETCADENAARCHIVO().SUBSTRING(17, 19) + "/" + 
//					COBROS.GETREGISTROS().GET(I).GETCADENAARCHIVO().substring(13, 17));

					cbean.setReferenciaUnica(  line.substring(228, 268).trim() );//ok
					cbean.setIdBanco( line.substring(21,24));//ok
					cbean.setCveTipoCta( line.substring(148,150) );//ok
					cbean.setNumCuenta(line.substring(150,170) );//ok
					cbean.setNombre( line.substring(170,210) );//ok
					cbean.setCveDevolucion( line.substring(400,402) );//ok					
					if ( !cbean.getCveDevolucion().equals("00")){
						cbean.setDescDevolucion( getCausaDevDesc( cbean.getCveDevolucion() ) );   
					}
					cobrosSc.add(cbean);
				}																 									 
			}
			freader.close();
			breader.close();			
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "getCobrosDomScotia");	
		} catch (Exception ex ) {
			catalogaSiafaErrorParam(ex, getClass().getName(), "getCobrosDomScotia");
		}
		return cobrosSc;	
	}
	public  List<DomiciliadoBean> getCobrosDomSTP(String fileName){		 	 
		List<DomiciliadoBean> cobrosSc = new ArrayList<DomiciliadoBean>();
		
		try {
			FileReader freader = new FileReader(Parametros.PATH_COBROS + fileName );
			BufferedReader breader = new BufferedReader(freader);
			String line = null;				 
			DomiciliadoBean cbean = null;
			while ((line = breader.readLine()) != null) {
				cbean = new DomiciliadoBean();			
				if ( !line.substring(0, 5).equals("Fecha") ) { // Bloque Detalle
					final List<String> datosDetalle  = StringUtils.splitString(line,"|" );

					cbean.setFechaLiquidacion(datosDetalle.get(0));
					
					Double  importe =0.0;
					if(!datosDetalle.get(2).isEmpty()) {
						importe =new Double(datosDetalle.get(2))*100;
						cbean.setImporte( importe.toString());//ok	
					}
					
					cbean.setFechaLiquidacion(datosDetalle.get(0) );
					cbean.setReferenciaUnica(  "");//ok
					
					cbean.setIdBanco( "646");//ok
					cbean.setCveTipoCta( "40" );//ok
					cbean.setNumCuenta(datosDetalle.get(1).trim() );//ok
					cbean.setNombre( "" );//ok
					cbean.setCveDevolucion( "00");//ok					
					if ( !cbean.getCveDevolucion().equals("00")){
						cbean.setDescDevolucion( getCausaDevDesc( cbean.getCveDevolucion() ) );   
					}
					cobrosSc.add(cbean);
				}																 									 
			}
			freader.close();
			breader.close();			
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "getCobrosDomScotia");	
		} catch (Exception ex ) {
			catalogaSiafaErrorParam(ex, getClass().getName(), "getCobrosDomScotia");
		}
		return cobrosSc;	
	}
	public  List<DomiciliadoBean> getCobrosDomBcpl(String fileName){		 	 
		List<DomiciliadoBean> cobrosSc = new ArrayList<DomiciliadoBean>();
		
		try {
			FileReader freader = new FileReader(Parametros.PATH_COBROS + fileName );
			BufferedReader breader = new BufferedReader(freader);
			String line = null;				 
			DomiciliadoBean cbean = null;
			while ((line = breader.readLine()) != null) {
				cbean = new DomiciliadoBean();			
				if ( !line.substring(0, 5).equals("Fecha") ) { // Bloque Detalle
					final List<String> datosDetalle  = StringUtils.splitString(line,"|" );

					cbean.setFechaLiquidacion(datosDetalle.get(0));
					
					Double  importe =0.0;
					if(!datosDetalle.get(2).isEmpty()) {
						importe =new Double(datosDetalle.get(2))*100;
						cbean.setImporte( importe.toString());//ok	
					}
					
					cbean.setFechaLiquidacion(datosDetalle.get(0) );
					cbean.setReferenciaUnica(  "");//ok
					
					cbean.setIdBanco( "646");//ok
					cbean.setCveTipoCta( "40" );//ok
					cbean.setNumCuenta(datosDetalle.get(1).trim() );//ok
					cbean.setNombre( "" );//ok
					cbean.setCveDevolucion( "00");//ok					
					if ( !cbean.getCveDevolucion().equals("00")){
						cbean.setDescDevolucion( getCausaDevDesc( cbean.getCveDevolucion() ) );   
					}
					cobrosSc.add(cbean);
				}																 									 
			}
			freader.close();
			breader.close();			
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "getCobrosDomScotia");	
		} catch (Exception ex ) {
			catalogaSiafaErrorParam(ex, getClass().getName(), "getCobrosDomScotia");
		}
		return cobrosSc;	
	}
	public  List<DomiciliadoBean> getCobrosDomFins(String fileName){		 	 
		List<DomiciliadoBean> cobrosSc = new ArrayList<DomiciliadoBean>();
		
		try {
			FileReader freader = new FileReader(Parametros.PATH_COBROS + fileName );
			BufferedReader breader = new BufferedReader(freader);
			String line = null;				 
			DomiciliadoBean cbean = null;
			while ((line = breader.readLine()) != null) {
				cbean = new DomiciliadoBean();			
				if ( !line.substring(0, 5).equals("Fecha") ) { // Bloque Detalle
					final List<String> datosDetalle  = StringUtils.splitString(line,"|" );

					cbean.setFechaLiquidacion(datosDetalle.get(0));
					
					Double  importe =0.0;
					if(!datosDetalle.get(2).isEmpty()) {
						importe =new Double(datosDetalle.get(2))*100;
						cbean.setImporte( importe.toString());//ok	
					}
					
					cbean.setFechaLiquidacion(datosDetalle.get(0) );
					cbean.setReferenciaUnica(  "");//ok
					
					cbean.setIdBanco( "646");//ok
					cbean.setCveTipoCta( "40" );//ok
					cbean.setNumCuenta(datosDetalle.get(1).trim() );//ok
					cbean.setNombre( "" );//ok
					cbean.setCveDevolucion( "00");//ok					
					if ( !cbean.getCveDevolucion().equals("00")){
						cbean.setDescDevolucion( getCausaDevDesc( cbean.getCveDevolucion() ) );   
					}
					cobrosSc.add(cbean);
				}																 									 
			}
			freader.close();
			breader.close();			
		} catch (IOException e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "getCobrosDomScotia");	
		} catch (Exception ex ) {
			catalogaSiafaErrorParam(ex, getClass().getName(), "getCobrosDomScotia");
		}
		return cobrosSc;	
	}
}
