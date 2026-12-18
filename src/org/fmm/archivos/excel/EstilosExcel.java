/**
 * 
 */
package org.fmm.archivos.excel;

import java.util.Date;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;


/**
 * @author AMARROQUIN
 *
 */
public class EstilosExcel {

	
	public static enum EFPlantillas {
		  GRIS_CON_FORMATO(1L,EFTipoEstiloEncabezado.TIT_GRIS_1, EFTipoEstiloContenido.CON_FORMATO)
		, GRIS_SIN_FORMATO(2L,EFTipoEstiloEncabezado.TIT_GRIS_1, EFTipoEstiloContenido.SIN_FORMATO) 
		, BLANCO_CON_FORMATO(3L,EFTipoEstiloEncabezado.TIT_SIN_FONDO_1, EFTipoEstiloContenido.CON_FORMATO)
		, BLANCO_SIN_FORMATO(4L,EFTipoEstiloEncabezado.TIT_SIN_FONDO_1, EFTipoEstiloContenido.SIN_FORMATO)
		, ROJO_CON_FORMATO(5L,EFTipoEstiloEncabezado.FONDO_ROJO, EFTipoEstiloContenido.CON_FORMATO)
		, ROJO_TITULO_CON_FORMATO(6L,EFTipoEstiloEncabezado.TIT_FONDO_ROJO, EFTipoEstiloContenido.CON_FORMATO)
		, REGULATORIOS(7L,EFTipoEstiloEncabezado.TIT_SIN_FONDO_1, EFTipoEstiloContenido.FORMATO_REGULATORIOS)
		, SEGUIMIENTO_DIARIO(8L,EFTipoEstiloEncabezado.TIT_SIN_FONDO_1, EFTipoEstiloContenido.FORMATO_SEGUIMIENTO); 
		
		private final Long id; 
		private final EFTipoEstiloEncabezado estiloEncabezado;
		private final EFTipoEstiloContenido estiloContenido;
		
		private EFPlantillas(Long idPlantilla, EFTipoEstiloEncabezado estiloEncabezado, EFTipoEstiloContenido estiloContenido) {
			this.id = idPlantilla;
			this.estiloEncabezado = estiloEncabezado;
			this.estiloContenido = estiloContenido;
		}
		
		public static EFPlantillas getById(Long id) {
			for (EFPlantillas dx : EFPlantillas.values()) {
				if (id.equals(dx.getId())){
					return dx;
				}
			}
			return null;
		}

		public Long getId() {
			return id;
		}

		public EFTipoEstiloEncabezado getEstiloEncabezado() {
			return estiloEncabezado;
		}
		
		public EFTipoEstiloContenido getEstiloContenido() {
			return estiloContenido;
		}
	}
	
	public static enum EFTipoEstiloEncabezado {
		TIT_GRIS_1,TIT_GRIS_2,TIT_SIN_FONDO_1,TIT_SIN_FONDO_2,FONDO_ROJO,TIT_FONDO_ROJO,FONDO_VERDE,TIT_FONDO_VERDE;
	}
	
