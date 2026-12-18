package finanmadrid.dominio.contabilidad;

import java.text.DecimalFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.procesos.conta.reporte.ContableRptBean;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.EstatusOperacionCartera;
import finanmadrid.constantes.AperturaConstantes.PersonasConsumoComercial;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ConstantesContable.ConceptosFallidosTxtSci;
import finanmadrid.constantes.ConstantesContable.ProcesosContables;
import finanmadrid.constantes.ConstantesContable.SubEstatusMascara;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.VwLayoutContables;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.contabilidad.CatMinimoMapeoHqlFilter;
import finanmadrid.persistencia.filters.contabilidad.CatMinimoMapeoIdHqlFilter;
import finanmadrid.persistencia.filters.contabilidad.ExtraccionContablesMapeoSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.ExtraccionContablesSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.ExtraccionContablesTxtSqlFilter;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.CatMinimo;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTSCI;
import finanmadrid.persistencia.pojo.MapeoCuentasSci;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.RelAsientosSci;
import finanmadrid.persistencia.pojo.SqlConsultaMapeoFallido;
import finanmadrid.persistencia.pojo.SqlLayoutContablesSci;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * Genera auxiliares contables
 * 
 * @author jbalderas
 * @version inicial - ProcesosContablesManejador
 * 
 * @author amarroqu
 * @version 20130109 - Se modifica a nueva arquitectura y se agrega periodo contable como criterio de filtrado
 *
 */
