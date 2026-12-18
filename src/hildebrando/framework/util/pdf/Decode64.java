package hildebrando.framework.util.pdf;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import sun.misc.BASE64Decoder;

public class Decode64 {
	
	public void  getPdf(String pdfString,int i ) throws IOException{
		String rutaFijaPDF       = "e:"+ File.separator;		
		InputStream is                = null;
		ByteArrayOutputStream bos   = new ByteArrayOutputStream();
		FileOutputStream fos          = null;				
		BASE64Decoder decoder      = new BASE64Decoder ();							
		try {	
		      fos = new FileOutputStream(new File (rutaFijaPDF + "salida"+i+".xml"));		     		
		      fos.write(decoder.decodeBuffer(pdfString));
		} finally {
		      if (is != null) {
		            is.close( );
		      }
		      if (bos != null) {
		            bos.close();
		      }
		      if (fos != null) {
		            fos.close();
		      }
		}		
	}
	
	/*public void  getString(String pdfString ) throws IOException{
		String rutaFijaPDF       = "e:"+ File.separator;		
		InputStream is                = null;
		ByteArrayOutputStream bos   = new ByteArrayOutputStream();
		FileOutputStream fos          = null;				
		BASE64Decoder decoder      = new BASE64Decoder ();							
		try {	
		      //fos = new FileOutputStream(new File (rutaFijaPDF + "salida"+i+".xml"));		     		
		      decoder.decodeBuffer(pdfString));
		} finally {
		      if (is != null) {
		            is.close( );
		      }
		      if (bos != null) {
		            bos.close();
		      }
		     // if (fos != null) {
		       //     fos.close();
		      //}
		}		
	}*/
	
//	public void  getPdfIn(String pdfString ) throws IOException{
//		  File f = new File( "e:"+ File.separator+"sal.xml");
//		  BASE64Encoder encod      = new BASE64Encoder();		
//		InputStream is =  new FileInputStream(f);                       // Abro InputStream desde URL
//		BufferedReader di = new BufferedReader(new InputStreamReader(is));
//		String linea;
//		String area="";
//		/***** Lee línea a línea el  archivo ... ****/
//		do {
//			linea = di.readLine();
//			if (linea == null)
//				break;
//			else
//				area+= linea  ;
//		} while ( true );
//		System.out.println("el base 64 es");
//		System.out.println(encod.encode(area.getBytes()));
//
//
//	}
	
	
	/**
	 * 
	 * @param pdfString
	 * @return
	 * @throws IOException
	 */	
	public InputStream  getFileInput(String pdfString) throws IOException{
		BASE64Decoder decoder      = new BASE64Decoder ();		
		InputStream input=      new ByteArrayInputStream(decoder.decodeBuffer(pdfString)) ;
		return input;		
	}
			
	/**
	 * 
	 * @param pdfString
	 * @return
	 * @throws IOException
	 */	
	public String  getFileString(String pdfString) throws IOException{
		BASE64Decoder decoder      = new BASE64Decoder ();		
		return  new String(decoder.decodeBuffer(pdfString)) ;
		//return input;		
	}
	/**
	 * 
	 * @param pdfString
	 * @return
	 * @throws IOException
	 */
	
	public static byte [] getFileByte(String pdfString) throws IOException{
		BASE64Decoder decoder      = new BASE64Decoder ();		
		return decoder.decodeBuffer(pdfString) ;
	}
	
	

}
