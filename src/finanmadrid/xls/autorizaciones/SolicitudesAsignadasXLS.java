package finanmadrid.xls.autorizaciones;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.autorizaciones.consultas.ConsultaSolicitudesPorCriterioForm;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.solicitud.SolicitudesPorCriterioSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.xls.comun.ComunItems;

/**
 * 
 * @author amarroqu
 * 
 */
public class SolicitudesAsignadasXLS extends SiafaBaseAction {
	private static Log log = LogFactory.getLog(SolicitudesAsignadasXLS.class);
	private FilterService filterService;

	public void creaTabla(HSSFSheet sheet, HSSFWorkbook wb, List<SqlSolicitudAsignada> datos,Long idUsuario) throws FinanMadridException {
		
		CatParametros catParametrosRepetitivos = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
		
		
		CatParametros catParametrosPerfil = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.REPETITIVOS_PERFIL);
		String perfilActivo = "";
		
		final String[] perfilesVisualizar = catParametrosPerfil.getValor().split(",");
		
		HSSFCellStyle textoIzquierda = wb.createCellStyle();
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 14);
		font.setFontName("Arial");
		textoIzquierda.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		textoIzquierda.setBottomBorderColor(HSSFColor.BLACK.index);
		textoIzquierda.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		textoIzquierda.setLeftBorderColor(HSSFColor.BLACK.index);
		textoIzquierda.setBorderRight(HSSFCellStyle.BORDER_NONE);
		textoIzquierda.setRightBorderColor(HSSFColor.BLACK.index);
		textoIzquierda.setBorderTop(HSSFCellStyle.BORDER_NONE);
		textoIzquierda.setTopBorderColor(HSSFColor.BLACK.index);
		textoIzquierda.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		textoIzquierda.setFont(font);		
		
		HSSFCellStyle textoCentrado = wb.createCellStyle();
		textoCentrado.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		textoCentrado.setBottomBorderColor(HSSFColor.BLACK.index);
		textoCentrado.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		textoCentrado.setLeftBorderColor(HSSFColor.BLACK.index);
		textoCentrado.setBorderRight(HSSFCellStyle.BORDER_NONE);
		textoCentrado.setRightBorderColor(HSSFColor.BLACK.index);
		textoCentrado.setBorderTop(HSSFCellStyle.BORDER_NONE);
		textoCentrado.setTopBorderColor(HSSFColor.BLACK.index);
		textoCentrado.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		textoCentrado.setFont(font);
		
		HSSFCellStyle moneda = wb.createCellStyle();
		moneda.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		moneda.setBottomBorderColor(HSSFColor.BLACK.index);
		moneda.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		moneda.setLeftBorderColor(HSSFColor.BLACK.index);
		moneda.setBorderRight(HSSFCellStyle.BORDER_NONE);
		moneda.setRightBorderColor(HSSFColor.BLACK.index);
		moneda.setBorderTop(HSSFCellStyle.BORDER_NONE);
		moneda.setTopBorderColor(HSSFColor.BLACK.index);
		moneda.setAlignment(HSSFCellStyle.ALIGN_RIGHT);		
		moneda.setFont(font);

		HSSFRow row = null;
		HSSFCell cell = null;
		
		int iRow = 1;
		for (SqlSolicitudAsignada solicitud : datos) {
			row = sheet.createRow(iRow);
			
			cell = row.createCell( 0);
			if (solicitud.getCliente() != null && solicitud.getCliente().getProspectoOperaciones() != null){
				cell.setCellValue(solicitud.getCliente().getProspectoOperaciones().getIdProsOper());
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}
			cell.setCellStyle(textoCentrado);
			
			
			cell = row.createCell( 1);
			if (solicitud.getCliente() != null && solicitud.getCliente().getProspectoOperaciones() != null){
				cell.setCellValue(new HSSFRichTextString(Parser.mkSFDate(solicitud.getCliente().getProspectoOperaciones().getFechaEntrada(), "dd/MM/yyyy HH:mm")));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}
			cell.setCellStyle(textoCentrado);
			
			cell = row.createCell( 2);
			if (solicitud.getSolicitudAsignada() != null && solicitud.getSolicitudAsignada().getFechaAsignacion() != null) {
				cell.setCellValue(new HSSFRichTextString(Parser.mkSFDate(solicitud.getSolicitudAsignada().getFechaAsignacion(), "dd/MM/yyyy HH:mm")));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}
			cell.setCellStyle(textoCentrado);
			
			
			cell = row.createCell( 3);
			if (solicitud.getCliente() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getCliente().getRfc()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}
			cell.setCellStyle(textoCentrado);
			
			cell = row.createCell( 4);
			if (solicitud.getCliente() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getCliente().getNombreCompletoN()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoIzquierda);
			
			cell = row.createCell( 5);
			if (solicitud.getCliente() != null && solicitud.getCliente().getProspectoOperaciones() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getCliente().getProspectoOperaciones().getDatosPerNiveles().getNombreCompletoN()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}
			cell.setCellStyle(textoIzquierda);
			
			cell = row.createCell( 6);
			if (solicitud.getAsesor() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getAsesor().getNombreCompletoN()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}
			cell.setCellStyle(textoIzquierda);
			
			cell = row.createCell( 7);
			if (solicitud.getOficina() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getOficina().getNombreCompletoN()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}
			cell.setCellStyle(textoIzquierda);
			
			cell = row.createCell( 8);
			if (solicitud != null && solicitud.getMonto() != null){
				cell.setCellValue(solicitud.getMonto());
			}else{
				cell.setCellValue(0);
			} 				
			cell.setCellStyle(moneda);
			
			cell = row.createCell( 9);
			if (solicitud.getCliente() != null && solicitud.getCliente().getProspectoOperaciones() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getCliente().getProspectoOperaciones().getCatStatusOperacion().getDescripcion()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
						
			
//			cell = row.createCell( 10);
//			if (solicitud.getDictamenFinal() != null){
//				cell.setCellValue(new HSSFRichTextString(solicitud.getDictamenFinal()));
//			} else {
//				cell.setCellValue(new HSSFRichTextString(""));
//			}			
//			cell.setCellStyle(textoCentrado);
//			
			
			cell = row.createCell( 10);
			if (solicitud.getVendedor() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getVendedor()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			
			
			cell = row.createCell( 11);
			if (solicitud.getSucursalCi() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getSucursalCi()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			
			
			cell = row.createCell( 12);
			if (solicitud.getRegionalCi() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getRegionalCi()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);

			
			cell = row.createCell( 13);
			if (solicitud.getDictamenScoring() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getDictamenScoring()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);

			

			
			cell = row.createCell( 14);
			if (solicitud.getMalHistorialDeCredito() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getMalHistorialDeCredito()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			cell = row.createCell( 15);
			if (solicitud.getDocumentacionIncongruente() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getDocumentacionIncongruente()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			cell = row.createCell( 16);
			if (solicitud.getEstudioNegativo() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getEstudioNegativo()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			cell = row.createCell( 17);
			if (solicitud.getVerificacionDeDatos() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getVerificacionDeDatos()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			cell = row.createCell( 18);
			if (solicitud.getSinCapacidad() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getSinCapacidad()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			cell = row.createCell( 19);
			if (solicitud.getUsoDeVehiculo() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getUsoDeVehiculo()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			cell = row.createCell( 20);
			if (solicitud.getArraigoMenor() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getArraigoMenor()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			cell = row.createCell( 21);
			if (solicitud.getFueraDePoliticas() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getFueraDePoliticas()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			cell = row.createCell( 22);
			if (solicitud.getAltoRiesgoExceso() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getAltoRiesgoExceso()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			cell = row.createCell( 23);
			if (solicitud.getAltoRiesgoAltoporcentaje() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getAltoRiesgoAltoporcentaje()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			cell = row.createCell( 24);
			if (solicitud.getAltoRiesgoDiferentesDomicilios() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getAltoRiesgoDiferentesDomicilios()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			cell = row.createCell( 25);
			if (solicitud.getAltoRiesgoMultiplesCuentas() != null){
				cell.setCellValue(new HSSFRichTextString(solicitud.getAltoRiesgoMultiplesCuentas()));
			} else {
				cell.setCellValue(new HSSFRichTextString(""));
			}			
			cell.setCellStyle(textoCentrado);
			
			
			@SuppressWarnings("unchecked")
			List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",idUsuario);
			for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
				for (int i = 0; i < perfilesVisualizar.length; i++) {
					if(perfilesVisualizar[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
						perfilActivo = "ACTIVO";
					}
				}
			}
			
			
			if("ACTIVO".equals(catParametrosRepetitivos.getValor())) {
				if("ACTIVO".equals(perfilActivo)) {
				
				cell = row.createCell( 26);
				if (solicitud.getRepetitivo() != null){
					cell.setCellValue(new HSSFRichTextString((solicitud.getRepetitivo()==null?"NO":"SI")));
				} else {
					cell.setCellValue(new HSSFRichTextString("NO"));
				}			
				cell.setCellStyle(textoCentrado);
				
				cell = row.createCell( 27);
				if (solicitud.getBuenPerfil()!= null){
					cell.setCellValue(new HSSFRichTextString((solicitud.getBuenPerfil()==null?"NO":"SI")));
				} else {
					cell.setCellValue(new HSSFRichTextString("NO"));
				}			
				cell.setCellStyle(textoCentrado);
				
				}
			}
				
			iRow++;
		}
		
		sheet.autoSizeColumn(0);
		sheet.autoSizeColumn(1);
		sheet.autoSizeColumn(2);
		sheet.autoSizeColumn(3);
		sheet.autoSizeColumn(4);
		sheet.autoSizeColumn(5);
		sheet.autoSizeColumn(6);
		sheet.autoSizeColumn(7);
		sheet.autoSizeColumn(8);
		sheet.autoSizeColumn(9);
		sheet.autoSizeColumn(10);
		sheet.autoSizeColumn(11);
		sheet.autoSizeColumn(12);
		sheet.autoSizeColumn(13);
		sheet.autoSizeColumn(14);
		sheet.autoSizeColumn(15);
		sheet.autoSizeColumn(16);
		sheet.autoSizeColumn(17);
		sheet.autoSizeColumn(18);
		sheet.autoSizeColumn(19);
		sheet.autoSizeColumn(20);
		sheet.autoSizeColumn(21);
		sheet.autoSizeColumn(22);
		sheet.autoSizeColumn(23);
		sheet.autoSizeColumn(24);
		sheet.autoSizeColumn(25);
		
		if("ACTIVO".equals(catParametrosRepetitivos.getValor())) {
			if("ACTIVO".equals(perfilActivo)) {
				sheet.autoSizeColumn(26);
				sheet.autoSizeColumn(27);
			}
		}
		
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		log.debug("Generando reporte de solicitudes asignadas");
		ConsultaSolicitudesPorCriterioForm consultaSolicitudesPorCriterioForm = (ConsultaSolicitudesPorCriterioForm) baseForm;
		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename= ReporteSolicitudes.xls");
		ServletOutputStream sOStream = response.getOutputStream();// escribir

		List<String> encabezado = new ArrayList<String>();
		encabezado.add("Solicitud");
		encabezado.add("Fecha Captura");
		encabezado.add("Fecha Asignación");		
		encabezado.add("RFC Cliente");
		encabezado.add("Cliente");
		encabezado.add("Prescriptor");
		encabezado.add("Asesor");
		encabezado.add("Oficina");
		encabezado.add("Importe Financiado");
		encabezado.add("Estatus Solicitud");
		//encabezado.add("Dictamen Final");
		encabezado.add("Asesor Multimarca");
		encabezado.add("Sucursal Multimarca");
		encabezado.add("Regional Multimarca");
		
		encabezado.add("Semaforo de Perfil");
		
		encabezado.add("MAL_HISTORIAL_DE_CREDITO");
		encabezado.add("DOCUMENTACION_INCONGRUENTE");
		encabezado.add("ESTUDIO_NEGATIVO");
		encabezado.add("VERIFICACION_DE_DATOS_NEGATIVO");
		encabezado.add("SIN_CAPACIDAD_DE_PAGO");
		encabezado.add("USO_DE_VEHICULO");
		encabezado.add("ARRAIGO_MENOR_A_POLITICAS");
		encabezado.add("FUERA_DE_POLITICAS");
		encabezado.add("ALTO_RIESGO_EXCESO_DE_CONSULTAS");
		encabezado.add("ALTO_RIESGO_ALTO_PORCENTAJE_DE_UTILIZAION_EN_CUENTAS_REVOLVENTES");
		encabezado.add("ALTO_RIESGO_DIFERENTES_DOMICILIOS_Y_ACTIVIDADES_EN_BC");
		encabezado.add("ALTO_RIESGO_MULTIPLES_CUENTAS_DE_RECIENTE_APERTURA");
		
		CatParametros catParametrosRepetitivos = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
		CatParametros catParametrosPerfil = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.REPETITIVOS_PERFIL);
		String perfilActivo = "";
		final String[] perfilesVisualizar = catParametrosPerfil.getValor().split(",");
		
		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",consultaSolicitudesPorCriterioForm.getUser().getIdUsuario());
		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
			for (int i = 0; i < perfilesVisualizar.length; i++) {
				if(perfilesVisualizar[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
					perfilActivo = "ACTIVO";
				}
			}
		}
		
		if("ACTIVO".equals(catParametrosRepetitivos.getValor())) {
			if("ACTIVO".equals(perfilActivo)) {
				encabezado.add("REPETITIVO");
				encabezado.add("BUEN_PERFIL");
			}
		}
		HSSFWorkbook libro = new HSSFWorkbook();// crea libro
		HSSFSheet sheet = libro.createSheet("Solicitudes Asignadas");
		ComunItems.mkRowTitles(sheet, libro, encabezado, 0);
		
		SolicitudesPorCriterioSqlFilter sqlFilter = new SolicitudesPorCriterioSqlFilter(consultaSolicitudesPorCriterioForm.getSolicitudAsignadaBean(),catParametrosRepetitivos.getValor());
		sqlFilter.setSort("asp.fecha_asignacion", SortDirection.DESCENDENTE);
		consultaSolicitudesPorCriterioForm.getAttPagCatSolicitudes().setMaxRows(65535);//número máximo de filas en Excel versión del poi.jar  
		consultaSolicitudesPorCriterioForm.getAttPagCatSolicitudes().setElementList((List<SqlSolicitudAsignada>) filterService.findBySqlFilter(sqlFilter));
		creaTabla(sheet, libro, (List<SqlSolicitudAsignada>) consultaSolicitudesPorCriterioForm.getAttPagCatSolicitudes().getElementList(),
				consultaSolicitudesPorCriterioForm.getUser().getIdUsuario());

		libro.write(sOStream);
		sOStream.close();
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ConsultaSolicitudesPorCriterioForm consultaSolicitudesPorCriterioForm = (ConsultaSolicitudesPorCriterioForm) baseForm;
		consultaSolicitudesPorCriterioForm.setForward(null);
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}