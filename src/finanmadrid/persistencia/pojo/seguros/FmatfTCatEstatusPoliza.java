package finanmadrid.persistencia.pojo.seguros;

import java.util.HashSet;
import java.util.Set;


/**
 * FmatfTCatEstatusPoliza entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatEstatusPoliza  implements java.io.Serializable {

	private static final long serialVersionUID = 1840138496638591476L;
	
	private Long idEstatusPoliza;
     private String descripcion;
     private Set<FmatfTPolizaSeguros> fmatfTPolizaSeguroses = new HashSet<FmatfTPolizaSeguros>(0);


    // Constructors

    /** default constructor */
    public FmatfTCatEstatusPoliza() {
    }
    
	public FmatfTCatEstatusPoliza(Long idEstatusPoliza) {
		super();
		this.idEstatusPoliza = idEstatusPoliza;
	}


	/** minimal constructor */
    public FmatfTCatEstatusPoliza(String descripcion) {
        this.descripcion = descripcion;
    }
    
    /** full constructor */
    public FmatfTCatEstatusPoliza(String descripcion, Set<FmatfTPolizaSeguros> fmatfTPolizaSeguroses) {
        this.descripcion = descripcion;
        this.fmatfTPolizaSeguroses = fmatfTPolizaSeguroses;
    }

   
    // Property accessors

    public Long getIdEstatusPoliza() {
        return this.idEstatusPoliza;
    }
    
    public void setIdEstatusPoliza(Long idEstatusPoliza) {
        this.idEstatusPoliza = idEstatusPoliza;
    }

    public String getDescripcion() {
        return this.descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Set<FmatfTPolizaSeguros> getFmatfTPolizaSeguroses() {
        return this.fmatfTPolizaSeguroses;
    }
    
    public void setFmatfTPolizaSeguroses(Set<FmatfTPolizaSeguros> fmatfTPolizaSeguroses) {
        this.fmatfTPolizaSeguroses = fmatfTPolizaSeguroses;
    }
   








}