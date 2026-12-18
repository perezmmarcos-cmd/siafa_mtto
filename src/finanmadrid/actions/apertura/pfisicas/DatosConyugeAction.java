package finanmadrid.actions.apertura.pfisicas;

import hildebrando.framework.util.CalcularRFC;

import java.text.SimpleDateFormat;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.apertura.AperturaBaseManejador;
import finanmadrid.dominio.apertura.DatosConyugeManejador;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.dominio.procesos.autorizaciones.ProcesosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pfisicas.DatosConyugeForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class DatosConyugeAction extends SiafaBaseAction{
	private DatosConyugeManejador datosConyugeManejador = new DatosConyugeManejador();
	private AperturaBaseManejador aperturaBaseManejador = new AperturaBaseManejador();
	private ProcesosService asignacionSolicitudesManejador;

	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response)throws ValidationException, FinanMadridException, Exception {
		ActionErrors errores = new ActionErrors();
		datosConyugeManejador.getCatalogaError().setErrores(errores);
		DatosConyugeForm forma = (DatosConyugeForm) baseForm;		
		forma.setIdProsOper((String) session.getAttribute("idProsOper"));
		forma.setIdPersona((String) session.getAttribute("idPersona"));
		request.setAttribute("formaConyuge", forma);		
		forma.setProspectoOperacion(aperturaBaseManejador.getProspectoOperacionesById(Parser.mkLong(forma.getIdProsOper())));
		if(forma.getProspectoOperacion() == null)
			return;
		if (forma.getOp() != null) {			
			if (forma.getOp().equals("Alta")){
				datosConyugeManejador.inserta(forma);
				//Verifica y Actualiza el Estatus de la Operacion
//				StatusOperManejador stManage = new StatusOperManejador();
//				stManage.verificaOperacion(Parser.mkLong((String)session.getAttribute("idProsOper")),forma.getIdUsr());
			}
			else if(forma.getOp().equals("RFC")){
				SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yy");
				SimpleDateFormat fecha = new SimpleDateFormat("dd/MM/yyyy");
				try{
					forma.setTxtRFC(CalcularRFC.calcularRFC(
						forma.getTxtNombre(), 
						forma.getTxtPaterno(), 
						forma.getTxtMaterno(), 
						sFormat.format(fecha.parse(forma.getTxtFechaNacimiento()))
						));
				}catch( Exception e){}
			}
		}else{
			datosConyugeManejador.carga(forma);			
		}
		
		
		Long estatusFinal = SiafaConstantes.CERO_LONG;
		if(forma.getIdProsOper() != null) {
			if(!"".equals(forma.getIdProsOper())) {
				ProspectoOperaciones prospectoOperacionesFinal = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
				estatusFinal = prospectoOperacionesFinal.getCatStatusOperacion().getCveStatus();
				asignarFechaAutorizaciones(Parser.mkLong(forma.getIdProsOper()), null, estatusFinal);
			}
		}
		
		
		CatalogosManejador cat= new CatalogosManejador(); 
		forma.setListaProfesion(cat.mkProfe());
		forma.setListaGiro(cat.mkActivs());
		forma.setListaTipoContrato(cat.mkContras());
		
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("fNow",datosConyugeManejador.getNowDate());	    
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(Parser.mkLong(forma.getIdProsOper()), Parser.mkLong(forma.getIdPersona()), "datosConyuge", request.getContextPath(),(String) session.getAttribute("TipoPersona")));
		session.setAttribute("subMenu",menuManejador.subMenuFisica(Parser.mkLong(forma.getIdProsOper()),Parser.mkLong(forma.getIdPersona()),request.getContextPath(),"datosConyuge"));	
		
	}
	private void asignarFechaAutorizaciones(Long idProsOper, Long estatusAnterior, Long estatusActual)  throws FinanMadridException{
		try {
					if(EstatusOperacion.INGRESADA.getClave().equals(estatusActual) || EstatusOperacion.RECONCIDERAR.getClave().equals(estatusActual)  ) {
							CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_ASIGNACION_INDIVIDUAL);
							if("ACTIVO".equals(catParametros.getValor())) {
								asignacionSolicitudesManejador.guardarAsignacionDeSolicitudesProcessDetalle(idProsOper);	
							}
					}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error setearNumeroCuentaAgencia");
		}
	}
	

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}
	
	public void setAsignacionSolicitudesManejador( ProcesosService asignacionSolicitudesManejador) {
		this.asignacionSolicitudesManejador = asignacionSolicitudesManejador;
	}
}
