package finanmadrid.xls.credito;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.excel.EstilosExcel;
import org.fmm.archivos.excel.EstilosExcel.EFTipoEstilo;
import org.fmm.archivos.excel.EstilosExcel.EFTipoEstiloEncabezado;
import org.fmm.archivos.excel.GeneradorExcelHoja;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author amarroqu
 * 
 */
public class EprcComercialXLS extends GeneradorExcelHoja {
	
	private Long periodo;
	private Double udi;
	
	
	public EprcComercialXLS()  throws FinanMadridException  {
	}
	public EprcComercialXLS(Long periodo, Double udi)  throws FinanMadridException  {
		this.periodo = periodo;
		this.udi = udi;
	}
	
	
	@Override
	protected void generarEncabezado(String encabezado, Long idPlantilla, HSSFSheet hoja, HSSFWorkbook wb) throws ArchivoException {

		HSSFCellStyle estiloEncabezado = EstilosExcel.getEstilo(wb, EFTipoEstilo.TEXTO);
		HSSFCellStyle estiloGris = EstilosExcel.getEstiloEncabezado(wb, EFTipoEstiloEncabezado.TIT_GRIS_2);
		
		HSSFCell celda = null;
		HSSFRow dataRow = hoja.createRow(0);
		celda = crearCelda(estiloGris, dataRow, 0);
		celda.setCellValue("Periodo");
		celda = crearCelda(estiloEncabezado, dataRow, 1);
		celda.setCellValue(periodo);
		
		dataRow = hoja.createRow(1);
		celda = crearCelda(estiloGris, dataRow, 0);
		celda.setCellValue("UDI");
		celda = crearCelda(estiloEncabezado, dataRow, 1);
		celda.setCellValue(udi);
		
		super.generarEncabezado(encabezado, idPlantilla, hoja, wb, 2);
		
	}

	


	
}
