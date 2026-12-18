package finanmadrid.dominio.procesos.cobros;



public class Parametros 
{
	//public static String ID_TRANS_COMISION = "103,115,122,403,422,500"; -> (TRANS_COMISION)
	//public static String SUPER_COMISION = "103,115,122,403,422"; -> (SUPER_COMISION)
	//payment plan confidence
	public static String INVESTIGACION = "1495.00";
	public static int CORTE_FACTURACION = 23;
	//Claves de Bancos
//	public static final String CARGAR = "Cargar";
//	public static final String BANCO = "Banco";
//	public static final String LIMPIAR = "Limpiar";
	//Descripciones de errores de validacion
	public static final String TIPO_ENCABEZADO = "E";
	public static final String TIPO_DETALLE = "D";
	public static final String TIPO_SUMARIO = "S";
	public static final String SIN_ENCABEZADO = "El archivo no contiene encabezado";
	public static final String FECHA = "La fecha elegida no es igual que la del archivo";
	public static final String IMPORTE = "El formato del importe no es valido";
	public static final String IMPORTE_EFECTIVO = "El formato del importe en efectivo no es valido";
	public static final String REFERENCIA="No tiene referencia";
	public static final String IDENTIFICADOR = "El registro no contiene identificador";
	public static final String FORMATO_TOTAL_REGISTROS = "El formato del total de registros no es valido";
	public static final String TOTAL_REGISTROS = "El total de registro de detalle no es igual que la descripcion en sumario";
	public static final String SIN_SUMARIO = "El archivo no contiene sumario";
	public static final String SENTIDO = "El sentido del archivo no es valido";
	public static final String NO_COBRADO = "NC";
	public static final String ERROR_FORMATO = "El archivo no tiene el formato establecido";
	public static final String ERROR_BANCO = "No existe validacion para este Banco";
	public static final String REFERENCIA_STP="La referencia no es valida para STP";
	public static final String REFERENCIA_BCOPL="La referencia no es valida para Bancoppel";
	public static final String REFERENCIA_CONT="La referencia no esta asociada a un contrato en SIAFA";
	//Claves de Bancos
	public static final String BANAMEX = "69";
	public static final String BANCOMER = "3";
	public static final String HSBC = "4";
	public static final String BANCOMER_INGRESOS = "67";
	public static final String HSBC_INGRESOS = "65";
	public static final String SANTANDER = "1";
	public static final String SCOTIA = "45";
	public static final String STP = "78";
	//Claves de Tipo Archivo
	public static final String REFERENCIADO = "1";
	public static final String DOMICILIADO = "2";
	//Claves de Bancos
	public static final Long DIRECTO = 1L;
	public static final Long SIN_REFERENCIA = 10L;
	public static final Long RED_CUOTA_ORD = 12L;
	public static final Long RED_CUOTA_DIR = 2L;
	public static final Long RED_PLAZO_ORD = 11L;
	public static final Long RED_PLAZO_DIR = 3L;
	public static final Long LIQ_TOTAL = 4L;
	public static final Long LIQ_SINIESTRO = 5L;
	public static final Long LIQ_REFINAN = 6L;
	public static final Long CVE_TIPO_APLICACION[] ={
		//0;PENDIENTE;
		1L,//ORDINARIO;
		2L,//RED. PLAZO DIR;
		3L,//RED. CUOTA DIR;
		4L,//LIQ. TOTAL;
		5L,//LIQ. SINIESTRO;
		6L,//LIQ. REFINAN.;
		//9;CANCELADO;
		//10L,//SIN REFERENCIA;
		11L,//RED. PLAZO ORD.;
		12L//RED. CUOTA ORD.;
		//13;REVERSADO;
	};
	//Ruta Carga Archivos Cobros
	public static final String PATH_COBROS = "C:\\ArchivoSIAFA\\Cobros\\";
	public static final String PATH_COBROS_BIT = "C:\\ArchivoSIAFA\\Cobros\\Bitacora\\";
	public static final String PATH_COBROS_BIT_SD = "C:.ArchivoSIAFA.Cobros.Bitacora.";
	//Mensajes de Error
	public static final String MSJ_NULO = "Error al cargar... Archivo Nulo";
	public static final String MSJ_ARCHIVO = "Error al cargar... Error al Abrir el Archivo";
	public static final String MSJ_BITACORA = "Error al cargar... ver detalles en bitacora";
	public static final String MSJ_CARGA_BD = "Error al cargar... consulte a sistemas";
	public static final String MSJ_ACTUALIZAR = "Error al actualizar";
	public static final String MSJ_ARCHIVO_EXISTE_SERVIDOR = "Error al cargar... Ya Existe un Archivo con el Mismo Nombre en el Servidor ";
	public static final String MSJ_ARCHIVO_EXISTE_BD = "Error al cargar... Ya Existe un Archivo Cargado en el Sistema ";
	public static final String MSJ_ARCHIVO_NC = "Error al generar Archivo de Pagos No Cobrados";
	//Mensajes Exito
	public static final String MSJ_EXITO = "Archivo procesado exitosamente";
	//Ruta Imagenes de Consulta
	public static final String PATH_VERDE = "/media/images/cuadro_verde.gif";
	public static final String PATH_ROJO = "/media/images/cuadroRojo.gif";
	//Descripciones de Consultas
	public static final String MODIFICA_EXITO  = "S";
	public static final String MODIFICA_FALLA  = "N";
	//Mensajes de Error Domiciliado
	public static final String MSJ_ERROR_DOMICILIA_CONSULTA = "Error al Consultar los Datos";
	public static final String MSJ_ERROR_ENCABEZADO = "Error al generar Encabezado";
	public static final String MSJ_ERROR_DETALLE = "Error al generar Detalle";
	public static final String MSJ_ERROR_SUMARIO = "Error al generar Sumario";
	public static final String MSJ_ERROR_BITACORA = "Error al guardar la Bitacora del Archivo";
	public static final String MSJ_ERROR_GENERAR_NOMBRE = "Error al Generar Nombre Archivo";
	public static final String MSJ_EXITO_DOMICILIADO = "El Archivo Fue Generado con Exito";
	//Ruta Carga Archivos Cobros
	public static final String PATH_DOMICILIADO = "C:\\ArchivoSIAFA\\Domiciliados\\";
	public static final String PATH_DOMICILIADO_SD = "C:.ArchivoSIAFA.Domiciliados.";
	//Claves de Penalizaciones
	public static final Long MORATORIOS = 2L;
	public static final Long COBRANZA = 1L;
	public static final Long LIQUIDACION = 3L;
	//Mensajes de Calculo de Moratorios
	public static final String MSJ_ERROR_MORATORIOS_IMPORTE = "Error: El importe Asignado No Puede ser Menor al Importe Pagado, recibo: ";
	public static final String MSJ_ERROR_MORATORIOS = "Error al Cargar la Información";
	public static final String MSJ_ERROR_MORATORIOS_CALCULO = "Error al Calcular, Intente nuevamente";
	public static final String MSJ_ERROR_MORATORIOS_GUARDAR = "Error al Guardar la Información";
	public static final String MSJ_EXITO_MORATORIOS_GUARDAR = "La Información se Guardo con Exito";
	public static final String PATH_DOMICILIADOS = "C:\\ArchivoSIAFA\\Domiciliados\\";
	public static final String IDENTIFICADOR_ARCHIVO_DOM = "DCB";
	public static final String IDENTIFICADOR_ARCHIVO_DOM_CECOBAN = "E01143A2.A30";
	public static final String EXTENCION_ARCHIVO_DOM = ".DOM";
	public static final String EXTENCION_ARCHIVO_DOM_CECOBAN = ".TXT";
	//Mensajes de PAGOS MANUALES
	public static final String GUARDA_EXITO = "Se Guardaron Correctamente los Datos...";
	public static final String GUARDA_FALLA = "Existio Error al Guardar los Datos...";
	//Constantes Proceso Aplicacion de Pagos
	public static final int CONTRATO_INI = 0;
	public static final int CONTRATO_FIN = 12;
	public static final String MSJ_ERROR_SIN_REFERENCIA = "No existe la Referencia en la BD";
	public static final String MSJ_ERROR_REFERENCIA = "Error al obtener la Referencia";
	public static final String MSJ_ERROR_PENDIENTES = "Pagos Pendientes";
	public static final String MSJ_ERROR_GUARDAR= "Error al Guardar";
	public static final String MSJ_ERROR_GUARDAR_EXISTE= "Error al Guardar, Ya Existe el Registro";
	public static final String ERROR_APLICAR_PAGOS = "Error al Ejecutar el Proceso Aplicacion de Pagos ";
	public static final String MSJ_ERROR_STATUS= "Estatus Invalido de la Operacion";
	
