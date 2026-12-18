package finanmadrid.dominio.solicitud.solicitante.fisico;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * 
 * @author amarroqu
 */
public interface InformacionEconomicaService {

	/**
	 * Regresa la información económica de la persona física en el pojo InfEconomicaFisica
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public InfEconomicaFisica consultarInfomacionEconomica(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException;

	/**
	 * Regresa la información económica de la persona moral en el pojo InfEconomicaMoral 
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public InfEconomicaMoral consultarInfomacionEconomicaMoral(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException;
	public Double consultarMensualidad(Long idProsOper) ;
	public String generaAtributoColorCP( Double capacidadPago);
}
