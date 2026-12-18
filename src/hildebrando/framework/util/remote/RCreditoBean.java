package hildebrando.framework.util.remote;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCalificaBuroConsumo;
import finanmadrid.persistencia.pojo.FmatfTRptCobranza;
import finanmadrid.persistencia.pojo.reportes.FmatfTReporteCobranza;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificaBuro;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificacionCartera;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEdosFinancieros;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEstReservPrev;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTInfCualitativa;
/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class RCreditoBean {
	private static final Log log = LogFactory.getLog(RCreditoBean.class);
	
	private SiafaService siafaManejador;
	
	/**
	 * Valida si el archivo EPRC este en base de datos segun el tipo de cartera y periodo dados.
	 * 
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean existeEprcEnPeriodo(Long tipoCartera, Long idPeriodo) throws FinanMadridException {
		log.debug("Validando si EPRC existe en periodo "+idPeriodo+"...");
		try {
			
			boolean existe = false;
			if (TipoCartera.CONSUMO.getId().equals(tipoCartera)){
				List<FmatfTEstReservPrev> list = (List<FmatfTEstReservPrev>) siafaManejador.findByProperty("idPeriodo", idPeriodo, FmatfTEstReservPrev.class);	
				existe = !list.isEmpty();
			} else if (TipoCartera.COMERCIAL.getId().equals(tipoCartera)) {
				List<FmatfTEprcComercial> list = (List<FmatfTEprcComercial>) siafaManejador.findByProperty("catPeriodosContables.idPeriodo", idPeriodo, FmatfTEprcComercial.class);	
				existe = !list.isEmpty();
			}
			
			return existe;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar si la ERPC existe en periodo " + idPeriodo );
		}
		
	}
	
	public boolean existeEprcEnPeriodoActivo(Long tipoCartera) throws FinanMadridException {
		log.debug("Validando si EPRC existe en periodo activo...");
		try {
			
			boolean existe = false;
			
			
			CatPeriodosContables periodo = (CatPeriodosContables) siafaManejador.findUniqueByProperty("abierto", SiafaConstantes.ACTIVO, CatPeriodosContables.class);
			
			if (TipoCartera.CONSUMO.getId().equals(tipoCartera)){
				List<FmatfTEstReservPrev> list = (List<FmatfTEstReservPrev>) siafaManejador.findByProperty("idPeriodo", periodo.getIdPeriodo(), FmatfTEstReservPrev.class);	
				existe = !list.isEmpty();
			} else if (TipoCartera.COMERCIAL.getId().equals(tipoCartera)) {
				List<FmatfTEprcComercial> list = (List<FmatfTEprcComercial>) siafaManejador.findByProperty("catPeriodosContables.idPeriodo", periodo.getIdPeriodo(), FmatfTEprcComercial.class);	
				existe = !list.isEmpty();
			}
			
			return existe;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar si la ERPC existe en periodo activo");
		}
		
	}
	
	/**
	 * Valida que el archivo de cobranza este en base de datos segun el propietario y periodo dados.
	 * 
	 * @param idPropietario
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean existeCobranzaEnPeriodo(Long idPropietario, Long idPeriodo) throws FinanMadridException {
		log.debug("Validando si Cobranza existe en periodo "+idPeriodo+"...");
		try {
			
			boolean existe = false;
			
			Propietario propietario = Propietario.getById(idPropietario);
			List<FmatfTRptCobranza> list = (List<FmatfTRptCobranza>) siafaManejador.findByProperties(FmatfTRptCobranza.class, "catPeriodosContables.idPeriodo = ? and decode(fmatfTCatPropietario.idPropietario,1,1,2) = ? ", idPeriodo,propietario.getId());	
			existe = !list.isEmpty();
			
			return existe;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar si la Cobranza existe en periodo " + idPeriodo );
		}
		
	}
	
	
	public boolean existeCalificacionEnPeriodo(Long idTipoCartera, Long idPeriodo, Long idPropietario) throws FinanMadridException {
		log.debug("Validando si Cobranza existe en periodo "+idPeriodo+"...");
		try {
			
			boolean existe = false;
			
			TipoCartera tipoCartera = TipoCartera.getById(idTipoCartera);
			List<FmatfTCalificacionCartera> list = (List<FmatfTCalificacionCartera>) siafaManejador.findByProperties(FmatfTCalificacionCartera.class, "catPeriodosContables.idPeriodo = ? and operaciones.fmatfTCatTiposCartera.idTipoCartera = ? and idPropietario = ? ", idPeriodo,tipoCartera.getId(), idPropietario);	
			existe = !list.isEmpty();
			
			return existe;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar si la calificacion existe en periodo " + idPeriodo );
		}
		
	}
	
	public boolean existeInfoCarteraComercialEnPeriodo(Long idInfoCarteraComercial, Long idPeriodo) throws FinanMadridException {
		log.debug("Validando si Cobranza existe en periodo "+idPeriodo+"...");
		try {
			
			boolean existe = false;
			
			if(idInfoCarteraComercial.equals(1L)){
				List<FmatfTCalificaBuro> list = (List<FmatfTCalificaBuro>) siafaManejador.findByProperties(FmatfTCalificaBuro.class, "catPeriodosContables.idPeriodo = ? ", idPeriodo);	
				existe = !list.isEmpty();
			}else if(idInfoCarteraComercial.equals(2L)){
				List<FmatfTInfCualitativa> list = (List<FmatfTInfCualitativa>) siafaManejador.findByProperties(FmatfTInfCualitativa.class, "id.idPeriodo = ?  ", idPeriodo);	
				existe = !list.isEmpty();
			}else{
				List<FmatfTEdosFinancieros> list = (List<FmatfTEdosFinancieros>) siafaManejador.findByProperties(FmatfTEdosFinancieros.class, "catPeriodosContables.idPeriodo = ? ", idPeriodo);	
				existe = !list.isEmpty(); 
			}
			
			return existe;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar si la calificacion existe en periodo " + idPeriodo );
		}
		
	}
	
	public boolean existeInfoCarteraConsumoEnPeriodo(Long idInfoCarteraConsumo, Long idPeriodo) throws FinanMadridException {
		log.debug("Validando si Cobranza existe en periodo "+idPeriodo+"...");
		try {
			
			boolean existe = false;
			
			if(idInfoCarteraConsumo.equals(1L)){
				List<FmatfTCalificaBuroConsumo> list = (List<FmatfTCalificaBuroConsumo>) siafaManejador.findByProperties(FmatfTCalificaBuroConsumo.class, "catPeriodosContables.idPeriodo = ? ", idPeriodo);	
				existe = !list.isEmpty();
			}
			
			return existe;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar si la calificacion existe en periodo " + idPeriodo );
		}
		
	}
	/**
	 * Valida que el archivo de cobranza este en base de datos segun el propietario y periodo dados.
	 * 
	 * @param idPropietario
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean existeCobranzaEnPeriodoNvo(Long idPropietario, Long idPeriodo,String tabla) throws FinanMadridException {
		log.debug("Validando si Cobranza existe en periodo "+idPeriodo+"...");
		try {
			
			boolean existe = false;
			Propietario propietario = Propietario.getById(idPropietario);
			
			
			if(tabla.equals("REPORTE_COBRANZA_NUEVO")) {
				List<FmatfTReporteCobranza> list = (List<FmatfTReporteCobranza>) siafaManejador.findByProperties(FmatfTReporteCobranza.class, 
						"id.idPeriodo = ? and decode(id.idPropietario,1,1,2) = ? ", idPeriodo,propietario.getId());	
				existe = !list.isEmpty();
					
			}
			if(tabla.equals("REPORTE_COBRANZA_ANT")) {
				List<FmatfTRptCobranza> list = (List<FmatfTRptCobranza>) siafaManejador.findByProperties(FmatfTRptCobranza.class, 
						"catPeriodosContables.idPeriodo = ? and decode(fmatfTCatPropietario.idPropietario,1,1,2) = ? ", idPeriodo,propietario.getId());	
				existe = !list.isEmpty();
			}
			
			return existe;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar si la Cobranza existe en periodo " + idPeriodo );
		}
		
	}
	
	public void setSiafaManejador(SiafaService siafaManejador) {
		this.siafaManejador = siafaManejador;
	}

}
