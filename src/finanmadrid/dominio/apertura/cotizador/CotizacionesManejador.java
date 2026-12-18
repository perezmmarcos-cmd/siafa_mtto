package finanmadrid.dominio.apertura.cotizador;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.consulta.ConsultaTasaActualBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.consultas.ConsultaTasaActualSqlFilter;
import finanmadrid.persistencia.pojo.CatIva;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author jeanvega
 *
 */
public class CotizacionesManejador extends SiafaManejador implements CotizacionesService {
	private static final Log log = LogFactory.getLog(CotizacionesManejador.class);
	
	private FilterService filterService;
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.CotizacionesService#isFacturado(java.lang.Long)
	 */
	@Override
	public Boolean isFacturado(final Long idProsOper) throws FinanMadridException {
		log.debug("Se esta verificando si la solicitud "+idProsOper+" se va a facturar...");
		try {
			Boolean is = null;
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? ", idProsOper, TipoAccesorio.FACTURA.getIdLong() , SiafaConstantes.ACTIVO );
			if (prospecto != null){
				is =  (prospecto.getId().getIdAccesorio() == 1);
			}
			return is;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","Al verificar si la solicitud "+idProsOper+" será facturada");
		}
		
	}
	@Override
	public  Boolean isFacturado(Long idProsOper, Long idPersona, TipoPersona tipoPersona) throws FinanMadridException{
		log.debug("Se esta verificando si la solicitud "+idProsOper+" se va a facturar...");
		try {
			Boolean is = null;
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.idPersona = ? and id.catPersonas.tipoPersona = ? "
					+ " and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? ", idProsOper, idPersona,tipoPersona.getId() ,  TipoAccesorio.FACTURA.getIdLong() , SiafaConstantes.ACTIVO );
			if (prospecto != null){
				is =  (prospecto.getId().getIdAccesorio() == 1);
			}
			return is;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","Al verificar si la solicitud "+idProsOper+" será facturada");
		}
		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.CotizacionesService#obtenerCorreoFactura(java.lang.Long)
	 */
	@Override
	public String obtenerCorreoFactura(final Long idProsOper) throws FinanMadridException {
		log.debug("Cosultando correo factura de la solicitud "+idProsOper+"...");
		try {
			String correo= null;
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findById(idProsOper, VwClientesProspecto.class);
			if (TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
				Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? and id.catPersonas.tipoPersona= ? and id.idPersona= ? and id.catRoles.idRol = ?", idProsOper, TipoAccesorio.PROSPECTO_FISICO.getIdLong() , SiafaConstantes.ACTIVO, TipoPersona.FISICA.getId(), vwClientesProspecto.getIdPersona(), Rol.TITULAR.getIdLong() );
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findById(prospecto.getId().getIdAccesorio() , ProspectosFisicos.class);
				correo = prospectosFisicos.getCorreo();
			}
			if (TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? and id.catPersonas.tipoPersona= ? and id.idPersona= ? and id.catRoles.idRol = ?", idProsOper, TipoAccesorio.PROSPECTOS_MORALES.getIdLong() , SiafaConstantes.ACTIVO, TipoPersona.MORAL.getId(), vwClientesProspecto.getIdPersona(), Rol.TITULAR.getIdLong() );
				ProspectosMorales prospectosMorales = (ProspectosMorales) findById(prospecto.getId().getIdAccesorio() , ProspectosMorales.class);
				correo = prospectosMorales.getCorreo();
			}
			
			return correo;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","Cosultando correo factura de la solicitud");
		}
		
	}
	
