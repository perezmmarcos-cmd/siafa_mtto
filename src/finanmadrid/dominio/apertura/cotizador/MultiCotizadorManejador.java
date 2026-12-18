package finanmadrid.dominio.apertura.cotizador;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.consultas.DatosProspectoDomicilioSqlFilter;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBroker;
import finanmadrid.persistencia.pojo.FmatFTCatUsosBroker;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlDatosOperacionDomicilio;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;
import finanmadrid.persistencia.servicios.FilterService;

public class MultiCotizadorManejador extends SiafaManejador implements MultiCotizadorService{
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerTelefonoTitularCasaOficina(java.lang.Long)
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
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerUsuarioAutenticacion()
	 */
	public String obtenerUsuarioAutenticacion()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.USUARIO_WS_LORANT);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerUsuarioAutenticacion.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerPasswordAutenticacion()
	 */
	public String obtenerPasswordAutenticacion()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PASSWORD_WS_LORANT);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerPasswordAutenticacion.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerTipoPaquete()
	 */
	public String obtenerTipoPaquete()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.TIPO_PAQUETE_LORANT);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerTipoPaquete.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdNuevas()
	 */
	public String obtenerIdNuevas()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.ID_NUEVAS);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdNuevas.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdOperacion()
	 */
	public String obtenerIdOperacion()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.ID_OPERACION);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdOperacion.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdEmpleado()
	 */
	public String obtenerIdEmpleado()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.ID_EMPLEADO);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdEmpleado.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdFormaPago()
	 */
	public String obtenerIdFormaPago(Long plazo)throws FinanMadridException{
		try {
			CatParametros catParametros= null;
			if(plazo < 13)
				catParametros= (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.ID_FORMA_PAGO);
			else
				catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.ID_FORMA_PAGO_MULTI);
			
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdFormaPago.");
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
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerAccesorios(java.lang.Long)
	 */
	public String obtenerAccesorios(Long idProsOper)throws FinanMadridException{
		try {
			VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ", idProsOper);
			return vwProsAccesoriosFinanciados.getAccesorios().toString();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerAccesorios.");
		}
	}
	
	/*
	 * 
	 */
	public String obtenerIdClienteNuevo()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.ID_CLIENTE_NUEVO);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdClienteNuevo.");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdClienteSemiNuevo()
	 */
	public String obtenerIdClienteSemiNuevo()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.ID_CLIENTE_SEMINUEVO);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdClienteSemiNuevo.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerPrimaTotal()
	 */
	public String obtenerPrimaTotal()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PRIMA_TOTAL);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerPrimaTotal.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerNumeroAgencia()
	 */
	public String obtenerNumeroAgencia()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.NUMERO_AGENCIA);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerNumeroAgencia.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdAseguradora()
	 */
	public String obtenerIdAseguradora()throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.ID_ASEGURADORA);
			return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdAseguradora.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdPlazoFinanciado(java.lang.Long)
	 */
	public Long obtenerIdPlazoFinanciado(Long idProsOper)throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.ID_PLAZO_FINANCIADO);
			return new Long(catParametros.getValor());
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdPlazoFinanciado.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerSaldoInsolutoSinSeguros(java.lang.Long, java.lang.Double)
	 */
	public Double obtenerSaldoInsolutoSinSeguros(Long idProsOper, Double importeFinanciado)throws FinanMadridException{
		try {
			Double totalFinanciar = 0.0;
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4) and statusActivo = 'S' ", idProsOper);
			if(prospecto!=null){
				totalFinanciar = importeFinanciado;
			}
			return totalFinanciar;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerSaldoInsolutoSinSeguros.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerDomicilio(java.lang.Long)
	 */
	public Long obtenerIdEstado(Long idProsOper)throws FinanMadridException{
		try {
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S' ", idProsOper);
			Domicilios domicilios = (Domicilios) findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", prospecto.getId().getIdAccesorio());
			return domicilios.getCatEstados().getCveEstadoLorant();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdEstado.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdEstadoLorantExt(java.lang.Long)
	 */
	public Long obtenerIdEstadoLorantExt(Long idEstado)throws FinanMadridException{
		try {
			CatEstados estado = (CatEstados)findUniqueByProperties(CatEstados.class, "cveEstado=?", idEstado);
			
			return estado.getCveEstadoLorant();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdEstado.");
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
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerValorVehiculo(java.lang.Long)
	 */
	public Double obtenerValorVehiculo(Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			return cotizaciones.getValorVehiculo();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerValorVehiculo.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdTipoIva(java.lang.String)
	 */
	public Integer obtenerIdTipoIva(String cveIva)throws FinanMadridException{
		try {
			Long ivaCotizaString = new Long(cveIva);
			
			if(new Long(3L).equals(ivaCotizaString) ||
					new Long(1L).equals(ivaCotizaString) || 
						new Long(5L).equals(ivaCotizaString)){
				return AperturaConstantes.IVA_NORMAL;
				
			}else if(new Long(2L).equals(ivaCotizaString) ||
					new Long(4L).equals(ivaCotizaString)){
				return AperturaConstantes.IVA_FRONTERA;
				
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdTipoIva.");
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerIdCliente(java.lang.Long)
	 */
	public Long obtenerIdCliente(Long idProsOper)throws FinanMadridException{
		try {
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S' ", idProsOper);
			return prospecto.getId().getIdPersona();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdCliente.");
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
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerCp(java.lang.Long)
	 */
	public String obtenerCp(Long idProsOper)throws FinanMadridException{
		try {
			VwProspectosDomicilio vwProspectosDomicilio = (VwProspectosDomicilio) findUniqueByProperties(VwProspectosDomicilio.class, "id.prospectoOperaciones.idProsOper = ? ", idProsOper);
			Domicilios domicilios = (Domicilios) findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", vwProspectosDomicilio.getId().getDomicilios().getIdDomicilio());
			return domicilios.getCp();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerCp.");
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
	 * @see finanmadrid.dominio.apertura.cotizador.MultiCotizadorService#obtenerTipoEmision(java.lang.Long)
	 */
	public Long obtenerTipoEmision(Long idProsOper)throws FinanMadridException{
		try {
			Long tipoEmision = 0L;
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4) and statusActivo = 'S' ", idProsOper);
			if(prospecto != null){
				
				Prospecto prospectoAll = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4) and statusActivo = 'S' ", idProsOper);
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "id.prospectoOperaciones.idProsOper = ? ", prospectoAll.getId().getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				ResidenciaMovtosCotizacion residenciaMovtosCotizacion = (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ?  and id.catOpcionesAccesorios.idOpcionAccesorio = 3 ", cotizaciones.getIdCotizacion());
				
				if(residenciaMovtosCotizacion!= null){
					//fisica(auto)
					tipoEmision = 3L;
				}else{
					
					tipoEmision = 0L;
				}
				
			}else{
				//moral(auto)
				tipoEmision = 3L;
			}

			return tipoEmision;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerTipoEmision.");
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
	

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
