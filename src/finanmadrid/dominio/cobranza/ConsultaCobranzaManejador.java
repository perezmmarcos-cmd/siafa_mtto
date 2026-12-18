package finanmadrid.dominio.cobranza;

import java.io.InputStream;
import java.util.Date;
import java.util.List;

import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.cobranza.CargaMasivaCobranzaBean;
import finanmadrid.beans.cobranza.FallidosMasivaCobranzaBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCargaListasNegras;
import finanmadrid.constantes.ConstantesContable.CatalogoMinimoMapeadoEtapas;
import finanmadrid.constantes.ConstantesContable.MapeoCatProcesos;
import finanmadrid.constantes.ConstantesContable.SubEstatusMascara;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.autorizaciones.ConsultasAutorizacionesManejador;
import finanmadrid.dominio.comisiones.ComisionAperturaService;
import finanmadrid.dominio.reportes.credito.ReporteCarterasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatMinimo;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatProcesos;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.FmatfCatSubEstatus;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.FmatfTfallidosSubEstatus;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlCarteraContable2;
import finanmadrid.persistencia.pojo.SqlComisionAperturaReporte;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelCiConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcConsumo;
import finanmadrid.persistencia.servicios.FilterService;

public class ConsultaCobranzaManejador extends SiafaManejador implements ConsultaCobranzaService{
	private FilterService filterService;
	private LectorExcel<CargaMasivaCobranzaBean> lectorExcel;	
	private ArchivosService archivosManejador;
	private CobranzaConsultasService cobranzaConsultasManejador;

	private LectorExcel<FallidosMasivaCobranzaBean> lectorExcelFallidos;	
	
