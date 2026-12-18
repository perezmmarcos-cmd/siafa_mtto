package finanmadrid.actions.apertura.pfisicas;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.struts.action.ActionErrors;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.RefPersonalesBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.apertura.RefPersonalesManejador;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pfisicas.RefPersonalesEdicionForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RefPersonales;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

@SuppressWarnings("unchecked")
public class RefPersonalesEdicionAction extends SiafaBaseAction{
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		
		ActionErrors errores = new ActionErrors();
		RefPersonalesEdicionForm forma = (RefPersonalesEdicionForm) baseForm;

		ProspectoOperaciones prospectoOperaciones = 
			(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
		forma.setVisualizarBotones("");
		
		forma.setVisualizarBotones("VISIBLE_IMPRESO");
		if(!EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
			forma.setMensajeValidador("LA CREACION/ELIMINACION DE ESTA PANTALLA ES SOLO PARA OPERACIONES EN IMPRESO...");
			forma.setVisualizarBotones("");
		}

		RefPersonalesManejador refPersonalesManejador = new RefPersonalesManejador();
		refPersonalesManejador.getCatalogaError().setErrores(errores);
		forma.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());

		RefPersonalesBean bean = new RefPersonalesBean();
		asignaValorFormaBean(bean, forma);
		
		VwClientesProspecto vwClientesProspecto = 
			(VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));

		bean.setIdPersona(vwClientesProspecto.getIdPersona().toString());
		bean.setIdProsOper(forma.getIdProsOper().toString());
		
		if (forma.getOp() != null) {			
			if (forma.getOp().equals("Alta") || forma.getOp().equals("Eliminar")){
				
//				if(!EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
//					forma.setMensajeValidador("LA CREACION/ELIMINACION DE ESTA PANTALLA ES SOLO PARA OPERACIONES EN IMPRESO...");
//					forma.setVisualizarBotones("VISIBLE_NO_IMPRESO");
//				}
				
				if (forma.getOp().equals("Alta")) {
					List<RefPersonales> valores = (List<RefPersonales>)refPersonalesManejador.ConsultaRefPersonales(bean);
					int conteoFamiliar = 0;
					int conteoNOFamiliar = 0;
					
					for (RefPersonales refPersonales : valores) {
							//familiares
							if(new Long(4L).equals(refPersonales.getCatParentescos().getCveParentesco())||
									new Long(1L).equals(refPersonales.getCatParentescos().getCveParentesco()) || 
									new Long(2L).equals(refPersonales.getCatParentescos().getCveParentesco()) || 
											new Long(3L).equals(refPersonales.getCatParentescos().getCveParentesco()) || 
													new Long(8L).equals(refPersonales.getCatParentescos().getCveParentesco()) ||
													new Long(12L).equals(refPersonales.getCatParentescos().getCveParentesco()) ){
								conteoFamiliar++;
							}
							//no familiares
							if(	new Long(5L).equals(refPersonales.getCatParentescos().getCveParentesco()) || 
											new Long(6L).equals(refPersonales.getCatParentescos().getCveParentesco()) || 
													new Long(7L).equals(refPersonales.getCatParentescos().getCveParentesco())  ||
														new Long(9L).equals(refPersonales.getCatParentescos().getCveParentesco())  ||
														new Long(10L).equals(refPersonales.getCatParentescos().getCveParentesco())  ||
														new Long(11L).equals(refPersonales.getCatParentescos().getCveParentesco())  ||
														new Long(13L).equals(refPersonales.getCatParentescos().getCveParentesco())  ||
														new Long(14L).equals(refPersonales.getCatParentescos().getCveParentesco()) ){
								conteoNOFamiliar++;
							}
							
						}
					RefPersonales refPersonales = null;
					if(!"".equals(forma.getIdRefPersonales())){
				   		refPersonales = (RefPersonales)siafaManejador.findUniqueByProperties(RefPersonales.class, "idRefPersonales =  ?   ", new Long(forma.getIdRefPersonales()));
					}
					
					refPersonalesManejador.inserta(bean,compararReferenciaDomicilios(forma, new Long(bean.getIdProsOper()))
							,conteoFamiliar,conteoNOFamiliar,obtenerTipoRelacion(forma, valores),refPersonales);

				} else if (forma.getOp().equals("Eliminar")){
					refPersonalesManejador.elimina(bean);
				}
				//Verifica y Actualiza el Estatus de la Operacion
//				StatusOperManejador stManage = new StatusOperManejador();
//				stManage.verificaOperacion(Parser.mkLong((String)session.getAttribute("idProsOper")),forma.getIdUsr());
			} else if (forma.getOp().equals("Consulta")){
				refPersonalesManejador.obtenerPersona(bean);
			} else if (forma.getOp().equals("Limpiar")){
				refPersonalesManejador.limpia(bean);
			}
		}		
		
		
		List valores = refPersonalesManejador.ConsultaRefPersonales(bean);
		request.setAttribute("listaValor", valores);
		
		CatalogosManejador cat= new CatalogosManejador();
		bean.setListaTelefonos(cat.mkTelefonos());
		bean.setListaParentescos(cat.mkParentescos("where modelo.cveParentesco not in (5)"));
		bean.setListaCalles(cat.mkCalles());
		session.setAttribute("fhNac",refPersonalesManejador.getNacDate(bean));
		session.setAttribute("fhNow",refPersonalesManejador.getNowDate());
		session.setAttribute("msg",bean.getStrMsg());
		session.setAttribute("msgCP", "");
		if(bean.getTxtCP() != null && !bean.getTxtCP().equals(""))
		{			
			List list[] = cat.mkListCp(bean.getTxtCP()); // 0 Cd	1 Col	2 Edo
			bean.setListCd(list[0]);
			bean.setListCol(list[1]);
			bean.setListEdo(list[2]);
			if (list[0].size()==0){
				session.setAttribute("msgCP", "0");
				bean.setTxtCP("");
			}else{
				session.setAttribute("msgCP", "1");
			}
		}
		
