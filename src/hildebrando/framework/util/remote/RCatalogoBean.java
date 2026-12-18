package hildebrando.framework.util.remote;

import hildebrando.framework.util.CalcularCURP;
import hildebrando.framework.util.CalcularRFC;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.CatCausasCancelacionExt;
import finanmadrid.persistencia.ext.pojo.CatCausasRechazoExt;
import finanmadrid.persistencia.pojo.CatCausasCancelacion;
import finanmadrid.persistencia.pojo.CatCausasRechazo;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatNacionalidades;
import finanmadrid.persistencia.pojo.CatTransacciones;
import finanmadrid.persistencia.pojo.FmatfTCatTipoComisionista;
import finanmadrid.persistencia.pojo.reportes.FmatfTCatCnbvReportes;
import finanmadrid.persistencia.servicios.CatalogosService;

@SuppressWarnings("unchecked")
public class RCatalogoBean {
	private static final Log log = LogFactory.getLog(RCatalogoBean.class);
	
	private CatalogosService catalogosService;
	private SiafaService siafaManejador;

	
	
	public List<ClaveDescripcion> getReportesCNBV(String idSerie) throws FinanMadridException {
		try {
			List<ClaveDescripcion> catalogo = new ArrayList<ClaveDescripcion>();
			
			List<FmatfTCatCnbvReportes> list = (List<FmatfTCatCnbvReportes>) siafaManejador.findByProperty("serie", idSerie, FmatfTCatCnbvReportes.class);
			for (FmatfTCatCnbvReportes cnbv : list) {
				ClaveDescripcion elemento = new ClaveDescripcion(cnbv.getCveSubreporte(), cnbv.getClave());
				catalogo.add(elemento);
			}
			return catalogo;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar catalogo CNBV");
		}
		
	}
	
	/**
	 * Regresa catalogo de transacciones
	 * 
	 * @param idProceso
	 * @return
	 */
	public String calcCurp(String nombre, String apellidoPaterno, String apellidoMaterno, String nombrefecha, String sexo, Long entidad) {
		try {
			Long cveEstado = new Long(entidad);
			CatEstados cata = new CatEstados();
			cata = (CatEstados) catalogosService.findUniqueFromCatalog(CatEstados.class, cveEstado);
			return CalcularCURP.calcularCURP(nombre, apellidoPaterno, apellidoMaterno, nombrefecha, sexo, cata.getCveEstadoCurp());
		} catch (Exception e) {
			return "";
		}
	}
	
	public List<ClaveDescripcion> getTransacciones(Long idProceso) {
		List<ClaveDescripcion> transaccionesList = new ArrayList<ClaveDescripcion>();
		try {			
			transaccionesList = catalogosService.getCatalogoComoClaveDescripcion(CatTransacciones.class, "idTransaccion", "descripcion", Order.asc("descripcion"),true,"catProcesos.idProceso",idProceso);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return transaccionesList;
	}
	
	

	public List<ClaveDescripcion> mkCiudad(int edo) {
		//MACA 29/Ene/2014 Nueva arquitectura
		Long cveEstado = new Long(edo);
		List<ClaveDescripcion> cata = new ArrayList<ClaveDescripcion>();
		try {
			cata = catalogosService.getCatalogoComoClaveDescripcion(CatCiudades.class, "cveCiudad", "descripcion", Order.asc("descripcion"),true, "catEstados.cveEstado", cveEstado);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cata;
	}

	public List<NombreValor> mkCd(String cp) {
		CatalogosManejador cata = new CatalogosManejador();
		return cata.mkCd(cp);
	}
	public List<NombreValor> mkCd2(String cp) {
		CatalogosManejador cata = new CatalogosManejador();
		return cata.mkCd2(cp);
	}	

	public List<NombreValor> mkCol(String cp) {
		CatalogosManejador cata = new CatalogosManejador();
		return cata.mkCol(cp);
	}
	public List<NombreValor> mkCol2(String cp) {
		CatalogosManejador cata = new CatalogosManejador();
		return cata.mkCol2(cp);
	}
	
	public List<NombreValor> mkEdo(String cp) {
		CatalogosManejador cata = new CatalogosManejador();
		return cata.mkEdo(cp);
	}
	
	public List<NombreValor> mkEdo2(String cp) {
		CatalogosManejador cata = new CatalogosManejador();
		return cata.mkEdo2(cp);
	}

	public List<ClaveDescripcion> mkNacio(int nacio) {
		log.debug("Consultando catalogo nacionalidades...");
	
		List<ClaveDescripcion> nacionalidadesList = new ArrayList<ClaveDescripcion>();
		try {
			nacionalidadesList = catalogosService.getCatalogoComoClaveDescripcion(CatNacionalidades.class,"cveNacionalidad","descripcion",Order.asc("cveNacionalidad"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return nacionalidadesList;
	}
	

	public String calcRFC(String name, String pate, String mate, String date) {
		try {
			SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yy");
			return CalcularRFC.calcularRFC(name, pate, mate, sFormat.format(Parser.mkDate(date)));
		} catch (Exception e) {
			return "";
		}
	}

	public int mkAgeByDate(String date) {
		Calendar cal = Calendar.getInstance();
		try {
			cal.setTime(Parser.mkDate(date));
			return (int) Parser.calcularEdad(cal);
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	public List<ClaveDescripcion> causasCancelacion() {
		CatalogosManejador catalogosManejador = new CatalogosManejador();
		List<ClaveDescripcion> result = new ArrayList<ClaveDescripcion>();
		result.add(new ClaveDescripcion(0l, SiafaConstantes.ELEMENTO_SELECCIONAR));
		try {
			result = catalogosManejador.getCatalogoComoClaveDescripcion(CatCausasCancelacion.class, CatCausasCancelacionExt.ID, CatCausasCancelacionExt.DESCRIPCION);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public List<ClaveDescripcion> causasRechazo() {
		CatalogosManejador catalogosManejador = new CatalogosManejador();
		List<ClaveDescripcion> result = new ArrayList<ClaveDescripcion>();
		result.add(new ClaveDescripcion(0l, SiafaConstantes.ELEMENTO_SELECCIONAR));
		try {
			result = catalogosManejador.getCatalogoComoClaveDescripcion(CatCausasRechazo.class, CatCausasRechazoExt.ID, CatCausasRechazoExt.DESCRIPCION);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public List<ClaveDescripcion> tiposComisionista(Long tipoPersona) {
		List<ClaveDescripcion> result = new ArrayList<ClaveDescripcion>();
		result.add(new ClaveDescripcion(0l, SiafaConstantes.ELEMENTO_SELECCIONAR));
		try {
			List<FmatfTCatTipoComisionista> result2 = new ArrayList<FmatfTCatTipoComisionista>();
			
			result2 = (List<FmatfTCatTipoComisionista>) siafaManejador.findByProperty("idTipoPersona", 0L, FmatfTCatTipoComisionista.class, Order.asc("idTipoComisionista"));
			for (FmatfTCatTipoComisionista elem:result2) {
				result.add(new ClaveDescripcion(elem.getIdTipoComisionista() , elem.getDescripcion()));
			}
			
			result2 = (List<FmatfTCatTipoComisionista>) siafaManejador.findByProperty("idTipoPersona", tipoPersona, FmatfTCatTipoComisionista.class, Order.asc("idTipoComisionista"));
			for (FmatfTCatTipoComisionista elem:result2) {
				result.add(new ClaveDescripcion(elem.getIdTipoComisionista() , elem.getDescripcion()));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setSiafaManejador(SiafaService siafaManejador) {
		this.siafaManejador = siafaManejador;
	}

}
