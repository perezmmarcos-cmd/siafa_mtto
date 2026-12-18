package finanmadrid.constantes;


public class ConstantesContable {
	
	public static final String CUENTA = "D";
	public static final Long[] CARTERA_VIVA = {7l,8l,19l,20l,23l,25l};
	public static final Long[] CARTERA_VIGENTE = {7l};
	public static final Long[] CARTERA_COMPLETA = {7L,8L,9L,18L,19l,20l,21L,23l,24L,25l,58L};
	public static final Long[] CARTERA_COMPLETA_2 = {7L,8L,9L,18L,19l,20l,21L,23l,25l,58L};
	public static final Long[] LIQUIDADOS = {9L,18L,21L};
	public static final Long[] QUEBRANTOS = {58L};
	public static final Long[] ANULADOS = {24L};
	public static final String IVA_EN_COTIZACION = "iva_cot";
	public static final Integer MESES_ATRASO_PARA_CARTERA_VENCIDA = 3;
	public static final Integer DIAS_ATRASO_PARA_CARTERA_VENCIDA = 90;
	public static final Long    CONCEPTOS_FALLIDOS_TXT_SCI_CONTEO_TOTAL	= 15L;
	public static final String CUENTAS_SANEAMIENTO_ELIMINA_LIQUIDADOS_257 = "CUENTAS_SANEAMIENTO_ELIMINA_LIQUIDADOS_257";
	public static final String CUENTAS_SANEAMIENTO_ELIMINA_FALLIDOS_258 = "CUENTAS_SANEAMIENTO_ELIMINA_FALLIDOS_258";
	public static final String CUENTAS_SANEAMIENTO_ELIMINA_VIGENTES_256 = "CUENTAS_SANEAMIENTO_ELIMINA_VIGENTES_256";
	public static final String SWITCH_LIQUIDACION_MONTO = "SWITCH_LIQUIDACION_MONTO";
	public static final String MONTO_LIQUIDACION = "MONTO_LIQUIDACION";
	public static final String LOCALIZADOR_OPERA_INDIVIDUAL = "LOCALIZADOR_OPERA_INDIVIDUAL";
	public static final String ACTIVAR_REVERSO_VENTA_CARTERA = "ACTIVAR_REVERSO_VENTA_CARTERA";
	public static final String REPORTEA_Y_APERTURA_RESTAR_MESES_VENTA_CARTERA = "REPORTEA_Y_APERTURA_RESTAR_MESES_VENTA_CARTERA";
	public static final String EPRC_VENTA_RESTAR_MESES_VENTA_CARTERA = "EPRC_VENTA_RESTAR_MESES_VENTA_CARTERA";
	public static final String RESTAR_PERIODO_CARGA_LAYOUT_VENTA_CARTERA = "RESTAR_PERIODO_CARGA_LAYOUT_VENTA_CARTERA";

	
	public static enum TipoProcesoBitacoraContabilidadManual {
		 INGRESO_INDIVIDUAL(1L,"INGRESO_INDIVIDUAL")
		,INGRESO_INDIVIDUAL_SANEAMIENTO_LIQUIDADOS(2L,"INGRESO_INDIVIDUAL_SANEAMIENTO_LIQUIDADOS")
		,INGRESO_INDIVIDUAL_SANEAMIENTO_FALLIDOS(3L,"INGRESO_INDIVIDUAL_SANEAMIENTO_FALLIDOS")
		,INGRESO_INDIVIDUAL_SANEAMIENTO_VIGENTES_VENCIDOS(4L,"INGRESO_INDIVIDUAL_SANEAMIENTO_VIGENTES_VENCIDOS")
		,REMOVER_INDIVIDUAL(5L,"REMOVER_INDIVIDUAL")
		,REMOVER_MASIVO_SANEAMIENTO_LIQUIDADOS(6L,"REMOVER_MASIVO_SANEAMIENTO_LIQUIDADOS")
		,REMOVER_MASIVO_SANEAMIENTO_FALLIDOS(7L,"REMOVER_MASIVO_SANEAMIENTO_FALLIDOS")
		,REMOVER_MASIVO_SANEAMIENTO_VIGENTES_VENCIDOS(8L,"REMOVER_MASIVO_SANEAMIENTO_VIGENTES_VENCIDOS");
		
