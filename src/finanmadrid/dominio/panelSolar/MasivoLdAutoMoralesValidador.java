/**
 * 
 */
package finanmadrid.dominio.panelSolar;

import java.util.ArrayList;
import java.util.List;

import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.panelSolar.MasivoLdAutoMoralesBean;
import finanmadrid.persistencia.servicios.FilterService;

public class MasivoLdAutoMoralesValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	@SuppressWarnings("unused")
	private FilterService filterService;
	private String diferenciadorProceso;
	
	List<MasivoLdAutoMoralesBean> lectorExcel = new ArrayList<MasivoLdAutoMoralesBean>();
	
	public MasivoLdAutoMoralesValidador(SiafaDAO siafaDAO, FilterService filterService, String diferenciadorProceso) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
		this.diferenciadorProceso = diferenciadorProceso;
	}
	
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			Long   contadorErrores = 0L;
			String descripcionErrores = "";
			MasivoLdAutoMoralesBean bean = (MasivoLdAutoMoralesBean) objetoAValidar;
			lectorExcel.add(bean);
			
			if("MASIVO_LD".equals(diferenciadorProceso)) {
				
				
				System.out.println("finalizacion de ciclo ...:"+bean.getLd());
								
				
				
				// ======= GENERALES =======
				if (bean.getRazonSocial() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getRazonSocial@";
				} 

				if (bean.getRfc() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getRfc@";
				} 


				if (bean.getIdDatosPerNivel() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdDatosPerNivel@";
				} else if (bean.getIdDatosPerNivel() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdDatosPerNivel@"; }

				if (bean.getEmail() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEmail@";
				} else if (!bean.getEmail().matches("(?i)^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEmail@"; }

				if (bean.getPaginaWeb() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPaginaWeb@";
				} else if (!bean.getPaginaWeb().matches("(?i)^(https?://)?[A-Z0-9.-]+\\.[A-Z]{2,}(/.*)?$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPaginaWeb@"; }

				if (bean.getLd() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getLd@";
				} else if (!bean.getLd().matches("^[A-Z0-9]{1,30}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getLd@"; }

				if (bean.getCveTipoCalle() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoCalle@";
				} else if (bean.getCveTipoCalle() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveTipoCalle@"; }

				if (bean.getNombreCalle() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreCalle@";
				} 



				if (bean.getIdTiposDomicilios() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdTiposDomicilios@";
				} else if (bean.getIdTiposDomicilios() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdTiposDomicilios@"; }

				if (bean.getClaveCodigoPostal() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCodigoPostal@";
				} else if (!bean.getClaveCodigoPostal().matches("^\\d{5}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCodigoPostal@"; }

				if (bean.getClaveEstado() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveEstado@";
				} else if (!bean.getClaveEstado().matches("^\\d+$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveEstado@"; }

				if (bean.getClaveCiudad() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCiudad@";
				} else if (!bean.getClaveCiudad().matches("^\\d+$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveCiudad@"; }

				if (bean.getClaveColonia() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveColonia@";
				} else if (!bean.getClaveColonia().matches("^\\d+$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getClaveColonia@"; }


				if (bean.getCelularNumero() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCelularNumero@";
				} 

				if (bean.getTasa() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getTarifa@";
				} else if (bean.getTasa() <= 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getTarifa@"; }

				if (bean.getPlazoOriginal() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPlazoOriginal@";
				} else if (bean.getPlazoOriginal() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPlazoOriginal@"; }

				if (bean.getPlazoNuevo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPlazoNuevo@";
				} else if (bean.getPlazoNuevo() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPlazoNuevo@"; }

				if (bean.getSeguroAuto() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getSeguroAuto@";
				} else if (bean.getSeguroAuto() <= 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getSeguroAuto@"; }

				if (bean.getImporteFinanciarOriginal() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getImporteFinanciarOriginal@";
				} else if (bean.getImporteFinanciarOriginal() <= 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getImporteFinanciarOriginal@"; }

				if (bean.getAseguradoraAuto() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAseguradoraAuto@";
				} 


				if (bean.getCatOrigen() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCatOrigen@";
				} 

				if (bean.getMensualidadOrigen() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMensualidadOrigen@";
				} 

				if (bean.getValorVehiculo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getValorVehiculo@";
				} 

				if (bean.getImporteFinanciarNuevo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getImporteFinanciarNuevo@";
				} else if (bean.getImporteFinanciarNuevo() <= 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getImporteFinanciarNuevo@"; }

				// ======= JURÍDICA =======
				if (bean.getRepresentanteLegal() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getRepresentanteLegal@";
				} 


				if (bean.getRfcRepresentanteLegal() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getRfcRepresentanteLegal@";
				} 


				if (bean.getEscrituraPublica() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEscrituraPublica@";
				} 


				if (bean.getFechaEscrituraPublica() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFechaEscrituraPublica@"; }

				if (bean.getNumNotario() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumNotario@";
				} else if (!bean.getNumNotario().matches("^\\d{1,6}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumNotario@"; }

				if (bean.getNombreNotario() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreNotario@";
				} 


				if (bean.getFolioMercantil() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFolioMercantil@";
				} else if (!bean.getFolioMercantil().matches("^[A-Z0-9\\-]{2,30}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFolioMercantil@"; }

				if (bean.getEscrituraPoderes() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEscrituraPoderes@";
				} 


				if (bean.getFechaEscrituraPoderes() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFechaEscrituraPoderes@"; }

				if (bean.getNumNotarioPoderes() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumNotarioPoderes@";
				} else if (!bean.getNumNotarioPoderes().matches("^\\d{1,6}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumNotarioPoderes@"; }

				if (bean.getNombreNotarioPoderes() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreNotarioPoderes@";
				} 


				if (bean.getFolioPoderes() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFolioPoderes@";
				} else if (!bean.getFolioPoderes().matches("^[A-Z0-9\\-]{2,30}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFolioPoderes@"; }

				// ======= ECONÓMICA =======
				if (bean.getNumEmpleados() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumEmpleados@";
				} else if (bean.getNumEmpleados() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumEmpleados@"; }

				if (bean.getActivo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getActivo@";
				} 

				if (bean.getPasivo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPasivo@";
				} 
				

				if (bean.getDeudores() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getDeudores@";
				} else if (bean.getDeudores() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getDeudores@"; }

				if (bean.getAcredores() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAcredores@";
				} else if (bean.getAcredores() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getAcredores@"; }

				if (bean.getCapitalSocial() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCapitalSocial@";
				} else if (bean.getCapitalSocial() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCapitalSocial@"; }

				if (bean.getCapitalContable() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCapitalContable@";
				} else if (bean.getCapitalContable() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCapitalContable@"; }

				if (bean.getFacturacionUltimoMes() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFacturacionUltimoMes@";
				} 


				if (bean.getFacturacionUltimoEjercicio() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFacturacionUltimoEjercicio@";
				} 

				if (bean.getUtilidadUltimoEjercicio() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getUtilidadUltimoEjercicio@";
				} else if (bean.getUtilidadUltimoEjercicio() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getUtilidadUltimoEjercicio@"; }

				if (bean.getOtrosPasivos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOtrosPasivos@";
				} else if (bean.getOtrosPasivos() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getOtrosPasivos@"; }

				if (bean.getProveedores() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getProveedores@";
				} else if (bean.getProveedores() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getProveedores@"; }

				if (bean.getPasivoCortoPlazo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPasivoCortoPlazo@";
				} else if (bean.getPasivoCortoPlazo() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPasivoCortoPlazo@"; }

				if (bean.getPasivoLargoPlazo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPasivoLargoPlazo@";
				} else if (bean.getPasivoLargoPlazo() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPasivoLargoPlazo@"; }

				if (bean.getActivoFijo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getActivoFijo@";
				} else if (bean.getActivoFijo() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getActivoFijo@"; }

				if (bean.getActivoCirculante() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getActivoCirculante@";
				} else if (bean.getActivoCirculante() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getActivoCirculante@"; }

				if (bean.getIdOrigenRecursos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdOrigenRecursos@";
				} else if (bean.getIdOrigenRecursos() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdOrigenRecursos@"; }

				if (bean.getDescripcionOrigenRecursos() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getDescripcionOrigenRecursos@";
				} 

				if (bean.getDetalleOrigenOtros() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getDetalleOrigenOtros@";
				} 


				if (bean.getUtilidadOperativaActual() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getUtilidadOperativaActual@";
				} else if (bean.getUtilidadOperativaActual() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getUtilidadOperativaActual@"; }

				if (bean.getUtilidadOperativaAnterior() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getUtilidadOperativaAnterior@";
				} else if (bean.getUtilidadOperativaAnterior() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getUtilidadOperativaAnterior@"; }

				if (bean.getEbitda() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEbitda@";
				} else if (bean.getEbitda() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEbitda@"; }

				if (bean.getBancosCortoPlazo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getBancosCortoPlazo@";
				} else if (bean.getBancosCortoPlazo() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getBancosCortoPlazo@"; }

				if (bean.getFilialesCortoPlazo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFilialesCortoPlazo@";
				} else if (bean.getFilialesCortoPlazo() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFilialesCortoPlazo@"; }

				if (bean.getBancosLargoPlazo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getBancosLargoPlazo@";
				} else if (bean.getBancosLargoPlazo() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getBancosLargoPlazo@"; }

				if (bean.getFilialesLargoPlazo() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFilialesLargoPlazo@";
				} else if (bean.getFilialesLargoPlazo() < 0.0D) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFilialesLargoPlazo@"; }

				if (bean.getValorCapacidadPago() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getValorCapacidadPago@";
				} 

				// ======= REFERENCIA COMERCIAL / ACCIONISTAS =======


				if (bean.getPaternoAccionista() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getPaternoAccionista@";
				} 

				if (bean.getMaternoAccionista() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMaternoAccionista@";
				} else if (!bean.getMaternoAccionista().matches("^[A-ZÁÉÍÓÚÜÑ .'-]{2,}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getMaternoAccionista@"; }

				if (bean.getFechaNacimientoAccionista() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFechaNacimientoAccionista@"; }

				if (bean.getRfcAccionista() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getRfcAccionista@";
				} 


				if (bean.getNombreAccionista() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNombreAccionista@";
				}

				if (bean.getCargoPublico() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCargoPublico@";
				} else if (!bean.getCargoPublico().matches("^(?=.*[A-ZÁÉÍÓÚÜÑ])[A-Z0-9 ÁÉÍÓÚÜÑ.'\\-]{2,60}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCargoPublico@"; }

				if (bean.getParticipacionPorcentaje() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getParticipacionPorcentaje@";
				} else if (bean.getParticipacionPorcentaje() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getParticipacionPorcentaje@"; }

				if (bean.getParticipacionMonto() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getParticipacionMonto@";
				} 

				// ======= DOCUMENTOS =======
				if (bean.getIdDocumento() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdDocumento@";
				} else if (bean.getIdDocumento() <= 0L) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getIdDocumento@"; }

				if (bean.getNumeroIdentificacion() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumeroIdentificacion@";
				} else if (!bean.getNumeroIdentificacion().matches("^(?=.*[A-Z0-9])[A-Z0-9 \\-]{2,30}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumeroIdentificacion@"; }

				if (bean.getFechaExpiracion() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFechaExpiracion@";
				} else if (!bean.getFechaExpiracion().matches("^\\d{2}/\\d{2}/\\d{4}$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getFechaExpiracion@"; }

				// ======= VEHÍCULO =======
				if (bean.getNuevoUsado() == null) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNuevoUsado@";
				} else if (!bean.getNuevoUsado().matches("^[SN]$")) { contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
				    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNuevoUsado@"; }

				
				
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

						if (bean.getEmailAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEmailAval@";
						} else if (!bean.getEmailAval().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEmailAval@";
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
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveActividadAval@";
						} else if (bean.getCveActividadAval() <= 0L) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getCveActividadAval@";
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

						if (bean.getEmailLaboralesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEmailLaboralesAval@";
						} else if (!bean.getEmailLaboralesAval().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEmailLaboralesAval@";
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


						if (bean.getNumInternoLaboralesAval() == null) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumInternoLaboralesAval@";
						} else if (!bean.getNumInternoLaboralesAval().matches("^[A-Z0-9\\-]+$")) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getNumInternoLaboralesAval@";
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
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEgresoAlquilerHipotecaAval@";
						} else if (bean.getEgresoAlquilerHipotecaAval() < 0.0) {
						    contadorErrores++; bean.setDeterminanteGuardarDato("ERROR_AL_GUARDAR");
						    descripcionErrores += "PROVISIONAL@NO_EXISTEN_DATOS--falta info_en_getEgresoAlquilerHipotecaAval@";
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

