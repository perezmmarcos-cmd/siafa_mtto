package finanmadrid.actions.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.consultas.ReferenciaPagosSTPService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.ReferenciaPagosSTPForm;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosStp;
import finanmadrid.persistencia.pojo.reportes.cobros.panel.RptContratoReferenciaPanel;
import finanmadrid.persistencia.pojo.reportes.cobros.referenciaStp.RptContratoReferenciaStp;
public class ReferenciaPagosSTPAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ReferenciaPagosSTPAction.class);

	private ReferenciaPagosSTPService referenciaPagosSTPManejador;
	  
	@SuppressWarnings("unchecked")
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		ReferenciaPagosSTPForm forma = (ReferenciaPagosSTPForm) form;
		log.info(forma.getUser().getUsuario()+": Consultando...");
		
		if("Bancoppel".equals(forma.getSubOp())){
			List <RptContratoReferenciaStp> lista =referenciaPagosSTPManejador.consultarHistoricoReferencias();
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			String encabezado="PROPIETARIO,producto,solicicitud, CONTRATO,FECHA_ACTIVACION,TIPO_CARTERA,TITULAR,REFERENCIA_STP,REFERENCIA_STP_BANCOPPEL";
			try {
				generadorExcel.generarArchivoCsv(encabezado,Archivos.REFERENCIAS_STP, 
						response, lista);
			} catch (ArchivoException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		if("Panel".equals(forma.getSubOp())){
			List <RptContratoReferenciaPanel> lista =referenciaPagosSTPManejador.consultarHistoricoCtasPanel();
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			String encabezado="PROPIETARIO,producto,Solicitud,CONTRATO,FECHA_ACTIVACION,TIPO_CARTERA,TITULAR,CLABE,CONTRATO_PANEL";
			try {
				generadorExcel.generarArchivoCsv(encabezado,Archivos.REFERENCIAS_STP, 
						response, lista);
			} catch (ArchivoException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		
	}

	
	@Override
	protected void init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		ReferenciaPagosSTPForm forma = (ReferenciaPagosSTPForm) form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Reverso Detalle Amortización..");

		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla Reverso Detalle Amortización, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}

	
	}

	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		ReferenciaPagosSTPForm forma = (ReferenciaPagosSTPForm) form;
		try {
			String referencia = null;
			
			List <Operaciones> lstOp = new ArrayList<Operaciones>();
			
			lstOp = (List<Operaciones>) getSiafaManejador().findByWhere("fmatfTCatEstatusCartera.idEstatusCartera = 1 AND prospectoOperaciones.catStatusOperacion.cveStatus =7", Operaciones.class);

			Long idOpera = 0L;
//			for(int i = 0; i<=29999;i++ ) {
			for (Operaciones op: lstOp) {
				
				referencia = referenciaPagosSTPManejador.generarReferencia();
				if(referencia.length()==18) {
					
					Integer institucion=new Integer(referencia.substring(0,3));
					Integer plaza=new Integer(referencia.substring(3,6));
					Integer cuenta1=new Integer(referencia.substring(6,13));
					Integer cuenta2=new Integer(referencia.substring(13,17));
					
					Integer dv=new Integer(referencia.substring(referencia.length()-1));
					
					System.out.println("Referencia:" + referencia);
					FmatfTReferenciasPagosStp referenciaStp = new FmatfTReferenciasPagosStp(op.getIdOper(), institucion, plaza, cuenta1, cuenta2, dv,referencia);
					getSiafaManejador().guardar(referenciaStp);
					idOpera++;
				}
			}
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Reverso Detalle Amortización..");

		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla Reverso Detalle Amortización, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}

	
	}
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
	}


	public void setReferenciaPagosSTPManejador(ReferenciaPagosSTPService referenciaPagosSTPManejador) {
		this.referenciaPagosSTPManejador = referenciaPagosSTPManejador;
	}



	
}
