package finanmadrid.xls.seguros;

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

public class RptCarteraSegurosXLS extends GeneradorExcelHoja {

	private static final int COLUMNAS_FIJAS_INICIO = 4;
	
	private String fechaInicio = "";
	private String fechaFin = "";
	
	public RptCarteraSegurosXLS(){
		super();
	}
	
	public RptCarteraSegurosXLS(String fechaInicio, String fechaFin){
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}
	
	@Override
	protected void generarEncabezado(String encabezado, Long idPlantilla, HSSFSheet hoja, HSSFWorkbook wb) throws ArchivoException {
		HSSFCellStyle estiloGris = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_GRIS_2);
		HSSFCellStyle estiloVerde = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.FONDO_VERDE);
		HSSFCellStyle estiloTitVerde = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_FONDO_VERDE);

		HSSFCell celda = null;
		HSSFRow dataRow = hoja.createRow(0);

		int col = 0;		
		
		dataRow.setHeight((short) 800);
				
		for (int i = 0; i < COLUMNAS_FIJAS_INICIO; i++) {
			celda = crearCelda(estiloTitVerde, dataRow, col);
			celda.setCellValue(new HSSFRichTextString("SIAFA Reporte de Cartera Seguros"));
			hoja.addMergedRegion(new CellRangeAddress(0, 1, 0, COLUMNAS_FIJAS_INICIO-1));
		}

		if(fechaInicio != "" && fechaFin != ""){
			celda = crearCelda(estiloVerde, dataRow, 4);
			celda.setCellValue(new HSSFRichTextString("Fecha Inicio: "));

			celda = crearCelda(estiloVerde, dataRow, 5);
			celda.setCellValue(new HSSFRichTextString(fechaInicio));			
		}else{
			celda = crearCelda(estiloVerde, dataRow, 4);
			celda.setCellValue(new HSSFRichTextString("Cartera Viva Total"));

			celda = crearCelda(estiloVerde, dataRow, 5);
			celda.setCellValue(new HSSFRichTextString(""));			
		}
		

		
		for(int i=6; i <= 58; i++){
			celda = crearCelda(estiloVerde, dataRow, i);
			celda.setCellValue(new HSSFRichTextString(""));
		}

		
//		celda = crearCelda(estiloVerde, dataRow, 6);
//		celda.setCellValue(new HSSFRichTextString(""));
//		
//		celda = crearCelda(estiloVerde, dataRow, 7);
//		celda.setCellValue(new HSSFRichTextString(""));
		
		//pict.resize();
		
		col = 0;
		dataRow = hoja.createRow(1);
		
		dataRow.setHeight((short) 800);
		
		if(fechaInicio != "" && fechaFin != ""){
			celda = crearCelda(estiloVerde, dataRow, 4);
			celda.setCellValue(new HSSFRichTextString("Fecha Fin: "));

			celda = crearCelda(estiloVerde, dataRow, 5);
			celda.setCellValue(new HSSFRichTextString(fechaFin));
		}else{
			celda = crearCelda(estiloVerde, dataRow, 4);
			celda.setCellValue(new HSSFRichTextString(""));

			celda = crearCelda(estiloVerde, dataRow, 5);
			celda.setCellValue(new HSSFRichTextString(""));			
		}

		for(int i=6; i <= 58; i++){
			celda = crearCelda(estiloVerde, dataRow, i);
			celda.setCellValue(new HSSFRichTextString(""));
		}
		
//		celda = crearCelda(estiloVerde, dataRow, 5);
//		celda.setCellValue(new HSSFRichTextString(""));
//		
//		celda = crearCelda(estiloVerde, dataRow, 6);
//		celda.setCellValue(new HSSFRichTextString(""));
//		
//		celda = crearCelda(estiloVerde, dataRow, 7);
//		celda.setCellValue(new HSSFRichTextString(""));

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
