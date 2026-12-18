package finanmadrid.actions.apertura;

import hildebrando.framework.util.CalcularRFC;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.documentos.FisicaDocBean;
import finanmadrid.beans.apertura.documentos.MoralDocBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.DepositarioManejador;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.documentos.DocumentosForm;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsDeposDom;
import finanmadrid.persistencia.servicios.CatalogosService;

@SuppressWarnings("unchecked")
public class DocumentosAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(DocumentosAction.class);
	private CatalogosService catalogosService; 

	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
	throws ValidationException, FinanMadridException, Exception {
		DocumentosForm forma = (DocumentosForm) form;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de Documentos en Apertura  ...");		

		DepositarioManejador manage = new DepositarioManejador();
		String idProsOper = (String) session.getAttribute("idProsOper");
		
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",Parser.mkLong(idProsOper));
		forma.setIdProsOper(Parser.mkLong(idProsOper));
		forma.setIdPersona(vwClientesProspecto.getIdPersona());
		forma.setTipoPersona(vwClientesProspecto.getTp());
		
		if (forma.getFisDoc() == null && forma.getMorDoc() == null){
			getPersons(forma);
		}
		
		getDepos(forma);
		
		if (forma.getOp() != null) {
			if ("Rfc".equals(forma.getOp())) {
				SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yy");
				try {
					forma.setDepRfc(CalcularRFC.calcularRFC(forma.getDepNom(), forma.getDepPat(), forma.getDepMat(), sFormat.format(Parser.mkDate(forma.getDepFechaNacimiento()))));
				} catch (Exception e) {
					//manage.catalogaError(e);
				}
			}
			if ("Alta".equals(forma.getOp())) {
				for (int i = 0; forma.getFisDoc() != null && i < forma.getFisDoc().size(); i++) {
					FisicaDocBean fisDoc = (FisicaDocBean) forma.getFisDoc().get(i);
					if("1".equals(fisDoc.getRol())){
						fisDoc.setFechaIdentificacionExpiraF(forma.getFechaIdentificacionExpiraF());
					}else if("2".equals(fisDoc.getRol())){
						fisDoc.setFechaIdentificacionExpiraFaval(forma.getFechaIdentificacionExpiraFaval());
					}
					insertaDocumentosFis(fisDoc);
					insertaNumeroIdentifFisica(fisDoc,forma.getIdProsOper());
					forma.getFisDoc().set(i, fisDoc);
				}
				for (int i = 0; forma.getMorDoc() != null && i < forma.getMorDoc().size(); i++) {
					MoralDocBean morDoc = (MoralDocBean) forma.getMorDoc().get(i);
					if("1".equals(morDoc.getRol())){
						morDoc.setFechaIdentificacionExpiraM(forma.getFechaIdentificacionExpiraM());
					}else if("2".equals(morDoc.getRol())){
						morDoc.setFechaIdentificacionExpiraMaval(forma.getFechaIdentificacionExpiraMaval());
					}					
					insertaDocumentosMor(morDoc);
					insertaNumeroIdentifMoral(morDoc,forma.getIdProsOper());
					forma.getMorDoc().set(i, morDoc);
				}
				if (!forma.getDepRfc().isEmpty()) {
					manage.insertDepo(forma);
				}
			}
		} else {
			for (int i = 0; i < forma.getFisDoc().size(); i++) {
				FisicaDocBean fisDoc = (FisicaDocBean) forma.getFisDoc().get(i);
				
				if("1".equals(fisDoc.getRol())){
					fisDoc.setFechaIdentificacionExpiraF(obtenerFechaIdentifExpiradaFisico(fisDoc,forma.getIdProsOper()));
					fisDoc.setNumeroIdentificacionF(obtenerNumeroIdentificacionFisico(fisDoc,forma.getIdProsOper()));
				}else if("2".equals(fisDoc.getRol())){
					fisDoc.setFechaIdentificacionExpiraFaval(obtenerFechaIdentifExpiradaFisico(fisDoc,forma.getIdProsOper()));
					fisDoc.setNumeroIdentificacionFaval(obtenerNumeroIdentificacionFisico(fisDoc,forma.getIdProsOper()));
				}
				
				mkBeanFis(fisDoc);
				forma.getFisDoc().set(i, fisDoc);
			}
			for (int i = 0; i < forma.getMorDoc().size(); i++) {
				MoralDocBean morDoc = (MoralDocBean) forma.getMorDoc().get(i);
				
				if("1".equals(morDoc.getRol())){
					morDoc.setFechaIdentificacionExpiraM(obtenerFechaIdentifExpiradaMoral(morDoc,forma.getIdProsOper()));
					morDoc.setNumeroIdentificacionM(obtenerNumeroIdentificacionMoral(morDoc,forma.getIdProsOper()));
				}else if("2".equals(morDoc.getRol())){
					morDoc.setFechaIdentificacionExpiraM(obtenerFechaIdentifExpiradaMoral(morDoc,forma.getIdProsOper()));
					morDoc.setNumeroIdentificacionMaval(obtenerNumeroIdentificacionMoral(morDoc,forma.getIdProsOper()));
					
				}	
				
				mkBeanMor(morDoc);
				forma.getMorDoc().set(i, morDoc);
			}
		}

		forma.setOp("");
		
		for (int i = 0; forma.getFisDoc() != null && i < forma.getFisDoc().size(); i++) {
			FisicaDocBean fisDoc = (FisicaDocBean) forma.getFisDoc().get(i);
			
			if("1".equals(fisDoc.getRol())){
				fisDoc.setFechaIdentificacionExpiraF(obtenerFechaIdentifExpiradaFisico(fisDoc,forma.getIdProsOper()));
				fisDoc.setNumeroIdentificacionF(obtenerNumeroIdentificacionFisico(fisDoc,forma.getIdProsOper()));
			}else if("2".equals(fisDoc.getRol())){
				fisDoc.setFechaIdentificacionExpiraFaval(obtenerFechaIdentifExpiradaFisico(fisDoc,forma.getIdProsOper()));
				fisDoc.setNumeroIdentificacionFaval(obtenerNumeroIdentificacionFisico(fisDoc,forma.getIdProsOper()));
			}
			
			fisDoc.setIdentificacionList(catalogosService.getCatalogoComoClaveDescripcion(CatDocumentos.class, "id.idDocumento", "descripcion", Order.asc("descripcion"),true,"id.catTipoDocumentos.tipoDocumento",SiafaConstantes.TRES_LONG));
			for (ClaveDescripcion element : fisDoc.getIdentificacionList()) {
				if(new Long(343L).equals(element.getClave()) || new Long(344L).equals(element.getClave()) || new Long(345L).equals(element.getClave()) || new Long(346L).equals(element.getClave())  || new Long(347L).equals(element.getClave()) || new Long(348L).equals(element.getClave())  || new Long(1L).equals(element.getClave())  || new Long(2L).equals(element.getClave())  || new Long(3L).equals(element.getClave())  || new Long(4L).equals(element.getClave())){
					fisDoc.getIdentificacionListFormateada().add(element);
				}
			}
			fisDoc.setComprobanteList(catalogosService.getCatalogoComoClaveDescripcion(CatDocumentos.class, "id.idDocumento", "descripcion", Order.asc("descripcion"),true,"id.catTipoDocumentos.tipoDocumento",SiafaConstantes.DOS_LONG));
			for (ClaveDescripcion element : fisDoc.getComprobanteList()) {
				if(new Long(700L).equals(element.getClave()) || new Long(701L).equals(element.getClave()) || new Long(702L).equals(element.getClave()) || new Long(703L).equals(element.getClave())  || new Long(704L).equals(element.getClave()) || new Long(705L).equals(element.getClave()) ){
					fisDoc.getComprobanteListFormateada().add(element);
				}
			}
			
			fisDoc.setIngresosList(catalogosService.getCatalogoComoClaveDescripcion(CatDocumentos.class, "id.idDocumento", "descripcion", Order.asc("descripcion"),true,"id.catTipoDocumentos.tipoDocumento",SiafaConstantes.UNO_LONG));
			for (ClaveDescripcion element : fisDoc.getIngresosList()) {
				if(new Long(8L).equals(element.getClave()) || new Long(9L).equals(element.getClave()) || new Long(10L).equals(element.getClave()) || new Long(11L).equals(element.getClave()) || new Long(11L).equals(element.getClave()) ){
					fisDoc.getIngresosListFormateada().add(element);
				}
			}
			forma.getFisDoc().set(i, fisDoc);
			
			
		}
		for (int i = 0; forma.getMorDoc() != null && i < forma.getMorDoc().size(); i++) {
			MoralDocBean morDoc = (MoralDocBean) forma.getMorDoc().get(i);
			
			if("1".equals(morDoc.getRol())){
				morDoc.setFechaIdentificacionExpiraM(obtenerFechaIdentifExpiradaMoral(morDoc,forma.getIdProsOper()));
				morDoc.setNumeroIdentificacionM(obtenerNumeroIdentificacionMoral(morDoc,forma.getIdProsOper()));
			}else if("2".equals(morDoc.getRol())){
				morDoc.setFechaIdentificacionExpiraM(obtenerFechaIdentifExpiradaMoral(morDoc,forma.getIdProsOper()));
				morDoc.setNumeroIdentificacionMaval(obtenerNumeroIdentificacionMoral(morDoc,forma.getIdProsOper()));
			}	
			
			
			morDoc.setIdentificacionList(catalogosService.getCatalogoComoClaveDescripcion(CatDocumentos.class, "id.idDocumento", "descripcion", Order.asc("descripcion"),true,"id.catTipoDocumentos.tipoDocumento",SiafaConstantes.TRES_LONG));
			for (ClaveDescripcion element : morDoc.getIdentificacionList()) {
				if(new Long(12L).equals(element.getClave()) ){
					morDoc.getIdentificacionListFormateada().add(element);
				}
			}
			
			morDoc.setComprobanteList(catalogosService.getCatalogoComoClaveDescripcion(CatDocumentos.class, "id.idDocumento", "descripcion", Order.asc("descripcion"),true,"id.catTipoDocumentos.tipoDocumento",SiafaConstantes.DOS_LONG));
			for (ClaveDescripcion element : morDoc.getComprobanteList()) {
				if(new Long(13L).equals(element.getClave()) || new Long(14L).equals(element.getClave()) ){
					morDoc.getComprobanteListFormateada().add(element);
				}
			}
			
			morDoc.setIngresosList(catalogosService.getCatalogoComoClaveDescripcion(CatDocumentos.class, "id.idDocumento", "descripcion", Order.asc("descripcion"),true,"id.catTipoDocumentos.tipoDocumento",SiafaConstantes.UNO_LONG));
			for (ClaveDescripcion element : morDoc.getIngresosList()) {
				if(new Long(15L).equals(element.getClave()) ){
					morDoc.getIngresosListFormateada().add(element);
				}
			}
			
			forma.getMorDoc().set(i, morDoc);
			
			
		}
		
		CatalogosManejador cat = new CatalogosManejador();
		session.setAttribute("msgCP", "");
		if (forma.getDepCp() != null && !forma.getDepCp().equals("")) {
			List list[] = cat.mkListCp(forma.getDepCp());
			forma.setListCd(list[0]);
			forma.setListCol(list[1]);
			forma.setListEdo(list[2]);
			if (list[0].size() == 0) {
				session.setAttribute("msgCP", "0");
				forma.setDepCp("");
			} else {
				session.setAttribute("msgCP", "1");
			}
		}
		
		
		forma.setListTpCalle(cat.mkTpCalles());
		forma.setListTpTel(cat.mkTpTelefonos());

	}
	/**
	 * 
	 * @param bean
	 */
	private void getPersons(DocumentosForm bean) {
		
		List<Prospecto> prospectoList = (List<Prospecto>) siafaManejador.findByProperties
		(Prospecto.class, "id.prospectoOperaciones.idProsOper =  ? and id.catRoles.idRol in (1,2) and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S' "
				,bean.getIdProsOper());

		
		List<Prospecto> persons = prospectoList;
		ArrayList arFisDoc = new ArrayList();
		ArrayList arMorDoc = new ArrayList();
		
		for (int i = 0; i < persons.size(); i++) {
			FisicaDocBean fisDoc = null;
			MoralDocBean morDoc = null;
			Prospecto proPer = (Prospecto) persons.get(i);
			
			if (TipoPersona.FISICA.getId().equals(proPer.getId().getCatPersonas().getTipoPersona())) {
				
				fisDoc = new FisicaDocBean();
				fisDoc.setIdPersona(proPer.getId().getIdPersona().toString());
				fisDoc.setRol(proPer.getId().getCatRoles().getIdRol().toString());
				fisDoc.setIdProsOper(bean.getIdProsOper().toString());
				
				Fisicas fis;
				try {
					fis = (Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class
							, "idPersona = ? ", proPer.getId().getIdPersona());
					
					if (Str.tieneValor(fis.getNombre())) {
						fisDoc.setComNom(fis.getNombre().trim());
					}
					if (Str.tieneValor(fis.getPaterno())) {
						fisDoc.setComNom(fisDoc.getComNom() + " " + fis.getPaterno().trim());
					}
					if (Str.tieneValor(fis.getMaterno())) {
						fisDoc.setComNom(fisDoc.getComNom() + " " + fis.getMaterno().trim());
					}
					arFisDoc.add(fisDoc);

					
				} catch (FinanMadridException e) {
					e.printStackTrace();
				}

			} else {
				Morales mor;
				
				morDoc = new MoralDocBean();
				morDoc.setIdPersona(proPer.getId().getIdPersona().toString());
				morDoc.setRol(proPer.getId().getCatRoles().getIdRol().toString());
				morDoc.setIdProsOper(bean.getIdProsOper().toString());
				try {
					mor = (Morales) siafaManejador.findUniqueByProperties(Morales.class
							, "idPersona = ? ", proPer.getId().getIdPersona());
				if (mor.getRazonSocial() != null) {
						morDoc.setRazon(mor.getRazonSocial().trim());
					}
					arMorDoc.add(morDoc);
					
				} catch (FinanMadridException e) {
					e.printStackTrace();
				}


			}
		}
		bean.setFisDoc(arFisDoc);
		bean.setMorDoc(arMorDoc);
	}
	/**
	 * 
	 * @param object
	 */
	private void getDepos(ValueObject object){
		Long id = ((DocumentosForm) object).getIdProsOper();
		if(id == null)
			return;
		VwProsDeposDom depos;
		try {
			depos = (VwProsDeposDom) siafaManejador.findUniqueByProperties(VwProsDeposDom.class, "idProsOper = ? ",id);

			if(depos == null || depos.getFisicas() == null){
				return;
			}
			((DocumentosForm) object).setDepo(Decora.getFullName(depos.getFisicas()));

		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
	}
	/**
	 * 
	 * @param bean
	 * @param idProsOper
	 * @return
	 */
	private String obtenerFechaIdentifExpiradaFisico(FisicaDocBean bean, Long idProsOper){
		try {
			Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 4 and id.catRoles.idRol = "+Long.parseLong(bean.getRol())+" and statusActivo = 'S'  and id.idPersona = ?   ",idProsOper,Parser.mkLong(bean.getIdPersona()));
			Long idProsFisico = prospecto.getId().getIdAccesorio();

			if(idProsFisico!=null){
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ",idProsFisico);
				if(prospectosFisicos.getFechaIdentificacionExpirada()!=null){
					return Parser.shDate(prospectosFisicos.getFechaIdentificacionExpirada());
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	/**
	 * 
	 * @param bean
	 * @param idProsOper
	 * @return
	 */
	private String obtenerNumeroIdentificacionFisico(FisicaDocBean bean, Long idProsOper){
		try {
			
			
			
			Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 4 and id.catRoles.idRol = "+Long.parseLong(bean.getRol())+" and statusActivo = 'S' and id.idPersona = ? ",idProsOper,Parser.mkLong(bean.getIdPersona()));
			Long idProsFisico = prospecto.getId().getIdAccesorio();
			if(idProsFisico!=null){
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ",idProsFisico);
				return prospectosFisicos.getNumeroIdentificacion();
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	/**
	 * 
	 * @param bean
	 * @param idProsOper
	 * @return
	 */
	private String obtenerNumeroIdentificacionMoral(MoralDocBean bean, Long idProsOper){
		try {
			Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 9 and id.catRoles.idRol = "+Long.parseLong(bean.getRol())+" and statusActivo = 'S'  ",idProsOper);
			Long idProsMoral= prospecto.getId().getIdAccesorio();
			if(idProsMoral!=null){
				ProspectosMorales prospectosMorales = (ProspectosMorales) siafaManejador.findUniqueByProperties(ProspectosMorales.class, "idProsMoral = ? ",idProsMoral);
				return prospectosMorales.getNumeroIdentificacion();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	/**
	 * 
	 * @param bean
	 * @param idProsOper
	 * @return
	 */
	private String obtenerFechaIdentifExpiradaMoral(MoralDocBean bean, Long idProsOper){
		try {
			Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 9 and id.catRoles.idRol = "+Long.parseLong(bean.getRol())+" and statusActivo = 'S'  ",idProsOper);
			Long idProsMoral = prospecto.getId().getIdAccesorio();

			if(idProsMoral!=null){
				ProspectosMorales prospectosMorales = (ProspectosMorales) siafaManejador.findUniqueByProperties(ProspectosMorales.class, "idProsMoral = ? ",idProsMoral);
				if(prospectosMorales.getFechaIdentificacionExpirada()!=null){
					return Parser.shDate(prospectosMorales.getFechaIdentificacionExpirada());
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	/**
	 * 
	 * @param bean
	 */
	public void mkBeanFis(FisicaDocBean bean) {
		
		List<Prospecto> prospectoList = (List<Prospecto>) siafaManejador.findByProperties
		(Prospecto.class, "id.prospectoOperaciones.idProsOper =  ? and id.catRoles.idRol = ? and id.catPersonas.tipoPersona = ? and id.idPersona = ? and id.catAccesorios.tipoAccesorio in (10) and statusActivo = 'S' "
				,Parser.mkLong(bean.getIdProsOper()),Parser.mkLong(bean.getRol()),TipoPersona.FISICA.getId(),Parser.mkLong(bean.getIdPersona()));

		Prospecto pros = null; 
		CatDocumentos doc = null;
		
		List<Prospecto> catDoc = prospectoList;//prosDAO.findByPropertyTipPer(prosDAO.mkProsNull(acPros));
		for (int i = 0; catDoc != null && i < catDoc.size(); i++) {
			pros = (Prospecto) catDoc.get(i);
			try {
				doc = (CatDocumentos) siafaManejador.findUniqueByProperties(CatDocumentos.class, "id.idDocumento = ? ",pros.getId().getIdAccesorio());
			
				if (doc != null) {
					if (doc.getId().getCatTipoDocumentos().getTipoDocumento().intValue() == 1)// ingreso
					{
						bean.setChkComIngresos(SiafaConstantes.ACTIVO);
						bean.setCboIngreso(doc.getId().getIdDocumento().toString());
						continue;
					}
					if (doc.getId().getCatTipoDocumentos().getTipoDocumento().intValue() == 2)// domicilio
					{
						bean.setChkComDomicilio(SiafaConstantes.ACTIVO);
						bean.setCboDomicilio(doc.getId().getIdDocumento().toString());
						continue;
					}
					if (doc.getId().getCatTipoDocumentos().getTipoDocumento().intValue() == 3)// identificacion
					{
						bean.setChkIdeOficial(SiafaConstantes.ACTIVO);
						bean.setCboIdOficial(doc.getId().getIdDocumento().toString());
						continue;
					}
					if (doc.getId().getCatTipoDocumentos().getTipoDocumento().intValue() == 4)// buro
					{
						bean.setChkAutBuro(SiafaConstantes.ACTIVO);
						continue;
					}
					if (doc.getId().getCatTipoDocumentos().getTipoDocumento().intValue() == 5)// otro
					{
						bean.setChkOtro(SiafaConstantes.ACTIVO);
						bean.setTxtConceptoOtro(doc.getDescripcion());
						continue;
					}
				}
			
			
			} catch (FinanMadridException e) {
				e.printStackTrace();
			}
	
		}
	}
	/**
	 * 
	 * @param bean
	 */
	public void mkBeanMor(MoralDocBean bean) {
		
		List<Prospecto> prospectoList = (List<Prospecto>) siafaManejador.findByProperties
		(Prospecto.class, "id.prospectoOperaciones.idProsOper =  ? and id.catRoles.idRol = ? and id.catPersonas.tipoPersona = ? and id.idPersona = ? and id.catAccesorios.tipoAccesorio in (10) and statusActivo = 'S' "
				,Parser.mkLong(bean.getIdProsOper()),Parser.mkLong(bean.getRol()),TipoPersona.MORAL.getId(),Parser.mkLong(bean.getIdPersona()));

		Prospecto pros = null; 
		CatDocumentos doc = null;

		List<Prospecto> catDoc = prospectoList;

		for (int i = 0; catDoc != null && i < catDoc.size(); i++) {
			pros = (Prospecto) catDoc.get(i);
			try {
				doc = (CatDocumentos) siafaManejador.findUniqueByProperties(CatDocumentos.class, "id.idDocumento = ? ",pros.getId().getIdAccesorio());
				
				if (doc != null) {
					// ingreso		
					if (doc.getId().getCatTipoDocumentos().getTipoDocumento().intValue() == 1) {
						bean.setChkMIngreso(SiafaConstantes.ACTIVO);
						bean.setCboMIngreso(doc.getId().getIdDocumento().toString());
					}
					// domicilio
					else if (doc.getId().getCatTipoDocumentos().getTipoDocumento().intValue() == 2) {
						bean.setChkMDomicilio(SiafaConstantes.ACTIVO);
						bean.setCboMDomicilio(doc.getId().getIdDocumento().toString());
					}
					// identificacion
					else if (doc.getId().getCatTipoDocumentos().getTipoDocumento().intValue() == 3) {
						bean.setChkMIdentifica(SiafaConstantes.ACTIVO);
						bean.setCboMIdOficial(doc.getId().getIdDocumento().toString());
					}
					// buro
					else if (doc.getId().getCatTipoDocumentos().getTipoDocumento().intValue() == 4) {
						bean.setChkMBuro(SiafaConstantes.ACTIVO);
					}
					// otro
					else if (doc.getId().getCatTipoDocumentos().getTipoDocumento().intValue() == 5) {
						bean.setChkMOtro(SiafaConstantes.ACTIVO);
						bean.setTxtMConceptoOtro(doc.getDescripcion());
					}
				}
			} catch (FinanMadridException e) {
				e.printStackTrace();
			}
			


		}
	}
	
	
	/**
	 * 
	 * @param bean
	 */
	public void insertaDocumentosFis(FisicaDocBean bean) {
		try {
			List<Prospecto> prospectoList = (List<Prospecto>) siafaManejador.findByProperties
			(Prospecto.class, "id.prospectoOperaciones.idProsOper =  ? and id.catRoles.idRol = ? and id.catPersonas.tipoPersona = ? and id.idPersona = ? and id.catAccesorios.tipoAccesorio in (10) and statusActivo = 'S' "
					,Parser.mkLong(bean.getIdProsOper()),Parser.mkLong(bean.getRol()),TipoPersona.FISICA.getId(),Parser.mkLong(bean.getIdPersona()));

			for (Prospecto prospecto : prospectoList) {
				siafaManejador.eliminar(prospecto);
			}
			
			if(Str.tieneValor(bean.getChkAutBuro())){
				Prospecto prospecto = new Prospecto();
				prospecto.setId(new ProspectoId());
				prospecto.getId().setCatAccesorios(new CatAccesorios(10L));
				prospecto.getId().setCatPersonas(new CatPersonas(TipoPersona.FISICA.getId()));
				prospecto.getId().setCatRoles(new CatRoles(Parser.mkLong(bean.getRol())));
				prospecto.getId().setIdAccesorio(16L);
				prospecto.getId().setIdPersona(Parser.mkLong(bean.getIdPersona()));
				prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones(Parser.mkLong(bean.getIdProsOper())));
				prospecto.setStatusActivo("S");
				siafaManejador.guardar(prospecto);
			}
			if(Str.tieneValor(bean.getChkComDomicilio())){
				Prospecto prospecto = new Prospecto();
				prospecto.setId(new ProspectoId());
				prospecto.getId().setCatAccesorios(new CatAccesorios(10L));
				prospecto.getId().setCatPersonas(new CatPersonas(TipoPersona.FISICA.getId()));
				prospecto.getId().setCatRoles(new CatRoles(Parser.mkLong(bean.getRol())));
				prospecto.getId().setIdAccesorio(Parser.mkLong(bean.getCboDomicilio()));
				prospecto.getId().setIdPersona(Parser.mkLong(bean.getIdPersona()));
				prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones(Parser.mkLong(bean.getIdProsOper())));
				prospecto.setStatusActivo("S");
				siafaManejador.guardar(prospecto);
			}
			if(Str.tieneValor(bean.getChkComIngresos())){
				Prospecto prospecto = new Prospecto();
				prospecto.setId(new ProspectoId());
				prospecto.getId().setCatAccesorios(new CatAccesorios(10L));
				prospecto.getId().setCatPersonas(new CatPersonas(TipoPersona.FISICA.getId()));
				prospecto.getId().setCatRoles(new CatRoles(Parser.mkLong(bean.getRol())));
				prospecto.getId().setIdAccesorio(Parser.mkLong(bean.getCboIngreso()));
				prospecto.getId().setIdPersona(Parser.mkLong(bean.getIdPersona()));
				prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones(Parser.mkLong(bean.getIdProsOper())));
				prospecto.setStatusActivo("S");
				siafaManejador.guardar(prospecto);
			}
			if(Str.tieneValor(bean.getChkIdeOficial())){
				Prospecto prospecto = new Prospecto();
				prospecto.setId(new ProspectoId());
				prospecto.getId().setCatAccesorios(new CatAccesorios(10L));
				prospecto.getId().setCatPersonas(new CatPersonas(TipoPersona.FISICA.getId()));
				prospecto.getId().setCatRoles(new CatRoles(Parser.mkLong(bean.getRol())));
				prospecto.getId().setIdAccesorio(Parser.mkLong(bean.getCboIdOficial()));
				prospecto.getId().setIdPersona(Parser.mkLong(bean.getIdPersona()));
				prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones(Parser.mkLong(bean.getIdProsOper())));
				prospecto.setStatusActivo("S");
				siafaManejador.guardar(prospecto);
			}
//			if(Str.tieneValor(bean.getChkOtro())){
//				Prospecto prospecto = new Prospecto();
//				prospecto.setId(new ProspectoId());
//				prospecto.getId().setCatAccesorios(new CatAccesorios(10L));
//				prospecto.getId().setCatPersonas(new CatPersonas(TipoPersona.FISICA.getId()));
//				prospecto.getId().setCatRoles(new CatRoles(Parser.mkLong(bean.getRol())));
//				prospecto.getId().setIdAccesorio(Parser.mkLong(bean.getChkOtro()));
//				prospecto.getId().setIdPersona(Parser.mkLong(bean.getIdPersona()));
//				prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones(Parser.mkLong(bean.getIdProsOper())));
//				prospecto.setStatusActivo("S");
//				siafaManejador.guardar(prospecto);
//			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * 
	 * @param bean
	 */
	public void insertaDocumentosMor(MoralDocBean bean) {
		try {
			List<Prospecto> prospectoList = (List<Prospecto>) siafaManejador.findByProperties
			(Prospecto.class, "id.prospectoOperaciones.idProsOper =  ? and id.catRoles.idRol = ? and id.catPersonas.tipoPersona = ? and id.idPersona = ? and id.catAccesorios.tipoAccesorio in (10) and statusActivo = 'S' "
					,Parser.mkLong(bean.getIdProsOper()),Parser.mkLong(bean.getRol()),TipoPersona.MORAL.getId(),Parser.mkLong(bean.getIdPersona()));

			for (Prospecto prospecto : prospectoList) {
				siafaManejador.eliminar(prospecto);
			}

			if(Str.tieneValor(bean.getChkMBuro())){
				Prospecto prospecto = new Prospecto();
				prospecto.setId(new ProspectoId());
				prospecto.getId().setCatAccesorios(new CatAccesorios(10L));
				prospecto.getId().setCatPersonas(new CatPersonas(TipoPersona.MORAL.getId()));
				prospecto.getId().setCatRoles(new CatRoles(Parser.mkLong(bean.getRol())));
				prospecto.getId().setIdAccesorio(16L);
				prospecto.getId().setIdPersona(Parser.mkLong(bean.getIdPersona()));
				prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones(Parser.mkLong(bean.getIdProsOper())));
				prospecto.setStatusActivo("S");
				siafaManejador.guardar(prospecto);
			}
			if(Str.tieneValor(bean.getChkMDomicilio())){
				Prospecto prospecto = new Prospecto();
				prospecto.setId(new ProspectoId());
				prospecto.getId().setCatAccesorios(new CatAccesorios(10L));
				prospecto.getId().setCatPersonas(new CatPersonas(TipoPersona.MORAL.getId()));
				prospecto.getId().setCatRoles(new CatRoles(Parser.mkLong(bean.getRol())));
				prospecto.getId().setIdAccesorio(Parser.mkLong(bean.getCboMDomicilio()));
				prospecto.getId().setIdPersona(Parser.mkLong(bean.getIdPersona()));
				prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones(Parser.mkLong(bean.getIdProsOper())));
				prospecto.setStatusActivo("S");
				siafaManejador.guardar(prospecto);
			}
			if(Str.tieneValor(bean.getChkMIngreso())){
				Prospecto prospecto = new Prospecto();
				prospecto.setId(new ProspectoId());
				prospecto.getId().setCatAccesorios(new CatAccesorios(10L));
				prospecto.getId().setCatPersonas(new CatPersonas(TipoPersona.MORAL.getId()));
				prospecto.getId().setCatRoles(new CatRoles(Parser.mkLong(bean.getRol())));
				prospecto.getId().setIdAccesorio(Parser.mkLong(bean.getCboMIngreso()));
				prospecto.getId().setIdPersona(Parser.mkLong(bean.getIdPersona()));
				prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones(Parser.mkLong(bean.getIdProsOper())));
				prospecto.setStatusActivo("S");
				siafaManejador.guardar(prospecto);
			}
			if(Str.tieneValor(bean.getChkMIdentifica())){
				Prospecto prospecto = new Prospecto();
				prospecto.setId(new ProspectoId());
				prospecto.getId().setCatAccesorios(new CatAccesorios(10L));
				prospecto.getId().setCatPersonas(new CatPersonas(TipoPersona.MORAL.getId()));
				prospecto.getId().setCatRoles(new CatRoles(Parser.mkLong(bean.getRol())));
				prospecto.getId().setIdAccesorio(Parser.mkLong(bean.getCboMIdOficial()));
				prospecto.getId().setIdPersona(Parser.mkLong(bean.getIdPersona()));
				prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones(Parser.mkLong(bean.getIdProsOper())));
				prospecto.setStatusActivo("S");
				siafaManejador.guardar(prospecto);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * 
	 * @param bean
	 * @param idProsOper
	 */
	private void insertaNumeroIdentifFisica(FisicaDocBean bean, Long idProsOper) {
		try {
			Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 4 and id.catRoles.idRol = "+Long.parseLong(bean.getRol())+" and statusActivo = 'S'  and id.idPersona = ?   ",idProsOper,Parser.mkLong(bean.getIdPersona()));
			Long idProsFisico = prospecto.getId().getIdAccesorio();

			if(idProsFisico!=null){
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ",idProsFisico);
				if("1".equals(bean.getRol())){
					prospectosFisicos.setNumeroIdentificacion(bean.getNumeroIdentificacionF());
					prospectosFisicos.setFechaIdentificacionExpirada(Parser.mkDate(bean.getFechaIdentificacionExpiraF()));
				}
				if("2".equals(bean.getRol())){
					prospectosFisicos.setNumeroIdentificacion(bean.getNumeroIdentificacionFaval());
					prospectosFisicos.setFechaIdentificacionExpirada(Parser.mkDate(bean.getFechaIdentificacionExpiraFaval()));
				}
				siafaManejador.guardar(prospectosFisicos);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} 
	}
	/**
	 * 
	 * @param bean
	 * @param idProsOper
	 */
	private void insertaNumeroIdentifMoral(MoralDocBean bean, Long idProsOper) {
		try {
			Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 9 and id.catRoles.idRol = "+Long.parseLong(bean.getRol())+" and statusActivo = 'S'   and id.idPersona = ?    ",idProsOper,Parser.mkLong(bean.getIdPersona()));

			Long idProsMoral = prospecto.getId().getIdAccesorio();
			if(idProsMoral != null){
				ProspectosMorales prospectosMorales = (ProspectosMorales) siafaManejador.findUniqueByProperties(ProspectosMorales.class, "idProsMoral = ? ",idProsMoral);
				
				if("1".equals(bean.getRol())){
					prospectosMorales.setNumeroIdentificacion(bean.getNumeroIdentificacionM());
					prospectosMorales.setFechaIdentificacionExpirada(Parser.mkDate(bean.getFechaIdentificacionExpiraM()));
				}
				if("2".equals(bean.getRol())){
					prospectosMorales.setNumeroIdentificacion(bean.getNumeroIdentificacionMaval());
					prospectosMorales.setFechaIdentificacionExpirada(Parser.mkDate(bean.getFechaIdentificacionExpiraMaval()));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		DocumentosForm forma = (DocumentosForm) baseForm;

		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(new Long(forma.getIdProsOper()), new Long(forma.getIdPersona()), "documentos", request.getContextPath(), (String) session
				.getAttribute("TipoPersona")));
		session.setAttribute("subMenu", menuManejador.subMenuOperacion(new Long(forma.getIdProsOper()), request.getContextPath(), "documentos"));
		session.setAttribute("fNow", Parser.shDate(new Date()));

	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {

	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

}