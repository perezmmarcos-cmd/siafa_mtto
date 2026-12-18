package finanmadrid.dominio.contabilidad;

import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.procesos.cobros.MasivoVentaCarteraBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.comun.dominio.parser.Reflex;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.NaturalezaContable;
import finanmadrid.constantes.ConstantesContable.ProcesosContables;
import finanmadrid.constantes.ConstantesContable.TipoProcesoBitacoraContabilidadManual;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.ConstantesContable.TraspasosFallidos;
import finanmadrid.constantes.ConstantesContable.TraspasosLiquidados;
import finanmadrid.constantes.ConstantesContable.TraspasosVencidos;
import finanmadrid.constantes.ConstantesContable.TraspasosVigentes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.comisiones.ComisionAperturaManejador;
import finanmadrid.dominio.procesos.cobros.MasivoVentaCarteraValidador;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.dominio.soporte.ParametrosSistemaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.contabilidad.AsientosContablesSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.CuentasContablesSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.FallidosInconsistentesSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.GuiaContableFilter;
import finanmadrid.persistencia.filters.contabilidad.LiquidadosInconsistentesSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.VencidosInconsistentesSqlFilter;
import finanmadrid.persistencia.filters.contabilidad.VigentesInconsistentesSqlFilter;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.BitContabilidad;
import finanmadrid.persistencia.pojo.CatCuentasContables;
import finanmadrid.persistencia.pojo.CatGuias;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatTiposReferencia;
import finanmadrid.persistencia.pojo.CatTransacciones;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.FmatfCatSubEstatus;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatSubidentificador;
import finanmadrid.persistencia.pojo.FmatfTbitacoraContabilidadManual;
import finanmadrid.persistencia.pojo.FmatfThistoricoMensualReporte;
import finanmadrid.persistencia.pojo.FmatfThistoricoMensualReporteId;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelAsientosSci;
import finanmadrid.persistencia.pojo.SqlCarteraContable2;
import finanmadrid.persistencia.pojo.SqlComisionAperturaReporte;
import finanmadrid.persistencia.pojo.SqlCuentasContabilidad;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcConsumo;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author amarroqu
 * 
 */
@SuppressWarnings("unchecked")
public class ContabilidadManejador extends SiafaManejador implements ContabilidadService {
	private static Log log = LogFactory.getLog(ContabilidadManejador.class);
	
