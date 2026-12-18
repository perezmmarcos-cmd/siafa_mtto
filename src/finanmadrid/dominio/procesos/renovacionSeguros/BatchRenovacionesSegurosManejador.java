package finanmadrid.dominio.procesos.renovacionSeguros;

import java.io.InputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.procesos.renovacionesSeguros.AvisoRenovacionesSegurosBean;
import finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatFtNiveladaRangosCoberturas;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.seguros.FmatfTAvisoRenovaciones;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatEstatusPoliza;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguroId;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author DHERNANDEZ
 * @author MCHAVEZ
 * @author AMARROQUIN
 *
 */
public class BatchRenovacionesSegurosManejador extends SiafaManejador implements BatchRenovacionesSegurosService {
	
	private static Log log = LogFactory.getLog(RenovacionesSegurosManejador.class);
	
	private LectorExcel<RenovacionesSegurosBean> lectorExcel;
	private LectorExcel<AvisoRenovacionesSegurosBean> lectorAvisoExcel;	
	private ArchivosService archivosManejador;
	private RenovacionesSegurosService renovacionesSegurosManejador;
	private FilterService filterService;
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService#ejecutarCargaRenovacionesSeguros(java.lang.String, java.io.InputStream, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void cargaRenovacionesSeguros(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Cargando Bitacora de Archivos para Renovaciones...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			
			List<RenovacionesSegurosBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.RENOVACIONES_SEGUROS,nombreArchivo, contenido, RenovacionesSegurosBean.class, idUsuario, bitacora, new RenovacionesValidador<RenovacionesSegurosBean>(getSiafaDAO(), filterService) );
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			int i = 1;
			int total = list.size();
			
			for (RenovacionesSegurosBean element : list) {
				log.info(i +" de "+total+": "+element.getContrato() +"- "+element.getPoliza()); 
				try {
					
					Long idNivelado = null;
					Date fechaParametroRenovacionRetro = null;
					Date fechaFinArranque = null;
					String contrato = "";
					contrato = Parser.lpad(element.getContrato().trim(), '0', 13);
					Long idOper = (Long) findUniqueByProperties(Operaciones.class, UniqueOperation.max("idOper"), "numeroContrato = ? ", contrato);
					Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
					if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
						
						String busquedaTipoPoliza = "";
						
						if(TipoSeguro.AUTO.getId().equals(Parser.mkLong(element.getTipoPoliza().trim()))) {
							busquedaTipoPoliza = "seguroAutoActivo";
						}else if(TipoSeguro.VIDA.getId().equals(Parser.mkLong(element.getTipoPoliza().trim()))) {
							busquedaTipoPoliza = "seguroVidaActivo";
						}
						
						List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
								, "prospectoOperaciones.idProsOper = ? and "+busquedaTipoPoliza+" = 'N' ", prospectoOperaciones.getIdProsOper());
						
						if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
							for (FmatFtNiveladaRangosCoberturas elementRango : fmatFtNiveladaRangosCoberturasList) {
								
								Date fechaExigibilidadArranque = Parser.obtenerFechaRestandoOsumandoDias(elementRango.getFechaFinRangoArranque(),1);
								Date fechaExigibilidadTermino = Parser.obtenerFechaRestandoOsumandoDias(elementRango.getFechaFinRangoTermino(),1);
								String fechaExigibilidadArranqueCadena = Parser.shDate(fechaExigibilidadArranque);
								String fechaExigibilidadTerminoCadena = Parser.shDate(fechaExigibilidadTermino);
								
								if(element.getVigenciaInicial().trim().equals(fechaExigibilidadArranqueCadena) && element.getVigenciaFinal().trim().equals(fechaExigibilidadTerminoCadena)) {
									idNivelado = elementRango.getIdNiveladaRangos();
									fechaParametroRenovacionRetro = elementRango.getFechaInicialRangoArranque();
									fechaFinArranque = elementRango.getFechaFinRangoArranque();
									break;
								}
							}
						}
						
						Date fechaExigibilidad = Parser.obtenerFechaRestandoOsumandoDias(fechaFinArranque,1);
						String fechaServidorCadena = Parser.shDate(new Date());
						Date fechaServidor = Parser.mkDate(fechaServidorCadena);
						//int controlDias = Parser.mkDays(fechaServidor,fechaExigibilidad);
						
						int milisecondsByDay = 86400000;
						int controlDias = (int) ((fechaExigibilidad.getTime()-fechaServidor.getTime()) / milisecondsByDay);
						
						String fechaVigenciaMesAnteriorRetroCadena = Parser.shDate(fechaParametroRenovacionRetro); 
						
						if(controlDias >= 0) {
							renovacionesSegurosManejador.ejecutarRenovacionSeguro(cargaArchivo, element, new CatUsuarios(idUsuario),idNivelado);	
						}else if( controlDias < 0  ) {
							renovacionesSegurosManejador.ejecutarRenovacionSeguroRetro(cargaArchivo, element, new CatUsuarios(2686L),fechaVigenciaMesAnteriorRetroCadena,idNivelado);
						}
						
					}else{
						
						renovacionesSegurosManejador.ejecutarRenovacionSeguro(cargaArchivo, element, new CatUsuarios(idUsuario),idNivelado);	
					}
					
				} catch (Exception e) {
					bitacora.restarExito();
					String mensaje = SiafaHandlerException.obtenerMensaje(e);
					Exception ex = new Exception("GENERAL - Contrato "+element.getContrato()+" | "+ mensaje);
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
			}
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar ejecutarCargaRenovacionesSeguros.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService#ejecutarCargaRenovacionesSeguros(java.lang.String, java.io.InputStream, java.lang.Long)
	 */
	@Override
	public void cargaRenovacionesSegurosRetroactivo(String nombreArchivo, InputStream contenido, Long idUsuario, String fechaRetro) throws FinanMadridException, ValidationException {
		log.debug("Cargando Bitacora de Archivos para Renovaciones...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();

			List<RenovacionesSegurosBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.RENOVACIONES_SEGUROS,nombreArchivo, contenido, RenovacionesSegurosBean.class, idUsuario, bitacora, new RenovacionesValidador<RenovacionesSegurosBean>(getSiafaDAO(), filterService) );
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			int i = 1;
			int total = list.size();
			
			for (RenovacionesSegurosBean element : list) {
				log.info(i +" de "+total+": "+element.getContrato() +"- "+element.getPoliza()); 
				try {
					//TODO Agregar fecha a un nuevo método
					
					
					Long idNivelado = null;
					Date fechaParametroRenovacionRetro = null;
					Date fechaFinArranque = null;
					String contrato = "";
					contrato = Parser.lpad(element.getContrato().trim(), '0', 13);
					Long idOper = (Long) findUniqueByProperties(Operaciones.class, UniqueOperation.max("idOper"), "numeroContrato = ? ", contrato);
					Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
					if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
						
						
						String busquedaTipoPoliza = "";
						
						if(TipoSeguro.AUTO.getId().equals(Parser.mkLong(element.getTipoPoliza().trim()))) {
							busquedaTipoPoliza = "seguroAutoActivo";
						}else if(TipoSeguro.VIDA.getId().equals(Parser.mkLong(element.getTipoPoliza().trim()))) {
							busquedaTipoPoliza = "seguroVidaActivo";
						}
						
						List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
								, "prospectoOperaciones.idProsOper = ? and "+busquedaTipoPoliza+" = 'N' ", prospectoOperaciones.getIdProsOper());
						
						if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
							for (FmatFtNiveladaRangosCoberturas elementRango : fmatFtNiveladaRangosCoberturasList) {
								
								Date fechaExigibilidadArranque = Parser.obtenerFechaRestandoOsumandoDias(elementRango.getFechaFinRangoArranque(),1);
								Date fechaExigibilidadTermino = Parser.obtenerFechaRestandoOsumandoDias(elementRango.getFechaFinRangoTermino(),1);
								String fechaExigibilidadArranqueCadena = Parser.shDate(fechaExigibilidadArranque);
								String fechaExigibilidadTerminoCadena = Parser.shDate(fechaExigibilidadTermino);
								
								if(element.getVigenciaInicial().trim().equals(fechaExigibilidadArranqueCadena) && element.getVigenciaFinal().trim().equals(fechaExigibilidadTerminoCadena)) {
									idNivelado = elementRango.getIdNiveladaRangos();
									fechaParametroRenovacionRetro = elementRango.getFechaInicialRangoArranque();
									fechaFinArranque = elementRango.getFechaFinRangoArranque();
									break;
								}
							}
						}
						
						
						
						
					}

					

					
					
					renovacionesSegurosManejador.ejecutarRenovacionSeguroRetro(cargaArchivo, element, new CatUsuarios(idUsuario), fechaRetro,(idNivelado));	
				} catch (Exception e) {
					bitacora.restarExito();
					String mensaje = SiafaHandlerException.obtenerMensaje(e);
					Exception ex = new Exception("GENERAL - Contrato "+element.getContrato()+" | "+ mensaje);
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
			}
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar ejecutarCargaRenovacionesSeguros.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService#ejecutarCargaRenovacionesSeguros(java.lang.String, java.io.InputStream, java.lang.Long)
	 */
	@Override
	public void cargaAvisoRenovacionesSeguros(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Cargando Bitacora de Archivos para Aviso de Renovaciones...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();

			Long periodo = null;
			periodo = getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			
			//List<RenovacionesSegurosBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.RENOVACIONES_SEGUROS,nombreArchivo, contenido, RenovacionesSegurosBean.class, idUsuario, bitacora, new RenovacionesValidador<RenovacionesSegurosBean>(getSiafaDAO(), filterService) );
			//List<AvisoRenovacionesSegurosBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.AVISO_RENOVACIONES_SEGUROS,nombreArchivo, contenido, AvisoRenovacionesSegurosBean.class, idUsuario, bitacora );
			List<AvisoRenovacionesSegurosBean> list = lectorAvisoExcel.leerExcel(ArchivosExcelHoja.AVISO_RENOVACIONES_SEGUROS, nombreArchivo, contenido, AvisoRenovacionesSegurosBean.class, idUsuario, bitacora, new AvisoRenovacionesValidador<AvisoRenovacionesSegurosBean>(getSiafaDAO(), filterService));
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			int i = 1;
			int total = list.size();
			Long idAviso = null;
			
			for (AvisoRenovacionesSegurosBean element : list) {
				log.info(i +" de "+total+": "+element.getContrato() +"- "+element.getPoliza());
				try {
					// Guardar datos en la tabla 
					FmatfTAvisoRenovaciones aviso = new FmatfTAvisoRenovaciones();
					String contrato = "";
					int longitud = element.getContrato().trim().length();
					SimpleDateFormat sdf = new SimpleDateFormat("dd/mm/yyyy");
					idAviso = getMaxID(FmatfTAvisoRenovaciones.class, "idAviso");
					aviso.setIdAviso(idAviso);
					aviso.setIdPeriodo(periodo + 1);
					
					if(longitud < 13){
						contrato = Parser.lpad(element.getContrato().trim(), '0', 13);
						aviso.setContrato(contrato);
					}else{
						aviso.setContrato(element.getContrato());
					}
					
					aviso.setTipoPoliza(element.getTipoPoliza());
					aviso.setTipoAviso(1L);
					//aviso.setFechaAplicacion(sdf.format(new Date()));
					guardar(aviso);
				} catch (Exception e) {
					bitacora.restarExito();
					String mensaje = SiafaHandlerException.obtenerMensaje(e);
					Exception ex = new Exception("GENERAL - Contrato "+element.getContrato()+" | "+ mensaje);
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
			}
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar ejecutaraCargaAvisoRenovacionesSeguros.");
		}
	}
	
	/**
	 * @author MCHAVEZ
	 */
	@Override
	public void cargaRenovacionSeguroRetroactivo(RenovacionesSegurosBean renovacionesSegurosBean, Long idUsuario, Long recibo, String fechaAplicacion, String archivo) throws FinanMadridException, ValidationException {
		log.debug("Iniciando Incremento Retroactivo para Renovación de Seguros...");
		
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();

			List<RenovacionesSegurosBean> list = new ArrayList<RenovacionesSegurosBean>();
			list.add(renovacionesSegurosBean);
			
			archivosManejador.guardarCargaArchivo(archivo+".xls", 0L, 0L, 52L, idUsuario);
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", archivo+".xls");
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}			
			
			int i = 1;
			int total = list.size();
			
			for (RenovacionesSegurosBean element : list) {
				log.info(i +" de "+total+": "+element.getContrato() +"- "+element.getPoliza()); 
				try {
					renovacionesSegurosManejador.ejecutarRenovacionSeguroRetroactivo(cargaArchivo, element, recibo, fechaAplicacion, new CatUsuarios(idUsuario));	
				} catch (Exception e) {
					bitacora.restarExito();
					String mensaje = SiafaHandlerException.obtenerMensaje(e);
					Exception ex = new Exception("GENERAL - Contrato "+element.getContrato()+" | "+ mensaje);
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
			}
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar cargaRenovacionSeguroRetroactivo.");
		}	
	
	}
	
	@Override
	public void cargaBitacoraRetroactivo(Long idUsuario, Long recibo, String contrato, String fechaAplicacion, String mensAnt, String mensAct, String plazoAnt, String plazoAct)
			throws FinanMadridException {
		
		log.debug("Iniciando Carga Bitacora Retroactivo...");
		String contract = "";
		contract = Parser.lpad(contrato.trim(), '0', 13);

		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", contract);

		try {
			SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
			Date appDate = formato.parse(fechaAplicacion);
			
			if(operaciones.getIdOper() != null){
				FmatfTBitAmortizaModifica bitacora = new FmatfTBitAmortizaModifica();
				bitacora.setCatUsuarios(new CatUsuarios(idUsuario));
				bitacora.setAmortizaciones(new Amortizaciones(recibo, operaciones.getIdOper()));
				bitacora.setMensualidad(new BigDecimal(mensAct));
				bitacora.setMensualidadAnt(new BigDecimal(mensAnt));
				bitacora.setPlazo(Long.parseLong(plazoAct));
				bitacora.setPlazoAnt(Long.parseLong(plazoAnt));
				bitacora.setFechaCreacion(appDate);
				guardar(bitacora);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar cargaBitacoraRetroactivo.");
		}
		
	}
	
	@Override
	public void actualizaBitacora(String txtIdBit, String txtMensAnt, String txtMensAct, String txtPlazoAnt, String txtPlazoAct, String txtRecibo) throws FinanMadridException {
		log.debug("Iniciando Actualización Bitacora...");
		//Buscar registro en Base de Datos
		FmatfTBitAmortizaModifica bam = new FmatfTBitAmortizaModifica();
		bam = (FmatfTBitAmortizaModifica)findById(Integer.valueOf(txtIdBit), FmatfTBitAmortizaModifica.class);
		
		try {
			//System.out.println("Hola: "+bam.getIdBitacora());
			bam.setMensualidad(new BigDecimal(txtMensAct));
			bam.setMensualidadAnt(new BigDecimal(txtMensAnt));
			bam.setPlazo(Long.parseLong(txtPlazoAct));
			bam.setPlazoAnt(Long.parseLong(txtPlazoAnt));
			if(txtRecibo != null) {
				bam.getAmortizaciones().getId().setIdOPer(bam.getAmortizaciones().getId().getOperaciones().getIdOper());
				bam.getAmortizaciones().getId().setNumeroRecibo(Long.parseLong(txtRecibo));
			}
			guardar(bam);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al actualizar actualizaBitacora.");
		}
		
	}
	
	@Override
	public void eliminaRenglonBitacora(Long idBitacora) throws FinanMadridException {
		log.debug("Iniciando Actualización Bitacora...");
		FmatfTBitAmortizaModifica bam = new FmatfTBitAmortizaModifica();
		bam = (FmatfTBitAmortizaModifica)findById(idBitacora.intValue(), FmatfTBitAmortizaModifica.class);
		try {
			if(bam != null ) {
				eliminar(bam);	
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al actualizar actualizaBitacora.");
		}
		
	}
	
	
	public void actualizaEstatusPoliza(Long idPolizaSeguro, Long idCatEstatusPoliza) throws FinanMadridException{
		
		log.debug("Inicianado actualiza estatus poliza...");
		
		FmatfTPolizaSeguros polizaSeguro = (FmatfTPolizaSeguros) findUniqueByProperties(FmatfTPolizaSeguros.class, "idPolizaSeguros = ? ", idPolizaSeguro);
		
		if(polizaSeguro != null){
			polizaSeguro.setFmatfTCatEstatusPoliza(new FmatfTCatEstatusPoliza(idCatEstatusPoliza));
			guardar(polizaSeguro);
		}
	}
	
	public void insertaReciboPoliza(String idOper, Long numeroRecibo, Long idPolizaSeguros) throws FinanMadridException{
		
		log.debug("Inicianado insertar recibo poliza...");
		
		String contract = "";
		contract = Parser.lpad(idOper.trim(), '0', 13);

		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", contract);		
		
		FmatfTPolizaSeguros polizaSeguro = (FmatfTPolizaSeguros) findUniqueByProperties(FmatfTPolizaSeguros.class, "idPolizaSeguros = ? ", idPolizaSeguros);
		
		if(polizaSeguro != null){
			FmatfTRelAmortizaSeguro relAmortiza = new FmatfTRelAmortizaSeguro();
			FmatfTRelAmortizaSeguroId idRelAmortiza = new FmatfTRelAmortizaSeguroId();
			idRelAmortiza.setIdOper(operaciones.getIdOper());
			idRelAmortiza.setNumeroRecibo(numeroRecibo);
			idRelAmortiza.setIdPolizaSeguros(idPolizaSeguros);
			relAmortiza.setId(idRelAmortiza);
			guardar(relAmortiza);
		}
	}
	
	@Override
	public List<FmatfTBitAmortizaModifica> consultaBitacoraRetroactivo(String contrato) throws FinanMadridException {
		log.debug("Iniciando Consulta Bitacora Retroactivo...");
		String contract = "";
		contract = Parser.lpad(contrato.trim(), '0', 13);

		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", contract);
		
		List<FmatfTBitAmortizaModifica> lstBitacora = new ArrayList<FmatfTBitAmortizaModifica>();
				
		if(operaciones.getIdOper() != null){
			lstBitacora = (List<FmatfTBitAmortizaModifica>) findByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ?", operaciones.getIdOper());
		}
		
		return lstBitacora;
		
	}	
	
	@Override
	public List<FmatfTPolizaSeguros> consultaPolizaSeguros(String contrato) throws FinanMadridException {
		log.debug("Iniciando Consulta Poliza Seguros...");
		String contract = "";
		contract = Parser.lpad(contrato.trim(), '0', 13);

		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", contract);
		
		List<FmatfTPolizaSeguros> lstPolizaSeguros = new ArrayList<FmatfTPolizaSeguros>();
				
		if(operaciones.getIdOper() != null){
			lstPolizaSeguros = (List<FmatfTPolizaSeguros>) findByProperties(FmatfTPolizaSeguros.class, "operaciones.idOper = ?", operaciones.getIdOper());
		}
		
		return lstPolizaSeguros;
		
	}
	
	@Override
	public List<FmatfTRelAmortizaSeguro> consultaReciboPolizas(String contrato) throws FinanMadridException {
		log.debug("Iniciando Consulta Poliza Seguros...");
		String contract = "";
		contract = Parser.lpad(contrato.trim(), '0', 13);

		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", contract);
		
		List<FmatfTRelAmortizaSeguro> lstPolizaSeguros = new ArrayList<FmatfTRelAmortizaSeguro>();
				
		if(operaciones.getIdOper() != null){
			lstPolizaSeguros = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ?", operaciones.getIdOper());
		}
		
		return lstPolizaSeguros;
		
	}
	
	public void setLectorExcel(LectorExcel<RenovacionesSegurosBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}

	public void setLectorAvisoExcel(LectorExcel<AvisoRenovacionesSegurosBean> lectorAvisoExcel) {
		this.lectorAvisoExcel = lectorAvisoExcel;
	}

	public void setRenovacionesSegurosManejador(RenovacionesSegurosService renovacionesSegurosManejador) {
		this.renovacionesSegurosManejador = renovacionesSegurosManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
