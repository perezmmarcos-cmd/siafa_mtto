package hildebrando.framework.util;

import java.util.Hashtable;

import finanmadrid.comun.dominio.Str;

@SuppressWarnings("unchecked")
public class CalcularRFC {
	/***************************************************************************
	 * * Calcula el RFC de una persona física su homoclave incluida. * nombre =
	 * Nombre(s) de la persona * apellidoPaterno = Apellido paterno de la
	 * persona * apellidoMaterno = Apellido materno de la persona * fecha =
	 * Fecha en formato dd/MM/yy (12/10/68) Regresa el RFC como String *
	 **************************************************************************/

	static public String calcularRFC(String nombre, String apellidoPaterno, String apellidoMaterno, String fecha) {
		String apellidoPaternoAux=apellidoPaterno;
		String apellidoMaternoAux=apellidoMaterno;
		String nombreAux=nombre;
		if(!nombre.equals(" ")  && !apellidoPaterno.equals(" ") && !apellidoMaterno.equals(" "))
	{
		
		int opcion=apellidoPaterno.length();
if(opcion==1 || opcion==2)
{
	
	
			int noVocal=0, siVocal=0;
			int bandera=0;
			///////////////////////para tomar los apellidoPaterno sin vocales
			char vector[]=apellidoPaterno.toCharArray();
			for(int i=0; i<vector.length; i++){
				if(vector[i] == 'A' || vector[i] == 'E' || vector[i] == 'I' || vector[i] == 'O' || vector[i] == 'U')
				{
					siVocal=11;
				}

			}

			
			//////////////////////////////////////////////////////////////////
			
			boolean ban=false;
			String puntoo=nombre.substring(0,3);
			String nombre1="";
			if(puntoo.equals("A. ") || puntoo.equals("B. ") || puntoo.equals("C. ") || puntoo.equals("D. ") || puntoo.equals("E. ") || puntoo.equals("F. ") ||  
			   puntoo.equals("G. ") || puntoo.equals("H. ") || puntoo.equals("I. ") || puntoo.equals("J. ") || puntoo.equals("J. ") || puntoo.equals("L. ") ||
			   puntoo.equals("M. ") || puntoo.equals("N.") || puntoo.equals("Ñ. ") || puntoo.equals("O. ") || puntoo.equals("P. ") || puntoo.equals("Q. ") ||
			   puntoo.equals("R. ") || puntoo.equals("S.") || puntoo.equals("T. ") || puntoo.equals("U. ") || puntoo.equals("V. ") || puntoo.equals("W. ") ||
			   puntoo.equals("X. ") || puntoo.equals("Y. ") || puntoo.equals("Z. ") )
			   {
				nombre1=nombre.substring(3,nombre.length());
				bandera=1;
				ban=true;
			   }
			//PARA ATRAPAR EL ".EJEMPLO" DEL RFC
			String nombre2="";
			String cadena=nombre.substring(0,1);
			if(cadena.equals(".") && ban==false)
			{	
			nombre2=nombre.substring(1,nombre.length());
			bandera=2;
			} 
			//PARA SOLO LETRAS INDEPENDIENTES ".J" y ".M"
			String indep=nombre.substring(0,2);
			String nombre3="";
			if(indep.equals("J.") || indep.equals("M."))
			{
				nombre3=nombre.substring(0,nombre.length());
				bandera=3;
			}
			//PARA ACEPTAR 'JOSE' MARIA Y 'MARIA' JOSE
			String cadenajm=nombre;
			int vmaria=0, vjose=0;
			if(nombre.equals("JOSE MARIA"))
			{
				cadenajm=nombre.substring(0,4);
				//bandera=4; 
				vjose=11;
			}
			String cadenamj=nombre;
			if( nombre.equals("MARIA JOSE") )
			{
				cadenamj=nombre.substring(0,5);
				//bandera=5;
				vmaria=22;
			}

			nombre = nombre.toUpperCase();
		    String nombreLimpio = quitaNombre(nombre);
		    apellidoPaterno = apellidoPaterno.toUpperCase();
		    apellidoMaterno = apellidoMaterno.toUpperCase();
		    StringBuffer rfc = new StringBuffer();
		    ////////determinar si el campo tiene o no espacios en apellido
		    int ele1,ele2,ele3;
		    int conta=0;
			ele1=apellidoPaterno.indexOf(' ',0);
			ele2=apellidoPaterno.indexOf(' ',0);
			ele3=apellidoPaterno.indexOf(' ',0);
			if(ele1==2 || ele2==5 || ele3==6){
	    		conta=1;
	    	}else{
	    		conta=2;
	    	}
			/////cuando ek ekkkkk 
			String ap=apellidoPaterno.substring(0, 1);
			String ap2=apellidoPaterno.substring(1, apellidoPaterno.length());

			
	/////////ppp/////
			int cc1=0,cc2=0,cc3=0,cc4=0,cc5=0;
			char vv[]=ap.toCharArray();
			for(int i=0; i<vv.length; i++){
				if(vv[i] == 'A' )
				{
					cc1++;
					
				}
			}	
				char vv1[]=ap2.toCharArray();
				for(int w=0; w<vv1.length; w++){
					if(vv1[w] == 'E' )
					{
						cc2++;
					}
				}		
					char vv2[]=ap2.toCharArray();
					for(int a=0; a<vv2.length; a++){
						if(vv2[a] == 'I' )
						{
							cc3++;
						}
					}
						char vv3[]=ap2.toCharArray();
						for(int q=0; q<vv3.length; q++){
							if(vv3[q] == 'O' )
							{
								cc4++;
							}		
						}
							char vv4[]=ap2.toCharArray();
							for(int r=0; r<vv4.length; r++){
								if(vv4[r] == 'U' )
								{
									cc5++;
								}
	        		        }
	////////ppp//////	
			
			int c1=0,c2=0,c3=0,c4=0,c5=0;
			char v[]=ap2.toCharArray();
			

			
			for(int i=0; i<v.length; i++){
				if(v[i] == 'A' )
				{
					c1++;
					
				}
			}	
				char v1[]=ap2.toCharArray();
				for(int w=0; w<v1.length; w++){
					if(v1[w] == 'E' )
					{
						c2++;
					}
				}		
					char v2[]=ap2.toCharArray();
					for(int a=0; a<v2.length; a++){
						if(v2[a] == 'I' )
						{
							c3++;
						}
					}
						char v3[]=ap2.toCharArray();
						for(int q=0; q<v3.length; q++){
							if(v3[q] == 'O' )
							{
								c4++;
							}		
						}
							char v4[]=ap2.toCharArray();
							for(int r=0; r<v4.length; r++){
								if(v4[r] == 'U' )
								{
									c5++;
								}
	        		        }
							
		/////////////////////////////////////////---------------------------------->
		if(siVocal==11)	  
		{
			
		    if(conta==2){
				nombre.trim();
				apellidoPaterno = apellidoPaterno.trim();
				apellidoMaterno = apellidoMaterno.trim();
				apellidoPaterno = quitarArticulos(apellidoPaterno);
				apellidoMaterno = quitarArticulos(apellidoMaterno);
				


				rfc.append(apellidoPaterno.substring(0, 1));
				for ( int i = 1; i < apellidoPaterno.length(); i++){
				char c = apellidoPaterno.charAt(i);
				if (esVocal(c)) {
				rfc.append(c);
				break;
				}
				}
				bandera=7; 
		
				  if(vjose==11)
				  {

					bandera=44; 
				  }
				  if(vmaria==22)
				  {

					  bandera=55; 
			      }

				
		    	
		    }
		/////////////////////////////////////////
			boolean cc=false;
			int ee;
		    if(conta==1){
		    	
				nombre.trim();
				apellidoPaterno = apellidoPaterno.trim();
				apellidoMaterno = apellidoMaterno.trim();
				apellidoPaterno = quitarArticulos(apellidoPaterno);
				apellidoMaterno = quitarArticulos(apellidoMaterno);
				rfc.append(apellidoPaterno.substring(0, 1));
				// para saber si un apellido Paterno compuesto tiene dos o mas letras
				ee=apellidoPaterno.length();
				if(ee==1 || ee==2)
				{
					if(vjose==11){
						bandera=44;
						cc=true; 			
						
					}if(vmaria==22){
						bandera=55;
						cc=true;			
					}if(vjose==0 && vmaria==0){
						bandera=7;			
					}
					
				}
				if(ee>2){
					
					for ( int i = 1; i < apellidoPaterno.length(); i++){
					char c = apellidoPaterno.charAt(i);
					if (esVocal(c)) {
					rfc.append(c);
					break;
					}
					}
					  if(vjose==11){
							bandera=4; 
					 }if(vmaria==22){
							bandera=5; 
					}			
				}

		    }
		}//fin if siVocal
		/////////////////////////////////////
		/////////////////////////////////////
		//////////////////////////////////////
		/////////////////////////////////////
		if(siVocal != 11)
		{
			
			
		    if(conta==2){
				nombre.trim();
				apellidoPaterno = apellidoPaterno.trim();
				apellidoMaterno = apellidoMaterno.trim();
				apellidoPaterno = quitarArticulos(apellidoPaterno);
				apellidoMaterno = quitarArticulos(apellidoMaterno);
				rfc.append(apellidoPaterno.substring(0, 2));//
				/*for ( int i = 1; i < apellidoPaterno.length(); i++){
				char c = apellidoPaterno.charAt(i);
				if (esVocal(c)) {
				rfc.append(c);
				break;
				}
				}*/
				if(vjose==11){
					bandera=4; 
				}if(vmaria==22){
					bandera=5; 
				}if(vjose==0 && vmaria==0){
					bandera=0;  
				}

		    }
		/////////////////////////////////////////
			boolean cc=false;
			int ee;
		    if(conta==1){
				nombre.trim();
				apellidoPaterno = apellidoPaterno.trim();
				apellidoMaterno = apellidoMaterno.trim();
				apellidoPaterno = quitarArticulos(apellidoPaterno);
				apellidoMaterno = quitarArticulos(apellidoMaterno);
				rfc.append(apellidoPaterno.substring(0, 1));//
				// para saber si un apellido Paterno compuesto tiene dos o mas letras
				ee=apellidoPaterno.length();
				if(ee==1 || ee==2)
				{
					if(vjose==11){
						bandera=44;
						cc=true; 			
						
					}if(vmaria==22){
						bandera=55;
						cc=true;			
						
					}
				}
				if(ee>2){
					
					for ( int i = 1; i < apellidoPaterno.length(); i++){
					char c = apellidoPaterno.charAt(i);
					if (esVocal(c)) {
					rfc.append(c);
					break;
					}
					}
					  if(vjose==11){
							bandera=4; 
					 }if(vmaria==22){
							bandera=5; 
					}/*if(cc=false){
						bandera=7;			System.out.println("333333");
					}*/				
				}

		    }	
			
		}
		/////////////////////////////////////////
		rfc.append(apellidoMaterno.substring(0, 1));		
		rfc.append(nombreLimpio.substring(2, 2));
		nombre=quitaNombre(nombre);
		if(bandera==7)
		{
			

			rfc.append(nombre.substring(0,2));
		}
		if(bandera == 0)
		{
			

			rfc.append(nombre.substring(0,1));
		}
		if(bandera ==1)
		{

			nombre=nombre1;
		rfc.append(nombre.substring(0,1));
		}
		if(bandera ==2)
		{
		nombre=nombre2;
		rfc.append(nombre.substring(0,1));
		}
		if(bandera ==3)
		{
		nombre=nombre3;
		
		rfc.append(nombre.substring(0,1));
		}
		if(bandera==4)
		{
			nombre=cadenajm;
			
			rfc.append(nombre.substring(0,1));
			}
		if(bandera==5)
		{
			nombre=cadenamj;
			rfc.append(nombre.substring(0,1));
		}
		if(bandera==44)
		{
			nombre=cadenajm;
			
			rfc.append(nombre.substring(0,2));
			}
		if(bandera==55)
		{
			nombre=cadenamj;
			rfc.append(nombre.substring(0,2));
		}	
		rfc.append(fecha.substring(6, 8) + fecha.substring(3, 5)+ fecha.substring(0, 2));
		String rfc2=rfc.substring(0, 4);
		if(		rfc2.equals("BACA")  ||
				rfc2.equals("BAKA")  ||
				rfc2.equals("BUEI")  ||
				rfc2.equals("BUEY")  ||
				rfc2.equals("CACA")  ||
				rfc2.equals("CACO")  ||
				rfc2.equals("CAGA")  ||
				rfc2.equals("CAGO")  ||
				rfc2.equals("CAKA")  ||
				rfc2.equals("CAKO")  ||
				rfc2.equals("COGE")  ||
				rfc2.equals("COGI")  ||
				rfc2.equals("COJA")  ||
				rfc2.equals("COJE")  ||
				rfc2.equals("COJI")  ||
				rfc2.equals("COJO")  ||
				rfc2.equals("COLA")  ||
				rfc2.equals("CULO")  ||
				rfc2.equals("FALO")  ||
				rfc2.equals("FETO")  ||
				rfc2.equals("GETA")  ||
				rfc2.equals("GUEI")  ||
				rfc2.equals("GUEY")  ||
				rfc2.equals("JETA")  ||
				rfc2.equals("JOTO")  ||
				rfc2.equals("KACA")  ||
				rfc2.equals("KACO")  ||
				rfc2.equals("KAGA")  ||
				rfc2.equals("KAGO")  ||
				rfc2.equals("KAKA")  ||
				rfc2.equals("KAKO")  ||
				rfc2.equals("KOGE")  ||
				rfc2.equals("KOGI")  ||
				rfc2.equals("KOJA")  ||
				rfc2.equals("KOJE")  ||
				rfc2.equals("KOJI")  ||
				rfc2.equals("KOJO")  ||
				rfc2.equals("KOLA")  ||
				rfc2.equals("KULO")  ||
				rfc2.equals("LILO")  ||
				rfc2.equals("LOCA")  ||
				rfc2.equals("LOCO")  ||
				rfc2.equals("LOKA")  ||
				rfc2.equals("LOKO")  ||
				rfc2.equals("MAME")  ||
				rfc2.equals("MAMO")  ||
				rfc2.equals("MEAR")  ||
				rfc2.equals("MEAS")  ||
				rfc2.equals("MEON")  ||
				rfc2.equals("MIAR")  ||
				rfc2.equals("MION")  ||
				rfc2.equals("MOCO")  ||
				rfc2.equals("MOKO")  ||
				rfc2.equals("MULA")  ||
				rfc2.equals("MULO")  ||
				rfc2.equals("NACA")  ||
				rfc2.equals("NACO")  ||
				rfc2.equals("PEDA")  ||
				rfc2.equals("PEDO")  ||
				rfc2.equals("PENE")  ||
				rfc2.equals("PIPI")  ||
				rfc2.equals("PITO")  ||
				rfc2.equals("POPO")  ||
				rfc2.equals("PUTA")  ||
				rfc2.equals("PUTO")  ||
				rfc2.equals("QULO")  ||
				rfc2.equals("RATA")  ||
				rfc2.equals("ROBA")  ||
				rfc2.equals("ROBE")  ||
				rfc2.equals("ROBO")  ||
				rfc2.equals("RUIN")  ||
				rfc2.equals("SENO")  ||
				rfc2.equals("TETA")  ||
				rfc2.equals("VACA")  ||
				rfc2.equals("VAGA")  ||
				rfc2.equals("VAGO")  ||
				rfc2.equals("VAKA")  ||
				rfc2.equals("VUEI")  ||
				rfc2.equals("VUEY")  ||
				rfc2.equals("WUEI")  ||
				rfc2.equals("WUEY") 
		 )
		{
	        rfc.setCharAt(3,'X');
		}
		calcularHomoclave(apellidoPaternoAux + " " + apellidoMaternoAux + " " + nombreAux, rfc);
		return rfc.toString();	
}
		
		
		
if(opcion != 0 || opcion != 1 || opcion != 2)
{
	
		
		int noVocal=0, siVocal=0;
		int bandera=0;
		///////////////////////para tomar los apellidoPaterno sin vocales
		char vector[]=apellidoPaterno.toCharArray();
		for(int i=0; i<vector.length; i++){
			if(vector[i] == 'A' || vector[i] == 'E' || vector[i] == 'I' || vector[i] == 'O' || vector[i] == 'U')
			{
				siVocal=11;
			}

		}

		
		//////////////////////////////////////////////////////////////////
		
		boolean ban=false;
		String puntoo=nombre.substring(0,3);
		String nombre1="";
		if(puntoo.equals("A. ") || puntoo.equals("B. ") || puntoo.equals("C. ") || puntoo.equals("D. ") || puntoo.equals("E. ") || puntoo.equals("F. ") ||  
		   puntoo.equals("G. ") || puntoo.equals("H. ") || puntoo.equals("I. ") || puntoo.equals("J. ") || puntoo.equals("J. ") || puntoo.equals("L. ") ||
		   puntoo.equals("M. ") || puntoo.equals("N.") || puntoo.equals("Ñ. ") || puntoo.equals("O. ") || puntoo.equals("P. ") || puntoo.equals("Q. ") ||
		   puntoo.equals("R. ") || puntoo.equals("S.") || puntoo.equals("T. ") || puntoo.equals("U. ") || puntoo.equals("V. ") || puntoo.equals("W. ") ||
		   puntoo.equals("X. ") || puntoo.equals("Y. ") || puntoo.equals("Z. ") )
		   {
			nombre1=nombre.substring(3,nombre.length());
			bandera=1;
			ban=true;
		   }
		//PARA ATRAPAR EL ".EJEMPLO" DEL RFC
		String nombre2="";
		String cadena=nombre.substring(0,1);
		if(cadena.equals(".") && ban==false)
		{	
		nombre2=nombre.substring(1,nombre.length());
		bandera=2;
		} 
		//PARA SOLO LETRAS INDEPENDIENTES ".J" y ".M"
		String indep=nombre.substring(0,2);
		String nombre3="";
		if(indep.equals("J.") || indep.equals("M."))
		{
			nombre3=nombre.substring(0,nombre.length());
			bandera=3;
		}
		//PARA ACEPTAR 'JOSE' MARIA Y 'MARIA' JOSE
		String cadenajm=nombre;
		int vmaria=0, vjose=0;
		if(nombre.equals("JOSE MARIA"))
		{
			cadenajm=nombre.substring(0,4);
			//bandera=4; 
			vjose=11;
		}
		String cadenamj=nombre;
		if( nombre.equals("MARIA JOSE") )
		{
			cadenamj=nombre.substring(0,5);
			//bandera=5;
			vmaria=22;
		}

		nombre = nombre.toUpperCase();
	    String nombreLimpio = quitaNombre(nombre);
	    apellidoPaterno = apellidoPaterno.toUpperCase();
	    apellidoMaterno = apellidoMaterno.toUpperCase();
	    StringBuffer rfc = new StringBuffer();
	    ////////determinar si el campo tiene o no espacios en apellido
	    int ele1,ele2,ele3;
	    int conta=0;
		ele1=apellidoPaterno.indexOf(' ',0);
		ele2=apellidoPaterno.indexOf(' ',0);
		ele3=apellidoPaterno.indexOf(' ',0);
		if(ele1==2 || ele2==5 || ele3==6){
    		conta=1;
    	}else{
    		conta=2;
    	}

		
		/////cuando ekkkkkk 
		String ap=apellidoPaterno.substring(0, 1);
		int cc1=0,cc2=0,cc3=0,cc4=0,cc5=0;
		char vv[]=ap.toCharArray();
		for(int i=0; i<vv.length; i++){
			if(vv[i] == 'A' )
			{
				cc1++;
				
			}
		}	
			char vv1[]=ap.toCharArray();
			for(int w=0; w<vv1.length; w++){
				if(vv1[w] == 'E' )
				{
					cc2++;
				}
			}		
				char vv2[]=ap.toCharArray();
				for(int a=0; a<vv2.length; a++){
					if(vv2[a] == 'I' )
					{
						cc3++;
					}
				}
					char vv3[]=ap.toCharArray();
					for(int q=0; q<vv3.length; q++){
						if(vv3[q] == 'O' )
						{
							cc4++;
						}		
					}
						char vv4[]=ap.toCharArray();
						for(int r=0; r<vv4.length; r++){
							if(vv4[r] == 'U' )
							{
								cc5++;
							}
        		        }
////////ppp//////	
		String ap2=apellidoPaterno.substring(1, apellidoPaterno.length());
		
		int c1=0,c2=0,c3=0,c4=0,c5=0;
		char v[]=ap2.toCharArray();
		for(int i=0; i<v.length; i++){
			if(v[i] == 'A' )
			{
				c1++;
				
			}
		}	
			char v1[]=ap2.toCharArray();
			for(int w=0; w<v1.length; w++){
				if(v1[w] == 'E' )
				{
					c2++;
				}
			}		
				char v2[]=ap2.toCharArray();
				for(int a=0; a<v2.length; a++){
					if(v2[a] == 'I' )
					{
						c3++;
					}
				}
					char v3[]=ap2.toCharArray();
					for(int q=0; q<v3.length; q++){
						if(v3[q] == 'O' )
						{
							c4++;
						}		
					}
						char v4[]=ap2.toCharArray();
						for(int r=0; r<v4.length; r++){
							if(v4[r] == 'U' )
							{
								c5++;
							}
        		        }
	//int indic=0;				
	/////////////////////////////////////////---------------------------------->
	if(siVocal==11)	  
	{
		
	    if(conta==2){
			nombre.trim();
			apellidoPaterno = apellidoPaterno.trim();
			apellidoMaterno = apellidoMaterno.trim();
			apellidoPaterno = quitarArticulos(apellidoPaterno);
			apellidoMaterno = quitarArticulos(apellidoMaterno);
			
			
			if(/*vjose==0 && vmaria==0 && */(c1==0 && c2==0 && c3==0 && c4==0 && c5==0) && (cc1==1 || cc2==1 || cc3==1 || cc4==1 || cc5==1)){
				rfc.append(apellidoPaterno.substring(0, 2));
				
			    
			}


			
			  else{
			rfc.append(apellidoPaterno.substring(0, 1));
			for ( int i = 1; i < apellidoPaterno.length(); i++){
			char c = apellidoPaterno.charAt(i);
			if (esVocal(c)) {
			rfc.append(c);
			break;
			}
			}
			}//fin else
			      if(vjose==11 )
				  {
					  bandera=4; 
				  }
				  if(vmaria==22)
				  {
					  bandera=5; 
				  }
			  
	    	
	    }
	/////////////////////////////////////////
		boolean cc=false;
		int ee;
	    if(conta==1){
	    	
			nombre.trim();
			apellidoPaterno = apellidoPaterno.trim();
			apellidoMaterno = apellidoMaterno.trim();
			apellidoPaterno = quitarArticulos(apellidoPaterno);
			apellidoMaterno = quitarArticulos(apellidoMaterno);
			rfc.append(apellidoPaterno.substring(0, 1));
			// para saber si un apellido Paterno compuesto tiene dos o mas letras---------------------------------------------------->>>>>>>>>>>>
			ee=apellidoPaterno.length();
			if(ee==1 || ee==2)
			{
				if(vjose==11){
					bandera=44;
					cc=true; 			
					
				}if(vmaria==22){
					bandera=55;
					cc=true;			
				}if(vjose==0 && vmaria==0){
					bandera=7;			
				}
				
			}
			if(ee>2){
				
				for ( int i = 1; i < apellidoPaterno.length(); i++){
				char c = apellidoPaterno.charAt(i);
				if (esVocal(c)) {
				rfc.append(c);
				break;
				}
				}
				  if(vjose==11){
						bandera=4; 
				 }if(vmaria==22){
						bandera=5; 
				}			
			}

	    }
	}//fin if siVocal
	/////////////////////////////////////
	/////////////////////////////////////
	//////////////////////////////////////
	/////////////////////////////////////
	if(siVocal != 11)
	{
		
		
	    if(conta==2){
			nombre.trim();
			apellidoPaterno = apellidoPaterno.trim();
			apellidoMaterno = apellidoMaterno.trim();
			apellidoPaterno = quitarArticulos(apellidoPaterno);
			apellidoMaterno = quitarArticulos(apellidoMaterno);
			rfc.append(apellidoPaterno.substring(0, 2));//
			/*for ( int i = 1; i < apellidoPaterno.length(); i++){
			char c = apellidoPaterno.charAt(i);
			if (esVocal(c)) {
			rfc.append(c);
			break;
			}
			}*/
			if(vjose==11){
				bandera=4; 
			}if(vmaria==22){
				bandera=5; 
			}if(vjose==0 && vmaria==0){
				bandera=0;  
			}

			
	    	
	    }
	/////////////////////////////////////////
		boolean cc=false;
		int ee;
	    if(conta==1){
			nombre.trim();
			apellidoPaterno = apellidoPaterno.trim();
			apellidoMaterno = apellidoMaterno.trim();
			apellidoPaterno = quitarArticulos(apellidoPaterno);
			apellidoMaterno = quitarArticulos(apellidoMaterno);
			rfc.append(apellidoPaterno.substring(0, 1));//
			// para saber si un apellido Paterno compuesto tiene dos o mas letras
			ee=apellidoPaterno.length();
			if(ee==1 || ee==2)
			{
				if(vjose==11){
					bandera=44;
					cc=true; 			
					
				}if(vmaria==22){
					bandera=55;
					cc=true;			
					
				}
			}
			if(ee>2){
				
				for ( int i = 1; i < apellidoPaterno.length(); i++){
				char c = apellidoPaterno.charAt(i);
				if (esVocal(c)) {
				rfc.append(c);
				break;
				}
				}
				  if(vjose==11){
						bandera=4; 
				 }if(vmaria==22){
						bandera=5; 
				}/*if(cc=false){
					bandera=7;			
				}*/				
			}
	
	    }	
		
	}
	/////////////////////////////////////////
	rfc.append(apellidoMaterno.substring(0, 1));		
	rfc.append(nombreLimpio.substring(2, 2));
	nombre=quitaNombre(nombre);
	if(bandera==7)
	{
		

		rfc.append(nombre.substring(0,2));
	}
	if(bandera == 0)
	{
		

		rfc.append(nombre.substring(0,1));
	}
	if(bandera ==1)
	{

		nombre=nombre1;
	rfc.append(nombre.substring(0,1));
	}
	if(bandera ==2)
	{
	nombre=nombre2;
	rfc.append(nombre.substring(0,1));
	}
	if(bandera ==3)
	{
	nombre=nombre3;
	
	rfc.append(nombre.substring(0,1));
	}
	if(bandera==4)
	{
		nombre=cadenajm;
		
		rfc.append(nombre.substring(0,1));
		}
	if(bandera==5)
	{
		nombre=cadenamj;
		rfc.append(nombre.substring(0,1));
	}
	if(bandera==44)
	{
		nombre=cadenajm;
		
		rfc.append(nombre.substring(0,2));
		}
	if(bandera==55)
	{
		nombre=cadenamj;
		rfc.append(nombre.substring(0,2));
	}	
	rfc.append(fecha.substring(6, 8) + fecha.substring(3, 5)+ fecha.substring(0, 2));
	String rfc2=rfc.substring(0, 4);
	if(		rfc2.equals("BACA")  ||
			rfc2.equals("BAKA")  ||
			rfc2.equals("BUEI")  ||
			rfc2.equals("BUEY")  ||
			rfc2.equals("CACA")  ||
			rfc2.equals("CACO")  ||
			rfc2.equals("CAGA")  ||
			rfc2.equals("CAGO")  ||
			rfc2.equals("CAKA")  ||
			rfc2.equals("CAKO")  ||
			rfc2.equals("COGE")  ||
			rfc2.equals("COGI")  ||
			rfc2.equals("COJA")  ||
			rfc2.equals("COJE")  ||
			rfc2.equals("COJI")  ||
			rfc2.equals("COJO")  ||
			rfc2.equals("COLA")  ||
			rfc2.equals("CULO")  ||
			rfc2.equals("FALO")  ||
			rfc2.equals("FETO")  ||
			rfc2.equals("GETA")  ||
			rfc2.equals("GUEI")  ||
			rfc2.equals("GUEY")  ||
			rfc2.equals("JETA")  ||
			rfc2.equals("JOTO")  ||
			rfc2.equals("KACA")  ||
			rfc2.equals("KACO")  ||
			rfc2.equals("KAGA")  ||
			rfc2.equals("KAGO")  ||
			rfc2.equals("KAKA")  ||
			rfc2.equals("KAKO")  ||
			rfc2.equals("KOGE")  ||
			rfc2.equals("KOGI")  ||
			rfc2.equals("KOJA")  ||
			rfc2.equals("KOJE")  ||
			rfc2.equals("KOJI")  ||
			rfc2.equals("KOJO")  ||
			rfc2.equals("KOLA")  ||
			rfc2.equals("KULO")  ||
			rfc2.equals("LILO")  ||
			rfc2.equals("LOCA")  ||
			rfc2.equals("LOCO")  ||
			rfc2.equals("LOKA")  ||
			rfc2.equals("LOKO")  ||
			rfc2.equals("MAME")  ||
			rfc2.equals("MAMO")  ||
			rfc2.equals("MEAR")  ||
			rfc2.equals("MEAS")  ||
			rfc2.equals("MEON")  ||
			rfc2.equals("MIAR")  ||
			rfc2.equals("MION")  ||
			rfc2.equals("MOCO")  ||
			rfc2.equals("MOKO")  ||
			rfc2.equals("MULA")  ||
			rfc2.equals("MULO")  ||
			rfc2.equals("NACA")  ||
			rfc2.equals("NACO")  ||
			rfc2.equals("PEDA")  ||
			rfc2.equals("PEDO")  ||
			rfc2.equals("PENE")  ||
			rfc2.equals("PIPI")  ||
			rfc2.equals("PITO")  ||
			rfc2.equals("POPO")  ||
			rfc2.equals("PUTA")  ||
			rfc2.equals("PUTO")  ||
			rfc2.equals("QULO")  ||
			rfc2.equals("RATA")  ||
			rfc2.equals("ROBA")  ||
			rfc2.equals("ROBE")  ||
			rfc2.equals("ROBO")  ||
			rfc2.equals("RUIN")  ||
			rfc2.equals("SENO")  ||
			rfc2.equals("TETA")  ||
			rfc2.equals("VACA")  ||
			rfc2.equals("VAGA")  ||
			rfc2.equals("VAGO")  ||
			rfc2.equals("VAKA")  ||
			rfc2.equals("VUEI")  ||
			rfc2.equals("VUEY")  ||
			rfc2.equals("WUEI")  ||
			rfc2.equals("WUEY") 
	 )
	{
        rfc.setCharAt(3,'X');
	}
	calcularHomoclave(apellidoPaternoAux + " " + apellidoMaternoAux + " " + nombreAux, rfc);
	return rfc.toString();
}//fin else opcion	

}//fin opcion
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
		if(!nombre.equals(" ")  && apellidoPaterno.equals(" ") && !apellidoMaterno.equals(" "))
			
		//if(nombre != "" && apellidoPaterno == "" && apellidoMaterno !="" )
			{
		
		//materno lleno
		//PARA ATRAPAR EL ".J EJEMPLO" DEL RFC 
				if (!Str.tieneValor(apellidoPaterno)){
					apellidoPaterno=apellidoMaterno;
					}
				
		//int opcion=apellidoMaterno.length();
		int opcion=apellidoPaterno.length();
if(opcion==1 || opcion==2)
{
	
	
	
			int noVocal=0, siVocal=0;
			int bandera=0;
			///////////////////////para tomar los apellidoPaterno sin vocales
			char vector[]=apellidoPaterno.toCharArray();
			for(int i=0; i<vector.length; i++){
				if(vector[i] == 'A' || vector[i] == 'E' || vector[i] == 'I' || vector[i] == 'O' || vector[i] == 'U')
				{
					siVocal=11;
				}

			}

			
			//////////////////////////////////////////////////////////////////
			
			boolean ban=false;
			String puntoo=nombre.substring(0,3);
			String nombre1="";
			if(puntoo.equals("A. ") || puntoo.equals("B. ") || puntoo.equals("C. ") || puntoo.equals("D. ") || puntoo.equals("E. ") || puntoo.equals("F. ") ||  
			   puntoo.equals("G. ") || puntoo.equals("H. ") || puntoo.equals("I. ") || puntoo.equals("J. ") || puntoo.equals("J. ") || puntoo.equals("L. ") ||
			   puntoo.equals("M. ") || puntoo.equals("N.") || puntoo.equals("Ñ. ") || puntoo.equals("O. ") || puntoo.equals("P. ") || puntoo.equals("Q. ") ||
			   puntoo.equals("R. ") || puntoo.equals("S.") || puntoo.equals("T. ") || puntoo.equals("U. ") || puntoo.equals("V. ") || puntoo.equals("W. ") ||
			   puntoo.equals("X. ") || puntoo.equals("Y. ") || puntoo.equals("Z. ") )
			   {
				nombre1=nombre.substring(3,nombre.length());
				bandera=1;
				ban=true;
			   }
			//PARA ATRAPAR EL ".EJEMPLO" DEL RFC
			String nombre2="";
			String cadena=nombre.substring(0,1);
			if(cadena.equals(".") && ban==false)
			{	
			nombre2=nombre.substring(1,nombre.length());
			bandera=2;
			} 
			//PARA SOLO LETRAS INDEPENDIENTES ".J" y ".M"
			String indep=nombre.substring(0,2);
			String nombre3="";
			if(indep.equals("J.") || indep.equals("M."))
			{
				nombre3=nombre.substring(0,nombre.length());
				bandera=3;
			}
			//PARA ACEPTAR 'JOSE' MARIA Y 'MARIA' JOSE
			String cadenajm=nombre;
			int vmaria=0, vjose=0;
			if(nombre.equals("JOSE MARIA"))
			{
				cadenajm=nombre.substring(0,4);
				//bandera=4; 
				vjose=11;
			}
			String cadenamj=nombre;
			if( nombre.equals("MARIA JOSE") )
			{
				cadenamj=nombre.substring(0,5);
				//bandera=5;
				vmaria=22;
			}

			nombre = nombre.toUpperCase();
		    String nombreLimpio = quitaNombre(nombre);
		    apellidoPaterno = apellidoPaterno.toUpperCase();
		    apellidoMaterno = apellidoMaterno.toUpperCase();
		    StringBuffer rfc = new StringBuffer();
		    ////////determinar si el campo tiene o no espacios en apellido
		    int ele1,ele2,ele3;
		    int conta=0;
			ele1=apellidoPaterno.indexOf(' ',0);
			ele2=apellidoPaterno.indexOf(' ',0);
			ele3=apellidoPaterno.indexOf(' ',0);
			if(ele1==2 || ele2==5 || ele3==6){
	    		conta=1;
	    	}else{
	    		conta=2;
	    	}
			/////cuando ek ekkkkk 
			String ap=apellidoPaterno.substring(0, 1);
			String ap2=apellidoPaterno.substring(1, apellidoPaterno.length());

			
	/////////ppp/////
			int cc1=0,cc2=0,cc3=0,cc4=0,cc5=0;
			char vv[]=ap.toCharArray();
			for(int i=0; i<vv.length; i++){
				if(vv[i] == 'A' )
				{
					cc1++;
					
				}
			}	
				char vv1[]=ap2.toCharArray();
				for(int w=0; w<vv1.length; w++){
					if(vv1[w] == 'E' )
					{
						cc2++;
					}
				}		
					char vv2[]=ap2.toCharArray();
					for(int a=0; a<vv2.length; a++){
						if(vv2[a] == 'I' )
						{
							cc3++;
						}
					}
						char vv3[]=ap2.toCharArray();
						for(int q=0; q<vv3.length; q++){
							if(vv3[q] == 'O' )
							{
								cc4++;
							}		
						}
							char vv4[]=ap2.toCharArray();
							for(int r=0; r<vv4.length; r++){
								if(vv4[r] == 'U' )
								{
									cc5++;
								}
	        		        }
	////////ppp//////	
			
			int c1=0,c2=0,c3=0,c4=0,c5=0;
			char v[]=ap2.toCharArray();
			

			
			for(int i=0; i<v.length; i++){
				if(v[i] == 'A' )
				{
					c1++;
					
				}
			}	
				char v1[]=ap2.toCharArray();
				for(int w=0; w<v1.length; w++){
					if(v1[w] == 'E' )
					{
						c2++;
					}
				}		
					char v2[]=ap2.toCharArray();
					for(int a=0; a<v2.length; a++){
						if(v2[a] == 'I' )
						{
							c3++;
						}
					}
						char v3[]=ap2.toCharArray();
						for(int q=0; q<v3.length; q++){
							if(v3[q] == 'O' )
							{
								c4++;
							}		
						}
							char v4[]=ap2.toCharArray();
							for(int r=0; r<v4.length; r++){
								if(v4[r] == 'U' )
								{
									c5++;
								}
	        		        }
							
		/////////////////////////////////////////---------------------------------->
		if(siVocal==11)	  
		{
			
		    if(conta==2){
				nombre.trim();
				apellidoPaterno = apellidoPaterno.trim();
				apellidoMaterno = apellidoMaterno.trim();
				apellidoPaterno = quitarArticulos(apellidoPaterno);
				apellidoMaterno = quitarArticulos(apellidoMaterno);
				
			    


				rfc.append(apellidoPaterno.substring(0, 2));

				bandera=7; 
				//}
				  if(vjose==11)
				  {

					bandera=44; 
				  }
				  if(vmaria==22)
				  {

					  bandera=55; 
			      }

		    }
		/////////////////////////////////////////
			boolean cc=false;
			int ee;
		    if(conta==1){
		    	
				nombre.trim();
				apellidoPaterno = apellidoPaterno.trim();
				apellidoMaterno = apellidoMaterno.trim();
				apellidoPaterno = quitarArticulos(apellidoPaterno);
				apellidoMaterno = quitarArticulos(apellidoMaterno);
				rfc.append(apellidoPaterno.substring(0, 1));
				// para saber si un apellido Paterno compuesto tiene dos o mas letras
				ee=apellidoPaterno.length();
				if(ee==1 || ee==2)
				{
					if(vjose==11){
						bandera=44;
						cc=true; 			
						
					}if(vmaria==22){
						bandera=55;
						cc=true;			
					}if(vjose==0 && vmaria==0){
						bandera=7;			
					}
					
				}
				if(ee>2){
					
					for ( int i = 1; i < apellidoPaterno.length(); i++){
					char c = apellidoPaterno.charAt(i);
					if (esVocal(c)) {
					rfc.append(c);
					break;
					}
					}
					  if(vjose==11){
							bandera=4; 
					 }if(vmaria==22){
							bandera=5; 
					}			
				}

		    }
		}//fin if siVocal
		/////////////////////////////////////
		/////////////////////////////////////
		//////////////////////////////////////
		/////////////////////////////////////
		if(siVocal != 11)
		{
			
			
		    if(conta==2){
				nombre.trim();
				apellidoPaterno = apellidoPaterno.trim();
				apellidoMaterno = apellidoMaterno.trim();
				apellidoPaterno = quitarArticulos(apellidoPaterno);
				apellidoMaterno = quitarArticulos(apellidoMaterno);
				rfc.append(apellidoPaterno.substring(0, 2));//
				/*for ( int i = 1; i < apellidoPaterno.length(); i++){
				char c = apellidoPaterno.charAt(i);
				if (esVocal(c)) {
				rfc.append(c);
				break;
				}
				}*/
				if(vjose==11){
					bandera=44; 
				}if(vmaria==22){
					bandera=55; 
				}if(vjose==0 && vmaria==0){
					bandera=7;  
				}

		    }
		/////////////////////////////////////////
			boolean cc=false;
			int ee;
		    if(conta==1){
				nombre.trim();
				apellidoPaterno = apellidoPaterno.trim();
				apellidoMaterno = apellidoMaterno.trim();
				apellidoPaterno = quitarArticulos(apellidoPaterno);
				apellidoMaterno = quitarArticulos(apellidoMaterno);
				rfc.append(apellidoPaterno.substring(0, 1));//
				// para saber si un apellido Paterno compuesto tiene dos o mas letras
				ee=apellidoPaterno.length();
				if(ee==1 || ee==2)
				{
					if(vjose==11){
						bandera=44;
						cc=true; 			
						
					}if(vmaria==22){
						bandera=55;
						cc=true;			
						
					}
				}
				if(ee>2){
					
					for ( int i = 1; i < apellidoPaterno.length(); i++){
					char c = apellidoPaterno.charAt(i);
					if (esVocal(c)) {
					rfc.append(c);
					break;
					}
					}
					  if(vjose==11){
							bandera=4; 
					 }if(vmaria==22){
							bandera=5; 
					}/*if(cc=false){
						bandera=7;			System.out.println("333333");
					}*/				
				}

		    }	
			
		}
		/////////////////////////////////////////
		//rfc.append(apellidoMaterno.substring(0, 1));		
		rfc.append(nombreLimpio.substring(2, 2));
		nombre=quitaNombre(nombre);
		if(bandera==7)
		{
			

			rfc.append(nombre.substring(0,2));
		}
		if(bandera == 0)
		{
			

			rfc.append(nombre.substring(0,1));
		}
		if(bandera ==1)
		{

			nombre=nombre1;
		rfc.append(nombre.substring(0,1));
		}
		if(bandera ==2)
		{
		nombre=nombre2;
		rfc.append(nombre.substring(0,1));
		}
		if(bandera ==3)
		{
		nombre=nombre3;
		
		rfc.append(nombre.substring(0,1));
		}
		if(bandera==4)
		{
			nombre=cadenajm;
			
			rfc.append(nombre.substring(0,1));
			}
		if(bandera==5)
		{
			nombre=cadenamj;
			rfc.append(nombre.substring(0,1));
		}
		if(bandera==44)
		{
			nombre=cadenajm;
			
			rfc.append(nombre.substring(0,2));
			}
		if(bandera==55)
		{
			nombre=cadenamj;
			rfc.append(nombre.substring(0,2));
		}
			rfc.append(fecha.substring(6, 8) + fecha.substring(3, 5)+ fecha.substring(0, 2));
		String rfc2=rfc.substring(0, 4);
		if(		rfc2.equals("BACA")  ||
				rfc2.equals("BAKA")  ||
				rfc2.equals("BUEI")  ||
				rfc2.equals("BUEY")  ||
				rfc2.equals("CACA")  ||
				rfc2.equals("CACO")  ||
				rfc2.equals("CAGA")  ||
				rfc2.equals("CAGO")  ||
				rfc2.equals("CAKA")  ||
				rfc2.equals("CAKO")  ||
				rfc2.equals("COGE")  ||
				rfc2.equals("COGI")  ||
				rfc2.equals("COJA")  ||
				rfc2.equals("COJE")  ||
				rfc2.equals("COJI")  ||
				rfc2.equals("COJO")  ||
				rfc2.equals("COLA")  ||
				rfc2.equals("CULO")  ||
				rfc2.equals("FALO")  ||
				rfc2.equals("FETO")  ||
				rfc2.equals("GETA")  ||
				rfc2.equals("GUEI")  ||
				rfc2.equals("GUEY")  ||
				rfc2.equals("JETA")  ||
				rfc2.equals("JOTO")  ||
				rfc2.equals("KACA")  ||
				rfc2.equals("KACO")  ||
				rfc2.equals("KAGA")  ||
				rfc2.equals("KAGO")  ||
				rfc2.equals("KAKA")  ||
				rfc2.equals("KAKO")  ||
				rfc2.equals("KOGE")  ||
				rfc2.equals("KOGI")  ||
				rfc2.equals("KOJA")  ||
				rfc2.equals("KOJE")  ||
				rfc2.equals("KOJI")  ||
				rfc2.equals("KOJO")  ||
				rfc2.equals("KOLA")  ||
				rfc2.equals("KULO")  ||
				rfc2.equals("LILO")  ||
				rfc2.equals("LOCA")  ||
				rfc2.equals("LOCO")  ||
				rfc2.equals("LOKA")  ||
				rfc2.equals("LOKO")  ||
				rfc2.equals("MAME")  ||
				rfc2.equals("MAMO")  ||
				rfc2.equals("MEAR")  ||
				rfc2.equals("MEAS")  ||
				rfc2.equals("MEON")  ||
				rfc2.equals("MIAR")  ||
				rfc2.equals("MION")  ||
				rfc2.equals("MOCO")  ||
				rfc2.equals("MOKO")  ||
				rfc2.equals("MULA")  ||
				rfc2.equals("MULO")  ||
				rfc2.equals("NACA")  ||
				rfc2.equals("NACO")  ||
				rfc2.equals("PEDA")  ||
				rfc2.equals("PEDO")  ||
				rfc2.equals("PENE")  ||
				rfc2.equals("PIPI")  ||
				rfc2.equals("PITO")  ||
				rfc2.equals("POPO")  ||
				rfc2.equals("PUTA")  ||
				rfc2.equals("PUTO")  ||
				rfc2.equals("QULO")  ||
				rfc2.equals("RATA")  ||
				rfc2.equals("ROBA")  ||
				rfc2.equals("ROBE")  ||
				rfc2.equals("ROBO")  ||
				rfc2.equals("RUIN")  ||
				rfc2.equals("SENO")  ||
				rfc2.equals("TETA")  ||
				rfc2.equals("VACA")  ||
				rfc2.equals("VAGA")  ||
				rfc2.equals("VAGO")  ||
				rfc2.equals("VAKA")  ||
				rfc2.equals("VUEI")  ||
				rfc2.equals("VUEY")  ||
				rfc2.equals("WUEI")  ||
				rfc2.equals("WUEY") 
		 )
		{
	        rfc.setCharAt(3,'X');
		}
		
		calcularHomoclave(" " + apellidoMaternoAux + " " +  nombreAux, rfc);
		return rfc.toString();	
}
		
		
		
if(opcion != 0 || opcion != 1 || opcion != 2)
{
	
			
		if (!Str.tieneValor(apellidoPaterno)){
		apellidoPaterno=apellidoMaterno;
		}
		
		int noVocal=0, siVocal=0;
		int bandera=0;
		///////////////////////para tomar los apellidoPaterno sin vocales
		char vector[]=apellidoPaterno.toCharArray();
		for(int i=0; i<vector.length; i++){
			if(vector[i] == 'A' || vector[i] == 'E' || vector[i] == 'I' || vector[i] == 'O' || vector[i] == 'U')
			{
				siVocal=11;
			}

		}

		
		//////////////////////////////////////////////////////////////////
		
		boolean ban=false;
		String puntoo=nombre.substring(0,3);
		String nombre1="";
		if(puntoo.equals("A. ") || puntoo.equals("B. ") || puntoo.equals("C. ") || puntoo.equals("D. ") || puntoo.equals("E. ") || puntoo.equals("F. ") ||  
		   puntoo.equals("G. ") || puntoo.equals("H. ") || puntoo.equals("I. ") || puntoo.equals("J. ") || puntoo.equals("J. ") || puntoo.equals("L. ") ||
		   puntoo.equals("M. ") || puntoo.equals("N.") || puntoo.equals("Ñ. ") || puntoo.equals("O. ") || puntoo.equals("P. ") || puntoo.equals("Q. ") ||
		   puntoo.equals("R. ") || puntoo.equals("S.") || puntoo.equals("T. ") || puntoo.equals("U. ") || puntoo.equals("V. ") || puntoo.equals("W. ") ||
		   puntoo.equals("X. ") || puntoo.equals("Y. ") || puntoo.equals("Z. ") )
		   {
			nombre1=nombre.substring(3,nombre.length());
			bandera=1;
			ban=true;
		   }
		//PARA ATRAPAR EL ".EJEMPLO" DEL RFC
		String nombre2="";
		String cadena=nombre.substring(0,1);
		if(cadena.equals(".") && ban==false)
		{	
		nombre2=nombre.substring(1,nombre.length());
		bandera=2;
		} 
		//PARA SOLO LETRAS INDEPENDIENTES ".J" y ".M"
		String indep=nombre.substring(0,2);
		String nombre3="";
		if(indep.equals("J.") || indep.equals("M."))
		{
			nombre3=nombre.substring(0,nombre.length());
			bandera=3;
		}
		//PARA ACEPTAR 'JOSE' MARIA Y 'MARIA' JOSE
		String cadenajm=nombre;
		int vmaria=0, vjose=0;
		if(nombre.equals("JOSE MARIA"))
		{
			cadenajm=nombre.substring(0,4);
			//bandera=4; 
			vjose=11;
		}
		String cadenamj=nombre;
		if( nombre.equals("MARIA JOSE") )
		{
			cadenamj=nombre.substring(0,5);
			//bandera=5;
			vmaria=22;
		}

		nombre = nombre.toUpperCase();
	    String nombreLimpio = quitaNombre(nombre);
	    apellidoPaterno = apellidoPaterno.toUpperCase();
	    apellidoMaterno = apellidoMaterno.toUpperCase();
	    StringBuffer rfc = new StringBuffer();
	    ////////determinar si el campo tiene o no espacios en apellido
	    int ele1,ele2,ele3;
	    int conta=0;
		ele1=apellidoPaterno.indexOf(' ',0);
		ele2=apellidoPaterno.indexOf(' ',0);
		ele3=apellidoPaterno.indexOf(' ',0);
		if(ele1==2 || ele2==5 || ele3==6){
    		conta=1;
    	}else{
    		conta=2;
    	}

		
		/////cuando ekkkkkk 
		String ap=apellidoPaterno.substring(0, 1);
		int cc1=0,cc2=0,cc3=0,cc4=0,cc5=0;
		char vv[]=ap.toCharArray();
		for(int i=0; i<vv.length; i++){
			if(vv[i] == 'A' )
			{
				cc1++;
				
			}
		}	
			char vv1[]=ap.toCharArray();
			for(int w=0; w<vv1.length; w++){
				if(vv1[w] == 'E' )
				{
					cc2++;
				}
			}		
				char vv2[]=ap.toCharArray();
				for(int a=0; a<vv2.length; a++){
					if(vv2[a] == 'I' )
					{
						cc3++;
					}
				}
					char vv3[]=ap.toCharArray();
					for(int q=0; q<vv3.length; q++){
						if(vv3[q] == 'O' )
						{
							cc4++;
						}		
					}
						char vv4[]=ap.toCharArray();
						for(int r=0; r<vv4.length; r++){
							if(vv4[r] == 'U' )
							{
								cc5++;
							}
        		        }
////////ppp//////	
		String ap2=apellidoPaterno.substring(1, apellidoPaterno.length());
		
		int c1=0,c2=0,c3=0,c4=0,c5=0;
		char v[]=ap2.toCharArray();
		for(int i=0; i<v.length; i++){
			if(v[i] == 'A' )
			{
				c1++;
				
			}
		}	
			char v1[]=ap2.toCharArray();
			for(int w=0; w<v1.length; w++){
				if(v1[w] == 'E' )
				{
					c2++;
				}
			}		
				char v2[]=ap2.toCharArray();
				for(int a=0; a<v2.length; a++){
					if(v2[a] == 'I' )
					{
						c3++;
					}
				}
					char v3[]=ap2.toCharArray();
					for(int q=0; q<v3.length; q++){
						if(v3[q] == 'O' )
						{
							c4++;
						}		
					}
						char v4[]=ap2.toCharArray();
						for(int r=0; r<v4.length; r++){
							if(v4[r] == 'U' )
							{
								c5++;
							}
        		        }
	//int indic=0;				
	/////////////////////////////////////////---------------------------------->
	if(siVocal==11)	  
	{
		
	    if(conta==2){
			nombre.trim();
			apellidoPaterno = apellidoPaterno.trim();
			apellidoMaterno = apellidoMaterno.trim();
			apellidoPaterno = quitarArticulos(apellidoPaterno);
			apellidoMaterno = quitarArticulos(apellidoMaterno);
			

			if(/*vjose==0 && vmaria==0 && */(c1==0 && c2==0 && c3==0 && c4==0 && c5==0) && (cc1==1 || cc2==1 || cc3==1 || cc4==1 || cc5==1)){
				rfc.append(apellidoPaterno.substring(0, 2));
				
				bandera=7; 
			}
		
		  else{

			    rfc.append(apellidoPaterno.substring(0, 1));
				for ( int i = 1; i < apellidoPaterno.length(); i++){
				char c = apellidoPaterno.charAt(i);
				if (esVocal(c)) {
				rfc.append(c);
				break;
				}
				}
				 bandera=7; 
			}//fin else
			
			      if(vjose==11)
				  {
			    		
					  bandera=44; 
				  }
				  if(vmaria==22)
				  {
				    	
					  bandera=55; 
				  }
			  

	    }
	/////////////////////////////////////////
		boolean cc=false;
		int ee;
	    if(conta==1){
	    	
			nombre.trim();
			apellidoPaterno = apellidoPaterno.trim();
			apellidoMaterno = apellidoMaterno.trim();
			apellidoPaterno = quitarArticulos(apellidoPaterno);
			apellidoMaterno = quitarArticulos(apellidoMaterno);
			// para saber si un apellido Paterno compuesto tiene dos o mas letras---------------------------------------------------->>>>>>>>>>>>
			ee=apellidoPaterno.length();
			if(ee==1 || ee==2)
			{
				rfc.append(apellidoPaterno.substring(0, 2));

		    	
				if(vjose==11){
					bandera=44;
					cc=true; 			
					
				}if(vmaria==22){
					bandera=55;
					cc=true;			
				}if(vjose==0 && vmaria==0){
					bandera=7;			
				}
				
			}
			if(ee>2){
				//////////
		////////ppp//////	
				
				String z=apellidoPaterno.substring(1, apellidoPaterno.length());
				
				int d1=0,d2=0,d3=0,d4=0,d5=0;
				char vta[]=z.toCharArray();
				for(int i=0; i<vta.length; i++){
					if(vta[i] == 'A' )
					{
						d1++;
						
					}
				}	
					char veta1[]=z.toCharArray();
					for(int w=0; w<veta1.length; w++){
						if(veta1[w] == 'E' )
						{
							d2++;
						}
					}		
						char veta2[]=z.toCharArray();
						for(int a=0; a<veta2.length; a++){
							if(veta2[a] == 'I' )
							{
								d3++;
							}
						}
							char veta3[]=z.toCharArray();
							for(int q=0; q<veta3.length; q++){
								if(veta3[q] == 'O' )
								{
									d4++;
								}		
							}
								char veta4[]=z.toCharArray();
								for(int r=0; r<veta4.length; r++){
									if(veta4[r] == 'U' )
									{
										d5++;
									}
		        		        }
				//////////
				if ((d1==0 && d2==0 && d3==0 && d4==0 && d5==0))
				{
					rfc.append(apellidoPaterno.substring(0, 2));
					
				}
				else{
				rfc.append(apellidoPaterno.substring(0, 1));
				for ( int i = 1; i < apellidoPaterno.length(); i++){
				char c = apellidoPaterno.charAt(i);
				if (esVocal(c)) {
				rfc.append(c);
				break;
				}
				}
				}//fin else
				bandera=7; 
				
				
				  if(vjose==11){
						bandera=44; 
				 }if(vmaria==22){
						bandera=55; 
				}			
			}

	    }
	}//fin if siVocal
	/////////////////////////////////////
	/////////////////////////////////////
	//////////////////////////////////////
	/////////////////////////////////////
	if(siVocal != 11)
	{
		
		
	    if(conta==2){
			nombre.trim();
			apellidoPaterno = apellidoPaterno.trim();
			apellidoMaterno = apellidoMaterno.trim();
			apellidoPaterno = quitarArticulos(apellidoPaterno);
			apellidoMaterno = quitarArticulos(apellidoMaterno);
			rfc.append(apellidoPaterno.substring(0, 2));//
			/*for ( int i = 1; i < apellidoPaterno.length(); i++){
			char c = apellidoPaterno.charAt(i);
			if (esVocal(c)) {
			rfc.append(c);
			break;
			}
			}*/
			if(vjose==11){
				bandera=4; 
			}if(vmaria==22){
				bandera=5; 
			}if(vjose==0 && vmaria==0){
				bandera=7;  
			}

	    }
	/////////////////////////////////////////
		boolean cc=false;
		int ee;
	    if(conta==1){
			nombre.trim();
			apellidoPaterno = apellidoPaterno.trim();
			apellidoMaterno = apellidoMaterno.trim();
			apellidoPaterno = quitarArticulos(apellidoPaterno);
			apellidoMaterno = quitarArticulos(apellidoMaterno);
			rfc.append(apellidoPaterno.substring(0, 1));//
			// para saber si un apellido Paterno compuesto tiene dos o mas letras
			ee=apellidoPaterno.length();
			if(ee==1 || ee==2)
			{
				if(vjose==11){
					bandera=44;
					cc=true; 			
					
				}if(vmaria==22){
					bandera=55;
					cc=true;			
					
				}
			}
			if(ee>2){
				
				for ( int i = 1; i < apellidoPaterno.length(); i++){
				char c = apellidoPaterno.charAt(i);
				if (esVocal(c)) {
				rfc.append(c);
				break;
				}
				}
				  if(vjose==11){
						bandera=4; 
				 }if(vmaria==22){
						bandera=5; 
				}/*if(cc=false){
					bandera=7;			System.out.println("333333");
				}*/				
			}

	    }	
		
	}
	/////////////////////////////////////////
	//rfc.append(apellidoMaterno.substring(0, 1));		
	rfc.append(nombreLimpio.substring(2, 2));
	nombre=quitaNombre(nombre);
	if(bandera==7)
	{

		rfc.append(nombre.substring(0,2));
	}
	if(bandera == 0)
	{

		rfc.append(nombre.substring(0,1));
	}
	if(bandera ==1)
	{

		nombre=nombre1;
	rfc.append(nombre.substring(0,1));
	}
	if(bandera ==2)
	{
	nombre=nombre2;
	rfc.append(nombre.substring(0,1));
	}
	if(bandera ==3)
	{
	nombre=nombre3;

	rfc.append(nombre.substring(0,1));
	}
	if(bandera==4)
	{
		nombre=cadenajm;

		rfc.append(nombre.substring(0,1));
		}
	if(bandera==5)
	{
		nombre=cadenamj;

		rfc.append(nombre.substring(0,1));
	}
	if(bandera==44)
	{
		nombre=cadenajm;

		rfc.append(nombre.substring(0,2));
		}
	if(bandera==55)
	{
		nombre=cadenamj;
		rfc.append(nombre.substring(0,2));
	}	
	rfc.append(fecha.substring(6, 8) + fecha.substring(3, 5)+ fecha.substring(0, 2));
	String rfc2=rfc.substring(0, 4);
	if(		rfc2.equals("BACA")  ||
			rfc2.equals("BAKA")  ||
			rfc2.equals("BUEI")  ||
			rfc2.equals("BUEY")  ||
			rfc2.equals("CACA")  ||
			rfc2.equals("CACO")  ||
			rfc2.equals("CAGA")  ||
			rfc2.equals("CAGO")  ||
			rfc2.equals("CAKA")  ||
			rfc2.equals("CAKO")  ||
			rfc2.equals("COGE")  ||
			rfc2.equals("COGI")  ||
			rfc2.equals("COJA")  ||
			rfc2.equals("COJE")  ||
			rfc2.equals("COJI")  ||
			rfc2.equals("COJO")  ||
			rfc2.equals("COLA")  ||
			rfc2.equals("CULO")  ||
			rfc2.equals("FALO")  ||
			rfc2.equals("FETO")  ||
			rfc2.equals("GETA")  ||
			rfc2.equals("GUEI")  ||
			rfc2.equals("GUEY")  ||
			rfc2.equals("JETA")  ||
			rfc2.equals("JOTO")  ||
			rfc2.equals("KACA")  ||
			rfc2.equals("KACO")  ||
			rfc2.equals("KAGA")  ||
			rfc2.equals("KAGO")  ||
			rfc2.equals("KAKA")  ||
			rfc2.equals("KAKO")  ||
			rfc2.equals("KOGE")  ||
			rfc2.equals("KOGI")  ||
			rfc2.equals("KOJA")  ||
			rfc2.equals("KOJE")  ||
			rfc2.equals("KOJI")  ||
			rfc2.equals("KOJO")  ||
			rfc2.equals("KOLA")  ||
			rfc2.equals("KULO")  ||
			rfc2.equals("LILO")  ||
			rfc2.equals("LOCA")  ||
			rfc2.equals("LOCO")  ||
			rfc2.equals("LOKA")  ||
			rfc2.equals("LOKO")  ||
			rfc2.equals("MAME")  ||
			rfc2.equals("MAMO")  ||
			rfc2.equals("MEAR")  ||
			rfc2.equals("MEAS")  ||
			rfc2.equals("MEON")  ||
			rfc2.equals("MIAR")  ||
			rfc2.equals("MION")  ||
			rfc2.equals("MOCO")  ||
			rfc2.equals("MOKO")  ||
			rfc2.equals("MULA")  ||
			rfc2.equals("MULO")  ||
			rfc2.equals("NACA")  ||
			rfc2.equals("NACO")  ||
			rfc2.equals("PEDA")  ||
			rfc2.equals("PEDO")  ||
			rfc2.equals("PENE")  ||
			rfc2.equals("PIPI")  ||
			rfc2.equals("PITO")  ||
			rfc2.equals("POPO")  ||
			rfc2.equals("PUTA")  ||
			rfc2.equals("PUTO")  ||
			rfc2.equals("QULO")  ||
			rfc2.equals("RATA")  ||
			rfc2.equals("ROBA")  ||
			rfc2.equals("ROBE")  ||
			rfc2.equals("ROBO")  ||
			rfc2.equals("RUIN")  ||
			rfc2.equals("SENO")  ||
			rfc2.equals("TETA")  ||
			rfc2.equals("VACA")  ||
			rfc2.equals("VAGA")  ||
			rfc2.equals("VAGO")  ||
			rfc2.equals("VAKA")  ||
			rfc2.equals("VUEI")  ||
			rfc2.equals("VUEY")  ||
			rfc2.equals("WUEI")  ||
			rfc2.equals("WUEY") 
	 )
	{
        rfc.setCharAt(3,'X');
	}
		calcularHomoclave(" " + apellidoMaternoAux + " " +  nombreAux, rfc);
		return rfc.toString();
}//fin else opcion	

}//fin opcion

			
	
	
	
	
	
	
	
	
		if(!nombre.equals(" ")  && !apellidoPaterno.equals(" ") && apellidoMaterno.equals(" "))	
		
			//if(nombre != "" && apellidoPaterno != "" && apellidoMaterno =="" )
			{
				//paterno lleno
				//PARA ATRAPAR EL ".J EJEMPLO" DEL RFC 
				
					if (!Str.tieneValor(apellidoPaterno)){
					apellidoPaterno=apellidoMaterno;
					}
				//int opcion=apellidoMaterno.length();
				int opcion=apellidoPaterno.length();
		if(opcion==1 || opcion==2)
		{

			
			
					int noVocal=0, siVocal=0;
					int bandera=0;
					///////////////////////para tomar los apellidoPaterno sin vocales
					char vector[]=apellidoPaterno.toCharArray();
					for(int i=0; i<vector.length; i++){
						if(vector[i] == 'A' || vector[i] == 'E' || vector[i] == 'I' || vector[i] == 'O' || vector[i] == 'U')
						{
							siVocal=11;
						}

					}
				
					//////////////////////////////////////////////////////////////////
					
					boolean ban=false;
					String puntoo=nombre.substring(0,3);
					String nombre1="";
					if(puntoo.equals("A. ") || puntoo.equals("B. ") || puntoo.equals("C. ") || puntoo.equals("D. ") || puntoo.equals("E. ") || puntoo.equals("F. ") ||  
					   puntoo.equals("G. ") || puntoo.equals("H. ") || puntoo.equals("I. ") || puntoo.equals("J. ") || puntoo.equals("J. ") || puntoo.equals("L. ") ||
					   puntoo.equals("M. ") || puntoo.equals("N.") || puntoo.equals("Ñ. ") || puntoo.equals("O. ") || puntoo.equals("P. ") || puntoo.equals("Q. ") ||
					   puntoo.equals("R. ") || puntoo.equals("S.") || puntoo.equals("T. ") || puntoo.equals("U. ") || puntoo.equals("V. ") || puntoo.equals("W. ") ||
					   puntoo.equals("X. ") || puntoo.equals("Y. ") || puntoo.equals("Z. ") )
					   {
						nombre1=nombre.substring(3,nombre.length());
						bandera=1;
						ban=true;
					   }
					//PARA ATRAPAR EL ".EJEMPLO" DEL RFC
					String nombre2="";
					String cadena=nombre.substring(0,1);
					if(cadena.equals(".") && ban==false)
					{	
					nombre2=nombre.substring(1,nombre.length());
					bandera=2;
					} 
					//PARA SOLO LETRAS INDEPENDIENTES ".J" y ".M"
					String indep=nombre.substring(0,2);
					String nombre3="";
					if(indep.equals("J.") || indep.equals("M."))
					{
						nombre3=nombre.substring(0,nombre.length());
						bandera=3;
					}
					//PARA ACEPTAR 'JOSE' MARIA Y 'MARIA' JOSE
					String cadenajm=nombre;
					int vmaria=0, vjose=0;
					if(nombre.equals("JOSE MARIA"))
					{
						cadenajm=nombre.substring(0,4);
						//bandera=4; 
						vjose=11;
					}
					String cadenamj=nombre;
					if( nombre.equals("MARIA JOSE") )
					{
						cadenamj=nombre.substring(0,5);
						//bandera=5;
						vmaria=22;
					}

					nombre = nombre.toUpperCase();
				    String nombreLimpio = quitaNombre(nombre);
				    apellidoPaterno = apellidoPaterno.toUpperCase();
				    apellidoMaterno = apellidoMaterno.toUpperCase();
				    StringBuffer rfc = new StringBuffer();
				    ////////determinar si el campo tiene o no espacios en apellido
				    int ele1,ele2,ele3;
				    int conta=0;
					ele1=apellidoPaterno.indexOf(' ',0);
					ele2=apellidoPaterno.indexOf(' ',0);
					ele3=apellidoPaterno.indexOf(' ',0);
					if(ele1==2 || ele2==5 || ele3==6){
			    		conta=1;
			    	}else{
			    		conta=2;
			    	}
					/////cuando ek ekkkkk 
					String ap=apellidoPaterno.substring(0, 1);
					String ap2=apellidoPaterno.substring(1, apellidoPaterno.length());

					
			/////////ppp/////
					int cc1=0,cc2=0,cc3=0,cc4=0,cc5=0;
					char vv[]=ap.toCharArray();
					for(int i=0; i<vv.length; i++){
						if(vv[i] == 'A' )
						{
							cc1++;
							
						}
					}	
						char vv1[]=ap2.toCharArray();
						for(int w=0; w<vv1.length; w++){
							if(vv1[w] == 'E' )
							{
								cc2++;
							}
						}		
							char vv2[]=ap2.toCharArray();
							for(int a=0; a<vv2.length; a++){
								if(vv2[a] == 'I' )
								{
									cc3++;
								}
							}
								char vv3[]=ap2.toCharArray();
								for(int q=0; q<vv3.length; q++){
									if(vv3[q] == 'O' )
									{
										cc4++;
									}		
								}
									char vv4[]=ap2.toCharArray();
									for(int r=0; r<vv4.length; r++){
										if(vv4[r] == 'U' )
										{
											cc5++;
										}
			        		        }
			////////ppp//////	
					
					int c1=0,c2=0,c3=0,c4=0,c5=0;
					char v[]=ap2.toCharArray();
					

					
					for(int i=0; i<v.length; i++){
						if(v[i] == 'A' )
						{
							c1++;
							
						}
					}	
						char v1[]=ap2.toCharArray();
						for(int w=0; w<v1.length; w++){
							if(v1[w] == 'E' )
							{
								c2++;
							}
						}		
							char v2[]=ap2.toCharArray();
							for(int a=0; a<v2.length; a++){
								if(v2[a] == 'I' )
								{
									c3++;
								}
							}
								char v3[]=ap2.toCharArray();
								for(int q=0; q<v3.length; q++){
									if(v3[q] == 'O' )
									{
										c4++;
									}		
								}
									char v4[]=ap2.toCharArray();
									for(int r=0; r<v4.length; r++){
										if(v4[r] == 'U' )
										{
											c5++;
										}
			        		        }
									
				/////////////////////////////////////////---------------------------------->
				if(siVocal==11)	  
				{
					
				    if(conta==2){
						nombre.trim();
						apellidoPaterno = apellidoPaterno.trim();
						apellidoMaterno = apellidoMaterno.trim();
						apellidoPaterno = quitarArticulos(apellidoPaterno);
						apellidoMaterno = quitarArticulos(apellidoMaterno);
					


						rfc.append(apellidoPaterno.substring(0, 2));

						bandera=7; 

						  if(vjose==11)
						  {

							bandera=44; 
						  }
						  if(vmaria==22)
						  {

							  bandera=55; 
					      }

				    }
				/////////////////////////////////////////
					boolean cc=false;
					int ee;
				    if(conta==1){
				    	
						nombre.trim();
						apellidoPaterno = apellidoPaterno.trim();
						apellidoMaterno = apellidoMaterno.trim();
						apellidoPaterno = quitarArticulos(apellidoPaterno);
						apellidoMaterno = quitarArticulos(apellidoMaterno);
						rfc.append(apellidoPaterno.substring(0, 1));
						// para saber si un apellido Paterno compuesto tiene dos o mas letras
						ee=apellidoPaterno.length();
						if(ee==1 || ee==2)
						{
							if(vjose==11){
								bandera=44;
								cc=true; 			
								
							}if(vmaria==22){
								bandera=55;
								cc=true;			
							}if(vjose==0 && vmaria==0){
								bandera=7;			
							}
							
						}
						if(ee>2){
							
							for ( int i = 1; i < apellidoPaterno.length(); i++){
							char c = apellidoPaterno.charAt(i);
							if (esVocal(c)) {
							rfc.append(c);
							break;
							}
							}
							  if(vjose==11){
									bandera=4; 
							 }if(vmaria==22){
									bandera=5; 
							}			
						}

				    }
				}//fin if siVocal
				/////////////////////////////////////
				/////////////////////////////////////
				//////////////////////////////////////
				/////////////////////////////////////
				if(siVocal != 11)
				{
					
					
				    if(conta==2){
						nombre.trim();
						apellidoPaterno = apellidoPaterno.trim();
						apellidoMaterno = apellidoMaterno.trim();
						apellidoPaterno = quitarArticulos(apellidoPaterno);
						apellidoMaterno = quitarArticulos(apellidoMaterno);
						rfc.append(apellidoPaterno.substring(0, 2));//
						/*for ( int i = 1; i < apellidoPaterno.length(); i++){
						char c = apellidoPaterno.charAt(i);
						if (esVocal(c)) {
						rfc.append(c);
						break;
						}
						}*/
						if(vjose==11){
							bandera=44; 
						}if(vmaria==22){
							bandera=55; 
						}if(vjose==0 && vmaria==0){
							bandera=7;  
						}

				    }
				/////////////////////////////////////////
					boolean cc=false;
					int ee;
				    if(conta==1){
						nombre.trim();
						apellidoPaterno = apellidoPaterno.trim();
						apellidoMaterno = apellidoMaterno.trim();
						apellidoPaterno = quitarArticulos(apellidoPaterno);
						apellidoMaterno = quitarArticulos(apellidoMaterno);
						rfc.append(apellidoPaterno.substring(0, 1));//
						// para saber si un apellido Paterno compuesto tiene dos o mas letras
						ee=apellidoPaterno.length();
						if(ee==1 || ee==2)
						{
							if(vjose==11){
								bandera=44;
								cc=true; 			
								
							}if(vmaria==22){
								bandera=55;
								cc=true;			
								
							}
						}
						if(ee>2){
							
							for ( int i = 1; i < apellidoPaterno.length(); i++){
							char c = apellidoPaterno.charAt(i);
							if (esVocal(c)) {
							rfc.append(c);
							break;
							}
							}
							  if(vjose==11){
									bandera=4; 
							 }if(vmaria==22){
									bandera=5; 
							}/*if(cc=false){
								bandera=7;			System.out.println("333333");
							}*/				
						}

				    }	
					
				}
				/////////////////////////////////////////
				//rfc.append(apellidoMaterno.substring(0, 1));		
				rfc.append(nombreLimpio.substring(2, 2));
				nombre=quitaNombre(nombre);
				if(bandera==7)
				{
					

					rfc.append(nombre.substring(0,2));
				}
				if(bandera == 0)
				{
					

					rfc.append(nombre.substring(0,1));
				}
				if(bandera ==1)
				{

					nombre=nombre1;
				rfc.append(nombre.substring(0,1));
				}
				if(bandera ==2)
				{
				nombre=nombre2;
				rfc.append(nombre.substring(0,1));
				}
				if(bandera ==3)
				{
				nombre=nombre3;
				
				rfc.append(nombre.substring(0,1));
				}
				if(bandera==4)
				{
					nombre=cadenajm;
					
					rfc.append(nombre.substring(0,1));
					}
				if(bandera==5)
				{
					nombre=cadenamj;
					rfc.append(nombre.substring(0,1));
				}
				if(bandera==44)
				{
					nombre=cadenajm;
					
					rfc.append(nombre.substring(0,2));
					}
				if(bandera==55)
				{
					nombre=cadenamj;
					rfc.append(nombre.substring(0,2));
				}
					rfc.append(fecha.substring(6, 8) + fecha.substring(3, 5)+ fecha.substring(0, 2));
				String rfc2=rfc.substring(0, 4);
				if(		rfc2.equals("BACA")  ||
						rfc2.equals("BAKA")  ||
						rfc2.equals("BUEI")  ||
						rfc2.equals("BUEY")  ||
						rfc2.equals("CACA")  ||
						rfc2.equals("CACO")  ||
						rfc2.equals("CAGA")  ||
						rfc2.equals("CAGO")  ||
						rfc2.equals("CAKA")  ||
						rfc2.equals("CAKO")  ||
						rfc2.equals("COGE")  ||
						rfc2.equals("COGI")  ||
						rfc2.equals("COJA")  ||
						rfc2.equals("COJE")  ||
						rfc2.equals("COJI")  ||
						rfc2.equals("COJO")  ||
						rfc2.equals("COLA")  ||
						rfc2.equals("CULO")  ||
						rfc2.equals("FALO")  ||
						rfc2.equals("FETO")  ||
						rfc2.equals("GETA")  ||
						rfc2.equals("GUEI")  ||
						rfc2.equals("GUEY")  ||
						rfc2.equals("JETA")  ||
						rfc2.equals("JOTO")  ||
						rfc2.equals("KACA")  ||
						rfc2.equals("KACO")  ||
						rfc2.equals("KAGA")  ||
						rfc2.equals("KAGO")  ||
						rfc2.equals("KAKA")  ||
						rfc2.equals("KAKO")  ||
						rfc2.equals("KOGE")  ||
						rfc2.equals("KOGI")  ||
						rfc2.equals("KOJA")  ||
						rfc2.equals("KOJE")  ||
						rfc2.equals("KOJI")  ||
						rfc2.equals("KOJO")  ||
						rfc2.equals("KOLA")  ||
						rfc2.equals("KULO")  ||
						rfc2.equals("LILO")  ||
						rfc2.equals("LOCA")  ||
						rfc2.equals("LOCO")  ||
						rfc2.equals("LOKA")  ||
						rfc2.equals("LOKO")  ||
						rfc2.equals("MAME")  ||
						rfc2.equals("MAMO")  ||
						rfc2.equals("MEAR")  ||
						rfc2.equals("MEAS")  ||
						rfc2.equals("MEON")  ||
						rfc2.equals("MIAR")  ||
						rfc2.equals("MION")  ||
						rfc2.equals("MOCO")  ||
						rfc2.equals("MOKO")  ||
						rfc2.equals("MULA")  ||
						rfc2.equals("MULO")  ||
						rfc2.equals("NACA")  ||
						rfc2.equals("NACO")  ||
						rfc2.equals("PEDA")  ||
						rfc2.equals("PEDO")  ||
						rfc2.equals("PENE")  ||
						rfc2.equals("PIPI")  ||
						rfc2.equals("PITO")  ||
						rfc2.equals("POPO")  ||
						rfc2.equals("PUTA")  ||
						rfc2.equals("PUTO")  ||
						rfc2.equals("QULO")  ||
						rfc2.equals("RATA")  ||
						rfc2.equals("ROBA")  ||
						rfc2.equals("ROBE")  ||
						rfc2.equals("ROBO")  ||
						rfc2.equals("RUIN")  ||
						rfc2.equals("SENO")  ||
						rfc2.equals("TETA")  ||
						rfc2.equals("VACA")  ||
						rfc2.equals("VAGA")  ||
						rfc2.equals("VAGO")  ||
						rfc2.equals("VAKA")  ||
						rfc2.equals("VUEI")  ||
						rfc2.equals("VUEY")  ||
						rfc2.equals("WUEI")  ||
						rfc2.equals("WUEY") 
				 )
				{
			        rfc.setCharAt(3,'X');
				}
				
				calcularHomoclave(" " + apellidoPaternoAux + " " +  nombreAux, rfc);
				return rfc.toString();	
		}
				
				
				
		if(opcion != 0 || opcion != 1 || opcion != 2)
		{
			
					
				if (!Str.tieneValor(apellidoPaterno)){
				apellidoPaterno=apellidoMaterno;
				}
				
				int noVocal=0, siVocal=0;
				int bandera=0;
				///////////////////////para tomar los apellidoPaterno sin vocales
				char vector[]=apellidoPaterno.toCharArray();
				for(int i=0; i<vector.length; i++){
					if(vector[i] == 'A' || vector[i] == 'E' || vector[i] == 'I' || vector[i] == 'O' || vector[i] == 'U')
					{
						siVocal=11;
					}

				}

				
				//////////////////////////////////////////////////////////////////
				
				boolean ban=false;
				String puntoo=nombre.substring(0,3);
				String nombre1="";
				if(puntoo.equals("A. ") || puntoo.equals("B. ") || puntoo.equals("C. ") || puntoo.equals("D. ") || puntoo.equals("E. ") || puntoo.equals("F. ") ||  
				   puntoo.equals("G. ") || puntoo.equals("H. ") || puntoo.equals("I. ") || puntoo.equals("J. ") || puntoo.equals("J. ") || puntoo.equals("L. ") ||
				   puntoo.equals("M. ") || puntoo.equals("N.") || puntoo.equals("Ñ. ") || puntoo.equals("O. ") || puntoo.equals("P. ") || puntoo.equals("Q. ") ||
				   puntoo.equals("R. ") || puntoo.equals("S.") || puntoo.equals("T. ") || puntoo.equals("U. ") || puntoo.equals("V. ") || puntoo.equals("W. ") ||
				   puntoo.equals("X. ") || puntoo.equals("Y. ") || puntoo.equals("Z. ") )
				   {
					nombre1=nombre.substring(3,nombre.length());
					bandera=1;
					ban=true;
				   }
				//PARA ATRAPAR EL ".EJEMPLO" DEL RFC
				String nombre2="";
				String cadena=nombre.substring(0,1);
				if(cadena.equals(".") && ban==false)
				{	
				nombre2=nombre.substring(1,nombre.length());
				bandera=2;
				} 
				//PARA SOLO LETRAS INDEPENDIENTES ".J" y ".M"
				String indep=nombre.substring(0,2);
				String nombre3="";
				if(indep.equals("J.") || indep.equals("M."))
				{
					nombre3=nombre.substring(0,nombre.length());
					bandera=3;
				}
				//PARA ACEPTAR 'JOSE' MARIA Y 'MARIA' JOSE
				String cadenajm=nombre;
				int vmaria=0, vjose=0;
				if(nombre.equals("JOSE MARIA"))
				{
					cadenajm=nombre.substring(0,4);
					//bandera=4; 
					vjose=11;
				}
				String cadenamj=nombre;
				if( nombre.equals("MARIA JOSE") )
				{
					cadenamj=nombre.substring(0,5);
					//bandera=5;
					vmaria=22;
				}

				nombre = nombre.toUpperCase();
			    String nombreLimpio = quitaNombre(nombre);
			    apellidoPaterno = apellidoPaterno.toUpperCase();
			    apellidoMaterno = apellidoMaterno.toUpperCase();
			    StringBuffer rfc = new StringBuffer();
			    ////////determinar si el campo tiene o no espacios en apellido
			    int ele1,ele2,ele3;
			    int conta=0;
				ele1=apellidoPaterno.indexOf(' ',0);
				ele2=apellidoPaterno.indexOf(' ',0);
				ele3=apellidoPaterno.indexOf(' ',0);
				if(ele1==2 || ele2==5 || ele3==6){
		    		conta=1;
		    	}else{
		    		conta=2;
		    	}

				
				/////cuando ekkkkkk 
				String ap=apellidoPaterno.substring(0, 1);
				int cc1=0,cc2=0,cc3=0,cc4=0,cc5=0;
				char vv[]=ap.toCharArray();
				for(int i=0; i<vv.length; i++){
					if(vv[i] == 'A' )
					{
						cc1++;
						
					}
				}	
					char vv1[]=ap.toCharArray();
					for(int w=0; w<vv1.length; w++){
						if(vv1[w] == 'E' )
						{
							cc2++;
						}
					}		
						char vv2[]=ap.toCharArray();
						for(int a=0; a<vv2.length; a++){
							if(vv2[a] == 'I' )
							{
								cc3++;
							}
						}
							char vv3[]=ap.toCharArray();
							for(int q=0; q<vv3.length; q++){
								if(vv3[q] == 'O' )
								{
									cc4++;
								}		
							}
								char vv4[]=ap.toCharArray();
								for(int r=0; r<vv4.length; r++){
									if(vv4[r] == 'U' )
									{
										cc5++;
									}
		        		        }
		////////ppp//////	
				String ap2=apellidoPaterno.substring(1, apellidoPaterno.length());
				
				int c1=0,c2=0,c3=0,c4=0,c5=0;
				char v[]=ap2.toCharArray();
				for(int i=0; i<v.length; i++){
					if(v[i] == 'A' )
					{
						c1++;
						
					}
				}	
					char v1[]=ap2.toCharArray();
					for(int w=0; w<v1.length; w++){
						if(v1[w] == 'E' )
						{
							c2++;
						}
					}		
						char v2[]=ap2.toCharArray();
						for(int a=0; a<v2.length; a++){
							if(v2[a] == 'I' )
							{
								c3++;
							}
						}
							char v3[]=ap2.toCharArray();
							for(int q=0; q<v3.length; q++){
								if(v3[q] == 'O' )
								{
									c4++;
								}		
							}
								char v4[]=ap2.toCharArray();
								for(int r=0; r<v4.length; r++){
									if(v4[r] == 'U' )
									{
										c5++;
									}
		        		        }
			//int indic=0;				
			/////////////////////////////////////////---------------------------------->
			if(siVocal==11)	  
			{
				
			    if(conta==2){
					nombre.trim();
					apellidoPaterno = apellidoPaterno.trim();
					apellidoMaterno = apellidoMaterno.trim();
					apellidoPaterno = quitarArticulos(apellidoPaterno);
					apellidoMaterno = quitarArticulos(apellidoMaterno);

					if((c1==0 && c2==0 && c3==0 && c4==0 && c5==0) && (cc1==1 || cc2==1 || cc3==1 || cc4==1 || cc5==1)){
						rfc.append(apellidoPaterno.substring(0, 2));

						bandera=7; 
					}
				
				  else{


					    rfc.append(apellidoPaterno.substring(0, 1));
						for ( int i = 1; i < apellidoPaterno.length(); i++){
						char c = apellidoPaterno.charAt(i);
						if (esVocal(c)) {
						rfc.append(c);
						break;
						}
						}
						 bandera=7; 
					}//fin else
					
					      if(vjose==11)
						  {
					    		
					    		
							  bandera=44; 
						  }
						  if(vmaria==22)
						  {
								
						    	
							  bandera=55; 
						  }
					  
			    
			    }
			/////////////////////////////////////////
				boolean cc=false;
				int ee;
			    if(conta==1){
			    	
					nombre.trim();
					apellidoPaterno = apellidoPaterno.trim();
					apellidoMaterno = apellidoMaterno.trim();
					apellidoPaterno = quitarArticulos(apellidoPaterno);
					apellidoMaterno = quitarArticulos(apellidoMaterno);
					// para saber si un apellido Paterno compuesto tiene dos o mas letras---------------------------------------------------->>>>>>>>>>>>
					ee=apellidoPaterno.length();
					if(ee==1 || ee==2)
					{
						rfc.append(apellidoPaterno.substring(0, 2));
						
				    	
						if(vjose==11){
							bandera=44;
							cc=true; 		
							
						}if(vmaria==22){
							bandera=55;
							cc=true;			
						}if(vjose==0 && vmaria==0){
							bandera=7;			
						}
						
					}
					if(ee>2){

						String z=apellidoPaterno.substring(1, apellidoPaterno.length());
						int d1=0,d2=0,d3=0,d4=0,d5=0;
						char vta[]=z.toCharArray();
						for(int i=0; i<vta.length; i++){
							if(vta[i] == 'A' )
							{
								d1++;
								
							}
						}	
							char veta1[]=z.toCharArray();
							for(int w=0; w<veta1.length; w++){
								if(veta1[w] == 'E' )
								{
									d2++;
								}
							}		
								char veta2[]=z.toCharArray();
								for(int a=0; a<veta2.length; a++){
									if(veta2[a] == 'I' )
									{
										d3++;
									}
								}
									char veta3[]=z.toCharArray();
									for(int q=0; q<veta3.length; q++){
										if(veta3[q] == 'O' )
										{
											d4++;
										}		
									}
										char veta4[]=z.toCharArray();
										for(int r=0; r<veta4.length; r++){
											if(veta4[r] == 'U' )
											{
												d5++;
											}
				        		        }
						//////////
						if ((d1==0 && d2==0 && d3==0 && d4==0 && d5==0))
						{
							rfc.append(apellidoPaterno.substring(0, 2));

						}
						else{

						rfc.append(apellidoPaterno.substring(0, 1));
						for ( int i = 1; i < apellidoPaterno.length(); i++){
						char c = apellidoPaterno.charAt(i);
						if (esVocal(c)) {
						rfc.append(c);
						break;
						}
						}
						}//fin else
						bandera=7; 
						
						
						  if(vjose==11){
								bandera=44; 
						 }if(vmaria==22){
								bandera=55; 
						}			
					}

			    }
			}//fin if siVocal
			/////////////////////////////////////
			/////////////////////////////////////
			//////////////////////////////////////
			/////////////////////////////////////
			if(siVocal != 11)
			{
				
				
			    if(conta==2){
					nombre.trim();
					apellidoPaterno = apellidoPaterno.trim();
					apellidoMaterno = apellidoMaterno.trim();
					apellidoPaterno = quitarArticulos(apellidoPaterno);
					apellidoMaterno = quitarArticulos(apellidoMaterno);
					rfc.append(apellidoPaterno.substring(0, 2));//
					/*for ( int i = 1; i < apellidoPaterno.length(); i++){
					char c = apellidoPaterno.charAt(i);
					if (esVocal(c)) {
					rfc.append(c);
					break;
					}
					}*/
					if(vjose==11){
						bandera=4; 
					}if(vmaria==22){
						bandera=5; 
					}if(vjose==0 && vmaria==0){
						bandera=7;  
					}

					
			    	
			    }
			/////////////////////////////////////////
				boolean cc=false;
				int ee;
			    if(conta==1){
					nombre.trim();
					apellidoPaterno = apellidoPaterno.trim();
					apellidoMaterno = apellidoMaterno.trim();
					apellidoPaterno = quitarArticulos(apellidoPaterno);
					apellidoMaterno = quitarArticulos(apellidoMaterno);
					rfc.append(apellidoPaterno.substring(0, 1));//
					// para saber si un apellido Paterno compuesto tiene dos o mas letras
					ee=apellidoPaterno.length();
					if(ee==1 || ee==2)
					{
						if(vjose==11){
							bandera=44;
							cc=true; 			
							
						}if(vmaria==22){
							bandera=55;
							cc=true;			
							
						}
					}
					if(ee>2){
						
						for ( int i = 1; i < apellidoPaterno.length(); i++){
						char c = apellidoPaterno.charAt(i);
						if (esVocal(c)) {
						rfc.append(c);
						break;
						}
						}
						  if(vjose==11){
								bandera=4; 
						 }if(vmaria==22){
								bandera=5; 
						}/*if(cc=false){
							bandera=7;			System.out.println("333333");
						}*/				
					}

			    }	
				
			}
			/////////////////////////////////////////
			//rfc.append(apellidoMaterno.substring(0, 1));		
			rfc.append(nombreLimpio.substring(2, 2));
			nombre=quitaNombre(nombre);
			if(bandera==7)
			{
				

				rfc.append(nombre.substring(0,2));
			}
			if(bandera == 0)
			{
				

				rfc.append(nombre.substring(0,1));
			}
			if(bandera ==1)
			{

				nombre=nombre1;
			rfc.append(nombre.substring(0,1));
			}
			if(bandera ==2)
			{
			nombre=nombre2;
			rfc.append(nombre.substring(0,1));
			}
			if(bandera ==3)
			{
			nombre=nombre3;
			
			rfc.append(nombre.substring(0,1));
			}
			if(bandera==4)
			{
				nombre=cadenajm;
				
				rfc.append(nombre.substring(0,1));
				}
			if(bandera==5)
			{
				nombre=cadenamj;
				
				rfc.append(nombre.substring(0,1));
			}
			if(bandera==44)
			{
				nombre=cadenajm;
				
				rfc.append(nombre.substring(0,2));
				}
			if(bandera==55)
			{
				nombre=cadenamj;
				rfc.append(nombre.substring(0,2));
			}	
			rfc.append(fecha.substring(6, 8) + fecha.substring(3, 5)+ fecha.substring(0, 2));
			String rfc2=rfc.substring(0, 4);
			if(		rfc2.equals("BACA")  ||
					rfc2.equals("BAKA")  ||
					rfc2.equals("BUEI")  ||
					rfc2.equals("BUEY")  ||
					rfc2.equals("CACA")  ||
					rfc2.equals("CACO")  ||
					rfc2.equals("CAGA")  ||
					rfc2.equals("CAGO")  ||
					rfc2.equals("CAKA")  ||
					rfc2.equals("CAKO")  ||
					rfc2.equals("COGE")  ||
					rfc2.equals("COGI")  ||
					rfc2.equals("COJA")  ||
					rfc2.equals("COJE")  ||
					rfc2.equals("COJI")  ||
					rfc2.equals("COJO")  ||
					rfc2.equals("COLA")  ||
					rfc2.equals("CULO")  ||
					rfc2.equals("FALO")  ||
					rfc2.equals("FETO")  ||
					rfc2.equals("GETA")  ||
					rfc2.equals("GUEI")  ||
					rfc2.equals("GUEY")  ||
					rfc2.equals("JETA")  ||
					rfc2.equals("JOTO")  ||
					rfc2.equals("KACA")  ||
					rfc2.equals("KACO")  ||
					rfc2.equals("KAGA")  ||
					rfc2.equals("KAGO")  ||
					rfc2.equals("KAKA")  ||
					rfc2.equals("KAKO")  ||
					rfc2.equals("KOGE")  ||
					rfc2.equals("KOGI")  ||
					rfc2.equals("KOJA")  ||
					rfc2.equals("KOJE")  ||
					rfc2.equals("KOJI")  ||
					rfc2.equals("KOJO")  ||
					rfc2.equals("KOLA")  ||
					rfc2.equals("KULO")  ||
					rfc2.equals("LILO")  ||
					rfc2.equals("LOCA")  ||
					rfc2.equals("LOCO")  ||
					rfc2.equals("LOKA")  ||
					rfc2.equals("LOKO")  ||
					rfc2.equals("MAME")  ||
					rfc2.equals("MAMO")  ||
					rfc2.equals("MEAR")  ||
					rfc2.equals("MEAS")  ||
					rfc2.equals("MEON")  ||
					rfc2.equals("MIAR")  ||
					rfc2.equals("MION")  ||
					rfc2.equals("MOCO")  ||
					rfc2.equals("MOKO")  ||
					rfc2.equals("MULA")  ||
					rfc2.equals("MULO")  ||
					rfc2.equals("NACA")  ||
					rfc2.equals("NACO")  ||
					rfc2.equals("PEDA")  ||
					rfc2.equals("PEDO")  ||
					rfc2.equals("PENE")  ||
					rfc2.equals("PIPI")  ||
					rfc2.equals("PITO")  ||
					rfc2.equals("POPO")  ||
					rfc2.equals("PUTA")  ||
					rfc2.equals("PUTO")  ||
					rfc2.equals("QULO")  ||
					rfc2.equals("RATA")  ||
					rfc2.equals("ROBA")  ||
					rfc2.equals("ROBE")  ||
					rfc2.equals("ROBO")  ||
					rfc2.equals("RUIN")  ||
					rfc2.equals("SENO")  ||
					rfc2.equals("TETA")  ||
					rfc2.equals("VACA")  ||
					rfc2.equals("VAGA")  ||
					rfc2.equals("VAGO")  ||
					rfc2.equals("VAKA")  ||
					rfc2.equals("VUEI")  ||
					rfc2.equals("VUEY")  ||
					rfc2.equals("WUEI")  ||
					rfc2.equals("WUEY") 
			 )
			{
		        rfc.setCharAt(3,'X');
			}
				calcularHomoclave(" " + apellidoPaternoAux + " " +  nombreAux, rfc);
				return rfc.toString();
		}//fin else opcion	

		}//fin opcion
	
    return " ";
  }



