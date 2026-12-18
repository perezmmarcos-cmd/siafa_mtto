package hildebrando.framework.util.mail;

import finanmadrid.exceptions.ValidationException;
import hildebrando.framework.util.ValidatorUtil;
import hildebrando.framework.util.mail.SMTPSenderCamp.MyAuthenticator;

import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.ResourceBundle;
import java.util.Set;

import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.SendFailedException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.util.ByteArrayDataSource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.sun.mail.smtp.SMTPAddressFailedException;
import com.sun.mail.smtp.SMTPAddressSucceededException;
import com.sun.mail.smtp.SMTPSendFailedException;

public abstract class SMTPSenderPLD {

	private static Logger log = LogManager.getLogger(SMTPSenderPLD.class);	
	private static ResourceBundle rb =	ResourceBundle.getBundle("finanmadrid.ApplicationResources");	
	private static final String MAIL_SMTP_HOST = rb.getString("MAIL_SMTP_HOST_FP");//"localhost";//"10.0.2.88";//rb.getString("MAIL_SMTP_HOST");
	private static final  String HTTP_HOST ="http://100.162.2.43:8080/siafa"; //rb.getString("HTTP_HOST");
	private static  String DE = "FINANMADRID MEXICO S.A. DE C.V.";//rb.getString("DE");
	private static  String ASUNTO = "Clientes Alto Riesgo";//rb.getString("ASUNTO");
	private static final String EXT ="";// rb.getString("EXT");
	protected BodyPart mbp1 = new MimeBodyPart();	
	private static SMTPSender instance = null;
	//private static String user = "FACTFINANM";
	//private static String password = "F@c$21.F%20_m";
	private static String user = "SISTSIAFA";
	private static String password = "F1N@N_m@20/15";
	static Authenticator autho;
	static Session session;
	/**
	 * 
	 */
	public SMTPSenderPLD() {
	
	}

	/**
	 * 
	 * @param names
	 * @param mails
	 * @throws Exception 
	 */
	public  void send( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collect( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }

	/**
	 * 
	 * @param names
	 * @param mails
	 * @throws Exception 
	 */
	public  void sendPld( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String tipo, String contrato, String inusualidad, String descripcion) throws Exception{
		String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}

			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    
			//Getting the system properties 
		    Properties props = System.getProperties();		    

		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);

		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    msg.setSubject( name );

