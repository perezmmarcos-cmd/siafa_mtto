package finanmadrid.xls.credito;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.comun.dominio.decora.ImpaRptDeco;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwImpagadosAgr;
import finanmadrid.xls.GenerarExcel;

/**
 * 
 * @author amarroqu
 * 
 */
public class ImpagadosXLS extends GenerarExcel {

	private List<VwImpagadosAgr> impagadosList;

	public ImpagadosXLS(List<VwImpagadosAgr> impagadosList) {
		this.impagadosList = impagadosList;
		this.setContCol(32);
		this.setSubirRespons(true);
	}

	private void generarEncabezado() {
		dataRow = sheet.createRow(0);
//		crearCeldas(1,1);
//		dataRow.getCell(0).setCellValue(new HSSFRichTextString("INSOLVENCIAS"));
		
		crearCeldas(getContCol(),1);
		int col = 0;
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Operacion"));		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Contrato"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Estatus"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Descripcion"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Fecha Firma"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Cliente"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Calle"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Colonia"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("C.P."));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Poblacion"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Estado"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Telefono 1"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Telefono 2"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Recibo"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Fecha Exigibilidad"));
		
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Adeudo"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Interes Moratorio"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Iva Moratorios"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Total"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Conductor"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Prescriptor"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Tel. Prescriptor 1"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Tel. Prescriptor 2"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Datos Prescriptor"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Año"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Marca"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Modelo"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Forma Pago"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Referencia Unica"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Solicitud"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Cartera"));
		
	}

	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			generarEncabezado();
			if(!impagadosList.isEmpty()){
				int index = 1;								
				for (VwImpagadosAgr via : impagadosList) {
					dataRow = sheet.createRow(index);
					crearCeldas(getContCol(),3);
					int col = 0;
					
					dataRow.getCell(col).setCellStyle(styleGeneral);
					dataRow.getCell(col++).setCellValue(via.getId().getIdOper());

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getNumeroContrato(via)));
					
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(via.getStatus());
					
					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getDescripcion(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getFechaFirm(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getCliente(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getCalle(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getColonia(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getCodig(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getPoblacion(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getEstado(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getTelefono1(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getTelefono2(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(via.getId().getRecibo()));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getFechaExigibili(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getAdeudo(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getInteresMoratorio(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getIvaMoratorios(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getTotal(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getConductor(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getPrescriptor(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getTelPrescriptor1(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getTelPrescriptor2(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getDatosPrescriptor(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(ImpaRptDeco.getAnio(via));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getMarca(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getModelo(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getFormaPago(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getReferenciaUni(via)));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(ImpaRptDeco.getIdProsOper(via));					

					dataRow.getCell(col).setCellStyle(styleGeneral2);
					dataRow.getCell(col++).setCellValue(new HSSFRichTextString(ImpaRptDeco.getCartera(via)));					

					index++;
				}
				for (int i = 0; i < getContCol(); i++) {				
					sheet.autoSizeColumn((short) i);
				} 
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de insolvencias");
		}
	}

}
