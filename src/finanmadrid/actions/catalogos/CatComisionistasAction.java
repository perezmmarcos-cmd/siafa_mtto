package finanmadrid.actions.catalogos;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.fmm.archivos.Archivo;
import org.fmm.archivos.ArchivoException;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.beans.comision.ComisionistaBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.DigitoVerificadorNumeracion;
import finanmadrid.constantes.SiafaConstantes.TipoComisionista;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.comisionistas.ComisionistasService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.operaciones.CalculoDigitoVerificadorManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.CatComisionistasForm;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.FmatfTCatTipoComisionista;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.FmatfTCtasComisionista;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.SqlTelefonos;
import finanmadrid.persistencia.pojo.catalogos.RechazadosHacienda;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * 
 * @author AMARROQUIN
 * @version 29/07/2015 - Reingenier�a
 *
 */
public class CatComisionistasAction extends MenuSiafaAction {
	private static final Log log = LogFactory.getLog(CatComisionistasAction.class);
	
	private CatalogosService catalogosService;
	private ComisionistasService comisionistasManejador;
	private DomiciliosService domiciliosManejador;

	/**
	 * 
	 */
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		CatComisionistasForm forma = (CatComisionistasForm) form;
		forma.setCargar(0L);
		if ("lista".equals(forma.getSubOp())) {
			log.info(forma.getUsr() + ": Consultar datos de formulario de Catalogo de Comisionistas...");
			RegistroTiempos tiempo = new RegistroTiempos("COMISION_CATALOGO_COMISIONISTAS","CONSULTAR");
			forma.setLstDatosComisionista(comisionistasManejador.consultarComisionista(forma.getComisionista()));
			tiempo.imprimir();

		} else if ("cveBanco".equals(forma.getSubOp())) {
			
			cargarDatosNoBanco(forma);
			log.info(forma.getUsr() + ": cveBanco de Catalogo de Comisionistas...");
			forma.setLstDatosComisionista(null);
			String[] cuenta = comisionistasManejador.consultarBanco(forma.getComisionista().getIdBanco());
			forma.setTxtCuenta1(cuenta[0]);
			forma.setTxtCuenta2(cuenta[1]);
			forma.setTxtCuenta3(cuenta[2]);
			forma.setTxtValCuenta1(cuenta[0]);
			forma.setTxtValCuenta2(cuenta[1]);
			forma.setTxtValCuenta3(cuenta[2]);
			forma.setTxtCuenta4(""); forma.setTxtCuenta5(""); forma.setTxtCuenta6("");
			forma.setTxtCuenta7(""); forma.setTxtCuenta8(""); forma.setTxtCuenta9("");
			forma.setTxtCuenta10(""); forma.setTxtCuenta11(""); forma.setTxtCuenta12("");
			forma.setTxtCuenta13(""); forma.setTxtCuenta14(""); forma.setTxtCuenta15("");
			forma.setTxtCuenta16(""); forma.setTxtCuenta17(""); forma.setTxtCuenta18("");
			
		} else if ("cargar".equals(forma.getSubOp())) {
			
			log.info(forma.getUsr() + ": Cargar datos de Catalogo de Comisionistas...");
			RegistroTiempos tiempo = new RegistroTiempos("COMISION_CATALOGO_COMISIONISTAS","CONSULTAR");
			forma.setLstDatosComisionista(null);
			cargarDatos(forma);
			tiempo.imprimir();
			
		}else if ("reporte".equals(forma.getSubOp())) {
			log.info(forma.getUsr() + ": Consultar datos de formulario de Catalogo de Comisionistas...");
			RegistroTiempos tiempo = new RegistroTiempos("COMISION_CATALOGO_COMISIONISTAS","CONSULTAR");
			forma.setLstDatosComisionista(comisionistasManejador.consultarComisionista(forma.getComisionista()));
			if(forma.getLstDatosComisionista().size()==0) {
				throw new ValidationException("error.validacion","El criterio de busqueda no arrojo resultados");
			}
			tiempo.imprimir();
			try {
				
				String encabezado ="TIPO_PERSONA,TIPO_COMISIONISTA,NOMBRE,PATERNO,MATERNO,RFC,EMAIL,BANCO,TIPO_CUENTA,CUENTA,ESTATUS,CURP,FECHA_ALTA,USUARIO_MOD,FECHA_MOD,ID_COMISIONISTA";
				
				generadorExcel.generarArchivoCsv(encabezado,Archivos.CAT_COMISIONISTAS, 
						response, forma.getLstDatosComisionista());
				forma.setForward(null);
			} catch (ArchivoException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} 
	}
	
