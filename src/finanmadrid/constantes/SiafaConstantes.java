package finanmadrid.constantes;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;

public class SiafaConstantes {
	
	public static final Long ID_SOPORTEPRO = 2686L;
	
	public static final Double IVA_VIGENTE = 0.16;
	public static final Long EXCENTO_IVA = 5L;
	public static final Long CERO_LONG = 0L;
	public static final Long UNO_LONG =  1L;
	public static final Long DOS_LONG =   2L;
	public static final Long TRES_LONG =  3L;
	public static final Long CUATRO_LONG =  4L;
	
	public static final Long NOVENTA_Y_NUEVE_LONG =  99L;
	public static final Long CIEN_LONG =  100L;
	
	public static final Long FINAN_30 =  1L;
	public static final Long FINAN_60 =   2L;
	public static final Long FINAN_90 =  3L;
	
	public static final Long FINAN_CUOTA_MINIMA =  19L;	
	public static final Long FINAN_ACLARACION_PAGOS =  28L;	
	public static final Long FINAN_MAYORES_TRES_IMPAGOS =  6L;	
	
	public static final Long MONTO_MINIMO_COBRANZA =  100L;
	public static final Long ACLARACION_PAGOS_COBRANZA =  28L;
	public static final String CARTERA_NO_UTIL =  "CARTERA_NO_UTIL";
	public static final String CARTERA_UTIL =  "CARTERA_UTIL";
	
	public static final String SUCCESS = "success";
	public static final String FAILED = "failed";
	public static final String NOSES = "NOSES";
	public static final String EXITO = "EXITO";
	public static final String FALLA = "FALLA";
	public static final String PASSW = "PASSW";
	public static final String PREG = "PREG";
	public static final String VALIDA = "VALIDA";
	public static final Long   PREGUNTA_CORRECTA = 1L;
	public static final Long   PREGUNTA_INCORRECTA = 2L;
	public static final Long   BLOQUEADO_POR_RESPUESTAS_EQUIVOCADAS = 4L;
	
	public static final String   PESOS_DOMICILIADO = "PESOS_DOMICILIADO";
	
	
	// Estatus	
	public static final String NO_ACTIVO = "N";
	public static final String ACTIVO = "S";
	public static final String ELEMENTO_SELECCIONAR = "------ Seleccionar ------";
	
	public static final String EXCENTO = "1";
	public static final String NO_EXCENTO = "2";
	
	// LayOut Sistema Contable
	public static final String EMPRESA = "02";
	public static final String APLICACION = "FMM";
	public static final String TIPO_POLIZA = "FM      ";
	public static final String CONCECUTIVO_POLIZA = "     1";
	public static final String RENGLON_MAYOR_MILES = "  ";
	public static final String RENGLON_MAYOR_CIENTOS = "   ";
	public static final String RENGLON_MAYOR_DECENAS = "    ";
	public static final String RENGLON_MENOR = "     ";
	public static final String TIPO_MOVIMIENTO = "CA";
	public static final String TIPO_CAMBIO = "000001.000000";
	public static final String DIVISA = "MXP     ";
	public static final String SUCURSAL = "1000    ";
	public static final String DECIMAL = "000001.000000";
	
	public static final String VACIO = "";
	public static final String OSI = "PERFIL_OSI";
	public static final Long   PATH_ARCHIVOS_SCI_GENERA = 101L;
	public static final Long   PATH_ARCHIVOS_SCI_CONSULTA = 102L;
	public static final Long PATH_ARCHIVOS_PAGOS_PROVEEDORES = 103L;
	public static final Long PATH_ARCHIVOS_PAGOS_COMISIONISTAS = 104L;
	public static final Long PATH_ARCHIVOS_SCREENING = 244L;
	public static final Long FTP_CONTABLE = 149L;
	public static final Long FTP_PROVEEDOR = 129L;
	public static final Long FTP_COMISION = 128L;
	public static final Long FTP_SCREENING = 245L;
	public static final Long FTP_IP_SERVIDOR = 125L;
	public static final Long FTP_USUARIO = 126L;
	public static final Long FTP_PASSWORD = 127L;
	public static final Long LIMITE_INTENTOS_BLOQUEO_USUARIO = 130L;
	public static final String  DIAS_USO_SISTEMA = "DIAS_USO_SISTEMA";
	public static final String  DESC_BLOQUEO_DIAS = "BLOQUEADO POR INACTIVIDAD";	
	
	public static final Long PATH_ARCHIVOS_OMNI = 132L;
	public static final String DIAS_CONTEO_PASSWORD = "DIAS_CONTEO_PASSWORD";
	public static final String REGS_NO_PASSWORDS_VALIDAR = "REGS_NO_PASSWORDS_VALIDAR";
	public static final String REGS_NO_MINUTOS_VALIDAR = "REGS_NO_MINUTOS_VALIDAR";
	
	public static final Long FTP_OMNI_IP_SERVIDOR = 142L;
	public static final Long FTP_OMNI_USUARIO = 140L;
	public static final Long FTP_OMNI_PASSWORD = 141L;
	public static final Long FTP_OMNI_DIRECTORIO = 143L;
	
	public static final Long Addresses = 134L;
	public static final Long Customers = 135L;
	public static final Long Transactions = 136L;
	public static final Long Accounts = 137L;
	public static final Long LookUp = 138L;
	public static final Long Branches = 139L;
	
	public static final String PERFILES_DOCUMENTUM_ELIMINAN = "PERFILES_DOCUMENTUM_ELIMINAN";
	public static final String URL_DOCUMENTUM_ELIMINAR = "URL_DOCUMENTUM_ELIMINAR";
	public static final String PERFILES_DOCUMENTUM_CONTROL = "PERFILES_DOCUMENTUM_CONTROL";
	public static final String PERFILES_DOCUMENTUM_SUBIR = "PERFILES_DOCUMENTUM_SUBIR";
	public static final String URL_DOCUMENTUM_VIEW_DOCUMENT = "URL_DOCUMENTUM_VIEW_DOCUMENT";
	public static final String PERFILES_FORMATOPAGO_ANALISTA = "PERFILES_FORMATOPAGO_ANALISTA";
	public static final String PERFILES_CONTABILIDAD = "PERFILES_CONTABILIDAD";
	public static final String FORMATOPAGO_AREA1 = "CREDITO";
	public static final String FORMATOPAGO_AREA2 = "MESA DE CONTROL";
	public static final String FORMATOPAGO_AREA3 = "TESORERIA";
	public static final String SEGUIMIENTO_AREA_FORMA = "FORMALIZACION";
	public static final String SEGUIMIENTO_AREA_MESA = "MESA DE CONTROL";
	public static final Long ESTATUS_MESACONTROL = 2L;
	public static final Long ESTATUS_TESORERIA = 3L;
	public static final Long ESTATUS_RECHAZADO = 4L;
	public static final Long ESTATUS_ANALISTACREDITO = 1L;
	
	public static final Short SEGUIM_REVISA_SIN_OBSERVACIONES =4;
	public static final Short SEGUIM_REVISA_CON_OBSERVACIONES =3;
	public static final Short SEGUIM_EN_REVISION =2;
	public static final Short SEGUIM_PENDIENTE_DE_REVISAR = 1;
	
	public static final String EMAIL_NPENDI_MESA_CONTROL = "EMAIL_NPENDI_MESA_CONTROL";
	public static final String EMAIL_CC_NPENDI_MESA_CONTROL = "EMAIL_CC_NPENDI_MESA_CONTROL";
	public static final String EMAIL_NPENDI_MESA_OPERADOR = "EMAIL_NPENDI_MESA_OPERADOR";
	public static final String EMAIL_CC_NPENDI_MESA_OPERADOR = "EMAIL_CC_NPENDI_MESA_OPERADOR";
	public static final String EMAIL_NOTIF_MESA_SEG = "EMAIL_NOTIF_MESA_SEG";
	public static final String EMAIL_CC_NOTIF_MESA_SEG = "EMAIL_CC_NOTIF_MESA_SEG";
	
	public static final String EMAIL_ALERTA_ALTO_RIESGO_PLD_TITULAR  = "EMAIL_ALERTA_ALTO_RIESGO_PLD_TITULAR ";
	public static final String EMAIL_ALERTA_ALTO_RIESGO_PLD_COPIA  = "EMAIL_ALERTA_ALTO_RIESGO_PLD_COPIA ";
	public static final String EMAIL_PRINCIPAL_LOCALIZADOR  = "417";
	public static final String EMAIL_CC_LOCALIZADOR  = "418";
	
	public static final String VER_VISTA_COMPLETA_SEGUIMIENTO = "VER_VISTA_COMPLETA_SEGUIMIENTO";
	
	public static final Long PropietarioFNM = 1L;
	public static final Long PropietarioCIB = 2L;
	public static final Long PropietarioCI3 = 3L;
	public static final Long PropietarioCI4 = 4L;
	public static final Long PropietarioCI4O = 5L;
	public static final Long PropietarioCI4D = 6L;
	public static final Long PropietarioMULTIVA = 80L;
	
