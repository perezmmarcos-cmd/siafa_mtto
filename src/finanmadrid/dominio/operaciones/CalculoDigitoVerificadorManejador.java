package finanmadrid.dominio.operaciones;

import finanmadrid.constantes.SiafaConstantes.DigitoVerificadorNumeracion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;

public class CalculoDigitoVerificadorManejador extends SiafaManejador{
	
	public static Long consultarCalculoDigitoVerificador(DigitoVerificadorNumeracion verificador,
			Long dato1,Long dato2,Long dato3,Long dato4,Long dato5,Long dato6,Long dato7,Long dato8,Long dato9,Long dato10,
			Long dato11,Long dato12,Long dato13,Long dato14,Long dato15,Long dato16,Long dato17		
	){
		try {
 			if(DigitoVerificadorNumeracion.TARJETA_DEBITO.getDescripcion().equals(verificador.getDescripcion())){
				return 
				consultarCalculoTarjetaDebito(
						dato1,dato2,dato3,dato4,dato5,dato6,dato7,dato8,dato9,dato10,
						dato11,dato12,dato13,dato14,dato15);	
				
				
			}else if(DigitoVerificadorNumeracion.CLABE_INTERBANCARIA.getDescripcion().equals(verificador.getDescripcion())){
				return 
				consultarCalculoClabeInterbancaria(
						dato1,dato2,dato3,dato4,dato5,dato6,dato7,dato8,dato9,dato10,
						dato11,dato12,dato13,dato14,dato15,dato16,dato17);	
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	
	public static Long consultarCalculoTarjetaDebito(
			Long dato1,Long dato2,Long dato3,Long dato4,Long dato5,Long dato6,Long dato7,Long dato8,Long dato9,Long dato10,
			Long dato11,Long dato12,Long dato13,Long dato14,Long dato15	){
		try {

			Long[] arrayTDC = {dato1,dato2,dato3,dato4,dato5,dato6,dato7,dato8,dato9,dato10,dato11,dato12,dato13,dato14,dato15};
			Long[] array21 = {2L,1L,2L,1L,2L,1L,2L,1L,2L,1L,2L,1L,2L,1L,2L};
			
			Double[] arrayResultante = new Double[15];
			
			arrayResultante[0] = arrayTDC[0].doubleValue() * array21[0].doubleValue();
			arrayResultante[1] = arrayTDC[1].doubleValue() * array21[1].doubleValue();
			arrayResultante[2] = arrayTDC[2].doubleValue() * array21[2].doubleValue();
			arrayResultante[3] = arrayTDC[3].doubleValue() * array21[3].doubleValue();
			arrayResultante[4] = arrayTDC[4].doubleValue() * array21[4].doubleValue();
			arrayResultante[5] = arrayTDC[5].doubleValue() * array21[5].doubleValue();
			arrayResultante[6] = arrayTDC[6].doubleValue() * array21[6].doubleValue();
			arrayResultante[7] = arrayTDC[7].doubleValue() * array21[7].doubleValue();
			arrayResultante[8] = arrayTDC[8].doubleValue() * array21[8].doubleValue();
			arrayResultante[9] = arrayTDC[9].doubleValue() * array21[9].doubleValue();
			arrayResultante[10] = arrayTDC[10].doubleValue() * array21[10].doubleValue();
			arrayResultante[11] = arrayTDC[11].doubleValue() * array21[11].doubleValue();
			arrayResultante[12] = arrayTDC[12].doubleValue() * array21[12].doubleValue();
			arrayResultante[13] = arrayTDC[13].doubleValue() * array21[13].doubleValue();
			arrayResultante[14] = arrayTDC[14].doubleValue() * array21[14].doubleValue();
			
			Double[] arrayAjuste = new  Double[15];
			
			int i= 0;
			int  resultante = 0; 
			for (Double element : arrayResultante) {
				resultante = (int)element.doubleValue();
				arrayAjuste[i] = (resultante/10)+ ((element/10 - resultante/10) *10);
				i++;
			}
			
			double totalSumado = 0.0;
			for (Double element : arrayAjuste) {
				totalSumado = totalSumado + element ;
			}
			
			int  totalSumadoTruncoA = (int) ((totalSumado/10)+1);
			int  totalSumadoTruncoB = (int)   totalSumado;			
			
			int totalSumadoFinal = (totalSumadoTruncoA*10) - (totalSumadoTruncoB);
			
			if(totalSumadoFinal == 10){
				totalSumadoFinal = 0;
			}
			
			System.out.println("codigo: "+totalSumadoFinal);
			
			return new Long(totalSumadoFinal);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	
	}
	
	
	public static Long consultarCalculoClabeInterbancaria(
					Long dato1,Long dato2,Long dato3,Long dato4,Long dato5,Long dato6,Long dato7,Long dato8,Long dato9,Long dato10,
					Long dato11,Long dato12,Long dato13,Long dato14,Long dato15,Long dato16,Long dato17)throws FinanMadridException{
		try {
			
			Long[] arrayClabe = {dato1,dato2,dato3,dato4,dato5,dato6,dato7,dato8,dato9,dato10,dato11,dato12,dato13,dato14,dato15,dato16,dato17};
			Long[] array371 = {3L,7L,1L,3L,7L,1L,3L,7L,1L,3L,7L,1L,3L,7L,1L,3L,7L};
			
			int[] arrayResultante = new int[17];
			arrayResultante[0] = arrayClabe[0].intValue() * array371[0].intValue();
			arrayResultante[1] = arrayClabe[1].intValue() * array371[1].intValue();
			arrayResultante[2] = arrayClabe[2].intValue() * array371[2].intValue();
			arrayResultante[3] = arrayClabe[3].intValue() * array371[3].intValue();
			arrayResultante[4] = arrayClabe[4].intValue() * array371[4].intValue();
			arrayResultante[5] = arrayClabe[5].intValue() * array371[5].intValue();
			arrayResultante[6] = arrayClabe[6].intValue() * array371[6].intValue();
			arrayResultante[7] = arrayClabe[7].intValue() * array371[7].intValue();
			arrayResultante[8] = arrayClabe[8].intValue() * array371[8].intValue();
			arrayResultante[9] = arrayClabe[9].intValue() * array371[9].intValue();
			arrayResultante[10] = arrayClabe[10].intValue() * array371[10].intValue();
			arrayResultante[11] = arrayClabe[11].intValue() * array371[11].intValue();
			arrayResultante[12] = arrayClabe[12].intValue() * array371[12].intValue();
			arrayResultante[13] = arrayClabe[13].intValue() * array371[13].intValue();
			arrayResultante[14] = arrayClabe[14].intValue() * array371[14].intValue();
			arrayResultante[15] = arrayClabe[15].intValue() * array371[15].intValue();
			arrayResultante[16] = arrayClabe[16].intValue() * array371[16].intValue();
		
//			int[] arrayResultanteEnteros = new int[17];
			
//			int a = 0;
//			for (Double elemento : arrayResultante) {
//				arrayResultanteEnteros[a] = elemento.intValue();
//				a++;
//			}
			
			String[] arrayResultanteCadena = new String[17];
			
			int b = 0;
			for (int elemento : arrayResultante) {
				arrayResultanteCadena[b] = String.valueOf(elemento);
				b++;
			}
			
			String[] arrayResultanteUnidad = new String[17];
			
			int  c = 0;
			String ultimoCaracter;
			int  ultimaPosicion = 0;
			int  penultimaPosicion = 0;
			for (String elemento : arrayResultanteCadena) {
				if(elemento.length() > 1){
					ultimaPosicion = elemento.length();
					penultimaPosicion = elemento.length()-1;
					ultimoCaracter = elemento.substring(penultimaPosicion, ultimaPosicion);
					arrayResultanteUnidad[c] = ultimoCaracter;
					c++;
				}else{
					arrayResultanteUnidad[c] = String.valueOf(elemento);
					c++;
				}
			}
			
			int resultanteSumatoria = 0;

			for (String element : arrayResultanteUnidad) {
				resultanteSumatoria = resultanteSumatoria + Integer.parseInt(element); 
			}
			
			String resultanteSumatoriaCadena = "";
			int  ultimaPosicionFinal = 0;
			int  penultimaPosicionFinal = 0;
			String ultimoCaracterFinal = "";
			
			resultanteSumatoriaCadena = Integer.toString((resultanteSumatoria));
			if(resultanteSumatoriaCadena.length() > 1){
				ultimaPosicionFinal = resultanteSumatoriaCadena.length();
				penultimaPosicionFinal = resultanteSumatoriaCadena.length()-1;
				ultimoCaracterFinal = resultanteSumatoriaCadena.substring(penultimaPosicionFinal, ultimaPosicionFinal);
			}
			
			Long codigoFinal = new Long(ultimoCaracterFinal);
			
			codigoFinal = 10 - codigoFinal;
			
			if(new Long(10).equals(codigoFinal)){
				codigoFinal = 0L;
			}
			
			System.out.println("codigo: "+codigoFinal);
			
			return codigoFinal;
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
}
