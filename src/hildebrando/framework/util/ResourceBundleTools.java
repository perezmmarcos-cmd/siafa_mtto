package hildebrando.framework.util;

import java.text.MessageFormat;
import java.util.ResourceBundle;

public class ResourceBundleTools {
	
	/**
	 * 
	 * @param source
	 * @param key
	 * @param params
	 * @return
	 */
	public  static String getBundle(String source,String key, Object... params) { 
		ResourceBundle resourceBundle= ResourceBundle.getBundle(source);
		
		  try { 
		    String message = resourceBundle.getString(key);
		   // temp=MessageFormat.format(message, params);
		    if (params.length == 0) { 
		      return message; 
		    } else { 
		    	String temp=MessageFormat.format(message, params);
		      return  temp;
		    } 
		  }
		  catch (Exception e) { 
		    return null; 
		  } 
	} 

	/**
	 * 
	 * @param source
	 * @param key
	 * @param params
	 * @return
	 */
	public  static String getBundle(String source,String key) { 
		ResourceBundle resourceBundle= ResourceBundle.getBundle(source);
		
		  try { 
		    String message = resourceBundle.getString(key);
		    return message;		    
		  }
		  catch (Exception e) { 
		    return null; 
		  } 
	} 

}
