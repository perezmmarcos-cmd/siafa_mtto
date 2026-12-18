package finanmadrid.dominio.apertura.morales;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;

import finanmadrid.beans.solicitud.DomicilioBean;
import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.beans.solicitud.moral.InfJuridicaBean;
import finanmadrid.beans.solicitud.moral.ProspectoMoralBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.NumeracionDomicilioClienteCnbv;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.DatosGeneralesManejador;
import finanmadrid.forms.apertura.pmorales.DatosGeneralesMoralesForm;
import finanmadrid.forms.apertura.pmorales.DatosGeneralesTitularForm;
import finanmadrid.persistencia.ext.dao.DatosGeneralesMoralesExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatfTCatRegimenFiscal;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.FmatfTCatUsoCfdi;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.Telefonos;

@SuppressWarnings("unchecked")
public class DatosGeneralesMoralesManejador extends DatosGeneralesManejador {
	private static final Log log = LogFactory.getLog(DatosGeneralesMoralesManejador.class);
	
	private DatosGeneralesMoralesExtDAO datosGeneralesMoralesDAO = new DatosGeneralesMoralesExtDAO();
	
	/**
	 * Inserta una persona moral nueva a la BD
	 * 
	 * @param prosOper
	 * @param objeto
	 * @param rol
	 * @throws Exception
	 */
	public Morales insertar(ProspectoOperaciones prospectoOperaciones, Morales moral, DatosGeneralesMoralesForm datosGeneralesForm, Rol rol, Object usr) throws Exception{
		// instanciamos los objectos minimos requeridos
		List accesoriosList = new ArrayList();
		
		ProspectoMoralBean prospectoMoralBean = new ProspectoMoralBean();
		prospectoMoralBean.setProspectoMoral(new ProspectosMorales());
		accesoriosList.add(prospectoMoralBean);
		
		InfJuridicaBean infJuridicaBean = new InfJuridicaBean();
		infJuridicaBean.setInfJuridica(new InfJuridica());
		accesoriosList.add(infJuridicaBean);
		
		DomicilioBean domicilioBean = new DomicilioBean();
		domicilioBean.setDom(new Domicilios());
		accesoriosList.add(domicilioBean);
		
		TelefonoBean telefonoBean = new TelefonoBean();
		telefonoBean.setTelefono(new Telefonos());
		accesoriosList.add(telefonoBean);
		
		try {
			moral = findMoral(moral, datosGeneralesForm);
			
			if (datosGeneralesForm instanceof DatosGeneralesTitularForm) {
				DatosGeneralesTitularForm datosGeneralesTitularForm = (DatosGeneralesTitularForm)datosGeneralesForm;				
				actualizarProspectoOperacion(prospectoOperaciones, datosGeneralesTitularForm, moral.getRfc(), EstatusOperacion.PARCIAL);
			}
			
			actualizarDatosMoral(accesoriosList, datosGeneralesForm);
			datosGeneralesMoralesDAO.insertarDb(prospectoOperaciones, moral, accesoriosList, rol,usr);
		} catch (Exception e){
			log.error(e.getMessage().toString());
		}
		return moral;
	}
	