	private ReporteCarterasService reporteCarterasManejador;
	private ComisionAperturaService comisionAperturaManejador;
	//private CreditoManejador creditoManejador;
	private ConsultasAutorizacionesManejador consultasAutorizacionesManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.ConsultaCobranzaService#cobranzaConfiguracionGeneral(java.lang.String, java.io.InputStream, java.lang.Long, boolean)
	 */
	public void cobranzaConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException{
		List<CargaMasivaCobranzaBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			if(validadorOguardar){
				list = lectorExcel.leerExcelCobranza(ArchivosExcelHoja.MASIVO_COBRANZA,nombreArchivo, contenido, CargaMasivaCobranzaBean.class, idUsuario, bitacora, new CobranzaMasivoValidador<CargaMasivaCobranzaBean>(getSiafaDAO(), filterService,"MASIVO_COBRANZA"));
			}else{
				list = lectorExcel.leerExcelCobranza(ArchivosExcelHoja.MASIVO_TEST_COBRANZA,nombreArchivo, contenido, CargaMasivaCobranzaBean.class, idUsuario, bitacora, new CobranzaMasivoValidador<CargaMasivaCobranzaBean>(getSiafaDAO(), filterService,"MASIVO_TEST_COBRANZA"));
			}
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registro la carga de archivo en la base de datos");
			}
			int i = 1;
			for (CargaMasivaCobranzaBean element : list) {
				try {
					if(validadorOguardar){
						if(bitacora.getContErrores() == 0){
						
							Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, " to_number(numeroContrato) = ? ", new Long(element.getContrato().trim()));

							cobranzaConsultasManejador.guardarMasivoCobranza(operaciones.getIdOper()
												, element.getAccion()
												, element.getRespuesta()
									            , element.getSeguimiento()
									            , element.getUsuario()
									            , element.getObservacion()
									            ,element.getFechaGestion()
									            ,element.getFechaPromesa()
									            ,element.getMontoPromesa()
												);					
						}
					}
				} catch (Exception e) {
					bitacora.restarExito();
					String mensaje = SiafaHandlerException.obtenerMensaje(e);
					Exception ex = new Exception("GENERAL - Contrato "+element.getContrato()+" | "+ mensaje);
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
				System.out.println("contador: "+i);
			}
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar cobranzaConfiguracionGeneral");
		}
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.ConsultaCobranzaService#paseFallidoConfiguracionGeneral(java.lang.String, java.io.InputStream, java.lang.Long, boolean)
	 */
	@SuppressWarnings("unchecked")
	public void guardarPaseFallidoConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException{
		List<FallidosMasivaCobranzaBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			if(validadorOguardar){
				list = lectorExcelFallidos.leerExcelCobranza(ArchivosExcelHoja.MASIVO_FALLIDOS_COBRANZA,nombreArchivo, contenido, FallidosMasivaCobranzaBean.class, idUsuario, bitacora, new FallidosMasivoValidador<FallidosMasivaCobranzaBean>(getSiafaDAO(), filterService,"MASIVO_FALLIDOS"));
			}else{
				list = lectorExcelFallidos.leerExcelCobranza(ArchivosExcelHoja.MASIVO_TEST_FALIDOS_COBRANZA,nombreArchivo, contenido, FallidosMasivaCobranzaBean.class, idUsuario, bitacora, new FallidosMasivoValidador<FallidosMasivaCobranzaBean>(getSiafaDAO(), filterService,"MASIVO_TEST_FALLIDOS"));
			}
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registro la carga dearchivo en la base de datos");
			}
			int i = 1;
			for (FallidosMasivaCobranzaBean element : list) {
				try {
					if(validadorOguardar){
						if(bitacora.getContErrores() == 0){
						
							Long estatusAnterior = null;
							Long subEstatusNuevo = null;
							String validarTablaVerdad = "NO";
							Long procesoTraspaso = null;
							Double montoReserva = 0.0;
							Double diferenciaReservaVsSumaCapitalInteres = 0.0;
							Long determinaBusquedaReportea = 1L;
							Double sumaTotalInteresCapital = 0.0;
							Double sumaTotalIva = 0.0;
							Double sumaTotalInteres = 0.0;
							Double sumaTotalCapital = 0.0;
							Double comisionAperturaFinal = 0.0;
							Double comisionAperturaIvaFinal = 0.0;
							Double diferenciaReservaVsSumaCapitalInteresInvertido = 0.0;
							Double sumaTotalCapitalInteres = 0.0;
							
							Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, " to_number(numeroContrato) = ? ", new Long(element.getCredito()));
							ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, " idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
							CatPeriodosContables catPeriodosContablesActivo = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
							CatPeriodosContables catPeriodosContables = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "idPeriodo = ? ", catPeriodosContablesActivo.getIdPeriodo());
							CatPeriodosContables catPeriodosContablesReserva = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "idPeriodo = ? ", catPeriodosContablesActivo.getIdPeriodo()-SiafaConstantes.UNO_LONG);
							
							Long estatusMemoria = prospectoOperaciones.getCatStatusOperacion().getCveStatus();
							FmatfTfallidosSubEstatus fmatfTfallidosSubEstatus = new FmatfTfallidosSubEstatus();
							Long idFallidosSubEstatusMaximo =(Long) getMax(FmatfTfallidosSubEstatus.class,"idFallidosSubEstatus","operaciones.idOper = "+operaciones.getIdOper());
							List<FmatfTfallidosSubEstatus> fmatfTfallidosSubEstatusLista = (List<FmatfTfallidosSubEstatus>) findByProperties(FmatfTfallidosSubEstatus.class, "idFallidosSubEstatus = ? and catPeriodosContables.idPeriodo = ? ",idFallidosSubEstatusMaximo,catPeriodosContables.getIdPeriodo());

							if(operaciones != null) {

									if("Q".equals(element.getTipoFallido())){
										subEstatusNuevo = SubEstatusMascara.QUITA.getId();
									}else if("C".equals(element.getTipoFallido())){
										subEstatusNuevo = SubEstatusMascara.CASTIGO.getId();
									}else if("R".equals(element.getTipoFallido())){
										subEstatusNuevo = SubEstatusMascara.ROBO_IDENTIDAD.getId();
									}else if("E".equals(element.getTipoFallido())){
										subEstatusNuevo = SubEstatusMascara.ELIMINACION.getId();
									}else if("E1".equals(element.getTipoFallido())){
										subEstatusNuevo = SubEstatusMascara.ETAPA_1.getId();
									}else if("E2".equals(element.getTipoFallido())){
										subEstatusNuevo = SubEstatusMascara.ETAPA_2.getId();
									}else if("E3".equals(element.getTipoFallido())){
										subEstatusNuevo = SubEstatusMascara.ETAPA_3.getId();
									} 
									
									//VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, " idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
									//Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, " idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
															
									
									if(SiafaConstantes.PropietarioFNM.equals(operaciones.getFmatfTCatPropietario().getIdPropietario())){
										if(TipoCartera.COMERCIAL.getId().equals(operaciones.getFmatfTCatTiposCartera().getIdTipoCartera())){
											FmatfTEprcComercial fmatfTEprcComercial = (FmatfTEprcComercial) findUniqueByProperties(FmatfTEprcComercial.class, "  operaciones.idOper = ?  and catPeriodosContables.idPeriodo = ?   ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
											
											if(fmatfTEprcComercial != null){
												if(fmatfTEprcComercial.getEtapaActual() != null){
													estatusAnterior = fmatfTEprcComercial.getEtapaActual().longValue();
												}
												if(fmatfTEprcComercial.getMontoReserva() != null){
													montoReserva = fmatfTEprcComercial.getMontoReserva();
												}
											}
										}else {
											FmatfTEprcConsumo fmatfTEprcConsumo = (FmatfTEprcConsumo) findUniqueByProperties(FmatfTEprcConsumo.class, " idOper = ? and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
											
											if(fmatfTEprcConsumo != null){
												if(fmatfTEprcConsumo.getEtapaActual() != null){
													estatusAnterior = fmatfTEprcConsumo.getEtapaActual().longValue();
												}
												if(fmatfTEprcConsumo.getMontoReserva() != null){
													montoReserva = fmatfTEprcConsumo.getMontoReserva();
												}
											}
										}										
										
									}else if(new Long(39L).equals(operaciones.getFmatfTCatPropietario().getIdPropietario())) {
										
										FmatfTEprcBancoppelCiConsumo fmatfTEprcBancoppelCiConsumo = (FmatfTEprcBancoppelCiConsumo) findUniqueByProperties(FmatfTEprcBancoppelCiConsumo.class, " idOper = ? and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
										
										if(fmatfTEprcBancoppelCiConsumo != null){
											if(fmatfTEprcBancoppelCiConsumo.getEtapaActual() != null){
												estatusAnterior = fmatfTEprcBancoppelCiConsumo.getEtapaActual().longValue();
											}
											if(fmatfTEprcBancoppelCiConsumo.getMontoReserva() != null){
												montoReserva = fmatfTEprcBancoppelCiConsumo.getMontoReserva();
											}
										}
										
										
									}else if(new Long(40L).equals(operaciones.getFmatfTCatPropietario().getIdPropietario())) {
										
										FmatfTEprcBancoppelConsumo fmatfTEprcBancoppelConsumo = (FmatfTEprcBancoppelConsumo) findUniqueByProperties(FmatfTEprcBancoppelConsumo.class, " idOper = ? and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
										
										if(fmatfTEprcBancoppelConsumo != null){
											if(fmatfTEprcBancoppelConsumo.getEtapaActual() != null){
												estatusAnterior = fmatfTEprcBancoppelConsumo.getEtapaActual().longValue();
											}
											if(fmatfTEprcBancoppelConsumo.getMontoReserva() != null){
												montoReserva = fmatfTEprcBancoppelConsumo.getMontoReserva();
											}
										}
										
										
									}else{
										if(TipoCartera.COMERCIAL.getId().equals(operaciones.getFmatfTCatTiposCartera().getIdTipoCartera())){
											FmatfTEprcCibcoComercial fmatfTEprcCibcoComercial = (FmatfTEprcCibcoComercial) findUniqueByProperties(FmatfTEprcCibcoComercial.class, "  operaciones.idOper = ?  and catPeriodosContables.idPeriodo = ?   ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
											
											if(fmatfTEprcCibcoComercial != null){
												if(fmatfTEprcCibcoComercial.getEtapaActual() != null){
													estatusAnterior = fmatfTEprcCibcoComercial.getEtapaActual().longValue();
												}
												if(fmatfTEprcCibcoComercial.getMontoReserva() != null){
													montoReserva = fmatfTEprcCibcoComercial.getMontoReserva();
												}
											}
										}else {
											FmatfTEprcCibcoConsumo fmatfTEprcCibcoConsumo = (FmatfTEprcCibcoConsumo) findUniqueByProperties(FmatfTEprcCibcoConsumo.class, " idOper = ? and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
											
											if(fmatfTEprcCibcoConsumo != null){
												if(fmatfTEprcCibcoConsumo.getEtapaActual() != null){
													estatusAnterior = fmatfTEprcCibcoConsumo.getEtapaActual().longValue();
												}
												if(fmatfTEprcCibcoConsumo.getMontoReserva() != null){
													montoReserva = fmatfTEprcCibcoConsumo.getMontoReserva();
												}
											}
										}
										
									}
															
									montoReserva = Parser.round2(montoReserva);
									
									
									if(EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
											EstatusOperacion.VENCIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
										
										if(SubEstatusMascara.ELIMINACION.getId().equals(estatusAnterior) &&  SubEstatusMascara.QUITA.getId().equals(subEstatusNuevo) ){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ELIMINACION.getId().equals(estatusAnterior) &&  SubEstatusMascara.CASTIGO.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior) &&  SubEstatusMascara.QUITA.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior) &&  SubEstatusMascara.CASTIGO.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior) &&  SubEstatusMascara.ROBO_IDENTIDAD.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior) &&  SubEstatusMascara.QUITA.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior) &&  SubEstatusMascara.CASTIGO.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior) &&  SubEstatusMascara.ELIMINACION.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior) &&  SubEstatusMascara.ROBO_IDENTIDAD.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior) &&  SubEstatusMascara.QUITA.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior) &&  SubEstatusMascara.CASTIGO.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior) &&  SubEstatusMascara.ELIMINACION.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior) &&  SubEstatusMascara.ROBO_IDENTIDAD.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}
										
									}else if(EstatusOperacion.FALLIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
										
										Long idFallidosSubEstatusMaximoFallido =(Long) getMax(FmatfTfallidosSubEstatus.class,"idFallidosSubEstatus","operaciones.idOper = "+operaciones.getIdOper());
										List<FmatfTfallidosSubEstatus> fmatfTfallidosSubEstatusListaFallido = (List<FmatfTfallidosSubEstatus>) findByProperties(FmatfTfallidosSubEstatus.class, "idFallidosSubEstatus = ? order by idFallidosSubEstatus desc ",idFallidosSubEstatusMaximoFallido);
										
										if(!fmatfTfallidosSubEstatusListaFallido.isEmpty()){
											for (FmatfTfallidosSubEstatus elementActualiza : fmatfTfallidosSubEstatusListaFallido) {
												if(elementActualiza.getFmatfCatSubEstatus() != null){
													estatusAnterior = elementActualiza.getFmatfCatSubEstatus().getIdSubEstatus();
												}
												break;
											}
										}
										
										if(SubEstatusMascara.ELIMINACION.getId().equals(estatusAnterior) &&  SubEstatusMascara.QUITA.getId().equals(subEstatusNuevo) ){
											validarTablaVerdad = "SI";
										}else if(SubEstatusMascara.ELIMINACION.getId().equals(estatusAnterior) &&  SubEstatusMascara.CASTIGO.getId().equals(subEstatusNuevo)){
											validarTablaVerdad = "SI";
										}
										
									}
									
									

									
									if(SubEstatusMascara.QUITA.getId().equals(subEstatusNuevo)){
										procesoTraspaso = MapeoCatProcesos.TRASPASO_QUITA.getId();
									}else if(SubEstatusMascara.CASTIGO.getId().equals(subEstatusNuevo)){
										procesoTraspaso = MapeoCatProcesos.TRASPASO_CASTIGO.getId();
									}else if(SubEstatusMascara.ELIMINACION.getId().equals(subEstatusNuevo)){
										procesoTraspaso = MapeoCatProcesos.TRASPASO_ELIMINACION.getId();
									}else if(SubEstatusMascara.ROBO_IDENTIDAD.getId().equals(subEstatusNuevo)){
										procesoTraspaso = MapeoCatProcesos.TRASPASO_ROBO_IDENTIDAD.getId();
									}
									

									Long[ ] propietario = {operaciones.getFmatfTCatPropietario().getIdPropietario()};
									
									
									if( EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
											EstatusOperacion.VENCIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
									
									if("SI".equals(validarTablaVerdad)) {
										
										if( EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
												EstatusOperacion.VENCIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
													){
												
												determinaBusquedaReportea	= EstatusOperacionGrupos.CARTERA_VIVA.getClave();
										
										List<SqlCarteraContable2> cuentasContratoList = reporteCarterasManejador.generaReporteCarteraDiario(catPeriodosContables.getPeriodo(), operaciones.getFmatfTCatPropietario().getIdPropietario(),determinaBusquedaReportea,operaciones.getIdOper());
										if(!cuentasContratoList.isEmpty()){
											for (SqlCarteraContable2 element_mapeo : cuentasContratoList) {

												
												Double ivaIntereses = (element_mapeo.getIvaVigNoEx()==null?0.0:element_mapeo.getIvaVigNoEx().doubleValue()) + (element_mapeo.getIvaVigEx()==null?0.0:element_mapeo.getIvaVigEx().doubleValue()) + (element_mapeo.getIvaVenNoEx()==null?0.0:element_mapeo.getIvaVenNoEx().doubleValue())  + (element_mapeo.getIvaVenEx()==null?0.0:element_mapeo.getIvaVenEx().doubleValue()) + 
																	  (element_mapeo.getComiIvaVenEx()==null?0.0:element_mapeo.getComiIvaVenEx().doubleValue()) + (element_mapeo.getComiIvaVenNoEx()==null?0.0:element_mapeo.getComiIvaVenNoEx().doubleValue()) + (element_mapeo.getComiIvaVigEx()==null?0.0:element_mapeo.getComiIvaVigEx().doubleValue()) +(element_mapeo.getComiIvaVigNoEx()==null?0.0:element_mapeo.getComiIvaVigNoEx().doubleValue());
																
												
												
												sumaTotalInteres = 
												(element_mapeo.getIntVenEx()==null?0.0:element_mapeo.getIntVenEx().doubleValue()) + (element_mapeo.getIntVenNoEx()==null?0.0:element_mapeo.getIntVenNoEx().doubleValue()) +  (element_mapeo.getIntVigEx()==null?0.0:element_mapeo.getIntVigEx().doubleValue()) + (element_mapeo.getIntVigNoEx()==null?0.0:element_mapeo.getIntVigNoEx().doubleValue()) + 
														(element_mapeo.getComiIntVenEx()==null?0.0:element_mapeo.getComiIntVenEx().doubleValue()) + (element_mapeo.getComiIntVenNoEx()==null?0.0:element_mapeo.getComiIntVenNoEx().doubleValue()) +  (element_mapeo.getComiIntVigEx()==null?0.0:element_mapeo.getComiIntVigEx().doubleValue()) + (element_mapeo.getComiIntVigNoEx()==null?0.0:element_mapeo.getComiIntVigNoEx().doubleValue());

												sumaTotalCapital = (element_mapeo.getCapVenEx()==null?0.0:element_mapeo.getCapVenEx().doubleValue()) + (element_mapeo.getCapVenNoEx()==null?0.0:element_mapeo.getCapVenNoEx().doubleValue()) +  (element_mapeo.getCapVigEx()==null?0.0:element_mapeo.getCapVigEx().doubleValue()) + (element_mapeo.getCapVigNoEx()==null?0.0:element_mapeo.getCapVigNoEx().doubleValue());
												
												sumaTotalInteres = Parser.round2(sumaTotalInteres);
												sumaTotalCapital = Parser.round2(sumaTotalCapital);
												
												sumaTotalInteresCapital = (element_mapeo.getCapVenEx()==null?0.0:element_mapeo.getCapVenEx().doubleValue()) + (element_mapeo.getCapVenNoEx()==null?0.0:element_mapeo.getCapVenNoEx().doubleValue()) +  (element_mapeo.getCapVigEx()==null?0.0:element_mapeo.getCapVigEx().doubleValue()) + (element_mapeo.getCapVigNoEx()==null?0.0:element_mapeo.getCapVigNoEx().doubleValue()) +
														(element_mapeo.getIntVenEx()==null?0.0:element_mapeo.getIntVenEx().doubleValue()) + (element_mapeo.getIntVenNoEx()==null?0.0:element_mapeo.getIntVenNoEx().doubleValue()) +  (element_mapeo.getIntVigEx()==null?0.0:element_mapeo.getIntVigEx().doubleValue()) + (element_mapeo.getIntVigNoEx()==null?0.0:element_mapeo.getIntVigNoEx().doubleValue()) + 
																(element_mapeo.getComiIntVenEx()==null?0.0:element_mapeo.getComiIntVenEx().doubleValue()) + (element_mapeo.getComiIntVenNoEx()==null?0.0:element_mapeo.getComiIntVenNoEx().doubleValue()) +  (element_mapeo.getComiIntVigEx()==null?0.0:element_mapeo.getComiIntVigEx().doubleValue()) + (element_mapeo.getComiIntVigNoEx()==null?0.0:element_mapeo.getComiIntVigNoEx().doubleValue());
												
												sumaTotalInteresCapital = Parser.round2(sumaTotalInteresCapital);
												
												sumaTotalIva = 	(element_mapeo.getIvaVenEx()==null?0.0:element_mapeo.getIvaVenEx().doubleValue()) + (element_mapeo.getIvaVenNoEx()==null?0.0:element_mapeo.getIvaVenNoEx().doubleValue()) + (element_mapeo.getIvaVigEx()==null?0.0:element_mapeo.getIvaVigEx().doubleValue()) + (element_mapeo.getIvaVigNoEx()==null?0.0:element_mapeo.getIvaVigNoEx().doubleValue()) +
																	(element_mapeo.getComiIvaVenEx()==null?0.0:element_mapeo.getComiIvaVenEx().doubleValue())+ (element_mapeo.getComiIvaVenNoEx()==null?0.0:element_mapeo.getComiIvaVenNoEx().doubleValue())+(element_mapeo.getComiIvaVigEx()==null?0.0:element_mapeo.getComiIvaVigEx().doubleValue())+(element_mapeo.getComiIvaVigNoEx()==null?0.0:element_mapeo.getComiIvaVigNoEx().doubleValue());
												
												sumaTotalIva = Parser.round2(sumaTotalIva);
												
												sumaTotalCapitalInteres = sumaTotalInteres + sumaTotalCapital;
												sumaTotalCapitalInteres = Parser.round2(sumaTotalCapitalInteres);
												
												
												
												if(!fmatfTfallidosSubEstatusLista.isEmpty()){
															for (FmatfTfallidosSubEstatus elementActualiza : fmatfTfallidosSubEstatusLista) {
																elementActualiza.setCatStatusOperacion(new CatStatusOperacion(prospectoOperaciones.getCatStatusOperacion().getCveStatus()));
																elementActualiza.setCatProcesos(new CatProcesos(procesoTraspaso));
																elementActualiza.setFecha(new Date());
																elementActualiza.setCatPeriodosContables(new CatPeriodosContables(catPeriodosContables.getIdPeriodo()));
																elementActualiza.setOperaciones(new Operaciones(operaciones.getIdOper()));
																elementActualiza.setFmatfCatSubEstatus(new FmatfCatSubEstatus(subEstatusNuevo));
																elementActualiza.setFmatfCatSubEstatusAnterior(new FmatfCatSubEstatus(estatusAnterior));
																elementActualiza.setSumaTotalCapital(sumaTotalCapital);
																elementActualiza.setSumaTotalInteres(sumaTotalInteres);
																elementActualiza.setMontoReserva(montoReserva);
																elementActualiza.setIvaIntereses(ivaIntereses);
																
																if(SubEstatusMascara.ELIMINACION.getId().equals(subEstatusNuevo)) {
																	elementActualiza.setSumaCapitalInteresA((sumaTotalCapitalInteres));
																	elementActualiza.setCreditoIncobrableaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CREDITO_INCOBRABLE_A.getId())));
																	elementActualiza.setSumaCapitalInteresB((sumaTotalCapitalInteres*-1));
																	elementActualiza.setCreditoIncobrablebIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CREDITO_INCOBRABLE_B.getId())));
																}
																
															}
												}else{
													
											    	fmatfTfallidosSubEstatus.setCatStatusOperacion(new CatStatusOperacion(prospectoOperaciones.getCatStatusOperacion().getCveStatus()));
											    	fmatfTfallidosSubEstatus.setCatProcesos(new CatProcesos(procesoTraspaso));
											    	fmatfTfallidosSubEstatus.setFecha(new Date());
											    	fmatfTfallidosSubEstatus.setCatPeriodosContables(new CatPeriodosContables(catPeriodosContables.getIdPeriodo()));
											    	fmatfTfallidosSubEstatus.setOperaciones(new Operaciones(operaciones.getIdOper()));
											    	fmatfTfallidosSubEstatus.setFmatfCatSubEstatus(new FmatfCatSubEstatus(subEstatusNuevo));
											    	fmatfTfallidosSubEstatus.setFmatfCatSubEstatusAnterior(new FmatfCatSubEstatus(estatusAnterior));		
											    	fmatfTfallidosSubEstatus.setSumaTotalCapital(sumaTotalCapital);
											    	fmatfTfallidosSubEstatus.setSumaTotalInteres(sumaTotalInteres);
											    	fmatfTfallidosSubEstatus.setMontoReserva(montoReserva);
											    	fmatfTfallidosSubEstatus.setIvaIntereses(ivaIntereses);
													
													if(SubEstatusMascara.ELIMINACION.getId().equals(subEstatusNuevo)) {
														fmatfTfallidosSubEstatus.setSumaCapitalInteresA((sumaTotalCapitalInteres));
														fmatfTfallidosSubEstatus.setCreditoIncobrableaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CREDITO_INCOBRABLE_A.getId())));
														fmatfTfallidosSubEstatus.setSumaCapitalInteresB((sumaTotalCapitalInteres*-1));
														fmatfTfallidosSubEstatus.setCreditoIncobrablebIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CREDITO_INCOBRABLE_B.getId())));
													}
														
												}
																					
												
												if(!TipoCartera.COMERCIAL.getId().equals(operaciones.getFmatfTCatTiposCartera().getIdTipoCartera())){
														
														
														if(!fmatfTfallidosSubEstatusLista.isEmpty()){
															
															for (FmatfTfallidosSubEstatus elementActualiza : fmatfTfallidosSubEstatusLista) {
																elementActualiza.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(TipoCartera.CONSUMO.getId()));
																
																elementActualiza.setCapitalVigenteNoExigible((element_mapeo.getCapVigNoEx()==null?0.0:element_mapeo.getCapVigNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_3.getId()));
														    	}
														    
														    	elementActualiza.setCapitalVigenteExigible((element_mapeo.getCapVigEx()==null?0.0:element_mapeo.getCapVigEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_3.getId()));
														    	}

														    	elementActualiza.setCapitalVencidoNoExigible((element_mapeo.getCapVenNoEx()==null?0.0:element_mapeo.getCapVenNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_3.getId()));
														    	}

														    	elementActualiza.setCapitalVencidoExigible((element_mapeo.getCapVenEx()==null?0.0:element_mapeo.getCapVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setInteresVigenteNoExigible((element_mapeo.getIntVigNoEx()==null?0.0:element_mapeo.getIntVigNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}

														    	elementActualiza.setInteresVigenteExigible((element_mapeo.getIntVigEx()==null?0.0:element_mapeo.getIntVigEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	
														    	elementActualiza.setInteresVencidoNoExigible((element_mapeo.getIntVenNoEx()==null?0.0:element_mapeo.getIntVenNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    													    	
														    	elementActualiza.setInteresVencidoExigible((element_mapeo.getIntVenEx()==null?0.0:element_mapeo.getIntVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setIvaVigenteNoExigible((element_mapeo.getIvaVigNoEx()==null?0.0:element_mapeo.getIvaVigNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
														    	}

														    	elementActualiza.setIvaVigenteExigible((element_mapeo.getIvaVigEx()==null?0.0:element_mapeo.getIvaVigEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setIvaVencidoNoExigible((element_mapeo.getIvaVenNoEx()==null?0.0:element_mapeo.getIvaVenNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setIvaVencidoExigible((element_mapeo.getIvaVenEx()==null?0.0:element_mapeo.getIvaVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setComisionInteresDiferidoVigenteNoExigible((element_mapeo.getComiIntVenNoEx()==null?0.0:element_mapeo.getComiIntVenNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setComisionInteresDiferidoVigenteExigible((element_mapeo.getComiIntVigEx()==null?0.0:element_mapeo.getComiIntVigEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    											    	
														    	elementActualiza.setComisionInteresDiferidoVencidoNoExigible((element_mapeo.getComiIntVenEx()==null?0.0:element_mapeo.getComiIntVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setComisionInteresDiferidoVencidoExigible((element_mapeo.getComiIntVenEx()==null?0.0:element_mapeo.getComiIntVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	
														    	elementActualiza.setComisionIvaDiferidoVigenteNoExigible((element_mapeo.getComiIvaVigNoEx()==null?0.0:element_mapeo.getComiIvaVigNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setComisionIvaDiferidoVigenteExigible((element_mapeo.getComiIvaVigEx()==null?0.0:element_mapeo.getComiIvaVigEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	
														    	elementActualiza.setComisionIvaDiferidoVencidoNoExigible((element_mapeo.getComiIvaVenNoEx()==null?0.0:element_mapeo.getComiIvaVenNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setComisionIvaDiferidoVencidoExigible((element_mapeo.getComiIvaVenEx()==null?0.0:element_mapeo.getComiIvaVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	

														    	
														    	elementActualiza.setEprcProvision(sumaTotalInteresCapital * -1);
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setOtrosGastosDeTrabajoNoDeducibles(sumaTotalIva * -1);
														    	elementActualiza.setOtrosGastosDeTrabajoNoDeduciblesIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.SUMA_IVA_OTROS_GASTOS_DE_TRABAJO.getId()));
																
															}
																													
															
														}else{
															fmatfTfallidosSubEstatus.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(TipoCartera.CONSUMO.getId()));
															
													    	fmatfTfallidosSubEstatus.setCapitalVigenteNoExigible((element_mapeo.getCapVigNoEx()==null?0.0:element_mapeo.getCapVigNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
													    		fmatfTfallidosSubEstatus.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
													    		fmatfTfallidosSubEstatus.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
													    		fmatfTfallidosSubEstatus.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_3.getId()));
													    	}
													    
													    	fmatfTfallidosSubEstatus.setCapitalVigenteExigible((element_mapeo.getCapVigEx()==null?0.0:element_mapeo.getCapVigEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_3.getId()));
													    	}

													    	fmatfTfallidosSubEstatus.setCapitalVencidoNoExigible((element_mapeo.getCapVenNoEx()==null?0.0:element_mapeo.getCapVenNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_3.getId()));
													    	}

													    	fmatfTfallidosSubEstatus.setCapitalVencidoExigible((element_mapeo.getCapVenEx()==null?0.0:element_mapeo.getCapVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CAPITAL_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setInteresVigenteNoExigible((element_mapeo.getIntVigNoEx()==null?0.0:element_mapeo.getIntVigNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}

													    	fmatfTfallidosSubEstatus.setInteresVigenteExigible((element_mapeo.getIntVigEx()==null?0.0:element_mapeo.getIntVigEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	
													    	fmatfTfallidosSubEstatus.setInteresVencidoNoExigible((element_mapeo.getIntVenNoEx()==null?0.0:element_mapeo.getIntVenNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    													    	
													    	fmatfTfallidosSubEstatus.setInteresVencidoExigible((element_mapeo.getIntVenEx()==null?0.0:element_mapeo.getIntVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setIvaVigenteNoExigible((element_mapeo.getIvaVigNoEx()==null?0.0:element_mapeo.getIvaVigNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
													    	}

													    	fmatfTfallidosSubEstatus.setIvaVigenteExigible((element_mapeo.getIvaVigEx()==null?0.0:element_mapeo.getIvaVigEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setIvaVencidoNoExigible((element_mapeo.getIvaVenNoEx()==null?0.0:element_mapeo.getIvaVenNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setIvaVencidoExigible((element_mapeo.getIvaVenEx()==null?0.0:element_mapeo.getIvaVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteNoExigible((element_mapeo.getComiIntVenNoEx()==null?0.0:element_mapeo.getComiIntVenNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteExigible((element_mapeo.getComiIntVigEx()==null?0.0:element_mapeo.getComiIntVigEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    											    	
													    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoNoExigible((element_mapeo.getComiIntVenEx()==null?0.0:element_mapeo.getComiIntVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoExigible((element_mapeo.getComiIntVenEx()==null?0.0:element_mapeo.getComiIntVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	
													    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteNoExigible((element_mapeo.getComiIvaVigNoEx()==null?0.0:element_mapeo.getComiIvaVigNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteExigible((element_mapeo.getComiIvaVigEx()==null?0.0:element_mapeo.getComiIvaVigEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	
													    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoNoExigible((element_mapeo.getComiIvaVenNoEx()==null?0.0:element_mapeo.getComiIvaVenNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoExigible((element_mapeo.getComiIvaVenEx()==null?0.0:element_mapeo.getComiIvaVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	

													    	
													    	fmatfTfallidosSubEstatus.setEprcProvision(sumaTotalInteresCapital * -1);
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setOtrosGastosDeTrabajoNoDeducibles(sumaTotalIva * -1);
													    	fmatfTfallidosSubEstatus.setOtrosGastosDeTrabajoNoDeduciblesIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.SUMA_IVA_OTROS_GASTOS_DE_TRABAJO.getId()));
													    	
													    	
															
														}
														

													}else{
														
															if(!fmatfTfallidosSubEstatusLista.isEmpty()){
															
															for (FmatfTfallidosSubEstatus elementActualiza : fmatfTfallidosSubEstatusLista) {
																elementActualiza.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(TipoCartera.COMERCIAL.getId()));
																
																elementActualiza.setCapitalVigenteNoExigible((element_mapeo.getCapVigNoEx()==null?0.0:element_mapeo.getCapVigNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_3.getId()));
														    	}
														    
														    	elementActualiza.setCapitalVigenteExigible((element_mapeo.getCapVigEx()==null?0.0:element_mapeo.getCapVigEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_3.getId()));
														    	}

														    	elementActualiza.setCapitalVencidoNoExigible((element_mapeo.getCapVenNoEx()==null?0.0:element_mapeo.getCapVenNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_3.getId()));
														    	}

														    	elementActualiza.setCapitalVencidoExigible((element_mapeo.getCapVenEx()==null?0.0:element_mapeo.getCapVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setInteresVigenteNoExigible((element_mapeo.getIntVigNoEx()==null?0.0:element_mapeo.getIntVigNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}

														    	elementActualiza.setInteresVigenteExigible((element_mapeo.getIntVigEx()==null?0.0:element_mapeo.getIntVigEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	
														    	elementActualiza.setInteresVencidoNoExigible((element_mapeo.getIntVenNoEx()==null?0.0:element_mapeo.getIntVenNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    													    	
														    	elementActualiza.setInteresVencidoExigible((element_mapeo.getIntVenEx()==null?0.0:element_mapeo.getIntVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setIvaVigenteNoExigible((element_mapeo.getIvaVigNoEx()==null?0.0:element_mapeo.getIvaVigNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
														    	}

														    	elementActualiza.setIvaVigenteExigible((element_mapeo.getIvaVigEx()==null?0.0:element_mapeo.getIvaVigEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setIvaVencidoNoExigible((element_mapeo.getIvaVenNoEx()==null?0.0:element_mapeo.getIvaVenNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setIvaVencidoExigible((element_mapeo.getIvaVenEx()==null?0.0:element_mapeo.getIvaVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setComisionInteresDiferidoVigenteNoExigible((element_mapeo.getComiIntVenNoEx()==null?0.0:element_mapeo.getComiIntVenNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setComisionInteresDiferidoVigenteExigible((element_mapeo.getComiIntVigEx()==null?0.0:element_mapeo.getComiIntVigEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    											    	
														    	elementActualiza.setComisionInteresDiferidoVencidoNoExigible((element_mapeo.getComiIntVenEx()==null?0.0:element_mapeo.getComiIntVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setComisionInteresDiferidoVencidoExigible((element_mapeo.getComiIntVenEx()==null?0.0:element_mapeo.getComiIntVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	
														    	elementActualiza.setComisionIvaDiferidoVigenteNoExigible((element_mapeo.getComiIvaVigNoEx()==null?0.0:element_mapeo.getComiIvaVigNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setComisionIvaDiferidoVigenteExigible((element_mapeo.getComiIvaVigEx()==null?0.0:element_mapeo.getComiIvaVigEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	
														    	elementActualiza.setComisionIvaDiferidoVencidoNoExigible((element_mapeo.getComiIvaVenNoEx()==null?0.0:element_mapeo.getComiIvaVenNoEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setComisionIvaDiferidoVencidoExigible((element_mapeo.getComiIvaVenEx()==null?0.0:element_mapeo.getComiIvaVenEx().doubleValue()));
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
														    	}
														    	

														    	
														    	elementActualiza.setEprcProvision(sumaTotalInteresCapital * -1);
														    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    		elementActualiza.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_1.getId()));
														    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    		elementActualiza.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_2.getId()));
														    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    		elementActualiza.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_3.getId()));
														    	}
														    	
														    	elementActualiza.setOtrosGastosDeTrabajoNoDeducibles(sumaTotalIva * -1);
														    	elementActualiza.setOtrosGastosDeTrabajoNoDeduciblesIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.SUMA_IVA_OTROS_GASTOS_DE_TRABAJO.getId()));
																
															}
																													
															
														}else{
															fmatfTfallidosSubEstatus.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(TipoCartera.COMERCIAL.getId()));
															
													    	fmatfTfallidosSubEstatus.setCapitalVigenteNoExigible((element_mapeo.getCapVigNoEx()==null?0.0:element_mapeo.getCapVigNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
													    		fmatfTfallidosSubEstatus.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
													    		fmatfTfallidosSubEstatus.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
													    		fmatfTfallidosSubEstatus.setCapitalVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_3.getId()));
													    	}
													    
													    	fmatfTfallidosSubEstatus.setCapitalVigenteExigible((element_mapeo.getCapVigEx()==null?0.0:element_mapeo.getCapVigEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_3.getId()));
													    	}

													    	fmatfTfallidosSubEstatus.setCapitalVencidoNoExigible((element_mapeo.getCapVenNoEx()==null?0.0:element_mapeo.getCapVenNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_3.getId()));
													    	}

													    	fmatfTfallidosSubEstatus.setCapitalVencidoExigible((element_mapeo.getCapVenEx()==null?0.0:element_mapeo.getCapVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setCapitalVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CAPITAL_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setInteresVigenteNoExigible((element_mapeo.getIntVigNoEx()==null?0.0:element_mapeo.getIntVigNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}

													    	fmatfTfallidosSubEstatus.setInteresVigenteExigible((element_mapeo.getIntVigEx()==null?0.0:element_mapeo.getIntVigEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	
													    	fmatfTfallidosSubEstatus.setInteresVencidoNoExigible((element_mapeo.getIntVenNoEx()==null?0.0:element_mapeo.getIntVenNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    													    	
													    	fmatfTfallidosSubEstatus.setInteresVencidoExigible((element_mapeo.getIntVenEx()==null?0.0:element_mapeo.getIntVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setInteresVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setIvaVigenteNoExigible((element_mapeo.getIvaVigNoEx()==null?0.0:element_mapeo.getIvaVigNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
													    	}

													    	fmatfTfallidosSubEstatus.setIvaVigenteExigible((element_mapeo.getIvaVigEx()==null?0.0:element_mapeo.getIvaVigEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setIvaVencidoNoExigible((element_mapeo.getIvaVenNoEx()==null?0.0:element_mapeo.getIvaVenNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setIvaVencidoExigible((element_mapeo.getIvaVenEx()==null?0.0:element_mapeo.getIvaVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setIvaVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteNoExigible((element_mapeo.getComiIntVenNoEx()==null?0.0:element_mapeo.getComiIntVenNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteExigible((element_mapeo.getComiIntVigEx()==null?0.0:element_mapeo.getComiIntVigEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    											    	
													    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoNoExigible((element_mapeo.getComiIntVenEx()==null?0.0:element_mapeo.getComiIntVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoExigible((element_mapeo.getComiIntVenEx()==null?0.0:element_mapeo.getComiIntVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionInteresDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_INTERES_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	
													    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteNoExigible((element_mapeo.getComiIvaVigNoEx()==null?0.0:element_mapeo.getComiIvaVigNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteExigible((element_mapeo.getComiIvaVigEx()==null?0.0:element_mapeo.getComiIvaVigEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVigenteExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	
													    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoNoExigible((element_mapeo.getComiIvaVenNoEx()==null?0.0:element_mapeo.getComiIvaVenNoEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoExigible((element_mapeo.getComiIvaVenEx()==null?0.0:element_mapeo.getComiIvaVenEx().doubleValue()));
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setComisionIvaDiferidoVencidoExigibleIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_IVA_MAPEADO_ETAPA_3.getId()));
													    	}
													    	

													    	
													    	fmatfTfallidosSubEstatus.setEprcProvision(sumaTotalInteresCapital * -1);
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_1.getId()));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_2.getId()));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														    	fmatfTfallidosSubEstatus.setEprcProvisionIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_3.getId()));
													    	}
													    	
													    	fmatfTfallidosSubEstatus.setOtrosGastosDeTrabajoNoDeducibles(sumaTotalIva * -1);
													    	fmatfTfallidosSubEstatus.setOtrosGastosDeTrabajoNoDeduciblesIdMinimo(new CatMinimo(CatalogoMinimoMapeadoEtapas.SUMA_IVA_OTROS_GASTOS_DE_TRABAJO.getId()));
													    	
													    	
															
														}
													}
											}
										}
									
								    	
								    	
								    	
										List<SqlComisionAperturaReporte> comisionAperturaList = comisionAperturaManejador.consultarProvisionComisionApertura(catPeriodosContables.getIdPeriodo().longValue(),propietario,null,operaciones.getIdOper());
										if(!comisionAperturaList.isEmpty()){
											for (SqlComisionAperturaReporte element_mapeo : comisionAperturaList) {
												
												
												Double totalComisionApertura = (element_mapeo.getPendiente()==null?0.0:element_mapeo.getPendiente() .doubleValue()) + (element_mapeo.getComisionPorCobrar()==null?0.0:element_mapeo.getComisionPorCobrar().doubleValue());
												Double totalIvaComisionApertura =(element_mapeo.getIvaPendiente()==null?0.0:element_mapeo.getIvaPendiente().doubleValue()) + (element_mapeo.getIvaComisionPorCobrar()==null?0.0:element_mapeo.getIvaComisionPorCobrar().doubleValue());

												
												comisionAperturaFinal =  (element_mapeo.getComisionApertura()==null?0.0:element_mapeo.getComisionApertura().doubleValue()) - (element_mapeo.getTotalComisionCobrada()==null?0.0:element_mapeo.getTotalComisionCobrada().doubleValue());
												comisionAperturaFinal = Parser.round2(comisionAperturaFinal);

										    	comisionAperturaIvaFinal = (element_mapeo.getIvaApertura()==null?0.0:element_mapeo.getIvaApertura().doubleValue()) - (element_mapeo.getTotalIvaComisionCobrada()==null?0.0:element_mapeo.getTotalIvaComisionCobrada().doubleValue());
										    	comisionAperturaIvaFinal = Parser.round2(comisionAperturaIvaFinal);

										    	if(!TipoCartera.COMERCIAL.getId().equals(operaciones.getFmatfTCatTiposCartera().getIdTipoCartera())){

													
													
													if(!fmatfTfallidosSubEstatusLista.isEmpty()){
														for (FmatfTfallidosSubEstatus elementActualiza : fmatfTfallidosSubEstatusLista) {
															
															elementActualiza.setTotalComisionApertura(totalComisionApertura);
															elementActualiza.setTotalIvaComisionApertura(totalIvaComisionApertura);
															elementActualiza.setComisionPorApertura(comisionAperturaFinal);

															if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
													    		elementActualiza.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_1.getId())));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
													    		elementActualiza.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_2.getId())));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
													    		elementActualiza.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_3.getId())));
													    	}
															
													    	
													    	elementActualiza.setIvaPorApertura(comisionAperturaIvaFinal);
													    	
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
													    		elementActualiza.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_1.getId())));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
													    		elementActualiza.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_2.getId())));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
													    		elementActualiza.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_3.getId())));
													    	}
															
													    	elementActualiza.setAcreedoresComisionPorApertura(comisionAperturaFinal * -1);
													    	elementActualiza.setAcreedoresComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.ACREEDORES_COMISION_POR_APERTURA.getId())));
															
													    	elementActualiza.setAcreedoresIvaComisionPorApertura(comisionAperturaIvaFinal * -1);
													    	elementActualiza.setAcreedoresIvaComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.ACREEDORES_IVA_COMISION_POR_APERTURA.getId())));
												
															
														}
														
													}else{
														
														fmatfTfallidosSubEstatus.setTotalComisionApertura(totalComisionApertura);
														fmatfTfallidosSubEstatus.setTotalIvaComisionApertura(totalIvaComisionApertura);
														fmatfTfallidosSubEstatus.setComisionPorApertura(comisionAperturaFinal);
												    	
														if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_1.getId())));
												    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_2.getId())));
												    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_3.getId())));
												    	}
														
														fmatfTfallidosSubEstatus.setIvaPorApertura(comisionAperturaIvaFinal);
												    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_1.getId())));
												    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_2.getId())));
												    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_COMISION_E_IVA_POR_APERTURA_ETAPA_3.getId())));
												    	}
														
														fmatfTfallidosSubEstatus.setAcreedoresComisionPorApertura(comisionAperturaFinal * -1);
														fmatfTfallidosSubEstatus.setAcreedoresComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.ACREEDORES_COMISION_POR_APERTURA.getId())));
														
														fmatfTfallidosSubEstatus.setAcreedoresIvaComisionPorApertura(comisionAperturaIvaFinal * -1);
														fmatfTfallidosSubEstatus.setAcreedoresIvaComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.ACREEDORES_IVA_COMISION_POR_APERTURA.getId())));
											
													}
													

												}else{


													if(!fmatfTfallidosSubEstatusLista.isEmpty()){
														for (FmatfTfallidosSubEstatus elementActualiza : fmatfTfallidosSubEstatusLista) {
															
															elementActualiza.setTotalComisionApertura(totalComisionApertura);
															elementActualiza.setTotalIvaComisionApertura(totalIvaComisionApertura);
															elementActualiza.setComisionPorApertura(comisionAperturaFinal);

															if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
													    		elementActualiza.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_1.getId())));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
													    		elementActualiza.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_2.getId())));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
													    		elementActualiza.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_3.getId())));
													    	}
															
													    	
													    	elementActualiza.setIvaPorApertura(comisionAperturaIvaFinal);
													    	
													    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
													    		elementActualiza.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_1.getId())));
													    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
													    		elementActualiza.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_2.getId())));
													    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
													    		elementActualiza.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_3.getId())));
													    	}
															
													    	elementActualiza.setAcreedoresComisionPorApertura(comisionAperturaFinal * -1);
													    	elementActualiza.setAcreedoresComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.ACREEDORES_COMISION_POR_APERTURA.getId())));
															
													    	elementActualiza.setAcreedoresIvaComisionPorApertura(comisionAperturaIvaFinal * -1);
													    	elementActualiza.setAcreedoresIvaComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.ACREEDORES_IVA_COMISION_POR_APERTURA.getId())));
												
															
														}
														
													}else{
														
														fmatfTfallidosSubEstatus.setTotalComisionApertura(totalComisionApertura);
														fmatfTfallidosSubEstatus.setTotalIvaComisionApertura(totalIvaComisionApertura);
														fmatfTfallidosSubEstatus.setComisionPorApertura(comisionAperturaFinal);

														if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_1.getId())));
												    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_2.getId())));
												    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_3.getId())));
												    	}
														
														fmatfTfallidosSubEstatus.setIvaPorApertura(comisionAperturaIvaFinal);
												    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_1.getId())));
												    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_2.getId())));
												    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
															fmatfTfallidosSubEstatus.setIvaPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_COMISION_E_IVA_POR_APERTURA_ETAPA_3.getId())));
												    	}
														
														fmatfTfallidosSubEstatus.setAcreedoresComisionPorApertura(comisionAperturaFinal * -1);
														fmatfTfallidosSubEstatus.setAcreedoresComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.ACREEDORES_COMISION_POR_APERTURA.getId())));
														
														fmatfTfallidosSubEstatus.setAcreedoresIvaComisionPorApertura(comisionAperturaIvaFinal * -1);
														fmatfTfallidosSubEstatus.setAcreedoresIvaComisionPorAperturaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.ACREEDORES_IVA_COMISION_POR_APERTURA.getId())));
											
													}
													
													
												}
											
											}
										}
										
										
										if(montoReserva > sumaTotalInteresCapital ){
											sumaTotalInteresCapital = montoReserva - sumaTotalInteresCapital;
											diferenciaReservaVsSumaCapitalInteres = sumaTotalInteresCapital * -1;
										}else if(sumaTotalInteresCapital > montoReserva){
											diferenciaReservaVsSumaCapitalInteres = sumaTotalInteresCapital - montoReserva;
										}else if(montoReserva.equals(sumaTotalInteresCapital)){
											diferenciaReservaVsSumaCapitalInteres = 0.0;
										}

										if(!TipoCartera.COMERCIAL.getId().equals(operaciones.getFmatfTCatTiposCartera().getIdTipoCartera())){
										
											
											if(!fmatfTfallidosSubEstatusLista.isEmpty()){
												for (FmatfTfallidosSubEstatus elementActualiza : fmatfTfallidosSubEstatusLista) {
													
													elementActualiza.setPasoAcarteraDeCreditoConRiesgoDeCredito(diferenciaReservaVsSumaCapitalInteres);
											    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1.getId())));
											    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2.getId())));
											    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3.getId())));
											    	}
													
											    	if(diferenciaReservaVsSumaCapitalInteres < 0.00){
											    		diferenciaReservaVsSumaCapitalInteresInvertido = Math.abs(diferenciaReservaVsSumaCapitalInteres);
											    	}else{
											    		diferenciaReservaVsSumaCapitalInteresInvertido = diferenciaReservaVsSumaCapitalInteres * -1;
											    	}
											    	
											    	elementActualiza.setPasoAeprcProvision(diferenciaReservaVsSumaCapitalInteresInvertido);
											    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_PROVISION_ETAPA_1.getId())));
											    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_PROVISION_ETAPA_2.getId())));
											    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_PROVISION_ETAPA_3.getId())));
											    	}
													
											    	
