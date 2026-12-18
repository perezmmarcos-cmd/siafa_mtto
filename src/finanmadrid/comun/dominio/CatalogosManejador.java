package finanmadrid.comun.dominio;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.apache.struts.util.LabelValueBean;
import org.hibernate.criterion.Order;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.DAO.CatActividadesDAO;
import finanmadrid.persistencia.DAO.CatCanalesDAO;
import finanmadrid.persistencia.DAO.CatCiudadesDAO;
import finanmadrid.persistencia.DAO.CatCompaniasDAO;
import finanmadrid.persistencia.DAO.CatEstadosDAO;
import finanmadrid.persistencia.DAO.CatGruposDAO;
import finanmadrid.persistencia.DAO.CatNivel1DAO;
import finanmadrid.persistencia.DAO.CatPaisesDAO;
import finanmadrid.persistencia.DAO.CatPerfilesDAO;
import finanmadrid.persistencia.DAO.CatRelacionesComercialesDAO;
import finanmadrid.persistencia.DAO.CatSeguimientoCobranzaDAO;
import finanmadrid.persistencia.DAO.CatStatusUsuarioDAO;
import finanmadrid.persistencia.DAO.CatTipoAplicacionCobroDAO;
import finanmadrid.persistencia.DAO.CatTipoTelefonosDAO;
import finanmadrid.persistencia.DAO.CatTiposBanxicoDAO;
import finanmadrid.persistencia.DAO.CatTiposCalleDAO;
import finanmadrid.persistencia.DAO.CatTiposContratoDAO;
import finanmadrid.persistencia.DAO.CatUsuariosDAO;
import finanmadrid.persistencia.DAO.CatalogosDAO;
import finanmadrid.persistencia.DAO.CpDAO;
import finanmadrid.persistencia.DAO.DomiciliosDAO;
import finanmadrid.persistencia.DAO.EmpleosDAO;
import finanmadrid.persistencia.DAO.EmpresasCarteraDAO;
import finanmadrid.persistencia.DAO.FisicasDAO;
import finanmadrid.persistencia.DAO.InfEconomicaMoralDAO;
import finanmadrid.persistencia.DAO.MoralesDAO;
import finanmadrid.persistencia.DAO.ProspectoOperacionesDAO;
import finanmadrid.persistencia.ext.dao.CatBancosExtDAO;
import finanmadrid.persistencia.ext.dao.CatClavesBanxicoExtDAO;
import finanmadrid.persistencia.ext.dao.CatDocumentosExtDAO;
import finanmadrid.persistencia.ext.dao.CatModulosExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel1ExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel2ExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel3ExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel4ExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel5ExtDAO;
import finanmadrid.persistencia.ext.dao.CatObjetosExtDAO;
import finanmadrid.persistencia.ext.dao.CatPantallasExtDAO;
import finanmadrid.persistencia.ext.dao.CatProfesionesExtDAO;
import finanmadrid.persistencia.ext.dao.CatSistemasExtDAO;
import finanmadrid.persistencia.ext.dao.CatTarifasExtDAO;
import finanmadrid.persistencia.ext.dao.CatTipoAplicacionCobroExtDAO;
import finanmadrid.persistencia.ext.dao.CatTiposCobroExtDAO;
import finanmadrid.persistencia.ext.dao.CatTiposCuentaExtDAO;
import finanmadrid.persistencia.ext.dao.DatosPerNivelesExtDAO;
import finanmadrid.persistencia.ext.dao.ParentescosExtDAO;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatActividades;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.CatCompanias;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.CatDocumentosId;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatGrupos;
import finanmadrid.persistencia.pojo.CatModulos;
import finanmadrid.persistencia.pojo.CatModulosId;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatNivel2;
import finanmadrid.persistencia.pojo.CatNivel3;
import finanmadrid.persistencia.pojo.CatNivel4;
import finanmadrid.persistencia.pojo.CatNivel5;
import finanmadrid.persistencia.pojo.CatObjetos;
import finanmadrid.persistencia.pojo.CatObjetosId;
import finanmadrid.persistencia.pojo.CatPaises;
import finanmadrid.persistencia.pojo.CatPantallas;
import finanmadrid.persistencia.pojo.CatPantallasId;
import finanmadrid.persistencia.pojo.CatParentescos;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatProfesiones;
import finanmadrid.persistencia.pojo.CatRelacionesComerciales;
import finanmadrid.persistencia.pojo.CatSeguimientoCobranza;
import finanmadrid.persistencia.pojo.CatSistemas;
import finanmadrid.persistencia.pojo.CatStatusUsuario;
import finanmadrid.persistencia.pojo.CatTipoAplicacionCobro;
import finanmadrid.persistencia.pojo.CatTipoDocumentos;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTipoVehiculo;
import finanmadrid.persistencia.pojo.CatTiposBanxico;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.CatTiposCobro;
import finanmadrid.persistencia.pojo.CatTiposContrato;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.FmatFtEmpleoInegi;
import finanmadrid.persistencia.pojo.FmatfTCatActividadEcoCnbv;
import finanmadrid.persistencia.pojo.FmatfTCatClienteEmpleado;
import finanmadrid.persistencia.pojo.FmatfTCatOrigenRecursos;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatRangoEmpleados;
import finanmadrid.persistencia.pojo.FmatfTCatRegimenFiscal;
import finanmadrid.persistencia.pojo.FmatfTCatSectorEmpresa;
import finanmadrid.persistencia.pojo.FmatfTCatSesionAbierta;
import finanmadrid.persistencia.pojo.FmatfTCatTipoOrganizacion;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.FmatfTCatUsoCfdi;
import finanmadrid.persistencia.pojo.tarifas.CatCanales;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;

/**
 * 
 * @author Vieja escuela
 * 
 * 
 * @Deprecated
 * 
 * Utilizar catalogoService (instanciado por Spring)
 */
@SuppressWarnings("unchecked")
public class CatalogosManejador extends Manejador {

	private CatalogosDAO catalogosDAO = new CatalogosDAO();


