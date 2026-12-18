package finanmadrid.xls.cobranza;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.excel.EstilosExcel;
import org.fmm.archivos.excel.EstilosExcel.EFTipoEstiloEncabezado;
import org.fmm.archivos.excel.GeneradorExcelHoja;

public class RptIndicadoresXLS extends GeneradorExcelHoja {

	private static final int COLUMNAS_FIJAS_INICIO = 3;
	
	private String fechaInicio = "";
	private String fechaFin = "";
	
	public RptIndicadoresXLS(){
		super();
	}
	
	public RptIndicadoresXLS(String fechaInicio, String fechaFin){
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}
	
	@Override
	protected void generarEncabezado(String encabezado, Long idPlantilla, HSSFSheet hoja, HSSFWorkbook wb) throws ArchivoException {
		//HSSFCellStyle estiloEncabezado = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_SIN_FONDO_2);
		HSSFCellStyle estiloGris = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_GRIS_2);
		HSSFCellStyle estiloRojo = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.FONDO_ROJO);
		HSSFCellStyle estiloTitRojo = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_FONDO_ROJO);

//		// Adds a picture to the workbook
//		int pictureIdx = -1;
//		try {
//			// FileInputStream obtains input bytes from the image file
//			InputStream inputStream = new FileInputStream("C:\\jboss-4.2.2.GA\\server\\default\\deploy\\siafa.war\\images\\logo.jpg");
//			// Get the contents of an InputStream as a byte[].
//			byte[] bytes = IOUtils.toByteArray(inputStream);
//			pictureIdx = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
//			// close the input stream
//			inputStream.close();
//		} catch (Exception e) {
//			// TODO: handle exception
//		}
//
//		// Returns an object that handles instantiating concrete classes
//		CreationHelper helper = wb.getCreationHelper();
//
//		// Creates the top-level drawing patriarch.
//		Drawing drawing = hoja.createDrawingPatriarch();
//
//		// Create an anchor that is attached to the worksheet
//		ClientAnchor anchor = helper.createClientAnchor();
//		// set top-left corner for the image
//		anchor.setCol1(1);
//		anchor.setRow1(0);
//		anchor.setCol2(2);
//		anchor.setRow2(1);
//
//		// Creates a picture
//		Picture pict = drawing.createPicture(anchor, pictureIdx);
//		// Reset the image to the original size

		
		HSSFCell celda = null;
		HSSFRow dataRow = hoja.createRow(0);

		int col = 0;		
		
		dataRow.setHeight((short) 800);
				
		for (int i = 0; i < COLUMNAS_FIJAS_INICIO; i++) {
			celda = crearCelda(estiloTitRojo, dataRow, col);
			celda.setCellValue(new HSSFRichTextString("Reporte de Indicadores por Gestor"));
			hoja.addMergedRegion(new CellRangeAddress(0, 1, 0, COLUMNAS_FIJAS_INICIO-1));
		}

		celda = crearCelda(estiloRojo, dataRow, 3);
		celda.setCellValue(new HSSFRichTextString("Fecha Inicio: "));

		celda = crearCelda(estiloRojo, dataRow, 4);
		celda.setCellValue(new HSSFRichTextString(fechaInicio));
		
		celda = crearCelda(estiloRojo, dataRow, 5);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 6);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 7);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 8);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 9);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 10);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 11);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 12);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 13);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 14);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 15);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 16);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 17);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 18);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 19);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 20);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 21);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 22);
		celda.setCellValue(new HSSFRichTextString(""));
		
		
		//pict.resize();
		
		col = 0;
		dataRow = hoja.createRow(1);
		
		dataRow.setHeight((short) 800);
		
		celda = crearCelda(estiloRojo, dataRow, 3);
		celda.setCellValue(new HSSFRichTextString("Fecha Fin: "));

		celda = crearCelda(estiloRojo, dataRow, 4);
		celda.setCellValue(new HSSFRichTextString(fechaFin));
		
		celda = crearCelda(estiloRojo, dataRow, 5);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 6);
		celda.setCellValue(new HSSFRichTextString(""));
		
		celda = crearCelda(estiloRojo, dataRow, 7);
		celda.setCellValue(new HSSFRichTextString(""));

		dataRow = hoja.createRow(2);
		col = 0;
		crearCeldas(estiloGris, dataRow, col, COLUMNAS_FIJAS_INICIO);
		
		String[] arregloEncabezado = encabezado.split("\\|");
		
		for(int i = 0; i < arregloEncabezado.length; i++){
			celda = crearCelda(estiloGris, dataRow,i);
			celda.setCellValue(new HSSFRichTextString(arregloEncabezado[i]));
		}
		
		
	}
	
}
