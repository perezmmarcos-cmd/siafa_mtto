package finanmadrid.dominio.catalogos;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.forms.catalogos.CatPerfilesForm;
import finanmadrid.persistencia.ext.dao.CatObjetosExtDAO;
import finanmadrid.persistencia.ext.dao.CatPantallasExtDAO;
import finanmadrid.persistencia.ext.dao.CatPerfilesExDAO;
import finanmadrid.persistencia.ext.dao.RelPerfilObjetosExtDAO;
import finanmadrid.persistencia.pojo.CatModulos;
import finanmadrid.persistencia.pojo.CatModulosId;
import finanmadrid.persistencia.pojo.CatObjetos;
import finanmadrid.persistencia.pojo.CatObjetosId;
import finanmadrid.persistencia.pojo.CatPantallas;
import finanmadrid.persistencia.pojo.CatPantallasId;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatSistemas;
import finanmadrid.persistencia.pojo.RelPerfilObjetos;
import finanmadrid.persistencia.pojo.RelPerfilObjetosId;

@SuppressWarnings("unchecked")
public class CatPerfilesManejador extends Manejador {
	private RelPerfilObjetos relPerObj = new RelPerfilObjetos();
	private CatPerfiles catPerfiles = new CatPerfiles();

	private transient final RelPerfilObjetosExtDAO relPerObjExtDAO = new RelPerfilObjetosExtDAO();
	private transient final CatPerfilesExDAO catPerDAO = new CatPerfilesExDAO();
	private transient final CatPantallasExtDAO catPantallasExtDAO = new CatPantallasExtDAO();
	private transient final CatObjetosExtDAO catObjDAO = new CatObjetosExtDAO();

