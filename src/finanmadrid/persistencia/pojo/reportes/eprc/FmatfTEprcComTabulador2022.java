package finanmadrid.persistencia.pojo.reportes.eprc;

import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;



/**
 * FmatfTEprcTabulador entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTEprcComTabulador2022  implements java.io.Serializable {


    // Fields    

     private Integer idTabulador;
     private Long cveSector;
     private Long cveIndicador;
     private Long cveTab;
     private String descripcion;
     private Integer valor;


    // Constructors

    /** default constructor */
    public FmatfTEprcComTabulador2022() {
    }

	/** minimal constructor */
    public FmatfTEprcComTabulador2022(Integer idTabulador) {
        this.idTabulador = idTabulador;
    }
    
    /** full constructor */
    public FmatfTEprcComTabulador2022(Integer idTabulador, Long cveSector, Long cveIndicador, Long cveTab, String descripcion, Integer valor) {
        this.idTabulador = idTabulador;
        this.cveSector = cveSector;
        this.cveIndicador = cveIndicador;
        this.cveTab = cveTab;
        this.descripcion = descripcion;
        this.valor = valor;
    }

   
    // Property accessors

    public Integer getIdTabulador() {
        return this.idTabulador;
    }
    
    public void setIdTabulador(Integer idTabulador) {
        this.idTabulador = idTabulador;
    }

	public Long getCveSector() {
		return cveSector;
	}

	public void setCveSector(Long cveSector) {
		this.cveSector = cveSector;
	}

	public Long getCveIndicador() {
		return cveIndicador;
	}

	public void setCveIndicador(Long cveIndicador) {
		this.cveIndicador = cveIndicador;
	}

	public Long getCveTab() {
		return cveTab;
	}

	public void setCveTab(Long cveTab) {
		this.cveTab = cveTab;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getValor() {
		return valor;
	}

	public void setValor(Integer valor) {
		this.valor = valor;
	}

}