package org.fmm.utilerias;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */

public class Reflex {
	
	/**
	 * @author jbalderas
	 * 
	 * @param object
	 * @param formula
	 * @return
	 */
	public static Double resolverFormula(final Object object, final String formula) {
		ReflexFormula manage = new ReflexFormula();
		manage.setEqua(formula);
		List<String> atts = Reflex.getLAtts(object);
		for (String att : atts) {
			if (formula.contains(att)) {
				Double solve = Reflex.getRValue(object, att);
				if (solve != null) {
					manage.assignValue(att, solve);
				}
			}
		}
		return manage.redex();
	}
	
	
	
	public static Object getRMth(Object vo, String att) {
		if (att == null || att.length() == 0)
			return null;
		String accesor = "get" + att.substring(0, 1).toUpperCase() + att.substring(1);
		Class<?> rclass = vo.getClass();
		Method method[] = rclass.getMethods();
		for (int i = 0; i < method.length; i++) {
			Method mth = method[i];
			if (accesor.equals(mth.getName())) {
				try {
					return mth.invoke(vo);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		return null;
	}
	
	public static void setRMth(Object vo, String att, Object... args) throws InvocationTargetException, IllegalAccessException {
		if (att != null && att.length() > 0) {
			
			String accesor = "set" + att.substring(0, 1).toUpperCase() + att.substring(1);
			Class<?> rclass = vo.getClass();
			Method method[] = rclass.getMethods();
			for (int i = 0; i < method.length; i++) {
				Method mth = method[i];
				if (accesor.equals(mth.getName())) {
					mth.invoke(vo,args);
					break;
				}
			}
		}	
	}

	public static Double getRValue(Object vo, String att) {
		Object solve = getRMth(vo, att);
		if (solve instanceof Number) {
			return ((Number) solve).doubleValue();
		}
		else if (solve instanceof String) {
			return (Double.valueOf((String) solve));
		}
		return null;
	}

	public static List<String> getLAtts(Object vo) {
		Class<?> rclass = vo.getClass();
		Field field[] = rclass.getDeclaredFields();
		List<String> solve = new ArrayList<String>();
		for (int i = 0; i < field.length; i++) {
			Field fld = field[i];
			solve.add(fld.getName());
		}
		return solve;
	}

	
	/**
	 * 
	 * @param coninalNameClass
	 * @return
	 * @throws FinanMadridException
	 */
	public static Object instanciarObjeto(String coninalNameClass) throws RuntimeException {
		try {
			Class<?> c = Class.forName(coninalNameClass);
			return c.newInstance();	
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Al crear instancia de un objeto por reflexión");
		}
		
	}
	
	/**
	 * 
	 * @param coninalNameClass - nombre de la clase incluyendo el paquete donde esta almacenado.
	 * @param params - parametros del constructor
	 * @return
	 * @throws FinanMadridException
	 */
	public static Object instanciarObjeto(String coninalNameClass,Object... params) throws RuntimeException {
		try {
			Class<?>[] cArg = new Class[params.length]; //Our constructor has 3 arguments
			for (int i = 0; i < params.length; i++) {
				cArg[i] = params[i].getClass();
			}

			Class<?> c = Class.forName(coninalNameClass);
			return c.getDeclaredConstructor(cArg).newInstance(params);	
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Al crear instancia de un objeto por reflexión");
		}
	}
	
	
	public static Class<?> getTypeField(Object vo, String att) throws RuntimeException {
		try {
			if (att == null || att.length() == 0)
				return null;
			String accesor = "get" + att.substring(0, 1).toUpperCase() + att.substring(1);
			Class<?> rclass = vo.getClass();
			Method method[] = rclass.getMethods();
			for (int i = 0; i < method.length; i++) {
				Method mth = method[i];
				if (accesor.equals(mth.getName())) {
					try {
						return mth.getReturnType();
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Al crear instancia de un objeto por reflexión");
		}
		
	}
}
