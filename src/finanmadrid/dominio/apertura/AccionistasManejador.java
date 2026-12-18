package finanmadrid.dominio.apertura;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.servicios.FilterService;

public class AccionistasManejador extends SiafaManejador implements AccionistasService{
	private static Log log = LogFactory.getLog(AccionistasManejador.class);

	@SuppressWarnings("unused")
	private FilterService filterService;
	
	
	@Override
	public void guardarVinculoEnProspectoExistente(Long idPersona, Long idProsOper,Long idTipoPersona,Long idPersonaNuevo) throws FinanMadridException {
		log.debug("guardarVinculoEnProspectoExistente...");		
		try {
				Long idAccesorio = null;
		  		Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 11 "
		  				+ "and id.catAccesorios.tipoAccesorio = 23 and statusActivo = 'S' and id.idPersona = ? and id.catPersonas.tipoPersona = ? "
		  				, idProsOper,idPersona,idTipoPersona);
		  		if(prospecto !=null) {
		  			idAccesorio = prospecto.getId().getIdAccesorio();
		  			eliminar(prospecto);
					
					Prospecto prospectoNuevo = new Prospecto();
					prospectoNuevo.setId(new ProspectoId());
					
					prospectoNuevo.getId().setCatAccesorios(new CatAccesorios());
					prospectoNuevo.getId().getCatAccesorios().setTipoAccesorio(TipoAccesorio.ACCIONISTA.getIdLong());
					
					prospectoNuevo.getId().setCatPersonas(new CatPersonas());
					prospectoNuevo.getId().getCatPersonas().setTipoPersona(idTipoPersona);
					
					prospectoNuevo.getId().setCatRoles(new CatRoles());
					prospectoNuevo.getId().getCatRoles().setIdRol(Rol.ACCIONISTA.getIdLong());
					
					prospectoNuevo.getId().setProspectoOperaciones(new ProspectoOperaciones());
					prospectoNuevo.getId().getProspectoOperaciones().setIdProsOper(idProsOper);
					
					prospectoNuevo.setStatusActivo("S");
					prospectoNuevo.getId().setIdPersona(idPersonaNuevo);
					prospectoNuevo.getId().setIdAccesorio(idAccesorio);
					guardar(prospectoNuevo);
		  		}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarVinculoEnProspectoExistente.");
		}
	}

	@Override
	public void guardarRfcAccionistaFisico(Long idPersona, String rfc) throws FinanMadridException {
		log.debug("guardarRfcAccionistaFisico...");		
		try {
				Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ? ", idPersona);
				fisicas.setRfc(rfc);
				guardar(fisicas);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarRfcAccionistaFisico.");
		}
	}
	
	@Override
	public void guardarRfcAccionistaMoral(Long idPersona, String rfc) throws FinanMadridException {
		log.debug("guardarRfcAccionistaMoral...");		
		try {
				Morales morales = (Morales) findUniqueByProperties(Morales.class, "idPersona = ? ", idPersona);
				morales.setRfc(rfc);
				guardar(morales);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarRfcAccionistaMoral.");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


}