	/**
	 * Verifica si el titular tiene correo electronico
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param tipoPersona
	 * @return
	 */
	public  boolean tieneCorreo(Long idProsOper, Long idPersona, TipoPersona tipoPersona){
		boolean ban = false;
		try {
			if (TipoPersona.FISICA.equals(tipoPersona)){
				Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, 
						" id.prospectoOperaciones.idProsOper = ? and id.idPersona = ? and id.catPersonas.tipoPersona = ?  and id.catAccesorios.tipoAccesorio = ? and id.catRoles=? and statusActivo = ? ", 
						idProsOper, idPersona,tipoPersona.getId() ,  TipoAccesorio.PROSPECTO_FISICO.getIdLong() , new CatRoles(Rol.TITULAR.getIdLong()),SiafaConstantes.ACTIVO );
				
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findById(prospecto.getId().getIdAccesorio() , ProspectosFisicos.class);
				
				ban = (!Str.esVacio(prospectosFisicos.getCorreo()));
			} 
			if (TipoPersona.MORAL.equals(tipoPersona)){
				Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, 
						" id.prospectoOperaciones.idProsOper = ? and id.idPersona= ? and id.catPersonas.tipoPersona= ? and id.catAccesorios.tipoAccesorio = ? and id.catRoles.idRol = ? and statusActivo = ?   ", 
						                          idProsOper,           idPersona,   TipoPersona.MORAL.getId(),           TipoAccesorio.PROSPECTOS_MORALES.getIdLong() , Rol.TITULAR.getIdLong(),SiafaConstantes.ACTIVO );
				
				ProspectosMorales prospectosMorales = (ProspectosMorales) findById(prospecto.getId().getIdAccesorio() , ProspectosMorales.class);
				ban = (!Str.esVacio(prospectosMorales.getCorreo()));
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ban;	
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.CotizacionesService#guardarCorreoFactura(java.lang.Long, java.lang.String)
	 */
	@Override
	public void guardarCorreoFactura(final Long idProsOper, final String correo) throws FinanMadridException {
		log.debug("Guardando el correo de la solicitud "+idProsOper+"...");
		try {
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findById(idProsOper, VwClientesProspecto.class);
			if (TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
				Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? and id.catPersonas.tipoPersona= ? and id.idPersona= ? and id.catRoles.idRol = ?", idProsOper, TipoAccesorio.PROSPECTO_FISICO.getIdLong() , SiafaConstantes.ACTIVO, TipoPersona.FISICA.getId(), vwClientesProspecto.getIdPersona(), Rol.TITULAR.getIdLong() );
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findById(prospecto.getId().getIdAccesorio() , ProspectosFisicos.class);
				prospectosFisicos.setCorreo(correo);
			}
			if (TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? and id.catPersonas.tipoPersona= ? and id.idPersona= ? and id.catRoles.idRol = ?", idProsOper, TipoAccesorio.PROSPECTOS_MORALES.getIdLong() , SiafaConstantes.ACTIVO, TipoPersona.MORAL.getId(), vwClientesProspecto.getIdPersona(), Rol.TITULAR.getIdLong() );
				ProspectosMorales prospectosMorales = (ProspectosMorales) findById(prospecto.getId().getIdAccesorio() , ProspectosMorales.class);
				prospectosMorales.setCorreo(correo);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","Guardando el correo de la factura");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.CotizacionesService#consultaCotizacion(java.lang.Long)
	 */
	@Override
	public Cotizaciones consultaCotizacion(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando cotización de la solicitud " + idProsOper + "...");
		try {
			
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ?", idProsOper, TipoAccesorio.COTIZACION.getIdLong(),SiafaConstantes.ACTIVO);
			return (Cotizaciones) findById(prospecto.getId().getIdAccesorio(), Cotizaciones.class);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Consultando la cotización");
		}
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.cotizador.CotizacionesService#consultaTasaActual(java.lang.Long)
	 */
	@Override
	public Double consultaTasaBaseInteres(final Long idOper) throws FinanMadridException {
		log.debug("Consultando tasa base de interes de la operacion " + idOper + "...");
		try {
			
			SqlFilter sqlFilter = new ConsultaTasaActualSqlFilter(idOper); 
			sqlFilter.setUniqueOperation(UniqueOperation.singleProjection());
			ConsultaTasaActualBean consultaTasaActualBean = (ConsultaTasaActualBean) filterService.getUniqueResultBySqlFilter(sqlFilter);
			return consultaTasaActualBean.getTasaActual();
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "msg.error.arg", "Al consultar tasa base de interes de la operacion " + idOper);
		}
	}

	
	public Boolean comparaIva(Long idProsOper, Long cveIVAPantalla) throws FinanMadridException {
		
		try {
			Boolean compara = true;	
			VwProsVehiculoCotizacion vwCot = (VwProsVehiculoCotizacion) findById (idProsOper,VwProsVehiculoCotizacion.class);
			if(vwCot != null && vwCot.getCotizaciones() != null) {

				Double ivaCotizacion = vwCot.getCotizaciones().getCatIva().getValor();
				
				CatIva ivaCaturadoCat = (CatIva) findById(cveIVAPantalla, CatIva.class);
				Double ivaCaturado = ivaCaturadoCat.getValor();
				
				compara = (ivaCotizacion.equals(ivaCaturado));
			}
			return compara;	
		} catch (Exception e) {
			throw new FinanMadridException(e, "msg.error.arg", "Al validar IVA capturado " + idProsOper);
		}
		 
		
	}
	
	
	@SuppressWarnings("unchecked")
	public void eliminarSeguroDanosCotizado(final Long idProsOper) throws FinanMadridException {
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class,"idProsOper = ? ",idProsOper);
			List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacion = (List<ResidenciaMovtosCotizacion>) findByProperties(ResidenciaMovtosCotizacion.class,"id.cotizaciones.idCotizacion = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			for (ResidenciaMovtosCotizacion element : residenciaMovtosCotizacion) {
				if(AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().equals(element.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio())){
					element.setMonto(0.00);
					guardar(element);
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al borrar seguro de daños cotizado");
		}
		
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
