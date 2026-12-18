package finanmadrid.util;

public class ConstantsText {

    public static final String FINANHIBERNATECFG = "/hibernate.cfg.xml";
    public static final String CONFIGDIR_PROPERTY_NAME = "configdir";
    public static final String ERRORES_FILENAME = "errores.xml";
    public static final String LOG4JPROPS_FILENAME = "log4j.properties";
    public static final String INICIO_ACTION = "/Login.do";
    public static final String ERROR_PAGE = "Error.do";
    public static final Long PARAMETRO_BURO_HOST = 1L;
    public static final Long PARAMETRO_BURO_PUERTO = 2L;
    public static final Long PARAMETRO_BURO_USUARIO = 3L;
    public static final Long PARAMETRO_BURO_PASSWORD = 4L;
    public static final Long PARAMETRO_EMAIL_ORIGEN = 5L;
    public static final Long PARAMETRO_EMAIL_HOST = 6L;
    public static final Long PARAMETRO_EMAIL_PORT = 7L;
    public static final Long PARAMETRO_EMAIL_USER = 8L;
    public static final Long PARAMETRO_EMAIL_CLAVE = 9L;
    public static final Long PARAMETRO_EMAIL_AUTH = 10L;
    public static final Long PARAMETRO_EMAIL_SSL = 11L;
    public static final Long PARAMETRO_FECHA_CAMBIO_PASSWORD = 12L;
    public static final String TIPO_PERSONA_FISICA = "F";
    public static final String TIPO_PERSONA_MORAL = "M";
    public static final String PRESCRIPTOR= "PRESCRIPTOR";
    public static final String PERFIL_RIESGOS= "PERFIL_RIESGOS"; //0 administrator 84 analista 3 coordinador 4 asesor financiero
    
    public static final String PERFIL_ADMINISTRADOR= "A";
    public static final String PERFIL_ANALISTA= "R";
    public static final String PERFIL_COORDINADOR= "C";
    public static final String PERFIL_FINANCIERO= "F";
    
    
    
    public static final int PERSONA_FISICA = 1;
    public static final int PERSONA_MORAL = 2;
    
    //Status operations
    public static final Long STATUS_EN_PROCESO = 1L;
    public static final Long STATUS_APROVADO = 4L;
    public static final Long STATUS_RECHAZADO = 5L;
    public static final Long STATUS_CANCELADO = 16L;
    public static final Long STATUS_RECONSIDERAR = 26L;    
    public static final Long STATUS_CONDICIONADO = 28L;
    public static final Long STATUS_VERIFICADO = 29L;    
    public static final Long STATUS_INGRESADA = 27L;
    public static final Long STATUS_IMPRESO = 11L;
    public static final Long STATUS_PREAPROVADA = 30L;
    
    public static final int TITULAR = 1;
    public static final int AVAL = 2;
    public static final int DEPOSITARIO = 3;
    public static final int CONYUGE = 4;
    public static final int REFERENCIA_COMERCIAL = 5;
    public static final int EMPLEO = 6;
    public static final int BENEFICIARIO = 7;
    public static final int VEHICULO = 8;
    public static final int REFERENCIA_PERSONAL = 9;
    
    public static final int STATUS_AUTENTICADO = 1;
    public static final int STATUS_NO_AUTENTICADO = 2;
    public static final int STATUS_NO_HIT = 3;
    public static final int STATUS_ERROR_SERVICIO = 4;
    
    public static final long FORMA_AUTENTICACION_EN_LINEA = 1;
    public static final long FORMA_AUTENTICACION_TELEFONICA = 2;
    public static final long FORMA_AUTENTICACION_FAX = 3;
    public static final long FORMA_AUTENTICACION_POR_ORIGINAL = 4;
    
    
    public static final int STATUS_RESPUESTA_REPORTE = 1;
    public static final int STATUS_RESPUESTA_ERROR = 2;
    public static final int STATUS_RESPUESTA_AUTENTICACION = 3;
    public static final int STATUS_RESPUESTA_REPORTE_ANTERIOR = 4;
   
    public static final int ACCESORIO_DOMICILIO = 1;
    public static final int ACCESORIO_TELEFONO = 2;
    public static final int ACCESORIO_EMPLEO = 3;
    public static final int ACCESORIO_PROSPECTOS_FISICOS = 4;
    public static final int ACCESORIO_REFERENCIAS_BANCARIAS = 5;
    public static final int ACCESORIO_INFORMACION_ECONOMICA_FISICA = 6;
    public static final int ACCESORIO_FISICAS = 7;
    public static final int ACCESORIO_COTIZACIONES = 8;
    public static final int ACCESORIO_PROSPECTOS_MORALES = 9;
    public static final int ACCESORIO_DOCUMENTOS = 10;
    public static final int ACCESORIO_AUTENTICACION_BURO = 11;	
    public static final int ACCESORIO_INFORMACION_JURIDICA_MORAL = 12;
    public static final int ACCESORIO_REFERENCIAS_BURO = 13;
    public static final int ACCESORIO_VEHICULO = 14;
    public static final int ACCESORIO_INFORMACION_ECONOMICA_MORAL = 15;
    public static final int ACCESORIO_OBSERVACIONES = 16;
    public static final int ACCESORIO_REFERENCIA_PERSONAL = 17;
    public static final int ACCESORIO_CONYUGE = 18;
    public static final int ACCESORIO_BENEFICIARIO = 19;
    public static final int ACCESORIO_REFERENCIAS_COMERCIALES = 20;
    public static final int ACCESORIO_DEPOSITARIO = 21;
    
    //draft 2
    public static final int ACTIVA = 0;
    public static final int JURIDICO = 0;
}