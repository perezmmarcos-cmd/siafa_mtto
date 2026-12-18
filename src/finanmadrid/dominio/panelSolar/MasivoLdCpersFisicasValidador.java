/**
 * 
 */
package finanmadrid.dominio.panelSolar;

import java.util.ArrayList;
import java.util.List;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.panelSolar.MasivoLdCpersFisicasBean;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.servicios.FilterService;

public class MasivoLdCpersFisicasValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	@SuppressWarnings("unused")
	private FilterService filterService;
	private String diferenciadorProceso;
	
	List<MasivoLdCpersFisicasBean> lectorExcel = new ArrayList<MasivoLdCpersFisicasBean>();
	
	public MasivoLdCpersFisicasValidador(SiafaDAO siafaDAO, FilterService filterService, String diferenciadorProceso) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
		this.diferenciadorProceso = diferenciadorProceso;
	}
	
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			Long   contadorErrores = 0L;
			String descripcionErrores = "";
			MasivoLdCpersFisicasBean bean = (MasivoLdCpersFisicasBean) objetoAValidar;
			lectorExcel.add(bean);
			
			if("MASIVO_LD".equals(diferenciadorProceso)) {
				
				
				System.out.println("finalizacion de ciclo ...:"+bean.getLd());
								
						if(!bean.getLd().isEmpty()) {
							bean.setLd(bean.getLd().trim());
						}
				
						if(bean.getLd() == null){
							contadorErrores++;
							bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "PROVISIONAL"+"@NO_EXISTEN_DATOS--falta info_en_getLd@";

						}else if(!bean.getLd().toString().matches("^[A-Z0-9]+$")) {
							contadorErrores++;
							bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							descripcionErrores += "PROVISIONAL"+"@NO_EXISTEN_DATOS--falta info_en_getLd@";

						}
						
						// ========================= OPERACIÓN / VEHÍCULO =========================
						if("N/A".equals(bean.getNuevoUsado())) {
							bean.setNuevoUsado("N");
						}
						if (bean.getNuevoUsado() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNuevoUsado@";
						} else if (!bean.getNuevoUsado().toString().matches("^[SN]$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNuevoUsado@";
						}

						if (bean.getCveTipoVehiculo() == null) {
							bean.setCveTipoVehiculo(15L);
						}
							
						if (bean.getCveTipoVehiculo() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoVehiculo@";
						} else if (bean.getCveTipoVehiculo() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoVehiculo@";
						}

						if (bean.getTasa() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getTasa@";
						} else if (bean.getTasa() < 0.0 || bean.getTasa() > 100.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getTasa@";
						}

						if (bean.getPlazoOriginal() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPlazoOriginal@";
						} else if (bean.getPlazoOriginal() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPlazoOriginal@";
						}

						if (bean.getPlazoNuevo() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPlazoNuevo@";
						} else if (bean.getPlazoNuevo() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPlazoNuevo@";
						}

						if (bean.getImporteFinanciarOriginal() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getImporteFinanciarOriginal@";
						} else if (bean.getImporteFinanciarOriginal() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getImporteFinanciarOriginal@";
						}

						if (bean.getSeguroAutoOriginal() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getSeguroAutoOriginal@";
						} else if (bean.getSeguroAutoOriginal() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getSeguroAutoOriginal@";
						}

						if (bean.getSeguroVidaOriginal() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getSeguroVidaOriginal@";
						} else if (bean.getSeguroVidaOriginal() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getSeguroVidaOriginal@";
						}

						if (bean.getAseguradoraVida() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAseguradoraVida@";
						} else if (!bean.getAseguradoraVida().matches("^(?=.*\\p{L})[\\p{L}\\p{N} .\\-]{2,60}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAseguradoraVida@";
						}

						if (bean.getAseguradoraAuto() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAseguradoraAuto@";
						} 


						if (bean.getLd() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getLd@";
						} else if (!bean.getLd().toString().matches("^[A-Z0-9]+$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getLd@";
						}

						if (bean.getCatOrigen() == null) {
							bean.setCatOrigen(0.0);
						}
						if (bean.getCatOrigen() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCatOrigen@";
						} else if (bean.getCatOrigen() < 0.0 || bean.getCatOrigen() > 100.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCatOrigen@";
						}

						if (bean.getMensualidadOrigen() == null) {
							bean.setMensualidadOrigen(0.0);
						}
						if (bean.getMensualidadOrigen() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMensualidadOrigen@";
						} else if (bean.getMensualidadOrigen() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMensualidadOrigen@";
						}
						if (bean.getValorVehiculo() == null) {
							bean.setValorVehiculo(1.0);
						}
						if (bean.getValorVehiculo() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getValorVehiculo@";
						} else if (bean.getValorVehiculo() <= 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getValorVehiculo@";
						}

						if (bean.getImporteFinanciarNuevo() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getImporteFinanciarNuevo@";
						} else if (bean.getImporteFinanciarNuevo() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getImporteFinanciarNuevo@";
						}

						if (bean.getCveUsoVehiculo() == null) {
						bean.setCveUsoVehiculo(1L);
						}
						if (bean.getCveUsoVehiculo() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveUsoVehiculo@";
						} else if (bean.getCveUsoVehiculo() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveUsoVehiculo@";
						}

						// ========================= DATOS PERSONALES =========================
						if (bean.getPaterno() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPaterno@";
						} else if (!bean.getPaterno().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPaterno@";
						}

						if(!"X".equals(bean.getMaterno())) {
							if (bean.getMaterno() == null) {
							    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMaterno@";
							} else if (!bean.getMaterno().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) {
							    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMaterno@";
							}	
						}
						

						if (bean.getNombre() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombre@";
						} else if (!bean.getNombre().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombre@";
						}

						if (bean.getFechaNacimiento() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFechaNacimiento@";
						}
						
						
						bean.setRfc(bean.getRfc().trim());
//						if(!"EIHL960727UN1".equals()) {
							if (bean.getRfc() == null) {
							    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getRfc@";
							} else if (!bean.getRfc().matches("^([A-ZÑ&]{3,4})[0-9]{6}([A-Z0-9]{3})$")) {
							    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
							    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getRfc@";
							}							
//						}


						if (bean.getSexo() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getSexo@";
						} else if (!bean.getSexo().matches("^(M|F|H)$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getSexo@";
						}

						if (bean.getCveEdoCivil() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveEdoCivil@";
						} else if (bean.getCveEdoCivil() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveEdoCivil@";
						}

						if (bean.getCveNacionalidad() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveNacionalidad@";
						} 
//						else if (!bean.getCveNacionalidad().matches("^[A-Z]{2,3}$")) {
//						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveNacionalidad@";
//						}
						if (bean.getCveGradoEstudios() == null) {
							bean.setCveGradoEstudios(1L);
						}
						if (bean.getCveGradoEstudios() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveGradoEstudios@";
						} else if (bean.getCveGradoEstudios() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveGradoEstudios@";
						}

						if (bean.getCveEstado() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveEstado@";
						} else if (bean.getCveEstado() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveEstado@";
						}

						if (bean.getDependiente() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getDependiente@";
						} else if (bean.getDependiente() < 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getDependiente@";
						}

						if (bean.getCurp() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCurp@";
						} 
//						else if (!bean.getCurp().matches("^[A-Z]{4}[0-9]{6}[HM][A-Z]{5}[A-Z0-9]{2}$")) {
//						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCurp@";
//						}




						if (bean.getCveVivienda() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveVivienda@";
						} else if (bean.getCveVivienda() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveVivienda@";
						}

						if (bean.getOcupadoCargoSiNo() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOcupadoCargoSiNo@";
						} 
//						else if (!bean.getOcupadoCargoSiNo().matches("^[SN]$")) {
//						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOcupadoCargoSiNo@";
//						}

//						if (bean.getCargo() == null) {
//						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCargo@";
//						} else if (!bean.getCargo().matches("^[A-Z0-9 ÁÉÍÓÚÜÑ.#'\\-]{2,}$")) {
//						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCargo@";
//						}

						if (bean.getCveTipoCalle() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoCalle@";
						} else if (bean.getCveTipoCalle() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoCalle@";
						}

						if (bean.getNombreCalle() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreCalle@";
						}


						if (bean.getIdTiposDomicilios() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdTiposDomicilios@";
						} else if (bean.getIdTiposDomicilios() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdTiposDomicilios@";
						}

						if (bean.getClaveCodigoPostal() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCodigoPostal@";
						} else if (!bean.getClaveCodigoPostal().matches("^[0-9]{5}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCodigoPostal@";
						}

						if (bean.getClaveEstado() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveEstado@";
						} else if (!bean.getClaveEstado().matches("^[A-Z0-9]{1,10}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveEstado@";
						}

						if (bean.getClaveCiudad() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCiudad@";
						} else if (!bean.getClaveCiudad().matches("^[A-Z0-9]{1,10}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCiudad@";
						}

						if (bean.getClaveColonia() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveColonia@";
						} else if (!bean.getClaveColonia().matches("^[A-Z0-9]{1,10}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveColonia@";
						}

						if (bean.getAntiguedadAnios() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadAnios@";
						} else if (bean.getAntiguedadAnios() < 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadAnios@";
						}

						if (bean.getAntiguedadMeses() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadMeses@";
						} else if (bean.getAntiguedadMeses() < 0L || bean.getAntiguedadMeses() > 11L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadMeses@";
						}

						if (bean.getCelularNumero() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCelularNumero@";
						}


						if (bean.getIdDatosPerNivel() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdDatosPerNivel@";
						} else if (bean.getIdDatosPerNivel() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdDatosPerNivel@";
						}

						// ========================= LABORAL =========================
						// (repite este patrón para cada campo laboral; por brevedad incluyo algunos)
						if (bean.getIdRegimenFiscal() == null) {
						   ;
//						   contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdRegimenFiscal@";
						} else if (bean.getIdRegimenFiscal() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdRegimenFiscal@";
						}
						if (bean.getCveProfesion() == null) {
							bean.setCveProfesion(315l);
						}
						if (bean.getCveProfesion() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveProfesion@";
						} else if (bean.getCveProfesion() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveProfesion@";
						}

						if (bean.getInicioLaboral() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getInicioLaboral@";
						}

						if (bean.getIdClienteEmpleado() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdClienteEmpleado@";
						} else if (bean.getIdClienteEmpleado() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdClienteEmpleado@";
						}

						// ... y así sucesivamente para:
						// idEmpleoInegi, idActividadEcoCnbv, fechaContratoActual, cveContrato,
						// puesto, empresa, cveActividad, idCatSectorEmpresa, actividadPrincipal,
						// emailLaborales, antiguedadAniosLaborales, antiguedadMesesLaborales,
						// cveTipoCalleLaborales, nombreCalleLaborales, numExternoLaborales,
						// numInternoLaborales, claveCodigoPostalLaborales, claveEstadoLaborales,
						// claveCiudadLaborales, claveColoniaLaborales, ladaOficina,
						// oficinaNumero, oficinaExt

						// ========================= INGRESOS / EGRESOS / PATRIMONIO =========================
						// (igual: null y rango/formato)
						if (bean.getBruto() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getBruto@";
						} else if (bean.getBruto() < 0.0) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getBruto@"; }

						if (bean.getNeto() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNeto@";
						} else if (bean.getNeto() < 0.0) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNeto@"; }

						// ... idem para egresoMensualFijo, egresoAlquilerHipoteca, variable,
						// conceptoVariable, otrosIngresos, conceptoOtrosIngresos,
						// vehiculoPropio (^[SN]$), vehiculoPropioDescripcion,
						// valorPatrimonio, valorPatrimonioDescripcion, idOrigenRecursos, efirma

						// ========================= REFERENCIAS =========================
						// (repite para cada campo con su regex / rango)
						if (bean.getPaternoReferenciaUno() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPaternoReferenciaUno@";
						} 
//						else if (!bean.getPaternoReferenciaUno().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) {
//						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPaternoReferenciaUno@";
//						}

						// ... idem para el resto de referencia uno y dos

						// ========================= IDENTIFICACIÓN =========================
						if (bean.getIdDocumento() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdDocumento@";
						} else if (bean.getIdDocumento() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdDocumento@";
						}

						
						bean.setNumeroIdentificacion(
								hildebrando.framework.util.StringUtils.replaceString(bean.getNumeroIdentificacion(), " ", "")
								);
								
								bean.setNumeroIdentificacion(  bean.getNumeroIdentificacion().toUpperCase()
								);
								
								
						if (bean.getNumeroIdentificacion() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumeroIdentificacion@";
						} else if (!bean.getNumeroIdentificacion().matches("^[A-Z0-9\\-]{3,25}$")) {
							
							
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumeroIdentificacion@";
						}

						if (bean.getFechaExpiracion() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFechaExpiracion@";
						}

						// ========================= AVAL =========================
					
						
						Boolean determinaAval = false;
						if(bean.getPaternoAval() != null) {
							if(!"".equals(bean.getPaternoAval())) {
								determinaAval = true;
							}
						}
						
						if(determinaAval) {
							
						
						
						if (bean.getCveParentescoAval() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveParentescoAval@";
						} else if (bean.getCveParentescoAval() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveParentescoAval@"; }

						if (bean.getPaternoAval() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPaternoAval@";
						} else if (!bean.getPaternoAval().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPaternoAval@"; }
						
						if (bean.getMaternoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMaternoAval@";
						} else if (!bean.getMaternoAval().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMaternoAval@";
						}

						if (bean.getNombreAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreAval@";
						} else if (!bean.getNombreAval().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreAval@";
						}

						if (bean.getFechaNacimientoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFechaNacimientoAval@";
						}

						if (bean.getRfcAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getRfcAval@";
						} 


						if (bean.getSexoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getSexoAval@";
						} else if (!bean.getSexoAval().matches("^(M|F|H)$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getSexoAval@";
						}

						if (bean.getCveEdoCivilAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveEdoCivilAval@";
						} else if (bean.getCveEdoCivilAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveEdoCivilAval@";
						}

						if (bean.getCveNacionalidadAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveNacionalidadAval@";
						} 

						if("N/A".equals(bean.getCveGradoEstudiosAval() )){
							bean.setCveGradoEstudiosAval(1L);
						}
						if (bean.getCveGradoEstudiosAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveGradoEstudiosAval@";
						} else if (bean.getCveGradoEstudiosAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveGradoEstudiosAval@";
						}

						if (bean.getCveEstadoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveEstadoAval@";
						} else if (bean.getCveEstadoAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveEstadoAval@";
						}

						if (bean.getDependienteAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getDependienteAval@";
						} else if (bean.getDependienteAval() < 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getDependienteAval@";
						}

						if (bean.getCurpAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCurpAval@";
						} 




						if (bean.getCveViviendaAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveViviendaAval@";
						} else if (bean.getCveViviendaAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveViviendaAval@";
						}

						if (bean.getOcupadoCargoSiNoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOcupadoCargoSiNoAval@";
						} 

						if (bean.getCveTipoCalleAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoCalleAval@";
						} else if (bean.getCveTipoCalleAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoCalleAval@";
						}

						if (bean.getNombreCalleAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreCalleAval@";
						} 

						if (bean.getNumExternoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumExternoAval@";
						} else if (!bean.getNumExternoAval().matches("^[A-Z0-9\\-]+$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumExternoAval@";
						}

						if (bean.getNumInternoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumInternoAval@";
						} else if (!bean.getNumInternoAval().matches("^[A-Z0-9\\-]+$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumInternoAval@";
						}

						if (bean.getIdTiposDomiciliosAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdTiposDomiciliosAval@";
						} else if (bean.getIdTiposDomiciliosAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdTiposDomiciliosAval@";
						}

						if (bean.getClaveCodigoPostalAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCodigoPostalAval@";
						} else if (!bean.getClaveCodigoPostalAval().matches("^[0-9]{5}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCodigoPostalAval@";
						}

						if (bean.getClaveEstadoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveEstadoAval@";
						} else if (!bean.getClaveEstadoAval().matches("^[A-Z0-9]{1,10}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveEstadoAval@";
						}

						if (bean.getClaveCiudadAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCiudadAval@";
						} else if (!bean.getClaveCiudadAval().matches("^[A-Z0-9]{1,10}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCiudadAval@";
						}

						if (bean.getClaveColoniaAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveColoniaAval@";
						} else if (!bean.getClaveColoniaAval().matches("^[A-Z0-9]{1,10}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveColoniaAval@";
						}

						if (bean.getAntiguedadAniosAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadAniosAval@";
						} else if (bean.getAntiguedadAniosAval() < 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadAniosAval@";
						}

						if (bean.getAntiguedadMesesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadMesesAval@";
						} else if (bean.getAntiguedadMesesAval() < 0L || bean.getAntiguedadMesesAval() > 11L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadMesesAval@";
						}

						if (bean.getLadaCelularAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getLadaCelularAval@";
						} else if (!bean.getLadaCelularAval().matches("^[0-9]{2,4}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getLadaCelularAval@";
						}

						if (bean.getCelularNumeroAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCelularNumeroAval@";
						} else if (!bean.getCelularNumeroAval().matches("^[0-9]{7,10}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCelularNumeroAval@";
						}

						if (bean.getIdRegimenFiscalAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdRegimenFiscalAval@";
						} else if (bean.getIdRegimenFiscalAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdRegimenFiscalAval@";
						}

						if (bean.getCveProfesionAval() == null) {
							bean.setCveProfesionAval(315l);
						}
						if (bean.getCveProfesionAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveProfesionAval@";
						} else if (bean.getCveProfesionAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveProfesionAval@";
						}

						if (bean.getInicioLaboralAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getInicioLaboralAval@";
						}

						if (bean.getIdClienteEmpleadoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdClienteEmpleadoAval@";
						} else if (bean.getIdClienteEmpleadoAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdClienteEmpleadoAval@";
						}

						if (bean.getIdEmpleoInegiAval() == null) {
							bean.setIdEmpleoInegiAval(1L);
						}
						if (bean.getIdEmpleoInegiAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdEmpleoInegiAval@";
						} else if (bean.getIdEmpleoInegiAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdEmpleoInegiAval@";
						}

						if (bean.getIdActividadEcoCnbvAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdActividadEcoCnbvAval@";
						} else if (bean.getIdActividadEcoCnbvAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdActividadEcoCnbvAval@";
						}

						if (bean.getFechaContratoActualAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFechaContratoActualAval@";
						}

						if (bean.getCveContratoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveContratoAval@";
						} else if (bean.getCveContratoAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveContratoAval@";
						}

						if (bean.getPuestoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPuestoAval@";
						}

						if (bean.getEmpresaAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEmpresaAval@";
						} 
						if (bean.getCveActividadAval() == null) {
							bean.setCveActividadAval(1L);
						}
							
						if (bean.getCveActividadAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveActividadAval@";
						} else if (bean.getCveActividadAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveActividadAval@";
						}

						if (bean.getIdCatSectorEmpresaAval() == null) {
							bean.setIdCatSectorEmpresaAval(1L);
						}
						if (bean.getIdCatSectorEmpresaAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdCatSectorEmpresaAval@";
						} else if (bean.getIdCatSectorEmpresaAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdCatSectorEmpresaAval@";
						}

						if (bean.getActividadPrincipalAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getActividadPrincipalAval@";
						} 




						if (bean.getAntiguedadAniosLaboralesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadAniosLaboralesAval@";
						} else if (bean.getAntiguedadAniosLaboralesAval() < 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadAniosLaboralesAval@";
						}

						if (bean.getAntiguedadMesesLaboralesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadMesesLaboralesAval@";
						} else if (bean.getAntiguedadMesesLaboralesAval() < 0L || bean.getAntiguedadMesesLaboralesAval() > 11L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadMesesLaboralesAval@";
						}

						if (bean.getCveTipoCalleLaboralesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoCalleLaboralesAval@";
						} else if (bean.getCveTipoCalleLaboralesAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoCalleLaboralesAval@";
						}

						if (bean.getNombreCalleLaboralesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreCalleLaboralesAval@";
						} 

						if (bean.getNumExternoLaboralesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumExternoLaboralesAval@";
						} else if (!bean.getNumExternoLaboralesAval().matches("^[A-Z0-9\\-]+$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumExternoLaboralesAval@";
						}

						if (bean.getClaveCodigoPostalLaboralesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCodigoPostalLaboralesAval@";
						} else if (!bean.getClaveCodigoPostalLaboralesAval().matches("^[0-9]{5}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCodigoPostalLaboralesAval@";
						}

						if (bean.getClaveEstadoLaboralesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveEstadoLaboralesAval@";
						} else if (!bean.getClaveEstadoLaboralesAval().matches("^[A-Z0-9]{1,10}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveEstadoLaboralesAval@";
						}

						if (bean.getClaveCiudadLaboralesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCiudadLaboralesAval@";
						} else if (!bean.getClaveCiudadLaboralesAval().matches("^[A-Z0-9]{1,10}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCiudadLaboralesAval@";
						}

						if (bean.getClaveColoniaLaboralesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveColoniaLaboralesAval@";
						} else if (!bean.getClaveColoniaLaboralesAval().matches("^[A-Z0-9]{1,10}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveColoniaLaboralesAval@";
						}

						if (bean.getLadaOficinaAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getLadaOficinaAval@";
						} else if (!bean.getLadaOficinaAval().matches("^[0-9]{2,4}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getLadaOficinaAval@";
						}

						if (bean.getOficinaNumeroAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOficinaNumeroAval@";
						} else if (!bean.getOficinaNumeroAval().matches("^[0-9]{7,10}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOficinaNumeroAval@";
						}

						if (bean.getOficinaExtAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOficinaExtAval@";
						} else if (!bean.getOficinaExtAval().matches("^[0-9]{1,6}$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOficinaExtAval@";
						}

						if (bean.getBrutoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getBrutoAval@";
						} else if (bean.getBrutoAval() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getBrutoAval@";
						}

						if (bean.getNetoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNetoAval@";
						} else if (bean.getNetoAval() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNetoAval@";
						}

						if (bean.getEgresoMensualFijoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEgresoMensualFijoAval@";
						} else if (bean.getEgresoMensualFijoAval() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEgresoMensualFijoAval@";
						}
						if (bean.getEgresoAlquilerHipotecaAval() == null) {
							bean.setEgresoAlquilerHipotecaAval(0.0);
						}
						if (bean.getEgresoAlquilerHipotecaAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEgresoAlquilerHipotecaAval@";
						} else if (bean.getEgresoAlquilerHipotecaAval() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEgresoAlquilerHipotecaAval@";
						}

						if (bean.getVariableAval() == null) {
							bean.setVariableAval(0.0);
						}
						if (bean.getVariableAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getVariableAval@";
						} else if (bean.getVariableAval() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getVariableAval@";
						}

						if (bean.getConceptoVariableAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getConceptoVariableAval@";
						} 

						if (bean.getOtrosIngresosAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOtrosIngresosAval@";
						} else if (bean.getOtrosIngresosAval() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOtrosIngresosAval@";
						}

						if (bean.getConceptoOtrosIngresosAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getConceptoOtrosIngresosAval@";
						}

						if (bean.getVehiculoPropioAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getVehiculoPropioAval@";
						} else if (!bean.getVehiculoPropioAval().matches("^[SN]$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getVehiculoPropioAval@";
						}

						if (bean.getVehiculoPropioDescripcionAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getVehiculoPropioDescripcionAval@";
						} 
						
						if (bean.getValorPatrimonioAval() == null) {
							bean.setValorPatrimonioAval(0.0);
						}
							
							
						if (bean.getValorPatrimonioAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getValorPatrimonioAval@";
						} else if (bean.getValorPatrimonioAval() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getValorPatrimonioAval@";
						}

						if (bean.getValorPatrimonioDescripcionAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getValorPatrimonioDescripcionAval@";
						} 

						if (bean.getIdOrigenRecursosAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdOrigenRecursosAval@";
						} else if (bean.getIdOrigenRecursosAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdOrigenRecursosAval@";
						}

						if (bean.getEfirmaAval() == null) {
							bean.setEfirmaAval( "SINDATO");
						}
						if (bean.getEfirmaAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEfirmaAval@";
						}

						if (bean.getIdDocumentoAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdDocumentoAval@";
						} else if (bean.getIdDocumentoAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdDocumentoAval@";
						}

						if (bean.getNumeroIdentificacionAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumeroIdentificacionAval@";
						} else if (!bean.getNumeroIdentificacionAval().matches("^[A-Z0-9\\-]{4,}$")) {
						    // Ajusta longitud/alfabeto según el documento que uses
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumeroIdentificacionAval@";
						}

						if (bean.getFechaExpiracionAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFechaExpiracionAval@";
						}
						
						
						}
						
						
						
						
						
						
						
						// Referencia Uno
						if (bean.getMaternoReferenciaUno() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMaternoReferenciaUno@";
						} 
//						else if (!bean.getMaternoReferenciaUno().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMaternoReferenciaUno@"; }

						if (bean.getNombreReferenciaUno() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreReferenciaUno@";
						} 
//						else if (!bean.getNombreReferenciaUno().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreReferenciaUno@"; }

						
						if (bean.getAniosConocerloReferenciaUno() == null) {
							bean.setAniosConocerloReferenciaUno(0l);
						}
							
						if (bean.getAniosConocerloReferenciaUno() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAniosConocerloReferenciaUno@";
						} else if (bean.getAniosConocerloReferenciaUno() < 0L || bean.getAniosConocerloReferenciaUno() > 120L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@VALOR_FUERA_RANGO--getAniosConocerloReferenciaUno@"; }

						if (bean.getCveParentescoReferenciaUno() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveParentescoReferenciaUno@";
						} else if (bean.getCveParentescoReferenciaUno() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_VALIDO--getCveParentescoReferenciaUno@"; }

						if(!bean.getLadaReferenciaUno().isEmpty()) {
							if(bean.getLadaReferenciaUno().length()==1) {
								bean.setLadaReferenciaUno("00"+bean.getLadaReferenciaUno());
							}
						}
						
						bean.setLadaReferenciaUno(bean.getLadaReferenciaUno().trim());
						
						if (bean.getLadaReferenciaUno() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getLadaReferenciaUno@";
						} else if (!bean.getLadaReferenciaUno().matches("^[0-9]{2,4}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@FORMATO_INCORRECTO--getLadaReferenciaUno@"; }

						if(!bean.getNumeroReferenciaUno().isEmpty()) {
							bean.setNumeroReferenciaUno(bean.getNumeroReferenciaUno().trim()); 
						}
						if (bean.getNumeroReferenciaUno() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumeroReferenciaUno@";
						} else if (!bean.getNumeroReferenciaUno().matches("^[0-9]{7,10}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@FORMATO_INCORRECTO--getNumeroReferenciaUno@"; }

						if("N/A".equals(bean.getExtensionReferenciaUno())){
							bean.setExtensionReferenciaUno("0");
						}
						if (bean.getExtensionReferenciaUno() != null && !bean.getExtensionReferenciaUno().isEmpty()
						        && !bean.getExtensionReferenciaUno().matches("^[0-9]{1,6}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@FORMATO_INCORRECTO--getExtensionReferenciaUno@"; }

						if (bean.getCveTipoTelefonoReferenciaUno() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoTelefonoReferenciaUno@";
						} else if (bean.getCveTipoTelefonoReferenciaUno() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_VALIDO--getCveTipoTelefonoReferenciaUno@"; }

						// Referencia Dos
						if (bean.getPaternoReferenciaDos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPaternoReferenciaDos@";
						} 
//						else if (!bean.getPaternoReferenciaDos().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPaternoReferenciaDos@"; }

						if (bean.getMaternoReferenciaDos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMaternoReferenciaDos@";
						} 
//						else if (!bean.getMaternoReferenciaDos().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMaternoReferenciaDos@"; }

						if (bean.getNombreReferenciaDos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreReferenciaDos@";
						} 
//						else if (!bean.getNombreReferenciaDos().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreReferenciaDos@"; }

						if (bean.getAniosConocerloReferenciaDos() == null) { 
							bean.setAniosConocerloReferenciaDos(0l);
						}
						
						if (bean.getAniosConocerloReferenciaDos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAniosConocerloReferenciaDos@";
						} else if (bean.getAniosConocerloReferenciaDos() < 0L || bean.getAniosConocerloReferenciaDos() > 120L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@VALOR_FUERA_RANGO--getAniosConocerloReferenciaDos@"; }

						if (bean.getCveParentescoReferenciaDos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveParentescoReferenciaDos@";
						} else if (bean.getCveParentescoReferenciaDos() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_VALIDO--getCveParentescoReferenciaDos@"; }

						if (bean.getLadaReferenciaDos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getLadaReferenciaDos@";
						} else if (!bean.getLadaReferenciaDos().matches("^[0-9]{2,4}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@FORMATO_INCORRECTO--getLadaReferenciaDos@"; }

						bean.setNumeroReferenciaDos(bean.getNumeroReferenciaDos().replace(" ", ""));
						if(!bean.getNumeroReferenciaDos().isEmpty()) {
							bean.setNumeroReferenciaDos(bean.getNumeroReferenciaDos().trim()); 
						}
						if (bean.getNumeroReferenciaDos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumeroReferenciaDos@";
						} else if (!bean.getNumeroReferenciaDos().matches("^[0-9]{7,10}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@FORMATO_INCORRECTO--getNumeroReferenciaDos@"; }

						if("N/A".equals(bean.getExtensionReferenciaDos())){
							bean.setExtensionReferenciaDos("0");
						}
						if (bean.getExtensionReferenciaDos() != null && !bean.getExtensionReferenciaDos().isEmpty()
						        && !bean.getExtensionReferenciaDos().matches("^[0-9]{1,6}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@FORMATO_INCORRECTO--getExtensionReferenciaDos@"; }

						if (bean.getCveTipoTelefonoReferenciaDos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoTelefonoReferenciaDos@";
						} else if (bean.getCveTipoTelefonoReferenciaDos() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_VALIDO--getCveTipoTelefonoReferenciaDos@"; }

						
						if (bean.getEgresoMensualFijo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEgresoMensualFijo@";
					} else if (bean.getEgresoMensualFijo() < 0.0) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEgresoMensualFijo@"; }

						if (bean.getEgresoAlquilerHipoteca() == null) { 
							bean.setEgresoAlquilerHipoteca(0.0);
						}
							
					if (bean.getEgresoAlquilerHipoteca() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEgresoAlquilerHipoteca@";
					} else if (bean.getEgresoAlquilerHipoteca() < 0.0) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEgresoAlquilerHipoteca@"; }
					
					if (bean.getVariable() == null) {
						bean.setVariable(0.0);
					}
						
					if (bean.getVariable() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getVariable@";
					} else if (bean.getVariable() < 0.0) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getVariable@"; }

					if (bean.getConceptoVariable() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getConceptoVariable@";
					} 
//					else if (!bean.getConceptoVariable().matches("^[A-Z0-9 ÁÉÍÓÚÜÑ.#'\\-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getConceptoVariable@"; }

					if (bean.getOtrosIngresos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOtrosIngresos@";
					} else if (bean.getOtrosIngresos() < 0.0) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOtrosIngresos@"; }

					if (bean.getConceptoOtrosIngresos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getConceptoOtrosIngresos@";
					} //else if (!bean.getConceptoOtrosIngresos().matches("^[A-Z0-9 ÁÉÍÓÚÜÑ.#'\\-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    //descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getConceptoOtrosIngresos@"; }

					if (bean.getVehiculoPropio() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getVehiculoPropio@";
					} 
//					else if (!bean.getVehiculoPropio().matches("^[SN]$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getVehiculoPropio@"; }

					if (bean.getVehiculoPropioDescripcion() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getVehiculoPropioDescripcion@";
					} 
//					else if (!bean.getVehiculoPropioDescripcion().matches("^[A-Z0-9 ÁÉÍÓÚÜÑ.#'\\-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getVehiculoPropioDescripcion@"; }

					if (bean.getValorPatrimonio() == null ||"N/A".equals(bean.getValorPatrimonio())) { 
						bean.setValorPatrimonio(0.0);
					}
					
					if (bean.getValorPatrimonio() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getValorPatrimonio@";
					} else if (bean.getValorPatrimonio() < 0.0) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getValorPatrimonio@"; }

					if (bean.getValorPatrimonioDescripcion() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getValorPatrimonioDescripcion@";
					} 
//					else if (!bean.getValorPatrimonioDescripcion().matches("^[A-Z0-9 ÁÉÍÓÚÜÑ.#'\\-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getValorPatrimonioDescripcion@"; }

					if (bean.getIdOrigenRecursos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdOrigenRecursos@";
					} else if (bean.getIdOrigenRecursos() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdOrigenRecursos@"; }

					
					bean.setEfirma(bean.getEfirma().replace(" ", ""));
					if (bean.getEfirma() == null||"".equals(bean.getEfirma())||" ".equals(bean.getEfirma())||"NO APLICA".equals(bean.getEfirma())) {
						bean.setEfirma("SINDATO");
					}
					if (bean.getEfirma() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEfirma@";
					} else if (!bean.getEfirma().matches("^[A-Z0-9]+$")) { // ajusta si aceptas minúsculas/base64
					    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
					    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEfirma@";
					}
					if (bean.getIdEmpleoInegi() == null) { 
						bean.setIdEmpleoInegi(1L);
					}

					if (bean.getIdEmpleoInegi() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdEmpleoInegi@";
				} else if (bean.getIdEmpleoInegi() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdEmpleoInegi@"; }

//				if (bean.getIdActividadEcoCnbv() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdActividadEcoCnbv@";
//				} else if (bean.getIdActividadEcoCnbv() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdActividadEcoCnbv@"; }

				if (bean.getFechaContratoActual() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFechaContratoActual@"; }

				if (bean.getCveContrato() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveContrato@";
				} else if (bean.getCveContrato() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveContrato@"; }

				if (bean.getPuesto() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPuesto@";
				} 
//				else if (!bean.getPuesto().matches("^[A-Z0-9 ÁÉÍÓÚÜÑ.#'\\-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPuesto@"; }

				if (bean.getEmpresa() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEmpresa@";
				} 
//				else if (!bean.getEmpresa().matches("^[A-Z0-9 ÁÉÍÓÚÜÑ.#'\\-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEmpresa@"; }

				if (bean.getCveActividad() == null) { 
					bean.setCveActividadAval(1L);
				}
				if (bean.getCveActividad() == null) {
					bean.setCveActividad(1L);
				}
				if (bean.getCveActividad() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveActividad@";
				} else if (bean.getCveActividad() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveActividad@"; }
				if (bean.getIdCatSectorEmpresa() == null) { 
					bean.setIdCatSectorEmpresa(1L);
				}
				
				
				if (bean.getIdCatSectorEmpresa() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdCatSectorEmpresa@";
				} else if (bean.getIdCatSectorEmpresa() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdCatSectorEmpresa@"; }

				if (bean.getActividadPrincipal() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getActividadPrincipal@";
				} 
//				else if (!bean.getActividadPrincipal().matches("^[A-Z0-9 ÁÉÍÓÚÜÑ.#'\\-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getActividadPrincipal@"; }



				if (bean.getAntiguedadAniosLaborales() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadAniosLaborales@";
				} else if (bean.getAntiguedadAniosLaborales() < 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadAniosLaborales@"; }

				if (bean.getAntiguedadMesesLaborales() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadMesesLaborales@";
				} else if (bean.getAntiguedadMesesLaborales() < 0L || bean.getAntiguedadMesesLaborales() > 11L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAntiguedadMesesLaborales@"; }

				if (bean.getCveTipoCalleLaborales() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoCalleLaborales@";
				} 
//				else if (bean.getCveTipoCalleLaborales() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
//				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoCalleLaborales@"; }

				if (bean.getNombreCalleLaborales() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreCalleLaborales@";
				} 
				

				if (bean.getClaveCodigoPostalLaborales() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCodigoPostalLaborales@";
				} else if (!bean.getClaveCodigoPostalLaborales().matches("^[0-9]{5}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCodigoPostalLaborales@"; }

				if (bean.getClaveEstadoLaborales() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveEstadoLaborales@";
				} else if (!bean.getClaveEstadoLaborales().matches("^[A-Z0-9]{1,10}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveEstadoLaborales@"; }

				if (bean.getClaveCiudadLaborales() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCiudadLaborales@";
				} else if (!bean.getClaveCiudadLaborales().matches("^[A-Z0-9]{1,10}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCiudadLaborales@"; }

				if (bean.getClaveColoniaLaborales() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveColoniaLaborales@";
				} else if (!bean.getClaveColoniaLaborales().matches("^[A-Z0-9]{1,10}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveColoniaLaborales@"; }

				

					
						
						//si hay errores en el contador, se manda a bitacora
						if(contadorErrores > 0){
							String erroresSinDobleArroba =  descripcionErrores.replace("@@", "@");
							throw new ValidationException(erroresSinDobleArroba);
						}
			
		}
			
			
			System.out.println("finalizacion de ciclo ...:"+bean.getLd());
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR + "Error de sistema "+e.getLocalizedMessage());
		}
	}

	
	
	
	
	
	
	
}

