package finanmadrid.dominio.catalogos;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.operacionesFinanmadrid.VehiculosManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.catalogos.CatUnidadesForm;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.vehiculos.MarcasBrokerFilter;
import finanmadrid.persistencia.filters.vehiculos.ModelosBrokerFilter;
import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.MarcaDetalle;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.CatModelosId;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.FmatFTCatMarcaBroker;
import finanmadrid.persistencia.pojo.FmatFTCatMarcaBrokerId;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBroker;
import finanmadrid.persistencia.pojo.FmatFTCatModeloBrokerId;
import finanmadrid.persistencia.pojo.FmatFTCatRamoBroker;
import finanmadrid.persistencia.pojo.ModeloYBroker;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class CatUnidadesManejador extends SiafaManejador implements CatUnidadesService{
	private static Log log = LogFactory.getLog(VehiculosManejador.class);
	
	private FilterService filterService;	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatUnidadesService#guardarDatos(finanmadrid.forms.catalogos.CatUnidadesForm)
	 */
	@Override
	public void guardarDatos(CatUnidadesForm forma) throws FinanMadridException {
		Integer broker= new Integer(forma.getRadBroker());
		try {
			
			CatModelos model = llenaFiltos(forma);
			guardar(model);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		} 
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatUnidadesService#guardarDatos(finanmadrid.forms.catalogos.CatUnidadesForm)
	 */
	@Override
	public CatMarcas buscarMarca(CatMarcas marca) throws FinanMadridException {
		
		try {
			List<CatMarcas>  ListaMarcas =  (List<CatMarcas>)findByExample(marca);
			
			if(ListaMarcas.size()>0)
				return ListaMarcas.get(0);
			else
				return null;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		} 
	}
	public String  AltaMarca(Long idMarcaBroker, String descripcion, Long cveMarca,
			boolean bloqueado, long idTipoBroker) throws FinanMadridException {
		String resultado="La marca se registro Correctamente.";
		//es marca nueva
		if(cveMarca== null || cveMarca==0){
			 cveMarca =getSiafaDAO().getMinId(CatMarcas.class, "cveMarca");	
		}
		 
		//Busca si ya existe la marca
		CatMarcas marca = new CatMarcas();
		CatMarcas guardaMarca=new CatMarcas();guardaMarca.setCveMarca(cveMarca);
		
		marca = (CatMarcas )findById(cveMarca, CatMarcas.class);
		
		if (marca==null){
			//busca Marca broker
		
			// no existe la marca, valido si tampoco existe el idMarcaBroker
			List<FmatFTCatMarcaBroker>  ListaMarcaBroker =  (List<FmatFTCatMarcaBroker>)
					findByWhere("id.fmatfTCatTipoBroker.idTipoBroker = "+idTipoBroker+" and idMarcaBroker="+idMarcaBroker , FmatFTCatMarcaBroker.class);
			if(ListaMarcaBroker.size()!=0) {
				return ("El id Marca ya existe para otra marca ");
			}else {
				marca = new CatMarcas();
				marca.setCveMarca(cveMarca);
				marca.setBloqueado(bloqueado);
				marca.setDescripcion(descripcion);
				guardar(marca);		
			}
			
			FmatFTCatMarcaBrokerId id = new FmatFTCatMarcaBrokerId();
			id.setCatMarcas(marca);
			id.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(idTipoBroker));
			
			
			FmatFTCatMarcaBroker marcaBroker = new FmatFTCatMarcaBroker ();
			FmatFTCatMarcaBroker  marcaBrokerRes = null;
			
			marcaBroker.setId(id);
			marcaBroker.setIdMarcaBroker(idMarcaBroker);
			
			marcaBrokerRes = (FmatFTCatMarcaBroker)  findById(id, FmatFTCatMarcaBroker.class);
			
			if(marcaBrokerRes!=null){
				return "La marca "+descripcion+" ya existe para el broker seleccionado";
			}else{
				guardar (marcaBroker);	
			}
			
		}else{
//			Modifica marca
			if(!marca.getDescripcion().equals(descripcion) || marca.getBloqueado()!=bloqueado) {
//				this.flush();
				
				guardaMarca.setCveMarca(cveMarca);
				guardaMarca.setDescripcion(descripcion);
				guardaMarca.setBloqueado(bloqueado);	
				
				guardar(guardaMarca);
			}
			FmatFTCatMarcaBrokerId id = new FmatFTCatMarcaBrokerId();
			id.setCatMarcas(new CatMarcas());
			id.getCatMarcas().setCveMarca(cveMarca);
			id.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(idTipoBroker));
			
			FmatFTCatMarcaBroker marcaBroker = new FmatFTCatMarcaBroker ();
			FmatFTCatMarcaBroker  marcaBrokerRes = null;
			marcaBroker.setId(id);
			marcaBroker.setIdMarcaBroker(idMarcaBroker);
			//busca por idbroker y cve marca actual
			marcaBrokerRes = (FmatFTCatMarcaBroker)  findById(id, FmatFTCatMarcaBroker.class);
			
			if(marcaBrokerRes!=null){//busca otra marca con el mismo idbroker
				List<FmatFTCatMarcaBroker>  ListaMarcaBroker =  (List<FmatFTCatMarcaBroker>)
						findByWhere("id.fmatfTCatTipoBroker.idTipoBroker = "+idTipoBroker+" and idMarcaBroker="+idMarcaBroker , FmatFTCatMarcaBroker.class);
				
				FmatFTCatMarcaBroker buscaMarcaBroker = null;
				if(ListaMarcaBroker.size()!=0) {//busca si ya exist el idMarcaBroker
					buscaMarcaBroker= ListaMarcaBroker.get(0);
					//si es la misma marca y cambio el idMarcaBroker se guarda
					if(!buscaMarcaBroker.getIdMarcaBroker().equals(marcaBrokerRes.getIdMarcaBroker())) {
						if(buscaMarcaBroker.getId().getCatMarcas().getCveMarca().equals(marcaBrokerRes.getId().getCatMarcas().getCveMarca())) 
						{
							marcaBrokerRes.setIdMarcaBroker(idMarcaBroker);
							guardar(marcaBrokerRes);
						}else {
							System.out.println("No cambio el marcaBroker guarda");
							return "El id  Marca: "+idMarcaBroker+" ya existe para otra marca";
						}
				   }
//					else {
//					   if(buscaMarcaBroker.getId().getCatMarcas().getCveMarca().equals(marcaBrokerRes.getId().getCatMarcas().getCveMarca())) 
//						{
//						   resultado="No cambiaron datos";
//						}
//				   }
				}else {
					//no existe elnuevo idMarcaBroker, se puede actualizar
					marcaBrokerRes.setIdMarcaBroker(idMarcaBroker);
					guardar(marcaBrokerRes);
				}
				
			}else{
					guardar (marcaBroker);	
				}
		}
		
		return (resultado);
	}
	@Override
	public void AltaModelo(Long broker,String descripcion,Long cveMarca,Long anio,Long cveRamo,String idDescripcion,Long idTipo) throws FinanMadridException {
	
		Long cveModelo	= getSiafaDAO().getMinId(CatModelos.class, "id.cveModelo");
		//para alta de Cat_modelos
		CatModelosId id = new CatModelosId(cveModelo, new CatMarcas(cveMarca, null), anio,new CatTiposRamo(cveRamo, null));;
		CatModelos modelo = new CatModelos(id,descripcion);
		
		//Para alta de fmatf_t_CatModelos_broker
		CatModelosId idBrLor = new CatModelosId(cveModelo, new CatMarcas(cveMarca, null), anio,new CatTiposRamo(cveRamo, null));
		CatModelos modeloBrLor = new CatModelos(idBrLor,descripcion);
		FmatFTCatModeloBrokerId brId = new FmatFTCatModeloBrokerId();
		brId.setCatModelos(modeloBrLor);
		brId.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(broker));
	
		FmatFTCatModeloBroker modeloBroker = new FmatFTCatModeloBroker (); 
		modeloBroker.setId(brId);
		modeloBroker.setIdDescripcion(idDescripcion);
		modeloBroker.setIdTipo(idTipo);
		try {
			System.out.println("cveModelo en alta : "  + cveModelo);
			guardar(modelo);
			guardar(modeloBroker);
			
			getSiafaDAO().getSesion().flush();	

		} catch (Exception e) {
			e.printStackTrace();
			
			eliminar(modeloBroker);
			eliminar(modelo);
			
			throw new FinanMadridException();
		} 
	}
	public void GuardaModelo(Long broker,String descripcion,Long cveMarca,Long anio,Long cveRamo,String idDescripcion,Long idTipo, String cadena) throws FinanMadridException {
		
		if (Parser.isCad(cadena)) {
			String id[] = cadena.split("\\|");
			
			CatModelos catModelos = new CatModelos();
			catModelos.setId(new CatModelosId());
			
			if (!StringUtils.isEmpty(id[0])) {
				catModelos.getId().setCatTiposRamo(new CatTiposRamo());
				catModelos.getId().getCatTiposRamo().setCveRamo(Long.valueOf(id[0]));
			}
			if (!StringUtils.isEmpty(id[1])) {
				catModelos.getId().setCatMarcas(new CatMarcas());
				catModelos.getId().getCatMarcas().setCveMarca(Long.valueOf(id[1]));
			}
			if (!StringUtils.isEmpty(id[2])) {
				catModelos.getId().setAnio(Long.valueOf(id[2]));
			}
			if (Parser.isCad(id[3])) {
				catModelos.getId().setCveModelo(Parser.mkLong(id[3]));
			}
			
			CatModelosId idBrLor = new CatModelosId(catModelos.getId().getCveModelo(),catModelos.getId().getCatMarcas(),
													catModelos.getId().getAnio(), catModelos.getId().getCatTiposRamo());
			
			CatModelos modeloBrLor = new CatModelos(idBrLor,catModelos.getDescripcion());
			
			FmatFTCatModeloBrokerId brId = new FmatFTCatModeloBrokerId();
			brId.setCatModelos(modeloBrLor);
			brId.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(broker));
		
			FmatFTCatModeloBroker modeloBroker = new FmatFTCatModeloBroker (); 
			modeloBroker.setId(brId);
			
			modeloBroker = (FmatFTCatModeloBroker) findById(brId, FmatFTCatModeloBroker.class);
			if(!modeloBroker.getIdDescripcion().equals(idDescripcion))
				throw new FinanMadridException("No puede modificar el id descripcion, debe eliminar y dar de alta nuevamente");
			try {
				catModelos.setDescripcion(descripcion);
				
				modeloBroker.setIdDescripcion(idDescripcion);
				modeloBroker.setIdTipo(idTipo);
				
				guardar(catModelos);
				guardar(modeloBroker);

			} catch (Exception e) {
				e.printStackTrace();
//				throw new FinanMadridException();
			}
		}

	}
	public boolean ValidaIdDescripcion(String idDescripcion, Integer broker) throws FinanMadridException {
		
		List<FmatFTCatModeloBroker> listaDatos = new ArrayList<FmatFTCatModeloBroker>();
		try {
			listaDatos =  (List<FmatFTCatModeloBroker>) findByWhere("idDescripcion ='"+ idDescripcion + 
																	"' and id.fmatfTCatTipoBroker.idTipoBroker = "+ broker +"", FmatFTCatModeloBroker.class); 
			if(listaDatos.size() !=0)
				return true;
			else
				return false;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		} 
	}
	
	public boolean ValidaDescripcionBroker(String  idDescripcion,String descripcion, Integer broker,Long anio) throws FinanMadridException {
		
		List<CatModelos> listaDatos = new ArrayList<CatModelos>();
		try {
			ModelosBrokerFilter filter = new ModelosBrokerFilter(broker,idDescripcion, descripcion,anio);
			listaDatos = (List<CatModelos>) filterService.findBySqlFilter(filter);	;
		
			if(listaDatos.size() !=0)
				return true;
			else
				return false;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		} 
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatUnidadesService#eliminarUnidad(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public String eliminarUnidad(final Long anio, final Long cveMarca, final Long cveRamo, final Long cveModelo, final Long tipoBroker) throws FinanMadridException {
//		try {
		String respuesta="";
		CatModelos catModelos = (CatModelos)findUniqueByProperties(CatModelos.class, "id.anio = ? and id.catMarcas.cveMarca = ? and id.catTiposRamo.cveRamo = ? and id.cveModelo = ?", anio, cveMarca, cveRamo, cveModelo);
		
		FmatFTCatModeloBrokerId idBr = new FmatFTCatModeloBrokerId();
		
		idBr.setCatModelos(catModelos);
		idBr.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(tipoBroker));
		
		FmatFTCatModeloBroker modeloBroker = (FmatFTCatModeloBroker) findById(idBr, FmatFTCatModeloBroker.class);
		Vehiculos vehiculo = new Vehiculos();
		vehiculo.setCatModelos(catModelos);
		
		List<Vehiculos> vehiculos = (List<Vehiculos>) findByProperty("catModelos", vehiculo.getCatModelos(), Vehiculos.class);
		if(vehiculos.size()== 0){
			if(modeloBroker!= null)
				try {
					getSiafaDAO().getSesion().beginTransaction();
					getSiafaDAO().eliminar(modeloBroker);
					getSiafaDAO().eliminar(catModelos);
					getSiafaDAO().getSesion().flush();
					

				} catch (Exception e) {
					e.printStackTrace();
					
					throw new FinanMadridException();
				}	
		}else
			respuesta ="No se puede eliminar, existen registros relacionados";	
		
		return respuesta;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatUnidadesService#eliminarUnidad(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public String eliminarMarca(final Long cveMarca, 
			final Long tipoBroker, final Long idMarcaBroker) throws FinanMadridException {
//		try {
		String respuesta="Marca eliminada exitosamente";
		
//		List<Vehiculos> vehiculos = (List<Vehiculos>) findByWhere("catModelos.id.catMarcas.cveMarca="+cveMarca, Vehiculos.class);
				if(findByWhere("catModelos.id.catMarcas.cveMarca="+cveMarca, Vehiculos.class).isEmpty()) {
//		if(vehiculos.size()== 0){
			List<CatModelos> listaModelos = new ArrayList<CatModelos>();
			
			 listaModelos = (List<CatModelos>)findByProperties(CatModelos.class,
					" id.catMarcas.cveMarca = ? ",  cveMarca);
			 
			 if(listaModelos.size()!=0) {
				 return "Existen modelos asociados a la marca, debe borrar los modelos antes";
			 }

			FmatFTCatMarcaBrokerId id = new FmatFTCatMarcaBrokerId();
			id.setCatMarcas(new CatMarcas());
			id.getCatMarcas().setCveMarca(cveMarca);
			id.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(tipoBroker));
			
			
			FmatFTCatMarcaBroker  marcaBrokerRes = null;
			
			marcaBrokerRes = (FmatFTCatMarcaBroker)  findById(id, FmatFTCatMarcaBroker.class);
			 
			 
			 CatMarcas marca= new CatMarcas();
			 marca.setCveMarca(cveMarca);
			 
			 marca= (CatMarcas)findById(cveMarca, CatMarcas.class);
			 
				try {
					getSiafaDAO().getSesion().beginTransaction();
					getSiafaDAO().eliminar(marcaBrokerRes);
					getSiafaDAO().eliminar(marca);
					getSiafaDAO().getSesion().flush();
					

				} catch (Exception e) {
					e.printStackTrace();
					
					throw new FinanMadridException();
				}	
		}else
			respuesta ="No se puede eliminar, existen registros relacionados";	
		
		return respuesta;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatUnidadesService#consultar(finanmadrid.forms.catalogos.CatUnidadesForm)
	 */
	@Override
	public List consultar(CatUnidadesForm forma)  throws FinanMadridException {
		List lstDatos = new ArrayList<ModeloYBroker>();
		
		String idDescripcion = null;
		Integer broker =  new Integer (forma.getRadBroker());
		ModelosBrokerFilter filter = null;
				
		try {
			if(forma.getTxtIdDescripcion().length()== 0){
				idDescripcion = null;
			}else
				idDescripcion = forma.getTxtIdDescripcion();
			filter = new ModelosBrokerFilter(broker,idDescripcion , forma.getTxtDescripcion(),forma.getCboAnio());
			
			filter.setCveMarca(forma.getCboCveMarca());
			filter.setCveRamo(forma.getCboCveRamo());
			if(forma.getIdTipo()!=null && !forma.getIdTipo().equals(""))
				filter.setIdTipo(new Long(forma.getIdTipo()));
			lstDatos =(List<ModeloYBroker>) filterService.findBySqlFilter(filter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		} 
//		forma.setLstDatosUnidades(lstDatos);
		return lstDatos;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.CatUnidadesService#consultar(finanmadrid.forms.catalogos.CatUnidadesForm)
	 */
	@Override
	public List<MarcaDetalle> consultarMarcas(Integer broker, Integer idMarca, String descripcion)  throws FinanMadridException {
		log.debug("Consultando catalogo de ramos por broker:"+ broker);
		try {
	
				List<MarcaDetalle> marcas = new ArrayList<MarcaDetalle>();
				
				MarcasBrokerFilter marcasSql = new MarcasBrokerFilter(broker,idMarca,descripcion);
				marcasSql.setSort("cm.descripcion", SortDirection.ASCENDENTE);
				
				marcas = (List<MarcaDetalle>) filterService.findBySqlFilter(marcasSql);
				return marcas;
				
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}

	public static List<ClaveDescripcion> lstyear() {
		List<ClaveDescripcion> listaDatos = new ArrayList<ClaveDescripcion>();
		int miyear = Integer.valueOf(Parser.shYear(new Date()));
		int fin = miyear + 1;
		int ini = miyear - 7;
		for (int i = fin; i >= ini; i--) {
			listaDatos.add(new ClaveDescripcion(Integer.valueOf(i).longValue(), String.valueOf(i)));
		}
		return listaDatos;
	}

	public List<ClaveDescripcion> consultarCatalogoRamosBroker(int broker) throws FinanMadridException {
		log.debug("Consultando catalogo de ramos por broker:"+ broker);
		try {
			List<CatTiposRamo>ramos = null;
			List<ClaveDescripcion> nombreValorList = new ArrayList<ClaveDescripcion>();			
			
			if(broker ==0){//lorant y murguia
				ramos = (List<CatTiposRamo>) findAll(CatTiposRamo.class,"descripcion");
				for (CatTiposRamo ramo : ramos ){
					nombreValorList.add(new ClaveDescripcion(ramo.getCveRamo(),ramo.getDescripcion()));
				}		
			}else{//lorant o murguia
				List<FmatFTCatRamoBroker> ramoBroker = null;
				
				ramoBroker = (List<FmatFTCatRamoBroker>)  findByWhere("id.fmatfTCatTipoBroker.idTipoBroker = " + 
																String.valueOf(broker), FmatFTCatRamoBroker.class);
				for (FmatFTCatRamoBroker ramo : ramoBroker ){
					nombreValorList.add(new ClaveDescripcion(ramo.getId().getCatTiposRamo().getCveRamo(),ramo.getId().getCatTiposRamo().getDescripcion()));
					System.out.println(ramo.getId().getCatTiposRamo().getCveRamo());
				}
			}
			return nombreValorList;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}
	public List<ClaveDescripcion> consultarCatalogoMarcaXRamo(Integer broker) throws FinanMadridException {
		log.debug("Consultando catalogo de ramos por broker:"+ broker);
		try {
	
				List<MarcaDetalle> marcas = new ArrayList<MarcaDetalle>();
				
				MarcasBrokerFilter marcasSql = new MarcasBrokerFilter(broker,null,null);
				marcasSql.setSort("cm.descripcion", SortDirection.ASCENDENTE);
				
				marcas = (List<MarcaDetalle>) filterService.findBySqlFilter(marcasSql);
				List<ClaveDescripcion> nombreValorList = new ArrayList<ClaveDescripcion>();
				for (MarcaDetalle catMarcas : marcas) {
					nombreValorList.add(new ClaveDescripcion(catMarcas.getCveMarca(), catMarcas.getDescripcion()));
				}
				return nombreValorList;
				
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}
	
	private CatModelos llenaFiltos(CatUnidadesForm forma) {
		CatModelos catModelos = new CatModelos();
		catModelos.setId(new CatModelosId());
		if (Parser.isCad(forma.getTxtDescripcion()))
			catModelos.setDescripcion(forma.getTxtDescripcion());
		if (forma.getCboCveRamo() != null) {
			catModelos.getId().setCatTiposRamo(new CatTiposRamo());
			catModelos.getId().getCatTiposRamo().setCveRamo(forma.getCboCveRamo());
		}
		if (forma.getCboCveMarca() != null) {
			catModelos.getId().setCatMarcas(new CatMarcas());
			catModelos.getId().getCatMarcas().setCveMarca(forma.getCboCveMarca());
		}
		if (forma.getCboAnio() != null) {
			catModelos.getId().setAnio(forma.getCboAnio());
		}
		if (Parser.isCad(forma.getTxtIdDescripcion())) {
			catModelos.getId().setCveModelo(Parser.mkLong(forma.getTxtIdDescripcion()));
		}
		return catModelos;
	}
	
	

	public void cargar(CatUnidadesForm forma) {
		if (Parser.isCad(forma.getHdmodif())) {
			String id[] = forma.getHdmodif().split("\\|");
			switch (id.length) {
			case 4:
				if (!StringUtils.isEmpty(id[0])) {
					forma.setCboCveRamo(Long.valueOf(id[0]));
				}
			case 3:
				if (!StringUtils.isEmpty(id[1])) {
					forma.setCboCveMarca(Long.valueOf(id[1]));
				}
			case 2:
				if (!StringUtils.isEmpty(id[2])) {
					forma.setCboAnio(Long.valueOf(id[2]));
				}
			case 1:
				forma.setTxtIdDescripcion(id[3]);
			}
			
			forma.setModelosel((CatModelos)findById(llenaFiltos(forma).getId(), CatModelos.class));
			
			FmatFTCatModeloBrokerId idBr = new FmatFTCatModeloBrokerId();
			
			idBr.setCatModelos(forma.getModelosel());
			idBr.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(new Long(forma.getRadBroker())));
			forma.setModeloBrSel(  (FmatFTCatModeloBroker) findById(idBr, FmatFTCatModeloBroker.class));

			forma.setCboCveRamo(forma.getModelosel().getId().getCatTiposRamo().getCveRamo());
			forma.setCboCveMarca(forma.getModelosel().getId().getCatMarcas().getCveMarca());
			forma.setCboAnio(forma.getModelosel().getId().getAnio());
			
			forma.setTxtDescripcion(forma.getModelosel().getDescripcion());
			forma.setTxtIdDescripcion(forma.getModeloBrSel().getIdDescripcion());
			forma.setIdTipo(forma.getModeloBrSel().getIdTipo().toString());
			forma.setTipo("");

//			}
		}
	}
	public void actualizarUDI(CatParametros udi) throws FinanMadridException{
		guardar(udi);
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	

}
