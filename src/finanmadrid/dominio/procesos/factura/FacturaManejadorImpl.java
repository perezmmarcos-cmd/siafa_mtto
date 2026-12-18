package finanmadrid.dominio.procesos.factura;

import hildebrando.framework.util.FormatNumber;
import hildebrando.framework.util.ValidatorUtil;
import hildebrando.framework.util.mail.SMTPTemp;
import hildebrando.framework.util.pdf.Decode64;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.sc.ws.WebServiceSClient;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import finanmadrid.actions.consulta.ConsultaExpedAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.ScoringManejador;
import finanmadrid.dominio.cat.CalculoCatManejador;
import finanmadrid.dominio.cat.Cat2015Service;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.serverClients.ws.schema.mySuite.RequestTransaction;
import finanmadrid.dominio.serverClients.ws.schema.mySuite.RequestTransactionResponse;
import finanmadrid.dominio.serverClients.ws.schema.mySuite.TransactionTag;
import finanmadrid.dominio.serverClients.ws.schema.mySuite.Transactions;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.procesos.factura.DetFactura;
import finanmadrid.persistencia.DAO.DetalleFacturaDAO;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.proceso.factura.ActualizarProcesoFacturacionSqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.BorrarPrevioFacturacionDetalle;
import finanmadrid.persistencia.filters.proceso.factura.BorrarPrevioFacturacionFactura;
import finanmadrid.persistencia.filters.proceso.factura.ConsultaEstatusProcesoSqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.ConsultaPropietarioProcesoSqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.ConsultaFacturasEmitidasSqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.ConsultaFacturasExcluidasSqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.ConsultaFacturasNoEmitidasSqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.ConsultaFacturasSinEmitirSqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.ConsultaFacturasSqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.ConsultaFacturasTotalesSqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.ConsultaRequiereFacturacionSqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.GetCountFacturasPeriodo;
import finanmadrid.persistencia.filters.proceso.factura.GetFacturasEmitidas;
import finanmadrid.persistencia.filters.proceso.factura.RegresarProcesoFacturacionSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.ConsultaFactura;
import finanmadrid.persistencia.pojo.DetalleFactura;
import finanmadrid.persistencia.pojo.EstatusPeriodoFactura;
import finanmadrid.persistencia.pojo.Factura;
import finanmadrid.persistencia.pojo.FacturaEmision;
import finanmadrid.persistencia.pojo.FacturaHistPdf;
import finanmadrid.persistencia.pojo.FacturaPdf;
import finanmadrid.persistencia.pojo.FmatfTBitFactura;
import finanmadrid.persistencia.pojo.FmatfTBitFacturaHist;
import finanmadrid.persistencia.pojo.FmatfTCatEstatusFactura;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTStatusPeriodoFactura;
import finanmadrid.persistencia.pojo.FmatfTStatusPeriodoFacturaId;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.PropietarioPeriodoFactura;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SqlConteoFacturas;
import finanmadrid.persistencia.pojo.SqlContratosExcluidos;
import finanmadrid.persistencia.pojo.SqlFactura;
import finanmadrid.persistencia.pojo.SqlReporteFacturas;
import finanmadrid.persistencia.pojo.SqlRequiereFactura;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.persistencia.storeProcedure.autorizaciones.DetalleFacturacionSPCaller;
import finanmadrid.persistencia.storeProcedure.factura.GenerarXMLFactura;

@SuppressWarnings("unchecked")
public class FacturaManejadorImpl extends SiafaManejador implements FacturaService{
	private static final Log log = LogFactory.getLog(ScoringManejador.class);
	
