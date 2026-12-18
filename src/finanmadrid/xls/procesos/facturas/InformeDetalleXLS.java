package finanmadrid.xls.procesos.facturas;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatfTRptDetFactura;
import finanmadrid.xls.GenerarExcel;

public class InformeDetalleXLS extends GenerarExcel{
	private List <FmatfTRptDetFactura> detalles;
	private String  tipoFactura;

	public String getTipoFactura() {
		return tipoFactura;
	}

	public void setTipoFactura(String tipoFactura) {
		this.tipoFactura = tipoFactura;
	}

	/**
	 * @return the detalles
	 */
	public List<FmatfTRptDetFactura> getDetalles() {
		return detalles;
	}

	/**
	 * @param detalles the detalles to set
	 */
	public void setDetalles(List<FmatfTRptDetFactura> detalles) {
		this.detalles = detalles;
	}

	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			bodyExcel();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ReporteBuroXLS");
		}

	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("ID_FACTURA"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("FOLIO_FACTURA"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("FECHA_EXIGIBILIDAD"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("NUMERO_CONTRATO"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("NUMERO_RECIBO"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("CONCEPTO"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("IMPORTE"));
		dataRow.getCell(7).setCellValue(new HSSFRichTextString("IVA"));
		dataRow.getCell(8).setCellValue(new HSSFRichTextString("NOMBRE"));
		dataRow.getCell(9).setCellValue(new HSSFRichTextString("COBRO_FACTURA"));
		dataRow.getCell(10).setCellValue(new HSSFRichTextString("STATUS"));
		dataRow.getCell(11).setCellValue(new HSSFRichTextString("TIPO FACTURA"));
	}
	/**
	 * 
	 */
	private void bodyExcel(){
		
		int columnas=12;
		sheet.setColumnWidth( 0, (short) (3 * 1000));
		sheet.setColumnWidth( 1, (short) (4 * 1000));
		sheet.setColumnWidth( 2, (short) (5 * 1000));
		sheet.setColumnWidth( 3, (short) (5 * 1000));
		sheet.setColumnWidth( 4, (short) (4 * 1000));
		sheet.setColumnWidth( 6, (short) (3 * 1000));
		sheet.setColumnWidth( 7, (short) (3 * 1000));
		sheet.setColumnWidth( 9, (short) (5 * 1000));
		sheet.setColumnWidth( 10, (short) (5 * 1000));
		sheet.setColumnWidth( 11, (short) (5 * 1000));

			if(detalles.size()==0){
				dataRow = sheet.createRow(0);
				crearCeldas(columnas,1);
				generarEncabezadoDetalle();
			}
			for(int j=1;j<=detalles.size();j++){
				FmatfTRptDetFactura registro= detalles.get(j-1);
				if(j==1){
					dataRow = sheet.createRow(j-1);
					crearCeldas(columnas,1);
					generarEncabezadoDetalle();
				}
				dataRow = sheet.createRow(j);
				crearCeldas(columnas,3);
				
				//cuerpo del grid
				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getIdFactura()==null)?"":registro.getIdFactura()+""));
				dataRow.getCell(1).setCellValue(new HSSFRichTextString((registro.getFolioFactura()==null)?"":registro.getFolioFactura()+""));
				
				if(registro.getFechaExigibilidad()==null){
					dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
				}else{
					dataRow.getCell(2).setCellValue(registro.getFechaExigibilidad());
				}
				dataRow.getCell(2).setCellStyle(styleDates);
				
				dataRow.getCell(3).setCellValue(new HSSFRichTextString((registro.getNumeroContrato()==null)?"":registro.getNumeroContrato()+""));
				dataRow.getCell(4).setCellValue(new HSSFRichTextString((registro.getNumeroRecibo()==null)?"":registro.getNumeroRecibo()+""));
				dataRow.getCell(5).setCellValue(new HSSFRichTextString((registro.getConcepto()==null)?"":registro.getConcepto()));
				
				if(registro.getImporte()==null){
					dataRow.getCell(6).setCellValue(new HSSFRichTextString(""));
				}else{
					dataRow.getCell(6).setCellValue(registro.getImporte());
				}
				dataRow.getCell(6).setCellStyle(styleFloatDouble);
				
				if(registro.getImporte()==null){
					dataRow.getCell(7).setCellValue(new HSSFRichTextString(""));
				}else{
					dataRow.getCell(7).setCellValue(registro.getIva());
				}
				dataRow.getCell(7).setCellStyle(styleFloatDouble);
				
				dataRow.getCell(8).setCellValue(new HSSFRichTextString((registro.getNombre()==null)?"":registro.getNombre()));
				
				if(registro.getImporte()==null){
					dataRow.getCell(9).setCellValue(new HSSFRichTextString(""));
				}else{
					dataRow.getCell(9).setCellValue(new HSSFRichTextString((registro.getCobroFactura()==null)?"":registro.getCobroFactura().toString()));
				}
				dataRow.getCell(9).setCellStyle(styleDates);
				
				dataRow.getCell(10).setCellValue(new HSSFRichTextString((registro.getStatus()==null)?"":registro.getStatus()));
				dataRow.getCell(11).setCellValue(new HSSFRichTextString((tipoFactura)==null?"":tipoFactura));
			}
			sheet.autoSizeColumn((short)5);
			sheet.autoSizeColumn((short)8);
			sheet.autoSizeColumn((short)10);
			sheet.autoSizeColumn((short)11);
	}
}
