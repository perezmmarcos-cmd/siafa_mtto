package hildebrando.framework.util;

public class FormatStringPagos {
  public FormatStringPagos() {
  }

  public static String obtieneSecuencia(String cadena){
    String secuencia = "";
        try{
       if(cadena.length() > 0){
         for(int i=0; i<cadena.length(); i++){
           if(cadena.charAt(i) == '<'){
             i++;
           }
           while(cadena.charAt(i) != ','){
             secuencia = secuencia + cadena.charAt(i);
             i++;
           }
           while(cadena.charAt(i) != '>'){
             i++;
           }
         }
         return secuencia;
       }
       return secuencia;
    }catch(Exception e){
       return "secuencia";
    }
  }

    public static String obtieneImporte(String cadena){
    String importe = "";
        try{
       if(cadena.length() > 0){
         for(int i=0; i<cadena.length(); i++){
           if(cadena.charAt(i) == '<'){
             i++;
           }
           while(cadena.charAt(i) != ','){
             i++;
           }
           if(cadena.charAt(i) == ','){
             i++;
           }
           while(cadena.charAt(i) != '>'){
             importe = importe + cadena.charAt(i);
             i++;
           }
         }
         return importe;
       }
       return importe;
    }catch(Exception e){
       return "importe";
    }
  }

  public static String obtieneCadaPago(int numPago, String cadena){
    String pago = "";
    int aux = 0;
        try{
       if(cadena.length() > 0){
         for(int i=0; i<cadena.length(); i++){
           while(aux != numPago){
             pago = "";
             if(cadena.charAt(i) == '<'){
               pago = pago + cadena.charAt(i);
               i++;
             }
             while(cadena.charAt(i) != '>'){
               pago = pago + cadena.charAt(i);
               i++;
             }
             if(cadena.charAt(i) == '>'){
               pago = pago + cadena.charAt(i);
               i++;
             }
             aux ++;
            }
         }
         return pago;
       }
       return pago;
    }catch(Exception e){
       return "pago";
    }
  }

  public static int obtieneNumeroPagos(String cadena){
    int aux = 0;
        try{
       if(cadena.length() > 0){
         for(int i=0; i<cadena.length(); i++){
             if(cadena.charAt(i) == '<'){
               i++;
             }
             while(cadena.charAt(i) != '>'){
               i++;
             }
             if(cadena.charAt(i) == '>'){
               i++;
             }
             aux ++;
         }
         return aux;
       }
       return aux;
    }catch(Exception e){
       return 0;
    }
  }

  public static String existePagoSecuencia(String numPago, String cadena){
    String pago = "";
    String importe = "";
    int aux = 0;
        try{
       if(cadena.length() > 0){
         for(int i=0; i<cadena.length(); i++){
             pago = "";
             if(cadena.charAt(i) == '<'){
               i++;
             }
             while(cadena.charAt(i) != ','){
               pago = pago + cadena.charAt(i);
               i++;
             }
             if(pago.trim().equals(numPago)){
               if(cadena.charAt(i) == ','){
                 i++;
               }
               while(cadena.charAt(i) != '>'){
                 importe = importe + cadena.charAt(i);
                 i++;
               }
               return "1";
             }else{
               while(cadena.charAt(i) != '>')
                 i++;
             }
         }
         return "0";
       }
       return pago;
    }catch(Exception e){
       return "0";
    }
  }


  public static String obtienePagoSecuencia(String numPago, String cadena){
    String pago = "";
    String importe = "";
    int aux = 0;
        try{
       if(cadena.length() > 0){
         for(int i=0; i<cadena.length(); i++){
             pago = "";
             if(cadena.charAt(i) == '<'){
               i++;
             }
             while(cadena.charAt(i) != ','){
               pago = pago + cadena.charAt(i);
               i++;
             }
             if(pago.trim().equals(numPago)){
               if(cadena.charAt(i) == ','){
                 i++;
               }
               while(cadena.charAt(i) != '>'){
                 importe = importe + cadena.charAt(i);
                 i++;
               }
               return importe;
             }else{
               while(cadena.charAt(i) != '>')
                 i++;
             }
         }
         return "0";
       }
       return pago;
    }catch(Exception e){
       return "pago";
    }
  }


}
