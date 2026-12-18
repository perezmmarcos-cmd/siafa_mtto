package finanmadrid.test.lang;

import org.junit.Test;


/**
 * Costo Anual Total Mensual
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class StringTest  {

	
//	@Test
//	public void testFinanciadoMultianual() throws FinanMadridException {
//		String clase = "finanmadrid.persistencia.servicios";
//		
//		String[] bits = clase.split("\\.");
//		for (int i = 0; i < bits.length; i++) {
//			System.out.println("R:"+clase);
//			clase = StringUtils.quitarUltimo(clase);
//		}
//	}
	
	@Test
	public void testBytesLength()  {
		String  cadena = "ABCDEF";
		byte[] byte_array = cadena.getBytes();
		System.out.println(byte_array.length); 
		
	}
	

}
