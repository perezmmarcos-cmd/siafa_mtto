package finanmadrid.actions.autorizaciones;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.autorizaciones.detalleSolicitud.SolicitantesAction;
import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.autorizaciones.administracionSolicitudes.AdministracionSolicitudesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.AutorizacionSolicitudesAsignadasForm;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.operadores.OperadoresConAtribucionesActivosHqlFilter;
import finanmadrid.persistencia.filters.solicitud.SolicitudesAsignadasSqlFilter;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;
/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class AutorizacionSolicitudesAsignadasAction extends AutorizacionBaseAction {
	private static final Log log = LogFactory.getLog(AutorizacionSolicitudesAsignadasAction.class);	
	private static final String FORWARD_AUTORIZACION_SOLICITUDES = "autorizacionSolicitudesAsignadas";

	private AdministracionSolicitudesService administracionSolicitudesManejador;

	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		AutorizacionSolicitudesAsignadasForm autorizacionSolicitudesAsignadasForm = (AutorizacionSolicitudesAsignadasForm) autorizacionBaseForm;
		autorizacionSolicitudesAsignadasForm.setAction(FORWARD_AUTORIZACION_SOLICITUDES);
		autorizacionSolicitudesAsignadasForm.setForward(FORWARD_AUTORIZACION_SOLICITUDES);
		
		switch(AutorizacionOperaciones.getIdByDescription(autorizacionSolicitudesAsignadasForm.getOp())){
		case GUARDAR: // Guardamos la reasignacion					
			log.info("Usuario: " + autorizacionBaseForm.getUser().getUsuario()
					+ " - Guardar...");			
			List<SolicitudAsignadaBean> solicitudesReasignacionList = new ArrayList<SolicitudAsignadaBean>();
			// Obtenemos el arreglo con las solicitudes a reasignar
			for(String solicitud : autorizacionSolicitudesAsignadasForm.getSolicitudesAReasignarArray()){
				SolicitudAsignadaBean solicitudAsignadaBean = new SolicitudAsignadaBean();						
				solicitudAsignadaBean.setIdAsignaSolPres(Long.parseLong(solicitud));
				solicitudesReasignacionList.add(solicitudAsignadaBean);
			}
			administracionSolicitudesManejador.reasignarSolicitud(autorizacionSolicitudesAsignadasForm.getAnalistaReasignacionBean().getIdDatosPerNivel(), solicitudesReasignacionList);
			break;
		case EDITAR:
			log.info("Usuario: " + autorizacionBaseForm.getUser().getUsuario()
					+ " - Detalle...");			
			autorizacionSolicitudesAsignadasForm.getSolicitante().getId().setTipoSolicitante(Rol.TITULAR.name());
			autorizacionSolicitudesAsignadasForm.setForward(SolicitantesAction.FORWARD_SOLICITANTE_FISICO);
			break;
		}
	}

	
	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		try {
			AutorizacionSolicitudesAsignadasForm autorizacionSolicitudesAsignadasForm = (AutorizacionSolicitudesAsignadasForm) autorizacionBaseForm;
			
			autorizacionSolicitudesAsignadasForm.getAnalistasReasingacionList().addAll((List<NombreValor>) filterService.findByHqlFilter(new OperadoresConAtribucionesActivosHqlFilter()));
			
			// Llenamos la tabla de Solicitudes 
			SolicitudesAsignadasSqlFilter sqlfilter = new SolicitudesAsignadasSqlFilter(usuarioManejador.getDatosPerNivelByUsuario(autorizacionSolicitudesAsignadasForm.getUser()) , true, EstatusOperacion.INGRESADA.getClave(), EstatusOperacion.RECONCIDERAR.getClave());
			sqlfilter.setSort("po.fecha_entrada", SortDirection.ASCENDENTE);
			autorizacionSolicitudesAsignadasForm.getAttPagCatSolicitudes().updateCurrentPage(request);
			sqlfilter.setUniqueOperation(UniqueOperation.count());
			autorizacionSolicitudesAsignadasForm.getAttPagCatSolicitudes().setMaxRows(((BigDecimal) filterService.getUniqueResultBySqlFilter(sqlfilter)).intValue());
			autorizacionSolicitudesAsignadasForm.getAttPagCatSolicitudes().setElementList((List<SqlSolicitudAsignada>)filterService.findBySqlFilter(sqlfilter,autorizacionSolicitudesAsignadasForm.getAttPagCatSolicitudes().getCurrentIndex(),autorizacionSolicitudesAsignadasForm.getAttPagCatSolicitudes().getPageSize()));
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar catalogos de pantalla");
		}
		
	}

	public void setAdministracionSolicitudesManejador(AdministracionSolicitudesService administracionSolicitudesManejador) {
		this.administracionSolicitudesManejador = administracionSolicitudesManejador;
	}

}
