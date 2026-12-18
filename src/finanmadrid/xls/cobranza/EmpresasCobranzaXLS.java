package finanmadrid.xls.cobranza;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlRptEmpreCarte;
import finanmadrid.persistencia.pojo.SqlRptEmpreCarte2;
import finanmadrid.persistencia.pojo.SqlRptEmpreCarte3;
import finanmadrid.xls.GenerarExcel;

public class EmpresasCobranzaXLS extends GenerarExcel{

	private List <SqlRptEmpreCarte> listRptEmpreCarte;
	private List <SqlRptEmpreCarte2> listRptEmpreCarte2;
	private List <SqlRptEmpreCarte3> listRptEmpreCarte3;
	private List <SqlRptEmpreCarte> listRptEmpreCarteJ;
	
	
	
	public EmpresasCobranzaXLS(List<SqlRptEmpreCarte> listRptEmpreCarte,List <SqlRptEmpreCarte2> listRptEmpreCarte2,List <SqlRptEmpreCarte3> listRptEmpreCarte3){
		this.listRptEmpreCarte=listRptEmpreCarte;
		this.listRptEmpreCarte2=listRptEmpreCarte2;
		this.listRptEmpreCarte3=listRptEmpreCarte3;
		this.setSubirRespons(true);
		this.setContCol(7);
	}


	
	private void generarEncabezadoRpt1(){
		

		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CARTERA"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("IMPORTE"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("COBRADO"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("DEMORAS"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("DIFERENCIA"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("PORCENTAJE RECUPERADO"));
		
		
	}
	private void generarEncabezadoRpt2(){
			//IMPORTE	COBRADO	DEMORAS	DIFERENCIA	PORCENTAJE RECUPERADO	CARTERA


		dataRow.getCell(0).setCellValue(new HSSFRichTextString("EMPRESA COBRANZA"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("IMPORTE"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("COBRADO"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("DEMORAS"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("DIFERENCIA"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("PORCENTAJE RECUPERADO"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("CARTERA"));
		;
	}
	
	private void generarEncabezadoRpt3(){
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("CARTERA"));
		dataRow.getCell(1).setCellValue(new HSSFRichTextString("IMPORTE"));
		dataRow.getCell(2).setCellValue(new HSSFRichTextString("COBRADO"));
		dataRow.getCell(3).setCellValue(new HSSFRichTextString("DEMORAS"));
		dataRow.getCell(4).setCellValue(new HSSFRichTextString("DIFERENCIA"));
		dataRow.getCell(5).setCellValue(new HSSFRichTextString("PORCENTAJE RECUPERADO"));
		dataRow.getCell(6).setCellValue(new HSSFRichTextString("DETALLE"));
		
	}
	
	
	private int  reporte1(){
	int temp=0;
	int columnas=7;
	Double sumImporte=0.0;
	Double sumCobro=0.0;
	Double sumMoras=0.0;
	Double sumDiferencia=0.0;
	Double sumPorcentaje=0.0;
	
	
		for(int j=1;j<=listRptEmpreCarte.size();j++){
			SqlRptEmpreCarte registro= listRptEmpreCarte.get(j-1);
			if(j==1){
				dataRow = sheet.createRow(j-1);
				crearCeldas(columnas,1);
				generarEncabezadoRpt1();
			}
			dataRow = sheet.createRow(j);
			crearCeldas(columnas,3);
			//HSSFCell cellTemp;
			dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getCartera()==null)?"":registro.getCartera()+""));
			dataRow.getCell(1).setCellStyle(styleFloatDouble);
			dataRow.getCell(1).setCellValue((registro.getImporte()==null)?0.0:registro.getImporte());
			dataRow.getCell(2).setCellStyle(styleFloatDouble);
			dataRow.getCell(2).setCellValue((registro.getCobrado()==null)?0.0:registro.getCobrado());
			dataRow.getCell(3).setCellStyle(styleFloatDouble);
			dataRow.getCell(3).setCellValue((registro.getDemoras()==null)?0.0:registro.getDemoras());
			dataRow.getCell(4).setCellStyle(styleFloatDouble);
			dataRow.getCell(4).setCellValue((registro.getDiferencia()==null)?0.0:registro.getDiferencia());
			dataRow.getCell(5).setCellStyle(styleFloatDouble);
			dataRow.getCell(5).setCellValue((registro.getPorcentaje()==null)?0.0:registro.getPorcentaje());
			sumImporte+=registro.getImporte();
			sumCobro+=registro.getCobrado();
			sumMoras+=registro.getDemoras();
			sumDiferencia+=registro.getDiferencia();
			sumPorcentaje+=registro.getPorcentaje();
			
			temp=j+1;
		}
		dataRow = sheet.createRow(temp);
		crearCeldas(columnas,3);
		dataRow.getCell(0).setCellValue(new HSSFRichTextString("Totales"));
		dataRow.getCell(1).setCellStyle(styleFloatDouble);
		dataRow.getCell(1).setCellValue(sumImporte);
		dataRow.getCell(2).setCellStyle(styleFloatDouble);
		dataRow.getCell(2).setCellValue(sumCobro);		
		dataRow.getCell(3).setCellStyle(styleFloatDouble);
		dataRow.getCell(3).setCellValue(sumMoras);
		dataRow.getCell(4).setCellStyle(styleFloatDouble);
		dataRow.getCell(4).setCellValue(sumDiferencia);
		dataRow.getCell(5).setCellStyle(styleFloatDouble);
		dataRow.getCell(5).setCellValue(sumPorcentaje);
		sheet.autoSizeColumn((short)0);
		sheet.autoSizeColumn((short)1);
		sheet.autoSizeColumn((short)2);
		sheet.autoSizeColumn((short)3);
		sheet.autoSizeColumn((short)4);
		sheet.autoSizeColumn((short)5);
		
		return temp;
	}
	
	
	
	private int  obtenerJuridicos(int row){
		int temp=row;
		int columnas=7;
			for(int j=0;j<listRptEmpreCarteJ.size();j++){
				
				SqlRptEmpreCarte registro= listRptEmpreCarteJ.get(j);
				if(j==0){
					dataRow = sheet.createRow(temp);
				}
				temp++;
				if(registro!=null){
				dataRow = sheet.createRow(temp);
				crearCeldas(columnas,3);
				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getCartera()==null)?"":registro.getCartera()+""));
				dataRow.getCell(1).setCellStyle(styleFloatDouble);
				dataRow.getCell(1).setCellValue((registro.getImporte()==null)?0.0:registro.getImporte());
				dataRow.getCell(2).setCellStyle(styleFloatDouble);
				dataRow.getCell(2).setCellValue((registro.getCobrado()==null)?0.0:registro.getCobrado());
				dataRow.getCell(3).setCellStyle(styleFloatDouble);
				dataRow.getCell(3).setCellValue((registro.getDemoras()==null)?0.0:registro.getDemoras());
				dataRow.getCell(4).setCellStyle(styleFloatDouble);
				dataRow.getCell(4).setCellValue((registro.getDiferencia()==null)?0.0:registro.getDiferencia());
				dataRow.getCell(5).setCellStyle(styleFloatDouble);
				dataRow.getCell(5).setCellValue((registro.getPorcentaje()==null)?0.0:registro.getPorcentaje());
				}
			}
			return temp;
		}
	

	private int  reporte2(int row){
	
	int j=row;
	int columnas=7;
		for(int i=0 ;i<listRptEmpreCarte2.size();i++){
			SqlRptEmpreCarte2 registro= listRptEmpreCarte2.get(i);
			if(i==0){
				dataRow = sheet.createRow(j-1);
				crearCeldas(columnas,1);
				generarEncabezadoRpt2();
			}
			dataRow = sheet.createRow(j);
			crearCeldas(columnas,3);
			dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getEmpresa()==null)?"":registro.getEmpresa()+""));
			dataRow.getCell(1).setCellStyle(styleFloatDouble);
			dataRow.getCell(1).setCellValue(registro.getImporte()==null?0.0:registro.getImporte());
			dataRow.getCell(2).setCellStyle(styleFloatDouble);
			dataRow.getCell(2).setCellValue(registro.getCobrado()==null?0.0:registro.getCobrado());
			dataRow.getCell(3).setCellStyle(styleFloatDouble);
			dataRow.getCell(3).setCellValue(registro.getDemoras()==null?0.0:registro.getDemoras());
			dataRow.getCell(4).setCellStyle(styleFloatDouble);
			dataRow.getCell(4).setCellValue(registro.getDiferencia()==null?0.0:registro.getDiferencia());
			dataRow.getCell(5).setCellStyle(styleFloatDouble);
			dataRow.getCell(5).setCellValue(registro.getPorcentaje()==null?0.0:registro.getPorcentaje());
			dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getId().getNombreCartera()==null?"":registro.getId().getNombreCartera()+""));
			
			j++;
		}
	
		
		return j;
	}
	
	
	private int  reporte3(int row){
		int temp=row;
		int columnas=7;
		int j=3+row;
			for(int i=0 ;i<listRptEmpreCarte3.size();i++){
				SqlRptEmpreCarte3 registro= listRptEmpreCarte3.get(i);
				if(i==0){
					dataRow = sheet.createRow(j-1);
					crearCeldas(columnas,1);
					generarEncabezadoRpt3();
				}
				dataRow = sheet.createRow(j);
				crearCeldas(columnas,3);
		
				//cuerpo del grid
				dataRow.getCell(0).setCellValue(new HSSFRichTextString((registro.getCartera()==null)?"":registro.getCartera()+""));
				dataRow.getCell(5).setCellStyle(styleFloatDouble);
				dataRow.getCell(1).setCellValue((registro.getImporte()==null)?0.0:registro.getImporte());
				dataRow.getCell(5).setCellStyle(styleFloatDouble);
				dataRow.getCell(2).setCellValue((registro.getCobrado()==null)?0.0:registro.getCobrado());
				dataRow.getCell(5).setCellStyle(styleFloatDouble);
				dataRow.getCell(3).setCellValue((registro.getDemoras()==null)?0.0:registro.getDemoras());
				dataRow.getCell(5).setCellStyle(styleFloatDouble);
				dataRow.getCell(4).setCellValue((registro.getDiferencia()==null)?0.0:registro.getDiferencia());
				dataRow.getCell(5).setCellStyle(styleFloatDouble);
				dataRow.getCell(5).setCellValue((registro.getPorcentaje()==null)?0.0:registro.getPorcentaje());
				dataRow.getCell(6).setCellValue(new HSSFRichTextString((registro.getCartera()==null)?"":registro.getId().getDetalle().substring(1)+""));
				
				j++;
				temp=j;
			}
			
			return temp;
		}
	@Override
	public void generarGrid() throws FinanMadridException {
		try {
			listRptEmpreCarteJ=new ArrayList<SqlRptEmpreCarte>();
			listRptEmpreCarteJ.add(buscarJuridicos());
			int row=reporte1();
			row+=2;
			row=obtenerJuridicos(row);
			row+=2;
			row=reporte2(row);
			row+=2;
			row=reporte3(row);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar ReporteBuroXLS");
		}
		
	}
	private SqlRptEmpreCarte  buscarJuridicos(){
		for(SqlRptEmpreCarte sqlRptEmpreCarte:listRptEmpreCarte){
			if("Juridicos".equals( sqlRptEmpreCarte.getCartera())){
				listRptEmpreCarte.remove(sqlRptEmpreCarte);
				return sqlRptEmpreCarte;				
			}
		}
		return null;
		
	}
		
	
}
