package finanmadrid.xls.cartera;

import hildebrando.framework.util.FechaUtil;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlCarteraDatos;
import finanmadrid.xls.GenerarExcel;

/**
 * 
 * @author RDIAZ  Ene/2014
 * @version 1.0   Clase donde se define el formato del archivo excel
 *                que se va a mostrar al usuario.
 *
 */
public class ReporteCarteraDatosXLS extends GenerarExcel {

	private List<SqlCarteraDatos> carteraDatosList;
	
	public ReporteCarteraDatosXLS(List<SqlCarteraDatos> cartDatosList){
		this.carteraDatosList = cartDatosList;
		this.setContCol(37);
		this.setSubirRespons(true);
	}
	
	private void generarEncabezado(){
		
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		int col = 0;
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO CARTERA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TIPO PERSONA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PROPIETARIO"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA FIRMA"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA ACTIVACION"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA VENCIMIENTO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA VENCIMIENTO_ACT"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("MES ACTIVACION"));		
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("RFC"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TITULAR"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS CONTRATO"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("ESTATUS CARTERA"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PLAZO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TASA IVA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("TASA INTERES ANUAL"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("COMISION APERTURA"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IVA COMISION APERTURA"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPITAL VIGENTE EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPITAL VIGENTE NO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPITAL VENCIDO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CAPITAL VENCIDO NO EXIGIBLE"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INTERES VIGENTE EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INTERES VIGENTE NO EXIGIBLE"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INTERES VENCIDO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("INTERES VENCIDO NO EXIGIBLE"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IVA VIGENTE EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IVA VIGENTE NO EXIGIBLE"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IVA VENCIDO EXIGIBLE"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("IVA VENCIDO NO EXIGIBLE"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CUENTA ORDEN"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CUENTA ORDEN 2"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("PROVISION ESPECIAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FONDO PROVISION"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("FECHA ULTIMO PAGO"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("RECIBOS IMPAGADOS"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("SALDO IMPAGADO"));
		
	}
	
	@Override
	public void generarGrid() throws FinanMadridException {
		
		try{
			int columnas = 37;
			generarEncabezado();
			
			if(!carteraDatosList.isEmpty()){
				int index = 1;
				
				for(SqlCarteraDatos registro: carteraDatosList){
					dataRow = sheet.createRow(index);
					crearCeldas(columnas, 3);
					int col = 0;
					dataRow.getCell(col).setCellStyle(styleDates);
					
					if(registro.getNumContrato() != null){
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getNumContrato()));
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if(registro.getTipoCartera() != null){
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTipoCartera()));
					} else {
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
									
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if(registro.getTipoPersona() != null){
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTipoPersona()));
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if(registro.getPropietario() != null){
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getPropietario()));
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					dataRow.getCell(col).setCellStyle(styleDates);
					if(registro.getFechaFirma() != null){
						dataRow.getCell(col++).setCellValue(registro.getFechaFirma());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					dataRow.getCell(col).setCellStyle(styleDates);
					if(registro.getFechaActivacion() != null){
						dataRow.getCell(col++).setCellValue(registro.getFechaActivacion());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					dataRow.getCell(col).setCellStyle(styleDates);
					if(registro.getFechaVencimiento() != null){
						dataRow.getCell(col++).setCellValue(registro.getFechaVencimiento());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					dataRow.getCell(col).setCellStyle(styleDates);
					if(registro.getFechaVencimientoAct() != null){
						dataRow.getCell(col++).setCellValue(registro.getFechaVencimientoAct());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if(registro.getFechaActivacion() != null){
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(FechaUtil.formateaFechas(registro.getFechaActivacion(), "MM") ));
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}	
										
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if(registro.getRfc() != null){
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getRfc()));
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if(registro.getTitular() != null){
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getTitular()));
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if(registro.getEstatusContrato() != null){
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatusContrato()));
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
											
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if(registro.getEstatusCartera() != null){
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(registro.getEstatusCartera()));
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if (registro.getPlazo() != null){
						dataRow.getCell(col++).setCellValue(registro.getPlazo());	
					} else {
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					
					if(registro.getTasaIVA() != null){
						if(Double.valueOf(0.0).equals(registro.getTasaIVA())){
							dataRow.getCell(col).setCellStyle(styleGeneral);
							dataRow.getCell(col++).setCellValue(new HSSFRichTextString("EXENTO"));
						}else {
							dataRow.getCell(col).setCellStyle(stylePercentDouble);
							dataRow.getCell(col++).setCellValue(registro.getTasaIVA());
						}		
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
										
					dataRow.getCell(col).setCellStyle(stylePercentDouble);
					if(registro.getTasaAnual() != null){
						dataRow.getCell(col++).setCellValue(registro.getTasaAnual());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getComisionApertura() != null){
						dataRow.getCell(col++).setCellValue(registro.getComisionApertura().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getIvaComAper() != null){
						dataRow.getCell(col++).setCellValue(registro.getIvaComAper().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getCapitalVigExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getCapitalVigExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getCapitalVigNoExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getCapitalVigNoExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getCapitalVencExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getCapitalVencExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getCapitalVencNoExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getCapitalVencNoExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getInteresVigExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getInteresVigExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getInteresVigNoExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getInteresVigNoExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getInteresVencExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getInteresVencExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getInteresVencNoExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getInteresVencNoExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getIvaVigExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getIvaVigExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getIvaVigNoExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getIvaVigNoExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getIvaVencExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getIvaVencExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getIvaVencNoExig() != null){
						dataRow.getCell(col++).setCellValue(registro.getIvaVencNoExig().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getCuentaOrden() != null){
						dataRow.getCell(col++).setCellValue(registro.getCuentaOrden().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getCuentaOrden2() != null){
						dataRow.getCell(col++).setCellValue(registro.getCuentaOrden2().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getProvisionEsp() != null){
						dataRow.getCell(col++).setCellValue(registro.getProvisionEsp().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getFondoProv() != null){
						dataRow.getCell(col++).setCellValue(registro.getFondoProv().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					dataRow.getCell(col).setCellStyle(styleDates);
					if(registro.getFechaUltImp() != null){
						dataRow.getCell(col++).setCellValue(registro.getFechaUltImp());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					if(registro.getRecibosImp() != null){
						dataRow.getCell(col++).setCellValue(registro.getRecibosImp().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}
										
					dataRow.getCell(col).setCellStyle(styleFloatDouble);
					if(registro.getSaldoImp() != null){
						dataRow.getCell(col++).setCellValue(registro.getSaldoImp().doubleValue());
					}else{
						dataRow.getCell(col++).setCellValue(new HSSFRichTextString(""));
					}					
					
					index++;
				}
				for(int i=0; i<columnas; i++){
					sheet.autoSizeColumn((short) i);
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar Reporte Cartera de Datos");
		}

	}

}
