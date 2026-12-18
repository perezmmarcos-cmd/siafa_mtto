
package finanmadrid.dominio.operacionesFinanmadrid;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.beans.amortizador.Aplazable;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.beans.apertura.cotizador.CotizadorBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.operaciones.AccesoriosFinanManejador;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.exceptions.CotizadorException;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.DAO.CatUsoVehiculoDAO;
import finanmadrid.persistencia.ext.pojo.VehiculosExt;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.operaciones.AntiguedadPlazoHqlFilter;
import finanmadrid.persistencia.filters.operaciones.EncontrarAnioHqlFilter;
import finanmadrid.persistencia.filters.operaciones.RangoCondicionesTarifaHqlFilter;
import finanmadrid.persistencia.filters.operadores.LocalizadoresHqlFilter;
import finanmadrid.persistencia.filters.vehiculos.AniosHqlFilter;
import finanmadrid.persistencia.filters.vehiculos.MarcasHqlFilter;
import finanmadrid.persistencia.filters.vehiculos.ModelosFilter;
import finanmadrid.persistencia.pojo.CatAntiguedadPlazo;
import finanmadrid.persistencia.pojo.CatIva;
import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.CatModalidades;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.CatModelosId;
import finanmadrid.persistencia.pojo.CatPagosLocalizador;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.CatTipoVehiculo;
import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.CatUsoVehiculo;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FactorSeguroVida;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBroker;
import finanmadrid.persistencia.pojo.FmatFTCatTipoVehiBroker;
import finanmadrid.persistencia.pojo.FmatFTCatTipoVehiBrokerId;
import finanmadrid.persistencia.pojo.FmatFTCatUsosBroker;
import finanmadrid.persistencia.pojo.FmatFTCatUsosBrokerId;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTRelRamoNivel;
import finanmadrid.persistencia.pojo.PlazosMaximos;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelModalidadTipo;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;
import finanmadrid.persistencia.pojo.seguros.FmatfTSegurosGratis;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FormatNumber;

