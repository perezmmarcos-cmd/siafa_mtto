/**
 * 
 */
package finanmadrid.dominio.eprc;

import java.util.ArrayList;
import java.util.List;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.eprc.MasivoMontoReservaBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcBancoppelCiConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoConsumo;
import finanmadrid.persistencia.servicios.FilterService;

public class MasivoMontoReservaValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	@SuppressWarnings("unused")
	private FilterService filterService;
	private String diferenciadorProceso;
	
	List<MasivoMontoReservaBean> lectorExcelFallidos = new ArrayList<MasivoMontoReservaBean>();
	
	public MasivoMontoReservaValidador(SiafaDAO siafaDAO, FilterService filterService, String diferenciadorProceso) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
		this.diferenciadorProceso = diferenciadorProceso;
	}
	
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			Long   contadorErrores = 0L;
			String descripcionErrores = "";
			MasivoMontoReservaBean bean = (MasivoMontoReservaBean) objetoAValidar;
			lectorExcelFallidos.add(bean);
			Operaciones operaciones = null;
			
			if("MASIVO_TEST_MONTO_RESERVA_EPRC".equals(diferenciadorProceso) || "MASIVO_MONTO_RESERVA_EPRC".equals(diferenciadorProceso)) {
				
				
				System.out.println("finalizacion de ciclo ...:"+bean.getContrato());
						//validacion 1		
						if(bean.getContrato() == null  || bean.getMontoReserva() == null){
							contadorErrores++;
							bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "PROVISIONAL"+"@NO_EXISTEN_DATOS---Faltan datos en campo de contrato o en monto reserva@";

						}else{
							   
								operaciones = (Operaciones) siafaDAO.findUniqueByProperties(Operaciones.class, " to_number(numeroContrato) = ? ", new Long(bean.getContrato().trim()));
								if(operaciones != null) {
											//validacion 3
											Long conteo = SiafaConstantes.CERO_LONG;
											ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaDAO.findUniqueByProperties(ProspectoOperaciones.class, " idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
											if( EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
														EstatusOperacion.VENCIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()))  {
												conteo = SiafaConstantes.UNO_LONG;
											}
												
											if(conteo.equals(SiafaConstantes.CERO_LONG)){
												contadorErrores++;
												bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
												descripcionErrores += "PROVISIONAL"+"@ESTATUS_ES_INVALIDO---El contrato proviene de un estatus diferente a vigente vencido "+operaciones.getNumeroContrato()+"@";
											}
											
											if(SiafaConstantes.PropietarioMULTIVA.equals(operaciones.getFmatfTCatPropietario().getIdPropietario())){
													contadorErrores++;
													bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
													descripcionErrores += "PROVISIONAL"+"@PROPIETARIO_INVALIDO---El propietario es multiva "+operaciones.getNumeroContrato()+"@";
											}

											if(SiafaConstantes.PropietarioFNM.equals(operaciones.getFmatfTCatPropietario().getIdPropietario())){
												contadorErrores++;
												bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
												descripcionErrores += "PROVISIONAL"+"@PROPIETARIO_INVALIDO---El propietario es finanmadrid "+operaciones.getNumeroContrato()+"@";
											}
											
											
											if(!Parser.isNumericDecimal(bean.getMontoReserva())){
												contadorErrores++;
												bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
												descripcionErrores += "PROVISIONAL"+"@MONTO_RESERVA_INVALIDO---El monto no es numerico "+operaciones.getNumeroContrato()+"@";
											}
											
											//VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaDAO.findUniqueByProperties(VwProsVehiculoCotizacion.class, " idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
											//Cotizaciones cotizaciones = (Cotizaciones) siafaDAO.findUniqueByProperties(Cotizaciones.class, " idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
											CatPeriodosContables catPeriodosContablesActivo = (CatPeriodosContables) siafaDAO.findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
											CatPeriodosContables catPeriodosContables = (CatPeriodosContables) siafaDAO.findUniqueByProperties(CatPeriodosContables.class, "idPeriodo = ? ", catPeriodosContablesActivo.getIdPeriodo()-SiafaConstantes.UNO_LONG);

											
											if(TipoCartera.COMERCIAL.getId().equals(operaciones.getFmatfTCatTiposCartera().getIdTipoCartera())){
												FmatfTEprcCibcoComercial fmatfTEprcCibcoComercial = (FmatfTEprcCibcoComercial) siafaDAO.findUniqueByProperties(FmatfTEprcCibcoComercial.class, " operaciones.idOper = ?  and catPeriodosContables.idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContables.getIdPeriodo());
												
												if(fmatfTEprcCibcoComercial == null){
													contadorErrores++;
													bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
													descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque no hay etapa actual "+operaciones.getNumeroContrato()+"@";
												}else{
													if(fmatfTEprcCibcoComercial.getEtapaActual() == null){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque no hay etapa actual "+operaciones.getNumeroContrato()+"@";
													}
												}
									
											}else {
												
												
												if(new Long(39L).equals(operaciones.getFmatfTCatPropietario().getIdPropietario())) {
													
													FmatfTEprcBancoppelCiConsumo fmatfTEprcBancoppelCiConsumo = (FmatfTEprcBancoppelCiConsumo) siafaDAO.findUniqueByProperties(FmatfTEprcBancoppelCiConsumo.class, " idOper = ?  and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContables.getIdPeriodo());
													
													if(fmatfTEprcBancoppelCiConsumo == null){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque no hay etapa actual "+operaciones.getNumeroContrato()+"@";
													}else{
														if(fmatfTEprcBancoppelCiConsumo.getEtapaActual() == null){
															contadorErrores++;
															bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
															descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque no hay etapa actual "+operaciones.getNumeroContrato()+"@";
														}
													}
													
												}
//												else if (new Long(40L).equals(operaciones.getFmatfTCatPropietario().getIdPropietario())) {
//													
//													FmatfTEprcBancoppelConsumo fmatfTEprcBancoppelConsumo = (FmatfTEprcBancoppelConsumo) siafaDAO.findUniqueByProperties(FmatfTEprcBancoppelConsumo.class, " idOper = ?  and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContables.getIdPeriodo());
//													
//													if(fmatfTEprcBancoppelConsumo == null){
//														contadorErrores++;
//														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque no hay etapa actual "+operaciones.getNumeroContrato()+"@";
//													}else{
//														if(fmatfTEprcBancoppelConsumo.getEtapaActual() == null){
//															contadorErrores++;
//															bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//															descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque no hay etapa actual "+operaciones.getNumeroContrato()+"@";
//														}
//													}
//													
//												}
												
												else {
													
													FmatfTEprcCibcoConsumo fmatfTEprcCibcoConsumo = (FmatfTEprcCibcoConsumo) siafaDAO.findUniqueByProperties(FmatfTEprcCibcoConsumo.class, " idOper = ?  and idPeriodo = ? ", operaciones.getIdOper(),catPeriodosContables.getIdPeriodo());
													
													if(fmatfTEprcCibcoConsumo == null){
														contadorErrores++;
														bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
														descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque no hay etapa actual "+operaciones.getNumeroContrato()+"@";
													}else{
														if(fmatfTEprcCibcoConsumo.getEtapaActual() == null){
															contadorErrores++;
															bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
															descripcionErrores += "PROVISIONAL"+"@NO_SE_TRASPASA---No se puede traspasar porque no hay etapa actual "+operaciones.getNumeroContrato()+"@";
														}
													}
													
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
			
			
			System.out.println("finalizacion de ciclo ...:"+bean.getContrato());
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR + "Error de sistema "+e.getLocalizedMessage());
		}
	}

	
	
	
	
	
	
	
}

