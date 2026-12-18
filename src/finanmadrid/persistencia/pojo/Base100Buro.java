package finanmadrid.persistencia.pojo;



/**
 * Base100buro entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class Base100Buro  implements java.io.Serializable {


    // Fields    

     private Base100BuroId id;
     private CatRoles catRoles;
     private ProspectoOperaciones prospectoOperaciones;
     private Fisicas fisicas;
     private Double ptosCredito;
     private Boolean pesoDictamen;
     private Double porcPtosCdto;
     private Double dictaPorPuntos;
     private String dictaCredito;


    // Constructors

    /** default constructor */
    public Base100Buro() {
    }

	/** minimal constructor */
    public Base100Buro(Base100BuroId id, CatRoles catRoles, ProspectoOperaciones prospectoOperaciones, Fisicas fisicas) {
        this.id = id;
        this.catRoles = catRoles;
        this.prospectoOperaciones = prospectoOperaciones;
        this.fisicas = fisicas;
    }
    
    /** full constructor */
    public Base100Buro(Base100BuroId id, CatRoles catRoles, ProspectoOperaciones prospectoOperaciones, Fisicas fisicas, Double ptosCredito, Boolean pesoDictamen, Double porcPtosCdto, Double dictaPorPuntos, String dictaCredito) {
        this.id = id;
        this.catRoles = catRoles;
        this.prospectoOperaciones = prospectoOperaciones;
        this.fisicas = fisicas;
        this.ptosCredito = ptosCredito;
        this.pesoDictamen = pesoDictamen;
        this.porcPtosCdto = porcPtosCdto;
        this.dictaPorPuntos = dictaPorPuntos;
        this.dictaCredito = dictaCredito;
    }

   
    // Property accessors

    public Base100BuroId getId() {
        return this.id;
    }
    
    public void setId(Base100BuroId id) {
        this.id = id;
    }

    public CatRoles getCatRoles() {
        return this.catRoles;
    }
    
    public void setCatRoles(CatRoles catRoles) {
        this.catRoles = catRoles;
    }

    public ProspectoOperaciones getProspectoOperaciones() {
        return this.prospectoOperaciones;
    }
    
    public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
        this.prospectoOperaciones = prospectoOperaciones;
    }

    public Fisicas getFisicas() {
        return this.fisicas;
    }
    
    public void setFisicas(Fisicas fisicas) {
        this.fisicas = fisicas;
    }

    public Double getPtosCredito() {
        return this.ptosCredito;
    }
    
    public void setPtosCredito(Double ptosCredito) {
        this.ptosCredito = ptosCredito;
    }

    public Boolean getPesoDictamen() {
        return this.pesoDictamen;
    }
    
    public void setPesoDictamen(Boolean pesoDictamen) {
        this.pesoDictamen = pesoDictamen;
    }

    public Double getPorcPtosCdto() {
        return this.porcPtosCdto;
    }
    
    public void setPorcPtosCdto(Double porcPtosCdto) {
        this.porcPtosCdto = porcPtosCdto;
    }

    public Double getDictaPorPuntos() {
        return this.dictaPorPuntos;
    }
    
    public void setDictaPorPuntos(Double dictaPorPuntos) {
        this.dictaPorPuntos = dictaPorPuntos;
    }

    public String getDictaCredito() {
        return this.dictaCredito;
    }
    
    public void setDictaCredito(String dictaCredito) {
        this.dictaCredito = dictaCredito;
    }
   








}