package finanmadrid.persistencia.pojo.reportes.eprc;

import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;



/**
 * FmatfTEprcTabulador entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTEprcTabulador  implements java.io.Serializable {


    // Fields    

     private Integer idTabulador;
     private FmatfTEprcTipoTabulacion fmatfTEprcTipoTabulacion;
     private FmatfTCatTiposCartera fmatfTCatTiposCartera;
     private Double minimo;
     private Double maximo;
     private Integer valor;
     private Integer atrasos;


    // Constructors

    /** default constructor */
    public FmatfTEprcTabulador() {
    }

	/** minimal constructor */
    public FmatfTEprcTabulador(Integer idTabulador) {
        this.idTabulador = idTabulador;
    }
    
    /** full constructor */
    public FmatfTEprcTabulador(Integer idTabulador, FmatfTEprcTipoTabulacion fmatfTEprcTipoTabulacion, FmatfTCatTiposCartera fmatfTCatTiposCartera, Double minimo, Double maximo, Integer valor, Integer atrasos) {
        this.idTabulador = idTabulador;
        this.fmatfTEprcTipoTabulacion = fmatfTEprcTipoTabulacion;
        this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
        this.minimo = minimo;
        this.maximo = maximo;
        this.valor = valor;
        this.atrasos = atrasos;
    }

   
    // Property accessors

    public Integer getIdTabulador() {
        return this.idTabulador;
    }
    
    public void setIdTabulador(Integer idTabulador) {
        this.idTabulador = idTabulador;
    }

    public FmatfTEprcTipoTabulacion getFmatfTEprcTipoTabulacion() {
        return this.fmatfTEprcTipoTabulacion;
    }
    
    public void setFmatfTEprcTipoTabulacion(FmatfTEprcTipoTabulacion fmatfTEprcTipoTabulacion) {
        this.fmatfTEprcTipoTabulacion = fmatfTEprcTipoTabulacion;
    }

    public FmatfTCatTiposCartera getFmatfTCatTiposCartera() {
        return this.fmatfTCatTiposCartera;
    }
    
    public void setFmatfTCatTiposCartera(FmatfTCatTiposCartera fmatfTCatTiposCartera) {
        this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
    }

    public Double getMinimo() {
        return this.minimo;
    }
    
    public void setMinimo(Double minimo) {
        this.minimo = minimo;
    }

    public Double getMaximo() {
        return this.maximo;
    }
    
    public void setMaximo(Double maximo) {
        this.maximo = maximo;
    }

    public Integer getValor() {
        return this.valor;
    }
    
    public void setValor(Integer valor) {
        this.valor = valor;
    }

    public Integer getAtrasos() {
        return this.atrasos;
    }
    
    public void setAtrasos(Integer atrasos) {
        this.atrasos = atrasos;
    }
   








}