	public static enum EFTipoEstiloContenido {
		CON_FORMATO, SIN_FORMATO, FORMATO_REGULATORIOS, FORMATO_SEGUIMIENTO;
	}
	
	
	public static HSSFCellStyle getEstiloContenido(HSSFWorkbook wb,EFTipoEstiloContenido estiloContenido, Object dato) {
		EFTipoEstilo estilo = null;
		
		switch(estiloContenido) {
		case CON_FORMATO:
			if (dato instanceof Long) {
				estilo = EFTipoEstilo.ENTERO;
			} else if (dato instanceof Integer) {
				estilo = EFTipoEstilo.ENTERO;
			} else if (dato instanceof String) {
				estilo = EFTipoEstilo.TEXTO;
			} else if (dato instanceof Double) {
				estilo = EFTipoEstilo.FLOTANTE_C;
			} else if (dato instanceof Date) {
				estilo = EFTipoEstilo.FECHA_CORTA;
			}
			break;
		case SIN_FORMATO:
			if (dato instanceof Long) {
				estilo = EFTipoEstilo.ENTERO;
			} else if (dato instanceof Integer) {
				estilo = EFTipoEstilo.ENTERO;
			} else if (dato instanceof String) {
				estilo = EFTipoEstilo.GENERAL;
			} else if (dato instanceof Double) {
				estilo = EFTipoEstilo.FLOTANTE;
			} else if (dato instanceof Date) {
				estilo = EFTipoEstilo.FECHA_CORTA;
			}
			break;
		case FORMATO_REGULATORIOS:
			if (dato instanceof Long) {
				estilo = EFTipoEstilo.ENTERO;
			} else if (dato instanceof Integer) {
				estilo = EFTipoEstilo.ENTERO;
			} else if (dato instanceof String) {
				estilo = EFTipoEstilo.GENERAL;
			} else if (dato instanceof Double) {
				estilo = EFTipoEstilo.FLOTANTE;
			} else if (dato instanceof Float) {
				estilo = EFTipoEstilo.TASA;
			} else if (dato instanceof Date) {
				estilo = EFTipoEstilo.FECHA_CORTA;
			}
			break;
		case FORMATO_SEGUIMIENTO:
			if (dato instanceof Long) {
				estilo = EFTipoEstilo.ENTERO;
			} else if (dato instanceof Integer) {
				estilo = EFTipoEstilo.ENTERO;
			} else if (dato instanceof String) {
				estilo = EFTipoEstilo.GENERAL;
			} else if (dato instanceof Double) {
				estilo = EFTipoEstilo.MONTO_MONEDA;
			} else if (dato instanceof Float) {
				estilo = EFTipoEstilo.PORCENTAJE_DD;
			} else if (dato instanceof Date) {
				estilo = EFTipoEstilo.FECHA_CORTA;
			}
			break;
			
		}
		return getEstilo(wb, estilo);
	}
	
	public static enum EFTipoEstilo {
		ENTERO,FLOTANTE,ENTERO_C,FLOTANTE_C,TEXTO,GENERAL,PORCENTAJE,PORCENTAJE_D,FECHA_CORTA, MONTO, TASA, PORCENTAJE_DD, MONTO_MONEDA;
	}
	
	private enum EFTipoFuente {
		TITULO,CONTENIDO,ENCABEZADO, TIT_ENCABEZADO;
	}
	
	
	
