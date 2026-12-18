package finanmadrid.dominio.serverClients.ws;



/**
 * 
 * @author AMARROQUIN
 *
 */
public class WSConfiguracion {
	
	public static final Long PRODUCCION = 1l;
	public static final Long OFICINA_ZERO = 2l;
	public static final Long QA = 3l;
	public static final Long DESARROLLO = 4l;
	
	public static final Long WEB_SERVICE = 1l;
	public static final Long FTP = 2l;

	public static final Long PARAM_AMBIENTE_ACTIVO = 193l;

	
	public enum ProveedorServicio {
		  MYSUITE(1l)
		, DIEBOLD(2l)
		, LORANTMS(3l)
		, MURGUIA(4l)
		, SIXBELL(5l)
		, CIBANCO(6l);
		private final Long idProveedor;

		private ProveedorServicio(Long idProveedor) {
			this.idProveedor = idProveedor;
		}

		public Long getIdProveedor() {
			return idProveedor;
		};
	}
	
	public enum Servicios {
		  FACTURACION(3l)
		, DOCUMENTOS(2l)
		, SEGUROS(1l)
		, LLAMADAS(4l)
		, TRANSACCIONES(5l)
		, PAGO_PROVEEDOR(6l)
		, COBRA(7L)
		, PUC(8L)
		, OMNI(9L)
		, DOCUMENTOS_CIBANCO(9L)
		;
		
		private final Long idServicio;

		private Servicios(Long idServicio) {
			this.idServicio = idServicio;
		}

		public Long getIdServicio() {
			return idServicio;
		}
		
	}
	
	public enum TipoServicio {
		WEB_SERVICE(1l)
		, FTP(2l) 
		, SFTP(3l) ;
		
		private final Long idTipoServicio;

		private TipoServicio(Long idTipoServicio) {
			this.idTipoServicio = idTipoServicio;
		}

		public Long getIdTipoServicio() {
			return idTipoServicio;
		}
		
	}
	
	public enum Clientes {
		 WS_LORANTMS(1l,TipoServicio.WEB_SERVICE)
		, WS_DIEBOLD(2l,TipoServicio.WEB_SERVICE)
		, WS_MYSUITE(3l,TipoServicio.WEB_SERVICE)		
		, SIXBELL(4l,TipoServicio.WEB_SERVICE)
		, FTP_DIEBOLD(1l,TipoServicio.FTP)
		, FTP_CIBANCO_SOPORTE(2l,TipoServicio.FTP)
		, SFTP_CIBANCO_SOPORTE(1l,TipoServicio.SFTP)
		;
		
		private final Long id;
		private final TipoServicio tipo;

		private Clientes(Long id,TipoServicio tipo) {
			this.id = id;
			this.tipo = tipo;
		}
		
		public static Clientes getCliente(Long id,TipoServicio tipo){
			Clientes cliente = null;
			for(Clientes elemento: Clientes.values()){
				if (elemento.getId() == id && elemento.getTipo().equals(tipo)){
					cliente = elemento;
					break;
				}
			}
			return cliente;
		}

		public Long getId() {
			return id;
		}

		public TipoServicio getTipo() {
			return tipo;
		}
		
	}
	
	public enum WebServices {
		  LORANTMS_PROD(ProveedorServicio.LORANTMS,"https://grupo.lmsmexico.com.mx/wslmms/lmscover_serv1.asmx","C:\\ArchivoSIAFA\\certificados\\keystore.jks",true)
		, DEABOLD_PROD(ProveedorServicio.DIEBOLD,"http://10.1.101.55:8020/Service1.asmx","",true)
		, MYSUITE_PROD(ProveedorServicio.MYSUITE,"https://www.mysuitecfdi.com/mx.com.fact.wsfront/FactWSFront.asmx","C:\\certificados\\keystore.jks",true)
		, MURGUIA_PROD(ProveedorServicio.MURGUIA,"http://sisefmurguia.com/wsmc/wsmaestro.asmx/","",true)
		
		, LORANTMS_DESA(ProveedorServicio.LORANTMS,"http://grupo.lmsmexico.com.mx/wspruebas/","",false)
		, DEABOLD_DESA(ProveedorServicio.DIEBOLD,"http://10.1.101.55:8020/Service1.asmx","",false)
		, MYSUITE_DESA(ProveedorServicio.MYSUITE,"https://www.mysuitecfdi.com/mx.com.fact.wsfront/FactWSFront.asmx","C:\\certificados\\keystore.jks",false)
		, MURGUIA_DESA(ProveedorServicio.MURGUIA,"http://sisefmurguia.com/wsmcqa/wsmaestro.asmx/","",false)
		, SIXBELL_DESA(ProveedorServicio.SIXBELL,"http://10.1.9.40/siafa/wssixbellregistro.asmx/","",false);
		
		  
		  
