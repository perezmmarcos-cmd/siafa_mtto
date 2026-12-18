/*
 * CargaArchivos.java
 *
 * Creado el 19 de abril de 2005, 02:10 PM
 */
package finanmadrid.TransferArch;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.oroinc.net.ftp.FTPClient;
import com.oroinc.net.ftp.FTPConnectionClosedException;
import com.oroinc.net.ftp.FTPReply;

/**
 *
 * @autor Cristopher Serrato
 * @version 1.0
 */
public class CargaArchivos extends HttpServlet {

    /** Inicializa el servlet.
     */
    public void init(ServletConfig config) throws ServletException {
        super.init(config);


    }

    /** Contorla el metodo POST de HTTP
     * @param request peticion al servlet
     * @param response respuesta del servlet
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException
    {

        int base = 0;
        boolean almacenarArchivo = false, error = false;
        String server ="";
        String username ="";
        String password ="";
        String remoto;
        String local;


        FTPClient ftp;
        almacenarArchivo = true;
        server = "10.0.2.26";
        username = "operac";
        password = "operac";
        remoto = "/log/DCB05041200006855445801.DOM";
//        local = "c://DCB05041200006855445801.DOM";
        local = request.getParameter("local");
        ftp = new FTPClient();
        ftp.addProtocolCommandListener(new PrintCommandListener(new PrintWriter(System.out)));
        try
        {
            int respuesta;
            ftp.connect(server);

            // Al finalizar la conexion, verificar la respuesta para validar el exito.
            respuesta = ftp.getReplyCode();

            if(!FTPReply.isPositiveCompletion(respuesta))
            {
                ftp.disconnect();
                System.exit(1);
            }
         }
         catch(IOException e)
         {
            if(ftp.isConnected())
            {
                try
                {
                        ftp.disconnect();
                }
                catch(IOException f) {}
            }
            e.printStackTrace();
            System.exit(1);
         }

        __main:
        try
        {
            if(!ftp.login(username, password))
            {
                ftp.logout();
                error = true;
                break __main;
            }


            InputStream input;
            input = new FileInputStream(local);
            ftp.storeFile(remoto, input);
            ftp.logout();
        }
        catch(FTPConnectionClosedException e)
        {
            error = true;
            e.printStackTrace();
        }
        catch(IOException e)
        {
            error = true;
            e.printStackTrace();
        }
        finally
        {
            if(ftp.isConnected())
            {
                try
                {
                    ftp.disconnect();
                }
                catch(IOException f) {}
        }

         processRequest(request,response);
    }
    }
    /** Destruye el servlet.
     */
    public void destroy() {

    }

    /** Procesa la peticion para el metodo HTTP POST y GET.
     * @param request peticion al servlet
     * @param response respuesta del servlet
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>FTP</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("el archivo ha sido cargado con exito");
        out.println("</body>");
        out.println("</html>");

        out.close();
    }



    public String getServletInfo() {
        return "Envio de archivos via FTP";
    }

}
