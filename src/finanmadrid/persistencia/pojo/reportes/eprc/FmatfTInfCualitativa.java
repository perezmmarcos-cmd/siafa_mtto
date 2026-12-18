package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.Date;

import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatUsuarios;



/**
 * FmatfTInfCualitativa entity. @author MyEclipse Persistence Tools
 */

public class FmatfTInfCualitativa  implements java.io.Serializable {


    // Fields    

	private static final long serialVersionUID = 6204525501899641769L;
	
	private FmatfTInfCualitativaId id;
     private FmatfTCatConcentrClientes fmatfTCatConcentrClientes;
     private CatPersonas catPersonas;
     private FmatfTCatConcentrProveedor fmatfTCatConcentrProveedor;
     private FmatfTCatAgenciasCalific fmatfTCatAgenciasCalific;
     private FmatfTCatCompAccionaria fmatfTCatCompAccionaria;
     private FmatfTCatIndepConsejoAdmn fmatfTCatIndepConsejoAdmn;
     private FmatfTCatEstrucOrg fmatfTCatEstrucOrg;
     private FmatfTCatCaractCompetencia fmatfTCatCaractCompetencia;
     private FmatfTCatFinancierosAuditados fmatfTCatFinancierosAuditados;
     private Integer estabEconomica;

     private CatUsuarios catUsuarios;
     private Date fechaCreacion;
     
    // Constructors

    /** default constructor */
    public FmatfTInfCualitativa() {
    }

	/** minimal constructor */
    public FmatfTInfCualitativa(FmatfTInfCualitativaId id, CatPersonas catPersonas) {
        this.id = id;
        this.catPersonas = catPersonas;
    }
    
    /** full constructor */

    public FmatfTInfCualitativa(FmatfTInfCualitativaId id, FmatfTCatConcentrClientes fmatfTCatConcentrClientes, CatPersonas catPersonas, FmatfTCatConcentrProveedor fmatfTCatConcentrProveedor,
			FmatfTCatAgenciasCalific fmatfTCatAgenciasCalific, FmatfTCatCompAccionaria fmatfTCatCompAccionaria, FmatfTCatIndepConsejoAdmn fmatfTCatIndepConsejoAdmn,
			FmatfTCatEstrucOrg fmatfTCatEstrucOrg, FmatfTCatCaractCompetencia fmatfTCatCaractCompetencia, Integer estabEconomica, CatUsuarios catUsuarios, Date fechaCreacion, FmatfTCatFinancierosAuditados fmatfTCatFinancierosAuditados) {
		super();
		this.id = id;
		this.fmatfTCatConcentrClientes = fmatfTCatConcentrClientes;
		this.catPersonas = catPersonas;
		this.fmatfTCatConcentrProveedor = fmatfTCatConcentrProveedor;
		this.fmatfTCatAgenciasCalific = fmatfTCatAgenciasCalific;
		this.fmatfTCatCompAccionaria = fmatfTCatCompAccionaria;
		this.fmatfTCatIndepConsejoAdmn = fmatfTCatIndepConsejoAdmn;
		this.fmatfTCatEstrucOrg = fmatfTCatEstrucOrg;
		this.fmatfTCatCaractCompetencia = fmatfTCatCaractCompetencia;
		this.estabEconomica = estabEconomica;
		this.catUsuarios = catUsuarios;
		this.fechaCreacion = fechaCreacion;
		this.fmatfTCatFinancierosAuditados = fmatfTCatFinancierosAuditados;;
	}
    
    // Property accessors

    public FmatfTInfCualitativaId getId() {
        return this.id;
    }
    
	public void setId(FmatfTInfCualitativaId id) {
        this.id = id;
    }

    public FmatfTCatConcentrClientes getFmatfTCatConcentrClientes() {
        return this.fmatfTCatConcentrClientes;
    }
    
    public void setFmatfTCatConcentrClientes(FmatfTCatConcentrClientes fmatfTCatConcentrClientes) {
        this.fmatfTCatConcentrClientes = fmatfTCatConcentrClientes;
    }

    public CatPersonas getCatPersonas() {
        return this.catPersonas;
    }
    
    public void setCatPersonas(CatPersonas catPersonas) {
        this.catPersonas = catPersonas;
    }

    public FmatfTCatConcentrProveedor getFmatfTCatConcentrProveedor() {
        return this.fmatfTCatConcentrProveedor;
    }
    
    public void setFmatfTCatConcentrProveedor(FmatfTCatConcentrProveedor fmatfTCatConcentrProveedor) {
        this.fmatfTCatConcentrProveedor = fmatfTCatConcentrProveedor;
    }

    public FmatfTCatAgenciasCalific getFmatfTCatAgenciasCalific() {
        return this.fmatfTCatAgenciasCalific;
    }
    
    public void setFmatfTCatAgenciasCalific(FmatfTCatAgenciasCalific fmatfTCatAgenciasCalific) {
        this.fmatfTCatAgenciasCalific = fmatfTCatAgenciasCalific;
    }

    public FmatfTCatCompAccionaria getFmatfTCatCompAccionaria() {
        return this.fmatfTCatCompAccionaria;
    }
    
    public void setFmatfTCatCompAccionaria(FmatfTCatCompAccionaria fmatfTCatCompAccionaria) {
        this.fmatfTCatCompAccionaria = fmatfTCatCompAccionaria;
    }

    public FmatfTCatIndepConsejoAdmn getFmatfTCatIndepConsejoAdmn() {
        return this.fmatfTCatIndepConsejoAdmn;
    }
    
    public void setFmatfTCatIndepConsejoAdmn(FmatfTCatIndepConsejoAdmn fmatfTCatIndepConsejoAdmn) {
        this.fmatfTCatIndepConsejoAdmn = fmatfTCatIndepConsejoAdmn;
    }

    public FmatfTCatEstrucOrg getFmatfTCatEstrucOrg() {
        return this.fmatfTCatEstrucOrg;
    }
    
    public void setFmatfTCatEstrucOrg(FmatfTCatEstrucOrg fmatfTCatEstrucOrg) {
        this.fmatfTCatEstrucOrg = fmatfTCatEstrucOrg;
    }

    public FmatfTCatCaractCompetencia getFmatfTCatCaractCompetencia() {
        return this.fmatfTCatCaractCompetencia;
    }
    
    public void setFmatfTCatCaractCompetencia(FmatfTCatCaractCompetencia fmatfTCatCaractCompetencia) {
        this.fmatfTCatCaractCompetencia = fmatfTCatCaractCompetencia;
    }

	public Integer getEstabEconomica() {
		return estabEconomica;
	}

	public void setEstabEconomica(Integer estabEconomica) {
		this.estabEconomica = estabEconomica;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public FmatfTCatFinancierosAuditados getFmatfTCatFinancierosAuditados() {
		return fmatfTCatFinancierosAuditados;
	}

	public void setFmatfTCatFinancierosAuditados(
			FmatfTCatFinancierosAuditados fmatfTCatFinancierosAuditados) {
		this.fmatfTCatFinancierosAuditados = fmatfTCatFinancierosAuditados;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}