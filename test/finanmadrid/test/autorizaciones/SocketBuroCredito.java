package finanmadrid.test.autorizaciones;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.net.UnknownHostException;

public class SocketBuroCredito 
{
	public SocketBuroCredito() {
		super();
	}

    public static void main(String[] args) {
    	String cadena="AU03RCN000140125NUMEROREFERENCIAOPERADOR0201V040444440701F1101FINTL10NUMEROREFERENCIAOPERADOR001MX0000BB111122224444IUKMX000000000SP01S0000000PN06PALOMI0002NO0207CLAUDIA0408010519320510PANC320501PA14CASABLANCA100314AGUASCALIENTES0403AGS050520297ES05002680002**";
    	
		String intl_respuesta = null;
		DataOutputStream os = null;
		InputStream is = null;
		Socket socket = null;
		int c = 0;
		byte[] byte_array = new byte[33792];
		int count = 0;
		byte fin = 0x13;
		try {
			socket = new Socket("128.9.55.108", 35001);
			System.out.println("Abriendo el Socket de Comunicacion");
		} catch (UnknownHostException e) {
			System.out.println("Error:No se pudo Conectar a Buro ");
		    e.printStackTrace();
		} catch (IOException e) {
			System.out.println("Error:IO ERROR");
			e.printStackTrace();
		}
		try {
			os = new DataOutputStream(socket.getOutputStream());
			is = socket.getInputStream();
		} catch (IOException e) {
			System.out.println("Error:IO - Error de comunicacion al establecer los canales de comunicacion i/o");
			e.printStackTrace();
		}
		try {
			System.out.println("Enviando la Trama ....");
			os.writeBytes(cadena);
			os.write(fin);
		} catch (IOException e) {
			System.out.println("Error:IIO - Error de comunicacion al enviar el INTL de consulta ");
			e.printStackTrace();
		}
		try {
			while ((c = is.read()) != 19) {
				byte_array[count++] = (byte) c;
			}
			intl_respuesta = new String(byte_array, 0, count);
		} catch (IOException e) {
			System.out.println("Error:IIO - Error de comunicacion al leer la Respuesta");
			e.printStackTrace();
		}
		System.out.println("Cerrando el Socket" );
		try {
			socket.close();
		} catch (IOException e) {
			System.out.println("Error:Error al Cerrar el Socket");
			e.printStackTrace();
		}
		System.out.println(intl_respuesta);
	}

}
