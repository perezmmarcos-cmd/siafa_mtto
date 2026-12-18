package finanmadrid.xls.procesos.reportes;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlRptAnalisisCartera;
import finanmadrid.xls.GenerarExcel;

public class RptAnalisisCarteraXLS extends GenerarExcel {

	private List<SqlRptAnalisisCartera> lista;

	public RptAnalisisCarteraXLS(List<SqlRptAnalisisCartera> lista) {
		super(true, 76);
		this.lista = lista;
	}


	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(), 1);
		int col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("OFICINA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("AESOR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("SOLICITUD"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA_CAPTURA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA_ACTIVACION"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PERSONALIDAD_JURIDICA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NOMBRE_TITULAR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("RFC"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("GENERO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTADO_CIVIL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("EDAD"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("RFC"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("GENERO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTADO_CIVIL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("EDAD"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("RFC_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IDENTIFICACION_TITULAR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IDENTIFICACION_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO_DOMICILIO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ARRAIGO_ANIOS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ARRAIGO_MESES"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CIUDAD"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTADO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ARRAIGO_LABORAL_ANIOS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ARRAIGO_LABORAL_MESES"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PUESTO_TITULAR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO_CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NOMBRE_EMPRESA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ARRAIGO_EMPLEO_ANIOS_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ARRAIGO_EMPLEO_MESES_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTADO_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CIUDAD_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INGRESO_FIJO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INGRESO_BIEN_RAIZ"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INGRESO_OTRO_CONCEPTO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INGRESO_BIEN_RAIZ_CONCEPTO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TOTAL_INGRESOS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPACIDAD_PAGO_TITULAR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PUESTO_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INGRESO_FIJO_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INGRESO_BIEN_RAIZ_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INGRESO_OTRO_CONCEPTO_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INGRESO_BIEN_RAIZ_CONCEPTO_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TOTAL_INGRESOS_AVAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INGRESOS_MANCOMUNADOS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("MARCA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("MODELO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("USADO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NOMBRE_PROVEEDOR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("VALOR_VEHICULO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("MONTO_FINANCIADO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PORCENTAJE_ENGANCHE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("MENSUALIDAD"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TARIFA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TASA_BASE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PLAZO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("LOCALIZADOR"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Uso_de_la_Unidad"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("BC_Score_menor_612"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Cap_de_Pago_menor_2_5"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Ant_Empleo_menor_1_AÑO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Ant_Domicilio_menor_1_AÑO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Accesorios_menor_20"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Historial_Crediticio"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("dictamen_titular_inicial"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("dictamen_aval_inicial"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("dictamen_titular_final"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("dictamen_aval_final"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("dictamen_operacion"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("numero_contrato"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("estatus_credito"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("cartera_actual"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("usuario"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("firma_facultada"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("nombre_funcionario"));
		
		
		

	}

	
	public void generarGrid() throws FinanMadridException {
		try {
			generarEncabezado();
			if(!lista.isEmpty()) {
				int index = 1;	
				for (SqlRptAnalisisCartera registro : lista) {						
			
					dataRow = sheet.createRow(index);
					crearCeldas(getContCol());
					int col = 0;
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getOficina()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAsesor()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatus()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getSolicitud().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFecha_captura().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFecha_activacion().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getPERSONALIDAD_JURIDICA().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNombre_titular().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getRfc().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getGenero().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstado_civil().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEdad().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getRFC_AVAL().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIdentificacion_titular()).toString());

					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIdentificacion_aval().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getPuesto_titular().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTipo_contrato().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNombre_empresa().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getArraigo_empleo_anios_aval().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getArraigo_empleo_meses_aval().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstado_aval().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getCiudad_aval().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIngreso_fijo().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIngreso_bien_raiz().toString()));
					
//					dataRow.getCell(col).setCellStyle(styleGeneral);
//					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIngreso_otro_concepto().toString()));
//					
//					dataRow.getCell(col).setCellStyle(styleGeneral);
//					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIngreso_bien_raiz_concepto().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTotal_ingresos().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getCAPACIDAD_PAGO_TITULAR().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getPuesto_aval().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIngreso_fijo_aval().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIngreso_bien_raiz_aval().toString()));
//					
//					dataRow.getCell(col).setCellStyle(styleGeneral);
//					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIngreso_otro_concepto_aval().toString()));
//					
//					dataRow.getCell(col).setCellStyle(styleGeneral);
//					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIngreso_bien_raiz_concepto_aval().toString()));
//					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTotal_ingresos_aval().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getCAPACIDAD_PAGO_AVAL().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getIngresos_mancomunados().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getMarca().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getModelo().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getUsado().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNombre_proveedor().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getValor_vehiculo().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getMonto().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getPorcentaje_enganche().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getMensualidad().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTarifa().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTASA_BASE().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getPlazo().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getLocalizador().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getUso_de_la_Unidad().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getBC_Score_menor_612().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getCap_de_Pago_menor_2_5().toString()));
					
//					dataRow.getCell(col).setCellStyle(styleGeneral);
//					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAnt_Empleo_menor_1_AÑO().toString()));
//					
//					dataRow.getCell(col).setCellStyle(styleGeneral);
//					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAnt_Domicilio_menor_1_AÑO().toString()));
//					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getAccesorios_menor_20().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getHistorial_Crediticio()).toString());
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getDictamen_titular_inicial().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getDictamen_aval_inicial().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getDictamen_titular_final().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getDictamen_aval_final().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getDictamen_operacion().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNumero_contrato().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatus_credito().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getCartera_actual().toString()));
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getUsuario().toString()));
					
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getFirma_facultada().toString()));
					
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNombre_funcionario().toString()));
					
					
					
					index++;
				}
			
				for (int i = 0; i < getContCol(); i++) {
					sheet.autoSizeColumn((short) i);
				} 
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte XLS ReporteSerieVehiculoCreditoXLS");
		}

	}

}
