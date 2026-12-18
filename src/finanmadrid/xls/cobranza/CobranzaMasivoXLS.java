package finanmadrid.xls.cobranza;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.beans.cobranza.CobranzaCargaFormatoErroresBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.xls.GenerarExcel;

public class CobranzaMasivoXLS extends GenerarExcel {

	List<CobranzaCargaFormatoErroresBean> cargaArchivoErroresList;

	public CobranzaMasivoXLS(List<CobranzaCargaFormatoErroresBean> cargaArchivoErroresList) {
		this.cargaArchivoErroresList = cargaArchivoErroresList;
		this.setContCol(2);
		this.setSubirRespons(true);
	}

	private void generarEncabezadoDetalle(){
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		int col = 0;
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Error"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("descripcion del Error"));
	}
	
	
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			int columnas = 2;
			generarEncabezadoDetalle();
			
			if(!cargaArchivoErroresList.isEmpty()){
				int index = 1;	
				
				dataRow = sheet.createRow(index);
				crearCeldas(columnas,2);				
				 for (CobranzaCargaFormatoErroresBean registro : cargaArchivoErroresList) {
					 
								if(registro.getUSUARIO_NO_VALIDO() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString("USUARIO_NO_VALIDO"));
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getUSUARIO_NO_VALIDO()));
									index++;
									dataRow = sheet.createRow(index);
									crearCeldas(columnas,2);
								}				
								if(registro.getFECHA_NO_VALIDO_1() != null){
										dataRow.getCell(0).setCellValue(new HSSFRichTextString("FECHA_NO_VALIDO_1"));
										dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getFECHA_NO_VALIDO_1()));
									index++;
									dataRow = sheet.createRow(index);
									crearCeldas(columnas,2);
								
								}
								if(registro.getFECHA_NO_VALIDO_2() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString("FECHA_NO_VALIDO_2"));
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getFECHA_NO_VALIDO_2()));
								index++;
								dataRow = sheet.createRow(index);
								crearCeldas(columnas,2);
							
							    }									
								if(registro.getOPERACION_NO_VALIDA() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString("OPERACION_NO_VALIDA"));
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getOPERACION_NO_VALIDA()));
								index++;
								dataRow = sheet.createRow(index);
								crearCeldas(columnas,2);
							
							    }		
								if(registro.getCONTRATO_FUERA_PERIODO() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString("CONTRATO_FUERA_PERIODO"));
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO_FUERA_PERIODO()));
								index++;
								dataRow = sheet.createRow(index);
								crearCeldas(columnas,2);
							
							    }	
								if(registro.getFECHA_PROMESA_NO_VALIDO_1() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString("FECHA_PROMESA_NO_VALIDO_1"));
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getFECHA_PROMESA_NO_VALIDO_1()));
								index++;
								dataRow = sheet.createRow(index);
								crearCeldas(columnas,2);
							
							    }	
								if(registro.getFECHA_PROMESA_NO_VALIDO_2() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString("FECHA_PROMESA_NO_VALIDO_2"));
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getFECHA_PROMESA_NO_VALIDO_2()));
								index++;
								dataRow = sheet.createRow(index);
								crearCeldas(columnas,2);
							
							    }	
								if(registro.getFECHA_PROMESA_NO_VALIDO_2() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString("FECHA_PROMESA_NO_VALIDO_2"));
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getFECHA_PROMESA_NO_VALIDO_2()));
								index++;
								dataRow = sheet.createRow(index);
								crearCeldas(columnas,2);
							
							    }	
								if(registro.getFECHA_PROMESA_NO_VALIDO_2() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString("FECHA_PROMESA_NO_VALIDO_2"));
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getFECHA_PROMESA_NO_VALIDO_2()));
								index++;
								dataRow = sheet.createRow(index);
								crearCeldas(columnas,2);
							
							    }									
								if(registro.getPROMESA_ACTIVA() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString("PROMESA_ACTIVA"));
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getPROMESA_ACTIVA()));
								index++;
								dataRow = sheet.createRow(index);
								crearCeldas(columnas,2);
							
							    }	
								if(registro.getPROMESA_ACTIVA_2() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString("PROMESA_ACTIVA_2"));
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getPROMESA_ACTIVA_2()));
								index++;
								dataRow = sheet.createRow(index);
								crearCeldas(columnas,2);
							
							    }	
								if(registro.getCAMPOS_PROMESA_VACIOS() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString("CAMPOS_PROMESA_VACIOS"));
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCAMPOS_PROMESA_VACIOS()));
								index++;
								dataRow = sheet.createRow(index);
								crearCeldas(columnas,2);
							
							    }	
								
								
								
								
					}
				
				
				
				for(int i=0; i<columnas; i++){
					sheet.autoSizeColumn((short) i);
				}
				

			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar formato Excel en CobranzaMasivoXLS.");
		}
	}
	
	
}
