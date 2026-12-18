package finanmadrid.dominio.solicitud;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.criterion.Order;

import finanmadrid.beans.solicitud.DatosUnidadBean;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatOpcionesAccesorios;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwBitCotizaciones;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwProspectoProveedor;
import finanmadrid.persistencia.pojo.VwProspectoProveedorId;

/**
 * 
 * @author flagunas
 * 
 */
@SuppressWarnings("unchecked")
public class DatosUnidadManejador extends SiafaManejador implements DatosUnidadService {
	private static  Logger logger = LogManager.getLogger(DatosUnidadManejador.class);

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.datosUnidad.DatosUnidadService#consultaFinanciamientos(java.lang.Long)
	 */
	@Override
	public List<ResidenciaMovtosCotizacion> consultaFinanciamientos(Long idProsOper) throws FinanMadridException {
		logger.debug("Consultando financiamientos de la solicitud " + idProsOper + "...");
		try {
			List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = new ArrayList<ResidenciaMovtosCotizacion>();
			VwProsVehiculoCotizacion cotizacionesVehiculos = (VwProsVehiculoCotizacion) findById(idProsOper, VwProsVehiculoCotizacion.class);
			if (cotizacionesVehiculos != null && cotizacionesVehiculos.getCotizaciones() != null && cotizacionesVehiculos.getCotizaciones().getIdCotizacion() != null) {
				residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) findByProperty("id.cotizaciones.idCotizacion", cotizacionesVehiculos.getCotizaciones().getIdCotizacion(), ResidenciaMovtosCotizacion.class);
			}
			return residenciaMovtosCotizacionList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Consultando financiamientos");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.datosUnidad.DatosUnidadService#consultaInfVehiculo(java.lang.Long)
	 */
	@Override
	public Vehiculos consultaInfVehiculo(Long idProsOper) throws FinanMadridException {
		logger.debug("Consultando información del vehiculo de la solicitud " + idProsOper + "...");
		try {
			Vehiculos vehiculo = new Vehiculos();
			VwProsVehiculoCotizacion cotizaciones = (VwProsVehiculoCotizacion) findById(idProsOper, VwProsVehiculoCotizacion.class);
			if (cotizaciones != null) {
				vehiculo = cotizaciones.getVehiculos();
			}
			return vehiculo;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Consultando información del vehículo");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.datosUnidad.DatosUnidadService#totalFinanciado(java.lang.Long)
	 */
	@Override
	public Double totalFinanciado(Long idProsOper) throws FinanMadridException {
		logger.debug("Consultando total financiado de de la solicitud " + idProsOper + "...");
		try {
			VwMontoFinanciado montoFinanciado = (VwMontoFinanciado) findById(idProsOper, VwMontoFinanciado.class);
			double monto = 0.0;
			if (montoFinanciado != null) {
				monto = montoFinanciado.getMonto();
			}
			return monto;
		} catch (Exception e) {
			throw new FinanMadridException("error.general", "Consultando el total financiado");
		}

	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.datosUnidad.DatosUnidadService#consultaProveedor(java.lang.Long, finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados)
	 */
	@Override
	public VwProspectoProveedor consultaProveedor(Long idProsOper, AccesoriosFinanciados accesorioFinanciado) throws FinanMadridException {
		logger.debug("Consultando proveedor de la solicitud " + idProsOper + "...");
		try {
			CatOpcionesAccesorios accesorios = (CatOpcionesAccesorios) findById(accesorioFinanciado.getIdAcc(), CatOpcionesAccesorios.class);
			VwProspectoProveedorId proveedorID = new VwProspectoProveedorId();
			proveedorID.setCatOpcionesAccesorios(accesorios);
			ProspectoOperaciones prospectoOperacion = new ProspectoOperaciones();
			prospectoOperacion.setIdProsOper(idProsOper);
			proveedorID.setProspectoOperaciones(prospectoOperacion);
			return (VwProspectoProveedor) findById(proveedorID, VwProspectoProveedor.class);
		} catch (Exception e) {
			throw new FinanMadridException("msg.error.arg", "Consultando al proveedor");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.datosUnidad.DatosUnidadService#bitacoraCotizaciones(java.lang.Long)
	 */
	@Override
	public List<VwBitCotizaciones> bitacoraCotizaciones(Long idProsOper) throws FinanMadridException {
		logger.debug("Consultando bitacora cotizaciones...");
		try {
			return (List<VwBitCotizaciones>) findByProperty("id.prospectoOperaciones.idProsOper", idProsOper, VwBitCotizaciones.class, Order.desc("cotizaciones"));
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Consultando bitacora de cotizaciones");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.datosUnidad.DatosUnidadService#consultaPagosIrregulates(java.lang.Long)
	 */
	@Override
	public List<VariantesExtra> consultaPagosIrregulates(Long idProsOper) throws FinanMadridException {
		logger.debug("Consultando pagos irregulares...");
		try {
			List<VariantesExtra> pagosIrreg = new ArrayList<VariantesExtra>();
			List<VwProsVehiculoCotizacion> listaCotizaciones = (List<VwProsVehiculoCotizacion>) findByProperty("id.idProsOper", idProsOper, VwProsVehiculoCotizacion.class);
			if (!listaCotizaciones.isEmpty()) {
				Long idCotizacion = listaCotizaciones.get(0).getCotizaciones().getIdCotizacion();
				pagosIrreg = (List<VariantesExtra>) findByProperty("id.cotizaciones.idCotizacion", idCotizacion, VariantesExtra.class);
			}
			return pagosIrreg;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Consultando pagos extraordinarios");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.datosUnidad.DatosUnidadService#consultarDatosDeUnidad(finanmadrid.persistencia.pojo.ProspectoOperaciones)
	 */
	@Override
	public DatosUnidadBean consultarDatosDeUnidad(final ProspectoOperaciones prospectoOperaciones) throws FinanMadridException {
		logger.debug("Consultando datos de la unidad...");
		try {
			DatosUnidadBean datosUnidad = new DatosUnidadBean();
			datosUnidad.setFinanciamientos(consultaFinanciamientos(prospectoOperaciones.getIdProsOper()));
			datosUnidad.setCotizacion(datosUnidad.getFinanciamientos().get(0).getId().getCotizaciones());
			datosUnidad.setProveedor(consultaProveedor(prospectoOperaciones.getIdProsOper(), AccesoriosFinanciados.AUTO));
			datosUnidad.setVehiculo(consultaInfVehiculo(prospectoOperaciones.getIdProsOper()));
			datosUnidad.setTotalFinanciado(totalFinanciado(prospectoOperaciones.getIdProsOper()));
			List<VariantesExtra> pagosIrregulares = consultaPagosIrregulates(prospectoOperaciones.getIdProsOper());
			Double totalIrregular = 0.0;
			for (Object pagos : pagosIrregulares) {
				VariantesExtra extra = (VariantesExtra) pagos;
				totalIrregular = totalIrregular + extra.getImportePago();
			}
			datosUnidad.setPagosIrregulares(pagosIrregulares);
			datosUnidad.setNumPagosIrregulares(pagosIrregulares.size());
			datosUnidad.setTotalPagosIrregulares(totalIrregular);
			return datosUnidad;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException("error.general", "Consultando datos de la unidad");
		}
	}

}
