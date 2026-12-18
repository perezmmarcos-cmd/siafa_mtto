package finanmadrid.dominio.usuarios;

import hildebrando.framework.util.remote.RNivelesBean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.apertura.Nivelable;
import finanmadrid.beans.catalogos.CatUsuarioBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.NivelesVentas;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.operacionesFinanmadrid.TarifaService;
import finanmadrid.dominio.operacionesFinanmadrid.VehiculosService;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.comercial.DatosUsuarioComercialForm;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.estructuraVentas.CatalogoPorNivelTodos;
import finanmadrid.persistencia.pojo.CatCompanias;
import finanmadrid.persistencia.pojo.CatCompaniasId;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatNivel1Id;
import finanmadrid.persistencia.pojo.CatNivel2;
import finanmadrid.persistencia.pojo.CatNivel2Id;
import finanmadrid.persistencia.pojo.CatNivel3;
import finanmadrid.persistencia.pojo.CatNivel3Id;
//import finanmadrid.persistencia.pojo.CatNivel4;
//import finanmadrid.persistencia.pojo.CatNivel4Id;
//import finanmadrid.persistencia.pojo.CatNivel5;
//import finanmadrid.persistencia.pojo.CatNivel5Id;
import finanmadrid.persistencia.pojo.CatPaises;
import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatfTRelRamoNivel;
import finanmadrid.persistencia.pojo.FmatfTRelRamoNivelId;
import finanmadrid.persistencia.pojo.IDatosPerNiveles;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaUsuario;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaUsuarioId;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.persistencia.storeProcedure.estructuraVentas.MueveEstructuraNivSPCaller;
import finanmadrid.util.CatalogosUtil;