	//Facturación
	public static final Long PrevioFacturacionPr = 3L;
	public static final Long PrevioFacturacionIn = 2L;
	public static final Long PrevioFacturacionEx = 1L;
	public static final Long PrevioFacturacionOk = 4L;
	public static final Long PrevioFacturacionBen = 10L;
	public static final Long ProcesoFacturacionCat = 5L;
	public static final Long ProcesoFacturacionXml = 6L;
	public static final Long ProcesoFacturacionEmi = 7L;
	public static final Long ProcesoFacturacionInc = 8L;
	public static final Long ProcesoFacturacionOk = 9L;
	public static final Long EmisionEndPoint = 183L;
	public static final Long EmisionCountry = 185L;
	public static final Long EmisionEntity = 184L;
	public static final Long EmisionRequestor = 186L;
	public static final Long EmisionData2 = 187L;
	public static final Long EmisionUserName = 188L;

	public static final Long statusOperacionAprobada = 4L;
	public static final Long statusOperacionRechazada = 5L;
	public static final Long statusOperacionCondicionada = 28L;
	
	public static final String CONVENIO_PDF_SUBPRIME = "CONVENIO_PDF_SUBPRIME";
	public static final String OBSERVACIONES_APROBADO_SUBPRIME = "OBSERVACIONES_APROBADO_SUBPRIME";
	public static final String COMENTARIOS_COTIZADOR_SUBPRIME = "COMENTARIOS_COTIZADOR_SUBPRIME";
	public static final String SALDOS_VENCIDOS_SCORING_SUBPRIME = "SALDOS_VENCIDOS_SCORING_SUBPRIME";
	public static final String CONDICIONAL_TIME_OUT_BURO_CREDITO = "CONDICIONAL_TIME_OUT_BURO_CREDITO";
	public static final String TIME_OUT_BURO_CREDITO = "TIME_OUT_BURO_CREDITO";
	public static final String PERFILES_MESA_DE_CONTROL = "PERFILES_MESA_DE_CONTROL";
	public static final String PERFILES_MESA_DE_CONTROL_SEG = "PERFILES_MESA_DE_CONTROL_SEG";
	public static final String PERFILES_SOLO_REVISA_MORALES = "PERFILES_SOLO_REVISA_MORALES";
	public static final String PERFILES_AUTORIZACIONES_HOJA_BURO = "PERFILES_AUTORIZACIONES_HOJA_BURO";
	public static final String PERFILES_REVERSAN_PASE_A_FALLIDO = "PERFILES_REVERSAN_PASE_A_FALLIDO";
	public static final String DIAS_HABILES_COBRANZA_COBRADOR = "DIAS_HABILES_COBRANZA_COBRADOR";
	public static final String DIAS_HABILES_COBRANZA_GERENTE = "DIAS_HABILES_COBRANZA_GERENTE";

	public static final Long GERENTE_CONTABILIDAD = 116L;
	public static final Long ANALISTA_CREDITO = 102L;
	public static final Long OPERATIVO_CONTABILIDAD = 117L; 
	public static final Long EXPEDIENTE_SI_VALIDADO = 1L;
	public static final Long EXPEDIENTE_NO_VALIDADO = 2L;
	
	public static final Long ESTATUS_SOLICITUD_SA = 1L;
	public static final Long ESTATUS_SOLICITUD_MC = 2L;
	public static final Long ESTATUS_SOLICITUD_TE = 3L;
	public static final Long ESTATUS_SOLICITUD_AN = 4L;
	public static final Long ESTATUS_SOLICITUD_PA = 5L;
	
	public static final Long PERFIL_ANALISTA = 102L;
	public static final Long PERFIL_GERENTE_CREDITO = 103L;
	public static final Long PERFIL_DIRECTOR_CREDITO = 104L;
	public static final Long PERFIL_FORMALIZADOR = 132L;
	public static final Long PERFIL_DIRECTOR_COMERCIAL = 114L;
	
	public static final Long CALL_CENTER = 122L;
	
	
	public static final String OFICINA_NORTE = "D.F. NORTE";
	public static final String OFICINA_SUR = "D.F. SUR";
	public static final String OFICINA_CENTRO = "D.F. CENTRO";
	public static final String OFICINA_SANTAFE = "SANTA FE";
	public static final String OFICINA_GUADALAJARA = "GUADALAJARA";
	public static final String OFICINA_PUEBLA = "PUEBLA";
	public static final String OFICINA_CANCUN = "CANCUN";
	
	public static final String OFICINA_BAJIO = "BAJIO";
	public static final String OFICINA_METRO1 = "METRO 1";
	public static final String OFICINA_METRO2 = "METRO 2";
	public static final String OFICINA_NORESTE = "NORESTE";
	public static final String OFICINA_OCCIDENTE = "OCCIDENTE";
	public static final String OF_MULTIMARCA = "OF MULTIMARCA";
	
	public static final BigDecimal MESES_POR_ANIO = new BigDecimal(12);
	
	//COBROS - TIPO DE PAGO
	public static final Long SINESPECIFICAR = 0L;
	public static final Long EFECTIVO = 1L;
	public static final Long CHEQUE = 2L;
	public static final Long TRANSFERENCIA = 3L;
	public static final Long DOMICILIADO = 4L;
	
	public static final Long EFECTIVO_ELECTRONICO = 5L;
	public static final Long CHEQUE_DE_COBRO = 6L;
	public static final Long CHEQUE_EN_FIRME = 7L;
	public static final Long CON_CHEQUE_REMESA = 8L;
	public static final Long CHEQUE_BBVA = 9L;
	public static final Long CONVENIO_TN = 10L;
	public static final Long CON_COMPRAVENTA = 11L;
	public static final Long EFECTIVO_SUCURSAL = 12L;
	public static final Long INTERBANCARIO_CLABE = 13L;
	public static final Long TARJETA_DE_CREDITO = 14L;
	
	//COBROS - TIPO DE PAGO POR BANCOS
	public static final String SANTANDER_EFECTIVO_1 = "DEP EN EFECTIV";
	public static final String SANTANDER_EFECTIVO_2 = "DEP EFECT ATM";
	public static final String SANTANDER_CHEQUE_1 = "DEP CHEQ N CGO";
	public static final String SANTANDER_CHEQUE_2 = "DEP S B COBRO";
	public static final String SANTANDER_TRANSFERENCIA = "AB TRANS ELECT";
	public static final String SANTANDER_TRANSFERENCIA_RAP = "AB TR RAP SANT";
	public static final String SANTANDER_REFERENCIA = "1";
	
	
	public static final String SCOTIABANK_EFECTIVO = "EFE";
	public static final String SCOTIABANK_CHEQUE_1 = "CHQ";
	public static final String SCOTIABANK_CHEQUE_2 = "   ";
	public static final String SCOTIABANK_TRANSFERENCIA = "TRA";
	
	public static final String BANAMEX_EFECTIVO_1 = "10";
	public static final String BANAMEX_EFECTIVO_2 = "12";
	public static final String BANAMEX_CHEQUE_1 = "11";
	public static final String BANAMEX_CHEQUE_2 = "13";
	public static final String BANAMEX_CHEQUE_3 = "14";
	public static final String BANAMEX_CHEQUE_4 = "20";
	public static final String BANAMEX_CHEQUE_5 = "21";
	public static final String BANAMEX_CHEQUE_6 = "52";
	public static final String BANAMEX_TRANSFERENCIA_1 = "24";
	public static final String BANAMEX_TRANSFERENCIA_2 = "51";
	public static final String BANAMEX_TRANSFERENCIA_3 = "25";
	public static final String BANAMEX_TRANSFERENCIA_4 = "30";
	public static final String BANAMEX_TRANSFERENCIA_5 = "50";
	public static final String BANAMEX_TRANSFERENCIA_6 = "53";
	
	public static final String BBVA_EFECTIVO = "EFE";
	public static final String BBVA_CHEQUE_1 = "CIF";
	public static final String BBVA_CHEQUE_2 = "CIS";
	public static final String BBVA_TRANSFERENCIA = "TRE";
	
	public static final String BBVA_EFECTIVO_ELECTRONICO_Y01 = "Y01";
	public static final String BBVA_CHEQUE_DE_COBRO_Y02 = "Y02";
	public static final String BBVA_CHEQUE_EN_FIRME_Y03 = "Y03";
	public static final String BBVA_CON_CHEQUE_REMESA_Y04 = "Y04";
	public static final String BBVA_CHEQUE_BBVA_Y05 = "Y05";
	public static final String BBVA_CONVENIO_TN_Y06 = "Y06";
	public static final String BBVA_CON_COMPRAVENTA_Y07 = "Y07";
	public static final String BBVA_EFECTIVO_SUCURSAL_Y15 = "Y15";
	public static final String BBVA_INTERBANCARIO_Y16 = "Y16";
	public static final String BBVA_TARJETA_DE_CREDITO_Y17 = "Y17";
	
	public static final String NO_POLIZA = "NO_POLIZA";
	public static final String CERO_STRING = "0";

	//Estatus Operaciones
	public static final Long ESTATUS_VIGENTE = 7L;
	public static final Long ESTATUS_VENCIDO = 8L;
	
