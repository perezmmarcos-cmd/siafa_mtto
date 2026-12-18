package finanmadrid.dominio.procesos.cierre;
import hildebrando.framework.util.file.ClsILeeArchivoLF;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


public class GenerarCvsCierre {
	 PrintWriter mobjEscritor=null ;
	int [] posinicial = {0,15,22,47,65,77,88,228,251,265,286};
	int [] posrango = {9,8,9,19,2,12,99,24,15,22,116};	
	String[] archivos=null;
	String archivoCvs;
	
	public GenerarCvsCierre(String[] archivos){
		this.archivos=archivos;		
	}
	
	public void generarCsv() throws IOException{		
		mobjEscritor=new PrintWriter(new FileWriter("c:\\\\Asientos_txt.csv",false));
		//for(int j=0 ;j<archivos.length;j++){		
		//ClsILeeArchivoLF clas=new ClsILeeArchivoLF(archivos[j]);
		ClsILeeArchivoLF clas=new ClsILeeArchivoLF("c:\\\\","C_Tra.txt");		
			while (clas.leeLineaAplitudes()){
				String linea="";
				for(int i=0;i<clas.getValores().length;i++){
					String [] arreglo=clas.getValores();
					linea+=arreglo[i].trim();
					if(i!=(clas.getValores().length-1)){
						linea+=",";
					}			
				}
			  mobjEscritor.println(linea);
			}
		//}
		mobjEscritor.close();  	
	}
}