//		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
//		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(Parser.mkLong(bean.getIdProsOper()), 
//			Parser.mkLong(bean.getIdPersona()),"refPersonales", request.getContextPath(), 
//			(String) session.getAttribute("TipoPersona")));
//		session.setAttribute("subMenu", menuManejador.subMenuFisica(Parser.mkLong(bean.getIdProsOper()), 
//			Parser.mkLong(bean.getIdPersona()), request.getContextPath(), "refPersonales"));
//		
		asignaValorFormaBean(forma, bean);
		
		if (!errores.isEmpty()) {
			saveErrors(request, errores);
		}
		
		
//		if(!EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
//			forma.setMensajeValidador("LA EDICION DE ESTA PANTALLA ES SOLO PARA OPERACIONES EN IMPRESO...");
//			forma.setVisualizarBotones("VISIBLE_NO_IMPRESO");
//		}

	}
	

	private void asignaValorFormaBean(Object forma, Object bean) {
		try {
			PropertyUtils.copyProperties(forma, bean);
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	private boolean compararReferenciaDomicilios(RefPersonalesEdicionForm forma, Long idProsOper) throws FinanMadridException {
		List<Prospecto> prospectoList = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 1 and id.catRoles.idRol = 9 and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);

		if(!prospectoList.isEmpty()){
			for (Prospecto element : prospectoList) {
				Domicilios domicilios = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", element.getId().getIdAccesorio());

				if(domicilios.getCalle()== null){
					return true;
				}
				if(forma.getCboCalle().equals(domicilios.getCatTiposCalle().getCveTipoCalle().toString()) &&
						forma.getTxtCalle().equals(domicilios.getCalle()) &&
							forma.getTxtNoInt().equals(domicilios.getNumeroInt())&&
								forma.getTxtNoExt().equals(domicilios.getNumeroExt())&&
									forma.getTxtCP().equals(domicilios.getCp()) &&
										forma.getCboCiudad().equals(domicilios.getCatCiudades().getCveCiudad().toString()) &&
										   forma.getCboEstado().equals(domicilios.getCatEstados().getCveEstado().toString())){
					System.out.println("La dirección ya existe para un Beneficiario");
					return false;
				
				}else{
					System.out.println("La dirección del Beneficiario se guardo");
				}

			}			
		}
		
		return true;
	}

	
	private boolean obtenerTipoRelacion(RefPersonalesEdicionForm forma, List<RefPersonales> valoresLista) throws FinanMadridException {
		
			String familiarBD = "";
			String familiarForma = "";
			boolean parentescoDuplicado = false; 
		if(!valoresLista.isEmpty()){
			for (RefPersonales element : valoresLista) {
				familiarBD = "";
				familiarForma = "";
				
				//BD(maximo dos datos para evaluar)
				if(new Long(1L).equals(element.getCatParentescos().getCveParentesco())){
					familiarBD = "FAMILIAR";
				}else if(new Long(2L).equals(element.getCatParentescos().getCveParentesco())){
					familiarBD = "FAMILIAR";
				}else if(new Long(3L).equals(element.getCatParentescos().getCveParentesco())){
					familiarBD = "FAMILIAR";
				}else if(new Long(4L).equals(element.getCatParentescos().getCveParentesco())){
					familiarBD = "FAMILIAR";
				}else if(new Long(5L).equals(element.getCatParentescos().getCveParentesco())){
					familiarBD = "NO_FAMILIAR";
				}else if(new Long(6L).equals(element.getCatParentescos().getCveParentesco())){
					familiarBD = "NO_FAMILIAR";
				}else if(new Long(7L).equals(element.getCatParentescos().getCveParentesco())){
					familiarBD = "NO_FAMILIAR";
				}else if(new Long(8L).equals(element.getCatParentescos().getCveParentesco())){
					familiarBD = "FAMILIAR";
				}
				
				//forma valor unico
				if("1".equals(forma.getCboRelacion())){
					familiarForma = "FAMILIAR";
				}else if("2".equals(forma.getCboRelacion())){
					familiarForma = "FAMILIAR";
				}else if("3".equals(forma.getCboRelacion())){
					familiarForma = "FAMILIAR";
				}else if("4".equals(forma.getCboRelacion())){
					familiarForma = "FAMILIAR";
				}else if("5".equals(forma.getCboRelacion())){
					familiarForma = "NO_FAMILIAR";
				}else if("6".equals(forma.getCboRelacion())){
					familiarForma = "NO_FAMILIAR";
				}else if("7".equals(forma.getCboRelacion())){
					familiarForma = "NO_FAMILIAR";
				}else if("8".equals(forma.getCboRelacion())){
					familiarForma = "FAMILIAR";
				}
				
				//no lo deja actualizar
				if(familiarForma.equals(familiarBD)){
					parentescoDuplicado = true;
				}
				
			}
		}
		return parentescoDuplicado;
		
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
