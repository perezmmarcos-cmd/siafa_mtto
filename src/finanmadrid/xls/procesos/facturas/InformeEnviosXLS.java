package finanmadrid.xls.procesos.facturas;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.procesos.factura.ReporteEnvioFacturas;
import finanmadrid.xls.GenerarExcel;

public class InformeEnviosXLS extends GenerarExcel {
	private List<ReporteEnvioFacturas> envios;

	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			bodyExcel();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar reporte XLS informe envios");
		}

	}

	private void generarEncabezadoDetalle() {
		dataRow.getCell( 0).setCellValue(new HSSFRichTextString("ID FACTURA"));
		dataRow.getCell( 1).setCellValue(new HSSFRichTextString("CLIENTE"));
		dataRow.getCell( 2).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell( 3).setCellValue(new HSSFRichTextString("FACTURA"));
		dataRow.getCell( 4).setCellValue(new HSSFRichTextString("FECHA DE ENVIO"));
		dataRow.getCell( 5).setCellValue(new HSSFRichTextString("DESCRIPCION"));
	}

	/**
	 * 
	 */
	private void bodyExcel() {

		int columnas = 6;
		sheet.setColumnWidth(0, (short) (4 * 1000));
		sheet.setColumnWidth(2, (short) (4 * 1000));
		sheet.setColumnWidth(3, (short) (4 * 1000));
		sheet.setColumnWidth(4, (short) (4 * 1000));

		if (envios.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
			generarEncabezadoDetalle();
		}
		for (int j = 1; j <= envios.size(); j++) {
			ReporteEnvioFacturas registro = envios.get(j - 1);
			if (j == 1) {
				dataRow = sheet.createRow(j - 1);
				crearCeldas(columnas, 1);
				generarEncabezadoDetalle();
			}
			dataRow = sheet.createRow(j);
			crearCeldas(columnas, 3);

			// cuerpo del grid
			dataRow.getCell( 0).setCellValue(new HSSFRichTextString((registro.getIdFactura() == null) ? "" : registro.getIdFactura() + ""));
			dataRow.getCell( 1).setCellValue(new HSSFRichTextString((registro.getIdFactura() == null) ? "" : registro.getNombre()));
			dataRow.getCell( 2).setCellValue(new HSSFRichTextString((registro.getIdFactura() == null) ? "" : registro.getNumeroContrato()));
			dataRow.getCell( 3).setCellValue(new HSSFRichTextString((registro.getFolioXml() == null) ? "" : registro.getFolioXml() + ""));
			if (registro.getFechaEmision() == null) {
				dataRow.getCell( 4).setCellValue(new HSSFRichTextString(""));
			} else {
				dataRow.getCell( 4).setCellValue(registro.getFechaEmision());
			}
			dataRow.getCell( 4).setCellStyle(styleDates);
			dataRow.getCell( 5).setCellValue(new HSSFRichTextString((registro.getIdFactura() == null) ? "" : registro.getDescripcion()));
		}
		sheet.autoSizeColumn((short) 1);
		sheet.autoSizeColumn((short) 5);
	}

	/**
	 * @return the envios
	 */
	public List<ReporteEnvioFacturas> getEnvios() {
		return envios;
	}

	/**
	 * @param detalles
	 *            the envios to set
	 */
	public void setEnvios(List<ReporteEnvioFacturas> envios) {
		this.envios = envios;
	}
}
