package finanmadrid.xls.procesos;

import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.Deflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteBIBM;

public class AddToZip {
    public static void compress(String fileName, String path, List<ReporteBIBM> data) {
        try {
            String fileNameTxt = fileName + ".txt"; // nombre del reporte txt
            String fileNameZip = fileName + ".zip";
            
            ZipOutputStream os = new ZipOutputStream(new FileOutputStream(path + fileNameZip));
            os.setLevel(Deflater.DEFAULT_COMPRESSION);
            os.setMethod(Deflater.DEFLATED);

            ZipEntry entrada = new ZipEntry(fileNameTxt);
            os.putNextEntry(entrada);
            Iterator<ReporteBIBM> itr = data.iterator();
            
            StringBuffer sb = new StringBuffer();
            System.out.println("Creating report...");
            while(itr.hasNext()){
            	ReporteBIBM item = itr.next();
            	sb.append(item.toStringPlain() + "\n");
            }          
            String str = sb.toString();
            InputStream is = new ByteArrayInputStream(str.getBytes());

            byte[] buffer = new byte[1024];
            int leido = 0;
            while (0 < (leido = is.read(buffer))) {
                os.write(buffer, 0, leido);
            }
            is.close();
            os.closeEntry();
            os.close();
            System.out.println(path+ fileNameZip + " created.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   
    
}
