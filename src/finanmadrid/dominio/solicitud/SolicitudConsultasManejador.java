/**
 * 
 */
package finanmadrid.dominio.solicitud;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

/**
 * @author AMARROQUIN
 *
 */
public class SolicitudConsultasManejador extends SiafaManejador implements SolicitudConsultasService {
	private static Log log =  LogFactory.getLog(SolicitudConsultasManejador.class);
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudConsultasService#consultarTipoCartera(java.lang.Long)
	 */
	@Override
	public Long consultarTipoCartera(final Long idProsOper)  throws FinanMadridException  {
		log.debug("Consultando tipo cartera...");
		try {
			Long tipoCartera = null;
			
			VwClientesProspecto cliente = (VwClientesProspecto) findById(idProsOper, VwClientesProspecto.class);
			if (TipoPersona.FISICA.getId().equals(cliente.getTp())) {
				tipoCartera = TipoCartera.CONSUMO.getId();
				Fisicas fisica = (Fisicas) findById(cliente.getIdPersona(), Fisicas.class);
				if (Integer.valueOf(1).equals(fisica.getActividad())) {
					tipoCartera = TipoCartera.COMERCIAL.getId();
				}else if(fisica.getActividad() == null){
					tipoCartera = TipoCartera.CONSUMO.getId();
				}
			} else if (TipoPersona.MORAL.getId().equals(cliente.getTp()))  {
				tipoCartera = TipoCartera.COMERCIAL.getId();
			}
			
			return tipoCartera; 
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","consultar tipo cartera ");			
		}
	}
	public String buscarHabilita()throws FinanMadridException {
		CatParametros valorHabilita= (CatParametros) findUniqueByProperty("descripcion", "HABILITA_COTIZADOR", CatParametros.class);
		if(valorHabilita!=null){
			return valorHabilita.getValor();
		}else{
			return "NO";
		}
	}
}
