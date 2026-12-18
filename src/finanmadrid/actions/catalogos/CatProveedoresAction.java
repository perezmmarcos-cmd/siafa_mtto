package finanmadrid.actions.catalogos;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.catalogos.CatalogosJSON;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.DigitoVerificadorNumeracion;
import finanmadrid.dominio.catalogos.CatalogoProveedoresService;
import finanmadrid.dominio.operaciones.CalculoDigitoVerificadorManejador;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.catalogos.CatProveedoresForm;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.RelAccFinanProv;
import finanmadrid.persistencia.pojo.RelAccFinanProvId;
import finanmadrid.persistencia.pojo.RelProveedorDomicilios;
import finanmadrid.persistencia.pojo.RelProveedorDomiciliosId;
import finanmadrid.persistencia.pojo.RelProveedorTelefonos;
import finanmadrid.persistencia.pojo.RelProveedorTelefonosId;
import finanmadrid.persistencia.pojo.SqlCatalogoProveedores;
import finanmadrid.persistencia.pojo.SqlCatalogoProveedoresDatos;
import finanmadrid.persistencia.pojo.Telefonos;

public class CatProveedoresAction extends SiafaAction{
	private CatalogoProveedoresService catProveedoresManejador;
	private FacultadesService facultadesManejador;
	String facultadSoloConsulta ="PROV_SOLO_CONS";
	String mensajePreventivo = "";
	String mensajePreventivoTipo = "";
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CatProveedoresForm catalogoProveedoresForm = (CatProveedoresForm) form;
		try {
			String user = (String)request.getSession().getAttribute("user");
			log.info(user +": Ingresando a Catalogo de Proveedores..");
			CatUsuarios catUsuarios = (CatUsuarios) getSiafaManejador().findUniqueByProperties(CatUsuarios.class, "usuario = ? ", user);
			
	        if (facultadesManejador.validaFacultades(catUsuarios, facultadSoloConsulta))
	        	catalogoProveedoresForm.setMostrarSoloConsulta(true);
	        else
	        	catalogoProveedoresForm.setMostrarSoloConsulta(false);
			
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Catalogo de Proveedores..");
			catalogoProveedoresForm.setForward("EXITO");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CatProveedoresAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,catalogoProveedoresForm);
			saveErrors(request,catalogoProveedoresForm.getErrores());
		}finally{
			cargaCombos(catalogoProveedoresForm);
		}
		return mapping.findForward("EXITO");
	}
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CatProveedoresForm catalogoProveedoresForm = (CatProveedoresForm) form;
		try {
			String user = (String)request.getSession().getAttribute("user");
			log.info(user +": Consultar a Catalogo de Proveedores..");

				final int start = (request.getParameter("start") == null) ? 0 : Integer.parseInt(request.getParameter("start"));
				SqlCatalogoProveedores sqlCatalogoProveedores = new SqlCatalogoProveedores();
				sqlCatalogoProveedores.setStart(new Long(start));
				sqlCatalogoProveedores.setPaginado(false);
				List<SqlCatalogoProveedores> list;
				Integer cont = new Integer(0);
				if (start == 0) {
					cont = catProveedoresManejador.contarCatalogoProveedores(catalogoProveedoresForm.getComboEstatus(), catalogoProveedoresForm.getNombreTxt(), catalogoProveedoresForm.getRfcTxt(), catalogoProveedoresForm.getContactoTxt(), catalogoProveedoresForm.getTxtCorreo(), catalogoProveedoresForm.getTxtCuenta());
					request.getSession().setAttribute("count", cont);
				} else {
					cont = (Integer) request.getSession().getAttribute("count");
				}
				
				sqlCatalogoProveedores.setPaginado(true);
				list = (List<SqlCatalogoProveedores>) catProveedoresManejador.consultaCatalogoProveedores(catalogoProveedoresForm.getComboEstatus(),catalogoProveedoresForm.getNombreTxt(), catalogoProveedoresForm.getRfcTxt(), catalogoProveedoresForm.getContactoTxt(), catalogoProveedoresForm.getTxtCorreo(), catalogoProveedoresForm
						.getTxtCuenta(), sqlCatalogoProveedores.getStart(), sqlCatalogoProveedores.isPaginado());
				CatalogosJSON ct = new CatalogosJSON();
				Integer size = cont.intValue() == -1 ? list.size() : cont.intValue();
				ct.convert(response, list, size);
				catalogoProveedoresForm.setMsg("");
	        
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CatProveedoresAction, consultar " + e.getMessage());			
			SiafaHandlerException.handler(e,catalogoProveedoresForm);
			saveErrors(request,catalogoProveedoresForm.getErrores());
		}finally{
			cargaCombos(catalogoProveedoresForm);
		}
		
	}
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */

	@SuppressWarnings("unchecked")
	public ActionForward eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CatProveedoresForm catalogoProveedoresForm = (CatProveedoresForm) form;
		try {
			String user = (String)request.getSession().getAttribute("user");
			log.info(user +": Eliminar en Catalogo de Proveedores..");

				List<SqlCatalogoProveedores> listaJson;
				listaJson = (List<SqlCatalogoProveedores>) CatalogosJSON.convertToList(catalogoProveedoresForm.getSelected(), SqlCatalogoProveedores.class);
				for (SqlCatalogoProveedores sql : listaJson) {
					CatProveedores catProveedores = (CatProveedores) getSiafaManejador().findById(sql.getIdProveedor(), CatProveedores.class);
					
					if(catProveedores.getNumCuenta() != null){
						//if(catProveedores.getNumCuenta().length() == 18){
							if(!"".equals(sql.getActivo())){
								if(sql.getActivo()!= null){
									if("N".equals(sql.getActivo())){
										catProveedores.setActivo("S");
									}
									if("S".equals(sql.getActivo())){
										catProveedores.setActivo("N");
									}
								}
							}
//						}else{
//							catalogoProveedoresForm.setMensajePreventivo("falta información de la cuenta....");
//						}
					}else{
						catalogoProveedoresForm.setMensajePreventivo("falta información de la cuenta....");
					}
					

					
//					catProveedores.setCatBancos(null);
//					catProveedores.setCveTipocuenta(null);
//					catProveedores.setNumCuenta(null);

					if(catProveedores.getNumCuenta() != null){
						//if(catProveedores.getNumCuenta().length() == 18){
								if (catProveedoresManejador.eliminarProveedor(catProveedores)){
									catalogoProveedoresForm.setMensajePreventivo("El Estatus se Actualizo correctamente....");
								}else{
									catalogoProveedoresForm.setMensajePreventivo("Existio un error al Actualizar el Proveedor....");
								}
						//}
					}
				}
				
			
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CatProveedoresAction, eliminar " + e.getMessage());			
			SiafaHandlerException.handler(e,catalogoProveedoresForm);
			saveErrors(request,catalogoProveedoresForm.getErrores());
		}finally{
			cargaCombos(catalogoProveedoresForm);
		}
		return mapping.findForward("EXITO");
	}
	
	
	@SuppressWarnings("unchecked")
	public String validarCuentaYrfcProveedor(String numeroCuenta, String rfc, CatProveedoresForm catalogoProveedoresForm)throws FinanMadridException{
		try {
			boolean validaRfc = false;
			List<CatProveedores> proveedoresCuentaList = (List<CatProveedores>) getSiafaManejador().findByProperties(CatProveedores.class, "numCuenta = ? ", numeroCuenta);
			for (CatProveedores element : proveedoresCuentaList) {
				if(rfc.equals(element.getProvRfc())){
					validaRfc = true;
				}
			}
			
			if(!proveedoresCuentaList.isEmpty() && validaRfc ){
				mensajePreventivo = "la CUENTA ya existe con un RFC distinto; por lo tanto estos datos no se guardaran";
				return "CUENTA_RFC_REGISTRADOS_NO_GUARDAR";
			}else if(!proveedoresCuentaList.isEmpty() && !validaRfc){
				mensajePreventivo = "El RFC y la CUENTA ya existian en el catalogo, favor de validar la información";
				return "CUENTA_RFC_MENSAJE_PREVENTIVO";
			}else{
				return "CUENTA_RFC_VALIDA";
			}

		} catch (Exception e) {
			log.error("validarCuentaYrfcProveedor " + e.getMessage());			
		}
		return "";
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public ActionForward guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CatProveedoresForm catalogoProveedoresForm = (CatProveedoresForm) form;
		try {
			String user = (String)request.getSession().getAttribute("user");
			log.info(user +": Guardar en Catalogo de Proveedores..");
			
			Long digitoVerificador = 0L;
			
			if(
				!"".equals(catalogoProveedoresForm.getTxtCuenta1()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta2()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta3()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta4()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta5()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta6()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta7()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta8()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta9()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta10()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta11()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta12()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta13()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta14()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta15()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta16()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta17()) &&
				!"".equals(catalogoProveedoresForm.getTxtCuenta18())
			){
				
				digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(
						DigitoVerificadorNumeracion.CLABE_INTERBANCARIA,
						new Long(catalogoProveedoresForm.getTxtCuenta1()),
						new Long(catalogoProveedoresForm.getTxtCuenta2()),
						new Long(catalogoProveedoresForm.getTxtCuenta3()),
						new Long(catalogoProveedoresForm.getTxtCuenta4()),
						new Long(catalogoProveedoresForm.getTxtCuenta5()),
						new Long(catalogoProveedoresForm.getTxtCuenta6()),
						new Long(catalogoProveedoresForm.getTxtCuenta7()),
						new Long(catalogoProveedoresForm.getTxtCuenta8()),
						new Long(catalogoProveedoresForm.getTxtCuenta9()),
						new Long(catalogoProveedoresForm.getTxtCuenta10()),
						new Long(catalogoProveedoresForm.getTxtCuenta11()),
						new Long(catalogoProveedoresForm.getTxtCuenta12()),
						new Long(catalogoProveedoresForm.getTxtCuenta13()),
						new Long(catalogoProveedoresForm.getTxtCuenta14()),
						new Long(catalogoProveedoresForm.getTxtCuenta15()),
						new Long(catalogoProveedoresForm.getTxtCuenta16()),
						new Long(catalogoProveedoresForm.getTxtCuenta17())
					);
				

			}	
			
			
			if(!digitoVerificador.equals(new Long(catalogoProveedoresForm.getTxtCuenta18()))){
				catalogoProveedoresForm.setMsg("La cuenta no tiene el digito verificador correcto. El correcto es: "+digitoVerificador);
			}else{
				
				
				catalogoProveedoresForm.setNumCuentaTxt(catalogoProveedoresForm.getTxtCuenta1() + catalogoProveedoresForm.getTxtCuenta2() + catalogoProveedoresForm.getTxtCuenta3() + catalogoProveedoresForm.getTxtCuenta4() + catalogoProveedoresForm.getTxtCuenta5()
						+ catalogoProveedoresForm.getTxtCuenta6() + catalogoProveedoresForm.getTxtCuenta7() + catalogoProveedoresForm.getTxtCuenta8() + catalogoProveedoresForm.getTxtCuenta9() + catalogoProveedoresForm.getTxtCuenta10() + catalogoProveedoresForm.getTxtCuenta11()
						+ catalogoProveedoresForm.getTxtCuenta12() + catalogoProveedoresForm.getTxtCuenta13() + catalogoProveedoresForm.getTxtCuenta14() + catalogoProveedoresForm.getTxtCuenta15() + catalogoProveedoresForm.getTxtCuenta16() + catalogoProveedoresForm.getTxtCuenta17()
						+ catalogoProveedoresForm.getTxtCuenta18());

					
					if (catalogoProveedoresForm.getSelected() == null || catalogoProveedoresForm.getSelected().equals("")) {
						Long idProveedor = getSiafaManejador().getMaxID(RelProveedorDomicilios.class, "id.catProveedores.idProveedor");
						Long idDomicilio = getSiafaManejador().getMaxID(RelProveedorDomicilios.class, "id.domicilios.idDomicilio");
						Long idTelefono = getSiafaManejador().getMaxID(RelProveedorTelefonos.class, "id.telefonos.idTelefono");
						
						
								if (catalogoProveedoresForm.getNumCuentaTxt().length() == 18) {
									mensajePreventivoTipo = validarCuentaYrfcProveedor(catalogoProveedoresForm.getNumCuentaTxt(),
											catalogoProveedoresForm.getRfcTxt(),catalogoProveedoresForm);
									
										if("CUENTA_RFC_VALIDA".equals(mensajePreventivoTipo) || "CUENTA_RFC_MENSAJE_PREVENTIVO".equals(mensajePreventivoTipo)){
											
										CatProveedores catProveedores = new CatProveedores();
										catProveedores.setIdProveedor(idProveedor);
										catProveedores.setNombre(catalogoProveedoresForm.getNombreTxt());
										catProveedores.setContacto(catalogoProveedoresForm.getContactoTxt());
										catProveedores.setEmail(catalogoProveedoresForm.getTxtCorreo());
										catProveedores.setProvRfc(catalogoProveedoresForm.getRfcTxt());
										
										catProveedores.setCatBancos(new CatBancos(Long.parseLong(catalogoProveedoresForm.getCboBancos())));
										catProveedores.setCveTipocuenta(3L);
										catProveedores.setNumCuenta(catalogoProveedoresForm.getNumCuentaTxt());
										catProveedores.setActivo("S");
										
										Domicilios domicilios = new Domicilios();
										domicilios.setIdDomicilio(idDomicilio);
										domicilios.setCatTiposCalle(new CatTiposCalle(Parser.mkLong(catalogoProveedoresForm.getCboCalle())));
										domicilios.setCalle(catalogoProveedoresForm.getTxtCalle());
										domicilios.setNumeroExt(catalogoProveedoresForm.getTxtNoExt());
										domicilios.setNumeroInt(catalogoProveedoresForm.getTxtNoInt());
										domicilios.setCp(catalogoProveedoresForm.getTxtCp());
										List<Cp> listaCP = (List<Cp>) getSiafaManejador().findByProperty("cp", catalogoProveedoresForm.getTxtCp(), Cp.class);
										if (!listaCP.isEmpty()) {
											domicilios.setCatEstados(new CatEstados(listaCP.get(0).getCatEstados().getCveEstado()));
											domicilios.setCatCiudades(new CatCiudades(listaCP.get(0).getCatCiudades().getCveCiudad()));
										}
										domicilios.setColonia(catalogoProveedoresForm.getCboColonia());
					
										RelProveedorDomicilios relProveedorDomicilios = new RelProveedorDomicilios();
										relProveedorDomicilios.setId(new RelProveedorDomiciliosId());
										relProveedorDomicilios.getId().setCatProveedores(new CatProveedores(idProveedor));
										relProveedorDomicilios.getId().setDomicilios(new Domicilios(idDomicilio));
					
										RelAccFinanProv relAccFinanProv = new RelAccFinanProv();
										relAccFinanProv.setId(new RelAccFinanProvId());
										relAccFinanProv.getId().setCatAccesoriosFinanciados(new CatAccesoriosFinanciados(Parser.mkLong(catalogoProveedoresForm.getCboAccesorios())) );
										relAccFinanProv.getId().setCatProveedores(new CatProveedores(idProveedor));
										
										Telefonos telefonos = new Telefonos();
										telefonos.setIdTelefono(idTelefono);
										
										telefonos.setCatTipoTelefonos(new CatTipoTelefonos());
										telefonos.getCatTipoTelefonos().setCveTipoTelefono(Parser.mkLong(catalogoProveedoresForm.getCboTipoTel1()));
										telefonos.setLada(catalogoProveedoresForm.getTxtLada1());
										telefonos.setTelefono(catalogoProveedoresForm.getTxtTel1());
										telefonos.setExtension(catalogoProveedoresForm.getTxtTelExt());
					
										RelProveedorTelefonos relProveedorTelefonos = new RelProveedorTelefonos();
										
										relProveedorTelefonos.setId(new RelProveedorTelefonosId());
										relProveedorTelefonos.getId().setCatProveedores(new CatProveedores(idProveedor));
										relProveedorTelefonos.getId().setTelefonos(new Telefonos(idTelefono));
					
										if (catProveedoresManejador.guardarCatalogoProveedores(catProveedores, domicilios, relProveedorDomicilios, 
												relAccFinanProv, telefonos, relProveedorTelefonos))
					
											catalogoProveedoresForm.setMsg("El Proveedor se Guardo Correctamente....");
										else
											catalogoProveedoresForm.setMsg("Existio un error al Guardar el Proveedor....");
									
									}else if("CUENTA_RFC_REGISTRADOS_NO_GUARDAR".equals(validarCuentaYrfcProveedor(catalogoProveedoresForm.getNumCuentaTxt(),
											catalogoProveedoresForm.getRfcTxt(),catalogoProveedoresForm))){
										catalogoProveedoresForm.setMsg("[Cuenta no Registrada]-> Favor de ingresar una cuenta o RFC distinto ....\n"+mensajePreventivo);
									}
								}
							} else {
								mensajePreventivoTipo = validarCuentaYrfcProveedor(catalogoProveedoresForm.getNumCuentaTxt(),
										catalogoProveedoresForm.getRfcTxt(),catalogoProveedoresForm);
								
								List<SqlCatalogoProveedores> listaJson;
								listaJson = (List<SqlCatalogoProveedores>) CatalogosJSON.convertToList(catalogoProveedoresForm.getSelected(), 
										SqlCatalogoProveedores.class);
				
								for (SqlCatalogoProveedores sql : listaJson) {
									if (catalogoProveedoresForm.getNumCuentaTxt().length() == 18) {
				
										CatProveedores catProveedores = (CatProveedores) getSiafaManejador().findById(sql.getIdProveedor(), CatProveedores.class);
										if(catProveedores.getActivo()==null){
											catProveedores.setActivo("S");
										}else{
											catProveedores.setActivo(catProveedores.getActivo());
										}
										catProveedores.setNombre(catalogoProveedoresForm.getNombreTxt());
										catProveedores.setContacto(catalogoProveedoresForm.getContactoTxt());
										catProveedores.setEmail(catalogoProveedoresForm.getTxtCorreo());
										
										if("CUENTA_RFC_VALIDA".equals(mensajePreventivoTipo) || "CUENTA_RFC_MENSAJE_PREVENTIVO".equals(mensajePreventivoTipo) ){
											catProveedores.setCatBancos(new CatBancos(Long.parseLong(catalogoProveedoresForm.getCboBancos())));
											catProveedores.setCveTipocuenta(3L);
											catProveedores.setNumCuenta(catalogoProveedoresForm.getNumCuentaTxt());		
											catProveedores.setProvRfc(catalogoProveedoresForm.getRfcTxt());
										}
										
										
										List<RelProveedorDomicilios> relProveedoreDomicilios = (List<RelProveedorDomicilios>) getSiafaManejador().findByProperty("id.catProveedores.idProveedor", sql.getIdProveedor(), RelProveedorDomicilios.class);
										Domicilios domicilios = null;
										if (!relProveedoreDomicilios.isEmpty()) {
											domicilios = (Domicilios) getSiafaManejador().findById(relProveedoreDomicilios.get(0).getId().getDomicilios().getIdDomicilio(), Domicilios.class);
											
											domicilios.setCatTiposCalle(new CatTiposCalle(Parser.mkLong(catalogoProveedoresForm.getCboCalle())));
											domicilios.setCalle(catalogoProveedoresForm.getTxtCalle());
											domicilios.setNumeroExt(catalogoProveedoresForm.getTxtNoExt());
											domicilios.setNumeroInt(catalogoProveedoresForm.getTxtNoInt());
											domicilios.setCp(catalogoProveedoresForm.getTxtCp());
											List<Cp> listaCP = (List<Cp>) getSiafaManejador().findByProperty("cp", catalogoProveedoresForm.getTxtCp(), Cp.class);
											if (!listaCP.isEmpty()) {
												domicilios.setCatEstados(new CatEstados(listaCP.get(0).getCatEstados().getCveEstado()));
												domicilios.setCatCiudades(new CatCiudades(listaCP.get(0).getCatCiudades().getCveCiudad()));
											}
				
											domicilios.setColonia(catalogoProveedoresForm.getCboColonia());
										}
				
										String condA = "id.catProveedores.idProveedor = " + sql.getIdProveedor();
										List<RelAccFinanProv> listAcceso;
										listAcceso = (List<RelAccFinanProv>) getSiafaManejador().findByWhere(condA, RelAccFinanProv.class);
				
										RelAccFinanProvId relAccFinanProvId = new RelAccFinanProvId();
										relAccFinanProvId.setCatAccesoriosFinanciados(new CatAccesoriosFinanciados(listAcceso.get(0).getId().getCatAccesoriosFinanciados().getIdAccesorioFinanciado()));
										relAccFinanProvId.setCatProveedores(new CatProveedores(listAcceso.get(0).getId().getCatProveedores().getIdProveedor()));
										RelAccFinanProv relAccFinanProv = (RelAccFinanProv) getSiafaManejador().findById(relAccFinanProvId, RelAccFinanProv.class);
				
										catProveedoresManejador.eliminarRelacionProveedorAccesorio(relAccFinanProv);
				
										relAccFinanProv.getId().setCatProveedores(new CatProveedores(relAccFinanProv.getId().getCatProveedores().getIdProveedor()));
										relAccFinanProv.getId().setCatAccesoriosFinanciados(new CatAccesoriosFinanciados(Parser.mkLong(catalogoProveedoresForm.getCboAccesorios())));
										
				
										List<RelProveedorTelefonos> relProveedorTelefonos = (List<RelProveedorTelefonos>) getSiafaManejador().findByProperty("id.catProveedores.idProveedor", sql.getIdProveedor(), RelProveedorTelefonos.class);
										Telefonos telefonos = null;
										if (!relProveedorTelefonos.isEmpty()) {
											telefonos = (Telefonos) getSiafaManejador().findById(relProveedorTelefonos.get(0).getId().getTelefonos().getIdTelefono(), Telefonos.class);
											
											telefonos.setCatTipoTelefonos(new CatTipoTelefonos(Parser.mkLong(catalogoProveedoresForm.getCboTipoTel1())));
											telefonos.setLada(catalogoProveedoresForm.getTxtLada1());
											telefonos.setTelefono(catalogoProveedoresForm.getTxtTel1());
											telefonos.setExtension(catalogoProveedoresForm.getTxtTelExt());
										}
				
										if (catProveedoresManejador.actualizarCatalogoProveedores(catProveedores, domicilios, telefonos, relAccFinanProv))
											catalogoProveedoresForm.setMsg("El Proveedor se Actualizo Correctamente....\n"+mensajePreventivo);
										else
											catalogoProveedoresForm.setMsg("Existio un error al Guardar el Proveedor....");
									} else
										catalogoProveedoresForm.setMsg("Verifique el Numero de Cuenta, Debe ser de 18 Digitos....");
								}
							}
				
				
				
				
			}
				

		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CatProveedoresAction, guardar " + e.getMessage());			
			SiafaHandlerException.handler(e,catalogoProveedoresForm);
			saveErrors(request,catalogoProveedoresForm.getErrores());
		}finally{
			cargaCombos(catalogoProveedoresForm);
		}
		return mapping.findForward("VENTANA");
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward registrar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CatProveedoresForm catalogoProveedoresForm = (CatProveedoresForm) form;
		try {
			String user = (String)request.getSession().getAttribute("user");
			log.info(user +": Registrar en Catalogo de Proveedores..");
			
			catalogoProveedoresForm.setMsg("");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CatProveedoresAction, registrar " + e.getMessage());			
			SiafaHandlerException.handler(e,catalogoProveedoresForm);
			saveErrors(request,catalogoProveedoresForm.getErrores());
		}finally{
			cargaCombos(catalogoProveedoresForm);
		}
		return mapping.findForward("VENTANA");
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public ActionForward editar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CatProveedoresForm catalogoProveedoresForm = (CatProveedoresForm) form;
		Long idProveedor = 0L;
		try {
			String user = (String)request.getSession().getAttribute("user");
			log.info(user +": Editar en Catalogo de Proveedores..");
			
			List<SqlCatalogoProveedoresDatos> listaJson = new ArrayList<SqlCatalogoProveedoresDatos>();
			List<SqlCatalogoProveedoresDatos> listaProveeDatos = new ArrayList<SqlCatalogoProveedoresDatos>();
			listaJson = (List<SqlCatalogoProveedoresDatos>) CatalogosJSON.convertToList(catalogoProveedoresForm.getSelected(), SqlCatalogoProveedoresDatos.class);
			if (!listaJson.isEmpty()) {
				listaProveeDatos = (List<SqlCatalogoProveedoresDatos>) catProveedoresManejador.consultaCatalogoProveedoresDatos(listaJson.get(0).getIdProveedor() + "");
				idProveedor = listaJson.get(0).getIdProveedor();
			}
			for (SqlCatalogoProveedoresDatos elemento : listaProveeDatos) {
				cargarDatos(elemento, catalogoProveedoresForm,idProveedor);
			}
			catalogoProveedoresForm.setMsg("");
			
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CatProveedoresAction, editar " + e.getMessage());			
			SiafaHandlerException.handler(e,catalogoProveedoresForm);
			saveErrors(request,catalogoProveedoresForm.getErrores());
		}
		return mapping.findForward("VENTANA");
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward banco(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CatProveedoresForm catalogoProveedoresForm = (CatProveedoresForm) form;
		try {
			CatBancos catBancos = (CatBancos) getSiafaManejador().findById(Parser.mkLong(catalogoProveedoresForm.getCboBancos()), CatBancos.class);
			catalogoProveedoresForm.setTxtCuenta1(catBancos.getCveBanco().substring(0, 1));
			catalogoProveedoresForm.setTxtCuenta2(catBancos.getCveBanco().substring(1, 2));
			catalogoProveedoresForm.setTxtCuenta3(catBancos.getCveBanco().substring(2, 3));
			catalogoProveedoresForm.setTxtCuenta4("");
			catalogoProveedoresForm.setTxtCuenta5("");
			catalogoProveedoresForm.setTxtCuenta6("");
			catalogoProveedoresForm.setTxtCuenta7("");
			catalogoProveedoresForm.setTxtCuenta8("");
			catalogoProveedoresForm.setTxtCuenta9("");
			catalogoProveedoresForm.setTxtCuenta10("");
			catalogoProveedoresForm.setTxtCuenta11("");
			catalogoProveedoresForm.setTxtCuenta12("");
			catalogoProveedoresForm.setTxtCuenta13("");
			catalogoProveedoresForm.setTxtCuenta14("");
			catalogoProveedoresForm.setTxtCuenta15("");
			catalogoProveedoresForm.setTxtCuenta16("");
			catalogoProveedoresForm.setTxtCuenta17("");
			catalogoProveedoresForm.setTxtCuenta18("");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CatProveedoresAction, banco " + e.getMessage());			
			SiafaHandlerException.handler(e,catalogoProveedoresForm);
			saveErrors(request,catalogoProveedoresForm.getErrores());
		}finally{
			cargaCombos(catalogoProveedoresForm);
		}
		return mapping.findForward("VENTANA");
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward limpiar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CatProveedoresForm catalogoProveedoresForm = (CatProveedoresForm) form;
		try{
			limpiarPantalla(catalogoProveedoresForm);
			catalogoProveedoresForm.setMsg("");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CatProveedoresAction, limpiar " + e.getMessage());			
			SiafaHandlerException.handler(e,catalogoProveedoresForm);
			saveErrors(request,catalogoProveedoresForm.getErrores());
		}finally{
			cargaCombos(catalogoProveedoresForm);
		}
		return mapping.findForward("VENTANA");		
	}
	
	/**
	 * obtiene la dirección del proveedor
	 * @param cp
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private List<ClaveDescripcion>[] obtenerDireccion(String cp) throws FinanMadridException{
		try {
			List<ClaveDescripcion> arrList[] = new List[3];
			arrList[0] = catProveedoresManejador.obtenerCiudad(cp);
			arrList[1] = catProveedoresManejador.obtenerColonia(cp);
			arrList[2] = catProveedoresManejador.obtenerEstado(cp);
			return arrList;			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerDireccion.");
		}
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public ActionForward cargarCP(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CatProveedoresForm catalogoProveedoresForm = (CatProveedoresForm) form;
		try {
			if (Str.tieneValor(catalogoProveedoresForm.getTxtCp())) {
				List list[] = obtenerDireccion(catalogoProveedoresForm.getTxtCp());
				catalogoProveedoresForm.setLstCiudad(list[0]);
				catalogoProveedoresForm.setLstColonia(list[1]);
				catalogoProveedoresForm.setLstEstado(list[2]);
				if (list[0].isEmpty()) {
					catalogoProveedoresForm.setTxtCp("");
				} 
			}
			
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla CatProveedoresAction, cargarCP " + e.getMessage());			
			SiafaHandlerException.handler(e,catalogoProveedoresForm);
			saveErrors(request,catalogoProveedoresForm.getErrores());
		}finally{
			cargaCombos(catalogoProveedoresForm);
		}
		return mapping.findForward("VENTANA");
	}
	
	/**
	 * carga los datos de consulta a la forma
	 * @param catalogo
	 * @param catalogoProveedoresForm
	 */
	@SuppressWarnings("unchecked")
	public void cargarDatos(SqlCatalogoProveedoresDatos catalogo, CatProveedoresForm catalogoProveedoresForm,Long idProveedor) {
		try {
			if (catalogo.getIdProveedor() != 0l && catalogo.getIdProveedor() != null) {

				catalogoProveedoresForm.setNombreTxt((catalogo.getNombre() == null) ? "" : catalogo.getNombre());
				catalogoProveedoresForm.setContactoTxt((catalogo.getContacto() == null) ? "" : catalogo.getContacto());
				catalogoProveedoresForm.setRfcTxt((catalogo.getProvRfc() == null) ? "" : catalogo.getProvRfc());
				catalogoProveedoresForm.setTxtCorreo((catalogo.getEmail() == null) ? "" : catalogo.getEmail());
				catalogoProveedoresForm.setNumCuentaTxt((catalogo.getNumCuenta() == null) ? "" : catalogo.getNumCuenta());
				if (Parser.isCad(catalogo.getNumCuenta())) {
					catalogoProveedoresForm.setNumCuentaTxt(catalogo.getNumCuenta());
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 0)
						catalogoProveedoresForm.setTxtCuenta1(catalogoProveedoresForm.getNumCuentaTxt().substring(0, 1));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 1)
						catalogoProveedoresForm.setTxtCuenta2(catalogoProveedoresForm.getNumCuentaTxt().substring(1, 2));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 2)
						catalogoProveedoresForm.setTxtCuenta3(catalogoProveedoresForm.getNumCuentaTxt().substring(2, 3));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 3)
						catalogoProveedoresForm.setTxtCuenta4(catalogoProveedoresForm.getNumCuentaTxt().substring(3, 4));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 4)
						catalogoProveedoresForm.setTxtCuenta5(catalogoProveedoresForm.getNumCuentaTxt().substring(4, 5));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 5)
						catalogoProveedoresForm.setTxtCuenta6(catalogoProveedoresForm.getNumCuentaTxt().substring(5, 6));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 6)
						catalogoProveedoresForm.setTxtCuenta7(catalogoProveedoresForm.getNumCuentaTxt().substring(6, 7));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 7)
						catalogoProveedoresForm.setTxtCuenta8(catalogoProveedoresForm.getNumCuentaTxt().substring(7, 8));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 8)
						catalogoProveedoresForm.setTxtCuenta9(catalogoProveedoresForm.getNumCuentaTxt().substring(8, 9));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 9)
						catalogoProveedoresForm.setTxtCuenta10(catalogoProveedoresForm.getNumCuentaTxt().substring(9, 10));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 10)
						catalogoProveedoresForm.setTxtCuenta11(catalogoProveedoresForm.getNumCuentaTxt().substring(10, 11));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 11)
						catalogoProveedoresForm.setTxtCuenta12(catalogoProveedoresForm.getNumCuentaTxt().substring(11, 12));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 12)
						catalogoProveedoresForm.setTxtCuenta13(catalogoProveedoresForm.getNumCuentaTxt().substring(12, 13));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 13)
						catalogoProveedoresForm.setTxtCuenta14(catalogoProveedoresForm.getNumCuentaTxt().substring(13, 14));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 14)
						catalogoProveedoresForm.setTxtCuenta15(catalogoProveedoresForm.getNumCuentaTxt().substring(14, 15));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 15)
						catalogoProveedoresForm.setTxtCuenta16(catalogoProveedoresForm.getNumCuentaTxt().substring(15, 16));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 16)
						catalogoProveedoresForm.setTxtCuenta17(catalogoProveedoresForm.getNumCuentaTxt().substring(16, 17));
					if (catalogoProveedoresForm.getNumCuentaTxt().length() > 17)
						catalogoProveedoresForm.setTxtCuenta18(catalogoProveedoresForm.getNumCuentaTxt().substring(17, 18));
				}

				catalogoProveedoresForm.setCboBancos((String.valueOf(catalogo.getIdBanco()) == null) ? "" : String.valueOf(catalogo.getIdBanco()));
				catalogoProveedoresForm.setCboCalle((String.valueOf(catalogo.getCveTipoCalle()) == null) ? "" : String.valueOf(catalogo.getCveTipoCalle()));
				catalogoProveedoresForm.setTxtCalle((catalogo.getCalle() == null) ? "" : catalogo.getCalle());
				catalogoProveedoresForm.setTxtNoExt((catalogo.getNumeroExt() == null) ? "" : catalogo.getNumeroExt());
				catalogoProveedoresForm.setTxtNoInt((catalogo.getNumeroInt() == null) ? "" : catalogo.getNumeroInt());
				catalogoProveedoresForm.setTxtCp((catalogo.getCp() == null) ? "" : catalogo.getCp());

				catalogoProveedoresForm.setCboCiudad((catalogo.getNombreCiudad() == null) ? "" : catalogo.getNombreCiudad());
				catalogoProveedoresForm.setCboEstado((catalogo.getNombreEstado() == null) ? "" : catalogo.getNombreEstado());
				
				RelProveedorDomicilios relProveedorDomicilios = (RelProveedorDomicilios) getSiafaManejador().findUniqueByProperties(RelProveedorDomicilios.class, "id.catProveedores.idProveedor = ? ", idProveedor);
				if(relProveedorDomicilios!= null){
					Domicilios domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", relProveedorDomicilios.getId().getDomicilios().getIdDomicilio());
					catalogoProveedoresForm.setCboColonia(domicilios.getColonia());
					List list[] = obtenerDireccion(catalogoProveedoresForm.getTxtCp());
					catalogoProveedoresForm.setLstCiudad(list[0]);
					catalogoProveedoresForm.setLstColonia(list[1]);
					catalogoProveedoresForm.setLstEstado(list[2]);
				}

				
				catalogoProveedoresForm.setCboTipoTel1((String.valueOf(catalogo.getCveTipoTelefono()) == null) ? "" : String.valueOf(catalogo.getCveTipoTelefono()));
				catalogoProveedoresForm.setTxtTel1((catalogo.getTelefono() == null) ? "" : catalogo.getTelefono());
				catalogoProveedoresForm.setTxtLada1((catalogo.getLada() == null) ? "" : catalogo.getLada());
				catalogoProveedoresForm.setTxtTelExt((catalogo.getExtension() == null) ? "" : catalogo.getExtension());

				catalogoProveedoresForm.setCboAccesorios(((catalogo.getIdAccesorioFinanciado() + "") == null) ? "" : catalogo.getIdAccesorioFinanciado() + "");
				if(catalogo.getActivo() != null){
					catalogoProveedoresForm.setComboEstatus(catalogo.getActivo());
					if("S".equals(catalogo.getActivo())){
//						catalogoProveedoresForm.setComboEstatus("S");
						catalogoProveedoresForm.setTxtActivo("ACTIVO");
					}
					if("N".equals(catalogo.getActivo())){
//						catalogoProveedoresForm.setComboEstatus("N");
						catalogoProveedoresForm.setTxtActivo("INACTIVO");
					}
				}
				
			}
		} catch (Exception e) {
			SiafaHandlerException.handler(e, catalogoProveedoresForm);
		}finally{
			cargaCombos(catalogoProveedoresForm);
		}
	}
	
	
	/**
	 * setea los combos de la pantalla
	 * @param catalogoProveedoresForm
	 */
	@SuppressWarnings("unchecked")
	private void cargaCombos(CatProveedoresForm catalogoProveedoresForm) {
		try {
			
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.BANCOS_PROVEEDORES_NEGADOS);
			
			String cond = "idBanco not in("+catParametros.getValor()+")";
			List<CatBancos> listBancos;
			listBancos = (List<CatBancos>) getSiafaManejador().findByWhere(cond, CatBancos.class);
			List<ClaveDescripcion> listaBancosF = new ArrayList<ClaveDescripcion>();
			if (!listBancos.isEmpty()) {
				for (CatBancos elemento : listBancos) {
					listaBancosF.add(new ClaveDescripcion(elemento.getIdBanco(), elemento.getDescripcion()));
				}
				catalogoProveedoresForm.setLstBancos(listaBancosF);
			}

			List<ClaveDescripcion> listAccFinanc = (List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(CatAccesoriosFinanciados.class, "idAccesorioFinanciado", "descripcion");
			catalogoProveedoresForm.setLstTipoProd(listAccFinanc);

			catalogoProveedoresForm.setLstCalle(getCatalogosService().getCatalogoComoClaveDescripcion(CatTiposCalle.class, "cveTipoCalle", "descripcion"));
			catalogoProveedoresForm.setLstTipoTel1(getCatalogosService().getCatalogoComoClaveDescripcion(CatTipoTelefonos.class, "cveTipoTelefono", "descripcion"));
			if (!Parser.isCad(catalogoProveedoresForm.getTxtCp())) {
				catalogoProveedoresForm.setLstCiudad(new ArrayList<ClaveDescripcion>());
				catalogoProveedoresForm.setLstColonia(new ArrayList<ClaveDescripcion>());
				catalogoProveedoresForm.setLstEstado(new ArrayList<ClaveDescripcion>());
			} else {
				List list[] = obtenerDireccion(catalogoProveedoresForm.getTxtCp());
				catalogoProveedoresForm.setLstCiudad(list[0]);
				catalogoProveedoresForm.setLstColonia(list[1]);
				catalogoProveedoresForm.setLstEstado(list[2]);
			}
			catalogoProveedoresForm.setCboTipoTel1("2");
			
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e, catalogoProveedoresForm);
		}
	}
	
	/**
	 * obtiene lista de identificadores de bancos
	 * @return
	 */
	public List<Long> obtenIdsBancos() {
		String[] idsBancos = Parametros.ID_BANCOS_FMM.split(",");
		List<Long> bancos = new ArrayList<Long>();
		for (int i = 0; i < idsBancos.length; i++) {
			bancos.add(new Long(idsBancos[i]));
		}
		return bancos;
	}

	/**
	 * limpia datos de pantalla
	 * @param forma
	 */
	public void limpiarPantalla(CatProveedoresForm forma){
		forma.setNombreTxt("");
		forma.setContactoTxt("");
		forma.setRfcTxt("");
		forma.setTxtCorreo("");
		forma.setCboBancos("");
		forma.setNumCuentaTxt("");
		forma.setTxtCuenta1(""); forma.setTxtCuenta2("");
		forma.setTxtCuenta3("");forma.setTxtCuenta4("");
		forma.setTxtCuenta5("");forma.setTxtCuenta6("");
		forma.setTxtCuenta7("");forma.setTxtCuenta8("");
		forma.setTxtCuenta9("");forma.setTxtCuenta10("");
		forma.setTxtCuenta11("");forma.setTxtCuenta12("");
		forma.setTxtCuenta13("");forma.setTxtCuenta14("");
		forma.setTxtCuenta15("");forma.setTxtCuenta16("");
		forma.setTxtCuenta17("");forma.setTxtCuenta18("");
		forma.setCboCalle("");
		forma.setTxtCalle("");
		forma.setTxtNoExt("");
		forma.setTxtNoInt("");
		forma.setTxtCp("");
		forma.setLstCiudad(new ArrayList<ClaveDescripcion>());
		forma.setLstColonia(new ArrayList<ClaveDescripcion>());
		forma.setLstEstado(new ArrayList<ClaveDescripcion>());
		forma.setCboTipoTel1("1");
		forma.setTxtLada1("");
		forma.setTxtTel1("");
		forma.setTxtTelExt("");
		forma.setMsg("");
		forma.setHdmodif("");
		forma.setCboAccesorios("");
	}
	
	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}
	public void setCatProveedoresManejador(
			CatalogoProveedoresService catProveedoresManejador) {
		this.catProveedoresManejador = catProveedoresManejador;
	}

}
