package finanmadrid.dominio.reportes.credito;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.Cobros;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatfTCatTipoPago;
import finanmadrid.persistencia.pojo.FmatfTSaldosAfavor;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;
import finanmadrid.persistencia.pojo.FmatfTestatusSaldos;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.servicios.FilterService;

public class SaldosAfavorManejador extends SiafaManejador implements SaldosAfavorService{
	private static Log log = LogFactory.getLog(SaldosAfavorManejador.class);
	@SuppressWarnings("unused")
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.credito.SaldosAfavorService#consultarBitacoraSaldos()
	 */
	@SuppressWarnings("unchecked")
	public List<FmatfTSaldosDevoluciones> consultarBitacoraSaldos()throws FinanMadridException{
	log.info("consultarBitacoraSaldos ");
		try {
			List<FmatfTSaldosDevoluciones> fmatfTSaldosDevolucionesLista =(List<FmatfTSaldosDevoluciones>)findByProperties(FmatfTSaldosDevoluciones.class , "fmatfTestatusSaldos.idEstatusSaldos = ?  ", SiafaConstantes.PENDIENTE);
			
			for (FmatfTSaldosDevoluciones element : fmatfTSaldosDevolucionesLista) {
				FmatfTSaldosAfavor fmatfTSaldosAfavor =(FmatfTSaldosAfavor)findUniqueByProperties(FmatfTSaldosAfavor.class , "operaciones.idOper = ?  ", element.getIdOper());
				element.setSaldoAfavor(fmatfTSaldosAfavor.getImporte());
			}
			
			return fmatfTSaldosDevolucionesLista; 
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	} 
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.credito.SaldosAfavorService#guardarFechaNotificacionEstatus(finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones)
	 */
	public void guardarFechaNotificacionEstatus(FmatfTSaldosDevoluciones fmatfTSaldosDevoluciones){
	log.info("guardarFechaNotificacionEstatus ");
		try {
			if(SiafaConstantes.PENDIENTE.equals(fmatfTSaldosDevoluciones.getFmatfTestatusSaldos().getIdEstatusSaldos())){
				fmatfTSaldosDevoluciones.setFmatfTestatusSaldos(new FmatfTestatusSaldos(SiafaConstantes.NOTIFICADO));
			}
			fmatfTSaldosDevoluciones.setFechaNotificacion(new Date());
			guardar(fmatfTSaldosDevoluciones);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.credito.SaldosAfavorService#guardarBitacoraSaldos(java.lang.Long, java.lang.Double, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	public FmatfTSaldosAfavor guardarBitacoraSaldos(Long idOper, Double monto, Long cveTipoCuenta,Long idDetCobro, Long idBanco, 
			Long idTipoPago,Date fechaCobro)throws FinanMadridException{
		log.info("guardarBitacoraSaldos ");
		try {
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			
			Long idBancoTitular = null;
			Long cveCuentaTitular = null;
			String cuentaTitular = null;
			
			if(cotizaciones.getCatBancos()!=null){
				if(cotizaciones.getCatBancos().getIdBanco() != null){
					idBancoTitular = cotizaciones.getCatBancos().getIdBanco();
				}	
			}
			if(cotizaciones.getNumCuenta() != null){
				cuentaTitular = cotizaciones.getNumCuenta();
			}
			if(cotizaciones.getCatTiposCuenta() != null){
				if(cotizaciones.getCatTiposCuenta().getCveTipoCuenta() != null){
					cveCuentaTitular = cotizaciones.getCatTiposCuenta().getCveTipoCuenta();
				}
			}
			
			FmatfTSaldosAfavor fmatfTSaldosAfavor = new FmatfTSaldosAfavor();
			FmatfTSaldosDevoluciones fmatfTSaldosDevoluciones = new FmatfTSaldosDevoluciones();
			if (monto > 0.0) {

				fmatfTSaldosAfavor.setImporte(monto);
				fmatfTSaldosAfavor.setOperaciones(new Operaciones(idOper));
				fmatfTSaldosAfavor.setDetCobros(new DetCobros(idDetCobro));
				fmatfTSaldosAfavor.getDetCobros().setCobros(new Cobros());
				fmatfTSaldosAfavor.getDetCobros().getCobros().setCatBancos(new CatBancos(idBanco));
				guardar(fmatfTSaldosAfavor);
				
				fmatfTSaldosDevoluciones.setOperaciones(new Operaciones(idOper));
				fmatfTSaldosDevoluciones.setFechaLiquidacion(new Date());
				fmatfTSaldosDevoluciones.setCatPeriodosContables(new CatPeriodosContables(catPeriodosContables.getIdPeriodo()));
				fmatfTSaldosDevoluciones.setFmatfTestatusSaldos(new FmatfTestatusSaldos(SiafaConstantes.PENDIENTE));
				fmatfTSaldosDevoluciones.setCatTipoPago(new FmatfTCatTipoPago(idTipoPago));
				fmatfTSaldosDevoluciones.setNombre(vwClientesProspecto.getNombre());
				fmatfTSaldosDevoluciones.setPaterno((vwClientesProspecto.getPaterno()==null)?"":vwClientesProspecto.getPaterno());
				fmatfTSaldosDevoluciones.setMaterno((vwClientesProspecto.getMaterno()==null)?"":vwClientesProspecto.getMaterno());
				fmatfTSaldosDevoluciones.setFechaPago(fechaCobro);
				
				if(idBancoTitular!=null){
					fmatfTSaldosDevoluciones.setCatBancos(new CatBancos(idBancoTitular));
				}
				if(cveCuentaTitular!=null){
					fmatfTSaldosDevoluciones.setCatTiposCuenta(new CatTiposCuenta(cveCuentaTitular));
				}
				fmatfTSaldosDevoluciones.setCuenta(cuentaTitular);
				fmatfTSaldosDevoluciones.setRfc(prospectoOperaciones.getRfc()); 
				guardar(fmatfTSaldosDevoluciones);
			}
			return fmatfTSaldosAfavor;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error guardarBitacoraSaldos");
		}
	} 
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.credito.SaldosAfavorService#guardarReversoDevoluciones(java.lang.Long)
	 */
	public FmatfTSaldosAfavor eliminarReversoDevoluciones(Long idOper)throws FinanMadridException{
		log.info("guardarReversoDevoluciones ");
		try {
			FmatfTSaldosAfavor fmatfTSaldosAfavor = (FmatfTSaldosAfavor) findUniqueByProperties(FmatfTSaldosAfavor.class, "operaciones.idOper = ? ", idOper);
			eliminar(fmatfTSaldosAfavor);
			FmatfTSaldosDevoluciones fmatfTSaldosDevoluciones = (FmatfTSaldosDevoluciones) findUniqueByProperties(FmatfTSaldosDevoluciones.class, "operaciones.idOper = ? ", idOper);
			eliminar(fmatfTSaldosDevoluciones);
			return fmatfTSaldosAfavor;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error guardarReversoDevoluciones");
		}
	} 
	
	public void setFilterService(FilterService filterservice) {
		this.filterService = filterservice;
	}
	
}
