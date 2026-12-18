package finanmadrid.dominio.apertura.cotizador;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.apertura.ConsultaComplementoMurguiaSqlFilter;
import finanmadrid.persistencia.filters.consultas.DatosProspectoDomicilioSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBroker;
import finanmadrid.persistencia.pojo.FmatFTCatUsosBroker;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlComplementoMurguia;
import finanmadrid.persistencia.pojo.SqlDatosOperacionDomicilio;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;
import finanmadrid.persistencia.pojo.seguros.FmatfTcatTipoTrazaSeguros;
import finanmadrid.persistencia.pojo.seguros.FmatfTtrazaServiciosSeguros;
import finanmadrid.persistencia.servicios.FilterService;

public class MultiCotizadorMurguiaManejador extends SiafaManejador implements MultiCotizadorMurguiaService{
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerComplementoDatosGenerales(java.lang.Long)
	 */
	public SqlComplementoMurguia obtenerComplementoDatosGenerales(Long idProsOper)throws FinanMadridException{
		try {
			ConsultaComplementoMurguiaSqlFilter filter = new ConsultaComplementoMurguiaSqlFilter(idProsOper);

			filter.setUniqueOperation(UniqueOperation.single());
			SqlComplementoMurguia reg =(SqlComplementoMurguia) filterService.getUniqueResultBySqlFilter(filter);
			
//			List<SqlComplementoMurguia> lista = (List<SqlComplementoMurguia>) filterService.findBySqlFilter(filter);
//			return lista;
			return reg;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerComplementoDatosGenerales.");
		}
	}
	
