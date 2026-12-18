package finanmadrid.actions.autorizaciones.administracionSolicitudes;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.autorizaciones.AutorizacionBaseAction;
import finanmadrid.actions.autorizaciones.detalleSolicitud.SolicitantesAction;
import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.autorizaciones.administracionSolicitudes.AdministracionSolicitudesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.administracionSolicitudes.ReasignacionSolicitudesForm;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.operadores.OperadoresConAtribucionesActivosHqlFilter;
import finanmadrid.persistencia.filters.solicitud.SolicitudesAsignadasSqlFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;

/**
 * 
 * @author amarroqu
 * @author apelaez
 */
@SuppressWarnings("unchecked")
public class ReasignacionSolicitudesAction extends AutorizacionBaseAction{
	private static final Log log = LogFactory.getLog(ReasignacionSolicitudesAction.class);	

	public static final String FORWARD_REASIGNACION_SOLICITUDES = "reasignacionSolicitudes";

	private AdministracionSolicitudesService administracionSolicitudesManejador; 
	

	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,
			ValidationException {
		try {
			ReasignacionSolicitudesForm reasignacionSolicitudesForm = (ReasignacionSolicitudesForm) autorizacionBaseForm;
			reasignacionSolicitudesForm.setForward(FORWARD_REASIGNACION_SOLICITUDES);
			switch (AutorizacionOperaciones.getIdByDescription(reasignacionSolicitudesForm.getOp())) {
			case GUARDAR: // Guardamos la reasignacion
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Guardar Reasignar...");
				RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_CONSULTAS","GUARDAR");
				tiempo.start();
				List<SolicitudAsignadaBean> solicitudesReasignacionList = new ArrayList<SolicitudAsignadaBean>();
				// Obtenemos el arreglo con las solicitudes a reasignar
				for (String solicitud : reasignacionSolicitudesForm.getSolicitudesAReasignarArray()) {
					SolicitudAsignadaBean solicitudAsignadaBean = new SolicitudAsignadaBean();
					solicitudAsignadaBean.setIdAsignaSolPres(Long.parseLong(solicitud));
					solicitudesReasignacionList.add(solicitudAsignadaBean);
				}
				administracionSolicitudesManejador.reasignarSolicitud(reasignacionSolicitudesForm.getAnalistaReasignacionBean().getIdDatosPerNivel(), solicitudesReasignacionList);
				consultarSolicitudes(reasignacionSolicitudesForm, request);
				tiempo.detener();
				tiempo.imprimir();
				break;
			case CONSULTAR:
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Reasignar...");
				RegistroTiempos tiempc = new RegistroTiempos("AUTORIZACIONES_CONSULTAS","CONSULTAR");
				tiempc.start();
				consultarSolicitudes(reasignacionSolicitudesForm, request);
				tiempc.detener();
				tiempc.imprimir();
				break;
			case EDITAR:
				log.info("-Usuario: "+autorizacionBaseForm.getUser().getUsuario()+"- Detalle Solicitud...");
				reasignacionSolicitudesForm.setForward(SolicitantesAction.FORWARD_SOLICITANTE_FISICO);
				break;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		ReasignacionSolicitudesForm reasignacionSolicitudesForm = (ReasignacionSolicitudesForm) autorizacionBaseForm;
		reasignacionSolicitudesForm.getAnalistasList().addAll((List<NombreValor>) filterService.findByHqlFilter(new OperadoresConAtribucionesActivosHqlFilter()));
	}
	
	private void consultarSolicitudes(ReasignacionSolicitudesForm reasignacionSolicitudesForm, HttpServletRequest request) throws FinanMadridException{
		// Asignamos los datos a la lista de Analistas, para consultar luego sus solicitudes
		reasignacionSolicitudesForm.setAnalistasReasingacionList(reasignacionSolicitudesForm.getAnalistasList());

		// Llenamos la tabla de Solicitudes
		SolicitudesAsignadasSqlFilter sqlfilter = new SolicitudesAsignadasSqlFilter(new DatosPerNiveles(reasignacionSolicitudesForm.getOperadorBean().getIdDatosPerNivel()), true,EstatusOperacion.INGRESADA.getClave(), EstatusOperacion.RECONCIDERAR.getClave());
		sqlfilter.setSort("po.fecha_entrada", SortDirection.ASCENDENTE);
		reasignacionSolicitudesForm.getAttPagCatSolicitudes().updateCurrentPage(request);
		sqlfilter.setUniqueOperation(UniqueOperation.count());
		reasignacionSolicitudesForm.getAttPagCatSolicitudes().setMaxRows(((BigDecimal)filterService.getUniqueResultBySqlFilter(sqlfilter)).intValue());
		reasignacionSolicitudesForm.getAttPagCatSolicitudes().setElementList((List<SqlSolicitudAsignada>)filterService.findBySqlFilter(sqlfilter,reasignacionSolicitudesForm.getAttPagCatSolicitudes().getCurrentIndex(),reasignacionSolicitudesForm.getAttPagCatSolicitudes().getPageSize()));
	}

	public void setAdministracionSolicitudesManejador(AdministracionSolicitudesService administracionSolicitudesManejador) {
		this.administracionSolicitudesManejador = administracionSolicitudesManejador;
	}

}