	//Seguimiento Comercial Diario
	public static final String SCD_1 = "CuadroDetalleMarca";
	public static final String SCD_2 = "CuadroMarcaResumen";
	public static final String SCD_3 = "DetalleSeguros";
	public static final String SCD_4 = "SegFormaDePago";
	public static final String SCD_5 = "SegOrigen";
	public static final String SCD_6 = "SegOficina";
	public static final String SCD_7 = "SegMensual";
	public static final String SCD_8 = "Solicitudes";
	public static final String SCD_9 = "ContratosPagados";
	public static final String SCD_10 = "CuadroDiario";
	public static final String SCD_11 = "CuadroColocacion";
	public static final String SCD_12 = "CuadroColoAcum";
	public static final String SCD_13 = "CuadroPlazo";
	public static final String SCD_14 = "CuadroTasa";
	public static final String SCD_15 = "CuadroProducto";
	public static final String SCD_16 = "CuadroAnual";
	public static final String SCD_17 = "ServicioAsistencia";
	public static final String SCD_18 = "GarantiaEstetica";
	public static final String SCD_19 = "PlusKey";
	public static final String SCD_20 = "CeroDeducible";
	public static final String SCD_21 = "LlantaRin";
	public static final String SCD_22 = "AsistenciaFuneraria";
	public static final String SCD_23 = "CarCover";
	

	//Localizadores
	public static final String LOC_1 = "Localizadores";
	public static final String LOC_2 = "GarantiaEstetica";
	
	//pago a proveedores 
	public static final String PP_1 = "ServicioAsistenciaPP";
	public static final String PP_2 = "GarantiaEsteticaPP";	
	public static final String PP_3 = "KeysPP";
	public static final String PP_4 = "CeroPP";
	public static final String PP_5 = "LlantaRinPP";
	public static final String PP_6 = "AsistenciaFunerariaPP";
	public static final String PP_7 = "CarCoverPP";
	//excepciones en autorizaciones
	public static final String EXCEPCIONES_MORALES= "ExcepcionesMorales";
	public static final String EXCEPCIONES_FISICAS= "ExcepcionesFisicas";
	//Indicadores Cobranza
	public static final String INDICADOR_TOTAL = "TotalIndicadores";
	public static final String INDICADOR_AVERAGE = "AverageIndicadores";
	public static final String INDICADOR_CONSULTA = "ConsultaIndicadores";
	public static final String INDICADOR_ACLARACION = "ACLARACION";
	public static final String INDICADOR_CUELGAN = "CUELGAN";
	public static final String INDICADOR_ILOCALIZABLE = "ILOCALIZABLE";
	public static final String INDICADOR_MENSAJEBUZON = "MENSAJE EN BUZON";
	public static final String INDICADOR_MENSAJEFAMILIAR = "MENSAJE FAMILIAR";
	public static final String INDICADOR_MENSAJETERCERO = "MENSAJE TERCERO";
	public static final String INDICADOR_NEGATIVAPAGO = "NEGATIVA DE PAGO";
	public static final String INDICADOR_NOCONTESTA = "NO CONTESTA";
	public static final String INDICADOR_PROMESAPAGO = "PROMESA DE PAGO";
	public static final String INDICADOR_SEGUIMIENTOMENSAJE = "SEGUIMIENTO MENSAJE";
	public static final String INDICADOR_SEGUIMIENTOPROMESA = "SEGUIMIENTO A PROMESA";
	public static final String INDICADOR_YAPAGO = "YA PAGO";
	public static final String INDICADOR_TEL_CASA = "CASA";
	public static final String INDICADOR_TEL_TRABAJO = "TRABAJO";
	public static final String INDICADOR_TEL_REFERENCIA = "REFERENCIA";
	public static final String INDICADOR_TEL_CELULAR = "CELULAR";
	public static final String INDICADOR_TEL_OTRO = "OTRO";
	public static final String INDICADOR_LLAMADA_ENTRADA = "LLAMADA DE ENTRADA";
	
	//Diferencia de días Campañia Telefónica
	public static final Long DIFERENCIA_DIAS = 194L;
	

	//Indicador UDIS
	public static final Long INDICADOR_UDIS = 3L;
	public static final Long REPORTE04064 = 64L;
	public static final Long REPORTE04069 = 69L;
	public static final Long REPORTE04067 = 67L;
	public static final Long REPORTE04072 = 72L;
	public static final Long REPORTE0466 = 466L;
	public static final Long REPORTE0471 = 471L;
	
	//Carga srchivos
	public static final Long CALBUROL = 1L;
	public static final Long INFCUALITATIVAL = 2L;
	public static final Long EDOSFINANCIEROSL = 3L;
	public static final Long CALCONSUMOL = 1L;
	public static final String CALBUROS = "Buro Califica";
	public static final String INFCUALITATIVAS = "Informacion Cualitativa";
	public static final String EDOSFINANCIEROSS = "Estados Financieros";
	public static final String CALIFICACONSUMO = "Califica";
	
	public static final String CREDITOS_SIN_ASIGNACION_MORATORIA =  "CREDITOS_SIN_ASIGNACION_MORATORIA"; 
	public static final Long   SUPERVISOR_COBRANZA  = 107L; 
	public static final Long   GERENTE_COBRANZA  = 108L; 
	public static final String MONTO_SEGURO_VIDA =  "MONTO_SEGURO_VIDA"; 
	
	public static final String OPERACIONES_NO_UTILIZADAS_CAT_PONDERADO =  "OPERACIONES_NO_UTILIZADAS_CAT_PONDERADO"; 
	public static final String CONDICION_REPARTO_COBRANZA =  "CONDICION_REPARTO_COBRANZA"; 
	
	public static final String PERFILES_SEGUROS_SUBIDA_DOCUMENTUM = "PERFILES_SEGUROS_SUBIDA_DOCUMENTUM";

	public static final Long ASESOR_FMM = 112L;
	public static final Long COORDINADOR_COMERCIAL = 113L;
	public static final Long PERFIL_ASESOR_EXTERNO = 135L;
	public static final Long PERFIL_SOPORTEPRO = 0L;
	public static final Long PERFIL_ANALISTA_CREDITO = 102L;

	public static final Long NIVEL1_CENTRO = 1L;
	public static final Long NIVEL1_NORTE = 2L;
	public static final Long NIVEL1_SUR = 3L;
	public static final Long NIVEL1_PUEBLA = 4L;
	public static final Long NIVEL1_CANCUN = 11L;
	public static final Long NIVEL1_OFICINA_CENTRAL = 99L;
	public static final Long NIVEL1_GUADALAJARA = 115L;
	
	public static final String SEGURO_VIDA_ACTUAL = "SEGURO_VIDA_ACTUAL";
	
	public static final Long PENDIENTE = 0L;
	public static final Long REVISION = 1L;
	public static final Long NOTIFICADO = 2L;
	public static final Long POR_VALIDAR = 3L;
	public static final Long POR_PAGAR = 4L;
	public static final Long PAGADO = 5L;
	
	
	public static final Long BANCOMER_CLAVE = 3L;
	public static final String BANCOMER = "BANCOMER";
	public static final String INTERBANCARIO = "INTERBANCARIO";
	public static final Long BANCOMER_PAGO = 68L;
	
	public static final Long MESA_DE_CONTROL = 120L;
	public static final Long COBRADOR = 105L;
	public static final Long VISITADOR = 94L;
	public static final Long GERENTE_CREDITO = 103L;
	public static final Long DIRECTOR_CREDITO = 104L;
	public static final Long MIS = 137L;
	public static final Long FORMALIZADOR = 132L;
	public static final Long SUPERVISOR_CREDITO = 138L;
	public static final Long PERFIL_ADMINISTRADOR = 0L;
	public static final String FACULTAD_ELIMINAR = "FACULTAD_ELIMINAR";
	

	public static final String PARAMETRO1_RPTMOP = "PARAMETRO1_RPTMOP";
	public static final String PARAMETRO2_RPTMOP = "PARAMETRO2_RPTMOP";
	public static final String PARAMETRO3_RPTMOP = "PARAMETRO3_RPTMOP";
	public static final String PARAMETRO_CALIDAD = "PARAMETRO_CALIDAD";
	
	public static final Long CALIDAD_INBOUND = 4L;
	public static final Long CALIDAD_TODAS = 1L;
	public static final Long CALIDAD_APROBADO = 7L;
	public static final Long CALIDAD_RECHAZADO = 8L;

	public static final String CANDADO_SWITCH_FTP_OMNI = "CANDADO_SWITCH_FTP_OMNI";
	public static final String CANDADO_AMORTIZACION_COTIZACION = "CANDADO_AMORTIZACION_COTIZACION";
	public static final String CONTINGENCIA_COTIZADOR = "CONTINGENCIA_COTIZADOR";
	public static final String CANDADO_COBRANZA_CURRENT_COVID_MAYO = "CANDADO_COBRANZA_CURRENT_COVID_MAYO";
	public static final String SWITCH_VALIDAR_AVALES_DOCUMENTOS = "SWITCH_VALIDAR_AVALES_DOCUMENTOS";
	public static final String BENEFICIA_DIAS = "BENEFICIA_DIAS";
	
	public static final String SWITCH_ANUAL_NIVELADO = "SWITCH_ANUAL_NIVELADO";
	
	public static final String RESTRICCION_COBROS_GRUPO1_4MESES = "RESTRICCION_COBROS_GRUPO1_4MESES";
	public static final String RESTRICCION_COBROS_GRUPO1_6MESES = "RESTRICCION_COBROS_GRUPO1_6MESES";
	
