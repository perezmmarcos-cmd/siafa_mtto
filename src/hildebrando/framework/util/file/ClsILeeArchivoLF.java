package hildebrando.framework.util.file;
/**
 * Este software es confidencial 
 * @project Interfases
 * @file
 * @author JESUSECHN
 * archivo de creación y modificación :
 * creado 	 
 * Revision History:
 * ==========================================================================================================
 *										
 *	Fecha       	Por					Versión		Descripción
 *	---------- 		---------------	 	--------   	------------------------------------------------------
 *
 */


/*
 * clsILeeArchivo.java
 *
 *
 */




import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
/**
 * Clase para leer registros de longitud fija desde un archivo de forma secuencial 
 * 
 * @version 1.0 -
 * Cesar Cardenas.
 */
public class ClsILeeArchivoLF {
	
	private int [] posInicial;
    public int[] getPosInicial() {
		return posInicial;
	}
	public void setPosInicial(int[] posInicial) {
		this.posInicial = posInicial;
	}

	private int [] miRango;
    private String [] mstrValor; 
    private BufferedReader mobjBR;
    String mstrLinea;
    /**
     * Constructor default
     */
    public ClsILeeArchivoLF(){
    }
    public ClsILeeArchivoLF(String lstrNombreCompleto ) throws IOException{
        mobjBR= new BufferedReader(new  FileReader(new File(lstrNombreCompleto ) ) );
    }
    /**
     * Constructor
     * @param lstrNombre Nombre del archivo a ser leido
     * @param lstrRutaFisica Ruta del archivo
     * @throws IOException En caso de no encontrar el archivo (lstrRutaFisica+lstrNombre)
     */
    public ClsILeeArchivoLF(String lstrRutaFisica,String lstrNombre ) throws IOException{
        mobjBR= new BufferedReader(new  FileReader(new File(lstrRutaFisica+lstrNombre) ) );
    }
    /**
     * Establece el archivo a ser leido
     * @param lstrNombre Nombre del archivo a ser leido
     * @param lstrRutaFisica Ruta del archivo
     * @throws IOException En caso de no encontrar el archivo (lstrRutaFisica+lstrNombre)
     */
    public void setArchivo(String lstrRutaFisica,String lstrNombre )throws IOException{
        mobjBR= new BufferedReader(new  FileReader(new File(lstrRutaFisica+lstrNombre) ) );
    }
    /**
     * Cierra el archivo 
     * @throws IOException En caso de no encontrar el archivo (lstrRutaFisica+lstrNombre)
     */
    public void cerrarArchivo()throws IOException{
        mobjBR.close();
    }
    /**
     * Establece los rangos de cada campo en el registro del archivo
     * @param liRangos Rangos de lso campos.
     */
    public void setRangos(int [] liRangos){
        miRango=liRangos;
    }
    /**
     * Lee cada linea del archivo
     * @return true, si existen más lineas que leer
     * @throws IOException En caso de no poder leer la siguiente línea.
     */
    public boolean leeLinea()throws IOException,StringIndexOutOfBoundsException{
      
        mstrValor = new String[miRango.length];
        mstrLinea = mobjBR.readLine();
        if(mstrLinea==null){
            return false; 
        }

         int liTmp=0;
         for(int i=0;i<miRango.length;i++){
            
            //para los pagares
            /*if(i == (miRango.length-1)){
                miRango[i] = mstrLinea.length() - 43;
            }*/
            
             mstrValor[i]= mstrLinea.substring(liTmp,miRango[i]+liTmp);
            liTmp+=miRango[i];
        }
        return true;
    }
    
    
    
    /**
     * Lee cada linea del archivo
     * @return true, si existen más lineas que leer
     * @throws IOException En caso de no poder leer la siguiente línea.
     */
    public boolean leeLineaAplitudes()throws IOException,StringIndexOutOfBoundsException{
      
        mstrValor = new String[miRango.length];
        mstrLinea = mobjBR.readLine();
        if(mstrLinea==null){
            return false; 
        }   
        
        
        System.out.println("longitud "+mstrLinea.length());
         for(int i=0;i<miRango.length;i++){
        	 int longitud=Integer.valueOf(posInicial[i])+Integer.valueOf(miRango[i]);
        	 System.out.println("pos ini "+posInicial[i]);
        	 System.out.println(mstrLinea);
        	 System.out.println("pos fin "+longitud);   
             mstrValor[i]= mstrLinea.substring(posInicial[i],longitud);
         }
        
        return true;
    }
    public String [] getValores(){
        return mstrValor;
    }
    public String getLinea(){
       return mstrLinea;
    }
    
    /**
     * Getter for property mobjBR.
     * @return Value of property mobjBR.
     */
    public java.io.BufferedReader getBR() {
        return mobjBR;
    }
    
    /**
     * Setter for property mobjBR.
     * @param mobjBR New value of property mobjBR.
     */
    public void setBR(java.io.BufferedReader mobjBR) {
        this.mobjBR = mobjBR;
    }
    /**
     * Establece el archivo a ser leido
     * @param lstrNombre Nombre del archivo a ser leido
     * @param lstrRutaFisica Ruta del archivo
     * @throws IOException En caso de no encontrar el archivo (lstrRutaFisica+lstrNombre)
     */
    public void setArchivo(Reader reader )throws IOException{
        mobjBR= new BufferedReader(reader );
    }

    
}