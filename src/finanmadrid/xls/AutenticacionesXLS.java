package finanmadrid.xls;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.Str;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwAutenticaciones;

/**
 * 
 * Genera un reporte en formato excel de Autentizaciones Buro
 * 
 * @author chora
 * @author amarroqu
 * 
 */
public class AutenticacionesXLS extends GenerarExcel {
	private List<VwAutenticaciones> autenticacionesList;

	public void generarGrid() throws FinanMadridException {
		try {
			bodyExcel();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al generar ReporteBuroXLS");
		}
	}

	private void generarEncabezadoDetalle() {
		dataRow.getCell( 0).setCellValue(new HSSFRichTextString("No."));
		dataRow.getCell( 1).setCellValue(new HSSFRichTextString("No. Solicitud"));
		dataRow.getCell( 2).setCellValue(new HSSFRichTextString("Fecha"));
		dataRow.getCell( 3).setCellValue(new HSSFRichTextString("Hora"));
		dataRow.getCell( 4).setCellValue(new HSSFRichTextString("Nombre (s)"));
		dataRow.getCell( 5).setCellValue(new HSSFRichTextString("Paterno"));
		dataRow.getCell( 6).setCellValue(new HSSFRichTextString("Materno"));
		dataRow.getCell( 7).setCellValue(new HSSFRichTextString("RFC"));
		dataRow.getCell( 8).setCellValue(new HSSFRichTextString("Calle - No."));
		dataRow.getCell( 9).setCellValue(new HSSFRichTextString("Colonia"));
		dataRow.getCell( 10).setCellValue(new HSSFRichTextString("Ciudad"));
		dataRow.getCell( 11).setCellValue(new HSSFRichTextString("Edo."));
		dataRow.getCell( 12).setCellValue(new HSSFRichTextString("Tarjeta Crédito"));
		dataRow.getCell( 13).setCellValue(new HSSFRichTextString("Utimos 4 dígitos"));
		dataRow.getCell( 14).setCellValue(new HSSFRichTextString("Hipotecario"));
		dataRow.getCell( 15).setCellValue(new HSSFRichTextString("Automotriz"));
		dataRow.getCell( 16).setCellValue(new HSSFRichTextString("Autoriza"));
		dataRow.getCell( 17).setCellValue(new HSSFRichTextString("Id Autentica"));
		dataRow.getCell( 18).setCellValue(new HSSFRichTextString("No. Control BC"));
	}

	private void bodyExcel() {

		int columnas = 19;

		if (autenticacionesList.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
			generarEncabezadoDetalle();
		}

		int index = 0;
		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (int j = 1; j <= autenticacionesList.size(); j++) {
			VwAutenticaciones registro = autenticacionesList.get(j - 1);

			index++;
			dataRow = sheet.createRow(index);
			crearCeldas(columnas, 3);

			// cuerpo del grid
			dataRow.getCell( 0).setCellValue(index);
			dataRow.getCell( 1).setCellValue(new HSSFRichTextString((registro.getNumeroSolicitud() == null) ? "" : registro.getNumeroSolicitud().toString()));
			dataRow.getCell( 2).setCellValue(new HSSFRichTextString(registro.getFecha()));
			dataRow.getCell( 3).setCellValue(new HSSFRichTextString((Str.esVacio(registro.getHora())) ? "" : registro.getHora()));
			dataRow.getCell( 3).setCellStyle(styleDates);
			dataRow.getCell( 4).setCellValue(new HSSFRichTextString((registro.getNombre() == null) ? "" : registro.getNombre()));
			dataRow.getCell( 5).setCellValue(new HSSFRichTextString((registro.getPaterno() == null) ? "" : registro.getPaterno()));
			dataRow.getCell( 6).setCellValue(new HSSFRichTextString((registro.getMaterno() == null) ? "" : registro.getMaterno()));
			dataRow.getCell( 7).setCellValue(new HSSFRichTextString((registro.getRfc() == null) ? "" : registro.getRfc()));
			dataRow.getCell( 8).setCellValue(new HSSFRichTextString((registro.getCalle() == null) ? "" : registro.getCalle()));
			dataRow.getCell( 9).setCellValue(new HSSFRichTextString((registro.getColonia() == null) ? "" : registro.getColonia()));
			dataRow.getCell( 10).setCellValue(new HSSFRichTextString((registro.getCiudad() == null) ? "" : registro.getCiudad()));

			dataRow.getCell( 11).setCellValue(new HSSFRichTextString((registro.getEstado() == null) ? "" : registro.getEstado()));
			dataRow.getCell( 12).setCellValue(new HSSFRichTextString((Str.esVacio(registro.getTarjeta())) ? "" : registro.getTarjeta()));
			dataRow.getCell( 13).setCellValue(new HSSFRichTextString((Str.esVacio(registro.getDigitos())) ? "" : registro.getDigitos()));
			dataRow.getCell( 14).setCellValue(new HSSFRichTextString((registro.getHipotecario() == null) ? "" : registro.getHipotecario()));
			dataRow.getCell( 15).setCellValue(new HSSFRichTextString((registro.getAutomotriz() == null) ? "" : registro.getAutomotriz()));
			dataRow.getCell( 16).setCellValue(new HSSFRichTextString((registro.getAutoriza() == null) ? "" : registro.getAutoriza()));
			dataRow.getCell( 17).setCellValue(new HSSFRichTextString((registro.getAutentica() == null) ? "" : registro.getAutentica()));
			dataRow.getCell( 18).setCellValue(new HSSFRichTextString((registro.getNumControlBc() == null) ? "" : registro.getNumControlBc()));
		}
		sheet.autoSizeColumn((short) 0);
		sheet.autoSizeColumn((short) 1);
		sheet.autoSizeColumn((short) 2);
		sheet.autoSizeColumn((short) 3);
		sheet.autoSizeColumn((short) 4);
		sheet.autoSizeColumn((short) 5);
		sheet.autoSizeColumn((short) 6);
		sheet.autoSizeColumn((short) 7);
		sheet.autoSizeColumn((short) 8);
		sheet.autoSizeColumn((short) 9);
		sheet.autoSizeColumn((short) 10);
		sheet.autoSizeColumn((short) 11);
		sheet.autoSizeColumn((short) 12);
		sheet.autoSizeColumn((short) 13);
		sheet.autoSizeColumn((short) 14);
		sheet.autoSizeColumn((short) 15);
		sheet.autoSizeColumn((short) 16);
		sheet.autoSizeColumn((short) 17);
		sheet.autoSizeColumn((short) 18);

	}

	public void setAutenticacionesList(List<VwAutenticaciones> autenticacionesList) {
		this.autenticacionesList = autenticacionesList;
	}

}