	public void guardaPerfil(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		if (Parser.isCad(forma.getCvePerfil()))
			llenaCatPerfil(obj, true);
		else {
			llenaCatPerfil(obj, false);
			catPerfiles.setCvePerfil(catPerDAO.maxId());
		}
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			catPerDAO.attachDirty(catPerfiles);
			tx.commit();
			forma.setMsg(Parametros.MSJ_EXITO_GUARDAR);
		} catch (Exception e) {
			catalogaError(e);
			tx.rollback();
			forma.setMsg(Parametros.MSJ_ERROR_GUARDAR);
		} finally {
			session.close();
			limpiarPerfil(obj);
		}
	}

	// ********************** --> (P.1) ****************************
	public void saveTree(Object obj) {
		Long vCve_Perfil = 0L;
		Long vCve_Objeto = 0L;

		List lstRestrPerfil;

		CatPerfilesForm forma = (CatPerfilesForm) obj;
		// Obtiene derechos del perfil
		relPerObj.setId(new RelPerfilObjetosId());
		relPerObj.getId().setCatPerfiles(new CatPerfiles());
		relPerObj.getId().getCatPerfiles();
		relPerObj.getId().getCatPerfiles().setCvePerfil(Parser.mkLong(forma.getCvePerfil()));
		lstRestrPerfil = relPerObjExtDAO.findBy(relPerObj);
		// Elimina derechos del perfil

		Iterator irup = lstRestrPerfil.iterator();

		while (irup.hasNext()) {
			RelPerfilObjetos element = (RelPerfilObjetos) irup.next();
			Session session = HibernateSessionFactory.getSession();
			Transaction tx = session.beginTransaction();
			try {
				session.flush();
				session.clear();
				relPerObjExtDAO.delete(element);
				tx.commit();
			} catch (Exception e) {
				catalogaError(e);
				tx.rollback();
			} finally {
				session.close();
			}

		}

		// itera para guardar nuevos derechos del perfil

		String[] nvosObjetos = forma.getTxtRestricciones().split("\\|");
		for (String itemCve_Objeto : nvosObjetos) {
			if (itemCve_Objeto.length() == 10) {
				vCve_Objeto = new Long(itemCve_Objeto.substring(7));

				vCve_Perfil = new Long(forma.getCvePerfil());
				List lstCatObj = catObjDAO.findBy(new CatObjetos(new CatObjetosId(Parser.mkLong(vCve_Objeto.toString()), null), null, null));

				if (lstCatObj != null && lstCatObj.size() > 0) {
					relPerObj.setId(new RelPerfilObjetosId());
					relPerObj.getId().setCatObjetos((CatObjetos) lstCatObj.get(0));
					relPerObj.getId().setCatPerfiles(catPerDAO.findById(Parser.mkLong(vCve_Perfil.toString())));
					relPerObj.setRestriccion("I");
				}

				Session session = HibernateSessionFactory.getSession();
				Transaction tx = session.beginTransaction();
				try {
					session.flush();
					session.clear();
					relPerObjExtDAO.attachDirty(relPerObj);
					tx.commit();
					forma.setMsg(Parametros.MSJ_EXITO_GUARDAR);
				} catch (Exception e) {
					catalogaError(e);
					tx.rollback();
					forma.setMsg(Parametros.MSJ_ERROR_GUARDAR);
				} finally {
					session.close();
				}
			}
		}
		muestraRestricciones(forma);
	}

	// ********************* <-- (P.1) ****************************
	public void updateObject(Long idPerfil, String[] objetosCheck, String[] objetosUnCheck) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {

			if (objetosCheck != null) {
				saveObject(idPerfil, objetosCheck);
			}
			if (objetosUnCheck != null) {
				dropObject(idPerfil, objetosUnCheck);
			}
			tx.commit();
		} catch (Exception e) {
			catalogaError(e);
			tx.rollback();
		} finally {
			session.close();
		}
	}

	/**
	 * 
	 */
	public void saveObject(Long idPerfil, String[] objetos) {
		for (int i = 0; i < objetos.length; i++) {
			String[] ids = objetos[i].split("-");
			RelPerfilObjetos relPeril = relPerObjExtDAO.findById(generateObjectId(idPerfil, ids));
			if (relPeril == null) {
				relPerObjExtDAO.save(generateObject(idPerfil, ids));
			}
		}
	}

	/**
	 */
	private void dropObject(Long idPerfil, String[] objetos) {
		for (int i = 0; i < objetos.length; i++) {
			String[] ids = objetos[i].split("-");
			RelPerfilObjetos relPeril = relPerObjExtDAO.findById(generateObjectId(idPerfil, ids));
			if (relPeril != null) {
				relPerObjExtDAO.delete(relPeril);
			}
		}
	}

	/**
	 * 
	 * @param idPerfil
	 * @param ids
	 * @return
	 */
	private RelPerfilObjetos generateObject(Long idPerfil, String[] ids) {
		RelPerfilObjetos relPerfil = new RelPerfilObjetos();
		relPerfil.setId(generateObjectId(idPerfil, ids));
		relPerfil.setRestriccion("I");
		return relPerfil;
	}

	/**
	 * 
	 * @param idPerfil
	 * @param ids
	 * @return
	 */
	private RelPerfilObjetosId generateObjectId(Long idPerfil, String[] ids) {
		CatObjetosExtDAO catObjetos = new CatObjetosExtDAO();
		CatSistemas catSistema = new CatSistemas();
		catSistema.setCveSistema(1l);
		CatModulos catModulo = new CatModulos();
		catModulo.setId(new CatModulosId(Long.valueOf(ids[0]), catSistema));
		CatPantallas catPantalla = new CatPantallas();
		CatPantallasId catPantallaId = new CatPantallasId(Long.valueOf(ids[1]), catModulo);
		catPantalla.setId(catPantallaId);
		CatObjetos objeto = catObjetos.findById(new CatObjetosId(Long.valueOf(ids[2]), catPantalla));
		CatPerfiles catPerfiles = new CatPerfiles();
		catPerfiles.setCvePerfil(idPerfil);
		return new RelPerfilObjetosId(catPerfiles, objeto);
	}

	public void guardaObjeto(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		List lstRelObjPer = buscaRelObjPerfil(obj, true);
		if (lstRelObjPer != null && lstRelObjPer.size() > 0) {
			forma.setMsg(Parametros.MSJ_ERROR_DUPLICADOS);
			muestraRestricciones(obj);
			return;
		}
		llenaRelObjPerfil(obj);
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			session.flush();
			session.clear();
			relPerObjExtDAO.attachDirty(relPerObj);
			tx.commit();
			forma.setMsg(Parametros.MSJ_EXITO_GUARDAR);
		} catch (Exception e) {
			catalogaError(e);
			tx.rollback();
			forma.setMsg(Parametros.MSJ_ERROR_GUARDAR);
		} finally {
			session.close();
			limpiarObjeto(obj);
			muestraRestricciones(obj);
		}
	}

	public void eliminarObjeto(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		if (!(Parser.isCad(forma.getCveObjeto()) && Parser.isCad(forma.getCvePerfil()))) {
			forma.setMsg(Parametros.MSJ_ERROR_ELIMINAR);
			return;
		}

		verificaRelObjPerfil(obj);
		if (relPerObj == null) {
			forma.setMsg(Parametros.MSJ_ERROR_ELIMINAR);
			return;
		}
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			session.flush();
			session.clear();
			relPerObjExtDAO.delete(relPerObj);
			tx.commit();
			forma.setMsg(Parametros.MSJ_EXITO_ELIMINAR);
		} catch (Exception e) {
			catalogaError(e);
			tx.rollback();
			forma.setMsg(Parametros.MSJ_ERROR_ELIMINAR);

		} finally {
			session.close();
			limpiarObjeto(obj);
			muestraRestricciones(obj);
		}
	}

	public void consultaPerfiles(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		llenaCatPerfil(obj, true);
		forma.setLstPerfiles(catPerDAO.find(catPerfiles));
		limpiarPerfil(obj);
	}

	public void cargaPerfil(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		catPerfiles = catPerDAO.findById(Parser.mkLong(forma.getCvePerfil()));
		if (catPerfiles != null) {
			vaciaCatPerfil(obj);
			forma.setMostrarGuardaPerfil("S");
			forma.setMostrarBtnRestric("S");
			forma.setMostrarObjetos("N");
		}
	}

	public void cargaObjeto(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		List lstCatObj = catObjDAO.findBy(new CatObjetos(new CatObjetosId(Parser.mkLong(forma.getCveObjeto()), null), null, null));
		if (lstCatObj != null && lstCatObj.size() > 0) {
			vaciaObjeto(obj, (CatObjetos) lstCatObj.get(0));
			forma.setMostrarEliminarObj("S");
		}
	}

	private void llenaCatPerfil(Object obj, boolean full) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		catPerfiles.setNombre(forma.getTxtNombre());
		catPerfiles.setDescripcion(forma.getTxtDescripcion());
		if (full)
			catPerfiles.setCvePerfil(Parser.mkLong(forma.getCvePerfil()));
	}

	private void vaciaCatPerfil(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		forma.setTxtNombre(catPerfiles.getNombre());
		forma.setTxtDescripcion(catPerfiles.getDescripcion());
		forma.setTxtCvePerfil(catPerfiles.getCvePerfil().toString());
	}

	private void vaciaObjeto(Object obj, CatObjetos catObj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		forma.setCboSistema(catObj.getId().getCatPantallas().getId().getCatModulos().getId().getCatSistemas().getCveSistema().toString());
		forma.setCboModulo(catObj.getId().getCatPantallas().getId().getCatModulos().getId().getCveModulo().toString());
		forma.setCboPantalla(catObj.getId().getCatPantallas().getId().getCvePantalla().toString());
		forma.setCboObjeto(catObj.getId().getCveObjeto().toString());

	}

	public void limpiarPerfil(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		forma.setTxtNombre("");
		forma.setTxtDescripcion("");
		forma.setTxtCvePerfil("");
		forma.setCveObjeto("");
		forma.setCvePerfil("");
	}

	public void limpiarObjeto(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		forma.setCboSistema("");
		forma.setCboModulo("");
		forma.setCboPantalla("");
		forma.setCboObjeto("");
		forma.setCveObjeto("");
		muestraRestricciones(obj);
	}

	/**
	 * 
	 * @param obj
	 */
	public void muestraRestricciones(Object obj) {
		// ******* --> (P.1)
		List<String> arrModulo = new ArrayList();
		List<String> arrPantalla = new ArrayList();
		List<String> arrObjeto = new ArrayList();
		List<String> arrModuloNum = new ArrayList();
		List<String> arrPantallaNum = new ArrayList();
		List<String> arrObjetoNum = new ArrayList();

		CatalogosManejador cat = new CatalogosManejador();
		// ******** <-- (P.1)
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		relPerObj.setId(new RelPerfilObjetosId());
		relPerObj.getId().setCatPerfiles(new CatPerfiles());
		relPerObj.getId().getCatPerfiles();
		relPerObj.getId().getCatPerfiles().setCvePerfil(Parser.mkLong(forma.getCvePerfil()));
		forma.setLstPerfilObjetos(relPerObjExtDAO.findBy(relPerObj));
		// ******* --> (P.1) Listas para construir el àrbol de derechos

		// --------------- Derechos del perfil seleccionado
		// ---------------------
		List lstUsrRights = new ArrayList();
		Long inModuloL = 0L;
		Long inPantallaL = 0L;
		Long inObjetoL = 0L;
		String inModuloS = "";
		String inPantallaS = "";
		String inObjetoS = "";
		String inComponente = "";

		Iterator irup = forma.getLstPerfilObjetos().iterator();

		while (irup.hasNext()) {
			RelPerfilObjetos element = (RelPerfilObjetos) irup.next();
			inModuloL = element.getId().getCatObjetos().getId().getCatPantallas().getId().getCatModulos().getId().getCveModulo();
			inPantallaL = element.getId().getCatObjetos().getId().getCatPantallas().getId().getCvePantalla();
			inObjetoL = element.getId().getCatObjetos().getId().getCveObjeto();

			if (inModuloL < 10) {
				inModuloS = "0" + inModuloL.toString();
			} else {
				inModuloS = inModuloL.toString();
			}
			if (inPantallaL < 10) {
				inPantallaS = "0" + inPantallaL.toString();
			} else {
				inPantallaS = inPantallaL.toString();
			}
			if (inObjetoL < 10) {
				inObjetoS = "00" + inObjetoL.toString();
			} else if (inObjetoL < 100) {
				inObjetoS = "0" + inObjetoL.toString();
			} else {
				inObjetoS = inObjetoL.toString();
			}
			inComponente = "S1" + inModuloS + inPantallaS + inObjetoS;
			lstUsrRights.add(inComponente);
		}
		forma.setLstUsrRights(lstUsrRights);
		// -----------------------------------------------------------------------

		String codSistema = "S1";
		String codModulo = "";
		String codPantalla = "";
		String codObjeto = "";

		List cm = cat.lstModulo(new CatModulos(new CatModulosId(null, new CatSistemas(new Long(1L), null)), null));
		List cp = catPantallasExtDAO.findAll();
		List co = catObjDAO.findAll();

		Iterator iteraModulos = cm.iterator();

		// Itera sobre los mòdulos del SIAFA
		while (iteraModulos.hasNext()) {
			// Construye código de Módulo
			NombreValor itemModulo = (NombreValor) iteraModulos.next();
			if (!itemModulo.getValor().equals("")) {
				if (new Integer(itemModulo.getValor()) < 10) {
					codModulo = codSistema + "0" + itemModulo.getValor();
				} else {
					codModulo = codSistema + itemModulo.getValor();
				}

				cp = cat.lstPantbyPropertyIn(new Long(itemModulo.getValor()));
				Iterator iteraPantallas = cp.iterator();
				while (iteraPantallas.hasNext()) {
					// Construye código de Pantalla
					NombreValor itemPantalla = (NombreValor) iteraPantallas.next();
					if (!itemPantalla.getValor().equals("")) {
						if (new Integer(itemPantalla.getValor()) < 10) {
							codPantalla = codModulo + "0" + itemPantalla.getValor();
						} else {
							codPantalla = codModulo + itemPantalla.getValor();
						}

						co = cat.lstObjbyPantalla(new Long(itemPantalla.getValor()));
						Iterator iteraObjetos = co.iterator();
						while (iteraObjetos.hasNext()) {
							// Construye código de Objeto
							NombreValor itemObjeto = (NombreValor) iteraObjetos.next();
							if (!itemObjeto.getValor().equals("")) {
								if (new Integer(itemObjeto.getValor()) < 10) {
									codObjeto = codPantalla + "00" + itemObjeto.getValor();
								} else if (new Integer(itemObjeto.getValor()) < 100) {
									codObjeto = codPantalla + "0" + itemObjeto.getValor();
								} else {
									codObjeto = codPantalla + itemObjeto.getValor();
								}
								// Agrega item a lista de Pantallas
								arrObjeto.add(itemObjeto.getNombre());
								arrObjetoNum.add(codObjeto);
							}
						} // Fin while Objeto

						// Agrega item a lista de Pantallas
						arrPantalla.add(itemPantalla.getNombre());
						arrPantallaNum.add(codPantalla);
					}
				} // Fin While Pantalla
				// Agrega itrm a lista de Módulos
				arrModulo.add(itemModulo.getNombre());
				arrModuloNum.add(codModulo);
			}
		} // Fin While Modulo

		forma.setLstCompletaModulo(arrModulo);
		forma.setLstCompletaPantalla(arrPantalla);
		forma.setLstCompletaObjeto(arrObjeto);
		forma.setLstCompletaModuloNum(arrModuloNum);
		forma.setLstCompletaPantallaNum(arrPantallaNum);
		forma.setLstCompletaObjetoNum(arrObjetoNum);

		// ******** <-- (P.1)

		forma.setMostrarGuardaPerfil("N");
		forma.setMostrarBtnRestric("N");
		forma.setMostrarObjetos("S");
	}

	
	public void llenaRelObjPerfil(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		List lstCatObj = catObjDAO.findBy(new CatObjetos(new CatObjetosId(Parser.mkLong(forma.getCboObjeto()), null), null, null));
		if (lstCatObj != null && lstCatObj.size() > 0) {
			relPerObj.setId(new RelPerfilObjetosId());
			relPerObj.getId().setCatObjetos((CatObjetos) lstCatObj.get(0));
			relPerObj.getId().setCatPerfiles(catPerDAO.findById(Parser.mkLong(forma.getCvePerfil())));
			relPerObj.setRestriccion("I");
		}
	}

	public boolean verificaObjeto(Object obj) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		List lstCatObj = catObjDAO.findBy(new CatObjetos(new CatObjetosId(Parser.mkLong(forma.getCveObjeto()), null), null, null));
		if (lstCatObj != null && lstCatObj.size() > 0) {
			forma.setMsg(Parametros.MSJ_ERROR_GUARDAR);
			return false;
		}
		return true;
	}

	public void verificaRelObjPerfil(Object obj) {
		List lstRelObjPer = buscaRelObjPerfil(obj, false);
		if (lstRelObjPer != null && lstRelObjPer.size() > 0)
			relPerObj = (RelPerfilObjetos) lstRelObjPer.get(0);
		else
			relPerObj = null;
	}

	public List buscaRelObjPerfil(Object obj, boolean nuevo) {
		CatPerfilesForm forma = (CatPerfilesForm) obj;
		relPerObj.setId(new RelPerfilObjetosId());
		relPerObj.getId().setCatPerfiles(new CatPerfiles());
		relPerObj.getId().getCatPerfiles();
		relPerObj.getId().getCatPerfiles().setCvePerfil(Parser.mkLong(forma.getCvePerfil()));
		relPerObj.getId().setCatObjetos(new CatObjetos());
		relPerObj.getId().getCatObjetos().setId(new CatObjetosId());
		if (nuevo)
			relPerObj.getId().getCatObjetos().getId().setCveObjeto(Parser.mkLong(forma.getCboObjeto()));
		else
			relPerObj.getId().getCatObjetos().getId().setCveObjeto(Parser.mkLong(forma.getCveObjeto()));
		return relPerObjExtDAO.findBy(relPerObj);
	}

}