	public static final String RESTRICCION_COBROS_GRUPO2_4MESES = "RESTRICCION_COBROS_GRUPO2_4MESES";
	public static final String RESTRICCION_COBROS_GRUPO2_6MESES = "RESTRICCION_COBROS_GRUPO2_6MESES";
	public static final String RESTRICCION_COBROS_GRUPO3_4MESES = "RESTRICCION_COBROS_GRUPO3_4MESES";
	public static final String RESTRICCION_COBROS_GRUPO3_6MESES = "RESTRICCION_COBROS_GRUPO3_6MESES";
	public static final String RESTRICCION_COBROS_OTIS_5MESES = "RESTRICCION_COBROS_OTIS_5MESES";
	public static final String RESTRICCION_TIEMPOS_CARENCIA = "RESTRICCION_TIEMPOS_CARENCIA";
	
	public static final Long CUATRO_MESES_DIFERIMIENTO = 4L;
	public static final Long SEIS_MESES_DIFERIMIENTO = 6L;
	public static final Long CINCO_MESES_DIFERIMIENTO = 5L;
	public static final String DOCUMENTUM_FTP_SERVER_USR = "DOCUMENTUM FTP SERVER USR";
	public static final String DOCUMENTUM_FTP_SERVER_PWD = "DOCUMENTUM FTP SERVER PWD";
	
	public static final String VALIDAR_PR = "VALIDAR_PR";
	
	public final static String FTP_HOST_COBROS  = "FTP_HOST_COBROS";
	public final static String FTP_USUARIO_COBROS  = "FTP_USUARIO_COBROS";
	public final static String FTP_PASSWORD_COBROS  = "FTP_PASSWORD_COBROS";
	public final static String FTP_CARPETA_COBROS  = "FTP_CARPETA_COBROS";
	
	public static final String CANDADO_BITACORA_COBROS_CLIENTE = "CANDADO_BITACORA_COBROS_CLIENTE";

	public static final String CIERRE_CONTABLE_CUENTAS_TIPO_CARTERA = "CIERRE_CONTABLE_CUENTAS_TIPO_CARTERA";
	public static final String CIERRE_CONTABLE_CUENTAS_ID_ESTATUS = "CIERRE_CONTABLE_CUENTAS_ID_ESTATUS";
	
	public static final String VALIDAR_LIQUIDAR_COVID = "VALIDAR_LIQUIDAR_COVID";
	public static final String CANDADO_PLAN_CARENCIA_STOPER = "CANDADO_PLAN_CARENCIA_STOPER";
	public static final String CANDADO_PLAN_REESTRUCTURAS_STOPER = "CANDADO_PLAN_REESTRUCTURAS_STOPER";
	public static final String TABLA_CONSIDERA_NOMINAL_Y_COVID = "TABLA_CONSIDERA_NOMINAL_Y_COVID";
	public static final String SWITCH_HIT_BURO_CREDITO = "SWITCH_HIT_BURO_CREDITO";
	public static final String CANDADO_CUOTA_MINIMA = "CANDADO_CUOTA_MINIMA";
	public static final String CANDADO_REESTRUCTURA_COBRANZA = "CANDADO_REESTRUCTURA_COBRANZA";
	public static final String USUARIO_REESTRUCTURAS = "USUARIO_REESTRUCTURAS";
	public static final String CANDADO_APERTURA_REESTRUCTURA = "CANDADO_APERTURA_REESTRUCTURA";
	public static final String ALTA_CONTABILIDAD_REESTRUCTURAS = "ALTA_CONTABILIDAD_REESTRUCTURAS";
	public static final String OMISION_REPORTE_FEE = "OMISION_REPORTE_FEE";
	public static final String CANDADO_VENDEDOR = "CANDADO_VENDEDOR";
	public static final String CANDADO_FILTER_COBROS_REVERSOS_COVID = "CANDADO_FILTER_COBROS_REVERSOS_COVID";
	public static final String CORREO_CLIENTE_FORMALIZACION = "CORREO_CLIENTE_FORMALIZACION";
	public static final String SWITCH_NOMBRE_CLIENTE_BURO = "SWITCH_NOMBRE_CLIENTE_BURO";
	public static final String INDICADOR_TERMINO_COBROS_APLICADOS = "INDICADOR_TERMINO_COBROS_APLICADOS";

	
	public static final String RECA_FISICAS_AE = "RECA_FISICAS_AE";
	public static final String RECA_FISICAS = "RECA_FISICAS";
	public static final String RECA_MORALES = "RECA_MORALES";
	
	public static final String RECA_SUBPRIME_FISICAS_AE = "RECA_SUBPRIME_FISICAS_AE";
	public static final String RECA_SUBPRIME_FISICAS = "RECA_SUBPRIME_FISICAS";
	public static final String RECA_SUBPRIME_MORALES = "RECA_SUBPRIME_MORALES";
	
	public static final String PESO_SCORING_RANGO_102   =  "PESO_SCORING_RANGO_102";
	public static final String PESO_SCORING_RANGO_107   =  "PESO_SCORING_RANGO_107";
	public static final String PESO_SCORING_RANGO_115   =  "PESO_SCORING_RANGO_115";
	public static final String PESO_SCORING_RANGO_132   =  "PESO_SCORING_RANGO_132";
	public static final String PESO_SCORING_RANGO_134   =  "PESO_SCORING_RANGO_134";
	public static final String PESO_SCORING_RANGO_154   =  "PESO_SCORING_RANGO_154";
	public static final String PESO_SCORING_RANGO_90    =  "PESO_SCORING_RANGO_90";
	public static final String PESO_SCORING_RANGO_95    =  "PESO_SCORING_RANGO_95";
	
	public static final String PESO_SCORING_ENGANCHE_90    =  "PESO_SCORING_ENGANCHE_90";
	public static final String PESO_SCORING_ENGANCHE_134    =  "PESO_SCORING_ENGANCHE_134";
	public static final String PESO_SCORING_ENGANCHE_115    =  "PESO_SCORING_ENGANCHE_115";
	public static final String PESO_SCORING_ENGANCHE_95    =  "PESO_SCORING_ENGANCHE_95";
	public static final String PESO_SCORING_ENGANCHE_154    =  "PESO_SCORING_ENGANCHE_154";
	
	public static final String PESO_SCORING_CAPACIDAD_100    =  "PESO_SCORING_CAPACIDAD_100";
	public static final String PESO_SCORING_CAPACIDAD_105    =  "PESO_SCORING_CAPACIDAD_105";
	public static final String PESO_SCORING_CAPACIDAD_122    =  "PESO_SCORING_CAPACIDAD_122";
	public static final String PESO_SCORING_CAPACIDAD_161    =  "PESO_SCORING_CAPACIDAD_161";
	
	public static final String PESO_SCORING_BC_66    =  "PESO_SCORING_BC_66";
	public static final String PESO_SCORING_BC_71    =  "PESO_SCORING_BC_71";
	public static final String PESO_SCORING_BC_81    =  "PESO_SCORING_BC_81";
	public static final String PESO_SCORING_BC_89    =  "PESO_SCORING_BC_89";
	public static final String PESO_SCORING_BC_134    =  "PESO_SCORING_BC_134";
	public static final String PESO_SCORING_BC_167    =  "PESO_SCORING_BC_167";
	public static final String PESO_SCORING_BC_202    =  "PESO_SCORING_BC_202";
	public static final String PESO_SCORING_BC_207    =  "PESO_SCORING_BC_207";
	
	public static final String CANDADO_SCORING_TRIPARTITO = "CANDADO_SCORING_TRIPARTITO";
	public static final String CANDADO_CALIFICACION_AUTOMATICA = "CANDADO_CALIFICACION_AUTOMATICA";
	public static final String CANDADO_GENERAL = "CANDADO_GENERAL";
	public static final String CANDADO_REESTUCTURAS_PROVEEDOR = "CANDADO_REESTUCTURAS_PROVEEDOR";
	public static final String CANDADO_REESTRUCTURAS_RENOVACION_SEGUROS = "CANDADO_REESTRUCTURAS_RENOVACION_SEGUROS";
	public static final String CANDADO_CSV_EXTRAER_CARTERA = "CANDADO_CSV_EXTRAER_CARTERA";
	public static final String CANDADO_PILOTO_SCORING_UTILIZA_SOLICITUD = "CANDADO_PILOTO_SCORING_UTILIZA_SOLICITUD";
	public static final String CANDADO_PILOTO_SCORING_UTILIZA_LIMITE = "CANDADO_PILOTO_SCORING_UTILIZA_LIMITE";
	public static final String CANDADO_PILOTO_SCORING_UTILIZA_SALDO = "CANDADO_PILOTO_SCORING_UTILIZA_SALDO";
	public static final String CANDADO_PILOTO_SCORING_APERTURA_SOLICITUD = "CANDADO_PILOTO_SCORING_APERTURA_SOLICITUD";
	public static final String CANDADO_PILOTO_SCORING_APERTURA_CONTEO = "CANDADO_PILOTO_SCORING_APERTURA_CONTEO";
	public static final String CANDADO_SWITCH_PUC_BUC = "CANDADO_SWITCH_PUC_BUC";
	public static final String CANDADO_LAYOUT_BANCOMER_2022 = "CANDADO_LAYOUT_BANCOMER_2022";
	public static final String DIAS_MAS_EXIGIBILIDAD_COBRANZA = "DIAS_MAS_EXIGIBILIDAD_COBRANZA";
	public static final String USUARIO_PUC_BUC_ASESOR = "USUARIO_PUC_BUC_ASESOR";
	public static final String USUARIO_PUC_BUC_CALIDAD = "USUARIO_PUC_BUC_CALIDAD";
	public static final String USUARIO_PUC_BUC_FORMALIZACION = "USUARIO_PUC_BUC_FORMALIZACION";
	
	
	public static final Long Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios = 1L;
	public static final Long Arrendamiento = 2L;
	public static final Long Regimen_de_Enajenacion_o_Adquisicion_de_Bienes = 3L;
	public static final Long Demas_ingresos = 4L;
	public static final Long Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico = 5L;
	public static final Long Ingresos_por_Dividendos = 6L;
	public static final Long Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales = 7L;
	public static final Long Ingresos_por_intereses = 8L;
	public static final Long Regimen_de_los_ingresos_por_obtencion_de_premios = 9L;
	public static final Long Sin_obligaciones_fiscales = 10L;
	public static final Long Incorporacion_Fiscal = 11L;
	public static final Long Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas = 12L;
	public static final Long Regimen_Simplificado_de_Confianza = 13L;
	public static final Long General_de_Ley_Personas_Morales = 14L;
	public static final Long Personas_Morales_con_Fines_no_Lucrativos = 15L;
	public static final Long Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos = 16L;
	public static final Long Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras = 17L;
	public static final Long Opcional_para_Grupos_de_Sociedades = 18L;
	public static final Long Coordinados = 19L;

