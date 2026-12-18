package finanmadrid.actions.apertura.consultas;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ComprobantesDomicilioForm;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.servicios.FilterService;

public class ComprobantesDomicilioAction extends MenuSiafaAction {
	
	@SuppressWarnings("unused")
	private FilterService filterService;
	
	
	@Override
	protected void init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		@SuppressWarnings("unused")
		ComprobantesDomicilioForm forma = (ComprobantesDomicilioForm) form;
		
	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ComprobantesDomicilioForm forma = (ComprobantesDomicilioForm) form;
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
			if(vwClientesProspecto != null){
				forma.setNombreTitular(vwClientesProspecto.getNombreCompletoN());
	        }
		
		Long conteo = SiafaConstantes.CERO_LONG; 	
		List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
				, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc ",Parser.mkLong(forma.getIdProsOper()));
		if(!vwAvalesProspectoList.isEmpty()){
			for (VwConsultaAvales element : vwAvalesProspectoList) {
				if(element.getId().getIdPersona() != null){
					if(SiafaConstantes.UNO_LONG.equals(Parser.mkLong(element.getId().getTipoPersona()))){
						conteo++;
						if(SiafaConstantes.UNO_LONG.equals(conteo)){
							forma.setNombreAval1(element.getId().getNombre());
						}
						if(SiafaConstantes.DOS_LONG.equals(conteo)){
							forma.setNombreAval2(element.getId().getNombre());
						}
					}
				}
			}
		}
		

		  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", new Long (forma.getIdProsOper()));
		  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ?  ", prospecto.getId().getIdAccesorio());
		  if(prospectosFisicos != null){
			  forma.setComboComprobanteTitular(prospectosFisicos.getIdTipoComprobanteDomicilioTitular()); 
			  forma.setComboComprobanteAval1(prospectosFisicos.getIdTipoComprobanteDomicilioAval1());
			  forma.setComboComprobanteAval2(prospectosFisicos.getIdTipoComprobanteDomicilioAval2());
		  }
	}
	
	@SuppressWarnings("unchecked")
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		ComprobantesDomicilioForm forma = (ComprobantesDomicilioForm) form;
		
		if("guardarComprobanteTitular".equals(forma.getSubOp())){
			  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", new Long (forma.getIdProsOper()));
			  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ?  ", prospecto.getId().getIdAccesorio());
			  if(prospectosFisicos != null){
				  prospectosFisicos.setIdTipoComprobanteDomicilioTitular(forma.getComboComprobanteTitular());
				  siafaManejador.guardar(prospectosFisicos);
				  forma.setMensajeExitoProceso("Se guardo/actualizo correctamente el tipo comprobante de domicilio del TITULAR...");
			  }
			
		} else if("guardarComprobanteAval1".equals(forma.getSubOp())){
				
				Long conteo = SiafaConstantes.CERO_LONG; 	
				List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
						, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",Parser.mkLong(forma.getIdProsOper()));
				if(!vwAvalesProspectoList.isEmpty()){
					for (VwConsultaAvales element : vwAvalesProspectoList) {
						if(element.getId().getIdPersona() != null){
							if(SiafaConstantes.UNO_LONG.equals(Parser.mkLong(element.getId().getTipoPersona()))){
								conteo++;
								if(SiafaConstantes.UNO_LONG.equals(conteo)){

									  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", new Long (forma.getIdProsOper()));
									  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ?  ", prospecto.getId().getIdAccesorio());
									  if(prospectosFisicos != null){
										  prospectosFisicos.setIdTipoComprobanteDomicilioAval1(forma.getComboComprobanteAval1());
										  siafaManejador.guardar(prospectosFisicos);
										  forma.setMensajeExitoProceso("Se guardo/actualizo correctamente el tipo comprobante de domicilio del AVAL 1...");
									  }
									
								}
								
							}
						}
					}
				}
						  
			}else if("guardarComprobanteAval2".equals(forma.getSubOp())){
				
				Long conteo = SiafaConstantes.CERO_LONG; 	
				List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
						, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",Parser.mkLong(forma.getIdProsOper()));
				if(!vwAvalesProspectoList.isEmpty()){
					for (VwConsultaAvales element : vwAvalesProspectoList) {
						if(element.getId().getIdPersona() != null){
							if(SiafaConstantes.UNO_LONG.equals(Parser.mkLong(element.getId().getTipoPersona()))){
								conteo++;
								if(SiafaConstantes.DOS_LONG.equals(conteo)){

									  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", new Long (forma.getIdProsOper()));
									  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ?  ", prospecto.getId().getIdAccesorio());
									  if(prospectosFisicos != null){
										  prospectosFisicos.setIdTipoComprobanteDomicilioAval2(forma.getComboComprobanteAval2());
										  siafaManejador.guardar(prospectosFisicos);
										  forma.setMensajeExitoProceso("Se guardo/actualizo correctamente el tipo comprobante de domicilio del AVAL 2...");
									  }
									
								}
							}
						}
					}
				}
				  
			}
		}
		

	

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	


	
}
