package finanmadrid.persistencia.pojo.reportes.eprc;

import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.Operaciones;



/**
 * FmatfTEprcComercialSp entity. @author MyEclipse Persistence Tools
 */

public class FmatfTEprcCibcoComercialSp  implements java.io.Serializable {


    /**
	 * 
	 */
	 private static final long serialVersionUID = 2246591280277882813L;
	
	// Fields    

     private FmatfTEprcCibcoComercialSpId id;
     private FmatfTEprcCibcoComercial fmatfTEprcComercial;
     private CatPeriodosContables catPeriodosContables;
     private Operaciones operaciones;
     private FmatfTCoberturaGarantia fmatfTCoberturaGarantia;
     private Double sp;
     private Double spInicial;
     private Double spAjustada;
     private Double recuperacion;
     private Double cobertura;
     private Double montoCubierto;
     private Double montoExpuesto;
     private Double spCubierta;
     private Double spExpuesta;
     private Double ei;


    // Constructors

    /** default constructor */
    public FmatfTEprcCibcoComercialSp() {
    }

	/** minimal constructor */
    public FmatfTEprcCibcoComercialSp(FmatfTEprcCibcoComercialSpId id, FmatfTEprcCibcoComercial fmatfTEprcComercial, CatPeriodosContables catPeriodosContables, Operaciones operaciones) {
        this.id = id;
        this.fmatfTEprcComercial = fmatfTEprcComercial;
        this.catPeriodosContables = catPeriodosContables;
        this.operaciones = operaciones;
    }
    
    /** full constructor */
    public FmatfTEprcCibcoComercialSp(FmatfTEprcCibcoComercialSpId id, FmatfTEprcCibcoComercial fmatfTEprcComercial, CatPeriodosContables catPeriodosContables, Operaciones operaciones, FmatfTCoberturaGarantia fmatfTCoberturaGarantia, Double sp, Double spInicial, Double spAjustada, Double recuperacion, Double cobertura, Double montoCubierto, Double montoExpuesto, Double spCubierta, Double spExpuesta, Double ei) {
        this.id = id;
        this.fmatfTEprcComercial = fmatfTEprcComercial;
        this.catPeriodosContables = catPeriodosContables;
        this.operaciones = operaciones;
        this.fmatfTCoberturaGarantia = fmatfTCoberturaGarantia;
        this.sp = sp;
        this.spInicial = spInicial;
        this.spAjustada = spAjustada;
        this.recuperacion = recuperacion;
        this.cobertura = cobertura;
        this.montoCubierto = montoCubierto;
        this.montoExpuesto = montoExpuesto;
        this.spCubierta = spCubierta;
        this.spExpuesta = spExpuesta;
        this.ei = ei;
    }

   
    // Property accessors

    public FmatfTEprcCibcoComercialSpId getId() {
        return this.id;
    }
    
    public void setId(FmatfTEprcCibcoComercialSpId id) {
        this.id = id;
    }

    public FmatfTEprcCibcoComercial getFmatfTEprcComercial() {
        return this.fmatfTEprcComercial;
    }
    
    public void setFmatfTEprcComercial(FmatfTEprcCibcoComercial fmatfTEprcComercial) {
        this.fmatfTEprcComercial = fmatfTEprcComercial;
    }

    public CatPeriodosContables getCatPeriodosContables() {
        return this.catPeriodosContables;
    }
    
    public void setCatPeriodosContables(CatPeriodosContables catPeriodosContables) {
        this.catPeriodosContables = catPeriodosContables;
    }

    public Operaciones getOperaciones() {
        return this.operaciones;
    }
    
    public void setOperaciones(Operaciones operaciones) {
        this.operaciones = operaciones;
    }

    public FmatfTCoberturaGarantia getFmatfTCoberturaGarantia() {
        return this.fmatfTCoberturaGarantia;
    }
    
    public void setFmatfTCoberturaGarantia(FmatfTCoberturaGarantia fmatfTCoberturaGarantia) {
        this.fmatfTCoberturaGarantia = fmatfTCoberturaGarantia;
    }

    public Double getSp() {
        return this.sp;
    }
    
    public void setSp(Double sp) {
        this.sp = sp;
    }

    public Double getSpInicial() {
        return this.spInicial;
    }
    
    public void setSpInicial(Double spInicial) {
        this.spInicial = spInicial;
    }

    public Double getSpAjustada() {
        return this.spAjustada;
    }
    
    public void setSpAjustada(Double spAjustada) {
        this.spAjustada = spAjustada;
    }

    public Double getRecuperacion() {
        return this.recuperacion;
    }
    
    public void setRecuperacion(Double recuperacion) {
        this.recuperacion = recuperacion;
    }

    public Double getCobertura() {
        return this.cobertura;
    }
    
    public void setCobertura(Double cobertura) {
        this.cobertura = cobertura;
    }

    public Double getMontoCubierto() {
        return this.montoCubierto;
    }
    
    public void setMontoCubierto(Double montoCubierto) {
        this.montoCubierto = montoCubierto;
    }

    public Double getMontoExpuesto() {
        return this.montoExpuesto;
    }
    
    public void setMontoExpuesto(Double montoExpuesto) {
        this.montoExpuesto = montoExpuesto;
    }

    public Double getSpCubierta() {
        return this.spCubierta;
    }
    
    public void setSpCubierta(Double spCubierta) {
        this.spCubierta = spCubierta;
    }

    public Double getSpExpuesta() {
        return this.spExpuesta;
    }
    
    public void setSpExpuesta(Double spExpuesta) {
        this.spExpuesta = spExpuesta;
    }

    public Double getEi() {
        return this.ei;
    }
    
    public void setEi(Double ei) {
        this.ei = ei;
    }
   








}