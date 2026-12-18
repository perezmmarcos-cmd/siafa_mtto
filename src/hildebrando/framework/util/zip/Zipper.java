package hildebrando.framework.util.zip;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.struts.upload.FormFile;

import finanmadrid.comun.dominio.parser.Parser;

public class Zipper 
{
	public void zipFile(FormFile file, String zipName)
	{	    
		if(file == null || !Parser.isCad(zipName))
			return;
	    try {
	        ZipOutputStream out = new ZipOutputStream(new FileOutputStream("C:\\ArchivoSIAFA\\justify\\justifica_" +zipName + ".just"));
	        out.putNextEntry(new ZipEntry(file.getFileName()));
	        out.write(file.getFileData());
	        out.closeEntry();
	        out.close();
        
	    } catch (IOException e) {
	    	e.printStackTrace();
	    }

	}
	public void upLoadFile(FormFile pago, String zipName)
	{	    
		if(pago == null || !Parser.isCad(zipName))
			return;
	    try {
	        
	        FormFile elArchivo = (FormFile) pago;
	        String nombreArchivo = zipName;

	        String rutaArchivo = "C:\\ArchivoSIAFA\\Pagos\\";
	        if(!nombreArchivo.equals("\\")){
	        	nombreArchivo = zipName;
	        	File nuevoArchivo = new File(rutaArchivo, nombreArchivo);

	        	if(!nuevoArchivo.exists()){
	        	FileOutputStream fileOutStream = new FileOutputStream (nuevoArchivo);
	        	fileOutStream.write(elArchivo.getFileData());
	        	fileOutStream.flush();
	        	fileOutStream.close();
	        	}
	        	else
	        	{
	        		nuevoArchivo.delete();
		        	FileOutputStream fileOutStream = new FileOutputStream (nuevoArchivo);
		        	fileOutStream.write(elArchivo.getFileData());
		        	fileOutStream.flush();
		        	fileOutStream.close();
	        	}
	        }
	    } catch (IOException e) {
	    	e.printStackTrace();
	    }

	}

}
