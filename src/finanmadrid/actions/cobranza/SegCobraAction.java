package finanmadrid.actions.cobranza;

import java.util.ArrayList;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.AdminUsrService;
import finanmadrid.dominio.cobranza.LlamadasSixbellService;
import finanmadrid.dominio.cobranza.SegCobraService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.SegCobranzaForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLlamadasSix;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlSegCobra;

/**
 * 
 * @author jbaldera seguimiento de la cobranza, administra las operaciones que
 *         estan en la cartera viva, segun los perfiles de los usuarios del
 *         modulo
 */
public class SegCobraAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(SegCobraAction.class);
	private SegCobraService segCobraManejador;
	private AdminUsrService adminUsrManejador;
	private LlamadasSixbellService llamadaSixbellManejador;
	

	/**
	 * 
	 */
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		
	}
	/**
	 * 
	 */
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		SegCobranzaForm forma = (SegCobranzaForm) form;
		if(forma.getOp() == null){
			forma.setTipoCartera(true);
		}
		if (Parser.isCad(forma.getOp())) {
			if (forma.getOp().equals("srchOperas")) {//boton consultar
				
				Long idCartera = Parser.mkLong(forma.getCboCartera());
				Long idEmpresaCobranza = Parser.mkLong(forma.getTxtCobra());
				Long idCobrador = Parser.mkLong(forma.getTxtCobraLt());
				Date fechaGestion = Parser.mkDate(forma.getTxtFecha());	
				forma.getAttPagSeguimiento().updateCurrentPage(request);
				forma.getAttPagSeguimiento().setMaxRows(segCobraManejador.contarSeguimientoCobranza(forma.getTxtContrato(), forma.getTxtCliente(), forma.getTxtPaterno(), forma.getTxtMaterno(), idCartera, idEmpresaCobranza, idCobrador, fechaGestion,  forma.getPendientes(), forma.isTipoCartera()));
				forma.setSeguimientoList(segCobraManejador.consultarSeguimientoCobranza(forma.getTxtContrato(), forma.getTxtCliente(), forma.getTxtPaterno(), forma.getTxtMaterno(), idCartera, idEmpresaCobranza, idCobrador, fechaGestion, forma.getPendientes(), forma.isTipoCartera(), forma.getAttPagSeguimiento().getCurrentIndex(), forma.getAttPagSeguimiento().getPageSize()));

			} else if (forma.getOp().equals("dataOper")) {
				forma.setOp("");
				form.setForward("DOPER");
				
			} else if (forma.getOp().equals("buscaLlamada")) {
				if(forma.getIdOper()==null || forma.getIdOper().length()==0){
					FmatfTBitacoraLlamadasSix llamada = llamadaSixbellManejador.buscaLlamadaBitacora(forma.getUser());
					if(llamada!=null){
						Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperty("numeroContrato", llamada.getNumeroContrato(), Operaciones.class);
						if(operaciones!=null){
							forma.setIdOper(operaciones.getIdOper().toString());
							forma.setIdLlamada(llamada.getIdLlamada());
							request.setAttribute("idOper", forma.getIdOper().toString());
							request.setAttribute("idLlamada", forma.getIdLlamada());
							forma.setOp("");
							form.setForward("DOPER");
						}
					}	
				}else{
					request.setAttribute("idOper", forma.getIdOper().toString());
					request.setAttribute("idLlamada", forma.getIdLlamada().toString());
					forma.setOp("");
					form.setForward("DOPER");
				}
			}
		}else{//entra inicialmente
			log.debug(forma.getUsr() + ": Ingresando a seguimiento cobranza");
			//busca la llamada mas reciente en la bitacora
			FmatfTBitacoraLlamadasSix llamada = llamadaSixbellManejador.buscaLlamadaBitacora(forma.getUser());	
			if(llamada!=null && llamada.getIdLlamada()!=null){
				Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperty("numeroContrato", llamada.getNumeroContrato(), Operaciones.class);
				if(operaciones!=null){
					forma.setIdOperLlamada(operaciones.getIdOper().toString());
					forma.setTxtContrato(llamada.getNumeroContrato());
					forma.setIdLlamada(llamada.getIdLlamada());
					
					throw new FinanMadridException("notificacion.general", "Existe llamada pendiente por calificar. Verificar detalle");
				}
			}
		}
		request.setAttribute("pgLstSegCobra", forma.getLstSegCobra());
	}
	
	/**
	 * 
	 */
	@Override
	protected void postOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		SegCobranzaForm iform = (SegCobranzaForm) form;
		iform.setLstCartes(catalogosService.getCatalogoComoNombreValor(Cartera.class, "idCartera", "descripcion", Order.asc("descripcion")));
		iform.setLstCobras(catalogosService.getCatalogoComoNombreValor(EmpresasCartera.class, "idEmpresaCartera", "nombre", Order.asc("nombre")));
		iform.setLstCobrador(new ArrayList<NombreValor>());
		if (iform.getLstSegCobra() == null) {
			iform.setLstSegCobra(new ArrayList<SqlSegCobra>());
		}
	}

	public void setSegCobraManejador(SegCobraService segCobraManejador) {
		this.segCobraManejador = segCobraManejador;
	}

	public void setAdminUsrManejador(AdminUsrService adminUsrManejador) {
		this.adminUsrManejador = adminUsrManejador;
	}
	
	public void setLlamadaSixbellManejador( LlamadasSixbellService llamadaSixbellManejador) {
		this.llamadaSixbellManejador = llamadaSixbellManejador;
	}

}