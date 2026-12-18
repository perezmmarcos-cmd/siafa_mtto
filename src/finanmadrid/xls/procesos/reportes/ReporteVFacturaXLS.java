package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteVFactura;
import finanmadrid.xls.GenerarExcel;

/***
 * @author jeanvega
 * 
 **/
public class ReporteVFacturaXLS extends GenerarExcel {
	private List <ReporteVFactura> list;
	
	public ReporteVFacturaXLS(List <ReporteVFactura> list){
		this.list = list;
		this.setContCol(11);
		this.setSubirRespons(true);
	}
	
	private void generarEncabezadoDetalle() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		
		int col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("#"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NUMERO DE CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA ACTIVACION"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NOMBRE CLIENTE"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PROPIETARIO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CARTERA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("VALOR FACTURA DEL VEHICULO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("LOCALIZADOR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("GARANTIA EXTENDIDA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ACCESORIOS"));
	}
	
	
	
	@Override
	public void generarGrid() throws FinanMadridException {
		
		
//		int columnas=7;
		
		generarEncabezadoDetalle();
		if (!list.isEmpty()) {
			int index = 1;
			for (ReporteVFactura registro : list) {
				
				dataRow = sheet.createRow(index);
				crearCeldas(this.getContCol(), 3);
				int col = 0;

				dataRow.getCell(col).setCellStyle(style19);
				dataRow.getCell(col++).setCellValue(index);

				dataRow.getCell(col).setCellStyle(style19);
				dataRow.getCell(col++).setCellValue((registro.getNumeroContrato() == null) ? "" : registro.getNumeroContrato());

				dataRow.getCell(col).setCellStyle(styleDatesCenter);
				dataRow.getCell(col++).setCellValue(registro.getFechaActivacion());
				
				dataRow.getCell(col).setCellStyle(style19);
				dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getNombreCliente() == null) ? "" : registro.getNombreCliente()));

				dataRow.getCell(col).setCellStyle(style19);
				dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getEstatus() == null) ? "" : registro.getEstatus()));

				dataRow.getCell(col).setCellStyle(style19);
				dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getPropietario() == null) ? "" : registro.getPropietario()));

				dataRow.getCell(col).setCellStyle(style19);
				dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCartera() == null) ? "" : registro.getCartera()));

				
				dataRow.getCell(col).setCellStyle(styleFloatDouble);
				dataRow.getCell(col++).setCellValue((registro.getValorFactVehiculo() == null) ? 0.0 : registro.getValorFactVehiculo());

				dataRow.getCell(col).setCellStyle(styleFloatDouble);
				dataRow.getCell(col++).setCellValue((registro.getLocalizador() == null) ? 0.0 : registro.getLocalizador());
				
				dataRow.getCell(col).setCellStyle(styleFloatDouble);
				dataRow.getCell(col++).setCellValue((registro.getGarantiaExtendida() == null) ? 0.0 : registro.getGarantiaExtendida());

				dataRow.getCell(col).setCellStyle(styleFloatDouble);
				dataRow.getCell(col++).setCellValue((registro.getAccesorios() == null) ? 0.0 : registro.getAccesorios());

				index++;
			}

			for (int i = 0; i < this.getContCol(); i++) {
				sheet.autoSizeColumn((short) i);
			}
		}
		}
	
}
