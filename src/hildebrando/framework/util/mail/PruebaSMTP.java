package hildebrando.framework.util.mail;

import finanmadrid.exceptions.FinanMadridException;

public class PruebaSMTP {

	public static void main(String[] args) throws FinanMadridException {
		// TODO Auto-generated method stub
		enviarCorreo(1L);
	}

	/**
	 * Envía un correo electrónico a la Mesa de Control indicando que tiene 
	 * una solicitud pendiente por revisar. 
	 * PASO: De Analista de Crédito a Mesa de Control
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	private static void enviarCorreo(Long mkLong) throws FinanMadridException {
		SMTPTempFP smtp = new SMTPTempFP();
		String direccion= "operacionespendientesfinanmadrid@finanmadrid.com.mx";
		String [] ccp = {"mchavez@finanmadrid.com.mx"};
		try {
//			smtp.send("Formato Pago Finanmadrid", direccion , null, ccp, null, false, null, null);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
