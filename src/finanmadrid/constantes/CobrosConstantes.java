package finanmadrid.constantes;

import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.Str;

public class CobrosConstantes {
	public static final Integer PRESICION_EN_CALCULOS = 12;
	public static final String CUATRO_MESES_INCREMENTO = "CUATRO_MESES_INCREMENTO";
	public static final String USUARIO_ELIMINA_SALDOS_A_FAVOR = "USUARIO_ELIMINA_SALDOS_A_FAVOR";
	public static final String CANDADO_BITACORA_COBROS_PERSISTENTE = "CANDADO_BITACORA_COBROS_PERSISTENTE";
	
	public enum TipoPantallaCobros {
		CARGA_COBROS(1L), APLICACION_COBROS(2L);
		
		private final Long id;

		private TipoPantallaCobros(Long id) {
			this.id = id;
		}
		
		public Long getId() {
			return id;
		}
	}

	public enum TipoAmortizacionDetalle {
		NORMAL_TABLA(1l), VIDA_NIVELADA_TABLA(2L),AUTO_NIVELADA_TABLA(3l), PRINCIPAL_NIVELADA_TABLA(4L);
		
		
		private final Long id;

		private TipoAmortizacionDetalle(Long id) {
			this.id = id;
		}

		public static EstadoRecibo getById(Long id){
			EstadoRecibo estadoRecibo = null;
			if (id != null) {
				for (int i = 0; i < EstadoRecibo.values().length; i++) { 
					if (EstadoRecibo.values()[i].getId().equals(id)) {
						estadoRecibo = EstadoRecibo.values()[i];
						break;
					}
				} 
			}
			return estadoRecibo;
		}
		
		public Long getId() {
			return id;
		}
	}
	
	public enum EstadoRecibo {
		PENDIENTE(1l), PAGADO(2L);
		
		
		private final Long id;

		private EstadoRecibo(Long id) {
			this.id = id;
		}

		public static EstadoRecibo getById(Long id){
			EstadoRecibo estadoRecibo = null;
			if (id != null) {
				for (int i = 0; i < EstadoRecibo.values().length; i++) { 
					if (EstadoRecibo.values()[i].getId().equals(id)) {
						estadoRecibo = EstadoRecibo.values()[i];
						break;
					}
				} 
			}
			return estadoRecibo;
		}
		
		public Long getId() {
			return id;
		}
	}
	
	public static enum ConceptoCobro {
		 AUTO(1L)
		,SEGURO_AUTO(2L)
		,SEGURO_VIDA(3L)
		,COMISION_APERTURA(4L)
		,IVA_COM_APER(5L)
		,INTERES_AUTO(6L)
		,INTERES_SEGURO_AUTO(7L)
		,INTERES_SEGURO_VIDA(8L)
		,INTERES_COMISION_APERTURA(9L)
		,INTERES_IVA_COM_APER(10L)
		,IVA_INTERES_AUTO(11L)
		,IVA_INTERES_SEGURO_AUTO(12L)
		,IVA_INTERES_SEGURO_VIDA(13L)
		,IVA_INTERES_COMISION_APERTURA(14L)
		,IVA_INTERES_IVA_COM_APER(15L)
		,INTERES_MORATORIO(16L)
		,IVA_INTERES_MORATORIO(17L)
		,COMISION_INTERES(18L)
		,COMISION_IVA(19L);
		
		
		
		private final Long id;

		private ConceptoCobro(Long id) {
			this.id = id;
		}

		public static ConceptoCobro getById(Long id){
			ConceptoCobro conceptoCobro = null;
			if (id != null) {
				for (int i = 0; i < ConceptoCobro.values().length; i++) { 
					if (ConceptoCobro.values()[i].getId().equals(id)) {
						conceptoCobro = ConceptoCobro.values()[i];
						break;
					}
				} 
			}
			return conceptoCobro;
		}
		
		public Long getId() {
			return id;
		}
	}
	
	public static enum TipoConceptoCobro {
		CAPITAL(1L), INTERES(2L), IVA(3L);
		private final Long id;

		private TipoConceptoCobro(Long id) {
			this.id = id;
		}

		public static TipoConceptoCobro getById(Long id){
			TipoConceptoCobro concepto = null;
			if (id != null){
				for (int i = 0; i < TipoConceptoCobro.values().length; i++) {
					if (TipoConceptoCobro.values()[i].getId().equals(id)) {
						concepto	= TipoConceptoCobro.values()[i];
						break;
					}
				} 
			}
			return concepto;
		}
		
		public Long getId() {
			return id;
		}
	}
	
	public static enum AccesoriosAmortizacion {
		  PRINCIPAL(1L)
		, SEGURO_AUTO(2L)
		, SEGURO_VIDA(3L)
		, COMISION_APERTURA(4L)
		, IVA_COMISION_APERTURA(5L);;
		
		 private final Long id;

