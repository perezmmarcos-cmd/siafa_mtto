package finanmadrid.xls.cobranza;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.excel.EstilosExcel;
import org.fmm.archivos.excel.EstilosExcel.EFTipoEstilo;
import org.fmm.archivos.excel.EstilosExcel.EFTipoEstiloEncabezado;
import org.fmm.archivos.excel.GeneradorExcelHoja;

import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.pojo.reportes.SqlRptDispersionCobranza;

/**
 * 
 * @author amarroqu
 * 
 */
public class RptDispersionCobranzaXLS extends GeneradorExcelHoja {
	
//	private static final int COLUMNAS_FIJAS = 18;
//	private static final String NOMBRE_HOJA = "Cobranza";
//	
//	private List<SqlRptDispersionCobranza> contenidoList;
	
	
//	public RptDispersionCobranzaXLS(String nombreArchivo,List<SqlRptDispersionCobranza> contenidoList )  throws FinanMadridException {
//		super(nombreArchivo);
//		this.contenidoList = contenidoList;
//	}
	
//	@Override
//	protected void crearHojas(HSSFWorkbook wb) throws FinanMadridException {
//		
//		
//		HSSFSheet hoja =  wb.createSheet(NOMBRE_HOJA);			
//		generarEncabezado(wb,hoja);			
//		generarContenido(wb,hoja,contenidoList);
//		super.ajustarColumna(hoja, 0,COLUMNAS_FIJAS);
//		
//	}
	
	@Override
	protected void generarEncabezado(String encabezado, Long idPlantilla, HSSFSheet hoja, HSSFWorkbook wb) throws ArchivoException {
		HSSFCellStyle estiloEncabezado = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_SIN_FONDO_2);
		HSSFCellStyle estiloGris = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_GRIS_2);
		int indiceFilas = 0;
		HSSFRow fila = hoja.createRow(indiceFilas);
		fila.setHeight(Integer.valueOf(300).shortValue());
		
		int col = 0;		
		crearCeldas(estiloGris, fila,col, 2);
		fila.getCell(col++).setCellValue(new HSSFRichTextString("PROPIETARIO"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("CONTRATO"));
		
		crearCeldas(estiloGris, fila,col, 5);									
		fila.getCell(col++).setCellValue(new HSSFRichTextString("CAPITAL EXIGIBLE"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("COBRO CAPITAL EXIGIBLE"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("REDUCCION CAPITAL ORDINARIA"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("COBRO CAPITAL ANTICIPADO"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("REDUCCION CAPITAL ANTCIPADA"));
		
		crearCeldas(estiloEncabezado, fila,col, 4);
		fila.getCell(col++).setCellValue(new HSSFRichTextString("INTERES EXIGIBLE"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("COBRO INTERES EXIGIBLE"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("COBRO INTERES ANTICIPADO"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("INTERES LIQUIDACION ANTICIPADA"));
		
		crearCeldas(estiloGris, fila,col, 4);
		fila.getCell(col++).setCellValue(new HSSFRichTextString("IVA EXIGIBLE"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("COBRO IVA EXIGIBLE"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("COBRO IVA ANTICIPADO"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("IVA LIQUIDACION ANTCIPADA"));
		
		crearCeldas(estiloEncabezado, fila,col, 3);
		fila.getCell(col++).setCellValue(new HSSFRichTextString("INTERESES MORATORIOS"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("COB PENALIZACION"));
		fila.getCell(col++).setCellValue(new HSSFRichTextString("IVA POR PAGAR"));
		
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void generarContenido(List<?> contenidoList,String contenido, Integer filasEncabezados, Long idPlantilla,HSSFSheet hoja,HSSFWorkbook wb) throws ArchivoException {
		HSSFCellStyle estiloGeneral = EstilosExcel.getEstilo(wb, EFTipoEstilo.GENERAL);
		HSSFCellStyle estiloFlotanteC = EstilosExcel.getEstilo(wb, EFTipoEstilo.FLOTANTE_C);
		HSSFRow fila = null;
		HSSFCell celda = null;
		
		try {
				int indiceFilas = 1;								
				for (SqlRptDispersionCobranza registro : (List<SqlRptDispersionCobranza>)contenidoList) {
					fila = hoja.createRow(indiceFilas);					
					
					Integer col = 0;
					
					celda = crearCelda(estiloGeneral,fila,col++);
					if (Str.tieneValor(registro.getPropietario())){
						celda.setCellValue(new HSSFRichTextString(registro.getPropietario()));	
					}
		
					celda = crearCelda(estiloGeneral, fila,col++);
					if (registro.getNumeroContrato() != null) {
						celda.setCellValue(registro.getNumeroContrato());
					}
					
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getCapitalExigible() != null) {
						celda.setCellValue(registro.getCapitalExigible());
					}
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getCobroCapitalExigible() != null) {
						celda.setCellValue(registro.getCobroCapitalExigible());
					}
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getReduccionCapitalOrdinaria() != null) {
						celda.setCellValue(registro.getReduccionCapitalOrdinaria());
					}
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getCobroCapitalAnticipado() != null) {
						celda.setCellValue(registro.getCobroCapitalAnticipado());
					}					
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getReduccionCapitalAntcipada() != null) {
						celda.setCellValue(registro.getReduccionCapitalAntcipada());
					}
					
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getInteresExigible() != null) {
						celda.setCellValue(registro.getInteresExigible());
					}					
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getCobroInteresExigible() != null) {
						celda.setCellValue(registro.getCobroInteresExigible());
					}					
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getCobroInteresAnticipado() != null) {
						celda.setCellValue(registro.getCobroInteresAnticipado());
					}
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getInteresLiquidacionAnticipada() != null) {
						celda.setCellValue(registro.getInteresLiquidacionAnticipada());
					}

					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getIvaExigible() != null) {
						celda.setCellValue(registro.getIvaExigible());
					}					
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getCobroIvaExigible() != null) {
						celda.setCellValue(registro.getCobroIvaExigible());
					}
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getCobroIvaAnticipado() != null) {
						celda.setCellValue(registro.getCobroIvaAnticipado());
					}
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getIvaLiquidacionAnticipada() != null) {
						celda.setCellValue(registro.getIvaLiquidacionAnticipada());
					}
					
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getCobPenalizacion() != null) {
						celda.setCellValue(registro.getInteresesMoratorios());
					}					
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getInteresesMoratorios()!= null) {
						celda.setCellValue(registro.getCobPenalizacion());
					}
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getIvaPorPagar() != null) {
						celda.setCellValue(registro.getIvaPorPagar());
					}
					
					indiceFilas++;
				}
				
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new ArchivoException("Error al generar XLS Dispersion cobranza");
		}
	}
	
	
}
