package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.Date;

import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatUsuarios;


/**
 * FmatfTEdosFinancieros entity. @author MyEclipse Persistence Tools
 */

public class FmatfTEdosFinancieros  implements java.io.Serializable {

	private static final long serialVersionUID = 2527582726009872308L;
	
	private FmatfTEdosFinancierosId id;
     private CatPersonas catPersonas;
     private CatPeriodosContables catPeriodosContables;
     private EeffAuditados eeffAuditados;
     private CatUsuarios catUsuarios;
     private Date fechaCreacion;
     
     private Date fechaEdoFinan;
     private Double ventasAnuales;
     private Double utilidadOperativa;
     private Double gastosFinancieros;
     private Double utiilidadNeta;
     private Double activoTotal;
     private Double activoCirculante;
     private Double pasivoTotal;
     private Double pasivoCirculante;
     private Double capitalContable;
     
 	private Long 	scian;
	private Double 	ctasDocsPorCobrar;
	private Double 	efectivo;
	private Double 	gastosPorIntereses;
	private Double 	inversionesCorto;
	private Double 	propiedadPlantaEquipo;
	private Double 	proveedores;
	private Double 	prestamoCorto;
	private Double 	costoVentas;
	private Double 	utilidadBruta;	


    // Constructors

    /** default constructor */
    public FmatfTEdosFinancieros() {
    }

	/** minimal constructor */
    public FmatfTEdosFinancieros(FmatfTEdosFinancierosId id, CatPersonas catPersonas, CatPeriodosContables catPeriodosContables) {
        this.id = id;
        this.catPersonas = catPersonas;
        this.catPeriodosContables = catPeriodosContables;
    }
    
    /** full constructor */
  
    public FmatfTEdosFinancieros(FmatfTEdosFinancierosId id, CatPersonas catPersonas, CatPeriodosContables catPeriodosContables, EeffAuditados eeffAuditados, CatUsuarios catUsuarios,
			Date fechaCreacion, Date fechaEdoFinan, Double ventasAnuales, Double utilidadOperativa, Double gastosFinancieros, Double utiilidadNeta, Double activoTotal, Double activoCirculante,
			Double pasivoTotal, Double pasivoCirculante, Double capitalContable,
			Long scian, Double ctasDocsPorCobrar,
			Double efectivo, Double gastosPorIntereses,
			Double inversionesCorto, Double propiedadPlantaEquipo,
			Double proveedores, Double prestamoCorto,
			Double costoVentas, Double utilidadBruta) {
		super();
		this.id = id;
		this.catPersonas = catPersonas;
		this.catPeriodosContables = catPeriodosContables;
		this.eeffAuditados = eeffAuditados;
		this.catUsuarios = catUsuarios;
		this.fechaCreacion = fechaCreacion;
		this.fechaEdoFinan = fechaEdoFinan;
		this.ventasAnuales = ventasAnuales;
		this.utilidadOperativa = utilidadOperativa;
		this.gastosFinancieros = gastosFinancieros;
		this.utiilidadNeta = utiilidadNeta;
		this.activoTotal = activoTotal;
		this.activoCirculante = activoCirculante;
		this.pasivoTotal = pasivoTotal;
		this.pasivoCirculante = pasivoCirculante;
		this.capitalContable = capitalContable;
		
		this.scian = scian;
		this.ctasDocsPorCobrar = ctasDocsPorCobrar;
		this.efectivo = efectivo;
		this.gastosPorIntereses = gastosPorIntereses;
		this.inversionesCorto = inversionesCorto;
		this.propiedadPlantaEquipo = propiedadPlantaEquipo;
		this.proveedores = proveedores;
		this.prestamoCorto = prestamoCorto;
		this.costoVentas = costoVentas;
		this.utilidadBruta = utilidadBruta;
	}
    
    // Property accessors

    public FmatfTEdosFinancierosId getId() {
        return this.id;
    }
    
	public void setId(FmatfTEdosFinancierosId id) {
        this.id = id;
    }

    public CatPersonas getCatPersonas() {
        return this.catPersonas;
    }
    
    public void setCatPersonas(CatPersonas catPersonas) {
        this.catPersonas = catPersonas;
    }

    public CatPeriodosContables getCatPeriodosContables() {
        return this.catPeriodosContables;
    }
    