	/**
	 * Realiza la actualizacion de los datos y la afectacion de los modelos en la BD
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param lst
	 */
	public Morales actualizar(ProspectoOperaciones prospectoOperaciones, Morales moral, List<?> accesoriosList, DatosGeneralesMoralesForm datosGeneralesForm, Rol rol) throws Exception {
		log.info("[Iniciando] Modificación de Persona Moral...");
		
		try {
		
			// Guardamos el id del avalanterior para que podamos borrar los prospectos anteoriores
			Long idAvalAnterior = moral.getIdPersona();
			// Buscamos si el RFC obtenido de la forma ya existe en la BD
			moral = findMoral(moral,datosGeneralesForm);
			//Actualizamos información del prospecto operación
			if (datosGeneralesForm instanceof DatosGeneralesTitularForm){
				DatosGeneralesTitularForm datosGeneralesTitularForm = (DatosGeneralesTitularForm)datosGeneralesForm;				
				actualizarProspectoOperacion(prospectoOperaciones, datosGeneralesTitularForm, moral.getRfc(), EstatusOperacion.PARCIAL);
			}
			//Actuializamos los accesorios con la informacion de la forma 
			actualizarDatosMoral(accesoriosList, datosGeneralesForm);
			//Verificamoa los prospectos de cada modelo
			verficarProspectos(prospectoOperaciones, moral, accesoriosList, rol);
			// Realiza la afectacion a la BD de los modelos actualizados
			datosGeneralesMoralesDAO.updatedDB(prospectoOperaciones, moral, accesoriosList, idAvalAnterior, rol);
			
		} catch (Exception e) {
			log.error("Al actualizar un Persona Moral: " + e.getMessage());
			throw e;
		}
		log.info("Modificación de Persona Moral [Terminado] ");
		return moral;
		
	}
	
