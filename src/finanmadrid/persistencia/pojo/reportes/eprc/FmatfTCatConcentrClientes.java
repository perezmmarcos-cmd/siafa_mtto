package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.HashSet;
import java.util.Set;


/**
 * FmatfTCatConcentrClientes entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatConcentrClientes  implements java.io.Serializable {
	
	private static final long serialVersionUID = 1871289444544834473L;

	private Long clave;
     private String valor;
     private String descripcion;
     private Integer claveBajaware;
     private Integer valorEprcComercial;
     private Set<FmatfTInfCualitativa> fmatfTInfCualitativas = new HashSet<FmatfTInfCualitativa>(0);


    // Constructors

    /** default constructor */
    public FmatfTCatConcentrClientes() {
    }

	/** minimal constructor */
    public FmatfTCatConcentrClientes(Long clave) {
        this.clave = clave;
    }
    
    public FmatfTCatConcentrClientes(Long clave, String valor, String descripcion) {
        this.clave = clave;
        this.valor = valor;
        this.descripcion = descripcion;
    }
    
    /** full constructor */
    public FmatfTCatConcentrClientes(Long clave, String valor, String descripcion, Integer claveBajaware, Set<FmatfTInfCualitativa> fmatfTInfCualitativas) {
        this.clave = clave;
        this.valor = valor;
        this.descripcion = descripcion;
        this.claveBajaware = claveBajaware;
        this.fmatfTInfCualitativas = fmatfTInfCualitativas;
    }

   
    // Property accessors

    public Long getClave() {
        return this.clave;
    }
    
    public void setClave(Long clave) {
        this.clave = clave;
    }

    public String getValor() {
        return this.valor;
    }
    
    public void setValor(String valor) {
        this.valor = valor;
    }

    public String getDescripcion() {
        return this.descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getClaveBajaware() {
        return this.claveBajaware;
    }
    
    public void setClaveBajaware(Integer claveBajaware) {
        this.claveBajaware = claveBajaware;
    }

    public Integer getValorEprcComercial() {
		return valorEprcComercial;
	}

	public void setValorEprcComercial(Integer valorEprcComercial) {
		this.valorEprcComercial = valorEprcComercial;
	}

	public Set<FmatfTInfCualitativa> getFmatfTInfCualitativas() {
        return this.fmatfTInfCualitativas;
    }
    
    public void setFmatfTInfCualitativas(Set<FmatfTInfCualitativa> fmatfTInfCualitativas) {
        this.fmatfTInfCualitativas = fmatfTInfCualitativas;
    }
   








}