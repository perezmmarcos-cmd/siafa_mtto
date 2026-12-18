package finanmadrid.xls.cobranza;

import hildebrando.framework.logging.Logger;

import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessages;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.cobranza.CatalogosCobranzaService;
import finanmadrid.dominio.cobranza.CobranzaRptService;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.CobranzaReporteForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.xls.comun.ComunItems;
@SuppressWarnings("unchecked")
public class RptAccCobraXLS extends SiafaBaseAction{
	private static final long serialVersionUID = 1L;
	private CobranzaRptService cobranzaRptManejador;
	private CatalogosCobranzaService catalogosCobranza;
	private   CatalogosService catalogoManejador;
	
	private FacultadesService facultadesManejador;
	private static String facultad_cartera = "REP_COBRANZA";
	private static String facultad_cobradores = "COBRAN_SUPERVISOR";

	public CatalogosCobranzaService getCatalogosCobranza() {
		return catalogosCobranza;
	}
	public void setCatalogosCobranza(CatalogosCobranzaService catalogosCobranza) {
		this.catalogosCobranza = catalogosCobranza;
	}
	
	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ActionErrors errores = new ActionErrors();
		ActionMessages messages = new ActionMessages();
		CobranzaReporteForm cobranzaReporteForm=(CobranzaReporteForm)form;
		if(Parser.isCad(cobranzaReporteForm.getOp())){
			
			if("init".equals(cobranzaReporteForm.getOp())){
				CatUsuarios catUsuarios=  cobranzaReporteForm.getUser();
				catUsuarios.getRelUsuarioPerfileses();
				List<Cartera> list=(List<Cartera>) getCarteras(  catUsuarios, cobranzaReporteForm);			
				request.setAttribute("carteras", list);
				cobranzaReporteForm.setForward("exito");
			}
			
			if("generarArchivo".equals(cobranzaReporteForm.getOp())){
			
				
				if("generarReporteAccionCobranza".equals(cobranzaReporteForm.getSubOp())){
					try {
						CatUsuarios catUsuarios= cobranzaReporteForm.getUser();
						
						response.setContentType("application/vnd.ms-excel");
						response.setHeader("Content-Disposition", "attachment; filename=RptAccionesCobranza.xls");
						HSSFWorkbook wb = new HSSFWorkbook();
						ServletOutputStream sOStream = response.getOutputStream();
						HSSFSheet sheet = wb.createSheet("Acciones Cobranza");
						
						if(cobranzaReporteForm.getTipoCartera()==0){			
							carterasPermisos(catUsuarios,cobranzaReporteForm);
//							if(cobranzaReporteForm.getIdsCarteras().equals("")){
//								return init( mapping, form,request,  response);
//							}
						}	
						else{				
							//checa si el usuario es un administrador
							cobranzaReporteForm.setAdministrador(facultadesManejador.validaFacultades(catUsuarios, facultad_cartera));
//							cobranzaReporteForm.setAdministrador(cobranzaRptManejador.getRelacionPerfil( catUsuarios));
							cobranzaReporteForm.setIdsCarteras(cobranzaReporteForm.getTipoCartera().toString());
							
						}
						if(cobranzaReporteForm.getIdEmpresa()==null||cobranzaReporteForm.getIdEmpresa().equals("")||cobranzaReporteForm.getIdEmpresa().equals("0")){
							getEmpresasPermitidas(cobranzaReporteForm,catUsuarios);
						}
						getCobradoresPermitidos( catUsuarios, cobranzaReporteForm);
						ComunItems.mkRowTitles(sheet, wb, cobranzaRptManejador.getTitlesRptAccCobra(), 0);//creaTitulos(sheet, wb);
						cobranzaRptManejador.mkRptActionsCollect( wb, sheet,cobranzaReporteForm);
						wb.write(sOStream);
						sOStream.close();
					} catch (Exception e) {
						e.printStackTrace();
					}		
				}

				if("generarReporteAccionCobranzaPendiente".equals(cobranzaReporteForm.getSubOp())){
					
					try {
					CatUsuarios catUsuarios= cobranzaReporteForm.getUser();
					response.setContentType("application/vnd.ms-excel");
					response.setHeader("Content-Disposition", "attachment; filename=PendAccionesCobranza.xls");
					HSSFWorkbook wb = new HSSFWorkbook();			
					ServletOutputStream sOStream = response.getOutputStream();
					HSSFSheet sheet = wb.createSheet("Acciones Pendientes Cobranza");
					if(cobranzaReporteForm.getTipoCartera()==0){				
						carterasPermisos(catUsuarios,cobranzaReporteForm);
//						if(cobranzaReporteForm.getIdsCarteras().equals("")){
//							return init( mapping, form,request,  response);
//						}
					}else{
						//checa si el usuario es un administrador
						//cobranzaReporteForm.setAdministrador(cobranzaRptManejador.getRelacionPerfil( catUsuarios));
						cobranzaReporteForm.setAdministrador(facultadesManejador.validaFacultades(catUsuarios, facultad_cartera));
						 cobranzaReporteForm.setIdsCarteras(cobranzaReporteForm.getTipoCartera().toString());
					}		
					if(cobranzaReporteForm.getIdEmpresa()==null||cobranzaReporteForm.getIdEmpresa().equals("")||cobranzaReporteForm.getIdEmpresa().equals("0")){
						getEmpresasPermitidas(cobranzaReporteForm,catUsuarios);
					}
					getCobradoresPermitidos( catUsuarios, cobranzaReporteForm);
					ComunItems.mkRowTitles(sheet, wb,cobranzaRptManejador.getTitlesPendAccCobra(), 0);//creaTitulos(sheet, wb);			
					cobranzaRptManejador.mkRptDelayActionsCollect( wb, sheet,cobranzaReporteForm);			
					wb.write(sOStream);
					sOStream.close();
				} catch (Exception e) {
					e.printStackTrace();
					Logger.log(Logger.ERROR, PendAccCobraXLS.class.getName() + " Error:generaRelacion " + e.getMessage());
					
					try{
						response.sendRedirect("errorPage.jsp");
					} catch (Exception ie){
						Logger.log(Logger.ERROR, PendAccCobraXLS.class.getName() + " Error:generaRelacion " + ie.getMessage());				
					}
				}	
					
					
				}
				
				
				
			}
	
			
			
			
			
			
		}
		if (!errores.isEmpty()){
			saveErrors(request, errores);
		}
		if (!messages.isEmpty()){
			saveMessages(request, messages);
		}
		
	}

	
	
	
	
	
	
	
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws ValidationException
	 * @throws FinanMadridException
	 * @throws Exception
	 */