//											    	elementActualiza.setPasoBcarteraDeCreditoConRiesgoDeCredito(sumaTotalInteresCapital * -1);
//											    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1.getId())));
//											    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2.getId())));
//											    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3.getId())));
//											    	}
//													
//											    	elementActualiza.setPasoBeprcProvision(Math.abs(sumaTotalInteresCapital));
//											    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_1.getId())));
//											    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_2.getId())));
//											    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_3.getId())));
//											    	}
												}
												
											}else{
												
												fmatfTfallidosSubEstatus.setPasoAcarteraDeCreditoConRiesgoDeCredito(diferenciaReservaVsSumaCapitalInteres);
										    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1.getId())));
										    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2.getId())));
										    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3.getId())));
										    	}
										    	
										    	if(diferenciaReservaVsSumaCapitalInteres < 0.00){
										    		diferenciaReservaVsSumaCapitalInteresInvertido = Math.abs(diferenciaReservaVsSumaCapitalInteres);
										    	}else{
										    		diferenciaReservaVsSumaCapitalInteresInvertido = diferenciaReservaVsSumaCapitalInteres * -1;
										    	}
												
												fmatfTfallidosSubEstatus.setPasoAeprcProvision(diferenciaReservaVsSumaCapitalInteresInvertido);
										    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_PROVISION_ETAPA_1.getId())));
										    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_PROVISION_ETAPA_2.getId())));
										    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_PROVISION_ETAPA_3.getId())));
										    	}
												
										    	
