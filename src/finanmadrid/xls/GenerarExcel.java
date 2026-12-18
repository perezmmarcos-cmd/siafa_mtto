/**
 * 
 * 
 * @file
 * @author jesusechn
 * 
 */

package finanmadrid.xls;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.record.FontRecord;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;

import finanmadrid.exceptions.FinanMadridException;

public abstract class GenerarExcel {
	private static final Log log = LogFactory.getLog(GenerarExcel.class);
	
	private static final String PATH_IMG_SPL = "/images";
	public static String FORMATO_DEFAULT = " ###,###,###,##0.00";
	boolean subirRespons = true;

	protected HSSFFont font = null;
	protected HSSFFont fuente = null; 
	protected HSSFFont fuente3 = null;
	protected HSSFFont fuenteRoja1 = null;
	protected HSSFFont fuenteRoja2 = null;
	protected HSSFFont fuenteTitulo = null;
	
	protected FontRecord fRecord = null;
	protected HSSFSheet sheet = null;
	protected HSSFWorkbook wb = null;
	protected File file = null;
	protected HSSFRow dataRow = null;
	protected HSSFCell cell = null;
	
	protected HSSFCellStyle style = null;// estilo para pintar renglones en gris y centrar texto
	protected HSSFCellStyle style1 = null;// fuente a la izquierda
	protected HSSFCellStyle style2 = null;
	protected HSSFCellStyle style3 = null;
	protected HSSFCellStyle style4 = null;
	protected HSSFCellStyle style5 = null;
	protected HSSFCellStyle style6 = null;
	protected HSSFCellStyle style7 = null;
	protected HSSFCellStyle style8 = null;
	protected HSSFCellStyle style9 = null;
	protected HSSFCellStyle style10 = null;
	protected HSSFCellStyle style11 = null;
	protected HSSFCellStyle style12 = null;
	protected HSSFCellStyle style13 = null;
	protected HSSFCellStyle style14 = null;
	protected HSSFCellStyle style15 = null;
	protected HSSFCellStyle style16 = null;
	protected HSSFCellStyle style17 = null;
	protected HSSFCellStyle style18 = null;// estilo para renglones de totales
	protected HSSFCellStyle style19 = null;// estilo para centrar sin colores
	protected HSSFCellStyle stylePercent = null;// estilo para centrar sin colores
	protected HSSFCellStyle stylePercentDouble = null;// estilo para double con porcentaje
	protected HSSFCellStyle styleDates = null;
	protected HSSFCellStyle styleDates2 = null;
	protected HSSFCellStyle styleDates3 = null;
	protected HSSFCellStyle styleDatesCenter = null;
	protected HSSFCellStyle styleFloatDouble = null;
	protected HSSFCellStyle styleNumber = null; // sin comas y sin decimales
	protected HSSFCellStyle styleDecimal = null; // Con decimales
	protected HSSFCellStyle styleIntegers = null; // Con comas y alineacion izquerda
	protected HSSFCellStyle styleIntegers2 = null; // sin comas y alineacion centro
	protected HSSFCellStyle styleGeneral = null;
	protected HSSFCellStyle styleGeneral2 = null;
	protected HSSFCellStyle styleTitulo1 = null; //sin fondo y borde delgado abajo
	protected HSSFCellStyle styleTitulo2 = null; //sin fondo y negritas 
	protected HSSFCellStyle styleTitulo3 = null; //sin fondo y negritas	
	protected HSSFCellStyle styleFondoRojo = null;
	
	protected HSSFPalette palette = null;
	protected HSSFDataFormat format = null;
	protected int contadorSheets = 3;
	protected int contCol = 7;

	public GenerarExcel() {
	}

	public GenerarExcel(boolean subirRespons, int contCol) {
		super();
		this.subirRespons = subirRespons;
		this.contCol = contCol;
	}

