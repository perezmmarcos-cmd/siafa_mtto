package com.hildebrando.siafa

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream; 

public class ZipDownloadServlet extends HttpServlet { 
	public static final String FILE_SEPARATOR = System.getProperty("file.separator"); 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {    
		doGet(request, response);   
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {     
		try {   
			//          
			// The path below is the root directory of data to be  
			// compressed.        
			//           
			String path = getServletContext().getRealPath("data");  
			File directory = new File(path);     
			String[] files = directory.list();   
			//            
			// Checks to see if the directory contains some files.      
			//      
			if (files != null && files.length > 0) {                
				//       
				// Call the zipFiles method for creating a zip stream.            
				//   
				byte[] zip = zipFiles(directory, files);                
				// Sends the response back to the user / browser. The             
				// content for zip file type is "application/zip". We             
				// also set the content disposition as attachment for              
				// the browser to show a dialog that will let user               
				// choose what action will he do to the sent content.              
				//               
				ServletOutputStream sos = response.getOutputStream();            
				response.setContentType("application/zip");               
				response.setHeader("Content-Disposition", "attachment; filename=\"DATA.ZIP\"");  
				sos.write(zip);           
				sos.flush();            
				}        
			}catch (Exception e) {  
				e.printStackTrace();       
			}    
			} 
		}
		}
	}
}