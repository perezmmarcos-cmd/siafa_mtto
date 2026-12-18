package finanmadrid.persistencia.pojo;



/**
 * FmatfTPpa entity. @author MyEclipse Persistence Tools
 */

public class FmatfTPpa  implements java.io.Serializable {

	private static final long serialVersionUID = -498442391101793001L;
	
	private Long idOper;
    private Operaciones operaciones;
    private String numeroContrato;
    private Double ppa;


    // Constructors

    /** default constructor */
    public FmatfTPpa() {
    }

	/** minimal constructor */
    public FmatfTPpa(Long idOper, Operaciones operaciones) {
        this.idOper = idOper;
        this.operaciones = operaciones;
    }
    
    /** full constructor */
    public FmatfTPpa(Long idOper, Operaciones operaciones, String numeroContrato, Double ppa) {
        this.idOper = idOper;
        this.operaciones = operaciones;
        this.numeroContrato = numeroContrato;
        this.ppa = ppa;
    }

   
    // Property accessors

    public Long getIdOper() {
        return this.idOper;
    }
    
    public void setIdOper(Long idOper) {
        this.idOper = idOper;
    }

    public Operaciones getOperaciones() {
        return this.operaciones;
    }
    
    public void setOperaciones(Operaciones operaciones) {
        this.operaciones = operaciones;
    }

    public String getNumeroContrato() {
        return this.numeroContrato;
    }
    
    public void setNumeroContrato(String numeroContrato) {
        this.numeroContrato = numeroContrato;
    }

    public Double getPpa() {
        return this.ppa;
    }
    
    public void setPpa(Double ppa) {
        this.ppa = ppa;
    }
   








}