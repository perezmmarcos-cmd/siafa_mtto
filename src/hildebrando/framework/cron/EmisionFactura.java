package hildebrando.framework.cron;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.pdf.Decode64;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.quartz.JobExecutionException;

import finanmadrid.dominio.procesos.factura.FacturaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Factura;
import finanmadrid.persistencia.pojo.FacturaPdf;
import finanmadrid.persistencia.pojo.FmatfTBitFactura;
import finanmadrid.persistencia.storeProcedure.factura.FacturaSPCaller;
import finanmadrid.webservices.services.Call_WS_FinanMadrid_;
/**
 * @author jesusechn
 */
public class EmisionFactura {
	
		private static final Log log = LogFactory.getLog(EmisionFactura.class);
		private FacturaService facturaManejador;
	
		/**
		 * @return
		 */
		public FacturaService getFacturaManejador() {
			return facturaManejador;
		}
		
		/**
		 * 
		 * @param facturaManejador
		 */
		public void setFacturaManejador(FacturaService facturaManejador) {
			this.facturaManejador = facturaManejador;
		}


		/**
		 * Metodo que genera el xml para el llamdo del webservice de factura mySuite
		 * @return
		 * @throws Exception 
		 */
		public org.w3c.dom.Document excuteWebservice(String xml) throws Exception{									
			String types = "String";
			ArrayList<String> ltypes = new ArrayList<String>();
			ArrayList<String> lparams =		
			new ArrayList<String>();
			ArrayList<String> lvalues =
			new ArrayList<String>();
			org.w3c.dom.Document xmlDoc = null;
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
			return xmlDoc;			
		}

		/**
		 * Metodo principal para la ejecución de cron para emicion de factura 
		 * @throws ValidationException 
		 */
		public void executeInternal() throws JobExecutionException, ValidationException {			
	
			Factura factura=null;
			try {							
				//System.out.println("obtiene cat ");	
				facturaManejador.getCat();///max);	
				//System.out.println("executa procedure ");
				executeProcedure();		
				
									
			} catch (Exception e) {
				log.error(e.getMessage());
				e.printStackTrace();	
				String [] errors={"Error al invocar la generación de factura: "+e.getMessage()};
				throw new ValidationException("msg.error.arg",errors);
			}
			
		//	facturaManejador.findById(id, clase)
			List<?> facturas=facturaManejador.findByWhere("fechaEmision is  null  and xml is not null ",Factura.class);			
			System.out.println("get facturas"+facturas.size());
			String errorFacturas="";
			if(facturas.size()==0){
				String [] errors={"No existen facturas para emitir."};
				throw new ValidationException("msg.error.arg",errors);
			}
			for(int i=0 ;i<facturas.size();i++){
				try{					
					factura=(Factura) facturas.get(i);
			//		generarXLMProcedure(factura.getIdFactura());
					
					org.w3c.dom.Document doc=excuteWebservice(factura.getXml());
					System.out.println("error "+facturaManejador.getError(doc));
					System.out.println("resultado "+facturaManejador.getResult(doc)+" idFactura "+factura.getIdFactura());				
					Decode64 xmlDecod=new Decode64();
					String xmlFactura=xmlDecod.getFileString(facturaManejador.getXML(doc));					
					String pdf=facturaManejador.getPdf(doc);									
					if(doc!=null){					
						if(new Boolean (facturaManejador.getResult(doc))){
						
								
							if(pdf!=null&&!pdf.equals("")){
								Logger.log(Logger.INFO,"guardar factura ");
								factura.setFechaEmision(new Date());
								guardarFactura(factura);
								FacturaPdf facturaPdf=(FacturaPdf) facturaManejador.findById(factura.getIdFactura(), FacturaPdf.class);
								facturaPdf.setXml(pdf);	
								facturaPdf.setXmlFactura(xmlFactura);
								guardarFacturaPDF(facturaPdf);
								guardarBitacora(factura,"S","factura "+factura.getIdFactura()+" fue emitida");
							}
							else{							
					        //   System.out.println("llamado error "+facturaManejador.getError(doc));
							//   guardarBitacora(factura,"N","Error a la emision de factura: "+facturaManejador.getError(doc));
								errorFacturas +=" - "+factura.getIdFactura()+" "+facturaManejador.getError(doc);
							}
						}else{
						//	FacturaPdf facturaPdf=(FacturaPdf) facturaManejador.findById(factura.getIdFactura(), FacturaPdf.class);
						//	facturaPdf.setXml(pdf);							
						//	guardarFacturaPDF(facturaPdf);							
						//	System.out.println("llamado error "+facturaManejador.getError(doc));
						//	guardarBitacora(factura,"N","Error a la emision de factura: "+facturaManejador.getError(doc));
							/*String [] errors={"Error al invocar webservice emisión factura la respuesta  es nula"};
							throw new ValidationException("msg.error.arg",errors);*/
							errorFacturas +=" - "+factura.getIdFactura();
																					
						}
					}
					else{										
					//	guardarBitacora(factura,"N","Error al invocar webservice la respuesta  es nula ");
						String [] errors={"Error al invocar webservice emisión factura la respuesta  es nula"};
						throw new ValidationException("msg.error.arg",errors);
					}
				}
				catch(Exception e){
					ValidationException va=(ValidationException)e;
					guardarBitacora(factura,"N",e.getMessage());
					log.error(e.getMessage());
					e.printStackTrace();
					//String [] errors={e.getMessage()};
					throw va;
				}
			}
			if(!errorFacturas.equals("")){
				String [] errors={"No se pudieron emitir  algunas facturas, comuníquese con su área de sistemas. "};
				guardarBitacora(factura,"N","Nose pudieron emitir  las siguientes facturas: " +errorFacturas);
				throw new ValidationException("msg.error.arg",errors);
			}
			Logger.log(Logger.INFO,"termino emision");
		}
		
		
	
		
		/**
		 * 
		 * @param factura
		 */
		private void guardarBitacora(Factura factura,String status,String mensaje) {
			try{				
				if(mensaje==null){
					mensaje="Existio un erro al ejectura el proceso";
				}
				FmatfTBitFactura bitacoraFactur=new FmatfTBitFactura(facturaManejador.getMaxID(FmatfTBitFactura.class, "idBitFactura"),factura.getIdFactura(),status,mensaje,new Date());				
				facturaManejador.guardar(bitacoraFactur);
			}
			catch(Exception e){
				log.error(e.getMessage());
				e.printStackTrace();
			}
		}
		
		/**
		 * 
		 * @param factura
		 */
		private void guardarFacturaPDF(FacturaPdf factura){
			facturaManejador.guardar(factura);
		}
		
		/**
		 * 
		 * @param factura
		 */
		private void guardarFactura(Factura factura){
			facturaManejador.guardar(factura);
		}
		
		/**
		 * 
		 * @throws FinanMadridException
		 * @throws SQLException
		 */	
		private void  executeProcedure() throws FinanMadridException, SQLException {
				FacturaSPCaller scoringSPCaller = new FacturaSPCaller();		
				facturaManejador.ejecutarSP(scoringSPCaller);		
		}		
		
	
}
