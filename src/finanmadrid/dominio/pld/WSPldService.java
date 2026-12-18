package finanmadrid.dominio.pld;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTBitPld;
import finanmadrid.persistencia.pojo.FmatfTCalificacionPuc;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaContratos;
import finanmadrid.persistencia.pojo.VwConsultaEstadoCuenta;
import finanmadrid.persistencia.pojo.VwSolicitanteSimple;

public interface WSPldService {
	/**
	 * Guarda el dictamen del pld 'prevencion de lavado de dinero'
	 */
	
	public VwSolicitanteSimple consultarFisicas(Long idPersona)throws FinanMadridException;

	public Fisicas buscarCliente( Long idPersona) throws FinanMadridException ;
	void guardarDictamenPLD(FmatfTCalificacionPuc calificacion)
			throws FinanMadridException;
	
	public void guardarBitacoraPld(FmatfTBitPld calificacion) throws FinanMadridException;
	
	public void guardarPld(FmatfTpldValidacion calificacion) throws FinanMadridException;
	
	public VwClientesProspecto consultarCliente(Long idProsOper) throws FinanMadridException;
	
	public FmatfTpldValidacion consultarPld(Long idProsOper) throws FinanMadridException;
	
	public Fisicas consultarFisicasUnica(Long idPersona) throws FinanMadridException;
	
	/**
	 * 
	 * @param rfc
	 * @return
	 * @throws FinanMadridException
	 */
	public List <VwConsultaEstadoCuenta> consultarContrato(final String rfc) throws FinanMadridException;
	
	public List<VwConsultaContratos> consultarContratos (Long idPersona) throws FinanMadridException;
	
}
