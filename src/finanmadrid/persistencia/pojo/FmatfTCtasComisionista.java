// default package
package finanmadrid.persistencia.pojo;

import java.util.Date;


/**
 * FmatFCtasComisionista entity. @author MyEclipse Persistence Tools
 */
public class FmatfTCtasComisionista implements java.io.Serializable {

	// Fields    

    private static final long serialVersionUID = 8345957047495995801L;
	private FmatfTCtasComisionistaId id;
	private Long cveTipoCuenta;
    private Date fechaAlta;
    private Long idBco;


   // Constructors

   /** default constructor */
   public FmatfTCtasComisionista() {
   }

	/** minimal constructor */
   public FmatfTCtasComisionista(FmatfTCtasComisionistaId id) {
       this.id = id;
   }
   
   /** full constructor */
   public FmatfTCtasComisionista(FmatfTCtasComisionistaId id,Long idBco, Long cveTipoCuenta, Date fechaAlta) {
       this.id = id;
       this.cveTipoCuenta = cveTipoCuenta;
       this.fechaAlta = fechaAlta;
       this.idBco = idBco;
   }

  
   // Property accessors

   public FmatfTCtasComisionistaId getId() {
       return this.id;
   }
   
   public void setId(FmatfTCtasComisionistaId id) {
       this.id = id;
   }

   public Long getCveTipoCuenta() {
       return this.cveTipoCuenta;
   }
   
   public void setCveTipoCuenta(Long cveTipoCuenta) {
       this.cveTipoCuenta = cveTipoCuenta;
   }

   public Date getFechaAlta() {
       return this.fechaAlta;
   }
   
   public void setFechaAlta(Date fechaAlta) {
       this.fechaAlta = fechaAlta;
   }
	
	public Long getIdBco() {
		return idBco;
	}
	
	public void setIdBco(Long idBco) {
		this.idBco = idBco;
	}
	  
   
}
