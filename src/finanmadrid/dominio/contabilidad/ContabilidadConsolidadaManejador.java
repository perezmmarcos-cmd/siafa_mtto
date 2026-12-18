package finanmadrid.dominio.contabilidad;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.TiposReferencia;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.AsientosTxt;
import finanmadrid.persistencia.pojo.CatCuentasContables;
import finanmadrid.persistencia.pojo.CatTiposReferencia;
import finanmadrid.persistencia.pojo.CatTransacciones;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * 
 * @author amarroqu
 *
 */
public class ContabilidadConsolidadaManejador extends SiafaManejador implements ContabilidadConsolidadaService{
	private static Log log = LogFactory.getLog(ContabilidadConsolidadaManejador.class);


	private ContabilidadService contabilidadManejador;
	
//	@Override
//	public void guardarAsientoDeCobroComoAsientoContable(List<AsientosTxt> asientosList) throws FinanMadridException {
//		log.debug("Guardando asientos txt en asientos_contables...");
//		try {
//			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
//			for (AsientosTxt asientoTxt : asientosList) {
//				AsientosContables asiento = new AsientosContables();
//				asiento.setContabilidad(contabilidad);
//				
//				System.out.print("Contrato: "+asientoTxt.getContrato());
//				Operaciones operacion = (Operaciones) findUniqueByProperty("numeroContrato", "%"+asientoTxt.getContrato()+"%", Operaciones.class);
//				asiento.setOperaciones(operacion);
//				
//				asiento.setCatCuentasContables(new CatCuentasContables(asientoTxt.getIdCuenta()));				
//				
//				if ("PROV.INT. COBRO ORDINARIO".contains(asientoTxt.getDescripcion())){
//					asiento.setCatTransacciones(new CatTransacciones(Transaccion.PROV_INT_COBRO_VIG_NOEX.getId()));	
//				}
//				else if ("COBRO RECIBO VIG. EX.".contains(asientoTxt.getDescripcion())){
//					asiento.setCatTransacciones(new CatTransacciones(Transaccion.COBRO_VIG_EXIGIBLE.getId()));
//				}
//				else if ("COBRO RECIBO VIG. NO EX.".contains(asientoTxt.getDescripcion())){
//					asiento.setCatTransacciones(new CatTransacciones(Transaccion.COBRO_VIG_NO_EXIGIBLE.getId()));
//				}
//				asiento.setImporte(asientoTxt.getImporte());
//				asiento.setNaturaleza(asientoTxt.getNaturaleza());				
//				asiento.setReverso(DireccionContable.REVERSO.getId());
//				
//				String recibo = asientoTxt.getReferencia().toString();
//				recibo = recibo.replace(operacion.getIdOper().toString(), "");				
//				asiento.setNumeroRecibo(Long.valueOf(recibo));
//				
//				System.out.println(" Recibo: "+recibo);
//				
//				CobrosAmortizacion cobrosAmortizacion = (CobrosAmortizacion)findUniqueByProperties(CobrosAmortizacion.class
//						, "id.amortizaciones.id.numeroRecibo = ? and id.amortizaciones.id.operaciones = ? and (amortizacion = ? or interes = ? or iva = ?)",Long.valueOf(recibo), operacion,asientoTxt.getImporte(),asientoTxt.getImporte(),asientoTxt.getImporte());				
//				asiento.setReferencia(cobrosAmortizacion.getId().getDetCobros().getIdDetCobro());
//				asiento.setCatTiposReferencia(new CatTiposReferencia(TiposReferencia.APLICACION_COBROS.getId()));				
////				guardar(asiento);
//			}
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("Error al guardar asientos txt en asientos contables");
//		}
//		
//	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

}
