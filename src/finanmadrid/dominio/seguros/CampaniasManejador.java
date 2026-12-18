package finanmadrid.dominio.seguros;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.consulta.ResultadosCampaniaTelefonicaForm;
import finanmadrid.persistencia.filters.consultas.ResultadoCampaniaTelefonicaSqlFilter;
import finanmadrid.persistencia.filters.seguros.SQLConsultaRenovaSeguimientoFilter;
import finanmadrid.persistencia.pojo.FmatfTCatContactado;
import finanmadrid.persistencia.pojo.FmatfTCatTipoContacto;
import finanmadrid.persistencia.pojo.FmatfTEstatusPolizaSeguro;
import finanmadrid.persistencia.pojo.FmatfTMotivosSeguimiento;
import finanmadrid.persistencia.pojo.SQLConsultaRenovaSeguimiento;
import finanmadrid.persistencia.pojo.SqlResultadoCampaniaTelefonica;
import finanmadrid.persistencia.pojo.seguros.FmatfTSeguimientoRenSeg;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

public class CampaniasManejador extends SiafaManejador implements
		CampaniasService {
	private static Log log = LogFactory.getLog(CampaniasManejador.class);

	private FilterService filterService;
	private CatalogosService catalogosService;

	@Override
	public List<ClaveDescripcion> consultarCatalogoContactado()
			throws FinanMadridException {

		try {
			return catalogosService.getCatalogoComoClaveDescripcion(
					FmatfTCatContactado.class, "idContactado", "descripcion",
					Order.asc("idContactado"));

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}

	@Override
	public List<ClaveDescripcion> consultarCatalogoTipoContacto(Long id)
			throws FinanMadridException {
		// log.debug("Consutaltando catalogo de ramos del vendedor con usuario "+usuario.getUsuario());
		try {
			return catalogosService.getCatalogoComoClaveDescripcion(
					FmatfTCatTipoContacto.class, "id.idTipoContacto",
					"descripcion", true, "id.fmatfTCatContactado.idContactado",
					id);

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}

	@Override
	public List<ClaveDescripcion> consultarCatalogoEstatus()
			throws FinanMadridException {
		try {
			return catalogosService.getCatalogoComoClaveDescripcion(
					FmatfTEstatusPolizaSeguro.class, "idEstatusPoliza",
					"descripcion", Order.asc("idEstatusPoliza"));

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}

	@Override
	public List<ClaveDescripcion> consultarCatalogoMotivos(Long id)
			throws FinanMadridException {
		try {
			return catalogosService.getCatalogoComoClaveDescripcion(
					FmatfTMotivosSeguimiento.class, "id.idMotivo",
					"descripcion", true,
					"id.fmatfTEstatusPolizaSeguro.idEstatusPoliza", id);

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SQLConsultaRenovaSeguimiento> consultaNuevos(String paterno,
			String materno, String nombre, String rfc, String contrato,String razonSocial)
			throws FinanMadridException {
		try {
			SQLConsultaRenovaSeguimientoFilter filter = new SQLConsultaRenovaSeguimientoFilter(
					paterno, materno, nombre, rfc, contrato,razonSocial);
			List<SQLConsultaRenovaSeguimiento> lista = (List<SQLConsultaRenovaSeguimiento>) filterService
					.findBySqlFilter(filter);
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general",
					"Error en obtenerTipoPlan.");
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<FmatfTCatTipoContacto> consultaTipoContacto(String id)
			throws FinanMadridException {
		log.debug("Consultando contratos localizadores");

		try {
			List<FmatfTCatTipoContacto> lista = (List<FmatfTCatTipoContacto>) super
					.findByWhere("id.fmatfTCatContactado.idContactado = " + id,
							FmatfTCatTipoContacto.class);
			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general",
					"Error en consultaAvalesTitulares.");
		}
	}

	@SuppressWarnings("unchecked")
	public FmatfTSeguimientoRenSeg consultaDetalle(String idPoliza)
			throws FinanMadridException {
		log.debug("Consultando registro seguimiento renovacion seguros");
		FmatfTSeguimientoRenSeg reg = new FmatfTSeguimientoRenSeg();
		try {
			List<FmatfTSeguimientoRenSeg> lista = (List<FmatfTSeguimientoRenSeg>) super
					.findByWhere("idPolizaSeguros = " + idPoliza,FmatfTSeguimientoRenSeg.class);
			for (FmatfTSeguimientoRenSeg dato : lista) {
				reg = dato;
			}
			return reg;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general",
					"Error en consultaAvalesTitulares.");
		}
	}

	public int guardaDetalle(FmatfTSeguimientoRenSeg reg)
			throws FinanMadridException {
		log.debug("Alta detalle campanias");
		try {
			this.guardar(reg);
			return 0;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general",
					"Error al guardar el detalle del seguimiento.");
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlResultadoCampaniaTelefonica> consultarResultadoCampania(ResultadosCampaniaTelefonicaForm form) throws FinanMadridException {
		List<SqlResultadoCampaniaTelefonica> resultadoCampaniaTelefonicas = new ArrayList<SqlResultadoCampaniaTelefonica>();
		
		if(form.getFechaInicio() != null && form.getFechaInicio() != "" && form.getFechaFin() != null && form.getFechaFin() != "" 
			|| form.getNombre() != null && form.getNombre() != "" || form.getPaterno() != null && form.getPaterno() != ""
			|| form.getMaterno() != null && form.getMaterno() != "" ||form.getContrato() != null && form.getContrato() != ""){
			
			ResultadoCampaniaTelefonicaSqlFilter sqlfilter = new ResultadoCampaniaTelefonicaSqlFilter(form);
			resultadoCampaniaTelefonicas = (List<SqlResultadoCampaniaTelefonica>) filterService.findBySqlFilter(sqlfilter);
		}else{
			ResultadoCampaniaTelefonicaSqlFilter sqlfilter = new ResultadoCampaniaTelefonicaSqlFilter(form);
			resultadoCampaniaTelefonicas = (List<SqlResultadoCampaniaTelefonica>) filterService.findBySqlFilter(sqlfilter);
		}
		
		//resultadoCampaniaTelefonicas = (List<SqlResultadoCampaniaTelefonica>) filterService.findBySqlFilter(sqlfilter);
		return resultadoCampaniaTelefonicas;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

}
