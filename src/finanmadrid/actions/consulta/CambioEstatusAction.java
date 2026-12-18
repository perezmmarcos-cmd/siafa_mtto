
package finanmadrid.actions.consulta;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.beans.PersonaBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.consultas.CriteriosConsultaService;
import finanmadrid.dominio.procesos.CambioEstatusService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.CambioEstatusForm;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlUsuarioCriteriosConsulta;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CambioEstatusAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(CambioEstatusAction.class);

	private CambioEstatusService cambioEstatusManejador;
	private CriteriosConsultaService criteriosConsultaManejador;
	
	/**
	 * Consulta de información
	 * 
	 */
	public void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		CambioEstatusForm forma = (CambioEstatusForm) form;
			log.info(forma.getUsr() +": Consultando a Pantalla de Cambio de Estatus..");
			if ("individual".equals(forma.getSubOp())) {
				cargarDatosCliente(forma);
				
			} else if ("lista".equals(forma.getSubOp())) {
				
				List<SqlUsuarioCriteriosConsulta> lista = (List<SqlUsuarioCriteriosConsulta>) criteriosConsultaManejador.consultarXusurio(obtenerPersona(forma), Rol.TITULAR, forma.getTxtContrato(), Parser.mkLong(forma.getCboStatus()), null, null, null,"",null,null);			
				forma.setConsultaLista(lista);
			}
	}
	
	/**
	 * Actualizacion del estatus en prospecto_operaciones y Fmatf_T_Bitacora_Txns
	 * 
	 */
	public void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		CambioEstatusForm forma = (CambioEstatusForm) form;
		log.info(forma.getUsr() +": Actualizando en Pantalla de Cambio de Estatus..");
		cambioEstatusManejador.guardarEstatus(new Long(forma.getIdProsOper()), new Long(forma.getCboStatus()), forma.getIdUsr());
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","El nuevo estatus"));
	}	
	
	
	private void cargarDatosCliente(CambioEstatusForm forma)throws FinanMadridException, ValidationException {
		try {
			Operaciones operaciones =(Operaciones)getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
			ProspectoOperaciones ProspectoOperaciones =(ProspectoOperaciones)getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
			Prospecto prospecto =(Prospecto)getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio in (4,9) and id.catRoles.idRol = 1 and statusActivo = 'S' ", new Long(forma.getIdProsOper()));
			
			if(operaciones.getFolioCancelacionPoliza() != null){
				if(new Long(2L).equals(ProspectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker())){
					forma.setTxtFolioCancelacionPoliza("Folio de cancelación de póliza: "+operaciones.getFolioCancelacionPoliza());
				}
			}
			
			if(TipoAccesorio.PROSPECTO_FISICO.getIdLong().equals(prospecto.getId().getCatAccesorios().getTipoAccesorio())){
				Fisicas fisicas =(Fisicas)getSiafaManejador().findUniqueByProperties(Fisicas.class, "idPersona = ? ", prospecto.getId().getIdPersona());
				forma.setTxtMaternoCli(fisicas.getMaterno());
				forma.setTxtPaternoCli(fisicas.getPaterno());
				forma.setTxtNombreCli(fisicas.getNombre());

			}else if(TipoAccesorio.PROSPECTOS_MORALES.getIdLong().equals(prospecto.getId().getCatAccesorios().getTipoAccesorio())){
				Morales morales =(Morales)getSiafaManejador().findUniqueByProperties(Morales.class, "idPersona = ? ", prospecto.getId().getIdPersona());
				forma.setTxtMaternoCli("");
				forma.setTxtPaternoCli("");
				forma.setTxtNombreCli(morales.getRazonSocial());

			}
				forma.setTxtContrato(operaciones.getNumeroContrato());
				forma.setTxtRfcCli(ProspectoOperaciones.getRfc());
				forma.setCboStatus(ProspectoOperaciones.getCatStatusOperacion().getCveStatus().toString());
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargarDatosCliente.");
		}
	} 
	
	private PersonaBean obtenerPersona(CambioEstatusForm fr) {
		
		PersonaBean persona = new PersonaBean();
		
		if (Parser.isCad(fr.getTxtRfcCli())) {
			persona.setRfc(fr.getTxtRfcCli());
		}
		if (Parser.isCad(fr.getTxtNombreCli())) {
			persona.setNombre(fr.getTxtNombreCli());
		}
		if (Parser.isCad(fr.getTxtPaternoCli())) {		
			persona.setPaterno(fr.getTxtPaternoCli());
		}
		if (Parser.isCad(fr.getTxtMaternoCli())) {		
			persona.setMaterno(fr.getTxtMaternoCli());
		}
		return persona;
	}
	

	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CambioEstatusForm forma = (CambioEstatusForm) form;
		
		forma.getTipoEstatusLista().addAll((List<CatStatusOperacion>)getCatalogosService().findCatalog(CatStatusOperacion.class, Order.asc("descripcion"), false, "cveStatus"
				, EstatusOperacion.APROBADO.getClave()
				, EstatusOperacion.CONDICIONADA.getClave()
				, EstatusOperacion.FRAUDE_DEL_CLIENTE.getClave()
				, EstatusOperacion.INGRESADA.getClave()
				, EstatusOperacion.PRE_APROBADA.getClave()
				, EstatusOperacion.PAGO_PARCIAL_SINIESTRO.getClave()
				, EstatusOperacion.PARCIAL.getClave()
				, EstatusOperacion.RECHAZADO.getClave()
				, EstatusOperacion.RECONCIDERAR.getClave()
				, EstatusOperacion.VERIFICADA.getClave()
				));
	}
	
	public void setCambioEstatusManejador(CambioEstatusService cambioEstatusManejador) {
		this.cambioEstatusManejador = cambioEstatusManejador;
	}

	public void setCriteriosConsultaManejador(CriteriosConsultaService criteriosConsultaManejador) {
		this.criteriosConsultaManejador = criteriosConsultaManejador;
	}
	
}