	/**
	 * 
	 * @param request
	 * @param response
	 * @param opcion
	 * @param popop
	 * @param titulo1
	 * @param titulo2
	 * @param columnas
	 * @param nombreArchivo
	 * @throws IOException
	 */
	public void generarExcel(HttpServletRequest request, HttpServletResponse response, String titulo1, String titulo2, String nombreArchivo) throws FinanMadridException  {
		
		ServletContext appsServletContext = (ServletContext) request.getSession().getServletContext();
		String nameArchivo = nombreArchivo + ".xls";
		
		try {
			try {
				
				wb = new HSSFWorkbook();
				sheet = wb.createSheet();
				font = wb.createFont();
				
				fuente = wb.createFont();
				fuenteTitulo = wb.createFont();
				
				HSSFFont fuenteRoja1 = wb.createFont();
				HSSFFont fuenteRoja2 = wb.createFont();
				
				fuente3 = wb.createFont();
				palette = wb.getCustomPalette();
				palette.setColorAtIndex(HSSFColor.LIGHT_YELLOW.index, (byte) 255, (byte) 255, (byte) 200);
				palette.setColorAtIndex(HSSFColor.DARK_GREEN.index, (byte) 7, (byte) 118, (byte) 24);
				palette.setColorAtIndex(HSSFColor.YELLOW.index, (byte) 255, (byte) 255, (byte) 160);
				palette.setColorAtIndex(HSSFColor.LIGHT_GREEN.index, (byte) 208, (byte) 231, (byte) 163);
				palette.setColorAtIndex(HSSFColor.GREY_25_PERCENT.index, (byte) 220, (byte) 220, (byte) 220);
				crearStilos();
				font.setFontHeightInPoints((short) 10);
				font.setColor(HSSFColor.LIGHT_YELLOW.index);
				font.setFontName("Arial");
				font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				
				fuente.setFontHeightInPoints((short) 8);
				fuente.setColor(HSSFColor.BLACK.index);
				fuente.setFontName("Arial");
				fuente.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

				fuenteTitulo.setFontHeightInPoints((short) 7);
				fuenteTitulo.setColor(HSSFColor.BLACK.index);
				fuenteTitulo.setFontName("Arial");
				fuenteTitulo.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

				
				fuenteRoja1.setFontHeightInPoints((short) 8);
				fuenteRoja1.setColor(HSSFColor.RED.index);
				fuenteRoja1.setFontName("Arial");
				fuenteRoja1.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				fuenteRoja2.setColor(HSSFColor.RED.index);
				fuente3.setFontHeightInPoints((short) 10);
				fuente3.setItalic(false);
				style2.setFont(font);
				
				style.setFont(fuente);				
				
				styleTitulo3.setFont(fuenteTitulo);
				styleTitulo3.setWrapText(true);
				
				styleFondoRojo.setFont(fuente);
				style1.setFont(fuente3);
				style3.setFont(fuente3);
				styleDates.setFont(fuente3);
				styleDates3.setFont(fuente3);
				
				styleFloatDouble.setFont(fuente3);
				styleDecimal.setFont(fuente3);
				styleNumber.setFont(fuente3);
				
				styleIntegers.setFont(fuente3);
				styleIntegers2.setFont(fuente3);
				
				style10.setFont(fuenteRoja1);
				style11.setFont(fuenteRoja2);
				style12.setFont(fuenteRoja2);
				style13.setFont(fuenteRoja2);
				style14.setFont(fuente);
				style18.setFont(fuente);
				style19.setFont(fuente3);
				stylePercent.setFont(fuente3);
				stylePercentDouble.setFont(fuente3);

				generarGrid();
				
				
				if (subirRespons) {
					ServletOutputStream stream = null;
					try {
						response.setContentType("application/octet-stream");
						response.setHeader("Content-disposition", "attachment;filename=\"" + nameArchivo + "\"");
						response.addHeader("Content-description", "Event Attendees");
						stream = response.getOutputStream();
						response.setBufferSize(8192 * 16);
						stream = response.getOutputStream();
						wb.write(stream);
						stream.flush();
					} catch (Exception e) {				
						throw e;
					} finally {
						if (stream != null) {
							stream.close();
						}
					}
				} else {
					FileOutputStream fos  = null;
					try {
						String path = appsServletContext.getRealPath(PATH_IMG_SPL);
						fos = new FileOutputStream(new File(path + "/" + nameArchivo));
						wb.write(fos);
						fos.flush();
					} catch (Exception e) {
						throw e;
					} finally {
						if (fos != null) {
							fos.close();
						}
					}
				}
				
			
			} catch (Exception e) {
				// FIXME: Esta validacion funciona para IE8 o menor. Cuando se cancela el reporte lanza la siguiete excepcion
				if (e.toString().contains("ClientAbortException")) {
					log.info("El reporte fue cancelado.");
				} else {
					throw e;
				}
			}
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al construir el reporte en Excel.");
		}
	}

