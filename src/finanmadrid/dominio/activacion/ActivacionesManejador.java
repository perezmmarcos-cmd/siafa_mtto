package finanmadrid.dominio.activacion;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.beans.operaciones.OperaStsParams;
import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.ext.dao.CotizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuActivaExtDAO;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtLdAutoControl;
import finanmadrid.persistencia.pojo.FmatFtPanelControl;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTBitacoraFormatopago;
import finanmadrid.persistencia.pojo.FmatfTCatEstatusCartera;
import finanmadrid.persistencia.pojo.FmatfTCatStatusFormatopago;
import finanmadrid.persistencia.pojo.FmatfTRefPolizas;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlAccesorios;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwMenuActiva;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import hildebrando.framework.util.FechaUtil;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ActivacionesManejador extends SiafaManejador implements ActivacionesService {
	private static final Log log = LogFactory.getLog(ActivacionesManejador.class);
	
	private ContabilidadService contabilidadManejador; 
	private AccesoriosFinanService accesoriosFinanManejador; 
	private SegurosService segurosManejador;
	private ImpuestosService impuestosManejador;
	
	protected final transient VwMenuActivaExtDAO vwMenActDAO = new VwMenuActivaExtDAO();
	private Long sts[] = { OperaStsParams.IMPRESO };
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionesService#existenciaPolizaAuto(java.lang.Long)
	 */
	public boolean existenciaPolizaAuto(Long idProsOper)throws FinanMadridException{
		try {
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
			VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ", idProsOper);
			ResidenciaMovtosCotizacion residenciaMovtosCotizacion3 = (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = 3 ", vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());
			boolean existenciaPolizas = true;
			
			if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
				
				if(residenciaMovtosCotizacion3!= null){
					if(AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().equals(residenciaMovtosCotizacion3.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio())){
						Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
							if(operaciones!= null){
								if(SiafaConstantes.CERO_STRING.equals(operaciones.getPoliza())){
									existenciaPolizas =  false;
								}else if(SiafaConstantes.NO_POLIZA.equals(operaciones.getPoliza())){
									existenciaPolizas =  false;	
								}
							}else{
								existenciaPolizas =  false;	
							}
					}					
				}else{
					existenciaPolizas =  false; 
				}

			}else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				
				if(residenciaMovtosCotizacion3!= null){
					if(AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().equals(residenciaMovtosCotizacion3.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio()) ){
							Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
							if(operaciones!= null){
								if(SiafaConstantes.CERO_STRING.equals(operaciones.getPoliza())){
									existenciaPolizas =  false;	
								}else if(SiafaConstantes.NO_POLIZA.equals(operaciones.getPoliza())){
									existenciaPolizas =  false;		
								}
							}else{
								existenciaPolizas =  false;	
							}
					}
				}else{
					existenciaPolizas =  false;
				}

			}else{
				existenciaPolizas =  false;	
			}
			return existenciaPolizas;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionesService#existenciaPolizaVida(java.lang.Long)
	 */
	public boolean existenciaPolizaVida(Long idProsOper)throws FinanMadridException{
		try {
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
			VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ", idProsOper);
			ResidenciaMovtosCotizacion residenciaMovtosCotizacion2 = (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = 2 ", vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());
			boolean existenciaPolizas = true;
			
			CotizacionesExtDAO data = new CotizacionesExtDAO();
			List<FmatFtRelReestructurados> listaReestructura = data.findByIdReestructura(idProsOper);
			
			if(!listaReestructura.isEmpty()){ 
				existenciaPolizas =  false;
			}else if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
				
				if(residenciaMovtosCotizacion2!=null){
				    if(AccesoriosFinanciados.SEGURO_VIDA.getIdAcc().equals(residenciaMovtosCotizacion2.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio())){
				    	FmatfTRefPolizas fmatfTRefPolizas = (FmatfTRefPolizas) findUniqueByProperties(FmatfTRefPolizas.class, "id.cotizaciones.idCotizacion = ? ", vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());
						if(fmatfTRefPolizas!= null){
							if(SiafaConstantes.NO_POLIZA.equals(fmatfTRefPolizas.getRefPoliza())){
								existenciaPolizas =  false;		
							}
						}else{
							existenciaPolizas =  false;
						}
					}					
				}else{
					existenciaPolizas =  false;	
				}

			}else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				existenciaPolizas =  false;
			}
			return existenciaPolizas;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	public void ejecutarActivacionOperacion(final Long idOper, final Long idUsuario)  throws FinanMadridException, ValidationException {
		log.debug("Ejecutando activacion de operacion "+ idOper +"...");
		try {
			
			if (idOper == null) {
				throw new ValidationException("msg.act.noOper");
			}
				
			Operaciones operacion = (Operaciones) findById(idOper, Operaciones.class);
			ProspectoOperaciones solicitud = operacion.getProspectoOperaciones();
			VwProsVehiculoCotizacion vehiculoCotizacion = (VwProsVehiculoCotizacion)findById(solicitud.getIdProsOper(), VwProsVehiculoCotizacion.class);
			
			Long cveIva = (Long) findUniqueByProperties(Cotizaciones.class, UniqueOperation.max("catIva.cveIva"), "idCotizacion = ?", vehiculoCotizacion.getCotizaciones().getIdCotizacion());
			impuestosManejador.validarVigenciaIVA(cveIva, new Date());
			
//			validarIVAExcento2019(idOper, vehiculoCotizacion.getCotizaciones().getIdCotizacion());
			
			if (!EstatusOperacion.IMPRESO.getClave().equals(solicitud.getCatStatusOperacion().getCveStatus())) {
				throw new ValidationException("msg.noStatus");
			}
			
			validarFechaFirma(operacion.getFechaFirma(), vehiculoCotizacion.getIdProsOper());
		
//			if (fechaFirma.after(new Date())) {
//				throw new ValidationException("msg.act.noFechaFirma");
//			}
			
			solicitud.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.VIGENTE.getClave()));
//			solicitud.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_PA));
//			actualizarBitacora(solicitud.getIdProsOper(),idUsuario);
			
			guardar(solicitud);	

			
//			operacion.setFechaFirma(fechaFirma);
//			
//			List<ResidenciaMovtosCotizacion> movimientosList = (List<ResidenciaMovtosCotizacion>) findByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? and catFormaLiquidacion.idFormaLiquidacion = ? ", AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc(), vehiculoCotizacion.getCotizaciones().getIdCotizacion(), 1l);
//			if (!movimientosList.isEmpty() && vigenciaPoliza != null) {
//				operacion.setFechaVencimientoPoliza(vigenciaPoliza);
//			}
//			operacion.setPoliza(poliza);
			operacion.setFmatfTCatEstatusCartera(new FmatfTCatEstatusCartera(EstatusCartera.VIGENTE.getId()));
			operacion.setFechaActivacion(new Date());
			
			
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operacion.getProspectoOperaciones().getIdProsOper());
			if(fmatFtRelReestructurados != null){ 
				System.out.println("No hay contabilidad en alta");
			}else{
				guardarRegistroContable(operacion);
			} 
			
					
			guardar(operacion);		
			
			segurosManejador.guardarPolizasSeguros(solicitud.getIdProsOper());
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al activar operacion");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionService#ejecutarActivacionOperacion(java.lang.Long)
	 */
	@Override
	public void ejecutarActivacionOperacion(final Long idOper, final Date fechaFirma,final String poliza, final Date vigenciaPoliza, final Long idUsuario)  throws FinanMadridException, ValidationException {
		log.debug("Ejecutando activacion de operacion "+ idOper +"...");
		try {
			
			if (idOper == null) {
				throw new ValidationException("msg.act.noOper");
			}
				
			Operaciones operacion = (Operaciones) findById(idOper, Operaciones.class);
			ProspectoOperaciones solicitud = operacion.getProspectoOperaciones();
			VwProsVehiculoCotizacion vehiculoCotizacion = (VwProsVehiculoCotizacion)findById(solicitud.getIdProsOper(), VwProsVehiculoCotizacion.class);
			
			
			vehiculoCotizacion.getCotizaciones().setFechaFin(FechaUtil.sumarMeses(vehiculoCotizacion.getCotizaciones().getFechaFin() , -2));
			vehiculoCotizacion.getCotizaciones().setFechaInicio(FechaUtil.sumarMeses(vehiculoCotizacion.getCotizaciones().getFechaInicio() , -2));
			
			Long cveIva = (Long) findUniqueByProperties(Cotizaciones.class, UniqueOperation.max("catIva.cveIva"), "idCotizacion = ?", vehiculoCotizacion.getCotizaciones().getIdCotizacion());

			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",solicitud.getIdProsOper());
			FmatFtPanelControl fmatFtPanelControl = (FmatFtPanelControl) findUniqueByProperties(FmatFtPanelControl.class, "prospectoOperaciones.idProsOper = ? ", solicitud.getIdProsOper());
			FmatFtLdAutoControl fmatFtLdAutoControl = (FmatFtLdAutoControl) findUniqueByProperties(FmatFtLdAutoControl.class, "prospectoOperaciones.idProsOper = ? ", solicitud.getIdProsOper());

			if(fmatFtRelReestructurados != null || fmatFtPanelControl!=null || fmatFtLdAutoControl != null){ 
				System.out.println("No hay validacion de IVA Homologado");
			}else{
				impuestosManejador.validarVigenciaIVA(cveIva, new Date());
			} 

			
//			validarIVAExcento2019(idOper, vehiculoCotizacion.getCotizaciones().getIdCotizacion());
			
			if (!EstatusOperacion.IMPRESO.getClave().equals(solicitud.getCatStatusOperacion().getCveStatus())) {
				throw new ValidationException("msg.noStatus");
			}
			
			validarFechaFirma(fechaFirma, vehiculoCotizacion.getIdProsOper());
		
//			if (fechaFirma.after(new Date())) {
//				throw new ValidationException("msg.act.noFechaFirma");
//			}
				
			operacion.setFechaFirma(fechaFirma);
			
			List<ResidenciaMovtosCotizacion> movimientosList = (List<ResidenciaMovtosCotizacion>) findByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? and catFormaLiquidacion.idFormaLiquidacion = ? ", AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc(), vehiculoCotizacion.getCotizaciones().getIdCotizacion(), 1l);
			if (!movimientosList.isEmpty() && vigenciaPoliza != null) {
				operacion.setFechaVencimientoPoliza(vigenciaPoliza);
			}
			operacion.setPoliza(poliza);
			
			solicitud.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.VIGENTE.getClave()));
			solicitud.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_PA));
			operacion.setFmatfTCatEstatusCartera(new FmatfTCatEstatusCartera(EstatusCartera.VIGENTE.getId()));
			operacion.setFechaActivacion(FechaUtil.sumarMeses(new Date(), -2));
			operacion.setFechaActivacion(new Date());
			
			//FmatFtPanelControl fmatFtPanelControl = (FmatFtPanelControl)findUniqueByProperties(FmatFtPanelControl.class, "prospectoOperaciones.idProsOper = ? ", operacion.getProspectoOperaciones().getIdProsOper());
			if(fmatFtPanelControl != null) {
				if(fmatFtPanelControl.getProspectoOperaciones() != null) {
					if(fmatFtPanelControl.getProspectoOperaciones().getIdProsOper() != null) {
						operacion.setFechaActivacion(fechaFirma);
					}
				}
			}
			
			if(fmatFtLdAutoControl != null) {
				if(fmatFtLdAutoControl.getProspectoOperaciones() != null) {
					if(fmatFtLdAutoControl.getProspectoOperaciones().getIdProsOper() != null) {
						operacion.setFechaActivacion(fechaFirma);
					}
				}
			}
						
			actualizarBitacora(solicitud.getIdProsOper(),idUsuario);
			
			//FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",solicitud.getIdProsOper());
			if(fmatFtRelReestructurados != null){ 
				System.out.println("No hay contabilidad en alta");
			}else{
				guardarRegistroContable(operacion);
			} 
			
			guardar(solicitud);			
			guardar(operacion);		
			
			segurosManejador.guardarPolizasSeguros(solicitud.getIdProsOper());
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al activar operacion");
		}
	}

	
	private void validarFechaFirma(Date fechaFirma,Long idProsOper) throws FinanMadridException, ValidationException {
		try {
		
			if (fechaFirma == null) {
				throw new ValidationException("msg.act.noFecha");
			}
			
			int diasALaFecha =  FechaUtil.diferenciaDias2(new Date(), fechaFirma);
//			Integer paramInt = SingleCatParametros.getInstance().getActivacionVigenciaFechaFirma();
			Integer paramInt = ParametrosSistema.obtenerValorInt(IndiceParametros.ACTIVACION_VIGENCIA_FECHA_FIRMA);

			
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) 
			findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",
					idProsOper);
			if (fmatFtRelReestructurados == null) {
				if (paramInt == null) {
					throw new ValidationException("error.validacion", "Parametro dias de vigencia de fecha firma no deifnido");
				}
	
	
//				if (diasALaFecha < 0 || diasALaFecha > paramInt) {
//					throw new ValidationException("error.validacion","La vigencia de la fecha firma es de "+ paramInt+" días.");
//				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al validar fecha firma");
		}
	}
	
	public void validarIVAExcento2019(final Long idOper,final Long idCotizacion) throws ValidationException, FinanMadridException {
		log.debug("Validando si la operacion tiene asignado IVA Excento");
		try {
			
			Long cveIva = (Long) findUniqueByProperties(Cotizaciones.class, UniqueOperation.max("catIva.cveIva"), "idCotizacion = ?", idCotizacion);
			impuestosManejador.validarVigenciaIVA(cveIva, new Date());
			
			Double montoIVA = (Double) findUniqueByProperties(Amortizaciones.class, UniqueOperation.sum("iva"), "id.operaciones.idOper = ?", idOper);					
			if (montoIVA == null  || (montoIVA != null && montoIVA <= 0)) {
				throw new ValidationException("error.validacion","Inconsistencia de datos, se debe calcular IVA al interes en tabla de amortización");
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al validar vigencia IVA ");
		}

	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionesService#guardarRegistroContable(finanmadrid.persistencia.pojo.Operaciones, java.lang.Long)
	 */
	@Override
	public void guardarRegistroContable(Operaciones operacion) throws FinanMadridException {
		log.debug("Guardando registro contable de Alta de Credito...");
		try {
			SqlAccesorios accesorios = accesoriosFinanManejador.consultarAccesoriosFinanciados(operacion.getProspectoOperaciones().getIdProsOper());
			SqlAccesorios altaCredito = new SqlAccesorios();
			BeanUtils.copyProperties(altaCredito, accesorios);
			altaCredito.setIdOper(operacion.getIdOper());
			altaCredito.setComisionCedida(operacion.getComisionCedida());
			altaCredito.setIdTipoCartera(operacion.getFmatfTCatTiposCartera().getIdTipoCartera());
			altaCredito.setIdEstatusCartera(operacion.getFmatfTCatEstatusCartera().getIdEstatusCartera());
			altaCredito.setTipoReferencia(Parametros.RACTIVATE);
			altaCredito.setReferencia(accesorios.getIdProsOper());
			
			contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion) altaCredito, DireccionContable.ORDINARIO, Transaccion.ALTA_DE_CREDITO.getId(), Transaccion.TRANS_COMISIONES.getId(),
					Transaccion.ALTA_COMISIONES.getId());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al guardar registro conable");
		}
	}
	
	public void guardarRegistroContableAccesorio(Long idOper,Long Tx) throws FinanMadridException {
		log.debug("Guardando registro contable de Alta de Credito...");
		try {
			Operaciones operacion = (Operaciones) findById(idOper, Operaciones.class);
			SqlAccesorios accesorios = accesoriosFinanManejador.consultarAccesoriosFinanciados(operacion.getProspectoOperaciones().getIdProsOper());
			SqlAccesorios altaCredito = new SqlAccesorios();
			BeanUtils.copyProperties(altaCredito, accesorios);
			altaCredito.setIdOper(operacion.getIdOper());
			altaCredito.setComisionCedida(operacion.getComisionCedida());
			altaCredito.setIdTipoCartera(operacion.getFmatfTCatTiposCartera().getIdTipoCartera());
			altaCredito.setIdEstatusCartera(operacion.getFmatfTCatEstatusCartera().getIdEstatusCartera());
			altaCredito.setTipoReferencia(Parametros.RACTIVATE);
			altaCredito.setReferencia(accesorios.getIdProsOper());

			contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion) altaCredito, DireccionContable.ORDINARIO,Tx);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al guardar registro conable");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionesService#consultarSolicitudes(java.lang.Long, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public List<VwMenuActiva> consultarSolicitudes(Long idProsOper,String nombre, String paterno, String materno) throws FinanMadridException {
		log.debug("Consultando solicitudes");
		try {
			VwMenuActiva act = new VwMenuActiva();
			act.setIdProsOper(idProsOper);
			act.setNombre(nombre);
			act.setPaterno(paterno);
			act.setMaterno(materno);
//			return vwMenActDAO.findByEdoDate(act, getStrSts(sts), mkVDate(), bean.getOper().getDatos());	
			return vwMenActDAO.findByEdoDate(act, getStrSts(sts), mkVDate(), null);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar soicitudes");
		}
	}
	
	private String getStrSts(Long sts[]) {
		String str = "";
		for (int i = 0; i < sts.length; i++) {
			str += sts[i] + ",";
		}
		return str.substring(0, str.length() - 1);
	}
	
	private Date mkVDate() {
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.add(Calendar.DAY_OF_MONTH, -8);
		return cal.getTime();
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 * 
	 * @author MCHAVEZ
	 */
	private void actualizarBitacora(final Long idProsOper, Long idUsuario) throws FinanMadridException{
		long diffInMillies = 0;
		try {
			
			FmatfTBitacoraFormatopago fbpAct = new FmatfTBitacoraFormatopago();
			
			
			List<FmatfTBitacoraFormatopago> fmatfTBitacoraFormatoPago = (List<FmatfTBitacoraFormatopago>) findByProperties(FmatfTBitacoraFormatopago.class, "prospectoOperaciones.idProsOper = ? and fmatfTCatStatusFormatopago.idStatusFormatopago = ?", idProsOper, SiafaConstantes.ESTATUS_SOLICITUD_TE);
			
			if(fmatfTBitacoraFormatoPago.size() != 0){
				for(FmatfTBitacoraFormatopago fbp : fmatfTBitacoraFormatoPago){
					fbpAct = fbp;
				}
				
				fbpAct.setFechaFinal(new Date());
				diffInMillies = fbpAct.getFechaFinal().getTime() - fbpAct.getFechaInicial().getTime();
				diffInMillies = TimeUnit.MINUTES.convert(diffInMillies, TimeUnit.MILLISECONDS);
				fbpAct.setDuracion(Long.toString(diffInMillies));
				
				if(idUsuario != null){
					List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? and id.catPerfiles.cvePerfil = ?", idUsuario, new Long(132));
					if(!relUsuarioPerfiles.isEmpty()){
						fbpAct.setCatUsuarios(new CatUsuarios());
						fbpAct.getCatUsuarios().setIdUsuario(idUsuario);
					}
				}
				
				guardar(fbpAct);
			}

			
			//fbpAct.setDuracion(duracion);
		} catch(Exception e){
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar registro en bitacora formato pago");
		}
	}
	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setAccesoriosFinanManejador(AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

}
