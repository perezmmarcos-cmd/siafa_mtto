package finanmadrid.dominio.consultas;

import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.seguros.CotizacionSegurosSqlFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfCatBrokerSeguroExterno;
import finanmadrid.persistencia.pojo.FmatfCatOrigenSeguroExterno;
import finanmadrid.persistencia.pojo.FmatfTSeguroExterno;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoras;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.servicios.FilterService;

public class ConsultaActualizaPolizaAutoManejador extends SiafaManejador implements ConsultaActualizaPolizaAutoService{
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaActualizaPolizaAutoService#guardarSeguroExternoAseguradora(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public void guardarSeguroExternoAseguradora(Long idProsOper, Long aseguradora, Long idUsuario) throws FinanMadridException {
		
		FmatfTSeguroExterno fmatfTSeguroExterno= (FmatfTSeguroExterno) findUniqueByProperties(FmatfTSeguroExterno.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		if(fmatfTSeguroExterno!=null){
			fmatfTSeguroExterno.setFmatfTCatAseguradoras(new FmatfTCatAseguradoras(aseguradora));
			fmatfTSeguroExterno.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatfTSeguroExterno.setCatUsuarios(new CatUsuarios(idUsuario));
			fmatfTSeguroExterno.setFecha(new Date());
			guardar(fmatfTSeguroExterno);

		}else{
			FmatfTSeguroExterno fmatfTSeguroExternoVacio = new FmatfTSeguroExterno();
			fmatfTSeguroExternoVacio.setFmatfTCatAseguradoras(new FmatfTCatAseguradoras(aseguradora));
			fmatfTSeguroExternoVacio.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatfTSeguroExternoVacio.setCatUsuarios(new CatUsuarios(idUsuario));
			fmatfTSeguroExternoVacio.setFecha(new Date());
			guardar(fmatfTSeguroExternoVacio);

		}
		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaActualizaPolizaAutoService#guardarSeguroExternoBroker(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public void guardarSeguroExternoBroker(Long idProsOper, Long broker, Long idUsuario) throws FinanMadridException {
		FmatfTSeguroExterno fmatfTSeguroExterno= (FmatfTSeguroExterno) findUniqueByProperties(FmatfTSeguroExterno.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);

		if(fmatfTSeguroExterno!=null){
			fmatfTSeguroExterno.setFmatfCatBrokerSeguroExterno(new FmatfCatBrokerSeguroExterno(broker));
			fmatfTSeguroExterno.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatfTSeguroExterno.setCatUsuarios(new CatUsuarios(idUsuario));
			fmatfTSeguroExterno.setFecha(new Date());
			guardar(fmatfTSeguroExterno);


		}else{
			FmatfTSeguroExterno fmatfTSeguroExternoVacio = new FmatfTSeguroExterno();
			fmatfTSeguroExternoVacio.setFmatfCatBrokerSeguroExterno(new FmatfCatBrokerSeguroExterno(broker));
			fmatfTSeguroExternoVacio.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatfTSeguroExternoVacio.setCatUsuarios(new CatUsuarios(idUsuario));
			fmatfTSeguroExternoVacio.setFecha(new Date());
			guardar(fmatfTSeguroExternoVacio);

		}
		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaActualizaPolizaAutoService#guardarSeguroExternoOrigen(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public void guardarSeguroExternoOrigen(Long idProsOper, Long origen, Long idUsuario) throws FinanMadridException {
		FmatfTSeguroExterno fmatfTSeguroExterno= (FmatfTSeguroExterno) findUniqueByProperties(FmatfTSeguroExterno.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		
		if(fmatfTSeguroExterno!=null){
			fmatfTSeguroExterno.setFmatfCatOrigenSeguroExterno(new FmatfCatOrigenSeguroExterno(origen));
			fmatfTSeguroExterno.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatfTSeguroExterno.setCatUsuarios(new CatUsuarios(idUsuario));
			fmatfTSeguroExterno.setFecha(new Date());
			guardar(fmatfTSeguroExterno);

		}else{
			FmatfTSeguroExterno fmatfTSeguroExternoVacio = new FmatfTSeguroExterno();
			fmatfTSeguroExternoVacio.setFmatfCatOrigenSeguroExterno(new FmatfCatOrigenSeguroExterno(origen));
			fmatfTSeguroExternoVacio.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatfTSeguroExternoVacio.setCatUsuarios(new CatUsuarios(idUsuario));
			fmatfTSeguroExternoVacio.setFecha(new Date());
			guardar(fmatfTSeguroExternoVacio);
		}
		
	}
	
	
	@Override
	public void guardarPolizaAuto(Long idProsOper, String fechaPolizaAuto) throws FinanMadridException {
		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		operaciones.setFechaVencimientoPoliza(Parser.mkDate(fechaPolizaAuto));
		guardar(operaciones);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaActualizaPolizaAutoService#guardarPoliza(java.lang.Long, java.lang.String)
	 */
	@Override
	public void guardarPoliza(Long idProsOper, String poliza) throws FinanMadridException {
		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		operaciones.setPoliza(poliza);
		guardar(operaciones);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ConsultaActualizaPolizaAutoService#guardarPoliza(java.lang.Long, java.lang.String)
	 */
	@Override
	public void guardarPrimas(Long idProsOper,Double derecho, Double prima, Double iva) throws FinanMadridException {
		SqlFilter filter = new CotizacionSegurosSqlFilter(idProsOper, 1L);
		filter.setUniqueOperation(UniqueOperation.single());
		FmatfTCotizacionSeguro fmatfTCotizacionSeguro = (FmatfTCotizacionSeguro) filterService.getUniqueResultBySqlFilter(filter);
		
		
		if (fmatfTCotizacionSeguro != null){
			fmatfTCotizacionSeguro.setPrimaNeta(prima);
			fmatfTCotizacionSeguro.setDerechoPoliza(derecho);
			fmatfTCotizacionSeguro.setIva(iva);
			guardar(fmatfTCotizacionSeguro);
		}else{
			
		}
	}
	public FmatfTCotizacionSeguro obtenerUltimaCotizacionSeguro(Long idProsOper, Long idTipoPoliza) throws FinanMadridException {
		try {
			
			SqlFilter filter = new CotizacionSegurosSqlFilter(idProsOper, idTipoPoliza);
			filter.setUniqueOperation(UniqueOperation.single());
			FmatfTCotizacionSeguro cotizacoinSeguros = (FmatfTCotizacionSeguro) filterService.getUniqueResultBySqlFilter(filter);
			return cotizacoinSeguros;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerSeguroContado.");
		}
	}
	
	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}



}
