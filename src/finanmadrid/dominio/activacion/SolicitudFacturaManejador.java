package finanmadrid.dominio.activacion;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

/**
 * 
 * @author jeanvega
 *
 */
public class SolicitudFacturaManejador extends SiafaManejador implements SolicitudFacturaService {
	private static final Log log = LogFactory.getLog(SolicitudFacturaManejador.class);
	
	@Override
	public Boolean isFacturado(Long idProsOper) throws FinanMadridException {
		log.debug("Se esta verificando si la solicitud "+idProsOper+" se va a facturar...");
		try {
			Boolean is = null;
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? ", idProsOper, TipoAccesorio.FACTURA.getIdLong() , SiafaConstantes.ACTIVO );
			if (prospecto != null){
				is =  (prospecto.getId().getIdAccesorio() == 1);
			}
			return is;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al verificar si la solicitud "+idProsOper+" será facturada");
		}
		
	}

	@Override
	public String obtenerCorreoFactura(Long idProsOper) throws FinanMadridException {
		log.debug("Se esta verificando si la solicitud "+idProsOper+" se va a facturar...");
		try {
			String correo= null;
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findById(idProsOper, VwClientesProspecto.class);
			if (TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
				Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? and id.catPersonas.tipoPersona= ? and id.idPersona= ? and id.catRoles.idRol = ?", idProsOper, TipoAccesorio.PROSPECTO_FISICO.getIdLong() , SiafaConstantes.ACTIVO, TipoPersona.FISICA.getId(), vwClientesProspecto.getIdPersona(), Rol.TITULAR.getIdLong() );
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findById(prospecto.getId().getIdAccesorio() , ProspectosFisicos.class);
				correo = prospectosFisicos.getCorreo();
			}
			if (TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? and id.catPersonas.tipoPersona= ? and id.idPersona= ? and id.catRoles.idRol = ?", idProsOper, TipoAccesorio.PROSPECTOS_MORALES.getIdLong() , SiafaConstantes.ACTIVO, TipoPersona.MORAL.getId(), vwClientesProspecto.getIdPersona(), Rol.TITULAR.getIdLong() );
				ProspectosMorales prospectosMorales = (ProspectosMorales) findById(prospecto.getId().getIdAccesorio() , ProspectosMorales.class);
				correo = prospectosMorales.getCorreo();
			}
			
			return correo;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al verificar si la solicitud "+idProsOper+" será facturada");
		}
		
	}
	
	@Override
	public void guardarCorreoFactura(Long idProsOper,String correo) throws FinanMadridException {
		log.debug("Se esta guardando el correo de la solicitud "+idProsOper);
		try {
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findById(idProsOper, VwClientesProspecto.class);
			if (TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
				Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? and id.catPersonas.tipoPersona= ? and id.idPersona= ? and id.catRoles.idRol = ?", idProsOper, TipoAccesorio.PROSPECTO_FISICO.getIdLong() , SiafaConstantes.ACTIVO, TipoPersona.FISICA.getId(), vwClientesProspecto.getIdPersona(), Rol.TITULAR.getIdLong() );
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findById(prospecto.getId().getIdAccesorio() , ProspectosFisicos.class);
				prospectosFisicos.setCorreo(correo);
			}
			if (TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? and id.catPersonas.tipoPersona= ? and id.idPersona= ? and id.catRoles.idRol = ?", idProsOper, TipoAccesorio.PROSPECTOS_MORALES.getIdLong() , SiafaConstantes.ACTIVO, TipoPersona.MORAL.getId(), vwClientesProspecto.getIdPersona(), Rol.TITULAR.getIdLong() );
				ProspectosMorales prospectosMorales = (ProspectosMorales) findById(prospecto.getId().getIdAccesorio() , ProspectosMorales.class);
				prospectosMorales.setCorreo(correo);
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al verificar si la solicitud "+idProsOper+" será facturada");
		}
		
	}
	
}
