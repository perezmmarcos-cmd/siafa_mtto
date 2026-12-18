package finanmadrid.util;
////
import java.io.File;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

@SuppressWarnings("unchecked")
public class Tool 
{
	public String getPathApp(String path) 
	{
		try {
			URL url;
			//int index = xmls.indexOf(":");
			StringBuffer sb = new StringBuffer("");
			Class c = Class.forName(this.getClass().getName());
			ClassLoader cl = c.getClassLoader();
			if (cl != null) 
				url = cl.getResource(sb.toString());
			else 
				url = ClassLoader.getSystemResource(sb.toString());
			//logger.info("xml: " + url.toString());
			String s = url.toString();
			if (s.indexOf("/")!= -1)
				s = s.replace("/",File.separator);
			if (s.indexOf(":")!= -1)
				s = s.substring(6);
			if (s.indexOf("%20")!= -1)
				s = s.replace("%20"," ");
			if(s.indexOf("classes") != -1)
				s = s.replace("classes", path);
			return s;
						
		} catch (Exception ex) {
			return null;
		}
	}

	public String getXMLDirectories (String xmls) {
		try {
			URL url;
			int index = xmls.indexOf(":");
			StringBuffer sb = new StringBuffer(xmls.substring(index+1));
			//String innerpackages = this.getClass().getPackage().getName();
			String fullpackages = this.getClass().getName();
			Class c = Class.forName(fullpackages);
			ClassLoader cl = c.getClassLoader();
			if (cl != null) 
				url = cl.getResource(sb.toString());
			else 
				url = ClassLoader.getSystemResource(sb.toString());
			//logger.info("xml: " + url.toString());
			String s = url.toString();
			if (s.indexOf("/")!= -1)
				s = s.replace("/",File.separator);
			if (s.indexOf(":")!= -1) 		
				s = s.substring(6);
			if (s.indexOf("%20")!= -1) 		
				s = s.replace("%20"," ");
			return s;
						
		} catch (Exception ex) {
			return null;
		}
	}
	public static String shDate(Date date)
	{
		if(date == null)
			return null;
		DateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		return format.format(date);
	}
	public static String cmpDate(Date date)
	{
		if(date == null)
			return null;
		DateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		return format.format(date);
	}
	
	public static boolean isCade(String cade)
	{
		if(cade == null || cade.equals(""))
			return false;
		return true;
	}
	
	public static Long mkLong(String cade)
	{
		if(!isCade(cade))
			return null;
		try{
			return new Long(cade);			
		} catch(Exception e){
			return null;
		}
	}
	public static Byte mkByte(String cade)
	{
		if(!isCade(cade))
			return null;
		try{
			return new Byte(cade);			
		} catch(Exception e){
			return null;
		}
	}
	
	public static Double mkDouble(String cade)
	{
		if(!isCade(cade))
			return null;
		try{
			return new Double(cade);			
		} catch(Exception e){
			return null;
		}
	}

	public static int getYears(Date dSince, Date dTo)
	{
		if(dSince == null )
			dSince = new Date();
		if(dTo == null )
			dTo = new Date();
		
    	Calendar since = Calendar.getInstance();
    	Calendar to = Calendar.getInstance();
    	since.setTime(dSince);
    	to.setTime(dTo);
    	
    	int years = to.get(Calendar.YEAR) - since.get(Calendar.YEAR) - 1;
    	if(to.get(Calendar.MONTH) > since.get(Calendar.MONTH))
    		return years++;
    	if(to.get(Calendar.MONTH) < since.get(Calendar.MONTH))
    		return years; 
    	if(to.get(Calendar.DAY_OF_MONTH) < since.get(Calendar.DAY_OF_MONTH))
    		return years;
    	return years++;
	}
	
	public static String truncarCadena(String cadena, int maximo){
		if(cadena.length()>maximo){
			return cadena.substring(0, maximo);
		}else{
			return cadena;
		}
	}
	
}
