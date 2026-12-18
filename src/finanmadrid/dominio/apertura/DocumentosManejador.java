package finanmadrid.dominio.apertura;

import java.util.ArrayList;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.apertura.documentos.FisicaDocBean;
import finanmadrid.beans.apertura.documentos.MoralDocBean;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.forms.apertura.documentos.DocumentosForm;
import finanmadrid.persistencia.DAO.FisicasDAO;
import finanmadrid.persistencia.DAO.MoralesDAO;
import finanmadrid.persistencia.DAO.ProspectosFisicosDAO;
import finanmadrid.persistencia.DAO.ProspectosMoralesDAO;
import finanmadrid.persistencia.ext.dao.CatDocumentosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.CatDocumentosId;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatTipoDocumentos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;

@SuppressWarnings("unchecked")
public class DocumentosManejador extends Manejador {
	private transient ProspectoExtDAO prosDAO = new ProspectoExtDAO();
	private transient CatDocumentosExtDAO docDAO = new CatDocumentosExtDAO();
	private transient FisicasDAO fisDAO = new FisicasDAO();
	private transient MoralesDAO morDAO = new MoralesDAO();
	private transient ProspectosFisicosDAO profi = new ProspectosFisicosDAO();
	private transient ProspectosMoralesDAO promo = new ProspectosMoralesDAO();
	private transient ProspectoExtDAO pro = new ProspectoExtDAO();
	
	private Prospecto pros = null;
	private CatDocumentos doc = null;

