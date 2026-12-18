package finanmadrid.actions.regulatorios.rug;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;
import org.hibernate.criterion.Order;
import org.jibx.runtime.BindingDirectory;
import org.jibx.runtime.IBindingFactory;
import org.jibx.runtime.IUnmarshallingContext;
import org.jibx.runtime.JiBXException;

import finanmadrid.actions.SiafaAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes.TipoTramiteRug;
import finanmadrid.dominio.regulatorios.rug.RugService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.regulatorios.rug.RugForm;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTGarantiaRugm;
import finanmadrid.persistencia.pojo.FmatfTGarantiaRugmId;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlDatosRepRUG;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.xls.procesos.reportes.ReporteOperacionesRugXLS;

/**
 * 
 * @author Marcos Perez - Versión inicial
 * 
 */
@SuppressWarnings("unchecked")
public class RugAction extends SiafaAction {

	private RugService rugManejador;
	private CatalogosService catalogosService;

	public ActionForward init(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) {
		RugForm forma = (RugForm) form;
		forma.setForward("inicioRug");
		// Carga combos

		List<ClaveDescripcion> listaTipoTramite = new ArrayList<ClaveDescripcion>();
		obtieneTipoTramites(listaTipoTramite);
		forma.setListaTipoTramite(listaTipoTramite);
		
		List<ClaveDescripcion> listaPropietarios = new ArrayList<ClaveDescripcion>();
		List<ClaveDescripcion> listaPropLiquidadosAnt = new ArrayList<ClaveDescripcion>();
		
		try {
			//listaPropietarios.clear();
			//System.out.println(listaPropietarios.size());
			listaPropietarios 		= obtieneListaPropietarios();
			listaPropLiquidadosAnt  = obtieneListaPropietariosTodos();
			
			forma.setListaPropVentaC(listaPropietarios);
			forma.setListaLiquidadosAnt(listaPropLiquidadosAnt);
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		List<ClaveDescripcion> listaStatusRug = new ArrayList<ClaveDescripcion>();
		obtieneStatusRUG(listaStatusRug);
		forma.setListaEstatusRUG(listaStatusRug);
		forma.setPath("c:\\CargaRUGM\\");
		return mapping.findForward(forma.getForward());
	}

	public ActionForward generaAsientos(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException {
		RugForm forma = (RugForm) form;

		forma.setForward("inicioRug");
		String path = forma.getPath();
		// Valida ruta de archivo

		// Valida que sea seleccionado el tipo de persona (fisica o moral)
		int idTramite = forma.getComboTipoTramite();// forma.getComboTipoTramite().intValue();

		// Asigna valores de la forma
		
		String resultado = "";
		String fileName ="";
		
		try {
			String sFecha = forma.getTxtFecAct();
			DateFormat fechaActual = new SimpleDateFormat("yyyy-MM-dd");
			String sfechaActual = fechaActual.format(new Date());
			forma.setFecha_generacion(sfechaActual);
			
			switch (idTramite) {
			case 0:
				// Realiza el proceso de inscripcion

				fileName = "carga-masivaRUG_FM_PF";
				boolean fisica = (forma.getChkPFisica() == null ? false : true);
				boolean moral = (forma.getChkPMoral() == null ? false : true);
			
				resultado = rugManejador.createRUGInscripcion(path, fileName,
						sFecha, fisica, moral);
				forma.setNombreArchivo(fileName);
				
				forma.setTxtFecAct(sFecha);
				break;
			case 1:
				fileName = "carga-masivaRUG_FM_";
				String  tipoCancela = forma.getRadtipoCancelacion();
				String fechaInicio = forma.getTxtFecIniCancela();
				String fechaFin 	= forma.getTxtFecFinCancela();
				int  propietario	= 0;
				if(tipoCancela.equals("1")){
					propietario =forma.getComboPropVentaC();
					forma.setBanTipoCancela(true);
				}
				if(tipoCancela.equals("2")){
					propietario=  forma.getComboLiquAnt();
					forma.setBanTipoCancela(false);
				}
				
				resultado  =rugManejador.createRUGCancelaciones(path, fileName,propietario,tipoCancela,fechaInicio,fechaFin  );
				// Realiza el proceso de cancelacion
				forma.setRadtipoCancelacion(tipoCancela);
				forma.setTxtFecIniCancela(fechaInicio);
				forma.setTxtFecFinCancela(fechaFin);
				
//				forma.setComboPropietario(propietario);
				
				forma.setNombreArchivo(fileName );
				
				break;
			case 2:
				// Realiza el proceso de transmision
				// rugController.createRUGTransmision(layout, path);
				break;
			default:
				break;
			}
			forma.setBanError("");
		} catch (Exception e) {
			registrarErrores(request, SiafaHandlerException.handler(e));
			forma.setBanError("Error");
		}
		
		//Generales
		List<ClaveDescripcion> listaTipoTramite = new ArrayList<ClaveDescripcion>();
		obtieneTipoTramites(listaTipoTramite);
		forma.setListaTipoTramite(listaTipoTramite);
		forma.setComboTipoTramite(idTramite);
		
		List<ClaveDescripcion> listaPropietarios = new ArrayList<ClaveDescripcion>();
		List<ClaveDescripcion> listaPropLiquidadosAnt = new ArrayList<ClaveDescripcion>();
		
		try {		
			//System.out.println(listaPropietarios.size());
//			listaPropietarios = obtieneListaPropietarios();
//			forma.setListaPropietarios((List<ClaveDescripcion>)listaPropietarios );
			listaPropietarios 		= obtieneListaPropietarios();
			listaPropLiquidadosAnt  = obtieneListaPropietariosTodos();
			
			forma.setListaPropVentaC(listaPropietarios);
			forma.setListaLiquidadosAnt(listaPropLiquidadosAnt);
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


		registrarMensajes(request, SiafaMessageFactory.createActionMessages(
				"rug.msg.total.registros", resultado));
		
		forma.setTxtRegsTotales(resultado);
		//System.out.println("termina ejecucion");
		List<ClaveDescripcion> listaStatusRug = new ArrayList<ClaveDescripcion>();
		obtieneStatusRUG(listaStatusRug);		
		forma.setListaEstatusRUG(listaStatusRug);
		return mapping.findForward(forma.getForward());
	}

	/***
	 * @author jeanvega
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward cargaRUGM(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception, FinanMadridException {
		RugForm forma = (RugForm) form;

		FileOutputStream outputStream = null;
		FormFile formFile = null;
		String nameFile = "";
		String path = "";
		forma.setForward("inicioRug");
		forma.setBanError("");
		try {
			formFile = forma.getPathArchInscripciones();
			nameFile = formFile.getFileName();
			path = forma.getPath() + nameFile;

			if (forma.getExt().equals("xml")) {
				outputStream = new FileOutputStream(new File(path));
				outputStream.write(formFile.getFileData());
			}
			if (nameFile != "") {
				if (outputStream != null) {

					FmatfTGarantiaRugm fmatfTGarantiaRugm = null;
					FmatfTGarantiaRugmId id = null;

					List<FmatfTGarantiaRugm> garantias = new ArrayList<FmatfTGarantiaRugm>();
					try {
						// unmarshal customer information from file

						IBindingFactory bfact = BindingDirectory
								.getFactory(com.hildebrando.jibx.FirmaMasiva.class);
						IUnmarshallingContext uctx = bfact
								.createUnmarshallingContext();
						FileInputStream in = new FileInputStream(path);
						com.hildebrando.jibx.FirmaMasiva firmaMasiva = (com.hildebrando.jibx.FirmaMasiva) uctx
								.unmarshalDocument(in, null);

						String fPeriodo = null;
						// compute the total amount of the order

						for (Iterator<com.hildebrando.jibx.Tramite> iter = firmaMasiva
								.getTramiteList().iterator(); iter.hasNext();) {
							fmatfTGarantiaRugm = new FmatfTGarantiaRugm();
							id = new FmatfTGarantiaRugmId();

							com.hildebrando.jibx.Tramite tramite = iter.next();

							fmatfTGarantiaRugm.setCadenaUnicaDatos(Long
									.parseLong(tramite.getCadenaUnicaDatos()));

							SimpleDateFormat sdf = new SimpleDateFormat(
									"yyyy-MM-dd HH:mm:ss");
							Date fecha = null;
							try {
								fecha = sdf.parse(tramite.getFechaAsiento());
							} catch (ParseException e) {
								e.printStackTrace();
							}

							if(tramite.getClaveRastreo().contains("-")){
								registrarMensajes(request, SiafaMessageFactory
										.createActionMessages("rug.msg.formato.erroneo.inscrip"));
								forma.setBanError("Error");
								break;
							}
							
							fmatfTGarantiaRugm.setFechaAsiento(fecha);

							id.setIdGarantia(Integer.parseInt(tramite.getIdGarantia()));
							id.setStatusGarantia(1);
							fmatfTGarantiaRugm.setId(id);
							
//							fmatfTGarantiaRugm.setIdGarantia(Integer.parseInt(tramite.getIdGarantia()));
							//en Alta se setea el estatus en 1 (inscripcion)
//							fmatfTGarantiaRugm.setStatusGarantia(1);
							
							
							fmatfTGarantiaRugm.setClaveRastreo(tramite
									.getClaveRastreo());
							fmatfTGarantiaRugm.setFolioElectronico(tramite
									.getOtorgante().getFolioElectronico());

							fmatfTGarantiaRugm.setOtorganteFolioe(tramite
									.getIdGarantia());
							fmatfTGarantiaRugm.setVigencia(Integer
									.parseInt(tramite.getVigencia()));
							String idOperacion = tramite
									.getClaveRastreo()
									.substring(
											tramite.getClaveRastreo().length() - 5);
							fmatfTGarantiaRugm.setIdOper(Long
									.parseLong(idOperacion));

							fmatfTGarantiaRugm.setCurp(tramite.getOtorgante()
									.getCurp());
							

							fPeriodo = tramite.getFechaAsiento();
							garantias.add(fmatfTGarantiaRugm);
							fmatfTGarantiaRugm = null;
						}
						if(forma.getBanError().length()==0){
							String[] fechaPeriodo = fPeriodo.split("-", 10);
							String fechaP = fechaPeriodo[0] + fechaPeriodo[1];
							List<String> detalle = new ArrayList<String>();
							try {
								rugManejador.guardarGarantias(garantias, fechaP,
										detalle);

								registrarMensajes(request, SiafaMessageFactory
										.createActionMessages(
												"rug.msg.carga.correcta", formFile
														.getFileName()));
							} catch (Exception e) {
								e.printStackTrace();
								forma.setBanError("error");
							}
							forma.setNombreArchivo(nameFile);
							guardaResumen(forma, detalle, response);
						}
						
					} catch (FileNotFoundException e) {
						registrarErrores(request, SiafaHandlerException
								.handler(e));
						forma.setBanError("Error");
					} catch (JiBXException e) {
						if (e.getMessage().contains("No unmarshaller for element")){
							registrarMensajes(request, SiafaMessageFactory
									.createActionMessages("rug.msg.formato.incorrecto",
											formFile.getFileName()));
							forma.setBanError("Error");		
						}
							
						forma.setBanError("Error");
					}

				} else {
					registrarMensajes(request, SiafaMessageFactory
							.createActionMessages("rug.msg.archivo.incorrecto",
									formFile.getFileName()));
					forma.setBanError("Error");
					// forma.setMsj("El archivo "+formFile.getFileName()+" no es del tipo esperado");
				}
			} else {
				// forma.setMsj("Elige el archivo de carga...");
				registrarMensajes(request, SiafaMessageFactory
						.createActionMessages("rug.msg.archivo.faltante",
								formFile.getFileName()));
				forma.setBanError("Error");
			}
		} catch (Exception e) {
			registrarErrores(request, SiafaHandlerException.handler(e));
			forma.setBanError("Error");
		} finally {
			if (outputStream != null) {
				outputStream.close();
			}
		}
		List<ClaveDescripcion> listaTipoTramite = new ArrayList<ClaveDescripcion>();

		obtieneTipoTramites(listaTipoTramite);
		forma.setListaTipoTramite(listaTipoTramite);
		
		List<ClaveDescripcion> listaStatusRug = new ArrayList<ClaveDescripcion>();
		obtieneStatusRUG(listaStatusRug);
		forma.setListaEstatusRUG(listaStatusRug);
		
		List<ClaveDescripcion> listaPropietarios = new ArrayList<ClaveDescripcion>();
		List<ClaveDescripcion> listaPropLiquidadosAnt = new ArrayList<ClaveDescripcion>();
		
		try {		
			//System.out.println(listaPropietarios.size());
//			listaPropietarios = obtieneListaPropietarios();
//			forma.setListaPropietarios((List<ClaveDescripcion>)listaPropietarios );
			listaPropietarios 		= obtieneListaPropietarios();
			listaPropLiquidadosAnt  = obtieneListaPropietariosTodos();
			
			forma.setListaPropVentaC(listaPropietarios);
			forma.setListaLiquidadosAnt(listaPropLiquidadosAnt);
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return mapping.findForward(forma.getForward());
	}
	public ActionForward cargaCanceladosRUGM(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception, FinanMadridException {
		RugForm forma = (RugForm) form;
		
		FileOutputStream outputStream = null;
		FormFile formFile = null;
		String nameFile = "";
		String path = "";
		forma.setForward("inicioRug");
		forma.setBanError("");
		try {
			formFile = forma.getPathArchCancelaciones();
			nameFile = formFile.getFileName();
			path = forma.getPath() + nameFile;

			if (forma.getExt().equals("xml")) {
				outputStream = new FileOutputStream(new File(path));
				outputStream.write(formFile.getFileData());
			}
			if (nameFile != "") {
				if (outputStream != null) {

					FmatfTGarantiaRugm fmatfTGarantiaRugm = null;
					FmatfTGarantiaRugmId id = null;

					List<FmatfTGarantiaRugm> garantias = new ArrayList<FmatfTGarantiaRugm>();
					try {
						// unmarshal customer information from file

						IBindingFactory bfact = BindingDirectory
								.getFactory(com.hildebrando.jibx.FirmaMasiva.class);
						IUnmarshallingContext uctx = bfact
								.createUnmarshallingContext();
						FileInputStream in = new FileInputStream(path);
						com.hildebrando.jibx.FirmaMasiva firmaMasiva = (com.hildebrando.jibx.FirmaMasiva) uctx
								.unmarshalDocument(in, null);

						String fPeriodo = null;
						// compute the total amount of the order

						for (Iterator<com.hildebrando.jibx.Tramite> iter = firmaMasiva
								.getTramiteList().iterator(); iter.hasNext();) {
							fmatfTGarantiaRugm = new FmatfTGarantiaRugm();
							id = new FmatfTGarantiaRugmId();

							com.hildebrando.jibx.Tramite tramite = iter.next();

							fmatfTGarantiaRugm.setCadenaUnicaDatos(Long
									.parseLong(tramite.getCadenaUnicaDatos()));

							SimpleDateFormat sdf = new SimpleDateFormat(
									"yyyy-MM-dd HH:mm:ss");
							Date fecha = null;
							try {
								fecha = sdf.parse(tramite.getFechaAsiento());
							} catch (ParseException e) {
								e.printStackTrace();
							}

							if(!tramite.getClaveRastreo().contains("-")){
								registrarMensajes(request, SiafaMessageFactory
										.createActionMessages("rug.msg.formato.erroneo.cancela"));
								forma.setBanError("Error");System.out.println("prueba:" + forma.getOp());
								break;
							}
							
							fmatfTGarantiaRugm.setFechaAsiento(fecha);
							
							id.setIdGarantia(Integer.parseInt(tramite.getIdGarantia()));
							id.setStatusGarantia(2);
							fmatfTGarantiaRugm.setId(id);
							
//							fmatfTGarantiaRugm.setIdGarantia(Integer.parseInt(tramite.getIdGarantia()));
							//En cancelacion se setea el estatus en 2 (cancela)
//							fmatfTGarantiaRugm.setStatusGarantia(2);
							
							//excluye el sufijo -2
							fmatfTGarantiaRugm.setClaveRastreo(tramite
									.getClaveRastreo().substring(0, tramite.getClaveRastreo().length()-2));
							fmatfTGarantiaRugm.setFolioElectronico(tramite
									.getOtorgante().getFolioElectronico());

							fmatfTGarantiaRugm.setOtorganteFolioe(tramite
									.getIdGarantia());
							fmatfTGarantiaRugm.setVigencia(Integer
									.parseInt(tramite.getVigencia()));
							String idOperacion = fmatfTGarantiaRugm
									.getClaveRastreo()
									.substring(fmatfTGarantiaRugm.getClaveRastreo().length() - 5);
							fmatfTGarantiaRugm.setIdOper(Long
									.parseLong(idOperacion));

							fmatfTGarantiaRugm.setCurp(tramite.getOtorgante()
									.getCurp());

							System.out.println(fmatfTGarantiaRugm.toString());
							
							fPeriodo = tramite.getFechaAsiento();
							garantias.add(fmatfTGarantiaRugm);
							fmatfTGarantiaRugm = null;
						}
						if(forma.getBanError().length()==0){
							String[] fechaPeriodo = fPeriodo.split("-", 10);
							String fechaP = fechaPeriodo[0] + fechaPeriodo[1];
							List<String> detalle = new ArrayList<String>();
							try {
//								rugManejador.guardarGarantias(garantias, fechaP,
//										detalle);
								rugManejador.guardarGarantiasCanceladas(garantias, fechaP,
										detalle);

								registrarMensajes(request, SiafaMessageFactory
										.createActionMessages(
												"rug.msg.carga.correcta", formFile
														.getFileName()));
							} catch (Exception e) {
								e.printStackTrace();
								forma.setBanError("error");
							}
							forma.setNombreArchivo(nameFile);
							guardaResumen(forma, detalle, response);							
						}

						
					} catch (FileNotFoundException e) {
						registrarErrores(request, SiafaHandlerException
								.handler(e));
						forma.setBanError("Error");
					} catch (JiBXException e) {
						if (e.getMessage().contains("No unmarshaller for element")){
							registrarMensajes(request, SiafaMessageFactory
									.createActionMessages("rug.msg.formato.incorrecto",
											formFile.getFileName()));
							forma.setBanError("Error");		
						}
							
						forma.setBanError("Error");
					}

				} else {
					registrarMensajes(request, SiafaMessageFactory
							.createActionMessages("rug.msg.archivo.incorrecto",
									formFile.getFileName()));
					forma.setBanError("Error");System.out.println("prueba");
					// forma.setMsj("El archivo "+formFile.getFileName()+" no es del tipo esperado");
				}
			} else {
				// forma.setMsj("Elige el archivo de carga...");
				registrarMensajes(request, SiafaMessageFactory
						.createActionMessages("rug.msg.archivo.faltante",
								formFile.getFileName()));
				forma.setBanError("Error");
			}
		} catch (Exception e) {
			registrarErrores(request, SiafaHandlerException.handler(e));
			forma.setBanError("Error");
		} finally {
			if (outputStream != null) {
				outputStream.close();
			}
		}
		List<ClaveDescripcion> listaTipoTramite = new ArrayList<ClaveDescripcion>();

		obtieneTipoTramites(listaTipoTramite);
		forma.setListaTipoTramite(listaTipoTramite);
		
		List<ClaveDescripcion> listaStatusRug = new ArrayList<ClaveDescripcion>();
		obtieneStatusRUG(listaStatusRug);
		forma.setListaEstatusRUG(listaStatusRug);
		
		List<ClaveDescripcion> listaPropietarios = new ArrayList<ClaveDescripcion>();
		List<ClaveDescripcion> listaPropLiquidadosAnt = new ArrayList<ClaveDescripcion>();
		
		try {		
			//System.out.println(listaPropietarios.size());
//			listaPropietarios = obtieneListaPropietarios();
//			forma.setListaPropietarios((List<ClaveDescripcion>)listaPropietarios );
			listaPropietarios 		= obtieneListaPropietarios();
			listaPropLiquidadosAnt  = obtieneListaPropietariosTodos();
			
			forma.setListaPropVentaC(listaPropietarios);
			forma.setListaLiquidadosAnt(listaPropLiquidadosAnt);
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return mapping.findForward(forma.getForward());
	}


	private boolean guardaResumen(ActionForm form, List<String> detalle,
			HttpServletResponse response) throws Exception {

		RugForm forma = (RugForm) form; 
		
		FileOutputStream outputStream = null;
		String archivo = forma.getNombreArchivo(); 
		
		String path = "";
		FileWriter fArchivo = null;
		PrintWriter pw = null;
		try {
			String[] datosArchivo = archivo.split("\\.");

			if (datosArchivo.length > 0) {
				path = forma.getPath() + datosArchivo[0] + "_firmas.txt";
				archivo = datosArchivo[0];
				forma.setNombreArchivo(archivo + "_firmas");
			} else {
				path = forma.getPath() + archivo + "_firmas.txt";
				forma.setNombreArchivo(archivo + "_firmas");
			}
			forma.setExt(".txt");

			fArchivo = new FileWriter(path);
			pw = new PrintWriter(fArchivo);

			for (String registro : detalle) {
				pw.println(registro);
				// baos.write(registro.getBytes());
			}
			fArchivo.close();
		} finally {
			if (outputStream != null) {
				outputStream.close();
			}
		}
		return true;
	}

	public void setRugManejador(RugService rugManejador) {
		this.rugManejador = rugManejador;
	}

	public void obtieneTipoTramites(List<ClaveDescripcion> listaTipoTramite) {

		for (TipoTramiteRug tramite : TipoTramiteRug.values()) {
			ClaveDescripcion tramiteLista = new ClaveDescripcion();
			tramiteLista.setClave(new Long(tramite.ordinal()));
			tramiteLista.setDescripcion(tramite.toString());
			listaTipoTramite.add(tramiteLista);
		}
	}
	public List<ClaveDescripcion> obtieneListaPropietarios() throws FinanMadridException{
		return  catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class,"idPropietario","descripcion",Order.asc("idPropietario"),false,"idPropietario",1L,2L);
	}
	public List<ClaveDescripcion> obtieneListaPropietariosTodos() throws FinanMadridException{
		return  catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario"));
	}
	
	
	public void obtieneStatusRUG(List<ClaveDescripcion> listaStatusRug) {
		listaStatusRug.add(new ClaveDescripcion(new Long(1), new String("INSCRITO")));
		listaStatusRug.add(new ClaveDescripcion(new Long(2), new String("CANCELADO")));
		listaStatusRug.add(new ClaveDescripcion(new Long(3), new String("NO INSCRITO")));
		listaStatusRug.add(new ClaveDescripcion(new Long(4), new String("TODOS")));
	}
	public ActionForward ejecutaReporte(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		RugForm forma = (RugForm) form;
		List<SqlDatosRepRUG> listaOperaciones =consultaContratos(forma);
		
		ReporteOperacionesRugXLS  xls= new ReporteOperacionesRugXLS(listaOperaciones);
		xls.generarExcel(request, response, "", "", "Reporte_Rug");
		forma.setForward(null);
		return mapping.findForward(forma.getForward());
	}
	public List<SqlDatosRepRUG> consultaContratos(ActionForm form) throws FinanMadridException {
		RugForm forma = (RugForm) form;		
		Integer statusInscripcion = forma.getComboStatusRUG(); 
		
		boolean fisica = (forma.getChkRepPFisica() == null ? false : true);
		boolean moral = (forma.getChkRepPMoral() == null ? false : true);
		String sFechaInicio =forma.getFechaInicioAct();
		String sFechaFin = forma.getFechaFinActivacion();
		try {
			  return rugManejador.consultaDatosReporte(fisica,moral, sFechaInicio,sFechaFin,statusInscripcion);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general",
					"Al consultar reporte dispercion cobranza.");
		}
		
	}
	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}
	
}
