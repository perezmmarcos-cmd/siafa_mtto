package finanmadrid.constantes;

import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.Str;

/**
 * Constates del Modulo de Aperturas. 
 * 
 * @author amarroquin
 */
public class AperturaConstantes {
	
	// Prospecto Operacion
	public static final Long ESTATUS_PARCIAL = 17L;
	public static final Long MAX_REF_COMERCIALES = 3L;
	public static final Long MAX_REF_PERSONALES = 2L;
	public static final Long MIN_INF_ECONOMICA = 1L;
	public static final Long MIN_EMPLEOS = 1L;
	public static final Long MIN_VEHICULOS = 1L;
	public static final Long MIN_CONTIZACIONES = 1L;
	public static final String NO_ACTIVO = "N";
	public static final String ACTIVO = "S";
	//	accesories
	public static final int DOMICILIO_ACTUAL = 0;
	public static final int DOMICILIO_ANTERIOR = 1;
	
	public static final Integer EMPLEO_ACTUAL = 0;
	public static final Integer EMPLEO_ANTERIOR = 1;
	
	public final static Long TIPO_ROL_LONG = 2L;
	
	public final static Long EXTRANJERO = 33L;
	
	public static Integer MAX_ACCIONISTAS = 5;
	public static Integer PARTICIPACION_TOTAL = 100;
	public static Long    EXCENTO_IVA = 5L;
	
	public static String    USUARIO_WS_LORANT =   "USUARIO_WS_LORANT";
	public static String    PASSWORD_WS_LORANT =  "PASSWORD_WS_LORANT";
	public static String    TIPO_PAQUETE_LORANT = "TIPO_PAQUETE_LORANT";
	public static String    ID_NUEVAS =			  "ID_NUEVAS";
	public static String    ID_EMPLEADO =		  "ID_EMPLEADO";
	public static String    ID_OPERACION =		  "ID_OPERACION";
	public static String    ID_FORMA_PAGO =		  "ID_FORMA_PAGO";
	public static String    ID_FORMA_PAGO_MULTI = "ID_FORMA_PAGO_MULTI";
	public static String    ID_CLIENTE_NUEVO =	  "ID_CLIENTE_NUEVO";
	public static String    ID_CLIENTE_SEMINUEVO =	"ID_CLIENTE_SEMINUEVO";
	public static String    PRIMA_TOTAL =         "PRIMA_TOTAL";
	public static String    NUMERO_AGENCIA =      "NUMERO_AGENCIA";
	public static String    ID_ASEGURADORA =      "ID_ASEGURADORA";
	public static String    ID_PLAZO_FINANCIADO = "ID_PLAZO_FINANCIADO";
	public static String    TIME_OUT_WS_LORANT =  "TIME_OUT_WS_LORANT";
	public static String    PROPIEDADES_KEY_STORE = "PROPIEDADES_KEY_STORE";
	public static String    PATH_KEY_STORE = "PATH_KEY_STORE";
	public static String    VERIFICAR_VALIDACIONES_FALTANTES_DE_PLD = "VERIFICAR VALIDACIONES FALTANTES DE PLD"; 
	public static String    LA_SOLICITUD_FUE_RECHAZADA_POR_CUMPLIMIENTO = "LA SOLICITUD FUE RECHAZADA POR CUMPLIMIENTO";
	public static String    IMPRIMIR_SOLICITUD = "IMPRIMIR_SOLICITUD";
	
	public static String    USO_VEHICULO_MAPFRE =      "USO_VEHICULO_MAPFRE";
	
//	public static Long    ID_TIPO_BROKER_MAPFRE = 1L;
//	public static Long    ID_TIPO_BROKER_LORANT = 2L;
	
	public static String  VALIDADOR_COTIZACION_FINANCIADO = "VALIDADOR_COTIZACION_FINANCIADO"; 
	public static String  SEGURO_GRATIS = "SEGURO_GRATIS"; 
	public static Integer      IVA_FRONTERA = 1;
	public static Integer      IVA_NORMAL = 2;
	
	public static String    DOCUMENTUM_SOLICITUD_ACTIVO =  "DOCUMENTUM_SOLICITUD_ACTIVO";
	public static String    VALIDADOR_TIPO_FINANCIAMIENTO = "VALIDADOR_TIPO_FINANCIAMIENTO";
	
