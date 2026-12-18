/**
 * 
 */
package finanmadrid.dominio.cobranza;

import java.util.ArrayList;
import java.util.List;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.cobranza.FallidosMasivaCobranzaBean;
import finanmadrid.constantes.ConstantesContable.SubEstatusMascara;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTfallidosSubEstatus;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelCiConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcConsumo;
import finanmadrid.persistencia.servicios.FilterService;

public class FallidosMasivoValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	@SuppressWarnings("unused")
	private FilterService filterService;
	private String diferenciadorProceso;
	
	List<FallidosMasivaCobranzaBean> lectorExcelFallidos = new ArrayList<FallidosMasivaCobranzaBean>();
	
	public FallidosMasivoValidador(SiafaDAO siafaDAO, FilterService filterService, String diferenciadorProceso) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
		this.diferenciadorProceso = diferenciadorProceso;
	}
	
	@SuppressWarnings("unchecked")
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			Long   contadorErrores = 0L;
			String descripcionErrores = "";
			FallidosMasivaCobranzaBean bean = (FallidosMasivaCobranzaBean) objetoAValidar;
			lectorExcelFallidos.add(bean);
			Operaciones operaciones = null;
			
			if("MASIVO_TEST_FALLIDOS".equals(diferenciadorProceso) || "MASIVO_FALLIDOS".equals(diferenciadorProceso)) {
				
				System.out.println("contrato: "+bean.getCredito());
				
						//validacion 1		
						if(bean.getCredito() == null  || bean.getTipoFallido() == null
						){
							contadorErrores++;
							bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "PROVISIONAL"+"@NO_EXISTEN_DATOS---Faltan datos en campo de credito o en tipo fallido@";

						}else{
							   
								operaciones = (Operaciones) siafaDAO.findUniqueByProperties(Operaciones.class, " to_number(numeroContrato) = ? ", new Long(bean.getCredito().trim()));
								if(operaciones != null) {
											//validacion 3
											Long conteo = SiafaConstantes.CERO_LONG;
											ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaDAO.findUniqueByProperties(ProspectoOperaciones.class, " idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
											if( EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
														EstatusOperacion.VENCIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
																	EstatusOperacion.FALLIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
																	)  {
												conteo = SiafaConstantes.UNO_LONG;
											}
												
											if(conteo.equals(SiafaConstantes.CERO_LONG)){
												contadorErrores++;
												bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
												descripcionErrores += "PROVISIONAL"+"@ESTATUS_ES_INVALIDO---El contrato proviene de un estatus diferente a vigente vencido@";
											}
											
											Long contadorErrorTipoFallido = SiafaConstantes.CERO_LONG;
											
											if("Q".equals(bean.getTipoFallido().trim()) ){
												contadorErrorTipoFallido++;
											}else if("C".equals(bean.getTipoFallido().trim()) ){
												contadorErrorTipoFallido++;
											}else if("R".equals(bean.getTipoFallido().trim()) ){
												contadorErrorTipoFallido++;
											}else if("E".equals(bean.getTipoFallido().trim()) ){
												contadorErrorTipoFallido++;
											}else if("E1".equals(bean.getTipoFallido().trim()) ){
												contadorErrorTipoFallido++;
											}else if("E2".equals(bean.getTipoFallido().trim()) ){
												contadorErrorTipoFallido++;
											}else if("E3".equals(bean.getTipoFallido().trim()) ){
												contadorErrorTipoFallido++;
											}
											
											if(contadorErrorTipoFallido < SiafaConstantes.UNO_LONG){
												contadorErrores++;
												bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
												descripcionErrores += "PROVISIONAL"+"@TIPO_FALLIDO---La letra ingresada no es correcta@";
												
											}
											
											Long subEstatusNuevo = null;
											Long estatusAnterior = null;
											String validarTablaVerdad = "NO";

											if("Q".equals(bean.getTipoFallido().trim())){
												subEstatusNuevo = SubEstatusMascara.QUITA.getId();
											}else if("C".equals(bean.getTipoFallido().trim())){
												subEstatusNuevo = SubEstatusMascara.CASTIGO.getId();
											}else if("R".equals(bean.getTipoFallido().trim())){
												subEstatusNuevo = SubEstatusMascara.ROBO_IDENTIDAD.getId();
											}else if("E".equals(bean.getTipoFallido().trim())){
												subEstatusNuevo = SubEstatusMascara.ELIMINACION.getId();
											}else if("E1".equals(bean.getTipoFallido().trim())){
												subEstatusNuevo = SubEstatusMascara.ETAPA_1.getId();
											}else if("E2".equals(bean.getTipoFallido().trim())){
												subEstatusNuevo = SubEstatusMascara.ETAPA_2.getId();
											}else if("E3".equals(bean.getTipoFallido().trim())){
												subEstatusNuevo = SubEstatusMascara.ETAPA_3.getId();
											} 
											
											//VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaDAO.findUniqueByProperties(VwProsVehiculoCotizacion.class, " idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
											//Cotizaciones cotizaciones = (Cotizaciones) siafaDAO.findUniqueByProperties(Cotizaciones.class, " idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
											CatPeriodosContables catPeriodosContablesActivo = (CatPeriodosContables) siafaDAO.findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
											CatPeriodosContables catPeriodosContablesReserva = (CatPeriodosContables) siafaDAO.findUniqueByProperties(CatPeriodosContables.class, "idPeriodo = ? ", catPeriodosContablesActivo.getIdPeriodo()-SiafaConstantes.UNO_LONG);
											//CatPeriodosContables catPeriodosContables = (CatPeriodosContables) siafaDAO.findUniqueByProperties(CatPeriodosContables.class, "idPeriodo = ? ", catPeriodosContablesActivo.getIdPeriodo());

											
											if(SiafaConstantes.PropietarioFNM.equals(operaciones.getFmatfTCatPropietario().getIdPropietario()) ){
												if(TipoCartera.COMERCIAL.getId().equals(operaciones.getFmatfTCatTiposCartera().getIdTipoCartera())){
													FmatfTEprcComercial fmatfTEprcComercial = (FmatfTEprcComercial) siafaDAO.findUniqueByProperties(FmatfTEprcComercial.class, " operaciones.idOper = ?  and catPeriodosContables.idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
													
													if(fmatfTEprcComercial == null){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar de porque hay monto de Reserva @";
													}
													if(fmatfTEprcComercial.getEtapaActual() == null){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar de porque hay monto de Reserva @";
													}else{
														estatusAnterior = fmatfTEprcComercial.getEtapaActual().longValue();

													}
											
												}else {
													FmatfTEprcConsumo fmatfTEprcConsumo = (FmatfTEprcConsumo) siafaDAO.findUniqueByProperties(FmatfTEprcConsumo.class, " idOper = ?  and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
													
													if(fmatfTEprcConsumo == null){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque No hay monto de Reserva @";
													}else{
														if(fmatfTEprcConsumo.getEtapaActual() == null){
															contadorErrores++;
															bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
															descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque No hay monto de Reserva @";
														}else{
															estatusAnterior = fmatfTEprcConsumo.getEtapaActual().longValue();
															
														}
													}
												}												
											}else if(new Long(39L).equals(operaciones.getFmatfTCatPropietario().getIdPropietario())){
												
												
												FmatfTEprcBancoppelCiConsumo fmatfTEprcBancoppelCiConsumo = (FmatfTEprcBancoppelCiConsumo) siafaDAO.findUniqueByProperties(FmatfTEprcBancoppelCiConsumo.class, " idOper = ?  and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
												
												if(fmatfTEprcBancoppelCiConsumo == null){
													contadorErrores++;
													bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
													descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque No hay monto de Reserva @";
												}else{
													if(fmatfTEprcBancoppelCiConsumo.getEtapaActual() == null){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque No hay monto de Reserva @";
													}else{
														estatusAnterior = fmatfTEprcBancoppelCiConsumo.getEtapaActual().longValue();
														
													}
												}
												
												
											}else if(new Long(40L).equals(operaciones.getFmatfTCatPropietario().getIdPropietario())){
												
												FmatfTEprcBancoppelConsumo fmatfTEprcBancoppelConsumo = (FmatfTEprcBancoppelConsumo) siafaDAO.findUniqueByProperties(FmatfTEprcBancoppelConsumo.class, " idOper = ?  and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
												
												if(fmatfTEprcBancoppelConsumo == null){
													contadorErrores++;
													bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
													descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque No hay monto de Reserva @";
												}else{
													if(fmatfTEprcBancoppelConsumo.getEtapaActual() == null){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque No hay monto de Reserva @";
													}else{
														estatusAnterior = fmatfTEprcBancoppelConsumo.getEtapaActual().longValue();
														
													}
												}
												
												
											}else {
												if(TipoCartera.COMERCIAL.getId().equals(operaciones.getFmatfTCatTiposCartera().getIdTipoCartera())){
													FmatfTEprcCibcoComercial fmatfTEprcCibcoComercial = (FmatfTEprcCibcoComercial) siafaDAO.findUniqueByProperties(FmatfTEprcCibcoComercial.class, " operaciones.idOper = ?  and catPeriodosContables.idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
													
													if(fmatfTEprcCibcoComercial == null){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar de porque hay monto de Reserva @";
													}
													if(fmatfTEprcCibcoComercial.getEtapaActual() == null){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar de porque hay monto de Reserva @";
													}else{
														estatusAnterior = fmatfTEprcCibcoComercial.getEtapaActual().longValue();

													}
											
												}else {
													FmatfTEprcCibcoConsumo fmatfTEprcCibcoConsumo = (FmatfTEprcCibcoConsumo) siafaDAO.findUniqueByProperties(FmatfTEprcCibcoConsumo.class, " idOper = ?  and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContablesReserva.getIdPeriodo());
													
													if(fmatfTEprcCibcoConsumo == null){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque No hay monto de Reserva @";
													}else{
														if(fmatfTEprcCibcoConsumo.getEtapaActual() == null){
															contadorErrores++;
															bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
															descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque No hay monto de Reserva @";
														}else{
															estatusAnterior = fmatfTEprcCibcoConsumo.getEtapaActual().longValue();
															
														}
													}
												}
											}
											
											if( EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
													EstatusOperacion.VENCIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
														EstatusOperacion.VEHICULO_RETIRADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
															EstatusOperacion.JURIDICO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())  ||
																EstatusOperacion.SINIESTRO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())  ||
																	EstatusOperacion.FRAUDE_NO_ATRIBUIBLE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
											
												if(estatusAnterior != null){
													if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior) &&  SubEstatusMascara.QUITA.getId().equals(subEstatusNuevo)){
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

													if("NO".equals(validarTablaVerdad)){
														//validacion 2
														
														String estatusAnteriorDescripcion = "";
														String estatusNuevoDescripcion =  "";
														
														if(SubEstatusMascara.QUITA.getId().equals(estatusAnterior)){
															estatusAnteriorDescripcion = SubEstatusMascara.QUITA.getDescripcion();
														}else if(SubEstatusMascara.CASTIGO.getId().equals(estatusAnterior)){
															estatusAnteriorDescripcion = SubEstatusMascara.CASTIGO.getDescripcion();
														}else if(SubEstatusMascara.ELIMINACION.getId().equals(estatusAnterior)){
															estatusAnteriorDescripcion = SubEstatusMascara.ELIMINACION.getDescripcion();
														}else if(SubEstatusMascara.ROBO_IDENTIDAD.getId().equals(estatusAnterior)){
															estatusAnteriorDescripcion = SubEstatusMascara.ROBO_IDENTIDAD.getDescripcion();
														}else if(SubEstatusMascara.LIQUIDADO.getId().equals(estatusAnterior)){
															estatusAnteriorDescripcion = SubEstatusMascara.LIQUIDADO.getDescripcion();
														}else if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
															estatusAnteriorDescripcion = SubEstatusMascara.ETAPA_1.getDescripcion();
														}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
															estatusAnteriorDescripcion = SubEstatusMascara.ETAPA_2.getDescripcion();
														}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
															estatusAnteriorDescripcion = SubEstatusMascara.ETAPA_3.getDescripcion();
														}
														
														if(SubEstatusMascara.QUITA.getId().equals(subEstatusNuevo)){
															estatusNuevoDescripcion =  SubEstatusMascara.QUITA.getDescripcion();
														}else if(SubEstatusMascara.CASTIGO.getId().equals(subEstatusNuevo)){
															estatusNuevoDescripcion = SubEstatusMascara.CASTIGO.getDescripcion();
														}else if(SubEstatusMascara.ELIMINACION.getId().equals(subEstatusNuevo)){
															estatusNuevoDescripcion = SubEstatusMascara.ELIMINACION.getDescripcion();
														}else if(SubEstatusMascara.ROBO_IDENTIDAD.getId().equals(subEstatusNuevo)){
															estatusNuevoDescripcion = SubEstatusMascara.ROBO_IDENTIDAD.getDescripcion();
														}else if(SubEstatusMascara.LIQUIDADO.getId().equals(subEstatusNuevo)){
															estatusNuevoDescripcion =  SubEstatusMascara.LIQUIDADO.getDescripcion();
														}else if(SubEstatusMascara.ETAPA_1.getId().equals(subEstatusNuevo)){
															estatusNuevoDescripcion = SubEstatusMascara.ETAPA_1.getDescripcion();
														}else if(SubEstatusMascara.ETAPA_2.getId().equals(subEstatusNuevo)){
															estatusNuevoDescripcion = SubEstatusMascara.ETAPA_2.getDescripcion();
														}else if(SubEstatusMascara.ETAPA_3.getId().equals(subEstatusNuevo)){
															estatusNuevoDescripcion = SubEstatusMascara.ETAPA_3.getDescripcion();
														}
														
														
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar de "+estatusAnteriorDescripcion+" a "+estatusNuevoDescripcion+" @";

													}
												}
												
											}else if(EstatusOperacion.FALLIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
												
												Long idFallidosSubEstatusMaximo =(Long) siafaDAO.getMax(FmatfTfallidosSubEstatus.class,"idFallidosSubEstatus","operaciones.idOper = "+operaciones.getIdOper());

												List<FmatfTfallidosSubEstatus> fmatfTfallidosSubEstatusLista = (List<FmatfTfallidosSubEstatus>) siafaDAO.findByProperties(FmatfTfallidosSubEstatus.class, "idFallidosSubEstatus = ? ",idFallidosSubEstatusMaximo);
												if(!fmatfTfallidosSubEstatusLista.isEmpty()){
													for (FmatfTfallidosSubEstatus element : fmatfTfallidosSubEstatusLista) {
														if(element.getFmatfCatSubEstatus() != null){
															estatusAnterior = element.getFmatfCatSubEstatus().getIdSubEstatus();
														}else{
																contadorErrores++;
																bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
																descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar cuando el contrato FALLIDO no se proceso mediante ARCHIVO .XLS de cobranza @";
														}
													}
												}
												
												if(SubEstatusMascara.ELIMINACION.getId().equals(estatusAnterior) &&  SubEstatusMascara.QUITA.getId().equals(subEstatusNuevo) ){
													validarTablaVerdad = "SI";
												}else if(SubEstatusMascara.ELIMINACION.getId().equals(estatusAnterior) &&  SubEstatusMascara.CASTIGO.getId().equals(subEstatusNuevo)){
													validarTablaVerdad = "SI";
												}
												
												if("NO".equals(validarTablaVerdad)){
													//validacion 2
													
													String estatusAnteriorDescripcion = "";
													String estatusNuevoDescripcion =  "";
													
													if(SubEstatusMascara.QUITA.getId().equals(estatusAnterior)){
														estatusAnteriorDescripcion = SubEstatusMascara.QUITA.getDescripcion();
													}else if(SubEstatusMascara.CASTIGO.getId().equals(estatusAnterior)){
														estatusAnteriorDescripcion = SubEstatusMascara.CASTIGO.getDescripcion();
													}else if(SubEstatusMascara.ELIMINACION.getId().equals(estatusAnterior)){
														estatusAnteriorDescripcion = SubEstatusMascara.ELIMINACION.getDescripcion();
													}else if(SubEstatusMascara.ROBO_IDENTIDAD.getId().equals(estatusAnterior)){
														estatusAnteriorDescripcion = SubEstatusMascara.ROBO_IDENTIDAD.getDescripcion();
													}else if(SubEstatusMascara.LIQUIDADO.getId().equals(estatusAnterior)){
														estatusAnteriorDescripcion = SubEstatusMascara.LIQUIDADO.getDescripcion();
													}else if(SubEstatusMascara.ETAPA_1.getId().equals(estatusAnterior)){
														estatusAnteriorDescripcion = SubEstatusMascara.ETAPA_1.getDescripcion();
													}else if(SubEstatusMascara.ETAPA_2.getId().equals(estatusAnterior)){
														estatusAnteriorDescripcion = SubEstatusMascara.ETAPA_2.getDescripcion();
													}else if(SubEstatusMascara.ETAPA_3.getId().equals(estatusAnterior)){
														estatusAnteriorDescripcion = SubEstatusMascara.ETAPA_3.getDescripcion();
													}
													
													if(SubEstatusMascara.QUITA.getId().equals(subEstatusNuevo)){
														estatusNuevoDescripcion =  SubEstatusMascara.QUITA.getDescripcion();
													}else if(SubEstatusMascara.CASTIGO.getId().equals(subEstatusNuevo)){
														estatusNuevoDescripcion = SubEstatusMascara.CASTIGO.getDescripcion();
													}else if(SubEstatusMascara.ELIMINACION.getId().equals(subEstatusNuevo)){
														estatusNuevoDescripcion = SubEstatusMascara.ELIMINACION.getDescripcion();
													}else if(SubEstatusMascara.ROBO_IDENTIDAD.getId().equals(subEstatusNuevo)){
														estatusNuevoDescripcion = SubEstatusMascara.ROBO_IDENTIDAD.getDescripcion();
													}else if(SubEstatusMascara.LIQUIDADO.getId().equals(subEstatusNuevo)){
														estatusNuevoDescripcion =  SubEstatusMascara.LIQUIDADO.getDescripcion();
													}else if(SubEstatusMascara.ETAPA_1.getId().equals(subEstatusNuevo)){
														estatusNuevoDescripcion = SubEstatusMascara.ETAPA_1.getDescripcion();
													}else if(SubEstatusMascara.ETAPA_2.getId().equals(subEstatusNuevo)){
														estatusNuevoDescripcion = SubEstatusMascara.ETAPA_2.getDescripcion();
													}else if(SubEstatusMascara.ETAPA_3.getId().equals(subEstatusNuevo)){
														estatusNuevoDescripcion = SubEstatusMascara.ETAPA_3.getDescripcion();
													}
													
													contadorErrores++;
													bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
													descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar de "+estatusAnteriorDescripcion+" a "+estatusNuevoDescripcion+" @";

												}
												
											}
											
											
											
											
									   
								}else{
										//validacion 2	
										contadorErrores++;
										bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
										descripcionErrores += "PROVISIONAL"+"@CONTRATO_NO_EXISTE---El contrato ingresado no es valido@";
								 }
								
							
						}
						
						//si hay errores en el contador, se manda a bitacora
						if(contadorErrores > 0){
							String erroresSinDobleArroba =  descripcionErrores.replace("@@", "@");
							throw new ValidationException(erroresSinDobleArroba);
						}
			
		}
			
			
			System.out.println("finalizacion de ciclo ...:"+bean.getCredito());
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR + "Error de sistema "+e.getLocalizedMessage());
		}
	}

	
	
	
	
	
	
	
}

