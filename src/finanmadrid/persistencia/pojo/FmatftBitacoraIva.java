package finanmadrid.persistencia.pojo;

import java.util.Date;


/**
 * FmatftBitacoraIva entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatftBitacoraIva  implements java.io.Serializable {


    // Fields    

     private Long idBitacora;
     private CatIva catIva;
     private CatUsuarios catUsuarios;
     private Operaciones operaciones;
     private Date fechaInicio;
     private Date fechaFin;
     private Double mensualidad;
     private Long plazo;

    // Constructors

    /** default constructor */
    public FmatftBitacoraIva() {
    }

    
    /** full constructor */
    public FmatftBitacoraIva(Long idBitacora, CatIva catIva, CatUsuarios catUsuarios, Operaciones operaciones, Date fechaInicio, Date fechaFin) {
        this.idBitacora = idBitacora;
        this.catIva = catIva;
        this.catUsuarios = catUsuarios;
        this.operaciones = operaciones;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

   
    // Property accessors

    public Long getIdBitacora() {
        return this.idBitacora;
    }
    
    public void setIdBitacora(Long idBitacora) {
        this.idBitacora = idBitacora;
    }

    public CatIva getCatIva() {
        return this.catIva;
    }
    
    public void setCatIva(CatIva catIva) {
        this.catIva = catIva;
    }

    public CatUsuarios getCatUsuarios() {
        return this.catUsuarios;
    }
    
    public void setCatUsuarios(CatUsuarios catUsuarios) {
        this.catUsuarios = catUsuarios;
    }

    public Operaciones getOperaciones() {
        return this.operaciones;
    }
    
    public void setOperaciones(Operaciones operaciones) {
        this.operaciones = operaciones;
    }

    public Date getFechaInicio() {
        return this.fechaInicio;
    }
    
    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }


	public Date getFechaFin() {
		return fechaFin;
	}


	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}


	public Double getMensualidad() {
		return mensualidad;
	}


	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}


	public Long getPlazo() {
		return plazo;
	}


	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
   

}