/**
 * 
 */
package finanmadrid.comun.dominio.catalogos;

import java.util.List;

import finanmadrid.forms.catalogos.CatalogBean;

/**
 * @author hilde
 *
 */
public class AjaxUtil {
	

	/**
	 * @param catalog
	 * @return
	 */
	public static String makeOutputStringFromCatalogBeanList(List <CatalogBean> catalog){
		StringBuffer outputString = new StringBuffer();
		// Make a String representation where each option is seperated
		// by '||' and a value and a label by ';'
		for (CatalogBean catalogBean : catalog) {
			outputString.append(catalogBean.getLabel()+";"+catalogBean.getValue()+"||"); 	
		}
		if( catalog.size()>0){
			outputString.replace(outputString.length()-2,outputString.length(),""); 
		}
		return outputString.toString();
	}
	
}
