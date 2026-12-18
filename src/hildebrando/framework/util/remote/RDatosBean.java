package hildebrando.framework.util.remote;

import hildebrando.framework.util.FechaUtil;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobros.UltimoCobroAplicadoHqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCalculoCat;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class RDatosBean extends SessionDWR {
	private static final Log log = LogFactory.getLog(RDatosBean.class);
	
	private SiafaService siafaManejador;
	private FilterService filterService;
	
	public int calcAge(String cade) {
		Date birth = Parser.mkDate(cade);
		if(birth == null)
			return 0;
		return Parser.getAge(birth).intValue();
	}
	
	 public String getValidaFechaGenerica(String fechaInicial, String fechaFinal)throws FinanMadridException{
	        String error = "";
	        
	        Date fIni = Parser.mkDate(fechaInicial);
	        Date fFin = Parser.mkDate(fechaFinal);
	        if (fIni != null || fFin != null){
	               if(fIni == null || fFin == null){
	                     error = "Debe ingresar Fecha Inicio y Fecha Final o ninguna";
	               } else if (fIni.compareTo(fFin) > 0) {
	                     error = "La fecha Final es menor a la Inicial";
	               } else if (!FechaUtil.validaDiasAnio(Parser.mkDate(fechaInicial),Parser.mkDate(fechaFinal))){
	                     error = "El Rango de fecha debe ser menor ó igual a 1 año";
	               } else if (fIni.compareTo(new Date()) > 0) {
	                     error = "Fecha inicio NO puede ser mayor al dia de Hoy";
	               } else if (fFin.compareTo(new Date()) > 0) {
	                     error = "Fecha final NO puede ser mayor al dia de Hoy";
	               }
	        }
	        return error;
	 }
	 
	 
	 
	 public String getValidacionRangoFechas(String fechaInicial, String fechaFinal)throws FinanMadridException{
	        String error = "";
	        
	        Date fIni = Parser.mkDate(fechaInicial);
	        Date fFin = Parser.mkDate(fechaFinal);
	        if (fIni != null || fFin != null){
	               if(fIni == null || fFin == null){
	                     error = "Debe ingresar Fecha Inicio y Fecha Final o ninguna";
	               } else if (fIni.compareTo(fFin) > 0) {
	                     error = "La fecha Final es anterior a la Inicial";
	               } else if (fIni.compareTo(new Date()) > 0) {
	                     error = "Fecha inicio NO puede ser posterior al dia de Hoy";
	               } else if (fFin.compareTo(new Date()) > 0) {
	                     error = "Fecha final NO puede ser posterior al dia de Hoy";
	               } else if (!FechaUtil.validaDiasAnio(fIni,fFin)){
	                     error = "El Rango de fecha debe ser menor ó igual a 1 año";
	               }
	        }
	        return error;
	 }

		
		
	/**
	 * 	
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean getValidaDias(String fechaInicial, String fechaFinal)throws FinanMadridException{
		return FechaUtil.validaDiasAnio(Parser.mkDate(fechaInicial),Parser.mkDate(fechaFinal));
	}
	
	
	/**
	 * Valida si ya se ha actualizado el CAT durante el periodo contable activo
	 * 
	 * @return
	 */
	public Boolean validarPeriodoHistoricoCAT() {
		log.debug("Validando si el calculo de CAT al cierre ya se realizo para el periodo activo");
		CatPeriodosContables preiodo = (CatPeriodosContables) siafaManejador.findUniqueByProperty("abierto", SiafaConstantes.ACTIVO, CatPeriodosContables.class);
		List<FmatfTCalculoCat> cats = (List<FmatfTCalculoCat>) siafaManejador.findByProperty("catPeriodosContables", preiodo, FmatfTCalculoCat.class);
		return !cats.isEmpty();
	}
	
	/**
	 * Valida si ya se ha actualizado el CAT el dia de la validación
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public Boolean validarDiaHistoricoCAT() throws FinanMadridException {
		log.debug("Validando si el CAT esta actualizado al cierre de mes...");
		try {
			Timestamp ultimaActualizacionCAT = (Timestamp) siafaManejador.findUniqueByProperties(FmatfTCalculoCat.class, UniqueOperation.max("fecha"), "trunc(fecha) = trunc(?)", new Date());
			return (ultimaActualizacionCAT != null);	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al validar calculo CAT cierre");
		}
	}
	
	/**
	 * Valida si la ultima actualización del CAT es posterior al ultimo cobro aplicado
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public Boolean validarCalculoCATCierre() throws FinanMadridException {
		log.debug("Validando si el CAT esta actualizado al cierre de mes...");
		try {
			
			CatPeriodosContables preiodo = (CatPeriodosContables) siafaManejador.findUniqueByProperty("abierto", SiafaConstantes.ACTIVO, CatPeriodosContables.class);
			Timestamp ultimaActualizacionCAT = (Timestamp) siafaManejador.findUniqueByProperties(FmatfTCalculoCat.class, UniqueOperation.max("fecha"), "catPeriodosContables = ?", preiodo);
			if (ultimaActualizacionCAT != null) {
				
				HqlFilter hqlFilter = new UltimoCobroAplicadoHqlFilter();
				hqlFilter.setUniqueOperation(UniqueOperation.single());
				Date ultimoCobroAplicado = (Date) filterService.getUniqueResultByHqlFilter(hqlFilter);
				
				return ultimaActualizacionCAT.after(ultimoCobroAplicado);	
			} else {
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al validar calculo CAT cierre");
		}
	}
	
	

	public void setSiafaManejador(SiafaService siafaManejador) {
		this.siafaManejador = siafaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
