package finanmadrid.comun.dominio.catalogos;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONArray;

/**
 * Objeto generador de JSON
 */
public class CatalogosJSON //extends Manejador 
{
//	private transient final CatCiudadesExtDAO ccdao = new CatCiudadesExtDAO();
//	private transient final CatEstadosDAO cedao = new CatEstadosDAO();
//	private transient final SqlVentasExtDAO svdao = new SqlVentasExtDAO();
//	private transient final RelTarifaVarianteExtDAO rtvdao = new RelTarifaVarianteExtDAO();
//	private transient final FactorSeguroVidaExtDAO fcSeguro = new FactorSeguroVidaExtDAO();
//	private AccesFinanciaManejador accesFinanciaManejador = new AccesFinanciaManejador();
//	private TarifasManejador tarifasManejador = new TarifasManejador();
//	private AdminUsrManejador adminUsrManejador = new AdminUsrManejador();

	/**
	 * 
	 * @param user
	 * @return
	 */
//	private String saveAnionJSON(CatUsuarios user) {
//		return convert(svdao.findAniosVenta(svdao.mkKeysHql(adminUsrManejador.getDatosFUsr(user))));
//	}

//	private void addRamo(List<RamoJson> ramos, SqlModelos model) {
//		for (RamoJson ramo : ramos) {
//			if (ramo.getCveRamo().intValue() == model.getId().getCatTiposRamo().getCveRamo().intValue()) {
//				return;
//			}
//		}
//		ramos.add(addRamoJson(model.getId().getCatTiposRamo()));
//	}

	/**
	 * 
	 * @param model
	 * @return
	 */
//	private List<SeguroJson> addSeguros(SqlModelos model) {
//		List<SeguroJson> seguros = new ArrayList<SeguroJson>();
//		List<SqlSegurosModelo> models = svdao.findSegAutosVenta(model.getId().getCatTiposRamo().getCveRamo(), model.getCatTipoVehiculo() == null ? 1L : model.getCatTipoVehiculo().getCveTipoVehiculo(), model.getId().getCatMarcas().getCveMarca(), model.getId().getCveModelo(), model.getId().getAnio());
//		for (SqlSegurosModelo smodel : models) {
//			SeguroJson sp = new SeguroJson();
//			sp.setPlazo(smodel.getId().getPlazo());
//			sp.setSeguro(smodel.getSeguro());
//			seguros.add(sp);
//		}
//		return seguros;
//	}

//	private ModelJson addModelJson(SqlModelos model) {
//		ModelJson node = new ModelJson();
//		node.setCveModelo(model.getId().getCveModelo());
//		node.setAnio(model.getId().getAnio());
//		node.setCveMarca(model.getId().getCatMarcas().getCveMarca());
//		node.setRamo(addRamoJson(model.getId().getCatTiposRamo()));
//		if (model.getCatTipoVehiculo() != null)
//			node.setCveTipoVehiculo(model.getCatTipoVehiculo().getCveTipoVehiculo());
//		node.setSeguros(addSeguros(model));
//		node.setDescripcion(model.getDescripcion());
//		return node;
//	}

	/**
	 * 
	 * @param user
	 * @return
	 */
//	private String saveMarcasJSON(CatUsuarios user) {
//		List<SqlModelos> models = svdao.findVentas(svdao.mkKeys(adminUsrManejador.getDatosFUsr(user)));
//		HashMap<Long, MarcaJson> marcas = new HashMap<Long, MarcaJson>();
//		for (SqlModelos model : models) {
//			if (!marcas.containsKey(model.getId().getCatMarcas().getCveMarca())) {
//				marcas.put(model.getId().getCatMarcas().getCveMarca(), addMarcaJson(model.getId().getCatMarcas()));
//			}
//			MarcaJson marca = marcas.get(model.getId().getCatMarcas().getCveMarca());
//			marca.getModels().add(addModelJson(model));
//			addRamo(marca.getRamos(), model);
//		}
//		return convert(marcas.values());
//	}

//	private List<Long> addPlanes(Long idTarifa) {
//		List<Long> planes = new ArrayList<Long>();
//		if (idTarifa == null)
//			return planes;
//		RelTarifaVariante rel = new RelTarifaVariante();
//		rel.setId(new RelTarifaVarianteId());
//		rel.getId().setCveTarifa(idTarifa);
//		List<RelTarifaVariante> catVar = rtvdao.findByIdTar(rel);
//		for (RelTarifaVariante var : catVar) {
//			if (var != null && var.getId() != null && var.getId().getCatVariantes() != null && var.getId().getCatVariantes().getIdVariante() != null) {
//				planes.add(var.getId().getCatVariantes().getIdVariante());
//			}
//		}
//
//		return planes;
//	}