	public static String	CATEGORIA_DOCUMENTO = "REGI_FP";
	public static Long	CATEGORIA_DOCUMENTO_L = 17L;
	
	public static String    METODO_WS_MURGUIA =    "METODO_WS_MURGUIA";
	public static String    USUARIO_WS_MURGUIA =    "USUARIO_WS_MURGUIA";
	public static String    CLAVE_WS_MURGUIA =      "CLAVE_WS_MURGUIA";
	public static String    DANO_MATERIAL_MURGUIA = "DANO_MATERIAL_MURGUIA";
	public static String    ROBO_TOTAL_MURGUIA = 	"ROBO_TOTAL_MURGUIA";
	public static String    FORMA_PAGO_MURGUIA = 	"FORMA_PAGO_MURGUIA";
	public static String    TIPO_SUMA_ASEGURADA_MURGUIA = "TIPO_SUMA_ASEGURADA_MURGUIA";
	public static String    DANO_MATERIAL_MAZDA_MURGUIA = "DANO_MATERIAL_MAZDA_MURGUIA";

	public static String    TARIFA_EMPLEADOS = "TARIFA_EMPLEADOS";
	public static String    HOLD_DATE_COBRANZA = "HOLD_DATE_COBRANZA";
	
	public static Long    PERFIL_TESORERIA = 119L;
	public static Long    PERFIL_ADMINISTRACION = 118L;
	public static Long    PERFIL_ADMINISTRACION_GERENTE = 116L;
	public static Long    PERFIL_SIAFA = 0L;
	
	public static String ID_PROVEEDOR_PLUS_KEY = "ID_PROVEEDOR_PLUS_KEY";
	public static String ID_PROVEEDOR_CERO_DEDUCIBLE = "ID_PROVEEDOR_CERO_DEDUCIBLE";
	public static String ID_PROVEEDOR_LLANTA_RIN = "ID_PROVEEDOR_LLANTA_RIN";
	public static String ID_PROVEEDOR_SERV_FUNERARIOS = "ID_PROVEEDOR_SERV_FUNERARIOS";
	public static String ID_PROVEEDOR_CAR_COVER = "ID_PROVEEDOR_CAR_COVER";
	public static String SWITCH_EXPEDIENTES_CIBANCO = "SWITCH_EXPEDIENTES_CIBANCO";
	
	public static String SWITCH_RFC_PERSONA_FISICA_ACTUALIZA = "SWITCH_RFC_PERSONA_FISICA_ACTUALIZA";
	public static Integer APLICACION_SIAFA_EXPEDIENTES_MULTIEMPRESA = 3;
	public static String  SWITCH_WS_LISTA_DOCUMENTOS_COMPLETO = "SWITCH_WS_LISTA_DOCUMENTOS_COMPLETO";
	public static String  SWITCH_WS_ELIMINA_ANTES_ACTIVACION = "SWITCH_WS_ELIMINA_ANTES_ACTIVACION";
	public static String  SWITCH_NO_ACTIVAR_HASTA_ALCANZAR_FECHA_FIRMA = "SWITCH_NO_ACTIVAR_HASTA_ALCANZAR_FECHA_FIRMA";
	public static String  SWITCH_TRASPASAR_SOLICITUDES_SUBPRIME = "SWITCH_TRASPASAR_SOLICITUDES_SUBPRIME";
	public static String  SWITCH_CANCELAR_MASIVO_IMPRESOS = "SWITCH_CANCELAR_MASIVO_IMPRESOS";
	public static String  MESES_CANCELACION_APROBADAS = "MESES_CANCELACION_APROBADAS";
	public static String  MESES_CANCELACION_PARCIALES = "MESES_CANCELACION_PARCIALES";
	public static String  DIAS_CANCELACION_IMPRESOS = "DIAS_CANCELACION_IMPRESOS";
	public static String  CANDADO_INSTALACION_LOCALI_ACTIVA = "CANDADO_INSTALACION_LOCALI_ACTIVA";
	public static String  CANDADO_INSTALACION_LOCALI_FORMA = "CANDADO_INSTALACION_LOCALI_FORMA";
	public static String  SWITCH_REESTRUCTURAS_CONTINGENCIA = "SWITCH_REESTRUCTURAS_CONTINGENCIA";
	public static String  SWITCH_EDAD_SEGURO_VIDA = "SWITCH_EDAD_SEGURO_VIDA";
	public static String  USUARIOS_REMUEVE_DOCUMENTOS = "USUARIOS_REMUEVE_DOCUMENTOS";
	public static String  SWITCH_USUARIOS_REMUEVE_DOCUMENTOS = "SWITCH_USUARIOS_REMUEVE_DOCUMENTOS";
	public static String  CATEGORIAS_EXCLUIDAS_POR_PERFIL = "CATEGORIAS_EXCLUIDAS_POR_PERFIL";
	public static String  VISUALIZAR_MASIVO_EXP_DESCARGA = "VISUALIZAR_MASIVO_EXP_DESCARGA";
	public static String  FECHA_INICIO_TABLAS_MIGRACION_PANEL = "FECHA_INICIO_TABLAS_MIGRACION_PANEL";
	public static String  SOLICITUDES_PANEL_MIGRACION = "SOLICITUDES_PANEL_MIGRACION";
	public static String  SOLICITUDES_CRED_PERSONAL = "SOLICITUDES_CRED_PERSONAL";
	public static enum TipoPolizaTarifa {
		ANUAL(1L,"ANUAL"),MULTIANUAL(2L,"MULTIANUAL"),NIVELADO(3L,"NIVELADO")
		,ANUAL_MULTIANUAL_NIVELADO(4L,"ANUAL_MULTIANUAL_NIVELADO"),ANUAL_MULTIANUAL(5L,"ANUAL_MULTIANUAL")
		,ANUAL_NIVELADO(6L,"ANUAL_NIVELADO"),MULTIANUAL_NIVELADO(7L,"MULTIANUAL_NIVELADO");
	
