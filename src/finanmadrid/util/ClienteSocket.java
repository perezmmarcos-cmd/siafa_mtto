package finanmadrid.util;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

import org.apache.commons.io.IOUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;

public class ClienteSocket {
	private static final Log log = LogFactory.getLog(ClienteSocket.class);

	private final String terminal;
	private final int puerto;
	private DataOutputStream salida;
	private InputStream entrada;
	private Socket socket;
	private final byte finData = 0x13;

	public ClienteSocket(String terminal, int puerto) {
		this.terminal = terminal;
		this.puerto = puerto;
	}

	public static byte[] enviarPeticion(String terminal, int puerto,
			Object datosEnviados,String condicionalTime_out,String time_out) throws FinanMadridException {
		ClienteSocket clienteSocket = new ClienteSocket(terminal, puerto);
		clienteSocket.abrir(condicionalTime_out, time_out);
		clienteSocket.getFlujos();
		clienteSocket.escribir(datosEnviados);
		byte[] object = clienteSocket.leer();
		clienteSocket.cerrar();
		return object;
	}
	
	public static String enviarPeticionString(String terminal, int puerto,
			String datosEnviados,String condicionalTime_out,String time_out) throws FinanMadridException {
		log.info("Enviando cadena a socket, cadena enviada: "+ datosEnviados);
		ClienteSocket clienteSocket = new ClienteSocket(terminal, puerto);
		clienteSocket.abrir(condicionalTime_out, time_out);
		clienteSocket.getFlujos();
		clienteSocket.escribirString(datosEnviados);
		String respuesta= StreamUtil.byteArrayToString(clienteSocket.leer());
		clienteSocket.cerrar();
		log.info("Recibiendo cadena de socket, cadena recibida: "+ respuesta);
		return respuesta;
	}
	
	private void abrir(String condicionalTime_out,String time_out) throws FinanMadridException {
		try {
			socket = new Socket(terminal, puerto);
			
			if(SiafaConstantes.ACTIVO.equals(condicionalTime_out)){
				this.socket.setSoTimeout(Integer.parseInt(time_out));
			}
			
		} catch (UnknownHostException uhe) {
			uhe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Abriendo socket de buró de crédito; " + uhe.getMessage());
		} catch (SocketTimeoutException ste) {
			ste.printStackTrace();
			throw new FinanMadridException("error.general",
					"Abriendo socket de buró de crédito; " + ste.getMessage());
		} catch (IOException ioe) {
			ioe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Abriendo socket de buró de crédito; " + ioe.getMessage());
		}
	}

	private void getFlujos() throws FinanMadridException {
		try {
			salida = new DataOutputStream(socket.getOutputStream());
			entrada = socket.getInputStream();
		} catch (UnknownHostException uhe) {
			uhe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Obteniendo flujos e/s en socket de buró de crédito; " + uhe.getMessage());
		} catch (IOException ioe) {
			ioe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Obteniendo flujos e/s en socket de buró de crédito; " + ioe.getMessage());
		}
	}

	private void escribir(Object datosEnviados) throws FinanMadridException {
		try {
			salida.write(StreamUtil.getbytes(datosEnviados));
			salida.write(finData);

		} catch (UnknownHostException uhe) {
			uhe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Enviando datos en socket de buró de crédito; " + uhe.getMessage());
		} catch (IOException ioe) {
			ioe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Enviando datos flujos en socket de buró de crédito; " + ioe.getMessage());
		}
	}
	
	private void escribirString(String datosEnviados) throws FinanMadridException {
		try {
			salida.writeBytes(datosEnviados);
			salida.write(finData);

		} catch (UnknownHostException uhe) {
			uhe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Enviando datos en socket de buró de crédito; " + uhe.getMessage());
		} catch (IOException ioe) {
			ioe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Enviando datos flujos en socket de buró de crédito; " + ioe.getMessage());
		}
	}

	private byte[] leer() throws FinanMadridException {
		try {
			byte[] byte_array = IOUtils.toByteArray(entrada);
			
			return byte_array;

		} catch (UnknownHostException uhe) {
			uhe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Leyendo datos en socket de buró de crédito; " + uhe.getMessage());
		} catch (IOException ioe) {
			ioe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Leyendo datos en socket de buró de crédito; " + ioe.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general",
					"Leyendo datos en socket de buró de crédito; " + e.getMessage());
		}
	}

	private void cerrar() throws FinanMadridException {
		try {
			socket.close();
		} catch (UnknownHostException uhe) {
			uhe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Cerrando socket de buró de crédito; " + uhe.getMessage());
		} catch (IOException ioe) {
			ioe.printStackTrace();
			throw new FinanMadridException("error.general",
					"Cerrando socket de buró de crédito; " + ioe.getMessage());
		}
	}
}
