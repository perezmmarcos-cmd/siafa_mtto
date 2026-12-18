package finanmadrid.xls.procesos;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteBIBM;

public class AddToZipSeguimiento {
	
	public static final String FILE_SEPARATOR = System.getProperty("file.separator");
	
	public static void compress(HttpServletRequest request, HttpServletResponse response,String fileName, String path, List<ReporteBIBM> data) {
        try {
        	/** Se crea el fichero **/
            FileWriter fichero = new FileWriter(path + "/"+ fileName + ".txt");
            PrintWriter pw = new PrintWriter(fichero);
            
            Iterator<ReporteBIBM> itr = data.iterator();
            int cont = 1;
            int tamanio = data.size();
            
            /**Escribimos en el fichero la informacion para el reporte*/
            while(itr.hasNext()){
            	ReporteBIBM item = itr.next();
            	if(cont==tamanio){
            		pw.append(item.toStringPlain());
            	}else{
            		pw.append(item.toStringPlain());
            		pw.println();
            	}
            	cont++;
            }     
            
            fichero.close();
            
            /**Se crea el archivo zip*/
            File directory = new File(path);     
            ByteArrayOutputStream baos = new ByteArrayOutputStream();        
        	ZipOutputStream zos = new ZipOutputStream(baos);       
        	byte bytes[] = new byte[6048];         
        	           
        		FileInputStream fis = new FileInputStream(directory.getPath() + "/" + fileName + ".txt");  
        		BufferedInputStream bis = new BufferedInputStream(fis);            
        		/**Se agrega el fichero al paquete zip*/
        		zos.putNextEntry(new ZipEntry(fileName +".txt"));     
        		int bytesRead;      
        		while ((bytesRead = bis.read(bytes)) != -1) {     
        			zos.write(bytes, 0, bytesRead);            
        			}      
        		zos.closeEntry();            
        		bis.close();      
        		fis.close();       
        		      
        	zos.flush();    
        	baos.flush();     
        	zos.close();      
        	baos.close();
        	
			//       
			// Call the zipFiles method for creating a zip stream.            
			//   
			byte[] zip = baos.toByteArray();                
			// Sends the response back to the user / browser. The             
			// content for zip file type is "application/zip". We             
			// also set the content disposition as attachment for              
			// the browser to show a dialog that will let user               
			// choose what action will he do to the sent content.              
			//               
			ServletOutputStream sos = response.getOutputStream();            
			response.setContentType("application/zip");               
			response.setHeader("Content-Disposition", "attachment; filename=\""+ fileName +".zip\"");  
			sos.write(zip);           
			sos.flush();
			
			//directory.delete();
        	
            System.out.println("file created...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   
    
}