	private DetalleFacturaDAO detFacturaDao;
	private FilterService filterService;
	private Cat2015Service catManejador;
	private CalculoCatManejador calculoManejador;
	private ServerClientLocator serverClientLocator;

	
	/**
	 * 
	 * @param fac
	 * @return
	 */
	public 	List<?> findByContract( Factura fac){
		return detFacturaDao.findByContrato(fac.getSearch(), fac.getCatTipoFactura().getIdTipoFactura().toString(),fac.getCatClaseFactura().getIdClaseFactura().toString(), false);
		
	}
	/**
	 * 
	 * @param fac
	 * @return
	 */
	public List<?> findCorreo(Factura fac){		
		Long tipoFactura=fac.getCatTipoFactura().getIdTipoFactura();
		 List<DetFactura> list = new ArrayList<DetFactura>();
		 List<DetFactura> listf = null;
		 List<DetFactura> listh = null;
		 boolean individual = true;
		if(tipoFactura == null||tipoFactura == 0||tipoFactura == 3||tipoFactura == 4||tipoFactura == 7||tipoFactura == 8){
			individual = true;
		}
		else{
			individual = false;
		}			
		
			GetFacturasEmitidas factFilterf = new GetFacturasEmitidas(fac.getSearch(),fac.getFechaIni(),fac.getFechaFin(),fac.getFechaIniCobros(),fac.getFechaFinCobros(), new Long(fac.getCatTipoFactura().getIdTipoFactura().toString()),fac.getEnvioFactura(),fac.getStart(),individual);
			//GetFacturasEmitidasHistorico factFilterh = new GetFacturasEmitidasHistorico(fac.getSearch(),fac.getFechaIni(),fac.getFechaFin(),fac.getFechaIniCobros(),fac.getFechaFinCobros(), new Long(fac.getCatTipoFactura().getIdTipoFactura().toString()),fac.getEnvioFactura(),fac.getStart(),individual);
			factFilterf.setClase(new DetFactura());
			//factFilterh.setClase(new DetFactura());
			try{
				int paginado=0;
				if(fac.isPaginado()){
					paginado=20;
				}
				listf = (List<DetFactura>) filterService.findBySqlFilter(factFilterf,fac.getStart().intValue(), paginado);
				//listh = (List<DetFactura>) filterService.findBySqlFilter(factFilterh,fac.getStart().intValue(), paginado);
				
				if(!listf.isEmpty()){
					list.addAll(listf);
//					for (int i = 0; i < listf.size(); i++){
//						list.add(listf.get(i));
//					}
				}
				
				//if(!listh.isEmpty()){
					//list.addAll(listh);
//					for (int i = 0; i < listh.size(); i++){
//						list.add(listh.get(i));
//					}
				//}

				
			}
			catch(Exception e){
				e.printStackTrace();
			}
		//	list= detFacturaDao.getCorreo(fac.getSearch(),fac.getFechaIni(),fac.getFechaFin(),fac.getFechaIniCobros(),fac.getFechaFinCobros(), new Long(fac.getCatTipoFactura().getIdTipoFactura().toString()),fac.getEnvioFactura(),fac.getStart(),fac.isPaginado());
		
		return list;
	
	}
	public Long getCountCorreo(Factura fac){
		Long count=null;
		Long tipoFactura=fac.getCatTipoFactura().getIdTipoFactura();
		boolean individual= true;
		if(tipoFactura==null||tipoFactura==0||tipoFactura==3||tipoFactura==4||tipoFactura==7||tipoFactura==8){
			individual=true;
			}
		else{
			individual=false;
		}
		try{
		GetFacturasEmitidas factFilterf = new GetFacturasEmitidas(fac.getSearch(),fac.getFechaIni(),fac.getFechaFin(),fac.getFechaIniCobros(),fac.getFechaFinCobros(), new Long(fac.getCatTipoFactura().getIdTipoFactura().toString()),fac.getEnvioFactura(),fac.getStart(),individual);
		//GetFacturasEmitidasHistorico factFilterh = new GetFacturasEmitidasHistorico(fac.getSearch(),fac.getFechaIni(),fac.getFechaFin(),fac.getFechaIniCobros(),fac.getFechaFinCobros(), new Long(fac.getCatTipoFactura().getIdTipoFactura().toString()),fac.getEnvioFactura(),fac.getStart(),individual);		

		factFilterf.setClase(null);
		factFilterf.setCount(true);
		factFilterf.setUniqueOperation( UniqueOperation.single());
		count = ((BigDecimal) filterService.getUniqueResultBySqlFilter(factFilterf)).longValue();

//		factFilterh.setClase(null);
//		factFilterh.setCount(true);
//		factFilterh.setUniqueOperation( UniqueOperation.single());
//		count += ((BigDecimal) filterService.getUniqueResultBySqlFilter(factFilterh)).longValue();
		
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return count;
		//return detFacturaDao.getCountCorreo(fac.getSearch(),fac.getFechaIni(),fac.getFechaFin(),fac.getFechaIniCobros(),fac.getFechaFinCobros(), new Long(fac.getCatTipoFactura().getIdTipoFactura().toString()),fac.getEnvioFactura());
	}

	/**
	 * 
	 * @param idFactura
	 * @return
	 */
	private FacturaPdf getDocFactura(Long idFactura){
		FacturaPdf fact = null;
		try{
			fact = (FacturaPdf)findById(idFactura,FacturaPdf.class);

		}
		catch(Exception e){
			log.error(e.getMessage());
			e.printStackTrace();
		}
		return fact;	
	}

	/**
	 * 
	 * @param idFactura
	 * @return
	 */
	private FacturaHistPdf getDocFacturaHist(Long idFactura){
		FacturaHistPdf facth = null;
		try{
			facth = (FacturaHistPdf)findById(idFactura,FacturaHistPdf.class); 
		}
		catch(Exception e){
			log.error(e.getMessage());
			e.printStackTrace();
		}
		return facth;	
	}
	
	/**
	 * 
	 * @param dte
	 * @throws Exception 
	 */
		public String guardarFactura(DetFactura dte) throws Exception  {
			String error="";
			try{		
				
					Decode64 pdf64 = new Decode64();
					FacturaPdf facturaPdf = null;
					FacturaHistPdf facturaPdfHist = null;
					
					facturaPdf = getDocFactura(dte.getIdFactura());
					
					if(facturaPdf == null){
						facturaPdfHist = getDocFacturaHist(dte.getIdFactura());
					}
					
					if(facturaPdf != null){
					
						//valida que cada factura tenga por lo menos el archivo xml
						//System.out.println("Antes de llegar a la validación");
						if(facturaPdf.getXml() == null || !ValidatorUtil.validateEmail(dte.getCorreo())){
							//MACA 28/11/2013 Se agrega contrato para identificar el folio de la factura.
							error = "\r\n- ID FACTURA: "+facturaPdf.getIdFactura()+" - CONTRATO: "+dte.getContrato()+" - CORREO: "+dte.getCorreo();						
						}
						else{
							InputStream input = pdf64.getFileInput(facturaPdf.getXml());
							boolean existeXml = false;
							if(facturaPdf.getXmlFactura() != null){
								existeXml = true;
							}
							InputStream inputXml = null;
							String names[];
							InputStream datos[];
							if(existeXml){
								inputXml = new  ByteArrayInputStream(facturaPdf.getXmlFactura().getBytes());
								datos = new InputStream [2];
								datos[0] = input;
								datos[1] = inputXml;
								names = new String [2];
								names[0] = "Factura_"+dte.getContrato()+".pdf";
								names[1] = "Factura_"+dte.getContrato()+".xml";												
							}
							else{
								datos = new InputStream [1];
								datos[0] = input;
								names = new String [1];
								names[0] = "Factura_"+dte.getContrato()+".pdf";//,"Factura_"+dte.getContrato()+".xml"};					
							}
							SMTPTemp smtp = new SMTPTemp();			
							String [] direcciones={"mchavez@finanmadrid.com.mx"};//,"salejandro@finanmadrid.com.mx","jrivera@cibanco.com","dmares@finanmadrid.com.mx"};
							//String [] direcciones={"salejandro@finanmadrid.com.mx","jrivera@cibanco.com","dmares@finanmadrid.com.mx"};//,"salejandro@finanmadrid.com.mx","jrivera@cibanco.com","dmares@finanmadrid.com.mx"};
							//String names[]={"Factura_"+dte.getContrato()+".pdf"};//,"Factura_"+dte.getContrato()+".xml"};
						//	InputStream datos[]={input};//,inputXml};
							//System.out.println("Datos: "+dte.getCorreo()+" - "+names+" - "+datos);
							//smtp.send("Factura Electrónica Finanmadrid", "shostan@gmail.com", null, direcciones, null, true,names,datos ); //dte.getCorreo()
							smtp.send("Factura Electrónica Finanmadrid", dte.getCorreo() , null, direcciones, null, true,names,datos ); //dte.getCorreo()				
							Factura factura = (Factura)findById(dte.getIdFactura(), Factura.class);
							factura.setFechaEntrega(new Date());				
							guardar(factura);
							//guardarBitFactura(getMaxID(FmatfTBitFactura.class, "idBitFactura"),dte.getIdFactura(),"S","Factura enviada a: "+dte.getCorreo());
						}
					/*	if(!error.equals("")){
							String [] errors={"No Existe archivo para ser enviados en las facturas: "+error};
							throw new ValidationException("msg.error.arg",errors);
						}*/
					}else{
						if(facturaPdfHist.getXml() == null || !ValidatorUtil.validateEmail(dte.getCorreo())){
							//MACA 28/11/2013 Se agrega contrato para identificar el folio de la factura.
							error = "\r\n- ID FACTURA: "+facturaPdfHist.getIdFactura()+" - CONTRATO: "+dte.getContrato()+" - CORREO: "+dte.getCorreo();						
						}
						else{
							InputStream input= pdf64.getFileInput(facturaPdfHist.getXml());
							boolean existeXml=false;
							if(facturaPdfHist.getXmlFactura()!=null){
								existeXml=true;
							}
							InputStream inputXml=null;
							String names[];
							InputStream datos[];
							if(existeXml){
								inputXml = new ByteArrayInputStream(facturaPdfHist.getXmlFactura().getBytes());
								datos = new InputStream [2];
								datos[0] = input;
								datos[1] = inputXml;
								names = new String [2];
								names[0] = "Factura_"+dte.getContrato()+".pdf";
								names[1] = "Factura_"+dte.getContrato()+".xml";												
							}
							else{
								datos=new InputStream [1];
								datos[0] = input;
								names=new String [1];
								names[0] = "Factura_"+dte.getContrato()+".pdf";//,"Factura_"+dte.getContrato()+".xml"};					
							}
							SMTPTemp smtp = new SMTPTemp();			
							String [] direcciones={"mchavez@finanmadrid.com.mx"};//,"salejandro@finanmadrid.com.mx","jrivera@cibanco.com","dmares@finanmadrid.com.mx"};
							//String [] direcciones={"salejandro@finanmadrid.com.mx","jrivera@cibanco.com","dmares@finanmadrid.com.mx"};//,"salejandro@finanmadrid.com.mx","jrivera@cibanco.com","dmares@finanmadrid.com.mx"};
							//smtp.send("Factura Electrónica Finanmadrid", "shostan@gmail.com", null, direcciones, null, true, names, datos );
							smtp.send("Factura Electrónica Finanmadrid", dte.getCorreo(), null, direcciones, null, true, names, datos );
							//Factura factura = (Factura)findById(dte.getIdFactura(), Factura.class);
							//factura.setFechaEntrega(new Date());				
							//guardar(factura);
							//guardarBitFactura(getMaxID(FmatfTBitFactura.class, "idBitFactura"),dte.getIdFactura(),"S","Factura enviada a: "+dte.getCorreo());
						}
					}
			} catch (Exception e) {
				log.error(e.getMessage());			
				guardarBitFactura(getMaxID(FmatfTBitFactura.class, "idBitFactura"),dte.getIdFactura(),"N",e.getMessage()+" la factura es "+dte.getIdFactura());	
				//String [] errors={e.getMessage()};
				throw e;
				
			}
			return error;
		}
	
	
	/**
	 * Sirve para transformar  la respuesta del webservice para obtener el pdf
	 * @param dte
	 * @throws Exception 
	 */
	public byte [] mostrarFactura(DetFactura dte) throws Exception  {
		byte [] file = null;
		try{						
			Decode64 pdf64 = new Decode64();
			FacturaPdf fact = null;
			FacturaHistPdf facth = null;
			
			fact = getDocFactura(dte.getIdFactura());
			
			if(fact != null){
				//file = pdf64.getFileByte(getDocFactura(dte.getIdFactura()).getXml());
				file = pdf64.getFileByte(fact.getXml());
				guardarBitFactura(getMaxID(FmatfTBitFactura.class, "idBitFactura"),dte.getIdFactura(),"S","Factura enviada a: "+dte.getCorreo());
			}else{
				facth = getDocFacturaHist(dte.getIdFactura());
				file = pdf64.getFileByte(facth.getXml());
				//guardarBitFacturaHist(getMaxID(FmatfTBitFacturaHist.class, "idBitFactura"),dte.getIdFactura(),"S","Factura enviada a: "+dte.getCorreo());
			}
			
//			if(file != null){
//				guardarBitFactura(getMaxID(FmatfTBitFactura.class, "idBitFactura"),dte.getIdFactura(),"S","Factura enviada a: "+dte.getCorreo());
//			}else{
//				file = pdf64.getFileByte(getDocFacturaHist(dte.getIdFactura()).getXml());
//				guardarBitFactura(getMaxID(FmatfTBitFactura.class, "idBitFactura"),dte.getIdFactura(),"S","Factura enviada a: "+dte.getCorreo());
//			}
			

				
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
			
			guardarBitFactura(getMaxID(FmatfTBitFactura.class, "idBitFactura"),dte.getIdFactura(),"N",e.getMessage()+" la factura es "+dte.getIdFactura());
			
		}
		return file;
	}
	
	/**
	 * Guarda a bitacora factura
	 * @param idBit
	 * @param idFactura
	 * @param status
	 * @param message
	 */
	private void guardarBitFactura(Long idBit, Long idFactura, String status, String message){
		FmatfTBitFactura bitacoraFactur = new FmatfTBitFactura(idBit, idFactura, status, message, new Date());
		guardar(bitacoraFactur);
	}
	
	/**
	 * Guarda a bitacora histórica factura
	 * @param idBit
	 * @param idFactura
	 * @param status
	 * @param message
	 */
	private void guardarBitFacturaHist(Long idBit, Long idFactura, String status, String message){
		FmatfTBitFacturaHist bitacoraFactur = new FmatfTBitFacturaHist(idBit, idFactura, status, message, new Date());
		guardar(bitacoraFactur);
	}
		 
	/**
	 * Ve si la respuesta del servicio fui verdadera si no manda un false
	 */
	public  String  getResult(Document doc){
		 NodeList nodes = doc.getElementsByTagName("Response");	       
		     for (int i = 0; i < nodes.getLength();) {		    	 
		       Element element = (Element) nodes.item(i);
		       NodeList title = element.getElementsByTagName("Result");
		       Element line = (Element) title.item(0);
		       i++;
		       return  getCharacterDataFromElement(line);		      
		     }		
		     return null;
	}
	
	
	/**
	 * Obtiene el  codigo 64 de la respuesta del webservice
	 */
	public  String getPdf(Document doc){
		NodeList nodes = doc.getElementsByTagName("ResponseData");	       
	     for (int i = 0; i < nodes.getLength(); ) {
	       Element element = (Element) nodes.item(i);
	       NodeList title = element.getElementsByTagName("ResponseData3");
	       Element line = (Element) title.item(0);
	       i++;
	       return  getCharacterDataFromElement(line);		     
	     }		
	     return null;
	}
		
	
	/**
	 * Obtiene el  codigo 64 de la respuesta del webservice
	 */
	public  String getXML(Document doc){
		NodeList nodes = doc.getElementsByTagName("ResponseData");	       
	     for (int i = 0; i < nodes.getLength(); ) {
	       Element element = (Element) nodes.item(i);
	       NodeList title = element.getElementsByTagName("ResponseData1");
	       Element line = (Element) title.item(0);
	       i++;
	       return  getCharacterDataFromElement(line);		     
	     }		
	     return null;
	}
	/**
	 * Obtiene el  codigo 64 de la respuesta del webservice
	 */
	public  String getError(Document doc){
		NodeList nodes = doc.getElementsByTagName("Response");	       
	     for (int i = 0; i < nodes.getLength(); ) {
	       Element element = (Element) nodes.item(i);
	       NodeList title = element.getElementsByTagName("Data");
	       Element line = (Element) title.item(0);
	       i++;
	       String error=getCharacterDataFromElement(line);
	       System.out.println("error "+error);
	       if(error.length()>299){
	    	 error=  error.substring(0, 299);
	       }	       
	       return  error;		     
	     }		
	     return null;
	}
	

	@Override
	public List<?> findAll(Class<?> clase) {		
		return getSiafaDAO().findAll(clase);
	}
	/**
	 * 
	 */
	public List<?> findByWhere(String where, Class<?> clase){
		return getSiafaDAO().findByWhere(where, clase);
	}
	
	/**
	 * 
	 * 
	 * @param idProsOper
	 * @param solicitantesList
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void ejecutarSpInformeFacturacion(final Long idPeriodo,  final Long tipoFacturacion, final Long idUsuario)  throws ValidationException, FinanMadridException {	
		try {
			DetalleFacturacionSPCaller detalleFacturacionSPCaller = new DetalleFacturacionSPCaller(idPeriodo, tipoFacturacion,  idUsuario);
			ejecutarSP(detalleFacturacionSPCaller);			
		} catch (Exception e) {
			//log.error("Error al ejecutar el scoring Buro de Crédito", e);
			throw new FinanMadridException(e, "notificacion.general", "Ejecución informe detalle de facturacion.");
		}
	}
	
	/**
	 * calcula el cat  para las factura es utilizado  en el cron
	 */
	public void  getCat() throws FinanMadridException{
		Double cat = 0.0;
//		CatManejador catManejador=new CatManejador();
//		AmortizacionManejador handler = new AmortizacionManejador();
		
//		List<SqlAmortizaciones> amortiza = null;
		VwMontoFinanciado monto = null;
		
//		VwProsVehiculoCotizacion vehiculoCotizacion = null;
//		Cotizaciones cotizacion = null;
//		Operaciones operacion = null;
//		VwProsAccesoriosNoFinan accesoriosNoFinan = null;
		
		Factura fac = null;
		ConsultaFactura consulta = null;
		
//		Long idOper = null;
//		Long plazo = null;
		
		List<ConsultaFactura> listAmorti = detFacturaDao.getNumeroMaxReciboTablaAmortizacion();
		for(int i=0;i<listAmorti.size();i++){			
			consulta= listAmorti.get(i);
//			idOper = listAmorti.get(i).getIdOper();

//			amortiza = handler.findAmortizaOper(consulta.getIdOper());
		///	List<SqlAmortizaciones> tablaAMortizacion=(List<SqlAmortizaciones>)detFacturaDao.getVWTablaAmortizacion(consulta.getIdOper());
			monto = detFacturaDao.getMontoCredito(consulta.getIdOper());
			
			if(monto!=null&&monto.getMonto()!=null){				
//				cat=catManejador.mkCatOp(monto.getMonto(), amortiza, consulta.getIdOper());
//				cat = catManejador.mkCatOp(consulta.getIdOper());
				cat = catManejador.mkCatOpGenerico(consulta.getIdOper());
				cat = FormatNumber.porcentaje(cat, 1);
			}					
			fac=(Factura) findById(consulta.getIdFactura(), Factura.class);
			
			fac.setCat(cat);		
			getSiafaDAO().getSesion().flush();
			getSiafaDAO().getSesion().clear();
			guardarFactura(fac);
		}
		
	}
	/**
	 * Obtiene los datos del documento  xml
	 */
	  public  String getCharacterDataFromElement(Element e) {
		   Node child = e.getFirstChild();
		   if (child instanceof CharacterData) {
		     CharacterData cd = (CharacterData) child;
			       return cd.getData();		       
		     }
		   return "?";
		 }
	/**
	 * 
	 */
	private void guardarFactura(Factura factura){
		guardar(factura);
	}


	@Override
	public Long getCountFacturas(Long periodo, Long idPropietario) {
		Long count = null;
		GetCountFacturasPeriodo facturaFilter = new GetCountFacturasPeriodo(periodo, idPropietario);
		facturaFilter.setClase(null);
		facturaFilter.setCount(true);
		facturaFilter.setUniqueOperation( UniqueOperation.single());
		try {
			count= ((BigDecimal) filterService.getUniqueResultBySqlFilter(facturaFilter)).longValue();
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		return count;
	}
	
	public void borrarPrevioDetalle(Long periodo, Long idPropietario){
		BorrarPrevioFacturacionDetalle borrarPrevioDet = new BorrarPrevioFacturacionDetalle(idPropietario, periodo);
		try {
			filterService.executeBySqlFilter(borrarPrevioDet);
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
	}

	public void borrarPrevioFactura(Long periodo, Long idPropietario){
		BorrarPrevioFacturacionFactura borrarPrevioFac = new BorrarPrevioFacturacionFactura(idPropietario, periodo);
		try {
			filterService.executeBySqlFilter(borrarPrevioFac);
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void borrarDetalleFactura(Long periodo, Long propietario) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void borrarFactura(Long periodo, Long propietario) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public List<EstatusPeriodoFactura> estatusProceso(Long periodo) throws FinanMadridException {
		List<EstatusPeriodoFactura> resultLst = new ArrayList<EstatusPeriodoFactura>();
		ConsultaEstatusProcesoSqlFilter consultaEstatus = new ConsultaEstatusProcesoSqlFilter(periodo);
		List<FmatfTStatusPeriodoFactura> estatusPeriodoFactura =  (List<FmatfTStatusPeriodoFactura>) filterService.findBySqlFilter(consultaEstatus);
		for (FmatfTStatusPeriodoFactura estFactura : estatusPeriodoFactura){
			EstatusPeriodoFactura estatusPerFact = new EstatusPeriodoFactura();
			estatusPerFact.setIdEstatusFactura(estFactura.getIdEstatusFactura().getIdEstatusFactura());
			estatusPerFact.setIdPeriodo(estFactura.getId().getIdPeriodo().getIdPeriodo());
			estatusPerFact.setIdPropietario(estFactura.getId().getIdPropietario().getIdPropietario());
			
			FmatfTCatPropietario propietario = estFactura.getId().getIdPropietario();
			estatusPerFact.setDescripcion(propietario.getDescripcion().replace(" ", ""));
			
			resultLst.add(estatusPerFact);
		}
		return resultLst;
	}

	@Override
	public List<PropietarioPeriodoFactura> propietariosProceso(Long periodo) throws FinanMadridException {
		List<PropietarioPeriodoFactura> resultLst = new ArrayList<PropietarioPeriodoFactura>();
		ConsultaPropietarioProcesoSqlFilter consultaEstatus = new ConsultaPropietarioProcesoSqlFilter(periodo);
		resultLst = (List<PropietarioPeriodoFactura>) filterService.findBySqlFilter(consultaEstatus);
		
		return resultLst;
	}	

	@Override
	public List<EstatusPeriodoFactura> estatusPropProceso(Long periodo) throws FinanMadridException {
		List<EstatusPeriodoFactura> resultLst = new ArrayList<EstatusPeriodoFactura>();
		ConsultaPropietarioProcesoSqlFilter consultaEstatus = new ConsultaPropietarioProcesoSqlFilter(periodo);
		List<PropietarioPeriodoFactura> estatusPeriodoFactura =  (List<PropietarioPeriodoFactura>) filterService.findBySqlFilter(consultaEstatus);
		for (PropietarioPeriodoFactura estFactura : estatusPeriodoFactura){
			EstatusPeriodoFactura estatusPerFact = new EstatusPeriodoFactura();
			estatusPerFact.setIdEstatusFactura(estFactura.getIdEstatusFactura());
			estatusPerFact.setIdPeriodo(estFactura.getIdPeriodo());
			estatusPerFact.setIdPropietario(estFactura.getIdPropietario());
			
			estatusPerFact.setDescripcion(estFactura.getDescripcion().replace(" ", ""));
			
			resultLst.add(estatusPerFact);
		}
		return resultLst;
	}	
	
	@Override
	public void agregarEstatusProceso(Long periodo, List<FmatfTCatPropietario> propietarios) throws FinanMadridException {
		if(propietarios.size() != 0){
			for (FmatfTCatPropietario fmatfTCatPropietario : propietarios) {
				FmatfTStatusPeriodoFactura status = new FmatfTStatusPeriodoFactura();
				status.setId(new FmatfTStatusPeriodoFacturaId(new FmatfTCatPropietario(fmatfTCatPropietario.getIdPropietario()), new CatPeriodosContables(periodo)));
				status.setIdEstatusFactura(new FmatfTCatEstatusFactura(SiafaConstantes.PrevioFacturacionPr));
				guardar(status);				
			}
		}
	}	

	@Override
	public void agregarEstatusProcesoCovid(Long periodo, List<FmatfTCatPropietario> propietarios) throws FinanMadridException {
		if(propietarios.size() != 0){
			for (FmatfTCatPropietario fmatfTCatPropietario : propietarios) {
				FmatfTStatusPeriodoFactura status = new FmatfTStatusPeriodoFactura();
				status.setId(new FmatfTStatusPeriodoFacturaId(new FmatfTCatPropietario(fmatfTCatPropietario.getIdPropietario()), new CatPeriodosContables(periodo)));
				status.setIdEstatusFactura(new FmatfTCatEstatusFactura(SiafaConstantes.PrevioFacturacionEx));
				actualizar(status);				
			}
		}
	}	
	
	@Override
	public void actualizarProcesoFacturacion(Long periodo, Long idPropietario, Long estatus) {
		
		if(idPropietario != null){
			ActualizarProcesoFacturacionSqlFilter actualizarProcesoFact = new ActualizarProcesoFacturacionSqlFilter(idPropietario, periodo, estatus);
			try {
				filterService.executeBySqlFilter(actualizarProcesoFact);
			} catch (FinanMadridException e) {
				e.printStackTrace();
			}
		}else{
			ActualizarProcesoFacturacionSqlFilter actualizarProcesoFact = new ActualizarProcesoFacturacionSqlFilter(null, periodo, estatus);
			try {
				filterService.executeBySqlFilter(actualizarProcesoFact);
			} catch (FinanMadridException e) {
				e.printStackTrace();
			}
		}
		

		
	}
	
	@Override
	public void regresarProcesoFacturacion(Long periodo, Long idPropietario, Long estatus) {
		RegresarProcesoFacturacionSqlFilter regresarProcesoFact = new RegresarProcesoFacturacionSqlFilter(idPropietario, periodo, estatus);
		try {
			filterService.executeBySqlFilter(regresarProcesoFact);
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void getCat(Long periodo, Long propietario) throws FinanMadridException {
		Double cat = 0.0;
		Factura fac = null;
		ConsultaFactura consulta = null;
		List<ConsultaFactura> listAmorti = detFacturaDao.getFacturasSinCat(periodo, propietario);
		Long per = periodo - 1;
		for(int i=0;i<listAmorti.size();i++){			
			consulta = listAmorti.get(i);

			if(consulta.getContratos().equals(1L)){
				//Nuevo método para obtener CAT --> Aris 15/Dic/2016
				cat = calculoManejador.consultarUltimoCAT(consulta.getIdOper(), per);
				cat = FormatNumber.porcentaje(cat, 1);
			}
			

			//cat = catManejador.mkCatOp(consulta.getIdOper());

////			amortiza = handler.findAmortizaOper(consulta.getIdOper());
//			monto = detFacturaDao.getMontoCredito(consulta.getIdOper());
//			if (monto != null && monto.getMonto() != null) {	
////				cat = catManejador.mkCatOp(monto.getMonto(), amortiza, consulta.getIdOper());
//				cat = catManejador.mkCatOp(consulta.getIdOper());
//				cat = FormatNumber.porcentaje(cat, 1);
//			}					

			fac =(Factura) findById(consulta.getIdFactura(), Factura.class);
			fac.setCat(cat);		
			getSiafaDAO().getSesion().flush();
			getSiafaDAO().getSesion().clear();
			guardarFactura(fac);
			consulta = null;
			fac = null;
		}
	}
	
	@Override
	public List<SqlFactura> facturasEmitir(Long idPropietario, Long idPeriodo) throws FinanMadridException {
		ConsultaFacturasSinEmitirSqlFilter sqlfilter = new ConsultaFacturasSinEmitirSqlFilter(idPeriodo, idPropietario);
		List<SqlFactura> facturas = new ArrayList<SqlFactura>();
		facturas = (List<SqlFactura>) filterService.findBySqlFilter(sqlfilter);
		
		return facturas;
	}

	public List<SqlConteoFacturas> facturasTotal(Long idPeriodo) throws FinanMadridException {
		ConsultaFacturasTotalesSqlFilter sqlfilter = new ConsultaFacturasTotalesSqlFilter(idPeriodo);
		List<SqlConteoFacturas> totalFacturas = new ArrayList<SqlConteoFacturas>();
		totalFacturas = (List<SqlConteoFacturas>) filterService.findBySqlFilter(sqlfilter);
		
		return totalFacturas;
		
	}
	
	public List<SqlConteoFacturas> facturasEmitidas(Long idPeriodo) throws FinanMadridException {
		ConsultaFacturasEmitidasSqlFilter sqlfilter = new ConsultaFacturasEmitidasSqlFilter(idPeriodo);
		List<SqlConteoFacturas> emitidasFacturas = new ArrayList<SqlConteoFacturas>();
		emitidasFacturas = (List<SqlConteoFacturas>) filterService.findBySqlFilter(sqlfilter);
		
		return emitidasFacturas;
		
	}
	
	public List<SqlConteoFacturas> facturasNoEmitidas(Long idPeriodo) throws FinanMadridException {
		ConsultaFacturasNoEmitidasSqlFilter sqlfilter = new ConsultaFacturasNoEmitidasSqlFilter(idPeriodo);
		List<SqlConteoFacturas> noEmitidasFacturas = new ArrayList<SqlConteoFacturas>();
		noEmitidasFacturas = (List<SqlConteoFacturas>) filterService.findBySqlFilter(sqlfilter);
		
		return noEmitidasFacturas;
		
	}	
	
	public List<SqlReporteFacturas> lstFacturas(Long idPeriodo) throws FinanMadridException {
		ConsultaFacturasSqlFilter sqlfilter = new ConsultaFacturasSqlFilter(idPeriodo);
		List<SqlReporteFacturas> lstFacturas = new ArrayList<SqlReporteFacturas>();
		lstFacturas = (List<SqlReporteFacturas>) filterService.findBySqlFilter(sqlfilter);
		
		return lstFacturas;
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.factura.FacturaService#generarFacturacion(java.lang.Long, java.lang.Long)
	 */
	@Override
	public void generarFacturacion(Long idFactura, Double cat)	throws FinanMadridException {
		log.debug("Procesando factura "+idFactura+"...");
		try {
			//GenerarXMLFactura xmlCaller = new GenerarXMLFactura(idFactura, FormatNumber.porcentaje(cat, 1));
			GenerarXMLFactura xmlCaller = new GenerarXMLFactura(idFactura, cat);
			ejecutarSP(xmlCaller);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al procesar factura "+idFactura);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.factura.FacturaService#generarEmision(java.lang.Long)
	 */
	@Override
	public void guardarEmision(Long idFactura, String entidad, String country, String requestor, String data2, String userName)	throws FinanMadridException {
		log.debug("Procesando factura "+idFactura+"...");
		try {
			List<SqlRequiereFactura> lstRequiere = new ArrayList<SqlRequiereFactura>();
			
			lstRequiere = (List<SqlRequiereFactura>) filterService.findBySqlFilter(new ConsultaRequiereFacturacionSqlFilter(idFactura));
			
			FacturaEmision factura = (FacturaEmision)findById(idFactura, FacturaEmision.class);
//			
//			List<DetalleFactura> detalleFacturaLst = (List<DetalleFactura>)findByProperty("factura.idFactura", idFactura, DetalleFactura.class);
//			
//			Long idOper = detalleFacturaLst.get(0).getIdOper();
//			Operaciones oper = new Operaciones();
//			Prospecto pros = new Prospecto();
//			oper = (Operaciones)findById(idOper, Operaciones.class);
//			pros = (Prospecto)findUniqueByProperties(Prospecto.class, "id.catAccesorios.tipoAccesorio = 24 and id.catRoles.idRol = 1 and statusActivo = 'S' and id.idAccesorio = 1 and id.prospectoOperaciones.idProsOper = ?", oper.getProspectoOperaciones().getIdProsOper());
			
			if(!lstRequiere.isEmpty()) {
				TransactionTag tag = new TransactionTag();
				//tag = requestTransaction(factura.getXml());
				tag = requestTransaction(factura.getXml(), entidad, country, requestor, data2, userName);

				if(tag.getResponse().isResult()){
					try{	
						Decode64 xmlDecod = new Decode64();
						String xmlFactura = xmlDecod.getFileString(tag.getResponseData().getResponseData1());					
						String pdf = tag.getResponseData().getResponseData3();
						factura.setFechaEmision(new Date());
						//guardar(factura);
						//FacturaPdf facturaPdf = (FacturaPdf) findById(factura.getIdFactura(), FacturaPdf.class);
						factura.setFacturaFisica(pdf);	
						factura.setXmlFacturaFisica(xmlFactura);
						guardar(factura);
					}catch (Exception e) {
						e.printStackTrace();
					}
				}else{
					log.debug("Agrega error...");
					factura.setObservaciones(tag.getResponse().getDescription());
					guardar(factura);
				}

				log.debug("Respuesta Web Service "+tag.getResponse().getDescription()+"...");

			}else {
				System.out.println("NO EMITO FACTURA");
			}
			

			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al emitir factura "+idFactura);
		}
	}
	
	private TransactionTag requestTransaction(String xml, String entidad, String country, String requestor, String data2, String userName) {
		System.out.println("Testing request transaction ..");	
		TransactionTag tag = new TransactionTag();
		try {
			
			RequestTransaction requestTransaction = new RequestTransaction();
			
			requestTransaction.setCountry(country);
			requestTransaction.setData1(xml);
			requestTransaction.setData2(data2);
			requestTransaction.setData3(" ");
			requestTransaction.setEntity(entidad);
			requestTransaction.setRequestor(requestor);
			requestTransaction.setTransaction(Transactions.CONVERT_NATIVE_XML.toString());
			requestTransaction.setUser(requestor);
			requestTransaction.setUserName(userName);
	 
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.FACTURACION, TipoServicio.WEB_SERVICE, ProveedorServicio.MYSUITE);
			RequestTransactionResponse response = (RequestTransactionResponse) webServiceClient.invocarServicio(WSActions.MST_REQ_TRANSACTION.getSoapAction(), requestTransaction, RequestTransactionResponse.class);
			
			tag = response.getRequestTransactionResult();
			System.out.println("Respuesta Web Service SYSO: " + tag.getResponse().getDescription());
			log.info("Respuesta Web Service INFO: " + tag.getResponse().getDescription());
			
		} catch (Exception e) {
			log.debug("testRequestTransaction RemoteException..."	+ e.toString());
		}
		return tag;
	}	
	
	private TransactionTag requestTransactionTest(String xml,String entidad, String country, String requestor, String data2, String userName) {
		System.out.println("Testing request transaction ..");	
		TransactionTag tag = new TransactionTag();
		try {
			
//			CatParametros cpe = (CatParametros) findById(SiafaConstantes.EmisionEntity, CatParametros.class);
//			CatParametros cpc = (CatParametros) findById(SiafaConstantes.EmisionCountry, CatParametros.class);
//			CatParametros cpr = (CatParametros) findById(SiafaConstantes.EmisionRequestor, CatParametros.class);
//			CatParametros cpd = (CatParametros) findById(SiafaConstantes.EmisionData2, CatParametros.class);
//			CatParametros cpu = (CatParametros) findById(SiafaConstantes.EmisionUserName, CatParametros.class);
			
			RequestTransaction requestTransaction = new RequestTransaction();
			
			requestTransaction.setCountry(country);
			requestTransaction.setData1(xml);
			requestTransaction.setData2(data2);
			requestTransaction.setData3(" ");
			requestTransaction.setEntity("AAA010101AAA");
			requestTransaction.setRequestor("cb6b2b32-2d5c-4c82-adc0-e1375c95a1a2");
			requestTransaction.setTransaction(Transactions.CONVERT_NATIVE_XML.toString());
			requestTransaction.setUser("cb6b2b32-2d5c-4c82-adc0-e1375c95a1a2");
			requestTransaction.setUserName("MX.AAA010101AAA.FME050125MS0");
		 
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.FACTURACION, TipoServicio.WEB_SERVICE, ProveedorServicio.MYSUITE);
			RequestTransactionResponse response = (RequestTransactionResponse) webServiceClient.invocarServicio(WSActions.MST_REQ_TRANSACTION.getSoapAction(), requestTransaction, RequestTransactionResponse.class);
			
			tag = response.getRequestTransactionResult();
			
			System.out.println("Description : " + tag.getResponse().getDescription());
			System.out.println("Data1 : " + response.getRequestTransactionResult().getResponseData().getResponseData1());
			System.out.println("Data2: " + response.getRequestTransactionResult().getResponseData().getResponseData2());
			System.out.println("Data3 : " + response.getRequestTransactionResult().getResponseData().getResponseData3());

			//System.out.println("Result : " + tag.getResponse().getResult());

		} catch (Exception e) {
			System.out.println("ttestRequestTransaction RemoteException..."
					+ e.toString());
		}
		return tag;
	}
	
	@Override
	public void excluirFacturasCovid(Long idPeriodo) throws FinanMadridException {
		log.debug("Excluir Facturas...");
		//List<Factura> lstFacturas = (List<Factura>) findByProperty("id_periodo = ?", idPeriodo, Factura.class);
		ConsultaFacturasExcluidasSqlFilter sqlFilter = new ConsultaFacturasExcluidasSqlFilter(idPeriodo);
		
		try {
			//Buscar todos los contratos con Beneficio y con datos de facturación
			List<SqlContratosExcluidos> lstExcluidos = (List<SqlContratosExcluidos>) filterService.findBySqlFilter(sqlFilter);
			
			while (lstExcluidos.size() != 0) {
				for (SqlContratosExcluidos sqlContratosExcluidos : lstExcluidos) {
					eliminar(DetalleFactura.class, "id_factura = ?", sqlContratosExcluidos.getIdFactura());
					eliminar(Factura.class, "id_factura = ?", sqlContratosExcluidos.getIdFactura());
					System.out.println("ELIMINANDO ID_FACTURA: "+sqlContratosExcluidos.getIdFactura());
					//lstExcluidos.remove(sqlContratosExcluidos);
				}
				lstExcluidos = (List<SqlContratosExcluidos>) filterService.findBySqlFilter(sqlFilter);
			}

			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al excluir facturas...");
		}
		
		//Borrar cada registro en Detalle Factura y Factura vía el periodo
		
		
	}	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public DetalleFacturaDAO getDetFacturaDao() {
		return  detFacturaDao;
	}

	public void setDetFacturaDao(DetalleFacturaDAO detFacturaDao) {
		this.detFacturaDao = detFacturaDao;
	}
	public void setCatManejador(Cat2015Service catManejador) {
		this.catManejador = catManejador;
	}
	public void setCalculoManejador(CalculoCatManejador calculoManejador) {
		this.calculoManejador = calculoManejador;
	}
	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}

}

