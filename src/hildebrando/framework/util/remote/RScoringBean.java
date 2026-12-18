package hildebrando.framework.util.remote;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatfTCtasScoringIndiv;
import finanmadrid.persistencia.pojo.FmatfTCtasScoringIndivId;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class RScoringBean extends SessionDWR {
	private static final Log log = LogFactory.getLog(RScoringBean.class);
	
	private SiafaService siafaManejador;
	private FilterService filterService;
	private NvoScoringService nvoScoringManejador;
	
	/**
	 * Valida si ya se ha actualizado el CAT durante el periodo contable activo
	 * 
	 * @return
	 */
	public Boolean guardaMontoMinimo(Long idScoringIndividual, Integer idCredito, Double monto) {
		log.debug("Validando si el calculo de CAT al cierre ya se realizo para el periodo activo");
		FmatfTCtasScoringIndivId id = new FmatfTCtasScoringIndivId(idScoringIndividual,idCredito);
		boolean resp= false;
		try {
			FmatfTCtasScoringIndiv scoring = (FmatfTCtasScoringIndiv) siafaManejador.findById(id, FmatfTCtasScoringIndiv.class);
			if(monto==null)
				monto = new Double(0.0);
			scoring.setMontoMinimo(monto);
			siafaManejador.guardar(scoring);
			resp=true;

		} catch (Exception e) {
			resp= false;
			e.printStackTrace();
		}
		return resp;
	}
	public Boolean guardaScore(int bcscore) {
		log.debug("actualiza parametro bcscore");
		
		boolean resp= false;
		try {
			CatParametros param = (CatParametros) siafaManejador.findById(228l, CatParametros.class);//idParametro
			param.setValor(new Integer(bcscore).toString());
			siafaManejador.guardar(param);
			resp=true;
		} catch (Exception e) {
			resp= false;
			e.printStackTrace();
		}
		return resp;
	}
	//	scoring.guardaScore( score.value, function(resp){
	
	/**
	 * Valida si ya se ha actualizado el CAT el dia de la validación
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
//	public Boolean validarDiaHistoricoCAT() throws FinanMadridException {
//		log.debug("Validando si el CAT esta actualizado al cierre de mes...");
//		try {
//			Timestamp ultimaActualizacionCAT = (Timestamp) siafaManejador.findUniqueByProperties(FmatfTCalculoCat.class, UniqueOperation.max("fecha"), "trunc(fecha) = trunc(?)", new Date());
//			return (ultimaActualizacionCAT != null);	
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("Error al validar calculo CAT cierre");
//		}
//	}
	
	/**
	 * Valida si la ultima actualización del CAT es posterior al ultimo cobro aplicado
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
//	public Boolean validarCalculoCATCierre() throws FinanMadridException {
//		log.debug("Validando si el CAT esta actualizado al cierre de mes...");
//		try {
//			
//			CatPeriodosContables preiodo = (CatPeriodosContables) siafaManejador.findUniqueByProperty("abierto", SiafaConstantes.ACTIVO, CatPeriodosContables.class);
//			Timestamp ultimaActualizacionCAT = (Timestamp) siafaManejador.findUniqueByProperties(FmatfTCalculoCat.class, UniqueOperation.max("fecha"), "catPeriodosContables = ?", preiodo);
//			if (ultimaActualizacionCAT != null) {
//				
//				HqlFilter hqlFilter = new UltimoCobroAplicadoHqlFilter();
//				hqlFilter.setUniqueOperation(UniqueOperation.single());
//				Date ultimoCobroAplicado = (Date) filterService.getUniqueResultByHqlFilter(hqlFilter);
//				
//				return ultimaActualizacionCAT.after(ultimoCobroAplicado);	
//			} else {
//				return false;
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("Error al validar calculo CAT cierre");
//		}
//	}
	
	

	public void setSiafaManejador(SiafaService siafaManejador) {
		this.siafaManejador = siafaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setNvoScoringManejador(NvoScoringService nvoScoringManejador) {
		this.nvoScoringManejador = nvoScoringManejador;
	}
	
}
