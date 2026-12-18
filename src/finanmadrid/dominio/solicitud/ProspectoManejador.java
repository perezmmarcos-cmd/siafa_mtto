package finanmadrid.dominio.solicitud;

import java.util.List;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.autorizaciones.ProspectoDAO;
import finanmadrid.persistencia.pojo.Prospecto;

public class ProspectoManejador extends SiafaManejador implements ProspectoService{
	
	protected ProspectoDAO prospectoDAO;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.ProspectoService#findUniqueByEntity(finanmadrid.persistencia.pojo.Prospecto)
	 */
	@Override
	public Prospecto findUniqueByEntity(final Prospecto prospecto) throws FinanMadridException{
		try {
			return prospectoDAO.findUniqueByEntity(prospecto);	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener el prospecto fisico como único.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.ProspectoService#findByEntity(finanmadrid.persistencia.pojo.Prospecto)
	 */
	@Override
	public List<Prospecto> findByEntity(final Prospecto prospecto) throws FinanMadridException{
		List<Prospecto> prospectosList = null;
		try {
			prospectosList = (List<Prospecto>) prospectoDAO.findBy(prospecto);	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general",e.getMessage());
		}
		return prospectosList;
	}

	public void setProspectoDAO(ProspectoDAO prospectoDAO) {
		this.prospectoDAO = prospectoDAO;
		
	}

	
	
}
