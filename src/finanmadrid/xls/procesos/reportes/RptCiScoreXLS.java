package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlRptCiScore;
import finanmadrid.xls.GenerarExcel;

public class RptCiScoreXLS extends GenerarExcel {

	private List<SqlRptCiScore> lista;

	public RptCiScoreXLS(List<SqlRptCiScore> lista) {
		super(true, 32);
		this.lista = lista;
	}


	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(), 1);
		int col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("SOLICITUD"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA FIRMA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA ACTIVACION"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("MONTO DE ENGANCHE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("% DE ENGANCHE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ARRAIGO LABORAL ANIOS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ARRAIGO LABORAL MESES"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPACIDAD DE PAGO OPERACION"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPACIDAD DE PAGO TITULAR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPACIDAD DE PAGO AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("BCSCORE TITULAR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("BCSCORE AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTADO DOMICILIO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO EMPLEO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("OFICINA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("BUCKET"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ASESOR"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("MAL_HISTORIAL_DE_CREDITO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("DOCUMENTACION_INCONGRUENTE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTUDIO_NEGATIVO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("VERIFICACION_DE_DATOS_NEGATIVO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("SIN_CAPACIDAD_DE_PAGO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("USO_DE_VEHICULO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ARRAIGO_MENOR_A_POLITICAS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FUERA_DE_POLITICAS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ALTO_RIESGO_EXCESO_DE_CONSULTAS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ALTO_RIESGO_ALTO_PORCENTAJE_DE_UTILIZAION_EN_CUENTAS_REVOLVENTES"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ALTO_RIESGO_DIFERENTES_DOMICILIOS_Y_ACTIVIDADES_EN_BC"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ALTO_RIESGO_MULTIPLES_CUENTAS_DE_RECIENTE_APERTURA"));
		
		
		

	}

	
	public void generarGrid() throws FinanMadridException {
		try {
			generarEncabezado();
			if(!lista.isEmpty()) {
				int index = 1;	
				for (SqlRptCiScore registro : lista) {						
			
					dataRow = sheet.createRow(index);
					crearCeldas(getContCol());
					int col = 0;
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNumero_contrato()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getSolicitud().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFecha_firma()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFecha_activacion()));
					
					dataRow.getCell(col).setCellStyle(styleDatesCenter);
					dataRow.getCell(col++).setCellValue(registro.getMonto_engache());
	
					
					dataRow.getCell(col).setCellStyle(styleDatesCenter);
					dataRow.getCell(col++).setCellValue(registro.getPorcentaje_enganche());
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getArraigo_laboral_anios().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getArraigo_laboreal_meses().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getCAPACIDAD_PAGO_OPERACION()==null?"":registro.getCAPACIDAD_PAGO_OPERACION().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getCAPACIDAD_PAGO_TITULAR()==null?"":registro.getCAPACIDAD_PAGO_TITULAR().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getCAPACIDAD_PAGO_AVAL()==null?"":registro.getCAPACIDAD_PAGO_AVAL().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getBC_SCORE_TITULAR()==null?"":registro.getBC_SCORE_TITULAR().toString()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getBC_SCORE_AVAL()==null?"":registro.getBC_SCORE_AVAL().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstado()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTipo_empleo()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAVALES()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getOficina()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getBUCKET_ACTUAL()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatus()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAsesor()));
					

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getMalHistorialDeCredito()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getDocumentacionIncongruente()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstudioNegativo()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getVerificacionDeDatos()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getSinCapacidad()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getUsoDeVehiculo()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getArraigoMenor()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFueraDePoliticas()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAltoRiesgoExceso()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAltoRiesgoAltoporcentaje()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAltoRiesgoDiferentesDomicilios()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAltoRiesgoMultiplesCuentas()));
					
					
					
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