	/**
	 * lista de condiciones json por tarifa
	 * 
	 * @param idTarifa
	 * @return
	 */
//	private List<CondicionJson> addCondiciones(Long idTarifa) {
//		List<CondicionJson> nodes = new ArrayList<CondicionJson>();
//		List<CondicionesTarifa> conds = tarifasManejador.getTarifasByIdTar(idTarifa);
//		for (CondicionesTarifa cond : conds) {
//			CondicionJson node = new CondicionJson();
//			node.setIdCondicion(cond.getIdCondicion());
//			node.setPlazoInicial(cond.getPlazoInicial());
//			node.setPlazoFinal(cond.getPlazoFinal());
//			node.setTasaBase(cond.getTasaBase());
//			node.setSobreTasa(cond.getSobreTasa());
//			node.setEnganche(cond.getEnganche());
//			node.setComisionPrescriptor(cond.getComisionPrescriptor());
//			node.setComisionApertura(cond.getComisionApertura());
//			node.setComisionUDI(cond.getComisionUDI());
//			nodes.add(node);
//		}
//		return nodes;
//	}

	/**
	 * crea objeto json de objeto persistente tipo vehiculo
	 * 
	 * @param tpVehiculo
	 * @return
	 */
//	private TipoVehiculoJson addTpVehiculo(CatTipoVehiculo tpVehiculo) {
//		if (tpVehiculo == null)
//			return null;
//		TipoVehiculoJson node = new TipoVehiculoJson();
//		node.setCveTipoVehiculo(tpVehiculo.getCveTipoVehiculo());
//		node.setDescripcion(tpVehiculo.getDescripcion());
//		return node;
//	}

	/**
	 * crea objeto json de objeto persistente ramo
	 * 
	 * @param ramo
	 * @return
	 */
//	private RamoJson addRamoJson(CatTiposRamo ramo) {
//		RamoJson node = new RamoJson();
//		node.setTiposVehiculo(new ArrayList<TipoVehiculoJson>());
//		node.setCveRamo(ramo.getCveRamo());
//		node.setDescripcion(ramo.getDescripcion());
//		return node;
//	}

	/**
	 * 
	 * @param user
	 * @return
	 */
//	private String saveTpVehsJSON(CatUsuarios user) {
//		List<CatTipoVehiculo> tpVehs = svdao.findTpVehsVenta(svdao.mkKeys(adminUsrManejador.getDatosFUsr(user)));
//		HashMap<Long, RamoJson> ramos = new HashMap<Long, RamoJson>();
//		for (CatTipoVehiculo tpVeh : tpVehs) {
//			if (!ramos.containsKey(tpVeh.getCatTiposRamo().getCveRamo())) {
//				ramos.put(tpVeh.getCatTiposRamo().getCveRamo(), addRamoJson(tpVeh.getCatTiposRamo()));
//			}
//			RamoJson ramo = ramos.get(tpVeh.getCatTiposRamo().getCveRamo());
//			ramo.getTiposVehiculo().add(addTpVehiculo(tpVeh));
//		}
//		return convert(ramos.values());
//	}

	/**
	 * genera catalogo json para tarifas por usuario
	 * 
	 * @param user
	 * @return
	 */
//	private String saveTarsJSON(CatUsuarios user) {
//		List<CatTarifas> tars = tarifasManejador.listTar(null, user, null, null);
//		List<TarifaJson> nodes = new ArrayList<TarifaJson>();
//		for (CatTarifas tar : tars) {
//			TarifaJson node = new TarifaJson();
//			node.setId(tar.getCveTarifa());
//			node.setTarifa(tar.getNombre());
//			node.setCondiciones(addCondiciones(tar.getCveTarifa()));
//			node.setPlanes(addPlanes(tar.getCveTarifa()));
//			nodes.add(node);
//		}
//		return convert(nodes);
//	}

	/**
	 * crea objeto json de objeto persistente marca
	 * 
	 * @param marca
	 * @return
	 */
//	private MarcaJson addMarcaJson(CatMarcas marca) {
//		MarcaJson node = new MarcaJson();
//		node.setModels(new ArrayList<ModelJson>());
//		node.setRamos(new ArrayList<RamoJson>());
//		node.setCveMarca(marca.getCveMarca());
//		node.setDescripcion(marca.getDescripcion());
//		return node;
//	}

	/**
	 * generar objetos con los parametros de venta para la capa de presentacion
	 */
//	private String saveAccFinanJSON() throws FinanMadridException {
//		try {
//			List<AccesorioJson> nodes = new ArrayList<AccesorioJson>();
//			for (AccesorioFinanciableBean af : accesFinanciaManejador.mkAccFinan()) {
//				AccesorioJson accj = new AccesorioJson();
//				accj.setDescripcion(af.getCatAccesoriosFinanciados().getDescripcion());
//				accj.setIdTipoPago(af.getCatTiposPago().getIdTipoPago());
//				accj.setCalculado(af.getCatAccesoriosFinanciados().getCalculado());
//				accj.setProveedores(addSupliers(af.getProveedores()));
//				nodes.add(accj);
//			}
//			return convert(nodes);	
//		} catch (Exception e) {
//			throw new FinanMadridException(e);
//		}
//		
//	}