		private final ProveedorServicio proveedor;
		private final String url;
		private final String certificadoPath;
		private final boolean produccion;

		
		private WebServices(ProveedorServicio proveedor, String url, String certificadoPath,boolean produccion) {
			this.proveedor = proveedor;
			this.url = url;
			this.certificadoPath = certificadoPath;
			this.produccion = produccion;
		}

		public ProveedorServicio getProveedor() {
			return proveedor;
		}

		public String getUrl() {
			return url;
		}

		public String getCertificadoPath() {
			return certificadoPath;
		}

		public boolean isProduccion() {
			return produccion;
		}

	}
	
	public enum WSActions {
		
		  LRN_CANCELACION(ProveedorServicio.LORANTMS, "lrnCancelacion","http://tempuri.org/lmscover_serv1/Service1/Cancelacion_XML","Cancelacion_XML")
		, LRN_COTIZACION(ProveedorServicio.LORANTMS, "lrnCotizacion","http://tempuri.org/lmscover_serv1/Service1/Cotiza_XML","Cotiza_XML")
		, LRN_EMISION(ProveedorServicio.LORANTMS, "lrnEmision","http://tempuri.org/lmscover_serv1/Service1/Emite_XML","Emite_XML")
		, LRN_REIMPRESION(ProveedorServicio.LORANTMS, "lrnReimpresion","http://tempuri.org/lmscover_serv1/Service1/Reimpresion_XML","Reimpresion_XML")				
		, LRN_MARCA(ProveedorServicio.LORANTMS, "lrnMarca","http://tempuri.org/lmscover_serv1/Service1/Marca_XML","Marca_XML")
		, LRN_TIPO(ProveedorServicio.LORANTMS, "lrnTipo","http://tempuri.org/lmscover_serv1/Service1/Tipo_XML","Tipo_XML")
		, LRN_DESCRIPCION(ProveedorServicio.LORANTMS, "lrnDescripcion","http://tempuri.org/lmscover_serv1/Service1/Descripcion_XML","Descripcion_XML")
		, LRN_VEHICULOS(ProveedorServicio.LORANTMS, "lrnVehiculos","http://tempuri.org/lmscover_serv1/Service1/Vehiculos_XML","Vehiculos_XML")
		, LRN_REACTIVAR_COTIZACION(ProveedorServicio.LORANTMS, "lrnReactivarCotizacion","http://tempuri.org/lmscover_serv1/Service1/Reactivar_Cotizacion_XML","Reactivar_Cotizacion_XML")
		
		, MST_REQ_TRANSACTION(ProveedorServicio.MYSUITE, "mstRequestTransaction","http://www.fact.com.mx/schema/ws/RequestTransaction","RequestTransaction")		
		, MST_SSL_TRANSACTION(ProveedorServicio.MYSUITE, "mstSSLTransaction","http://www.fact.com.mx/schema/ws/SSLTransaction","SSLTransaction")
		, MST_SECURE_TRANSACTION(ProveedorServicio.MYSUITE, "mstSecureTransaction","http://www.fact.com.mx/schema/ws/SecureTransaction","SecureTransaction")   
		, MST_MYSUITE_TRANSACTION(ProveedorServicio.MYSUITE, "mstMySuiteTransaction","http://www.fact.com.mx/schema/ws/MySuiteTransaction","MySuiteTransaction")
		, MST_SERVICE_CALL(ProveedorServicio.MYSUITE, "mstServiceCall","http://www.fact.com.mx/schema/ws/ServiceCall","ServiceCall")
		
