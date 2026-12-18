package finanmadrid.dominio.apertura;

import java.util.ArrayList;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.solicitud.DepositarioBean;
import finanmadrid.beans.solicitud.DomicilioBean;
import finanmadrid.beans.solicitud.PersonaBean;
import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.beans.solicitud.fisica.FisicaBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.apertura.documentos.DocumentosForm;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.FisicasExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.TelefonosExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsDeposDomExtDAO;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwProsDeposDom;

@SuppressWarnings("unchecked")
public class DepositarioManejador extends Manejador
{
	private transient ProspectoExtDAO prosDAO = new ProspectoExtDAO();
	private transient FisicasExtDAO fisDAO = new FisicasExtDAO();
	private transient DomiciliosExtDAO domDAO = new DomiciliosExtDAO();
	private transient TelefonosExtDAO telDAO = new TelefonosExtDAO();
	private transient VwProsDeposDomExtDAO deposDAO = new VwProsDeposDomExtDAO();
	
	private void mkBean(DocumentosForm bean, DepositarioBean depos)
	{
		depos.setDepositario(new PersonaBean());
		depos.getDepositario().setFisiBean(new FisicaBean());
		depos.getDepositario().setDomicilios(new ArrayList<DomicilioBean>());
		depos.getDepositario().setTelefonos(new ArrayList<TelefonoBean>());
		List<Fisicas> frs = fisDAO.findByRfc(bean.getDepRfc());
		for(Fisicas fr : frs)
		{
			depos.getDepositario().getFisiBean().setFisica(fr);
		}
		if(depos.getDepositario().getFisiBean().getFisica() == null)
		{
			depos.getDepositario().getFisiBean().setFisica(new Fisicas());
			depos.getDepositario().getFisiBean().getFisica().setIdPersona(fisDAO.maxId());
			depos.getDepositario().getFisiBean().getFisica().setPaterno(bean.getDepPat());
			depos.getDepositario().getFisiBean().getFisica().setMaterno(bean.getDepMat());
			depos.getDepositario().getFisiBean().getFisica().setNombre(bean.getDepNom());
			depos.getDepositario().getFisiBean().getFisica().setRfc(bean.getDepRfc());
			depos.getDepositario().getFisiBean().getFisica().setFechaNacimiento(Parser.mkDate(bean.getDepFechaNacimiento()));
		}
		DomicilioBean dom = new DomicilioBean();
		dom.setDom(new Domicilios());
		dom.getDom().setIdDomicilio(domDAO.maxId());
		dom.getDom().setNumeroExt(bean.getDepNoExt());
		dom.getDom().setNumeroInt(bean.getDepNoInt());
		dom.getDom().setCp(bean.getDepCp());
		dom.getDom().setCatEstados(new CatEstados());
		dom.getDom().getCatEstados().setCveEstado(new Long(bean.getCboDepEdo()));
		dom.getDom().setCatCiudades(new CatCiudades());
		dom.getDom().getCatCiudades().setCveCiudad(new Long(bean.getCboDepCd()));
		dom.getDom().setColonia(bean.getCboDepCol());
		dom.getDom().setCatTiposCalle(new CatTiposCalle());
		dom.getDom().getCatTiposCalle().setCveTipoCalle(new Long(bean.getCboDepTpCalle()));
		dom.getDom().setCalle(bean.getDepCalle());
		depos.getDepositario().getDomicilios().add(dom);
		
		TelefonoBean tel = new TelefonoBean();
		tel.setTelefono(new Telefonos());
		tel.getTelefono().setIdTelefono(telDAO.maxId());
		tel.getTelefono().setCatTipoTelefonos(new CatTipoTelefonos());
		tel.getTelefono().getCatTipoTelefonos().setCveTipoTelefono(new Long(bean.getCboDepTpTel()));
		tel.getTelefono().setLada(bean.getDepLada());
		tel.getTelefono().setTelefono(bean.getDepTel());
		depos.getDepositario().getTelefonos().add(tel);		
	}
	
	private void fillDB(DepositarioBean depos, DocumentosForm bean)
	{
		String acPros[] = new String[7];
		acPros[0] = bean.getIdProsOper().toString(); //idProsOper
		acPros[1] = "21"; //tipoAccesorio
		acPros[2] = "1"; //rol.titular		 
		acPros[3] = "1"; //tipoPersona		 
		acPros[4] = bean.getIdPersona().toString(); //idPersona		 
		acPros[5] = depos.getDepositario().getFisiBean().getFisica().getIdPersona().toString(); //idAccesorio		 
		acPros[6] = "S"; //estatus
		depos.setAccess(prosDAO.mkProsNull(acPros));
		
		if(!depos.getDepositario().getDomicilios().isEmpty())
		{
			acPros[1] = "1"; //tipoAccesorio
			acPros[2] = "3"; //rol.titular		 
			acPros[4] = depos.getDepositario().getFisiBean().getFisica().getIdPersona().toString(); //idPersona		 
			acPros[5] = ((DomicilioBean)depos.getDepositario().getDomicilios().get(0)).getDom().getIdDomicilio().toString(); //idAccesorio		 
			((DomicilioBean)depos.getDepositario().getDomicilios().get(0)).setPDom(prosDAO.mkProsNull(acPros));
		}
		if(!depos.getDepositario().getTelefonos().isEmpty())
		{
			acPros[1] = "2"; //tipoAccesorio
			acPros[2] = "3"; //rol.titular		 
			acPros[4] = depos.getDepositario().getFisiBean().getFisica().getIdPersona().toString(); //idPersona		 
			acPros[5] = ((TelefonoBean)depos.getDepositario().getTelefonos().get(0)).getTelefono().getIdTelefono().toString(); //idAccesorio
			((TelefonoBean)depos.getDepositario().getTelefonos().get(0)).setAccess(prosDAO.mkProsNull(acPros));
		}
	}
	
	public void insertDepo(ValueObject object)
	{
		DocumentosForm bean =(DocumentosForm) object;
		DepositarioBean depos = new DepositarioBean();
		mkBean(bean, depos);
		fillDB(depos, bean);
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try{
			Fisicas fisica = depos.getDepositario().getFisiBean().getFisica();
			if(fisica.getActividad()==null){
				fisica.setActividad(2);
				CatClavesBanxico cbx = fisDAO.getClaveBanxico(0L);
				fisica.setCatClavesBanxico(cbx);
			}
		
			fisDAO.save(fisica);
			prosDAO.save(depos.getAccess());
			for(DomicilioBean dom : (List<DomicilioBean>)depos.getDepositario().getDomicilios())
			{
				domDAO.save(dom.getDom());
				prosDAO.save(dom.getPDom());
			}
			for(TelefonoBean tel : (List<TelefonoBean>)depos.getDepositario().getTelefonos())
			{
				telDAO.save(tel.getTelefono());
				prosDAO.save(tel.getAccess());
			}
			tx.commit();	
		}catch(Exception e){
			tx.rollback();
		} finally {
			session.close();
		}
	}
		
	public void getDepos(ValueObject object)
	{
		Long id = ((DocumentosForm) object).getIdProsOper();
		if(id == null)
			return;
		VwProsDeposDom depos = deposDAO.findById(id);
		if(depos == null || depos.getFisicas() == null)
		{
			return;
		}
		((DocumentosForm) object).setDepo(Decora.getFullName(depos.getFisicas()));
	}
}