	public abstract void generarGrid() throws FinanMadridException;


	protected void crearStilos() {
		/** crea un estilo para que se distinga este rengl�n de los otros */
		style = wb.createCellStyle();
		style.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		styleTitulo3 = wb.createCellStyle();
		styleFondoRojo = wb.createCellStyle();
		style1 = wb.createCellStyle();
		style1.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		style2 = wb.createCellStyle();
		style3 = wb.createCellStyle();
		style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		style4 = wb.createCellStyle();
		style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		style11 = wb.createCellStyle();
		style11.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		style5 = wb.createCellStyle();
		style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		style6 = wb.createCellStyle();
		style6.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		style7 = wb.createCellStyle();
		style8 = wb.createCellStyle();
		style9 = wb.createCellStyle();
		style10 = wb.createCellStyle();
		style12 = wb.createCellStyle();
		style13 = wb.createCellStyle();
		style14 = wb.createCellStyle();
		style15 = wb.createCellStyle();
		style16 = wb.createCellStyle();
		style17 = wb.createCellStyle();
		style18 = wb.createCellStyle();
		style19 = wb.createCellStyle();
		
		
		style19.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		
		
		stylePercent = wb.createCellStyle();
		stylePercent.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		
		stylePercentDouble = wb.createCellStyle();
		stylePercentDouble.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		
		styleDates = wb.createCellStyle();
		styleDates.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

		styleDates3 = wb.createCellStyle();
		styleDates3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		
		styleFloatDouble = wb.createCellStyle();
		styleFloatDouble.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		
		styleDecimal = wb.createCellStyle();
		styleDecimal.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		
		styleNumber = wb.createCellStyle();
		styleNumber.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

		styleIntegers = wb.createCellStyle();
		styleIntegers.setAlignment(HSSFCellStyle.ALIGN_LEFT);

		styleIntegers2 = wb.createCellStyle();
		styleIntegers2.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		
		styleTitulo1 = wb.createCellStyle();
		styleTitulo1.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		styleTitulo1.setBorderBottom(HSSFCellStyle.BORDER_THIN);

		styleTitulo2 = wb.createCellStyle();
		styleTitulo2.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		styleTitulo2.setFont(fuente);

		
		
		/** pone color al rengl�n */
		format = wb.createDataFormat();
		style.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
				
		styleTitulo3.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		styleTitulo3.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		
		styleFondoRojo.setFillForegroundColor(HSSFColor.RED.index);
		styleFondoRojo.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		
		
		style10.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		style10.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		style2.setFillForegroundColor(HSSFColor.DARK_GREEN.index);
		style2.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		style7.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		style7.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		style8.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		style8.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		style9.setFillForegroundColor(HSSFColor.YELLOW.index);
		style9.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		style12.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		style12.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		style13.setFillForegroundColor(HSSFColor.YELLOW.index);
		style13.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		style14.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		style14.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		style16.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		style16.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		style17.setFillForegroundColor(HSSFColor.YELLOW.index);
		style17.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		style18.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		style18.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);



		/** pone borde al rengl�n */
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		style.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		
		styleTitulo3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		styleTitulo3.setBottomBorderColor(HSSFColor.BLACK.index);
		styleTitulo3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		styleTitulo3.setLeftBorderColor(HSSFColor.BLACK.index);
		styleTitulo3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		styleTitulo3.setRightBorderColor(HSSFColor.BLACK.index);
		styleTitulo3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		styleTitulo3.setTopBorderColor(HSSFColor.BLACK.index);
		styleTitulo3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		styleTitulo3.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		
		style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style2.setBottomBorderColor(HSSFColor.BLACK.index);
		style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style2.setLeftBorderColor(HSSFColor.BLACK.index);
		style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style2.setRightBorderColor(HSSFColor.BLACK.index);
		style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style2.setTopBorderColor(HSSFColor.BLACK.index);

