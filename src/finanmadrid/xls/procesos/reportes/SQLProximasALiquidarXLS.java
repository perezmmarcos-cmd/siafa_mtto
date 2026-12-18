package finanmadrid.xls.procesos.reportes;

import hildebrando.framework.util.FechaUtil;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.SQLProximasLiquidaciones;
import finanmadrid.xls.GenerarExcel;

public class SQLProximasALiquidarXLS extends GenerarExcel{

	private List<SQLProximasLiquidaciones> detalles;
		
		
		public SQLProximasALiquidarXLS(List<SQLProximasLiquidaciones> detalles){
			super(true, 25);
			this.detalles=detalles;
		}

		public void generarGrid() throws FinanMadridException {
			try {
				bodyExcel();
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("Error al generar XLS proximas a liquidar.");
			}

		}
		
		private void generarEncabezadoDetalle(){
			dataRow.getCell(0).setCellValue(new HSSFRichTextString("PLAN"));
			dataRow.getCell(1).setCellValue(new HSSFRichTextString("CLAVE AGENTE"));
			dataRow.getCell(2).setCellValue(new HSSFRichTextString("RFC"));
			dataRow.getCell(3).setCellValue(new HSSFRichTextString("NOMBRE CLIENTE"));
			dataRow.getCell(4).setCellValue(new HSSFRichTextString("APELLIDOS CLIENTE"));
		    dataRow.getCell(5).setCellValue(new HSSFRichTextString("TELEFONO CONTACTO"));
			dataRow.getCell(6).setCellValue(new HSSFRichTextString("CALLE"));
			dataRow.getCell(7).setCellValue(new HSSFRichTextString("COLONIA"));
			dataRow.getCell(8).setCellValue(new HSSFRichTextString("DELEGACION"));
			dataRow.getCell(9).setCellValue(new HSSFRichTextString("ESTADO"));
			dataRow.getCell(10).setCellValue(new HSSFRichTextString("PAQUETE EMITIDO"));
			dataRow.getCell(11).setCellValue(new HSSFRichTextString("NUMERO DE SERIE"));
			dataRow.getCell(12).setCellValue(new HSSFRichTextString("CLAVE TEPEYAC"));
			dataRow.getCell(13).setCellValue(new HSSFRichTextString("MARCA"));
			dataRow.getCell(14).setCellValue(new HSSFRichTextString("MODELO"));
			dataRow.getCell(15).setCellValue(new HSSFRichTextString("AÑO"));
			dataRow.getCell(16).setCellValue(new HSSFRichTextString("CLAVE MAPFRE"));
			dataRow.getCell(17).setCellValue(new HSSFRichTextString("FECHA INICIO DE CREDITO "));
			dataRow.getCell(18).setCellValue(new HSSFRichTextString("FECHA LIQUIDACION "));
			dataRow.getCell(19).setCellValue(new HSSFRichTextString("NUMERO CONTRATO"));
			dataRow.getCell(20).setCellValue(new HSSFRichTextString("NOMBRE PROVEDOR "));
			dataRow.getCell(21).setCellValue(new HSSFRichTextString("CONTACTO PROVEDOR "));
			dataRow.getCell(22).setCellValue(new HSSFRichTextString("NOMBRE PRESCRIPTOR"));
			dataRow.getCell(23).setCellValue(new HSSFRichTextString("INCIDENCIAS"));
			dataRow.getCell(24).setCellValue(new HSSFRichTextString("STATUS"));


		}
		/**
		 * 
		 */
		private void bodyExcel(){
			
			int columnas=25;

			try{
					dataRow = sheet.createRow(0);
					crearCeldas(columnas,1);
					generarEncabezadoDetalle();
				for(int j=1;j<=detalles.size();j++){
					SQLProximasLiquidaciones registro= detalles.get(j-1);
					dataRow = sheet.createRow(j);
					crearCeldas(columnas,3);
//					HSSFCell cellTemp;				
					//cuerpo del grid
					dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getPlan()));
					
					if(registro.getClaveAgente()!=null){
						dataRow.getCell(1).setCellValue(registro.getClaveAgente());
					}
					dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getRfc()));
					dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getNombreCliente()));
					dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getApellidosCliente()));
				    dataRow.getCell(5).setCellValue(new HSSFRichTextString((registro.getTelefonoContacto()==null)?"":registro.getTelefonoContacto()+""));              

					dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getCalle()));
					dataRow.getCell(7).setCellValue(new HSSFRichTextString(registro.getColonia()));
					dataRow.getCell(8).setCellValue(new HSSFRichTextString(registro.getDelegacionMunicipioAsegurado()));
					dataRow.getCell(9).setCellValue(new HSSFRichTextString(registro.getEstado()));					
					dataRow.getCell(10).setCellValue(new HSSFRichTextString(registro.getPaqueteEmitido()));
					if(registro.getNumeroSerie()!=null){
						dataRow.getCell(11).setCellValue(new HSSFRichTextString(registro.getNumeroSerie()));
					}
					if(registro.getClaveTepeyac()!=null){
						dataRow.getCell(12).setCellValue(new HSSFRichTextString(registro.getClaveTepeyac()+""));
					}
					dataRow.getCell(13).setCellValue(new HSSFRichTextString(registro.getMarca()));
					dataRow.getCell(14).setCellValue(new HSSFRichTextString(registro.getModelo()));
					dataRow.getCell(15).setCellValue(new HSSFRichTextString(registro.getAnio()+""));
					dataRow.getCell(16).setCellValue(new HSSFRichTextString((registro.getClaveModelo()+""==null)?"":registro.getClaveModelo()+""));  
					dataRow.getCell(17).setCellValue(new HSSFRichTextString(FechaUtil.getFechaFormateada(registro.getFechaInicioCredito(),"dd/MM/yyyy")));
					dataRow.getCell(18).setCellValue(new HSSFRichTextString(FechaUtil.getFechaFormateada(registro.getFechaLiquidacion(),"dd/MM/yyyy")));
					dataRow.getCell(19).setCellValue(new HSSFRichTextString(registro.getNumeroContrato()));
					dataRow.getCell(20).setCellValue(new HSSFRichTextString(registro.getNombreProveedor()));
					dataRow.getCell(21).setCellValue(new HSSFRichTextString(registro.getContactoProveedor()));
					dataRow.getCell(22).setCellValue(new HSSFRichTextString(registro.getNombrePrescriptor()));
					dataRow.getCell(23).setCellValue(registro.getIncidencias());
					dataRow.getCell(23).setCellStyle(styleIntegers);
					dataRow.getCell(24).setCellValue(new HSSFRichTextString(registro.getEstatus()));			

				}
				
			}
			catch(Exception e){
				e.printStackTrace();
			}
		}
	}

