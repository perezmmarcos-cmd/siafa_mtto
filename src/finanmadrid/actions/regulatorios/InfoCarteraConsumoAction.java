package finanmadrid.actions.regulatorios;

import hildebrando.framework.util.FechaUtil;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.regulatorios.calificacion.ConsultasCalificacionCarteraService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.regulatorios.InfoCarteraConsumoForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaContratosConsumo;


/**
 * @author MCHAVEZ 
 * @version 16/03/2017 - Versión Inicial
 */

public class InfoCarteraConsumoAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(InfoCarteraConsumoAction.class);
	
	private ConsultasCalificacionCarteraService consultasCalificacionCarteraManejador;
	
	/**
	 * Consulta datos Información Cartera Consumo registrados 
	 * 
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		InfoCarteraConsumoForm forma = (InfoCarteraConsumoForm) form;
		log.info(forma.getUser().getUsuario()+": Consultando Datos Información Cartera Consumo...");
		
		forma.setInfoCarteraConsumoList(consultasCalificacionCarteraManejador.consultarInfoCarteraConsumo(forma.getCboPeriodo(), forma.getComboArchivos()));
		
	}	
	
	/**
	 * Genera Archivo a enviar a Buró de Crédito 
	 * 
	 */
	@Override
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		
		int BYTES_DOWNLOAD = 1024;
		
		InfoCarteraConsumoForm forma = (InfoCarteraConsumoForm) form;
		log.info(forma.getUser().getUsuario()+": Generando Archivo de Cartera Consumo...");

		List<SqlConsultaContratosConsumo> listaContratos = consultasCalificacionCarteraManejador.consultarContratosConsumo(forma.getCboPeriodo());
		String contratosTxt = "";

		for (SqlConsultaContratosConsumo sqlConsultaContratosConsumo : listaContratos) {
			contratosTxt += sqlConsultaContratosConsumo.getIdentificadorBanco()+"|"+sqlConsultaContratosConsumo.getContrato()+"|"+"\r\n";
		}
		
		String nombreArchivo = "2425-CNR"+"-"+FechaUtil.formateaFechas(new Date(), "mmyyyy");
		String nameArchivo = nombreArchivo + ".txt";
		response.setContentType("application/text/plain ");
		response.setHeader("Content-disposition", "attachment;filename=\"" + nameArchivo + "\"");
		response.addHeader("Content-description", "Event Attendees");
		
		try {
			InputStream input = new ByteArrayInputStream(contratosTxt.getBytes("UTF8"));
			int read = 0;
			byte[] bytes = new byte[BYTES_DOWNLOAD];
			OutputStream os = response.getOutputStream();
			
			while ((read = input.read(bytes)) != -1) {
				os.write(bytes, 0, read);
			}
			
			os.flush();
			os.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
        /*ServletOutputStream stream = response.getOutputStream();
		response.setBufferSize(8192 * 16);
		stream = response.getOutputStream();
		wb.write(stream);
		stream.close();*/

	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		InfoCarteraConsumoForm forma = (InfoCarteraConsumoForm) form;
		
		List<FmatfTCatTiposCartera> catTiposCartera = (List<FmatfTCatTiposCartera>) getCatalogosService().findCatalog(FmatfTCatTiposCartera.class, Order.desc("descripcion"));
		forma.setTipoCarteraList(catTiposCartera);
		
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
	}

	public void setConsultasCalificacionCarteraManejador(ConsultasCalificacionCarteraService consultasCalificacionCarteraManejador) {
		this.consultasCalificacionCarteraManejador = consultasCalificacionCarteraManejador;
	}

}