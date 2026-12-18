package finanmadrid.actions.catalogos;

import java.io.IOException;
import java.util.ArrayList;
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
import org.springframework.dao.DataIntegrityViolationException;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.catalogos.CatUnidadesManejador;
import finanmadrid.dominio.catalogos.CatUnidadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.catalogos.CatUnidadesForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatFTCatMarcaBroker;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * 
 * @author amarroqu - Mantenimiento 15.05.2012
 * 
 */
public class CatUnidadesAction extends SiafaAction {
	private static final Log log = LogFactory.getLog(CatUnidadesAction.class);

	private CatUnidadesService catUnidadesManejador;

	@SuppressWarnings("unchecked")
	public ActionForward execute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		CatUnidadesForm forma = (CatUnidadesForm) form;
		
		forma.setForward("EXITO");
		HttpSession session = request.getSession(true);
		String req_uid = (String) session.getAttribute("user");
		CatUsuarios usuario = (CatUsuarios) session.getAttribute("ctUsr");
		forma.setLstDatosUnidades(null);
		Integer broker = null;
		if (forma.getRadBroker() != null)
			broker = new Integer(forma.getRadBroker());

		try {
//			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PORC_UDI_REPORTE_CONCILIA);
			
			if (forma.getOp() != null) {
				if (forma.getOp().equals("Borrar")) {
					if (forma.getHdmodif() != "" && forma.getHdmodif() != null) {
						Long cveModelo = null;
						String id[] = forma.getHdmodif().split("\\|");
						cveModelo = Parser.mkLong(id[3]);
						String respuesta = catUnidadesManejador.eliminarUnidad(
								forma.getCboAnio(), forma.getCboCveMarca(),
								forma.getCboCveRamo(), cveModelo, Parser
										.mkLong(forma.getRadBroker()));

						log.info("Usuario: " + req_uid
								+ " - Borrar en Catalogo Unidad...");
						if (respuesta.length() == 0)
							forma.setMsg("Registro eliminado correctamente");
						else
							registrarErrores(request, SiafaHandlerException
									.handler(new FinanMadridException(
											"error.general", respuesta)));
						limpiaDetalles(forma);
					} else {
						registrarErrores(request, SiafaHandlerException
								.handler(new FinanMadridException(
										"error.general",
										"Selecione la Unidad a Borrar....")));
					}
					forma.setLstCveRamo(catUnidadesManejador
							.consultarCatalogoRamosBroker(broker.intValue()));
					forma.setLstCveMarca(catUnidadesManejador
							.consultarCatalogoMarcaXRamo(broker.intValue()));
				}
				if (forma.getOp().equals("Limpiar")) {
					log.info("Usuario: " + req_uid
							+ " - Limpiar en Catalogo Unidad...");
					limpiar(forma);
					cargaInicialCombos(forma, usuario);
				} else if (forma.getOp().equals("Consultar")) {
					log.info("Usuario: " + req_uid
							+ " - Usuario en Catalogo Unidad...");

					forma.setLstDatosUnidades(catUnidadesManejador
							.consultar(forma));
					forma.setLstCveRamo(catUnidadesManejador
							.consultarCatalogoRamosBroker(broker.intValue()));
					forma.setLstCveMarca(catUnidadesManejador
							.consultarCatalogoMarcaXRamo(broker.intValue()));
				} else if (forma.getOp().equals("Registrar")) {
					log.info("Usuario: " + req_uid
							+ " - Registro en Catalogo Unidad...");

					if (forma.getHdmodif() == "" || forma.getHdmodif() == null) {
						// validaciones antes de guardar
						forma.setMsg(validaRegistro(
								forma.getTxtIdDescripcion(), forma
										.getTxtDescripcion(), forma
										.getCboAnio(), broker));
						if (forma.getMsg().isEmpty()) {
							catUnidadesManejador.AltaModelo(new Long(broker),
									forma.getTxtDescripcion(), forma
											.getCboCveMarca(), forma
											.getCboAnio(), forma
											.getCboCveRamo(), forma
											.getTxtIdDescripcion(), new Long(
											forma.getIdTipo()));

							forma.setMsg("La Unidad se registro Correctamente.");
						} else {
							registrarErrores(request, SiafaHandlerException
									.handler(new FinanMadridException(
											"error.general", forma.getMsg())));
							forma.setMsg("");
						}
					} else {
						catUnidadesManejador.GuardaModelo(new Long(broker),
								forma.getTxtDescripcion(), forma
										.getCboCveMarca(), forma.getCboAnio(),
								forma.getCboCveRamo(), forma
										.getTxtIdDescripcion(), new Long(forma
										.getIdTipo()), forma.getHdmodif());

						forma.setMsg("La Unidad se actualizo Correctamente.");
						forma.setHdmodif("");
					}
					forma.setLstCveRamo(catUnidadesManejador
							.consultarCatalogoRamosBroker(broker.intValue()));
					forma.setLstCveMarca(catUnidadesManejador
							.consultarCatalogoMarcaXRamo(broker.intValue()));
				} else if (forma.getOp().startsWith("select")) {
					log.info("Usuario: " + req_uid
							+ " - Seleccion de datos en Catalogo Unidad...");
					catUnidadesManejador.cargar(forma);
					forma.setLstCveRamo(catUnidadesManejador
							.consultarCatalogoRamosBroker(broker.intValue()));
					forma.setLstCveMarca(catUnidadesManejador
							.consultarCatalogoMarcaXRamo(broker.intValue()));
				} else if (forma.getOp().equals("cambiaBroker")) {
					limpiaDetalles(forma);

					// Recarga Ramo
					// int broker = Integer.parseInt( forma.getRadBroker());
					forma.setLstCveRamo(catUnidadesManejador
							.consultarCatalogoRamosBroker(broker.intValue()));
					forma.setCboCveRamo(0L);

					List<ClaveDescripcion> marcasList2 = (List<ClaveDescripcion>) new ArrayList<ClaveDescripcion>();
					forma.setLstCveMarca(marcasList2);
					forma.setCboCveMarca(0L);
					forma.setCboAnio(0L);
				} else if (forma.getOp().equals("cambiaRamo")) {
					forma.setLstCveRamo(catUnidadesManejador
							.consultarCatalogoRamosBroker(broker));

					forma.setLstCveMarca(catUnidadesManejador
							.consultarCatalogoMarcaXRamo(broker));

					forma.setCboAnio(0L);
				} else if (forma.getOp().equals("validaMarca")) {
					Long marca = forma.getCboCveMarca();

					// busca en los dos brokers la marca a utilizar
					List<FmatFTCatMarcaBroker> marcaBroker = new ArrayList<FmatFTCatMarcaBroker>();
					if (broker == 2) {
						marcaBroker = (List<FmatFTCatMarcaBroker>) siafaManejador
								.findByProperties(
										FmatFTCatMarcaBroker.class,
										"id.fmatfTCatTipoBroker.idTipoBroker =? and id.catMarcas.cveMarca = ?",
										broker.longValue(), marca);
						if (marcaBroker.size() == 0)
							// forma.setMsg("Error, la marca seleccionada no existe para Lorant, dar de alta");
							registrarErrores(
									request,
									SiafaHandlerException
											.handler(new FinanMadridException(
													"error.general",
													"la marca seleccionada no existe para Lorant, dar de alta")));
					} else if (broker == 4) {
						marcaBroker = (List<FmatFTCatMarcaBroker>) siafaManejador
								.findByProperties(
										FmatFTCatMarcaBroker.class,
										"id.fmatfTCatTipoBroker.idTipoBroker =? and id.catMarcas.cveMarca = ?",
										broker.longValue(), marca);
						if (marcaBroker.size() == 0)
							// forma.setMsg("Error, la marca seleccionada no existe para Lorant, dar de alta");
							registrarErrores(
									request,
									SiafaHandlerException
											.handler(new FinanMadridException(
													"error.general",
													"la marca seleccionada no existe para Murguia, dar de alta")));
					}
					forma.setLstCveRamo(catUnidadesManejador
							.consultarCatalogoRamosBroker(broker.intValue()));
					forma.setLstCveMarca(catUnidadesManejador
							.consultarCatalogoMarcaXRamo(broker.intValue()));
				}
				
			} else {
				if (forma.getRadBroker() == null)
					forma.setRadBroker("4");
				cargaInicialCombos(forma, usuario);
			}
			forma.setLstAnio(CatUnidadesManejador.lstyear());
		}catch (DataIntegrityViolationException ex) {
			SiafaHandlerException.handler(ex, forma);
			forma.setMsg("Error en registro secundario encontrado");
			registrarErrores(request, SiafaHandlerException
					.handler(new FinanMadridException("error.general",
							"Error en registro secundario encontrado")));
			cargaInicialCombos(forma, usuario);
		} catch (FinanMadridException ex) {
			SiafaHandlerException.handler(ex, forma);
			if(ex.getArgs()[0] !=null)
				registrarErrores(request, SiafaHandlerException
						.handler(new FinanMadridException("error.general",
								ex.getArgs()[0].toString())));
			else
				registrarErrores(request, SiafaHandlerException
						.handler(new FinanMadridException("error.general",
								ex.getKey())));
			
			cargaInicialCombos(forma, usuario);
		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
			registrarErrores(request, SiafaHandlerException
					.handler(new FinanMadridException("error.general", e
							.getMessage())));
			cargaInicialCombos(forma, usuario);
		}

