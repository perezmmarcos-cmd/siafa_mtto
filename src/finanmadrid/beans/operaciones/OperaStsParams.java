package finanmadrid.beans.operaciones;

import java.util.ArrayList;
import java.util.List;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;

public class OperaStsParams 
{
	//status
	//	apertura
	public static Long PARCIAL = 17L;
	public static Long RECONSIDERADA = 26L;
	public static Long INGRESADA = 27L; 
	public static Long ASIGNADA = 31L;
	//	activacion
	public static Long IMPRESO = 11L;
	public static Long VIGENTE = 7L;
	
	//	ohters
	public static final Long LIQUIDACION_SINIESTRO = 18L;
	public static final Long TERMINADO = 10L;
	public static final Long RECIBO_VIGENTE = 13L;
	public static final Long RECIBO_VENCIDO = 14L;
	public static final Long RECIBO_PAGADO = 15L;
	public static final Long JURIDICO = 19L;
	public static final Long VENCIDO = 8L;
	public static final Long SINIESTRO = 20L;
	public static final Long PARCIAL_SINIESTRO = 12L;
	public static final Long LIQUIDACION_REFINANCIAMIENTO = 21L;
	public static final Long FRAUDE_CLIENTE = 22L;
	public static final Long VEHICULO_RETIRADO = 25L;
	public static final Long FRAUDE_NO_CLIENTE = 23L;
	public static final Long ANULADO = 24L;
	public static final Long PROCESO = 1L;
	public static final Long REVISADO = 2L;
	public static final Long VALIDO_BURO = 3L;
	public static final Long APROBADO = 4L;
	public static final Long RECHAZADO = 5L;
	public static final Long LIBERADO = 6L;
	public static final Long LIQUIDADO = 9L;
	public static final Long FALLIDO = 58L;
	public static final Long CANCELADO = 16L;
	public static final Long RECONSIDERAR = 26L;
	public static final Long CONDICIONADA = 28L;
	public static final Long VERIFICADA = 29L;
	public static final Long PREAPROBADA = 30L;
		
	
	public enum EstatusCartera {
		VIGENTE(1L), VENCIDO(2L);
		
		private Long id;

		private EstatusCartera(Long id) {
			this.id = id;
		}

		public Long getId() {
			return id;
		}
		
		public static EstatusCartera getById(Long id){
			EstatusCartera estatusCartera = null;
			if (id != null){
				for (int i = 0; i < EstatusCartera.values().length; i++) {
					if (EstatusCartera.values()[i].getId().equals(id)) {
						estatusCartera	= EstatusCartera.values()[i];
						break;
					}
				} 
			}
			return estatusCartera;
		}
		
	}
	

	
//	public List<Long> stsPagos(String tp) {
//		
//		List<Long>ids = new ArrayList<Long>();
//		
//		if(tp == "" || tp.equals(DataHard.ST_PAY_CONFIA)){
//			ids.addAll(getIdsPago(DataHard.ST_PAY_CONFIA));
//		}
//		
//		if(tp == "" || tp.equals(DataHard.ST_PAY_ALIVE)){
//			ids.addAll(getIdsPago(DataHard.ST_PAY_ALIVE));
//		}
//		
//		return ids;
//	}
	
//	private List<Long> getIdsPago(String desc)
//	{
//		return DataHard.getParamLIds(desc);
//	}
	
	public boolean operaFor(Long st, Long indiceParametros)
	{
	
		List<Long> operacionesList = Parser.cadenaAListaLongs(ParametrosSistema.obtenerValor(indiceParametros));		
		for(Long id : operacionesList) {
			if(st.intValue() == id.intValue()) {
				return true;
			}
		}
		return false;
	}
}