    public void setCatPeriodosContables(CatPeriodosContables catPeriodosContables) {
        this.catPeriodosContables = catPeriodosContables;
    }

    public EeffAuditados getEeffAuditados() {
        return this.eeffAuditados;
    }
    
    public void setEeffAuditados(EeffAuditados eeffAuditados) {
        this.eeffAuditados = eeffAuditados;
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

	public Date getFechaEdoFinan() {
        return this.fechaEdoFinan;
    }
    
    public void setFechaEdoFinan(Date fechaEdoFinan) {
        this.fechaEdoFinan = fechaEdoFinan;
    }

    public Double getVentasAnuales() {
        return this.ventasAnuales;
    }
    
    public void setVentasAnuales(Double ventasAnuales) {
        this.ventasAnuales = ventasAnuales;
    }

    public Double getUtilidadOperativa() {
        return this.utilidadOperativa;
    }
    
    public void setUtilidadOperativa(Double utilidadOperativa) {
        this.utilidadOperativa = utilidadOperativa;
    }

    public Double getGastosFinancieros() {
        return this.gastosFinancieros;
    }
    
    public void setGastosFinancieros(Double gastosFinancieros) {
        this.gastosFinancieros = gastosFinancieros;
    }

    public Double getUtiilidadNeta() {
        return this.utiilidadNeta;
    }
    
    public void setUtiilidadNeta(Double utiilidadNeta) {
        this.utiilidadNeta = utiilidadNeta;
    }

    public Double getActivoTotal() {
        return this.activoTotal;
    }
    
    public void setActivoTotal(Double activoTotal) {
        this.activoTotal = activoTotal;
    }

    public Double getActivoCirculante() {
        return this.activoCirculante;
    }
    
    public void setActivoCirculante(Double activoCirculante) {
        this.activoCirculante = activoCirculante;
    }

    public Double getPasivoTotal() {
        return this.pasivoTotal;
    }
    
    public void setPasivoTotal(Double pasivoTotal) {
        this.pasivoTotal = pasivoTotal;
    }

    public Double getPasivoCirculante() {
        return this.pasivoCirculante;
    }
    
    public void setPasivoCirculante(Double pasivoCirculante) {
        this.pasivoCirculante = pasivoCirculante;
    }

    public Double getCapitalContable() {
        return this.capitalContable;
    }
    
    public void setCapitalContable(Double capitalContable) {
        this.capitalContable = capitalContable;
    }

	public Long getScian() {
		return scian;
	}

	public void setScian(Long scian) {
		this.scian = scian;
	}

	public Double getCtasDocsPorCobrar() {
		return ctasDocsPorCobrar;
	}

	public void setCtasDocsPorCobrar(Double ctasDocsPorCobrar) {
		this.ctasDocsPorCobrar = ctasDocsPorCobrar;
	}

	public Double getEfectivo() {
		return efectivo;
	}

	public void setEfectivo(Double efectivo) {
		this.efectivo = efectivo;
	}

	public Double getGastosPorIntereses() {
		return gastosPorIntereses;
	}

	public void setGastosPorIntereses(Double gastosPorIntereses) {
		this.gastosPorIntereses = gastosPorIntereses;
	}

	public Double getInversionesCorto() {
		return inversionesCorto;
	}

	public void setInversionesCorto(Double inversionesCorto) {
		this.inversionesCorto = inversionesCorto;
	}

	public Double getPropiedadPlantaEquipo() {
		return propiedadPlantaEquipo;
	}

	public void setPropiedadPlantaEquipo(Double propiedadPlantaEquipo) {
		this.propiedadPlantaEquipo = propiedadPlantaEquipo;
	}

	public Double getProveedores() {
		return proveedores;
	}

	public void setProveedores(Double proveedores) {
		this.proveedores = proveedores;
	}

	public Double getPrestamoCorto() {
		return prestamoCorto;
	}

	public void setPrestamoCorto(Double prestamoCorto) {
		this.prestamoCorto = prestamoCorto;
	}

	public Double getCostoVentas() {
		return costoVentas;
	}

	public void setCostoVentas(Double costoVentas) {
		this.costoVentas = costoVentas;
	}

	public Double getUtilidadBruta() {
		return utilidadBruta;
	}

	public void setUtilidadBruta(Double utilidadBruta) {
		this.utilidadBruta = utilidadBruta;
	}
   








}