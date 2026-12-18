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

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.SqlConcentrado;
public class CobranzaXLSCons 
{
	//private boolean  conDatos=false;
	
	public  int tableCarte(HSSFSheet sheet, HSSFWorkbook wb, List<SqlConcentrado> stsc, int iRow) {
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
		for(SqlConcentrado stc : stsc){
			if(stc == null)
				continue;			
			row = sheet.createRow(iRow);
			cell = row.createCell( 0);						
			cell.setCellValue(new HSSFRichTextString((stc.getNumeroContrato()==null)?"":stc.getNumeroContrato()));
			cell.setCellStyle(style);
			cell = row.createCell( 1);
			cell.setCellValue(new HSSFRichTextString((stc.getTitular()==null)?"":stc.getTitular()));
			cell.setCellStyle(style);
			cell = row.createCell( 2);
			cell.setCellValue((stc.getImporte()==null)?0.0:stc.getImporte());
			cell.setCellStyle(style);
			cell = row.createCell( 3);					
			cell.setCellValue((stc.getCobrado()==null)?0.0:stc.getCobrado());
			cell.setCellStyle(style);
			cell = row.createCell( 4);
			cell.setCellValue((stc.getDemoras()==null)?0.0:stc.getDemoras());
			cell.setCellStyle(style);				
			cell = row.createCell( 5);
			cell.setCellValue((stc.getDiferencia()==null)?0.0:stc.getDiferencia());
			cell.setCellStyle(style);
			cell = row.createCell( 6);
			cell.setCellValue(new HSSFRichTextString((Parser.shDate(stc.getFechaGestion())==null)?"":Parser.shDate(stc.getFechaGestion())));
			cell.setCellStyle(style);
			cell = row.createCell(7);
			cell.setCellValue(new HSSFRichTextString((stc.getEmpresaCobranza()==null)?"":stc.getEmpresaCobranza()));
			cell.setCellStyle(style);				
			cell = row.createCell( 8);
			cell.setCellValue(new HSSFRichTextString((stc.getCobrador()==null)?"":stc.getCobrador()));
			cell.setCellStyle(style);					
			cell = row.createCell( 9);
			cell.setCellValue(new HSSFRichTextString((stc.getNombrePropietario()==null)?"":stc.getNombrePropietario()));
					
				
			iRow = iRow +1;
		}
		return iRow;
	}
}
