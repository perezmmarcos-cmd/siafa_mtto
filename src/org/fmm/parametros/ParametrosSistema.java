package org.fmm.parametros;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.fmm.archivos.ArchivoException;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.CatParametros;

/**
 * Singleton parametros de sistema
 * 
 * 
 * @author AMARROQUIN
 * @version 1.0.0
 * @since 2019/04/05
 * 
 */
public abstract class ParametrosSistema {
	
	
	private static List<CatParametros> catParametrosList;
	
	
	protected ParametrosSistema(List<CatParametros> catParametrosList) {
		super();
		ParametrosSistema.catParametrosList = catParametrosList;
	}
	
	/**
	 * 
	 * @param hojasList
	 * @return
	 * @throws ArchivoException
	 */
	public static ParametrosSistema getInstance(List<CatParametros> catParametrosList) throws ParametrosException {
		return new ParametrosSistema(catParametrosList) {};
	}

	public static Integer obtenerValorInt(Long indiceParametro) {
		Integer valorInt = null;	
		
		String valor = obtenerValor(indiceParametro);
		
		if (!StringUtils.isEmpty(valor)) {
			valorInt = new Integer(valor);	
		}
		
		return valorInt;
		
	}
	
	public static Long obtenerValorLong(Long indiceParametro)  {
		Long valorLong = null;
		
		String valor = obtenerValor(indiceParametro);
		if (!StringUtils.isEmpty(valor)) {
			valorLong = new Long(valor);	
		}
		return valorLong;
		
	}
	
	public static Long[] obtenerArrayLong(Long indiceParametro)  {
		Long[] valorLong = null;
		
		String cadena = obtenerValor(indiceParametro);
		if (!StringUtils.isEmpty(cadena)) {
			String[] cadenaDividida = cadena.split(",");
			
			valorLong = new Long[cadenaDividida.length]; 
			int i = 0;
			for (String valor : cadenaDividida) {
				valorLong[i++] = Parser.mkLong(valor);
			}
		}
		return valorLong;
		
	}
	
	public static String obtenerValor(Long indiceParametro)  {
		String valor = "";
		
		if (catParametrosList != null || !catParametrosList.isEmpty()) {
			for(CatParametros parametro: catParametrosList) {
				if (parametro.getIdParametro().equals(indiceParametro)) {
					if(StringUtils.isNotBlank(parametro.getValor())){
						valor = parametro.getValor().trim();
					}
					break;
				}
			}
		}
		
		return valor;
	}
	
	
	public static String obtenerDescripcion(Long idParametro) {
		String valor = "";
		if (catParametrosList != null || !catParametrosList.isEmpty()) {
			for(CatParametros parametro: catParametrosList) {
				if (parametro.getIdParametro().equals(idParametro)) {
					return parametro.getValor();
				}
			}
		}
		return valor;
	}
	
	
	public static void actualizar(Long idParametro, String valor, String descripcion) {
		
		if (catParametrosList != null || !catParametrosList.isEmpty()) {
			for(CatParametros parametro: catParametrosList) {
				if (parametro.getIdParametro().equals(idParametro)) {
					parametro.setValor(valor);
					parametro.setDescripcion(descripcion);
				}
			}
		}
	}


	public static void setCatParametrosList(List<CatParametros> catParametrosList) {
		ParametrosSistema.catParametrosList = catParametrosList;
	}
	public static String obtenerValor(String descParametro)  {
		String valor = "";
		
		if (catParametrosList != null || !catParametrosList.isEmpty()) {
			for(CatParametros parametro: catParametrosList) {
				if (parametro.getDescripcion().equals(descParametro)) {
					if(StringUtils.isNotBlank(parametro.getValor())){
						valor = parametro.getValor().trim();
					}
					break;
				}
			}
		}
		
		return valor;
	}
}