		    collectPld( msg, name, params, tipo, contrato, inusualidad, descripcion);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    		}
		    	}
		    }		      		    		        
		    
		    // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;				
			}
		}
  }

	
	public  void sendReestructuraCobranza( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectReestructuraCobranza( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	
	
	public  void sendReestructuraFormalizacion( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectReestructuraFormalizacion( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	
	
	
	public  void sendAviso( String name, String to, String []cc, String []bcc,  
			Object []params,boolean attachment,String fileName[],InputStream file[], 
			String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "facturacionelectronica@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturacionelectronica@cibanco.com"));
		    msg.setSubject( ASUNTO );		 
		    //msg.setFrom( interfasescontables )
		    collectAvisoClienteFormalizacion( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    

		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);		    
		    
		    
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    
		    
		    //Imagenes en correo
		    Map<String, String> inlineImages = new HashMap<String, String>();
		    inlineImages.put("logo", "C:/ArchivoSIAFA/Facturacion/logo.gif");
		    inlineImages.put("sat1", "C:/ArchivoSIAFA/Facturacion/SAT_1.png");
		    inlineImages.put("sat2", "C:/ArchivoSIAFA/Facturacion/SAT_2.png");
		    inlineImages.put("sat3", "C:/ArchivoSIAFA/Facturacion/SAT_3.png");
		    inlineImages.put("sat4", "C:/ArchivoSIAFA/Facturacion/SAT_4.png");	
		    

	        // adds inline image attachments
	        if (inlineImages != null && inlineImages.size() > 0) {
	            Set<String> setImageID = inlineImages.keySet();
	             
	            for (String contentId : setImageID) {
	                MimeBodyPart imagePart = new MimeBodyPart();
	                imagePart.setHeader("Content-ID", "<" + contentId + ">");
	                imagePart.setDisposition(MimeBodyPart.INLINE);
	                 
	                String imageFilePath = inlineImages.get(contentId);
	                try {
	                    imagePart.attachFile(imageFilePath);
	                } catch (IOException ex) {
	                    ex.printStackTrace();
	                }
	 
	                mp.addBodyPart(imagePart);
	            }
	        }		    
		    
		    
		    if(attachment==true){
		    	FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }

	
	
	/**
	 * 
	 * @param names
	 * @param mails
	 * @throws Exception 
	 */
	@SuppressWarnings("finally")
	public  boolean sendAvisoCliente( String name, String to, String []cc, String []bcc,  
			Object []params,boolean attachment,String fileName[],InputStream file[], 
			String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		boolean respuesta = false;
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
//		    msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    msg.setFrom(new InternetAddress( "renovacionseguros@finanmadrid.com.mx"));
		    msg.setSubject( name );
		    collectAvisoClienteFormalizacion( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	FileDataSource fds =null;		    	
//		    	if(dh!=null){
//		    		for(int i=0;i<dh.length;i++){
//		    			mbp2=new MimeBodyPart();		    			
//		    			addAttachment(mp,  dh[i],fileName[i], mbp2);		    		
//		    		}
//		    	}
//		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    		}
//		    	}
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO SEGUIMIENTO RENOVACION : ");
		    	respuesta= true;
		    }
		    finally{
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	if ( verbose )
		    	t.close();
		    }
		}
		catch (Exception e){
			respuesta = false;
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
			}
		}finally{
			return respuesta;
		}
  }
	
	
	public  void sendAvisoClienteFormalizacion( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectAvisoClienteFormalizacion( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	
	public  void sendReestructuraAnalisis( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectReestructuraAnalisis( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	
	/**
	 * 
	 * @param names
	 * @param mails
	 * @throws Exception 
	 */
	public  void sendPldOper( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, Long solicitud) throws Exception{
		String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}

			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    
			//Getting the system properties 
		    Properties props = System.getProperties();		    

		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);

		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    msg.setSubject( name );

		    collectPldOper( msg, name, params, contrato, solicitud);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    		}
		    	}
		    }		      		    		        
		    
		    // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;				
			}
		}
  }
	
	
	
	
	
	public  void sendSaldosAfavorCron( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectSaldosAfavorCron( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	
	
	

	public  void sendNotificacionAnalisis( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectNotificacionAnalisis( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	
	
	public  void sendEstatusInbound( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectInbound( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	
	
	public  void sendEstatusAprobadoCalidad( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectAprobadoCalidad( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	

	public  void sendSaldosAfavorCobra( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectSaldosAfavorCobra( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	
	
	
	
	

	public  void sendSaldosAfavorAdmin( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectSaldosAdmin( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	
	
	

	
	public  void sendSaldosAfavorObservacion( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectSaldosAdmin( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	
	
	
	public  void sendSaldosAfavorTesoreria( String name, String to, String []cc, String []bcc,  Object []params,boolean attachment,String fileName[],InputStream file[], String contrato, String fechaVencimiento, String cliente, Long dias) throws Exception{
		//String  subject = null, from = null, url = null;	
		InternetAddress addressesTo = null;
		InternetAddress []addressesCc = null;
		InternetAddress []addressesBcc = null;
		String mailer = "smtpsend";        
		//String   user = "", password = "";
		//String   user = "FACTFINANM", password = "F@c$21.F%20_m";
 		boolean debug = false;
		boolean verbose = true;
		String swAutenticar = "false";
		//boolean ssl = false;			 	
		try {
			//Transforming the String object emails towards InternetAddress object
			if(!ValidatorUtil.validateEmail(to)){
				throw new Exception();
			}
//			if ( to != null && to.length > 0 ){	
//				addressesTo = new InternetAddress[ to.length ];
//				for ( int i = 0; i < to.length ; i ++ )
//					addressesTo[ i ] = new InternetAddress( to[ i ] );
//			}
			addressesTo = new InternetAddress(to);
			if ( cc != null && cc.length > 0 ){	
				addressesCc = new InternetAddress[ cc.length ];
				for ( int i = 0; i < cc.length ; i ++ )
					addressesCc[ i ] = new InternetAddress( cc[ i ] );
			}			
			if ( bcc != null && bcc.length > 0 ){	
				addressesBcc = new InternetAddress[ bcc.length ];
				for ( int i = 0; i < bcc.length ; i ++ )
					addressesBcc[ i ] = new InternetAddress( bcc[ i ] );
			}			
		    //Getting the system properties 
		    Properties props = System.getProperties();		    
		    //Setting the smtp server ip which relies on to each target. 
			props.put("mail.smtp.host", MAIL_SMTP_HOST);
			// agregamos linea de puerto y habilitacion
			//props.put("mail.smtp.starttls.enable", "false");
			//props.put("mail.smtp.port", "587");
			props.put("mail.smtp.port", "25");
			props.put("mail.smtp.auth", swAutenticar);
			//props.put("mail.smtp.ssl.enable","true");
		    // Get a Session object
			if(swAutenticar.equals("true")){
				autho = new MyAuthenticator();
				session = Session.getInstance(props, autho);
			}
			else{
				session = Session.getInstance(props);
			}
		    		    
		    if ( debug )
		    	session.setDebug( true );
		    // construct the message
		    Message msg = new MimeMessage(session);		    
		    msg.setRecipient(Message.RecipientType.TO, addressesTo );		   
		    if (cc != null)
		    	msg.setRecipients(Message.RecipientType.CC, addressesCc );
		    if (bcc != null)
		    	msg.setRecipients(Message.RecipientType.BCC, addressesBcc);		    
		    //msg.setFrom(new InternetAddress( "FinanmadridMexico@mapfre.com.mx"));
		    msg.setFrom(new InternetAddress( "sistsiafa@finanmadrid.com.mx"));
		    //msg.setFrom(new InternetAddress( "facturaelectronica@finanmadrid.com.mx"));
		    //msg.setSubject( ASUNTO );
		    msg.setSubject( name );
		    //msg.setFrom( interfasescontables )
		    collectSaldosTesoreria( msg, name, params, contrato, fechaVencimiento, cliente, dias);		    
		    MimeMultipart multipart = new MimeMultipart("related");
		    multipart.addBodyPart(mbp1);
		    BodyPart mbp2 =null;
		    Multipart mp = new MimeMultipart();
		    mp.addBodyPart(mbp1);
		    if(attachment==true){
		    	//FileDataSource fds =null;		    	
		    	if(file!=null){
		    		for(int i=0;i<file.length;i++){
		    			mbp2=new MimeBodyPart();		    			
		    			addAttachment(mp,  file[i],fileName[i], mbp2);		    		
		    		}
		    	}
		    	else{
		    		for(int i=0;i<fileName.length;i++){
		    			mbp2=new MimeBodyPart();
		    			addAttachment(mp,  fileName[i],  mbp2);
		    			/*mbp2=new MimeBodyPart();
		    			fds = new FileDataSource(fileName[i]);
		    			mbp2.setDataHandler(new DataHandler(fds));
		    			mbp2.setFileName(fds.getName());*/
		    		}
		    	}
		    	// mp.addBodyPart(mbp2);
		    }		      		    		        
		      // add the Multipart to the message
		    msg.setContent(mp);		   
		    msg.setHeader("X-Mailer", mailer);		    
		    msg.setSentDate(new Date());
		    
		    //validaing the protocol
		    //SMTPTransport t = (SMTPTransport)session.getTransport(ssl ? "smtps" : "smtp");
		    //SMTPTransport t = (SMTPTransport)session.getTransport("smtp");
		    Transport t = (Transport)session.getTransport("smtp");
		    
		    try{
		    	if (swAutenticar.equals("true"))
		    		t.connect(MAIL_SMTP_HOST, user, password);
		    	else
		    		t.connect();
		    	//msg.saveChanges(); //MACA 22/11/2013
		    	t.sendMessage(msg, msg.getAllRecipients());
		    	log.info("CORREO ENVIADO CON CONTRATO: "+contrato);
		    	//t.send(msg);
		    	//t.close();
		    }
		    finally{
		    	if ( verbose )
		    //		 log.info("Response: " +	t.getLastServerResponse());
		    	t.close();
		    }
		}
		catch (Exception e){
			e.printStackTrace();
			if (e instanceof SendFailedException){
				MessagingException sfe = (MessagingException)e;
				if (sfe instanceof SMTPSendFailedException){
					//SMTPSendFailedException ssfe =  (SMTPSendFailedException)sfe;
					if (verbose){
			/*			log.warn(ssfe.toString());
						log.warn("  Command: " + ssfe.getCommand());
						log.warn("  RetCode: " + ssfe.getReturnCode());
						log.warn("  Response: " + ssfe.getMessage());*/
						String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
						throw new ValidationException("msg.error.arg",error);
					}
				//	log.warn("SMTP SEND FAILED:");
					
				}
				else{
					if (verbose){
						//String [] error={"EL envio de mail fallo el servidor smtp puede a ver cambiado de ip"};
					//	throw new ValidationException("msg.error.arg",error);
					}
				}
				Exception ne;
				while ((ne = sfe.getNextException()) != null &&	ne instanceof MessagingException){
					sfe = (MessagingException)ne;
					if (sfe instanceof SMTPAddressFailedException){
						//SMTPAddressFailedException ssfe = (SMTPAddressFailedException)sfe;
					//	log.warn("ADDRESS FAILED:");
						if (verbose){
							log.warn(" Existen correos que no estan bien estructurados");
				/*			log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());		*/					
						
						
						}
					}
					else if (sfe instanceof SMTPAddressSucceededException){
						//log.warn("ADDRESS SUCCEEDED:");
						//SMTPAddressSucceededException ssfe =(SMTPAddressSucceededException)sfe;
						if (verbose){
						/*	log.warn(ssfe.toString());
							log.warn("  Address: " + ssfe.getAddress());
							log.warn("  Command: " + ssfe.getCommand());
							log.warn("  RetCode: " + ssfe.getReturnCode());
							log.warn("  Response: " + ssfe.getMessage());*/	
							log.warn(" Existen correos que no estan bien estructurados");
						}
					}	
				}
			}
			else{
				System.out.println("ERROR de correo electrónico: "+e);
				//log.warn("Got Exception: " + e);
				throw e;	
				
				
				
			}
		}
  }
	
	
	
	private  void addAttachment(Multipart multipart, InputStream file,String filename,BodyPart  mp){
		
		try{
			//mbp2=new MimeBodyPart();
			ByteArrayDataSource inboundDataSource = new
			ByteArrayDataSource(file, mp.getContentType());
		//	mbp2.setDataHandler(new DataHandler(inboundDataSource));
	//		mbp2.setFileName(fileName[i]);
			
			//DataSource source = new FileDataSource(filename);   
			mp.setDataHandler(new DataHandler(inboundDataSource)); 
			mp.setFileName(filename);   
			multipart.addBodyPart(mp);
		}
		catch(Exception e){
				e.printStackTrace();
				
		}		
	}

	private  void addAttachment(Multipart multipart, String filename,BodyPart  mp){
		
		try{
			mp=new MimeBodyPart();
			FileDataSource fds  = new FileDataSource(filename);
			mp.setDataHandler(new DataHandler(fds));
			mp.setFileName(fds.getName());		   
			multipart.addBodyPart(mp);
			}
		catch(Exception e){
				e.printStackTrace();
		}		
	}
	
	static class MyAuthenticator extends Authenticator 
	{
	   	PasswordAuthentication pwdAuth = new PasswordAuthentication(user, password);
	    protected PasswordAuthentication getPasswordAuthentication() 
	    {
	    	return pwdAuth;
	    }
	}
	
	public abstract void collect(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectPld(Message msg, String name, Object[]params, String tipo, String contrato, String inusualidad, String descripcion) throws MessagingException, IOException;
	public abstract void collectPldOper(Message msg, String name, Object[]params, String contrato, Long solicitud) throws MessagingException, IOException;
	public abstract void collectSaldosAfavorCron(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectSaldosAfavorCobra(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectSaldosAdmin(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectSaldosTesoreria(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectSaldosAfavorObservacion(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectInbound(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectNotificacionAnalisis(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectAprobadoCalidad(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectReestructuraAnalisis(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectReestructuraCobranza(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectReestructuraFormalizacion(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	public abstract void collectAvisoClienteFormalizacion(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException, IOException;
	
	public static String getASUNTO() {
		return ASUNTO;
	}

	public static String getDE() {
		return DE;
	}

	public static String getEXT() {
		return EXT;
	}

	public static String getHTTP_HOST() {
		return HTTP_HOST;
	}

	public static SMTPSender getInstance() {
		return instance;
	}

	/*public static Logger getLog() {
		return log;
	}*/

	public static String getMAIL_SMTP_HOST() {
		return MAIL_SMTP_HOST;
	}

	public static void setASUNTO(String asunto) {
		ASUNTO = asunto;
	}
	
}