//												fmatfTfallidosSubEstatus.setPasoBcarteraDeCreditoConRiesgoDeCredito(sumaTotalInteresCapital * -1);
//										    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1.getId())));
//										    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2.getId())));
//										    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3.getId())));
//										    	}
//												
//												fmatfTfallidosSubEstatus.setPasoBeprcProvision(Math.abs(sumaTotalInteresCapital));
//										    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_1.getId())));
//										    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_2.getId())));
//										    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CONSUMO_EPRC_CARTERA_ETAPA_3.getId())));
//										    	}
												
											}
											
											

										
										}else{
											
											if(!fmatfTfallidosSubEstatusLista.isEmpty()){
												for (FmatfTfallidosSubEstatus elementActualiza : fmatfTfallidosSubEstatusLista) {
													
													elementActualiza.setPasoAcarteraDeCreditoConRiesgoDeCredito(diferenciaReservaVsSumaCapitalInteres);
											    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1.getId())));
											    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2.getId())));
											    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3.getId())));
											    	}
													
											    	if(diferenciaReservaVsSumaCapitalInteres < 0.00){
											    		diferenciaReservaVsSumaCapitalInteresInvertido = Math.abs(diferenciaReservaVsSumaCapitalInteres);
											    	}else{
											    		diferenciaReservaVsSumaCapitalInteresInvertido = diferenciaReservaVsSumaCapitalInteres * -1;
											    	}
											    	
											    	elementActualiza.setPasoAeprcProvision(diferenciaReservaVsSumaCapitalInteresInvertido);
											    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_PROVISION_ETAPA_1.getId())));
											    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_PROVISION_ETAPA_2.getId())));
											    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
											    		elementActualiza.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_PROVISION_ETAPA_3.getId())));
											    	}
													
											    	
