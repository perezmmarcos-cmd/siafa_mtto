package finanmadrid.actions.regulatorios;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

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
import finanmadrid.forms.regulatorios.InfoCarteraComercialForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaContratosComercial;


/**
 * @author MCHAVEZ 
 * @version 29/07/2016 - Versión Inicial
 */

public class InfoCarteraComercialAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(InfoCarteraComercialAction.class);
	
	private ConsultasCalificacionCarteraService consultasCalificacionCarteraManejador; 
	
		
	/**
	 * Consulta datos Información Cartera Comercial registrados 
	 * 
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		InfoCarteraComercialForm forma = (InfoCarteraComercialForm) form;
		log.info(forma.getUser().getUsuario()+": Consultando Datos Información Cartera Comercial...");
		
		forma.setInfoCarteraComercialList(consultasCalificacionCarteraManejador.consultarInfoCarteraComercial(forma.getCboPeriodo(), forma.getComboArchivos()));
		
	}
	
	/**
	 * Genera Archivo a enviar a Buró de Crédito 
	 * 
	 */
	@Override
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		
		int BYTES_DOWNLOAD = 1024;
		
		InfoCarteraComercialForm forma = (InfoCarteraComercialForm) form;
		log.info(forma.getUser().getUsuario()+": Generando Archivo de Cartera Comercial...");

		List<SqlConsultaContratosComercial> listaContratos = consultasCalificacionCarteraManejador.consultarContratosComercial();
		
		List<SqlConsultaContratosComercial> listaNoRepetidos = new ArrayList<SqlConsultaContratosComercial>();
		Map<String, SqlConsultaContratosComercial> mapContratos = new HashMap<String, SqlConsultaContratosComercial>(listaContratos.size()); 
		
		for (SqlConsultaContratosComercial sqlConsultaContratosComercial : listaContratos) {
			mapContratos.put(sqlConsultaContratosComercial.getNombreEmpresa(), sqlConsultaContratosComercial);
		}
		
		for(Entry<String, SqlConsultaContratosComercial> p : mapContratos.entrySet()){
			listaNoRepetidos.add(p.getValue());
		}
		
		String contratosTxt = "";

		for (SqlConsultaContratosComercial sqlConsultaContratosComercial : listaNoRepetidos) {
			if(!(sqlConsultaContratosComercial.getDireccion2() != null)){
				sqlConsultaContratosComercial.setDireccion2("");
			}
			contratosTxt += sqlConsultaContratosComercial.getCodigoCliente()+"|"+
							sqlConsultaContratosComercial.getTipoPersona()+"|"+
							sqlConsultaContratosComercial.getRfc()+"|"+
							sqlConsultaContratosComercial.getNombreEmpresa()+"|"+
							sqlConsultaContratosComercial.getDireccion()+"|"+
							sqlConsultaContratosComercial.getDireccion2()+"|"+
							sqlConsultaContratosComercial.getCp()+"|"+
							sqlConsultaContratosComercial.getColonia()+"|"+
							sqlConsultaContratosComercial.getCiudad()+"|"+
							sqlConsultaContratosComercial.getEstado()+"|"+
							sqlConsultaContratosComercial.getPais()+"|"+
							sqlConsultaContratosComercial.getContrato()+"\r\n";
		}

		String nombreArchivo = "CalificaBuroComercial";
		//ServletContext appsServletContext = (ServletContext) request.getSession().getServletContext();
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
		
	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		InfoCarteraComercialForm forma = (InfoCarteraComercialForm) form;
		
		List<FmatfTCatTiposCartera> catTiposCartera = (List<FmatfTCatTiposCartera>) getCatalogosService().findCatalog(FmatfTCatTiposCartera.class, Order.desc("descripcion"));
		forma.setTipoCarteraList(catTiposCartera);
		
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
	}

	public void setConsultasCalificacionCarteraManejador(ConsultasCalificacionCarteraService consultasCalificacionCarteraManejador) {
		this.consultasCalificacionCarteraManejador = consultasCalificacionCarteraManejador;
	}

}