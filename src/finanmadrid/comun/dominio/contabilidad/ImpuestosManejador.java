/**
 * 
 */
package finanmadrid.comun.dominio.contabilidad;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import finanmadrid.beans.comision.PagoComisionImportesBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoComisionista;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.operaciones.IvaHqlFilter;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.CatIva;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatfTCatCalculoAsimilados;
import finanmadrid.persistencia.pojo.FmatftBitacoraIva;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FechaUtil;

/**
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class ImpuestosManejador extends SiafaManejador implements ImpuestosService {

	private FilterService filterService;
	
	/**
	 * 
	 * @param comisionista
	 * @param pago
	 * @return
	 * @throws FinanMadridException
	 */
	
	public PagoComisionImportesBean calcularImpuestosComisionista(final Long idOper,final Date fecha,final CatComisionistas comisionista, final Double pago) throws FinanMadridException{
		try {
			PagoComisionImportesBean pagoComision = null;;
			if (comisionista != null){
//				if (TipoPersona.FISICA.getId().equals(comisionista.getCatPersonas().getTipoPersona())){
					switch(TipoComisionista.getById(comisionista.getFmatfTCatTipoComisionista().getIdTipoComisionista())){
						case COMISIONISTA: 
							if (TipoPersona.FISICA.getId().equals(comisionista.getCatPersonas().getTipoPersona())){
								pagoComision = calcularImpuestosComisionistaExterno(idOper,pago,fecha);break;
							}else {
								pagoComision = calcularImpuestosComisionistaMoral(idOper,pago,fecha);break;
							}
						case HONORARIOS: 			pagoComision = calcularImpuestosComisionistaHonorarios(idOper,pago,fecha); break;//igual que simplificado en isr retenido
						case ASIMILADOS:	 		pagoComision = calcularImpuestosAsimilados(idOper, Parser.redondear(pago), fecha); break;
						case R_SIMPLIFICADO:
							if (TipoPersona.FISICA.getId().equals(comisionista.getCatPersonas().getTipoPersona())){
								pagoComision = calcularImpuestosComisionistaRSimplifiado(idOper, Parser.redondear(pago), fecha); break;
							}else {
								pagoComision = calcularImpuestosComisionistaMoral(idOper,pago,fecha);break;
							}
						case PERSONA_MORAL_PMI:
							if (TipoPersona.MORAL.getId().equals(comisionista.getCatPersonas().getTipoPersona())){
								pagoComision = calcularImpuestosComisionistaMoral(idOper,pago,fecha);break;
							}
						case PERSONA_FISICA_PFI:	
							if (TipoPersona.FISICA.getId().equals(comisionista.getCatPersonas().getTipoPersona())){
								pagoComision = calcularImpuestosComisionistaExterno(idOper,pago,fecha);break;
							}
						//no hay pago de comision  en CO y RH
						case COSTOS_ORIGINACION_CO: pagoComision = null;//calcularImpuestosCO(idOper,pago,fecha, comisionista.getCatPersonas().getTipoPersona().intValue());break;
						case COSTOS_OPERACION_RH:	pagoComision =null;// calcularImpuestosComisionistaExterno(idOper,pago,fecha);break;
						
						case R_SIMPLIFICADO_INCENTIVO://aplica igual para fisicos que morales
							if (TipoPersona.FISICA.getId().equals(comisionista.getCatPersonas().getTipoPersona())){
								pagoComision = calcularImpuestosComisionistaRSimplifiado(idOper, Parser.redondear(pago), fecha); break;	
							}else {
								pagoComision = calcularImpuestosComisionistaMoral(idOper,pago,fecha);break;
							}
							
						case ASIMILADO_INCENTIVO:
							pagoComision = calcularImpuestosAsimilados(idOper, Parser.redondear(pago), fecha); break;
					}
//				}
//				} else if (TipoPersona.MORAL.getId().equals(comisionista.getCatPersonas().getTipoPersona())){
//					pagoComision = calcularImpuestosComisionistaMoral(idOper,pago,fecha);
//				}
			}
			return pagoComision;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
		
	}
	
	private PagoComisionImportesBean calcularImpuestosComisionistaHonorarios(final Long idOper,final Double pago,final Date fechaPago) throws FinanMadridException{
		try {
			PagoComisionImportesBean pagoComision = new PagoComisionImportesBean();
			pagoComision.setIdOper(idOper);
			pagoComision.setImportePercibido(pago);
			pagoComision.setIvaAcreditable(calcularIvaAcreditable(idOper, pago, fechaPago));
			pagoComision.setIsrRetenido(calcularIsrRetenido(pago));
			pagoComision.setIvaRetenido(calcularIvaRetenido(idOper,pago,fechaPago));
			pagoComision.setImporte(pago + pagoComision.getIvaAcreditable() - pagoComision.getIvaRetenido() - pagoComision.getIsrRetenido());
			return pagoComision;	
		}	 catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el los impuestos del comisionista");
		}
	}
	
	private PagoComisionImportesBean calcularImpuestosComisionistaExterno(final Long idOper,final Double pago,final Date fechaPago) throws FinanMadridException{
		try {
			PagoComisionImportesBean pagoComision = new PagoComisionImportesBean();
			pagoComision.setIdOper(idOper);
			pagoComision.setImportePercibido(pago);
			pagoComision.setIvaAcreditable(calcularIvaAcreditable(idOper, pago, fechaPago));
			pagoComision.setIvaRetenido(calcularIvaRetenido(idOper,pago,fechaPago));
			pagoComision.setImporte(pago + pagoComision.getIvaAcreditable() - pagoComision.getIvaRetenido());
			return pagoComision;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el los impuestos del comisionista");
		}
	}
	
	
	private PagoComisionImportesBean calcularImpuestosAsimilados(final Long idOper,final Double pago,final Date fechaPago) throws FinanMadridException{
		try {
			Double pagoLimiteInferior = 0.0;
			Double cuotaFija =0.0;
			Double porcentaje = 0.0;
			List<FmatfTCatCalculoAsimilados> lista = (List<FmatfTCatCalculoAsimilados>) findByProperties(FmatfTCatCalculoAsimilados.class, "idCalculoAsimilados != ? order by idCalculoAsimilados asc  ",0L);
			for (FmatfTCatCalculoAsimilados element : lista) {
				if(element.getLimiteInferior() <= pago){
					if(element.getLimiteSuperior() >= pago){
						pagoLimiteInferior = element.getLimiteInferior();
						porcentaje = element.getPorcentaje();
						cuotaFija = element.getCuotaFija();
					}
				}
			}
			
			Double diferencia =  pago - pagoLimiteInferior;
			Double impuestoMarginal =  diferencia * (porcentaje/100);
			Double impuestoPrevio =  cuotaFija + impuestoMarginal;
			
			Double persepcionEfectiva = pago - impuestoPrevio;
			
			PagoComisionImportesBean pagoComision = new PagoComisionImportesBean();
			pagoComision.setIdOper(idOper);
			
			pagoComision.setImportePercibido(pago);
			pagoComision.setImporte(persepcionEfectiva);
			pagoComision.setIsrAsimilado(impuestoPrevio);
			pagoComision.setIvaAcreditable(null);
			pagoComision.setIvaRetenido(null);
			
			return pagoComision;
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el los impuestos del comisionista");
		}
	}
	
	private PagoComisionImportesBean calcularImpuestosComisionistaMoral(final Long idOper, final Double pago,final Date fechaPago) throws FinanMadridException {
		try {
			PagoComisionImportesBean pagoComision = new PagoComisionImportesBean();
			pagoComision.setIdOper(idOper);
			pagoComision.setImportePercibido(pago);
			pagoComision.setIvaAcreditable(calcularIvaAcreditable(idOper, pago, fechaPago));
			pagoComision.setImporte(pago + pagoComision.getIvaAcreditable());
			return pagoComision;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el los impuestos del comisionista");
		}
	}
	private PagoComisionImportesBean calcularImpuestosComisionistaRSimplifiado(final Long idOper,final Double pago,final Date fechaPago) throws FinanMadridException{
		try {
			PagoComisionImportesBean pagoComision = new PagoComisionImportesBean();
			pagoComision.setIdOper(idOper);
			pagoComision.setImportePercibido(pago);
			pagoComision.setIvaAcreditable(calcularIvaAcreditable(idOper, pago, fechaPago));
//			pagoComision.setIsrRetenido(calcularIsrRetenidoRSimplificado(pago));
			pagoComision.setIsrRetenidoConfianza(calcularIsrRetenidoRSimplificado(pago));
			pagoComision.setIvaRetenido(calcularIvaRetenido(idOper,pago,fechaPago));
			pagoComision.setImporte(pago + pagoComision.getIvaAcreditable() - pagoComision.getIvaRetenido() - pagoComision.getIsrRetenidoConfianza());
			return pagoComision;	
		}	 catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el los impuestos del comisionista");
		}
	}
	
	private PagoComisionImportesBean calcularImpuestosCO(final Long idOper,final Double pago,final Date fechaPago, int tipoPersona) throws FinanMadridException{
		try {
			PagoComisionImportesBean pagoComision = new PagoComisionImportesBean();
			pagoComision.setIdOper(idOper);
			pagoComision.setImportePercibido(pago);
			if(tipoPersona ==1) {
				pagoComision.setImportePercibidoCOFis(pago);
			}else {
				pagoComision.setImportePercibidoCOMor(pago);
			}
			return pagoComision;	
		}	 catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el los impuestos del comisionista");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.contabilidad.ImpuestosService#calcularIsrRetenido(java.lang.Double)
	 */
	@Override
	public Double calcularIsrRetenido(final Double monto) throws FinanMadridException {	
		try {
			return monto * 0.10;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el isr retenido");
		}
	}
	
	@Override
	public Double calcularIsrRetenidoRSimplificado(final Double monto) throws FinanMadridException {	
		try {
			return monto * 0.0125;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el isr retenido");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.contabilidad.ImpuestosService#calcularIvaAcreditable(java.lang.Long, java.lang.Double, java.util.Date)
	 */
	@Override
	public Double calcularIvaAcreditable(final Long idOper,final Double monto,final Date fechaPago )  throws FinanMadridException  {
		try {
			return Parser.round(monto*obtenerIvaAcreditable( idOper, fechaPago));
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el isr retenido");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.contabilidad.ImpuestosService#calcularIvaRetenido(java.lang.Long, java.lang.Double, java.util.Date)
	 */
	@Override
	public Double calcularIvaRetenido(final Long idOper,final Double monto,final Date fechaPago ) throws FinanMadridException  {
		try {
			return Parser.round(monto*obtenerIvaAcreditable( idOper, fechaPago) * 2 / 3);		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el iva retenido");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.contabilidad.ImpuestosService#calcularIvaRetenido(java.lang.Long, java.lang.Double, java.util.Date)
	 */
	@Override
	public Double calcularIvaRetenidoRSimplificado(final Long idOper,final Double monto,final Date fechaPago ) throws FinanMadridException  {
		try {
			return Parser.round(monto* 0.106666);		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al calcular el iva retenido");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.contabilidad.ImpuestosService#obtenerIvaAcreditable(java.lang.Long, java.util.Date)
	 */
	@Override
	public  double obtenerIvaAcreditable(final Long idOper, final Date fechaPago)  throws FinanMadridException  {
		try {
			double iva = SiafaConstantes.IVA_VIGENTE;
		
			List<FmatftBitacoraIva> bitacora = (List<FmatftBitacoraIva>) findByProperty("operaciones.idOper", idOper, FmatftBitacoraIva.class);
			
			if(!bitacora.isEmpty()){
				FmatftBitacoraIva bitIva = (FmatftBitacoraIva) findUniqueByProperties(FmatftBitacoraIva.class, "operaciones.idOper = ? AND " + "sysdate BETWEEN fechaInicio AND fechaFin", idOper);
				if(Double.valueOf(0.0).equals(bitIva.getCatIva().getValor())) {	
					iva = bitIva.getCatIva().getValor();
				} else {
					iva = SiafaConstantes.IVA_VIGENTE;
				}
			}
			return getIva(iva, fechaPago);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al calcular el iva retenido");
		}
	}
	
	/**
	 * Calcula el iva 
	 * 
	 * @param iva
	 * @param at
	 * @return
	 */
	@Override
	public  double getIva(double iva, Date fechaPago) throws FinanMadridException {
		try {
			Calendar cat = Calendar.getInstance();
			Calendar civa = Calendar.getInstance();
			CatParametros param = (CatParametros) findUniqueByProperty("descripcion", "FECHA_NEW_IVA", CatParametros.class);		
			if(fechaPago != null){
				cat.setTime(fechaPago);
			}
			if(param != null){
				civa.setTime(Parser.mkDate(param.getValor()));
			}
			//TODO: Validar factor IVA
			if(cat.before(civa) && (iva == .11 || iva == .16)){	
				return iva -.01;
			}
			if(!cat.before(civa) && (iva == .10 || iva == .15)){
				return iva +.01;
			}
			return iva;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener iva");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.contabilidad.ImpuestosService#calcularIvaRetenido(java.lang.Double)
	 */
	@Override
	public Double calcularIvaRetenido(final Double monto) throws FinanMadridException {	
		try {
			CatIva iva = (CatIva) findById(3, CatIva.class);
			return monto * iva.getValor();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.contabilidad.ImpuestosService#calcularImpuestosAsimiladosSinIdOper(java.lang.Double, java.util.Date)
	 */
//	@SuppressWarnings("unchecked")
//	public PagoComisionImportesBean calcularImpuestosAsimiladosSinIdOper(Double pago, Date fechaPago) throws FinanMadridException{
//		try {
//			Double pagoLimiteInferior = 0.0;
//			Double cuotaFija =0.0;
//			Double porcentaje = 0.0;
//			List<FmatfTCatCalculoAsimilados> lista = (List<FmatfTCatCalculoAsimilados>) findByProperties(FmatfTCatCalculoAsimilados.class, "idCalculoAsimilados != ? order by idCalculoAsimilados asc  ",0L);
//			for (FmatfTCatCalculoAsimilados element : lista) {
//				if(element.getLimiteInferior() <= pago){
//					if(element.getLimiteSuperior() >= pago){
//						pagoLimiteInferior = element.getLimiteInferior();
//						porcentaje = element.getPorcentaje();
//						cuotaFija = element.getCuotaFija();
//					}
//				}
//			}
//			
//			Double diferencia =  pago - pagoLimiteInferior;
//			Double impuestoMarginal =  diferencia * (porcentaje/100);
//			Double impuestoPrevio =  cuotaFija + impuestoMarginal;
//			
//			Double persepcionEfectiva = pago - impuestoPrevio;
//			
//			PagoComisionImportesBean pagoComision = new PagoComisionImportesBean();
//			
//			pagoComision.setImportePercibido(pago);
//			pagoComision.setImporte(persepcionEfectiva);
//			pagoComision.setIsrAsimilado(impuestoPrevio);
//			pagoComision.setIvaAcreditable(null);
//			pagoComision.setIvaRetenido(null);
//			
//			return pagoComision;
//			
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("Error al calcular el los impuestos del comisionista");
//		}
//	}
//	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.contabilidad.ImpuestosService#consultarCatalogoIvasActivos()
	 */
	@Override
	public List<CatIva> consultarCatalogoIVAActivo(final Date fecha) throws FinanMadridException {
		try {
			IvaHqlFilter ivaHql = new IvaHqlFilter(fecha);
			List<CatIva> listaRet = (List <CatIva>) filterService.findByHqlFilter(ivaHql);
			return listaRet;
		} catch (FinanMadridException fme) {
			throw fme;
		} catch (Exception e) {
			throw new FinanMadridException(e,"msg.error.arg","al consultar IVA");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.contabilidad.ImpuestosService#consultarCatalogoIVAActivo(java.util.Date, java.lang.Long)
	 */
	@Override
	public List<CatIva> consultarCatalogoIVAActivo(final Date fecha, final Long idTipoCartera) throws FinanMadridException {
		try {
			IvaHqlFilter ivaHql = new IvaHqlFilter(fecha, idTipoCartera);
			ivaHql.setSort("ci.valor", SortDirection.DESCENDENTE);
			List<CatIva> listaRet = (List <CatIva>) filterService.findByHqlFilter(ivaHql);
			return listaRet;
		} catch (FinanMadridException fme) {
			throw fme;
		} catch (Exception e) {
			throw new FinanMadridException(e,"msg.error.arg","al consultar IVA");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.contabilidad.ImpuestosService#consultarCatalogoIvas()
	 */
	@Override
	public List<CatIva> consultarCatalogoIVA() throws FinanMadridException {
		try {
			IvaHqlFilter ivaHql = new IvaHqlFilter();
			List<CatIva> listaRet = (List <CatIva>) filterService.findByHqlFilter(ivaHql);
			return listaRet;
		} catch (FinanMadridException fme) {
			throw fme;
		} catch (Exception e) {
			throw new FinanMadridException(e,"msg.error.arg","al consultar IVA");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.dominio.contabilidad.ImpuestosService#validarVigenciaIVA(java.lang.Long, java.util.Date)
	 */
	@Override
	public void validarVigenciaIVA(final Long cveIva, final Date fecha) throws FinanMadridException, ValidationException {
		try {
			
			IvaHqlFilter ivaHql = new IvaHqlFilter(cveIva, fecha);
			List<CatIva> listaIva = (List <CatIva>) filterService.findByHqlFilter(ivaHql);
			if (listaIva.isEmpty()) {
				CatIva catIva = (CatIva) findById(cveIva, CatIva.class);
				String fechaInicio = FechaUtil.getFechaFormateada(catIva.getFechaInicio(), "dd/MM/yyyy");
				String fechaFin = FechaUtil.getFechaFormateada(catIva.getFechaFin(), "dd/MM/yyyy");
				throw new ValidationException("error.validacion","El IVA asignado para la operación ha sido descontinuado, rango de vigencia de "+ fechaInicio  +" a "+fechaFin);
			}
			
		} catch (ValidationException e) {
			throw e;	
		} catch (FinanMadridException fme) {
			throw fme;
		} catch (Exception e) {
			throw new FinanMadridException(e,"msg.error.arg","al validar vigencia IVA");
		}
	}
	

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