//											    	elementActualiza.setPasoBcarteraDeCreditoConRiesgoDeCredito(sumaTotalInteresCapital * -1);
//											    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1.getId())));
//											    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2.getId())));
//											    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3.getId())));
//											    	}
//													
//											    	elementActualiza.setPasoBeprcProvision(Math.abs(sumaTotalInteresCapital));
//											    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_1.getId())));
//											    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_2.getId())));
//											    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
//											    		elementActualiza.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_3.getId())));
//											    	}
												}
												
											}else{
												
												fmatfTfallidosSubEstatus.setPasoAcarteraDeCreditoConRiesgoDeCredito(diferenciaReservaVsSumaCapitalInteres);
										    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1.getId())));
										    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2.getId())));
										    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3.getId())));
										    	}
										    	
										    	if(diferenciaReservaVsSumaCapitalInteres < 0.00){
										    		diferenciaReservaVsSumaCapitalInteresInvertido = Math.abs(diferenciaReservaVsSumaCapitalInteres);
										    	}else{
										    		diferenciaReservaVsSumaCapitalInteresInvertido = diferenciaReservaVsSumaCapitalInteres * -1;
										    	}
												
												fmatfTfallidosSubEstatus.setPasoAeprcProvision(diferenciaReservaVsSumaCapitalInteresInvertido);
										    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_PROVISION_ETAPA_1.getId())));
										    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_PROVISION_ETAPA_2.getId())));
										    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
													fmatfTfallidosSubEstatus.setPasoAeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_PROVISION_ETAPA_3.getId())));
										    	}
												
										    	
