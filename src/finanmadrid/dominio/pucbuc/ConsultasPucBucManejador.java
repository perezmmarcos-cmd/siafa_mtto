package finanmadrid.dominio.pucbuc;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ConsultasPucBucManejador extends SiafaManejador implements ConsultasPucBucService {
	private static Log log = LogFactory.getLog(ConsultasPucBucManejador.class);
	
	private FilterService filterService;
	
	
	
	public Long consultarGenero(Long idProsOper) throws FinanMadridException {
		log.debug("consultarImpagados "+idProsOper+"...");
		try {
			// si se mantiene en cero es moral
			Long valorEnvio = 0L;
			List<Prospecto> prospectoNuevoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4) and statusActivo = 'S' ", idProsOper);
			if(!prospectoNuevoLista.isEmpty()) {
				for (Prospecto element : prospectoNuevoLista) {
					ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
					if("M".equals(prospectosFisicos.getSexo())){
						valorEnvio = SiafaConstantes.DOS_LONG;
					}else if("F".equals(prospectosFisicos.getSexo())){
						valorEnvio = SiafaConstantes.UNO_LONG;
					}
				}
			} 
			return valorEnvio;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	public Long consultarEstadoCivil(Long idProsOper) throws FinanMadridException {
		log.debug("consultarImpagados "+idProsOper+"...");
		try {
			// si se mantiene en cero es moral
			Long valorEnvio = 0L;
			List<Prospecto> prospectoNuevoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4) and statusActivo = 'S' ", idProsOper);
			if(!prospectoNuevoLista.isEmpty()) {
				for (Prospecto element : prospectoNuevoLista) {
					ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
					if(SiafaConstantes.UNO_LONG.equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.DOS_LONG;
					}else if(SiafaConstantes.DOS_LONG.equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.UNO_LONG;
					}else if(SiafaConstantes.TRES_LONG.equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.UNO_LONG;
					}else if(SiafaConstantes.CUATRO_LONG.equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.DOS_LONG;
					}else if(new Long(5).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.DOS_LONG;
					}else if(new Long(6).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.DOS_LONG;
					}else if(new Long(7).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.TRES_LONG;
					}
				}
			} 
			return valorEnvio;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	public Long consultarRegimenMatrimonial(Long idProsOper) throws FinanMadridException {
		log.debug("consultarImpagados "+idProsOper+"...");
		try {
			// si se mantiene en cero es moral
			Long valorEnvio = 0L;
			List<Prospecto> prospectoNuevoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4) and statusActivo = 'S' ", idProsOper);
			if(!prospectoNuevoLista.isEmpty()) {
				for (Prospecto element : prospectoNuevoLista) {
					ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
					if(SiafaConstantes.UNO_LONG.equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.DOS_LONG;
					}else if(SiafaConstantes.DOS_LONG.equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.UNO_LONG;
					}else if(SiafaConstantes.TRES_LONG.equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.UNO_LONG;
					}else if(SiafaConstantes.CUATRO_LONG.equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.DOS_LONG;
					}else if(new Long(5).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.DOS_LONG;
					}else if(new Long(6).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.DOS_LONG;
					}else if(new Long(7).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
						valorEnvio = SiafaConstantes.TRES_LONG;
					}
				}
			} 
			return valorEnvio;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	

	
	
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	
}
