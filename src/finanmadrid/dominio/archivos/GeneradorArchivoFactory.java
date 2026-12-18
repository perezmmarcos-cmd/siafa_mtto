package finanmadrid.dominio.archivos;


/**
 * 
 * @author AMARROQUIN
 * @version 1.0 16/07/2015 - Version inicial
 */
public class GeneradorArchivoFactory {
/*
	private List<ArchivoXlsHoja> hojasList; 
	private SiafaDAO siafaDAO;
	
	public GeneradorArchivoFactory () {
		
	}
	
	public void init(){
		hojasList = consultarArchivosExcel();
	}
	
	public GeneradorExcel getBajawareExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.BAJAWARE,hojasList);
		return reporte;
	}

	public GeneradorExcel getPagoComisionesExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.PAGOS_COMISIONISTAS,hojasList);
		return reporte;
	}

	public GeneradorExcel getPagoComisionesDetalleExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.PAGOS_COMISIONISTAS_DETALLE,hojasList);
		return reporte;
	}

	public GeneradorExcel getCarteraXOfiExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.CARTERA_X_OFICINA,hojasList);
		return reporte;
	}

	public GeneradorExcel getMultivaVencidosExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.MULTIVA_VENCIDOS,hojasList);
		return reporte;
	}

	public GeneradorExcel getMultivaMovimiDiariosExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.MULTIVA_MOVIMIENTOS_DIARIOS,hojasList);
		return reporte;
	}

	public GeneradorExcel getMultivaPagosExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.MULTIVA_PAGOS,hojasList);
		return reporte;
	}

	public GeneradorExcel getGravadosExentosExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.GRAVADOS_EXENTOS,hojasList);
		return reporte;
	}

	public GeneradorExcel getCatFinancieroExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.CAT_FINANCIERO,hojasList);
		return reporte;
	}
	
	
	public GeneradorExcel getDisperCobranzaExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.DISPERSION_COBRANZA,hojasList);
		return reporte;
	}

	public GeneradorExcel getSaldosCarteraExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.SALDOS_CARTERA,hojasList);
		return reporte;
	}

	public GeneradorExcel getHistoriaSolicitudesExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.HISTORIA_SOLICITUDES,hojasList);
		return reporte;
	}

	public GeneradorExcel getPendientesMesaExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.PENDIENTES_MESA,hojasList);
		return reporte;
	}

	public GeneradorExcel getPendientesTesoreriaExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.PENDIENTES_TESORERIA,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getTasaPonderadaExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.TASA_PROMEDIO,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteTiemposRevisionExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.TIEMPOS_REVISION,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteRechazosExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.RECHAZOS,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteCierreOperacionesExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.CIERRE_OPERACIONES,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteDiasDeAtrasoExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.DIAS_DE_ATRASO,hojasList);
		return reporte;
	}

	public GeneradorExcel getReporteProductividadExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.PRODUCTIVIDAD,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteNuevosSemi() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.NUEVOS_SEMI,hojasList);
		return reporte;
	}

	public GeneradorExcel getReporteAccionistasExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.ACCIONISTAS,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReportePreautorizadosExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.PREAUTORIZADOS,hojasList);
		return reporte;
	}
		
	public GeneradorExcel getReporteCNBVR04() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.CNBV_R04,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteCNBVR04Layout() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.CNBV_R04_LAYOUT,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteSolicitudesComercialExcel() throws ArchivoException {
	GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.SOLICITUDES_COMERCIALES,hojasList);
	return reporte;
	}
	public GeneradorExcel getReporteLocalizadores() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.LOCALIZADORES,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteDemograficos() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.DEMOGRAFICOS,hojasList);
		return reporte;
	}
	public GeneradorExcel getReporteInstala() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.INSTALA_LOCALIZADORES,hojasList);
		return reporte;
	}
	public GeneradorExcel getReportesDiarioExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,hojasList);
		return reporte;
	}
	public GeneradorExcel getReporteResultadoCampania() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.RESULTADO_CAMPANIA,hojasList);
		return reporte;
	}
	public GeneradorExcel getReporteConsultaRenovaciones() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.CONSULTA_RENOVACIONES,hojasList);
		return reporte;
	}
	public GeneradorExcel getReporteRepuve() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.REPUVE,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteCobrosMoratoriosExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.COBROS_MORATORIOS,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteCobrosCondonadosExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.COBROS_CONDONADOS,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteCarteraSegurosExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.CARTERA_SEGUROS,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getReporteCarteraXXExcel() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.CARTERA_TXT,hojasList);
		return reporte;
	}
	public GeneradorExcel getReporteFee() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.FEE_CIBANCO,hojasList);
		return reporte;
	}

	public GeneradorExcel getCuentasVencidoImp() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.CUENTAS_VENCIDO_IMPAGADO,hojasList);
		return reporte;
	}
	
	
	public GeneradorExcel getEPRCConsumo() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.EPRC_CONSUMO,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getEPRCConsumo2017() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.EPRC_CONSUMO_2017,hojasList);
		return reporte;
	}
	
	public GeneradorExcel getEPRCComercial() throws ArchivoException {
		GeneradorExcel reporte = GeneradorExcel.getInstance(Archivos.EPRC_COMERCIAL,hojasList);
		return reporte;
	}
	
	/**
	 * 
	 * @param reportesExcel
	 * @return
	 * @throws ArchivoException
	 */
//	private List<ArchivoXlsHoja> obtenerReporte(Archivos reportesExcel) throws ArchivoException {
//		log.debug("Generando contenido de repote " + reportesExcel.name() + "...");
//		List<ArchivoXlsHoja> reporteList = new ArrayList<ArchivoXlsHoja>();		
//		try {		
//			for (ArchivoXlsHoja item : this.hojasList) {
//				if (reportesExcel.getNombreArchivo().equals(item.getNombreArchivo())) {
//					reporteList.add(item);
//				}
//			}
////			reporteList = (List<ArchivoXlsHoja>) siafaDAO.findByProperties(ArchivoXlsHoja.class, "nombreArchivo = ? ", reportesExcel.getNombreArchivo());			
//		} catch (Exception e) {
//			log.error("Error al configurar el reporte "+reportesExcel.name());
//		}
//		return reporteList;
//	}
	/*
	private List<ArchivoXlsHoja> consultarArchivosExcel(){
		return (List<ArchivoXlsHoja>) siafaDAO.findAll(ArchivoXlsHoja.class);
	}

	public void setSiafaDAO(SiafaDAO siafaDAO) {
		this.siafaDAO = siafaDAO;
	}
*/
}
