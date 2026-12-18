package finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial;

import java.util.Date;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.regulatorios.CalificaBuroBean;
import finanmadrid.beans.regulatorios.EstadosFinancierosBean;
import finanmadrid.beans.regulatorios.InformacionCualitativaBean;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.reportes.eprc.EeffAuditados;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificaBuro;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificaBuroId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificacionCartera;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificacionCarteraId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatAgenciasCalific;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatCaractCompetencia;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatCompAccionaria;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatConcentrClientes;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatConcentrProveedor;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatEstrucOrg;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatFinancierosAuditados;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatIndepConsejoAdmn;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEdosFinancieros;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEdosFinancierosId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTInfCualitativa;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTInfCualitativaId;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author MCHAVEZ
 * @version 1.0 28/07/2016 
 */
public class InfoCarteraComercialManejador extends SiafaManejador implements InfoCarteraComercialService  {
	private static Log log = LogFactory.getLog(InfoCarteraComercialManejador.class);
	
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial.InfoCarteraComercialService#guardarCalificaBuro(java.lang.Long, java.lang.Long, finanmadrid.beans.regulatorios.CalificaBuroBean)
	 */
	@Override
	public void guardarCalificaBuro(Long idPeriodo, Long idUsuario, CalificaBuroBean calificaBuroBean) throws FinanMadridException {
		log.debug("Guardando califica buro...");
		try {
			FmatfTCalificaBuro calificaBuro = new FmatfTCalificaBuro();
			BeanUtils.copyProperties(calificaBuro, calificaBuroBean);
			calificaBuro.setId(new FmatfTCalificaBuroId(calificaBuroBean.getTipoPersona(), calificaBuroBean.getIdPersona(), idPeriodo));
			calificaBuro.setFechaCreacion(new Date());
			calificaBuro.setCatUsuarios(new CatUsuarios(idUsuario));
			calificaBuro.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			
			guardar(calificaBuro);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar Califica Buro");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial.InfoCarteraComercialService#guardarEstadosFinancieros(java.lang.Long, java.lang.Long, finanmadrid.beans.regulatorios.EstadosFinancierosBean)
	 */
	@Override
	public void guardarEstadosFinancieros(Long idPeriodo, Long idUsuario, EstadosFinancierosBean estadosFinancierosBean) throws FinanMadridException {
		log.debug("Guardando estados financieros...");
		try {
			FmatfTEdosFinancieros edosFinancieros = new FmatfTEdosFinancieros();
			BeanUtils.copyProperties(edosFinancieros, estadosFinancierosBean);
			edosFinancieros.setId(new FmatfTEdosFinancierosId(estadosFinancierosBean.getTipoPersona(), estadosFinancierosBean.getIdPersona(), idPeriodo));
			edosFinancieros.setFechaCreacion(new Date());
			edosFinancieros.setCatUsuarios(new CatUsuarios(idUsuario));
			edosFinancieros.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			edosFinancieros.setEeffAuditados(new EeffAuditados(estadosFinancierosBean.getAuditados()));
			
			edosFinancieros.setScian(estadosFinancierosBean.getScian());
			edosFinancieros.setCtasDocsPorCobrar(estadosFinancierosBean.getCtasDocsPorCobrar());
			edosFinancieros.setEfectivo(estadosFinancierosBean.getEfectivo());
			edosFinancieros.setGastosPorIntereses(estadosFinancierosBean.getGastosPorIntereses());
			edosFinancieros.setInversionesCorto(estadosFinancierosBean.getInversionesCorto());
			edosFinancieros.setPropiedadPlantaEquipo(estadosFinancierosBean.getPropiedadPlantaEquipo());
			edosFinancieros.setProveedores(estadosFinancierosBean.getProveedores());
			edosFinancieros.setPrestamoCorto(estadosFinancierosBean.getPrestamoCorto());
			edosFinancieros.setCostoVentas(estadosFinancierosBean.getCostoVentas());
			edosFinancieros.setUtilidadBruta(estadosFinancierosBean.getUtilidadBruta());

			guardar(edosFinancieros);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar Estados Financieros");
		}
	}
	
	/*
	 * 
	 */
	@Override
	public void guardarInfoCualitativa(Long idPeriodo, Long idUsuario, InformacionCualitativaBean infCualitaBean) throws FinanMadridException {
		log.debug("Guardando información cualitativa...");
		try {
			FmatfTInfCualitativa infCualitativa = new FmatfTInfCualitativa(); 
			BeanUtils.copyProperties(infCualitativa, infCualitaBean);
			infCualitativa.setId(new FmatfTInfCualitativaId(infCualitaBean.getTipoPersona(), infCualitaBean.getIdPersona(), idPeriodo));
			infCualitativa.setFechaCreacion(new Date());
			infCualitativa.setCatUsuarios(new CatUsuarios(idUsuario));
			
			infCualitativa.setEstabEconomica(infCualitaBean.getEstabEconomica());
			//infCualitativa.setFinancierosAuditados(infCualitaBean.getFinancierosAuditados());
			infCualitativa.setFmatfTCatAgenciasCalific(new FmatfTCatAgenciasCalific(infCualitaBean.getAgenciasCalif()));
			infCualitativa.setFmatfTCatCaractCompetencia(new FmatfTCatCaractCompetencia(infCualitaBean.getCaractCompeten()));
			infCualitativa.setFmatfTCatCompAccionaria(new FmatfTCatCompAccionaria(infCualitaBean.getCompAccionaria()));
			infCualitativa.setFmatfTCatConcentrClientes(new FmatfTCatConcentrClientes(infCualitaBean.getConcentrClientes()));
			infCualitativa.setFmatfTCatConcentrProveedor(new FmatfTCatConcentrProveedor(infCualitaBean.getConcentrClientes()));
			infCualitativa.setFmatfTCatEstrucOrg(new FmatfTCatEstrucOrg(infCualitaBean.getEstructuraOrga()));
			infCualitativa.setFmatfTCatIndepConsejoAdmn(new FmatfTCatIndepConsejoAdmn(infCualitaBean.getIndependConsejoAdmn()));
			infCualitativa.setFmatfTCatFinancierosAuditados(new FmatfTCatFinancierosAuditados(infCualitaBean.getFinancierosAuditados()));
			
			guardar(infCualitativa);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar Información Cualitativa");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial.InfoCarteraComercialService#guardarCalificacionCartera(java.lang.Long, java.lang.Long, java.lang.Double, java.lang.Double, java.lang.String, java.lang.Double, java.lang.Long)
	 */
	@Override
	public void guardarCalificacionCartera(Long idOper, Long idPeriodo,	Double capitalValor, Double interesesDevengados, String calificacionCartera, Double importeReserva, Long idUsuario)	throws FinanMadridException, ValidationException {
		log.debug("Guardando registro calificación cartera...");
		try{
			FmatfTCalificacionCartera calCartera = (FmatfTCalificacionCartera)findUniqueByProperties(FmatfTCalificacionCartera.class, "id.idOper = ? and id.idPeriodo = ?",idOper.intValue(), idPeriodo.intValue());
			
			if(calCartera != null && calCartera.getOperaciones().getIdOper() != null && calCartera.getCatPeriodosContables().getIdPeriodo() != null ){
				throw new ValidationException("error.validacion","no se pudo continuar con la operacion debido a que el registro ya existe.");
			}
			if(calCartera == null){
				calCartera = new FmatfTCalificacionCartera(); 
			}
			
			FmatfTCalificacionCarteraId calCarteraId = new FmatfTCalificacionCarteraId();
			calCarteraId.setIdOper(idOper.intValue());
			calCarteraId.setIdPeriodo(idPeriodo.intValue());
			calCartera.setId(calCarteraId);
			Operaciones oper = new Operaciones();
			oper.setIdOper(idOper);
			calCartera.setOperaciones(oper);
			CatPeriodosContables catPeriodo = new CatPeriodosContables();
			catPeriodo.setIdPeriodo(idPeriodo);
			calCartera.setCatPeriodosContables(catPeriodo);
			calCartera.setCapitalValor(capitalValor);
			calCartera.setInteresesDevengados(interesesDevengados);
			calCartera.setCalificacionCartera(calificacionCartera);
			calCartera.setImporteReserva(importeReserva);
			calCartera.setFechaCreacion(new Date());
			CatUsuarios catUsuarios = new CatUsuarios();
			catUsuarios.setIdUsuario(idUsuario);
			calCartera.setCatUsuarios(catUsuarios);
			
			guardar(calCartera);
		}
		catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al guardar persona NO autorizada por SHCP.");
		}
		
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	
	
	
}