	/**
	 * cadena json con la descripcion de estados y sus ciudades
	 * 
	 * @return
	 */
//	private String saveEdosJSON() {
//		List<EstadoJson> nodes = new ArrayList<EstadoJson>();
//		for (CatEstados estado : cedao.findAll()) {
//			EstadoJson edoj = new EstadoJson();
//			// edoj.setAbreviatura(estado.getAbreviatura());
//			edoj.setCveEstado(estado.getCveEstado());
//			edoj.setDescripcion(estado.getDescripcion());
//			edoj.setCiudades(new ArrayList<CiudadJson>());
//			List<CatCiudades> listCiudades = ccdao.findByEdo(estado.getCveEstado());
//			for (CatCiudades catCiudades : listCiudades) {
//				CiudadJson ciudadJson = new CiudadJson();
//				ciudadJson.setCveCiudad(catCiudades.getCveCiudad());
//				ciudadJson.setDescripcion(catCiudades.getDescripcion());
//				edoj.getCiudades().add(ciudadJson);
//			}
//			nodes.add(edoj);
//		}
//		return convert(nodes);
//	}

//	private String converSegVida() {
//		List<FactorSeguroVida> list = fcSeguro.findAll();
//		List<SeguroVidaJSon> listSeguro = new ArrayList<SeguroVidaJSon>();
//		for (FactorSeguroVida fc : list) {
//			SeguroVidaJSon seg = new SeguroVidaJSon();
//			seg.setPpt(fc.getId().getPtt());
//			seg.setEdad(fc.getId().getEdad());
//			seg.setPlazo(fc.getId().getPlazo());
//			listSeguro.add(seg);
//		}
//		return convert(listSeguro);
//	}

	/**
	 * lista de proveedores json de accesorios
	 * 
	 * @param provs
	 * @return
	 */
//	private List<ProveedorJson> addSupliers(List<ClaveDescripcion> provs) {
//		List<ProveedorJson> provjs = new ArrayList<ProveedorJson>();
//		if (provs == null)
//			return provjs;
//		for (ClaveDescripcion pnv : provs) {
//			ProveedorJson provj = new ProveedorJson();
//			provj.setProveedor(pnv.getDescripcion());
//			provj.setId(pnv.getClave());
//			provj.setMonto(accesFinanciaManejador.getMontoDB(pnv.getClave(), 1L));
//			provjs.add(provj);
//		}
//		return provjs;
//	}

	/**
	 * lista de catalogos json por usuario firmado en el sistema
	 * 
	 * @param user
	 * @return
	 * @throws Exception
	 */
//	public List<String> mkCatalogs(CatUsuarios user) throws Exception {
//		List<String> catalogs = new ArrayList<String>();
//		try {
//			catalogs.add("var estados = eval('({\"estados\":" + saveEdosJSON() + "})');");
//			catalogs.add("var accesorios = eval('({\"accesorios\":" + saveAccFinanJSON() + "})');");
//			catalogs.add("var tarifas = eval('({\"tarifas\":" + saveTarsJSON(user) + "})');");
//
//			catalogs.add("var tpVehs = eval('({\"tpVehs\":" + saveTpVehsJSON(user) + "})');");
//			catalogs.add("var marcas = eval('({\"marcas\":" + saveMarcasJSON(user) + "})');");
//			catalogs.add("var anios = eval('({\"anios\":" + saveAnionJSON(user) + "})');");
//			catalogs.add("var seguroVida = eval('({\"seguroVida\":" + converSegVida()// saveAnionJSON(user)
//					+ "})');");
//		} catch (Exception e) {
//			catalogaSiafaErrorParam(e, getClass().getName(), "mkCatalogs");
//			throw new FinanMadridException();
//		}
//		return catalogs;
//	}

	/**
	 * Method jsoniza
	 * 
	 * @param Collection
	 *            <?>
	 */
	public String convert(final Collection<?> lis) {
		JSONArray jsonArray = JSONArray.fromObject(lis);
		return jsonArray.toString();
	}

	/**
	 * Method jsoniza
	 * 
	 * @param List
	 *            <?>
	 */
	public String convert(final List<?> lis) {
		JSONArray jsonArray = JSONArray.fromObject(lis);
		return jsonArray.toString();
	}

	/**
	 * Method <b>convertToList</b>
	 * 
	 * @param arreglo
	 *            , classe<?>
	 * @return List<?>
	 */
	public static List<?> convertToList(final String arreglo, final Class<?> classe) {
		try {
			final JSONArray jsonArray = JSONArray.fromObject(arreglo);
			return JSONArray.toList(jsonArray, classe);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * 
	 * @param response
	 * @param lis
	 * @param i
	 */
	public void convert(final HttpServletResponse response, final List<?> lis, final Integer i) {
		JSONArray jsonArray = JSONArray.fromObject(lis);
		response.setContentType("application/json");
		response.setHeader("Cache-Control", "no-cache");
		PrintWriter pw;
		try {
			pw = response.getWriter();
			// System.out.println(" -  -  "+jsonArray.toString());
			pw.write("{ numReg:" + i + ", regs:" + jsonArray.toString() + "}");
			pw.flush();
			pw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Method <b>voaJson</b>
	 * 
	 * @param vo
	 * @return String
	 */
	public static String voaJson(Object vo) {
		JSONArray jsonArray = JSONArray.fromObject(vo);
		return jsonArray.toString();
	}
}