@SuppressWarnings("unchecked")
public class ExtraccionContableManejador extends SiafaManejador implements ExtraccionContableService {
	private static Log log = LogFactory.getLog(ExtraccionContableManejador.class);
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ExtraccionContableService#paginadorBitacoraContabilidad(finanmadrid.beans.procesos.conta.reporte.ContableRptBean, java.lang.Long)
	 */
	public void paginadorBitacoraContabilidad(Long[] idPropietario, ContableRptBean bean, Long tipoPersona,Long tipoCartera)throws FinanMadridException{
		try {
			List<SqlLayoutContablesSci> layoutContablesSci = null;
			int index = 0;
			FmatfTSCI fmatfTSCI = (FmatfTSCI) findUniqueByProperties(FmatfTSCI.class, "estatusGenerar = ? ", "N");
			do {
				ExtraccionContablesSqlFilter contablesSqlFilter = new ExtraccionContablesSqlFilter(bean.getLayout().getNumCtoCompleto(), idPropietario, bean.getLayout().getIdPeriodo(), bean.getRinit(), bean.getRend(), bean.getLayout().getIdProceso(), bean.getLayout().getIdBanco(), bean.getLayout().getIdTransaccion(), bean.getLayout().getIdTipoCobro(),tipoPersona,true,true,tipoCartera);
				layoutContablesSci = (List<SqlLayoutContablesSci>) filterService.findBySqlFilter(contablesSqlFilter, index, 400);				
				guardarBitacoraContabilidad(layoutContablesSci,fmatfTSCI.getIdBitacotaSci());
				index += 400;
			} while(!layoutContablesSci.isEmpty());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error paginadorBitacoraContabilidad");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ExtraccionContableService#guardarBitacoraContabilidad(java.util.List, java.lang.Long)
	 */
	public void guardarBitacoraContabilidad(List<SqlLayoutContablesSci> layoutContablesSci,Long idBitacora)throws FinanMadridException{
		try {
			
			for (SqlLayoutContablesSci elemento : layoutContablesSci) {
				RelAsientosSci relAsientosSci = new RelAsientosSci();				
				relAsientosSci.setIdContable(elemento.getId().getIdContable());
				relAsientosSci.setAsientosContables(new AsientosContables(elemento.getId().getIdContable()));				
				relAsientosSci.setFmatfTSCI(new FmatfTSCI(idBitacora));
				guardar(relAsientosSci);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error guardarBitacoraContabilidad");
		}
	}
	

	
	public List<SqlLayoutContablesSci> obtenerAsientoContable(Long[] idPropietario,ContableRptBean bean, Long tipoPersona, Long tipoCartera)throws FinanMadridException{
		try {
			
			List<SqlLayoutContablesSci> layoutContablesSci = null;
				ExtraccionContablesSqlFilter contablesSqlFilter = new ExtraccionContablesSqlFilter(bean.getLayout().getNumCtoCompleto(), idPropietario, bean.getLayout().getIdPeriodo(), bean.getRinit(), bean.getRend(), bean.getLayout().getIdProceso(), bean.getLayout().getIdBanco(), bean.getLayout().getIdTransaccion(), bean.getLayout().getIdTipoCobro(),tipoPersona,true,true,tipoCartera);
				layoutContablesSci = (List<SqlLayoutContablesSci>) filterService.findBySqlFilter(contablesSqlFilter);
				return layoutContablesSci;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error obtenerAsientoContable");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ExtraccionContableService#guardarEstatusEnviado(finanmadrid.persistencia.pojo.FmatfTSCI)
	 */
	@Override
	public void guardarEstatusEnviado(FmatfTSCI fmatfTSCI) throws FinanMadridException {
		try {
			guardar(fmatfTSCI);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error guardarEstatusEnviado");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ExtraccionContableService#guardarPeriodoXpoliza(finanmadrid.persistencia.pojo.FmatfTSCI)
	 */
	@Override
	public void guardarPeriodoXpoliza(FmatfTSCI fmatfTSCI) throws FinanMadridException {
		try {
			guardar(fmatfTSCI);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error guardarPeriodoXpoliza");
		}
	}
	
	
	/**
	 * Genera descripcion de la ausencia de transaccion a 40 caracteres
	 * @param idSubEstatusAnterior
	 * @param idSubEstatusActual
	 * @return
	 * @throws FinanMadridException
	 */
	private String obtenerDescripcionEtapaProceso(Long idSubEstatusAnterior, Long idSubEstatusActual) throws FinanMadridException {
		try {
				String conceptoEnLugarTrannsaccion = "";
				if(SubEstatusMascara.ETAPA_1.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.QUITA.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ETAPA 1 A QUITA             ";
				}else if(SubEstatusMascara.ETAPA_2.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.QUITA.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ETAPA 2 A QUITA             ";
				}else if(SubEstatusMascara.ETAPA_3.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.QUITA.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ETAPA 3 A QUITA             ";
				}else if(SubEstatusMascara.ETAPA_1.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.CASTIGO.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ETAPA 1 A CASTIGO           ";
				}else if(SubEstatusMascara.ETAPA_2.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.CASTIGO.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ETAPA 2 A CASTIGO           ";
				}else if(SubEstatusMascara.ETAPA_3.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.CASTIGO.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ETAPA 3 A CASTIGO           ";
				}else if(SubEstatusMascara.ETAPA_2.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.ELIMINACION.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ETAPA 2 A ELIMINACION       ";
				}else if(SubEstatusMascara.ETAPA_3.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.ELIMINACION.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ETAPA 3 A ELIMINACION       ";
				}else if(SubEstatusMascara.ETAPA_1.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.ROBO_IDENTIDAD.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ETAPA 1 A ROBO_IDENTIDAD    ";
				}else if(SubEstatusMascara.ETAPA_2.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.ROBO_IDENTIDAD.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ETAPA 2 A ROBO_IDENTIDAD    ";
				}else if(SubEstatusMascara.ETAPA_3.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.ROBO_IDENTIDAD.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ETAPA 3 A ROBO_IDENTIDAD    ";
				}else if(SubEstatusMascara.ELIMINACION.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.QUITA.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ELIMINACION A QUITA         ";
				}else if(SubEstatusMascara.ELIMINACION.getId().equals(idSubEstatusAnterior) && SubEstatusMascara.CASTIGO.getId().equals(idSubEstatusActual)){
					conceptoEnLugarTrannsaccion = "TRASPASO DE ELIMINACION A CASTIGO       ";
				}
				return conceptoEnLugarTrannsaccion;
				
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error obtenerDescripcionEtapaProceso");
		}
	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ExtraccionContableService#cargarArchivoMapeadoSCI(java.util.List, java.lang.Long, java.lang.String)
	 */
	public StringBuilder cargarArchivoMapeadoSCI(List<SqlConsultaMapeoFallido> lstactividades, Long idPeriodoPoliza,String fechaPeriodoContable) throws FinanMadridException {
		log.debug("Generando registro contable para SCI...");
		try {
			Long consecutivoRenglon = 1L;
			String naturaleza = "";
			
			StringBuilder registro = new StringBuilder();
				for (SqlConsultaMapeoFallido conta : lstactividades) {
					for (Long i = 1L; i <= ConstantesContable.CONCEPTOS_FALLIDOS_TXT_SCI_CONTEO_TOTAL; i++) {
						
					if(ConceptosFallidosTxtSci.CAPITAL.getId().equals(i)){
						
						if(Parser.round2(conta.getCapital()) != 0.0) {

							
							registro.append(SiafaConstantes.EMPRESA);
							registro.append(SiafaConstantes.APLICACION);
							registro.append(SiafaConstantes.TIPO_POLIZA);
							
							registro.append(fechaPeriodoContable);
							registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
							if(idPeriodoPoliza != null){
								registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
							}else{
								registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
							}
							registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));	
							
							
						registro.append(Parser.rpad(conta.getCapitalClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getCapital())> 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getCapital());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						
						
						
						}
						
				}else if(ConceptosFallidosTxtSci.INTERES.getId().equals(i)){
						
					
						if(Parser.round2(conta.getInteres()) != 0.0) {
							
							registro.append(SiafaConstantes.EMPRESA);
							registro.append(SiafaConstantes.APLICACION);
							registro.append(SiafaConstantes.TIPO_POLIZA);
							
							registro.append(fechaPeriodoContable);
							registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
							if(idPeriodoPoliza != null){
								registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
							}else{
								registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
							}
							registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
						registro.append(Parser.rpad(conta.getInteresClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getInteres()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getInteres());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						
						
						}
						
					
				}else if(ConceptosFallidosTxtSci.IVA.getId().equals(i)){
					
						if(Parser.round2(conta.getIva()) != 0.0) {
							
							registro.append(SiafaConstantes.EMPRESA);
							registro.append(SiafaConstantes.APLICACION);
							registro.append(SiafaConstantes.TIPO_POLIZA);
							
							registro.append(fechaPeriodoContable);
							registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
							if(idPeriodoPoliza != null){
								registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
							}else{
								registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
							}
							registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
						
					
						registro.append(Parser.rpad(conta.getIvaClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getIva()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getIva());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						

						
						}
					
				}else if(ConceptosFallidosTxtSci.EPRC_PROVISION.getId().equals(i)){
						
						if(Parser.round2(conta.getEprcProvision()) != 0.0) {
							
							registro.append(SiafaConstantes.EMPRESA);
							registro.append(SiafaConstantes.APLICACION);
							registro.append(SiafaConstantes.TIPO_POLIZA);
							
							registro.append(fechaPeriodoContable);
							registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
							if(idPeriodoPoliza != null){
								registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
							}else{
								registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
							}
							registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
						registro.append(Parser.rpad(conta.getEprcProvisionClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						naturaleza = "CA";
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getEprcProvision());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						
						
						}
					
				}else if(ConceptosFallidosTxtSci.OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES.getId().equals(i)){
						
						if(Parser.round2(conta.getOtrosGastosDeTrabajoNoDeducibles()) != 0.0) {
							
							registro.append(SiafaConstantes.EMPRESA);
							registro.append(SiafaConstantes.APLICACION);
							registro.append(SiafaConstantes.TIPO_POLIZA);
							
							registro.append(fechaPeriodoContable);
							registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
							if(idPeriodoPoliza != null){
								registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
							}else{
								registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
							}
							registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
						
						registro.append(Parser.rpad(conta.getOtrosGastosDeTrabajoNoDeduciblesClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getOtrosGastosDeTrabajoNoDeducibles()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getOtrosGastosDeTrabajoNoDeducibles());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						
						
						}
					
				}else if(ConceptosFallidosTxtSci.COMISION_POR_APERTURA.getId().equals(i)){
						
						if(Parser.round2(conta.getComisionPorApertura()) != 0.0) {
							
							registro.append(SiafaConstantes.EMPRESA);
							registro.append(SiafaConstantes.APLICACION);
							registro.append(SiafaConstantes.TIPO_POLIZA);
							
							registro.append(fechaPeriodoContable);
							registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
							if(idPeriodoPoliza != null){
								registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
							}else{
								registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
							}
							registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
						registro.append(Parser.rpad(conta.getComisionPorAperturaClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getComisionPorApertura()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getComisionPorApertura());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						
						
						
						}
					
				}else if(ConceptosFallidosTxtSci.IVA_POR_APERTURA.getId().equals(i)){
						
						if(Parser.round2(conta.getIvaPorApertura()) != 0.0) {
							
							registro.append(SiafaConstantes.EMPRESA);
							registro.append(SiafaConstantes.APLICACION);
							registro.append(SiafaConstantes.TIPO_POLIZA);
							
							registro.append(fechaPeriodoContable);
							registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
							if(idPeriodoPoliza != null){
								registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
							}else{
								registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
							}
							registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));

						registro.append(Parser.rpad(conta.getIvaPorAperturaClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getIvaPorApertura()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getIvaPorApertura());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						
						
						
						}
					
				}else if(ConceptosFallidosTxtSci.ACREEDORES_COMISION_POR_APERTURA.getId().equals(i)){
						
						if(Parser.round2(conta.getAcreedoresComisionPorApertura()) != 0.0) {
							
							registro.append(SiafaConstantes.EMPRESA);
							registro.append(SiafaConstantes.APLICACION);
							registro.append(SiafaConstantes.TIPO_POLIZA);
							
							registro.append(fechaPeriodoContable);
							registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
							if(idPeriodoPoliza != null){
								registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
							}else{
								registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
							}
							registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
						registro.append(Parser.rpad(conta.getAcreedoresComisionPorAperturaClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						naturaleza = "CA";
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getAcreedoresComisionPorApertura());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						
						
						}
					
				}else if(ConceptosFallidosTxtSci.ACREEDORES_IVA_COMISION_POR_APERTURA.getId().equals(i)){
						
						if(Parser.round2(conta.getAcreedoresIvaComisionPorApertura()) != 0.0) {
							
							registro.append(SiafaConstantes.EMPRESA);
							registro.append(SiafaConstantes.APLICACION);
							registro.append(SiafaConstantes.TIPO_POLIZA);
							
							registro.append(fechaPeriodoContable);
							registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
							if(idPeriodoPoliza != null){
								registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
							}else{
								registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
							}
							registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
						registro.append(Parser.rpad(conta.getAcreedoresIvaComisionPorAperturaClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						naturaleza = "CA";
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getAcreedoresIvaComisionPorApertura());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						
						
						}
					
				}else if(ConceptosFallidosTxtSci.PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO.getId().equals(i)){
						
					
						if(Parser.round2(conta.getPasoAcarteraDeCreditoConRiesgoDeCredito()) != 0.0) {
							
							registro.append(SiafaConstantes.EMPRESA);
							registro.append(SiafaConstantes.APLICACION);
							registro.append(SiafaConstantes.TIPO_POLIZA);
							
							registro.append(fechaPeriodoContable);
							registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
							if(idPeriodoPoliza != null){
								registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
							}else{
								registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
							}
							registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
							
						registro.append(Parser.rpad(conta.getPasoAcarteraDeCreditoConRiesgoDeCreditoClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getPasoAcarteraDeCreditoConRiesgoDeCredito()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getPasoAcarteraDeCreditoConRiesgoDeCredito());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						
						
						}
					
				}else if(ConceptosFallidosTxtSci.PASO_A_EPRC_PROVISION.getId().equals(i)){
						
					
						if(Parser.round2(conta.getPasoAeprcProvision()) != 0.0) {

							registro.append(SiafaConstantes.EMPRESA);
							registro.append(SiafaConstantes.APLICACION);
							registro.append(SiafaConstantes.TIPO_POLIZA);
							
							registro.append(fechaPeriodoContable);
							registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
							if(idPeriodoPoliza != null){
								registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
							}else{
								registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
							}
							registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
						registro.append(Parser.rpad(conta.getPasoAeprcProvisionClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getPasoAcarteraDeCreditoConRiesgoDeCredito()) > 0.00){
							naturaleza = "CA";
						}else{
							naturaleza = "AB";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getPasoAeprcProvision());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						
						
						}
					
				}else if(ConceptosFallidosTxtSci.CREDITO_INCOBRABLE_A.getId().equals(i)){
					
					
					if(Parser.round2(conta.getSumaCapitalInteresA()) != 0.0) {

						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
				
						registro.append(Parser.rpad(conta.getClaveCiBancoCreditoIncobrableA(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						
						if("TRASPASO DE ETAPA 2 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ETAPA 3 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion)) {
							naturaleza = "CA";
						}else if("TRASPASO DE ELIMINACION A QUITA         ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ELIMINACION A CASTIGO       ".equals(conceptoEnLugarTrannsaccion)) {
							naturaleza = "AB";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getSumaCapitalInteresA());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
						consecutivoRenglon++;
						
					
					}
				
			}else if(ConceptosFallidosTxtSci.CREDITO_INCOBRABLE_B.getId().equals(i)){
				
				
				if(Parser.round2(conta.getSumaCapitalInteresB()) != 0.0) {

					registro.append(SiafaConstantes.EMPRESA);
					registro.append(SiafaConstantes.APLICACION);
					registro.append(SiafaConstantes.TIPO_POLIZA);
					
					registro.append(fechaPeriodoContable);
					registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
					if(idPeriodoPoliza != null){
						registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
					}else{
						registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
					}
					registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
			
					registro.append(Parser.rpad(conta.getClaveCiBancoCreditoIncobrableB(), ' ', 33));
					registro.append(SiafaConstantes.SUCURSAL);
					registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
					String conceptoEnLugarTrannsaccion = "";
					conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
					registro.append(conceptoEnLugarTrannsaccion);
					
					if("TRASPASO DE ETAPA 2 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ETAPA 3 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion)) {
						naturaleza = "AB";
					}else if("TRASPASO DE ELIMINACION A QUITA         ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ELIMINACION A CASTIGO       ".equals(conceptoEnLugarTrannsaccion)) {
						naturaleza = "CA";
					}
					
					registro.append(Parser.rpad(naturaleza, ' ', 2));
					Double monto = 0.0;
					monto = Parser.round2(conta.getSumaCapitalInteresB());
					monto = Math.abs(monto);
					registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
					registro.append(SiafaConstantes.DECIMAL);
					registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
					
					
					registro.append(SiafaConstantes.DIVISA);
					registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20)+"\r\n");
					consecutivoRenglon++;
				
				
				}
			
		}
				

				
				}
			}
				
				
				return registro;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar cargarArchivoMapeadoSCI");
		}
	}
	
	
	@Override
	public StringBuilder cargarArchivoSCI(List<VwLayoutContables> lstactividades, Long idPeriodoPoliza,String fechaPeriodoContable) throws FinanMadridException {
		log.debug("Generando registro contable para SCI...");
		try {
			Long consecutivoRenglon = 1L;
			StringBuilder registro = new StringBuilder();

				for (VwLayoutContables conta : lstactividades) {
					System.out.println("contrato:"+conta.getNumeroContrato());
					registro.append(SiafaConstantes.EMPRESA);
					registro.append(SiafaConstantes.APLICACION);
					registro.append(SiafaConstantes.TIPO_POLIZA);
					
					registro.append(fechaPeriodoContable);
					registro.append(obtenerFechaContableXultimoDia(conta.getFechaCreacion(), fechaPeriodoContable));
					
					if(idPeriodoPoliza != null){
						registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
					}else{
						registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
					}
					registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					Long idTipoCartera = null;
					if (StringUtils.isNotBlank(conta.getTipoAsiento())) {
						idTipoCartera = Long.valueOf(conta.getTipoAsiento());
					}
					registro.append(Parser.rpad(obtenerMapeoXcuenta2(conta.getIdCuenta(),idTipoCartera,conta.getIdTipoCobro()), ' ', 33));
					
					registro.append(SiafaConstantes.SUCURSAL);
					registro.append(Parser.rpad(conta.getReferencia().toString(), ' ', 20));
					registro.append(mkDescConta(conta,40));
					registro.append(Parser.rpad(conta.getNaturaleza(), ' ', 2));
					registro.append(getImporteMonedaBaseOrigen(conta.getImporte(),conta.getNaturaleza()));
					registro.append(SiafaConstantes.DECIMAL);
					registro.append(getImporteMonedaBaseOrigen(conta.getImporte(),conta.getNaturaleza()));
					registro.append(SiafaConstantes.DIVISA);
					registro.append(Parser.rpad(conta.getNumeroContrato(),' ',20)+"\r\n");
					consecutivoRenglon++;
				}
				
				return registro;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar cargarArchivoSCI");
		}
	}
	
	

	/**
	 * obtiene el ultimo dia del mes cuando el asiento tenga una fecha que exceda el periodo que se necesita exportar
	 * @param fechaContable
	 * @param fechaPeriodoContable
	 * @return
	 * @throws FinanMadridException
	 */
	private String obtenerFechaContableXultimoDia(Date fechaContable, String fechaPeriodoContable)throws FinanMadridException{
		try {
			if(Parser.mkDate(fechaPeriodoContable).before(fechaContable)){
				return fechaPeriodoContable;
			}else{
				return Parser.shDate(fechaContable);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar obtenerFechaContableXultimoDia");
		}
	}
	
	
	
	public String obtenerMapeoXcuenta2(Long idCuenta, Long idTipoCartera, Long idEstatusCartera) throws FinanMadridException {
		log.debug("Obteniendo cuenta del catalogo Minimo...");
		try {
			String cuentaCM = "";
			
			if (idCuenta != null) {
				HqlFilter hqlfilter = new CatMinimoMapeoHqlFilter(idCuenta, idTipoCartera, idEstatusCartera);
				 hqlfilter.setUniqueOperation(UniqueOperation.single());
				 System.out.println(idCuenta);
				 System.out.println(idTipoCartera);
				 System.out.println(idEstatusCartera);
				 cuentaCM = (String) filterService.getUniqueResultByHqlFilter(hqlfilter);
			}
			return cuentaCM;
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getStackTrace());
			throw new FinanMadridException("error.general","Al obtener cuenta del catalogo Minimo.");
		}
	}
	public Long obtenerMapeoXcuenta3(Long idCuenta, Long idTipoCartera, Long idEstatusCartera) throws FinanMadridException {
		log.debug("Obteniendo cuenta del catalogo Minimo...");
		try {
			Long cuentaCM = null;
			
			if (idCuenta != null) {
				HqlFilter hqlfilter = new CatMinimoMapeoIdHqlFilter(idCuenta, idTipoCartera, idEstatusCartera);
				 hqlfilter.setUniqueOperation(UniqueOperation.single());
				 System.out.println("idCuenta"+idCuenta);
				 System.out.println("idTipoCartera"+idTipoCartera);
				 System.out.println("idEstatusCartera"+idEstatusCartera);
				 cuentaCM = (Long) filterService.getUniqueResultByHqlFilter(hqlfilter);
			}
			return cuentaCM;
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getStackTrace());
			throw new FinanMadridException("error.general","Al obtener cuenta del catalogo Minimo.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ExtraccionContableService#obtenerMapeoXcuenta(java.lang.Long, java.lang.String, java.lang.Long)
	 */
	public String obtenerMapeoXcuenta(Long idCuenta, String cartera, Long estatus)throws FinanMadridException{
		try {
			
			MapeoCuentasSci mapeoCuentasSciUnico = (MapeoCuentasSci) findUniqueByProperties(MapeoCuentasSci.class, "catCuentasContables.idCuenta = ? and fmatfTCatTiposCartera.idTipoCartera = null and fmatfTCatEstatusCartera.idEstatusCartera = null ",idCuenta);
			if(mapeoCuentasSciUnico != null && cartera == null && estatus == null ){
				
				CatMinimo catMinimo = (CatMinimo) findUniqueByProperties(CatMinimo.class, "idMinimo = ? ",mapeoCuentasSciUnico.getIdMapeoCuentasSci());
				return catMinimo.getClaveCiBanco();
				
			}else{
				MapeoCuentasSci mapeoCuentasSciCartera = (MapeoCuentasSci) findUniqueByProperties(MapeoCuentasSci.class, "catCuentasContables.idCuenta = ? and fmatfTCatTiposCartera.idTipoCartera = ? and fmatfTCatEstatusCartera.idEstatusCartera = null ",idCuenta,Long.parseLong(cartera));

					if(mapeoCuentasSciCartera != null){
						CatMinimo catMinimo = (CatMinimo) findUniqueByProperties(CatMinimo.class, "idMinimo = ? ",mapeoCuentasSciCartera.getIdMapeoCuentasSci());
						return catMinimo.getClaveCiBanco();

					}
				
						if(PersonasConsumoComercial.COMERCIAL.getId().equals(Long.parseLong(cartera)) && EstatusOperacionCartera.VIGENTE.getId().equals(estatus)){
								MapeoCuentasSci mapeo = (MapeoCuentasSci) findUniqueByProperties(MapeoCuentasSci.class, "catCuentasContables.idCuenta = ? and fmatfTCatTiposCartera.idTipoCartera = ? and fmatfTCatEstatusCartera.idEstatusCartera = ? ",idCuenta,Long.parseLong(cartera),estatus);
								CatMinimo catMinimo = (CatMinimo) findUniqueByProperties(CatMinimo.class, "idMinimo = ? ",mapeo.getIdMapeoCuentasSci());
								return catMinimo.getClaveCiBanco();
						}
						if(PersonasConsumoComercial.COMERCIAL.getId().equals(Long.parseLong(cartera)) && EstatusOperacionCartera.VENCIDO.getId().equals(estatus)){
							MapeoCuentasSci mapeo = (MapeoCuentasSci) findUniqueByProperties(MapeoCuentasSci.class, "catCuentasContables.idCuenta = ? and fmatfTCatTiposCartera.idTipoCartera = ? and fmatfTCatEstatusCartera.idEstatusCartera = ? ",idCuenta,Long.parseLong(cartera),estatus);
							CatMinimo catMinimo = (CatMinimo) findUniqueByProperties(CatMinimo.class, "idMinimo = ? ",mapeo.getIdMapeoCuentasSci());
							return catMinimo.getClaveCiBanco();
						}
						if(PersonasConsumoComercial.CONSUMO.getId().equals(Long.parseLong(cartera)) && EstatusOperacionCartera.VIGENTE.getId().equals(estatus)){
							MapeoCuentasSci mapeo = (MapeoCuentasSci) findUniqueByProperties(MapeoCuentasSci.class, "catCuentasContables.idCuenta = ? and fmatfTCatTiposCartera.idTipoCartera = ? and fmatfTCatEstatusCartera.idEstatusCartera = ? ",idCuenta,Long.parseLong(cartera),estatus);
							CatMinimo catMinimo = (CatMinimo) findUniqueByProperties(CatMinimo.class, "idMinimo = ? ",mapeo.getIdMapeoCuentasSci());
							return catMinimo.getClaveCiBanco();
						}
						if(PersonasConsumoComercial.CONSUMO.getId().equals(Long.parseLong(cartera)) && EstatusOperacionCartera.VENCIDO.getId().equals(estatus)){
							MapeoCuentasSci mapeo = (MapeoCuentasSci) findUniqueByProperties(MapeoCuentasSci.class, "catCuentasContables.idCuenta = ? and fmatfTCatTiposCartera.idTipoCartera = ? and fmatfTCatEstatusCartera.idEstatusCartera = ? ",idCuenta,Long.parseLong(cartera),estatus);
							CatMinimo catMinimo = (CatMinimo) findUniqueByProperties(CatMinimo.class, "idMinimo = ? ",mapeo.getIdMapeoCuentasSci());
							return catMinimo.getClaveCiBanco();
						}
						
						return "";
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar obtenerMapeoXcuenta");
		}
	}
	
	/**
	 * determina el formato de importe para layout
	 * @param importeNominal
	 * @param naturaleza
	 * @return
	 * @throws FinanMadridException
	 */
	private String getImporteMonedaBaseOrigen(Double importeNominal, String naturaleza) throws FinanMadridException{
		try {
			return  "+"+Parser.lpad(getImporteFormateadoValor(importeNominal)+"",'0',15);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar getImporteMonedaBaseOrigen");
		}
	}
	
	
	private String getImporteFormateadoValor(Double importeNominal)throws FinanMadridException{
		try {
			double importe=importeNominal;
			DecimalFormat formateo = new DecimalFormat("0.00"); 
			return formateo.format(importe).toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al getImporteFormateadoValor");
		}
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.contables.ProcesosContablesService#mkRegister(finanmadrid.persistencia.ext.pojo.VwLayoutContables)
	 */
	@Override
	public String mkRegister(VwLayoutContables conta) throws FinanMadridException {
		log.debug("Generando registro contable...");
		try {
			// limitado amxn (pesos))			
			StringBuilder contableTxt = new StringBuilder();
			contableTxt.append(Parser.rpad(conta.getIdCuenta().toString(), ' ', 15)); 							// cuenta contable
			contableTxt.append(conta.getPeriodo());                                     						// periodo
			contableTxt.append(conta.getFecha());																// fecha contable
			contableTxt.append(Parser.rpad(Parser.lpad("M", ' ', 3), ' ', 17));									// 
			String smonto = Parser.lpad(((long)(conta.getImporte()*1000)) + "", '0', 18);						
			contableTxt.append(smonto);																			//importe
			contableTxt.append(Parser.rpad(conta.getNaturaleza(), ' ', 2));										//naturaleza
			contableTxt.append(Parser.rpad(conta.getTipoAsiento(), ' ', 10));									// 
			contableTxt.append(Parser.rpad(Parser.lpad(conta.getReferencia().toString(), '0', 11), ' ', 15));	//referencia
			contableTxt.append(mkDescConta(conta,94));															// Comisionista
			contableTxt.append(Parser.rpad(Parser.rpad("MXN",' ',6) + "00000001000000000 "+ smonto,' ',55));
			contableTxt.append(Parser.rpad(conta.getNumeroContrato().trim(), ' ', 15));
			contableTxt.append(Parser.rpad(conta.getCentroCostos(), ' ', 15));                                  //Centro de costos
			contableTxt.append(Parser.rpad(formatAgente(conta.getAgente()), ' ', 15));                          //Agente
			contableTxt.append(mkRFC(conta,115));															    //RFC
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar descripcion contable");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ExtraccionContableService#formatAgente(java.lang.String)
	 */
	@Override
	public String formatAgente(String agente) throws FinanMadridException {
		try {
			String tempAjente = "";
			Long idUsuario = null;
			if (Parser.isCad(agente)) {
				//FIXME:cambiar try/catch por instance of
				try {
					idUsuario = Long.valueOf(agente);
				} catch (Exception e) {
					tempAjente = agente;
				}
				if ("".equals(tempAjente)) {
					if (idUsuario != null) {
						CatUsuarios usuario = (CatUsuarios) findById(idUsuario, CatUsuarios.class);
						if (usuario != null) {
							tempAjente = usuario.getUsuario();
						}
					}
				}
			}
			return tempAjente;
		} catch (Exception e) {
			throw new FinanMadridException("Error al dar formato al Agente");
		}
		
		
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.contables.ProcesosContablesService#mkDescConta(finanmadrid.persistencia.ext.pojo.VwLayoutContables, int)
	 */
	@Override
	public String mkDescConta(VwLayoutContables conta, int length) throws FinanMadridException {
		try {
			String refer = conta.getDescripcion();
			if (Transaccion.PAGO_COMISION.getId().equals(conta.getIdTransaccion())) {
				refer = Decora.getFullName(getComisionista(conta));
			} 
			if (length != 0) {
				if (ProcesosContables.ALTA_DE_CREDITO.getId().equals(conta.getIdProceso())) {
					refer=Parser.rpad((null==conta.getSubidentificador()?"":conta.getSubidentificador().toUpperCase()+"-")+conta.getDescripcion(), ' ', length);;
				}else
					refer = Parser.rpad(refer, ' ', length);
			}
			return refer;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar descripcion contable");
		}
	}
	public String mkDescContaAlta(VwLayoutContables conta, int length) throws FinanMadridException {
		try {
			String refer = conta.getIdProceso().intValue()!=1? conta.getDescripcion():
				conta.getSubidentificador()+""+conta.getDescripcion();
				
			if (Transaccion.PAGO_COMISION.getId().equals(conta.getIdTransaccion())) {
				refer = Decora.getFullName(getComisionista(conta));
			} 
			if (length != 0) {
				refer = Parser.rpad(refer, ' ', length);
			}
			return refer;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar descripcion contable");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.contables.ProcesosContablesService#mkRFC(finanmadrid.persistencia.ext.pojo.VwLayoutContables, int)
	 */
	@Override
	public String mkRFC(VwLayoutContables conta, int length) throws FinanMadridException {
		try {
			String rfc = conta.getProveedores();
			if (Transaccion.PAGO_COMISION.getId().equals(conta.getIdTransaccion())) {
				CatComisionistas comi = getComisionista(conta);
				if (comi != null && Parser.isCad(comi.getComRfc())) {
					rfc = comi.getComRfc();
				}
			}
			rfc = rfc.trim();
			if (length != 0) {
				rfc = Parser.rpad(rfc, ' ', length);
			} 
			return rfc;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar RFC");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ExtraccionContableService#queryLayoutContableMapeo(java.lang.Long[], finanmadrid.beans.procesos.conta.reporte.ContableRptBean, java.lang.Long, boolean, boolean, java.lang.Long)
	 */
	@Override
	public List<SqlConsultaMapeoFallido> queryLayoutContableMapeo(
			Long[] idPropietario, ContableRptBean bean, Long tipoPersona,
			boolean relacionAsientosConSci, boolean datosXcliente,
			Long tipoCartera) throws FinanMadridException {

		try {
			ExtraccionContablesMapeoSqlFilter extraccionContablesMapeoSqlFilter = new ExtraccionContablesMapeoSqlFilter(bean.getLayout().getNumCtoCompleto(), idPropietario, bean.getLayout().getIdPeriodo(), bean.getRinit(), bean.getRend(), bean.getLayout().getIdProceso(),/* bean.getLayout().getIdBanco(), bean.getLayout().getIdTransaccion(), bean.getLayout().getIdTipoCobro(),*/tipoPersona,/* relacionAsientosConSci,datosXcliente,*/tipoCartera);
			List<SqlConsultaMapeoFallido> vwLayoutContables = (List<SqlConsultaMapeoFallido>) filterService.findBySqlFilter(extraccionContablesMapeoSqlFilter);
			for (@SuppressWarnings("unused") SqlConsultaMapeoFallido conta : vwLayoutContables) {
				//conta.setProveedores(""/*mkRFC(conta, 0)*/);
				//conta.setDescripcion(""/*mkDescConta(conta, 0)*/);
			}
			
			return vwLayoutContables;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error consultar informacion contable");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.contables.ProcesosContablesService#queryLayoutContable(finanmadrid.beans.procesos.conta.reporte.ContableRptBean)
	 */
	@Override
	public List<VwLayoutContables> queryLayoutContable(Long[] idPropietario,ContableRptBean bean, Long tipoPersona,boolean relacionAsientosConSci ,boolean datosXcliente, Long tipoCartera)  throws FinanMadridException {
		try {
			
			ExtraccionContablesSqlFilter contablesSqlFilter = new ExtraccionContablesSqlFilter(bean.getLayout().getNumCtoCompleto(), idPropietario, bean.getLayout().getIdPeriodo(), bean.getRinit(), bean.getRend(), bean.getLayout().getIdProceso(), bean.getLayout().getIdBanco(), bean.getLayout().getIdTransaccion(), bean.getLayout().getIdTipoCobro(),tipoPersona, relacionAsientosConSci,datosXcliente,tipoCartera);
			List<VwLayoutContables> vwLayoutContables = (List<VwLayoutContables>) filterService.findBySqlFilter(contablesSqlFilter);
			for (VwLayoutContables conta : vwLayoutContables) {
				conta.setProveedores(mkRFC(conta, 0));
				conta.setDescripcion(mkDescConta(conta, 0));
			}
			
			return vwLayoutContables;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error consultar informacion contable");
		}
	}
//	public List<SqlLayoutContablesSci> queryLayoutContableXTrans(Long[] idPropietario,ContableRptBean bean, Long tipoPersona,boolean relacionAsientosConSci ,boolean datosXcliente, Long tipoCartera)  throws FinanMadridException {
//		try {
//			
//			ExtraccionContablesSqlFilter contablesSqlFilter = new ExtraccionContablesSqlFilter(bean.getLayout().getNumCtoCompleto(), idPropietario, bean.getLayout().getIdPeriodo(), bean.getRinit(), bean.getRend(), bean.getLayout().getIdProceso(), bean.getLayout().getIdBanco(), bean.getLayout().getIdTransaccion(), bean.getLayout().getIdTipoCobro(),tipoPersona, relacionAsientosConSci,datosXcliente,tipoCartera);
//			List<SqlLayoutContablesSci> vwLayoutContables = (List<SqlLayoutContablesSci>) filterService.findBySqlFilter(contablesSqlFilter);
//			
//			
//			return vwLayoutContables;
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("Error consultar informacion contable");
//		}
//	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.contables.ProcesosContablesService#queryLayoutContable(finanmadrid.beans.procesos.conta.reporte.ContableRptBean)
	 */
	@Override
	public List<VwLayoutContables> queryLayoutContableTXT(Long[] idPropietario,ContableRptBean bean, Long tipoPersona, Long tipoCartera)  throws FinanMadridException {
		try {
			
			ExtraccionContablesTxtSqlFilter contablesSqlFilter = new ExtraccionContablesTxtSqlFilter(bean.getLayout().getNumCtoCompleto(), idPropietario, bean.getLayout().getIdPeriodo(), bean.getRinit(), bean.getRend(), bean.getLayout().getIdProceso(), bean.getLayout().getIdBanco(), bean.getLayout().getIdTransaccion(), bean.getLayout().getIdTipoCobro(),tipoPersona,tipoCartera);
			List<VwLayoutContables> vwLayoutContables = (List<VwLayoutContables>) filterService.findBySqlFilter(contablesSqlFilter);
			
			return vwLayoutContables;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error consultar informacion contable");
		}
	}
	
	/**
	 * Regresa un comisionista 
	 * 
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	private CatComisionistas getComisionista(VwLayoutContables conta) throws FinanMadridException { 
		try {
			AsientosContables cble = (AsientosContables) findById(conta.getIdContable(),AsientosContables.class);
			CatComisionistas comisionistas = null; 
			
			if (cble != null && cble.getReferencia() != null) {
				PagoComisiones pc = (PagoComisiones) findById(cble.getReferencia(),PagoComisiones.class);
				if (pc != null && pc.getRelComisionistaOperaciones() != null && pc.getRelComisionistaOperaciones().getId() != null) {
					comisionistas = pc.getRelComisionistaOperaciones().getId().getCatComisionistas();
				}
			}
			return comisionistas;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener comisionista");
		}
	}

	
	@Override
	public String cargarArchivoSCIPrueba(VwLayoutContables conta, Long idPeriodoPoliza, Long consecutivoRenglon
				, String fechaPeriodoContable) throws FinanMadridException {
		log.debug("Generando registro contable para SCI...");
		try {
				System.out.println(conta.getNumeroContrato());
				StringBuilder registro = new StringBuilder();
				registro.append(SiafaConstantes.EMPRESA);
				registro.append(SiafaConstantes.APLICACION);
				registro.append(SiafaConstantes.TIPO_POLIZA);
				
				registro.append(fechaPeriodoContable);
				registro.append(obtenerFechaContableXultimoDia(conta.getFechaCreacion(), fechaPeriodoContable));
				
				if(idPeriodoPoliza != null){
					registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
				}else{
					registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
				}
				registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));

				Long idTipoCartera = null;
				if (StringUtils.isNotBlank(conta.getTipoAsiento())) {
					idTipoCartera = Long.valueOf(conta.getTipoAsiento());
				}
				
				registro.append(Parser.rpad(obtenerMapeoXcuenta2(conta.getIdCuenta(),idTipoCartera,conta.getIdTipoCobro()), ' ', 33));
				
				registro.append(SiafaConstantes.SUCURSAL);
				registro.append(Parser.rpad(conta.getReferencia().toString(), ' ', 20));
				registro.append(mkDescConta(conta,40));
				registro.append(Parser.rpad(conta.getNaturaleza(), ' ', 2));
				registro.append(getImporteMonedaBaseOrigen(conta.getImporte(),conta.getNaturaleza()));
				registro.append(SiafaConstantes.DECIMAL);
				registro.append(getImporteMonedaBaseOrigen(conta.getImporte(),conta.getNaturaleza()));
				registro.append(SiafaConstantes.DIVISA);
				registro.append(Parser.rpad(conta.getNumeroContrato(),' ',20));
				return registro.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar cargarArchivoSCI");
		}
		
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ExtraccionContableService#cargarArchivoSCIPruebaMapeado(finanmadrid.persistencia.pojo.SqlConsultaMapeoFallido, java.lang.Long, java.lang.Long, java.lang.String)
	 */
	@Override
	public String cargarArchivoSCIPruebaMapeado(SqlConsultaMapeoFallido conta, Long idPeriodoPoliza, Long consecutivoRenglon
				, String fechaPeriodoContable, Long conteoTreceElementos) throws FinanMadridException {
		log.debug("Generando registro contable para SCI...");
		try {
				String naturaleza = "";
				StringBuilder registro = new StringBuilder();

				if(ConceptosFallidosTxtSci.CAPITAL.getId().equals(conteoTreceElementos)){
						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
						registro.append(Parser.rpad(conta.getCapitalClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getCapital())> 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getCapital());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
						
						if(Parser.round2(conta.getCapital()) == 0.0) {
							return null;
						}
						
				}else if(ConceptosFallidosTxtSci.INTERES.getId().equals(conteoTreceElementos)){
						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
					
						registro.append(Parser.rpad(conta.getInteresClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getInteres()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getInteres());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
						
						if(Parser.round2(conta.getInteres()) == 0.0) {
							return null;
						}
					
				}else if(ConceptosFallidosTxtSci.IVA.getId().equals(conteoTreceElementos)){
						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
					
						registro.append(Parser.rpad(conta.getIvaClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getIva()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getIva());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
						
						if(Parser.round2(conta.getIva()) == 0.0) {
							return null;
						}
					
				}else if(ConceptosFallidosTxtSci.EPRC_PROVISION.getId().equals(conteoTreceElementos)){
						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
						registro.append(Parser.rpad(conta.getEprcProvisionClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						naturaleza = "CA";
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getEprcProvision());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
						
						if(Parser.round2(conta.getEprcProvision()) == 0.0) {
							return null;
						}
					
				}else if(ConceptosFallidosTxtSci.OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES.getId().equals(conteoTreceElementos)){
						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
					
						registro.append(Parser.rpad(conta.getOtrosGastosDeTrabajoNoDeduciblesClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getOtrosGastosDeTrabajoNoDeducibles()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getOtrosGastosDeTrabajoNoDeducibles());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
						
						if(Parser.round2(conta.getOtrosGastosDeTrabajoNoDeducibles()) == 0.0) {
							return null;
						}
					
				}else if(ConceptosFallidosTxtSci.COMISION_POR_APERTURA.getId().equals(conteoTreceElementos)){
						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
						
					
						registro.append(Parser.rpad(conta.getComisionPorAperturaClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getComisionPorApertura()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getComisionPorApertura());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
						
						if(Parser.round2(conta.getComisionPorApertura()) == 0.0) {
							return null;
						}
					
				}else if(ConceptosFallidosTxtSci.IVA_POR_APERTURA.getId().equals(conteoTreceElementos)){
						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
						registro.append(Parser.rpad(conta.getIvaPorAperturaClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getIvaPorApertura()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getIvaPorApertura());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
						
						if(Parser.round2(conta.getIvaPorApertura()) == 0.0) {
							return null;
						}
					
				}else if(ConceptosFallidosTxtSci.ACREEDORES_COMISION_POR_APERTURA.getId().equals(conteoTreceElementos)){
						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
						registro.append(Parser.rpad(conta.getAcreedoresComisionPorAperturaClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						naturaleza = "CA";
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getAcreedoresComisionPorApertura());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
						
						if(Parser.round2(conta.getAcreedoresComisionPorApertura()) == 0.0) {
							return null;
						}
					
				}else if(ConceptosFallidosTxtSci.ACREEDORES_IVA_COMISION_POR_APERTURA.getId().equals(conteoTreceElementos)){
						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
					
						registro.append(Parser.rpad(conta.getAcreedoresIvaComisionPorAperturaClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						naturaleza = "CA";
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getAcreedoresIvaComisionPorApertura());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
						
						if(Parser.round2(conta.getAcreedoresIvaComisionPorApertura()) == 0.0) {
							return null;
						}
					
				}else if(ConceptosFallidosTxtSci.PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO.getId().equals(conteoTreceElementos)){
						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
						
						registro.append(Parser.rpad(conta.getPasoAcarteraDeCreditoConRiesgoDeCreditoClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getPasoAcarteraDeCreditoConRiesgoDeCredito()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getPasoAcarteraDeCreditoConRiesgoDeCredito());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
						
						if(Parser.round2(conta.getPasoAcarteraDeCreditoConRiesgoDeCredito()) == 0.0) {
							return null;
						}
					
				}else if(ConceptosFallidosTxtSci.PASO_A_EPRC_PROVISION.getId().equals(conteoTreceElementos)){
						registro.append(SiafaConstantes.EMPRESA);
						registro.append(SiafaConstantes.APLICACION);
						registro.append(SiafaConstantes.TIPO_POLIZA);
						
						registro.append(fechaPeriodoContable);
						registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
						
						if(idPeriodoPoliza != null){
							registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
						}else{
							registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
						}
						registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
						registro.append(Parser.rpad(conta.getPasoAeprcProvisionClabe(), ' ', 33));
						registro.append(SiafaConstantes.SUCURSAL);
						registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(conceptoEnLugarTrannsaccion);
						if(Parser.round2(conta.getPasoAcarteraDeCreditoConRiesgoDeCredito()) > 0.00){
							naturaleza = "CA";
						}else{
							naturaleza = "AB";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 2));
						Double monto = 0.0;
						monto = Parser.round2(conta.getPasoAeprcProvision());
						monto = Math.abs(monto);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						registro.append(SiafaConstantes.DECIMAL);
						registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
						
						registro.append(SiafaConstantes.DIVISA);
						registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
						
						if(Parser.round2(conta.getPasoAeprcProvision()) == 0.0) {
							return null;
						}
					
				}else if(ConceptosFallidosTxtSci.CREDITO_INCOBRABLE_A.getId().equals(conteoTreceElementos)){
					registro.append(SiafaConstantes.EMPRESA);
					registro.append(SiafaConstantes.APLICACION);
					registro.append(SiafaConstantes.TIPO_POLIZA);
					
					registro.append(fechaPeriodoContable);
					registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
					
					if(idPeriodoPoliza != null){
						registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
					}else{
						registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
					}
					registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
					
					registro.append(Parser.rpad((conta.getClaveCiBancoCreditoIncobrableA()==null?"":conta.getClaveCiBancoCreditoIncobrableA()), ' ', 33));
					registro.append(SiafaConstantes.SUCURSAL);
					registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
					String conceptoEnLugarTrannsaccion = "";
					conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
					registro.append(conceptoEnLugarTrannsaccion);
					
					if("TRASPASO DE ETAPA 2 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ETAPA 3 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion)) {
							naturaleza = "CA";
					}else if("TRASPASO DE ELIMINACION A QUITA         ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ELIMINACION A CASTIGO       ".equals(conceptoEnLugarTrannsaccion)) {
							naturaleza = "AB";
					}
			
					registro.append(Parser.rpad(naturaleza, ' ', 2));
					Double monto = 0.0;
					monto = Parser.round2(conta.getSumaCapitalInteresA());
					monto = Math.abs(monto);
					registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
					registro.append(SiafaConstantes.DECIMAL);
					registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
					
					registro.append(SiafaConstantes.DIVISA);
					registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
					
					if(Parser.round2(conta.getSumaCapitalInteresA()) == 0.0) {
						return null;
					}
				
			}else if(ConceptosFallidosTxtSci.CREDITO_INCOBRABLE_B.getId().equals(conteoTreceElementos)){
				registro.append(SiafaConstantes.EMPRESA);
				registro.append(SiafaConstantes.APLICACION);
				registro.append(SiafaConstantes.TIPO_POLIZA);
				
				registro.append(fechaPeriodoContable);
				registro.append(obtenerFechaContableXultimoDia(conta.getFecha(), fechaPeriodoContable));
				
				if(idPeriodoPoliza != null){
					registro.append(Parser.lpad(String.valueOf(idPeriodoPoliza), '0', 6));
				}else{
					registro.append(Parser.lpad(String.valueOf(0L), '0', 6));
				}
				registro.append(Parser.lpad(String.valueOf(consecutivoRenglon), '0', 6));
				
				registro.append(Parser.rpad((conta.getClaveCiBancoCreditoIncobrableB()==null?"":conta.getClaveCiBancoCreditoIncobrableB()), ' ', 33));
				registro.append(SiafaConstantes.SUCURSAL);
				registro.append(Parser.rpad(/*conta.getReferencia().toString()*/conta.getReferenciaUnica(), ' ', 20));
				String conceptoEnLugarTrannsaccion = "";
				conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
				registro.append(conceptoEnLugarTrannsaccion);
				
				if("TRASPASO DE ETAPA 2 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ETAPA 3 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion)) {
						naturaleza = "AB";
				}else if("TRASPASO DE ELIMINACION A QUITA         ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ELIMINACION A CASTIGO       ".equals(conceptoEnLugarTrannsaccion)) {
						naturaleza = "CA";
				}
		
				registro.append(Parser.rpad(naturaleza, ' ', 2));
				Double monto = 0.0;
				monto = Parser.round2(conta.getSumaCapitalInteresB());
				monto = Math.abs(monto);
				registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
				registro.append(SiafaConstantes.DECIMAL);
				registro.append(getImporteMonedaBaseOrigen(monto,naturaleza));
				
				registro.append(SiafaConstantes.DIVISA);
				registro.append(Parser.rpad(/*conta.getNumeroContrato()*/conta.getNumeroContrato(),' ',20));
				
				if(Parser.round2(conta.getSumaCapitalInteresB()) == 0.0) {
					return null;
				}
			
		}
				return registro.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar cargarArchivoSCIPruebaMapeado");
		}
		
	}

	
	
	/*
	 * 
	 */
	@Override
	public String cargarArchivoSCIPruebaMapeadoParaCsv(SqlConsultaMapeoFallido conta, Long idPeriodoPoliza, Long consecutivoRenglon
				, String fechaPeriodoContable, Long conteoTreceElementos) throws FinanMadridException {
		log.debug("Generando registro contable para SCI...");
		try {
				String naturaleza = "";
				StringBuilder registro = new StringBuilder();
				
				if(ConceptosFallidosTxtSci.CAPITAL.getId().equals(conteoTreceElementos)){
						
						registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getCapitalClabe(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(ConceptosFallidosTxtSci.CAPITAL.getDescripcion(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getCapital().toString(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						if(Parser.round2(conta.getCapital())> 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));
						
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
						
						
				}else if(ConceptosFallidosTxtSci.INTERES.getId().equals(conteoTreceElementos)){
					
						registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getInteresClabe(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(ConceptosFallidosTxtSci.INTERES.getDescripcion(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getInteres().toString(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						if(Parser.round2(conta.getInteres())> 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));
						
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
					
					
				}else if(ConceptosFallidosTxtSci.IVA.getId().equals(conteoTreceElementos)){
					
						registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getIvaClabe(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(ConceptosFallidosTxtSci.IVA.getDescripcion(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getIva().toString(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						if(Parser.round2(conta.getIva())> 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));

						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
					
					
				}else if(ConceptosFallidosTxtSci.EPRC_PROVISION.getId().equals(conteoTreceElementos)){
						
						registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getEprcProvisionClabe(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(ConceptosFallidosTxtSci.EPRC_PROVISION.getDescripcion(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getEprcProvision().toString(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						if(Parser.round2(conta.getEprcProvision())> 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));

						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
						
					
				}else if(ConceptosFallidosTxtSci.OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES.getId().equals(conteoTreceElementos)){
					
						registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getOtrosGastosDeTrabajoNoDeduciblesClabe(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(ConceptosFallidosTxtSci.OTROS_GASTOS_DE_TRABAJO_NO_DEDUCIBLES.getDescripcion(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getOtrosGastosDeTrabajoNoDeducibles().toString(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						if(Parser.round2(conta.getOtrosGastosDeTrabajoNoDeducibles()) > 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));

						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
					
					
				}else if(ConceptosFallidosTxtSci.COMISION_POR_APERTURA.getId().equals(conteoTreceElementos)){
					
						registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getComisionPorAperturaClabe(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(ConceptosFallidosTxtSci.COMISION_POR_APERTURA.getDescripcion(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getComisionPorApertura().toString(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						if(Parser.round2(conta.getComisionPorApertura())> 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));

						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
					
					
					
				}else if(ConceptosFallidosTxtSci.IVA_POR_APERTURA.getId().equals(conteoTreceElementos)){
					
						registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getIvaPorAperturaClabe(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(ConceptosFallidosTxtSci.IVA_POR_APERTURA.getDescripcion(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getIvaPorApertura().toString(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						if(Parser.round2(conta.getIvaPorApertura())> 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));

						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
						
					
				}else if(ConceptosFallidosTxtSci.ACREEDORES_COMISION_POR_APERTURA.getId().equals(conteoTreceElementos)){
					
					
						registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getAcreedoresComisionPorAperturaClabe(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(ConceptosFallidosTxtSci.ACREEDORES_COMISION_POR_APERTURA.getDescripcion(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getAcreedoresComisionPorApertura().toString(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						if(Parser.round2(conta.getAcreedoresComisionPorApertura())> 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));

						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
						
						
				}else if(ConceptosFallidosTxtSci.ACREEDORES_IVA_COMISION_POR_APERTURA.getId().equals(conteoTreceElementos)){
					
					
						registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getAcreedoresIvaComisionPorAperturaClabe(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(ConceptosFallidosTxtSci.ACREEDORES_IVA_COMISION_POR_APERTURA.getDescripcion(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(conta.getAcreedoresIvaComisionPorApertura().toString(), ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						if(Parser.round2(conta.getAcreedoresIvaComisionPorApertura())> 0.00){
							naturaleza = "AB";
						}else{
							naturaleza = "CA";
						}
						registro.append(Parser.rpad(naturaleza, ' ', 30));
						registro.append(Parser.rpad(",", ' ', 2));
						String conceptoEnLugarTrannsaccion = "";
						conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
						registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));

						registro.append(Parser.rpad(",", ' ', 2));
						registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
					
					
				}else if(ConceptosFallidosTxtSci.PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO.getId().equals(conteoTreceElementos)){
						
					
					registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conta.getPasoAcarteraDeCreditoConRiesgoDeCreditoClabe(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(ConceptosFallidosTxtSci.PASO_A_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO.getDescripcion(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conta.getPasoAcarteraDeCreditoConRiesgoDeCredito().toString(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					if(Parser.round2(conta.getPasoAcarteraDeCreditoConRiesgoDeCredito())> 0.00){
						naturaleza = "AB";
					}else{
						naturaleza = "CA";
					}
					registro.append(Parser.rpad(naturaleza, ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					String conceptoEnLugarTrannsaccion = "";
					conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
					registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));

					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
					
					
					
				}else if(ConceptosFallidosTxtSci.PASO_A_EPRC_PROVISION.getId().equals(conteoTreceElementos)){
					
					
					
					registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conta.getPasoAeprcProvisionClabe(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(ConceptosFallidosTxtSci.PASO_A_EPRC_PROVISION.getDescripcion(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conta.getPasoAeprcProvision().toString(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					if(Parser.round2(conta.getPasoAeprcProvision())> 0.00){
						naturaleza = "AB";
					}else{
						naturaleza = "CA";
					}
					registro.append(Parser.rpad(naturaleza, ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					String conceptoEnLugarTrannsaccion = "";
					conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
					registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));

					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
					
					
					
				}else if(ConceptosFallidosTxtSci.CREDITO_INCOBRABLE_A.getId().equals(conteoTreceElementos)){
					
					
					
					registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					
					if(conta.getClaveCiBancoCreditoIncobrableA() != null) {
						registro.append(Parser.rpad(conta.getClaveCiBancoCreditoIncobrableA(), ' ', 30));
						
					}else {
						registro.append(Parser.rpad("", ' ', 30));
					}
					
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(ConceptosFallidosTxtSci.CREDITO_INCOBRABLE_A.getDescripcion(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conta.getSumaCapitalInteresA().toString(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					
					String conceptoEnLugarTrannsaccion = "";
					conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());

					if("TRASPASO DE ETAPA 2 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ETAPA 3 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion)) {
						naturaleza = "CA";
					}else if("TRASPASO DE ELIMINACION A QUITA         ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ELIMINACION A CASTIGO       ".equals(conceptoEnLugarTrannsaccion)) {
							naturaleza = "AB";
					}

					registro.append(Parser.rpad(naturaleza, ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));

					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
					
					
					
				}else if(ConceptosFallidosTxtSci.CREDITO_INCOBRABLE_B.getId().equals(conteoTreceElementos)){
					
					
					
					registro.append(Parser.rpad(conta.getPeriodo(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(Parser.shDate(conta.getFecha()), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conta.getNumeroContrato(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					if(conta.getClaveCiBancoCreditoIncobrableB() != null) {
						registro.append(Parser.rpad(conta.getClaveCiBancoCreditoIncobrableB(), ' ', 30));
					}else {
						registro.append(Parser.rpad("", ' ', 30));
					}
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(ConceptosFallidosTxtSci.CREDITO_INCOBRABLE_B.getDescripcion(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conta.getSumaCapitalInteresB().toString(), ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					
					String conceptoEnLugarTrannsaccion = "";
					conceptoEnLugarTrannsaccion = obtenerDescripcionEtapaProceso(conta.getIdSubEstatusAnterior(), conta.getIdSubEstatusActual());
					
					if("TRASPASO DE ETAPA 2 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ETAPA 3 A ELIMINACION       ".equals(conceptoEnLugarTrannsaccion)) {
						naturaleza = "AB";
					}else if("TRASPASO DE ELIMINACION A QUITA         ".equals(conceptoEnLugarTrannsaccion) || "TRASPASO DE ELIMINACION A CASTIGO       ".equals(conceptoEnLugarTrannsaccion)) {
							naturaleza = "CA";
					}
					
					registro.append(Parser.rpad(naturaleza, ' ', 30));
					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(conceptoEnLugarTrannsaccion, ' ', 30));

					registro.append(Parser.rpad(",", ' ', 2));
					registro.append(Parser.rpad(Parser.shDate(new Date()), ' ', 30));
					
					
					
				}
				
				return registro.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar cargarArchivoSCIPruebaMapeado");
		}
		
	}
	
	
	public void guardarBitacoraSci(Long idBitacoraSci)throws FinanMadridException{
		try {
			FmatfTSCI fmatfTSCI = (FmatfTSCI) findUniqueByProperties(FmatfTSCI.class, "idBitacotaSci = ? ",idBitacoraSci);

			if(fmatfTSCI != null) {
				if("S".equals(fmatfTSCI.getEstatusGenerar()) ) {
					fmatfTSCI.setEstatusGenerar("N");
					guardar(fmatfTSCI);
				}else if("N".equals(fmatfTSCI.getEstatusGenerar()) ) {
					fmatfTSCI.setEstatusGenerar("S");
					guardar(fmatfTSCI);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error guardarBitacoraSci");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}





}