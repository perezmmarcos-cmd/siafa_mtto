package finanmadrid.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CatalogosUtil {
	
	/**
	 * Agregar al inicio la opcion "---- Seleccionar ----" si la coleccion no es vacia
	 * 
	 * @param catalogoList
	 * @return
	 * @throws FinanMadridException
	 */
	public static List<ClaveDescripcion> agregarOpcionSeleccionar(List<ClaveDescripcion> catalogoList) throws FinanMadridException {
		List<ClaveDescripcion> catalogoFormatList = new ArrayList<ClaveDescripcion>();
		if (!catalogoList.isEmpty()) {
			catalogoFormatList.add(new ClaveDescripcion(0L, "---- Seleccionar ----"));
		}
		catalogoFormatList.addAll(catalogoList);
		return catalogoFormatList; 
	}
	
	public static <T extends Comparable<? super T>> List<T> asSortedList(Collection<T> c) {
	  List<T> list = new ArrayList<T>(c);
	  java.util.Collections.sort(list);
	  return list;
	}
	
	public static <T extends Comparable<? super T>> List<T> asSortedList(Collection<T> c, Comparator<T> comp) {
		  List<T> list = new ArrayList<T>(c);
		  java.util.Collections.sort(list,comp);
		  return list;
	}
	
}
