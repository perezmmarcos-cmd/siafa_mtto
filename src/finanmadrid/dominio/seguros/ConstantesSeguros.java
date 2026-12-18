package finanmadrid.dominio.seguros;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class ConstantesSeguros {

	public static final Long   TAMANIO_TABLA_ANUAL_NIVELADO = 12L;
	public static final String SWITCH_CERTIFICADO_GARANTIA_ESTETICA = "SWITCH_CERTIFICADO_GARANTIA_ESTETICA";
	public static final String SWITCH_REGISTRO_TRAZAS_SEGUROS = "SWITCH_REGISTRO_TRAZAS_SEGUROS";
	public static final String LIMITE_INFERIOR_DIAS_RENOVACION_NIVELADA = "LIMITE_INFERIOR_DIAS_RENOVACION_NIVELADA";
	public static final String LIMITE_SUPERIOR_DIAS_RENOVACION_NIVELADA = "LIMITE_SUPERIOR_DIAS_RENOVACION_NIVELADA";
	public static final String LIMITE_INFERIOR_DIAS_RENOVACION_NIVELADA_RETRO = "LIMITE_INFERIOR_DIAS_RENOVACION_NIVELADA_RETRO";
	public static final String LIMITE_SUPERIOR_DIAS_RENOVACION_NIVELADA_RETRO = "LIMITE_SUPERIOR_DIAS_RENOVACION_NIVELADA_RETRO";
	public static final String INDICADOR_CIERRE_ACTIVO_PARA_RENOVACIONES = "INDICADOR_CIERRE_ACTIVO_PARA_RENOVACIONES";
	public static final String ANUALIDAD_RESIDUAL_NIVELADA = "ANUALIDAD_RESIDUAL_NIVELADA";
	public static final String RENOVACION_INDIVIDUAL_CANDIDATOS_NIVELADA = "RENOVACION_INDIVIDUAL_CANDIDATOS_NIVELADA";
	
	public static enum TipoRenovacion {
		NORMAL(1L,"NORMAL"),RETRO(2L,"RETRO"),INCREMENTO_NORMAL(3L,"INCREMENTO_NORMAL"),INCREMENTO_REVERSO(4L,"INCREMENTO_REVERSO");
		private Long id;
		private String descripcion;

		private TipoRenovacion(Long id) {
			this.id = id;
		}
		private TipoRenovacion(Long id, String descripcion) {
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
	
	public static enum TipoSeguro {
		AUTO(1L,"AUTO"),VIDA(2L,"VIDA");
		private Long id;
		private String descripcion;

		private TipoSeguro(Long id) {
			this.id = id;
		}
		private TipoSeguro(Long id, String descripcion) {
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
	
	
	public enum ProcesosMensualidadNivelada {
		ORIGINACION(1L), REDUCCION_CUOTA(2L), REDUCCION_PLAZO(3L), REVERSO(4L),LIQUIDACION(5L),CONTINGENCIA(6L);
		
		private final Long id;

		private ProcesosMensualidadNivelada(Long id) {
			this.id = id;
		}

		public static TipoBroker getById(Long id) {
			TipoBroker tipoBroker = null;
			for (TipoBroker p : TipoBroker.values()) {
				if (p.getId().equals(id)) {
					tipoBroker = p;
					break;
				}
			}
			return tipoBroker;
		}
		
		public Long getId() {
			return id;
		}
		
	}
	
	
	
	public enum TipoTrazaSeguros {
		COTIZACION_INTERNA(1L), EMISION(2L), COTIZACION_EXTERNA(3L), ELIMINAR_POLIZA(4L);
		
		private final Long id;

		private TipoTrazaSeguros(Long id) {
			this.id = id;
		}

		public static TipoBroker getById(Long id) {
			TipoBroker tipoBroker = null;
			for (TipoBroker p : TipoBroker.values()) {
				if (p.getId().equals(id)) {
					tipoBroker = p;
					break;
				}
			}
			return tipoBroker;
		}
		
		public Long getId() {
			return id;
		}
		
	}
	
	
	public static enum Aseguradoras {
		OTROS(1L,"OTROS"),MAPFRE(2L,"MAPFRE"),ABA(3L,"ABA"),ATLAS(4L,"ATLAS"),AXA(5L,"AXA"),BBVA_BANCOMER(6L,"BBVA_BANCOMER"),HSBC(7L,"HSBC"),INBURSA(8L,"INBURSA"),MULTIVA(9L,"MULTIVA")
		,QUALITAS(10L,"QUALITAS"),SANTANDER(11L,"SANTANDER"),BANORTE(12L,"BANORTE"),HDI(13L,"HDI"),AFIRME(14L,"AFIRME"),ZURICH(15L,"ZURICH"),BANAMEX(16L,"BANAMEX"),ANA(17L,"ANA"),GNP(18L,"GNP")
		,EL_AGUILA(19L,"EL_AGUILA"),PRIMERO_SEGUROS(20L,"PRIMERO_SEGUROS"),RSA(21L,"RSA"),ACE_SEGUROS(22L,"ACE_SEGUROS"),CHUBB(23L,"CHUBB"),ASERTA(24L,"ASERTA");
		private Long id;
		private String descripcion;

		private Aseguradoras(Long id) {
			this.id = id;
		}
		private Aseguradoras(Long id, String descripcion) {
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
	
	
	public enum TipoBroker {
		MAPFRE(1l), LORANT(2l), SIN_BROKER(3l)
		, MURGUIA(4L);
		
		private final Long id;

		private TipoBroker(Long id) {
			this.id = id;
		}

		public static TipoBroker getById(Long id) {
			TipoBroker tipoBroker = null;
			for (TipoBroker p : TipoBroker.values()) {
				if (p.getId().equals(id)) {
					tipoBroker = p;
					break;
				}
			}
			return tipoBroker;
		}
		
		public Long getId() {
			return id;
		}
		
	}
	
	public enum OrigenSeguro {
		INTERNO(1l), EXTERNO(2l);
		
		private final Long id;

		private OrigenSeguro(Long id) {
			this.id = id;
		}

		public Long getId() {
			return id;
		}
	}
	
	public enum EstatusSeguro {
		ACTIVO(1L), CANCELADA(2L), VENCIDA(3L);
		
		private final Long id;

		private EstatusSeguro(Long id) {
			this.id = id;
		}

		public Long getId() {
			return id;
		}		
		
	}
	
	
}
