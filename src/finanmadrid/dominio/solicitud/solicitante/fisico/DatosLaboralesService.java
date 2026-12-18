package finanmadrid.dominio.solicitud.solicitante.fisico;

import java.util.Map;

import finanmadrid.beans.apertura.pfisicas.infLaboral.EmpleoBean;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * 
 * @author amarroqu
 */
public interface DatosLaboralesService {

	/**
	 * Regresa un mapa de objetos EmpleoBean. Con el empleo actual y el anterior del solicitante de crédito. La cantidad máxima de elementos en el mapa será de 2.
	 * 
	 * @param prospectoOpe
	 * @param idPersona
	 * @param tipoPersona
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public Map<Integer, EmpleoBean> getEmpleo(final ProspectoOperaciones prospectoOpe, final Long idPersona, final TipoPersona tipoPersona, final Long idRol) throws FinanMadridException;
	
	/**
	 * Regresa un objeto EmpleoBean. Con el empleo actual o el anterior del solicitante de crédito.
	 * 
	 * @param prospectoOpe
	 * @param idPersona
	 * @param tipoPersona
	 * @param idRol
	 * @param actual
	 * @return
	 * @throws FinanMadridException
	 */
	public EmpleoBean getEmpleo(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Long idRol, final String actual) throws FinanMadridException;
	
}
