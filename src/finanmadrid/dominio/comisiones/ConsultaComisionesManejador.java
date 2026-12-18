package finanmadrid.dominio.comisiones;

import hildebrando.framework.util.hql.PagerBean;

import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.comision.CargaMasivaComisionistasBean;
import finanmadrid.beans.comision.PagoComisionImportesBean;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes.ContaAsiento;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.comisionistas.ComisionistasService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.ext.dao.VwConsultaComisionesExtDAO;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.procesos.comisiones.ComisionesPorOperacionSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.ComisionistaPorRfcOperacionSqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.cedida.ComisionCedidaCuentasContablesSqlFilter;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.CatFormasPago;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.RelComisionistaOperaciones;
import finanmadrid.persistencia.pojo.RelComisionistaOperacionesId;
import finanmadrid.persistencia.pojo.SqlComisionCedidaCuentasContables;
import finanmadrid.persistencia.pojo.SqlComisionesOperacion;
import finanmadrid.persistencia.pojo.VwComisionActual;
import finanmadrid.persistencia.pojo.VwConsultaComisiones;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author jbalderas
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class ConsultaComisionesManejador extends SiafaManejador implements ConsultaComisionesService{
	private FilterService filterService;
	private LectorExcel<CargaMasivaComisionistasBean> lectorExcel;	
	private ArchivosService archivosManejador;
	private ContabilidadService contabilidadManejador;
	private ImpuestosService impuestosManejador;
	@SuppressWarnings("unused")
	private ComisionistasService comisionistasManejador;
	private ConsultaPagoComisionesService consultaPagoComisionesManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ConsultaComisionesService#guardarRelacionComisionesConfiguracionGeneral(java.lang.String, java.io.InputStream, java.lang.Long, boolean)
	 */
	public void relacionComisionesConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException{
		List<CargaMasivaComisionistasBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			if(validadorOguardar){
				list = lectorExcel.leerExcelComision(ArchivosExcelHoja.CARGA_PAGO_COMISIONISTAS,nombreArchivo, contenido, CargaMasivaComisionistasBean.class, idUsuario, bitacora, new ComisionesValidador<CargaMasivaComisionistasBean>(getSiafaDAO(), filterService,"CARGA_PAGO_COMISIONISTAS"));
			}else{
				list = lectorExcel.leerExcelComision(ArchivosExcelHoja.CARGA_TEST_COMISIONISTAS,nombreArchivo, contenido, CargaMasivaComisionistasBean.class, idUsuario, bitacora, new ComisionesValidador<CargaMasivaComisionistasBean>(getSiafaDAO(), filterService,"CARGA_TEST_COMISIONISTAS"));
			}
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}

			int i = 1;
			
			
			for (CargaMasivaComisionistasBean element : list) {
				try {
					if(validadorOguardar){
						if(bitacora.getContErrores() == 0){
							
							
							consultaPagoComisionesManejador.ejecutarMasivoComisiones(element.getNumeroContrato(), element.getRfc().trim(), element.getCuenta(), validadorOguardar, cargaArchivo, element.getComisionAsignada(), new CatUsuarios(idUsuario));
							
//							guardarRelacionComisionistaOperacionMasivo(element.getNumeroContrato(),element.getRfc().trim(),element.getCuenta(),validadorOguardar);	
//
//							guardarAsignacionComisionistasMasivo(cargaArchivo
//									, element.getNumeroContrato(),element.getRfc().trim()
//									,element.getComisionAsignada(), new CatUsuarios(idUsuario),validadorOguardar);
//							
//							guardarPagoComisionMasivo(
//									cargaArchivo, element.getNumeroContrato(),element.getRfc().trim(),element.getComisionAsignada(), new CatUsuarios(idUsuario),validadorOguardar);	
							
							
						}
					}
					

					
				} catch (Exception e) {
					bitacora.restarExito();
					String mensaje = SiafaHandlerException.obtenerMensaje(e);
					Exception ex = new Exception("GENERAL - Contrato "+element.getNumeroContrato()+" | "+ mensaje);
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
			}
			
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar el pago de la comisión");
		}
	}
	
	
	/**
	 * 
	 * @param contrato
	 * @param rfcComisionista
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void guardarRelacionComisionistaOperacion(final String contrato, final String rfcComisionista) throws ValidationException,FinanMadridException {
		Long idComisionista = 0L;
		Long idOper = 0L;
		try {
			
			CatComisionistas catComisionistas = (CatComisionistas)findUniqueByProperties(CatComisionistas.class, "comRfc = ? ", rfcComisionista);
			idComisionista = catComisionistas.getIdComisionista();
			Operaciones operaciones = (Operaciones)findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", contrato);
			idOper =operaciones.getIdOper();
			
			
			RelComisionistaOperaciones relComisionistaOperaciones = (RelComisionistaOperaciones)findUniqueByProperties(RelComisionistaOperaciones.class, "id.catComisionistas.idComisionista = ? and id.operaciones.idOper = ? ", idComisionista, idOper);
 			if (relComisionistaOperaciones != null) {
				if (SiafaConstantes.NO_ACTIVO.equals(relComisionistaOperaciones.getActivo())) {
					relComisionistaOperaciones.setActivo(SiafaConstantes.ACTIVO);
					relComisionistaOperaciones.setFechaAsignacion(new Date());
				}
			} else {
				relComisionistaOperaciones = new RelComisionistaOperaciones(new RelComisionistaOperacionesId(idComisionista, idOper));
				relComisionistaOperaciones.setFechaAsignacion(new Date());
				relComisionistaOperaciones.setActivo(SiafaConstantes.ACTIVO);
			}
			guardar(relComisionistaOperaciones);
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar al comisionista " +idComisionista+" en la operación"+idOper);
		}
	}
	
	
	
	
	public void guardarRelacionComisionistaOperacionMasivo(final String contrato, final String rfcComisionista,final String cuenta, boolean validadorOguardar) throws ValidationException,FinanMadridException {
		Long idComisionista = 0L;
		Long idOper = 0L;
		try {
			
			CatComisionistas catComisionistas = (CatComisionistas)findUniqueByProperties(CatComisionistas.class, "comRfc = ? and numCuenta = ? and fmatfTEstatusComisionista.idEstatusComisionista = 1 ", rfcComisionista.trim(),cuenta.trim());
			idComisionista = catComisionistas.getIdComisionista();
			Operaciones operaciones = (Operaciones)findUniqueByProperties(Operaciones.class, "to_number(numeroContrato) = ? ", new Long(contrato));
			idOper =operaciones.getIdOper();
			
			
			RelComisionistaOperaciones relComisionistaOperaciones = (RelComisionistaOperaciones)findUniqueByProperties(RelComisionistaOperaciones.class, "id.catComisionistas.idComisionista = ? and id.operaciones.idOper = ? ", idComisionista, idOper);
 			if (relComisionistaOperaciones != null) {
				if (SiafaConstantes.NO_ACTIVO.equals(relComisionistaOperaciones.getActivo())) {
					relComisionistaOperaciones.setActivo(SiafaConstantes.ACTIVO);
					relComisionistaOperaciones.setFechaAsignacion(new Date());
				}
			} else {
				relComisionistaOperaciones = new RelComisionistaOperaciones(new RelComisionistaOperacionesId(idComisionista, idOper));
				relComisionistaOperaciones.setFechaAsignacion(new Date());
				relComisionistaOperaciones.setActivo(SiafaConstantes.ACTIVO);
			}
 			if(validadorOguardar){
 				fusionar(relComisionistaOperaciones);
 				flush();
 			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar al comisionista " +idComisionista+" en la operación"+idOper);
		}
	}
	
	
	/**
	 * 
	 * @param cargaArchivo
	 * @param numeroContrato
	 * @param rfc
	 * @param comision
	 * @param usuario
	 * @param validadorOguardar
	 * @throws FinanMadridException
	 */
	public void guardarPagoComisionMasivo(ArchivoCargado cargaArchivo, 
			String numeroContrato, String rfc, Double comision, CatUsuarios usuario
			, boolean validadorOguardar) throws FinanMadridException{
		try {
			
			Operaciones OperacionesInicial = (Operaciones) findUniqueByProperties(Operaciones.class, "to_number(numeroContrato) = ? ", new Long(numeroContrato));
			Long idOper = OperacionesInicial.getIdOper();
			
			ComisionistaPorRfcOperacionSqlFilter filter = new ComisionistaPorRfcOperacionSqlFilter(idOper, rfc);
			filter.setUniqueOperation(UniqueOperation.single());
			BigDecimal idComisionista = (BigDecimal) filterService.getUniqueResultBySqlFilter(filter);

			
			Operaciones operaciones = (Operaciones) findById(idOper,Operaciones.class);
			CatComisionistas comisionista = (CatComisionistas) findById(idComisionista.longValue(),CatComisionistas.class);
			RelComisionistaOperaciones relComisionistaOperacion = (RelComisionistaOperaciones) findById(new RelComisionistaOperacionesId(comisionista,operaciones),RelComisionistaOperaciones.class);
			
			Double importePagado = relComisionistaOperacion.getImporteAsignado();
			
			if (comision <= importePagado) {
				
				PagoComisiones pagoComisiones = new PagoComisiones();
				pagoComisiones.setRelComisionistaOperaciones(relComisionistaOperacion);
				pagoComisiones.setFechaPago(new Date());
				pagoComisiones.setAux(ContaAsiento.ORDINARIO.getId().byteValue());				
				pagoComisiones.setCatFormasPago(new CatFormasPago(1L));
				pagoComisiones.setImportePago(comision);
				
				if(validadorOguardar){
					fusionar(pagoComisiones);
					flush();
				}
				
				//guardarContaTransaccion422_103(pagoComisiones, comisionista, comision, idOper, validadorOguardar);
				PagoComisionImportesBean pagoComisionImportesBean = impuestosManejador.calcularImpuestosComisionista(idOper, new Date(), comisionista, comision);
				Long idPagoComision = 0L; 
				List<PagoComisiones> pagoComisionesLista = (List<PagoComisiones>) findByProperties(PagoComisiones.class, "relComisionistaOperaciones.id.catComisionistas.idComisionista = ? and relComisionistaOperaciones.id.operaciones.idOper = ? and aux= 1 and relComisionistaOperaciones.activo = 'S' ",comisionista.getIdComisionista(),idOper );
				for (PagoComisiones element : pagoComisionesLista) {
					idPagoComision = element.getIdPagoComision();
				}
				pagoComisionImportesBean.setIdPagoComision(idPagoComision);

				
				//pagoComisionImportesBean.setIdPagoComision(pagoComisiones.getIdPagoComision());
				
				if(validadorOguardar){
					contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)pagoComisionImportesBean, DireccionContable.ORDINARIO, Transaccion.PAGO_COMISION.getId());
				}
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar el pago de la comisión");
		}
	}
	
	
	public void guardarContaTransaccion422_103(PagoComisiones pagoComisiones,CatComisionistas comisionista,Double comision
			, Long idOper, boolean validadorOguardar)throws FinanMadridException, ValidationException {
		try{
			PagoComisionImportesBean pagoComisionImportesBean = impuestosManejador.calcularImpuestosComisionista(idOper, new Date(), comisionista, comision);
			Long idPagoComision = 0L; 
			List<PagoComisiones> pagoComisionesLista = (List<PagoComisiones>) findByProperties(PagoComisiones.class, "relComisionistaOperaciones.id.catComisionistas.idComisionista = ? and relComisionistaOperaciones.id.operaciones.idOper = ?  ",comisionista.getIdComisionista(),idOper );
			for (PagoComisiones element : pagoComisionesLista) {
				idPagoComision = element.getIdPagoComision();
			}
			pagoComisionImportesBean.setIdPagoComision(idPagoComision);
			
			if(validadorOguardar){
				contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)pagoComisionImportesBean, DireccionContable.ORDINARIO, Transaccion.PAGO_COMISION.getId());
			}
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar el pago de la comisión");
		}
		
	}
	
	
	/**
	 * 
	 * @param cargaArchivo
	 * @param numeroContrato
	 * @param rfc
	 * @param comision
	 * @param usuario
	 * @param validadorOguardar
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarAsignacionComisionistasMasivo(ArchivoCargado cargaArchivo, 
			String numeroContrato, String rfc, Double comision, CatUsuarios usuario, boolean validadorOguardar) 
	throws FinanMadridException, ValidationException {
		try {
			
			Operaciones OperacionesInicial = (Operaciones) findUniqueByProperties(Operaciones.class, "to_number(numeroContrato) = ? ", new Long(numeroContrato));
			Long idOper = OperacionesInicial.getIdOper();
			
			ComisionistaPorRfcOperacionSqlFilter filter = new ComisionistaPorRfcOperacionSqlFilter(idOper, rfc);
			filter.setUniqueOperation(UniqueOperation.single());
			BigDecimal idComisionista = (BigDecimal) filterService.getUniqueResultBySqlFilter(filter);

			
			
			Operaciones operacion = (Operaciones) findById(idOper,Operaciones.class);
			CatComisionistas comisionistas = (CatComisionistas) findById(idComisionista.longValue(),CatComisionistas.class);
			RelComisionistaOperaciones relComisionistaOperacion = (RelComisionistaOperaciones) findById(new RelComisionistaOperacionesId(comisionistas,operacion),RelComisionistaOperaciones.class);
			VwComisionActual vwComisionActual = (VwComisionActual) findById(idOper,VwComisionActual.class);
			Double difComision = comision - relComisionistaOperacion.getImporteAsignado(); 
			if (difComision != 0) {
				relComisionistaOperacion.setImporteAsignado(comision);
				if(validadorOguardar){
					fusionar(relComisionistaOperacion);
					flush();
				}
				
				//guardarContaTransaccion500(difComision, idOper, validadorOguardar);
				
				Double totalActual = vwComisionActual.getComisionActual() + difComision;
				
				ComisionCedidaCuentasContablesSqlFilter comisionCedidaSqlFilter = new ComisionCedidaCuentasContablesSqlFilter(idOper);
				comisionCedidaSqlFilter.setUniqueOperation(UniqueOperation.single());
				SqlComisionCedidaCuentasContables comisionCedidaReporte = (SqlComisionCedidaCuentasContables) filterService.getUniqueResultBySqlFilter(comisionCedidaSqlFilter);
				Double importeContable = 0.0;
				if (comisionCedidaReporte != null && comisionCedidaReporte.getComisionCedida() != null){
					importeContable =  totalActual - comisionCedidaReporte.getComisionCedida();
				} else {
					importeContable =  totalActual;
				}
				Operaciones guiable = new Operaciones(idOper); 
				guiable.setComisionCedida(importeContable);
				
				if(validadorOguardar){
					contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.FIXALTA_COMISIONES.getId(), Transaccion.FIXTRANS_COMISIONES.getId());	
				}
				
			}
			
			
		} 
//		catch (ValidationException e) {
//			throw e;
//		}
		catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();	
			throw new FinanMadridException("Error al elecutar renovacion de seguro");
		}
	}
	
	
	public void guardarContaTransaccion500(Double difComision
			, Long idOper, boolean validadorOguardar)throws FinanMadridException, ValidationException {
		
		try{
			VwComisionActual vwComisionActual = (VwComisionActual) findById(idOper,VwComisionActual.class);
			
			Double totalActual = vwComisionActual.getComisionActual() + difComision;
			
			ComisionCedidaCuentasContablesSqlFilter comisionCedidaSqlFilter = new ComisionCedidaCuentasContablesSqlFilter(idOper);
			comisionCedidaSqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlComisionCedidaCuentasContables comisionCedidaReporte = (SqlComisionCedidaCuentasContables) filterService.getUniqueResultBySqlFilter(comisionCedidaSqlFilter);
			Double importeContable = 0.0;
			if (comisionCedidaReporte != null && comisionCedidaReporte.getComisionCedida() != null){
				importeContable =  totalActual - comisionCedidaReporte.getComisionCedida();
			} else {
				importeContable =  totalActual;
			}
			Operaciones guiable = new Operaciones(idOper); 
			guiable.setComisionCedida(importeContable);
			
			if(validadorOguardar){
				contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.FIXALTA_COMISIONES.getId(), Transaccion.FIXTRANS_COMISIONES.getId());	
			}
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar el pago de la comisión");
		}
		
	}
	
	
	
	public void guardarComisionAsignadaLote(final long  idOper, final long idComisionista, final double comision) throws FinanMadridException {
		try {
			Operaciones operacion = (Operaciones) findById(idOper,Operaciones.class);
			CatComisionistas comisionistas = (CatComisionistas) findById(idComisionista,CatComisionistas.class);
			RelComisionistaOperaciones relComisionistaOperacion = (RelComisionistaOperaciones) findById(new RelComisionistaOperacionesId(comisionistas,operacion),RelComisionistaOperaciones.class);
			VwComisionActual vwComisionActual = (VwComisionActual) findById(idOper,VwComisionActual.class);
			Double difComision = comision - relComisionistaOperacion.getImporteAsignado(); 
			if (difComision != 0) {
				relComisionistaOperacion.setImporteAsignado(comision);
				guardar(relComisionistaOperacion);
				Double totalActual = vwComisionActual.getComisionActual() + difComision;
				
				ComisionCedidaCuentasContablesSqlFilter comisionCedidaSqlFilter = new ComisionCedidaCuentasContablesSqlFilter(idOper);
				comisionCedidaSqlFilter.setUniqueOperation(UniqueOperation.single());
				SqlComisionCedidaCuentasContables comisionCedidaReporte = (SqlComisionCedidaCuentasContables) filterService.getUniqueResultBySqlFilter(comisionCedidaSqlFilter);
				Double importeContable = 0.0;
				if (comisionCedidaReporte != null && comisionCedidaReporte.getComisionCedida() != null){
					importeContable =  totalActual - comisionCedidaReporte.getComisionCedida();
				} else {
					importeContable =  totalActual;
				}
				Operaciones guiable = new Operaciones(idOper); 
				guiable.setComisionCedida(importeContable);
				contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.FIXALTA_COMISIONES.getId(), Transaccion.FIXTRANS_COMISIONES.getId());	
			}
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al guardar comision asignada");
		}
	}
	
	
	public PagerBean rptPages(VwConsultaComisiones consultaComisiones, Date fechaInicio, Date fechaFin) {
		Date[] fechas = new Date[2];
		if (fechaInicio != null){
			fechas[0] = Parser.mkDateIni(fechaInicio);
		}
		if (fechaFin != null){
			fechas[1] = Parser.mkDateFin(fechaFin);
		}
		VwConsultaComisionesExtDAO consulta = new VwConsultaComisionesExtDAO();
		return consulta.pagerFind(consultaComisiones, fechas);
	}

	@Override
	public Integer consultarComisionOperacionesTotal(SqlComisionesOperacion parametros, String fechaInicial, String fechaFinal) throws FinanMadridException {
		try {
			ComisionesPorOperacionSqlFilter sqlfilter = new ComisionesPorOperacionSqlFilter(parametros, fechaInicial, fechaFinal);
			sqlfilter.setUniqueOperation(UniqueOperation.count());
			return ((BigDecimal) filterService.getUniqueResultBySqlFilter(sqlfilter)).intValue();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error en la consulta de comisiones por operacion");
		}
	}
	
	
	@Override
	public List<SqlComisionesOperacion> consultarComisionOperacionesLista(SqlComisionesOperacion parametros, String fechaInicial, String fechaFinal, final int index, final int maxRows) throws FinanMadridException {
		try {
			ComisionesPorOperacionSqlFilter sqlfilter = new ComisionesPorOperacionSqlFilter(parametros, fechaInicial, fechaFinal);
			sqlfilter.setSort("op.fecha_activacion", SortDirection.DESCENDENTE);
			return (List<SqlComisionesOperacion>) filterService.findBySqlFilter(sqlfilter, index, maxRows);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error en la consulta de comisiones por operacion");
		}
	}

	@Override
	public List<SqlComisionesOperacion> consultarComisionOperacionesLista(SqlComisionesOperacion parametros, String fechaInicial, String fechaFinal) throws FinanMadridException {
		try {
			ComisionesPorOperacionSqlFilter sqlfilter = new ComisionesPorOperacionSqlFilter(parametros, fechaInicial, fechaFinal);
			sqlfilter.setSort("op.fecha_activacion", SortDirection.DESCENDENTE);
			return (List<SqlComisionesOperacion>) filterService.findBySqlFilter(sqlfilter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error en la consulta de comisiones por operacion");
		}
	}
	
	public void setLectorExcel(LectorExcel<CargaMasivaComisionistasBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setComisionistasManejador(
			ComisionistasService comisionistasManejador) {
		this.comisionistasManejador = comisionistasManejador;
	}


	public void setConsultaPagoComisionesManejador(
			ConsultaPagoComisionesService consultaPagoComisionesManejador) {
		this.consultaPagoComisionesManejador = consultaPagoComisionesManejador;
	}

	
	
	
	
}
