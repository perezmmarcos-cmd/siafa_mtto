package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteEvaluacionCiScore;
import finanmadrid.xls.GenerarExcel;

public class ReporteEvaluacionCiScoreXLS extends GenerarExcel {

	private List<ReporteEvaluacionCiScore> lista;
	private String repetitivo;

	public ReporteEvaluacionCiScoreXLS(List<ReporteEvaluacionCiScore> lista, String repetitivo) {
		super(true, 72);
		this.lista = lista;
		this.repetitivo = repetitivo;
	}


	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(), 1);
		int col = 0;
		
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("SOLICITUD"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TITULAR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("OFICINA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ASESOR FMM"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA ASIGNACION"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IMPORTE FINANCIADO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA_CAPTURA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PRESCRIPTOR"));
		//dataRow.getCell(col++).setCellValue(new HSSFRichTextString("DICTAMEN_FINAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("MARCA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("AÑO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("MODELO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO_VEHICULO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NUEVO_SEMINUEVO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PLAN"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TASA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PROVEEDOR"));
		//dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTADO"));
		//dataRow.getCell(col++).setCellValue(new HSSFRichTextString("LOCALIDAD"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ASESOR_MULTIMARCA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("SUCURSAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("REGION"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("tipo_empleo"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("tipo_empleo_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("arraigo_laboral"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("arraigo_laboral_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("enganche"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("enganche_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("capacidad_pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("capacidad_pago_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("bc_score"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("bc_score_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("estado_domicilio"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("estado_domicilio_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("dictamen_CiScore_Titular"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("puntos_score"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("capacidad_pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("capacidad_pago_puntos"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("credito_arraigo_vivienda"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("credito_arraigo_vivienda_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("credito_arraigo_empleo"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("credito_arraigo_empleo_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("credito_edad"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("credito_edad_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("credito_comportamiento_bc"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("credito_comportamiento_bc_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("scoring_Variables_Credito_Titular"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("dictamen_semaforo_titular"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("aval_credito_capacidad_pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("aval_credito_capacidad_pago_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("aval_credito_arraigo_vivienda"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("aval_credito_arraigo_vivienda_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("aval_credito_arraigo_empleo"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("aval_credito_arraigo_empleo_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("aval_credito_edad"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("aval_credito_edad_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("aval_credito_comportamiento_bc"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("aval_credito_comportamiento_bc_puntos"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("scoring_Variables_Credito_Aval"));
		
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
		
		if("ACTIVO".equals(repetitivo)) {
			dataRow.getCell(col++).setCellValue(new HSSFRichTextString("REPETITIVO"));
			dataRow.getCell(col++).setCellValue(new HSSFRichTextString("BUEN_PERFIL"));
		}else {
			dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
			dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
		}


	}

	
	public void generarGrid() throws FinanMadridException {
		try {
			generarEncabezado();
			if(!lista.isEmpty()) {
				int index = 1;	
				for (ReporteEvaluacionCiScore registro : lista) {						
			
					dataRow = sheet.createRow(index);
					crearCeldas(getContCol());
					int col = 0;
					

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getSolicitud().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTitular().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getOficina()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAsesorFmm()));
					
					dataRow.getCell(col).setCellStyle(styleDatesCenter);
					dataRow.getCell(col++).setCellValue(registro.getFechaAsignacion());
	
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue((registro.getImporteFinanciado()==null?0.0:registro.getImporteFinanciado()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatus().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFechaCaptura().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getPrescriptor()==null?"":registro.getPrescriptor().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getMarca()==null?"":registro.getMarca().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAnio()==null?"":registro.getAnio().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getModelo()==null?"":registro.getModelo().toString()));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTipoVehiculo()==null?"":registro.getTipoVehiculo().toString()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getUso()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTipoPlan()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTasa()));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getProveedor()));
	
