/**
 * 
 */
package finanmadrid.dominio.procesos.renovacionSeguros;


import javax.validation.ValidationException;

import org.fmm.archivos.carga.Validador;
import org.fmm.dao.SiafaDAO;

import finanmadrid.beans.procesos.renovacionesSeguros.AvisoRenovacionesSegurosBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author MCHAVEZ
 * @since 27/06/2018
 * @param <T>
 * @version 1.0
 */
public class AvisoRenovacionesValidador<T> extends Validador<T> {

	private SiafaDAO siafaDAO;
	private FilterService filterService;
	

	public AvisoRenovacionesValidador(SiafaDAO siafaDAO, FilterService filterService) {
		super();
		this.siafaDAO = siafaDAO;
		this.filterService = filterService;
	}

	
	@SuppressWarnings("unchecked")
	public void aplicarValidacionesNegocio(T objetoAValidar) throws ValidationException {
		try {
			AvisoRenovacionesSegurosBean bean = (AvisoRenovacionesSegurosBean) objetoAValidar;

			String contrato = "";
			contrato = Parser.lpad(bean.getContrato().trim(), '0', 13);

			Long idOper = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("idOper"), "numeroContrato = ? ", contrato);
			

			if(idOper == null) {
				throw new ValidationException("CONTRATO"+ SEPARADOR +bean.getContrato().trim()+" Invalido");
			}

			Long idProsOper = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper = ? and prospectoOperaciones.catStatusOperacion.cveStatus in (7,8,19,20,23,25) ", idOper);
			if(idProsOper == null) {
				throw new ValidationException("CONTRATO"+ SEPARADOR + "No pertenece a la cartera viva");
			}
			
//			Long idPropietario = (Long) siafaDAO.findUniqueByProperties(Operaciones.class, UniqueOperation.max("fmatfTCatPropietario.idPropietario"), "idOper = ? ", idOper);			
//			if (Propietario.MULTIVA.getId().equals(idPropietario)){
//				throw new ValidationException("CONTRATO"+ SEPARADOR +bean.getContrato().trim()+" pertenece a MULTIVA");
//			}

//			ReglasRenovacionesSegurosSqlFilter filter1 = new ReglasRenovacionesSegurosSqlFilter(idOper);
//			filter1.setUniqueOperation(UniqueOperation.single());
//			SqlReglasRenovacionesSeguros listaRecibosImpagos = (SqlReglasRenovacionesSeguros) filterService.getUniqueResultBySqlFilter(filter1);
//			
//
//			CatParametros catParametros = (CatParametros) siafaDAO.findUniqueByProperty("descripcion", "RENOVACION_SEGUROS_IMPAGADOS", CatParametros.class);
//			Long umbralImpagos = Parser.mkLong(catParametros.getValor());						
//			if(listaRecibosImpagos != null && listaRecibosImpagos.getNumeroRecibo() > umbralImpagos) {
//				throw new ValidationException("RECIBOS_IMPAGADOS"+ SEPARADOR + "Mas de " + umbralImpagos+ " impagados");
//			}
//			
//			SqlFilter filter = new DatosTablaAmortizacionSqlFilter(idOper);
//			filter.setUniqueOperation(UniqueOperation.single());
//			SqlDatosTablaAmortizacion plazoActualBean = (SqlDatosTablaAmortizacion) filterService.getUniqueResultBySqlFilter(filter);
//			if(plazoActualBean.getPlazoRemanente() < 6){
//				throw new ValidationException("PLAZO_REMANENTE"+ SEPARADOR + "Menos de 6 meses");
//			}
			
//			if(StringUtils.isBlank(bean.getPoliza())) {
//				throw new ValidationException("POLIZA"+ SEPARADOR +bean.getContrato().trim()+" es requerida");
//			}
//			
//			if(!"1".equals(bean.getTipoPoliza()) && !"2".equals(bean.getTipoPoliza())) {
//				throw new ValidationException("TIPO POLIZA"+ SEPARADOR +bean.getTipoPoliza().trim()+" No Valida");
//			}
//			
//			Long idAseguradora = (Long) 
//			siafaDAO.findUniqueByProperties(FmatfTCatAseguradoraBroker.class, UniqueOperation.max("id.fmatfTCatAseguradoras.idAseguradora"), "descripcionBroker = ? and id.fmatfTCatTipoBroker.idTipoBroker = ? ", bean.getAseguradora().trim(), TipoBroker.MURGUIA.getId());
//			if(idAseguradora == null) {
//				throw new ValidationException("ASEGURADORA"+ SEPARADOR +bean.getAseguradora().trim());
//			}
//			
//			List<FmatfTPolizaSeguros> fmatfTPolizaSeguros = (List<FmatfTPolizaSeguros>) siafaDAO.findByProperties(FmatfTPolizaSeguros.class, "poliza = ? and fmatfTCotizacionSeguro.fmatfTCatAseguradoraBroker.id.fmatfTCatAseguradoras.idAseguradora = ?  and fmatfTCatEstatusPoliza.idEstatusPoliza = ? ", bean.getPoliza().trim(), idAseguradora, 1L);
//			
//			if(!fmatfTPolizaSeguros.isEmpty()) {
//				throw new ValidationException("POLIZA"+ SEPARADOR +bean.getPoliza()+" ya fue registrado en sistema y esta activa para el credito "+ idOper);
//			}
//			
//			if(!validaFormatoFecha(bean.getVigenciaInicial())) {
//				throw new ValidationException("VigenciaInicial dd/mm/yyyy"+ SEPARADOR + "Formato de fecha Incorrecto");
//			}
//			
//			if(!validaFormatoFecha(bean.getVigenciaFinal())) {
//				throw new ValidationException("VigenciaFinal dd/mm/yyyy"+ SEPARADOR + "Formato de fecha Incorrecto");
//			}
			
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new ValidationException("GENERAL"+ SEPARADOR + "Error de sistema "+e.getLocalizedMessage());
		}
		    
					
	}
	
	
}
