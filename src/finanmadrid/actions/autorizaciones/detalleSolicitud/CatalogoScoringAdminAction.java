package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.constantes.AutorizacionesConstantes.TipoScoring;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.CatalogoScoringAdminForm;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtCatTipoScoring;
import finanmadrid.persistencia.pojo.FmatFtControlScoring;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;
import finanmadrid.persistencia.servicios.FilterService;

public class CatalogoScoringAdminAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(CatalogoScoringAdminAction.class);
	protected FilterService filterService;
	private CreditoService creditoManejador;
	private ObservacionesService observacionesManejador;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		CatalogoScoringAdminForm forma =  (CatalogoScoringAdminForm) baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de CatalogoScoringAdminAction...");		
		
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", forma.getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CondicionesTarifa condicionesTarifa = 
				(CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
			List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) siafaManejador.findByProperties(RelTarifaVariante.class
					, "id.cveTarifa = ? and id.catVariantes.idVariante = 4  ",condicionesTarifa.getCatTarifas().getCveTarifa());
			if(!relTarifaVarianteList.isEmpty()){
				if("guardarTipoScoring".equals(forma.getOp())){
					  RegistroTiempos tiempo = new RegistroTiempos("TIPO_SCORING","GUARDAR");
					  tiempo.start();
					  creditoManejador.guardarTipoScoring(forma.getIdProsOper(),forma.getComboCatTipoScoring());
					  forma.setMensajeSalida("se realizo la actualizacion");
					  tiempo.imprimir();
				}
				
			}else{
				forma.setMensajeSalida("NO ES UNA SOLICITUD SUBPRIME");
			}
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		CatalogoScoringAdminForm forma =  (CatalogoScoringAdminForm) baseForm;
		
		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", forma.getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CondicionesTarifa condicionesTarifa = 
				(CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
			List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) siafaManejador.findByProperties(RelTarifaVariante.class
					, "id.cveTarifa = ? and id.catVariantes.idVariante = 4  ",condicionesTarifa.getCatTarifas().getCveTarifa());
			if(!relTarifaVarianteList.isEmpty()){
			
				FmatFtControlScoring fmatFtControlScoring = (FmatFtControlScoring) siafaManejador.findUniqueByProperties(FmatFtControlScoring.class, "prospectoOperaciones.idProsOper = ? ", forma.getIdProsOper());
				if(fmatFtControlScoring != null) {
					if(fmatFtControlScoring.getFmatFtCatTipoScoring().getDescripcion() != null) {
						forma.setTipoScooring(fmatFtControlScoring.getFmatFtCatTipoScoring().getDescripcion());
					}
				}else {
					forma.setTipoScooring(TipoScoring.SCORING_SUBPRIME_2022_11_01.getDescripcion());
				}
			
			}else {
				forma.setMensajeSalida("NO ES UNA SOLICITUD SUBPRIME");
			}
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		CatalogoScoringAdminForm forma =  (CatalogoScoringAdminForm) baseForm;
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", forma.getIdProsOper());
		forma.setNombreCompleto(vwClientesProspecto.getNombreCompletoN());
		forma.setTipoScoringList(catalogosService.getCatalogoComoClaveDescripcion(FmatFtCatTipoScoring.class, "idTipoScoring", "descripcion", Order.asc("descripcion")));
	}

	public void setObservacionesManejador(
			ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
