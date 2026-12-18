package hildebrando.framework.security;


import hildebrando.framework.logging.Logger;

import org.apache.commons.codec.base64.Base64;

public class CadenaB64 {
    private String cifrada;
    private String normal;
    private Base64 base64;
    private byte[] bytesCifrados;
    private byte[] bytesNoCifrados;

    /* cifrar una cadena */
    private String txtclaro;
    private String txtcifrado;
    /**
     * Creates a new instance of Cadena64
     * @param cadena String
     */
    public CadenaB64(String cadena) {
        this.setCifrada(cadena);
        base64 = new Base64();
    }

    public CadenaB64(){
    }
    public void setCifrada(String cifrada){
        this.cifrada = cifrada;
        this.bytesCifrados = getCifrada().getBytes();
    }
    public String getCifrada(){
        return this.cifrada;
    }
    public void setNormal(byte[] bytes) {
        try{
            this.normal = new String(bytes, "UTF8");;
        }catch(Exception e){
            e.printStackTrace();
            Logger.log(Logger.INFO , "Exception in DataView.java method setNormal()");
        }
    }
    public String getNormal(){
        this.bytesNoCifrados = base64.decode(this.bytesCifrados);
        this.setNormal(bytesNoCifrados);
        return this.normal;
    }

    public  String cifra(String cadena) {
        String datoscifrados = "";
        byte[] claros = cadena.getBytes();
        byte[] cifrados;
        Base64 b = new Base64();
        cifrados = b.encode(claros);

        try {
            datoscifrados = new String(cifrados, "UTF8");
        } catch (Exception e) {
          Logger.log(Logger.ERROR , "Exception in CadenaB64.java method cifra()");
        }
        return datoscifrados;
    }
    
    public  String descifra(String cadena) {
        String datosdescifrados = "";
        byte[] claros = cadena.getBytes();
        byte[] descifrados;
        Base64 b = new Base64();
        descifrados = b.decode(claros);

        try {
        	datosdescifrados = new String(descifrados, "UTF8");
        } catch (Exception e) {
          Logger.log(Logger.ERROR , "Exception in CadenaB64.java method cifra()");
        }
        return datosdescifrados;
    }
}