	public static final Long CFDI_Gastos_en_general = 13L;
	public static final Long CFDI_Sin_efectos_fiscales   = 24L;
	
	public static final String NOMBRE_COBRANZA_TRAMITADOR_REESTRUCTURAS = "NOMBRE_COBRANZA_TRAMITADOR_REESTRUCTURAS";

	public static final String PORC_UDI_REPORTE_CONCILIA = "PORC_UDI_REPORTE_CONCILIA";

	public static final String SWITCH_FECHA_FIRMA_IMPRESION = "SWITCH_FECHA_FIRMA_IMPRESION";

	public static final String SWITCH_PLD_TRANSACCIONES_OMNI_FECHA = "SWITCH_PLD_TRANSACCIONES_OMNI_FECHA";
	public static final String PERFILES_SUBIR_EXP_POST_VIGENTE = "PERFILES_SUBIR_EXP_POST_VIGENTE";
	public static final String PERFILES_VER_EXP_AUDITORIA = "PERFILES_VER_EXP_AUDITORIA";
	
	public static final String ANEXO_ESTADO_CUENTA = "ANEXO_ESTADO_CUENTA";
	public static final String PROPIETARIOS_ESTADO_CUENTA = "PROPIETARIOS_ESTADO_CUENTA";
 
	
	public static enum CatalogoContingencias {
			COVID_19((short)1,"COVID_19"),ACAPULCO_OTIS((short)2,"ACAPULCO_OTIS");
		private Short id;
		private String descripcion;

