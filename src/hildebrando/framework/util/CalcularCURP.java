package hildebrando.framework.util;

public class CalcularCURP {

	
	/***************************************************************************
	 * Miguel Angel Chávez Avila - 20/12/2013
	 * * Calcula el CURP de una persona física menos los últimos dos digitos. 
	 * nombre = * Nombre(s) de la persona 
	 * apellidoPaterno = Apellido paterno de la persona 
	 * apellidoMaterno = Apellido materno de la persona 
	 * nombrefecha = Los die primeros caracteres del RFC 
	 * sexo = Sexo de la persona (M o H)
	 * entidad = Código Entidad Federativa
	 * Regresa el CURP como String *
	 **************************************************************************/

	static public String calcularCURP(String nombre, String apellidoPaterno, String apellidoMaterno, 
			String nombrefecha, String sexo, String entidad) {
		
		nombre = nombre.toUpperCase();
		sexo = sexo.toUpperCase();
	    String nombresLimpio = quitaNombre(nombre);
	    apellidoPaterno = apellidoPaterno.toUpperCase();
	    apellidoMaterno = apellidoMaterno.toUpperCase();
	    StringBuffer curp = new StringBuffer();
	    
	    //Inserción de iniciales (Apellido paterno, apellido materno y nombre) y fecha
	    curp.append(nombrefecha.substring(0, 10));
	    
	    //Inserción de la fecha
	    //curp.append(fecha.substring(6, 8) + fecha.substring(3, 5)+ fecha.substring(0, 2));
	    
	    //Inserción sexo
	    if(sexo.equals("F") || sexo.equals("M")){
	    	if(sexo.equals("F")){
	    		sexo = "M";	    	
	    	}else{
	    		sexo = "H";
	    	}
	    	curp.append(sexo);
	    }
	    else{
	    	//Error
	    }
	    
	    //TODO Buscar entidad en catalogo de estados
	    
	    //Inserción Entidad Federativa
	    String entFed = "";
	    if(entidad != null){
	    	entFed = entidad;
	    }
	     
	    /*switch (entidad){
	    	case 1: entFed = "AS";
	    	break;
	    	case 2: entFed = "BC";
	    	break;
	    	case 3: entFed = "BS";
	    	break;
	    	case 4: entFed = "CC";
	    	break;
	    	case 5: entFed = "CL";
	    	break;
	    	case 6: entFed = "CM";
	    	break;
	    	case 7: entFed = "CS";
	    	break;
	    	case 8: entFed = "CH";
	    	break;
	    	case 9: entFed = "DF";
	    	break;
	    	case 10: entFed = "DG";
	    	break;
	    	case 11: entFed = "GT";
	    	break;
	    	case 12: entFed = "GR";
	    	break;
	    	case 13: entFed = "HG";
	    	break;
	    	case 14: entFed = "JC";
	    	break;
	    	case 15: entFed = "MC";
	    	break;
	    	case 16: entFed = "MN";
	    	break;
	    	case 17: entFed = "MS";
	    	break;
	    	case 18: entFed = "NT";
	    	break;
	    	case 19: entFed = "NL";
	    	break;
	    	case 20: entFed = "OC";
	    	break;
	    	case 21: entFed = "PL";
	    	break;
	    	case 22: entFed = "QT";
	    	break;
	    	case 23: entFed = "QR";
	    	break;
	    	case 24: entFed = "SP";
	    	break;
	    	case 25: entFed = "SL";
	    	break;
	    	case 26: entFed = "SR";
	    	break;
	    	case 27: entFed = "TC";
	    	break;
	    	case 28: entFed = "TS";
	    	break;
	    	case 29: entFed = "TL";
	    	break;
	    	case 30: entFed = "VZ";
	    	break;
	    	case 31: entFed = "YN";
	    	break;
	    	case 32: entFed = "ZS";
	    	break;
	    	default: entFed = "invalido";
	    	break;
	    }*/
	    if(!entFed.equals("invalido") && !entFed.equals("")){
	    	curp.append(entFed);
	    }
	    else{
	    	//Error
	    }
	    
	    //Inserción primeras consonantes internas de apellidos y de nombre
		//Apellido Paterno
	    curp.append(reglasConsonantesInternas(apellidoPaterno));
	    //Apellido Materno
	    curp.append(reglasConsonantesInternas(apellidoMaterno));
	    //Nombre(s)
	    curp.append(reglasConsonantesInternas(nombresLimpio));
	    
	    //Homonimia y duplicidad (Por ahora llevará un cero)
	    curp.append("0");
	    
	    //Algoritmo para calcular dígito verificador
	    String preCurp = curp.toString();
	    if(preCurp.length() < 17){
	    	//ERROR
	    }
	    else{
	    	curp.append(calculaDigVer(preCurp));
	    }
	    	
	    
	    String curpFinal = curp.toString();
	    
		return curpFinal;
	}		
	
