package finanmadrid.TransferArch.FTPSERVER;
import java.io.IOException;

import ftp.FtpBean;
import ftp.FtpException;



public class FTPServer{
    FtpBean ftp;
    long num_of_bytes = 0;

    public FTPServer()
    {

        ftp = new FtpBean();
    }


    public void connect()
    {
        try
        {
            ftp.ftpConnect("10.0.2.26", "operac", "operac");
        } catch(Exception e)
        {
            e.printStackTrace();
        }
    }


    public void close()
    {
        try
        {
            ftp.close();
        } catch(Exception e)
        {
        	e.printStackTrace();
        }
    }


    public void upload(String filename, byte [] bytes)
    {
        try
        {
            ftp.putBinaryFile(filename,bytes);

        }catch(IOException oe){
        	oe.printStackTrace();
        } catch(FtpException e){
        	e.printStackTrace();
        }
    }


}
