package finanmadrid.dominio.pld;


import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.cobros.ReversosMasivosSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.VwConsultaContratosClienteSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.VwConsultaEstadoCuentaSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.VwSolicitanteSimpleFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTBitPld;
import finanmadrid.persistencia.pojo.FmatfTCalificacionPuc;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.SqlReversoMasivo;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaContratos;
import finanmadrid.persistencia.pojo.VwConsultaEstadoCuenta;
import finanmadrid.persistencia.pojo.VwConsultaEstadoCuentaId;
import finanmadrid.persistencia.pojo.VwEstadoCuenta;
import finanmadrid.persistencia.pojo.VwSolicitanteSimple;
import finanmadrid.persistencia.pojo.VwSolicitanteSimpleId;
import finanmadrid.persistencia.servicios.FilterService;

public class WSPldManejador extends SiafaManejador implements WSPldService{
	private static Log log = LogFactory.getLog(WSPldManejador.class);

	private FilterService filterService;
	
	@Override
	public Fisicas consultarFisicasUnica(Long idPersona) throws FinanMadridException {
		log.debug("consultarFisicasUnica...");
		try {
			Fisicas fisicas = null;
			fisicas =(Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ? ", idPersona);
			return fisicas;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarFisicasUnica.");
		}
	}	
	
	@Override
	public VwClientesProspecto consultarCliente(Long idProsOper) throws FinanMadridException {
		log.debug("consultarCliente...");
		try {
			VwClientesProspecto vwClientesProspecto = null;
			vwClientesProspecto =(VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
			return vwClientesProspecto;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarCliente.");
		}
	}	
	
	
	@Override
	public FmatfTpldValidacion consultarPld(Long idProsOper) throws FinanMadridException {
		log.debug("consultarPld...");
		try {
			FmatfTpldValidacion fmatfTpldValidacion = null;
			fmatfTpldValidacion = (FmatfTpldValidacion) findUniqueByProperties(FmatfTpldValidacion.class, "prospectoOperaciones.idProsOper = ? and catPersonas.tipoPersona = 1 ", idProsOper);
			return fmatfTpldValidacion;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarPld.");
		}
	}	

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.WSPldService#guardarPld(finanmadrid.persistencia.pojo.FmatfTpldValidacion)
	 */
	@Override
	public void guardarPld(FmatfTpldValidacion calificacion) throws FinanMadridException {
		log.debug("Guardando guardarPld...");
		try {
			guardar(calificacion);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDictamenPLD.");
		}
	}	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.WSPldService#guardarBitacoraPld(finanmadrid.persistencia.pojo.FmatfTBitPld)
	 */
	@Override
	public void guardarBitacoraPld(FmatfTBitPld calificacion) throws FinanMadridException {
		log.debug("Guardando guardarBitacoraPld...");
		try {
			guardar(calificacion);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDictamenPLD.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.PldService#guardarDictamenPLD(finanmadrid.persistencia.pojo.FmatfTpldValidacion)
	 */
	@Override
	public void guardarDictamenPLD(FmatfTCalificacionPuc calificacion) throws FinanMadridException {
		log.debug("Guardando Dictamen de PLD...");
		try {
			guardar(calificacion);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDictamenPLD.");
		}
	}	
	
	public Fisicas buscarCliente( Long idPersona) throws FinanMadridException {
		try{
				Fisicas cliente =(Fisicas)
						findById(idPersona, Long.class);
				if(cliente != null ){
					return cliente;
				}else{
					return null;
			}
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public VwSolicitanteSimple consultarFisicas(Long idPersona) throws FinanMadridException {
		try{
			VwSolicitanteSimpleFilter solicitantesSqlFilter = new VwSolicitanteSimpleFilter(idPersona);
			List<VwSolicitanteSimple> solicitantesList = (List<VwSolicitanteSimple>) filterService.findBySqlFilter(solicitantesSqlFilter);
			VwSolicitanteSimple solicitante = new VwSolicitanteSimple();
			if(!solicitantesList.isEmpty()){
				for (VwSolicitanteSimple element : solicitantesList) {
					if(element.getId().getIdPersona() != null && element.getId().getIdProsOper() != null){
						solicitante.setIdPuc(element.getIdPuc());
						solicitante.setIdRol(element.getIdRol());
						solicitante.setId(new VwSolicitanteSimpleId());
						solicitante.getId().setIdPersona(element.getId().getIdPersona()); 
						solicitante.getId().setIdProsOper(element.getId().getIdProsOper());
						solicitante.setPaterno(element.getPaterno());
						solicitante.setMaterno(element.getMaterno());
						solicitante.setNombre(element.getNombre());
						solicitante.setRfc(element.getRfc());
					}
				}					
			}
			return solicitante;
					
		}catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public List <VwConsultaEstadoCuenta> consultarContrato(final String rfc) throws FinanMadridException {
		
		
		
//		ReversosMasivosSqlFilter  filter =new ReversosMasivosSqlFilter(forma.getConjuntoIdOperAplicados());
//		List <SqlReversoMasivo> listaCandidatosReverso = (List <SqlReversoMasivo>) filterService.findBySqlFilter(filter);
//		for (SqlReversoMasivo element : listaCandidatosReverso) {
//			System.out.println("|||||||||| id_oper: "+element.getIdOper()+" id_det_cobro: "+ element.getIdDetCobro());
//			reversoDetalleCobrosManejador.ejecutarReverso(element.getIdOper(), element.getIdDetCobro(), new CatUsuarios(2686L), "S");
//		}
		
		try{
			
			//List<VwConsultaEstadoCuenta> listaPaso = new ArrayList<VwConsultaEstadoCuenta>();
			
			VwConsultaEstadoCuentaSqlFilter  filter =new VwConsultaEstadoCuentaSqlFilter(rfc);
			List <VwConsultaEstadoCuenta> list = (List <VwConsultaEstadoCuenta>) filterService.findBySqlFilter(filter);
			//if(!list.isEmpty()) {
				return list;			
			//}			
			
			
//			VwConsultaEstadoCuentaSqlFilter contratoSqlFilter = new VwConsultaEstadoCuentaSqlFilter(rfc);
//			List<VwConsultaEstadoCuenta> contratosList = (List<VwConsultaEstadoCuenta>) filterService.findBySqlFilter(contratoSqlFilter);
//			VwConsultaEstadoCuenta contratoVw = new VwConsultaEstadoCuenta();
//			if(!contratosList.isEmpty()){
//				for (VwConsultaEstadoCuenta element : contratosList) {
//					if(element.getId().getNumeroContrato() != null && element.getId().getRfc() != null){
//						contratoVw.setId(new VwConsultaEstadoCuentaId());
//						contratoVw.getId().setNumeroContrato(element.getId().getNumeroContrato()); 
//						contratoVw.getId().setRfc(element.getId().getRfc());
//						contratoVw.getId().setVehiculo(element.getId().getVehiculo());
//						contratoVw.setNombre(element.getNombre());
//						contratoVw.setNumeroCelular(element.getNumeroCelular());
//						contratoVw.setCorreoElectronico(element.getCorreoElectronico());
//						contratoVw.setIdPersona(element.getIdPersona());
//						contratoVw.setIdOper(element.getIdOper());						
//					}
//				}					
//			}
//			return contratoVw;
					
		}catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}	
	
	@SuppressWarnings("unchecked")
	public List<VwConsultaContratos> consultarContratos (Long idPersona) throws FinanMadridException{
		try {
			VwConsultaContratosClienteSqlFilter contratosSqlFilter = new VwConsultaContratosClienteSqlFilter(idPersona);
			List<VwConsultaContratos> contratosList = (List<VwConsultaContratos>) filterService.findBySqlFilter(contratosSqlFilter);
			return contratosList;				


		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}





}
