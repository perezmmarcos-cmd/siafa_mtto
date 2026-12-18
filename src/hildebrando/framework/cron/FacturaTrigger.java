package hildebrando.framework.cron;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.procesos.factura.FacturaManejadorImpl;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.Factura;
import finanmadrid.webservices.services.Call_WS_FinanMadrid_;


public class FacturaTrigger implements Job{
	private SiafaManejador siafa= new FacturaManejadorImpl(); 
	
	/**
	 * 
	 */
	@SuppressWarnings("unchecked")
	public void execute(JobExecutionContext jcontext) throws JobExecutionException {						
		Long max = null;
		try {			
			max = siafa.getMaxID(CatPeriodosContables.class, "periodo");					
		} catch (Exception e) {		
			e.printStackTrace();
			
		}
		List<Factura> facturas = (List<Factura>)siafa.findByWhere("fechaEmision is  null and  to_char(model.fechaFactura,'rrrrmm') like'%"+max+"%' ",Factura.class);	
		for(int i=0 ;i<facturas.size();i++){
			try{
				Factura factura=(Factura) facturas.get(i);	
				factura.setFechaEmision(new Date());
				System.out.println("factura "+factura.getIdFactura());
				excuteWebservice(factura.getXml());			
			}
			catch(Exception e){
				e.printStackTrace();
			}
		}
	}	
	
	 /**
		 * 
		 * @return
		 */
		public org.w3c.dom.Document excuteWebservice(String xml){
									
			String types = "String";
			ArrayList<String> ltypes = new ArrayList<String>();
			ArrayList<String> lparams =		
			new ArrayList<String>();
			ArrayList<String> lvalues =
			new ArrayList<String>();
			org.w3c.dom.Document xmlDoc = null;

			try {
				Call_WS_FinanMadrid_ cwsf = new Call_WS_FinanMadrid_();
				ltypes.add(types);
				ltypes.add(types);
				ltypes.add(types);
				ltypes.add(types);
				ltypes.add(types);
				ltypes.add(types);
				ltypes.add(types);
				ltypes.add(types);
				ltypes.add(types);

				lparams.add("Requestor");	
				lparams.add("Transaction");
				lparams.add("Country");
				lparams.add("Entity");
				lparams.add("User");
				lparams.add("UserName");
				lparams.add("Data1");
				lparams.add("Data2");
				lparams.add("Data3");

				lvalues.add("E38D94C2-BDCC-4AED-AE5E-0B3610A37FFB");
				lvalues.add("CONVERT_NATIVE_XML");
				lvalues.add("MX");
				lvalues.add("FME050125MS0");
				lvalues.add("E38D94C2-BDCC-4AED-AE5E-0B3610A37FFB");
				lvalues.add("CUALQUIERA");						
		
				lvalues.add(xml);
				lvalues.add("XML,PDF");
				lvalues.add("");
				xmlDoc = cwsf.WS_AccessServices("RequestTransaction", "RequestTransaction", ltypes, "xml", lparams, lvalues,"POST");
							
			} catch (Exception e) {
				e.printStackTrace();
			}				
			parseXml( xmlDoc);
			return xmlDoc;			
		}
		
		/**
		 * 
		 * @param doc
		 */
		private void parseXml( Document doc){
			doc.getDocumentElement().normalize();		
			  NodeList nodeLst = doc.getElementsByTagName("ResponseData3");		  	
			
		}
	 
	 
	/**
	 * @param numeroPendiFacturar
	 * @throws Exception 
	 */
	/*private void sendMail(int numeroPendiFacturar) throws Exception{
		SMTPEmisionFactura  smtp=new SMTPEmisionFactura();
		String [] direcciones={"localhost"};
		String [] params={String.valueOf(numeroPendiFacturar)};
		smtp.collect(null,"", params);
		smtp.send("Factura Electrónica Finanmadrid", "localhost", direcciones, null, null, false,null,null);		
	}*/
}
