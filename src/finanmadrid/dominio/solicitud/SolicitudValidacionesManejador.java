/**
 * 
 */
package finanmadrid.dominio.solicitud;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;

/**
 * @author AMARROQUIN
 *
 */
public class SolicitudValidacionesManejador extends SiafaManejador implements SolicitudValidacionesService {
	private static Log log =  LogFactory.getLog(SolicitudValidacionesManejador.class);
	
	
	private SolicitudConsultasService solicitudConsultasManejador;
	
	@Override
	public boolean getValidaIdColonia(Long idCP) throws FinanMadridException {
	log.debug("Validando getValidaIdColonia");
		try {
				Cp codigoPostal = (Cp)findUniqueByProperties(Cp.class, "idCp = ? ",idCP);
				if(codigoPostal!= null){
						if(codigoPostal.getIdAsentaCpcons()==null){
							return true;
						}else{
							return false;
						} 
				}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "getValidaIdColonia");
		}
		return false;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudValidacionesService#validarCambioDeCodigoPostalEnTitular(java.lang.Long, java.lang.String)
	 */
	@Override
	public boolean validarCambioDeCodigoEnSolicitudConSeguroDanos(Long idProsOper, String cp) throws FinanMadridException {
		log.debug("Validando combio de codigo postal del titulat en la solicitud "+idProsOper);
		try {
			boolean validacion = false;
			if (idProsOper != null) {
				VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class,"idProsOper = ? ",idProsOper);
			   if(vwProsAccesoriosFinanciados != null && vwProsAccesoriosFinanciados.getSeguroAuto() > 0.0) {
					Prospecto prospectoCotizacion = (Prospecto) findUniqueByProperties(Prospecto.class,"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 8 and id.catAccesorios.tipoAccesorio = 8 and statusActivo = 'S' order by id.idPersona asc ",idProsOper);
				   	if(prospectoCotizacion != null) {
						Prospecto prospecto3 = (Prospecto) findUniqueByProperties(Prospecto.class,"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S' order by id.idPersona asc ",idProsOper);
						Domicilios domicilios = (Domicilios) findUniqueByProperties(Domicilios.class,"idDomicilio = ? ",prospecto3.getId().getIdAccesorio());
						validacion = !cp.trim().equals(domicilios.getCp().trim());
				   	}
				}
			}
			   return validacion;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar combio de codigo postal en solicitud " + idProsOper);
		}
	}

	/* 
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudValidacionesService#validarCambioTipoPersonaEnSolicitudConCotizacion(java.lang.Long)
	 */
	@Override
	public boolean validarCambioTipoCarteraEnSolicitudConCotizacion(final Long idProsOper, final Long tipoCartera) throws FinanMadridException {
		log.debug("Validando combio de tipo persona en titular de la solicitud "+idProsOper);
		try {
			boolean validacion = false;
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findById(idProsOper, VwProsVehiculoCotizacion.class);
			if (vwProsVehiculoCotizacion != null && vwProsVehiculoCotizacion.getCotizaciones() != null) {
				Long tipoCarteraActual = solicitudConsultasManejador.consultarTipoCartera(idProsOper);
				validacion = (!tipoCarteraActual.equals(tipoCartera));
			}
			
			return validacion;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar combio de codigo postal en solicitud " + idProsOper);
		}
	}

	@Override
	public String[] getValidaTaarifaNivelada(final Long cveTarifa) throws FinanMadridException {
		log.debug("Validando tarifa de nivelada "+cveTarifa);
		try {
			String[] dato = new String[3];
			
			if(cveTarifa != null) {
				CatTarifas catTarifas = (CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cveTarifa);
				if(catTarifas != null) {
					if(catTarifas.getFmatFtCatTipoPolizaTarifa() != null) {
						if(catTarifas.getFmatFtCatTipoPolizaTarifa().getTipoPolizaTarifa() != null) {
							dato[0] = catTarifas.getFmatFtCatTipoPolizaTarifa().getPlanAnual();
							dato[1] = catTarifas.getFmatFtCatTipoPolizaTarifa().getPlanMultianual();
							dato[2] = catTarifas.getFmatFtCatTipoPolizaTarifa().getPlanNivelado();
						}else {
							dato[0] = "N";
							dato[1] = "N";
							dato[2] = "N";
						}
					}else {
						dato[0] = "N";
						dato[1] = "N";
						dato[2] = "N";
					}
				}
			}else {
				dato[0] = "N";
				dato[1] = "N";
				dato[2] = "N";
			}
			return dato;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar getValidaTaarifaNivelada " + cveTarifa);
		}
	}
	
	@Override
	public String[] getValidaTaarifaNiveladaSolicitud(final Long idProsOper) throws FinanMadridException {
		log.debug("Validando tarifa de nivelada "+idProsOper);
		try {
			String[] dato = new String[3];
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			if(vwProsVehiculoCotizacion.getCotizaciones() == null) {
				dato[0] = "N";
				dato[1] = "N";
				dato[2] = "N";
				return dato;
			}
			if(vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion() == null) {
				dato[0] = "N";
				dato[1] = "N";
				dato[2] = "N";
				return dato;
			}
			
			Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			if(cotizaciones == null) {
				dato[0] = "N";
				dato[1] = "N";
				dato[2] = "N";
				return dato;
			}
			
			if(cotizaciones.getCondicionesTarifa() == null) {
				dato[0] = "N";
				dato[1] = "N";
				dato[2] = "N";
				return dato;
			}
			
			if(cotizaciones.getCondicionesTarifa().getCatTarifas() == null) {
				dato[0] = "N";
				dato[1] = "N";
				dato[2] = "N";
				return dato;
			}
			
			if(cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa() == null) {
				dato[0] = "N";
				dato[1] = "N";
				dato[2] = "N";
				return dato;
			}
			
			CatTarifas catTarifas = (CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			if(catTarifas == null) {
				dato[0] = "N";
				dato[1] = "N";
				dato[2] = "N";
				return dato;
			}
				
			if(catTarifas != null) {
				if(catTarifas.getFmatFtCatTipoPolizaTarifa() != null) {
					if(catTarifas.getFmatFtCatTipoPolizaTarifa().getTipoPolizaTarifa() != null) {
						dato[0] = catTarifas.getFmatFtCatTipoPolizaTarifa().getPlanAnual();
						dato[1] = catTarifas.getFmatFtCatTipoPolizaTarifa().getPlanMultianual();
						dato[2] = catTarifas.getFmatFtCatTipoPolizaTarifa().getPlanNivelado();
					}else {
						dato[0] = "N";
						dato[1] = "N";
						dato[2] = "N";
					}
				}else {
					dato[0] = "N";
					dato[1] = "N";
					dato[2] = "N";
				}
			}
			
			return dato;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al validar getValidaTaarifaNiveladaSolicitud " + idProsOper);
		}
	}
	
	public void setSolicitudConsultasManejador(SolicitudConsultasService solicitudConsultasManejador) {
		this.solicitudConsultasManejador = solicitudConsultasManejador;
	}
	
}
