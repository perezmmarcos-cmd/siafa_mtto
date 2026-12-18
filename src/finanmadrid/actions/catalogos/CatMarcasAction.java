package finanmadrid.actions.catalogos;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.dominio.catalogos.CatUnidadesService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.catalogos.CatMarcasForm;
import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatFTCatMarcaBroker;
import finanmadrid.persistencia.pojo.FmatFTCatMarcaBrokerId;
import finanmadrid.persistencia.pojo.MarcaDetalle;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * 
 * @author mperez- Catalogo Marcas
 *
 */
public class CatMarcasAction extends SiafaAction {
	private static final Log log = LogFactory.getLog(CatMarcasAction.class);
	
	private CatUnidadesService catUnidadesManejador; 
	

	@SuppressWarnings("unchecked")
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		CatMarcasForm forma = (CatMarcasForm) form;
		forma.setForward("EXITO");
		HttpSession session = request.getSession(true);
		String req_uid = (String) session.getAttribute("user");
		CatUsuarios usuario = (CatUsuarios) session.getAttribute("ctUsr");
		Integer broker =null;
		if(forma.getTxtidMarcaBroker()!=null) {
			broker= new Integer(forma.getRadBroker());
		}else {
			forma.setRadBloqueado(false);;
		}
			
	System.out.println(forma.getCboCveMarca());	
		try {
			if (forma.getOp() != null) {
				if(forma.getOp().equals("Inicio")){
					
					if((forma.getCboCveMarca()!=null && forma.getCboCveMarca()!= 0)||
							(forma.getTxtDescripcionMarca()!=null &&!"".equals(forma.getTxtDescripcionMarca()) )){
						
						CatMarcas marca = (CatMarcas)catalogosService.findUniqueFromCatalog(CatMarcas.class, 
								forma.getCboCveMarca());
						if(marca!=null)
							forma.setTxtDescripcionMarca(marca.getDescripcion());
						else {
							marca= new CatMarcas();
							
							marca.setDescripcion(forma.getTxtDescripcionMarca() );
							
							marca= catUnidadesManejador.buscarMarca( marca);
							
							if(marca!=null) {
								forma.setCboCveMarca(marca.getCveMarca());
								
							}else {
								marca= new CatMarcas();
								marca.setBloqueado(false);
							}
						}
						
						forma.setRadBloqueado((marca.getBloqueado()==null?false:marca.getBloqueado()));
						
						
						
						FmatFTCatMarcaBrokerId id = new FmatFTCatMarcaBrokerId();
						id.setCatMarcas(marca);
						id.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(new Long(forma.getRadBroker())));
						
						FmatFTCatMarcaBroker marcaBroker = new FmatFTCatMarcaBroker ();
						
						marcaBroker = (FmatFTCatMarcaBroker) siafaManejador.findById(id,FmatFTCatMarcaBroker.class);
						if (marcaBroker!=null )
							forma.setTxtidMarcaBroker(marcaBroker.getIdMarcaBroker().toString());
						else
							forma.setTxtidMarcaBroker("");
					}
					
				}
				 if (forma.getOp().equals("Registrar")) {
					log.info("Usuario: " + req_uid + " - Registro en Catalogo Unidad...");
					
					String resultado = catUnidadesManejador.AltaMarca(
							new Long(forma.getTxtidMarcaBroker()) , 
							forma.getTxtDescripcionMarca(),
							forma.getCboCveMarca(),
							forma.isRadBloqueado(),
							new Long(forma.getRadBroker()).longValue());
					
					CatMarcas marca= new CatMarcas();
					marca.setDescripcion(forma.getTxtDescripcionMarca());
					marca= catUnidadesManejador.buscarMarca( marca);
							
					if(marca!=null) {
						forma.setCboCveMarca(marca.getCveMarca());
						forma.setRadBloqueado(marca.getBloqueado());
					}
					
//					forma.setForward("INICIO");
					forma.setMsg(resultado );
				}
				 if(forma.getOp().equals("CambiaBroker")) {
					 System.out.println(forma.getCboCveMarca());
					 forma.setForward("INICIO");
					 
				 }
				else if (forma.getOp().equals("Borrar")) {
						String msg= catUnidadesManejador.eliminarMarca(forma.getCboCveMarca(), 
															new Long(forma.getRadBroker()),
															forma.getIdMarcaBroker()
															);
						
						log.info("Usuario: " + req_uid + " - Borrar en Catalogo marca...");
						forma.setMsg(msg);

				}
				else if (forma.getOp().equals("Consultar")) {
					List<MarcaDetalle> listaMarcas= catUnidadesManejador.consultarMarcas(
							new Integer(forma.getRadBroker()),
							("".equals(forma.getTxtidMarcaBroker()) ?null:new Integer(forma.getTxtidMarcaBroker()))   ,
//							new Integer(forma.getTxtidMarcaBroker()),
							("".equals(forma.getTxtDescripcionMarca() ) ?null:forma.getTxtDescripcionMarca() )  
							);
					forma.setListaMarcas(listaMarcas);
					
					log.info("Usuario: " + req_uid + " - Borrar en Catalogo marca...");
					forma.setMsg("");

			}
			}else{
				if(forma.getRadBroker()== null)
					forma.setRadBroker("4");		
			}
		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
			forma.setMsg("Error en operacion efectuada");
		}
		request.setAttribute("listaMarcasResul", forma
				.getListaMarcas());
		return mapping.findForward(forma.getForward());
	}
	
	
	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setCatUnidadesManejador(CatUnidadesService catUnidadesManejador) {
		this.catUnidadesManejador = catUnidadesManejador;
	}
	
}
