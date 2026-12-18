package finanmadrid.persistencia.pojo;

import java.util.Date;


/**
 * FmatfTSbSolicitante entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatfTSbSolicitante  implements java.io.Serializable {


    // Fields    

     private Long idSbSolicitante;
     private CatRoles catRoles;
     private FmatfTSbSolicitud fmatfTSbSolicitud;
     private String cveProducto;
     private Byte pesoDictamen;
     private String dictamenBuro;
     private Date fechaEvaluacion;
     private Long idPersona;


    // Constructors

    /** default constructor */
    public FmatfTSbSolicitante() {
    }

    
    /** full constructor */
    public FmatfTSbSolicitante(Long idSbSolicitante, CatRoles catRoles, FmatfTSbSolicitud fmatfTSbSolicitud, String cveProducto, Byte pesoDictamen, String dictamenBuro, Date fechaEvaluacion, Long idPersona) {
        this.idSbSolicitante = idSbSolicitante;
        this.catRoles = catRoles;
        this.fmatfTSbSolicitud = fmatfTSbSolicitud;
        this.cveProducto = cveProducto;
        this.pesoDictamen = pesoDictamen;
        this.dictamenBuro = dictamenBuro;
        this.fechaEvaluacion = fechaEvaluacion;
        this.idPersona = idPersona;
    }

   
    // Property accessors

    public Long getIdSbSolicitante() {
        return this.idSbSolicitante;
    }
    
    public void setIdSbSolicitante(Long idSbSolicitante) {
        this.idSbSolicitante = idSbSolicitante;
    }

    public CatRoles getCatRoles() {
        return this.catRoles;
    }
    
    public void setCatRoles(CatRoles catRoles) {
        this.catRoles = catRoles;
    }

    public FmatfTSbSolicitud getFmatfTSbSolicitud() {
        return this.fmatfTSbSolicitud;
    }
    
    public void setFmatfTSbSolicitud(FmatfTSbSolicitud fmatfTSbSolicitud) {
        this.fmatfTSbSolicitud = fmatfTSbSolicitud;
    }

    public String getCveProducto() {
        return this.cveProducto;
    }
    
    public void setCveProducto(String cveProducto) {
        this.cveProducto = cveProducto;
    }

    public Byte getPesoDictamen() {
        return this.pesoDictamen;
    }
    
    public void setPesoDictamen(Byte pesoDictamen) {
        this.pesoDictamen = pesoDictamen;
    }

    public String getDictamenBuro() {
        return this.dictamenBuro;
    }
    
    public void setDictamenBuro(String dictamenBuro) {
        this.dictamenBuro = dictamenBuro;
    }

    public Date getFechaEvaluacion() {
        return this.fechaEvaluacion;
    }
    
    public void setFechaEvaluacion(Date fechaEvaluacion) {
        this.fechaEvaluacion = fechaEvaluacion;
    }

    public Long getIdPersona() {
        return this.idPersona;
    }
    
    public void setIdPersona(Long idPersona) {
        this.idPersona = idPersona;
    }
   








}