	/**
	 * 
	 */
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		CatComisionistasForm forma = (CatComisionistasForm) form;
		forma.setCargar(0L);
		Long digitoVerificador = 0L;
		
		if(DigitoVerificadorNumeracion.TARJETA_DEBITO.getId().equals(forma.getComisionista().getCveTipoCuenta())){
			digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(
					DigitoVerificadorNumeracion.TARJETA_DEBITO,
					new Long(forma.getTxtCuenta1()),
					new Long(forma.getTxtCuenta2()),
					new Long(forma.getTxtCuenta3()),
					new Long(forma.getTxtCuenta4()),
					new Long(forma.getTxtCuenta5()),
					new Long(forma.getTxtCuenta6()),
					new Long(forma.getTxtCuenta7()),
					new Long(forma.getTxtCuenta8()),
					new Long(forma.getTxtCuenta9()),
					new Long(forma.getTxtCuenta10()),
					new Long(forma.getTxtCuenta11()),
					new Long(forma.getTxtCuenta12()),
					new Long(forma.getTxtCuenta13()),
					new Long(forma.getTxtCuenta14()),
					new Long(forma.getTxtCuenta15()),
					null,
					null
				);
			
			if(!digitoVerificador.equals(new Long(forma.getTxtCuenta16()))){
				
					throw new ValidationException("error.validacion","La cuenta no tiene el digito verificador correcto. El correcto es: "+digitoVerificador);
			}
			
			
		}else if(DigitoVerificadorNumeracion.CLABE_INTERBANCARIA.getId().equals(forma.getComisionista().getCveTipoCuenta())){
			digitoVerificador = CalculoDigitoVerificadorManejador.consultarCalculoDigitoVerificador(
					DigitoVerificadorNumeracion.CLABE_INTERBANCARIA,
					new Long(forma.getTxtCuenta1()),
					new Long(forma.getTxtCuenta2()),
					new Long(forma.getTxtCuenta3()),
					new Long(forma.getTxtCuenta4()),
					new Long(forma.getTxtCuenta5()),
					new Long(forma.getTxtCuenta6()),
					new Long(forma.getTxtCuenta7()),
					new Long(forma.getTxtCuenta8()),
					new Long(forma.getTxtCuenta9()),
					new Long(forma.getTxtCuenta10()),
					new Long(forma.getTxtCuenta11()),
					new Long(forma.getTxtCuenta12()),
					new Long(forma.getTxtCuenta13()),
					new Long(forma.getTxtCuenta14()),
					new Long(forma.getTxtCuenta15()),
					new Long(forma.getTxtCuenta16()),
					new Long(forma.getTxtCuenta17())
				);
			
			if(!digitoVerificador.equals(new Long(forma.getTxtCuenta18()))){
				throw new ValidationException("error.validacion","La cuenta no tiene el digito verificador correcto. El correcto es: "+digitoVerificador);
			}
			
		}
		
