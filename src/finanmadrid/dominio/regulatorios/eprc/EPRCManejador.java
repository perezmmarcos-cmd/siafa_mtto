package finanmadrid.dominio.regulatorios.eprc;

import java.io.InputStream;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.eprc.MasivoMontoReservaBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.eprc.MasivoMontoReservaValidador;
import finanmadrid.dominio.regulatorios.calificacion.BatchCalificacionCarteraService;
import finanmadrid.dominio.regulatorios.eprc.comercial.BatchEPRCComercialService;
import finanmadrid.dominio.regulatorios.eprc.consumo.BatchEPRCConsumoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelCiConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoConsumo;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class EPRCManejador extends SiafaManejador implements EPRCService {
	private static Log log = LogFactory.getLog(EPRCManejador.class);
	
	private BatchEPRCConsumoService batchEPRCConsumoManejador; 
	private BatchEPRCComercialService batchEPRCComercialManejador;
	private BatchCalificacionCarteraService batchCalificacionCarteraManejador;
	
	
	private LectorExcel<MasivoMontoReservaBean> lectorExcelMontoReserva;	
	private FilterService filterService;
	private ArchivosService archivosManejador;


	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.EPRCService#ejecutarCalculoReservasYCalificacion(java.lang.Long)
	 */
	@Override
	public void ejecutarCalculoReservasYCalificacion(final Long idUsuario) throws FinanMadridException {
		log.debug("Ejecutando calculo de reservas y calificacion de cartera...");
		try {
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) findUniqueByProperty("abierto", SiafaConstantes.ACTIVO , CatPeriodosContables.class);
			
			Long idPeriodo = catPeriodosContables.getIdPeriodo();
//			saldoCierreManejador.actualizarSaldosCierre(idPeriodo);
//			batchEPRCConsumoManejador.generarCalculoEPRC(idPeriodo, idUsuario);
//			batchEPRCComercialManejador.generarCalculoEPRC(idPeriodo);
			batchCalificacionCarteraManejador.generarCalificacionCartera(idPeriodo, TipoCartera.CONSUMO.getId(), idUsuario,1L);
			batchCalificacionCarteraManejador.generarCalificacionCartera(idPeriodo, TipoCartera.COMERCIAL.getId(), idUsuario,1L);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al ejecutar calculo de reservas y calificacion de cartera");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.EPRCService#guardarMontoReservaConfiguracionGeneral(java.lang.String, java.io.InputStream, java.lang.Long, boolean)
	 */
	public void guardarMontoReservaConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException{
		List<MasivoMontoReservaBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			if(validadorOguardar){
				list = lectorExcelMontoReserva.leerExcelCobranza(ArchivosExcelHoja.MASIVO_MONTO_RESERVA_EPRC,nombreArchivo, contenido, MasivoMontoReservaBean.class, idUsuario, bitacora, new MasivoMontoReservaValidador<MasivoMontoReservaBean>(getSiafaDAO(), filterService,"MASIVO_MONTO_RESERVA_EPRC"));
			}else{
				list = lectorExcelMontoReserva.leerExcelCobranza(ArchivosExcelHoja.MASIVO_TEST_MONTO_RESERVA_EPRC,nombreArchivo, contenido, MasivoMontoReservaBean.class, idUsuario, bitacora, new MasivoMontoReservaValidador<MasivoMontoReservaBean>(getSiafaDAO(), filterService,"MASIVO_TEST_MONTO_RESERVA_EPRC"));
			}
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			int i = 1;
			for (MasivoMontoReservaBean element : list) {
				try {
					if(validadorOguardar){
						if(bitacora.getContErrores() == 0){
							
							Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, " to_number(numeroContrato) = ? ", new Long(element.getContrato()));
							CatPeriodosContables catPeriodosContablesActivo = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
							CatPeriodosContables catPeriodosContables = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "idPeriodo = ? ", catPeriodosContablesActivo.getIdPeriodo()-SiafaConstantes.UNO_LONG);

							if(operaciones != null) {

									Double montoReserva = Parser.mkDouble(element.getMontoReserva());	
								
									//VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, " idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
									//Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, " idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
															
									if(TipoCartera.COMERCIAL.getId().equals(operaciones.getFmatfTCatTiposCartera().getIdTipoCartera())){
										FmatfTEprcCibcoComercial fmatfTEprcCibcoComercial = (FmatfTEprcCibcoComercial) findUniqueByProperties(FmatfTEprcCibcoComercial.class, " operaciones.idOper = ?  and catPeriodosContables.idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContables.getIdPeriodo());
										if(fmatfTEprcCibcoComercial != null){
											fmatfTEprcCibcoComercial.setMontoReserva(montoReserva);
											guardar(fmatfTEprcCibcoComercial);
										}
									}else {
										
										
										if(new Long(39L).equals(operaciones.getFmatfTCatPropietario().getIdPropietario())) {
											
											FmatfTEprcBancoppelCiConsumo fmatfTEprcBancoppelCiConsumo = (FmatfTEprcBancoppelCiConsumo) findUniqueByProperties(FmatfTEprcBancoppelCiConsumo.class, " idOper = ?  and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContables.getIdPeriodo());
											if(fmatfTEprcBancoppelCiConsumo != null){
												fmatfTEprcBancoppelCiConsumo.setMontoReserva(montoReserva);
												guardar(fmatfTEprcBancoppelCiConsumo);
											}
											
											
										} else {
											
											FmatfTEprcCibcoConsumo fmatfTEprcCibcoConsumo = (FmatfTEprcCibcoConsumo) findUniqueByProperties(FmatfTEprcCibcoConsumo.class, " idOper = ?  and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContables.getIdPeriodo());
											if(fmatfTEprcCibcoConsumo != null){
												fmatfTEprcCibcoConsumo.setMontoReserva(montoReserva);
												guardar(fmatfTEprcCibcoConsumo);
											}
											
											
										}
										
									}
						  }
							
					}
				}
			} catch (Exception e) {
				bitacora.restarExito();
				String mensaje = SiafaHandlerException.obtenerMensaje(e);
				Exception ex = new Exception("GENERAL - Contrato "+/*element.getContrato()*/""+" | "+ mensaje);
				bitacora.agregarMensajeError(ex, "Fila 0");
			}
				i++;
			}
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ArchivoException e) {
			throw new FinanMadridException(e,e.getMessage());
		}catch (ValidationException e) {
			throw new FinanMadridException(e,e.getMessage());
		}
	}
	

	public void setBatchEPRCConsumoManejador(BatchEPRCConsumoService batchEPRCConsumoManejador) {
		this.batchEPRCConsumoManejador = batchEPRCConsumoManejador;
	}

	public void setBatchEPRCComercialManejador(BatchEPRCComercialService batchEPRCComercialManejador) {
		this.batchEPRCComercialManejador = batchEPRCComercialManejador;
	}

	public void setBatchCalificacionCarteraManejador(BatchCalificacionCarteraService batchCalificacionCarteraManejador) {
		this.batchCalificacionCarteraManejador = batchCalificacionCarteraManejador;
	}

	public void setLectorExcelMontoReserva(
			LectorExcel<MasivoMontoReservaBean> lectorExcelMontoReserva) {
		this.lectorExcelMontoReserva = lectorExcelMontoReserva;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}
	
}
