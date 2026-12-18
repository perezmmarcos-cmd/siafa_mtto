package finanmadrid.actions.reportes.perfiles;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.filters.perfiles.RptPerfilesSqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptPerfiles;

/**
 * Controlador de pantalla "Reportes Perfiles"
 * 
 * Responsable: OSI
 * 
 * @author mpm
 * @version 1.0 03/06/2015- Version inicial
 *
 */
@SuppressWarnings("unchecked")
public class ReportePerfilesAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ReportePerfilesAction.class);
	
	private static HSSFCellStyle estiloModulo = null;
	private static HSSFCellStyle estiloPantalla = null;
	private static HSSFCellStyle estiloObjeto = null;
	private static HSSFCellStyle estiloSel = null;
	private static HSSFCellStyle estiloFirma = null;

	private static HSSFFont fuenteModulo = null;
	private static HSSFFont fuenteObjeto = null;


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReportesSiafaForm forma = (ReportesSiafaForm) form;
		log.info(forma.getUsr() + ": Generando Reporte Multiva Pagos XLS");
		List<SqlRptPerfiles> lista = new ArrayList<SqlRptPerfiles>();
		request.getSession().getServletContext().getResourcePaths("/reportes");
		lista = consultaPerfiles();
		try {
			request.getSession().getServletContext().getResource("/resources/P_REP_PERFILES.xls");
			request.getSession().getServletContext().getResourceAsStream("/resources/P_REP_PERFILES.xls");

		} catch (Exception e) {
			throw new FinanMadridException();
		}

		log.debug("Path:" + request.getServletPath());
		// servletContext.getRealPath("/")
		generarReporte(request, response, lista);
		forma.setForward(null);

	}

	public List<SqlRptPerfiles> consultaPerfiles() throws FinanMadridException {
		// log.debug("Consultado informacion de reporte dispercion cobranza...");
		try {
			RptPerfilesSqlFilter filter = new RptPerfilesSqlFilter();
			List<SqlRptPerfiles> lista = (List<SqlRptPerfiles>) getFilterService()
					.findBySqlFilter(filter);

			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general",
					"Al consultar reporte dispercion cobranza.");
		}
	}

	private static void creaFuentes(HSSFWorkbook workbook) {
		fuenteModulo = workbook.createFont();
		fuenteModulo.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

		fuenteObjeto = workbook.createFont();
		fuenteObjeto.setBoldweight(HSSFFont.BOLDWEIGHT_NORMAL);

		estiloModulo = workbook.createCellStyle();
		estiloModulo.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		estiloModulo.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		estiloModulo.setBorderBottom(HSSFCellStyle.BORDER_THICK);
		estiloModulo.setBorderLeft(HSSFCellStyle.BORDER_THICK);
		estiloModulo.setBorderRight(HSSFCellStyle.BORDER_THICK);
		estiloModulo.setBorderTop(HSSFCellStyle.BORDER_THICK);
		estiloModulo.setFont(fuenteModulo);

		estiloPantalla = workbook.createCellStyle();
		estiloPantalla.cloneStyleFrom(estiloModulo);
		estiloPantalla.setWrapText(true);

		estiloObjeto = workbook.createCellStyle();
		estiloObjeto.cloneStyleFrom(estiloModulo);
		estiloObjeto.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		estiloObjeto.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		estiloObjeto.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		estiloObjeto.setBorderRight(HSSFCellStyle.BORDER_THIN);
		estiloObjeto.setBorderTop(HSSFCellStyle.BORDER_THIN);
		estiloObjeto.setFont(fuenteObjeto);

		estiloSel = workbook.createCellStyle();
		estiloSel.cloneStyleFrom(estiloObjeto);
		estiloSel.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		
		estiloFirma = workbook.createCellStyle();

		estiloFirma.cloneStyleFrom(estiloObjeto);
		estiloFirma.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		estiloFirma.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		estiloFirma.setBorderRight(HSSFCellStyle.BORDER_NONE);
		estiloFirma.setBorderTop(HSSFCellStyle.BORDER_NONE);		
		estiloFirma.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	}

	private void generarReporte(HttpServletRequest request, HttpServletResponse response, List<SqlRptPerfiles> lista) throws FinanMadridException {
		// File archivo=new File( Parametros.PATH_PLANTILLA_XLS +
		// "P_REP_PERFILES.xls");;
		// String dirPath = archivo.getAbsolutePath();
		// FileInputStream file = new FileInputStream(archivo);
		try {
			InputStream file = request.getSession().getServletContext()
					.getResourceAsStream("WEB-INF/xls_plantilla/P_REP_PERFILES.xls");
//			InputStream file = request.getSession().getServletContext()
//					.getResourceAsStream("/resources/P_REP_PERFILES.xls");
			HSSFWorkbook workbook = new HSSFWorkbook(file);
			creaFuentes(workbook);

			// Tratamiento a primer hoja
			int indiceFila = 0, indicePerfil = 0;
			// Inicia ciclo
			String sistema;
			String perfil;
			String modulo;
			String pantalla;
			String objeto;
			String seleccionado = "";

			Long perfilAnt = -1L;
			Long moduloAnt = -1L;
			Long moduloActual = 0L;

			Long pantallaAnt = -1L;
			Long pantallaActual = 0L;

			int indiceModInicial = 0;
			int indiceModFinal = 0;

			int indicePantInicial = 0;
			int indicePantFinal = 0;

			HSSFSheet sheet = null;
			HSSFRow filaDatos = null;
			HSSFCell celdaGeneral;

			boolean cambioPerfil = false;

			for (SqlRptPerfiles registro : (ArrayList<SqlRptPerfiles>) lista) {

				// Cuando hay cambio de perfil, nueva hoja
				if (perfilAnt.intValue() != registro.getCvePerfil().intValue()) {
					cambioPerfil = true;
					// Al cambiar de perfil cambia de hoja
					if (indiceFila != 0) {
						sheet.addMergedRegion(new CellRangeAddress(
								indiceModInicial, indiceFila - 1, 0, 0));
						sheet.addMergedRegion(new CellRangeAddress(
								indicePantInicial, indiceFila - 1, 1, 1));
					}
					
					//si cambio de fila crea celdas de firma antes de clonar otra hoja
					if(sheet!= null){
						
						filaDatos = sheet.createRow(indiceFila);
						celdaGeneral =filaDatos.createCell(0);
						celdaGeneral =filaDatos.createCell(1);
						celdaGeneral =filaDatos.createCell(2);
						celdaGeneral =filaDatos.createCell(3);
						
						filaDatos = sheet.createRow(indiceFila++);
						celdaGeneral =filaDatos.createCell(0);
						celdaGeneral =filaDatos.createCell(1);
						celdaGeneral =filaDatos.createCell(2);
						celdaGeneral =filaDatos.createCell(3);
						
						filaDatos = sheet.createRow(indiceFila++);
						celdaGeneral =filaDatos.createCell(0);
						celdaGeneral =filaDatos.createCell(1);
						celdaGeneral =filaDatos.createCell(2);
						celdaGeneral =filaDatos.createCell(3);

						filaDatos = sheet.createRow(indiceFila++);
						celdaGeneral =filaDatos.createCell(0);
						celdaGeneral =filaDatos.createCell(1);
						celdaGeneral =filaDatos.createCell(2);
						celdaGeneral =filaDatos.createCell(3);
						
						filaDatos = sheet.createRow(indiceFila++);
						celdaGeneral =filaDatos.createCell(0);
						celdaGeneral =filaDatos.createCell(1);
						celdaGeneral =filaDatos.createCell(2);
						celdaGeneral =filaDatos.createCell(3);
						
						filaDatos = sheet.createRow(indiceFila++);
						
						celdaGeneral =filaDatos.createCell(0);
						celdaGeneral.setCellStyle(estiloFirma);
						
						filaDatos.createCell(1);
						
						celdaGeneral =filaDatos.createCell(2);
						celdaGeneral.setCellStyle(estiloFirma);
						
						filaDatos.createCell(3);
					}
					indiceFila = 0;
					indiceModInicial = 0;
					indicePantInicial = 0;					
					// Del original
					workbook.cloneSheet(0);

					indicePerfil++;
					sheet = workbook.getSheetAt(indicePerfil);
					sheet.setRepeatingRows(CellRangeAddress.valueOf("1:2"));
					workbook.setSheetName(indicePerfil, registro.getPerfil());

					perfilAnt = registro.getCvePerfil();

					// Asigna valores al 'header'
					sistema = registro.getSistema();
					perfil = registro.getPerfil();

					HSSFRow fila1Head = sheet.getRow(0);

					HSSFCell celdaSistema = fila1Head.getCell(0);
					celdaSistema.setCellValue(sistema);

					HSSFCell celdaTitPerfil = fila1Head.getCell(3);
					celdaTitPerfil.setCellValue("PERFIL");
					celdaTitPerfil.getCellStyle().setWrapText(true);

					HSSFRow fila2Head = sheet.getRow(1);
					HSSFCell celdaPerfil = fila2Head.getCell(3);
					celdaPerfil.setCellValue(perfil);
					indiceFila = indiceFila + 2;
				} else {
					cambioPerfil = false;

				}

				// Asigna valores
				modulo = registro.getModulo();
				pantalla = registro.getPantalla();
				objeto = registro.getObjeto();

				// if(pantalla.equals("Consultar solicitudes por criterio")){
				// log.info("Caso 1");
				// }

				moduloActual = registro.getCveModulo();
				pantallaActual = registro.getCvePantalla();

				// Hace merge en la seccion de modulo
				if (moduloAnt.intValue() != moduloActual
						|| (moduloAnt.intValue() == moduloActual && cambioPerfil)) {
					log.debug("-------Cambio de modulo, ant:"
							+ moduloAnt.intValue() + " act:" + moduloActual);
					if (indiceFila == 2) {
						indiceModInicial = indiceFila;
					} else {
						indiceModFinal = indiceFila - 1;
						if (indiceModInicial != indiceModFinal) {
							sheet.addMergedRegion(new CellRangeAddress(
									indiceModInicial, indiceModFinal, 0, 0));
							log.debug("Merge de pos:" + indiceModInicial
									+ " a pos final:" + indiceModFinal);
						}
						indiceModInicial = indiceFila;
					}
					moduloAnt = moduloActual;
				}

				if (pantallaAnt.intValue() != pantallaActual
						|| (pantallaAnt.intValue() == pantallaActual && cambioPerfil)) {
					log.debug("-------Cambio de pantalla, ant:"
							+ pantallaAnt.intValue() + " act:" + pantallaActual);
					if (indiceFila == 2)
						indicePantInicial = indiceFila;
					else {
						indicePantFinal = indiceFila - 1;
						if (indicePantInicial != indicePantFinal) {
							sheet.addMergedRegion(new CellRangeAddress(
									indicePantInicial, indicePantFinal, 1, 1));
							log.debug("Merge pantalla de pos:"
									+ indicePantInicial + " a pos final:"
									+ indicePantFinal);
						}
						indicePantInicial = indiceFila;
					}
					pantallaAnt = pantallaActual;
				}

				log.debug("Datos:" + registro.toString());
				filaDatos = sheet.getRow(indiceFila);

				if (indiceFila == 2) {// Copia el valor del seleccionado
					seleccionado = filaDatos.getCell(3).getStringCellValue();
				}
				if (filaDatos == null) {
					filaDatos = sheet.createRow(indiceFila);
				}

				// asigna los datos de la consulta
				if (filaDatos.getCell(0) != null)
					celdaGeneral = filaDatos.getCell(0);
				else
					celdaGeneral = filaDatos.createCell(0);

				celdaGeneral.setCellValue(modulo);
				celdaGeneral.setCellStyle(estiloModulo);

				if (filaDatos.getCell(1) != null)
					celdaGeneral = filaDatos.getCell(1);
				else
					celdaGeneral = filaDatos.createCell(1);

				celdaGeneral.setCellValue(pantalla);
				celdaGeneral.setCellStyle(estiloPantalla);

				if (filaDatos.getCell(2) != null)
					celdaGeneral = filaDatos.getCell(2);
				else
					celdaGeneral = filaDatos.createCell(2);

				celdaGeneral.setCellValue(objeto);
				celdaGeneral.setCellStyle(estiloObjeto);

				if (filaDatos.getCell(3) != null)
					celdaGeneral = filaDatos.getCell(3);
				else
					celdaGeneral = filaDatos.createCell(3);

				celdaGeneral.setCellValue(seleccionado);

				celdaGeneral.setCellStyle(estiloSel);

				indiceFila++;
			}
			sheet.addMergedRegion(new CellRangeAddress(indiceModInicial,
					indiceFila - 1, 0, 0));
			sheet.addMergedRegion(new CellRangeAddress(indicePantInicial,
					indiceFila - 1, 1, 1));
			// workbook.removeSheetAt(0);
			workbook.setSheetHidden(0, true);
			workbook.setActiveSheet(1);

			file.close();
			String nombreArchivo = "REPORTE_PERFILES";
			response.setContentType("application/octet-stream");
			response.setHeader("Content-disposition", "attachment;filename=\""
					+ nombreArchivo + ".xls\"");
			response.addHeader("Content-description", "Event Attendees");
			ServletOutputStream stream = response.getOutputStream();
			response.setBufferSize(8192 * 16);
			stream = response.getOutputStream();
			workbook.write(stream);
			stream.close();

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}


	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {}
}
