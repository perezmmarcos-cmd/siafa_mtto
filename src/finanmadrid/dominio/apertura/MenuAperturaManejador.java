package finanmadrid.dominio.apertura;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.Nave;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.forms.apertura.menu.Menu;
import finanmadrid.persistencia.DAO.ProspectosFisicosDAO;
import finanmadrid.persistencia.ext.dao.CatObjetosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.VariantesConfianzaExtDAO;
import finanmadrid.persistencia.ext.dao.VwConsultaAvalesExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperAvalFisicaExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperAvalMoralExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperFisicaExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperMoralExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperOperaExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatObjetos;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwConsultaAvalesId;
import finanmadrid.persistencia.pojo.VwMenuAperAvalFisica;
import finanmadrid.persistencia.pojo.VwMenuAperAvalFisicaId;
import finanmadrid.persistencia.pojo.VwMenuAperAvalMoral;
import finanmadrid.persistencia.pojo.VwMenuAperAvalMoralId;
import finanmadrid.persistencia.pojo.VwMenuAperFisica;
import finanmadrid.persistencia.pojo.VwMenuAperFisicaId;
import finanmadrid.persistencia.pojo.VwMenuAperMoral;
import finanmadrid.persistencia.pojo.VwMenuAperMoralId;
import finanmadrid.persistencia.pojo.VwMenuAperOpera;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class MenuAperturaManejador extends Manejador 
{
	enum TIPO_MENU{MENU,SUBMENU};
	
	private transient ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();
	private transient VwMenuAperFisicaExtDAO vwMenuAperFisicaDAO = new VwMenuAperFisicaExtDAO();
	private transient VwMenuAperOperaExtDAO vwMenuAperOperaDAO = new VwMenuAperOperaExtDAO();
	private transient VwMenuAperMoralExtDAO vwMenuAperMoralDAO = new VwMenuAperMoralExtDAO();
	private transient VwMenuAperAvalFisicaExtDAO vwMenuAperAvalFisicaDAO = new VwMenuAperAvalFisicaExtDAO();
	private transient VwMenuAperAvalMoralExtDAO vwMenuAperAvalMoralDAO = new VwMenuAperAvalMoralExtDAO();
	private transient VwConsultaAvalesExtDAO vwConsultaAvalesDAO = new VwConsultaAvalesExtDAO();
	private transient StatusOperManejador statusOperManejador = new StatusOperManejador();
	private transient final CatObjetosExtDAO codao = new CatObjetosExtDAO();
	
	private Menu menu1 = new Menu();
	private Menu menu2 = new Menu();
	private Menu menu3 = new Menu();
	private Menu menu4 = new Menu();
	private Menu menu5 = new Menu();
	private Menu menu6 = new Menu();
	private Menu menu7 = new Menu();
	private Menu menuP1 = new Menu();
	private Menu menuP2 = new Menu();
	private Menu menuP3 = new Menu();
	private Menu menuP4 = new Menu();
	

	public List<Menu> menuPrincipal(Long idProsOper, Long idPersona, String pageId, String path, String tipo) {
		List<Menu> valores = null;
			if (TipoPersona.FISICA.getId().toString().equals(tipo)) {
				valores = menuPrincipalFisicas(idProsOper, idPersona, pageId, path, tipo);
			} else if (TipoPersona.MORAL.getId().toString().equals(tipo)){
				valores = menuPrincipalMorales(idProsOper, idPersona, pageId, path, tipo);
			}
		return valores;
	}
	
	private List<Menu> menuPrincipalFisicas(Long idProsOper, Long idPersona, String pageId, String path, String tipo){
		List<Menu> valores = new ArrayList<Menu>();
		try {
			mkMenu(path, Nave.Pantallas.PAN_MENU_FIS.getClave()); //cargamenuPrincipalF(path);
			if (idProsOper == null) {
				menuP1.setTag("1");
				menuP2.setTag("1");
				menuP3.setTag("1");				
			} else {
				verificaInfTitularFisica(idProsOper, path);
				verificaFiadorAvalista(idProsOper, path, menuP2);
				verificaDatosOperacion(idProsOper, path, menuP3);
			}
			verificaPrincipal(pageId);
			valores.add(menuP1);
			valores.add(menuP2);
			valores.add(menuP3);
		} catch (Exception e) {
			catalogaError(e);
		}
		return valores;
	}

	private List<Menu> menuPrincipalMorales(Long idProsOper, Long idPersona, String pageId, String path, String tipo)
	{
		List<Menu> valores = new ArrayList<Menu>();
		try {
			mkMenu(path, Nave.Pantallas.PAN_MENU_MORA.getClave());//cargamenuPrincipalM(path);
			if (idProsOper == null) {	
				menuP1.setTag("1");
				menuP2.setTag("1");
				menuP3.setTag("1");
				menuP4.setTag("1");
			} else {
				verificaInfTitularMoral(idProsOper, path);
				verificaInfAccionistas(idProsOper, path);
				verificaFiadorAvalista(idProsOper, path, menuP3);
				verificaDatosOperacion(idProsOper, path, menuP4);
			}
			verificaPrincipal(pageId);
			valores.add(menuP1);
			valores.add(menuP2);
			valores.add(menuP3);
			valores.add(menuP4);

		} catch (Exception e) {
			catalogaError(e);
		}
		return valores;
	}
	
	public List<Menu> subMenuFisica(Long idProsOper, Long idPersona, String path, String pageId) {
		List<Menu> valores = new ArrayList<Menu>();
		try {
			mkSMenu(path, Nave.Pantallas.PAN_MENU_SMAF.getClave());//cargaSubMenuInicialFisica(path);
			verificaTagsFisica(pageId);
			List<VwMenuAperFisica> accesorio = consultaVistaFisica(idProsOper);
			if (accesorio.isEmpty() || accesorio.get(0) == null) {
				menu2.setSeleccionado("2");
				menu3.setSeleccionado("2");
				menu4.setSeleccionado("2");
				menu6.setSeleccionado("2");
				menu7.setSeleccionado("2");
				valores.add(menu1);
				valores.add(menu2);
				valores.add(menu3);
				valores.add(menu4);
				valores.add(menu6);
				valores.add(menu7);
			} else {
				verificaPantallasFisica((VwMenuAperFisica) accesorio.get(0), path);
				menu1.setImagen(path + "/images/paloma.gif");
				valores.add(menu1);
				valores.add(menu2);
				valores.add(menu3);
				valores.add(menu4);
				if (idProsOper != null || idPersona != null) 
				{
					if (getEdoCivil(idProsOper, idPersona).equals("2") || getEdoCivil(idProsOper, idPersona).equals("3")) 
					{
						valores.add(menu5);
					}
				}
				valores.add(menu6);
				valores.add(menu7);
			}
		} catch (Exception e) {
			catalogaError(e);
		}
		return valores;
	}

	public List<Menu> subMenuMoral(Long idProsOper, Long idPersona, String path, String pageId) 
	{
		List<Menu> valores = new ArrayList<Menu>();
		try {
			mkSMenu(path, Nave.Pantallas.PAN_MENU_SMAM.getClave());//cargaSubMenuInicialMoral(path);
			verificaTagsMoral(pageId);
			List<VwMenuAperMoral> accesorio = consultaVistaMoral(idProsOper);
			if (accesorio.isEmpty()) {
				menu2.setSeleccionado("2");
				menu3.setSeleccionado("2");
				menu4.setSeleccionado("2");
				valores.add(menu1);
				valores.add(menu2);
				valores.add(menu3);
				valores.add(menu4);
			} else {
				verificaPantallasMoral(accesorio.get(0), path);
				menu1.setImagen(path + "/images/paloma.gif");
				valores.add(menu1);
				valores.add(menu2);
				valores.add(menu3);
				valores.add(menu4);
			}
		} catch (Exception e) {
			catalogaError(e);
		}
		return valores;
	}

	public List<Menu> subMenuOperacion(Long idProsOper, String path, String pageId) {
		List<Menu> valores = new ArrayList<Menu>();
		//VwMenuAperOpera vwMenuAperOpera = null;
		try {
			mkSMenu(path, Nave.Pantallas.PAN_MENU_SMDO.getClave());//cargaSubMenuInicialOpera(path);
			verificaTagsOperacion(pageId);
			List<VwMenuAperOpera> accesorio = consultaVistaOpera(idProsOper);
			if (accesorio != null && accesorio.size() > 0) {
				//vwMenuAperOpera = (VwMenuAperOpera) accesorio.get(0);
				if (accesorio.get(0) != null) {
					verificaPantallasOperacion(accesorio.get(0), path);
				}
			}
			valores.add(menu1);
			valores.add(menu2);
			valores.add(menu3);
			if (validaConfianza(idProsOper))
				valores.add(menu4);
		} catch (Exception e) {
			catalogaError(e);
		}
		return valores;
	}

	public List<Menu> subMenuFisicaAval(Long idProsOper, Long idPersona, String path, String pageId) {
		List<Menu> valores = new ArrayList<Menu>();
		boolean existe = false;
		VwMenuAperAvalFisica vwMenuAperAvalFisica = null;
		try {
			mkSMenu(path, Nave.Pantallas.PAN_MENU_SMAAF.getClave());//cargaSubMenuInicialFisicaAval(path);
			verificaTagsFisicaAval(pageId);
			if (idPersona != null) {
				List<VwMenuAperAvalFisica> accesorio = consultaVistaAvalFisica(idProsOper, idPersona);
				if (accesorio != null && accesorio.size() > 0) {
					vwMenuAperAvalFisica = (VwMenuAperAvalFisica) accesorio.get(0);
					if (vwMenuAperAvalFisica != null) {
						existe = true;
					}
				}
			}
			if (existe) {
				verificaPantallasFisica(vwMenuAperAvalFisica, path);
				menu1.setImagen(path + "/images/paloma.gif");
				valores.add(menu1);
				valores.add(menu2);
				valores.add(menu3);
				valores.add(menu4);
			} else {
				menu2.setSeleccionado("2");
				menu3.setSeleccionado("2");
				menu4.setSeleccionado("2");
				valores.add(menu1);
				valores.add(menu2);
				valores.add(menu3);
				valores.add(menu4);
			}
		} catch (Exception e) {
			catalogaError(e);
		}
		return valores;
	}

	public List<Menu> subMenuMoralAval(Long idProsOper, Long idPersona, String path, String pageId) {
		List<Menu> valores = new ArrayList<Menu>();
		boolean existe = false;
		VwMenuAperAvalMoral vwMenuAperAvalMoral = null;
		try {
			mkSMenu(path, Nave.Pantallas.PAN_MENU_SMAAM.getClave());//cargaSubMenuInicialMoralAval(path);
			verificaTagsMoralAval(pageId);
			if (idPersona != null) {
				List<VwMenuAperAvalMoral> accesorio = consultaVistaAvalMoral(idProsOper, idPersona);
				if (accesorio != null && accesorio.size() > 0) {
					vwMenuAperAvalMoral = (VwMenuAperAvalMoral) accesorio.get(0);
					if (vwMenuAperAvalMoral != null) {
						existe = true;
					}
				}
			}
			if (existe) {
				verificaPantallasMoral(vwMenuAperAvalMoral, path);
				menu1.setImagen(path + "/images/paloma.gif");
				valores.add(menu1);
				valores.add(menu2);
				valores.add(menu3);
			} else {
				menu2.setSeleccionado("2");
				menu3.setSeleccionado("2");
				valores.add(menu1);
				valores.add(menu2);
				valores.add(menu3);
			}
		} catch (Exception e) {
			catalogaError(e);
		}
		return valores;
	}

	public List<Prospecto> consultaAccesorio(Long idProsOper, Long idRol) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(idProsOper);
		prospecto.getId().getCatRoles().setIdRol(idRol);
		return prospectoExtDAO.findByIdAndRol(prospecto);
	}

	public List<VwMenuAperFisica> consultaVistaFisica(Long idProsOper) {
		if (idProsOper == null)
			return new ArrayList<VwMenuAperFisica>();
		VwMenuAperFisica vwMenuAperFisica = new VwMenuAperFisica();
		vwMenuAperFisica.setId(new VwMenuAperFisicaId());
		vwMenuAperFisica.getId().setIdProsOper(idProsOper);
		return vwMenuAperFisicaDAO.findBy2(vwMenuAperFisica);
	}

	public List<VwMenuAperMoral> consultaVistaMoral(Long idProsOper) {
		if (idProsOper == null)
			return new ArrayList<VwMenuAperMoral>();
		VwMenuAperMoral vwMenuAperMoral = new VwMenuAperMoral();
		vwMenuAperMoral.setId(new VwMenuAperMoralId());
		vwMenuAperMoral.getId().setIdProsOper(idProsOper);
		return vwMenuAperMoralDAO.findBy(vwMenuAperMoral);
	}

	public List<VwMenuAperOpera> consultaVistaOpera(Long idProsOper) 
	{
		if (idProsOper == null)
			return new ArrayList<VwMenuAperOpera>();
		return vwMenuAperOperaDAO.findById(idProsOper);
	}

	public List<VwMenuAperAvalFisica> consultaVistaAvalFisica(Long idProsOper, Long idPersona) {
		if (idProsOper == null)
			return new ArrayList<VwMenuAperAvalFisica>();
		VwMenuAperAvalFisica vwMenuAperAvalFisica = new VwMenuAperAvalFisica();
		vwMenuAperAvalFisica.setId(new VwMenuAperAvalFisicaId());
		vwMenuAperAvalFisica.getId().setIdProsOper(idProsOper);
		vwMenuAperAvalFisica.getId().setIdPersona(idPersona);
		return vwMenuAperAvalFisicaDAO.findBy(vwMenuAperAvalFisica);
	}

	public List<VwMenuAperAvalMoral> consultaVistaAvalMoral(Long idProsOper, Long idPersona) {
		if (idProsOper == null)
			return new ArrayList<VwMenuAperAvalMoral>();
		VwMenuAperAvalMoral vwMenuAperAvalMoral = new VwMenuAperAvalMoral();
		vwMenuAperAvalMoral.setId(new VwMenuAperAvalMoralId());
		vwMenuAperAvalMoral.getId().setIdProsOper(idProsOper);
		vwMenuAperAvalMoral.getId().setIdPersona(idPersona);
		return vwMenuAperAvalMoralDAO.findBy(vwMenuAperAvalMoral);
	}

	private void verificaPrincipal(String pageId) {

		if (pageId.equals("datoGenerales") || pageId.equals("infLaboral") || pageId.equals("infEconomica") || pageId.equals("refPersonales") || pageId.equals("datosConyuge") || pageId.equals("seguroVida") || pageId.equals("cuestionarioBuro") || pageId.equals("datoGeneralesM")
				|| pageId.equals("infEconomicaM") || pageId.equals("refComerciales")) {
			menuP1.setSeleccionado("current");
		} else if (pageId.equals("menuAccionistas")) {
			menuP2.setSeleccionado("current");	
		} else if (pageId.equals("menuAvales") || pageId.equals("datoGeneralesAval") || pageId.equals("infLaboralAval") || pageId.equals("infEconomicaAval") || pageId.equals("datoGeneralesMAval") || pageId.equals("infEconomicaMAval") || pageId.equals("cuestionarioBuroAv")) {
			menuP3.setSeleccionado("current");
		} else if (pageId.equals("documentos") || pageId.equals("datosVehiculo") || pageId.equals("cotizador")) {
			menuP4.setSeleccionado("current");
		}

	}
	private List<Menu> initSMens()
	{
		List<Menu> mns = new ArrayList<Menu>();
		mns.add(menu1);
		mns.add(menu2);
		mns.add(menu3);
		mns.add(menu4);
		mns.add(menu5);
		mns.add(menu6);
		mns.add(menu7);
		return mns;
	}
	private List<Menu> initMens()
	{
		List<Menu> mns = new ArrayList<Menu>();
		mns.add(menuP1);
		mns.add(menuP2);
		mns.add(menuP3);
		mns.add(menuP4);
		return mns;
	}

	private void mkSMenu(String path, Long idScr)
	{
		List<Menu>mns = initSMens();
		List<CatObjetos>msma = codao.findSMAO(idScr);
		for(int i=0; i<msma.size();i++)
		{
			mns.get(i).setDescripcion(msma.get(i).getDescripcion());
			String param[] = msma.get(i).getNombre().split("-");
			mns.get(i).setSeleccionado(param[0]);
			mns.get(i).setTag(param[1]);
			mns.get(i).setLink(path + param[2]);
			mns.get(i).setImagen(path + "/images/tache.gif");
		}
	}
	private void mkMenu(String path, Long idScr)
	{
		List<Menu>mns = initMens();
		List<CatObjetos>msma = codao.findSMAO(idScr);
		for(int i=0; i<msma.size();i++)
		{
			mns.get(i).setDescripcion(msma.get(i).getDescripcion());
			mns.get(i).setLink(path + msma.get(i).getNombre());
			mns.get(i).setImagen(path + "/images/rojo.gif");
			mns.get(i).setSeleccionado("");
			mns.get(i).setTag("0");
		}
	}

	private void verificaPantallasFisica(VwMenuAperFisica vwMenuAperFisica, String path) {
		if (vwMenuAperFisica.getId().getEmp() > 0) {
			menu2.setImagen(path + "/images/paloma.gif");
		}
		if (vwMenuAperFisica.getId().getIfeco() > 0) {
			menu3.setImagen(path + "/images/paloma.gif");
		}
		if (vwMenuAperFisica.getId().getRper() >= 2) {
			menu4.setImagen(path + "/images/paloma.gif");
		}
		if (vwMenuAperFisica.getId().getCony() > 0) {
			menu5.setImagen(path + "/images/paloma.gif");
		}
		if (vwMenuAperFisica.getId().getBene() > 0) {
			menu6.setImagen(path + "/images/paloma.gif");
		}
		if (vwMenuAperFisica.getId().getRburo() > 0) {
			menu7.setImagen(path + "/images/paloma.gif");
		}
	}

	private void verificaPantallasMoral(VwMenuAperMoral vwMenuAperMoral, String path) {
		if (vwMenuAperMoral.getId().getImeco() > 0) {
			menu2.setImagen(path + "/images/paloma.gif");
		}
		if (vwMenuAperMoral.getId().getRcom() >= 3) {
			menu3.setImagen(path + "/images/paloma.gif");
		}
	}

	private void verificaPantallasOperacion(VwMenuAperOpera vwMenuAperOpera, String path) {
		if (vwMenuAperOpera.getId().getDocu() > 0) {
			menu1.setImagen(path + "/images/paloma.gif");
		}
		if (vwMenuAperOpera.getId().getVehi() > 0) {
			menu2.setImagen(path + "/images/paloma.gif");
		}
		if (vwMenuAperOpera.getId().getCoti() > 0) {
			menu3.setImagen(path + "/images/paloma.gif");
		}
		menu4.setImagen(path + "/images/paloma.gif");
	}

	private void verificaPantallasFisica(VwMenuAperAvalFisica vwMenuAperAvalFisica, String path) {
		if (vwMenuAperAvalFisica.getId().getEmp() > 0) {
			menu2.setImagen(path + "/images/paloma.gif");
		}
		if (vwMenuAperAvalFisica.getId().getIfeco() > 0) {
			menu3.setImagen(path + "/images/paloma.gif");
		}
		if (vwMenuAperAvalFisica.getId().getRburo() > 0) {
			menu4.setImagen(path + "/images/paloma.gif");
		}
	}

	private void verificaPantallasMoral(VwMenuAperAvalMoral vwMenuAperAvalMoral, String path) {
		if (vwMenuAperAvalMoral.getId().getIfecm() > 0) {
			menu2.setImagen(path + "/images/paloma.gif");
			menu2.setTag("u");
		}
	}

	private void verificaTagsFisica(String pagId) {
		if (pagId.equals("datoGenerales"))
			menu1.setSeleccionado("1");
		else if (pagId.equals("infLaboral"))
			menu2.setSeleccionado("1");
		else if (pagId.equals("infEconomica"))
			menu3.setSeleccionado("1");
		else if (pagId.equals("refPersonales"))
			menu4.setSeleccionado("1");
		else if (pagId.equals("datosConyuge"))
			menu5.setSeleccionado("1");
		else if (pagId.equals("seguroVida"))
			menu6.setSeleccionado("1");
		else if (pagId.equals("cuestionarioBuro"))
			menu7.setSeleccionado("1");
	}

	private void verificaTagsMoral(String pagId) {
		if (pagId.equals("datoGeneralesM"))
			menu1.setSeleccionado("1");
		else if (pagId.equals("infEconomicaM"))
			menu2.setSeleccionado("1");
		else if (pagId.equals("refComerciales"))
			menu3.setSeleccionado("1");
	}

	private void verificaTagsOperacion(String pagId) {
		if (pagId.equals("documentos"))
			menu1.setSeleccionado("1");
		else if (pagId.equals("datosVehiculo"))
			menu2.setSeleccionado("1");
		else if (pagId.equals("cotizador"))
			menu3.setSeleccionado("1");
	}

	private void verificaTagsFisicaAval(String pagId) {
		if (pagId.equals("datoGeneralesAval"))
			menu1.setSeleccionado("1");
		else if (pagId.equals("infLaboralAval"))
			menu2.setSeleccionado("1");
		else if (pagId.equals("infEconomicaAval"))
			menu3.setSeleccionado("1");
		else if (pagId.equals("cuestionarioBuroAv"))
			menu4.setSeleccionado("1");
	}

	private void verificaTagsMoralAval(String pagId) {
		if (pagId.equals("datoGeneralesMAval"))
			menu1.setSeleccionado("1");
		else if (pagId.equals("infEconomicaMAval"))
			menu2.setSeleccionado("1");
	}

	public String getEdoCivil(Long idProsOper, Long idPersona) {
		String cve_edo_civil = "";
		ProspectosFisicosDAO prospectosFisicosDAO = new ProspectosFisicosDAO();
		ProspectosFisicos prospectosFisicos = new ProspectosFisicos();
		List<Prospecto> accesorio = verificaAccesorio(idProsOper, idPersona, new Long("4"));
		if (accesorio != null && accesorio.size() > 0) 
		{
			prospectosFisicos = prospectosFisicosDAO.findById2(accesorio.get(0).getId().getIdAccesorio());
			cve_edo_civil = prospectosFisicos.getCatEstadosCivil().getCveEdoCivil().toString();
		}
		return cve_edo_civil;
	}

	public List<Prospecto> verificaAccesorio(Long idProsOper, Long idPersona, Long tipoAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(idProsOper);
		prospecto.getId().setIdPersona(idPersona);
		prospecto.setStatusActivo("S");

		return prospectoExtDAO.findByActAcc2(prospecto);
	}

	private void verificaInfTitularFisica(Long idProsOper, String path) {		
		if (statusOperManejador.verificaInfTitularFisica(idProsOper)) {
			menuP1.setImagen(path + "/images/verde.gif");
		}
	}

	private void verificaInfTitularMoral(Long idProsOper, String path) {
		if (statusOperManejador.verificaInfTitularMoral(idProsOper)) {
			menuP1.setImagen(path + "/images/verde.gif");
		}
	}
	
	/**
	 * Verifica que el número mínimo de accionistas agregados se ha cumplido
	 * 
	 * @param idProsOper
	 * @param path
	 * @author amarroquin
	 */
	private void verificaInfAccionistas(Long idProsOper, String path) {
		try {
			if (statusOperManejador.verificaInfAccionistas(idProsOper)) {
				menuP2.setImagen(path + "/images/verde.gif");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
 	}
	
	/**
	 * Verifica que el número mínimo de avales se hayan agregago, para que sea aceptada la solicitud.
	 * 
	 * @param idProsOper
	 * @param path
	 */
	private void verificaFiadorAvalista(Long idProsOper, String path, Menu menu) {
		if (statusOperManejador.verificaFiadorAvalista(idProsOper)) {
			menu.setImagen(path + "/images/verde.gif");
		} 
	}
	
	/**
	 * Verifica que los datos de la operacion esten completos, en caso afirmativo asigna verde.gif a menuP4
	 * 
	 * @param idProsOper
	 * @param path
	 */
	private void verificaDatosOperacion(Long idProsOper, String path, Menu menu) {
		if (statusOperManejador.verificaDatosOperacion(idProsOper)) {
			menu.setImagen(path + "/images/verde.gif");
		}
	}
	
	public List<VwConsultaAvales> ConsultaAvales(Long idProsOper) {
		List<VwConsultaAvales> result = null;
		VwConsultaAvales vwConsultaAvales = new VwConsultaAvales();
		vwConsultaAvales.setId(new VwConsultaAvalesId());
		vwConsultaAvales.getId().setIdProsOper(idProsOper);
		result = vwConsultaAvalesDAO.findBy(vwConsultaAvales);
		return result;
	}

	private boolean validaConfianza(Long idProsOper) 
	{
		VwProsVehiculoCotizacion vwProsVehCot = new VwProsVehiculoCotizacion();
		VwProsVehiculoCotizacionExtDAO vwProsVehCotDAO = new VwProsVehiculoCotizacionExtDAO();
		VariantesConfianzaExtDAO variantesDAO = new VariantesConfianzaExtDAO();
		vwProsVehCot.setIdProsOper(idProsOper);
		List<VwProsVehiculoCotizacion> lstVehiculos = vwProsVehCotDAO.findBy2(vwProsVehCot);
		if (lstVehiculos != null && lstVehiculos.size() > 0 && ((VwProsVehiculoCotizacion) lstVehiculos.get(0)).getCotizaciones() != null) {
			if (variantesDAO.findById2(((VwProsVehiculoCotizacion) lstVehiculos.get(0)).getCotizaciones().getIdCotizacion()) != null)
				return true;
		}
		return false;
	}

}