		private Long clave;
		private String descripcion;

		private TipoPolizaTarifa(Long clave, String descripcion) {
			this.clave = clave;
			this.descripcion = descripcion;
		}

		public static TipoPolizaTarifa getTipoPolizaTarifaById(Long id){
			TipoPolizaTarifa dato = null;
			if (id != null){
				for (int i = 0; i < TipoPolizaTarifa.values().length; i++) {
					if (TipoPolizaTarifa.values()[i].getClave().equals(id)) {
						dato	= TipoPolizaTarifa.values()[i];
						break;
					}
				} 
			}
			return dato;
		}

		public Long getClave() {
			return clave;
		}

		public void setClave(Long clave) {
			this.clave = clave;
		}

		public String getDescripcion() {
			return descripcion;
		}

		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}
	
	}
	
	
	public static enum SubPrimeDatosApertura {
		 SOLICITUD(1L,"SOLICITUD"),
		 DATOS_GENERALES(2L,"DATOS_GENERALES"),
		 DATOS_LABORALES(3L,"DATOS_LABORALES"),
		 DATOS_ECONOMICOS(4L,"DATOS_ECONOMICOS"),
		 DATOS_REF_PERSONALES_UNO(5L,"DATOS_REF_PERSONALES_UNO"),
		 DATOS_REF_PERSONALES_DOS(6L,"DATOS_REF_PERSONALES_DOS"),
		 DATOS_DOCUMENTOS(7L,"DATOS_DOCUMENTOS"),
		 DATOS_VEHICULOS(8L,"DATOS_VEHICULOS"),
		 DATOS_EXTRANJERO(9L,"DATOS_EXTRANJERO"),
		 DATOS_GENERALES_AVAL(10L,"DATOS_GENERALES_AVAL"),
		 DATOS_LABORALES_AVAL(11L,"DATOS_LABORALES_AVAL"),
		 DATOS_ECONOMICOS_AVAL(12L,"DATOS_ECONOMICOS_AVAL"),
		 DATOS_DOCUMENTOS_AVAL(13L,"DATOS_DOCUMENTOS_AVAL"),
		 MENSAJE_FINAL(14L,"MENSAJE_FINAL");
		
		private Long clave;
		private String descripcion;

		private SubPrimeDatosApertura(Long clave, String descripcion) {
			this.clave = clave;
			this.descripcion = descripcion;
		}

		public static SubPrimeDatosApertura getSubPrimeDatosAperturaById(Long id){
			SubPrimeDatosApertura datoApertura = null;
			if (id != null){
				for (int i = 0; i < SubPrimeDatosApertura.values().length; i++) {
					if (SubPrimeDatosApertura.values()[i].getClave().equals(id)) {
						datoApertura	= SubPrimeDatosApertura.values()[i];
						break;
					}
				} 
			}
			return datoApertura;
		}

		public Long getClave() {
			return clave;
		}

		public void setClave(Long clave) {
			this.clave = clave;
		}

		public String getDescripcion() {
			return descripcion;
		}

		public void setDescripcion(String descripcion) {
			this.descripcion = descripcion;
		}
	}
	
	public static enum TipoPolizaCotizador {
		ANUAL(1L,"ANUAL"),MULTIANUAL(2L,"MULTIANUAL"),ANUAL_NIVELADO(3L,"ANUAL_NIVELADO");
	
		private Long id;
		private String descripcion;

		private TipoPolizaCotizador(Long id) {
			this.id = id;
		}
		private TipoPolizaCotizador(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
	
	}
	
	
	public static enum TipoClienteEmpleado {
		NO(1L,"NO"),SI(2L,"SI");
	
		private Long id;
		private String descripcion;

		private TipoClienteEmpleado(Long id) {
			this.id = id;
		}
		private TipoClienteEmpleado(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
	
	}
	
	
	public static enum TipoAseguradoraVida {
		ACE(22L,"ACE"),CHUBB(23L,"CHUBB"),ASERTA(24L,"ASERTA");
	
		private Long id;
		private String descripcion;

		private TipoAseguradoraVida(Long id) {
			this.id = id;
		}
		
		private TipoAseguradoraVida(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
	
	}
	
	
	public static enum TipoBroker {
		BROKER_MAPFRE(1L,"BROKER_MAPFRE"),BROKER_LORANT(2L,"BROKER_LORANT"),SIN_BROKER(3L,"SIN_BROKER"),BROKER_MURGUIA(4L,"BROKER_MURGUIA");
	
		private Long id;
		private String descripcion;

		private TipoBroker(Long id) {
			this.id = id;
		}
		
		private TipoBroker(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
	
	}
	
	
	
	public static enum TipoFinanciamiento {
		 ANUAL(1L,"ANUAL"),MULTIANUAL(2L,"MULTIANUAL"),ANUALIZADO(3L,"ANUALIZADO");
	
		private Long id;
		private String descripcion;

		private TipoFinanciamiento(Long id) {
			this.id = id;
		}
		
		private TipoFinanciamiento(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
		
		public static TipoFinanciamiento getById(Long id){
			TipoFinanciamiento tipoFinanciamiento = null;
			for (TipoFinanciamiento elemento : TipoFinanciamiento.values()) {
				if (elemento.getId().equals(id) ){
					tipoFinanciamiento = elemento;
					break;
				}
			}
			return tipoFinanciamiento;
		}
		
		public static Long getIdByName(String name){
			Long id = null;
			if (Str.tieneValor(name)){
				for (int i = 0; i < TipoFinanciamiento.values().length; i++) {
					if (TipoFinanciamiento.values()[i].name().equals(name)) {
						id	= TipoFinanciamiento.values()[i].getId();
						break;
					}
				} 
			}
			return id;
		}
		
		public static VehiculoUsadoNuevo getVehiculoUsadoNuevoById(Long id){
			VehiculoUsadoNuevo vehiculoUsadoNuevo = null;
			if (id != null){
				for (int i = 0; i < PersonasConsumoComercial.values().length; i++) {
					if (VehiculoUsadoNuevo.values()[i].getId().equals(id)) {
						vehiculoUsadoNuevo = VehiculoUsadoNuevo.values()[i];
						break;
					}
				} 
			}
			return vehiculoUsadoNuevo;
		}
	}
	
	
	public static enum ExcentoIva {
		 SI_EXCENTO_IVA(1L,"SI")
		,NO_EXCENTO_IVA(2L,"NO");

		private Long id;
		private String descripcion;

		private ExcentoIva(Long id) {
			this.id = id;
		}
		
		private ExcentoIva(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
		public static Long getIdByName(String name){
			Long id = null;
			if (Str.tieneValor(name)){
				for (int i = 0; i < ExcentoIva.values().length; i++) {
					if (ExcentoIva.values()[i].name().equals(name)) {
						id	= ExcentoIva.values()[i].getId();
						break;
					}
				} 
			}
			return id;
		}
		
		public static ExcentoIva getExcentoIvaById(Long id){
			ExcentoIva excentoIva = null;
			if (id != null){
				for (int i = 0; i < ExcentoIva.values().length; i++) {
					if (ExcentoIva.values()[i].getId().equals(id)) {
						excentoIva = ExcentoIva.values()[i];
						break;
					}
				} 
			}
			return excentoIva;
		}
	}
	 
	
	
	public static enum VehiculoUsadoNuevo {
		 USADO(1L,"S")
		,NUEVO(2L,"N");

		private Long id;
		private String descripcion;

		private VehiculoUsadoNuevo(Long id) {
			this.id = id;
		}
		
		private VehiculoUsadoNuevo(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
		public static Long getIdByName(String name){
			Long id = null;
			if (Str.tieneValor(name)){
				for (int i = 0; i < VehiculoUsadoNuevo.values().length; i++) {
					if (VehiculoUsadoNuevo.values()[i].name().equals(name)) {
						id	= VehiculoUsadoNuevo.values()[i].getId();
						break;
					}
				} 
			}
			return id;
		}
		
		public static VehiculoUsadoNuevo getVehiculoUsadoNuevoById(Long id){
			VehiculoUsadoNuevo vehiculoUsadoNuevo = null;
			if (id != null){
				for (int i = 0; i < PersonasConsumoComercial.values().length; i++) {
					if (VehiculoUsadoNuevo.values()[i].getId().equals(id)) {
						vehiculoUsadoNuevo = VehiculoUsadoNuevo.values()[i];
						break;
					}
				} 
			}
			return vehiculoUsadoNuevo;
		}
	}
	 
	public enum EstadoCivil{
		SOLTERO(1L)
		,CASADO_BIENES_MANCOMUNADOS(2L)
		,CASADO_SEPARACION_DE_BIENES(3L)
		,VIUDO(4L)
		,DIVORCIADO(5L)
		,SEPARADO(6L)
		,UNION_LIBRE(7L);
		
		private Long cveEdoCivil;

		private EstadoCivil(Long cveEdoCivil) {
			this.cveEdoCivil = cveEdoCivil;
		}

		public Long getCveEdoCivil() {
			return cveEdoCivil;
		}
	}
	
	public enum NivelesVentas {
		OFICINA(1), ASESOR(2), PRESCRIPTOR(3), AGENTE(4), TRAMITADOR(5);
		private Integer nivel;

		private NivelesVentas(Integer nivel) {
			this.nivel = nivel;
		}

		public Integer getNivel() {
			return nivel;
		}
		
		public static NivelesVentas getNivelesVentasByNivel(Integer nivel){
			NivelesVentas nivelesVentas = null;
			if (nivel != null){
				for (int i = 0; i < NivelesVentas.values().length; i++) {
					if (NivelesVentas.values()[i].getNivel().equals(nivel)) {
						nivelesVentas	= NivelesVentas.values()[i];
						break;
					}
				} 
			}
			return nivelesVentas;
		}

	}
	
	
	public static enum TipoPersonaSolicitud {
		TITULAR(1L,"TITULAR"), AVAL(2L,"AVAL"),AVAL2(3L,"AVAL");
		
		private Long id;
		private String descripcion;

		private TipoPersonaSolicitud(Long id) {
			this.id = id;
		}
		
		private TipoPersonaSolicitud(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
		public static Long getIdByName(String name){
			Long id = null;
			if (Str.tieneValor(name)){
				for (int i = 0; i < TipoPersonaSolicitud.values().length; i++) {
					if (TipoPersonaSolicitud.values()[i].name().equals(name)) {
						id	= TipoPersonaSolicitud.values()[i].getId();
						break;
					}
				} 
			}
			return id;
		}
		
		public static TipoPersonaSolicitud getTipoPersonaSolicitudById(Long id){
			TipoPersonaSolicitud tipoPersonaSolicitud = null;
			if (id != null){
				for (int i = 0; i < TipoPersonaSolicitud.values().length; i++) {
					if (TipoPersonaSolicitud.values()[i].getId().equals(id)) {
						tipoPersonaSolicitud	= TipoPersonaSolicitud.values()[i];
						break;
					}
				} 
			}
			return tipoPersonaSolicitud;
		}
	}
	
	
	public static enum PersonasConsumoComercial{
		 CONSUMO(1L,"CONSUMO")
		,COMERCIAL(2L,"COMERCIAL");

		private Long id;
		private String descripcion;

		private PersonasConsumoComercial(Long id) {
			this.id = id;
		}
		
		private PersonasConsumoComercial(Long id, String descripcion) {
			this.id = id;
			this.descripcion = descripcion;
		}
		public Long getId() {
			return new Long(id);
		}
		public String getDescripcion() {
			return descripcion;
		}
		public static Long getIdByName(String name){
			Long id = null;
			if (Str.tieneValor(name)){
				for (int i = 0; i < PersonasConsumoComercial.values().length; i++) {
					if (PersonasConsumoComercial.values()[i].name().equals(name)) {
						id	= PersonasConsumoComercial.values()[i].getId();
						break;
					}
				} 
			}
			return id;
		}
		
		public static PersonasConsumoComercial getTipoPersonaSolicitudById(Long id){
			PersonasConsumoComercial personasConsumoComercial = null;
			if (id != null){
				for (int i = 0; i < PersonasConsumoComercial.values().length; i++) {
					if (PersonasConsumoComercial.values()[i].getId().equals(id)) {
						personasConsumoComercial = PersonasConsumoComercial.values()[i];
						break;
					}
				} 
			}
			return personasConsumoComercial;
		}
	}
	
	
	
	public static enum EstatusOperacionCartera {
		 VIGENTE(1L), VENCIDO(2L);
		
			private Long id;
			private String descripcion;

			private EstatusOperacionCartera(Long id) {
				this.id = id;
			}
			
			private EstatusOperacionCartera(Long id, String descripcion) {
				this.id = id;
				this.descripcion = descripcion;
			}
			public Long getId() {
				return new Long(id);
			}
			public String getDescripcion() {
				return descripcion;
			}
			public static Long getIdByName(String name){
				Long id = null;
				if (Str.tieneValor(name)){
					for (int i = 0; i < EstatusOperacionCartera.values().length; i++) {
						if (EstatusOperacionCartera.values()[i].name().equals(name)) {
							id	= EstatusOperacionCartera.values()[i].getId();
							break;
						}
					} 
				}
				return id;
			}
			
			public static EstatusOperacionCartera getTipoPersonaSolicitudById(Long id){
				EstatusOperacionCartera estatusOperacionCartera = null;
				if (id != null){
					for (int i = 0; i < EstatusOperacionCartera.values().length; i++) {
						if (EstatusOperacionCartera.values()[i].getId().equals(id)) {
							estatusOperacionCartera = EstatusOperacionCartera.values()[i];
							break;
						}
					} 
				}
				return estatusOperacionCartera;
			}
	}
	
	
	public static enum EstatusTarifa {
		 AUTORIZADA(1L), VENCIDA(2L), PENDIENTE(3L), SUSPENDIDA(4L) ;
		
			private Long id;

			private EstatusTarifa(Long id) {
				this.id = id;
			}
			
			public Long getId() {
				return new Long(id);
			}

			public static Long getIdByName(String name){
				Long id = null;
				if (Str.tieneValor(name)){
					for (int i = 0; i < EstatusTarifa.values().length; i++) {
						if (EstatusTarifa.values()[i].name().equals(name)) {
							id	= EstatusTarifa.values()[i].getId();
							break;
						}
					} 
				}
				return id;
			}
			
			public static EstatusTarifa getById(Long id){
				EstatusTarifa estatusTarifa = null;
				if (id != null){
					for (int i = 0; i < EstatusTarifa.values().length; i++) {
						if (EstatusTarifa.values()[i].getId().equals(id)) {
							estatusTarifa = EstatusTarifa.values()[i];
							break;
						}
					} 
				}
				return estatusTarifa;
			}

	}
	
	public static enum MapeoCuentasConsumoComercial {
		 CUENTA_1(1L), CUENTA_2(5L), CUENTA_3(8L), CUENTA_4(10L), CUENTA_5(11L), CUENTA_6(16L), CUENTA_7(17L);
		
		private Long clave;

		private MapeoCuentasConsumoComercial(Long clave) {
			this.clave = clave;
		}

		public Long getClave() {
			return clave;
		}
	}
	
	
	public static enum AccesoriosFinanciados{
		AUTO(1L,1L),
		SEGURO_VIDA(2L,1L),
		SEGURO_AUTO(3L,1L),
		COMISION_APERTURA(4L,1L),
		LOCALIZADOR(5L,1L),
		GARANTIA_EXTENDIDA(6L,0L),
		ACCESORIOS(7L,0L),
		SEGURO_ESPECIAL(8L,0L),
		BENEFICIA(9L,1L),
		GARANTIA_ESTETICA(10L,1L),
		PLUS_KEY(11L,1L),
		CERO_DEDUCIBLE(12L,1L),
		LLANTA_RIN(13L,1L),
		FUNERARIOS(14L,1L),
		CAR_COVER(15L,1L);
		
		private Long idAcc;
		private Long tpCal;
		
		private AccesoriosFinanciados(Long idAcc, Long tpCal)
		{
			this.idAcc = idAcc;
			this.tpCal = tpCal;
		}
		public Long getIdAcc() {
			return idAcc;
		}
		public Long getTpCal() {
			return tpCal;
		}
	}
	/**
	 * Catalogo estatus de Operacion. Tabla CAT_STATUS_OPERACION 
	 */
//	public static enum EstatusOperacion {
//		 EN_PROCESO(1L), RECHAZADO(5L), VENCIDO(8L), TERMINADO(10L), IMPRESO(11L), CANCELADO(16L), PARCIAL(17L);
//		
//		private Long clave;
//
//		private EstatusOperacion(Long clave) {
//			this.clave = clave;
//		}
//
//		public Long getClave() {
//			return clave;
//		}
//	}
	public static enum ReferenciasComeriales{PROVEDOR(1L),CLIENTE(2L);
	
		private Long clave;
		public Long getClave() {
			return clave;
		}
		public void setClave(Long clave) {
			this.clave = clave;
		}
		private ReferenciasComeriales(Long clave){
		clave=this.clave;
		
		}
	}
	
	/**
	 * Catalogo tipo de Accesorio. Tabla cat_tipo_accesorios
	 * @author amarroquin
	 */
	public static enum TipoAccesorio
	{
		VACIO("0"),
		DOMICILIO("1"),
		TELEFONO("2"),
		EMPLEO("3"),
		PROSPECTO_FISICO("4"),
		REFERENCIAS_BANCARIAS("5"),
		INFORMACION_ECONOMICA_FISICA("6"),
		FISICAS("7"),
		COTIZACION("8"),
		PROSPECTOS_MORALES("9"),
		DOCUMENTOS("10"),
		BUROS_AUTENTICADOS("11"),
		INFORMACION_JURIDICA_MORAL("12"),
		REFERENCIAS_BURO("13"),
		VEHICULO("14"),
		INFORMACION_ECONOMICA_MORAL("15"),
		OBSERVACIONES("16"),
		REFERENCIA_PERSONAL("17"),
		CONYUGE("18"),
		BENEFICIARIO("19"),
		REFERENCIAS_COMERCIALES("20"),
		DEPOSITARIO("21"),
		ACCIONISTA("23"),
		FACTURA("24"),
		COTIZACION_SEGURO_AUTO("25"),
		COTIZACION_SEGURO_VIDA("26"),		
		DOMICILIO_FACTUARACION("27"),
		AUTENTICACION_BURO_FORMALIZACION("28");
		private String id;

		private TipoAccesorio(String id) {
			this.id = id;
		}

		public String getId() {
			return id;
		}
		
		public Long getIdLong() {
			return new Long(id);
		}
		
		public static TipoAccesorio getTpAcces(Long id)
		{
			for(TipoAccesorio ta : TipoAccesorio.values())
			{
				if(ta.getIdLong().equals(id))
					return ta;
			}
			return VACIO;
		}
	}
	
	
	/**
	 * Enumeracion axiliar para identificar al domicilio actual del anterior 
	 * 
	 * @author amarroquin
	 */
	public static enum TipoDomicilio{
		ACTUAL("S"),ANTERIOR("N");
		
		private String id;

		private TipoDomicilio(String id) {
			this.id = id;
		}

		public String getId() {
			return id;
		}

	}

	/**
	 * Catalogo tipos de telefono. Tabla CAT_TIPO_TELEFONO 
	 * 
	 * @author amarroquin
	 *
	 */
	public static enum TipoTelefono{
		CASA("1"),OFICINA("2"),CELULAR("3"),NEXTEL("4"),FAX("5"),OTRO("6");
		
		private String id;

		private TipoTelefono(String id) {
			this.id = id;
		}

		public String getId() {
			return id;
		}

		public Long getIdLong() {
			return new Long(id);
		}
	}

	/**
	 * Catalogo roles de prospecto. Tabla CAT_ROLES
	 * 
	 * @author amarroquin
	 */
	public static enum Rol {
		TITULAR("1"),
		AVAL("2"),
		DEPOSITARIO("3"),
		CONYUGE("4"),
		REFERENCIA_COMERCIAL("5"),
		EMPLEO("6"),
		BENEFICIARIO("7"),
		VEHICULO("8"),
		REF_COBRANZA("9"),
		REFERENCIA_PERSONAL("10"),
		ACCIONISTA("11");
		private String id;

		private Rol(String id) {
			this.id = id;
		}

		public String getId() {
			return id;
		}

		public Long getIdLong() {
			return new Long(id);
		}
		
		public static Rol getRolById(String id) {
			Rol op = null;
			if (Str.tieneValor(id)){
				for (int i = 0; i < Rol.values().length; i++) {
					if (Rol.values()[i].getId().equals(id)) {
						op	= Rol.values()[i];
						break;
					}
				} 
			}
			return op;
		}
		
		public static Rol getRolByName(String name) {
			Rol op = null;
			if (Str.tieneValor(name)){
				for (int i = 0; i < Rol.values().length; i++) {
					if (Rol.values()[i].name().equals(name)) {
						op	= Rol.values()[i];
						break;
					}
				} 
			}
			return op;
		}
		
	}
	
	/**
	 *	Operaciones de apertura   
	 */
	public static enum AperturaOperaciones {
		ACTUALIZAR(Mensajes.messages.getMessage("Accion.Actualizar")),
		ALTA(Mensajes.messages.getMessage("Accion.Alta")),
		CALCULAR_RFC(Mensajes.messages.getMessage("Accion.Rfc")),
		CARGAR(Mensajes.messages.getMessage("Accion.Cargar")),
		CONSULTAR(Mensajes.messages.getMessage("Accion.Consultar")),
		ELIMINAR(Mensajes.messages.getMessage("Accion.Eliminar")),
		ESTATUS(Mensajes.messages.getMessage("Accion.Estatus")),
		GUARDAR(Mensajes.messages.getMessage("Accion.Guardar")),
		LIMPIAR(Mensajes.messages.getMessage("Accion.Limpiar")),
		MODIFICAR(Mensajes.messages.getMessage("Accion.Modificar")),
		PAGING(Mensajes.messages.getMessage("Accion.paging")),
		OBSERVACIONES(Mensajes.messages.getMessage("Accion.Observaciones")),
		DESCONOCIDA(Mensajes.messages.getMessage("Accion.Desconocida")),
		AUTENTICAR(Mensajes.messages.getMessage("Accion.AutenBuro")),
		DOCUMENTO(Mensajes.messages.getMessage("Accion.Documento")),
		RAMO_FISICA(Mensajes.messages.getMessage("Accion.ramo.Fisicas")),
		PRESCORING(Mensajes.messages.getMessage("Accion.PreScoring")),
		CONSULTABC_NA(Mensajes.messages.getMessage("Accion.ConsultaBuroNA")),
		REGIMEN(Mensajes.messages.getMessage("Accion.Regimen")),
		CONSULTA_COMBO(Mensajes.messages.getMessage("Accion.ConsultaCombo"));
		

		private String descripcion;

		private AperturaOperaciones(String descripcion) {
			this.descripcion = descripcion;
		}

		public String getDescripcion() {
			return descripcion;
		}
		
		public static AperturaOperaciones getIdByDescription(String description) {
			AperturaOperaciones op = DESCONOCIDA;		
			if (Str.tieneValor(description)){
				for (int i = 0; i < AperturaOperaciones.values().length; i++) {
					if (AperturaOperaciones.values()[i].getDescripcion().equals(description)) {
						op	= AperturaOperaciones.values()[i];
						break;
					}
				} 
			}
			return op;
		}

	}
	
	public static final Long ANIOS_CONOCER_INIT = 0L;
	
	
	
}
