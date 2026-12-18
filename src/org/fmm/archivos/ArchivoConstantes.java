package org.fmm.archivos;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class ArchivoConstantes {

	public static final String SEPARADOR_LAYOUT = "\\|";
	public static final String RUTA_DEFAULT_BITACORA = "C:\\ArchivoSIAFA\\Bitacoras\\LecturaArchivos\\";
	
	public enum TipoArchivoReporte {
		EXCEL("xls"),PDF("pdf");
		private final String extension;

		private TipoArchivoReporte(String extension) {
			this.extension = extension;
		}

		public String getExtension() {
			return extension;
		}
	}
}
