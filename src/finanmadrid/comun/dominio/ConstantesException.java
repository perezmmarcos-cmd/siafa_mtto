/**
 * ConstantesException.java  1.0	07/01/2005
 *
 * Copyright 2004 Hildebrando S.A. Todos los derechos reservados.
 */
package finanmadrid.comun.dominio;

/**
 * Constantes usada para la excepcion
 *
 * @author Oliver Murillo Cornejo
 * @version 1.0.0, 03/10/2003
 */
public class ConstantesException {
    /**
     * Constante utilizada para la generacion de errores ocurridos cuando el
     * una baja o modificacion no existe el registros a afectar
     */
    public static final int REGISTRO_INEXISTENTE = 1;

    /**
     * Este error no debe de ocurrir pero esta con la finalidad de
     * proporcionar un error generico en el alta
     */
    public static final int INSERCION_INVALIDA = 2;

    /**
     * Constante utilizada para el manejo de error cuando no existe
     * informacion asociada a un catalogo.
     */
    public static final int DATOS_ASOCIADOS = 3;

    /**
     * Constante utilizada para el manejo de error cuando el registro esta
     * duplicado
     */
    public static final int REGISTRO_DUPLICADO = 4;

    /**
     * Constante utilizada para el manejo de error cuando ya posicion esta
     * ocupada
     */
    public static final int POSICION_OCUPADA = 5;

    /**
     * Constante utilizada para el manejo de error cuando ya posicion esta
     * ocupada
     */
    public static final int BAJA_DATOS_RELACIONADOS = 6;

    /**
     * Formato Incorrecto
     */
    public static final int FORMATO_INCORRECTO = 7;

    /**
     * valor invalido
     */
    public static final int VALOR_INVALIDO = 8;

    /**
     * Parser incorrecto
     */
    public static final int ERROR_PARSER = 9;

    /**
     * Error de lectura
     */
    public static final int ERROR_LECTURA_ARCHIVO = 10;

    /**
     * El formato del archivo es incorrecto
     */
    public static final int FORMATO_ARCHIVO_INVALIDO = 11;

    /**
     * No existen datos
     */
    public static final int NO_DATOS = 12;

    /**
     * Fecha inválida
     */
    public static final int FECHA_INVALIDA = 13;

    /**
     * Usuario Incorrecto
     */
    public static final int USUARIO_INVALIDO = 14;

    /**
     * Constante utilizada para el manejo de error cuando la Fecha en cuestión
     * esta fuera del Periodo Comercial
     */
    public static final int FECHA_SIN_OPERACION_COMERCIAL = 15;

    /**
     * Constante utilizada para el manejo de error cuando la KC ya existe
     */
    public static final int KC_YAEXISTE = 16;

    /**
     * Constante utilizada para el manejo de error cuando la KC ya ha sido
     * aplicada
     */
    public static final int KC_APLICADA = 17;

    /**
     * Constante utilizada para el manejo de error cuando la fecha inicial
     * para la vigencia de la KC es inválida
     */
    public static final int FECHAINI_INVALIDA_KC = 18;

    /**
     * Error de carga datos incorrectos
     */
    public static final int CARGA_ARCHIVO_INCORRECTA = 19;
    
    /**
     * Error de Plantilla no definida
     */
    public static final int PLANTILLA_NO_EXISTE = 20;

    /**
     * Error de Variables no definidas
     */
    public static final int VARIABLES_NO_DEFINIDAS = 21;

    /**
     * Error de Archivo Vacío
     */
    public static final int ARCHIVO_VACIO = 22;

    /**
     * Error de Archivo Inexistente
     */
    public static final int ARCHIVO_INEXISTENTE = 23;

    /**
     * Error que indica que la Tarea no se puede ejecutar
     */
    public static final int NO_EJECUTAR = 24;
 
    /**
     * Error que indica que no se pudo ejecutar la limpieza de tablas
     */
    public static final int BAJA_INVALIDA = 25;

    /**
     * Error que indica que no se puede rehacer la tarea 
     */
    public static final int TAREA_NO_REHACER = 26;
    
    /**
     * Error que indica que la factura ya fue validada
     */
    public static final int FACTURA_VALIDADA = 27;

	
    
    /**
     * Error que indica que el nuevo año y mes de contrato no cumplen con 
     * la propuesta
     */
    public static final int PROPUESTA_INVALIDA = 28;
    