	private static String calculaDigVer(String preCurp) {
		// TODO Auto-generated method stub
		/*char[]s = new char[37];
		s[0] = '0';	s[1] = '1';	s[2] = '2';	s[3] = '3';	s[4] = '4';	s[5] = '5';	s[6] = '6';	s[7] = '7';	s[8] = '8';	s[9] = '9';
		s[10] = 'A'; s[11] = 'B'; s[12] = 'C'; s[13] = 'D'; s[14] = 'E'; s[15] = 'F'; s[16] = 'G'; s[17] = 'H'; s[18] = 'I'; s[19] = 'J';
		s[20] = 'K'; s[21] = 'L'; s[22] = 'M'; s[23] = 'N'; s[24] = '-'; s[25] = 'O'; s[26] = 'P'; s[27] = 'Q'; s[28] = 'R'; s[29] = 'S';
		s[30] = 'T'; s[31] = 'U'; s[32] = 'V'; s[33] = 'W'; s[34] = 'X'; s[35] = 'Y'; s[36] = 'Z';*/
		
		char letra;
		String posicion = "";
		String acumulado = "";
		String resultado;
		int i = 0;
		int valores = 0;
		int suma = 0;
		int residuo = 0;
		for(int n = 0; n<preCurp.length(); n++){
			letra = preCurp.charAt(n);
			//System.out.println("Caracter: "+letra);
			posicion += asignaValor(letra);
		}
		//System.out.println("Posición: "+posicion);
		//Sumatoria de valores
		for (int m = 0; m<17; m++){ 
			acumulado = posicion.substring(i, i+2);
			valores = Integer.parseInt(acumulado) * (18-m);
			suma = suma + valores;
			//System.out.println("Valores seccionados: "+acumulado);
			//System.out.println("Valores sumados: "+suma);
			//acumulado += 
			i= i+2;
			valores = 0;
		}
		
		residuo = suma % 10;
		//System.out.println("Residuo: "+residuo);
		
		if(residuo == 0){
			residuo = 0;
			resultado = Integer.toString(residuo);
			return resultado;
			
		}
		else{
			residuo = 10 - residuo;
			resultado = Integer.toString(residuo);
			return resultado;
			
		}
		
	}

