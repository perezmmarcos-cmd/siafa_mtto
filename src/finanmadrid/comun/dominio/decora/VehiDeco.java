package finanmadrid.comun.dominio.decora;

import finanmadrid.persistencia.pojo.CatMarcas;
import finanmadrid.persistencia.pojo.Vehiculos;

public class VehiDeco {

	public static String getAnio(Vehiculos vehi) {
		if (vehi == null || vehi.getCatModelos() == null)
			return "";
		return vehi.getCatModelos().getId().getAnio().toString();
	}

	private static CatMarcas mkMarca(Vehiculos vehi) {
		if (vehi == null || vehi.getCatModelos() == null)
			return null;
		return vehi.getCatModelos().getId().getCatMarcas();
	}

	public static String getMarca(Vehiculos vehi) {
		CatMarcas mar = mkMarca(vehi);
		if (mar == null)
			return "";
		return mar.getDescripcion();
	}

	public static String getModelo(Vehiculos vehi) {
		if (vehi == null || vehi.getCatModelos() == null)
			return "";
		return vehi.getCatModelos().getDescripcion();
	}
}