	private FilterService filterService;
	private LectorExcel<MasivoVentaCarteraBean> lectorExcelVentaCartera;	
	private ArchivosService archivosManejador;
	private ComisionAperturaManejador comisionAperturaManejador;
	protected ParametrosSistemaService parametrosSistemaManejador;

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#ejecutarGeneradorContabilidad(finanmadrid.dominio.procesos.contables.GuiableOperacion, finanmadrid.constantes.ConstantesContable.DireccionContable, java.lang.Long[])
	 */
	@Override
	public void ejecutarGeneradorContabilidad(final GuiableOperacion guiableOperacion, final DireccionContable direccionContable, final Long... transaccionesArray) throws FinanMadridException {
		log.debug("Generando contabilidad...");
		try {
			ejecutarGeneradorContabilidad(guardarContabilidad(), guiableOperacion, direccionContable, transaccionesArray);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al generar contabilidad");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#ejecutarGeneradorContabilidad(finanmadrid.persistencia.pojo.Contabilidad, finanmadrid.dominio.procesos.contables.GuiableOperacion, finanmadrid.constantes.ConstantesContable.DireccionContable, java.lang.Long[])
	 */
	@Override
	public void ejecutarGeneradorContabilidad(final Contabilidad contabilidad, GuiableOperacion guiableOperacion, DireccionContable direccionContable, final Long... transaccionesArray) throws FinanMadridException {
		log.debug("Generando contabilidad...");
		try {
				if (transaccionesArray != null) {
					List<CatGuias> guiasList = (List<CatGuias>) filterService.findByCriteriaFilter(new GuiaContableFilter(guiableOperacion, transaccionesArray));
					ejecutarGeneradorContabilidad(contabilidad, guiableOperacion, direccionContable, guiasList);
				}
				
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al generar contabilidad");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#ejecutarGeneradorContabilidad(finanmadrid.persistencia.pojo.Contabilidad, finanmadrid.dominio.procesos.contables.GuiableOperacion, finanmadrid.constantes.ConstantesContable.DireccionContable, java.util.List)
	 */
	@Override
	public void ejecutarGeneradorContabilidad(final Contabilidad contabilidad, final GuiableOperacion guiableOperacion, DireccionContable direccionContable, final List<CatGuias> guiasList) throws FinanMadridException {
		log.debug("Generando contabilidad...");
		try {
			for (CatGuias catGuias : guiasList) {
				Double importe = Reflex.resolverFormula(guiableOperacion, catGuias.getCampo());
				if (!Double.valueOf(0.0).equals(Parser.redondear(importe))) {
					
					if(catGuias.getCatCuentasContables().getFmatfTCatTiposCartera() == null 
							|| (catGuias.getCatCuentasContables().getFmatfTCatTiposCartera() != null && catGuias.getCatCuentasContables().getFmatfTCatTiposCartera().getIdTipoCartera().equals(guiableOperacion.getIdTipoCartera()))){
						
						if(catGuias.getCatCuentasContables().getFmatfTCatEstatusCartera() == null 
								|| ( catGuias.getCatCuentasContables().getFmatfTCatEstatusCartera() != null && catGuias.getCatCuentasContables().getFmatfTCatEstatusCartera().getIdEstatusCartera().equals(guiableOperacion.getIdEstatusCartera()))){
						
								obtenerGuardado(contabilidad, direccionContable, importe, guiableOperacion, catGuias);
						}
				    }
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al generar contabilidad");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#getGuia(finanmadrid.constantes.ConstantesContable.Transaccion, finanmadrid.dominio.procesos.contables.Guiable)
	 */
	@Override
	public List<CatGuias> getGuia(Transaccion tx, GuiableOperacion pattern) throws FinanMadridException {
		return (List<CatGuias>) filterService.findByCriteriaFilter(new GuiaContableFilter(pattern, tx.getId()));
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#findActivePeriod()
	 */
	@Override
	public CatPeriodosContables findActivePeriod() throws FinanMadridException{
		try {
			return (CatPeriodosContables) findUniqueByProperty("abierto", "S", CatPeriodosContables.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al buscar el periodo activo.");
		} 
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#lastActivePeriod()
	 */
	@Override
	public CatPeriodosContables lastActivePeriod()  throws FinanMadridException{
		try {
			CatPeriodosContables period = findActivePeriod();
			return (CatPeriodosContables) findById(period.getIdPeriodo() - 1, CatPeriodosContables.class);			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener el ultimo periodo activo.");
		} 
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#consultarCuentasContables(java.lang.Long)
	 */
	@Override
	public SqlCuentasContabilidad consultarCuentasContables(final Long idOper) throws FinanMadridException {
		log.debug("Consultando cuentas contables...");
		try {
			CuentasContablesSqlFilter sqlfilter = new CuentasContablesSqlFilter(idOper);
			sqlfilter.setUniqueOperation(UniqueOperation.single());
			return (SqlCuentasContabilidad) filterService.getUniqueResultBySqlFilter(sqlfilter);	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar cuentas contables.");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#guardarContabilidad()
	 */
	@Override
	public Contabilidad guardarContabilidad() throws FinanMadridException {
		log.debug("Guardando contabilidad...");
		try {
			Contabilidad contabilidad = new Contabilidad();
			contabilidad.setCatPeriodosContables((CatPeriodosContables) findUniqueByProperty("abierto", "S", CatPeriodosContables.class));
			contabilidad.setFechaContable(findFechaContable());			
			insertar(contabilidad);
			return contabilidad;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar contabilidad");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#guardarContabilidad()
	 */
	@Override
	public Contabilidad guardarContabilidad(final Long idUsuario) throws FinanMadridException {
		log.debug("Guardando contabilidad...");
		try {
			Contabilidad contabilidad = guardarContabilidad();
			BitContabilidad bitContabilidad = new BitContabilidad(new Date(), idUsuario, contabilidad.getIdContabilidad());
			insertar(bitContabilidad);
			return contabilidad;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar contabilidad");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#ejecutarReverso(java.lang.Long, java.lang.Long, finanmadrid.constantes.ConstantesContable.ProcesosContables[])
	 */
	@Override
	public void ejecutarReverso(final Long idUsuario, final Long idOper,final ProcesosContables... procesosContables) throws FinanMadridException {
		try {
			Contabilidad contabilidad = guardarContabilidad(idUsuario);
			for (int i = 0; i < procesosContables.length; i++) {
				
				SqlFilter sqlfilter = new AsientosContablesSqlFilter(idOper, procesosContables[i].getId());
				List<AsientosContables> asientosContablesList = (List<AsientosContables>) filterService.findBySqlFilter(sqlfilter);
				ejecutarReverso(contabilidad, asientosContablesList);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reverso de contabilidad");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#ejecutarReverso(finanmadrid.persistencia.pojo.Contabilidad, java.util.List)
	 */
	@Override
	public void ejecutarReverso(Contabilidad contabilidad, List<AsientosContables> asientosContablesList) throws FinanMadridException {
		try {
			for (AsientosContables asiento : asientosContablesList) {
				ejecutarReversos(contabilidad, asiento);
			}
			
		} catch (Exception e) {			
			throw new FinanMadridException(e,"error.general","Al generar reverso de contabilidad");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#consultarOperacionesInconsistentes(java.lang.Long)
	 */
	@Override
	public List<SqlCuentasContabilidad> consultarOperacionesInconsistentes(final Long cveEstatus) throws FinanMadridException {
		try {
			CatStatusOperacion catStatusOperacion = (CatStatusOperacion) findById(cveEstatus, CatStatusOperacion.class);
			List<SqlCuentasContabilidad> sqlCuentasContabilidadList = new ArrayList<SqlCuentasContabilidad>();

			if (TraspasosLiquidados.isLiquidado(cveEstatus)) {
				LiquidadosInconsistentesSqlFilter liquidadosInconsistentesSqlFilter = new LiquidadosInconsistentesSqlFilter(catStatusOperacion.getDescripcion());
				sqlCuentasContabilidadList = (List<SqlCuentasContabilidad>) filterService.findBySqlFilter(liquidadosInconsistentesSqlFilter);
			} else if (TraspasosVigentes.isVigente(cveEstatus)) {
				VigentesInconsistentesSqlFilter vigentesInconsistentesSqlFilter = new VigentesInconsistentesSqlFilter(catStatusOperacion.getDescripcion());
				sqlCuentasContabilidadList = (List<SqlCuentasContabilidad>) filterService.findBySqlFilter(vigentesInconsistentesSqlFilter);
			} else if (TraspasosVencidos.isVencido(cveEstatus)) {
				VencidosInconsistentesSqlFilter vencidosInconsistentesSqlFilter = new VencidosInconsistentesSqlFilter(catStatusOperacion.getDescripcion());
				sqlCuentasContabilidadList = (List<SqlCuentasContabilidad>) filterService.findBySqlFilter(vencidosInconsistentesSqlFilter);
			} else if (TraspasosFallidos.isFallido(cveEstatus)) {
				FallidosInconsistentesSqlFilter fallidosInconsistentesSqlFilter = new FallidosInconsistentesSqlFilter(catStatusOperacion.getDescripcion());
				sqlCuentasContabilidadList = (List<SqlCuentasContabilidad>) filterService.findBySqlFilter(fallidosInconsistentesSqlFilter);
			}
			return sqlCuentasContabilidadList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar operaciones inconsistentes");
		}
		
	}

	/**
	 * Regresa la fecha aplicable a al asiento contable, será el día calendario en que se genere la contabilidad.
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	private Date findFechaContable() throws FinanMadridException {
		try {
			Calendar fecha = Calendar.getInstance();
			return fecha.getTime();
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al obtener fecha aplicable al asiento contable");
		}

	}
	
	/**
	 * 
	 * @param contabilidad
	 * @param guiableList
	 * @param direccionContable
	 * @param importe
	 * @param guiable
	 * @param catGuias
	 * @return
	 * @throws FinanMadridException
	 */
	private void obtenerGuardado(final Contabilidad contabilidad, DireccionContable direccionContable,Double importe,GuiableOperacion guiable,CatGuias catGuias) throws FinanMadridException {
		try {
			if (!Double.valueOf(0.0).equals(importe)) {
				DireccionContable dirConAlterada = direccionContable;
				if (Double.valueOf(0.0).compareTo(importe) > 0 ) {
				
					if (DireccionContable.ORDINARIO.equals(dirConAlterada)) {
						dirConAlterada = DireccionContable.REVERSO;
					}
					else {
						dirConAlterada = DireccionContable.ORDINARIO;
					}
				}
				System.out.println("IdOper: "+guiable.getIdOper()+" recibo: "+guiable.getNumeroRecibo()+" importe: "+importe);
				String naturaleza = obtenerNaturaleza(catGuias.getNaturaleza(), importe, dirConAlterada);
//				System.out.println("Nat:"+naturaleza+" cuenta:"+catGuias.getCatCuentasContables().getIdCuenta()+" Desc cuenta:"+ catGuias.getCatCuentasContables().getDescripcion()+" recibo:" +guiable.getNumeroRecibo()+ " tabla:"+catGuias.getTabla()+" campo:"+catGuias.getCampo());
				guardarAsientoContable(guiable.getIdOper(), contabilidad, catGuias.getCatTransacciones(), catGuias.getCatCuentasContables(), catGuias.getFmatfTCatSubidentificador(), naturaleza, importe, guiable.getNumeroRecibo(), guiable.getReferencia(), guiable.getTipoReferencia(), dirConAlterada);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar asiento contable");
		}
	}
	
	
	/**
	 * Genera objeto contabilidad con fecha de cierre
	 * 
	 * @param idOper
	 * @param contabilidad
	 * @param catTransacciones
	 * @param catCuentasContables
	 * @param naturaleza
	 * @param importe
	 * @param numeroRecibo
	 * @param referencia
	 * @param idTipoReferencia
	 * @param flow
	 * @throws FinanMadridException
	 */
	private void guardarAsientoContable(final Long idOper, final Contabilidad contabilidad, final CatTransacciones catTransacciones, final CatCuentasContables catCuentasContables, final FmatfTCatSubidentificador catSubidentificador, final String naturaleza, final Double importe, final Long numeroRecibo, final Long referencia,
			final Long idTipoReferencia, final DireccionContable flow) throws FinanMadridException {
		try {
			AsientosContables asientosContables = new AsientosContables();
			asientosContables.setOperaciones(new Operaciones(idOper));
			asientosContables.setContabilidad(contabilidad);
			asientosContables.setCatTransacciones(catTransacciones);
			asientosContables.setCatCuentasContables(catCuentasContables);
			asientosContables.setImporte(Parser.redondear(Math.abs(importe)));
			asientosContables.setNaturaleza(naturaleza);
			asientosContables.setNumeroRecibo(numeroRecibo);
			if (idTipoReferencia != null) {
				asientosContables.setCatTiposReferencia(new CatTiposReferencia(idTipoReferencia));
			}
			asientosContables.setReferencia(referencia);
			asientosContables.setReverso(flow.getId());
			asientosContables.setFmatfTCatSubidentificador(catSubidentificador);
			
			insertar(asientosContables);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar asiento contable");
		}
	}
	
	/**
	 * 
	 * @param naturaleza
	 * @param importe
	 * @return
	 */
	private String obtenerNaturaleza(String naturaleza, final Double importe , DireccionContable direccionContable) throws FinanMadridException {
		try {

			if (DireccionContable.REVERSO.equals(direccionContable)) {
				if (NaturalezaContable.CREDITO.getAbv().equals(naturaleza)) {
					naturaleza = NaturalezaContable.DEBIDO.getAbv();
				} else if (NaturalezaContable.DEBIDO.getAbv().equals(naturaleza)) {
					naturaleza = NaturalezaContable.CREDITO.getAbv();
				}
			}
			return naturaleza;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al obtener la naturaleza del asiento contable");
		}
	}
	
	/**
	 * 
	 * @param contabilidad
	 * @param asiento
	 * @throws FinanMadridException
	 */
	private void ejecutarReversos(Contabilidad contabilidad, AsientosContables asiento) throws FinanMadridException {
		try {
			AsientosContables reverso = new AsientosContables();
			reverso.setReverso(DireccionContable.REVERSO.getId());			
			if ("C".equals(asiento.getNaturaleza())){
				reverso.setNaturaleza("D");
			} else {
				reverso.setNaturaleza("C");
			}
			reverso.setCatTiposReferencia(asiento.getCatTiposReferencia());
			reverso.setReferencia(asiento.getReferencia());			
			reverso.setContabilidad(contabilidad);
			reverso.setCatCuentasContables(asiento.getCatCuentasContables());
			reverso.setCatTransacciones(asiento.getCatTransacciones());
			reverso.setImporte(asiento.getImporte());			
			reverso.setNumeroRecibo(asiento.getNumeroRecibo());
			reverso.setOperaciones(asiento.getOperaciones());
			reverso.setFmatfTCatSubidentificador(asiento.getFmatfTCatSubidentificador());
			
			insertar(reverso);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar reverso de asiento contable");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#eliminarSaneamientoVigentesVencidosMasivo(java.lang.String, java.lang.Long)
	 */
	public String eliminarSaneamientoVigentesVencidosMasivo(String idOperElimina,  Long idUsuario, String cuentasElimina) throws FinanMadridException {
		try {

			Long idContabilidadElmina = null;
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			
			List<AsientosContables> asientosListaContabilidad = (List<AsientosContables>) findByProperties
			(AsientosContables.class, "catTransacciones.idTransaccion = ? and contabilidad.catPeriodosContables.idPeriodo = ? order by idContable desc  ",Transaccion.AJUSTE_VIG_VEN.getId(),vwFechaPeriodoConta.getIdPeriodo());
			
			if(!asientosListaContabilidad.isEmpty()){
				for (AsientosContables element : asientosListaContabilidad) {
					idContabilidadElmina = element.getContabilidad().getIdContabilidad();
					break;
				}
				
			}
			
			if(idContabilidadElmina != null){
				List<AsientosContables> asientosLista = (List<AsientosContables>) findByProperties
				(AsientosContables.class, " catCuentasContables.idCuenta in ("+cuentasElimina +") and operaciones.idOper in ("+idOperElimina+") and catTransacciones.idTransaccion = ? and contabilidad.idContabilidad = ? ",Transaccion.AJUSTE_VIG_VEN.getId(),idContabilidadElmina);
				if(!asientosLista.isEmpty()){
					for (AsientosContables element : asientosLista) {
						
						RelAsientosSci relAsientosSci = 
							(RelAsientosSci) findUniqueByProperties(RelAsientosSci.class, 
									"idContable = ? ", element.getIdContable());
						
						if(relAsientosSci != null){
							eliminar(relAsientosSci);
						}
						eliminar(element);
						
						Long subIdentificador  = null;
						if(element != null){
							if(element.getFmatfTCatSubidentificador() != null){
								if(element.getFmatfTCatSubidentificador().getIdSub() != null){
									subIdentificador = new Long(element.getFmatfTCatSubidentificador().getIdSub());
								}
							}
						}
						
						Long idTiporeferencia  = null;
						if(element != null){
							if(element.getCatTiposReferencia() != null){
								if(element.getCatTiposReferencia().getIdTipoReferencia() != null){
									idTiporeferencia = new Long(element.getCatTiposReferencia().getIdTipoReferencia());
								}
							}
						}
						
						String reverso = null;
						if(element.getReverso() != null){
							reverso = element.getReverso().toString();
						}
						
						guardarEnBitacora(element.getIdContable(), element.getImporte(), element.getNaturaleza(), element.getOperaciones().getIdOper(), element.getCatCuentasContables().getIdCuenta(), element.getReferencia(), element.getNumeroRecibo(), element.getCatTransacciones().getIdTransaccion(), 
								idTiporeferencia, reverso, element.getContabilidad().getIdContabilidad(), subIdentificador, TipoProcesoBitacoraContabilidadManual.REMOVER_MASIVO_SANEAMIENTO_VIGENTES_VENCIDOS.getDescripcion(), new Date(),idUsuario);

					}
				}else{
					return "no hay contable que remover..";
				}
				return "Se removio correctamente para saneamiento vencidos / vigentes..";
			}else{
				return "no hay registros que remover en saneamiento vencidos / vigentes..";
			}
					

			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarSaneamientoVigentesVencidosMasivo");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#eliminarSaneamientoFallidosMasivo(java.lang.String, java.lang.Long, java.lang.String)
	 */
	public String eliminarSaneamientoFallidosMasivo(String idOperElimina,  Long idUsuario, String cuentasElimina) throws FinanMadridException {
		try {

			Long idContabilidadElmina = null;
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			
			List<AsientosContables> asientosListaContabilidad = (List<AsientosContables>) findByProperties
			(AsientosContables.class, "catTransacciones.idTransaccion = ? and contabilidad.catPeriodosContables.idPeriodo = ? order by idContable desc ",Transaccion.AJUSTE_FALLIDOS.getId(),vwFechaPeriodoConta.getIdPeriodo());
			
			if(!asientosListaContabilidad.isEmpty()){
				for (AsientosContables element : asientosListaContabilidad) {
					idContabilidadElmina = element.getContabilidad().getIdContabilidad();
					break;
				}
				
			}
			
			
			if(idContabilidadElmina != null){
			
				List<AsientosContables> asientosLista = (List<AsientosContables>) findByProperties
				(AsientosContables.class, " catCuentasContables.idCuenta in ("+cuentasElimina+") and operaciones.idOper in ("+idOperElimina+") and catTransacciones.idTransaccion = ? and contabilidad.idContabilidad = ? ",Transaccion.AJUSTE_FALLIDOS.getId(),idContabilidadElmina);
				if(!asientosLista.isEmpty()){
					for (AsientosContables element : asientosLista) {
						
						
						RelAsientosSci relAsientosSci = 
							(RelAsientosSci) findUniqueByProperties(RelAsientosSci.class, 
									"idContable = ? ", element.getIdContable());
						
						if(relAsientosSci != null){
							eliminar(relAsientosSci);
						}
						
						eliminar(element);
						
						Long subIdentificador  = null;
						if(element != null){
							if(element.getFmatfTCatSubidentificador() != null){
								if(element.getFmatfTCatSubidentificador().getIdSub() != null){
									subIdentificador = new Long(element.getFmatfTCatSubidentificador().getIdSub());
								}
							}
						}
						
						Long idTiporeferencia  = null;
						if(element != null){
							if(element.getCatTiposReferencia() != null){
								if(element.getCatTiposReferencia().getIdTipoReferencia() != null){
									idTiporeferencia = new Long(element.getCatTiposReferencia().getIdTipoReferencia());
								}
							}
						}
						
						String reverso = null;
						if(element.getReverso() != null){
							reverso = element.getReverso().toString();
						}
						
						guardarEnBitacora(element.getIdContable(), element.getImporte(), element.getNaturaleza(), element.getOperaciones().getIdOper(), element.getCatCuentasContables().getIdCuenta(), element.getReferencia(), element.getNumeroRecibo(), element.getCatTransacciones().getIdTransaccion(), 
								idTiporeferencia, reverso, element.getContabilidad().getIdContabilidad(), subIdentificador, TipoProcesoBitacoraContabilidadManual.REMOVER_MASIVO_SANEAMIENTO_FALLIDOS.getDescripcion(), new Date(),idUsuario);

					}
				}else{
					return "no hay contable que remover..";
				}
				return "Se removio correctamente para saneamiento fallidos..";
			}else{
				return "no hay registros que remover en saneamiento fallidos..";
			}
					

			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarSaneamientoFallidosMasivo");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#eliminarSaneamientoLiquidadosMasivo(java.lang.String, java.lang.Long, java.lang.String)
	 */
	public String eliminarSaneamientoLiquidadosMasivo(String idOperElimina,  Long idUsuario, String cuentasElimina) throws FinanMadridException {
		try {

			Long idContabilidadElmina = null;
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			
			List<AsientosContables> asientosListaContabilidad = (List<AsientosContables>) findByProperties
			(AsientosContables.class, "catTransacciones.idTransaccion = ? and contabilidad.catPeriodosContables.idPeriodo = ? order by idContable desc ",Transaccion.AJUSTE_LIQUIDADOS.getId(),vwFechaPeriodoConta.getIdPeriodo());
			
			if(!asientosListaContabilidad.isEmpty()){
				for (AsientosContables element : asientosListaContabilidad) {
					idContabilidadElmina = element.getContabilidad().getIdContabilidad();
					break;
				}
				
			}
			
			if(idContabilidadElmina != null){
				List<AsientosContables> asientosLista = (List<AsientosContables>) findByProperties
				(AsientosContables.class, "  catCuentasContables.idCuenta in ("+cuentasElimina+") and operaciones.idOper in ("+idOperElimina+") and catTransacciones.idTransaccion = ? and contabilidad.idContabilidad = ? ",Transaccion.AJUSTE_LIQUIDADOS.getId(),idContabilidadElmina);
				if(!asientosLista.isEmpty()){
					for (AsientosContables element : asientosLista) {
						
						RelAsientosSci relAsientosSci = 
							(RelAsientosSci) findUniqueByProperties(RelAsientosSci.class, 
									"idContable = ? ", element.getIdContable());
						
						if(relAsientosSci != null){
							eliminar(relAsientosSci);
						}
						
						eliminar(element);
						
						Long subIdentificador  = null;
						if(element != null){
							if(element.getFmatfTCatSubidentificador() != null){
								if(element.getFmatfTCatSubidentificador().getIdSub() != null){
									subIdentificador = new Long(element.getFmatfTCatSubidentificador().getIdSub());
								}
							}
						}
						
						Long idTiporeferencia  = null;
						if(element != null){
							if(element.getCatTiposReferencia() != null){
								if(element.getCatTiposReferencia().getIdTipoReferencia() != null){
									idTiporeferencia = new Long(element.getCatTiposReferencia().getIdTipoReferencia());
								}
							}
						}

						String reverso = null;
						if(element.getReverso() != null){
							reverso = element.getReverso().toString();
						}

						guardarEnBitacora(element.getIdContable(), element.getImporte(), element.getNaturaleza(), element.getOperaciones().getIdOper(), element.getCatCuentasContables().getIdCuenta(), element.getReferencia(), element.getNumeroRecibo(), element.getCatTransacciones().getIdTransaccion(), 
								idTiporeferencia, reverso, element.getContabilidad().getIdContabilidad(), subIdentificador, TipoProcesoBitacoraContabilidadManual.REMOVER_MASIVO_SANEAMIENTO_LIQUIDADOS.getDescripcion(), new Date(),idUsuario);

					}
				}else{
					return "no hay contable que remover..";
				}
				return "Se removio correctamente para saneamiento liquidados..";					
			}else{
				return "no hay registros que remover en saneamiento liquidados..";
				
			}

			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarSaneamientoLiquidadosMasivo");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#guardarSaneamientoVigentesVencidos(java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	public void guardarSaneamientoVigentesVencidos(Long idCuentaSaneaVencidos,String tipoReferencia
			,String importeDinero,String naturaleza, String reciboConta, String referencia, String reverso,Long idTransaccion, Long idSubidentificador
			,Long idOper,  Long idUsuario) throws FinanMadridException {
		try {
			
			Long idContableNuevo =null;
			idContableNuevo = getMaxID(AsientosContables.class, "idContable");
			
			Long idContabilidadElmina = null;
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			
			List<AsientosContables> asientosListaContabilidad = (List<AsientosContables>) findByProperties
			(AsientosContables.class, "catTransacciones.idTransaccion in ("+Transaccion.AJUSTE_VIG_VEN.getId()+","+Transaccion.AJUSTE_FALLIDOS.getId()+","+Transaccion.AJUSTE_LIQUIDADOS.getId()+") and contabilidad.catPeriodosContables.idPeriodo = ? order by idContable desc  ",vwFechaPeriodoConta.getIdPeriodo());
			
			if(!asientosListaContabilidad.isEmpty()){
				for (AsientosContables element : asientosListaContabilidad) {
					idContabilidadElmina = element.getContabilidad().getIdContabilidad();
					break;
				}
				
			}
			
			AsientosContables asientosContables = new AsientosContables();
			asientosContables.setCatCuentasContables(new CatCuentasContables(idCuentaSaneaVencidos));
			
			if(!"".equals(referencia.trim())){
				asientosContables.setCatTiposReferencia(new CatTiposReferencia(Parser.mkLong(tipoReferencia.trim())));
			}
			
			asientosContables.setCatTransacciones(new CatTransacciones(Transaccion.AJUSTE_VIG_VEN.getId()));
			
			asientosContables.setContabilidad(new Contabilidad(idContabilidadElmina));
			
			asientosContables.setImporte(Parser.mkDouble(importeDinero.trim()));
			
			asientosContables.setNaturaleza(naturaleza.trim());
			
			if(!"".equals(reciboConta.trim())){
				asientosContables.setNumeroRecibo(Parser.mkLong(reciboConta.trim()));
			}
			
			asientosContables.setOperaciones(new Operaciones(idOper));
			
			if(!"".equals(referencia.trim())){
				asientosContables.setReferencia(Parser.mkLong(referencia.trim()));
			}
			
			asientosContables.setReverso(Parser.mkLong(reverso.trim()));
			
			if(idContabilidadElmina != null) {
					guardar(asientosContables);
					
					guardarEnBitacora(idContableNuevo, Parser.mkDouble(importeDinero.trim()), naturaleza.trim(), idOper, idCuentaSaneaVencidos, Parser.mkLong(referencia.trim()), Parser.mkLong(reciboConta.trim()), idTransaccion, 
							Parser.mkLong(tipoReferencia), reverso.trim(), idContabilidadElmina, idSubidentificador, TipoProcesoBitacoraContabilidadManual.INGRESO_INDIVIDUAL_SANEAMIENTO_VIGENTES_VENCIDOS.getDescripcion(),new Date(), idUsuario);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarSaneamientoVigentesVencidos");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#guardarSaneamientoLiquidados(java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	public void guardarSaneamientoLiquidados(Long idCuentaSaneaLiquidados,String tipoReferencia
			,String importeDinero,String naturaleza, String reciboConta, String referencia, String reverso,Long idTransaccion, Long idSubidentificador
			,Long idOper,  Long idUsuario) throws FinanMadridException {
		try {
			
			Long idContableNuevo =null;
			idContableNuevo = getMaxID(AsientosContables.class, "idContable");
			
			Long idContabilidadElmina = null;
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			
			List<AsientosContables> asientosListaContabilidad = (List<AsientosContables>) findByProperties
			(AsientosContables.class, "catTransacciones.idTransaccion in ("+Transaccion.AJUSTE_VIG_VEN.getId()+","+Transaccion.AJUSTE_FALLIDOS.getId()+","+Transaccion.AJUSTE_LIQUIDADOS.getId()+") and contabilidad.catPeriodosContables.idPeriodo = ? order by idContable desc  ",vwFechaPeriodoConta.getIdPeriodo());
			
			if(!asientosListaContabilidad.isEmpty()){
				for (AsientosContables element : asientosListaContabilidad) {
					idContabilidadElmina = element.getContabilidad().getIdContabilidad();
					break;
				}
				
			}
			
			AsientosContables asientosContables = new AsientosContables();
			asientosContables.setCatCuentasContables(new CatCuentasContables(idCuentaSaneaLiquidados));
			
			if(!"".equals(tipoReferencia.trim())){
				asientosContables.setCatTiposReferencia(new CatTiposReferencia(Parser.mkLong(tipoReferencia.trim())));
			}
			
			asientosContables.setCatTransacciones(new CatTransacciones(Transaccion.AJUSTE_LIQUIDADOS.getId()));
			
			asientosContables.setContabilidad(new Contabilidad(idContabilidadElmina));
			
			asientosContables.setImporte(Parser.mkDouble(importeDinero.trim()));
			
			asientosContables.setNaturaleza(naturaleza.trim());
			
			if(!"".equals(reciboConta.trim())){
				asientosContables.setNumeroRecibo(Parser.mkLong(reciboConta.trim()));
			}
			
			asientosContables.setOperaciones(new Operaciones(idOper));
			
			if(!"".equals(referencia.trim())){
				asientosContables.setReferencia(Parser.mkLong(referencia.trim()));
			}
			
			asientosContables.setReverso(Parser.mkLong(reverso.trim()));
			
			
			if(idContabilidadElmina != null) {
				
				guardar(asientosContables);
				
				
				guardarEnBitacora(idContableNuevo, Parser.mkDouble(importeDinero.trim()), naturaleza.trim(), idOper, idCuentaSaneaLiquidados, Parser.mkLong(referencia.trim()), Parser.mkLong(reciboConta.trim()), idTransaccion, 
						Parser.mkLong(tipoReferencia), reverso.trim(), idContabilidadElmina, idSubidentificador, TipoProcesoBitacoraContabilidadManual.INGRESO_INDIVIDUAL_SANEAMIENTO_LIQUIDADOS.getDescripcion(), new Date(),idUsuario);
				
			}

			
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarSaneamientoLiquidados");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#guardarSaneamientoFallidos(java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	public void guardarSaneamientoFallidos(Long idCuentaSaneaFallidos,String tipoReferencia
			,String importeDinero,String naturaleza, String reciboConta, String referencia, String reverso,Long idTransaccion, Long idSubidentificador
			,Long idOper,  Long idUsuario) throws FinanMadridException {
		try {
			
			Long idContableNuevo =null;
			idContableNuevo = getMaxID(AsientosContables.class, "idContable");
			
			Long idContabilidadElmina = null;
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			
			List<AsientosContables> asientosListaContabilidad = (List<AsientosContables>) findByProperties
			(AsientosContables.class, "catTransacciones.idTransaccion in ("+Transaccion.AJUSTE_VIG_VEN.getId()+","+Transaccion.AJUSTE_FALLIDOS.getId()+","+Transaccion.AJUSTE_LIQUIDADOS.getId()+") and contabilidad.catPeriodosContables.idPeriodo = ? order by idContable desc  ",vwFechaPeriodoConta.getIdPeriodo());
			
			if(!asientosListaContabilidad.isEmpty()){
				for (AsientosContables element : asientosListaContabilidad) {
					idContabilidadElmina = element.getContabilidad().getIdContabilidad();
					break;
				}
				
			}
			
			AsientosContables asientosContables = new AsientosContables();
			asientosContables.setCatCuentasContables(new CatCuentasContables(idCuentaSaneaFallidos));
			
			if(!"".equals(tipoReferencia.trim())){
				asientosContables.setCatTiposReferencia(new CatTiposReferencia(Parser.mkLong(tipoReferencia.trim())));
			}
			
			asientosContables.setCatTransacciones(new CatTransacciones(Transaccion.AJUSTE_FALLIDOS.getId()));
			
			asientosContables.setContabilidad(new Contabilidad(idContabilidadElmina));
			
			asientosContables.setImporte(Parser.mkDouble(importeDinero.trim()));
			
			asientosContables.setNaturaleza(naturaleza.trim());
			
			if(!"".equals(reciboConta.trim())){
				asientosContables.setNumeroRecibo(Parser.mkLong(reciboConta.trim()));
			}
			
			asientosContables.setOperaciones(new Operaciones(idOper));
			
			if(!"".equals(referencia.trim())){
				asientosContables.setReferencia(Parser.mkLong(referencia.trim()));
			}
			
			asientosContables.setReverso(Parser.mkLong(reverso.trim()));
			
			if(idContabilidadElmina != null) {
				guardar(asientosContables);
			
				guardarEnBitacora(idContableNuevo, Parser.mkDouble(importeDinero.trim()), naturaleza.trim(), idOper, idCuentaSaneaFallidos, Parser.mkLong(referencia.trim()), Parser.mkLong(reciboConta.trim()), idTransaccion, 
						Parser.mkLong(referencia), reverso.trim(), idContabilidadElmina, idSubidentificador, TipoProcesoBitacoraContabilidadManual.INGRESO_INDIVIDUAL_SANEAMIENTO_FALLIDOS.getDescripcion(), new Date(),idUsuario);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarSaneamientoFallidos");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#eliminarAsiento(java.lang.Long, java.lang.Long)
	 */
	public String eliminarAsiento(Long idContableEliminar, Long idUsuario) throws FinanMadridException {
		try {
			
			VwFechaPeriodoConta vwFechaPeriodoConta = (VwFechaPeriodoConta) findUniqueByProperties(VwFechaPeriodoConta.class, "abierto = ? ", SiafaConstantes.ACTIVO);

			
			RelAsientosSci relAsientosSci = 
				(RelAsientosSci) findUniqueByProperties(RelAsientosSci.class, 
						"idContable = ? ", idContableEliminar);
			
			if(relAsientosSci != null){
				eliminar(relAsientosSci);
			}
			
			
			AsientosContables asientosContables = 
				(AsientosContables) findUniqueByProperties(AsientosContables.class, 
						"idContable = ? ", idContableEliminar);
			
			Contabilidad contabilidad = 
				(Contabilidad) findUniqueByProperties(Contabilidad.class, 
						"idContabilidad = ? ", asientosContables.getContabilidad().getIdContabilidad());
			
			
			if(vwFechaPeriodoConta.getIdPeriodo().equals(contabilidad.getCatPeriodosContables().getIdPeriodo())){
				
				if(asientosContables != null){
					eliminar(asientosContables);
					
					Long subIdentificador  = null;
					if(asientosContables != null){
						if(asientosContables.getFmatfTCatSubidentificador() != null){
							if(asientosContables.getFmatfTCatSubidentificador().getIdSub() != null){
								subIdentificador = new Long(asientosContables.getFmatfTCatSubidentificador().getIdSub());
							}
						}
					}
					
					Long idTiporeferencia  = null;
					if(asientosContables != null){
						if(asientosContables.getCatTiposReferencia() != null){
							if(asientosContables.getCatTiposReferencia().getIdTipoReferencia() != null){
								idTiporeferencia = new Long(asientosContables.getCatTiposReferencia().getIdTipoReferencia());
							}
						}
					}
					
					guardarEnBitacora(asientosContables.getIdContable(), asientosContables.getImporte(), asientosContables.getNaturaleza(), asientosContables.getOperaciones().getIdOper(), asientosContables.getCatCuentasContables().getIdCuenta(), asientosContables.getReferencia(), asientosContables.getNumeroRecibo(), asientosContables.getCatTransacciones().getIdTransaccion(), 
							idTiporeferencia, asientosContables.getReverso().toString(), asientosContables.getContabilidad().getIdContabilidad(), subIdentificador, TipoProcesoBitacoraContabilidadManual.REMOVER_INDIVIDUAL.getDescripcion(), new Date(),idUsuario);

					return "Se removio el contable correctamente..";
				}else{
					return "NO se removio el contable correctamente..";
				}
				
			}else{
				return "NO se removio el contable porque no es del periodo activo..";
			}
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarEliminandoAsiento");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadService#guardarAsientoIndividual(finanmadrid.persistencia.pojo.Contabilidad, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.Long)
	 */
	public void guardarAsientoIndividual(Contabilidad contabilidad, String idCuenta, String tipoReferencia, String idTransaccion,
			String importeDinero, String naturaleza, String reciboConta, Long idOper, String referencia,
			String reverso,String subidentificador, Long idUsuario) throws FinanMadridException {
		try {
			Long idContableNuevo =null;
			
			idContableNuevo = getMaxID(AsientosContables.class, "idContable");
			
			AsientosContables asientosContables = new AsientosContables();
			asientosContables.setCatCuentasContables(new CatCuentasContables(Parser.mkLong(idCuenta)));
			
			if(!"".equals(tipoReferencia)){
				asientosContables.setCatTiposReferencia(new CatTiposReferencia(Parser.mkLong(tipoReferencia.trim())));
			}
			
			if(!"".equals(idTransaccion)){
				asientosContables.setCatTransacciones(new CatTransacciones(Parser.mkLong(idTransaccion.trim())));
			}
			
			asientosContables.setContabilidad(contabilidad);
			
			asientosContables.setImporte(Parser.mkDouble(importeDinero.trim()));
			
			asientosContables.setNaturaleza(naturaleza.trim());
			
			if(!"".equals(reciboConta)){
				asientosContables.setNumeroRecibo(Parser.mkLong(reciboConta.trim()));
			}
			
			asientosContables.setOperaciones(new Operaciones(idOper));
			
			if(!"".equals(referencia)){
				asientosContables.setReferencia(Parser.mkLong(referencia.trim()));
			}
			
			if(!"".equals(subidentificador)){
				asientosContables.setFmatfTCatSubidentificador(new FmatfTCatSubidentificador(Parser.mkInteger(subidentificador.toString())));
			}
			asientosContables.setReverso(Parser.mkLong(reverso.trim()));
			
			guardar(asientosContables);
			
			guardarEnBitacora(idContableNuevo, Parser.mkDouble(importeDinero.trim()), naturaleza.trim(), idOper, Parser.mkLong(idCuenta), Parser.mkLong(referencia.trim()), Parser.mkLong(reciboConta.trim()), Parser.mkLong(idTransaccion.trim()), 
					Parser.mkLong(tipoReferencia), reverso.trim(), contabilidad.getIdContabilidad(), Parser.mkLong(subidentificador), TipoProcesoBitacoraContabilidadManual.INGRESO_INDIVIDUAL.getDescripcion(), new Date(),idUsuario);
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarAsientoIndividual");
		}
	}
	/**
	 * guarda en bitacora todos los movimientos de contabilidad manuales
	 * @param idContable
	 * @param importe
	 * @param naturaleza
	 * @param idOper
	 * @param idCuenta
	 * @param referencia
	 * @param numeroRecibo
	 * @param idTransaccion
	 * @param idTipoReferencia
	 * @param reverso
	 * @param idContabilidad
	 * @param idSubidentificador
	 * @param tipoBitacora
	 * @param fecha
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private void guardarEnBitacora(Long idContable, Double importe, String naturaleza,Long idOper,Long idCuenta,Long referencia,
			Long numeroRecibo,Long idTransaccion,Long idTipoReferencia,String reverso,Long idContabilidad,Long idSubidentificador,
			String tipoBitacora,Date fecha, Long idUsuario)throws FinanMadridException, ValidationException{
		try {

			FmatfTbitacoraContabilidadManual fmatfTbitacoraContabilidadManual = new FmatfTbitacoraContabilidadManual();
			
			fmatfTbitacoraContabilidadManual.setIdContable(idContable);
			fmatfTbitacoraContabilidadManual.setImporte(importe);
			fmatfTbitacoraContabilidadManual.setNaturaleza(naturaleza);
			fmatfTbitacoraContabilidadManual.setIdOper(idOper);
			fmatfTbitacoraContabilidadManual.setIdCuenta(idCuenta);
			fmatfTbitacoraContabilidadManual.setReferencia(referencia);
			fmatfTbitacoraContabilidadManual.setNumeroRecibo(numeroRecibo);
			fmatfTbitacoraContabilidadManual.setIdTransaccion(idTransaccion);
			fmatfTbitacoraContabilidadManual.setIdTipoReferencia(idTipoReferencia);
			if("1".equals(reverso)){
				fmatfTbitacoraContabilidadManual.setReverso(SiafaConstantes.UNO_LONG);
			}else if("2".equals(reverso)){
				fmatfTbitacoraContabilidadManual.setReverso(SiafaConstantes.DOS_LONG);
				
			}
			fmatfTbitacoraContabilidadManual.setIdContabilidad(idContabilidad);
			fmatfTbitacoraContabilidadManual.setIdSubidentificador(idSubidentificador);
			fmatfTbitacoraContabilidadManual.setTipoBitacora(tipoBitacora);
			fmatfTbitacoraContabilidadManual.setFecha(fecha);
			fmatfTbitacoraContabilidadManual.setCatUsuarios(new CatUsuarios(idUsuario));
			guardar(fmatfTbitacoraContabilidadManual);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","guardarEnBitacora");
		}
	}
	
	
	public void guardarVentaCarteraConfiguracionGeneral(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException{
		List<MasivoVentaCarteraBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			list = lectorExcelVentaCartera.leerExcelCobranza(ArchivosExcelHoja.MASIVO_VENTA_CARTERA,nombreArchivo, contenido, MasivoVentaCarteraBean.class, idUsuario, bitacora, new MasivoVentaCarteraValidador<MasivoVentaCarteraBean>(getSiafaDAO(), filterService));
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			Long propietario = SiafaConstantes.CERO_LONG;
			List<FmatfTCatPropietario> fmatfTCatPropietarioList = (List<FmatfTCatPropietario>) findByProperties(FmatfTCatPropietario.class, "idPropietario != ?  order by idPropietario desc ",SiafaConstantes.PropietarioMULTIVA);
			if(!fmatfTCatPropietarioList.isEmpty()) {
				for (FmatfTCatPropietario elementProp : fmatfTCatPropietarioList) {
					if(elementProp.getIdPropietario() != null) {
						propietario = elementProp.getIdPropietario();
					}
					break;
				}
			}
			
			if(SiafaConstantes.PropietarioMULTIVA.equals(propietario)) {
				propietario = propietario + SiafaConstantes.UNO_LONG;
			}
			
			CatParametros catParametrosReverso = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.ACTIVAR_REVERSO_VENTA_CARTERA);
			if("ACTIVO".equals(catParametrosReverso.getValor())) {
				propietario = SiafaConstantes.UNO_LONG;
			}
			
			CatParametros catParametrosCargaResta = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.RESTAR_PERIODO_CARGA_LAYOUT_VENTA_CARTERA);
			
			CatPeriodosContables catPeriodosContablesActivo = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			Long periodo = catPeriodosContablesActivo.getIdPeriodo()-Parser.mkLong(catParametrosCargaResta.getValor());
			
			for (MasivoVentaCarteraBean element : list) {
				try {
					Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, " to_number(numeroContrato) = ? ", new Long(element.getContrato()));
					if(operaciones != null) {
						if(operaciones.getFmatfTCatPropietario() != null) {
							if(operaciones.getFmatfTCatPropietario().getIdPropietario() != null) {
								
								operaciones.setFmatfTCatPropietario(new FmatfTCatPropietario(propietario));
								guardar(operaciones);
								
								FmatfThistoricoMensualReporte fmatfThistoricoMensualReporte = (FmatfThistoricoMensualReporte) findUniqueByProperties(FmatfThistoricoMensualReporte.class, "id.catPeriodosContables.idPeriodo = ? and id.operaciones.idOper = ? ", periodo,operaciones.getIdOper());
								
								if("ACTIVO".equals(catParametrosReverso.getValor())) {
									fmatfThistoricoMensualReporte.setVentaCarteraEstatus(null);
								}else {
									if(fmatfThistoricoMensualReporte != null) {
										fmatfThistoricoMensualReporte.setVentaCarteraEstatus("S");
									}
								}
								guardar(fmatfThistoricoMensualReporte);	
							}
						}
					}
				
			} catch (Exception e) {
				bitacora.restarExito();
				String mensaje = SiafaHandlerException.obtenerMensaje(e);
				Exception ex = new Exception("GENERAL - Contrato "+/*element.getContrato()*/""+" | "+ mensaje);
				bitacora.agregarMensajeError(ex, "Fila 0");
			}
			}
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ArchivoException e) {
			throw new FinanMadridException(e,e.getMessage());
		}catch (ValidationException e) {
			throw new FinanMadridException(e,e.getMessage());
		}
	}
	
	
	public void guardarPropietarioVentaCartera(final Long idPropietario, final String descripcion)throws FinanMadridException{
		try {
			FmatfTCatPropietario fmatfTCatPropietarioConsulta = (FmatfTCatPropietario) findUniqueByProperties(FmatfTCatPropietario.class, "idPropietario = ?  ", idPropietario);
			if(fmatfTCatPropietarioConsulta != null) {
				fmatfTCatPropietarioConsulta.setDescripcion(descripcion);
				guardar(fmatfTCatPropietarioConsulta);
			}else {
				FmatfTCatPropietario fmatfTCatPropietario = new FmatfTCatPropietario();
				fmatfTCatPropietario.setDescripcion(descripcion);
				fmatfTCatPropietario.setEstatus("S");
				fmatfTCatPropietario.setIdPropietario(idPropietario);
				
				Date fechaVenta = Parser.obtenerFechaFin(new Date());
				Date fechaInicioCartera = Parser.obtenerFechaEntrada(new Date()); 
				
				Calendar cal = Calendar.getInstance();
				cal.setTime(fechaVenta);
			    cal.set(Calendar.HOUR_OF_DAY, 0);
			    cal.set(Calendar.MINUTE, 0);
			    cal.set(Calendar.SECOND, 0);
			    cal.set(Calendar.MILLISECOND, 0);
				cal.add(Calendar.MONTH, -1);
				fechaVenta = cal.getTime();

				Calendar cal2 = Calendar.getInstance();
				cal2.setTime(fechaInicioCartera);
			    cal2.set(Calendar.HOUR_OF_DAY, 0);
			    cal2.set(Calendar.MINUTE, 0);
			    cal2.set(Calendar.SECOND, 0);
			    cal2.set(Calendar.MILLISECOND, 0);
				cal2.add(Calendar.MONTH, -1);
				fechaInicioCartera = cal2.getTime();
				
				fmatfTCatPropietario.setFechaVenta(fechaVenta);
				fmatfTCatPropietario.setFechaInicioCartera(fechaInicioCartera);
				guardar(fmatfTCatPropietario);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarPropietarioVentaCartera");
		}
	}
	
	public void guardarEditarNombrePropietario(final Long idPropietario, final String descripcion)throws FinanMadridException{
		try {
			FmatfTCatPropietario fmatfTCatPropietarioConsulta = (FmatfTCatPropietario) findUniqueByProperties(FmatfTCatPropietario.class, "idPropietario = ?  ", idPropietario);
			if(fmatfTCatPropietarioConsulta != null) {
				fmatfTCatPropietarioConsulta.setDescripcion(descripcion);
				guardar(fmatfTCatPropietarioConsulta);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarEditarNombrePropietario");
		}
	}
	
	public void guardarPropietarioParametros(final Long idPropietario)throws FinanMadridException{
		try {
			String cadenaPropietario = "";
			String incorporaPropietario = "";
			incorporaPropietario = ","+idPropietario;
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", "VENTAS_CIBANCO");
			if(!catParametros.getValor().contains(incorporaPropietario)) {
				cadenaPropietario = catParametros.getValor()+incorporaPropietario;
			}
			catParametros.setValor(cadenaPropietario);
			guardar(catParametros);
			
			parametrosSistemaManejador.actualizarSingleton();
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarPropietarioParametros");
		}
	}
	
	public void guardarReversoVentaCartera()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.ACTIVAR_REVERSO_VENTA_CARTERA);
			if("ACTIVO".equals(catParametros.getValor())) {
				catParametros.setValor("INACTIVO");
			}else if("INACTIVO".equals(catParametros.getValor())) {
				catParametros.setValor("ACTIVO");
			}
			guardar(catParametros);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarReversoVentaCartera");
		}
	}
	
	
	public void guardarCongeladoHistoricoReportesVentaCarterafinal(final List<SqlCarteraContable2> cuentasContratoList, final Long idPeriodo, final Long[ ] propietario)throws FinanMadridException{
		try {

			if(!cuentasContratoList.isEmpty()) {
				
				CatParametros catParametrosEprc = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.EPRC_VENTA_RESTAR_MESES_VENTA_CARTERA);
				
				CatPeriodosContables catPeriodosContablesActivo = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
				
				Long idPeriodoEprc =  catPeriodosContablesActivo.getIdPeriodo() - Parser.mkLong(catParametrosEprc.getValor());

				Date fechaServidor = new Date();
				
//				Long cont = 0L;
				
				for (SqlCarteraContable2 element : cuentasContratoList) {
					
//					cont++;
//					
//					if(cont >=10) {
//						break;
//					}
					

					System.out.println(element.getIdOper());
					
					FmatfThistoricoMensualReporte fmatfThistoricoMensualReporte = new FmatfThistoricoMensualReporte();
					
					fmatfThistoricoMensualReporte.setCapitalVencidoExigible(safeDouble(element.getCapVenEx()));
					fmatfThistoricoMensualReporte.setCapitalVencidoNoExigible(safeDouble(element.getCapVenNoEx()));

					fmatfThistoricoMensualReporte.setCapitalVigenteExigible(safeDouble(element.getCapVigEx()));
					fmatfThistoricoMensualReporte.setCapitalVigenteNoExigible(safeDouble(element.getCapVigNoEx()));

					fmatfThistoricoMensualReporte.setComisionApertura(safeDouble(element.getComAperXDev()));

					fmatfThistoricoMensualReporte.setComisionInteresDiferidoVencidoExigible(safeDouble(element.getComiIntVenEx()));
					fmatfThistoricoMensualReporte.setComisionInteresDiferidoVencidoNoExigible(safeDouble(element.getComiIntVenNoEx()));
					fmatfThistoricoMensualReporte.setComisionInteresDiferidoVigenteExigible(safeDouble(element.getComiIntVigEx()));
					fmatfThistoricoMensualReporte.setComisionInteresDiferidoVigenteNoExigible(safeDouble(element.getComiIntVigNoEx()));

					fmatfThistoricoMensualReporte.setComisionIvaDiferidoVencidoExigible(safeDouble(element.getComiIvaVenEx()));
					fmatfThistoricoMensualReporte.setComisionIvaDiferidoVencidoNoExigible(safeDouble(element.getComiIvaVenNoEx()));
					fmatfThistoricoMensualReporte.setComisionIvaDiferidoVigenteExigible(safeDouble(element.getComiIvaVigEx()));
					fmatfThistoricoMensualReporte.setComisionIvaDiferidoVigenteNoExigible(safeDouble(element.getComiIvaVigNoEx()));
										
					fmatfThistoricoMensualReporte.setFecha(fechaServidor);
					fmatfThistoricoMensualReporte.setId(new FmatfThistoricoMensualReporteId());
					fmatfThistoricoMensualReporte.getId().setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
					fmatfThistoricoMensualReporte.getId().setOperaciones(new Operaciones(element.getIdOper()));
					
					fmatfThistoricoMensualReporte.setInteresVencidoExigible(safeDouble(element.getIntVenEx()));
					fmatfThistoricoMensualReporte.setInteresVencidoNoExigible(safeDouble(element.getIntVenNoEx()));
					fmatfThistoricoMensualReporte.setInteresVigenteExigible(safeDouble(element.getIntVigEx()));
					fmatfThistoricoMensualReporte.setInteresVigenteNoExigible(safeDouble(element.getIntVigNoEx()));

					fmatfThistoricoMensualReporte.setIvaComisionApertura(safeDouble(element.getIvaComAperXDev()));

					fmatfThistoricoMensualReporte.setIvaVencidoExigible(safeDouble(element.getIvaVenEx()));
					fmatfThistoricoMensualReporte.setIvaVencidoNoExigible(safeDouble(element.getIvaVenNoEx()));
					fmatfThistoricoMensualReporte.setIvaVigenteExigible(safeDouble(element.getIvaVigEx()));
					fmatfThistoricoMensualReporte.setIvaVigenteNoExigible(safeDouble(element.getComiIvaVigNoEx()));
					
					
					fmatfThistoricoMensualReporte.setComisionPorCobrar(0.0);
					fmatfThistoricoMensualReporte.setIvaComisionPorCobrar(0.0);

					List<SqlComisionAperturaReporte> comisionAperturaList = comisionAperturaManejador.consultarProvisionComisionApertura(idPeriodo,propietario,null,element.getIdOper());
					if(!comisionAperturaList.isEmpty()) {
						for (SqlComisionAperturaReporte elementComisionApertura : comisionAperturaList) {
							
							Double comision = elementComisionApertura.getComisionPorCobrar();
							if (comision != null) {
								fmatfThistoricoMensualReporte.setComisionPorCobrar(comision);
							}
							
							Double ivaComision = elementComisionApertura.getIvaComisionPorCobrar();
							if (ivaComision != null) {
								fmatfThistoricoMensualReporte.setIvaComisionPorCobrar(ivaComision);
							}
						}
					}
					
					fmatfThistoricoMensualReporte.setFmatfCatSubEstatus(null);
					fmatfThistoricoMensualReporte.setMontoReserva(0.0);
					fmatfThistoricoMensualReporte.setDiasAtraso(0L);
					
					if("CONSUMO".equals(element.getTipoCartera())) {
						FmatfTEprcConsumo fmatfTEprcConsumo = (FmatfTEprcConsumo) findUniqueByProperties(FmatfTEprcConsumo.class, " idOper = ?  and idPeriodo = ? ", element.getIdOper(),idPeriodoEprc);
						if(fmatfTEprcConsumo != null) {
							if(fmatfTEprcConsumo.getEtapaActual() != null) {
								fmatfThistoricoMensualReporte.setFmatfCatSubEstatus(new FmatfCatSubEstatus(Long.valueOf(fmatfTEprcConsumo.getEtapaActual())));
							}
							Double montoReserva = fmatfTEprcConsumo.getMontoReserva();
							
							if(montoReserva != null) {
								fmatfThistoricoMensualReporte.setMontoReserva(montoReserva);
							}
							
							if(fmatfTEprcConsumo.getDiasAtraso()!= null) {
								fmatfThistoricoMensualReporte.setDiasAtraso(fmatfTEprcConsumo.getDiasAtraso().longValue());
							}
							
							
						}
					}else if("COMERCIAL".equals(element.getTipoCartera())) {
						FmatfTEprcComercial fmatfTEprcComercial = (FmatfTEprcComercial) findUniqueByProperties(FmatfTEprcComercial.class, " id.idOper = ?  and catPeriodosContables.idPeriodo = ? ", element.getIdOper(),idPeriodoEprc);
						if(fmatfTEprcComercial != null) {
							if(fmatfTEprcComercial.getEtapaActual() != null) {
								fmatfThistoricoMensualReporte.setFmatfCatSubEstatus(new FmatfCatSubEstatus(Long.valueOf(fmatfTEprcComercial.getEtapaActual())));
							}
							
							Double montoReserva = fmatfTEprcComercial.getMontoReserva();
							
							if(montoReserva!= null) {
								fmatfThistoricoMensualReporte.setMontoReserva(montoReserva);
							}
							
							if(fmatfTEprcComercial.getDiasAtraso()!= null) {
								fmatfThistoricoMensualReporte.setDiasAtraso(fmatfTEprcComercial.getDiasAtraso().longValue());
							}
							
						}
					}
					
					guardar(fmatfThistoricoMensualReporte);
				}
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardarReversoVentaCartera");
		}
	}
	
	private double safeDouble(BigDecimal bd) {
	    return (bd == null) ? 0.0 : bd.doubleValue();
	}
	
	public void eliminarCongeladoHistoricoReportesVentaCartera()throws FinanMadridException{
		try {
			CatPeriodosContables catPeriodosContablesActivo = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			
			List<FmatfThistoricoMensualReporte> fmatfThistoricoMensualReporteList = (List<FmatfThistoricoMensualReporte>) 
					findByProperties(FmatfThistoricoMensualReporte.class, "id.catPeriodosContables.idPeriodo = ? ",catPeriodosContablesActivo.getIdPeriodo());
			
			if(!fmatfThistoricoMensualReporteList.isEmpty()) {
				for (FmatfThistoricoMensualReporte element : fmatfThistoricoMensualReporteList) {
					if(element != null) {
						if(element.getId() != null) {
							if(element.getId().getCatPeriodosContables() != null) {
								if(element.getId().getCatPeriodosContables().getIdPeriodo() != null) {
									if(catPeriodosContablesActivo.getIdPeriodo().equals(element.getId().getCatPeriodosContables().getIdPeriodo())) {
										eliminar(element);
									}
								}
							}
						}
					}
				}
			}
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al eliminarCongeladoHistoricoReportesVentaCartera");
		}
	}
	
	public void eliminarPropietario(final Long idPropietario)throws FinanMadridException{
		try {
			FmatfTCatPropietario fmatfTCatPropietarioConsulta = (FmatfTCatPropietario) findUniqueByProperties(FmatfTCatPropietario.class, "idPropietario = ?  ", idPropietario);
			if(fmatfTCatPropietarioConsulta != null) {
				eliminar(fmatfTCatPropietarioConsulta);
			}
			
			String cadenaFinal = "";
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", "VENTAS_CIBANCO");
			cadenaFinal = catParametros.getValor().substring(0, catParametros.getValor().length() - 3);
			catParametros.setValor(cadenaFinal);
			guardar(catParametros);
			parametrosSistemaManejador.actualizarSingleton();
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar guardarEditarNombrePropietario");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setLectorExcelVentaCartera(LectorExcel<MasivoVentaCarteraBean> lectorExcelVentaCartera) {
		this.lectorExcelVentaCartera = lectorExcelVentaCartera;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setComisionAperturaManejador(ComisionAperturaManejador comisionAperturaManejador) {
		this.comisionAperturaManejador = comisionAperturaManejador;
	}
	
	public void setParametrosSistemaManejador(ParametrosSistemaService parametrosSistemaManejador) {
		this.parametrosSistemaManejador = parametrosSistemaManejador;
	}
	
}
