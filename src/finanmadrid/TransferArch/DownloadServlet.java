
package finanmadrid.TransferArch;


import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import javazoom.download.DownloadImpl;
import javazoom.download.util.Config;
import javazoom.download.util.Debug;
import javazoom.download.util.FileInfo;
import javazoom.download.util.Keys;
import javazoom.download.util.Repository;

import com.oroinc.net.ftp.FTPClient;
import com.oroinc.net.ftp.FTPConnectionClosedException;
import com.oroinc.net.ftp.FTPReply;


/**
 * This class implements a servlet to download files through DownloadImpl.
 */
public class DownloadServlet
    extends HttpServlet{
    private DownloadImpl downloader = null;

    /**
     * Initializes DownloadServlet.
     * <br>
     * Instanciates DownloadBean with scope application.<br>
     * Instanciates DownloadImpl.<br>
     * @throws ServletException
     */
    public void init()
        throws ServletException{
        String configfile = getInitParameter("configfile");
        String configPath = getInitParameter("configpath");
        if(configPath == null){
            configPath = (getServletContext().getRealPath("/WEB-INF"));
        }
        try{
            if( (configfile == null) || (configPath == null)){
                if(configfile == null){
                    Debug.getInstance().trace(Debug.PANIC,
                                              getClass().getName() +
                        ": Please setup configfile init parameter in web.xml");
                }
                if(configPath == null){
                    Debug.getInstance().trace(Debug.PANIC,
                                              getClass().getName() +
                        ": Please setup configpath init parameter in web.xml");
                }
            } else{
                downloader = new DownloadImpl(configPath, configfile);
            }
        } catch(Exception ex){
            ex.printStackTrace();
        }
    }


    /**
     * Processes HTTP Get.
     * @param request incoming user's request.
     * @param response user's response
     * @throws ServletException
     * @throws IOException
     */
    public void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException{
        performDownload(request, response);
//	request.getRequestDispatcher("index.jsp").forward(request, response);
    }


    /**
     * Processes HTTP Post.
     * @param request incoming user's request.
     * @param response user's response
     * @throws ServletException
     * @throws IOException
     */
    public void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException{
        performDownload(request, response);
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }


    /**
     * Processes the download.
     * @param request HttpRequest from browser
     * @param response HttpResponse sent to browser
     * @throws ServletException
     * @throws IOException
     */
    public void performDownload(HttpServletRequest request,
                                HttpServletResponse response)
        throws ServletException, IOException{
        String filename = request.getParameter(Keys.FILENAMEPARAMETER);
        String uid = request.getParameter(Keys.IDPARAMETER);
        String custom = request.getParameter(Keys.CUSTOMPARAMETER);
        if(filename == null){
            filename = request.getPathInfo();
        }
        if( (filename != null) && (!filename.equals(""))){
            String securedfilename = filename;
            if(Keys.SECUREFILENAME == true){
                securedfilename = checkFilename(filename);
            }
            if(securedfilename.startsWith("/")){
                securedfilename = securedfilename.substring(1,
                    securedfilename.length());
            }
            Properties props = new Properties();
            String wwwauth = request.getHeader("Authorization");
            String remoteaddr = request.getRemoteAddr();
            if(wwwauth != null){
                props.setProperty("Authorization", wwwauth);
            }
            if(remoteaddr != null){
                props.setProperty("RemoteAddr", remoteaddr);
            }
            if(custom == null){
                custom = "";
            }
            props.setProperty("customfield", custom);
             if(uid == null){
                uid = "";
            }
            props.setProperty("uid", uid);
            if(downloader != null){
                try{
                    downloader.process(securedfilename, props, response);
                    request.getRequestDispatcher("descargaPagosReferenciados.jsp").forward(request, response);
                } catch(IOException ex){
                    Debug.getInstance().trace(Debug.INFO,
                                              getClass().getName() +
                                              " Download Error : " +
                                              ex.getMessage());
                }
            } else{
                response.sendError(HttpServletResponse.SC_NO_CONTENT);
            }
        }
    }


    /**
     * Removes UnSafe characters in URL (for instance %2E%2E/ means ../)
     * An Download4J malicious user could try to download files outside the downloadRoot.
     * @param filename from URL
     * @return securedFilename
     */
    public String checkFilename(String filename){
        String securedFilename = filename;
        securedFilename = securedFilename.trim();
        if(Keys.BLACKLIST != null){
            for(int i = 0; i < Keys.BLACKLIST.length; i++){
                securedFilename = removeAllStringsAs(securedFilename,
                    Keys.BLACKLIST[i]);
            }
        }
        return securedFilename;
    }


    /**
     * Removes unexpected String.
     * @param str
     * @param rem
     * @return
     */
    private String removeAllStringsAs(String str, String rem){
        String ret = str;
        int ind = -1;
        while( (ind = ret.indexOf(rem)) != -1){
            if(ind == 0){
                ret = ret.substring(rem.length(), ret.length());
            } else{
                String leftchunk = ret.substring(0, ind - 1);
                String rightchunk = ret.substring(ind + (rem.length()),
                                                  ret.length());
                ret = leftchunk + rightchunk;
            }
        }
        return ret;
    }


    public static boolean agregaArchivo(String path, String filename){
        try{
//            bajaArchivo("/usr/home/operac/ccc/domiciliacion/",filename);
            bajaArchivo(path,filename);
            Config conf = Repository.getInstance().get("");
            FileInfo file = new FileInfo(path, filename, filename, "text/plain",
                                         "attachment", false, -1, null, null, null);
            java.util.Vector files = new java.util.Vector(1);
            files.add( (Object) file);
            conf.setFiles(files);
        } catch(Exception ex){
            return false;
        }
        return true;
    }

    public static boolean bajaArchivo(String path, String nomArchivo){
        int base = 0;
        boolean almacenarArchivo = false, error = false;
        String server = "";
        String username = "";
        String password = "";
        String remoto;
        String local;

        FTPClient ftp;
        almacenarArchivo = true;
        server = "10.0.2.26";
        username = "operac";
        password = "ONiv,284";
        remoto = path + "/" +  nomArchivo;
//        local = "c://DCB05041200006855445801.DOM";
        local = "c:\\" +  nomArchivo;
        ftp = new FTPClient();
        ftp.addProtocolCommandListener(new PrintCommandListener(new PrintWriter(System.out)));
        try{
            int respuesta;
            ftp.connect(server);

            // Al finalizar la conexion, verificar la respuesta para validar el exito.
            respuesta = ftp.getReplyCode();

            if(!FTPReply.isPositiveCompletion(respuesta)){
                ftp.disconnect();
                System.exit(1);
            }
        } catch(IOException e){
            if(ftp.isConnected()){
                try{
                    ftp.disconnect();
                } catch(IOException f){}
            }
            e.printStackTrace();
            System.exit(1);
        }

        __main:
            try{
            if(!ftp.login(username, password)){
                ftp.logout();
                error = true;
                break __main;
            }


            OutputStream output;
            output = new FileOutputStream(local);

            ftp.retrieveFile(remoto, output);
            ftp.logout();
        } catch(FTPConnectionClosedException e){
            error = true;
            System.err.println("Conexion a servidor cerrada.");
            e.printStackTrace();
        } catch(IOException e){
            System.err.println("Error de escritura ");
            error = true;
            e.printStackTrace();
        }
        finally{
            if(ftp.isConnected()){
                try{
                    ftp.disconnect();
                } catch(IOException f){}
            }
        }
        return true;
    }


    /**
     * Clean up resources.
     */
    public void destroy(){
    }
}
