package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.Operaciones;


/**
 * FmatfTEprcComercial entity. @author MyEclipse Persistence Tools
 */

public class FmatfTEprcIpanCiCom  implements java.io.Serializable {

 	 private static final long serialVersionUID = -6411453654882684495L;
 	 
 	 private FmatfTEprcIpanCiComId id;
     private FmatfTEprcIpanCiComPi fmatfTEprcComercialPi;
     private FmatfTCatClasifEntidades fmatfTCatClasifEntidades;
     private CatPeriodosContables catPeriodosContables;
     private Operaciones operaciones;
     private Short consecutivo;
     private Double numContratos;
     private Double montoReserva;
     private Double reserva;
     private Short cveAtrasos;
     private Double saldoCartera;
     private Short plazo;
     private String revocable;
     private Double udi;
     private Set<FmatfTEprcIpanCiComSp> fmatfTEprcComercialSps = new HashSet<FmatfTEprcIpanCiComSp>(0);

     private Integer recibosImpagados;

 	 private Integer etapaActual;
	 private Integer etapaAnterior;
	
	 private Date 	fechaVtoActual;
	 private Date	fechaVtoPago;
	 private Integer diasAtraso;

    // Constructors

    /** default constructor */
    public FmatfTEprcIpanCiCom() {
    }

	/** minimal constructor */
    public FmatfTEprcIpanCiCom(FmatfTEprcIpanCiComId id, CatPeriodosContables catPeriodosContables, Operaciones operaciones) {
        this.id = id;
        this.catPeriodosContables = catPeriodosContables;
        this.operaciones = operaciones;
    }
    
    /** full constructor */
    public FmatfTEprcIpanCiCom(FmatfTEprcIpanCiComId id, FmatfTEprcIpanCiComPi fmatfTEprcComercialPi, FmatfTCatClasifEntidades fmatfTCatClasifEntidades, CatPeriodosContables catPeriodosContables, Operaciones operaciones, Short consecutivo, Double numContratos, Double montoReserva, Double reserva, Short cveAtrasos, Double saldoCartera, 
    		Short plazo, String revocable, Integer etapaActual, Integer etapaAnterior, Date fechaVtoActual, Date fechaVtoPago, Integer diasAtraso, Set<FmatfTEprcIpanCiComSp> fmatfTEprcComercialSps) {
        this.id = id;
        this.fmatfTEprcComercialPi = fmatfTEprcComercialPi;
        this.fmatfTCatClasifEntidades = fmatfTCatClasifEntidades;
        this.catPeriodosContables = catPeriodosContables;
        this.operaciones = operaciones;
        this.consecutivo = consecutivo;
        this.numContratos = numContratos;
        this.montoReserva = montoReserva;
        this.reserva = reserva;
        this.cveAtrasos = cveAtrasos;
        this.saldoCartera = saldoCartera;
        this.plazo = plazo;
        this.revocable = revocable;
        this.fmatfTEprcComercialSps = fmatfTEprcComercialSps;
        this.etapaActual = etapaActual;
        this.etapaAnterior = etapaAnterior;
        this.fechaVtoActual = fechaVtoActual;
        this.fechaVtoPago = fechaVtoPago;
        this.diasAtraso = diasAtraso;
    }

    public FmatfTEprcIpanCiCom(FmatfTEprcIpanCiComId id, FmatfTEprcIpanCiComPi fmatfTEprcComercialPi, FmatfTCatClasifEntidades fmatfTCatClasifEntidades, CatPeriodosContables catPeriodosContables,
			Operaciones operaciones, Short consecutivo, Double numContratos, Double montoReserva, Double reserva, Short cveAtrasos, Double saldoCartera, Short plazo, String revocable, Double udi,
			Set<FmatfTEprcIpanCiComSp> fmatfTEprcComercialSps, Integer etapaActual, Integer etapaAnterior, Date fechaVtoActual, Date fechaVtoPago, Integer diasAtraso) {
		super();
		this.id = id;
		this.fmatfTEprcComercialPi = fmatfTEprcComercialPi;
		this.fmatfTCatClasifEntidades = fmatfTCatClasifEntidades;
		this.catPeriodosContables = catPeriodosContables;
		this.operaciones = operaciones;
		this.consecutivo = consecutivo;
		this.numContratos = numContratos;
		this.montoReserva = montoReserva;
		this.reserva = reserva;
		this.cveAtrasos = cveAtrasos;
		this.saldoCartera = saldoCartera;
		this.plazo = plazo;
		this.revocable = revocable;
		this.udi = udi;
        this.etapaActual = etapaActual;
        this.etapaAnterior = etapaAnterior;
        this.fechaVtoActual = fechaVtoActual;
        this.fechaVtoPago = fechaVtoPago;
        this.diasAtraso = diasAtraso;        
		this.fmatfTEprcComercialSps = fmatfTEprcComercialSps;
	}

