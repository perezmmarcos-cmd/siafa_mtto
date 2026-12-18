package hildebrando.framework.util;


import hildebrando.framework.logging.Logger;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;


/**
 *
 * FormatDate es una clase de utileria para el formateo de objetos de tipo <code>Date</code> a <code>String</code>.
 * @version 1.0
 * @author Gerardo Meza Gonzalez. ESCOM
 *
 */

public class FormatDate {
        /**
         * Define la localidad
         */
    private static Locale loc_mx = new Locale( "es", "MX" );

    /**
     * Define el formato por Default para las fechas, se definio asi por el manejo de fechas en la BD Oracle.
     */
        private static SimpleDateFormat sdf = new SimpleDateFormat( "yyyy-MM-dd HH:mm:ss", loc_mx );

        /**
         * Define el formato corto por Default para las fechas, se definio asi por el manejo de fechas en la BD Oracle.
         */
        private static SimpleDateFormat sdf_short = new SimpleDateFormat( "yyyy-MM-dd", loc_mx );

        /**
     * Convierte una fecha que tiene el formato <var>formatOrig</var> a una
     * fecha con el formato <var>formatDest</var>
         * @param formatOrig Formato de la fecha en la que se encuentra originalmente el string de fecha
         * @param formatDest Formato  destino al cual queremos convertir el string de fecha
         * @param fecha String que representa la fecha
         * @return "-" si ocurre un error al formatear la fecha
         *
         */
    public static String format( String formatOrig, String formatDest, String fecha ){
        try{
            SimpleDateFormat sdfo = new SimpleDateFormat( formatOrig, loc_mx );
            SimpleDateFormat sdfd = new SimpleDateFormat( formatDest, loc_mx );
            return sdfd.format( sdfo.parse( fecha ) );
        } catch (Exception e){
            return "-";
        }
    }

        /**
         * Convierte una fecha a un string con el formato <var>formatDest</var>
         * @param formatDest Formato destino al cual queremos convertir la fecha
         * @param fecha String que representa la fecha
         * @return "-" si ocurre un error al formatear la fecha
         *
         */
    public static String format( String formatDest, Date fecha ){
        try{
            SimpleDateFormat sdfd = new SimpleDateFormat( formatDest, loc_mx );
            return sdfd.format( fecha );
        } catch (Exception e){
          Logger.log(Logger.INFO,
                 "Class FormatDate method fomat():" + e.toString());

                        return "-";
        }
    }

        /**
         * Convierte una fecha a un string con el formato corto definido en la clase como default.
         * @param fecha String que representa la fecha
         * @return "-" si ocurre un error al formatear la fecha
         *
         */
    public static String shortFormat( Date fecha ){
        try{
            return sdf_short.format( fecha );
        } catch (Exception e){
          Logger.log(Logger.INFO,
                     "Class FormatDate method shortFomat():" + e.toString());

                        return "-";
        }
    }

    /**
     * Regresa la fecha en el formato dd/MM/yyyy HH:mm:ss
     * @param fecha Date con la fecha a formatear
     * @return String con la fecha formateada
     */
    public static String format( Date fecha ){
        try{
            return sdf_short.format( fecha );
        } catch (Exception e){
          Logger.log(Logger.INFO,
                     "Class FormatDate method fomat():" + e.toString());

                        return "-";
        }
    }
    /**
     * Convierte un string de fecha al formato especificado
     * @param format formato de la fecha
     * @param fecha fecha a convertir
     * @return Date
     */
    public static Date parse( String format, String fecha ){
        try{
            SimpleDateFormat sdfd = new SimpleDateFormat( format, loc_mx );
            return new java.sql.Date( sdfd.parse( fecha ).getTime() );
        } catch (Exception e){
            //e.printStackTrace();
            Logger.log(Logger.INFO,
                       "Class FormatDate method parse():" + e.toString());

            return null;
        }
    }

        /**
         * Convierte un string de fecha al formato establecido por default: <code>yyyy-MM-dd HH:mm:ss</code>
         * @param fecha fecha a convertir
         * @return Date
         */
        public static Date parse( String fecha ){
                try{
                        return new java.sql.Date( sdf.parse( fecha ).getTime() );
                } catch (Exception e){
                        //e.printStackTrace();
                        Logger.log(Logger.INFO,
                                   "Class FormatDate method parse():" + e.toString());

                        return null;
                }
        }

        /**
         * Valida si la fecha especificada en el String es valido con el formato proporcionado.
         * @param format Formato con el se validara la fecha
         * @param fecha String con la fecha
         * @return <code>true</code> si la fecha coincide con el formato <code>false</code> en otro caso
         *
         */
    public static boolean validate( String format, String fecha ){
        try{
            SimpleDateFormat sdfd = new SimpleDateFormat( format, loc_mx );
//            sdfd.setLenient( true );
            sdfd.parse( fecha );
            return true;
        } catch (Exception e){
            //e.printStackTrace();
            Logger.log(Logger.INFO,
                       "Class FormatDate method validate():" + e.toString());

        }

        return false;
    }
        /**
         * Completa el string de fecha con el formato especificado.
         * @param format Formato con el se completara la fecha
         * @param fecha String con la fecha trunca.
         * @return String con la fecha completa
         *
         */
        public static String complete( String format, String fecha ){
                try{
                        SimpleDateFormat sdfd = new SimpleDateFormat( format, loc_mx );
                        sdfd.setLenient( true );

                        return sdfd.format(sdfd.parse( fecha ));

                } catch (Exception e){
                        //e.printStackTrace();
                        Logger.log(Logger.INFO,
                                   "Class FormatDate method complete():" + e.toString());

                        return "-";
                }
        }

   public static String correctDate(String Fecha){
      int x=0;
        while(x<=Fecha.length() && !Fecha.substring(x,x+1).equals(" "))
            x++;
        if(x == 8)
               Fecha="0"+Fecha.substring(0,1)+"/"+"0"+Fecha.substring(2,3)+"/"+Fecha.substring(4,8);
        if(x == 9)
          if(Fecha.substring(1,2).equals("/"))
             Fecha="0"+Fecha.substring(0,1)+"/"+Fecha.substring(2,4)+"/"+Fecha.substring(5,9);
          else
            Fecha = Fecha.substring(0,2)+"/"+"0"+Fecha.substring(3,4)+"/"+Fecha.substring(5,9);
        if(x == 10)
          return Fecha;
    return Fecha;
  }
}
