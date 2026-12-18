package finanmadrid.xls.contables;

import hildebrando.framework.util.FechaUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.excel.EstilosExcel;
import org.fmm.archivos.excel.EstilosExcel.EFTipoEstilo;
import org.fmm.archivos.excel.EstilosExcel.EFTipoEstiloEncabezado;
import org.fmm.archivos.excel.GeneradorExcelHoja;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.SqlRptFeeConsolidado;

/**
 * 
 * @author mperez
 * 
 */
public class RptFeeConsolidadoXLS extends GeneradorExcelHoja {
	
	private static final int COLUMNAS_FIJAS_INICIO = 5;
	private static final int COLUMNAS_FIJAS_FIN = 3;
	private static final int COLUMNAS_X_MES = 2;
	private Date periodo;
	private int meses = 0;
	private List <FmatfTCatPropietario> listaProp = new ArrayList<FmatfTCatPropietario>();
	
	

	public RptFeeConsolidadoXLS(Date periodo,Integer meses)  throws FinanMadridException  {
		this.periodo = periodo;
		this.meses = meses;
	}
	public RptFeeConsolidadoXLS(Date periodo,Integer meses, ArrayList<FmatfTCatPropietario> listaProp )  throws FinanMadridException  {
		this.periodo = periodo;
		this.meses = meses;
		this.listaProp = listaProp;
	}
	@Override
	protected void generarHoja(String titulo, List<?> contenidoList,String encabezado, String contenido,Integer numColumnas,Integer filasEncabezados, Long idPlantilla, HSSFWorkbook wb) throws ArchivoException {
		HSSFSheet hoja = wb.createSheet(titulo);
		generarEncabezado(encabezado, idPlantilla, hoja, wb);
		generarContenido(contenidoList, contenido,filasEncabezados, idPlantilla, hoja, wb);
		super.ajustarColumna(hoja, 0,COLUMNAS_FIJAS_INICIO+(meses*COLUMNAS_X_MES)+COLUMNAS_FIJAS_FIN);
	}
	
	@Override
	protected void generarEncabezado(String encabezado, Long idPlantilla, HSSFSheet hoja, HSSFWorkbook wb) throws ArchivoException {
		HSSFCellStyle estiloEncabezado = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_SIN_FONDO_2);
		HSSFCellStyle estiloGris = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_GRIS_2);
		
		HSSFCell celda = null;
		HSSFRow dataRow = hoja.createRow(0);

		int col = 0;		
		
			celda = crearCelda(estiloEncabezado, dataRow, col++);
			celda.setCellValue(new HSSFRichTextString(""));						
		for(FmatfTCatPropietario propietario : listaProp ){
			celda = crearCelda(estiloEncabezado, dataRow, col);
			celda.setCellValue(new HSSFRichTextString(propietario.getDescripcion()));
			hoja.addMergedRegion(new CellRangeAddress(0,0,col,col+COLUMNAS_X_MES-1));
			col += COLUMNAS_X_MES;
		}
		
		dataRow = hoja.createRow(1);
		col = 0;
		crearCeldas(estiloEncabezado, dataRow,col, 1);
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Periodo"));
		
		int non = 0;
		for(FmatfTCatPropietario propietario : listaProp ){
			celda = crearCelda(non%2==1?estiloEncabezado:estiloGris, dataRow,col++);
			celda.setCellValue(new HSSFRichTextString("EXIGIBLE"));	
			
			celda = crearCelda(non%2==1?estiloEncabezado:estiloGris, dataRow,col++);
			celda.setCellValue(new HSSFRichTextString("COBRANZA"));
			
			non++;
		}
		
		col ++;
	}

	
	@SuppressWarnings("unchecked")
	@Override
	protected void generarContenido(List<?> contenidoList,String contenido, Integer filasEncabezados, Long idPlantilla,HSSFSheet hoja,HSSFWorkbook wb) throws ArchivoException {
		
		HSSFCellStyle estiloGeneral = EstilosExcel.getEstilo(wb, EFTipoEstilo.GENERAL);
		HSSFCellStyle estiloFlotanteC = EstilosExcel.getEstilo(wb, EFTipoEstilo.FLOTANTE_C);
		
		HSSFRow fila = null;
		HSSFCell celda = null;

		try {
				int index = 2;	
				
				Map<Integer,List<?>> registrosMap = new TreeMap<Integer, List<?>>();
				List <SqlRptFeeConsolidado> lista = null;
				
				
				for (SqlRptFeeConsolidado registro : (List<SqlRptFeeConsolidado>) contenidoList) {
					registrosMap.put(registro.getPeriodo(), new ArrayList<SqlRptFeeConsolidado>());
				};
				
				for (SqlRptFeeConsolidado registro : (List<SqlRptFeeConsolidado>) contenidoList) {					
					lista = (List<SqlRptFeeConsolidado>) registrosMap.get(registro.getPeriodo());
					lista.add(registro);
					registrosMap.remove(registro.getPeriodo());
					registrosMap.put(registro.getPeriodo(), lista);
				}
							
				int indice=0;
					for(Map.Entry<Integer, List<?>> mapData : registrosMap.entrySet()) {
					
					String fechaPeriodo = FechaUtil.formateaFechas(FechaUtil.sumarMeses(periodo, indice), "MMM-yy");
					
					lista = (List<SqlRptFeeConsolidado>) mapData.getValue();
					fila = hoja.createRow(index);
					Integer col = 0;
					int elementNumber= 1;
					for(SqlRptFeeConsolidado dato: lista){
						if(elementNumber==1){
							celda = crearCelda(estiloGeneral,fila,col++);
							celda.setCellValue(new HSSFRichTextString(fechaPeriodo));
							
						}

						celda = crearCelda(estiloFlotanteC,fila,col++);
						celda.setCellValue(dato.getExigible());
						
						celda = crearCelda(estiloFlotanteC,fila,col++);
						celda.setCellValue(dato.getCobranza());
						elementNumber++;
					}
					index++;
					indice++;
				}
				
		} catch (Exception e) {
			e.printStackTrace();
			throw new ArchivoException("Error al generar XLS Gravados y exentos");
		}
	}
	
}