	public List<NombreValor> cartesCobra() throws FinanMadridException {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		List<Cartera> ecs = (List<Cartera>) catalogosDAO.findCatalog(Cartera.class);
		for (Cartera ec : ecs) {
			listaDatos.add(new NombreValor(ec.getDescripcion(), ec.getIdCartera() + ""));
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;

	}

//	public List<NombreValor> respCobra() {
//		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
//		CatRespuestaClienteDAO crcdao = new CatRespuestaClienteDAO();
//		List<CatRespuestaCliente> rcs = crcdao.findAll();
//		for (CatRespuestaCliente rc : rcs) {
//			if(SiafaConstantes.ACTIVO.equals(rc.getEstatusConcepto())){
//				listaDatos.add(new NombreValor(rc.getDescripcion(), rc.getIdRespCliente() + ""));
//			}
//		}
//		Parser.orderLNV(listaDatos);
//		return listaDatos;
//	}

//	public List<NombreValor> segsCobra(Long cvePerfil) {
//		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
//		CatSeguimientoCobranzaDAO cscdao = new CatSeguimientoCobranzaDAO();
//		
//		List<CatSeguimientoCobranza> scs = cscdao.findAll();
//		for (CatSeguimientoCobranza sc : scs) {
//			listaDatos.add(new NombreValor(sc.getDescripcion(), sc.getIdSeguimiento() + ""));
//		}
//		if(new Long(SiafaConstantes.GERENTE_COBRANZA).equals(cvePerfil) || new Long(SiafaConstantes.SUPERVISOR_COBRANZA).equals(cvePerfil)){
//			System.out.println("Facultado Para condonar..");
//		}else{
//			listaDatos.remove(19);
//			listaDatos.remove(18);
//		}
//		
//		
//		Parser.orderLNV(listaDatos);
//		return listaDatos;
//	}

	public List<NombreValor> segsActCobra(Short idAct) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatSeguimientoCobranzaDAO cadao = new CatSeguimientoCobranzaDAO();
		List<CatSeguimientoCobranza> scs = cadao.findByProperty("catActividadCobranza.idActividad", idAct);
		for (CatSeguimientoCobranza sc : scs) {
			listaDatos.add(new NombreValor(sc.getDescripcion(), sc.getIdSeguimiento() + ""));
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	}

	public List<NombreValor> empsCobra() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		EmpresasCarteraDAO ecdao = new EmpresasCarteraDAO();
		List<EmpresasCartera> ecs = ecdao.findAll();
		for (EmpresasCartera ec : ecs) {
			listaDatos.add(new NombreValor(ec.getNombre(), ec.getIdEmpresaCartera() + ""));
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;

	}

	public List<ClaveDescripcion> catTiposFRamo(List<CatTipoVehiculo> tvs) {
		List<ClaveDescripcion> listaDatos = new ArrayList<ClaveDescripcion>();
		for (CatTipoVehiculo tv : tvs) {
			listaDatos.add(new ClaveDescripcion(tv.getCveTipoVehiculo(), tv.getDescripcion()));
		}
//		Parser.orderLNV(listaDatos);
		return listaDatos;
	}

	public List<NombreValor> lstStatusUsuario() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatStatusUsuarioDAO catStatusUsuario = new CatStatusUsuarioDAO();
		List<CatStatusUsuario> listaDato = catStatusUsuario.findAll();
		for (CatStatusUsuario element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getCveStatusUsuario() + ""));
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	}

	public List<NombreValor> lstTarifaVigentes() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatTarifasExtDAO catTarifasDAO = new CatTarifasExtDAO();
		List<CatTarifas> listaDato = catTarifasDAO.findVigentes();
		for (CatTarifas element : listaDato) {
			listaDatos.add(new NombreValor(element.getNombre(), element.getCveTarifa()));
		}
		return listaDatos;
	}

	public List<NombreValor> lstGrupo() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatGruposDAO grupoDAO = new CatGruposDAO();
		List<CatGrupos> listaDato = grupoDAO.findAll();
		listaDatos.add(new NombreValor("Seleccione Grupo", ""));
		for (CatGrupos element : listaDato)

		{
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getIdGrupo()));
		}
		return listaDatos;
	}
	
	public List<NombreValor> tipoSesionList() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatUsuariosDAO lista = new CatUsuariosDAO();
		List<FmatfTCatSesionAbierta> listaDato = lista.findAllCatSesionAbierta();
		for (FmatfTCatSesionAbierta element : listaDato){
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getIdSesionAbierta()));
		}
		return listaDatos;
	}

	public List<NombreValor> lstNivel2byPropertyIn(String propertyName, Collection<?> restricciones) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatNivel2ExtDAO catNivel2ExtDAO = new CatNivel2ExtDAO();
		List<CatNivel2> listaDato = catNivel2ExtDAO.findCollectionIn(propertyName, restricciones);
		listaDatos.add(new NombreValor("Seleccione ... ", ""));
		for (CatNivel2 element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getId().getIdNivel2().toString()));
		}

		return listaDatos;
	}

	public List<NombreValor> lstNivel3byPropertyIn(String propertyName, Collection<?> restricciones) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatNivel3ExtDAO catNivel3ExtDAO = new CatNivel3ExtDAO();
		List<CatNivel3> listaDato = catNivel3ExtDAO.findCollectionIn(propertyName, restricciones);
		listaDatos.add(new NombreValor("Seleccione ... ", ""));
		for (CatNivel3 element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getId().getIdNivel3().toString()));
		}

		return listaDatos;
	}

	public List<NombreValor> lstNivel4byPropertyIn(String propertyName, Collection<?> restricciones) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatNivel4ExtDAO catNivel4ExtDAO = new CatNivel4ExtDAO();
		List<CatNivel4> listaDato = catNivel4ExtDAO.findCollectionIn(propertyName, restricciones);
		listaDatos.add(new NombreValor("Seleccione ... ", ""));
		for (CatNivel4 element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getId().getIdNivel4().toString()));
		}

		return listaDatos;
	}

	public List<NombreValor> lstNivel5byPropertyIn(String propertyName, Collection<?> restricciones) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatNivel5ExtDAO catNivel5ExtDAO = new CatNivel5ExtDAO();
		List<CatNivel5> listaDato = catNivel5ExtDAO.findCollectionIn(propertyName, restricciones);
		listaDatos.add(new NombreValor("Seleccione ... ", ""));
		for (CatNivel5 element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getId().getIdNivel5().toString()));
		}

		return listaDatos;
	}

	public List<NombreValor> lstPais() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatPaisesDAO catPaisesDAO = new CatPaisesDAO();
		List<CatPaises> listaDato = catPaisesDAO.findAll();
		for (CatPaises element : listaDato)

		{
			listaDatos.add(new NombreValor(element.getDescripcion(), Long.toString(element.getIdPais())));
		}
		return listaDatos;
	}

	public List<NombreValor> lstCompania() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatCompaniasDAO catCompaniasDAO = new CatCompaniasDAO();
		List<CatCompanias> listaDato = catCompaniasDAO.findAll();
		for (CatCompanias element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), Long.toString(element.getId().getIdCompania())));
		}
		return listaDatos;
	}

	public List<NombreValor> lstNivel1() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatNivel1DAO catNivel1DAO = new CatNivel1DAO();
		List<CatNivel1> listaDato = catNivel1DAO.findAll();
		listaDatos.add(new NombreValor("Seleccione...", ""));
		for (CatNivel1 element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), Long.toString(element.getId().getIdNivel1())));
		}
		return listaDatos;
	}

	public List<NombreValor> lstObjbyPropertyIn(Long cvePantalla) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatObjetos findp = new CatObjetos();
		findp.setId(new CatObjetosId());
		findp.getId().setCatPantallas(new CatPantallas());
		findp.getId().getCatPantallas().setId(new CatPantallasId());
		findp.getId().getCatPantallas().getId().setCvePantalla(cvePantalla);

		CatObjetosExtDAO catObjetosExtDAO = new CatObjetosExtDAO();
		List<CatObjetos> listaDato = catObjetosExtDAO.findBy(findp);
		for (CatObjetos element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getId().getCveObjeto().toString()));
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	}

	public List<NombreValor> lstObjbyPantalla(Long cvePantalla) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatObjetos findp = new CatObjetos();
		findp.setId(new CatObjetosId());
		findp.getId().setCatPantallas(new CatPantallas());
		findp.getId().getCatPantallas().setId(new CatPantallasId());
		findp.getId().getCatPantallas().getId().setCvePantalla(cvePantalla);

		CatObjetosExtDAO catObjetosExtDAO = new CatObjetosExtDAO();
		List<CatObjetos> listaDato = catObjetosExtDAO.findBy(findp);
		for (CatObjetos element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getId().getCveObjeto().toString()));
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	}

	public List<NombreValor> lstPantbyPropertyIn(Long cveModulo) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatPantallas find = new CatPantallas();
		find.setId(new CatPantallasId());
		find.getId().setCatModulos(new CatModulos());
		find.getId().getCatModulos().setId(new CatModulosId());
		find.getId().getCatModulos().getId().setCveModulo(cveModulo);

		CatPantallasExtDAO catPantallasExtDAO = new CatPantallasExtDAO();
		List<CatPantallas> listaDato = catPantallasExtDAO.findBy(find);
		for (CatPantallas element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getId().getCvePantalla().toString()));

		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	}

	public List<NombreValor> lstModulo(CatModulos find) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatModulosExtDAO catModulosExtDAO = new CatModulosExtDAO();
		List<CatModulos> listaDato = catModulosExtDAO.findBy(find);
		for (CatModulos element : listaDato) {
			listaDatos.add(new NombreValor(element.getNombre(), Long.toString(element.getId().getCveModulo())));
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	}

	public List<NombreValor> lstTiposDomicilios() {
		List<NombreValor> listaTiposDomicilios = new ArrayList<NombreValor>();
		DomiciliosDAO listaTiposDomiciliosDAO = new DomiciliosDAO();
		List<FmatfTCatTiposDomicilios> listaDato = listaTiposDomiciliosDAO.findTiposDomicilio();
		for (FmatfTCatTiposDomicilios element : listaDato) {
			listaTiposDomicilios.add(new NombreValor(element.getDescripcion(), element.getIdTiposDomicilios()));
		}
		return listaTiposDomicilios;
	}

	public List<NombreValor> lstTiposTel() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatTipoTelefonosDAO catTipoTelefonosDAO = new CatTipoTelefonosDAO();
		List<CatTipoTelefonos> listaDato = catTipoTelefonosDAO.findAll();
		listaDatos.add(new NombreValor("Seleccione...", ""));
		for (CatTipoTelefonos element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getCveTipoTelefono()));
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	}
	
	

	public List<NombreValor> lstTiposCalles() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatTiposCalleDAO catTiposCalleDAO = new CatTiposCalleDAO();
		List<CatTiposCalle> listaDato = catTiposCalleDAO.findAll();
		listaDatos.add(new NombreValor("Seleccione...", ""));
		for (CatTiposCalle element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), Long.toString(element.getCveTipoCalle())));
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	}

	public List<NombreValor> lstCanales() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatCanalesDAO catCanalesDAO = new CatCanalesDAO();
		List<CatCanales> listaDato = catCanalesDAO.findAll();
		listaDatos.add(new NombreValor("Seleccione...", ""));
		for (CatCanales element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), Long.toString(element.getCveCanal())));
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	}


	public String mkDatos(CatNivel5 nv) {
		DatosPerNivelesExtDAO dpnDAO = new DatosPerNivelesExtDAO();
		try {
			DatosPerNiveles dpn = new DatosPerNiveles();
			dpn.setCatNivel1(nv.getId().getCatNivel4().getId().getCatNivel3().getId().getCatNivel2().getId().getCatNivel1());
			dpn.setCatNivel2(nv.getId().getCatNivel4().getId().getCatNivel3().getId().getCatNivel2());
			dpn.setCatNivel3(nv.getId().getCatNivel4().getId().getCatNivel3());
			dpn.setCatNivel4(nv.getId().getCatNivel4());
			dpn.setCatNivel5(nv);
			return Decora.getFullName(dpnDAO.findByNv(dpn));
		} catch (Exception e) {
			catalogaError(e);
		}
		return "";
	}

	public String mkDatos(CatNivel4 nv) {
		DatosPerNivelesExtDAO dpnDAO = new DatosPerNivelesExtDAO();
		try {
			DatosPerNiveles dpn = new DatosPerNiveles();
			dpn.setCatNivel1(nv.getId().getCatNivel3().getId().getCatNivel2().getId().getCatNivel1());
			dpn.setCatNivel2(nv.getId().getCatNivel3().getId().getCatNivel2());
			dpn.setCatNivel3(nv.getId().getCatNivel3());
			dpn.setCatNivel4(nv);
			dpn.setCatNivel5(null);
			return Decora.getFullName(dpnDAO.findByNv(dpn));
		} catch (Exception e) {
			catalogaError(e);
		}
		return "";
	}

	public String mkDatos(CatNivel3 nv) {
		DatosPerNivelesExtDAO dpnDAO = new DatosPerNivelesExtDAO();
		try {
			DatosPerNiveles dpn = new DatosPerNiveles();
			dpn.setCatNivel1(nv.getId().getCatNivel2().getId().getCatNivel1());
			dpn.setCatNivel2(nv.getId().getCatNivel2());
			dpn.setCatNivel3(nv);
			dpn.setCatNivel4(null);
			dpn.setCatNivel5(null);
			return Decora.getFullName(dpnDAO.findByNv(dpn));
		} catch (Exception e) {
			catalogaError(e);
		}
		return "";
	}

	public String mkDatos(CatNivel2 nv) {
		DatosPerNivelesExtDAO dpnDAO = new DatosPerNivelesExtDAO();
		try {
			DatosPerNiveles dpn = new DatosPerNiveles();
			dpn.setCatNivel1(nv.getId().getCatNivel1());
			dpn.setCatNivel2(nv);
			dpn.setCatNivel3(null);
			dpn.setCatNivel4(null);
			dpn.setCatNivel5(null);
			return Decora.getFullName(dpnDAO.findByNv(dpn));
		} catch (Exception e) {
			catalogaError(e);
		}
		return "";
	}

	public String mkDatos(CatNivel1 nv) {
		DatosPerNivelesExtDAO dpnDAO = new DatosPerNivelesExtDAO();
		try {
			DatosPerNiveles dpn = new DatosPerNiveles();
			dpn.setCatNivel1(nv);
			dpn.setCatNivel2(null);
			dpn.setCatNivel3(null);
			dpn.setCatNivel4(null);
			dpn.setCatNivel5(null);
			return Decora.getFullName(dpnDAO.findByNv(dpn));
		} catch (Exception e) {
			catalogaError(e);
		}
		return "";
	}

	public List<NombreValor> mkNvl1(DatosPerNiveles datos) {
		List<NombreValor> lsNivel = new ArrayList<NombreValor>();
		CatNivel1ExtDAO cn1DAO = new CatNivel1ExtDAO();
		List<CatNivel1> lsDB = cn1DAO.findBy(datos.getCatNivel1());
		for (CatNivel1 nv : lsDB) {
			String cade = mkDatos(nv);
			if (Parser.isCad(cade))
				lsNivel.add(new NombreValor(cade, nv.getId().getIdNivel1().toString()));
		}
		Parser.orderLNV(lsNivel);
		return lsNivel;
	}

	public List<NombreValor> mkTpCalles() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		CatTiposCalleDAO tpCalleDAO = new CatTiposCalleDAO();
		List<CatTiposCalle> lisTpCalles = tpCalleDAO.findAll();
		for (CatTiposCalle tpCalle : lisTpCalles) {
			listaRet.add(new NombreValor(tpCalle.getDescripcion(), tpCalle.getCveTipoCalle().toString()));
		}
		return listaRet;
	}

	public List<NombreValor> mkTpTelefonos() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		CatTipoTelefonosDAO tpTelDAO = new CatTipoTelefonosDAO();
		List<CatTipoTelefonos> lisTpTel = tpTelDAO.findAll();
		for (CatTipoTelefonos tpTel : lisTpTel) {
			listaRet.add(new NombreValor(tpTel.getDescripcion(), tpTel.getCveTipoTelefono().toString()));
		}
		Parser.orderLNV(listaRet);
		return listaRet;
	}

	public List<ClaveDescripcion> mkTpCta() {
		List<ClaveDescripcion> listaTiposCta = new ArrayList<ClaveDescripcion>();
		CatTiposCuentaExtDAO tpCtaDAO = new CatTiposCuentaExtDAO();
		List<CatTiposCuenta> lisTiposCta = tpCtaDAO.findAll();
		//List<CatTiposCuenta> lisTiposCta = tpCtaDAO.findByProperty("activa", "S");
		for (CatTiposCuenta tpCta : lisTiposCta) {
			listaTiposCta.add(new ClaveDescripcion(tpCta.getCveTipoCuenta(), tpCta.getDescripcion()));
		}
//		Parser.orderLNV(listaTiposCta);
		return listaTiposCta;
	}

	public List<NombreValor> mkEdo() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		List<CatEstados> edos = (new CatEstadosDAO()).findAll();
		// listaRet.add(new NombreValor("Seleccione Estado",""));
		for (CatEstados edo : edos)// .size(); i++)
		{
			// CatEstados edo = (CatEstados) edos.get(i);
			listaRet.add(new NombreValor(edo.getDescripcion(), edo.getCveEstado().toString()));
		}
		Parser.orderLNV(listaRet);
		return listaRet;
	}

	public List<NombreValor> mkActivs() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		CatActividadesDAO actDAO = new CatActividadesDAO();
		List<CatActividades> listaActs = actDAO.findAll();
		for (CatActividades catActs : listaActs) {
			listaRet.add(new NombreValor(catActs.getDescripcion(), catActs.getCveActividad().toString()));
		}
		Parser.orderLNV(listaRet);
		return listaRet;
	}

	public List<NombreValor> mkContras() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		CatTiposContratoDAO catContraDAO = new CatTiposContratoDAO();
		List<CatTiposContrato> listaContra = catContraDAO.findAll();
		for (CatTiposContrato catContra : listaContra) {
			listaRet.add(new NombreValor(catContra.getDescripcion(), catContra.getCveContrato().toString()));
		}
		Parser.orderLNV(listaRet, true);
		return listaRet;
	}

	public List<NombreValor> mkCalles() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		CatTiposCalleDAO catCallesDAO = new CatTiposCalleDAO();
		List<CatTiposCalle> listaCalles = catCallesDAO.findAll();
		for (int i = 0; listaCalles != null && i < listaCalles.size(); i++) {
			CatTiposCalle catCalle = (CatTiposCalle) listaCalles.get(i);
			listaRet.add(new NombreValor(catCalle.getDescripcion(), catCalle.getCveTipoCalle().toString()));
		}
		Parser.orderLNV(listaRet, true);
		return listaRet;
	}
	
	public List<NombreValor> mkRegimenFiscalMoral() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		MoralesDAO catCallesDAO = new MoralesDAO();
		List<FmatfTCatRegimenFiscal> listaMorales = catCallesDAO.findAllRegimenFiscalMoral();
		for (int i = 0; listaMorales != null && i < listaMorales.size(); i++) {
			if(listaMorales.get(i).getClasificaMoral() != null){
				FmatfTCatRegimenFiscal catCalle = (FmatfTCatRegimenFiscal) listaMorales.get(i);
				listaRet.add(new NombreValor(catCalle.getDescripcion(), catCalle.getIdRegimenFiscal().toString()));
		    }
			
		}
		Parser.orderLNV(listaRet, true);
		return listaRet;
	}
	
	public List<NombreValor> mkRegimenFiscalFisica() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		FisicasDAO catCallesDAO = new FisicasDAO();
		List<FmatfTCatRegimenFiscal> listaFisicas = catCallesDAO.findAllRegimenFiscalFisica();
		for (int i = 0; listaFisicas != null && i < listaFisicas.size(); i++) {
			if(listaFisicas.get(i).getClasificaFisico() != null){
				FmatfTCatRegimenFiscal catCalle = (FmatfTCatRegimenFiscal) listaFisicas.get(i);
				listaRet.add(new NombreValor(catCalle.getDescripcion(), catCalle.getIdRegimenFiscal().toString()));
			}
		}
		
		
		Parser.orderLNV(listaRet, true);
		return listaRet;
	}
	
