package hildebrando.framework.util.remote;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.NivelesVentas;
import finanmadrid.dominio.comercial.EstructuraVentasService;
import finanmadrid.persistencia.ext.dao.CatNivel2ExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel3ExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel4ExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel5ExtDAO;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatNivel1Id;
import finanmadrid.persistencia.pojo.CatNivel2;
import finanmadrid.persistencia.pojo.CatNivel2Id;
import finanmadrid.persistencia.pojo.CatNivel3;
import finanmadrid.persistencia.pojo.CatNivel3Id;
import finanmadrid.persistencia.pojo.CatNivel4;
import finanmadrid.persistencia.pojo.CatNivel4Id;
import finanmadrid.persistencia.pojo.CatNivel5;
import finanmadrid.persistencia.pojo.CatNivel5Id;
import finanmadrid.util.CatalogosUtil;

public class RNivelesBean {
	private CatalogosManejador cata = new CatalogosManejador();
	private EstructuraVentasService estructuraVentasManejador ;
	
		
	public List<ClaveDescripcion> getCatalogoNivel(int nivel, int id) {
		List<ClaveDescripcion> catalogoList = new ArrayList<ClaveDescripcion>();
		try {
			NivelesVentas nivelesVentas = NivelesVentas.getNivelesVentasByNivel(nivel);
			switch(nivelesVentas){
			case OFICINA:
				catalogoList =  CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(nivelesVentas));
				break;
			case ASESOR:
				catalogoList =  CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(nivelesVentas, Long.valueOf(id),null));
				break;
			case PRESCRIPTOR:
				catalogoList =  CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(nivelesVentas, null,Long.valueOf(id),null));
				break;
			case AGENTE:
				catalogoList =  CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(nivelesVentas,null, null,Long.valueOf(id),null));
				break;
			case TRAMITADOR:
				catalogoList =  CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(nivelesVentas,null,null, null,Long.valueOf(id),null));
				break;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return catalogoList;
	}
		
	

	//niveles
	public List<NombreValor> getNv1() {
		return new ArrayList<NombreValor>();
	}
	
	public List<NombreValor> getNv2(int id) {
		CatNivel2ExtDAO dao = new CatNivel2ExtDAO();
		CatNivel2 find = new CatNivel2();
		find.setId(new CatNivel2Id());
		find.getId().setCatNivel1(new CatNivel1());
		find.getId().getCatNivel1().setId(new CatNivel1Id());
		find.getId().getCatNivel1().getId().setIdNivel1(new Long(id));
		List<CatNivel2> lsDB = dao.findBy(find);
		List<NombreValor> lsNivel = new ArrayList<NombreValor>();
		for(CatNivel2 n2 : lsDB)
		{
			String cade = cata.mkDatos(n2);
			if(Parser.isCad(cade))
				lsNivel.add(new NombreValor(cade, n2.getId().getIdNivel2().toString()));
		}
		Parser.orderLNV(lsNivel);
		return lsNivel;
	}
		
	public List<NombreValor> getNv3(int id) {
		List<NombreValor> lsNivel = new ArrayList<NombreValor>();
		CatNivel3ExtDAO cn3DAO = new CatNivel3ExtDAO();

		CatNivel3 find = new CatNivel3();
		find.setId(new CatNivel3Id());
		find.getId().setCatNivel2(new CatNivel2());
		find.getId().getCatNivel2().setId(new CatNivel2Id());
		find.getId().getCatNivel2().getId().setIdNivel2(new Long(id));
		List<CatNivel3> lsDB = cn3DAO.findBy(find);
		for(CatNivel3 n3 : lsDB)
		{
			String cade = cata.mkDatos(n3);
			if(Parser.isCad(cade))
				lsNivel.add(new NombreValor(cade, n3.getId().getIdNivel3().toString()));
		}
		Parser.orderLNV(lsNivel);
		return lsNivel;
	}
	
	public List<NombreValor> getNv4(int id) 
	{
		List<NombreValor> lsNivel = new ArrayList<NombreValor>();
		CatNivel4ExtDAO cn4DAO = new CatNivel4ExtDAO();

		CatNivel4 find = new CatNivel4();
		find.setId(new CatNivel4Id());
		find.getId().setCatNivel3(new CatNivel3());
		find.getId().getCatNivel3().setId(new CatNivel3Id());
		find.getId().getCatNivel3().getId().setIdNivel3(new Long(id));
		List<CatNivel4> lsDB = cn4DAO.findBy(find);
		for(CatNivel4 n4 : lsDB)
		{
			String cade = cata.mkDatos(n4);
			if(Parser.isCad(cade))
				lsNivel.add(new NombreValor(cade, n4.getId().getIdNivel4().toString()));
		}
		Parser.orderLNV(lsNivel);
		return lsNivel;
	}

	public List<NombreValor> getNv5(int id) 
	{
		List<NombreValor> lsNivel = new ArrayList<NombreValor>();
		CatNivel5ExtDAO cn5DAO = new CatNivel5ExtDAO();

		CatNivel5 find = new CatNivel5();
		find.setId(new CatNivel5Id());
		find.getId().setCatNivel4(new CatNivel4());
		find.getId().getCatNivel4().setId(new CatNivel4Id());
		find.getId().getCatNivel4().getId().setIdNivel4(new Long(id));
		List<CatNivel5> lsDB = cn5DAO.findBy(find);
		for(CatNivel5 n5 : lsDB)
		{
			String cade = cata.mkDatos(n5);
			if(Parser.isCad(cade))
				lsNivel.add(new NombreValor(cade, n5.getId().getIdNivel5().toString()));
		}
		Parser.orderLNV(lsNivel);
		return lsNivel;

	}
	
	public List<NombreValor> getNv6() {
		return new ArrayList<NombreValor>();
	}

	
	public void setEstructuraVentasManejador(EstructuraVentasService estructuraVentasManejador) {
		this.estructuraVentasManejador = estructuraVentasManejador;
	}
	public List<NombreValor> getCatalogo( int id) {
		List<ClaveDescripcion> catalogoList = new ArrayList<ClaveDescripcion>();
		List<NombreValor> lista = new ArrayList<NombreValor>();
		int nivel = 3;
		try {
			NivelesVentas nivelesVentas = NivelesVentas.getNivelesVentasByNivel(nivel);
			switch(nivelesVentas){
			case OFICINA:
				catalogoList =  CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(nivelesVentas));
				break;
			case ASESOR:
				catalogoList =  CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(nivelesVentas, Long.valueOf(id),null));
				break;
			case PRESCRIPTOR:
				catalogoList =  CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(nivelesVentas, null,Long.valueOf(id),null));
				break;
			case AGENTE:
				catalogoList =  CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(nivelesVentas,null, null,Long.valueOf(id),null));
				break;
			case TRAMITADOR:
				catalogoList =  CatalogosUtil.agregarOpcionSeleccionar(estructuraVentasManejador.consultarCatalogoNivel(nivelesVentas,null,null, null,Long.valueOf(id),null));
				break;
			}
			for (ClaveDescripcion elem :catalogoList){
				NombreValor elemento = new NombreValor();
				elemento.setValor(elem.getClave());
				lista.add(elemento); 
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}
}
