package finanmadrid.xls.procesos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportesCIBanco.ClientesBIBM;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReservasBIBM;
import finanmadrid.xls.GenerarExcel;

public class ReporteReservasCNRXLS extends GenerarExcel {
	private List <ReservasBIBM> list;
	
	public ReporteReservasCNRXLS(List <ReservasBIBM> list,boolean subirRespons, int contCol){
		super(subirRespons, contCol);
		this.list = list;
	}
	
	private void generarEncabezadoDetalle(){
		dataRow.getCell((int)0).setCellValue(new HSSFRichTextString("FOLIO"));
		dataRow.getCell((int)1).setCellValue(new HSSFRichTextString("TIPO_GARANTIA"));
		dataRow.getCell((int)2).setCellValue(new HSSFRichTextString("TIPO_GARANTIA_REAL"));
		dataRow.getCell((int)3).setCellValue(new HSSFRichTextString("IMPORTE_GARANTIA"));
		dataRow.getCell((int)4).setCellValue(new HSSFRichTextString("PI_ACREDITADO"));
		dataRow.getCell((int)5).setCellValue(new HSSFRichTextString("PI_GARANTE"));
		dataRow.getCell((int)6).setCellValue(new HSSFRichTextString("SP_CUBIERTO"));
		dataRow.getCell((int)7).setCellValue(new HSSFRichTextString("SP_GARANTE"));
		dataRow.getCell((int)8).setCellValue(new HSSFRichTextString("SP_AJUSTADA"));
		dataRow.getCell((int)9).setCellValue(new HSSFRichTextString("FACTOR_AJUSTE_GR"));
		dataRow.getCell((int)10).setCellValue(new HSSFRichTextString("FACTOR_AJUSTE_MD"));
		dataRow.getCell((int)11).setCellValue(new HSSFRichTextString("PORCENTAJE_COBERTURA"));
		dataRow.getCell((int)12).setCellValue(new HSSFRichTextString("EI"));
		dataRow.getCell((int)13).setCellValue(new HSSFRichTextString("EI_AJUSTADA"));
		dataRow.getCell((int)14).setCellValue(new HSSFRichTextString("RESERVAS_CONSTITUIR"));
		dataRow.getCell((int)15).setCellValue(new HSSFRichTextString("RESREVAS_TOTALES_CONSTITUIR"));
		dataRow.getCell((int)16).setCellValue(new HSSFRichTextString("RUGM"));
		dataRow.getCell((int)17).setCellValue(new HSSFRichTextString("CLAVE_GARANTE"));
		dataRow.getCell((int)18).setCellValue(new HSSFRichTextString("ID_PORTAFOLIO"));
		
	}
	
