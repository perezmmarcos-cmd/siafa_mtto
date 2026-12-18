
package finanmadrid.xls.contables;
import hildebrando.framework.util.FechaUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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

import finanmadrid.comun.dominio.Str;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.SqlRptFeeDetalle;

/**
 * 
 * @author mperez
 * 
 */
public class RptFeeDetalleXLS extends GeneradorExcelHoja {
	
	private static final int COLUMNAS_FIJAS_INICIO = 7;
	private static final int COLUMNAS_FIJAS_FIN = 3;
	private static final int COLUMNAS_X_MES = 6;
	private Date periodo;
	private int meses = 0;
	private List <FmatfTCatPropietario> listaProp = new ArrayList<FmatfTCatPropietario>();
	
	
	public RptFeeDetalleXLS(Date periodo,Integer meses)  throws FinanMadridException  {
		this.periodo = periodo;
		this.meses = meses;
	}
	public RptFeeDetalleXLS(Date periodo,Integer meses, ArrayList<FmatfTCatPropietario> listaProp )  throws FinanMadridException  {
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
		
		for (int i = 0; i < COLUMNAS_FIJAS_INICIO; i++) {
			celda = crearCelda(estiloEncabezado, dataRow, col++);
			celda.setCellValue(new HSSFRichTextString(""));						
		}
			
		for (int i =0; i< meses;i++) {
			celda = crearCelda(estiloEncabezado, dataRow, col);
			celda.setCellValue(new HSSFRichTextString(FechaUtil.formateaFechas(FechaUtil.sumarMeses(periodo, i), "MMM-yy")));		
			hoja.addMergedRegion(new CellRangeAddress(0,0,col,col+COLUMNAS_X_MES-1));
			col += COLUMNAS_X_MES;
		}
		
		dataRow = hoja.createRow(1);
		col = 0;
		
		String[] arregloEncabezado = encabezado.split("\\|");
		
		for(int i = 0; i < arregloEncabezado.length; i++){
			celda = crearCelda(estiloGris, dataRow,i);
			celda.setCellValue(new HSSFRichTextString(arregloEncabezado[i]));
		}
		
		int non = 0;
		col = arregloEncabezado.length;
		String prefijo = "";
		for (int i = 0; i < meses; i++) {
			prefijo = "T"+ String.valueOf(meses-i) ;
			celda = crearCelda(non%2==1?estiloEncabezado:estiloGris, dataRow,col++);
			celda.setCellValue(new HSSFRichTextString( prefijo +" INSOLUTO"));	//
			
			celda = crearCelda(non%2==1?estiloEncabezado:estiloGris, dataRow,col++);//
			celda.setCellValue(new HSSFRichTextString(prefijo +" EXIGIBLE"));
			
			celda = crearCelda(non%2==1?estiloEncabezado:estiloGris, dataRow,col++);
			celda.setCellValue(new HSSFRichTextString(prefijo +" EXIGIBLE MAS PENDIENTE"));//,T14_PAGO, T14_VOL_PAGO, T14_PENDIENTE
			
			celda = crearCelda(non%2==1?estiloEncabezado:estiloGris, dataRow,col++);
			celda.setCellValue(new HSSFRichTextString(prefijo +" PAGO"));//,, T14_VOL_PAGO, T14_PENDIENTE
			
			celda = crearCelda(non%2==1?estiloEncabezado:estiloGris, dataRow,col++);
			celda.setCellValue(new HSSFRichTextString(prefijo +" VOL PAGO"));//,, , T14_PENDIENTE
			
			celda = crearCelda(non%2==1?estiloEncabezado:estiloGris, dataRow,col++);
			celda.setCellValue(new HSSFRichTextString(prefijo +" PENDIENTE")); 
			non++;
		}
		
		col ++;
	}

	
	@SuppressWarnings("unchecked")
	@Override
	protected void generarContenido(List<?> contenidoList,String contenido, Integer filasEncabezados, Long idPlantilla,HSSFSheet hoja,HSSFWorkbook wb) throws ArchivoException {
		
		HSSFCellStyle estiloGeneral = EstilosExcel.getEstilo(wb, EFTipoEstilo.GENERAL);
		HSSFCellStyle estiloFechaCorta = EstilosExcel.getEstilo(wb, EFTipoEstilo.FECHA_CORTA);
		HSSFCellStyle estiloFlotanteC = EstilosExcel.getEstilo(wb, EFTipoEstilo.FLOTANTE_C);
		
		HSSFRow fila = null;
		HSSFCell celda = null;

		
		try {
				int index = 2;								
				for (SqlRptFeeDetalle registro : (List<SqlRptFeeDetalle>) contenidoList) {
					fila = hoja.createRow(index);					
					
					Integer col = 0;
					
					celda = crearCelda(estiloGeneral,fila,col++);
					if (registro.getIdPropietario()!=null )
						celda.setCellValue(registro.getIdPropietario());	
		
					celda = crearCelda(estiloGeneral, fila,col++);
					if (registro.getContrato()!= null) 
						celda.setCellValue(registro.getContrato());
					celda = crearCelda(estiloFechaCorta, fila,col++);
					
					if (Str.tieneValor(registro.getFechaActivacion())) 
						celda.setCellValue(new HSSFRichTextString(registro.getFechaActivacion()));
					
					celda = crearCelda(estiloGeneral, fila,col++);
					if (Str.tieneValor(registro.getEstatus())) 
						celda.setCellValue(new HSSFRichTextString(registro.getEstatus()));
					
					celda = crearCelda(estiloGeneral, fila,col++);
					if (Str.tieneValor(registro.getCartera())) 
						celda.setCellValue(new HSSFRichTextString(registro.getCartera()));
					
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getMontoFinanciado() != null) 
						celda.setCellValue(registro.getMontoFinanciado());
					
					celda = crearCelda(estiloGeneral, fila,col++);
					if (Str.tieneValor(registro.getTipoPersona())) 
						celda.setCellValue(new HSSFRichTextString(registro.getTipoPersona()));


					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT14Insoluto() != null) 
						celda.setCellValue(registro.getT14Insoluto());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT14Exigible() != null) 
						celda.setCellValue(registro.getT14Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT14ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT14ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT14Pago() != null) 
						celda.setCellValue(registro.getT14Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT14VolPago() != null) 
						celda.setCellValue(registro.getT14VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT14Pendiente() != null) 
						celda.setCellValue(registro.getT14Pendiente());
					
					
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT13Insoluto() != null) 
						celda.setCellValue(registro.getT13Insoluto());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT13Exigible() != null) 
						celda.setCellValue(registro.getT13Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT13ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT13ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT13Pago() != null) 
						celda.setCellValue(registro.getT13Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT13VolPago() != null) 
						celda.setCellValue(registro.getT13VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT13Pendiente() != null) 
						celda.setCellValue(registro.getT13Pendiente());
						
						
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT12Insoluto() != null) 
						celda.setCellValue(registro.getT12Insoluto());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT12Exigible() != null) 
						celda.setCellValue(registro.getT12Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT12ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT12ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT12Pago() != null) 
						celda.setCellValue(registro.getT12Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT12VolPago() != null) 
						celda.setCellValue(registro.getT12VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT12Pendiente() != null) 
						celda.setCellValue(registro.getT12Pendiente());
						
						
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT11Insoluto() != null) 
						celda.setCellValue(registro.getT11Insoluto());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT11Exigible() != null) 
						celda.setCellValue(registro.getT11Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT11ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT11ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT11Pago() != null) 
						celda.setCellValue(registro.getT11Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT11VolPago() != null) 
						celda.setCellValue(registro.getT11VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT11Pendiente() != null) 
						celda.setCellValue(registro.getT11Pendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					
					if (registro.getT10Insoluto() != null) 
						celda.setCellValue(registro.getT10Insoluto());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT10Exigible() != null) 
						celda.setCellValue(registro.getT10Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT10ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT10ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT10Pago() != null) 
						celda.setCellValue(registro.getT10Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT10VolPago() != null) 
						celda.setCellValue(registro.getT10VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT10Pendiente() != null) 
						celda.setCellValue(registro.getT10Pendiente());
						
						
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT9Insoluto() != null) 
						celda.setCellValue(registro.getT9Insoluto() );
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT9Exigible() != null) 
						celda.setCellValue(registro.getT9Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT9ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT9ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT9Pago() != null) 
						celda.setCellValue(registro.getT9Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT9VolPago() != null) 
						celda.setCellValue(registro.getT9VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT9Pendiente() != null) 
						celda.setCellValue(registro.getT9Pendiente());
						




					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT8Insoluto() != null) 
						celda.setCellValue(registro.getT8Insoluto() );
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT8Exigible() != null) 
						celda.setCellValue(registro.getT8Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT8ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT8ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT8Pago() != null) 
						celda.setCellValue(registro.getT8Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT8VolPago() != null) 
						celda.setCellValue(registro.getT8VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT8Pendiente() != null) 
						celda.setCellValue(registro.getT8Pendiente());


					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT7Insoluto() != null) 
						celda.setCellValue(registro.getT7Insoluto() );
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT7Exigible() != null) 
						celda.setCellValue(registro.getT7Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT7ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT7ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT7Pago() != null) 
						celda.setCellValue(registro.getT7Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT7VolPago() != null) 
						celda.setCellValue(registro.getT7VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT7Pendiente() != null) 
						celda.setCellValue(registro.getT7Pendiente());


					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT6Insoluto() != null) 
						celda.setCellValue(registro.getT6Insoluto() );
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT6Exigible() != null) 
						celda.setCellValue(registro.getT6Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT6ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT6ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT6Pago() != null) 
						celda.setCellValue(registro.getT6Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT6VolPago() != null) 
						celda.setCellValue(registro.getT6VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT6Pendiente() != null) 
						celda.setCellValue(registro.getT6Pendiente());
						
						
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT5Insoluto() != null) 
						celda.setCellValue(registro.getT5Insoluto() );
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT5Exigible() != null) 
						celda.setCellValue(registro.getT5Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT5ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT5ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT5Pago() != null) 
						celda.setCellValue(registro.getT5Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT5VolPago() != null) 
						celda.setCellValue(registro.getT5VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT5Pendiente() != null) 
						celda.setCellValue(registro.getT5Pendiente());
						
						

					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT4Insoluto() != null) 
						celda.setCellValue(registro.getT4Insoluto() );
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT4Exigible() != null) 
						celda.setCellValue(registro.getT4Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT4ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT4ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT4Pago() != null) 
						celda.setCellValue(registro.getT4Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT4VolPago() != null) 
						celda.setCellValue(registro.getT4VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT4Pendiente() != null) 
						celda.setCellValue(registro.getT4Pendiente());
						
						

					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT3Insoluto() != null) 
						celda.setCellValue(registro.getT3Insoluto() );
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT3Exigible() != null) 
						celda.setCellValue(registro.getT3Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT3ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT3ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT3Pago() != null) 
						celda.setCellValue(registro.getT3Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT3VolPago() != null) 
						celda.setCellValue(registro.getT3VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT3Pendiente() != null) 
						celda.setCellValue(registro.getT3Pendiente());
						

					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT2Insoluto() != null) 
						celda.setCellValue(registro.getT2Insoluto() );
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT2Exigible() != null) 
						celda.setCellValue(registro.getT2Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT2ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT2ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT2Pago() != null) 
						celda.setCellValue(registro.getT2Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT2VolPago() != null) 
						celda.setCellValue(registro.getT2VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT2Pendiente() != null) 
						celda.setCellValue(registro.getT2Pendiente());

					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT1Insoluto() != null) 
						celda.setCellValue(registro.getT1Insoluto() );
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT1Exigible() != null) 
						celda.setCellValue(registro.getT1Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT1ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT1ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT1Pago() != null) 
						celda.setCellValue(registro.getT1Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT1VolPago() != null) 
						celda.setCellValue(registro.getT1VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT1Pendiente() != null) 
						celda.setCellValue(registro.getT1Pendiente());
						

					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT0Insoluto() != null) 
						celda.setCellValue(registro.getT0Insoluto() );
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT0Exigible() != null) 
						celda.setCellValue(registro.getT0Exigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT0ExigibleMasPendiente() != null) 
						celda.setCellValue(registro.getT0ExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT0Pago() != null) 
						celda.setCellValue(registro.getT0Pago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT0VolPago() != null) 
						celda.setCellValue(registro.getT0VolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.getT0Pendiente() != null) 
						celda.setCellValue(registro.getT0Pendiente());
						
						
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.gettAInsoluto()!= null) 
						celda.setCellValue(registro.gettAInsoluto() );
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.gettAExigible() != null) 
						celda.setCellValue(registro.gettAExigible());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.gettAExigibleMasPendiente() != null) 
						celda.setCellValue(registro.gettAExigibleMasPendiente());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.gettAPago() != null) 
						celda.setCellValue(registro.gettAPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.gettAVolPago() != null) 
						celda.setCellValue(registro.gettAVolPago());
					celda = crearCelda(estiloFlotanteC, fila,col++);
					if (registro.gettAPendiente() != null) 
						celda.setCellValue(registro.gettAPendiente());


					index++;
				}
				
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new ArchivoException("Error al generar XLS Gravados y exentos");
		}
	}
	
}