		if ("registrar".equals(forma.getSubOp())) {
			String descripcion ="El comisionista fue registrado pantalla.";
			if(forma.getComisionista()!= null){
				if(forma.getComisionista().getComRfc()!= null){
					RechazadosHacienda noAutorizado = (RechazadosHacienda) siafaManejador.findUniqueByProperties(RechazadosHacienda.class, "rfc = ? and catStatusUsuario.cveStatusUsuario = ? ", forma.getComisionista().getComRfc().trim(),1l);
						if (noAutorizado != null) {
							forma.getComisionista().setIdEstatus(3L);
							forma.setMensajeHacienda("El comisionista con RFC "+forma.getComisionista().getComRfc()+" se encuentra en la lista de NO AUTORIZADOS por la Secretar�a de Hacienda.");
							//throw new ValidationException("error.validacion","El comisionista con RFC "+forma.getComisionista().getComRfc()+" se encuentra en la lista de NO AUTORIZADOS por la Secretar�a de Hacienda.");
						}				
				}
			}			
			log.info(forma.getUsr() + ": Registrar datos de formulario de Catalogo de Comisionistas...");
			RegistroTiempos tiempo = new RegistroTiempos("COMISION_CATALOGO_COMISIONISTAS","GUARDAR");
			forma.getComisionista().setNumCuenta(forma.getCuenta());
			forma.getComisionista().setNumCuentaVal(forma.getValCuenta());
			
			forma.getComisionista().setFechaModificacion(new Date());
			forma.getComisionista().setUsuario(forma.getUser().getUsuario());
			
			comisionistasManejador.guardarDatos(forma.getComisionista(), forma.getDomicilio(), forma.getTelefono());
			comisionistasManejador.guardarBitacora(forma.getComisionista(), forma.getUser().getIdUsuario(),forma.getDomicilio().getCp(),descripcion);
			System.out.println("Se guardo la bitacora del comisionista por actualizacion pantalla, idcomisionista:" + forma.getComisionista().getIdComisionista());
			
			forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","El comisionista"));
			tiempo.imprimir();

		} else if ("modificar".equals(forma.getSubOp())) {
			String descripcion ="El comisionista fue actualizado pantalla.";
			if(forma.getComisionista()!= null){
				if(forma.getComisionista().getComRfc()!= null){
					RechazadosHacienda noAutorizado = (RechazadosHacienda) siafaManejador.findUniqueByProperties(RechazadosHacienda.class, "rfc = ? and catStatusUsuario.cveStatusUsuario = ? ", forma.getComisionista().getComRfc().trim(),1l);
						if (noAutorizado != null) {
							//forma.getComisionista().setIdEstatus(3L);
							//forma.setMensajeHacienda("El comisionista con RFC "+forma.getComisionista().getComRfc()+" se encuentra en la lista de NO AUTORIZADOS por la Secretar�a de Hacienda.");
							throw new ValidationException("error.validacion","El comisionista con RFC "+forma.getComisionista().getComRfc()+" se encuentra en la lista de NO AUTORIZADOS por la Secretar�a de Hacienda.");
						}				
				}
			}	
			log.info(forma.getUsr() + ": Modifica datos de Catalogo de Comisionistas...");
			RegistroTiempos tiempo = new RegistroTiempos("COMISION_CATALOGO_COMISIONISTAS","MODIFICAR");
			forma.getComisionista().setNumCuenta(forma.getCuenta());
			forma.getComisionista().setNumCuentaVal(forma.getValCuenta());
			
			forma.getComisionista().setFechaModificacion(new Date());
			forma.getComisionista().setUsuario(forma.getUser().getUsuario());
			
			if(forma.getComisionista().getIdComisionista()== null){
				throw new ValidationException("error.validacion","El comisionista es nuevo, debe Registrar en lugar de Modificar: ");
			}
			String ctaComisionista = forma.getComisionista().getIdComisionista().toString() + ","+
					forma.getComisionista().getNumCuenta() +  ","+
					forma.getComisionista().getIdBanco().toString() + ","+ 
					forma.getComisionista().getCveTipoCuenta().toString();
			
			
			comisionistasManejador.actualizaCuentas(ctaComisionista , 
					forma.getCtaSeleccionada(),
					forma.getAgregarCta());	
			
			
					comisionistasManejador.guardarDatosComisionista(forma.getComisionista(),
					forma.getDomicilio(),
					forma.getCtaSeleccionada());
			
			comisionistasManejador.guardarBitacora(forma.getComisionista(), forma.getUser().getIdUsuario(),(forma.getDomicilio()==null?"":forma.getDomicilio().getCp()),descripcion);
			System.out.println("Se guardo la bitacora del comisionista por actualizacion pantalla, idcomisionista:" + forma.getComisionista().getIdComisionista());
			
			forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","El comisionista"));
			tiempo.imprimir();
			forma.setCtaSeleccionada("");
		}
		
