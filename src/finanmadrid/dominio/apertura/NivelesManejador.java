package finanmadrid.dominio.apertura;

import hildebrando.framework.util.remote.RNivelesBean;

import java.util.ArrayList;

import finanmadrid.beans.apertura.Nivelable;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.dao.DatosPerNivelesExtDAO;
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
import finanmadrid.persistencia.pojo.DatosPerNiveles;

public class NivelesManejador extends Manejador {
	
	private CatalogosManejador cata = new CatalogosManejador();

	public void startByDatos(Nivelable bean, DatosPerNiveles datos) {
		if (datos.getCatNivel1() == null)
			return;
		bean.setCboNivel1(datos.getCatNivel1().getId().getIdNivel1().toString());
		bean.setLstNivel1(new ArrayList<NombreValor>());
		String cade = cata.mkDatos(datos.getCatNivel1());
		bean.getLstNivel1().add(new NombreValor(cade, datos.getCatNivel1().getId().getIdNivel1().toString()));

		if (datos.getCatNivel2() == null)
			return;
		bean.setCboNivel2(datos.getCatNivel2().getId().getIdNivel2().toString());
		bean.setLstNivel2(new ArrayList<NombreValor>());
		cade = cata.mkDatos(datos.getCatNivel2());
		bean.getLstNivel2().add(new NombreValor(cade, datos.getCatNivel2().getId().getIdNivel2().toString()));
		if (datos.getCatNivel3() == null)
			return;
		bean.setCboNivel3(datos.getCatNivel3().getId().getIdNivel3().toString());
		bean.setLstNivel3(new ArrayList<NombreValor>());
		cade = cata.mkDatos(datos.getCatNivel3());
		bean.getLstNivel3().add(new NombreValor(cade, datos.getCatNivel3().getId().getIdNivel3().toString()));
		if (datos.getCatNivel4() == null)
			return;
		bean.setCboNivel4(datos.getCatNivel4().getId().getIdNivel4().toString());
		bean.setLstNivel4(new ArrayList<NombreValor>());
		cade = cata.mkDatos(datos.getCatNivel4());
		bean.getLstNivel4().add(new NombreValor(cade, datos.getCatNivel4().getId().getIdNivel4().toString()));
		if (datos.getCatNivel5() == null)
			return;
		bean.setCboNivel5(datos.getCatNivel5().getId().getIdNivel5().toString());
		bean.setLstNivel5(new ArrayList<NombreValor>());
		cade = cata.mkDatos(datos.getCatNivel5());
		bean.getLstNivel5().add(new NombreValor(cade, datos.getCatNivel5().getId().getIdNivel5().toString()));
	}

	public void mkLevels(Nivelable bean, DatosPerNiveles dpn) {
		RNivelesBean remote = new RNivelesBean();
		DatosPerNiveles datos = (DatosPerNiveles) dpn.clone();
		if (bean.getLstNivel1().size() == 0) {
			bean.setLstNivel1(cata.mkNvl1(datos));
		}
		if (!Parser.isCad(bean.getCboNivel1()))
			return;
		if (bean.getLstNivel2().size() == 0) {
			bean.setLstNivel2(remote.getNv2(Parser.mkLong(bean.getCboNivel1()).intValue()));
		}
		if (!Parser.isCad(bean.getCboNivel2()))
			return;
		if (bean.getLstNivel3().size() == 0) {
			bean.setLstNivel3(remote.getNv3(Parser.mkLong(bean.getCboNivel2()).intValue()));
		}
		if (!Parser.isCad(bean.getCboNivel3()))
			return;
		if (bean.getLstNivel4().size() == 0) {
			bean.setLstNivel4(remote.getNv4(Parser.mkLong(bean.getCboNivel3()).intValue()));
		}
		if (!Parser.isCad(bean.getCboNivel4()))
			return;
		if (bean.getLstNivel5().size() == 0) {
			bean.setLstNivel5(remote.getNv5(Parser.mkLong(bean.getCboNivel4()).intValue()));
		}
	}