//					dataRow.getCell(col).setCellStyle(styleGeneral);
//					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstado_domicilio()));
//	
//					dataRow.getCell(col).setCellStyle(styleGeneral);
//					dataRow.getCell(col++).setCellValue(new HSSFRichTextString("LOCALIDAD"));
	
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getPr()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAsesorFmm()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getSucursalCi()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getRegionalCi()));
					
					
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getTipo_empleo() ==null?"":registro.getTipo_empleo().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getTipo_empleo_puntos()==null?"":registro.getTipo_empleo_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getArraigo_laboral()==null?"":registro.getArraigo_laboral().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getArraigo_laboral_puntos()==null?"":registro.getArraigo_laboral_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getEnganche()==null?"":registro.getEnganche().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getEnganche_puntos()==null?"":registro.getEnganche_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCapacidad_pago()==null?"":registro.getCapacidad_pago().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCapacidad_pago_puntos()==null?"":registro.getCapacidad_pago_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getBc_score()==null?"":registro.getBc_score().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getBc_score_puntos()==null?"":registro.getBc_score_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getEstado_domicilio()==null?"":registro.getEstado_domicilio().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getEstado_domicilio_puntos()==null?"":registro.getEstado_domicilio_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getDictamen_CiScore_Titular()==null?"":registro.getDictamen_CiScore_Titular().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getPuntos_score()==null?"":registro.getPuntos_score().toString())));

					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCapacidad_pago()==null?"":registro.getCapacidad_pago().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCapacidad_pago_puntos()==null?"":registro.getCapacidad_pago_puntos().toString())));

					
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCredito_arraigo_vivienda()==null?"":registro.getCredito_arraigo_vivienda().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCredito_arraigo_vivienda_puntos()==null?"":registro.getCredito_arraigo_vivienda_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCredito_arraigo_empleo()==null?"":registro.getCredito_arraigo_empleo().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCredito_arraigo_empleo_puntos()==null?"":registro.getCredito_arraigo_empleo_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCredito_edad()==null?"":registro.getCredito_edad().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCredito_edad_puntos()==null?"":registro.getCredito_edad_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCredito_comportamiento_bc()==null?"":registro.getCredito_comportamiento_bc().toString())));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getCredito_comportamiento_bc_puntos()==null?"":registro.getCredito_comportamiento_bc_puntos().toString())));

					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getScoring_Variables_Credito_Titular()==null?"":registro.getScoring_Variables_Credito_Titular().toString())));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getDictamen_semaforo_titular()==null?"":registro.getDictamen_semaforo_titular().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getAval_credito_capacidad_pago()==null?"":registro.getAval_credito_capacidad_pago().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getAval_credito_capacidad_pago_puntos()==null?"":registro.getAval_credito_capacidad_pago_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getAval_credito_arraigo_vivienda()==null?"":registro.getAval_credito_arraigo_vivienda().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getAval_credito_arraigo_vivienda_puntos()==null?"":registro.getAval_credito_arraigo_vivienda_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getAval_credito_arraigo_empleo()==null?"":registro.getAval_credito_arraigo_empleo().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getAval_credito_arraigo_empleo_puntos()==null?"":registro.getAval_credito_arraigo_empleo_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getAval_credito_edad()==null?"":registro.getAval_credito_edad().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getAval_credito_edad_puntos()==null?"":registro.getAval_credito_edad_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getAval_credito_comportamiento_bc()==null?"":registro.getAval_credito_comportamiento_bc().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getAval_credito_comportamiento_bc_puntos()==null?"":registro.getAval_credito_comportamiento_bc_puntos().toString())));

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getScoring_Variables_Credito_Aval()==null?"":registro.getScoring_Variables_Credito_Aval().toString())));
					
					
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
					
					if("ACTIVO".equals(repetitivo)) {
					
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getRepetitivo()==null?"NO":"SI")));
						
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getBuenPerfil()==null?"NO":"SI")));
					
					}else {
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getRepetitivo()==null?" ":" ")));
						
						dataRow.getCell(col).setCellStyle(styleGeneral);
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString((registro.getBuenPerfil()==null?" ":" ")));
					}
					
					
					
					index++;
				}
			
				System.out.println("fin...");
				
				for (int i = 0; i < getContCol(); i++) {
					sheet.autoSizeColumn((short) i);
				} 
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ReporteEvaluacionCiScoreXLS");
		}

	}

}
