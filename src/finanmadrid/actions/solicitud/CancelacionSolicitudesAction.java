package finanmadrid.actions.solicitud;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.beans.solicitud.DatosCancelacionBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.solicitud.CancelacionSolicitudesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.solicitud.CancelacionSolicitudesForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;

public class CancelacionSolicitudesAction  extends MenuSiafaAction {
	private static final Log log = LogFactory.getLog(CancelacionSolicitudesAction.class);
	private CancelacionSolicitudesService cancelacionSolicitudesManejador;

	@Override
	public void cancelar(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		 CancelacionSolicitudesForm forma = (CancelacionSolicitudesForm)form; 
		 log.info(forma.getUsr()+": cancelaciones masivas...");
		
		 RegistroTiempos tiempo = new RegistroTiempos("CANCELAR_MASIVAS_MANUAL","ACTUALIZAR");
		 tiempo.start();
		 
		 List<DatosCancelacionBean> subLista = new ArrayList<DatosCancelacionBean>();
		 List <DatosCancelacionBean> lista = new ArrayList<DatosCancelacionBean>();
		 forma.setListaSolicitudes(cancelacionSolicitudesManejador.consultaSolicitudes());
		 lista = forma.getListaSolicitudes();
			
		 StringBuffer listaSolicitudes = new StringBuffer();
		 int numSolicitudes= 0;
		 
		 subLista = lista.subList(0, Math.min(lista.size(), 999));
		 
		 for(DatosCancelacionBean elemento : subLista){
			 if(elemento.getCancela()!= null && elemento.getCancela() != ""){
				 if(listaSolicitudes.length()==0)
					 listaSolicitudes.append(elemento.getCancela());
				 else
					 listaSolicitudes.append("," + elemento.getCancela());
				 numSolicitudes++;
			 }
		 }
	 
		 cancelacionSolicitudesManejador.cancelaSolicitudes(listaSolicitudes.toString());
		 cancelacionSolicitudesManejador.guardarBitacoraExpedientes(forma.getIdUsr(),subLista);
			
		forma.setMessageGral("Se procesaron " + String.valueOf(numSolicitudes) + " Registros");
		forma.setListaSolicitudes(cancelacionSolicitudesManejador.consultaSolicitudes());
		forma.setNumReg(String.valueOf(forma.getListaSolicitudes().size()));
		request.setAttribute("listaSolicitudes", forma.getListaSolicitudes());
		
		tiempo.detener();
		tiempo.imprimir();
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException {
		CancelacionSolicitudesForm forma = (CancelacionSolicitudesForm)form; 
		log.info(forma.getUsr()+": inicializar cancelaciones...");
		
		 RegistroTiempos tiempo = new RegistroTiempos("CONSULTAR_MASIVAS","CONSULTAR");
		 tiempo.start();
		
		forma.setVisible("INACTIVO");
		@SuppressWarnings("unchecked")
		List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
		if(!consultalist.isEmpty()){
			for (RelUsuarioPerfiles element : consultalist) {
				if(SiafaConstantes.PERFIL_GERENTE_CREDITO.equals(element.getId().getCatPerfiles().getCvePerfil()) || 
						SiafaConstantes.PERFIL_ADMINISTRADOR.equals(element.getId().getCatPerfiles().getCvePerfil())) {
				
					forma.setVisible("ACTIVO");
					forma.setListaSolicitudes(cancelacionSolicitudesManejador.consultaSolicitudes());
					forma.setNumReg(String.valueOf(forma.getListaSolicitudes().size()));
					request.setAttribute("listaSolicitudes", forma.getListaSolicitudes());
				}else {
					forma.setMessageGral("No es un perfil autorizado para cancelar solicitudes");
				}
			}
		}
		
		CatParametros catParametrosDiasImpreso = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.DIAS_CANCELACION_IMPRESOS);
		CatParametros catParametrosMesesAprobado = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.MESES_CANCELACION_APROBADAS);
		CatParametros catParametrosMesesParcial = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.MESES_CANCELACION_PARCIALES);
		
		Calendar calendarAprobadas = Calendar.getInstance();
        calendarAprobadas.set(Calendar.DAY_OF_MONTH, 1);
        SimpleDateFormat sdfAprobadas = new SimpleDateFormat("dd/MM/yyyy");
        String fechaFormateadaAprobadas = sdfAprobadas.format(calendarAprobadas.getTime());
        Date fechaDiaUno = Parser.mkDate(fechaFormateadaAprobadas);
        Date fechaRecorridaAprobadas = Parser.obtenerFechaRestandoOsumandoMeses(fechaDiaUno,- Integer.valueOf(catParametrosMesesAprobado.getValor())  );
        
		Calendar calendarParciales = Calendar.getInstance();
        calendarParciales.set(Calendar.DAY_OF_MONTH, 15);
        SimpleDateFormat sdfParciales = new SimpleDateFormat("dd/MM/yyyy");
        String fechaFormateadaParciales = sdfParciales.format(calendarParciales.getTime());
        Date fechaDiaUnoParciales = Parser.mkDate(fechaFormateadaParciales);
        Date fechaRecorridaParciales = Parser.obtenerFechaRestandoOsumandoMeses(fechaDiaUnoParciales,-Integer.valueOf(catParametrosMesesParcial.getValor()));
        
		forma.setDiasImpreso("REGLA 1: Para los impresos se resta la fecha firma con el dia de hoy, si se cumplen: "+catParametrosDiasImpreso.getValor()+" dias se cancelaran");
		forma.setMesesAprobado("REGLA 2: Solicitudes Aprobadas, Reconsideradas, Ingresadas, Condicionadas y Pre-Aprobadas  con fecha de entrada menores a: "+Parser.shDate(fechaRecorridaAprobadas)+ " se cancelan ");
		forma.setMesesParcial("REGLA 3: Solicitudes Parciales con fecha de entrada menores a: "+Parser.shDate(fechaRecorridaParciales)+ " se cancelan ");
		
		tiempo.detener();
		tiempo.imprimir();
	}
	
	@Override
	public void init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException {
	}
	
	public void setCancelacionSolicitudesManejador(
			CancelacionSolicitudesService cancelacionSolicitudesManejador) {
		this.cancelacionSolicitudesManejador = cancelacionSolicitudesManejador;
	}
	
}