	@Override
	public void generarGrid() throws FinanMadridException{
		int index=0;
		int columnas=19;
		
		if (list.size() == 0) {
			dataRow = sheet.createRow(0);
			crearCeldas(columnas, 1);
		}

		dataRow = sheet.createRow(index);
		crearCeldas(columnas, 1);
		generarEncabezadoDetalle();
		for (ReservasBIBM registro : list) {
				index++;
				dataRow = sheet.createRow(index);
				crearCeldas(columnas, 3);
				
				dataRow.getCell((int)0).setCellStyle(style19);
				dataRow.getCell((int)0).setCellValue(new HSSFRichTextString((registro.getId().getFolio()==null)?"":registro.getId().getFolio()+""));

				dataRow.getCell((int)1).setCellStyle(style19);
				dataRow.getCell((int)1).setCellValue(new HSSFRichTextString((registro.getId().getTipoGarantia()==null)?"":registro.getId().getTipoGarantia()+""));

				dataRow.getCell((int)2).setCellStyle(style19);
				dataRow.getCell((int)2).setCellValue(new HSSFRichTextString((registro.getTipoGarantiaReal()==null)?"":registro.getTipoGarantiaReal()+""));
				
				dataRow.getCell((int)3).setCellStyle(style19);
				dataRow.getCell((int)3).setCellValue(new HSSFRichTextString((registro.getImporteGarantia()==null)?"":registro.getImporteGarantia()+""));

				dataRow.getCell((int)4).setCellStyle(style19);
				dataRow.getCell((int)4).setCellValue(new HSSFRichTextString((registro.getPiAcreditado()==null)?"":registro.getPiAcreditado()+""));

				dataRow.getCell((int)5).setCellStyle(style19);
				dataRow.getCell((int)5).setCellValue(new HSSFRichTextString((registro.getPiGarante()==null)?"":registro.getPiGarante()+""));

				dataRow.getCell((int)6).setCellStyle(style19);
				dataRow.getCell((int)6).setCellValue(new HSSFRichTextString((registro.getSpCubierto()==null)?"":registro.getSpCubierto()+""));

				dataRow.getCell((int)7).setCellStyle(style19);
				dataRow.getCell((int)7).setCellValue(new HSSFRichTextString((registro.getSpGarante()==null)?"":registro.getSpGarante()+""));

				dataRow.getCell((int)8).setCellStyle(style19);
				dataRow.getCell((int)8).setCellValue(new HSSFRichTextString((registro.getSpAjustada()==null)?"":registro.getSpAjustada()+""));
				
				dataRow.getCell((int)9).setCellStyle(style19);
				dataRow.getCell((int)9).setCellValue(new HSSFRichTextString((registro.getFactorAjusteGr()==null)?"":registro.getFactorAjusteGr()+""));

				dataRow.getCell((int)10).setCellStyle(style19);
				dataRow.getCell((int)10).setCellValue(new HSSFRichTextString((registro.getFactorAjusteMd()==null)?"":registro.getFactorAjusteMd()+""));

				dataRow.getCell((int)11).setCellStyle(style19);
				dataRow.getCell((int)11).setCellValue(new HSSFRichTextString((registro.getPorcentajeCobertura()==null)?"":registro.getPorcentajeCobertura()+""));
				
				dataRow.getCell((int)12).setCellStyle(style19);
				dataRow.getCell((int)12).setCellValue(new HSSFRichTextString((registro.getEi()==null)?"":registro.getEi()+""));

				dataRow.getCell((int)13).setCellStyle(style19);
				dataRow.getCell((int)13).setCellValue(new HSSFRichTextString((registro.getEiAjustada()==null)?"":registro.getEiAjustada()+""));

				dataRow.getCell((int)14).setCellStyle(style19);
				dataRow.getCell((int)14).setCellValue(new HSSFRichTextString((registro.getReservasConstituir()==null)?"":registro.getReservasConstituir()+""));
				
				dataRow.getCell((int)15).setCellStyle(style19);
				dataRow.getCell((int)15).setCellValue(new HSSFRichTextString((registro.getReservasTotalesConstituir()==null)?"":registro.getReservasTotalesConstituir()+""));

				dataRow.getCell((int)16).setCellStyle(style19);
				dataRow.getCell((int)16).setCellValue(new HSSFRichTextString((registro.getRugm()==null)?"":registro.getRugm()+""));

				dataRow.getCell((int)17).setCellStyle(style19);
				dataRow.getCell((int)17).setCellValue(new HSSFRichTextString((registro.getClaveGarante()==null)?"":registro.getClaveGarante()+""));

				dataRow.getCell((int)18).setCellStyle(style19);
				dataRow.getCell((int)18).setCellValue(new HSSFRichTextString((registro.getIdPortafolio()==null)?"":registro.getIdPortafolio()+""));

				
			}
					
			sheet.autoSizeColumn((int)0);
			sheet.autoSizeColumn((int)1);
			sheet.autoSizeColumn((int)2);
			sheet.autoSizeColumn((int)3);
			sheet.autoSizeColumn((int)4);
			sheet.autoSizeColumn((int)5);
			sheet.autoSizeColumn((int)6);
			sheet.autoSizeColumn((int)7);
			sheet.autoSizeColumn((int)8);
			sheet.autoSizeColumn((int)9);
			sheet.autoSizeColumn((int)10);
			sheet.autoSizeColumn((int)11);
			sheet.autoSizeColumn((int)12);
			sheet.autoSizeColumn((int)13);
			sheet.autoSizeColumn((int)14);
			sheet.autoSizeColumn((int)15);
			sheet.autoSizeColumn((int)16);
			sheet.autoSizeColumn((int)17);
			sheet.autoSizeColumn((int)18);
			
		}
	
}
