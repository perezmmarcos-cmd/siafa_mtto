package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.ActividadEmpresarialForm;
import finanmadrid.persistencia.enums.TipoPersonaFisica;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.servicios.FilterService;

public class ActividadEmpresarialAutorizaAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(ActividadEmpresarialAutorizaAction.class);
	protected FilterService filterService;
	private CreditoService creditoManejador;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ActividadEmpresarialForm forma =  (ActividadEmpresarialForm) baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de ActividadEmpresarialAutorizaAction...");		
		
		if("guardarTitular".equals(forma.getOp())){
			
		  RegistroTiempos tiempo = new RegistroTiempos("AE_AUTORIZACIONES_TITULAR","GUARDAR");
		  tiempo.start();

		  
		  
		  ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",  forma.getIdProsOper());
		  if(EstatusOperacion.PARCIAL.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
				  EstatusOperacion.INGRESADA.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())  ||
				  	EstatusOperacion.APROBADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
				  		EstatusOperacion.RECHAZADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
				  			EstatusOperacion.RECONCIDERAR.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
				  				EstatusOperacion.CONDICIONADA.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) || 
									EstatusOperacion.PRE_APROBADA.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())) {
			  VwClientesProspecto vwClientesProspecto =(VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? and tp = 1 ",  forma.getIdProsOper());
			  if(vwClientesProspecto != null) {
					  
					  if(TipoPersonaFisica.PF.getId().toString().equals(forma.getIsActividadEmpresarial())) {
						  creditoManejador.guardarTipoPersonaFisica(vwClientesProspecto.getIdPersona(), TipoPersonaFisica.PF.getId(),Parser.mkLong(forma.getCboDescBanxico()),forma.getIdProsOper());
						  forma.setMensaje("Se guardo el tipo de persona para titular, favor de notificar al asesor comercial que debe volver a cotizar");

					  }else if(TipoPersonaFisica.PFAE.getId().toString().equals(forma.getIsActividadEmpresarial())) {
						  creditoManejador.guardarTipoPersonaFisica(vwClientesProspecto.getIdPersona(), TipoPersonaFisica.PFAE.getId(),Parser.mkLong(forma.getCboDescBanxico()), forma.getIdProsOper());
						  forma.setMensaje("Se guardo el tipo de persona para titular, favor de notificar al asesor comercial que debe volver a cotizar");
					  }

			  }else {
				  forma.setMensaje("No es una persona fisica");
			  }
			  
			  
		  }else {
			  forma.setMensaje("La solicitud no es parcial,ingresada,aprobado,rechazado,reconciderar,condicionada,preaprobada");
		  }
		  

		  
		  
		  
		  tiempo.imprimir();
			  
		}else if("guardarAval".equals(forma.getOp())){
			
			  RegistroTiempos tiempo = new RegistroTiempos("AE_AUTORIZACIONES_AVAL","GUARDAR");
			  tiempo.start();

			  List<VwConsultaAvales> vwAvalesProspectoList = ((List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
						, "id.idProsOper = ? and id.statusActivo = 'S' and id.tipoPersona = 1 order by id.idPersona asc  ",forma.getIdProsOper()));
			  
			  
			  if(!vwAvalesProspectoList.isEmpty()) {
				  
				  for (VwConsultaAvales vwConsultaAvales : vwAvalesProspectoList) {
					  if(vwConsultaAvales != null) {
							  
							  if(TipoPersonaFisica.PF.getId().toString().equals(forma.getIsActividadEmpresarial())) {
								  creditoManejador.guardarTipoPersonaFisica(vwConsultaAvales.getId().getIdPersona(), TipoPersonaFisica.PF.getId(),Parser.mkLong(forma.getCboDescBanxico()),forma.getIdProsOper());
								  forma.setMensaje("Se guardo el tipo de persona para aval");

							  }else if(TipoPersonaFisica.PFAE.getId().toString().equals(forma.getIsActividadEmpresarial())) {
								  creditoManejador.guardarTipoPersonaFisica(vwConsultaAvales.getId().getIdPersona(), TipoPersonaFisica.PFAE.getId(),Parser.mkLong(forma.getCboDescBanxico()),forma.getIdProsOper());
								  forma.setMensaje("Se guardo el tipo de persona para aval");

							  }
							  
					  }else {
						  forma.setMensaje("No es una persona fisica");
					  }
				  }				  
				  
			  }else {
				  forma.setMensaje("No es una persona fisica");
			  }

			  tiempo.imprimir();
				  
			}
	}
	


	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		ActividadEmpresarialForm forma =  (ActividadEmpresarialForm) baseForm;
		
		VwClientesProspecto vwClientesProspecto =(VwClientesProspecto)siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
		forma.setNombreCliente((vwClientesProspecto.getNombreCompletoN()==null?"":vwClientesProspecto.getNombreCompletoN()));
		forma.setIdProsOper((vwClientesProspecto.getProspectoOperaciones()==null?0:vwClientesProspecto.getProspectoOperaciones().getIdProsOper()));

		String actividadTitular = "";
		String actividadAval = "";
		
		String empleoTitular = "";
		String empleoAval = "";
		
		Fisicas fisicas =(Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ?",  vwClientesProspecto.getIdPersona());
		  
		  if(fisicas != null) {
			  if(TipoPersonaFisica.PF.getId().equals(fisicas.getActividad())) {
				  actividadTitular = "Fisica Normal";
			  
			  }else if(TipoPersonaFisica.PFAE.getId().equals(fisicas.getActividad())) {
				  actividadTitular = "Fisica AE";
				  
				  String ramoT = "";
				  String actividadT =  "";
				  if(fisicas.getCatClavesBanxico() != null) {
					  if(fisicas.getCatClavesBanxico().getCatTiposBanxico() != null) {
						  if(fisicas.getCatClavesBanxico().getCatTiposBanxico().getTipoBanxico() != null) {
							  ramoT = fisicas.getCatClavesBanxico().getCatTiposBanxico().getTipoBanxico();
						  }
					  }
				  }
				  
				  if(fisicas.getCatClavesBanxico() != null) {
					  if(fisicas.getCatClavesBanxico().getNombreBanxico() != null) {
						  actividadT = fisicas.getCatClavesBanxico().getNombreBanxico();
					  }
				  }
				  
				  empleoTitular = " Ramo: "+ramoT +", Actividad: "+actividadT;
 
			  }
		  }
		  forma.setInformacionActividadTitular("- "+actividadTitular+" : "+empleoTitular);
		  
		
		@SuppressWarnings("unchecked")
		List<VwConsultaAvales> vwAvalesProspectoList = ((List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
					, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",forma.getIdProsOper()));
		
		  if(!vwAvalesProspectoList.isEmpty()) {
			  for (VwConsultaAvales vwConsultaAvales : vwAvalesProspectoList) {
				  
				  forma.setNombreAval((vwConsultaAvales.getId().getNombre()==null?"":vwConsultaAvales.getId().getNombre()));
				  
					Fisicas fisicasAval =(Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ?",  vwConsultaAvales.getId().getIdPersona());
					  if(fisicasAval != null) {
						  if(TipoPersonaFisica.PF.getId().equals(fisicasAval.getActividad())) {
							  actividadAval = "Fisica Normal";
						  
						  }else if(TipoPersonaFisica.PFAE.getId().equals(fisicasAval.getActividad())) {
							  actividadAval = "Fisica AE";
							  
							  String ramoA = "";
							  String actividadA =  "";
							  if(fisicasAval.getCatClavesBanxico() != null) {
								  if(fisicasAval.getCatClavesBanxico().getCatTiposBanxico() != null) {
									  if(fisicasAval.getCatClavesBanxico().getCatTiposBanxico().getTipoBanxico() != null) {
										  ramoA = fisicasAval.getCatClavesBanxico().getCatTiposBanxico().getTipoBanxico();
									  }
								  }
							  }
							  
							  if(fisicasAval.getCatClavesBanxico() != null) {
								  if(fisicasAval.getCatClavesBanxico().getNombreBanxico() != null) {
									  actividadA = fisicasAval.getCatClavesBanxico().getNombreBanxico();
								  }
							  }
							  
							  empleoAval = " Ramo: "+ramoA +", Actividad: "+actividadA;

						  }
					  }
			  }
			  
		  }
		  forma.setInformacionActividadAval("- "+actividadAval+" : "+empleoAval);
		  
		  
		  
		  
	}


	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
		ActividadEmpresarialForm forma =  (ActividadEmpresarialForm) baseForm;
		
		CatalogosManejador cat= new CatalogosManejador();
		
		if(Parser.isCad(forma.getCboRamoBanxico())) 
		{
			forma.setListRamoBanxico(cat.mkTipoBanxico());
			forma.setListDescBanxico(cat.mkDescBanxico(Parser.mkLong(forma.getCboRamoBanxico())));
		} else {
			forma.setListRamoBanxico(cat.mkTipoBanxico());
			forma.setListDescBanxico(new ArrayList());
		}
		
	}

	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