//	
//	public  ActionForward init(ActionMapping mapping, ActionForm form,
//			HttpServletRequest request, HttpServletResponse response) 
//		throws ValidationException, FinanMadridException, Exception {
//		try {
//			CobranzaReporteForm cobranzaReporteForm=(CobranzaReporteForm)form;
//			
//			CatUsuarios catUsuarios= obtenerUsuario(request.getSession());
//			catUsuarios.getRelUsuarioPerfileses();
// 			//cobranzaReporteForm.setAdministrador(cobranzaRptManejador.getRelacionPerfil( catUsuarios));
////			cobranzaReporteForm.setAdministrador(facultadesManejador.validaFacultades(catUsuarios, facultad_cartera));
//			List<Cartera> list=(List<Cartera>) getCarteras(  catUsuarios, cobranzaReporteForm);			
//			request.setAttribute("carteras", list);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}		
//		return mapping.findForward("exito");
//	}
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
//	public ActionForward generarReporteAccionCobranza(ActionMapping mapping, ActionForm form,
//			HttpServletRequest request, HttpServletResponse response) {
//		try {
//			CatUsuarios catUsuarios= obtenerUsuario(request.getSession());
//			CobranzaReporteForm cobranzaReporteForm=(CobranzaReporteForm)form;
//			
//			response.setContentType("application/vnd.ms-excel");
//			response.setHeader("Content-Disposition", "attachment; filename=RptAccionesCobranza.xls");
//			HSSFWorkbook wb = new HSSFWorkbook();
//			ServletOutputStream sOStream = response.getOutputStream();
//			HSSFSheet sheet = wb.createSheet("Acciones Cobranza");
//			
//			if(cobranzaReporteForm.getTipoCartera()==0){			
//				carterasPermisos(catUsuarios,cobranzaReporteForm);
//				if(cobranzaReporteForm.getIdsCarteras().equals("")){
//					return init( mapping, form,request,  response);
//				}
//			}	
//			else{				
//				//checa si el usuario es un administrador
//				cobranzaReporteForm.setAdministrador(facultadesManejador.validaFacultades(catUsuarios, facultad_cartera));
////				cobranzaReporteForm.setAdministrador(cobranzaRptManejador.getRelacionPerfil( catUsuarios));
//				cobranzaReporteForm.setIdsCarteras(cobranzaReporteForm.getTipoCartera().toString());
//				
//			}
//			if(cobranzaReporteForm.getIdEmpresa()==null||cobranzaReporteForm.getIdEmpresa().equals("")||cobranzaReporteForm.getIdEmpresa().equals("0")){
//				getEmpresasPermitidas(cobranzaReporteForm,catUsuarios);
//			}
//			getCobradoresPermitidos( catUsuarios, cobranzaReporteForm);
//			ComunItems.mkRowTitles(sheet, wb, cobranzaRptManejador.getTitlesRptAccCobra(), 0);//creaTitulos(sheet, wb);
//			cobranzaRptManejador.mkRptActionsCollect( wb, sheet,cobranzaReporteForm);
//			wb.write(sOStream);
//			sOStream.close();
//		} catch (Exception e) {
//			e.printStackTrace();
//		}		
//		return null;
//	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
//	public ActionForward generarReporteAccionCobranzaPendiente(ActionMapping mapping, ActionForm form,
//			HttpServletRequest request, HttpServletResponse response) {
//		try {
//			CatUsuarios catUsuarios= obtenerUsuario(request.getSession());
//			CobranzaReporteForm cobranzaReporteForm=(CobranzaReporteForm)form;
//			response.setContentType("application/vnd.ms-excel");
//			response.setHeader("Content-Disposition", "attachment; filename=PendAccionesCobranza.xls");
//			HSSFWorkbook wb = new HSSFWorkbook();			
//			ServletOutputStream sOStream = response.getOutputStream();
//			HSSFSheet sheet = wb.createSheet("Acciones Pendientes Cobranza");
//			if(cobranzaReporteForm.getTipoCartera()==0){				
//				carterasPermisos(catUsuarios,cobranzaReporteForm);
//				if(cobranzaReporteForm.getIdsCarteras().equals("")){
//					return init( mapping, form,request,  response);
//				}
//			}else{
//				//checa si el usuario es un administrador
//				//cobranzaReporteForm.setAdministrador(cobranzaRptManejador.getRelacionPerfil( catUsuarios));
//				cobranzaReporteForm.setAdministrador(facultadesManejador.validaFacultades(catUsuarios, facultad_cartera));
//				 cobranzaReporteForm.setIdsCarteras(cobranzaReporteForm.getTipoCartera().toString());
//			}		
//			if(cobranzaReporteForm.getIdEmpresa()==null||cobranzaReporteForm.getIdEmpresa().equals("")||cobranzaReporteForm.getIdEmpresa().equals("0")){
//				getEmpresasPermitidas(cobranzaReporteForm,catUsuarios);
//			}
//			getCobradoresPermitidos( catUsuarios, cobranzaReporteForm);
//			ComunItems.mkRowTitles(sheet, wb,cobranzaRptManejador.getTitlesPendAccCobra(), 0);//creaTitulos(sheet, wb);			
//			cobranzaRptManejador.mkRptDelayActionsCollect( wb, sheet,cobranzaReporteForm);			
//			wb.write(sOStream);
//			sOStream.close();
//		} catch (Exception e) {
//			e.printStackTrace();
//			Logger.log(Logger.ERROR, PendAccCobraXLS.class.getName() + " Error:generaRelacion " + e.getMessage());
//			
//			try{
//				response.sendRedirect("errorPage.jsp");
//			} catch (Exception ie){
//				Logger.log(Logger.ERROR, PendAccCobraXLS.class.getName() + " Error:generaRelacion " + ie.getMessage());				
//			}
//		}	
//		return null;
//	}
	
	public CobranzaRptService getCobranzaRptManejador() {
		return cobranzaRptManejador;
	}

	public void setCobranzaRptManejador(CobranzaRptService cobranzaRptManejador) {
		this.cobranzaRptManejador = cobranzaRptManejador;
	}
	/**
	 * 
	 * @param catUsuarios
	 * @return
	 * @throws FinanMadridException
	 */
	private List<?>  getCarteras(CatUsuarios  catUsuarios,CobranzaReporteForm cobranzaReporteForm) throws FinanMadridException{
		List<Cartera> list=null;
		//if(cobranzaRptManejador.getRelacionPerfil( catUsuarios)){
//		if(facultadesManejador.validaFacultades(catUsuarios, facultad_cartera)){
			cobranzaReporteForm.setAdministrador(true);
			list= (List<Cartera>)  catalogoManejador.findCatalog(Cartera.class);
//		}else{
//			list= cobranzaRptManejador.getCartera( catUsuarios);
//		}		
		return list;
	}
	/**
	 * 
	 * @param catUsuarios
	 * @param cobranzaReporteForm
	 * @throws FinanMadridException
	 */
	private void carterasPermisos(CatUsuarios  catUsuarios,CobranzaReporteForm cobranzaReporteForm) throws FinanMadridException{
		String permisos="";
		List<Cartera> list=(List<Cartera>) getCarteras(  catUsuarios, cobranzaReporteForm);
		int i=0;
		for(Cartera cartera:list){
			permisos+=cartera.getIdCartera();
			if(list.size()>1&&i<list.size()-1){
				permisos+=",";
			}			
			i++;
		}		
		cobranzaReporteForm.setIdsCarteras(permisos);
		
	}
	/**
	 * 
	 * @param cobranzaReporteForm
	 * @param catUsuarios
	 * @throws FinanMadridException
	 */
	private void getEmpresasPermitidas(CobranzaReporteForm cobranzaReporteForm,CatUsuarios catUsuarios ) throws FinanMadridException{
		String temp="";
		if( cobranzaReporteForm.getIdEmpresa()==null||cobranzaReporteForm.getIdEmpresa().equals("0")||cobranzaReporteForm.getIdEmpresa().equals(""))
		{ 	
			List<NombreValor> list=null;
			
			// : no se usa
			//catalogosCobranza.ejecutarPerfilesSupervisor(  catUsuarios);
			if(!cobranzaReporteForm.isAdministrador()){
			 list=catalogosCobranza.mkCatEmpsCartePerfil(cobranzaReporteForm.getIdsCarteras(),catUsuarios.getIdUsuario());
			}
			else{
				list=catalogosCobranza.mkCatEmpsCarte(cobranzaReporteForm.getIdsCarteras());
			}
			
			for(int i=0;i<list.size();i++){
				temp+=list.get(i).getValor();
				if(i>0&&i<list.size()-1){
					temp+=",";
				}
			}
			temp+="";
			cobranzaReporteForm.setIdEmpresa(temp);
		}		
	}
	
	/**
	 * 
	 * @param cobranzaReporteForm
	 * @param catUsuarios
	 * @throws FinanMadridException
	 */
	private String getCobradoresPermitidos(CatUsuarios catUsuarios,CobranzaReporteForm cobranzaReporteForm) throws FinanMadridException{
		String temp="";
		String cobrador=cobranzaReporteForm.getIdCobrador();
		if(cobrador==null||cobrador.equals("0")||cobrador.equals("")){ 	
			List<NombreValor> list=null;
			//boolean administrador=catalogosCobranza.ejecutarPerfilesSupervisor(  catUsuarios);
			boolean administrador=facultadesManejador.validaFacultades(catUsuarios, 
																		facultad_cobradores);
			if(!administrador){
			 list=catalogosCobranza.mkCatCobraEmpPerfil(cobranzaReporteForm.getIdEmpresa(),catUsuarios);
			}
			else{
				list=catalogosCobranza.mkCatCobraEmp(cobranzaReporteForm.getIdEmpresa());
			}			
			for(int i=0;i<list.size();i++){
				temp+=list.get(i).getValor();
				if(i>0&&i<list.size()-1){
					temp+=",";
				}
			}
			temp+="";
			cobranzaReporteForm.setIdCobrador(temp);		
		}
		return temp;
	}
	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}
	
	
	public void setCatalogoManejador(CatalogosService catalogoManejador) {
		this.catalogoManejador = catalogoManejador;
	}
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
		
	}
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
		
	}
	
}