	/**
	 * Verifica si el accesorio tiene un prospecto asignado si no crea uno nuevo
	 * 
	 * @param prosOper
	 * @param moral
	 * @param accesoriosList
	 * @param rol
	 */
	private void verficarProspectos(ProspectoOperaciones prosOper, Morales moral, List<?> accesoriosList, Rol rol){
		log.debug("Actualizando información de los accesorios del Aval...");
		for (Object entity : accesoriosList) {
			if (entity instanceof ProspectoMoralBean) {
				ProspectoMoralBean pm = (ProspectoMoralBean) entity;
				if (pm.getAccess() == null){
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prosOper, moral.getIdPersona(), TipoPersona.MORAL.getId(), pm.getProspectoMoral().getIdProsMoral(), TipoAccesorio.PROSPECTOS_MORALES.getIdLong(), rol.getIdLong(), pm.getAccess().getStatusActivo());
					pm.setAccess(prospecto);
				}
			} else if (entity instanceof InfJuridicaBean) {
				InfJuridicaBean infj = (InfJuridicaBean) entity;
				if (infj.getAccess() == null){
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prosOper, moral.getIdPersona(), TipoPersona.MORAL.getId(), infj.getInfJuridica().getIdInfJuridica(), TipoAccesorio.INFORMACION_JURIDICA_MORAL.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
					infj.setAccess(prospecto);
				}
			} else if (entity instanceof DomicilioBean) {
				DomicilioBean domicilioBean = (DomicilioBean) entity;
				if (domicilioBean.getPDom() == null) {
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prosOper, moral.getIdPersona(), TipoPersona.MORAL.getId(), domicilioBean.getDom().getIdDomicilio(), TipoAccesorio.DOMICILIO.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
					domicilioBean.setPDom(prospecto);
				}
			} else if (entity instanceof TelefonoBean) {
				TelefonoBean telefonoBean = (TelefonoBean) entity;
				if (telefonoBean.getAccess() == null) {
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prosOper, moral.getIdPersona(), TipoPersona.MORAL.getId(), telefonoBean.getTelefono().getIdTelefono(), TipoAccesorio.TELEFONO.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
					telefonoBean.setAccess(prospecto);
				}
			}
		}
	}
	
	/**
	 * Actualiza los los objetos de la lista con los del valueObject
	 * 
	 * @param moral
	 * @param accesoriosList
	 * @param objeto
	 */
	public void actualizarDatosMoral(List accesoriosList, DatosGeneralesMoralesForm datosGeneralesForm) throws Exception{
		SimpleDateFormat fecha = new SimpleDateFormat("dd/MM/yyyy");
		Map<TipoTelefono,TelefonoBean> telefonosMap = new HashMap<TipoTelefono,TelefonoBean>();
		try {
			int countTels = 0;
			for(Object accesorio:accesoriosList){
				if (accesorio instanceof ProspectoMoralBean){
					ProspectoMoralBean prospectoMoralBean= (ProspectoMoralBean) accesorio;
					
					prospectoMoralBean.getProspectoMoral().setPaginaWeb(datosGeneralesForm.getTxtWeb());
					prospectoMoralBean.getProspectoMoral().setCorreo(datosGeneralesForm.getTxtEmail());

				} else if (accesorio instanceof InfJuridicaBean){
					InfJuridicaBean infJuridicaBean = (InfJuridicaBean) accesorio;

					infJuridicaBean.getInfJuridica().setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(datosGeneralesForm.getComboRegimenFiscal()));
//					infJuridicaBean.getInfJuridica().setFmatfTCatRegimenCapital(new FmatfTCatRegimenCapital(datosGeneralesForm.getComboRegimenCapital()));
					
					if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Arrendamiento).equals(datosGeneralesForm.getComboRegimenFiscal())
							|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(datosGeneralesForm.getComboRegimenFiscal())
							|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Coordinados).equals(datosGeneralesForm.getComboRegimenFiscal())
							|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(datosGeneralesForm.getComboRegimenFiscal())){
						infJuridicaBean.getInfJuridica().setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));

					}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Demas_ingresos).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(datosGeneralesForm.getComboRegimenFiscal()) || 
							new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(datosGeneralesForm.getComboRegimenFiscal()) || 
							new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(datosGeneralesForm.getComboRegimenFiscal()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(datosGeneralesForm.getComboRegimenFiscal())){
						infJuridicaBean.getInfJuridica().setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));

					}
					
					infJuridicaBean.getInfJuridica().setRazonSocialCorta(datosGeneralesForm.getNombreCorto());
					
					infJuridicaBean.getInfJuridica().setRepresentanteLegal(datosGeneralesForm.getTxtNombreRepresentante());
					infJuridicaBean.getInfJuridica().setRfcRepresentanteLegal(datosGeneralesForm.getTxtRFCRepresentante());

					infJuridicaBean.getInfJuridica().setEscrituraPublica(datosGeneralesForm.getTxtEscrituraPub());
					infJuridicaBean.getInfJuridica().setFechaEscrituraPublica(fecha.parse(datosGeneralesForm.getTxtFechaEscrituraPub()));
					infJuridicaBean.getInfJuridica().setNombreNotario(datosGeneralesForm.getTxtNombreNotarioPub());
					infJuridicaBean.getInfJuridica().setNumNotario(datosGeneralesForm.getTxtNumNotarioPub());
					infJuridicaBean.getInfJuridica().setFolioMercantil(datosGeneralesForm.getTxtFolioMercantilPub());

					infJuridicaBean.getInfJuridica().setEscrituraPoderes(datosGeneralesForm.getTxtEscrituraPod());
					infJuridicaBean.getInfJuridica().setFechaEscrituraPoderes(fecha.parse(datosGeneralesForm.getTxtFechaEscrituraPod()));
					infJuridicaBean.getInfJuridica().setNombreNotarioPoderes(datosGeneralesForm.getTxtNombreNotarioPod());
					infJuridicaBean.getInfJuridica().setNumNotarioPoderes(datosGeneralesForm.getTxtNumNotarioPod());
					infJuridicaBean.getInfJuridica().setFolioPoderes(datosGeneralesForm.getTxtFolioMercantilPod());
				} else if (accesorio instanceof DomicilioBean){
					DomicilioBean domicilioBean = (DomicilioBean) accesorio;
					domicilioBean.getDom().setCatTiposCalle(new CatTiposCalle());
					domicilioBean.getDom().getCatTiposCalle().setCveTipoCalle(Parser.mkLong(datosGeneralesForm.getCboCalle()));
					domicilioBean.getDom().setCalle(datosGeneralesForm.getTxtCalle());
					domicilioBean.getDom().setNumeroExt(datosGeneralesForm.getTxtNoExt());
					domicilioBean.getDom().setNumeroInt(datosGeneralesForm.getTxtNoInt());
					domicilioBean.getDom().setColonia(datosGeneralesForm.getCboColonia());
					domicilioBean.getDom().setCp(datosGeneralesForm.getTxtCP());
					
					domicilioBean.getDom().setCatCiudades(new CatCiudades());
					domicilioBean.getDom().getCatCiudades().setCveCiudad(Parser.mkLong(datosGeneralesForm.getCboCiudad()));
					domicilioBean.getDom().setCatEstados(new CatEstados());
					domicilioBean.getDom().getCatEstados().setCveEstado(Parser.mkLong(datosGeneralesForm.getCboEstado()));
					if(datosGeneralesForm.getComboTipoDomicilio()!=null) {
						domicilioBean.getDom().setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(datosGeneralesForm.getComboTipoDomicilio()));
					} else {
						domicilioBean.getDom().setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(1l));
					}
					domicilioBean.getDom().setNumeraDomicilioCnbv(NumeracionDomicilioClienteCnbv.DOMICILIO_PRINCIPAL.getId());
					domicilioBean.getDom().setUltimaModificacionDomicilio(new Date());
					domicilioBean.setSaved(true);
				} else if (accesorio instanceof TelefonoBean){
					TelefonoBean telefonoBean = (TelefonoBean) accesorio;

					if (countTels == 0){
						telefonoBean.getTelefono().setCatTipoTelefonos(new CatTipoTelefonos());
						telefonoBean.getTelefono().getCatTipoTelefonos().setCveTipoTelefono(TipoTelefono.OFICINA.getIdLong());
						telefonoBean.getTelefono().setLada(datosGeneralesForm.getTxtLada1());
						telefonoBean.getTelefono().setTelefono(datosGeneralesForm.getTxtTelefono1());
						telefonoBean.getTelefono().setExtension(datosGeneralesForm.getTxtExtension1());
						telefonoBean.setSaved(true);
					} 
					else if (countTels > 0  && TipoTelefono.OFICINA.getIdLong().equals(telefonoBean.getTelefono().getCatTipoTelefonos().getCveTipoTelefono())){
						if (Str.tieneValor(datosGeneralesForm.getTxtLada2())){
							telefonosMap.put(TipoTelefono.OFICINA,telefonoBean);
						} else {
							telefonoBean.setSaved(false);
						}
					}
					else if (countTels > 0  && TipoTelefono.FAX.getIdLong().equals(telefonoBean.getTelefono().getCatTipoTelefonos().getCveTipoTelefono())){
						if (Str.tieneValor(datosGeneralesForm.getTxtLada3())){
							telefonosMap.put(TipoTelefono.FAX,telefonoBean);
						} else {
							telefonoBean.setSaved(false);
						}
					}
					
					countTels++;
				}
			}
			// Actualizamos telefonos no requeridos
			{  
				if (!Str.esVacio(datosGeneralesForm.getTxtLada2().trim())){
					TelefonoBean telefonoBean = telefonosMap.get(TipoTelefono.OFICINA);
					if ( telefonoBean == null){
						telefonoBean = new TelefonoBean(); 
						telefonoBean.setTelefono(new Telefonos());
						accesoriosList.add(telefonoBean);
					}
					telefonoBean.getTelefono().setCatTipoTelefonos(new CatTipoTelefonos());
					telefonoBean.getTelefono().getCatTipoTelefonos().setCveTipoTelefono(TipoTelefono.OFICINA.getIdLong());
					telefonoBean.getTelefono().setLada(datosGeneralesForm.getTxtLada2());
					telefonoBean.getTelefono().setTelefono(datosGeneralesForm.getTxtTelefono2());
					telefonoBean.getTelefono().setExtension(datosGeneralesForm.getTxtExtension2());
					telefonoBean.setSaved(true);
					
				}
				if (!Str.esVacio(datosGeneralesForm.getTxtLada3().trim())){
					TelefonoBean telefonoBean = telefonosMap.get(TipoTelefono.FAX);
					if ( telefonoBean == null){
						telefonoBean = new TelefonoBean();
						telefonoBean.setTelefono(new Telefonos());
						accesoriosList.add(telefonoBean);
					}
					telefonoBean.getTelefono().setCatTipoTelefonos(new CatTipoTelefonos());
					telefonoBean.getTelefono().getCatTipoTelefonos().setCveTipoTelefono(TipoTelefono.FAX.getIdLong());
					telefonoBean.getTelefono().setLada(datosGeneralesForm.getTxtLada3());
					telefonoBean.getTelefono().setTelefono(datosGeneralesForm.getTxtTelefono3());
					telefonoBean.getTelefono().setExtension(datosGeneralesForm.getTxtExtension3());
					telefonoBean.setSaved(true);
					
				}
			}
		} catch(Exception e){
			log.error("Error en al parsear los datos de la forma a los modelos: " + e.getMessage().toString());
			throw e;
		}
	}
	
	
	/**
	 * Actualiza los los objetos de la lista con los del valueObject
	 * 
	 * @param moral
	 * @param accesoriosList
	 * @param objeto
	 */
	public void actualizarDatosForma(Morales moral, List accesoriosList, DatosGeneralesMoralesForm datosGeneralesForm) throws Exception{
		SimpleDateFormat fecha = new SimpleDateFormat("dd/MM/yyyy");
		try {
			if (moral != null) {
				datosGeneralesForm.setTxtCliRfc(moral.getRfc());
				datosGeneralesForm.setTxtRazonSocial(moral.getRazonSocial());
			}
			int countTels = 0;
			for(Object accesorio:accesoriosList){
				if (accesorio instanceof ProspectoMoralBean){
					ProspectoMoralBean prospectoMoralBean= (ProspectoMoralBean) accesorio;
					
					datosGeneralesForm.setTxtWeb(prospectoMoralBean.getProspectoMoral().getPaginaWeb());
					datosGeneralesForm.setTxtEmail(prospectoMoralBean.getProspectoMoral().getCorreo());

				} else if (accesorio instanceof InfJuridicaBean){
					InfJuridicaBean infJuridicaBean = (InfJuridicaBean) accesorio;
					if(infJuridicaBean.getInfJuridica().getFmatfTCatRegimenFiscal()!=null){
						datosGeneralesForm.setComboRegimenFiscal(infJuridicaBean.getInfJuridica().getFmatfTCatRegimenFiscal().getIdRegimenFiscal());
					}
//					if(infJuridicaBean.getInfJuridica().getFmatfTCatRegimenCapital()!=null){
//						datosGeneralesForm.setComboRegimenCapital(infJuridicaBean.getInfJuridica().getFmatfTCatRegimenCapital().getIdRegimenCapital());
//					}
//					if(infJuridicaBean.getInfJuridica().getFmatfTCatUsoCfdi()!=null){
//						datosGeneralesForm.setComboUsoCfdi(infJuridicaBean.getInfJuridica().getFmatfTCatUsoCfdi().getIdUsoCfdi());
//					}
					if(infJuridicaBean.getInfJuridica().getRazonSocialCorta()!=null){
						datosGeneralesForm.setNombreCorto(infJuridicaBean.getInfJuridica().getRazonSocialCorta());
					}
					
					datosGeneralesForm.setTxtNombreRepresentante(infJuridicaBean.getInfJuridica().getRepresentanteLegal());
					datosGeneralesForm.setTxtRFCRepresentante(infJuridicaBean.getInfJuridica().getRfcRepresentanteLegal());
					
					datosGeneralesForm.setTxtEscrituraPub(infJuridicaBean.getInfJuridica().getEscrituraPublica());
					datosGeneralesForm.setTxtFechaEscrituraPub(fecha.format(infJuridicaBean.getInfJuridica().getFechaEscrituraPublica()));
					datosGeneralesForm.setTxtNombreNotarioPub(infJuridicaBean.getInfJuridica().getNombreNotario());
					datosGeneralesForm.setTxtNumNotarioPub(infJuridicaBean.getInfJuridica().getNumNotario());
					datosGeneralesForm.setTxtFolioMercantilPub(infJuridicaBean.getInfJuridica().getFolioMercantil());

					datosGeneralesForm.setTxtEscrituraPod(infJuridicaBean.getInfJuridica().getEscrituraPoderes());
					datosGeneralesForm.setTxtFechaEscrituraPod(fecha.format(infJuridicaBean.getInfJuridica().getFechaEscrituraPoderes()));
					datosGeneralesForm.setTxtNombreNotarioPod(infJuridicaBean.getInfJuridica().getNombreNotarioPoderes());
					datosGeneralesForm.setTxtNumNotarioPod(infJuridicaBean.getInfJuridica().getNumNotarioPoderes());
					datosGeneralesForm.setTxtFolioMercantilPod(infJuridicaBean.getInfJuridica().getFolioPoderes());
					
				} else if (accesorio instanceof DomicilioBean){
					DomicilioBean domicilioBean = (DomicilioBean) accesorio;
					datosGeneralesForm.setCboCalle(domicilioBean.getDom().getCatTiposCalle().getCveTipoCalle().toString());
					datosGeneralesForm.setTxtCalle(domicilioBean.getDom().getCalle());
					datosGeneralesForm.setTxtNoExt(domicilioBean.getDom().getNumeroExt());
					datosGeneralesForm.setTxtNoInt(domicilioBean.getDom().getNumeroInt());
					datosGeneralesForm.setTxtCP(domicilioBean.getDom().getCp());
					datosGeneralesForm.setCboColonia(domicilioBean.getDom().getColonia());
					datosGeneralesForm.setCboCiudad(domicilioBean.getDom().getCatCiudades().getCveCiudad().toString());
					datosGeneralesForm.setCboEstado(domicilioBean.getDom().getCatEstados().getCveEstado().toString());
					datosGeneralesForm.setComboTipoDomicilio(domicilioBean.getDom().getFmatfTCatTiposDomicilios().getIdTiposDomicilios());
				} else if (accesorio instanceof TelefonoBean){
					TelefonoBean telefonoBean = (TelefonoBean) accesorio;

					if (countTels == 0){
						datosGeneralesForm.setCboTipoTel1(TipoTelefono.OFICINA.getId());
						datosGeneralesForm.setTxtLada1(telefonoBean.getTelefono().getLada());
						datosGeneralesForm.setTxtTelefono1(telefonoBean.getTelefono().getTelefono());
						datosGeneralesForm.setTxtExtension1(telefonoBean.getTelefono().getExtension());
					} 
					else if (countTels > 0  && TipoTelefono.OFICINA.getIdLong().equals(telefonoBean.getTelefono().getCatTipoTelefonos().getCveTipoTelefono())){
						datosGeneralesForm.setCboTipoTel2(TipoTelefono.OFICINA.getId());
						datosGeneralesForm.setTxtLada2(telefonoBean.getTelefono().getLada());
						datosGeneralesForm.setTxtTelefono2(telefonoBean.getTelefono().getTelefono());
						datosGeneralesForm.setTxtExtension2(telefonoBean.getTelefono().getExtension());
					}
					else if (countTels > 0  && TipoTelefono.FAX.getIdLong().equals(telefonoBean.getTelefono().getCatTipoTelefonos().getCveTipoTelefono())){
						datosGeneralesForm.setCboTipoTel2(TipoTelefono.FAX.getId());
						datosGeneralesForm.setTxtLada3(telefonoBean.getTelefono().getLada());
						datosGeneralesForm.setTxtTelefono3(telefonoBean.getTelefono().getTelefono());
						datosGeneralesForm.setTxtExtension3(telefonoBean.getTelefono().getExtension());
					}
					countTels++;
				}
			}
		} catch(Exception e){
			e.printStackTrace();
			log.error("Error en al parsear los datos de la forma a los modelos: " + e.getMessage().toString());
			throw e;
		}
	}
	
	
	/**
	 * 
	 * 
	 * @param prosOper
	 * @param moral
	 * @param accesoriosList
	 * @param rol	
	 */
	public List consultarMoral(ProspectoOperaciones prosOper, Morales moral, Rol rol){
		log.info("[Iniciando] Consulta de la Persona Moral: " + moral.getRazonSocial());
		List accesoriosList = new ArrayList();
		try {
			Session session = HibernateSessionFactory.getSession();
			
			/*PROSPECTO MORAL*/
			ProspectoMoralBean prospectoMoralBean = new ProspectoMoralBean();
			Prospecto prospecto = ProspectoExtDAO.construirProspecto(prosOper, moral.getIdPersona(), TipoPersona.MORAL.getId(), null, TipoAccesorio.PROSPECTOS_MORALES.getIdLong(), rol.getIdLong(), null);
			prospecto = (Prospecto) prospectoDAO.findBy(prospecto).get(0);
			prospectoMoralBean.setAccess(prospecto);
			prospectoMoralBean.setProspectoMoral((ProspectosMorales) session.get(ProspectosMorales.class, prospecto.getId().getIdAccesorio()));
			accesoriosList.add(prospectoMoralBean);

			/*INFORMACION JURIDICA*/
			InfJuridicaBean infJuridicaBean = new InfJuridicaBean();
			prospecto = ProspectoExtDAO.construirProspecto(prosOper, moral.getIdPersona(), TipoPersona.MORAL.getId(), null, TipoAccesorio.INFORMACION_JURIDICA_MORAL.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
			prospecto = (Prospecto) prospectoDAO.findBy(prospecto).get(0);
			infJuridicaBean.setAccess(prospecto);
			infJuridicaBean.setInfJuridica((InfJuridica) session.get(InfJuridica.class, prospecto.getId().getIdAccesorio()));
			accesoriosList.add(infJuridicaBean);
			
			/*DOMICILIO*/
			DomicilioBean domicilioBean = new DomicilioBean();
			prospecto = ProspectoExtDAO.construirProspecto(prosOper, moral.getIdPersona(), TipoPersona.MORAL.getId(), null, TipoAccesorio.DOMICILIO.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
			prospecto = (Prospecto) prospectoDAO.findBy(prospecto).get(0);
			domicilioBean.setPDom(prospecto);
			domicilioBean.setDom((Domicilios) session.get(Domicilios.class, prospecto.getId().getIdAccesorio()));
			accesoriosList.add(domicilioBean);
			
			/*TELEFONOS*/
			prospecto = ProspectoExtDAO.construirProspecto(prosOper, moral.getIdPersona(), TipoPersona.MORAL.getId(), null, TipoAccesorio.TELEFONO.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
			List<Prospecto> prospectosList = (List<Prospecto>)prospectoDAO.findBy(prospecto);
			for (Prospecto prospectoTelefono : prospectosList) {
				TelefonoBean telefonoBean = new TelefonoBean();
				telefonoBean.setAccess(prospectoTelefono);
				telefonoBean.setTelefono((Telefonos) session.get(Telefonos.class, prospectoTelefono.getId().getIdAccesorio()));
				accesoriosList.add(telefonoBean);	
			}
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		log.info("Consulta de la Persona Moral [Terminado]");
		return accesoriosList;
	}
	

	/**
	 * Valida si el RFC ya existe en la BD, si es asi, recupera el objeto y regresa el id de la persona anterior
	 * 
	 * @param moral
	 * @return
	 */
	protected Morales findMoral(Morales moral, DatosGeneralesMoralesForm datosGeneralesForm) {
		
		Morales moralParam = new Morales();
		moralParam.setRfc(datosGeneralesForm.getTxtCliRfc());
		List<Morales> morales = (List<Morales>) moralesDao.findBy(moralParam);
		for (Morales mor : morales) {
			moralParam = mor;
			break;
		}
		// actualizamos campo 	
		moralParam.setRazonSocial(datosGeneralesForm.getTxtRazonSocial());	
		return moralParam;
	}
	
}