//												fmatfTfallidosSubEstatus.setPasoBcarteraDeCreditoConRiesgoDeCredito(sumaTotalInteresCapital * -1);
//										    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_1.getId())));
//										    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_2.getId())));
//										    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_CARTERA_DE_CREDITO_CON_RIESGO_DE_CREDITO_ETAPA_3.getId())));
//										    	}
//												
//												fmatfTfallidosSubEstatus.setPasoBeprcProvision(Math.abs(sumaTotalInteresCapital));
//										    	if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_1.getId())));
//										    	}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_2.getId())));
//										    	}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
//													fmatfTfallidosSubEstatus.setPasoBeprcProvisionIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.COMERCIAL_EPRC_CARTERA_ETAPA_3.getId())));
//										    	}
												
											}
											
											
										}
										
										if(!fmatfTfallidosSubEstatusLista.isEmpty()){
											for (FmatfTfallidosSubEstatus elementActualiza : fmatfTfallidosSubEstatusLista) {
												guardar(elementActualiza);
											}
											
										}else{
											guardar(fmatfTfallidosSubEstatus);
		
										}
										
								    
										prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.FALLIDO.getClave()));
										guardar(prospectoOperaciones);				

										
										}	
										
									
									
									}
						
								}if(EstatusOperacion.FALLIDO.getClave().equals(estatusMemoria)){
									
									if("SI".equals(validarTablaVerdad)) {
									
									FmatfTfallidosSubEstatus fmatfTfallidosSubEstatusRecibeDatos = new FmatfTfallidosSubEstatus();
									List<FmatfTfallidosSubEstatus> fallidosRegistradosPreviamenteLista = (List<FmatfTfallidosSubEstatus>) findByProperties(FmatfTfallidosSubEstatus.class, "operaciones.idOper = ?  order by idFallidosSubEstatus desc ",operaciones.getIdOper());
									if(!fallidosRegistradosPreviamenteLista.isEmpty()) {
										for (FmatfTfallidosSubEstatus elementPrevio : fallidosRegistradosPreviamenteLista) {
											
											fmatfTfallidosSubEstatusRecibeDatos.setSumaTotalInteres(elementPrevio.getSumaTotalInteres());
											fmatfTfallidosSubEstatusRecibeDatos.setSumaTotalCapital(elementPrevio.getSumaTotalCapital());
											fmatfTfallidosSubEstatusRecibeDatos.setMontoReserva(elementPrevio.getMontoReserva());
											fmatfTfallidosSubEstatusRecibeDatos.setOperaciones(new Operaciones(elementPrevio.getOperaciones().getIdOper()));
											fmatfTfallidosSubEstatusRecibeDatos.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(elementPrevio.getFmatfTCatTiposCartera().getIdTipoCartera()));
											fmatfTfallidosSubEstatusRecibeDatos.setFecha(new Date());
											fmatfTfallidosSubEstatusRecibeDatos.setCapitalVigenteNoExigible(elementPrevio.getCapitalVigenteNoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setCapitalVigenteNoExigibleIdMinimo(elementPrevio.getCapitalVigenteNoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setCapitalVigenteExigible(elementPrevio.getCapitalVigenteExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setCapitalVigenteExigibleIdMinimo(elementPrevio.getCapitalVigenteExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setCapitalVencidoNoExigible(elementPrevio.getCapitalVencidoNoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setCapitalVencidoNoExigibleIdMinimo(elementPrevio.getCapitalVencidoNoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setCapitalVencidoExigible(elementPrevio.getCapitalVencidoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setCapitalVencidoExigibleIdMinimo(elementPrevio.getCapitalVencidoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setInteresVigenteNoExigible(elementPrevio.getInteresVigenteNoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setInteresVigenteNoExigibleIdMinimo(elementPrevio.getInteresVigenteNoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setInteresVigenteExigible(elementPrevio.getInteresVigenteExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setInteresVigenteExigibleIdMinimo(elementPrevio.getInteresVigenteExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setInteresVencidoNoExigible(elementPrevio.getInteresVencidoNoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setInteresVencidoNoExigibleIdMinimo(elementPrevio.getInteresVencidoNoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setInteresVencidoExigible(elementPrevio.getInteresVencidoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setInteresVencidoExigibleIdMinimo(elementPrevio.getInteresVencidoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setIvaVigenteNoExigible(elementPrevio.getIvaVigenteNoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setIvaVigenteNoExigibleIdMinimo(elementPrevio.getIvaVigenteNoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setIvaVigenteExigible(elementPrevio.getIvaVigenteExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setIvaVigenteExigibleIdMinimo(elementPrevio.getIvaVigenteExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setIvaVencidoNoExigible(elementPrevio.getIvaVencidoNoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setIvaVencidoNoExigibleIdMinimo(elementPrevio.getIvaVencidoNoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setIvaVencidoExigible(elementPrevio.getIvaVencidoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setIvaVencidoExigibleIdMinimo(elementPrevio.getIvaVencidoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionInteresDiferidoVigenteNoExigible(elementPrevio.getComisionInteresDiferidoVigenteNoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionInteresDiferidoVigenteNoExigibleIdMinimo(elementPrevio.getComisionInteresDiferidoVigenteNoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionInteresDiferidoVigenteExigible(elementPrevio.getComisionInteresDiferidoVigenteExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionInteresDiferidoVigenteExigibleIdMinimo(elementPrevio.getComisionInteresDiferidoVigenteExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionInteresDiferidoVencidoNoExigible(elementPrevio.getComisionInteresDiferidoVencidoNoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionInteresDiferidoVencidoNoExigibleIdMinimo(elementPrevio.getComisionInteresDiferidoVencidoNoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionInteresDiferidoVencidoExigible(elementPrevio.getComisionInteresDiferidoVencidoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionInteresDiferidoVencidoExigibleIdMinimo(elementPrevio.getComisionInteresDiferidoVencidoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionIvaDiferidoVigenteNoExigible(elementPrevio.getComisionIvaDiferidoVigenteNoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionIvaDiferidoVigenteNoExigibleIdMinimo(elementPrevio.getComisionIvaDiferidoVigenteNoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionIvaDiferidoVigenteExigible(elementPrevio.getComisionIvaDiferidoVigenteExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionIvaDiferidoVigenteExigibleIdMinimo(elementPrevio.getComisionIvaDiferidoVigenteExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionIvaDiferidoVencidoNoExigible(elementPrevio.getComisionIvaDiferidoVencidoNoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionIvaDiferidoVencidoNoExigibleIdMinimo(elementPrevio.getComisionIvaDiferidoVencidoNoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionIvaDiferidoVencidoExigible(elementPrevio.getComisionIvaDiferidoVencidoExigible());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionIvaDiferidoVencidoExigibleIdMinimo(elementPrevio.getComisionIvaDiferidoVencidoExigibleIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setEprcProvision(elementPrevio.getEprcProvision());
											fmatfTfallidosSubEstatusRecibeDatos.setEprcProvisionIdMinimo(elementPrevio.getEprcProvisionIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setOtrosGastosDeTrabajoNoDeducibles(elementPrevio.getOtrosGastosDeTrabajoNoDeducibles());
											fmatfTfallidosSubEstatusRecibeDatos.setOtrosGastosDeTrabajoNoDeduciblesIdMinimo(elementPrevio.getOtrosGastosDeTrabajoNoDeduciblesIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionPorApertura(elementPrevio.getComisionPorApertura());
											fmatfTfallidosSubEstatusRecibeDatos.setComisionPorAperturaIdMinimo(elementPrevio.getComisionPorAperturaIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setIvaPorApertura(elementPrevio.getIvaPorApertura());
											fmatfTfallidosSubEstatusRecibeDatos.setIvaPorAperturaIdMinimo(elementPrevio.getIvaPorAperturaIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setAcreedoresComisionPorApertura(elementPrevio.getAcreedoresComisionPorApertura());
											fmatfTfallidosSubEstatusRecibeDatos.setAcreedoresComisionPorAperturaIdMinimo(elementPrevio.getAcreedoresComisionPorAperturaIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setAcreedoresIvaComisionPorApertura(elementPrevio.getAcreedoresIvaComisionPorApertura());
											fmatfTfallidosSubEstatusRecibeDatos.setAcreedoresIvaComisionPorAperturaIdMinimo(elementPrevio.getAcreedoresIvaComisionPorAperturaIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setPasoAcarteraDeCreditoConRiesgoDeCredito(elementPrevio.getPasoAcarteraDeCreditoConRiesgoDeCredito());
											fmatfTfallidosSubEstatusRecibeDatos.setPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo(elementPrevio.getPasoAcarteraDeCreditoConRiesgoDeCreditoIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setPasoAeprcProvision(elementPrevio.getPasoAeprcProvision());
											fmatfTfallidosSubEstatusRecibeDatos.setPasoAeprcProvisionIdMinimo(elementPrevio.getPasoAeprcProvisionIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setPasoBcarteraDeCreditoConRiesgoDeCredito(elementPrevio.getPasoBcarteraDeCreditoConRiesgoDeCredito());
											fmatfTfallidosSubEstatusRecibeDatos.setPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo(elementPrevio.getPasoBcarteraDeCreditoConRiesgoDeCreditoIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setPasoBeprcProvision(elementPrevio.getPasoBeprcProvision());
											fmatfTfallidosSubEstatusRecibeDatos.setPasoBeprcProvisionIdMinimo(elementPrevio.getPasoBeprcProvisionIdMinimo());
											fmatfTfallidosSubEstatusRecibeDatos.setTotalComisionApertura(elementPrevio.getTotalComisionApertura());
											fmatfTfallidosSubEstatusRecibeDatos.setTotalIvaComisionApertura(elementPrevio.getTotalIvaComisionApertura());
											fmatfTfallidosSubEstatusRecibeDatos.setIvaIntereses(elementPrevio.getIvaIntereses());
											
											fmatfTfallidosSubEstatusRecibeDatos.setCatPeriodosContables(new CatPeriodosContables(catPeriodosContables.getIdPeriodo()));
											fmatfTfallidosSubEstatusRecibeDatos.setSumaCapitalInteresA((elementPrevio.getSumaCapitalInteresB()==null?0.0:elementPrevio.getSumaCapitalInteresB()));
											fmatfTfallidosSubEstatusRecibeDatos.setCreditoIncobrableaIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CREDITO_INCOBRABLE_A.getId())));
											fmatfTfallidosSubEstatusRecibeDatos.setSumaCapitalInteresB((elementPrevio.getSumaCapitalInteresA()==null?0.0:elementPrevio.getSumaCapitalInteresA()));
											fmatfTfallidosSubEstatusRecibeDatos.setCreditoIncobrablebIdMinimo((new CatMinimo(CatalogoMinimoMapeadoEtapas.CREDITO_INCOBRABLE_B.getId())));
											fmatfTfallidosSubEstatusRecibeDatos.setFmatfCatSubEstatus(new FmatfCatSubEstatus(subEstatusNuevo));
											fmatfTfallidosSubEstatusRecibeDatos.setFmatfCatSubEstatusAnterior(new FmatfCatSubEstatus(SubEstatusMascara.ELIMINACION.getId()));
											fmatfTfallidosSubEstatusRecibeDatos.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.FALLIDO.getClave()));
											fmatfTfallidosSubEstatusRecibeDatos.setCatProcesos(new CatProcesos(procesoTraspaso));
											
											break;
										}
									}
									insertar(fmatfTfallidosSubEstatusRecibeDatos);
									
								}
							}		
						}
							
							CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_LISTAS_NEGRAS_PASE_A_FALLIDO);
							if("ACTIVO".equals(catParametros.getValor())) {
								consultasAutorizacionesManejador.guardarListasNegrasAutorizaciones(Rol.TITULAR.getIdLong(), prospectoOperaciones.getIdProsOper()
										  , TipoCargaListasNegras.COBRANZA, idUsuario, 
										  null , null, null, null, null, null, null);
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
				System.out.println("contador: "+i);
			}
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ArchivoException e) {
			throw new FinanMadridException(e,e.getMessage());
		}catch (ValidationException e) {
			throw new FinanMadridException(e,e.getMessage());
		}
	}


	public void guardarEstatusAnteriorFallido(Long idFallidosSubEstatus) throws FinanMadridException{
		try {
			Long estatusMemoriaAnterior = null;
			FmatfTfallidosSubEstatus fmatfTfallidosSubEstatus = (FmatfTfallidosSubEstatus) findUniqueByProperties(FmatfTfallidosSubEstatus.class, "idFallidosSubEstatus = ? ", idFallidosSubEstatus);
			if(fmatfTfallidosSubEstatus != null) {
				if(fmatfTfallidosSubEstatus.getCatStatusOperacion() != null) {
					if(fmatfTfallidosSubEstatus.getCatStatusOperacion().getCveStatus() != null) {
						estatusMemoriaAnterior = fmatfTfallidosSubEstatus.getCatStatusOperacion().getCveStatus();
					}
				}
			}
			
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", fmatfTfallidosSubEstatus.getOperaciones().getProspectoOperaciones().getIdProsOper());
			prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(estatusMemoriaAnterior));
			guardar(prospectoOperaciones);
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardarEstatusAnteriorFallido");
		}
	}
	
	public void eliminarFallido(Long idFallidosSubEstatus) throws FinanMadridException{
		try {
			FmatfTfallidosSubEstatus fmatfTfallidosSubEstatus = (FmatfTfallidosSubEstatus) findUniqueByProperties(FmatfTfallidosSubEstatus.class, "idFallidosSubEstatus = ? ", idFallidosSubEstatus);
			if(fmatfTfallidosSubEstatus != null) {
				eliminar(fmatfTfallidosSubEstatus);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al eliminarFallido");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setLectorExcel(LectorExcel<CargaMasivaCobranzaBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setCobranzaConsultasManejador(
			CobranzaConsultasService cobranzaConsultasManejador) {
		this.cobranzaConsultasManejador = cobranzaConsultasManejador;
	}

	public void setLectorExcelFallidos(
			LectorExcel<FallidosMasivaCobranzaBean> lectorExcelFallidos) {
		this.lectorExcelFallidos = lectorExcelFallidos;
	}
	
	public void setReporteCarterasManejador(ReporteCarterasService reporteCarterasManejador) {
		this.reporteCarterasManejador = reporteCarterasManejador;
	}
	
	public void setComisionAperturaManejador(ComisionAperturaService comisionAperturaManejador) {
		this.comisionAperturaManejador = comisionAperturaManejador;
	}


	public void setConsultasAutorizacionesManejador(ConsultasAutorizacionesManejador consultasAutorizacionesManejador) {
		this.consultasAutorizacionesManejador = consultasAutorizacionesManejador;
	}

//	public void setCreditoManejador(CreditoManejador creditoManejador) {
//		this.creditoManejador = creditoManejador;
//	}
	
	
}