	static String asignaValor(char letra) {
		// TODO Auto-generated method stub
		String resultado;
		switch(letra){
        case '0':
            resultado = "00";
            break;
        case '1':
        	resultado = "01";
            break;
        case '2':
        	resultado = "02";
            break;
        case '3':
        	resultado = "03";
            break;
        case '4':
        	resultado = "04";
            break;
        case '5':
        	resultado = "05";
            break;
        case '6':
        	resultado = "06";
            break;
        case '7':
        	resultado = "07";
            break;
        case '8':
        	resultado = "08";
            break;
        case '9':
        	resultado = "09";
            break;
        case 'A':
        	resultado = "10";
            break;
        case 'B':
        	resultado = "11";
            break;
        case 'C':
        	resultado = "12";
            break;
        case 'D':
        	resultado = "13";
            break;
        case 'E':
        	resultado = "14";
            break;
        case 'F':
        	resultado = "15";
            break;
        case 'G':
        	resultado = "16";
            break;
        case 'H':
        	resultado = "17";
            break;          
        case 'I':
        	resultado = "18";
            break;
        case 'J':
        	resultado = "19";
            break;
        case 'K':
        	resultado = "20";
            break;
        case 'L':
        	resultado = "21";
            break;
        case 'M':
        	resultado = "22";
            break;
        case 'N':
        	resultado = "23";
            break;
        case '-':
        	resultado = "24";
            break;
        case 'O':
        	resultado = "25";
            break;
        case 'P':
        	resultado = "26";
            break;
        case 'Q':
        	resultado = "27";
            break;
        case 'R':
        	resultado = "28";
            break;
        case 'S':
        	resultado = "29";
            break;
        case 'T':
        	resultado = "30";
            break;
        case 'U':
        	resultado = "31";
            break;
        case 'V':
        	resultado = "32";
            break;
        case 'W':
        	resultado = "33";
            break;
        case 'X':
        	resultado = "34";
            break;
        case 'Y':
        	resultado = "35";
            break;
        case 'Z':
        	resultado = "36";
            break;
        case '*':
        	resultado = "37";
            break;
        default:
        	resultado = "N";
        	break;
		}
		return resultado;		
	}

	static private String reglasConsonantesInternas(String cadena){
		
		String resultado = null;
		
		if(!cadena.equals("")){
			for(int n = 1; n<cadena.length(); n++){
				char letra = cadena.charAt(n);
				if(esVocal(letra).equals("S")){
					//No hace nada
				}
				else{
					resultado = cadena.substring(n, n+1);
					//Contiene letra 'Ñ'
					if(esEnie(letra)){
						resultado = "X";
					}
					else{
						resultado = cadena.substring(n, n+1);
					}
					break;
				}
			}
			if(resultado == null){
				resultado = "X";
			}
		}
		//Solo tiene un apellido
		else{
			resultado = "X";
		}
		
		return resultado;
	}
	
	//Método validación letra Ñ
	static boolean esEnie (char letra){
		switch(letra){
			case 'Ñ':
				return true;
			default:
				return false;
		}
	}
	
	//Método para determinar si un caracter es una vocal
	static String esVocal(char letra){
		String resultado;
		switch(letra){
        case 'A':
            resultado = "S";
            break;
        case 'E':
        	resultado = "S";
            break;
        case 'I':
        	resultado = "S";
            break;
        case 'O':
        	resultado = "S";
            break;
        case 'U':
        	resultado = "S";
            break;
        default:
        	resultado = "N";
        	break;
		}
		return resultado;
	}
	
	
	static private String quitaNombre(String nombre) {
		for (int i = 0; i < 10; i++) {
			nombre = nombre.replaceAll("^JOSE ", "").replaceAll("^MARIA ", "")
					.replaceAll("^J.", "").replaceAll("^J", "")
					.replaceAll("^MA. ", "").replaceAll("^MA ", "")
					.replaceAll("^DE ", "").replaceAll("^LA ", "")
					.replaceAll("^DA ", "").replaceAll("^DAS ", "")
					.replaceAll("^DEL ", "").replaceAll("^DER ", "")
					.replaceAll("^DI ", "").replaceAll("^DIE ", "")
					.replaceAll("^DD ", "").replaceAll("^EL ", "")
					.replaceAll("^LE ", "").replaceAll("^LES ", "")
					.replaceAll("^LAS ", "").replaceAll("^MC ", "")
					.replaceAll("^VON ", "").replaceAll("^DEL ", "")
					.replaceAll("^LOS ", "").replaceAll("^Y ", "")
					.replaceAll("^MAC ", "").replaceAll("^VAN ", "");
		}
		
		return nombre;
	}
	
}
