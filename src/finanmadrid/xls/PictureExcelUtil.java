/**
 * 
 * 
 * @file
 * @author jesusechn
 * archivo de creación y modificación :
 * creado 	 
 * Revision History:
 * ==========================================================================================================
 *										
 *	Fecha       	Por					Versión		Descripción
 *	---------- 		---------------	 	--------   	------------------------------------------------------
 *
 */
package finanmadrid.xls;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class PictureExcelUtil {

	 public static int loadPicture( String path, HSSFWorkbook wb ) throws IOException{

	        int pictureIndex;
	        FileInputStream fis = null;
	        ByteArrayOutputStream bos = null;
	        try{
	            fis = new FileInputStream( path);
	            bos = new ByteArrayOutputStream( );
	            int c;
	            while ( (c = fis.read()) != -1) bos.write( c );

	pictureIndex = wb.addPicture( bos.toByteArray(), HSSFWorkbook.PICTURE_TYPE_JPEG );

	        }
	        finally{
	            if (fis != null)
	                fis.close();
	            if (bos != null)
	                bos.close();
	        }
	        return pictureIndex;
	    }
	
	
}