//	public List<NombreValor> mkRegimenCapital() {
//		List<NombreValor> listaRet = new ArrayList<NombreValor>();
//
//		MoralesDAO catCallesDAO = new MoralesDAO();
//		List<FmatfTCatRegimenCapital> listaMorales = catCallesDAO.findAllRegimenCapitalMoral();
//		for (int i = 0; listaMorales != null && i < listaMorales.size(); i++) {
//			FmatfTCatRegimenCapital catCalle = (FmatfTCatRegimenCapital) listaMorales.get(i);
//			listaRet.add(new NombreValor(catCalle.getDescripcion(), catCalle.getIdRegimenCapital().toString()));
//		}
//		Parser.orderLNV(listaRet, true);
//		return listaRet;
//	}
	
	public List<NombreValor> mkUsoCfdi() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		MoralesDAO catCallesDAO = new MoralesDAO();
		List<FmatfTCatUsoCfdi> listaMorales = catCallesDAO.findAllUsoCfdiMoral();
		for (int i = 0; listaMorales != null && i < listaMorales.size(); i++) {
			FmatfTCatUsoCfdi catCalle = (FmatfTCatUsoCfdi) listaMorales.get(i);
			listaRet.add(new NombreValor(catCalle.getDescripcion(), catCalle.getIdUsoCfdi().toString()));
		}
		Parser.orderLNV(listaRet, true);
		return listaRet;
	}

	public List<NombreValor> mkListTp(int tp, int person) {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		CatDocumentos doc = new CatDocumentos();
		doc.setId(new CatDocumentosId());
		doc.getId().setCatPersonas(new CatPersonas());
		doc.getId().getCatPersonas().setTipoPersona(new Long(person));
		doc.getId().setCatTipoDocumentos(new CatTipoDocumentos());
		doc.getId().getCatTipoDocumentos().setTipoDocumento(new Long(tp));
		CatDocumentosExtDAO docDAO = new CatDocumentosExtDAO();
		List<CatDocumentos> listaDoc = docDAO.findByPT(doc);
		for (int i = 0; listaDoc != null && i < listaDoc.size(); i++) {
			CatDocumentos tpDoc = (CatDocumentos) listaDoc.get(i);
			listaRet.add(new NombreValor(tpDoc.getDescripcion(), tpDoc.getId().getIdDocumento().toString()));
		}
		return listaRet;
	}

	public List<NombreValor> mkTelefonos() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		CatTipoTelefonosDAO catTipoTelefonosDAO = new CatTipoTelefonosDAO();
		List<CatTipoTelefonos> listaTelefonos = catTipoTelefonosDAO.findAll();
		for (int i = 0; listaTelefonos != null && i < listaTelefonos.size(); i++) {
			listaRet.add(new NombreValor(listaTelefonos.get(i).getDescripcion(), listaTelefonos.get(i).getCveTipoTelefono().toString()));
		}
		Parser.orderLNV(listaRet);
		return listaRet;
	}

	public List<NombreValor> mkTelefono(Long CveTelefono) {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		CatTipoTelefonosDAO catTipoTelefonosDAO = new CatTipoTelefonosDAO();
		CatTipoTelefonos catTipoTelefonos = catTipoTelefonosDAO.findById(CveTelefono);
		listaRet.add(new NombreValor(catTipoTelefonos.getDescripcion(), catTipoTelefonos.getCveTipoTelefono().toString()));
		Parser.orderLNV(listaRet);
		return listaRet;
	}

	public List<NombreValor> mkParentescos(String restriccion) {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		ParentescosExtDAO parentescosDAO = new ParentescosExtDAO();
		List<CatParentescos> listaParentescos = parentescosDAO.findAll(restriccion);
		for (int i = 0; listaParentescos != null && i < listaParentescos.size(); i++) {
			CatParentescos parentescos = listaParentescos.get(i);
			listaRet.add(new NombreValor(parentescos.getDescripcion(), parentescos.getCveParentesco().toString()));
		}
		Parser.orderLNV(listaRet);
		return listaRet;
	}

	public List<NombreValor> mkRelacionesComerciales() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		CatRelacionesComercialesDAO catRelacionesComercialesDAO = new CatRelacionesComercialesDAO();
		Long claves[] = { 1L, 2L };
		List<CatRelacionesComerciales> listaRelaciones = catRelacionesComercialesDAO.findByClave(claves);
		for (int i = 0; listaRelaciones != null && i < listaRelaciones.size(); i++) {
			CatRelacionesComerciales catRelacionesComerciales = listaRelaciones.get(i);
			listaRet.add(new NombreValor(catRelacionesComerciales.getDescripcion(), catRelacionesComerciales.getCveRelacionComercial().toString()));
		}
		Parser.orderLNV(listaRet);
		return listaRet;

	}

	public List<NombreValor>[] mkListCp(String cp) {
		List<NombreValor> arrList[] = new List[3];
		arrList[0] = mkCd(cp);
		arrList[1] = mkCol(cp);
		arrList[2] = mkEdo(cp);
		return arrList;
	}
	
	public List<NombreValor> mkListClienteFinan() {
		List<NombreValor> listaClienteFinan = new ArrayList<NombreValor>();
		ProspectoOperacionesDAO dao = new ProspectoOperacionesDAO();
		List<FmatfTCatClienteEmpleado> listaTarifa = dao.findAllFmatfTCatClienteEmpleado();
		for (FmatfTCatClienteEmpleado element : listaTarifa) {
			listaClienteFinan.add(new NombreValor(element.getDescripcion(), "" + element.getIdClienteEmpleado()));
		}
		return listaClienteFinan;
	} 
	
	public List<NombreValor> mkListEmpleoInegi() {
		List<NombreValor> listaClienteFinan = new ArrayList<NombreValor>();
		ProspectoOperacionesDAO dao = new ProspectoOperacionesDAO();
		List<FmatFtEmpleoInegi> listaTarifa = dao.findAllEmpleoInegi();
		Collections.sort(listaTarifa);
		listaClienteFinan.add(new NombreValor("Seleccione...", ""));
		for (FmatFtEmpleoInegi element : listaTarifa) {
			listaClienteFinan.add(new NombreValor(element.getDescripcion(), "" + element.getIdEmpleoInegi()));
		}
		return listaClienteFinan;
	} 
	
	public List<NombreValor> mkListActividadCnbv() {
		List<NombreValor> listaClienteFinan = new ArrayList<NombreValor>();
		ProspectoOperacionesDAO dao = new ProspectoOperacionesDAO();
		List<FmatfTCatActividadEcoCnbv> listaTarifa = dao.findAllActividadCnbv();
		Collections.sort(listaTarifa);
		listaClienteFinan.add(new NombreValor("Seleccione...", ""));
		for (FmatfTCatActividadEcoCnbv element : listaTarifa) {
			listaClienteFinan.add(new NombreValor(element.getDescripcionActividad(), "" + element.getIdActividadEcoCnbv()));
		}
		return listaClienteFinan;
	} 
	
	public List<NombreValor> mkCd(String cp) {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		List<Cp> listCp = (new CpDAO()).findByCp(cp);
		if (listCp == null)
			return listaRet;
		for (Cp cpBean : listCp) {
			CatCiudades cd = (new CatCiudadesDAO()).findById(cpBean.getCatCiudades().getCveCiudad());
			listaRet.add(new NombreValor(cd.getDescripcion(), cd.getCveCiudad().toString()));
			return listaRet;
		}
		return listaRet;
	}
	

	public List<NombreValor> mkCd2(String cp) {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		List<Cp> listCp = (new CpDAO()).findByCp(cp);
		if (listCp == null)
			return listaRet;
		for (Cp cpBean : listCp) {
			CatCiudades cd = (new CatCiudadesDAO()).findByIdPuente(cpBean.getCatCiudades().getCveCiudad());
			listaRet.add(new NombreValor(cd.getDescripcion(), cd.getCveCiudad().toString()));
			return listaRet;
		}
		return listaRet;
	}
	

	public List<NombreValor> mkCol(String cp) {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		List<Cp> listCp = (new CpDAO()).findByCp(cp);
		if (listCp == null || listCp.size() == 0)
			return listaRet;
		for (int i = 0; i < listCp.size(); i++) {
			Cp cpBean = listCp.get(i);
			if(cpBean.getIdAsentaCpcons()!=null){
				listaRet.add(new NombreValor(cpBean.getAsenta(), cpBean.getIdCp().toString()));
			}
		}
		Parser.orderLNV(listaRet, true);
		return listaRet;
	}

	public List<NombreValor> mkCol2(String cp) {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		List<Cp> listCp = (new CpDAO()).findByCpPuente(cp);
		if (listCp == null || listCp.size() == 0)
			return listaRet;
		for (int i = 0; i < listCp.size(); i++) {
			Cp cpBean = listCp.get(i);
			listaRet.add(new NombreValor(cpBean.getAsenta(), cpBean.getIdCp().toString()));
		}
		Parser.orderLNV(listaRet, true);
		return listaRet;
	}
	
	
	public List<NombreValor> mkEdo(String cp) {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		List<Cp> listCp = (new CpDAO()).findByCp(cp);
		if (listCp == null)
			return listaRet;
		for (Cp cpBean : listCp) {
			CatEstados edo = (new CatEstadosDAO()).findById(cpBean.getCatEstados().getCveEstado());
			listaRet.add(new NombreValor(edo.getDescripcion(), edo.getCveEstado().toString()));
			return listaRet;
		}
		return listaRet;
	}

	public List<NombreValor> mkEdo2(String cp) {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		List<Cp> listCp = (new CpDAO()).findByCp(cp);
		if (listCp == null)
			return listaRet;
		for (Cp cpBean : listCp) {
			CatEstados edo = (new CatEstadosDAO()).findByIdPuente(cpBean.getCatEstados().getCveEstado());
			listaRet.add(new NombreValor(edo.getDescripcion(), edo.getCveEstado().toString()));
			return listaRet;
		}
		return listaRet;
	}
	
	public List<NombreValor> mkTipoBanxico() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		CatTiposBanxicoDAO catTiposBanxicosDAO = new CatTiposBanxicoDAO();
		List<CatTiposBanxico> listaTipos = catTiposBanxicosDAO.findAll();
		for (int i = 0; listaTipos != null && i < listaTipos.size(); i++) {
			CatTiposBanxico tipoBanxico = listaTipos.get(i);
			listaRet.add(new NombreValor(tipoBanxico.getTipoBanxico(), tipoBanxico.getCveTipoBanxico().toString()));
		}
		Parser.orderLNV(listaRet, true);
		return listaRet;
	}

	public List<NombreValor> mkDescBanxico(Long cvetipo) {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		CatClavesBanxicoExtDAO catClavesBanxicoDAO = new CatClavesBanxicoExtDAO();
		List<CatClavesBanxico> listaClaves = catClavesBanxicoDAO.findByCveTipo(cvetipo);
		if (listaClaves == null || listaClaves.size() == 0)
			return listaRet;
		for (int i = 0; i < listaClaves.size(); i++) {
			CatClavesBanxico catClavesBanxico = listaClaves.get(i);
			listaRet.add(new NombreValor(catClavesBanxico.getNombreBanxico(), catClavesBanxico.getCveClaveBanxico().toString()));
		}
		Parser.orderLNV(listaRet, true);
		return listaRet;
	}


	public List<NombreValor> mkProfe() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		CatProfesionesExtDAO profeDAO = new CatProfesionesExtDAO();
		List<CatProfesiones> listProfe = profeDAO.findAll();
		for (CatProfesiones profe : listProfe) {
			listaRet.add(new NombreValor(profe.getDescripcion(), profe.getCveProfesion().toString()));
		}
		Parser.orderLNV(listaRet);
		return listaRet;
	}

	
	public List<NombreValor> listaOrigenRecursos() throws FinanMadridException {
			List<NombreValor> listaDatos = new ArrayList<NombreValor>();
			
			List<FmatfTCatOrigenRecursos> ecs = (List<FmatfTCatOrigenRecursos>) //catalogosDAO.findCatalog(FmatfTCatOrigenRecursos.class);
			catalogosDAO. findCatalog(FmatfTCatOrigenRecursos.class, Order.asc("descripcion"), true, "estatus", 1L);
			for (FmatfTCatOrigenRecursos ec : ecs) {
				listaDatos.add(new NombreValor(ec.getDescripcion(), ec.getIdOrigenRecursos() + ""));
			}
			Parser.orderLNV(listaDatos);
			return listaDatos;

		}
	/**
	 * Lista de lista TiposCuentas
	 * 
	 * @return la lista de TiposCuentas
	 */
	public List<NombreValor> listaTipoCuentas() {
		List<NombreValor> listaTipoCuentas = new ArrayList<NombreValor>();
		CatTiposCuentaExtDAO tipoCuentaExtDAO = new CatTiposCuentaExtDAO();
		List<CatTiposCuenta> listaCuenta = tipoCuentaExtDAO.findAll();
		for (CatTiposCuenta element : listaCuenta) {
			listaTipoCuentas.add(new NombreValor(element.getDescripcion(), element.getCveTipoCuenta().toString()));
		}
		Parser.orderLNV(listaTipoCuentas, true);
		return listaTipoCuentas;
	}


	public List<NombreValor> listaArchivo() {
		List<NombreValor> listaTipoCuentas = new ArrayList<NombreValor>();
		listaTipoCuentas.add(new NombreValor("", ""));
		listaTipoCuentas.add(new NombreValor("BANCO", "1"));
		listaTipoCuentas.add(new NombreValor("SEGURO AUTO", "2"));
		listaTipoCuentas.add(new NombreValor("SEGURO VIDA", "3"));
		return listaTipoCuentas;
	}

	public List<NombreValor> listaTipo() {
		List<NombreValor> listaTipoCuentas = new ArrayList<NombreValor>();
		listaTipoCuentas.add(new NombreValor("", ""));
		listaTipoCuentas.add(new NombreValor("INTERBANCARIO", "1"));
		listaTipoCuentas.add(new NombreValor("TERCEROS", "2"));
		return listaTipoCuentas;
	}

	public List<NombreValor> lstTiposAplicacionbyProperty(String propertyName, Collection<?> restricciones) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatTipoAplicacionCobroExtDAO catTiposExtDAO = new CatTipoAplicacionCobroExtDAO();
		List<CatTipoAplicacionCobro> listaDato = catTiposExtDAO.findCollection(propertyName, restricciones);
		for (CatTipoAplicacionCobro element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getIdTipoAplicacionCobro().toString()));
		}
		Parser.orderLNV(listaDatos, true);
		return listaDatos;
	}
	
	public List<NombreValor> listaCartera() throws FinanMadridException{
		try {
			List<NombreValor> listaCobros = new ArrayList<NombreValor>();
			List<FmatfTCatPropietario> carterasList = (List<FmatfTCatPropietario>) catalogosDAO.findCatalog(FmatfTCatPropietario.class, Order.asc("descripcion"));
			for (FmatfTCatPropietario cartera : carterasList) {
				listaCobros.add(new NombreValor(cartera.getDescripcion(), cartera.getIdPropietario().toString()));
			}
			Parser.orderLNV(listaCobros, true);
			return listaCobros;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener catalogo de propietarios"); 
		}
	}

	public List<NombreValor> lstBancosbyPropertyIn(String propertyName, Collection<?> restricciones) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatBancosExtDAO catBancosExtDAO = new CatBancosExtDAO();
		List<CatBancos> listaDato = catBancosExtDAO.findCollectionIn(propertyName, restricciones);
		for (CatBancos bank : listaDato) {
			listaDatos.add(new NombreValor(bank.getDescripcion(), bank.getIdBanco().toString()));
		}
		Parser.orderLNV(listaDatos, true);
		return listaDatos;
	}

	public List<ClaveDescripcion> lstBancosbyPropertyNotIn(String propertyName, Collection<?> restricciones) {
		List<ClaveDescripcion> listaDatos = new ArrayList<ClaveDescripcion>();
		CatBancosExtDAO catBancosExtDAO = new CatBancosExtDAO();
		List<CatBancos> listaDato = catBancosExtDAO.findCollectionNotIn(propertyName, restricciones);
		for (CatBancos element : listaDato) {
			listaDatos.add(new ClaveDescripcion(element.getIdBanco(),element.getDescripcion()));
		}
//		Parser.orderLNV(listaDatos, true);
		return listaDatos;
	}
	
	public List<LabelValueBean> getlstBancosbyPropertyInCve(String propertyName, Collection<?> restricciones) {
		List<LabelValueBean> listaDatos = new ArrayList<LabelValueBean>();
		CatBancosExtDAO catBancosExtDAO = new CatBancosExtDAO();
		List<CatBancos> listaDato = catBancosExtDAO.findCollectionIn(propertyName, restricciones);
		for (CatBancos element : listaDato) {			
			listaDatos.add( new LabelValueBean(element.getDescripcion(), element.getCveBanco()) );
		}
		
		return listaDatos;
	}
	
	public String getAllBancosbyCve() {
		StringBuilder sb = new StringBuilder();
		CatBancosExtDAO catBancosExtDAO = new CatBancosExtDAO();
		List<CatBancos> listaDato = catBancosExtDAO.findAll();			 		 
		CatBancos element = null;
		for (int i = 0; i < listaDato.size(); i++ ){		
			element = listaDato.get(i);
			sb.append("'" + element.getCveBanco() + "'");					
			if (i < listaDato.size() - 1) {
				sb.append(", ");
			}					
		}					
		return sb.toString();
	}

	public List<NombreValor> lstTipoArchivoIN(String propertyName, Collection<?> restricciones) {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatTiposCobroExtDAO catTiposCobroDAO = new CatTiposCobroExtDAO();
		List<CatTiposCobro> listaDato = catTiposCobroDAO.findCollectionIn(propertyName, restricciones);
		for (CatTiposCobro element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getIdTipoCobro().toString()));
		}
		Parser.orderLNV(listaDatos, true);
		return listaDatos;
	}

	public List<NombreValor> lstTipoAplicacion() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		CatTipoAplicacionCobroDAO catTipoAplicacionCobroDAO = new CatTipoAplicacionCobroDAO();
		List<CatTipoAplicacionCobro> listaDato = catTipoAplicacionCobroDAO.findAll();
		for (CatTipoAplicacionCobro element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getIdTipoAplicacionCobro().toString()));
		}
		Parser.orderLNV(listaDatos, true);
		return listaDatos;
	}

	public List<Long> obtenIdsBancos() {
		String[] idsBancos = Parametros.ID_BANCOS_FMM.split(",");
		List<Long> bancos = new ArrayList<Long>();
		for (int i = 0; i < idsBancos.length; i++) {
			bancos.add(new Long(idsBancos[i]));
		}
		return bancos;
	}
	
	
	public List<NombreValor> lstPerfiles()
	{
    	List<NombreValor> listaDatos = new ArrayList<NombreValor>();
        CatPerfilesDAO catPerfilesDAO = new CatPerfilesDAO();
        List<CatPerfiles> listaDato = catPerfilesDAO.findAll();
        for(CatPerfiles element : listaDato)//Iterator iter=listaDato.iterator();iter.hasNext();)
        {
        	listaDatos.add(new NombreValor(element.getNombre(), Long.toString(element.getCvePerfil())));
        }
        Parser.orderLNV(listaDatos, true);
        return listaDatos;
    }
	
	public List<NombreValor> lstSistemas()
	{
    	List<NombreValor> listaDatos = new ArrayList<NombreValor>();
        
        CatSistemasExtDAO catSistemasExtDAO = new CatSistemasExtDAO();
        List<CatSistemas> listaDato = catSistemasExtDAO.findAll();
        for(CatSistemas element : listaDato)
        {
        	listaDatos.add(new NombreValor(element.getDescripcion(), element.getCveSistema() + ""));
        }
        Parser.orderLNV(listaDatos,true);
        return listaDatos;
    }
	
	public List<NombreValor> obtenerCatalogoSectorEmpresa() {
		List<NombreValor> listaClienteFinan = new ArrayList<NombreValor>();
		EmpleosDAO dao = new EmpleosDAO();
		List<FmatfTCatSectorEmpresa> listaSectorEmpresa = dao.findAllFmatfTCatSectorEmpresa();
		for (FmatfTCatSectorEmpresa element : listaSectorEmpresa) {
			listaClienteFinan.add(new NombreValor(element.getDescripcion(), "" + element.getIdCatSectorEmpresa()));
		}
		return listaClienteFinan;
	} 
	
	public List<NombreValor> obtenerCatalogoRangoEmpresas() {
		List<NombreValor> listaClienteFinan = new ArrayList<NombreValor>();
		InfEconomicaMoralDAO dao = new InfEconomicaMoralDAO();
		List<FmatfTCatRangoEmpleados> listaFmatfTCatRangoEmpleados = dao.findAllFmatfTCatRangoEmpleados();
		for (FmatfTCatRangoEmpleados element : listaFmatfTCatRangoEmpleados) {
			listaClienteFinan.add(new NombreValor(element.getDescripcionRango(), "" + element.getIdCatRangoEmpleados()));
		}
		return listaClienteFinan;
	} 
	
	public List<NombreValor> obtenerCatalogoTipoOrganizacion() {
		List<NombreValor> listaClienteFinan = new ArrayList<NombreValor>();
		InfEconomicaMoralDAO dao = new InfEconomicaMoralDAO();
		List<FmatfTCatTipoOrganizacion> listaFmatfTCatTipoOrganizacion = dao.findAllFmatfTCatTipoOrganizacion();
		for (FmatfTCatTipoOrganizacion element : listaFmatfTCatTipoOrganizacion) {
			listaClienteFinan.add(new NombreValor(element.getDescripcion(), "" + element.getIdTipoOrganizacion()));
		}
		return listaClienteFinan;
	} 

	

	public List<ClaveDescripcion> getCatalogoComoClaveDescripcion(final Class<?> catalogo, final String campoClave, final String campoDescripcion) throws FinanMadridException {
		return catalogosDAO.getCatalogoComoClaveDescripcion(catalogo, campoClave, campoDescripcion);
	}


}