	public void getPersons(DocumentosForm bean) {

		List persons = prosDAO.findByPerDoc(new Long(bean.getIdProsOper()));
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
				Fisicas fis = fisDAO.findById(proPer.getId().getIdPersona());				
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
			} else {
				morDoc = new MoralDocBean();
				morDoc.setIdPersona(proPer.getId().getIdPersona().toString());
				morDoc.setRol(proPer.getId().getCatRoles().getIdRol().toString());
				morDoc.setIdProsOper(bean.getIdProsOper().toString());
				Morales mor = morDAO.findById(proPer.getId().getIdPersona());
				if (mor.getRazonSocial() != null) {
					morDoc.setRazon(mor.getRazonSocial().trim());
				}
				arMorDoc.add(morDoc);
			}
		}
		bean.setFisDoc(arFisDoc);
		bean.setMorDoc(arMorDoc);
	}

	
	private String[] getProspectoArray(String idProsOper, String idRol, TipoPersona tipoPersona, String idPersona, String status){
		
		String acPros[] = new String[7];
		acPros[0] = idProsOper; // idProsOper
		acPros[1] = TipoAccesorio.DOCUMENTOS.getId(); 
		acPros[2] = idRol; 
		acPros[3] = tipoPersona.getId().toString(); 
		acPros[4] = idPersona; 
		acPros[5] = null; // idAccesorio
		acPros[6] = status; 
		
		return acPros; 
	}
	
	public void mkBeanMor(MoralDocBean bean) {
		
		String acPros[] = getProspectoArray(bean.getIdProsOper(), bean.getRol(), TipoPersona.MORAL, bean.getIdPersona().toString(),null);		
		
		List catDoc = prosDAO.findByPropertyTipPer(prosDAO.mkProsNull(acPros));

		for (int i = 0; catDoc != null && i < catDoc.size(); i++) {
			pros = (Prospecto) catDoc.get(i);
			doc = new CatDocumentos();
			doc.setId(new CatDocumentosId());
			doc.getId().setIdDocumento(pros.getId().getIdAccesorio());
			doc = docDAO.findByIdDoc(doc);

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
		}
	}

	public void mkBeanFis(FisicaDocBean bean) {
		
		String acPros[] = getProspectoArray(bean.getIdProsOper(), bean.getRol(), TipoPersona.FISICA, bean.getIdPersona().toString(),null);		
		
		List catDoc = prosDAO.findByPropertyTipPer(prosDAO.mkProsNull(acPros));
		for (int i = 0; catDoc != null && i < catDoc.size(); i++) {
			pros = (Prospecto) catDoc.get(i);
			doc = new CatDocumentos();
			doc.setId(new CatDocumentosId());
			doc.getId().setIdDocumento(pros.getId().getIdAccesorio());
			doc = docDAO.findByIdDoc(doc);
			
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
		}
	}

	public void insertaDocumentosMor(MoralDocBean bean) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			
			String acPros[] = getProspectoArray(bean.getIdProsOper(), bean.getRol(), TipoPersona.MORAL, bean.getIdPersona().toString(),SiafaConstantes.ACTIVO);		
			List catDoc = prosDAO.findByPropertyTipPer(prosDAO.mkProsNull(acPros));

			// borrrar los documentos encontrados.
			for (int i = 0; catDoc != null && i < catDoc.size(); i++) { 
				prosDAO.delete((Prospecto) catDoc.get(i),session);
			}
			
			// Sin documentacion.
			if (Str.tieneValor(bean.getChkMBuro())) {
				acPros[5] = "16"; // Documento autorizacion buro
				prosDAO.save(prosDAO.mkProsNull(acPros));
			}
			if (Str.tieneValor(bean.getChkMDomicilio())) {
				acPros[5] = bean.getCboMDomicilio();
				prosDAO.attachDirty(prosDAO.mkProsNull(acPros));
			}
			if (Str.tieneValor(bean.getChkMIngreso())) {
				acPros[5] = bean.getCboMIngreso();
				prosDAO.attachDirty(prosDAO.mkProsNull(acPros));
			}
			if (Str.tieneValor(bean.getChkMIdentifica())) {
				acPros[5] = bean.getCboMIdOficial();
				prosDAO.attachDirty(prosDAO.mkProsNull(acPros));
			}
			if (Str.tieneValor(bean.getChkMOtro())) {
				mkDocDirty(bean.getTxtMConceptoOtro(), new Long(2));
				acPros[5] = doc.getId().getIdDocumento().toString();
				prosDAO.attachDirty(prosDAO.mkProsNull(acPros));
			}
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
		} finally {
			session.close();
		}
	}
	
	
	public void insertaNumeroIdentifMoral(MoralDocBean bean, Long idProsOper) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			Long idProsMoral = pro.obtenerIdAccesorio(idProsOper, 9L, Long.parseLong(bean.getRol())).longValue();
			if(idProsMoral != null){
				ProspectosMorales prospectosMorales= promo.findById(idProsMoral);

				if("1".equals(bean.getRol())){
					prospectosMorales.setNumeroIdentificacion(bean.getNumeroIdentificacionM());
					prospectosMorales.setFechaIdentificacionExpirada(Parser.mkDate(bean.getFechaIdentificacionExpiraM()));
				}
				if("2".equals(bean.getRol())){
					prospectosMorales.setNumeroIdentificacion(bean.getNumeroIdentificacionMaval());
					prospectosMorales.setFechaIdentificacionExpirada(Parser.mkDate(bean.getFechaIdentificacionExpiraMaval()));
				}
				
				promo.save(prospectosMorales);
				tx.commit();
			}
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
		} finally {
			session.close();
		}
	}
	
	public void insertaNumeroIdentifFisica(FisicaDocBean bean, Long idProsOper) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			Long idProsFisico = pro.obtenerIdAccesorio(idProsOper, 4L, Long.parseLong(bean.getRol())).longValue();
			if(idProsFisico!=null){
				ProspectosFisicos prospectosFisicos= profi.findById(idProsFisico);
				if("1".equals(bean.getRol())){
					prospectosFisicos.setNumeroIdentificacion(bean.getNumeroIdentificacionF());
					prospectosFisicos.setFechaIdentificacionExpirada(Parser.mkDate(bean.getFechaIdentificacionExpiraF()));
				}
				if("2".equals(bean.getRol())){
					prospectosFisicos.setNumeroIdentificacion(bean.getNumeroIdentificacionFaval());
					prospectosFisicos.setFechaIdentificacionExpirada(Parser.mkDate(bean.getFechaIdentificacionExpiraFaval()));
				}
				
				profi.save(prospectosFisicos);
				tx.commit();
			}
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
		} finally {
			session.close();
		}
	}

	
	public String obtenerNumeroIdentificacionFisico(FisicaDocBean bean, Long idProsOper){
		try {
			Long idProsFisico = pro.obtenerIdAccesorio(idProsOper, 4L, Long.parseLong(bean.getRol())).longValue();
			if(idProsFisico!=null){
				ProspectosFisicos prospectosFisicos= profi.findById(idProsFisico);
				return prospectosFisicos.getNumeroIdentificacion();
			}
		
		} catch (Exception e) {
			catalogaError(e);
		}
		return "";
	}
	
	public String obtenerFechaIdentifExpiradaFisico(FisicaDocBean bean, Long idProsOper){
		try {
			Long idProsFisico = pro.obtenerIdAccesorio(idProsOper, 4L, Long.parseLong(bean.getRol())).longValue();

			if(idProsFisico!=null){
				ProspectosFisicos prospectosFisicos= profi.findById(idProsFisico);
				if(prospectosFisicos.getFechaIdentificacionExpirada()!=null){
					return Parser.shDate(prospectosFisicos.getFechaIdentificacionExpirada());
				}
			}
			
		} catch (Exception e) {
			catalogaError(e);
		}
		return "";
	}
	
	
	public String obtenerNumeroIdentificacionMoral(MoralDocBean bean, Long idProsOper){
		try {
			Long idProsMoral= pro.obtenerIdAccesorio(idProsOper, 9L, Long.parseLong(bean.getRol())).longValue();
			if(idProsMoral!=null){
				ProspectosMorales prospectosMorales= promo.findById(idProsMoral);
				return prospectosMorales.getNumeroIdentificacion();
			}
			
		} catch (Exception e) {
			catalogaError(e);
		}
		return "";
	}
	
	public String obtenerFechaIdentifExpiradaMoral(MoralDocBean bean, Long idProsOper){
		try {
			Long idProsMoral = pro.obtenerIdAccesorio(idProsOper, 9L, Long.parseLong(bean.getRol())).longValue();

			if(idProsMoral!=null){
				ProspectosMorales prospectosMorales= promo.findById(idProsMoral);
				if(prospectosMorales.getFechaIdentificacionExpirada()!=null){
					return Parser.shDate(prospectosMorales.getFechaIdentificacionExpirada());
				}
			}
			
		} catch (Exception e) {
			catalogaError(e);
		}
		return "";
	}
	
	public void insertaDocumentosFis(FisicaDocBean bean) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			
			String acPros[] = getProspectoArray(bean.getIdProsOper(), bean.getRol(), TipoPersona.FISICA, bean.getIdPersona().toString(),SiafaConstantes.ACTIVO);	
			List<Prospecto> catDoc = prosDAO.findByPropertyTipPer(prosDAO.mkProsNull(acPros));

			// borrrar los documentos encontrados.
			for (Prospecto prospecto : catDoc) {
				prosDAO.delete(prospecto,session);
				
			}
			
			// Sin documentacion.
			if (Str.tieneValor(bean.getChkAutBuro())) {
				acPros[5] = "16"; // Documento autorizacion buro
				prosDAO.save(prosDAO.mkProsNull(acPros));
			}
			if (Str.tieneValor(bean.getChkComDomicilio())) {
				acPros[5] = bean.getCboDomicilio();
				prosDAO.attachDirty(prosDAO.mkProsNull(acPros));
			}
			if (Str.tieneValor(bean.getChkComIngresos())) {
				acPros[5] = bean.getCboIngreso();
				prosDAO.attachDirty(prosDAO.mkProsNull(acPros));
			}
			if (Str.tieneValor(bean.getChkIdeOficial())) {
				acPros[5] = bean.getCboIdOficial();
				prosDAO.attachDirty(prosDAO.mkProsNull(acPros));
			}
			if (Str.tieneValor(bean.getChkOtro())) {
				mkDocDirty(bean.getTxtConceptoOtro(), new Long(1));
				acPros[5] = doc.getId().getIdDocumento().toString();
				prosDAO.attachDirty(prosDAO.mkProsNull(acPros));
			}
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
		} finally {
			session.close();
		}
	}

	private void mkDocDirty(String desc, Long tpPer) {
		doc = new CatDocumentos();
		doc.setId(new CatDocumentosId());
		doc.getId().setCatTipoDocumentos(new CatTipoDocumentos(new Long(5)));
		doc.getId().setCatPersonas(new CatPersonas(tpPer));
		doc.setDescripcion(desc);
		List<CatDocumentos> catDocs = docDAO.findTpDcDesc(doc);
		if (catDocs == null || catDocs.size() == 0) {
			doc.getId().setIdDocumento(docDAO.maxId());
			docDAO.attachDirty(doc); // nuevo tipo de documento otro
		} else {
			for (int i = 0; i < catDocs.size(); i++) {
				doc = (CatDocumentos) catDocs.get(i); // documento encontrado
			}
		}
	}
	
	public Long obtenerIdRolPersona(String idPersona, String idProsOper, String tipoAccesorio ){
		return pro.obtenerIdRol(Long.parseLong(idProsOper), Long.parseLong(idPersona), Long.parseLong(tipoAccesorio)).longValue();
	}
	
	
	
	
	
	
	
}