	public static HSSFPalette getPalette(HSSFWorkbook wb){
		HSSFPalette palette = null;
		try {
			palette = wb.getCustomPalette();
			palette.setColorAtIndex(HSSFColor.LIGHT_YELLOW.index, (byte) 255, (byte) 255, (byte) 200);
			palette.setColorAtIndex(HSSFColor.DARK_GREEN.index, (byte) 7, (byte) 118, (byte) 24);
			palette.setColorAtIndex(HSSFColor.YELLOW.index, (byte) 255, (byte) 255, (byte) 160);
			palette.setColorAtIndex(HSSFColor.LIGHT_GREEN.index, (byte) 208, (byte) 231, (byte) 163);
			palette.setColorAtIndex(HSSFColor.GREY_25_PERCENT.index, (byte) 220, (byte) 220, (byte) 220);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return palette;
	}
	
	public static HSSFCellStyle getEstilo(HSSFWorkbook wb, EFTipoEstilo tipoFormato) {
		HSSFCellStyle style = wb.createCellStyle();
		HSSFDataFormat format = wb.createDataFormat();
		try {
			switch(tipoFormato) {
			case TEXTO:
				style.setAlignment(HSSFCellStyle.ALIGN_LEFT);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				break;
			case GENERAL:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				break;
			case ENTERO:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				style.setDataFormat(format.getFormat("###0"));
				break;
			case ENTERO_C:
				style.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				style.setDataFormat(format.getFormat("###,###,###,##0"));
				break;
			case FLOTANTE:
				style.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				style.setDataFormat(format.getFormat("###0.00"));
				break;
			case FLOTANTE_C:
				style.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				style.setDataFormat(format.getFormat("###,###,###,##0.00"));
				break;	
			case PORCENTAJE:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				style.setDataFormat(format.getFormat(" 0%"));
				break;
			case PORCENTAJE_D:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				style.setDataFormat(format.getFormat(" 0.0%"));
				break;
			case PORCENTAJE_DD:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				style.setDataFormat(format.getFormat(" 0.00%"));
				break;
			case FECHA_CORTA:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				style.setDataFormat(HSSFDataFormat.getBuiltinFormat("m/d/yy"));
				break;
			case MONTO:
				style.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				style.setDataFormat(format.getFormat("###,###,###,##0.00"));
				break;
			case MONTO_MONEDA:
				style.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				style.setDataFormat(format.getFormat("$ ###,###,###,##0.00"));
				break;
			case TASA:
				style.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.CONTENIDO));
				style.setDataFormat(format.getFormat("###,###,###,##0.000000"));
				break;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return style;
	}
	
	
	public static HSSFCellStyle getEstiloEncabezado(HSSFWorkbook wb, EFTipoEstiloEncabezado tipoFormato) {
		HSSFCellStyle style = wb.createCellStyle();
		try {
			switch(tipoFormato){			
			case TIT_GRIS_1:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);				
				style.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
				style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
				style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
				style.setBottomBorderColor(HSSFColor.BLACK.index);
				style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
				style.setLeftBorderColor(HSSFColor.BLACK.index);
				style.setBorderRight(HSSFCellStyle.BORDER_THIN);
				style.setRightBorderColor(HSSFColor.BLACK.index);
				style.setBorderTop(HSSFCellStyle.BORDER_THIN);
				style.setTopBorderColor(HSSFColor.BLACK.index);		
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.TITULO));
				
				break;
			case TIT_GRIS_2:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
				style.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
				style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
				style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
				style.setBottomBorderColor(HSSFColor.BLACK.index);				
				style.setBorderTop(HSSFCellStyle.BORDER_THIN);
				style.setTopBorderColor(HSSFColor.BLACK.index);		
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.TITULO));
				break;
			case TIT_SIN_FONDO_1:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);	
				style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
				style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
				style.setBottomBorderColor(HSSFColor.BLACK.index);
				style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
				style.setLeftBorderColor(HSSFColor.BLACK.index);
				style.setBorderRight(HSSFCellStyle.BORDER_THIN);
				style.setRightBorderColor(HSSFColor.BLACK.index);
				style.setBorderTop(HSSFCellStyle.BORDER_THIN);
				style.setTopBorderColor(HSSFColor.BLACK.index);	
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.TITULO));
				break;
			case TIT_SIN_FONDO_2:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
				style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
				style.setBottomBorderColor(HSSFColor.BLACK.index);				
				style.setBorderTop(HSSFCellStyle.BORDER_THIN);
				style.setTopBorderColor(HSSFColor.BLACK.index);	
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.TITULO));
				break;
			case FONDO_ROJO:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);				
				style.setFillForegroundColor(HSSFColor.DARK_RED.index);
				style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.ENCABEZADO));
				break;
			case TIT_FONDO_ROJO:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);				
				style.setFillForegroundColor(HSSFColor.DARK_RED.index);
				style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.TIT_ENCABEZADO));
				break;
			case FONDO_VERDE:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);				
				style.setFillForegroundColor(HSSFColor.GREEN.index);
				style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.ENCABEZADO));
				break;				
			case TIT_FONDO_VERDE:
				style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
				style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);				
				style.setFillForegroundColor(HSSFColor.GREEN.index);
				style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
				style.setFont(EstilosExcel.getFuente(wb, EFTipoFuente.TIT_ENCABEZADO));
				break;
			default:
				break;

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return style;
	}
	
	
	public static HSSFFont getFuente(HSSFWorkbook wb, EFTipoFuente eFTipoFuente){
		HSSFFont fuente = wb.createFont();
		try {
			switch (eFTipoFuente) {
			case CONTENIDO:
				fuente.setFontHeightInPoints((short) 10);
				fuente.setItalic(false);
				break;
			case TITULO:
				fuente.setFontHeightInPoints((short) 8);
				fuente.setColor(HSSFColor.BLACK.index);
				fuente.setFontName("Arial");
				fuente.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				break;
			case ENCABEZADO:
				fuente.setFontHeightInPoints((short)10);
				fuente.setColor(HSSFColor.WHITE.index);
				fuente.setFontName("Arial");
				fuente.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				break;
			case TIT_ENCABEZADO:
				fuente.setFontHeightInPoints((short)15);
				fuente.setColor(HSSFColor.WHITE.index);
				fuente.setFontName("Arial");
				fuente.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
				break;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return  fuente;
	}
	
	
	
	
}
