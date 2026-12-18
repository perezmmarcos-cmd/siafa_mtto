package hildebrando.framework.util;

public class MapeaWebServiceVida {
	
	public static  int getParentesco(int idParentesco){
		switch (idParentesco){
			case 1:
				return 3;
			case 2:
				return 6;
			case 3:
				return 2;
			case 4:
				return 1;
			case 5:
				return 21;
			case 6:
				return 22;
			case 7:
				return 34;
			case 8:
				return 20;	
				
				default:
					return 21;
		
		}
		
	}
	public static int getOcupacion(int idOcupacion){
		switch (idOcupacion){
			case 1:
				return 53;
			case 2:
				return 34;
			case 3:
				return 56;
			case 4:
				return 416;
			case 5:
				return 333;
			case 6:
				return 21;
			case 7:
				return 437;
			case 8:
				return 31;	
			case 9:
				return 219;
				
			case 10:
				return 435;
			case 11:
				return 10;
			case 12:
				return 214;
			case 13:
				return 23;
			case 14:
				return 223;
			case 15:
				return 218;
			case 16:
				return 432;
			case 17:
				return 222;
			case 18:
				return 10;
			case 19:
				return 312;
			case 20:
				return 333;
			case 21:
				return 55;
			case 22:
				return 210;
			case 23:
				return 228;
			case 24:
				return 29;
			case 25:
				return 219;
			case 26:
				return 338;
			case 27:
				return 327;
			case 28:
				return 10;
			case 29:
				return 217;
			case 30:
				return 39;
			case 31:
				return 412;
			case 32:
				return 321;
			case 33:
				return 336;
			case 34:
				return 10;
			case 35:
				return 10;
			default: 
					return 10;

		}
		
	}
}
