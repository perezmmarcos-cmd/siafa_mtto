package finanmadrid.actions.catalogos.tarifas;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.hibernate.criterion.Order;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.tarifas.TarifaEdicionForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.CatUsoVehiculo;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoPoliza;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.CatTasas;
import finanmadrid.persistencia.pojo.tarifas.CatTipoAutoTarifa;
import finanmadrid.persistencia.pojo.tarifas.CatTipoPersonaTarifa;
import finanmadrid.persistencia.pojo.tarifas.CatVariantes;
import finanmadrid.persistencia.pojo.tarifas.FmatfTCatCarenciaPlazo;
import finanmadrid.persistencia.pojo.tarifas.SqlTarifasRamoUso;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;
import hildebrando.framework.util.FechaUtil;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20170913 - version inicial
 * 
 */
public class TarifaEdicionAction extends TarifaAction {
	private static Log log = LogFactory.getLog(TarifaEdicionAction.class);
	
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		TarifaEdicionForm forma = (TarifaEdicionForm) form;		
		log.info(forma.getUser().getUsuario()+": Guardando tarifa...");
		
			if (!"init".equals(forma.getSubOp())) {
			CatTarifas tarifa = tarifasManejador.guardarTarifa (
				  forma.getIdEntidad()
				, forma.getIdVariante()
				, forma.getAntiguedad() 
				, forma.getIdTipoAutoTarifa()
				, forma.getIdTipoPersonaTarifa()
				, Parser.mkDate(forma.getTxtFechaIni())
				, Parser.mkDate(forma.getTxtFechaFin())
				, forma.getIdClienteEmpleado()
				, forma.getNombre()
				, forma.getCveRamo()
				, forma.getCveUsoVehiculo()
				, forma.getComboPlazoCarencia()
				, forma.getComboTipoPoliza()
			);
			
			tarifasManejador.guardarPlazoCarencia
			(tarifa.getCveTarifa(), forma.getIdVariante(), forma.getComboPlazoCarencia());
			
			forma.setIdEntidad(tarifa.getCveTarifa());
			
			forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","La Tarifa"));
		}
	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		log.debug("Cargando datos iniciales pantalla tarifa edición...");

		TarifaEdicionForm forma = (TarifaEdicionForm) form;
		forma.setLstTasas(catalogosService.getCatalogoComoClaveDescripcion(CatTasas.class, "cveTasa", "descripcion", Order.asc("descripcion")));
		forma.setLstTipoAuto(catalogosService.getCatalogoComoClaveDescripcion(CatTipoAutoTarifa.class, "idTipoAutoTarifa", "descripcion", Order.asc("descripcion")));
		forma.setLstTipoPersona(catalogosService.getCatalogoComoClaveDescripcion(CatTipoPersonaTarifa.class, "idTipoPersonaTarifa", "descripcion", Order.asc("descripcion")));
		forma.setLstTipoPlan(catalogosService.getCatalogoComoClaveDescripcion(CatVariantes.class, "idVariante", "descripcion", Order.asc("descripcion")));
		forma.setLstAnios(consultasTarifasManejador.consultarRangoAntiguedad(2008L));
		
		forma.setLstUso(catalogosService.getCatalogoComoClaveDescripcion(CatUsoVehiculo.class, "cveUsoVehiculo", "descripcion", Order.asc("descripcion")));
		forma.setLstRamo(catalogosService.getCatalogoComoClaveDescripcion(CatTiposRamo.class, "cveRamo", "descripcion", Order.asc("descripcion")));
		forma.setLstPlazoCarencia(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatCarenciaPlazo.class, "idCarenciaPlazo", "descripcion", Order.asc("descripcion")));

		if (forma.getIdEntidad() != null) {
			
			VwTarifas tarifa = (VwTarifas) siafaManejador.findById(forma.getIdEntidad(), VwTarifas.class);
			super.cargarDatosTarifa(tarifa, forma);
			
			List<SqlTarifasRamoUso> lstTarifas = (List<SqlTarifasRamoUso>)consultasTarifasManejador.consultarTarifaUsoRamo(tarifa.getCveTarifa());
			
			forma.setIdClienteEmpleado(tarifa.getIdClienteEmpleado());
			forma.setIdTipoAutoTarifa(tarifa.getIdTipoAutoTarifa());
			forma.setIdTipoPersonaTarifa(tarifa.getIdTipoPersonaTarifa());
			forma.setIdVariante(tarifa.getIdVariante());
			
			if(tarifa.getCveTarifa() != null) {
				CatTarifas catTarifas = (CatTarifas) siafaManejador.findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", tarifa.getCveTarifa());
				if(catTarifas != null) {
					if(catTarifas.getFmatFtCatTipoPolizaTarifa() != null) {
						if(catTarifas.getFmatFtCatTipoPolizaTarifa().getTipoPolizaTarifa() != null) {
							forma.setDescripcionPolizasTarifas(catTarifas.getFmatFtCatTipoPolizaTarifa().getDescripcion());
						}
					}
				}
			}

			forma.setTxtFechaIni(FechaUtil.formateaFechas(tarifa.getFechaInicioVigencia(), "dd/MM/yyyy"));
			forma.setTxtFechaFin(FechaUtil.formateaFechas(tarifa.getFechaFinVigencia(), "dd/MM/yyyy"));
			forma.setTxtFechaIniTmp(FechaUtil.formateaFechas(tarifa.getFechaInicioVigencia(), "dd/MM/yyyy"));
			forma.setTxtFechaFinTmp(FechaUtil.formateaFechas(tarifa.getFechaFinVigencia(), "dd/MM/yyyy"));
			
			if(lstTarifas.size() != 0){
				forma.setCveRamo(lstTarifas.get(0).getCveRamo());
				forma.setCveUsoVehiculo(lstTarifas.get(0).getCveUso());
			}
			
			List<FmatfTRelCarenciaTarifa> consultalist = (List<FmatfTRelCarenciaTarifa>) 
			siafaManejador.findByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ",tarifa.getCveTarifa());
			if(!consultalist.isEmpty()){
				for (FmatfTRelCarenciaTarifa element : consultalist) {
					forma.setComboPlazoCarencia(element.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo());
				}
			}

		}
		
		forma.setLstTipoPoliza(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTipoPoliza.class, "idTipoPoliza", "descripcion"));
		forma.setApagarAnualNivelado("INACTIVO");
		
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.SWITCH_ANUAL_NIVELADO);
		if("ACTIVO".equals(catParametros.getValor())) {
			forma.setApagarAnualNivelado("ACTIVO");
		}

	}

}