		style3.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		style3.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		styleDates.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		styleDates.setDataFormat(HSSFDataFormat.getBuiltinFormat("m/d/yy"));

		styleDatesCenter = wb.createCellStyle();
		styleDatesCenter.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		styleDatesCenter.setDataFormat(HSSFDataFormat.getBuiltinFormat("m/d/yy"));
		styleDatesCenter.setFont(fuente3);
		
		styleDates2 = wb.createCellStyle();
		styleDates2.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		styleDates2.setFont(fuente3);
		styleDates2.setDataFormat((short)15);
		
		styleDates3.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		styleDates3.setDataFormat(HSSFDataFormat.getBuiltinFormat("m/d/yy h:mm"));
		
		styleFloatDouble.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		styleFloatDouble.setDataFormat(format.getFormat("#,##0.00"));
		
		styleDecimal.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		styleDecimal.setDataFormat(format.getFormat("###0.00"));
		
		styleNumber.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		styleNumber.setDataFormat(format.getFormat("###0"));

		styleIntegers.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		styleIntegers.setDataFormat(format.getFormat(" ###,###,###,##0"));

		styleIntegers2.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		styleIntegers2.setDataFormat(format.getFormat("###0"));
		
		styleGeneral = wb.createCellStyle();
		styleGeneral.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		styleGeneral.setDataFormat((short)1);		
		styleGeneral.setFont(fuente3);
		
		styleGeneral2 = wb.createCellStyle();
		styleGeneral2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		
		styleGeneral2.setDataFormat((short)1);		
		styleGeneral2.setFont(fuente3);
		
		
		stylePercent.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		stylePercent.setFont(font);		
		stylePercent.setDataFormat(format.getFormat(" 0%"));
		
		stylePercentDouble.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		stylePercentDouble.setFont(font);		
		stylePercentDouble.setDataFormat(format.getFormat(" 0.0%"));
		
		style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style4.setBottomBorderColor(HSSFColor.BLACK.index);
		style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style4.setLeftBorderColor(HSSFColor.BLACK.index);
		style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style4.setRightBorderColor(HSSFColor.BLACK.index);
		style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style4.setTopBorderColor(HSSFColor.BLACK.index);
		style4.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style5.setBottomBorderColor(HSSFColor.BLACK.index);
		style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style5.setLeftBorderColor(HSSFColor.BLACK.index);
		style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style5.setRightBorderColor(HSSFColor.BLACK.index);
		style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style5.setTopBorderColor(HSSFColor.BLACK.index);

		style6.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style6.setBottomBorderColor(HSSFColor.BLACK.index);
		style6.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style6.setLeftBorderColor(HSSFColor.BLACK.index);
		style6.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style6.setRightBorderColor(HSSFColor.BLACK.index);
		style6.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style6.setTopBorderColor(HSSFColor.BLACK.index);
		style6.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		style7.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style7.setBottomBorderColor(HSSFColor.BLACK.index);
		style7.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style7.setLeftBorderColor(HSSFColor.BLACK.index);
		style7.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style7.setRightBorderColor(HSSFColor.BLACK.index);
		style7.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style7.setTopBorderColor(HSSFColor.BLACK.index);
		style7.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		style8.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style8.setBottomBorderColor(HSSFColor.BLACK.index);
		style8.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style8.setLeftBorderColor(HSSFColor.BLACK.index);
		style8.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style8.setRightBorderColor(HSSFColor.BLACK.index);
		style8.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style8.setTopBorderColor(HSSFColor.BLACK.index);
		style8.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		style9.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style9.setBottomBorderColor(HSSFColor.BLACK.index);
		style9.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style9.setLeftBorderColor(HSSFColor.BLACK.index);
		style9.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style9.setRightBorderColor(HSSFColor.BLACK.index);
		style9.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style9.setTopBorderColor(HSSFColor.BLACK.index);
		style9.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style10.setBottomBorderColor(HSSFColor.BLACK.index);
		style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style10.setLeftBorderColor(HSSFColor.BLACK.index);
		style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style10.setRightBorderColor(HSSFColor.BLACK.index);
		style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style10.setTopBorderColor(HSSFColor.BLACK.index);
		style10.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style10.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		style11.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style11.setBottomBorderColor(HSSFColor.BLACK.index);
		style11.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style11.setLeftBorderColor(HSSFColor.BLACK.index);
		style11.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style11.setRightBorderColor(HSSFColor.BLACK.index);
		style11.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style11.setTopBorderColor(HSSFColor.BLACK.index);
		style11.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		style12.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style12.setBottomBorderColor(HSSFColor.BLACK.index);
		style12.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style12.setLeftBorderColor(HSSFColor.BLACK.index);
		style12.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style12.setRightBorderColor(HSSFColor.BLACK.index);
		style12.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style12.setTopBorderColor(HSSFColor.BLACK.index);
		style12.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		style13.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style13.setBottomBorderColor(HSSFColor.BLACK.index);
		style13.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style13.setLeftBorderColor(HSSFColor.BLACK.index);
		style13.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style13.setRightBorderColor(HSSFColor.BLACK.index);
		style13.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style13.setTopBorderColor(HSSFColor.BLACK.index);
		style13.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		style14.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style14.setBottomBorderColor(HSSFColor.BLACK.index);
		style14.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style14.setLeftBorderColor(HSSFColor.BLACK.index);
		style14.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style14.setRightBorderColor(HSSFColor.BLACK.index);
		style14.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style14.setTopBorderColor(HSSFColor.BLACK.index);
		style14.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style14.setDataFormat(format.getFormat(" ###,###,###,##0"));

