package finanmadrid.dominio.pld;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.pld.RptAdminConfidPldSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatfTBitacoraRptConfid;
import finanmadrid.persistencia.pojo.FmatfTCatCalificaEstatus;
import finanmadrid.persistencia.pojo.FmatfTCatInusualidadPrinci;
import finanmadrid.persistencia.pojo.FmatfTCatRptConfidencial;
import finanmadrid.persistencia.pojo.SqlRptAdminConfid;
import finanmadrid.persistencia.servicios.FilterService;

public class ReporteConfidencialManejador extends SiafaManejador implements ReporteConfidencialService{
	private static Log log = LogFactory.getLog(ReporteConfidencialManejador.class);
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.ReporteConfidencialService#guardarReporteConfidencial(java.lang.Long, java.lang.String, java.lang.Long, java.lang.Long, java.lang.String)
	 */
	public void guardarReporteConfidencial(Long tipoReporte, String numeroContrato, Long idProsOper, Long inusualidadPrincipal, String descripcion)throws FinanMadridException{
		log.debug("Guardando Reporte Confidencial...");
		try {
				FmatfTBitacoraRptConfid fmatfTBitacoraRptConfid = new FmatfTBitacoraRptConfid();
				fmatfTBitacoraRptConfid.setFmatfTCatRptConfidencial(new FmatfTCatRptConfidencial(tipoReporte));
				fmatfTBitacoraRptConfid.setNumeroContrato(numeroContrato);
				fmatfTBitacoraRptConfid.setSolicitud(idProsOper);
				fmatfTBitacoraRptConfid.setFmatfTCatInusualidadPrinci(new FmatfTCatInusualidadPrinci(inusualidadPrincipal));
				fmatfTBitacoraRptConfid.setDescripcion(descripcion);
				fmatfTBitacoraRptConfid.setFecha(Parser.mkDate(Parser.shDateHhMmm(new Date())));
				fmatfTBitacoraRptConfid.setFmatfTCatCalificaEstatus(new FmatfTCatCalificaEstatus(1L));
				guardar(fmatfTBitacoraRptConfid);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarReporteConfidencial.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.pld.ReporteConfidencialService#consultarReporteConfidAdmin(java.lang.Long, java.util.Date, java.lang.Long, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List <SqlRptAdminConfid> consultarReporteConfidAdmin(Long numeroReporte, Date fechaInicial, Date fechaFinal , Long tipoReporte, Long estatus)throws FinanMadridException{
		log.debug("consultar Reporte Confidencial Admin...");
		try {
			String fechaI = "";
			if(fechaInicial!=null){
				if(!"".equals( fechaInicial)){
					fechaI = Parser.shDate(fechaInicial);
				}
			}
			String fechaF = "";
			if(fechaFinal!=null){
				if(!"".equals( fechaFinal)){
					fechaF = Parser.shDate(fechaFinal);
				}
			}
			
			RptAdminConfidPldSqlFilter filter = new RptAdminConfidPldSqlFilter(numeroReporte,fechaI,fechaF,tipoReporte,estatus);
			List <SqlRptAdminConfid> listaReporteAdmin= (List <SqlRptAdminConfid>) filterService.findBySqlFilter(filter);
			return listaReporteAdmin;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarReporteConfidAdmin.");
		}
	}
	
	
	public void guardarDictamen(Long idBitacoraConf, Long idEstatus, String dictamenFinal, String usuario ,Date fechaDictamen)throws FinanMadridException{
		log.debug("Guardando Dictamen Confidencial...");
		try {
			FmatfTBitacoraRptConfid fmatfTBitacoraRptConfid = (FmatfTBitacoraRptConfid) findUniqueByProperties(FmatfTBitacoraRptConfid.class, "idBitacoraConf = ? ", idBitacoraConf);
			fmatfTBitacoraRptConfid.setFmatfTCatCalificaEstatus(new FmatfTCatCalificaEstatus(idEstatus));
			fmatfTBitacoraRptConfid.setDictamenResultado(dictamenFinal);
			fmatfTBitacoraRptConfid.setFechaDictamen(fechaDictamen);
			fmatfTBitacoraRptConfid.setUsuario(usuario);
			guardar(fmatfTBitacoraRptConfid);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDictamen.");
		}
	}

	/**
	 * consulta titular del correo de alerta cron pld
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarTitularCorreosAlerta()throws FinanMadridException{
		log.debug("Guardando Dictamen Confidencial...");
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.EMAIL_ALERTA_ALTO_RIESGO_PLD_TITULAR);
			return catParametros.getValor();
				} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarTitularCorreosAlerta.");
		}
	}
	
	/**
	 * consulta copia del correo de alerta cron pld
	 * @param idBitacoraConf
	 * @param idEstatus
	 * @param dictamenFinal
	 * @param usuario
	 * @param fechaDictamen
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public String [] consultarCopiaCorreosAlerta()throws FinanMadridException{
		log.debug("Guardando Dictamen Confidencial...");
		try {
			String [] ccp ={""};
			List <CatParametros> lista = new ArrayList<CatParametros>();
			lista =(List <CatParametros> ) findByProperty("descripcion", SiafaConstantes.EMAIL_ALERTA_ALTO_RIESGO_PLD_COPIA , CatParametros.class);
			if(!lista.isEmpty()) {
				ccp =lista.get(0).getValor().split(","); 
			}
			return ccp;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarCopiaCorreosAlerta.");
		}
	}
	
	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