    /**
     * Error que indica que la factura de ajuste ha sido rechazada debido a que 
     * el ajuste es mayor que el importe.
     */
    public static final int FACTURA_RECHAZADA = 29;
    
    /**
     * Error que indica que el rol esta asociado a un usuario y al ejecutarse 
     * al acción de elimnar, no se puede eliminar este rol. 
     */
    public static final int ROL_ASOCIADO_USUARIO = 30;
    
    /**
     * Error que indica que la fecha de la factura normal, factura de ajuste 
     * o nota de crédito no coincide con la fecha proporcionada por el usuario.
     */
    public static final int FECHA_DIFERENTE = 31;
    
    /**
     * Error que generado cuando al realizar un proceso batch no se encuentra
     * el registro
     */
    public static final int REGISTRO_BATCH_INEXISTENTE = 32;

    /**
     * Error que indica que la tarea no pertenece al Pee 
     */
    public static final int TAREA_NO_PEE = 33;
    
    /**
     * Error al calcular la Energía neta al no contar todos los factores 
     * de planta
     */
    public static final int FACTORES_FALTANTES = 34;
    
    /**
     * Error cuando la fecha esta ocupada por un productor, unidad y tipo manto 
     */
    public static final int FECHA_OCUPADA = 35;
    
    /**
     * Error que generado cuando al realizar un proceso batch tiene una division
     * entre cero 
     */
    public static final int REGISTRO_BATCH_DIVISION_ZERO = 36;

    /**
     * Error generado cuando se desea calular el uso de combustible y no se 
     * cuente con tal factor
     */
    public static final int FALTA_CTUN = 37;
    
    /**
     * Error generado cuando se desea calular el uso de combustible y no se 
     * cuente con tal factor
     */
    public static final int FACTOR_PCS = 38;

    /**
     * Error generado cuando se trata de bloquear el grafo para un productor 
     * en un mes y anio.
     */
    public static final int GRAFO_EN_PROCESO = 40;
    
    /**
     * Error generado cuando se trata de crear otro presupuesto original 
     * autorizado
     */
    public static final int PRESUPUESTO_AUTORIZADO = 41;
    
    /**
     * Error generado al no tener los suficientes valores del PSMR anuales
     */
    public static final int FACTOR_PSMR = 42;
    
    /**
     * Error que indica que el pendiente asociado a la nota de credito o factura
     * de ajuste no existe.
     */
    public static final int PENDIENTE_INEXISTENTE = 43;
    
    /**
     * Error que indica que la Tarea no se puede ejecutar por que las tareas 
     * del dia anterior no se han realizado.
     */
    public static final int NO_EJECUTAR_DIA_ANTERIOR = 44;
    
    /**
     * Error que indica que un error al realizar la preclasificacion de la
     * bitacora de eventos.
     */
    public static final int ERROR_PRECLASIFICAR_BITACORA = 45;
    
    /**
     * Constante que indica que la preclasificacion ya se realizo para el dia 
     * anterior.
     */
    public static final int PRECLASIFICA_BE_REALIZADA = 46;
    
    /**
     * Constante que indica que no se puede autorizar eventos con tipos
     * de eventos que se contraponen.
     */
    public static final int EVENTO_INVALIDO = 47;
    
    /**
     * Constante que indica que no se puede autorizar un evento debido a que no 
     * existe un evento autorizado requerido.
     */
    public static final int EVENTO_REQUERIDO = 48;
    
    /**
     * Constante que indica que no se puede autorizar
     * un evento de tipo Desconocido.
     */
    public static final int EVENTO_NO_AUTORIZAR = 49;
    
    /**
     * Constante que indica que no se puede realizar la autorizacion debido
     * a que no se ha realizado la preclasificación de Eventos.
     */
    public static final int PRECLASIFICA_REQUERIDA = 50;
    
    /**
     * Constante que indica que no se puede autorizar
     * un evento debido a que el rango de fechas especificado contien dias sin
     * operacion comercial.
     */
    public static final int PERIODO_SIN_OPERACION_COMERCIAL = 51;
    
    /**
     * Constante que indica que no se termino con éxito la calificacion de PVC.
     */
    public static final int CAL_PVC_INCORRECTA = 52;
    
    /**
     * Constante que indica que no se termino con éxito el castigo de PVC.
     */
    public static final int CAS_PVC_INCORRECTA = 53;    
    