	public void mkDatos(Nivelable bean) {
		bean.setTxtDatos("");
		bean.setHdDatosNvl("");
		if (!Parser.isId(bean.getCboNivel3())) {
			return; //sin prescriptor
		}

		DatosPerNiveles datos = new DatosPerNiveles();
		DatosPerNivelesExtDAO dpnDAO = new DatosPerNivelesExtDAO();
		if (Parser.isId(bean.getCboNivel1())) {
			datos.setCatNivel1(new CatNivel1());
			datos.getCatNivel1().setId(new CatNivel1Id());
			datos.getCatNivel1().getId().setIdNivel1(Parser.mkLong(bean.getCboNivel1()));
		}
		if (Parser.isId(bean.getCboNivel2())) {
			datos.setCatNivel2(new CatNivel2());
			datos.getCatNivel2().setId(new CatNivel2Id());
			datos.getCatNivel2().getId().setIdNivel2(Parser.mkLong(bean.getCboNivel2()));
		}
		if (Parser.isId(bean.getCboNivel3())) {
			datos.setCatNivel3(new CatNivel3());
			datos.getCatNivel3().setId(new CatNivel3Id());
			datos.getCatNivel3().getId().setIdNivel3(Parser.mkLong(bean.getCboNivel3()));
		}
		if (Parser.isId(bean.getCboNivel4())) {
			datos.setCatNivel4(new CatNivel4());
			datos.getCatNivel4().setId(new CatNivel4Id());
			datos.getCatNivel4().getId().setIdNivel4(Parser.mkLong(bean.getCboNivel4()));
		}
		if (Parser.isId(bean.getCboNivel4())) {
			datos.setCatNivel5(new CatNivel5());
			datos.getCatNivel5().setId(new CatNivel5Id());
			datos.getCatNivel5().getId().setIdNivel5(Parser.mkLong(bean.getCboNivel5()));
		}
		try {
			DatosPerNiveles find = dpnDAO.findByNv(datos);
			if (find == null)
				return;
			bean.setTxtDatos(cata.mkDatos(find.getCatNivel3()));
			bean.setHdDatosNvl(find.getIdDatosPerNivel().toString());
		} catch (Exception e) {
			catalogaError(e);
		}
	}
	

	public DatosPerNiveles getDatos(Nivelable bean) {
		DatosPerNiveles datosPerNiveles = null;
		if (Parser.isId(bean.getCboNivel3())) {

			DatosPerNiveles datos = new DatosPerNiveles();
			DatosPerNivelesExtDAO dpnDAO = new DatosPerNivelesExtDAO();
			if (Parser.isId(bean.getCboNivel1())) {
				datos.setCatNivel1(new CatNivel1());
				datos.getCatNivel1().setId(new CatNivel1Id());
				datos.getCatNivel1().getId().setIdNivel1(Parser.mkLong(bean.getCboNivel1()));
			}
			if (Parser.isId(bean.getCboNivel2())) {
				datos.setCatNivel2(new CatNivel2());
				datos.getCatNivel2().setId(new CatNivel2Id());
				datos.getCatNivel2().getId().setIdNivel2(Parser.mkLong(bean.getCboNivel2()));
			}
			if (Parser.isId(bean.getCboNivel3())) {
				datos.setCatNivel3(new CatNivel3());
				datos.getCatNivel3().setId(new CatNivel3Id());
				datos.getCatNivel3().getId().setIdNivel3(Parser.mkLong(bean.getCboNivel3()));
			}
			if (Parser.isId(bean.getCboNivel4())) {
				datos.setCatNivel4(new CatNivel4());
				datos.getCatNivel4().setId(new CatNivel4Id());
				datos.getCatNivel4().getId().setIdNivel4(Parser.mkLong(bean.getCboNivel4()));
			}
			if (Parser.isId(bean.getCboNivel4())) {
				datos.setCatNivel5(new CatNivel5());
				datos.getCatNivel5().setId(new CatNivel5Id());
				datos.getCatNivel5().getId().setIdNivel5(Parser.mkLong(bean.getCboNivel5()));
			}
			try {
				datosPerNiveles = dpnDAO.findByNv(datos);

			} catch (Exception e) {
				catalogaError(e);
			}
		}
		return datosPerNiveles;
	}
}
