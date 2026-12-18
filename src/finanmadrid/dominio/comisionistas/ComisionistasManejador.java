package finanmadrid.dominio.comisionistas;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;
import org.hibernate.criterion.Order;

import finanmadrid.beans.comision.CargaMasivaCatalogoComisionistaBean;
import finanmadrid.beans.comision.ComisionistaBean;
import finanmadrid.beans.comision.PagoComisionImportesBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes.ContaAsiento;
import finanmadrid.constantes.SiafaConstantes.TipoComisionista;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.comisiones.CatalogoComisionesValidador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.catalogos.ComisionistasCriteriaFilter;
import finanmadrid.persistencia.filters.operaciones.ComisionCriteriaFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.cedida.ComisionCedidaCuentasContablesSqlFilter;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatFormasPago;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraComisionistas;
import finanmadrid.persistencia.pojo.FmatfTCatTipoComisionista;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTCtasComisionista;
import finanmadrid.persistencia.pojo.FmatfTCtasComisionistaId;
import finanmadrid.persistencia.pojo.FmatfTEstatusComisionista;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.RelComisionistaDomicilios;
import finanmadrid.persistencia.pojo.RelComisionistaDomiciliosId;
import finanmadrid.persistencia.pojo.RelComisionistaOperaciones;
import finanmadrid.persistencia.pojo.RelComisionistaOperacionesId;
import finanmadrid.persistencia.pojo.RelComisionistaTelefonos;
import finanmadrid.persistencia.pojo.RelComisionistaTelefonosId;
import finanmadrid.persistencia.pojo.SqlComisionCedidaCuentasContables;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.SqlTelefonos;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwComisionActual;
import finanmadrid.persistencia.pojo.catalogos.RechazadosHacienda;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * 
 * 
 * @author cchora
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class ComisionistasManejador extends SiafaManejador implements ComisionistasService {
	private static Log log = LogFactory.getLog(ComisionistasManejador.class);
	
	private FilterService filterService;
	private ContabilidadService contabilidadManejador;
	private ImpuestosService impuestosManejador;
	private DomiciliosService domiciliosManejador;
	private TelefonosService telefonosManejador;
	private LectorExcel<CargaMasivaCatalogoComisionistaBean> lectorExcel;	
	private ArchivosService archivosManejador;

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ConsultaComisionesService#guardarRelacionComisionesConfiguracionGeneral(java.lang.String, java.io.InputStream, java.lang.Long, boolean)
	 */
	public void guardarCatalogoComisionistaConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar,HttpServletRequest request) throws FinanMadridException{
		List<CargaMasivaCatalogoComisionistaBean> list = null;
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			if(validadorOguardar){
				list = lectorExcel.leerExcelComision(ArchivosExcelHoja.CARGA_CAT_COMISIONISTAS,nombreArchivo, contenido, CargaMasivaCatalogoComisionistaBean.class, idUsuario, bitacora, 
						new CatalogoComisionesValidador<CargaMasivaCatalogoComisionistaBean>(getSiafaDAO(), filterService,"CARGA_CAT_COMISIONISTAS",domiciliosManejador));
			}else{
				list = lectorExcel.leerExcelComision(ArchivosExcelHoja.CARGA_CAT_COMISIONISTAS_TEST,nombreArchivo, contenido, CargaMasivaCatalogoComisionistaBean.class, idUsuario, bitacora, 
						new CatalogoComisionesValidador<CargaMasivaCatalogoComisionistaBean>(getSiafaDAO(), filterService,"CARGA_CAT_COMISIONISTAS_TEST",domiciliosManejador));
			}
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}

			int i = 1;
			int cont = 0;

			for (CargaMasivaCatalogoComisionistaBean element : list) {
				if("ERROR_AL_GUARDAR".equals(element.getDeterminanteGuardarDato())){
					cont++;
				}
			}
			
			for (CargaMasivaCatalogoComisionistaBean element : list) {
				try {
					ComisionistaBean comisionista = new ComisionistaBean();
					
					CatComisionistas catComisionistas = (CatComisionistas) findUniqueByProperties(CatComisionistas.class, "comRfc = ? ", element.getRfcComisionista());
					if(catComisionistas!=null){
						comisionista.setIdComisionista(catComisionistas.getIdComisionista());
					}

//					List<CatComisionistas> comisionistaslist = (List<CatComisionistas>) findByProperties(CatComisionistas.class, "comRfc = ? and numCuenta = ? ",element.getRfcComisionista(),element.getCuenta());
//					if(!comisionistaslist.isEmpty()){
//						if( comisionistaslist.size() >1){
//							for (CatComisionistas catComisionistas2 : comisionistaslist) {
//								comisionista.setIdComisionista(catComisionistas2.getIdComisionista());
//							}
//						}	
//					}
					
					String tipoPersona = "";
					if("F".equals(element.getTipoPersona())){
						tipoPersona = "FISICA";
					}else if("M".equals(element.getTipoPersona())){
						tipoPersona = "MORAL";
					}
					
					if("FISICA".equals(tipoPersona)){
						comisionista.setTipoPersona(1L);
					}else if("MORAL".equals(tipoPersona)){
						comisionista.setTipoPersona(2L);
					}
					

					String tipoCuenta = "";
					if("C".equals(element.getTipoCuenta().trim())){
						tipoCuenta = "CUENTA CLABE";
					}else if("T".equals(element.getTipoCuenta().trim())){
						tipoCuenta = "TARJETA DEBITO";
					}
					
					CatTiposCuenta catTiposCuenta = (CatTiposCuenta) findUniqueByProperties(CatTiposCuenta.class, "descripcion = ? ", tipoCuenta.trim());
					if(catTiposCuenta!=null){
						if("CUENTA CLABE".equals(catTiposCuenta.getDescripcion())){
							comisionista.setCveTipoCuenta(catTiposCuenta.getCveTipoCuenta());
						}
						if("TARJETA DEBITO".equals(catTiposCuenta.getDescripcion())){
							comisionista.setCveTipoCuenta(catTiposCuenta.getCveTipoCuenta());
						}
					}
					
					String claveBanco = element.getCuenta().substring(0,3);
					List<CatBancos> catBancosList = (List<CatBancos>) findByProperties(CatBancos.class, "cveBanco = ? ", claveBanco);
					for (CatBancos bean : catBancosList) {
						if("002".equals(bean.getCveBanco())){
							comisionista.setIdBanco(2L);
						}else if("012".equals(bean.getCveBanco())){
							comisionista.setIdBanco(3L);
						}else if("021".equals(bean.getCveBanco())){
							comisionista.setIdBanco(4L);
						}else{
							comisionista.setIdBanco(new Long(bean.getIdBanco()));
						}
						
					}
					
//					CatBancos catBancos = (CatBancos) findUniqueByProperties(CatBancos.class, "cveBanco = ? ", element.getClaveBanco());
//					comisionista.setIdBanco(catBancos.getIdBanco());
					
					String nombreComi = element.getNombreComisionista().toUpperCase();
					comisionista.setNombre(nombreComi);
					if("F".equals(element.getTipoPersona())){
						String paternoComi = element.getPaternoComisionista().toUpperCase();
						String maternoComi = element.getMaternoComisionista().toUpperCase();
						comisionista.setPaterno(paternoComi);
						comisionista.setMaterno(maternoComi);
					}
					String rfcComi = element.getRfcComisionista().toUpperCase();
					comisionista.setComRfc(rfcComi);
					comisionista.setEmail(element.getCorreo());
					comisionista.setCurp(element.getCurp());
//					String tipoComisionista = "";
					Long tipoComisionista = 0L;
//					if("C".endsWith(element.getTipoComisionista())){
//						tipoComisionista = "Comisionista";
//					}else if("H".endsWith(element.getTipoComisionista())){
//						tipoComisionista = "Honorarios";
//					}else if("A".endsWith(element.getTipoComisionista())){
//						tipoComisionista = "Asimilados";
//					}
					if("C".equals(element.getTipoComisionista())){
						tipoComisionista =TipoComisionista.COMISIONISTA.getId();// "Comisionista";
					}else if("H".equals(element.getTipoComisionista())){
						tipoComisionista = TipoComisionista.HONORARIOS.getId();//"Honorarios";
					}else if("A".equals(element.getTipoComisionista())){
						tipoComisionista = TipoComisionista.ASIMILADOS.getId();//"Asimilados";
					}else if("RS".equals(element.getTipoComisionista())){
						tipoComisionista = TipoComisionista.R_SIMPLIFICADO.getId();
					}else if("MI".equals(element.getTipoComisionista())){
						tipoComisionista = TipoComisionista.PERSONA_MORAL_PMI.getId();
					}else if("FI".equals(element.getTipoComisionista())){
						tipoComisionista = TipoComisionista.PERSONA_FISICA_PFI.getId();
					}else if("CO".equals(element.getTipoComisionista())){
						tipoComisionista = TipoComisionista.COSTOS_ORIGINACION_CO.getId();
					}else if("RH".equals(element.getTipoComisionista())){
						tipoComisionista = TipoComisionista.COSTOS_OPERACION_RH.getId();
					}else if("RI".equals(element.getTipoComisionista())){
						tipoComisionista = TipoComisionista.R_SIMPLIFICADO_INCENTIVO.getId();
					}else if("AI".equals(element.getTipoComisionista())){
						tipoComisionista = TipoComisionista.ASIMILADO_INCENTIVO.getId();
					}
					FmatfTCatTipoComisionista fmatfTCatTipoComisionista = (FmatfTCatTipoComisionista) findUniqueByProperties(FmatfTCatTipoComisionista.class, "idTipoComisionista = ? ", tipoComisionista);
					if(fmatfTCatTipoComisionista!=null){
						comisionista.setIdTipoComisionista(fmatfTCatTipoComisionista.getIdTipoComisionista());
//						if("Comisionista".equals(fmatfTCatTipoComisionista.getDescripcion())){
//							comisionista.setIdTipoComisionista(fmatfTCatTipoComisionista.getIdTipoComisionista());
//						}
//						if("Honorarios".equals(fmatfTCatTipoComisionista.getDescripcion())){
//							comisionista.setIdTipoComisionista(fmatfTCatTipoComisionista.getIdTipoComisionista());
//						}
					}
					
					comisionista.setNumCuenta(element.getCuenta());
					
					String estatus = "";
					if("A".equals(element.getEstatus())){
						estatus = "ACTIVO";
					}else if("I".equals(element.getEstatus())){
						estatus = "INACTIVO";
					}
					
					FmatfTEstatusComisionista fmatfTEstatusComisionista = (FmatfTEstatusComisionista) findUniqueByProperties(FmatfTEstatusComisionista.class, "descripcion = ? ", estatus);
					if(fmatfTEstatusComisionista!=null){
						if("ACTIVO".equals(fmatfTEstatusComisionista.getDescripcion())){
							comisionista.setIdEstatus(fmatfTEstatusComisionista.getIdEstatusComisionista());
						}
						if("INACTIVO".equals(fmatfTEstatusComisionista.getDescripcion())){
							comisionista.setIdEstatus(fmatfTEstatusComisionista.getIdEstatusComisionista());
						}
					}

						if(validadorOguardar){
							if(bitacora.getContErrores() == 0){
								if(comisionista.getIdComisionista() != null ){
									String descripcion ="El comisionista fue actualizado, p masivo.";
									guardarModificarComisionistaMasivo(comisionista);
									System.out.println("El comisionista se actualizo nuevamente");
									SqlDomicilios sqlDomicilio = new SqlDomicilios();
									sqlDomicilio  = consultarDomicilio(comisionista.getIdComisionista());
									
									//tipo domicilio
									sqlDomicilio.setCalle(element.getCalle());
									sqlDomicilio.setNumeroExt(element.getNoExterior());
									sqlDomicilio.setNumeroInt(element.getNoInterior());
									sqlDomicilio.setCp(element.getCp());
									
									sqlDomicilio.setCveEstado(Parser.mkLong(obtenerDireccion(element.getCp(),element.getEstado(),null,null,null)));
									sqlDomicilio.setCveCiudad(Parser.mkLong(obtenerDireccion(element.getCp(),null,element.getCiudad(),null,null)));
									sqlDomicilio.setCveColonia(Parser.mkLong(obtenerDireccion(element.getCp(),null,null,element.getColonia(),null)));
									sqlDomicilio.setCveTipoCalle(Parser.mkLong(obtenerDireccion(element.getCp(),null,null,null,element.getTipoCalle())));
									sqlDomicilio.setColonia(element.getColonia());
									
									Domicilios domicilio = domiciliosManejador.guardarDomicilio(sqlDomicilio);
									
						 			if(domicilio != null){
						 	 			RelComisionistaDomicilios relComDom = (RelComisionistaDomicilios) findById(new RelComisionistaDomiciliosId(catComisionistas, domicilio), RelComisionistaDomicilios.class);
						 	 			if (relComDom == null) {
						 	 				relComDom = new RelComisionistaDomicilios(catComisionistas, domicilio);
						 	 				guardar(relComDom);
						 	 			} 				
						 			}
									guardarBitacora(comisionista, idUsuario,sqlDomicilio.getCp(),descripcion);
									System.out.println("Se guardo la bitacora del comisionista por actualizacion masivo, idcomisionista:" + comisionista.getIdComisionista());
								}else{
									SqlDomicilios sqlDomicilio = new SqlDomicilios();
									String descripcion ="El comisionista fue registrado. p masivo";
									if(element.getCp()!=null) {
//										Domicilios domicilio = relComisionistaDomicilios.getId().getDomicilios();
//										BeanUtils.copyProperties(sqlDomicilio, domicilio);		
										
										//tipo domicilio
										sqlDomicilio.setCalle(element.getCalle());
										sqlDomicilio.setNumeroExt(element.getNoExterior());
										sqlDomicilio.setNumeroInt(element.getNoInterior());
										sqlDomicilio.setCp(element.getCp());
										
										
										sqlDomicilio.setCveEstado(Parser.mkLong(obtenerDireccion(element.getCp(),element.getEstado(),null,null,null)));
										sqlDomicilio.setCveCiudad(Parser.mkLong(obtenerDireccion(element.getCp(),null,element.getCiudad(),null,null)));
										sqlDomicilio.setCveColonia(Parser.mkLong(obtenerDireccion(element.getCp(),null,null,element.getColonia(),null)));
										sqlDomicilio.setCveTipoCalle(Parser.mkLong(obtenerDireccion(element.getCp(),null,null,null,element.getTipoCalle())));

										sqlDomicilio.setColonia(element.getColonia());
										guardarCatalogoComisionistaMasivo(comisionista, sqlDomicilio, null);
										System.out.println("El comisionista se guardo por primera vez");
										guardarBitacora(comisionista, idUsuario, element.getCp(), descripcion);
										System.out.println("Se guardo la bitacora del comisionista por primera vez masivo, idcomisionista:" + comisionista.getIdComisionista());
									}else {
										sqlDomicilio= new SqlDomicilios();
										guardarCatalogoComisionistaMasivo(comisionista, sqlDomicilio, null);
									}
										
										
//									guardarCatalogoComisionistaMasivo(comisionista, sqlDomicilio, null);
								}								
							}
						}		
					
					
				} catch (Exception e) {
					bitacora.restarExito();
					String mensaje = SiafaHandlerException.obtenerMensaje(e);
					Exception ex = new Exception("GENERAL - Rfc "+element.getRfcComisionista()+" | "+ mensaje);
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
			}
			
				archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);

				
		} catch (Exception 	e	) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar el pago de la comisión");
		}
	}
	String  obtenerDireccion(String cp, String estado, String ciudad, String colonia, String tipoCalle ) {
		String resultado="";
		try {
			if(estado!=null) {
				List<ClaveDescripcion> estados = domiciliosManejador.consultarCatalogoEstados(cp);
				for(ClaveDescripcion element :estados ) {
					if(element.getDescripcion().equals(estado.toUpperCase())) {
						return element.getClave().toString();
					}
				}	
			}
			if(ciudad !=null) {
				List<ClaveDescripcion> ciudades = domiciliosManejador.consultarCatalogoCiudades(cp);
				for(ClaveDescripcion element :ciudades ) {
					if(element.getDescripcion().equals(ciudad.toUpperCase())) {
						return element.getClave().toString();
					}
				}				
			}
			if(colonia!=null) {
				List<ClaveDescripcion> colonias = domiciliosManejador.consultarCatalogoColonias(cp);
				for(ClaveDescripcion element :colonias ) {
					if(element.getDescripcion().equals(colonia.toUpperCase())) {
						return element.getClave().toString();
					}
				}				
			}
			if(tipoCalle!=null) {
				@SuppressWarnings("unchecked")
				List <CatTiposCalle> listTipoCalle = (List<CatTiposCalle>) findAll(CatTiposCalle.class);
				for(CatTiposCalle element :listTipoCalle ) {
					if(element.getDescripcion().equals(tipoCalle.toUpperCase())) {
						return element.getCveTipoCalle().toString();
					}
				}				
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return resultado;
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#guardarCatalogoComisionistaMasivo(finanmadrid.beans.comision.ComisionistaBean, finanmadrid.persistencia.pojo.SqlDomicilios, finanmadrid.persistencia.pojo.SqlTelefonos)
	 */
	@Override
	public void guardarCatalogoComisionistaMasivo(ComisionistaBean comisionista,
			SqlDomicilios domiciliosBean,SqlTelefonos telefonoBean) throws FinanMadridException, ValidationException {
		log.debug("Guardando datos del comisionista...");
 		try {
 			
 			// no entrar cuando rfc sea no reconocido 
 			RechazadosHacienda noAutorizado = (RechazadosHacienda) findUniqueByProperties(RechazadosHacienda.class, "rfc = ? and catStatusUsuario.cveStatusUsuario = ? ", comisionista.getComRfc(),1l);
 			if (noAutorizado != null) {
 				throw new ValidationException("error.validacion","El comisionista con RFC "+comisionista.getComRfc()+" se encuentra en la lista de NO AUTORIZADOS por la Secretaría de Hacienda.");
 			}
 			
 			// no entra cuando cuenta sea distinta a 18 digitos
 			if (comisionista.getNumCuenta() != null && comisionista.getNumCuenta().length() != 18) {
 				throw new ValidationException("error.validacion","Verificar el número de cuenta, debe ser de 18 Digitos.");
 			}
 			
 			// no entra cuando ya existe el comisionista por ID
 			CatComisionistas catComisionistas = null;
 			if (comisionista.getIdComisionista() == null) {
 				catComisionistas =  new CatComisionistas();
 			} else {
 				catComisionistas = (CatComisionistas) findById(comisionista.getIdComisionista(), CatComisionistas.class);
 				if(catComisionistas != null){
 					throw new ValidationException("error.validacion","El Comisionista ya se encuentra registrado en el sistema.");
 				}
 			}
 			
 			// no entra cuando ya existe el comisionista por RFC
 			if(comisionista.getComRfc() != null){
 				CatComisionistas catCom = new CatComisionistas();
 				catCom = (CatComisionistas) findUniqueByProperties(CatComisionistas.class, "comRfc = ?", comisionista.getComRfc());
 				if(catCom != null){
 	 				if(catCom.getComRfc().equals(comisionista.getComRfc())){
 	 					throw new ValidationException("error.validacion","El Comisionista ya se encuentra registrado en el sistema.");
 	 				} 					
 				}
 			}
 			
 			BeanUtils.copyProperties(catComisionistas, comisionista);
 			catComisionistas.setCatBancos(new CatBancos(comisionista.getIdBanco()));
 			catComisionistas.setCatTiposCuenta(new CatTiposCuenta(comisionista.getCveTipoCuenta())); 			
 			catComisionistas.setFechaAlta(new Date()); 			 		 		
 			catComisionistas.setFmatfTEstatusComisionista(new FmatfTEstatusComisionista(comisionista.getIdEstatus()));
 			
 			
 			catComisionistas.setCatPersonas(new CatPersonas(comisionista.getTipoPersona()));
 			Long tipoComisionista =0L;// TipoComisionista.COMISIONISTA.getId();
// 			if (TipoPersona.FISICA.getId().equals(comisionista.getTipoPersona())){
// 				tipoComisionista = comisionista.getIdTipoComisionista();
// 			}
 			
 			tipoComisionista = comisionista.getIdTipoComisionista();
 			
 			catComisionistas.setFmatfTCatTipoComisionista(new FmatfTCatTipoComisionista(tipoComisionista));
 			
 			guardar(catComisionistas);
			 			
 			Domicilios domicilio = domiciliosManejador.guardarDomicilio(domiciliosBean);
 			if(domicilio != null){
 	 			RelComisionistaDomicilios relComDom = (RelComisionistaDomicilios) findById(new RelComisionistaDomiciliosId(catComisionistas, domicilio), RelComisionistaDomicilios.class);
 	 			if (relComDom == null) {
 	 				relComDom = new RelComisionistaDomicilios(catComisionistas, domicilio);
 	 				guardar(relComDom);
 	 			} 				
 			}

 			
 		} catch (ValidationException e) {
 			throw e;
 		} catch (FinanMadridException e) {
 			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar comisionista");
		} 
	}
	
	
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#guardarModificarComisionistaMasivo(finanmadrid.beans.comision.ComisionistaBean)
	 */
	@Override
	public void guardarModificarComisionistaMasivo(ComisionistaBean comisionista) throws FinanMadridException, ValidationException {
		log.debug("Guardando datos del comisionista...");
 		try {
 			
 			RechazadosHacienda noAutorizado = (RechazadosHacienda) findUniqueByProperties(RechazadosHacienda.class, "rfc = ? and catStatusUsuario.cveStatusUsuario = ? ", comisionista.getComRfc(),1l);
 			if (noAutorizado != null) {
 				throw new ValidationException("error.validacion","El comisionista con RFC "+comisionista.getComRfc()+" se encuentra en la lista de NO AUTORIZADOS por la Secretaría de Hacienda.");
 			}
 			
 			if (comisionista.getNumCuenta() != null && comisionista.getNumCuenta().length() != 18) {
 				throw new ValidationException("error.validacion","Verificar el número de cuenta, debe ser de 18 Digitos.");
 			}
 			
			CatComisionistas catComisionistas = new CatComisionistas();
			catComisionistas = (CatComisionistas) findById(comisionista.getIdComisionista(), CatComisionistas.class);

			if(catComisionistas != null) {
				catComisionistas.setEmail(comisionista.getEmail());
	 			catComisionistas.setCatBancos(new CatBancos(comisionista.getIdBanco()));
	 			catComisionistas.setCatTiposCuenta(new CatTiposCuenta(comisionista.getCveTipoCuenta()));
	 			catComisionistas.setNumCuenta(comisionista.getNumCuenta());	 			
	 			catComisionistas.setFmatfTEstatusComisionista(new FmatfTEstatusComisionista(comisionista.getIdEstatus()));
	 			catComisionistas.setFechaModificacion(new Date());
	 			catComisionistas.setNombre(comisionista.getNombre());
	 			catComisionistas.setPaterno(comisionista.getPaterno()==null?"":comisionista.getPaterno());
	 			catComisionistas.setMaterno(comisionista.getMaterno()==null?"":comisionista.getMaterno());
	 			
	 			catComisionistas.setCatPersonas(new CatPersonas(comisionista.getTipoPersona()));
	 			Long tipoComisionista = 0L;//TipoComisionista.COMISIONISTA.getId();
//	 			if (TipoPersona.FISICA.getId().equals(comisionista.getTipoPersona())){
	 				tipoComisionista = comisionista.getIdTipoComisionista();
//	 			}
	 			catComisionistas.setFmatfTCatTipoComisionista(new FmatfTCatTipoComisionista(tipoComisionista));
	 			
	 			guardar(catComisionistas);
 			}else{
 				throw new ValidationException("error.validacion","El comisionista no se puede actualizar.");
 			}
			
 		} catch (ValidationException e) {
 			throw e;
 		} catch (FinanMadridException e) {
 			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al actualizar comisionista");
		} 
		
	}
	
	
//	public void guardarCatalogoComisionista(ComisionistaBean comisionista,SqlDomicilios domiciliosBean
//			,SqlTelefonos telefonoBean,Long idUsuario, boolean validadorOguardar,CatComisionistas catComisionistas) throws FinanMadridException{
//		
//		if (catComisionistas==null) {
//			try {
//				guardarDatos(comisionista, domiciliosBean, telefonoBean);
//				guardarBitacora(comisionista, idUsuario,"");
//			} catch (ValidationException e) {
//				e.printStackTrace();
//			}
//	
//		} else if (catComisionistas !=null) {
//			try {
//				guardarDatosComisionista(comisionista);
//				guardarBitacora(comisionista, idUsuario,"");
//			} catch (ValidationException e) {
//				e.printStackTrace();
//			}
//		}
//	}
	
	
	
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#guardarComisionAsignada(long, long, double)
	 */
	@Override
	public void guardarComisionAsignada(final long  idOper, final long idComisionista, final double comision) throws FinanMadridException {
		log.debug("Guardando asignación de comision...");
		try {
			Operaciones operacion = (Operaciones) findById(idOper,Operaciones.class);
			CatComisionistas comisionistas = (CatComisionistas) findById(idComisionista,CatComisionistas.class);
			RelComisionistaOperaciones relComisionistaOperacion = (RelComisionistaOperaciones) findById(new RelComisionistaOperacionesId(comisionistas,operacion),RelComisionistaOperaciones.class);
			VwComisionActual vwComisionActual = (VwComisionActual) findById(idOper,VwComisionActual.class);;
			Double difComision = comision - relComisionistaOperacion.getImporteAsignado(); //diferencia entre lo capturado en pantalla y lo que esta registrado para ese comisionista
			if (difComision != 0) {
				relComisionistaOperacion.setImporteAsignado(comision);						//guarda la comision capturada
				guardar(relComisionistaOperacion);
				Double totalActual = vwComisionActual.getComisionActual() + difComision;//comision actual mas diferenca
				
				ComisionCedidaCuentasContablesSqlFilter comisionCedidaSqlFilter = new ComisionCedidaCuentasContablesSqlFilter(idOper);
				comisionCedidaSqlFilter.setUniqueOperation(UniqueOperation.single());
				SqlComisionCedidaCuentasContables comisionCedidaReporte = (SqlComisionCedidaCuentasContables) filterService.getUniqueResultBySqlFilter(comisionCedidaSqlFilter);
				Double importeContable = 0.0;
				if (comisionCedidaReporte != null && comisionCedidaReporte.getComisionCedida() != null){
					importeContable =  totalActual - comisionCedidaReporte.getComisionCedida();//si hay comision cedida registrada del total actual se resta la comision cedida
				} else {
					importeContable =  totalActual;
				}
				Operaciones guiable = new Operaciones(idOper); 
				guiable.setComisionCedida(importeContable);//se registra en contabilidad el importe calculado final
				
				
				if(comisionistas.getFmatfTCatTipoComisionista().getIdTipoComisionista().equals( TipoComisionista.COSTOS_ORIGINACION_CO.getId())) {
					if( TipoPersona.FISICA.getId().equals(comisionistas.getCatPersonas().getTipoPersona()) ) {
						contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.COSTO_X_ORIGINACION_FIS.getId());
					}
					if( TipoPersona.MORAL.getId().equals(comisionistas.getCatPersonas().getTipoPersona()) ) {
						contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.COSTO_X_ORIGINACION_MOR.getId());
					}
				}else if(comisionistas.getFmatfTCatTipoComisionista().getIdTipoComisionista().equals(TipoComisionista.COSTOS_OPERACION_RH.getId())) {
					contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.INCENTIVO_COMERCIAL_RH.getId());	
				}else {
					contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.FIXALTA_COMISIONES.getId(), Transaccion.FIXTRANS_COMISIONES.getId());	
				}
			}
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al guardar comision asignada");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#consultarComisionistas(java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public List<CatComisionistas> consultarComisionistas(final String nombre, final String paterno, final String materno, final String rfc) throws FinanMadridException {
		try {
			ComisionCriteriaFilter comisionCriteriaFilter = new ComisionCriteriaFilter(nombre, paterno, materno, rfc);
			return (List<CatComisionistas>) filterService.findByCriteriaFilter(comisionCriteriaFilter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al consultar comisionistas");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#consultarPagosComisionista(java.lang.Long, java.lang.Long)
	 */
	@Override
	public  List<PagoComisiones> consultarPagosComisionista(final Long idOper, final Long idComisionista) throws FinanMadridException {
		try {
			return (List<PagoComisiones>)findByProperties(PagoComisiones.class, "relComisionistaOperaciones.id.catComisionistas.idComisionista = ? and relComisionistaOperaciones.id.operaciones.idOper = ? and aux = ?", idComisionista, idOper, (byte)1);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al mostrar detalle de pago " +idComisionista+" en la operación"+idOper);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#consultarPagosComisionista(finanmadrid.persistencia.pojo.RelComisionistaOperaciones)
	 */
	@Override
	public  List<PagoComisiones> consultarPagosComisionista(final RelComisionistaOperaciones relComisionistaOperaciones) throws FinanMadridException {
		try {
			return (List<PagoComisiones>)findByProperties(PagoComisiones.class, "relComisionistaOperaciones.id.catComisionistas.idComisionista = ? and relComisionistaOperaciones.id.operaciones.idOper = ? and aux = ?", relComisionistaOperaciones.getId().getCatComisionistas().getIdComisionista(), relComisionistaOperaciones.getId().getOperaciones().getIdOper(), (byte)1);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al consultar detalle de pago ");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#consultarPagosComisionista(java.lang.Long)
	 */
	@Override
	public List<PagoComisiones> consultarPagosComisionista(Long idOper) throws FinanMadridException {
		try {
			return (List<PagoComisiones>)findByProperties(PagoComisiones.class, "relComisionistaOperaciones.id.operaciones.idOper = ? and aux = ?", idOper, (byte)1);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al mostrar los detalles de pago en la operacion: "+idOper);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#guardarPagoComision(long, long, double)
	 */
	@Override
	public void guardarPagoComision(final long  idOper, final long idComisionista, final double pago) throws FinanMadridException{
		try          {
			Operaciones operaciones = (Operaciones) findById(idOper,Operaciones.class);
			CatComisionistas comisionista = (CatComisionistas) findById(idComisionista,CatComisionistas.class);
			RelComisionistaOperaciones relComisionistaOperacion = (RelComisionistaOperaciones) findById(new RelComisionistaOperacionesId(comisionista,operaciones),RelComisionistaOperaciones.class);
			
			Double importePagado = relComisionistaOperacion.getImporteAsignado();
			
			if (pago <= importePagado) {
				
				PagoComisiones pagoComisiones = new PagoComisiones();
				pagoComisiones.setRelComisionistaOperaciones(relComisionistaOperacion);
				pagoComisiones.setFechaPago(new Date());
				pagoComisiones.setAux(ContaAsiento.ORDINARIO.getId().byteValue());				
				pagoComisiones.setCatFormasPago(new CatFormasPago(1L));
				pagoComisiones.setImportePago(pago);
				guardar(pagoComisiones);
				
				PagoComisionImportesBean pagoComisionImportesBean = impuestosManejador.calcularImpuestosComisionista(idOper, new Date(), comisionista, pago);
				pagoComisionImportesBean.setIdPagoComision(pagoComisiones.getIdPagoComision());
				
				contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)pagoComisionImportesBean, DireccionContable.ORDINARIO, Transaccion.PAGO_COMISION.getId());
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar el pago de la comisión");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#eliminarPago(java.lang.Long)
	 */
	@Override
	public void eliminarPago(Long idPagoComision) throws FinanMadridException {
		try {
			Contabilidad  contabilidad= contabilidadManejador.guardarContabilidad();
			eliminarPago(idPagoComision, contabilidad);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al eliminar el pago de la comisión con id " +idPagoComision);
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#guardarRelacionComisionistaOperacion(java.lang.Long, java.lang.Long)
	 */
	@Override
	public boolean guardarRelacionComisionistaOperacion(final Long idOper, final Long idComisionista) throws ValidationException,FinanMadridException {
		try {
			RelComisionistaOperaciones relComisionistaOperaciones = (RelComisionistaOperaciones)findUniqueByProperties(RelComisionistaOperaciones.class, "id.catComisionistas.idComisionista = ? and id.operaciones.idOper = ? ", idComisionista, idOper);
 			if (relComisionistaOperaciones != null) {
 				
				if (SiafaConstantes.NO_ACTIVO.equals(relComisionistaOperaciones.getActivo())) {
					relComisionistaOperaciones.setActivo(SiafaConstantes.ACTIVO);
					relComisionistaOperaciones.setFechaAsignacion(new Date());
				}
				if(relComisionistaOperaciones.getImporteAsignado()!=0) {
					return true;
				}
			} else {
				relComisionistaOperaciones = new RelComisionistaOperaciones(new RelComisionistaOperacionesId(idComisionista, idOper));
				relComisionistaOperaciones.setFechaAsignacion(new Date());
				relComisionistaOperaciones.setActivo(SiafaConstantes.ACTIVO);
			}
			guardar(relComisionistaOperaciones);
			return false;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar al comisionista " +idComisionista+" en la operación"+idOper);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.comisiones.cedida.ComisionCedidaService#eliminarRelacionComisionistaOperacion(java.lang.Long, java.lang.Long)
	 */
	@Override
	public void eliminarRelacionComisionistaOperacion(final Long idOper, final Long idComisionista) throws FinanMadridException {
		try {
			RelComisionistaOperaciones relComisionistaOperaciones = (RelComisionistaOperaciones)findUniqueByProperties(RelComisionistaOperaciones.class, "id.catComisionistas.idComisionista = ? and id.operaciones.idOper = ? ", idComisionista, idOper);
//			CatComisionistas comisionistas = (CatComisionistas) findById(idComisionista,CatComisionistas.class);
			eliminarRelacionComisionistaOperacionCostoOrig(relComisionistaOperaciones);
//			if(comisionistas.getFmatfTCatTipoComisionista().getIdTipoComisionista().equals(
//					TipoComisionista.COSTOS_ORIGINACION_CO.getId())
//					|| comisionistas.getFmatfTCatTipoComisionista().getIdTipoComisionista().equals(
//							TipoComisionista.COSTOS_OPERACION_RH.getId())) {
//				eliminarRelacionComisionistaOperacionCostoOrig(relComisionistaOperaciones);
//			}else {
//				eliminarRelacionComisionistaOperacion(relComisionistaOperaciones);
//			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al eliminar al comisionista " +idComisionista+" en la operación"+idOper);
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ComisionistasService#eliminarRelacionComisionistaOperacion(finanmadrid.persistencia.pojo.RelComisionistaOperaciones)
	 */
	@Override
	public void eliminarRelacionComisionistaOperacionCostoOrig(final RelComisionistaOperaciones relComisionistaOperaciones) throws FinanMadridException {
		try {
			
			CatComisionistas comisionistas = (CatComisionistas) findById(relComisionistaOperaciones.getId().getCatComisionistas().getIdComisionista()
					,CatComisionistas.class);
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			Operaciones guiable = new Operaciones(relComisionistaOperaciones.getId().getOperaciones().getIdOper()); 
			guiable.setComisionCedida(relComisionistaOperaciones.getImporteAsignado());
			
			if(comisionistas.getFmatfTCatTipoComisionista().getIdTipoComisionista().equals( TipoComisionista.COSTOS_ORIGINACION_CO.getId())) {
				if( TipoPersona.FISICA.getId().equals(comisionistas.getCatPersonas().getTipoPersona()) ) {
//					contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.COSTO_X_ORIGINACION_FIS.getId());
					contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion)guiable,DireccionContable.REVERSO, Transaccion.COSTO_X_ORIGINACION_FIS.getId());
				}
				if( TipoPersona.MORAL.getId().equals(comisionistas.getCatPersonas().getTipoPersona()) ) {
//					contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.COSTO_X_ORIGINACION_MOR.getId());
					contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion)guiable,DireccionContable.REVERSO, Transaccion.COSTO_X_ORIGINACION_MOR.getId());
				}
			}else if(comisionistas.getFmatfTCatTipoComisionista().getIdTipoComisionista().equals(TipoComisionista.COSTOS_OPERACION_RH.getId())) {
//				contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.INCENTIVO_COMERCIAL_RH.getId());
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion)guiable,DireccionContable.REVERSO, Transaccion.INCENTIVO_COMERCIAL_RH.getId());
			}else {
//				contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)guiable,DireccionContable.ORDINARIO, Transaccion.FIXALTA_COMISIONES.getId(), Transaccion.FIXTRANS_COMISIONES.getId());
//				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion)guiable,DireccionContable.REVERSO, Transaccion.FIXALTA_COMISIONES.getId(), Transaccion.FIXTRANS_COMISIONES.getId());
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion)guiable,DireccionContable.REVERSO, Transaccion.FIXALTA_COMISIONES.getId(), Transaccion.FIXTRANS_COMISIONES.getId());
			}
			
			
			
			List<PagoComisiones> lstConPago = consultarPagosComisionista(relComisionistaOperaciones);
			for (PagoComisiones pagoComisiones : lstConPago) {
				eliminarPago(pagoComisiones.getIdPagoComision(),contabilidad);
			}
			
			relComisionistaOperaciones.setActivo(SiafaConstantes.NO_ACTIVO);
			relComisionistaOperaciones.setImporteAsignado(null);
			guardar(relComisionistaOperaciones);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al eliminar al comisionista");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisiones.ComisionistasService#eliminarRelacionComisionistaOperacion(finanmadrid.persistencia.pojo.RelComisionistaOperaciones)
	 */
	@Override
	public void eliminarRelacionComisionistaOperacion(final RelComisionistaOperaciones relComisionistaOperaciones) throws FinanMadridException {
		try {
			
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			Operaciones guiable = new Operaciones(relComisionistaOperaciones.getId().getOperaciones().getIdOper()); 
			guiable.setComisionCedida(relComisionistaOperaciones.getImporteAsignado());
			
			contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion)guiable,DireccionContable.REVERSO, Transaccion.FIXALTA_COMISIONES.getId(), Transaccion.FIXTRANS_COMISIONES.getId());
			
			List<PagoComisiones> lstConPago = consultarPagosComisionista(relComisionistaOperaciones);
			for (PagoComisiones pagoComisiones : lstConPago) {
				eliminarPago(pagoComisiones.getIdPagoComision(),contabilidad);
			}
			
			relComisionistaOperaciones.setActivo(SiafaConstantes.NO_ACTIVO);
			relComisionistaOperaciones.setImporteAsignado(null);
			guardar(relComisionistaOperaciones);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al eliminar al comisionista");
		}
	}
	
	
	public void eliminarPago(final Long idPagoComision,final Contabilidad contabilidad) throws FinanMadridException {
		try {
			PagoComisiones pagoComisiones = (PagoComisiones) findById(idPagoComision, PagoComisiones.class);
			pagoComisiones.setAux((byte)2);
			guardar(pagoComisiones);
			
			List<AsientosContables>	asientoslst = (List<AsientosContables>) findByProperties(AsientosContables.class, 
					"catTransacciones.idTransaccion = ? and operaciones.idOper = ? and  referencia = ? ",
					Transaccion.PAGO_COMISION.getId()
					,pagoComisiones.getRelComisionistaOperaciones().getId().getOperaciones().getIdOper()
					,idPagoComision);
			
			contabilidadManejador.ejecutarReverso(contabilidad, asientoslst);
			
//			PagoComisionImportesBean pagoComisionImportesBean = impuestosManejador.calcularImpuestosComisionista(pagoComisiones.getRelComisionistaOperaciones().getId().getOperaciones().getIdOper(), pagoComisiones.getFechaPago(), pagoComisiones.getRelComisionistaOperaciones().getId().getCatComisionistas(), pagoComisiones.getImportePago());
//			pagoComisionImportesBean.setIdPagoComision(idPagoComision);
			
//			contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, (GuiableOperacion)pagoComisionImportesBean, DireccionContable.REVERSO, Transaccion.PAGO_COMISION.getId());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al eliminar el pago de la comisión con id " +idPagoComision);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#consultarComisionPagada(java.lang.Long, java.lang.Long)
	 */
	@Override
	public double consultarComisionPagada(final Long idOper, final Long idComisionista) throws FinanMadridException {
		try {
			double pago = 0.0;
			List<PagoComisiones>  pagoList = (List<PagoComisiones>) findByProperties(PagoComisiones.class, "relComisionistaOperaciones.id.operaciones.idOper = ? and relComisionistaOperaciones.id.catComisionistas.idComisionista = ? and aux = ? ", idOper,idComisionista,(byte)1);
			for (PagoComisiones pagoComisiones : pagoList) {
				pago += pagoComisiones.getImportePago();
			}
			return pago;			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar el pago de la comisión");
		}
	}
	public  String  consultarTipoComisionista(Date fechAsigna,
			 final Long idComisionista) throws FinanMadridException {
		try {
			String fecha= Parser.shDate(fechAsigna);
			
//			FmatfTBitacoraComisionistas bitacora = new FmatfTBitacoraComisionistas();
			
			Long id =(Long) getMax(FmatfTBitacoraComisionistas.class,"idBitacoraComisionista","idComisionista = "+idComisionista + " and trunc(fecha) <= to_date('"+fecha+"','dd/mm/RRRR') ");
			
			FmatfTBitacoraComisionistas bitacora = 
				(FmatfTBitacoraComisionistas) findUniqueByProperty("idBitacoraComisionista", id, FmatfTBitacoraComisionistas.class);
				
			if(bitacora != null) {
				return	bitacora.getFmatfTCatTipoComisionista().getDescripcion();
					
			}else {
				return "";
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar el pago de la comisión");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#consultarComisionAsignada(java.lang.Long, java.lang.Long)
	 */
	@Override
	public double consultarComisionAsignada(final Long idOper, final Long idComisionista) throws FinanMadridException {
		try {
			RelComisionistaOperaciones rel = (RelComisionistaOperaciones) findById(new RelComisionistaOperacionesId(idComisionista,idOper), RelComisionistaOperaciones.class);
			return rel.getImporteAsignado();			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar la comisión asignada");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#consultarBanco(java.lang.Long)
	 */
	@Override
	public String[] consultarBanco(Long idBanco) throws FinanMadridException {
		log.debug("Consultando Banco...");
		try {
			String[] cuenta = new String[3];
			if (idBanco != null) {
				CatBancos catBancos = (CatBancos) findById(idBanco,CatBancos.class);
				if (catBancos != null){
					cuenta[0] = catBancos.getCveBanco().substring(0,1);
					cuenta[1] = catBancos.getCveBanco().substring(1,2);
					cuenta[2] = catBancos.getCveBanco().substring(2,3);
				}
			}
			return cuenta;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consutar banco");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#consultarComisionista(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public List<CatComisionistas> consultarComisionista(ComisionistaBean comisionista) throws FinanMadridException {
		log.debug("Consultando comisionistas...");
		try {
			CriteriaFilter criteriaFilter = new ComisionistasCriteriaFilter(comisionista.getComRfc(),comisionista.getNombre(), comisionista.getPaterno(), comisionista.getMaterno(), comisionista.getNumCuenta()
					, comisionista.getIdEstatus()
					, comisionista.getTipoPersona(),comisionista.getIdTipoComisionista());
			List<CatComisionistas> comisionistasList = (List<CatComisionistas>) filterService.findByCriteriaFilter(criteriaFilter);
			return comisionistasList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar comisionistas");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#guardarDatos(finanmadrid.persistencia.pojo.CatComisionistas, finanmadrid.persistencia.pojo.SqlDomicilios, finanmadrid.persistencia.pojo.SqlTelefonos)
	 */
	@Override
	public void guardarDatos(ComisionistaBean comisionista,SqlDomicilios domiciliosBean,SqlTelefonos telefonoBean) throws FinanMadridException, ValidationException {
		log.debug("Guardando datos del comisionista...");
 		try {
 			
// 			RechazadosHacienda noAutorizado = (RechazadosHacienda) findUniqueByProperties(RechazadosHacienda.class, "rfc = ? and catStatusUsuario.cveStatusUsuario = ? ", comisionista.getComRfc().trim(),1l);
// 			if (noAutorizado != null) {
// 				throw new ValidationException("error.validacion","El comisionista con RFC "+comisionista.getComRfc().trim()+" se encuentra en la lista de NO AUTORIZADOS por la Secretarï¿½a de Hacienda.");
// 			}
 			
 			if (comisionista.getNumCuenta() != null && comisionista.getNumCuenta().length() != 18) {
 				throw new ValidationException("error.validacion","Verificar el número de cuenta, debe ser de 18 Digitos.");
 			}
 			
 			if (comisionista.getNumCuentaVal() != null && comisionista.getNumCuentaVal().length() != 18) {
 				throw new ValidationException("error.validacion","Verificar el número de cuenta a validar, debe ser de 18 Digitos.");
 			}
 			
 			if(!comisionista.getNumCuenta().equals(comisionista.getNumCuentaVal())){
 				throw new ValidationException("error.validacion","El número de cuenta no ha podido ser validado.");
 			}
 
 			CatComisionistas catComisionistas = null;
 			if (comisionista.getIdComisionista() == null) {
 				catComisionistas =  new CatComisionistas();
 			} else {
 				catComisionistas = (CatComisionistas) findById(comisionista.getIdComisionista(), CatComisionistas.class);
 				if(catComisionistas != null){
 					throw new ValidationException("error.validacion","El Comisionista ya se encuentra registrado en el sistema.");
 				}
 			}
 			
 			if(comisionista.getComRfc() != null){
 				CatComisionistas catCom = new CatComisionistas();
 				catCom = (CatComisionistas) findUniqueByProperties(CatComisionistas.class, "comRfc = ?", comisionista.getComRfc().trim());
 				if(catCom != null){
 	 				if(catCom.getComRfc().equals(comisionista.getComRfc().trim())){
 	 					throw new ValidationException("error.validacion","El Comisionista ya se encuentra registrado en el sistema.");
 	 				} 					
 				}
 			}
 			
 			BeanUtils.copyProperties(catComisionistas, comisionista);
 			catComisionistas.setCatBancos(new CatBancos(comisionista.getIdBanco()));
 			catComisionistas.setCatTiposCuenta(new CatTiposCuenta(comisionista.getCveTipoCuenta())); 			
 			catComisionistas.setFechaAlta(new Date()); 			 		 		
 			catComisionistas.setFmatfTEstatusComisionista(new FmatfTEstatusComisionista(comisionista.getIdEstatus()));
 			
 			catComisionistas.setCatPersonas(new CatPersonas(comisionista.getTipoPersona()));
 			Long tipoComisionista = TipoComisionista.COMISIONISTA.getId();
 			if (TipoPersona.FISICA.getId().equals(comisionista.getTipoPersona())){
 				tipoComisionista = comisionista.getIdTipoComisionista();
 			}
 			catComisionistas.setFmatfTCatTipoComisionista(new FmatfTCatTipoComisionista(tipoComisionista));
 			
 			if(TipoComisionista.ASIMILADOS.getId().equals(tipoComisionista)){
	 	 			Long consecutivoAsimilado = 0L;
	 	 			List<CatComisionistas> listaASimilados = (List<CatComisionistas>) findByProperties(CatComisionistas.class, "fmatfTCatTipoComisionista.idTipoComisionista = 3 and consecutivoAsimilado is not null and idComisionista != ? order by consecutivoAsimilado desc ",0L);

	 	 			if(!listaASimilados.isEmpty()){
	 		 			for (CatComisionistas element : listaASimilados) {
	 		 				 	if(element.getConsecutivoAsimilado()!=null){
	 				 					consecutivoAsimilado = element.getConsecutivoAsimilado();
	 				 					if(consecutivoAsimilado == null){
	 					 					consecutivoAsimilado = 1L;	
	 					 					catComisionistas.setConsecutivoAsimilado(consecutivoAsimilado);
	 					 				}else{
	 					 					consecutivoAsimilado++;
	 					 					catComisionistas.setConsecutivoAsimilado(consecutivoAsimilado);
	 					 				}
	 		 				 	}else{
	 		 				 		consecutivoAsimilado = 1L;
	 		 						catComisionistas.setConsecutivoAsimilado(consecutivoAsimilado);
	 		 				 	}
	 		 				break;
	 					}
	 				} 				
 			}
 			
			
 			guardar(catComisionistas);
			 			
 			Domicilios domicilio = domiciliosManejador.guardarDomicilio(domiciliosBean);
 			if(domicilio != null){
	 	 			RelComisionistaDomicilios relComDom = (RelComisionistaDomicilios) findById(new RelComisionistaDomiciliosId(catComisionistas, domicilio), RelComisionistaDomicilios.class);
	 	 			if (relComDom == null) {
	 	 				relComDom = new RelComisionistaDomicilios(catComisionistas, domicilio);
	 	 				guardar(relComDom);
	 	 			}
 			}
 			
 			if(telefonoBean != null){
 				if(!telefonoBean.getTelefono().equals("")){
 	 	 			Telefonos telefono = telefonosManejador.guardarTelefono(telefonoBean);
 	 	 			RelComisionistaTelefonos relComTel = (RelComisionistaTelefonos) findById(new RelComisionistaTelefonosId(catComisionistas, telefono), RelComisionistaTelefonos.class);
 	 	 			if (relComTel == null) {
 	 	 				relComTel = new RelComisionistaTelefonos(catComisionistas, telefono);
 	 	 				guardar(relComTel);
 	 	 			}
 				}

 			}
 			
 		} catch (ValidationException e) {
 			throw e;
 		} catch (FinanMadridException e) {
 			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar comisionista");
		} 
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#modificarDatos(finanmadrid.persistencia.pojo.CatComisionistas)
	 */
	@Override
	public void guardarDatosComisionista(ComisionistaBean comisionista) throws FinanMadridException, ValidationException {
		log.debug("Guardando datos del comisionista...");
 		try {
 			
// 			RechazadosHacienda noAutorizado = (RechazadosHacienda) findUniqueByProperties(RechazadosHacienda.class, "rfc = ? and catStatusUsuario.cveStatusUsuario = ? ", comisionista.getComRfc().trim(),1l);
// 			if (noAutorizado != null) {
// 				throw new ValidationException("error.validacion","El comisionista con RFC "+comisionista.getComRfc()+" se encuentra en la lista de NO AUTORIZADOS por la Secretarï¿½a de Hacienda.");
// 			}
 			
 			if (comisionista.getNumCuenta() != null && comisionista.getNumCuenta().length() != 18) {
 				throw new ValidationException("error.validacion","Verificar el número de cuenta, debe ser de 18 Digitos.");
 			}
 			
 			if (comisionista.getNumCuentaVal() != null && comisionista.getNumCuentaVal().length() != 18) {
 				throw new ValidationException("error.validacion","Verificar el número de cuenta a validar, debe ser de 18 Digitos.");
 			}
 			
 			if(!comisionista.getNumCuenta().equals(comisionista.getNumCuentaVal())){
 				throw new ValidationException("error.validacion","El número de cuenta no ha podido ser validado.");
 			}
 
 			//CatComisionistas catComisionistasXrfc =(CatComisionistas)findUniqueByProperties(CatComisionistas.class, "comRfc = ?", comisionista.getComRfc());
 			
			CatComisionistas catComisionistas = new CatComisionistas();
			catComisionistas = (CatComisionistas) findById(/*catComisionistasXrfc.getIdComisionista()*/comisionista.getIdComisionista(), CatComisionistas.class);

			if(catComisionistas != null) {
				catComisionistas.setComRfc(comisionista.getComRfc().trim());
				catComisionistas.setEmail(comisionista.getEmail().trim());
	 			catComisionistas.setCatBancos(new CatBancos(comisionista.getIdBanco()));
	 			catComisionistas.setCatTiposCuenta(new CatTiposCuenta(comisionista.getCveTipoCuenta()));
	 			catComisionistas.setNumCuenta(comisionista.getNumCuenta());	 			
	 			catComisionistas.setFmatfTEstatusComisionista(new FmatfTEstatusComisionista(comisionista.getIdEstatus()));
	 			catComisionistas.setCurp(comisionista.getCurp().trim());
	 			catComisionistas.setCatPersonas(new CatPersonas(comisionista.getTipoPersona()));
	 			Long tipoComisionista = TipoComisionista.COMISIONISTA.getId();
	 			if (TipoPersona.FISICA.getId().equals(comisionista.getTipoPersona())){
	 				tipoComisionista = comisionista.getIdTipoComisionista();
	 			}
	 			catComisionistas.setFmatfTCatTipoComisionista(new FmatfTCatTipoComisionista(tipoComisionista));
	 			if(TipoComisionista.ASIMILADOS.getId().equals(catComisionistas.getFmatfTCatTipoComisionista().getIdTipoComisionista())){
	 				Long consecutivo = 0L;
	 				List<CatComisionistas> catComisionistasLista = (List<CatComisionistas>) findByProperties(CatComisionistas.class, "fmatfTCatTipoComisionista.idTipoComisionista = 3 and consecutivoAsimilado is not null and idComisionista != ? order by consecutivoAsimilado desc ",0L);
	 				for (CatComisionistas element : catComisionistasLista) {
	 					consecutivo = element.getConsecutivoAsimilado();
	 					break;
					}
	 				catComisionistas.setConsecutivoAsimilado(consecutivo+1);
	 			}else{
	 				catComisionistas.setConsecutivoAsimilado(null);
	 			}
	 			
	 			guardar(catComisionistas);
 			}else{
 				throw new ValidationException("error.validacion","El comisionista no se puede actualizar.");
 			}
			
 		} catch (ValidationException e) {
 			throw e;
 		}  catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al actualizar comisionista");
		} 
		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#modificarDatos(finanmadrid.persistencia.pojo.CatComisionistas)
	 */
	@Override
	public void guardarDatosComisionista(ComisionistaBean comisionista,SqlDomicilios domiciliosBean, 
			String ctaSeleccionada) throws FinanMadridException, ValidationException {
		log.debug("Guardando datos del comisionista...");
			
 		try {
 			
// 			RechazadosHacienda noAutorizado = (RechazadosHacienda) findUniqueByProperties(RechazadosHacienda.class, "rfc = ? and catStatusUsuario.cveStatusUsuario = ? ", comisionista.getComRfc().trim(),1l);
// 			if (noAutorizado != null) {
// 				throw new ValidationException("error.validacion","El comisionista con RFC "+comisionista.getComRfc()+" se encuentra en la lista de NO AUTORIZADOS por la Secretarï¿½a de Hacienda.");
// 			}
 			
 			if(ctaSeleccionada.length()==0) {
 				if (comisionista.getNumCuenta() != null && comisionista.getNumCuenta().length() != 18) {
 	 				throw new ValidationException("error.validacion","Verificar el numero de cuenta, debe ser de 18 Digitos.");
 	 			}
 	 			
 	 			if (comisionista.getNumCuentaVal() != null && comisionista.getNumCuentaVal().length() != 18) {
 	 				throw new ValidationException("error.validacion","Verificar el numero de cuenta a validar, debe ser de 18 Digitos.");
 	 			}
 	 			
 	 			if(!comisionista.getNumCuenta().equals(comisionista.getNumCuentaVal())){
 	 				throw new ValidationException("error.validacion","El numero de cuenta no ha podido ser validado.");
 	 			}	
 			}
 
 			//CatComisionistas catComisionistasXrfc =(CatComisionistas)findUniqueByProperties(CatComisionistas.class, "comRfc = ?", comisionista.getComRfc());
 			
			CatComisionistas catComisionistas = new CatComisionistas();
			catComisionistas = (CatComisionistas) findById(/*catComisionistasXrfc.getIdComisionista()*/
					comisionista.getIdComisionista(), CatComisionistas.class);
			
			if(catComisionistas != null) {
				
				catComisionistas.setComRfc(comisionista.getComRfc().trim());
				catComisionistas.setEmail(comisionista.getEmail().trim());
				
				if(ctaSeleccionada.length()!=0) {
		 			String [] datosCta= ctaSeleccionada.split(",");
		 			catComisionistas.setNumCuenta(datosCta[0]);	 			
		 			catComisionistas.setCatBancos(new CatBancos(new Long(datosCta[1])));
		 			catComisionistas.setCatTiposCuenta(new CatTiposCuenta(new Long(datosCta[2])));
				}else {
					catComisionistas.setCatBancos(new CatBancos(comisionista.getIdBanco()));
		 			catComisionistas.setCatTiposCuenta(new CatTiposCuenta(comisionista.getCveTipoCuenta()));
		 			catComisionistas.setNumCuenta(comisionista.getNumCuenta());	 	
				}
				
	 						
	 			catComisionistas.setFmatfTEstatusComisionista(new FmatfTEstatusComisionista(comisionista.getIdEstatus()));
	 			catComisionistas.setCurp(comisionista.getCurp().trim());
	 			catComisionistas.setCatPersonas(new CatPersonas(comisionista.getTipoPersona()));
//	 			Long tipoComisionista = TipoComisionista.COMISIONISTA.getId();
//	 			if (TipoPersona.FISICA.getId().equals(comisionista.getTipoPersona())){
//	 				tipoComisionista = comisionista.getIdTipoComisionista();
//	 			}
	 			Long tipoComisionista = comisionista.getIdTipoComisionista();
	 			catComisionistas.setFmatfTCatTipoComisionista(new FmatfTCatTipoComisionista(tipoComisionista));
	 			if(TipoComisionista.ASIMILADOS.getId().equals(catComisionistas.getFmatfTCatTipoComisionista().getIdTipoComisionista())){
	 				Long consecutivo = 0L;
	 				List<CatComisionistas> catComisionistasLista = (List<CatComisionistas>) findByProperties(CatComisionistas.class, "fmatfTCatTipoComisionista.idTipoComisionista = 3 and consecutivoAsimilado is not null and idComisionista != ? order by consecutivoAsimilado desc ",0L);
	 				for (CatComisionistas element : catComisionistasLista) {
	 					consecutivo = element.getConsecutivoAsimilado();
	 					break;
					}
	 				catComisionistas.setConsecutivoAsimilado(consecutivo+1);
	 			}else{
	 				catComisionistas.setConsecutivoAsimilado(null);
	 			}
	 			
	 			catComisionistas.setFechaModificacion(comisionista.getFechaModificacion());
	 			catComisionistas.setUsuario(comisionista.getUsuario());
	 			
	 			guardar(catComisionistas);
	 			
	 			Domicilios domicilio = domiciliosManejador.guardarDomicilio(domiciliosBean);
	 			if(domicilio != null){
		 	 			RelComisionistaDomicilios relComDom = (RelComisionistaDomicilios) findById(new RelComisionistaDomiciliosId(catComisionistas, domicilio), RelComisionistaDomicilios.class);
		 	 			if (relComDom == null) {
		 	 				relComDom = new RelComisionistaDomicilios(catComisionistas, domicilio);
		 	 				guardar(relComDom);
		 	 			}
	 			}
	 			
 			}else{
 				throw new ValidationException("error.validacion","El comisionista no se puede actualizar.");
 			}
			
 		} catch (ValidationException e) {
 			throw e;
 		}  catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al actualizar comisionista");
		} 
	}
	public void actualizaCuentas(String comisionista,
			String ctaSeleccionada, 
			String agregarCtaPrinc) {
		HashMap <String,FmatfTCtasComisionista> map = new HashMap <String,FmatfTCtasComisionista>();
		boolean mismaCta= false;
		try {
			
			String [] datosCtaAnterior = comisionista.split(",");
			Long idComisionista = new Long(datosCtaAnterior[0]);
			String ctaComisionista = new String(datosCtaAnterior[1]);
			CatComisionistas catComisionistaBD = new CatComisionistas();
			catComisionistaBD = (CatComisionistas) findById(idComisionista, CatComisionistas.class);
			
			
			String ctaAnterior= new String (catComisionistaBD.getNumCuenta());// datosCtaAnterior[1];
			Long idBancoAnterior = new Long(catComisionistaBD.getCatBancos().getIdBanco());// new Long(datosCtaAnterior[2]);
			Long tipoCtaAnterior =new Long(catComisionistaBD.getCatTiposCuenta().getCveTipoCuenta());// Long(datosCtaAnterior[3]);
			
			String lCtaSeleccionada="";
			mismaCta= ctaComisionista.equals(ctaAnterior);
			
			if(ctaSeleccionada.length()!=0 || ("S".equals(agregarCtaPrinc)&&mismaCta==false) ) {
					
				if(ctaSeleccionada.length()!=0) {
		 			String [] datosCta= ctaSeleccionada.split(",");
		 			lCtaSeleccionada=datosCta[0];
				}
				@SuppressWarnings("unchecked")
				List <FmatfTCtasComisionista>  lstCtas = new ArrayList<FmatfTCtasComisionista>();
				lstCtas =  (List<FmatfTCtasComisionista>) findByProperty("id.idComisionista",
						new Long(idComisionista),
						FmatfTCtasComisionista.class, Order.asc("id.numCuenta"));
				
				for(FmatfTCtasComisionista elem:lstCtas) {
					
					FmatfTCtasComisionistaId id= new FmatfTCtasComisionistaId(
							new Long(idComisionista),
							new String(elem.getId().getNumCuenta()));
					
					FmatfTCtasComisionista registro = new FmatfTCtasComisionista(id);
					registro.setCveTipoCuenta(new Long(elem.getCveTipoCuenta()));
					registro.setIdBco(new Long(elem.getIdBco()));
					System.out.println("cuenta en lista:"+elem.getId().getNumCuenta());
					
					map.put(new String(elem.getId().getNumCuenta()), registro);
						
				}
				borrarCtas(idComisionista);
				//	 				Elimina de la lista
				if(map.containsKey(lCtaSeleccionada)) {
					map.remove(lCtaSeleccionada);

					System.out.println("cuenta anterior:" +ctaAnterior);
					FmatfTCtasComisionistaId id= new FmatfTCtasComisionistaId(
						idComisionista,
						ctaAnterior);

					//agrega la que tenia el comisionista
					FmatfTCtasComisionista regCtaAnteriorl = new FmatfTCtasComisionista(id);
					regCtaAnteriorl.setCveTipoCuenta(new Long (tipoCtaAnterior));
					regCtaAnteriorl.setIdBco(idBancoAnterior);
					map.put(ctaAnterior, regCtaAnteriorl);

				}
								
				if(("S".equals(agregarCtaPrinc)&&mismaCta==false) ) {
					System.out.println("cuenta anterior:" +ctaAnterior);
					FmatfTCtasComisionistaId id= new FmatfTCtasComisionistaId(
					idComisionista,
					ctaAnterior);
				
					FmatfTCtasComisionista regCtaAnteriorl = new FmatfTCtasComisionista(id);
					regCtaAnteriorl.setCveTipoCuenta(new Long (tipoCtaAnterior));
					regCtaAnteriorl.setIdBco(idBancoAnterior);
					map.put(ctaAnterior, regCtaAnteriorl);
				}
			}
			guardarCtas(map);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	private void borrarCtas(Long idComisionista) {
//			System.out.println("Recorrer mediante entry e iterator");
		List <FmatfTCtasComisionista>  lstCtas = new ArrayList<FmatfTCtasComisionista>();
		lstCtas =  (List<FmatfTCtasComisionista>) findByProperty("id.idComisionista",idComisionista, FmatfTCtasComisionista.class, Order.asc("id.numCuenta"));
		for(FmatfTCtasComisionista elem:lstCtas) {
			eliminar(elem);
		}
	}
	public void guardarCtas(HashMap <String,FmatfTCtasComisionista> map) {
		try {
			Iterator<Entry<String, FmatfTCtasComisionista>> iterator = map.entrySet().iterator();
				while (iterator.hasNext()) {
					Map.Entry entry = (Map.Entry) iterator.next();
					System.out.println("Clave: " + entry.getKey() );//+ ", valor: " + entry.getValue());
					guardar(entry.getValue());
//			    
				}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public void guardarBitacora(ComisionistaBean catComisionistas, Long idUsuario,String cp, String descripcion) throws FinanMadridException, ValidationException {
			
		CatComisionistas catComisionistaBD = new CatComisionistas();
		FmatfTBitacoraComisionistas bitacora = new FmatfTBitacoraComisionistas();
		
		
		if(idUsuario != null && catComisionistas != null){
			catComisionistaBD.setIdComisionista(catComisionistas.getIdComisionista());
			catComisionistaBD.setComRfc(catComisionistas.getComRfc());
			catComisionistaBD.setNumCuenta(catComisionistas.getNumCuenta());
			catComisionistaBD.setCatBancos(new CatBancos(catComisionistas.getIdBanco()));
			catComisionistaBD.setCatTiposCuenta(new CatTiposCuenta(catComisionistas.getCveTipoCuenta()));
			
			List<CatComisionistas>	catComisionistaBD1 = (List<CatComisionistas>) findByExample(catComisionistaBD);
			for (CatComisionistas elem:catComisionistaBD1) {
				bitacora.setIdComisionista(new Long(elem.getIdComisionista()));	
			}
			
			
//				if(catComisionistas.getIdComisionista() != null){
////					FmatfTBitacoraComisionistas bitacora = new FmatfTBitacoraComisionistas();
//	 	 			bitacora.setFecha(new Date());
//	 	 			bitacora.setCatUsuarios(new CatUsuarios(idUsuario));
//	 	 			bitacora.setDescripcion("El comisionista fue actualizado.");
//	 	 			
////	 	 			bitacora.setIdComisionista(new Long(catComisionistas.getIdComisionista()));
//	 	 			bitacora.setCatPersonas(new CatPersonas(new Long(catComisionistas.getTipoPersona())));
//	 	 			bitacora.setCatBancos(new CatBancos(new Long(catComisionistas.getIdBanco())));
//	 	 			bitacora.setCatTiposCuenta(new CatTiposCuenta(new Long(catComisionistas.getCveTipoCuenta())));
//	 	 			bitacora.setNumCuenta(new String(catComisionistas.getNumCuenta()));
//	 	 			bitacora.setFmatfTCatTipoComisionista(new FmatfTCatTipoComisionista(catComisionistas.getIdTipoComisionista()));
//	 	 			bitacora.setCp(new String(cp));
//	 	 			
//	 	 			guardar(bitacora);					
//				}else{
					
	 	 			bitacora.setFecha(new Date());
	 	 			bitacora.setCatUsuarios(new CatUsuarios(idUsuario));
	 	 			bitacora.setDescripcion(descripcion);//("El comisionista fue registrado.");
	 	 			
	 	 			
	 	 			bitacora.setCatPersonas(new CatPersonas(new Long(catComisionistas.getTipoPersona())));
	 	 			bitacora.setCatBancos(new CatBancos(new Long(catComisionistas.getIdBanco())));
	 	 			bitacora.setCatTiposCuenta(new CatTiposCuenta(new Long(catComisionistas.getCveTipoCuenta())));
	 	 			bitacora.setNumCuenta(new String(catComisionistas.getNumCuenta()));
	 	 			bitacora.setFmatfTCatTipoComisionista(new FmatfTCatTipoComisionista(catComisionistas.getIdTipoComisionista()));
	 	 			bitacora.setCp(cp);
	 	 			System.out.println("guarda historico comisionista:" +bitacora.getIdComisionista());
	 	 			guardar(bitacora);
//				}
 			}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#eliminarComisionista(finanmadrid.persistencia.pojo.CatComisionistas)
	 */
	@Override
	public void eliminarComisionista(ComisionistaBean comisionista) throws FinanMadridException {
		log.debug("Eliminando comisionista...");
		try {

			RelComisionistaDomicilios relComisionistaDomicilios  = (RelComisionistaDomicilios) findUniqueByProperty("id.catComisionistas.idComisionista", comisionista.getIdComisionista(), RelComisionistaDomicilios.class);
			Domicilios domicilio = relComisionistaDomicilios.getId().getDomicilios();
			
			eliminar(relComisionistaDomicilios);
			eliminar(domicilio);
			
			RelComisionistaTelefonos relComisionistaTelefonos = (RelComisionistaTelefonos) findUniqueByProperty("id.catComisionistas.idComisionista", comisionista.getIdComisionista(), RelComisionistaTelefonos.class);
			Telefonos telefono = relComisionistaTelefonos.getId().getTelefonos();
			
			eliminar(relComisionistaTelefonos);
			eliminar(telefono);
			
			CatComisionistas catComisionistas = (CatComisionistas) findById(comisionista.getIdComisionista(), CatComisionistas.class);
			eliminar(catComisionistas);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al eliminar comisionista.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#consultarDomicilio(java.lang.Long)
	 */
	@Override
	public SqlDomicilios consultarDomicilio(final Long idComisionista) throws FinanMadridException {
		log.debug("Consultando domicilio de comisionista...");
		try {
			SqlDomicilios sqlDomicilio = new SqlDomicilios();

			RelComisionistaDomicilios relComisionistaDomicilios = (RelComisionistaDomicilios) findUniqueByProperty("id.catComisionistas.idComisionista", idComisionista, RelComisionistaDomicilios.class); 
			if(relComisionistaDomicilios != null){
				Domicilios domicilio = relComisionistaDomicilios.getId().getDomicilios();
				BeanUtils.copyProperties(sqlDomicilio, domicilio);			
				sqlDomicilio.setCveTipoCalle(domicilio.getCatTiposCalle().getCveTipoCalle());
				sqlDomicilio.setCveCiudad(domicilio.getCatCiudades().getCveCiudad());
				sqlDomicilio.setCveEstado(domicilio.getCatEstados().getCveEstado());
				sqlDomicilio.setCveColonia(Parser.mkLong(domicilio.getColonia()));
			}
			
			return sqlDomicilio;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar domicilio de comisionista.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comisionistas.ComisionistasService#consultarTelefono(java.lang.Long)
	 */
	@Override
	public SqlTelefonos consultarTelefono(final Long idComisionista) throws FinanMadridException {
		log.debug("Consultando telefono de comisionista...");
		try {
			SqlTelefonos sqlTelefono = new SqlTelefonos();

			RelComisionistaTelefonos relComisionistaTelefonos = (RelComisionistaTelefonos) findUniqueByProperty("id.catComisionistas.idComisionista", idComisionista, RelComisionistaTelefonos.class);
			if(relComisionistaTelefonos != null){
				Telefonos telefono = relComisionistaTelefonos.getId().getTelefonos();
				
				BeanUtils.copyProperties(sqlTelefono, telefono);
				sqlTelefono.setCveTipoTelefono(telefono.getCatTipoTelefonos().getCveTipoTelefono());
			}

			
			return sqlTelefono;
		} catch (Exception e) {
			e.fillInStackTrace();
			throw new FinanMadridException("error.general","Al consultar telefono de comisionista.");
		}
	}
	
	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setDomiciliosManejador(DomiciliosService domiciliosManejador) {
		this.domiciliosManejador = domiciliosManejador;
	}

	public void setTelefonosManejador(TelefonosService telefonosManejador) {
		this.telefonosManejador = telefonosManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}


	public void setLectorExcel(
			LectorExcel<CargaMasivaCatalogoComisionistaBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}
	
	
	
	
	
}