	public String obtenerMetodoWSMurguiaProd() throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.METODO_WS_MURGUIA);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerUsuarioAutenticacionMurguia.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerUsuarioAutenticacionMurguia()
	 */
	public String obtenerUsuarioAutenticacionMurguia()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.USUARIO_WS_MURGUIA);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerUsuarioAutenticacionMurguia.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerClaveMurguia()
	 */
	public String obtenerClaveMurguia()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.CLAVE_WS_MURGUIA);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerClaveMurguia.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerClaveAutomovilMurguia(java.lang.Long)
	 */
	public String obtenerClaveAutomovilMurguia(Long idProsOper)throws FinanMadridException{
		try {
			return "";
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerClaveAutomovilMurguia.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerCpMurguia(java.lang.Long)
	 */
	public String obtenerCpMurguia(Long idProsOper)throws FinanMadridException{
		try {
			VwProspectosDomicilio vwProspectosDomicilio = (VwProspectosDomicilio) findUniqueByProperties(VwProspectosDomicilio.class, "id.prospectoOperaciones.idProsOper = ? ", idProsOper);
			Domicilios domicilios = (Domicilios) findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", vwProspectosDomicilio.getId().getDomicilios().getIdDomicilio());
			return domicilios.getCp();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerCpMurguia.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerDanioMaterial()
	 */
	public String obtenerDanioMaterial()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.DANO_MATERIAL_MURGUIA);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDanioMaterial.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerRoboTotal()
	 */
	public String obtenerRoboTotal()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.ROBO_TOTAL_MURGUIA);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerRoboTotal.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerFormaPago()
	 */
	public String obtenerFormaPago()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.FORMA_PAGO_MURGUIA);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerFormaPago.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerPlazoPago()
	 */
	public String obtenerPlazoPago()throws FinanMadridException{
		try {
			return "";
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerPlazoPago.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerTipoSumaAsegurada()
	 */
	public String obtenerTipoSumaAsegurada()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.TIPO_SUMA_ASEGURADA_MURGUIA);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerTipoSumaAsegurada.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerValorFactura(java.lang.Long)
	 */
	public Double obtenerValorFactura(Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			return cotizaciones.getValorVehiculo();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerValorFactura.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorMurguiaService#obtenerTelefonoTitularCasaOficina(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List<Telefonos> obtenerTelefonoTitularCasaOficina(Long idProsOper)throws FinanMadridException{
		try {
			List<Telefonos> telefonoList = new ArrayList<Telefonos>();
			List<Prospecto> prospectoList = (List<Prospecto>)findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol in (1) and id.catAccesorios.tipoAccesorio = 2 and statusActivo = 'S' ", idProsOper);
			for (Prospecto element : prospectoList) {
				telefonoList.add((Telefonos) findById(element.getId().getIdAccesorio(), Telefonos.class));
			}
			return telefonoList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerTelefonoTitularCasaOficina.");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerEquipoEspecial(java.lang.Long)
	 */
	public String obtenerEquipoEspecial(Long idProsOper)throws FinanMadridException{
		try {
			VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ", idProsOper);
			return vwProsAccesoriosFinanciados.getLocalizador().toString();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerEquipoEspecial.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdTipoUnidad(java.lang.Long)
	 */
	public Long obtenerIdTipoUnidad(Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Vehiculos vehiculos = (Vehiculos) findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
			FmatFTCatUsosBroker fmatFTCatUsosBroker = (FmatFTCatUsosBroker) findUniqueByProperties(FmatFTCatUsosBroker.class, "id.idUso = ? ", vehiculos.getCveUsoVehiculo());
			return fmatFTCatUsosBroker.getId().getIdTipoUnidad();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdTipoUnidad.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdDescripcionVehiculo(java.lang.Long)
	 */
	public String obtenerIdDescripcionVehiculo(Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Vehiculos vehiculos = (Vehiculos) findUniqueByProperties(Vehiculos.class, "idProsOper = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
			FmatFTCatModeloBroker fmatFTCatModeloBroker= (FmatFTCatModeloBroker)findUniqueByProperties(FmatFTCatModeloBroker.class, "id.catModelos.id.cveModelo = ?  and id.catModelos.id.catMarcas.cveMarca = ?  and id.catModelos.id.catTiposRamo.cveRamo = ? and id.catModelos.id.anio = ?    ", 
					vehiculos.getCatModelos().getId().getCveModelo(), vehiculos.getCatModelos().getId().getCatMarcas().getCveMarca(),vehiculos.getCatModelos().getId().getCatTiposRamo().getCveRamo(),vehiculos.getCatModelos().getId().getAnio() );
			return fmatFTCatModeloBroker.getIdDescripcion();
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdDescripcionVehiculo.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdUso(java.lang.Long)
	 */
	public Long obtenerIdUso(Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Vehiculos vehiculos = (Vehiculos) findUniqueByProperties(Vehiculos.class, "idProsOper = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
			return vehiculos.getCveUsoVehiculo();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdUso.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerAnioVehiculo(java.lang.Long)
	 */
	public Long obtenerAnioVehiculo(Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Vehiculos vehiculos = (Vehiculos) findUniqueByProperties(Vehiculos.class, "idProsOper = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
			return vehiculos.getCatModelos().getId().getAnio();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerAnioVehiculo.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerCotizacion(java.lang.Long)
	 */
	public Cotizaciones obtenerCotizacion(Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			return cotizaciones;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerCotizacion.");
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<SqlDatosOperacionDomicilio> obtenerDatosProspectoDomicilio(Long idProsOper)throws FinanMadridException{
		try {
			DatosProspectoDomicilioSqlFilter filter = new DatosProspectoDomicilioSqlFilter(idProsOper);
			List<SqlDatosOperacionDomicilio> listaDomicilios = (List<SqlDatosOperacionDomicilio>) filterService.findBySqlFilter(filter);
			return listaDomicilios;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosDomicilio.");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerPoliza(java.lang.Long)
	 */
	public String obtenerPoliza(Long idProsOper)throws FinanMadridException{
		try {
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			return operaciones.getPoliza();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerPoliza.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerDatosVehiculo(java.lang.Long)
	 */
	public Vehiculos obtenerDatosVehiculo(Long idProsOper) throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion)findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Vehiculos vehiculos = (Vehiculos)findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
			return vehiculos;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosVehiculo.");
		}	
	}
	
	public void guardarTrazaSeguros(Long idProsOper,String cadenaEntrada,String cadenaSalida,String cadenaSalidaComplemento, Long idTipoTraza, Long idUsuario, Long idTipoBroker) throws FinanMadridException{
		try {
			@SuppressWarnings("unchecked")
			List<FmatfTtrazaServiciosSeguros> fmatfTtrazaServiciosSegurosList = (List<FmatfTtrazaServiciosSeguros>) findByProperties(FmatfTtrazaServiciosSeguros.class, "prospectoOperaciones.idProsOper = ? and fmatfTcatTipoTrazaSeguros.idTipoTraza = ? and fmatfTCatTipoBroker.idTipoBroker = ? ",idProsOper,idTipoTraza,idTipoBroker);
			if(!fmatfTtrazaServiciosSegurosList.isEmpty()) {
				for (FmatfTtrazaServiciosSeguros element : fmatfTtrazaServiciosSegurosList) {
					element.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					element.setCadenaEntrada(cadenaEntrada);
					element.setCadenaSalida(cadenaSalida);
					element.setCadenaSalidaComplemento(cadenaSalidaComplemento);
					element.setCatUsuarios(new CatUsuarios(idUsuario));
					element.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(idTipoBroker));
					element.setFmatfTcatTipoTrazaSeguros(new FmatfTcatTipoTrazaSeguros(idTipoTraza));
					element.setFecha(new Date());
					guardar(element);
				}
				
			}else {
				
				FmatfTtrazaServiciosSeguros fmatfTtrazaServiciosSeguros = new FmatfTtrazaServiciosSeguros();
				fmatfTtrazaServiciosSeguros.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatfTtrazaServiciosSeguros.setCadenaEntrada(cadenaEntrada);
				fmatfTtrazaServiciosSeguros.setCadenaSalida(cadenaSalida);
				fmatfTtrazaServiciosSeguros.setCadenaSalidaComplemento(cadenaSalidaComplemento);
				fmatfTtrazaServiciosSeguros.setCatUsuarios(new CatUsuarios(idUsuario));
				fmatfTtrazaServiciosSeguros.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(idTipoBroker));
				fmatfTtrazaServiciosSeguros.setFmatfTcatTipoTrazaSeguros(new FmatfTcatTipoTrazaSeguros(idTipoTraza));
				fmatfTtrazaServiciosSeguros.setFecha(new Date());
				guardar(fmatfTtrazaServiciosSeguros);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarTrazaSeguros.");
		}	
	}
	
	

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
