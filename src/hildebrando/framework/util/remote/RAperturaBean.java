package hildebrando.framework.util.remote;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.dominio.solicitud.SolicitudValidacionesService;
import finanmadrid.dominio.solicitud.SolicitudesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;

/**
 * Validaciones remotas correspondientes a modulo de Aperturas 
 * 
 * @author amarroquin
 */
public class RAperturaBean {
	private static Log log =  LogFactory.getLog(RAperturaBean.class);
	
	private SolicitudesService solicitudesManejador;
	private CotizacionesService cotizacionesManejador;
	private SolicitudValidacionesService solicitudValidacionesManejador;
	
	public String[] getValidaTaarifaNiveladaSolicitud(Long idProsOper)throws FinanMadridException{
		return solicitudValidacionesManejador.getValidaTaarifaNiveladaSolicitud(idProsOper);
	}
	
	public String[] getValidaTaarifaNivelada(Long cveTarifa)throws FinanMadridException{
		return solicitudValidacionesManejador.getValidaTaarifaNivelada(cveTarifa);
	}
	
	public boolean getValidaIdColonia(Long idCp)throws FinanMadridException{
		return solicitudValidacionesManejador.getValidaIdColonia(idCp);
	}
	
	public Boolean validarCambioCodigoPostalEnSolicitudConSeguroDanos(final Long idProsOper, final String cp) throws FinanMadridException {
		return solicitudValidacionesManejador.validarCambioDeCodigoEnSolicitudConSeguroDanos(idProsOper, cp);
	}
	
	public Boolean validarCambioTipoCarteraEnSolicitudConCotizacion(final Long idProsOper, final Long tipoCartera) throws FinanMadridException {
		return solicitudValidacionesManejador.validarCambioTipoCarteraEnSolicitudConCotizacion(idProsOper,tipoCartera);
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException 
	 */
	public Boolean validarPerfilRestructuraImpreso(Long idProsOper) throws FinanMadridException{
		log.debug("ya existe en la solicitud "+idProsOper);
		return solicitudesManejador.consultarPerfilesRestructuranImpresos(idProsOper);
	}
	
	/**
	 * Valida si el RFC existe en la misma operacion
	 * 
	 * @param rfc 
	 * @return
	 */	
	public Boolean existeEnLaMismaOperacion(String idProsOper,String idPersona, String tipoPersona, String rfc){
		log.debug("Validando si rfc "+rfc+" ya existe en la solicitud "+idProsOper);
		Boolean existe = null;
		try {
			if (!Str.esVacio(idProsOper) && !Str.esVacio(rfc)){
				existe =  solicitudesManejador.existeEnLaMismaOperacion(Parser.mkLong(idProsOper), Parser.mkLong(idPersona), TipoPersona.getIdByName(tipoPersona), rfc);
			} 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return existe;
	}
	
	/**
	 * Valida si el RFC ya ha sido registrado en la BD
	 *
	 * @param datosGeneralesForm
	 * @return
	 */
	public Boolean existeEnOtraOperacion(String idProsOper, String tipoPersona, String rfc){
		log.debug("Validando si rfc "+rfc+" ya existe en otra solicitud diferente a "+idProsOper);
		Boolean existe = null;
		try {
			if (Str.tieneValor(rfc) && Str.tieneValor(idProsOper)){
				existe = solicitudesManejador.existeEnOtraOperacion(Parser.mkLong(idProsOper), TipoPersona.getIdByName(tipoPersona), rfc);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return existe;
	}
	
	/**
	 * Regresa true si la cantidad de referencias comerciales para idProsOper dado es mayor a 2
	 * 
	 * @param idProsOper
	 * @return
	 */
	public Boolean estanALimiteLasReferenciasComerciales(String idProsOper){
		if (!Str.esVacio(idProsOper)){
			ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();
			return prospectoExtDAO.obtenNumBen(Parser.mkLong(idProsOper), TipoAccesorio.REFERENCIAS_COMERCIALES.getIdLong()) > 2;
		}
		return null;
	}
		
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param tipoPersona
	 * @return
	 */
	public Boolean tieneCorreo(String idProsOper, String idPersona, String tipoPersona){
		Boolean existe = false;
		if (!Str.esVacio(idProsOper)){
			existe =  cotizacionesManejador.tieneCorreo(Long.valueOf(idProsOper), Long.valueOf(idPersona), TipoPersona.getTipoPersonaById(Long.valueOf(tipoPersona)));
		}
		return existe;
	}

	public Boolean isFacturado(String idProsOper, String idPersona, String tipoPersona){
		Boolean facturado = null;
		if (!Str.esVacio(idProsOper)){
			try {
				facturado =  cotizacionesManejador.isFacturado(Long.valueOf(idProsOper), Long.valueOf(idPersona), TipoPersona.getTipoPersonaById(Long.valueOf(tipoPersona)));
			} catch (NumberFormatException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return false;
			} catch (FinanMadridException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return false;
			}
		}
		return facturado;
	}
	
	
	public Boolean comparaIva(Long ivaPantalla, Long idProsOper) {
		Boolean equalsIva = false;
//		DatosGeneralesManejador datosGeneralesManejador = new DatosGeneralesManejador();
//		equalsIva = datosGeneralesManejador.comparaIva(idProsOper,ivaPantalla);
		
		try {
			equalsIva = cotizacionesManejador.comparaIva(idProsOper, ivaPantalla);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return equalsIva;
		
	}

	public void setSolicitudesManejador(SolicitudesService solicitudesManejador) {
		this.solicitudesManejador = solicitudesManejador;
	}

	public void setCotizacionesManejador(CotizacionesService cotizacionesManejador) {
		this.cotizacionesManejador = cotizacionesManejador;
	}

	public void setSolicitudValidacionesManejador(SolicitudValidacionesService solicitudValidacionesManejador) {
		this.solicitudValidacionesManejador = solicitudValidacionesManejador;
	}

	
}

