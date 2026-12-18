package finanmadrid.dominio.apertura.cotizador;

import java.util.Date;
import java.util.List;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTCatTipoOrganizacion;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.servicios.FilterService;

public class EmisionCotizadorManejador extends SiafaManejador implements EmisionCotizadorService{
	private FilterService filterService;
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerIdCotizacion(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public Long obtenerIdCotizacion(Long idProsOper)throws FinanMadridException{
		try {
		Long idCotizacionAuto = 0L;
		Long idCotizacionVida = 0L;
			List<Prospecto> listProspecto = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 8 and id.catAccesorios.tipoAccesorio in(25,26) and statusActivo = 'S'   ", idProsOper);
			for (Prospecto element : listProspecto) {
				FmatfTCotizacionSeguro fmatfTCotizacionSeguro = (FmatfTCotizacionSeguro) findUniqueByProperties(FmatfTCotizacionSeguro.class, "idCotizacionSeguro = ? ", element.getId().getIdAccesorio());
					if(TipoSeguro.AUTO.getId().equals(fmatfTCotizacionSeguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())){
						idCotizacionAuto = fmatfTCotizacionSeguro.getIdCotizacionBroker();
					}else if(TipoSeguro.VIDA.getId().equals(fmatfTCotizacionSeguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())){
						idCotizacionVida = fmatfTCotizacionSeguro.getIdCotizacionBroker();
					}
			}
			if(!new Long(0l).equals(idCotizacionAuto)){
				return idCotizacionAuto;
			}else if(!new Long(0l).equals(idCotizacionVida)){
				return idCotizacionVida;
			}else{
				return 0L;
			}
//			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
//			return vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerIdCotizacion.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerFechaVigenciaPoliza(java.lang.Long)
	 */
	public Date obtenerFechaVigenciaPoliza(Long idProsOper, String fecFirma)throws FinanMadridException{
		try {
			Date fecha = null;
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			
			fecha = Parser.obtenerFechaSumandoMes(Parser.mkDate(fecFirma), vwProsVehiculoCotizacion.getCotizaciones().getPlazo());
			return fecha;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerFechaVigenciaPoliza.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerVehiculo(java.lang.Long)
	 */
	public Vehiculos obtenerVehiculo(Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Vehiculos vehiculos = (Vehiculos) findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
			return vehiculos;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerVehiculo.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerDatosPersona(java.lang.Long)
	 */
	public VwClientesProspecto obtenerDatosPersona(Long idProsOper)throws FinanMadridException{
		try {
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
			return vwClientesProspecto;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosPersona.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerFechaNacimiento(java.lang.Long)
	 */
	public Date obtenerFechaNacimiento(Long idProsOper)throws FinanMadridException{
		try {
			
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S'  ", idProsOper);
			if(prospecto != null){
				  Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ? ", prospecto.getId().getIdPersona());
				  return fisicas.getFechaNacimiento();
			}
			
			Prospecto prospectoMoral = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' ", idProsOper);
			if(prospectoMoral != null){
				InfJuridica  infJuridica = (InfJuridica) findUniqueByProperties(InfJuridica.class, "idInfJuridica = ? ", prospectoMoral.getId().getIdAccesorio());
				return infJuridica.getFechaEscrituraPublica();
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosPersona.");
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerRfc(java.lang.Long)
	 */
	public String obtenerRfc(Long idProsOper)throws FinanMadridException{
		try {
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S'  ", idProsOper);
			if(prospecto != null){
				  Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ? ", prospecto.getId().getIdPersona());
				  return fisicas.getRfc();
			}
			Prospecto prospectoMoral = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (9) and statusActivo = 'S' ", idProsOper);
			if(prospectoMoral != null){
				Morales morales = (Morales) findUniqueByProperties(Morales.class, "idPersona = ? ", prospectoMoral.getId().getIdPersona());
				return morales.getRfc();
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerRfc.");
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerSexoCliente(java.lang.Long)
	 */
	public Long obtenerSexoCliente(Long idProsOper)throws FinanMadridException{
		try {
			Long sexo = 0L;
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S'  ", idProsOper);
			if(prospecto != null){
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
				if("M".equals(prospectosFisicos.getSexo())){
					  return sexo = 1L;
				}else if("F".equals(prospectosFisicos.getSexo())){
					  return sexo = 2L;
				}
			}
			Prospecto prospectoMoral = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' ", idProsOper);
			if(prospectoMoral != null){
				return sexo;
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerSexoCliente.");
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerEstadoCivil(java.lang.Long)
	 */
	public Long obtenerEstadoCivil(Long idProsOper)throws FinanMadridException{
		try {
			Long estadoCivil = 0L;
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S'  ", idProsOper);
			if(prospecto != null){
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
				if(new Long(1L).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
					  return estadoCivil = 1L;
				}else if(new Long(6L).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
					  return estadoCivil = 1L;
				}else if(new Long(2L).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
					  return estadoCivil = 2L;
				}else if(new Long(3L).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
					  return estadoCivil = 2L;
				}else if(new Long(4L).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
					  return estadoCivil = 3L;
				}else if(new Long(5L).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
					  return estadoCivil = 4L;
				}else if(new Long(7L).equals(prospectosFisicos.getCatEstadosCivil().getCveEdoCivil())){
					  return estadoCivil = 1L;
				}
			}else{
				  return estadoCivil;
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerEstadoCivil.");
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerGiro(java.lang.Long)
	 */
	public String obtenerGiro(Long idProsOper)throws FinanMadridException{
		try {
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", idProsOper);
			if(prospecto != null){
				Prospecto prospectoEmpleo = (Prospecto) findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' ", idProsOper);
				Empleos empleos = (Empleos) findUniqueByProperties(Empleos.class, "idEmpleo = ? ", prospectoEmpleo.getId().getIdAccesorio());
				return empleos.getCatActividades().getDescripcion();
			}

			Prospecto prospectoM = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (15) and statusActivo = 'S' ", idProsOper);
			if(prospectoM != null){
				InfEconomicaMoral infEconomicaMoral = (InfEconomicaMoral) findUniqueByProperties(InfEconomicaMoral.class, "idIem = ? ", prospectoM.getId().getIdAccesorio());
				CatClavesBanxico catClavesBanxico = (CatClavesBanxico) findUniqueByProperties(CatClavesBanxico.class, "cveClaveBanxico = ? ", infEconomicaMoral.getCatClavesBanxico().getCveClaveBanxico());
				return catClavesBanxico.getNombreBanxico();
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerGiro.");
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerActividadPrincipal(java.lang.Long)
	 */
	public String obtenerActividadPrincipal(Long idProsOper)throws FinanMadridException{
		try {
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", idProsOper);
			if(prospecto != null){
				Prospecto prospectoEmpleo = (Prospecto) findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' ", idProsOper);
				Empleos empleos = (Empleos) findUniqueByProperties(Empleos.class, "idEmpleo = ? ", prospectoEmpleo.getId().getIdAccesorio());
				return empleos.getNombre();
			}

			Prospecto prospectoM = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (15) and statusActivo = 'S' ", idProsOper);
			if(prospectoM != null){
				InfEconomicaMoral infEconomicaMoral = (InfEconomicaMoral) findUniqueByProperties(InfEconomicaMoral.class, "idIem = ? ", prospectoM.getId().getIdAccesorio());
				FmatfTCatTipoOrganizacion fmatfTCatTipoOrganizacion = (FmatfTCatTipoOrganizacion) findUniqueByProperties(FmatfTCatTipoOrganizacion.class, "idTipoOrganizacion = ? ", infEconomicaMoral.getFmatfTCatTipoOrganizacion().getIdTipoOrganizacion());
				return fmatfTCatTipoOrganizacion.getDescripcion();
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerActividadPrincipal.");
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerApoderadoLegal(java.lang.Long)
	 */
	public String obtenerApoderadoLegal(Long idProsOper)throws FinanMadridException{
		try {
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 9 and statusActivo = 'S' ", idProsOper);
			if(prospecto != null){
				InfJuridica infJuridica = (InfJuridica) findUniqueByProperties(InfJuridica.class, "idInfJuridica = ? ", prospecto.getId().getIdAccesorio());
				return infJuridica.getRepresentanteLegal();
			}else{
				return "";
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerApoderadoLegal.");
		}
	}
	
	
//	public List<SqlDatosOperacionDomicilio> obtenerDomicilio(Long idProsOper)throws FinanMadridException{
//		try {
//			return  (List<SqlDatosOperacionDomicilio>)consultaDetalleOperacionManejador.obtenerDatosDomicilio(idProsOper);
//		} catch (Exception e) {
//			throw new FinanMadridException(e, "error.general", "Error en obtenerDomicilio.");
//		}
//	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerTelefono(java.lang.Long)
	 */
//	public List<Telefonos> obtenerTelefono(Long idProsOper)throws FinanMadridException{
//		try {
//			return  (List<Telefonos>)consultaDetalleOperacionManejador.obtenerTelefonoTitularCasaOficina(idProsOper);
//		} catch (Exception e) {
//			throw new FinanMadridException(e, "error.general", "Error en obtenerTelefono.");
//		}
//	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerCoacreditado(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List<VwConsultaAvales> obtenerCoacreditado(Long idProsOper)throws FinanMadridException{
		try {
			List<VwConsultaAvales> listaCoacreditado = (List<VwConsultaAvales>) findByProperties(VwConsultaAvales.class
					, "id.idProsOper = ? and id.statusActivo = 'S' and  id.tipoPersona =  1 order by id.idPersona asc  ", idProsOper);
			return listaCoacreditado;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerCoacreditado.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.EmisionCotizadorService#obtenerTitular(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List<VwClientesProspecto> obtenerTitular(Long idProsOper)throws FinanMadridException{
		try {
			List<VwClientesProspecto> listaTitular = (List<VwClientesProspecto>) findByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
			return listaTitular;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerCoacreditado.");
		}
	}
	
	
	public void setConsultaDetalleOperacionManejador(
			ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}	
	
}