		private AccesoriosAmortizacion(Long id) {
			this.id = id;
		}

		public static AccesoriosAmortizacion getById(Long id){
			AccesoriosAmortizacion concepto = null;
			if (id != null){
				for (int i = 0; i < AccesoriosAmortizacion.values().length; i++) {
					if (AccesoriosAmortizacion.values()[i].getId().equals(id)) {
						concepto	= AccesoriosAmortizacion.values()[i];
						break;
					}
				} 
			}
			return concepto;
		}
		
		public Long getId() {
			return id;
		}
	}
	
	
	public static enum AccesoriosAmortizacionMensualidadNivelada {
		PRINCIPAL(1L)
		, SEGURO_AUTO(2L)
		, SEGURO_VIDA(3L)
		, COMISION_APERTURA(4L)
		, IVA_COMISION_APERTURA(5L);;
		
		 private final Long id;

		private AccesoriosAmortizacionMensualidadNivelada(Long id) {
			this.id = id;
		}

		public static AccesoriosAmortizacionMensualidadNivelada getById(Long id){
			AccesoriosAmortizacionMensualidadNivelada concepto = null;
			if (id != null){
				for (int i = 0; i < AccesoriosAmortizacionMensualidadNivelada.values().length; i++) {
					if (AccesoriosAmortizacionMensualidadNivelada.values()[i].getId().equals(id)) {
						concepto	= AccesoriosAmortizacionMensualidadNivelada.values()[i];
						break;
					}
				} 
			}
			return concepto;
		}
		
		public Long getId() {
			return id;
		}
	}
	
	
	public static enum CobrosOperaciones {
		  CONTEO_COBROS_APLICADOS(Mensajes.messages.getMessage("accion.consultar.conteo_cobros_aplicados"))
		, CONTEO_COBROS_POR_APLICAR(Mensajes.messages.getMessage("accion.consultar.conteo_cobros_por_aplicar"))
		, DESCONOCIDA(Mensajes.messages.getMessage("Accion.Desconocida"))
		, EXPORT(Mensajes.messages.getMessage("accion.export"))
		, EXPORT_CEC(Mensajes.messages.getMessage("accion.export.ce"))
		, EXPORT_STP(Mensajes.messages.getMessage("accion.export.stp"))
		, EXPORT_BNCPL(Mensajes.messages.getMessage("accion.export.bcpl"))
		, EXPORT_FINSUS(Mensajes.messages.getMessage("accion.export.FNSS"))
		, CONSULTA_COBROS_ACUMULADO("Cobros Acumulados")
		, REMOVER("removerArchivo");  
		  
		private String descripcion;

		private CobrosOperaciones(String descripcion) {
			this.descripcion = descripcion;
		}

		public String getDescripcion() {
			return descripcion;
		}

		public static CobrosOperaciones getIdByDescription(String description) {
			if (Str.tieneValor(description)) {
				for (CobrosOperaciones op : CobrosOperaciones.values()) {
					if (op.getDescripcion().equals(description)) {
						return op;
					}
				}
			}
			return DESCONOCIDA;
		}
	}
	
	public static enum TipoAmortizacion {
		  ORDINARIO(1L)
		, ENTREGA_A_CUENTA(2L)
		, INCREMENTO_CAPITAL(3L);
		  
		 private final Long id;

		private TipoAmortizacion(Long id) {
			this.id = id;
		}

		public Long getId() {
			return id;
		}
		 
	}
	

	public static enum TiposAplicacion {
		  ORDINARIO(1L,true,false)
		, RED_PLAZO_ORD(11L,true,false)
		, RED_CUOTA_ORD(12L,true,false)

 	    , RED_PLAZO_DIR(2L,false,false)
		, RED_CUOTA_DIR(3L,false,false)
		
		, LIQ_TOTAL(4L,false,true)
		, LIQ_SINIESTRO(5L,false,true)
		, LIQ_REFINAN(6L,false,true)
		
		, NO_APLICA(null,false,false)
		, REVERSADO(13L,false,false);

		private final Long tipo;
		private final boolean adelantados;
		private final boolean liqAnticipada;
		

		private TiposAplicacion(Long tipo, boolean adelantados, boolean liqAnticipada) {
			this.tipo = tipo;
			this.adelantados = adelantados;
			this.liqAnticipada = liqAnticipada;
		}



		public static TiposAplicacion getTipo(Long tipo) {
			for (TiposAplicacion ta : TiposAplicacion.values()) {
				if (ta == null || ta.getTipo() == null)
					continue;
				if (ta.getTipo().intValue() == tipo.intValue())
					return ta;
			}
			return NO_APLICA;
		}
		
		public Long getTipo() {
			return tipo;
		}

		public boolean isAdelantados() {
			return adelantados;
		}

		public boolean isLiquidacionAnticipada() {
			return liqAnticipada;
		}
		
	}
}