	static private void calcularHomoclave(String nombreCompleto,
			StringBuffer rfc) {
		StringBuffer nombreEnNumero = new StringBuffer();
		;
    long valorSuma = 0;

    Hashtable<String,Integer> tablaRFC1 = new Hashtable<String,Integer>();
    tablaRFC1.put((String)"&", new Integer(10));
    tablaRFC1.put((String)"Ñ", new Integer(10));
    tablaRFC1.put((String)"A", new Integer(11));
    tablaRFC1.put((String)"B", new Integer(12));
    tablaRFC1.put((String)"C", new Integer(13));
    tablaRFC1.put((String)"D", new Integer(14));
    tablaRFC1.put((String)"E", new Integer(15));
    tablaRFC1.put((String)"F", new Integer(16));
    tablaRFC1.put((String)"G", new Integer(17));
    tablaRFC1.put((String)"H", new Integer(18));
    tablaRFC1.put((String)"I", new Integer(19));
    tablaRFC1.put((String)"J", new Integer(21));
    tablaRFC1.put((String)"K", new Integer(22));
    tablaRFC1.put((String)"L", new Integer(23));
    tablaRFC1.put((String)"M", new Integer(24));
    tablaRFC1.put((String)"N", new Integer(25));
    tablaRFC1.put((String)"O", new Integer(26));
    tablaRFC1.put((String)"P", new Integer(27));
    tablaRFC1.put((String)"Q", new Integer(28));
    tablaRFC1.put((String)"R", new Integer(29));
    tablaRFC1.put((String)"S", new Integer(32));
    tablaRFC1.put((String)"T", new Integer(33));
    tablaRFC1.put((String)"U", new Integer(34));
    tablaRFC1.put((String)"V", new Integer(35));
    tablaRFC1.put((String)"W", new Integer(36));
    tablaRFC1.put((String)"X", new Integer(37));
    tablaRFC1.put((String)"Y", new Integer(38));
    tablaRFC1.put((String)"Z", new Integer(39));
    tablaRFC1.put((String)"0", new Integer(0));
    tablaRFC1.put((String)"1", new Integer(1));
    tablaRFC1.put((String)"2", new Integer(2));
    tablaRFC1.put((String)"3", new Integer(3));
    tablaRFC1.put((String)"4", new Integer(4));
    tablaRFC1.put((String)"5", new Integer(5));
    tablaRFC1.put((String)"6", new Integer(6));
    tablaRFC1.put((String)"7", new Integer(7));
    tablaRFC1.put((String)"8", new Integer(8));
    tablaRFC1.put((String)"9", new Integer(9));
    Hashtable tablaRFC2 = new Hashtable();
    tablaRFC2.put(new Integer(0), (String) "1");
    tablaRFC2.put(new Integer(1), (String) "2");
    tablaRFC2.put(new Integer(2), (String) "3");
    tablaRFC2.put(new Integer(3), (String) "4");
    tablaRFC2.put(new Integer(4), (String) "5");
    tablaRFC2.put(new Integer(5), (String) "6");
    tablaRFC2.put(new Integer(6), (String) "7");
    tablaRFC2.put(new Integer(7), (String) "8");
    tablaRFC2.put(new Integer(8), (String) "9");
    tablaRFC2.put(new Integer(9), (String) "A");
    tablaRFC2.put(new Integer(10), (String) "B");
    tablaRFC2.put(new Integer(11), (String) "C");
    tablaRFC2.put(new Integer(12), (String) "D");
    tablaRFC2.put(new Integer(13), (String) "E");
    tablaRFC2.put(new Integer(14), (String) "F");
    tablaRFC2.put(new Integer(15), (String) "G");
    tablaRFC2.put(new Integer(16), (String) "H");
    tablaRFC2.put(new Integer(17), (String) "I");
    tablaRFC2.put(new Integer(18), (String) "J");
    tablaRFC2.put(new Integer(19), (String) "K");
    tablaRFC2.put(new Integer(20), (String) "L");
    tablaRFC2.put(new Integer(21), (String) "M");
    tablaRFC2.put(new Integer(22), (String) "N");
    tablaRFC2.put(new Integer(23), (String) "P");
    tablaRFC2.put(new Integer(24), (String) "Q");
    tablaRFC2.put(new Integer(25), (String) "R");
    tablaRFC2.put(new Integer(26), (String) "S");
    tablaRFC2.put(new Integer(27), (String) "T");
    tablaRFC2.put(new Integer(28), (String) "U");
    tablaRFC2.put(new Integer(29), (String) "V");
    tablaRFC2.put(new Integer(30), (String) "W");
    tablaRFC2.put(new Integer(31), (String) "X");
    tablaRFC2.put(new Integer(32), (String) "Y");
    Hashtable tablaRFC3 = new Hashtable();
    tablaRFC3.put( (String) "0", new Integer(0));
    tablaRFC3.put( (String) "1", new Integer(1));
    tablaRFC3.put( (String) "2", new Integer(2));
    tablaRFC3.put( (String) "3", new Integer(3));
    tablaRFC3.put( (String) "4", new Integer(4));
    tablaRFC3.put( (String) "5", new Integer(5));
    tablaRFC3.put( (String) "6", new Integer(6));
    tablaRFC3.put( (String) "7", new Integer(7));
    tablaRFC3.put( (String) "8", new Integer(8));
    tablaRFC3.put( (String) "9", new Integer(9));
    tablaRFC3.put( (String) "A", new Integer(10));
    tablaRFC3.put( (String) "B", new Integer(11));
    tablaRFC3.put( (String) "C", new Integer(12));
    tablaRFC3.put( (String) "D", new Integer(13));
    tablaRFC3.put( (String) "E", new Integer(14));
    tablaRFC3.put( (String) "F", new Integer(15));
    tablaRFC3.put( (String) "G", new Integer(16));
    tablaRFC3.put( (String) "H", new Integer(17));
    tablaRFC3.put( (String) "I", new Integer(18));
    tablaRFC3.put( (String) "J", new Integer(19));
    tablaRFC3.put( (String) "K", new Integer(20));
    tablaRFC3.put( (String) "L", new Integer(21));
    tablaRFC3.put( (String) "M", new Integer(22));
    tablaRFC3.put( (String) "N", new Integer(23));
    tablaRFC3.put( (String) "O", new Integer(25));
    tablaRFC3.put( (String) "P", new Integer(26));
    tablaRFC3.put( (String) "Q", new Integer(27));
    tablaRFC3.put( (String) "R", new Integer(28));
    tablaRFC3.put( (String) "S", new Integer(29));
    tablaRFC3.put( (String) "T", new Integer(30));
    tablaRFC3.put( (String) "U", new Integer(31));
    tablaRFC3.put( (String) "V", new Integer(32));
    tablaRFC3.put( (String) "W", new Integer(33));
    tablaRFC3.put( (String) "X", new Integer(34));
    tablaRFC3.put( (String) "Y", new Integer(35));
    tablaRFC3.put( (String) "Z", new Integer(36));
    tablaRFC3.put( (String) "", new Integer(24));
    tablaRFC3.put( (String) " ", new Integer(37));

    nombreEnNumero.append("0");
    for (int i = 0; i < nombreCompleto.length(); i++) {
      char c = nombreCompleto.charAt(i);
      if (tablaRFC1.containsKey(String.valueOf(c)))

				nombreEnNumero.append(tablaRFC1.get(String.valueOf(c))
						.toString());
      else
        nombreEnNumero.append("00");
    }

		for (int i = 0; i < nombreEnNumero.length() - 1; i++) {
			valorSuma += ((Long.parseLong(String.valueOf(nombreEnNumero
					.charAt(i))) * 10) + Long.parseLong(String
					.valueOf(nombreEnNumero.charAt(i + 1))))
					* Long.parseLong(String.valueOf(nombreEnNumero
							.charAt(i + 1)));
    }

    int div = 0, mod = 0;
    div = new Long(valorSuma % 1000).intValue();
    mod = div % 34;
    div = (div - mod) / 34;

    int indice = 0;
    String hc = ""; //los dos primeros caracteres de la homoclave
    while (indice <= 1) {
      if (tablaRFC2.containsKey(new Integer( (indice == 0) ? div : mod)))
        hc += tablaRFC2.get(new Integer( (indice == 0) ? div : mod));
      else
        hc += "Z";
      indice++;
    }

    rfc.append(hc);

    int rfcAnumeroSuma = 0, sumaParcial = 0;
    for (int i = 0; i < rfc.length(); i++) {
      if (tablaRFC3.containsKey(String.valueOf(rfc.charAt(i)))) {
				rfcAnumeroSuma = ((Integer) tablaRFC3.get(String.valueOf(rfc
						.charAt(i)))).intValue();
        sumaParcial += (rfcAnumeroSuma * (14 - (i + 1)));
      }
    }

    int moduloVerificador = sumaParcial % 11;
    if (moduloVerificador == 0)
      rfc.append("0");
    else {
      sumaParcial = 11 - moduloVerificador;
      if (sumaParcial == 10)
        rfc.append("A");
      else
        rfc.append(sumaParcial);
    }
  }

