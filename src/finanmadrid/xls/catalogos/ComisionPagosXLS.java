package finanmadrid.xls.catalogos;

import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRichTextString;

import finanmadrid.beans.comision.ComisionistaCargaFormatoErroresBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.xls.GenerarExcel;

public class ComisionPagosXLS extends GenerarExcel {

	List<ComisionistaCargaFormatoErroresBean> cargaArchivoErroresList;

	public ComisionPagosXLS(List<ComisionistaCargaFormatoErroresBean> cargaArchivoErroresList) {
		this.cargaArchivoErroresList = cargaArchivoErroresList;
		this.setContCol(8);
		this.setSubirRespons(true);
	}

	private void generarEncabezadoDetalle(){
		dataRow = sheet.createRow(0);
		crearCeldas(getContCol(),1);
		int col = 0;
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("NUMERO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("CONTRATO"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("OFICINA_SUCURSAL"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("VENDEDOR"));	
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString(" "));	
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("Error"));
		dataRow.getCell(col++).setCellValue(new HSSFRichTextString("descripcion del Error"));
		
		
	}
	
	
	@Override
	public void generarGrid() throws FinanMadridException {
		
		try {
			int columnas = 8;
			generarEncabezadoDetalle();
			
			if(!cargaArchivoErroresList.isEmpty()){
				int index = 1;	
				
				dataRow = sheet.createRow(index);
				crearCeldas(columnas,2);				
				 for (ComisionistaCargaFormatoErroresBean registro : cargaArchivoErroresList) {
					 
						if(registro.getTipo_de_Comisionista() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
							dataRow.getCell(5).setCellValue(new HSSFRichTextString("Tipo comisionista"));
							dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getTipo_de_Comisionista()));
							
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						}				
						
						if(registro.getNumero_de_Contrato() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("numero de contrato"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getNumero_de_Contrato()));
							
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}
						
									
						
						if(registro.getNombre_Cliente() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("nombre cliente"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getNombre_Cliente()));
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}		
						
						
						
						
						if(registro.getRfc0() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("Existen error en RFC"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getRfc0()));
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}		
						
									
						
						if(registro.getRfc1() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("Existen error en RFC o cuenta"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getRfc1()));
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}			
						
						
					
						if(registro.getTipo_de_Comisionista_2() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("tipo de comisionista 2"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getTipo_de_Comisionista_2()));
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}			
						
						
												
						
						if(registro.getRfc2() != null){
							
								if(registro.getNumero() != null){
									dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
								}else{
									dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
								}
								if(registro.getCONTRATO() != null){
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
								}else{
									dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
								}
								if(registro.getOFICINA_SUCURSAL() != null){
									dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
								}else{
									dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
								}
								if(registro.getASESOR() != null){
									dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
								}else{
									dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
								}	
								if(registro.getRfcComisionista() != null){
									dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
								}else{
									dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
								}
								
									dataRow.getCell(5).setCellValue(new HSSFRichTextString("rfc y cuenta"));
									dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getRfc2()));
									
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						}				
		
						
						if(registro.getRfc3() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("rfc duplicado"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getRfc3()));
								
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);	
						}					
						
						if(registro.getMonto_Financiado() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("monto financiado"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getMonto_Financiado()));
								
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);	
								
						}					
						
					    
						if(registro.getComision_Asignada() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
							dataRow.getCell(5).setCellValue(new HSSFRichTextString("Comision Asignada"));
							dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Asignada()));
						
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}
						
						if(registro.getComision_Asignada_2() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("comision asignada 2"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Asignada_2()));
								
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
								
						}			
						
						
						
						if(registro.getComision_Asignada_3() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("comision asignada 3"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Asignada_3()));
						
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}				
						
						
						
						if(registro.getContrato_y_RFC() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("contrato rfc"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getContrato_y_RFC()));
						
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}					
						
						if(registro.getComision_Asignada_4() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("comision asignada 4"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Asignada_4()));
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}				
						
						if(registro.getComision_Pagada() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("comision pagada"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Pagada()));
						
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}				
						
						if(registro.getComision_Mnto_Financiar() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("comision mnt financiar"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Mnto_Financiar()));
						
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						}					
						
						if(registro.getComision_Mnto_Financiar_2() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("comision mnt financiar 2"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Mnto_Financiar_2()));
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}
											
						
						if(registro.getComision_Mnto_Financiar_3() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("comision mnt financiar %"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Mnto_Financiar_3()));
						
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}					
						
						if(registro.getComision_Asignada_5() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("comision asignada 5"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Asignada_5()));
						
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						
						}					
						
						
						if(registro.getImporte_Total_del_Recibo() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("Importe_Total_del_Recibo"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getImporte_Total_del_Recibo()));
						
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}					
						
						if(registro.getComision_Pagada_2() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString("no_dato"));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString("no_dato"));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString("no_dato"));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString("no_dato"));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString("no_dato"));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("comision pagada 2"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Pagada_2()));
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}					
						
						if(registro.getComision_Pagada_3() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("Comision_Pagada_3"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Pagada_3()));
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}				
						
						if(registro.getRegistro_Duplicado() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("Registro_Duplicado"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getRegistro_Duplicado()));
								
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						}
					 
								
						
						if(registro.getComision_Pagada_4() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("Comision_Pagada_4"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getComision_Pagada_4()));
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						
						}			
						
						
						
						
						if(registro.getRfc4() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("rfc "));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getRfc4()));
								
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);	
						}	
						
						
						if(registro.getRfc5() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("rfc "));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getRfc5()));
								
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);	
						}	
						
						
						
						
						if(registro.getEstatus_Contrato() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("Estatus_Contrato "));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getEstatus_Contrato()));
								
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);	
						}	
						
						
						
						
						
						if(registro.getRegistro_faltante() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("Informacion Faltante"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getRegistro_faltante()));
								
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						}
						
						
						
						
						if(registro.getRfcEnListaNoAutorizados() != null){
							if(registro.getNumero() != null){
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(registro.getNumero()));
							}else{
								dataRow.getCell(0).setCellValue(new HSSFRichTextString(""));
							}
							if(registro.getCONTRATO() != null){
								dataRow.getCell(1).setCellValue(new HSSFRichTextString(registro.getCONTRATO()));
						    }else{
						    	dataRow.getCell(1).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getOFICINA_SUCURSAL() != null){
								dataRow.getCell(2).setCellValue(new HSSFRichTextString(registro.getOFICINA_SUCURSAL()));
						    }else{
						    	dataRow.getCell(2).setCellValue(new HSSFRichTextString(""));
						    }
							if(registro.getASESOR() != null){
								dataRow.getCell(3).setCellValue(new HSSFRichTextString(registro.getASESOR()));
						    }else{
						    	dataRow.getCell(3).setCellValue(new HSSFRichTextString(""));
						    }	
							if(registro.getRfcComisionista() != null){
								dataRow.getCell(4).setCellValue(new HSSFRichTextString(registro.getRfcComisionista()));
						    }else{
						    	dataRow.getCell(4).setCellValue(new HSSFRichTextString(""));
						    }
								dataRow.getCell(5).setCellValue(new HSSFRichTextString("RFC en lista No Autorizados"));
								dataRow.getCell(6).setCellValue(new HSSFRichTextString(registro.getRfcEnListaNoAutorizados()));
								
							index++;
							dataRow = sheet.createRow(index);
							crearCeldas(columnas,2);
						}
						
						
						
						
						
					}
				
				
				
				for(int i=0; i<columnas; i++){
					sheet.autoSizeColumn((short) i);
				}
				

			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar formato Excel en ComisionPagosXLS.");
		}
	}
	
	
}