		private CatalogoContingencias(Short id) {
			this.id = id;
		}
		private CatalogoContingencias(Short id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Short getId() {
			return new Short(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
	}
	
	public static enum EstatusBiometria {
		SIN_ENROLAR(1L,"SIN_ENROLAR"),EN_PROCESO(2L,"EN_PROCESO"),ENROLADO(3L,"ENROLADO");
		private Long id;
		private String descripcion;

		private EstatusBiometria(Long id) {
			this.id = id;
		}
		private EstatusBiometria(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
	}
	
	
	public static enum DigitoVerificadorNumeracion {
		   TARJETA_DEBITO(2L,"TARJETA_DEBITO"),CLABE_INTERBANCARIA(3L,"CLABE_INTERBANCARIA");
		private Long id;
		private String descripcion;

		private DigitoVerificadorNumeracion(Long id) {
			this.id = id;
		}
		private DigitoVerificadorNumeracion(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
	}

	
	
	
	public static enum ProcesoNegocio {
		   APLICACION_COBROS_LOTE(1L,"APLICACION COBROS LOTE")
		   , DESCARGA_ARCHIVO(2L,"DESCARGA ARCHIVO")
		   , GENERACION_ARCHIVO_EXCEL(3L,"GENERAR ARCHIVO EXCEL")
		   , CONSULTAR_BURO_CREDITO(4L,"CONSULTAR BURO CREDITO")	
		;
	
		private Long id;
		private String descripcion;

		private ProcesoNegocio(Long id) {
			this.id = id;
		}
		
		private ProcesoNegocio(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}

	}
	
	
	public static enum TipoEstatusSeguimientoOperaciones {
		   PENDIENTE_DE_REVISAR(1L,"PENDIENTE_DE_REVISAR")
		 , EN_REVISION(2L,"EN_REVISION")
		 , REVISA_CON_OBSERVACIONES(3L,"REVISA_CON_OBSERVACIONES")
		 , REVISA_SIN_OBSERVACIONES(4L,"REVISA_SIN_OBSERVACIONES");
	
		private Long id;
		private String descripcion;

		private TipoEstatusSeguimientoOperaciones(Long id) {
			this.id = id;
		}
		
		private TipoEstatusSeguimientoOperaciones(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}

	}
	
	public static enum TipoCargaArchivo {
		   RENOVACIONES(1L,"RENOVACIONES")
		 , RECHAZADOS(2L,"RECHAZADOS")
		 , EPRC_CONSUMO(3L,"EPRC CONSUMO")
		 , EPRC_COMERCIAL(4L,"EPRC COMERCIAL")
		;
	
		private Long id;
		private String descripcion;

		private TipoCargaArchivo(Long id) {
			this.id = id;
		}
		
		private TipoCargaArchivo(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}

	}
	
	public static enum NumeracionClasificacionPld {
		BAJO(1L,"BAJO"),ALTO(2L,"ALTO"),PENDIENTE(3L,"PENDIENTE"),MEDIO(4L,"MEDIO"),RECHAZADO(5L,"RECHAZADO");
		private Long id;
		private String descripcion;
		
		private NumeracionClasificacionPld(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static NumeracionClasificacionPld getNumeracionClasificacionPldById(Long id){
			NumeracionClasificacionPld numeracionClasificacionPld = null;
			if (id != null){
				for (int i = 0; i < NumeracionClasificacionPld.values().length; i++) {
					if (NumeracionClasificacionPld.values()[i].getId().equals(id)) {
						numeracionClasificacionPld = NumeracionClasificacionPld.values()[i];
						break;
					}
				} 
			}
			return numeracionClasificacionPld;
		}
	}
	
	
	public static enum NumeracionCoincidenciasPld {
		SIN_COINCIDENCIAS(1L,"SIN_COINCIDENCIAS"),POSITIVO(2L,"POSITIVO"),POSITIVO_NO_RELEVANTE(3L,"POSITIVO_NO_RELEVANTE"),PENDIENTE(4L,"PENDIENTE");
		private Long id;
		private String descripcion;
		
		private NumeracionCoincidenciasPld(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static NumeracionCoincidenciasPld getNumeracionCoincidenciasPldById(Long id){
			NumeracionCoincidenciasPld numeracionCoincidenciasPld = null;
			if (id != null){
				for (int i = 0; i < NumeracionCoincidenciasPld.values().length; i++) {
					if (NumeracionCoincidenciasPld.values()[i].getId().equals(id)) {
						numeracionCoincidenciasPld = NumeracionCoincidenciasPld.values()[i];
						break;
					}
				} 
			}
			return numeracionCoincidenciasPld;
		}
	}
	
	public static enum NumeracionTipoValidarExpedientes {
		EXPEDIENTE_SI_VALIDADO(1L,"EXPEDIENTE_REVISADO"),EXPEDIENTE_NO_VALIDADO(2L,"EXPEDIENTE_NO_REVISADO");
		private Long id;
		private String descripcion;
		
		private NumeracionTipoValidarExpedientes(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static NumeracionTipoValidarExpedientes getNumeracionTipoSesionesAbiertasById(Long id){
			NumeracionTipoValidarExpedientes numeracionTipoValidarExpedientes = null;
			if (id != null){
				for (int i = 0; i < NumeracionTipoValidarExpedientes.values().length; i++) {
					if (NumeracionTipoValidarExpedientes.values()[i].getId().equals(id)) {
						numeracionTipoValidarExpedientes = NumeracionTipoValidarExpedientes.values()[i];
						break;
					}
				} 
			}
			return numeracionTipoValidarExpedientes;
		}
	}
	
	
	
	
	public static enum NumeracionTipoPantalla {
		PANTALLA_POPUP(1L,"PANTALLA_POPUP"),PANTALLA_CALIFICACION(2L,"PANTALLA_CALIFICACION"),PANTALLA_INICIALIZADA(3L,"PANTALLA_INICIALIZADA");
		private Long id;
		private String descripcion;
		
		private NumeracionTipoPantalla(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static NumeracionTipoPantalla getNumeracionDomicilioClienteCnbvById(Long id){
			NumeracionTipoPantalla numeracionTipoPantalla = null;
			if (id != null){
				for (int i = 0; i < NumeracionTipoPantalla.values().length; i++) {
					if (NumeracionTipoPantalla.values()[i].getId().equals(id)) {
						numeracionTipoPantalla = NumeracionTipoPantalla.values()[i];
						break;
					}
				} 
			}
			return numeracionTipoPantalla;
		}
	}
	
	public static enum NumeracionControlExpedientes {
		CONTROLADO(1L,"CONTROLADO"),NO_CONTROLADO(2L,"NO_CONTROLADO");
		private Long id;
		private String descripcion;
		
		private NumeracionControlExpedientes(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static NumeracionControlExpedientes getNumeracionDomicilioClienteCnbvById(Long id){
			NumeracionControlExpedientes numeracionControlExpedientes = null;
			if (id != null){
				for (int i = 0; i < NumeracionControlExpedientes.values().length; i++) {
					if (NumeracionControlExpedientes.values()[i].getId().equals(id)) {
						numeracionControlExpedientes = NumeracionControlExpedientes.values()[i];
						break;
					}
				} 
			}
			return numeracionControlExpedientes;
		}
	}
	
	public static enum Propietario {
		FINANMADRID(1l,"FMM",new Long[] {1L})
//		,CIBANCO(2l,"CIB",new Long[] {2L,3l,4l,5l,6l,7l,8l,9l,10l,11l,12l,13l,14l,15l,16l,17l,18L,19L,20L,21L,22L,23L,24L,25L,26L,27L,28L,29L,30L})
		,CIBANCO(2l,"CIB",ParametrosSistema.obtenerArrayLong(IndiceParametros.VENTAS_CIBANCO))
//		,MULTIVA(80l,"MULTIVA",new Long[] {80L});
		,MULTIVA(80l,"MULTIVA",ParametrosSistema.obtenerArrayLong(IndiceParametros.VENTAS_MULTIVA))
		,IPANEMACI(41l,"BANCOPPEL-CI",new Long[] {41L})
		,IPANEMA(42l,"BANCOPPEL-FNM",new Long[] {42L});

		
		private final Long id;
		@SuppressWarnings("unused")
		private final Long[] clavesCatalogo;
		private final String abreviatura;


		private Propietario(Long id, String abreviatura, Long[] clavesCatalogo) {
			this.id = id;
			this.clavesCatalogo = clavesCatalogo;
			this.abreviatura = abreviatura;
		}

		public Long getId() {
			return id;
		}
		
		
		public Long[] getClavesCatalogo() {
			Long[] clavesCatalogo;
			if (Long.valueOf(2l).equals(this.id)){
				clavesCatalogo = ParametrosSistema.obtenerArrayLong(IndiceParametros.VENTAS_CIBANCO);
			} else if (Long.valueOf(80l).equals(this.id)){
				clavesCatalogo = ParametrosSistema.obtenerArrayLong(IndiceParametros.VENTAS_MULTIVA);
			}else if (Long.valueOf(39l).equals(this.id)){
				clavesCatalogo = new Long[] {39L};
			}else if (Long.valueOf(40l).equals(this.id)){
				clavesCatalogo = new Long[] {40L};
			} else {
				clavesCatalogo =  new Long[] {1L};
			}
			
			return clavesCatalogo;
		}

		public String getAbreviatura() {
			return abreviatura;
		}

		public static Propietario getById(Long id){
			Propietario propietario = null;
			if (id != null){
				for (int i = 0; i < Propietario.values().length; i++) {										
					if (Propietario.values()[i].getId().equals(id)) {
						propietario	= Propietario.values()[i];
						break;
					} else if (!Propietario.FINANMADRID.getId().equals(id) && !Propietario.MULTIVA.getId().equals(id)) {
						for (Long idCibanco:Propietario.CIBANCO.getClavesCatalogo()) {
							if (idCibanco.equals(id)) {
								propietario	= Propietario.CIBANCO;
								break;
							}
						}
						
					}
				} 
			}
			return propietario;
		}
	}

	
	public static enum PropietarioEdoCuenta {
		BANCOPPEL(1l,"BANCOPPEL",new Long[] {39L,40L})
		,IPANEMA(2l,"IPANEMA_NATIVO",new Long[] {41L,42L})//44L
		,STANDAROIL(3l,"STANDARDOIL",new Long[] {43L})
		,IPANEMAMIG(4l,"IPANEMA_MIGRADO",new Long[] {44L});
//		,CIBANCO(2l,"CIB",new Long[] {2L,3l,4l,5l,6l,7l,8l,9l,10l,11l,12l,13l,14l,15l,16l,17l,18L,19L,20L,21L,22L,23L,24L,25L,26L,27L,28L,29L,30L})
//		,CIBANCO(2l,"CIB",ParametrosSistema.obtenerArrayLong(IndiceParametros.VENTAS_CIBANCO))
//		,MULTIVA(80l,"MULTIVA",new Long[] {80L});
//		,MULTIVA(80l,"MULTIVA",ParametrosSistema.obtenerArrayLong(IndiceParametros.VENTAS_MULTIVA));
//		,BANCOPPELCI(39l,"BANCOPPEL-CI",new Long[] {39L})
//		,BANCOPPEL(40l,"BANCOPPEL-FNM",new Long[] {40L});

		
		private final Long id;
		@SuppressWarnings("unused")
		private final Long[] clavesCatalogo;
		private final String abreviatura;


		private PropietarioEdoCuenta(Long id, String abreviatura, Long[] clavesCatalogo) {
			this.id = id;
			this.clavesCatalogo = clavesCatalogo;
			this.abreviatura = abreviatura;
		}

		public Long getId() {
			return id;
		}
		
		
		public Long[] getClavesCatalogo() {
			Long[] clavesCatalogo;
			if (Long.valueOf(1l).equals(this.id)){
				clavesCatalogo = new Long[] {39L,40L};
			} else if (Long.valueOf(2l).equals(this.id)){
				clavesCatalogo = new Long[] {41L,42L}; //44L
			}  else if (Long.valueOf(3l).equals(this.id)){
				clavesCatalogo = new Long[] {43L}; //44L
			} else {
				clavesCatalogo =  new Long[] {44L};
			}
			
			return clavesCatalogo;
		}

		public String getAbreviatura() {
			return abreviatura;
		}

		public static PropietarioEdoCuenta getById(Long id){
			PropietarioEdoCuenta propietario = null;
			if (id != null){
				for (int i = 0; i < PropietarioEdoCuenta.values().length; i++) {										
					if (PropietarioEdoCuenta.values()[i].getId().equals(id)) {
						propietario	= PropietarioEdoCuenta.values()[i];
						break;
					}
//					delse if (!PropietarioEdoCuenta.BANCOPPEL.getId().equals(id) && !PropietarioEdoCuenta.STANDAROIL.getId().equals(id)) {
//						for (Long idCibanco:PropietarioEdoCuenta.IPANEMA.getClavesCatalogo()) {
//							if (idCibanco.equals(id)) {
//								propietario	= PropietarioEdoCuenta.IPANEMA;
//								break;
//							}
//						}
//						
//					}
				} 
			}
			return propietario;
		}
	}	
	
	public static enum TipoCartera {
		CONSUMO(1l),COMERCIAL(2l);
		
		private Long id;

		private TipoCartera(Long id) {
			this.id = id;
		}

		public Long getId() {
			return id;
		}
		
		public static TipoCartera getById(Long id){
			TipoCartera tipoCartera = null;
			if (id != null){
				for (int i = 0; i < TipoCartera.values().length; i++) {
					if (TipoCartera.values()[i].getId().equals(id)) {
						tipoCartera	= TipoCartera.values()[i];
						break;
					}
				} 
			}
			return tipoCartera;
		}
	}
	

	
	public static enum NumeracionDomicilioClienteCnbv {
		DOMICILIO_PRINCIPAL(1L,"DomicilioPrincipal"),DOMICILIO_SECUNDARIO(2L,"DomicilioSecundario");
		private Long id;
		private String descripcion;
		
		private NumeracionDomicilioClienteCnbv(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static NumeracionDomicilioClienteCnbv getNumeracionDomicilioClienteCnbvById(Long id){
			NumeracionDomicilioClienteCnbv numeracionDomicilioClienteCnbv = null;
			if (id != null){
				for (int i = 0; i < NumeracionDomicilioClienteCnbv.values().length; i++) {
					if (NumeracionDomicilioClienteCnbv.values()[i].getId().equals(id)) {
						numeracionDomicilioClienteCnbv	= NumeracionDomicilioClienteCnbv.values()[i];
						break;
					}
				} 
			}
			return numeracionDomicilioClienteCnbv;
		}
	}
	
	public static enum DiasSemana {
		Domingo(1L,"Domingo"), Lunes(2L,"Lunes"), Martes(3L,"Martes"),Miercoles(4L,"Miercoles"),
		Jueves(5L,"Jueves"),Viernes(6L,"Viernes"),Sabado(7L,"Sabado");
		private Long id;
		private String descripcion;
		
		private DiasSemana(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static DiasSemana getDiasSemanaById(Long id){
			DiasSemana diasSemana = null;
			if (id != null){
				for (int i = 0; i < DiasSemana.values().length; i++) {
					if (DiasSemana.values()[i].getId().equals(id)) {
						diasSemana	= DiasSemana.values()[i];
						break;
					}
				} 
			}
			return diasSemana;
		}
	}
	
	
	
	public static enum GeneracionArchivosOmni {
		Addresses(1L,"CUSTADD"), Customers(2L,"CUST"), Transactions(3L,"TXN"),Accounts(4L,"ACC"),LookUp(5L,"LKP"),Branches(6L,"BNK"),Totalizador(7l,"CXFR");
		private Long id;
		private String descripcion;
		
		private GeneracionArchivosOmni(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static GeneracionArchivosOmni getGeneracionArchivosOmniById(Long id){
			GeneracionArchivosOmni generacionArchivosOmni = null;
			if (id != null){
				for (int i = 0; i < GeneracionArchivosOmni.values().length; i++) {
					if (GeneracionArchivosOmni.values()[i].getId().equals(id)) {
						generacionArchivosOmni	= GeneracionArchivosOmni.values()[i];
						break;
					}
				} 
			}
			return generacionArchivosOmni;
		}
	}
	public static enum ArchivosOmniFinasist {
		Addresses(1L,"AR_CUSTADD"), Customers(2L,"AR_CUST"), Transactions(3L,"AR_TXN"),Accounts(4L,"AR_ACC"),LookUp(5L,"AR_LKP"),Branches(6L,"AR_BNK"),Totalizador(7l,"AR_CXFR");
		private Long id;
		private String descripcion;
		
		private ArchivosOmniFinasist(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static ArchivosOmniFinasist getArchivosOmniFinasistById(Long id){
			ArchivosOmniFinasist ArchivosOmniFinasist = null;
			if (id != null){
				for (int i = 0; i < ArchivosOmniFinasist.values().length; i++) {
					if (ArchivosOmniFinasist.values()[i].getId().equals(id)) {
						ArchivosOmniFinasist	= ArchivosOmniFinasist.values()[i];
						break;
					}
				} 
			}
			return ArchivosOmniFinasist;
		}
	}
	
	
	public static enum DatosOmni {
		DEPTNO(78L,"5"), BANKID(79L,"068029"), BANKCODE(80L,"068029"),
		BANKNAME(81L,"FINANMADRID"), PRDCD(82L,"CREDITO"), CASHFLOWTYPE(86L,"CR"),
		MONEDA_NACIONAL(66L,"1"),OTORGAMIENTO_CREDITO(88L,"08"),TRANSFERENCIA(131L,"03");
		private Long id;
		private String descripcion;
		
		private DatosOmni(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static DatosOmni getDatosOmniById(Long id){
			DatosOmni datosOmni = null;
			if (id != null){
				for (int i = 0; i < DatosOmni.values().length; i++) {
					if (DatosOmni.values()[i].getId().equals(id)) {
						datosOmni	= DatosOmni.values()[i];
						break;
					}
				} 
			}
			return datosOmni;
		}
	}
	
	public static enum TiposDocumentos {
		CONTRATO_FACTURAS("A","REGI_C"), SEGUROS("B","REGI_SE"), LOCALIZADORES("C","REGI_LO"),
		IDENTIFICACION_RFC("D","REGI_I"), DOMICILIO("E","REGI_D"), INGRESOS("F","REGI_N"),
		SOLICITUD("G","REGI_S"), BURO("H","REGI_BU"),CARATULA_AUTORIZACION("I","REGI_CA"),
		ESTUDIO_SOCIOECONOMICO("J","REGI_ES"), FORMATO_CARS("K","REGI_FC"),
		ACTA("L","REGI_AC"), RFC("M","REGI_RFC"), ESTADOS_FINANCIEROS("N","REGI_EF"),
		DECLARACIONES("O","REGI_DE"), DICTAMINADOS("P","REGI_DI"), FORMATO_PAGO("Q","REGI_FP"),
		VERIFICACION("R","REGI_V"),ACUSE_ENTREGA("S","REGI_ACU"),PLD("V","REGI_PLD"),OTRO_DOCUMENTO("T","REGI_O"),IDENTIFICACION_AVAL("W","REGI_I_AVAL"),COMPROBANTE_DOMI_AVAL("Z","REGI_D_AVAL");
		private String id;
		private String descripcion;
		
		private TiposDocumentos(String id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public String getId() {
			return id;
		}
		
		public static TiposDocumentos getTiposDocumentosById(Long id){
			TiposDocumentos tiposDocumentos = null;
			if (id != null){
				for (int i = 0; i < TiposDocumentos.values().length; i++) {
					if (TiposDocumentos.values()[i].getId().equals(id)) {
						tiposDocumentos	= TiposDocumentos.values()[i];
						break;
					}
				} 
			}
			return tiposDocumentos;
		}
	}
	
	
	
	
	public static enum Pantallas {
		PAN_MENU(1L)
		,PAN_MENU_SMAF(45l)//SubMenuAaperturaFisica 
		,PAN_MENU_SMAM(46L) // Moral
		,PAN_MENU_SMDO(47L) // Submenu Datos Operacion
		,PAN_MENU_SMAAF(48L) // Submenu
		,PAN_MENU_SMAAM(49L) // Submenu
		,PAN_MENU_FIS(50L) // Menu Principal Moral
		,PAN_MENU_MORA(51L);// Menu Principal Moral

		private Long clave;

		private Pantallas(Long clave) {
			this.clave = new Long(clave);
		}

		public Long getClave() {
			return clave;
		}
	}
	public static enum NivelesLog {
		CONTROLADOR(1L,"Controlador"), NEGOCIO(2L,"Negocio"), PERSISTENCIA(3L,"Persistencia");
		private Long id;
		private String descripcion;
		
		private NivelesLog(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
		
		public static NivelesLog getNivelesLogById(Long id){
			NivelesLog nivelesLog = null;
			if (id != null){
				for (int i = 0; i < NivelesLog.values().length; i++) {
					if (NivelesLog.values()[i].getId().equals(id)) {
						nivelesLog	= NivelesLog.values()[i];
						break;
					}
				} 
			}
			return nivelesLog;
		}
		
		
	}
	
	
	public static enum ActivoInactivo {
		ACTIVO(1L,"S"), INACTIVO(2L,"N");
		private Long id;
		private String descripcion;
		
		private ActivoInactivo(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public String getDescripcion() {
			return descripcion;
		}

		public Long getId() {
			return id;
		}
	}
	
	
	public static enum ContaAsiento {
		ORDINARIO(1L), REVERSO(2L);
		private Long id;

		private ContaAsiento(Long id) {
			this.id = id;
		}

		public Long getId() {
			return id;
		}
	}
	
	public static enum EstatusUsuario {
		ACTIVO(1l,"ACTIVO"),INACTIVO(2l,"INACTIVO"),BAJA(3l,"BAJA");
		private Long clave;
		private String descripcion;
		
		private EstatusUsuario(Long clave, String descripcion) {
			this.clave = clave;
			this.descripcion = descripcion;
		}
		
		public Long getClave() {
			return clave;
		}
		public String getDescripcion() {
			return descripcion;
		}
			
	}
	
	
	/**
	 *  Criterios de búsqueda para las Estadisticas de las operaciones
	 *  
	 * @author amarroqu
	 *
	 */
	public enum CriteriosOE{
		RECIBOS_IMPAGADOS("RECIBOS_IMPAGADOS","recibosImpagados"),
		SALDOS_IMPAGADOS("SALDO_IMPAGADOS","saldoImpagados"),
		SALDO_INSOLUTO("IMPORTE_DUDOSO","importeDudoso"),
		CAPITAL_EXIGIBLE("CAPITAL_EXIGIBLE","capitalExigible"),
		CAPITAL_NO_EXIGIBLE("CAPITAL_NO_EXIGIBLE","capitalNoExigible"),
		MONTO_FINANCIADO("MONTO_FINANCIADO","montoFinanciado");
		
		private String columna;
		private String atributo;
		
		private CriteriosOE(String columna, String atributo) {
			this.columna = columna;
			this.atributo = atributo;
		}

		public String getColumna() {
			return columna;
		}

		public String getAtributo() {
			return atributo;
		}
		
	};
	
	
	public static enum EstatusOperacionGrupos {
		CARTERA_VIVA(1L,ConstantesContable.CARTERA_VIVA,"CARTERA VIVA")
		, LIQUIDADOS(2L,ConstantesContable.LIQUIDADOS,"LIQUIDADOS")
		, FALLIDOS(3L,ConstantesContable.QUEBRANTOS,"FALLIDOS")
		, ANULADOS(4L,ConstantesContable.ANULADOS,"ANULADOS");
		
		private final Long clave;
		private final Long[] group;
		private final String descripcion;
		
		private EstatusOperacionGrupos(Long clave, Long[] group, String descripcion) {
			this.clave = clave;
			this.group = group;
			this.descripcion = descripcion;
		}
		
		public static EstatusOperacionGrupos getEstatusOperacionById(Long id){
			EstatusOperacionGrupos estatusOperacion = null;
			if (id != null){
				for (int i = 0; i < EstatusOperacionGrupos.values().length; i++) {
					if (EstatusOperacionGrupos.values()[i].getClave().equals(id)) {
						estatusOperacion	= EstatusOperacionGrupos.values()[i];
						break;
					}
				} 
			}
			return estatusOperacion;
		}
		public Long getClave() {
			return clave;
		}
		public Long[] getGroup() {
			return group;
		}
		public String getDescripcion() {
			return descripcion;
		}
		
	}
	
	/**
	 * Catalogo estatus de Operacion. Tabla CAT_STATUS_OPERACION 
	 */
	public static enum EstatusOperacion {
		 ANULADO(24L,null),
		 APROBADO(4L,0),
		 CANCELADO(16L,1),
		 CONDICIONADA(28l,2),
		 FALLIDO(58l,null),
		 FRAUDE_DEL_CLIENTE(22l,null),
		 FRAUDE_NO_ATRIBUIBLE(23l,null),
		 IMPRESO(11L,7),
		 INGRESADA(27l,3),
		 JURIDICO(19l,null), 
		 PRE_APROBADA(30l,4),
		 LIQUIDADO(9L,null),
		 LIQUIDADO_POR_REFINANCIAMIENTO(21L,null),
		 LIQUIDADO_POR_SINIESTRO(18L,null),
		 PAGO_PARCIAL_SINIESTRO(12l,null),
		 PARCIAL(17L,null), 
		 RECHAZADO(5L,5),
		 RECONCIDERAR(26l,6), 
		 SINIESTRO(20l,null),
		 TERMINADO(10L,null), 
		 VEHICULO_RETIRADO(25l,null), 
		 VENCIDO(8L,null),
		 VERIFICADA(29L,null),
		 VIGENTE(7L,null),
		 REESTRUCTURADO(31L,null);
		 
		private Long clave;
		private Integer indexValidacion; //indice utilizado en la matriz de validacion del cambio de estatus, modulo autorizaciones

		private EstatusOperacion(Long clave, Integer indexValidacion) {
			this.clave = clave;
			this.indexValidacion = indexValidacion;
		}

		public static EstatusOperacion getEstatusOperacionById(Long id){
			EstatusOperacion estatusOperacion = null;
			if (id != null){
				for (int i = 0; i < EstatusOperacion.values().length; i++) {
					if (EstatusOperacion.values()[i].getClave().equals(id)) {
						estatusOperacion	= EstatusOperacion.values()[i];
						break;
					}
				} 
			}
			return estatusOperacion;
		}
		
		public Long getClave() {
			return clave;
		}

		public Integer getIndexValidacion() {
			return indexValidacion;
		}
		
	}
	
	/**
	 * Nuevos Id,s en el catalogo de estatus de Operacion. Tabla CAT_STATUS_OPERACION 
	 */
	public static enum NuevoIdEstatusOperacion {
		APROBADO(4L),
		RECHAZADO(5L),
		VIGENTE(7L),
		VENCIDO(8L),
		LIQUIDADO(9L),
		TERMINADO(10L),
		IMPRESO(11L),
		CANCELADO(16L),
		PARCIAL(17L),
		LIQUIDACION_POR_SINIESTRO(18L),
		JURIDICO(19L),
		SINIESTRO(20L),
		LIQUIDACION_X_REFINANCIAMIENTO(21L),
		FRAUDE_NO_ATRIB_CLIENTE(23L),
		ANULADO	(24L),
		VEHICULO_RETIRADO(25L),
		RECONSIDERAR(26L),
		INGRESADA(27L),
		CONDICIONADA(28L),
		PRE_APROBADA(30L),
		FALLIDO(58L);

		private long id;
		NuevoIdEstatusOperacion(long id)
		{
			this.id = id;
		}
		
		public Long getId()
		{
			return id;
		}
	}
	
	public static enum Parentesco {
		PADRE(1l,"PADRE O MADRE")
		,HERMANO(2l,"HERMANO O HERMANA")
		,HIJO(3l,"HIJO O HIJA")
		,CONYUGUE(4l,"CONYUGE")
		,OTROS(5l,"OTROS")
		,AMISTAD(6l,"AMISTAD")
		,TRABAJO(7l,"TRABAJO")
		,FAMILIAR(8l,"FAMILIAR");
		
		private Long clave;
		private String descripcion;
		
		private Parentesco(Long clave, String descripcion) {
			this.clave = clave;
			this.descripcion = descripcion;
		}
		
		public Long getClave() {
			return clave;
		}
		public String getDescripcion() {
			return descripcion;
		}
			
	}
	
	/**
	 * Catalogo tipo de persona. Tabla CAT_PERSONAS 
	 */
	public static enum TipoPersona {
		FISICA(1L,"FISICA"), MORAL(2L,"MORAL");
		
		private Long id;
		private String descripcion;

		private TipoPersona(Long id) {
			this.id = id;
		}
		
		private TipoPersona(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
		public static Long getIdByName(String name){
			Long id = null;
			if (Str.tieneValor(name)){
				for (int i = 0; i < TipoPersona.values().length; i++) {
					if (TipoPersona.values()[i].name().equals(name)) {
						id	= TipoPersona.values()[i].getId();
						break;
					}
				} 
			}
			return id;
		}
		public static TipoPersona getTipoPersonaById(Long id){
			TipoPersona tipoPersona = null;
			if (id != null){
				for (int i = 0; i < TipoPersona.values().length; i++) {
					if (TipoPersona.values()[i].getId().equals(id)) {
						tipoPersona	= TipoPersona.values()[i];
						break;
					}
				} 
			}
			return tipoPersona;
		}
	}
	

	public static enum TipoComisionista {
		COMISIONISTA(1L,"COMISIONISTA"), 
		HONORARIOS(2L,"HONORARIOS"), 
		ASIMILADOS(3L,"ASIMILADOS"),
		R_SIMPLIFICADO(4L,"R_SIMPLIFICADO"),
		PERSONA_MORAL_PMI(5L,"PERSONA_MORAL_PMI"),
		PERSONA_FISICA_PFI(6L,"PERSONA_MORAL_PFI"),
		COSTOS_ORIGINACION_CO(7L,"COSTOS_ORIGINACION_CO"),
		COSTOS_OPERACION_RH(8L,"COSTOS_OPERACION_RH"),
		R_SIMPLIFICADO_INCENTIVO(9L,"COSTOS_OPERACION_RH"),
		ASIMILADO_INCENTIVO(10L,"ASIMILADO_INCENTIVO");
		private Long id;
		private String descripcion;

		
		private TipoComisionista(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
		
		public static TipoComisionista getById(Long id){
			TipoComisionista tipoPersona = null;
			if (id != null){
				for (int i = 0; i < TipoComisionista.values().length; i++) {
					if (TipoComisionista.values()[i].getId().equals(id)) {
						tipoPersona	= TipoComisionista.values()[i];
						break;
					}
				} 
			}
			return tipoPersona;
		}
	}
	
	/**
	 * Catalogo de parametros. Tabla CAT_PARAMETROS
	 * 
	 *  @autor amarroqu
	 */
	public static enum ParametrosBD {
		
		BURO_HOST(1L,"HOST SERVICIO BNC"),
		BURO_PUERTO(2L,"PUERTO SERVICIO BNC"),
		BURO_USUARIO(3L,"USUARIO SERVICIO"), 
		BURO_PASSWORD(4L,"PASSWORD SERVICIO"), 
		BURO_PASSWORD_FECHA(12L,"FECHA DE ULTIMO CAMBIO DE PASSWORD DE BURO"),
		CONDICIONAL_TIME_OUT_BURO_CREDITO(157L,"CONDICIONAL_TIME_OUT_BURO_CREDITO"),
		TIME_OUT_BURO_CREDITO(158L,"TIME_OUT_BURO_CREDITO"),
		PAY_TP_APLICA(35L,"TIPO DE COBRO APLICABLE"),
		PATH_AC_TXT_RMI(97L,"Path de archivo para Servicio RMI"),
		BANCOS_CARGA_COBROS(91L,"BANCOS_CARGA_COBROS"),
		PSNL_NAVEGA(43L,"PSNL_NAVEGA"),
		VALIDACION_REVERSO_REDUCCION_DEVENGADA(227L,"VALIDACION_REVERSO_REDUCCION_DEVENGADA");
		private Long id;
		private String descripcion;
		
		private ParametrosBD(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
	}
	
	
	static public List<NombreValor> llenaHoraMinutos(int i) {
		List<NombreValor> datos = new ArrayList<NombreValor>();
		for (int j = 0; j < i; j++) {
			String.valueOf(j);
			datos.add(new NombreValor(Parser.lpad(String.valueOf(j), '0', 2),
					Parser.lpad(String.valueOf(j), '0', 2)));
		}
		return datos;
	}
	
	public static enum FormaLiquidacion {

		FINANCIADO(1L), CONTADO(2L), GRATIS(3L);

		private Long id;
		
		private FormaLiquidacion(Long id) {
			this.id = id;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

	}
	
	//Constantes para RUG
	public static enum TipoTramiteRug {
		//Se incluye solo descripcion para la funcionalidad actual
		INSCRIPCION, CANCELACION/*, TRANSMISION*/	
	}
	
	public static final String ID_NACIONALIDAD = "1";
	public static final String ID_TIPO_GARANTIA = "1";
	public static final String ID_MONEDA = "22";
	public static final String DESC_BIENES_MUEBLES = "VEHICULO DE MOTOR";
	public static final String TERMINOS = "CREDITO AUTOMOTRIZ";
	public static final String TIPO_BIEN_INMUEBLE = "8";
	public static final boolean B_DATOS_MODIFICABLES = false;
	public static final String  PATH_ARCHIVOS_SIAFA = "c:\\ArchivoSIAFA\\";
	public static final String  PATH_SIAFA_PAGOS = "c:\\ArchivoSIAFA\\Pagos\\";
	public static final String CANDADO_SEGURO_ANUAL_MULTIANUAL = "CANDADO_SEGURO_ANUAL_MULTIANUAL";
}
