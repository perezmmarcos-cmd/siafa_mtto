package hildebrando.framework.util.mail;

import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

public class SMTPSession {

  private String host = "http://correo.mapfre.com.mx/Exchange";//Servidor de Correo
 // private String host = "mail.hotmail.com";//Servidor de Correo
  //smtp.mcs2.netarray.com
// private String user = ""; // Contraseña
 //private String password = ""; // Password
  private String user = "Operacion"; // Contraseña
  private String password = "opeOPE789"; // Password
  private int port = 25;

  private boolean debug = false;

  private static int DEFAULT_PORT = 25;

	public SMTPSession(){
	}

  public SMTPSession(String host) {
    this(host, DEFAULT_PORT , null, null);
  }

  public SMTPSession(String host, String user, String password) {
    this(host, DEFAULT_PORT, user, password);
  }

  public SMTPSession(String host, int port, String user, String password) {
    this.host = host;
    this.user = user;
    this.password = password;
    this.port = port;
  }

  public void setDebug(boolean value) {
    debug = value;
  }

  public void sendMail(SMTPMail mail)
    throws Exception {
    // creamos algunas de las propiedades y la sesión real en si misma
    Properties props = new Properties();
    props.put("mail.transport.protocol", "smtp");
    props.put("mail.smtp.host", host);

    Session session = Session.getDefaultInstance(props, null);
    session.setDebug(debug);

    //creamos un mensaje de JavaMail real!
    MimeMessage message = new MimeMessage(session);

    //rellenamos ese mail real con los datos de nuestra clase auxiliar
    this.prepareMessage(message, mail);

    //finalmente nos conectamos y enviamos el mail
    Transport transport = session.getTransport("smtp");
    if (user != null && password != null) {
      transport.connect(host, user, password);
    }
    else {
      transport.connect();
    }
    transport.send(message);
    transport.close();
  }

  private MimeMessage prepareMessage(MimeMessage message, SMTPMail mail)
    throws Exception {

    // ajustamos las iferentes propiedades del mensaje
    message.setFrom(mail.getFrom());
    message.setSubject(mail.getSubject());
    message.setSentDate(new java.util.Date());
    message.setContent(mail.getMessageText(), "text/html; charset=iso-8859-1");
    //message.setText(mail.getMessageText());

    //ahora las distintas direcciones
    InternetAddress[] addresses = mail.getReplyToAddresses();
    if (addresses != null) {
      message.setReplyTo(addresses);
    }
    addresses = mail.getToAddresses();
    if (addresses != null) {
      message.setRecipients(Message.RecipientType.TO, addresses);
    }
    addresses = mail.getCcAddresses();
    if (addresses != null) {
      message.setRecipients(Message.RecipientType.CC, addresses);
    }
    addresses = mail.getBccAddresses();
    if (addresses != null) {
      message.setRecipients(Message.RecipientType.BCC, addresses);
    }

    //almacenamos estos cambios en el mesnaje y listos
    message.saveChanges();
    return message;
  }

  public void sendMail(SMTPMail mail, String namePDF, int identifier)
     throws Exception {
     // creamos algunas de las propiedades y la sesión real en si misma
     Properties props = new Properties();
     props.put("mail.transport.protocol", "smtp");
     props.put("mail.smtp.host", host);

     Session session = Session.getDefaultInstance(props, null);
     session.setDebug(debug);

     //creamos un mensaje de JavaMail real!
     MimeMessage message = new MimeMessage(session);

     // ajustamos las diferentes propiedades del mensaje
     message.setFrom(mail.getFrom());
     message.setSubject(mail.getSubject());
     message.setSentDate(new java.util.Date());
     //message.setContent(mail.getMessageText(), "text/html; charset=iso-8859-1");
     //message.setText(mail.getMessageText());

     //ahora las distintas direcciones
     InternetAddress[] addresses = mail.getReplyToAddresses();
     if (addresses != null) {
       message.setReplyTo(addresses);
     }
     addresses = mail.getToAddresses();
     if (addresses != null) {
       message.setRecipients(Message.RecipientType.TO, addresses);
     }
     addresses = mail.getCcAddresses();
     if (addresses != null) {
       message.setRecipients(Message.RecipientType.CC, addresses);
     }
     addresses = mail.getBccAddresses();
     if (addresses != null) {
       message.setRecipients(Message.RecipientType.BCC, addresses);
     }

     message.saveChanges();

     //Create the multipart
     Multipart multipart = new MimeMultipart();

     //Create part one
     BodyPart messageBodyPart = new MimeBodyPart();

     // Fill the message
     messageBodyPart.setText("Here's the file");

     // Add the first part
     multipart.addBodyPart(messageBodyPart);

     // Part two is attachment
     messageBodyPart = new MimeBodyPart();
     if(identifier==1)
     {
       DataSource source = new FileDataSource("C:\\cotizaciones\\" + namePDF);
       messageBodyPart.setDataHandler(new DataHandler(source));
       messageBodyPart.setFileName("C:\\cotizaciones\\" + namePDF);
     }

     if(identifier==2)
     {
       DataSource source = new FileDataSource("C:\\cotizaplazos\\" + namePDF);
       messageBodyPart.setDataHandler(new DataHandler(source));
       messageBodyPart.setFileName("C:\\cotizaplazos\\" + namePDF);
     }

      // Add the second part
     multipart.addBodyPart(messageBodyPart);

     // Put parts in message
     message.setContent(multipart);

     //finalmente nos conectamos y enviamos el mail
     Transport transport = session.getTransport("smtp");
     if (user != null && password != null) {
       transport.connect(host, user, password);
     }
     else {
       transport.connect();
     }
     transport.send(message);
     transport.close();
   }
}

