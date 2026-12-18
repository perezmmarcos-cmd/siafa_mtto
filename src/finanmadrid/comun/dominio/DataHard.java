package finanmadrid.comun.dominio;

import finanmadrid.comun.dominio.parser.Parser;

public class DataHard 
{
	
//	public static List<CatParametros> getParams(String desc)
//	{
//		CatParametrosExtDAO cpdao = new CatParametrosExtDAO();
//		return (List<CatParametros>) cpdao.findByDescripcion(desc);
//	}
	
//	public static CatParametros getParam(String desc)
//	{
//		CatParametrosExtDAO cpdao = new CatParametrosExtDAO();
//		List<CatParametros> cps = cpdao.findByDescripcion(desc);
//		for(CatParametros cp : cps)
//		{
//			return cp;
//		}
//		return null;
//	}

	/**
	 * obtiene los valores del parametro lista de longs 
	 * @param desc nombre del parametro
	 * @return
	 */
//	public static List<Long> getParamLIds(String desc)
//	{
//		List<Long> ids= new ArrayList<Long>();
//		CatParametros cp = getParam(desc);
//		if(cp == null)
//			return ids;
//		String sids[] = cp.getValor().split(",");
//		for(String sid : sids)
//		{
//			Long id = Parser.mkLong(sid);
//			if(id != null)
//				ids.add(id);
//		}
//		return ids;
//	}

	/**
	 * obtiene el valor del parametro long 
	 * @param desc nombre del parametro
	 * @return
	 */
//	public static Long getParamLong(String desc)
//	{
//		CatParametros cp = getParam(desc);
//		if(cp == null)
//			return null;
//		return Parser.mkLong(cp.getValor());
//	}
	
	/**
	 * obtiene el valor del parametro date 
	 * @param desc nombre del parametro
	 * @return
	 */
//	public static Date getParamDate(String desc)
//	{
//		CatParametros cp = getParam(desc);
//		if(cp == null)
//			return null;
//		return Parser.mkDate(cp.getValor());
//	}

	/**
	 * obtiene el valor del parametro long 
	 * @param desc nombre del parametro
	 * @return
	 */
//	public static String getParamStr(String desc)
//	{
//		CatParametros cp = getParam(desc);
//		if(cp == null)
//			return null;
//		return cp.getValor();
//	}
	
	
	/**
	 * 
	 * @param servletPath
	 * @return
	 */
	public static String getActionName(String servletPath) {
		String recurso = servletPath;

		if (recurso != null) {
			recurso = recurso.substring(recurso.lastIndexOf("/") + 1, recurso.lastIndexOf("."));
		}

		return recurso;
	}

	private static Parser par = new Parser();
	
	public static String ADDSERV = par.getPathApp("images");
	//public static String CONTEXT_RISK = "/risk"; //context risk
	public static String ADDWS = //string's service
		"http://ws.mapfretepeyac.com.mx/wsemisiontw/Emisiontw.asmx"; //production name
		//"http://10.0.2.214/wsemisiontw/emisiontw.asmx"; //produccion ip mapfre intra
		//"http://ofi0services.mapfre.com.mx/wsemisiontw/emisiontw.asmx"; //test zero public
	public static String ADDWS_IMPRE = 	
		"http://ws.mapfretepeyac.com/disimpws/disimpws.asmx"; //production name
		//"http://ofi0services.mapfre.com.mx/disimpws/disimpws.asmx"; //test zero public
	public static String ADDWS_SEG_VIDA = 
		"http://negocios.mapfre.com.mx/wslistasvalortw/wsvidafm.asmx"; //production name
	    //"http://ofi0services.mapfre.com.mx/wslistasvalortw/wsvidafm.asmx";//test zero public
		//"http://negocios.mapfre.com.mx/wslistasvalortw/wsvidafm.asmx"; //production name
		//"http://ofi0services.mapfre.com.mx/wslistasvalortw/wsvidafm.asmx";
	public static String ADDWS_SEG_VIDA_IMPRE=
		"https://negocios.mapfre.com.mx/vip/emision/marcoImpresionalfa.aspx?poli=";
		//"http://200.39.8.66/vip/emision/marcoImpresionalfa.aspx?poli=";	
//	public static String ADDWS_SEG_VIDA_IMPRE2="\"&strEndoso=0&strNegocio=FINANMADRID\"";
	public static double CUOTA_MINIMA = 1000;
	public static double CUOTA_MIN_CARTERA = 100;
	public static double CUOTA_MIN_COBRO = 100;
	public static String MAPFRE_USER = "FIMADRID";
	public static String MAPFRE_PASS = "XH+9BNvelm6bb8ewWBqxMg==";
	
	public static String ADDRES_FINAN = 
			"\nCalzada Mariano Escobedo N° 595, Col Polanco V Sección, Miguel Hidalgo, Ciudad de Mexico, código postal 11560, " +
					"\nTel. 1100-24-00 R.F.C. FME050125MSO\n" +
					"Correo: contacto@finanmadrid.com.mx Web: www.finanmadrid.com.mx 800-388-8080\n";
	public static String ADDWS_FACTURA= //"http://10.0.2.50/mx.com.fact.ws/FactWS.asmx";//test zero public;
	
		"http://10.184.61.80/mx.com.fact.wsfront/FactWsFront.asmx";//produccion
	//"http://10.0.2.50/mx.com.fact.wsfront/FactWsFront.asmx";//desarrollo
	public static int CARTE_DAYS = 30;
	public static double DEMORA_X_MENSUAL = .1;	
	public static String ST_PAY_CONFIA = "ST_PAY_CONFIA";
	public static String ST_PAY_ALIVE = "ST_PAY_ALIVE";	
	public static Long BANCOMER = 1L;
	public static Long INTERBANCARIO = 0L;
	public static Long CIBANCO=2L;
	public static String BANCOMER_CLAVE = "012"; 
	public static String CIBANCO_CLAVE = "143";
	public static final long TXN_CAMBIO_ESTATUS = 1L;
	
	
	public enum LorantWS {
		PRODUCCION("https://grupo.lmsmexico.com.mx/wslmms/lmscover_serv1.asmx",true)
	  , PRUEBAS("http://train.lmsmexico.com.mx/testwsfina/",false);
		           
		private final String url;
		private final boolean activo;
		
		private LorantWS(String url, boolean activo) {
			this.url = url;
			this.activo = activo;
		}
		
		public static String obtenerURLActiva() {
			String url = LorantWS.PRUEBAS.getUrl(); 
			for(LorantWS lorantWS: LorantWS.values()){
				if (lorantWS.isActivo()) {
					url = lorantWS.getUrl();
				}
			}
			return url;
		}

		public String getUrl() {
			return url;
		}

		public boolean isActivo() {
			return activo;
		}
		
	}
}