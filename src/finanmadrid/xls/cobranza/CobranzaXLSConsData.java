package finanmadrid.xls.cobranza;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.decora.CobranzaDeco;
import finanmadrid.persistencia.pojo.SqlCobranzaResumeData;

public class CobranzaXLSConsData {
	public  int tableCarte(HSSFSheet sheet, HSSFWorkbook wb, List<SqlCobranzaResumeData> stsc, int iRow) {
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();
		font.setFontHeightInPoints((short) 9);
		font.setFontName("Arial");
		style.setBorderBottom(HSSFCellStyle.BORDER_NONE);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_NONE);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setBorderRight(HSSFCellStyle.BORDER_NONE);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setBorderTop(HSSFCellStyle.BORDER_NONE);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setFont(font);
		HSSFRow row = null;
		HSSFCell cell = null;
		for(SqlCobranzaResumeData stc : stsc){
			if(stc == null)
				continue;			
			row = sheet.createRow(iRow);
			cell = row.createCell( 0);						
			cell.setCellValue(new HSSFRichTextString(stc.getDetalleCartera().getId().getOperaciones().getNumeroContrato()));
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString(Decora.getFullName(stc.getVwClientesProspecto())));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue(CobranzaDeco.getAdeudo(stc));			
			cell.setCellStyle(style);
			cell = row.createCell( 3);
			cell.setCellValue(CobranzaDeco.getMoratorios(stc));
			cell.setCellStyle(style);				
			cell = row.createCell( 4);
			cell.setCellValue(CobranzaDeco.getCobrado(stc));
			cell.setCellStyle(style);					
			cell = row.createCell( 5);
			cell.setCellValue(CobranzaDeco.getDiferencia(stc));
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getFechaCobro(stc)));
			cell.setCellStyle(style);
			cell = row.createCell(7);
			cell.setCellValue(new HSSFRichTextString(stc.getEmpresasCartera().getNombre()));
			cell.setCellStyle(style);				
			cell = row.createCell( 8);//////////cobrador
			cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getCobrador(stc)));
			cell.setCellStyle(style);					
			
			cell = row.createCell( 9);
			cell.setCellValue(new HSSFRichTextString(stc.getDomicilios().getCalle()));
			cell.setCellStyle(style);
			cell = row.createCell( 10);
			cell.setCellValue(new HSSFRichTextString(stc.getDomicilios().getColonia()));
			cell.setCellStyle(style);
			cell = row.createCell( 11);
			if(stc.getDomicilios()!=null&&stc.getDomicilios().getCp()!=null){
				cell.setCellValue(new HSSFRichTextString(stc.getDomicilios().getCp()));
			}				
			cell.setCellStyle(style);
			cell = row.createCell( 12);
			if(stc.getDomicilios()!=null&&stc.getDomicilios().getCatCiudades()!=null){
				cell.setCellValue(new HSSFRichTextString(stc.getDomicilios().getCatCiudades().getDescripcion()));
			}
			cell.setCellStyle(style);
			cell = row.createCell( 13);
			if(stc.getDomicilios()!=null&&stc.getDomicilios().getCatEstados()!=null){					
				cell.setCellValue(new HSSFRichTextString(stc.getDomicilios().getCatEstados().getDescripcion()));
			}
			cell.setCellStyle(style);
			cell = row.createCell( 14);
			if(stc.getTelefono1()!=null){
				String lada=stc.getTelefono1().getLada()==null?"":stc.getTelefono1().getLada()+"-";
				cell.setCellValue(new HSSFRichTextString(lada+ stc.getTelefono1().getTelefono()));
			}
			cell.setCellStyle(style);
			cell = row.createCell( 15);
			if(stc.getTelefono2()!=null&&stc.getTelefono2().getTelefono()!=null){
				String lada=stc.getTelefono2().getLada()==null?"":stc.getTelefono1().getLada()+"-";
				cell.setCellValue(new HSSFRichTextString(lada+stc.getTelefono2().getTelefono()));
			}
			cell.setCellStyle(style);
			cell = row.createCell( 16);
			if(stc.getVehiculos()!=null&&stc.getVehiculos().getCatModelos()!=null){
				cell.setCellValue(stc.getVehiculos().getCatModelos().getId().getAnio());
			}	
			cell.setCellStyle(style);
			cell = row.createCell( 17);
			if(stc.getVehiculos()!=null&&stc.getVehiculos().getCatModelos()!=null){
				cell.setCellValue(new HSSFRichTextString(stc.getVehiculos().getCatModelos().getId().getCatMarcas().getDescripcion()));
			}
			cell.setCellStyle(style);				
			cell = row.createCell( 18);
			if(stc.getVehiculos()!=null&&stc.getVehiculos().getCatModelos()!=null){
				cell.setCellValue(new HSSFRichTextString(stc.getVehiculos().getCatModelos().getDescripcion()));
			}
			cell.setCellStyle(style);									
			cell = row.createCell( 19);
			cell.setCellValue(new HSSFRichTextString(CobranzaDeco.getStatus(stc)));
			cell.setCellStyle(style);													
			iRow = iRow +1;			
		}
		return iRow;
	}
}
