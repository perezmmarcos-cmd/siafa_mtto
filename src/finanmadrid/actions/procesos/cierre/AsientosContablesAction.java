package finanmadrid.actions.procesos.cierre;

import hildebrando.framework.util.file.ClsILeeArchivoLF;

import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;
import org.fmm.logger.RegistroTiempos;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import services.interfaces.Service;
import finanmadrid.actions.SiafaAction;
import finanmadrid.dominio.contabilidad.AsientosTxtService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.procesos.cierre.AsientosContablesForm;
import finanmadrid.persistencia.pojo.AsientosTxt;
import finanmadrid.persistencia.pojo.SqlAsientosTxt;

public class AsientosContablesAction extends SiafaAction {
	private static Log log = LogFactory.getLog(AsientosContablesAction.class);
	
	private AsientosTxtService asientosTxtManejador;

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward cargaContable(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		AsientosContablesForm forma = (AsientosContablesForm) form;
		try {
			
			forma.setListCarga(asientosTxtManejador.findCargaPerido());
			forma.setForward("carga");
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e, forma);
		}
		return mapping.findForward(forma.getForward());
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		AsientosContablesForm forma = (AsientosContablesForm) form;
		RegistroTiempos tiempo = new RegistroTiempos("ASIENTOS_TXT","INCIO");
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr() +": Ingresando a contabilidad formato txt");
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
		} finally {
			fillTable(mapping, forma, request, response);
		} 
		tiempo.imprimir();
		return mapping.findForward(forma.getForward());
	}

	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward eliminarCarga(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		AsientosContablesForm forma = (AsientosContablesForm) form;
		RegistroTiempos tiempo = new RegistroTiempos("ASIENTOS_TXT","ELIMINAR");
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr()+": Eliminando archivo contable formato txt \"" + forma.getSeleccionado() + "\"");
			asientosTxtManejador.eliminarContablesTxt(forma.getPeriodo(), forma.getSeleccionado());
			tiempo.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e, forma);
		} finally {
			fillTable(mapping, form, request, response);
		}
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 * @throws FileNotFoundException
	 * @throws ValidationException
	 */
	public ActionForward fillGrid(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FileNotFoundException, IOException, ValidationException {
		AsientosContablesForm forma = (AsientosContablesForm) form;
		List<FormFile> list = forma.getList();// ----->
		List<InputStream> listInput = new ArrayList<InputStream>();
		List<String> listName = new ArrayList<String>();
		String archivosNogenerados = "";
		Long periodoActual = Long.valueOf(asientosTxtManejador.getPeriodoActual());
		try {
			for (int i = 0; i < list.size(); i++) {
				if (list.get(i) instanceof FormFile) {
					FormFile file = (FormFile) list.get(i);
					InputStream dataFile = new ByteArrayInputStream(file.getFileData());
					String nombreArchivo = file.getFileName();
					if (!nombreArchivo.equals("") && nombreArchivo != null) {
						if (!validaArchivo(dataFile, periodoActual, nombreArchivo)) {
							listInput.add(file.getInputStream());
							listName.add(nombreArchivo);
						} else {
							archivosNogenerados += "-" + nombreArchivo;
						}
					}
				}

			}
			// ejecuta rmi
			if (listInput.size() > 0) {
				// genera al achivo que va a ser subido en la base de datos
				boolean termino = asientosTxtManejador.generaCvs(listInput, listName);
				if (termino) {
					ejecutaRMI();
				}
			}
			// manda la descripcion de los archivos que no se pudieron generar
			// en el rmi
			if (!archivosNogenerados.equals("")) {
				String[] errors = { "Estos son los archivos que no están en periodo o ya existen.<br></br>  Si el archivo ya existe  desea remplazarlo primero borre el archivo.<br></br> " + archivosNogenerados };
				throw new ValidationException("msg.error.arg", errors);

			}
		} catch (Exception e) {
			ActionErrors errors = SiafaHandlerException.handler(e);
			saveErrors(request, errors);
		}

		return mapping.findForward(forma.getForward());
	}

	/**
	 * 
	 * @param dataFile
	 * @param periodoActual
	 * @param nombreArchivo
	 * @return true si el archivo no se encuentra en periodo o ya existe en la
	 *         base de datos
	 */
	private boolean validaArchivo(InputStream dataFile, Long periodoActual, String nombreArchivo) {

		boolean existe = false;
		// valida que el archivo sea del periodo actual 
		if (!archivoEnPeriodo(dataFile, periodoActual)) {
			existe = true;
		}
		// valida si el nobre del archivo esta en la base de datos
		if (existeArchivoPeriodo(nombreArchivo, periodoActual)) {
			existe = true;
		}

		return existe;
	}

	/**
	 * @throws Exception
	 * 
	 */
	public void ejecutaRMI() throws Exception {
		ApplicationContext ctx = new ClassPathXmlApplicationContext("/procesos/applicationContext-business-rmi.xml");
		Service pruebaService = (Service) ctx.getBean("clientRmiPrueba");
		try {
			pruebaService.metodoExterno();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public void fillTable(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		AsientosContablesForm forma = (AsientosContablesForm) form;
		List<SqlAsientosTxt> list = asientosTxtManejador.chLsts();
		SqlAsientosTxt asientosSum = new SqlAsientosTxt();
		asientosSum.setNombreArchivo("Totales cuentas");
		for (int i = 0; i < list.size(); i++) {
			SqlAsientosTxt asientos = (SqlAsientosTxt) list.get(i);
			asientosSum.setC_13120100((asientos.getC_13120100() == null ? new Double(0) : asientos.getC_13120100()) + (asientosSum.getC_13120100() == null ? new Double(0) : asientosSum.getC_13120100()));
			asientosSum.setC_13120200((asientos.getC_13120200() == null ? new Double(0) : asientos.getC_13120200()) + (asientosSum.getC_13120200() == null ? new Double(0) : asientosSum.getC_13120200()));
			asientosSum.setC_13190500((asientos.getC_13190500() == null ? new Double(0) : asientos.getC_13190500()) + (asientosSum.getC_13190500() == null ? new Double(0) : asientosSum.getC_13190500()));
			asientosSum.setC_13190800((asientos.getC_13190800() == null ? new Double(0) : asientos.getC_13190800()) + (asientosSum.getC_13190800() == null ? new Double(0) : asientosSum.getC_13190800()));
			asientosSum.setC_13530300((asientos.getC_13530300() == null ? new Double(0) : asientos.getC_13530300()) + (asientosSum.getC_13530300() == null ? new Double(0) : asientosSum.getC_13530300()));
			asientosSum.setC_13533200((asientos.getC_13533200() == null ? new Double(0) : asientos.getC_13533200()) + (asientosSum.getC_13533200() == null ? new Double(0) : asientosSum.getC_13533200()));
			asientosSum.setC_13720100((asientos.getC_13720100() == null ? new Double(0) : asientos.getC_13720100()) + (asientosSum.getC_13720100() == null ? new Double(0) : asientosSum.getC_13720100()));
			asientosSum.setC_14030002((asientos.getC_14030002() == null ? new Double(0) : asientos.getC_14030002()) + (asientosSum.getC_14030002() == null ? new Double(0) : asientosSum.getC_14030002()));
			asientosSum.setC_14030100((asientos.getC_14030100() == null ? new Double(0) : asientos.getC_14030100()) + (asientosSum.getC_14030100() == null ? new Double(0) : asientosSum.getC_14030100()));
			asientosSum.setC_14030200((asientos.getC_14030200() == null ? new Double(0) : asientos.getC_14030200()) + (asientosSum.getC_14030200() == null ? new Double(0) : asientosSum.getC_14030200()));
			asientosSum.setC_24030701((asientos.getC_24030701() == null ? new Double(0) : asientos.getC_24030701()) + (asientosSum.getC_24030701() == null ? new Double(0) : asientosSum.getC_24030701()));
			asientosSum.setC_24030702((asientos.getC_24030702() == null ? new Double(0) : asientos.getC_24030702()) + (asientosSum.getC_24030702() == null ? new Double(0) : asientosSum.getC_24030702()));
			asientosSum.setC_26010100((asientos.getC_26010100() == null ? new Double(0) : asientos.getC_26010100()) + (asientosSum.getC_26010100() == null ? new Double(0) : asientosSum.getC_26010100()));
			asientosSum.setC_53050001((asientos.getC_53050001() == null ? new Double(0) : asientos.getC_53050001()) + (asientosSum.getC_53050001() == null ? new Double(0) : asientosSum.getC_53050001()));
			asientosSum.setC_53050002((asientos.getC_53050002() == null ? new Double(0) : asientos.getC_53050002()) + (asientosSum.getC_53050002() == null ? new Double(0) : asientosSum.getC_53050002()));
			asientosSum.setC_62010000((asientos.getC_62010000() == null ? new Double(0) : asientos.getC_62010000()) + (asientosSum.getC_62010000() == null ? new Double(0) : asientosSum.getC_62010000()));
			asientosSum.setC_63014000((asientos.getC_63014000() == null ? new Double(0) : asientos.getC_63014000()) + (asientosSum.getC_63014000() == null ? new Double(0) : asientosSum.getC_63014000()));
			asientosSum.setC_78000305((asientos.getC_78000305() == null ? new Double(0) : asientos.getC_78000305()) + (asientosSum.getC_78000305() == null ? new Double(0) : asientosSum.getC_78000305()));
			asientosSum.setC_78000306((asientos.getC_78000306() == null ? new Double(0) : asientos.getC_78000306()) + (asientosSum.getC_78000306() == null ? new Double(0) : asientosSum.getC_78000306()));
			asientosSum.setPeriodo(asientos.getPeriodo());
			asientosSum.setRegistros((asientos.getRegistros() == null ? new Long(0) : asientos.getRegistros()) + (asientosSum.getRegistros() == null ? new Long(0) : asientosSum.getRegistros()));
		}
		list.add(asientosSum);
		forma.setListaCiere(list);
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	private boolean existeArchivoPeriodo(String nombreArchivo, Long periodo) {
		List<?> list = getSiafaManejador().findByWhere("periodo=" + periodo + " and model.nombreArchivo like '%" + nombreArchivo + "%'", AsientosTxt.class);
		if (list.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	private boolean archivoEnPeriodo(InputStream archivo, Long periodo) {
		ClsILeeArchivoLF leeArchivo = new ClsILeeArchivoLF();
		try {

			leeArchivo.setArchivo(new InputStreamReader(archivo));
			int posIni[] = { 15 };
			leeArchivo.setPosInicial(posIni);
			int rango[] = { 7 };
			leeArchivo.setRangos(rango);
			leeArchivo.leeLineaAplitudes();
			String[] valor = leeArchivo.getValores();
			Long periodoFile = Long.valueOf(valor[0]);
			if (periodoFile.equals(periodo)) {
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public void setAsientosTxtManejador(AsientosTxtService asientosTxtManejador) {
		this.asientosTxtManejador = asientosTxtManejador;
	}
	
}