		request.setAttribute("lstDatosUnidadesResul", forma
				.getLstDatosUnidades());
		return mapping.findForward(forma.getForward());
	}

	private String validaRegistro(String idDescripcion, String descripcion,
			Long anio, Integer broker) throws FinanMadridException {
		String strBroker ="";
		if(broker==2)
			strBroker= "Lorant";
		if(broker==4)
			strBroker= "Murguia";
		
		if (catUnidadesManejador.ValidaDescripcionBroker(idDescripcion, null,
				broker, null)) {
			return "Error, la clave " + idDescripcion + " de " +strBroker+" ya existe";
		}
		// para Lorant verifica si ya existe la descripcion
		else if (catUnidadesManejador.ValidaDescripcionBroker(null, descripcion
				.trim(), 2, anio)) {
			return "Error, la descripcion " + descripcion
					+ " de "+strBroker+" ya existe";
		} else
			return "";
	}

	private void cargaInicialCombos(CatUnidadesForm forma, CatUsuarios usuario) {
		try {
			int broker = Integer.parseInt(forma.getRadBroker());
			forma.setLstCveRamo(catUnidadesManejador
					.consultarCatalogoRamosBroker(broker));

			forma.setLstCveMarca(catUnidadesManejador.consultarCatalogoMarcaXRamo(broker));
			
			forma.setLstAnio(CatUnidadesManejador.lstyear());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void limpiar(CatUnidadesForm forma) {
		forma.setTxtDescripcion("");
		forma.setCboCveRamo(null);
		forma.setCboCveMarca(null);
		forma.setCboAnio(null);
		forma.setLstCveMarca(null);
		forma.setLstCveRamo(null);
		forma.setLstAnio(null);
		forma.setHdmodif("");
		forma.setRadBroker("4");

		forma.setTxtDescripcion("");
		forma.setTxtIdDescripcion("");
		forma.setTipo("");
		forma.setIdTipo("");
	}

	public void limpiaDetalles(CatUnidadesForm forma) {
		forma.setTxtDescripcion("");
		forma.setTxtIdDescripcion("");
		forma.setTipo("");
		forma.setIdTipo("");
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setCatUnidadesManejador(CatUnidadesService catUnidadesManejador) {
		this.catUnidadesManejador = catUnidadesManejador;
	}

}
