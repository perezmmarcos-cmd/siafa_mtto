package finanmadrid.actions.catalogos.tarifas;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.tarifas.TarifasForm;
import finanmadrid.persistencia.pojo.tarifas.CatTipoAutoTarifa;
import finanmadrid.persistencia.pojo.tarifas.CatTipoPersonaTarifa;
import finanmadrid.persistencia.pojo.tarifas.CatVariantes;
import finanmadrid.persistencia.pojo.tarifas.FmatfTCatCarenciaPlazo;
import finanmadrid.persistencia.pojo.tarifas.SqlTarifas;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;

/**
 * 
 * @author AMARROQUIN
 * @version 20170912
 *
 */
public class CatalogoTarifasAction extends MenuSiafaAction {

	private ConsultasTarifasService consultasTarifasManejador;
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#consultar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		TarifasForm forma = (TarifasForm) form;
		log.info(forma.getUsr()+": Consultando en Catalogo de Tarifa...");			
		
//		forma.getPagColonias().updateCurrentPage(request);
//		forma.getPagColonias().setMaxRows(coloniasManejador.contarColonias(forma.getIdEstado(), forma.getIdCiudad(), forma.getCodigoPostal(), forma.getAsentamiento(), forma.getTipoAsentamiento(), forma.getMunicipio()));
	
		List<VwTarifas> lstTarifas = consultasTarifasManejador.consultarTarifas(forma.getNombre()
				, Parser.mkDateFin(Parser.mkDate(forma.getTxtFechaFin()))
				, Parser.mkDateIni((Parser.mkDate(forma.getTxtFechaIni())))
				, forma.getIdTipoAutoTarifa()
				, forma.getIdTipoPersonaTarifa()
				, forma.getIdVariante()
				, forma.getAntiguedad()
				, forma.getIdClienteEmpleado()
				);
		forma.setLstTarifas(lstTarifas);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		TarifasForm forma = (TarifasForm) form;
		log.info(forma.getUsr()+": Generando reporte Tarifas Activas...");
		
		List<SqlTarifas> lstTarifas = consultasTarifasManejador.consultarActivas();
		generadorExcel.generarArchivo(Archivos.TARIFAS,response, lstTarifas);
		forma.setForward(null);
	}
	
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		TarifasForm forma = (TarifasForm) form;
		if ("nuevo".equals(forma.getSubOp())){
			forma.reset();
			forma.setOp("init");
		}
			
		forma.setForward("EDITAR");
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		log.debug("Cargando datos iniciales pantalla catalogo tarifas...");
		
		TarifasForm forma = (TarifasForm) form;
//		forma.setLstTasas(catalogosService.getCatalogoComoClaveDescripcion(CatTasas.class, "cveTasa", "descripcion", Order.asc("descripcion")));
		forma.setLstTipoAuto(catalogosService.getCatalogoComoClaveDescripcion(CatTipoAutoTarifa.class, "idTipoAutoTarifa", "descripcion", Order.asc("descripcion")));
		forma.setLstTipoPersona(catalogosService.getCatalogoComoClaveDescripcion(CatTipoPersonaTarifa.class, "idTipoPersonaTarifa", "descripcion", Order.asc("descripcion")));
		forma.setLstTipoPlan(catalogosService.getCatalogoComoClaveDescripcion(CatVariantes.class, "idVariante", "descripcion", Order.asc("descripcion")));
		//forma.setLstPlazoCarencia(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatCarenciaPlazo.class, "idCarenciaPlazo", "descripcion", Order.asc("descripcion")));
		
//		forma.setLstAnios(tarifasManejador.consultarRangoAntiguedad());
	}

	public void setConsultasTarifasManejador(ConsultasTarifasService consultasTarifasManejador) {
		this.consultasTarifasManejador = consultasTarifasManejador;
	}

}