		, DBL_DOC_VIEWER(ProveedorServicio.DIEBOLD, "dblDocViewer","http://tempuri.org/docViewer","docViewer")
		, DBL_GET_DOCUMENT_LIST(ProveedorServicio.DIEBOLD, "dblGetDocumentList","http://tempuri.org/getDocumentList","getDocumentList")
		, DBL_IMPORT_DOCUMENT(ProveedorServicio.DIEBOLD, "dblImportDocument","http://tempuri.org/ImportDocument","ImportDocument")
		, DBL_DELETE_DOCUMENT_ID(ProveedorServicio.DIEBOLD, "dblDeleteDocumentID","http://tempuri.org/DeleteDocumentID","DeleteDocumentID")		
		, DBL_RETRIEVE_EVENTLOG(ProveedorServicio.DIEBOLD, "dblRetrieveEventLog","http://tempuri.org/retrieve_EventLog","retrieve_EventLog")		
		, DBL_INSERT_CATEGORIES(ProveedorServicio.DIEBOLD, "dblInsertCategories","http://tempuri.org/InsertCategories","InsertCategories")
		, DBL_DELETE_CATEGORIES(ProveedorServicio.DIEBOLD, "dblDeleteCategories","http://tempuri.org/DeleteCategories","DeleteCategories")
		, DBL_UPDATE_CATEGORIES(ProveedorServicio.DIEBOLD, "dblUpdateCategories","http://tempuri.org/UpdateCategories","UpdateCategories")		
		, DBL_CONSULTA_DOC_TYPE_ID(ProveedorServicio.DIEBOLD, "dblConsultaDocTypeId","http://tempuri.org/ConsultaDocTypeId","ConsultaDocTypeId")
		, DBL_CONSULTA_DOC_TYPE_DESCRIPTION(ProveedorServicio.DIEBOLD, "dblConsultaDocTypeDescription","http://tempuri.org/ConsultaDocTypeDescription","ConsultaDocTypeDescription")
		
		, MURGUIA_CONSULTA_POLIZA(ProveedorServicio.MURGUIA, "AutosConsultaPoliza","http://tempuri.org/AutosConsultaPoliza","AutosConsultaPoliza")
		, MURGUIA_COTIZA_SEGURO(ProveedorServicio.MURGUIA, "AutosCotizaSeguro","http://tempuri.org/AutosCotizaSeguro","AutosCotizaSeguro")
		, MURGUIA_EMISION_SEGURO(ProveedorServicio.MURGUIA, "AutosEmisionSeguro","http://tempuri.org/AutosEmisionSeguro","AutosEmisionSeguro")
		
		, SIXBELL_REGISTRA_ACCION(ProveedorServicio.SIXBELL, "registra_accion_cobranza","http://sixbell.com/registra_accion_cobranza","registra_accion_cobranza")
		, GENERAR_TOKEN(ProveedorServicio.CIBANCO, "PBPSWsPuc/generaToken","http://tempuri.org/PBPSWsPuc/generaToken","PBPSWsPuc/generaToken")
		, CONSULTAR_CLIENTE(ProveedorServicio.CIBANCO, "PBPSWsPuc/api/automotriz/consulta/cliente","http://tempuri.org/PBPSWsPuc/api/automotriz/consulta/cliente","PBPSWsPuc/api/automotriz/consulta/cliente")
		, GUARDAR_CLIENTE(ProveedorServicio.CIBANCO, "PBPSWsPuc/api/automotriz/guardar/cliente","http://tempuri.org/PBPSWsPuc/api/automotriz/guardar/cliente","PBPSWsPuc/api/automotriz/guardar/cliente")
		, CONSULTAR_DOCS(ProveedorServicio.CIBANCO, "PBPSWsPuc/api/automotriz/checkListDocumento","http://tempuri.org/PBPSWsPuc/api/automotriz/checkListDocumento","PBPSWsPuc/api/automotriz/checkListDocumento")  
		, RECUPERA_DOC(ProveedorServicio.CIBANCO, "PBPSWsPuc/api/automotriz/recupera/documento","http://tempuri.org/PBPSWsPuc/api/automotriz/recupera/documento","PBPSWsPuc/api/automotriz/recupera/documento")
		
		, CIB_GUARDA_DOC(ProveedorServicio.CIBANCO, "api/docs/buscar/guardaDoc","api/docs/buscar/guardaDoc","api/docs/buscar/guardaDoc")
		, CIB_RECUPERA_DOC(ProveedorServicio.CIBANCO, "api/docs/buscar/recuperaDoc","api/docs/buscar/recuperaDoc","api/docs/buscar/recuperaDoc")
		, CIB_LISTA_X_SOLICITUD(ProveedorServicio.CIBANCO, "api/docs/buscar/listaDocXSolicitud","api/docs/buscar/listaDocXSolicitud","api/docs/buscar/listaDocXSolicitud")  
		
		;
		private final ProveedorServicio proveedor;
		private final String key;
		private final String soapAction;
		private final String postMethod;
		
		
		private WSActions(ProveedorServicio proveedor, String key, String soapAction, String postMethod) {
			this.proveedor = proveedor;
			this.key = key;
			this.soapAction = soapAction;
			this.postMethod = postMethod;
		}
		
		public ProveedorServicio getProveedor() {
			return proveedor;
		}

		public String getKey() {
			return key;
		}

		public String getSoapAction() {
			return soapAction;
		}

		public String getPostMethod() {
			return postMethod;
		}
		
	}
	
	
	
}