		cargarDatos(forma);
		request.removeAttribute("lstCuentasComisionistaResul");
		request.setAttribute("lstCuentasComisionistaResul", forma.getLstCuentasComisionista());
		forma.setAgregarCta(null);
	}
	
	/**
	 * 
	 */
	protected void limpiar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException {
		CatComisionistasForm forma = (CatComisionistasForm) form;
		log.info(forma.getUsr() + ": Limpiar datos de formulario de Catalogo de Comisionistas...");
		forma.setCargar(0L);
		forma.setLstDatosComisionista(null);
		limpiar(forma);
	}
	
	protected void eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {}
	
	protected void cancelar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {}
	
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {}
	
	protected void cargarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {}
	

	
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CatComisionistasForm forma = (CatComisionistasForm) form;
		obtenerCatalogos(forma, request.getSession());
		request.removeAttribute("lstDatosComisionistaResul");
		request.setAttribute("lstDatosComisionistaResul", forma.getLstDatosComisionista());
		
	}
	
	private void obtenerCatalogos(CatComisionistasForm forma, HttpSession session) throws FinanMadridException {
		log.debug( "Cargando catalogos comisionistas... ");
		try {

			forma.setListaCalles(catalogosService.getCatalogoComoClaveDescripcion(CatTiposCalle.class,"cveTipoCalle","descripcion",Order.asc("descripcion")));
			forma.setListTipoDomicilio(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTiposDomicilios.class,"idTiposDomicilios","descripcion",Order.asc("descripcion")));
			forma.setLstBancos(catalogosService.getCatalogoComoClaveDescripcion(CatBancos.class,"idBanco","descripcion",Order.asc("descripcion")));
			forma.setLstTipoCuenta(catalogosService.getCatalogoComoClaveDescripcion(CatTiposCuenta.class,"cveTipoCuenta","descripcion",Order.asc("descripcion")));
			if(forma.getComisionista()!=null && forma.getComisionista().getTipoPersona()!=null) {
				forma.setTipoComisionistaList(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTipoComisionista.class,
						"idTipoComisionista","descripcion",true,"idTipoPersona", 0L,forma.getComisionista().getTipoPersona() ));
			}else {
				forma.setTipoComisionistaList(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTipoComisionista.class,"idTipoComisionista","descripcion",Order.asc("descripcion")));
			}
				
			
			
			forma.setLstTipoTel(catalogosService.getCatalogoComoClaveDescripcion(CatTipoTelefonos.class,"cveTipoTelefono","descripcion",Order.asc("descripcion")));
			
			if (Str.tieneValor(forma.getDomicilio().getCp())) {
				forma.setListEdo(domiciliosManejador.consultarCatalogoEstados(forma.getDomicilio().getCp()));
				forma.setListCd(domiciliosManejador.consultarCatalogoCiudades(forma.getDomicilio().getCp()));
				forma.setListCol(domiciliosManejador.consultarCatalogoColonias(forma.getDomicilio().getCp()));
			}
			
			
			forma.setTiposComisionistaFisica("");
			forma.setTiposComisionistaMoral("");
			String tiposComisionFis="";
			String tiposComisionMor="";
			@SuppressWarnings("unchecked")
			List<FmatfTCatTipoComisionista> resultFis  =(List<FmatfTCatTipoComisionista>) catalogosService.findCatalog(FmatfTCatTipoComisionista.class, true, "idTipoPersona", 0L,1L);
			for(FmatfTCatTipoComisionista fisica:resultFis) {
				tiposComisionFis = tiposComisionFis +fisica.getIdTipoComisionista().toString()+",";
			}
			
			
			@SuppressWarnings("unchecked")
			List<FmatfTCatTipoComisionista> resultMor  =(List<FmatfTCatTipoComisionista>) catalogosService.findCatalog(FmatfTCatTipoComisionista.class, true, "idTipoPersona", 0L,2L);
			for(FmatfTCatTipoComisionista moral:resultMor) {
				tiposComisionMor = tiposComisionMor +moral.getIdTipoComisionista().toString()+",";
			}		
			forma.setTiposComisionistaFisica(tiposComisionFis);
			forma.setTiposComisionistaMoral(tiposComisionMor);
			
			forma.setLstTipoPersona(catalogosService.getCatalogoComoClaveDescripcion(CatPersonas.class, "tipoPersona", "descripcion", Order.asc("descripcion")));
						
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general"," Al consultar catalogos");
		}
		
	}
	
	
	private void cargarDatos(CatComisionistasForm forma) throws FinanMadridException {
		try {
			if (forma.getComisionista() != null && forma.getComisionista().getIdComisionista() != null) {

				CatComisionistas catComisionista = new CatComisionistas();
				catComisionista = (CatComisionistas) siafaManejador.findById(Parser.mkLong(forma.getHdmodif()), CatComisionistas.class);
				BeanUtils.copyProperties(forma.getComisionista(), catComisionista);
				forma.getComisionista().setCveTipoCuenta(catComisionista.getCatTiposCuenta().getCveTipoCuenta());
				forma.getComisionista().setIdBanco(catComisionista.getCatBancos().getIdBanco());
				forma.getComisionista().setIdEstatus(catComisionista.getFmatfTEstatusComisionista().getIdEstatusComisionista());

				//se permite la captura de domicilio
				forma.setCargar(0L);
				
				//tipo comisionista asimilados
//				if(catComisionista.getFmatfTCatTipoComisionista()!=null &&
//						catComisionista.getFmatfTCatTipoComisionista().getIdTipoComisionista().intValue() ==TipoComisionista.COMISIONISTA.getId()) {
//					forma.setCargar(0L);
//				}else {
//					forma.setCargar(1L);
//				}
				 
				if(catComisionista.getCatPersonas().getTipoPersona()==1L &&
						"".equals(forma.getComisionista().getComRfc())==false ) {//PAMR7301196W1 
					forma.getComisionista().getComRfc().substring(4,10);
					Date fecha = Parser.mkDate(forma.getComisionista().getComRfc().substring(4,10), "yyMMdd");
					String sFecha = Parser.shDate(fecha);
					forma.setFechaNacimiento( sFecha);
				}else {
					forma.setFechaNacimiento("");
				}
				
				if(catComisionista.getFmatfTCatTipoComisionista()!=null){
					forma.getComisionista().setIdTipoComisionista(catComisionista.getFmatfTCatTipoComisionista().getIdTipoComisionista());
				}
				
				forma.getComisionista().setTipoPersona(catComisionista.getCatPersonas().getTipoPersona());						
				
				if (catComisionista.getNumCuenta() != null) {
					forma.setTxtCuenta1(validarLimite(catComisionista.getNumCuenta(), 0, 1));
					forma.setTxtCuenta2(validarLimite(catComisionista.getNumCuenta(), 1, 2));
					forma.setTxtCuenta3(validarLimite(catComisionista.getNumCuenta(), 2, 3));
					forma.setTxtCuenta4(validarLimite(catComisionista.getNumCuenta(), 3, 4));
					forma.setTxtCuenta5(validarLimite(catComisionista.getNumCuenta(), 4, 5));
					forma.setTxtCuenta6(validarLimite(catComisionista.getNumCuenta(), 5, 6));
					forma.setTxtCuenta7(validarLimite(catComisionista.getNumCuenta(), 6, 7));
					forma.setTxtCuenta8(validarLimite(catComisionista.getNumCuenta(), 7, 8));
					forma.setTxtCuenta9(validarLimite(catComisionista.getNumCuenta(), 8, 9));
					forma.setTxtCuenta10(validarLimite(catComisionista.getNumCuenta(), 9, 10));
					forma.setTxtCuenta11(validarLimite(catComisionista.getNumCuenta(), 10, 11));
					forma.setTxtCuenta12(validarLimite(catComisionista.getNumCuenta(), 11, 12));
					forma.setTxtCuenta13(validarLimite(catComisionista.getNumCuenta(), 12, 13));
					forma.setTxtCuenta14(validarLimite(catComisionista.getNumCuenta(), 13, 14));
					forma.setTxtCuenta15(validarLimite(catComisionista.getNumCuenta(), 14, 15));
					forma.setTxtCuenta16(validarLimite(catComisionista.getNumCuenta(), 15, 16));
					forma.setTxtCuenta17(validarLimite(catComisionista.getNumCuenta(), 16, 17));
					forma.setTxtCuenta18(validarLimite(catComisionista.getNumCuenta(), 17, 18));
				}
				forma.setDomicilio(comisionistasManejador.consultarDomicilio(Parser.mkLong(forma.getHdmodif())));
				forma.setTelefono(comisionistasManejador.consultarTelefono(Parser.mkLong(forma.getHdmodif())));
				
				@SuppressWarnings("unchecked")
				List <FmatfTCtasComisionista>  lstCtas = new ArrayList<FmatfTCtasComisionista>();
				lstCtas =  (List<FmatfTCtasComisionista>) siafaManejador.findByProperty("id.idComisionista",catComisionista.getIdComisionista() , FmatfTCtasComisionista.class, Order.asc("id.numCuenta"));
				forma.setLstCuentasComisionista(lstCtas);
				
				
				
			} else {
				forma.setMsg("No existen Datos del Comisionista...");
			}
			
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al cargar datos en pantalla.");
		}
		
	}

	private void cargarDatosNoBanco(CatComisionistasForm forma) throws FinanMadridException {
		try {
			if (forma.getComisionista() != null && forma.getComisionista().getIdComisionista() != null) {
	
				CatComisionistas catComisionista = new CatComisionistas();
				catComisionista = (CatComisionistas) siafaManejador.findById(Parser.mkLong(forma.getHdmodif()), CatComisionistas.class);
				BeanUtils.copyProperties(forma.getComisionista(), catComisionista);
//				forma.setCargar(1L);
				forma.setCargar(0L);
				
				if(catComisionista.getFmatfTCatTipoComisionista()!=null){
					forma.getComisionista().setIdTipoComisionista(catComisionista.getFmatfTCatTipoComisionista().getIdTipoComisionista());
				}
				
				forma.getComisionista().setTipoPersona(catComisionista.getCatPersonas().getTipoPersona());						
				
				forma.setDomicilio(comisionistasManejador.consultarDomicilio(Parser.mkLong(forma.getHdmodif())));
				forma.setTelefono(comisionistasManejador.consultarTelefono(Parser.mkLong(forma.getHdmodif())));
				
			} else {
				forma.setMsg("No existen Datos del Comisionista...");
			}
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al cargar datos de banco en pantalla.");
		}
	}
	
	private String validarLimite(String s, int posicionInicial, int posicionFinal) {
		String retorno = "";
		if (s.length() >= posicionFinal && posicionFinal > posicionInicial) {
			retorno = s.substring(posicionInicial, posicionFinal);
		}
		return retorno;
	}
	
	private void limpiar(CatComisionistasForm forma){
		
		forma.setDomicilio(new SqlDomicilios());
		forma.setTelefono(new SqlTelefonos());
		forma.setComisionista(new ComisionistaBean());
		forma.setLstDatosComisionista(new ArrayList<CatComisionistas>());
		
		forma.setTxtCuenta1(""); forma.setTxtCuenta2("");
		forma.setTxtCuenta3("");forma.setTxtCuenta4("");
		forma.setTxtCuenta5("");forma.setTxtCuenta6("");
		forma.setTxtCuenta7("");forma.setTxtCuenta8("");
		forma.setTxtCuenta9("");forma.setTxtCuenta10("");
		forma.setTxtCuenta11("");forma.setTxtCuenta12("");
		forma.setTxtCuenta13("");forma.setTxtCuenta14("");
		forma.setTxtCuenta15("");forma.setTxtCuenta16("");
		forma.setTxtCuenta17("");forma.setTxtCuenta18("");
		
		forma.setTxtValCuenta1(""); forma.setTxtValCuenta2("");
		forma.setTxtValCuenta3("");forma.setTxtValCuenta4("");
		forma.setTxtValCuenta5("");forma.setTxtValCuenta6("");
		forma.setTxtValCuenta7("");forma.setTxtValCuenta8("");
		forma.setTxtValCuenta9("");forma.setTxtValCuenta10("");
		forma.setTxtValCuenta11("");forma.setTxtValCuenta12("");
		forma.setTxtValCuenta13("");forma.setTxtValCuenta14("");
		forma.setTxtValCuenta15("");forma.setTxtValCuenta16("");
		forma.setTxtValCuenta17("");forma.setTxtValCuenta18("");

		forma.setFechaNacimiento("");
		forma.setMsg("");
		forma.setHdmodif("");
	}
	
	

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setComisionistasManejador(ComisionistasService comisionistasManejador) {
		this.comisionistasManejador = comisionistasManejador;
	}

	public void setDomiciliosManejador(DomiciliosService domiciliosManejador) {
		this.domiciliosManejador = domiciliosManejador;
	}

	
	
}