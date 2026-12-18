package finanmadrid.dominio.apertura;

import hildebrando.framework.util.Fechas;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.apertura.SeguroVidaBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.dao.BeneficiariosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.TelefonosExtDAO;
import finanmadrid.persistencia.pojo.Beneficiarios;
import finanmadrid.persistencia.pojo.CatParentescos;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.Telefonos;

/** 
 * Clase encargada de proporcionar una base para las clases manejadoras
 * 
 * @author Ruben Gutierrez Hernandez
 * @version 1.0.0, 20/06/2007
 */
@SuppressWarnings("unchecked")
public class SeguroVidaManejador extends Manejador {

	private transient BeneficiariosExtDAO beneficiarioDAO = new BeneficiariosExtDAO();
	private transient TelefonosExtDAO telefonosDAO = new TelefonosExtDAO();

	private transient ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();

	private Beneficiarios beneficiario = new Beneficiarios();
	private Telefonos telefonos = new Telefonos();

	public void inserta(ValueObject objeto) {
		SeguroVidaBean bean = (SeguroVidaBean) objeto;
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			//verifica si es Alta
			if (bean.getIdBeneficiario().equals("")) {
				//Verifica el num de Beneficiarios
				if (prospectoExtDAO.obtenNumBen(new Long(bean
						.getTxtIdProsOper()), new Long("19")) < 2) {
					copiaDatos(objeto);
					if (!verificaExiste(objeto, beneficiario.getRfc())) {
						beneficiario.setIdBeneficiario(beneficiarioDAO.maxIdAccesorio());
						beneficiarioDAO.attachDirty(beneficiario);
						
						//guarda Beneficiario como Accesorio
						prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto(bean,
								new Long("19"), new Long("1"),
								new Long("1"), "S", beneficiario
										.getIdBeneficiario(), new Long(bean.getTxtIdPersona())));
						
						if (telefonos.getCatTipoTelefonos()!= null){
							telefonos.setIdTelefono(telefonosDAO.maxId());
							telefonosDAO.attachDirty(telefonos);
							prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto(bean,
										new Long("2"), new Long("7"), new Long("1"),
										"S", telefonos.getIdTelefono(), beneficiario
												.getIdBeneficiario()));
						}	
						
					} else 
						bean.setMsg("Beneficiario duplicado para esta Operación");					
				} else
					bean.setMsg("Ya llego al Maximo de Beneficiarios");
			} else { //Modificar				
				boolean existeTel = false;
				beneficiario = beneficiarioDAO.findById(new Long(bean.getIdBeneficiario()));
				
				List accesorio = prospectoExtDAO.verificaAccesorio(new Long(bean.getTxtIdProsOper()), new Long("2"),
						beneficiario.getIdBeneficiario());
				
				if (accesorio != null && accesorio.size() > 0) {
					telefonos = telefonosDAO.findById(((Prospecto) accesorio
							.get(0)).getId().getIdAccesorio());
					existeTel = true;
				} else
					telefonos = new Telefonos();
				copiaDatos(objeto);
				if (telefonos.getCatTipoTelefonos() != null && existeTel){
					telefonosDAO.attachDirty(telefonos);
				} else if (telefonos.getCatTipoTelefonos() == null && existeTel){
					prospectoExtDAO.delete(((Prospecto) accesorio.get(0)),session);
					telefonosDAO.delete(telefonos);
				} else if (telefonos.getCatTipoTelefonos() != null && !existeTel){
					telefonos.setIdTelefono(telefonosDAO.maxId());
					telefonosDAO.attachDirty(telefonos);
					prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto(bean,
								new Long("2"), new Long("7"), new Long("1"),
								"S", telefonos.getIdTelefono(), beneficiario
										.getIdBeneficiario()));
				}				
				beneficiarioDAO.attachDirty(beneficiario);
			}
			borraDatos(objeto);
			tx.commit();
			if (!Parser.isCad(bean.getMsg()))
				bean.setMsg("Los Datos fueron Guardados con Exito");
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
			bean.setMsg("Error al Guardar los Datos");
		} finally {
			session.close();
		}
	}
	
	public void modifica(ValueObject objeto) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			beneficiario = beneficiarioDAO.findById(new Long(
					((SeguroVidaBean) objeto).getIdBeneficiario()));
			List accesorio = prospectoExtDAO.verificaAccesorio(new Long(((SeguroVidaBean) objeto).getTxtIdProsOper()), new Long("2"),
					beneficiario.getIdBeneficiario());
			if (accesorio != null && accesorio.size() > 0) {
				telefonos = telefonosDAO
						.findById(((Prospecto) accesorio.get(0)).getId()
								.getIdAccesorio());				
			}
			copiaDatos(objeto);	
			beneficiarioDAO.attachDirty(beneficiario);
			telefonosDAO.attachDirty(telefonos);			
			borraDatos(objeto);
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
		} finally {
			session.close();
		}
	}
	
	public void elimina(ValueObject objeto) 
	{
		SeguroVidaBean bean = (SeguroVidaBean) objeto;
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try 
		{
			beneficiario = beneficiarioDAO.findById(new Long(bean.getIdBeneficiario()));
			//elimina el beneficiario guardado como Accesorio
			List accesorio = prospectoExtDAO.buscaReferencia(bean,beneficiario.getIdBeneficiario());
			if (accesorio != null && accesorio.size() > 0) 
			{
				prospectoExtDAO.delete((Prospecto) accesorio.get(0),session);
			}
			accesorio = prospectoExtDAO.verificaAccesorio(new Long(bean.getTxtIdProsOper()), new Long("2"),beneficiario.getIdBeneficiario());
			if (accesorio != null && accesorio.size() > 0) 
			{
				telefonos = telefonosDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
				telefonosDAO.delete(telefonos);
				prospectoExtDAO.delete((Prospecto) accesorio.get(0),session);
			}
			borraDatos(objeto);
			tx.commit();
			bean.setMsg("Beneficiario Eliminado con Exito");
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
			bean.setMsg("Error al Eliminar el Beneficiario");
		} finally {
			session.close();
		}
	}
	
	public boolean verificaExiste(ValueObject objeto, String rfc) {
		boolean encuentra = false;
		try {
			List accesorio = prospectoExtDAO.verificaBeneficiario((SeguroVidaBean) objeto);
			for (Iterator iter = accesorio.iterator(); iter.hasNext();) {
				Prospecto element = (Prospecto) iter.next();
				Beneficiarios beneficiario = beneficiarioDAO.findById(element
						.getId().getIdAccesorio());
				if (beneficiario.getRfc() != null
						&& rfc.trim().equals(beneficiario.getRfc().trim())) {
					encuentra = true;
					break;
				}
			}
			return encuentra;
		} catch (Exception e) {
			catalogaError(e);
		}
		return encuentra;
	}
	
	public void limpia(ValueObject objeto) {
		try {
			borraDatos(objeto);
		}catch (Exception e) {
			catalogaError(e);
		}
	}
	
	public void obtenerPersona(ValueObject objeto) {
		SeguroVidaBean bean = (SeguroVidaBean) objeto;
		beneficiario = beneficiarioDAO.findById(new Long(bean
				.getIdBeneficiario()));
		List accesorio = prospectoExtDAO.verificaAccesorio(new Long(((SeguroVidaBean) objeto).getTxtIdProsOper()), new Long("2"), beneficiario
				.getIdBeneficiario());
		if (accesorio != null && accesorio.size() > 0) {
			telefonos = telefonosDAO.findById(((Prospecto) accesorio.get(0))
					.getId().getIdAccesorio());
		}
		cargaDatos(objeto);
	}

	public List ConsultaBeneficiarios(ValueObject objeto) {
		ArrayList valores = new ArrayList();
		try {
			// Verifica Accesorio beneficiario
			List accesorio = prospectoExtDAO.verificaBeneficiario((SeguroVidaBean) objeto);
			for (Iterator iter = accesorio.iterator(); iter.hasNext();) {
				Prospecto element = (Prospecto) iter.next();
				Beneficiarios beneficiario = new Beneficiarios();
				beneficiario = beneficiarioDAO.findById(element.getId().getIdAccesorio());
				valores.add(beneficiario);
			}
		} catch (Exception e) {
			catalogaError(e);
		} 
		return valores;
	}
	
	private void copiaDatos(ValueObject objeto) {
		SeguroVidaBean bean = (SeguroVidaBean) objeto;

		beneficiario.setPaterno(bean.getTxtPaterno());
		beneficiario.setMaterno(bean.getTxtMaterno());
		beneficiario.setNombre(bean.getTxtNombre());
		beneficiario.setFechaNacimiento(Fechas.datConvierteFecha(bean
				.getTxtFechaNacimiento(), "dd/MM/yyyy"));
		beneficiario.setRfc(bean.getTxtRFC());
		beneficiario.setSexo(bean.getCboSexo());
		beneficiario.setCorreo(bean.getTxtEmail());
		if(!bean.getIdBeneficiario().equals(""))
		  beneficiario.setIdBeneficiario(new Long(bean.getIdBeneficiario()));		
		beneficiario.setCatParentescos(new CatParentescos());
		beneficiario.getCatParentescos().setCveParentesco(
				new Long(bean.getCboParentesco()));		

		
		if (Parser.isCad(bean.getCboTipoTel())) {
			CatTipoTelefonos catTipoTelefonos = new CatTipoTelefonos();
			catTipoTelefonos.setCveTipoTelefono(new Long(bean.getCboTipoTel()));
			telefonos.setCatTipoTelefonos(catTipoTelefonos);
		} else {
			telefonos.setCatTipoTelefonos(null);			
		}		
		telefonos.setTelefono(bean.getTxtTelefono());
		telefonos.setLada(bean.getTxtLada());
		telefonos.setExtension(bean.getTxtExtension());		
		
	}
	
	private void cargaDatos(ValueObject objeto) {
		SeguroVidaBean bean = (SeguroVidaBean) objeto;

		bean.setTxtPaterno(beneficiario.getPaterno());
		bean.setTxtMaterno(beneficiario.getMaterno());
		bean.setTxtNombre(beneficiario.getNombre());
		bean.setTxtFechaNacimiento(Fechas.strFormateaFecha(beneficiario
				.getFechaNacimiento(), "dd/MM/yyyy", false));
		bean.setTxtRFC(beneficiario.getRfc());
		bean.setCboSexo(beneficiario.getSexo());
		bean.setTxtEmail(beneficiario.getCorreo());
		bean.setCboParentesco(beneficiario.getCatParentescos().getCveParentesco()
				.toString());
		
		if (telefonos.getCatTipoTelefonos()!=null) 
			bean.setCboTipoTel(telefonos.getCatTipoTelefonos().getCveTipoTelefono()
				.toString());			
		bean.setTxtTelefono(telefonos.getTelefono());
		bean.setTxtLada(telefonos.getLada());
		bean.setTxtExtension(telefonos.getExtension());				
	}
	
	private void borraDatos(ValueObject objeto) {
		SeguroVidaBean bean = (SeguroVidaBean) objeto;
		
		bean.setTxtPaterno("");
		bean.setTxtMaterno("");
		bean.setTxtNombre("");
		bean.setTxtFechaNacimiento("");
		bean.setTxtRFC("");
		bean.setCboSexo("");
		bean.setTxtEmail("");
		bean.setCboParentesco("");
		bean.setTxtTelefono("");
		bean.setTxtLada("");
		bean.setCboTipoTel("");
		bean.setTxtExtension("");
		bean.setOp("");
		bean.setIdBeneficiario("");
	}
}