/**
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class VehiculosManejador extends SiafaManejador implements VehiculosService {
	private static Log log = LogFactory.getLog(VehiculosManejador.class);
	
	private FilterService filterService;
	private AccesoriosFinanService accesoriosFinanManejador;
	private AmortizaManejador amortizaManejador;
	private CostoAnualTotalManejador catManejador = new CostoAnualTotalManejador();
	
	private CatUsoVehiculoDAO usoVeDAO = new CatUsoVehiculoDAO();
	private TarifaService tarifaManejador;
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.servicios.PermisosVendedorService#obtenerRamos(finanmadrid.persistencia.pojo.DatosPerNiveles)
	 */
	@Override
	public List<ClaveDescripcion> consultarCatalogoRamos(final CatUsuarios usuario) throws FinanMadridException {
		log.debug("Consutaltando catalogo de ramos del vendedor con usuario "+usuario.getUsuario());
		try {
			RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) findUniqueByProperty("catUsuarios", usuario, RelUsuarioNivel.class);
			List<FmatfTRelRamoNivel> ramosList = (List<FmatfTRelRamoNivel>) findByProperty("datosPerNiveles.idDatosPerNivel", relUsuarioNivel.getDatosPerNiveles().getIdDatosPerNivel(), FmatfTRelRamoNivel.class);
			List<ClaveDescripcion> nombreValorList = new ArrayList<ClaveDescripcion>();
			for (FmatfTRelRamoNivel catTiposRamo : ramosList) {
				nombreValorList.add(new ClaveDescripcion(catTiposRamo.getCatTiposRamo().getCveRamo(), catTiposRamo.getCatTiposRamo().getDescripcion()));
			}
			return nombreValorList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}
	public FmatFTCatUsosBroker consultarUso(Long cveUso,Long cveRamo, Long cveTipoVehiculo,Long broker) throws FinanMadridException {
		log.debug("Consultando catalogo de usos para Lorant");
		try {
			
			FmatFTCatTipoVehiBrokerId idVehiBroker = new FmatFTCatTipoVehiBrokerId();
			idVehiBroker.setCveTipoVehiculo(cveTipoVehiculo);
			idVehiBroker.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(broker));
			
			FmatFTCatTipoVehiBroker tipoVehiBroker = new FmatFTCatTipoVehiBroker ();
			tipoVehiBroker = (FmatFTCatTipoVehiBroker) findById(idVehiBroker, FmatFTCatTipoVehiBroker.class);
			
			FmatFTCatUsosBrokerId id = new FmatFTCatUsosBrokerId();
			id.setIdUso(cveUso);
			id.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(broker));
			id.setIdTipoUnidad(tipoVehiBroker.getIdTipoUnidadBroker());;
			FmatFTCatUsosBroker catUsos  =(FmatFTCatUsosBroker)  findUniqueByProperty("id",id, FmatFTCatUsosBroker.class);
			return catUsos;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}	
	public FmatFTCatModeloBroker consultarModeloBroker(Long cveModelo, Long anio ) throws FinanMadridException {
		log.debug("Consutaltando catalogo de modelo por broker para Lorant");
		try {
			FmatFTCatModeloBroker modelo = new FmatFTCatModeloBroker();
			
			
			modelo = (FmatFTCatModeloBroker)findUniqueByProperty("id.catModelos.id.cveModelo",cveModelo,FmatFTCatModeloBroker.class);
								
			return modelo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}	
	public List<ClaveDescripcion> consultarUsos(Long broker, int tipoVehiculo ) throws FinanMadridException {
		log.debug("Consultando catalogo de usos para Lorant");
		try {
			Long tipoVehiculoL = new Long (tipoVehiculo);
			FmatFTCatTipoVehiBrokerId id = new FmatFTCatTipoVehiBrokerId();
			
			id.setCveTipoVehiculo(tipoVehiculoL);
			id.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(broker));
			
			FmatFTCatTipoVehiBroker tipoVehiBroker = new FmatFTCatTipoVehiBroker ();
			tipoVehiBroker = (FmatFTCatTipoVehiBroker) findById(id, FmatFTCatTipoVehiBroker.class);
			
			List <FmatFTCatUsosBroker> catUsosList  =(List<FmatFTCatUsosBroker>)  findByProperties(FmatFTCatUsosBroker.class, "id.idTipoUnidad =? and id.fmatfTCatTipoBroker.idTipoBroker =? ",
					tipoVehiBroker.getIdTipoUnidadBroker(), broker);
			
			
			List<ClaveDescripcion> nombreValorList = new ArrayList<ClaveDescripcion>();
			for (FmatFTCatUsosBroker catUsos : catUsosList) {
				nombreValorList.add(new ClaveDescripcion(catUsos.getId().getIdUso(), catUsos.getDescripcion()));
			}
			return nombreValorList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}
	
	public List<ClaveDescripcion> consultarUsosTarifas(int tipoVehiculo) throws FinanMadridException {
		log.debug("Consultando catalogo de usos para Lorant");
		try {
			Long tipoVehiculoL = new Long (tipoVehiculo);
			
			List<ClaveDescripcion> nombreValorList = new ArrayList<ClaveDescripcion>();
			
			if(tipoVehiculoL.equals(401L)){
				nombreValorList.add(new ClaveDescripcion(401L, "PARTICULAR"));
				nombreValorList.add(new ClaveDescripcion(402L, "CHOFER PRIVADO"));
			}else if(tipoVehiculoL.equals(402L)){
				nombreValorList.add(new ClaveDescripcion(403L, "CARGA TIPO B"));
			}else if(tipoVehiculoL.equals(403L)){
				nombreValorList.add(new ClaveDescripcion(401L, "PARTICULAR"));
			}else{
				nombreValorList.add(new ClaveDescripcion(401L, "PARTICULAR"));
				nombreValorList.add(new ClaveDescripcion(403L, "CARGA TIPO B"));
			}

			return nombreValorList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}
	
	public List<ClaveDescripcion> consultarUsosMpafre() throws FinanMadridException {
		log.debug("Consutaltando catalogo de usos para Mapfre");
		try {
			
			List <CatUsoVehiculo> catUsosList  =(List<CatUsoVehiculo>) usoVeDAO.findAll(); 
			List<ClaveDescripcion> nombreValorList = new ArrayList<ClaveDescripcion>();
			
			
			for (CatUsoVehiculo catUsos : catUsosList) {
				nombreValorList.add(new ClaveDescripcion(catUsos.getCveUsoVehiculo(),catUsos.getDescripcion()));
			}
			return nombreValorList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}
	
	public List<FmatfTRelRamoNivel> consultarCatalogoRamosObj(final CatUsuarios usuario) throws FinanMadridException {
		log.debug("Consutaltando catalogo de ramos: "+usuario.getUsuario());
		try {
			RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) findUniqueByProperty("catUsuarios", usuario, RelUsuarioNivel.class);
			List<FmatfTRelRamoNivel> ramosList = (List<FmatfTRelRamoNivel>) findByProperty("datosPerNiveles.idDatosPerNivel", relUsuarioNivel.getDatosPerNiveles().getIdDatosPerNivel(), FmatfTRelRamoNivel.class);
			
			return ramosList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}	
	public List<CatTiposRamo> consultarCatalogoRamosDisponibles(final CatUsuarios usuario, String ids) throws FinanMadridException {
		log.debug("Consutaltando catalogo de ramos: "+usuario.getUsuario());
		try {
			List <CatTiposRamo> listaRamosDisponibles = new ArrayList<CatTiposRamo>();
			if (ids.length() == 0){
				CatTiposRamo tipoRamo = new CatTiposRamo();
				listaRamosDisponibles =(List <CatTiposRamo>)  findByExample(tipoRamo);
			}else{
				CatTiposRamo tipoRamo = new CatTiposRamo();
				String condicion ="cveRamo not in (" + ids +")";
				listaRamosDisponibles = (List <CatTiposRamo>)  findByWhere(condicion, CatTiposRamo.class); 
			}
			
			return listaRamosDisponibles;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.VehiculosService#consultarMarcas(java.lang.Long)
	 */
	@Override
	public List<CatMarcas> consultarMarcas(final Long cveRamo) throws FinanMadridException {
		log.debug("Consultando marcas de vehiculo con tipo ramo "+cveRamo);
		try {
			return (List<CatMarcas>) filterService.findByHqlFilter(new MarcasHqlFilter(cveRamo));	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar marcas de vehiculo.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.VehiculosService#consultarMarcas(java.lang.Long)
	 */
	@Override
	public List<ClaveDescripcion> consultarMarcasParametros(final Long cveRamo, final Long anio) throws FinanMadridException {
		log.debug("Consultando marcas de vehiculo con tipo ramo "+cveRamo);
		try {
			List<CatMarcas> marcas = new ArrayList<CatMarcas>();
			MarcasHqlFilter marcasHql = new MarcasHqlFilter(cveRamo, anio);
			marcasHql.setSort("cm.descripcion", SortDirection.ASCENDENTE);
			marcas = (List<CatMarcas>) filterService.findByHqlFilter(marcasHql);
			List<ClaveDescripcion> nombreValorList = new ArrayList<ClaveDescripcion>();
			for (CatMarcas catMarcas : marcas) {
				if(!catMarcas.getBloqueado())
					nombreValorList.add(new ClaveDescripcion(catMarcas.getCveMarca(), catMarcas.getDescripcion()));
			}
			//return (List<ClaveDescripcion>) filterService.findByHqlFilter(new MarcasHqlFilter(cveRamo));
			return nombreValorList;
		} catch (Exception e) {
			throw new FinanMadridException("Error al consultar marcas de vehiculo.");
		}
	}	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.VehiculosService#consultarMarcas(java.lang.Long)
	 */
	@Override
	public List<ClaveDescripcion> consultarMarcasParametrosAP(final Long cveRamo, final Long anio, Long cveMarca) throws FinanMadridException {
		log.debug("Consultando marcas de vehiculo con tipo ramo "+cveRamo);
		try {
			List<CatMarcas> marcas = new ArrayList<CatMarcas>();
			MarcasHqlFilter marcasHql = new MarcasHqlFilter(cveRamo, anio);
			marcasHql.setSort("cm.descripcion", SortDirection.ASCENDENTE);
			marcas = (List<CatMarcas>) filterService.findByHqlFilter(marcasHql);
			List<ClaveDescripcion> nombreValorList = new ArrayList<ClaveDescripcion>();
			for (CatMarcas catMarcas : marcas) {
				if(catMarcas.getBloqueado())//si esta marcado como bloqueado
				{
					if(cveMarca.equals(catMarcas.getCveMarca()))//si la marca actual esta bloqueada la agrega						
					{
						nombreValorList.add(new ClaveDescripcion(catMarcas.getCveMarca(), catMarcas.getDescripcion()));
					//	System.out.println("es la misma ");
					}
				}else {
					nombreValorList.add(new ClaveDescripcion(catMarcas.getCveMarca(), catMarcas.getDescripcion()));	
				}
				
			}
			//return (List<ClaveDescripcion>) filterService.findByHqlFilter(new MarcasHqlFilter(cveRamo));
			return nombreValorList;
		} catch (Exception e) {
			throw new FinanMadridException("Error al consultar marcas de vehiculo.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.VehiculosService#consultarAnios(java.lang.Long)
	 */
	@Override
	public List<Long> consultarAnios(final Long cveRamo) throws FinanMadridException {
		log.debug("Consultando anios de cualquier modelo del ramo "+cveRamo);
		try {
			return (List<Long>) filterService.findByHqlFilter(new AniosHqlFilter(cveRamo));	
		} catch (Exception e) {
			throw new FinanMadridException("Error al consultar anios.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.VehiculosService#consultarModelos(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<CatModelos> consultarModelos(final Long cveRamo, final Long cveMarca, final Long anio) throws FinanMadridException {
		log.debug("Consultando modelos "+cveRamo);
		try {
			return (List<CatModelos>) findByProperties(CatModelos.class, "id.catTiposRamo.cveRamo = ? and id.catMarcas.cveMarca = ? and id.anio = ? and id.cveModelo > 0", cveRamo, cveMarca, anio);
				
		} catch (Exception e) {
			throw new FinanMadridException("Error al consultar modelos.");
		}
	}
	
	@Override
	public List<CatModelos> consultarModelosLorant(final Long cveRamo, final Long cveMarca, final Long anio) throws FinanMadridException {
		log.debug("Consultando modelos "+cveRamo);
		try {
			return (List<CatModelos>) findByProperties(CatModelos.class, "id.catTiposRamo.cveRamo = ? and id.catMarcas.cveMarca = ? and id.anio = ? and id.cveModelo < 0", cveRamo, cveMarca, anio);
		} catch (Exception e) {
			throw new FinanMadridException("Error al consultar modelos.");
		}
	}	
	public List<CatModelos> consultaModelosBroker(final Long cveRamo, final Long cveMarca, final Long anio, Long broker)throws FinanMadridException {
		try{
			return (List<CatModelos>) filterService.findBySqlFilter(new ModelosFilter(cveRamo,cveMarca,anio,broker));
		}catch (Exception e ){
			throw new FinanMadridException("Error al consultar modelos broker.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operacionesFinanmadrid.VehiculosService#consultarModelo(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public CatModelos consultarModelo(Long cveModelo, Long cveRamo, Long cveMarca, Long anio) throws FinanMadridException {
		log.debug("Consultando modelos "+cveRamo);
		try {
			return (CatModelos) findUniqueByProperties(CatModelos.class, "id.catTiposRamo.cveRamo = ? and id.catMarcas.cveMarca = ? and id.anio = ? and id.cveModelo = ? ", cveRamo, cveMarca, anio, cveModelo);
				
		} catch (Exception e) {
			throw new FinanMadridException("Error al consultar modelos.");
		}
	}
	
	
	@Override
	public CatModalidades getModalidad(final Long tpVehi) throws FinanMadridException {
		try {
			CatModalidades catModalidades = null;
			CatTipoVehiculo tv = (CatTipoVehiculo) findById(tpVehi,CatTipoVehiculo.class);
			RelModalidadTipo rmt = (RelModalidadTipo) findUniqueByProperty("id.catTipoVehiculo", tv, RelModalidadTipo.class);
			if (rmt != null){
				catModalidades = rmt.getId().getCatModalidades();
			}
			return catModalidades;
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
	}

	
	@Override
	public List<ClaveDescripcion> consultaAnios(int ramo, String usado) throws FinanMadridException {
		int c = Calendar.getInstance().get(Calendar.YEAR);
		return mkAnios(c - offset(usado), c + 1, ramo);
	}
	
	private int offset(String usado) throws FinanMadridException {
		//CatAntiguedadPlazoExtDAO apdao = new CatAntiguedadPlazoExtDAO();
		//Long months = null;
		List<CatAntiguedadPlazo> listCatAnt = new ArrayList<CatAntiguedadPlazo>();
		AntiguedadPlazoHqlFilter antiguedadPlazoHqlFilter = new AntiguedadPlazoHqlFilter(usado);
		listCatAnt = (List<CatAntiguedadPlazo>) filterService.findByHqlFilter(antiguedadPlazoHqlFilter);
		//months = listCatAnt.get(0).getIdAntiguedad();
		//for(CatAntiguedadPlazo catAnt : listCatAnt){
		//months = catAnt.getIdAntiguedad();
		//}
		//Long months = apdao.mkLastTp(usado);
		if (listCatAnt.get(0).getIdAntiguedad() == null)
			return 2;
		return listCatAnt.get(0).getIdAntiguedad().intValue();
	}
	
	public List<ClaveDescripcion> mkAnios(int inicio, int fin, int ramo) throws FinanMadridException {
		List<ClaveDescripcion> listaRet = new ArrayList<ClaveDescripcion>();

		EncontrarAnioHqlFilter encontrarAnioHqlFilter = new EncontrarAnioHqlFilter(new Long(inicio), new Long(fin), new Long(ramo));
		//CatModelosExtDAO modDAO = new CatModelosExtDAO();
		List<Long> listaAnios = (List<Long>) filterService.findByHqlFilter(encontrarAnioHqlFilter);
		//List<Long> listaAnios = modDAO.findYears(new Long(inicio), new Long(fin), new Long(ramo));
		if (listaAnios != null) {
			for (int i = listaAnios.size() - 1; i > -1; i--) {
				listaRet.add(new ClaveDescripcion(listaAnios.get(i), listaAnios.get(i).toString()));
			}
		}
		return listaRet;
	}
	
	/**
	 * 
	 * @param anio
	 * @param use
	 * @return
	 * @throws FinanMadridException 
	 */
	public Long plazoAge(Long anio, String use) throws FinanMadridException {
		if (anio == null)
			return null;
		int age = Calendar.getInstance().get(Calendar.YEAR) - anio.intValue();
		if (age < 0)
			return getMaxID(CondicionesTarifa.class, "plazoFinal"); 
		//conTarDAO.findMax();
		CatAntiguedadPlazo catAPla = (CatAntiguedadPlazo) findUniqueByProperty("idAntiguedad", new Long(age), CatAntiguedadPlazo.class);
		//CatAntiguedadPlazo catAPla = catAPlaDAO.findById(new Long(age));
		if (catAPla == null)
			return null;
		if (use.equals("S"))
			return catAPla.getUsado();
		return catAPla.getNuevo();
	}
	
	public Long[] mkObtienePlazos(Long year, Long tarifa, String usado) throws FinanMadridException{
		try {		// identifica tipo de tarifa
			Long[] s = null;
			if (usado.equals("NO")){//Busca en condiciones por ser modelo nuevo
				return buscaPlazosCondiciones(tarifa);
			}else{//BUSCA EN PLAZOS MAXIMOS PARA AUTOS SEMINUEVOS
				PlazosMaximos plazosMaximosQry = new PlazosMaximos();
				PlazosMaximos plazosMaximosRes = new PlazosMaximos();
				plazosMaximosQry.setCveTarifa(tarifa);
				plazosMaximosQry.setModelo(new Long(year));
				plazosMaximosRes = (PlazosMaximos) findUniqueByProperties(PlazosMaximos.class, "cveTarifa = ? and modelo = ?", plazosMaximosQry.getCveTarifa(), plazosMaximosQry.getModelo());
				
				
				
				if (plazosMaximosRes != null) {
					s = new Long[2];
					s[0] = plazosMaximosRes.getPlazoMin();
					s[1] = plazosMaximosRes.getPlazoMax();
				}
//				else{//si no hay plazos maximos busca en condiciones
//					s = buscaPlazosCondiciones(tarifa);	
//				}
				return s;
			}
	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener plazos");
		}
	}
	public Long[] buscaPlazosCondiciones(Long tarifa)  throws FinanMadridException{
		Long range[] = null;
		RangoCondicionesTarifaHqlFilter condicionesTarifaHqlFilter = new RangoCondicionesTarifaHqlFilter(tarifa);
		List<Object[]> plzs = (List<Object[]>) filterService.findByHqlFilter(condicionesTarifaHqlFilter);//Aqui solo se debe tomar el dato de condiciones_tarifa
		for (Object[] plazo : plzs)
		{
			if (plazo[1] == null || plazo[0] == null)
				break;
			range = new Long[2];
			range[0] = (Long) plazo[1];
			//Se asigna el limite superior con el resultado de la consulta a Condiciones_tarifa
			range[1] =  (Long) plazo[0];
			return range;
		}
		return range;
	}

	/**
	 * calcula el monto de la comision por la condicion de la tarifa y la parte
	 * financiada del auto
	 * 
	 * @param plazo
	 * @param tarifa
	 * @param auto
	 * @param idCotizacion
	 * @return
	 * @throws FinanMadridException 
	 */
	public double mkComAper(Long plazo, Long tarifa, Double auto, Long idCotizacion) throws FinanMadridException {
		if (plazo == null || tarifa == null || auto == null)
			return 0;
		CondicionesTarifa conTar = (CondicionesTarifa) findUniqueByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? and ? between plazoInicial and plazoFinal", tarifa, plazo);
		//CondicionesTarifa conTar = conTarDAO.findMonth(plazo, tarifa);
		//return Parser.round((1 + OperacionesManejador.getIva(null, null, null, null)) * conTar.getComisionApertura() * auto / 100);
		return Parser.round((1 + OperacionesManejador.getIva(null, null, idCotizacion, null)) * conTar.getComisionApertura() * auto / 100);
	}
	
	/**
	 * calcula el monto de la comision por la condicion de la tarifa y la parte
	 * financiada del auto
	 * 
	 * @param plazo
	 * @param tarifa
	 * @param auto
	 * @param iva
	 * @return
	 * @throws FinanMadridException 
	 */
	public double mkComAper(Long plazo, Long tarifa, Double auto, Double iva) throws FinanMadridException {
		if (plazo == null || tarifa == null || auto == null)
			return 0;
		CondicionesTarifa conTar = (CondicionesTarifa) findUniqueByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? and ? between plazoInicial and plazoFinal", tarifa, plazo);

		return Parser.round((1 + iva) * conTar.getComisionApertura() * auto / 100);
	}
	
	public Long getIdCotizacion(Long idProsOper) {
		Long idCotizacion;
		VwProsVehiculoCotizacion pvc = (VwProsVehiculoCotizacion) findUniqueByProperty("", idProsOper, VwProsVehiculoCotizacion.class);
		//VwProsVehiculoCotizacion pvc = vpvcDAO.findByPOper(idProsOper);
		idCotizacion = pvc.getCotizaciones().getIdCotizacion();
		
		return idCotizacion;
	}
	
	public CatIva findCatIva (Long iva){
		return (CatIva) findById(iva, CatIva.class);
		
	}
	
	/**
	 * metodo que obtiene el seguro de vida
	 * 
	 * @param age
	 * @param monto
	 * @param plazo
	 * @return
	 */
	public String montoInsLife(Long age, Double monto, Long plazo) {
		//List<FactorSeguroVida> catVida = facVidaDAO.findByPA(age, plazo);
		List<FactorSeguroVida> catVida = (List<FactorSeguroVida>) findByProperties(FactorSeguroVida.class, "id.edad = ? and id.plazo = ?", age, plazo);
		for (FactorSeguroVida facVida : catVida) {
			return Double.toString(Parser.round(((monto * facVida.getId().getPtt().doubleValue()) / 1000) + 50));
		}
		return "0";
	}
	
	public double[] iniTarifa(int plazo, int tarifa, int iva) throws FinanMadridException {
		double solve[] = new double[3];

		if (plazo <= 0 || tarifa <= 0)
			return solve;
		//CondicionesTarifa conTar =  conTarDAO.findMonth(new Long(plazo), new Long(tarifa));
		CondicionesTarifa conTar = (CondicionesTarifa) findUniqueByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? and ? between plazoInicial and plazoFinal", new Long(tarifa), new Long(plazo));
		solve[0] = conTar.getTasaBase().doubleValue();
		if (iva > 0){
			//solve[1] = OperacionesManejador.getIva((ivaDAO.findById(new Long(iva))).getValor(), null);
			CatIva catIva = (CatIva) findById(new Long(iva), CatIva.class);
			double cIva = catIva.getValor();
			solve[1] = getIva(cIva, null);
		}
		return solve;
	}
	
	public double getIva(double iva, Date at) throws FinanMadridException
	{
		Calendar cat = Calendar.getInstance();
		Calendar civa = Calendar.getInstance();
		//CatParametros param = cpdao.findParam("FECHA_NEW_IVA");
		CatParametros param = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ?", "FECHA_NEW_IVA");
		if(at != null)
		{
			cat.setTime(at);
		}
		if(param != null)
		{
			civa.setTime(Parser.mkDate(param.getValor()));
		}
		//TODO: Validar factor IVA
		if(cat.before(civa) && (iva == .11 || iva == .16))
		{	
			return iva -.01;
		}
		if(!cat.before(civa) && (iva == .10 || iva == .15))
		{
			return iva +.01;
		}
		return iva;
	}
	
	/**
	 * 
	 * @param tarifa
	 * @param plazo
	 * @param per
	 * @param veng
	 * @param vcar
	 * @param solve
	 * @throws FinanMadridException 
	 */
	public void minEng(Long tarifa, Long plazo, Double per, Double veng, Double vcar, String solve[]) throws FinanMadridException {
		//CondicionesTarifa conTar = mkCondicion(plazo, tarifa);
		CondicionesTarifa conTar = (CondicionesTarifa) findUniqueByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? and ? between plazoInicial and plazoFinal", new Long(tarifa), new Long(plazo));
		if (conTar == null) {
			return;
		}
		if (vcar != null) {
			if (per == null && veng != null) {
				per = veng / vcar * 100;
			} else if (per != null && veng == null) {
				veng = vcar * per / 100;
			}
		}
		if (per == null || conTar.getEnganche() > per) {
			solve[2] = "Enganche minimo: " + conTar.getEnganche();
		}
		if (veng != null) {
			solve[1] = veng.toString();
		}
		if (per != null) {
			solve[0] = per.toString();
		}
	}
	
	/**
	 * obtiene el monto a pagar en la operacion segun el proveedor
	 * 
	 * @param prov
	 *            proveedor de accesorio
	 * @param plazo
	 * @return
	 */
	public double getMontoDB(Long prov, Long plazo) {
		if (prov == null)
			return 0;
		CatPagosLocalizador find = new CatPagosLocalizador();
		//find.setCatProveedores(provDAO.findById(prov));
		find.setCatProveedores((CatProveedores) findById(prov, CatProveedores.class));
		if (find.getCatProveedores() == null)
			return 0;
		find.setPlazoMax(plazo);
		try {
			//find = cplDAO.mkBetter(find);
			//find = cplDAO.mkBetter(find);
			LocalizadoresHqlFilter hqlfilter = new LocalizadoresHqlFilter(find);
			
			List<CatPagosLocalizador> lstLoc = new ArrayList<CatPagosLocalizador>();
			lstLoc = (List<CatPagosLocalizador>) filterService.findByHqlFilter(hqlfilter);
			find = lstLoc.get(0);
			if (find == null)
				return 0;
			return find.getMonto();
		} catch (Exception e) {
			
		}
		return 0;
	}
	
	/**
	 * datos per niveles del objeto usuarios 
	 * excepcion: no aplica para navegacion (apertura, consulta) 
	 * @see SessionManejador.datosByUName(String user)
	 * @param usr
	 * @return
	 */
	public DatosPerNiveles getDatosFUsr(CatUsuarios usr)
	{
		RelUsuarioNivel find = new RelUsuarioNivel();
		find.setCatUsuarios(usr);
		//List<RelUsuarioNivel>runs = runDAO.findBy(find);
		List<RelUsuarioNivel>runs = (List<RelUsuarioNivel>) findByProperty("catUsuarios.idUsuario", find.getCatUsuarios().getIdUsuario(), RelUsuarioNivel.class);
		for(RelUsuarioNivel run : runs)
		{
			return run.getDatosPerNiveles();
		}
		return null;
	}
	
	/**
	 * obtiene los valores del parametro lista de longs 
	 * @param desc nombre del parametro
	 * @return
	 */
	public List<Long> getParamLIds(String desc)
	{
		List<Long> ids= new ArrayList<Long>();
		//CatParametros cp = getParam(desc);
		List<CatParametros> cp = (List<CatParametros>) findByProperty("descripcion", desc, CatParametros.class);
		CatParametros cpp = cp.get(0);
		if(cpp == null)
			return ids;
		String sids[] = cpp.getValor().split(",");
		for(String sid : sids)
		{
			Long id = Parser.mkLong(sid);
			if(id != null)
				ids.add(id);
		}
		return ids;
	}
	
	/**
	 * 
	 * @param dcar
	 * @param tar
	 * @param vcar
	 * @param eng
	 * @param paysTp
	 * @param access0
	 * @param access1
	 * @param iva
	 * @return
	 * @throws FinanMadridException
	 */
	public CotizadorBean mkBeanPdfCE(String dcar, String tar, String vcar, String eng, 
			String paysTp, String access0, String access1,
			String iva, String use, String leyenda,CotizadorBean cotizadorBean, Long anualidadesAdelantadas) throws FinanMadridException {
		try {
			CotizadorBean bean = null;
			if(cotizadorBean ==null) {
				bean = new CotizadorBean();
				bean.setAmortiza(new AmortizadorBean());	
				
			}else {
				bean = cotizadorBean;
			}
			
			if (dcar != null) {
				bean.setVehi(new VehiculosExt(new Vehiculos()));
				bean.getVehi().getVehi().setCatModelos(mkSModel(dcar));
			}
			bean.getVehi().getVehi().setUsado(use);
			bean.setVehValor(Parser.mkDouble(vcar));
			bean.setEnganchePer(Parser.mkDouble(eng));
			bean.setTarifa(Parser.mkLong(tar));
			bean.setIva(Parser.mkLong(iva));
			bean.setLeyendaBroker(leyenda);
			if (paysTp != null) {
				//VariantesManejador varHand = new VariantesManejador();
				mkSPay(paysTp, bean.getAmortiza());
			}

			if (access0 != null || access1 != null) {
				//AccesFinanciaManejador accHand = new AccesFinanciaManejador();
				bean.setListAccFinan(accesoriosFinanManejador.mkAccFinan());
				if (access0 != null){
					accesoriosFinanManejador.mkSAcces(access0, 0, bean.getListAccFinan());
				}
				if (access1 != null) {
					accesoriosFinanManejador.mkSAcces(access1, 1, bean.getListAccFinan());
				}
			}
			updPDF(bean);
//			bean.getAmortiza().
//			prepararDatos(segurosList, bean );
			List<VariantesExtra> catExtra = new ArrayList<VariantesExtra>();
			VariantesExtra extra = new VariantesExtra();
			for (PagoBean elem : bean.getPagos()) {
				if(elem.getExtra() != 0.0) {
					extra = new VariantesExtra();
					extra.setImportePago(elem.getExtra());
 					extra.setFechaPago(elem.getFin());
					catExtra.add(extra);	
				}
			}
			
			Double montoFinanciado=  getMontoFinanciado(bean,anualidadesAdelantadas,bean.getAmortiza().getImporteSeguroVidaDoceMeses(),bean.getAmortiza().getImporteSeguroAutoDoceMeses(),bean.getAmortiza().getPlazo());
			AccesorioFinanciableBean accComisionApert=getAccesorioFinanBean( bean.getListAccFinan(), AperturaConstantes.AccesoriosFinanciados.COMISION_APERTURA.getIdAcc().intValue()) ;
			
			Double ComisionApertura = new Double(new Double(accComisionApert.getMonto()));
//					bean.getListAccFinan().get(AperturaConstantes.AccesoriosFinanciados.COMISION_APERTURA.getIdAcc().intValue()-1).getMonto());
			AccesorioFinanciableBean accAsistFunera=getAccesorioFinanBean( bean.getListAccFinan(), AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue()) ;
			
			Double cat= catManejador.mkCatOpGenerico(
				catExtra,
				new Date(),//Date fechaCotizacion, 
				bean.getAmortiza().getTipoPoliza(),//String tipoPoliza, 
				bean.getAmortiza().getImporteSeguroVidaDoceMeses(),//Double importeSeguroVida, 
				bean.getAmortiza().getImporteSeguroAutoDoceMeses(),//Double importeSeguroAuto,
				bean.getAmortiza().getImporteSeguroExternoDoceMeses(),
				bean.getAmortiza().isSeguroExternoActivo(),//boolean seguroExternoActivo, 
				bean.getAmortiza().isSeguroGratisActivo(),//boolean seguroGratisActivo, 
				bean.getAmortiza().isSeguroContadoActivo(),//boolean seguroContadoActivo,
				new Double(accAsistFunera.getMonto()),
				//				new Double(bean.getListAccFinan().get(12).getMonto()),//Double importeAsistFuneraria,
				0.0,//Double montoSubsecuente,
				bean.getAmortiza().getPlazo(),//int plazo
				montoFinanciado,//new Double(bean.getMontoFinanciado()),
				bean.getAmortiza().getTasa(),
				bean.getAmortiza().getIva(),
				ComisionApertura,anualidadesAdelantadas
			);
			cat = FormatNumber.porcentaje(cat, 1);
			bean.setCat(cat);
//					catManejador.mkCat(bean.getMontoFinanciado(), null, bean.getPagos()));
			return bean;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
	}
	private Double getMontoFinanciado(CotizadorBean bean,Long anualidadesAdelantadas,Double vidaTemp,Double autoTemp,int plazo){

		Double vidaTempA = 0.0;
		Double autoTempA = 0.0;

		if(anualidadesAdelantadas > 0L ) {
			vidaTempA =vidaTemp/(anualidadesAdelantadas + 1);
			autoTempA =autoTemp/(anualidadesAdelantadas + 1);
			
			vidaTempA = (vidaTempA)*((plazo/12L));
			autoTempA = (autoTempA)*((plazo/12L));
		}
		
		Double montoFinanciadoCompleto = 0.0;bean.getCatMovtoBD();;
		if(bean.getListAccFinan().size() != 0){
			for (AccesorioFinanciableBean acc:bean.getListAccFinan()) {
				if("S".equals(acc.getFinan())) {
					if("Auto".contains(acc.getCatAccesoriosFinanciados().getDescripcion())||
						"Seguro de vida".equals(acc.getCatAccesoriosFinanciados().getDescripcion())) {
						
						if(anualidadesAdelantadas > 0L) {
							if("Seguro de vida".equals(acc.getCatAccesoriosFinanciados().getDescripcion())) {
								montoFinanciadoCompleto =montoFinanciadoCompleto +vidaTempA;
							}else {
								montoFinanciadoCompleto =montoFinanciadoCompleto +new Double(acc.getMonto());
							}
						}else {
							montoFinanciadoCompleto =montoFinanciadoCompleto +new Double(acc.getMonto());	
						}
						
					}else {
						
						if(anualidadesAdelantadas > 0L) {
							if("Seguro de auto".equals(acc.getCatAccesoriosFinanciados().getDescripcion())) {
								System.out.println("ACc finaciado:" +acc.getCatAccesoriosFinanciados().getDescripcion());
								System.out.println("Monto:" + acc.getMonto());
								montoFinanciadoCompleto =montoFinanciadoCompleto +autoTempA /1.16;
							}else if("Asistencia Funeraria".equals(acc.getCatAccesoriosFinanciados().getDescripcion())) {
								System.out.println("ACc finaciado:" +acc.getCatAccesoriosFinanciados().getDescripcion());
								System.out.println("Monto:" + acc.getMonto());
								Double funerarioTemp =new Double(acc.getMonto())/(anualidadesAdelantadas + 1);
								Double importeFunerario = (funerarioTemp)*((plazo/12L));
								montoFinanciadoCompleto =montoFinanciadoCompleto +importeFunerario /1.16;
							}else {
								System.out.println("ACc finaciado:" +acc.getCatAccesoriosFinanciados().getDescripcion());
								System.out.println("Monto:" + acc.getMonto());
								montoFinanciadoCompleto =montoFinanciadoCompleto +new Double(acc.getMonto()) /1.16;
							}
						}else {
							System.out.println("ACc finaciado:" +acc.getCatAccesoriosFinanciados().getDescripcion());
							System.out.println("Monto:" + acc.getMonto());
							montoFinanciadoCompleto =montoFinanciadoCompleto +new Double(acc.getMonto()) /1.16;
						}
						
					}
				}
					
			}
		}			
		
		DecimalFormat dfc = new DecimalFormat("####0.00");
		montoFinanciadoCompleto = Double.valueOf(dfc.format(montoFinanciadoCompleto));			
		
		return montoFinanciadoCompleto;
		
	}
	public void mkSPay(String spay, Aplazable bean)
	{
		bean.setPagos(new ArrayList<PagoBean>());
		String item[] = spay.split("\\|");
		if(item.length==0)
			return;
		Long plazo = Parser.mkLong(item[0]);
		if(plazo == null)
			return;
		bean.setPlazo(plazo.intValue());
		iniPagos(plazo, bean.getPagos());
		for(int i=1;i<item.length;i++)
		{
			String spays[] = item[i].split("-");
			if(spays.length<2)
				continue;
			Long inx = Parser.mkLong(spays[0]);
			if(inx==null || inx >= bean.getPagos().size())
				continue;
			PagoBean pago = new PagoBean();
			Double extra = Parser.mkDouble(spays[1]);
			if(extra == null)
				continue;
			pago.setExtra(extra);
			bean.getPagos().set(inx.intValue(), pago);
		}
		if(bean.getPagos().size() ==0)
			return;
		setDates(bean, Calendar.getInstance());
	}
	/**
	 * 
	 * @param dcar
	 * @param tar
	 * @param vcar
	 * @param eng
	 * @param paysTp
	 * @param access0
	 * @param access1
	 * @param iva
	 * @return
	 * @throws FinanMadridException
	 */
	public CotizadorBean mkBeanPdf(String use_, String dcar, String tar, String vcar, String eng, String paysTp
			, String access0, String access1, String iva, String comisionInteresIva,CotizadorBean cotizadorBean) throws FinanMadridException {
		try {
			CotizadorBean bean = null;
			if(cotizadorBean ==null) {
				bean = new CotizadorBean();
				bean.setAmortiza(new AmortizadorBean());	
				
			}else {
				bean = cotizadorBean;
			}
			
			if (dcar != null) {
				bean.setVehi(new VehiculosExt(new Vehiculos()));
				bean.getVehi().getVehi().setCatModelos(mkSModel(dcar));
			}
			bean.setComisionInteresIva(("".equals(comisionInteresIva)?0.0:Parser.mkDouble(comisionInteresIva)));
			bean.setVehValor(Parser.mkDouble(vcar));
			bean.setEnganchePer(Parser.mkDouble(eng));
			bean.setTarifa(Parser.mkLong(tar));
			bean.setIva(Parser.mkLong(iva));
			bean.setPlazoCarencia(recuperarPlazoCarencia(bean.getTarifa()));
			if (paysTp != null) {
				mkSPay(paysTp, bean.getAmortiza(),bean.getPlazoCarencia());
			}

			if (access0 != null || access1 != null) {
				//AccesFinanciaManejador accHand = new AccesFinanciaManejador();
				bean.setListAccFinan(accesoriosFinanManejador.mkAccFinan());
				if (access0 != null){
					accesoriosFinanManejador.mkSAcces(access0, 0, bean.getListAccFinan());
				}
				if (access1 != null) {
					accesoriosFinanManejador.mkSAcces(access1, 1, bean.getListAccFinan());
				}
			}
			bean.getVehi().getVehi().setUsado(use_);
			updPDF(bean);
			//sbean.getVehi().setAnio();
			bean.setCat(catManejador.mkCat(bean.getMontoFinanciado(), null, bean.getPagos()));
			if(bean.getComisionInteresIva()>0.0){
				double solve[] =this.iniTarifa(Parser.mkInteger(paysTp).intValue(), bean.getTarifa().intValue(),Parser.mkInteger(iva).intValue());
				tarifaManejador.guardarComisionInteresOrigenExterno(bean.getPagos(),bean.getMontoFinanciado(), bean.getPlazoCarencia(), bean.getPlazo(), new Date(),solve[0] / 100,solve[1]);
				bean.setMensualidad( bean.getMensualidad() + bean.getComisionInteresIva());
			}
				
			return bean;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
	}	
	
	private Long recuperarPlazoCarencia(Long tarifa) throws Exception  {
		FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ",tarifa);
		
		if(fmatfTRelCarenciaTarifa!=null){
			return fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo();
		}else 
			return null;
	}
	
	public CatModelos mkSModel(String model) {
		String dcars[] = model.split(",");
		if (dcars.length < 4)
			return null;
		Long year = Parser.mkLong(dcars[0]);
		Long cveMarca = Parser.mkLong(dcars[1]);
		Long cveRamo = Parser.mkLong(dcars[3]);
		Long cveModelo = Parser.mkLong(dcars[2]);
		if (year == null || cveMarca == null || cveRamo == null || cveModelo == null)
			return null;
		return mkModelo(year, cveMarca, cveRamo, cveModelo);
	}

	public CatModelos mkModelo(Long year, Long cveMarca, Long cveRamo, Long cveModelo) {
		CatModelosId id = new CatModelosId();
		id.setAnio(year);
		id.setCatMarcas((CatMarcas) findById(cveMarca, CatMarcas.class));
		id.setCatTiposRamo((CatTiposRamo) findById(cveRamo, CatTiposRamo.class));
		id.setCveModelo(cveModelo);
		return (CatModelos) findById(id, CatModelos.class);
	}
	
	public void mkSPay(String spay, Aplazable bean, Long plazoCarencia)
	{
		bean.setPagos(new ArrayList<PagoBean>());
		String item[] = spay.split("\\|");
		if(item.length==0)
			return;
		Long plazo = Parser.mkLong(item[0]);
		
		if(plazo == null)
			return;
//		List <CatParametros> params = (List<CatParametros>) findByProperty("descripcion", "PLAZO_RECORTADO", CatParametros.class);
//		String parametro="";
//		if(!params.isEmpty())
//			parametro =params.get(0).getValor();
//		
		if(plazoCarencia!=null)
			plazo= plazo -plazoCarencia;
			
		
		bean.setPlazo(plazo.intValue());
		iniPagos(plazo, bean.getPagos());
		for(int i=1;i<item.length;i++)
		{
			String spays[] = item[i].split("-");
			if(spays.length<2)
				continue;
			Long inx = Parser.mkLong(spays[0]);
			if(inx==null || inx >= bean.getPagos().size())
				continue;
			PagoBean pago = new PagoBean();
			Double extra = Parser.mkDouble(spays[1]);
			if(extra == null)
				continue;
			pago.setExtra(extra);
			bean.getPagos().set(inx.intValue(), pago);
		}
		if(bean.getPagos().size() ==0)
			return;
		setDates(bean, Calendar.getInstance());
	}
	
	public void iniPagos(Long plazo, List<PagoBean> pagos)
	{
		if(pagos == null)
			pagos = new ArrayList<PagoBean>();
		if(plazo == null)
			return;
		while(plazo < pagos.size())
		{
			pagos.remove(pagos.size() - 1);
		}			
		while(plazo > pagos.size())
		{
			pagos.add(new PagoBean());
		}
	}
	
	public void setDates(Aplazable bean, Calendar cal) 
	{
		List<PagoBean> pagos = bean.getPagos(); 
		for(PagoBean pago : pagos)
		{
			pago.setInit(cal.getTime());
			cal.add(Calendar.MONTH, 1);
			cal.add(Calendar.DAY_OF_MONTH, -1);
			pago.setFin(cal.getTime());
			cal.add(Calendar.DAY_OF_MONTH, 1);
		}
	}

	/**
	 * 
	 * @param bean
	 * @throws FinanMadridException 
	 */
	public void updPDF(CotizadorBean bean) throws FinanMadridException {
		if (bean.getTarifa() == null)
			return;
		Long plazo = new Long(bean.getPlazo());
		
		if (!verPlazo(plazo, bean.getTarifa(), bean.getEnganchePer(),bean.getVehi().getVehi().getUsado(),bean.getVehi().getAnio()))
			return;
		if (!enableCal(bean))
			return;
		bean.setEnganche(cashFPer(bean.getVehValor(), bean.getEnganchePer()));
		mkPagIni(bean);
		mkFinan(bean);
		try {
			mkAmortiza(bean);
		} catch (CotizadorException e) {
			e.printStackTrace();
			//catalogaSiafaErrorParam(e, "error.general");
		}
	}
	
	private boolean verPlazo(Long plazo, Long tarifa, Double enganche, String usado, String anio) throws FinanMadridException {
//		Long range[] = mkPlazo(tarifa, plazo);//ya no se toma el plazo que capturaron en pantalla para obtener el plazo maximo
		Long range[] = mkObtienePlazos(new Long(anio),  tarifa,  usado); 
				
		if (range == null)
			return false;
		CondicionesTarifa cond = mkCondicion(plazo, tarifa);//REvisar si esta validacion se sigue ocupando
		if (cond != null && cond.getEnganche() != null && (enganche == null || cond.getEnganche() > enganche))
			return false;
		return true;
	}
	
	private CondicionesTarifa mkCondicion(Long plazo, Long tarifa) throws FinanMadridException {
		if (plazo == null || tarifa == null)
			return null;
		//return findMonth(plazo, tarifa);
		CondicionesTarifa conTar = (CondicionesTarifa) findUniqueByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? and ? between plazoInicial and plazoFinal", tarifa, plazo);
		return conTar;
	}
	
	protected boolean enableCal(CotizadorBean bean) {
		if (bean.getVehValor() == null || bean.getVehValor() == 0)
			return false;
		return true;
	}
	
	private double cashFPer(double monto, double enga) {
		return Parser.round(monto * enga / 100);
	}
	
	protected void mkPagIni(CotizadorBean bean) {
		AccesoriosFinanManejador accFinanManejador = new AccesoriosFinanManejador();
		bean.setPagoInicio(Parser.round(bean.getEnganche()) + accFinanManejador.mkMontoTp(bean.getListAccFinan(), 1));
		bean.setPagoInsuraVeh(Parser.round(accFinanManejador.mkMontoTp(bean.getListAccFinan(), 2)));
	}
	
	protected void mkFinan(CotizadorBean bean) {
		AccesoriosFinanManejador accFinanManejador = new AccesoriosFinanManejador();
		bean.setMontoFinanciado(Parser.round(accFinanManejador.mkMontoTp(bean.getListAccFinan(), 0)));
	}
	
	protected void mkAmortiza(CotizadorBean bean) throws FinanMadridException {
		//amortizadorManejador.getCatalogaError().setErrores(getCatalogaError().getErrores());
		iniTarifa(bean);
		amortizaManejador.iniCotiza(bean);
		amortizaManejador.genMensual(bean.getAmortiza(), false);
		if (bean.getAmortiza().getMens() == 0) {
			//catalogaSiafaErrorParam(new CotizadorException(), "exceptionCotiza", "mensualidad");
			return;
		}
		bean.setMensualidad(Parser.round(bean.getAmortiza().getMens()));
		if (bean.getAmortiza().getMens() > 0) {
			bean.getAmortiza().setPagos(bean.getPagos());
			amortizaManejador.genMensualExtra(bean.getAmortiza());
			bean.setMensualidadExtra(Parser.round(bean.getAmortiza().getMensExt()));
			Calendar cal = Calendar.getInstance();
			cal.set(Calendar.DAY_OF_MONTH, 1);
			amortizaManejador.setDates(bean.getAmortiza(), cal);
			amortizaManejador.mkAmortiza(bean.getAmortiza());
			bean.setPagos(bean.getAmortiza().getPagos());
		}
		return;
	}
	
	private void iniTarifa(CotizadorBean bean) throws FinanMadridException {
		if (bean.getAmortiza() == null)
			bean.setAmortiza(new AmortizadorBean());
		int plazoCarencia=0;
		if(bean.getPlazoCarencia()!=null)
			plazoCarencia=bean.getPlazoCarencia().intValue();
		double solve[] = iniTarifa(bean.getPlazo().intValue()+plazoCarencia, bean.getTarifa().intValue(), bean.getIva().intValue());
		bean.getAmortiza().setTasa(solve[0]);
		bean.getAmortiza().setIva(solve[1]);
	}
	
	public String consultaURLImpresion ()throws FinanMadridException{
		CatParametros paramURL = (CatParametros)this.findUniqueByProperty("descripcion", "URL_COTIZACION", CatParametros.class);
		String url = paramURL.getValor();
		return url;
	}
	
	@Override
	public void guardarSeguroGratisMontoFecha(Long idProsOper, Double monto, Date fechaInicio, Date fechaFinal, Long indicador) throws FinanMadridException {
		//Session session = HibernateSessionFactory.getSession();
		//Transaction tx = session.beginTransaction();

		try {
			List<FmatfTSegurosGratis> lstSegGratis = (List<FmatfTSegurosGratis>) findByProperty("prospectoOperaciones.idProsOper", idProsOper, FmatfTSegurosGratis.class);
			if(lstSegGratis.size() != 0){
				//System.out.println("LOL");
				FmatfTSegurosGratis segGratis = lstSegGratis.get(0);
				segGratis.setFechaInicioSeguroGratis(fechaInicio);
				segGratis.setFechaFinalSeguroGratis(fechaFinal);
				segGratis.setMontoSeguroGratis(monto);
				segGratis.setEsSeguroGratis(indicador);
				actualizar(segGratis);
			}else{
				FmatfTSegurosGratis segGratis = new FmatfTSegurosGratis();
				Long idSegGratis = null;
				segGratis.setFechaInicioSeguroGratis(fechaInicio);
				segGratis.setFechaFinalSeguroGratis(fechaFinal);
				segGratis.setMontoSeguroGratis(monto);
				segGratis.setEsSeguroGratis(indicador);
				
				idSegGratis = getMaxID(FmatfTSegurosGratis.class, "idSegGratis");
				segGratis.setIdSegGratis(idSegGratis);
				
				ProspectoOperaciones prosOper = (ProspectoOperaciones) findById(idProsOper, ProspectoOperaciones.class);
				segGratis.setProspectoOperaciones(prosOper);
				insertar(segGratis);
			}
			//ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) findById(idProsOper, ProspectoOperaciones.class);
			//ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones)findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", idProsOper);
			//prospectoOperaciones.setMontoSeguroGratis(monto);
			//prospectoOperaciones.setFechaInicioSeguroGratis(fechaInicio);
			//prospectoOperaciones.setFechaFinalSeguroGratis(fechaFinal);
			//actualizar(prospectoOperaciones);
//			guardar(prospectoOperaciones);
			//ProspectoOperacionesDAO dao = new ProspectoOperacionesDAO();
			//dao.save(prospectoOperaciones);
			//tx.commit();
		} catch (Exception e) {
			//tx.rollback();
			e.printStackTrace();
			throw new FinanMadridException();
		}//finally {
			//session.close();
		//}
		
	}
	public boolean consultarParametros() throws FinanMadridException
	{
		CatParametros param = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ?", "BAN_HABILITA_SEMI_VEHIC");
		
		if(param != null)
		{System.out.println("DATOS:"+param.getValor());
			if("ACTIVO".equals(param.getValor())) 
				return true;
			else
				return false;
		}else
			return false;
	}
	protected AccesorioFinanciableBean getAccesorioFinanBean(List<AccesorioFinanciableBean> accs, int tp) {
		for (AccesorioFinanciableBean acc : accs) {
			if (tp == acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue())
				return acc;
		}
		return null;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setAccesoriosFinanManejador(AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}

	public void setAmortizaManejador(AmortizaManejador amortizaManejador) {
		this.amortizaManejador = amortizaManejador;
	}

	public void setCatManejador(CostoAnualTotalManejador catManejador) {
		this.catManejador = catManejador;
	}
	public void setTarifaManejador(TarifaService tarifaManejador) {
		this.tarifaManejador = tarifaManejador;
	}

}
