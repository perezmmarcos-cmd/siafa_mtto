package finanmadrid.dominio.apertura;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.apertura.RefPersonalesBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.FisicasExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.RefPersonalesExtDAO;
import finanmadrid.persistencia.ext.dao.TelefonosExtDAO;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatParentescos;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.RefPersonales;
import finanmadrid.persistencia.pojo.Telefonos;

@SuppressWarnings("unchecked")
public class RefPersonalesManejador extends Manejador {
	private transient RefPersonalesExtDAO refPersonalesDAO = new RefPersonalesExtDAO();
	private transient DomiciliosExtDAO domiciliosDAO = new DomiciliosExtDAO();
	private transient TelefonosExtDAO telefonosDAO = new TelefonosExtDAO();
	private transient ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();
	private RefPersonales refPersonales = new RefPersonales();
	private Domicilios domicilios = new Domicilios();
	private Telefonos telefonos = new Telefonos();	

	public void inserta(ValueObject objeto,boolean validadorDomicilioRepetido
			,int conteoFamiliar,int conteoNOFamiliar,boolean determinaActualizacion, RefPersonales refPersonalesBD) {
//		if (!verificaRelacion((RefPersonalesBean)objeto))
//			return;
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			RefPersonalesBean bean = (RefPersonalesBean) objeto;

			Long cveParentesco = null;
			if(refPersonalesBD!=null){
				if(refPersonalesBD.getCatParentescos()!=null){
					cveParentesco = refPersonalesBD.getCatParentescos().getCveParentesco();
				}
			}
			
			
			// verifica si es Alta
			if (((RefPersonalesBean) objeto).getIdRefPersonales().equals("")) 
			{
				
				if(!validadorDomicilioRepetido){
					bean.setStrMsg("La dirección ya existe para alguna referencia personal..");
					return;
				}
				
				//si entra es para no ingresar ni un familiar o algun no familiar
				if("4".equals(bean.getCboRelacion()) || "1".equals(bean.getCboRelacion()) || "2".equals(bean.getCboRelacion()) || "3".equals(bean.getCboRelacion()) ||
						"8".equals(bean.getCboRelacion()) || "12".equals(bean.getCboRelacion())){
							if(conteoFamiliar >= 1){
								bean.setStrMsg("Ya tiene el maximo de referencias por familiares");
								return;
							}					
				}

				if("5".equals(bean.getCboRelacion()) || "6".equals(bean.getCboRelacion()) ||
						"7".equals(bean.getCboRelacion()) || "9".equals(bean.getCboRelacion()) || "10".equals(bean.getCboRelacion()) 
						|| "11".equals(bean.getCboRelacion()) || "13".equals(bean.getCboRelacion()) || "14".equals(bean.getCboRelacion()) ){
						if(conteoNOFamiliar >= 1){
							bean.setStrMsg("Ya tiene el maximo de referencias por NO familiares");
							return;		
						}
				}				
				
				// Verifica el num de Referencias
				if (prospectoExtDAO.obtenNumBen(new Long(((RefPersonalesBean) objeto).getIdProsOper()),new Long("9")) <= 2L) 
				{
					
					copiaDatos(objeto, refPersonales, domicilios, telefonos,determinaActualizacion,cveParentesco);
					if (!verificaExiste(objeto, refPersonales.getNombre(),refPersonales.getPaterno(),refPersonales.getMaterno())) 
					{
						refPersonales.setIdRefPersonales(refPersonalesDAO.maxIdAccesorio());
						refPersonalesDAO.attachDirty(refPersonales);
						// guarda Ref Personales como Accesorio
						prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto((RefPersonalesBean)objeto,new Long("17"), new Long("1"),new Long("1"), "S", 
							refPersonales.getIdRefPersonales(), new Long(((RefPersonalesBean) objeto).getIdPersona())));
						// guarda domicilio
						domicilios.setIdDomicilio(domiciliosDAO.maxId());
						domiciliosDAO.attachDirty(domicilios);
						prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto((RefPersonalesBean)objeto,new Long("1"), new Long("9"),new Long("1"), "S", 
							domicilios.getIdDomicilio(), refPersonales.getIdRefPersonales()));
						// guarda telefono
						telefonos.setIdTelefono(telefonosDAO.maxId());
						telefonosDAO.attachDirty(telefonos);
						prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto((RefPersonalesBean)objeto,new Long("2"), new Long("9"),new Long("1"), "S", 
							telefonos.getIdTelefono(), refPersonales.getIdRefPersonales()));
					} else {
						refPersonales = refPersonalesDAO.findById(new Long(((RefPersonalesBean) objeto).getIdRefPersonales()));
						List accesorio = prospectoExtDAO.verificaAccesorio((RefPersonalesBean)objeto,new Long("2"), refPersonales.getIdRefPersonales());
						if (accesorio != null && accesorio.size() > 0) {
							telefonos = telefonosDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
						}
						accesorio = prospectoExtDAO.verificaAccesorio((RefPersonalesBean)objeto,new Long("1"), refPersonales.getIdRefPersonales());
						if (accesorio != null && accesorio.size() > 0) {
							domicilios = domiciliosDAO.findNSId(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
						}
						copiaDatos(objeto, refPersonales, domicilios,telefonos,determinaActualizacion,cveParentesco);
						refPersonalesDAO.attachDirty(refPersonales);
						telefonosDAO.attachDirty(telefonos);
						domiciliosDAO.attachDirty(domicilios);
					}
				}
			} else { // Modificar
					
						if(!validadorDomicilioRepetido){
							bean.setStrMsg("La dirección ya existe para alguna referencia personal..");
							return;
						}
				
						refPersonales = refPersonalesDAO.findById(new Long(((RefPersonalesBean) objeto).getIdRefPersonales()));
						List accesorio = prospectoExtDAO.verificaAccesorio((RefPersonalesBean)objeto, new Long("2"),
								refPersonales.getIdRefPersonales());
						if (accesorio != null && accesorio.size() > 0) {
							telefonos = telefonosDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
						}
						accesorio = prospectoExtDAO.verificaAccesorio((RefPersonalesBean)objeto, new Long("1"),refPersonales.getIdRefPersonales());
						if (accesorio != null && accesorio.size() > 0) {
							domicilios = domiciliosDAO.findNSId(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
						}
						copiaDatos(objeto, refPersonales, domicilios, telefonos,determinaActualizacion,cveParentesco);
						refPersonalesDAO.attachDirty(refPersonales);
						telefonosDAO.attachDirty(telefonos);
						domiciliosDAO.attachDirty(domicilios);					
				
			}
			borraDatos(objeto);
			tx.commit();
			
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
		} finally {
			session.close();
		}
	}

	public void elimina(ValueObject objeto) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			refPersonales = refPersonalesDAO
			.findById(new Long(((RefPersonalesBean) objeto)
					.getIdRefPersonales()));	
			refPersonalesDAO.delete(refPersonales);
			//elimina la referencia guardada como Accesorio
			List accesorio = prospectoExtDAO.buscaReferencia((RefPersonalesBean) objeto,refPersonales.getIdRefPersonales());
			if (accesorio != null && accesorio.size() > 0) {
				prospectoExtDAO.delete((Prospecto) accesorio.get(0),session);
			}
			accesorio = prospectoExtDAO.verificaAccesorio((RefPersonalesBean)objeto, new Long("2"),
					refPersonales.getIdRefPersonales());
			//elimina telefono
			if (accesorio != null && accesorio.size() > 0) {
				telefonos = telefonosDAO
						.findById(((Prospecto) accesorio.get(0)).getId()
								.getIdAccesorio());
				telefonosDAO.delete(telefonos);
				prospectoExtDAO.delete((Prospecto) accesorio.get(0),session);
			}
			//elimina domicilio
			accesorio = prospectoExtDAO.verificaAccesorio((RefPersonalesBean)objeto, new Long("1"), refPersonales
					.getIdRefPersonales());
			if (accesorio != null && accesorio.size() > 0) {
				domicilios = (Domicilios) session.load(Domicilios.class, ((Prospecto) accesorio
						.get(0)).getId().getIdAccesorio());
				domiciliosDAO.delete(domicilios);
				prospectoExtDAO.delete((Prospecto) accesorio.get(0),session);
			}
			borraDatos(objeto);
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
		} finally {
			session.close();
		}
	}
	
	public void obtenerPersona(ValueObject objeto) 
	{
		try {
			refPersonales = refPersonalesDAO.findById(new Long(((RefPersonalesBean) objeto).getIdRefPersonales()));
			List accesorio = prospectoExtDAO.verificaAccesorio((RefPersonalesBean)objeto, new Long("2"), new Long(((RefPersonalesBean) objeto).getIdRefPersonales()));
			if (accesorio != null && accesorio.size() > 0) 
			{
				telefonos = telefonosDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
			}
			accesorio = prospectoExtDAO.verificaAccesorio((RefPersonalesBean)objeto, new Long("1"), new Long(((RefPersonalesBean) objeto).getIdRefPersonales()));
			if (accesorio != null && accesorio.size() > 0) {
				/*
				Session session = HibernateSessionFactory.getSession();
				domicilios = (Domicilios) session.load(Domicilios.class, ((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
				session.close();				 
				 */				
				domicilios = domiciliosDAO.findNSId(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
				
			}
			cargaDatos(objeto, refPersonales, telefonos, domicilios);
		} catch (Exception e) {
			catalogaError(e);
		}
	}
	
	private void cargaDatos(ValueObject objeto, RefPersonales refPersonales,
			Telefonos telefonos, Domicilios domicilios) {
		
		RefPersonalesBean bean = (RefPersonalesBean) objeto;
		bean.setTxtNombre(refPersonales.getNombre());
		bean.setTxtPaterno(refPersonales.getPaterno());
		bean.setTxtMaterno(refPersonales.getMaterno());		
		bean.setTxtAniosConocerlo(refPersonales.getAniosConocer().toString());
		bean.setCboRelacion(refPersonales.getCatParentescos().getCveParentesco().toString());
		if (domicilios.getCatTiposCalle() != null)
			bean.setCboCalle(domicilios.getCatTiposCalle().getCveTipoCalle().toString().trim());
		else
			bean.setCboCalle("");
		if (domicilios.getCalle() != null)
			bean.setTxtCalle(domicilios.getCalle().trim());
		else
			bean.setTxtCalle("");
		if (domicilios.getCp() != null)
			bean.setTxtCP(domicilios.getCp().trim());
		else
			bean.setTxtCP("");
		if (domicilios.getNumeroExt() != null)
			bean.setTxtNoExt(domicilios.getNumeroExt().trim());
		else
			bean.setTxtNoExt("");
		if (domicilios.getNumeroInt() != null)
			bean.setTxtNoInt(domicilios.getNumeroInt().trim());
		else
			bean.setTxtNoInt("");
		if (domicilios.getCatCiudades() != null)
			bean.setCboCiudad(domicilios.getCatCiudades().getCveCiudad().toString().trim());
		else
			bean.setCboCiudad("");
		if (domicilios.getCatEstados() != null)
			bean.setCboEstado(domicilios.getCatEstados().getCveEstado().toString().trim());
		else
			bean.setCboEstado("");
		if (domicilios.getColonia() != null)
			bean.setCboColonia(domicilios.getColonia().trim());	
		else
			bean.setCboColonia("");	
		bean.setCboTipoTel(telefonos.getCatTipoTelefonos().getCveTipoTelefono().toString().trim());
		bean.setTxtTelefono(telefonos.getTelefono().trim());
		bean.setTxtLada(telefonos.getLada().trim());
		if (telefonos.getExtension()!=null)
			bean.setTxtExtension(telefonos.getExtension().trim());
	}
	
	public List ConsultaRefPersonales(ValueObject objeto) 
	{
		ArrayList valores = new ArrayList();
		try 
		{ // Verifica Accesorio referencias Personales
			List accesorio = prospectoExtDAO.verificaReferencia((RefPersonalesBean)objeto);
			for (Iterator iter = accesorio.iterator(); iter.hasNext();) 
			{
				Prospecto element = (Prospecto) iter.next();
				RefPersonales refPersonales = refPersonalesDAO.findById(element.getId().getIdAccesorio());
				valores.add(refPersonales);
			}
		} catch (Exception e) {
			catalogaError(e);
		}
		return valores;
	}
	
	public String getNacDate(ValueObject object)
	{
		RefPersonalesBean bean = (RefPersonalesBean)object;
		FisicasExtDAO fisDAO = new FisicasExtDAO(); 
		Fisicas fis = fisDAO.findById(new Long(bean.getIdPersona()));
		if(fis == null)
			return null;
		SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy");
	    return sFormat.format(fis.getFechaNacimiento());			
	}
	
	public String getNowDate()
	{	
		SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy");
	    return sFormat.format(Calendar.getInstance().getTime());			
	}

	public void limpia(ValueObject objeto) {
		try {
			borraDatos(objeto);
		} catch (Exception e) {
			catalogaError(e);
		}
	}	

	private void copiaDatos(ValueObject objeto,
			RefPersonales referenciasPersonales, Domicilios domicilios,
			Telefonos telefonos,boolean determinaActualizacion, Long cveParentesco) {

		RefPersonalesBean bean = (RefPersonalesBean) objeto;
		//Inserta en la tabla de Fisicas
		refPersonales.setNombre(bean.getTxtNombre());
		refPersonales.setPaterno(bean.getTxtPaterno());
		refPersonales.setMaterno(bean.getTxtMaterno());
		//Inserta en la tabla de Domicilios
		domicilios.setCalle(bean.getTxtCalle());
		domicilios.setCp(bean.getTxtCP());
		domicilios.setNumeroExt(bean.getTxtNoExt());
		domicilios.setNumeroInt(bean.getTxtNoInt());
		domicilios.setCatEstados(null);
		if(bean.getCboEstado()!=null && !bean.getCboEstado().equals(""))
		{
			domicilios.setCatEstados(new CatEstados());
			domicilios.getCatEstados().setCveEstado(new Long(bean.getCboEstado()));
		}
		domicilios.setCatCiudades(null);
		if(bean.getCboCiudad()!=null && !bean.getCboCiudad().equals(""))
		{
			domicilios.setCatCiudades(new CatCiudades());
			domicilios.getCatCiudades().setCveCiudad(new Long(bean.getCboCiudad()));
		}
		if(bean.getCboColonia()!=null && !bean.getCboColonia().equals(""))
			domicilios.setColonia(bean.getCboColonia());
		else
			domicilios.setColonia(null);			
		if (bean.getCboCalle() != null && !bean.getCboCalle().equals("")){
			domicilios.setCatTiposCalle(new CatTiposCalle());
			domicilios.getCatTiposCalle().setCveTipoCalle(
					new Long(bean.getCboCalle()));		
		}else{
			domicilios.setCatTiposCalle(null);
		}		
		//Inserta en la tabla de Telefonos
		CatTipoTelefonos catTipoTelefonos = new CatTipoTelefonos();
		catTipoTelefonos.setCveTipoTelefono(new Long(bean.getCboTipoTel()));
		telefonos.setCatTipoTelefonos(catTipoTelefonos);
		//telefonos.setCatTipoTelefonos(catTipoTelefonos);
		telefonos.setTelefono(bean.getTxtTelefono());
		telefonos.setLada(bean.getTxtLada());
		telefonos.setExtension(bean.getTxtExtension());
		refPersonales.setCatParentescos(new CatParentescos());

		if(!determinaActualizacion){
			//Inserta en la tabla de Referencias Personales
			refPersonales.getCatParentescos().setCveParentesco(new Long(bean.getCboRelacion()));	
		}
		else{
			refPersonales.getCatParentescos().setCveParentesco(cveParentesco);	
			bean.setStrMsg("No se guarda el tipo de relación..");
		}
		refPersonales.setAniosConocer(new Long(bean.getTxtAniosConocerlo()));
	}	

	public boolean verificaExiste(ValueObject objeto, String nombre,
			String paterno, String materno) {
		boolean encuentra = false;
		try {
			List accesorio = prospectoExtDAO.verificaReferencia((RefPersonalesBean)objeto);
			for (Iterator iter = accesorio.iterator(); iter.hasNext();) {
				Prospecto element = (Prospecto) iter.next();
				RefPersonales refPersonales = refPersonalesDAO.findById(element.getId().getIdPersona());
				if(refPersonales == null)
					continue;
				if (refPersonales.getNombre() != null && refPersonales.getPaterno() != null && refPersonales.getMaterno() != null && 
					nombre.trim().equals(refPersonales.getNombre().trim()) && 
					paterno.trim().equals(refPersonales.getPaterno().trim()) && 
					materno.trim().equals(refPersonales.getMaterno().trim())) 
				{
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


	private void borraDatos(ValueObject objeto) {
		RefPersonalesBean bean = (RefPersonalesBean) objeto;
		bean.setTxtNombre("");
		bean.setTxtMaterno("");
		bean.setTxtPaterno("");
		bean.setCboCalle("");
		bean.setTxtCalle("");
		bean.setCboColonia("");
		bean.setTxtCP("");
		bean.setTxtNoExt("");
		bean.setTxtNoInt("");
		bean.setCboCiudad("");
		bean.setCboEstado("");
		bean.setCboTipoTel("");
		bean.setTxtTelefono("");
		bean.setTxtLada("");
		bean.setTxtExtension("");
		bean.setCboRelacion("");
		bean.setTxtAniosConocerlo("");
		bean.setIdRefPersonales("");
	}
	
//	private boolean verificaRelacion(RefPersonalesBean bean) 
//	{
//		boolean result = true;
//		try {
//			int familiar = 0;
//			int nofamiliar = 0;
//			List accesorio = prospectoExtDAO.verificaReferencia(bean);
//			for (Iterator iter = accesorio.iterator(); iter.hasNext();) {
//				Prospecto element = (Prospecto) iter.next();
//				RefPersonales refPersonales = refPersonalesDAO.findById(element
//						.getId().getIdAccesorio());
//				if (refPersonales.getCatParentescos().getCveParentesco() == 1
//						|| refPersonales.getCatParentescos().getCveParentesco() == 2
//						|| refPersonales.getCatParentescos().getCveParentesco() == 3
//						|| refPersonales.getCatParentescos().getCveParentesco() == 4
//						|| refPersonales.getCatParentescos().getCveParentesco() == 8
//						) {
//					familiar++;
//				} else if (refPersonales.getCatParentescos().getCveParentesco() == 6
//						|| refPersonales.getCatParentescos().getCveParentesco() == 7
//						|| refPersonales.getCatParentescos().getCveParentesco() == 5
//							
//							) {
//					nofamiliar++;
//				}
//			}
//			
//			if(bean.getCboRelacion().equals("1")
//					|| bean.getCboRelacion().equals("2")
//					|| bean.getCboRelacion().equals("3") 
//					|| bean.getCboRelacion().equals("4")
//					|| bean.getCboRelacion().equals("8")										)
//					{ //Familiares				
//				if (bean.getIdRefPersonales().equals("")) { //Alta
//					if (familiar == 0){
//						result = false;
//						bean.setStrMsg("Ya tiene el maximo de Familiares");
//					}else
//						result = true;					
//				}else { //Modificar
//					RefPersonales refPersonales = refPersonalesDAO
//							.findById(new Long(bean.getIdRefPersonales()));
//					if (familiar == 0){
//						if (refPersonales.getCatParentescos().getCveParentesco() == 1
//								|| refPersonales.getCatParentescos().getCveParentesco() == 2
//								|| refPersonales.getCatParentescos().getCveParentesco() == 3
//								|| refPersonales.getCatParentescos().getCveParentesco() == 4
//								|| refPersonales.getCatParentescos().getCveParentesco() == 8
//								) {
//							result = true;
//						}else {
//							result = false;
//							bean.setStrMsg("Ya tiene el maximo de Familiares");
//						}						
//					}else{
//						result = true;
//					}					
//				}					
//			} 
//			else if (bean.getCboRelacion().equals("6") 
//					|| bean.getCboRelacion().equals("7")
//					|| bean.getCboRelacion().equals("5")
//					
//			) { //No Familiares				
//				if (bean.getIdRefPersonales().equals("")) { //Alta
//					if (nofamiliar == 0){
//						result = false;
//						bean.setStrMsg("Ya tiene el maximo de No Familiares");
//					}else{
//						result = true;
//					}
//				} else { //Modificar
//					RefPersonales refPersonales = refPersonalesDAO
//							.findById(new Long(bean.getIdRefPersonales()));
//					if (nofamiliar == 0){
//						if (refPersonales.getCatParentescos().getCveParentesco() == 6
//								|| refPersonales.getCatParentescos().getCveParentesco() == 7 
//								|| refPersonales.getCatParentescos().getCveParentesco() == 5 ) {
//							result = true;
//						} else {
//							result = false;
//							bean.setStrMsg("Ya tiene el maximo de No Familiares");
//						}						
//					}else{
//						result = true;
//					}					
//				}
//			}
//			
//		} catch (Exception e) {
//			catalogaError(e);
//		}
//		return result;
//	}
}
