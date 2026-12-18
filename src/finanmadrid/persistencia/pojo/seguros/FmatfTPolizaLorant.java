package finanmadrid.persistencia.pojo.seguros;

import java.math.BigDecimal;


/**
 * FmatfTPolizaLorant entity. @author MyEclipse Persistence Tools
 */

public class FmatfTPolizaLorant extends FmatfTPolizaSeguros implements java.io.Serializable {


	private static final long serialVersionUID = 1676348714710714926L;

//     private Long idPolizaSeguros;
//     private FmatfTPolizaSeguros fmatfTPolizaSeguros;
     private String urlEmision;
     private BigDecimal folioCancelacionPoliza;


    // Constructors

    /** default constructor */
    public FmatfTPolizaLorant() {
    }

	/** minimal constructor */
//    public FmatfTPolizaLorant(FmatfTPolizaSeguros fmatfTPolizaSeguros) {
//        this.fmatfTPolizaSeguros = fmatfTPolizaSeguros;
//    }
    
    /** full constructor */
//    public FmatfTPolizaLorant(FmatfTPolizaSeguros fmatfTPolizaSeguros, String urlEmision, BigDecimal folioCancelacionPoliza) {
//        this.fmatfTPolizaSeguros = fmatfTPolizaSeguros;
//        this.urlEmision = urlEmision;
//        this.folioCancelacionPoliza = folioCancelacionPoliza;
//    }
    
    public FmatfTPolizaLorant(String urlEmision, BigDecimal folioCancelacionPoliza) {
        this.urlEmision = urlEmision;
        this.folioCancelacionPoliza = folioCancelacionPoliza;
    }

   
    // Property accessors
//
//    public Long getIdPolizaSeguros() {
//        return this.idPolizaSeguros;
//    }
//    
//    public void setIdPolizaSeguros(Long idPolizaSeguros) {
//        this.idPolizaSeguros = idPolizaSeguros;
//    }
//
//    public FmatfTPolizaSeguros getFmatfTPolizaSeguros() {
//        return this.fmatfTPolizaSeguros;
//    }
//    
//    public void setFmatfTPolizaSeguros(FmatfTPolizaSeguros fmatfTPolizaSeguros) {
//        this.fmatfTPolizaSeguros = fmatfTPolizaSeguros;
//    }

    public String getUrlEmision() {
        return this.urlEmision;
    }
    
    public void setUrlEmision(String urlEmision) {
        this.urlEmision = urlEmision;
    }

    public BigDecimal getFolioCancelacionPoliza() {
        return this.folioCancelacionPoliza;
    }
    
    public void setFolioCancelacionPoliza(BigDecimal folioCancelacionPoliza) {
        this.folioCancelacionPoliza = folioCancelacionPoliza;
    }
   








}