	public static final String MSJ_ERROR_PASSWORD= "Error Password Actual Incorecto";
	public static final String MSJ_ERROR_DIF_PASSWORD= "Error Password Nuevo";
	public static final String MSJ_ERROR_GUARDAR_PASS= "Error Guardar Cambio";
	public static final String MSJ_EXITO_GUARADAR_PASS= "Actulización Exitosa";
	
	public static final String MSJ_ERROR_USUARIO= "Ya existe un Usuario con ese Nombre";	
	public static final String MSJ_EXITO_GUARDAR= "Los Datos Fueron Guardados Exitosamente";
	public static final String MSJ_ERROR_FUNCION= "Error al Ejectutar la Funcion";
	
	public static final String MSJ_EXITO_ELIMINAR= "Los Datos Fueron Eliminados con Exito";
	public static final String MSJ_ERROR_ELIMINAR= "Error al Eliminar los Datos";
	public static final String MSJ_ERROR_DUPLICADOS= "Error al Guardar, Ya existe Objeto";
	
	public static final String MSJ_ERROR_PLAZOS_MAXIMOS = "Debe registrar plazos maximos";
	
	public static final String CVE_STATUS_REVERSO = "7,8,19,20,18,21,9,58,22,23,10";
	
	public static final String REVER_ALTA = "100,103,121,122";
	public static final String REVER_FACT = "110";
	public static final String REVER_COM_FIS = "50";
	public static final String REVER_COM_MOR = "51";
	public static final Long SIN_FACTURAR = 0L;
	public static final Long FACTURARADO = 1L;
	public static final Long PAGADO = 7L;
	
