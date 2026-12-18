package finanmadrid.dominio.archivos;

import java.util.ArrayList;
import java.util.List;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class ArchivoConstantes {

	public static final String SEPARADOR_LAYOUT = "\\|";
	public static final String RUTA_DEFAULT_BITACORA = "C:\\ArchivoSIAFA\\Bitacoras\\LecturaArchivos\\";
	
	
	public enum Archivos {
	  	CARTERA_X_OFICINA("CarteraXOficinas")
	  , MULTIVA_PAGOS("FMM_PagosMultiva")
	  , MULTIVA_MOVIMIENTOS_DIARIOS("FMM_MovimientosDiarios")
	  , MULTIVA_VENCIDOS("FMM_Vencidos")
	  , TASA_PROMEDIO("TasaPromPonderada")
	  , BAJAWARE("Bajaware")
	  , PAGOS_COMISIONISTAS("PagoComisionistas")
	  , PAGOS_COMISIONISTAS_DETALLE("PagoComisionistasDetalle")
	  , PENDIENTES_MESA("PendientesMesa")
	  , PENDIENTES_TESORERIA("PendientesTesoreria")	  
	  , SALDOS_CARTERA("SaldosCartera")
	  , DISPERSION_COBRANZA("DispersionCobranza")
	  , HISTORIA_SOLICITUDES("HistoricoSolicitudes")
	  , GRAVADOS_EXENTOS("GravadosExcentos")
	  , TIEMPOS_REVISION("TiemposRevision")	  
	  , CIERRE_OPERACIONES("CierreOperaciones")
	  , PRODUCTIVIDAD("Productividad")
	  , INDICADORES("Indicadores")
	  , NUEVOS_SEMI("NuevosSeminuevos")
	  , PREAUTORIZADOS("CreditosPreautorizados")
	  , ACCIONISTAS("Accionistas")
	  , CNBV_R04("CNBV_R04")
	  , CNBV_R04_LAYOUT("CNBV_R04_LAYOUT")
	  , SOLICITUDES_COMERCIALES("SolicitudesComerciales")
  	  , LOCALIZADORES("Localizadores")
	  , DEMOGRAFICOS("Demograficos")
	  , INSTALA_LOCALIZADORES("InstalaLoc")
	  , SEGUIMIENTO_COMERCIAL_DIARIO("SeguimientoComercialDiario")	
	  , RECHAZOS("Rechazos")
	  , RECHAZADOS_SHCP("RechazadosSHCP")
	  , MASIVO_COBROS("MasivoCobros")
	  , RENOVACIONES_SEGUROS("RenovacionesSeguros")
	  , AVISO_RENOVACIONES_SEGUROS("AvisoRenovacionesSeguros")
	  , RESULTADO_CAMPANIA("ResultadosCampania")
	  , CONSULTA_RENOVACIONES("ConsultaRenovaciones")
	  , COBRANZA_FMM_COSNUMO("CobranzaFMMConsumo")
	  , COBRANZA_FMM_COMERCIAL("CobranzaFMMComercial")
	  , COBRANZA_CIBANCO_CONSUMO("CobranzaCIBANCOConsumo")		
	  , COBRANZA_CIBANCO_COMERCIAL("CobranzaCIBANCOComercial")
	  , CALIFICACION_CARTERA("CalificacionCartera")
	  ,	BURO_CALIFICA("BuroCalifica")
	  ,	INFORMACION_CUALITATIVA("InformacionCualitativa")
	  ,	ESTADOS_FINANCIEROS("EstadosFinancieros")
	  , REPUVE("ResultadosRepuve")
	  , COBROS_MORATORIOS("CobrosMoratorios")	
	  , COBROS_CONDONADOS("CobrosCondonados")
	  , SEGUIMIENTO_OPERACIONES("SeguimientoOperaciones")
	  , CARTERA_SEGUROS("CarteraSeguros")
	  , CARTERA_TXT("CarteraTXT")
	  , CAT_FINANCIERO("CatFinanciero")
	  , FEE_CIBANCO("FeeCIBanco")
	  
	  , EPRC_COMERCIAL_CARGA("CargaEPRCComercial")	
	  , EPRC_COMERCIAL("EPRC_Comercial")
	  
	  , EPRC_CONSUMO_CARGA("CargaEPRCConsumo")	  
	  , EPRC_CONSUMO("EPRC_Consumo")
	  , EPRC_CONSUMO_2017("EPRC_Consumo_2017")
	  
	  , CUENTAS_VENCIDO_IMPAGADO("CuentasVencidoImp")
	  , CALIFICA_CONSUMO("CalificaConsumo")

	  , DIAS_DE_ATRASO("DiasDeAtraso")
	  , AVALES_VIGENTES("ReporteAvalesVigentes")
	  , COBRANZA_SEPARACION("CobranzaSeparacion")
	  , COBRANZA_SEPARACION_BASE("CobranzaSeparacionBase")
	  


	  , CARGA_PAGO_COMISIONISTAS("CargaPagoComisionistas")
	  , CARGA_TEST_COMISIONISTAS("CargaTestComisionistas")
	  
	  , CARGA_CAT_COMISIONISTAS("CargaCatComisionistas")
	  , CARGA_CAT_COMISIONISTAS_TEST("CargaCatComisionistasTest")
	  	
	  , CIFRAS_COBROS_X_CONCEPTOS("CifrasXConcepto")
	  , CIFRAS_COBROS_X_CUENTAS("CifrasXCuentas")
	  , CIFRAS_COBROS_FALLIDOS("CifrasXFallidos")
	  , CIFRAS_COBROS_INT_NO_VENDIDO("CifrasInteresNoVendido")
	  , CODIGO_POSTAL("CodigoPostal")
	  , TARIFAS("Tarifas")
	  , ASISTENCIA_INTEGRAL("AsistenciaIntegral")
	  , PAGO_COMISIONES_DETALLE_LO("PagoComisionesDetalleLo")
	  , CAPACIDAD_PREDICTIVA_SCORE("CapacidadPredictivaScore")
  	  , PAGO_PROVEEDORES("PagoProveedores")
  	  , CAR_COVER("CarCover")
  	  , PRODUCTOS_GENERAL("ProductosGeneral")
  	  , PRODUCTOS_BASE_OPERATIVA("ProductosBaseOperativa")
  	  , PRODUCTOS_CNR("ProductosCnr")
  	  , OPERACIONES_COMERCIALES("OperacionesComerciales")
  	  , SCREENING("Screening")
  	  , FAH("FAHTransacciones")
  	  //, SCREENING_TOTAL("Screening Total")
  	  , CONTEO_FACTURAS("Conteo Facturas")
  	  , OPERACIONES_COMERCIALES_ACTIVO("OperacionesComercialesActivo")
  	  , OPERACIONES_COMERCIALES_MENSUALES_CO("OpComercialesMensualesCo")
  	  , OPERACIONES_COMERCIALES_MENSUALES_DI("OpComercialesMensualesDi")
  	  , OPERACIONES_COMERCIALES_MENSUALES("OperacionesComercialesMensuales")
  	  , OPERACIONES_COMERCIALES_TRIME_CO("OpComercialesTrimestralCo")
  	  , OPERACIONES_COMERCIALES_TRIME_DI("OpComercialesTrimestralDi")
  	  , EXCEPCIONES_AUTORIZA("ExcepcionesAut")
  	  , SALDOS_A_FAVOR("SaldosAfavor")
  	  , SALDOS_A_FAVOR_CUENTAS("SaldosAfavorCuentas")
  	  , ADMIN_COBRANZA("RptAdminCobranza")
  	  , PROMESAS_COBRANZA("RptPromesasCobranza")
	  , OPERACIONES_RIESGO("OperacionesRiesgo")
	  , OPERACIONES_RIESGO_AVAL("OperacionesAvalRiesgo")
	  , OPERACIONES_RIESGO_OPERA("OperacionesRiesgoOpera")
	  , OPERACIONES_RIESGO_EXCEP("OperacionesRiesgoExcep")
	  , OPERACIONES_RIESGO_BURO("OperacionesRiesgoBuro")	
	  , OPERACIONES_RIESGO_SCORING("OperacionesRiesgoScoring")
	  , MASIVO_TEST_COBRANZA("MasivoTestCobranza")
	  , MASIVO_COBRANZA("MasivoCobranza")
	  , BENEFICIADOS_COVID("BeneficiadosCOVID19")
	  , REVERSOS_RENOVACION_SEGUROS("ReversosRenovacionSeguros")
	  , INTERESES_DIFERIDOS("interesesDiferidos")
	  , SOLICITUDES_SUBPRIME("SolicitudesSubPrime")
	  , CONTRATOS_SUBPRIME("ContratosSubPrime")
	  //, REESTRUCTURAS("ReporteDiferimiento")
	  , MASIVO_TEST_FALIDOS_COBRANZA("MasivoTestFallidosCobranza")
	  , MASIVO_FALLIDOS_COBRANZA("MasivoFallidosCobranza")
	  , MASIVO_TEST_MONTO_RESERVA_EPRC("MasivoTestMontoReservaEprc")
	  , MASIVO_MONTO_RESERVA_EPRC("MasivoMontoReservaEprc")
	  , RENOVACIONES_NIVELADO("RenovacionesNivelado")
	  , MASIVO_LOCALIZADOES_INSTALADOS("MasivoLocalizadoresInstalados")
	  , MASIVO_VENTA_CARTERA("MasivoVentaCartera")
	  , CAT_COMISIONISTAS("CatComisionistas")
	  ,REFERENCIAS_STP("BaseReferenciaPagoSTP")
	  ,MASIVO_PANEL_SOLAR_INICIAL("MasivoPanelSolarInicial")
	  ,MASIVO_PANEL_SOLAR_MORAL_INICIAL("MasivoPanelSolarMoral")
	  ,MASIVO_AUTO_LD_FISICAS("MasivoAutoLdFisicas")
	  ,MASIVO_AUTO_LD_MORALES("MasivoAutoLdMorales")
	  ,MASIVO_CPERS_LD_FISICAS("MasivoCPersLdFisicas")
	  ;	
		
	  private final String nombreArchivo;

		private Archivos(String nombreArchivo) {
			this.nombreArchivo = nombreArchivo;
		}

		public String getNombreArchivo() {
			return nombreArchivo;
		}
	}
	
	public enum ArchivosExcelHoja {
		  GENERAL(Archivos.MULTIVA_PAGOS,"General")
		, PAGOS(Archivos.MULTIVA_PAGOS,"Pagos")
		, ADELANTADOS(Archivos.MULTIVA_PAGOS,"Adelantados")
		, ANTICPADOS(Archivos.MULTIVA_PAGOS,"Anticipados")
		, LIQUIDACIONES_TOTALES(Archivos.MULTIVA_PAGOS,"LiquidacionTotal")
		, LIQUIDACIONES_ADELANTADAS(Archivos.MULTIVA_PAGOS,"LiquidacionAdelantadada")
		, LIQUIDACIONES_ANTICIPADAS(Archivos.MULTIVA_PAGOS,"LiquidacionAnticipada")
		, INCREMENTOS(Archivos.MULTIVA_PAGOS,"Incrementos")
		, BW_CLIENTES(Archivos.BAJAWARE,"1_Clientes")
		, BW_PERSONAS_MORALES(Archivos.BAJAWARE,"11_DatosPM")
		, BW_BURO_COMERCIAL(Archivos.BAJAWARE,"112_BuroComer") 
		, BW_EF_COMERCIAL(Archivos.BAJAWARE,"113_EF_Comercial")
		, BW_PERSONAS_FISICAS(Archivos.BAJAWARE,"12_DatosPF")
		, BW_LINEA(Archivos.BAJAWARE,"2_Linea")
		, BW_GARANTIAS(Archivos.BAJAWARE,"3_Garantias")
		, BW_CREDITO(Archivos.BAJAWARE,"4_Credito")
		, BW_TRANSAC(Archivos.BAJAWARE,"5_Transac")
		, GE_INTERESES(Archivos.BAJAWARE,"Interes")
	    , GE_COM_APERTURA(Archivos.BAJAWARE,"Com_Apertura")
	    , GE_MORATORIOS(Archivos.BAJAWARE,"Moratorios")
	    , CNBV_R04A0411(Archivos.CNBV_R04,"A0411")
	    , CNBV_R04A0415(Archivos.CNBV_R04,"A0415")
	    , CNBV_R04A0417(Archivos.CNBV_R04,"A0417")
	    , CNBV_R04A0419(Archivos.CNBV_R04,"A0419")
	    , CNBV_R04A0420(Archivos.CNBV_R04,"A0420")
	    , CNBV_R04A0424(Archivos.CNBV_R04,"A0424")
	    , CNBV_R04C0440(Archivos.CNBV_R04,"C0440")
	    , CNBV_R04C0442(Archivos.CNBV_R04,"C0442")
	    , CNBV_R04C0443(Archivos.CNBV_R04,"C0443")
	    , CNBV_R04C0463(Archivos.CNBV_R04,"C0430")
	    , CNBV_R04C0464(Archivos.CNBV_R04,"C0431")
	    , CNBV_R04C0465(Archivos.CNBV_R04,"C0432")
	    , CNBV_R04C0466(Archivos.CNBV_R04,"C0433")
	    , CNBV_R04C0467(Archivos.CNBV_R04,"C0434")
	    , CNBV_R04C0468(Archivos.CNBV_R04,"C0435")
	    , CNBV_R04C0469(Archivos.CNBV_R04,"C0436")
	    , CNBV_R04C0470(Archivos.CNBV_R04,"C0437")
	    , CNBV_R04C0471(Archivos.CNBV_R04,"C0438")
	    , CNBV_R04C0472(Archivos.CNBV_R04,"C0439")
	    
	    , DEMO_TODOS(Archivos.DEMOGRAFICOS,"Todos")
	    , DEMO_FALLIDOS(Archivos.DEMOGRAFICOS,"Fallidos")
		, DEMO_LIQUIDADOS(Archivos.DEMOGRAFICOS,"Liquidados")
		, CUADRO_DETALLE_MARCA(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"CuadroDetalleMarca")
		, CUADRO_MARCA_RESUMEN(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"CuadroMarcaResumen")
		, DETALLE_SEGUROS(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"DetalleSeguros")
		, SEGUROS_FORMA_DE_PAGO(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"SegFormaDePago")
		, SEGUROS_ORIGEN(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"SegOrigen")
		, SEGUROS_OFICINA(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"SegOficina")
		, SEGUROS_MENSUAL(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"SegMensual")
		, SOLICITUDES(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"Solicitudes")
		, CONTRATOS_PAGADOS(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"ContratosPagados")
		, CUADRO_DIARIO(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"CuadroDiario")
		, CUADRO_COLOCACION(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"CuadroColocacion")
		, CUADRO_COLO_ACUM(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"CuadroColoAcum")
		, CUADRO_PLAZO(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"CuadroPlazo")
		, CUADRO_TASA(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"CuadroTasa")
		, CUADRO_PRODUCTO(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"CuadroProducto")
		, CUADRO_ANUAL(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"CuadroAnual")
		, SERVICIO_ASISTENCIA(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"ServicioAsistencia")
		, SERVICIO_ESTETICA(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"GarantiaEstetica")
		, PLUS_KEY(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"PlusKey")
		, CERO_DEDUCIBLLE(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"CeroDeducible")
		, LLANTA_RIN(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"LlantaRin")
		, ASISTENCIA_FUNERARIA(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,"AsistenciaFuneraria")
		, CAR_COVER(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO, "CarCover")
		
		, RECHAZOS(Archivos.RECHAZOS,"Rechazos")
		, TOTAL_INDICADORES(Archivos.INDICADORES,"TotalIndicadores")
		, AVERAGE_INDICADORES(Archivos.INDICADORES,"AverageIndicadores")
		, CONSULTA_INDICADORES(Archivos.INDICADORES,"ConsultaIndicadores")

		, RECHAZADOS_SHCP(Archivos.RECHAZADOS_SHCP,"RechazadosSHCP")
		, MASIVO_COBROS(Archivos.MASIVO_COBROS,"MasivoCobros")
		, RENOVACIONES_SEGUROS(Archivos.RENOVACIONES_SEGUROS,"RenovacionesSeguros")
		, AVISO_RENOVACIONES_SEGUROS(Archivos.AVISO_RENOVACIONES_SEGUROS,"AvisoRenovacionesSeguros")
		, EPRC_CONSUMO(Archivos.EPRC_CONSUMO_CARGA,"Consumo")
		, EPRC_COMERCIAL_CARGA(Archivos.EPRC_COMERCIAL_CARGA,"Carga")
		, COBRANZA_FMM_CONSUMO(Archivos.COBRANZA_FMM_COSNUMO,"Consumo")
		, COBRANZA_FMM_COMERCIAL(Archivos.COBRANZA_FMM_COMERCIAL,"Comercial")
		, COBRANZA_CIBANCO_CONSUMO(Archivos.COBRANZA_CIBANCO_CONSUMO,"Consumo")
		, COBRANZA_CIBANCO_COMERCIAL(Archivos.COBRANZA_CIBANCO_COMERCIAL,"Comercial")
		, CALIFICACION_CARTERA(Archivos.CALIFICACION_CARTERA,"CalificacionCartera")
		, BURO_CALIFICA(Archivos.BURO_CALIFICA,"BuroCalifica")
		, INFORMACION_CUALITATIVA(Archivos.INFORMACION_CUALITATIVA,"InformacionCualitativa")
		, ESTADOS_FINANCIEROS(Archivos.ESTADOS_FINANCIEROS,"EstadosFinancieros")
		, REGISTRO_PUBLICO_VEHICULAR(Archivos.REPUVE,"Detalle")
		, SEGUIMIENTO_OPERACIONES(Archivos.SEGUIMIENTO_OPERACIONES,"contratos")
		, CARTERA_XX(Archivos.CARTERA_TXT,"Cartera")
		
		, TASA_PONDERADA_CONSUMO(Archivos.TASA_PROMEDIO,"TasaPromPonderadaConsumo")
		, TASA_PONDERADA_COMERCIAL(Archivos.TASA_PROMEDIO,"TasaPromPonderadaComercial")
		, TASA_PONDERADA_CONSUMO_OPERADA(Archivos.TASA_PROMEDIO,"TasaPromPonderadaConsumoOpera")
		, TASA_PONDERADA_COMERCIAL_OPERADA(Archivos.TASA_PROMEDIO,"TasaPromPonderadaComercialOpera")
		, FEE_CIBANCO(Archivos.FEE_CIBANCO , "FeeCIBanco")
		, FEE_CIBANCO_DETALLE(Archivos.FEE_CIBANCO , "FeeCIBancoDetalle")
		, CARGA_EPRC(Archivos.EPRC_CONSUMO,"CargaEPRC")
		, CUENTAS_VENCIDO_IMPAGADO(Archivos.CUENTAS_VENCIDO_IMPAGADO , "CuentasVencidoImpagado")
		, EPRC_COMERCIAL(Archivos.EPRC_COMERCIAL , "Comercial")
		
		, CARGA_PAGO_COMISIONISTAS(Archivos.CARGA_PAGO_COMISIONISTAS , "CargaPagoComisionistas")
		, CARGA_TEST_COMISIONISTAS(Archivos.CARGA_TEST_COMISIONISTAS , "CargaTestComisionistas")
		, CARGA_CAT_COMISIONISTAS(Archivos.CARGA_CAT_COMISIONISTAS , "CargaCatComisionistas")
		, CARGA_CAT_COMISIONISTAS_TEST(Archivos.CARGA_CAT_COMISIONISTAS_TEST , "CargaCatComisionistasTest")


		, DIAS_DE_ATRASO(Archivos.DIAS_DE_ATRASO, "DiasDeAtraso")
		, COBRANZA_SEPARACION(Archivos.COBRANZA_SEPARACION, "CobranzaSeparacion")
		, COBRANZA_SEPARACION_BASE(Archivos.COBRANZA_SEPARACION_BASE, "CobranzaSeparacionBase")
		
		, CIFRAS_COBROS_X_CONCEPTOS(Archivos.CIFRAS_COBROS_X_CONCEPTOS, "Conceptos")
		, CIFRAS_COBROS_X_CUENTAS(Archivos.CIFRAS_COBROS_X_CUENTAS, "Cuentas")
		, CIFRAS_COBROS_FALLIDOS(Archivos.CIFRAS_COBROS_FALLIDOS, "Fallidos")
		, CIFRAS_COBROS_INT_NO_VENDIDO(Archivos.CIFRAS_COBROS_INT_NO_VENDIDO, "NoVendidos")
		, CODIGO_POSTAL(Archivos.CODIGO_POSTAL,"CodigoPostal")
		, TARIFAS_ACTIVAS(Archivos.TARIFAS,"TarifasActivas")
		, ASISTENCIA_INTEGRAL(Archivos.ASISTENCIA_INTEGRAL,"AsistenciaIntegral")
		, PAGO_COMISIONES_LO(Archivos.PAGO_COMISIONES_DETALLE_LO,"PagoComisionesLo")
		, PAGO_COMISIONES_DETALLES_LO(Archivos.PAGO_COMISIONES_DETALLE_LO,"PagoComisionesDetallesLo")
		, PAGO_ASIMILADOS_LO(Archivos.PAGO_COMISIONES_DETALLE_LO,"PagoAsimiladosLo")
		, PP_SERVICIO_ASISTENCIA(Archivos.PAGO_PROVEEDORES,"ServicioAsistenciaPP")
		, PP_SERVICIO_ESTETICA(Archivos.PAGO_PROVEEDORES,"GarantiaEsteticaPP")
		, PP_SERVICIO_KEYS(Archivos.PAGO_PROVEEDORES,"KeysPP")
		, PP_SERVICIO_CERO(Archivos.PAGO_PROVEEDORES,"CeroPP")
		, PP_SERVICIO_LLANTA(Archivos.PAGO_PROVEEDORES,"LlantaRinPP")
		, PP_SERVICIO_FUNERARIOS(Archivos.PAGO_PROVEEDORES,"AsistenciaFunerariaPP")
		, PP_CAR_COVER(Archivos.PAGO_PROVEEDORES,"CarCoverPP")
		, CAPACIDAD_PREDICTIVA_SCORE(Archivos.CAPACIDAD_PREDICTIVA_SCORE,"CapacidadPredictivaScore")
		, PRODUCTOS_GENERAL(Archivos.PRODUCTOS_GENERAL,"ProductosGeneral")
		, PRODUCTOS_BASE_OPERATIVA(Archivos.PRODUCTOS_BASE_OPERATIVA,"ProductosBaseOperativa")
		, PRODUCTOS_CNR(Archivos.PRODUCTOS_CNR,"ProductosCnr")
		, REPORTE_LOCALIZADORES(Archivos.LOCALIZADORES,"Localizadores")
		, REPORTE_GARANTIA_ESTETICA(Archivos.LOCALIZADORES,"GarantiaEstetica")
		, OPERACIONES_COMERCIALES(Archivos.OPERACIONES_COMERCIALES,"OperacionComercial")
		, SCREENING(Archivos.SCREENING,"Screening")
		, FAH(Archivos.FAH,"FAHTransacciones")
		//, SCREENING_TOTAL_1(Archivos.SCREENING_TOTAL,"Screening 1")
		//, SCREENING_TOTAL_2(Archivos.SCREENING_TOTAL,"Screening 2")
		//, SCREENING_TOTAL_3(Archivos.SCREENING_TOTAL,"Screening 3")
		//, SCREENING_TOTAL_4(Archivos.SCREENING_TOTAL,"Screening 4")
		//, SCREENING_TOTAL_5(Archivos.SCREENING_TOTAL,"Screening 5")
		, CONTEO_FACTURAS(Archivos.CONTEO_FACTURAS,"Conteo Facturas")
		, EXCEPCIONES_AUTORIZA_FIS(Archivos.EXCEPCIONES_AUTORIZA,"ExcepcionesFisicas")
		, EXCEPCIONES_AUTORIZA_MOR(Archivos.EXCEPCIONES_AUTORIZA,"ExcepcionesMorales")
		, SALDOS_A_FAVOR(Archivos.SALDOS_A_FAVOR,"SaldosAfavor")
		, SALDOS_A_FAVOR_CUENTAS(Archivos.SALDOS_A_FAVOR_CUENTAS,"SaldosAfavorCuentas")
		, MASIVO_TEST_COBRANZA(Archivos.MASIVO_TEST_COBRANZA , "MasivoTestCobranza")
		, MASIVO_COBRANZA(Archivos.MASIVO_COBRANZA , "MasivoCobranza")
		, BENEFICIADOS_COVID(Archivos.BENEFICIADOS_COVID,"BeneficiadosCOVID19")
		, REVERSOS_RENOVACION_SEGUROS(Archivos.REVERSOS_RENOVACION_SEGUROS,"ReversosRenovacionSeguros")
		, INTERESES_DIFERIDOS(Archivos.INTERESES_DIFERIDOS,"interesesDiferidos")
		, SOLICITUDES_SUBPRIME(Archivos.SOLICITUDES_SUBPRIME,"SolicitudesSubPrime")
	    , CONTRATOS_SUBPRIME(Archivos.CONTRATOS_SUBPRIME,"ContratosSubPrime")
	    //, REESTRUCTURAS(Archivos.REESTRUCTURAS,"ReporteDiferimiento")
		, MASIVO_TEST_FALIDOS_COBRANZA(Archivos.MASIVO_TEST_FALIDOS_COBRANZA , "MasivoTestFallidosCobranza")
		, MASIVO_FALLIDOS_COBRANZA(Archivos.MASIVO_FALLIDOS_COBRANZA , "MasivoFallidosCobranza")
		, MASIVO_TEST_MONTO_RESERVA_EPRC(Archivos.MASIVO_TEST_MONTO_RESERVA_EPRC , "MasivoTestMontoReservaEprc")
	    , MASIVO_MONTO_RESERVA_EPRC(Archivos.MASIVO_MONTO_RESERVA_EPRC , "MasivoMontoReservaEprc")
	    , RENOVACIONES_NIVELADO(Archivos.RENOVACIONES_NIVELADO ,"RenovacionesNivelado")
	    , MASIVO_LOCALIZADOES_INSTALADOS(Archivos.MASIVO_LOCALIZADOES_INSTALADOS ,"MasivoLocalizadoresInstalados")
	    , MASIVO_VENTA_CARTERA(Archivos.MASIVO_VENTA_CARTERA ,"MasivoVentaCartera")
	    , MASIVO_PANEL_SOLAR_INICIAL(Archivos.MASIVO_PANEL_SOLAR_INICIAL , "MasivoPanelSolarInicial")
	    , MASIVO_PANEL_SOLAR_MORAL_INICIAL(Archivos.MASIVO_PANEL_SOLAR_MORAL_INICIAL , "MasivoPanelSolarMoral")
	    , MASIVO_AUTO_LD_FISICAS(Archivos.MASIVO_AUTO_LD_FISICAS , "MasivoAutoLdFisicas")
	    , MASIVO_AUTO_LD_MORALES(Archivos.MASIVO_AUTO_LD_MORALES , "MasivoAutoLdMorales")
	    , MASIVO_CPERS_LD_FISICAS(Archivos.MASIVO_CPERS_LD_FISICAS, "MasivoCPersLdFisicas")
	    ;
		  

		private final Archivos archivo;
		private final String titulo;

		
		private ArchivosExcelHoja(Archivos archivo, String titulo) {
			this.archivo = archivo;
			this.titulo = titulo;
		}

		public static ArchivosExcelHoja getByTitulo(String titulo) {
			for (ArchivosExcelHoja dx : ArchivosExcelHoja.values()) {
				if (titulo.equals(dx.getTitulo())){
					return dx;
				}
			}
			return null;
		}
		
		public static ArchivosExcelHoja[] getByTitulo(String[] tituloArray) {
			List<ArchivosExcelHoja> hojas = new ArrayList<ArchivosExcelHoja>();
			for (String titulo : tituloArray) {
				ArchivosExcelHoja hoja = getByTitulo(titulo);
				if (hoja != null) {
					hojas.add(hoja);	
				}
			}
			return (ArchivosExcelHoja[]) hojas.toArray(new ArchivosExcelHoja[hojas.size()]);
		}
		
		public static ArchivosExcelHoja[] getByArchivo(Archivos archivo) {
			List<ArchivosExcelHoja> hojas = new ArrayList<ArchivosExcelHoja>();
			for (ArchivosExcelHoja hoja : ArchivosExcelHoja.values()) {
				if (hoja.getArchivo().equals(archivo)) {
					hojas.add(hoja);	
				}
			}
			return (ArchivosExcelHoja[]) hojas.toArray(new ArchivosExcelHoja[hojas.size()]);
		}

		public String getTitulo() {
			return titulo;
		}

		public Archivos getArchivo() {
			return archivo;
		}
	}
	
	public enum ArchivosTexto{
		
		  CALIFICA_CONSUMO(Archivos.CALIFICA_CONSUMO,"CalificaConsumo")
		;
		
		private final Archivos archivo;
		private final String titulo;

		
		private ArchivosTexto(Archivos archivo, String titulo) {
			this.archivo = archivo;
			this.titulo = titulo;
		}

		public static ArchivosTexto getByTitulo(String titulo) {
			for (ArchivosTexto dx : ArchivosTexto.values()) {
				if (titulo.equals(dx.getTitulo())){
					return dx;
				}
			}
			return null;
		}
		
		public static ArchivosTexto[] getByTitulo(String[] tituloArray) {
			List<ArchivosTexto> hojas = new ArrayList<ArchivosTexto>();
			for (String titulo : tituloArray) {
				ArchivosTexto hoja = getByTitulo(titulo);
				if (hoja != null) {
					hojas.add(hoja);	
				}
			}
			return (ArchivosTexto[]) hojas.toArray(new ArchivosTexto[hojas.size()]);
		}
		
		public static ArchivosTexto[] getByArchivo(Archivos archivo) {
			List<ArchivosTexto> hojas = new ArrayList<ArchivosTexto>();
			for (ArchivosTexto hoja : ArchivosTexto.values()) {
				if (hoja.getArchivo().equals(archivo)) {
					hojas.add(hoja);	
				}
			}
			return (ArchivosTexto[]) hojas.toArray(new ArchivosTexto[hojas.size()]);
		}

		public String getTitulo() {
			return titulo;
		}

		public Archivos getArchivo() {
			return archivo;
		}		
		
	}
	
}
