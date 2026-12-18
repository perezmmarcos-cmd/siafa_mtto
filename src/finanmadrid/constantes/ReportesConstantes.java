package finanmadrid.constantes;
/**
 * 
 * @author amarroqu
 * @param <E>
 *
 */
public class ReportesConstantes<E> {
	
	public static final Long MODULO_REPORTES = 8L;
	public static final String PERFILES_LAYOUT_LOCALIZADORES = "PERFILES_LAYOUT_LOCALIZADORES";
	public static final String PERFILES_REPORTE_LOCALIZADORES = "PERFILES_REPORTE_LOCALIZADORES";
	public static final String LIMITE_TIEMPO_LOCALIZADORES = "LIMITE_TIEMPO_LOCALIZADORES";
	
	public static enum TipoEstatusLocalizador {
		SIN_INSTALAR(1L,"SIN_INSTALAR"),NO_LOGRO_INSTALAR(2L,"NO_LOGRO_INSTALAR"),INSTALADO(3L,"INSTALADO");

		
		final Long clave;
		final String descripcion;
		
		private TipoEstatusLocalizador(Long clave, String descripcion) {
			this.clave = clave;
			this.descripcion = descripcion;
		}
		
		public static TipoEstatusLocalizador getByClave(Long clave) {
			for (TipoEstatusLocalizador dx : TipoEstatusLocalizador.values()) {
				if (clave.equals(dx.getClave())){
					return dx;
				}
			}
			return null;
		}
		
		public Long getClave() {
			return clave;
		}

		public String getDescripcion() {
			return descripcion;
		}

	}
	
	public static enum RptUniverso {
		ALTAS(1L,"ALTAS","Altas"),CARTERA_VIVA(2L,"CARTERA VIVA","CViva"),TODOS(3L,"TODOS","");
		
		final Long clave;
		final String descripcion;
		final String abreviatura; //Abreviatura
		
		private RptUniverso(Long clave, String descripcion,String abreviatura) {
			this.clave = clave;
			this.descripcion = descripcion;
			this.abreviatura = abreviatura ; 
		}
		
		public static RptUniverso getByClave(Long clave) {
			for (RptUniverso dx : RptUniverso.values()) {
				if (clave.equals(dx.getClave())){
					return dx;
				}
			}
			return null;
		}
		
		public Long getClave() {
			return clave;
		}

		public String getDescripcion() {
			return descripcion;
		}

		public String getAbreviatura() {
			return abreviatura;
		}
		
	}
	
	
	public static enum PantallasReportes {
		 MENU_COBRANZA(43L,"Cobranza")
		,MENU_REPORTES(40L,"Reportes Siafa")
		,MENU_CATALOGOS(39L,"Catalogos")
		,MENU_SOPORTE(99L,"Soporte")
		,MENU_COMISIONES(42L,"Comisiones")
		,MENU_PROCESOS(38L,"Procesos")
		,MENU_PERSONAS(78L,"Personas")
		,MENU_REGULATORIOS(69L,"Regulatorios")
		,REPORTES_COMERCIALES(69L,"Reportes Comerciales")
		,REPORTES_CARTERA(70L,"Reportes Cartera")
		,REPORTES_REGULATORIOS(72L,"Reportes Regulatorios")
		,REPORTES_CONTABILIDAD(71L,"Reportes Contabilidad")
		,EXTRACCION_CONTABLES(80L,"Extraccion Contables") 
		
		,SUBMENU_TARIFAS(91L,"Tarifas")
		,TARIFA_EDICION(92L,"Tarifas")
		,TARIFA_CONDICIONES(93L,"Tarifas")
		,PLAZOS_MAXIMOS(94L,"Tarifas")
		,TARIFA_CANALES(95L,"Tarifas")
		,TARIFA_AUTORIZACION(96L,"Tarifas");
		
		private Long clave;
		private String descripcion;

		
		private PantallasReportes(Long clave, String descripcion) {
			this.clave = clave;
			this.descripcion = descripcion;
		}

		public Long getClave() {
			return clave;
		}
		
		public String getDescripcion() {
			return descripcion;
		}
	}
	
	
	public enum ReportesNR {
		CLIENTES("1","CLIENTES"), BAJAS("2","BAJAS"), SEGUIMIENTO("3","SEGUIMIENTO"), RESERVAS("4","RESERVAS"), REESTRUCTURAS("5","REESTRUCTURAS");
		
		private String clave;
		private String descrpcion;

		private ReportesNR(String clave, String descrpcion) {
			this.clave = clave;
			this.descrpcion = descrpcion;
		}

		public static ReportesNR getByClave(String clave){
			ReportesNR reportesNR = null;
			if (clave != null){
				for (int i = 0; i < ReportesNR.values().length; i++) {
					if (ReportesNR.values()[i].getClave().equals(clave)) {
						reportesNR	= ReportesNR.values()[i];
						break;
					}
				} 
			}
			return reportesNR;
		}
		
		public String getClave() {
			return clave;
		}

		public String getDescrpcion() {
			return descrpcion;
		}
		
	}
	
	/**
	 * Catalogo estatus de Operacion. Tabla CAT_STATUS_OPERACION 
	 */
	public static enum TipoArchivo {
		 TXT(1l)
		 ,XLS(2l)
		 ,XML(3l)
		 ,PDF(4l);
		
		private Long id;
		

		private TipoArchivo(Long id) {
			this.id = id;
		}

		public static TipoArchivo getTipoArchivoById(Long id){
			TipoArchivo tipoArchivo = null;
			if (id != null){
				for (int i = 0; i < TipoArchivo.values().length; i++) {
					if (TipoArchivo.values()[i].getId().equals(id)) {
						tipoArchivo	= TipoArchivo.values()[i];
						break;
					}
				}
			}
			return tipoArchivo;
		}
		
		public Long getId() {
			return id;
		}
	}
	
}
