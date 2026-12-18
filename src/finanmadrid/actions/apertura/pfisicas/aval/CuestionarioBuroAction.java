package finanmadrid.actions.apertura.pfisicas.aval;

import hildebrando.framework.logging.Logger;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.actions.apertura.AperturaBaseAction;
import finanmadrid.beans.apertura.pdf.SolicitudBuroFaxBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.buroCredito.ConsultaBuro;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.beans.AutenticacionBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.BuroConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.apertura.DatosGeneralesManejador;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.fisicas.BuroManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.AperturaBaseForm;
import finanmadrid.forms.apertura.pfisicas.CuestionarioBuroForm;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.pojo.CatParametros;

public class CuestionarioBuroAction extends AperturaBaseAction {

	private BuroManejador buroManejador = new BuroManejador();
	private DatosGeneralesManejador datosGeneralesManejador = new DatosGeneralesManejador();

	@Override
	protected void preOperacion(AperturaBaseForm aperturaBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) {
		CuestionarioBuroForm cuestionarioBuroForm = (CuestionarioBuroForm) aperturaBaseForm;
		cuestionarioBuroForm.setAction("/CuestionarioBuroAv.do");
		obtenerParametrosDelContexto(cuestionarioBuroForm, session);
	}

	@Override
	protected void ejecutarOperacion(AperturaBaseForm aperturaBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws Exception {
		String forward = "EXITO";
		CuestionarioBuroForm cuestionarioBuroForm = (CuestionarioBuroForm) aperturaBaseForm;

		// Datos de la persona fisica
		cuestionarioBuroForm.setPersonaFisica(buroManejador.getPersonaFisicaById(Long.valueOf(cuestionarioBuroForm.getIdPersona())));

		switch (AperturaOperaciones.getIdByDescription((cuestionarioBuroForm.getOp() == null) ? "" : cuestionarioBuroForm.getOp())) {

		case AUTENTICAR:
			AutenticacionBean autenticacionBean = buroManejador.getDatosAutenticacion(cuestionarioBuroForm);

			// INSERTAR REFERENCIAS DE BURO
			buroManejador.insertaRefBuro(cuestionarioBuroForm);
			// ENVIAR Y GUARDAR CONSULTA A BURO
			ConsultaBuro consultaBuro = new ConsultaBuro();
			try {				
				RegistroTiempos tiempo = new RegistroTiempos("AUTENTICAR_BURO_ENLINEA","SOCKET");

				String condicionalTime_out = ParametrosSistema.obtenerValor(IndiceParametros.CONDICIONAL_TIME_OUT_BURO_CREDITO);
				String time_out = ParametrosSistema.obtenerValor(IndiceParametros.TIME_OUT_BURO_CREDITO);
			    
				consultaBuro.enviarConsultaAutenticacion(autenticacionBean,condicionalTime_out,time_out);
				
				tiempo.imprimir();
				buroManejador.guardarConsultaBuro(cuestionarioBuroForm, consultaBuro,BuroConstantes.FormaAutenticacion.EN_LINEA.getId());
			} catch (FinanMadridException fme) {
				throw fme;
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "Enviando consulta (en Línea) a socket de BC, " + e.getMessage());
				throw new FinanMadridException("error.general", "Consultando BC, " + e.getMessage());
			} finally {
				buroManejador.buscarReferenciasBuro(cuestionarioBuroForm);

				// Obtener autenticación de persona
				cuestionarioBuroForm.setBuroAutenticado(buroManejador.buscarAutenticacion(cuestionarioBuroForm));

				cuestionarioBuroForm.setForward("EXITO");
			}
			break;
		case DOCUMENTO:
			Logger.log(Logger.INFO, "USUARIO: " + cuestionarioBuroForm.getUser().getUsuario() + " FECHA: " + new java.util.Date() + " CuestionarioBuroAction - Titular.");

			SolicitudBuroFaxBean bean = new SolicitudBuroFaxBean();
			bean.setIdPersona((String) session.getAttribute("idPersonaAval"));
			bean.setIdProsOper((String) session.getAttribute("idProsOper"));
			bean.setRol("2");
			BuroManejador manejador = new BuroManejador();
			manejador.solFaxBuro(bean);
			session.setAttribute("solBuroFax", bean);
			forward = "DOCUMENTO";
		default:
			cuestionarioBuroForm.resetValues();
		}

		// Obtener referencias buro de credito
		buroManejador.buscarReferenciasBuro(cuestionarioBuroForm);

		// Obtener autenticación de persona
		cuestionarioBuroForm.setBuroAutenticado(buroManejador.buscarAutenticacion(cuestionarioBuroForm));

		cuestionarioBuroForm.setForward(forward);

	}

	@Override
	protected void postOperacion(AperturaBaseForm aperturaBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws Exception {
		CuestionarioBuroForm cuestionarioBuroForm = (CuestionarioBuroForm) aperturaBaseForm;

		asignarVariablesAContexto(cuestionarioBuroForm, session, request);
		construirMenus(cuestionarioBuroForm, session, request);
	}

	/**
	 * Obtiene del contexto los parametros necesarios para el funcinamiento de
	 * las diferentes operaciones
	 * 
	 * @param menuAccionistasForm
	 * @param session
	 */
	private void obtenerParametrosDelContexto(CuestionarioBuroForm cuestionarioBuroForm, HttpSession session) {
		cuestionarioBuroForm.setIdProsOper((String) session.getAttribute("idProsOper"));
		cuestionarioBuroForm.setIdPersona((String) session.getAttribute("idPersonaAval"));
		cuestionarioBuroForm.setTipoPersona("1");

		cuestionarioBuroForm.setProspectoOperacion(datosGeneralesManejador.getProspectoOperacionesById(Parser.mkLong(cuestionarioBuroForm.getIdProsOper())));
		if (Str.tieneValor(cuestionarioBuroForm.getIdPersona())) {
			cuestionarioBuroForm.setPersonaFisica(datosGeneralesManejador.getPersonaFisicaById(Parser.mkLong(cuestionarioBuroForm.getIdPersona())));
		}

		cuestionarioBuroForm.setIdRol(Rol.AVAL.getId());

	}

	private void asignarVariablesAContexto(CuestionarioBuroForm cuestionarioBuroForm, HttpSession session, HttpServletRequest request) {
	}

	/**
	 * Construye menu y submenu
	 * 
	 * @param datosGeneralesForm
	 * @param session
	 * @param request
	 */
	private void construirMenus(CuestionarioBuroForm cuestionarioBuroForm, HttpSession session, HttpServletRequest request) {
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(Parser.mkLong(cuestionarioBuroForm.getIdProsOper()), Parser.mkLong(cuestionarioBuroForm.getIdPersona()), "cuestionarioBuroAv", request.getContextPath(), (String) session.getAttribute("TipoPersona")));
		session.setAttribute("subMenu", menuManejador.subMenuFisicaAval(Parser.mkLong(cuestionarioBuroForm.getIdProsOper()), Parser.mkLong(cuestionarioBuroForm.getIdPersona()), request.getContextPath(), "cuestionarioBuroAv"));
	}
}