		style15.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style15.setBottomBorderColor(HSSFColor.BLACK.index);
		style15.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style15.setLeftBorderColor(HSSFColor.BLACK.index);
		style15.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style15.setRightBorderColor(HSSFColor.BLACK.index);
		style15.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style15.setTopBorderColor(HSSFColor.BLACK.index);
		style15.setDataFormat(format.getFormat(" ###,###,###,##0"));

		style16.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style16.setBottomBorderColor(HSSFColor.BLACK.index);
		style16.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style16.setLeftBorderColor(HSSFColor.BLACK.index);
		style16.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style16.setRightBorderColor(HSSFColor.BLACK.index);
		style16.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style16.setTopBorderColor(HSSFColor.BLACK.index);
		style16.setDataFormat(format.getFormat(" ###,###,###,##0"));

		style17.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style17.setBottomBorderColor(HSSFColor.BLACK.index);
		style17.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style17.setLeftBorderColor(HSSFColor.BLACK.index);
		style17.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style17.setRightBorderColor(HSSFColor.BLACK.index);
		style17.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style17.setTopBorderColor(HSSFColor.BLACK.index);
		style17.setDataFormat(format.getFormat(" ###,###,###,##0"));

		style18.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style18.setBottomBorderColor(HSSFColor.BLACK.index);
		style18.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style18.setLeftBorderColor(HSSFColor.BLACK.index);
		style18.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style18.setRightBorderColor(HSSFColor.BLACK.index);
		style18.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style18.setTopBorderColor(HSSFColor.BLACK.index);
		style18.setDataFormat(format.getFormat(" ###,###,###,##0.0"));

		style19.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style19.setFont(font);
		
	}

	
	public int getContCol() {
		return contCol;
	}

	public void setContCol(int contCol) {
		this.contCol = contCol;
	}
	/**
	 * 
	 * @return
	 */
	public boolean isSubirRespons() {
		return subirRespons;
	}

	/**
	 * 
	 * @param subirRespons
	 */
	public void setSubirRespons(boolean subirRespons) {
		this.subirRespons = subirRespons;
	}

	/**
	 * 
	 * @param columnas
	 * @param j
	 */
	protected void crearCeldas(int columnas, int j) {
		for (int i = 1; i < columnas + 1; i++) {
			cell = dataRow.createCell((int) (i - 1));
			if (j == 1) {
				cell.setCellStyle(style);
			} else if (j == 2) {
				cell.setCellStyle(style18);
			} else if (j == 33) {
				cell.setCellStyle(styleTitulo3);
			} else if (j == 10) {
				cell.setCellStyle(styleTitulo1);
			} else {
				cell.setCellStyle(style3);
			}
		}
	}
	
	protected void crearCeldas(int columnas) {
		for (int i = 1; i < columnas + 1; i++) {
			cell = dataRow.createCell((int) (i - 1));
		}
	}

}