		private Long id;
		private String descripcion;

		private TipoProcesoBitacoraContabilidadManual(Long id) {
			this.id = id;
		}
		private TipoProcesoBitacoraContabilidadManual(Long id, String descripcion) {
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
	
	public static enum ConceptosFallidosTxtSci {
		 CAPITAL(1L,"CAPITAL")
		,INTERES(2L,"INTERES")
		,IVA(3L,"IVA")
		,EPRC_PROVISION(4L,"EPRC_PROVISION")
		,OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES(5L,"OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES")
		,COMISION_POR_APERTURA(6L,"COMISION_POR_APERTURA")
		,IVA_POR_APERTURA(7L,"IVA_POR_APERTURA")
		,ACREEDORES_COMISION_POR_APERTURA(8L,"ACREEDORES_COMISION_POR_APERTURA")
		,ACREEDORES_IVA_COMISION_POR_APERTURA(9L,"ACREEDORES_IVA_COMISION_POR_APERTURA")
		,PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO(10L,"PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO")
		,PASO_A_EPRC_PROVISION(11L,"PASO_A_EPRC_PROVISION")
		,PASO_B_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO(12L,"PASO_B_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO")
		,PASO_B_EPRC_PROVISION(13L,"PASO_B_EPRC_PROVISION")
		,CREDITO_INCOBRABLE_A(14L,"CREDITO_INCOBRABLE_A")
		,CREDITO_INCOBRABLE_B(15L,"CREDITO_INCOBRABLE_B")
		;
		
		private Long id;
		private String descripcion;

		private ConceptosFallidosTxtSci(Long id) {
			this.id = id;
		}
		private ConceptosFallidosTxtSci(Long id, String descripcion) {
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
	
	public static enum CatalogoMinimoMapeadoEtapas {
		CONSUMO_CAPITAL_MAPEADO_ETAPA_1(281L,"CONSUMO_CAPITAL_MAPEADO_ETAPA_1")
		,CONSUMO_INTERES_MAPEADO_ETAPA_1(321L,"CONSUMO_INTERES_MAPEADO_ETAPA_1")
		,CONSUMO_IVA_MAPEADO_ETAPA_1(282L,"CONSUMO_IVA_MAPEADO_ETAPA_1")
		
		,CONSUMO_CAPITAL_MAPEADO_ETAPA_2(283L,"CONSUMO_CAPITAL_MAPEADO_ETAPA_2")
		,CONSUMO_INTERES_MAPEADO_ETAPA_2(322L,"CONSUMO_INTERES_MAPEADO_ETAPA_2")
		,CONSUMO_IVA_MAPEADO_ETAPA_2(284L,"CONSUMO_IVA_MAPEADO_ETAPA_2")
		
		,CONSUMO_CAPITAL_MAPEADO_ETAPA_3(285L,"CONSUMO_CAPITAL_MAPEADO_ETAPA_3")
		,CONSUMO_INTERES_MAPEADO_ETAPA_3(323L,"CONSUMO_INTERES_MAPEADO_ETAPA_3")
		,CONSUMO_IVA_MAPEADO_ETAPA_3(286L,"CONSUMO_IVA_MAPEADO_ETAPA_3")
		
		,CONSUMO_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_1(287L,"CONSUMO_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_1")
		,CONSUMO_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_2(288L,"CONSUMO_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_2")
		,CONSUMO_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_3(289L,"CONSUMO_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_3")
		
		,SUMA_IVA_OTROS_GASTOS_DE_TRABAJO(290L,"SUMA_IVA_OTROS_GASTOS_DE_TRABAJO")
		
		,CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_1(291L,"CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_1")
		,CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_2(292L,"CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_2")
		,CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_3(293L,"CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_3")
		
		,ACREEDORES_COMISION_POR_APERTURA(294L,"ACREEDORES_COMISION_POR_APERTURA")
		,ACREEDORES_IVA_COMISION_POR_APERTURA(295L,"ACREEDORES_IVA_COMISION_POR_APERTURA")
		
		,CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1(296L,"CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1")
		,CONSUMO_EPRC_PROVISION_ETAPA_1(297L,"CONSUMO_EPRC_PROVISION_ETAPA_1")
		,CONSUMO_EPRC_CARTERA_ETAPA_1(327L,"CONSUMO_EPRC_CARTERA_ETAPA_1")
		
		,CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2(298L,"CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2")
		,CONSUMO_EPRC_PROVISION_ETAPA_2(299L,"CONSUMO_EPRC_PROVISION_ETAPA_2")
		,CONSUMO_EPRC_CARTERA_ETAPA_2(328L,"CONSUMO_EPRC_CARTERA_ETAPA_2")
		
		,CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3(300L,"CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3")
		,CONSUMO_EPRC_PROVISION_ETAPA_3(301L,"CONSUMO_EPRC_PROVISION_ETAPA_3")
		,CONSUMO_EPRC_CARTERA_ETAPA_3(329L,"CONSUMO_EPRC_CARTERA_ETAPA_3")
		
		
		
		
		,COMERCIAL_CAPITAL_MAPEADO_ETAPA_1(302L,"COMERCIAL_CAPITAL_MAPEADO_ETAPA_1")
		,COMERCIAL_INTERES_MAPEADO_ETAPA_1(324L,"COMERCIAL_INTERES_MAPEADO_ETAPA_1")
		,COMERCIAL_IVA_MAPEADO_ETAPA_1(303L,"COMERCIAL_IVA_MAPEADO_ETAPA_1")
		
		,COMERCIAL_CAPITAL_MAPEADO_ETAPA_2(304L,"COMERCIAL_CAPITAL_MAPEADO_ETAPA_2")
		,COMERCIAL_INTERES_MAPEADO_ETAPA_2(325L,"COMERCIAL_INTERES_MAPEADO_ETAPA_2")
		,COMERCIAL_IVA_MAPEADO_ETAPA_2(305L,"COMERCIAL_IVA_MAPEADO_ETAPA_2")
		
		,COMERCIAL_CAPITAL_MAPEADO_ETAPA_3(306L,"COMERCIAL_CAPITAL_MAPEADO_ETAPA_3")
		,COMERCIAL_INTERES_MAPEADO_ETAPA_3(326L,"COMERCIAL_INTERES_MAPEADO_ETAPA_3")
		,COMERCIAL_IVA_MAPEADO_ETAPA_3(307L,"COMERCIAL_IVA_MAPEADO_ETAPA_3")
		
		,COMERCIAL_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_1(308L,"COMERCIAL_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_1")
		,COMERCIAL_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_2(309L,"COMERCIAL_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_2")
		,COMERCIAL_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_3(310L,"COMERCIAL_SUMA_CAPITAL_INTERES_EPRC_PROVISION_ETAPA_3")
		
		//,COMERCIAL_SUMA_IVA_OTROS_GASTOS_DE_TRABAJO(311L,"SUMA_IVA_OTROS_GASTOS_DE_TRABAJO")
		
		,COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_1(311L,"COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_1")
		,COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_2(312L,"COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_2")
		,COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_3(313L,"COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_3")
		
		//,COMERCIAL_ACREEDORES_COMISION_POR_APERTURA(315L,"COMERCIAL_ACREEDORES_COMISION_POR_APERTURA")
		//,COMERCIAL_ACREEDORES_IVA_COMISION_POR_APERTURA(316L,"COMERCIAL_ACREEDORES_IVA_COMISION_POR_APERTURA")
		
		,COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1(314L,"COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1")
		,COMERCIAL_EPRC_PROVISION_ETAPA_1(315L,"COMERCIAL_EPRC_PROVISION_ETAPA_1")
		,COMERCIAL_EPRC_CARTERA_ETAPA_1(330L,"COMERCIAL_EPRC_CARTERA_ETAPA_1")
		
		,COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2(316L,"COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2")
		,COMERCIAL_EPRC_PROVISION_ETAPA_2(317L,"COMERCIAL_EPRC_PROVISION_ETAPA_2")
		,COMERCIAL_EPRC_CARTERA_ETAPA_2(331L,"COMERCIAL_EPRC_CARTERA_ETAPA_2")
		
		,COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3(318L,"COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3")
		,COMERCIAL_EPRC_PROVISION_ETAPA_3(319L,"COMERCIAL_EPRC_PROVISION_ETAPA_3")
		,COMERCIAL_EPRC_CARTERA_ETAPA_3(332L,"COMERCIAL_EPRC_CARTERA_ETAPA_3")
		
		,CREDITO_INCOBRABLE_A(193L,"CREDITO_INCOBRABLE_A")
		,CREDITO_INCOBRABLE_B(194L,"CREDITO_INCOBRABLE_B")
		;
		 
		private Long id;
		private String descripcion;

		private CatalogoMinimoMapeadoEtapas(Long id) {
			this.id = id;
		}
		private CatalogoMinimoMapeadoEtapas(Long id, String descripcion) {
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
	
	
	public static enum MapeoCatProcesos {
		TRASPASO_ETAPA_1(18L,"TRASPASO_ETAPA_1")
		,TRASPASO_ETAPA_2(19L,"TRASPASO_ETAPA_2")
		,TRASPASO_ETAPA_3(20L,"TRASPASO_ETAPA_3")
		,TRASPASO_QUITA(21L,"TRASPASO_QUITA")
		,TRASPASO_CASTIGO(22L,"TRASPASO_CASTIGO")
		,TRASPASO_ELIMINACION(23L,"TRASPASO_ELIMINACION")
		,TRASPASO_ROBO_IDENTIDAD(24L,"TRASPASO_ROBO_IDENTIDAD");
		
		private Long id;
		private String descripcion;

		private MapeoCatProcesos(Long id) {
			this.id = id;
		}
		private MapeoCatProcesos(Long id, String descripcion) {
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
	
	
	public static enum SubEstatusMascara {
		QUITA(4L,"QUITA")
		,CASTIGO(5L,"CASTIGO")
		,ELIMINACION(6L,"ELIMINACION")
		,ROBO_IDENTIDAD(7L,"ROBO_IDENTIDAD")
		,LIQUIDADO(8L,"LIQUIDADO")
		,ETAPA_1(1L,"ETAPA_1")
		,ETAPA_2(2L,"ETAPA_2")
		,ETAPA_3(3L,"ETAPA_3");
		
		private Long id;
		private String descripcion;

		private SubEstatusMascara(Long id) {
			this.id = id;
		}
		private SubEstatusMascara(Long id, String descripcion) {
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
	
	
	public enum DireccionContable {
		ORDINARIO(1l),REVERSO(2l);
		private Long id;

		
		private DireccionContable(Long id) {
			this.id = id;
		}

		public Long getId() {
			return id;
		}
		public static DireccionContable findDireccion(Long id)
		{
			for(DireccionContable dx : DireccionContable.values())
			{
				if(id.equals(dx.id))
					return dx;
			}
			return null;
		}
	}
	
	public enum NaturalezaContable{
		CREDITO("C"),DEBIDO("D"),ORIGINAL("O"),INVERSO("I");
		
		private String abv;

		private NaturalezaContable(String abv) {
			this.abv = abv;
		}

		public String getAbv() {
			return abv;
		}
		public static boolean isNaturaleza(String nat){
			if (nat != null){
				for (int i = 0; i < NaturalezaContable.values().length; i++) {
					if (NaturalezaContable.values()[i].getAbv().equals(nat)) {						
						return true;
					}
				} 
			}
			return false;
		}
	}
	
	/**
	 * 
	 * @author balderasj
	 *
	 *	ALL_STS - parametro para operaciones sin importar su estatus
	 *	ONE - parametro para solo afectar una operacion
	 *	ALL - parametro para obtener el estado de impagados de todas las operaciones
	 */
	public enum ModoSaldo
	{
		ALL_STS(2),ONE(0), ALL(1);
		int modo;
		
		ModoSaldo(int modo)
		{
			this.modo = modo;
		}
		
		public int getModo()
		{
			return modo;
		}
	}

	
	/**
	 * Caso 1 - Liquidados 
	 */
	public static enum TraspasosLiquidados {
		 ANULADO(24L),
		 CANCELADO(16L),
		 LIQUIDADO(9L),
		 LIQUIDADO_POR_REFINANCIAMIENTO(21L),
		 LIQUIDADO_POR_SINIESTRO(18L);
		
		private Long clave;

		private TraspasosLiquidados(Long clave) {
			this.clave = clave;
		}

		public static boolean isLiquidado(Long id){
			if (id != null){
				for (int i = 0; i < TraspasosLiquidados.values().length; i++) {
					if (TraspasosLiquidados.values()[i].getClave().equals(id)) {						
						return true;
					}
				} 
			}
			return false;
		}
		
		public Long getClave() {
			return clave;
		}

	}
	
	
	/**
	 * Catalogo estatus de Operacion. Tabla CAT_STATUS_OPERACION 
	 */
	public static enum TraspasosVencidos {
		 FRAUDE_NO_ATRIBUIBLE(23l),
		 JURIDICO(19l), 
		 VEHICULO_RETIRADO(25l), 
		 VENCIDO(8L);
		
		private Long clave;

		private TraspasosVencidos(Long clave) {
			this.clave = clave;
		}

		public static boolean isVencido(Long id){
			if (id != null){
				for (int i = 0; i < TraspasosVencidos.values().length; i++) {
					if (TraspasosVencidos.values()[i].getClave().equals(id)) {						
						return true;
					}
				} 
			}
			return false;
		}
		
		public Long getClave() {
			return clave;
		}

	}
	
	/**
	 * Caso 3 de traspasos contables - Vigentes
	 */
	public static enum TraspasosVigentes {
		 SINIESTRO(20l),
		 VIGENTE(7L);
		
		private Long clave;

		private TraspasosVigentes(Long clave) {
			this.clave = clave;
		}

		public static boolean isVigente(Long id){
			if (id != null){
				for (int i = 0; i < TraspasosVigentes.values().length; i++) {
					if (TraspasosVigentes.values()[i].getClave().equals(id)) {						
						return true;
					}
				} 
			}
			return false;
		}
		
		public Long getClave() {
			return clave;
		}

	}
	
	/**
	 * Catalogo estatus de Operacion. Tabla CAT_STATUS_OPERACION 
	 */
	public static enum TraspasosFallidos {
		 FALLIDO(58l);
		
		private Long clave;

		private TraspasosFallidos(Long clave) {
			this.clave = clave;
		}

		public static boolean isFallido(Long id){
			if (id != null){
				for (int i = 0; i < TraspasosFallidos.values().length; i++) {
					if (TraspasosFallidos.values()[i].getClave().equals(id)) {						
						return true;
					}
				} 
			}
			return false;
		}
		
		public Long getClave() {
			return clave;
		}

	}

	
	/**
	 * type asiento reference
	 */
	public enum ReferenciaAsiento { 
		AREF_DCOBRO(1L),
		AREF_PCOMISION(5L),
		AREF_FCOMISION(3L),
		AREF_INSO(6L),
		AREF_OPER(7L),
		AREF_REC(8L);
		
		private long id;
		ReferenciaAsiento(long id)
		{
			this.id = id;
		}
		
		public Long getId()
		{
			return id;
		}
	}
	
	
	public enum ProcesosContables{
		ALTA_DE_CREDITO(1L)
		,COBROS(2L)
		,TRASPASOS_DIA_1(3L)
		,TRASPASOS_DIA_6(4L)
		,TRASPASOS_DE_FALLIDOS(5L)
		,PROVISION_DE_INTERESES(6L)
		,PROVISION_DE_COMISION_APERTURA(7L)
		,PROVISION_DE_COMISION_CEDIDA(8L)
		,PROVISION_DE_INSOLVENCIAS(9L)
		,PAGO_DE_COMISIONES(10L)
		,SANEAMIENTO_DE_CARTERA(11L)
		,AJUSTES_COMISION_CEDIDA(12L)
		,TRASPASO_A_CARTERA_VIGENTE(13L);
		private Long id;

		private ProcesosContables(Long id) {
			this.id = id;
		}

		public Long getId() {
			return id;
		}
		
	}
	
	public enum TiposReferencia{
		APLICACION_COBROS(1l)
		,CONTABILIDAD(2L)
		,ALTA(4l)
		,AJUSTE_COMICION(3l)
		,PAGO_COMICION(5l)
		,INSOLVENCIA(6l)
		,ASIENTO_CONTABLE(7L)
		,ASIENTO_TXT(8L)
		,CAMBIO_ESTATUS(9L)
		,SANEAMIENTO(10L)
		,RENOVACION_SEGURO(11L)
		,MIGRACION_ASIENTO(90L)		
		;
		private Long id;

		private TiposReferencia(Long id) {
			this.id = id;
		}

		public Long getId() {
			return id;
		}

	}
	
	//transactions
	public enum Transaccion {
		ALTA_DE_CREDITO(100L),
		TRAS_COM_APERTURA(121L),
		COBRO_PLAN_CONFIANZA(205L), //205  COBRO PLAN CONFIANZA;
		COBRO_EXCEDENTE_PLAN_CONFIANZA(231L), //231  EXCEDENTE COBRO PLAN CONFIANZA;		
		COBRO_VIG_NO_EXIGIBLE(210L), //210  COBRO RECIBO VIG. NO EX.;
		COBRO_VIG_EXIGIBLE(220L), //220  COBRO RECIBO VIG. EX.;
		COBRO_VEN_NO_EXIGIBLE(213L), //213  COBRO RECIBO VEN. NO EX;
		COBRO_VEN_EXIGIBLE(212L), //212  COBRO RECIBO VEN.;
		COBRO_FALLIDO(550L), //550  COBROS FALLIDOS;
		COBRO_MORATORIOS(211L), //211  COBRO INT. MORA. VEN. EX.;		
		COBRO_MORATORIOS_X_LIQUIDACION(230L), //230  COBRO PENA. PARA LIQ.; public static Long RECIBO_EXCEDIDO = 230L;
		COBRO_LIQUIDACION_ANTICIPADA(225L), //225  COBRO DE LIQ. ANTICIPADA;

		COBRO_SALDOS_A_FAVOR(232L), //510  COBRO PAGO_SALDOS_A_FAVOR;
		PAGO_SALDOS_A_FAVOR(510L), //510  COBRO PAGO_SALDOS_A_FAVOR;

		
		TRAS_VIGN_VIGE(120L), //120  TRAS. VIG. NO EX. A EX.; Traspaso del dia 6				
		TRAS_VIGEX_VENEX(248L), //248  TRAS. VIG. EX. A VEN. EX.;		
		TRAS_VIGNOEX_VENEX(254L), //254  TRAS. VIG. NO EX. A VEN. EX.;		
		TRAS_VIGNOEX_VENNOEX(245L), //245  TRAS.VIG.NOEX.A VEN.NOEX.;						
		TRAS_VENNOEX_VENEX(251L), //251  TRAS.VEN.NOEX A VEN.EX.; ok		
		TRAS_VENEX_VIGEX(160L), //160  TRAS. VEN. EX. A VIG. EX.;
		TRAS_VENEX_VIGNOEX(161L), //161  TRAS. VEN.EX. A VIG.NoEX.;
		TRAS_VENNOEX_VIGNOEX(162L), //162  T.INS.VEN.NOEX.A VIG.NOEX;
		TRAS_VENN_VIGN(253L),//  T. VEN.NOEX. A VIG.NOEX.; No definido en la guia pero si esta en el catalogo
		
		PROV_INT_VENCIDO_CUENTAS_ORDEN(108L),
		PROV_INT(110L), //110  PROV. DE INTERESES;
		PROV_INT_COBRO_VIG_NOEX(109L), //109  PROV.INT. COBRO ORDINARIO;	
		PROV_INT_COBRO_VIG_EX(111L), //109  PROV.INT. COBRO ORDINARIO;
		PROV_INT_COBRO_VEN_NOEX(112L), //109  PROV.INT. COBRO ORDINARIO;
		PROV_INT_COBRO_VEN_EX(113L), //109  PROV.INT. COBRO ORDINARIO;
		PROV_COM_APER(114L), //114  PERIODIF. COM. APERTURA;
		PROV_COM_APER_REV(214L), //214  PERIODIF. COM. APERTURA;
		PROV_COM_CEDIDA(115L), //115  PERIODIF. COM. CEDIDA;
		PROV_COM_CEDIDA_REV(215L), //115  PERIODIF. COM. CEDIDA;
		PROV_PER_INSOLVENCIA(300L), //300  PERIODIF. DE INSOLVENCIAS;
		PROV_COB_FALLIDO(301L),	//301  COBRO DE RECIBO FALLIDO;
		
		PAGO_COMISION(500L), //500  PAGO COMISIONES;
		ALTA_COMISIONES(103L), //103  ALTA COM. CEDIDA;
		TRANS_COMISIONES(122L), //122  TRAS. COM. CEDIDA;
		FIXALTA_COMISIONES(403L), //103  ALTA COM. CEDIDA;
		FIXTRANS_COMISIONES(422L), //122  TRAS. COM. CEDIDA;
		COSTO_X_ORIGINACION_FIS(423L), //122  TRAS. COM. CEDIDA;
		COSTO_X_ORIGINACION_MOR(424L), //122  TRAS. COM. CEDIDA;
		INCENTIVO_COMERCIAL_RH(425L), //122  TRAS. COM. CEDIDA;
		
		AJUSTE_LIQUIDADOS(257L),//257  AJUSTE LIQUIDACION;
		AJUSTE_VIG_VEN(256L),//256  AJUSTE CARTERA;
		AJUSTE_FALLIDOS(258L),//258  TRASPASO FALLIDOS;
		AJUSTE_PROV_COM_APERTURA(259L),//259  AJUSTE_PROV_COM_APERTURA;
		AJUSTE_PROV_COM_CEDIDA(260L),//260  AJUSTE_PROV_COM_CEDIDA;
		
		RENOVACION_VIGENTE(600L),//600 RENOVACION VIGENTE AUTO
		RENOVACION_VENCIDO(601L),//601 RENOVACION VENCIDO AUTO
		RENOVACION_VIGENTE_VIDA(602L),//600 RENOVACION VIGENTE VIDA
		RENOVACION_VENCIDO_VIDA(603L),//601 RENOVACION VENCIDO VIDA
		RENOVACION_VIGENTE_ASISFUN(604L),
		RENOVACION_VENCIDO_ASISFUN(605L),
//		ASISTENCIA_INTEGRAL(951L),
//		GARANTIA_ESTETICA(952L),
		ASISTENCIA_INTEGRAL_PP(953L),
		GARANTIA_ESTETICA_PP(954L),
		PLUS_KEY_PP(955L),
		CERO_DEDUCIBLE_PP(956),
		LLANTA_RIN_PP(957),
		ASISTENCIA_FUNERARIA(958),
		CAR_COVER_PP(959),
		CALCULO_MORATORIO_CTAS_ORDEN(980L);
		
		//100  ALTA DE CREDITO;
			//121  TRAS. COM. APERTURA;
			//302  TRAS. DE FALLIDO;
			
			//900  MIGRACION ASIENTO;
			//950  ASIENTO SIN AJUSTE;
		private long id;
		Transaccion(long id)
		{
			this.id = id;
		}
		
		public Long getId()
		{
			return id;
		}
	}
}