/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class DatosUsuarioComercialManejador extends SiafaManejador implements DatosUsuarioComercialService {
	private static final Log log = LogFactory.getLog(DatosUsuarioComercialManejador.class);
	
	private FilterService filterService;
	private TarifaService tarifaManejador;
	private VehiculosService vehiculosManejador;

	@Override
	public List<ClaveDescripcion> consultarCatalogoNivelTodos(final NivelesVentas nivelesVentas, final Long... idNivel) throws FinanMadridException {
		log.debug("Consultando cataologo nivel");
		try {
			List<ClaveDescripcion>  personalList = new ArrayList<ClaveDescripcion>();
			if (NivelesVentas.OFICINA.equals(nivelesVentas) 
					|| (NivelesVentas.ASESOR.equals(nivelesVentas) && (idNivel.length >= 1 && idNivel[0] != null))
					|| (NivelesVentas.PRESCRIPTOR.equals(nivelesVentas) && (idNivel.length >= 2 && idNivel[1] != null))
					|| (NivelesVentas.AGENTE.equals(nivelesVentas) && (idNivel.length >= 3 && idNivel[2] != null))
					|| (NivelesVentas.TRAMITADOR.equals(nivelesVentas) && (idNivel.length >= 4 && idNivel[3] != null))
				) {
				CriteriaFilter filter = new CatalogoPorNivelTodos(nivelesVentas,idNivel);
				filter.setSort("dpn.nombre", SortDirection.ASCENDENTE);
				personalList = (List<ClaveDescripcion>) filterService.findByCriteriaFilter(filter);
			}
			return personalList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar catalogo nivel");
		}
	}	
	
	public void cargaDatosUsuario(Object obj, boolean guarda) throws FinanMadridException {
		DatosUsuarioComercialForm forma = (DatosUsuarioComercialForm) obj;;
		if (forma.getBean() == null)
			forma.setBean(new CatUsuarioBean());
		try {
			
			if (Parser.isCad(forma.getIdDatosPerNivel()) && Parser.isCad(forma.getIdUsuario())) {
				forma.getBean().setCatUsuarios(	(CatUsuarios)findById(Parser.mkLong(forma.getIdUsuario()), CatUsuarios.class));
				forma.getBean().setDatosPerNiveles(	(DatosPerNiveles)findById(Parser.mkLong(forma.getIdDatosPerNivel()), DatosPerNiveles.class)	);
				Iterator<RelUsuarioPerfiles> it =forma.getBean().getCatUsuarios().getRelUsuarioPerfileses().iterator();
				while(it.hasNext()){//se asume que solo se encuentra un perfil del usuario
					forma.setDescripcionPerfil(it.next().getId().getCatPerfiles().getDescripcion());
				}
				//asigna info almacenados de datos per nivel
				forma.getBean().getDatPerNivel().setIdDatosPerNivel(forma.getBean().getDatosPerNiveles().getIdDatosPerNivel() );
//				forma.getBean().getDatPerNivel().setIdCompania(forma.getBean().getDatosPerNiveles().getCatCompanias().getId().getIdCompania());
				forma.getBean().getDatPerNivel().setIdCompania(1l);
//				forma.getBean().getDatPerNivel().setIdPais(forma.getBean().getDatosPerNiveles().getCatPaises().getIdPais());
				forma.getBean().getDatPerNivel().setIdPais(1L);
				forma.getBean().getDatPerNivel().setIdGrupo(forma.getBean().getDatosPerNiveles().getIdGrupo());
				forma.getBean().getDatPerNivel().setCveMarca(forma.getBean().getDatosPerNiveles().getCveMarca());
				forma.getBean().getDatPerNivel().setNombre(forma.getBean().getDatosPerNiveles().getNombre());
				forma.setTxtNombre(forma.getBean().getDatosPerNiveles().getNombre());
				forma.getBean().getDatPerNivel().setPaterno(forma.getBean().getDatosPerNiveles().getPaterno());
				forma.setTxtPaterno(forma.getBean().getDatosPerNiveles().getPaterno());
				forma.getBean().getDatPerNivel().setMaterno(forma.getBean().getDatosPerNiveles().getMaterno());
				forma.setTxtMaterno(forma.getBean().getDatosPerNiveles().getMaterno());
				forma.getBean().getDatPerNivel().setCanal(forma.getBean().getDatosPerNiveles().getCanal());
				forma.getBean().getDatPerNivel().setEmail(forma.getBean().getDatosPerNiveles().getEMail());
				forma.getBean().getDatPerNivel().setTarifas(forma.getBean().getDatosPerNiveles().getTarifas());
				forma.getBean().getDatPerNivel().setRfc(forma.getBean().getDatosPerNiveles().getRfc());
				forma.getBean().getDatPerNivel().setCabecera(forma.getBean().getDatosPerNiveles().getCabecera());
					
				if (forma.getBean().getDatosPerNiveles().getCatNivel1() != null){
					forma.getBean().setCatNivel1((CatNivel1)findById(forma.getBean().getDatosPerNiveles().getCatNivel1().getId(), CatNivel1.class));
					forma.getBean().getDatPerNivel().setIdNivel1(forma.getBean().getDatosPerNiveles().getCatNivel1().getId().getIdNivel1());
					
					if (!guarda){
						forma.setCboNivel1(forma.getBean().getDatosPerNiveles().getCatNivel1().getId().getIdNivel1().toString());
						forma.setNivel1Original(forma.getCboNivel1());
					}
						
				}
				if (forma.getBean().getDatosPerNiveles().getCatNivel2() != null){
					forma.getBean().setCatNivel2((CatNivel2)findById(forma.getBean().getDatosPerNiveles().getCatNivel2().getId(), CatNivel2.class));
					forma.getBean().setCatNivel2Orig((CatNivel2)findById(forma.getBean().getDatosPerNiveles().getCatNivel2().getId(), CatNivel2.class));
					
					forma.getBean().getDatPerNivel().setIdNivel2(forma.getBean().getDatosPerNiveles().getCatNivel2().getId().getIdNivel2());
					if (!guarda){
						forma.setCboNivel2(forma.getBean().getDatosPerNiveles().getCatNivel2().getId().getIdNivel2().toString());
						forma.setNivel2Original(forma.getCboNivel2());
					}
					List <CatNivel3> listaCn3 = (List<CatNivel3>)  
							findByProperties(CatNivel3.class, "id.catNivel2.id.idNivel2 = ? ", 
									forma.getBean().getDatosPerNiveles().getCatNivel2().getId().getIdNivel2());;
					forma.getBean().setListaPrescriptoresDependientes(listaCn3);
				}
				if (forma.getBean().getDatosPerNiveles().getCatNivel3() != null){
					forma.getBean().setCatNivel3((CatNivel3)findById(forma.getBean().getDatosPerNiveles().getCatNivel3().getId(), CatNivel3.class));
					forma.getBean().setCatNivel3Orig((CatNivel3)findById(forma.getBean().getDatosPerNiveles().getCatNivel3().getId(), CatNivel3.class));
					forma.getBean().getDatPerNivel().setIdNivel3(forma.getBean().getDatosPerNiveles().getCatNivel3().getId().getIdNivel3());
					if (!guarda){
						forma.setCboNivel3(forma.getBean().getDatosPerNiveles().getCatNivel3().getId().getIdNivel3().toString());
						forma.setNivel3Original(forma.getCboNivel3());
					}
						
				}

				forma.getBean().setRelUsuNivel((RelUsuarioNivel)findById(Parser.mkLong(forma.getIdDatosPerNivel()), RelUsuarioNivel.class));
				forma.getBean().setLstRelTarifas(tarifaManejador.listTarVigentes(forma.getBean().getCatUsuarios()));
			}
		} catch (Exception e) {
			e.fillInStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar prescriptor");
		}
	}
	public void cargaRamosAsignado(DatosUsuarioComercialForm forma) throws FinanMadridException {
		CatUsuarios usuario = new CatUsuarios();
		usuario.setIdUsuario(new Long(forma.getIdUsuario()));
		
		List<FmatfTRelRamoNivel> lista = new ArrayList<FmatfTRelRamoNivel>();
			
		lista= vehiculosManejador.consultarCatalogoRamosObj(usuario);
		forma.getBean().setListaRamosActual(lista);
		
		
		List<NombreValor> listaFinal = new ArrayList<NombreValor>(); 
		for(FmatfTRelRamoNivel ramo : lista){
			listaFinal.add(new NombreValor(ramo.getCatTiposRamo().getDescripcion(),ramo.getCatTiposRamo().getCveRamo()));
		}
		
		forma.setLstRamosAsignados(listaFinal);
	}
	public void cargaRamosDisponibles(DatosUsuarioComercialForm forma) throws FinanMadridException {
		CatUsuarios usuario = new CatUsuarios();
		usuario.setIdUsuario(new Long(forma.getIdUsuario()));
		
		List<CatTiposRamo> lista = new ArrayList<CatTiposRamo>();
			
		String ids= "";
		
		for(NombreValor dato:forma.getLstRamosAsignados() ){
			if(ids.length()==0)
				ids = ids+ dato.getValor();
			else
				ids = ids+","+ dato.getValor();
		}
			
		lista= vehiculosManejador.consultarCatalogoRamosDisponibles(usuario, ids);
		
		
		List<NombreValor> listaFinal = new ArrayList<NombreValor>(); 
		for(CatTiposRamo ramo : lista){
			listaFinal.add(new NombreValor(ramo.getDescripcion(),ramo.getCveRamo()));
		}
		
		forma.setLstRamosDisp(listaFinal);	}

	public void asignaCombosEC(Object obj) {
		DatosUsuarioComercialForm forma = (DatosUsuarioComercialForm) obj;
		forma.setRadVisible("S");

		if (forma.getBean().getCatNivel1() != null && forma.getBean().getCatNivel1().getId() != null) {
			forma.setCboNivel1(forma.getBean().getCatNivel1().getId().getIdNivel1().toString());
			forma.setRadVisible(forma.getBean().getCatNivel1().getVisible());
		}
		if (forma.getBean().getCatNivel2() != null && forma.getBean().getCatNivel2().getId() != null) {
			forma.setCboNivel2(forma.getBean().getCatNivel2().getId().getIdNivel2().toString());
			forma.setRadVisible(forma.getBean().getCatNivel2().getVisible());
		}
		if (forma.getBean().getCatNivel3() != null && forma.getBean().getCatNivel3().getId() != null) {
			forma.setCboNivel3(forma.getBean().getCatNivel3().getId().getIdNivel3().toString());
			forma.setRadVisible(forma.getBean().getCatNivel3().getVisible());
		}
//		if (forma.getBean().getCatNivel4() != null && forma.getBean().getCatNivel4().getId() != null) {
//			forma.setCboNivel4(forma.getBean().getCatNivel4().getId().getIdNivel4().toString());
//			forma.setRadVisible(forma.getBean().getCatNivel4().getVisible());
//		}
//		if (forma.getBean().getCatNivel5() != null && forma.getBean().getCatNivel5().getId() != null) {
//			forma.setCboNivel5(forma.getBean().getCatNivel5().getId().getIdNivel5().toString());
//			forma.setRadVisible(forma.getBean().getCatNivel5().getVisible());
//		}
	}

	public void asignaComboDependencia(Object obj) throws FinanMadridException {
		DatosUsuarioComercialForm forma = (DatosUsuarioComercialForm) obj;
		RNivelesBean remote = new RNivelesBean();
		if (forma.getBean().getDatosPerNiveles().getCatNivel5() != null && forma.getBean().getDatosPerNiveles().getCatNivel4()!= null) {
			forma.setLstDependencia(remote.getNv5( forma.getBean().getDatosPerNiveles().getCatNivel4().getId().getIdNivel4().intValue()));
			forma.setCboDependencia(forma.getBean().getDatosPerNiveles().getCatNivel5().getId().getIdNivel5().toString());
		} else if (forma.getBean().getDatosPerNiveles().getCatNivel4() != null && forma.getBean().getDatosPerNiveles().getCatNivel3()!= null) {
			forma.setLstDependencia(remote.getNv4( forma.getBean().getDatosPerNiveles().getCatNivel3().getId().getIdNivel3().intValue()));
			forma.setCboDependencia(forma.getBean().getDatosPerNiveles().getCatNivel4().getId().getIdNivel4().toString());
		} else if (forma.getBean().getDatosPerNiveles().getCatNivel3()  != null && forma.getBean().getDatosPerNiveles().getCatNivel2()  != null) {
			forma.setLstDependencia(remote.getNv3(forma.getBean().getDatosPerNiveles().getCatNivel2().getId().getIdNivel2().intValue()));
			forma.setCboDependencia(forma.getBean().getDatosPerNiveles().getCatNivel3().getId().getIdNivel3().toString());
		} else if (forma.getBean().getDatosPerNiveles().getCatNivel2() != null && forma.getBean().getDatosPerNiveles().getCatNivel1()  != null) {
			forma.setLstDependencia(remote.getNv2(forma.getBean().getDatosPerNiveles().getCatNivel1().getId().getIdNivel1().intValue()));
			forma.setCboDependencia(forma.getBean().getDatosPerNiveles().getCatNivel2().getId().getIdNivel2().toString());
		}/* else if (forma.getBean().getDatosPerNiveles().getCatNivel1()  != null) {
			forma.setLstDependencia(lstNivel1(forma.getBean().getDatosPerNiveles().getCatNivel1().getId().getIdNivel1()));
			forma.setCboDependencia(forma.getBean().getDatosPerNiveles().getCatNivel1().getId().toString());
		}*/
	}
	public void asignaTarifas(Object obj) {
		DatosUsuarioComercialForm forma = (DatosUsuarioComercialForm) obj;
		List<NombreValor> lstDatosTarifas = new ArrayList<NombreValor>();
		for (RelTarifaUsuario relTar : forma.getBean().getLstRelTarifas()) {
			lstDatosTarifas.add(new NombreValor(relTar.getId().getCatTarifas().getNombre(), relTar.getId().getCatTarifas().getCveTarifa().toString()));
		}
		forma.setLstTarifasAsignadas( lstDatosTarifas);
	}
	
	public void cargaCombos(DatosUsuarioComercialForm forma) throws FinanMadridException {
		
		forma.setLstCompania(lstCompania());
		if (Parser.isCad(forma.getIdUsuario())){
			forma.setLstTarifasDisponibles(lstTarifaDisponibles(forma.getBean().getCatUsuarios()));
		}
		else{
			forma.setLstTarifasDisponibles(lstTarifaVigentes());
		}

		forma.setLstPais(lstPais());

	}
	public List<NombreValor> lstCompania() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		List<CatCompanias> listaDato = (List<CatCompanias>)findByExample(new CatCompanias());//catCompaniasDAO.findAll();
		for (CatCompanias element : listaDato) {
			listaDatos.add(new NombreValor(element.getDescripcion(), Long.toString(element.getId().getIdCompania())));
		}
		return listaDatos;
	}
	public List<NombreValor> lstPais() {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		
		List<CatPaises> listaDato = (List<CatPaises>) findByExample(new CatPaises());//catPaisesDAO.findAll();
		for (CatPaises element : listaDato)
		{
			listaDatos.add(new NombreValor(element.getDescripcion(), Long.toString(element.getIdPais())));
		}
		return listaDatos;
	}

	public List<NombreValor> lstTarifaVigentes() throws FinanMadridException {
		CatUsuarios usuario = new CatUsuarios();
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		List<RelTarifaUsuario> listaDato =  tarifaManejador.listTarVigentes(usuario);
		for (RelTarifaUsuario element : listaDato) {
			CatTarifas tarifa = new CatTarifas();
			tarifa = element.getId().getCatTarifas();
			listaDatos.add(new NombreValor(tarifa.getNombre(), tarifa.getCveTarifa()));
		}
		Parser.orderLNV(listaDatos, false);
		return listaDatos;
	}
	public List<NombreValor> lstTarifaDisponibles(CatUsuarios usuario) throws FinanMadridException {
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		List<CatTarifas> listaDato =  tarifaManejador.listTarDisponibles(usuario);
		for (CatTarifas element : listaDato) {
			listaDatos.add(new NombreValor(element.getNombre(), element.getCveTarifa()));
		}
		Parser.orderLNV(listaDatos, false);
		return listaDatos;
	}	
	public List<NombreValor> lstNivel1(Long idNivel) throws FinanMadridException {
		
		List<ClaveDescripcion> nivelesList = new ArrayList<ClaveDescripcion>();
		if (idNivel == null)
			nivelesList = CatalogosUtil.agregarOpcionSeleccionar(consultarCatalogoNivelTodos(NivelesVentas.OFICINA));
		else 
			nivelesList = consultarCatalogoNivelTodos(NivelesVentas.OFICINA,idNivel);
		
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		for (ClaveDescripcion element : nivelesList) 
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getValor()));
		return listaDatos;
	}
	public List<NombreValor> lstNivel2(long idNivel) throws FinanMadridException {
		
		List<ClaveDescripcion> nivelesList = new ArrayList<ClaveDescripcion>();
		nivelesList = CatalogosUtil.agregarOpcionSeleccionar(consultarCatalogoNivelTodos(NivelesVentas.ASESOR,idNivel));
		
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		for (ClaveDescripcion element : nivelesList) 
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getValor()));
		return listaDatos;
	}
	public List<NombreValor> lstNivel3(long idNivel) throws FinanMadridException {
		
		List<ClaveDescripcion> nivelesList = new ArrayList<ClaveDescripcion>();
		nivelesList = CatalogosUtil.agregarOpcionSeleccionar(consultarCatalogoNivelTodos(NivelesVentas.PRESCRIPTOR,idNivel));
		
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		for (ClaveDescripcion element : nivelesList) 
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getValor()));
		return listaDatos;
	}
	public List<NombreValor> lstNivel4(long idNivel) throws FinanMadridException {
		
		List<ClaveDescripcion> nivelesList = new ArrayList<ClaveDescripcion>();
		nivelesList = CatalogosUtil.agregarOpcionSeleccionar(consultarCatalogoNivelTodos(NivelesVentas.AGENTE,idNivel));
		
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		for (ClaveDescripcion element : nivelesList) 
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getValor()));
		return listaDatos;
	}	
	public List<NombreValor> lstNivel5(long idNivel) throws FinanMadridException {
		
		List<ClaveDescripcion> nivelesList = new ArrayList<ClaveDescripcion>();
		nivelesList = CatalogosUtil.agregarOpcionSeleccionar(consultarCatalogoNivelTodos(NivelesVentas.TRAMITADOR,idNivel));
		
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		for (ClaveDescripcion element : nivelesList) 
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getValor()));
		return listaDatos;
	}
	public void mkLevels(Nivelable bean, DatosPerNiveles dpn) throws FinanMadridException {
		RNivelesBean remote = new RNivelesBean();
		if (bean.getLstNivel1().size() == 0) 
			bean.setLstNivel1(lstNivel1(null));
		if (!Parser.isCad(bean.getCboNivel1()))
			return;
		if (bean.getLstNivel2().size() == 0) {
			//bean.setLstNivel2(lstNivel2(Parser.mkLong(bean.getCboNivel1()).intValue()));
			bean.setLstNivel2(remote.getNv2(Parser.mkLong(bean.getCboNivel1()).intValue()));
		}
		if (!Parser.isCad(bean.getCboNivel2()))
			return;
		if (bean.getLstNivel3().size() == 0) {
			//bean.setLstNivel3(lstNivel3(Parser.mkLong(bean.getCboNivel1()).intValue()));
			bean.setLstNivel3(remote.getNv3(Parser.mkLong(bean.getCboNivel2()).intValue()));
		}
		if (!Parser.isCad(bean.getCboNivel3()))
			return;
		if (bean.getLstNivel4().size() == 0) {
//			bean.setLstNivel4(lstNivel4(Parser.mkLong(bean.getCboNivel3()).intValue()));
			bean.setLstNivel4(remote.getNv4(Parser.mkLong(bean.getCboNivel3()).intValue()));
		}
		if (!Parser.isCad(bean.getCboNivel4()))
			return;
		if (bean.getLstNivel5().size() == 0) {
//			bean.setLstNivel5(lstNivel5(Parser.mkLong(bean.getCboNivel4()).intValue()));
			bean.setLstNivel5(remote.getNv5(Parser.mkLong(bean.getCboNivel4()).intValue()));
		}
	}

	public void llenaDatosPerNivel(DatosUsuarioComercialForm  obj) throws FinanMadridException{
		DatosUsuarioComercialForm forma = (DatosUsuarioComercialForm) obj;
		CatCompanias compania = new CatCompanias();
		CatCompaniasId companiaId = new CatCompaniasId();
		
		//recupera y asigna valor de combo compañia
		companiaId.setIdCompania(new Long(forma.getCboCompania()));
		compania.setId(companiaId);
		compania = (CatCompanias) 
		findUniqueByProperty("id.idCompania", new Long(forma.getCboCompania()), CatCompanias.class);
		forma.getBean().getDatosPerNiveles().setCatCompanias(compania);
		forma.getBean().getDatPerNivel().setIdCompania(compania.getId().getIdCompania());
		
		//Asigna valor de pais
		forma.getBean().getDatosPerNiveles().setCatPaises(compania.getId().getCatPaises());
		forma.getBean().getDatPerNivel().setIdPais(compania.getId().getCatPaises().getIdPais());
//		if(forma.getCambioNiveles().equals("ValoresIniciales")){
			//Asigna valores de combos de estructura comercial 
			llenaEstructura( forma,  compania);	
//		}
		
	}
	
	private void llenaEstructura(Object obj, CatCompanias catCompania) throws FinanMadridException {
		DatosUsuarioComercialForm forma = (DatosUsuarioComercialForm) obj;
		if (forma.getBean() == null)
			return;
		/* Se elimina la creacion de registro en catNivel1 por default
			para no crear una oficina  por cada usuario creado mpm*/
			
			if (forma.getCboNivel1().equals("-1")) {
				
				CatNivel1 nivel1 = new CatNivel1 ();
				
				nivel1.setDescripcion(forma.getBean().getCatUsuarios().getUsuario());
				nivel1.setId(new CatNivel1Id(getMaxID(CatNivel1.class, "id.idNivel1"),catCompania));
				nivel1.setVisible(forma.getRadVisible());
				nivel1.setCveNivel1(Parser.lpad(String.valueOf(nivel1.getId().getIdNivel1()), '0', 2));
				forma.getBean().setCatNivel1(nivel1);	
				if(forma.getBean().getCatNivel1().getId()!=null)
					forma.getBean().getDatPerNivel().setIdNivel1(forma.getBean().getCatNivel1().getId().getIdNivel1());
				
			}else if (!Parser.isCad(forma.getCboNivel2())) {
				Long idNivel1Orig = forma.getBean().getDatPerNivel().getIdNivel1()== null?0L:forma.getBean().getDatPerNivel().getIdNivel1();
				//Antes de dar de alta el registro verifica si cambiaron los valores de los combos padre
				if(idNivel1Orig  != Long.parseLong( forma.getCboNivel1())){
					//setea nivel 1 con valor de combo
					CatNivel1 cn1 = new CatNivel1();
					CatNivel1Id cn1i = new CatNivel1Id(new Long(forma.getCboNivel1()),catCompania); 
					cn1.setId(cn1i);
					cn1 = (CatNivel1) findById(cn1i, CatNivel1.class);
					
					//se da de alta el registro en catNivel2
					CatNivel2 nivel2 = new CatNivel2 ();
					
					nivel2.setDescripcion(forma.getBean().getCatUsuarios().getUsuario());
					
					nivel2.setId(new CatNivel2Id());
					nivel2.getId().setCatNivel1(cn1);
					//valida si ya existe en catNivel
					List <CatNivel2> lista = (List<CatNivel2>)
					findByProperties(CatNivel2.class,"id.catNivel1.id.idNivel1 = ? and descripcion = ?",cn1.getId().getIdNivel1(),nivel2.getDescripcion());
					if (lista.size()>0){
						forma.getBean().setCatNivel2(lista.get(0));
						forma.getBean().getCatNivel2().setVisible("S");
					}else{
						nivel2.setVisible(forma.getRadVisible());
						nivel2.getId().setIdNivel2(getMaxID(CatNivel2.class, "id.idNivel2"));
						nivel2.setCveNivel2(Parser.lpad(String.valueOf(nivel2.getId().getIdNivel2()), '0', 3));
						forma.getBean().setCatNivel2(nivel2);	
					}
					
					
					//busca oficina original
					if(forma.getBean().getCatNivel2Orig().getId()!=null)
						forma.getBean().getCatNivel2Orig().setVisible("N");
					//SECCION DE DEPENDIENTES
					//cambio asesor
					if (forma.getBean().getCatNivel2().getId() != null &&forma.getBean().getCatNivel3().getId() == null){
						//no hay reasignacion, los dependientes se quedan sin padres
						if((forma.getCboDependencia()==null?"":forma.getCboDependencia()).equals(forma.getNivel2Original())){
							//recupera presciptores del asesor a mover
							if (forma.getBean().getListaPrescriptoresDependientes().size() >0){//existen prescriptores asociados al asesor que vamos a mover
								
								forma.setDependientes(new HashMap<CatNivel3,IDatosPerNiveles>());
								
								for(CatNivel3 elem:forma.getBean().getListaPrescriptoresDependientes()){
									elem.setVisible("N");
//									getSiafaManejador().guardar(elem);//actualiza el prescriptor original
									System.out.println(elem.getDescripcion());;
									
									IDatosPerNiveles dpn = null;
									dpn = (IDatosPerNiveles)findUniqueByProperties(IDatosPerNiveles.class, "idNivel1=? " +
										"and idNivel2=? " +
										  "and idNivel3 =? " +
										  "and idNivel4 =null " +
										  "and idNivel5 =null", 
										  elem.getId().getCatNivel2().getId().getCatNivel1().getId().getIdNivel1(),
										  elem.getId().getCatNivel2().getId().getIdNivel2(),
										  elem.getId().getIdNivel3()
											);
									if(dpn!=null){
										dpn.setIdNivel1(null);
										dpn.setIdNivel2(null);
										dpn.setIdNivel3(null);
										forma.getDependientes().put(elem, dpn);
										
									}
								}
							}
						}else{//hay reasignacion de prescriptores, busca oficina original
							if (!"".equals(forma.getCboDependencia()==null?"":forma.getCboDependencia())){
								
								if(forma.getBean().getListaPrescriptoresDependientes().size() >0){//existen prescriptores asociados al asesor que vamos a mover
									for(CatNivel3 elem:forma.getBean().getListaPrescriptoresDependientes()){
										System.out.println(elem.getDescripcion());
										elem.setVisible("N");//inhabilita prescriptor
//										getSiafaManejador().guardar(elem);//actualiza el prescriptor original
									}
								}
								//setea nivel 1 con valor original de oficina
								CatNivel1 oficinaOriginal = new CatNivel1();
								CatNivel1Id idOficinaOriginal = new CatNivel1Id(new Long(forma.getNivel1Original()),catCompania); 
								//tiene oficina
								oficinaOriginal.setId(idOficinaOriginal);
								oficinaOriginal = (CatNivel1) findById(idOficinaOriginal, CatNivel1.class);
								
								forma.setDependientes(new HashMap<CatNivel3,IDatosPerNiveles>());
								
								List <CatNivel3> listaCN3 = (List<CatNivel3>) findByProperties(CatNivel3.class, 
										"id.catNivel2.id.idNivel2 = ? ", 
										new Long(forma.getBean().getCatNivel2Orig().getCveNivel2()));
								
									for(CatNivel3 elem:listaCN3){
										System.out.println(elem.getDescripcion());;
										
										IDatosPerNiveles dpn = null;
										dpn = (IDatosPerNiveles)findUniqueByProperties(IDatosPerNiveles.class, "idNivel1=? " +
												"and idNivel2=? " +
											  "and idNivel3 =? " +
											  "and idNivel4 =null " +
											  "and idNivel5 =null", 
											  elem.getId().getCatNivel2().getId().getCatNivel1().getId().getIdNivel1(),
											  elem.getId().getCatNivel2().getId().getIdNivel2(),
											  elem.getId().getIdNivel3()
												);
										if(dpn!=null){
											forma.getDependientes().put(elem, dpn);
										}
									}
							}
						}
					}
				}
				
				//asigna valores de los combos
				forma.getBean().getDatPerNivel().setIdNivel1(Long.parseLong( forma.getCboNivel1()));
				if(forma.getBean().getCatNivel2().getId()!=null)
					forma.getBean().getDatPerNivel().setIdNivel2(forma.getBean().getCatNivel2().getId().getIdNivel2());
				forma.getBean().getDatPerNivel().setIdNivel3(null);
				forma.getBean().getDatPerNivel().setIdNivel4(null);
				forma.getBean().getDatPerNivel().setIdNivel5(null);
			} else if (!Parser.isCad(forma.getCboNivel3())) {
				//Antes de dar de alta el registro verifica si cambiaron los valores de los combos padre
				Long idNivel1Orig = forma.getBean().getDatPerNivel().getIdNivel1()== null?0L:forma.getBean().getDatPerNivel().getIdNivel1();
				Long idNivel2Orig = forma.getBean().getDatPerNivel().getIdNivel2() ==null?0L:forma.getBean().getDatPerNivel().getIdNivel2() ; 
				if(idNivel1Orig != Long.parseLong( forma.getCboNivel1()) ||
						idNivel2Orig != Long.parseLong(forma.getCboNivel2())){
					//setea nivel 1 con valor de combo
					CatNivel1 cn1 = new CatNivel1();
					CatNivel1Id cn1i = new CatNivel1Id(new Long(forma.getCboNivel1()),catCompania); 
					cn1.setId(cn1i);
					cn1 = (CatNivel1) findById(cn1i, CatNivel1.class);
					
					//setea nivel 2 con valor de combo
					CatNivel2Id cn2i = new CatNivel2Id(new Long(forma.getCboNivel2()),cn1);
					CatNivel2 cn2 = new CatNivel2();
					cn2 = (CatNivel2) findById(cn2i, CatNivel2.class);
					
					//se da de alta el registro en catNivel3
					CatNivel3 nivel3 = new CatNivel3();
					
					nivel3.setDescripcion(forma.getBean().getCatUsuarios().getUsuario());
					
					nivel3.setId(new CatNivel3Id());
					nivel3.getId().setCatNivel2(cn2);
					
					//valida si ya existe en CatNivel
					List <CatNivel3> lista = (List<CatNivel3>)  
					findByProperties(CatNivel3.class, "id.catNivel2.id.idNivel2 = ? and descripcion = ?", cn2.getId().getIdNivel2(),nivel3.getDescripcion());
					if (lista.size()>0){
						//ya existe
						forma.getBean().setCatNivel3(lista.get(0));
						forma.getBean().getCatNivel3().setVisible("S");
					}else{
						nivel3.setVisible(forma.getRadVisible());
						nivel3.getId().setIdNivel3(getMaxID(CatNivel3.class, "id.idNivel3"));
						nivel3.setCveNivel3(Parser.lpad(String.valueOf(nivel3.getId().getIdNivel3()), '0', 4));
						
						forma.getBean().setCatNivel3(nivel3);
					}
					//busca oficina original
					if(forma.getBean().getCatNivel3Orig().getId()!=null)
						forma.getBean().getCatNivel3Orig().setVisible("N");
				}
				
				//asigna valores de los combos  
				forma.getBean().getDatPerNivel().setIdNivel1(Long.parseLong( forma.getCboNivel1()));
				forma.getBean().getDatPerNivel().setIdNivel2(Long.parseLong( forma.getCboNivel2()));
				if(forma.getBean().getCatNivel3().getId()!=null)
					forma.getBean().getDatPerNivel().setIdNivel3(forma.getBean().getCatNivel3().getId().getIdNivel3());
				forma.getBean().getDatPerNivel().setIdNivel4(null);
				forma.getBean().getDatPerNivel().setIdNivel5(null);
			}
//			else if (!Parser.isCad(forma.getCboNivel4())) {
//				//Antes de dar de alta el registro verifica si cambiaron los valores de los combos padre
//				if(forma.getBean().getDatPerNivel().getIdNivel1() != Long.parseLong( forma.getCboNivel1()) ||
//						forma.getBean().getDatPerNivel().getIdNivel2() != Long.parseLong(forma.getCboNivel2())||
//						forma.getBean().getDatPerNivel().getIdNivel3() !=Long.parseLong(forma.getCboNivel3())){
//					
//					//setea nivel 1 con valor de combo
//					CatNivel1 cn1 = new CatNivel1();
//					CatNivel1Id cn1i = new CatNivel1Id(new Long(forma.getCboNivel1()),catCompania); 
//					cn1.setId(cn1i);
//					cn1 = (CatNivel1) findById(cn1i, CatNivel1.class);
//					//setea nivel 2 con valor de combo
//					CatNivel2Id cn2i = new CatNivel2Id(new Long(forma.getCboNivel2()),cn1);
//					CatNivel2 cn2 = new CatNivel2();
//					cn2 = (CatNivel2) findById(cn2i, CatNivel2.class);
//					//setea nivel 3 con valor de combo
//					CatNivel3Id cn3i = new CatNivel3Id(new Long(forma.getCboNivel3()),cn2);
//					CatNivel3 cn3 = new CatNivel3();
//					cn3 = (CatNivel3) findById(cn3i, CatNivel3.class);				
//
//					//se da de alta el registro en catNivel4
//					CatNivel4 nivel4 = new CatNivel4();
//					
//					nivel4.setDescripcion(forma.getBean().getCatUsuarios().getUsuario());
//					
//					
//					nivel4.setId(new CatNivel4Id());
//					nivel4.getId().setCatNivel3(cn3);
//					//valida si ya existe en catnivel
//					List <CatNivel4> lista = (List<CatNivel4>)
//					findByProperties(CatNivel4.class, "id.catNivel3.id.idNivel3 = ? and descripcion = ?",cn3.getId().getIdNivel3(),nivel4.getDescripcion());
//					if (lista.size()>0){
//						//ya existe
//						forma.getBean().setCatNivel4(lista.get(0));
//					}else{
//						nivel4.setVisible(forma.getRadVisible());
//						nivel4.getId().setIdNivel4(getMaxID(CatNivel4.class, "id.idNivel4"));
//						nivel4.setCveNivel4(Parser.lpad(String.valueOf(forma.getBean().getCatNivel4().getId().getIdNivel4()), '0', 4));
//						forma.getBean().setCatNivel4(nivel4);	
//					}
//				}
//				//asigna valores de los combos  
//				forma.getBean().getDatPerNivel().setIdNivel1(Parser.mkLong(forma.getCboNivel1()));
//				forma.getBean().getDatPerNivel().setIdNivel2(Parser.mkLong(forma.getCboNivel2()));
//				forma.getBean().getDatPerNivel().setIdNivel3(Parser.mkLong(forma.getCboNivel3()));
//				if(forma.getBean().getCatNivel4().getId()!=null)
//					forma.getBean().getDatPerNivel().setIdNivel4(forma.getBean().getCatNivel4().getId().getIdNivel4());
//			} else if (!Parser.isCad(forma.getCboNivel5())) {
//				//Antes de dar de alta el registro verifica si cambiaron los valores de los combos padre
//				if(forma.getBean().getDatPerNivel().getIdNivel1() != Long.parseLong( forma.getCboNivel1()) ||
//						forma.getBean().getDatPerNivel().getIdNivel2() != Long.parseLong(forma.getCboNivel2())||
//						forma.getBean().getDatPerNivel().getIdNivel3() !=Long.parseLong(forma.getCboNivel3())||
//						forma.getBean().getDatPerNivel().getIdNivel4() !=Long.parseLong(forma.getCboNivel4())){
//					
//					//setea nivel 1 con valor de combo
//					CatNivel1 cn1 = new CatNivel1();
//					CatNivel1Id cn1i = new CatNivel1Id(new Long(forma.getCboNivel1()),catCompania); 
//					cn1.setId(cn1i);
//					cn1 = (CatNivel1) findById(cn1i, CatNivel1.class);
//					//setea nivel 2 con valor de combo
//					CatNivel2Id cn2i = new CatNivel2Id(new Long(forma.getCboNivel2()),cn1);
//					CatNivel2 cn2 = new CatNivel2();
//					cn2 = (CatNivel2) findById(cn2i, CatNivel2.class);
//					//setea nivel 3 con valor de combo
//					CatNivel3Id cn3i = new CatNivel3Id(new Long(forma.getCboNivel3()),cn2);
//					CatNivel3 cn3 = new CatNivel3();
//					cn3 = (CatNivel3) findById(cn3i, CatNivel3.class);				
//					//setea nivel 4 con valor de combo
//					CatNivel4Id cn4i = new CatNivel4Id(new Long(forma.getCboNivel4()),cn3);
//					CatNivel4 cn4 = new CatNivel4();
//					cn4 = (CatNivel4) findById(cn4i, CatNivel4.class);
//					
//					//se da de alta el registro en catNivel5
//					CatNivel5 nivel5 = new CatNivel5 ();
//					
//					nivel5.setDescripcion(forma.getBean().getCatUsuarios().getUsuario());
//					
//					
//					nivel5.setId(new CatNivel5Id());
//					nivel5.getId().setCatNivel4(cn4);
//					//valida si ya existe en catnivel
//					List<CatNivel5> lista = (List<CatNivel5>)
//					findByProperties(CatNivel5.class, "id.catNivel4.id.idNivel4 = ? and descripcion = ?", cn4.getId().getIdNivel4(),nivel5.getDescripcion());
//					if(lista.size()> 0){
//						//ya existe
//						forma.getBean().setCatNivel5(lista.get(0));
//					}else{
//						nivel5.setVisible(forma.getRadVisible());
//						nivel5.getId().setIdNivel5(getMaxID(CatNivel5.class, "id.idNivel5"));
//						nivel5.setCveNivel5(Parser.lpad(String.valueOf(forma.getBean().getCatNivel5().getId().getIdNivel5()), '0', 4));
//						
//						forma.getBean().setCatNivel5(nivel5);	
//					}
//					
//				}
//				//asigna valores de los combos  
//				forma.getBean().getDatPerNivel().setIdNivel1(Parser.mkLong(forma.getCboNivel1()));
//				forma.getBean().getDatPerNivel().setIdNivel2(Parser.mkLong(forma.getCboNivel2()));
//				forma.getBean().getDatPerNivel().setIdNivel3(Parser.mkLong(forma.getCboNivel3()));
//				forma.getBean().getDatPerNivel().setIdNivel4(Parser.mkLong(forma.getCboNivel4()));
//				if(forma.getBean().getCatNivel5().getId()!=null)
//					forma.getBean().getDatPerNivel().setIdNivel5(forma.getBean().getCatNivel5().getId().getIdNivel5());
//			}	
//		}
	}	
	public void guardaDatos (DatosUsuarioComercialForm  obj)throws FinanMadridException{
		CatCompanias compania = new CatCompanias();
		CatCompaniasId companiaId = new CatCompaniasId();
		
		//recupera y asigna valor de combo compañia
		companiaId.setIdCompania(new Long(obj.getCboCompania()));
		compania.setId(companiaId);
		compania = (CatCompanias)  findUniqueByProperty("id.idCompania", new Long(obj.getCboCompania()), CatCompanias.class);
		
			
			if (obj.getBean().getCatNivel1().getId() != null)
				guardar(obj.getBean().getCatNivel1());
			if (obj.getBean().getCatNivel2().getId() != null)
				guardar(obj.getBean().getCatNivel2());
			if (obj.getBean().getCatNivel3().getId() != null)
				guardar(obj.getBean().getCatNivel3());
			
			if(!obj.getCambioNiveles().equals("SinCambios")){//si hubo cambio de nivel debe reasignar dependientes
				
				if (obj.getBean().getCatNivel3().getId() != null&&obj.getBean().getCatNivel3Orig().getId()!=null){
					guardar(obj.getBean().getCatNivel3Orig());
				}
				//cambio asesor
				if (obj.getBean().getCatNivel2().getId() != null &&obj.getBean().getCatNivel3().getId() == null){
					//no hay reasignacion, los dependientes se quedan sin padres
					if((obj.getCboDependencia()==null?"":obj.getCboDependencia()).equals(obj.getNivel2Original())){
						//recupera presciptores del asesor a mover
						if (obj.getBean().getListaPrescriptoresDependientes().size() >0){//existen prescriptores asociados al asesor que vamos a mover
							for(CatNivel3 elem:obj.getBean().getListaPrescriptoresDependientes()){
								guardar(elem);//actualiza el prescriptor original
								if(obj.getDependientes().get(elem)!=null)
									guardar(obj.getDependientes().get(elem));
							}
						}
					//hay reasignacion de prescriptores, busca oficina original	
					}else{
						if (!"".equals(obj.getCboDependencia()==null?"":obj.getCboDependencia())){
							
							if(obj.getBean().getListaPrescriptoresDependientes().size() >0){//existen prescriptores asociados al asesor que vamos a mover
								for(CatNivel3 elem:obj.getBean().getListaPrescriptoresDependientes()){
									System.out.println(elem.getDescripcion());
									guardar(elem);//actualiza el prescriptor original
								}
							}
//							setea nivel 1 con valor original de oficina
							CatNivel1 oficinaOriginal = new CatNivel1();
							CatNivel1Id idOficinaOriginal = new CatNivel1Id(new Long(obj.getNivel1Original()),compania); 
							//tiene oficina
							oficinaOriginal.setId(idOficinaOriginal);
							oficinaOriginal = (CatNivel1) findById(idOficinaOriginal, CatNivel1.class);
							
							//setea nivel 2 con valor de asesor a donde se van a mover
							CatNivel2Id asesorDependenciaId= new CatNivel2Id(new Long(obj.getCboDependencia()),oficinaOriginal);
							CatNivel2 asesorDependencia = new CatNivel2();
							asesorDependencia = (CatNivel2) findById(asesorDependenciaId, CatNivel2.class);
					
							
							Iterator<CatNivel3> lista = obj.getDependientes().keySet().iterator();
							while(lista.hasNext()){
								CatNivel3 prescriptorAnterior = lista.next();
								IDatosPerNiveles dpnActualiza = obj.getDependientes().get(prescriptorAnterior);
								String usuario= prescriptorAnterior.getDescripcion();
								//arma el prescriptor en CN3  con el asesor dependiente
								CatNivel3 nivel3PNuevo = new CatNivel3();
								nivel3PNuevo.setDescripcion(usuario);
								nivel3PNuevo.setId(new CatNivel3Id());
								nivel3PNuevo.getId().setCatNivel2(asesorDependencia);
								
								//valida si ya existe en CatNivel
								List <CatNivel3> listaCn3 = (List<CatNivel3>)  
								findByProperties(CatNivel3.class, "id.catNivel2.id.idNivel2 = ? and descripcion = ?", 
												asesorDependencia.getId().getIdNivel2(),usuario);
								if (listaCn3.size()>0){
									//ya existe
									nivel3PNuevo= listaCn3.get(0);
									nivel3PNuevo.setVisible("S");
									guardar(nivel3PNuevo);
								}else{//es nuevo
									nivel3PNuevo.setVisible("S");
									nivel3PNuevo.getId().setIdNivel3(getMaxID(CatNivel3.class, "id.idNivel3"));
									nivel3PNuevo.setCveNivel3(Parser.lpad(String.valueOf(nivel3PNuevo.getId().getIdNivel3()), '0', 4));
									guardar(nivel3PNuevo);
								}
								
								dpnActualiza.setIdNivel1(oficinaOriginal.getId().getIdNivel1());
								dpnActualiza.setIdNivel2(asesorDependencia.getId().getIdNivel2()); 
								dpnActualiza.setIdNivel3(nivel3PNuevo.getId().getIdNivel3());
								guardar(dpnActualiza);
							}
						}
					}
					//busca oficina original
					if(obj.getBean().getCatNivel2Orig().getId()!=null)
						guardar(obj.getBean().getCatNivel2Orig());
				}
			}
			
			IDatosPerNiveles datos = obj.getBean().getDatPerNivel();
			llenaTarifas(obj);
			
			if(obj.getChkDesvincular()!=null && !"".equals(obj.getChkDesvincular())){
				datos.setIdNivel1(null);datos.setIdNivel2(null);datos.setIdNivel3(null);
			}
			guardar(datos);
			
			//actualizar(datos);
			eliminaTarifas(obj.getBean().getLstRelTarifas(),obj.getBean().getLstRelTarifasNew());
			guardaTarifas(obj.getBean().getLstRelTarifasNew(),obj.getBean().getLstRelTarifas());
			//Ramos
			llenaRamos(obj);
			eliminaRamos(obj.getBean().getListaRamosActual(),obj.getBean().getListaRamosNueva() );
			guardaRamos(obj.getBean().getListaRamosNueva(),obj.getBean().getListaRamosActual());
			
			obj.setMsg(Parametros.MSJ_EXITO_GUARDAR);
	}
	@SuppressWarnings("unused")
	private String asignaDependencia(DatosUsuarioComercialForm forma)throws FinanMadridException {
		
		RelUsuarioNivel lstUsuarioMove = null;
		RelUsuarioNivel lstUsuarioDep = null;
		DatosPerNiveles dpn = null;
		Long idNivel= 0L;
//		try{
			if(forma.getCboDependencia()==null){
				return "Se requiere un usuario para asignar dependencia";
			}
			if (Parser.isCad(forma.getCboNivel2())) {
				//busca en DPN el registro que corresponde al nivel del combo seleccionado
				dpn = (DatosPerNiveles) findUniqueByProperties(DatosPerNiveles.class, "catNivel2.id.idNivel2=? " +
																					  "and catNivel3.id.idNivel3 =null " +
																					  "and catNivel4.id.idNivel4 =null " +
																					  "and catNivel5.id.idNivel5 =null", 
																					  Long.valueOf(forma.getCboNivel2()));
				
				if(dpn != null)
					lstUsuarioMove = (RelUsuarioNivel) findUniqueByProperty("datosPerNiveles",dpn,RelUsuarioNivel.class);
				
				//busca en DPN el registro que corresponde al nivel del combo dependencia (un nivel mas que el combo seleccionado)
				dpn = (DatosPerNiveles) findUniqueByProperties(DatosPerNiveles.class, "catNivel3.id.idNivel3=?  " +
																					  "and catNivel4.id.idNivel4 =null " +
																					  "and catNivel5.id.idNivel5 =null" ,
																					  Long.valueOf(forma.getCboDependencia()));
				if(dpn != null){
					lstUsuarioDep = (RelUsuarioNivel) findUniqueByProperty("datosPerNiveles",dpn,RelUsuarioNivel.class);
				idNivel= dpn.getCatNivel3().getId().getIdNivel3();
				}else{
					throw new FinanMadridException("No se encontro identificador para usuario de dependencia");
				}
			}else if (Parser.isCad(forma.getCboNivel1())) {
				//busca en DPN el registro que corresponde al nivel del combo seleccionado
				dpn = (DatosPerNiveles) findUniqueByProperties(DatosPerNiveles.class, "catNivel1.id.idNivel1=? " +
																					  "and catNivel2.id.idNivel2 =null " +
																					  "and catNivel3.id.idNivel3 =null " +
																					  "and catNivel4.id.idNivel4 =null " +
																					  "and catNivel5.id.idNivel5 =null", 
																					  Long.valueOf(forma.getCboNivel1()));
				if(dpn != null)
					lstUsuarioMove = (RelUsuarioNivel) findUniqueByProperty("datosPerNiveles",dpn,RelUsuarioNivel.class);
				
				//busca en DPN el registro que corresponde al nivel del combo dependencia (un nivel mas que el combo seleccionado)
				dpn = (DatosPerNiveles) findUniqueByProperties(DatosPerNiveles.class, "catNivel2.id.idNivel2=? " +
																					  "and catNivel3.id.idNivel3 =null " +
																					  "and catNivel4.id.idNivel4 =null " +
																					  "and catNivel5.id.idNivel5 =null", 
																					  Long.valueOf(forma.getCboDependencia()));
				if(dpn != null)
					lstUsuarioDep = (RelUsuarioNivel) findUniqueByProperty("datosPerNiveles",dpn,RelUsuarioNivel.class);
				idNivel= dpn.getCatNivel2().getId().getIdNivel2();
			}
			return ejecutaFunction(lstUsuarioMove,lstUsuarioDep,idNivel, forma);
//		}catch (Exception e) {
//			throw new FinanMadridException("Error al reasignar hijos");
//		}
	}
	private String ejecutaFunction(RelUsuarioNivel lstUsuarioMove, RelUsuarioNivel lstUsuarioDep, Long idNivel,DatosUsuarioComercialForm forma) throws FinanMadridException{
		try{
			MueveEstructuraNivSPCaller spCaller = new MueveEstructuraNivSPCaller(
					forma.getBean().getCatUsuarios().getUsuario(), 
					lstUsuarioDep.getCatUsuarios().getUsuario(),
					idNivel,
					
					forma.getBean().getDatosPerNiveles().getCatNivel1() != null ? forma.getBean().getDatosPerNiveles().getCatNivel1().getId().getIdNivel1() : 0L, 
					forma.getBean().getDatosPerNiveles().getCatNivel2() != null ? forma.getBean().getDatosPerNiveles().getCatNivel2().getId().getIdNivel2() : 0L, 
					forma.getBean().getDatosPerNiveles().getCatNivel3() != null ? forma.getBean().getDatosPerNiveles().getCatNivel3().getId().getIdNivel3() : 0L, 
					forma.getBean().getDatosPerNiveles().getCatNivel4() != null ? forma.getBean().getDatosPerNiveles().getCatNivel4().getId().getIdNivel4() : 0L,
					forma.getBean().getDatosPerNiveles().getCatNivel5() != null ? forma.getBean().getDatosPerNiveles().getCatNivel5().getId().getIdNivel5() : 0L,

					lstUsuarioMove.getDatosPerNiveles().getCatNivel1() != null ? lstUsuarioMove.getDatosPerNiveles().getCatNivel1().getId().getIdNivel1() : 0L, 
					lstUsuarioMove.getDatosPerNiveles().getCatNivel2() != null ? lstUsuarioMove.getDatosPerNiveles().getCatNivel2().getId().getIdNivel2() : 0L, 
					lstUsuarioMove.getDatosPerNiveles().getCatNivel3() != null ? lstUsuarioMove.getDatosPerNiveles().getCatNivel3().getId().getIdNivel3() : 0L, 
					lstUsuarioMove.getDatosPerNiveles().getCatNivel4() != null ? lstUsuarioMove.getDatosPerNiveles().getCatNivel4().getId().getIdNivel4() : 0L,
					lstUsuarioMove.getDatosPerNiveles().getCatNivel5() != null ? lstUsuarioMove.getDatosPerNiveles().getCatNivel5().getId().getIdNivel5() : 0L, 
					forma.getUser().getUsuario());
			
			ejecutarSP(spCaller);
			String respuesta = spCaller.getSalida();
			return respuesta;			
		}catch (Exception e) {
			throw new FinanMadridException("Error al ejecutar funcion");
		}
	}
	private void llenaTarifas(Object obj) {
		DatosUsuarioComercialForm forma = (DatosUsuarioComercialForm) obj;
		if (!Parser.isCad(forma.getHidLstTarifas()))
			return;
		String[] tarifas = forma.getHidLstTarifas().split("\\|");
		RelTarifaUsuario relTarifa;
		List<RelTarifaUsuario> lstDatos = new ArrayList<RelTarifaUsuario>();
		for (String string : tarifas) {
			relTarifa = new RelTarifaUsuario();
			relTarifa.setId(new RelTarifaUsuarioId());
			relTarifa.getId().setCatUsuarios(forma.getBean().getCatUsuarios());
			relTarifa.getId().setCatTarifas(new CatTarifas());
			relTarifa.getId().getCatTarifas().setCveTarifa(Parser.mkLong(string));
			lstDatos.add(relTarifa);
		}
		forma.getBean().setLstRelTarifasNew(lstDatos);
	}
	private void guardaTarifas(List<RelTarifaUsuario> lstRelTarifasNew,List<RelTarifaUsuario> lstRelTarifas) throws FinanMadridException{
		if (lstRelTarifasNew == null || lstRelTarifasNew.size() == 0)
			return;
		try {
			for (RelTarifaUsuario relTarNew : lstRelTarifasNew) {
				boolean is = false;
				for (RelTarifaUsuario relTarifaUsuario : lstRelTarifas) {
					if (relTarifaUsuario.getId().getCatTarifas().getCveTarifa().equals(relTarNew.getId().getCatTarifas().getCveTarifa()) &&  
						relTarifaUsuario.getId().getCatUsuarios().getIdUsuario().equals(relTarNew.getId().getCatUsuarios().getIdUsuario())){
						is = true;
					}
				} 
				if (!is){
					guardar(relTarNew);
				}
			}
		} catch (Exception e) {
			//catalogaError(e);
			throw new FinanMadridException("Error al guardar las tarifas");
		} 
	}

	private void eliminaTarifas(List<RelTarifaUsuario> lstRelTarifas, List<RelTarifaUsuario> lstRelTarifasNew) throws FinanMadridException {
		if (lstRelTarifas == null || lstRelTarifas.size() == 0)
			return;
		try {
			for (RelTarifaUsuario relTar : lstRelTarifas) {
				
				boolean is = false;
				for (RelTarifaUsuario relTarifaUsuarioNew : lstRelTarifasNew) {
					if (relTarifaUsuarioNew.getId().getCatTarifas().getCveTarifa().equals(relTar.getId().getCatTarifas().getCveTarifa()) &&  relTarifaUsuarioNew.getId().getCatUsuarios().getIdUsuario().equals(relTar.getId().getCatUsuarios().getIdUsuario())){
						is = true;
						break;
					}
				} 
				if (!is){
					eliminar(relTar);
//					relTarifaUsuarioExtDAO.delete(relTar);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al eliminar las tarifas");
		} 
	}
	private void llenaRamos(Object obj) {
		DatosUsuarioComercialForm forma = (DatosUsuarioComercialForm) obj;
		if (!Parser.isCad(forma.getHidLstRamos()))
			return;
		String[] ramos = forma.getHidLstRamos().split("\\|");
		FmatfTRelRamoNivel relRamo;
		List<FmatfTRelRamoNivel> lstDatos = new ArrayList<FmatfTRelRamoNivel>();
		for (String string : ramos) {
			relRamo = new FmatfTRelRamoNivel();
			relRamo.setId(new FmatfTRelRamoNivelId());
			relRamo.getId().setIdDatosPerNivel(forma.getBean().getDatosPerNiveles().getIdDatosPerNivel());
			relRamo.getId().setCveRamo(new Short(string));
			lstDatos.add(relRamo);
		}
		forma.getBean().setListaRamosNueva(lstDatos);
	}
	private void guardaRamos(List<FmatfTRelRamoNivel> lstRelRamosNuevos,List<FmatfTRelRamoNivel> lstRelRamos) throws FinanMadridException{
		if (lstRelRamosNuevos == null || lstRelRamosNuevos.size() == 0)
			return;
		try {
			for (FmatfTRelRamoNivel relRamoNuevo : lstRelRamosNuevos) {
				boolean is = false;
				for (FmatfTRelRamoNivel relRamo : lstRelRamos) {
					if (relRamo.getId().getCveRamo()== relRamoNuevo.getId().getCveRamo() &&
						relRamo.getId().getIdDatosPerNivel() == relRamoNuevo.getId().getIdDatosPerNivel()){
						is = true;
					}
				} 
				if (!is){
					guardar(relRamoNuevo);
				}
			}
		} catch (Exception e) {
			//catalogaError(e);
			throw new FinanMadridException("Error al guardar ramos");
		} 
	}

	private void eliminaRamos(List<FmatfTRelRamoNivel> lstRelRamos, List<FmatfTRelRamoNivel> lstRelRamosNuevos) throws FinanMadridException {
		if (lstRelRamos == null || lstRelRamos.size() == 0)
			return;
		try {
			for (FmatfTRelRamoNivel relRamo : lstRelRamos) {
				
				boolean is = false;
				for (FmatfTRelRamoNivel lstRelRamoNuevo : lstRelRamosNuevos) {
					if (lstRelRamoNuevo.getId().getCveRamo() == relRamo.getId().getCveRamo() &&
							lstRelRamoNuevo.getId().getIdDatosPerNivel() == relRamo.getId().getIdDatosPerNivel() ){
						is = true;
						break;
					}
				} 
				if (!is){
					eliminar(relRamo);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al eliminar las tarifas");
		} 
	}	
	public void setTarifaManejador(TarifaService tarifaManejador) {
		this.tarifaManejador = tarifaManejador;
	}

	public void setVehiculosManejador(VehiculosService vehiculosManejador) {
		this.vehiculosManejador = vehiculosManejador;
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}	
}
