package org.fmm.archivos;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ArchivoUtil {

	/**
	 * Regresa el tamaño de un archivo en Bytes
	 * 
	 * @param archivo
	 * @return
	 */
	public static int obtenerTamanioArchivo(InputStream inputStream) throws ArchivoException {
		try {
			int tamanio = 0;
			
			byte[] byates = IOUtils.toByteArray(inputStream);
			
			if (byates != null && byates.length > 0){
				tamanio = byates.length;
			}
			
			return tamanio;
			
		} catch (Exception e) {
			throw new ArchivoException(e, "Error al crear directorio");
		}
	}
	/**
	 * 
	 * @param ruta
	 * @throws FinanMadridException
	 */
	public static void generarDirectorio(String ruta) throws ArchivoException {
		try {
			File fichero = new File(ruta);
			fichero.mkdir();	
			
		} catch (Exception e) {
			throw new ArchivoException(e, "Error al crear directorio");
		}
	}
	
	/**+
	 * 
	 * @param ruta
	 * @throws FinanMadridException
	 */
	public static void crearDirectorio(String ruta) throws ArchivoException {
		try {
			File theDir = new File(ruta);

			if (!theDir.exists()) {
			     theDir.mkdir();
			}
			
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al crear directorio");
		}
	}
	
	/**
	 * 
	 * @param path
	 * @param nombreArchivo
	 * @return
	 * @throws ArchivoException
	 */
	public static byte[] obtenerArregloDeBytes(String path, String nombreArchivo) throws ArchivoException {
		try {
			InputStream ios = null;
			try {
				File file = new File(path + nombreArchivo);
				ios = new FileInputStream(file);
				return IOUtils.toByteArray(ios);
			}	finally {
				if (ios != null) {
					ios.close();
				}
			}
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al obtener arreglo de bytes del archivo "+nombreArchivo);
		}	
	}
	
	
	public static InputStream obtenerInputStream(String path, String nombreArchivo) throws ArchivoException {

		InputStream ios = null;
		try {
			File file = new File(path + nombreArchivo);
			ios = new FileInputStream(file);
			return ios;
			
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al obtener arreglo de bytes del archivo "+nombreArchivo);
		}	
	}
	
	
	public static void escribirArchivo(String ruta, String nombreArchivo, InputStream contenido) throws ArchivoException {
	    try {

        	File nuevoArchivo = new File(ruta, nombreArchivo);

        	if(nuevoArchivo.exists()){
        		nuevoArchivo.delete();
        	}
        	 
        	FileOutputStream fileOutStream = null;
        	try {
        		
        		fileOutStream = new FileOutputStream (nuevoArchivo);
        		IOUtils.copy(contenido, fileOutStream);
        		
        	} catch (FileNotFoundException e) {
        		throw new ArchivoException(e, "Archivo "+nombreArchivo+" no encontrato en directorio"+ ruta);
        	} finally {
        		if (fileOutStream != null) {
		        	fileOutStream.flush();
		        	fileOutStream.close();
        		}
        	}
        	
	    } catch (ArchivoException e) {
	    	throw e;
	    } catch (Exception e) {
	    	throw new ArchivoException(e, "Error al escibir archivo "+nombreArchivo+" en directorio"+ ruta);
	    }
	}
	
	
	public static void construirArchivoTxt(String ruta, String nombreArchivo, StringBuilder cuerpoArchivo) throws ArchivoException {
		try {
			
			FileWriter writer = null;	
			try {
				writer = new FileWriter(ruta+nombreArchivo+".txt");
				writer.write(cuerpoArchivo.toString());
			} finally {
		        if (writer != null) {
		        	writer.close();
		        }
		    }
			
		} catch (Exception e) {
			throw new ArchivoException(e, "Error al crear archivo de texto");
		} 
	}
	
	/**
	 * 
	 * @param ruta
	 * @param nombreArchivo
	 * @param cuerpoArchivo
	 * @throws FinanMadridException
	 */
	public static void generarArchivoTxt(String ruta, String nombreArchivo, StringBuilder cuerpoArchivo) throws ArchivoException {
		try {
			FileWriter writer = null;
			try {
				writer = new FileWriter(ruta+nombreArchivo+".txt");
				writer.write(cuerpoArchivo.toString());
			 } finally {
		        if (writer != null) {
		        	writer.close();
		        }
		    }
		} catch (Exception e) {
			throw new ArchivoException(e, "Error al crear archivo de texto");
		} 
	}
	/**
	 * 
	 * @param ruta
	 * @param nombreArchivo
	 * @param cuerpoArchivo
	 * @throws FinanMadridException
	 */
	public static void generarArchivoCsv(String ruta, String nombreArchivo, StringBuilder cuerpoArchivo) throws ArchivoException {
		try {
			FileWriter writer = null;
			try {
				writer = new FileWriter(ruta+nombreArchivo+".csv");
				writer.write(cuerpoArchivo.toString());
			 } finally {
		        if (writer != null) {
		        	writer.close();
		        }
		    }
		} catch (Exception e) {
			throw new ArchivoException(e, "Error al crear archivo de texto");
		} 
	}
	
	/**
	 * 
	 * @param ruta
	 * @param nombreArchivo
	 * @param cuerpoArchivo
	 * @throws FinanMadridException
	 */
	public static void crearArchivoTxt(String ruta, String nombreArchivo, StringBuilder cuerpoArchivo) throws ArchivoException {
		try {
			crearDirectorio(ruta);
			FileWriter writer = null;	
			try {
				writer = new FileWriter(ruta+nombreArchivo+".txt");
				writer.write(cuerpoArchivo.toString());
			 } finally {
		        if (writer != null) {
		        	writer.close();
		        }
		    }
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al crear archivo de texto");
		} 
	}
	/**
	 * 
	 * 
	 * @param s
	 * @return
	 */
	public static String removeExtension(String s) throws ArchivoException {
		try {
		    String separator = System.getProperty("file.separator");
		    String filename;
	
		    int lastSeparatorIndex = s.lastIndexOf(separator);
		    if (lastSeparatorIndex == -1) {
		        filename = s;
		    } else {
		        filename = s.substring(lastSeparatorIndex + 1);
		    }
	
		    int extensionIndex = filename.lastIndexOf(".");
		    
		    if (extensionIndex == -1) {
		        return filename;
		    }
	
		    return filename.substring(0, extensionIndex);
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al quitar extensión de archivo "+s);
		}
	}
	
	/**
	 * 
	 * @param s
	 * @return
	 */
	public static String obtenerExtension(String s) throws ArchivoException {
		try {
			String separator = System.getProperty("file.separator");
		    String filename;

		    int lastSeparatorIndex = s.lastIndexOf(separator);
		    if (lastSeparatorIndex == -1) {
		        filename = s;
		    } else {
		        filename = s.substring(lastSeparatorIndex + 1);
		    }

		    int extensionIndex = filename.lastIndexOf(".");
		    
		    if (extensionIndex == -1) {
		        return filename;
		    }

		    return filename.substring(extensionIndex+1, filename.length());	
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al obtener extensión de archivo "+s);
		}
	    
	}
	
	/**
	 * 
	 * @return
	 */
	public static String obtenerCarpetaPersonal() throws ArchivoException {
		String myDocuments = null;

		try {
			    Process p =  Runtime.getRuntime().exec("reg query \"HKCU\\Software\\Microsoft\\Windows\\CurrentVersion\\Explorer\\Shell Folders\" /v personal");
			    p.waitFor();
	
			    InputStream in = null;
			    
			    try {
			    	
			    	in = p.getInputStream();
			    	byte[] b = new byte[in.available()];
				    in.read(b);
				    myDocuments = new String(b);
				    myDocuments = myDocuments.split("\\s\\s+")[4];
				    
				} finally {
					if (in != null) {
						in.close();
					}
					
				}
	
			return myDocuments;
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al obtener ruta personal en sistema de archivos Microsoft ");
		}
	}
	
	/**
	 * Regresa lista de archivos contenido en el directorio dado, en caso de estar vacío lanza una excepcion
	 * 
	 * @return
	 * @throws ArchivoException
	 */
	public static String[] obtenerListaArchivos(String directorio) throws ArchivoException {
		
		try {
			String[] nameFilesArray = null;
			
			if(StringUtils.isBlank(directorio)){
				throw new ArchivoException("Nombre de directorio requerido");
			}
			
			File file = new File(directorio);
			
			nameFilesArray = file.list();
			
			if (nameFilesArray == null || nameFilesArray.length <= 0) {
				throw new ArchivoException("Directorio vacío");
			}

			return nameFilesArray;
//		} catch (FileNotFoundException e) {
//			throw new ArchivoException(e,"Error al obtener ruta personal en sistema de archivos Microsoft ");
		} catch (Exception e) {
			throw new ArchivoException(e,"Error al obtener lista de archivos contenidos en el directorio "+directorio);
		}
	}
	
}