  static private boolean esVocal(char letra) {
		if (letra == 'A' || letra == 'E' || letra == 'I' || letra == 'O'
				|| letra == 'U')
      return true;
    else
      return false;
  }

	static private String quitarArticulos(String palabra) {
		for (int i = 0; i < 10; i++) {
			palabra = palabra.replaceAll("^DEL ", "").replaceAll("^LAS ", "").replaceAll("^LOS ", "")
					.replaceAll("^DE ", "").replaceAll("^LA ", "").replaceAll(
    		"^Y ", "").replaceAll("^A ", "");
    }
    return palabra;
  }

  static private String quitaNombre(String nombre) {
		for (int i = 0; i < 10; i++) {
			nombre = nombre.replaceAll("^JOSE ", "").replaceAll("^MARIA ", "")
					.replaceAll("^MA. ", "").replaceAll("^MA ", "").replaceAll(
							"^DE ", "").replaceAll("^LA ", "").replaceAll(
							"^LAS ", "").replaceAll("^MC ", "").replaceAll(
							"^VON ", "").replaceAll("^DEL ", "").replaceAll(
							"^LOS ", "").replaceAll("^Y ", "").replaceAll(
							"^MAC ", "").replaceAll("^VAN ", "");
    }
    return nombre;
  }

	static public boolean isRfcFisico(String rfc) {
		boolean rfcFisico = false;
		rfc = rfc.toUpperCase().trim();
		rfcFisico = rfc.toUpperCase().matches("[A-Z]{4}[0-9]{6}[A-Z0-9]{3}");
		return rfcFisico;
}
	
	
	
	
}
