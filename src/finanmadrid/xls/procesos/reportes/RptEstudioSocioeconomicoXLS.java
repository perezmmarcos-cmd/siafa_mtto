package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlEstudioSocioeconomico;
import finanmadrid.xls.GenerarExcel;

public class RptEstudioSocioeconomicoXLS extends GenerarExcel {

	private List<SqlEstudioSocioeconomico> lista;

	public RptEstudioSocioeconomicoXLS(List<SqlEstudioSocioeconomico> lista) {
		super(true, 16);
		this.lista = lista;
	}


	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(), 1);
		int col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("SOLICITUD"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CLIENTE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTUDIO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO"));
		
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("casa_opcion"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("casa_finanmadrid"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("casa_prospecto"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("empleo_opcion"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("empleo_finanmadrid"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("empleo_prospecto"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("observaciones_analisis"));
		
		//dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PAGO CLIENTE"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("OFICINA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ASESOR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ANALISTA"));
		

	}

	
	public void generarGrid() throws FinanMadridException {
		try {
			generarEncabezado();
			if(!lista.isEmpty()) {
				int index = 1;	
				for (SqlEstudioSocioeconomico registro : lista) {						
			
					dataRow = sheet.createRow(index);
					crearCeldas(getContCol());
					int col = 0;
					
					dataRow.getCell(col).setCellStyle(styleDatesCenter);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFecha().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIdProsOper().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNumeroContrato()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNombre()));
					
					dataRow.getCell(col).setCellStyle(styleDatesCenter);
					dataRow.getCell(col++).setCellValue(registro.getEstudio());
					
					dataRow.getCell(col).setCellStyle(styleDatesCenter);
					dataRow.getCell(col++).setCellValue(registro.getTipo());
	
					
//					dataRow.getCell(col).setCellStyle(styleGeneral);
//					if(registro.getCasaOpcion()){
//						
//					}
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getOficina()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getOficina()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getOficina()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getOficina()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getOficina()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getOficina()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getObservacionesAnalisis()));

					
					
					
//					dataRow.getCell(col).setCellStyle(styleGeneral);
//					if(registro.getPagoCliente() != null){
//						dataRow.getCell(col++).setCellValue(new HSSFRichTextString("1".equals(registro.getPagoCliente())?"SI":"NO"));
//					}else{
//						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
//					}
			
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getOficina()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAsesor()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getUsuario()));
	
					
					index++;
				}
			
				for (int i = 0; i < getContCol(); i++) {
					sheet.autoSizeColumn((short) i);
				} 
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar RptCiScoreXLS");
		}

	}

}
