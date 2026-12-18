package finanmadrid.actions.comercial;


import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.usuarios.DatosUsuarioComercialService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.comercial.DatosUsuarioComercialForm;
import finanmadrid.persistencia.pojo.CatCompanias;
import finanmadrid.persistencia.pojo.CatCompaniasId;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatfTRelRamoNivel;
import finanmadrid.persistencia.pojo.FmatfTRelRamoNivelId;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaUsuario;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaUsuarioId;

/**
 * 
 * @author Marcos Perez - Versión inicial
 * 
 */
@SuppressWarnings("unchecked")
public class DatosUsuarioComercialAction extends SiafaAction {

//	private EstructuraVentasService estructuraVentasManejador;
	private DatosUsuarioComercialService datosUsuarioComercialManejador;
	
	public ActionForward init(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) {
		DatosUsuarioComercialForm  forma = (DatosUsuarioComercialForm ) form;
		forma.setForward("inicio");
		// Carga combos
		HttpSession session = request.getSession(true);
		forma.setUser((CatUsuarios) session.getAttribute("ctUsr"));
		try{
			forma.setGeneraArchivo(false);
			
			String idUsuario = (String) session.getAttribute("idUsuario");
			String idDatosPerNivel = (String) session.getAttribute("idDatosPerNivel");
			if (Parser.isCad(idUsuario) && Parser.isCad(idDatosPerNivel))
			{
				forma.setOp("Cargar");
				forma.setIdUsuario(idUsuario);
				forma.setIdDatosPerNivel(idDatosPerNivel);
			}
			session.removeAttribute("idUsuario");
			session.removeAttribute("idDatosPerNivel");
			//Carga la informacion del usuario a modificar
			datosUsuarioComercialManejador.cargaDatosUsuario(forma, false);
			//Carga la informacion de ramos asignados a ese usuario
			datosUsuarioComercialManejador.cargaRamosAsignado(forma);
			//Carga la informacion de ramos disponibles para asignar
			datosUsuarioComercialManejador.cargaRamosDisponibles(forma);
			//Asigna en el form los valores consultados a los combos de estructura comercial
			datosUsuarioComercialManejador.asignaCombosEC(forma);
			//Asigna los valores del combo de dependencia
//			if (forma.getNivel5Original()== null)
				datosUsuarioComercialManejador.asignaComboDependencia(forma);
			//Asigna tarifas dsiponibles al combo
			datosUsuarioComercialManejador.asignaTarifas(forma);
			datosUsuarioComercialManejador.cargaCombos(forma);
			//carga la info de los combos de estructura comercial
			DatosPerNiveles datos = new DatosPerNiveles();
			datosUsuarioComercialManejador.mkLevels(forma, datos);
		}catch(Exception e){
			registrarErrores(request, SiafaHandlerException.handler(e));
		}
		
		request.setAttribute("lstConsultaUsuarios", forma.getLstConsultaUsuarios());	
		request.getSession().setAttribute("lstUsuarios", forma.getLstConsultaUsuarios());
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward guardar(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) {
		DatosUsuarioComercialForm  forma = (DatosUsuarioComercialForm ) form;
		forma.setForward("inicio");
		// Carga combos
		HttpSession session = request.getSession(true);
		forma.setUser((CatUsuarios) session.getAttribute("ctUsr"));
		try{
			datosUsuarioComercialManejador.cargaDatosUsuario(forma, true);
			datosUsuarioComercialManejador.cargaRamosAsignado(forma);
			//Carga la informacion de ramos disponibles para asignar
			datosUsuarioComercialManejador.cargaRamosDisponibles(forma);			
			datosUsuarioComercialManejador.llenaDatosPerNivel(forma);
			datosUsuarioComercialManejador.guardaDatos(forma);
//			guardaPrescriptoresDependientes(forma);
		}catch(Exception e){
			registrarErrores(request, SiafaHandlerException.handler(e));
			forma.setMsg("");
			SiafaHandlerException.handler(e,forma);
		}
		session.setAttribute("idUsuario", forma.getIdUsuario()) ;
		session.setAttribute("idDatosPerNivel", forma.getIdDatosPerNivel());
		return mapping.findForward("mttoComercial");
	}
//	public void guardaDatos (DatosUsuarioComercialForm  obj)throws FinanMadridException{
//		CatCompanias compania = new CatCompanias();
//		CatCompaniasId companiaId = new CatCompaniasId();
//		
//		//recupera y asigna valor de combo compañia
//		companiaId.setIdCompania(new Long(obj.getCboCompania()));
//		compania.setId(companiaId);
//		compania = (CatCompanias)  getSiafaManejador().findUniqueByProperty("id.idCompania", new Long(obj.getCboCompania()), CatCompanias.class);
//		
//			
//			if (obj.getBean().getCatNivel1().getId() != null)
//				getSiafaManejador().guardar(obj.getBean().getCatNivel1());
//			if (obj.getBean().getCatNivel2().getId() != null)
//				getSiafaManejador().guardar(obj.getBean().getCatNivel2());
//			if (obj.getBean().getCatNivel3().getId() != null)
//				getSiafaManejador().guardar(obj.getBean().getCatNivel3());
//			
//			if(!obj.getCambioNiveles().equals("SinCambios")){//si hubo cambio de nivel debe reasignar dependientes
//				
//				if (obj.getBean().getCatNivel3().getId() != null&&obj.getBean().getCatNivel3Orig().getId()!=null){
//					getSiafaManejador().guardar(obj.getBean().getCatNivel3Orig());
//				}
//				//cambio asesor
//				if (obj.getBean().getCatNivel2().getId() != null &&obj.getBean().getCatNivel3().getId() == null){
//					//no hay reasignacion, los dependientes se quedan sin padres
//					if((obj.getCboDependencia()==null?"":obj.getCboDependencia()).equals(obj.getNivel2Original())){
//						//recupera presciptores del asesor a mover
//						if (obj.getBean().getListaPrescriptoresDependientes().size() >0){//existen prescriptores asociados al asesor que vamos a mover
//							for(CatNivel3 elem:obj.getBean().getListaPrescriptoresDependientes()){
//								getSiafaManejador().guardar(elem);//actualiza el prescriptor original
//								if(obj.getDependientes().get(elem)!=null)
//									getSiafaManejador().guardar(obj.getDependientes().get(elem));
//							}
//						}
//					//hay reasignacion de prescriptores, busca oficina original	
//					}else{
//						if (!"".equals(obj.getCboDependencia()==null?"":obj.getCboDependencia())){
//							
//							if(obj.getBean().getListaPrescriptoresDependientes().size() >0){//existen prescriptores asociados al asesor que vamos a mover
//								for(CatNivel3 elem:obj.getBean().getListaPrescriptoresDependientes()){
//									System.out.println(elem.getDescripcion());
//									getSiafaManejador().guardar(elem);//actualiza el prescriptor original
//								}
//							}
////							setea nivel 1 con valor original de oficina
//							CatNivel1 oficinaOriginal = new CatNivel1();
//							CatNivel1Id idOficinaOriginal = new CatNivel1Id(new Long(obj.getNivel1Original()),compania); 
//							//tiene oficina
//							oficinaOriginal.setId(idOficinaOriginal);
//							oficinaOriginal = (CatNivel1) getSiafaManejador().findById(idOficinaOriginal, CatNivel1.class);
//							
//							//setea nivel 2 con valor de asesor a donde se van a mover
//							CatNivel2Id asesorDependenciaId= new CatNivel2Id(new Long(obj.getCboDependencia()),oficinaOriginal);
//							CatNivel2 asesorDependencia = new CatNivel2();
//							asesorDependencia = (CatNivel2) getSiafaManejador().findById(asesorDependenciaId, CatNivel2.class);
//					
//							
//							Iterator<CatNivel3> lista = obj.getDependientes().keySet().iterator();
//							while(lista.hasNext()){
//								CatNivel3 prescriptorAnterior = lista.next();
//								IDatosPerNiveles dpnActualiza = obj.getDependientes().get(prescriptorAnterior);
//								String usuario= prescriptorAnterior.getDescripcion();
//								//arma el prescriptor en CN3  con el asesor dependiente
//								CatNivel3 nivel3PNuevo = new CatNivel3();
//								nivel3PNuevo.setDescripcion(usuario);
//								nivel3PNuevo.setId(new CatNivel3Id());
//								nivel3PNuevo.getId().setCatNivel2(asesorDependencia);
//								
//								//valida si ya existe en CatNivel
//								List <CatNivel3> listaCn3 = (List<CatNivel3>)  getSiafaManejador().
//								findByProperties(CatNivel3.class, "id.catNivel2.id.idNivel2 = ? and descripcion = ?", 
//												asesorDependencia.getId().getIdNivel2(),usuario);
//								if (listaCn3.size()>0){
//									//ya existe
//									nivel3PNuevo= listaCn3.get(0);
//									nivel3PNuevo.setVisible("S");
//									getSiafaManejador().guardar(nivel3PNuevo);
//								}else{//es nuevo
//									nivel3PNuevo.setVisible("S");
//									nivel3PNuevo.getId().setIdNivel3(getSiafaManejador().getMaxID(CatNivel3.class, "id.idNivel3"));
//									nivel3PNuevo.setCveNivel3(Parser.lpad(String.valueOf(nivel3PNuevo.getId().getIdNivel3()), '0', 4));
//									getSiafaManejador().guardar(nivel3PNuevo);
//								}
//								
//								dpnActualiza.setIdNivel1(oficinaOriginal.getId().getIdNivel1());
//								dpnActualiza.setIdNivel2(asesorDependencia.getId().getIdNivel2()); 
//								dpnActualiza.setIdNivel3(nivel3PNuevo.getId().getIdNivel3());
//								getSiafaManejador().guardar(dpnActualiza);
//							}
//						}
//					}
//					//busca oficina original
//					if(obj.getBean().getCatNivel2Orig().getId()!=null)
//						getSiafaManejador().guardar(obj.getBean().getCatNivel2Orig());
//				}
//			}
//			
//			IDatosPerNiveles datos = obj.getBean().getDatPerNivel();
//			llenaTarifas(obj);
//			
//			if(obj.getChkDesvincular()!=null && !"".equals(obj.getChkDesvincular())){
//				datos.setIdNivel1(null);datos.setIdNivel2(null);datos.setIdNivel3(null);
//			}
//			getSiafaManejador().guardar(datos);
//			
//			//actualizar(datos);
////			eliminaTarifas(obj.getBean().getLstRelTarifas(),obj.getBean().getLstRelTarifasNew());
////			guardaTarifas(obj.getBean().getLstRelTarifasNew(),obj.getBean().getLstRelTarifas());
//			//Ramos
//			llenaRamos(obj);
////			eliminaRamos(obj.getBean().getListaRamosActual(),obj.getBean().getListaRamosNueva() );
////			guardaRamos(obj.getBean().getListaRamosNueva(),obj.getBean().getListaRamosActual());
//			
//			obj.setMsg(Parametros.MSJ_EXITO_GUARDAR);
////			if (obj.getCambioNiveles().equals("CambioNivel"))
////				if (SiafaConstantes.NO_ACTIVO.equals(obj.getRadTipo()) ) {
////					obj.setMsg(asignaDependencia(obj));
////				}
//		
//	}
//	private void llenaTarifas(Object obj) {
//		DatosUsuarioComercialForm forma = (DatosUsuarioComercialForm) obj;
//		if (!Parser.isCad(forma.getHidLstTarifas()))
//			return;
//		String[] tarifas = forma.getHidLstTarifas().split("\\|");
//		RelTarifaUsuario relTarifa;
//		List<RelTarifaUsuario> lstDatos = new ArrayList<RelTarifaUsuario>();
//		for (String string : tarifas) {
//			relTarifa = new RelTarifaUsuario();
//			relTarifa.setId(new RelTarifaUsuarioId());
//			relTarifa.getId().setCatUsuarios(forma.getBean().getCatUsuarios());
//			relTarifa.getId().setCatTarifas(new CatTarifas());
//			relTarifa.getId().getCatTarifas().setCveTarifa(Parser.mkLong(string));
//			lstDatos.add(relTarifa);
//		}
//		forma.getBean().setLstRelTarifasNew(lstDatos);
//	}
//	private void llenaRamos(Object obj) {
//		DatosUsuarioComercialForm forma = (DatosUsuarioComercialForm) obj;
//		if (!Parser.isCad(forma.getHidLstRamos()))
//			return;
//		String[] ramos = forma.getHidLstRamos().split("\\|");
//		FmatfTRelRamoNivel relRamo;
//		List<FmatfTRelRamoNivel> lstDatos = new ArrayList<FmatfTRelRamoNivel>();
//		for (String string : ramos) {
//			relRamo = new FmatfTRelRamoNivel();
//			relRamo.setId(new FmatfTRelRamoNivelId());
//			relRamo.getId().setIdDatosPerNivel(forma.getBean().getDatosPerNiveles().getIdDatosPerNivel());
//			relRamo.getId().setCveRamo(new Short(string));
//			lstDatos.add(relRamo);
//		}
//		forma.getBean().setListaRamosNueva(lstDatos);
//	}
	public void guardaPrescriptoresDependientes(DatosUsuarioComercialForm  obj)throws FinanMadridException{
		CatCompanias compania = new CatCompanias();
		CatCompaniasId companiaId = new CatCompaniasId();
		
		//recupera y asigna valor de combo compañia
		companiaId.setIdCompania(new Long(obj.getCboCompania()));
		compania.setId(companiaId);
		compania = (CatCompanias)  getSiafaManejador().findUniqueByProperty("id.idCompania", new Long(obj.getCboCompania()), CatCompanias.class);
		
		
			//si hubo cambio de nivel debe reasignar dependientes
			if(!obj.getCambioNiveles().equals("SinCambios")){
				//cambio asesor
				if (obj.getBean().getCatNivel2().getId() != null &&obj.getBean().getCatNivel3().getId() == null){
					//hay reasignacion de prescriptores, busca oficina original	
					if(!(obj.getCboDependencia()==null?"":obj.getCboDependencia()).equals(obj.getNivel2Original())){
						
					}
				}
			}
	}
	public void setDatosUsuarioComercialManejador(
			DatosUsuarioComercialService datosUsuarioComercialManejador) {
		this.datosUsuarioComercialManejador = datosUsuarioComercialManejador;
	}
	
}
