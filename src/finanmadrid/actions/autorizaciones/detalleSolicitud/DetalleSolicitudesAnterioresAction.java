package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.solsAnteriores.SolicitudesAnterioresService;
import finanmadrid.dominio.solicitud.DatosUnidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.DetalleSolAnterioresForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.solicitud.ProveedorSqlFilter;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VariantesExtra;

/**
 * 
 * 
 * @author flagunas
 * @author amarroqu
 *
 */
public class DetalleSolicitudesAnterioresAction extends DetalleSolicitudAction {

	private ObservacionesService observacionesManejador;
	private DatosUnidadService datosUnidadManejador;
	private SolicitudesAnterioresService solicitudesAnterioresManejador;

	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		DetalleSolAnterioresForm anterioresForm = (DetalleSolAnterioresForm) autorizacionBaseForm;
		Long idProsOper = anterioresForm.getIdProsOper();
		ProspectoOperaciones solicitud = (ProspectoOperaciones) siafaManejador.findById(idProsOper, ProspectoOperaciones.class);
		
		anterioresForm.setPrescriptor(Decora.getFullName(solicitud.getDatosPerNiveles()));
		
		ProveedorSqlFilter proveedorSqlFilter = new ProveedorSqlFilter(idProsOper, AccesoriosFinanciados.AUTO);
		proveedorSqlFilter.setUniqueOperation(UniqueOperation.single());
		anterioresForm.setProveedor((CatProveedores) filterService.getUniqueResultBySqlFilter(proveedorSqlFilter));
		anterioresForm.setVehiculo(datosUnidadManejador.consultaInfVehiculo(idProsOper));
		anterioresForm.setFinanciamientos(datosUnidadManejador.consultaFinanciamientos(idProsOper));
		if (anterioresForm.getFinanciamientos() != null && anterioresForm.getFinanciamientos().size() > 0)
			anterioresForm.setCotizacion(anterioresForm.getFinanciamientos().get(0).getId().getCotizaciones());
		anterioresForm.setTotalFinanciado(datosUnidadManejador.totalFinanciado(idProsOper));
		List<VariantesExtra> pagosIrregulares = datosUnidadManejador.consultaPagosIrregulates(idProsOper);
		Double totalIrregular = 0.0;
		if (pagosIrregulares != null){
			for (VariantesExtra extra : pagosIrregulares) {
				totalIrregular = totalIrregular + extra.getImportePago();
				anterioresForm.setNumPagosIrregulares(pagosIrregulares.size());
			}
		}
		anterioresForm.setPagosIrregulares(pagosIrregulares);
		session.setAttribute("pagosIrregulares", pagosIrregulares);
		anterioresForm.setTotalPagosIrregulares(totalIrregular);
		anterioresForm.setObservaciones(observacionesManejador.consultaObservaciones(idProsOper));
		anterioresForm.setAmortizaciones(solicitudesAnterioresManejador.consultaAmortizaciones(idProsOper));
		anterioresForm.setAction("detalleSolAnteriores");
		anterioresForm.setForward("detalleSolAnteriores");
		
	}

	public void setObservacionesManejador(ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	public void setDatosUnidadManejador(DatosUnidadService datosUnidadManejador) {
		this.datosUnidadManejador = datosUnidadManejador;
	}

	public void setSolicitudesAnterioresManejador(SolicitudesAnterioresService solicitudesAnterioresManejador) {
		this.solicitudesAnterioresManejador = solicitudesAnterioresManejador;
	}

}