	// Property accessors

   
    public FmatfTEprcIpanCiComId getId() {
		return id;
	}

	public void setId(FmatfTEprcIpanCiComId id) {
		this.id = id;
	}

    public FmatfTEprcIpanCiComPi getFmatfTEprcComercialPi() {
		return fmatfTEprcComercialPi;
	}

	public void setFmatfTEprcComercialPi(FmatfTEprcIpanCiComPi fmatfTEprcComercialPi) {
		this.fmatfTEprcComercialPi = fmatfTEprcComercialPi;
	}

	public FmatfTCatClasifEntidades getFmatfTCatClasifEntidades() {
        return this.fmatfTCatClasifEntidades;
    }
    
    public void setFmatfTCatClasifEntidades(FmatfTCatClasifEntidades fmatfTCatClasifEntidades) {
        this.fmatfTCatClasifEntidades = fmatfTCatClasifEntidades;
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

    public Short getConsecutivo() {
        return this.consecutivo;
    }
    
    public void setConsecutivo(Short consecutivo) {
        this.consecutivo = consecutivo;
    }

    public Double getNumContratos() {
        return this.numContratos;
    }
    
    public void setNumContratos(Double numContratos) {
        this.numContratos = numContratos;
    }

    public Double getMontoReserva() {
        return this.montoReserva;
    }
    
    public void setMontoReserva(Double montoReserva) {
        this.montoReserva = montoReserva;
    }

    public Double getReserva() {
        return this.reserva;
    }
    
    public void setReserva(Double reserva) {
        this.reserva = reserva;
    }

    public Short getCveAtrasos() {
        return this.cveAtrasos;
    }
    
    public void setCveAtrasos(Short cveAtrasos) {
        this.cveAtrasos = cveAtrasos;
    }

    public Double getSaldoCartera() {
        return this.saldoCartera;
    }
    
    public void setSaldoCartera(Double saldoCartera) {
        this.saldoCartera = saldoCartera;
    }

    public Short getPlazo() {
        return this.plazo;
    }
    
    public void setPlazo(Short plazo) {
        this.plazo = plazo;
    }

    public String getRevocable() {
        return this.revocable;
    }
    
    public void setRevocable(String revocable) {
        this.revocable = revocable;
    }

	public Integer getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(Integer recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}
	
	public Integer getEtapaActual() {
		return etapaActual;
	}

	public void setEtapaActual(Integer etapaActual) {
		this.etapaActual = etapaActual;
	}

	public Integer getEtapaAnterior() {
		return etapaAnterior;
	}

	public void setEtapaAnterior(Integer etapaAnterior) {
		this.etapaAnterior = etapaAnterior;
	}

	public Set<FmatfTEprcIpanCiComSp> getFmatfTEprcComercialSps() {
		return fmatfTEprcComercialSps;
	}

	public void setFmatfTEprcComercialSps(Set<FmatfTEprcIpanCiComSp> fmatfTEprcComercialSps) {
		this.fmatfTEprcComercialSps = fmatfTEprcComercialSps;
	}

	public Double getUdi() {
		return udi;
	}

	public void setUdi(Double udi) {
		this.udi = udi;
	}

	public Date getFechaVtoActual() {
		return fechaVtoActual;
	}

	public void setFechaVtoActual(Date fechaVtoActual) {
		this.fechaVtoActual = fechaVtoActual;
	}

	public Date getFechaVtoPago() {
		return fechaVtoPago;
	}

	public void setFechaVtoPago(Date fechaVtoPago) {
		this.fechaVtoPago = fechaVtoPago;
	}

	public Integer getDiasAtraso() {
		return diasAtraso;
	}

	public void setDiasAtraso(Integer diasAtraso) {
		this.diasAtraso = diasAtraso;
	}
   
}