    /**
     * Constante que indica que el formato del nombre de archivo de facturación
     * es incorrecto.
     */
    public static final int FORMATO_NOM_ARCH = 54;

    /**
     * Constante que indica que un evento es requerido para la exitencia de otro.
     */
    public static final int EVENTO_REQUISITO = 55;
    
    /**
     * Constante que indica que no se ha realizado el Cálculo
     * de la Energía Neta.
     */
    public static final int ENERGIA_REQUERIDA = 56;
    
    /**
     * Error de que ya fue validado el valor
     */
    public static final int VALIDADO = 57;
    
    /**
     * La cuenta contable no existe
     * 
     */
    public static final int ERROR_CUENTA_CONTABLE = 58;
    
    /**
     * La cuenta contable no existe
     * 
     */
    public static final int MODIFICACION_INVALIDA = 59;
    
    /**
     * La cuenta contable no existe
     * 
     */
    public static final int MM_NO_ASOCIADO = 60;
    
    /**
     * La cuenta contable no existe
     * 
     */
    public static final int CARGO_NO_ASOCIADO = 61;
    
    /**
     * Ajuste inválido
     */
    public static final int AJUSTE_INVALIDO = 62;
    
    /**
     * La cuenta contable no existe
     * 
     */
    public static final int VARIABLE_DEFINIDA = 63;
    
    /**
     * La cuenta contable no existe
     * 
     */
    public static final int VARIABLE_EN_MODULO = 64;
    
    /**
     * Cargar valores en cero
     * 
     */
    public static final int CARGAR_VALOR_CERO = 65;
    
    /**
     * Constante que indica que la fecha de fin de un evento de 
     * CDD es incorrecta. 
     */
    public static final int FECHA_FIN_CDD = 66;
    
    /**
     * Constante que indica que no existe documento anterior a la 
     * factura de ajuste ó nota de credito
     */
    public static final int DOCUMENTO_INEXISTENTE = 67;
    
    /**
     * Constante que indica que la factura anterior no ha sido validada.
     */
    public static final int FACTURA_ANTERIOR_INVALIDADA = 68;

    /**
     * Constante que indica que la no se puede modificar una PVC autorizada
     */
    public static final int NO_MODIFICA_PVC = 69;
    
    /**
     * Constante que indica que hay datos inconsistentes.
     */
	public static final int DATOS_INCONSISTENTES = 70;
	
	/**
     * Constante que indica que no se pudo realizar la comparación de los cargos.
     */
	public static final int COMPARACION_INCONSISTENTE = 71;
	
	/**
	 *  Fecha sin periodo comercial en la propuesta economica
	 */
	public static final int FECHA_SIN_PERIODO = 72;
	
	/**
	 *  Constante que indica que no se realizo la insercion de un modelo mat.
	 */
	public static final int INSERCION_MM = 73;
	
	/**
	 *  Constante que indica que no se puede realizar el recalculo del presupuesto
	 * porque no existen datos
	 */
	public static final int RECALCULO_PRES_INVALIDO = 74;
	
	/**
	 *  Constante que indica que el mnemónico para esa variable ya existe.
	 */
	public static final int MNEMONICO_DUPLICADO = 75;
	
	/**
	 * Esté error ocurre cuando no se dan de alta los datos en la Bd, así
	 * podemos hacer más descriptivo nuestro mensaje de error.
	 */
    public static final int INSERCION_OPCION_INVALIDA = 76;
    
    /**
     * Error porque no está elegido enero para insertar el valor
     */
    public static final int INSERCION_ENERO = 77;
    
    /**
     * Constante utilizada para el manejo de error cuando el registro esta
     * duplicado y no se puede consultar debido a que pertenece a otro usuario
     */
    public static final int REGISTRO_DUPLICADO_REPORTEADOR = 78;
    
    /**
     * Constante utilizada para el manejo de error cuando los valores en 
     * las formulas no se encuentran completos
     */
    public static final int FORMULAS_VALORES_INCOMPLETOS = 79;
    
    /**
     * Constante utilizada para el manejo de error cuando los variables
     * no se encuentran en las formulas
     */
    public static final int FORMULAS_VARIABLES_FALTANTES = 80;
    
    /**
     * Constante que indica que no existe documento anterior a la 
     * factura de ajuste ó nota de credito cuando se quiere modificar el importe
     * del documento.
     */
    public static final int DOCUMENTO_ANTERIOR_INEXISTENTE = 81;
    
    
}