	//public static final String MSJ_ERROR_REVERSAR = "Error al Reversar";
	//public static final String MSJ_EXITO_REVERSAR = "Reverso Exitoso";
	
	//public static final Long ORDINARIO = 1L;
	//public static final Long REVERSO = 2L;
	public static final Long PROC_ACTIVATE = 1L;
	//cat referencias
	public static final Long RDET_COBRO = 1L;
	public static final Long RACTIVATE = 4L;
	//public static final String ST_DOMICILIA = "P_DATOS_DOMICILIA";
	public static final String VW_DOMICILIA = "VW_DATOS_DOMICILIA";
	public static final String VW_MORATORIO = "VW_DATOS_MORATORIO";
	public static final String VW_LAYOUT = "vw_layout_contables";
	public static final String VW_CEDIDA = "vw_rpt_com_cedida";
	public static final String VW_APERTURA = "vw_rpt_com_apertura";
	public static final String VW_IMPAGADOS = "vw_impagados";
	public static final String VW_INSOLVENCIAS = "Vw_Insolvencias";
	public static final String MSJ_ERROR_PLAZOS= "Error Limites de Plazo Incorrectos";
	
	public static final String ID_BANCOS_COBROS = "1,45,65,67,69,76,78,75,83,84,85,86,87,88";
	public static final String ID_BANCOS_COMISIONISTAS = "65,66,67,68,69,46,52,53,71,73";
	//public static final String ID_BANCOS_CARGA_COBROS = "1,45,65,66,67,68,69";->(BANCOS_CARGA_COBROS) 
	public static final String ID_BANCOS_FMM = "65,66,67,68,69,46,52,53,71,73,74";
	public static final String ID_TIPOS_ARCHIVOS = "1,2";
	public static final String ID_BANCOS_DOMICILIA = "2,45";
	public static final String ID_BANCOS_DOMICILIA_CLIENTE = "1,2,3,4,45"; 
	/*
		1	SANTANDER SERFIN	014
		2	BANAMEX				002
		3	BBVA BANCOMER		012
		4	HSBC				021
		45	SCOTIABANK INVERLAT	044
	 */
	public static final String CVE_BANCOS_RST_DOM = "CVE_BANCOS_RST_DOM";
	//FACTURACION 
	public static final String PATH_LOG_FACTURACION = "C:\\ArchivoSIAFA\\Facturacion\\";

	//Parametros para generacion de archivos de Estado de cuenta
	public static final String PATH_ESTADO_CUENTA = "C:\\ArchivoSIAFA\\EstadoCuenta\\";
	public static final String NOMBRE_ESTADO_CUENTA = "EdoCuenta";
	
//	public static final String mkParam(String pname, boolean quote) //CVE_BANCOS_COBROS = "014,002,012,021,044";
//	{
//		CatParametrosExtDAO cpdao = new CatParametrosExtDAO();
//		List<CatParametros>params = cpdao.findByProperty("valor", pname);
//		for(CatParametros param : params)
//		{
//			if(quote)
//				return "'" + param.getDescripcion().replace(",", "','") + "'";
//			return param.getDescripcion();
//			
//		}
//		return null;
//	}
}
